
```

metrics reporting mechanism.


The first command line argument (`orca tester`) is the name you wish to include in
================
$ ./build/install/example-orca/bin/custom-backend-metrics-server
The ORCA example consists of a Hello World client and a Hello World server. Out-of-the-box the 

At the server, you add a server interceptor provided by gRPC in order to send per-query backend metrics.
At the client, in your own load balancer policy, you use gRPC APIs to install listeners to receive
Build the ORCA hello-world example client & server. From the `grpc-java/examples/examples-orca`
$ ../gradlew installDist
```
That's it! In this example, we simply put all the necessary pieces together to demonstrate the
per-query and out-of-band metric reports.
example-hostname. In addition, they have been integrated with backend metrics reporting features.
$ ./build/install/example-orca/bin/custom-backend-metrics-client "orca tester" 1500
```
more periodic backend metrics reports. You are expected to see the metrics data printed out. Try it!
1. To start the ORCA enabled example server on its default port of 50051, run:
```
### Build the example
This creates the scripts `build/install/example-orca/bin/custom-backend-metrics-client` and
To use ORCA, you have to instrument both the client and the server.
the greeting request to the server and the second argument

`build/install/example-orca/bin/custom-backend-metrics-server`.


And you register a bindable service, also provided by gRPC, in order to send out-of-band backend metrics.
client behaves the same the hello-world version and the server behaves similar to the
### Run the example
Meanwhile, you update the metrics data from your own measurements.
directory:
```
2. In a different terminal window, run the ORCA enabled example client:
```
(`1500`) is the time period (in milliseconds) you want to run the client before it shut downed so that it will show 


gRPC ORCA Example
