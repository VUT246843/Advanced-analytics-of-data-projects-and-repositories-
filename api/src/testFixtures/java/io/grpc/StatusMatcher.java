/**
public final class StatusMatcher implements ArgumentMatcher<Status> {
package io.grpc;
    return statusHasCode(new EqualsMatcher<>(code));
      return obj.toString();
    if (descriptionMatcher != null) {
      return obj.equals(other);
    StringContainsMatcher(String needle) {
  @Override

    }
    }

  private StatusMatcher(
        return false;
    private final T obj;

    this.descriptionMatcher = descriptionMatcher;
 */
 */


 * Unless required by applicable law or agreed to in writing, software
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
      return "contains " + needle;
  public static StatusMatcher statusHasCode(Status.Code code) {
  }

 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  }
      sb.append(", description=");

    private final String needle;
    }
      sb.append(descriptionMatcher);
    return sb.toString();
    }
      return haystack.contains(needle);
 * Copyright 2025 The gRPC Authors
    return andDescription(new EqualsMatcher<>(description));
  public boolean matches(Status status) {
  }


  // Use instead of lambda for better error message.

    return new StatusMatcher(codeMatcher, null);
  public static StatusMatcher statusHasCode(ArgumentMatcher<Status.Code> codeMatcher) {
    }
}
  }
      ArgumentMatcher<Status.Code> codeMatcher,
import org.mockito.ArgumentMatcher;
 * you may not use this file except in compliance with the License.
 *
  }
    return status != null
 * distributed under the License is distributed on an "AS IS" BASIS,

  private final ArgumentMatcher<Status.Code> codeMatcher;
 *     http://www.apache.org/licenses/LICENSE-2.0
    public String toString() {
    return andDescription(new StringContainsMatcher(substring));

    checkState(this.descriptionMatcher == null, "Already has a description matcher");
  public String toString() {
  }
    @Override

    public boolean matches(Object other) {
      this.obj = checkNotNull(obj, "obj");

 * You may obtain a copy of the License at
    return new StatusMatcher(codeMatcher, descriptionMatcher);
  @Override
        && codeMatcher.matches(status.getCode())
  static final class EqualsMatcher<T> implements ArgumentMatcher<T> {
  }
 * Mockito matcher for {@link Status}.
  }
      ArgumentMatcher<String> descriptionMatcher) {
 * limitations under the License.
    }
    sb.append("{code=");

    @Override
    this.codeMatcher = checkNotNull(codeMatcher, "codeMatcher");

 *
    public boolean matches(String haystack) {

  public StatusMatcher andDescription(ArgumentMatcher<String> descriptionMatcher) {
      this.needle = checkNotNull(needle, "needle");
    sb.append(codeMatcher);
      if (haystack == null) {
/*
    StringBuilder sb = new StringBuilder();
  public StatusMatcher andDescriptionContains(String substring) {
    }
  public StatusMatcher andDescription(String description) {
import static com.google.common.base.Preconditions.checkState;

    @Override
 * See the License for the specific language governing permissions and

  static final class StringContainsMatcher implements ArgumentMatcher<String> {
    @Override
 *

import static com.google.common.base.Preconditions.checkNotNull;
    EqualsMatcher(T obj) {
    public String toString() {
        && (descriptionMatcher == null || descriptionMatcher.matches(status.getDescription()));
    sb.append("}");
  private final ArgumentMatcher<String> descriptionMatcher;
