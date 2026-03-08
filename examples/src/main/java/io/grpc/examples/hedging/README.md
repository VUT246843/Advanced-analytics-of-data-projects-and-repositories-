executables for the server and the client are `hedging-hello-world-server` and

  ```
        "hedgingPolicy": {
  ```text

The Hedging example demonstrates that enabling hedging
          "maxAttempts": 3,
  90% latency: 6ms
and in some scenarios, such as when some server resource gets exhausted for a period of time and
  Max latency: 5,272ms
          "hedgingDelay": "1s"
  95% latency: 5,002ms
  ========================

  ```
Setting a throttle in the service config is recommended to protect the server from too many
inappropriate retry or hedging requests.)
  ```text
  ========================
long tail of latency, and the client sends 2000 requests and can turn on and off hedging.

gRPC Hedging Example
  [Hedging disabled]
  Total RPCs sent: 2,000. Total RPCs failed: 0
[hello world](src/main/java/io/grpc/examples/helloworld) example, except that the server mimics a
  50% latency: 0ms
`hedging-hello-world-client`.
almost every RPC during that time has high latency or fails, hedging may make things worse.

To mimic the latency, the server randomly delays the RPC handling by 2 seconds at 10% chance, 5
seconds at 5% chance, and 10 seconds at 1% chance.
  ```json
        }

  99.9% latency: 2,011ms
To disable hedging, set environment variable `DISABLE_HEDGING_IN_HEDGING_EXAMPLE=true` before
  ========================
  90% latency: 2,002ms

  ========================
Then the latency summary in the client log is like the following
  99% latency: 2,002ms
=====================
  ```
can reduce tail latency. (Users should note that enabling hedging may introduce other overhead;
running the client. That produces a latency summary in the client log like the following
  99% latency: 10,004ms

When running the client enabling the following hedging policy
See [the section below](#to-build-the-examples) for how to build and run the example. The
  Max latency: 10,007ms

  50% latency: 0ms
The server and the client in the example are basically the same as those in the
  [Hedging enabled]
  95% latency: 1,003ms
  Total RPCs sent: 2,000. Total RPCs failed: 0
  99.9% latency: 10,007ms
