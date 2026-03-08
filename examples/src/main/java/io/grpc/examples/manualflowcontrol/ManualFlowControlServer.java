        // Give gRPC a StreamObserver that can observe and process incoming requests.
        }
 * limitations under the License.
                  Status.UNKNOWN.withDescription("Error handling request").withCause(throwable).asException());
        //
          int cnt = 0;
            // Process the request and send a response or an error.
      }
            } catch (Throwable throwable) {

              // Simulate server "work"
          @Override
        // Note: the onReadyHandler's invocation is serialized on the same thread pool as the incoming StreamObserver's
import io.grpc.ServerBuilder;
                // buffer space, and isReady() will turn false. When the receive buffer has sufficiently drained,
                serverCallStreamObserver.request(1);
        } catch (InterruptedException e) {
              wasReady = true;
    StreamingGreeterGrpc.StreamingGreeterImplBase svc = new StreamingGreeterGrpc.StreamingGreeterImplBase() {
        .forPort(50051)
import io.grpc.Status;
      Logger.getLogger(ManualFlowControlServer.class.getName());
                // cycling through the loop of onNext() -> request(1)...onNext() -> request(1)... until the client runs

              // Accept and enqueue the request.
  public static void main(String[] args) throws InterruptedException, IOException {
 * Copyright 2017 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
          public void onNext(HelloRequest request) {
          @Override
    Runtime.getRuntime().addShutdownHook(new Thread() {
              responseObserver.onError(
      public void run() {
            (ServerCallStreamObserver<HelloReply>) responseObserver;
    };
}
            }
        .addService(svc)
        .start();
  private static final Logger logger =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          }
          @Override
              // the receive buffer has enough free space to receive more messages. Calling request() serves to prime
            responseObserver.onCompleted();
      @Override

 *
        final OnReadyHandler onReadyHandler = new OnReadyHandler();
 * you may not use this file except in compliance with the License.
                // If not, note that back-pressure has begun.
            }
  }
              // the message pump.
 *     http://www.apache.org/licenses/LICENSE-2.0
              responseObserver.onNext(reply);
          e.printStackTrace(System.err);
    final Server server = ServerBuilder
      }
            // End the response stream if the client presents an error.

          public void onCompleted() {
                // the message pump.
          // toggles isReady() from false to true while onNext() is executing, but before onNext() checks isReady(),

        // onNext(), onError(), and onComplete() handlers. Blocking the onReadyHandler will prevent additional messages
              Thread.sleep(sleepMillis);
              logger.info("<-- " + message);
              String name = request.getName();
        // stream's flow control using the response stream's observer, but this is the way it is.
                // Signal the sender to send another request. As long as isReady() stays true, the server will keep
              logger.info("--> " + name);
            responseObserver.onCompleted();
        return new StreamObserver<HelloRequest>() {
        // Set up manual flow control for the request stream. It feels backwards to configure the request
          }
        // Set up a back-pressure-aware consumer for the request stream. The onReadyHandler will be invoked

 * distributed under the License is distributed on an "AS IS" BASIS,
              String message = "Hello " + name;
          private boolean wasReady = false;
                // If request() was called here with the argument of more than 1, the server might runs out of receive
    server.awaitTermination();
              // Send a response.
 * You may obtain a copy of the License at
        };
public class ManualFlowControlServer {
          }
            try {

package io.grpc.examples.manualflowcontrol;
import io.grpc.stub.ServerCallStreamObserver;

import java.util.logging.Logger;
          // request(1) would be called twice - once by onNext() and once by the onReady() scheduled during onNext()'s
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Server;
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
              logger.info("READY");
            if (serverCallStreamObserver.isReady() && !wasReady) {
        final ServerCallStreamObserver<HelloReply> serverCallStreamObserver =

        }
import java.util.concurrent.TimeUnit;
          public void onError(Throwable t) {
import io.grpc.stub.StreamObserver;

 * See the License for the specific language governing permissions and
                //
      public StreamObserver<HelloRequest> sayHelloStreaming(final StreamObserver<HelloReply> responseObserver) {
    logger.info("Listening on " + server.getPort());
          }
                // out of messages and ends the loop (via onCompleted()).


          public void run() {

 *
        serverCallStreamObserver.disableAutoRequest();
            logger.info("COMPLETED");
                onReadyHandler.wasReady = false;
          // execution.
              int sleepMillis = ++cnt % 20 == 0 ? 2000 : 100;
          // Guard against spurious onReady() calls caused by a race between onNext() and onReady(). If the transport
    // Service class implementation
          @Override
        // when the consuming side has enough buffer space to receive more messages.
/*
            // Signal the end of work when the client ends the request stream.
 */

    });
        System.err.println("Shutting down");
            t.printStackTrace();
                // isReady() will turn true, and the serverCallStreamObserver's onReadyHandler will be called to restart
              if (serverCallStreamObserver.isReady()) {
 *
              serverCallStreamObserver.request(1);
              }
        // from being processed by the incoming StreamObserver. The onReadyHandler must return in a timely manner or
        class OnReadyHandler implements Runnable {
      @Override
        // else message processing throughput will suffer.
import java.io.IOException;
              // Signal the request sender to send one message. This happens when isReady() turns true, signaling that
        .build()
              HelloReply reply = HelloReply.newBuilder().setMessage(message).build();
        serverCallStreamObserver.setOnReadyHandler(onReadyHandler);
              throwable.printStackTrace();
              } else {

        try {

          server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
              // Check the provided ServerCallStreamObserver to see if it is still ready to accept more messages.
