    CallToStreamObserverAdapter(ClientCall<ReqT, ?> call, boolean streamingResponse) {
      this.adapter = adapter;

      this.call = call;
                                            @Nonnull Predicate<T> predicate, T testTarget)
      Thread.currentThread().interrupt();
    }
import com.google.common.base.MoreObjects;
   * @throws StatusRuntimeException on error
      boolean interrupt = false;

        waiterCondition.signalAll();

   * which returns an iterator, which would leave the stream open if not completely consumed.


  @SuppressWarnings("serial")

        return new StatusRuntimeException(se.getStatus(), se.getTrailers());
 * You may obtain a copy of the License at
        }
      ClientCall<ReqT, RespT> call, StreamObserver<RespT> responseObserver) {
import com.google.common.util.concurrent.ListenableFuture;


   * {@code beforeStart()} will be called.
      }
      if (waiter != SHUTDOWN) {
    }
    protected boolean set(@Nullable RespT resp) {
        while (true) {
        adapter.request(adapter.initialRequest);
  /**
    @Override
      } else {
import com.google.common.util.concurrent.AbstractFuture;
   *

      Runnable runnable;
      }
        } while ((runnable = poll()) != null);
            .asRuntimeException();
    try {
      Object waiter = this.waiter;
    }
        signalAll();
      if (adapter.streamingResponse && adapter.autoRequestEnabled) {
  /**
    private Runnable onReadyHandler;
      Channel channel, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, ReqT req) {
 */
   *

  }
    CallToStreamObserverAdapter<ReqT> adapter = new CallToStreamObserverAdapter<>(
    }
   * @return A {@link BlockingClientCall} which can be used by the client to write and receive
    private boolean completed = false;
   * used.
        do {
    @SuppressWarnings("MissingOverride") // Add @Override once Java 6 support is dropped
     * queued Runnables after it.


  public static <ReqT, RespT> StreamObserver<ReqT> asyncClientStreamingCall(

    asyncUnaryRequestCall(call, req, result.listener());
        } finally {
    }
      call.sendMessage(value);
   */
  public static <ReqT, RespT> Iterator<RespT> blockingServerStreamingCall(

      responseFuture.call.request(2);
      extends StartableListener<RespT> {
    public void disableAutoInboundFlowControl() {
      initialRequest = request;

      !Strings.isNullOrEmpty(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))
   * @return an object representing the call which can be used to read, write and terminate it.
 * limitations under the License.
    return call;
      Channel channel, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
    }
      // If we have an embedded status, use it and replace the cause
    // (2 for value, not 1, because of early request() in next())

   */
   *
   * Executes a unary call and blocks on the response.  The {@code call} should not be already
   * Convert events on a {@link io.grpc.ClientCall.Listener} into a blocking {@link Iterator}.
        .asRuntimeException();
  public static <ReqT, RespT> void asyncServerStreamingCall(

        runQuietly(runnable);
      Channel channel, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, ReqT req) {
   * {@code call} should no longer be used.
      ClientCall<ReqT, RespT> call, ReqT req, StreamObserver<RespT> responseObserver,
      if (Thread.interrupted()) {
      return super.setException(throwable);
  private static final class BlockingResponseStream<T> implements Iterator<T> {
    }
import java.util.concurrent.locks.Lock;
import io.grpc.Channel;
    return blockingBidiStreamingCall(channel, method, callOptions);
    void drain() {
 * Unless required by applicable law or agreed to in writing, software
            if (waitForever) {
  }
      autoRequestEnabled = false;
    public void cancel(@Nullable String message, @Nullable Throwable cause) {
        StatusException se = (StatusException) cause;
      ClientCall<ReqT, RespT> call,
    public T next() {
        // Rethrow the exception with a new stacktrace.
import io.grpc.CallOptions;
  private static final class ThreadlessExecutor extends ConcurrentLinkedQueue<Runnable>
      observer.onNext(message);
            .withExecutor(executor));

  public static <ReqT, RespT> RespT blockingV2UnaryCall(

  }
      if (adapter.initialRequest > 0) {
    } finally {
import javax.annotation.Nullable;
      if (status.isOk()) {
      if (firstResponseReceived && !adapter.streamingResponse) {
        responseFuture.set(value);
  public static <ReqT, RespT> void asyncUnaryCall(
   * Executes a unary call with a response {@link StreamObserver}.  The {@code call} should not be
    startCall(
      waiterLock.lock();
      throws StatusException {
   */
      }
     */
        call,


        }
   * BlockingClientCall#cancel(String, Throwable)} can be used for more extensive control.
      boolean streamingResponse) {
      ClientCall<ReqT, RespT> call, ReqT req, StreamObserver<RespT> responseObserver) {
              Status.INTERNAL.withDescription("No value received for unary call")
      throw toStatusRuntimeException(e.getCause());
   *   }
      }
   * started.  After calling this method, {@code call} should no longer be used.
          interrupt = true;
        waitAndDrainWithTimeout(true, 0, predicate, testTarget);
    public void onHeaders(Metadata headers) {
      } else if (remove(runnable) && rejectRunnableOnExecutor) {
      }
    } catch (RuntimeException | Error e) {
    public void onMessage(RespT message) {
          while ((runnable = poll()) == null) {

     */
    }
      if (frozen) {
    }
    @Override
    // Only accessed when iterating.
      throwIfInterrupted();
            } else {
   *
    }
            return buffer.take();
          runQuietly(runnable);
      }
        runnable.run();
      }
   *   while (call.hasNext()) {
   * <p>The returned iterator may throw {@link StatusRuntimeException} on error.
    }
  }
    }
  }
    GrpcFuture<RespT> responseFuture = new GrpcFuture<>(call);
   * <p>The methods {@link BlockingClientCall#hasNext()} and {@link
          buffer.add(BlockingResponseStream.this);

    }
  private static <ReqT, RespT> void asyncUnaryRequestCall(

      this.frozen = true;
        throw Status.INTERNAL
      return tmp;
      T tmp = (T) last;
      return super.set(resp);

   * embedded {@link StatusException} or {@link StatusRuntimeException}, the returned exception will
    // Non private to avoid synthetic class
        }
    /**
import static com.google.common.base.Preconditions.checkState;
      call.cancel(null, t);
              return; // The condition for which we were waiting is now satisfied
   */
 * you may not use this file except in compliance with the License.

        Thread.currentThread().interrupt();
      if (last instanceof StatusRuntimeException) {
      CallOptions.Key.create("internal-stub-type");

        throw Status.INTERNAL.withDescription("More than one value received for unary call")
   * <p>The returned iterator may throw {@link StatusRuntimeException} on error.

    }
        // Request delivery of the next inbound message.
      this.responseFuture = responseFuture;

      logger.log(Level.SEVERE, "RuntimeException encountered while closing call", e);
     * Waits for up to specified nanoseconds until there is a Runnable, then executes it and all
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")

   */
    @Override

  private static final class CallToStreamObserverAdapter<ReqT>
import java.util.logging.Logger;
        runQuietly(runnable);
      }
import java.util.concurrent.Executor;
    private void freeze() {
      @Override
      ClientCall<ReqT, RespT> call, ReqT req, StreamObserver<RespT> responseObserver) {
   * exception will be generated from an {@link Status#UNKNOWN} status.
   * @throws StatusException on error
   *
      }
      completed = true;
   * Cancels a call, and throws the exception.
    @Override
   * @throws java.util.concurrent.CancellationException
      }
    }
        }
      // if the data has already been received, every other message can be delivered instantly. This
    private boolean firstResponseReceived;
                throw new TimeoutException(); // Deadline is expired
   *     response = call.read();

  private static StatusRuntimeException toStatusRuntimeException(Throwable t) {

    public void onNext(ReqT value) {
import java.util.NoSuchElementException;
      }
  public static <ReqT, RespT> BlockingClientCall<ReqT, RespT> blockingClientStreamingCall(
    }
   *     if {@code get} throws a {@code CancellationException}.
   * @return the single response message.
  private static <ReqT, RespT> StreamObserver<ReqT> asyncStreamingRequestCall(
        CallToStreamObserverAdapter<ReqT> adapter) {
    private final StreamObserver<RespT> observer;
    }
      if (!(last instanceof StatusRuntimeException) && last != this) {


      }
    }
    }

      }
      } else {
    @Override
    private boolean aborted = false;
import com.google.common.base.Predicate;
    private final ClientCall<?, T> call;
    asyncUnaryRequestCall(call, req, responseObserver, true);
    private void signalAll() {
        done = true;
  }
      }
            interrupt = true;
import java.util.concurrent.RejectedExecutionException;
      this.value = value;
   * last value has been read, the next read call will return null.

  public static <ReqT, RespT> BlockingClientCall<ReqT, RespT> blockingBidiStreamingCall(
    }
    startCall(call, responseListener);
        log.log(Level.WARNING, "Runnable threw exception", t);
    }
      if (runnable == null) {
    }
      ListenableFuture<RespT> responseFuture = futureUnaryCall(call, req);
    call.halfClose();
    private static void throwIfInterrupted() throws InterruptedException {

      Channel channel, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, ReqT req)

   *     ...
  }
 *
      @Override

    public void onHeaders(Metadata headers) {
    BlockingResponseStream<RespT> result = new BlockingResponseStream<>(call);
    }

    private Object last;
    BlockingResponseStream<RespT> result = new BlockingResponseStream<>(call);
        // sends more than one response, we can catch it and fail it in the listener.
    @Override
      }
   * @throws StatusRuntimeException on error
      return listener;
            .withDescription("More than one responses received for unary or client-streaming call")
          // No value received so mark the future as an error
   * BlockingClientCall#cancel(String, Throwable)} can be used for more extensive control.
      }
      adapter.freeze();
   * object which can be used in a blocking manner to retrieve responses..
      }
          }

      try {
    private final Lock waiterLock = new ReentrantLock();
      throw e.getStatus().asException(e.getTrailers());

  }
      return getUnchecked(responseFuture);
      this.isValueReceived = true;
  }
    ThreadlessExecutor() {}

    // Non private to avoid synthetic class
public final class ClientCalls {
      }
    private boolean frozen;
    call.request(1);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      @Override
      ReqT req,
    public void setOnReadyHandler(Runnable onReadyHandler) {
   * started.  After calling this method, {@code call} should no longer be used.
    } catch (RuntimeException | Error e) {
    } catch (RuntimeException | Error e) {
    public void onMessage(RespT value) {
  /**
    private volatile Object waiter;
 */
        }
      checkState(!aborted, "Stream was terminated by error, no further calls are allowed");
   * object which can be used in a blocking manner to retrieve values from the server.  After the
    private final BlockingQueue<Object> buffer = new ArrayBlockingQueue<>(3);
        }
    @Override
        callOptions.withOption(ClientCalls.STUB_TYPE_OPTION, StubType.BLOCKING));
      throw (Error) t;
 * Utility functions for processing different call idioms. We have one-to-one correspondence
   *
 * See the License for the specific language governing permissions and
      // Eagerly call request(1) so it can be processing the next message while we wait for the
      return blockingUnaryCall(channel, method, callOptions, req);
        }
   * Initiates a server streaming call and sends the specified request to the server.  It returns an
    }
   * @param t must be a RuntimeException or Error
   * ({@link BlockingClientCall}) which can be used by the client to send and receive messages over
  }
   * @return A {@link BlockingClientCall} that has had the request sent and halfClose called
   * <p>Call {@link BlockingClientCall#read()} for
  public static <ReqT, RespT> StreamObserver<ReqT> asyncBidiStreamingCall(
  private static <ReqT, RespT> void startCall(
      // current one, which reduces latency for the next message. With MigratingThreadDeframer and
      Channel channel, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
    protected void interruptTask() {
    } catch (StatusRuntimeException e) {
   *
   * {@code call} should not be already started.  After calling this method, {@code call} should no
  private static RuntimeException cancelThrow(ClientCall<?, ?> call, Throwable t) {

     * Waits until there is a Runnable, then executes it and all queued Runnables after it.
import io.grpc.ClientCall;
    return result;
import java.util.Iterator;
import static com.google.common.base.Preconditions.checkNotNull;
          executor.waitAndDrain();
          // Now wait for onClose() to be called, so interceptors can clean up
        if (interrupt) {

    } else if (t instanceof Error) {
   * Executes a bidirectional-streaming call.  The {@code call} should not be already started.
        add(runnable);
  private static <V> V getUnchecked(Future<V> future) {
    }
    @Override
        adapter.onReadyHandler.run();
import java.util.logging.Level;
        blockingBidiStreamingCall(channel, method, callOptions);
     * @param predicate non-null condition to test for skipping wake or waking up threads
     */
   */
  }
      }
    }

    protected boolean setException(Throwable throwable) {

    public void waitAndDrain() throws InterruptedException {
        runnable.run();
  public static <ReqT, RespT> RespT blockingUnaryCall(ClientCall<ReqT, RespT> call, ReqT req) {
    try {
  @SuppressWarnings("serial")
   * <p>If the provided {@code responseObserver} is an instance of {@link ClientResponseObserver},
   *
    }
   */
      return getUnchecked(futureUnaryCall(call, req));
   * longer be used.
 * Copyright 2014 The gRPC Authors
import io.grpc.Status;
import io.grpc.ExperimentalApi;
      } while ((runnable = poll()) != null);
   * should not be already started.  After calling this method, {@code call} should no longer be
    private final class QueuingListener extends StartableListener<T> {
   *

        didWork = true;
    @Override
   */
   * Executes a server-streaming call returning a blocking {@link Iterator} over the
    return result;
    return Status.UNKNOWN.withDescription("unexpected exception").withCause(t)

   * @return request stream observer. It will extend {@link ClientCallStreamObserver}
   * @return the single response message.
    }
   * checked exception.
      } catch (Throwable t) {
/*
   * @return the single response message.
            .asRuntimeException();
      try {
   *
  // Prevent instantiation
      ClientCall<ReqT, RespT> call, ReqT req) {
    return asyncStreamingRequestCall(call, responseObserver, true);
      call.halfClose();
        last = waitForNext();
   * @throws io.grpc.StatusRuntimeException if {@code get} throws an {@link ExecutionException}
  public static <ReqT, RespT> ListenableFuture<RespT> futureUnaryCall(
      return future.get();
        try {
      throw new UnsupportedOperationException();
      } finally {
   * @return an iterator over the response stream.
      } finally {
        runQuietly(runnable);
      this.call = call;
        buffer.add(value);
    }


          responseFuture.setException(
          buffer.add(status.asRuntimeException(trailers));
    checkNotNull(responseObserver, "responseObserver");
  /**
    if (t instanceof RuntimeException) {
      }
      extends ClientCallStreamObserver<ReqT> {
        waiter = Thread.currentThread();
    private Object waitForNext() {


    }
    try {
   *
    }
        throw new RejectedExecutionException();
   *
  private static final class GrpcFuture<RespT> extends AbstractFuture<RespT> {
   * Executes a client-streaming call returning a {@link StreamObserver} for the request messages.
   *
  /**
    try {
   */
      executor.shutdown();
        call.request(count);
        if (status.isOk()) {
    BlockingClientCall<ReqT, RespT> blockingClientCall = new BlockingClientCall<>(call, executor);
            (ClientResponseObserver<ReqT, RespT>) observer;
      while (!predicate.apply(testTarget)) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      StreamObserver<RespT> responseObserver) {
   * response stream.

              waiterCondition.awaitNanos(waitNanos);
   * <p>The methods {@link BlockingClientCall#hasNext()} and {@link
   *
import java.util.concurrent.ArrayBlockingQueue;
    private static void throwIfInterrupted() throws InterruptedException {
  /**
            }

                  .asRuntimeException(trailers));
        throw new IllegalStateException(
    } catch (RuntimeException | Error e) {
    /**


      } catch (TimeoutException e) {
      if (observer instanceof ClientResponseObserver) {
            LockSupport.park(this);
  private ClientCalls() {}
     *


      while ((runnable = poll()) != null) {
  }

    @Override
  }
      if (didWork) {
    }
import io.grpc.StatusRuntimeException;
    private boolean autoRequestEnabled = true;
      StreamObserver<RespT> responseObserver,

        observer.onCompleted();

      disableAutoRequestWithInitial(1);
     * been satisfied.</p>T
  enum StubType {
    private final GrpcFuture<RespT> responseFuture;
    asyncUnaryRequestCall(call, req, result.listener());
   * the grpc channel.
   * @return request stream observer. It will extend {@link ClientCallStreamObserver}


  @VisibleForTesting
          waiter = null;
    @Override
import io.grpc.Metadata;

      checkState(!completed, "Stream is already completed, no further calls are allowed");
    private static final Logger log = Logger.getLogger(ThreadlessExecutor.class.getName());
  }
        new StreamObserverToCallListenerAdapter<>(responseObserver, adapter));
package io.grpc.stub;
      call.sendMessage(req);
    @Override

        waiterLock.lock();
        call.request(1);
      }
      } catch (Throwable t) {
    }
      Runnable runnable;
      }
    asyncUnaryRequestCall(call, req, responseObserver, false);
    call.start(blockingClientCall.getListener(), new Metadata());
      public void onClose(Status status, Metadata trailers) {
    while (cause != null) {

        throw new IllegalStateException(
   * <p>If the provided {@code responseObserver} is an instance of {@link ClientResponseObserver},
      aborted = true;

    }
   */
  }
        StatusRuntimeException e = (StatusRuntimeException) last;

   * @return a future for the single response message.
import io.grpc.StatusException;
      }
        // Wake everything up now that we've done something and they can check in their outer loop
  public static <ReqT, RespT> BlockingClientCall<ReqT, RespT> blockingV2ServerStreamingCall(
  private abstract static class StartableListener<T> extends ClientCall.Listener<T> {
      StartableListener<RespT> responseListener) {

   *
    }

          } catch (InterruptedException ie) {
    public void onReady() {
    Throwable cause = checkNotNull(t, "t");
    public void remove() {
      }
        throw e.getStatus().asRuntimeException(e.getTrailers());
    public void execute(Runnable runnable) {
      } finally {

        // Will block here indefinitely waiting for content. RPC timeouts defend against permanent
      ClientCall<ReqT, RespT> call,
        ClientResponseObserver<ReqT, RespT> clientResponseObserver =

    throw new AssertionError(t);
        observer.onError(status.asRuntimeException(trailers));
    private final StartableListener<T> listener = new QueuingListener();
 * that the runtime can vary behavior without requiring regeneration of the stub.
  }
    } catch (ExecutionException e) {
    checkNotNull(responseObserver, "responseObserver");

  }
    private static final Object SHUTDOWN = new Object(); // sentinel
    @Override
        try {
import java.util.concurrent.BlockingQueue;
   * already started.  After calling this method, {@code call} should no longer be used.
   * <p>The class is not thread-safe, but it does permit {@link ClientCall.Listener} calls in a
        responseFuture.setException(status.asRuntimeException(trailers));
    @Override
  static final class ThreadSafeThreadlessExecutor extends ConcurrentLinkedQueue<Runnable>
        Preconditions.checkState(!done, "ClientCall already closed");
   *
        throw new NoSuchElementException();
      if (interrupt) {
  /**
    }
      throw cancelThrow(call, e);
    void onStart() {
    private RespT value;
   * The {@code call} should not be already started.  After calling this method, {@code call}
        } else {
    public void disableAutoRequestWithInitial(int request) {
  }
  }
   */
    StreamObserverToCallListenerAdapter(
    private int initialRequest = 1;
      try {
      if (!hasNext()) {
    }
    ThreadSafeThreadlessExecutor() {}
  }
    }
   * <p>Warning:  the iterator can result in leaks if not completely consumed.
      @Override
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      if (status.isOk()) {
      public void onHeaders(Metadata headers) {
    @Override
  /**
  /**
    @Override
        call,
    public boolean isReady() {
    asyncUnaryRequestCall(
      waiterLock.lock();
    @Override
   * Returns the result of calling {@link Future#get()} interruptibly on a task known not to throw a
  }
    private final ClientCall<ReqT, ?> call;
   * Executes a server-streaming call with a response {@link StreamObserver}.  The {@code call}
          }
        } finally {
        } catch (InterruptedException e) {
      this.observer = observer;
    }
      }
  static boolean rejectRunnableOnExecutor =
   * Executes a unary call and blocks on the response,
      }

import java.util.concurrent.ConcurrentLinkedQueue;
/**
      do {
      }
   * {@code beforeStart()} will be called.
    }
    }
    public <T> void waitAndDrain(Predicate<T> predicate, T testTarget) throws InterruptedException {
    public boolean hasNext() {
    @Override
      Preconditions.checkArgument(request >= 0, "Initial requests must be non-negative");
    public void onError(Throwable t) {
      call.halfClose();
            }
      call.setMessageCompression(enable);
  /**
import io.grpc.MethodDescriptor;
    protected String pendingToString() {
        StreamObserver<RespT> observer,
    }
   * After calling this method, {@code call} should no longer be used.
  /**
          }
          try {
    public void onClose(Status status, Metadata trailers) {
        Preconditions.checkState(!done, "ClientCall already closed");
    // Non private to avoid synthetic class
  }
    /** Executes all queued Runnables and if there were any wakes up any waiting threads. */
 *
      ClientCall<ReqT, RespT> call, ReqT req) {
        req,
    }
   */
   * Completes a {@link GrpcFuture} using {@link StreamObserver} events.
   *

  /**
    // Get the call started
   * <p>Note that this paradigm is different from the original

  }
      ClientCall<ReqT, RespT> call,
      boolean didWork = false;
        clientResponseObserver.beforeStart(adapter);
      if (cause instanceof StatusException) {
   * Executes a server-streaming call returning a blocking {@link Iterator} over the
      void onStart() {
          waiterLock.unlock();
  }
import com.google.common.annotations.VisibleForTesting;
    public void onClose(Status status, Metadata trailers) {

      while (!responseFuture.isDone()) {
    // should be impossible
     * Called after final call to {@link #waitAndDrain()}, from same thread.
    @Override
    responseListener.onStart();
      }
  }
   *
    public <T> void waitAndDrainWithTimeout(boolean waitForever, long end,
      firstResponseReceived = true;
    private final boolean streamingResponse;

  }


      StartableListener<RespT> responseListener) {
    ClientCall<ReqT, RespT> call = channel.newCall(method, callOptions.withExecutor(executor));
   * throws a checked {@link StatusException}.
        waiterLock.unlock();
      cause = cause.getCause();
      @SuppressWarnings("unchecked")
   *
   * <p>If interrupted, the interrupt is restored before throwing an exception..
      Runnable runnable = poll();

      // can be run after hasNext(), but just would be slower.
      Runnable runnable;
    @Override
      Channel channel, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, ReqT req) {
        return new StatusRuntimeException(se.getStatus(), se.getTrailers());
        // if they can continue or need to wait again.
   *
   *
   * {@code beforeStart()} will be called.
    boolean interrupt = false;
   * response stream.  The {@code call} should not be already started.  After calling this method,
   * } </pre>
import com.google.common.base.Strings;
    asyncUnaryRequestCall(call, req, new UnaryStreamToFuture<>(responseFuture));
  /**
import java.util.concurrent.locks.ReentrantLock;
     * @param end System.nanoTime() to stop waiting if haven't been woken up yet
        throw new AssertionError(e); // Should never happen
  private static final Logger logger = Logger.getLogger(ClientCalls.class.getName());
import java.util.concurrent.TimeoutException;
        throws InterruptedException, TimeoutException {
        StatusRuntimeException se = (StatusRuntimeException) cause;
              waiterCondition.await();

      if (adapter.onReadyHandler != null) {

          while ((runnable = poll()) == null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    BLOCKING, FUTURE, ASYNC
    BlockingClientCall<ReqT, RespT> call =
      throw (RuntimeException) t;
      }
    }
    public void onCompleted() {
import java.util.concurrent.locks.LockSupport;

    return blockingClientCall;
  }
            new CallToStreamObserverAdapter<>(call, streamingResponse)));
    @Override
    ThreadlessExecutor executor = new ThreadlessExecutor();
        adapter.request(1);
    public void request(int count) {

      QueuingListener() {}
   */
    // Non private to avoid synthetic class
   *
import com.google.common.base.Preconditions;
    @Override
        Logger.getLogger(ThreadSafeThreadlessExecutor.class.getName());
   * Initiates a client streaming call over the specified channel.  It returns an
  // TODO(ejona86): determine how to allow ClientCall.cancel() in case of application error.
    /**
        signalAll();
   * Executes a unary call and blocks on the response.  The {@code call} should not be already
            // Now wait for onClose() to be called, to guarantee BlockingQueue doesn't fill
            responseObserver,
    checkNotNull(responseObserver, "responseObserver");
      }
      this.call = call;
import javax.annotation.Nonnull;
    private static void runQuietly(Runnable runnable) {
      while ((runnable = poll()) != null) {
              }
  /**
    // Non private to avoid synthetic class
  }
      } else {
      add(runnable);
   * or
      // Non private to avoid synthetic class
    UnaryStreamToFuture(GrpcFuture<RespT> responseFuture) {
  static final CallOptions.Key<StubType> STUB_TYPE_OPTION =
    private final Condition waiterCondition = waiterLock.newCondition();
      }
      call.cancel(message, cause);
      this.onReadyHandler = onReadyHandler;
    }
  public static <ReqT, RespT> RespT blockingUnaryCall(
   */
   * Initiate a bidirectional-streaming {@link ClientCall} and returning a stream object
   *

      }
   * Executes a unary call and returns a {@link ListenableFuture} to the response.  The
      return MoreObjects.toStringHelper(this).add("clientCall", call).toString();

      private boolean done = false;
    private final ClientCall<?, RespT> call;
   *     messages over the grpc channel.
        call.request(1);
   * <p><br> Example usage:
      boolean streamingResponse) {
      implements Executor {
      throw Status.CANCELLED
 *
    }
    try {


        log.log(Level.WARNING, "Runnable threw exception", t);
      last = null;
    // Due to flow control, only needs to hold up to 3 items: 2 for value, 1 for close.
   */


    checkNotNull(responseObserver, "responseObserver");
              if (waitNanos <= 0) {
        waiterCondition.signalAll(); // If anything is waiting let it wake up and process this task
            throwIfInterrupted();
  /**
          .withDescription("Thread interrupted")
    private static void runQuietly(Runnable runnable) {
    }
    StartableListener<T> listener() {
   */

    BlockingResponseStream(ClientCall<?, T> call) {
   */

import java.util.concurrent.locks.Condition;
          Thread.currentThread().interrupt();
     */
      try {
   *

    }
    public void execute(Runnable runnable) {
      try {
          call.cancel("Thread interrupted", e);
     * @param waitForever ignore the rest of the arguments and wait until there is a task to run
            if (predicate.apply(testTarget)) {
     *
        try {
      throwIfInterrupted();
          && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
              long waitNanos = end - System.nanoTime();
 * between utilities in this class and the potential signatures in a generated stub class so
      this.streamingResponse = streamingResponse;
        callOptions.withOption(ClientCalls.STUB_TYPE_OPTION, StubType.BLOCKING)
   * separate thread from {@link Iterator} calls.
   * retrieving values.  A {@code null} will be returned after the server has closed the stream.
        call.request(2);
    @Override
    call.start(responseListener, new Metadata());
        call, streamingResponse);
   * Wraps the given {@link Throwable} in a {@link StatusRuntimeException}. If it contains an

        @SuppressWarnings("unchecked")
   * {@link #blockingServerStreamingCall(Channel, MethodDescriptor, CallOptions, Object)}
   * <p>If the provided {@code responseObserver} is an instance of {@link ClientResponseObserver},
   *     or an {@link InterruptedException}.
      implements Executor {
    @Override
    } catch (InterruptedException e) {
    try {
  /**
    ThreadSafeThreadlessExecutor executor = new ThreadSafeThreadlessExecutor();


     * <p>his should always be called in a loop that checks whether the reason we are waiting has
    ClientCall<ReqT, RespT> call = channel.newCall(method,
            call.cancel("Thread interrupted", ie);
     * Waits until there is a Runnable, then executes it and all queued Runnables after it.
        // hangs here as the call will become closed.
        throw new InterruptedException();
    // Set to the calling thread while it's parked, SHUTDOWN on RPC completion
   *
    @Override
      call.cancel("GrpcFuture was cancelled", null);
    ClientCall<ReqT, RespT> call = channel.newCall(method,
   */
    private boolean isValueReceived = false;
    // Non private to avoid synthetic class
   *
      while (last == null) {
   * contain the embedded trailers and status, with the given exception as the cause. Otherwise, an
   * Internal {@link CallOptions.Key} to indicate stub types.
      // Something very bad happened. All bets are off; it may be dangerous to wait for onClose().
    public void shutdown() {
        // Initially ask for two responses from flow-control so that if a misbehaving server
        LockSupport.unpark((Thread) waiter); // no-op if null

      }
    public void setMessageCompression(boolean enable) {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      if (frozen) {
   * <p>If the provided {@code responseObserver} is an instance of {@link ClientResponseObserver},
      if (!streamingResponse && count == 1) {
    @Override
  /**
    return responseFuture;
    }
   * @return an iterator over the response stream.
  private static final class StreamObserverToCallListenerAdapter<ReqT, RespT>
import java.util.concurrent.ExecutionException;

        if (!isValueReceived) {
     * @param testTarget object to pass to predicate
      }
    private static final Logger log =
    GrpcFuture(ClientCall<?, RespT> call) {
      return last != this;
          .withCause(e)
      try {
            "Cannot alter onReadyHandler after call started. Use ClientResponseObserver");
    }

      } else if (cause instanceof StatusRuntimeException) {
  }
   */
  private static <ReqT, RespT> void asyncUnaryRequestCall(
      ClientCall<ReqT, RespT> call,
   * {@code beforeStart()} will be called.
    /**
    }
      throw cancelThrow(call, e);
   *
        waiterLock.unlock();

    void onStart() {
    }
    }
  /**
    return asyncStreamingRequestCall(call, responseObserver, false);
        throw new InterruptedException();

      call.cancel("Cancelled by client with StreamObserver.onError()", t);
  public static <ReqT, RespT> Iterator<RespT> blockingServerStreamingCall(
import java.util.concurrent.Future;
  private static final class UnaryStreamToFuture<RespT> extends StartableListener<RespT> {
   * <pre> {@code  while ((response = call.read()) != null) { ... } } </pre>
     * Must only be called by one thread at a time.
    @Override
}

   * should no longer be used.
      throw cancelThrow(call, e);
   * <pre> {@code
    return adapter;
    // Non private to avoid synthetic class
      public void onMessage(T value) {
    }
    }
      if (Thread.interrupted()) {
      }
        new StreamObserverToCallListenerAdapter<>(
      return call.isReady();
 * Licensed under the Apache License, Version 2.0 (the "License");
      waiter = SHUTDOWN;
      }
  /**
      if (this.isValueReceived) {
    call.sendSingleRequest(req);
    private final CallToStreamObserverAdapter<ReqT> adapter;
            "Cannot disable auto flow control after call started. Use ClientResponseObserver");
    abstract void onStart();
          .asRuntimeException();
