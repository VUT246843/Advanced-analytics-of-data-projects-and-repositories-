import io.grpc.examples.helloworld.GreeterGrpc.GreeterStub;
import io.grpc.examples.helloworld.GreeterGrpc.GreeterBlockingStub;
      public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
    try {
    asyncCall();
        response,
 * You may obtain a copy of the License at

      }
      @Override
    new ErrorHandlingClient().run();
import io.grpc.CallOptions;
          public void onSuccess(@Nullable HelloReply result) {
      }
import io.grpc.Server;
    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
      Thread.currentThread().interrupt();
    }
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Status;
  }
import com.google.common.util.concurrent.Futures;
import io.grpc.stub.StreamObserver;
      throw new RuntimeException("timeout!");

    Server server = Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())
import io.grpc.Grpc;
      throw new RuntimeException("timeout!");

        channel.newCall(GreeterGrpc.getSayHelloMethod(), CallOptions.DEFAULT);
 * limitations under the License.
import io.grpc.examples.helloworld.HelloRequest;
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;

  void advancedAsyncCall() {
      }
      }
      @Override
import com.google.common.util.concurrent.ListenableFuture;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
        stub.sayHello(HelloRequest.newBuilder().setName("Lisa").build());
        Status status = Status.fromThrowable(t);
    } catch (InterruptedException e) {
        },
  void run() throws Exception {
      Verify.verify(status.getDescription().contains("Eggplant"));
      // Cause is not transmitted over the wire.
        // The server will always fail, and we'll see this failure on client-side. The exception is
    }
    StreamObserver<HelloReply> responseObserver = new StreamObserver<HelloReply>() {

 */
        Verify.verify(status.getDescription().contains("Narwhal"));
import com.google.common.base.Verify;

    } catch (ExecutionException e) {
      public void onError(Throwable t) {
 */

          public void onFailure(Throwable t) {
            .withDescription("Eggplant Xerxes Crybaby Overbite Narwhal").asRuntimeException());
      throw new RuntimeException("timeout!");

}
      public void onCompleted() {
      response.get();
 * you may not use this file except in compliance with the License.

    }, new Metadata());
    GreeterFutureStub stub = GreeterGrpc.newFutureStub(channel);
    channel.awaitTermination(1, TimeUnit.SECONDS);
    }
    } catch (Exception e) {
    try {
    advancedAsyncCall();
 * See the License for the specific language governing permissions and
  void blockingCall() {
  }
      Status status = Status.fromThrowable(e.getCause());
public class ErrorHandlingClient {

    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
        latch.countDown();
        stub.sayHello(HelloRequest.newBuilder().setName("Maggie").build());
    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {



 *
            // Cause is not transmitted over the wire..

    }
    // Port 0 means that the operating system will pick an available port to use.
      // Cause is not transmitted over the wire.
    final CountDownLatch latch = new CountDownLatch(1);
    }
import io.grpc.examples.helloworld.GreeterGrpc;
        // Cause is not transmitted over the wire..
  /**
    HelloRequest request = HelloRequest.newBuilder().setName("Homer").build();
      @Override
 * Shows how to extract error information from a failed RPC.
        // Won't be called, since the server in this example always fails.

    final CountDownLatch latch = new CountDownLatch(1);
package io.grpc.examples.errorhandling;
    server.shutdown();
    futureCallDirect();
    stub.sayHello(request, responseObserver);

  }
  }
          }

            latch.countDown();
import com.google.common.util.concurrent.FutureCallback;

        Verify.verify(status.getCode() == Status.Code.INTERNAL);
            Verify.verify(status.getDescription().contains("Crybaby"));
      }
    futureCallCallback();

          }
      public void onClose(Status status, Metadata trailers) {
  public static void main(String [] args) throws Exception {
            // Won't be called, since the server in this example always fails.
import io.grpc.InsecureChannelCredentials;
import io.grpc.examples.helloworld.GreeterGrpc.GreeterFutureStub;
          @Override
    };
            Verify.verify(status.getCode() == Status.Code.INTERNAL);
import io.grpc.ClientCall;
    channel.shutdown();
    server.awaitTermination();
import com.google.common.util.concurrent.Uninterruptibles;
        Verify.verify(status.getDescription().contains("Overbite"));
    call.sendMessage(HelloRequest.newBuilder().setName("Marge").build());
    ListenableFuture<HelloReply> response =
   * this, but here is how you would.
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CountDownLatch;
        "localhost", server.getPort(), InsecureChannelCredentials.create()).build();
      Verify.verify(status.getCode() == Status.Code.INTERNAL);
  void futureCallDirect() {

    GreeterFutureStub stub = GreeterGrpc.newFutureStub(channel);
   * This is more advanced and does not make use of the stub.  You should not normally need to do

        new FutureCallback<HelloReply>() {
      throw new RuntimeException(e);
import io.grpc.Metadata;
        .addService(new GreeterGrpc.GreeterImplBase() {
import java.util.concurrent.ExecutionException;
    Futures.addCallback(

  private ManagedChannel channel;
import io.grpc.InsecureServerCredentials;
        // Cause is not transmitted over the wire.
      Verify.verify(status.getCode() == Status.Code.INTERNAL);

import io.grpc.examples.helloworld.HelloReply;
    ListenableFuture<HelloReply> response =

 * Copyright 2016 The gRPC Authors
    }).build().start();
      Verify.verify(status.getDescription().contains("Xerxes"));
        responseObserver.onError(Status.INTERNAL
    blockingCall();
        directExecutor());
      @Override
   */
/*
      Status status = Status.fromThrowable(e);

  }

        latch.countDown();
      stub.sayHello(HelloRequest.newBuilder().setName("Bart").build());


/**
    call.halfClose();
      @Override
        // Won't be called.
      public void onNext(HelloReply value) {
 *
  void futureCallCallback() {

    channel = Grpc.newChannelBuilderForAddress(
import io.grpc.ManagedChannel;
          @Override
        Verify.verify(status.getCode() == Status.Code.INTERNAL);
 * distributed under the License is distributed on an "AS IS" BASIS,
    ClientCall<HelloRequest, HelloReply> call =
        // not sent to the client, only the status code (i.e., INTERNAL) and description.
  }
    call.start(new ClientCall.Listener<HelloReply>() {
  void asyncCall() {
    final CountDownLatch latch = new CountDownLatch(1);
    GreeterStub stub = GreeterGrpc.newStub(channel);
    GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);
 *
 * Unless required by applicable law or agreed to in writing, software
            Status status = Status.fromThrowable(t);
import javax.annotation.Nullable;
