      responseObserver.onCompleted();
      @Override
import io.grpc.InsecureServerCredentials;
import io.grpc.examples.helloworld.GreeterGrpc;
 * Copyright 2023 The gRPC Authors
        .intercept(new OAuth2ServerInterceptor())
    if (server != null) {
    });
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
    logger.info("Server started, listening on " + port);
 *
  }
   */
      }
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
  private void blockUntilShutdown() throws InterruptedException {
    this.port = port;
  }
   */
    server.blockUntilShutdown();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
    if (server != null) {
    if (args.length > 0) {

  public AuthServer(int port) {
  }
   * Await termination on the main thread since the grpc library uses daemon threads.
      // get client id added to context by interceptor
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static final Logger logger = Logger.getLogger(AuthServer.class.getName());
import io.grpc.stub.StreamObserver;
  }
import io.grpc.Server;
  public static void main(String[] args) throws IOException, InterruptedException {
      server.awaitTermination();
        .start();
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
package io.grpc.examples.oauth;
  private void stop() {
  }

import io.grpc.examples.helloworld.HelloReply;
      String clientId = Constant.CLIENT_ID_CONTEXT_KEY.get();

 */
        .addService(new GreeterImpl())
    @Override
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
  private void start() throws IOException {
  /**
  private int port;
 *
      port = Integer.parseInt(args[0]);


  /**
    int port = 50051; // default

 * {@link OAuth2ServerInterceptor} to intercept the OAuth2 token passed.
  }
        .build()
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
        System.err.println("*** server shut down");
 *
  private Server server;
        AuthServer.this.stop();

 */
/**
import io.grpc.Grpc;
      logger.info("Processing request from " + clientId);
 * Server that manages startup/shutdown of a {@code Greeter} server. This also uses a
   * Main launches the server from the command line.
public class AuthServer {
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello, " + req.getName()).build();

 * you may not use this file except in compliance with the License.
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    Runtime.getRuntime().addShutdownHook(new Thread() {
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.

}
import java.io.IOException;
import java.util.logging.Logger;


      responseObserver.onNext(reply);
      public void run() {
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
    // The port on which the server should run
      server.shutdown();
 * You may obtain a copy of the License at

    server.start();
    }
    final AuthServer server = new AuthServer(port);

import io.grpc.examples.helloworld.HelloRequest;
