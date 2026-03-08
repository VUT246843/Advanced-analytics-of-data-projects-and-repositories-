USAGE: auth-client [server-host [server-port [user-name [client-id]]]]

```

`client-id` is included in the JWT claims passed in the metadata header.

from a maven repository. But if you need the latest SNAPSHOT binaries you will need to follow
**auth-server**:
./build/install/example-jwt-auth/bin/auth-server 50051

# In another terminal run the client
INFO: Greeting: Hello, userA
# Run the server:




==============================================

[COMPILING](../../COMPILING.md) to build these.
```
The auth-server accepts optional argument for port on which the server should run:
This example illustrates a simple JWT-based authentication implementation in gRPC using

$ # In another terminal run the client

```
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.authentication.AuthClient -Dexec.args="localhost 50051 userA clientB"
The source code is [here](src/main/java/io/grpc/examples/jwtauth). 
```text
```text
```
```
```
client.
```
```
```
The example requires grpc-java to be pre-built. Using a release tag will download the relevant binaries
The auth-client accepts optional arguments for server-host, server-port, user-name and client-id:
$ # Run the server
That's it! The client will show the user-name reflected back in the message from the server as follows:

```
Authentication Example
The `user-name` value is simply passed in the `HelloRequest` message as payload and the value of
**auth-client**:
If you prefer to use Maven follow these [steps](../README.md#maven). You can run the example as follows:
To build the example, run in this directory:
#### How to run the example:

Processing request from clientB
```bash
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.authentication.AuthServer -Dexec.args="50051"
USAGE: auth-server [port]
 server interceptor. It uses the JJWT library to create and verify JSON Web Tokens (JWTs).

$ ../gradlew installDist
The build creates scripts `auth-server` and `auth-client` in the `build/install/example-jwt-auth/bin/` directory 
## Maven
```
And on the server side you will see the message with the client's identifier:
./build/install/example-jwt-auth/bin/auth-client localhost 50051 userA clientB
which can be used to run this example. The example requires the server to be running before starting the


Running auth-server is similar to the normal hello world example and there are no arguments to supply:



