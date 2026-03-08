      this.filterMetadata = ImmutableMap.copyOf(filterMetadata);

    return XdsLbPolicies.CLUSTER_IMPL_POLICY_NAME;
  static final class ClusterImplConfig {
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
    final List<DropOverload> dropCategories;
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.List;
    return ConfigOrError.fromError(
          .add("dropCategories", dropCategories)
import java.util.Map;
        List<DropOverload> dropCategories, Object childConfig,
    // Name of the cluster.
import io.grpc.LoadBalancerProvider;
/*
 * You may obtain a copy of the License at

      this.cluster = checkNotNull(cluster, "cluster");

    final Map<String, Struct> filterMetadata;
    }

    @Nullable
    return true;
  @Override
      this.lrsServerInfo = lrsServerInfo;
  }
    // Drop configurations.
 * you may not use this file except in compliance with the License.
  @Override
  @Override
    final Object childConfig;
 */
import io.grpc.Internal;
      CallOptions.Key.createWithDefault("io.grpc.xds.internalFilterMetadataConsumer", (m) -> { });
    final BackendMetricPropagation backendMetricPropagation;
  }
    @Override
    @Nullable
      this.tlsContext = tlsContext;
  }
  public boolean isAvailable() {
  public LoadBalancer newLoadBalancer(Helper helper) {
import io.grpc.CallOptions;
 *
}
    }

 * Licensed under the Apache License, Version 2.0 (the "License");
 * The provider for the cluster_impl load balancing policy. This class should not be directly
   * Consumer of filter metadata from the cluster used by the call. Consumer may not modify map.
    // Cluster-level max concurrent request threshold. Null if not specified.
    // Resource name used in discovering endpoints via EDS. Only valid for EDS clusters.
    @Nullable
import io.grpc.xds.client.BackendMetricPropagation;
import io.grpc.xds.Endpoints.DropOverload;

    return new ClusterImplLoadBalancer(helper);
    final UpstreamTlsContext tlsContext;
  public int getPriority() {
import com.google.common.base.MoreObjects;
        @Nullable BackendMetricPropagation backendMetricPropagation) {
        Status.INTERNAL.withDescription(getPolicyName() + " cannot be used from service config"));
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawLoadBalancingPolicyConfig) {
 * See the License for the specific language governing permissions and
          new ArrayList<>(checkNotNull(dropCategories, "dropCategories")));
    final String edsServiceName;

          .toString();
 *
import com.google.protobuf.Struct;
import java.util.Collections;
      this.edsServiceName = edsServiceName;
import io.grpc.LoadBalancer;
    final Long maxConcurrentRequests;

    public String toString() {
    // TLS context for connections to endpoints.
  public static final CallOptions.Key<Consumer<Map<String, Struct>>> FILTER_METADATA_CONSUMER =

    @Nullable
  @Override
 * Copyright 2020 The gRPC Authors
      this.dropCategories = Collections.unmodifiableList(
import io.grpc.LoadBalancerRegistry;
          .add("cluster", cluster)
    final ServerInfo lrsServerInfo;
    // Provides the direct child policy and its config.
import io.grpc.xds.client.Bootstrapper.ServerInfo;
import java.util.ArrayList;
    final String cluster;
      this.childConfig = checkNotNull(childConfig, "childConfig");
public final class ClusterImplLoadBalancerProvider extends LoadBalancerProvider {
    return 5;
import javax.annotation.Nullable;
import io.grpc.NameResolver.ConfigOrError;
   */
  }
 * Unless required by applicable law or agreed to in writing, software

import com.google.common.collect.ImmutableMap;
  /**
package io.grpc.xds;
 * distributed under the License is distributed on an "AS IS" BASIS,
          .add("edsServiceName", edsServiceName)
      return MoreObjects.toStringHelper(this)
  }
  public String getPolicyName() {
import io.grpc.LoadBalancer.Helper;
          .add("maxConcurrentRequests", maxConcurrentRequests)
      this.backendMetricPropagation = backendMetricPropagation;
 *     http://www.apache.org/licenses/LICENSE-2.0
/**
      this.maxConcurrentRequests = maxConcurrentRequests;
 */
import java.util.function.Consumer;
    ClusterImplConfig(String cluster, @Nullable String edsServiceName,
    // Load report server info. Null if load reporting is disabled.
    @Nullable
          // Exclude tlsContext as its string representation is cumbersome.
          .add("lrsServerInfo", lrsServerInfo)
 * referenced in code.  The policy should be accessed through
        @Nullable ServerInfo lrsServerInfo, @Nullable Long maxConcurrentRequests,

@Internal
        @Nullable UpstreamTlsContext tlsContext, Map<String, Struct> filterMetadata,
 *
import io.grpc.Status;

 * limitations under the License.
 * {@link LoadBalancerRegistry#getProvider} with the name "cluster_impl_experimental".
import static com.google.common.base.Preconditions.checkNotNull;
          .add("childConfig", childConfig)
  }
