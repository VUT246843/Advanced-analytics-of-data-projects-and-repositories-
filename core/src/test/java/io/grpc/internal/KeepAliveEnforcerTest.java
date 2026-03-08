    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(false, 0, TimeUnit.NANOSECONDS, ticker);
    enforcer.resetCounters();
        false, KeepAliveEnforcer.IMPLICIT_PERMIT_TIME_NANOS * 10, TimeUnit.NANOSECONDS, ticker);
  public void implicitOverridesWhileActive() {


    long nanoTime;
 */
import java.util.concurrent.TimeUnit;
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(true, 1, TimeUnit.NANOSECONDS, ticker);
    assertThat(returned).isAtLeast(before);
      return nanoTime;
 * distributed under the License is distributed on an "AS IS" BASIS,
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(
 * limitations under the License.
    enforcer.onTransportIdle();
    for (int i = 0; i < LARGE_NUMBER; i++) {
    // Should not cause a strike
    KeepAliveEnforcer unused = new KeepAliveEnforcer(true, -1, TimeUnit.NANOSECONDS);
  private static final int LARGE_NUMBER = KeepAliveEnforcer.MAX_PING_STRIKES * 5;
import org.junit.runners.JUnit4;
 *
  }
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(true, 1, TimeUnit.NANOSECONDS, ticker);
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(false, 1, TimeUnit.NANOSECONDS, ticker);

    enforcer.onTransportIdle();
  }
    }
  @Test


  }
    ticker.nanoTime++;
 * See the License for the specific language governing permissions and
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
    enforcer.onTransportActive();
  @Test
    }
    assertThat(enforcer.pingAcceptable()).isTrue();
  public void resetCounters_resetsPingTime() {
  public void nullTimeUnit() {
  public void permitInRateWhileIdle() {
  }
  @Test

  @Test

import org.junit.runner.RunWith;
  private static class FakeTicker implements KeepAliveEnforcer.Ticker {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    long returned = KeepAliveEnforcer.SystemTicker.INSTANCE.nanoTime();
    for (int i = 0; i < LARGE_NUMBER; i++) {
      assertThat(enforcer.pingAcceptable()).isTrue();
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
  }
      assertThat(enforcer.pingAcceptable()).isTrue();
      ticker.nanoTime += 1;
import org.junit.Test;
 * Copyright 2017 The gRPC Authors

  }
    }
  public void strikeOutBecauseNoOutstandingCalls() {
    }
    }
  public void strikeOutBecauseRateTooHighWhileIdle() {
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(false, 1, TimeUnit.NANOSECONDS, ticker);
  }
    for (int i = 0; i < LARGE_NUMBER; i++) {
    }
    for (int i = 0; i < LARGE_NUMBER; i++) {
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
  public void permitInRateWhileActive() {
        false, KeepAliveEnforcer.IMPLICIT_PERMIT_TIME_NANOS * 10, TimeUnit.NANOSECONDS, ticker);
      assertThat(enforcer.pingAcceptable()).isTrue();
      ticker.nanoTime += 1;
 *     http://www.apache.org/licenses/LICENSE-2.0
        true, KeepAliveEnforcer.IMPLICIT_PERMIT_TIME_NANOS * 10, TimeUnit.NANOSECONDS, ticker);
      assertThat(enforcer.pingAcceptable()).isTrue();
      assertThat(enforcer.pingAcceptable()).isTrue();
    assertThat(enforcer.pingAcceptable()).isTrue();
    for (int i = 0; i < LARGE_NUMBER; i++) {
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
    }
  @Test

    public long nanoTime() {
      assertThat(enforcer.pingAcceptable()).isTrue();

    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
  public void resetCounters_resetsStrikes() {
    assertThat(enforcer.pingAcceptable()).isFalse();
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
      assertThat(enforcer.pingAcceptable()).isTrue();
  @Test(expected = IllegalArgumentException.class)
  public void permitsWhenTimeOverflows() {
  @Test
      ticker.nanoTime += KeepAliveEnforcer.IMPLICIT_PERMIT_TIME_NANOS;
  public void implicitPermittedWhileIdle() {
 *
    }
    assertThat(enforcer.pingAcceptable()).isFalse();
    enforcer.onTransportActive();
  }
    for (int i = 0; i < LARGE_NUMBER; i++) {
      assertThat(enforcer.pingAcceptable()).isTrue();
    }
      assertThat(enforcer.pingAcceptable()).isTrue();
package io.grpc.internal;
  private FakeTicker ticker = new FakeTicker();
    assertThat(enforcer.pingAcceptable()).isFalse();
  }
  @Test
      ticker.nanoTime += KeepAliveEnforcer.IMPLICIT_PERMIT_TIME_NANOS;
      assertThat(enforcer.pingAcceptable()).isTrue();
    }
    // Should have the maximum number of strikes now
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(false, 0, TimeUnit.NANOSECONDS, ticker);
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(

 *
  @Test
    enforcer.onTransportIdle();
    enforcer.onTransportIdle();
    assertThat(enforcer.pingAcceptable()).isFalse();
  public void negativeTime() {
  @Test
    }
    enforcer.onTransportActive();

    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
      assertThat(enforcer.pingAcceptable()).isTrue();
    ticker.nanoTime += 1;
    }
}
  }
@RunWith(JUnit4.class)

    enforcer.onTransportIdle();
    @Override
/*
    // Should have the maximum number of strikes now
  public void implicitOverridesWhileIdle() {
      assertThat(enforcer.pingAcceptable()).isTrue();
    enforcer.resetCounters();
  }
    enforcer.onTransportActive();
    enforcer.resetCounters();

import static com.google.common.truth.Truth.assertThat;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
  }

    }
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(false, 1, TimeUnit.NANOSECONDS, ticker);
  @Test
 * you may not use this file except in compliance with the License.
    for (int i = 0; i < LARGE_NUMBER; i++) {
    long before = System.nanoTime();
    }
  }
public class KeepAliveEnforcerTest {
  }
  public void startsIdle() {


    ticker.nanoTime = Long.MAX_VALUE;
      assertThat(enforcer.pingAcceptable()).isTrue();

 * Unless required by applicable law or agreed to in writing, software
    enforcer.onTransportActive();
    long after = System.nanoTime();
  @Test
  @Test(expected = NullPointerException.class)
  @Test



/** Unit tests for {@link KeepAliveEnforcer}. */
    }
      ticker.nanoTime += KeepAliveEnforcer.IMPLICIT_PERMIT_TIME_NANOS;
      assertThat(enforcer.pingAcceptable()).isTrue();
    }
  }
    assertThat(returned).isAtMost(after);
    assertThat(enforcer.pingAcceptable()).isFalse();
      assertThat(enforcer.pingAcceptable()).isTrue();
      assertThat(enforcer.pingAcceptable()).isTrue();
    for (int i = 0; i < LARGE_NUMBER; i++) {
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(true, 0, TimeUnit.NANOSECONDS, ticker);
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(true, 1, TimeUnit.NANOSECONDS, ticker);
    enforcer.onTransportIdle();
  @Test
  public void systemTickerIsSystemNanoTime() {
    enforcer.onTransportActive();
  }
    }
  }
    enforcer.onTransportActive();
    for (int i = 0; i < LARGE_NUMBER; i++) {
    KeepAliveEnforcer unused = new KeepAliveEnforcer(true, 1, null);
  public void permitLimitless() {
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(false, 1, TimeUnit.NANOSECONDS, ticker);
    }

  public void strikeOutBecauseRateTooHighWhileActive() {
  @Test
    KeepAliveEnforcer enforcer = new KeepAliveEnforcer(
    assertThat(enforcer.pingAcceptable()).isTrue();
      assertThat(enforcer.pingAcceptable()).isTrue();

