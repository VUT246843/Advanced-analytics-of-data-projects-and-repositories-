 * Licensed under the Apache License, Version 2.0 (the "License");
 */
    super(status, trailers);
 *
 */

 *
  public InternalStatusRuntimeException(Status status, @Nullable Metadata trailers) {
  public synchronized Throwable fillInStackTrace() {
 * Copyright 2015 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0

  private static final long serialVersionUID = 0;
 * @see StatusRuntimeException
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
package io.grpc;
 * version of Android.
  }
/**
    return this;
 * limitations under the License.

 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software

/*
 * {@code String, Throwable, boolean, boolean} constructor is not available in the supported
  @Override
 * StatusRuntimeException without stack trace, implemented as a subclass, as the
  }
class InternalStatusRuntimeException extends StatusRuntimeException {
 *
import javax.annotation.Nullable;

