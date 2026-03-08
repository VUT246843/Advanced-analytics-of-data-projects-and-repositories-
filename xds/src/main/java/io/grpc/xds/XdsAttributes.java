 * Licensed under the Apache License, Version 2.0 (the "License");

/**
  /**

import io.grpc.EquivalentAddressGroup;
 * you may not use this file except in compliance with the License.
  static final Attributes.Key<Integer> ATTR_LOCALITY_WEIGHT =
 * You may obtain a copy of the License at
final class XdsAttributes {
  @EquivalentAddressGroup.Attr
  static final Attributes.Key<XdsConfig.XdsClusterSubscriptionRegistry>
          "io.grpc.xds.XdsAttributes.filterChainSelectorManager");
  static final Attributes.Key<XdsClient> XDS_CLIENT =
      Attributes.Key.create("io.grpc.xds.XdsAttributes.xdsConfig.XdsClusterSubscriptionRegistry");
 * limitations under the License.
   * The locality that this EquivalentAddressGroup is in.

 *
 * Attributes used for xDS implementation.
import io.grpc.InternalEquivalentAddressGroup;
      XDS_CLUSTER_SUBSCRIPT_REGISTRY =
 *
   */
   * Attribute key for passing around the latest XdsConfig across NameResolver/LoadBalancers.
   */


      Attributes.Key.create("io.grpc.xds.XdsAttributes.clusterName");
/*

  @NameResolver.ResolutionResultAttr
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

   * Name of the cluster that provides this EquivalentAddressGroup.
  static final Attributes.Key<Locality> ATTR_LOCALITY =
   * Attribute key for passing around the XdsClient object pool across NameResolver/LoadBalancers.
   * Map from localities to their weights.
   * Endpoint weight for load balancing purposes.
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.xds;
import io.grpc.xds.client.Locality;
   */
  @NameResolver.ResolutionResultAttr
  @Grpc.TransportAttr
import io.grpc.Grpc;
      Attributes.Key.create("io.grpc.xds.XdsAttributes.xdsConfig");

   * outstanding RPCs sent to each cluster.
  public static final Attributes.Key<String> ATTR_CLUSTER_NAME =

   */
  static final Attributes.Key<XdsConfig> XDS_CONFIG =
  /**

  @Grpc.TransportAttr
 */
import io.grpc.Attributes;
  /** Grace time to use when draining. Null for an infinite grace time. */
  static final Attributes.Key<Long> ATTR_DRAIN_GRACE_NANOS =
  private XdsAttributes() {}

import io.grpc.xds.client.XdsClient;
  /**
   * Attribute key for passing around the XdsDependencyManager across NameResolver/LoadBalancers.
   */
 *
  /**
  static final Attributes.Key<Long> ATTR_SERVER_WEIGHT = InternalEquivalentAddressGroup.ATTR_WEIGHT;
   */

 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
      Attributes.Key.create("io.grpc.xds.XdsAttributes.locality");
 * See the License for the specific language governing permissions and
  @EquivalentAddressGroup.Attr
      Attributes.Key.create("io.grpc.xds.XdsAttributes.localityWeight");
import io.grpc.xds.XdsNameResolverProvider.CallCounterProvider;

  static final Attributes.Key<CallCounterProvider> CALL_COUNTER_PROVIDER =
      Attributes.Key.create("io.grpc.xds.XdsAttributes.callCounterProvider");
   */
      Attributes.Key.create("io.grpc.xds.XdsAttributes.drainGraceTime");
}
      Attributes.Key.create("io.grpc.xds.XdsAttributes.xdsClient");
  @EquivalentAddressGroup.Attr
          ATTR_FILTER_CHAIN_SELECTOR_MANAGER = Attributes.Key.create(
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
  static final Attributes.Key<FilterChainSelectorManager>

   */
  /**
import io.grpc.NameResolver;
  /**
   * Filter chain match for network filters.
  @NameResolver.ResolutionResultAttr
 * Copyright 2019 The gRPC Authors
  @NameResolver.ResolutionResultAttr
   */
  /**
   * Attribute key for obtaining the global provider that provides atomics for aggregating
  @NameResolver.ResolutionResultAttr
