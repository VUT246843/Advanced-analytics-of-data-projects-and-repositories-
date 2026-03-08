2. Run in this directory:
```
```
$ ./build/install/hostname-server/bin/hostname-server
```
$ # Run the server (from the examples-hostname directory)
```
$ ../build/install/examples/bin/hello-world-client

$ cd ..


```
The example requires grpc-java to already be built. You are strongly encouraged
$ ./bazel-bin/hello-world-client
```
```
```
If you prefer to use Maven:
$ ./bazel-bin/example-hostname/hostname-server


To run the hostname example, run:

If you prefer to use Bazel, run from the `grpc-java/examples` directory:

$ mvn exec:java -Dexec.mainClass=io.grpc.examples.hostname.HostnameServer

The hostname example is a Hello World server whose response includes its


$ mvn exec:java -Dexec.mainClass=io.grpc.examples.helloworld.HelloWorldClient
### Bazel
$ # Run the server

1. Build the hello-world example client. See [the examples README](../README.md)

```
```
This creates the script `build/install/hostname-server/bin/hostname-server` that
=====================

$ mvn verify
1. Build the hello-world example client. See [the examples README](../README.md)
available. Otherwise you must follow [COMPILING](../../COMPILING.md).
gRPC Hostname Example
### Build the example
2. Build this server. From the `grpc-java/examples/examples-hostname` directory:
hostname. It also supports health and reflection services. This makes it a good
server to test infrastructure, like load balancing.
And in a different terminal window run the hello-world client:
$ ../gradlew installDist
$ # In another terminal run the client
### Maven

to check out a git release tag, since there will already be a build of grpc
$ bazel build :hello-world-client example-hostname:hostname-server
runs the example.

$ # In another terminal run the client (from the examples directory)
