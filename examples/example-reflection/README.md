  ```
We can use the describe command to inspect request/response types given the full name of the type 
  ```

  ```
  ```
$ grpcurl -plaintext localhost:50051 describe helloworld.HelloRequest
  ```
### Describe services and methods
  ```
```
1. To start the reflection example server on its default port of 50051, run:
================
  ```
`<package>.<service>.<method>`).
To build the example server, from the `grpc-java/examples/examples-reflection`
  helloworld.Greeter

  ```
### Run the example
The describe command inspects a method given its full name(in the format of 
  ```
directory:
2. After enabling Server Reflection in a server application, you can use gRPCurl to check its
  message: "Hello gRPCurl"

and assists clients at runtime to construct RPC requests and responses without precompiled





  ```

Get information about the request type:
```
  ```
gRPC Server Reflection provides information about publicly-accessible gRPC services on a server,

### Inspect message types

### Build the example
  grpc.reflection.v1alpha.ServerReflection
and the -format text flag indicates that the request data is in text format.
  ```
(in the format of `<package>.<type>`).
$ ../gradlew installDist
  helloworld.HelloRequest is a message:

Output
After installing gRPCurl, open a new terminal and run the commands from the new terminal.
gRPC Reflection Example
  ```
The reflection example has a Hello World server with `ProtoReflectionServiceV1` registered. 

  ```


services. Instructions on how to install and use gRPCurl can be found at [gRPCurl Installation](https://github.com/fullstorydev/grpcurl#installation)



  rpc SayHello ( .helloworld.HelloRequest ) returns ( .helloworld.HelloReply );

  ```


$ ./build/install/example-reflection/bin/reflection-server
  helloworld.Greeter.SayHello
### List all the methods of a service
### Call a remote method

service information. It is used by gRPCurl, which can be used to introspect server protos and

send/receive test RPCs.
```
  ```
  $ grpcurl -plaintext -format text -d 'name: "gRPCurl"' \
Output
  ```

### List all the services exposed at a given port
```

Output
This creates the scripts `build/install/example-reflection/bin/reflection-server`.
    localhost:50051 helloworld.Greeter.SayHello

  ```


We can send RPCs to a server and get responses using the full method name
  }
  $ grpcurl -plaintext localhost:50051 list
  $ grpcurl -plaintext localhost:50051 list helloworld.Greeter
Output
  helloworld.Greeter.SayHello is a method:

(in the format of `<package>.<service>.<method>`). The `-d <string>` flag represents the request data
$ grpcurl -plaintext localhost:50051 describe helloworld.Greeter.SayHello
    string name = 1;
Output

  message HelloRequest {
  ```
  ```
