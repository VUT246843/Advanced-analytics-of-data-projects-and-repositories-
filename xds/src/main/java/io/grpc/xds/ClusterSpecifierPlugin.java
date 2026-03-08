
  String[] typeUrls();
 * distributed under the License is distributed on an "AS IS" BASIS,
  interface PluginConfig {
}
import com.google.auto.value.AutoValue;
    static NamedPluginConfig create(String name, PluginConfig config) {

interface ClusterSpecifierPlugin {

/**
      return new AutoValue_ClusterSpecifierPlugin_NamedPluginConfig(name, config);
/*
 * limitations under the License.
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 *
 * Defines the parsing functionality of a ClusterSpecifierPlugin as defined in the Enovy proto
  /**
package io.grpc.xds;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
   * The proto message types supported by this plugin. A plugin will be registered by each of its

    }
  ConfigOrError<? extends PluginConfig> parsePlugin(Message rawProtoMessage);

 * you may not use this file except in compliance with the License.
    abstract String name();
 */
  @AutoValue
    abstract PluginConfig config();
 * Licensed under the Apache License, Version 2.0 (the "License");
  abstract class NamedPluginConfig {

  /** Represents an opaque data structure holding configuration for a ClusterSpecifierPlugin. */
 *
   */
 * api/envoy/config/route/v3/route.proto.

 */

    String typeUrl();
  }
 * Copyright 2021 The gRPC Authors
import com.google.protobuf.Message;
 *
 * See the License for the specific language governing permissions and
   * supported message types.
