        .trustManager(TlsTesting.loadCert("ca.pem"))
            new IllegalStateException("Wrong number of responses: " + numResponsesReceived));
import io.grpc.ServerCredentials;
 * You may obtain a copy of the License at

public class ConcurrencyTest {
        .keyManager(TlsTesting.loadCert("client.pem"), TlsTesting.loadCert("client.key"))
    public SignalingResponseObserver(SettableFuture<Void> completionFuture) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      workerFutures.add(future);
    clientChannel = newClientChannel();
    clientExecutor = Executors.newFixedThreadPool(NUM_CONCURRENT_REQUESTS);
   * responses arrives and the server signals that the RPC is complete.

    public ClientWorker(CyclicBarrier startBarrier, SettableFuture<Void> completionFuture) {

import io.grpc.testing.integration.Messages.StreamingOutputCallResponse;
import com.google.common.util.concurrent.SettableFuture;
   * A response observer that completes a {@code ListenableFuture} when the proper number of

 * <p>These tests use TLS to make them more realistic, and because we'd like to test the thread
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
 * limitations under the License.
      this.completionFuture = completionFuture;
import io.grpc.testing.integration.Messages.ResponseParameters;
  private static final int NUM_CONCURRENT_REQUESTS = 100;
import com.google.common.util.concurrent.MoreExecutors;
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()
      server.shutdown();
    }
  /**
    }
  public void tearDown() {
      } else {
// bidirectional streaming requests also.
        }
  /**
  @Test
    }
package io.grpc.testing.integration;
    Futures.allAsList(workerFutures).get(60, TimeUnit.SECONDS);

    clientStub = TestServiceGrpc.newStub(clientChannel);
    MoreExecutors.shutdownAndAwaitTermination(serverExecutor, 5, TimeUnit.SECONDS);
  private Server server;
  }
  private Server newServer() throws IOException {
import io.grpc.ManagedChannel;
      this.completionFuture = completionFuture;
  }
    }
  /**
      } catch (Throwable t) {
    private final SettableFuture<Void> completionFuture;
  private static final int NUM_RESPONSES_PER_REQUEST = 100;
        StreamingOutputCallRequest.Builder requestBuilder = StreamingOutputCallRequest.newBuilder();
import org.junit.After;

  }
 */
    }
 * you may not use this file except in compliance with the License.
        Thread.currentThread().interrupt();

  /**
        completionFuture.setException(t);
  public void setUp() throws Exception {
    List<ListenableFuture<Void>> workerFutures = new ArrayList<>(NUM_CONCURRENT_REQUESTS);
    // Create the client. Keep a reference to its channel so we can shut it down during tearDown().
import io.grpc.testing.TlsTesting;
   */

  }
      clientChannel.shutdown();
        for (int i = 0; i < NUM_RESPONSES_PER_REQUEST; i++) {
        .keyManager(TlsTesting.loadCert("server1.pem"), TlsTesting.loadCert("server1.key"))
        completionFuture.set(null);
      clientExecutor.execute(new ClientWorker(startBarrier, future));
  private ManagedChannel clientChannel;
import java.util.ArrayList;
 * distributed under the License is distributed on an "AS IS" BASIS,
      this.startBarrier = startBarrier;
    MoreExecutors.shutdownAndAwaitTermination(clientExecutor, 5, TimeUnit.SECONDS);
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()

   * server-streaming RPC and arranges for a {@code ListenableFuture} to be signaled when the RPC is

import java.util.concurrent.Executors;
    public void onCompleted() {
      }
  private static class SignalingResponseObserver
import java.util.List;
  private static final int NUM_SERVER_THREADS = 10;
        completionFuture.setException(
  private ExecutorService clientExecutor;
import java.util.concurrent.TimeUnit;
import com.google.common.util.concurrent.Futures;
  private class ClientWorker implements Runnable {
import io.grpc.Grpc;
 * Unless required by applicable law or agreed to in writing, software
    for (int i = 0; i < NUM_CONCURRENT_REQUESTS; i++) {
  @After
        .build()
              .setSize(1000)
  }
        .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
    private final SettableFuture<Void> completionFuture;
    @Override
    public void run() {

import com.google.common.util.concurrent.ListenableFuture;
        // all clients send their requests at approximately the same time.

import io.grpc.TlsServerCredentials;

  }
 * safety of the TLS-related code paths as well.

}
        .addService(new TestServiceImpl(serverExecutor))
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
      SettableFuture<Void> future = SettableFuture.create();
      completionFuture.setException(error);
 * Tests that gRPC clients and servers can handle concurrent RPCs.
    if (server != null) {
 * Copyright 2016 The gRPC Authors
import java.util.concurrent.ExecutorService;
  }
import java.util.concurrent.CyclicBarrier;
  @Before
 *
  private TestServiceGrpc.TestServiceStub clientStub;
    }
      } catch (InterruptedException ex) {
      if (numResponsesReceived != NUM_RESPONSES_PER_REQUEST) {

import io.grpc.TlsChannelCredentials;
   * Tests that gRPC can handle concurrent server-streaming RPCs.
        clientStub.streamingOutputCall(request, new SignalingResponseObserver(completionFuture));

import java.util.concurrent.ScheduledExecutorService;

import org.junit.Test;
   * complete.
import org.junit.runners.JUnit4;
        .build();
   */
        startBarrier.await();
    public void onError(Throwable error) {
  private ManagedChannel newClientChannel() throws IOException {
        .build();
    if (clientChannel != null) {
  private ScheduledExecutorService serverExecutor;
import java.io.IOException;

      try {
    return Grpc.newServerBuilderForPort(0, serverCreds)
        .build();

    }
    serverExecutor = Executors.newScheduledThreadPool(NUM_SERVER_THREADS);



import io.grpc.stub.StreamObserver;

   * Creates and starts a new {@link TestServiceImpl} server.
 */
        .overrideAuthority(TestUtils.TEST_SERVER_HOST)
              .setIntervalUs(0));  // No delay between responses, for maximum concurrency.
   * A client worker task that waits until all client workers are ready, then sends a request for a

// TODO: Consider augmenting this class to perform non-streaming, client streaming, and
      numResponsesReceived++;
      implements StreamObserver<StreamingOutputCallResponse> {
        // Prepare the request.
 *

 *
@RunWith(JUnit4.class)
    private final CyclicBarrier startBarrier;
    server = newServer();
    @Override

 * See the License for the specific language governing permissions and
import org.junit.runner.RunWith;
        StreamingOutputCallRequest request = requestBuilder.build();
        // Wait until all client worker threads are poised & ready, then send the request. This way
/*
import io.grpc.internal.testing.TestUtils;
    return Grpc.newChannelBuilder("localhost:" + server.getPort(), channelCreds)
  public void serverStreamingTest() throws Exception {

import io.grpc.Server;
        completionFuture.setException(ex);
import io.grpc.testing.integration.Messages.StreamingOutputCallRequest;
import io.grpc.ChannelCredentials;
   */
        .start();
    public void onNext(StreamingOutputCallResponse response) {
/**
        .trustManager(TlsTesting.loadCert("ca.pem"))
import org.junit.Before;
    @Override
          requestBuilder.addResponseParameters(ResponseParameters.newBuilder()
    CyclicBarrier startBarrier = new CyclicBarrier(NUM_CONCURRENT_REQUESTS);
    }
    @Override
   */
      }
    private int numResponsesReceived = 0;
