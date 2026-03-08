    assertThat(actualTimeNanos).isWithin(10_000_000L).of(expectedTimeNanos);
    // (i,e 10 millisecond tolerance in nanoseconds).
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
    ConcurrentTimeProvider concurrentTimeProvider = new ConcurrentTimeProvider();
}
@RunWith(JUnit4.class)

 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at

    // Get the current time from the ConcurrentTimeProvider
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.

import static com.google.common.truth.Truth.assertThat;
    // Validate the time returned is close to the expected value within a tolerance

import org.junit.Test;
 * Unit tests for {@link ConcurrentTimeProvider}.
  }
  @Test
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
 */
    long actualTimeNanos = concurrentTimeProvider.currentTimeNanos();
 *
 * See the License for the specific language governing permissions and
  public void testConcurrentCurrentTimeNanos() {

    // Get the current time from System for comparison
import org.junit.runner.RunWith;
 *
 * Copyright 2024 The gRPC Authors
import java.util.concurrent.TimeUnit;
public class ConcurrentTimeProviderTest {
/*

package io.grpc.internal;
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    long expectedTimeNanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());

/**
