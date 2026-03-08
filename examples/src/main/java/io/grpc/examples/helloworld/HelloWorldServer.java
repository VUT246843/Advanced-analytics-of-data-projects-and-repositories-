  private void stop() throws InterruptedException {
    @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
    logger.info("Server started, listening on " + port);
    ExecutorService executor = Executors.newFixedThreadPool(2);
  public static void main(String[] args) throws IOException, InterruptedException {
     * The appropriate number of threads varies heavily between applications.
  /**

  private Server server;
   * Await termination on the main thread since the grpc library uses daemon threads.
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.io.IOException;
import io.grpc.Server;
    Runtime.getRuntime().addShutdownHook(new Thread() {
   */
        }
package io.grpc.examples.helloworld;
        .start();
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
 */
      responseObserver.onNext(reply);
 * Copyright 2015 The gRPC Authors
 * You may obtain a copy of the License at
    }
public class HelloWorldServer {
    server.start();
          HelloWorldServer.this.stop();
/**

import java.util.concurrent.TimeUnit;
import io.grpc.InsecureServerCredentials;
 * See the License for the specific language governing permissions and
    });
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
    /* The port on which the server should run */
 */
    if (server != null) {
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
    }
        .addService(new GreeterImpl())
          if (server != null) {

  /**
    int port = 50051;
/*
        .executor(executor)
     * By default gRPC uses a global, shared Executor.newCachedThreadPool() for gRPC callbacks into
  }
            server.shutdownNow();
 * Unless required by applicable law or agreed to in writing, software
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
        try {
    final HelloWorldServer server = new HelloWorldServer();

 * limitations under the License.
  }

import java.util.concurrent.Executors;
     */
      server.awaitTermination();
import io.grpc.Grpc;
     * application uses for processing and let RPCs queue when the CPU is saturated.
   */
  }

  private void start() throws IOException {
  private void blockUntilShutdown() throws InterruptedException {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      @Override
 *
          e.printStackTrace(System.err);
  }
  private static final Logger logger = Logger.getLogger(HelloWorldServer.class.getName());
 *
import java.util.logging.Logger;
     * Async application code generally does not need more threads than CPU cores.
        } finally {
    if (server != null) {
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
 * you may not use this file except in compliance with the License.
import java.util.concurrent.ExecutorService;

  }
        } catch (InterruptedException e) {

        System.err.println("*** server shut down");

    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
 * Server that manages startup/shutdown of a {@code Greeter} server.
import io.grpc.stub.StreamObserver;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Main launches the server from the command line.
        .build()
    }
      public void run() {
}
 *
     * created if there are many RPCs. It is often better to limit the number of threads your
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    server.blockUntilShutdown();
      }
          }
     * your application. This is convenient, but can cause an excessive number of threads to be
    /*
          executor.shutdown();
      responseObserver.onCompleted();
