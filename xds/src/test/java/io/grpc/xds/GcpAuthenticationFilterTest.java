    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);
    ClientInterceptor interceptor2
        CLUSTER_NAME,

        .setListener(ldsUpdate)
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);

        "127.0.0.5", ENDPOINT_PORT, 0, true, ENDPOINT_HOSTNAME, ImmutableMap.of());
    assertNull(result.config);
    verify(mockChannel4).newCall(eq(methodDescriptor), captor.capture());
    } catch (ResourceInvalidException ex) {
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
import static org.junit.Assert.assertSame;
        filter.buildClientInterceptor(new GcpAuthenticationConfig(1), null, null);
    CallOptions callOptionsWithXds = CallOptions.DEFAULT;
    ConfigOrError<GcpAuthenticationConfig> result =
    clusterConfig = new XdsConfig.XdsClusterConfig(

    }
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))

  public void testLruCacheAcrossInterceptors() throws IOException, ResourceInvalidException {
        cdsUpdate,
    interceptor1.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
    } catch (IOException ex) {
import com.google.protobuf.UInt64Value;
import static org.junit.Assert.assertNotNull;
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster")
  @Test

        .setRoute(rdsUpdate)
    Channel mockChannel3 = Mockito.mock(Channel.class);
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
    parsedMetadata.put("FILTER_INSTANCE_NAME", new AudienceWrapper("TEST_AUDIENCE"));
    interceptor2.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel2);
      return null;
    Channel mockChannel = Mockito.mock(Channel.class);
  }
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
 * limitations under the License.
    Channel mockChannel = mock(Channel.class);
  @Test
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
        .newCall(eq(methodDescriptor), callOptionsCaptor.capture());
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(
    Channel mockChannel2 = Mockito.mock(Channel.class);
        .setListener(ldsUpdate)
    ClientInterceptor interceptor4 =
    CallOptions options3 = captor.getValue();
        interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
  @Test
import io.envoyproxy.envoy.extensions.filters.http.gcp_authn.v3.GcpAuthnFilterConfig;
    CallOptions firstCapturedOptions = callOptionsCaptor.getAllValues().get(0);
 * Unless required by applicable law or agreed to in writing, software
        = filter.buildClientInterceptor(new GcpAuthenticationConfig(2), null, null);
    Channel mockChannel = mock(Channel.class);
        .build();
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
    lbEndpointsMap.put(
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
        CLUSTER_NAME, getCdsUpdate2(), new EndpointConfig(StatusOr.fromValue(edsUpdate)));

    defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
    assertTrue(call instanceof FailingClientCall);
import io.grpc.CallOptions;
    GcpAuthnFilterConfig config = GcpAuthnFilterConfig.newBuilder()
    Channel mockChannel = mock(Channel.class);
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Channel;
        CLUSTER_NAME,

import org.junit.Before;
    LbEndpoint lbEndpoint = LbEndpoint.create(
    ClientInterceptor interceptor1 =
import static io.grpc.xds.XdsTestUtils.RDS_NAME;
    ArgumentCaptor<CallOptions> callOptionsCaptor = ArgumentCaptor.forClass(CallOptions.class);
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
    ClientCall<Void, Void> call =
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
    } catch (IOException ex) {
    Channel mockChannel4 = Mockito.mock(Channel.class);
        = filter.buildClientInterceptor(new GcpAuthenticationConfig(1), null, null);

    try {
        CLUSTER_NAME,
    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);
import com.google.protobuf.Empty;
import static io.grpc.xds.XdsTestUtils.ENDPOINT_PORT;
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
    FailingClientCall<Void, Void> clientCall = (FailingClientCall<Void, Void>) call;
        new EndpointConfig(StatusOr.fromValue(edsUpdate)));
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);

import static org.junit.Assert.assertEquals;
        buildRouteConfiguration("my-server", RDS_NAME, CLUSTER_NAME);
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
import io.grpc.xds.XdsListenerResource.LdsUpdate;
import io.grpc.Status;
import static org.mockito.Mockito.times;
  private static final CdsUpdate cdsUpdate = getCdsUpdate();
import com.google.common.collect.ImmutableMap;
    CallOptions capturedOptions1 = callOptionsCaptor.getAllValues().get(0);
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();

import static io.grpc.xds.XdsNameResolver.CLUSTER_SELECTION_KEY;

        interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
import io.grpc.xds.client.Locality;

 *
        .setRoute(rdsUpdate)
    ClientCall<Void, Void> call =
        .addCluster("custer0", StatusOr.fromValue(clusterConfig)).build();
    assertSame(capturedOptions1.getCredentials(), capturedOptions2.getCredentials());
        .setListener(ldsUpdate)
 * See the License for the specific language governing permissions and
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(
    assertNull(result.errorDetail);
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 2);
import org.junit.runners.JUnit4;
    ClientCall<Void, Void> call =
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
      return null;
  @Test
        .setRoute(rdsUpdate)
  public void testClientInterceptor_incorrectClusterName() throws Exception {
import java.util.HashMap;
    ConfigOrError<GcpAuthenticationConfig> result = FILTER_PROVIDER.parseFilterConfig(anyMessage);
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);
    verify(mockChannel).newCall(methodDescriptor, callOptionsWithXds);
import static io.grpc.xds.XdsTestUtils.buildRouteConfiguration;


    verify(mockChannel1).newCall(eq(methodDescriptor), captor.capture());
  private static CdsUpdate getCdsUpdate2() {

public class GcpAuthenticationFilterTest {
  @Test
    interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
  public void testParseFilterConfig_withZeroCacheSize() {
import java.util.Collections;
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
    assertTrue(call instanceof FailingClientCall);
import com.google.common.collect.ImmutableList;
    }
    interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
    interceptor3.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel3);
    Channel mockChannel = Mockito.mock(Channel.class);
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
        new EndpointConfig(StatusOr.fromValue(edsUpdate)));
    System.setProperty("GRPC_EXPERIMENTAL_XDS_GCP_AUTHENTICATION_FILTER", "true");

import org.mockito.Mockito;
    FailingClientCall<Void, Void> clientCall = (FailingClientCall<Void, Void>) call;
  public void testClientInterceptor_xdsConfigDoesNotExist() throws Exception {
  @Test
import io.grpc.StatusOr;
import static org.mockito.ArgumentMatchers.eq;
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0");
    assertNotNull(firstCapturedOptions.getCredentials());
    CallOptions options2 = captor.getValue();
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
        CLUSTER_NAME, cdsUpdate, new EndpointConfig(StatusOr.fromValue(edsUpdate)));

    assertThat(new GcpAuthenticationFilter("FILTER_INSTANCE_NAME1", 10))
    ClientCall<Void, Void> call = interceptor.interceptCall(

import static io.grpc.xds.XdsNameResolver.XDS_CONFIG_CALL_OPTION_KEY;
        .lbPolicyConfig(getWrrLbConfigAsMap());
    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);
  private static LdsUpdate getLdsUpdate() {
    assertTrue(result.errorDetail.contains("cache_config.cache_size must be greater than zero"));
        .setCacheConfig(TokenCacheConfig.newBuilder().setCacheSize(UInt64Value.of(20)))

    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
      CdsUpdate.Builder cdsUpdate = CdsUpdate.forEds(
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
import io.grpc.xds.XdsClusterResource.CdsUpdate;
        CLUSTER_NAME,
    verify(mockChannel, times(2))
  }
  private static EdsUpdate getEdsUpdate() {
        .newCall(eq(methodDescriptor), callOptionsCaptor.capture());
    FailingClientCall<Void, Void> clientCall = (FailingClientCall<Void, Void>) call;
        XdsTestUtils.EMPTY_BOOTSTRAPPER_SERVER_INFO, "0", "0", null, null, null);
        .setRoute(rdsUpdate)
    assertNotNull(result.errorDetail);
import org.junit.runner.RunWith;
    CallOptions capturedOptions = callOptionsCaptor.getAllValues().get(0);

    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))

@RunWith(JUnit4.class)
          .lbPolicyConfig(getWrrLbConfigAsMap());

import static io.grpc.xds.XdsTestUtils.getWrrLbConfigAsMap;
    CallOptions capturedOptions2 = callOptionsCaptor.getAllValues().get(1);
        methodDescriptor, callOptionsWithXds, mockChannel);
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);
    assertSame(firstCapturedOptions.getCredentials(), secondCapturedOptions.getCredentials());

    verify(mockChannel3).newCall(eq(methodDescriptor), captor.capture());
  private static CdsUpdate getCdsUpdate() {
    parsedMetadata.put("FILTER_INSTANCE_NAME", new AudienceWrapper("NEW_TEST_AUDIENCE"));
  private static RdsUpdate getRdsUpdate() {
    interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
    ClientInterceptor interceptor1
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();
    CdsUpdate.Builder cdsUpdate = CdsUpdate.forEds(
 *
    Channel mockChannel = Mockito.mock(Channel.class);
import static org.junit.Assert.assertNull;
    FailingClientCall<Void, Void> clientCall = (FailingClientCall<Void, Void>) call;
    ArgumentCaptor<CallOptions> captor = ArgumentCaptor.forClass(CallOptions.class);
    assertThat(result.errorDetail).contains("Invalid config type");
  }
    Channel mockChannel = Mockito.mock(Channel.class);
    interceptor2.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
    Any anyMessage = Any.pack(config);

    assertTrue(call instanceof FailingClientCall);
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
import java.io.IOException;
        .setRoute(rdsUpdate)
  private static CdsUpdate getCdsUpdateWithIncorrectAudienceWrapper() throws IOException {
  @Before
    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);

        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
  }
import org.junit.Test;
  public void testClientInterceptor_statusOrError() throws Exception {
    interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
        .build();
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();

    verify(mockChannel, times(2))
        CLUSTER_NAME, cdsUpdate, new EndpointConfig(StatusOr.fromValue(edsUpdate)));
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();
      return null;
    Channel mockChannel1 = Mockito.mock(Channel.class);
    verify(mockChannel).newCall(eq(methodDescriptor), callOptionsCaptor.capture());
    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);
    Filter.NamedFilterConfig routerFilterConfig = new Filter.NamedFilterConfig(
  }
    return cdsUpdate.parsedMetadata(parsedMetadata.build()).build();

        cdsUpdate,
  }
      return XdsRouteConfigureResource.getInstance().doParse(args, routeConfiguration);

        .isNotEqualTo(new GcpAuthenticationFilter("FILTER_INSTANCE_NAME1", 10));
        CLUSTER_NAME, cdsUpdate, new EndpointConfig(StatusOr.fromValue(edsUpdate)));
    // This will create new credential for audience1 because it has been evicted
        interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
  }
    try {
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
    ClientInterceptor interceptor3 =
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);

    assertThat(clientCall.error.getDescription()).contains("GCP Authn found wrong type");
  public void testClientInterceptor_createsAndReusesCachedCredentials()
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
        0L, RDS_NAME, Collections.singletonList(routerFilterConfig));

import com.google.protobuf.Message;
 */
        cdsUpdate,
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);


    assertNotSame(options1.getCredentials(), options4.getCredentials());
    ArgumentCaptor<CallOptions> callOptionsCaptor = ArgumentCaptor.forClass(CallOptions.class);
    verify(mockChannel).newCall(eq(methodDescriptor), callOptionsCaptor.capture());
import io.grpc.ClientInterceptor;
    verify(mockChannel2).newCall(eq(methodDescriptor), captor.capture());
  public void testLruCacheEvictionOnResize() throws IOException, ResourceInvalidException {

    assertThat(clientCall.error.getDescription()).contains("does not contain xds cluster");
import static io.grpc.xds.XdsTestUtils.CLUSTER_NAME;
    return XdsListenerResource.LdsUpdate.forApiListener(httpConnectionManager);

        .withOption(CLUSTER_SELECTION_KEY, "cluster0")
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
    defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(

    assertNotNull(capturedOptions2.getCredentials());
        StatusOr.fromStatus(Status.NOT_FOUND.withDescription("Cluster resource not found"));
        filter.buildClientInterceptor(new GcpAuthenticationConfig(1), null, null);
    Map<Locality, LocalityLbEndpoints> lbEndpointsMap = new HashMap<>();
      throws IOException, ResourceInvalidException {
    callOptionsWithXds = CallOptions.DEFAULT
import static com.google.common.truth.Truth.assertThat;
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(
        cdsUpdate,
  }
import io.grpc.xds.Endpoints.LbEndpoint;
  @Test
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 2);
              CLUSTER_NAME, EDS_NAME, null, null, null, null, false, null)
        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
        .setRoute(rdsUpdate)
import io.grpc.xds.XdsEndpointResource.EdsUpdate;
      return cdsUpdate.parsedMetadata(parsedMetadata.build()).build();
  public void testClientInterceptor_success() throws IOException, ResourceInvalidException {
    GcpAuthnFilterConfig config = GcpAuthnFilterConfig.newBuilder()
    }
    clusterConfig = new XdsConfig.XdsClusterConfig(
    StatusOr<XdsClusterConfig> errorCluster =

import io.grpc.testing.TestMethodDescriptors;
import static org.mockito.Mockito.mock;
    return new XdsEndpointResource.EdsUpdate(EDS_NAME, lbEndpointsMap, Collections.emptyList());
import static org.junit.Assert.assertNotSame;
        .setListener(ldsUpdate)
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
import java.util.Map;
import static io.grpc.xds.XdsTestUtils.EDS_NAME;
      new GcpAuthenticationFilter.Provider();
            CLUSTER_NAME, EDS_NAME, null, null, null, null, false, null)
 * Copyright 2024 The gRPC Authors
  }
        LocalityLbEndpoints.create(ImmutableList.of(lbEndpoint), 10, 0, ImmutableMap.of()));
        filter.buildClientInterceptor(new GcpAuthenticationConfig(1), null, null);
    CallOptions options4 = captor.getValue();
        .setRoute(rdsUpdate)
    // This will evict the credential for audience1 and add new credential for audience2
    interceptor4.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel4);
  public void testParseFilterConfig_withValidConfig() {
  }
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
        .setListener(ldsUpdate)
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();
        .setListener(ldsUpdate)
    assertNotNull(capturedOptions1.getCredentials());
package io.grpc.xds;
        .setListener(ldsUpdate)
    ClientCall<Void, Void> call =
  public void testClientInterceptor_clusterSelectionKeyWithoutPrefix() throws Exception {


    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
    Channel mockChannel = mock(Channel.class);
    assertThat(clientCall.error.getDescription()).contains("Cluster resource not found");
 * You may obtain a copy of the License at
import io.grpc.xds.GcpAuthenticationFilter.AudienceMetadataParser.AudienceWrapper;
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
import static io.grpc.xds.XdsTestUtils.ENDPOINT_HOSTNAME;

import io.grpc.xds.XdsConfig.XdsClusterConfig;
  @Test
          .lbPolicyConfig(getWrrLbConfigAsMap());
        .setRoute(rdsUpdate)
  private static final LdsUpdate ldsUpdate = getLdsUpdate();
    assertThat(FILTER_PROVIDER.isClientFilter()).isTrue();
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forRdsName(
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;

        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
import io.grpc.ClientCall;
        "router", RouterFilter.ROUTER_CONFIG);

    assertSame(options1.getCredentials(), options2.getCredentials());
    ImmutableMap.Builder<String, Object> parsedMetadata = ImmutableMap.builder();
    interceptor1.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel1);
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
  }
    assertThat(clientCall.error.getDescription()).contains("does not contain cluster resource");
      return cdsUpdate.parsedMetadata(parsedMetadata.build()).build();
    assertThat(FILTER_PROVIDER.isServerFilter()).isFalse();

        CLUSTER_NAME,
              CLUSTER_NAME, EDS_NAME, null, null, null, null, false, null)
  }
        filter.buildClientInterceptor(new GcpAuthenticationConfig(2), null, null);

    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
import io.grpc.xds.Endpoints.LocalityLbEndpoints;


  public void filterType_clientOnly() {
  }
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(

    CallOptions options1 = captor.getValue();
    CallOptions secondCapturedOptions = callOptionsCaptor.getAllValues().get(1);
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
        interceptor.interceptCall(methodDescriptor, callOptionsWithXds, mockChannel);
    assertNotNull(result.config);
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
        new EndpointConfig(StatusOr.fromValue(edsUpdate)));
import io.grpc.xds.client.XdsResourceType;
import com.google.protobuf.Any;
  public void testParseFilterConfig_withInvalidMessageType() {
    MethodDescriptor<Void, Void> methodDescriptor = TestMethodDescriptors.voidMethod();
    assertNotNull(capturedOptions.getCredentials());
        new EndpointConfig(StatusOr.fromValue(edsUpdate)));
    // This will recreate the cache with max size of 1 and copy the credential for audience1.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


        Locality.create("", "", ""),
    ConfigOrError<GcpAuthenticationConfig> result = FILTER_PROVIDER.parseFilterConfig(anyMessage);
        .setListener(ldsUpdate)
import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
import io.grpc.xds.XdsConfig.XdsClusterConfig.EndpointConfig;
    assertNotNull(secondCapturedOptions.getCredentials());
        new EndpointConfig(StatusOr.fromValue(edsUpdate)));
    assertNull(result.config);
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(
    Any anyMessage = Any.pack(config);
    ImmutableMap.Builder<String, Object> parsedMetadata = ImmutableMap.builder();
  private static final GcpAuthenticationFilter.Provider FILTER_PROVIDER =
  private static final RdsUpdate rdsUpdate = getRdsUpdate();
}
    assertNotSame(options1.getCredentials(), options3.getCredentials());
  @Test
import static org.mockito.Mockito.verify;
  @Test
      CdsUpdate.Builder cdsUpdate = CdsUpdate.forEds(
    Message invalidMessage = Empty.getDefaultInstance();
    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);

 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.junit.Assert.assertTrue;
    assertThat(clientCall.error.getDescription()).contains("does not contain xds configuration");
    try {
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();
  public void testClientInterceptor_notAudienceWrapper()
    XdsResourceType.Args args = new XdsResourceType.Args(
        .setListener(ldsUpdate)
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
    RouteConfiguration routeConfiguration =
  public void setUp() {
  }
import io.envoyproxy.envoy.extensions.filters.http.gcp_authn.v3.TokenCacheConfig;
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")

        .setVirtualHost(rdsUpdate.virtualHosts.get(0))
        .setListener(ldsUpdate)
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
  public void testClientInterceptor_withoutClusterSelectionKey() throws Exception {
  }


        .setRoute(rdsUpdate)
import org.mockito.ArgumentCaptor;
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
 * you may not use this file except in compliance with the License.
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
        getCdsUpdateWithIncorrectAudienceWrapper(),
  @Test
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
  }

    CallOptions callOptionsWithXds = CallOptions.DEFAULT
    callOptionsWithXds = CallOptions.DEFAULT
    assertEquals(20L, result.config.getCacheSize());
/*
  @Test
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
  }
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
        .withOption(CLUSTER_SELECTION_KEY, "cluster:cluster0")
    ArgumentCaptor<CallOptions> callOptionsCaptor = ArgumentCaptor.forClass(CallOptions.class);
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
  }
  @Test
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(
    Channel mockChannel = mock(Channel.class);
    parsedMetadata.put("FILTER_INSTANCE_NAME", "TEST_AUDIENCE");
import io.grpc.MethodDescriptor;
    ClientInterceptor interceptor2 =
  public void testNewFilterInstancesPerFilterName() {

    ClientInterceptor interceptor = filter.buildClientInterceptor(config, null, null);
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
        .setCacheConfig(TokenCacheConfig.newBuilder().setCacheSize(UInt64Value.of(0)))
    ImmutableMap.Builder<String, Object> parsedMetadata = ImmutableMap.builder();
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);
  }
    GcpAuthenticationFilter filter = new GcpAuthenticationFilter("FILTER_INSTANCE_NAME", 10);
    XdsConfig defaultXdsConfig = new XdsConfig.XdsConfigBuilder()
      throws IOException, ResourceInvalidException {
    GcpAuthenticationConfig config = new GcpAuthenticationConfig(10);
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
    assertTrue(call instanceof FailingClientCall);
import io.grpc.xds.GcpAuthenticationFilter.FailingClientCall;
        .withOption(XDS_CONFIG_CALL_OPTION_KEY, defaultXdsConfig);
    CallOptions callOptionsWithXds = CallOptions.DEFAULT
  @Test
  }
        FILTER_PROVIDER.parseFilterConfig(invalidMessage);
        .setRoute(rdsUpdate)

    FailingClientCall<Void, Void> clientCall = (FailingClientCall<Void, Void>) call;
  }

    assertTrue(call instanceof FailingClientCall);
import io.grpc.xds.GcpAuthenticationFilter.GcpAuthenticationConfig;
 *
        .addCluster(CLUSTER_NAME, errorCluster).build();

  }
  private static final EdsUpdate edsUpdate = getEdsUpdate();
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig)).build();
