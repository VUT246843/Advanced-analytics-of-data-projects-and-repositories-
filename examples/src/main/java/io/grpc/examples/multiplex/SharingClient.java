import io.grpc.examples.echo.EchoGrpc;
    greeterStub2 = GreeterGrpc.newBlockingStub(channel);
      }
      throws InterruptedException {
 * You may obtain a copy of the License at
  }
        System.err.println("  target  The server to connect to. Defaults to " + target);
      // Receiving happens asynchronously
    Thread.sleep(1000);
  public void greet1(String name) throws InterruptedException {

   * Greet server. If provided, the first element of {@code args} is the name to use in the
  private final GreeterGrpc.GreeterBlockingStub greeterStub1;
 *     http://www.apache.org/licenses/LICENSE-2.0
      public void onCompleted() {
      System.out.println(echoInput.toString());
   */
    if (args.length > 1) {

    // and reusable. It is common to create channels at the beginning of your application and reuse
    // The logic that gets called by the framework during the RPC's lifecycle
    }

import io.grpc.ManagedChannel;

import java.util.Random;
  private void greet(String name, GreeterGrpc.GreeterBlockingStub stub, String stubName)
import io.grpc.StatusRuntimeException;

    try {

 *
 * you may not use this file except in compliance with the License.
import io.grpc.examples.echo.EchoResponse;
    // use TLS, use TlsChannelCredentials instead.
    // pause to allow interleaving
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
import javax.annotation.Nullable;
 * A client that shares a channel across multiple stubs to a single service and across services
    greeterStub1 = GreeterGrpc.newBlockingStub(channel);

    // Allow passing in the user and target strings as command line arguments
      this.responseObserver = responseObserver;
      System.out.println(resultStr);
    System.out.println("Will try to greet " + name + " using " + stubName);

  }
      user = args[0];
import java.util.logging.Logger;
    new Thread(new Runnable() {
          }

      response = stub.sayHello(request);

 * Licensed under the Apache License, Version 2.0 (the "License");
      if (!future.isDone()) {
 * limitations under the License.
      if ("--help".equals(args[0])) {
    // Passing Channels to code makes code easier to test and makes it easier to reuse Channels.
            requestObserver.onNext(req);
      }
    }
    // For the example we use plaintext insecure credentials to avoid needing TLS certificates. To
import java.util.logging.Level;
      client.greet1(user + " the humble");
  private class StreamingFuture<RespT> extends AbstractFuture<RespT> {
        valuesReceived.add(response.getMessage());
    List<String> valuesReceived = new ArrayList<>();
    System.out.println("Greeting: " + response.getMessage());
    @Override
        future.setException(t);
import com.google.common.collect.ImmutableList;

        StreamObserver<EchoRequest> requestObserver =


      public void onNext(EchoResponse response) {
      // resources the channel should be shut down when it will no longer be used. If it may be used
  }
      client.greet2(user + " the lesser");

      client.greet1(user + " the great");
    protected boolean setException(Throwable throwable) {
}
  public void greet2(String name) throws InterruptedException {
import com.google.common.util.concurrent.AbstractFuture;
    // them until the application shuts down.
            // Sleep for a bit before sending the next one.
    private StreamObserver<EchoResponse> responseObserver = null;
        System.exit(1);
            System.out.println("Sending an echo request for: " + curValue);
    } catch (StatusRuntimeException e) {
import java.util.List;
  }
package io.grpc.examples.multiplex;
    // 'channel' here is a Channel, not a ManagedChannel, so it is not this code's responsibility to
import java.util.ArrayList;
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
 * Unless required by applicable law or agreed to in writing, software
      System.out.println("The echo requests and results were:");
    @Override
  }
          requestObserver.onError(e);
        } catch (InterruptedException e) {
    greet(name, greeterStub1, "greeter #1");

        future.set(valuesReceived);
    String target = "localhost:50051";
    }
    String user = "world";



      if (responseObserver != null) {
      String resultStr = future.get(1, TimeUnit.MINUTES).toString();
      @Override
    future.setObserver(responseObserver);
/**

import io.grpc.examples.helloworld.GreeterGrpc;
      return super.set(resp);
 * See the License for the specific language governing permissions and
    greet(name, greeterStub2, "greeter #2");
 */
        logger.warning("Echo Failed: {0}" + Status.fromThrowable(t));
    // These are needed for visibility from the parent object
public class SharingClient {
  }
import io.grpc.Grpc;
        requestObserver.onCompleted();
import java.util.concurrent.TimeUnit;
      }
    return future;
        .build();
    @Override

 * Copyright 2023 The gRPC Authors
    if (args.length > 0) {
          Thread.currentThread().interrupt();
    } finally {
import io.grpc.examples.echo.EchoRequest;
   * greeting. The second argument is the target server.
/*
        }
      return;
 */
    }).start();
            echoStub.bidirectionalStreamingEcho(responseObserver);


        System.err.println("");
        } catch (RuntimeException e) {
      }
    HelloReply response;
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    }
import io.grpc.Channel;

      target = args[1];
import io.grpc.examples.helloworld.HelloWorldClient;
    //
    // Access a service running on the local machine on port 50051
      @Override
      @Override

        System.out.println("Server acknowledged end of echo stream.");
      SharingClient client = new SharingClient(channel);
      }

  public StreamingFuture<List<String>> initiateEchos(List<String> valuesToSend) {

 * being provided by one server process.

      StreamingFuture<List<String>> future = client.initiateEchos(echoInput);
    protected boolean set(@Nullable RespT resp) {

            EchoRequest req = EchoRequest.newBuilder().setMessage(curValue).build();

    // shut it down.
import io.grpc.stub.StreamObserver;
    StreamObserver<EchoResponse> responseObserver = new StreamObserver<EchoResponse>() {
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
          return;
    try {
        System.out.println("Received an echo: " + response.getMessage());
      public void onError(Throwable t) {
          requestObserver.onError(e);
  private Random random = new Random();
import io.grpc.Status;
        // Mark the end of requests
      }
          // Cancel RPC
      HelloWorldClient.class.getName());
        try {
 *
    }
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();

      // ManagedChannels use resources like threads and TCP connections. To prevent leaking these
    }
        responseObserver.onError(Status.ABORTED.asException());
          for (String curValue : valuesToSend) {
            Thread.sleep(random.nextInt(1000) + 500);

        System.err.println("Usage: [name [target]]");
    }
    protected void interruptTask() {
  private final EchoGrpc.EchoStub echoStub;
import io.grpc.InsecureChannelCredentials;

  /** Construct client for accessing HelloWorld server using the existing channel. */
  private final GreeterGrpc.GreeterBlockingStub greeterStub2;
  private static final Logger logger = Logger.getLogger(
  public static void main(String[] args) throws Exception {
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
      public void run() {
  public SharingClient(Channel channel) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // again leave it running.
          throw e;
        System.err.println("Streaming rpc failed to complete in 1 minute");
  }
  /** Say hello to server. */
    }
import io.grpc.examples.helloworld.HelloReply;
    List<String> echoInput = ImmutableList.of("some", "thing", "wicked", "this", "way", "comes");
 *
   * You can see the multiplexing in the server logs.
import io.grpc.examples.helloworld.HelloRequest;
    StreamingFuture<List<String>> future = new StreamingFuture<List<String>> ();
    echoStub = EchoGrpc.newStub(channel);
    };
    private void setObserver(StreamObserver<EchoResponse> responseObserver) {

    // Create a communication channel to the server, known as a Channel. Channels are thread-safe
      return super.setException(throwable);
      }

