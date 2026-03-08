
abstract class HttpConnectionManager {
  abstract long httpMaxStreamDurationNano();
 */
import static com.google.common.base.Preconditions.checkNotNull;
  // Name of the route configuration to be used for RDS resource discovery.
 *
  @Nullable
      List<VirtualHost> virtualHosts, @Nullable List<NamedFilterConfig> httpFilterConfigs) {
}

    return create(httpMaxStreamDurationNano, rdsName, null, httpFilterConfigs);
  }
    checkNotNull(virtualHosts, "virtualHosts");


        httpFilterConfigs == null ? null : ImmutableList.copyOf(httpFilterConfigs));
 */
 * See the License for the specific language governing permissions and
  @Nullable
 * Copyright 2021 The gRPC Authors
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.auto.value.AutoValue;
  // Total number of nanoseconds to keep alive an HTTP request/response stream.
 * distributed under the License is distributed on an "AS IS" BASIS,

        httpFilterConfigs);
      @Nullable String rdsName, @Nullable List<VirtualHost> virtualHosts,
 * Unless required by applicable law or agreed to in writing, software
  abstract String rdsName();
        httpMaxStreamDurationNano, rdsName,

 * You may obtain a copy of the License at
  }
/*
  abstract ImmutableList<NamedFilterConfig> httpFilterConfigs();
/**
import io.grpc.xds.Filter.NamedFilterConfig;
  private static HttpConnectionManager create(long httpMaxStreamDurationNano,
  @Nullable
import com.google.common.collect.ImmutableList;
    return create(httpMaxStreamDurationNano, null, virtualHosts,
 * HttpConnectionManager is a network filter for proxying HTTP requests.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  abstract ImmutableList<VirtualHost> virtualHosts();

@AutoValue
    checkNotNull(rdsName, "rdsName");
import java.util.List;
      @Nullable List<NamedFilterConfig> httpFilterConfigs) {
 *
    return new AutoValue_HttpConnectionManager(

import javax.annotation.Nullable;
 * you may not use this file except in compliance with the License.
  static HttpConnectionManager forVirtualHosts(long httpMaxStreamDurationNano,

  }
  // List of virtual hosts that make up the route table.
        virtualHosts == null ? null : ImmutableList.copyOf(virtualHosts),
 *     http://www.apache.org/licenses/LICENSE-2.0
  // List of http filter configs. Null if HttpFilter support is not enabled.
      @Nullable List<NamedFilterConfig> httpFilterConfigs) {

  static HttpConnectionManager forRdsName(long httpMaxStreamDurationNano, String rdsName,
package io.grpc.xds;
