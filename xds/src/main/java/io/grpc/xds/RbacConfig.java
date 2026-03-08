import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthConfig;
  @Nullable
 *
 *
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import com.google.auto.value.AutoValue;
package io.grpc.xds;
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
  }
 * Unless required by applicable law or agreed to in writing, software
  abstract AuthConfig authConfig();
@AutoValue
  public final String typeUrl() {
abstract class RbacConfig implements FilterConfig {
    return new AutoValue_RbacConfig(authConfig);
 * Copyright 2021 The gRPC Authors


/** Rbac configuration for Rbac filter. */

    return RbacFilter.TYPE_URL;
 * limitations under the License.
/*
 */

import io.grpc.xds.Filter.FilterConfig;
  static RbacConfig create(@Nullable AuthConfig authConfig) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
}

 * You may obtain a copy of the License at
import javax.annotation.Nullable;
