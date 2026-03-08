
  }
          .edsServiceName(edsServiceName)
  }
          .lrsServerInfo(lrsServerInfo)
      // Private, use CdsUpdate.forAggregate() instead.
              .getInstanceName()
    }

    LbConfig lbConfig = ServiceConfigUtil.unwrapLoadBalancingConfig(lbPolicyConfig);
import io.envoyproxy.envoy.config.cluster.v3.CircuitBreakers.Thresholds;
                          @Nullable UpstreamTlsContext upstreamTlsContext,
        "Cluster " + clusterName + ": unsupported built-in discovery type: " + type);
        enableLeastRequest);
      case CLUSTERDISCOVERYTYPE_NOT_SET:
          && combinedCertificateValidationContext.getDefaultValidationContext()
    Cluster.CustomClusterType customType = cluster.getClusterType();
      throws ResourceInvalidException {
            "Cluster " + clusterName + ": field eds_cluster_config must be set to indicate to use"

      ROUND_ROBIN, RING_HASH, LEAST_REQUEST
  private static final String TYPE_URL_UPSTREAM_TLS_CONTEXT_V2 =
    if (cluster.hasCircuitBreakers()) {

        throw new ResourceInvalidException(
      Builder ringHashLbPolicy(Long minRingSize, Long maxRingSize) {
 *
          assignment.getEndpoints(0).getLbEndpoints(0);
    } else if (type.equals(Cluster.DiscoveryType.LOGICAL_DNS)) {
    abstract static class Builder {
import com.google.common.base.MoreObjects;
      }
import io.grpc.xds.EnvoyServerProtoData.OutlierDetection;
    if (configOrError.getError() != null) {
        throw new ResourceInvalidException(
      return null;
      throws ResourceInvalidException {
      }
            "Cluster " + clusterName + ": malformed UpstreamTlsContext: " + e);
    // Validate the LB config by trying to parse it with the corresponding LB provider.
    }
      return StructOrError.fromError("Cluster " + clusterName + ": malformed ClusterConfig: " + e);
    return instance;
    if (isEnabledOrcaLrsPropagation) {
import java.util.Set;
    }
          .isHttp11ProxyAvailable(false)
          .upstreamTlsContext(upstreamTlsContext)
    NameResolver.ConfigOrError configOrError = loadBalancerRegistry.getProvider(
      validateCommonTlsContext(upstreamTlsContext.getCommonTlsContext(), certProviderInstances,
          .clusterType(ClusterType.LOGICAL_DNS)
    // Only valid for EDS or LOGICAL_DNS cluster.
        if (certificateValidationContext.getVerifyCertificateSpkiCount() > 0) {
import com.google.protobuf.Message;
  }
                + "upstream-tls-context");
      }
        return StructOrError.fromError(

  private static String getRootCertInstanceName(CommonTlsContext commonTlsContext) {
    public final String toString() {
import com.google.common.base.Strings;
import io.grpc.xds.client.XdsClient.ResourceUpdate;
    } catch (ResourceInvalidException e) {
      if (certProviderInstances == null || !certProviderInstances.contains(rootCaInstanceName)) {
import static com.google.common.base.Preconditions.checkNotNull;
                                 BackendMetricPropagation backendMetricPropagation) {
          + configOrError.getError());

      } catch (ClassCastException e) {
    // Alternative resource name to be used in EDS requests.
    @AutoValue.Builder
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
          "outlier_detection max_ejection_percent is > 100");
          .maxConcurrentRequests(maxConcurrentRequests)
      // Fall back to deprecated field (field 4) in CombinedValidationContext
      }
 * You may obtain a copy of the License at
    if (cluster.hasOutlierDetection()) {
      if (commonTlsContext.getValidationContext().hasCaCertificateProviderInstance()) {

      }
    // Only valid for AGGREGATE cluster.
                          BackendMetricPropagation backendMetricPropagation) {
          || assignment.getEndpoints(0).getLbEndpointsCount() != 1) {

      throw new ResourceInvalidException("Invalid message type: " + unpackedMessage.getClass());
  }
import io.grpc.NameResolver;
          .add("maxConcurrentRequests", maxConcurrentRequests())
    if (commonTlsContext.hasTlsParams()) {


      "type.googleapis.com/envoy.api.v2.auth.UpstreamTlsContext";
  static final String AGGREGATE_CLUSTER_TYPE_NAME = "envoy.clusters.aggregate";
      protected abstract Builder lrsServerInfo(ServerInfo lrsServerInfo);
    // FIXME(chengyuanzhang): delete this after UpstreamTlsContext's toString() is fixed.
    // Corresponding DNS name to be used if upstream endpoints of the cluster is resolvable
          ? Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_LEAST_REQUEST"))
        throw new ResourceInvalidException(
  @Nullable
                maxRingSize.doubleValue())));
          BackendMetricPropagation backendMetricPropagation);
    // Only valid for EDS or LOGICAL_DNS cluster.
          .add("clusterType", clusterType())
        hasTransportSocket = wrappedTransportSocket.hasTransportSocket();
    }
import io.grpc.xds.XdsClusterResource.CdsUpdate;
          maxConcurrentRequests = Integer.toUnsignedLong(threshold.getMaxRequests().getValue());
        if (certificateValidationContext.hasCustomValidatorConfig()) {
                + ": LOGICAL DNS clusters must NOT have a custom resolver name set");
            .getCaCertificateProviderInstance().getInstanceName();
            "Cluster " + clusterName + ": only support LRS for the same management server");
import com.google.common.collect.ImmutableList;
  static io.envoyproxy.envoy.config.cluster.v3.OutlierDetection validateOutlierDetection(
    return StructOrError.fromStruct(CdsUpdate.forAggregate(
    String typeName = customType.getName();
  static void validateCommonTlsContext(
    @Nullable
  }
  @Override
          "common-tls-context with validation_context_sds_secret_config is not supported");
      if (!lbEndpoint.hasEndpoint() || !lbEndpoint.getEndpoint().hasAddress()
        && outlierDetection.getFailurePercentageThreshold().getValue() > 100) {
      return newBuilder(clusterName)
    } else if (commonTlsContext.hasCombinedValidationContext()) {
            certProviderInstances, serverInfo);

          .add("lbPolicyConfig", lbPolicyConfig())
      case TYPE:
      if (!cluster.hasLoadAssignment()) {
    }
          = commonTlsContext.getCombinedValidationContext();
        && !(isEnabledXdsHttpConnect
      protected abstract Builder parsedMetadata(ImmutableMap<String, Object> parsedMetadata);
  }


      CertificateValidationContext certificateValidationContext = null;
    }
          // Exclude upstreamTlsContext and outlierDetection as their string representations are
          .add("dnsHostName", dnsHostName())
          || !lbEndpoint.getEndpoint().getAddress().hasSocketAddress()) {
    if (cluster.getTransportSocketMatchesCount() > 0) {
    }
  }
      backendMetricPropagation = BackendMetricPropagation.fromMetricSpecs(
    return null;
        throw new ResourceInvalidException(
      if (hasNegativeValues(outlierDetection.getMaxEjectionTime())) {
    } else if (certProviderInstances == null || !certProviderInstances.contains(certInstanceName)) {
  }

    if (cluster.hasLrsServer()) {
    boolean isHttp11ProxyAvailable = false;
    }
      String instanceName = combinedCertificateValidationContext
  @VisibleForTesting
  @VisibleForTesting


      return MoreObjects.toStringHelper(this)
    if (outlierDetection.hasFailurePercentageThreshold()
import java.util.List;
          : Boolean.parseBoolean(

    // via DNS.
      protected abstract Builder upstreamTlsContext(UpstreamTlsContext upstreamTlsContext);
    @Nullable
      // Private, use ringHashLbPolicy(long, long).
      throw new ResourceInvalidException(structOrError.getErrorDetail());
    ImmutableMap<String, ?> lbPolicyConfig = LoadBalancerConfigFactory.newConfig(cluster,
      throws ResourceInvalidException {
      // Private, use ringHashLbPolicy(long, long).
      }
      Set<String> certProviderInstances)
      protected abstract Builder minRingSize(long minRingSize);
                        .transport_sockets.tls.v3.UpstreamTlsContext.class,
    if (structOrError.getErrorDetail() != null) {
      return StructOrError.fromError("Cluster " + clusterName

      // Private, use leastRequestLbPolicy(int).
        args.getServerInfo(), loadBalancerRegistry);
            "Cluster " + clusterName + ": LOGICAL_DNS clusters must have a single host");
  static final String TRANSPORT_SOCKET_NAME_HTTP11_PROXY =
  @SuppressWarnings("unchecked")


      if (commonTlsContext.getTlsCertificatesCount() > 0) {
      }

      isHttp11ProxyAvailable = true;

      String dnsHostName = String.format(
            "outlier_detection base_ejection_time has a negative value");
    @Nullable
      throw new ResourceInvalidException(
          "transport-socket with name " + transportSocket.getName() + " not supported.");
    // Only valid for LOGICAL_DNS cluster.
      }

        && outlierDetection.getEnforcingFailurePercentage().getValue() > 100) {
    String rootCaInstanceName = getRootCertInstanceName(commonTlsContext);
      EDS, LOGICAL_DNS, AGGREGATE
      if (socketAddress.getPortSpecifierCase() != SocketAddress.PortSpecifierCase.PORT_VALUE) {
            validateUpstreamTlsContext(
  @Override
      io.envoyproxy.envoy.config.cluster.v3.OutlierDetection outlierDetection)
    }
          "Failed to parse lb config for cluster '" + cluster.getName() + "': "
          "outlier_detection enforcing_success_rate is > 100");

    abstract String clusterName();
      }
        && outlierDetection.getEnforcingSuccessRate().getValue() > 100) {
class XdsClusterResource extends XdsResourceType<CdsUpdate> {
    if (outlierDetection.hasInterval()) {

      if (server) {
    }
    if (commonTlsContext.hasValidationContextSdsSecretConfig()) {
  @AutoValue
        && TRANSPORT_SOCKET_NAME_HTTP11_PROXY.equals(transportSocket.getName()))) {
      if (certificateValidationContext != null) {
import io.grpc.LoadBalancerRegistry;
    abstract ServerInfo lrsServerInfo();
      return newBuilder(clusterName)
            "ca_certificate_provider_instance name '" + rootCaInstanceName
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
      protected abstract Builder clusterType(ClusterType clusterType);
    String clusterName = cluster.getName();

        return StructOrError.fromError(
  }
    if (rootCaInstanceName == null) {
    if (!(unpackedResource instanceof Cluster)) {
        return StructOrError.fromError(
          .getCombinedValidationContext().hasDefaultValidationContext()) {

    }
          .backendMetricPropagation(null);
          .clusterName(clusterName)
                                 @Nullable UpstreamTlsContext upstreamTlsContext,
          .isHttp11ProxyAvailable(isHttp11ProxyAvailable)
    try {
      }
 * See the License for the specific language governing permissions and
              "custom_validator_config in default_validation_context is not supported");
    if (commonTlsContext.hasTlsCertificateProviderInstance()) {
      return commonTlsContext.getTlsCertificateProviderInstance().getInstanceName();
          upstreamTlsContext, isHttp11ProxyAvailable, backendMetricPropagation));
                unpackCompatibleType(transportSocket.getTypedConfig(),
      }
          cluster.getEdsClusterConfig();

      certProviderInstances = args.getBootstrapInfo().certProviders().keySet();
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
      return StructOrError.fromError(
      if (!Durations.isValid(outlierDetection.getMaxEjectionTime())) {
                + "' not defined in the bootstrap file.");
    Long maxConcurrentRequests = null;
          .add("edsServiceName", edsServiceName())
                certProviderInstances));
      throws ResourceInvalidException {
import io.grpc.internal.GrpcUtil;
      MetadataRegistry registry = MetadataRegistry.getInstance();
            "Cluster " + clusterName
    }
      abstract CdsUpdate build();
  }
        }
    OutlierDetection outlierDetection = null;
                    io.envoyproxy.envoy.extensions
          "outlier_detection enforcing_failure_percentage is > 100");
            ImmutableMap.of("minRingSize", minRingSize.doubleValue(), "maxRingSize",
    return upstreamTlsContext;
    abstract OutlierDetection outlierDetection();
import com.google.protobuf.InvalidProtocolBufferException;
        return this.lbPolicyConfig(ImmutableMap.of("least_request_experimental",

        throw new ResourceInvalidException(
  @Override
    }
 *
      if (!server && (!enableSystemRootCerts
      throw new ResourceInvalidException(
  private final LoadBalancerRegistry loadBalancerRegistry
    io.envoyproxy.envoy.extensions.clusters.aggregate.v3.ClusterConfig clusterConfig;
            "Cluster " + clusterName
      if (!edsClusterConfig.getEdsConfig().hasAds()
  }
    @Nullable

    if (hasTransportSocket && TRANSPORT_SOCKET_NAME_TLS.equals(transportSocket.getName())) {
      case CLUSTER_TYPE:

      for (Thresholds threshold : thresholds) {
          .add("prioritizedClusterNames", prioritizedClusterNames())
    if (outlierDetection.hasMaxEjectionPercent()
      }
      }
  protected Class<Cluster> unpackedClassName() {
    if (outlierDetection.hasEnforcingSuccessRate()
      validateUpstreamTlsContext(
            ImmutableMap.of("choiceCount", choiceCount.doubleValue())));
  public String typeName() {
import io.grpc.internal.ServiceConfigUtil.LbConfig;
    }
      } catch (InvalidProtocolBufferException | ResourceInvalidException e) {
    }
      // Private, use one of the static factory methods instead.
      throw new ResourceInvalidException(
      default:

        return StructOrError.fromError(
      return StructOrError.fromStruct(CdsUpdate.forEds(
      throw new ResourceInvalidException(
      List<Thresholds> thresholds = cluster.getCircuitBreakers().getThresholdsList();
      } else if (commonTlsContext.hasCombinedValidationContext() && commonTlsContext
      protected abstract Builder outlierDetection(OutlierDetection outlierDetection);
      io.envoyproxy.envoy.config.cluster.v3.Cluster.EdsClusterConfig edsClusterConfig =
        int matchSubjectAltNamesCount = certificateValidationContext.getMatchSubjectAltNamesCount();

              "require_signed_certificate_timestamp in default_validation_context is not "

          clusterName, dnsHostName, lrsServerInfo, maxConcurrentRequests,

      protected abstract Builder maxConcurrentRequests(Long maxConcurrentRequests);
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
      protected abstract Builder isHttp11ProxyAvailable(boolean isHttp11ProxyAvailable);
            "Cluster " + cluster.getName() + ": unspecified cluster discovery type");
          Locale.US, "%s:%d", socketAddress.getAddress(), socketAddress.getPortValue());
    private static Builder newBuilder(String clusterName) {
  abstract static class CdsUpdate implements ResourceUpdate {
        lbConfig.getPolicyName()).parseLoadBalancingPolicyConfig(
    }
                          @Nullable ServerInfo lrsServerInfo, @Nullable Long maxConcurrentRequests,
    return ((Cluster) unpackedResource).getName();
 * distributed under the License is distributed on an "AS IS" BASIS,
  @VisibleForTesting
        return StructOrError.fromError(
      updateBuilder.parsedMetadata(parsedFilterMetadata);
    // Outlier detection configuration.
      return StructOrError.fromError(
      }
        : null;

    } catch (InvalidProtocolBufferException e) {
        }
        transportSocket = wrappedTransportSocket.getTransportSocket();
        structOrError = parseNonAggregateCluster(cluster,
    boolean hasTransportSocket = cluster.hasTransportSocket();
  public static boolean enableSystemRootCerts =
        if (threshold.getPriority() != RoutingPriority.DEFAULT) {
        return StructOrError.fromError(
          : null;
            "ca_certificate_provider_instance or system_root_certs is required in "

          clusterName, edsServiceName, lrsServerInfo, maxConcurrentRequests, upstreamTlsContext,

    return true;
 *     http://www.apache.org/licenses/LICENSE-2.0
    return Cluster.class;
                    TYPE_URL_UPSTREAM_TLS_CONTEXT, TYPE_URL_UPSTREAM_TLS_CONTEXT_V2),
      }

      if (combinedCertificateValidationContext.hasDefaultValidationContext()
          throw new ResourceInvalidException(
      Builder leastRequestLbPolicy(Integer choiceCount) {
      } catch (InvalidProtocolBufferException e) {
      // Private, use CdsUpdate.forLogicalDns() instead.

              "verify_certificate_hash in default_validation_context is not supported");
          && ! edsClusterConfig.getEdsConfig().hasSelf()) {
      // Private, use one of the static factory methods instead.
  static final String ADS_TYPE_URL_CDS =
    abstract ImmutableMap<String, Object> parsedMetadata();
                + ": LOGICAL_DNS clusters must have an endpoint with address and socket_address");
      return StructOrError.fromError("Cluster " + clusterName
          throw new ResourceInvalidException(
            "EDS service_name must be set when Cluster resource has an xdstp name");


    }

            .getDefaultValidationContext();
          .add("lrsServerInfo", lrsServerInfo())
    if (outlierDetection.hasMaxEjectionTime()) {
            validateOutlierDetection(cluster.getOutlierDetection()));
                          @Nullable OutlierDetection outlierDetection,
                          boolean isHttp11ProxyAvailable,
            "Cluster " + clusterName + ": LOGICAL_DNS clusters must have a single "
          "CertificateProvider instance name '" + certInstanceName
  }
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
    @Nullable
      String edsServiceName = null;
      }
    return updateBuilder.build();
        if (threshold.hasMaxRequests()) {
    if (type == Cluster.DiscoveryType.EDS) {

          .isHttp11ProxyAvailable(isHttp11ProxyAvailable)
      "type.googleapis.com/envoy.extensions.transport_sockets.http_11_proxy.v3"
    return StructOrError.fromError(
    return duration.getSeconds() < 0 || duration.getNanos() < 0;
          .maxRingSize(0)
    CdsUpdate.Builder updateBuilder = structOrError.getStruct();
    }
          .add("choiceCount", choiceCount())
  /** xDS resource update for cluster-level configuration. */
          "Cluster " + clusterName + ": unsupported custom cluster type: " + typeName);

      if (assignment.getEndpointsCount() != 1

      SocketAddress socketAddress = lbEndpoint.getEndpoint().getAddress().getSocketAddress();
    @Nullable
        certificateValidationContext = commonTlsContext.getCombinedValidationContext()
        }
          || !CommonTlsContextUtil.isUsingSystemRootCerts(commonTlsContext))) {
          cluster.getLrsReportEndpointMetricsList());
      CommonTlsContext.CombinedCertificateValidationContext combinedCertificateValidationContext
      }
    if (hasTransportSocket && isEnabledXdsHttpConnect
  @VisibleForTesting
    abstract boolean isHttp11ProxyAvailable();
    static Builder forEds(String clusterName, @Nullable String edsServiceName,
import io.grpc.internal.ServiceConfigUtil;
      if (!cluster.getLrsServer().hasSelf()) {
                                 @Nullable ServerInfo lrsServerInfo,
    abstract ImmutableMap<String, Struct> filterMetadata();

      return StructOrError.fromStruct(CdsUpdate.forLogicalDns(
  }
    }
      protected abstract Builder lbPolicyConfig(ImmutableMap<String, ?> lbPolicyConfig);
          + ": aggregate ClusterConfig.clusters must not be empty");
      lrsServerInfo = serverInfo;
                + "locality_lb_endpoint and a single lb_endpoint");
          .dnsHostName(dnsHostName)
          throw new ResourceInvalidException(
      Builder roundRobinLbPolicy() {
  public boolean shouldRetrieveResourceKeysForArgs() {
    switch (cluster.getClusterDiscoveryTypeCase()) {
          registry.parseMetadata(cluster.getMetadata());
        return instanceName;
        }

import io.envoyproxy.envoy.extensions.transport_sockets.http_11_proxy.v3.Http11ProxyUpstreamTransport;
  }
    abstract String edsServiceName();
  @Override

      io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint lbEndpoint =
  protected boolean isFullStateOfTheWorld() {
      }
    @Nullable
          throw new ResourceInvalidException(
        return StructOrError.fromError(

  private static final String TYPE_URL_CLUSTER_CONFIG =
          + ": transport-socket-matches not supported.");
import com.google.protobuf.util.Durations;
 * you may not use this file except in compliance with the License.
  @Override
            "outlier_detection base_ejection_time is not a valid Duration");
    UpstreamTlsContext upstreamTlsContext = null;
                + ": LOGICAL DNS clusters socket_address must have port_value");
    ServerInfo lrsServerInfo = null;
    }
      }
import java.util.Locale;
    // Max number of concurrent requests can be sent to this cluster.
                                  Set<String> certProviderInstances,
 *
  }
            "tls_certificate_provider_instance is required in downstream-tls-context");
        throw new ResourceInvalidException("outlier_detection interval is not a valid Duration");
      @SuppressWarnings("deprecation")
  public String typeUrl() {
 * Copyright 2022 The gRPC Authors
    @Override
    abstract ImmutableList<String> prioritizedClusterNames();
    String clusterName = cluster.getName();
  private static String getIdentityCertInstanceName(CommonTlsContext commonTlsContext) {
    }
      if (hasNegativeValues(outlierDetection.getBaseEjectionTime())) {
    StructOrError<CdsUpdate.Builder> structOrError;
            .getInstanceName();
        return this.lbPolicyConfig(ImmutableMap.of("ring_hash_experimental",
    }
          .upstreamTlsContext(upstreamTlsContext)
                + " EDS over ADS or self ConfigSource");

  protected CdsUpdate doParse(Args args, Message unpackedMessage) throws ResourceInvalidException {
    BackendMetricPropagation backendMetricPropagation = null;
      throw new ResourceInvalidException("common-tls-context is required in upstream-tls-context");
    Cluster.DiscoveryType type = cluster.getType();
        if (matchSubjectAltNamesCount > 0 && server) {
    }
          .add("maxRingSize", maxRingSize())
      throw new ResourceInvalidException(
            "tls_certificate_provider_instance is unset");
  @Override
    @Nullable
    if (clusterConfig.getClustersList().isEmpty()) {


      CommonTlsContext commonTlsContext, Set<String> certProviderInstances, boolean server)
        throw new ResourceInvalidException("outlier_detection interval has a negative value");
          .filterMetadata(ImmutableMap.of())
      if (commonTlsContext.getTlsCertificateSdsSecretConfigsCount() > 0) {
      } catch (ResourceInvalidException e) {
  }
        @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
  static boolean enableLeastRequest =
      }
        return StructOrError.fromError(
  @VisibleForTesting
      }
      protected abstract Builder dnsHostName(String dnsHostName);
        certificateValidationContext = commonTlsContext.getValidationContext();
      clusterConfig = unpackCompatibleType(customType.getTypedConfig(),
    abstract int choiceCount();
                .http_11_proxy.v3.Http11ProxyUpstreamTransport.class);
import io.envoyproxy.envoy.config.core.v3.TransportSocket;
      }
    return instanceName;
/*
      }
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
      protected abstract Builder choiceCount(int choiceCount);

import com.google.common.annotations.VisibleForTesting;
    }
    @SuppressWarnings("deprecation")
    return ADS_TYPE_URL_CDS;
        return combinedCertificateValidationContext.getDefaultValidationContext()
          .choiceCount(0)
        break;
  private static StructOrError<CdsUpdate.Builder> parseAggregateCluster(Cluster cluster) {
    if (outlierDetection.hasBaseEjectionTime()) {
          "Failed to parse xDS filter metadata for cluster '" + cluster.getName() + "': "
      }
import com.google.protobuf.Duration;
    if (!(unpackedMessage instanceof Cluster)) {
    abstract BackendMetricPropagation backendMetricPropagation();
    if (hasTransportSocket && !TRANSPORT_SOCKET_NAME_TLS.equals(transportSocket.getName())
                                  LoadBalancerRegistry loadBalancerRegistry)

  protected String extractResourceName(Message unpackedResource) {
        structOrError = parseAggregateCluster(cluster);
    }
  static io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext
          .maxConcurrentRequests(maxConcurrentRequests)
      // Private, use one of the static factory methods instead.


        throw new ResourceInvalidException(
      protected abstract Builder edsServiceName(String edsServiceName);
  private static final String TYPE_URL_UPSTREAM_TLS_CONTEXT =
    if (outlierDetection.hasEnforcingFailurePercentage()
      // Private, use one of the static factory methods instead.
        && TRANSPORT_SOCKET_NAME_HTTP11_PROXY.equals(transportSocket.getName())) {
          io.envoyproxy.envoy.extensions.clusters.aggregate.v3.ClusterConfig.class,
  static boolean isEnabledXdsHttpConnect =

          .prioritizedClusterNames(ImmutableList.copyOf(prioritizedClusterNames));
      // edsServiceName is required if the CDS resource has an xdstp name.
        edsServiceName = edsClusterConfig.getServiceName();
        throw new ResourceInvalidException(
import com.google.auto.value.AutoValue;
        if (certificateValidationContext.getVerifyCertificateHashCount() > 0) {
        ? commonTlsContext.getTlsCertificateCertificateProviderInstance().getInstanceName()
            "Cluster " + clusterName + ": malformed Http11ProxyUpstreamTransport: " + e);
          continue;
    }
          + ".Http11ProxyUpstreamTransport";
          .minRingSize(0)
            "Cluster " + clusterName + ": malformed outlier_detection: " + e);
      }
            .getTypedConfig().unpack(io.envoyproxy.envoy.extensions.transport_sockets
import com.google.common.collect.ImmutableMap;
import com.google.protobuf.Struct;
        if (certificateValidationContext.hasCrl()) {
import io.grpc.xds.client.BackendMetricPropagation;
                                 @Nullable Long maxConcurrentRequests,
      protected abstract Builder backendMetricPropagation(
    }

    abstract String dnsHostName();
          TYPE_URL_CLUSTER_CONFIG, null);
  private static final XdsClusterResource instance = new XdsClusterResource();
    if (certInstanceName == null) {
  @VisibleForTesting
    if (commonTlsContext.hasValidationContext()) {

package io.grpc.xds;
              + e.getMessage(), e);
        throw new ResourceInvalidException(
    static Builder forLogicalDns(String clusterName, String dnsHostName,
    static Builder forAggregate(String clusterName, List<String> prioritizedClusterNames) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              "match_subject_alt_names only allowed in upstream_tls_context");
    abstract long maxRingSize();
          .clusterType(ClusterType.AGGREGATE)
    if (commonTlsContext.hasCustomHandshaker()) {
        lbConfig.getRawConfigValue());
                                  ServerInfo serverInfo,
        }
      throw new ResourceInvalidException(

      try {
    abstract UpstreamTlsContext upstreamTlsContext();

        }
          false);
    return "CDS";

      return new AutoValue_XdsClusterResource_CdsUpdate.Builder()
      // Private, use one of the static factory methods instead.
    }
      = LoadBalancerRegistry.getDefaultRegistry();

      if (instanceName != null) {
import javax.annotation.Nullable;
  static boolean hasNegativeValues(Duration duration) {


import io.envoyproxy.envoy.config.core.v3.RoutingPriority;

      protected abstract Builder clusterName(String clusterName);
    // Load report server info for reporting loads via LRS.
      if (!socketAddress.getResolverName().isEmpty()) {
import io.grpc.xds.internal.security.CommonTlsContextUtil;
          .hasCaCertificateProviderInstance()) {
import io.grpc.xds.client.XdsResourceType;
      if (!edsClusterConfig.getServiceName().isEmpty()) {
      Cluster cluster, Set<String> certProviderInstances, ServerInfo serverInfo) {
          ? combinedCertificateValidationContext.getValidationContextCertificateProviderInstance()
    }
      try {
    enum LbPolicy {
        && outlierDetection.getMaxEjectionPercent().getValue() > 100) {
          .add("clusterName", clusterName())
      if (!Durations.isValid(outlierDetection.getBaseEjectionTime())) {
          // cumbersome.
 * Licensed under the Apache License, Version 2.0 (the "License");
        ImmutableMap.copyOf(cluster.getMetadata().getFilterMetadataMap()));
      }
      throw new ResourceInvalidException(
    abstract long minRingSize();

    return true;
      }
  }
            "outlier_detection max_ejection_time is not a valid Duration");
        if (certificateValidationContext.hasRequireSignedCertificateTimestamp()) {
    abstract ClusterType clusterType();
    }

    if (upstreamTlsContext.hasCommonTlsContext()) {
      protected abstract Builder filterMetadata(ImmutableMap<String, Struct> filterMetadata);
      ImmutableMap<String, Object> parsedFilterMetadata =
    }

      if (hasNegativeValues(outlierDetection.getInterval())) {
    return processCluster((Cluster) unpackedMessage, certProviderInstances,
        throw new ResourceInvalidException(
 * limitations under the License.
    // TLS context used to connect to connect to this cluster.
      // Private, use CdsUpdate.forEds() instead.
    } else {
            "Cluster " + clusterName
    if (!typeName.equals(AGGREGATE_CLUSTER_TYPE_NAME)) {
        clusterName, clusterConfig.getClustersList()));

    // List of underlying clusters making of this aggregate cluster.
        upstreamTlsContext = UpstreamTlsContext.fromEnvoyProtoUpstreamTlsContext(
        return commonTlsContext.getValidationContext().getCaCertificateProviderInstance()
      throw new ResourceInvalidException("common-tls-context with tls_params is not supported");
    }
        Http11ProxyUpstreamTransport wrappedTransportSocket = transportSocket
      }
    try {
    }
      protected abstract Builder prioritizedClusterNames(List<String> prioritizedClusterNames);
    updateBuilder.lbPolicyConfig(lbPolicyConfig);
    }
      checkNotNull(prioritizedClusterNames, "prioritizedClusterNames");
    } else {
      if (commonTlsContext.hasValidationContext()) {
          .add("minRingSize", minRingSize())
    // Only valid if lbPolicy is "least_request_experimental".
                                 boolean isHttp11ProxyAvailable,
    }
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_XDS_SYSTEM_ROOT_CERTS", true);
import static io.grpc.xds.client.LoadStatsManager2.isEnabledOrcaLrsPropagation;
          .outlierDetection(outlierDetection)

    // Only valid if lbPolicy is "ring_hash_experimental".
      "type.googleapis.com/envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext";
        outlierDetection = OutlierDetection.fromEnvoyOutlierDetection(
      ClusterLoadAssignment assignment = cluster.getLoadAssignment();
            "outlier_detection max_ejection_time has a negative value");
    updateBuilder.filterMetadata(
      }
    abstract Long maxConcurrentRequests();
      }
      protected abstract Builder maxRingSize(long maxRingSize);
          .lrsServerInfo(lrsServerInfo)
    }
          outlierDetection, isHttp11ProxyAvailable, backendMetricPropagation));

      // If the service_name field is set, that value will be used for the EDS request.
          .backendMetricPropagation(backendMetricPropagation);
        break;
      "type.googleapis.com/envoy.extensions.clusters.aggregate.v3.ClusterConfig";
    }
    abstract ImmutableMap<String, ?> lbPolicyConfig();
            "Cluster " + clusterName
        return StructOrError.fromError(
      throw new ResourceInvalidException(
        return StructOrError.fromError(
        throw new ResourceInvalidException(


    // Only valid for EDS or LOGICAL_DNS cluster.
          .toString();
              System.getProperty("io.grpc.xds.experimentalEnableLeastRequest", "true"));
              + "' not defined in the bootstrap file.");
        return StructOrError.fromError(
      !Strings.isNullOrEmpty(System.getenv("GRPC_EXPERIMENTAL_ENABLE_LEAST_REQUEST"))
                  + "supported");
      if ((edsServiceName == null) && clusterName.toLowerCase(Locale.ROOT).startsWith("xdstp:")) {
    return outlierDetection;
        return StructOrError.fromError(

      }
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_XDS_HTTP_CONNECT", false);
              "verify_certificate_spki in default_validation_context is not supported");
          "outlier_detection failure_percentage_threshold is > 100");
    }
      }
    if (args.getBootstrapInfo() != null && args.getBootstrapInfo().certProviders() != null) {
    // Fall back to deprecated field (field 11) for backward compatibility with Istio
  public static XdsClusterResource getInstance() {
    String instanceName = commonTlsContext.hasTlsCertificateCertificateProviderInstance()
      throw new ResourceInvalidException(
  static CdsUpdate processCluster(Cluster cluster,


      io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext upstreamTlsContext,
 */
          .clusterType(ClusterType.EDS)
 * Unless required by applicable law or agreed to in writing, software
    /// Only valid for EDS cluster.

                + ": invalid transport_socket type in Http11ProxyUpstreamTransport");
  private static StructOrError<CdsUpdate.Builder> parseNonAggregateCluster(
        return this.lbPolicyConfig(ImmutableMap.of("round_robin", ImmutableMap.of()));
          throw new ResourceInvalidException(
    TransportSocket transportSocket = cluster.getTransportSocket();
      return newBuilder(clusterName)
  }
    String certInstanceName = getIdentityCertInstanceName(commonTlsContext);
    enum ClusterType {
        }
import static io.grpc.xds.client.Bootstrapper.ServerInfo;
          "common-tls-context with custom_handshaker is not supported");
          .hasValidationContextCertificateProviderInstance()
    }
    // Only valid if lbPolicy is "ring_hash_experimental".
        }

          .backendMetricPropagation(backendMetricPropagation);
      "type.googleapis.com/envoy.config.cluster.v3.Cluster";
      if (!Durations.isValid(outlierDetection.getInterval())) {
            "tls_certificate_provider_instance is unset");
    }
    }
      try {
  @Override

    Set<String> certProviderInstances = null;
}
          throw new ResourceInvalidException("crl in default_validation_context is not supported");
          .parsedMetadata(ImmutableMap.of())
    }
