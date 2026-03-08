

```
```
Run the following to generate client and server images respectively.

* prometheusPort - Port used for exposing prometheus metrics. Default value is `9464`.
* prometheusPort - Port used for exposing prometheus metrics. Default value is `9464`.
```
```
docker image tag ${sha from build command above} ${tag}
```
for gRPC client and gRPC server.
To push to a registry, add a tag to the image either by adding a `-t` flag to `docker build` command above or run:
```
* user - Name to be greeted.

```
`CsmObservabilityServer` takes the following command-line arguments -
## Build the example


Client:
gRPC GCP CSM Observability Example
cd grpc-java/examples
  * When client tries to connect to target, gRPC would use xDS to resolve this target and connect to the server backend.
================
Server:


`CsmObservabilityClient` takes the following command-line arguments -
docker build -f example-gcp-csm-observability/csm-server.Dockerfile .
And then push the tagged image using `docker push`.
* target - Server address. Default value is `xds:///helloworld:50051`.
* port - Port used for running Hello World server. Default value is `50051`.
From the `grpc-java/examples/`directory i.e,

The GCP CSM Observability example consists of a Hello World client and a Hello World server and shows how to configure CSM Observability

docker build -f example-gcp-csm-observability/csm-client.Dockerfile .
## Configuration
```

