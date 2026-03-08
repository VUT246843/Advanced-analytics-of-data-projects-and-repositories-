
```
```bash
```bash

If you prefer to use Maven:
```bash

$ ../gradlew installDist
This creates the scripts

And in a different terminal window run the client.
`build/install/example-dualstack/bin/dual-stack-server`
```



The example requires grpc-java to already be built. You are strongly encouraged

```bash

### Maven

$ mvn verify

 and `build/install/example-dualstack/bin/dual-stack-client`.


```
# gRPC Dualstack Example
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.dualstack.DualStackClient
available. Otherwise, you must follow [COMPILING](../../COMPILING.md).
Run in the example-debug directory:
```
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.dualstack.DualStackServer

custom name resolver with round robin to connect to each of the servers in turn.  The 3 instances
endpoints for each of 3 server instances. The client will first use the default name resolver and
$ # Run the server in one terminal
$ ./build/install/example-dualstack/bin/dual-stack-client

load balancers which will only connect to the first server.  It will then use the 
To build the dualstack example server and client. From the
to check out a git release tag, since there will already be a build of grpc
$ ./build/install/example-dualstack/bin/dual-stack-server

   `grpc-java/examples/example-dualstack` directory run:
```
$ # In another terminal run the client
```bash
To run the dualstack example, run the server with:
### Build the example
of the server will bind respectively to: both IPv4 and IPv6, IPv4 only, and IPv6 only.
The dualstack example uses a custom name resolver that provides both IPv4 and IPv6 localhost
