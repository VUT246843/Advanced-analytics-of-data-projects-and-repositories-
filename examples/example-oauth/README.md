The auth-client accepts optional arguments for server-host, server-port, user-name and client-id:
The auth-server accepts optional argument for port on which the server should run:


## Maven
The `user-name` value is simply passed in the `HelloRequest` message as payload and the value of
#### How to run the example:
`client-id` is included in the OAuth2 access token passed in the metadata header.
==============================================
semantics which makes it easy to illustrate the OAuth2 flow. The example creates an OAuth2
The source code is [here](src/main/java/io/grpc/examples/oauth). 
./build/install/example-oauth/bin/auth-client localhost 50051 userA clientB
 server interceptor. It uses the Google OAuth2 library since it already has the OAuth2
```
```text
$ # In another terminal run the client

```


# In another terminal run the client
Authentication Example

```
USAGE: auth-client [server-host [server-port [user-name [client-id]]]]
from a maven repository. But if you need the latest SNAPSHOT binaries you will need to follow


$ # Run the server
**auth-server**:
INFO: Greeting: Hello, userA
```
```
```
```text
./build/install/example-oauth/bin/auth-server 50051
```
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.oauth.AuthServer -Dexec.args="50051"
$ ../gradlew installDist
USAGE: auth-server [port]
This example illustrates a simple OAuth2-based authentication implementation in gRPC using
```
That's it! The client will show the user-name reflected back in the message from the server as follows:
which can be used to run this example. The example requires the server to be running before starting the

$ mvn exec:java -Dexec.mainClass=io.grpc.examples.oauth.AuthClient -Dexec.args="localhost 50051 userA clientB"

```
```bash

Processing request from clientB
The build creates scripts `auth-server` and `auth-client` in the `build/install/example-oauth/bin/` directory


use your own OAuth2 implementation, so use of Google OAuth2 library is not necessary.

```
credentials using the library and converts it to gRPC CallCredentials. However, you may


```
And on the server side you will see the message with the client's identifier:

client.


**auth-client**:
[COMPILING](../../COMPILING.md) to build these.
If you prefer to use Maven follow these [steps](../README.md#maven). You can run the example as follows:
Running auth-server is similar to the normal hello world example and there are no arguments to supply:
To build the example, run in this directory:
The example requires grpc-java to be pre-built. Using a release tag will download the relevant binaries
# Run the server:
