      }
        .start();
      responseObserver.onNext(reply);
    @Override
        .maxConnectionIdle(15, TimeUnit.SECONDS)

import java.io.IOException;
    int port = 50051;
   * Await termination on the main thread since the grpc library uses daemon threads.

    // permitKeepAliveWithoutCalls: Allow pings even when there are no active streams.

  private void blockUntilShutdown() throws InterruptedException {
      @Override
    // values based on your real environment):
    // Set to an appropriate value in reality, e.g. (10, TimeUnit.SECONDS).

    final KeepAliveServer server = new KeepAliveServer();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
   */

  }
 * See the License for the specific language governing permissions and
  }
    // keepAliveTime: Ping the client if it is idle for 5 seconds to ensure the connection is
      responseObserver.onCompleted();
 * Server that manages startup/shutdown of a keep alive server.
    // Use JAVA_OPTS=-Djava.util.logging.config.file=logging.properties to see keep alive ping
/*
 */
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();

 * limitations under the License.
  private void stop() throws InterruptedException {
        }
    });
        .permitKeepAliveTime(5, TimeUnit.SECONDS)
        } catch (InterruptedException e) {
    }
    // keepAliveTimeout: Wait 1 second for the ping ack before assuming the connection is dead.
    server.blockUntilShutdown();
    // frames.
 * Unless required by applicable law or agreed to in writing, software
  }
      public void run() {
    /* The port on which the server should run */
    // maxConnectionAge: If any connection is alive for more than 30 seconds, send a GOAWAY.
        System.err.println("*** server shut down");
import io.grpc.Server;
    // connection.
    // Start a server with the following configurations (demo only, you should set more appropriate
import java.util.concurrent.TimeUnit;
        .keepAliveTime(5, TimeUnit.SECONDS)
        .maxConnectionAgeGrace(5, TimeUnit.SECONDS)

import io.grpc.examples.helloworld.HelloRequest;
import io.grpc.stub.StreamObserver;
package io.grpc.examples.keepalive;
        .build()
    if (server != null) {

  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    }
import io.grpc.examples.helloworld.HelloReply;
  private static final Logger logger = Logger.getLogger(KeepAliveServer.class.getName());
   * Main launches the server from the command line.
 * distributed under the License is distributed on an "AS IS" BASIS,
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
 *
      server.awaitTermination();
    // maxConnectionIdle: If a client is idle for 15 seconds, send a GOAWAY.
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
        .maxConnectionAge(30, TimeUnit.SECONDS)
        try {
 *
  public static void main(String[] args) throws IOException, InterruptedException {
 * Copyright 2023 The gRPC Authors
    // permitKeepAliveTime: If a client pings more than once every 5 seconds, terminate the
   */
          e.printStackTrace(System.err);
  /**
    // maxConnectionAgeGrace: Allow 5 seconds for pending RPCs to complete before forcibly closing
}
    // still active. Set to an appropriate value in reality, e.g. in minutes.
    server.start();
  /**
          KeepAliveServer.this.stop();
  private void start() throws IOException {
 * Licensed under the Apache License, Version 2.0 (the "License");

  private Server server;
import io.grpc.Grpc;
    logger.info("Server started, listening on " + port);
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.InsecureServerCredentials;

        .addService(new GreeterImpl())
    if (server != null) {
        .permitKeepAliveWithoutCalls(true)
        .keepAliveTimeout(1, TimeUnit.SECONDS)
import io.grpc.examples.helloworld.GreeterGrpc;
  }
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
/**
    // More details see: https://github.com/grpc/proposal/blob/master/A9-server-side-conn-mgt.md
    }
 * you may not use this file except in compliance with the License.
public class KeepAliveServer {
import java.util.logging.Logger;
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
    Runtime.getRuntime().addShutdownHook(new Thread() {
  }
 */
 *

    // connections.
 * You may obtain a copy of the License at
