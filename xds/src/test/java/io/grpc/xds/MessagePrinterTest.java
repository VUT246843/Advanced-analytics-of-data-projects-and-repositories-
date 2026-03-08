import io.envoyproxy.envoy.config.route.v3.RouteAction;
                                        .addTlsCertificateSdsSecretConfigs(
        + "  \"resources\": [{\n"
                            .setZone("zone")
        + "          \"configSource\": {\n"
        + "      \"locality\": {\n"
                                    .setConfigSource(
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse;
            .setPolicy(
            .setTypeUrl("type.googleapis.com/envoy.config.route.v3.RouteConfiguration")
        + "        \"match\": {\n"
        + "              \"portValue\": 8001\n"
  }
        + "    }\n"

        + "        \"route\": {\n"
            .setTypeUrl("type.googleapis.com/envoy.config.endpoint.v3.ClusterLoadAssignment")
        + "        }\n"

        + "}";
    DiscoveryResponse response =
 * You may obtain a copy of the License at
                    .setName("virtualhost.googleapis.com")
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager;
        + "          }\n"
        + "  \"resources\": [{\n"
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment.Policy.DropOverload;
            .addFilterChains(
        + "        \"endpoint\": {\n"
    Cluster cluster =
                            .setMatch(

        + "  \"typeUrl\": \"type.googleapis.com/envoy.config.cluster.v3.Cluster\",\n"
        + "        \"typedConfig\": {\n"
import io.envoyproxy.envoy.config.listener.v3.FilterChain;
        + "            }]\n"

        + "    \"edsClusterConfig\": {\n"
        + "        }\n"
import io.envoyproxy.envoy.config.core.v3.Locality;
                                    .setRouteConfigName("route-foo.googleapis.com")
        + "  \"nonce\": \"0000\"\n"
        + "  \"nonce\": \"0000\"\n"
        + "      \"name\": \"virtualhost.googleapis.com\",\n"
        + "        }\n"
import org.junit.Test;
                Policy.newBuilder()
  public void printLdsResponse_v3() {
        + "          \"path\": \"foo.googleapis.com\"\n"
        + "    }\n"
        + "  \"typeUrl\": \"type.googleapis.com/envoy.config.listener.v3.Listener\",\n"
        + "        \"category\": \"throttle\",\n"
}
import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;
        + "        }\n"
    String res = MessagePrinter.INSTANCE.print(response);
        + "        \"@type\": \"type.googleapis.com/envoy.extensions.transport_sockets.tls.v3"
        + "          }\n"
import org.junit.runner.RunWith;
                    .addDomains("bar.googleapis.com")
            .build();
        + "          }]\n"
        + "      }]\n"
        + "      \"transportSocket\": {\n"
                ApiListener.newBuilder()
        + "    },\n"
        + "    \"transportSocket\": {\n"
        + "}";
        + "      },\n"
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
            .setVersionInfo("0")
            .setNonce("0000")
                            .setCategory("throttle")
        + "    \"name\": \"cluster-foo.googleapis.com\",\n"
                            .setRds(
        + "  \"resources\": [{\n"
        + "  \"versionInfo\": \"0\",\n"
    String expectedString = "{\n"
                                    .setAddress(
        + "      }\n"
                                                    .setAddress("10.0.0.1")
                    .addDomains("foo.googleapis.com")
            .setTypeUrl("type.googleapis.com/envoy.config.listener.v3.Listener")
            .addResources(Any.pack(clusterLoadAssignment))
                            .setHealthStatus(HealthStatus.UNHEALTHY)
                            .setAds(AggregatedConfigSource.getDefaultInstance())))
import io.envoyproxy.envoy.config.core.v3.HealthStatus;
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.SdsSecretConfig;
        + "    \"virtualHosts\": [{\n"
 * Copyright 2020 The gRPC Authors
                                        Address.newBuilder()
            .addVirtualHosts(
                        Any.pack(
        + "      }]\n"
        + "          \"cluster\": \"cluster.googleapis.com\"\n"

  }

        DiscoveryResponse.newBuilder()
                            .setDropPercentage(
        + "          \"address\": {\n"
        + "      \"self\": {\n"
            .addResources(Any.pack(cluster))
        + "      \"apiListener\": {\n"
import com.google.protobuf.Any;
        + "}";
            .setEdsClusterConfig(
        + "            }\n"
import io.envoyproxy.envoy.config.cluster.v3.Cluster.EdsClusterConfig;
  @Test
            .setTransportSocket(
        + "    },\n"
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LbPolicy;
                        LbEndpoint.newBuilder()
        + "        \"healthStatus\": \"UNHEALTHY\",\n"
            .setVersionInfo("0")
            .setLbPolicy(LbPolicy.ROUND_ROBIN)
    ClusterLoadAssignment clusterLoadAssignment =
            .setTypeUrl("type.googleapis.com/envoy.config.cluster.v3.Cluster")
                                        .build()))))
  public void printRdsResponse_v3() {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext;
            .setLrsServer(ConfigSource.newBuilder().setSelf(SelfConfigSource.getDefaultInstance()))
            .setName("cluster-foo.googleapis.com")
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.envoyproxy.envoy.type.v3.FractionalPercent;
            .build();
                        DropOverload.newBuilder()
    assertThat(res).isEqualTo(expectedString);
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
        + "      \"typedConfig\": {\n"
            .build();
                            .setRegion("region")
    String res = MessagePrinter.INSTANCE.print(response);
        + "      }\n"
/*
        + "        \"portValue\": 8080\n"

        + "        \"rds\": {\n"
                                        .setCommonTlsContext(
                                RouteMatch.newBuilder().setPath("foo.googleapis.com"))
        + "        }\n"
                                    CommonTlsContext.newBuilder()
        + "        }\n"
                    .addDropOverloads(
                Address.newBuilder()
  @Test
        Cluster.newBuilder()
                    .addRoutes(
        + "      \"serviceName\": \"backend-service-foo.googleapis.com\"\n"
@RunWith(JUnit4.class)
        + "      }\n"
        + "    \"@type\": \"type.googleapis.com/envoy.config.listener.v3.Listener\",\n"
            .setNonce("0000")

        + "    \"lrsServer\": {\n"
            .setVersionInfo("0")
        + "  }],\n"
import io.envoyproxy.envoy.config.core.v3.ConfigSource;
  }
        + "  \"versionInfo\": \"0\",\n"
                    .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20))
            .build();
        + "      \"filters\": [{\n"
import io.envoyproxy.envoy.type.v3.FractionalPercent.DenominatorType;
                        TransportSocket.newBuilder()
            .setApiListener(
            .build();
        + "        \"zone\": \"zone\",\n"
 */
 * you may not use this file except in compliance with the License.

                            .build())))
        + "      \"loadBalancingWeight\": 20,\n"
import io.envoyproxy.envoy.config.core.v3.Address;
            .setClusterName("cluster-foo.googleapis.com")
    assertThat(res).isEqualTo(expectedString);
        + "    \"address\": {\n"
                        Any.pack(HttpConnectionManager.newBuilder()
import io.envoyproxy.envoy.config.core.v3.AggregatedConfigSource;
        + "      \"lbEndpoints\": [{\n"
  @Test
        + "  \"typeUrl\": \"type.googleapis.com/envoy.config.route.v3.RouteConfiguration\",\n"
        + "}";
        + "    \"@type\": \"type.googleapis.com/envoy.config.cluster.v3.Cluster\",\n"
                                    .setCluster("cluster.googleapis.com"))))
    assertThat(res).isEqualTo(expectedString);
        + "    \"endpoints\": [{\n"
    String expectedString = "{\n"
package io.grpc.xds;
        + "      }],\n"
                VirtualHost.newBuilder()
        + "  }],\n"
                                .setCommonTlsContext(
        + "      \"priority\": 1\n"
        + "          },\n"
        + "      \"dropOverloads\": [{\n"
        DiscoveryResponse.newBuilder()
                            .setEndpoint(
                                RouteAction.newBuilder()
        + ".ClusterLoadAssignment\",\n"
                    .setApiListener(
 * limitations under the License.
                        ConfigSource.newBuilder()
        + "      \"domains\": [\"foo.googleapis.com\", \"bar.googleapis.com\"],\n"

    String expectedString = "{\n"
        + ".UpstreamTlsContext\",\n"
    RouteConfiguration routeConfiguration =
        + "    }\n"
                                                    .setPortValue(8001))))))
        + "        },\n"
                            .setTypedConfig(
                                Endpoint.newBuilder()
        + "    \"name\": \"foo.googleapis.com:8080\",\n"
  @Test
        RouteConfiguration.newBuilder()
                                Any.pack(
 *
                                                    SdsSecretConfig.getDefaultInstance()))
                                        ConfigSource.newBuilder().setAds(
        + "            \"tlsCertificateSdsSecretConfigs\": [{\n"
                                                SocketAddress.newBuilder()
        + "        \"subZone\": \"subzone\"\n"
                                    .setDenominator(DenominatorType.HUNDRED))))
                    .setLocality(
        + "            \"ads\": {\n"

                        SocketAddress.newBuilder().setAddress("10.0.0.1").setPortValue(8080)))
        + "    \"policy\": {\n"
                    .setSocketAddress(
        + "  \"resources\": [{\n"
        + "        \"@type\": \"type.googleapis.com/envoy.extensions.filters.network"
        + "      \"routes\": [{\n"
  }
 * See the License for the specific language governing permissions and
        + "  \"nonce\": \"0000\"\n"
 *     http://www.apache.org/licenses/LICENSE-2.0
        + "        \"loadBalancingWeight\": 100\n"
        + "    \"clusterName\": \"cluster-foo.googleapis.com\",\n"
        + "    \"apiListener\": {\n"
        + "    \"@type\": \"type.googleapis.com/envoy.config.endpoint.v3"
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
                            .setName("envoy.transport_sockets.tls")
        + "    \"@type\": \"type.googleapis.com/envoy.config.route.v3.RouteConfiguration\",\n"
import io.envoyproxy.envoy.config.route.v3.VirtualHost;
        + "  }],\n"
                            UpstreamTlsContext.newBuilder()
        + "    \"filterChains\": [{\n"
 */
            .addResources(Any.pack(routeConfiguration))
        + "        },\n"
import io.envoyproxy.envoy.config.core.v3.SelfConfigSource;
import io.envoyproxy.envoy.config.route.v3.Route;
            .build();
        ClusterLoadAssignment.newBuilder()
import io.envoyproxy.envoy.config.listener.v3.Filter;
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext;
        + ".http_connection_manager.v3.HttpConnectionManager\",\n"
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.Rds;

        + "      \"socketAddress\": {\n"
 * Tests for {@link MessagePrinter}.
        + "            \"socketAddress\": {\n"
                                    DownstreamTlsContext.newBuilder()
        + "    }],\n"
        + "    },\n"
        + "    \"name\": \"route-foo.googleapis.com\",\n"
                                    .setNumerator(80)
        + "      }],\n"
        DiscoveryResponse.newBuilder()
        + "            }\n"
            .setNonce("0000")
                                            SdsSecretConfig.getDefaultInstance())).build())))

                    .setTransportSocket(
import org.junit.runners.JUnit4;
        + "    }],\n"
        + ".ClusterLoadAssignment\",\n"
        + "          \"@type\": \"type.googleapis.com/envoy.extensions.transport_sockets"
  public void printEdsResponse_v3() {
    String res = MessagePrinter.INSTANCE.print(response);
import static com.google.common.truth.Truth.assertThat;
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
        + ".tls.v3.DownstreamTlsContext\",\n"
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    String res = MessagePrinter.INSTANCE.print(response);
    DiscoveryResponse response =
        + "  \"versionInfo\": \"0\",\n"
        + "        \"ads\": {\n"
                    .addFilters(Filter.getDefaultInstance())
            .build();
            .addResources(Any.pack(listener))
        + "  }],\n"
    DiscoveryResponse response =
import io.envoyproxy.envoy.config.listener.v3.ApiListener;
        + "      \"edsConfig\": {\n"
        + "    }]\n"
                                            .setSocketAddress(
        DiscoveryResponse.newBuilder()
        + "  \"typeUrl\": \"type.googleapis.com/envoy.config.endpoint.v3"
        + "        \"region\": \"region\",\n"
            .setName("route-foo.googleapis.com")
            .setAddress(
        + "      }\n"
        + "        \"dropPercentage\": {\n"
                                                .addTlsCertificateSdsSecretConfigs(
 *
            .setVersionInfo("0")
        + "          \"commonTlsContext\": {\n"
public class MessagePrinterTest {
    DiscoveryResponse response =
        + "          \"numerator\": 80\n"
        + "  \"versionInfo\": \"0\",\n"
                                            CommonTlsContext.newBuilder()
import com.google.protobuf.UInt32Value;
import io.envoyproxy.envoy.config.listener.v3.Listener;
                            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))
            .setNonce("0000")
        + "              \"address\": \"10.0.0.1\",\n"
                                Rds.newBuilder()
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
                    .setServiceName("backend-service-foo.googleapis.com")
  public void printCdsResponse_v3() {
        + "      }\n"
        + "        \"address\": \"10.0.0.1\",\n"

                            .setRoute(
                TransportSocket.newBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(res).isEqualTo(expectedString);
                    .setEdsConfig(
import io.envoyproxy.envoy.config.route.v3.RouteMatch;
        + "        \"name\": \"envoy.transport_sockets.tls\",\n"
        + "  \"nonce\": \"0000\"\n"
 * Unless required by applicable law or agreed to in writing, software
                EdsClusterConfig.newBuilder()
import io.envoyproxy.envoy.config.core.v3.TransportSocket;
                        Route.newBuilder()
        + "          \"tlsCertificateSdsSecretConfigs\": [{\n"
    String expectedString = "{\n"
                    .setTypedConfig(
                                            AggregatedConfigSource.getDefaultInstance())))
                    .addLbEndpoints(
            .build();
        Listener.newBuilder().setName("foo.googleapis.com:8080")
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment.Policy;
    Listener listener =
                            .setSubZone("subzone")).setPriority(1)
            .addEndpoints(
        + "          \"routeConfigName\": \"route-foo.googleapis.com\"\n"
 *
                                FractionalPercent.newBuilder()
        + "      },\n"
                        Locality.newBuilder()
/**
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
        + "        \"commonTlsContext\": {\n"
                FilterChain.newBuilder()
                LocalityLbEndpoints.newBuilder()
