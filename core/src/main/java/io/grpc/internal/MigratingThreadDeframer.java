
package io.grpc.internal;
          if (op == null) {
          }
        InputStream is = appListener.messageReadQueuePoll();
        if (currentThreadIsTransportThread) {
  public void setMaxInboundMessageSize(int messageSize) {
        } else {
          }
import java.io.InputStream;
            @Override public void run() {
 *
      MessageDeframer.Listener listener,
  private boolean messageProducerEnqueued;
 * efficient at that moment.
    class RequestAgainOp implements Op {
    runWhereAppropriate(new RequestAgainOp());

        if (isDeframerOnTransportThread) {
      }
  }
                PerfMark.linkIn(link);
    @Override

    this.deframer = deframer;
            appListener.deframeFailed(t);

    void run(boolean isDeframerOnTransportThread);
      if (!alreadyEnqueued) {
          if (isDeframerOnTransportThread) {

        } catch (Throwable t) {
      @Override public void close() {
  @Override
          op = opQueue.poll();
  @Override
          });
        deframer.close();

    return runWhereAppropriate(op, true);
      }
          });
  public void close() {
    }
  private final Object lock = new Object();
      if (!deframerOnTransportThreadCopy) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
    this.transportListener =
            messageProducerEnqueued = false;
    synchronized (lock) {
    runWhereAppropriate(new DeframeOp());
  public void setDecompressor(Decompressor decompressor) {
        }
  private interface Op {
                // Since processing continues from transport thread while this runnable was
          // State changed. Go back and try again
 * Copyright 2019 The gRPC Authors
        synchronized (lock) {

      setDelegate(delegate);
  private final MessageDeframer.Listener transportListener;
 */
            return;
  public void setFullStreamDecompressor(GzipInflatingBuffer fullStreamDecompressor) {
    }
 * You may obtain a copy of the License at
        op.run(/*isDeframerOnTransportThread=*/false);
        data.close();
      return true;
        }
            }
          synchronized (lock) {
      @Override public void run(boolean isDeframerOnTransportThread) {
   * deframerOnTransportThread=false.
          try (TaskCloseable ignore =


        if (!deframer.hasPendingDeliveries()) {
              migratingListener.setDelegate(transportListener);
            deframer.deframe(data);
      this.delegate = checkNotNull(delegate, "delegate");
      ApplicationThreadDeframerListener.TransportExecutor transportExecutor,
  public void request(final int numMessages) {
  }
          return is;
          return;
      }

          deframer.close(); // unrecoverable state
  private final ApplicationThreadDeframerListener appListener;
          // We may not be currently on the transport thread, so jump over to it and then do the
      }
          deframer.request(numMessages);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.appListener = new ApplicationThreadDeframerListener(transportListener, transportExecutor);
  @GuardedBy("lock")
            @Override public void run() {
          }
  }

    private MessageDeframer.Listener delegate;
          // necessary processing
              }
      alreadyEnqueued = messageProducerEnqueued;
    this.transportExecutor = checkNotNull(transportExecutor, "transportExecutor");
          final Link link = PerfMark.linkOut();
 *
              }
 * limitations under the License.

    }
        }
  private final MessageDeframer deframer;
  }
  @Override
        }

      while (true) {
  private boolean deframerOnTransportThread;
          try {
      }
        messageProducerEnqueued = true;
      op.run(/*isDeframerOnTransportThread=*/true);
          appListener.deframeFailed(t);
        } catch (Throwable t) {

import io.perfmark.PerfMark;
    class CloseOp implements Op {
    boolean alreadyEnqueued;
            return null;

              PerfMark.event("MigratingThreadDeframer.deframerOnTransportThread");
    } else {
      @Override public void run(boolean isDeframerOnTransportThread) {
        }
      @Override public void run(boolean isDeframerOnTransportThread) {
          do {
            op = opQueue.poll();
   * <p>Invariant: if there are outstanding requests, then deframerOnTransportThread=true. Otherwise
      @Override public void run(boolean isDeframerOnTransportThread) {
      }
      }
  }
    public void setDelegate(MessageDeframer.Listener delegate) {
  private final MigratingDeframerListener migratingListener;

      deframerOnTransportThreadCopy = deframerOnTransportThread;
 * Unless required by applicable law or agreed to in writing, software
/*
  }
            deframer.close(); // unrecoverable state
import com.google.errorprone.annotations.concurrent.GuardedBy;
        if (is != null) {
    if (deframerOnTransportThreadCopy) {

  public MigratingThreadDeframer(
        deframer.closeWhenComplete();
   *
  // May be called from an arbitrary thread
          }
            }
            }
          } catch (Throwable t) {
  private void requestFromTransportThread(final int numMessages) {
  public void deframe(final ReadableBuffer data) {
  }
import java.util.Queue;
    this.migratingListener = new MigratingDeframerListener(appListener);
  private final Queue<Op> opQueue = new ArrayDeque<>();
 *     http://www.apache.org/licenses/LICENSE-2.0
          transportExecutor.runOnTransportThread(new Runnable() {
      @Override public void run(boolean isDeframerOnTransportThread) {
          }
}
  }
      return false;
          // MigratingThreadDeframer


                PerfMark.linkIn(link);
  private boolean runWhereAppropriate(Op op) {

          request(numMessages);
            PerfMark.event("MigratingThreadDeframer.deframerOnApplicationThread");
  /**
    }

    @Override
import java.util.ArrayDeque;
            deframer.deframe(data);
  }
    protected MessageDeframer.Listener delegate() {
      return delegate;
          appListener.deframeFailed(t);
    public MigratingDeframerListener(MessageDeframer.Listener delegate) {
    }
          return;
    }
        new SquelchLateMessagesAvailableDeframerListener(checkNotNull(listener, "listener"));
          deframer.close(); // unrecoverable state
          transportExecutor.runOnTransportThread(new Runnable() {
  public void closeWhenComplete() {
            if (deframer.hasPendingDeliveries()) {
    }
    deframer.setDecompressor(decompressor);
  private boolean runWhereAppropriate(Op op, boolean currentThreadIsTransportThread) {
  }
                // must make sure deframerOnTransportThread==true
        }
 *
  static class MigratingDeframerListener extends ForwardingDeframerListener {
  @GuardedBy("lock")
    }
                requestFromTransportThread(numMessages);
  class DeframeMessageProducer implements StreamListener.MessageProducer, Closeable {
        try (TaskCloseable ignore = PerfMark.traceTask("MigratingThreadDeframer.deframe")) {

 */
        Op op;
final class MigratingThreadDeframer implements ThreadOptimizedDeframer {
        }
        }
          if (op == null) {
      }
    // Starts on app thread
          }
    }

      MessageDeframer deframer) {
    @Override
   * {@code true} means decoding on transport thread.
          } while (!(op == null || op instanceof Closeable));
import io.grpc.Decompressor;
    class DeframeOp implements Op, Closeable {
      while (true) {
    boolean deframerOnTransportThreadCopy;
        synchronized (lock) {
 * distributed under the License is distributed on an "AS IS" BASIS,
            migratingListener.setDelegate(appListener);
                   PerfMark.traceTask("MigratingThreadDeframer.messageAvailable")) {
                       PerfMark.traceTask("MigratingThreadDeframer.messageAvailable")) {
    deframer.setMaxInboundMessageSize(messageSize);
  }
        try {
    if (!runWhereAppropriate(new CloseOp())) {



        try (TaskCloseable ignore = PerfMark.traceTask("MigratingThreadDeframer.request")) {
    public void close() {
import io.perfmark.Link;

            deframerOnTransportThread = false;
              try (TaskCloseable ignore = PerfMark.traceTask("MigratingThreadDeframer.request")) {
  }
 * you may not use this file except in compliance with the License.
    class RequestOp implements Op {
    runWhereAppropriate(new CloseWhenCompleteOp());
        GrpcUtil.closeQuietly((Closeable) op);
          deframer.request(numMessages);
 * See the License for the specific language governing permissions and
      }
                transportListener.messagesAvailable(messageProducer);
   */
            transportListener.messagesAvailable(messageProducer);
 * A deframer that moves decoding between the transport and app threads based on which is more
    }
  @GuardedBy("lock")
    deframer.setListener(migratingListener);
            return;
/**
              try (TaskCloseable ignore =
        }
    }
import java.io.Closeable;

    }
    class CloseWhenCompleteOp implements Op {
        }
      }
          // SLOW path. This is the "normal" thread-hopping approach for request() when _not_ using

  @Override
              deframerOnTransportThread = true;
          final Link link = PerfMark.linkOut();
    deframer.setFullStreamDecompressor(fullStreamDecompressor);
    runWhereAppropriate(new RequestOp(), false);
import static com.google.common.base.Preconditions.checkNotNull;
import io.perfmark.TaskCloseable;
        Op op;
  @Override
  }
                // enqueued, the state may have changed since we ran runOnTransportThread. So we
        opQueue.offer(op);
            messageProducerEnqueued = false;
  }
        if (!isDeframerOnTransportThread) {
  @Override
  private final DeframeMessageProducer messageProducer = new DeframeMessageProducer();
  private final ApplicationThreadDeframerListener.TransportExecutor transportExecutor;
      deframer.stopDelivery();
    public InputStream next() {
    }
