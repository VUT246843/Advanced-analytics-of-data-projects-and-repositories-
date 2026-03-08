    Context context = Context.current()
                },
    call.start(callListener, new Metadata());


        clientStreamProvider,
    call.start(callListener, new Metadata());
import org.mockito.ArgumentCaptor;


        assertThat(status.getCode()).isEqualTo(Status.Code.CANCELLED);
import io.grpc.Context;

      .setFullMethodName("service/method")
    assertEquals(Status.Code.DEADLINE_EXCEEDED, statusCaptor.getValue().getCode());
    doAnswer(new Answer<Void>() {
          public String getMessageEncoding() {
    streamListener.closed(Status.OK, PROCESSED, new Metadata());
        .withOption(NAME_RESOLUTION_DELAYED, 1200000000L);
        clientStreamProvider,
          public String getMessageEncoding() {
    verify(stream).cancel(same(callListenerStatus));
  public void streamCancelAbortsDeadlineTimer() {


      .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
        new SerializingExecutor(Executors.newSingleThreadExecutor()),
  public void cancelInOnMessageShouldInvokeStreamCancel() throws Exception {
     * stream.  However, since the server closed it "first" the second exception is lost leading to
        channelCallTracer, configSelector);
        callOptions,
                  public String getMessageEncoding() {

    cancellableContext.detach(previous);
  public void prepareHeaders_removeReservedHeaders() {
      }
        method,
            .with(
    Context origContext = context.attach();
    // The deadline needs to be a number large enough to get encompass the call to start, otherwise
                  public InputStream decompress(InputStream is) throws IOException {
        deadlineCancellationExecutor,
    // Following operations should be no-op.

  }
    ClientCallImpl.prepareHeaders(m, customRegistry, Codec.Identity.NONE, true);

                  public InputStream decompress(InputStream is) throws IOException {
    final PointOfNoReturnExecutor executor = new PointOfNoReturnExecutor();
        clientStreamProvider,
import io.grpc.Metadata;
import io.grpc.InternalConfigSelector;
     * stream.  However, since the server closed it "first" the second exception is lost leading to
    DelayedExecutor executor = new DelayedExecutor();
    assertEquals(ImmutableSet.of("b", "a"), ImmutableSet.copyOf(acceptedMessageEncodings));
        MoreExecutors.directExecutor(),
    assertEquals(Status.Code.CANCELLED, streamStatus.getCode());
    Metadata actual = metadataCaptor.getValue();
        method,
    streamListener.headersRead(new Metadata());
          public InputStream decompress(InputStream is) throws IOException {
    assertEquals(Status.CANCELLED.getCode(), status.getCode());
  public void prepareHeaders_userAgentIgnored() {
        method,
        }
        same(method), same(callOptions), same(metadata), any(Context.class));
          InsightBuilder insight = (InsightBuilder) in.getArguments()[0];
        MoreExecutors.directExecutor(),
                  public String getMessageEncoding() {
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doAnswer;
import com.google.common.collect.ImmutableSet;
            .setDecompressorRegistry(decompressorRegistry);
            .with(
    streamListener

        onReadyCalled.set(true);
  @Test
        executor,
        deadlineCancellationExecutor,
    call.start(callListener, new Metadata());
    listener.closed(Status.OK, PROCESSED, new Metadata());
        deadlineCancellationExecutor,
        channelCallTracer, configSelector)
  public void contextAlreadyCancelledNotifiesImmediately() throws Exception {
    call.start(callListener, new Metadata());
        MoreExecutors.directExecutor(),
  @Before
        new ClientCall.Listener<Void>() {
    verify(stream).setDeadline(eq(deadline));

        executor,
          observedIncorrectContext.set(true);
        ImmutableSet.of("gzip"), ImmutableSet.copyOf(acceptedContentEncodings));
    verify(stream).start(listenerArgumentCaptor.capture());
    call.start(callListener, new Metadata());

import io.grpc.ClientCall;
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(1) + 1);
    ClientCallImpl.prepareHeaders(m, customRegistry, Codec.Identity.NONE, false);
  }
  }

    assertTrue(latch.await(5, TimeUnit.SECONDS));
    final ClientStreamListener streamListener = listenerArgumentCaptor.getValue();

        new SerializingExecutor(Executors.newSingleThreadExecutor()),
    m.put(GrpcUtil.USER_AGENT_KEY, "batmobile");

            return "c";

      }

  }
  }
import org.junit.runners.JUnit4;
  }
    CallOptions callOpts = baseCallOptions.withDeadline(deadline)
        clientStreamProvider,
    verify(stream, times(1)).cancel(statusCaptor.capture());

        clientStreamProvider,
 */
        Attributes.Key.<String>create("fake key"), "fake value").build();
    CallOptions callOptions = baseCallOptions.withDeadline(Deadline.after(2000, SECONDS));
    final CallOptions callOptions = baseCallOptions.withAuthority("dummy_value");
        ACCEPT_ENCODING_SPLITTER.split(
        channelCallTracer, configSelector);
    assertEquals(

        checkContext();
        .with(new Decompressor() {

          }
    verify(clientStreamProvider).newStream(
    // the scheduled cancellation won't be created, and the call will fail early.

    verify(stream).setDeadline(eq(deadline));
    // Order may be different, since decoder priorities have not yet been implemented.
        if (!"testValue".equals(testKey.get())) {
/*
    verify(stream, times(1)).cancel(statusCaptor.capture());
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
        deadlineCancellationExecutor,
        baseCallOptions.withDeadline(Deadline.after(1, TimeUnit.SECONDS)),
      }
    verifyNoInteractions(clientStreamProvider);
        clientStreamProvider,
    listener.headersRead(new Metadata());
import static org.mockito.Mockito.verifyNoMoreInteractions;
    verify(stream).start(listenerArgumentCaptor.capture());
import org.mockito.ArgumentMatchers;
                new Decompressor() {
        baseCallOptions,
        clientStreamProvider,
import static org.junit.Assert.assertTrue;
        deadlineCancellationExecutor,
    callListener = new NoopClientCall.NoopClientCallListener<Void>() {
    assertNull(m.get(GrpcUtil.MESSAGE_ENCODING_KEY));
      boolean rejectNewRunnables;

    fakeClock.forwardNanos(TimeUnit.MILLISECONDS.toNanos(1000));
    assertThat(callListenerStatus.getCause()).isSameInstanceAs(failure);
    final ClientStreamListener streamListener = listenerArgumentCaptor.getValue();
    verify(stream).cancel(same(callListenerStatus));
        method,

        deadlineCancellationExecutor,
        };

        DecompressorRegistry.emptyInstance()


  }
    context.detach(origContext);
    assertThat(deadlineExceedDescription)
  }
import static java.util.concurrent.TimeUnit.SECONDS;
  public void prepareHeaders_ignoreContentLength() {
    verifyNoInteractions(clientStreamProvider);
  @Test
    streamListener.closed(Status.OK, PROCESSED, new Metadata());
    streamListener.headersRead(new Metadata());
    m.put(GrpcUtil.CONTENT_ENCODING_KEY, "gzip");
    assertNull(m.get(GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY));
        // onClose() to be queued last.
    DelayedExecutor executor = new DelayedExecutor();
  @Test
        MoreExecutors.directExecutor(),
        .withDeadlineAfter(1, TimeUnit.SECONDS, deadlineCancellationExecutor);
        baseCallOptions,


  @Test
        method,
import java.util.concurrent.atomic.AtomicBoolean;
          }
import java.util.concurrent.LinkedBlockingQueue;
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    // Run the deadline timer, which should have been cancelled by the previous call to cancel()
    assertNotEquals(attrs, call.getAttributes());
        method,
        deadlineCancellationExecutor,
    Context.CancellableContext cancellableContext = Context.current().withCancellation();
        .thenReturn(stream);

            new String(m.get(GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY), GrpcUtil.US_ASCII));
        clientStreamProvider,
        assertThat(rejectNewRunnables).isFalse();
    assertSame(cause, status.getCause());
          public InputStream decompress(InputStream is) throws IOException {
  @Captor private ArgumentCaptor<Status> statusCaptor;
    call.start(callListener, new Metadata());
    call.start(callListener, new Metadata());
        callOpts,
        }, true)
    final ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
import static org.mockito.Mockito.verify;
    assertThat(statusCaptor.getValue().getDescription())
    final AtomicBoolean onHeadersCalled = new AtomicBoolean();
        // Don't provide an authority
        "Name resolution delay 0.000000000 seconds.");


        .messagesAvailable(new SingleMessageProducer(new ByteArrayInputStream(new byte[0])));
  private ArgumentCaptor<Status> statusArgumentCaptor;
import io.grpc.Status;
        baseCallOptions,
import org.junit.runner.RunWith;
          public InputStream decompress(InputStream is) throws IOException {
        clientStreamProvider,
    assertThat(actualDeadline).isLessThan(Deadline.after(2001, SECONDS));
import io.grpc.Deadline;
    streamListener.onReady();
    final Context.Key<String> testKey = Context.key("testing");
  }



 *
  private final CallTracer channelCallTracer = CallTracer.getDefaultFactory().create();
    call.halfClose();
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    verify(clientStreamProvider).newStream(
    final AtomicBoolean onReadyCalled = new AtomicBoolean();
      }
                  @Override
     * In unary calls, the server closes the call right after responding, so the onClose call is
      public void onClose(Status status, Metadata trailers) {
    ClientCallImpl.prepareHeaders(m, decompressorRegistry, Codec.Identity.NONE, false);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    RuntimeException failure = new RuntimeException("bad");
    final ClientStreamListener streamListener = listenerArgumentCaptor.getValue();
    RuntimeException failure = new RuntimeException("bad");
    call.request(1);

import java.util.concurrent.Executor;

    deadlineExeedeed(baseCallOptions.withDeadlineAfter(0, TimeUnit.SECONDS)
        MoreExecutors.directExecutor(),
        baseCallOptions,

  public void exceptionInOnHeadersHasOnCloseQueuedLast() {
        MoreExecutors.directExecutor(),
    call.sendMessage(null);
  @Test
      @Override
  public void tearDown() {
        deadlineCancellationExecutor,


        clientStreamProvider,
    verify(stream).cancel(same(callListenerStatus));
     * In unary calls, the server closes the call right after responding, so the onClose call is
        clientStreamProvider,
        channelCallTracer, configSelector);
  }
import static org.mockito.ArgumentMatchers.same;
    streamListener.closed(Status.OK, PROCESSED, new Metadata());
        baseCallOptions,
                },

                  public InputStream decompress(InputStream is) throws IOException {
      }
  private ClientStream stream;
  @Test
    verify(callListener).onClose(statusArgumentCaptor.capture(),
    listener.onReady();


        baseCallOptions,
import org.junit.Before;
    streamListener.closed(status, PROCESSED, new Metadata());
            any(Metadata.class),
     * the call being counted as successful.
            .setDecompressorRegistry(decompressorRegistry);
    call.start(callListener, new Metadata());
  @Test

        ArgumentMatchers.isA(Metadata.class));
                  }
    ClientCallImpl.prepareHeaders(m, decompressorRegistry, Codec.Identity.NONE, false);
    verify(stream, times(1)).cancel(statusArgumentCaptor.capture());
    Status callListenerStatus = statusArgumentCaptor.getValue();
        deadlineCancellationExecutor,
        executor,
  @Test
    m.put(GrpcUtil.MESSAGE_ENCODING_KEY, "gzip");
        baseCallOptions,
  public void timeoutShouldNotBeSet() {
  @After
  }
 */
        baseCallOptions,
    try {
        .setDecompressorRegistry(decompressorRegistry);
  private final MethodDescriptor<Void, Void> method = MethodDescriptor.<Void, Void>newBuilder()
        baseCallOptions,
    Status callListenerStatus = statusArgumentCaptor.getValue();
  public void exceptionInOnMessageTakesPrecedenceOverServer() {

          }
        channelCallTracer, configSelector);
  @Test

@RunWith(JUnit4.class)
  }
                  @Override
        .withDeadlineAfter(2000, TimeUnit.MILLISECONDS, deadlineCancellationExecutor);
    assertFalse(observedIncorrectContext.get());
      }

            .withOption(NAME_RESOLUTION_DELAYED, 1200000000L),
        method, MoreExecutors.directExecutor(), baseCallOptions, clientStreamProvider,
        deadlineCancellationExecutor,

import static org.mockito.Mockito.verifyNoInteractions;
    ArgumentCaptor<CallOptions> callOptionsCaptor = ArgumentCaptor.forClass(CallOptions.class);
        method,
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
  }
      @Override

        deadlineCancellationExecutor,
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
  public void callerContextPropagatedToListener() throws Exception {
    Metadata m = new Metadata();
        method,
    Context context = Context.current().withValue(testKey, "testValue");
        checkContext();
    verify(callListener).onClose(statusArgumentCaptor.capture(),

        clientStreamProvider,
      }
  public void contextCancellationCancelsStream() throws Exception {
        method,
    verify(callListener, timeout(1000)).onClose(statusCaptor.capture(), any(Metadata.class));



  }
    final AtomicBoolean observedIncorrectContext = new AtomicBoolean();
  @Test
        MoreExecutors.directExecutor(),

            .setDecompressorRegistry(decompressorRegistry);
    Deadline deadline = Deadline.after(1000, TimeUnit.MILLISECONDS);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(

    streamListener
    assertEquals("foo", status.getDescription());
  private final DecompressorRegistry decompressorRegistry =
  private ClientCall.Listener<Void> callListener;
    Iterable<String> acceptedMessageEncodings =

    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
  }
        method,
    call.start(callListener, new Metadata());
import io.grpc.Codec;
import static org.junit.Assert.assertNull;
        .onClose(any(Status.class), any(Metadata.class));
  @Test
        statusFuture.set(status);
        executor,
  public void prepareHeaders_ignoreIdentityEncoding() {

  public void contextDeadlineShouldOverrideLargerCallOptionsDeadline() {
    Context origContext = context.attach();
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    // Order may be different, since decoder priorities have not yet been implemented.
  @Test
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    verify(stream).start(listenerArgumentCaptor.capture());
    // Case: config Deadline expires earlier than CallOptions Deadline
    m.put(GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY, "gzip".getBytes(GrpcUtil.US_ASCII));
          @Override
     * stream.  However, since the server closed it "first" the second exception is lost leading to
        channelCallTracer, configSelector);
        clientStreamProvider,


import io.grpc.MethodDescriptor;
    Status streamStatus = statusArgumentCaptor.getValue();
            + "Name resolution delay 0.000000000 seconds. \\[remote_addr=127\\.0\\.0\\.1:443\\]");
  public void expiredDeadlineCancelsStream_Context() {
  @Test


      public void onHeaders(Metadata headers) {
        .with(new Decompressor() {
  public void getAttributes() {

    CallOptions callOpts = baseCallOptions.withDeadlineAfter(2000, TimeUnit.MILLISECONDS);
    // Case: config Deadline expires later than CallOptions Deadline
  }
      .build();
        new String(m.get(GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY), GrpcUtil.US_ASCII));
    Metadata m = new Metadata();
  @Test
        method,



  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private ClientStreamTracer.Factory streamTracerFactory;
  }


    fakeClock.forwardTime(System.nanoTime(), TimeUnit.NANOSECONDS);


import io.grpc.NoopClientCall;


  @Test
        MoreExecutors.directExecutor(),

        new SerializingExecutor(Executors.newSingleThreadExecutor()),

    verify(clientStreamProvider, never())
                new Decompressor() {
        ArgumentMatchers.isA(Metadata.class));
    when(streamTracerFactory.newClientStreamTracer(any(StreamInfo.class), any(Metadata.class)))
        method,
  @Test
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
        .matches("Context deadline exceeded after [0-9]+\\.[0-9]+s. "
    Metadata m = new Metadata();
  public void deadlineExceededBeforeCallStarted() {
 * you may not use this file except in compliance with the License.
        MoreExecutors.directExecutor(),
    call.start(callListener, new Metadata());

    Context previous = cancellableContext.attach();
        new SerializingExecutor(Executors.newSingleThreadExecutor()),
    Throwable t = new Throwable();
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
  public void expiredDeadlineCancelsStream_CallOptions() {

        latch.countDown();

  /**
        channelCallTracer, configSelector)
    final AtomicBoolean onMessageCalled = new AtomicBoolean();
    Metadata headers = new Metadata();

        clientStreamProvider,
    verify(stream).setDeadline(eq(deadline));
    assertThat(callListenerStatus.getCode()).isEqualTo(Status.Code.CANCELLED);
     * queued to run.  When onReady is called, an exception will occur and attempt to cancel the
    // Attach the context which is recorded when the call is created
      public void onReady() {
        method.toBuilder().setType(MethodType.UNKNOWN).build(),
import org.mockito.stubbing.Answer;


  public void methodInfoDeadlinePropagatedToStream() {

    RuntimeException failure = new RuntimeException("bad");
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
                    return null;
    Deadline deadline = Deadline.after(1000, TimeUnit.MILLISECONDS);

    ClientStreamListener streamListener = listenerArgumentCaptor.getValue();
    streamListener.closed(Status.OK, PROCESSED, new Metadata());
    public void execute(Runnable command) {
  @Test


            Deadline.after(1, TimeUnit.SECONDS, fakeClock.getDeadlineTicker())),
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(1) + 1);
    Iterable<String> acceptedContentEncodings =
    context.detach(previous);
    call.start(callListener, new Metadata());
import java.util.concurrent.BlockingQueue;
            (MethodDescriptor<?, ?>) any(MethodDescriptor.class),
    final Metadata metadata = new Metadata();
    Deadline actualDeadline = callOptionsCaptor.getValue().getDeadline();
    ClientCallImpl.prepareHeaders(m, decompressorRegistry, Codec.Identity.NONE, false);
      @Override public void onHeaders(Metadata metadata) {
        deadlineCancellationExecutor,
  }

    verify(stream).start(listenerArgumentCaptor.capture());
    Context previous = cancellableContext.attach();
        // Runnables may be scheduled. The only thread-safe way of guaranteeing that is for
  @Mock
        callOptions,
    verify(clientStreamProvider).newStream(
    rawMethodConfig = ImmutableMap.of("timeout", "1000s");
            return "a";
import static org.mockito.ArgumentMatchers.eq;



        .setDecompressorRegistry(decompressorRegistry);

import java.io.ByteArrayInputStream;
  @Captor
    String deadlineExceedDescription = statusCaptor.getValue().getDescription();
    assertNull(m.get(GrpcUtil.CONTENT_ENCODING_KEY));
                new Decompressor() {
    final ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
        baseCallOptions,
package io.grpc.internal;
    Context.CancellableContext cancellableContext = Context.current().withCancellation();
  }
    context.detach(origContext);

    Context previous = context.attach();
    // Override the value after creating the call, this should not be seen by callbacks
    assertThat(callListenerStatus.getCode()).isEqualTo(Status.Code.CANCELLED);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    context.detach(origContext);
import static org.mockito.Mockito.doThrow;
      call.sendMessage(null);
        method,

        checkContext();
                    return null;
    ClientCallImpl.prepareHeaders(

     */
      @Override public void execute(Runnable command) {

                    return null;
        command.run();
        deadlineCancellationExecutor,
  }
    verify(stream).cancel(statusCaptor.capture());
    context = Context.current().withValue(testKey, "badValue");
        .newStream(

    final ClientStreamListener streamListener = listenerArgumentCaptor.getValue();
    final ClientStreamListener streamListener = listenerArgumentCaptor.getValue();
  public void onCloseExceptionCaughtAndLogged() {
    assertEquals(Status.Code.CANCELLED, status.getCode());
  @Test

        new String(actual.get(GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY), GrpcUtil.US_ASCII));
    };

import org.mockito.Mock;
        MoreExecutors.directExecutor(),

    call.start(callListener, headers);
    call.start(callListener, new Metadata());
        clientStreamProvider,


        assertThat(status.getCause()).isSameInstanceAs(failure);
    baseCallOptions = CallOptions.DEFAULT.withStreamTracerFactory(streamTracerFactory);
  }
        method,
        method,
            new String(m.get(GrpcUtil.CONTENT_ACCEPT_ENCODING_KEY), GrpcUtil.US_ASCII));
  @Test
        deadlineCancellationExecutor,
    fakeClock.forwardTime(System.nanoTime(), TimeUnit.NANOSECONDS);
        deadlineCancellationExecutor,
            return null;
      }
      @Override public void onClose(Status status, Metadata metadata) {
    verify(streamTracerFactory).newClientStreamTracer(any(StreamInfo.class), any(Metadata.class));
                  @Override
        deadlineCancellationExecutor,
import com.google.common.util.concurrent.SettableFuture;
    streamListener.headersRead(new Metadata());
      while (!commands.isEmpty()) {
    previous = context.attach();
        deadlineCancellationExecutor,
import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;
  @Test
        baseCallOptions,
  @Captor
        // At the point onClose() is called the user may shut down the executor, so no further
  }

                  }
     * the call being counted as successful.
        deadlineCancellationExecutor,
    call.start(callListener, new Metadata());
    void release() {

    verify(stream).setMaxInboundMessageSize(1);


    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(


    } catch (IllegalStateException ise) {
     * In unary calls, the server closes the call right after responding, so the onClose call is
  @Test
        .setDecompressorRegistry(decompressorRegistry);
  }
        ArgumentMatchers.isA(Metadata.class));

        channelCallTracer, configSelector);
import io.grpc.CallOptions;
import static org.mockito.Mockito.timeout;
import io.grpc.internal.SingleMessageProducer;
    String deadlineExceedDescription = statusCaptor.getValue().getDescription();
        method,
  public void prepareHeaders_noAcceptedContentEncodingsWithoutFullStreamDecompressionEnabled() {
  @Test
  }
            call.cancel("foo", cause);
    Metadata m = new Metadata();
  }
  private static final class DelayedExecutor implements Executor {
  public void callOptionsDeadlineShouldBePropagatedToStream() {
        clientStreamProvider,
    call.start(callListener, new Metadata());
        channelCallTracer, configSelector);
  }
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
  @Test
    Deadline deadline = Deadline.after(1000, TimeUnit.MILLISECONDS);
    Status status = statusFuture.get(5, TimeUnit.SECONDS);
    call = new ClientCallImpl<>(
  }
  @Mock

          @Override
    call.start(callListener, new Metadata());
        method,
        method.toBuilder().setType(MethodType.UNKNOWN).build(),
        baseCallOptions,
        .matches("CallOptions deadline exceeded after [0-9]+\\.[0-9]+s. "

        MoreExecutors.directExecutor(),
                true)
    assertThat(deadlineExceedDescription).endsWith(descriptionSuffix);
        m, DecompressorRegistry.emptyInstance(), Codec.Identity.NONE, false);
    call.cancel("canceled", null);
        executor.rejectNewRunnables = true;
    // Caller should receive onClose callback.
          public String getMessageEncoding() {
        deadlineCancellationExecutor,
    call.start(new ClientCall.Listener<Void>() {
    call.start(new ClientCall.Listener<Void>() {
  @Mock
    private final BlockingQueue<Runnable> commands = new LinkedBlockingQueue<>();
import org.mockito.Captor;
        callOptions,

import java.util.Set;
        clientStreamProvider,
    }
    executor.release();
    call.start(callListener, new Metadata());
    executor.release();
    Context origContext = context.attach();
    assertSame(cause, status.getCause());
    Set<String> acceptedEncodings = ImmutableSet.of(
import org.junit.After;
  public void noDeadlineShouldBePropagatedToStream() {
        callOpts,
    /*
    Status status = statusCaptor.getValue();

    assertNull(m.get(GrpcUtil.CONTENT_ACCEPT_ENCODING_KEY));
        deadlineCancellationExecutor,

    verify(stream).setMaxOutboundMessageSize(2);
    Deadline deadline = Deadline.after(1000, TimeUnit.MILLISECONDS);
        deadlineCancellationExecutor,
        clientStreamProvider,
  private ArgumentCaptor<ClientStreamListener> listenerArgumentCaptor;
        same(method), callOptionsCaptor.capture(), any(Metadata.class), any(Context.class));
        @Override
            return "b";
    doThrow(new RuntimeException("Exception thrown by onClose() in ClientCall")).when(callListener)
 *
            .setDecompressorRegistry(decompressorRegistry);
  }
import static org.mockito.Mockito.never;

  @Test
        channelCallTracer, configSelector);
  }
    cancellableContext.cancel(cause);
        channelCallTracer, configSelector)
    Status status = Status.RESOURCE_EXHAUSTED.withDescription("simulated");
    executor.release();
        baseCallOptions.withDeadline(

  private CallOptions baseCallOptions;

    // Stream should never be created.
  @Test

    Context context = Context.current().withDeadline(deadline, deadlineCancellationExecutor);
import static org.junit.Assert.fail;
            return null;



        channelCallTracer, configSelector);
    ClientCall.Listener<Void> callListener =

    call.start(callListener, new Metadata());
    doThrow(failure).when(callListener).onHeaders(any(Metadata.class));
  public void setUp() {
import org.mockito.junit.MockitoRule;
    call.start(callListener, new Metadata());
  }
import java.io.InputStream;

 * Copyright 2015 The gRPC Authors
     * queued to run.  When messageRead is called, an exception will occur and attempt to cancel the
import java.util.concurrent.CountDownLatch;

            any(CallOptions.class),


import static com.google.common.truth.Truth.assertThat;
    assertNull(m.get(GrpcUtil.CONTENT_ACCEPT_ENCODING_KEY));
    /*
        deadlineCancellationExecutor,
        MoreExecutors.directExecutor(),
import static io.grpc.internal.GrpcUtil.ACCEPT_ENCODING_SPLITTER;
            .setDecompressorRegistry(decompressorRegistry);
        }, true)
      DecompressorRegistry.getDefaultInstance().with(new Codec.Gzip(), true);
   */
        throw failure;
        new SerializingExecutor(Executors.newSingleThreadExecutor()),
import java.util.concurrent.TimeUnit;
    Context origContext = context.attach();

  public void halfClosedShouldNotBeReady() {
import io.grpc.ClientStreamTracer.StreamInfo;
  @Test
  private ClientStreamProvider clientStreamProvider;
    assertThat(callListenerStatus.getCause()).isSameInstanceAs(failure);
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.MethodDescriptor.MethodType;
    context.detach(origContext);
    streamListener.headersRead(new Metadata());
        channelCallTracer, configSelector)
            (MethodDescriptor<?, ?>) any(MethodDescriptor.class),
        channelCallTracer, configSelector)

                  }

        }, false); // not advertised
        method,
  public void cancelWithoutStart() {
   * a timeout should not be set in metadata.

    verify(callListener).onClose(same(status), ArgumentMatchers.isA(Metadata.class));
    ClientStreamListener listener = listenerArgumentCaptor.getValue();


    verifyNoMoreInteractions(streamTracerFactory);
        eq(method), same(baseCallOptions), metadataCaptor.capture(), any(Context.class));
          return null;
      }
  }
        }
     */
    call.start(callListener, new Metadata());
    verify(stream).setDeadline(eq(deadline));
        executor,

      @Override
        deadlineCancellationExecutor,
    /*
    Metadata m = new Metadata();
    assertEquals(ImmutableSet.of("b", "a"), ImmutableSet.copyOf(acceptedEncodings));
import java.util.Map;
    executor.release();
import io.grpc.testing.TestMethodDescriptors;
    assertThat(callListenerStatus.getCode()).isEqualTo(Status.Code.CANCELLED);
        baseCallOptions,
    Context context = Context.current()
    MethodInfo methodInfo = new MethodInfo(rawMethodConfig, false, 0, 0);


    call.request(1);
        deadlineCancellationExecutor, channelCallTracer, configSelector);

          @Override
    Iterable<String> acceptedEncodings = ACCEPT_ENCODING_SPLITTER.split(
            .setDecompressorRegistry(decompressorRegistry);
                  @Override

    streamListener.closed(status , PROCESSED, new Metadata());
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
        channelCallTracer, configSelector);
import static org.junit.Assert.assertEquals;
    verify(stream).start(listenerArgumentCaptor.capture());
 * See the License for the specific language governing permissions and

        public Void answer(InvocationOnMock in) {
        callOpts,
    call.start(callListener, new Metadata());
        baseCallOptions,
    final CountDownLatch latch = new CountDownLatch(1);
import io.grpc.ClientStreamTracer;
 * Test for {@link ClientCallImpl}.
  }
  public void statusPropagatedFromStreamToCallListener() {
  }
    // Attach the context which is recorded when the call is created
import java.util.concurrent.Executors;
   * Without a context or call options deadline,
import org.junit.Test;
  @Test
    CallOptions callOptions =
    actualDeadline = callOptionsCaptor.getValue().getDeadline();
            .setDecompressorRegistry(decompressorRegistry);
        .messagesAvailable(new SingleMessageProducer(new ByteArrayInputStream(new byte[]{})));


  public void deadlineExceededBeforeCallStartedDelayed() {
        channelCallTracer, configSelector)
import io.grpc.Decompressor;
    assertNull(m.get(GrpcUtil.CONTENT_LENGTH_KEY));
  private void deadlineExeedeed(CallOptions callOptions, String descriptionSuffix) {
  public void authorityPropagatedToStream() {
import static org.mockito.Mockito.times;
    Metadata m = new Metadata();

        method,
    assertThat(m.get(GrpcUtil.USER_AGENT_KEY)).isNotNull();
    DelayedExecutor executor = new DelayedExecutor();
        verify(stream).cancel(same(status));
public class ClientCallImplTest {
    final Exception cause = new Exception();
    assertTrue(onReadyCalled.get());
    DelayedExecutor executor = new DelayedExecutor();
    fakeClock.forwardTime(System.nanoTime(), TimeUnit.NANOSECONDS);

      commands.add(command);
      .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
  public void contextDeadlineShouldNotOverrideSmallerCallOptionsDeadline() {
    call.start(callListener, new Metadata());
        baseCallOptions.withAuthority("overridden-authority"),
    Map<String, ?> rawMethodConfig = ImmutableMap.of("timeout", "3000s");
 * Unless required by applicable law or agreed to in writing, software
    verify(stream).start(listenerArgumentCaptor.capture());
          }
        MoreExecutors.directExecutor(),
      }).when(stream).appendTimeoutInsight(any(InsightBuilder.class));
        deadlineCancellationExecutor,
    assertThat(callListenerStatus.getCause()).isSameInstanceAs(failure);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(

    call.start(callListener, new Metadata());
  }
/**
                    return "b";
    fakeClock.forwardTime(System.nanoTime(), TimeUnit.NANOSECONDS);
        clientStreamProvider,

        deadlineCancellationExecutor,
                  }


  public void prepareHeaders_acceptedMessageEncodingsAdded() {
import io.grpc.DecompressorRegistry;
        ACCEPT_ENCODING_SPLITTER.split(
  @Test
        MoreExecutors.directExecutor(),
    assertEquals(decompressorRegistry.getAdvertisedMessageEncodings(), acceptedEncodings);
 * You may obtain a copy of the License at
        method,
    verify(stream, never()).setDeadline(any(Deadline.class));
    listener.messagesAvailable(new SingleMessageProducer(new ByteArrayInputStream(new byte[0])));
        channelCallTracer, configSelector);
    Attributes attrs = Attributes.newBuilder().set(
  @Test
    Status status = Status.RESOURCE_EXHAUSTED.withDescription("simulated");
        channelCallTracer, configSelector);
            any(Metadata.class),
    }, new Metadata());
        .setDecompressorRegistry(decompressorRegistry);
import io.grpc.Attributes;
     * queued to run.  When headersRead is called, an exception will occur and attempt to cancel the

  }
  @Test

        deadlineCancellationExecutor,
          @Override
        method,
      public void onClose(Status status, Metadata trailers) {
        executor,

        callOptions,
        clientStreamProvider,
        clientStreamProvider,
    verify(stream).start(listenerArgumentCaptor.capture());
  }
        deadlineCancellationExecutor,

  @Test


    call.start(callListener, new Metadata());
import static org.junit.Assert.assertSame;
    deadlineExeedeed(baseCallOptions.withDeadlineAfter(0, TimeUnit.SECONDS),
            + "Name resolution delay 0.000000000 seconds. \\[remote_addr=127\\.0\\.0\\.1:443\\]");
    assertEquals(Status.Code.DEADLINE_EXCEEDED, statusCaptor.getValue().getCode());
  }
  private InternalConfigSelector configSelector = null;
import static org.mockito.ArgumentMatchers.any;
    call.start(callListener, new Metadata());
        method,
        clientStreamProvider,
  }
    DecompressorRegistry customRegistry = DecompressorRegistry.emptyInstance()
                  public String getMessageEncoding() {
    callOptions = callOptions.withOption(MethodInfo.KEY, methodInfo);
 *     http://www.apache.org/licenses/LICENSE-2.0

                    return "c";
    callOptions = callOptions.withOption(MethodInfo.KEY, methodInfo);
    CallOptions callOpts = baseCallOptions.withDeadline(deadline);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
        callOptions,
      // expected
        channelCallTracer, configSelector)
    final SettableFuture<Status> statusFuture = SettableFuture.create();
        channelCallTracer, configSelector)
    }, new Metadata());
        baseCallOptions,

}
    assertThat(statusCaptor.getValue().getDescription())
import java.io.IOException;
  @Test
    assertTrue(onHeadersCalled.get());
    when(stream.isReady()).thenReturn(true);

        clientStreamProvider,
        MoreExecutors.directExecutor(),
        MoreExecutors.directExecutor(),
          @Override
                },
      }
    verify(stream, times(1)).cancel(statusCaptor.capture());
import org.junit.Rule;
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    Context context = Context.current().withDeadline(deadline, deadlineCancellationExecutor);
import org.mockito.junit.MockitoJUnit;
      @Override
    executor.release();

    when(stream.getAttributes()).thenReturn(attrs);
      .setType(MethodType.UNARY)
    call.start(callListener, new Metadata());
  public void callOptionsPropagatedToTransport() {

        method,

        channelCallTracer, configSelector)

    cancellableContext.cancel(t);

    final ClientStreamListener streamListener = listenerArgumentCaptor.getValue();
    cancellableContext.detach(previous);
        onMessageCalled.set(true);
        method,
    m.put(GrpcUtil.CONTENT_ACCEPT_ENCODING_KEY, "gzip".getBytes(GrpcUtil.US_ASCII));
        .contains("Name resolution delay 1.200000000 seconds.");
    assertEquals(Status.Code.DEADLINE_EXCEEDED, statusCaptor.getValue().getCode());
    verify(stream).start(listenerArgumentCaptor.capture());

    // User Agent is removed and set by the transport
    context.detach(previous);
        checkContext();

    assertTrue(onMessageCalled.get());

      fakeClock.getScheduledExecutorService();
import com.google.common.util.concurrent.MoreExecutors;
    class PointOfNoReturnExecutor implements Executor {
  public void prepareHeaders_acceptedMessageAndContentEncodingsAdded() {
    doThrow(failure).when(callListener).onMessage(ArgumentMatchers.<Void>any());
    ClientCallImpl.prepareHeaders(m, decompressorRegistry, Codec.Identity.NONE, false);
        clientStreamProvider,
    Throwable cause = new Throwable();
        method,
  public void exceptionInOnReadyTakesPrecedenceOverServer() {
        channelCallTracer, configSelector)
        .startsWith("ClientCall started after CallOptions deadline was exceeded");
    }
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
        "Name resolution delay 1.200000000 seconds.");
    // there should only be one.
        channelCallTracer, configSelector);
    call.halfClose();
     */
        baseCallOptions,
        channelCallTracer, configSelector);
                false); // not advertised
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    streamListener.onReady();
        clientStreamProvider,
  public void advertisedEncodingsAreSent() {
      fail("Call has been cancelled");
    DecompressorRegistry customRegistry =
        channelCallTracer, configSelector);
            any(Context.class));
  @Rule
  private final FakeClock fakeClock = new FakeClock();
  @Test
    call.start(callListener, metadata);
    listener.messagesAvailable(new SingleMessageProducer(new ByteArrayInputStream(new byte[0])));
        onHeadersCalled.set(true);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
            return null;
        channelCallTracer, configSelector);
    methodInfo = new MethodInfo(rawMethodConfig, false, 0, 0);
          @Override
import io.grpc.internal.ClientCallImpl.ClientStreamProvider;
        clientStreamProvider,
                  @Override
      private void checkContext() {

  private final ScheduledExecutorService deadlineCancellationExecutor =
  public void authorityNotPropagatedToStream() {
    assertFalse(headers.containsKey(GrpcUtil.TIMEOUT_KEY));
  }
    assertThat(deadlineExceedDescription)
        baseCallOptions,
            .with(
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(1) + 1);

        deadlineCancellationExecutor,
  @Mock
  }
import static org.junit.Assert.assertFalse;
      private final RuntimeException failure = new RuntimeException("bad");

 *
        clientStreamProvider,
        deadlineCancellationExecutor,
 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(clientStreamProvider, times(2)).newStream(
    streamListener.headersRead(new Metadata());
                    return "a";
import com.google.common.collect.ImmutableMap;
    verify(callListener).onClose(same(status), any(Metadata.class));
import org.mockito.invocation.InvocationOnMock;

  @Test
          }
        .with(new Decompressor() {
import static org.junit.Assert.assertNotEquals;
        baseCallOptions.withMaxInboundMessageSize(1).withMaxOutboundMessageSize(2);
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
     * the call being counted as successful.
    }
    verify(stream, never()).setAuthority(any(String.class));
    // Nothing happens as a result, but it shouldn't throw
    assertEquals(attrs, call.getAttributes());
    }
    fakeClock.forwardTime(System.nanoTime(), TimeUnit.NANOSECONDS);
        channelCallTracer, configSelector);
        MoreExecutors.directExecutor(),
 * distributed under the License is distributed on an "AS IS" BASIS,
    when(clientStreamProvider.newStream(
    @Override
                true)
  @Test
  public void contextDeadlineShouldBePropagatedToStream() {
  public void exceptionInOnHeadersTakesPrecedenceOverServer() {
    assertThat(call.isReady()).isFalse();
    doThrow(failure).when(callListener).onReady();
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(

    call.halfClose();
    m.put(GrpcUtil.CONTENT_LENGTH_KEY, "123");
        clientStreamProvider,
          public void onMessage(Void message) {
                  }

    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
    call.cancel("canceled", null);
                  }
          @Override
        method,
    // Attach the context which is recorded when the call is created
  @Test
        MoreExecutors.directExecutor(),
        channelCallTracer, configSelector);
          }
      @Override
        clientStreamProvider,
 * limitations under the License.
        .thenReturn(new ClientStreamTracer() {});
    assertThat(actualDeadline).isLessThan(Deadline.after(1001, SECONDS));
                  @Override
        commands.poll().run();
    assertThat(call.isReady()).isTrue();
    Metadata m = new Metadata();
      public void onMessage(Void message) {
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(

    DelayedExecutor executor = new DelayedExecutor();
        same(method), callOptionsCaptor.capture(), any(Metadata.class), any(Context.class));
            any(CallOptions.class),

  public final MockitoRule mocks = MockitoJUnit.rule();
          insight.appendKeyValue("remote_addr", "127.0.0.1:443");
  public void startAddsMaxSize() {
          }
    ClientCallImpl<Void, Void> call = new ClientCallImpl<>(
        channelCallTracer, configSelector)
        method,
  }
    assertNull(m.get(GrpcUtil.MESSAGE_ENCODING_KEY));
    Status callListenerStatus = statusArgumentCaptor.getValue();
    streamListener.headersRead(new Metadata());
        baseCallOptions.withDeadline(Deadline.after(1, TimeUnit.SECONDS)),
            any(Context.class)))
    verify(callListener).onClose(statusArgumentCaptor.capture(),
    verify(stream, timeout(1000)).cancel(statusCaptor.capture());
    verify(stream).setAuthority("overridden-authority");
