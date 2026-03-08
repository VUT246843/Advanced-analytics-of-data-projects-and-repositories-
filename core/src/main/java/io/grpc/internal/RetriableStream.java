            hedgingFrozen, hedgingAttemptCount);

      if (retryPolicy.maxAttempts > substream.previousAttemptCount + 1 && !isThrottled) {
    }
import java.util.concurrent.Executor;


        if (currentCount == 0) {
    }
                        public void run() {
        if (isRetryableStatusCode || (pushbackMillis != null && pushbackMillis < 0)) {
          return;


    class CompressorEntry implements BufferEntry {
          // committed but not me, to be cancelled

          new Runnable() {
    while (true) {
import io.grpc.Attributes;
      // subtract the share of this RPC from channelBufferUsed.
          buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
     */
          safeCloseMasterListener(status, rpcProgress, trailers);
            return;
        listenerSerializeExecutor.execute(
      ChannelBufferMeter channelBufferUsed, long perRpcBufferLimit, long channelBufferLimit,
      this.metadata = metadata;
          true, hedgingAttemptCount);
    }
      return;

          hedgingFrozen, hedgingAttemptCount);
          if (!isReady()) {
    @Override
    /** Null until committed. */

    Status shutdownStatus = prestart();
          new Runnable() {
    }
        }
      return new State(
    delayOrExecute(new DeadlineEntry());
abstract class RetriableStream<ReqT> implements ClientStream {
import java.util.Collections;
    }
        if (substream.closed) {
    State(
  // Must not modify it.
      }
    delayOrExecute(new CompressorEntry());

        if (bufferNeeded > perRpcBufferLimit) {
   */
     */
   *
  private boolean isClosed;
        }
    @VisibleForTesting
      MethodDescriptor<ReqT, ?> method, Metadata headers,
   * Creates a new physical ClientStream that represents a retry/hedging attempt. The returned
    }

      }
          // For hedging, cancel scheduled hedge that is scheduled prior to the drop
    public void outboundWireSize(long bytes) {
        boolean updated = tokenCount.compareAndSet(currentCount, Math.max(decremented, 0));
   * threads, thus it must be run on the callExecutor to prevent deadlocks between multiple stream
        int currentCount = tokenCount.get();
                      TimeUnit.NANOSECONDS));
          shouldRetry = true;
 * Copyright 2017 The gRPC Authors
            if (!wasCancelled && inFlightSubStreams.decrementAndGet() == Integer.MIN_VALUE) {
     */
    }
    }
      if (rpcProgress == RpcProgress.MISCARRIED
    class MessageCompressionEntry implements BufferEntry {
    @Nullable final Substream winningSubstream;
    @GuardedBy("lock")
              if (newSubstream == null) {
    }
                  }

  /**
          if (savedChannelBufferUsed > channelBufferLimit) {
    }
      } else if (this.drainedSubstreams.isEmpty()) {

  abstract Status prestart();
      if (scheduledHedging != null) {
        return this;
      Runnable postCommitTask = null;
    final Integer hedgingPushbackMillis;

  private FutureCanceller scheduledHedging;
    this.callExecutor = callExecutor;
      return state.winningSubstream.stream.getAttributes();
            @Override
      if (scheduledHedging != null) {
        scheduledHedging = null;
                  scheduledExecutorService.schedule(
                      isClosed = true;
    delayOrExecute(new FlushEntry());
    int index = 0;
                  new Runnable() {
  private final AtomicInteger localOnlyTransparentRetries = new AtomicInteger();
              state = state.removeActiveHedge(substream);
      }
          buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
   * For a failed/closed winning stream, the last closed stream closes the master listener, and
      }
      Collection<Substream> activeHedges = new ArrayList<>(this.activeHedges);
      this.substream = substream;
      public void runWith(Substream substream) {
    }
      synchronized (lock) {
      Integer pushbackMillis = getPushbackMills(trailer);
        state.winningSubstream == substream ? cancellationStatus : CANCELLED_BECAUSE_COMMITTED);
      // may be missing from closedSubstreamsInsight.  This may be a little confusing to the user.
        return true;
      safeCloseMasterListener(reason, RpcProgress.PROCESSED, new Metadata());
        return;
                      new RetryBackoffRunnable(),
      }
    if (futureToBeCancelled != null) {
import java.util.concurrent.ScheduledExecutorService;

      if (retryPolicy == null) {
  private static Random random = new Random();
  @CheckReturnValue
    }
    class AuthorityEntry implements BufferEntry {
  private static final class SavedCloseMasterListenerReason {
    final boolean hedgingFrozen;
      }


                  return;

    }
 *
    @Override
      // to delays in the timer.
    private Integer getPushbackMills(Metadata trailer) {
     * hedging were involved. So at this point we have to hold the reference of the message longer
      boolean isThrottled = false;
     * passThrough; Empty if committed but not passTrough.
              return;
        substream.stream.flush();
          final Substream newSubstream = createSubstream(substream.previousAttemptCount,
    delayOrExecute(new OptimizeDirectEntry());
      savedState.winningSubstream.stream.flush();
    }
          return;
      final Future<?> hedgingFuture;
          hedgingFrozen, hedgingAttemptCount);
  @Override
            @SuppressWarnings("GuardedBy")  //TODO(b/145386688) lock==ScheduledCancellor.lock so ok
    return sub;
    Substream sub = new Substream(previousAttemptCount);
    }
  private static final class FutureCanceller {
  // other close condition is met for retriableStream.
      if (this.drainedSubstreams.contains(winningSubstream)) {
package io.grpc.internal;
      boolean passThrough = false;
        } catch (NumberFormatException e) {
      public void runWith(Substream substream) {
    synchronized (lock) {
    @Override


      return new State(
    class DecompressorRegistryEntry implements BufferEntry {
      listenerSerializeExecutor.execute(
      @Override
        substream.stream.optimizeForDirectExecutor();
import io.grpc.Compressor;
        return null;
      Metadata.Key.of("grpc-previous-rpc-attempts", Metadata.ASCII_STRING_MARSHALLER);
                scheduledRetry = scheduledRetryCopy = new FutureCanceller(lock);
      return maxTokens == that.maxTokens && tokenRatio == that.tokenRatio;
    boolean cancelled;
     */
    // GuardedBy RetriableStream.lock
    /** No more hedging due to events like drop or pushback. */
     * Decides in current situation whether or not the RPC should retry and if it should retry how
        return;
  public final void cancel(final Status reason) {


      FutureCanceller scheduledHedgingRef = null;
          throw Status.fromThrowable(e)
        checkState(
   *  Used to keep track of the total amount of memory used to buffer retryable or hedged RPCs for

          break;
          Status tooManyTransparentRetries = GrpcUtil.statusWithDetails(
    }


    savedCloseMasterListenerReason = new SavedCloseMasterListenerReason(status, progress,
                newSubstream.stream.cancel(Status.CANCELLED.withDescription("Unneeded hedging"));
      public void runWith(Substream substream) {
    synchronized (lock) {
  private long nextBackoffIntervalNanos;
      public void runWith(Substream substream) {
      // of the winning substream, they may not have received closed() notifications yet, thus they
  @Nullable

    @CheckReturnValue
  }
   * Do not use it directly. Use {@link #sendMessage(Object)} instead because we don't use
          isThrottled = !throttle.onQualifiedFailureThenCheckIsAboveThreshold();
    // GuardedBy RetriableStream.lock
      // substream.bufferLimitExceeded = true happens before state.substreamClosed(substream).

        postCommitTask.run();
    @CheckReturnValue

              masterListener.messagesAvailable(producer);
        isHedgedStream);
      this.threshold = this.maxTokens / 2;
                    savedCloseMasterListenerReason.progress,
          if (isHedging) {
                        @Override
  @Override


   */
    private final Substream substream;
      boolean isThrottled = false;
          for (Substream substream : savedDrainedSubstreams) {
    }
              .withDescription("Uncaught exception in the SynchronizationContext. Re-thrown.")
        if (savedState.cancelled) {

   */
   * Either non-local transparent retry happened or reached server's application logic.
  public final void setMaxInboundMessageSize(final int maxSize) {
            }
      } else {
          if (isRetryableStatusCode) {
      InsightBuilder openSubstreamsInsight = new InsightBuilder();
  private final Metadata headers;
        if (throttle != null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    List<BufferEntry> list = null;

            }
import com.google.common.annotations.VisibleForTesting;
    State savedState = state;

        closedSubstreamsInsight.append(status.getCode());
      if (postCommitTask != null) {

    }


    return false;
    }
  }

      callExecutor.execute(
      if (substream.bufferLimitExceeded) {
              listenerSerializeExecutor.execute(
  static void setRandom(Random random) {
              }

        state = state.substreamClosed(substream);
        return false;
  /**
  }

  @Override
   * when calling this method, unless otherwise the rpc is committed.
    }
  }
    this.perRpcBufferLimit = perRpcBufferLimit;
  /** Starts the first RPC attempt. */
                        }
    if (postCommitTask != null) {

      }
      }
      if (!(o instanceof Throttle)) {
  final Metadata updateHeaders(
      }
            new Runnable() {
      }
    @CheckReturnValue

      listenerSerializeExecutor.execute(
     * a not-to-retry pushback.
        Collection<Substream> activeHedges,
      }
      if (wasCancelled) {
        sub.stream.appendTimeoutInsight(substreamInsight);
    }
    class MaxOutboundMessageSizeEntry implements BufferEntry {
    delayOrExecute(new HalfCloseEntry());
      commitAndRun(substream);
    Runnable runnable = commit(noopSubstream);
      Substream newSubstream = createSubstream(state.hedgingAttemptCount, false, true);
    // setting to true must be GuardedBy RetriableStream.lock
    }
    synchronized (lock) {
  @Override

      String pushbackStr = trailer.get(GRPC_RETRY_PUSHBACK_MS);
                    state = state.freezeHedging();
    }
        } else {
      return new State(
      channelBufferUsed.addAndGet(-perRpcBufferUsed);
  // returns null means we should not create new sub streams, e.g. cancelled or

      Integer pushbackMillis = null;
      substream.stream.start(new Sublistener(substream));
      return;
    }
        commitAndRun(substream);

  }
    }
      public void runWith(Substream substream) {
          scheduledHedging = scheduledHedgingRef = new FutureCanceller(lock);
            hedgingFuture.cancel(false);
        futureToBeCancelled = scheduledHedging.markCancelled();
    }
    class OptimizeDirectEntry implements BufferEntry {
    final AtomicInteger tokenCount = new AtomicInteger();
        && state.hedgingAttemptCount < hedgingPolicy.maxAttempts

                masterListener.headersRead(headers);
        // optimize for 0-retry, which is most of the cases.
      // handle a race between buffer limit exceeded and closed, when setting
  @Nullable // null if already committed
      this.maxTokens = (int) (maxTokens * THREE_DECIMAL_PLACES_SCALE_UP);
    if (shutdownStatus != null) {
    }
        @Nullable List<BufferEntry> buffer,
  private final ChannelBufferMeter channelBufferUsed;
              // retry

          "passThrough should imply winningSubstream != null");
      // show up.  We think this is benign, because the draining should be typically fast, and it'd
      callExecutor.execute(postCommitTask);
                future.setFuture(
                public void run() {
        }

  private final Throttle throttle;
      boolean shouldRetry = false;
        future.cancel(false);
      }
    private static final int THREE_DECIMAL_PLACES_SCALE_UP = 1000;
  // Used for recording the share of buffer used for the current call out of the channel buffer.
              masterListener.closed(status, progress, metadata);
        return;
      if (substream.previousAttemptCount > 0) {
            public void run() {
      // cancel the scheduled hedging if it is scheduled prior to the commitment
            }
      }

              // The invariant is whether or not #(Potential Hedge + active hedges) > 0.
              synchronized (lock) {
      for (Substream sub : currentState.drainedSubstreams) {
        @Nullable Substream winningSubstream,
    synchronized (lock) {
    public void runWith(Substream substream) {
    boolean closed;
      }
          });
    return newHeaders;
      }
            if (hedgingPlan.isHedgeable) {
      cancelled = true;
          hedgingFrozen, hedgingAttemptCount);
            synchronized (lock) {

              // activeHedges, so neither does it affect the commitment decision of other threads,
              // multiple concurrent hedges, one of the hedges will end up committed.
            }
      if (passThrough) {
    delayOrExecute(new DecompressorRegistryEntry());

      this.hedgingPushbackMillis = hedgingPushbackMillis;
            synchronized (lock) {
        hedgingFuture = null;

                      masterListener.closed(savedCloseMasterListenerReason.status,
      scheduledHedging = future = new FutureCanceller(lock);
    this.method = method;
   */
          && (pushbackMillis != null && pushbackMillis > 0)) {
          hedgingFrozen, hedgingAttemptCount);
      }
              FutureCanceller scheduledRetryCopy;
    /** A list of buffered ClientStream runnables. Set to Null once passThrough. */
                masterListener.closed(savedCloseMasterListenerReason.status,
      }
      this.backoffNanos = backoffNanos;
        drainedSubstreams.remove(substream);
    /**
    Future<?> futureToBeCancelled = null;
        savedState = state;
  );
  private final RetryPolicy retryPolicy;
      state = state.freezeHedging();
      synchronized (lock) {
      state = state.cancelled();

              // racy, but is still safe b/c the retry will also handle committed/cancellation
    State currentState;
  @Override
              }
    // GuardedBy RetriableStream.lock
  private boolean hasPotentialHedging(State state) {
    }
  }
      while (true) {
      Collection<Substream> activeHedges = new ArrayList<>(this.activeHedges);

  public static long intervalWithJitter(long intervalNanos) {
 * Unless required by applicable law or agreed to in writing, software
      // If this run is not cancelled, the value of state.hedgingAttemptCount won't change
    void onSuccess() {
    delayOrExecute(new MaxInboundMessageSizeEntry());
    }
   * for only once. The post commit task cancels other non-winning streams on separate transport
      State savedState;
        public void uncaughtException(Thread t, Throwable e) {
              if (!isClosed) {
  }
        GrpcUtil.closeQuietly(producer);
        retryPolicy == null || hedgingPolicy == null,
    // GuardedBy RetriableStream.lock
    sub.stream = newSubstream(newHeaders, tracerFactory, previousAttemptCount, isTransparentRetry,
        passThrough = true;
    int chunk = 0x80;
        return;
  public final void setAuthority(final String authority) {
      return;
      checkState(!cancelled || winningSubstream != null, "cancelled should imply committed");

        }
    delayOrExecute(new FullStreamDecompressionEntry());
                masterListener.onReady();
      return new HedgingPlan(!isFatal && !isThrottled, pushbackMillis);
   * A wrapper of a physical stream of a retry/hedging attempt, that comes with some useful
      if (this.activeHedges == null) {
          substream.bufferLimitExceeded = true;
import io.grpc.MethodDescriptor;
          "passThrough should imply winningSubstream is drained");

import java.util.Collection;
    Runnable postCommitTask = commit(winningSubstream);
  @Override
    @GuardedBy("lock")
    }
    if (onReadyRunnable != null) {
          new Runnable() {
      if (!state.passThrough) {

            HedgingPlan hedgingPlan = makeHedgingDecision(status, trailers);
  }
  }
  private final Object lock = new Object();
    /**
      }
      return;
          }
    @Nullable
          // For hedging only, not needed for normal retry
      public ClientStreamTracer newClientStreamTracer(
    @Override
  }

    State replaceActiveHedge(Substream oldOne, Substream newOne) {
          hedgingFrozen, hedgingAttemptCount);
    boolean isAboveThreshold() {

    public HedgingPlan(
                if (scheduledHedgingRef.isCancelled()) {
        headers.put(GRPC_PREVIOUS_RPC_ATTEMPTS, String.valueOf(substream.previousAttemptCount));
      Integer pushbackMillis = getPushbackMills(trailer);
    double inverseJitterFactor = isExperimentalRetryJitterEnabled
          list.addAll(savedState.buffer.subList(index, stop));

        @Override
                return;
    throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    @VisibleForTesting

        return new RetryPlan(false, 0);
  class StartEntry implements BufferEntry {
      @Override
        if (state.winningSubstream == substream) {
    public void messagesAvailable(final MessageProducer producer) {
            buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
        new HedgingRunnable(future), delayMillis, TimeUnit.MILLISECONDS));
    RetryPlan(boolean shouldRetry, long backoffNanos) {
        winningSubstreamToCancel = state.winningSubstream;
        buffer = null;
      checkState(
                }
  @Override
    }
    @Override
        }
        if (savedState.winningSubstream != null && savedState.winningSubstream != substream) {
    private final AtomicLong bufferUsed = new AtomicLong();
      @Override
      }
import io.grpc.ClientStreamTracer;
    long addAndGet(long newBytesUsed) {
            }
        }
    // NOTICE: This set _must_ be done before stream.start() and it actually is.
  private final long perRpcBufferLimit;
      checkState(!passThrough, "Already passThrough");
          if (isHedging) {
  private static final class State {
      }
      this.drainedSubstreams =
      @Override
import io.grpc.Status;
          if (retryWasScheduled) {
              Status.Code.INTERNAL, "Too many transparent retries. Might be a bug in gRPC", status);
   * Client stream is not yet started.
    ClientStream stream;
    }
    }
    if (runnable != null) {
          });
        }
  @SuppressWarnings("GuardedBy")  // TODO(b/145386688) this.lock==ScheduledCancellor.lock so ok
    final Collection<Substream> activeHedges; // not null once isHedging = true
    Sublistener(Substream substream) {
        drainedSubstreams = Collections.singleton(winningSubstream);
                }
      final boolean retryWasScheduled = scheduledRetry != null;
      this.progress = progress;
    }
  @Override
  public final void setMessageCompression(final boolean enable) {
      }
            @Override
        drainedSubstreams = this.drainedSubstreams;

    }

  abstract void postCommit();

    // GuardedBy RetriableStream.lock
    @VisibleForTesting
        scheduledHedgingRef.setFuture(
          && localOnlyTransparentRetries.incrementAndGet() > 1_000) {
      futureToBeCancelled.cancel(false);
        return bufferSizeTracer;
        boolean isHedgeable, @Nullable Integer hedgingPushbackMillis) {
    }


      listenerSerializeExecutor.execute(onReadyRunnable);
      }
    int inFlight;
      boolean isTransparentRetry, boolean isHedgedStream);
    } else {
        if (pushbackMillis == null) {
              || (drainedSubstreams.size() == 1 && drainedSubstreams.contains(winningSubstream))
      }
      public void runWith(Substream substream) {
    /**

    class SendMessageEntry implements BufferEntry {
    private final Status status;

    /**
      if (state.winningSubstream != null) {
        }
          break;
  }
  }
     */


import com.google.common.base.Objects;
    class FullStreamDecompressionEntry implements BufferEntry {
  static final class Throttle {
            @Override
  public final Attributes getAttributes() {
  private final class HedgingRunnable implements Runnable {
                newSubstream.stream.start(new Sublistener(newSubstream));

    this.throttle = throttle;
          } // else no retry
  /** Allows cancelling a Future without racing with setting the future. */
        }
      }
    @GuardedBy("lock")
          // committed but not me, to be cancelled
      }
      // drainedSubstreams doesn't include all open substreams.  Those which have just been created
    };
    if (winningSubstreamToCancel != null) {
        }
      currentState = state;
  private void safeCloseMasterListener(Status status, RpcProgress progress, Metadata metadata) {
  static final Metadata.Key<String> GRPC_RETRY_PUSHBACK_MS =
    final int threshold;
    this.isHedging = hedgingPolicy != null;
      this.nextBackoffIntervalNanos = retryPolicy.initialBackoffNanos;
    class DeadlineEntry implements BufferEntry {
            });
import java.io.InputStream;
    do {
   * Traces the buffer used by a substream.
          ClientStreamTracer.StreamInfo info, Metadata headers) {

                masterListener.onReady();
        // TODO(ejona): Workaround Netty memory leak. Message writes always need to be followed by
      }
      }
          }
                    scheduledExecutorService.schedule(
          } else {
              drain(newSubstream);
      // until state.addActiveHedge() is called subsequently, even the state could possibly
   */
      Metadata originalHeaders, int previousAttemptCount) {
            nextBackoffIntervalNanos = Math.min(
          postCommit();
    boolean bufferLimitExceeded;
      if (state.drainedSubstreams.contains(state.winningSubstream)) {
      }
      return;
      winningSubstreamToCancel.stream.cancel(reason);
    // GuardedBy RetriableStream.lock
            RetryPlan retryPlan = makeRetryDecision(status, trailers);
    ClientStreamTracer.Factory tracerFactory = new ClientStreamTracer.Factory() {
  private volatile State state = new State(

    // The method is only called in RetriableStream.start() and HedgingRunnable.run()
      return new CommitTask();
        return true;
    BufferSizeTracer(Substream substream) {
      savedState.winningSubstream.stream.writeMessage(method.streamRequest(message));
   * Calls commit() and if successful runs the post commit task. Post commit task will be non-null
              boolean cancelled = false;
  private Substream createSubstream(int previousAttemptCount, boolean isTransparentRetry,
      

      // We need to figure out how to include them.
        state.buffer.add(bufferEntry);
  public final void setDeadline(final Deadline deadline) {
    }
          }
      final Collection<Substream> savedDrainedSubstreams = state.drainedSubstreams;

      this.hedgingFrozen = hedgingFrozen;


        Collection<Substream> drainedSubstreams,
            && (throttle == null || throttle.isAboveThreshold())) {
                          savedCloseMasterListenerReason.metadata);

          callExecutor.execute(new Runnable() {
        }
    delayOrExecute(new MessageCompressionEntry());
        public void run() {
    private final Metadata metadata;
  private Status cancellationStatus;
      savedState.winningSubstream.stream.request(numMessages);
    @Override
        wasCancelled = cancelled;
      final boolean wasCancelled = (scheduledRetry != null) ? scheduledRetry.isCancelled() : false;
  private static final boolean isExperimentalRetryJitterEnabled = GrpcUtil
    Substream noopSubstream = new Substream(0 /* previousAttempts doesn't matter here */);
    public int hashCode() {
        }
import com.google.errorprone.annotations.CheckReturnValue;
                    scheduledHedging = future = new FutureCanceller(lock);
    if (savedState.passThrough) {

      // tokenRatio is up to 3 decimal places
    @GuardedBy("lock")
    }
  @SuppressWarnings("GuardedBy")  // TODO(b/145386688) this.lock==ScheduledCancellor.lock so ok
        if (state.winningSubstream != null || substream.closed) {

          state = savedState.substreamDrained(substream);
    /** The given substream is drained. */

        bufferNeeded += bytes;
      } else {
      newHeaders.put(GRPC_PREVIOUS_RPC_ATTEMPTS, String.valueOf(previousAttemptCount));
      if (state.winningSubstream == substream) {
            }
    State cancelled() {
      currentState.winningSubstream.stream.appendTimeoutInsight(substreamInsight);
          // Only update channelBufferUsed when perRpcBufferUsed is not exceeding perRpcBufferLimit.
        return null;
  @GuardedBy("lock")
      scheduledHedgingRef = scheduledHedging;
    }
        substream.stream.setDecompressorRegistry(decompressorRegistry);
      }
    // GuardedBy RetriableStream.lock
  }
    /**
        substream.stream.setMaxInboundMessageSize(maxSize);
  private Runnable commit(final Substream winningSubstream) {
    }
        }
                (long) (nextBackoffIntervalNanos * retryPolicy.backoffMultiplier),
  private final HedgingPolicy hedgingPolicy;

            || (rpcProgress == RpcProgress.REFUSED

    }
      checkState(
  public final void halfClose() {
    // one tracer per substream
        drainedSubstreams = Collections.unmodifiableCollection(drainedSubstreams);
      boolean wasCancelled;
        } else if (rpcProgress == RpcProgress.DROPPED) {
    // by a positive push-back just after newSubstream is instantiated, so that we can double check.
  @CheckReturnValue
import io.grpc.DecompressorRegistry;
              .asRuntimeException();
    Future<?> futureToBeCancelled;
    State substreamDrained(Substream substream) {
    private final RpcProgress progress;
                  if (hasPotentialHedging(state)
import javax.annotation.CheckForNull;
      } else {

        drainedSubstreams.add(substream);
    /**
        return;
    delayOrExecute(new SendMessageEntry());
    delayOrExecute(new AuthorityEntry());
        if (updated) {
    }
      this.previousAttemptCount = previousAttemptCount;
  @Nullable
      this.lock = lock;
        if (hasPotentialHedging(state)
  private final AtomicInteger inFlightSubStreams = new AtomicInteger();
    State substreamClosed(Substream substream) {
  /** Adds grpc-previous-rpc-attempts in the headers of a retry/hedging RPC. */
      // TODO(zdapeng): avoid using the same lock for both in-bound and out-bound.

                    @Override
      return tokenCount.get() > threshold;

        }
            public void run() {
        }
          }
      // and are still catching up with buffered requests (in other words, still draining) will not

  }
  RetriableStream(
import java.util.concurrent.atomic.AtomicLong;

    public void headersRead(final Metadata headers) {

                  synchronized (scheduledRetryCopy.lock) {
      @Override
    SavedCloseMasterListenerReason(Status status, RpcProgress progress, Metadata metadata) {
import static com.google.common.base.Preconditions.checkArgument;
    @CheckReturnValue
          break;
      }
      }
        safeCloseMasterListener(status, rpcProgress, trailers);
          return;

          .getFlag("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);

      new ArrayList<BufferEntry>(8), Collections.<Substream>emptyList(), null, null, false, false,
              Substream newSubstream = createSubstream(substream.previousAttemptCount + 1,
  private final class Sublistener implements ClientStreamListener {
    this.channelBufferLimit = channelBufferLimit;
      public void runWith(Substream substream) {
    RetriableStream.random = random;
    }
      Status.CANCELLED.withDescription("Stream thrown away because RetriableStream committed");
  /**
        if (savedState.winningSubstream != null && savedState.winningSubstream != substream) {
    }
      boolean passThrough = winningSubstream != null;
                    public void run() {
      if (inFlight < 0) {
              FutureCanceller future = null;



    Collection<Substream> savedDrainedSubstreams;
        } else {
  @Nullable
      }
/** A logical {@link ClientStream} that is retriable. */
import java.util.concurrent.atomic.AtomicInteger;
          buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
      }
  }
      Throttle that = (Throttle) o;
            if (retryPlan.shouldRetry) {
      return;

  }
    if (retryPolicy != null) {
   * For a cancelled winning stream (noop), other stream won't attempt to close master listener.
        boolean updated = tokenCount.compareAndSet(currentCount, Math.min(incremented, maxTokens));
}
                        TimeUnit.NANOSECONDS));
    }
    FutureCanceller(Object lock) {

  @Override
     */
        index = stop;
      }
    substream.stream.cancel(
          // For normal retry, nothing need be done here, will just commit.
    this.channelBufferUsed = channelBufferUsed;
    Throttle(float maxTokens, float tokenRatio) {
          }
    final int hedgingAttemptCount;
    }
     * caller should check it separately. It also updates the throttle. It does not change state.
    }
    drain(substream);
 * You may obtain a copy of the License at
        openSubstreamsInsight.append(substreamInsight);
      boolean isRetryableStatusCode = retryPolicy.retryableStatusCodes.contains(status.getCode());
  @GuardedBy("lock")
          buffer, drainedSubstreams, activeHedges, winningSubstream, true, passThrough,
    @CheckReturnValue
      // TODO(zhangkun83): in this case while other drained substreams have been cancelled in favor

     * Unmodifiable collection of all the active hedging substreams.
    if (state.winningSubstream != null) {
            @Override
                  callExecutor.execute(
      }

      checkState(
          if (isHedging) {

          if (hedgingFuture != null) {
    final int tokenRatio;
      state.buffer.add(new StartEntry());
    Metadata newHeaders = new Metadata();
  }
    // Cancels the current scheduledHedging and reschedules a new one.
    }
 * See the License for the specific language governing permissions and
  @Override

  }
        InsightBuilder substreamInsight = new InsightBuilder();
    // The method is only called for transparent retry.
      substream.stream.start(new Sublistener(substream));
    // state.hedgingAttemptCount is modified only here.

          }
          });

  }
  }
  private final AtomicBoolean noMoreTransparentRetry = new AtomicBoolean();
                } else {

    }
    // The method is only called in Sublistener.closed()

    Runnable onReadyRunnable = null;
  /**
     * The number of tokens starts at maxTokens. The token_count will always be between 0 and
      class CommitTask implements Runnable {

  private final long channelBufferLimit;
  final void sendMessage(final ReqT message) {
                      retryPlan.backoffNanos,
                }
  private long perRpcBufferUsed;
      activeHedges = Collections.unmodifiableCollection(activeHedges);
      if (substream.stream.isReady()) {
                    }
        }
    Substream winningSubstreamToCancel = null;
   *  attributes.
     * long the backoff should be. The decision does not take the commitment status into account, so
    boolean onQualifiedFailureThenCheckIsAboveThreshold() {
      public void runWith(Substream substream) {
              state = state.replaceActiveHedge(substream, newSubstream);

          throttle.onSuccess();

        int currentCount = tokenCount.get();
        activeHedges = Collections.unmodifiableCollection(activeHedges);
      State savedState = state;
      }
        drainedSubstreams = Collections.singletonList(substream);
  }
    State committed(Substream winningSubstream) {
    }
      commitAndRun(substream);
    final Substream substream;
      } else { // the winningSubstream will be cancelled while draining
          return false;
      synchronized (lock) {
            backoffNanos = intervalWithJitter(nextBackoffIntervalNanos);
          noMoreTransparentRetry.set(true);
  @GuardedBy("lock")
      Metadata.Key.of("grpc-retry-pushback-ms", Metadata.ASCII_STRING_MARSHALLER);
  public final void start(ClientStreamListener listener) {
     * 1000 times the tokenRatio field of the retryThrottling policy in service config.
        return new State(
   */
  @Override
              if (future != null) {

          buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
      Collection<Substream> drainedSubstreams;
  private interface BufferEntry {
    }
      if (newSubstream == null) {
            });

      }
      InsightBuilder substreamInsight = new InsightBuilder();
          !passThrough || winningSubstream != null,
      }
        metadata);
 * you may not use this file except in compliance with the License.
            substream.bufferLimitExceeded = true;
      if (state.winningSubstream == substream) {
  @Override
    @CheckReturnValue
    }

      @Override
    synchronized (lock) {
  }
  }

      }
  private final MethodDescriptor<ReqT, ?> method;
  @Nullable

              @Override

      } else {
    }
      return future;
              }
          nextBackoffIntervalNanos = retryPolicy.initialBackoffNanos;
        substream.stream.halfClose();

    checkArgument(

              public void run() {
 * distributed under the License is distributed on an "AS IS" BASIS,

          perRpcBufferUsed = bufferNeeded;

              true, false);

    }
  private static final class HedgingPlan {
              if (!isClosed) {
      futureToBeCancelled = scheduledHedging.markCancelled();
    public void closed(
      activeHedges = Collections.unmodifiableCollection(activeHedges);

        listenerSerializeExecutor.execute(
              public void run() {
  private static final Status CANCELLED_BECAUSE_COMMITTED =
    HedgingRunnable(FutureCanceller scheduledHedging) {
  private void freezeHedging() {
              // Although this operation is not done atomically with
        substream.stream.setFullStreamDecompression(fullStreamDecompression);
                isClosed = true;

  public void appendTimeoutInsight(InsightBuilder insight) {
    State freezeHedging() {
    /** Committed and the winning substream drained. */
import static com.google.common.base.Preconditions.checkState;
            public void run() {

    /** Replays the buffer entry with the given stream. */
   * schedules tasks before master listener closes, which is protected by the inFlightSubStreams
  // only called when isHedging is true
      if (substream.closed) {
          this.future = future;
    return state.winningSubstream == null
  public final void writeMessage(InputStream message) {
      }
      checkState(winningSubstream == null, "already committed");
      }
          savedState.winningSubstream != null, "Headers should be received prior to messages.");


  private void commitAndRun(Substream winningSubstream) {
    future.setFuture(scheduledExecutorService.schedule(
                retryPolicy.maxBackoffNanos);

    }
    boolean streamStarted = false;
    Future<?> markCancelled() {
        final Status status, final RpcProgress rpcProgress, final Metadata trailers) {
    /**
        int decremented = currentCount - (1 * THREE_DECIMAL_PLACES_SCALE_UP);
  /** Must be held when updating state, accessing state.buffer, or certain substream attributes. */
    }
      // Start stream so inFlightSubStreams is decremented in Sublistener.closed()

  }
              substream.stream.cancel(CANCELLED_BECAUSE_COMMITTED);
                // else, no activeHedges, no new hedges possible, try to commit

  @Override
            }
  }
  }
        commitAndRun(substream);
            }
            ? 0.4 * random.nextDouble() + 0.8 : random.nextDouble();
  }
      new UncaughtExceptionHandler() {

  /**
  }
        }
                TimeUnit.NANOSECONDS));
        boolean passThrough,
        cancellationStatus = reason;
  @GuardedBy("lock")
                // Start stream so inFlightSubStreams is decremented in Sublistener.closed()
    final boolean cancelled;
        scheduledRetry = null;
    newHeaders.merge(originalHeaders);
      @Override
      return cancelled;
import io.grpc.SynchronizationContext;

  @Override
    @Nullable
    }
        retryFuture = null;
    if (savedState.passThrough) {


    final boolean passThrough;



              // Once hasPotentialHedging(state) is false, it will always be false, and then
    public void onReady() {
  private final boolean isHedging;
          pushbackMillis = Integer.valueOf(pushbackStr);
     *
    }

        scheduledHedging = null;
        int stop = Math.min(index + chunk, savedState.buffer.size());
        if (!isFatal || (pushbackMillis != null && pushbackMillis < 0)) {
      public void runWith(Substream substream) {
  }
      return pushbackMillis;
    boolean isCancelled() {
    noopSubstream.stream = new NoopClientStream();
              // #(state.activeHedges) will be decreasing. This guarantees that even there may be
                  }
                return;

                      scheduledRetryCopy.markCancelled();
  @Override
                          savedCloseMasterListenerReason.progress,
   * absolutely no potential hedge. At least one of the hedges will observe a false return value
import static com.google.common.base.Preconditions.checkNotNull;
                    }
            return;
    }
    public boolean equals(Object o) {

      }
    void runWith(Substream substream);
   * decorative. That is because:
    @GuardedBy("lock")
     * "active" at the moment as long as it is in this collection.
                      && (throttle == null || throttle.isAboveThreshold())) {

  @VisibleForTesting
              }
      @Override
      false, 0);
      if (throttle != null) {
import io.grpc.Deadline;
    delayOrExecute(new RequestEntry());
      }
      @Override
            if (retryFuture != null) {
        }
      }
        state = state.addActiveHedge(substream);
      return;
    State savedState = state;
      boolean isFatal = !hedgingPolicy.nonFatalStatusCodes.contains(status.getCode());
      Collection<Substream> activeHedges;
  public void optimizeForDirectExecutor() {
        substream.stream.setDeadline(deadline);
      }
     * maxTokens.

      return new State(
          new Runnable() {

      }
              pushbackHedging(hedgingPlan.hedgingPushbackMillis);

          break;


              isClosed = true;
      // FIXME(#7089): hedging case is broken.
      substream.closed = true;

    this.headers = headers;
            @Override
        substream.stream.setMaxOutboundMessageSize(maxSize);
      return Objects.hashCode(maxTokens, tokenRatio);
    if (currentState.winningSubstream != null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

              if (hedgingPlan.isHedgeable) {
      Executor callExecutor, ScheduledExecutorService scheduledExecutorService,
      }
      bufferEntry.runWith(substream);
  public final void flush() {
      }
      long backoffNanos = 0L;
      this.shouldRetry = shouldRetry;

      }

        return;
          }
                if (hasPotentialHedging(state) || !state.activeHedges.isEmpty()) {
    }
        activeHedges = new ArrayList<>(this.activeHedges);
import java.util.concurrent.atomic.AtomicBoolean;
        drainedSubstreams = Collections.emptyList();
      // hasPotentialHedging must be true
          break;
      this.hedgingAttemptCount = hedgingAttemptCount;
   * Used for retry throttling.

      return new State(
import io.grpc.Metadata;
      }
          break;
    // GuardedBy RetriableStream.lock

          isThrottled = !throttle.onQualifiedFailureThenCheckIsAboveThreshold();
  /**
        try {
      // change.
    }
      checkState(!hedgingFrozen, "hedging frozen");

  private static final class Substream {
          if (newSubstream == null) {
    @Override
      state = state.committed(winningSubstream);
        retryFuture = scheduledRetry.markCancelled();
   * transports.(issues/10314)
  private void drain(Substream substream) {
          postCommitTask = commit(substream);
  public final void setCompressor(final Compressor compressor) {
    if (substream == null) {
      } // else no retry
    class HalfCloseEntry implements BufferEntry {
        substream.stream.setMessageCompression(enable);
      if (this == o) {
      this.status = status;
          };
      if (state.winningSubstream == null) {
        substream.stream.setCompressor(compressor);
      if (this.drainedSubstreams.contains(substream)) {
      List<BufferEntry> buffer = this.buffer;
      @Override
          pushbackMillis = -1;
        Collection<Substream> drainedSubstreams = new ArrayList<>(this.drainedSubstreams);
    public void run() {
    if (inFlightSubStreams.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
        if (index == savedState.buffer.size()) { // I'm drained
      tokenCount.set(this.maxTokens);
    @VisibleForTesting

  }
   * <p>Note that local-only transparent retries are unlimited.
   */
import java.lang.Thread.UncaughtExceptionHandler;
      }
              }
      if (!isReady()) {
  static final class ChannelBufferMeter {
        return;
        } else {
    if (delayMillis == null) {
        && !state.hedgingFrozen;

          // transparent retry
     * Half of {@code maxTokens}.
      if (pushbackStr != null) {
            public void run() {
        @Override
      }
    class FlushEntry implements BufferEntry {


        activeHedges = Collections.singleton(substream);
    }
      // It's safe to read state.hedgingAttemptCount here.
    // GuardedBy RetriableStream.lock
     * Unmodifiable collection of all the open substreams that are drained. Singleton once
 *
  public final void setDecompressorRegistry(final DecompressorRegistry decompressorRegistry) {
    for (Substream substream : savedDrainedSubstreams) {


    FutureCanceller future;
        headers.discardAll(GRPC_PREVIOUS_RPC_ATTEMPTS);

                  } else {
    masterListener = listener;
      return new State(
      }
    }
    State addActiveHedge(Substream substream) {
              assert savedCloseMasterListenerReason != null;
     * atomically. Qualified failure is a failure with a retryable or non-fatal status code or with
  @Nullable
        if (bufferNeeded <= perRpcBufferUsed) {
      }
      this.cancelled = cancelled;
            winningSubstream == substream, "Another RPC attempt has already committed");
      }
   * Whether there is any potential hedge at the moment. A false return value implies there is

      // be indistinguishable from the case where those streams are to be created a little late due
      }
  private final Executor callExecutor;
        activeHedges.add(substream);
      this.passThrough = passThrough;
          return decremented > threshold;
  /**


    synchronized (lock) {

        }
import com.google.errorprone.annotations.concurrent.GuardedBy;
      activeHedges.remove(substream);
      Metadata headers, ClientStreamTracer.Factory tracerFactory, int previousAttempts,
                    if (scheduledRetryCopy.isCancelled()) {
                  state = state.addActiveHedge(newSubstream);

      int hedgingAttemptCount = this.hedgingAttemptCount + 1;


    }
          long savedChannelBufferUsed =
        if (currentCount == maxTokens) {

        if (updated) {
  }
    final int maxTokens;
      insight.appendKeyValue("committed", substreamInsight);
  }

    final Object lock;
      }
      @Override
              if (cancelled) {
      futureToBeCancelled.cancel(false);
        if (state.winningSubstream == substream) {


    Metadata newHeaders = updateHeaders(headers, previousAttemptCount);
              scheduledRetryCopy.setFuture(
    private RetryPlan makeRetryDecision(Status status, Metadata trailer) {
        if (savedState.cancelled) {
     * 1000 times the maxTokens field of the retryThrottling policy in service config.
        substream.stream.flush();
          checkNotNull(drainedSubstreams, "drainedSubstreams");
  }
            new Runnable() {
     */
    Substream(int previousAttemptCount) {
      @Nullable Throttle throttle) {
          return;
      cancel(shutdownStatus);
              || (drainedSubstreams.size() == 0 && winningSubstream.closed),
              class RetryBackoffRunnable implements Runnable {
  private final ScheduledExecutorService scheduledExecutorService;
        substream.stream.writeMessage(method.streamRequest(message));
     * <p>A substream even with the attribute substream.closed being true may be considered still
 */
    @CheckReturnValue
  }
    }
      if (retryWasScheduled) {
    }
    long bufferNeeded;
  /**
  }
    this.scheduledExecutorService = scheduledExecutorService;
      insight.appendKeyValue("open", openSubstreamsInsight);
      }
    final FutureCanceller scheduledHedgingRef;
    }
                  cancelled = true;
      return;
  @VisibleForTesting

  @SuppressWarnings("GuardedBy")  // TODO(b/145386688) this.lock==ScheduledCancellor.lock so ok
        }
  @Override
    @Nullable final List<BufferEntry> buffer;
      for (BufferEntry bufferEntry : list) {
    final long backoffNanos;

    }

                          drain(newSubstream);
      if (scheduledHedging == null) {
        int hedgingAttemptCount) {
      return bufferUsed.addAndGet(newBytesUsed);
                                    boolean isHedgedStream) {
    }
          break;
            }
      savedDrainedSubstreams = state.drainedSubstreams;
            }
    if (delayMillis < 0) {
          onReadyRunnable = new Runnable() {
      return;

    for (Substream substream : state.drainedSubstreams) {
      this.buffer = buffer;
    void setFuture(Future<?> future) {
    }
    /** The given substream is closed. */
          });
          backoffNanos = TimeUnit.MILLISECONDS.toNanos(pushbackMillis);

import io.grpc.internal.ClientStreamListener.RpcProgress;
    @CheckForNull // Must cancel the returned future if not null.
              drain(newSubstream);
        if (!wasCancelled) {
  /**
          !passThrough
        substream.stream.request(numMessages);
    final Collection<Substream> drainedSubstreams;
      @Override
    return Attributes.EMPTY;
    synchronized (lock) {
        drainedSubstreams = new ArrayList<>(this.drainedSubstreams);
      checkState(this.winningSubstream == null, "Already committed");
  }
                        new HedgingRunnable(future),
    }
 * limitations under the License.
   */
      }
  }
  public final void request(final int numMessages) {
   * InputStream for buffering.
    }
  class BufferSizeTracer extends ClientStreamTracer {
            freezeHedging();
        }
import java.util.concurrent.Future;
              }
    State removeActiveHedge(Substream substream) {
            shouldRetry = true;
      public void runWith(Substream substream) {
          }
        boolean hedgingFrozen,
    this.retryPolicy = retryPolicy;
      public void runWith(Substream substream) {

      public void runWith(Substream substream) {
   * callExecutor scheduling happens-before that.
  abstract ClientStream newSubstream(


    private HedgingPlan makeHedgingDecision(Status status, Metadata trailer) {

              // nor do the commitment decision making threads affect itself.
  @GuardedBy("lock")
    // Need to hold a ref to the FutureCanceller in case RetriableStrea.scheduledHedging is renewed
        pushbackMillis = 0; // We want the retry after a nonfatal error to be immediate
    final boolean isHedgeable;
      } else {
              }
    Substream substream = createSubstream(0, false, false);
  }
      }

      activeHedges.add(newOne);
      insight.appendKeyValue("closed", closedSubstreamsInsight);
          list = new ArrayList<>(savedState.buffer.subList(index, stop));




        if (bufferEntry instanceof RetriableStream.StartEntry) {
          }
                    savedCloseMasterListenerReason.metadata);
 *
                  });
import java.util.Random;
        }
    }
  }
              retryFuture.cancel(false);
    /**
          buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
              // The check state.winningSubstream == null, checking if is not already committed, is
  private final Executor listenerSerializeExecutor = new SynchronizationContext(
/*
    State savedState = state;
      if (inFlightSubStreams.decrementAndGet() == Integer.MIN_VALUE) {
        }
              }
              }
  }
    }
    }
              channelBufferUsed.addAndGet(bufferNeeded - perRpcBufferUsed);
      @Nullable RetryPolicy retryPolicy, @Nullable HedgingPolicy hedgingPolicy,
    if (futureToBeCancelled != null) {
  @VisibleForTesting
      synchronized (lock) {
                @Override
    if (!streamStarted) {
        return;
          hedgingFrozen, hedgingAttemptCount);

  @Override
      }

      if (scheduledHedgingRef != null) {
    final boolean shouldRetry;
                        hedgingPolicy.hedgingDelayNanos,

     */
              // noMoreTransparentRetry.compareAndSet(false, true), it does not change the size() of
      this.tokenRatio = (int) (tokenRatio * THREE_DECIMAL_PLACES_SCALE_UP);
      if (hedgingFrozen) {
      return new RetryPlan(shouldRetry, backoffNanos);
          safeCloseMasterListener(tooManyTransparentRetries, rpcProgress, trailers);
      this.winningSubstream = winningSubstream;
    } while (!inFlightSubStreams.compareAndSet(inFlight, inFlight + 1));
    if (previousAttemptCount > 0) {
    final int previousAttemptCount;
                new HedgingRunnable(scheduledHedgingRef),
      this.substream = substream;
          list.clear();
  }
  private void delayOrExecute(BufferEntry bufferEntry) {
      public void runWith(Substream substream) {
      @Override
      synchronized (lock) {
            }
            }
      listenerSerializeExecutor.execute(
                && noMoreTransparentRetry.compareAndSet(false, true))) {
        state = state.substreamDrained(noopSubstream);
      if (throttle != null) {
  public final boolean isReady() {
    }
      Collection<Substream> drainedSubstreams;
          });
      this.activeHedges = activeHedges;
    @CheckReturnValue
                @SuppressWarnings("FutureReturnValueIgnored")

  private FutureCanceller scheduledRetry;
      List<BufferEntry> buffer = this.buffer;

      inFlight = inFlightSubStreams.get();
  // This field would not be necessary if there is no channel buffer limit.
  }
        }
            public void run() {

   */
  private void pushbackHedging(@Nullable Integer delayMillis) {
        int incremented = currentCount + tokenRatio;
      if (state.winningSubstream != null) {
                hedgingPolicy.hedgingDelayNanos,
        return this;
      return new State(
        hedgingFuture = scheduledHedging.markCancelled();
                      new Runnable() {
        boolean cancelled,
     * for retry, and we need to increment {@code substream.bufferNeeded}.
    }
      }
      this.isHedgeable = isHedgeable;
    this.hedgingPolicy = hedgingPolicy;
import java.util.concurrent.TimeUnit;
  }

        substream.stream.setAuthority(authority);
      @Override
  @VisibleForTesting
  private SavedCloseMasterListenerReason savedCloseMasterListenerReason;
        // not happen. The code needs to be fixed and this removed. See #9340.
    delayOrExecute(new MaxOutboundMessageSizeEntry());
  private final InsightBuilder closedSubstreamsInsight = new InsightBuilder();
          buffer, drainedSubstreams, activeHedges, winningSubstream, cancelled, passThrough,
   *  the Channel. There should be a single instance of it for each channel.
  }
        buffer = null;
              synchronized (lock) {
  private static final class RetryPlan {
            public void run() {

      while (true) {
   * For a successful winning stream, other streams won't attempt to close master listener.
import javax.annotation.Nullable;
        // flushes (or half close), but retry appears to have a code path that the flushes may
          streamStarted = true;
   * This method should be called only in subListener callbacks. This guarantees callExecutor
    }
                      return;
              } // else, isHedgeable is false, try to commit

import java.util.ArrayList;
        }
        } else if (pushbackMillis >= 0) {
     * A message is sent to the wire, so its reference would be released if no retry or

        drainedSubstreams = Collections.unmodifiableCollection(drainedSubstreams);
      synchronized (lock) {
            @Override
  @Override
  public final void setMaxOutboundMessageSize(final int maxSize) {
      final Future<?> retryFuture;
        bufferEntry.runWith(substream);
    if (savedState.passThrough) {
    Future<?> future;
  private ClientStreamListener masterListener;
    }
        assert savedCloseMasterListenerReason != null;
import java.util.List;
                    scheduledHedging = null;
              @Override
                  false, false);
        if (substream.bufferLimitExceeded) {

   */
      if (!isFatal && !isThrottled && !status.isOk()
    }
    // Each buffer size tracer is dedicated to one specific substream.
        "Should not provide both retryPolicy and hedgingPolicy");
    return (long) (intervalNanos * inverseJitterFactor);


            }
    if (isHedging) {
      checkState(!passThrough || buffer == null, "passThrough should imply buffer is null");
                      });
  }
              }
      activeHedges.remove(oldOne);
    @Override
      if (savedState.winningSubstream != substream) {
        if (rpcProgress == RpcProgress.MISCARRIED
    class RequestEntry implements BufferEntry {
        } // else no retry
     * Counts down the token on qualified failure and checks if it is above the threshold
                    } else {
  /**
   * Runs pre-start tasks. Returns the Status of shutdown if the channel is shutdown.
    /** Not required to set to true when cancelled, but can short-circuit the draining process. */

  public final void setFullStreamDecompression(final boolean fullStreamDecompression) {
      freezeHedging();
            scheduledExecutorService.schedule(
        }
 * Licensed under the Apache License, Version 2.0 (the "License");


            if (substream != winningSubstream) {
      } else {
    @Override
        if (list == null) {
        }
      runnable.run();

    class MaxInboundMessageSizeEntry implements BufferEntry {
  static final Metadata.Key<String> GRPC_PREVIOUS_RPC_ATTEMPTS =
        savedState = state;
    final ClientStreamTracer bufferSizeTracer = new BufferSizeTracer(sub);
