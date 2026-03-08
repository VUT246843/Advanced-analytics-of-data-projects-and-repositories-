
USAGE: opentelemetry-client-client [user-name [target [prometheus-port]]]
**opentelemetry-server**:

a separate terminal, run the following:
The source code is [here](src/main/java/io/grpc/examples/opentelemetry).

**opentelemetry-client**:
client.
The build creates scripts `opentelemetry-server` and `opentelemetry-client` in the `build/install/example-opentelemetry/bin/` directory
```text
USAGE: opentelemetry-server [server-port [prometheus-port]]
> above curl command.
which can be used to run this example. The example requires the server to be running before starting the
### Run the example
```


```

$ ../gradlew installDist
### Build the example
gRPC OpenTelemetry Example
```
from a maven repository. But if you need the latest SNAPSHOT binaries you will need to follow
```text
```
```
```
The opentelemetry-server accepts optional arguments for server-port and prometheus-port:
The opentelemetry-client accepts optional arguments for user-name, target and prometheus-port:
showcase a sample configuration for gRPC OpenTelemetry with a Prometheus exporter.
[COMPILING](../../COMPILING.md) to build these.
The example extends the gRPC "hello world" example by modifying the client and server to



The example requires grpc-java to be pre-built. Using a release tag will download the relevant binaries
```


To build the example, run in this directory:
> ***NOTE:*** If the prometheus endpoint configured is overridden, please update the target in the
To make sure that the server and client metrics are being exported properly, in


$ curl localhost:9464/metrics
The opentelemetry-client continuously sends an RPC to the server every second.
```
$ curl localhost:9465/metrics

================


