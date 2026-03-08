/**
  private Random notRandom = new Random() {
import org.junit.Test;
import org.junit.runner.RunWith;
 * Copyright 2015 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
import static org.junit.Assert.assertNotNull;
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  }
  }
    long maxBackoffNanos = 120 * 1000;

    }
 */
  private ExponentialBackoffPolicy policy = new ExponentialBackoffPolicy();
import java.util.Random;
 *
  @Test public void canProvide() {
    assertEquals("max delay not reached", maxBackoffNanos, policy.nextBackoffNanos());
 *
import static org.junit.Assert.assertEquals;
        return; // Success
      }
 * See the License for the specific language governing permissions and
        .setJitter(0)
package io.grpc.internal;
 * Test for {@link ExponentialBackoffPolicy}.
        .setRandom(notRandom);
      if (maxBackoffNanos == policy.nextBackoffNanos()) {
 * You may obtain a copy of the License at
/*
    policy.setMaxBackoffNanos(maxBackoffNanos)



    for (int i = 0; i < 50; i++) {
    }


      return .5;
public class ExponentialBackoffPolicyTest {
    public double nextDouble() {
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertNotNull(new ExponentialBackoffPolicy.Provider().get());
}
 */
 * limitations under the License.

  };
 * Unless required by applicable law or agreed to in writing, software
import org.junit.runners.JUnit4;
    @Override
  public void maxDelayReached() {
