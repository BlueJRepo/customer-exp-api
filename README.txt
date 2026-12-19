1. @EnableAsync allows application to run asynchronously using the built in container thread pool 
   eg. Tomcat has a a thread pool of 200 OS threads which is 1.0Mb to 1.5 Mb per thread.
   
   a. Methods annotated with @Async or 
   b. All methods of a class annotated with @Async.
   
2. Controller methods with return type of CompletatbleFuture is processed Asynchronously by the Spring Web Container Reactively.
   
3. When application configure spring.threads.virtual.enabled=true. 
    a. Spring container created virtual threads to process methods.
    b. Virtual threads are KB in size and  much smaller than OS threads.