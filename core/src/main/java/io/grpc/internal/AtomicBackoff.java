      if (swapped) {
  public final class State {
 */
 *
 */

  }
  public AtomicBackoff(String name, long value) {
    }
  }
    public long get() {

      // Even if swapped is false, the current value should be at least as large as newValue
        log.log(Level.WARNING, "Increased {0} to {1}", new Object[] {name, newValue});
    private State(long value) {
    }
    private final long savedValue;
     * Causes future invocations of {@link AtomicBackoff#getState} to have a value at least double
     * this state's value. Subsequent calls to this method will not increase the value further.
 * limitations under the License.
 *
    this.value.set(value);
      }

     */
  @ThreadSafe


 * A {@code long} atomically updated due to errors caused by the value being too small.
  /** Construct an atomic with initial value {@code value}. {@code name} is used for logging. */

    public void backoff() {
  /** Returns the current state. The state instance's value does not change of time. */
 * You may obtain a copy of the License at

  private final String name;
  private final AtomicLong value = new AtomicLong();
  public State getState() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.internal;

    Preconditions.checkArgument(value > 0, "value must be positive");
      // Use max to handle overflow
 * Unless required by applicable law or agreed to in writing, software
      boolean swapped = value.compareAndSet(savedValue, newValue);
 * See the License for the specific language governing permissions and
    return new State(value.get());
import java.util.logging.Level;
 * Licensed under the Apache License, Version 2.0 (the "License");

      assert value.get() >= newValue;

 * you may not use this file except in compliance with the License.
    this.name = name;
/**
      long newValue = Math.max(savedValue * 2, savedValue);
import java.util.logging.Logger;
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
import com.google.common.base.Preconditions;
public final class AtomicBackoff {
  private static final Logger log = Logger.getLogger(AtomicBackoff.class.getName());
      this.savedValue = value;
    /**
  }
    }
 * Copyright 2017 The gRPC Authors
 *
import java.util.concurrent.atomic.AtomicLong;
@ThreadSafe
      return savedValue;
 *     http://www.apache.org/licenses/LICENSE-2.0
}
import javax.annotation.concurrent.ThreadSafe;
