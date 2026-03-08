          .putFields("project_id", Value.newBuilder().setStringValue("0001").build())
    Struct peer = Struct.parseFrom(BaseEncoding.base64().decode(metadata.get(
import static com.google.common.truth.Truth.assertThat;
          .putFields("workload_name", Value.newBuilder().setStringValue("myworkload1").build())
import com.google.protobuf.Value;
    Struct peer = Struct.parseFrom(BaseEncoding.base64().decode(metadata.get(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          .putFields("type", Value.newBuilder().setStringValue("gcp_compute_engine").build())
          .putFields("namespace_name", Value.newBuilder().setStringValue("mynamespace1").build())
    metadata.put(Metadata.Key.of("x-envoy-peer-metadata", Metadata.ASCII_STRING_MARSHALLER),
        .build());
            .put(stringKey("cloud.platform"), "gcp_compute_engine")
        .put(stringKey("csm.remote_workload_canonical_service"), "myservice1")
            "CSM_CANONICAL_SERVICE_NAME", "myservice1",
    assertThat(exchanger.enablePluginForChannel("xds:///[]")).isFalse();
    Metadata metadata = new Metadata();
  @Test
        .put(stringKey("csm.mesh_id"), "unknown")
    exchanger.newServerStreamPlugin(metadata).addLabels(builder);
    assertThat(exchanger.enablePluginForChannel("xds:///testing")).isTrue();
 * See the License for the specific language governing permissions and
    exchanger.newServerStreamPlugin(metadata).addLabels(builder);

 * Unless required by applicable law or agreed to in writing, software
        .put(stringKey("csm.mesh_id"), "unknown")
import org.junit.Test;
    assertThat(exchanger.enablePluginForChannel("xds://my-xds-server/testing")).isFalse();
}
    assertThat(builder.build()).isEqualTo(Attributes.builder()
        Metadata.Key.of("x-envoy-peer-metadata", Metadata.ASCII_STRING_MARSHALLER))));
  @Test
          .putFields("canonical_service", Value.newBuilder().setStringValue("myservice1").build())

    MetadataExchanger exchanger =
          .putFields("location", Value.newBuilder().setStringValue("myzone1").build())
          .putFields("cluster_name", Value.newBuilder().setStringValue("mycluster1").build())

 * Licensed under the Apache License, Version 2.0 (the "License");

  @Test
        Metadata.Key.of("x-envoy-peer-metadata", Metadata.ASCII_STRING_MARSHALLER))));
  }
    exchanger.newClientCallPlugin().addMetadata(metadata);
    MetadataExchanger exchanger =
public final class MetadataExchangerTest {
          .putFields("canonical_service", Value.newBuilder().setStringValue("myservice1").build())
    assertThat(exchanger.enablePluginForChannel(
  public void addMetadata_k8s() throws Exception {
  }
            .put(stringKey("k8s.cluster.name"), "mycluster1")


import io.opentelemetry.api.common.AttributesBuilder;
import static io.opentelemetry.api.common.AttributeKey.stringKey;
    MetadataExchanger exchanger =

    assertThat(builder.build()).isEqualTo(Attributes.builder()
    AttributesBuilder builder = Attributes.builder();
          .putFields("canonical_service", Value.newBuilder().setStringValue("myservice1").build())
          .build());
 *
        new MetadataExchanger(Attributes.builder().build(), (name) -> null);
    Metadata metadata = new Metadata();
            .put(stringKey("k8s.namespace.name"), "mynamespace1")
            .put(stringKey("cloud.availability_zone"), "myzone1")
 * you may not use this file except in compliance with the License.
          .build());
        new MetadataExchanger(Attributes.builder().build(), (name) -> null);
        BaseEncoding.base64().encode(Struct.newBuilder()
          .putFields("type", Value.newBuilder().setNumberValue(1).build())
 *
    assertThat(peer).isEqualTo(
            .put(stringKey("cloud.availability_zone"), "myzone1")
          .putFields("type", Value.newBuilder().setStringValue("gcp_surprise").build())
        .put(stringKey("csm.remote_workload_type"), "gcp_surprise")
        BaseEncoding.base64().encode(Struct.newBuilder()
import io.opentelemetry.api.common.Attributes;
        Attributes.builder()
 */
        "xds://traffic-director-global.xds.googleapis.com/testing:123")).isTrue();
  public void enablePluginForChannel_matches() {
          .putFields("location", Value.newBuilder().setStringValue("myzone1").build())
    assertThat(exchanger.enablePluginForChannel("xds:/testing")).isTrue();
            "CSM_CANONICAL_SERVICE_NAME", "myservice1",
import com.google.common.io.BaseEncoding;
            "CSM_WORKLOAD_NAME", "myworkload1")::get);
        .build());
    MetadataExchanger exchanger =
          .build()
import com.google.protobuf.Struct;
  }
/*
  public void enablePluginForChannel_doesNotMatch() {
        .put(stringKey("csm.remote_workload_canonical_service"), "unknown")
/** Tests for {@link MetadataExchanger}. */
          .putFields("type", Value.newBuilder().setStringValue("gcp_kubernetes_engine").build())
    Metadata metadata = new Metadata();
  public void addLabelsFromExchange_unknownGcpType() {
    assertThat(exchanger.enablePluginForChannel("dns:///localhost")).isFalse();
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void addMetadata_gce() throws Exception {
        Struct.newBuilder()
package io.grpc.gcp.csm.observability;

 * You may obtain a copy of the License at
    MetadataExchanger exchanger = new MetadataExchanger(
 * limitations under the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
            .build(),
          .putFields("project_id", Value.newBuilder().setStringValue("0001").build())
import org.junit.runner.RunWith;
        .put(stringKey("csm.workload_canonical_service"), "unknown")
        .put(stringKey("csm.workload_canonical_service"), "unknown")
        .put(stringKey("csm.remote_workload_type"), "unknown")
import com.google.common.collect.ImmutableMap;
          .build()
  @Test
            "CSM_WORKLOAD_NAME", "myworkload1")::get);
            .build(),
    exchanger.newClientCallPlugin().addMetadata(metadata);
    MetadataExchanger exchanger = new MetadataExchanger(

  }
    metadata.put(Metadata.Key.of("x-envoy-peer-metadata", Metadata.ASCII_STRING_MARSHALLER),
  @Test
    AttributesBuilder builder = Attributes.builder();
@RunWith(JUnit4.class)
  }
            .put(stringKey("cloud.account.id"), "0001")
        Attributes.builder()
  }

        new MetadataExchanger(Attributes.builder().build(), (name) -> null);
        Struct.newBuilder()
  public void addLabels_receivedWrongType() {

        new MetadataExchanger(Attributes.builder().build(), (name) -> null);
 *
    Metadata metadata = new Metadata();
            .put(stringKey("cloud.account.id"), "0001")
        ImmutableMap.of(
          .putFields("workload_name", Value.newBuilder().setStringValue("myworkload1").build())

        ImmutableMap.of(
    assertThat(peer).isEqualTo(
          .toByteArray()));
import org.junit.runners.JUnit4;
import io.grpc.Metadata;
  @Test
          .toByteArray()));
 * Copyright 2024 The gRPC Authors
            .put(stringKey("cloud.platform"), "gcp_kubernetes_engine")

