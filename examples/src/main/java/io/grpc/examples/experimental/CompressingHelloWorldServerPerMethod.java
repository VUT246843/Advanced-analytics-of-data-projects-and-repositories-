 *

  }
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
 * You may obtain a copy of the License at
import java.io.IOException;
        System.err.println("*** server shut down");
  /**
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
 * distributed under the License is distributed on an "AS IS" BASIS,
    server.start();
package io.grpc.examples.experimental;
      @Override
 * See the License for the specific language governing permissions and
  private void start() throws IOException {
  private Server server;
    logger.info("Server started, listening on " + port);
  }
      responseObserver.setCompression("gzip");
import io.grpc.stub.StreamObserver;

    /* The port on which the server should run */
import io.grpc.Server;
 * that enables compressed responses for only particular methods
 * Licensed under the Apache License, Version 2.0 (the "License");
    Runtime.getRuntime().addShutdownHook(new Thread() {

      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();

 *     http://www.apache.org/licenses/LICENSE-2.0
    if (server != null) {
    }
    });
 *

 * Copyright 2019 The gRPC Authors
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
public class CompressingHelloWorldServerPerMethod {
  }
import java.util.logging.Logger;
  private static final Logger logger = Logger.getLogger(CompressingHelloWorldServerPerMethod.class.getName());
import io.grpc.Grpc;

   */
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
    server.blockUntilShutdown();

 */
/*
 * Unless required by applicable law or agreed to in writing, software
import java.util.concurrent.TimeUnit;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.examples.helloworld.HelloRequest;

  private void stop() throws InterruptedException {
    @Override
  private void blockUntilShutdown() throws InterruptedException {
          e.printStackTrace(System.err);
    }
          CompressingHelloWorldServerPerMethod.this.stop();
        try {
 * Server that manages startup/shutdown of a {@code Greeter} server
      ServerCallStreamObserver<HelloReply> responseObserver =
  }
 */
import io.grpc.examples.helloworld.GreeterGrpc;
      }

  public static void main(String[] args) throws IOException, InterruptedException {
import io.grpc.InsecureServerCredentials;
        .start();
      responseObserver.onCompleted();

    int port = 50051;
      server.awaitTermination();
    if (server != null) {
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> plainResponseObserver) {
        .addService(new GreeterImpl())
    CompressingHelloWorldServerPerMethod server = new CompressingHelloWorldServerPerMethod();
  }
        } catch (InterruptedException e) {
      public void run() {
import io.grpc.examples.helloworld.HelloReply;
 * limitations under the License.
      /* This line by itself enables compression for the response */

   * Main launches the server from the command line.
import io.grpc.stub.ServerCallStreamObserver;
}
        }
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
  /**
   */
/**
 *
   * Await termination on the main thread since the grpc library uses daemon threads.
 * you may not use this file except in compliance with the License.
          (ServerCallStreamObserver<HelloReply>) plainResponseObserver;
        .build()
    }
      responseObserver.onNext(reply);
