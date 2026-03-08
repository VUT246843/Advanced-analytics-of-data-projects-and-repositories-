    AtomicBackoff backoff = new AtomicBackoff("test", 8);
  }

    state.backoff();
 * Copyright 2017 The gRPC Authors
    state2.backoff();
  @Test

    assertEquals(12, backoff.getState().get());
 * limitations under the License.
    assertEquals(8, state.get());
    AtomicBackoff.State state = backoff.getState();
    AtomicBackoff backoff = new AtomicBackoff("test", 8);
  @Test
  public void backoff_delayed() {
    try {
@RunWith(JUnit4.class)
  @Test
  }
  @Test
  public void mustBePositive() {
    backoff.getState().backoff();
    assertEquals(24, backoff.getState().get());
/** Unit tests for {@link AtomicBackoff}. */
    assertEquals(16, backoff.getState().get());


  @Test
    // It would also be okay if it became MAX_VALUE



    // Shouldn't decrease value

 * Licensed under the Apache License, Version 2.0 (the "License");
    assertEquals(26, backoff.getState().get());

 *     http://www.apache.org/licenses/LICENSE-2.0
  public void largeLong() {
    }
  @Test
/*
    assertEquals(tooLarge, backoff.getState().get());
    assertEquals(6, backoff.getState().get());
 * See the License for the specific language governing permissions and
    state1.backoff();
    AtomicBackoff backoff = new AtomicBackoff("test", 3);
    AtomicBackoff backoff = new AtomicBackoff("test", 8);
    AtomicBackoff backoff = new AtomicBackoff("test", 8);
package io.grpc.internal;
    long tooLarge = Long.MAX_VALUE - 100;
    assertEquals(16, backoff.getState().get());
    state.backoff(); // Nothing happens the second time
import static org.junit.Assert.assertEquals;

  public void backoff_twiceForEquivalentState_noChange() {

 * you may not use this file except in compliance with the License.
    backoff.getState().backoff();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
      fail();
    assertEquals(32, backoff.getState().get());
    AtomicBackoff backoff = new AtomicBackoff("test", tooLarge);
import org.junit.runner.RunWith;
 */
  public void backoff_doesNotChangeStateGet() {
  }
  @Test
    backoff.getState().backoff();
    backoff.getState().backoff();
import org.junit.Test;
    AtomicBackoff.State state1 = backoff.getState();
    assertEquals(8, state.get());
    backoff = new AtomicBackoff("test", 13);
  }
 * Unless required by applicable law or agreed to in writing, software
  public void backoff_oncePerState() {
    assertEquals(8, state.get());
    assertEquals(8, state.get());
 *
    AtomicBackoff.State state2 = backoff.getState();
  }
    state.backoff();
  }

}
    assertEquals(32, backoff.getState().get());

import static org.junit.Assert.fail;
public class AtomicBackoffTest {
 *

      new AtomicBackoff("test", 0);
    backoff.getState().backoff();
  }

    // Don't use MAX_VALUE because it is easy to check for explicitly
    state.backoff();
  public void backoff_doubles() {
    backoff.getState().backoff();
    assertEquals(16, backoff.getState().get());
 *
    } catch (IllegalArgumentException expected) {
import org.junit.runners.JUnit4;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    backoff.getState().backoff();
    AtomicBackoff.State state = backoff.getState();
    AtomicBackoff.State state = backoff.getState();
