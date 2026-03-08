      }
    hashCode = Objects.hash(listener, route, virtualHost, clusters);
  static final class XdsConfigBuilder {
  }
        if (!(obj instanceof AggregateConfig)) {
    }
      public int hashCode() {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override

    return hashCode() == o.hashCode() && Objects.equals(listener, o.listener)

    return builder.toString();
  }
import io.grpc.xds.XdsEndpointResource.EdsUpdate;
 * limitations under the License.
  public interface XdsClusterSubscriptionRegistry {
      this.virtualHost = checkNotNull(virtualHost, "virtualHost");
          return "EndpointConfig{error=" + endpoint.getStatus() + "}";
import io.grpc.xds.XdsListenerResource.LdsUpdate;
    this.route = route;
    builder.append("XdsConfig{")
package io.grpc.xds;
      private final StatusOr<EdsUpdate> endpoint;
    @Override
      checkNotNull(name, "name");
    this.virtualHost = virtualHost;
    return virtualHost;
      }



      @Override
      return new XdsConfig(listener, route, clusters, virtualHost);
      StringBuilder builder = new StringBuilder();


     */
    private VirtualHost virtualHost;
        }
    }
        return leafNames;
          return "EndpointConfig{endpoint=" + endpoint.getValue() + "}";
      XdsClusterConfig o = (XdsClusterConfig) obj;
  }
        this.endpoint = checkNotNull(endpoint, "endpoint");
    XdsConfigBuilder addCluster(String name, StatusOr<XdsClusterConfig> clusterConfig) {
    public boolean equals(Object obj) {
      @Override
 */
      public String toString() {
        } else {
 *
          return false;
  }
      public StatusOr<EdsUpdate> getEndpoint() {
    }

    }
      return clusterResource;
 * distributed under the License is distributed on an "AS IS" BASIS,

  private final int hashCode;
  public int hashCode() {
    /** Release resources without throwing exceptions. */
    }
        && Objects.equals(clusters, o.clusters);
            VirtualHost virtualHost) {
      checkNotNull(virtualHost, "virtualHost");
    @Override
     * error, endpoints will be null and resolution_note will be set.
      }

      return this;
  public LdsUpdate getListener() {

/**


    public int hashCode() {
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
  }
      if (!(obj instanceof XdsClusterConfig)) {


          .append(", clusterResource=").append(clusterResource)
    private RdsUpdate route;
          && Objects.equals(clusterResource, o.clusterResource)
      }
    this.clusters = clusters;
  public RdsUpdate getRoute() {

    return hashCode;

  }
      return Objects.equals(clusterName, o.clusterName)
 *
      return this;

import java.io.Closeable;
    XdsConfig o = (XdsConfig) obj;
      public List<String> getLeafNames() {
        .append("\n}");
      builder.append("XdsClusterConfig{clusterName=").append(clusterName)
    this.listener = listener;
    private Map<String, StatusOr<XdsClusterConfig>> clusters = new HashMap<>();
    static final class AggregateConfig implements ClusterChild {
  public String toString() {
      return builder.toString();


      }
  private final VirtualHost virtualHost;
    }
  public VirtualHost getVirtualHost() {
 * See the License for the specific language governing permissions and
import java.util.Map;
    /** Endpoint info for EDS and LOGICAL_DNS clusters.  If there was an
      public boolean equals(Object obj) {
import com.google.common.collect.ImmutableList;
final class XdsConfig {
 * you may not use this file except in compliance with the License.
  @Override
    return route;
      public EndpointConfig(StatusOr<EdsUpdate> endpoint) {
}
          && Objects.equals(children, o.children);

    return listener;
    public ClusterChild getChildren() {
        }
      checkNotNull(clusterConfig, "clusterConfig");

  }
    }
    }
  @Override

          .append("}");
  }
    this(listener, route, virtualHost, ImmutableMap.copyOf(clusters));
      return clusterName.hashCode() + clusterResource.hashCode() + children.hashCode();
      this.route = checkNotNull(route, "route");

      return this;
 * Copyright 2024 The gRPC Authors
      checkNotNull(route, "route");


  }
    private final ClusterChild children; // holds details
  XdsConfig(LdsUpdate listener, RdsUpdate route, Map<String, StatusOr<XdsClusterConfig>> clusters,
import java.util.List;
      return false;
    XdsConfigBuilder setRoute(RdsUpdate route) {
      }
import com.google.common.collect.ImmutableMap;
      private final List<String> leafNames;

        }
 * You may obtain a copy of the License at
      clusters.put(name, clusterConfig);
      this.clusterName = checkNotNull(clusterName, "clusterName");
    XdsConfig build() {
    private final CdsUpdate clusterResource;

    @Override
      this.clusterResource = checkNotNull(clusterResource, "clusterResource");
  }
  static final class XdsClusterConfig {

/*
    void close();
    @Override
      }

import io.grpc.StatusOr;
        return Objects.equals(endpoint, ((EndpointConfig)obj).endpoint);
        && Objects.equals(route, o.route) && Objects.equals(virtualHost, o.virtualHost)
    static final class EndpointConfig implements ClusterChild {

      return clusterName;
    private final String clusterName;
    }
      }
      @Override
      public int hashCode() {
        .append(",\n  route=").append(route)
        this.leafNames = ImmutableList.copyOf(checkNotNull(leafNames, "leafNames"));
    private LdsUpdate listener;
    if (!(obj instanceof XdsConfig)) {
    StringBuilder builder = new StringBuilder();
 *
    }
        return leafNames.hashCode();
        .append(",\n  clusters=").append(clusters)
import java.util.Objects;
      return children;

  }
    XdsConfigBuilder setListener(LdsUpdate listener) {
import java.util.HashMap;
  public interface Subscription extends Closeable {
  public ImmutableMap<String, StatusOr<XdsClusterConfig>> getClusters() {
  }
 */
        if (!(obj instanceof EndpointConfig)) {


      return this;
    public String toString() {

      this.children = checkNotNull(details, "details");
        return false;
  private final ImmutableMap<String, StatusOr<XdsClusterConfig>> clusters;
import static com.google.common.base.Preconditions.checkNotNull;
      @Override
import io.grpc.xds.XdsClusterResource.CdsUpdate;
                   ImmutableMap<String, StatusOr<XdsClusterConfig>> clusters) {
          .append(", children={").append(children)
        if (endpoint.hasValue()) {
    }

      @Override

    public String getClusterName() {

 * Represents the xDS configuration tree for a specified Listener.
        .append(",\n  virtualHost=").append(virtualHost)
        return endpoint.hashCode();
      this.listener = checkNotNull(listener, "listener");
    public CdsUpdate getClusterResource() {


    }
  public boolean equals(Object obj) {
  }


      public AggregateConfig(List<String> leafNames) {
        return Objects.equals(leafNames, ((AggregateConfig) obj).leafNames);

          return false;
  private final RdsUpdate route;
    XdsConfigBuilder setVirtualHost(VirtualHost virtualHost) {
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;
        return endpoint;
    interface ClusterChild {}
      }
    XdsClusterConfig(String clusterName, CdsUpdate clusterResource, ClusterChild details) {
  public XdsConfig(LdsUpdate listener, RdsUpdate route, VirtualHost virtualHost,
      public boolean equals(Object obj) {
    return clusters;
    }
      checkNotNull(listener, "listener");
 * Unless required by applicable law or agreed to in writing, software
    }
    }
  private final LdsUpdate listener;

    Subscription subscribeToCluster(String clusterName);
        .append("\n  listener=").append(listener)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // The list of leaf clusters for an aggregate cluster.
