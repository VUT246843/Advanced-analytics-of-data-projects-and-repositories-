
The same approach can avoid deserializing requests/responses, to be stored in a database.
communication/exchange between grpc client and server by using ByteArrayMarshaller which produces 
where it is already serialized, or if you need to send the same complicated message to many clients and servers.
=====================
This example gives the usage and implementation of pre-serialized request and response messages 
It shows how to modify MethodDescriptor to use bytes as the response instead of HelloReply. By
method signature, this uses ClientCalls directly.bindService() won't expect byte[] in the AsyncService, this uses ServerCalls directly.
Stubs use ClientCalls to send RPCs, Since the generated stub won't have byte[] in its
adjusting toBuilder() you can choose which of the request and response are bytes.
The generated bindService() uses ServerCalls to make RPC handlers, Since the generated

gRPC Pre-Serialized Messages Example
This is a performance optimization that can be useful if you read the request/response from on-disk or a database

a byte[] instead of decoding into typical POJOs.

