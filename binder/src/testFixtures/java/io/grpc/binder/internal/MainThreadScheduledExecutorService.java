      } catch (Exception e) {
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  }

  public void execute(Runnable runnable) {
  public ScheduledFuture<?> scheduleWithFixedDelay(
    }
    private final Duration delay;
import java.util.concurrent.ScheduledExecutorService;
  @Override
              handler.postDelayed(this, periodMillis);
        };
  public ScheduledFuture<?> schedule(Runnable runnable, long l, TimeUnit timeUnit) {
    @Override
          .compare(this, other);

    HandlerFuture<Void> result = new HandlerFuture<>(Duration.ofMillis(millis));
        throws ExecutionException, InterruptedException, TimeoutException {
      delegate.setException(e);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              result.setException(e);

    return result;
public class MainThreadScheduledExecutorService extends AbstractExecutorService
          public void run() {
    public boolean cancel(boolean mayInterruptIfRunning) {
  }
  public <V> ScheduledFuture<V> schedule(Callable<V> callable, long l, TimeUnit timeUnit) {
 * <p>Use {@link org.robolectric.shadows.ShadowLooper#idle()} to run queued work.
  @Override

import java.util.concurrent.Delayed;
      this.delay = delay;
    return true;

    return () -> {
    return () -> {
    }
  @Override
  @Override
    long millis = timeUnit.toMillis(l);
      return timeUnit.convert(delay.toMillis(), TimeUnit.MILLISECONDS);
 * Licensed under the Apache License, Version 2.0 (the "License");

    public boolean isDone() {

      try {
    }

  @Override
  @Override
 * See the License for the specific language governing permissions and

  }
import java.util.concurrent.TimeUnit;
import com.google.common.util.concurrent.SettableFuture;
  public boolean isShutdown() {

      } catch (Exception e) {

 *
    return false;
 * you may not use this file except in compliance with the License.
      }
  }
      return delegate.get(timeout, timeUnit);
 * You may obtain a copy of the License at
  }
    handler.post(runnable);
  private final Handler handler = new Handler(Looper.getMainLooper());
 * Copyright 2024 The gRPC Authors
 */

import com.google.common.collect.ImmutableList;
  public boolean isTerminated() {
import java.time.Duration;
import android.os.Handler;
  }
  @Override

    @Override
    long millis = timeUnit.toMillis(l);
    HandlerFuture(Duration delay) {
import android.os.Looper;
        future.complete(null);
 * A {@link ScheduledExecutorService} that queues all work on Android's "main" thread.

    };


/**

import java.util.concurrent.TimeoutException;
import java.util.Comparator;
import java.util.concurrent.Callable;
      return delegate.cancel(mayInterruptIfRunning);
import java.util.concurrent.ExecutionException;
    return scheduleWithFixedDelay(runnable, delay, period, timeUnit);
    }

      Runnable runnable, long delay, long period, TimeUnit timeUnit) {
        future.complete(callable.call());
    public V get() throws ExecutionException, InterruptedException {
  }

 *
      return Comparator.comparingLong((Delayed delayed) -> delayed.getDelay(TimeUnit.MILLISECONDS))
  public void shutdown() {}
  }

    implements ScheduledExecutorService {

  }
    };
    handler.postDelayed(asRunnableFor(result, runnable), millis);

}
    return result;
    @Override
  @Override
            } catch (Exception e) {
        future.setException(e);

    }
    void complete(V result) {
  private static <V> Runnable asRunnableFor(HandlerFuture<V> future, Callable<V> callable) {
    }
  private static Runnable asRunnableFor(HandlerFuture<Void> future, Runnable runnable) {
  public boolean awaitTermination(long l, TimeUnit timeUnit) {


              runnable.run();
  }
    @Override
        future.setException(e);
 * limitations under the License.
    void setException(Exception e) {
    }
    return ImmutableList.of();
  }
    return result;
    public boolean isCancelled() {
    HandlerFuture<Void> result = new HandlerFuture<>(Duration.ofMillis(initialDelayMillis));
            try {
    long initialDelayMillis = timeUnit.toMillis(initialDelay);
  }
 * Unless required by applicable law or agreed to in writing, software
/*
import java.util.concurrent.AbstractExecutorService;
    public long getDelay(TimeUnit timeUnit) {
      delegate.set(result);
      return delegate.get();
 * distributed under the License is distributed on an "AS IS" BASIS,



    }
      Runnable runnable, long initialDelay, long delay, TimeUnit timeUnit) {
package io.grpc.binder.internal;
    long periodMillis = timeUnit.toMillis(delay);
    @Override
            }
          }
    Runnable scheduledRunnable =
    public V get(long timeout, TimeUnit timeUnit)
      }
    }
 *
import java.util.concurrent.ScheduledFuture;
    }
 *
    HandlerFuture<V> result = new HandlerFuture<>(Duration.ofMillis(millis));
  private static class HandlerFuture<V> implements ScheduledFuture<V> {
  public List<Runnable> shutdownNow() {
  public ScheduledFuture<?> scheduleAtFixedRate(
 */
    private final SettableFuture<V> delegate = SettableFuture.create();
        runnable.run();
        new Runnable() {

          @Override
    handler.postDelayed(scheduledRunnable, initialDelayMillis);
  @Override
    handler.postDelayed(asRunnableFor(result, callable), millis);
    @Override
import java.util.List;
    return false;

      return delegate.isDone();
      return delegate.isCancelled();
    public int compareTo(Delayed other) {
      try {
    @Override
