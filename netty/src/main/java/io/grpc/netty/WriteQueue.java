    @Override
import io.perfmark.Link;

 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
    @Override
/**

      QueuedCommand cmd;
     * Sets the promise.
      scheduleFlush();
    ChannelPromise promise = channel.newPromise();
      while ((cmd = queue.poll()) != null) {
  }
   * Simple wrapper type around a command and its optional completion listener.
  /**
        }
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.ConcurrentLinkedQueue;
    private ChannelPromise promise;
   * @param flush true if a flush of the write should be schedule, false if a later call to
      channel.eventLoop().execute(later);
      scheduleFlush();
  static final int DEQUE_CHUNK_SIZE = 128;

    Preconditions.checkArgument(command.promise() == null, "promise must not be set on command");
import io.netty.channel.Channel;
    public Link getLink() {

   */
   * guarantee that the work queue is empty when it returns.
    queue.add(command);
  private final Runnable later = new Runnable() {
    void promise(ChannelPromise promise);
  /**

    }
   */

/*
  void drainNow() {
      this.promise = promise;
  private final Queue<QueuedCommand> queue;
    }
          flushedOnce = true;
      // Must flush at least once, even if there were no writes.
  /**
          // flushed in that case we would be guaranteed to OOM.

          // might never end as new events are continuously added to the queue, if we never
     */

    if (queue.peek() == null) {
 * Copyright 2015 The gRPC Authors


 * See the License for the specific language governing permissions and
    public final ChannelPromise promise() {
    @Override
   *
    }
      }
            channel.flush();
      scheduled.set(false);
          i = 0;
    }
 * You may obtain a copy of the License at
  }
    private final Link link;
   *              enqueue will schedule the flush.
    @Override
    public Link getLink() {
     * Returns the promise beeing notified of the success/failure of the write.
  }
      }
    @Override

  @VisibleForTesting

    if (scheduled.compareAndSet(false, true)) {
   * {@link Runnable} used to schedule work onto the tail of the event loop.
  private static class RunnableCommand implements QueuedCommand {
   * before performing additional reads. Must be called from the event loop. This method makes no
      return link;
      return;

   * Process the queue of commands and dispatch them to the stream. This method is only
import java.util.Queue;
  private final Channel channel;
  ChannelFuture enqueue(QueuedCommand command, boolean flush) {
    this.channel = Preconditions.checkNotNull(channel, "channel");
   */
    }
      // Mark the write as done, if the queue is non-empty after marking trigger a new write.
   * Enqueue the runnable. It is not safe for another thread to queue an Runnable directly to the
  void enqueue(Runnable runnable, boolean flush) {
  @CanIgnoreReturnValue

   */
      this.link = PerfMark.linkOut();
  }

import io.netty.channel.ChannelPromise;
  // Dequeue in chunks, so we don't have to acquire the queue's log too often.
    public void run() {
        try (TaskCloseable ignore2 = PerfMark.traceTask("WriteQueue.flush1")) {
}
          channel.flush();
   * event loop, because it will be out-of-order with writes. This method allows the Runnable to be
    public final void promise(ChannelPromise promise) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    private final Runnable runnable;
    }
    @Override
          try (TaskCloseable ignore2 = PerfMark.traceTask("WriteQueue.flush0")) {
    }
    }
  abstract static class AbstractQueuedCommand implements QueuedCommand {
 * you may not use this file except in compliance with the License.
      throw new UnsupportedOperationException();
      runnable.run();
    public final void promise(ChannelPromise promise) {
    @Override
    return promise;
    public final void run(Channel channel) {

import io.perfmark.PerfMark;
package io.grpc.netty;
    command.promise(promise);
    if (flush) {
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
      return link;
    // Detect erroneous code that tries to reuse command objects.
      // Add the queue to the tail of the event loop so writes will be executed immediately
    flush();

    Link getLink();

  void scheduleFlush() {
    }
class WriteQueue {
    @Override
   * Schedule a flush on the channel.
      this.runnable = runnable;
      if (!queue.isEmpty()) {
    }

  interface QueuedCommand {
      int i = 0;
    Preconditions.checkState(channel.eventLoop().inEventLoop(), "must be on the event loop");
  }
      // inside the event loop. Note DO NOT do channel.write outside the event loop as
  }
import io.perfmark.TaskCloseable;

      boolean flushedOnce = false;
    public final void run(Channel channel) {
      }
    }
    queue.add(new RunnableCommand(runnable));
          // Flush each chunk so we are releasing buffers periodically. In theory this loop
    public RunnableCommand(Runnable runnable) {
      this.link = PerfMark.linkOut();
    public final ChannelPromise promise() {

    try (TaskCloseable ignore = PerfMark.traceTask("WriteQueue.periodicFlush")) {
    /**
        cmd.run(channel);

  /**
     */
  }
      // it will not wake up immediately without a flush.
import io.netty.channel.ChannelFuture;
    queue = new ConcurrentLinkedQueue<>();
    } finally {
 * A queue of pending writes to a {@link Channel} that is flushed as a single unit.
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
        if (++i == DEQUE_CHUNK_SIZE) {
import java.util.concurrent.atomic.AtomicBoolean;
      if (i != 0 || !flushedOnce) {
   * Executes enqueued work directly on the current thread. This can be used to trigger writes
 *

      flush();
    }
 */
          }
 *

import com.google.common.annotations.VisibleForTesting;
    void run(Channel channel);
  /**
    ChannelPromise promise();

import com.google.common.base.Preconditions;
    private final Link link;

    AbstractQueuedCommand() {
  }
    }
import com.google.errorprone.annotations.CanIgnoreReturnValue;
      throw new UnsupportedOperationException();
    }

  public WriteQueue(Channel channel) {
        }
   * called in the event loop
      return promise;

        scheduleFlush();

    }
   */
  }
   * Enqueue a write command on the channel.
      channel.write(this, promise);

  /**
    @Override
  private final AtomicBoolean scheduled = new AtomicBoolean();
  private void flush() {
    /**
 *
   */
   * @param command a write to be executed on the channel.
    if (flush) {
  };
   * processed in-order with writes.
   */
