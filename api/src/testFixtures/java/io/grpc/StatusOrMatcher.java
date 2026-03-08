  }

    this.valueMatcher = valueMatcher;
 *     http://www.apache.org/licenses/LICENSE-2.0
      return "{status=" + statusMatcher + "}";
 * Copyright 2025 The gRPC Authors
  @Override
  public boolean matches(StatusOr<T> statusOr) {
    }
package io.grpc;
/*
  private StatusOrMatcher(ArgumentMatcher<T> valueMatcher, ArgumentMatcher<Status> statusMatcher) {
import static com.google.common.base.Preconditions.checkNotNull;
  private final ArgumentMatcher<Status> statusMatcher;
    return new StatusOrMatcher<T>(checkNotNull(valueMatcher, "valueMatcher"), null);
 * Unless required by applicable law or agreed to in writing, software
    this.statusMatcher = statusMatcher;
      return "{value=" + valueMatcher + "}";
 *
  }
      return valueMatcher.matches(statusOr.getValue());
    if (statusOr.hasValue() != (valueMatcher != null)) {
 * See the License for the specific language governing permissions and

 * Licensed under the Apache License, Version 2.0 (the "License");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public String toString() {
 *
      return false;
/**
 * You may obtain a copy of the License at
  public static <T> StatusOrMatcher<T> hasValue(ArgumentMatcher<T> valueMatcher) {
  public static <T> StatusOrMatcher<T> hasStatus(ArgumentMatcher<Status> statusMatcher) {
  }
 */
    }
  private final ArgumentMatcher<T> valueMatcher;
      return statusMatcher.matches(statusOr.getStatus());
}
public final class StatusOrMatcher<T> implements ArgumentMatcher<StatusOr<T>> {
  }
    } else {
 */

 * you may not use this file except in compliance with the License.
    return new StatusOrMatcher<T>(null, checkNotNull(statusMatcher, "statusMatcher"));
  @Override

 * distributed under the License is distributed on an "AS IS" BASIS,

    } else {
    if (valueMatcher != null) {
      return false;
 * Mockito matcher for {@link StatusOr}.
 * limitations under the License.
import org.mockito.ArgumentMatcher;

    }
  }
 *
    }
    if (valueMatcher != null) {


    if (statusOr == null) {
