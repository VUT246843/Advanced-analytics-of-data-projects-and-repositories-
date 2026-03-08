  }
  ClusterSpecifierPlugin get(String typeUrl) {
package io.grpc.xds;
    }
    return this;
  }
 * you may not use this file except in compliance with the License.
 * Copyright 2021 The gRPC Authors

 * limitations under the License.

    if (instance == null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
      }
  @VisibleForTesting
    return instance;
  private final Map<String, ClusterSpecifierPlugin> supportedPlugins = new HashMap<>();
 * Unless required by applicable law or agreed to in writing, software
}
 *
/*

        supportedPlugins.put(typeUrl, plugin);

    for (ClusterSpecifierPlugin plugin : plugins) {

 * distributed under the License is distributed on an "AS IS" BASIS,
  @VisibleForTesting


      instance = newRegistry().register(RouteLookupServiceClusterSpecifierPlugin.INSTANCE);
import java.util.HashMap;
 * See the License for the specific language governing permissions and
import java.util.Map;
 *

  static synchronized ClusterSpecifierPluginRegistry getDefaultRegistry() {
      for (String typeUrl : plugin.typeUrls()) {
import javax.annotation.Nullable;
  }
final class ClusterSpecifierPluginRegistry {
 * Licensed under the Apache License, Version 2.0 (the "License");
    return supportedPlugins.get(typeUrl);
  private ClusterSpecifierPluginRegistry() {}
  @Nullable

    }
 * You may obtain a copy of the License at
    return new ClusterSpecifierPluginRegistry();
  private static ClusterSpecifierPluginRegistry instance;
  static ClusterSpecifierPluginRegistry newRegistry() {
  }
  ClusterSpecifierPluginRegistry register(ClusterSpecifierPlugin... plugins) {
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.annotations.VisibleForTesting;
