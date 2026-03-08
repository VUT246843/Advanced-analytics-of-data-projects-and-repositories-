      return true;
    }
    }
    public RouterFilter newInstance(String name) {

      return ConfigOrError.fromConfig(ROUTER_CONFIG);
 * Router filter implementation. Currently this filter does not parse any field in the config.
 * Unless required by applicable law or agreed to in writing, software
      "type.googleapis.com/envoy.extensions.filters.http.router.v3.Router";
  private static final RouterFilter INSTANCE = new RouterFilter();
 * distributed under the License is distributed on an "AS IS" BASIS,
    public ConfigOrError<? extends FilterConfig> parseFilterConfig(Message rawProtoMessage) {
      return TYPE_URL;
        Message rawProtoMessage) {
    public String typeUrl() {

 * Copyright 2021 The gRPC Authors

      return ConfigOrError.fromError("Router Filter should not have override config");
    @Override
}
 *     http://www.apache.org/licenses/LICENSE-2.0

 * Licensed under the Apache License, Version 2.0 (the "License");
      return new String[]{TYPE_URL};
      return "ROUTER_CONFIG";
    @Override
package io.grpc.xds;
 */
    }
    }
    public boolean isServerFilter() {
    public ConfigOrError<? extends FilterConfig> parseFilterConfigOverride(
    @Override
  static final class Provider implements Filter.Provider {
  static final String TYPE_URL =
      return true;
    public String toString() {
  private RouterFilter() {}
/*


final class RouterFilter implements Filter {
/**
    }

    @Override

 * You may obtain a copy of the License at
 *

    @Override
import com.google.protobuf.Message;
 * See the License for the specific language governing permissions and
 *
    @Override
 * limitations under the License.

    }
    public String[] typeUrls() {
  }
 * you may not use this file except in compliance with the License.
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Override
    }
    }



    public boolean isClientFilter() {
      return INSTANCE;
 *
  };
  static final FilterConfig ROUTER_CONFIG = new FilterConfig() {
 */
