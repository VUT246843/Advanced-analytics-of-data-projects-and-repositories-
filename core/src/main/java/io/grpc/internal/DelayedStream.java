import io.grpc.Attributes;
      // If realStream != null, then either setStream() or cancel() has been called.
      internalStart(savedListener);
        }

    @Override
      }
/*

  }
        }
        error = reason;
    } else {
      return Attributes.EMPTY;

      List<Runnable> toRun = new ArrayList<>();
    synchronized (this) {
  private void drainPendingCalls() {
    } else {
      return realStream.isReady();
    preStartPendingCalls.add(new Runnable() {
      realStream.request(numMessages);
      delayOrExecute(new Runnable() {

  public void request(final int numMessages) {
    });
  @GuardedBy("this")
  public void setCompressor(final Compressor compressor) {
  }
      public void run() {
   * #listener}.
      this.listener = listener;
import io.grpc.Deadline;
import java.util.ArrayList;
        @Override
    } else {

import io.grpc.Status;
import static com.google.common.base.Preconditions.checkState;
    }
   * should not be held when calling this method.
   */
          List<Runnable> tmp = toRun;
    preStartPendingCalls.add(new Runnable() {

  }
    streamSetTimeNanos = System.nanoTime();
    checkState(listener != null, "May only be called after start");
  public boolean isReady() {
        });
    assert realStream != null;
    if (savedListener == null) {
import io.grpc.Compressor;
      if (realStream != null) {
        realStream.setAuthority(authority);

      if (!passThrough) {
  private volatile boolean passThrough;
  private List<Runnable> preStartPendingCalls = new ArrayList<>();
    @GuardedBy("this")
  @Override
      runnable.run();
        }
          public void run() {
    @Override
      return null;
      realStream.setMessageCompression(enable);
      @Override
    for (Runnable runnable : preStartPendingCalls) {
          pendingCalls = null;
  private long startTimeNanos;
      });
  }
            realListener.messagesAvailable(producer);
      }
    ClientStreamListener savedListener;
          pendingCallbacks = tmp;
  public void setDecompressorRegistry(final DecompressorRegistry decompressorRegistry) {
    DelayedStreamListener delayedListener = null;
            realStream.setFullStreamDecompression(fullStreamDecompression);
  public void writeMessage(final InputStream message) {
   * Called to transition {@code passThrough} to {@code true}. This method is not safe to be called
  public void setMessageCompression(final boolean enable) {
          // added after we drop the lock. So we will have to re-check pendingCallbacks.
        realStream.halfClose();
      }
        });
    checkState(listener == null, "May only be called before start");

        }
      }
      if (listener == null) {
 * DelayedStream} may be internally altered by different threads, thus internal synchronization is
        passThrough = true;
  @Override
            break;
          @Override
  private ClientStream realStream;
          @Override
    checkState(listener != null, "May only be called after start");
    if (delayedListener != null) {
        }
        public void run() {
      if (!savedPassThrough) {
 * limitations under the License.
 */
  }
      delayOrExecute(new Runnable() {
      @Override
  final Runnable setStream(ClientStream stream) {
    });

   * Transfers all pending and future requests and mutations to the given stream. Method will return
      }
      savedListener = listener;
      synchronized (this) {
  }
 *
    } else {
  private void internalStart(ClientStreamListener listener) {
      savedRealStream = realStream;

    }
  // When this method returns, passThrough is guaranteed to be true
    }
      delayOrExecute(new Runnable() {
      // Note that listener is a DelayedStreamListener
import com.google.errorprone.annotations.concurrent.GuardedBy;
    }
      @Override
    checkState(listener == null, "May only be called before start");
    if (passThrough) {

          }
   * multiple times; the caller must ensure it will only be called once, ever. {@code this} lock
   * <p>Note that this method is no more thread-safe than {@code runnable}. It is thread-safe if and

        List<Runnable> tmp = toRun;
    checkState(listener != null, "May only be called after start");
    preStartPendingCalls.add(new Runnable() {
    checkState(listener == null, "May only be called before start");

      };
  }
      }

        }
    checkState(listener != null, "May only be called after start");
  protected void onEarlyCancellation(Status reason) {
  @Override
/**
    }
          }
  }
  /**
 */
      onEarlyCancellation(reason);
    checkNotNull(authority, "authority");
    ClientStream savedRealStream;
import com.google.common.annotations.VisibleForTesting;
      synchronized (this) {
    checkNotNull(reason, "reason");
  public Attributes getAttributes() {
    checkState(listener == null, "May only be called before start");
          realListener.closed(status, rpcProgress, trailers);

    if (savedPassThrough) {

    private volatile boolean passThrough;

      } else {
        realStream.setDeadline(deadline);
      }
      }
    public void headersRead(final Metadata headers) {
        setRealStream(NoopClientStream.INSTANCE);
      });
      }

import io.grpc.internal.ClientStreamListener.RpcProgress;
      }
      @Override
  @Override
    if (passThrough) {
      delayedListener.drainPendingCallbacks();

      }
  /**
import io.grpc.Metadata;
  @Override
 * A stream that queues requests before the transport is available, and delegates to a real stream
  @Override
            bufferContext + "_delay", "" + (System.nanoTime() - startTimeNanos) + "ns");
   */
        realStream.setDecompressorRegistry(decompressorRegistry);
    realStream.start(listener);
    if (passThrough) {
   * order, but also used if an error occurs before {@code realStream} is set.
          // can't set passThrough=true until we run all pendingCallbacks, but new Runnables may be
 * you may not use this file except in compliance with the License.
   * this method if {@code passThrough == true}.
    delayOrExecute(new Runnable() {
        delegateToRealStream = false;
   * Non-{@code null} iff start has been called. Used to assert methods are called in appropriate
  private long streamSetTimeNanos;
  public void optimizeForDirectExecutor() {
    }
  // be true
  }
    }
    }
    }

          if (pendingCallbacks.isEmpty()) {
          passThrough = true;
    checkState(listener != null, "May only be called after start");

  }
  @Override
    checkState(this.realStream == null, "realStream already set to %s", this.realStream);
      toRun.clear();
  /** Must hold {@code this} lock when setting. */
   */
      if (savedListener == null) {
  @GuardedBy("this")
    }
 * Copyright 2015 The gRPC Authors
 * <p>{@code ClientStream} itself doesn't require thread-safety. However, the state of {@code
        }
          realStream.flush();
        }
  /**
        }
      listener.closed(savedError, RpcProgress.PROCESSED, new Metadata());
      }
    }
    this.bufferContext = checkNotNull(bufferContext, "bufferContext");
  public void halfClose() {
  public void start(ClientStreamListener listener) {
 * Licensed under the Apache License, Version 2.0 (the "License");
        pendingCalls = null;
      });
      return new Runnable() {
   */
        public void run() {
  }
import static com.google.common.base.Preconditions.checkNotNull;
    preStartPendingCalls.add(
    checkState(listener != null, "May only be called after start");
  }

    }
  @Override
      return savedRealStream.getAttributes();
      public void run() {
      if (realStream == null) {

  public void setFullStreamDecompression(final boolean fullStreamDecompression) {
        public void run() {
 * necessary.
  @Override
  }
    } else {
  }
          realListener.headersRead(headers);
  @VisibleForTesting
        realListener.messagesAvailable(producer);
  @Override
    preStartPendingCalls.add(new Runnable() {
    preStartPendingCalls = null;
          realStream.setMessageCompression(enable);
      savedError = error;
      // If error != null, then cancel() has been called and was unable to close the listener
        if (!passThrough) {
    }


 *
  private DelayedStreamListener delayedListener;
   */
    preStartPendingCalls.add(new Runnable() {
        insight.appendKeyValue(
      while (true) {
      delayOrExecute(new Runnable() {
      delayOrExecute(new Runnable() {
    private final ClientStreamListener realListener;
  public void flush() {
        toRun = pendingCalls;
      delayOrExecute(new Runnable() {
      this.realListener = listener;
        public void run() {

    });
    } else {
    boolean delegateToRealStream = true;
      });
        delayOrExecute(new Runnable() {
          // Avoid calling listener while lock is held to prevent deadlocks.
        public void run() {
    private void delayOrExecute(Runnable runnable) {
   * The Runnable may take a while to execute.
          break;
    }
    checkNotNull(compressor, "compressor");
        final Status status, final RpcProgress rpcProgress,
    }
  }
    @Override
        delayOrExecute(new Runnable() {
  }
        return;
  @Override
          drainPendingCalls();
        realStream.optimizeForDirectExecutor();
      listener.closed(reason, RpcProgress.PROCESSED, new Metadata());
    }
   */
    public void messagesAvailable(final MessageProducer producer) {
      if (passThrough) {
      @Override
      delayOrExecute(new Runnable() {
   *
  @GuardedBy("this")
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.realStream = realStream;
    } else {
    checkNotNull(listener, "listener");
        // Must not call transport while lock is held to prevent deadlocks.
      }
        }
  private final String bufferContext;
   *
    if (savedRealStream != null) {
        public void run() {
      setRealStream(checkNotNull(stream, "stream"));
package io.grpc.internal;
      } else {
}
        for (Runnable runnable : toRun) {
  // When this method returns, start() has been called on realStream or passThrough is guaranteed to
      public void run() {

  /**
        final Metadata trailers) {
    public DelayedStreamListener(ClientStreamListener listener) {
import com.google.errorprone.annotations.CheckReturnValue;
  /**
  }
    if (passThrough) {
          realStream.cancel(reason);
      drainPendingCalls();
        realStream.setMaxOutboundMessageSize(maxSize);
        @Override
      public void run() {

      @Override
        runnable.run();
   * Starts stream without synchronization. {@code listener} should be same instance as {@link
      startTimeNanos = System.nanoTime();
          toRun = pendingCallbacks;
      @Override
   * stream is delayed by (e.g., "connecting", "call_credentials").
  public DelayedStream(String bufferContext) {
        realStream.setCompressor(compressor);
import java.util.List;
          return;
  @GuardedBy("this")
    return realStream;
        }
    assert !passThrough;
        @Override
        return null;
 *     http://www.apache.org/licenses/LICENSE-2.0
        insight.append("was_still_waiting");
   * quickly, but if the returned Runnable is non-null it must be called to complete the process.
    }
      realStream.writeMessage(message);
        new Runnable() {
    if (delegateToRealStream) {
  ClientStream getRealStream() {
  }
    });
          realStream.writeMessage(message);
      if (passThrough) {
    checkState(listener == null, "May only be called before start");
  }
    public void onReady() {
  }
    private List<Runnable> pendingCallbacks = new ArrayList<>();
    checkState(listener == null, "May only be called before start");
            realListener.onReady();
    }
      }

      public void run() {
            pendingCallbacks = null;
    boolean savedPassThrough;
  public void cancel(final Status reason) {
  }
    checkState(listener == null, "May only be called before start");
        @Override
    }
        realStream.appendTimeoutInsight(insight);
      });
        @Override


    preStartPendingCalls.add(new Runnable() {
          // Since there were pendingCallbacks, we need to process them. To maintain ordering we
          // TODO(ejona): exception handling
        // TODO(ejona): exception handling
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      runnable.run();
   * only if {@code runnable} is thread-safe.
        toRun.clear();
        pendingCalls.add(runnable);

          delayedListener = this.delayedListener;
    }
    checkNotNull(message, "message");
          }
        // passThrough=true until we run all pendingCalls, but new Runnables may be added after we
  @Override
          @Override
      savedPassThrough = passThrough;
          runnable.run();
      public void run() {
    });
 * Unless required by applicable law or agreed to in writing, software
    synchronized (this) {
      });
    synchronized (this) {
    preStartPendingCalls.add(new Runnable() {
      }
  @Override
  // No need to synchronize; start() synchronization provides a happens-before
      });
        realListener.onReady();
  @CheckReturnValue
  @Override
      public void run() {
        if (pendingCalls.isEmpty()) {
    checkNotNull(decompressorRegistry, "decompressorRegistry");
  @Override

      internalStart(listener);
  public void setMaxOutboundMessageSize(final int maxSize) {
        pendingCalls = tmp;

        assert pendingCalls.isEmpty();
  }
  /** {@code true} once realStream is valid and all pending calls have been drained. */
    }
          public void run() {
      }
        public void run() {
  @Override
class DelayedStream implements ClientStream {
    }
  private void delayOrExecute(Runnable runnable) {
   * <p>No-op if either this method or {@link #cancel} have already been called.
  }
        // drop the lock. So we will have to re-check pendingCalls.
 * implementation when the transport is available.
    checkState(listener != null, "May only be called after start");
 *
        listener = delayedListener = new DelayedStreamListener(listener);

    checkState(this.listener == null, "already started");
          }
      realStream.flush();

          public void run() {
    synchronized (this) {
      } else {
  private Status error;
    @Override
    }
      }
    if (passThrough) {
            bufferContext + "_delay", "" + (streamSetTimeNanos - startTimeNanos) + "ns");
        return;
  public void appendTimeoutInsight(InsightBuilder insight) {
        synchronized (this) {
  private List<Runnable> pendingCalls = new ArrayList<>();
    });
      }
    });
    while (true) {
        realStream.setMaxInboundMessageSize(maxSize);
      }
        insight.appendKeyValue(
            passThrough = true;
        // Since there were pendingCalls, we need to process them. To maintain ordering we can't set
 * See the License for the specific language governing permissions and

 *
  public void setAuthority(final String authority) {
        @Override
      for (Runnable runnable : toRun) {
    public void closed(
  @GuardedBy("this")
    if (savedError != null) {
    Status savedError;
   * Create a delayed stream with debug context {@code bufferContext}. The context is what this
  private static class DelayedStreamListener implements ClientStreamListener {
    List<Runnable> toRun = new ArrayList<>();
  private ClientStreamListener listener;
  @Override
   * Enqueue the runnable or execute it now. Call sites that may be called many times may want avoid
  }

      return;
      assert !passThrough;
  private void setRealStream(ClientStream realStream) {
        });
    } else {
    });
      public void run() {
  public void setMaxInboundMessageSize(final int maxSize) {

        }
        @Override
import io.grpc.DecompressorRegistry;
    }
  public void setDeadline(final Deadline deadline) {
      return false;
    }
  }
  }
 * You may obtain a copy of the License at
          pendingCallbacks.add(runnable);
        @Override
          realStream.request(numMessages);
        public void run() {
    public void drainPendingCallbacks() {
      }
    } // else internalStart() will be called by setStream
      if (realStream != null) {
  /**
    runnable.run();

import java.io.InputStream;
      }
  @Override
      // If realStream != null, then either setStream() or cancel() has been called
    synchronized (this) {
  @GuardedBy("this")
    synchronized (this) {
      @Override
