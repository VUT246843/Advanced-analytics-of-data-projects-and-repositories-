  /**
          }
 * Copyright 2026 The gRPC Authors
  /** A functional interface representing a standard gRPC feature flag setter. */
   */
    }
/*
 *
            System.clearProperty(key);
 * the duration of the current test case.
 *
    toRunAfter.push(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      throw toThrow;
 * you may not use this file except in compliance with the License.
   * unconditionally restored when the test completes.
  protected void after() {
          toThrow = e;

 *
   * Sets java system property 'key' to 'value' and arranges for its previous value to be
   */
        }
   * Sets a global feature flag to 'value' using 'setter' and arranges for its previous value to be
 * Unless required by applicable law or agreed to in writing, software
  }
    String oldValue = System.setProperty(key, value);
  }

/**

        () -> {
  }
   * unconditionally restored when the test completes.
import org.junit.rules.ExternalResource;
 * See the License for the specific language governing permissions and
    RuntimeException toThrow = null;

    toRunAfter.push(() -> setter.set(oldValue));
   * Clears java system property 'key' and arranges for its previous value to be unconditionally
      }
      } catch (RuntimeException e) {
    if (toThrow != null) {
}
  @Override
 * You may obtain a copy of the License at
    T set(T val);
import java.util.Deque;
        toRunAfter.pop().run();

 */
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
        } else {
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
      try {
import javax.annotation.Nullable;

import java.util.ArrayDeque;
  }
  public <T> void setFlagForTest(SetterMethod<T> setter, T value) {
    restoreSystemPropertyAfterTest(key, oldValue);
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc;

    /** Sets a flag for testing and returns its previous value. */
        if (toThrow == null) {
 * A {@link org.junit.rules.TestRule} that lets you set one or more feature flags just for
 *
   */
    restoreSystemPropertyAfterTest(key, oldValue);
  public void clearSystemPropertyForTest(String key) {
          toThrow.addSuppressed(e);
    while (!toRunAfter.isEmpty()) {
  /**
  public void setSystemPropertyForTest(String key, String value) {
   * restored when the test completes.
  private final Deque<Runnable> toRunAfter = new ArrayDeque<>();
  private void restoreSystemPropertyAfterTest(String key, @Nullable String oldValue) {
    }
    final T oldValue = setter.set(value);
          if (oldValue == null) {
          } else {

  /**
  }
            System.setProperty(key, oldValue);
    String oldValue = System.clearProperty(key);
 * <p>Flags and other global variables must be reset to ensure no state leaks across tests.

        });
  public interface SetterMethod<T> {
public final class FlagResetRule extends ExternalResource {
  }
