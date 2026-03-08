- On the client side, the error can be handled based on the status code.
Client Side Error Handling: 
shows how to extract error information from a failed RPC and setting and reading RPC error details.
Each status code is accompanied by a human-readable description(Please refer https://github.com/grpc/grpc-java/blob/master/api/src/main/java/io/grpc/Status.java)
Error handling in gRPC is a critical aspect of designing reliable and robust distributed systems. 
- When an error occurs on the server, gRPC stops processing the RPC and sends the error (status code, description, and optional details) to the client.

If a gRPC call completes successfully the server returns an OK status to the client (depending on the language the OK status may or may not be directly used in your code).


This Example gives the usage and implementation of how to handle the Errors/Exceptions in gRPC,
Refer the gRPC documentation for more details on Error Handling https://grpc.io/docs/guides/error/gRPC uses predefined status codes to represent the outcome of an RPC call. These status codes are part of the Status object that is sent from the server to the client.
If an error occurs gRPC returns one of its error status codes with error message that provides further error details about what happened.


gRPC Error Handling Example
Error Propagation:

=====================


gRPC provides a standardized mechanism for handling errors using status codes, error details, and optional metadata.

 - The gRPC client typically throws an exception or returns an error object when an RPC fails.
- Servers use the gRPC API to return errors explicitly using the grpc library's status functions.
Server Side Error Handling:
