To run this, deploy the war, now found in `build/libs/example-servlet.war` to your choice of servlet 
$ ../gradlew war
```
1. Build the executables:
```bash
$ ../gradlew installDist

1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**
git checkout v<major>.<minor>.<patch>
container. Note that this container must support the Servlet 4.0 spec, for this particular example must

2. In this directory, build the war file
$ ./build/install/examples/bin/hello-world-client World localhost:8080
```
To test that this is working properly, build the HelloWorldClient example and direct it to connect to your

tag, since these builds will already be available.

```bash
2. Run the client app, specifying the name to say hello to and the server's address:

```bash

# Hello World Example using Servlets
artifact that can be used for Jakarta support. Be sure to enable http/2 support in the servlet container,
or clients will not be able to connect.

```bash
http/2 server. From the parent directory:
Otherwise, you must follow [COMPILING](../../COMPILING.md).
use `javax.servlet` packages instead of the more modern `jakarta.servlet`, though there is a `grpc-servlet-jakarta`
To build the example,
and `protoc-gen-grpc-java` to already be built. You are strongly encouraged to check out a git release
```

```This example uses Java Servlets instead of Netty for the gRPC server. This example requires `grpc-java`
