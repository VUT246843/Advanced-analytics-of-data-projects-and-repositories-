   * Returns the value if set or throws exception if there is no value set. This method is meant
    if (status != null) {
    StatusOr<?> otherStatus = (StatusOr<?>) other;
/*
 * Copyright 2024 The gRPC Authors
      return false;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  public boolean equals(Object other) {
      return false;
  }
  public static <T> StatusOr<T> fromStatus(Status status) {

 */
    return result;

import javax.annotation.Nullable;

 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc;
  }
   */
    ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
import static com.google.common.base.Preconditions.checkArgument;
public class StatusOr<T> {
    if (status == null) {
    return Objects.hashCode(status, value);
    return stringHelper.toString();

    }
   * in the future.
  public Status getStatus() {
    return status == null;
    return Objects.equal(status, otherStatus.status);
  }

  private StatusOr(Status status, T value) {
  /** Construct from a non-Ok status. */

import com.google.common.base.MoreObjects;
}
  }

      throw new IllegalStateException("No value present.");
import com.google.common.base.MoreObjects.ToStringHelper;
    }
 * Unless required by applicable law or agreed to in writing, software
  }

   * to be called after checking the return value of hasValue() first.
    this.value = value;
 * Licensed under the Apache License, Version 2.0 (the "License");
import static com.google.common.base.Preconditions.checkNotNull;
    }
    this.status = status;
    return status == null ? Status.OK : status;
    checkArgument(!status.isOk(), "cannot use OK status: %s", status);
  public String toString() {
   * Instead, do comparison based on their Code with {@link Status#getCode}.  The description and
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
   * cause of the Status are unlikely to be stable, and additional fields may be added to Status
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/11563")

   * {@link Status#equals} which just does a reference equality check because equality on
  }
    } else {
    return value;
  @Override
  }
      return Objects.equal(value, otherStatus.value);
    if (hasValue() != otherStatus.hasValue()) {
      stringHelper.add("error", status);
  @Override
    StatusOr<T> result = new StatusOr<T>(checkNotNull(status, "status"), null);
  public static <T> StatusOr<T> fromValue(T value) {
    StatusOr<T> result = new StatusOr<T>(null, value);
  @Override
 * limitations under the License.
    if (!(other instanceof StatusOr)) {
  }


  @Nullable
 *
/** Either a Status or a value. */

  public int hashCode() {
    }
  public T getValue() {
  /** Returns the status. If there is a value (which can be null), returns OK. */
import com.google.common.base.Objects;
  /**
  /** Returns whether there is a value. */
      stringHelper.add("value", value);

  /** Construct from a value. */
 *
    if (hasValue()) {
  private final T value;
    }
 * You may obtain a copy of the License at
   */
  public boolean hasValue() {
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Note that StatusOr containing statuses, the equality comparision is delegated to
  private final Status status;
  }
  /**
    return result;
   * Statuses is not well defined.
