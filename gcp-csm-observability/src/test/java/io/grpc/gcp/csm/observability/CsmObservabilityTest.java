import io.grpc.inprocess.InProcessChannelBuilder;

        .put(stringKey("csm.remote_workload_type"),              "unknown")
        .put(stringKey("csm.remote_workload_type"),              "gcp_kubernetes_engine")
  @Test
            "CSM_CANONICAL_SERVICE_NAME", "server-has-a-single-name",
        .build();
import io.grpc.xds.ClusterImplLoadBalancerProvider;
        .put(stringKey("csm.mesh_id"),                           "unknown")
import io.grpc.ServerCall;
        .put(stringKey("grpc.method"), "other")
        .put(stringKey("csm.remote_workload_canonical_service"), "unknown")
        .build();
        .put(stringKey("csm.remote_workload_name"),              "fast-server")

      .directExecutor();
            "CSM_WORKLOAD_NAME", "best-client",
            "CSM_WORKLOAD_NAME", "best-client",
import io.grpc.inprocess.InProcessServerBuilder;
        .sdk(openTelemetryTesting.getOpenTelemetry());
        .put(stringKey("csm.remote_workload_project_id"),        "11235813")
        ImmutableMap.of(

  private NameResolverProvider fakeNameResolverProvider;
    register(new FakeNameResolverProvider(target, socketAddress));
    assertMetrics(
                        point -> point.hasAttributes(preexistingClientAttributes))),
    Attributes newServerAttributes = preexistingServerEndAttributes.toBuilder()

        .directExecutor();
            "CSM_CANONICAL_SERVICE_NAME", "server-has-a-single-name",
        preexistingClientAttributes,
        .put(stringKey("grpc.status"), "OK")
    serverCsmBuilder.build().configureServerBuilder(serverBuilder);
            .put(stringKey("cloud.account.id"), "31415926")
        .satisfiesExactlyInAnyOrder(
        preexistingClientEndAttributes,
            "CSM_MESH_ID", "mymesh")::get);
        .put(stringKey("csm.remote_workload_canonical_service"), "server-has-a-single-name")
                .hasName("grpc.client.attempt.rcvd_total_compressed_message_size")

    Attributes preexistingClientEndAttributes = preexistingClientAttributes.toBuilder()
            .put(stringKey("cloud.platform"), "gcp_compute_engine")
                    histogram -> histogram.hasPointsSatisfying(
                        point -> point.hasAttributes(preexistingServerAttributes))),
    Channel channel = grpcCleanupRule.register(channelBuilder.build());
        .put(stringKey("csm.mesh_id"),                           "meshhh")
        .put(stringKey("csm.remote_workload_location"),          "us-central1")
        .build();
        ImmutableMap.of(
        .put(stringKey("grpc.status"), "INVALID_ARGUMENT")
      Attributes newClientAttributes,
  public void nonCsmServer() throws Exception {
            .build(),
    Attributes newServerAttributes = preexistingServerEndAttributes.toBuilder()
        Attributes.builder()
import io.opentelemetry.sdk.testing.junit4.OpenTelemetryRule;
                .hasHistogramSatisfying(

        .put(stringKey("grpc.target"), target)
                        point -> point.hasAttributes(newClientAttributes))),
import io.grpc.CallOptions;
                .putFields("service_namespace",
        .put(stringKey("csm.service_name"),                      "unknown")
             metric -> OpenTelemetryAssertions.assertThat(metric)
        .build();
        preexistingClientAttributes,
    String target = "xds:///csm-test";

        .put(stringKey("csm.service_namespace_name"),            "namespace-0001")
        ImmutableMap.<String, String>of()::get);
  @Rule
             metric -> OpenTelemetryAssertions.assertThat(metric)
                .hasName("grpc.client.attempt.sent_total_compressed_message_size")
            "CSM_CANONICAL_SERVICE_NAME", "canon-service-is-a-client",
    serverCsmBuilder.build().configureServerBuilder(serverBuilder);
    grpcCleanupRule.register(serverBuilder.build().start());
             metric -> OpenTelemetryAssertions.assertThat(metric)
    clientCsmBuilder.build().configureChannelBuilder(channelBuilder);
        .put(stringKey("csm.remote_workload_location"),          "us-central1")
             metric -> OpenTelemetryAssertions.assertThat(metric)
 *
    Channel channel = grpcCleanupRule.register(channelBuilder.build());
import org.junit.runner.RunWith;
import io.grpc.inprocess.InProcessSocketAddress;
                .hasHistogramSatisfying(
        preexistingClientEndAttributes,
  private void assertMetrics(
        ImmutableMap.<String, String>of()::get);
  }
    MetadataExchanger serverExchanger = new MetadataExchanger(
        .put(stringKey("csm.remote_workload_project_id"),        "11235813")
        newServerAttributes);

import io.grpc.ManagedChannelBuilder;
    assertMetrics(
    assertThrows(StatusRuntimeException.class, () ->
    }
        .put(stringKey("grpc.status"), "INVALID_ARGUMENT")
            "CSM_WORKLOAD_NAME", "fast-server",
  @Rule
        .build();
        .put(stringKey("csm.remote_workload_type"),              "unknown")
        ClientCalls.blockingUnaryCall(
            .put(stringKey("cloud.region"), "us-central1")
    Channel channel = grpcCleanupRule.register(channelBuilder.build());


  }
        .put(stringKey("grpc.target"), target)
        .put(stringKey("csm.remote_workload_project_id"),        "31415926")
    CsmObservability.Builder clientCsmBuilder = new CsmObservability.Builder(clientExchanger)
        ImmutableMap.of(
                .hasLongSumSatisfying(
      NameResolverRegistry.getDefaultRegistry().deregister(fakeNameResolverProvider);
  }
    Attributes preexistingServerAttributes = Attributes.builder()
                .hasHistogramSatisfying(
      return next.newCall(method, callOptions);
        .put(stringKey("csm.remote_workload_name"),              "fast-server")
    Attributes preexistingClientEndAttributes = preexistingClientAttributes.toBuilder()
        .sdk(openTelemetryTesting.getOpenTelemetry());
        .put(stringKey("csm.remote_workload_name"),              "fast-server")
            "CSM_MESH_ID", "meshhh")::get);
        .build();
          call.close(status, new Metadata());
                .hasName("grpc.server.call.sent_total_compressed_message_size")
        .put(stringKey("csm.mesh_id"),                           "mymesh")
        .build();
        .put(stringKey("grpc.status"), "OK")
        .put(stringKey("csm.remote_workload_canonical_service"), "canon-service-is-a-client")
        .intercept(new ProvideFilterMetadataInterceptor(
        .put(stringKey("csm.service_name"),                      "second-server-name")
        .sdk(openTelemetryTesting.getOpenTelemetry());
        .put(stringKey("csm.remote_workload_project_id"),        "31415926")
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
        .put(stringKey("csm.remote_workload_canonical_service"), "canon-service-is-a-client")
    public ProvideFilterMetadataInterceptor(ImmutableMap<String, Struct> filterMetadata) {
    Attributes preexistingClientEndAttributes = preexistingClientAttributes.toBuilder()
    Attributes preexistingServerAttributes = Attributes.builder()
        .sdk(openTelemetryTesting.getOpenTelemetry());
  @After
    ClientCalls.blockingUnaryCall(
        .build();
    Attributes preexistingServerEndAttributes = preexistingServerAttributes.toBuilder()
        .put(stringKey("csm.service_namespace_name"),            "unknown")
        preexistingServerAttributes,
          .accept(filterMetadata);
            .put(stringKey("cloud.region"), "us-central1")
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
import io.grpc.StatusRuntimeException;
        ImmutableMap.of(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    grpcCleanupRule.register(serverBuilder.build().start());
    register(new FakeNameResolverProvider(target, socketAddress));
    MetadataExchanger serverExchanger = new MetadataExchanger(
  }
             metric -> OpenTelemetryAssertions.assertThat(metric)
        .put(stringKey("csm.service_namespace_name"),            "unknown")
            .put(stringKey("cloud.platform"), "gcp_kubernetes_engine")
    Attributes newServerAttributes = preexistingServerEndAttributes.toBuilder()
    OpenTelemetryAssertions.assertThat(openTelemetryTesting.getMetrics())
        .build();
        Attributes.builder()
        .build();
        preexistingServerAttributes,
        .build();
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
          }
        .put(stringKey("csm.mesh_id"),                           "mymesh")
            .put(stringKey("cloud.region"), "us-central1")
            .put(stringKey("cloud.availability_zone"), "us-east2-c")
@RunWith(JUnit4.class)
        .put(stringKey("grpc.method"), "other")
                        point -> point.hasAttributes(preexistingClientAttributes))),
                        point -> point.hasAttributes(newClientAttributes))),
            .build(),
        preexistingServerAttributes,
        .put(stringKey("csm.remote_workload_name"),              "best-client")
        .put(stringKey("grpc.status"), "OK")
            "CSM_MESH_ID", "mymesh")::get);
    Attributes preexistingClientAttributes = Attributes.builder()
import org.junit.After;
import io.grpc.ClientInterceptor;

    Attributes newServerAttributes = preexistingServerEndAttributes.toBuilder()
import static org.junit.Assert.assertThrows;

    serverCsmBuilder.build().configureServerBuilder(serverBuilder);
  public void unknownDataExchange() throws Exception {
  @Test
import io.grpc.internal.testing.FakeNameResolverProvider;

            .put(stringKey("k8s.namespace.name"), "namespace-aeiou")
        .addMethod(TestMethodDescriptors.voidMethod(), (call, headers) -> {
        .put(stringKey("grpc.method"), "other")
        .put(stringKey("csm.workload_canonical_service"),        "canon-service-is-a-client")
        .put(stringKey("grpc.method"), "other")
  public void gceExchange() throws Exception {
        .put(stringKey("csm.remote_workload_type"),              "gcp_compute_engine")
        newServerAttributes);

            "CSM_WORKLOAD_NAME", "fast-server",
 * Copyright 2024 The gRPC Authors


                    histogram -> histogram.hasPointsSatisfying(
                .hasName("grpc.client.call.duration")
    ClientCalls.blockingUnaryCall(
        .put(stringKey("csm.mesh_id"),                           "unknown")
 * you may not use this file except in compliance with the License.
    MetadataExchanger clientExchanger = new MetadataExchanger(
  }
      Attributes newServerAttributes) {
            call.sendMessage(null);
        .put(stringKey("csm.remote_workload_type"),              "unknown")
        .put(stringKey("csm.remote_workload_namespace_name"),    "namespace-1e43c")
            call.sendHeaders(new Metadata());
  private ServerBuilder<?> serverBuilder = InProcessServerBuilder.forAddress(socketAddress)

      .addService(voidService(Status.OK))
    MetadataExchanger clientExchanger = new MetadataExchanger(
        .put(stringKey("csm.remote_workload_namespace_name"),    "namespace-aeiou")
        .put(stringKey("csm.remote_workload_location"),          "us-central1")
        .put(stringKey("csm.remote_workload_name"),              "best-client")

        .build();
                .hasLongSumSatisfying(
    Attributes preexistingClientAttributes = Attributes.builder()
    Channel channel = grpcCleanupRule.register(channelBuilder.build());
        })
      Attributes preexistingClientEndAttributes,
    ClientCalls.blockingUnaryCall(
 * limitations under the License.
    register(new FakeNameResolverProvider(target, socketAddress));

        .put(stringKey("csm.mesh_id"),                           "meshhh")
            .put(stringKey("cloud.availability_zone"), "us-east2-c")
import io.grpc.NameResolverProvider;
 * You may obtain a copy of the License at
        .sdk(openTelemetryTesting.getOpenTelemetry());
    Attributes preexistingServerAttributes = Attributes.builder()
    String target = "xds:///csm-test";
             metric -> OpenTelemetryAssertions.assertThat(metric)

            "CSM_CANONICAL_SERVICE_NAME", "server-has-a-single-name",
    String target = "xds:///csm-test";
    Attributes preexistingServerAttributes = Attributes.builder()
 * distributed under the License is distributed on an "AS IS" BASIS,
        .build();
             metric -> OpenTelemetryAssertions.assertThat(metric)
                    histogram -> histogram.hasPointsSatisfying(
    MetadataExchanger clientExchanger = new MetadataExchanger(
import io.grpc.Channel;
                    longSum -> longSum.hasPointsSatisfying(
        .put(stringKey("grpc.status"), "OK")
        .directExecutor()
        .put(stringKey("grpc.target"), target)
            ImmutableMap.of("com.google.csm.telemetry_labels", Struct.newBuilder()
  @Test
                    histogram -> histogram.hasPointsSatisfying(
        Attributes.builder().build(),
    clientCsmBuilder.build().configureChannelBuilder(channelBuilder);
            .put(stringKey("cloud.account.id"), "11235813")
import com.google.common.collect.ImmutableMap;
        newClientAttributes,
    CsmObservability.Builder serverCsmBuilder = new CsmObservability.Builder(serverExchanger)

    @Override
  @Test
        .put(stringKey("csm.workload_canonical_service"),        "unknown")
    Attributes newClientAttributes = preexistingClientEndAttributes.toBuilder()

        ImmutableMap.<String, String>of()::get);
    CsmObservability.Builder clientCsmBuilder = new CsmObservability.Builder(clientExchanger)
        Attributes.builder()
        .put(stringKey("csm.workload_canonical_service"),        "server-has-a-single-name")
    Attributes preexistingClientEndAttributes = preexistingClientAttributes.toBuilder()
        .put(stringKey("csm.mesh_id"),                           "meshhh")
    String target = "xds:///csm-test-k8s";
    CsmObservability.Builder clientCsmBuilder = new CsmObservability.Builder(clientExchanger)
                .hasHistogramSatisfying(
        .put(stringKey("csm.remote_workload_canonical_service"), "unknown")
        .put(stringKey("csm.remote_workload_canonical_service"), "server-has-a-single-name")
             metric -> OpenTelemetryAssertions.assertThat(metric)
    }
      Attributes preexistingServerAttributes,
    Channel channel = grpcCleanupRule.register(channelBuilder.build());
                    histogram -> histogram.hasPointsSatisfying(
        .build();
        ImmutableMap.<String, String>of()::get);
            .put(stringKey("cloud.platform"), "gcp_kubernetes_engine")

/** Tests for {@link CsmObservability}. */
                    histogram -> histogram.hasPointsSatisfying(
        .intercept(new ProvideFilterMetadataInterceptor(ImmutableMap.<String, Struct>of()));
        .build();
    CsmObservability.Builder serverCsmBuilder = new CsmObservability.Builder(serverExchanger)
                        point -> point.hasAttributes(newClientAttributes))),
  }
                        point -> point.hasAttributes(newServerAttributes))),
                .hasHistogramSatisfying(
        preexistingServerAttributes,
        .put(stringKey("grpc.method"), "other")
    ClientCalls.blockingUnaryCall(
import static com.google.common.truth.Truth.assertThat;
 * Unless required by applicable law or agreed to in writing, software
        .put(stringKey("grpc.method"), "other")
    grpcCleanupRule.register(serverBuilder.build().start());
        .sdk(openTelemetryTesting.getOpenTelemetry());
                    histogram -> histogram.hasPointsSatisfying(

        .directExecutor();
                .hasName("grpc.server.call.started")
        .put(stringKey("csm.remote_workload_project_id"),        "31415926")
        .put(stringKey("csm.mesh_id"),                           "unknown")
        .put(stringKey("csm.remote_workload_location"),          "us-east2-c")
public final class CsmObservabilityTest {
import io.grpc.NameResolverRegistry;
    MetadataExchanger serverExchanger = new MetadataExchanger(
        .put(stringKey("csm.workload_canonical_service"),        "server-has-a-single-name")
import io.opentelemetry.api.common.Attributes;
        .put(stringKey("csm.remote_workload_canonical_service"), "server-has-a-single-name")
        newClientAttributes,
            .put(stringKey("cloud.platform"), "gcp_compute_engine")
        channel, TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT, null);
 *
    Attributes newClientAttributes = preexistingClientEndAttributes.toBuilder()
        Attributes.builder()
      Attributes preexistingClientAttributes,
        channel, TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT, null);

            .put(stringKey("cloud.account.id"), "31415926")
import com.google.protobuf.Struct;
        .put(stringKey("grpc.status"), "OK")
        ImmutableMap.of(
  public void nonCsmClient() throws Exception {
        channel, TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT, null);
        .build();
        .put(stringKey("csm.workload_canonical_service"),        "unknown")
        .put(stringKey("csm.service_name"),                      "unknown")
        ImmutableMap.of(
 *     http://www.apache.org/licenses/LICENSE-2.0
                    longSum -> longSum.hasPointsSatisfying(
    }
        .put(stringKey("csm.workload_canonical_service"),        "unknown")
  @Test
        .sdk(openTelemetryTesting.getOpenTelemetry());
        preexistingClientAttributes,
        .build();
        .build();
  }
    MetadataExchanger serverExchanger = new MetadataExchanger(
        .build();
package io.grpc.gcp.csm.observability;
        .build();
          if (status.isOk()) {
    if (fakeNameResolverProvider != null) {
        .put(stringKey("csm.remote_workload_type"),              "gcp_compute_engine")
}
      callOptions.getOption(ClusterImplLoadBalancerProvider.FILTER_METADATA_CONSUMER)
    MetadataExchanger clientExchanger = new MetadataExchanger(
    Attributes newClientAttributes = preexistingClientEndAttributes.toBuilder()
    ClientCalls.blockingUnaryCall(
        .put(stringKey("csm.service_name"),                      "unknown")
        .sdk(openTelemetryTesting.getOpenTelemetry());
        ImmutableMap.<String, String>of()::get);
    assertMetrics(
        .put(stringKey("csm.remote_workload_type"),              "gcp_compute_engine")
        Attributes.builder()
        preexistingClientEndAttributes,
                .hasHistogramSatisfying(
            "CSM_MESH_ID", "mymesh")::get);
    Attributes preexistingClientEndAttributes = preexistingClientAttributes.toBuilder()
    register(new FakeNameResolverProvider(target, socketAddress));
                        point -> point.hasAttributes(newServerAttributes))),
        .put(stringKey("csm.workload_canonical_service"),        "server-has-a-single-name")
    OpenTelemetryAssertions.assertThat(openTelemetryTesting.getMetrics())
            .build(),
             metric -> OpenTelemetryAssertions.assertThat(metric)
            .build(),
          return new ServerCall.Listener<Void>() {};
        .put(stringKey("csm.remote_workload_type"),              "gcp_compute_engine")
    return ServerServiceDefinition.builder(TestMethodDescriptors.voidMethod().getServiceName())
        channel, TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT, null);
            "CSM_CANONICAL_SERVICE_NAME", "canon-service-is-a-client",
    grpcCleanupRule.register(serverBuilder.build().start());
                        point -> point.hasAttributes(preexistingClientEndAttributes))),
        .put(stringKey("grpc.method"), "other")
            "CSM_MESH_ID", "meshhh")::get);
    clientCsmBuilder.build().configureChannelBuilder(channelBuilder);
                        point -> point.hasAttributes(newServerAttributes))));
        .put(stringKey("csm.remote_workload_canonical_service"), "unknown")
                .hasName("grpc.client.attempt.duration")
    CsmObservability.Builder serverCsmBuilder = new CsmObservability.Builder(serverExchanger)
            "CSM_CANONICAL_SERVICE_NAME", "canon-service-is-a-client",
        .put(stringKey("csm.remote_workload_type"),              "gcp_kubernetes_engine")
        .put(stringKey("csm.remote_workload_canonical_service"), "unknown")
            .put(stringKey("cloud.account.id"), "31415926")
            .put(stringKey("cloud.region"), "us-east2")
    CsmObservability.Builder serverCsmBuilder = new CsmObservability.Builder(serverExchanger)
      this.filterMetadata = filterMetadata;
        Attributes.builder().build(),
                    Value.newBuilder().setStringValue("namespace-0001").build())

    MetadataExchanger clientExchanger = new MetadataExchanger(
    Attributes newServerAttributes = preexistingServerEndAttributes.toBuilder()
    Attributes preexistingServerEndAttributes = preexistingServerAttributes.toBuilder()
        .put(stringKey("grpc.method"), "other")
        .put(stringKey("grpc.method"), "other")

            "CSM_WORKLOAD_NAME", "fast-server",
        .put(stringKey("grpc.status"), "OK")
        .put(stringKey("grpc.status"), "OK")
    String target = "xds:///csm-test";
    Attributes newClientAttributes = preexistingClientEndAttributes.toBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
    Attributes preexistingClientAttributes = Attributes.builder()
        newServerAttributes);

        .build();
                .build())));
                    longSum -> longSum.hasPointsSatisfying(
        .put(stringKey("csm.service_namespace_name"),            "unknown")
import io.grpc.Status;
                .hasHistogramSatisfying(
            .build(),
        .build();
        newServerAttributes);
 */
            .put(stringKey("k8s.namespace.name"), "namespace-1e43c")
    clientCsmBuilder.build().configureChannelBuilder(channelBuilder);
        .directExecutor()
        preexistingClientEndAttributes,
    MetadataExchanger clientExchanger = new MetadataExchanger(
    CsmObservability.Builder serverCsmBuilder = new CsmObservability.Builder(serverExchanger)
        .build();
            "CSM_WORKLOAD_NAME", "best-client",
                        point -> point.hasAttributes(newClientAttributes))),
        .put(stringKey("csm.service_name"),                      "unknown")
        preexistingClientEndAttributes,
        Attributes.builder()
    Attributes preexistingClientAttributes = Attributes.builder()

    ManagedChannelBuilder<?> channelBuilder = InProcessChannelBuilder.forTarget(target)
        .put(stringKey("csm.service_namespace_name"),            "unknown")
        Attributes.builder().build(),
                .hasName("grpc.server.call.duration")
import io.grpc.ServerServiceDefinition;
                .hasName("grpc.server.call.rcvd_total_compressed_message_size")
        .put(stringKey("csm.remote_workload_project_id"),        "11235813")
  }
import io.grpc.stub.ClientCalls;
        preexistingServerAttributes,
        .put(stringKey("grpc.target"), target)
    clientCsmBuilder.build().configureChannelBuilder(channelBuilder);
    CsmObservability.Builder clientCsmBuilder = new CsmObservability.Builder(clientExchanger)
    grpcCleanupRule.register(serverBuilder.build().start());
             metric -> OpenTelemetryAssertions.assertThat(metric)
    assertMetrics(

  private static ServerServiceDefinition voidService(Status status) {
    register(new FakeNameResolverProvider(target, socketAddress));
        .put(stringKey("csm.workload_canonical_service"),        "canon-service-is-a-client")
/*
        .sdk(openTelemetryTesting.getOpenTelemetry());
                        point -> point.hasAttributes(newClientAttributes))),
                .hasName("grpc.client.attempt.started")
import org.junit.runners.JUnit4;
    Attributes preexistingServerAttributes = Attributes.builder()
        .put(stringKey("csm.workload_canonical_service"),        "unknown")
        .put(stringKey("grpc.status"), "OK")
             metric -> OpenTelemetryAssertions.assertThat(metric)
  }
    NameResolverRegistry.getDefaultRegistry().register(provider);
    fakeNameResolverProvider = provider;
        .put(stringKey("csm.mesh_id"),                           "unknown")
            channel, TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT, null));
                    histogram -> histogram.hasPointsSatisfying(
import io.grpc.ClientCall;
        .satisfiesExactlyInAnyOrder(
        channel, TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT, null);
    Attributes preexistingServerEndAttributes = preexistingServerAttributes.toBuilder()
        .put(stringKey("grpc.method"), "other")
    Attributes preexistingClientAttributes = Attributes.builder()
            .build(),
  }
        .put(stringKey("grpc.method"), "other")
    Attributes newClientAttributes = preexistingClientEndAttributes.toBuilder()
  }
            .put(stringKey("k8s.cluster.name"), "mycluster2")
import io.grpc.testing.GrpcCleanupRule;
             metric -> OpenTelemetryAssertions.assertThat(metric)
    ManagedChannelBuilder<?> channelBuilder = InProcessChannelBuilder.forTarget(target)
            .put(stringKey("cloud.region"), "us-east2")
        .build();
        preexistingClientAttributes,
            "CSM_MESH_ID", "meshhh")::get);
            .put(stringKey("k8s.cluster.name"), "mycluster1")
                .putFields("service_name",
  private static class ProvideFilterMetadataInterceptor implements ClientInterceptor {
                    Value.newBuilder().setStringValue("second-server-name").build())
            .put(stringKey("cloud.account.id"), "11235813")
                .hasHistogramSatisfying(
                    histogram -> histogram.hasPointsSatisfying(
    ManagedChannelBuilder<?> channelBuilder = InProcessChannelBuilder.forTarget(target)
    register(new FakeNameResolverProvider(target, socketAddress));
    Attributes preexistingServerEndAttributes = preexistingServerAttributes.toBuilder()
import com.google.protobuf.Value;
import io.grpc.testing.TestMethodDescriptors;
        .put(stringKey("csm.remote_workload_cluster_name"),      "mycluster1")
        .put(stringKey("csm.remote_workload_cluster_name"),      "mycluster2")

  public void k8sExchange() throws Exception {
        .build();
        .put(stringKey("csm.remote_workload_type"),              "unknown")
        .put(stringKey("grpc.status"), "OK")
        newClientAttributes,
        Attributes.builder()
            .put(stringKey("cloud.region"), "us-east2")
        .directExecutor();
                        point -> point.hasAttributes(newClientAttributes))),
  public final OpenTelemetryRule openTelemetryTesting = OpenTelemetryRule.create();
                    histogram -> histogram.hasPointsSatisfying(
                        point -> point.hasAttributes(preexistingClientEndAttributes))));
        .directExecutor();
  public void trailersOnly() throws Exception {
                .hasHistogramSatisfying(
        .put(stringKey("csm.remote_workload_location"),          "us-east2-c")
            .put(stringKey("cloud.account.id"), "11235813")


import static io.opentelemetry.api.common.AttributeKey.stringKey;
                .hasName("grpc.client.attempt.sent_total_compressed_message_size")
    Attributes preexistingClientEndAttributes = preexistingClientAttributes.toBuilder()
import io.opentelemetry.sdk.testing.assertj.OpenTelemetryAssertions;
        preexistingClientEndAttributes,
import io.grpc.ServerBuilder;
    serverBuilder.addService(voidService(Status.INVALID_ARGUMENT));
        .put(stringKey("csm.workload_canonical_service"),        "canon-service-is-a-client")
                .hasHistogramSatisfying(
        preexistingClientAttributes,
        .put(stringKey("grpc.target"), target)
             metric -> OpenTelemetryAssertions.assertThat(metric)
    ManagedChannelBuilder<?> channelBuilder = InProcessChannelBuilder.forTarget(target)

            .put(stringKey("cloud.platform"), "gcp_compute_engine")
    Channel channel = grpcCleanupRule.register(channelBuilder.build());
        .put(stringKey("grpc.target"), target)
    ManagedChannelBuilder<?> channelBuilder = InProcessChannelBuilder.forTarget(target)
  public void tearDown() {
                    histogram -> histogram.hasPointsSatisfying(
        .build();
        newClientAttributes,
        Attributes.builder().build(),
  private void register(NameResolverProvider provider) {
                .hasHistogramSatisfying(
        .build();
 * See the License for the specific language governing permissions and
            .put(stringKey("cloud.availability_zone"), "us-east2-c")
    CsmObservability.Builder clientCsmBuilder = new CsmObservability.Builder(clientExchanger)
    String target = "xds://not-a-csm-authority/csm-test";
    Attributes preexistingClientAttributes = Attributes.builder()
            .build(),
    serverCsmBuilder.build().configureServerBuilder(serverBuilder);
        .build();
    clientCsmBuilder.build().configureChannelBuilder(channelBuilder);

                .hasName("grpc.client.attempt.started")

        .put(stringKey("csm.remote_workload_canonical_service"), "canon-service-is-a-client")
    assertThat(fakeNameResolverProvider).isNull();
        .sdk(openTelemetryTesting.getOpenTelemetry());
import org.junit.Rule;
    MetadataExchanger serverExchanger = new MetadataExchanger(
  private InProcessSocketAddress socketAddress = new InProcessSocketAddress("csm-test-server");
 *
    Attributes preexistingServerEndAttributes = preexistingServerAttributes.toBuilder()
        .put(stringKey("csm.remote_workload_name"),              "best-client")
    // Trailers-only
        newServerAttributes);
    ManagedChannelBuilder<?> channelBuilder = InProcessChannelBuilder.forTarget(target)
             metric -> OpenTelemetryAssertions.assertThat(metric)
import io.grpc.Metadata;
                .hasName("grpc.client.attempt.rcvd_total_compressed_message_size")
    assertMetrics(
    serverCsmBuilder.build().configureServerBuilder(serverBuilder);
    CsmObservability.Builder clientCsmBuilder = new CsmObservability.Builder(clientExchanger)
                .hasLongSumSatisfying(
                .hasName("grpc.client.attempt.duration")
        .sdk(openTelemetryTesting.getOpenTelemetry());
        .build();
    private final ImmutableMap<String, Struct> filterMetadata;
import org.junit.Test;
  @Test
        .put(stringKey("csm.remote_workload_location"),          "us-east2-c")

        .put(stringKey("csm.mesh_id"),                           "mymesh")
            .put(stringKey("cloud.platform"), "gcp_kubernetes_engine")
        .build();
        .build();
import io.grpc.MethodDescriptor;
                .hasName("grpc.client.call.duration")
        .build();
            .put(stringKey("cloud.platform"), "gcp_compute_engine")
    grpcCleanupRule.register(serverBuilder.build().start());
        .build();
