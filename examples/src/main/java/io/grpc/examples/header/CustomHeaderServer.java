  /* The port on which the server should run */
  }

 */
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
    }
      server.awaitTermination();
import io.grpc.InsecureServerCredentials;
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
/**
  private void stop() throws InterruptedException {
  private static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
import java.io.IOException;

          e.printStackTrace(System.err);
  private void blockUntilShutdown() throws InterruptedException {
import io.grpc.Grpc;
 * distributed under the License is distributed on an "AS IS" BASIS,

        try {
 * you may not use this file except in compliance with the License.
  }
  public static void main(String[] args) throws IOException, InterruptedException {
        }
 *
 * You can get and response any header in {@link io.grpc.examples.header.HeaderServerInterceptor}.

 * You may obtain a copy of the License at
 * Copyright 2015 The gRPC Authors
 * A simple server that like {@link io.grpc.examples.helloworld.HelloWorldServer}.
  }
        .build()
 *
 * Unless required by applicable law or agreed to in writing, software
    }
    server.start();
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
   */
   */
  /**
public class CustomHeaderServer {
    });
    @Override
import io.grpc.Server;

      responseObserver.onCompleted();
    }
  }
import java.util.concurrent.TimeUnit;
  private void start() throws IOException {
        .start();

    if (server != null) {
    logger.info("Server started, listening on " + PORT);
    Runtime.getRuntime().addShutdownHook(new Thread() {
import io.grpc.examples.helloworld.HelloRequest;
import io.grpc.examples.helloworld.HelloReply;
    server.blockUntilShutdown();
  private static final Logger logger = Logger.getLogger(CustomHeaderServer.class.getName());
      responseObserver.onNext(reply);

      public void run() {
 * Licensed under the Apache License, Version 2.0 (the "License");
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.examples.header;

   * Await termination on the main thread since the grpc library uses daemon threads.
 */
          CustomHeaderServer.this.stop();
import io.grpc.examples.helloworld.GreeterGrpc;
 *
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
      }
   * Main launches the server from the command line.
    server = Grpc.newServerBuilderForPort(PORT, InsecureServerCredentials.create())
    if (server != null) {
      @Override
import io.grpc.stub.StreamObserver;

 * limitations under the License.
        .addService(ServerInterceptors.intercept(new GreeterImpl(), new HeaderServerInterceptor()))

  }
        } catch (InterruptedException e) {
  /**
  private Server server;
 * See the License for the specific language governing permissions and
/*
import io.grpc.ServerInterceptors;
        System.err.println("*** server shut down");
  private static final int PORT = 50051;
    final CustomHeaderServer server = new CustomHeaderServer();
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.logging.Logger;
