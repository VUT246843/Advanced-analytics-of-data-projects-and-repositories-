- run this client again (client rpc should complete nearly immediately)
This example gives the usage and implementation of the Wait-For-Ready feature.

Example gives the Simple client that requests a greeting from the HelloWorldServer and defines waitForReady on the stub.
- start the server (client rpc should complete)

  - The RPC will not fail immediately. Instead, it will be queued and will wait until the connection is successfully established.
=====================

- With Wait-for-Ready:
    This approach is beneficial for handling temporary network disruptions more gracefully, ensuring the RPC is eventually executed once the connection is ready.
  - The RPC will immediately fail if the channel cannot establish a connection, providing prompt feedback about the connectivity issue.
  



- run this client without a server running(client rpc should hang)
To test this flow need to follow below steps:
This feature can be activated on a client stub, ensuring that Remote Procedure Calls (RPCs) are held until the server is ready to receive them. 
Refer the gRPC documentation for more on Wait-For-Ready https://grpc.io/docs/guides/wait-for-ready/
By waiting for the server to become available before sending requests, this mechanism enhances reliability, 
particularly in situations where server availability may be delayed or unpredictable.

When an RPC is initiated and the channel fails to connect to the server, its behavior depends on the Wait-for-Ready option:
gRPC Wait-For-Ready Example

- Without Wait-for-Ready (Default Behavior):

