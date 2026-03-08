 *     http://www.apache.org/licenses/LICENSE-2.0
        }
package io.grpc.internal;
  private final FakeClock fakeClock = new FakeClock();
import java.util.concurrent.atomic.AtomicInteger;
        @Override

      mock(UncaughtExceptionHandler.class));
    // And schedule a different retry.
 * Copyright 2023 The gRPC Authors
import io.grpc.SynchronizationContext;

@RunWith(JUnit4.class)

}

    // But only one of them should have run.

import org.junit.runners.JUnit4;
 * You may obtain a copy of the License at
        fakeClock.getScheduledExecutorService(), syncContext);
    syncContext.execute(() -> scheduler.schedule(retryTwo));
    syncContext.execute(() -> scheduler.schedule(retry));
  private final SynchronizationContext syncContext = new SynchronizationContext(
 * you may not use this file except in compliance with the License.
  }
        public long nextBackoffNanos() {
    // But then reset.
    }
    // The retry after the reset should have been run.
  private BackoffPolicyRetryScheduler scheduler;

 */
import java.util.concurrent.TimeUnit;
 * distributed under the License is distributed on an "AS IS" BASIS,
    Runnable retry = retryCount::incrementAndGet;


 */
          return 1;
    AtomicInteger retryCount = new AtomicInteger();
      retryCount.getAndAdd(2);

    syncContext.execute(() -> scheduler.reset());

      return new BackoffPolicy() {

  }

    @Override
    assertThat(retryCount.get()).isEqualTo(1);
 * Unless required by applicable law or agreed to in writing, software
    assertThat(retryCount.get()).isEqualTo(2);
    syncContext.execute(() -> scheduler.schedule(retry));

 *
/**
    Runnable retry = retryCount::incrementAndGet;
  }
/*
    fakeClock.forwardTime(2, TimeUnit.NANOSECONDS);
import static com.google.common.truth.Truth.assertThat;
    scheduler = new BackoffPolicyRetryScheduler(new FakeBackoffPolicyProvider(),
 * limitations under the License.
    public BackoffPolicy get() {
  public void setup() {
import java.lang.Thread.UncaughtExceptionHandler;
import org.junit.Test;

  @Before
  public void reset() {
import org.junit.Before;
    fakeClock.forwardTime(2, TimeUnit.NANOSECONDS);
    fakeClock.forwardTime(2, TimeUnit.NANOSECONDS);
  public void schedule_noMultiple() {
import org.junit.runner.RunWith;
 * Unit tests for {@link BackoffPolicyRetryScheduler}.
    // We schedule multiple retries...

 * Licensed under the Apache License, Version 2.0 (the "License");
 *

      };
    };
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Runnable retryTwo = () -> {
import static org.mockito.Mockito.mock;

 * See the License for the specific language governing permissions and
public class BackoffPolicyRetrySchedulerTest {
  @Test

  private static class FakeBackoffPolicyProvider implements BackoffPolicy.Provider {
  }

    Runnable retry = retryCount::incrementAndGet;
    syncContext.execute(() -> scheduler.schedule(retry));
  public void schedule() {

    AtomicInteger retryCount = new AtomicInteger();
    assertThat(retryCount.get()).isEqualTo(1);
    // We schedule one retry.
 *
  @Test
  }
    AtomicInteger retryCount = new AtomicInteger();
  @Test
    syncContext.execute(() -> scheduler.schedule(retry));
