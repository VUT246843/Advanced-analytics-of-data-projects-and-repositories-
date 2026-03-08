  @Override
      try {
 * Licensed under the Apache License, Version 2.0 (the "License");
        Map<String, ?> jsonMap = (Map<String, ?>) JsonParser.parse(jsonString);
import com.google.auto.value.AutoValue;
  @SuppressWarnings("unchecked")
  public String[] typeUrls() {
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override
import com.google.protobuf.InvalidProtocolBufferException;
  static final RouteLookupServiceClusterSpecifierPlugin INSTANCE =
                Class.forName("io.grpc.lookup.v1.RouteLookupClusterSpecifier");

 * You may obtain a copy of the License at
    }
import java.util.Map;
 *
      }
  }
      } catch (IOException e) {
      String jsonString = MessagePrinter.INSTANCE.print(configProto);
      return ConfigOrError.fromError("Error parsing RouteLookupConfig: " + e);


            (Class<? extends Message>)
    }
      return new AutoValue_RouteLookupServiceClusterSpecifierPlugin_RlsPluginConfig(
    } catch (RuntimeException e) {
    if (!(rawProtoMessage instanceof Any)) {
      Class<? extends Message> protoClass;
    };
  @Override
    return new String[] {
    try {

    abstract ImmutableMap<String, ?> config();
 * Unless required by applicable law or agreed to in writing, software
          ImmutableMap.copyOf(config));
      } catch (ClassNotFoundException e) {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.io.IOException;
      Message configProto;
      }
 * distributed under the License is distributed on an "AS IS" BASIS,
      return ConfigOrError.fromError("Invalid config type: " + rawProtoMessage.getClass());
 * limitations under the License.
        return ConfigOrError.fromError(
  abstract static class RlsPluginConfig implements PluginConfig {
}
    }

  public ConfigOrError<RlsPluginConfig> parsePlugin(Message rawProtoMessage) {

/** The ClusterSpecifierPlugin for RouteLookup policy. */
  }
    public String typeUrl() {
      new RouteLookupServiceClusterSpecifierPlugin();
      } catch (InvalidProtocolBufferException e) {

        return ConfigOrError.fromError("Invalid proto: " + e);
 *
        protoClass =
import com.google.common.collect.ImmutableMap;
        configProto = anyMessage.unpack(protoClass);

  @AutoValue
import io.grpc.internal.JsonUtil;
  private static final String TYPE_URL =
import com.google.protobuf.Any;

 * Copyright 2021 The gRPC Authors
        return ConfigOrError.fromError("Dependency for 'io.grpc:grpc-rls' is missing: " + e);
        Map<String, ?> config = JsonUtil.getObject(jsonMap, "routeLookupConfig");
      try {
      "type.googleapis.com/grpc.lookup.v1.RouteLookupClusterSpecifier";
  }
import io.grpc.internal.JsonParser;
    }
package io.grpc.xds;
    static RlsPluginConfig create(Map<String, ?> config) {
 */
      }
        return ConfigOrError.fromConfig(RlsPluginConfig.create(config));
 * you may not use this file except in compliance with the License.

      Any anyMessage = (Any) rawProtoMessage;
            "Unable to parse RouteLookupClusterSpecifier: " + jsonString);

      try {
  private RouteLookupServiceClusterSpecifierPlugin() {}
      return TYPE_URL;
import com.google.protobuf.Message;
        TYPE_URL,

final class RouteLookupServiceClusterSpecifierPlugin implements ClusterSpecifierPlugin {
/*
