
  final String errorDetail;
    this.errorDetail = null;
package io.grpc.xds;
/*
 */
 *
}
   * Returns a {@link ConfigOrError} for the successfully converted data object.
  /**
 * Copyright 2021 The gRPC Authors
    this.errorDetail = checkNotNull(errorDetail, "errorDetail");
 * you may not use this file except in compliance with the License.
// TODO(zdapeng): Unify with ClientXdsClient.StructOrError, or just have parseFilterConfig() throw


 *
  private ConfigOrError(T config) {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  final T config;
 *

//     certain types of Exception.
   * Returns a {@link ConfigOrError} for the failure to convert the data object.

final class ConfigOrError<T> {
 * limitations under the License.
  static <T> ConfigOrError<T> fromError(String errorDetail) {
 * See the License for the specific language governing permissions and
  static <T> ConfigOrError<T> fromConfig(T config) {

  }
  }
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");

  /**
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    this.config = checkNotNull(config, "config");
    return new ConfigOrError<>(errorDetail);
import static com.google.common.base.Preconditions.checkNotNull;
    this.config = null;
    return new ConfigOrError<>(config);

 *     http://www.apache.org/licenses/LICENSE-2.0
  private ConfigOrError(String errorDetail) {
   */
 * You may obtain a copy of the License at
