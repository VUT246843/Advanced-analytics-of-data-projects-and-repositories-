      @Override
  public void extendAndOverridePreservesStack() {
 *
 *
        setStackTrace(new StackTraceElement[]{element});
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
    StackTraceElement[] trace = new StatusException(Status.CANCELLED) {}.getStackTrace();
    StackTraceElement[] trace =
import org.junit.Test;

}
 *
        new StatusException(Status.CANCELLED, null) {}.getStackTrace();
/**
    assertThat(trace).isNotEmpty();

public class StatusExceptionTest {
package io.grpc;

 * limitations under the License.

    StatusException exception = new StatusException(Status.CANCELLED, new Metadata()) {
    assertThat(exception.getStackTrace()).asList().containsExactly(element);
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
 * See the License for the specific language governing permissions and
  }
import org.junit.runner.RunWith;
    };

/*

  }
  @Test
 */
import static com.google.common.truth.Truth.assertThat;
      }

  public void normalCtorKeepsStack() {

      public synchronized Throwable fillInStackTrace() {
  }
@RunWith(JUnit4.class)
    final StackTraceElement element = new StackTraceElement("a", "b", "c", 4);
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2018 The gRPC Authors
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    assertThat(trace).isNotEmpty();

 * Tests for {@link StatusException}.
import org.junit.runners.JUnit4;
  public void extendPreservesStack() {
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
        return this;
