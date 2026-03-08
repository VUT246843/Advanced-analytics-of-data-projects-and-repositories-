 * semantically equivalent to {@link StatusRuntimeException}, except for usage in APIs that promote
}

  }
   * Constructs an exception with both a status.  See also {@link Status#asException()}.
    this(status, null);
   * @since 1.0.0

 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  public final Status getStatus() {
 * distributed under the License is distributed on an "AS IS" BASIS,

    return status;
    super(Status.formatThrowableMessage(status), status.getCause());
/*
 * You may obtain a copy of the License at
   * Constructs an exception with both a status and trailers.  See also
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Returns the received trailers.
  @SuppressWarnings("serial")
  /**
    this.status = status;
   * @since 1.0.0
  public StatusException(Status status, @Nullable Metadata trailers) {
   */
  public final Metadata getTrailers() {
  private static final long serialVersionUID = -660954903976144640L;
   *
 *
   */
 * you may not use this file except in compliance with the License.
   *
   * @since 1.0.0
  }

  private final Metadata trailers;
  /**
   */
/**
   * @since 1.0.0
 *     http://www.apache.org/licenses/LICENSE-2.0
  public StatusException(Status status) {
   */
import javax.annotation.Nullable;
 */
   * Returns the status code as a {@link Status} object.
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software

   * {@link Status#asException(Metadata)}.
 * {@link Status} in Exception form, for propagating Status information via exceptions. This is
  @SuppressWarnings("serial")   // https://github.com/grpc/grpc-java/issues/1913
 */
  /**
 * checked exceptions. gRPC's stubs favor {@code StatusRuntimeException}.
  /**
  @Nullable
    this.trailers = trailers;
package io.grpc;
  private final Status status;

 *
 * limitations under the License.
    return trailers;
 *

 * Copyright 2015 The gRPC Authors
public class StatusException extends Exception {
   *
   *
  }
