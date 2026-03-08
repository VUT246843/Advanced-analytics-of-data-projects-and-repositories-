      }
    server.awaitTermination();
      throw new RuntimeException("timeout!");
          "localhost", server.getPort(), InsecureChannelCredentials.create()).build();
        new FutureCallback<HelloReply>() {
    }
import com.google.common.base.Verify;
 * limitations under the License.
        try {

    try {

        // Won't be called.
    call.sendMessage(HelloRequest.newBuilder().build());
    final CountDownLatch latch = new CountDownLatch(1);
import io.grpc.examples.helloworld.GreeterGrpc.GreeterFutureStub;
      public void onNext(HelloReply value) {
    stub.sayHello(request, responseObserver);
    }).build().start();
      verifyErrorReply(e.getCause());
    Metadata trailers = Status.trailersFromThrowable(t);
  private static final String DEBUG_DESC = "detailed error description";
 */


        Verify.verify(status.getCode() == Status.Code.INTERNAL);

    Server server = Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())
      Verify.verify(trailers.get(DEBUG_INFO_TRAILER_KEY).equals(DEBUG_INFO));
  }
            latch.countDown();
      @Override
      Thread.currentThread().interrupt();
    Verify.verify(status.getDescription().equals(DEBUG_DESC));
    }
    channel.awaitTermination(1, TimeUnit.SECONDS);
import io.grpc.examples.helloworld.HelloReply;
   * This is more advanced and does not make use of the stub.  You should not normally need to do

      response.get();
      }
      verifyErrorReply(e);
        }

        latch.countDown();
    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
import io.grpc.examples.helloworld.GreeterGrpc.GreeterStub;
import io.grpc.InsecureChannelCredentials;
        directExecutor());
import io.grpc.Grpc;
  }
    StreamObserver<HelloReply> responseObserver = new StreamObserver<HelloReply>() {
  void blockingCall() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2016 The gRPC Authors
    futureCallCallback();
 * You may obtain a copy of the License at
    ClientCall<HelloRequest, HelloReply> call =
      throw new RuntimeException("timeout!");
import io.grpc.examples.helloworld.GreeterGrpc;

    Verify.verify(trailers.containsKey(DEBUG_INFO_TRAILER_KEY));
import com.google.common.base.VerifyException;
import io.grpc.ManagedChannel;
      @Override
      }
            // Won't be called, since the server in this example always fails.
            .asRuntimeException(trailers));
    }, new Metadata());
    new DetailErrorSample().run();
    } catch (IllegalArgumentException e) {
  private ManagedChannel channel;

import io.grpc.examples.helloworld.GreeterGrpc.GreeterBlockingStub;
   * this, but here is how you would.
 * Proto used here is just an example proto, but the pattern sending
          }
      public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {

    call.start(new ClientCall.Listener<HelloReply>() {
    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
  }

 *
import io.grpc.Status;
    GreeterStub stub = GreeterGrpc.newStub(channel);
import io.grpc.CallOptions;
  }
 * in the response trailers is the recommended way to return application
import io.grpc.examples.helloworld.HelloRequest;

import io.grpc.protobuf.ProtoUtils;

    futureCallDirect();
          throw new VerifyException(e);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }

        Verify.verify(trailers.containsKey(DEBUG_INFO_TRAILER_KEY));
      }

import io.grpc.InsecureServerCredentials;


    }
      stub.sayHello(HelloRequest.newBuilder().build());
  }
  }

        // Won't be called, since the server in this example always fails.
    blockingCall();
 *
      @Override

  /**
      DebugInfo.newBuilder()
    advancedAsyncCall();
          Verify.verify(trailers.get(DEBUG_INFO_TRAILER_KEY).equals(DEBUG_INFO));

        response,
import io.grpc.Server;
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;

      throw new VerifyException(e);
          .setDetail("detailed error info.").build();
  void futureCallDirect() {
import com.google.common.util.concurrent.Uninterruptibles;
      public void onCompleted() {
package io.grpc.examples.errorhandling;
    final CountDownLatch latch = new CountDownLatch(1);
import io.grpc.Metadata;

    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
        trailers.put(DEBUG_INFO_TRAILER_KEY, DEBUG_INFO);

      throw new RuntimeException(e);
/*
 * See the License for the specific language governing permissions and
  }

      throw new RuntimeException("timeout!");

    ListenableFuture<HelloReply> response =
    server.shutdown();
    Futures.addCallback(

          .addStackEntries("stack_entry_1")
    try {
    GreeterFutureStub stub = GreeterGrpc.newFutureStub(channel);
 * you may not use this file except in compliance with the License.
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CountDownLatch;
        .addService(new GreeterGrpc.GreeterImplBase() {
    }
import com.google.rpc.DebugInfo;
 * distributed under the License is distributed on an "AS IS" BASIS,
  void asyncCall() {
import javax.annotation.Nullable;
      public void onClose(Status status, Metadata trailers) {
  private static final DebugInfo DEBUG_INFO =
import com.google.common.util.concurrent.Futures;
    channel = Grpc.newChannelBuilderForAddress(
 */
    } catch (Exception e) {

import java.util.concurrent.ExecutionException;
    HelloRequest request = HelloRequest.newBuilder().build();
    call.halfClose();
      ProtoUtils.keyForProto(DebugInfo.getDefaultInstance());
  void futureCallCallback() {
        stub.sayHello(HelloRequest.newBuilder().build());
  void run() throws Exception {
    final CountDownLatch latch = new CountDownLatch(1);
   */
    ListenableFuture<HelloReply> response =
    }
          .addStackEntries("stack_entry_2")
import com.google.common.util.concurrent.ListenableFuture;
    try {

    asyncCall();
    }
    } catch (InterruptedException e) {
    };
          .addStackEntries("stack_entry_3")
      @Override
        verifyErrorReply(t);

    Status status = Status.fromThrowable(t);
public class DetailErrorSample {

    channel.shutdown();
  private static final Metadata.Key<DebugInfo> DEBUG_INFO_TRAILER_KEY =
 * Licensed under the Apache License, Version 2.0 (the "License");
        },
          @Override
      }
          public void onSuccess(@Nullable HelloReply result) {
  static void verifyErrorReply(Throwable t) {
        } catch (IllegalArgumentException e) {
      public void onError(Throwable t) {
    GreeterFutureStub stub = GreeterGrpc.newFutureStub(channel);
        latch.countDown();

        stub.sayHello(HelloRequest.newBuilder().build());
 * Unless required by applicable law or agreed to in writing, software
 * level error.
import io.grpc.ClientCall;

import io.grpc.stub.StreamObserver;
  void advancedAsyncCall() {
    Verify.verify(status.getCode() == Status.Code.INTERNAL);
}
    GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);
        responseObserver.onError(Status.INTERNAL.withDescription(DEBUG_DESC)
          @Override
/**
          public void onFailure(Throwable t) {
 *
          }
    } catch (ExecutionException e) {

        channel.newCall(GreeterGrpc.getSayHelloMethod(), CallOptions.DEFAULT);
            verifyErrorReply(t);
        Metadata trailers = new Metadata();
      @Override
 * application error information as an application-specific binary protos
  public static void main(String[] args) throws Exception {

import com.google.common.util.concurrent.FutureCallback;
 * Shows how to setting and reading RPC error details.
