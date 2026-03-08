

- [Route guide](src/main/java/io/grpc/examples/routeguide)
  + [TLS examples](example-tls)
2. From grpc-java/examples directory:
[Quick Start](https://grpc.io/docs/languages/java/quickstart)

```


[GrpcCleanupRule](../testing/src/main/java/io/grpc/testing/GrpcCleanupRule.java), to do the graceful
* Sending invalid headers
### Maven
You may want to read through the
Mocking the client stub provides a false sense of security when writing tests. Mocking stubs and responses
That's it!
- [Android examples](android)

shutdown boilerplate for you.
- [Health Service example](src/main/java/io/grpc/examples/healthservice)
```

$ ./gradlew installDist
```

- [Name Resolve](src/main/java/io/grpc/examples/nameresolve)
1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**
- [Deadline](src/main/java/io/grpc/examples/deadline)

- [Keep Alive](src/main/java/io/grpc/examples/keepalive)
* Ignoring deadlines
### <a name="to-build-the-examples"></a> To build the examples
If you prefer to use Bazel:
`build/install/examples/bin/` directory that run the examples. Each
- [Cancellation](src/main/java/io/grpc/examples/cancellation)
```


[tutorial](https://grpc.io/docs/languages/java/basics).
For more information, refer to gRPC Java's [README](../README.md) and
* Not calling `close()`

- [Pre-serialized messages](src/main/java/io/grpc/examples/preserialized)
```
- [Load Balance](src/main/java/io/grpc/examples/loadbalance)
example requires the server to be running before starting the client.

[InProcessChannel](../inprocess/src/main/java/io/grpc/inprocess/InProcessChannelBuilder.java),
2. Run in this directory:
- [Hedging example](src/main/java/io/grpc/examples/hedging)
The examples require `grpc-java` to already be built. You are strongly encouraged



$ # In another terminal run the client
$ mvn verify
For testing a gRPC server, create the server as an InProcessServer,
- [Wait For Ready](src/main/java/io/grpc/examples/waitforready)
using an
- [Multiplex](src/main/java/io/grpc/examples/multiplex)
$ ./build/install/examples/bin/hello-world-client


You will be better off and write less code by using `InProcessTransport` instead.
$ ./build/install/examples/bin/hello-world-server
[mockito-inline](https://search.maven.org/search?q=g:org.mockito%20a:mockito-inline) can easily
- [Retrying example](src/main/java/io/grpc/examples/retrying)

## Even more examples
- [Pre-Serialized Messages](src/main/java/io/grpc/examples/preserialized)

The gRPC-java library also provides a JUnit rule,




* Calling the stub with a `null` message
This creates the scripts `hello-world-server`, `hello-world-client`,

- [Hello world](src/main/java/io/grpc/examples/helloworld)



For testing a gRPC client, create the client with a real stub
## Unit test examples
$ bazel build :hello-world-server :hello-world-client
* Ignoring cancellation
- [Flow control](src/main/java/io/grpc/examples/manualflowcontrol)
==============================================
Example bugs not caught by mocked stub tests include:


## Other examples
- [GRPC Proxy](src/main/java/io/grpc/examples/grpcproxy)
- [OAuth2-based Authentication](example-oauth)
In general, we DO NOT allow overriding the client stub and we DO NOT support mocking final methods
- [Json serialization](src/main/java/io/grpc/examples/advanced)
with a mock/fake service implementation.
If you prefer to use Maven:

in gRPC-Java library. Users should be cautious that using tools like PowerMock or
### Bazel
`route-guide-server`, `route-guide-client`, etc. in the

A wide variety of third-party examples can be found [here](https://github.com/saturnism/grpc-java-by-example).

and test it against an


- [Error Details](src/main/java/io/grpc/examples/errordetails)
And in a different terminal window run:

```


- [Compression](src/main/java/io/grpc/examples/experimental)
```
and test it against a real client stub with an InProcessChannel.
before trying out the examples.

break this rule of thumb. We encourage users to leverage `InProcessTransport` as demonstrated in the
- [Custom Load Balance](src/main/java/io/grpc/examples/customloadbalance)
$ # Run the server

available. Otherwise you must follow [COMPILING](../COMPILING.md).
```

- [Metadata](src/main/java/io/grpc/examples/header)

examples to write unit tests. `InProcessTransport` is light-weight and runs the server

[InProcessServer](../inprocess/src/main/java/io/grpc/inprocess/InProcessServerBuilder.java)

$ bazel-bin/hello-world-server
gRPC Examples
- [JWT-based Authentication](example-jwt-auth)
- Secure channel examples

$ # Run the server

and client in the same process without any socket/TCP connection.

```
The gRPC client library is complicated, and accurately reproducing that complexity with mocks is very hard.
to check out a git release tag, since there will already be a build of gRPC
allows for tests that don't map to reality, causing the tests to pass, but the system-under-test to fail.
$ # In another terminal run the client


- [Google Authentication](example-gauth)
Examples for unit testing gRPC clients and servers are located in [examples/src/test](src/test).
- [Error handling](src/main/java/io/grpc/examples/errorhandling)

1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**

```


$ bazel-bin/hello-world-client


For example, to try the hello world example first run:
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.helloworld.HelloWorldServer
  + [ALTS examples](example-alts)

## Basic examples
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.helloworld.HelloWorldClient



