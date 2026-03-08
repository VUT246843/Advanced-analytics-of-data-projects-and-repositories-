import io.grpc.ServerServiceDefinition;
    @Override

  private void stop() throws InterruptedException {
                  new UnaryMethod<HelloRequest, HelloReply>() {
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
/**
          .builder(GreeterGrpc.getServiceDescriptor().getName())
    server.blockUntilShutdown();
 *
 * need to do this.  This code is not intended to be a production-ready implementation, since JSON
                    public void invoke(
  private static class GreeterImpl implements BindableService {
 * Copyright 2016 The gRPC Authors
  }
        .start();

import java.io.IOException;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * encoding is slow.  Additionally, JSON serialization as implemented may be not resilient to
                    @Override

    if (server != null) {
 * You may obtain a copy of the License at
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
      responseObserver.onNext(reply);
   * Main launches the server from the command line.
          .addMethod(HelloJsonClient.HelloJsonStub.METHOD_SAY_HELLO,
 * https://groups.google.com/forum/#!forum/grpc-io
  }
          HelloJsonServer.this.stop();
import io.grpc.Server;

        }
 */

import io.grpc.examples.helloworld.HelloRequest;
        System.err.println("*** server shut down");

   */
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
  private Server server;
import io.grpc.Grpc;
 *
    public ServerServiceDefinition bindService() {
    /* The port on which the server should run */


 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.examples.advanced;
 * Server that manages startup/shutdown of a {@code Greeter} server.
  private static final Logger logger = Logger.getLogger(HelloJsonServer.class.getName());
 * See the License for the specific language governing permissions and
  private void blockUntilShutdown() throws InterruptedException {
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
                      sayHello(request, responseObserver);
import io.grpc.BindableService;
    Runtime.getRuntime().addShutdownHook(new Thread() {
    server.start();
        try {
import io.grpc.examples.helloworld.GreeterGrpc;
 * Unless required by applicable law or agreed to in writing, software
    }
          .build();
                    }
 * <p>If you are considering implementing your own serialization logic, contact the grpc team at
 *
    }
  /**
 * limitations under the License.
      server.awaitTermination();
    if (server != null) {
import io.grpc.stub.StreamObserver;
    });

import java.util.concurrent.TimeUnit;

 * malicious input.
  }
import io.grpc.InsecureServerCredentials;
          e.printStackTrace(System.err);
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
 * <p>This is an advanced example of how to swap out the serialization logic.  Normal users do not
   */
  }
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
                  }))
  public static void main(String[] args) throws IOException, InterruptedException {
    private void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
      return io.grpc.ServerServiceDefinition
import java.util.logging.Logger;
public class HelloJsonServer {
  /**
      public void run() {
        .build()
    }
 * you may not use this file except in compliance with the License.
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
  }
        } catch (InterruptedException e) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    final HelloJsonServer server = new HelloJsonServer();
/*
    int port = 50051;
import io.grpc.examples.helloworld.HelloReply;
      @Override
      }
 */
        .addService(new GreeterImpl())
                        HelloRequest request, StreamObserver<HelloReply> responseObserver) {
}
   * Await termination on the main thread since the grpc library uses daemon threads.
              asyncUnaryCall(

import io.grpc.stub.ServerCalls.UnaryMethod;
 *
      responseObserver.onCompleted();

    logger.info("Server started, listening on " + port);
  private void start() throws IOException {
 *
