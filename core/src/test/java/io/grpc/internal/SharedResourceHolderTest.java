 *
    @Override
  }
  @Test public void releaseWrongInstance() {
    }
    // foo refcount has reached 0, a destroying task is scheduled

import java.util.concurrent.ScheduledFuture;

  @Test public void overreleaseInstance() {
    @Override
    public boolean isCancelled() {

 * See the License for the specific language governing permissions and
    MockScheduledFuture<?> scheduledDestroyTask = scheduledDestroyTasks.poll();
      // expected
import static org.junit.Assert.fail;
package io.grpc.internal;
  }
    // bar refcount has reached 0, a destroying task is scheduled
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override
          throw new AssertionError(ex);
      command.run();
 * Copyright 2014 The gRPC Authors
        return new ResourceInstance();
            }
              Object[] args = invocation.getArguments();
    }
      holder.releaseInternal(SHARED_FOO, foo1);
    }

 */
          barrier.await();
    public boolean cancel(boolean interrupt) {

    holder.releaseInternal(SHARED_BAR, bar1);
    class ExceptionOnCloseResource implements Resource<ResourceInstance> {

    scheduledDestroyTask.runTask();

import static org.junit.Assert.assertNotSame;
    holder.releaseInternal(resource, instance);
    public V get(long timeout, TimeUnit unit) {
              MockScheduledFuture<Void> future = new MockScheduledFuture<>(
    holder = new SharedResourceHolder(new MockExecutorFactory());
      finished = true;
    t.start();
      public void close(ResourceInstance instance) {
    t.join();
      }
    assertFalse(sharedFoo.closed);
    }
    }
      public ResourceInstance create() {
    ResourceInstance foo1 = holder.getInternal(SHARED_FOO);
      holder.releaseInternal(SHARED_FOO, uncached);
 * you may not use this file except in compliance with the License.
                  command, delay, unit);


      fail("Should throw IllegalStateException");
    public int compareTo(Delayed o) {
    ResourceInstance sharedFoo = foo1;
      }
              TimeUnit unit = (TimeUnit) args[2];
      scheduledDestroyTask.runTask();
    MockScheduledFuture<?> scheduledDestroyTask = scheduledDestroyTasks.poll();
    ResourceInstance sharedFoo = foo1;
 *
    assertNull(foo1);
  private static class ResourceFactory implements Resource<ResourceInstance> {
    holder.releaseInternal(SHARED_FOO, foo1);
  @Test public void cancelDestroyTask() {
      // expected
  private SharedResourceHolder holder;
    barrier.await(); // Ensure the other thread has blocked
  private static final Resource<ResourceInstance> SHARED_BAR = new ResourceFactory();
    try {
    }

    Resource<ResourceInstance> resource = new SlowResource();
    ResourceInstance foo1 = holder.getInternal(SHARED_FOO);
import java.util.concurrent.TimeUnit;
    FutureTask<Void> runTask = new FutureTask<>(scheduledDestroyTask::runTask, null);
    Resource<ResourceInstance> resource = new ExceptionOnCloseResource();
      @Override
      when(mockExecutor.schedule(any(Runnable.class), anyLong(), any(TimeUnit.class))).thenAnswer(
import java.util.concurrent.Delayed;

    assertEquals(SharedResourceHolder.DESTROY_DELAY_SECONDS,
    scheduledDestroyTask = scheduledDestroyTasks.poll();
    @Override
    try {
      @Override
      @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    holder.releaseInternal(SHARED_FOO, foo1);
    }
    } catch (IllegalArgumentException e) {
import static org.mockito.Mockito.when;
            public MockScheduledFuture<Void> answer(InvocationOnMock invocation) {
          barrier.await();
    Thread t = new Thread(runTask);
    assertFalse(scheduledDestroyTask.cancelled);
  @Test public void handleInstanceCloseError() {
      }
  @Test(timeout = 5000)
import static org.junit.Assert.assertSame;
    public long getDelay(TimeUnit targetUnit) {
      if (cancelled || finished) {

  }
    @Override
      SharedResourceHolder.ScheduledExecutorFactory {
    assertSame(sharedFoo, foo2);
import org.mockito.stubbing.Answer;
          });
      ScheduledExecutorService mockExecutor = mock(ScheduledExecutorService.class);

      }
    }
    final TimeUnit unit;
      public void close(ResourceInstance instance) {

      return mockExecutor;
import org.junit.Before;

    // Simulate that the destroyer executes the bar destroying task

    public boolean isDone() {

    }
  private class MockExecutorFactory implements
    public void close(ResourceInstance instance) {
              long delay = (Long) args[1];
    void runTask() {

      fail("Should throw IllegalArgumentException");
    }
    final long delay;
    holder.releaseInternal(SHARED_FOO, foo2);
    volatile boolean closed;
    assertTrue(sharedBar.closed);
    // A destroying task for foo is scheduled
  }
      throw new UnsupportedOperationException();
    holder.releaseInternal(resource, instance);
    // Simulate that the destroyer executes the foo destroying task

              Runnable command = (Runnable) args[0];
/** Unit tests for {@link SharedResourceHolder}. */
    final Runnable command;
 * distributed under the License is distributed on an "AS IS" BASIS,
      this.command = command;


      fail("Should throw IllegalArgumentException");
      return cancelled;
 * Licensed under the Apache License, Version 2.0 (the "License");
        }
    public V get() {
  }
          new Answer<MockScheduledFuture<Void>>() {
    assertNotSame(sharedFoo, foo3);

    scheduledDestroyTask = scheduledDestroyTasks.poll();

    @Override
    try {
  }
    // After the destroying, obtaining a foo will get a different instance

      return cancelled || finished;
    ResourceInstance foo2 = holder.getInternal(SHARED_FOO);
    ResourceInstance instance = holder.getInternal(resource);
    }
    CyclicBarrier barrier = new CyclicBarrier(2);
    foo1 = holder.releaseInternal(SHARED_FOO, foo1);
    }
    assertTrue(scheduledDestroyTask.cancelled);
    class SlowResource implements Resource<ResourceInstance> {
    MockScheduledFuture<?> scheduledDestroyTask = scheduledDestroyTasks.poll();

    private boolean cancelled;
    foo2 = holder.releaseInternal(SHARED_FOO, foo2);
    @Override
    assertEquals(SharedResourceHolder.DESTROY_DELAY_SECONDS,
    // Future resource fetches should not get the partially-closed one.

  private static final Resource<ResourceInstance> SHARED_FOO = new ResourceFactory();
    scheduledDestroyTask.runTask();
    ResourceInstance foo3 = holder.getInternal(SHARED_FOO);
      throw new UnsupportedOperationException();

@RunWith(JUnit4.class)
    assertTrue(scheduledDestroyTasks.isEmpty());

  @Before public void setUp() {
import org.junit.Test;
      }
  }
        scheduledDestroyTask.getDelay(TimeUnit.SECONDS));
      // expected
public class SharedResourceHolderTest {
    MockScheduledFuture<?> scheduledDestroyTask = scheduledDestroyTasks.poll();
    instance = holder.getInternal(resource);
import static org.mockito.ArgumentMatchers.anyLong;
    }
    runTask.get(); // Check for exception
import org.junit.runners.JUnit4;
    assertSame(sharedFoo, foo2);
 * Unless required by applicable law or agreed to in writing, software
    assertEquals(1, scheduledDestroyTasks.size());

    assertTrue(scheduledDestroyTasks.isEmpty());
    }
      return targetUnit.convert(this.delay, this.unit);
    } catch (RuntimeException e) {
 * limitations under the License.
  public void closeRunsConcurrently() throws Exception {
      new LinkedList<>();
    // obtaining a foo before the destroying task is executed will cancel the destroy
        throw new RuntimeException();
    } catch (IllegalArgumentException e) {
import java.util.concurrent.CyclicBarrier;
    @Override
      cancelled = true;
    assertNotSame(instance, holder.getInternal(resource));
    ResourceInstance bar1 = holder.getInternal(SHARED_BAR);

    ResourceInstance sharedBar = bar1;
import static org.junit.Assert.assertTrue;
    assertTrue(sharedFoo.closed);
import static org.junit.Assert.assertNull;
      holder.releaseInternal(SHARED_FOO, uncached);

      throw new UnsupportedOperationException();
/*
    ResourceInstance foo2 = holder.getInternal(SHARED_FOO);
  }

 * You may obtain a copy of the License at
            @Override
    assertTrue(instance.closed);
import java.util.concurrent.ScheduledExecutorService;
import static org.mockito.ArgumentMatchers.any;
        return false;
    // foo refcount not reached 0, thus shared foo is not closed
    }

    assertEquals(1, scheduledDestroyTasks.size());
      return true;
  }
import java.util.LinkedList;

    @Override
  @Test public void destroyResourceWhenRefCountReachesZero() {
    assertFalse(instance.closed);
      this.delay = delay;
    ResourceInstance foo1 = holder.getInternal(SHARED_FOO);
import io.grpc.internal.SharedResourceHolder.Resource;
    holder.releaseInternal(resource, instance);
  // Defines two kinds of resources
              scheduledDestroyTasks.add(future);
      this.unit = unit;
    assertTrue(sharedFoo.closed);
    }
  private final LinkedList<MockScheduledFuture<?>> scheduledDestroyTasks =
import java.util.concurrent.FutureTask;

    scheduledDestroyTask.runTask();

        } catch (Exception ex) {
  }
        instance.closed = true;

    private boolean finished;
    }
    public ResourceInstance create() {
        try {
import org.junit.runner.RunWith;
      return new ResourceInstance();
      @Override
    }

    ResourceInstance instance = holder.getInternal(resource);
      fail("Should throw RuntimeException");

 *
    } catch (IllegalStateException e) {
import static org.junit.Assert.assertFalse;

  private static class ResourceInstance {
}
import org.mockito.invocation.InvocationOnMock;
    assertNull(foo2);
        scheduledDestroyTask.getDelay(TimeUnit.SECONDS));
    // Release it and the destroying task is scheduled again
    public ScheduledExecutorService createScheduledExecutor() {
    // And it will be the same foo instance

        return new ResourceInstance();
import static org.junit.Assert.assertEquals;
    @Override

    ResourceInstance cached = holder.getInternal(SHARED_FOO);


    barrier.await(); // Resume the other thread
              return future;
    assertFalse(scheduledDestroyTask.cancelled);
    holder.releaseInternal(SHARED_FOO, cached);
      // expected

    MockScheduledFuture(Runnable command, long delay, TimeUnit unit) {

import static org.mockito.Mockito.mock;

    assertFalse(sharedFoo.closed);
  private static class MockScheduledFuture<V> implements ScheduledFuture<V> {
      public ResourceInstance create() {
  }
    try {
      instance.closed = true;
    ResourceInstance uncached = new ResourceInstance();
