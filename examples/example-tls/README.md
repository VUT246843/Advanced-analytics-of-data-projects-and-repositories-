to **check out a git release tag**, since there will already be a build of grpc
# In another terminal run the client

[README](../../testing/src/main/resources/certs/README).

`build/install/example-tls/bin/` directory that run the example. The
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.helloworldtls.HelloWorldClientTls -Dexec.args="localhost 50440 ../../testing/src/main/resources/certs/ca.pem"
$ # Run the server

#### Hello world example with TLS (no mutual auth):
```
```bash
available:
**hello-world-tls-server**:
```text
```
USAGE: HelloWorldClientTls host port [trustCertCollectionFilePath [clientCertChainFilePath clientPrivateKeyFilePath]]
If you prefer to use Maven:
This creates the scripts `hello-world-tls-server`, `hello-world-tls-client`,
# In another terminal run the client
1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**
# Run the server:
  Note: You only need to supply trustCertCollectionFilePath if you want to enable Mutual TLS.
```
$ ../bazel-bin/hello-world-tls-client localhost 50440 ../../testing/src/main/resources/certs/ca.pem
- Note `trustCertCollectionFilePath` is not needed if you are using system default certificate authority.

#### Hello world example with TLS with mutual auth:

```
$ # Run the server


# Run the server:

  Note: clientCertChainFilePath and clientPrivateKeyFilePath are only needed if mutual auth is desired.
```


Running the hello world with TLS is the same as the normal hello world, but takes additional args:
```
To build the example,

in the
USAGE: HelloWorldServerTls port certChainFilePath privateKeyFilePath [trustCertCollectionFilePath]
Otherwise you must follow [COMPILING](../COMPILING.md).


```bash
2. Run in this directory:
./build/install/example-tls/bin/hello-world-tls-client localhost 50440 ../../testing/src/main/resources/certs/ca.pem
example requires the server to be running before starting the client.
- Note you can use system default certificate authority if you are using a real server certificate.
```
Hello World Example with TLS
```
`.overrideAuthority("foo.test.google.fr")` for `ManagedChannelBuilder` to match the Subject Alternative Names
2. Run in this directory:

./build/install/example-tls/bin/hello-world-tls-server 50440 ../../testing/src/main/resources/certs/server1.pem ../../testing/src/main/resources/certs/server1.key
## Bazel
```text
## Maven
```
The example require grpc-java to already be built. You are strongly encouraged
That's it!

$ mvn exec:java -Dexec.mainClass=io.grpc.examples.helloworldtls.HelloWorldServerTls -Dexec.args="50440 ../../testing/src/main/resources/certs/server1.pem ../../testing/src/main/resources/certs/server1.key"
$ bazel build :hello-world-tls-server :hello-world-tls-client
==============================================
$ ../gradlew installDist


$ # In another terminal run the client


./build/install/example-tls/bin/hello-world-tls-server 50440 ../../testing/src/main/resources/certs/server1.pem ../../testing/src/main/resources/certs/server1.key ../../testing/src/main/resources/certs/ca.pem

```
If you prefer to use Bazel:

in the test certificates. You can generate your own self-signed certificates with commands in the test certs
```
git checkout v<major>.<minor>.<patch>
You can run this example with our [test credentials](../../testing/src/main/resources/certs) with 

1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**
**hello-world-tls-client**:
$ mvn verify

```
$ ../bazel-bin/hello-world-tls-server 50440 ../../testing/src/main/resources/certs/server1.pem ../../testing/src/main/resources/certs/server1.key
./build/install/example-tls/bin/hello-world-tls-client localhost 50440 ../../testing/src/main/resources/certs/ca.pem ../../testing/src/main/resources/certs/client.pem ../../testing/src/main/resources/certs/client.key
$ # In another terminal run the client

