  @Test
 * Tests for {@link StatusRuntimeException}.

  }
  @Test
    assertThat(error.getStackTrace()).asList().containsExactly(element);

/**
  public void internalCtorRemovesStack() {
 * you may not use this file except in compliance with the License.

 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc;
  @Test
 * You may obtain a copy of the License at
  }
    final StackTraceElement element = new StackTraceElement("a", "b", "c", 4);
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *




 * limitations under the License.
  }
  public void normalCtorKeepsStack() {
import org.junit.runners.JUnit4;
  public void extendAndOverridePreservesStack() {
 *
    assertThat(trace).isNotEmpty();
  }
 * See the License for the specific language governing permissions and
        new StatusRuntimeException(Status.CANCELLED, null) {}.getStackTrace();
    StatusRuntimeException error = new StatusRuntimeException(Status.CANCELLED, new Metadata()) {
      @Override
public class StatusRuntimeExceptionTest {
    };
    StackTraceElement[] trace = new StatusRuntimeException(Status.CANCELLED) {}.getStackTrace();
/*
        setStackTrace(new StackTraceElement[]{element});
        new InternalStatusRuntimeException(Status.CANCELLED, null) {}.getStackTrace();

 */
@RunWith(JUnit4.class)
 * Copyright 2018 The gRPC Authors
import static com.google.common.truth.Truth.assertThat;
 *
    StackTraceElement[] trace =

 * Unless required by applicable law or agreed to in writing, software
 */

import org.junit.runner.RunWith;
      }
import org.junit.Test;
}

      public synchronized Throwable fillInStackTrace() {
        return this;
    assertThat(trace).isNotEmpty();
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(trace).isEmpty();
  @Test
  public void extendPreservesStack() {
    StackTraceElement[] trace =
