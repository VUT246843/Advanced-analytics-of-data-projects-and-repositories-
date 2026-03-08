 *
  @Internal
    return new InternalStatusRuntimeException(status, trailers);
/**
 *
  @Internal



   */
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
  public static final Metadata.Key<Status> CODE_KEY = Status.CODE_KEY;
 * See the License for the specific language governing permissions and
  /**

 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
      @Nullable Metadata trailers) {

 * you may not use this file except in compliance with the License.
   * Create a new {@link StatusRuntimeException} skipping the filling of the stack trace.
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static StatusRuntimeException asRuntimeExceptionWithoutStacktrace(Status status,
  /**
 * Copyright 2017 The gRPC Authors
 * limitations under the License.
  public static final Metadata.Key<String> MESSAGE_KEY = Status.MESSAGE_KEY;
import javax.annotation.Nullable;
 * Accesses internal data.  Do not use this.
public final class InternalStatus {
@Internal
package io.grpc;
}
   */
  }
   * Key to bind status message to trailing metadata.
/*

   * Key to bind status code to trailing metadata.
 */
  private InternalStatus() {}
   */
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Internal
