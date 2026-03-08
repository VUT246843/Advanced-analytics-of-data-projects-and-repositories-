

 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
  public void testInstantCurrentTimeNanos() throws Exception {
import org.junit.runners.JUnit4;
    long expectedTimeNanos = TimeUnit.SECONDS.toNanos(instantNow.getEpochSecond())
import java.util.concurrent.TimeUnit;
    // (i,e 1000 millisecond (1 second) tolerance in nanoseconds).

 *
    assertThat(actualTimeNanos).isWithin(1000_000_000L).of(expectedTimeNanos);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import static com.google.common.truth.Truth.assertThat;
 *
public class InstantTimeProviderTest {
package io.grpc.internal;
    // Get the current time from the InstantTimeProvider

    long actualTimeNanos = instantTimeProvider.currentTimeNanos();
import java.time.Instant;
import org.junit.runner.RunWith;
 */

/*
  }

@IgnoreJRERequirement
 * You may obtain a copy of the License at
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
 * Unless required by applicable law or agreed to in writing, software
/**
 * you may not use this file except in compliance with the License.
 * limitations under the License.
 * Unit tests for {@link InstantTimeProvider}.
}
import org.junit.Test;

    // Validate the time returned is close to the expected value within a tolerance
 *
    Instant instantNow = Instant.now();
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
    // Get the current time from Instant for comparison
 */
          + instantNow.getNano();
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
 * Copyright 2024 The gRPC Authors
    InstantTimeProvider instantTimeProvider = new InstantTimeProvider();
