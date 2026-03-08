   * @since 1.0.0
  }
   */
  public final Status getStatus() {
   * @since 1.0.0
   *
public class StatusRuntimeException extends RuntimeException {
 *
   */
    this.trailers = trailers;
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final Metadata trailers;
/*
 * you may not use this file except in compliance with the License.
  @SuppressWarnings("serial")   // https://github.com/grpc/grpc-java/issues/1913
 */
   * Constructs the exception with a status. See also {@link Status#asRuntimeException()}.
 * Unless required by applicable law or agreed to in writing, software
   * @since 1.0.0
    super(Status.formatThrowableMessage(status), status.getCause());
   * @since 1.0.0
   * Status#asRuntimeException(Metadata)}.


}
    return status;
  private static final long serialVersionUID = 1950934672280720624L;

 * See the License for the specific language governing permissions and
   *
  /**
   * Returns the status code as a {@link Status} object.
   */

 *
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    return trailers;

 * limitations under the License.
 *
  public final Metadata getTrailers() {
package io.grpc;
  @Nullable
 *
  }
 * You may obtain a copy of the License at
   *
  @SuppressWarnings("serial")

 * Licensed under the Apache License, Version 2.0 (the "License");

  public StatusRuntimeException(Status status, @Nullable Metadata trailers) {
 * Copyright 2015 The gRPC Authors
    this.status = status;
   *
  /**
  }
 * @see StatusException
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  /**
   * Returns the received trailers.
/**
   */
    this(status, null);
 * {@link Status} in RuntimeException form, for propagating Status information via exceptions.
  public StatusRuntimeException(Status status) {
   * Constructs the exception with both a status and trailers. See also {@link
  /**
  private final Status status;
import javax.annotation.Nullable;
