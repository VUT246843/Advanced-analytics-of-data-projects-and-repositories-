import io.grpc.examples.helloworld.HelloRequest;
 *
 * Copyright 2020 The gRPC Authors
      @Override
          e.printStackTrace(System.err);
import java.util.concurrent.TimeUnit;
   */
import java.text.DecimalFormat;
        .addService(new GreeterImpl())
public class RetryingHelloWorldServer {
 * See the License for the specific language governing permissions and
    AtomicInteger retryCounter = new AtomicInteger(0);
 * limitations under the License.
        }
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        System.err.println("*** shutting down gRPC server since JVM is shutting down");

  private static final Random random = new Random();
import io.grpc.Status;
    if (server != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (server != null) {

        System.err.println("*** server shut down");
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
  private Server server;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private void blockUntilShutdown() throws InterruptedException {
  private static final Logger logger = Logger.getLogger(RetryingHelloWorldServer.class.getName());
      int count = retryCounter.incrementAndGet();

  /**
  }
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    }
    Runtime.getRuntime().addShutdownHook(new Thread() {
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);

   * Await termination on the main thread since the grpc library uses daemon threads.
  }
            .withDescription("Greeter temporarily unavailable...").asRuntimeException());

 * you may not use this file except in compliance with the License.
        } catch (InterruptedException e) {
      } else {

        logger.info("Returning successful Hello response, count: " + count);
  public static void main(String[] args) throws IOException, InterruptedException {

import io.grpc.examples.helloworld.HelloReply;
    /* The port on which the server should run */
 * A HelloWorld server that responds to requests with UNAVAILABLE with a given percentage.
    logger.info("Responding as UNAVAILABLE to " + df.format(UNAVAILABLE_PERCENTAGE) + " requests");
    logger.info("Server started, listening on " + port);

   * Main launches the server from the command line.
          RetryingHelloWorldServer.this.stop();
    DecimalFormat df = new DecimalFormat("#%");
      public void run() {
  /**
    server.blockUntilShutdown();
import java.util.logging.Logger;
 * Unless required by applicable law or agreed to in writing, software
/*
  private void start() throws IOException {
        responseObserver.onNext(reply);
 *
        HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + request.getName()).build();
  }
import java.io.IOException;
    }
  private void stop() throws InterruptedException {

import io.grpc.examples.helloworld.GreeterGrpc;
      if (random.nextFloat() < UNAVAILABLE_PERCENTAGE) {
        .build()
 */
import io.grpc.Server;

  }
import java.util.concurrent.atomic.AtomicInteger;
      server.awaitTermination();
  private static final float UNAVAILABLE_PERCENTAGE = 0.5F;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.Grpc;
      }
 *
        responseObserver.onCompleted();
import io.grpc.stub.StreamObserver;
   */
    }
package io.grpc.examples.retrying;
import io.grpc.InsecureServerCredentials;
    server.start();
        .start();
    int port = 50051;
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
        try {
/**
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
import java.util.Random;
    final RetryingHelloWorldServer server = new RetryingHelloWorldServer();
      }
        logger.info("Returning stubbed UNAVAILABLE error. count: " + count);

    @Override
 * You may obtain a copy of the License at
        responseObserver.onError(Status.UNAVAILABLE
 */
}
    });
