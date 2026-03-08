
    Duration duration = Duration.ofSeconds(10);
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    Duration duration = Duration.ofSeconds(-3);
@IgnoreJRERequirement
    assertEquals(expected, TimeUtils.convertToNanos(duration));
    long expected = -3 * 1_000_000_000L;
  }

 * you may not use this file except in compliance with the License.
import org.junit.Test;



  public void testConvertNegativeDuration() {
  public void testConvertTooLargeDuration() {
import org.junit.runners.JUnit4;
/** Unit tests for {@link TimeUtils}. */

import org.junit.runner.RunWith;
    Duration duration = Duration.ofSeconds(Long.MAX_VALUE / 1_000_000_000L + 1);
import static org.junit.Assert.assertEquals;
/*
package io.grpc;
 */
import java.time.Duration;

  }
 * You may obtain a copy of the License at
    assertEquals(expected, TimeUtils.convertToNanos(duration));
  public void testConvertTooLargeNegativeDuration() {

 * Copyright 2024 The gRPC Authors
  @Test
 * limitations under the License.
    assertEquals(Long.MIN_VALUE, TimeUtils.convertToNanos(duration));
    long expected = 10 * 1_000_000_000L;
}
@RunWith(JUnit4.class)
 *

 *
    assertEquals(Long.MAX_VALUE, TimeUtils.convertToNanos(duration));

 * distributed under the License is distributed on an "AS IS" BASIS,

    Duration duration = Duration.ofSeconds(Long.MIN_VALUE / 1_000_000_000L - 1);
 *
public class TimeUtilsTest {
  @Test
  }
 * Unless required by applicable law or agreed to in writing, software
  @Test
 * See the License for the specific language governing permissions and
  public void testConvertNormalDuration() {
  @Test
