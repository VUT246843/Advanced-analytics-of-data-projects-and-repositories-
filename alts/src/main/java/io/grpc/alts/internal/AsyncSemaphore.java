    }
 * Copyright 2021 The gRPC Authors
  }
  private int permits;
import java.util.LinkedList;
import java.util.Queue;
  public ChannelFuture acquire(ChannelHandlerContext ctx) {
import io.netty.channel.ChannelPromise;
        permits--;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * you may not use this file except in compliance with the License.
      if (next == null) {
import io.netty.channel.ChannelHandlerContext;
    this.permits = permits;
      }
      ChannelPromise promise = ctx.newPromise();

    }
import io.netty.channel.ChannelFuture;

 *     http://www.apache.org/licenses/LICENSE-2.0

}
package io.grpc.alts.internal;
    next.setSuccess();
        return ctx.newSucceededFuture();
  }
      queue.add(promise);
      return promise;
      if (permits > 0) {
 */

  @GuardedBy("lock")
    ChannelPromise next;
 * distributed under the License is distributed on an "AS IS" BASIS,
      next = queue.poll();
      }
/*
    synchronized (lock) {
  public void release() {
import com.google.errorprone.annotations.concurrent.GuardedBy;
  public AsyncSemaphore(int permits) {
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final Queue<ChannelPromise> queue = new LinkedList<>();
/** Provides a semaphore primitive, without blocking waiting on permits. */
    synchronized (lock) {
 * limitations under the License.
  private final Object lock = new Object();
 *
  @SuppressWarnings("JdkObsolete") // LinkedList avoids high watermark memory issues
 *

 * Unless required by applicable law or agreed to in writing, software
  }
final class AsyncSemaphore {
        permits++;
        return;

