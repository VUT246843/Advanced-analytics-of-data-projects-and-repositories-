      throw new IllegalArgumentException(
  private InternalRbacFilter() {}
        String.format("Failed to parse Rbac policy: %s", filterConfig.errorDetail));

 */
    return new RbacFilter.Provider().newInstance("internalRbacFilter")
  }
package io.grpc.xds;
/** This class exposes some functionality in RbacFilter to other packages. */
 *

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


  public static ServerInterceptor createInterceptor(RBAC rbac) {
 *
    if (filterConfig.errorDetail != null) {
    }
 * Unless required by applicable law or agreed to in writing, software
public final class InternalRbacFilter {
    ConfigOrError<RbacConfig> filterConfig = RbacFilter.Provider.parseRbacConfig(rbac);
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
}
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
import io.grpc.ServerInterceptor;

        .buildServerInterceptor(filterConfig.config, null);
  /** Parses RBAC filter config and creates AuthorizationServerInterceptor. */
 * See the License for the specific language governing permissions and
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC;
 *
 * You may obtain a copy of the License at
 * Copyright 2021 The gRPC Authors
@Internal
 * limitations under the License.
import io.grpc.Internal;
