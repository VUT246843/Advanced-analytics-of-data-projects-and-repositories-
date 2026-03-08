
    fakeClock.forwardNanos(123L);
        new MaxConnectionIdleManager(123L, ticker);
    verify(closure).run();
 */
    maxConnectionIdleManager.onTransportIdle();
    fakeClock.forwardNanos(100L);
    maxConnectionIdleManager.onTransportTermination();
import static org.mockito.Mockito.never;
import org.junit.Rule;
    @Override
  }
 * You may obtain a copy of the License at
    // max idle reached
public class MaxConnectionIdleManagerTest {

 * See the License for the specific language governing permissions and
    MaxConnectionIdleManager maxConnectionIdleManager =
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
/** Unit tests for {@link MaxConnectionIdleManager}. */
  }
import org.junit.Test;

  private final FakeClock fakeClock = new FakeClock();

    maxConnectionIdleManager.onTransportIdle();

    verify(closure).run();
 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc.internal;
    public long nanoTime() {
import org.mockito.Mock;
  private Runnable closure;

    fakeClock.forwardNanos(100L);
 * limitations under the License.
  @Test
    MaxConnectionIdleManager maxConnectionIdleManager =

 *
 * you may not use this file except in compliance with the License.

    verify(closure, never()).run();
  public void shutdownThenMaxIdleReached() {
 *
    maxConnectionIdleManager.onTransportIdle();

    verify(closure, never()).run();
    maxConnectionIdleManager.start(closure, fakeClock.getScheduledExecutorService());
    MaxConnectionIdleManager maxConnectionIdleManager =

  };
  public void maxIdleReached() {
import org.junit.runners.JUnit4;

import org.mockito.junit.MockitoRule;

    }
    maxConnectionIdleManager.onTransportIdle();
import org.mockito.junit.MockitoJUnit;
  }
    maxConnectionIdleManager.onTransportActive();
  public void maxIdleNotReachedAndReached() {

/*

@RunWith(JUnit4.class)
 * Copyright 2017 The gRPC Authors
  @Test
        new MaxConnectionIdleManager(123L, ticker);

 *     http://www.apache.org/licenses/LICENSE-2.0
        new MaxConnectionIdleManager(123L, ticker);
 * Unless required by applicable law or agreed to in writing, software
    // max idle not reached although accumulative idle time exceeds max idle time
    maxConnectionIdleManager.start(closure, fakeClock.getScheduledExecutorService());
  private final MaxConnectionIdleManager.Ticker ticker = new MaxConnectionIdleManager.Ticker() {

import org.junit.runner.RunWith;
  @Mock
}
    maxConnectionIdleManager.start(closure, fakeClock.getScheduledExecutorService());
 *
      return fakeClock.getTicker().read();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    maxConnectionIdleManager.onTransportActive();
 * Licensed under the Apache License, Version 2.0 (the "License");
    fakeClock.forwardNanos(100L);
  @Test
    fakeClock.forwardNanos(123L);
    fakeClock.forwardNanos(123L);
    // max idle not reached

    maxConnectionIdleManager.onTransportIdle();
import static org.mockito.Mockito.verify;
