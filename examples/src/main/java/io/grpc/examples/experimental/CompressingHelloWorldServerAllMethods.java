        System.err.println("*** shutting down gRPC server since JVM is shutting down");
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
        try {
      }
 *
  }
    }
    int port = 50051;
  private void start() throws IOException {
      responseObserver.onNext(reply);
   * Await termination on the main thread since the grpc library uses daemon threads.
          }
import io.grpc.InsecureServerCredentials;
import io.grpc.ServerInterceptor;
import java.util.concurrent.TimeUnit;
          public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call, Metadata headers,
import io.grpc.Grpc;
import io.grpc.ServerCallHandler;
        .intercept(new ServerInterceptor() {
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
        .build()
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at


    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
    server.start();
 *
   * Main launches the server from the command line.
 */
import io.grpc.ServerCall.Listener;
    }
          @Override
  public static void main(String[] args) throws IOException, InterruptedException {
 */
 * Copyright 2019 The gRPC Authors
        })
        .addService(new GreeterImpl())
        .start();
  private Server server;

  private void stop() throws InterruptedException {
/*
          e.printStackTrace(System.err);
   */
      public void run() {
  private static final Logger logger = Logger.getLogger(CompressingHelloWorldServerAllMethods.class.getName());
    CompressingHelloWorldServerAllMethods server = new CompressingHelloWorldServerAllMethods();
            call.setCompression("gzip");
    });
import io.grpc.Server;
  }
   */

          CompressingHelloWorldServerAllMethods.this.stop();
 * Unless required by applicable law or agreed to in writing, software
      responseObserver.onCompleted();
        }
import io.grpc.stub.StreamObserver;
    @Override
}

 * you may not use this file except in compliance with the License.
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.Metadata;
/**
import java.io.IOException;
import io.grpc.examples.helloworld.GreeterGrpc;
      @Override
  private void blockUntilShutdown() throws InterruptedException {

import java.util.logging.Logger;
    if (server != null) {
    }
 *
        /* This method call adds the Interceptor to enable compressed server responses for all RPCs */
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
 * Licensed under the Apache License, Version 2.0 (the "License");
            return next.startCall(call, headers);
  /**
              ServerCallHandler<ReqT, RespT> next) {
    Runtime.getRuntime().addShutdownHook(new Thread() {

        } catch (InterruptedException e) {
    if (server != null) {


 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
 * See the License for the specific language governing permissions and
  }
import io.grpc.ServerCall;
        System.err.println("*** server shut down");
import io.grpc.examples.helloworld.HelloRequest;
    logger.info("Server started, listening on " + port);
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    /* The port on which the server should run */

package io.grpc.examples.experimental;
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
 * Server that manages startup/shutdown of a {@code Greeter} server
public class CompressingHelloWorldServerAllMethods {
      server.awaitTermination();

  }
    server.blockUntilShutdown();
 * with an interceptor to enable compression for all responses.
 * limitations under the License.
