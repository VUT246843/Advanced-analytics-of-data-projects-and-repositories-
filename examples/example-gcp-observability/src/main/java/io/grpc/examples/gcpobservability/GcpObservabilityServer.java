/*
 *
    server.start();
import java.util.concurrent.TimeUnit;
        }
      responseObserver.onCompleted();
  }
 */
  }
    int port = 50051;
import io.grpc.Server;
import io.grpc.examples.helloworld.GreeterGrpc;


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();

    logger.info("Server started, listening on " + port);
    }
    final GcpObservabilityServer server = new GcpObservabilityServer();
          server.stop();
 * You may obtain a copy of the License at
        } catch (InterruptedException e) {
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
 *

    @Override
 * Unless required by applicable law or agreed to in writing, software
   */
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static final Logger logger = Logger.getLogger(GcpObservabilityServer.class.getName());
import java.io.IOException;
        .addService(new GreeterImpl())
import io.grpc.examples.helloworld.HelloRequest;
  private void start() throws IOException {
  private void blockUntilShutdown() throws InterruptedException {
 * See the License for the specific language governing permissions and
        // Shut down observability
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);

import io.grpc.examples.helloworld.HelloReply;


      responseObserver.onNext(reply);
    if (server != null) {
import io.grpc.gcp.observability.GcpObservability;
    if (server != null) {
import io.grpc.Grpc;
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
  }
      server.awaitTermination();
public class GcpObservabilityServer {
package io.grpc.examples.gcpobservability;
      public void run() {
  public static void main(String[] args) throws IOException, InterruptedException {
import io.grpc.stub.StreamObserver;
      @Override

    });
  /**
          e.printStackTrace(System.err);
 * logs, metrics and traces based on the configuration.
        observability.close();
 */
 * limitations under the License.
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
  private void stop() throws InterruptedException {
/**
    // Initialize observability
    }
import java.util.logging.Logger;
    Runtime.getRuntime().addShutdownHook(new Thread() {
 * Copyright 2023 The gRPC Authors


  private Server server;
 * Observability server that manages startup/shutdown of a {@code Greeter} server and generates
}
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
        System.err.println("*** server shut down");
   * Main launches the server from the command line.
    server.blockUntilShutdown();
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
    }
        .build()

 *
 * you may not use this file except in compliance with the License.
  }
        .start();
        try {
    GcpObservability observability = GcpObservability.grpcInit();

import io.grpc.InsecureServerCredentials;
