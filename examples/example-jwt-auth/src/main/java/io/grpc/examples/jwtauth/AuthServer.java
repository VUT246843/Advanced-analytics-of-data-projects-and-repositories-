
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
    if (server != null) {
  private Server server;
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
        .addService(new GreeterImpl())
        AuthServer.this.stop();
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {

 * distributed under the License is distributed on an "AS IS" BASIS,
   * Await termination on the main thread since the grpc library uses daemon threads.
    final AuthServer server = new AuthServer(port);
        .build()
    @Override
  }
    server.blockUntilShutdown();
import io.grpc.InsecureServerCredentials;
import io.grpc.examples.helloworld.GreeterGrpc;
      port = Integer.parseInt(args[0]);
    logger.info("Server started, listening on " + port);
    });
  }
  public AuthServer(int port) {
  /**
  }
/*

 * Copyright 2019 The gRPC Authors
}
 * JwtServerInterceptor} to intercept the JWT token passed

      HelloReply reply = HelloReply.newBuilder().setMessage("Hello, " + req.getName()).build();
 *
      responseObserver.onNext(reply);
  private static final Logger logger = Logger.getLogger(AuthServer.class.getName());
      @Override
   * Main launches the server from the command line.
   */
    int port = 50051; // default
  }
    this.port = port;
    }
import io.grpc.examples.helloworld.HelloRequest;

    }
  private void blockUntilShutdown() throws InterruptedException {
package io.grpc.examples.jwtauth;
 * Licensed under the Apache License, Version 2.0 (the "License");

  private void start() throws IOException {
        System.err.println("*** server shut down");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      server.shutdown();
 * you may not use this file except in compliance with the License.

public class AuthServer {
  /**
        .intercept(new JwtServerInterceptor())  // add the JwtServerInterceptor
    Runtime.getRuntime().addShutdownHook(new Thread() {
import io.grpc.Server;
      public void run() {
/**
import java.util.logging.Logger;

      server.awaitTermination();
    if (server != null) {
import io.grpc.Grpc;
    server.start();
    }
  }

      responseObserver.onCompleted();
import io.grpc.examples.helloworld.HelloReply;
    if (args.length > 0) {
 * Server that manages startup/shutdown of a {@code Greeter} server. This also uses a {@link
 * Unless required by applicable law or agreed to in writing, software

 *
      }
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
  private void stop() {

 */
   */
 *
    }
import java.io.IOException;

      String clientId = Constant.CLIENT_ID_CONTEXT_KEY.get();
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
import io.grpc.stub.StreamObserver;
 *     http://www.apache.org/licenses/LICENSE-2.0

      // get client id added to context by interceptor
  public static void main(String[] args) throws IOException, InterruptedException {
 */
    // The port on which the server should run
  private int port;
  }
        .start();
      logger.info("Processing request from " + clientId);
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
 * limitations under the License.
