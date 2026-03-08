        try {
import io.grpc.stub.ClientCallStreamObserver;
    System.out.println("\nYelling: " + text);
    // it could "leak" memory.
    Futures.addCallback(future, new FutureCallback<EchoResponse>() {
      public void onError(Throwable t) {
      client.demonstrateCancellation();
 */
    Thread.sleep(100); // Make logs more obvious. Cancel is async
      @Override
import io.grpc.Context.CancellableContext;
    } catch (InterruptedException ex) {
      if ("--help".equals(args[0])) {
    if (args.length > 0) {
 * A client that cancels RPCs to an Echo server.
    ClientCallStreamObserver<EchoRequest> reqCallObserver = echoAsync("Testing, testing, 1, 2, 3");
    // Since onCompleted() has been called, we can't use onError(). It is safe to use cancel()

    // CancellableContext must always be cancelled or closed at the end of its lifetime, otherwise
        // client as the RPC failure reason.
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
        EchoGrpc.newStub(channel).bidirectionalStreamingEcho(new StreamObserver<EchoResponse>() {

    return future;
 * See the License for the specific language governing permissions and
    //
  public ClientCallStreamObserver<EchoRequest> echoAsync(String text) {
    } finally {
    reqCallObserver.onCompleted();
    EchoResponse response;
   * Cancel RPCs to a server. If provided, the first element of {@code args} is the target server.
 * you may not use this file except in compliance with the License.
  /** Say hello to the server, but using async API and cancelling. */
import io.grpc.Context;
import io.grpc.stub.StreamObserver;
    reqCallObserver.onCompleted();
    }
    echoBlocking("I'M A BLOCKING CLIENT! HEAR ME ROAR!");
      public void onNext(EchoResponse response) {
    // We realize we really don't want to hear that echo.
 *
        System.err.println("");
/*
import io.grpc.examples.echo.EchoResponse;
    }
      context.run(() -> echoBlocking("RAAWRR haha lol hehe AWWRR GRRR"));
  }
      // context.run() attaches the context to this thread for gRPC to observe. It also restores

      public void onCompleted() {
    // Since reqObserver.onCompleted() hasn't been called, we can use onError().
      @Override
  }
  /**
      response = EchoGrpc.newBlockingStub(channel).unaryEcho(request);
      }
import com.google.common.util.concurrent.MoreExecutors;
    // another thread until the RPC stub method (e.g., unaryEcho()) returns.
      @Override
import com.google.common.util.concurrent.Futures;
    // io.grpc.Context can be used to cancel RPCs using any of the stubs. It is the only way to
      @Override
      // the previous context before returning.
    reqCallObserver.cancel("That's enough. I'm bored", null);

   */
    this.channel = channel;
        context.cancel(new RuntimeException("Oops. Messed that up, let me try again"));
        System.out.println("RPC failed: " + Status.fromThrowable(t));
  }
        System.out.println("RPC completed");
        System.out.println("Echo: " + response.getMessage());
    try {
    // Futures cancelled with interruption cancel the RPC.
    Thread.sleep(100); // Make logs more obvious. Cancel is async

    Thread.sleep(100); // Make logs more obvious. Cancel is async
    ListenableFuture<EchoResponse> future = EchoGrpc.newFutureStub(channel).unaryEcho(request);
    System.out.println("\nYelling: " + text);
    // StreamObserver.
      Thread.sleep(250); // Do some work
    reqObserver.onNext(request);
  private final Channel channel;
import io.grpc.Grpc;
      public void onFailure(Throwable t) {

      }
 * limitations under the License.
  public void echoBlocking(String text) {
public class CancellationClient {
    }
        }
    System.out.println("\nYelling: " + text);
 * Licensed under the Apache License, Version 2.0 (the "License");
    StreamObserver<EchoRequest> reqObserver = echoAsync("... async client... is the... best...");
  /** Say hello to server, just like in helloworld example. */
    EchoRequest request = EchoRequest.newBuilder().setMessage(text).build();
          Thread.sleep(500); // Do some work
import io.grpc.InsecureChannelCredentials;

import com.google.common.util.concurrent.FutureCallback;
        } catch (InterruptedException ex) {
import io.grpc.examples.echo.EchoRequest;
    } catch (StatusRuntimeException e) {
      public void onSuccess(EchoResponse response) {
    // use ClientResponseObserver to get the ClientCallStreamObserver. For example:
    // Async's onError() will cancel. But the method can't be called concurrently with other calls
      }).start();

    // ClientCallStreamObserver.
import io.grpc.Status;
    Thread.sleep(500); // Do some work
    System.out.println("Echo: " + response.getMessage());

 * Unless required by applicable law or agreed to in writing, software
import io.grpc.examples.echo.EchoGrpc;
    try (CancellableContext context = Context.current().withCancellation()) {

 * distributed under the License is distributed on an "AS IS" BASIS,
    // Client-streaming and bidirectional RPCs can cast the returned StreamObserver to
import com.google.common.util.concurrent.ListenableFuture;
  private void demonstrateCancellation() throws Exception {
    try {
      CancellationClient client = new CancellationClient(channel);
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      System.out.println("RPC failed: " + e.getStatus());
  public ListenableFuture<EchoResponse> echoFuture(String text) {
/**
    ListenableFuture<EchoResponse> future = echoFuture("Future clie*cough*nt was here!");
  }
        System.out.println("RPC failed: " + Status.fromThrowable(t));
    // interruption and can be used outside of gRPC, like to coordinate within your application.
    // Since ClientCallStreamObserver.cancel() is not thread-safe, it isn't safe to call from
import io.grpc.ManagedChannel;
    }

    // regardless of onCompleted() being called.
    }
        .build();
    }
    reqObserver.onError(new RuntimeException("That was weak..."));
 *
    future.cancel(true);
        System.out.println("Echo: " + response.getMessage());
    Thread.sleep(500); // Make logs more obvious. Wait for completion
      Thread.currentThread().interrupt();
    //
    // Unary and server-streaming stub methods don't return a StreamObserver. For such RPCs, you can

 * Copyright 2023 The gRPC Authors
          Thread.currentThread().interrupt();
        // Cancellation reasons are never sent to the server. But they are echoed back to the
      Thread.sleep(500); // Do some work
      Thread.currentThread().interrupt();
      target = args[0];
import io.grpc.Channel;
 *
    try {
    }, MoreExecutors.directExecutor());
      return;
    EchoRequest request = EchoRequest.newBuilder().setMessage(text).build();
      }
    // Async's cancel() will cancel. Also may not be called concurrently with other calls on the
    try {
    //     EchoGrpc.newStub(channel).unaryEcho(new ClientResponseObserver<EchoResponse>() {...});
    reqCallObserver = echoAsync("Async client or bust!");
        System.err.println("  target  The server to connect to. Defaults to " + target);
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);



    String target = "localhost:50051";

}


    // on the StreamObserver. If you need thread-safety, use CancellableContext as above.
 */
import io.grpc.StatusRuntimeException;

 * You may obtain a copy of the License at
      @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
    ClientCallStreamObserver<EchoRequest> reqObserver = (ClientCallStreamObserver<EchoRequest>)
  public static void main(String[] args) throws Exception {
    } catch (InterruptedException ex) {
        System.exit(1);
import java.util.concurrent.TimeUnit;
        System.err.println("Usage: [target]");
  }
    EchoRequest request = EchoRequest.newBuilder().setMessage(text).build();

      new Thread(() -> {
  /** Say hello to the server, but using future API. */
      }
      }
    return reqObserver;
  }
    // cancel blocking stub RPCs. io.grpc.Context is a general-purpose alternative to thread
package io.grpc.examples.cancellation;

    });
  public CancellationClient(Channel channel) {
