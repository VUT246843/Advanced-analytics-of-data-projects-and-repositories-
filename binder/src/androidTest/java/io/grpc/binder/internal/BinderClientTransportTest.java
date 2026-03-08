  }
 *
      new FixedObjectPool<>(Executors.newScheduledThreadPool(1));
    @Override


/*
      ProtoLiteUtils.marshaller(Empty.getDefaultInstance());
import com.google.protobuf.Empty;
  public void tearDown() throws Exception {
  }

    assertThat(authRequest.isCancelled()).isTrue();
  AndroidComponentAddress serverAddress;
    transport.shutdownNow(Status.UNAVAILABLE); // 'authRequest' remains unanswered!
    Status clientStatus = transportListener.awaitShutdown();
import androidx.test.core.app.ApplicationProvider;
    }
      factoryBuilder.setReadyTimeoutMillis(timeoutMillis);


import io.grpc.Status.Code;

  }
            .setSecurityPolicy(securityPolicy)
  @Test
    ServerCallHandler<Empty, Empty> callHandler =
    blockingSecurityPolicy.provideNextCheckAuthorizationResult(Status.ABORTED);
        new BinderClientTransportBuilder()
  }



          .setFullMethodName("test/method")
  public void testRequestWhileStreamIsWaitingOnCall_b154088869() throws Exception {
    securityPolicy
    @Override
          .build();
      throws InterruptedException {
    public synchronized void messagesAvailable(StreamListener.MessageProducer messageProducer) {
  private final ObjectPool<ScheduledExecutorService> executorServicePool =
  /**
    BlockingBinderDecorator<BlackHoleOneWayBinderProxy> decorator = new BlockingBinderDecorator<>();
    stream.request(3);
  }
import android.content.Context;
import android.os.RemoteException;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public BinderClientTransportBuilder setPreAuthorizeServer(boolean preAuthorizeServer) {
            .setSecurityPolicy(securityPolicy)
      while (!messageProducers.isEmpty()) {
  public void testTransactionForDiscardedCall_b155244043() throws Exception {
  private static final long TIMEOUT_SECONDS = 5;
        .takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS)
    private final SettableFuture<Boolean> isTerminated = SettableFuture.create();
 * Client-side transport tests for binder channel. Like BinderChannelSmokeTest, this covers edge
    @CanIgnoreReturnValue
  }
        transport.newStream(streamingMethodDesc, new Metadata(), CallOptions.DEFAULT, tracers);

 * Licensed under the Apache License, Version 2.0 (the "License");
      while (n > 0) {

        transport.newStream(methodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
    transport =
  }
    startAndAwaitReady(transport, transportListener);
            messageProducers.remove();
    transportListener.awaitTermination();

    ClientStream stream =
    transport =
    transportListener.awaitReady();
        throw new IllegalStateException("transportShutdown() already called");
    transportListener.awaitReady();
        wait();
    stream.cancel(Status.CANCELLED);


    stream.writeMessage(marshaller.stream(Empty.getDefaultInstance()));
                respObserver.onNext(req);
import java.util.concurrent.ScheduledExecutorService;

  }
    stream.start(streamListener);
    transport.start(transportListener).run();
    }
    assertThat(transportStatus.getCode()).isEqualTo(Code.PERMISSION_DENIED);
   */
        OneWayBinderProxy.wrap(new FakeDeadBinder(), offloadServicePool.getObject()));
import androidx.test.ext.junit.runners.AndroidJUnit4;
  public void setUp() throws Exception {
  }
import java.util.concurrent.ExecutorService;

import java.util.concurrent.Executors;
        new ThrowingOneWayBinderProxy(decorator.takeNextRequest());
    stream.halfClose();
    assertThat(clientStatus.getDescription()).contains("Failed to observe outgoing binder");
      }
    stream.start(streamListener);
    @Override
      new ClientStreamTracer[] {new ClientStreamTracer() {}};
    HostServices.configureService(
            .build();


    transportListener.awaitTermination();
import io.grpc.internal.ClientStream;
    transport.start(transportListener).run();
    // Wait until we receive the first message.
    ThrowingOneWayBinderProxy endpointBinder =
import io.grpc.internal.ManagedClientTransport;

              for (int i = 0; i < 100; i++) {
        } catch (InterruptedException inte) {
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
    serverAddress = HostServices.allocateService(appContext);
    transport.start(transportListener).run();
        return results.take();

  @Test
    shutdownAndTerminate(offloadServicePool.getObject());
          n -= 1;
    transport =
        }
        HostServices.serviceParamsBuilder()

            .setReadyTimeoutMillis(1_234)
        serverAddress,
    transport.shutdownNow(Status.UNKNOWN.withDescription("reasons"));
  @Test

import org.junit.After;
    public BinderClientTransportBuilder setSecurityPolicy(SecurityPolicy securityPolicy) {
    private final SettableFuture<Status> shutdownStatus = SettableFuture.create();
    transport =
              respObserver.onCompleted();
            .setOffloadExecutorPool(offloadServicePool);
    Status transportStatus = transportListener.awaitShutdown();
        while (closedStatus == null && messageProducers.isEmpty()) {
  public void testBlackHoleSecurityPolicyPreAuthTimeout() throws Exception {
    public Metadata headers;
    public synchronized int drainMessages() throws IOException {
            .setSecurityPolicy(securityPolicy)


        new BinderClientTransportBuilder().setSecurityPolicy(blockingSecurityPolicy).build();
        new ThrowingOneWayBinderProxy(decorator.takeNextRequest());
  }
  }
    public void transportTerminated() {
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
import io.grpc.binder.HostServices;
    stream.start(streamListener);
import org.junit.Before;
    ThrowingOneWayBinderProxy serverBinder =
        }
import io.grpc.binder.internal.OneWayBinderProxies.BlockingBinderDecorator;
    transport.start(transportListener).run();

    public synchronized Status awaitClose() {
        new BlackHoleOneWayBinderProxy(decorator.takeNextRequest());
 *
            continue;
        new ThrowingOneWayBinderProxy(decorator.takeNextRequest());
  @Test
    }

    final BinderClientTransportFactory.Builder factoryBuilder =
  }
    public void transportReady() {
  public void testAsyncSecurityPolicyCancelledUponExternalTermination() throws Exception {
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
  public void testAsyncSecurityPolicyPreAuthSuccess() throws Exception {
    }
        new BinderClientTransportBuilder()
    }
import io.grpc.Metadata;

    startAndAwaitReady(transport, transportListener);
            .setSecurityPolicy(securityPolicy)
      this.inUse = inUse;

              }
  private final ObjectPool<ScheduledExecutorService> offloadServicePool =
  @Test
    @Override
    private final Deque<MessageProducer> messageProducers = new ArrayDeque<>();
    // We should eventually see all messages despite receiving no more transactions from the server.
    assertThat(clientStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
    Status streamStatus = streamListener.awaitClose();
    @CanIgnoreReturnValue
      return n;
      if (!isTerminated.set(true)) {
  @Test
    startAndAwaitReady(transport, transportListener);

                    BinderServerBuilder.forAddress(serverAddress, receiver)
    assertThat(transportStatus.getCode()).isEqualTo(Code.INTERNAL);
        return Status.fromThrowable(e);
      this.closedStatus = status;
import io.grpc.MethodDescriptor;
    // Use a special SecurityPolicy that lets us act before the transport is setup/ready.
    // The message producer shouldn't throw an exception if we drain it now.

    public void transportInUse(boolean inUse) {
    stream.writeMessage(marshaller.stream(Empty.getDefaultInstance()));
        transport.newStream(streamingMethodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
    serverBinder.setRemoteException(doe);
import java.util.concurrent.BlockingQueue;
            .setReadyTimeoutMillis(1_234)
            .setBinderDecorator(decorator)


    assertThat(transportStatus.getCode()).isEqualTo(Code.DEADLINE_EXCEEDED);
        .setResult(Status.PERMISSION_DENIED.withDescription("xyzzy"));
    ClientStream stream =
import android.os.Parcel;
            (req, respObserver) -> {
    stream.request(2);
    securityPolicy.takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS).setResult(exception);
    ClientStream stream =
      return shutdownStatus.get(TIMEOUT_SECONDS, SECONDS);
    stream.request(2);
            .build();
    transport.start(transportListener).run();
    transportListener.awaitTermination();
  BinderClientTransport transport;
        OneWayBinderProxy.Decorator binderDecorator) {
  MethodDescriptor<Empty, Empty> streamingMethodDesc =
  @Test
  }
 * you may not use this file except in compliance with the License.
      }
  @Test
      factoryBuilder.setSecurityPolicy(securityPolicy);
    transportListener.awaitShutdown();
    }
      MethodDescriptor.newBuilder(marshaller, marshaller)
            continue;

    }
  @Test
        transport.newStream(streamingMethodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
import com.google.errorprone.annotations.CanIgnoreReturnValue;
  }

    public void headersRead(Metadata headers) {
  }
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();

import java.io.IOException;
        }
    ThrowingOneWayBinderProxy endpointBinder =
    ServerCallHandler<Empty, Empty> streamingCallHandler =
                (service, receiver) ->
import java.util.Deque;
            .setReadyTimeoutMillis(1_234)
    ClientStream stream =
    }
import io.grpc.stub.ServerCalls;
  public void testServerBinderDeadOnArrival() throws Exception {
            .setPreAuthorizeServer(false)
  @Test
  }
import io.grpc.internal.StreamListener;
    // If the transport gave up waiting on auth, it should cancel its request.
      }
}
    // If the transport gave up waiting on auth, it should cancel its request.
                        .build())
            .build();

    ClientStream stream =
    }
    @Override


    assertThat(transportStatus.getDescription()).contains("1234");
    stream.writeMessage(marshaller.stream(Empty.getDefaultInstance()));
    @CanIgnoreReturnValue
        new BinderClientTransportFactory.Builder()
  }
  public void testBlackHoleSecurityPolicyAuthTimeout() throws Exception {
  private static final class TestTransportListener implements ManagedClientTransport.Listener {
import io.grpc.internal.ObjectPool;

    }
 * cases not exercised by AbstractTransportTest, but in this case we're dealing with rare ordering
    decorator.putNextResult(serverBinder);
  public void testAsyncSecurityPolicyAuthSuccess() throws Exception {
        throws InterruptedException, IOException {
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.io.InputStream;

    transportListener.awaitTermination();
import io.grpc.binder.BinderServerBuilder;
        transport.newStream(streamingMethodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
import java.util.concurrent.LinkedBlockingQueue;
    streamListener.readAndDiscardMessages(2);
import static com.google.common.truth.Truth.assertThat;
    BlockingBinderDecorator<OneWayBinderProxy> decorator = new BlockingBinderDecorator<>();

          if (message == null) {
    transport = new BinderClientTransportBuilder().setSecurityPolicy(securityPolicy).build();
    decorator.putNextResult(decorator.takeNextRequest());  // Server's "Endpoint" Binder.
      }

  }
    }
    // Now cancel the stream, forcing it to close.
import io.grpc.CallOptions;
    RuntimeException exception = new NullPointerException();
          .newClientTransport(serverAddress, new ClientTransportOptions(), null);
    assertThat(preAuthRequest.isCancelled()).isTrue();

 * limitations under the License.
      int n = 0;
package io.grpc.binder.internal;
      isReady.get(TIMEOUT_SECONDS, SECONDS);
    assertThat(transport.getOngoingCalls()).hasSize(1);
    public Status checkAuthorization(int uid) {
    /** Blocks until at least one MessageProducer has been provided for reading. */
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
            .setServerFactory(
    public synchronized void awaitMessages() throws InterruptedException {
    transport.start(transportListener).run();

    endpointBinder.dropAllTransactions(true);
    @GuardedBy("this")
    DeadObjectException doe = new DeadObjectException("ouch");
        transport.newStream(streamingMethodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
      }
            messageProducers.remove();
              respObserver.onCompleted();
        }
  public void testTxnFailureDuringSetup() throws Exception {
      MethodDescriptor.newBuilder(marshaller, marshaller)
import io.grpc.protobuf.lite.ProtoLiteUtils;
 * You may obtain a copy of the License at
    stream.writeMessage(marshaller.stream(Empty.getDefaultInstance()));
            .build());
    shutdownAndTerminate(executorServicePool.getObject());
      isTerminated.get(TIMEOUT_SECONDS, SECONDS);
      this.headers = headers;
            .setPreAuthorizeServer(true)
    transport = new BinderClientTransportBuilder().build();
public final class BinderClientTransportTest {
    public synchronized void readAndDiscardMessages(int n)
      return closedStatus;

  private class BinderClientTransportBuilder {

    // Take the next authRequest but don't respond to it, in order to trigger the ready timeout.
  @After
    assertThat(transportStatus.getCause()).isEqualTo(exception);
  MethodDescriptor<Empty, Empty> methodDesc =

import io.grpc.binder.internal.SettableAsyncSecurityPolicy.AuthRequest;

 * than a channel.
          n += 1;
    }
  private final Context appContext = ApplicationProvider.getApplicationContext();
          .setType(MethodDescriptor.MethodType.UNARY)
            });
 * Unless required by applicable law or agreed to in writing, software

/**
      throw new AssertionError("executor failed to terminate promptly");
      return factoryBuilder
    streamListener.awaitMessages();
    }
    transport.handleTransaction(callId, p);
    Status shutdownStatus = transportListener.awaitShutdown();
            .setPreAuthorizeServer(false)
      BinderClientTransport transport, TestTransportListener transportListener) throws Exception {

import io.grpc.binder.SecurityPolicy;
    OneWayBinderProxy unusedServerBinder = decorator.takeNextRequest();
        new BinderClientTransportBuilder()
      messageProducers.add(messageProducer);
    public void provideNextCheckAuthorizationResult(Status status) {

    transportListener.awaitTermination();
    transport = new BinderClientTransportBuilder().setBinderDecorator(decorator).build();
    stream.cancel(Status.UNKNOWN);
      if (!this.shutdownStatus.set(shutdownStatus)) {
          }
  public void testBadTransactionStreamThroughput_b163053382() throws Exception {
            .setSecurityPolicy(securityPolicy)
    assertThat(streamStatus.getCause()).isSameInstanceAs(doe);
  private static void shutdownAndTerminate(ExecutorService executorService)
import io.grpc.binder.internal.FakeDeadBinder;
import com.google.common.util.concurrent.SettableFuture;
 */
    /** Discards any messages available on the stream without reading them. Does not block. */
    streamListener.readAndDiscardMessages(100);
      try {
    transport =
    }
  private static final class TestStreamListener implements ClientStreamListener {
import io.grpc.binder.internal.OneWayBinderProxies.BlackHoleOneWayBinderProxy;
import io.grpc.binder.AndroidComponentAddress;
    transport =
    HostServices.awaitServiceShutdown();
            .addMethod(methodDesc, callHandler)
    decorator.putNextResult(
    ClientStream stream =
    }
    transport.start(transportListener).run();
    stream.halfClose();

    transportListener.awaitTermination();
    Parcel p = Parcel.obtain();
    transport.shutdownNow(Status.OK);
 * Copyright 2020 The gRPC Authors
        new BinderClientTransportBuilder()
    private Status closedStatus;
    decorator.putNextResult(endpointBinder);

    }
    public BinderClientTransport build() {

 *
            .setSourceContext(appContext)
    assertThat(transportStatus.getDescription()).contains("xyzzy");
 * issues at the transport level, so we use a BinderTransport.BinderClientTransport directly, rather
    public void awaitTermination() throws Exception {
    Status transportStatus = transportListener.awaitShutdown();
import org.junit.Test;
          .setFullMethodName("test/methodServerStreaming")
    }
    public boolean ready;
    assertThat(transportStatus.getDescription()).contains("xyzzy");
    assertThat(shutdownStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
    }
    stream.request(1000);
    startAndAwaitReady(transport, transportListener);
          wait();
  }

        throw new IllegalStateException("isTerminated() already called");
import io.grpc.ClientStreamTracer;
    }

    assertThat(transportStatus.getCode()).isEqualTo(Code.INTERNAL);
      if (!isReady.set(true)) {
    stream.start(streamListener);
    AuthRequest authRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS);
  public void testBlackHoleEndpointConnectTimeout() throws Exception {
  @Test
      return this;
    transport =
        new BinderClientTransportBuilder()
      }
    }
    streamListener.drainMessages();
        ServerServiceDefinition.builder("test")
    transport = new BinderClientTransportBuilder().setBinderDecorator(decorator).build();
            .build();

        }
  }
  }
          .setType(MethodDescriptor.MethodType.SERVER_STREAMING)
    transport = new BinderClientTransportBuilder().setBinderDecorator(decorator).build();
  @Before
    startAndAwaitReady(transport, transportListener);
  }


    stream.halfClose();
    transport.start(transportListener).run();
    decorator.putNextResult(endpointBinder);
            .setPreAuthorizeServer(true)
    transportListener.awaitTermination();
    AuthRequest authRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS);
    int callId = transport.getOngoingCalls().keySet().iterator().next();
    }
    ClientStream stream =
      }
  }
import io.grpc.Status;
    assertThat(transportStatus.getCode()).isEqualTo(Code.DEADLINE_EXCEEDED);
import com.google.errorprone.annotations.concurrent.GuardedBy;
      ready = true;
        ServerCalls.asyncUnaryCall(
          if (message == null) {
  public void testAsyncSecurityPolicyAuthFailure() throws Exception {
  private final TestStreamListener streamListener = new TestStreamListener();
        .setResult(Status.PERMISSION_DENIED.withDescription("xyzzy"));
import io.grpc.ServerServiceDefinition;
        try (InputStream message = messageProducers.peek().next()) {
    ServerServiceDefinition serviceDef =
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
  public void testAsyncSecurityPolicyPreAuthFailure() throws Exception {
    // Unblock the SETUP_TRANSPORT handshake and make sure it becomes ready in the usual way.
    assertThat(transportStatus.getDescription()).contains("1234");
    BlockingBinderDecorator<ThrowingOneWayBinderProxy> decorator = new BlockingBinderDecorator<>();
    BlockingBinderDecorator<ThrowingOneWayBinderProxy> decorator = new BlockingBinderDecorator<>();
  private static void startAndAwaitReady(
    @Override
    public void transportShutdown(Status shutdownStatus, DisconnectError disconnectError) {
      notifyAll();
      return this;
    // This shouldn't throw an exception.
            .build();

  static class BlockingSecurityPolicy extends SecurityPolicy {
    p.recycle();
    Status transportStatus = transportListener.awaitShutdown();

            .setPreAuthorizeServer(true)
      return this;
    transport =
        try {
    @Override
    transport.start(transportListener).run();

    Status transportStatus = transportListener.awaitShutdown();
  @Test


  public void testNewStreamBeforeTransportReadyFails() throws Exception {
          throw closedStatus.withDescription("premature close").asRuntimeException();
    ClientStream stream =
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
    transport = new BinderClientTransportBuilder().build();
    // Take the next authRequest but don't respond to it, in order to trigger the ready timeout.
import io.grpc.internal.DisconnectError;
    Status streamStatus = streamListener.awaitClose();

          wait();
      } catch (InterruptedException e) {
    stream.start(streamListener);
    }


            .addMethod(streamingMethodDesc, streamingCallHandler)
    transport.start(transportListener).run();


    AuthRequest preAuthRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS);
    /** Blocks until {@code n} messages can be produced (and discarded). */
    @Override
    transport = new BinderClientTransportBuilder().build();
   * A SecurityPolicy that blocks the transport authorization check until a test sets the outcome.
import io.grpc.internal.ClientStreamListener;

    }
import org.junit.runner.RunWith;
          }
    Status transportStatus = transportListener.awaitShutdown();
            });

    assertThat(shutdownStatus.getCause()).isInstanceOf(RemoteException.class);
        throw new IllegalStateException("isTerminated() already called");
  BlockingSecurityPolicy blockingSecurityPolicy = new BlockingSecurityPolicy();
    assertThat(streamListener.awaitClose().getCode()).isEqualTo(Code.INTERNAL);
        transport.newStream(streamingMethodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
    transport = new BinderClientTransportBuilder().build();
      notifyAll();
  public void testShutdownBeforeStreamStart_b153326034() throws Exception {
    private final SettableFuture<Boolean> isReady = SettableFuture.create();
    assertThat(transportStatus.getCode()).isEqualTo(Code.PERMISSION_DENIED);
    stream.start(streamListener);

import io.grpc.internal.FixedObjectPool;
    endpointBinder.setRemoteException(doe);
import java.util.ArrayDeque;
    stream.start(streamListener);
  MethodDescriptor.Marshaller<Empty> marshaller =
 * See the License for the specific language governing permissions and
  @Test
  @Test
    RuntimeException exception = new NullPointerException();

    assertThat(streamStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
              respObserver.onNext(req);
import static java.util.concurrent.TimeUnit.SECONDS;
    executorService.shutdownNow();
            .build();
    assertThat(streamStatus.getCause()).isSameInstanceAs(doe);

            .build();
    @Override
import android.os.DeadObjectException;
    securityPolicy
          .build();
      return this;
    transportListener.awaitTermination();

            .build();
    public void onReady() {
    securityPolicy.takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS).setResult(exception);
        new BinderClientTransportBuilder()
  @Test
    stream.writeMessage(marshaller.stream(Empty.getDefaultInstance()));
    stream.start(streamListener);
    public synchronized void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {
    stream.halfClose();
          throw new AssertionError("Interrupted waiting for close");
    blockingSecurityPolicy.provideNextCheckAuthorizationResult(Status.OK);
      }
  private final TestTransportListener transportListener = new TestTransportListener();
    assertThat(transportStatus.getCause()).isEqualTo(exception);
        transport.newStream(methodDesc, new Metadata(), CallOptions.DEFAULT, tracers);
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
    public BinderClientTransportBuilder setBinderDecorator(

 */
 *     http://www.apache.org/licenses/LICENSE-2.0
    public BinderClientTransportBuilder setReadyTimeoutMillis(int timeoutMillis) {

      while (closedStatus == null) {
    assertThat(transportStatus.getDescription()).contains("1234");
    @GuardedBy("this")
  @Test
    stream.request(1);
    public boolean inUse;

    BlackHoleOneWayBinderProxy endpointBinder =
  @Test
  }
        new BinderClientTransportBuilder()
    assertThat(streamStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
            (req, respObserver) -> {
  }
    transport.start(transportListener).run();
      while (messageProducers.isEmpty()) {
    transport.start(transportListener).run();
          .buildClientTransportFactory()
    public Status awaitShutdown() throws Exception {
    // Send a transaction to the no-longer present call ID. It should be silently ignored.

            .setPreAuthorizeServer(false)

    public void awaitReady() throws Exception {

    Status transportStatus = transportListener.awaitShutdown();

                        .addService(serviceDef)
    transport = new BinderClientTransportBuilder().build();
import io.grpc.ServerCallHandler;

      factoryBuilder.setPreAuthorizeServers(preAuthorizeServer);
import javax.annotation.Nullable;
    assertThat(authRequest.isCancelled()).isTrue();
    // Without the fix, this loops forever.
      new FixedObjectPool<>(Executors.newScheduledThreadPool(1));
            .setSecurityPolicy(securityPolicy)
    if (!executorService.awaitTermination(TIMEOUT_SECONDS, SECONDS)) {
        if (closedStatus != null) {
        try (InputStream message = messageProducers.peek().next()) {
    decorator.putNextResult(endpointBinder);
      factoryBuilder.setBinderDecorator(binderDecorator);
    transport.start(transportListener).run();
            .setScheduledExecutorPool(executorServicePool)
  private static final ClientStreamTracer[] tracers =
        .takeNextAuthRequest(TIMEOUT_SECONDS, SECONDS)
    private final BlockingQueue<Status> results = new LinkedBlockingQueue<>();

import io.grpc.binder.internal.OneWayBinderProxies.ThrowingOneWayBinderProxy;
  public void testTxnFailurePostSetup() throws Exception {
      results.add(status);
    transportListener.awaitReady();
    assertThat(transportStatus.getCode()).isEqualTo(Code.DEADLINE_EXCEEDED);
    DeadObjectException doe = new DeadObjectException("ouch");

    @CanIgnoreReturnValue
        ServerCalls.asyncServerStreamingCall(
    transportListener.awaitTermination();
    Status transportStatus = transportListener.awaitShutdown();
    @Nullable
@RunWith(AndroidJUnit4.class)
  public void testMessageProducerClosedAfterStream_b169313545() throws Exception {
