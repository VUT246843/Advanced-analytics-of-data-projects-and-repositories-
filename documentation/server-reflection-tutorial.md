  ```
+        .addService(ProtoReflectionServiceV1.newInstance())

  ```sh
gRPC-Java Server Reflection is implemented by
  \<package\>.\<service\>). It can print information with a long listing format
  }

     server = ServerBuilder.forPort(port)


### Inspect message types


We can send RPCs to a server and get responses using `grpc_cli call` command.
   compile "io.grpc:grpc-netty-shaded:${grpcVersion}"
  $ ./grpc_cli call localhost:50051 SayHello "name: 'gRPC CLI'"
     int port = 50051;
  `grpc_cli ls` command also inspects a method given its full name (in the
- Get information about the request type
  ```
`grpc_cli ls` command lists services and methods exposed at a given port:
`examples/src/main/java/io/grpc/examples/helloworld/HelloWorldServer.java`, we
# gRPC Server Reflection Tutorial
 

  grpc.reflection.v1alpha.ServerReflection
[command_line_tool.md](https://github.com/grpc/grpc/blob/master/doc/command_line_tool.md).
In the following examples, we assume you have made these changes to
    optional string name = 1[json_name = "name"];

```


  ```sh
 dependencies {
First, build and start the `hello-world-server`:
  service.
  ```

         .build()

`io.grpc.protobuf.services.ProtoReflectionServiceV1` in the `grpc-services`
+++ b/examples/build.gradle
 import io.grpc.ServerBuilder;
After enabling server reflection in a server application, you can use gRPC

 import java.util.logging.Logger;
enable reflection in `HelloWorldServer.java`.
`ProtoReflectionServiceV1` to your gRPC server.
     logger.info("Server started, listening on " + port);
  ```sh

Open a new terminal and make sure you are in the directory where the `grpc_cli`
  $ ./grpc_cli ls localhost:50051 helloworld.Greeter -l
```
  ```sh
- Call a unary method
  ```sh
 
--- a/examples/build.gradle



We can use`grpc_cli type` command to inspect request/response types given the
  ```sh
 import io.grpc.stub.StreamObserver;
## gRPC CLI
  output:
  `grpc_cli ls` command inspects a service given its full name (in the format of
  $ ./grpc_cli ls localhost:50051 helloworld.Greeter.SayHello -l
   compile "io.grpc:grpc-protobuf:${grpcVersion}"
### Call a remote method
  ```
in C++. Instructions on how to build gRPC CLI can be found at
```diff
  message: "Hello gRPC CLI"
  output:
    rpc SayHello(helloworld.HelloRequest) returns (helloworld.HelloReply) {}

    rpc SayHello(helloworld.HelloRequest) returns (helloworld.HelloReply) {}
+import io.grpc.protobuf.services.ProtoReflectionServiceV1;


+++ b/examples/src/main/java/io/grpc/examples/helloworld/HelloWorldServer.java
## Use gRPC CLI to check services
  output:
### List methods
  $ ./grpc_cli ls localhost:50051

   compile "io.grpc:grpc-stub:${grpcVersion}"

  ```sh
  service Greeter {
  ```
## Enable Server Reflection
- List one service with details
  ```sh
 import java.io.IOException;
         .addService(new GreeterImpl())
```sh
requests and responses without precompiled service information. It is used by

  ```
  ```sh
  ```
  package: helloworld;
  ```
+  compile "io.grpc:grpc-services:${grpcVersion}"
         .start();
services on a server, and assists clients at runtime with constructing RPC

@@ -33,6 +33,7 @@ package io.grpc.examples.helloworld;

need to make the following changes:
  }
- List all the services exposed at a given port
--- a/examples/src/main/java/io/grpc/examples/helloworld/HelloWorldServer.java
  format of \<package\>.\<service\>.\<method\>).

$ build/install/examples/bin/hello-world-server

@@ -50,6 +51,7 @@ public class HelloWorldServer {
 import io.grpc.Server;
  when `-l` flag is set. This flag can be used to get more details about a


  output:
full name of the type (in the format of \<package\>.\<type\>).
gRPC Server Reflection provides information about publicly-accessible gRPC
  output:
$ cd <grpc-cpp-directory>/bins/opt
  filename: helloworld.proto
$ cd examples/
- List one method with details
package. To enable server reflection, you need to add the

```
### List services
```sh
  helloworld.Greeter
protos and send/receive test RPCs. Reflection is only supported for
$ ./gradlew installDist
  $ ./grpc_cli type localhost:50051 helloworld.HelloRequest
the gRPC command line tool (gRPC CLI), which can be used to introspect server
  message HelloRequest {
binary is located:


  ```sh
For example, to enable server reflection in


CLI to get information about its available services. gRPC CLI is written
@@ -27,6 +27,7 @@

   testCompile "junit:junit:4.13.2"
  ```

proto-based services.
  ```


