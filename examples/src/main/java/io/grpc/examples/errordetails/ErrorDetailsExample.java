          @Override

 * See the License for the specific language governing permissions and

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        },

import java.util.concurrent.TimeUnit;

            verifyErrorReply(t);
    Status status = StatusProto.fromThrowable(t);
      public void onError(Throwable t) {
    } catch (InterruptedException e) {


  static void asyncCall(Channel channel) {
 * limitations under the License.
    GreeterFutureStub stub = GreeterGrpc.newFutureStub(channel);
  }
    if (channel != null) {


          .setDetail("detailed error info.").build();
    }

    ListenableFuture<HelloReply> response =
      public void onCompleted() {
import io.grpc.examples.helloworld.GreeterGrpc.GreeterStub;

    asyncCall(channel);
 * Shows how to set and read com.google.rpc.Status objects as google.rpc.Status error details.
        // Won't be called.
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;

    GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);
}
      channel.awaitTermination(1, TimeUnit.SECONDS);
            System.out.println("Future callback received expected error details");
      @Override
    Server server = null;

import com.google.rpc.Status;
                .setMessage("Email or password malformed")
    try {

          .addStackEntries("stack_entry_2")
    final CountDownLatch latch = new CountDownLatch(1);
    }
      channel = Grpc.newChannelBuilderForAddress(
    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
   */
    // Shutdown client and server for resources to be cleanly released
            Status status = Status.newBuilder()
        .addService(new GreeterGrpc.GreeterImplBase() {

 * Copyright 2023 The gRPC Authors
    final CountDownLatch latch = new CountDownLatch(1);
import io.grpc.Channel;
      System.out.println("Future call direct received expected error details");
    }
    Verify.verify(status.getCode() == Code.INVALID_ARGUMENT.getNumber());
   * Create server and start it
        // Won't be called, since the server in this example always fails.
          @Override

import io.grpc.examples.helloworld.HelloRequest;
        .build()
    StreamObserver<HelloReply> responseObserver = new StreamObserver<HelloReply>() {

    if (server != null) {
      Thread.currentThread().interrupt();
            // This is com.google.rpc.Status, not io.grpc.Status
import com.google.common.util.concurrent.Futures;
  }

import com.google.protobuf.Any;
import com.google.rpc.DebugInfo;
      @Override
import io.grpc.examples.helloworld.GreeterGrpc.GreeterBlockingStub;
import io.grpc.ManagedChannel;
/*
      server = launchServer();
import io.grpc.InsecureChannelCredentials;
 * distributed under the License is distributed on an "AS IS" BASIS,
      Verify.verify(unpackedDetail.equals(DEBUG_INFO));
        stub.sayHello(HelloRequest.newBuilder().build());
  /**
    return Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())


          .addStackEntries("stack_entry_3")

  }
      public void onNext(HelloReply value) {
          .addStackEntries("stack_entry_1")
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
        new FutureCallback<HelloReply>() {
      }
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
      @Override
          public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
import io.grpc.Grpc;
import java.util.concurrent.ExecutionException;

      throw new RuntimeException("timeout!");
  static void futureCallCallback(Channel channel) {
import com.google.common.util.concurrent.ListenableFuture;
    // Wait for cleanup to complete
  }

  }
    try {
import io.grpc.examples.helloworld.GreeterGrpc;
          @Override
        .start();
 * You may obtain a copy of the License at
        response,
      cleanup(channel, server);
      }
import javax.annotation.Nullable;
import com.google.common.util.concurrent.FutureCallback;
      System.out.println("Blocking call received expected error details");
    try {
      throw new RuntimeException(e);

import java.util.concurrent.CountDownLatch;
    }
            latch.countDown();
    GreeterStub stub = GreeterGrpc.newStub(channel);
  public static void main(String[] args) throws Exception {
          public void onFailure(Throwable t) {
 * you may not use this file except in compliance with the License.
    if (server != null) {
          public void onSuccess(@Nullable HelloReply result) {
      channel.shutdown();
/**
import com.google.common.util.concurrent.Uninterruptibles;

      runClientTests(channel);
  static void blockingCall(Channel channel) {
    futureCallDirect(channel);
    } finally {
      verifyErrorReply(e.getCause());
import com.google.common.base.Verify;
        System.out.println("Async call received expected error details");
  private static void runClientTests(Channel channel) {
  private static void cleanup(ManagedChannel channel, Server server) throws InterruptedException {
  static Server launchServer() throws Exception {
 *
public class ErrorDetailsExample {
    } catch (Exception e) {
  }
import com.google.rpc.Code;
import io.grpc.stub.StreamObserver;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    }


                .setCode(Code.INVALID_ARGUMENT.getNumber())
    try {
    Verify.verify(status.getMessage().equals("Email or password malformed"));
 *
 */
        verifyErrorReply(t);
    blockingCall(channel);
  }
  }
      Verify.verify(false, "Message was a different type than expected");
    } catch (ExecutionException e) {
      response.get();
    stub.sayHello(request, responseObserver);
                .build();
    }
        stub.sayHello(HelloRequest.newBuilder().build());
    GreeterFutureStub stub = GreeterGrpc.newFutureStub(channel);
          "localhost", server.getPort(), InsecureChannelCredentials.create()).build();
package io.grpc.examples.errordetails;
    ManagedChannel channel = null;
    } catch (InvalidProtocolBufferException e) {
      stub.sayHello(HelloRequest.newBuilder().build());
      server.shutdown();
      verifyErrorReply(e);
    if (channel != null) {
  private static final DebugInfo DEBUG_INFO =
import io.grpc.protobuf.StatusProto;
      DebugInfo.newBuilder()
    ListenableFuture<HelloReply> response =
import com.google.protobuf.InvalidProtocolBufferException;
        })
    }
    }
        directExecutor());
    HelloRequest request = HelloRequest.newBuilder().build();
  static void futureCallDirect(Channel channel) {
  static void verifyErrorReply(Throwable t) {
        latch.countDown();
    };
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.InsecureServerCredentials;
 */
 *
      server.awaitTermination(1, TimeUnit.SECONDS);
          }
            // Won't be called, since the server in this example always fails.
    }
    Futures.addCallback(

          }
                .addDetails(Any.pack(DEBUG_INFO))
          }
    futureCallCallback(channel);
import io.grpc.examples.helloworld.GreeterGrpc.GreeterFutureStub;
import io.grpc.Server;
 * Unless required by applicable law or agreed to in writing, software

    if (!Uninterruptibles.awaitUninterruptibly(latch, 1, TimeUnit.SECONDS)) {
      DebugInfo unpackedDetail = status.getDetails(0).unpack(DebugInfo.class);
      throw new RuntimeException("timeout!");
    }
