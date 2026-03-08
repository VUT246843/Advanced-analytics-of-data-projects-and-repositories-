    assertThat(throttler.getThrottleProbability(fakeTicker.read()))
        1250 - (fakeClock.currentTimeMillis() - startTime), TimeUnit.MILLISECONDS);
    assertThat(throttler.throttledStat.get(fakeTicker.read())).isEqualTo(0L);
  /**
    // Request 1, allowed by all.
    assertThat(throttler.requestStat.get(fakeTicker.read()))
    assertThat(throttler.throttledStat.get(fakeTicker.read())).isEqualTo(2L);
    assertThat(throttler.requestStat.get(fakeTicker.read()))
  private final Ticker fakeTicker = fakeClock.getTicker();
  private final FakeClock fakeClock = new FakeClock();

        .isWithin(TOLERANCE).of(0.0f);
      new AdaptiveThrottler.Builder()
import org.junit.runner.RunWith;

        .isWithin(TOLERANCE)
    assertThat(throttler.throttledStat.get(fakeTicker.read())).isEqualTo(3L);
    fakeClock.forwardTime(1L, TimeUnit.MILLISECONDS);
    fakeClock.forwardTime(500 - (fakeClock.currentTimeMillis() - startTime),
import org.junit.Test;

    assertThat(fakeClock.getTicker().read()).isEqualTo(TimeUnit.MILLISECONDS.toNanos(-300));
 * Licensed under the Apache License, Version 2.0 (the "License");

          .setRatioForAccepts(1.0f)
    assertThat(throttler.throttledStat.get(fakeTicker.read())).isEqualTo(2L);
  }
        .of(2.0f / 3.0f);
public class AdaptiveThrottlerTest {
    // Request 4, throttled by client.
  @Test

    assertThat(throttler.requestStat.get(fakeTicker.read())).isEqualTo(3L);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
  private static final float TOLERANCE = 0.0001f;
    long startTime = fakeClock.currentTimeMillis();
    assertThat(throttler.throttledStat.get(fakeTicker.read()))
   * is correctly handled and then when the value transitions from negative to positive that things
    fakeClock.forwardTime(
    assertThat(throttler.requestStat.get(fakeTicker.read())).isEqualTo(2L);
import io.grpc.internal.FakeClock;
  public void shouldThrottle() {
    throttler.registerBackendResponse(true);
        .isEqualTo(2L);
        .isWithin(TOLERANCE)
          .setHistorySeconds(1)
    assertThat(throttler.getThrottleProbability(fakeTicker.read()))
          .build();


  public void negativeTickerValues() {
   */

    assertThat(throttler.getThrottleProbability(fakeTicker.read()))
    assertThat(throttler.shouldThrottle(0.4f)).isFalse();
import org.junit.runners.JUnit4;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
        .isWithin(TOLERANCE)
import static com.google.common.truth.Truth.assertThat;

        .isWithin(TOLERANCE).of(0.0f);
    fakeClock.forwardTime(1L, TimeUnit.MILLISECONDS);
    throttler.registerBackendResponse(true);
    assertThat(throttler.shouldThrottle(0.4f)).isFalse();
 * Copyright 2020 The gRPC Authors
        TimeUnit.MILLISECONDS);
 * distributed under the License is distributed on an "AS IS" BASIS,
        .of(3.0f / 5.0f);
    assertThat(throttler.requestStat.get(fakeTicker.read())).isEqualTo(4L);

    // Skip to half second mark from the beginning (half the duration).
        .isWithin(TOLERANCE)

}
          .setRequestsPadding(1)
    assertThat(throttler.shouldThrottle(0.4f)).isTrue();
 * you may not use this file except in compliance with the License.
    assertThat(throttler.requestStat.get(fakeTicker.read())).isEqualTo(0L);
 * You may obtain a copy of the License at


 *
    fakeClock.forwardTime(-1 * rewindAmount, TimeUnit.NANOSECONDS);

 *
        .isEqualTo(1L);
        .isEqualTo(1L);
    // initial states

    throttler.registerBackendResponse(false);
    // Request 3, throttled by backend
   * Check that when the ticker returns a negative value for now that the slot detection logic
  private final AdaptiveThrottler throttler =


  @Test
          .setTicker(fakeTicker)
package io.grpc.rls;

    assertThat(throttler.throttledStat.get(fakeTicker.read())).isEqualTo(0L);
    long rewindAmount = TimeUnit.MILLISECONDS.toNanos(300) + fakeClock.getTicker().read();
 *
        .of(1.0f / 3.0f);
   * continue to work correctly.
    fakeClock.forwardTime(1L, TimeUnit.MILLISECONDS);
    // Skip to the point where only requests 3 and 4 are visible.
  }
    assertThat(throttler.shouldThrottle(0.4f)).isFalse();
/*
 */
import java.util.concurrent.TimeUnit;
        .of(2.0f / 4.0f);
    shouldThrottle();

    assertThat(throttler.getThrottleProbability(fakeTicker.read()))
import com.google.common.base.Ticker;
    // Request 2, throttled by backend
    assertThat(throttler.getThrottleProbability(fakeTicker.read()))
@RunWith(JUnit4.class)
    fakeClock.forwardTime(1L, TimeUnit.MILLISECONDS);
 * Unless required by applicable law or agreed to in writing, software
    assertThat(throttler.getThrottleProbability(fakeTicker.read()))
