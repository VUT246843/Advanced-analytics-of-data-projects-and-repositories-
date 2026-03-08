    this.state = Preconditions.checkNotNull(state, "state is null");
        "state is TRANSIENT_ERROR. Use forError() instead");
 * distributed under the License is distributed on an "AS IS" BASIS,



   */
 * You may obtain a copy of the License at
public final class ConnectivityStateInfo {
 * limitations under the License.
      return state.toString();
 *
  }
  private final Status status;
  /**
  }
   * <p>If the state is {@code TRANSIENT_FAILURE}, the status is never {@code OK}.  For other

 * you may not use this file except in compliance with the License.
}
    }
import com.google.common.base.Preconditions;
 */
 * Unless required by applicable law or agreed to in writing, software
  }

   *
  }
  public boolean equals(Object other) {
   * Returns the state.
  public String toString() {
 *
  @Override
  }
  @Override
   * states, the status is always {@code OK}.
      return false;
 * Copyright 2016 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
    return state.hashCode() ^ status.hashCode();

   */
   * @throws IllegalArgumentException if {@code state} is {@code TRANSIENT_FAILURE}.
  public int hashCode() {
  }
  public static ConnectivityStateInfo forTransientFailure(Status error) {

    return state;
  private final ConnectivityState state;
    return state + "(" + status + ")";
 * See the License for the specific language governing permissions and
    Preconditions.checkArgument(!error.isOk(), "The error status must not be OK");
    Preconditions.checkArgument(
 * A tuple of a {@link ConnectivityState} and its associated {@link Status}.
    this.status = Preconditions.checkNotNull(status, "status is null");
 * the status is always {@code OK}.
  @Override
    return new ConnectivityStateInfo(state, Status.OK);
  }
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
/**
        state != TRANSIENT_FAILURE,
  public ConnectivityState getState() {
    ConnectivityStateInfo o = (ConnectivityStateInfo) other;
    if (status.isOk()) {
   * Returns an instance for a state that is not {@code TRANSIENT_FAILURE}.
  public Status getStatus() {
    return status;
  }
package io.grpc;
 * <p>If the state is {@code TRANSIENT_FAILURE}, the status is never {@code OK}.  For other states,
  /**
   */
   * Returns the status associated with the state.
    return state.equals(o.state) && status.equals(o.status);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    if (!(other instanceof ConnectivityStateInfo)) {
 *
 *


/*
    return new ConnectivityStateInfo(TRANSIENT_FAILURE, error);
  /**
  private ConnectivityStateInfo(ConnectivityState state, Status status) {
  public static ConnectivityStateInfo forNonError(ConnectivityState state) {
    }
   */
   *
 */
   * Returns an instance for {@code TRANSIENT_FAILURE}, associated with an error status.


