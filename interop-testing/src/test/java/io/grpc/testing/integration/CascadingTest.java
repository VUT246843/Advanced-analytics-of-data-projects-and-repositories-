import static io.grpc.testing.DeadlineSubject.deadline;
    }
      if (!observedCancellations.await(5, TimeUnit.SECONDS)) {
      if (!receivedCancellations.await(5, TimeUnit.SECONDS)) {
                      // We are in a non leaf node so fire off two requests
      future.get(5, TimeUnit.SECONDS);
    startCallTreeServer(3);


      // Outermost caller observes ABORTED propagating up from the failing leaf,
   */
        Context.currentContextExecutor(otherWork).execute(new Runnable() {
    server.shutdownNow();
import java.util.concurrent.Executors;
  /**
    class DeadlineSaver extends TestServiceGrpc.TestServiceImplBase {
                                  synchronized (call) {
                                  // Ignore error if already closed.
  private TestServiceGrpc.TestServiceStub asyncStub;
   * RPC triggers cancellation of all of its children.

import io.grpc.Status;
import java.util.concurrent.CountDownLatch;
              if (recursionDepthRemaining.decrementAndGet() == 0) {
              Status status = e.getStatus();

                  ServerCallHandler<ReqT, RespT> next) {
      fail("Expected abort");
                  @Override
  }
  private TestServiceGrpc.TestServiceBlockingStub blockingStub;
   * Test that when RPC cancellation propagates up a call chain, the cancellation of the parent

                    }
                                  observedCancellations.countDown();
                  }
import io.grpc.testing.integration.Messages.SimpleRequest;

      }
  }

    } catch (ExecutionException ex) {
    blockingStub = TestServiceGrpc.newBlockingStub(channel);
   * fans out to two downstream calls. Uses SimpleRequest.response_size to limit the nodeCount
  private ManagedChannel channel;
                responseObserver.onNext(blockingStub.unaryCall(request));
    Future<?> chainReady = startChainingServer(3);
import org.junit.After;
   * @return a Future that completes when call chain is created
  TestServiceGrpc.TestServiceImplBase service;
  @Test
  public void testCascadingCancellationViaRpcCancel() throws Exception {
        ((ServerCallStreamObserver) responseObserver).setOnCancelHandler(new Runnable() {
              }
        }
    }
    }

      public void unaryCall(final SimpleRequest request,
                        asyncStub.unaryCall(req,
    future.cancel(true);
      // The descendant RPCs are cancelled so they receive CANCELLED.
                    if (nodeCount.decrementAndGet() == 0) {
 * you may not use this file except in compliance with the License.
  public void testCascadingCancellationViaLeafFailure() throws Exception {
    futureStub = TestServiceGrpc.newFutureStub(channel);
import io.grpc.ServerInterceptors;
    final AtomicInteger nodeCount = new AtomicInteger((2 << depthThreshold) - 1);

    final SettableFuture<Deadline> finalDeadline = SettableFuture.create();
        fail("Expected number of cancellations to be received by servers not observed");
   * Create a tree of client to server calls where each received call on the server
  public void setUp() throws Exception {
                                    call.close(status, new Metadata());
        .build().start();
    // All nodes (15) except one edge of the tree (4) will be cancelled.
    if (!receivedCancellations.await(5, TimeUnit.SECONDS)) {
 */
              }
                        @Override
      if (!receivedCancellations.await(5, TimeUnit.SECONDS)) {
            })
      fail("Expected cancellation");
/**
  }
        });
  private CountDownLatch receivedCancellations;
                                }
          chainReady.set(null);
    receivedCancellations = new CountDownLatch(3);
    // Since deadline is re-calculated at each hop, some variance is acceptable and expected.

                          synchronized (call) {
import io.grpc.StatusRuntimeException;
                observedCancellations.countDown();
import io.grpc.Metadata;
                              public void onNext(Messages.SimpleResponse value) {
            try {
  }
    blockingStub.withDeadline(initialDeadline).unaryCall(SimpleRequest.getDefaultInstance());

                                }
   * to the last.
                        }
import io.grpc.ServerInterceptor;
    }
import org.mockito.junit.MockitoRule;
              } else {
            new ServerInterceptor() {
  @Mock
        Context.currentContextExecutor(otherWork).execute(new Runnable() {
      }
    context.cancel(null);
                              public void onError(Throwable t) {
import io.grpc.Server;
    server = InProcessServerBuilder.forName("channel").executor(otherWork).addService(
  @Before
          final StreamObserver<SimpleResponse> responseObserver) {
import java.util.concurrent.atomic.AtomicInteger;
              @Override
      // Wait for the workers to finish
  }
   * Test that cancellation via call cancellation propagates down the call.
                    Messages.SimpleRequest req = (Messages.SimpleRequest) message;
import static org.junit.Assert.fail;
    observedCancellations = new CountDownLatch(2);
    final AtomicInteger recursionDepthRemaining = new AtomicInteger(3);
 */
                            call.close(Status.ABORTED, new Metadata());
import java.util.concurrent.Future;

      @Override
            try {
  @After
    chainReady.get(5, TimeUnit.SECONDS);
 *
  }
      }

                            new StreamObserver<Messages.SimpleResponse>() {
  private TestServiceGrpc.TestServiceFutureStub futureStub;
    Context prevContext = context.attach();
                      for (int i = 0; i < 2; i++) {
      context.detach(prevContext);
      }
                              @Override
              if (status.getCode() == Status.Code.CANCELLED) {

    try {
            }
import io.grpc.inprocess.InProcessChannelBuilder;
    CancellableContext context = Context.current().withCancellation();
@RunWith(JUnit4.class)
  @Test
import org.junit.runners.JUnit4;
import static org.junit.Assert.assertNotSame;
          @Override
  @Test
    return chainReady;
                        public void run() {
    Future<SimpleResponse> future;
                  Metadata headers,
                              @Override
        fail("Expected number of cancellations to be received by servers not observed");
    assertTrue(future.isCancelled());
          return;
      }

            receivedCancellations.countDown();
  private Server server;
      }
import org.junit.Test;
        .that(finalDeadline.get()).isWithin(1, TimeUnit.SECONDS).of(initialDeadline);
      Status status = sre.getStatus();
}
/*
                      // we are in the final leaf node so trigger an ABORT upwards
   */
                // Respond with the headers but nothing else.
import io.grpc.Context.CancellableContext;

  /**
      assertEquals(Status.Code.CANCELLED, status.getCode());
      fail("Expected number of cancellations to be received by servers not observed");
import java.io.IOException;
      future = futureStub.unaryCall(SimpleRequest.getDefaultInstance());
                              }
        .build().start();
                              public void onCompleted() {
                                try {
    }
    }
        fail("Expected number of cancellations not observed by clients");
                finalDeadline.set(Context.current().getDeadline());
                              }
          @Override
import org.junit.Rule;
          public void run() {
          public void run() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

                                  }
  /**
                responseObserver.onError(e);
    }
 * You may obtain a copy of the License at
  public void tearDown() {
                                // Propagate closure upwards.
    receivedCancellations = new CountDownLatch(3);
              public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    // Use a cached thread pool as we need a thread for each blocked call
      if (!observedCancellations.await(5, TimeUnit.SECONDS)) {
  private ExecutorService otherWork;
              }
  @Test
    } catch (StatusRuntimeException sre) {
      Status status = Status.fromThrowable(ex);
                                } catch (IllegalStateException t2) {
import io.grpc.testing.integration.Messages.SimpleResponse;
  /**
import io.grpc.ServerCall;
                          }
import io.grpc.stub.ServerCallStreamObserver;
      assertEquals(Status.Code.ABORTED, status.getCode());
                      req = req.toBuilder().setResponseSize(req.getResponseSize() - 1).build();
                  }
import org.junit.Before;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();

import io.grpc.ManagedChannel;
import io.grpc.Context;
                  public void onMessage(final ReqT message) {
                call.sendHeaders(new Metadata());
                      });
                                if (status.getCode() == Status.Code.CANCELLED) {
import io.grpc.stub.StreamObserver;
      @Override
    assertAbout(deadline())
        .addService(new ChainingService())
    } finally {
              responseObserver.onError(ex);
                                Status status = Status.fromThrowable(t);
        .addService(new DeadlineSaver())
   * Create a chain of client to server calls which can be cancelled top down.
    Deadline initialDeadline = Deadline.after(1, TimeUnit.MINUTES);
          }
   */
  public void testCascadingCancellationViaOuterContextCancellation() throws Exception {
                  public void onCancel() {
    class ChainingService extends TestServiceGrpc.TestServiceImplBase {
                };
    Future<SimpleResponse> future = futureStub.unaryCall(SimpleRequest.getDefaultInstance());
      blockingStub.unaryCall(Messages.SimpleRequest.newBuilder().setResponseSize(3).build());
              blockingStub.unaryCall(request);
    receivedCancellations = new CountDownLatch(11);
import java.util.concurrent.TimeUnit;
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
    chainReady.get(5, TimeUnit.SECONDS);
    ).build();
          public void run() {
package io.grpc.testing.integration;
 * Unless required by applicable law or agreed to in writing, software
    server = InProcessServerBuilder.forName("channel").executor(otherWork)
      // Should have observed 2 cancellations responses from downstream servers
import org.mockito.Mock;
                              }
import io.grpc.ServerCallHandler;
                      }
   * of the tree. One of the leaves will ABORT to trigger cancellation back up to tree.
 *
    Future<?> chainReady = startChainingServer(3);
 * See the License for the specific language governing permissions and
    final AtomicInteger serversReady = new AtomicInteger();
  }
  public void testDeadlinePropagation() throws Exception {
import org.junit.runner.RunWith;
import java.util.concurrent.ExecutorService;
                              @Override
    final SettableFuture<Void> chainReady = SettableFuture.create();
        fail("Expected number of cancellations not observed by clients");
 * Copyright 2015 The gRPC Authors
            } catch (Exception ex) {
    server = InProcessServerBuilder.forName("channel").executor(otherWork)
                return new ServerCall.Listener<ReqT>() {
  private CountDownLatch observedCancellations;
 * limitations under the License.

import io.grpc.inprocess.InProcessServerBuilder;
          @Override
            } catch (StatusRuntimeException e) {
          // Stop recursion
import static com.google.common.truth.Truth.assertAbout;
        ServerInterceptors.intercept(service,
import org.mockito.junit.MockitoJUnit;

 *     http://www.apache.org/licenses/LICENSE-2.0
    otherWork.shutdownNow();
   *
    observedCancellations = new CountDownLatch(11);
    observedCancellations = new CountDownLatch(2);

   */
      // Use response size limit to control tree nodeCount.
              } else {
                  final ServerCall<ReqT, RespT> call,
import java.util.concurrent.ExecutionException;
    channel.shutdownNow();
              responseObserver.onCompleted();
          }
      fail("Expected number of cancellations not observed by clients");
                    } else if (req.getResponseSize() != 0) {
  private Future<?> startChainingServer(final int depthThreshold) throws IOException {
import io.grpc.Deadline;
            }
 * distributed under the License is distributed on an "AS IS" BASIS,
public class CascadingTest {
    try {
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

                      Context.currentContextExecutor(otherWork).execute(new Runnable() {
      public void unaryCall(final SimpleRequest request,
                            });
    channel = InProcessChannelBuilder.forName("channel").executor(otherWork).build();
   * Test {@link Context} cancellation propagates from the first node in the call chain all the way
          final StreamObserver<SimpleResponse> responseObserver) {
        });
import com.google.common.util.concurrent.SettableFuture;
                call.request(1);

    assertNotSame(initialDeadline, finalDeadline);
   */
    try {
        if (serversReady.incrementAndGet() == depthThreshold) {
  }
  private void startCallTreeServer(int depthThreshold) throws IOException {
                  @Override
    server.start();
 * Integration test for various forms of cancellation and deadline propagation.
                    receivedCancellations.countDown();
    if (!observedCancellations.await(5, TimeUnit.SECONDS)) {
        });
                responseObserver.onNext(SimpleResponse.getDefaultInstance());
    otherWork = Executors.newCachedThreadPool();
    asyncStub = TestServiceGrpc.newStub(channel);
          }

 *
