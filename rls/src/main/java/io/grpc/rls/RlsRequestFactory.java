    if (extraKeys.method() != null) {

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 * See the License for the specific language governing permissions and
    ExtraKeys extraKeys = grpcKeyBuilder.extraKeys();
  private final String target;
      grpcKeyBuilder = keyBuilderTable.get("/" + service + "/*");
    this.target = checkNotNull(target, "target");
      Metadata metadata, List<NameMatcher> keyBuilder) {
    checkNotNull(rlsConfig, "rlsConfig");
    }
    Map<String, GrpcKeyBuilder> table = new HashMap<>();
    if (extraKeys.service() != null) {
import io.grpc.rls.RlsProtoData.RouteLookupConfig;
      // if no matching keyBuilder found, fall back to wildcard match (ServiceName/*)
 */
    checkNotNull(service, "service");
  public String toString() {
 * You may obtain a copy of the License at
    }


 */
import io.grpc.rls.RlsProtoData.RouteLookupRequestKey;

import java.util.List;
  }
 *
    return table;
package io.grpc.rls;

        String method = noMethod ? "*" : name.method();
    if (grpcKeyBuilder == null) {
    return rlsRequestHeaders;
 * you may not use this file except in compliance with the License.
        .add("keyBuilderTable", keyBuilderTable)
      rlsRequestHeaders.put(extraKeys.host(), target);
}
      }
  @Override
  @CheckReturnValue
  }
        .add("target", target)
    ImmutableMap.Builder<String, String> rlsRequestHeaders = ImmutableMap.builder();
      rlsRequestHeaders.put(extraKeys.service(), service);
  RouteLookupRequestKey create(String service, String method, Metadata metadata) {
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder.Name;
import com.google.common.collect.ImmutableMap;
  private final Map<String, GrpcKeyBuilder> keyBuilderTable;
    for (NameMatcher nameMatcher : keyBuilder) {
      RouteLookupConfig config) {
  private ImmutableMap.Builder<String, String> createRequestHeaders(
    rlsRequestHeaders.putAll(constantKeys);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Map<String, String> constantKeys = grpcKeyBuilder.constantKeys();
import io.grpc.rls.RlsProtoData.NameMatcher;
final class RlsRequestFactory {
    return MoreObjects.toStringHelper(this)
    }
    }
        createRequestHeaders(metadata, grpcKeyBuilder.headers());
  }
    GrpcKeyBuilder grpcKeyBuilder = keyBuilderTable.get(path);
 * Copyright 2020 The gRPC Authors
import com.google.errorprone.annotations.CheckReturnValue;
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.rls.RlsProtoData.ExtraKeys;
  }
        boolean noMethod = name.method() == null || name.method().isEmpty();
 * limitations under the License.

import static com.google.common.base.Preconditions.checkNotNull;
        if (value != null) {
        String path = "/" + name.service() + "/" + method;
        rlsRequestHeaders.put(nameMatcher.key(), value);
    if (extraKeys.host() != null) {
      String value = null;
          break;
        }
      }
    return RouteLookupRequestKey.create(rlsRequestHeaders.buildOrThrow());
    this.keyBuilderTable = createKeyBuilderTable(rlsConfig);
    if (grpcKeyBuilder == null) {
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder;
        .toString();
      for (String requestHeaderName : nameMatcher.names()) {
import com.google.common.base.MoreObjects;

  RlsRequestFactory(RouteLookupConfig rlsConfig, String target) {
      for (Name name : grpcKeyBuilder.names()) {
    for (GrpcKeyBuilder grpcKeyBuilder : config.grpcKeybuilders()) {
    String path = "/" + service + "/" + method;
    }
/**
 * RouteLookupConfig}.
    }
 * Unless required by applicable law or agreed to in writing, software

  }
      return RouteLookupRequestKey.create(ImmutableMap.of());
 * A RlsRequestFactory creates {@link RouteLookupRequestKey} using key builder map from {@link
      if (value != null) {
      }
        value = metadata.get(Metadata.Key.of(requestHeaderName, Metadata.ASCII_STRING_MARSHALLER));
    ImmutableMap.Builder<String, String> rlsRequestHeaders =
/*
import io.grpc.Metadata;
    checkNotNull(method, "method");
        table.put(path, grpcKeyBuilder);
 *
  /** Creates a {@link RouteLookupRequestKey} for the given request lookup metadata. */
  private static Map<String, GrpcKeyBuilder> createKeyBuilderTable(
import java.util.Map;
      rlsRequestHeaders.put(extraKeys.method(), method);
 *     http://www.apache.org/licenses/LICENSE-2.0


import java.util.HashMap;
