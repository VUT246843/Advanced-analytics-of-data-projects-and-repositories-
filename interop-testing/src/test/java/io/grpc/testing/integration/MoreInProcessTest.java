
        StreamObserver<StreamingInputCallRequest> requestObserver =
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
              }
    // make a gRPC call
import io.grpc.util.MutableHandlerRegistry;
    TestServiceImplBase clientStreamingImpl = new TestServiceImplBase() {
          public void onCompleted() {
  @Test
  @Test
          @Override

      @Override
  @After
        new StreamObserver<StreamingInputCallResponse>() {
    final AtomicReference<Throwable> throwableRef = new AtomicReference<>();
  }
          }
            finishLatch.countDown();
    // implement a service
            finishLatch.countDown();
            new StreamObserver<StreamingInputCallRequest>() {
  public void asyncClientStreaming_serverResponsePriorToRequest() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        new AtomicReference<>();

              @Override
  public void asyncClientStreaming_serverErrorPriorToRequest() throws Exception {
          public void onCompleted() {
    inProcessChannel.shutdown();
import org.junit.runners.JUnit4;
import io.grpc.testing.integration.TestServiceGrpc.TestServiceImplBase;
                throw new RuntimeException(
          @Override
          public void onNext(StreamingInputCallResponse response) {
              public void onCompleted() {
          @Override
import java.util.concurrent.CountDownLatch;
              @Override
          }
import io.grpc.Server;
  private final MutableHandlerRegistry serviceRegistry = new MutableHandlerRegistry();
  }
    // implement a service
          public void onError(Throwable t) {
    assertEquals(fakeError.getCode(), Status.fromThrowable(throwableRef.get()).getCode());
import java.util.concurrent.TimeUnit;
    final AtomicReference<Throwable> throwableRef = new AtomicReference<>();
    StreamObserver<StreamingInputCallResponse> responseObserver =
            finishLatch.countDown();
        responseObserver.onCompleted();
 *     http://www.apache.org/licenses/LICENSE-2.0
        // send error directly
          }
  // Use a fairly large timeout to work around classloading slowness.
      public StreamObserver<StreamingInputCallRequest> streamingInputCall(
    assertTrue(finishLatch.await(900, TimeUnit.MILLISECONDS));
  public final Timeout globalTimeout = new Timeout(10, TimeUnit.SECONDS);
              public void onError(Throwable t) {


      }
import org.junit.Before;
import java.util.concurrent.atomic.AtomicReference;

          public void onError(Throwable t) {
        };
          public void onCompleted() {
      .fallbackHandlerRegistry(serviceRegistry).directExecutor().build();
    inProcessServer.start();
  public void setUp() throws Exception {
          }
 * limitations under the License.
    // make a gRPC call
              @Override
          }
    inProcessServer.shutdown();
import org.junit.rules.Timeout;
        .onNext(StreamingInputCallRequest.getDefaultInstance());
        new StreamObserver<StreamingInputCallResponse>() {
          }
import io.grpc.testing.integration.Messages.StreamingInputCallRequest;
    // implement a client
      @Override
  // use a mutable service registry for later registering the service impl for each test case.

    assertNull(responseRef.get());
            };

    // make a gRPC call
          public void onNext(StreamingInputCallRequest value) {
          @Override
import org.junit.After;
import io.grpc.ManagedChannel;
      "in-process server for " + MoreInProcessTest.class;
 * See the License for the specific language governing permissions and
          }
          @Override
    final AtomicReference<StreamingInputCallResponse> responseRef =
  private final ManagedChannel inProcessChannel =
import io.grpc.inprocess.InProcessServerBuilder;
    assertEquals(fakeResponse, responseRef.get());
    TestServiceGrpc.newStub(inProcessChannel).streamingInputCall(responseObserver)
 *
        new AtomicReference<>();
    final CountDownLatch finishLatch = new CountDownLatch(1);
    // implement a client
 * you may not use this file except in compliance with the License.
    Status expectedStatus = Status.UNKNOWN.withDescription("Application error processing RPC");

    final AtomicReference<StreamingInputCallResponse> responseRef =
        };
        responseObserver.onNext(fakeResponse);

import io.grpc.stub.StreamObserver;
public class MoreInProcessTest {
          }
    final AtomicReference<Throwable> throwableRef = new AtomicReference<>();

          public void onNext(StreamingInputCallRequest value) {
/**
import org.junit.Test;
  @Test
        return new StreamObserver<StreamingInputCallRequest>() {
            throwableRef.set(t);
  }
 */
    assertEquals(expectedStatus.getDescription(), actualStatus.getDescription());


import org.junit.Rule;

    StreamObserver<StreamingInputCallResponse> responseObserver =
          }
@RunWith(JUnit4.class)
    assertNull(throwableRef.get());
import static org.junit.Assert.assertTrue;
          StreamObserver<StreamingInputCallResponse> responseObserver) {
      @Override
          @Override
              }
/*
          }
          public void onError(Throwable t) {
          public void onNext(StreamingInputCallResponse response) {
    TestServiceGrpc.newStub(inProcessChannel).streamingInputCall(responseObserver);
        };
        new AtomicReference<>();
          public void onError(Throwable t) {

    TestServiceGrpc.newStub(inProcessChannel).streamingInputCall(responseObserver);

          StreamObserver<StreamingInputCallResponse> responseObserver) {
      InProcessChannelBuilder.forName(UNIQUE_SERVER_NAME).directExecutor().build();
          public void onError(Throwable t) {
    final CountDownLatch finishLatch = new CountDownLatch(1);

        new StreamObserver<StreamingInputCallResponse>() {
    assertNull(actualStatus.getCause());
import static org.junit.Assert.assertNull;
    assertTrue(inProcessChannel.awaitTermination(900, TimeUnit.MILLISECONDS));
    serviceRegistry.addService(clientStreamingImpl);
        StreamingInputCallResponse.newBuilder().setAggregatedPayloadSize(100).build();
          @Override
    final StreamingInputCallResponse fakeResponse =
    assertTrue(finishLatch.await(900, TimeUnit.MILLISECONDS));
    Status actualStatus = Status.fromThrowable(throwableRef.get());
    // implement a client

          @Override
import static org.junit.Assert.assertEquals;
 * Copyright 2015 The gRPC Authors
  public void tearDown() throws Exception {
import io.grpc.inprocess.InProcessChannelBuilder;

    };
        };
                    "unexpected error due to careless implementation of serviceImpl");
    };
    serviceRegistry.addService(clientStreamingImpl);
              public void onNext(StreamingInputCallRequest value) {
      }
          public void onCompleted() {
    assertTrue(inProcessServer.awaitTermination(900, TimeUnit.MILLISECONDS));
import io.grpc.StatusRuntimeException;

            responseRef.set(response);
import io.grpc.testing.integration.Messages.StreamingInputCallResponse;

            throwableRef.set(t);
          }

          }
        // send response directly
              }
 *
    final AtomicReference<StreamingInputCallResponse> responseRef =
  @Rule
    assertNull(responseRef.get());

    StreamObserver<StreamingInputCallResponse> responseObserver =
  public void asyncClientStreaming_erroneousServiceImpl() throws Exception {
import org.junit.runner.RunWith;
  }
import io.grpc.Status;
      public StreamObserver<StreamingInputCallRequest> streamingInputCall(
        responseObserver.onCompleted();
 * distributed under the License is distributed on an "AS IS" BASIS,

          @Override

        responseObserver.onError(new StatusRuntimeException(fakeError));
  private static final String UNIQUE_SERVER_NAME =
          @Override
    // implement a service
 */
          @Override
}
          @Override
            finishLatch.countDown();
    assertEquals(expectedStatus.getCode(), actualStatus.getCode());
          public void onCompleted() {

 *
    final CountDownLatch finishLatch = new CountDownLatch(1);
            throwableRef.set(t);
    serviceRegistry.addService(clientStreamingImpl);
    TestServiceImplBase clientStreamingImpl = new TestServiceImplBase() {
          }

            responseRef.set(response);
 * Unit tests for {@link io.grpc.inprocess}.
  }
          }
          @Override
        return requestObserver;
      public StreamObserver<StreamingInputCallRequest> streamingInputCall(
 * Licensed under the Apache License, Version 2.0 (the "License");
          public void onNext(StreamingInputCallResponse response) {
package io.grpc.testing.integration;
            responseRef.set(response);
    };
    final Status fakeError = Status.INVALID_ARGUMENT;
        return new StreamObserver<StreamingInputCallRequest>() {
          }
          StreamObserver<StreamingInputCallResponse> responseObserver) {
  private final Server inProcessServer = InProcessServerBuilder.forName(UNIQUE_SERVER_NAME)
          @Override
    assertTrue(finishLatch.await(900, TimeUnit.MILLISECONDS));
        };
            finishLatch.countDown();

    TestServiceImplBase clientStreamingImpl = new TestServiceImplBase() {
          @Override
 * Test more corner usecases, client not playing by the rules, server not playing by the rules, etc.
            finishLatch.countDown();
  @Before
      }
