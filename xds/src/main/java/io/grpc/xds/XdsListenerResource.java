    Filter.Provider provider = filterRegistry.get(typeUrl);
  }
  }
          break;
        expandedList.add(filterChainMatch);
    for (FilterChainMatch cur : crossProduct) {
  private static List<FilterChainMatch> expandOnSourcePorts(Collection<FilterChainMatch> set) {
      FilterRegistry filterRegistry,

    }
    // prefixRanges, applicationProtocols, sourcePrefixRanges, sourcePorts, serverNames
  @Nullable
import java.util.Set;
        for (EnvoyServerProtoData.CidrRange cidrRange : filterChainMatch.sourcePrefixRanges()) {
    String filterName = httpFilter.getName();
            + filterName);
    return true;
      List<VirtualHost> virtualHosts = extractVirtualHosts(
            ImmutableList.of(cidrRange),
        || (isForClient && !provider.isClientFilter())
      downstreamTlsContext =
    if (filterChainMatchSet != null) {
    }
      filterConfigs.add(new Filter.NamedFilterConfig(filterName, filterConfig.getStruct()));
      for (CidrRange cidrRange : filterChainMatch.prefixRanges()) {
        && ocspStaplePolicy != DownstreamTlsContext.OcspStaplePolicy.LENIENT_STAPLING) {
          "common-tls-context is required in downstream-tls-context");
            proto.getTransportSocket().getTypedConfig().unpack(DownstreamTlsContext.class);
        throw new ResourceInvalidException("FilterChainMatch must be unique. "
      for (io.envoyproxy.envoy.config.core.v3.CidrRange range
import com.google.protobuf.InvalidProtocolBufferException;
      // null disables FilterChainMatch uniqueness check, used for defaultFilterChain
        }
        defaultFilterChain, socketAddress == null ? null : socketAddress.getProtocol());
          "HttpConnectionManager with xff_num_trusted_hops unsupported");
      if (!TRANSPORT_SOCKET_NAME_TLS.equals(proto.getTransportSocket().getName())) {
    expandedList = expandOnSourcePorts(expandedList);
        hcmProto, filterRegistry, false /* isForClient */, args);
              filterChainMatch.serverNames(),
              filterChainMatch.prefixRanges(),
      }
              filterChainMatch.serverNames(),
          throw new ResourceInvalidException("NAMED_PORT is not supported in gRPC.");

    return EnvoyServerProtoData.Listener.create(proto.getName(), address, filterChains.build(),
      if (filterConfig == null) {
      return processServerSideListener(listener, args);
      if (!rds.getConfigSource().hasAds() && !rds.getConfigSource().hasSelf()) {
            + "Found duplicate: " + filterChainName);
  private LdsUpdate processClientSideListener(Listener listener, XdsResourceType.Args args)
  protected LdsUpdate doParse(Args args, Message unpackedMessage)
      checkNotNull(listener, "listener");
        maxStreamDuration = Durations.toNanos(options.getMaxStreamDuration());
        expandedList.add(filterChainMatch);
  private static List<FilterChainMatch> expandOnServerNames(Collection<FilterChainMatch> set) {
    }
    static LdsUpdate forApiListener(io.grpc.xds.HttpConnectionManager httpConnectionManager) {
        filterChainName,
          && (filterConfig == null || !isTerminalFilter(filterConfig.getStruct()))) {
    io.grpc.xds.HttpConnectionManager httpConnectionManager = parseHttpConnectionManager(
    // Parse inlined RouteConfiguration or RDS.
        filterRegistry, certProviderInstances, args));
    if (proto.getAddress().hasSocketAddress()) {
  @VisibleForTesting
        sourcePrefixRanges.build(),
        rawConfig = newTypedStruct.getValue();
      if (filterChainName.isEmpty()) {

    ImmutableList.Builder<CidrRange> prefixRanges = ImmutableList.builder();
      }
      }
      }

      DownstreamTlsContext downstreamTlsContextProto;
    EnvoyServerProtoData.DownstreamTlsContext downstreamTlsContext = null;
      }
        proto.getTransportProtocol());
 * See the License for the specific language governing permissions and
              filterChainMatch.prefixRanges(),
      i++;
              filterChainMatch.transportProtocol()));
import com.google.protobuf.Message;
      @Nullable Set<FilterChainMatch> filterChainMatchSet,

    TrafficDirection trafficDirection = proto.getTrafficDirection();
        sourceType = ConnectionSourceType.ANY;

    }
            InetAddresses.forString(range.getAddressPrefix()), range.getPrefixLen().getValue()));
      throw new ResourceInvalidException(
            + proto.getTransportSocket().getName() + " not supported.");
      }
  private static final String TRANSPORT_SOCKET_NAME_TLS = "envoy.transport_sockets.tls";

      validateCommonTlsContext(downstreamTlsContext.getCommonTlsContext(), certProviderInstances,
    for (FilterChainMatch filterChainMatch : set) {
    // Parse http filters.
 *
      }
    return expandedList;
          "Listener " + proto.getName() + " cannot have listener_filters");
      return io.grpc.xds.HttpConnectionManager.forRdsName(
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  static StructOrError<Filter.FilterConfig> parseHttpFilter(

    }
    if (listener.hasApiListener()) {
              filterChainMatchSet, certProviderInstances, args));
          expandedList.add(FilterChainMatch.create(filterChainMatch.destinationPort(),
        throw new ResourceInvalidException("Unknown source-type: " + proto.getSourceType());

        proto.getDestinationPort().getValue(),
    }
  @Override
        break;
    } catch (IllegalArgumentException ex) {
          EnvoyServerProtoData.DownstreamTlsContext.fromEnvoyProtoDownstreamTlsContext(
      String filterChainName,
import io.grpc.xds.EnvoyServerProtoData.CidrRange;
    @Nullable
              filterChainMatch.serverNames(),
    Set<String> filterChainNames = new HashSet<>();
  @Override
    Set<String> names = new HashSet<>();
  static final String TYPE_URL_HTTP_CONNECTION_MANAGER =
import io.envoyproxy.envoy.config.core.v3.TrafficDirection;
    }
    @Nullable
        throw new ResourceInvalidException(
    ArrayList<FilterChainMatch> expandedList = new ArrayList<>();
    SocketAddress socketAddress = null;
    try {
      filterChains.add(
    if (proto.hasUseOriginalDst()) {
        throw new ResourceInvalidException("transport-socket with name "
    if (!any.getTypeUrl().equals(TYPE_URL_HTTP_CONNECTION_MANAGER)) {
      }
  @Override
    // Parse FilterChainMatch.
            + "Found duplicate: " + cur);
      throws ResourceInvalidException {
  }
 *
  }
      if (filterChainMatch.serverNames().isEmpty()) {
    abstract EnvoyServerProtoData.Listener listener();
    }
      throw new ResourceInvalidException(
    } else {
    if (proto.hasTransportSocket()) {
              ImmutableList.of(cidrRange),
    } else {
      } else {
  }
    }
      return null;
    DownstreamTlsContext.OcspStaplePolicy ocspStaplePolicy = downstreamTlsContext
          listener.getApiListener().getApiListener(), HttpConnectionManager.class,

          "Invalid filter config for HttpFilter [" + filterName + "]: " + filterConfig.errorDetail);
              filterChainMatch.applicationProtocols(),
  @AutoValue
import static com.google.common.base.Preconditions.checkNotNull;
      Collection<FilterChainMatch> set) {
  protected String extractResourceName(Message unpackedResource) {
          "FilterChain " + filterChainName + " contains filter " + l4Filter.getName()
    return RouterFilter.ROUTER_CONFIG.equals(filterConfig);
  static io.grpc.xds.HttpConnectionManager parseHttpConnectionManager(
          expandedList.add(FilterChainMatch.create(filterChainMatch.destinationPort(),
      throw new ResourceInvalidException(

    }
    return "LDS";
      "type.googleapis.com/envoy.config.listener.v3.Listener";
      throw new ResourceInvalidException(
import static io.grpc.xds.XdsRouteConfigureResource.extractVirtualHosts;
 * distributed under the License is distributed on an "AS IS" BASIS,
        throw new ResourceInvalidException(
    }
      checkNotNull(httpConnectionManager, "httpConnectionManager");
 * limitations under the License.
      }
      }
              filterChainMatch.sourcePorts(),
    // null used to skip this check for defaultFilterChain.
import com.google.common.collect.ImmutableList;

      io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpFilter
  private LdsUpdate processServerSideListener(Listener proto, XdsResourceType.Args args)
          : proto.getSourcePrefixRangesList()) {
          parseFilterChain(fc, filterChainName, tlsContextManager, filterRegistry,
    // Parse HCM.

        TypedStruct typedStruct = httpFilter.getTypedConfig().unpack(TypedStruct.class);
        && !trafficDirection.equals(TrafficDirection.UNSPECIFIED)) {
        typeUrl = newTypedStruct.getTypeUrl();
      Set<String> certProviderInstances,
        ImmutableList.copyOf(proto.getApplicationProtocolsList()),
    for (io.envoyproxy.envoy.config.listener.v3.FilterChain fc : proto.getFilterChainsList()) {

    return Listener.class;
  private static List<FilterChainMatch> expandOnApplicationProtocols(
            "HttpConnectionManager contains invalid RDS: missing config_source");
    // Obtain max_stream_duration from Http Protocol Options.
 */
    String typeUrl = httpFilter.getTypedConfig().getTypeUrl();
    Any any = l4Filter.getTypedConfig();
        expandedList.add(filterChainMatch);
 * Unless required by applicable law or agreed to in writing, software
  }
    return expandedList;
      throw new ResourceInvalidException(
          null, certProviderInstances, args);
          + l4Filter.getName() + " failed to unpack message", e);
  static XdsListenerResource getInstance() {

    List<Filter.NamedFilterConfig> filterConfigs = new ArrayList<>();
            CidrRange.create(InetAddresses.forString(range.getAddressPrefix()),
      return io.grpc.xds.HttpConnectionManager.forVirtualHosts(


      switch (socketAddress.getPortSpecifierCase()) {
      Listener proto, TlsContextManager tlsContextManager,
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.Rds;
  }
      case EXTERNAL:
      if (filterChainMatch.sourcePrefixRanges().isEmpty()) {
              filterChainMatch.connectionSourceType(),
        // Generate a name, so we can identify it in the logs.
      socketAddress = proto.getAddress().getSocketAddress();
        }
              + " without typed_config");
    ConnectionSourceType sourceType;
        expandedList.add(FilterChainMatch.create(filterChainMatch.destinationPort(),

              filterChainMatch.transportProtocol()));
      if (!filterChainNames.add(filterChainName)) {
        sourcePrefixRanges.add(CidrRange.create(
  private static boolean isTerminalFilter(Filter.FilterConfig filterConfig) {
        }
        throw new ResourceInvalidException("The last HttpFilter must be a terminal filter: "
      throw new ResourceInvalidException("Invalid message type: " + unpackedMessage.getClass());
    if (args.getBootstrapInfo() != null && args.getBootstrapInfo().certProviders() != null) {
    try {
    }
      case ANY:
    }
      }
  private static final XdsListenerResource instance = new XdsListenerResource();
package io.grpc.xds;
      defaultFilterChain = parseFilterChain(

    if (downstreamTlsContext.hasCommonTlsContext()) {
import io.envoyproxy.envoy.config.listener.v3.Listener;
  }
              isForClient ? "client" : "server"));
      // May be empty. If it's not empty, required to be unique.
    FilterChainMatch filterChainMatch = parseFilterChainMatch(proto.getFilterChainMatch());
      validateFilterChainMatchForUniqueness(filterChainMatchSet, filterChainMatch);
class XdsListenerResource extends XdsResourceType<LdsUpdate> {
          "downstream-tls-context with require-sni is not supported");
        filterChainMatch,

import io.grpc.xds.EnvoyServerProtoData.ConnectionSourceType;
            "HttpConnectionManager contains invalid HttpFilter: "
  public String typeName() {
      default:
    // repeating fields to process:
        for (String serverName : filterChainMatch.serverNames()) {
  }
        (TlsContextManager) args.getSecurityConfig(),
  }
import static io.grpc.xds.XdsClusterResource.validateCommonTlsContext;
              filterChainMatch.connectionSourceType(),
    for (int i = 0; i < proto.getHttpFiltersCount(); i++) {
 * Copyright 2022 The gRPC Authors
      throws ResourceInvalidException {
    }
  static FilterChain parseFilterChain(
      throw new ResourceInvalidException("FilterChain " + filterChainName
    Set<String> certProviderInstances = null;
    }
    }
  @VisibleForTesting
      } else {
        || (!isForClient && !provider.isServerFilter())) {
  }
  }
    Set<FilterChainMatch> filterChainMatchSet = new HashSet<>();
    }
      }
import io.grpc.xds.EnvoyServerProtoData.FilterChainMatch;
      }

    return downstreamTlsContext;
          + "original_ip_detection_extensions unsupported");
        continue;
      if (typeUrl.equals(TYPE_URL_TYPED_STRUCT_UDPA)) {
      }
import com.github.udpa.udpa.type.v1.TypedStruct;
    for (FilterChainMatch filterChainMatch : set) {
          parseHttpFilter(httpFilter, filterRegistry, isForClient);
    if (!proto.getListenerFiltersList().isEmpty()) {
      certProviderInstances = args.getBootstrapInfo().certProviders().keySet();
  @Override
        prefixRanges.build(),
          maxStreamDuration, rds.getRouteConfigName(), filterConfigs);
    }
      return new io.grpc.xds.AutoValue_XdsListenerResource_LdsUpdate(httpConnectionManager, null);
      throw new ResourceInvalidException(
          "FilterChain " + filterChainName + " contains filter " + l4Filter.getName()
          "HttpFilter [" + filterName + "] is not optional and has no typed config");
  abstract static class LdsUpdate implements ResourceUpdate {
        break;
      try {
            filterChainMatch.sourcePorts(),
      io.envoyproxy.envoy.config.listener.v3.FilterChain proto,
    }
    // Unpack HttpConnectionManager from the Listener.
        defaultFilterChainName = "chain_default";
      } else {
              ImmutableList.of(applicationProtocol),
    );
              filterChainMatch.transportProtocol()));
    long maxStreamDuration = 0;
    if (downstreamTlsContext.hasRequireSni()) {
          proto.getRouteConfig(), filterRegistry, args);
          + ".HttpConnectionManager";
        for (String applicationProtocol : filterChainMatch.applicationProtocols()) {
  @Override
            filterChainMatch.connectionSourceType(),
    }
    if (!trafficDirection.equals(TrafficDirection.INBOUND)
          proto.getDefaultFilterChain(), defaultFilterChainName, tlsContextManager, filterRegistry,

    ArrayList<FilterChainMatch> expandedList = new ArrayList<>();
  }
          expandedList.add(FilterChainMatch.create(filterChainMatch.destinationPort(),
      throws ResourceInvalidException {
  private static List<FilterChainMatch> expandOnPrefixRange(FilterChainMatch filterChainMatch) {
  protected boolean isFullStateOfTheWorld() {
    Message rawConfig = httpFilter.getTypedConfig();
  }
    if (filterConfig.errorDetail != null) {
  private static FilterChainMatch parseFilterChainMatch(
              filterChainMatch.sourcePorts(),

    }
  protected Class<Listener> unpackedClassName() {
      Set<FilterChainMatch> filterChainMatchSet,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        downstreamTlsContext,

    } else {
    if (!httpFilter.hasTypedConfig()) {
  @VisibleForTesting
          "HttpFilter [" + filterName + "] contains invalid proto: " + e);
      throw new ResourceInvalidException("Failed to create CidrRange", ex);
    return false;
    ArrayList<FilterChainMatch> expandedList = new ArrayList<>();
              filterChainMatch.prefixRanges(),
            filterChainMatch.sourcePrefixRanges(),
}
      }
  // hard-coded: currently router config is the only terminal filter.
              filterChainMatch.applicationProtocols(),
    try {
    abstract io.grpc.xds.HttpConnectionManager httpConnectionManager();
    String address = null;
      if (filterChainMatch.applicationProtocols().isEmpty()) {
            + " failed to unpack message", e);
      return isOptional ? null : StructOrError.fromError(
              filterChainMatch.connectionSourceType(),
          httpFilter, FilterRegistry filterRegistry, boolean isForClient) {
        case PORT_VALUE:
      return StructOrError.fromError(
      if (address.isEmpty()) {
    switch (proto.getSourceType()) {
    ConfigOrError<? extends FilterConfig> filterConfig = provider.parseFilterConfig(rawConfig);
      throw new ResourceInvalidException("HttpConnectionManager with "
      XdsResourceType.Args args)
  public String typeUrl() {
    List<FilterChainMatch> crossProduct = getCrossProduct(filterChainMatch);
      if (options.hasMaxStreamDuration()) {
  static final String ADS_TYPE_URL_LDS =
        throw new ResourceInvalidException("FilterChain " + filterChainName
        filterChainName = "chain_" + i;
    if (filterChainMatch.prefixRanges().isEmpty()) {
    if (!(unpackedResource instanceof Listener)) {
    }

import com.google.common.annotations.VisibleForTesting;
  }
 * you may not use this file except in compliance with the License.
  }

            filterChainMatch.applicationProtocols(),
    if (proto.getFiltersCount() != 1) {
          expandedList.add(FilterChainMatch.create(filterChainMatch.destinationPort(),


import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager;
    } catch (InvalidProtocolBufferException e) {
        prefixRanges.add(
      String defaultFilterChainName = proto.getDefaultFilterChain().getName();
    }
      return StructOrError.fromError(
    if (proto.hasDefaultFilterChain()) {
    return StructOrError.fromStruct(filterConfig.config);
    // Tcp level listener configuration.
        default:
    static LdsUpdate forTcpListener(EnvoyServerProtoData.Listener listener) {
          "Could not parse HttpConnectionManager config from ApiListener", e);
 *
    return expandedList;
        "HttpConnectionManager neither has inlined route_config nor RDS");
    if (!l4Filter.hasTypedConfig()) {

              filterChainMatch.applicationProtocols(),
  public boolean shouldRetrieveResourceKeysForArgs() {
    expandedList = expandOnApplicationProtocols(expandedList);
  private static final FilterRegistry filterRegistry = FilterRegistry.getDefaultRegistry();
    if (proto.getHttpFiltersList().isEmpty()) {
  }
          address = address + ":" + socketAddress.getPortValue();
              + " is not supported");
    ImmutableList.Builder<CidrRange> sourcePrefixRanges = ImmutableList.builder();
      HttpProtocolOptions options = proto.getCommonHttpProtocolOptions();
    } catch (InvalidProtocolBufferException e) {
      hcmProto = any.unpack(HttpConnectionManager.class);
  }
          "Listener " + proto.getName() + " cannot have use_original_dst set to true");
    }
      if (!rds.hasConfigSource()) {

  private static List<FilterChainMatch> expandOnSourcePrefixRange(
    for (FilterChainMatch filterChainMatch : set) {
      if (!names.add(filterName)) {
      } else if (typeUrl.equals(TYPE_URL_TYPED_STRUCT)) {
import io.envoyproxy.envoy.config.core.v3.HttpProtocolOptions;
import java.util.List;
    }
      hcm = unpackCompatibleType(
import com.google.protobuf.Any;
      }
      }
    if (!(unpackedMessage instanceof Listener)) {
  }
  @VisibleForTesting
        }
import io.grpc.xds.client.XdsResourceType;
        .getOcspStaplePolicy();
    if (proto.hasRds()) {
    }
    ArrayList<FilterChainMatch> expandedList = new ArrayList<>();
      String filterChainName = fc.getName();
            + filterName);
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext;
    FilterChain defaultFilterChain = null;
    }
      String filterName = httpFilter.getName();
    }
          "HttpFilter [" + filterName + "](" + typeUrl + ") is required but unsupported for " + (
              ImmutableList.of(serverName),
import com.google.protobuf.util.Durations;
      // Filter type not supported.
      return processClientSideListener(listener, args);

              filterChainMatch.connectionSourceType(),
    }
      }
              filterChainMatch.sourcePrefixRanges(),
  private static List<FilterChainMatch> getCrossProduct(FilterChainMatch filterChainMatch) {
  }
            filterChainMatch.transportProtocol()));
      } catch (InvalidProtocolBufferException e) {
      if (!filterChainMatchSet.add(cur)) {
        sourceType = ConnectionSourceType.EXTERNAL;
      Collection<FilterChainMatch> set) {
              validateDownstreamTlsContext(downstreamTlsContextProto, certProviderInstances));
      }
    }
  @Nullable // Returns null if the filter is optional but not supported.
    }
    int i = 0;
  private static void validateFilterChainMatchForUniqueness(
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
        typeUrl = typedStruct.getTypeUrl();
      } else {
    return expandedList;
    boolean isOptional = httpFilter.getIsOptional();

      throw new ResourceInvalidException("Missing HttpFilter in HttpConnectionManager.");
  }
    }
        break;
      case SAME_IP_OR_LOOPBACK:
  static DownstreamTlsContext validateDownstreamTlsContext(
      FilterChainMatch filterChainMatch) throws ResourceInvalidException {
import javax.annotation.Nullable;
      if ((i < proto.getHttpFiltersCount() - 1) && isTerminalFilter(filterConfig.getStruct())) {
      boolean isForClient, XdsResourceType.Args args) throws ResourceInvalidException {
    return LdsUpdate.forApiListener(
      }
      throw new ResourceInvalidException(

    if (!proto.getOriginalIpDetectionExtensionsList().isEmpty()) {
import java.util.Collection;
  @Override

          true);
      if (defaultFilterChainName.isEmpty()) {

        httpConnectionManager,
      "type.googleapis.com/envoy.extensions.filters.network.http_connection_manager.v3"
    io.envoyproxy.envoy.config.listener.v3.Filter l4Filter = proto.getFiltersList().get(0);
      throw new ResourceInvalidException(
      io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpFilter
        throw new ResourceInvalidException(
        ImmutableList.copyOf(proto.getServerNamesList()),

import com.google.common.net.InetAddresses;
          + " should contain exact one HttpConnectionManager filter");
                + filterConfig.getErrorDetail());
        expandedList.add(filterChainMatch);
            "HttpConnectionManager contains duplicate HttpFilter: " + filterName);
      Rds rds = proto.getRds();
      throws ResourceInvalidException {
  }
    return FilterChainMatch.create(
import static io.grpc.xds.client.XdsClient.ResourceUpdate;
          "Listener " + proto.getName() + " with invalid traffic direction: " + trafficDirection);
              filterChainMatch.prefixRanges(),
          maxStreamDuration, virtualHosts, filterConfigs);
        ImmutableList.copyOf(proto.getSourcePortsList()),
    ArrayList<FilterChainMatch> expandedList = new ArrayList<>();
      return new io.grpc.xds.AutoValue_XdsListenerResource_LdsUpdate(null, listener);
    if (proto.hasCommonHttpProtocolOptions()) {
      FilterRegistry filterRegistry, Set<String> certProviderInstances, XdsResourceType.Args args)
  static EnvoyServerProtoData.Listener parseServerSideListener(
      throws ResourceInvalidException {
      DownstreamTlsContext downstreamTlsContext, Set<String> certProviderInstances)
    if (proto.getXffNumTrustedHops() != 0) {
    HttpConnectionManager hcmProto;
      HttpConnectionManager proto, FilterRegistry filterRegistry,

        downstreamTlsContextProto =
              filterChainMatch.transportProtocol()));
      }
      if ((i == proto.getHttpFiltersCount() - 1)
      io.envoyproxy.envoy.config.listener.v3.FilterChainMatch proto)
    return FilterChain.create(
              + " with unsupported typed_config type " + any.getTypeUrl());
    HttpConnectionManager hcm;
/*

        com.github.xds.type.v3.TypedStruct newTypedStruct =
        sourceType = ConnectionSourceType.SAME_IP_OR_LOOPBACK;
 * You may obtain a copy of the License at
          "downstream-tls-context with ocsp_staple_policy value " + ocspStaplePolicy.name()
    }
    List<FilterChainMatch> expandedList = expandOnPrefixRange(filterChainMatch);
    expandedList = expandOnSourcePrefixRange(expandedList);
  }
    if (provider == null
import java.util.HashSet;
    }
        throw new ResourceInvalidException("A terminal HttpFilter must be the last filter: "
    // FilterChain contains L4 filters, so we ensure it contains only HCM.
import com.google.auto.value.AutoValue;

    return ADS_TYPE_URL_LDS;
      }
    }
        rawConfig = typedStruct.getValue();
        for (Integer sourcePort : filterChainMatch.sourcePorts()) {
import io.grpc.xds.XdsListenerResource.LdsUpdate;
              ImmutableList.of(sourcePort),
    throw new ResourceInvalidException(
      if (filterChainMatch.sourcePorts().isEmpty()) {
      for (io.envoyproxy.envoy.config.core.v3.CidrRange range : proto.getPrefixRangesList()) {
      }
        tlsContextManager
import io.grpc.xds.Filter.FilterConfig;
      throws ResourceInvalidException {
    if (ocspStaplePolicy != DownstreamTlsContext.OcspStaplePolicy.UNRECOGNIZED

                range.getPrefixLen().getValue()));
      if (filterConfig.getErrorDetail() != null) {
    return LdsUpdate.forTcpListener(parseServerSideListener(proto,
        throw new ResourceInvalidException(
    return ((Listener) unpackedResource).getName();
      throw new ResourceInvalidException(
    return expandOnServerNames(expandedList);
      return isOptional ? null : StructOrError.fromError(
    }
    // Http level api listener configuration.

      StructOrError<Filter.FilterConfig> filterConfig =
        parseHttpConnectionManager(hcm, filterRegistry, true /* isForClient */, args));
    }
    }
import io.grpc.xds.EnvoyServerProtoData.FilterChain;
            "HttpConnectionManager contains invalid RDS: must specify ADS or self ConfigSource");
          TYPE_URL_HTTP_CONNECTION_MANAGER, null);
            filterChainMatch.serverNames(),
      address = socketAddress.getAddress();
    // Flattens complex FilterChainMatch into a list of simple FilterChainMatch'es.
              filterChainMatch.sourcePrefixRanges(),
        sourceType,
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
      throws ResourceInvalidException {
          httpFilter = proto.getHttpFiltersList().get(i);

      throw new ResourceInvalidException("FilterChain " + filterChainName + " with filter "
  @VisibleForTesting
              filterChainMatch.sourcePorts(),
    for (FilterChainMatch filterChainMatch : set) {
      expandedList.add(filterChainMatch);
            httpFilter.getTypedConfig().unpack(com.github.xds.type.v3.TypedStruct.class);
    } catch (InvalidProtocolBufferException e) {


  }

              filterChainMatch.sourcePrefixRanges(),
          // noop
    return expandedList;
    if (proto.hasRouteConfig()) {
    Listener listener = (Listener) unpackedMessage;
        throw new ResourceInvalidException("Invalid address: Empty address is not allowed.");
import java.util.ArrayList;
        throw new ResourceInvalidException("Filter chain names must be unique. "
    // Parse Transport Socket.
    ImmutableList.Builder<FilterChain> filterChains = ImmutableList.builder();
    }
    }
    return instance;
      TlsContextManager tlsContextManager,
    try {
  }

        case NAMED_PORT:
      throw new ResourceInvalidException(
