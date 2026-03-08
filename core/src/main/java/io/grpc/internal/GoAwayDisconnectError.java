 * You may obtain a copy of the License at
   *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
package io.grpc.internal;
    return errorCode.hashCode();
  /**
 *
 * See the License for the specific language governing permissions and
      return false;
@Immutable
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
      return true;
  }
  private final GrpcUtil.Http2Error errorCode;



    if (this == o) {
import javax.annotation.concurrent.Immutable;
      throw new NullPointerException("Http2Error cannot be null for GOAWAY");
 */

  public String toErrorString() {

    if (errorCode == null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
 * limitations under the License.
  @Override
/**
public final class GoAwayDisconnectError implements DisconnectError {
   */
 * Represents a dynamic disconnection due to an HTTP/2 GOAWAY frame.
  @Override

  public GoAwayDisconnectError(GrpcUtil.Http2Error errorCode) {
 * This class is immutable and holds the specific error code from the frame.
 *
    return ERROR_TAG + " " + errorCode.name();
  }
}
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
 */
  }
    return errorCode == goAwayDisconnectError.errorCode;

 * Unless required by applicable law or agreed to in writing, software
   * @param errorCode The specific, non-null HTTP/2 error code (e.g., "NO_ERROR").
/*
  private static final String ERROR_TAG = "GOAWAY";
  @Override
  public boolean equals(Object o) {
 * Copyright 2025 The gRPC Authors
   * Creates a GoAway reason.
    }
 *
    GoAwayDisconnectError goAwayDisconnectError = (GoAwayDisconnectError) o;

  public int hashCode() {
    if (o == null || getClass() != o.getClass()) {
    this.errorCode = errorCode;
