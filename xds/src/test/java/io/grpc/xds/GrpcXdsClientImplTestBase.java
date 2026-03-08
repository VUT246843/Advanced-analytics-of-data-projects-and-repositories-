  /**

    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
    if (hasErrorState) {
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
  }
   * @see <a

    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
      fakeClock.forwardTime(5, TimeUnit.SECONDS);
  private void verifyResourceMetadataRequested(XdsResourceType<?> type, String resourceName) {
        XdsResourceType<?> type, String resource, String versionInfo, String nonce, Node node) {
      } catch (Exception ex) {
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
import static org.mockito.Mockito.doAnswer;
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
    call.sendResponse(resourceType, resource, VERSION_1, "0000");
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
    // CDS -> {B, C} version 3

    lrsCall.verifyNextReportClusters(Collections.singletonList(new String[]{clusterName, null}));
      verify(ldsResourceWatcher, never()).onResourceChanged(argThat(
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2);
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate1.lbPolicyConfig());
    verify(ldsResourceWatcher, times(3)).onResourceChanged(any());
    // onResourceDoesNotExist must not be called.
        "LDS response Resource index 0 - can't decode Listener: ",
    assertThat(statusOrUpdate.hasValue()).isTrue();
    Message listener =
    // {A.1, B.1, C.1} -> ACK, version 1
    }
  }
    List<String> errorsV2 = ImmutableList.of("CDS response Cluster 'B' validation error: ");
    // Updated LDS response.
  public final MockitoRule mocks = MockitoJUnit.rule();
        }

  public void cdsResponseWithAggregateCluster() {
        rdsResourceWatcher);
    call.sendResponse(LDS, packedListener, VERSION_1, "0000");

            Any.pack(
      xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE,

            "envoy.transport_sockets.tls", null, null
    // {A} -> does not exit

    call.sendResponse(LDS, listener, VERSION_1, "0000");
        io.envoyproxy.envoy.config.route.v3.RouteAction.newBuilder()
  };
    verify(rdsResourceWatcher).onResourceChanged(argThat(
    xdsClient.watchXdsResource(
        100L);
      XdsResourceType<T> type, String name, ResourceWatcher<T> watcher, Executor executor) {
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
    assertThat(receivedStatus.getDescription()).contains(
    // Metadata of both clusters is stored.
            status -> status.getCode() == Status.Code.UNAVAILABLE
    Any clusterCircuitBreakers = Any.pack(
      DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        cdsResourceWatcher);
    call.sendResponse(LDS, resourcesV1.values().asList(), VERSION_1, "0000");
    /**
    // Management server becomes unreachable again. This is on a new stream, so error propagates.

    ScheduledTask ldsResourceTimeout =
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE + 1))));
        VERSION_2, TIME_INCREMENT * 2, errorsV2, true);
  }
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusters.get(1), VERSION_1, TIME_INCREMENT);
    inOrder.verify(cdsResourceWatcher, never()).onResourceChanged(any());
        "EDS response Resource index 1 - can't decode ClusterLoadAssignment: "));
    // Add another watcher.
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
        LDS, ldsResourceName, "", "0000", NODE,
    // Client sends an ACK LDS request.
    }
    InOrder inOrder = inOrder(ldsResourceWatcher);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    assertThat(edsUpdate.localityLbEndpointsMap)

    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
        ldsResourceWatcher);
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
    String resourceName = "cluster.googleapis.com";

   */
  // xDS control plane server info.
          channelForEmptyAuthority = cleanupRule.register(
    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/listener1/a?bar=2&foo=1";
    call.sendError(Status.DEADLINE_EXCEEDED.asException());
    verify(cdsResourceWatcher).onResourceChanged(argThat(
    verify(watcher1, times(2)).onResourceChanged(watcher1Captor.capture());
        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, "eds-cluster-foo.googleapis.com", "round_robin",
        true, false, true);
    assertThat(edsUpdate.clusterName).isEqualTo(EDS_RESOURCE);
        mf.buildEdsCluster(CDS_RESOURCE, null, "round_robin", null, null, false, null,
      // Restart the server
                    "xdstp:///envoy.config.listener.v3.Listener/%s",

    call.sendResponse(CDS, clusterRingHash, VERSION_1, "0000");
                AuthorityInfo.create(
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
      XdsResourceType<?> type, String resourceName, Any rawResource, String versionInfo,
    verify(cdsResourceWatcher, times(1)).onResourceChanged(argThat(StatusOr::hasValue));
        call = resourceDiscoveryCalls.poll(3, TimeUnit.SECONDS);
        TIME_INCREMENT);
        Node node) {
        fakeClock.getStopwatchSupplier(),
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
            ldsResourceWatcher);
  @Test
        ignoreResourceDeletion(), true, false, false);
/**
    call.sendResponse(RDS, routeConfigs, "5", "6764");
    if (!ignoreResourceDeletion()) {
        startResourceWatcher(XdsListenerResource.getInstance(), LISTENER_RESOURCE,
        "A", Any.pack(mf.buildClusterLoadAssignment("A", endpointsV1, dropOverloads)),
import com.google.common.util.concurrent.MoreExecutors;
    call.sendResponse(CDS, Collections.emptyList(), VERSION_2, "0001");
            mf.buildUpstreamTlsContext("cert-instance-name", "cert1"),
    client.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), cdsResourceName,
    verifyNoInteractions(ldsResourceWatcher);


import com.google.protobuf.Any;
    protected abstract Message buildRouteConfiguration(String name,
    call.sendError(Status.DEADLINE_EXCEEDED.asException());
        !statusOr.hasValue() && statusOr.getStatus().getDescription().equals(RDS_RESOURCE)));
            "envoy.transport_sockets.tls", mf.buildCircuitBreakers(50, -1), null));


        fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
        ldsResourceWatcher);
   * CDS response containing new UpstreamTlsContext for a cluster.
        cdsResourceWatcher);
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
  @Test
        cdsResourceWatcher);
    // Suppose we have an EDS subscription A.1
    }
  @Test
        "C", Any.pack(mf.buildRouteConfiguration("C", vhostsV1)));

  // Locality with 0 endpoints
    assertThat(statusOrUpdate.hasValue()).isTrue();
                        mf.buildOpaqueRoutes(2),
    Message filterChain = mf.buildFilterChain(
    // Next update is correct, and contains the cluster again.
      verifyResourceMetadataDoesNotExist(CDS, "A");
  }
    verify(cdsResourceWatcher, times(2)).onResourceChanged(cdsUpdateCaptor.capture());
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterDns, VERSION_1, TIME_INCREMENT);
      verify(ldsResourceWatcher, never()).onResourceChanged(argThat(
  @Test
        break;
      throws ResourceInvalidException {
      new LinkedBlockingDeque<>(1);
  @Test
    InOrder edsWatcherInOrder = inOrder(edsResourceWatcher);
    Message downstreamTlsContext = CommonTlsContextTestsUtil.buildTestDownstreamTlsContext(
        fakeClock.forwardTime(50, TimeUnit.SECONDS);
    verifySubscribedResourcesMetadataSizes(0, 3, 0, 0);
        TIME_INCREMENT);
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
      DiscoveryRpcCall unused = resourceDiscoveryCalls.take(); // clear this entry
    fakeClock.forwardNanos(20L);
import java.util.concurrent.Future;
                        WeightedCluster.ClusterWeight
    verifyResourceMetadataRequested(EDS, resource);
    List<Message> dropOverloads = ImmutableList.of(mf.buildDropOverload("lb", 200));
            .node(NODE)
    // Empty LDS response deletes the listener and fails RPCs.
    call.sendResponse(EDS, updatedClusterLoadAssignment, VERSION_2, "0001");
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);

  }
  /** Fake time provider increments time TIME_INCREMENT each call. */
    verifyResourceMetadataAcked(LDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT);
    ScheduledTask retryTask =
    assertThat(statusOrUpdate.hasValue()).isTrue();
    StatusOr<LdsUpdate> ldsStatusOr = ldsUpdateCaptor.getValue();
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
    String ldsResourceName = "xdstp:///envoy.config.listener.v3.Listener/listener1";
    call.sendResponse(EDS, testClusterLoadAssignment, VERSION_1, "0000");
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
            .certProviders(ImmutableMap.of())
  @Test
    // The response NACKed with errors indicating indices of the failed resources.
        type, resourceName, null, ResourceMetadataStatus.REQUESTED, "", 0, false);
  @Test
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterRingHash, VERSION_1, TIME_INCREMENT);
    verify(edsResourceWatcher, atLeastOnce()).onResourceChanged(edsUpdateCaptor.capture());

    ServerInfo xdsServerInfo = ServerInfo.create(serverUri, CHANNEL_CREDENTIALS,
    List<Any> listeners = ImmutableList.of(Any.pack(listener));
  @Test
        bootstrapInfo,
        throw new ResourceInvalidException("some bad input");
    call.verifyRequestNack(
    verifyResourceMetadataAcked(CDS, "C", resourcesV3.get("C"), VERSION_3, TIME_INCREMENT * 3);
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
            mf.buildLocalityLbEndpoints("region2", "zone2", "subzone2",
    ldsWatcherInOrder.verify(ldsResourceWatcher, timeout(1000)).onResourceChanged(
            mf.buildLocalityLbEndpoints("region2", "zone2", "subzone2",
    ScheduledTask timeoutTask =
    assertThat(lbConfig.getPolicyName()).isEqualTo("ring_hash_experimental");
  public void serverFailureMetricReport_forRetryAndBackoff() {
        TIME_INCREMENT * 2);
   */
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), resource, cdsWatcher);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    // Check metric data.
                    LbEndpoint.create("172.44.2.2", 8000, 3,
    String clusterName = "cluster-foo.googleapis.com";
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
    assertThat(statusOrUpdate.hasValue()).isTrue();
    // The outlier detection config in CdsUpdate should match what we get from xDS.
      sendResponse(type, ImmutableList.of(resource), versionInfo, nonce);
  private static final XdsResourceType<?> CDS = XdsClusterResource.getInstance();
        "C", Any.pack(mf.buildListenerWithApiListenerForRds("C", "C.1")));
                mf.buildLocalityLbEndpoints("region2", "zone2", "subzone2",
    StatusOr<RdsUpdate> capturedUpdate = rdsUpdateCaptor.getValue();

        rdsResourceWatcher);
    StatusOr<LdsUpdate> statusOrUpdate1 = ldsUpdateCaptor.getValue();
    verifyResourceMetadataAcked(CDS, resource, clusters.get(0), VERSION_2, TIME_INCREMENT * 3);
    FailurePercentageEjection failurePercentageEjection
    verifyNoMoreInteractions(rdsResourceWatcher);
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_2, "0001", NODE);
    verify(watcher2, times(2)).onResourceChanged(ldsUpdateCaptor.capture());
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
    Message hcmFilter = mf.buildHttpConnectionManagerFilter(
            ImmutableList.<Message>of()));

    StatusOr<RdsUpdate> statusOrUpdate1 = rdsUpdateCaptor.getValue();

        )),
        "A", Any.pack(mf.buildListenerWithApiListenerForRds("A", "A.2")),
        ArgumentCaptor.forClass(StatusOr.class);
    verifyNoMoreInteractions(rdsResourceWatcher);
          return command.toString().contains(RDS.toString());
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    assertThat(statusOrUpdate.hasValue()).isFalse();
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
            false, null, "envoy.transport_sockets.tls", null, null)));
        + "\'xdstp://authority.xds.com/envoy.config.cluster.v3.Cluster/cluster1\' "
    verifySubscribedResourcesMetadataSizes(0, 2, 0, 2);
    verifyServerFailureCount(2, 1, xdsServerInfo.target());
    SuccessRateEjection successRateEjection = outlierDetection.successRateEjection();
              .directExecutor()
  }
    // Now we switch to least request so the watcher should be notified.
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(),
    assertThat(channelForCustomAuthority).isNotNull();
  @Test
      // Check metric data.
            && statusOr.getStatus().getDescription().contains(EDS_RESOURCE)));
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    call.verifyRequest(EDS, EDS_RESOURCE, "", "", NODE);
    assertWithMessage(name + "failedUpdateTimeNanos").that(errorState.getFailedUpdateTimeNanos())
    protected boolean isFullStateOfTheWorld() {
    }
    // Failure count does NOT increase because the error was suppressed. It is still 2.
                    ImmutableList.of(Bootstrapper.ServerInfo.create(
                AuthorityInfo.create(
  private static final String EDS_RESOURCE = "cluster-load-assignment.googleapis.com";
    cdsWatcherInOrder.verify(cdsResourceWatcher).onResourceChanged(
    call.sendResponse(LDS, listeners, "0", "0000");
        "CDS response Resource index 0 - can't decode Cluster: ",

    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
  private static final Node NODE = Node.newBuilder().setId(NODE_ID).build();
    // Verify {C.1} stays in the previous version VERSION_1, no matter {C} is deleted or not.
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
  @Test
    // {B.1} -> version 1
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
  public void cdsResponseWithOutlierDetection() {

        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/listener1";
    client.shutdown();
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
  }
    assertThat(childConfigs.get(0).getRawConfigValue().get("choiceCount")).isEqualTo(3);
    verifyServerFailureCount(3, 1, xdsServerInfo.target());
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
    call.sendResponse(LDS, listeners, "0", "0000");
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());

  @SuppressWarnings("unchecked")
    lrsCall.verifyNextReportClusters(Collections.<String[]>emptyList()); // initial LRS request
            CertificateProviderInfo.create("file-watcher", ImmutableMap.<String, Object>of())))
        xdsClientMetricReporter);

    callback_ReportServerConnection();
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "A", rdsResourceWatcher);
        List<Message> virtualHostList);
        "google-sds-config-default", "ROOTCA", false);
        hcmFilter);
        ldsResourceWatcher);

    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    assertThat(statusOrUpdate.hasValue()).isTrue();
        CDS_RESOURCE, Any.pack(mf.buildEdsCluster(CDS_RESOURCE, "A.2", "round_robin", null,
  @Test
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
            .build());


                                "endpoint-host-name"), 1, 0)),
            .authorities(ImmutableMap.of(
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
    protected Message buildLocalityLbEndpoints(String region, String zone, String subZone,
      assertThat(subscribedTypeUrls.containsKey(type.typeUrl())).isTrue();
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    // Configure with round robin, the update should be sent to the watcher.
      verifyServerConnection(1, true, xdsServerInfo.target());
    assertThat(fakeClock.getPendingTasks(RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).hasSize(0);
    CyclicBarrier barrier = new CyclicBarrier(2);
    Assume.assumeTrue(ignoreResourceDeletion());
  public void sendToBadUrl() throws Exception {
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LISTENER_RESOURCE,
    // with a filter chain containing inlined RouteConfiguration.
    verify(cdsResourceWatcher, atLeastOnce()).onResourceChanged(any());
    call.sendResponse(CDS, roundRobinConfig, VERSION_2, "0002");
  }
    parsedFilterChain = Iterables.getOnlyElement(
    call.verifyRequest(RDS, RDS_RESOURCE, VERSION_1, "0000", NODE);
import com.google.common.collect.Iterables;
    assertThat(cdsUpdate.upstreamTlsContext()).isNull();
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
    verifyResourceMetadataAcked(CDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
  }
    verifyServerConnection(1, true, xdsServerInfo.target());
        ldsResourceWatcher2);
    call.verifyRequest(RDS, RDS_RESOURCE, "5", "", NODE);
  }
    testClusterRoundRobin =
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
            .setWeightedClusters(
            mf.buildLbEndpoint("192.168.0.1", 8080, "healthy", 2, "endpoint-host-name"), 1, 0);
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    protected abstract Message buildEdsCluster(String clusterName, @Nullable String edsServiceName,
    ResourceWatcher<EdsUpdate> watcher1 = mock(ResourceWatcher.class);
    call.sendResponse(LDS, Collections.<Any>emptyList(), VERSION_2, "0001");
    // Management server becomes unreachable.
  }
    verify(edsResourceWatcher).onResourceChanged(argThat(statusOr ->
  public void validateOutlierDetection_negativeMaxEjectionTime() throws ResourceInvalidException {
    List<Message> dropOverloads = ImmutableList.of();


    call.verifyNoMoreRequest();
    String timeoutResource = CDS_RESOURCE + "_timeout";
    // Failure count is now 3.

   */
    verifyResourceMetadataRequested(CDS, "A");
  }

        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
        ImmutableList.of(lbEndpointHealthy, lbEndpointEmpty, lbEndpointZeroWeight),
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();

    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    verifyResourceMetadataRequested(LDS, "C");
    List<Status> receivedStatuses = statusCaptor.getAllValues();
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
  public void streamClosedAfterSendingResponses() {
        VERSION_2, TIME_INCREMENT * 2, errorsV2, true);
            LocalityLbEndpoints.create(
    assertThat(fakeClock.getPendingTasks(EDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    // Client sends an ACK RDS request.
              .addService(adsService)
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_2, "0001", NODE);
    verifySubscribedResourcesMetadataSizes(0, 0, 2, 0);
    // Client sends an ACK LDS request.
    assertThat(statusOrUpdate.getValue().listener().filterChains()).hasSize(1);
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
  }
    protected abstract Message buildLocalityLbEndpoints(String region, String zone, String subZone,


    InOrder inOrder = inOrder(ldsResourceWatcher);

    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
        Collections.singletonList(mf.buildTerminalFilter()));

  public void rdsResourceFound() {
      return false;
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "A", ldsResourceWatcher);
   * is enabled.
  }
    assertThat(cdsUpdate.upstreamTlsContext()).isNull();
    xdsClient = new XdsClientImpl(
    verifyResourceMetadataRequested(RDS, "A");
            "region2", "zone2", "subzone2",
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    List<String> errorsV2 =
        Bootstrapper.BootstrapInfo.builder()
  }
    ResourceWatcher<EdsUpdate> watcher2 = mock(ResourceWatcher.class);
    verifyServerConnection(1, true, xdsServerInfo.target());
    call.verifyRequest(RDS, subscribedResourceNames, VERSION_1, "0000", NODE);

    verify(ldsResourceWatcher, times(2)).onResourceChanged(ldsUpdateCaptor.capture());
    call.sendResponse(EDS, clusterLoadAssignments, VERSION_1, "0000");
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);

  public void edsResponseErrorHandling_subscribedResourceInvalid() {
    fakeClock.forwardNanos(100L);
  /**
    barrier.await();
    String ldsResourceName =

    assertThat(ldsUpdate.listener()).isNull();
        xdsClientMetricReporter);
  @Rule
    verifyResourceMetadataDoesNotExist(LDS, LDS_RESOURCE);
    protected abstract Message buildDropOverload(String category, int dropPerMillion);


        Node node, VerificationMode verificationMode) {
        CDS.typeUrl());
  }
    call.verifyRequestNack(LDS, LISTENER_RESOURCE, "", "0000", NODE, ImmutableList.of(errorMsg));
    call.verifyRequestNack(EDS, EDS_RESOURCE, "", "0001", NODE, ImmutableList.of(
    assertThat(capturedUpdate.hasValue()).isFalse();
  @Test
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    verifyResourceMetadataAcked(RDS, "A.1", resourcesV11.get("A.1"), VERSION_1, TIME_INCREMENT * 2);
      verifyResourceMetadataDoesNotExist(LDS, "C");

        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
            null)));
        argThat(status -> status.getCode() == Code.UNAVAILABLE));
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));

    List<Any> routeConfigs = ImmutableList.of(
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
            .setName("route-blade")
        cleanupRule.register(InProcessChannelBuilder.forName(serverName).directExecutor().build());
    ArgumentCaptor<StatusOr<RdsUpdate>> watcher2Captor =
    XdsClusterResource.validateOutlierDetection(
    assertThat(fakeClock.getPendingTasks().iterator().next().toString().contains("RpcRetryTask"))
  public void wrappedCdsResource() {
import io.grpc.xds.client.XdsClient.ServerConnectionCallback;
    call.verifyRequestNack(LDS, LDS_RESOURCE, VERSION_1, "0001", NODE,
    call.sendResponse(CDS, clusterCircuitBreakers, VERSION_1, "0000");
    statusOrUpdate = ldsUpdateCaptor.getValue();

    assertThat(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
        }

        hcmFilter);
        statusOr -> statusOr.getStatus().getDescription().contains(LISTENER_RESOURCE)));
  @Test
            Locality.create("region2", "zone2", "subzone2"),
    // watcher1 called with listenerTwo.
  @Test
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    verifyGoldenListenerRds(statusOrUpdate.getValue());
        eq(xdsServer));
          .startsWith(failedDetails.get(i));
    call.sendResponse(RDS, resourcesV3.values().asList(), VERSION_3, "0002");

import java.util.Queue;
            .certProviders(ImmutableMap.of("cert-instance-name",
    assertThat(faultConfig.faultDelay().delayNanos()).isEqualTo(300);
  }
import java.util.Collections;
    // Initial LDS response.
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), ldsResourceTwo, watcher2);
        .addService(lrsService)
      @SuppressWarnings("unchecked")
  @Test
      }
        .setEnforcingFailurePercentage(UInt32Value.of(100))

        eq(isConnected),
    verify(ldsResourceWatcher, Mockito.timeout(1000).times(1))
    // Note that this must work the same despite the ignore_resource_deletion feature is on.
  protected abstract BindableService createAdsService();
    call.sendResponse(CDS, ImmutableList.of(FAILING_ANY, FAILING_ANY), VERSION_1, "0000");
    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1,
        @Nullable Message leastRequestLbConfig, boolean enableLrs,
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), RDS.typeUrl());
    // Client sent an ACK CDS request.
  private void callback_ReportServerConnection() {
    call.sendResponse(RDS, resourcesV1.values().asList(), VERSION_1, "0000");
    call.verifyRequest(LDS, subscribedResourceNames, VERSION_3, "0002", NODE);
    protected abstract List<Message> buildOpaqueVirtualHosts(int num);
    verifyResourceMetadata(
    assertThat(parsedFilterChain.httpConnectionManager().httpFilterConfigs().get(0).filterConfig)
    assertThat(statusOrUpdate1.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
    List<Any> clusters = ImmutableList.of(Any
        "RDS response Resource index 0 - can't decode RouteConfiguration: ",
    cdsUpdate = cdsUpdateCaptor.getValue().getValue();
import javax.annotation.Nullable;

        return false;
        .isEqualTo(DenominatorType.MILLION);
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.EDS);


    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
      assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    // Client sent an ACK CDS request.
    doAnswer(blockUpdate(barrier)).when(cdsResourceWatcher).onResourceChanged(any());
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
        cdsResourceWatcher);
  }
    call.verifyRequestNack(CDS, CDS_RESOURCE, "", "0000", NODE, ImmutableList.of(errorMsg));
    verifyGoldenRouteConfig(capturedUpdate1.getValue());
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
        CDS_RESOURCE, cdsResourceWatcher);
        .isEqualTo(failedUpdateTimeNanos);

    assertThat(statusOrUpdate.hasValue()).isTrue();
    call.verifyRequest(RDS, RDS_RESOURCE, "5", "", NODE);
  private void verifyGoldenRouteConfig(RdsUpdate rdsUpdate) {
    verifyResourceMetadataAcked(LDS, ldsResourceTwo, listenerTwo, VERSION_1, TIME_INCREMENT);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,

        mf.buildEdsCluster(CDS_RESOURCE, edsService, "round_robin", null, null, true, null,
            "envoy.transport_sockets.tls", null, null
    GrpcXdsClientImplTestBase.DiscoveryRpcCall call =
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
    call.sendResponse(CDS, leastRequestConfig, VERSION_2, "0006");
    List<String> errorsV2 =
    InOrder edsWatcherInOrder = inOrder(edsResourceWatcher);
    inOrder.verify(ldsResourceWatcher, never()).onResourceChanged(any());
    verifyNoInteractions(rdsResourceWatcher);
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
    call.verifyNoMoreRequest();
    Any clusterEds =
    assertThat(hcm.httpFilterConfigs().get(0).filterConfig).isEqualTo(RouterFilter.ROUTER_CONFIG);
      return false;
  }
    InOrder inOrder = inOrder(backoffPolicyProvider, backoffPolicy1, backoffPolicy2);
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
        "A", Any.pack(mf.buildEdsCluster("A", "A.2", "round_robin", null, null, false, null,
    assertThat(fakeClock.getPendingTasks(EDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).hasSize(1);

    verifyResourceMetadataAcked(CDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
    call.verifyRequest(EDS, EDS_RESOURCE, "", "", NODE);
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 2);
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
  }

        Any.pack(mf.buildAggregateCluster(CDS_RESOURCE, "round_robin", null, null, candidates));

    XdsClusterResource.enableLeastRequest = originalEnableLeastRequest;
            LocalityLbEndpoints.create(
    for (int i = 0; i < errors.size(); i++) {
    InOrder rdsWatcherInOrder = inOrder(rdsResourceWatcher);

    // {A} -> ACK, version 2
    assertThat(statusOrUpdate.hasValue()).isTrue();
  }
    String rdsResourceName =
      }
    // Retry after backoff.
    verifyResourceMetadataDoesNotExist(CDS, CDS_RESOURCE);
    assertThat(statusOrUpdate.hasValue()).isFalse();
    assertThat(statusOrUpdate1.hasValue()).isFalse();

    }
        "B.1", Any.pack(mf.buildClusterLoadAssignment("B.1", endpointsV1, dropOverloads)),
    StatusOr<EdsUpdate> capturedUpdate = edsUpdateCaptor.getValue();

   * corresponding i-th element of {@code List<String> failedDetails}.
        int dnsHostPort, String lbPolicy, @Nullable Message ringHashLbConfig,
    assertThat(successRateEjection.requestVolume()).isEqualTo(100);
    verifyServerFailureCount(1, 1, xdsServerInfo.target());
    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
  @Test
            LocalityLbEndpoints.create(
        argThat(statusOr -> !statusOr.hasValue()
    call.sendCompleted();

    ldsWatcherInOrder.verify(ldsResourceWatcher).onResourceChanged(
    List<Message> endpointsV2 = ImmutableList.of(lbEndpointHealthy, lbEndpointEmpty);
        TIME_INCREMENT);


    @Override
  @Test
        )));

  private Message lbEndpointHealthy;
    xdsClient = new XdsClientImpl(
        timeProvider,
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());

        (StringUpdate arg) -> new StringUpdate("resource1").equals(arg))));
    call.sendError(Status.UNAVAILABLE.asException());
    Assume.assumeFalse(ignoreResourceDeletion());
        MessagePrinter.INSTANCE,
    assertThat(statusOrUpdate1.hasValue()).isFalse();
            .node(NODE)
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE, watcher);

    } else {
    verify(ldsResourceWatcher).onResourceChanged(argThat(statusOr ->
    verifySubscribedResourcesMetadataSizes(0, 0, 2, 0);
import io.grpc.StatusOrMatcher;
        }
    verifyResourceMetadataNacked(LDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT,
  }
    verifyResourceMetadataAcked(LDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
  public void rdsResourceInvalid() {
                mf.buildClusterLoadAssignment(resource,

    assertThat(hcm.virtualHosts()).hasSize(VHOST_SIZE);
    verifyResourceMetadataAcked(LDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
        EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1, TIME_INCREMENT);
    verifyServerConnection(3, true, xdsServerInfo.target());
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
      verifyServerConnection(1, false, xdsServerInfo.target());
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    assertThat(successRateEjection).isNotNull();
  @Test
  private void verifyGoldenClusterRoundRobin(CdsUpdate cdsUpdate) {
            .build();
  }
  public void sendingToStoppedServer() throws Exception {
    assertThat(statusOrUpdate.hasValue()).isTrue();
        true, false, false);
    // {C} -> ACK, version 1
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), ldsResourceName,
    ResourceWatcher<LdsUpdate> watcher1 = mock(ResourceWatcher.class);
import io.grpc.xds.client.XdsTransportFactory;
   * When ignore_resource_deletion server feature is on, xDS client should keep the deleted listener
    }
        .onResourceChanged(ldsUpdateCaptor.capture());
        LDS_RESOURCE, ldsResourceWatcher);
        ArgumentCaptor.forClass(StatusOr.class);
    call.sendResponse(EDS, testClusterLoadAssignment, VERSION_1, "0000");

    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), rdsResourceTwo, watcher1);
    call.sendResponse(EDS, resources, VERSION_1, "0000");
    verifyResourceMetadataAcked(EDS, "C", resourcesV3.get("C"), VERSION_3, TIME_INCREMENT * 3);
import org.mockito.InOrder;
    ResourceWatcher<CdsUpdate> watcher2 = mock(ResourceWatcher.class);
  }
        new GrpcXdsTransportFactory(null),

    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    assertThat(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    call.sendResponse(CDS, clusterAggregate, VERSION_1, "0000");
        edsResourceWatcher);
    }
        Any.pack(mf.buildRouteConfiguration(RDS_RESOURCE, mf.buildOpaqueVirtualHosts(VHOST_SIZE)));
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    verify(watcher).onResourceChanged(ldsUpdateCaptor.capture());
    }
  protected abstract BindableService createLrsService();
        .containsExactly(
    assertThat(cdsUpdate.maxConcurrentRequests()).isEqualTo(200L);
        mf.buildListenerWithFilterChain(LISTENER_RESOURCE, 7000, "0.0.0.0", filterChain);
    call.verifyRequestNack(RDS, RDS_RESOURCE, "", "0000", NODE, ImmutableList.of(
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    assertThat(cdsUpdate.maxConcurrentRequests()).isNull();
    assertThat(statusOrUpdate.hasValue()).isTrue();
    // Resulting metadata unchanged because the response has no identifiable subscribed resources.
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, routeConfigUpdated, VERSION_2,
        argThat(statusOr -> !statusOr.hasValue()
  public void ldsResourceDeleted_failOnDataErrors_true() {
        startResourceWatcher(XdsListenerResource.getInstance(), LISTENER_RESOURCE,
        EDS, EDS_RESOURCE, clusterLoadAssignments.get(0), VERSION_1, TIME_INCREMENT * 2);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    rdsWatcherInOrder.verify(rdsResourceWatcher).onResourceChanged(
    assertThat(parsedFilterChain.httpConnectionManager().virtualHosts()).hasSize(VHOST_SIZE);
    validateGoldenClusterLoadAssignment(statusOrUpdate.getValue());
    call.sendResponse(CDS, Collections.<Any>emptyList(), VERSION_2, "0001");
  }
    call.verifyRequest(LDS, LDS_RESOURCE, "", "", NODE);
        + "validation error: ClusterLoadAssignment has duplicate "
    verifyNoMoreInteractions(edsResourceWatcher);
    channel.shutdown();  // channel not owned by XdsClient
  @Test
import static org.mockito.ArgumentMatchers.eq;
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
    // Simulates making RPCs within the context of an inbound RPC.
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    fakeClock.forwardNanos(10L);

        rdsResourceWatcher);
    assertThat(statusOrUpdate.hasValue()).isTrue();
    assertThat(hcm.virtualHosts()).isNull();
            && statusOr.getStatus().getDescription().equals(

    verifyResourceMetadataRequested(RDS, "C.1");
    verifySubscribedResourcesMetadataSizes(0, 2, 0, 0);
      @Override
    verifyResourceMetadataDoesNotExist(EDS, edsResourceTwo);
        )),
    verifyResourceMetadataAcked(
    LdsUpdate ldsUpdate = statusOrUpdate.getValue();
    assertThat(loadReportCalls).isEmpty();
    protected abstract Message buildCircuitBreakers(int highPriorityMaxRequests,
            "envoy.transport_sockets.tls", null, null

          return command.toString().contains(EDS.toString());
                        1L, 2, "cluster1", ImmutableList.<String>of(), 3, null, null,
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(),
            .build());
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    assertThat(channelForCustomAuthority).isNotNull();
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);

        .isTrue();
      }
    String errorMsg = "CDS response Cluster 'cluster.googleapis.com' validation error: "
    // Check metric data.
    assertThat(statusOrUpdate1.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
   */
      this.value = value;
    verifyResourceMetadataAcked(LDS, "B", resourcesV3.get("B"), VERSION_3, TIME_INCREMENT * 3);
        .setFailurePercentageRequestVolume(UInt32Value.of(100)).build();
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
  @SuppressWarnings("unchecked")
    // Client sent an ACK CDS request.
        .start());
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
  }
    // Check metric data.
    assertThat(cdsUpdate2.edsServiceName()).isEqualTo(edsService);
  private Any testClusterLoadAssignment;
    @SuppressWarnings("unchecked")
        "C", Any.pack(mf.buildListenerWithApiListenerForRds("C", "C.1")));
    List<Any> resources = ImmutableList.of(FAILING_ANY, testClusterLoadAssignment, FAILING_ANY);
    retryTask =

    // Failed to parse endpoint B
  }
    call.verifyRequest(RDS, RDS_RESOURCE, VERSION_2, "0001", NODE);
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    verifyServerFailureCount(3, 1, xdsServerInfo.target());
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, watcher);
    verify(edsResourceWatcher).onResourceChanged(edsUpdateCaptor.capture());

    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());

    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
    call.verifyRequestNack(LDS, subscribedResourceNames, VERSION_1, "0001", NODE, errorsV2);
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
  public void rdsResourcesDeletedByLdsTcpListener() {
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "C.1", rdsResourceWatcher);
    assertThat(successRateEjection.minimumHosts()).isEqualTo(100);
        timeoutTaskFilter = RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER;
    // Both LDS resources were requested.
import io.grpc.xds.EnvoyServerProtoData.SuccessRateEjection;
    // {A} -> ACK, version 1
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
   *     A40-csds-support.md</a>
      public Void answer(InvocationOnMock invocation) throws Throwable {
        ldsResourceWatcher);
        Collections.singletonList("managed-mtls"), downstreamTlsContext,
  }
        timeProvider,
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    verify(rdsResourceWatcher, never()).onAmbientError(any(Status.class));
    assertThat(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).hasSize(1);
        backoffPolicyProvider,
    // Client sends an ACK RDS request.
    call.sendResponse(EDS, clusterLoadAssignmentTwo, VERSION_2, "0001");

    // CDS -> {A, B, C}, version 1
    verifyResourceMetadataAcked(EDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);
                AuthorityInfo.create(
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
    verifyResourceMetadataRequested(EDS, "C");
   * and fail RPCs when CDS resource is deleted.
        statusOrUpdate.getValue().listener().filterChains());
  public void cdsResponseErrorHandling_subscribedResourceInvalid_withEdsSubscription() {

        Any.pack(mf.buildLogicalDnsCluster("cluster-bar.googleapis.com",
    List<String> errors = Splitter.on('\n').splitToList(errorState.getFailedDetails());
            .build();
    BootstrapInfo bootstrapInfo = buildBootStrap(serverUri);
    verify(ldsResourceWatcher, times(1)).onResourceChanged(any());
    call.sendResponse(RDS, mf.buildWrappedResource(testRouteConfig), VERSION_1, "0000");
        "route-foo.googleapis.com", null,
    String ldsResourceNameWithWrongType =
import static com.google.common.truth.Truth.assertThat;
    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
    // {A.1} -> ACK, version 1
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusters.get(1), VERSION_2, TIME_INCREMENT * 3);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    ImmutableMap<String, Any> resourcesV11 = ImmutableMap.of(
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, updatedClusterLoadAssignment, VERSION_2,
    final Any testClusterRoundRobin =
    XdsClusterResource.validateOutlierDetection(

  /**
    public boolean equals(Object o) {
  public void multipleRdsWatchers() {
        backoffPolicyProvider,

        xdsClientMetricReporter);
    call.verifyRequestNack(CDS, subscribedResourceNames, VERSION_1, "0001", NODE, errorsV2);
    ScheduledTask rdsResourceTimeout =

    Map<XdsResourceType<?>, Map<String, ResourceMetadata>> subscribedResourcesMetadata =
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);

        CDS.typeUrl());
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
    call.sendResponse(LDS, ImmutableList.of(FAILING_ANY, FAILING_ANY), VERSION_1, "0000");
        MessagePrinter.INSTANCE,
    assertThat(certificateProviderInstance.getInstanceName()).isEqualTo("cert-instance-name");
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
    InOrder rdsWatcherInOrder = inOrder(rdsResourceWatcher);
        "xdstp://authority.xds.com/envoy.config.route.v3.RouteConfiguration/listener1";
    // Check metric data.
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
        Collections.singletonList(mf.buildTerminalFilter()));
        "B", Any.pack(mf.buildEdsCluster("B", "B.1", "round_robin", null, null, false, null,
            MessagePrinter.INSTANCE,
  @Test
import io.grpc.testing.GrpcCleanupRule;
  /**
    verifyResourceMetadataRequested(EDS, "C.1");
  private static final FakeClock.TaskFilter RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER =
        ldsResourceWatcher);
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
      verifyServerConnection(3, false, xdsServerInfo.target());
        + "locality:Locality{region=region2, zone=zone2, subZone=subzone2} for priority:1";
            && statusOr.getStatus().getDescription().contains(RDS_RESOURCE)));
    // The Listener is getting replaced configured with an RDS name, to the one configured with

        "B", Any.pack(mf.buildListenerWithApiListenerForRds("B", "B.1")),
    assertThat(statusOrUpdate.hasValue()).isTrue();
    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(200L);
      }

      // should not be impacted.
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
    }
    }
    verify(watcher2).onResourceChanged(argThat(statusOr ->
    if (size == 0) {
        .setBaseEjectionTime(Durations.fromNanos(100))
        cdsResourceWatcher);
  /**
        CDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT, VERSION_2, TIME_INCREMENT * 3,
        mf.buildEdsCluster(CDS_RESOURCE, null, "least_request_experimental", null,
            mf.buildRouteConfiguration(
  @Test
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
        clusterEds,
        Any.pack(mf.buildRouteConfiguration(rdsResourceTwo, mf.buildOpaqueVirtualHosts(4)));
  private final FakeClock fakeClock = new FakeClock();
import io.grpc.xds.GrpcXdsTransportFactory.GrpcXdsTransport;
    ScheduledTask edsResourceTimeout =
        if (channelForCustomAuthority == null) {
    call.sendResponse(CDS, roundRobinConfig, VERSION_2, "0001");
        )),
    edsWatcherInOrder.verify(edsResourceWatcher).onResourceChanged(
  public void cdsResourceDeleted_failOnDataErrors_false() {
        "A.1", Any.pack(mf.buildRouteConfiguration("A.1", vhostsV1)),
    verifyResourceMetadataAcked(EDS, "B", resourcesV3.get("B"), VERSION_3, TIME_INCREMENT * 3);
  }
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
    // Check metric data.
        null,
  @SuppressWarnings("unchecked")
                ImmutableList.of(
 * You may obtain a copy of the License at
        ImmutableList.of(mf.buildLocalityLbEndpoints("region2", "zone2", "subzone2",
                "authority.xds.com",
  /**
    assertThat(statusOrUpdate.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);

                            .newBuilder()
    verifyResourceCount(subscribedTypeUrls, subscribedResourcesMetadata, EDS, edsSize);
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
    call.sendResponse(EDS, testClusterLoadAssignment, VERSION_1, "0000");
    }
    }

        "cluster1.googleapis.com", "cluster2.googleapis.com", "cluster3.googleapis.com");
      verifyResourceMetadataDoesNotExist(LDS, "C");
        Any.pack(mf.buildLogicalDnsCluster(CDS_RESOURCE, dnsHostAddr, dnsHostPort, "round_robin",
    assertThat(capturedUpdate3.hasValue()).isTrue();
      int size) {
        .setSuccessRateMinimumHosts(UInt32Value.of(100))
        mf.buildRouteConfiguration(
    Status receivedStatus = statusCaptor.getValue();
    assertThat(fakeWatchClock.getPendingTasks().size()).isEqualTo(2);
   * whether XdsClient has a working ADS stream.
  public void ldsResponseErrorHandling_subscribedResourceInvalid() {
        "CDS response Resource index 2 - can't decode Cluster: ");
  public void streamClosedAndRetryRestartsResourceInitialFetchTimerForUnresolvedResources() {
  private static final String VERSION_2 = "43";

        edsResourceName, edsResourceWatcher);
    callback_ReportServerConnection();
      } catch (Exception ex) {
import io.grpc.Status.Code;
    ResourceWatcher<RdsUpdate> watcher = mock(ResourceWatcher.class);
    }
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_2, "0001", NODE);
        @Nullable Message ringHashLbConfig, @Nullable Message leastRequestLbConfig,
        ImmutableList.of(lbEndpointHealthy),
import io.envoyproxy.envoy.extensions.filters.http.router.v3.Router;
    Assume.assumeFalse(ignoreResourceDeletion());
    call.sendResponse(LDS, Collections.<Any>emptyList(), VERSION_2, "0001");
    verifyResourceMetadataAcked(RDS, "C.1", resourcesV11.get("C.1"), VERSION_1,
  @Test(expected = ResourceInvalidException.class)
    // Server failed to return subscribed resource within expected time window.
    StatusOr<RdsUpdate> statusOrUpdate = rdsUpdateCaptor.getValue();
    verifyResourceMetadataAcked(LDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT);
import io.grpc.InsecureChannelCredentials;
    assertThat(cdsUpdate1.lrsServerInfo()).isNull();
        argThat(status -> status.getCode() == Code.UNAVAILABLE));
    List<String> errors = ImmutableList.of(
        TIME_INCREMENT * 3);
   */
    barrier.await();
        argThat(statusOr -> !statusOr.hasValue()
    assertThat(receivedStatus.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    verify(cdsResourceWatcher, times(3)).onResourceChanged(argThat(StatusOr::hasValue));
        TIME_INCREMENT);
    List<String> errors = Splitter.on('\n').splitToList(errorDetail.getMessage());
    assertThat(edsUpdate.clusterName).isEqualTo(edsResourceTwo);
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
    assertThat(statusOrUpdate.getValue().virtualHosts).hasSize(4);
    call.verifyNoMoreRequest();
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
    verify(rdsResourceWatcher, times(2)).onResourceChanged(rdsUpdateCaptor.capture());
    call.sendResponse(RDS, routeConfigUpdated, VERSION_2, "0001");
    verify(edsResourceWatcher, times(2)).onResourceChanged(edsUpdateCaptor.capture());
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    // Correct resource is in the middle to ensure processing continues on errors.
        "B", Any.pack(mf.buildClusterLoadAssignment("B", endpointsV3, dropOverloads)),
            mf.buildLbEndpoint("192.168.142.5", 80, "unknown", 5, "endpoint-host-name"), 0, 2);
                    "envoy.fault",
    verifyResourceMetadataNacked(RDS, "B", null, "", 0,
    EnvoyServerProtoData.Listener parsedListener = statusOrUpdate.getValue().listener();
            + "RouteConfiguration contains invalid virtual host: Virtual host [do not care] "

    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, edsResourceWatcher);
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(), CDS.typeUrl());
        + "transport-socket with name envoy.transport_sockets.bad1 not supported.";
                "",
    assertThat(resourceDiscoveryCalls.poll()).isNull();
import io.envoyproxy.envoy.config.route.v3.WeightedCluster;
    verifyResourceMetadataRequested(LDS, "B");
  }
            .servers(Collections.singletonList(xdsServerInfo))
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
  @Test
    // In case of having unreported cluster stats, one last report will be sent after corresponding
        argThat(statusOr -> !statusOr.hasValue()
        EDS, edsResourceName, "", "0000", NODE,
    // Client sent an ACK CDS request.
        ImmutableList.of(
                    mf.buildHttpFaultTypedConfig(
    Any clusterLoadAssignmentTwo = Any.pack(
   * and the old behavior (dropping the resource) is used.
    inOrder.verify(ldsResourceWatcher, timeout(5000))

    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    assertThat(resourceDiscoveryCalls.poll()).isNull();
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);

                                2000))))),
import io.grpc.internal.ServiceConfigUtil;

    protected abstract Message buildRouteConfigurationInvalid(String name);
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    call.sendResponse(CDS, okClusterRoundRobin, VERSION_1, "0001");
    // {B, C} -> ACK, version 3
    assertThat(capturedUpdate2.hasValue()).isTrue();
    assertWithMessage(name + "updateTimeNanos").that(metadata.getUpdateTimeNanos())
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
    Message listener =
    // Watcher.onError propagates status description to the channel, and we want to
    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());

      // When resource deletion is disabled, {C} stays ACKed in the previous version VERSION_1.
    }
  // LDS test resources.
                        mf.buildDropOverload("throttle", 1000)))),
  public void cdsResourceUpdated_withXdstpResourceName_withWrongType() {
        TIME_INCREMENT);
    InOrder ldsWatcherInOrder = inOrder(ldsResourceWatcher);
    // Note that this must work the same despite the ignore_resource_deletion feature is on.
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
  private ResourceWatcher<CdsUpdate> cdsResourceWatcher;

    List<String> errorsV1 =
      verifyResourceMetadataDoesNotExist(CDS, "C");
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
    protected abstract Any buildWrappedResourceWithName(Any originalResource, String name);
    verifyResourceMetadataDoesNotExist(RDS, RDS_RESOURCE);
                    2, 0)),
    // Initial LDS response.
    call = resourceDiscoveryCalls.poll();
    // Retry after backoff.
    verify(cdsWatcher, times(1)).onResourceChanged(cdsUpdateCaptor.capture());


    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
    call.verifyRequest(LDS, LDS_RESOURCE, "63", "", NODE);
    protected void sendCompleted() {

        eq(serverFailureCount),
        mf.buildOpaqueVirtualHosts(2)));
    call.sendResponse(EDS, resourcesV3.values().asList(), VERSION_3, "0002");
  public void ldsResourceUpdated_withXdstpResourceName_withWrongType() {
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
            mf.buildLbEndpoint("172.44.2.2", 8000, "unknown", 3, "endpoint-host-name"), 2, 0)),
    protected static final Any FAILING_ANY = Any.newBuilder().setTypeUrl("fake").build();
        ldsResourceNameWithUnorderedContextParams,
      throw t; // This allows putting a breakpoint here for debugging
        cdsResourceWatcher);
    FakeClock fakeWatchClock = new FakeClock();
    List<String> errors = ImmutableList.of("CDS response Cluster "
    xdsClient.watchXdsResource(
  }
        "A", Any.pack(mf.buildRouteConfiguration("A", mf.buildOpaqueVirtualHosts(2))),

        Bootstrapper.BootstrapInfo.builder()
  public void multipleLdsWatchers() {
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
    verifyStatusWithNodeId(rdsStatusOr.getStatus(), Code.UNAVAILABLE,
    call = resourceDiscoveryCalls.poll();
    call.verifyRequest(CDS, subscribedResourceNames, VERSION_3, "0002", NODE);
        argThat(statusOr -> statusOr.hasValue()));
    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    call.sendResponse(LDS, testListenerVhosts2, VERSION_2, "0001");
    call.sendCompleted();
    fakeClock.forwardNanos(200L);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
    verifyResourceMetadataDoesNotExist(LDS, LDS_RESOURCE);
    call.verifyRequest(CDS, cdsResourceName, VERSION_1, "0001", NODE);
    verifyResourceMetadataRequested(CDS, "B");
        RDS_RESOURCE, rdsResourceWatcher);
    DiscoveryRpcCall call2 = resourceDiscoveryCalls.poll();
    assertThat(fakeClock.getPendingTasks(RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
   * Verifies the LDS update against the golden Listener with vhosts {@link #testListenerVhosts}.
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
        argThat(statusOr -> !statusOr.hasValue()
    List<Message> dropOverloads = ImmutableList.of();
      };

    if (!ignoreResourceDeletion()) {
  public void cachedCdsResource_data() {
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "B", ldsResourceWatcher);
    InOrder inOrder = inOrder(ldsResourceWatcher);

    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    assertThat(faultConfig.faultAbort().percent().denominatorType())
        = outlierDetection.failurePercentageEjection();
    // Add another watcher.
    BootstrapInfo bootstrapInfo =
    assertThat(rdsUpdate.virtualHosts).hasSize(VHOST_SIZE);
    assertThat(outlierDetection.maxEjectionTimeNanos()).isEqualTo(100);
 *
    assertThat(ldsUpdateCaptor.getValue().getValue().httpConnectionManager().virtualHosts())

    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
            .servers(Collections.singletonList(xdsServerInfo))
    verifySubscribedResourcesMetadataSizes(2, 0, 0, 0);
    // Client sent an ACK CDS request.
import io.grpc.xds.client.XdsClient.ResourceUpdate;

  }

  @Test
    // Verify that onAmbientError() is called.
    // Correct resource is in the middle to ensure processing continues on errors.
        bootstrapInfo,
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "C", cdsResourceWatcher);
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_3, "0003", NODE);
    // Client sends an ACK LDS request.
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
        "B", Any.pack(mf.buildListenerWithApiListenerForRds("B", "B.1")),
    verifyResourceMetadataAcked(EDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
            "",
    assertThat(statusOrUpdate.hasValue()).isTrue();
  @Test
    call.verifyRequest(CDS, subscribedResourceNames, VERSION_1, "0000", NODE);
    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1,
    verify(timeoutWatcher).onResourceChanged(statusOrCaptor.capture());
    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
            "Unsupported resource name: " + ldsResourceNameWithWrongType + " for type: LDS"));

    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
import io.grpc.inprocess.InProcessServerBuilder;
    io.envoyproxy.envoy.config.route.v3.RouteAction routeAction =
    XdsClusterResource.validateOutlierDetection(
    testListenerRds =
      new FakeClock.TaskFilter() {
    // Management server sends back CDS response with UpstreamTlsContext.
    lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());
    assertThat(statusOrUpdate.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);

        )));
  }
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    ArgumentCaptor<StatusOr<LdsUpdate>> secondErrorCaptor =
    assertThat(statusOrUpdate.hasValue()).isTrue();
      if (!(o instanceof StringUpdate)) {
    verify(stringResourceWatcher).onResourceChanged(argThat(StatusOrMatcher.hasValue(
    verifyResourceMetadataDoesNotExist(LDS, LDS_RESOURCE);
    InOrder inOrder = inOrder(backoffPolicyProvider, backoffPolicy1, backoffPolicy2);
    verifyResourceMetadataRequested(EDS, resource);
            Locality.create("region2", "zone2", "subzone2"),
                ImmutableList.of(LbEndpoint.create("192.168.0.1", 8080, 2, true,
        xdsClientMetricReporter);

        clusterEds,
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());

    inOrder.verify(backoffPolicyProvider).get();

      return buildListenerWithApiListener(
    verify(rdsResourceWatcher, never()).onResourceChanged(argThat(statusOr ->
    verifyStatusWithNodeId(ldsStatusOr.getStatus(), Code.UNAVAILABLE,

        + "io.grpc.xds.client.XdsResourceType$ResourceInvalidException: outlier_detection "
    ImmutableMap<String, Any> resourcesV3 = ImmutableMap.of(
  }
  private BackoffPolicy.Provider backoffPolicyProvider;
    assertWithMessage(name + "rawResource").that(metadata.getRawResource()).isEqualTo(rawResource);
  private ResourceWatcher<EdsUpdate> edsResourceWatcher;
  public void rdsResourceUpdated_withXdstpResourceName_withWrongType() {
    GrpcXdsClientImplTestBase.DiscoveryRpcCall call =
        "route-foo.googleapis.com", null,
    verifyGoldenRouteConfig(statusOrUpdate1.getValue());
        Bootstrapper.BootstrapInfo.builder()
  private Map<XdsResourceType<?>, Map<String, ResourceMetadata>>
  }
    verifyResourceMetadataAcked(RDS, rdsResourceTwo, routeConfigTwo, VERSION_2,
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
        bootstrapInfo,
    ldsWatcherInOrder.verify(ldsResourceWatcher, timeout(1000)).onResourceChanged(
            .build();
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
  }
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_2, "0001", NODE);
      default:
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
  @Test
 */
  }
        cdsResourceWatcher, fakeWatchClock.getScheduledExecutorService());
    // LDS -> {A, B}, version 2
import java.io.IOException;
        new TlsContextManagerImpl(bootstrapInfo),

        + "Cluster cluster.googleapis.com: malformed UpstreamTlsContext: "
    call.verifyRequest(EDS, EDS_RESOURCE, "", "", NODE);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    }
    return new Answer<Void>() {
import io.grpc.xds.client.XdsClient.ResourceWatcher;
    verifyResourceMetadataAcked(
    // EDS -> {A, B}, version 2
        cdsResourceWatcher);
    // Check metric data.
  // CDS test resources.

    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT * 2);
    verifyResourceMetadataAcked(RDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
        "ADS stream closed with OK before receiving a response");
      }

    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
import java.util.Arrays;
        return false;
    Message downstreamTlsContext = CommonTlsContextTestsUtil.buildTestDownstreamTlsContext(
      verifyResourceMetadataAcked(CDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
      verifyResourceMetadataAcked(CDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
    verifyResourceMetadataAcked(RDS, "B.1", resourcesV11.get("B.1"), VERSION_1, TIME_INCREMENT * 2);
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B


    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), ldsResourceTwo, watcher1);
    call.verifyRequestNack(RDS, RDS_RESOURCE, "", "0000", NODE, errors);
    // Failed to parse endpoint B

    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    assertThat(outlierDetection.baseEjectionTimeNanos()).isEqualTo(100);
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_3,
    // All errors recorded in the metadata of successfully unpacked subscribed resources.
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    protected void sendError(Throwable t) {
      assertThat(subscribedTypeUrls.containsKey(type.typeUrl())).isFalse();
    ResourceWatcher<EdsUpdate> edsWatcher = mock(ResourceWatcher.class);
    assertThat(call).isNotNull();
    call.verifyRequestNack(LDS, LDS_RESOURCE, "", "0000", NODE, errors);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
      Map<String, XdsResourceType<?>> subscribedTypeUrls,
            transportSocketName, null, null
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
    List<Any> listeners = ImmutableList.of(
        }
    call.sendResponse(CDS, clusterDns, VERSION_1, "0000");
        "Wrong configuration: xds server does not exist for resource " + rdsResourceName);
    assertThat(cdsUpdate1.clusterType()).isEqualTo(ClusterType.LOGICAL_DNS);
        int lbWeight, String endpointHostname);
    Status error = capturedUpdate.getStatus();
            null, false, null, "envoy.transport_sockets.tls", null, null)),
    protected Class<? extends com.google.protobuf.Message> unpackedClassName() {
  private void verifyResourceMetadataDoesNotExist(XdsResourceType<?> type, String resourceName) {
    assertThat(statusOrUpdate.hasValue()).isFalse();
      if (serverInfo.target().equals(SERVER_URI_EMPTY_AUTHORITY)) {
 */
    call.sendResponse(EDS, testClusterLoadAssignment, VERSION_1, "0000");
      if (call == null) { // The first rpcRetry may have happened before the channel was ready
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    verifyNoMoreInteractions(ldsResourceWatcher);
  private static final ChannelCredentials CHANNEL_CREDENTIALS = InsecureChannelCredentials.create();
    protected boolean isReady() {
        anotherWatcher, fakeWatchClock.getScheduledExecutorService());
        bootstrapInfo,
        Any.pack(mf.buildEdsCluster(cdsResourceTwo, edsService, "round_robin", null, null, true,
    // Empty LDS response does not delete the cluster.
  private void verifyGoldenListenerRds(LdsUpdate ldsUpdate) {
  }
  @Test(expected = ResourceInvalidException.class)
        Any.pack(mf.buildLogicalDnsCluster("cluster-bar.googleapis.com",
    // {A} -> ACK, version 2
        LDS, ldsResourceName, testListenerVhosts, VERSION_1, TIME_INCREMENT);

        "A", Any.pack(mf.buildListenerWithApiListenerForRds("A", "A.1")),
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
        RDS.typeUrl());
            "envoy.transport_sockets.tls", null, null
        .onResourceChanged(cdsUpdateCaptor.capture());
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
        fakeClock.getStopwatchSupplier(),
            .authorities(ImmutableMap.of(
   * fail_on_data_errors is disabled.
  @Test
        mf.buildRouteConfiguration("route-bar.googleapis.com", mf.buildOpaqueVirtualHosts(1))));
  private Message lbEndpointZeroWeight;
    call.verifyRequestNack(LDS, LDS_RESOURCE, VERSION_1, "0001", NODE,
    Any clusterEds =
        TIME_INCREMENT * 2);
    String cdsResourceNameWithWrongType =
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
  private final String serverName = InProcessServerBuilder.generateName();

    call.sendResponse(CDS, clusters, VERSION_1, "0000");

    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
  @Test

  @Test
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    statusOrUpdate = ldsUpdateCaptor.getValue();
    verify(edsResourceWatcher).onResourceChanged(
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
        argThat(statusOr -> !statusOr.hasValue()
    OutlierDetection outlierDetectionXds = OutlierDetection.newBuilder()
  public void multipleCdsWatchers() {
    String cdsResourceName = "xdstp://authority.xds.com/envoy.config.cluster.v3.Cluster/cluster1";
      if (e instanceof InterruptedException) {
    @SuppressWarnings("UnusedVariable")


  @Test
  }
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getValue();
  @SuppressWarnings("unchecked")
      };
        fakeClock.getScheduledExecutorService(),
        RDS_RESOURCE, rdsResourceWatcher);
        Any.pack(mf.buildEdsCluster("cluster-bar.googleapis.com", null, "round_robin", null,
    try {
    edsWatcherInOrder.verify(edsResourceWatcher).onResourceChanged(


    call.sendResponse(LDS, resourcesV1.values().asList(), VERSION_1, "0000");
  @Test
    call.verifyNoMoreRequest();
    CancellableContext cancellableContext = Context.current().withCancellation();
  public void ldsResourceFound_containsRdsName() {
  public void rdsResourceNotFound() {
  }

import java.util.concurrent.LinkedBlockingDeque;
    List<Message> vhostsV1 = mf.buildOpaqueVirtualHosts(1);
      assertThat(vhost.routes()).hasSize(1);
    List<Any> clusters = ImmutableList.of(Any
        ImmutableList.of(

import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
  private ResourceWatcher<StringUpdate> stringResourceWatcher;
                        mf.buildOpaqueRoutes(1),

  @Mock
    assertThat(successRateEjection.enforcementPercentage()).isEqualTo(100);
  public void cdsResourceUpdated() {
        return null;

  public void serverSideListenerResponseErrorHandling_badDownstreamTlsContext() {
            "envoy.transport_sockets.tls", null, outlierDetectionXds));
  public void cdsResponseWithUpstreamTlsContext() {

    String ldsResourceName =
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    verifyResourceMetadataAcked(LDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
import io.grpc.xds.client.XdsClient.ResourceMetadata.UpdateFailureState;
    verifyGoldenRouteConfig(statusOrUpdate.getValue());
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    verify(ldsResourceWatcher, times(2)).onResourceChanged(ldsUpdateCaptor.capture());
        .containsExactly(
    verifyNoMoreInteractions(ldsResourceWatcher, rdsResourceWatcher);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    validateGoldenClusterLoadAssignment(statusOrUpdate.getValue());
        TIME_INCREMENT);
import java.util.List;
    mf = createMessageFactory();

import java.util.concurrent.CyclicBarrier;
    assertThat(capturedUpdate3.hasValue()).isTrue();
   */
    // EDS -> {A.1, B.1, C.1}, version 1
    }
        fakeClock.getStopwatchSupplier(),
    assertThat(fakeClock.numPendingTasks()).isEqualTo(1); //retry
  @Test(expected = ResourceInvalidException.class)
    XdsClusterResource.validateOutlierDetection(
   */
    verify(watcher).onResourceChanged(edsUpdateCaptor.capture());
                        true, "endpoint-host-name", ImmutableMap.of())),

    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
      if (serverInfo.target().equals(SERVER_URI)) {
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
        argThat(statusOr -> statusOr.hasValue()));
        MessagePrinter.INSTANCE,
        TIME_INCREMENT * 2);
    verifyResourceMetadataAcked(EDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
    protected abstract Message buildFilterChain(
  @Test
                    SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
        "LDS response Resource index 0 - can't decode Listener: ",
    fakeClock.forwardNanos(10L);

    Message hcmFilter = mf.buildHttpConnectionManagerFilter(
            "envoy.transport_sockets.tls", null, null)),  // no change

 * Licensed under the Apache License, Version 2.0 (the "License");
  @After
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();


        fakeClock.getStopwatchSupplier(),
    // Updated LDS response.
  public void wrappedLdsResource() {

        "B", Any.pack(mf.buildRouteConfigurationInvalid("B")));
    verify(edsResourceWatcher, times(1)).onResourceChanged(edsUpdateCaptor.capture());
import com.google.common.collect.ImmutableMap;
  @SuppressWarnings("unchecked")
        String name, String rdsResourceName);
    protected void sendResponse(List<String> clusters, long loadReportIntervalNano) {
  private void verifyResourceCount(
    verifyResourceMetadataRequested(RDS, "C");
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
   *     href="https://github.com/grpc/proposal/blob/master/A40-csds-support.md#ads-parsing-logic-update-continue-after-first-error">
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, cdsResourceWatcher);
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), cdsResourceName,
  private ResourceWatcher<LdsUpdate> ldsResourceWatcher2;
public abstract class GrpcXdsClientImplTestBase {
      // Establish the adsStream object
        fakeClock.getScheduledExecutorService(),
  private void verifyServerConnection(int times, boolean isConnected, String xdsServer) {
    call.sendError(Status.UNKNOWN.asException());
        if (channelForEmptyAuthority == null) {
   */
    call.verifyRequest(RDS, RDS_RESOURCE, "5", "6764", NODE);
        cdsResourceWatcher);
                            mf.buildHttpFaultTypedConfig(
        new XdsClientImpl(
    assertThat(cdsUpdate.maxConcurrentRequests()).isEqualTo(4294967295L);
import io.grpc.xds.client.XdsClient.ResourceMetadata.ResourceMetadataStatus;
        TIME_INCREMENT);
    testClusterLoadAssignment = Any.pack(mf.buildClusterLoadAssignment(EDS_RESOURCE,
        .forName(serverName)
    // LDS -> {A, B, C}, version 1
  }
  public void cachedEdsResource_data() {
  }


    }

    // Management server closes the RPC stream after sending responses.
    ResourceWatcher<EdsUpdate> watcher = mock(ResourceWatcher.class);
  // EDS test resources.
        "A", Any.pack(mf.buildListenerWithApiListenerForRds("A", "A.2")),
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, watcher);
        ldsResourceWatcher);
    call.sendResponse(LDS, Collections.singletonList(Any.pack(invalidListener)), VERSION_2, "0001");
    verifyResourceMetadataAcked(EDS, "C.1", resourcesV11.get("C.1"), VERSION_1,
        edsResourceName, edsResourceWatcher);
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    // Client sends an ACK RDS request.
    }).start();
  }
  @Test
    assertThat(cdsUpdate.edsServiceName()).isEqualTo(EDS_RESOURCE);
    call.verifyRequest(CDS, CDS_RESOURCE, "", "", NODE);
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    verify(ldsResourceWatcher2, timeout(1000)).onResourceChanged(secondErrorCaptor.capture());
        ImmutableList.of(mf.buildLocalityLbEndpoints(
    Message hcmFilter = mf.buildHttpConnectionManagerFilter(
            mf.buildRingHashLbConfig("xx_hash", 1, 2), null, true, null,
        mf.buildLocalityLbEndpoints("region3", "zone3", "subzone3",
        xdsClientMetricReporter);
    // {C} -> does not exist
    call1.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
        return null;
    // ResourceWatcher called with listenerVhosts.
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getAllValues().get(0);
    Message downstreamTlsContext = CommonTlsContextTestsUtil.buildTestDownstreamTlsContext(
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);

    InOrder ldsWatcherInOrder = inOrder(ldsResourceWatcher);
  private static final XdsResourceType<?> RDS = XdsRouteConfigureResource.getInstance();
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    xdsClient = new XdsClientImpl(
    assertThat(cdsUpdate.upstreamTlsContext()).isNull();
        XdsResourceType<?> type, List<String> resources, String versionInfo, String nonce,
        receivedStatuses.stream().anyMatch(
            transportSocketName, null, null
        "LDS response Resource index 2 - can't decode Listener: ");
        .addService(adsService)
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void validateOutlierDetection_invalidBaseEjectionTime() throws ResourceInvalidException {
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");

  }

    assertThat(resourceDiscoveryCalls).isEmpty();
        "B", Any.pack(mf.buildListenerWithApiListenerInvalid("B")));
  }
  private BindableService lrsService;
        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/route1";
    verifyResourceMetadataAcked(EDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
    assertThat(channelForCustomAuthority).isNull();

    call.sendResponse(EDS, Arrays.asList(), VERSION_1, "0001");
    Any packedListener =
    call.sendResponse(RDS, ImmutableList.of(FAILING_ANY, FAILING_ANY), VERSION_1, "0000");
    call.verifyRequest(EDS, Arrays.asList(), VERSION_1, "0000", NODE);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), rdsResourceTwo, watcher2);
    verifyResourceMetadataAcked(CDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);

        Any.pack(mf.buildRouteConfiguration(RDS_RESOURCE, mf.buildOpaqueVirtualHosts(4)));


    verifyResourceValidInvalidCount(1, 2, 0, xdsServerInfo.target(), LDS.typeUrl());
    List<Any> listeners = ImmutableList.of(Any.pack(listener));
    assertThat(statusOrUpdate.getValue().httpConnectionManager().virtualHosts()).isNull();
                AuthorityInfo.create(
  @Test
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), ldsResourceName,
          .andDescriptionContains("validation error: some bad input"))));
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    verify(cdsResourceWatcher).onResourceChanged(argThat(
  @Test
    verifyStatusWithNodeId(cdsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, errorMsg);
        CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1, TIME_INCREMENT);

        eq(invalidResourceCount),
        .filterConfigOverrides().get("envoy.fault");
                2, 0, ImmutableMap.of()));


            "envoy.transport_sockets.tls", mf.buildCircuitBreakers(50, 200), null));
    // Empty LDS response deletes the listener and fails RPCs.
    assertThat(resourceDiscoveryCalls.size()).isEqualTo(0);
    verify(ldsResourceWatcher, timeout(1000)).onResourceChanged(errorCaptor.capture());


    call.sendResponse(EDS, testClusterLoadAssignment, VERSION_1, "0000");
  }
            "envoy.transport_sockets.tls", null, null));
            "envoy.transport_sockets.tls", null, null
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    XdsClientImpl client = createXdsClient(garbageUri);
    verify(watcher2).onResourceChanged(

    xdsClient.watchXdsResource(
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), ldsResourceName,
        LDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT, VERSION_2, TIME_INCREMENT * 3,
        xdsTransportFactory,
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    verifySubscribedResourcesMetadataSizes(0, 2, 0, 0);
  public void edsResourceNotFound() {

    @SuppressWarnings("unchecked")
    // LDS is now ACKEd at VERSION_3.
  @Test

    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
            .node(NODE)
    List<Any> listeners = ImmutableList.of(Any.pack(listener));
import com.google.protobuf.Message;
    // Client sent an ACK CDS request.
    verifyServerConnection(1, true, xdsServerInfo.target());
    assertThat(receivedStatus.getDescription()).contains(
        CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1, TIME_INCREMENT);
              InProcessChannelBuilder.forName(serverName).directExecutor().build());
    StatusOr<RdsUpdate> statusOrUpdate = rdsUpdateCaptor.getValue();
        .node(NODE)
        "RDS response Resource index 0 - can't decode RouteConfiguration: ",
    // Client sent an ACK EDS request.
    assertThat(resourceDiscoveryCalls.size()).isEqualTo(0);
    verifyServerConnection(2, true, xdsServerInfo.target());
        "RDS response Resource index 1 - can't decode RouteConfiguration: "));
    verifyNoInteractions(ldsResourceWatcher);
        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(CDS_RESOURCE)));
  private void validateGoldenClusterLoadAssignment(EdsUpdate edsUpdate) {

import com.google.protobuf.Duration;
    assertThat(statusOrUpdate.getStatus().getDescription()).contains(errorMsg);
    String garbageUri = "some. garbage";
        timeProvider,
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B
  }
    assertThat(statusOrUpdate.hasValue()).isTrue();
        mf.buildLocalityLbEndpoints("region4", "zone4", "subzone4",
    assertThat(error.getCode()).isEqualTo(Code.INVALID_ARGUMENT);
    verifyResourceMetadataRequested(LDS, "A");
    assertThat(call).isNotNull();
    assertThat(edsUpdate.dropPolicies).isEmpty();
            .node(NODE)
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
    // Check metric data.

            .build());
    assertThat(statusOrUpdate.getValue().httpConnectionManager().virtualHosts()).isNull();
  public void streamClosedWithNoResponse() {
    // it should take no I/O, but let's limit ourselves to IP literals and hostnames in the hosts
    // The response NACKed with errors indicating indices of the failed resources.
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        cdsResourceWatcher);
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    protected abstract Message buildLbEndpoint(String address, int port, String healthStatus,
    call.verifyRequestNack(EDS, EDS_RESOURCE, "", "0000", NODE, ImmutableList.of(
  private ManagedChannel channelForEmptyAuthority;

        "A", Any.pack(mf.buildRouteConfiguration("A", vhostsV1)),

    inOrder.verify(backoffPolicy1).nextBackoffNanos();
  }
    verifySubscribedResourcesMetadataSizes(0, 0, 2, 0);

  }

    retryTask =
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
    assertThat(receivedStatus.getCode()).isEqualTo(Status.Code.NOT_FOUND);
  public void cdsResponseErrorHandling_allResourcesFailedUnpack() {
        MessagePrinter.INSTANCE,
    // Retry after backoff.
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    verifyResourceMetadataRequested(CDS, resource);
    verifyResourceMetadataAcked(EDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT);
    // Verify that onResourceChanged() is NOT called again.
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    call.verifyRequest(EDS, subscribedResourceNames, VERSION_3, "0002", NODE);
  @Test
    ArgumentCaptor<StatusOr<CdsUpdate>> watcher1Captor = ArgumentCaptor.forClass(StatusOr.class);
  }
    // Final failure count is still 3 as the stream closed gracefully.
                    false),
    validateGoldenClusterLoadAssignment(statusOrUpdate.getValue());
  public void ldsResourceDeleted() {
    protected Message buildListenerWithApiListener(String name, Message routeConfiguration) {
        )),
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
        statusHasCode(Status.Code.UNAVAILABLE)
    Status propagatedError = Status.UNAVAILABLE.withDescription("real failure");
  @Test
        ImmutableList.of(mf.buildLocalityLbEndpoints("region2", "zone2", "subzone2",
  @Test
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
        Any.pack(mf.buildEdsCluster(resource, null, "round_robin", null, null, true, null,
    // Updated RDS response.
    xdsClient.cancelXdsResourceWatch(XdsClusterResource.getInstance(), cdsResourceName,
      StatusOr<LdsUpdate> lastValue = captor.getAllValues().get(captor.getAllValues().size() - 1);
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(),
    assertThat(ldsUpdateCaptor.getValue().getStatus().getDescription()).contains(garbageUri);
  @Captor
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerRds, VERSION_1, TIME_INCREMENT);
  public void validateOutlierDetection_enforcingFailurePercentageTooHigh()
  public void cachedRdsResource_data() {
    verifyResourceCount(subscribedTypeUrls, subscribedResourcesMetadata, RDS, rdsSize);

      long invalidResourceCount, String xdsServerTargetLabel,
    verifyResourceMetadataDoesNotExist(LDS, LDS_RESOURCE);
        ldsResourceWatcher);
    call.sendResponse(EDS, resourcesV2.values().asList(), VERSION_2, "0001");
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
        "xdstp://unknown.example.com/envoy.config.listener.v3.Listener/listener1";
import io.grpc.xds.client.BootstrapperImpl;
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    // {A, B, C} -> ACK, version 1
        edsResourceWatcher);
import java.util.concurrent.CountDownLatch;


  @Mock
            leastRequestConfig, false, null, "envoy.transport_sockets.tls", null, null

  public void cdsResponseErrorHandling_badUpstreamTlsContext() {
  public void ldsResourceFound_containsVirtualHosts() {
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
    // Second update to ring hash should not result in watcher being notified.
  /**
    verify(edsResourceWatcher).onResourceChanged(
  public void doParse_returnsSuccessfully() {
    verifyResourceCount(subscribedTypeUrls, subscribedResourcesMetadata, CDS, cdsSize);
    call.verifyRequest(RDS, RDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(statusOrUpdate.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
    assertThat(statusOrUpdate.getValue().listener().filterChains()).hasSize(1);
        argThat(statusOr -> !statusOr.hasValue()

    verify(rdsResourceWatcher, Mockito.timeout(1000)).onResourceChanged(rdsUpdateCaptor.capture());
        List<String> downstreamNodes, @Nullable Integer maxActiveFaults, @Nullable Status status,
            .authorities(ImmutableMap.of(
                CertificateProviderInfo.create("file-watcher", ImmutableMap.<String, Object>of())))
    assertThat(cdsUpdate.edsServiceName()).isNull();
      // Check metric data.
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;
  }
        cdsResourceName, cdsResourceWatcher);
    assertThat(edsUpdate.clusterName).isEqualTo(edsResourceTwo);
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    // Check metric data.
    call.sendError(Status.UNAVAILABLE.withDescription(errorMsg).asException());
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);

            "Unsupported resource name: " + edsResourceNameWithWrongType + " for type: EDS"));
    };
        "C", Any.pack(mf.buildEdsCluster("C", "C.1", "round_robin", null, null, false, null,
    call.verifyRequestNack(CDS, cdsResourceName, "", "0000", NODE, errors);
            .build();
import io.grpc.ManagedChannel;
    assertThat(resourceDiscoveryCalls.poll()).isNull();
    };
  public void wrappedEdsResourceFound() {
  @Test
import com.google.protobuf.util.Durations;
   * and fail RPCs when LDS resource is deleted.
    verifyResourceMetadataRequested(LDS, ldsResourceName);
        ImmutableList.of(lbEndpointHealthy, lbEndpointEmpty, lbEndpointZeroWeight);
        Iterables.getOnlyElement(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
  @Rule
  @Test
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
        Any.pack(mf.buildEdsCluster("cluster-baz.googleapis.com", null, "round_robin", null, null,
    List<Any> clusters = ImmutableList.of(
   * @see <a
    verifyResourceMetadataAcked(CDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT);
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(failurePercentageEjection.requestVolume()).isEqualTo(100);
    verifyServerFailureCount(2, 1, xdsServerInfo.target());
    assertThat(cdsUpdate2.maxConcurrentRequests()).isNull();
   * CDS response containing OutlierDetection for a cluster.
    @Override
  public void ldsResourceUpdated() {
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
    Message listener =
        "Resource " + CDS_RESOURCE + " deleted from server");
    verifyResourceMetadataDoesNotExist(CDS, CDS_RESOURCE);

        "A.1", Any.pack(mf.buildClusterLoadAssignment("A.1", endpointsV1, dropOverloads)));
        cdsResourceWatcher);
    fakeClock.forwardNanos(10L);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    if (!ignoreResourceDeletion()) {
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(),
    xdsClient =
    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1,
  @Test
  @Test
      throws ResourceInvalidException {
  private void verifySubscribedResourcesMetadataSizes(
    fakeClock.forwardNanos(1000L);

    call.verifyRequest(RDS, RDS_RESOURCE, VERSION_1, "0000", NODE);
    StatusOr<CdsUpdate> capturedUpdate1 = cdsUpdateCaptor.getAllValues().get(1);
    callback_ReportServerConnection();
    verify(edsResourceWatcher).onResourceChanged(captor.capture());
                    LbEndpoint.create("172.44.2.2", 8000, 3,
    assertThat(faultConfig.faultDelay().percent().numerator()).isEqualTo(1000);
    ResourceMetadata metadata = awaitSubscribedResourcesMetadata().get(type).get(resourceName);
        Any.pack(mf.buildAggregateCluster(CDS_RESOURCE, "round_robin", null, null, candidates));
    // Failed to parse endpoint B

   * on empty response, and resume the normal work when LDS contains the listener again.
    verifyResourceMetadataAcked(CDS, resource, clusters.get(0), VERSION_1, TIME_INCREMENT);

        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(CDS_RESOURCE)));
 * Unless required by applicable law or agreed to in writing, software
    List<Message> endpointsV1 = ImmutableList.of(lbEndpointHealthy);
        timeoutTaskFilter = EDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER;
        "C.1", Any.pack(mf.buildClusterLoadAssignment("C.1", endpointsV1, dropOverloads)));
    // Final failure count is still 3.
    // {A, B, C} -> ACK, version 1
                    mf.buildVirtualHost(
        "A", Any.pack(mf.buildEdsCluster("A", "A.1", "round_robin", null, null, false, null,

    ArgumentCaptor<StatusOr<EdsUpdate>> edsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
    assertThat(statusOrUpdate.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
import static org.mockito.Mockito.verifyNoMoreInteractions;
    assertThat(receivedStatus.getDescription()).contains(expectedError);
    call.verifyRequestNack(CDS, CDS_RESOURCE, "", "0000", NODE, ImmutableList.of(errorMsg));
    assertThat(statusOrUpdate.hasValue()).isTrue();
            "Unsupported resource name: " + rdsResourceNameWithWrongType + " for type: RDS"));
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();

    verifyResourceMetadataAcked(EDS, "C.1", resourcesV11.get("C.1"), VERSION_1, TIME_INCREMENT * 2);
    List<String> subscribedResourceNames = ImmutableList.of("A", "B", "C");
    assertThat(status.getDescription()).isEqualTo(description);

    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
    verifyResourceMetadataAcked(CDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 3);

            "Unsupported resource name: " + cdsResourceNameWithWrongType + " for type: CDS"));
        List<String> errorMessages) {
  @Test
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "C.1", edsResourceWatcher);
    XdsClusterResource.validateOutlierDetection(
    latch.await(10, TimeUnit.SECONDS);

    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, updatedClusterLoadAssignment, VERSION_2,
    xdsClient.cancelXdsResourceWatch(XdsListenerResource.getInstance(), ldsResourceName,
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
        "B", Any.pack(mf.buildEdsCluster("B", "B.1", "round_robin", null, null, false, null,
    } else {
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
    verifyResourceMetadataRequested(RDS, "A");
    call.sendError(Status.UNKNOWN.asException());
    verifyNoInteractions(cdsResourceWatcher, anotherWatcher);
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_3, "0003");
    call.sendResponse(EDS, resourcesV1.values().asList(), VERSION_1, "0000");
    lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate3.lbPolicyConfig());
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, innerResource, VERSION_1, TIME_INCREMENT);
            mf.buildUpstreamTlsContext("secret1", "cert1"), "envoy.transport_sockets.bad", null,
            .authorities(ImmutableMap.of(
    verifyResourceMetadataRequested(RDS, "B");
  @Test
    protected void verifyRequest(
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(),
    // {C} -> does not exist
    protected abstract List<? extends Message> buildOpaqueRoutes(int num);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
   */

    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());
        ldsResourceWatcher);
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
    verify(ldsResourceWatcher).onResourceChanged(any());
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
    // {A} -> does not exist
    String rdsResourceName =
            false, null, "envoy.transport_sockets.tls", null, outlierDetectionXds)));

        "C", Any.pack(mf.buildClusterLoadAssignment("C", endpointsV3, dropOverloads)));
        timeProvider,
      throw new AssertionError(e);
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getValue();
    verifyServerFailureCount(1, 1, xdsServerInfo.target());
    // Initial CDS response.
    assertThat(statusOrUpdate.hasValue()).isTrue();

        boolean enableLrs, @Nullable Message upstreamTlsContext, String transportSocketName,

    call.sendResponse(LDS, resources, VERSION_1, "0000");
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
   */
        Node node, VerificationMode verificationMode) {
        mf.buildListenerWithApiListener(
        "RDS response Resource index 2 - can't decode RouteConfiguration: ");
    // {C.1} -> does not exist because {C} does not exist
    StatusOr<RdsUpdate> statusOrUpdate1 = rdsUpdateCaptor.getValue();
    call.sendResponse(RDS, resourcesV11.values().asList(), VERSION_1, "0000");
    assertThat(failurePercentageEjection).isNotNull();
    InOrder inOrder = inOrder(ldsResourceWatcher);
    edsWatcherInOrder.verify(edsResourceWatcher).onResourceChanged(
import io.grpc.internal.BackoffPolicy;
        "A", Any.pack(mf.buildEdsCluster("A", "A.1", "round_robin", null, null, false, null,
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());

            .servers(Collections.singletonList(xdsServerInfo))
            .build());
    rdsWatcherInOrder.verify(rdsResourceWatcher).onResourceChanged(
        ));
  }
        fakeClock.getScheduledExecutorService(),
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
        !statusOr.hasValue() && statusOr.getStatus().getDescription().contains(LDS_RESOURCE)));
        ImmutableList.<Message>of()));
        EDS.typeUrl());
    verify(edsResourceWatcher).onResourceChanged(any());
    call.sendResponse(LDS, resourcesV2.values().asList(), VERSION_2, "0001");
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
        eq(validResourceCount),
    Any clusterEds =
    assertThat(parsedListener.name()).isEqualTo(LISTENER_RESOURCE);
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerRds, VERSION_1, TIME_INCREMENT);

    int dnsHostPort = 443;
    call.sendResponse(CDS, clusterRingHash, VERSION_1, "0000");
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
        "B", Any.pack(mf.buildEdsCluster("B", "B.1", "round_robin", null, null, false, null,
    verifySubscribedResourcesMetadataSizes(2, 0, 0, 0);
  public void ldsResourceNotFound() {
import java.util.concurrent.atomic.AtomicBoolean;
        true, false, false);
    // CDS not changed.
import static io.grpc.StatusMatcher.statusHasCode;
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  }
        Any.pack(mf.buildEdsCluster(resource, null, "round_robin", null, null, true, null,
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    assertThat(statusOrUpdate.hasValue()).isTrue();
        break;
    // Check metric data.
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
import io.grpc.xds.client.XdsClientMetricReporter;

    @SuppressWarnings("unchecked")
            null, null, true,
    call.sendResponse(CDS, resourcesV2.values().asList(), VERSION_2, "0001");
    verify(rdsResourceWatcher, times(1)).onResourceChanged(any());
            mf.buildUpstreamTlsContext("cert-instance-name", "cert1"),
  @Test(expected = ResourceInvalidException.class)
        new TlsContextManagerImpl(bootstrapInfo),
import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
        TIME_INCREMENT);
        CDS.typeUrl());
  public void wrappedRdsResource() {
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
      long updateTimeNanos) {

import io.grpc.xds.client.LoadStatsManager2.ClusterDropStats;

    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
    @SuppressWarnings("unchecked")
   * When the fail_on_data_errors server feature is not present, the default behavior
    @SuppressWarnings("unchecked")
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "B", ldsResourceWatcher);
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    // Initial CDS response.
import io.envoyproxy.envoy.config.route.v3.FilterConfig;
    // Updated EDS response.
    call.verifyNoMoreRequest();
            .authorities(ImmutableMap.of(
    StatusOr<LdsUpdate> initialUpdate = ldsUpdateCaptor.getValue();
  }
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    // Server failed to return subscribed resource within expected time window.
  private XdsClientMetricReporter xdsClientMetricReporter;
                            .setWeight(UInt32Value.newBuilder().setValue(0)))

import static org.mockito.Mockito.verifyNoInteractions;

    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), edsResourceName,
  protected final BlockingDeque<DiscoveryRpcCall> resourceDiscoveryCalls =
  protected static boolean matchErrorDetail(
  }
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "C", ldsResourceWatcher);
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    assertThat(JsonUtil.getNumberAsLong(lbConfig.getRawConfigValue(), "maxRingSize")).isEqualTo(
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), rdsResourceName,
            .build();
    @Override
    String edsResourceNameWithWrongType =

    verifyResourceMetadataAcked(RDS, "C", resourcesV3.get("C"), VERSION_3, TIME_INCREMENT * 3);
  @SuppressWarnings("unchecked")

        xdsTransportFactory,
  protected final AtomicBoolean lrsEnded = new AtomicBoolean(true);
      callback_ReportServerConnection();
    // Empty CDS response should trigger an ambient error.

        RDS_RESOURCE, rdsResourceWatcher);
        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, null, "round_robin", null,
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
        .onResourceChanged(ldsUpdateCaptor.capture());
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    assertThat(cdsUpdate1.maxConcurrentRequests()).isNull();
    List<Any> routeConfigs = ImmutableList.of(FAILING_ANY, testRouteConfig, FAILING_ANY);
    // Empty LDS response deletes the listener.
      XdsResourceType<?> type, String resourceName, Any rawResource, String versionInfo,
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
        )));

    verifyResourceMetadataAcked(
    assertThat(error.getDescription()).isEqualTo(
    assertThat(statusOrUpdate.hasValue()).isTrue();
        argThat(statusOr -> !statusOr.hasValue()

    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    retryTask =
            "envoy.transport_sockets.tls", null, null));
                mf.buildHttpFilter("terminal", Any.pack(Router.newBuilder().build()), true))));
      throw new UnsupportedOperationException();

    verifyResourceMetadataNacked(LDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT,
    call.sendResponse(CDS, resourcesV1.values().asList(), VERSION_1, "0000");
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
  private ArgumentCaptor<StatusOr<RdsUpdate>> rdsUpdateCaptor;
    verifyServerConnection(1, false, xdsServerInfo.target());
  /**
    verify(ldsResourceWatcher, times(2)).onResourceChanged(ldsUpdateCaptor.capture());
      assertThat(lastValue.hasValue()).isTrue();
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    verifyStatusWithNodeId(statusOrUpdate.getStatus(), Code.UNAVAILABLE, errorMsg);
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getValue();
          ldsResourceWatcher);
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
        fakeClock.getScheduledExecutorService(),
        )),

    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();

  public void ldsResourceUpdated_withXdstpResourceName_witUnorderedContextParams() {
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), ldsResourceName,
import org.mockito.Captor;
    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
      ArgumentCaptor<StatusOr<LdsUpdate>> captor = ArgumentCaptor.forClass(StatusOr.class);
      XdsResourceType<T> type, String name, ResourceWatcher<T> watcher) {
    // Check metric data.
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterEds, VERSION_2, TIME_INCREMENT * 2);
        startResourceWatcher(XdsListenerResource.getInstance(), LISTENER_RESOURCE,
    verify(ldsResourceWatcher).onAmbientError(
    verify(cdsResourceWatcher).onResourceChanged(argThat(statusOr ->
  private void verifyResourceMetadataAcked(
    verifySubscribedResourcesMetadataSizes(0, 3, 0, 3);
    assertThat(parsedFilterChain.httpConnectionManager().rdsName())
    switch (type.typeName()) {
        ldsResourceWatcher);
    call.verifyNoMoreRequest();
        .servers(Collections.singletonList(xdsServerInfo))
    XdsClusterResource.validateOutlierDetection(
                                null, null, "cluster2", ImmutableList.<String>of(), 101, null, 503,
    fakeClock.forwardNanos(retryTask.getDelay(TimeUnit.NANOSECONDS));
    xdsClient = new XdsClientImpl(
    fakeClock.forwardNanos(1000L);
    ResourceWatcher<LdsUpdate> watcher = mock(ResourceWatcher.class);
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
        int defaultPriorityMaxRequests);
    StatusOr<CdsUpdate> capturedUpdate3 = watcher2Captor.getAllValues().get(1);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    call.sendResponse(EDS, resourcesV11.values().asList(), VERSION_1, "0000");

              .start());
    verifyStatusWithNodeId(cdsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, errorMsg);
  }
        "EDS response Resource index 0 - can't decode ClusterLoadAssignment: ",
  }
            timeProvider,
    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1,
    verifyStatusWithNodeId(cdsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, errorMsg);
    call.sendError(Status.UNAVAILABLE.withDescription(errorMsg).asException());
    verify(ldsResourceWatcher2, timeout(5000)).onResourceChanged(
        List<Message> lbEndpointList, int loadBalancingWeight, int priority);
    assertThat(statusOrUpdate.hasValue()).isTrue();
    call.sendResponse(LDS, Collections.singletonList(Any.pack(invalidListener)), VERSION_2, "0001");
    }
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
        ldsResourceWatcher);
        .pack(mf.buildEdsCluster(CDS_RESOURCE, "eds-cluster-foo.googleapis.com", "round_robin",
        clusterEds,
  public void ldsResourceUpdated_withXdstpResourceName_withEmptyAuthority() {
    verifyResourceMetadataRequested(RDS, "A.1");
  /**
            && statusOr.getStatus().getCode() == Status.Code.INVALID_ARGUMENT
    verifyResourceMetadataAcked(RDS, "C.1", resourcesV11.get("C.1"), VERSION_1, TIME_INCREMENT * 2);
      throw new UnsupportedOperationException();
    assertThat(statusOrUpdate.hasValue()).isTrue();
    callback_ReportServerConnection();
            .servers(Collections.singletonList(xdsServerInfo))
        ldsResourceWatcher);
    verifyServerConnection(3, true, xdsServerInfo.target());
  /**
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
    assertThat(cdsUpdate3.clusterName()).isEqualTo(cdsResourceTwo);
    // The response NACKed with errors indicating indices of the failed resources.
    for (VirtualHost vhost : rdsUpdate.virtualHosts) {
    }
    String errorMsg = "EDS response ClusterLoadAssignment"
    verifyGoldenListenerRds(statusOrUpdate.getValue());
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verifySubscribedResourcesMetadataSizes(3, 0, 3, 0);

        bootstrapInfo,

            Locality.create("region3", "zone3", "subzone3"),

    StatusOr<LdsUpdate> ldsStatusOr = ldsUpdateCaptor.getValue();
      xdsServer = cleanupRule.register(
    } catch (Exception e) {
      return buildLocalityLbEndpoints(region, zone, subZone, ImmutableList.of(lbEndpoint),
  }
    xdsClient.cancelXdsResourceWatch(XdsListenerResource.getInstance(),
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
    verifyResourceMetadataAcked(EDS, "A.1", resourcesV11.get("A.1"), VERSION_1, TIME_INCREMENT * 2);
        throws ResourceInvalidException {

    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
        TIME_INCREMENT * 2);
  }
    // EDS -> {A, B, C}, version 1
        "B", Any.pack(mf.buildListenerWithApiListenerForRds("B", "B.3")),

    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
            .build());
          throws ResourceInvalidException {
   * When ignore_resource_deletion server feature is on, xDS client should keep the deleted cluster
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "A", ldsResourceWatcher);
        )),

        Collections.singletonList(mf.buildTerminalFilter()));
    // {C} -> does not exist
import org.junit.runner.RunWith;
    // {A, B, C} -> ACK, version 1
      assertWithMessage(name + "failedDetails line " + i).that(errors.get(i))
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), cdsResourceTwo, watcher2);
    // Management server becomes unreachable again. This is on a new stream, so error propagates.

        EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1, TIME_INCREMENT);
    verify(watcher).onResourceChanged(argThat(
    verify(watcher1, times(2)).onResourceChanged(watcher1Captor.capture());
    // Initial CDS response.
    ResourceWatcher<CdsUpdate> watcher1 = mock(ResourceWatcher.class);

    List<String> subscribedResourceNames = ImmutableList.of("A", "B", "C");

  }
    call.verifyRequestNack(CDS, CDS_RESOURCE, "", "0000", NODE, ImmutableList.of(
    if (!ignoreResourceDeletion()) {
        XdsClusterResource.getInstance(),
    // Set failOnDataErrors to false for this test case.
      verifyResourceMetadataAcked(LDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
    // Empty CDS response deletes the cluster.

    assertThat(cdsUpdate.prioritizedClusterNames()).containsExactlyElementsIn(candidates).inOrder();
  }
    // With the reverted logic, the first error is suppressed because a response was received.
    verify(ldsResourceWatcher, times(2)).onAmbientError(statusCaptor.capture());
    assertThat(cdsUpdate.maxConcurrentRequests()).isNull();
            null, null, true,
        ArgumentCaptor.forClass(StatusOr.class);
   */
        errorsV2, true);
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.EDS);
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),

  @Test
    ArgumentCaptor<StatusOr<CdsUpdate>> cdsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
        timeProvider,
    verifyResourceMetadataAcked(RDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
import io.grpc.ChannelCredentials;
    verifySubscribedResourcesMetadataSizes(0, 0, 2, 0);
    assertThat(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();

        Bootstrapper.BootstrapInfo.builder()
        "B.1", Any.pack(mf.buildClusterLoadAssignment("B.1", endpointsV1, dropOverloads)),
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
                "",
import org.junit.Before;
    // The response NACKed with errors indicating indices of the failed resources.
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    fakeClock.forwardNanos(100L);
        xdsTransportFactory,
  private boolean originalEnableLeastRequest;
  public void serverSideListenerNotFound() {
        "RDS response RouteConfiguration \'route-configuration.googleapis.com\' validation error: "
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
    assertThat(rdsStatusOr.hasValue()).isFalse();
  public void rdsResourceDeletedByLdsApiListener() {
    protected void verifyRequest(
    call.verifyRequest(EDS, EDS_RESOURCE, "", "", NODE);
    // Check metric data.
  @Mock
        ldsResourceWatcher);
    String edsService = "eds-service-bar.googleapis.com";
    assertThat(ldsResourceTimeout.isCancelled()).isTrue();
    verifyGoldenListenerVhosts(ldsUpdateCaptor.getValue().getValue());
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, edsResourceWatcher);
        ImmutableList.<Message>of()));
        cdsResourceWatcher);
        .setMaxEjectionPercent(UInt32Value.of(101)).build();
    call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");


                mf.buildHttpFilter("irrelevant", null, true),
        OutlierDetection.newBuilder().setMaxEjectionTime(Duration.newBuilder().setSeconds(-1))
  @Test
        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/cluster1";
                AuthorityInfo.create(
      new FakeClock.TaskFilter() {
            "round_robin", null, null, false, null, "envoy.transport_sockets.tls", null, null));
        VERSION_2, TIME_INCREMENT * 2, errorsV2, true);
    assertThat(rdsStatusOr.hasValue()).isFalse();
  /** Verify the resource requested, but not updated. */
    final Any okClusterRoundRobin =
        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, "eds-cluster-foo.googleapis.com", "round_robin",
  public void serverFailureMetricReport() {
        Thread.currentThread().interrupt();
    verifyStatusWithNodeId(rdsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, "");
   * is to treat a resource deletion as an ambient error and preserve the cached resource.
        fakeClock.getStopwatchSupplier(),

    assertThat(ldsStatusOr.hasValue()).isFalse();

    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "A", cdsResourceWatcher);
    ResourceWatcher<CdsUpdate> watcher = mock(ResourceWatcher.class);
    call.sendResponse(CDS, clusterCircuitBreakers, VERSION_1, "0000");
    verify(rdsResourceWatcher).onResourceChanged(
    statusOrUpdate = ldsUpdateCaptor.getValue();
    call.sendResponse(CDS, resources, VERSION_1, "0000");
import io.grpc.xds.Endpoints.LocalityLbEndpoints;
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
        rdsResourceWatcher);
  @Mock
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    String expectedError = "LDS response Listener '" + LDS_RESOURCE + "' validation error";
  public void serverSideListenerResponseErrorHandling_badTransportSocketName() {
    // The control plane can send an updated response for the empty subscription list, with a new
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
      XdsResourceType<?> type, String resourceName, Any rawResource, ResourceMetadataStatus status,
  public void cdsResponseErrorHandling_badTransportSocketName() {
  }
    StatusOr<LdsUpdate> cachedError = secondErrorCaptor.getValue();
    InOrder inOrder = inOrder(ldsResourceWatcher);

        mf.buildLocalityLbEndpoints("region1", "zone1", "subzone1",
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "B", edsResourceWatcher);
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 3);
    // Client sends an ACK LDS request.

        "B.1", Any.pack(mf.buildRouteConfiguration("B.1", vhostsV1)),
        )));
    assertThat(cdsUpdate2.lrsServerInfo()).isEqualTo(xdsServerInfo);
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), RDS.typeUrl());
    call.verifyNoMoreRequest();
    assertThat(failurePercentageEjection.minimumHosts()).isEqualTo(100);
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(),
    ResourceWatcher<RdsUpdate> watcher = mock(ResourceWatcher.class);
        new TlsContextManagerImpl(bootstrapInfo),
import io.grpc.BindableService;
  public void resourceTimerIsTransientError_schedulesExtendedTimeout() {
    // released.
    verifyResourceMetadataRequested(LDS, "C");
    List<String> errors = ImmutableList.of(
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.EDS);
    ldsWatcherInOrder.verify(ldsResourceWatcher).onResourceChanged(
        )),
        backoffPolicyProvider,
  /**
    Any innerResource = Any.pack(mf.buildListenerWithApiListener("random_name" /* name */,
            "envoy.transport_sockets.tls", null, null
        + "transport-socket with name envoy.transport_sockets.bad not supported.";
    ScheduledTask ldsResourceTimeout =
        eq(resourceType));
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    BootstrapInfo bootstrapInfo =
    Any testListenerVhosts2 = Any.pack(mf.buildListenerWithApiListener(LDS_RESOURCE,
    // Client sent an ACK CDS request.
                mf.buildLbEndpoint("172.44.2.3", 8080, "healthy", 10, "endpoint-host-name"), 2, 1)
  @Test
    Map<String, XdsResourceType<?>> subscribedTypeUrls =
    // Metadata of both listeners is stored.
        TIME_INCREMENT * 2);
    verifyResourceMetadataAcked(EDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
        )),
    List<Any> clusters = ImmutableList.of(
                2, 0, ImmutableMap.of()));

    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(call).isNotNull();
    protected abstract Message buildHttpConnectionManagerFilter(
                "do not care",
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
  public void serverSideListenerFound() {
    GrpcXdsClientImplTestBase.DiscoveryRpcCall call =
    Message leastRequestConfig = mf.buildLeastRequestLbConfig(3);
    }
    call.sendResponse(RDS, routeConfigTwo, VERSION_2, "0002");
      // When resource deletion is disabled, {A} stays ACKed in the previous version VERSION_2.

    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(10L);

        Any.pack(mf.buildLogicalDnsCluster("cluster-bar.googleapis.com",
  protected MessageFactory mf;
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    // Management server closes the RPC stream before sending any response.
        )),
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    }
  public void cdsResponseErrorHandling_subscribedResourceInvalid() {
    Any resource = Any.pack(StringValue.newBuilder().setValue("resource1").build());
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, edsResourceWatcher);
        ImmutableList.<Message>of()));
   * and fail RPCs when CDS resource is deleted.
// necessary. Still keep it for future version usage. Remove if too much trouble to maintain.
import com.google.common.collect.ImmutableList;
    // Initial LDS response.
  public void cancelResourceWatcherNotRemoveUrlSubscribers() {
    verifyResourceMetadataAcked(RDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);


                    ImmutableList.of(Bootstrapper.ServerInfo.create(
    Status error = capturedUpdate.getStatus();
        Any.pack(mf.buildLogicalDnsCluster("cluster-bar.googleapis.com",
    verifyServerConnection(1, false, xdsServerInfo.target());
        new TlsContextManagerImpl(bootstrapInfo),
    verify(cdsResourceWatcher, times(1)).onResourceChanged(any());
import static org.mockito.Mockito.verify;
        ldsResourceWatcher);
    xdsClient.cancelXdsResourceWatch(XdsListenerResource.getInstance(), LDS_RESOURCE + "1",
        timeoutResource,
    call.sendResponse(RDS, resources, VERSION_1, "0000");
    assertThat(ldsUpdate.httpConnectionManager().httpFilterConfigs().get(0).name)

    verify(ldsResourceWatcher, times(2)).onResourceChanged(ldsUpdateCaptor.capture());

    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    assertThat(call3).isNotNull();
        "xdstp://unknown.example.com/envoy.config.endpoint.v3.ClusterLoadAssignment/cluster1";
    verifyResourceMetadataRequested(CDS, "C");
    ImmutableMap<String, Any> resourcesV3 = ImmutableMap.of(
        argThat(statusOr -> !statusOr.hasValue()
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterRingHash, VERSION_1, TIME_INCREMENT);
    @Override
  private ArgumentCaptor<StatusOr<CdsUpdate>> cdsUpdateCaptor;


    assertThat(resourceDiscoveryCalls.poll()).isNull();
    Any resource = Any.pack(StringValue.newBuilder().setValue("resource1").build());
    assertThat(capturedUpdate2.hasValue()).isTrue();
        backoffPolicyProvider,
    BootstrapInfo bootstrapInfo =
        Collections.singletonList(expectedError));
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
    call.verifyRequest(LDS, ImmutableList.of(LDS_RESOURCE, ldsResourceTwo), "", "", NODE);

    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());

        xdsClientMetricReporter);
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B
    verifyResourceMetadataAcked(
    fakeClock.forwardNanos(1000L); // Make sure retry isn't based on stopwatch 0
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verify(cdsResourceWatcher, times(1)).onResourceChanged(cdsUpdateCaptor.capture());
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
    assertThat(faultConfig.maxActiveFaults()).isEqualTo(101);
        @Nullable String rdsName, @Nullable Message routeConfig, List<Message> httpFilters);

                        null),
    // Setup xdsClient to fail on stream creation
import io.grpc.xds.client.Bootstrapper;
   */
    assertThat(initialUpdate.hasValue()).isTrue();
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts2, VERSION_2,
    assertThat(faultConfig.faultDelay()).isNull();
  @Test
    ClusterDropStats dropStats = xdsClient.addClusterDropStats(xdsServerInfo, clusterName, null);
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);

    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
  private static final String NODE_ID = "cool-node-id";
    // Client sent an ACK CDS request.


            mf.buildLbEndpoint("172.44.2.2", 8000, "unknown", 3, "endpoint-host-name"), 2, 0)),

    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
            .node(NODE)
    clusters = ImmutableList.of(
    assertThat(capturedUpdate.hasValue()).isFalse();
  }
          statusOr -> statusOr.getStatus().getDescription().contains(LDS_RESOURCE)));
    verify(watcher2, times(2)).onResourceChanged(watcher2Captor.capture());
                        mf.buildDropOverload("lb", 200),
  }
  private final TimeProvider timeProvider = new TimeProvider() {
        argThat(statusOr -> !statusOr.hasValue()
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
  public void doParse_throwsError_resourceInvalid() throws Exception {
    call.sendResponse(LDS, listeners, "63", "3242");
        .isTrue();
    UpdateFailureState errorState = resourceMetadata.getErrorState();
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "A", cdsResourceWatcher);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
import org.mockito.stubbing.Answer;
                            .setName("cluster-foo")
  public void cdsResponseWithEmptyAggregateCluster() {
  }
    }).start();

    verify(edsWatcher, times(1)).onResourceChanged(edsUpdateCaptor.capture());
            .servers(Collections.singletonList(xdsServerInfo))
        rdsResourceName, rdsResourceWatcher);
  private BackoffPolicy backoffPolicy1;

    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1,
        EDS, resource, clusterLoadAssignments.get(1), VERSION_1, TIME_INCREMENT * 2);  // no change
    call.verifyRequest(CDS, CDS_RESOURCE, "", "", NODE);
    verifyResourceMetadataAcked(CDS, resource, clusters.get(0), VERSION_1, TIME_INCREMENT);
    rdsWatcherInOrder.verify(rdsResourceWatcher).onAmbientError(
    call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getValue();
    verifyNoInteractions(ldsResourceWatcher);
    call.verifyRequest(
        .isEqualTo(failedVersion);
    dropStats.release();
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_2, "0001", NODE);
            .build();
      verifyRequest(type, ImmutableList.of(resource), versionInfo, nonce, node);

    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    call.sendResponse(LDS, listeners, "63", "3242");
    @Override
    StatusOr<LdsUpdate> initialError = errorCaptor.getValue();
    lbEndpointHealthy =
    // RDS -> {A, B, C}, version 1
        MessagePrinter.INSTANCE,
    } else {

    String errorMsg = "my fault";
        ldsResourceWatcher);
    GrpcXdsClientImplTestBase.DiscoveryRpcCall call =
    verify(rdsResourceWatcher).onResourceChanged(any());
    verifyResourceMetadataDoesNotExist(CDS, cdsResourceTwo);
        "Resource " + LDS_RESOURCE + " deleted from server");
    fakeClock.forwardNanos(1000L);
    inOrder.verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());

  @SuppressWarnings("unchecked")
    packedListener =
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_3, "0003", NODE);
    // Currently load reporting continues (with empty stats) even if all stats objects have been
    InOrder inOrder = inOrder(ldsResourceWatcher);
    protected void verifyNoMoreRequest() {
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusters.get(0), VERSION_1, TIME_INCREMENT);
  @Test(expected = ResourceInvalidException.class)
import com.google.protobuf.UInt32Value;
    xdsClient = new XdsClientImpl(
            .getCaCertificateProviderInstance();
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    List<String> subscribedResourceNames = ImmutableList.of("A", "B", "C");
  public void cdsResourceDeleted_ignoreResourceDeletion() {
 * you may not use this file except in compliance with the License.
    assertThat(edsUpdate.clusterName).isEqualTo(EDS_RESOURCE);
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
                    mf.buildVirtualHost(
    protected abstract Message buildAggregateCluster(String clusterName, String lbPolicy,
   */
    Any listener = Any.pack(mf.buildListenerWithApiListener("bar.googleapis.com",
  private static final long TIME_INCREMENT = TimeUnit.SECONDS.toNanos(1);
    public XdsTransport create(ServerInfo serverInfo) {
    call.sendError(Status.UNAVAILABLE.asException());
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "A.1", edsResourceWatcher);
    verifyResourceMetadataNacked(CDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT,
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    verifyResourceMetadataRequested(LDS, ldsResourceName);
    retryTask =
        "EDS response Resource index 0 - can't decode ClusterLoadAssignment: ",
    verifyNoMoreInteractions(watcher1, watcher2);
    CountDownLatch latch = new CountDownLatch(1);
  private ServerConnectionCallback serverConnectionCallback;
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(),
  /**
        argThat(status -> status.getCode() == Code.UNAVAILABLE));
    assertThat(call).isNotNull();
        "Timed out waiting for resource " + timeoutResource + " from xDS server");
            + expectedErrorDetail);

            .certProviders(ImmutableMap.of())
  private void verifyStatusWithNodeId(Status status, Code expectedCode, String expectedMsg) {
    retryTask =
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());

        RDS_RESOURCE, rdsResourceWatcher);

    // Now, verify the watchers are notified as expected.
        + "io.grpc.xds.client.XdsResourceType$ResourceInvalidException: "
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
        cdsResourceWatcher);
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
                "",
    call.sendResponse(LDS, mf.buildWrappedResource(testListenerVhosts), VERSION_1, "0000");
      "grpc/server?xds.resource.listening_address=0.0.0.0:7000";
    call.verifyRequestNack(LDS, LDS_RESOURCE, "", "0000", NODE, ImmutableList.of(
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
    // Now we switch to ring hash so the watcher should be notified.
    call.sendResponse(LDS, listeners, "0", "0000");
    // The Windows CI takes ~11 seconds to resolve "doesnotexist.invalid.". That seems broken, since
      if (!errors.get(i).startsWith(expectedMessages.get(i))) {
            AuthorityInfo.create(

  private void verifyResourceValidInvalidCount(int times, long validResourceCount,
    verifyStatusWithNodeId(cdsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, errorMsg);
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
        statusOr.getStatus().getDescription().contains(cdsResourceTwo)));
    // RDS -> {A.1, B.1, C.1}, version 1
    assertThat(receivedStatuses).hasSize(2);



    String ldsResourceNameWithUnorderedContextParams =

        "cert1", "cert2", false);
    call.verifyRequest(CDS, CDS_RESOURCE, "", "", NODE);
        fakeClock.getScheduledExecutorService(),
  }
        ImmutableList.of("RDS response RouteConfiguration 'B' validation error: ");
  }
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
   */

  private ResourceMetadata verifyResourceMetadata(

        RDS, rdsResourceName, "", "0000", NODE,
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
      @Override
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
        argThat(statusOr -> !statusOr.hasValue()
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B
        .setFailurePercentageMinimumHosts(UInt32Value.of(100))
  @Test

    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 0);
/*
        "A", Any.pack(mf.buildListenerWithApiListenerForRds("A", "A.1")),
import io.grpc.xds.FaultConfig.FractionalPercent.DenominatorType;
   * Tests a subscribed EDS resource transitioned to and from the invalid state.

            && statusOr.getStatus().getCode() == Status.Code.NOT_FOUND));
    assertThat(cdsResourceTimeout.isCancelled()).isTrue();
    Status error = statusOr.getStatus();
        String lbPolicy, @Nullable Message ringHashLbConfig, @Nullable Message leastRequestLbConfig,
  public void cachedLdsResource_absent() {
        return new GrpcXdsTransport(channelForEmptyAuthority);
                    ImmutableList.of(Bootstrapper.ServerInfo.create(

    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerRds, VERSION_1, TIME_INCREMENT);
  }
    List<Any> resources = ImmutableList.of(zeroWeightSum);
  @Test

        "C.1", Any.pack(mf.buildRouteConfiguration("C.1", vhostsV1)));
    assertThat(parsedListener.defaultFilterChain()).isNull();
        type, resourceName, null, ResourceMetadataStatus.DOES_NOT_EXIST, "", 0, false);
                CertificateProviderInfo.create("file-watcher", ImmutableMap.of())))
    verifyResourceMetadataAcked(LDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);

  }
  private XdsTransportFactory xdsTransportFactory = new XdsTransportFactory() {
        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(CDS_RESOURCE)));
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(channelForCustomAuthority).isNotNull();
        RDS_RESOURCE, rdsResourceWatcher);
      awaitSubscribedResourcesMetadata() {
                "xdstp:///envoy.config.listener.v3.Listener/%s",
        new TlsContextManagerImpl(bootstrapInfo),
    // Failed to parse endpoint B
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), edsResourceTwo, watcher2);
        statusOr -> !statusOr.hasValue() && statusOr.getStatus().getDescription()
 *
        ));
        .pack(mf.buildEdsCluster(CDS_RESOURCE, "eds-cluster-foo.googleapis.com", "round_robin",
        Any.pack(mf.buildRouteConfiguration(RDS_RESOURCE, mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
      };
        cdsResourceWatcher);
import com.google.common.base.Splitter;
    call.verifyRequest(CDS, Arrays.asList(CDS_RESOURCE, anotherCdsResource), "", "", NODE);
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_2, "0001", NODE);
    CdsUpdate cdsUpdate2 = capturedUpdate2.getValue();

    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    // Second update to least request should not result in watcher being notified.


    verifyGoldenRouteConfig(statusOrUpdate.getValue());
  @Test
    List<String> errorsV2 = ImmutableList.of("CDS response Cluster 'B' validation error: ");
        hcmFilter);
        EDS_RESOURCE, edsResourceWatcher);
        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, "eds-cluster-foo.googleapis.com", "round_robin",
    // {A.1} -> version 1
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    assertThat(channelForCustomAuthority).isNotNull();
    // RDS -> {A, B}, version 1
    // Resulting metadata unchanged because the response has no identifiable subscribed resources.
        "C", Any.pack(mf.buildClusterLoadAssignment("C", endpointsV1, dropOverloads)));
    EdsUpdate edsUpdate = statusOrUpdate.getValue();
    protected void verifyRequest(
  private Answer<Void> blockUpdate(CyclicBarrier barrier) {
    Any testEdsConfig = Any.pack(mf.buildClusterLoadAssignment(
    rdsWatcherInOrder.verify(rdsResourceWatcher).onResourceChanged(
          return command.toString().contains(CDS.toString());
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
    assertThat(statusOrUpdate.hasValue()).isTrue();
        EDS, resource, clusterLoadAssignments.get(1), VERSION_1, TIME_INCREMENT * 2);

    assertThat(failurePercentageEjection.threshold()).isEqualTo(100);
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
        .setSuccessRateRequestVolume(UInt32Value.of(100))
      // Check metric data.
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
    assertThat(cdsUpdate.upstreamTlsContext()).isNull();
    String edsService = "eds-service-bar.googleapis.com";
        argThat(statusOr -> !statusOr.hasValue()
    call.sendResponse(CDS, clusters, VERSION_2, "0001");
import io.grpc.xds.Endpoints.DropOverload;

      throw new IllegalArgumentException("Can not create channel for " + serverInfo);
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
            "envoy.transport_sockets.tls", null, null
    assertThat(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
        RDS_RESOURCE, rdsResourceWatcher);
    List<Any> clusters = ImmutableList.of(
        @Nullable Long delayNanos, @Nullable Integer delayRate, String upstreamCluster,
  }
   * @see <a
        "xdstp://authority.xds.com/envoy.config.endpoint.v3.ClusterLoadAssignment/cluster1";
      // The inbound RPC finishes and closes its context. The outbound RPC's control plane RPC
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, watcher);
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
    @Override
   * Verifies the LDS update against the golden Listener with RDS name {@link #testListenerRds}.
    call.verifyRequest(LDS, LDS_RESOURCE, "", "", NODE);
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
  @Test
    new Thread(() -> {
      // so you cannot rely on the logic being single threaded.  The timeout() in verifyRequest
    // Retry after backoff.
    call.sendResponse(RDS, routeConfigs, VERSION_1, "0000");
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
            .contains(expectedErrorDetail)));
    assertThat(
    verify(xdsClientMetricReporter, times(times)).reportResourceUpdates(
    List<Any> clusters = ImmutableList.of(FAILING_ANY, testClusterRoundRobin);
    // LDS -> {A, B}, version 2
    public StringUpdate(String value) {
    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
    assertThat(cdsUpdate.lrsServerInfo()).isNull();
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
import io.grpc.internal.FakeClock.TaskFilter;
  @Test
  @Test
    call.verifyRequestNack(CDS, subscribedResourceNames, VERSION_1, "0001", NODE, errorsV2);
    call.verifyRequest(CDS, CDS_RESOURCE, "", "", NODE);
    assertThat(ldsUpdateCaptor.getValue().hasValue()).isTrue();
  public void rdsResponseErrorHandling_someResourcesFailedUnpack() {
    call.verifyRequestNack(CDS, CDS_RESOURCE, "", "0000", NODE, ImmutableList.of(errorMsg));
  }
import io.envoyproxy.envoy.config.cluster.v3.OutlierDetection;
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
        "C.1", Any.pack(mf.buildClusterLoadAssignment("C.1", endpointsV1, dropOverloads)));
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
  public void ldsResponseErrorHandling_subscribedResourceInvalid_withDataErrorHandlingEnabled() {
      return "type.googleapis.com/google.protobuf.StringValue";
  private XdsClientImpl xdsClient;
    ArgumentCaptor<StatusOr<CdsUpdate>> cdsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
    }
    // See more test on LoadReportClientTest.java
            .setRoute(routeAction)
    verifyResourceMetadataRequested(EDS, "A.1");
    @Override
      Map<XdsResourceType<?>, Map<String, ResourceMetadata>> subscribedResourcesMetadata,
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B
        "ADS stream closed with OK before receiving a response");
        }
    verify(ldsResourceWatcher2, timeout(5000)).onAmbientError(
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    assertThat(edsUpdate.dropPolicies).isEmpty();
    // Empty CDS response deletes the cluster and fails RPCs.
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
            ),
    lrsCall.verifyNextReportClusters(Collections.singletonList(new String[]{clusterName, null}));
        ));
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
import org.mockito.junit.MockitoJUnit;
    StatusOr<CdsUpdate> statusOr = statusOrCaptor.getValue();
  private Any testListenerVhosts;

    statusOrUpdate = edsUpdateCaptor.getValue();
        cdsResourceWatcher);

  @Test
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerRds, VERSION_1, TIME_INCREMENT);

    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
                && status.getDescription().contains("LDS response Listener 'B' validation error")))
    XdsClusterResource.validateOutlierDetection(
        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(CDS_RESOURCE)));
    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(200L);
        .hasSize(VHOST_SIZE + 1);
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, ignoreResourceDeletion(),
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);

    fakeClock.runDueTasks();
    // Management server closes the RPC stream before sending any response.
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(),
    XdsClusterResource.validateOutlierDetection(

    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
  @Test
    // We verify that no error callbacks are invoked at this point.
      case "LDS":
        argThat(statusOr -> !statusOr.hasValue()
    @SuppressWarnings("unchecked")
  public void cdsResourceDeleted() {

      new TaskFilter() {
    Status receivedStatus = statusCaptor.getValue();
        edsResourceWatcher);
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(parsedListener.filterChains()).hasSize(1);
            "dns-service-bar.googleapis.com", 443, "round_robin", null, null, false, null, null)),
            ldsResourceWatcher);
    // {A, B, C} -> ACK, version 1
  protected abstract static class LrsRpcCall {

    assertThat(statusOrUpdate.hasValue()).isTrue();

  }

    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
        OutlierDetection.newBuilder().setInterval(Duration.newBuilder().setSeconds(Long.MAX_VALUE))
          return command.toString().contains("RpcRetryTask");
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getValue();
        XdsResourceType<?> type, List<Any> resources, String versionInfo, String nonce) {
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), ldsResourceName,
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    XdsStringResource resourceType = new XdsStringResource() {
    call.sendError(Status.UNAVAILABLE.asException());
    verifyResourceMetadataAcked(RDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    inOrder.verify(ldsResourceWatcher).onAmbientError(statusCaptor.capture());
    fakeClock.runDueTasks();
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_2, "0001", NODE);
        ldsResourceWatcher);
   */
      return Objects.hash(value);
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
        public boolean shouldAccept(Runnable command) {
            "envoy.transport_sockets.tls", null, null
import org.mockito.Mock;
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
    verify(cdsResourceWatcher, times(1)).onResourceChanged(cdsUpdateCaptor.capture());

    call = resourceDiscoveryCalls.poll();
    }
        bootstrapInfo,

              InProcessChannelBuilder.forName(serverName).directExecutor().build());
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
  public void cdsResponseWithInvalidOutlierDetectionNacks() {
    call.sendResponse(EDS, updatedClusterLoadAssignment, VERSION_2, "0001");
    call.verifyRequest(EDS, "A.1", VERSION_1, "0000", NODE);
    lrsService = createLrsService();
    assertThat(statusOrUpdate.hasValue()).isTrue();

        Bootstrapper.BootstrapInfo.builder()
    BootstrapInfo bootstrapInfo =
    assertThat(call).isNotNull();
      return xdsClient.getSubscribedResourcesMetadataSnapshot().get(20, TimeUnit.SECONDS);
        }
  }
    return true;
    return call;
    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
        VERSION_1, TIME_INCREMENT, errorsV1, false);
        true, false, false);
    verify(watcher1, times(2)).onResourceChanged(ldsUpdateCaptor.capture());
  @Test
    call.verifyRequest(RDS, RDS_RESOURCE, VERSION_1, "0000", NODE);


   */
    assertThat(cdsUpdate.lrsServerInfo()).isNull();
        .onResourceChanged(argThat(statusOr -> statusOr.hasValue()));
    // {C} -> does not exist
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
import io.grpc.StatusOr;
        xdsTransportFactory,
  @Test
    call.verifyRequestNack(LDS, LISTENER_RESOURCE, "", "0000", NODE, ImmutableList.of(
    call.verifyRequest(EDS, EDS_RESOURCE, "", "", NODE);
import org.junit.After;
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    XdsClusterResource.enableLeastRequest = true;

    }
        RDS_RESOURCE, rdsResourceWatcher);
    }
        "A", Any.pack(mf.buildEdsCluster("A", "A.2", "round_robin", null, null, false, null,


   */
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "B", ldsResourceWatcher);
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");

    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    assertThat(status.getCode()).isEqualTo(expectedCode);
    // {A.1} -> version 1
        cdsUpdate.upstreamTlsContext().getCommonTlsContext().getCombinedValidationContext()
    // Check metric data.
  }

        Any.pack(mf.buildListenerWithFilterChain(LISTENER_RESOURCE, 7000, "0.0.0.0", filterChain));
            && statusOr.getStatus().getDescription().contains(edsResourceTwo)));
    // message not processed due to flow control
  public void validateOutlierDetection_invalidInterval() throws ResourceInvalidException {
        CDS_RESOURCE, cdsResourceWatcher);
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
    verifyResourceMetadataAcked(LDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
  }
        TIME_INCREMENT);
    assertThat(call).isNotNull();
import org.junit.Rule;
    // file. Assume localhost doesn't speak HTTP/2 on the finger port
    call.sendResponse(RDS, routeConfigs, "5", "6764");

  public void edsResponseErrorHandling_someResourcesFailedUnpack() {
        .isEqualTo(RouterFilter.ROUTER_CONFIG);
  @Test
  }
  private ManagedChannel channel;
  public void rdsResponseErrorHandling_allResourcesFailedUnpack() {
import io.grpc.xds.internal.security.TlsContextManagerImpl;
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
        EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1, TIME_INCREMENT);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
   * CDS response containing UpstreamTlsContext for a cluster.
    String cdsResourceTwo = "cluster-bar.googleapis.com";
    call.verifyRequest(LDS, LDS_RESOURCE, "63", "", NODE);
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,

    // RDS -> {A, B}, version 2
    List<String> errors = ImmutableList.of(
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterEds, VERSION_1, TIME_INCREMENT);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    xdsClient = new XdsClientImpl(
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "B", cdsResourceWatcher);
        argThat(status -> status.getCode() == Code.UNAVAILABLE));
    assertThat(rdsResourceTimeout.isCancelled()).isTrue();
   * When fail_on_data_errors server feature is on, xDS client should delete the cached cluster
            "envoy.transport_sockets.tls", null, null
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    assertThat(statusOrUpdate.hasValue()).isTrue();
    assertThat(cdsUpdateCaptor.getValue().getValue().edsServiceName()).isNull();
      }
    assertThat(cdsUpdate3.upstreamTlsContext()).isNull();
        EDS, edsResourceTwo, clusterLoadAssignmentTwo, VERSION_2, TIME_INCREMENT * 2);
                WeightedCluster.newBuilder()
import io.grpc.Status;
    ResourceMetadata resourceMetadata =
      verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
    call.verifyRequest(RDS, RDS_RESOURCE, "", "", NODE);
    // Initial CDS response.
            "envoy.transport_sockets.tls", null, null
    lbEndpointEmpty =
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
  public void edsResponseErrorHandling_allResourcesFailedUnpack() {
          InProcessServerBuilder
        "A", Any.pack(mf.buildEdsCluster("A", "A.1", "round_robin", null, null, false, null,
    verify(watcher1, times(2)).onResourceChanged(edsUpdateCaptor.capture());
    // Management server sends back CDS response with UpstreamTlsContext.
    public final String value;
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_2, "0001", NODE);
        "A", Any.pack(mf.buildClusterLoadAssignment("A", endpointsV2, dropOverloads)),
    verifyGoldenListenerRds(statusOrUpdate.getValue());
    hcmFilter = mf.buildHttpConnectionManagerFilter(
  }
    call.verifyRequest(type, Collections.singletonList(name), "", "", NODE);
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
      return false;
            null, null, true,
    protected abstract Any buildHttpFaultTypedConfig(
        ImmutableList.of()));
import org.mockito.Mockito;
    protected void verifyRequestNack(
    call.sendResponse(EDS, mf.buildWrappedResource(testClusterLoadAssignment), VERSION_1, "0000");
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
   *     A40-csds-support.md</a>
    XdsStringResource resourceType = new XdsStringResource() {
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
        break;
    verifyGoldenListenerVhosts(initialUpdate.getValue());
  }

    Any resource = Any.pack(StringValue.newBuilder().setValue("resource1").build());
import io.grpc.xds.client.Bootstrapper.AuthorityInfo;
      throw new UnsupportedOperationException();
    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(100L);
  public void rdsResponseErrorHandling_subscribedResourceInvalid() {
import io.grpc.xds.client.XdsResourceType;
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,
    Any clusterDns =
      ));
        xdsTransportFactory,
        ldsResourceWatcher);
      verify(ldsResourceWatcher, timeout(1000).atLeast(2)).onResourceChanged(captor.capture());
  }
        mf.buildListenerWithFilterChain(LISTENER_RESOURCE, 7000, "0.0.0.0", filterChain);
    call.sendResponse(LDS, resourcesV1.values().asList(), VERSION_1, "0000");
            .build();
    assertThat(resourceDiscoveryCalls.poll()).isNull();
   * the expected number of times with the expected values for valid resource count, invalid
    call.sendResponse(LDS, resourcesV3.values().asList(), VERSION_3, "0002");

import static com.google.common.truth.Truth.assertWithMessage;
    // stats object released.
    List<Any> resources = ImmutableList.of(FAILING_ANY, testClusterRoundRobin, FAILING_ANY);
    assertThat(channelForCustomAuthority).isNotNull();
    verifyServerConnection(2, true, xdsServerInfo.target());
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
  };
      @Override
    } else {
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    // RDS -> {B, C} version 3
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());

    // Failure count does NOT increase.
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, cdsResourceWatcher);
    call.sendResponse(CDS, testClusterConfig, VERSION_1, "0000");
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
        "route-foo.googleapis.com", null,

  }
   *
    assertThat(cdsUpdate.upstreamTlsContext()).isNull();
      List<String> failedDetails, boolean cached) {

            .servers(Collections.singletonList(xdsServerInfo))
      cancellableContext.close();
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
        .setSuccessRateStdevFactor(UInt32Value.of(100))
    verify(watcher1).onResourceChanged(
    assertThat(channelForCustomAuthority).isNotNull();
                ImmutableList.of(Bootstrapper.ServerInfo.create(
        "CDS response Resource index 1 - can't decode Cluster: "));
    call.verifyRequest(CDS, cdsResourceName, "", "", NODE); // get this out of the way
    verifyStatusWithNodeId(ldsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, errorMsg);
      assertThat(subscribedResourcesMetadata.containsKey(type)).isFalse();
            "authority.xds.com",
    // Check metric data.
    call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "B", cdsResourceWatcher);

import java.util.concurrent.TimeUnit;

                2, 0, ImmutableMap.of()));
  public void validateOutlierDetection_negativeBaseEjectionTime() throws ResourceInvalidException {
      if (e instanceof InterruptedException) {
    fakeClock.forwardTime(5, TimeUnit.SECONDS);
  }
    verify(cdsResourceWatcher).onResourceChanged(any());
                    "endpoint-host-name", ImmutableMap.of())), 1, 0, ImmutableMap.of()),
            fakeClock.getScheduledExecutorService(),
        "B", Any.pack(mf.buildRouteConfiguration("B", vhostsV1)),
        ldsResourceWatcher);
  @Mock
                            mf.buildHttpFaultTypedConfig(
            + "contains invalid route : Route [route-blade] contains invalid RouteAction: "
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    assertThat(edsUpdate.dropPolicies)
        !statusOr.hasValue() && statusOr.getStatus().getDescription().contains(RDS_RESOURCE)
    Any testClusterConfig = Any.pack(mf.buildEdsCluster(
        backoffPolicyProvider,


    }
    assertThat(certificateProviderInstance.getCertificateName()).isEqualTo("cert1");
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
        public boolean shouldAccept(Runnable command) {
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterEds, VERSION_1, TIME_INCREMENT);
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
        Collections.<String>emptyList(), downstreamTlsContext, "envoy.transport_sockets.tls",
    // {A} -> ACK, version 2
    // CDS -> {A, B}, version 2
    assertThat(JsonUtil.getNumberAsLong(lbConfig.getRawConfigValue(), "minRingSize")).isEqualTo(
    adsService = createAdsService();
    call.verifyRequestNack(CDS, CDS_RESOURCE, "", "0000", NODE, errors);
    } else {
    fakeClock.forwardTime(5, TimeUnit.SECONDS);
     */
    verify(edsResourceWatcher, times(1)).onResourceChanged(any());
      verifyResourceMetadataAcked(LDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
        resourceName,

        List<String> alpn, Message tlsContext, String transportSocketName,

    verifyResourceMetadataRequested(CDS, "A");
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verifyResourceMetadataAcked(
    assertThat(call).isNotNull();

                    ImmutableList.of(Bootstrapper.ServerInfo.create(
import io.grpc.internal.FakeClock.ScheduledTask;
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
        "B", Any.pack(mf.buildListenerWithApiListenerInvalid("B")));
  /**
          return command.toString().contains(LDS.toString());
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
            AuthorityInfo.create(
   * Tests that a NACKed LDS resource update is treated as an ambient error when
        argThat(statusOr -> !statusOr.hasValue()
        hcmFilter);
    call = resourceDiscoveryCalls.poll();
    String name = type.toString() + " resource '" + resourceName + "' metadata field ";
    String ldsResourceName =
    Assume.assumeTrue(ignoreResourceDeletion());
    verifyGoldenListenerRds(statusOrUpdate.getValue());
    // CDS -> {A, B}, version 2
        @Nullable Integer httpCode, @Nullable Integer abortRate);
    protected abstract Message buildVirtualHost(
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
   * Verify the resource to be nacked, and every i-th line of error details to begin with
                    mf.buildLbEndpoint("172.44.2.2", 8000, "healthy", 3, "endpoint-host-name"),
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.AGGREGATE);

        edsResourceNameWithWrongType,

 * See the License for the specific language governing permissions and
    assertThat(fakeClock.getPendingTasks(RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
   */
    assertThat(rdsResourceTimeout.isCancelled()).isTrue();
        + "upstream-tls-context";
    ldsWatcherInOrder.verify(ldsResourceWatcher).onResourceChanged(
        fakeClock.getScheduledExecutorService(),

        Collections.singletonList(mf.buildTerminalFilter()));
            .build();
    call.sendCompleted();
    edsWatcherInOrder.verify(edsResourceWatcher).onResourceChanged(
        latch.countDown();
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
    barrier.await();
    call.sendResponse(CDS, ringHashConfig, VERSION_2, "0004");
    verifyResourceMetadataAcked(EDS, "A.1", resourcesV11.get("A.1"), VERSION_1, TIME_INCREMENT * 2);
    verifyResourceMetadataDoesNotExist(RDS, RDS_RESOURCE);
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
// The base class was used to test both xds v2 and v3. V2 is dropped now so the base class is not

    verifyResourceMetadataRequested(CDS, "C");
    verifySubscribedResourcesMetadataSizes(0, 0, 2, 0);
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
        ));

        xdsClientMetricReporter);

            "envoy.transport_sockets.tls", null, null
          statusOr -> !statusOr.hasValue()
    String errorMsg = "CDS response Cluster 'cluster.googleapis.com' validation error: "
    call.sendResponse(LDS, Collections.<Any>emptyList(), VERSION_2, "0001");
        verifyResourceMetadata(type, resourceName, rawResource, ResourceMetadataStatus.NACKED,
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
  @Test
   *
        .isEqualTo("route-foo.googleapis.com");
        fakeClock.getStopwatchSupplier(),
    callback_ReportServerConnection();
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerRds, VERSION_1, TIME_INCREMENT);

    call.verifyRequestNack(RDS, RDS_RESOURCE, "", "0000", NODE, errors);
    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
                ImmutableList.of(

    }

    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).hasSize(0);
    call.verifyRequest(EDS, EDS_RESOURCE, "", "", NODE);
        "A", Any.pack(mf.buildListenerWithApiListenerForRds("A", "A.2")),
  private static final Any FAILING_ANY = MessageFactory.FAILING_ANY;
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B
  @Test
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
  public void ldsResourceUpdate_withFaultInjection() {
  public void rdsResponseErrorHandling_nackWeightedSumZero() {
    inOrder.verify(ldsResourceWatcher, never()).onResourceChanged(any());

    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
  @Mock
        + "0.0.0.0:7000\' validation error: "
  @Test
        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(CDS_RESOURCE)));
        argThat(statusOr -> statusOr.hasValue()));
  public void validateOutlierDetection_maxEjectionPercentTooHigh() throws ResourceInvalidException {
    verify(watcher1).onResourceChanged(
    FaultConfig faultConfig = (FaultConfig) ldsUpdate.httpConnectionManager().virtualHosts().get(0)
        XdsClusterResource.getInstance(),
    xdsClient.cancelXdsResourceWatch(XdsEndpointResource.getInstance(),
    // Check metric data.

      throw new UnsupportedOperationException();
  private ResourceWatcher<LdsUpdate> ldsResourceWatcher;
        timeoutTaskFilter = LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER;
    verify(cdsResourceWatcher, times(2)).onResourceChanged(cdsUpdateCaptor.capture());
    assertThat(edsUpdateCaptor.getValue().getValue().clusterName).isEqualTo(EDS_RESOURCE);
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
        + "validation error: EDS service_name must be set when Cluster resource has an xdstp name");
        xdsClient.getSubscribedResourceTypesWithTypeUrl();
    assertThat(cdsUpdate2.clusterType()).isEqualTo(ClusterType.EDS);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    verify(watcher1).onResourceChanged(argThat(statusOr ->
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(
    // Simulates receiving an updated version of the requested LDS resource as a TCP listener
        OutlierDetection.newBuilder().setEnforcingFailurePercentage(UInt32Value.of(101)).build());
    // {A.1, B.1, C.1} -> ACK, version 1
    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
    String errorMsg = "LDS response Listener \'grpc/server?xds.resource.listening_address="
    call.sendResponse(LDS, ImmutableList.of(testListenerVhosts, listenerTwo), VERSION_1, "0000");
      call.sendResponse(LDS, mf.buildWrappedResource(testListenerVhosts), VERSION_1, "0001");
        LDS_RESOURCE, ldsResourceWatcher);
    // Initial LDS response.
        "C", Any.pack(mf.buildListenerWithApiListenerForRds("C", "C.1")));
import static org.mockito.Mockito.when;
    call.verifyRequest(RDS, RDS_RESOURCE, "", "", NODE);

  }
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, updatedListener, VERSION_3, TIME_INCREMENT * 3);
  @Mock
    assertThat(outlierDetection.intervalNanos()).isEqualTo(100);
    if (expectedCode != errorDetail.getCode()) {
    assertThat(statusOrUpdate.hasValue()).isTrue();
    assertThat(call).isNotNull();
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT * 2);

    List<String> errorsV2 = ImmutableList.of("LDS response Listener 'B' validation error: ");
    HttpConnectionManager hcm = ldsUpdate.httpConnectionManager();
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
import static org.mockito.Mockito.atLeastOnce;
        String name, Message routeConfiguration, List<? extends Message> httpFilters);
              .build()
        ImmutableList.<Message>of()));
        "google-sds-config-default", "ROOTCA", false);
    verifyResourceMetadataRequested(RDS, "B");
    // Client sends an ACK CDS request.
    cdsWatcherInOrder.verify(cdsResourceWatcher).onResourceChanged(
   */
    assertThat(statusOrUpdate.hasValue()).isTrue();
  }
    verify(watcher2, times(2)).onResourceChanged(edsUpdateCaptor.capture());
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
  public void ldsResponseErrorHandling_allResourcesFailedUnpack() {
      }
    verifyGoldenHcm(hcm);
        OutlierDetection.newBuilder()
        "B", Any.pack(mf.buildListenerWithApiListenerForRds("B", "B.1")),
    ArgumentCaptor<StatusOr<RdsUpdate>> rdsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
    call.verifyRequestNack(
        eq(xdsServerTargetLabel),
    // The response is NACKed with the same error message.
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);

    protected abstract Message buildClusterInvalid(String name);
    // Initial LDS response.
   * When fail_on_data_errors server feature is on, xDS client should delete the cached cluster
      cancellableContext.detach(prevContext);
    ArgumentCaptor<StatusOr<CdsUpdate>> statusOrCaptor = ArgumentCaptor.forClass(StatusOr.class);
        Any.pack(mf.buildLogicalDnsCluster(CDS_RESOURCE, dnsHostAddr, dnsHostPort, "round_robin",
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "B", rdsResourceWatcher);
      protected StringUpdate doParse(Args args, Message unpackedMessage)
  }
    BootstrapInfo bootstrapInfo =
    verifyResourceMetadataAcked(

        "xdstp://unknown.example.com/envoy.config.route.v3.RouteConfiguration/route1";
        RDS_RESOURCE, rdsResourceWatcher);
    assertThat(outlierDetection).isNotNull();
    return metadata;
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
      throw new UnsupportedOperationException();
import io.grpc.xds.XdsEndpointResource.EdsUpdate;

    call.sendResponse(CDS, resourcesV1.values().asList(), VERSION_1, "0000");
        Any.pack(mf.buildListenerWithApiListenerForRds(LDS_RESOURCE, RDS_RESOURCE));
    verifyResourceMetadataRequested(LDS, "B");

    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
    Any clusterAggregate =
   *     href="https://github.com/grpc/proposal/blob/master/A40-csds-support.md#ads-parsing-logic-update-continue-after-first-error">
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());

  }
        fakeClock.getStopwatchSupplier(),
import io.grpc.xds.client.Bootstrapper.CertificateProviderInfo;
    call.verifyRequestNack(LDS, subscribedResourceNames, VERSION_1, "0001", NODE, errorsV2);
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 2);
    statusOrUpdate = ldsUpdateCaptor.getValue();
    } else {

    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, edsResourceWatcher);
    // Server failed to return subscribed resource within expected time window.
    assertThat(cdsUpdate.upstreamTlsContext()).isNull();
    assertThat(cdsUpdate2.clusterName()).isEqualTo(cdsResourceTwo);
    // Verify {C.1} stays in the previous version VERSION_1. {C1} deleted or not does not matter.
  }
  private static final String LDS_RESOURCE = "listener.googleapis.com";
  @Test

        "CDS response Resource index 0 - can't decode Cluster: ",
            backoffPolicyProvider,

    assertThat(receivedStatus.getCode()).isEqualTo(Status.Code.NOT_FOUND);
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("least_request_experimental");
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    filterChain = mf.buildFilterChain(
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
    Any updatedListener = Any.pack(mf.buildListenerWithApiListener(LDS_RESOURCE,
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        throw new RuntimeException(ex);


            "envoy.transport_sockets.tls", null, null
    Any updatedClusterLoadAssignment = Any.pack(mf.buildClusterLoadAssignment(EDS_RESOURCE,
            LocalityLbEndpoints.create(ImmutableList.<LbEndpoint>of(), 2, 1, ImmutableMap.of()));
    String cdsResourceName = "xdstp://unknown.example.com/envoy.config.cluster.v3.Cluster/cluster1";

        + "Cluster cluster.googleapis.com: malformed outlier_detection: "


    Any clusterLoadAssignment = Any.pack(mf.buildClusterLoadAssignment(
    assertThat(statusOrUpdate.hasValue()).isTrue();
    call.verifyRequest(LDS, subscribedResourceNames, VERSION_1, "0000", NODE);

    verify(watcher).onResourceChanged(ldsUpdateCaptor.capture());
    protected void verifyRequest(
    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(100L);

    Any testRouteConfig = Any.pack(mf.buildRouteConfiguration(
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "C.1", edsResourceWatcher);

    Any zeroWeightSum = Any.pack(mf.buildRouteConfiguration(RDS_RESOURCE,
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
            null, false, null, "envoy.transport_sockets.tls", null, null
          ldsResourceWatcher);
        throw new RuntimeException(ex);
    assertThat(statusOrUpdate.hasValue()).isTrue();
  }
        Any.pack(mf.buildEdsCluster("cluster-baz.googleapis.com", null, "round_robin", null, null,
        ldsResourceNameWithWrongType,
    BootstrapInfo bootstrapInfo =
    assertThat(statusOrUpdate.hasValue()).isTrue();
import io.grpc.xds.client.XdsClientImpl;
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
    // Check metric data.
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    call.verifyRequestNack(CDS, Arrays.asList(CDS_RESOURCE, anotherCdsResource), VERSION_1, "0001",

        backoffPolicyProvider,
        public boolean shouldAccept(Runnable command) {
}
        argThat(statusOr -> statusOr.hasValue()));
    // {A.1, B.1, C.1} -> ACK, version 1
    assertThat(statusOrUpdate1.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
  public void cdsResponseErrorHandling_xdstpWithoutEdsConfig() {
      throw new UnsupportedOperationException();
  @Mock
      xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE,
    Message filterChain = mf.buildFilterChain(
      case "RDS":
    EdsUpdate edsUpdate = statusOrUpdate.getValue();
    if (!ignoreResourceDeletion()) {
    call.verifyRequest(CDS, Arrays.asList(CDS_RESOURCE, cdsResourceTwo), "", "", NODE);
            && statusOr.getStatus().getDescription().contains(edsResourceTwo)));
  }
    // EDS -> {B, C} version 3
        TIME_INCREMENT * 2);
    verify(watcher).onResourceChanged(rdsUpdateCaptor.capture());

            "envoy.transport_sockets.tls", null, null
    // CDS -> {A, B, C}, version 1
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
    StatusOr<LdsUpdate> finalUpdate = ldsUpdateCaptor.getValue();
            null, false, null, "envoy.transport_sockets.tls", null, null)));

    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    rdsWatcherInOrder.verify(rdsResourceWatcher).onResourceChanged(
            .certProviders(ImmutableMap.of())
    return Bootstrapper.BootstrapInfo.builder()
        Any.pack(mf.buildListenerWithFilterChain(LISTENER_RESOURCE, 7000, "0.0.0.0", filterChain));
  @Test
    protected void verifyNextReportClusters(List<String[]> clusters) {
import io.grpc.xds.EnvoyServerProtoData.FailurePercentageEjection;
    ArgumentCaptor<StatusOr<RdsUpdate>> rdsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
  public void rdsResourceUpdated_withXdstpResourceName_unknownAuthority() {
            ImmutableList.of(
    // {A, B, C} -> ACK, version 1

    protected abstract Message buildListenerWithApiListenerInvalid(String name);
    List<Any> resources = ImmutableList.of(FAILING_ANY, testListenerRds, FAILING_ANY);
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
    assertThat(call).isNotNull();

    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());
    retryTask =
        "B", Any.pack(mf.buildClusterInvalid("B")));
  // RDS test resources.
import io.grpc.internal.FakeClock;
    call = resourceDiscoveryCalls.poll();
import io.grpc.xds.XdsClusterResource.CdsUpdate;
  public void multipleEdsWatchers() {
    call.sendCompleted();
  private void verifyResourceMetadataNacked(
    ArgumentCaptor<StatusOr<EdsUpdate>> captor = ArgumentCaptor.forClass(StatusOr.class);
        TIME_INCREMENT);
    call.sendResponse(CDS, resourcesV2.values().asList(), VERSION_2, "0001");

                && status.getDescription().contains("Resource C deleted from server")))
        Bootstrapper.BootstrapInfo.builder()
    assertThat(cdsUpdate2.upstreamTlsContext()).isNull();
    protected abstract Message buildTerminalFilter();
    verifyResourceMetadataDoesNotExist(EDS, EDS_RESOURCE);
    String name = type.toString() + " resource '" + resourceName + "' metadata error ";

    assertThat(adsEnded.get()).isTrue();
        }
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "C", ldsResourceWatcher);
    }
        fakeClock.getStopwatchSupplier(),
    ImmutableMap<String, Any> resourcesV11 = ImmutableMap.of(
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
      com.google.rpc.Status errorDetail, int expectedCode, List<String> expectedMessages) {
  }
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, cdsResourceWatcher);
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
import com.google.protobuf.InvalidProtocolBufferException;
    assertThat(hcm.httpFilterConfigs().get(0).name).isEqualTo("terminal");
    assertThat(capturedUpdate1.hasValue()).isTrue();
            "dns-service-bar.googleapis.com", 443, "round_robin", null, null, false, null, null)),

    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, cdsResourceWatcher);
    verifyResourceMetadataDoesNotExist(EDS, EDS_RESOURCE);
            .node(NODE)
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
            .authorities(ImmutableMap.of(
    verify(watcher1).onResourceChanged(argThat(statusOr ->
        Any.pack(mf.buildRouteConfiguration(RDS_RESOURCE, mf.buildOpaqueVirtualHosts(2))));
      callback_ReportServerConnection();
  }
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
    assertThat(cdsUpdate.edsServiceName()).isEqualTo(edsService);

    List<Message> vhostsV3 = mf.buildOpaqueVirtualHosts(3);
        argThat(statusOr -> statusOr.hasValue()));
    call.sendResponse(CDS, Collections.<Any>emptyList(), VERSION_2, "0001");
      verifyResourceMetadataDoesNotExist(LDS, "A");
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
    FilterChain parsedFilterChain = Iterables.getOnlyElement(parsedListener.filterChains());
  }

    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");

        OutlierDetection.newBuilder().setInterval(Duration.newBuilder().setSeconds(-1))
    verifyServerConnection(2, true, xdsServerInfo.target());
    call.verifyRequest(RDS, RDS_RESOURCE, VERSION_1, "0000", NODE);

        cdsResourceWatcher);
      assertWithMessage(name + "errorState").that(metadata.getErrorState()).isNull();
        io.envoyproxy.envoy.config.route.v3.Route.newBuilder()
    // Correct resource is in the middle to ensure processing continues on errors.

  private BindableService adsService;
  }
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    XdsStringResource resourceType = new XdsStringResource();
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(), CDS.typeUrl());
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verifyStatusWithNodeId(ldsStatusOr.getStatus(), Code.UNAVAILABLE,
            mf.buildLbEndpoint("172.44.2.2", 8000, "unknown", 3, "endpoint-host-name"), 2, 0)),
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
    // The resource is still ACKED at VERSION_1 (no changes).

    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
  /**

    List<Any> routeConfigs = ImmutableList.of(

  }
  /**
  @Test
    call.verifyNoMoreRequest();
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
    protected void sendResponse(XdsResourceType<?> type, Any resource, String versionInfo,
  @Test

    call.sendResponse(CDS, clusters, VERSION_1, "0000");
   */
        ImmutableList.of("EDS response ClusterLoadAssignment 'B' validation error: ");
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2, backoffPolicy2);
    call.verifyRequest(LDS, Collections.singletonList(LISTENER_RESOURCE), "0", "0000", NODE);
        ldsResourceWatcher);
    // Client sent an ACK EDS request.
    // Check metric data.

    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT * 2);
    assertThat(resourceDiscoveryCalls.poll()).isNull();
    // {B, C} -> ACK, version 3
      // When resource deletion is disabled, {C} stays ACKed in the previous version VERSION_1.

    call.sendResponse(CDS, clusterEds, VERSION_2, "0001");
  @Test
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    statusOrUpdate = cdsUpdateCaptor.getValue();
    validateGoldenClusterLoadAssignment(edsUpdate);
            .certProviders(ImmutableMap.of("cert-instance-name",
    verify(cdsResourceWatcher, times(2)).onResourceChanged(any());
   */
    call.sendResponse(EDS, resourcesV1.values().asList(), VERSION_1, "0000");
    assertThat(statusOrUpdate.hasValue()).isTrue();
            null, false, null,
  }

    Any listener = Any.pack(
                                null))),
    }
import static org.mockito.ArgumentMatchers.argThat;
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
import io.grpc.xds.client.Locality;
    verifyResourceMetadataAcked(
            .getDefaultValidationContext().getCaCertificateProviderInstance();
        Bootstrapper.BootstrapInfo.builder()
  public void cachedCdsResource_absent() {
    verifyNoInteractions(edsResourceWatcher);
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
        !statusOr.hasValue()
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
    call.verifyNoMoreRequest();
    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(20L);

      return Objects.equals(this.value, that.value);
        mf.buildEdsCluster(CDS_RESOURCE, edsService, "ring_hash_experimental",
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
        .isEqualTo(updateTimeNanos);
    call = resourceDiscoveryCalls.poll();
    call.verifyNoMoreRequest();
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    callback_ReportServerConnection();
    List<String> errorsV2 = ImmutableList.of("LDS response Listener 'B' validation error: ");
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "A", ldsResourceWatcher);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "A", cdsResourceWatcher);
        ));
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
    // The response is NACKed with the same error message.
      // Send a response and do verifications
    cdsWatcherInOrder.verify(cdsResourceWatcher).onResourceChanged(
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(), LDS.typeUrl());
import io.grpc.inprocess.InProcessChannelBuilder;
    Message hcmFilter = mf.buildHttpConnectionManagerFilter(
    assertThat(statusOrUpdate.hasValue()).isTrue();
            null, null, true,

    verifyResourceValidInvalidCount(1, 2, 0, xdsServerInfo.target(), EDS.typeUrl());
    ResourceWatcher<CdsUpdate> watcher = mock(ResourceWatcher.class);
    protected String extractResourceName(Message unpackedResource) {
                            "irrelevant",
  @Test
  @Test
            "envoy.transport_sockets.tls", null, null
  public void cdsResponseWithNewUpstreamTlsContext() {
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "A.1", edsResourceWatcher);

        ImmutableList.of(mf.buildDropOverload("lb", 200), mf.buildDropOverload("throttle", 1000))));
  @Test
    // The response NACKed with errors indicating indices of the failed resources.
    call.sendResponse(EDS, ImmutableList.of(FAILING_ANY, FAILING_ANY), VERSION_1, "0000");

    verifyResourceMetadataDoesNotExist(LDS, ldsResourceTwo);

    for (int i = 0; i < errors.size(); i++) {
  @Test(expected = ResourceInvalidException.class)
  public void cachedLdsResource_data() {
    call = resourceDiscoveryCalls.poll();

      verifyRequest(type, resources, versionInfo, nonce, node, Mockito.timeout(2000));
    assertThat(edsUpdate.localityLbEndpointsMap)
    String expectedError = "LDS response Listener '" + LDS_RESOURCE + "' validation error";
        statusHasCode(Status.Code.UNAVAILABLE)
    List<String> errors = ImmutableList.of(

            .certProviders(ImmutableMap.of())
                AuthorityInfo.create(
  protected abstract static class DiscoveryRpcCall {
            "envoy.transport_sockets.tls", null, null
    List<String> subscribedResourceNames = ImmutableList.of("A", "B", "C");
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    // Client sent an ACK CDS request.
    }
  @Test
    verifyResourceMetadataAcked(RDS, "B.1", resourcesV11.get("B.1"), VERSION_1, TIME_INCREMENT * 2);
    call.sendResponse(LDS, listeners, "0", "0000");
      try {
            .node(NODE)
    // All errors recorded in the metadata of successfully unpacked subscribed resources.
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        true, false, false);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(),
                    .addClusters(WeightedCluster.ClusterWeight
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE,

    // Reset backoff sequence and retry after backoff.
        anotherCdsResource, Any.pack(mf.buildClusterInvalid(anotherCdsResource)));
    // Updated EDS response.
        CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1, TIME_INCREMENT);
  /**
    // Client sends an ACK LDS request.

                    ImmutableList.of(Bootstrapper.ServerInfo.create(
    // Initial EDS response.
    String expectedErrorDetail = "Sum of cluster weights should be above 0";
    Any clusterCircuitBreakers = Any.pack(
    call.sendResponse(RDS, routeConfig, VERSION_1, "0000");
    call.sendResponse(LDS, resourcesV2.values().asList(), VERSION_2, "0001");
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT * 2);
        ImmutableList.of(

    fakeClock.forwardTime(XdsClientImpl.EXTENDED_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
  private Any testClusterRoundRobin;

    call.verifyRequest(LDS, LDS_RESOURCE, "63", "3242", NODE);
    assertThat(parsedListener.address()).isEqualTo("0.0.0.0:7000");
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "C", edsResourceWatcher);
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));

  @Test
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
            .build();
        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, "eds-cluster-foo.googleapis.com", "round_robin",
    // {A} -> ACK, version 2
            .certProviders(ImmutableMap.of())
    inOrder.verify(ldsResourceWatcher).onResourceChanged(any());
    assertThat(ldsResourceTimeout.isCancelled()).isTrue();
                        true, "endpoint-host-name", ImmutableMap.of())),
    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    call.sendResponse(CDS, resourcesV3.values().asList(), VERSION_3, "0002");
        Thread.currentThread().interrupt();
        "A", Any.pack(mf.buildEdsCluster("A", "A.2", "round_robin", null, null, false, null,

        "A", Any.pack(mf.buildListenerWithApiListenerForRds("A", "A.1")),
  public void wrappedLdsResource_preferWrappedName() {
  }
  public void cachedEdsResource_absent() {
  public void ldsResourceUpdated_withXdstpResourceName_withUnknownAuthority() {
        timeProvider,
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    testListenerVhosts = Any.pack(mf.buildListenerWithApiListener(LDS_RESOURCE,
    call.sendCompleted();
        watcher,
        + "0.0.0.0:7000\' validation error: "
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
import static org.mockito.Mockito.never;



    verifyResourceMetadataNacked(EDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT,
    assertThat(cdsUpdate3.maxConcurrentRequests()).isNull();
  @Test
    @Override
    verify(serverConnectionCallback, times(times)).reportServerConnectionGauge(
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
    @Override
  @Test
                    ImmutableList.of(Bootstrapper.ServerInfo.create(
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));

    verifyResourceMetadataDoesNotExist(LDS, LDS_RESOURCE);
        + "max_ejection_percent is > 100";
    verifyResourceMetadataAcked(EDS, "B.1", resourcesV11.get("B.1"), VERSION_1, TIME_INCREMENT * 2);


            LDS_RESOURCE,
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
  }
    String ldsResourceTwo = "bar.googleapis.com";
    } catch (Exception e) {
        argThat(statusOr -> !statusOr.hasValue()

@RunWith(JUnit4.class)
  /** Whether ignore_resource_deletion server feature is enabled for the given test. */
    }
    assertThat(faultConfig.faultAbort().status().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
        Bootstrapper.BootstrapInfo.builder()
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();

    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(capturedUpdate1.hasValue()).isTrue();
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
        return new GrpcXdsTransport(channelForCustomAuthority);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();

        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, null, "round_robin", null, null, false, null,
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
   */
    call.verifyRequest(CDS, subscribedResourceNames, VERSION_1, "0000", NODE);
  public void validateOutlierDetection_invalidMaxEjectionTime() throws ResourceInvalidException {
    // Initial CDS response.
    xdsClient.cancelXdsResourceWatch(XdsEndpointResource.getInstance(), "A.1", edsResourceWatcher);
            transportSocketName, null, null
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
  public void validAndInvalidResourceMetricReport() {
    lbEndpointZeroWeight =
  public void streamClosedAndRetryWithBackoff() {

    validateGoldenClusterLoadAssignment(edsUpdate);
    try {
            .authorities(ImmutableMap.of(
   * Invokes the callback, which will be called by {@link XdsClientMetricReporter} to record
    statusOrUpdate = ldsUpdateCaptor.getValue();
            DropOverload.create("lb", 200),
        rdsResourceWatcher);
      new TaskFilter() {
  }
            null, mf.buildLeastRequestLbConfig(2), true, null,
    // Client sends an ACK LDS request.
        new TlsContextManagerImpl(bootstrapInfo),
    CdsUpdate cdsUpdate = cdsUpdateCaptor.getValue().getValue();
    call.verifyRequest(CDS, CDS_RESOURCE, "", "", NODE);
    verifyResourceMetadataAcked(
    verifyServerConnection(4, true, xdsServerInfo.target());
import java.util.Objects;
        "B", Any.pack(mf.buildClusterLoadAssignment("B", endpointsV1, dropOverloads)),
    verifyResourceMetadataDoesNotExist(CDS, CDS_RESOURCE);
    // Client sent an ACK EDS request.
    verifyResourceMetadataAcked(LDS, LISTENER_RESOURCE, packedListener, VERSION_1, TIME_INCREMENT);
    XdsClientImpl client = createXdsClient("localhost:79");
  public void streamClosedAndRetryRaceWithAddRemoveWatchers() {

    // Check metric data.
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
            false, null, "envoy.transport_sockets.tls", null, outlierDetectionXds)));
  public void cdsResponseErrorHandling_someResourcesFailedUnpack() {
    call.verifyRequest(CDS, CDS_RESOURCE, "", "", NODE);
    ldsWatcherInOrder.verify(ldsResourceWatcher).onResourceChanged(
  public void edsResourceUpdated_withXdstpResourceName_unknownAuthority() {
  private static final FakeClock.TaskFilter LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER =
  }
  public void resourceTimerIsTransientError_callsOnErrorUnavailable() {
    verifyServerFailureCount(3, 1, xdsServerInfo.target());
    verifyNoInteractions(rdsResourceWatcher);
  private static final String CDS_RESOURCE = "cluster.googleapis.com";
      }

  @Captor
    verify(edsResourceWatcher).onResourceChanged(argThat(statusOr ->
        )),
            "dns-service-bar.googleapis.com", 443, "round_robin", null, null, false, null, null)),
    verifyGoldenListenerRds(statusOrUpdate.getValue());
    testRouteConfig =
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
    assertThat(statusOrUpdate.hasValue()).isTrue();
        eq(xdsServer));
        argThat(statusOr -> !statusOr.hasValue()

    verifyServerFailureCount(1, 1, xdsServerInfo.target());
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
      throw new UnsupportedOperationException();
  @Mock
            mf.buildUpstreamTlsContext(null, null), "envoy.transport_sockets.tls", null, null)));

    verifyResourceMetadataAcked(LDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 3);
        .build();
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
        argThat(statusOr -> !statusOr.hasValue()
    verifyResourceMetadataAcked(

        receivedStatuses.stream().anyMatch(
      assertThat(vhost.domains()).hasSize(1);
                    "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/%s",
              mf.buildLbEndpoint("172.44.2.2", 8000, "unknown", 3, "endpoint-host-name"), 2, 1),
      verifyResourceMetadataDoesNotExist(CDS, "C");
import io.grpc.Server;
                    SERVER_URI_CUSTOM_AUTHORITY, CHANNEL_CREDENTIALS))),
    // {A, B, C} -> ACK, version 1
        .certProviders(ImmutableMap.of("cert-instance-name",
    // Updated EDS response.
        ImmutableList.of(
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
import org.mockito.verification.VerificationMode;
    inOrder.verify(cdsResourceWatcher).onAmbientError(statusCaptor.capture());
        new TlsContextManagerImpl(bootstrapInfo),

    Message invalidListener = mf.buildListenerWithApiListenerInvalid(LDS_RESOURCE);
      fakeClock.forwardTime(14, TimeUnit.SECONDS);
    call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    verify(rdsResourceWatcher, times(2)).onResourceChanged(rdsUpdateCaptor.capture());
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
  public void edsCleanupNonceAfterUnsubscription() {
    assertThat(hcm.rdsName()).isEqualTo(RDS_RESOURCE);
    assertThat(ldsUpdate.listener()).isNull();
        .setMaxEjectionPercent(UInt32Value.of(100))
    verifyGoldenRouteConfig(statusOrUpdate.getValue());
                    ImmutableList.of(
        Any.pack(mf.buildEdsCluster("cluster-baz.googleapis.com", null, "round_robin", null,
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
      String resourceType) {
  private static final FakeClock.TaskFilter CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER =
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    channel =
    try {
  }
    verify(edsResourceWatcher, times(2)).onResourceChanged(edsUpdateCaptor.capture());
    Message downstreamTlsContext = CommonTlsContextTestsUtil.buildTestDownstreamTlsContext(
    assertWithMessage(name + "failedVersion").that(errorState.getFailedVersion())
    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();

        bootstrapInfo,
    call2.sendError(propagatedError.asException());
  @Test
    xdsClient.watchXdsResource(type, name, watcher, executor);
  @Test
    BootstrapInfo bootstrapInfo =
    Any testListenerVhosts = Any.pack(mf.buildListenerWithApiListener(ldsResourceName,
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, testClusterRoundRobin, VERSION_1,

    // {A} -> ACK, version 2
    verifySubscribedResourcesMetadataSizes(3, 0, 0, 0);
    String errorMsg = "CDS response Cluster 'cluster.googleapis.com' validation error: "
    }

            mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(2)))));
        argThat(statusOr -> !statusOr.hasValue()
  private <T extends ResourceUpdate> DiscoveryRpcCall startResourceWatcher(
    }
        Bootstrapper.BootstrapInfo.builder()
    ScheduledTask task = Iterables.getOnlyElement(
    verifyResourceMetadataRequested(LDS, "B");
    assertThat(metadata).isNotNull();
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, watcher);
  public void sendToNonexistentServer() throws Exception {
    when(backoffPolicy2.nextBackoffNanos()).thenReturn(20L, 200L);
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
    // {B, C} -> ACK, version 3
        "C", Any.pack(mf.buildEdsCluster("C", "C.1", "round_robin", null, null, false, null,
    latch.await(10, TimeUnit.SECONDS);
  private ServerInfo xdsServerInfo;
        true, false, true);
    verify(edsResourceWatcher).onResourceChanged(edsUpdateCaptor.capture());
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
    // Add another watcher.
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    ScheduledTask cdsResourceTimeout =
    verifyResourceMetadataDoesNotExist(CDS, CDS_RESOURCE);
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
            .authorities(ImmutableMap.of(

    assertThat(finalUpdate.getStatus().getDescription()).contains(expectedError);
        String nonce) {
  @Mock
        "C", Any.pack(mf.buildRouteConfiguration("C", vhostsV3)));
    // Management server sends back CDS response with UpstreamTlsContext.
      StringUpdate that = (StringUpdate) o;
    assertThat(lrsEnded.get()).isTrue();
    ArgumentCaptor<StatusOr<LdsUpdate>> errorCaptor =
    verifyServerConnection(1, true, xdsServerInfo.target());
            null, false, null, "envoy.transport_sockets.tls", null, null
        Collections.<String>emptyList(), downstreamTlsContext, "envoy.transport_sockets.tls",
  public void ldsResponseErrorHandling_someResourcesFailedUnpack() {
        Any.pack(mf.buildEdsCluster(cdsResourceName, "eds-service-bar.googleapis.com",
    assertThat(parsedFilterChain.filterChainMatch().applicationProtocols()).isEmpty();
    verifyResourceMetadataRequested(EDS, "B.1");
    callback_ReportServerConnection();
      case "CDS":
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE, cdsResourceWatcher);
        Message... filters);

    assertThat(failurePercentageEjection.enforcementPercentage()).isEqualTo(100);
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
        statusOrUpdate.getValue().listener().filterChains());
    // The metric report for a failed server connection is also suppressed.
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
          loadBalancingWeight, priority);
        argThat(statusOr -> !statusOr.hasValue()
    verify(cdsResourceWatcher).onResourceChanged(
      if (serverInfo.target().equals(SERVER_URI_CUSTOM_AUTHORITY)) {
  }

    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());
  /**
    cdsWatcherInOrder.verify(cdsResourceWatcher).onResourceChanged(
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
        fakeWatchClock.runDueTasks();
    Any clusterRingHash = Any.pack(
  @Test

  @Test
                        ImmutableMap.of(
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    assertThat(error.getDescription()).isEqualTo(
    // Management server sends back CDS response with UpstreamTlsContext.
    verify(cdsResourceWatcher, times(2)).onResourceChanged(argThat(StatusOr::hasValue));
        new TlsContextManagerImpl(bootstrapInfo),
    // Failed to parse endpoint B
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    // EDS -> {A.1, B.1, C.1}, version 1
      DiscoveryRpcCall call = resourceDiscoveryCalls.poll(3, TimeUnit.SECONDS);
    String transportSocketName = "envoy.transport_sockets.tls";
        public boolean shouldAccept(Runnable command) {
  /**
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
import io.grpc.xds.EnvoyServerProtoData.FilterChain;
        Iterables.getOnlyElement(fakeClock.getPendingTasks(EDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
    call.sendResponse(CDS, Collections.<Any>emptyList(), VERSION_2, "0001");
    verifyGoldenRouteConfig(statusOrUpdate1.getValue());
            .setBaseEjectionTime(Duration.newBuilder().setSeconds(Long.MAX_VALUE))
    verifyNoInteractions(ldsResourceWatcher);
        null, null, false);
     * Verifies a LRS request has been sent with ClusterStats of the given list of clusters.
    verify(watcher2, times(2)).onResourceChanged(watcher2Captor.capture());

        List<? extends Message> routes, Map<String, Any> typedConfigMap);
    Message hcmFilter = mf.buildHttpConnectionManagerFilter(
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
    lrsCall.verifyNextReportClusters(Collections.<String[]>emptyList());  // no more stats reported
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
        OutlierDetection.newBuilder().setMaxEjectionPercent(UInt32Value.of(101)).build());
    assertThat(resourceDiscoveryCalls.poll()).isNull();

    verifyResourceValidInvalidCount(1, 2, 0, xdsServerInfo.target(),
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
    call.sendResponse(LDS, updatedListener, VERSION_3, "0003");
        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/listener1/a?foo=1&bar=2";
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
        TIME_INCREMENT);
  public void cachedRdsResource_absent() {
  }
            .servers(Collections.singletonList(xdsServerInfo))

        cdsResourceWatcher);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    // All errors recorded in the metadata of successfully unpacked subscribed resources.
    assertThat(fakeWatchClock.runDueTasks()).isEqualTo(2);


  public void edsResourceUpdated_withXdstpResourceName_withWrongType() {
  private static final XdsResourceType<?> LDS = XdsListenerResource.getInstance();
  private ResourceWatcher<RdsUpdate> rdsResourceWatcher;
    List<Any> clusterLoadAssignments =
    ResourceWatcher<LdsUpdate> watcher = mock(ResourceWatcher.class);
    // Initial RDS response.


    BootstrapInfo bootstrapInfo =
    verifyStatusWithNodeId(rdsStatusOr.getStatus(), Code.UNAVAILABLE,
    assertThat(faultConfig.maxActiveFaults()).isEqualTo(100);
    }
    // {A, B, C} -> ACK, version 1
    verifyResourceMetadataAcked(LDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);
  }
    verifyResourceMetadataAcked(EDS, EDS_RESOURCE, testClusterLoadAssignment, VERSION_1,
            versionInfo, updateTime, true);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    verify(edsResourceWatcher).onResourceChanged(edsUpdateCaptor.capture());

    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
      XdsResourceType<?> type,

    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "A.1", edsResourceWatcher);
        false, true, true, false);
        !statusOr.hasValue() && statusOr.getStatus().getDescription().contains(ldsResourceTwo)));
        timeProvider,
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "A", rdsResourceWatcher);
    ResourceWatcher<CdsUpdate> timeoutWatcher = mock(ResourceWatcher.class);
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(
  @Test(expected = ResourceInvalidException.class)
    List<Message> endpointsV3 =
  public void ldsResourceDeleted_ignoreResourceDeletion() {
  }
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
    ArgumentCaptor<StatusOr<CdsUpdate>> cdsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
  @SuppressWarnings("unchecked")
    List<Message> vhostsV1 = mf.buildOpaqueVirtualHosts(1);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "B", cdsResourceWatcher);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    ImmutableMap<String, Any> resourcesV3 = ImmutableMap.of(
    assertThat(cdsUpdate.edsServiceName()).isNull();
    verify(ldsResourceWatcher).onResourceChanged(argThat(
        fakeClock.getScheduledExecutorService(),
    call.sendResponse(LDS, testListenerVhosts, VERSION_2, "0001");
      return new StringUpdate(((StringValue) unpackedMessage).getValue());
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
    // Next update is correct, and contains the listener again.
        List<String> clusters);
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
            null, null, true,
    verifyResourceMetadataAcked(CDS, cdsResourceTwo, clusters.get(1), VERSION_1, TIME_INCREMENT);
import org.mockito.junit.MockitoRule;
    assertThat(error.getCode()).isEqualTo(Code.INVALID_ARGUMENT);
    verifyResourceMetadataRequested(CDS, cdsResourceTwo);
  private static final String SERVER_URI = "trafficdirector.googleapis.com";
                        mf.buildLocalityLbEndpoints("region2", "zone2", "subzone2",
  public void cdsResourceUpdated_withXdstpResourceName_unknownAuthority() {

  /**
    verify(ldsResourceWatcher, Mockito.timeout(1000)).onResourceChanged(ldsUpdateCaptor.capture());
    call.sendResponse(EDS, clusterLoadAssignment, VERSION_1, "0000");
  }
  }
    Any routeConfigUpdated =
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verify(cdsResourceWatcher, times(1))

    InOrder inOrder = inOrder(ldsResourceWatcher);
    // nonce.
        OutlierDetection.newBuilder().setEnforcingSuccessRate(UInt32Value.of(101)).build());
    // Failed to parse endpoint B
        .setEnforcingSuccessRate(UInt32Value.of(100))
    edsWatcherInOrder.verify(edsResourceWatcher).onResourceChanged(
        fakeWatchClock.runDueTasks();
    // {C} -> does not exist
      throw new UnsupportedOperationException();
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
    protected abstract Message buildListenerWithApiListener(
    XdsClusterResource.validateOutlierDetection(
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
   * Tests a subscribed LDS resource transitioned to and from the invalid state.
            null, "envoy.transport_sockets.tls", null, null)));
    // Check metric data.
  /** Verify the resource to be acked. */
    assertThat(outlierDetection.maxEjectionPercent()).isEqualTo(100);
        .isEqualTo(DenominatorType.MILLION);
    @Nullable
  public void cdsResourceFound_leastRequestLbPolicy() {
    assertThat(statusOrUpdate.hasValue()).isFalse();
   *     href="https://github.com/grpc/proposal/blob/master/A40-csds-support.md#ads-parsing-logic-update-continue-after-first-error">
        timeoutTaskFilter = CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER;
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());
        !statusOr.hasValue() && statusOr.getStatus().getDescription().contains(RDS_RESOURCE)
  @Test
                AuthorityInfo.create(

            Locality.create("region1", "zone1", "subzone1"),
    assertThat(call.isReady()).isFalse();
    verify(anotherWatcher, times(2)).onResourceChanged(
      };
    String dnsHostAddr = "dns-service-bar.googleapis.com";
        .isTrue();
        NODE, Arrays.asList(errorMsg));
  public void cdsResourceDeleted_failOnDataErrors_true() {
   */
        "C", Any.pack(mf.buildEdsCluster("C", "C.3", "round_robin", null, null, false, null,
    assertThat(statusOrUpdate.hasValue()).isTrue();
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
            .servers(Collections.singletonList(xdsServerInfo))
    // Server failure count is now 3.
    verifyServerFailureCount(2, 1, xdsServerInfo.target());
    String dnsHostAddr = "dns-service-bar.googleapis.com";
   * Verifies the RDS update against the golden route config {@link #testRouteConfig}.
    verifyResourceMetadataAcked(CDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);
  public void ldsResource_onError_cachedForNewWatcher() {
          name, routeConfiguration, Collections.<Message>emptyList());
        XdsResourceType<?> type, List<String> resources, String versionInfo, String nonce,
    StatusOr<CdsUpdate> capturedUpdate = cdsUpdateCaptor.getValue();


    // referencing RDS_RESOURCE.

    assertThat(cdsUpdate.lrsServerInfo()).isNull();

    // Management server closes the RPC stream with an error.
        Iterables.getOnlyElement(fakeClock.getPendingTasks(timeoutTaskFilter));
  private <T extends ResourceUpdate> DiscoveryRpcCall startResourceWatcher(
    verifyResourceMetadataDoesNotExist(CDS, CDS_RESOURCE);
    // Updated CDS response.
  @Test
    protected abstract Message buildUpstreamTlsContext(String instanceName, String certName);
        .setInterval(Durations.fromNanos(100))
    xdsClient.shutdown();
    assertThat(hcm.httpFilterConfigs()).hasSize(1);
    protected abstract Message buildClusterLoadAssignmentInvalid(String cluster);
        "0000", NODE);
  @SuppressWarnings("unchecked")
import static org.mockito.Mockito.times;
    CdsUpdate cdsUpdate1 = capturedUpdate1.getValue();
    call.verifyRequestNack(RDS, subscribedResourceNames, VERSION_1, "0001", NODE, errorsV2);
        "Wrong configuration: xds server does not exist for resource " + edsResourceName);
    Message ringHashConfig = mf.buildRingHashLbConfig("xx_hash", 10L, 100L);
    // CDS -> {A, B}, version 2
      // When resource deletion is disabled, {C} stays ACKed in the previous version VERSION_1.
      call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    lrsCall.sendResponse(Collections.singletonList(clusterName), 1000L);
    call.sendResponse(CDS, resourcesV2.values().asList(), VERSION_2, "0001");
        ldsResourceWatcher);
    verify(rdsResourceWatcher).onResourceChanged(argThat(
    assertThat(statusOrUpdate.hasValue()).isTrue();
  protected abstract boolean ignoreResourceDeletion();
  }
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
    List<String> subscribedResourceNames = ImmutableList.of("A", "B", "C");
        argThat(statusOr -> !statusOr.hasValue()
  /**
  public void validateOutlierDetection_failurePercentageThresholdTooHigh()
    assertThat(call).isNotNull();
    assertThat(cdsUpdate1.clusterName()).isEqualTo(CDS_RESOURCE);
    List<Message> vhostsV1 = mf.buildOpaqueVirtualHosts(1);
  @Test
    xdsClient.watchXdsResource(
      // NOTE:  There is a ScheduledExecutorService that may get involved due to the reconnect
    protected abstract Message buildListenerWithFilterChain(
  }
    assertThat(ldsUpdate.httpConnectionManager().virtualHosts()).hasSize(2);
    XdsClusterResource.validateOutlierDetection(
    // Empty LDS response does not delete the listener.
    assertThat(call.isReady()).isFalse();
    // LDS -> {A, B, C}, version 1
    String ldsResourceName =
    statusOrUpdate = edsUpdateCaptor.getValue();
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    Message invalidListener = mf.buildListenerWithApiListenerInvalid(LDS_RESOURCE);
        "B", Any.pack(mf.buildRouteConfiguration("B", vhostsV3)),
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
      verify(ldsResourceWatcher).onResourceChanged(any());
        cdsResourceNameWithWrongType, null, "round_robin", null, null, false, null,
    Any roundRobinConfig = Any.pack(
            null, "envoy.transport_sockets.tls", null, null)));
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    xdsClient.cancelXdsResourceWatch(XdsRouteConfigureResource.getInstance(),
  }
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
    call.sendResponse(LDS, packedListener, VERSION_2, "0001");
      long updateTime, String failedVersion, long failedUpdateTimeNanos,
  @SuppressWarnings("unchecked")
                    .addClusters(
    String edsService = "eds-service-bar.googleapis.com";

    call.verifyRequest(CDS, Arrays.asList(CDS_RESOURCE, anotherCdsResource), VERSION_1,
    assertThat(statusOrUpdate.hasValue()).isTrue();
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    // {A} -> ACK, version 2
    assertThat(capturedUpdate3.getValue().virtualHosts).hasSize(4);
        backoffPolicyProvider,
        Collections.singletonList(expectedError));
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
    callback_ReportServerConnection();
    // Both RDS resources were requested.
    StatusOr<RdsUpdate> rdsStatusOr = rdsUpdateCaptor.getValue();
        "C", Any.pack(mf.buildListenerWithApiListenerForRds("C", "C.3")));
    verifyResourceMetadataAcked(
    verify(cdsResourceWatcher, times(3)).onResourceChanged(any());
    ServerInfo serverInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS,
    Message filterChain = mf.buildFilterChain(
  public void ldsResourceUpdated_withXdstpResourceName() {
        edsResourceWatcher);
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerRds, VERSION_2, TIME_INCREMENT * 2);

          .andDescriptionContains("unexpected error: AssertionError: something bad happened"))));
        String name, int portValue, String address, Message... filterChains);
   * CDS response containing UpstreamTlsContext with bad transportSocketName for a cluster.
    assertThat(cdsUpdate.maxConcurrentRequests()).isNull();
    verifyResourceMetadataDoesNotExist(RDS, rdsResourceTwo);
      assertThat(subscribedResourcesMetadata.get(type)).hasSize(size);
    assertThat(capturedUpdate2.getValue().virtualHosts).hasSize(4);
    Status receivedStatus = statusCaptor.getValue();
    assertThat(cdsUpdate3.edsServiceName()).isEqualTo(edsService);
    call = resourceDiscoveryCalls.poll();
        rdsResourceWatcher);

    List<Any> resources = ImmutableList.of(FAILING_ANY, testListenerRds, FAILING_ANY);
  @Test
        Node node, List<String> errorMessages) {
    public long currentTimeNanos() {
    }
    verifyResourceMetadataRequested(EDS, edsResourceTwo);
        TIME_INCREMENT);
  }
  @Test
        mf.buildEdsCluster(CDS_RESOURCE, edsService, "least_request_experimental",
    LrsRpcCall lrsCall = loadReportCalls.poll();
    List<String> errorsV2 = ImmutableList.of("LDS response Listener 'B' validation error: ");
    ScheduledTask rdsResourceTimeout =
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
    assertThat(cdsUpdate.lrsServerInfo()).isNull();
    // watcher2 called with listenerTwo.
    }
    call.verifyRequest(RDS, Arrays.asList(RDS_RESOURCE, rdsResourceTwo), "", "", NODE);
    // Check metric data.
    Message listener = mf.buildListenerWithFilterChain(
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,

  public void rdsResourceUpdated() {
  @Test
    verifyResourceMetadataRequested(CDS, anotherCdsResource);
  }
  @Test

        TIME_INCREMENT * 2);
    public String typeUrl() {
  public void validateOutlierDetection_negativeInterval() throws ResourceInvalidException {
  @Test
        hcmFilter);
    assertThat(successRateEjection.stdevFactor()).isEqualTo(100);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "A.1", rdsResourceWatcher);
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), edsResourceTwo, watcher1);
    verify(cdsResourceWatcher).onResourceChanged(argThat(

    assertThat(statusOrUpdate.hasValue()).isTrue();
  public void edsResourceFound() {
    verifySubscribedResourcesMetadataSizes(3, 0, 0, 0);
  /**
                AuthorityInfo.create(
    // Simulates receiving the requested LDS resource as a TCP listener with a filter chain
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
import org.junit.Assume;

    Any testListenerVhosts = Any.pack(mf.buildListenerWithApiListener(ldsResourceName,

    call.sendResponse(CDS, leastRequestConfig, VERSION_2, "0005");
   * on empty response, and resume the normal work when CDS contains the cluster again.
    assertThat(cdsUpdate.edsServiceName()).isNull();
 *
        cdsResourceWatcher);
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        OutlierDetection.newBuilder().setFailurePercentageThreshold(UInt32Value.of(101)).build());
    public int hashCode() {
    } else {
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    List<Message> endpointsV1 = ImmutableList.of(lbEndpointHealthy);
        rdsResourceWatcher);

    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(

        edsResourceWatcher, fakeWatchClock.getScheduledExecutorService());
  @Mock
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
import org.junit.Test;
    xdsClient.cancelXdsResourceWatch(
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        MessagePrinter.INSTANCE,
    Any routeConfigTwo =

                ImmutableList.of(Bootstrapper.ServerInfo.create(
            new TlsContextManagerImpl(bootstrapInfo),


        CDS, cdsResourceName, "", "0000", NODE,
    assertThat(status.getCause()).isNull();
    call.sendResponse(EDS, resourcesV11.values().asList(), VERSION_1, "0000");
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());

        + "Cluster cluster.googleapis.com2: unspecified cluster discovery type";
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
        statusOr.getStatus().getDescription().contains(EDS_RESOURCE)));
    protected abstract Message buildHttpFilter(
    call.verifyRequest(LDS, LDS_RESOURCE, "", "", NODE);
    // augment the description with the node id.
        argThat(statusOr -> !statusOr.hasValue()
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), CDS.typeUrl());
  protected final Queue<LrsRpcCall> loadReportCalls = new ArrayDeque<>();
    // Setup xdsClient to fail on stream creation
    verifyNoMoreInteractions(ldsResourceWatcher);

  public void cdsResourceFound() {
    verifyResourceMetadata(
            "route-bar.googleapis.com", mf.buildOpaqueVirtualHosts(VHOST_SIZE)),
  private BackoffPolicy backoffPolicy2;
import static org.mockito.Mockito.timeout;
        resourceType, "resource1", stringResourceWatcher, MoreExecutors.directExecutor());
  protected final AtomicBoolean adsEnded = new AtomicBoolean(true);
    call.verifyRequestNack(CDS, CDS_RESOURCE, "", "0000", NODE, ImmutableList.of(errorMsg));
  private static final FakeClock.TaskFilter RPC_RETRY_TASK_FILTER =
        cdsResourceWatcher);

                "",

      verify(ldsResourceWatcher, never()).onAmbientError(any(Status.class));
  }
      String versionInfo, long updateTimeNanos, boolean hasErrorState) {
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
  @Test

    verify(ldsResourceWatcher).onResourceChanged(argThat(statusOr ->
        OutlierDetection.newBuilder()
    // Stream fails AFTER a response. Error is suppressed and no watcher notification occurs.
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.LOGICAL_DNS);
    }

    verify(rdsResourceWatcher).onAmbientError(any(Status.class));
import io.grpc.xds.Endpoints.LbEndpoint;
        @Override
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateProviderPluginInstance;
    if (!ignoreResourceDeletion()) {
      case "EDS":
    // Check metric data.
    xdsClient = new XdsClientImpl(
                        SERVER_URI_CUSTOM_AUTHORITY, CHANNEL_CREDENTIALS))),
            false, null, "envoy.transport_sockets.tls", null, null
    protected void sendResponse(


  }
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
    // Retry after backoff.
import io.grpc.xds.client.EnvoyProtoData.Node;
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
                            "envoy.fault",
        cdsResourceWatcher);
  @Test
            && statusOr.getStatus().getDescription().contains(RDS_RESOURCE)));

        CDS.typeUrl());
      new TaskFilter() {
    ResourceWatcher<RdsUpdate> watcher2 = mock(ResourceWatcher.class);
        errorMsg));
        Message lbEndpoint, int loadBalancingWeight, int priority) {
  }
    // Client sends an ACK LDS request.
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
    verifyResourceMetadataAcked(LDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
    verifyResourceMetadataDoesNotExist(EDS, EDS_RESOURCE);
    call.sendError(Status.UNAVAILABLE.asException());
    EnvoyServerProtoData.OutlierDetection outlierDetection = cdsUpdate.outlierDetection();
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_2, "0001", NODE);
  public void ldsResourceNacked_withFailOnDataErrorsDisabled_isAmbientError() {
    fakeClock.forwardTime(20, TimeUnit.SECONDS);
    verifyNoInteractions(ldsResourceWatcher);

    return startResourceWatcher(type, name, watcher, MoreExecutors.directExecutor());

    call.sendResponse(LDS, resourcesV2.values().asList(), VERSION_2, "0001");
  }
    verify(watcher2).onResourceChanged(
    protected abstract Message buildClusterLoadAssignment(String cluster,
        "LDS response Resource index 1 - can't decode Listener: "));
                    ImmutableList.of(lbEndpointHealthy),
      verifyServerConnection(2, false, xdsServerInfo.target());
import static org.mockito.Mockito.inOrder;
    rdsWatcherInOrder.verify(rdsResourceWatcher).onAmbientError(
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
    // Client sends an ACK RDS request.
            .node(NODE)
  }
    assertThat(errorState).isNotNull();
    // Check metric data.
        edsResourceWatcher);
    verifySubscribedResourcesMetadataSizes(0, 0, 3, 0);
            xdsTransportFactory,
    callback_ReportServerConnection();
  private static final String SERVER_URI_CUSTOM_AUTHORITY = "trafficdirector2.googleapis.com";
                    ImmutableList.of(Bootstrapper.ServerInfo.create(
              .addService(lrsService)
    // Management server sends back CDS response with UpstreamTlsContext.
    verifyResourceMetadataAcked(CDS, "B", resourcesV3.get("B"), VERSION_3, TIME_INCREMENT * 3);
    inOrder.verify(ldsResourceWatcher).onAmbientError(statusCaptor.capture());
    verifyResourceMetadataRequested(LDS, "A");
  }
        ImmutableList.of(

  @Test
   * Verifies that the {@link XdsClientMetricReporter#reportResourceUpdates} method has been called
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
    ResourceWatcher<LdsUpdate> watcher2 = mock(ResourceWatcher.class);
        xdsTransportFactory,
  // Locality with 0-weight endpoint
  private static class XdsStringResource extends XdsResourceType<StringUpdate> {
    // Client sends an ACK LDS request.
    CyclicBarrier barrier = new CyclicBarrier(2);
    assertThat(fakeClock.getPendingTasks()).isEmpty();
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.EDS);
      }
    assertThat(resourceDiscoveryCalls).hasSize(1);
        statusOr.getStatus().getDescription().contains(EDS_RESOURCE)));
                        SERVER_URI_CUSTOM_AUTHORITY, CHANNEL_CREDENTIALS))),
    InOrder cdsWatcherInOrder = inOrder(cdsResourceWatcher);
    verifyResourceMetadataRequested(LDS, "C");
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
    verifyResourceMetadataAcked(
      protected StringUpdate doParse(Args args, Message unpackedMessage) {
    // The last configured filter has to be a terminal filter.
    verifyGoldenClusterRoundRobin(statusOrUpdate.getValue());
        cdsResourceWatcher);
  /**
                AuthorityInfo.create(
        @Override
  public void cdsResponseWithCircuitBreakers() {
    call.sendResponse(CDS, resourcesV1.values().asList(), VERSION_1, "0000");
    verifyResourceMetadataAcked(
      return ((StringValue) unpackedResource).getValue();
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "C", cdsResourceWatcher);
    Any routeConfig = Any.pack(mf.buildRouteConfiguration("route-bar.googleapis.com",
    String cdsResourceName = "xdstp://authority.xds.com/envoy.config.cluster.v3.Cluster/cluster1";
        OutlierDetection.newBuilder().setBaseEjectionTime(Duration.newBuilder().setSeconds(-1))
   */
        xdsClientMetricReporter);
  private Any testListenerRds;
    assertThat(fakeWatchClock.runDueTasks()).isEqualTo(1);
    // Client sent an ACK CDS request.

        errorMsg));
      verifySubscribedResourcesMetadataSizes(1, 1, 0, 0);
    // Management server closes the RPC stream with an error. No response received yet.
    ResourceWatcher<RdsUpdate> watcher1 = mock(ResourceWatcher.class);
    assertThat(call).isNotNull();
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
        Collections.singletonList(mf.buildTerminalFilter()));
        "B", Any.pack(mf.buildRouteConfigurationInvalid("B")));
    verify(ldsResourceWatcher, Mockito.timeout(5000)).onResourceChanged(ldsUpdateCaptor.capture());
    call.verifyRequest(EDS, EDS_RESOURCE, VERSION_1, "0000", NODE);
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
        10L);
        true, true, false);
        cdsResourceWatcher);
    assertThat(error.getCode()).isEqualTo(Code.INVALID_ARGUMENT);
    verify(ldsResourceWatcher, Mockito.timeout(5000).atLeastOnce())
        argThat(statusOr -> !statusOr.hasValue()

        ldsResourceWatcher);
    // {A} -> ACK, version 2
            ldsResourceWatcher);
        throw new AssertionError("should never be here");
            && statusOr.getStatus().getCode() == Status.Code.NOT_FOUND));
        Any.pack(mf.buildListenerWithApiListener(LDS_RESOURCE,
    // Check metric data.
    verifyResourceMetadataAcked(CDS, "A", resourcesV1.get("A"), VERSION_1, TIME_INCREMENT);
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusters.get(1), VERSION_1, TIME_INCREMENT);
    String edsResourceName =
    originalEnableLeastRequest = XdsClusterResource.enableLeastRequest;

            && statusOr.getStatus().getCode() == Code.UNKNOWN));

        .setMaxEjectionTime(Durations.fromNanos(100))
                "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/%s",
  }
 * Tests for {@link XdsClientImpl}.
  private void verifyGoldenListenerVhosts(LdsUpdate ldsUpdate) {
        argThat(statusOr -> !statusOr.hasValue()
    client.shutdown();
    // Retry after backoff.
        statusOr.getStatus().getDescription().contains(EDS_RESOURCE)));
  @Test
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(10L);

    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
        XdsResourceType<?> type, List<String> resources, String versionInfo, String nonce,
    assertThat(fakeClock.getPendingTasks(RDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    ResourceWatcher<LdsUpdate> ldsResourceWatcher2 = mock(ResourceWatcher.class);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
        @Override
        .isEqualTo(XdsClientImpl.EXTENDED_RESOURCE_FETCH_TIMEOUT_SEC);

    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
      call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0001", NODE);
  }
        ldsResourceWatcher);
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);

    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
      // When resource deletion is disabled, {A} stays ACKed in the previous version VERSION_2.
                mf.buildClusterLoadAssignment(EDS_RESOURCE,
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());

    verifyResourceMetadataAcked(RDS, "B", resourcesV3.get("B"), VERSION_3, TIME_INCREMENT * 3);
    call.sendResponse(resourceType, resource, VERSION_1, "0000");
        edsResourceWatcher);
    // vhosts. Expect the RDS resources to be discarded.
    CertificateProviderPluginInstance certificateProviderInstance =
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_2, "0001", NODE);
import org.mockito.invocation.InvocationOnMock;
      verifyResourceMetadataAcked(LDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
    String errorMsg = "LDS response Listener \'grpc/server?xds.resource.listening_address="
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
    assertThat(statusOrUpdate.hasValue()).isTrue();
    call2.sendError(Status.UNAVAILABLE.asException());
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CDS_RESOURCE,
    statusOrUpdate = edsUpdateCaptor.getValue();

        Bootstrapper.BootstrapInfo.builder()

    verify(watcher).onResourceChanged(cdsUpdateCaptor.capture());
        "B", Any.pack(mf.buildClusterInvalid("B")));
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE,
  @Test
    verifyResourceMetadataAcked(EDS, "B.1", resourcesV11.get("B.1"), VERSION_1, TIME_INCREMENT * 2);
import io.grpc.internal.ServiceConfigUtil.LbConfig;
    List<Message> dropOverloads = ImmutableList.of();
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,

        mf.buildClusterLoadAssignment(edsResourceTwo,
        cdsResourceWatcher);
        ImmutableList.of("RDS response RouteConfiguration 'B' validation error: ");
    assertThat(statusOrUpdate1.hasValue()).isFalse();
  public void ldsResourceNacked_withFailOnDataErrors_dropsResource() {
    // This happens because the Listener is getting replaced, and not deleted.
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_2, "0001", NODE);
        argThat(statusOr -> !statusOr.hasValue()
        @Nullable Message upstreamTlsContext, @Nullable Message circuitBreakers);
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
    ResourceWatcher<CdsUpdate> watcher = mock(ResourceWatcher.class);
        awaitSubscribedResourcesMetadata();
    // Resulting metadata unchanged because the response has no identifiable subscribed resources.
    assertThat(cdsUpdate1.upstreamTlsContext()).isNull();
        backoffPolicyProvider,
  }
package io.grpc.xds;
    Any leastRequestConfig = Any.pack(
    verify(rdsResourceWatcher, never()).onResourceChanged(argThat(StatusOr::hasValue));
        bootstrapInfo,
        argThat(status -> status.getCode() == Code.UNAVAILABLE));
    public boolean shouldRetrieveResourceKeysForArgs() {
    // Initial LDS response.
    protected abstract Message buildLogicalDnsCluster(String clusterName, String dnsHostAddr,
        argThat(statusOr -> !statusOr.hasValue()
    StatusOr<RdsUpdate> capturedUpdate1 = rdsUpdateCaptor.getAllValues().get(1);
    verify(cdsResourceWatcher, times(2)).onResourceChanged(any());
        .containsExactly(

    FakeClock fakeWatchClock = new FakeClock();
   *     A40-csds-support.md</a>

      assertThat(vhost.name()).contains("do not care");
   * Tests a subscribed CDS resource transitioned to and from the invalid state.
        "0000");
    assertThat(capturedUpdate.hasValue()).isFalse();
        argThat(statusOr -> statusOr.getStatus().getDescription().contains(anotherCdsResource)));
    call.verifyRequest(RDS, RDS_RESOURCE, "", "", NODE);
        "B", Any.pack(mf.buildListenerWithApiListenerInvalid("B")));
        cdsResourceWatcher);
    call.sendResponse(RDS, testRouteConfig, VERSION_1, "0000");
    }
    // {A} -> ACK, version 2
        cdsResourceWatcher);
    assertThat(statusOrUpdate.hasValue()).isTrue();
            mf.buildUpstreamTlsContext("cert-instance-name", "cert1"),
    // {A} -> ACK, version 2
    DiscoveryRpcCall call3 = resourceDiscoveryCalls.poll();
        cdsResourceWatcher);
    callback_ReportServerConnection();
   * When fail_on_data_errors server feature is on, xDS client should delete the cached listener
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(),
    BootstrapInfo bootstrapInfo =
    cdsUpdate = statusOrUpdate.getValue();
                    ImmutableList.of(Bootstrapper.ServerInfo.create(
   * Tests a subscribed RDS resource transitioned to and from the invalid state.
    Any listenerTwo = Any.pack(mf.buildListenerWithApiListenerForRds(ldsResourceTwo, RDS_RESOURCE));
        resourceType, "resource1", stringResourceWatcher, MoreExecutors.directExecutor());
                        ImmutableMap.of(
    assertThat(finalUpdate.hasValue()).isFalse();
    verifySubscribedResourcesMetadataSizes(0, 0, 2, 0);
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterCircuitBreakers, VERSION_1,
    rdsWatcherInOrder.verify(rdsResourceWatcher).onResourceChanged(

    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
  }
  @Test
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
        + " \'cluster-load-assignment.googleapis.com\' "
        + "common-tls-context is required in downstream-tls-context";
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
        Collections.<String>emptyList(), downstreamTlsContext, "envoy.transport_sockets.tls",
    call.sendResponse(CDS, clusters, VERSION_1, "0000");

        long maxRingSize);
    verifyResourceMetadataRequested(CDS, "B");
      }
  @Test

    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
        fakeClock.getScheduledExecutorService(),
  }
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 2);
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
            null, null, false, null, null));
  }
                mf.buildHttpFilter(
import io.grpc.Context;
  public void useIndependentRpcContext() {
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
import java.util.ArrayDeque;
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
        mf.buildEdsCluster(CDS_RESOURCE, null, "ring_hash_experimental", ringHashConfig, null,
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
    verifyResourceCount(subscribedTypeUrls, subscribedResourcesMetadata, LDS, ldsSize);
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate.lbPolicyConfig());
    ArgumentCaptor<StatusOr<CdsUpdate>> watcher2Captor = ArgumentCaptor.forClass(StatusOr.class);
    protected void verifyRequestNack(
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2, backoffPolicy2);
    StatusOr<EdsUpdate> statusOrUpdate = edsUpdateCaptor.getValue();
import io.grpc.internal.TimeProvider;
        resourceType, "resource1", stringResourceWatcher, MoreExecutors.directExecutor());

    assertThat(statusOrUpdate.hasValue()).isTrue();
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
  }
            ldsResourceWatcher);
    assertThat(timeoutTask.getDelay(TimeUnit.SECONDS))
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
            .node(NODE)
    // Failed to parse endpoint B
    verifyResourceMetadataAcked(
    verify(cdsResourceWatcher, times(1)).onResourceChanged(cdsUpdateCaptor.capture());

 * limitations under the License.
        ldsResourceWatcher);

    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(),

        ldsResourceWatcher);
  @Test
    assertThat(hcm.rdsName()).isNull();
    List<String> candidates = Arrays.asList();
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    verifyResourceMetadataRequested(EDS, EDS_RESOURCE);
        edsResourceWatcher);
    verifyResourceMetadataAcked(RDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT);
    verify(ldsResourceWatcher, never()).onResourceChanged(argThat(
        ldsResourceWatcher);
    FakeClock.TaskFilter timeoutTaskFilter;
        mf.buildRouteConfiguration("do not care", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
    edsUpdate = statusOrUpdate.getValue();
  /**

        .containsExactly(
    verifyResourceMetadataRequested(RDS, "B.1");
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
        xdsClientMetricReporter);
        fakeClock.getScheduledExecutorService());
    HttpConnectionManager hcm = ldsUpdate.httpConnectionManager();
  private static final String VERSION_1 = "42";
        timeProvider,
  }
  @Test
  }

    // CDS -> {A, B, C}, version 1

    call.sendResponse(CDS, mf.buildWrappedResource(testClusterRoundRobin), VERSION_1, "0000");
        ));
            null, null, true,

    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
  }
        "ADS stream closed with OK before receiving a response");
    verifySubscribedResourcesMetadataSizes(0, 0, 3, 0);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), anotherCdsResource,
    call.sendResponse(EDS, testClusterLoadAssignment, VERSION_1, "0000");
    doAnswer(blockUpdate(barrier)).when(edsResourceWatcher).onResourceChanged(any());
    StatusOr<LdsUpdate> statusOrUpdate1 = ldsUpdateCaptor.getValue();
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(), EDS.typeUrl());
  public void circuitBreakingConversionOf32bitIntTo64bitLongForMaxRequestNegativeValue() {
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
    call.sendResponse(CDS, resourcesV2.values().asList(), VERSION_2, "0001");
    verifyResourceMetadataRequested(LDS, ldsResourceTwo);
    childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
    verify(edsResourceWatcher, times(2)).onResourceChanged(any());
        ldsResourceWatcher);
            && statusOr.getStatus().getCode() == Status.Code.NOT_FOUND));
    ImmutableMap<String, Any> resourcesV3 = ImmutableMap.of(
    assertThat(faultConfig.faultAbort().percent().numerator()).isEqualTo(2000);
        edsResourceWatcher);
    assertThat(initialError.hasValue()).isFalse();
    String edsResourceName =
    callback_ReportServerConnection();
    assertThat(edsResourceTimeout.isCancelled()).isTrue();
    verify(edsResourceWatcher).onResourceChanged(edsUpdateCaptor.capture());

    assertThat(parsedFilterChain.httpConnectionManager().rdsName()).isEqualTo(RDS_RESOURCE);
        return new GrpcXdsTransport(channel);
  @Test


    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 1);
    assertThat(statusOrUpdate.hasValue()).isTrue();
    call.sendCompleted();
        "EDS response Resource index 2 - can't decode ClusterLoadAssignment: ");
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
        "B", Any.pack(mf.buildEdsCluster("B", "B.3", "round_robin", null, null, false, null,
  }
    assertThat(statusOrUpdate.hasValue()).isTrue();
  }
        mf.buildEdsCluster(CDS_RESOURCE, edsService, "round_robin", null, null, true, null,
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    assertThat(statusOrUpdate.hasValue()).isTrue();
            Any.pack(

  @Test
        "C", Any.pack(mf.buildEdsCluster("C", "C.1", "round_robin", null, null, false, null,
    verifyResourceMetadataRequested(EDS, "A");
    // The response is NACKed with the same error message.
    call.sendResponse(EDS, updatedClusterLoadAssignment, "0", "0001");
    String errorMsg =  "CDS response Cluster 'cluster.googleapis.com' validation error: "
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
    // The response NACKed with errors indicating indices of the failed resources.
  private ArgumentCaptor<StatusOr<EdsUpdate>> edsUpdateCaptor;
                                300L, 1000, "cluster1", ImmutableList.<String>of(), 100, null, null,
    call.sendResponse(LDS, Collections.<Any>emptyList(), VERSION_2, "0001");
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, ignoreResourceDeletion(),

    // This happens because the Listener is getting replaced, and not deleted.
    call.sendResponse(LDS, mf.buildWrappedResourceWithName(innerResource, LDS_RESOURCE), VERSION_1,
    ResourceWatcher<CdsUpdate> anotherWatcher = mock(ResourceWatcher.class);
    // Client sent an ACK CDS request.
        timeProvider,
        RDS_RESOURCE, rdsResourceWatcher);
        TIME_INCREMENT);
  }
        LDS, ldsResourceName, VERSION_1, "0000", NODE);
            null, null, false, null, null)),
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER));
    callback_ReportServerConnection();
import io.grpc.xds.client.Bootstrapper.ServerInfo;

              .forName(serverName)
        rdsResourceWatcher);
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    call.sendResponse(LDS, listener, VERSION_1, "0000");
    } else {
        statusOr.getStatus().getDescription().contains(cdsResourceTwo)));
   */
    fakeClock.forwardNanos(10L);
    verify(ldsResourceWatcher, times(2)).onResourceChanged(ldsUpdateCaptor.capture());
    int dnsHostPort = 443;
   * CDS response containing OutlierDetection for a cluster.
        RDS_RESOURCE, rdsResourceWatcher);
            xdsClientMetricReporter);
            "envoy.transport_sockets.tls", null, null
  @Test
    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterAggregate, VERSION_1, TIME_INCREMENT);
      int ldsSize, int cdsSize, int rdsSize, int edsSize) {
    verifyServerConnection(2,false, xdsServerInfo.target());
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());
    Any testListenerVhosts = Any.pack(mf.buildListenerWithApiListener(
        ArgumentCaptor.forClass(StatusOr.class);
   * @see <a

    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.EDS);
    call.verifyRequest(LDS, ldsResourceName, VERSION_1, "0000", NODE);
    @SuppressWarnings("unchecked")
  public void validateOutlierDetection_enforcingSuccessRateTooHigh()
    verifySubscribedResourcesMetadataSizes(0, 0, 1, 0);
        backoffPolicyProvider,
    assertThat(edsUpdate.dropPolicies).isEmpty();
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
  }
    verifyResourceMetadataAcked(RDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
    };
      callback_ReportServerConnection();
    inOrder.verify(backoffPolicyProvider).get();
   * resource count, and corresponding metric labels.
    call.sendResponse(LDS, resources, "63", "3242");
        rdsResourceWatcher);
  }
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);

        bootstrapInfo,
        LDS_RESOURCE + "1", ldsResourceWatcher);
    verifyResourceMetadata(type, resourceName, rawResource, ResourceMetadataStatus.ACKED,
    List<String> subscribedResourceNames = ImmutableList.of("A", "B", "C");
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), resource, edsWatcher);
  public void cdsResourceFound_ringHashLbPolicy() {
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), LDS.typeUrl());
                    "xdstp:///envoy.config.listener.v3.Listener/%s",
    verifyStatusWithNodeId(ldsUpdateCaptor.getValue().getStatus(), Code.UNAVAILABLE, "");
    // Client sends an ACK RDS request.
    call1.sendError(Status.DEADLINE_EXCEEDED.asException());
    assertThat(faultConfig.faultAbort()).isNull();
      return false;
    call.sendResponse(RDS, resourcesV1.values().asList(), VERSION_1, "0000");
        @Nullable Message circuitBreakers, @Nullable Message outlierDetection);
    // Resulting metadata unchanged because the response has no identifiable subscribed resources.
            .certProviders(ImmutableMap.of())
    // Client sent an ACK EDS request.
  private void verifyGoldenHcm(HttpConnectionManager hcm) {
import org.mockito.ArgumentCaptor;
    assertThat(cdsUpdate.maxConcurrentRequests()).isNull();

    // Second update is identical, watcher should not get an additional update.
          cdsResourceWatcher);
            mf.buildNewUpstreamTlsContext("cert-instance-name", "cert1"),

      return StringValue.class;
  @Test
                "",
  private static final class StringUpdate implements ResourceUpdate {
    @SuppressWarnings("unchecked")
  public void ldsResponseErrorHandling_subscribedResourceInvalid_withRdsSubscription() {
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
    call = resourceDiscoveryCalls.poll();
import java.util.concurrent.Executor;
        .setFailurePercentageThreshold(UInt32Value.of(100))

    verifyResourceMetadataAcked(
  }
    protected StringUpdate doParse(Args args, Message unpackedMessage)
    InOrder cdsWatcherInOrder = inOrder(cdsResourceWatcher);
    EdsUpdate edsUpdate = statusOrUpdate.getValue();
        edsResourceWatcher);


    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "A.1", edsResourceWatcher);
    call.sendResponse(LDS, Collections.emptyList(), VERSION_2, "0001");
        MessagePrinter.INSTANCE,
        .isEqualTo("envoy.fault");

        new TlsContextManagerImpl(bootstrapInfo),
            fakeClock.getStopwatchSupplier(),
    call.verifyRequest(EDS, "A.1", "", "0001", NODE, Mockito.timeout(2000));
        Any.pack(mf.buildEdsCluster("cluster-baz.googleapis.com", null, "round_robin", null, null,
    assertThat(cdsUpdate.lrsServerInfo()).isEqualTo(xdsServerInfo);

            "envoy.transport_sockets.tls", null, null
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, watcher);
    assertThat(ldsStatusOr.hasValue()).isFalse();
            false, null, "envoy.transport_sockets.tls", null, null)));
  }
        break;
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
    // LDS -> {B, C} version 3
  }
    assertThat(cachedError).isEqualTo(initialError);

    verifyResourceMetadataAcked(CDS, CDS_RESOURCE, clusterEds, VERSION_1, TIME_INCREMENT);
    CertificateProviderPluginInstance certificateProviderInstance =
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
        fakeClock.getStopwatchSupplier(),
                "",

            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
    verify(rdsResourceWatcher, never()).onAmbientError(any(Status.class));
    verifyResourceMetadataNacked(RDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT,

    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);
    assertThat(statusOrUpdate.hasValue()).isTrue();
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
  @Before
        Iterables.getOnlyElement(fakeClock.getPendingTasks(RPC_RETRY_TASK_FILTER));
   * Verifies the CDS update against the golden Round Robin Cluster {@link #testClusterRoundRobin}.
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("round_robin");
    inOrder.verify(ldsResourceWatcher, timeout(5000)).onAmbientError(

    assertThat(cdsUpdate.lrsServerInfo()).isNull();
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    // Management server becomes unreachable. No response received on this stream either.
  public void cdsResourceNotFound() {
    verify(ldsResourceWatcher, Mockito.timeout(1000)).onResourceChanged(ldsUpdateCaptor.capture());

        "envoy.transport_sockets.tls", null, null));
                    ImmutableList.of(Bootstrapper.ServerInfo.create(

                        .setName("cluster-bar")
        cdsResourceWatcher);

    call.verifyRequest(LDS, ldsResourceName, VERSION_1, "0000", NODE);
  /** Verify that the requested resource does not exist. */

        "cluster-bar.googleapis.com",
   * CDS response containing bad UpstreamTlsContext for a cluster.
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(CDS_RESOURCE)));
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), LDS.typeUrl());
    }
    String resource = "backend-service.googleapis.com";
        ));
  }
    verifyNoInteractions(edsResourceWatcher);
  @Test
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE,
    // Stream fails AFTER a response. Error is suppressed and no watcher notification occurs.
            ImmutableList.<Message>of(), 2, 1);
import org.junit.runners.JUnit4;

    // Client sent an ACK CDS request.

    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
                AuthorityInfo.create(
    // Check metric data.
    StatusOr<LdsUpdate> statusOrUpdate1 = ldsUpdateCaptor.getValue();
            .node(NODE)
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
  }
        mf.buildListenerWithFilterChain(LISTENER_RESOURCE, 7000, "0.0.0.0", filterChain);
  @Test
    List<String> errors = ImmutableList.of(
    verify(watcher2).onResourceChanged(argThat(statusOr ->
  }

    assertThat(error.getDescription()).isEqualTo(

    }
    Assume.assumeFalse(ignoreResourceDeletion());
      fakeClock.forwardTime(20, TimeUnit.SECONDS); // Trigger rpcRetryTimer
    verify(cdsResourceWatcher).onResourceChanged(cdsUpdateCaptor.capture());

        "B", Any.pack(mf.buildClusterLoadAssignmentInvalid("B")));
      return ++count * TIME_INCREMENT;

    verify(ldsResourceWatcher, never()).onAmbientError(any(Status.class));
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
    // The response is NACKed with the same error message.
  }
    verify(ldsResourceWatcher).onAmbientError(any(Status.class));
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, watcher);
    verifyResourceMetadataAcked(CDS, "B", resourcesV1.get("B"), VERSION_1, TIME_INCREMENT);
    List<Message> endpointsV1 = ImmutableList.of(lbEndpointHealthy);
        Collections.<String>emptyList(), downstreamTlsContext, "envoy.transport_sockets.tls",
    StatusOr<RdsUpdate> capturedUpdate3 = watcher2Captor.getAllValues().get(1);
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(), LDS.typeUrl());
    verifyGoldenHcm(hcm);
  @Test
  private static final XdsResourceType<?> EDS = XdsEndpointResource.getInstance();
    assertThat(error.getDescription()).isEqualTo(

    statusOrUpdate = rdsUpdateCaptor.getValue();

    childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));

    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), EDS.typeUrl());
    call.sendResponse(resourceType, resource, VERSION_1, "0000");
    /** Throws {@link InvalidProtocolBufferException} on {@link Any#unpack(Class)}. */
      };

    edsUpdate = statusOrUpdate.getValue();
    assertThat(task.getDelay(TimeUnit.SECONDS))
    assertThat(statusOrUpdate.hasValue()).isTrue();
    verify(stringResourceWatcher).onResourceChanged(argThat(StatusOrMatcher.hasStatus(
  @SuppressWarnings("unchecked")
    // The response NACKed with errors indicating indices of the failed resources.
    // Failed to parse endpoint B
        EDS, EDS_RESOURCE, clusterLoadAssignments.get(0), VERSION_1, TIME_INCREMENT * 2);
    protected abstract Message buildLeastRequestLbConfig(int choiceCount);
    call.verifyRequest(RDS, subscribedResourceNames, VERSION_3, "0002", NODE);
                    LbEndpoint.create("172.44.2.2", 8000, 3,
    call.verifyRequestNack(EDS, EDS_RESOURCE, "", "0000", NODE, errors);
  @Test
    @SuppressWarnings("unchecked")
    String edsResourceTwo = "cluster-load-assignment-bar.googleapis.com";
        mf.buildRouteConfiguration("new", mf.buildOpaqueVirtualHosts(VHOST_SIZE))));
  @Test
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), "C", cdsResourceWatcher);
        @Override

    xdsClient = new XdsClientImpl(
        + "ca_certificate_provider_instance or system_root_certs is required in "
   * Verifies the EDS update against the golden Cluster with load assignment
    // {B} -> NACK, version 1, rejected version 1, rejected reason: Failed to parse B
  }
    // {C.1} -> does not exist because {C} does not exist
    verifyResourceMetadataNacked(
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), EDS_RESOURCE, edsResourceWatcher);
            Locality.create("region2", "zone2", "subzone2"),

      verifyRequest(type, ImmutableList.of(resource), versionInfo, nonce, node, verificationMode);
    verifyResourceMetadataDoesNotExist(EDS, edsResourceTwo);
  @Test
                    ImmutableList.of(
    assertThat(error.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
      }
    assertThat(certificateProviderInstance.getInstanceName()).isEqualTo("cert-instance-name");
        true, false, true);
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
        List<Message> localityLbEndpoints, List<Message> dropOverloads);
  }
    }
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
        LDS, ldsResourceName, testListenerVhosts, VERSION_1, TIME_INCREMENT);
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
    call.verifyRequest(LDS, LDS_RESOURCE, VERSION_1, "0000", NODE);

    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    fakeClock.forwardNanos(200L);
    assertThat(edsUpdateCaptor.getValue().getValue().clusterName).isEqualTo(resource);
    // {B} -> NACK, version 1, rejected version 2, rejected reason: Failed to parse B
  @Test(expected = ResourceInvalidException.class)
    // {C} -> ACK, version 1
  }
  }
    assertThat(statusOrUpdate.hasValue()).isFalse();
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
    verifyNoMoreInteractions(watcher1, watcher2);


        "route-foo.googleapis.com", null,
    assertThat(statusOrUpdate.hasValue()).isFalse();
        timeoutWatcher,
    verifySubscribedResourcesMetadataSizes(0, 2, 0, 0);
                        .setWeight(UInt32Value.newBuilder().setValue(0))))
        true, false, true);
      }
    verifyResourceValidInvalidCount(1, 2, 0, xdsServerInfo.target(),
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
            "envoy.transport_sockets.tls", null, outlierDetectionXds));
  private Message lbEndpointEmpty;
    } catch (Throwable t) {
        argThat(statusOr -> !statusOr.hasValue()
   *     A40-csds-support.md</a>
    assertThat(cdsUpdate.clusterType()).isEqualTo(ClusterType.EDS);
    Any updatedClusterLoadAssignment = Any.pack(mf.buildClusterLoadAssignment(EDS_RESOURCE,

    DiscoveryRpcCall call2 = resourceDiscoveryCalls.poll();
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
        RDS_RESOURCE, null, Collections.singletonList(mf.buildTerminalFilter()));
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE,
    private long count;

  }
    assertThat(cdsUpdate3.clusterType()).isEqualTo(ClusterType.EDS);
    FilterChain parsedFilterChain = Iterables.getOnlyElement(
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
    // Start the server and the client.
        xdsTransportFactory,
      // is therefore necessary to avoid flakiness.
    // {B, C} -> ACK, version 3
    List<Any> resources = ImmutableList.of(FAILING_ANY, testRouteConfig, FAILING_ANY);
  private XdsClientImpl createXdsClient(String serverUri) {
    call.verifyRequest(EDS, "A.1", "", "", NODE);
    fakeClock.forwardTime(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC, TimeUnit.SECONDS);
                ImmutableList.of(
        Arrays.asList(mf.buildVirtualHost(Arrays.asList(route), ImmutableMap.of()))));
      xdsServer.shutdownNow();

    assertThat(retryTask.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(10L);
  }
            .build();
                            "envoy.fault",

  @Test
        Any.pack(mf.buildEdsCluster("cluster-baz.googleapis.com", null, "round_robin", null, null,
        .directExecutor()
        "Wrong configuration: xds server does not exist for resource " + cdsResourceName);
    assertThat(resourceMetadata.isCached()).isEqualTo(cached);
            bootstrapInfo,
  @SuppressWarnings("unchecked")
        "B", Any.pack(mf.buildClusterInvalid("B")));
  private static final FakeClock.TaskFilter EDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER =
    Any clusterEds =

    assertThat(edsUpdate.clusterName).isEqualTo(EDS_RESOURCE);
    StatusOr<RdsUpdate> statusOrUpdate = rdsUpdateCaptor.getValue();
    assertThat(edsUpdate.localityLbEndpointsMap)
    verifyResourceMetadataDoesNotExist(RDS, rdsResourceTwo);

        startResourceWatcher(XdsListenerResource.getInstance(), LISTENER_RESOURCE,
  public void flowControlUnknownType() {
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, testListenerVhosts, VERSION_1, TIME_INCREMENT);
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    call.sendResponse(RDS, resources, VERSION_1, "0000");
    // Send a response so CPC is considered working and close gracefully.
        argThat(statusOr -> !statusOr.hasValue()
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,

    // When re-subscribing, the version was forgotten but not the nonce
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
    assertThat(statusOrUpdate.hasValue()).isTrue();
  @SuppressWarnings("unchecked")
  @Test
        XdsRouteConfigureResource.getInstance(), rdsResourceName, rdsResourceWatcher);
   */
    when(backoffPolicy1.nextBackoffNanos()).thenReturn(10L, 100L);
          channelForCustomAuthority = cleanupRule.register(
    call.sendResponse(RDS, resourcesV2.values().asList(), VERSION_2, "0001");
  @Captor
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "B.1", edsResourceWatcher);

        fakeClock.getStopwatchSupplier(),
import com.google.protobuf.StringValue;
    InOrder inOrder = inOrder(cdsResourceWatcher);
  @Test
    List<Any> clusters = ImmutableList.of(
        ldsResourceWatcher);
    // Server failed to return subscribed resource within expected time window.
    rdsWatcherInOrder.verify(rdsResourceWatcher).onResourceChanged(
            .build());
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
    call.sendResponse(CDS, clusterAggregate, VERSION_1, "0000");
            .build();
  @Test
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
    List<Any> clusters = ImmutableList.of(

                    ImmutableList.of(mf.buildDropOverload("lb", 100)))));
    assertThat(finalUpdate.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  private ArgumentCaptor<StatusOr<LdsUpdate>> ldsUpdateCaptor;
    lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(cdsUpdate2.lbPolicyConfig());
    }
    Message filterChain = mf.buildFilterChain(
    List<Any> clusters = ImmutableList.of(
import java.util.concurrent.BlockingDeque;

    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    Any clusterRingHash = Any.pack(

        backoffPolicyProvider,
    call.verifyRequest(CDS, ImmutableList.of(timeoutResource), "", "", NODE);
    verifyResourceMetadataAcked(RDS, "C", resourcesV1.get("C"), VERSION_1, TIME_INCREMENT);
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        .filterConfigOverrides().get("envoy.fault");
    assertThat(cdsUpdate1.dnsHostName()).isEqualTo(dnsHostAddr + ":" + dnsHostPort);
        XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher2);
            .servers(Collections.singletonList(serverInfo))
    DiscoveryRpcCall call = startResourceWatcher(XdsRouteConfigureResource.getInstance(),
  }

        throw new AssertionError("something bad happened");
        public boolean shouldAccept(Runnable command) {
    childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(

    assertThat(cdsUpdate.edsServiceName()).isNull();

      // When resource deletion is disabled, {C} stays ACKed in the previous version VERSION_1.
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    assertThat(channelForEmptyAuthority).isNull();

        ImmutableList.of(
    verifyResourceMetadataRequested(CDS, CDS_RESOURCE);
            .servers(Collections.singletonList(xdsServerInfo))
    assertThat(hcm.httpFilterConfigs()).isNotNull();
    // EDS -> {A.1}, version 1

    assertThat(faultConfig.faultDelay().percent().denominatorType())
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
  private static final String RDS_RESOURCE = "route-configuration.googleapis.com";
        statusOr.getStatus().getDescription().contains(CDS_RESOURCE)));
    verifyGoldenListenerRds(statusOrUpdate.getValue());
  // Assures that CDS updates identical to the current config are ignored.
  }
        Any.pack(mf.buildEdsCluster(cdsResourceName, null, "round_robin", null,
    verifyNoMoreInteractions(cdsWatcher, edsWatcher);
    protected abstract Message buildNewUpstreamTlsContext(String instanceName, String certName);
        cdsResourceWatcher);
    assertThat(cdsUpdate.lrsServerInfo()).isEqualTo(xdsServerInfo);

    if (errors.size() != expectedMessages.size()) {
        cdsUpdate.upstreamTlsContext().getCommonTlsContext().getValidationContext()
        XdsResourceType<?> type, String resource, String versionInfo, String nonce, Node node,
        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/listener1";
    Any ringHashConfig = Any.pack(
    inOrder.verify(backoffPolicyProvider).get();
import static org.mockito.ArgumentMatchers.any;
        ldsResourceWatcher);
    @Override
    call.sendResponse(EDS, testEdsConfig, VERSION_1, "0000");
    ldsWatcherInOrder.verify(ldsResourceWatcher).onAmbientError(
    xdsClient.watchXdsResource(
   * Tests that fail_on_data_errors feature is ignored if the env var is not enabled,
    Context prevContext = cancellableContext.attach();
      throw new AssertionError(e);
    ArgumentCaptor<StatusOr<RdsUpdate>> watcher1Captor =
  }
    verifyResourceMetadataDoesNotExist(RDS, RDS_RESOURCE);
        MessagePrinter.INSTANCE,
    verifyGoldenRouteConfig(statusOrUpdate.getValue());
        !statusOr.hasValue() && statusOr.getStatus().getDescription().contains(ldsResourceTwo)));
    protected abstract Message buildRingHashLbConfig(String hashFunction, long minRingSize,
            .build();
  public void doParse_throwsResourceInvalidException_resourceInvalid() {
            LocalityLbEndpoints.create(
    call.sendResponse(CDS, ringHashConfig, VERSION_2, "0003");
    CountDownLatch latch = new CountDownLatch(1);
                            Any.pack(FilterConfig.newBuilder().setIsOptional(true).build()),

        .authorities(ImmutableMap.of(
        XdsResourceType<?> type, String resource, String versionInfo, String nonce,
  private ManagedChannel channelForCustomAuthority;
      // Shutdown server and initiate a request

        "A", Any.pack(mf.buildRouteConfiguration("A", vhostsV1)),
    ScheduledTask retryTask =
  public void newWatcher_receivesCachedDataAndAmbientError() throws Exception {
    assertThat(statusOrUpdate.hasValue()).isTrue();
    ImmutableMap<String, Any> resourcesV11 = ImmutableMap.of(
    // Simulates receiving the requested RDS resource.
    assertThat(statusOrUpdate.hasValue()).isTrue();
    cdsWatcherInOrder.verify(cdsResourceWatcher).onResourceChanged(
    ResourceWatcher<CdsUpdate> cdsWatcher = mock(ResourceWatcher.class);
    verify(stringResourceWatcher).onResourceChanged(argThat(StatusOrMatcher.hasStatus(
    // The response NACKed with errors indicating indices of the failed resources.
    assertThat(fakeClock.getPendingTasks(CDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
    xdsServer = cleanupRule.register(InProcessServerBuilder
    assertThat(statusOrUpdate.hasValue()).isTrue();
      Future<Void> unused = xdsClient.reportServerConnections(serverConnectionCallback);
    xdsClient.watchXdsResource(
  private void verifyServerFailureCount(int times, long serverFailureCount, String xdsServer) {
  public void ldsResourceDeleted_failOnDataErrorsIgnoredWithoutEnvVar() {

        clusterEds,
    assertThat(fakeWatchClock.getPendingTasks().size()).isEqualTo(1);
        VERSION_2, TIME_INCREMENT * 2, errorsV2, true);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "B", rdsResourceWatcher);
    verifyResourceMetadataAcked(LDS, LDS_RESOURCE, listener, VERSION_1, TIME_INCREMENT);
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "A", edsResourceWatcher);
    // {B.1} -> version 1
            status -> status.getCode() == Status.Code.NOT_FOUND
   * Tests that a NACKed LDS resource update drops the cached resource when fail_on_data_errors
    verifyResourceMetadataRequested(RDS, rdsResourceTwo);
    verifyResourceValidInvalidCount(1, 1, 1, xdsServerInfo.target(), RDS.typeUrl());
    statusOrUpdate = cdsUpdateCaptor.getValue();
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    }
    List<String> candidates = Arrays.asList(
    Any clusterEds = Any.pack(
    validateGoldenClusterLoadAssignment(edsUpdate);
  public void simpleFlowControl() throws Exception {
  @SuppressWarnings("unchecked")
        )));
    verify(watcher).onResourceChanged(argThat(statusOr ->
    inOrder.verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
    faultConfig = (FaultConfig) ldsUpdate.httpConnectionManager().virtualHosts().get(1)

        ldsResourceWatcher);
        LDS, LDS_RESOURCE, testListenerVhosts, VERSION_2, TIME_INCREMENT * 3);
  private static final int VHOST_SIZE = 2;
        + "Cluster cluster.googleapis.com: aggregate ClusterConfig.clusters must not be empty";
      }
        fakeClock.getScheduledExecutorService());

    BootstrapInfo bootstrapInfo =
    edsUpdate = statusOrUpdate.getValue();
        TIME_INCREMENT);
    List<Message> endpointsV1 = ImmutableList.of(lbEndpointHealthy);
        "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/cluster1";
    OutlierDetection outlierDetectionXds = OutlierDetection.newBuilder()
    EdsUpdate edsUpdate = statusOrUpdate.getValue();
    verify(cdsResourceWatcher).onResourceChanged(argThat(
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
import static org.mockito.Mockito.mock;
  public void reportLoadStatsToServer() {
                        SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
import io.grpc.xds.client.XdsClient.ResourceMetadata;
        "ADS stream closed with OK before receiving a response");
            .setMaxEjectionTime(Duration.newBuilder().setSeconds(Long.MAX_VALUE))
    assertThat(statusOrUpdate.hasValue()).isTrue();
    String anotherCdsResource = CDS_RESOURCE + "2";
    // Management server sends back CDS response with UpstreamTlsContext.

        edsResourceWatcher);
        RDS_RESOURCE, rdsResourceWatcher);
        "envoy.transport_sockets.tls", hcmFilter);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
        edsResourceWatcher);
      return "EMPTY";
import io.grpc.xds.XdsClusterResource.CdsUpdate.ClusterType;
      throw new UnsupportedOperationException();
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
                "",
    call.verifyRequest(EDS, Arrays.asList(EDS_RESOURCE, edsResourceTwo), "", "", NODE);
    ldsWatcherInOrder.verify(ldsResourceWatcher).onAmbientError(
    call.sendResponse(CDS, clusters, VERSION_1, "0000");
    // Client sends an ACK LDS request.
        argThat(statusOr -> !statusOr.hasValue()
    String errorMsg = "CDS response Cluster 'cluster.googleapis.com2' validation error: "
  @Test

  }
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
                    .setPath("/service/method"))
                        .newBuilder()
    verifyServerFailureCount(2, 1, xdsServerInfo.target());
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
                ImmutableList.of(
        )),
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    // The resource is still ACKED at VERSION_1 (no changes).

   *     href="https://github.com/grpc/proposal/blob/master/A40-csds-support.md#ads-parsing-logic-update-continue-after-first-error">
    verifyResourceMetadataRequested(LDS, LDS_RESOURCE);
    verifyResourceMetadataRequested(EDS, "B");
  private BootstrapInfo buildBootStrap(String serverUri) {
                "",
  @Captor
        argThat(status -> status.getCode() == Status.Code.NOT_FOUND));
        ldsResourceWatcher);
    }
    verifySubscribedResourcesMetadataSizes(1, 0, 1, 0);
  @Test(expected = ResourceInvalidException.class)
    verifySubscribedResourcesMetadataSizes(2, 0, 0, 0);
    assertWithMessage(name + "version").that(metadata.getVersion()).isEqualTo(versionInfo);
  private static final String LISTENER_RESOURCE =
        "A.1", Any.pack(mf.buildClusterLoadAssignment("A.1", endpointsV1, dropOverloads)),
  }

        ));
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
   *
        ldsResourceWatcher);
                            mf.buildLbEndpoint("192.168.0.2", 9090, "healthy", 3,
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
    // Correct resource is in the middle to ensure processing continues on errors.
    fakeClock.forwardNanos(retryTask.getDelay(TimeUnit.NANOSECONDS));
  public void flowControlAbsent() throws Exception {
    }
        latch.countDown();

    new Thread(() -> {

        "grpc/server?xds.resource.listening_address=0.0.0.0:8000", 7000, "0.0.0.0", filterChain);
    protected abstract Message buildListenerWithApiListenerForRds(
    barrier.await();
        xdsClientMetricReporter);

  public void tearDown() {
    verifyResourceMetadataNacked(
    call.sendResponse(CDS, testClusterRoundRobin, VERSION_1, "0000");
    call.verifyRequestNack(EDS, subscribedResourceNames, VERSION_1, "0001", NODE, errorsV2);
    ArgumentCaptor<StatusOr<EdsUpdate>> edsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
    StatusOr<CdsUpdate> capturedUpdate2 = watcher1Captor.getAllValues().get(1);
        mf.buildEdsCluster(CDS_RESOURCE, null, "round_robin", null, null, false, null,


    } finally {
      verifyRequestNack(type, ImmutableList.of(resource), versionInfo, nonce, node, errorMessages);
        LDS, LISTENER_RESOURCE, packedListener, VERSION_2, TIME_INCREMENT * 3);
    xdsServerInfo = ServerInfo.create(SERVER_URI, CHANNEL_CREDENTIALS, false,
                    "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/%s",
    // The response is NACKed with the same error message.


    assertWithMessage(name + "status").that(metadata.getStatus()).isEqualTo(status);
        "A.1", Any.pack(mf.buildClusterLoadAssignment("A.1", endpointsV1, dropOverloads)),
        "google-sds-config-default", "ROOTCA", false);
        errorsV2, true);
    assertThat(cdsUpdate.edsServiceName()).isEqualTo(null);
    StatusOr<LdsUpdate> statusOrUpdate = ldsUpdateCaptor.getValue();
    verify(rdsResourceWatcher).onResourceChanged(argThat(statusOr ->
    verify(edsResourceWatcher).onResourceChanged(edsUpdateCaptor.capture());
    assertThat(cdsUpdate3.lrsServerInfo()).isEqualTo(xdsServerInfo);
    statusOrUpdate = ldsUpdateCaptor.getValue();
    verify(cdsResourceWatcher, times(2)).onResourceChanged(cdsUpdateCaptor.capture());
        MessagePrinter.INSTANCE,
            "envoy.transport_sockets.tls", null, null
        rdsResourceNameWithWrongType, mf.buildOpaqueVirtualHosts(VHOST_SIZE)));
    assertThat(edsUpdate.localityLbEndpointsMap)
        .containsExactly(
  /**
 * Copyright 2019 The gRPC Authors
    Any clusterAggregate =
    List<Any> clusters = ImmutableList.of(

    call.verifyRequestNack(
            ImmutableList.of(
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "C", ldsResourceWatcher);
  @Test
    xdsClient = new XdsClientImpl(
    }

    StatusOr<RdsUpdate> capturedUpdate2 = watcher1Captor.getAllValues().get(1);
  private static final String SERVER_URI_EMPTY_AUTHORITY = "trafficdirector3.googleapis.com";
    // trigger an EDS resource unsubscription.
  @Test
    assertThat(statusOrUpdate.hasValue()).isTrue();
    call.verifyRequest(EDS, subscribedResourceNames, VERSION_1, "0000", NODE);
  /**
    Message filterChain = mf.buildFilterChain(
    DiscoveryRpcCall call = startResourceWatcher(XdsClusterResource.getInstance(), CDS_RESOURCE,
  private static final String VERSION_3 = "44";
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    verifyServerFailureCount(3, 1, xdsServerInfo.target());
  public void cdsResourceUpdatedWithDuplicate() {
import io.grpc.xds.XdsListenerResource.LdsUpdate;
    call.verifyRequest(LDS, subscribedResourceNames, VERSION_1, "0000", NODE);
        String name, @Nullable Any typedConfig, boolean isOptional);
  }
        xdsTransportFactory,
    DiscoveryRpcCall call = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
        Collections.<String>emptyList(), downstreamTlsContext, "envoy.transport_sockets.bad1",
    verify(xdsClientMetricReporter, times(times)).reportServerFailure(

  public void ldsResourceDeleted_failOnDataErrors_false() {
    StatusOr<RdsUpdate> rdsStatusOr = rdsUpdateCaptor.getValue();
    @SuppressWarnings("unchecked")
  @Test(expected = ResourceInvalidException.class)
        new TlsContextManagerImpl(bootstrapInfo),
  public void edsDuplicateLocalityInTheSamePriority() {
  @Test
    verifySubscribedResourcesMetadataSizes(0, 2, 0, 2);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();

    verifyResourceMetadataAcked(RDS, "A.1", resourcesV11.get("A.1"), VERSION_1, TIME_INCREMENT * 2);
    StatusOr<EdsUpdate> statusOrUpdate = captor.getValue();
      // Check metric data.
            "dns-service-bar.googleapis.com", 443, "round_robin", null, null, false, null, null)),
import io.grpc.internal.JsonUtil;
    return new XdsClientImpl(
    ImmutableMap<String, Any> resourcesV1 = ImmutableMap.of(

    String description = (expectedMsg.isEmpty() ? "" : expectedMsg + " ") + "nodeID: " + NODE_ID;

  }
      if (!(unpackedResource instanceof StringValue)) {
   * {@link #testClusterLoadAssignment}.
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    verify(watcher).onResourceChanged(argThat(statusOr ->
    verifySubscribedResourcesMetadataSizes(0, 0, 0, 2);
                        true, "endpoint-host-name", ImmutableMap.of())),
    Status error = capturedUpdate.getStatus();
  protected abstract static class MessageFactory {

  }

import java.util.Map;
  public void edsResourceUpdated() {

                "authority.xds.com",
      callback_ReportServerConnection();
  public void setUp() throws IOException {
    call.verifyRequest(LDS, Collections.singletonList(LISTENER_RESOURCE), "0", "0000", NODE);
    String rdsResourceNameWithWrongType =
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_RESOURCE, watcher);
    edsWatcherInOrder.verify(edsResourceWatcher).onResourceChanged(
    xdsClient.watchXdsResource(XdsEndpointResource.getInstance(), "B.1", edsResourceWatcher);
      throws ResourceInvalidException {
    protected abstract Any buildWrappedResource(Any originalResource);
            DropOverload.create("throttle", 1000));
        fakeClock.getScheduledExecutorService(),
      assertWithMessage(name + "errorState").that(metadata.getErrorState()).isNotNull();
    assertThat(cdsUpdate.maxConcurrentRequests()).isNull();
        TIME_INCREMENT);
    @Override
        @Override
    Message downstreamTlsContext = CommonTlsContextTestsUtil.buildTestDownstreamTlsContext(
        bootstrapInfo,
    call.verifyRequest(CDS, CDS_RESOURCE, VERSION_1, "0000", NODE);
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
    call.verifyRequestNack(
    call.sendResponse(LDS, testListenerVhosts, VERSION_1, "0000");
    assertThat(cdsUpdate.clusterName()).isEqualTo(CDS_RESOURCE);
    verifyResourceValidInvalidCount(1, 3, 0, xdsServerInfo.target(), EDS.typeUrl());
  private Server xdsServer;
        VERSION_2, TIME_INCREMENT * 2, errorsV2, true);
    verify(ldsResourceWatcher).onResourceChanged(ldsUpdateCaptor.capture());
      verifyResourceMetadataAcked(CDS, "A", resourcesV2.get("A"), VERSION_2, TIME_INCREMENT * 2);
            "Wrong configuration: xds server does not exist for resource " + ldsResourceName)));
    verifyResourceMetadataRequested(LDS, LISTENER_RESOURCE);
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
    verify(ldsResourceWatcher, never()).onAmbientError(any(Status.class));
    verifySubscribedResourcesMetadataSizes(1, 0, 0, 0);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "B.1", rdsResourceWatcher);
    // All errors recorded in the metadata of successfully unpacked subscribed resources.
        versionInfo, updateTimeNanos, false);
    verify(rdsResourceWatcher).onResourceChanged(rdsUpdateCaptor.capture());
        .build()
    StatusOr<CdsUpdate> statusOrUpdate = cdsUpdateCaptor.getValue();
        .isEqualTo(XdsClientImpl.INITIAL_RESOURCE_FETCH_TIMEOUT_SEC);
    DiscoveryRpcCall call = resourceDiscoveryCalls.poll();
  private Any testRouteConfig;
  protected abstract MessageFactory createMessageFactory();
    ScheduledTask retryTask =
        RDS.typeUrl());
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    cdsWatcherInOrder.verify(cdsResourceWatcher).onResourceChanged(
  @Test
    assertThat(certificateProviderInstance.getCertificateName()).isEqualTo("cert1");
    call.sendResponse(LDS, testListenerRds, VERSION_2, "0001");
    DiscoveryRpcCall call1 = startResourceWatcher(XdsListenerResource.getInstance(), LDS_RESOURCE,
    DiscoveryRpcCall call = startResourceWatcher(XdsEndpointResource.getInstance(), EDS_RESOURCE,
    String rdsResourceTwo = "route-bar.googleapis.com";
  }
            && statusOr.getStatus().getCode() == Code.UNAVAILABLE));
  }
    verifyResourceMetadataRequested(LDS, "A");
      try {
    CdsUpdate cdsUpdate3 = capturedUpdate3.getValue();
    assertThat(cdsUpdate.dnsHostName()).isEqualTo(dnsHostAddr + ":" + dnsHostPort);

        fakeClock.getScheduledExecutorService(),
        "xdstp://authority.xds.com/envoy.config.route.v3.RouteConfiguration/route1";
    List<Any> listeners = ImmutableList.of(Any.pack(listener));
    assertThat(statusOrUpdate.hasValue()).isTrue();
      }
  @Test
import io.grpc.Context.CancellableContext;
  /**
    assertThat(cdsUpdate.lrsServerInfo()).isNull();
    client.watchXdsResource(XdsListenerResource.getInstance(), LDS_RESOURCE, ldsResourceWatcher);
      verifyGoldenListenerVhosts(lastValue.getValue());
  @Test
    verifyResourceMetadataAcked(
   */
        xdsTransportFactory,
    CdsUpdate cdsUpdate = statusOrUpdate.getValue();
        barrier.await();
    ScheduledTask retryTask =
    call.sendResponse(LDS, testListenerRds, VERSION_1, "0000");
    public String typeName() {
    verifyResourceMetadataAcked(LDS, "C", resourcesV3.get("C"), VERSION_3, TIME_INCREMENT * 3);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), cdsResourceTwo, watcher1);
        rdsResourceWatcher);
        )),
   *
  @Test
    Any updatedClusterLoadAssignment = Any.pack(mf.buildClusterLoadAssignment(EDS_RESOURCE,
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
            && statusOr.getStatus().getCode() == Code.UNKNOWN));
        arg -> !arg.hasValue() && arg.getStatus().getDescription().contains(RDS_RESOURCE)));
        argThat(status -> status.getCode() == Code.UNAVAILABLE));


    String errorMsg = "my fault";
    ResourceWatcher<EdsUpdate> watcher = mock(ResourceWatcher.class);
    @SuppressWarnings("unchecked")
    verifyResourceMetadataAcked(RDS, RDS_RESOURCE, testRouteConfig, VERSION_1, TIME_INCREMENT);
    verifyGoldenListenerVhosts(statusOrUpdate.getValue());
            .setMatch(
  }
  /**
  }
        Any.pack(mf.buildEdsCluster(CDS_RESOURCE, EDS_RESOURCE, "round_robin", null, null, false,
    verifySubscribedResourcesMetadataSizes(0, 1, 0, 0);
    assertThat(channelForEmptyAuthority).isNotNull();
        MessagePrinter.INSTANCE,

    io.envoyproxy.envoy.config.route.v3.Route route =
  }


    // Reset backoff sequence and retry after backoff.
    ImmutableMap<String, Any> resourcesV2 = ImmutableMap.of(
        timeProvider,
    callback_ReportServerConnection();
    assertThat(fakeClock.getPendingTasks(LDS_RESOURCE_FETCH_TIMEOUT_TASK_FILTER)).isEmpty();
  public void edsResourceDeletedByCds() {
    Any testListenerVhosts = Any.pack(mf.buildListenerWithApiListener(
    try {
    verifyNoInteractions(edsResourceWatcher);
                io.envoyproxy.envoy.config.route.v3.RouteMatch.newBuilder()
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), "C", rdsResourceWatcher);
    verifyResourceMetadataRequested(RDS, RDS_RESOURCE);
                    ImmutableList.of(Bootstrapper.ServerInfo.create(
    StatusOr<RdsUpdate> statusOrUpdate = rdsUpdateCaptor.getValue();
  }
