                            .setAddress("www.foo.com")
import io.grpc.xds.client.EnvoyProtoData.Address;
            .setLocality(
import com.google.common.collect.ImmutableMap;

                "TRAFFICDIRECTOR_INTERCEPTION_PORT",
}
  }
  @Test
        .setCluster("cluster")
        .addClientFeatures("feature-2")
 * Licensed under the Apache License, Version 2.0 (the "License");
                            .setPortValue(8088)))
        .addClientFeatures("feature1")
        .setId("node-id")
        .addListeningAddresses(new Address("www.bar.com", 8088))
 * You may obtain a copy of the License at
/*


        .setMetadata(ImmutableMap.of("key1", "value1", "key2", "value2"))
 *
        .setCluster("cluster")
                    .setZone("zone")
    assertThat(node.toEnvoyProtoNode()).isEqualTo(nodeProto);
                    Value.newBuilder().setStringValue("VPC_NETWORK_NAME").build()))
                "ENVOY_PORT",
            .addClientFeatures("feature-2")
  public void convertNode() {
                    .setRegion("region")
  @Test
        .build();
                .putFields("TRAFFICDIRECTOR_NETWORK_NAME",
                        io.envoyproxy.envoy.config.core.v3.SocketAddress.newBuilder()
                .putFields("TRAFFICDIRECTOR_INTERCEPTION_PORT",
 * limitations under the License.
 * Unit tests for {@link EnvoyProtoData}.
            .setUserAgentName("agent")
                "TRAFFICDIRECTOR_NETWORK_NAME",
    Node node = Node.newBuilder()

@RunWith(JUnit4.class)
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
                    Value.newBuilder().setStringValue("ENVOY_PORT").build())
 */
                        io.envoyproxy.envoy.config.core.v3.SocketAddress.newBuilder()
        .addListeningAddresses(new Address("localhost", 8081))
        .setUserAgentName("agent")
    Node node = Node.newBuilder()
    io.envoyproxy.envoy.config.core.v3.Node nodeProto =
 */
                    .setSocketAddress(
        .setBuildVersion("v1")

import com.google.protobuf.Value;
        .setLocality(Locality.create("region", "zone", "subzone"))
 * Copyright 2019 The gRPC Authors
        .setUserAgentVersion("v1.0.9")
        .setBuildVersion("v1")
 *
import io.grpc.xds.client.EnvoyProtoData.Node;
        .addListeningAddresses(new Address("www.foo.com", 8080))
                io.envoyproxy.envoy.config.core.v3.Address.newBuilder()
        .addClientFeatures("feature2")
        io.envoyproxy.envoy.config.core.v3.Node.newBuilder()
        .setLocality(Locality.create("region", "zone", "subzone"))
        .addClientFeatures("feature-1")
import static com.google.common.truth.Truth.assertThat;
                "VPC_NETWORK_NAME"))
  public void nodeToBuilderPropagatesAllAttributes() {
                    .setSubZone("subzone"))
        .setUserAgentName("grpc-java")
  }
                            .setAddress("www.bar.com")
 * Unless required by applicable law or agreed to in writing, software
                io.envoyproxy.envoy.config.core.v3.Address.newBuilder()
public class EnvoyProtoDataTest {
  @SuppressWarnings("deprecation")
        .setUserAgentVersion("1.1")
 *     http://www.apache.org/licenses/LICENSE-2.0
            .setId("node-id")
import org.junit.Test;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            .setMetadata(Struct.newBuilder()
            .build();
/**
 * See the License for the specific language governing permissions and
            .setUserAgentVersion("1.1")
        .setMetadata(
        .setId("id")
    assertThat(node.toBuilder().build()).isEqualTo(node);
            .addListeningAddresses(
 * you may not use this file except in compliance with the License.
            ImmutableMap.of(
import org.junit.runner.RunWith;
                            .setPortValue(8080)))
            .setCluster("cluster")
            .addListeningAddresses(
import org.junit.runners.JUnit4;
import com.google.protobuf.Struct;
        .addListeningAddresses(new Address("localhost", 8080))

            .addClientFeatures("feature-1")
        .build();
                io.envoyproxy.envoy.config.core.v3.Locality.newBuilder()
                    .setSocketAddress(
package io.grpc.xds.client;
