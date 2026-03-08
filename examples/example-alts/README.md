ALTS handshake protocol negotiation requires a separate handshaker service. It is

That's it!
./build/install/example-alts/bin/hello-world-alts-client

This example suite shows secure communication between a Hello World 

To run the example in a non-GCP environment, you should first deploy a 
```


In the gRPC-java context, for both the ALTS client and the ALTS server, a 
This creates the scripts `hello-world-alts-server`, `hello-world-alts-client`,
In another terminal run the client
and know its name. You should configure both the [ALTS client](https://github.com/grpc/grpc-java/blob/master/alts/src/main/java/io/grpc/alts/AltsChannelBuilder.java#L63-L76) 
to use the known handshaker server for testing. See [example](https://github.com/grpc/grpc-java/blob/master/interop-testing/src/test/java/io/grpc/testing/integration/AltsHandshakerTest.java#L45).
which fires multiple rounds of gRPC communication between multiple parties, 
### Run the example in a GCP environment
```
### Test the example in a non-GCP environment

2. Run in this directory:
$ ../gradlew installDist
and [ALTS server](https://github.com/grpc/grpc-java/blob/master/alts/src/main/java/io/grpc/alts/AltsServerCredentials.java#L55-L72)

Transport Security (ALTS). For more information about ALTS itself, see 

including the ALTS client, the ALTS server and a pre-deployed handshaker 
in the
available in the GCP environment, so we can run the application directly:
`build/install/example-atls/bin/` directory that run the example.
# Run the server:
negotiator. Once a connection is established between the ALTS Client and the 
```bash
ALTS Server, the protocol negotiators will trigger the ALTS handshaking process, 
client and a Hello World server authenticated by Google's Application Layer 
out-of-the-box, and can be further configured to run in any environments

[handshaker service](https://github.com/grpc/grpc/blob/7e367da22a137e2e7caeae8342c239a91434ba50/src/proto/grpc/gcp/handshaker.proto#L224-L234) 
following RPC calls.
./build/install/example-alts/bin/hello-world-alts-server
`gRPC-client`-backed handshaker is installed in their channel protocol 
with a pre-deployed handshaker service.

The example runs successfully in a GCP environment 
```
```
[ALTS Whiltepaper](https://cloud.google.com/security/encryption-in-transit/application-layer-transport-security) or [grpc.io tutorial](https://grpc.io/docs/languages/java/alts/).
server. At the end, they will reach a shared secret to be used to encrypt the 

==================
```
### Build the example
1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**

To build the example,




gRPC ALTS Example

