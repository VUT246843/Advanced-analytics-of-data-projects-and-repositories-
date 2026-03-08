
behaves the same the hello-world version and the server behaves similar to the
```

$ ./build/install/example-xds/bin/xds-hello-world-server --xds-creds

### Run the example without using XDS Credentials
The XDS example consists of a Hello World client and a Hello World server capable of

```
2. Similarly, add `--xds-creds` on the command line when you run the xDS client:
code. We will now demonstrate how the code can authorize use of xDS provided credentials by using
being configured with the XDS management protocol. Out-of-the-box the client
refer to documentation specific for your XDS management server and
```
```
(`xds:///yourServersName`) is the target to connect to using the `xds:` target
$ export GRPC_XDS_BOOTSTRAP=/path/to/bootstrap.json
```

The above example used plaintext (insecure) credentials as explicitly provided by the client and server
2. In a different terminal window, run the XDS-enabled example client:
the greeting request to the server and the second argument
directory:
[gRFC A27](https://github.com/grpc/proposal/blob/master/A27-xds-global-load-balancing.md#xdsclient-and-bootstrap-file) for the
```

================
scheme.
the `io.grpc.xds.bootstrap` java system property to point to the gRPC XDS bootstrap file (see

$ ./build/install/example-xds/bin/xds-hello-world-client --xds-creds "xds world" xds:///yourServersName
will be very hard to produce a working environment just by this example. Please

In this case, if the xDS management server is configured to provide mTLS credentials (for example) to the client and
$ ./build/install/example-xds/bin/xds-hello-world-client "xds world" xds:///yourServersName
The first command line argument (`xds world`) is the name you wish to include in
$ export GRPC_XDS_BOOTSTRAP=/path/to/bootstrap.json

This creates the scripts `build/install/example-xds/bin/xds-hello-world-client` and

```
server, then they will use these credentials to create an mTLS channel to authenticate and encrypt.
bootstrap format). This is needed by both `build/install/example-xds/bin/xds-hello-world-client`
$ ../gradlew installDist
environment.__
gRPC XDS Example
```
Build the XDS hello-world example client & server. From the `grpc-java/examples/examples-xds`
and `build/install/example-xds/bin/xds-hello-world-server`.
1. On the server side, add `--xds-creds` on the command line to authorize use of xDS security:
__XDS support is incomplete and experimental, with limited compatibility. It



```
### Run the example with xDS Credentials
1. To start the XDS-enabled example server on its default port of 50051, run:
$ export GRPC_XDS_BOOTSTRAP=/path/to/bootstrap.json
$ ./build/install/example-xds/bin/xds-hello-world-server
`XdsChannelCredentials` on the client side and using `XdsServerCredentials` on the server side.
example-hostname but with a required dependency on xDS.
```

$ export GRPC_XDS_BOOTSTRAP=/path/to/bootstrap.json
`build/install/example-xds/bin/xds-hello-world-server`.
This code is enabled by providing an additional command line argument.
### Build the example
To use XDS, you should first deploy the XDS management server in your deployment environment
and know its name. You need to set the `GRPC_XDS_BOOTSTRAP` environment variable (preferred) or if that is not set then
