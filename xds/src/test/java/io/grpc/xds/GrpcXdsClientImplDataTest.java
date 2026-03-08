                          .setSocketAddress(

                        .setInstanceName("root1"))

    LoadStatsManager2.isEnabledOrcaLrsPropagation = true;
        .setName("cluster-foo.googleapis.com")
            + "unsupported for client");
                                .setBlackoutPeriod(Duration.newBuilder().setSeconds(17).build())
            "key2", 42.0));
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
          .startsWith("ClusterSpecifierPlugin [bad-plugin-1] contains invalid proto");
    WeightedRoundRobinLoadBalancerConfig result = (WeightedRoundRobinLoadBalancerConfig)
        .setRetryBackOff(
 *
  }
              .setDefaultValidationContext(CertificateValidationContext.newBuilder()
            .setRoute(io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    assertThat(retryPolicy.maxBackoff()).isEqualTo(Durations.fromMillis(250));
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPath(""))
            .build();
            "key2", 42.0));
import io.grpc.Status.Code;
                            FaultDelay.newBuilder()

            EdsClusterConfig.newBuilder()
  }
    CdsUpdate update = XdsClusterResource.processCluster(
                .setEdsConfig(
        ServerInfo.create("http://td", "", false, isTrustedServer, false, false), "1.0", null, null, null, null
            .build();
        .build();
                FilterChainMatch.newBuilder().addAllSourcePorts(Arrays.asList(443, 8080)))
    assertThat(result.oobReportingPeriodNanos).isEqualTo(10_000_000_000L);
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
            listener, null, filterRegistry, null, getXdsResourceTypeArgs(true)));
            .setSuffixMatch("googleapis.com")
                .setServiceName("service-foo.googleapis.com"))

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class,
import io.grpc.lookup.v1.GrpcKeyBuilder.Name;
        FilterChain.newBuilder()
    assertThat(retryPolicy.maxBackoff()).isEqualTo(Durations.fromMillis(600));
    assertThat(propagationConfig.shouldPropagateNamedMetric("foo")).isTrue();
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
  @Test
    assertThat(struct.getErrorDetail()).isEqualTo("negative priority");
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
    XdsClusterResource.enableSystemRootCerts = originalEnableUseSystemRootCerts;

    XdsClusterResource
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
    assertThat(struct.getStruct()).isEqualTo(
                                "allow-all",
    } catch (ResourceInvalidException ex) {
            Any.pack(
            .build();

  }
  public void processCluster_metadataKeyCollision_resolvesToTypedMetadata() throws Exception {
    assertThat(e).hasMessageThat().isEqualTo(

        new MetadataValueParser() {
    }

            .setCluster("cluster-foo")
import io.envoyproxy.envoy.config.core.v3.HttpProtocolOptions;
        getXdsResourceTypeArgs(true));
                HttpFilter.newBuilder().setName("envoy.filter.bar").setIsOptional(true)
                                .setFixedDelay(Durations.fromNanos(1234L)))
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            LoadBalancerRegistry.getDefaultRegistry());

        .build();
                Any.pack(
        .setMetadata(metadata)
            .setTypedConfig(Any.pack(Router.getDefaultInstance()))
        FilterChain.newBuilder()
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
                MaxStreamDuration.newBuilder()
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    String traditionalResource = "cluster1.google.com";
import static com.google.common.truth.Truth.assertThat;
            XdsClusterResource.processCluster(cluster3, null, LRS_SERVER_INFO,
  public void parseCluster_validateEdsSourceConfig() throws ResourceInvalidException {
import com.google.protobuf.BoolValue;
  }
        .setName("cluster-http11-proxy.googleapis.com")
            .setName("rls-route-1")
        .setEdsClusterConfig(
            .setFilterChainMatch(FilterChainMatch.getDefaultInstance())
        return new String[]{"test-url"};
                                        RegexMatcher.newBuilder()
    PluginConfig pluginConfig = XdsRouteConfigureResource
                    .build();
        .build();
            .setPresentMatch(true)
            .addTlsCertificates(TlsCertificate.getDefaultInstance())
        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
        .isEqualTo("HttpConnectionManager contains duplicate HttpFilter: envoy.filter.foo");
        .isEqualTo("Filter chain names must be unique. Found duplicate: filter_chain");
        XdsRouteConfigureResource.parseOverrideFilterConfigs(configOverrides, filterRegistry)
    filterRegistry.register(RBAC_FILTER_PROVIDER);
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
                EdsClusterConfig.newBuilder()
      throws ResourceInvalidException {
            .build();
        .setValue(ByteString.copyFromUtf8("fail"))
            + "in upstream-tls-context");
            .setName(":method")
                            SocketAddress.newBuilder()
        .setLookupServiceTimeout(Durations.fromMillis(1234))
    assertThat(struct.getErrorDetail()).isNull();
                            CertificateValidationContext.SystemRootCerts.newBuilder().build())
    Any typedFilterMetadata = Any.newBuilder()
          public Object parse(Any value) {
                    .setPrefixLen(UInt32Value.of(60)).build(),
    assertThat(XdsClient.isResourceNameValid(invalidPath,
        .build();
    assertThat(e).hasMessageThat().isEqualTo(
                                    Any.pack(Router.newBuilder().build())).setIsOptional(true))

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            Route.forAction(

                    LoadBalancingPolicy.Policy.newBuilder()
            Collections.singletonList(LbEndpoint.create("172.14.14.5", 8888, 20,
  }
        .setCombinedValidationContext(
  public void parseClusterSpecifierPlugin_v3TypedStructInTypedExtension() throws Exception {
                    ConfigSource.newBuilder()
  @SuppressWarnings("deprecation")
            .setName("route-1")
        .setCluster("cluster-foo")
        "unsupported.filter",
  }
    // unsupported retry_on value

@SuppressWarnings("DataFlowIssue")
  @Test
              ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            listener, null, filterRegistry, null, getXdsResourceTypeArgs(true)));
        .setValue(Struct.newBuilder())
                .addRoutes(rlsRoute)

            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
                .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))  // endpoint weight
      public String typeUrl() {
    TransportSocket transportSocket = TransportSocket.newBuilder()
  }
                .setEdsConfig(
      throws ResourceInvalidException {
    assertThat(e).hasMessageThat()
        HttpFilter.newBuilder().setName("http-filter-1").setTypedConfig(
        ResourceInvalidException.class,
                        .addRoutes(route)))
    metadataRegistry.registerParser(testParser);
        .build();
    assertThat(struct.getStruct().retryPolicy()).isNotNull();
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPrefix(""))
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LbPolicy;
   *  https://datatracker.ietf.org/doc/html/rfc3986#section-3.3 .
    String withNoQueries = "xdstp:///envoy.config.route.v3.RouteConfiguration/foo/route1";
  }
    assertThat(e).hasMessageThat().isEqualTo(
        Listener.newBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
    Listener listener =
                  .setInstanceName("bad-name"))))
    io.envoyproxy.envoy.config.route.v3.WeightedCluster.ClusterWeight proto =
        FilterChain.newBuilder()
            listenerProto, null, filterRegistry, null, getXdsResourceTypeArgs(true)));
  public void parseRoute_withNonForwardingAction() {
        ClusterWeight.create("cluster-foo", 30, ImmutableMap.<String, FilterConfig>of()),

                    .setQueryParameter(
                    .setPath("/service/method"))
            .setDefaultFilterChain(filterChain0)
            .addHttpFilters(
        .containsExactly(Code.CANCELLED);
  public void parseCluster_transportSocketMatches_exception() throws ResourceInvalidException {
        .setTlsCertificateProviderInstance(
  public void parseServerSideListener_nonUniqueFilterChainMatch() throws ResourceInvalidException {
  public void parseRouteAction_clusterSpecifier_routeLookupDisabled() {
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
 * limitations under the License.
              .addHttpFilters(

        .build();
          io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
                    .setAddress(Address.newBuilder()
        .build();
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
            .setLocality(Locality.newBuilder()
                CidrRange.newBuilder().setAddressPrefix("10.0.0.0").setPrefixLen(UInt32Value.of(8))

                CidrRange.newBuilder().setAddressPrefix("2001:DB8::8:800:200C:417A")
  @SuppressWarnings("deprecation")
        .setPerTryTimeout(Durations.fromMillis(300))

    CdsUpdate update = XdsClusterResource.processCluster(
            .setLoadBalancingPolicy(

  @Test
        io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
                    .setCaCertificateProviderInstance(
  }
    XdsClusterResource.enableSystemRootCerts = true;
import io.envoyproxy.envoy.extensions.filters.http.gcp_authn.v3.Audience;
        FilterChain.newBuilder()
        .setRetryPolicy(builder)
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
    assertThat(XdsClient.canonifyResourceName(traditionalResource))
    StructOrError<HeaderMatcher> struct = XdsRouteConfigureResource.parseHeaderMatcher(proto);
        "custom_validator_config in default_validation_context is not supported");
    assertThat(struct6.getErrorDetail()).isNull();
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
        listenerProto, null, filterRegistry, null, getXdsResourceTypeArgs(true));
  public void parseFilterChain_filterMissingTypedConfig() throws ResourceInvalidException {
import com.github.udpa.udpa.type.v1.TypedStruct;
        "FILTER_METADATA", ImmutableMap.of(
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
    assertThat(XdsClient.isResourceNameValid(typeMatch,
        .build();
        .setType(DiscoveryType.EDS)
            hcm, filterRegistry, false, getXdsResourceTypeArgs(true)));
                    .setHeader(

                            .setAction(Action.ALLOW)
            .build();
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
  }
        .build();
            + "upstream-tls-context");
          HttpConnectionManager.newBuilder()
        "common-tls-context with validation_context_sds_secret_config is not supported");
  public void parseRouteAction_withCluster_flagDisabled_autoHostRewriteNotEnabled() {
        .addValidTargets("valid-target")

  }
            .addAllPrefixRanges(Arrays.asList(CidrRange.newBuilder().setAddressPrefix("192.168.0.0")
                    .build();
    assertThat(struct.getStruct().weightedClusters()).containsExactly(
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
            getXdsResourceTypeArgs(true)));
                    .setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
            .setName("filter-chain-1")
                                        .build()))
    assertThat(e).hasMessageThat().isEqualTo(
                .setValue(rawStruct)
                    .build())
        FilterChainMatch.newBuilder()
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
        .build();
            .build();
import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
        HeaderMatcher.forPresent("user-agent", true, false));
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));

        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of(), false);
                io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
        System.clearProperty(GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS);
            EdsClusterConfig.newBuilder()
                    .setRules(
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
                    ConfigSource.newBuilder()
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
        .setValue(address.toByteString())
                                .setHttpStatus(300)
            XdsClusterResource.processCluster(cluster, null, LRS_SERVER_INFO,
                .setTypedConfig(Any.pack(typedStruct)))
    StructOrError<RouteAction> struct =
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .setEdsClusterConfig(
    StructOrError<RouteAction> struct =
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    Struct rawStruct1 = Struct.newBuilder()
        Listener.newBuilder()
        FilterChainMatch.newBuilder()
  public void parseLocalityLbEndpoints_treatUnknownHealthAsHealthy()
            .addFilters(filter1)
    assertThat(clusterWeight.name()).isEqualTo("cluster-foo");
            .addAllSourcePorts(Arrays.asList(80, 8080))
    String ipv6 = "[::1]:8080";
        HeaderMatcher.forSuffix("authority", "googleapis.com", false));
        .addGrpcKeybuilders(
        .setType(DiscoveryType.EDS)
                    ConfigSource.newBuilder()
        .putFilterMetadata("key1", filterMetadata)
            .setName("listener1")
        cluster, null, LRS_SERVER_INFO,
        FilterChain.newBuilder()
        XdsListenerResource.parseHttpFilter(httpFilter, filterRegistry, true /* isForClient */);
      @Override
  @Test
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
import com.google.protobuf.Value;
                              .newBuilder()
        .isEqualTo("HttpConnectionManager with xff_num_trusted_hops unsupported");
        .build();
        .build();
  @SuppressWarnings("deprecation")
      @Override
            listener, null, filterRegistry, null, getXdsResourceTypeArgs(true)));
            .setCluster("cluster-foo")

import io.envoyproxy.envoy.config.route.v3.RedirectAction;
      List<java.net.SocketAddress> socketAddressList = Arrays.asList(
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
    MetadataRegistry metadataRegistry = MetadataRegistry.getInstance();
    Struct filterMetadata = Struct.newBuilder()

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .addGrpcKeybuilders(
        .setCombinedValidationContext(

        .isTrue();
        return "type.googleapis.com/google.protobuf.Empty";
        .setCluster("cluster-foo")
  @Test

 * See the License for the specific language governing permissions and
    assertThat(struct.getStruct()).isEqualTo(
            .setBaseInterval(Durations.fromMillis(200)).setMaxInterval(Durations.fromMillis(100)));
  }
        HeaderMatcher.forExactValue(":method", "PUT", false));
            .setTrafficDirection(TrafficDirection.INBOUND)
        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of("name1", "name2"), true);
                        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
  }
                .build())
    builder
  public void parseOverrideFilterConfigs_unsupportedButOptional() {
            .getStruct();

    TypedExtensionConfig brokenPlugin = TypedExtensionConfig.newBuilder()
            .setSafeRegexMatch(RegexMatcher.newBuilder().setRegex("P*"))
  @Test
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
        "common-tls-context with custom_handshaker is not supported");
      @Override
            .setCommonHttpProtocolOptions(
        HttpFilter.newBuilder()

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
  @Test

              .setAutoHostRewrite(BoolValue.of(true))

            .addListenerFilters(ListenerFilter.newBuilder().build())
  public void parseCluster_WrrLbPolicy_defaultLbConfig() throws ResourceInvalidException {
                    .addVirtualHosts(io.envoyproxy.envoy.config.route.v3.VirtualHost.newBuilder()
                    .setTerminal(true))  // unsupported
  private static class SimpleFilterConfig implements FilterConfig {
    assertThat(policies.get(1).type()).isEqualTo(HashPolicy.Type.CHANNEL_ID);

            .build();
  }
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
                        WeightedCluster.ClusterWeight
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.Rds;
import java.util.List;
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true)))
          io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
  }
    io.envoyproxy.envoy.config.route.v3.Route proto =
                        CertificateProviderPluginInstance.getDefaultInstance())
    StructOrError<RouteAction> struct =
    HttpConnectionManager hcm =
        LoadBalancerRegistry.getDefaultRegistry());

        .build();
  }
  @Test
            TypedStruct.newBuilder()
  }

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .isEqualTo("Route [route-blade] with unknown action type: REDIRECT");
        .setLookupServiceTimeout(Durations.fromMillis(1234))
        .setRetryPolicy(builder)
  public void parseRoute_skipRouteWithUnsupportedMatcher() {
  public void parseRoute_withRouteAction() {
    // retry_backoff unset
      XdsClusterResource
              .build();
                        .setPathConfigSource(PathConfigSource.newBuilder().setPath("foo-path")))
import io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.FilterState;
        .addGrpcKeybuilders(
            HttpConnectionManager.newBuilder()
        Filter.newBuilder()
                .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.UNKNOWN)
    assertThat(res.getErrorDetail())
    assertThat(e).hasMessageThat().isEqualTo(
                    .setCaCertificateProviderInstance(
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
                                .setFixedDelay(Durations.fromNanos(1234L)))
                .setServiceName("service-foo.googleapis.com"))
      io.envoyproxy.envoy.config.route.v3.RouteAction proto =
  }
import io.grpc.EquivalentAddressGroup;

                .setServiceName("service-foo.googleapis.com"))
    XdsListenerResource.parseHttpConnectionManager(
  public void parseOverrideHttpFilter_typedStructMigration() {
            .build();
import io.envoyproxy.envoy.extensions.filters.http.router.v3.Router;
  public void validateResourceName() {
import static io.grpc.xds.XdsClusterResource.TRANSPORT_SOCKET_NAME_HTTP11_PROXY;
                            .setRegexRewrite(
        .setCluster("cluster-foo")
                    .build()))
  public void validateCommonTlsContext_combinedValidationContextWithDefaultValidationContextCrl()
        .getErrorDetail()).isEqualTo(
    io.envoyproxy.envoy.config.route.v3.RouteMatch proto =
      }
            .setRouteConfig(
                    .addClusterSpecifierPlugins(
  }
  @Test
                .addNames(Name.newBuilder().setService("service2"))
    assertThat(XdsClient.canonifyResourceName(traditionalResource))
      } else {
                io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
                        .setSocketAddress(
import org.junit.runners.JUnit4;
        directResponseRoute, filterRegistry, ImmutableMap.of(), ImmutableSet.of(),
        HttpConnectionManager.newBuilder()
  @Test
        .setCluster("cluster-foo")
            .setFilterChainMatch(filterChainMatch2)
        "Cluster cluster-foo.googleapis.com: field eds_cluster_config must be set to indicate to"

import io.envoyproxy.envoy.config.rbac.v3.Policy;
                RouteMatch.create(PathMatcher.fromPath("/service/method", false),

            .addHttpFilters(
            .setIsOptional(false)
    assertThat(e).hasMessageThat().isEqualTo("crl in default_validation_context is not supported");
  @Test
            LoadBalancerRegistry.getDefaultRegistry()));
                    .setPrefixLen(UInt32Value.of(16)).build(),
            .setName("filter_chain")
  }
  public void parseServerSideListener_emptyAddress() throws ResourceInvalidException {
  public void parseHeaderMatcher_withStringMatcher() {
  }
        FilterChain.newBuilder()
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.getDefaultInstance())
                .setEndpoint(Endpoint.newBuilder()
            .build();
            .build();
  public void parseClusterSpecifierPlugin_unregisteredPlugin_optional()
                    .setTypedConfig(Any.pack(Router.newBuilder().build()))
  @Test
                LoadBalancingPolicy.newBuilder().addPolicies(
  }
        .addValidTargets("valid-target")
  @Test
    Listener listener =
    FilterConfig config = XdsListenerResource.parseHttpFilter(
                .setClusterSpecifierPlugin("optional-plugin-1"))
                .setName("virtual-host-1")
import io.grpc.xds.client.BackendMetricPropagation;
    assertThat(struct1.getStruct()).isEqualTo(
      fail("Expected ResourceInvalidException");
            .setName("listener1")
        .isEqualTo(
                .setDefaultValidationContext(
    res = XdsRouteConfigureResource.parseRoute(
            .setRuntimeFraction(
                    .build();
    // Wrap the Address in Any
    filterRegistry.register(RBAC_FILTER_PROVIDER);
                .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
              .build();

import com.google.re2j.Pattern;
        .setRetryOn("cancelled,abort");
              ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            .addAllFilterChains(Arrays.asList(filterChain0, filterChain1))
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
    Listener listener =
  /**
        .isEqualTo(Durations.fromMillis(1));
        LocalityLbEndpoints.create(
        () -> XdsListenerResource.parseHttpConnectionManager(
import io.grpc.xds.Endpoints.LocalityLbEndpoints;
    Listener listenerProto =
            .build(), filterRegistry,

  }
                            .setConfigSource(
            .setTrafficDirection(TrafficDirection.INBOUND)
    System.setProperty(GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE, "true");
            .setFilterChainMatch(FilterChainMatch.getDefaultInstance())
                  .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.HEALTHY)
    filterRegistry.register(FAULT_FILTER_PROVIDER);
        .addValidTargets("valid-target")
    assertThat(struct.getStruct().cluster()).isEqualTo("cluster-foo");
        .putFields("key2", Value.newBuilder().setNumberValue(42).build())
    assertThat(e).hasMessageThat().isEqualTo(
        .putTypedFilterMetadata("ADDRESS_METADATA", addressMetadata)
    try {
  @Test
    FilterConfig config = XdsListenerResource.parseHttpFilter(

        .setNumRetries(UInt32Value.of(3))
        .isEqualTo(Durations.fromMillis(1));
        .addValidTargets("valid-target")
import java.util.Map;
                    .build()))
    filterRegistry.register(new TestFilter.Provider());
        HttpConnectionManager.newBuilder()
            .setName("route-1")
        .setValue(audience.toByteString())
        .build();
                ImmutableMap.<String, FilterConfig>of()));
              .addHttpFilters(
    assertThat(retryPolicy.maxBackoff()).isEqualTo(Durations.fromMillis(500 * 10));
    class TestPluginConfig implements PluginConfig {
            EdsClusterConfig.newBuilder()
            .setName("envoy.auth")
                        FractionalPercent.newBuilder()
    StructOrError<RouteAction> struct =
                                        .setDenominator(DenominatorType.HUNDRED)))
        .build();
        .setLookupServiceTimeout(Durations.fromMillis(1234))

 *
            .addAllSourcePorts(Arrays.asList(443, 8080))
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
            .setName("envoy.router")
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
                        .newBuilder()

            .build();
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
    StructOrError<Route> struct = XdsRouteConfigureResource.parseRoute(

        ClusterWeight.create("cluster-bar", 70, ImmutableMap.<String, FilterConfig>of()));
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort;
            .build();
            .setName("route-blade")
            .setRedirect(RedirectAction.getDefaultInstance())

        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
  @Test
                            HttpFilter.newBuilder().setName("terminal").setTypedConfig(
        .setCluster("cluster-foo")
            .setName("ignore me")
    Listener listener =
    HttpConnectionManager hcm =
            .setAddress(Address.newBuilder()

        .setName("cluster-orca.googleapis.com")
    FilterConfig config = XdsListenerResource.parseHttpFilter(
            .setCluster("cluster-foo")
  public void validateCommonTlsContext_combinedValidationContext_isRequiredForClient()
            .build();
            .setName("envoy.fault")
    filterRegistry.register(RBAC_FILTER_PROVIDER);
                                .setPercentage(
        cluster, null, LRS_SERVER_INFO,
  public void parsePathMatcher_withFullPath() {
    String unreserved = "aAzZ09-._~";
                                        .setNumerator(10)
    assertThat(propagationConfig.shouldPropagateNamedMetric("unknown_metric_spec"))
                        Rds.newBuilder()
                                        .setEndpointPickingPolicy(wrrConfig)
            .build();
              .setDefaultValidationContext(CertificateValidationContext.newBuilder()
            .setTypedConfig(Any.pack(Router.getDefaultInstance()))
            listener, null, filterRegistry, null, getXdsResourceTypeArgs(true)));
    XdsClusterResource.enableLeastRequest = originalEnableLeastRequest;
                            SocketAddress.newBuilder()
                io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.newBuilder()
            .build())
    assertThat(struct.getStruct())
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
  public void validateCommonTlsContext_validationContextProviderInstance()
            .build();
        "tls_certificate_provider_instance is unset");
            .setTypedConfig(
    // Not supporting per_try_timeout yet.
    assertThat(parsedConfigs).containsKey("envoy.auth");
    // Create an Address message
import com.google.protobuf.Message;
                .addNames(Name.newBuilder().setService("service2"))
        .setRetryPolicy(builder)
        Http11ProxyUpstreamTransport.newBuilder()

        io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
            .setName("ignore me")
          io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
import io.envoyproxy.envoy.type.v3.FractionalPercent.DenominatorType;
    assertThat(((SimpleFilterConfig)config).getConfig()).isEqualTo(rawStruct);
                                .setAddress("example.com").setPortValue(8888))))
            .setTypedConfig(
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager;
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
            .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
            XdsClusterResource.validateUpstreamTlsContext(upstreamTlsContext, null));
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                    .setCluster("cluster-foo"))

            CertificateProviderPluginInstance.getDefaultInstance())
                    HTTPFault.newBuilder()
                    .setIgnoreCase(false)
            .setPriority(1)
            return value.getValue().toStringUtf8() + "_processed";
                null));
                            RBAC.newBuilder()
      throws ResourceInvalidException {
                        .setSocketAddress(
        "ca_certificate_provider_instance or system_root_certs is required "
            ImmutableSet.of("name1", "name2"), true));
        .setLookupService("rls-cbt.googleapis.com")
  public void validateCommonTlsContext_tlsCertificatesCount() throws ResourceInvalidException {
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
                )
            CertificateProviderPluginInstance.getDefaultInstance())
                            .setHeaderName("user-agent")
    StructOrError<LocalityLbEndpoints> struct = XdsEndpointResource.parseLocalityLbEndpoints(proto);
    String typeMatch = "xdstp:///envoy.config.route.v3.RouteConfiguration/foo/route1";
        LoadBalancerRegistry.getDefaultRegistry());
              .setAutoHostRewrite(BoolValue.of(true))
            XdsListenerResource.parseServerSideListener(listener, null, filterRegistry, null,
                    .addClusters(
    assertThat(policies.get(0).type()).isEqualTo(HashPolicy.Type.HEADER);
 * Unless required by applicable law or agreed to in writing, software


            .setTrafficDirection(TrafficDirection.OUTBOUND)
        .setName("cluster-foo.googleapis.com")
  public void parseRouteAction_withCluster_autoHostRewriteEnabled() {
                RouteConfiguration.newBuilder()
  public void parseHttpConnectionManager_missingRdsAndInlinedRouteConfiguration()
  @Test
                    .setPrefixLen(UInt32Value.of(16)).build(),
    String ipv4 = "0.0.0.0:8080";

        .build();
            .build();
    ClusterWeight clusterWeight =
        .build();
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    @Override
    RouteConfiguration routeConfig = RouteConfiguration.newBuilder()
    StructOrError<RouteAction> struct =
  @Test
            hcm3, filterRegistry,
                        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
    String subDelims = "!$&'(*+,;/=";
  @Test
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.getDefaultInstance())
    } catch (ResourceInvalidException e) {
            .setPriority(1)
                                ConfigSource.newBuilder()
                .setEdsConfig(
        return true;
    XdsClusterResource.processCluster(cluster1, null, LRS_SERVER_INFO,
                .setValue(rawStruct)
                        CertificateProviderPluginInstance.getDefaultInstance())
        .setTypedConfig(Any.pack(
        .setTypeUrl("type.googleapis.com/google.protobuf.Empty")
  public void validateCommonTlsContext_combinedValidationContextWithoutCertProviderInstance()
  @Test
  public void validateCommonTlsContext_combinedValContextWithDefaultValContextForServer()
                    .setPrefixMatch("http"))
import io.envoyproxy.envoy.config.route.v3.WeightedCluster;
        .isEqualTo(
    builder = RetryPolicy.newBuilder()
          registry);
  }
      }
      assertThat(struct.getStruct().cluster()).isNull();
        "ADDRESS_METADATA", new InetSocketAddress("192.168.1.1", 8080),
        .addGrpcKeybuilders(
            .setTypedConfig(
            RetryBackOff.newBuilder()
  }
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            .setType(DiscoveryType.EDS)
                                        .addPrincipals(Principal.newBuilder().setAny(true))

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        "TYPED_FILTER_METADATA", "test_processed",
  }
    Struct rawStruct = Struct.newBuilder()
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    Listener listener =
            .setRoute(
        .build();

        .build();
  public void parseRouteAction_clusterSpecifier_autoHostRewriteEnabled() {
  @Test

                CidrRange.newBuilder().setAddressPrefix("2001:DB8::8:800:200C:417A")
  private static final ServerInfo LRS_SERVER_INFO =
        .build();
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
            XdsListenerResource.parseHttpConnectionManager(
        Any.pack(httpFault),
                            Any.pack(ClientSideWeightedRoundRobin.newBuilder()

  public void parseNonAggregateCluster_withHttp11ProxyTransportSocket() throws Exception {
        .setType(DiscoveryType.EDS)
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.getDefaultInstance())
  @Test
        .setName("rls-plugin-1")
          }
                    .setPrefixLen(UInt32Value.of(16)).build(),
                            .getDefaultInstance()))  // query parameter not supported
            .setFilterChainMatch(FilterChainMatch.getDefaultInstance())
        .build();
        .build();
  }
                    .setCaCertificateProviderInstance(
        .setSocketAddress(SocketAddress.newBuilder()
                .addRoutes(optionalRoute))
                    .addHttpFilters(
    RouteLookupClusterSpecifier specifier =
        HttpFilter.newBuilder().setName("http-filter-1").setTypedConfig(
                .setSystemRootCerts(
    MetadataRegistry.getInstance();
                    .addClusters(WeightedCluster.ClusterWeight
            .setName("filter-chain-2")
        HttpConnectionManager.newBuilder()
    Cluster cluster = Cluster.newBuilder()
                io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
            .addAllFilterChains(Arrays.asList(filterChain1, filterChain2))
    } finally {
            "HttpFilter [unsupported.filter]"
      public ConfigOrError<? extends PluginConfig> parsePlugin(Message rawProtoMessage) {
  }
    assertThat(struct.getErrorDetail()).isNull();
    assertThat(e).hasMessageThat().isEqualTo("NAMED_PORT is not supported in gRPC.");
        "unknown_metric_spec"
        .build();
            .build();
        .setTypeUrl("type.googleapis.com/xds.type.v3.TypedStruct")
    TypedExtensionConfig typedExtensionConfig = TypedExtensionConfig.newBuilder()
import io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.Header;
                    .setDefaultValue(
            .setTypedConfig(
  }
    HTTPFault httpFault = HTTPFault.newBuilder()

                .setRouteConfigName("rds-config-foo")
                            SocketAddress.newBuilder()
                .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.HEALTHY)
        .startsWith("FilterChainMatch must be unique. Found duplicate:");
                                    "allow-all",
            .build();
    Map<String, FilterConfig> map = XdsRouteConfigureResource.parseOverrideFilterConfigs(
    io.envoyproxy.envoy.config.route.v3.RouteMatch proto =


                .setConfigSource(
  }
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateProviderPluginInstance;
  private static final String GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE =
      XdsClusterResource
            LoadBalancerRegistry.getDefaultRegistry()));
  @Test
        "FILTER_METADATA", ImmutableMap.of(
    assertThat(struct.getErrorDetail()).isNull();
            XdsClusterResource.validateCommonTlsContext(commonTlsContext,
    metadataRegistry.removeParser(testParser);
        .addTransportSocketMatches(
            EdsClusterConfig.newBuilder()
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true)))
import io.envoyproxy.envoy.type.v3.Int64Range;
  @SuppressWarnings("deprecation")
    assertThat(XdsClient.isResourceNameValid(invalidPath2,
  }
                        .setRules(
            XdsListenerResource.parseServerSideListener(
    XdsClusterResource.processCluster(cluster2, null, LRS_SERVER_INFO,
        .setPerTryTimeout(Durations.fromMillis(300))
      @Override
  @Test
        .setName("cluster-foo.googleapis.com")
                .addNames(Name.newBuilder().setService("service3"))
        .setDelay(FaultDelay.newBuilder().setFixedDelay(Durations.fromNanos(3000)))
  }
    assertThat(XdsClient.isResourceNameValid(traditionalResource,
                    ConfigSource.newBuilder()
        .addOriginalIpDetectionExtensions(TypedExtensionConfig.newBuilder().build())
            cluster, null, LRS_SERVER_INFO,
        XdsRouteConfigureResource.parseOverrideFilterConfigs(configOverrides, filterRegistry)
  public void parseHttpFilter_routerFilterForServer() {
    VirtualHost virtualHost = Iterables.getOnlyElement(parsedHcm.virtualHosts());
            .build();
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
        .setType(DiscoveryType.EDS)
                20, true, "", ImmutableMap.of())),
                      .addClusters(
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            CommonTlsContext.CombinedCertificateValidationContext.getDefaultInstance())
        .build();
  public void parseServerSideListener_useOriginalDst() throws ResourceInvalidException {
            io.envoyproxy.envoy.type.matcher.v3.StringMatcher.newBuilder()
              getXdsResourceTypeArgs(true));
      throws ResourceInvalidException {
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->

    LoadStatsManager2.isEnabledOrcaLrsPropagation = false;
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            .setPriority(1)
  public void parseHeaderMatcher_withSuffixMatch() {
    assertThat(XdsClient.percentEncodePath(colonAndAt)).isEqualTo(colonAndAt);
import com.google.common.collect.ImmutableList;
            .build();
    assertThat(res.getStruct()).isNull();
      XdsRouteConfigureResource.parseClusterSpecifierPlugin(

        XdsListenerResource.validateDownstreamTlsContext(downstreamTlsContext,
                CidrRange.newBuilder().setAddressPrefix("192.168.0.0")
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()


            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
    assertThat(policies.get(0).regEx().pattern()).isEqualTo("grpc.*");
                        io.envoyproxy.envoy.config.route.v3.QueryParameterMatcher
        .setCombinedValidationContext(
    StructOrError<HeaderMatcher> struct = XdsRouteConfigureResource.parseHeaderMatcher(proto);
            EdsClusterConfig.newBuilder()
                    .setClusterHeader("cluster header"))  // cluster_header action not supported
    CdsUpdate update = XdsClusterResource.processCluster(
            .setRoute(io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    assertThat(struct7.getStruct()).isEqualTo(
                                .setEnableOobLoadReport(

                    .setCaCertificateProviderInstance(
                io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
import io.envoyproxy.envoy.config.listener.v3.FilterChain;
    assertThat(result.isHttp11ProxyAvailable()).isTrue();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.HTTPFault;
                            .setName("cluster-foo")
import com.google.protobuf.Any;
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, ImmutableSet.of(""), false));
import io.envoyproxy.envoy.extensions.load_balancing_policies.wrr_locality.v3.WrrLocality;
            .addAllSourcePorts(Arrays.asList(443, 8080))
                .setEdsConfig(
                    .setPrefixLen(UInt32Value.of(60)).build(),
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
  public void parseRouteAction_weightedClusterSum() {
    assertThat(struct.getStruct().autoHostRewrite()).isFalse();

        "FilterChain filter-chain-foo contains filter envoy.http_connection_manager "
    assertThat(listener.filterChains().get(1).name()).isEqualTo("chain_1");
                    .setIsOptional(true)
  public void parseHttpFilter_faultConfigUnsupportedForServer() {
    assertThat(struct).isNull();
  @Test
        .setRetryPolicy(builder.build())
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    FilterChain filterChain1 =
          public Object parse(Any value) {
            .setName("listener1")
    HttpConnectionManager hcm =
                CidrRange.newBuilder().setAddressPrefix("192.168.0.0")
  private boolean originalEnableRouteLookup;
        .setCommonTlsContext(commonTlsContext)
            .build();
      assertThat(ex.getMessage()).isEqualTo(
    assertThat(e).hasMessageThat().isEqualTo("Invalid address: Empty address is not allowed.");
                        .addRoutes(route)))

                    .forPrefix("service-foo", false), false));
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
        .isEqualTo("HttpConnectionManager with original_ip_detection_extensions unsupported");
          XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
            getXdsResourceTypeArgs(true)))

  }
    assertThat(pluginConfig).isInstanceOf(TestPluginConfig.class);
        HttpConnectionManager.newBuilder()
                .setEdsConfig(
                    ConfigSource.newBuilder().setSelf(SelfConfigSource.getDefaultInstance())))

    MetadataValueParser testParser =
                                      .setAddress(v6Address).setPortValue(port)))))
  @Test
        .build();
  public void parseClusterSpecifierPlugin_typedStructInTypedExtension() throws Exception {
                    .setName("optional-plugin-1")
              .build(),
  @After
                .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))  // endpoint weight
                    .setAddress(Address.newBuilder()
        .setRetryPolicy(builder)
        .setEdsClusterConfig(
    RBACPerRoute rbacPerRoute =
            .addHashPolicy(
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
      throws ResourceInvalidException {
    FilterChain filterChain =
          ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
    try {
        .build();
        XdsRouteConfigureResource.parseClusterWeight(proto, filterRegistry).getStruct();

        .setTransportSocket(transportSocket)
import io.envoyproxy.envoy.config.core.v3.SelfConfigSource;
  @Test
    assertThat(e).hasMessageThat().isEqualTo(
            .build();
  @SuppressWarnings("deprecation")
        XdsClusterResource.getInstance().typeUrl()))
          ClusterWeight.create("cluster-foo", 30, ImmutableMap.<String, FilterConfig>of()),


            GrpcKeyBuilder.newBuilder()
        .setIsOptional(true)
  @Test
  @Test
              .setPriority(1)
                  .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
    Any addressMetadata = Any.newBuilder()
    HttpConnectionManager hcm =
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.getDefaultInstance())
  public void parseHttpConnectionManager_lastNotTerminal() throws ResourceInvalidException {
  }
            .setRoute(io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
          registry);
import io.envoyproxy.envoy.config.rbac.v3.RBAC;
  @Test

        .setRetryOn("abort, , cancelled , ");
            hcm, filterRegistry,
      }

                    ConfigSource.newBuilder()
                                .setErrorUtilizationPenalty(
        .isEqualTo(
  }
            .setTransportSocket(TransportSocket.getDefaultInstance())
                    .addVerifyCertificateHash("foo")))
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
                            .setDenominator(FractionalPercent.DenominatorType.HUNDRED)))
    assertThat(struct.getErrorDetail()).isNull();
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
        FilterChain.newBuilder()
    HttpConnectionManager hcm3 =
        .setName("cluster-foo.googleapis.com")
        .build();
  public void parseHttpFilter_unsupportedAndRequired() {
        .setTypedConfig(Any.pack(StringValue.of("string value")))
                .setEdsConfig(
                .setServiceName("service-foo.googleapis.com"))
                    .setFilterState(
        .build();
            filterChain, "filter-chain-foo", null, filterRegistry, null, null,
        .setTlsCertificateCertificateProviderInstance(
      throws ResourceInvalidException {
      @Override
    assertThat(config.typeUrl()).isEqualTo(RouterFilter.TYPE_URL);
        return new String[] {
            .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
            .setIsOptional(false)
    assertThat(struct.getStruct())
            hcm, filterRegistry,
import io.envoyproxy.envoy.config.core.v3.ConfigSource;

          ClusterWeight.create("cluster-bar", 70, ImmutableMap.<String, FilterConfig>of()));
                                            .setGoogleRe2(GoogleRE2.getDefaultInstance())
        .setName("cluster-foo.googleapis.com")
  @Test
    builder.setRetryBackOff(RetryBackOff.newBuilder().setBaseInterval(Durations.fromMillis(-1)));
                io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.newBuilder()
  @Test
    assertThat(struct.getErrorDetail()).isNull();
import io.grpc.xds.ClusterSpecifierPlugin.PluginConfig;
                    .build();

        .putFields("name", Value.newBuilder().setStringValue("default1").build())
            .build();
    XdsRouteConfigureResource.enableRouteLookup = true;
            CertificateValidationContext.newBuilder()
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
  @Test
  public void parseServerSideListener_listenerFiltersPresent() throws ResourceInvalidException {
    } finally {
        .setNumRetries(UInt32Value.of(3))
    retryPolicy = struct.getStruct().retryPolicy();
        return new String[] {
    assertThat(retryPolicy.maxAttempts()).isEqualTo(4);
    try {
    PluginConfig pluginConfig = XdsRouteConfigureResource
    io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =
            io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
    // 1ms > base_interval > max_interval
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
        .build();
        .isEqualTo("Multiple ClusterSpecifierPlugins with the same name: rls-plugin-1");
            .build();
            getXdsResourceTypeArgs(true)));
      System.clearProperty(GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE);
    FilterChainMatch filterChainMatch1 =
    }
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
                            HttpFilter.newBuilder().setName("envoy.filter.bar").setIsOptional(true))
                        .setName("virtual-host-1")
        .build();
            .setCustomHandshaker(TypedExtensionConfig.getDefaultInstance())
  public void parseRouteAction_withWeightedCluster_flagDisabled_autoHostRewriteDisabled() {
            .setName("listener1")
            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))  // locality weight
  }
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
            .setName("listener1")
        .isEqualTo("Route [route-blade] with unknown action type: FILTER_ACTION");
            .build();
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
            .build();
    io.grpc.xds.HttpConnectionManager parsedHcm = XdsListenerResource.parseHttpConnectionManager(
    Map<String, Any> configOverrides = ImmutableMap.of(
    TypedStruct typedStruct = TypedStruct.newBuilder()
import io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.QueryParameter;
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPrefix(""))
        .setIsOptional(true)
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
          public String getTypeUrl() {
                    .setPath("/service/method"))
    assertThat(result.weightUpdatePeriodNanos).isEqualTo(1_000_000_000L);
            .build();
    builder = RetryPolicy.newBuilder()
  }
                    CommonTlsContext.CertificateProviderInstance.newBuilder()
      StructOrError<LocalityLbEndpoints> struct =
            .setMatch(
            .addHashPolicy(
    HttpFilter httpFilter =
            .build();
                    .setTypedConfig(Any.pack(Router.newBuilder().build()))
  }
import io.envoyproxy.envoy.config.core.v3.CidrRange;
        LoadBalancerRegistry.getDefaultRegistry());
            .setSourceType(FilterChainMatch.ConnectionSourceType.ANY)
        .setPerTryTimeout(Durations.fromMillis(300))

            .addHttpFilters(
            .build();
    FilterChainMatch filterChainMatch1 =
            EdsClusterConfig.newBuilder()
    assertThat(policies.get(0).regExSubstitution()).isEqualTo("gRPC");
        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
        .setTypedConfig(Any.pack(StringValue.of("unsupported")))
    DownstreamTlsContext downstreamTlsContext = DownstreamTlsContext.getDefaultInstance();
    Filter filter = Filter.newBuilder().setName("envoy.http_connection_manager").build();
    Route parsedRoute = Iterables.getOnlyElement(virtualHost.routes());
                .setSystemRootCerts(
    builder.setRetryBackOff(
                    .build()))
        .setCacheSizeBytes(5000)
        .addClusterSpecifierPlugins(optionalPlugin)
            .addAllPrefixRanges(Arrays.asList(
    ClusterSpecifierPluginRegistry registry = ClusterSpecifierPluginRegistry.newRegistry();
                        CertificateProviderPluginInstance.getDefaultInstance())))
  public void parseHttpConnectionManager_pluginNameNotFound() throws Exception {
                    .setPath("/service/method")
            filterChain, "filter-chain-foo", null, filterRegistry, null, null,
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
        .build();
            RetryBackOff.newBuilder()
            .addFilters(filter2)
        io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
    try {
            .setExtension(
            .build();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    assertThat(namedPluginConfig.name()).isEqualTo("rls-plugin-1");
                RouteAction.forCluster(
        HttpFilter.newBuilder()
    FilterChain filterChain1 =
                            .setName("cluster-foo")
    CdsUpdate update = XdsClusterResource.processCluster(
    HttpConnectionManager hcm =
      assertThat(struct.getErrorDetail()).isNull();
import io.envoyproxy.envoy.config.cluster.v3.Cluster.EdsClusterConfig;
  public void validateCommonTlsContext_tlsCertificateProviderInstance()
                .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))  // endpoint weight
        "struct-0", Any.pack(
        .addGrpcKeybuilders(
                        .build()))
    // Despite being optional, still should fail.
    assertThat(clusterWeight.weight()).isEqualTo(30);
    StructOrError<Route> res;
  @Test
import io.grpc.lookup.v1.NameMatcher;
  private static final RbacFilter.Provider RBAC_FILTER_PROVIDER = new RbacFilter.Provider();
  }
  }

            true /* does not matter */, getXdsResourceTypeArgs(true)));
            CertificateProviderPluginInstance.newBuilder().setInstanceName("name1"))
    RouteLookupConfig routeLookupConfig1 = RouteLookupConfig.newBuilder()
        .setValue(ByteString.copyFromUtf8("test"))
import io.envoyproxy.envoy.config.core.v3.PathConfigSource;
        true /* does not matter */, getXdsResourceTypeArgs(true));
        .setTlsCertificateProviderInstance(
    EnvoyServerProtoData.Listener listener = XdsListenerResource.parseServerSideListener(
                                .setTypedConfig(
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
        "CertificateProvider instance name 'bad-name' not defined in the bootstrap file.");
  public void parseHeaderMatcher_withRangeMatch() {
  }
                        .setName("cluster-bar")
    }
        rawFilterMap, filterRegistry).getStruct();
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                    io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
  }
  }
        true /* does not matter */, getXdsResourceTypeArgs(true));
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
  @Test
    filterRegistry.register(ROUTER_FILTER_PROVIDER);
            .setName("envoy.auth")
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                PathMatcher.fromPrefix( "", false), Collections.<HeaderMatcher>emptyList(),
        Listener.newBuilder()
  }
  private final FilterRegistry filterRegistry = FilterRegistry.getDefaultRegistry();
      public ConfigOrError<SimpleFilterConfig> parseFilterConfig(Message rawProtoMessage) {
  @Test
        true).getStruct();
                .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
    ImmutableList<String> metricSpecs = ImmutableList.of(
  }
import io.envoyproxy.envoy.config.route.v3.RouteAction.MaxStreamDuration;
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
  @Test
            .setFilterChainMatch(FilterChainMatch.getDefaultInstance())
    assertThat(struct.getStruct()).isNotNull();
        .setValidationContextSdsSecretConfig(SdsSecretConfig.getDefaultInstance())


                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
    String invalidPath = "xdstp:/abc/efg";
        .build();
                    .setName(":scheme")
            .setTrafficDirection(TrafficDirection.INBOUND)
            .setAutoHostRewrite(BoolValue.of(true))
      return message;
  public void parseRouteAction_withRetryPolicy() {
            .setLocality(Locality.newBuilder()
    CdsUpdate result =
                              .setName("cluster-foo")
        .build();
            .build();
      throws ResourceInvalidException {

                .setEdsConfig(
    StructOrError<Route> struct = XdsRouteConfigureResource.parseRoute(
        .setName("rls-plugin-1")
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
  @Test
                            FaultAbort.newBuilder()
    assertThat(e).hasMessageThat().isEqualTo(
    filterRegistry.register(new TestFilter.Provider());
                    .setStringMatch(stringMatcherProto)
        .build();
    FilterChain filterChain2 =
  public void parseRouteAction_withWeightedCluster() {
import io.envoyproxy.envoy.config.core.v3.Address;
  public void parseHttpConnectionManager_emptyFilters() throws ResourceInvalidException {
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
import org.junit.Before;
import io.envoyproxy.envoy.config.route.v3.FilterAction;
                    .setCaCertificateProviderInstance(
        .setLookupServiceTimeout(Durations.fromMillis(1234))

  public void parseHttpConnectionManager_OriginalIpDetectionExtensionsMustEmpty()
import com.google.protobuf.ByteString;
                        .setWeight(UInt32Value.newBuilder().setValue(0))))
  }
    XdsClusterResource.enableLeastRequest = true;
            XdsListenerResource.parseServerSideListener(
    filterRegistry.register(FAULT_FILTER_PROVIDER);

                .setServiceName("service-foo.googleapis.com"))
                            .newBuilder()
            .setTrafficDirection(TrafficDirection.INBOUND)
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    assertThat(e).hasMessageThat()
      throws ResourceInvalidException {

    assertThat(pluginConfig).isNull();
        getXdsResourceTypeArgs(true));
import io.grpc.lookup.v1.GrpcKeyBuilder;
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()

  }
    assertThat(struct.getErrorDetail()).isNull();
            .build();
      assertThat(struct.getStruct().autoHostRewrite()).isTrue();
  }
      throws ResourceInvalidException {
            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            .setExactMatch("PUT")

    });
  @Test
import java.util.Arrays;

        .build();
    assertThat(struct.getStruct().weightedClusters()).isNull();
    ImmutableMap<String, Object> expectedParsedMetadata = ImmutableMap.of(
        .setNumRetries(UInt32Value.of(3))
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()

            .addFilters(filter)
import io.envoyproxy.envoy.config.listener.v3.Filter;
              .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
  @Test
      }
          }

            .addHashPolicy(
    registry.register(new ClusterSpecifierPlugin() {
            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(0))  // locality weight
  }
                .setCaCertificateProviderInstance(CertificateProviderPluginInstance.newBuilder()
            HttpConnectionManager.newBuilder()
  }
  @Test

        .setLookupService("rls-cbt.googleapis.com")
    HttpFilter httpFilter =
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
            Collections.singletonList(LbEndpoint.create("172.14.14.5", 8888,
                RouteConfiguration.newBuilder()
        .addClusterSpecifierPlugins(rlsPlugin)
            Any.pack(Router.newBuilder().build())).setIsOptional(true).build());
import com.google.protobuf.Duration;
  public void parseFilterChain_duplicateName() throws ResourceInvalidException {
                                        .build())
                                    Policy.newBuilder()
            Route.forNonForwardingAction(
        HeaderMatcher.forSafeRegEx(":method", Pattern.compile("P*"), false));
            .addAllPrefixRanges(Arrays.asList(
                .setValue(rawStruct0)
            .setName("filter-chain-foo")
            Collections.singletonList(LbEndpoint.create("172.14.14.5", 8888,
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
                .setRouteConfigName("rds-config-foo")
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext.CombinedCertificateValidationContext;
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
                HttpFilter.newBuilder().setName("envoy.filter.foo").setIsOptional(true))
    Listener listener =
                    CertificateValidationContext.newBuilder()
        .build();
    TypedExtensionConfig brokenPlugin = TypedExtensionConfig.newBuilder()
    StructOrError<HeaderMatcher> struct1 = XdsRouteConfigureResource.parseHeaderMatcher(proto);
  public void parseHttpConnectionManager_duplicatePluginName() throws Exception {
      }


    assertThat(struct.getErrorDetail()).isNotNull();
    assertThat(struct.getStruct().autoHostRewrite()).isTrue();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .build();
    XdsRouteConfigureResource.enableRouteLookup = true;
        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()

      }
            XdsListenerResource.parseServerSideListener(
        Any.pack(io.envoyproxy.envoy.config.route.v3.FilterConfig.newBuilder()
            EdsClusterConfig.newBuilder()
    StructOrError<RouteMatch> struct = XdsRouteConfigureResource.parseRouteMatch(proto);
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, ImmutableSet.of(""), false));
        .build();
      assertThat(struct.getStruct().cluster()).isEqualTo("cluster-foo");
            .setWeightedClusters(
        .setEdsClusterConfig(
    MetadataValueParser testParser =
              .setWeightedClusters(
            .setRbac(
                    .setRequireSignedCertificateTimestamp(BoolValue.of(true))))
                              SocketAddress.newBuilder()
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(

                io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.newBuilder()
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
    io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =
    PluginConfig pluginConfig = XdsRouteConfigureResource
                        RouteLookupClusterSpecifier.newBuilder()

import io.envoyproxy.envoy.config.core.v3.RuntimeFractionalPercent;
    assertThat(e).hasMessageThat().isEqualTo(
                    .addAllHttpFilters(Arrays.asList(httpFilters))
          XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
  }
      @Override
  }
                        .setName("backend")

            .setTypedConfig(Any.newBuilder().setTypeUrl("unsupported-type-url"))
        Any.pack(httpFault),

                .setClusterSpecifierPlugin("invalid-plugin-name"))
    assertThat(res.getErrorDetail())
  public void parseHttpConnectionManager_validateRdsConfigSource() throws Exception {
          public String getTypeUrl() {
  @Test
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
    assertThat(XdsRouteConfigureResource.parseOverrideFilterConfigs(configOverrides, filterRegistry)
  @Test
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
              .setExtension(brokenPlugin)
            .build();
        .build();
                .setMaxInterval(Durations.fromMillis(600)))
        .build();
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.TlsParameters;
    FilterChainMatch filterChainMatch1 =
        Listener.newBuilder()
  public void parsePathMatcher_withPrefix() {
  @Test
            .addHttpFilters(
    io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =


            .build();
    assertThat(struct.getStruct().weightedClusters()).isNull();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    assertThat(listener.filterChains().get(0).name()).isEqualTo("chain_0");
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
  }
                    .setPrefix("service-foo")
    // max_interval unset
        .setType(DiscoveryType.EDS)
                .setServiceName("service-orca.googleapis.com"))
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.TlsCertificate;

      public boolean isClientFilter() {
    Filter filter1 = buildHttpConnectionManagerFilter(
            .build();
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(update.lbPolicyConfig());
            hcm, filterRegistry,
        .setName(TRANSPORT_SOCKET_NAME_HTTP11_PROXY)
        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
        .setCombinedValidationContext(
    LoadBalancingPolicy wrrConfig =
        hcm1, filterRegistry,
  }
  public void validateDownstreamTlsContext_noCommonTlsContext() throws ResourceInvalidException {
      }
        .setTypeUrl("type.googleapis.com/envoy.extensions.filters.http.gcp_authn.v3.Audience")
        io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
                                .setAddress("172.14.14.5").setPortValue(8888))))
    try {
  @Test
  }
                  expectedEag, 20, true, "", ImmutableMap.of())), 100, 1, ImmutableMap.of()));
    XdsClusterResource
                    "cluster-foo", Collections.<HashPolicy>emptyList(), null, null, false),
  @Test
                false, "", ImmutableMap.of())),
import io.grpc.xds.internal.Matchers.FractionMatcher;
import io.envoyproxy.envoy.config.core.v3.DataSource;
        XdsRouteConfigureResource.getInstance().typeUrl())).isFalse();
                            .setWeight(UInt32Value.newBuilder().setValue(30)))
            getXdsResourceTypeArgs(true));
import io.grpc.lookup.v1.RouteLookupConfig;

    FilterChain filterChain1 =
            .addAllPrefixRanges(Arrays.asList(
  public void parseRouteAction_withTimeoutByMaxStreamDuration() {
            .setLocality(Locality.newBuilder()
                io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, true));
    HttpFilter httpFilter =
  }
                        .setAbort(
    StructOrError<RouteAction> struct =
        };
  public void parseHttpFilter_rbacConfigForServer() {
    XdsRouteConfigureResource.enableRouteLookup = false;
  public void parseRouteAction_withWeightedCluster_autoHostRewriteEnabled() {
                                        .setDenominator(DenominatorType.HUNDRED)))
  }
          .startsWith("ClusterSpecifierPlugin [bad-plugin-1] contains invalid proto");
        .setName("cluster-foo.googleapis.com")
  }
                    .setTypedConfig(Any.pack(HTTPFault.newBuilder().build())))
                .build())
                        ConfigSource.newBuilder()
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .setDelay(FaultDelay.newBuilder().setFixedDelay(Durations.fromNanos(3000)))
                    .addVirtualHosts(io.envoyproxy.envoy.config.route.v3.VirtualHost.newBuilder()
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
    StructOrError<RouteAction> struct =
            return "type.googleapis.com/test.Type";
    Cluster cluster = Cluster.newBuilder()
        .isEqualTo("max_interval in retry_backoff cannot be less than base_interval");
    assertThat(retryPolicy.retryableStatusCodes()).containsExactly(
  public void processCluster_parsesMetadata()
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
            .setName("filter-chain-foo")

      throws ResourceInvalidException, InvalidProtocolBufferException {
                    .setAddress(Address.newBuilder()
  @Test
            .setClusterSpecifierPlugin(CLUSTER_SPECIFIER_PLUGIN.name())
        .setTypeUrl("type.googleapis.com/xds.type.v3.TypedStruct")
  public void parseHttpFilter_rbacConfigUnsupportedForClient() {
  @Test
        .isEqualTo("max_interval in retry_backoff cannot be less than base_interval");
      public ConfigOrError<SimpleFilterConfig> parseFilterConfigOverride(Message rawProtoMessage) {
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
      @Override
                .addNames(Name.newBuilder().setService("service2"))
                    .addClusters(WeightedCluster.ClusterWeight
    HttpConnectionManager hcm = HttpConnectionManager.newBuilder().setXffNumTrustedHops(2).build();
    XdsListenerResource.parseServerSideListener(
      fail("Expected ResourceInvalidException");
        "envoy.fault",
                    HTTPFault.newBuilder()
        parsedRoute.routeAction().namedClusterSpecifierPluginConfig();
          throws ResourceInvalidException {
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, ImmutableSet.of(""), true));
    // unsupported retry_on code
            .build()));

            ImmutableSet.of("name1", "name2"), false));
        hcm2, filterRegistry,
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
                + "(type.googleapis.com/google.protobuf.StringValue) is required but unsupported");
        "FILTER_METADATA", ImmutableMap.of(
    FilterChain filterChain =
        "common-tls-context is required in upstream-tls-context");
            true, getXdsResourceTypeArgs(true)));
    String needBeEncoded = "?#[]";
        .setName("envoy.http_connection_manager")
import static org.junit.Assert.fail;
            CertificateProviderPluginInstance.newBuilder().setInstanceName("cert1"))
import com.google.protobuf.FloatValue;
            .setTrafficDirection(TrafficDirection.INBOUND)
            .setTrafficDirection(TrafficDirection.INBOUND)
              .setClusterSpecifierPlugin(CLUSTER_SPECIFIER_PLUGIN.name())
    assertThat(propagationConfig.propagateMemUtilization).isFalse();
        .containsExactly(Code.CANCELLED);
        io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
            .setRoute(io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    assertThat(struct.getErrorDetail())
          .build();
        .setEdsClusterConfig(
        "key1", "typedMetadataValue");
  @Test
    } catch (ResourceInvalidException e) {
  @Test
    CdsUpdate update = XdsClusterResource.processCluster(
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
            Any.pack(Router.newBuilder().build())).setIsOptional(true).build());
    Listener listener =
            .addAllFilters(Arrays.asList(filter, filter))
                .setEndpoint(Endpoint.newBuilder()
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            getXdsResourceTypeArgs(true)));
    HttpConnectionManager hcm =
        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
            .build();
    Address address = Address.newBuilder()
import com.google.common.collect.ImmutableMap;

    assertThat(update.parsedMetadata().get("AUDIENCE_METADATA"))
    Cluster cluster = Cluster.newBuilder()
                    .setName("http-filter-bar")
  }
            .build();
    io.envoyproxy.envoy.config.route.v3.Route proto =
            .addAllPrefixRanges(Arrays.asList(CidrRange.newBuilder().setAddressPrefix("192.168.0.0")
  }
                ImmutableMap.of("lookupService", "rls-cbt.googleapis.com"))), ImmutableSet.of(),
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
    io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin rlsPlugin =
import io.envoyproxy.envoy.config.route.v3.RetryPolicy.RetryBackOff;
    XdsClusterResource
                                .setAddress("172.14.14.5").setPortValue(8888))))
                        .setSocketAddress(
    Cluster cluster = Cluster.newBuilder()
              .build();
 *     http://www.apache.org/licenses/LICENSE-2.0
            "type.googleapis.com/google.protobuf.Empty",
    assertThat(struct3.getStruct()).isEqualTo(
                .build())).build();
                            .putPolicies(
            filterChain, "filter-chain-foo", null, filterRegistry, null, null,
        .build();
    io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin pluginProto =
    assertThat(((SimpleFilterConfig)map.get("struct-0")).getConfig()).isEqualTo(rawStruct0);
  }
        .setTlsCertificateProviderInstance(
                  .build())
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
import io.grpc.LoadBalancerRegistry;
        ClusterWeight.create("cluster-foo", 30, ImmutableMap.<String, FilterConfig>of()),
                )
        .setRetryBackOff(
        .setValidationContext(
    assertThat(namedPluginConfig.name()).isEqualTo("rls-plugin-1");
    assertThat(XdsEndpointResource.parseLocalityLbEndpoints(proto)).isNull();
            .build();
                .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))  // endpoint weight
    // Build and parse the route.
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
            .setName("filter-chain-1")
  @Test
            .setIsOptional(false)
      }

      }
                Any.pack(
        .build();
  private static final RouterFilter.Provider ROUTER_FILTER_PROVIDER = new RouterFilter.Provider();
      throws ResourceInvalidException {
                                .putPolicies(
            getXdsResourceTypeArgs(true)))
import java.util.concurrent.TimeUnit;
        .setEdsClusterConfig(
    filterRegistry.register(FAULT_FILTER_PROVIDER);
                                    .addPermissions(Permission.newBuilder().setAny(true))
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));

        .setTypedConfig(Any.pack(specifier))
            .setName("route-1")
    io.envoyproxy.envoy.config.route.v3.Route proto =
    HttpFilter httpFilter =
    assertThat(struct4.getStruct()).isEqualTo(
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    StructOrError<RouteMatch> struct = XdsRouteConfigureResource.parseRouteMatch(proto);
      assertThat(struct.getStruct().weightedClusters()).isNull();


            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
        RouteLookupClusterSpecifier.newBuilder().setRouteLookupConfig(routeLookupConfig2).build();
            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
                  .setInstanceName("name1"))))
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, ImmutableSet.of(""), false));
        RetryBackOff.newBuilder()
    res = XdsRouteConfigureResource.parseRoute(
        .setCombinedValidationContext(
  }
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
        HttpConnectionManager.newBuilder()
    assertThat(e).hasMessageThat().isEqualTo(
        HttpFilter.newBuilder().setName("http-filter-1").setTypedConfig(
                    ConfigSource.newBuilder().setAds(AggregatedConfigSource.getDefaultInstance())))
        .putTypedFilterMetadata("AUDIENCE_METADATA", audienceMetadata)
            .setClusterSpecifierPlugin(CLUSTER_SPECIFIER_PLUGIN.name())
            EdsClusterConfig.newBuilder()
            hcm, filterRegistry,

            .setRangeMatch(Int64Range.newBuilder().setStart(10L).setEnd(20L))
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            .addFilters(filter2)
            .setName("filter-chain-foo")
            .setFilterChainMatch(filterChainMatch1)
            .build();
      @Override
  @Test
                .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
            .setName("user-agent")

        .build();
    StructOrError<HeaderMatcher> struct4 = XdsRouteConfigureResource.parseHeaderMatcher(proto);
import io.envoyproxy.envoy.config.listener.v3.Listener;
  @Test
    io.envoyproxy.envoy.config.route.v3.Route directResponseRoute =
  @Test
                HttpFilter.newBuilder()
 * You may obtain a copy of the License at
                            .build())
    assertThat(struct.getErrorDetail()).isNull();
            .build();
  }
        System.setProperty(GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS, originalDualStackProp);
  @Test
    builder.setRetryBackOff(
                        .setDelay(
    assertThat(policies.get(0).isTerminal()).isFalse();
import io.grpc.xds.internal.Matchers.HeaderMatcher;
import io.grpc.xds.client.XdsClient;

            true /* does not matter */, getXdsResourceTypeArgs(true)));
    assertThat(XdsClient.percentEncodePath(subDelims)).isEqualTo(subDelims);
                        .setName("virtual-host-1")
        .setTypeUrl("type.googleapis.com/envoy.config.core.v3.Address")
            hcm, filterRegistry,
        .isInstanceOf(AudienceWrapper.class);
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
  @Test
    Map<String, FilterConfig> parsedConfigs =
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
        .build();

        .build();
        RouteLookupClusterSpecifier.newBuilder().setRouteLookupConfig(routeLookupConfig1).build();
        Listener.newBuilder()
            XdsListenerResource.parseHttpConnectionManager(
        "FilterChain filter-chain-foo should contain exact one HttpConnectionManager filter");
    assertThat(parsedConfigs).hasSize(1);
                    .addQueryParameters(

    assertThat(result).isNotNull();

    assertThat(e).hasMessageThat().isEqualTo(
        .getErrorDetail()).isEqualTo(
              Collections.singletonList(LbEndpoint.create(
  @Test
        .setRetryBackOff(
  @Test
    io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin pluginProto =
            .setTransportSocket(TransportSocket.getDefaultInstance())
      XdsRouteConfigureResource.parseClusterSpecifierPlugin(
    assertThat(e).hasMessageThat().isEqualTo(
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
        .setName("cluster-foo.googleapis.com")
  @Test
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
    assertThat(struct.getStruct().retryPolicy().maxBackoff())
    HttpConnectionManager hcm1 =
            .build();
  public void validateCommonTlsContext_combinedValContextWithDfltValContextCustomValidatorConfig()
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
                .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.UNHEALTHY)
              + "upstream-tls-context");

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            .addFilters(buildHttpConnectionManagerFilter(
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
    StructOrError<RouteAction> struct =
        .build();
              ImmutableMap.of(CLUSTER_SPECIFIER_PLUGIN.name(), RlsPluginConfig.create(
        FilterChain.newBuilder()
    RouteLookupClusterSpecifier specifier =
    Cluster cluster = Cluster.newBuilder()
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
        .build();
              TypedStruct.newBuilder()

  @Test
      message = rawProtoMessage;
    NamedPluginConfig namedPluginConfig =
  }
        XdsListenerResource.validateDownstreamTlsContext(downstreamTlsContext, null));
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
  @Test
    XdsRouteConfigureResource.enableRouteLookup = true;
        childConfigs.get(0).getRawConfigValue()).getConfig();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
                                    .setPattern(
                    .setName("rls-plugin-1")
  public void parseHttpConnectionManager_unknownFilters() throws ResourceInvalidException {
                io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
      throws ResourceInvalidException {
  @Test
  public void validateCommonTlsContext_combinedValContextWithDefaultValContextVerifyCertHash()
                    .setIsOptional(true)
    assertThat(e).hasMessageThat().isEqualTo(
                    .setMaxStreamDuration(Durations.fromSeconds(5L)))
            .setRoute(
                  WeightedCluster.newBuilder()
  @Test
                .addNames(Name.newBuilder().setService("service1"))
        httpFilter, filterRegistry, false /* isForClient */).getStruct();

                        FilterState.newBuilder()
                            .setName("cluster-foo")


                    ConfigSource.newBuilder()
            Any.pack(Router.newBuilder().build())).setIsOptional(true).build());
    ClusterSpecifierPluginRegistry registry = ClusterSpecifierPluginRegistry.newRegistry();
    HttpConnectionManager hcm =
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext;
            .setName("filter_chain")
  public void parseOverrideFilterConfigs_unsupportedAndRequired() {
            .build();
                .setEndpoint(Endpoint.newBuilder()
    assertThat(update.parsedMetadata()).isEqualTo(expectedParsedMetadata);
                .build())
                              .setSocketAddress(
            getXdsResourceTypeArgs(true)));
            100, 1, ImmutableMap.of()));


  @Test
                HttpConnectionManager.newBuilder()
        .isEqualTo("The last HttpFilter must be a terminal filter: envoy.filter.bar");
            .setFilterAction(FilterAction.getDefaultInstance())
    XdsClusterResource
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
                .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.UNKNOWN)

        HttpFilter.newBuilder()
                                    .setSubstitution("gRPC"))))
  public void parseHeaderMatcher_withExactMatch() {
            .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
                getXdsResourceTypeArgs(true));
  @Test
                HttpProtocolOptions.newBuilder()

    assertThat(e).hasMessageThat().isEqualTo(
  }
  }

    assertThat(struct.getStruct().retryPolicy().retryableStatusCodes()).isEmpty();
        .addVirtualHosts(
  }

                            SocketAddress.newBuilder()
        "named_metrics.foo",
        .setCombinedValidationContext(
  @Test
    io.envoyproxy.envoy.config.route.v3.Route route =
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    com.github.xds.type.v3.TypedStruct typedStruct = com.github.xds.type.v3.TypedStruct.newBuilder()
  public void parseRouteMatch_withRuntimeFractionMatcher() {

                    .setAddress(Address.newBuilder()
            .setName(":method")
  }
      assertThat(ex.getMessage()).isEqualTo(
    assertThat(parsedConfigs).containsKey("envoy.fault");
            .build();
    try {
  @Test

    assertThat(result.enableOobLoadReport).isTrue();
      throws ResourceInvalidException {
            .build();
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,

    assertThat(config.getErrorDetail()).isEqualTo(
                    .addVirtualHosts(io.envoyproxy.envoy.config.route.v3.VirtualHost.newBuilder()
      throws ResourceInvalidException {
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
    XdsRouteConfigureResource.enableRouteLookup = true;
        LoadBalancerRegistry.getDefaultRegistry());
        .setRetryBackOff(
                .setBaseInterval(Durations.fromMillis(500))
    assertThat(XdsClient.isResourceNameValid(typeMatch,
        FilterChain.newBuilder()
                FilterChainMatch.newBuilder().addAllSourcePorts(Arrays.asList(443, 8080)))
    }
                    .addClusters(
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
    StructOrError<FilterConfig> config =
                io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
            .setName("timeout")
    builder = RetryPolicy.newBuilder()
import io.envoyproxy.envoy.config.route.v3.RetryPolicy;

    assertThat(ex.getMessage()).contains("IP");
    Map<String, Any> rawFilterMap = ImmutableMap.of(
  public void parseHttpFilter_routerFilterForClient() {
                .setMaxInterval(Durations.fromMillis(600)))
                .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
    assertThat(struct.getStruct().cluster()).isNull();
            .build();
          @Override

        .setType(DiscoveryType.EDS)
    assertThat(XdsRouteConfigureResource.parseRoute(
            .setWeightedClusters(
                    .setName("http-filter-foo")
    }
    Cluster cluster = Cluster.newBuilder()
  @Test
        return ConfigOrError.fromConfig(new TestPluginConfig());
            .setMatch(
  public void validateCommonTlsContext_tlsDeprecatedCertificateProviderInstance()
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .build();
                    .build()))
        RouteLookupClusterSpecifier.newBuilder().setRouteLookupConfig(routeLookupConfig).build();
            CertificateProviderPluginInstance.newBuilder().setInstanceName("bad-name"))
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPrefix(""))

            .addFilters(buildHttpConnectionManagerFilter(
  public void parseLocalityLbEndpoints_ignorZeroWeightLocality() throws ResourceInvalidException {
        HttpConnectionManager.newBuilder()
        HttpConnectionManager.newBuilder()
        RouteLookupClusterSpecifier.newBuilder().setRouteLookupConfig(routeLookupConfig).build();
  @Test
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
    assertThat(((SimpleFilterConfig)map.get("struct-1")).getConfig()).isEqualTo(rawStruct1);
  public void validateCommonTlsContext_customHandshaker() {
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
        .addAllLrsReportEndpointMetrics(metricSpecs)

  }

    assertThat(XdsListenerResource.parseHttpFilter(httpFilter, filterRegistry, true)).isNull();
            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
    TypedExtensionConfig typedExtensionConfig = TypedExtensionConfig.newBuilder()
            .setName("route-blade")
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            "key1", "value1",
        .build();
            EdsClusterConfig.newBuilder()
import io.grpc.InsecureChannelCredentials;
        .startsWith("FilterChainMatch must be unique. Found duplicate:");
      throws ResourceInvalidException {
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
  @Test
  }
            XdsListenerResource.parseHttpConnectionManager(

import io.grpc.xds.VirtualHost.Route.RouteAction;
            Any.pack(Router.newBuilder().build())).setIsOptional(true).build());
            XdsListenerResource.parseServerSideListener(listener, null, filterRegistry, null,
              .build(),
    assertThat(e).hasMessageThat().isEqualTo(
            .build();
                                    FloatValue.newBuilder().setValue(1.75F).build())
            .setFilterChainMatch(filterChainMatch1)
        .setCombinedValidationContext(
        io.envoyproxy.envoy.config.route.v3.WeightedCluster.ClusterWeight.newBuilder()
        redirectRoute, filterRegistry, ImmutableMap.of(), ImmutableSet.of(),
        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
  @Test
  @Test
                LoadBalancingPolicy.Policy.newBuilder()
        .build();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    assertThat(struct.getStruct().retryPolicy().initialBackoff())
                            .setKey(XdsRouteConfigureResource.HASH_POLICY_FILTER_STATE_KEY)))
  @Test
                            .setAds(AggregatedConfigSource.getDefaultInstance()))
  }
  }
            .build();
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                                .setAction(Action.ALLOW)
                            .setWeight(UInt32Value.newBuilder().setValue(30)))
    // whitespace in retry_on
  }
@RunWith(JUnit4.class)
        .setCacheSizeBytes(5000)
                                RegexMatchAndSubstitute.newBuilder()
        .putFilterMetadata("FILTER_METADATA", filterMetadata)
                        CertificateProviderPluginInstance.getDefaultInstance())
    XdsClusterResource.enableSystemRootCerts = true;
    assertThat(struct6.getStruct()).isEqualTo(
                        .newBuilder()
import io.grpc.internal.ServiceConfigUtil;
        .parseClusterSpecifierPlugin(pluginProto, registry);
import io.envoyproxy.envoy.type.v3.FractionalPercent;
    assertThat(struct.getStruct())
            .setPriority(1)
        .putFields("key2", Value.newBuilder().setNumberValue(42).build())
import com.google.protobuf.UInt32Value;
            .addFilters(filter)
          @Override
            .addFilters(filter2)
        .putFields("name", Value.newBuilder().setStringValue("default0").build())
                .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))  // endpoint weight
    StructOrError<RouteAction> struct =
        ClusterWeight.create("cluster-bar", 70, ImmutableMap.<String, FilterConfig>of()));
    assertThat(struct5.getErrorDetail()).isNull();
    assertThat(e).hasMessageThat().isEqualTo(
      io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =
  @Test
                            .setExtension(typedExtensionConfig2)
                    CertificateValidationContext.SystemRootCerts.newBuilder().build())
                        .addRoutes(route)))
    configOverrides = ImmutableMap.of(
    // empty retry_on
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
    return new XdsResourceType.Args(
            XdsListenerResource.parseFilterChain(
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()

      System.clearProperty(GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE);
      assertThat(struct.getStruct().autoHostRewrite()).isTrue();
    assertThat(XdsClient.canonifyResourceName(withOneQueries)).isEqualTo(withOneQueries);
        Listener.newBuilder()
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
        HeaderMatcher.forRange("timeout", HeaderMatcher.Range.create(10L, 20L), false));
    assertThat(struct.getStruct()).isEqualTo(PathMatcher.fromRegEx(Pattern.compile(".")));
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.getDefaultInstance())
        return ConfigOrError.fromConfig(new SimpleFilterConfig(rawProtoMessage));
        .build();
  }
    assertThat(update.parsedMetadata().get("FILTER_METADATA"))
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
            .build();
        .setName("rls-plugin-1")
                            .setRouteLookupConfig(routeLookupConfig)
  @Test


        Listener.newBuilder()
                WeightedCluster.newBuilder()
                .setClusterSpecifierPlugin("rls-plugin-1"))
  @SuppressWarnings("deprecation")
                    .build()))
    StructOrError<HeaderMatcher> struct3 = XdsRouteConfigureResource.parseHeaderMatcher(proto);
            .setIsOptional(true)
        .build();
                .setCaCertificateProviderInstance(CertificateProviderPluginInstance.newBuilder()
      throws ResourceInvalidException {
    ClusterSpecifierPluginRegistry registry = ClusterSpecifierPluginRegistry.newRegistry();
    String colonAndAt = ":@";
        .setRetryOn(
  }
  @Test
    assertThat(e).hasMessageThat().isEqualTo(

        .setType(DiscoveryType.EDS)
                                    BoolValue.newBuilder().setValue(true).build())
        httpFilter, filterRegistry, false /* isForClient */).getStruct();
                        CertificateProviderPluginInstance.getDefaultInstance())))
import io.envoyproxy.envoy.config.listener.v3.FilterChainMatch;
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true)))
    assertThat(e).hasMessageThat().isEqualTo(
        cluster, null, LRS_SERVER_INFO,
            RouteMatch.create(
                              .setWeight(UInt32Value.newBuilder().setValue(30)))
    assertThat(struct.getErrorDetail())
  public void parseClusterWeight() {
        cluster, null, LRS_SERVER_INFO,
            .addHttpFilters(
    Metadata metadata = Metadata.newBuilder()
            .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
            "HttpFilter [unsupported.filter]"
    config = XdsListenerResource.parseHttpFilter(httpFilterNewTypeStruct, filterRegistry,
              .setCluster("cluster-foo")
    return Filter.newBuilder()
    String expectedCanonifiedName =
          "ca_certificate_provider_instance or system_root_certs is required in"
  }
      throws ResourceInvalidException {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext;
    assertThat(XdsClient.canonifyResourceName(traditionalResource))

            .addHttpFilters(
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
            .getStruct();
        true /* does not matter */, getXdsResourceTypeArgs(true));
                Any.pack(
            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))  // locality weight
            .build();
            .setCluster("cluster-foo")
  @Test
        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of(), false);
                        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
      throws ResourceInvalidException {
                          .setAddress(Address.newBuilder()
                                        .addPrincipals(Principal.newBuilder().setAny(true))
        .isEqualTo(traditionalResource);
  public void parseRouteAction_clusterSpecifier_flagDisabled_autoHostRewriteDisabled() {
        .setRetryBackOff(RetryBackOff.newBuilder().setMaxInterval(Durations.fromMillis(600)));
            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
        .setLookupService("rls-cbt.googleapis.com")
        .setRetryBackOff(
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
        .setName("unsupported.filter")
                        WeightedCluster.ClusterWeight
    assertThat(e).hasMessageThat()
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
                    CertificateValidationContext.newBuilder()
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
    String withOneQueries = "xdstp:///envoy.config.route.v3.RouteConfiguration/foo/route1?name=foo";

    HttpFilter httpFilter = HttpFilter.newBuilder()
                  ImmutableMap.of("lookupService", "rls-cbt.googleapis.com"))), ImmutableSet.of(),
  }
        .build();
    Listener listenerProto =
import io.grpc.xds.Filter.FilterConfig;
                                    .addPrincipals(Principal.newBuilder().setAny(true))
                            HttpFilter.newBuilder().setName("envoy.filter.foo").setIsOptional(true))

                .setConfigSource(
import io.grpc.internal.ServiceConfigUtil.LbConfig;
                    SocketAddress.newBuilder()))
                            SocketAddress.newBuilder()
  public void validateCommonTlsContext_tlsCertificateSdsSecretConfigsCount()
import io.grpc.xds.VirtualHost.Route;
        XdsListenerResource.validateDownstreamTlsContext(downstreamTlsContext,
    StructOrError<PathMatcher> struct = XdsRouteConfigureResource.parsePathMatcher(proto);

            true /* does not matter */, getXdsResourceTypeArgs(true)));
        .putFields("key2", Value.newBuilder().setNumberValue(42).build())

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            .setBaseInterval(Durations.fromNanos(100)).setMaxInterval(Durations.fromNanos(200)));
        .build();
    String v4Address = "172.14.14.5";
        .build();
        httpFilter, filterRegistry, true /* isForClient */).getStruct();

            .addHeaders(
            .setLocality(Locality.newBuilder()

            .addFilters(filter1)
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
        .setRetryPolicy(builder)
                RuntimeFractionalPercent.newBuilder()
import io.envoyproxy.envoy.config.core.v3.TypedExtensionConfig;
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    assertThat(struct).isNull();
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()

      return null;
    assertThat(e).hasMessageThat().isEqualTo(
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    XdsClusterResource.enableSystemRootCerts = false;
            XdsListenerResource.parseHttpConnectionManager(
            .setNonForwardingAction(NonForwardingAction.getDefaultInstance())
                    .setMaxStreamDuration(Durations.fromNanos(1000L)))
            true /* does not matter */, getXdsResourceTypeArgs(true)));
            .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
        Code.UNAVAILABLE);
    // base_interval unset
          throws ResourceInvalidException {
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
  }
                HttpFilter.newBuilder()
        .setLookupService("rls-cbt.googleapis.com")

          io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
  }
        .build();
        .build();
import com.google.protobuf.InvalidProtocolBufferException;
            .setName("cluster-foo.googleapis.com")
            XdsListenerResource.parseHttpConnectionManager(
    Filter filter2 = buildHttpConnectionManagerFilter(
                CidrRange.newBuilder().setAddressPrefix("10.0.0.0").setPrefixLen(UInt32Value.of(8))
        .build();
    XdsClusterResource

  @Test
    NamedPluginConfig namedPluginConfig =
      @Override
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
import io.envoyproxy.envoy.config.listener.v3.ListenerFilter;
            ImmutableSet.of("")));
                    .setGrpcTimeoutHeaderMax(Durations.fromSeconds(5L))
        XdsListenerResource.getInstance().typeUrl())).isFalse();
  public void canonifyResourceName() {

  }
                    Collections.<HeaderMatcher>emptyList(), null),
                    .setIsOptional(true)
        .isEqualTo("Missing HttpFilter in HttpConnectionManager.");
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
        "Unsupported ClusterSpecifierPlugin type: type.googleapis.com/google.protobuf.StringValue");
            "type.googleapis.com/google.protobuf.Empty",
            .addAllFilterChains(Arrays.asList(filterChain0, filterChain1))
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
            Cluster.TransportSocketMatch.newBuilder().setName("match1").build())
    HttpConnectionManager hcm2 =
            .build();
                                .setPercentage(
    assertThat(policies).hasSize(2);
            ImmutableMap.of(CLUSTER_SPECIFIER_PLUGIN.name(), RlsPluginConfig.create(
  public void parseHttpConnectionManager_terminalNotLast() throws ResourceInvalidException {

        .setType(DiscoveryType.EDS)

            + "in upstream-tls-context");
            .setIsOptional(true).setConfig(Any.pack(StringValue.of("string value")))
        HttpConnectionManager.newBuilder().setRouteConfig(routeConfig)
    assertThat(struct.getStruct().timeoutNano()).isNull();
            .setAddress(Address.newBuilder()
            .setTransportSocket(TransportSocket.getDefaultInstance())
                .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
  }
    io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin optionalPlugin =
    } finally {
      @Override
  @Test
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))  // locality weight
            hcm, filterRegistry,
                        .setSystemRootCerts(
            .build();
  @Test

  @Test
      "GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE";
                .setValidationContextCertificateProviderInstance(
    io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin pluginProto =
                .build()),
  @Test
                            FaultAbort.newBuilder()
                .setServiceName("service-http11-proxy.googleapis.com"))
        .isEqualTo("The last HttpFilter must be a terminal filter: envoy.filter.bar");
    StructOrError<RouteAction> struct =
    StructOrError<LocalityLbEndpoints> struct = XdsEndpointResource.parseLocalityLbEndpoints(proto);

                .addNames(Name.newBuilder().setService("service1"))
    io.envoyproxy.envoy.config.route.v3.RouteMatch proto =
    FilterChainMatch filterChainMatch2 =
              .build();
    XdsClusterResource.isEnabledXdsHttpConnect = true;
        .setIsOptional(true)
    assertThat(e).hasMessageThat().isEqualTo(
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
        FilterChainMatch.newBuilder()

    io.envoyproxy.envoy.config.route.v3.Route filterRoute =
    io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =
        parsedRoute.routeAction().namedClusterSpecifierPluginConfig();
  public void validateCommonTlsContext_validationContextProviderInstance_absentInBootstrapFile()
          @Override
        Any.pack(StringValue.of("string value")));
          "struct-1", Any.pack(
  }
        .build();
  @Test
                        .setSelf(SelfConfigSource.getDefaultInstance()))

    public String typeUrl() {

  }
            .build();
                    .setTypedConfig(Any.pack(Router.newBuilder().build()))
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, ImmutableSet.of(""), false));
import org.junit.Test;
  @Test
            .setTrafficDirection(TrafficDirection.INBOUND)
            .setExtension(TypedExtensionConfig.newBuilder()
            .build();
            .setWeightedClusters(
    StructOrError<FilterConfig> config =
            .addAllSourcePorts(Arrays.asList(80, 8080))
    assertThat(parsedConfigs).hasSize(1);
        "HttpFilter [envoy.fault](" + FaultFilter.TYPE_URL + ") is required but "
        .setIsOptional(false)
import io.envoyproxy.envoy.config.route.v3.NonForwardingAction;
      }
        .setRetryOn("cancelled")
                                    .setAds(AggregatedConfigSource.getDefaultInstance())))
        .setCombinedValidationContext(
              .setLocality(Locality.newBuilder()
    Filter filter = buildHttpConnectionManagerFilter(

        "common-tls-context is required in downstream-tls-context");

                io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
    metadataRegistry.registerParser(testParser);

        .build();
    assertThat(struct.getErrorDetail()).isNull();
        getXdsResourceTypeArgs(true));
                        .setPathConfigSource(PathConfigSource.newBuilder().setPath("foo-path"))))
    filterRegistry.register(ROUTER_FILTER_PROVIDER);
import io.grpc.xds.VirtualHost.Route.RouteAction.ClusterWeight;
    io.envoyproxy.envoy.config.route.v3.Route redirectRoute =
    HttpFilter httpFilter =
    CdsUpdate update = XdsClusterResource.processCluster(
                .setTypedConfig(Any.pack(typedStruct)))
    Route parsedRoute = Iterables.getOnlyElement(virtualHost.routes());
  }
    assertThat(namedPluginConfig.config()).isInstanceOf(RlsPluginConfig.class);
  @Test
import io.envoyproxy.envoy.extensions.filters.common.fault.v3.FaultDelay;
  }
        .build();
    assertThat(struct.getStruct()).isEqualTo(
    Cluster cluster = Cluster.newBuilder()
        .setRetryPolicy(builder)
    class TestPluginConfig implements PluginConfig {
    assertThat(pluginConfig).isInstanceOf(TestPluginConfig.class);
    assertThat(retryPolicy.initialBackoff()).isEqualTo(Durations.fromMillis(25));
                    .build()))

                .setEndpoint(Endpoint.newBuilder()
    StructOrError<LocalityLbEndpoints> struct = XdsEndpointResource.parseLocalityLbEndpoints(proto);
              .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))  // locality weight
    FilterChain filterChain =
    assertThat(XdsClient.canonifyResourceName(withTwoQueries))
        .setTypeUrl("type.googleapis.com/test.Type")
    String withTwoQueries = "xdstp:///envoy.config.route.v3.RouteConfiguration/id/route1?b=1&a=1";
        System.setProperty(GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS, "true");
          io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
            RetryBackOff.newBuilder()
            ImmutableMap.of(CLUSTER_SPECIFIER_PLUGIN.name(), RlsPluginConfig.create(
  public void parseRouteAction_withTimeoutByGrpcTimeoutHeaderMax() {
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
  }
    FilterConfig config = XdsListenerResource.parseHttpFilter(httpFilter, filterRegistry,

        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
  }
  @Before
                    ConfigSource.newBuilder()
    assertThat(struct.getStruct().autoHostRewrite()).isFalse();
  public void parseRouteAction_withCluster() {
            .addAllFilterChains(Arrays.asList(filterChain1, filterChain2))
            XdsClusterResource.validateCommonTlsContext(commonTlsContext,
          XdsEndpointResource.parseLocalityLbEndpoints(proto);
  public void

                .addHeaders(
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
        .setCacheSizeBytes(5000)
      public String[] typeUrls() {
    metadataRegistry.removeParser(testParser);

        .setLbPolicy(LbPolicy.RING_HASH)
                    .build();
            .setName("listener1")
  @Test
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
    CdsUpdate update = XdsClusterResource.processCluster(
  @Test
    );
  }
            true /* does not matter */, getXdsResourceTypeArgs(true)));
            .setExtension(TypedExtensionConfig.newBuilder()
            .setLocality(Locality.newBuilder()
        "FilterChain filter-chain-foo should contain exact one HttpConnectionManager filter");
            .setRoute(
  public void parseServerSideListener_namedPort() throws ResourceInvalidException {
  }
                    HeaderMatcher.forPrefix(":scheme", "http", false),
  @Test
        "FilterChain filter-chain-foo contains filter unsupported with unsupported "
                                .setAddress("172.14.14.5").setPortValue(8888))))
                    Collections.<HeaderMatcher>emptyList(), null),
      throws ResourceInvalidException {
  @Test
import io.grpc.xds.client.LoadStatsManager2;
  @Test
            listener, null, filterRegistry, null, getXdsResourceTypeArgs(true)));
            .build();
            .setFilterChainMatch(
                                        .addPermissions(Permission.newBuilder().setAny(true))
  public void parseClusterSpecifierPlugin_unregisteredPlugin() throws Exception {
  @Test
                MaxStreamDuration.newBuilder()
  @Test
        .build();
    String invalidPath2 = "xdstp:///envoy.config.route.v3.RouteConfiguration";
  public void processCluster_parsesOrcaLrsPropagationMetrics() throws ResourceInvalidException {
    assertThat(XdsClient.canonifyResourceName(withNoQueries)).isEqualTo(withNoQueries);
                        Header.newBuilder()
        HttpFilter.newBuilder().setName("http-filter-2").setTypedConfig(
  private boolean originalEnableLeastRequest;
            .setName("envoy.router")
          .setName("bad-plugin-1")
        "envoy.fault",
        .setRetryPolicy(builder)
  }
            .setExtension(TypedExtensionConfig.newBuilder()
import io.grpc.xds.WeightedRoundRobinLoadBalancer.WeightedRoundRobinLoadBalancerConfig;
            GrpcKeyBuilder.newBuilder()
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
        .build();
                        .build()))
        .contains("ClusterSpecifierPlugin for [invalid-plugin-name] not found");
    Http11ProxyUpstreamTransport http11ProxyUpstreamTransport =
                .setBaseInterval(Durations.fromMillis(500))
            .setFilterChainMatch(filterChainMatch2)
        .build();
        .isEqualTo("base_interval in retry_backoff must be positive");
    FilterChainMatch filterChainMatch2 =
  @Test


  @Test
                    .setCaCertificateProviderInstance(

            "key2", 42.0));
        FilterChain.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
            .setName("route-blade")
    assertThat(e).hasMessageThat()
            .setPrefix("")
        .putFields("key1", Value.newBuilder().setStringValue("value1").build())
                .setClusterSpecifierPlugin("rls-plugin-1"))
      public TestFilter newInstance(String name) {
    Struct filterMetadata = Struct.newBuilder()
  public void processCluster_parsesAudienceMetadata() throws Exception {
            .build();

            .setName("listener1")

                .setEdsConfig(
                        CertificateProviderPluginInstance.getDefaultInstance())
    assertThat(config).isInstanceOf(RbacConfig.class);
            .addAllPrefixRanges(Arrays.asList(
                    .setCaCertificateProviderInstance(
import io.envoyproxy.envoy.config.core.v3.Metadata;

                + "(type.googleapis.com/google.protobuf.StringValue) is required but unsupported "
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
        LoadBalancerRegistry.getDefaultRegistry());
                .addNames(Name.newBuilder().setService("service1"))
                    .setEdsConfig(
                                  .setAddress(v4Address).setPortValue(port)))
    assertThat(struct.getErrorDetail())
        listener, null, filterRegistry, null, getXdsResourceTypeArgs(true));
                            RBAC.newBuilder()
        .setCluster("cluster-foo")
}
            .setTransportSocket(TransportSocket.getDefaultInstance())
  public void parseRoute_withUnsupportedActionTypes() {
                                .build())
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
        FilterChain.newBuilder()
                      .setAddress(Address.newBuilder()
    FilterChain filterChain1 =
          .setTypedConfig(failingAny)
   */
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                .setServiceName("service-foo.googleapis.com"))
            .addHashPolicy(
                        CertificateProviderPluginInstance.getDefaultInstance())
    assertThat(listener.defaultFilterChain().name()).isEqualTo("chain_default");
    Map<String, Any> configOverrides = ImmutableMap.of("envoy.auth", Any.pack(rbacPerRoute));
            .build();
                .addHeaders(
    assertThat(struct.getStruct().timeoutNano()).isEqualTo(TimeUnit.SECONDS.toNanos(5L));
        FilterChainMatch.newBuilder()
              .setAutoHostRewrite(BoolValue.of(true))
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
              .setExtension(brokenPlugin)
                CidrRange.newBuilder().setAddressPrefix("192.168.0.0")
  public void parseRouteAction_clusterSpecifier() {
        .setEdsClusterConfig(
    List<HashPolicy> policies = struct.getStruct().hashPolicies();
            .build();
            JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
            XdsListenerResource.parseHttpConnectionManager(
            .setPriority(1)
        "unsupported.filter",
            .setBaseInterval(Durations.fromNanos(200)).setMaxInterval(Durations.fromNanos(100)));
        true).getStruct();
        HttpFilter.newBuilder()
        .isEqualTo(traditionalResource);
            .setName(":method")
  }
        .addValidTargets("valid-target")
import io.envoyproxy.envoy.extensions.transport_sockets.http_11_proxy.v3.Http11ProxyUpstreamTransport;
                    .addHttpFilters(
            .setRouteConfig(
            XdsListenerResource.parseServerSideListener(
            getXdsResourceTypeArgs(true)));
                    .addClusters(
  }
                        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
            proto, filterRegistry, ImmutableMap.of(), ImmutableSet.of(),
                .setEndpoint(Endpoint.newBuilder()
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true)))
    HttpConnectionManager hcm =
    Cluster cluster1 = Cluster.newBuilder()
  private static final FaultFilter.Provider FAULT_FILTER_PROVIDER = new FaultFilter.Provider();
                    ConfigSource.newBuilder()
        .setLookupService("rls-cbt.googleapis.com")
    struct = XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
  }
    XdsListenerResource.parseHttpConnectionManager(
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
    }
/*
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher.GoogleRE2;
      assertThat(struct.getStruct().weightedClusters()).containsExactly(
            .build();
    FilterChain filterChain2 =
            .build();
                    .addClusters(WeightedCluster.ClusterWeight
        FilterChain.newBuilder()
  @Test
            100, 1, ImmutableMap.of()));
        RetryBackOff.newBuilder()
            .build();
    HTTPFault httpFault = HTTPFault.newBuilder()
    filterRegistry.register(ROUTER_FILTER_PROVIDER);
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPrefix(""))
                    .setPath("/service/method"))
import org.junit.After;
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->

            ImmutableSet.of("")));
            .setFilterChainMatch(filterChainMatch2)
        .setCluster("cluster-foo")
            .setTlsParams(TlsParameters.getDefaultInstance())
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    assertThat(update.parsedMetadata()).isEqualTo(expectedParsedMetadata);
    assertThat(struct.getErrorDetail()).isNull();
      @Override
    CdsUpdate update = XdsClusterResource.processCluster(
        .isEqualTo("Route [route-blade] with unknown action type: DIRECT_RESPONSE");
                                .setAddress("172.14.14.5").setPortValue(8888))))
        .isEqualTo(
  }
  @Test
    assertThat(res.getErrorDetail())
            .setFilterChainMatch(FilterChainMatch.getDefaultInstance())
    originalEnableUseSystemRootCerts = XdsClusterResource.enableSystemRootCerts;
import io.envoyproxy.envoy.extensions.load_balancing_policies.client_side_weighted_round_robin.v3.ClientSideWeightedRoundRobin;
        .setType(DiscoveryType.EDS)
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
        .setName("cluster-foo.googleapis.com")
  }
        .build();
                .addHeaders(
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPath(""))
  }
        .setCombinedValidationContext(
                .setServiceName("service-foo.googleapis.com"))
  public void parseServerSideListener_nonUniqueFilterChainMatch_sameFilter()
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(update.lbPolicyConfig());
        .build();
import io.grpc.internal.JsonUtil;
  }
    Filter filter2 = buildHttpConnectionManagerFilter(
        LoadBalancerRegistry.getDefaultRegistry());
                HttpFilter.newBuilder().setName("envoy.filter.foo").setIsOptional(true))
        .isNull();
    io.envoyproxy.envoy.config.route.v3.RouteMatch proto =
import io.grpc.xds.ClusterSpecifierPlugin.NamedPluginConfig;
    }
                        .setSystemRootCerts(
        .setCombinedValidationContext(
    Any typedFilterMetadata = Any.newBuilder()
                        RBAC.newBuilder()
        Any.pack(io.envoyproxy.envoy.config.route.v3.FilterConfig.newBuilder()
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
      throws ResourceInvalidException, InvalidProtocolBufferException {
    Filter filter =
                          .setWeight(UInt32Value.newBuilder().setValue(70))))
                    SocketAddress.newBuilder()
           ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
    Filter filter1 = buildHttpConnectionManagerFilter(
            .setAddress("192.168.1.1")
    Cluster cluster = Cluster.newBuilder()

    assertThat(e).hasMessageThat()
  public void validateCommonTlsContext_tlsCertificateProviderInstance_absentInBootstrapFile()
            .build();
    StructOrError<PathMatcher> struct = XdsRouteConfigureResource.parsePathMatcher(proto);
                    ConfigSource.newBuilder()
                                        .build())
                            .setNumerator(30)
  public void parseCluster_ringHashLbPolicy_defaultLbConfig() throws ResourceInvalidException {
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
        "tls_certificate_provider_instance is required in downstream-tls-context");
        .setRetryOn("cancelled,unsupported-foo");
            .build();
        .setType(DiscoveryType.EDS)
  public void validateCommonTlsContext_combinedValContextDfltValContextRequireSignedCertTimestamp()
                      .addAdditionalAddresses(Endpoint.AdditionalAddress.newBuilder()
                                            .setRegex("grpc.*"))
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
                RouteMatch.create(PathMatcher.fromPath("/service/method", false),
    Metadata metadata = Metadata.newBuilder()
import io.envoyproxy.envoy.config.cluster.v3.Cluster.DiscoveryType;
                .setServiceName("service-foo.googleapis.com"))
      assertThat(struct.getErrorDetail()).isNull();
      }
            return "type.googleapis.com/test.Type";
    } finally {
        .setTypedConfig(Any.pack(
            true /* does not matter */, getXdsResourceTypeArgs(true)));
            .setPath("/service/method")
    Listener listener =
                            .build())
            "key1", "value1",
    assertThat(struct.getStruct().cluster()).isEqualTo("cluster-foo");
                    .setMaxStreamDuration(Durations.fromMillis(20L)))

            .setRds(Rds.newBuilder()

      ServerInfo.create("lrs.googleapis.com", InsecureChannelCredentials.create());
      StructOrError<RouteAction> struct =
  @Test

            .setIsOptional(false)
            .setFilterChainMatch(FilterChainMatch.getDefaultInstance())

import io.grpc.xds.VirtualHost.Route.RouteAction.HashPolicy;
                    .addClusterSpecifierPlugins(

            hcm, filterRegistry,
      public String[] typeUrls() {
    assertThat(e).hasMessageThat().isEqualTo("common-tls-context with tls_params is not supported");
  }
        .setMetadata(metadata)

        proto, filterRegistry, ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            .setMatch(
  @Test
  }
            .build();
    assertThat(struct.getStruct().timeoutNano()).isEqualTo(TimeUnit.SECONDS.toNanos(5L));
 * you may not use this file except in compliance with the License.
    assertThat(result.errorUtilizationPenalty).isEqualTo(1.75F);

                FractionMatcher.create(30, 100)));
                        .setName("cluster-bar")
        .setValue(Struct.newBuilder())
    public Message getConfig() {
        RBACPerRoute.newBuilder()
                    ConfigSource.newBuilder().setAds(AggregatedConfigSource.getDefaultInstance()))
                .setDefaultValidationContext(
            .setRetryPolicy(builder.build())
                .setConfigSource(
                .setMaxInterval(Durations.fromMillis(600)))
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
  @Test
    io.envoyproxy.envoy.config.route.v3.Route proto =
                .build())
                          .newBuilder()
            .setExtension(

      StructOrError<RouteAction> struct =

            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))  // locality weight
    assertThat(lbConfig.getPolicyName()).isEqualTo("ring_hash_experimental");
    assertThat(e).hasMessageThat().isEqualTo(
      }
    TypedExtensionConfig typedExtensionConfig2 = TypedExtensionConfig.newBuilder()
  @Test
                    .setCustomValidatorConfig(TypedExtensionConfig.getDefaultInstance())))
    assertThat(result.blackoutPeriodNanos).isEqualTo(17_000_000_000L);
    assertThat(parsedConfigs.get("envoy.auth")).isInstanceOf(RbacConfig.class);
        .addTlsCertificateSdsSecretConfigs(SdsSecretConfig.getDefaultInstance())
    int port = 8888;
                                    "allow-all",
  public void percentEncodePath()  {
                            .newBuilder()
      public String[] typeUrls() {
            com.github.udpa.udpa.type.v1.TypedStruct.newBuilder()
    assertThat(struct.getStruct().cluster()).isNull();
  public void parseServerSideListener_uniqueFilterChainMatch() throws ResourceInvalidException {
            .build()));
                        .build()))
        .isEqualTo(traditionalResource);
            "HttpFilter [unsupported.filter]"

        .build();
  @Test
      throws ResourceInvalidException {
   *  Tests compliance with RFC 3986 section 3.3


  public void validateCommonTlsContext_combinedValidationContextSystemRootCerts()
    StructOrError<LocalityLbEndpoints> struct = XdsEndpointResource.parseLocalityLbEndpoints(proto);
                        .setDelay(
    assertThat(e).hasMessageThat()
            + "typed_config type unsupported-type-url");
    assertThat(config.getErrorDetail()).isEqualTo(
    ImmutableMap<String, Object> expectedParsedMetadata = ImmutableMap.of(
    assertThat(e).hasMessageThat()

        .setCombinedValidationContext(
        };
            com.github.udpa.udpa.type.v1.TypedStruct.newBuilder()
        .isEqualTo(traditionalResource);
        .isEqualTo("Listener listener1 cannot have use_original_dst set to true");
        true /* does not matter */, getXdsResourceTypeArgs(true));
  @Test
            .setFilterChainMatch(filterChainMatch1)
    assertThat(propagationConfig.shouldPropagateNamedMetric("bar")).isFalse();
        .build();
                            .setWeight(UInt32Value.newBuilder().setValue(0)))
                TypedExtensionConfig.newBuilder()
            XdsClusterResource.validateCommonTlsContext(commonTlsContext, null, false));
    RouteLookupClusterSpecifier specifier2 =
                .setMaxInterval(Durations.fromMillis(600)))
                        .setWeight(UInt32Value.newBuilder().setValue(70))))
                    .setName("http-filter-foo")
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
                            TypedExtensionConfig.newBuilder()
      validateCommonTlsContext_combinedValidationContextSystemRootCerts_envVarNotSet_throws() {

        .setValidationContext(
                    .setExactMatch("PUT"))
        PathMatcher.fromPath("/service/method", false));
    RouteLookupConfig routeLookupConfig = RouteLookupConfig.newBuilder()
        io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
                .setSocketAddress(
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    XdsClusterResource.enableSystemRootCerts = false;

            hcm, filterRegistry,

    UpstreamTlsContext upstreamTlsContext = UpstreamTlsContext.getDefaultInstance();
    XdsRouteConfigureResource.enableRouteLookup = true;
    assertThat(e).hasMessageThat()
    }
                io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
import io.envoyproxy.envoy.config.core.v3.TransportSocket;
    assertThat(struct.getStruct().weightedClusters()).containsExactly(
    // Unknown optional plugin, and a route to it.
        .build();
            .setPrefixMatch("service-foo")
    assertThat(e).hasMessageThat()
                            .build())
    filterRegistry.register(FAULT_FILTER_PROVIDER);
    HttpFilter httpFilter = HttpFilter.newBuilder()
                  .setTypeUrl("test-url")

  public void parseHttpFilter_typedStructMigration() {
                .addNames(Name.newBuilder().setService("service2"))
            .addHttpFilters(
        .setMetadata(metadata)
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
                    ConfigSource.newBuilder()
  public void parseHeaderMatcher_withPrefixMatch() {
                        .setTypedExtensionConfig(
    assertThat(struct.getStruct().autoHostRewrite()).isFalse();
                        .setName("virtual-host-1")
import com.google.protobuf.StringValue;
        .isEqualTo("Listener listener1 cannot have listener_filters");
            .build();
  @Test
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
  }
        HttpFilter.newBuilder().setName("http-filter-2").setTypedConfig(
            .addFilters(filter1)
    assertThat(struct.getErrorDetail()).isNull();
            XdsRouteConfigureResource.parseClusterSpecifierPlugin(pluginProto, registry));
      assertThat(struct.getErrorDetail()).isNull();
  }
  }
            .setName("cluster-foo")
            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            .build();
        XdsClusterResource.validateCommonTlsContext(commonTlsContext, ImmutableSet.of(""), false));
                            .newBuilder()
            .addAllSourcePorts(Arrays.asList(80, 8080))
import io.grpc.xds.VirtualHost.Route.RouteMatch;
  public void parseRouteAction_custerSpecifierNotSet() {

            .setCluster("cluster-foo")
    FilterChain filterChain1 =
                .setServiceName("service-foo.googleapis.com"))
            XdsListenerResource.parseFilterChain(
    assertThat(e).hasMessageThat().isEqualTo(
    Struct rawStruct0 = Struct.newBuilder()
                + "(type.googleapis.com/google.protobuf.StringValue) is required but unsupported");
  @Test
                    .setName("authority")
  }
  @Test
    StructOrError<HeaderMatcher> struct7 = XdsRouteConfigureResource.parseHeaderMatcher(proto);
            .setValidationContext(CertificateValidationContext.getDefaultInstance())
    @SuppressWarnings("deprecation")
        .setTypedConfig(Any.pack(specifier))
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
  }
            .setAutoHostRewrite(BoolValue.of(true))
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true)))
                            .setRouteConfigName("route-config.googleapis.com")
        .setNumRetries(UInt32Value.of(3))
    // Verify that the only route left is the one with the registered RLS plugin `rls-plugin-1`,
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
    } catch (ResourceInvalidException ex) {
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    // base_interval > max_interval > 1ms
                .setTypeUrl("test-url")
    XdsRouteConfigureResource.enableRouteLookup = true;
            .build();
            .setMaxStreamDuration(
        .build();
        LoadBalancingPolicy.newBuilder().addPolicies(
            .setName("listener1")
import io.envoyproxy.envoy.config.core.v3.Locality;
    // RLS Plugin, and a route to it.
    Audience audience = Audience.newBuilder()
            XdsListenerResource.parseHttpConnectionManager(
        .build();
            100, 1, ImmutableMap.of()));
  }
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
                .setBaseInterval(Durations.fromMillis(500))
    assertThat(e).hasMessageThat()
    assertThat(namedPluginConfig.config()).isInstanceOf(RlsPluginConfig.class);
        .setEdsClusterConfig(

import static io.grpc.xds.XdsEndpointResource.GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS;
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
      io.envoyproxy.envoy.config.route.v3.RouteAction proto =
        FilterChainMatch.newBuilder()
            .setMaxStreamDuration(
                .setBaseInterval(Durations.fromMillis(500))
            .addHeaders(
        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of("name1", "name2"), true);
                        QueryParameter.newBuilder().setName("param"))) // unsupported
    assertThat(struct7.getErrorDetail()).isNull();
import io.grpc.lookup.v1.RouteLookupClusterSpecifier;
        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
                .setTypeUrl("test-url")
        "envoy.fault",
        "HttpConnectionManager contains invalid RDS: must specify ADS or self ConfigSource");
            .setName("filter-chain-2")
                            SocketAddress.newBuilder()
  public void parseHeaderMatcher_malformedRegExPattern() {
                PathMatcher.fromPrefix("", false),
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
import io.envoyproxy.envoy.type.matcher.v3.RegexMatchAndSubstitute;

  }

        .setTlsCertificateProviderInstance(

                  .setEndpoint(Endpoint.newBuilder()
        .setEdsClusterConfig(
            .addHttpFilters(


        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
                  .setValue(rawStruct1)
            HeaderMatcher.forString("authority", Matchers.StringMatcher
  }
    assertThat(struct3.getErrorDetail()).isNull();
        .putFields("name", Value.newBuilder().setStringValue("default").build())
            .setName("listener1")
        .setCacheSizeBytes(5000)
  @Test
                CidrRange.newBuilder().setAddressPrefix("10.0.0.0").setPrefixLen(UInt32Value.of(8))
                      .addClusters(WeightedCluster.ClusterWeight
    io.envoyproxy.envoy.config.route.v3.Route route =
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
    ImmutableMap<String, Object> expectedParsedMetadata = ImmutableMap.of(
            .setSafeRegexMatch(RegexMatcher.newBuilder().setRegex("["))
        HttpFilter.newBuilder().setName("http-filter-2").setTypedConfig(

    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
            .build();
            .setIsOptional(false)
        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of("name1", "name2"), false);
    io.grpc.xds.HttpConnectionManager parsedHcm = XdsListenerResource.parseHttpConnectionManager(
      fail("Expected exception");

        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of("cert1", "root1"), true);
        "verify_certificate_hash in default_validation_context is not supported");
    assertThat(propagationConfig).isNotNull();
        .setRetryPolicy(builder)
  @Test
    assertThat(struct.getErrorDetail()).isNull();
    builder = RetryPolicy.newBuilder()
    assertThat(struct.getStruct()).isNull();
    assertThat(policies.get(1).isTerminal()).isFalse();
    assertThat(update.parsedMetadata()).isEqualTo(expectedParsedMetadata);
        httpFilter, filterRegistry, true /* isForClient */).getStruct();
    StructOrError<HeaderMatcher> struct5 = XdsRouteConfigureResource.parseHeaderMatcher(proto);
            .build();
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
    HttpFilter httpFilter =
  }
    // 1ms > max_interval > base_interval
                        WeightedCluster.ClusterWeight
            .build();
        HeaderMatcher.forPrefix("authority", "service-foo", false));
        Any.pack(httpFault),
                            .build())))

                    .build())
  public void validateCommonTlsContext_combinedValContextWithDefaultValContextVerifyCertSpki()
        return ConfigOrError.fromConfig(new SimpleFilterConfig(rawProtoMessage));
    assertThat(e).hasMessageThat()
            .setMatch(
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
    builder = RetryPolicy.newBuilder()
        .setName("cluster-foo.googleapis.com")
    assertThat(struct4.getErrorDetail()).isNull();
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPath(""))

        LocalityLbEndpoints.create(
            .setName("authority")
        io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
    builder.setRetryBackOff(
        .isEqualTo("A terminal HttpFilter must be the last filter: terminal");
            .build();
            .setDirectResponse(DirectResponseAction.getDefaultInstance())
    assertThat(res.getStruct()).isNull();
                    .setCrl(DataSource.getDefaultInstance())))
    ClusterSpecifierPluginRegistry registry = ClusterSpecifierPluginRegistry.newRegistry();
        .build();
  @Test
          ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
      throws ResourceInvalidException {
    io.envoyproxy.envoy.config.route.v3.RouteMatch proto =
  }
                .addHeaders(
                    .setTypedConfig(Any.pack(StringValue.of("unregistered")))
        .setEdsClusterConfig(
                Arrays.asList(
    ClusterSpecifierPluginRegistry registry = ClusterSpecifierPluginRegistry.newRegistry();
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
                        .setName("cluster-bar")
                CidrRange.newBuilder().setAddressPrefix("192.168.0.0")
    );
        "ca_certificate_provider_instance or system_root_certs is required "
        .setName("cluster-foo.googleapis.com")

import io.envoyproxy.envoy.config.rbac.v3.Permission;
import io.envoyproxy.envoy.config.rbac.v3.RBAC.Action;
        LocalityLbEndpoints.create(
        .build();
import io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.ConnectionProperties;
          .setTypedConfig(failingAny)
            ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
            CertificateValidationContext.newBuilder()
    FilterChain filterChain0 =
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
            .setRds(Rds.newBuilder()
  @SuppressWarnings("deprecation")
          XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
        "require_signed_certificate_timestamp in default_validation_context is not "
    TypedExtensionConfig typedExtensionConfig = TypedExtensionConfig.newBuilder()
    assertThat(retryPolicy.perAttemptRecvTimeout()).isEqualTo(null);
                    .setPrefixLen(UInt32Value.of(16)).build()))
    StructOrError<RouteAction> struct =
  }
    XdsListenerResource.parseServerSideListener(
  public void validateCommonTlsContext_tlsNewCertificateProviderInstance()
                        .setWeight(UInt32Value.newBuilder().setValue(70))))
    static final class Provider implements io.grpc.xds.Filter.Provider {
            .build();

                    ConfigSource.newBuilder().setAds(AggregatedConfigSource.getDefaultInstance()))
                .setEdsConfig(
            .setName("route-blade")

    Metadata metadata = Metadata.newBuilder()
        return new TestFilter();
        .isEqualTo("Listener listener1 with invalid traffic direction: OUTBOUND");
  public void parseLocalityLbEndpoints_withHealthyEndpoints() throws ResourceInvalidException {
    assertThat(struct.getErrorDetail()).isEqualTo("Sum of cluster weights should be above 0.");
    assertThat(((SimpleFilterConfig)config).getConfig()).isEqualTo(rawStruct);

        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
import com.google.protobuf.Struct;
                    .addHttpFilters(

        .build();
            .build();
            EdsClusterConfig.newBuilder()

                .setBaseInterval(Durations.fromMillis(500))
  }
        proto, filterRegistry, ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
      assertThat(e).hasMessageThat()
    XdsClusterResource
            .build();
        .setRequireSni(BoolValue.of(true))
                    .build()))
        "unsupported.filter",
                    .setCluster("cluster-foo"))
    XdsRouteConfigureResource.enableRouteLookup = originalEnableRouteLookup;
            XdsListenerResource.parseServerSideListener(

import org.junit.runner.RunWith;
    }

            .build();
                            .build())))
        cluster, null, LRS_SERVER_INFO,

    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
            + "supported");

  public void parseCluster_leastRequestLbPolicy_defaultLbConfig() throws ResourceInvalidException {
  public void parseHttpConnectionManager_xffNumTrustedHopsUnsupported()
    assertThat(struct.getStruct()).isEqualTo(
    Listener listener =
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
                        .build()
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBACPerRoute;
        io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
                                    Policy.newBuilder()
    assertThat(XdsRouteConfigureResource.parseRoute(
    builder.setRetryBackOff(RetryBackOff.newBuilder().setBaseInterval(Durations.fromMillis(500)));
    assertThat(e).hasMessageThat()
    FilterChain filterChain2 =
      assertThat(struct.getStruct().autoHostRewrite()).isTrue();
        .setTypedConfig(
            .setRoute(io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    StructOrError<HeaderMatcher> struct6 = XdsRouteConfigureResource.parseHeaderMatcher(proto);

            .setCluster("cluster-foo")
    assertThat(retryPolicy.initialBackoff()).isEqualTo(Durations.fromMillis(500));
    RouteLookupConfig routeLookupConfig = RouteLookupConfig.newBuilder()
        .parseClusterSpecifierPlugin(pluginProto, registry);
                        .build())
    io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =
import io.grpc.xds.MetadataRegistry.MetadataValueParser;
            .addAllFilterChains(Arrays.asList(filterChain1, filterChain2))
  public void parseFilterChain_noName() throws ResourceInvalidException {
    io.envoyproxy.envoy.config.route.v3.Route rlsRoute =
  @Test
        listener, null, filterRegistry, null, getXdsResourceTypeArgs(true));
                    Any.pack(Router.newBuilder().build())).setIsOptional(true))
  }
            true /* does not matter */, getXdsResourceTypeArgs(true)));
    assertThat(ex.getMessage()).contains("example.com");
                    .build(),
        .setCombinedValidationContext(
    // while the route with unregistered optional `optional-plugin-`1 has been skipped.

    Metadata metadata = Metadata.newBuilder()
                    .setInvertMatch(false)
    res = XdsRouteConfigureResource.parseRoute(
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
      StructOrError<RouteAction> struct =

  @Test
  }
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
        .setEdsClusterConfig(
            .setName("listener1")
        .parseClusterSpecifierPlugin(pluginProto, registry);
            .addFilters(buildHttpConnectionManagerFilter(
            RouteMatch.create(
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()

    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
                        .build()
                        .setAds(AggregatedConfigSource.getDefaultInstance()))
  @Test
        .isEqualTo(expectedParsedMetadata.get("FILTER_METADATA"));
        io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPrefix("/").build();
                            .setServiceName("service-foo.googleapis.com"))
  private static Filter buildHttpConnectionManagerFilter(HttpFilter... httpFilters) {
        "Cluster cluster-foo.googleapis.com: transport-socket-matches not supported.");
            .setName("envoy.fault")
  }
                    .build()))
                                        .addPermissions(Permission.newBuilder().setAny(true))
    io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto =
    RouteLookupClusterSpecifier specifier1 =
            GrpcKeyBuilder.newBuilder()
                   .build())
    BackendMetricPropagation propagationConfig = update.backendMetricPropagation();

    assertThat(XdsClient.percentEncodePath(unreserved)).isEqualTo(unreserved);
            RetryBackOff.newBuilder()
          new InetSocketAddress(v4Address, port), new InetSocketAddress(v6Address, port));

                        .setTypedConfig(
        "HttpFilter [envoy.auth](" + RbacFilter.TYPE_URL + ") is required but "
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
                        .setSocketAddress(
    VirtualHost virtualHost = Iterables.getOnlyElement(parsedHcm.virtualHosts());
  }
            .setFilterChainMatch(
            .setIsOptional(true)
    io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto =
        .setLbPolicy(LbPolicy.LEAST_REQUEST)
          .validateCommonTlsContext(commonTlsContext, ImmutableSet.of(), false);

            .build();
        .setLookupServiceTimeout(Durations.fromMillis(1234))

  @Test
    assertThat(struct.getStruct()).isEqualTo(
        Code.CANCELLED, Code.DEADLINE_EXCEEDED, Code.INTERNAL, Code.RESOURCE_EXHAUSTED,
        .setMetadata(metadata)
        XdsClusterResource.getInstance().typeUrl())).isFalse();
        RetryBackOff.newBuilder()
        .build();

    RouteLookupConfig routeLookupConfig = RouteLookupConfig.newBuilder()
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
          .build();
  }
  }
            .setName("listener1")
        .build();
  @Test

                            .build())
            .setIsOptional(false).setConfig(Any.pack(StringValue.of("string value")))
 *
            + "without typed_config");
  @Test
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
            .setName("authority")
        .setPerTryTimeout(Durations.fromMillis(300)); // Not supporting per_try_timeout yet.

                        .setAbort(
        Listener.newBuilder()
            GrpcKeyBuilder.newBuilder()
  public void parseClusterSpecifierPlugin_brokenPlugin_optional() {
            .setName("route-blade")
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
  @Test
  public void parseHttpFilter_unsupportedButOptional() {
            XdsListenerResource.parseServerSideListener(
    HttpFilter httpFilterNewTypeStruct = HttpFilter.newBuilder()
            HttpConnectionManager.newBuilder()
  public void parseLocalityLbEndpoints_invalidPriority() throws ResourceInvalidException {
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
    assertThat(res.getStruct()).isNull();
                .setTypeUrl("test-url")
                io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.newBuilder()
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
    assertThat(XdsClient.percentEncodePath(ipv6)).isEqualTo("%5B::1%5D:8080");
    HttpFilter httpFilter = HttpFilter.newBuilder()
    assertThat(e).hasMessageThat()

            return "typedMetadataValue";
          throws ResourceInvalidException {
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
        "AUDIENCE_METADATA", "https://example.com",
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
  }
            .build();
        new WeightedRoundRobinLoadBalancerProvider().parseLoadBalancingPolicyConfig(
  public void validateDownstreamTlsContext_hasOcspStaplePolicy() throws ResourceInvalidException {
  public void tearDown() {
    }
    assertThat(struct.getStruct()).isNotNull();

            "key1", "value1",
                .setEdsConfig(

    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
            .build();
  public void validateCommonTlsContext_tlsParams() {
            .build();
            XdsListenerResource.parseFilterChain(
        .putFields("key1", Value.newBuilder().setStringValue("value1").build())
 */
  @Test
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("least_request_experimental");

            .build();

        .setTypeUrl("type.googleapis.com/google.protobuf.Empty")
                    .addHttpFilters(
                HttpFilter.newBuilder()
  public void parseHttpConnectionManager_clusterSpecifierPlugin() throws Exception {
    public SimpleFilterConfig(Message rawProtoMessage) {
        Listener.newBuilder()
                        .build()))
                    HeaderMatcher.forExactValue(":method", "PUT", false)),
        .setCluster("cluster-foo")
                    .setName(":method")
        "verify_certificate_spki in default_validation_context is not supported");
    HttpConnectionManager hcm =
                        Any.pack(Router.newBuilder().build())).setIsOptional(true))
    );
            .setName("filter-chain-1")
import io.grpc.xds.XdsClusterResource.CdsUpdate;
            .build();

  @Test
        .putTypedFilterMetadata("key1", typedFilterMetadata)
    System.setProperty(GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE, "true");
  }
          "ca_certificate_provider_instance or system_root_certs is required in "
        HttpFilter.newBuilder().setName("http-filter-foo").setIsOptional(true).build());

    assertThat(struct.getErrorDetail()).isNull();
    io.envoyproxy.envoy.config.route.v3.RouteAction proto =
          LocalityLbEndpoints.create(

  public void parseHttpConnectionManager_optionalPlugin() throws ResourceInvalidException {
                                .setHttpStatus(300)
            .setEdsClusterConfig(
        .build();
      XdsRouteConfigureResource.enableRouteLookup = true;
                .setClusterSpecifierPlugin("rls-plugin-1"))
    assertThat(e).hasMessageThat().isEqualTo(
              + " upstream-tls-context");
        "ca_certificate_provider_instance name 'bad-name' not defined in the bootstrap file.");
        .setNumRetries(UInt32Value.of(3))
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
  @Test

        .getErrorDetail()).isEqualTo(
                20, true, "", ImmutableMap.of())),
    assertThat(e).hasMessageThat().isEqualTo("tls_certificate_provider_instance is unset");
            .setTrafficDirection(TrafficDirection.INBOUND)
    retryPolicy = struct.getStruct().retryPolicy();
  public void parseRouteAction_withTimeoutUnset() {
  public void parseLocalityLbEndpoints_withUnHealthyEndpoints() throws ResourceInvalidException {
  }

            .setName("filter-chain-2")

        cluster, null, LRS_SERVER_INFO, LoadBalancerRegistry.getDefaultRegistry());
        .build();



        hcm, filterRegistry,
        .build();
                io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
  public void parseServerSideListener_invalidTrafficDirection() throws ResourceInvalidException {
      throw new RuntimeException(e);
          ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
        .setType(DiscoveryType.EDS)
    assertThat(struct.getErrorDetail()).isNull();
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
    Map<String, FilterConfig> parsedConfigs =
  @Test
            true /* does not matter */, getXdsResourceTypeArgs(true)));
        LoadBalancerRegistry.getDefaultRegistry());
        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
                WeightedCluster.newBuilder()
    Filter filter2 = buildHttpConnectionManagerFilter(
            .build();
              .setIsOptional(true)
  }
                    .addClusterSpecifierPlugins(
            .build();
    assertThat(struct.getStruct().retryPolicy().retryableStatusCodes())
            + "unsupported for server");
        io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
            XdsListenerResource.parseHttpConnectionManager(
                                    FractionalPercent.newBuilder()
    assertThat(struct.getStruct())
            .build();
  }
                    .build();

                    .addMatchSubjectAltNames(StringMatcher.newBuilder().setExact("foo.com").build())
  @Test
  public void validateCommonTlsContext_tlsCertificateProviderInstance_isRequiredForServer()
    }
            .setSafeRegex(RegexMatcher.newBuilder().setRegex("."))
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
      fail("Expected exception");
  @Test
    try {

  }
    StructOrError<PathMatcher> struct = XdsRouteConfigureResource.parsePathMatcher(proto);
  @SuppressWarnings("deprecation")
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
  public void validateUpstreamTlsContext_noCommonTlsContext() throws ResourceInvalidException {
        XdsListenerResource.parseHttpFilter(httpFilter, filterRegistry, false /* isForClient */);
        .setCluster("cluster-foo")
    Any audienceMetadata = Any.newBuilder()
  }
                            CertificateValidationContext.SystemRootCerts.newBuilder().build())
    FilterChain filterChain =
  }
          @Override
            .build();
      assertThat(struct.getStruct()).isEqualTo(
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
            .build();
        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
            .build();
            XdsListenerResource.parseHttpConnectionManager(
    Struct filterMetadata = Struct.newBuilder()

            proto, filterRegistry, ImmutableMap.of(), ImmutableSet.of(),
import static org.junit.Assert.assertThrows;

                        .setRules(
        "xdstp:///envoy.config.route.v3.RouteConfiguration/id/route1?a=1&b=1";
    XdsClusterResource
    // base_interval < 0
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(update.lbPolicyConfig());

            .build();
    XdsRouteConfigureResource.enableRouteLookup = true;
                .setEndpoint(Endpoint.newBuilder()
        .setName("rls-plugin-1")
import static io.envoyproxy.envoy.config.route.v3.RouteAction.ClusterSpecifierCase.CLUSTER_SPECIFIER_PLUGIN;
  }

            Any.pack(Router.newBuilder().build())).setIsOptional(true).build());

    assertThat(XdsClient.percentEncodePath(needBeEncoded)).isEqualTo("%3F%23%5B%5D");
        FilterChain.newBuilder()
            .setSourceType(FilterChainMatch.ConnectionSourceType.EXTERNAL)
            .build();
  @SuppressWarnings("deprecation")
  private XdsResourceType.Args getXdsResourceTypeArgs(boolean isTrustedServer) {
                    ConfigSource.newBuilder()
          ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
  public void validateCommonTlsContext_validationContextSystemRootCerts()
                    .setAddress(Address.newBuilder()
    String v6Address = "2001:db8::1";
              .build();
        .setLbPolicy(LbPolicy.ROUND_ROBIN)
                .addNames(Name.newBuilder().setService("service1"))
                WeightedCluster.newBuilder()
                .setRouteConfigName("rds-config-foo")
            .setPortValue(8080)
    Any failingAny = Any.newBuilder()
  }
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
    assertThat(e).hasMessageThat().isEqualTo(

            .setPriority(-1)

                .setTypedConfig(Any.pack(StringValue.of("unregistered"))))
                                .setAction(Action.ALLOW)
    MetadataRegistry metadataRegistry = MetadataRegistry.getInstance();
            .build();
  public void parseHeaderMatcher_withSafeRegExMatch() {


            .setName("optional-route-1")
    io.envoyproxy.envoy.config.route.v3.Route route =
          io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin.newBuilder()
                .addHeaders(
                                .setAddress("172.14.14.5").setPortValue(8888))))
    });
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher;
      public ConfigOrError<? extends PluginConfig> parsePlugin(Message rawProtoMessage) {
  @Test
        "match_subject_alt_names only allowed in upstream_tls_context");
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
                .setEdsConfig(
  public void parseLocalityLbEndpoints_withDualStackEndpoints() {
    DownstreamTlsContext downstreamTlsContext = DownstreamTlsContext.newBuilder()
  public void validateCommonTlsContext_combinedValidationContextDeprecatedCertProvider()
import io.grpc.xds.client.Bootstrapper.ServerInfo;

            .build();
                                    FractionalPercent.newBuilder()
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
      io.envoyproxy.envoy.config.route.v3.RouteAction proto =
  public void parseFilterChain_duplicateFilter() throws ResourceInvalidException {
    assertThat(e).hasMessageThat()
                .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.HEALTHY)

  public void validateCommonTlsContext_validationContextSdsSecretConfig() {
            .setExtension(TypedExtensionConfig.newBuilder()
package io.grpc.xds;
  @Test
    assertThat(propagationConfig.propagateCpuUtilization).isTrue();
        .setRetryPolicy(builder)
        PathMatcher.fromPrefix("/", false));
        io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
    assertThat(config.typeUrl()).isEqualTo(RouterFilter.TYPE_URL);
        .setEdsClusterConfig(
import io.grpc.xds.GcpAuthenticationFilter.AudienceMetadataParser.AudienceWrapper;
    assertThat(result.weightExpirationPeriodNanos).isEqualTo(180_000_000_000L);
    ClusterSpecifierPluginRegistry registry = ClusterSpecifierPluginRegistry.newRegistry();
        .build();
  public void parseFilterChain_noHcm() throws ResourceInvalidException {

            .setIsOptional(false)
import io.envoyproxy.envoy.config.rbac.v3.Principal;
        io.envoyproxy.envoy.config.route.v3.HeaderMatcher.newBuilder()
  }
            .addHttpFilters(
    assertThat(XdsClient.canonifyResourceName(traditionalResource))
        filterRoute, filterRegistry, ImmutableMap.of(), ImmutableSet.of(),
        .build();
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
                .setRegion("region-foo").setZone("zone-foo").setSubZone("subZone-foo"))
    Cluster cluster = Cluster.newBuilder()
    }
        .putTypedFilterMetadata("TYPED_FILTER_METADATA", typedFilterMetadata)
  public void parseOverrideRbacFilterConfig() {

        };
        .setRetryOn("cancelled");
  @Test
  @Test
import io.grpc.xds.Endpoints.LbEndpoint;
            GrpcKeyBuilder.newBuilder()
    @SuppressWarnings("deprecation")
                            FaultDelay.newBuilder()
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.getDefaultInstance())
        FilterChainMatch.newBuilder()
import io.grpc.xds.internal.Matchers;

                    .addClusterSpecifierPlugins(
                        .setSocketAddress(
    assertThat(XdsClient.percentEncodePath(ipv4)).isEqualTo(ipv4);
                .setSocketAddress(
                .setHealthStatus(io.envoyproxy.envoy.config.core.v3.HealthStatus.UNKNOWN)
        HttpFilter.newBuilder()
            .setCluster("cluster-foo")
    String traditionalResource = "cluster1.google.com";
    String originalDualStackProp =
    ImmutableMap<String, Object> expectedParsedMetadata = ImmutableMap.of(
  }
    io.envoyproxy.envoy.config.route.v3.Route optionalRoute =
        new MetadataValueParser() {
    assertThat(struct.getStruct()).isEqualTo(
            .build();
                                  SocketAddress.newBuilder()
            .setRds(Rds.newBuilder()
                .setServiceName("service-foo.googleapis.com"))
  public void parseFilterChain_unsupportedFilter() throws ResourceInvalidException {
    Cluster cluster2 = Cluster.newBuilder()
                            .setExtension(typedExtensionConfig)
    ResourceInvalidException e = assertThrows(ResourceInvalidException.class, () ->
        .setRetryPolicy(builder)
                    .setConnectionProperties(ConnectionProperties.newBuilder().setSourceIp(true))
    RetryPolicy.Builder builder = RetryPolicy.newBuilder()
  @Test
import com.google.common.collect.Iterables;
        io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints.newBuilder()
    assertThat(config).isInstanceOf(FaultConfig.class);

                    io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
                            .setExtension(typedExtensionConfig)
    RouteAction.RetryPolicy retryPolicy = struct.getStruct().retryPolicy();
  @SuppressWarnings("deprecation")
    Cluster cluster3 = Cluster.newBuilder()
            .build();
                "type.googleapis.com"))
  public void parseHttpConnectionManager_duplicateHttpFilters() throws ResourceInvalidException {
    }
            .build();
    assertThat(struct1.getErrorDetail()).isNull();
    StructOrError<RouteAction> struct =
            XdsListenerResource.parseHttpConnectionManager(
        .setCombinedValidationContext(

    RouteLookupConfig routeLookupConfig2 = RouteLookupConfig.newBuilder()

  public void parseHttpFilter_faultConfigForClient() {
                HttpFilter.newBuilder().setName("envoy.filter.foo").setIsOptional(true))
  }
  private boolean originalEnableUseSystemRootCerts;
        .putFields("key1", Value.newBuilder().setStringValue("filterMetadataValue").build())
        HttpFilter.newBuilder()
    FilterConfig config = XdsListenerResource.parseHttpFilter(
  @Test
      assertThat(struct.getStruct()).isNotNull();
        .build())).build();
            .addHttpFilters(
    private final Message message;

            .setUseOriginalDst(BoolValue.of(true))
                    .setIsOptional(true)
                RouteConfiguration.newBuilder()
    io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin pluginProto =
  public void processCluster_parsesAddressMetadata() throws Exception {
                .build())
    Struct filterMetadata = Struct.newBuilder()
  public void setUp() {
                ImmutableMap.<String, FilterConfig>of()));
    assertThat(XdsListenerResource.parseHttpFilter(httpFilter, filterRegistry, true)
                            .setExtension(typedExtensionConfig)
    originalEnableRouteLookup = XdsRouteConfigureResource.enableRouteLookup;
            CombinedCertificateValidationContext.newBuilder()
  public void parseRouteAction_withHashPolicies() {
 * Copyright 2021 The gRPC Authors
            CommonTlsContext.CertificateProviderInstance.newBuilder().setInstanceName("name1"))
        .validateCommonTlsContext(commonTlsContext, ImmutableSet.of("name1", "name2"), true);
            io.envoyproxy.envoy.config.route.v3.VirtualHost.newBuilder()
                + "for client");

        .build();
            true /* does not matter */, getXdsResourceTypeArgs(true)));

  @Test
  public void parseHeaderMatcher_withPresentMatch() {
import com.google.common.collect.ImmutableSet;
        .setCluster("cluster-foo")
                  .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))
    assertThat(struct.getErrorDetail()).isNull();
                    .setName("http-filter-bar")
  }
  public void parseClusterSpecifierPlugin_brokenPlugin() {
            EdsClusterConfig.newBuilder()
        cluster, null, LRS_SERVER_INFO,
        .isFalse();
    originalEnableLeastRequest = XdsClusterResource.enableLeastRequest;
  public void validateDownstreamTlsContext_hasRequireSni() throws ResourceInvalidException {

            .build();

      if (originalDualStackProp != null) {
  public void parseRoute_skipRouteWithUnsupportedAction() {
            CertificateProviderPluginInstance.newBuilder().setInstanceName("name1"))
                    .addVerifyCertificateSpki("foo")))
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
                .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(20)))  // endpoint weight
    try {
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
        .isEqualTo("HttpConnectionManager neither has inlined route_config nor RDS");
        .build();
        .isEqualTo(expectedCanonifiedName);
    ResourceInvalidException ex = assertThrows(

            .build();
        .build();
  }
                    .setAddress(Address.newBuilder()
        .setTlsCertificateProviderInstance(
        () -> XdsEndpointResource.parseLocalityLbEndpoints(proto));
    assertThat(struct.getStruct().autoHostRewrite()).isTrue();
    assertThat(e).hasMessageThat().isEqualTo(
        FilterChain.newBuilder()
          .setName("bad-plugin-1")
    assertThat(e).hasMessageThat()
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
                Any.pack(
    FilterChainMatch filterChainMatch2 =
        };
public class GrpcXdsClientImplDataTest {
                .setMaxInterval(Durations.fromMillis(600)))
            LoadBalancerRegistry.getDefaultRegistry());
import io.envoyproxy.envoy.config.core.v3.AggregatedConfigSource;
                                .build())
            Any.pack(Router.newBuilder().build())).setIsOptional(true).build());
        Listener.newBuilder()
                        .newBuilder()
        XdsRouteConfigureResource.getInstance().typeUrl())).isTrue();
                ImmutableMap.of("lookupService", "rls-cbt.googleapis.com"))), ImmutableSet.of(),
    assertThat(struct.getStruct().retryPolicy().retryableStatusCodes())
        .setValue(ByteString.copyFromUtf8("test"))
    CommonTlsContext commonTlsContext = CommonTlsContext.newBuilder()
import io.envoyproxy.envoy.config.route.v3.DirectResponseAction;
        .putFilterMetadata("FILTER_METADATA", filterMetadata)
                    .setPrefixLen(UInt32Value.of(16)).build()))
                            HttpFilter.newBuilder().setName("envoy.filter.foo").setIsOptional(true))
        return ConfigOrError.fromConfig(new TestPluginConfig());
        .setCommonTlsContext(commonTlsContext)
        Listener.newBuilder()
  }
    HttpConnectionManager hcm = HttpConnectionManager.newBuilder()
    assertThat(e).hasMessageThat().isEqualTo(
  @Test
        .setType(DiscoveryType.EDS)
            .build();
          }
  private static class TestFilter implements io.grpc.xds.Filter {
  }
import io.grpc.xds.RouteLookupServiceClusterSpecifierPlugin.RlsPluginConfig;
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy;

            assertThat(value.getValue().toStringUtf8()).isEqualTo("test");
        return "type.googleapis.com/google.protobuf.Empty";
import java.net.InetSocketAddress;
            .setTransportSocket(TransportSocket.getDefaultInstance())
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.SdsSecretConfig;

  public void parseRouteMatch_withHeaderMatcher() {
                    .setCaCertificateProviderInstance(
            .build();
        .setOcspStaplePolicy(DownstreamTlsContext.OcspStaplePolicy.STRICT_STAPLING)
        .containsExactly(Code.CANCELLED);
            .setAutoHostRewrite(BoolValue.of(true))
    assertThat(XdsRouteConfigureResource.parseOverrideFilterConfigs(configOverrides, filterRegistry)
    Cluster cluster = Cluster.newBuilder()
      public String typeUrl() {
        .build();
    Any failingAny = Any.newBuilder()
  @Test
                    .setTypedConfig(Any.pack(
        .setTypedConfig(Any.pack(specifier1))

    assertThat(e).hasMessageThat()
                TypedExtensionConfig.newBuilder()
        .build();
        .setCacheSizeBytes(5000)
  @Test
            filterChain, "filter-chain-foo", null, filterRegistry, null, null,
        .putFilterMetadata("FILTER_METADATA", filterMetadata)
                        .setAddress("172.14.14.5").setNamedPort("")))
  @Test
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
  }
            .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(100))  // locality weight
import io.grpc.xds.client.XdsResourceType;
    assertThat(struct.getErrorDetail()).isEqualTo("No base_interval specified in retry_backoff");
                                    Any.pack(WrrLocality.newBuilder()
            .addAllSourcePorts(Arrays.asList(443, 8080))
                .setEdsConfig(
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
            .setTrafficDirection(TrafficDirection.INBOUND)
            XdsListenerResource.parseFilterChain(
          }
    assertThat(policies.get(0).headerName()).isEqualTo("user-agent");



        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
  public void validateCommonTlsContext_validationContext() {
            + " use EDS over ADS or self ConfigSource");
      EquivalentAddressGroup expectedEag = new EquivalentAddressGroup(socketAddressList);
                HttpFilter.newBuilder()
          .validateCommonTlsContext(commonTlsContext, ImmutableSet.of(), false);
            .setMatch(io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder().setPrefix(""))
        "downstream-tls-context with ocsp_staple_policy value STRICT_STAPLING is not supported");
    }
        XdsRouteConfigureResource.parseRouteAction(proto, filterRegistry,
            .addLbEndpoints(io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint.newBuilder()
                    .setTypedConfig(Any.pack(Router.newBuilder().build()))
      throws ResourceInvalidException {
            .build();

        .setTypedConfig(Any.pack(specifier2))
    System.setProperty(GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE, "true");
                        .setSocketAddress(
  }
            hcm, filterRegistry,
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("weighted_round_robin");
                                .putPolicies(
            .addHttpFilters(
            .build();
        "cpu_utilization",
            "cancelled,deadline-exceeded,internal,resource-exhausted,unavailable");
  public void validateCommonTlsContext_validationContextSystemRootCerts_envVarNotSet_throws() {

    } catch (ResourceInvalidException e) {
  }

import com.google.protobuf.util.Durations;
            .setPrefix("")
import io.envoyproxy.envoy.config.core.v3.TrafficDirection;
            .setWeight(UInt32Value.newBuilder().setValue(30))
    assertThat(struct5.getStruct()).isEqualTo(
        .setNumRetries(UInt32Value.of(3))
        .build();
    assertThat(struct.getStruct().retryPolicy().retryableStatusCodes())
        .setPerTryTimeout(Durations.fromMillis(300))
  @SuppressWarnings("deprecation")
            EdsClusterConfig.newBuilder()
        .setCombinedValidationContext(
                        .build())
                          WeightedCluster.ClusterWeight
            .build();
        LoadBalancerRegistry.getDefaultRegistry());
    Filter filter1 = buildHttpConnectionManagerFilter(

      System.clearProperty(GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE);
                    .setRds(
    FilterChain filterChain0 =
                    .setPrefixLen(UInt32Value.of(16)).build()))
import java.util.Collections;
  }
                        CertificateProviderPluginInstance.getDefaultInstance())
    StructOrError<RouteAction> struct =
  public void parsePathMatcher_withSafeRegEx() {

        "ca_certificate_provider_instance or system_root_certs is required in "
        .isNull();

    assertThat(struct.getStruct().autoHostRewrite()).isTrue();
  @Test
    registry.register(new ClusterSpecifierPlugin() {
                                .build()))
        .setCluster("cluster-foo")
    filterRegistry.register(FAULT_FILTER_PROVIDER);
  }
            .setName("filter-chain-foo")
        .putFields("key1", Value.newBuilder().setStringValue("value1").build())
            .addFilters(buildHttpConnectionManagerFilter(
                    CertificateValidationContext.SystemRootCerts.newBuilder().build())
            RetryBackOff.newBuilder()
        .setTlsCertificateProviderInstance(
        "downstream-tls-context with require-sni is not supported");
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
                .setTypedConfig(Any.pack(StringValue.of("unregistered"))))
            .setName("unsupported")
            .build();
                          .setName("cluster-bar")
  public void parseLocalityLbEndpoints_onlyPermitIp() {
                                Policy.newBuilder()
    Map<String, Any> configOverrides = ImmutableMap.of(
            .build();
                                        .setNumerator(10)
    io.envoyproxy.envoy.type.matcher.v3.StringMatcher stringMatcherProto =
        XdsClusterResource.processCluster(cluster, null, LRS_SERVER_INFO,
            .setLocality(Locality.newBuilder()
        .setUrl("https://example.com")
        .setTypedConfig(Any.pack(http11ProxyUpstreamTransport))
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
        .setTypeUrl("type.googleapis.com/test.Type")
    DownstreamTlsContext downstreamTlsContext = DownstreamTlsContext.newBuilder()
                HttpFilter.newBuilder().setName("terminal").setTypedConfig(
            getXdsResourceTypeArgs(true)));
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
            .setRouteConfig(
                                .build())
      assertThat(e).hasMessageThat()
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpFilter;
            .setClusterSpecifierPlugin(CLUSTER_SPECIFIER_PLUGIN.name())

            .build();
        HttpConnectionManager.newBuilder()
        ImmutableMap.of(), ImmutableSet.of(), getXdsResourceTypeArgs(true));
        .setValue(ByteString.copyFromUtf8("fail"))
  }
    StructOrError<RouteAction> struct =
        .setPerTryTimeout(Durations.fromMillis(300))
    proto = io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
  @Test
  public void parseServerSideListener_noTrafficDirection() throws ResourceInvalidException {
