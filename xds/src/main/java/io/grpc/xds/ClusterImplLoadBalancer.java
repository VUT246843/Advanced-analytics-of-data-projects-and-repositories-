
        return result;
    }
              ? (UpstreamTlsContext)sslContextProviderSupplier.getTlsContext()
/**
    childLbHelper.updateSslContextProviderSupplier(config.tlsContext);

import io.grpc.NameResolver;
import java.util.ArrayList;
          if (args.getCallOptions().getOption(XdsNameResolver.AUTO_HOST_REWRITE_KEY) != null
  private final class ClusterImplLbHelper extends ForwardingLoadBalancerHelper {
          (lrsServerInfo == null)
          Subchannel subchannel = result.getSubchannel();
      @Override
  @Nullable
     * This includes both top-level metrics (CPU, memory, application utilization) and named
    }
      childSwitchLb.requestConnection();
    }
              ClientStreamTracer.Factory orcaTracerFactory = OrcaPerRequestUtil.getInstance()
    private List<EquivalentAddressGroup> withAdditionalAttributes(
      return new ClusterImplSubchannel(subchannel, localityAtomicReference);
      if (childLbHelper != null) {
    }
    }
      return Status.INTERNAL.withDescription("No cluster configuration found");
              : null;
        childLbHelper.updateSslContextProviderSupplier(null);
      }
      this.maxConcurrentRequests =
        @Override
  private static final class CountingStreamTracerFactory extends
        for (DropOverload dropOverload : dropPolicies) {
    }
      }
          List<DropOverload> dropPolicies, long maxConcurrentRequests,
      ClusterLocality clusterLocality = createClusterLocalityFromAttributes(
      if (delegate == null) {
            stats.recordCallFinished(status);
                  .newOrcaClientStreamTracerFactory(tracerFactory, new OrcaPerRpcListener(stats));
    private BackendMetricPropagation backendMetricPropagation;
        }
    if (childSwitchLb != null) {
              && args.getCallOptions().getOption(XdsNameResolver.AUTO_HOST_REWRITE_KEY)) {

    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
      // selections because the channel will disregard the chosen (not-ready) subchannel.

import io.grpc.xds.client.Locality;
    }

    @VisibleForTesting
    if (dropStats != null) {
    } else {
        }
            .build());
    }
package io.grpc.xds;

          attrsBuilder.set(ATTR_SUBCHANNEL_ADDRESS_NAME, hostname);
  private static final Attributes.Key<AtomicReference<ClusterLocality>> ATTR_CLUSTER_LOCALITY =
          @Override
import io.grpc.ClientStreamTracer.StreamInfo;
      stats.recordBackendLoadMetricStats(report.getNamedMetrics());
        dropPolicies = dropOverloads;

        @Nullable ClientStreamTracer.Factory delegate) {
   * Represents the {@link ClusterLocalityStats} and network locality name of a cluster.
                                               (TlsContextManager) xdsClient.getSecurityConfig())
    logger.log(XdsLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);
        childLbHelper = null;
import io.grpc.xds.XdsNameResolverProvider.CallCounterProvider;
import io.grpc.ConnectivityStateInfo;
    if (config == null) {
                Status.UNAVAILABLE.withDescription("Dropped: " + dropOverload.category()));
      if (isEnabledOrcaLrsPropagation) {
    private SslContextProviderSupplier sslContextProviderSupplier;
        this.filterMetadata = checkNotNull(filterMetadata, "filterMetadata");
          Subchannel delegate, AtomicReference<ClusterLocality> localityAtomicReference) {
  @Override
      if (Objects.equals(this.maxConcurrentRequests, maxConcurrentRequests)) {
      return new ForwardingClientStreamTracer() {
      this.inFlights = checkNotNull(inFlights, "inFlights");
import io.grpc.xds.ClusterImplLoadBalancerProvider.ClusterImplConfig;
  private final XdsLogger logger;
    String getClusterLocalityName() {
  @VisibleForTesting
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
      if (config.lrsServerInfo != null) {
        };
      AtomicReference<ClusterLocality> localityAtomicReference = new AtomicReference<>(
    @Override
 *
      List<EquivalentAddressGroup> addresses = withAdditionalAttributes(args.getAddresses());
  static final class ClusterLocality {
      private final Subchannel delegate;
    }
    protected Helper delegate()  {
 * limitations under the License.
  @Override
 * you may not use this file except in compliance with the License.
  private static final class OrcaPerRpcListener implements OrcaPerRequestReportListener {
                  oldClusterLocality.release();
      this.clusterLocalityStats = localityStats;
            logger.log(XdsLogLevel.INFO, "Drop request with category: {0}",
      return new ClusterLocality(localityStats, localityName);
    }
      // In case of not (which really shouldn't), loads are aggregated under an empty
    }
          clusterLocality);
import java.util.List;
import io.grpc.Metadata;
 * Load balancer for cluster_impl_experimental LB policy. This LB policy is the child LB policy of
              @Override
          Map<String, Struct> filterMetadata) {
  private ClusterImplLbHelper childLbHelper;
        return delegate;
            if (stats != null) {
    private final ClusterLocalityStats stats;
  }
    }
      List<EquivalentAddressGroup> newAddresses = new ArrayList<>();
                  result.getSubchannel().getAttributes().get(ATTR_CLUSTER_LOCALITY).get()
 */
      }
      if (locality == null) {
  }
        if (hostname != null) {
import io.grpc.util.GracefulSwitchLoadBalancer;
        this.localityAtomicReference = localityAtomicReference;
          }
  private final Helper helper;
      edsServiceName = config.edsServiceName;
    private OrcaPerRpcListener(ClusterLocalityStats stats) {

              : DEFAULT_PER_CLUSTER_MAX_CONCURRENT_REQUESTS;
import io.grpc.xds.internal.security.SecurityProtocolNegotiators;
          if (enableCircuitBreaking) {
  public void shutdown() {
import io.grpc.Attributes;
              ? null
      updateBalancingState(currentState, currentPicker);

    private void updateSslContextProviderSupplier(@Nullable UpstreamTlsContext tlsContext) {
    if (callCounterProvider == null) {
        }
              if (dropStats != null) {
      };
      helper.updateBalancingState(
      // locality.
      args = args.toBuilder().setAddresses(addresses).setAttributes(attrsBuilder.build()).build();
    private final class ClusterImplSubchannel extends ForwardingSubchannel {
    private final ClusterLocalityStats stats;
              result = result.copyWithStreamTracerFactory(orcaTracerFactory);
                      .getClusterLocalityName();
  private String edsServiceName;
      // Currently, we extract locality data from the first address, even before the subchannel is
    logger.log(XdsLogLevel.INFO, "Created");

    public void onLoadReport(MetricReport report) {
  static final Attributes.Key<String> ATTR_SUBCHANNEL_ADDRESS_NAME =
            .setAttributes(attributes.toBuilder()
      dropStats.release();
      if (GrpcUtil.getFlag("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE", false)) {
    InternalLogId logId = InternalLogId.allocate("cluster-impl-lb", helper.getAuthority());
      }
      this.inFlights = checkNotNull(inFlights, "inFlights");
        PickResult result = delegate.pickSubchannel(args);

      cluster = config.cluster;
    @Nullable
            report.getCpuUtilization(),
 *
      this.backendMetricPropagation = backendMetricPropagation;

    private final AtomicLong inFlights;

        updateBalancingState(currentState, currentPicker);
        @Nullable BackendMetricPropagation backendMetricPropagation) {
  }
      }
  /**
      public void updateAddresses(List<EquivalentAddressGroup> addresses) {
    this.helper = checkNotNull(helper, "helper");
    private List<DropOverload> dropPolicies = Collections.emptyList();
            result = result.copyWithSubchannel(subchannel);
                      localityAtomicReference.getAndSet(updatedClusterLocality);
      childSwitchLb.shutdown();
  public void requestConnection() {
      this.filterMetadata = ImmutableMap.copyOf(filterMetadata);
          }

import java.util.concurrent.atomic.AtomicLong;
    childLbHelper.updateBackendMetricPropagation(config.backendMetricPropagation);
          args.getAddresses().get(0).getAttributes());
        return;
          int rand = random.nextInt(1_000_000);
            report.getMemoryUtilization(),
    private final ClusterLocalityStats clusterLocalityStats;

    ClusterLocalityStats getClusterLocalityStats() {
              SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER,
                result.getSubchannel().getAttributes().get(ATTR_SUBCHANNEL_ADDRESS_NAME));
    private final ClientStreamTracer.Factory delegate;
              }
  private String cluster;
      // attributes with its locality, including endpoints in LOGICAL_DNS clusters.
          public void streamClosed(Status status) {
    private void updateDropPolicies(List<DropOverload> dropOverloads) {

      final ClusterLocalityStats localityStats =


import com.google.common.base.Strings;
    private long maxConcurrentRequests = DEFAULT_PER_CLUSTER_MAX_CONCURRENT_REQUESTS;
          || Boolean.parseBoolean(System.getenv("GRPC_XDS_EXPERIMENTAL_CIRCUIT_BREAKING"));
    @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
            subchannel = ((ClusterImplLbHelper.ClusterImplSubchannel) subchannel).delegate();
        @Override
  // The following fields are effectively final.
                dropStats.recordDroppedRequest();
      // This is mainly to accommodate scenarios where a Load Balancing API (like "pick first")


            io.grpc.xds.XdsAttributes.ATTR_CLUSTER_NAME, cluster);
    }
import io.grpc.ClientStreamTracer;
 * configurations to requests sent to the corresponding cluster, such as drop policies, circuit
          ConnectivityState.TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
}
import java.util.Locale;

      // might return the subchannel before it is READY. Typically, we wouldn't report load for such
import io.grpc.xds.client.LoadStatsManager2.ClusterDropStats;
    ClusterLocality(ClusterLocalityStats localityStats, String localityName) {
      childSwitchLb = new GracefulSwitchLoadBalancer(childLbHelper);
                if (xdsClient != null && newState.getState().equals(ConnectivityState.READY)) {
    }
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      stats.recordCallStarted();

      private RequestLimitingSubchannelPicker(SubchannelPicker delegate,

    }
      return helper;
    private void updateBackendMetricPropagation(

   * A decorated {@link LoadBalancer.Helper} that applies configurations for connections
import io.grpc.services.MetricReport;
import io.grpc.xds.orca.OrcaPerRequestUtil;
 * Copyright 2020 The gRPC Authors
      }
  private CallCounterProvider callCounterProvider;
/*
        this.delegate = delegate;
      }
  private final ThreadSafeRandom random;
        clusterLocalityStats.release();
      // Assume load report server does not change throughout cluster lifetime.
          callCounterProvider.getOrCreate(config.cluster, config.edsServiceName),
      childLbHelper = new ClusterImplLbHelper(
 * Licensed under the Apache License, Version 2.0 (the "License");
  private ClusterDropStats dropStats;

              args.getPickDetailsConsumer().addOptionalLabel("grpc.lb.locality", localityName);
      this.clusterLocalityName = localityName;
              result.getSubchannel().getAttributes().get(ATTR_CLUSTER_LOCALITY);
    private ClusterImplLbHelper(AtomicLong inFlights, @Nullable ServerInfo lrsServerInfo) {
              : null;
      this.lrsServerInfo = lrsServerInfo;
    if (xdsClient == null) {
        newAddresses.add(new EquivalentAddressGroup(eag.getAddresses(), attrBuilder.build()));
import io.grpc.internal.GrpcUtil;
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
  }
      }
          }
 * See the License for the specific language governing permissions and
        }

                  String.format(Locale.US, "Cluster max concurrent requests limit of %d exceeded",
          maxConcurrentRequests != null
      }
     * metrics, filtered according to the backend metric propagation configuration.
          delegate().streamClosed(status);
            .get(XdsInternalAttributes.ATTR_ADDRESS_NAME);
          .set(ATTR_CLUSTER_LOCALITY, localityAtomicReference);
    private CountingStreamTracerFactory(
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
      if (Objects.equals(currentTlsContext,  tlsContext)) {
      // Endpoint addresses resolved by ClusterResolverLoadBalancer should always contain
        delegate().updateAddresses(withAdditionalAttributes(addresses));
                result.getStreamTracerFactory(),
        this.maxConcurrentRequests = maxConcurrentRequests;
    private final String clusterLocalityName;
        localityAtomicReference.get().release();
import java.util.Collections;
            result = PickResult.withSubchannel(result.getSubchannel(),
    }
    if (childSwitchLb != null) {
              return PickResult.withDrop(Status.UNAVAILABLE.withDescription(
              ? new SslContextProviderSupplier(tlsContext,

  private XdsClient xdsClient;
      final Subchannel subchannel = delegate().createSubchannel(args);
  private GracefulSwitchLoadBalancer childSwitchLb;
      @Override


    private final AtomicLong inFlights;
      private final List<DropOverload> dropPolicies;
     * Copies ORCA metrics from {@link MetricReport} to {@link ClusterLocalityStats}

                  stats, inFlights, result.getStreamTracerFactory());
        ClusterLocalityStats stats, AtomicLong inFlights,
     */
      currentPicker =  newPicker;
          if (subchannel instanceof ClusterImplLbHelper.ClusterImplSubchannel) {

 * Unless required by applicable law or agreed to in writing, software
                }
      final ClientStreamTracer delegatedTracer = delegate.newClientStreamTracer(info, headers);
  @Override
              ? maxConcurrentRequests
      }
    /**
  @VisibleForTesting
              String localityName =
 * LB policy in the xDS load balancing hierarchy. This LB policy applies cluster-level
        if (sslContextProviderSupplier != null) {
      currentState = newState;
      return newAddresses;
      @Override

    private class RequestLimitingSubchannelPicker extends SubchannelPicker {
          return delegatedTracer;
  ClusterImplLoadBalancer(Helper helper, ThreadSafeRandom random) {
          sslContextProviderSupplier != null
  }
    }
import javax.annotation.Nullable;
  static final long DEFAULT_PER_CLUSTER_MAX_CONCURRENT_REQUESTS = 1024L;
      public void shutdown() {
      Attributes.Builder attrsBuilder = args.getAttributes().toBuilder()


        delegate().start(
      private final SubchannelPicker delegate;

      String localityName = addressAttributes.get(EquivalentAddressGroup.ATTR_LOCALITY_NAME);
          attrBuilder.set(
      }
import io.grpc.xds.internal.XdsInternalAttributes;
              public void onSubchannelState(ConnectivityStateInfo newState) {
import java.util.Map;
      public void start(SubchannelStateListener listener) {
            .accept(filterMetadata);
    @Nullable



import io.grpc.xds.client.XdsLogger;
            inFlights.decrementAndGet();
                      createClusterLocalityFromAttributes(
import io.grpc.xds.client.BackendMetricPropagation;
        stats.recordTopLevelMetrics(
            }
              }

      SubchannelPicker picker = new RequestLimitingSubchannelPicker(
      protected Subchannel delegate() {
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
  /**
  public void handleNameResolutionError(Status error) {
      UpstreamTlsContext currentTlsContext =
    }
    childLbHelper.updateFilterMetadata(config.filterMetadata);
import io.grpc.ConnectivityState;
          newPicker, dropPolicies, maxConcurrentRequests, filterMetadata);
import io.grpc.xds.client.LoadStatsManager2.ClusterLocalityStats;

      private final long maxConcurrentRequests;
      this.delegate = delegate;
    @VisibleForTesting
      xdsClient = checkNotNull(attributes.get(io.grpc.xds.XdsAttributes.XDS_CLIENT), "xdsClient");
import io.grpc.xds.client.Bootstrapper.ServerInfo;
import io.grpc.Status;
      this.stats = checkNotNull(stats, "stats");
    }
        Attributes.Builder attrBuilder = eag.getAttributes().toBuilder().set(
  }
import io.grpc.xds.Endpoints.DropOverload;
    childLbHelper.updateMaxConcurrentRequests(config.maxConcurrentRequests);
    childSwitchLb.handleResolvedAddresses(
    @Override
    private ClusterLocality createClusterLocalityFromAttributes(Attributes addressAttributes) {
        List<EquivalentAddressGroup> addresses) {
      childSwitchLb.handleNameResolutionError(error);
                  edsServiceName, locality, backendMetricPropagation);
    @Nullable
    }
                  ClusterLocality oldClusterLocality =
      delegate().updateBalancingState(newState, picker);
import static io.grpc.xds.client.LoadStatsManager2.isEnabledOrcaLrsPropagation;
          if (rand < dropOverload.dropsPerMillion()) {
            ClusterLocalityStats stats = clusterLocality.get().getClusterLocalityStats();
              ClientStreamTracer.Factory tracerFactory = new CountingStreamTracerFactory(
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
import io.grpc.util.ForwardingLoadBalancerHelper;
            return PickResult.withDrop(
        args.getPickDetailsConsumer().addOptionalLabel("grpc.lb.backend_service", cluster);

            }

  ClusterImplLoadBalancer(Helper helper) {
    private void updateFilterMetadata(Map<String, Struct> filterMetadata) {

      }
        localityName = "";
  @Override
    private SubchannelPicker currentPicker = new FixedResultPicker(PickResult.withNoResult());
      }

        if (result.getStatus().isOk() && result.getSubchannel() != null) {
import io.grpc.internal.ForwardingClientStreamTracer;

import io.grpc.LoadBalancer;
          tlsContext != null
        protected ClientStreamTracer delegate() {
          inFlights.decrementAndGet();
     * such that they are included in the snapshot for the LRS report sent to the LRS server.
   */
      }
  }
    logger = XdsLogger.withLogId(logId);
      this.stats = checkNotNull(stats, "stats");
 * breakers.
      if (sslContextProviderSupplier != null) {
    Attributes attributes = resolvedAddresses.getAttributes();
import com.google.protobuf.Struct;
    private ConnectivityState currentState = ConnectivityState.IDLE;
      // This value for  ClusterLocality is not recommended for general use.
      return clusterLocalityName;
    this(helper, ThreadSafeRandomImpl.instance);
        locality = Locality.create("", "", "");
              sslContextProviderSupplier);
                listener.onSubchannelState(newState);
      private final Map<String, Struct> filterMetadata;
        String hostname = args.getAddresses().get(0).getAttributes()
import java.util.concurrent.atomic.AtomicReference;
 */
      callCounterProvider = attributes.get(io.grpc.xds.XdsAttributes.CALL_COUNTER_PROVIDER);
      }
    xdsClient = null;


        (ClusterImplConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
        delegate().shutdown();
        args.getCallOptions().getOption(ClusterImplLoadBalancerProvider.FILTER_METADATA_CONSUMER)
          config.lrsServerInfo);
        this.dropPolicies = dropPolicies;

    }
import io.grpc.xds.orca.OrcaPerRequestUtil.OrcaPerRequestReportListener;
      if (clusterLocalityStats != null) {
      }
import com.google.common.base.MoreObjects;
    ClusterImplConfig config =
            .setLoadBalancingPolicyConfig(config.childConfig)
    this.random = checkNotNull(random, "random");

import io.grpc.xds.ThreadSafeRandom.ThreadSafeRandomImpl;
    @Nullable

        this.delegate = delegate;
        dropStats = xdsClient.addClusterDropStats(config.lrsServerInfo, cluster, edsServiceName);
  static boolean enableCircuitBreaking =
                // Do nothing if LB has been shutdown
      @Override
    }
      @Override
          final AtomicReference<ClusterLocality> clusterLocality =
import java.util.Objects;
      @Override
      }
      }
  }
    }
   * or requests to endpoints in the cluster.
final class ClusterImplLoadBalancer extends LoadBalancer {
                      maxConcurrentRequests)));
          stats.recordCallFinished(status);
            if (dropStats != null) {
      ClientStreamTracer.Factory {
 * the priority_experimental LB policy and the parent LB policy of the weighted_target_experimental
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.EquivalentAddressGroup;
    void release() {
          if (clusterLocality != null) {
   */

import com.google.common.annotations.VisibleForTesting;
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
    if (childSwitchLb != null) {
    childLbHelper.updateDropPolicies(config.dropCategories);
          }

                          delegate.getConnectedAddressAttributes());
        return MoreObjects.toStringHelper(this).add("delegate", delegate).toString();
      return clusterLocalityStats;
    }
      private ClusterImplSubchannel(
import com.google.common.collect.ImmutableMap;

import io.grpc.xds.internal.security.SslContextProviderSupplier;
      // READY.
 *
                dropOverload.category());
        return;
    private void updateMaxConcurrentRequests(@Nullable Long maxConcurrentRequests) {
            }
import io.grpc.InternalLogId;
              .set(NameResolver.ATTR_BACKEND_SERVICE, cluster)
  @VisibleForTesting
        resolvedAddresses.toBuilder()

    }

          }
      inFlights.incrementAndGet();
      // However, we needed to ensure this case is handled.
import io.grpc.util.ForwardingSubchannel;
            });
      Attributes.Key.create("io.grpc.xds.ClusterImplLoadBalancer.clusterLocality");
      Attributes.Key.create("io.grpc.xds.ClusterImplLoadBalancer.addressName");
      Locality locality = addressAttributes.get(io.grpc.xds.XdsAttributes.ATTR_LOCALITY);
      if (!dropPolicies.equals(dropOverloads)) {
    if (cluster == null) {
                  ClusterLocality updatedClusterLocality =
  }
    return Status.OK;
    @Override

    private final ServerInfo lrsServerInfo;
        sslContextProviderSupplier.close();
          }
        public void streamClosed(Status status) {
        }
    }
            if (inFlights.get() >= maxConcurrentRequests) {
    private Map<String, Struct> filterMetadata = ImmutableMap.of();
  }
      Strings.isNullOrEmpty(System.getenv("GRPC_XDS_EXPERIMENTAL_CIRCUIT_BREAKING"))
import io.grpc.xds.client.XdsClient;
              .build())
    @Override

            report.getApplicationUtilization());
      }
    }
        }
      sslContextProviderSupplier =
      public String toString() {
 * You may obtain a copy of the License at
              dropStats.recordDroppedRequest(dropOverload.category());
        return new ClientStreamTracer() {

      for (EquivalentAddressGroup eag : addresses) {
    }
      private final AtomicReference<ClusterLocality> localityAtomicReference;
            new SubchannelStateListener() {
              : xdsClient.addClusterLocalityStats(lrsServerInfo, cluster,
                  // Get locality based on the connected address attributes
      public PickResult pickSubchannel(PickSubchannelArgs args) {
