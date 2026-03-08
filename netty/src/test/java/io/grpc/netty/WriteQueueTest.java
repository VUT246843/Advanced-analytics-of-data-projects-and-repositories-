    }
    final CountDownLatch flusherStarted = new CountDownLatch(1);
          assertFlushCalledAfterWrites();
        synchronized (lock) {
      private Throwable throwable;
                writeCalledNanos += 1;
            fail("flush must be called after all writes");
    verify(channel, times(writes)).write(isA(QueuedCommand.class), eq(promise));
    Thread flusher = new Thread(new Runnable() {
      public Channel answer(InvocationOnMock invocation) throws Throwable {

import io.netty.channel.Channel;
    doAnswer(new Answer<Void>() {
    }
  @Test
import io.grpc.netty.WriteQueue.QueuedCommand;

      public Void answer(InvocationOnMock invocation) throws Throwable {
              if (writeCalledNanos == flushCalledNanos) {
import io.netty.channel.ChannelPromise;

import static org.mockito.ArgumentMatchers.isA;

  public Channel channel;
      }
  @Rule
    flusher.start();
import static org.mockito.ArgumentMatchers.eq;
  @Rule
    flusher.join();
  @Test
          queue.scheduleFlush();
          }

      }
}
  public void singleWriteShouldWork() {
 * limitations under the License.
   */
          public ChannelFuture answer(InvocationOnMock invocation) throws Throwable {
  }



 *
   * Set up for test.
      }
          }

    WriteQueue queue = new WriteQueue(channel);
  @Mock
    final WriteQueue queue = new WriteQueue(channel);
  }
        throwable = e;
      void checkException() throws Throwable {
        }

import org.mockito.Mock;
  @Before
      queue.enqueue(new CuteCommand(), false);
    flusherStarted.await();
    verify(channel, times(5)).write(isA(QueuedCommand.class), eq(promise));
            }
    ExceptionHandler exHandler = new ExceptionHandler();
            flushCalledNanos += 1;
@RunWith(JUnit4.class)


          if (flushCalledNanos - writeCalledNanos <= 0) {
  public void setUp() throws Exception {
  public void maxWritesBeforeFlushShouldBeEnforced() {
  }
            synchronized (lock) {
import org.junit.Before;

import static org.mockito.ArgumentMatchers.any;
 */
    for (int i = 0; i < writes; i++) {

          if (flushCalledNanos == writeCalledNanos) {
  private long flushCalledNanos = writeCalledNanos;
      @Override
        Runnable r = (Runnable) invocation.getArguments()[0];
    exHandler.checkException();
    verify(channel, times(writes)).write(isA(CuteCommand.class), eq(promise));
    verify(channel).flush();
package io.grpc.netty;
        if (throwable != null) {

    });
        }
import static org.junit.Assert.fail;
import static org.mockito.Mockito.times;
 * You may obtain a copy of the License at
import org.mockito.stubbing.Answer;
        }

public class WriteQueueTest {
        return null;
    });
      void assertFlushCalledAfterWrites() {
        while (!doneWriting.get()) {

import org.junit.runners.JUnit4;
    flusher.setUncaughtExceptionHandler(exHandler);
  static class CuteCommand extends WriteQueue.AbstractQueuedCommand {
    for (int i = 0; i < 5; i++) {


        r.run();
 *
/*
      @Override


      public void run() {
    queue.scheduleFlush();
        return channel;
  public final MockitoRule mocks = MockitoJUnit.rule();
      queue.enqueue(new CuteCommand(), false);

          flushCalledNanos = System.nanoTime();
      }
  private long writeCalledNanos;
    queue.enqueue(new CuteCommand(), true);


 * See the License for the specific language governing permissions and
        assertFlushCalledAfterWrites();
import org.mockito.Mockito;
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    when(channel.flush()).thenAnswer(new Answer<Channel>() {
import io.netty.channel.EventLoop;

  public ChannelPromise promise;
import java.util.concurrent.CountDownLatch;

              writeCalledNanos = System.nanoTime();
  public void multipleWritesShouldBeBatched() {
    when(channel.write(any(QueuedCommand.class), eq(promise))).thenAnswer(
  private final Object lock = new Object();
    }
import static org.mockito.Mockito.doAnswer;
    when(eventLoop.inEventLoop()).thenReturn(true);
import java.util.concurrent.atomic.AtomicBoolean;
        });
      @Override
              }
import org.junit.runner.RunWith;
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
 * you may not use this file except in compliance with the License.

import org.junit.Test;
    final AtomicBoolean doneWriting = new AtomicBoolean();
          }
    for (int i = 0; i < writes; i++) {
 *
 * Unless required by applicable law or agreed to in writing, software
import org.mockito.invocation.InvocationOnMock;
  @Test
        new Answer<ChannelFuture>() {
    int writes = WriteQueue.DEQUE_CHUNK_SIZE + 10;
    }
    doneWriting.set(true);
        // No more writes, so this flush should drain all writes from the queue
import io.netty.channel.ChannelFuture;
import org.mockito.junit.MockitoJUnit;
    verify(channel, times(2)).flush();
import org.mockito.junit.MockitoRule;
    when(channel.newPromise()).thenReturn(promise);
  }
  }
      @Override
  @Mock
  public void concurrentWriteAndFlush() throws Throwable {
    int writes = 10 * WriteQueue.DEQUE_CHUNK_SIZE;
  public final Timeout globalTimeout = Timeout.seconds(60);

      queue.enqueue(new CuteCommand(), false);
  @Test
    class ExceptionHandler implements Thread.UncaughtExceptionHandler {
import static org.mockito.Mockito.verify;
      public void uncaughtException(Thread t, Throwable e) {
        flusherStarted.countDown();

  /**
 * Copyright 2016 The gRPC Authors
          throw throwable;
        }
      }
import static org.mockito.Mockito.when;
        queue.scheduleFlush();
 * Licensed under the Apache License, Version 2.0 (the "License");
    queue.scheduleFlush();
    EventLoop eventLoop = Mockito.mock(EventLoop.class);
    }).when(eventLoop).execute(any(Runnable.class));
import org.junit.rules.Timeout;
        synchronized (lock) {
    verify(channel).write(isA(QueuedCommand.class), eq(promise));
    WriteQueue queue = new WriteQueue(channel);
    when(channel.eventLoop()).thenReturn(eventLoop);
    WriteQueue queue = new WriteQueue(channel);
          @Override
import org.junit.Rule;
    verify(channel).flush();
            return promise;
 * distributed under the License is distributed on an "AS IS" BASIS,
