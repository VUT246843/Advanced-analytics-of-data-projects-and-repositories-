        runnable = null;
      @Override
        // method.
    Metadata requestHeaders = new Metadata();
            executor.getScheduledExecutorService(),
    if (timeoutNanos != null) {
            PerfMark.createTag());
      public InetSocketAddress getListenSocketAddress() {
      return new InetSocketAddress(12345);
        }

    assertEquals(server, io.grpc.InternalServer.SERVER_CONTEXT_KEY.get(callContext));
          ServerCallHandler<ReqT, RespT> next) {
    mutableFallbackRegistry.addService(ServerServiceDefinition.builder(
    };
import static org.mockito.ArgumentMatchers.anyString;
    assertTrue(before.end);

            ServerCallHandler<ReqT, RespT> next) {
    assertEquals(1, timer.forwardNanos(1));
import org.junit.Rule;
    assertEquals(Status.Code.UNIMPLEMENTED, status.getCode());
    assertTrue(onMessageCalled.get());

      HandlerRegistry.class,
    ServerTransportListener listener;
          } catch (Exception ex) {
import org.junit.Before;
    assertEquals(Status.UNKNOWN.getCode(), statusCaptor.getValue().getCode());
  @Mock
        .set(key1, "ouch")
    verify(stream).setListener(streamListenerCaptor.capture());
          @Override
    assertEquals("value1", key1.get(ctx2));
  public void basicExchangeSuccessful() throws Exception {
    ServerTransportListener transportListener
  public void shutdownNowAfterShutdown() throws IOException {
import static org.junit.Assert.assertNull;
    assertTrue(serverTransport.shutdown);
    assertEquals(Status.Code.UNIMPLEMENTED, status.getCode());
    @Override
import java.net.SocketAddress;
    class MaybeDeadlockingServer extends SimpleServer {
import java.util.concurrent.atomic.AtomicInteger;
                        Metadata headers) {
import java.io.ByteArrayInputStream;
    assertFalse(builder.channelz.containsServer(server.getLogId()));

    transportListener.transportReady(Attributes.EMPTY);
    IllegalStateException e = assertThrows(IllegalStateException.class, () -> server.getPort());
  @SuppressWarnings("CheckReturnValue")
        return null;
    }
        context, contextCancelled, null);
            contextCancelled.set(true);
    server.shutdown();
import io.grpc.ServerCallExecutorSupplier;
    assertEquals(2, executor.runDueTasks());
            Context.ROOT.withCancellation(),
      @Nullable Long timeoutNanos) throws Exception {
  public void executorSupplierFutureNotSet() throws Exception {
  @Test
    assertNull(key3.get(ctx2));
    } catch (TestError t) {

    DelayedShutdownServerTransport serverTransport = new DelayedShutdownServerTransport();
import static org.mockito.Mockito.verify;
    when(executorPool.getObject()).thenReturn(executor.getScheduledExecutorService());
        synchronized (lock) {
    assertThat(statusCaptor.getValue().asException())
  @Test
      }
    AtomicReference<Context> context = new AtomicReference<>();


import static org.mockito.Mockito.when;
        .messagesAvailable(any(StreamListener.MessageProducer.class));
        }
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
    SERVER_CONTEXT.cancel(null);
}
    verify(callListener).onHalfClose();
    listener.setListener(mockListener);

    verify(stream).close(status, trailers);
  private void createServer() {
    assertFalse(context.get().isCancelled());
    assertThat(server.getListenSockets()).isEqualTo(addrs);
  }
          public void cancelled(Context context) {
  private ServerCall.Listener<String> callListener;
  }
    verifyExecutorsNotReturned();
                final Context initial = Context.current();
    public void execute(Runnable r) {

        StatsTraceContext.newServerContext(streamTracerFactories, "Waiter/serve", requestHeaders);
          }

            call.getMethodDescriptor(),
    final AtomicReference<Context> callContextReference = new AtomicReference<>();
    assertEquals(1, executor.runDueTasks());
    mutableFallbackRegistry.addService(ServerServiceDefinition.builder(
    // Closing the InputStream is done by the delegated listener (generally ServerCallImpl)
        .set(key2, "blabla")
    final CyclicBarrier barrier = new CyclicBarrier(2);
        public Attributes transportReady(Attributes attrs) {
      @Override
        }
    createAndStartServer();

        = new JumpToApplicationThreadServerStreamListener(
    createAndStartServer();
import org.mockito.junit.MockitoJUnit;
  @Test
import static org.junit.Assert.assertThrows;
            capturedContexts.add(ctx);
        public boolean shouldAccept(Runnable runnable) {
        return next.startCall(call, headers);
import org.junit.Test;
                    onReadyCalled.set(true);
    return streamListener;
 * limitations under the License.
            = new AtomicReference<>();
    assertNotNull("shutdownNow status", serverTransport.shutdownNowStatus);
      }
              public ServerCall.Listener<String> startCall(
      ret.set(null);

      Status shutdownNowStatus;
          throw new AssertionError(ex);
  }
import org.mockito.Captor;

            }).build());
import static org.junit.Assert.assertNotSame;
  private void ensureServerStateNotLeaked() {
  public void stopImmediate() throws IOException {
    assertFalse(context.get().isCancelled());
        .getServerSockets(id(server), id(transport), /*maxPageSize=*/ 1);
    };
      }
    ServerTransportListener transportListener
            = transportServer.registerNewServerTransport(new SimpleServerTransport());
    @Override
    @Override
                  @Override

    JumpToApplicationThreadServerStreamListener listener

      listener.transportTerminated();
    inOrder.verify(stream).cancel(statusCaptor.capture());
  }

      executor.runDueTasks();
    assertFalse(callReference.get().isCancelled());
    }
    InOrder inOrder = inOrder(stream);
  public void testCallContextIsBoundInListenerCallbacks() throws Exception {
    createAndStartServer();

  private static final Context.Key<String> SERVER_TRACER_ADDED_KEY = Context.key("tracer-added");
  }
    };

    assertThat(switchingExecutor.runnable).isNotNull();
                  ServerCall<String, Integer> call,
  @BeforeClass
  private final InternalChannelz channelz = new InternalChannelz();
            }).build());
import java.util.concurrent.Executor;
    final Object lock = new Object();
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, remoteAddr).build());
import static io.grpc.InternalChannelz.id;
 * Unless required by applicable law or agreed to in writing, software
            ServerCall<String, Integer> call,
  }
      assertSame(expectedT, t);
    assertEquals(expectedTransportAttrs, filter2TerminationCallbackArgument.get());
    transportListener.transportReady(Attributes.EMPTY);
                  @Override
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");

        // To deadlock, a lock would need to be held while this method is in progress.
      runnable = r;
      @Override
  }
import static org.mockito.AdditionalAnswers.delegatesTo;
    Status status = statusCaptor.getAllValues().get(1);
    private Runnable runnable;
      MethodDescriptor<String, Integer> method,
                        ServerCall<String, Integer> call,
              .build(), attrs);
          Context ctx = Context.current().withValue(key1, "value1");
    createServer();
  private void verifyExecutorsReturned() {
              }
                    streamTracerFactories, "Waiter/serve", requestHeaders);
            Metadata headers,
  @Test
import static org.junit.Assert.fail;
        @Override
    final AtomicBoolean  onReadyCalled = new AtomicBoolean(false);
    @Override

    // For close status OK:
    callListener = new ServerCall.Listener<String>() {
  @Test
    };

  }
    String decompressorName = "NON_EXISTENT_DECOMPRESSOR";
  @Test
      }
      assertSame(ex, e);
    createServer();

    server = new ServerImpl(builder, transportServer, SERVER_CONTEXT);
        = transportServer.registerNewServerTransport(new SimpleServerTransport());

    assertTrue(callReference.get().isCancelled());
    assertEquals("value1", key1.get(ctx1));
      assertEquals(
    transportServer = new SimpleServer();
    createAndStartServer();
    // This assert that stream.setListener(jumpListener) is called before stream.cancel(), which
            stream,
      };
    AtomicReference<Context> context = new AtomicReference<>();
    }
        });
    assertTrue(server.isTerminated());
                  }
        .hasMessageThat().contains("context timed out");
                    // Check that the bound context is the same as the initial one.
  public void noPendingTasks() {
  }
        new AtomicReference<>();
              @Override
import org.mockito.ArgumentMatchers;
              .set(key2, "blabla")
  public void binaryLogInstalled() throws Exception {
    ServerInterceptor interceptor1 = new ServerInterceptor() {
    ArgumentCaptor<ServerCall<?,?>> callCapture = ArgumentCaptor.forClass(ServerCall.class);
import io.grpc.Metadata;
    assertEquals(0, server.getStats().get().callsSucceeded);
      throws Exception {
      delegatesTo(new HandlerRegistry() {
        = new JumpToApplicationThreadServerStreamListener(
      ensureServerStateNotLeaked();

  @Test
    verify(stream).close(statusCaptor.capture(), any(Metadata.class));
  public static void beforeStartUp() {
    inOrder.verify(stream).setListener(any(ServerStreamListener.class));
    streamListener.closed(Status.OK);
    createAndStartServer();
    };
  @Test
                assertNotNull(call);
    assertEquals(1, executor.runDueTasks());
    verify(stream).close(statusCaptor.capture(), any(Metadata.class));
                    checkContext();

import io.grpc.ServerTransportFilter;

  }
  public void testNoDeadlockOnShutdown() throws Exception {

  @Test
import static org.mockito.Mockito.times;
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
      ensureServerStateNotLeaked();
        // noop
                return callListener;
            }).build());
      call.sendMessage(extraResponse);
  private MutableHandlerRegistry mutableFallbackRegistry = new MutableHandlerRegistry();

          readyCallbackCalled.incrementAndGet();
    server.shutdown();
          } catch (Exception ex) {
            ctx.detach(origCtx);
      listener.serverShutdown();
    assertTrue(intercepted.get());
          Context ctx = Context.current().withValue(key2, "value2");
  }
    }
    builder.addService(
    assertTrue(server.isShutdown());
      return ret;
      public void shutdown() {}
            ServerCallHandler<ReqT, RespT> next) {

                    streamTracerFactories, "Waiter/serve", requestHeaders);
    if (extraResponse != null) {
    assertFalse(context.get().isCancelled());
      @Override

            Context.ROOT.withCancellation(),
    verify(executorPool).returnObject(same(executor.getScheduledExecutorService()));
        shutdown = true;
    SingleExecutor switchingExecutor = new SingleExecutor();
        .addMethod(METHOD,
    assertEquals(1, executor.numPendingTasks(CONTEXT_CLOSER_TASK_FILTER));
import io.grpc.internal.testing.TestServerStreamTracer;
      String request,
    verifyNoMoreInteractions(fallbackRegistry);
  @Mock
        .set(key3, "puff")
    DelayedShutdownServerTransport serverTransport = new DelayedShutdownServerTransport();
      public <ReqT, RespT> Executor getExecutor(ServerCall<ReqT, RespT> call, Metadata metadata) {
    assertThat(callReference.get()).isNull();
import org.mockito.ArgumentCaptor;
    Metadata requestHeaders = new Metadata();
  public void interceptors() throws Exception {
  private static class SimpleServer implements io.grpc.internal.InternalServer {

              .set(key1, "yalayala")
    assertEquals("value1", key1.get(ctx3));
        StatsTraceContext.newServerContext(streamTracerFactories, "Waiter/serve", requestHeaders);

    assertFalse(callReference.get().isCancelled());
    }
  }
                  ServerCall<String, Integer> call,

    verifyExecutorsAcquired();
    assertThat(added.sockets).containsExactly(transport);
    RuntimeException expectedT = new RuntimeException();
  private class SimpleServerTransport implements ServerTransport {
    when(mockSupplier.getExecutor(any(ServerCall.class), any(Metadata.class)))
        return channel;
    transportListener.transportReady(Attributes.EMPTY);

  }
      private long time;
    basicExchangeSuccessful();
    try {
  @Test
    final AtomicInteger readyCallbackCalled = new AtomicInteger(0);

      if (runnable != null) {
    server.start();
        new ClientTransportServersBuilder() {
      server.start();
                  Metadata headers) {
    assertNull(streamTracer.getServerCallInfo());
    verifyNoMoreInteractions(callListener);
    assertTrue(capturedContexts.isEmpty());
      @Override
  }
                throw status.asRuntimeException();
        return time;
        return newCtx.withValue(SERVER_TRACER_ADDED_KEY, "context added by tracer");
import io.grpc.InternalChannelz.ServerSocketsList;
                  callReference.set(call);
  @Test
    // fails with a non-OK status.
import io.grpc.Status.Code;
              }
                  public void onComplete() {
        shutdown = true;
      @Override
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);
  @Test
  public void startShutdownNowImmediateWithChildTransport() throws IOException {
              .set(key3, "puff")
import static org.mockito.ArgumentMatchers.isA;

    streamTracerFactories = Arrays.asList(streamTracerFactory);
import io.grpc.IntegerMarshaller;
        @Override
      requestHeaders.put(TIMEOUT_KEY, timeoutNanos);

import io.grpc.internal.SingleMessageProducer;
    builder.executorSupplier = new ServerCallExecutorSupplier() {

        public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    verifyNoMoreInteractions(executorPool);
    StatsTraceContext statsTraceCtx =
import io.grpc.util.MutableHandlerRegistry;
    transportListener.streamCreated(stream, "Waiter/nonexist", requestHeaders);
        = new JumpToApplicationThreadServerStreamListener(

          assertEquals(Attributes.newBuilder()
  public void channelz_serverStats() throws Exception {
    server.start();
    trailers.put(metadataKey, "another value");
    verify(stream).setListener(isA(ServerStreamListener.class));
    final AtomicReference<ServerCall<String, Integer>> callReference
    verify(fallbackRegistry).lookupMethod("Waiter/serve", AUTHORITY);
          Context origCtx = ctx.attach();

public class ServerImplTest {
          }
      MethodDescriptor.<String, Integer>newBuilder()
            executor.getScheduledExecutorService(),
      public void shutdown() {
import io.grpc.ServerServiceDefinition;

    assertThat(e).hasMessageThat().isEqualTo("Already terminated");
    final Context.Key<String> key2 = Context.key("key2");
    timer.forwardNanos(49);


      ensureServerStateNotLeaked();
    StatsTraceContext statsTraceCtx =
            executor.getScheduledExecutorService(),
    // isCancelled is expected to be true immediately after calling closed(), without needing
          }
                  }
    ServerTransportListener listener
      public void run() {
    assertEquals(0, timer.numPendingTasks());
    transportServer.registerNewServerTransport(serverTransport);
    ServerStreamListener mockListener = mock(ServerStreamListener.class);

    };
    assertNotNull(statusCaptor.getValue().getCause());
    verify(stream, atLeast(1)).statsTraceContext();
                }
    Attributes expectedTransportAttrs = Attributes.newBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      public void shutdown() {
      public <ReqT, RespT> Executor getExecutor(ServerCall<ReqT, RespT> call, Metadata metadata) {
        context.set(Context.current());
      SettableFuture<SocketStats> ret = SettableFuture.create();
    assertTrue(server.isShutdown());
  @Captor
    assertEquals(2, executor.runDueTasks());
    ShutdownRecordingTransport serverTransport = new ShutdownRecordingTransport();

    final Attributes.Key<String> key1 = Attributes.Key.create("test-key1");
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
  }
  public void getPort() throws Exception {
    assertFalse(server.isTerminated());
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
    ServerCallHandler<String, Integer> callHandler = new ServerCallHandler<String, Integer>() {
  }
        .thenReturn(streamTracer);
  public void halfClosed_runtimeExceptionCancelsCall() {
import static io.grpc.internal.GrpcUtil.TIMEOUT_KEY;
    try {
          barrier.await();
    testStreamClose_setup(callReference, context, contextCancelled, 50L);
    StatsTraceContext statsTraceCtx =
  }
    transportServer = new SimpleServer() {
            = transportServer.registerNewServerTransport(new SimpleServerTransport());
                };
          throw new AssertionError(ex);
  }
  }
            Context.ROOT.withCancellation(),
          return attrs.toBuilder()
        intercepted.set(true);
  @SuppressWarnings("unchecked")
    streamListener.closed(Status.CANCELLED);

 * you may not use this file except in compliance with the License.
    final AtomicInteger terminationCallbackCalled = new AtomicInteger(0);
    createAndStartServer();
      }
            .thenReturn(switchingExecutor);
    AtomicBoolean contextCancelled = new AtomicBoolean(false);
import static org.junit.Assert.assertNotNull;
    verify(executorPool, never()).returnObject(any(Executor.class));
                    onHalfCloseCalled.set(true);
    assertTrue(server.isTerminated());
            throw new AssertionError(ex);
    assertEquals(1, executor.runDueTasks());
    verifyExecutorsNotReturned();
    transportListener.transportReady(Attributes.EMPTY);
import io.grpc.MethodDescriptor;
    public void shutdown() {
  private ServerStream stream;
        StatsTraceContext.newServerContext(streamTracerFactories, "Waiter/serve", requestHeaders);
  @Mock
      public <ReqT, RespT> ServerMethodDefinition<?, ?> wrapMethodDefinition(
    assertThat(after.sockets).isEmpty();

        }

    final Status status = Status.ABORTED.withDescription("Oh, no!");
    assertTrue(server.isTerminated());
import io.grpc.InternalInstrumented;
    server.shutdownNow();
    server.shutdown();
    verifyNoMoreInteractions(executorPool);
            ServerCall<ReqT, RespT> call,
    server.shutdown();
  @Test
        .build();
    Metadata responseHeaders = new Metadata();
            ServerCall<ReqT, RespT> call,


 */
    try {
import java.util.concurrent.atomic.AtomicBoolean;
        // To deadlock, a lock would need to be held while this method is in progress.
      }
    assertThat(before.sockets).isEmpty();
          } finally {
    streamListener.onReady();

  private ArgumentCaptor<Metadata> metadataCaptor;
        super.shutdownNow(status);
    ServerTransportListener transportListener

  }
    assertEquals("value3", key3.get(ctx3));
    RuntimeException expectedT = new RuntimeException();
  public void onReady_errorCancelsCall() {

        public void transportTerminated(Attributes attrs) {
  private SimpleServer transportServer = new SimpleServer();
import static org.mockito.Mockito.doThrow;
          try {
    @Override
      return timer.getScheduledExecutorService();
import io.grpc.InternalLogId;

      public Context filterContext(Context context) {
            PerfMark.createTag());
                  @Override
      if (runnable != null) {
    doThrow(new IllegalStateException("Yeah")).doNothing()
  }
    assertEquals(1, executor.runDueTasks());
    TestError expectedT = new TestError();
          assertEquals(Attributes.newBuilder()
        shutdownNowStatus = status;
      }
            PerfMark.createTag());
                assertEquals("value", headers.get(metadataKey));
    listener.halfClosed();
    ServerCall<String, Integer> call = callReference.get();
    assertTrue(contextCancelled.get());
    mutableFallbackRegistry.addService(ServerServiceDefinition.builder(
                  Metadata headers) {
    final SocketAddress remoteAddr = mock(SocketAddress.class);

import io.grpc.HandlerRegistry;
package io.grpc.internal;
      assertSame(expectedT, t);
            StatsTraceContext.newServerContext(
    class ShutdownRecordingTransport extends SimpleServerTransport {
                callReference.set(call);
    } catch (RuntimeException t) {
    builder = new ServerImplBuilder(
    @Override
          transportListener.transportTerminated();
    JumpToApplicationThreadServerStreamListener listener
  public void transportFilters() throws Exception {
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
        }
    transportListener.transportReady(Attributes.EMPTY);
        }
      public void onReady() {
        }
    mutableFallbackRegistry.addService(

  }

          capturedContexts.add(Context.current().withValue(key3, "value3"));
  }
import io.grpc.Grpc;
import io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener;
        ArgumentMatchers.<Metadata>any());
    }
    verify(stream).setListener(isA(ServerStreamListener.class));

    @Override
    }
    final SettableFuture<Boolean> intercepted = SettableFuture.create();

    createAndStartServer();
    assertFalse(callReference.get().isCancelled());
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, remoteAddr)
        = transportServer.registerNewServerTransport(transport);

    };
                  @Override
        .messagesAvailable(new SingleMessageProducer(new ByteArrayInputStream(new byte[0])));
    when(streamTracerFactory.newServerStreamTracer(anyString(), any(Metadata.class)))
    ServerTransportListener transportListener
    }
    listener.setListener(mockListener);
  @Test
            stream,
    assertTrue(contextCancelled.get());
    assertTrue(onHalfCloseCalled.get());
      executor.runDueTasks();
      @Override
    assertEquals(1, executor.runDueTasks());

    verify(stream, atLeast(1)).statsTraceContext();
    createAndStartServer();
    }
    class DelayedShutdownServerTransport extends SimpleServerTransport {
    }

  @Test
        return addresses;
import java.util.Arrays;
    ServerSocketsList added = builder.channelz
            new ServerCallHandler<String, Integer>() {

  private ServerImpl server;
  private ArgumentCaptor<ServerStreamListener> streamListenerCaptor;
  public void testStreamClose_deadlineExceededTriggersImmediateCancellation() throws Exception {
      @Override
  private static final FakeClock.TaskFilter CONTEXT_CLOSER_TASK_FILTER =
    assertNotNull(streamListener);
    ServerInterceptor interceptor2 = new ServerInterceptor() {
import io.grpc.BinaryLog;
      });
    Status status = statusCaptor.getValue();
  private static final IntegerMarshaller INTEGER_MARSHALLER = IntegerMarshaller.INSTANCE;
import static org.junit.Assert.assertTrue;
  @Test
      }
  private static final StringMarshaller STRING_MARSHALLER = StringMarshaller.INSTANCE;
        StatsTraceContext.newServerContext(streamTracerFactories, "Waiter/serve", requestHeaders);
    verifyExecutorsReturned();


  }
    TestError expectedT = new TestError();
      public void shutdownNow(Status reason) {
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);
import org.junit.After;

  private void verifyExecutorsNotReturned() {
        Context newCtx = super.filterContext(context);
    assertThat(context.get().cancellationCause()).isNotNull();
          (int) extraResponse, INTEGER_MARSHALLER.parse(inputCaptor.getValue()).intValue());
  }
    Status status = statusCaptor.getValue();
        context, contextCancelled, null);
import io.grpc.ServiceDescriptor;
                  public void onReady() {
            String methodName, @Nullable String authority) {
    createAndStartServer();
    final List<InetSocketAddress> addresses =
    verifyExecutorsNotReturned();
                }).build());
    ServerStreamListener mockListener = mock(ServerStreamListener.class);
        .messagesAvailable(any(StreamListener.MessageProducer.class));
    JumpToApplicationThreadServerStreamListener listener
import static org.mockito.ArgumentMatchers.same;

  private static final Context.CancellableContext SERVER_CONTEXT =
    assertEquals("value2", key2.get(ctx2));
            Metadata headers) {
    ServerStreamListener streamListener = testStreamClose_setup(callReference,
  @Test
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);

    doThrow(expectedT).when(mockListener).halfClosed();
            stream,
    verify(stream).setCompressor(isA(Compressor.class));
        return addr;
    builder.fallbackHandlerRegistry(fallbackRegistry);
        try {
    public void shutdown() {
      }
import java.util.LinkedList;
    server.shutdown();
    StatsTraceContext statsTraceCtx =
    ServerStreamListener streamListener = streamListenerCaptor.getValue();
  }

    verify(fallbackRegistry).lookupMethod("Waiter/serve", AUTHORITY);
    verify(stream).close(same(status), ArgumentMatchers.<Metadata>notNull());
            METHOD,

    verifyExecutorsReturned();
    transportListener.streamCreated(stream, "Waiter/nonexist", requestHeaders);
    builder.addTransportFilter(new ServerTransportFilter() {
    assertTrue(serverTransport.shutdown);
import static org.junit.Assert.assertEquals;
  }
                  private void checkContext() {
    createServer();
  public void messageRead_errorCancelsCall() throws Exception {
  @After
      }

              .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, remoteAddr)
                    onCancelCalled.set(true);
    Context callContext = callContextReference.get();

        throw new IllegalStateException("Yeah!");
  @Captor
          // To deadlock, a lock would be needed for this call to proceed.
import io.grpc.ServerCall.Listener;

                    callReference.set(call);
      boolean shutdown;

    verify(fallbackRegistry).lookupMethod("Waiter/serve", AUTHORITY);
    assertEquals(0, executor.numPendingTasks());
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Status;
    transportServer = new SimpleServer() {
      verify(stream, times(2)).writeMessage(inputCaptor.capture());
      public List<InetSocketAddress> getListenSocketAddresses() {

      }

    }
    ServerTransportListener transportListener
          Context origCtx = ctx.attach();
    assertThat(e).hasMessageThat().isEqualTo("Not started");
    Context ctx1 = capturedContexts.poll();
  @Test
    call.sendHeaders(responseHeaders);
        }
        ServerServiceDefinition.builder(new ServiceDescriptor("Waiter", METHOD))
import io.perfmark.PerfMark;
    createAndStartServer();
    public List<InetSocketAddress> getListenSocketAddresses() {
  private void basicExchangeHelper(
import io.grpc.InternalChannelz;
              @Override
    transportServer.listener.serverShutdown();
      @Override
        public ServerMethodDefinition<?, ?> lookupMethod(
    RuntimeException expectedT = new RuntimeException();
            executor.getScheduledExecutorService(),
    createAndStartServer();
      new FakeClock.TaskFilter() {
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
    assertFalse(server.isTerminated());
import io.grpc.Attributes;
  @Test

    class DelayedShutdownServerTransport extends SimpleServerTransport {

    ServerTransportListener transportListener
    final CyclicBarrier barrier = new CyclicBarrier(2);
import io.grpc.InternalServerInterceptors;
    transportListener.transportReady(Attributes.EMPTY);
      executor.runDueTasks();
        @Override
      int firstResponse,
import javax.annotation.Nullable;
    }.start();
        return ServerMethodDefinition.create(
    ServerStreamListener streamListener = testStreamClose_setup(callReference,

      assertSame(expectedT, t);
    builder.intercept(interceptor2);
    try {
    transportServer.registerNewServerTransport(serverTransport);
    assertThat(server.getListenSockets()).isEqualTo(addresses);
    createAndStartServer();
    server.shutdown();
        }
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);
        Runnable r = runnable;
                  }

import java.net.InetSocketAddress;
    // The context isCancelled is expected to be true after all pending work is done,

    assertNotNull(streamListener);
  private void createAndStartServer() throws IOException {
    assertEquals(1, executor.runDueTasks());
                callContextReference.set(Context.current());
  public void startUp() throws IOException {
    verify(stream).writeHeaders(responseHeaders, true);
    assertFalse(server.isTerminated());
    // Close should never be called if asserts in listener pass.
    }.start();
            }).build());
    verify(stream, atLeast(1)).statsTraceContext();
    JumpToApplicationThreadServerStreamListener listener
                  public void onCancel() {
            Context.ROOT.withCancellation(),
        return executor.getScheduledExecutorService();
        new ServiceDescriptor("Waiter", METHOD))
        new ServiceDescriptor("Waiter", METHOD))
            PerfMark.createTag());

    try {
    assertNotNull(call);
    ServerTransportListener transportListener

  @Test
            InternalServerInterceptors.interceptCallHandlerCreate(
    };
  /** Allows more precise catch blocks than plain Error to avoid catching AssertionError. */
              @Override

    transportServer = new SimpleServer() {
    AtomicReference<ServerCall<String, Integer>> callReference = new AtomicReference<>();
        @Override
    // be cancelled.
              .set(key2, "blabla")
        @Override
  /** Set up for test. */
import java.util.concurrent.TimeUnit;
    } catch (TestError t) {


    ServerCallExecutorSupplier mockSupplier = mock(ServerCallExecutorSupplier.class);
    builder.intercept(interceptor1);
    }
      Integer extraResponse) throws Exception {
import static org.mockito.Mockito.never;
    server.awaitTermination();
    // Used in InProcessTransport when set to include the cause with the status
import static org.mockito.Mockito.mock;
    verify(callHandler).startCall(ArgumentMatchers.<ServerCall<String, Integer>>any(),
    Metadata requestHeaders = new Metadata();
              public ServerCall.Listener<String> startCall(

            .addMethod(METHOD,
    ArgumentCaptor<InputStream> inputCaptor = ArgumentCaptor.forClass(InputStream.class);

        = new AtomicReference<>();
    public InternalLogId getLogId() {
      ensureServerStateNotLeaked();
    listener.transportTerminated();
            new ServerCallHandler<String, Integer>() {
    verifyNoMoreInteractions(executorPool);
    streamListener.closed(Status.OK);
    final AtomicReference<Attributes> filter1TerminationCallbackArgument =
    assertEquals(Status.Code.UNIMPLEMENTED, statusCaptor.getValue().getCode());
      this.listener = listener;
    verifyExecutorsReturned();
        = new JumpToApplicationThreadServerStreamListener(
    assertEquals(1, executor.runDueTasks());
    assertEquals(1, executor.numPendingTasks(CONTEXT_CLOSER_TASK_FILTER));
  @Test
      verify(stream, times(2)).flush();
        .addMethod(METHOD,
                    assertSame(initial, Context.current());
import java.io.IOException;

    SimpleServerTransport transport = new SimpleServerTransport();
    assertTrue(server.isShutdown());
                  public void onMessage(String message) {
      @Override
    DelayedShutdownServerTransport serverTransport = new DelayedShutdownServerTransport();
    assertEquals(0, executor.numPendingTasks());
          terminationCallbackCalled.incrementAndGet();

    server.shutdown();
    final AtomicBoolean onMessageCalled = new AtomicBoolean(false);
        @Override
    public ListenableFuture<SocketStats> getStats() {
                interceptor,

    class MaybeDeadlockingServerTransport extends SimpleServerTransport {
        }
          readyCallbackCalled.incrementAndGet();
    verify(stream, times(0)).close(isA(Status.class), ArgumentMatchers.<Metadata>isNotNull());
    doThrow(expectedT).when(mockListener).halfClosed();
import io.grpc.internal.ServerImplBuilder.ClientTransportServersBuilder;
 * You may obtain a copy of the License at
  public void testStreamClose_clientCancelTriggersImmediateCancellation() throws Exception {
      fail("Expected exception");
    }
    // This call will be handled by the fallbackRegistry because it's not registered in the internal
      public void run() {
        Collections.singletonList(new InetSocketAddress(800));
    assertNotNull(callContext);
    ServerTransportListener transportListener
            Context.ROOT.withCancellation(),
    }
  public void transportServerFailsStartup() {
      }


                  ServerCall<String, Integer> call,
      boolean shutdown;
    }
      public void shutdown() {
    ServerStreamListener mockListener = mock(ServerStreamListener.class);
      };
      return transport.listener = listener.transportCreated(transport);
import static org.junit.Assert.assertSame;
      executor.runDueTasks();
      }
import com.google.common.util.concurrent.ListenableFuture;
        }
    }
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
    testStreamClose_setup(callReference, context, contextCancelled, 1L);
  public void startStopImmediate() throws IOException {
      executor.runDueTasks();
      public List<InetSocketAddress> getListenSocketAddresses() {
    createServer();
        } catch (Exception ex) {
    builder.addTransportFilter(new ServerTransportFilter() {

    verify(stream).streamId();

    listener.onReady();
    assertFalse(server.isTerminated());
        r.run();

  }
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
                @Override
 *
        ServerServiceDefinition.builder(new ServiceDescriptor("Waiter", METHOD))
      boolean shutdown;
    assertThat(call).isEqualTo(callCapture.getValue());
                  }
    StatsTraceContext statsTraceCtx =
    createAndStartServer();
    verifyNoMoreInteractions(stream);
    ServerStreamListener mockListener = mock(ServerStreamListener.class);
        new ServerCallInfoImpl<>(
    verifyNoMoreInteractions(stream);
  @Test
    try {
import org.mockito.InOrder;
      return null;
              @Override
    InternalLogId id = InternalLogId.allocate(getClass(), /*details=*/ null);
  }
    transportListener.transportReady(Attributes.EMPTY);

        synchronized (lock) {

    verify(stream, atLeast(1)).statsTraceContext();
    transportServer = new SimpleServer();



    public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
import static org.mockito.Mockito.inOrder;
import static org.mockito.ArgumentMatchers.eq;
  }

                    checkContext();
    assertTrue(serverTransport.shutdown);
  }
          terminationCallbackCalled.incrementAndGet();
            method,
    } catch (RuntimeException t) {
import io.grpc.Context;
    }
    new Thread() {
  @Test
    assertThat(status.getCause() instanceof IllegalStateException);
            executor.getScheduledExecutorService(),
    serverTransport.listener.transportTerminated();
      }
              public ServerCall.Listener<String> startCall(

    builder.ticker = timer.getDeadlineTicker();

    verifyExecutorsAcquired();
                    checkContext();

    } catch (RuntimeException t) {
        throw new AssertionError("Should not be called, because wasn't started");
    }

    AtomicReference<ServerCall<String, Integer>> callReference = new AtomicReference<>();
    };
                assertNotNull(headers);
    assertEquals(1, executor.runDueTasks());

    }
    verify(stream, atLeast(1)).statsTraceContext();
          filter2TerminationCallbackArgument.set(attrs);
    ServerSocketsList after = builder.channelz
      });
    call.sendMessage(firstResponse);
          @Override
            Context.ROOT.withCancellation(),

    final Metadata.Key<String> metadataKey
    assertEquals(1, executor.runDueTasks());

  public void executorSupplierSameExecutorBasic() throws Exception {
    responseHeaders.put(metadataKey, "response value");
              .build();
    when(stream.getAuthority()).thenReturn(AUTHORITY);
      @Override
  }
    final AtomicReference<ServerCall<String, Integer>> callReference
        public void transportTerminated(Attributes attrs) {
    final IOException ex = new IOException();
    createAndStartServer();
    doThrow(expectedT).when(mockListener).onReady();
    transportServer = new SimpleServer() {

    public InternalInstrumented<SocketStats> getListenSocketStats() {
    final Attributes.Key<String> key2 = Attributes.Key.create("test-key2");
    verify(fallbackRegistry).lookupMethod("Waiter/serve", AUTHORITY);
    mutableFallbackRegistry.addService(ServerServiceDefinition.builder(
    createAndStartServer();
      return Collections.singletonList(new InetSocketAddress(12345));
  @Test
    transportServer = new FailingStartupServer();
        .addMethod(
        .addMethod(

    // Don't call transportReady() in time
    // Cancel the root context. Server will fork it so the per-call context should not
    ServerStreamListener mockListener = mock(ServerStreamListener.class);
      executor.runDueTasks();
                  @Override
    ServerSocketsList before = builder.channelz
    ServerStreamListener streamListener = streamListenerCaptor.getValue();
  public void channelz_membership() throws Exception {
    streamListener
import com.google.common.util.concurrent.MoreExecutors;
                  }

    requestHeaders.put(metadataKey, "value");
  private static final class TestError extends Error {}
    mutableFallbackRegistry.addService(ServerServiceDefinition.builder(
    assertEquals(1, executor.runDueTasks());
        }
  }

  private static final String AUTHORITY = "some_authority";
import io.grpc.InternalChannelz.SocketStats;
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
    switchingExecutor.drain();
        }, MoreExecutors.directExecutor());
  }
    streamListener.halfClosed();

    createServer();
                  public void onHalfClose() {
  @Test
  }
    createAndStartServer();
    assertFalse(callReference.get().isCancelled());
      @Override
  public void exceptionInStartCallPropagatesToStream() throws Exception {
            throw new AssertionError(ex);
    }
    server.awaitTermination();
    final AtomicReference<Attributes> filter2TerminationCallbackArgument =
/*
        } catch (Exception ex) {
import static org.mockito.Mockito.verifyNoMoreInteractions;
/** Unit tests for {@link ServerImpl}. */
import io.grpc.Deadline;
import org.junit.runner.RunWith;
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        = transportServer.registerNewServerTransport(new MaybeDeadlockingServerTransport());
    assertTrue(callReference.get().isCancelled());
    ServerTransportListener transportListener
      listener.transportTerminated();
  private ServerStreamTracer.Factory streamTracerFactory;
    timer.forwardTime(2, TimeUnit.SECONDS);
    ServerListener listener;
    verify(stream).writeMessage(inputCaptor.capture());

    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
          } finally {
  private ServerCallHandler<String, Integer> callHandler;
  @Test
      }));
    ServerStreamListener streamListener = streamListenerCaptor.getValue();
  }
    class FailingStartupServer extends SimpleServer {
    assertEquals("value2", key2.get(ctx3));
    serverTransport.listener.transportTerminated();
        }
  }
    mutableFallbackRegistry.addService(ServerServiceDefinition.builder(
      }
    listener.setListener(mockListener);
        StatsTraceContext.newServerContext(
      @Override
    assertThat(server.getPort()).isEqualTo(addr.getPort());
    verify(stream).close(statusCaptor.capture(), metadataCaptor.capture());
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);
    assertEquals(expectedTransportAttrs, transportAttrs);
        return addrs;
    assertTrue(context.get().isCancelled());
            return next.startCall(call, headers);
      fail("Expected exception");
        streamTracer.getServerCallInfo());
            executor.getScheduledExecutorService(),
  }

import static org.mockito.ArgumentMatchers.any;
      };
    basicExchangeHelper(METHOD, "Lots of pizza, please", 314, null);

          .setRequestMarshaller(STRING_MARSHALLER)
    final Object lock = new Object();
    assertNull("shutdownNow status", serverTransport.shutdownNowStatus);

    StatsTraceContext statsTraceCtx =
    assertEquals("context added by tracer", SERVER_TRACER_ADDED_KEY.get(callContext));
          try {
            .addMethod(METHOD, callHandler).build());
  @Test
    createAndStartServer();
                new ServerCallHandler<String, Integer>() {
    verifyNoMoreInteractions(callHandler);

      assertSame(expectedT, t);
    public ScheduledExecutorService getScheduledExecutorService() {
          Metadata headers,
    final ServerTransportListener transportListener
import java.util.concurrent.CyclicBarrier;
      public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
        = new JumpToApplicationThreadServerStreamListener(

  @Test
    streamListener.onReady();
      @Override
          ServerMethodDefinition<ReqT, RespT> oMethodDef) {
        synchronized (lock) {
    server.shutdown();
    Metadata requestHeaders = new Metadata();
  public void halfClosed_errorCancelsCall() {
    assertEquals(1, executor.runDueTasks());
        new ServiceDescriptor("Waiter", METHOD))
                          ServerCall<String, Integer> call,
              List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
        // If deadlock is possible with this setup, this synchronization completes the loop
  @Before
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();


  }
import java.io.InputStream;

  private final FakeClock timer = new FakeClock();
        new AtomicReference<>();
    assertFalse(callReference.get().isCancelled());
      @Override
    AtomicReference<ServerCall<String, Integer>> callReference = new AtomicReference<>();
    createAndStartServer();
    verify(callListener).onMessage(request);
                    checkContext();
import io.grpc.StringMarshaller;
                    return callListener;
      }
      ensureServerStateNotLeaked();


    transportListener.transportReady(Attributes.EMPTY);
            capturedContexts.add(ctx);

            executor.getScheduledExecutorService(),
    verify(callListener).onComplete();
                oMethodDef.getServerCallHandler()));
  private ServerStreamListener testStreamClose_setup(
import static io.grpc.internal.GrpcUtil.MESSAGE_ENCODING_KEY;
    assertEquals(1, executor.runDueTasks());
  private final TestServerStreamTracer streamTracer = new TestServerStreamTracer() {
          .build();
  @Mock
    assertTrue(server.isTerminated());
  @Mock
    assertTrue(contextCancelled.get());
    IllegalStateException e = assertThrows(IllegalStateException.class, () -> server.getPort());
    }
  private final FakeClock executor = new FakeClock();
    createAndStartServer();
      return id;
    verify(stream).setListener(isA(ServerStreamListener.class));


import io.grpc.ServerInterceptor;
    TestError expectedT = new TestError();
        // the serverShutdown needs a lock that Server is holding while calling this method.
      }
        public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(

      @Override
    assertTrue(server.isShutdown());
    Context ctx2 = capturedContexts.poll();
            streamTracerFactories, "Waiter/nonexist", requestHeaders);
  @Test
            new ServerCallHandler<String, Integer>() {

    final Attributes.Key<String> key3 = Attributes.Key.create("test-key3");
    verify(stream, atLeast(1)).statsTraceContext();
    AtomicReference<ServerCall<String, Integer>> callReference = new AtomicReference<>();
    assertEquals(expectedTransportAttrs, filter1TerminationCallbackArgument.get());
    assertFalse(context.get().isCancelled());
    transportServer = new SimpleServer();
    assertTrue(builder.channelz.containsServer(server.getLogId()));
import org.mockito.Mock;
    assertNull(key2.get(ctx1));
    ServerStreamListener streamListener = streamListenerCaptor.getValue();

  @Test
      @Override
import static org.junit.Assert.assertFalse;
                  }
    assertFalse(server.isTerminated());
    // For close status being non OK:
    }
    verify(fallbackRegistry, never()).lookupMethod(any(String.class), any(String.class));
      @Override
    @Override
            new ServiceDescriptor("Waiter", METHOD))
  private static final Context.Key<String> SERVER_ONLY = Context.key("serverOnly");
    server.shutdownNow();
    assertEquals(1, executor.runDueTasks());
    final ServerInterceptor interceptor = new ServerInterceptor() {
    assertTrue(context.get().isCancelled());
  }

  private List<ServerStreamTracer.Factory> streamTracerFactories;
  public void testNoDeadlockOnTransportShutdown() throws Exception {
    public SocketAddress getListenSocketAddress() {
    assertEquals(1, executor.runDueTasks());
    assertNotNull(streamListener);
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
    };
  public void onReady_runtimeExceptionCancelsCall() {

                callReference.set(call);
              }

    createAndStartServer();
  public void transportHandshakeTimeout_expired() throws Exception {
    listener.messagesAvailable(mock(StreamListener.MessageProducer.class));
  public void executorSupplierSwitchExecutor() throws Exception {
            call.getAttributes(),
  @Test
      public void shutdown() {
    Metadata trailers = new Metadata();
  public void messageRead_runtimeExceptionCancelsCall() throws Exception {
    basicExchangeSuccessful();
    verify(stream, times(2)).close(statusCaptor.capture(), any(Metadata.class));
  public void methodNotFound() throws Exception {
        StatsTraceContext.newServerContext(
    verify(stream).flush();
    // to wait for the main executor to run any tasks.
          return attrs.toBuilder()
    Status status = Status.OK.withDescription("A okay");
    verifyExecutorsReturned();
    assertTrue(after.end);
  }
    class DelayedShutdownServerTransport extends SimpleServerTransport {
      public void shutdownNow(Status reason) {
        @Override
    try {
        public Attributes transportReady(Attributes attrs) {
      @Override
    public void drain() {
      public void shutdownNow(Status reason) {
import io.grpc.ServerStreamTracer;
                public ServerCall.Listener<String> startCall(
    builder.executorSupplier = new ServerCallExecutorSupplier() {

      public void shutdown() {}
  }
    DelayedShutdownServerTransport serverTransport = new DelayedShutdownServerTransport();
          }
    }

    timer.forwardTime(59, TimeUnit.SECONDS);
      return null;
          .setType(MethodDescriptor.MethodType.UNKNOWN)



    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
          try {
                  }

    assertEquals(2, terminationCallbackCalled.get());
    Context ctx3 = capturedContexts.poll();

        try {
    @Override
      @Override
                  @Override
    transportServer.registerNewServerTransport(serverTransport);
    assertTrue(server.isShutdown());
                  Metadata headers) {
    };

      Context.ROOT.withValue(SERVER_ONLY, "yes").withCancellation();
    ServerCall<String, Integer> call = callReference.get();
        StatsTraceContext.newServerContext(streamTracerFactories, "Waitier/serve", requestHeaders);
    createAndStartServer();
        }
            = new AtomicReference<>();
import java.util.List;
  @Test
    verify(streamTracerFactory).newServerStreamTracer(eq("Waiter/serve"), same(requestHeaders));
            return next.startCall(call, headers);
        .getServerSockets(id(server), id(transport), /*maxPageSize=*/ 1);
    verify(stream).setListener(streamListenerCaptor.capture());
    server.shutdown();
            executor.getScheduledExecutorService(),
      assertSame(expectedT, t);
    int port = 800;
  public void getPortAfterTerminationFails() throws Exception {
    assertEquals(1, executor.runDueTasks());
            stream,
        @Override
    assertThat(context.get().cancellationCause()).isNotNull();
  }
            PerfMark.createTag());

    verify(stream).setListener(isA(ServerStreamListener.class));
      final AtomicReference<Context> context,
          return callListener;
    // registry.
        shutdown = true;
    transportServer = new MaybeDeadlockingServer();
    AtomicBoolean contextCancelled = new AtomicBoolean(false);
          .setResponseMarshaller(INTEGER_MARSHALLER)
  private void verifyExecutorsAcquired() {
      }
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);
            PerfMark.createTag());
      }
      @Override
    final AtomicBoolean onHalfCloseCalled = new AtomicBoolean(false);
      fail("Expected exception");
      };
      @Override
    verify(streamTracerFactory).newServerStreamTracer(eq("Waiter/serve"), same(requestHeaders));
        .getServerSockets(id(server), id(transport), /*maxPageSize=*/ 1);
    assertThat(context.get().cancellationCause()).isNull();
  public void shutdownNowAfterSlowShutdown() throws IOException {
  }
        @Override
    };
import com.google.common.util.concurrent.SettableFuture;
    assertTrue(server.isShutdown());
    transportServer.registerNewServerTransport(serverTransport);
            new ServerCallHandler<String, Integer>() {

    transportListener.streamCreated(stream, "Service1/Method2", requestHeaders);
    verify(fallbackRegistry, never()).lookupMethod(any(String.class), any(String.class));
    ServerTransportListener transportListener
    verifyExecutorsAcquired();
      public Channel wrapChannel(Channel channel) {

        shutdown = true;
    builder.handshakeTimeout(60, TimeUnit.SECONDS);
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
    final Context.Key<String> key1 = Context.key("key1");
    builder.channelz = channelz;


    listener.halfClosed();
  private HandlerRegistry fallbackRegistry = mock(
    JumpToApplicationThreadServerStreamListener listener
  @Test
import org.junit.runners.JUnit4;
    @Override
import io.grpc.Compressor;
                assertEquals("yes", SERVER_ONLY.get(initial));
        // Don't call super which calls listener.serverShutdown(). We'll call it manually.
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);


                  public ServerCall.Listener<String> startCall(
    final LinkedList<Context> capturedContexts = new LinkedList<>();
    verify(stream, atLeast(1)).statsTraceContext();
    public void shutdownNow(Status status) {
    assertEquals(firstResponse, INTEGER_MARSHALLER.parse(inputCaptor.getValue()).intValue());
    public ServerTransportListener registerNewServerTransport(SimpleServerTransport transport) {

            Metadata headers,
        StatsTraceContext.newServerContext(streamTracerFactories, "Waitier/serve", requestHeaders);
      ensureServerStateNotLeaked();

        time += 1000;
import io.grpc.ServerCall;
        }
          transportServer.listener.serverShutdown();

    assertTrue(context.get().isCancelled());

          barrier.await();
    Metadata requestHeaders = new Metadata();
    assertEquals(2, readyCallbackCalled.get());
    assertNotNull(call);
            }).build());
      @Override
            barrier.await();
    verify(executorPool).getObject();
    StatsTraceContext statsTraceCtx =
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);

  }
    JumpToApplicationThreadServerStreamListener listener
    verify(mockSupplier).getExecutor(callCapture.capture(), eq(requestHeaders));
                assertEquals("Waiter/serve", call.getMethodDescriptor().getFullMethodName());
      public void close() throws IOException {
      }
      boolean shutdown;
    assertTrue(metadataCaptor.getValue().keys().isEmpty());
    Attributes transportAttrs = transportListener.transportReady(Attributes.newBuilder()
                    checkContext();
  public void channelz_transport_membershp() throws Exception {
      final AtomicReference<ServerCall<String, Integer>> callReference,
    transportListener.transportReady(Attributes.EMPTY);
  private ServerImplBuilder builder;

    } catch (IOException e) {
          return mutableFallbackRegistry.lookupMethod(methodName, authority);
    listener.setListener(mockListener);
    verifyExecutorsNotReturned();

    server.shutdownNow().awaitTermination();
            barrier.await();
      @Override public void shutdownNow(Status status) {
    // Closing the InputStream is done by the delegated listener (generally ServerCallImpl)
            StatsTraceContext.newServerContext(
  }
    verifyNoMoreInteractions(executorPool);
import io.grpc.ServerCallHandler;
  @Test
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
          public InternalServer buildClientTransportServers(
    Metadata requestHeaders = new Metadata();

          try {
    createAndStartServer();
  public void getListenSockets() throws Exception {
  private static final MethodDescriptor<String, Integer> METHOD =
      @Override
    server.shutdownNow();
    streamListener.messagesAvailable(new SingleMessageProducer(STRING_MARSHALLER.stream(request)));
    };
          return runnable instanceof ServerImpl.ContextCloser;
        }
      fail("expected exception");
            ctx.detach(origCtx);
  public void handlerRegistryPriorities() throws Exception {
    }
              .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, remoteAddr)
                          Metadata headers) {
    transportServer = new SimpleServer() {
import io.grpc.ServerMethodDefinition;
                assertFalse(initial.isCancelled());
  }
            stream,
        = new JumpToApplicationThreadServerStreamListener(
      fail("Expected exception");
    doThrow(expectedT).when(mockListener).onReady();
import static com.google.common.truth.Truth.assertThat;
    requestHeaders.put(MESSAGE_ENCODING_KEY, decompressorName);
    fallbackRegistry = mock(HandlerRegistry.class);
    Metadata requestHeaders = new Metadata();
                  ServerCall<String, Integer> call,
    final AtomicReference<ServerCall<String, Integer>> callReference
        new ServiceDescriptor("Waiter", method))
  }
    assertTrue(server.isTerminated());
      public void shutdown() {}
      public <ReqT, RespT> Executor getExecutor(ServerCall<ReqT, RespT> call, Metadata metadata) {
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
    createServer();
          filter1TerminationCallbackArgument.set(attrs);

      final AtomicBoolean contextCancelled,
    }
    listener.setListener(mockListener);
              .build(), attrs);
  @Test
    basicExchangeHelper(METHOD, "Lots of pizza, please", 314, 50);
    assertTrue(callReference.get().isCancelled());
    transportListener.transportReady(Attributes.EMPTY);
    assertEquals(1, server.getStats().get().callsSucceeded);
 *
    assertEquals(Code.UNKNOWN, status.getCode());
import java.util.concurrent.ScheduledExecutorService;
    StatsTraceContext statsTraceCtx =
    streamListener.halfClosed(); // All full; no dessert.
    assertEquals("Method not found: Waiter/nonexist", status.getDescription());
              .set(key1, "ouch")
            new ServerCallHandler<String, Integer>() {



    // but for the call it should be false as it gets set cancelled only if the call
          .setFullMethodName("Waiter/serve")
        = Metadata.Key.of("inception", Metadata.ASCII_STRING_MARSHALLER);
  public void getPortBeforeStartedFails() {
    final Context.Key<String> key3 = Context.key("key3");

            executor.getScheduledExecutorService(),
  private ObjectPool<Executor> executorPool;


    streamListener.closed(Status.CANCELLED);
  private ArgumentCaptor<Status> statusCaptor;
import static org.mockito.Mockito.atLeast;
        public List<ServerServiceDefinition> getServices() {
      fail("Expected exception");

        new ServiceDescriptor("Waiter", METHOD))
    @Override

    builder.executorSupplier = new ServerCallExecutorSupplier() {
            executor.getScheduledExecutorService(),
    createAndStartServer();
    assertEquals(1, executor.runDueTasks());
  public void testContextExpiredBeforeStreamCreate_StreamCancelNotCalledBeforeSetListener()
    listener.messagesAvailable(mock(StreamListener.MessageProducer.class));
        Context.current().addListener(new Context.CancellationListener() {
                    onMessageCalled.set(true);
          }

      @Override
    verify(fallbackRegistry).lookupMethod("Service1/Method2", AUTHORITY);
      @Override

              .build();
                assertNotSame(SERVER_CONTEXT, initial);
    transportListener.streamCreated(stream, "Waiter/serve", requestHeaders);
    doThrow(expectedT).when(mockListener)
    assertNull(key3.get(ctx1));
    ServerTransportListener transportListener
                return new ServerCall.Listener<String>() {
      public void shutdown() {}
    builder.executorPool = executorPool;
        @Override
    verify(stream).streamId();
          // To deadlock, a lock would be needed for this call to proceed.
  @Captor
            stream,
import org.junit.BeforeClass;
      public void start(ServerListener listener) throws IOException {

    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
    Metadata requestHeaders = new Metadata();
    final AtomicBoolean onCancelCalled = new AtomicBoolean(false);
import org.mockito.junit.MockitoRule;
    } catch (TestError t) {
    final InetSocketAddress addr = new InetSocketAddress(65535);
  }
    new Thread() {
    assertNotNull(streamListener);
  }
      }
  private static class SingleExecutor implements Executor {
        synchronized (lock) {

      @Override
    Metadata requestHeaders = new Metadata();
import io.grpc.Channel;

                  Metadata headers) {
    createAndStartServer();
    public void start(ServerListener listener) throws IOException {
 * Copyright 2014 The gRPC Authors
    }
    AtomicReference<Context> context = new AtomicReference<>();
            executor.getScheduledExecutorService(),
  @Test
@RunWith(JUnit4.class)

    builder.ticker = new Deadline.Ticker() {

      }
            .when(stream).close(any(Status.class), any(Metadata.class));
 * See the License for the specific language governing permissions and

    assertTrue(server.isTerminated());
    @Override
  public void testStreamClose_clientOkTriggersDelayedCancellation() throws Exception {

  public void startStopImmediateWithChildTransport() throws IOException {

          return mutableFallbackRegistry.getServices();
    assertEquals("Can't find decompressor for " + decompressorName, status.getDescription());
    transportServer.registerNewServerTransport(serverTransport);
    assertNull(server);
  @Test
    assertEquals(port, server.getPort());
      }
    builder.executorSupplier = mockSupplier;
    verifyExecutorsAcquired();
    doThrow(expectedT).when(mockListener)
    AtomicReference<Context> context = new AtomicReference<>();

    ServerStreamListener mockListener = mock(ServerStreamListener.class);
            call.getAuthority()),
  public void decompressorNotFound() throws Exception {

      fail("Expected exception");
              }



    verify(streamTracerFactory).newServerStreamTracer(eq("Waiter/nonexist"), same(requestHeaders));
      }
      public long nanoTime() {
            .addMethod(METHOD, callHandler).build());

      assertSame(expectedT, t);
                return callListener;
    assertTrue(before.end);
        fail("Already have runnable scheduled");
      }

            executor.getScheduledExecutorService(),
            streamTracerFactories, "Waiter/nonexist", requestHeaders);
    verify(stream).setListener(streamListenerCaptor.capture());
    assertTrue(onCancelCalled.get());
    assertEquals(
    AtomicBoolean contextCancelled = new AtomicBoolean(false);
            throw new UnsupportedOperationException();
    call.close(status, trailers);
              .set(key1, "yalayala")
        // If deadlock is possible with this setup, this synchronization completes the loop because
    verify(stream).setListener(streamListenerCaptor.capture());
      }
    when(stream.statsTraceContext()).thenReturn(statsTraceCtx);
  }

      }


    assertTrue(onReadyCalled.get());
    StatsTraceContext statsTraceCtx =
        public ServerCall.Listener<String> startCall(
    // This call will be handled by callHandler from the internal registry

    serverTransport.listener.transportTerminated();
  @Test
    }
    final List<InetSocketAddress> addrs = Collections.singletonList(addr);
    builder.binlog = new BinaryLog() {
  }
    AtomicBoolean contextCancelled = new AtomicBoolean(false);
  public void executorSupplierNullBasic() throws Exception {
        // because the transportTerminated needs a lock that Server is holding while calling this
    }
      @Override
            oMethodDef.getMethodDescriptor(),
 *
  }
    listener.onReady();
    }
                // Check that the current context is a descendant of SERVER_CONTEXT
    serverTransport.listener.transportTerminated();
    }
    listener.setListener(mockListener);
    basicExchangeHelper(METHOD, "Lots of pizza, please", 314, 50);
              public ServerCall.Listener<String> startCall(
        = transportServer.registerNewServerTransport(new SimpleServerTransport());
    Metadata requestHeaders = new Metadata();
        .addMethod(METHOD,
    // prevents extremely short deadlines causing NPEs.
      public void shutdown() {
          }
  }
        throw ex;
    StatsTraceContext statsTraceCtx =
                  return callListener;
    transportServer.listener.serverShutdown();
    class DelayedShutdownServerTransport extends SimpleServerTransport {
