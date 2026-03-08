 * Licensed under the Apache License, Version 2.0 (the "License");

final class FilterRegistry {
 */
  private final Map<String, Filter.Provider> supportedFilters = new HashMap<>();
 *
 *
/**
              new FaultFilter.Provider(),
  }
              new RbacFilter.Provider(),
    for (Filter.Provider filter : filters) {
 * by any of the {@link Filter.Provider#typeUrls() type URLs}.
import java.util.Map;
 * you may not use this file except in compliance with the License.
}
    }
              new RouterFilter.Provider(),
    return this;
/*
        supportedFilters.put(typeUrl, filter);
 */
      instance = newRegistry().register(

import javax.annotation.Nullable;
  static FilterRegistry newRegistry() {
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,

  static synchronized FilterRegistry getDefaultRegistry() {
              new GcpAuthenticationFilter.Provider());
import java.util.HashMap;
    return instance;

import com.google.common.annotations.VisibleForTesting;
  @VisibleForTesting
 * Copyright 2021 The gRPC Authors
    return supportedFilters.get(typeUrl);
  private static FilterRegistry instance;
 *

 * A registry for all supported {@link Filter}s. Filters can be queried from the registry
package io.grpc.xds;

 * limitations under the License.
  Filter.Provider get(String typeUrl) {
      for (String typeUrl : filter.typeUrls()) {

      }

  FilterRegistry register(Filter.Provider... filters) {
    return new FilterRegistry();
  @VisibleForTesting
  }
 * You may obtain a copy of the License at
  }
    if (instance == null) {
 * See the License for the specific language governing permissions and
  private FilterRegistry() {}
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
  @Nullable

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
