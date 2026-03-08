  /**

/*
  @VisibleForTesting
   */
    return new StructOrError<>(struct);
  public static <T> StructOrError<T> fromError(String errorDetail) {
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,

  /**
 * Copyright 2024 The gRPC Authors
   */
 * limitations under the License.
  /**
/** An object or a String error. */

final class StructOrError<T> {
    this.struct = null;


  private final T struct;
 * Unless required by applicable law or agreed to in writing, software
}
  private StructOrError(String errorDetail) {
  * Returns a {@link StructOrError} for the successfully converted data object.
  }

   * Returns a {@link StructOrError} for the failure to convert the data object.
    this.struct = checkNotNull(struct, "struct");
  }



 *
  @VisibleForTesting
 * You may obtain a copy of the License at
import com.google.common.annotations.VisibleForTesting;
 * you may not use this file except in compliance with the License.
  private StructOrError(T struct) {
  /**
    return errorDetail;
   * Returns struct if exists, otherwise null.
package io.grpc.xds;
    this.errorDetail = checkNotNull(errorDetail, "errorDetail");
 */
    return struct;
  public static <T> StructOrError<T> fromStruct(T struct) {

  @Nullable
  @Nullable
 *     http://www.apache.org/licenses/LICENSE-2.0

  public T getStruct() {
  public String getErrorDetail() {
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Returns error detail if exists, otherwise null.
    return new StructOrError<>(errorDetail);

  }
import static com.google.common.base.Preconditions.checkNotNull;
  }
   */
  private final String errorDetail;
  }
import javax.annotation.Nullable;
    this.errorDetail = null;
  }
  */
 *
