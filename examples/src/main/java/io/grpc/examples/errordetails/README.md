=====================
and how to set and read com.google.rpc.Status objects as google.rpc.Status error details.


- https://grpc.io/docs/guides/error/
Refer the below links for more details on error details and status codes  

gRPC Error Details Example
But what happens if the call isn’t successful?

This Example gives the usage and implementation of how return the error details if gRPC call not successful or fails
- https://github.com/grpc/grpc-java/blob/master/api/src/main/java/io/grpc/Status.javagRPC allows detailed error information to be encapsulated in protobuf messages, which are sent alongside the status codes.
If an error occurs, gRPC returns one of its error status codes with error message that provides further error details about what happened.

If a gRPC call completes successfully the server returns an OK status to the client (depending on the language the OK status may or may not be directly used in your code). 
