package au.com.bluej.api.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class LoggingContextFilter extends OncePerRequestFilter {

    private static final String TRACE_ID_HEADER = "X-Trace-Id";
    private static final String TRACE_ID_MDC_KEY = "traceId";

    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            // Get trace ID from header, or generate a new one if absent
            String traceId = request.getHeader(TRACE_ID_HEADER);
            if (traceId == null || traceId.isBlank()) {
                traceId = UUID.randomUUID().toString();
            }

            // Add context to MDC
            MDC.put(TRACE_ID_MDC_KEY, traceId);
            
            // Optional: Return the trace ID in the response header for client debugging
            response.setHeader(TRACE_ID_HEADER, traceId);

            // Continue processing the request
            filterChain.doFilter(request, response);
        } finally {
            // Crucial: Always clear MDC to prevent memory leaks and data bleeding across pooled threads
            MDC.clear();
        }
    }
}