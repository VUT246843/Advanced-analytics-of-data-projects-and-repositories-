
import io.grpc.xds.VirtualHost.Route.RouteAction.RetryPolicy;
        try {
    }
        return StructOrError.fromError(
        rawConfig = typedStruct.getValue();
  private static StructOrError<FractionMatcher> parseFractionMatcher(FractionalPercent proto) {
      }
  @VisibleForTesting
          break;
            /* perAttemptRecvTimeout= */ null));
        }
    }
      return StructOrError.fromStruct(headerMatcher);
    }
          return StructOrError.fromError("Malformed safe regex pattern: " + e.getMessage());
          // Ignore
        return false;
      StructOrError<Route> route = parseRoute(
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
        long clusterWeightSum = 0;
          policy = HashPolicy.forHeader(
    RdsUpdate(List<VirtualHost> virtualHosts) {
      ConfigOrError<? extends Filter.FilterConfig> filterConfig =
    }
    for (String name : rawFilterConfigMap.keySet()) {
      } else {
        overrideConfigs.getStruct()));
    }
    ImmutableSet.Builder<String> optionalPlugins = ImmutableSet.builder();
      if (maxStreamDuration.hasGrpcTimeoutHeaderMax()) {
    }
      Filter.Provider provider = filterRegistry.get(typeUrl);
      return null;
    Duration initialBackoff = Durations.fromMillis(25);
          if (pluginConfigMap.put(pluginName, pluginConfig) != null) {
      StructOrError<FractionMatcher> parsedFraction =
    if (routeMatch == null) {
        continue;
      return StructOrError.fromError(
  @VisibleForTesting
        return StructOrError.fromError(
        Pattern safeRegEx;
          routeProto, filterRegistry, pluginConfigMap, optionalPlugins, args);
    }

                "Multiple ClusterSpecifierPlugins with the same name: " + pluginName);

          return StructOrError.fromError("Sum of cluster weights should be above 0.");
          com.github.xds.type.v3.TypedStruct newTypedStruct =
          provider.parseFilterConfigOverride(rawConfig);
          typeUrl = newTypedStruct.getTypeUrl();
  @VisibleForTesting
              anyConfig.unpack(com.github.xds.type.v3.TypedStruct.class);
              "Sum of cluster weights should be less than the maximum unsigned integer (%d), but"
          new ArrayList<>(checkNotNull(virtualHosts, "virtualHosts")));
    public int hashCode() {
    } catch (IllegalArgumentException e) {
      default:
    Iterable<String> retryOns =
  private static RdsUpdate processRouteConfiguration(
import io.grpc.xds.internal.Matchers.HeaderMatcher;
    switch (proto.getPathSpecifierCase()) {
        return StructOrError.fromError(
        if (clusterWeightSum <= 0) {
import java.util.Set;
import io.envoyproxy.envoy.config.route.v3.RetryPolicy.RetryBackOff;
  }
        if (retryPolicyOrError.getErrorDetail() != null) {
 * Copyright 2022 The gRPC Authors
    Map<String, FilterConfig> overrideConfigs = overrideConfigsOrError.getStruct();
              isXdsAuthorityRewriteEnabled && args.getServerInfo().isTrustedXdsServer()
  }
      try {
    return instance;
  static List<VirtualHost> extractVirtualHosts(
        return StructOrError.fromStruct(PathMatcher.fromPath(proto.getPath(), caseSensitive));
      }
        isOptional = filterConfig.getIsOptional();
    io.grpc.xds.ClusterSpecifierPlugin plugin = registry.get(typeUrl);
    }
      }
        parseOverrideFilterConfigs(proto.getTypedPerFilterConfigMap(), filterRegistry);
        : routeConfig.getVirtualHostsList()) {
  @Nullable // null if the plugin is not supported, but it's marked as optional.
              "FilterConfig [" + name + "] contains invalid proto: " + e);
      }
      "type.googleapis.com/envoy.config.route.v3.FilterConfig";
 * limitations under the License.
      String typeUrl = anyConfig.getTypeUrl();
          clusterWeightSum += parsedWeight.weight();
            : clusterWeights) {
    }

  @Override
      Collections.unmodifiableSet(EnumSet.of(

      }
              optionalPlugins.build(), args);
        if (clusterWeights.isEmpty()) {
          return StructOrError.fromError(retryPolicyOrError.getErrorDetail());
          String pluginName = proto.getClusterSpecifierPlugin();
  }
  static StructOrError<Route> parseRoute(

    // The list virtual hosts that make up the route table.
        if (Durations.compare(maxBackoff, originalInitialBackoff) < 0) {
    Any anyConfig = extension.getTypedConfig();
import static com.google.common.base.Preconditions.checkNotNull;
            regExSubstitute = headerCfg.getRegexRewrite().getSubstitution();

        }
import java.util.ArrayList;
  public String typeName() {
      throws ResourceInvalidException {
import io.envoyproxy.envoy.config.route.v3.ClusterSpecifierPlugin;
import io.grpc.xds.internal.Matchers.FractionMatcher;
    }
      io.envoyproxy.envoy.config.route.v3.RetryPolicy retryPolicyProto) {
    return "RDS";
            = proto.getWeightedClusters().getClustersList();
      routes.add(route.getStruct());
            maxAttempts, retryableStatusCodes, initialBackoff, maxBackoff,


      case CLUSTER_SPECIFIER_PLUGIN:
    }
          }
        if (routeAction == null) {
      maxAttempts = retryPolicyProto.getNumRetries().getValue() + 1;
    StructOrError<Map<String, Filter.FilterConfig>> overrideConfigs =
    Message rawConfig = anyConfig;
          }
        return StructOrError.fromStruct(
    }
        break;
    if (routeMatch.getErrorDetail() != null) {
      return Objects.equals(virtualHosts, that.virtualHosts);
          StructOrError<ClusterWeight> clusterWeightOrError =
        (RouteConfiguration) unpackedMessage, FilterRegistry.getDefaultRegistry(), args);
            weightedClusters, hashPolicies, timeoutNano, retryPolicy,
      Any anyConfig = rawFilterConfigMap.get(name);
      if (filterConfig.errorDetail != null) {
        } else {
    return ADS_TYPE_URL_RDS;
        return StructOrError.fromStruct(RouteAction.forCluster(
        parseOverrideFilterConfigs(proto.getTypedPerFilterConfigMap(), filterRegistry);
 */
  @Override
          parseFractionMatcher(proto.getRuntimeFraction().getDefaultValue());
    }
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
    Map<String, PluginConfig> pluginConfigMap = new HashMap<>();
          if (clusterWeightOrError.getErrorDetail() != null) {
      if (retryPolicyOrError != null) {
import com.google.common.collect.ImmutableSet;
        typeUrl = anyConfig.getTypeUrl();
      try {

        throw new ResourceInvalidException("Unsupported ClusterSpecifierPlugin type: " + typeUrl);
      for (ClusterSpecifierPlugin plugin : plugins) {
    }
      Set<String> optionalPlugins, XdsResourceType.Args args) {
/*
  }
          "ClusterWeight [" + proto.getName() + "] contains invalid HttpFilter config: "
        if (typeUrl.equals(TYPE_URL_TYPED_STRUCT_UDPA)) {
          continue;
  @Nullable // null if the plugin is not supported, but it's marked as optional.
import com.google.protobuf.Any;
  @Override
            anyConfig, TypedStruct.class, TYPE_URL_TYPED_STRUCT_UDPA, TYPE_URL_TYPED_STRUCT);
        TypedStruct typedStruct = unpackCompatibleType(
        return StructOrError.fromStruct(VirtualHost.Route.RouteAction.forWeightedClusters(
    public boolean equals(Object o) {

            }
        return StructOrError.fromError(
 *
        name, proto.getDomainsList(), routes, overrideConfigs.getStruct()));
  }
    if (proto.hasMaxStreamDuration()) {
        if (clusterWeightSum > UnsignedInteger.MAX_VALUE.longValue()) {
        VirtualHost.Route.RouteAction.RetryPolicy.create(
          parseVirtualHost(virtualHostProto, filterRegistry, pluginConfigMap,
import io.grpc.xds.client.XdsResourceType;
  }
        }
        hashPolicies.add(policy);
            "Virtual host [" + name + "] contains invalid route : " + route.getErrorDetail());
      io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto) {
      if (parsedFraction.getErrorDetail() != null) {
          maxBackoff = Durations.fromMillis(1);
  static StructOrError<Map<String, FilterConfig>> parseOverrideFilterConfigs(
          TypedStruct typedStruct = anyConfig.unpack(TypedStruct.class);
  static PluginConfig parseClusterSpecifierPlugin(
      return StructOrError.fromError(
    if (pathMatch.getErrorDetail() != null) {
    }
      default:
import com.google.protobuf.Message;
      headerMatchers.add(headerMatcher.getStruct());
            "Route [" + proto.getName() + "] with unknown action type: " + proto.getActionCase());
import io.grpc.xds.VirtualHost.Route.RouteAction.ClusterWeight;
        String pluginName = plugin.getExtension().getName();
        : proto.getHashPolicyList()) {
      throws ResourceInvalidException {
      return MoreObjects.toStringHelper(this)
import io.grpc.xds.VirtualHost.Route.RouteAction;
      case REDIRECT:
          if (pluginConfig == null) {
        denominator = 100;
      if (retryBackOff.hasMaxInterval()) {
        }
  private static final String TYPE_URL_FILTER_CONFIG =
    if (overrideConfigsOrError.getErrorDetail() != null) {
import io.grpc.xds.internal.MatcherParser;
  protected Class<RouteConfiguration> unpackedClassName() {

          Status.Code.CANCELLED, Status.Code.DEADLINE_EXCEEDED, Status.Code.INTERNAL,
    int denominator = 0;
        continue;
import com.google.re2j.PatternSyntaxException;
      case ACTION_NOT_SET:
      if (o == null || getClass() != o.getClass()) {
    }

      throw new ResourceInvalidException("Invalid message type: " + unpackedMessage.getClass());
          filterConfig =
          = proto.getMaxStreamDuration();
      if (!retryBackOff.hasBaseInterval()) {
  static StructOrError<RouteMatch> parseRouteMatch(
    FractionMatcher fractionMatch = null;
    StructOrError<Map<String, FilterConfig>> overrideConfigsOrError =
    if (retryPolicyProto.hasNumRetries()) {
            "Invalid filter config for HttpFilter [" + name + "]: " + filterConfig.errorDetail);
          weightedClusters.add(parsedWeight);
      }
              "Route [" + proto.getName() + "] contains invalid RouteAction: "
                && proto.getAutoHostRewrite().getValue()));
        } else if (typeUrl.equals(TYPE_URL_TYPED_STRUCT)) {
      return Objects.hash(virtualHosts);
  }
          return StructOrError.fromError(
import io.grpc.xds.internal.Matchers;
import io.grpc.xds.Filter.FilterConfig;
          "Route [" + proto.getName() + "] contains invalid HttpFilter config: "
    return RouteConfiguration.class;
      case PATHSPECIFIER_NOT_SET:
        StructOrError<RouteAction> routeAction =
      }
        return StructOrError.fromError(headerMatcher.getErrorDetail());
    int maxAttempts = 2;
        return StructOrError.fromError(
              + routeMatch.getErrorDetail());
    return new RdsUpdate(extractVirtualHosts(routeConfig, filterRegistry, args));
      "GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE", true);
        throw new ResourceInvalidException(
import io.grpc.xds.client.XdsClient.ResourceUpdate;
      io.envoyproxy.envoy.config.route.v3.RouteMatch proto) {
    return StructOrError.fromStruct(FractionMatcher.create(numerator, denominator));
import com.google.re2j.Pattern;
      if (Durations.compare(initialBackoff, Durations.fromMillis(1)) < 0) {
      return StructOrError.fromError(
                optionalPlugins, args);
    return processRouteConfiguration(
  }
        return StructOrError.fromError(parsedFraction.getErrorDetail());
    StructOrError<PathMatcher> pathMatch = parsePathMatcher(proto);
  private static final XdsRouteConfigureResource instance = new XdsRouteConfigureResource();
      throws ResourceInvalidException {
      case DIRECT_RESPONSE:
  @Override
    return StructOrError.fromStruct(RouteMatch.create(
        // unsupported value, such as "5xx"
    return StructOrError.fromStruct(
      } catch (InvalidProtocolBufferException e) {
import io.grpc.xds.ClusterSpecifierPlugin.PluginConfig;

    if (pluginConfigOrError.errorDetail != null) {
      if (route.getErrorDetail() != null) {
      if (route == null) {
            "RouteConfiguration contains invalid virtual host: " + virtualHost.getErrorDetail());
      virtualHosts.add(virtualHost.getStruct());
        }
      } else if (maxStreamDuration.hasMaxStreamDuration()) {
        for (io.envoyproxy.envoy.config.route.v3.WeightedCluster.ClusterWeight clusterWeight
          // The plugin parsed successfully, and it's not supported, but it's marked as optional.
        }
      Message rawConfig = anyConfig;
      }
      }
              + overrideConfigs.getErrorDetail());
  static StructOrError<VirtualHost.Route.RouteAction.ClusterWeight> parseClusterWeight(
  @Nullable

 * distributed under the License is distributed on an "AS IS" BASIS,
          typeUrl = typedStruct.getTypeUrl();
            regEx = Pattern.compile(headerCfg.getRegexRewrite().getPattern().getRegex());
    for (String retryOn : retryOns) {
      case WEIGHTED_CLUSTERS:
        // unsupported value
        continue;
            "Unrecognized fractional percent denominator: " + proto.getDenominator());
  }
    if (proto.getQueryParametersCount() != 0) {
        maxBackoff = retryPolicyProto.getRetryBackOff().getMaxInterval();
import com.google.common.primitives.UnsignedInteger;
        maxBackoff = Durations.fromNanos(Durations.toNanos(initialBackoff) * 10);
        if (enableRouteLookup) {
          if (config.getFilterState().getKey().equals(HASH_POLICY_FILTER_STATE_KEY)) {
import com.google.protobuf.InvalidProtocolBufferException;
        }

      case CLUSTERSPECIFIER_NOT_SET:
              + overrideConfigs.getErrorDetail());
      case MILLION:
      HashPolicy policy = null;
import io.grpc.internal.GrpcUtil;
        Integer.toUnsignedLong(proto.getWeight().getValue()),
import io.grpc.Status;
      Duration originalInitialBackoff = initialBackoff = retryBackOff.getBaseInterval();
import com.google.common.base.MoreObjects;
    Long timeoutNano = null;
    if (typeUrl.equals(TYPE_URL_TYPED_STRUCT_UDPA) || typeUrl.equals(TYPE_URL_TYPED_STRUCT)) {
      RdsUpdate that = (RdsUpdate) o;
class XdsRouteConfigureResource extends XdsResourceType<RdsUpdate> {
          return StructOrError.fromError(
                  + " was %d. ",
            "ClusterSpecifierPlugin [" + pluginName + "] contains invalid proto", e);
    String typeUrl = anyConfig.getTypeUrl();
          .toString();
          return StructOrError.fromError(String.format(
    StructOrError<RouteMatch> routeMatch = parseRouteMatch(proto.getMatch());
      throws ResourceInvalidException {

        PluginConfig pluginConfig = parseClusterSpecifierPlugin(plugin);

      io.envoyproxy.envoy.config.route.v3.RouteAction.MaxStreamDuration maxStreamDuration
import com.google.protobuf.Duration;
      case TEN_THOUSAND:
    final List<VirtualHost> virtualHosts;
      RouteConfiguration routeConfig, FilterRegistry filterRegistry, XdsResourceType.Args args)
          }
 *
    }
      List<ClusterSpecifierPlugin> plugins = routeConfig.getClusterSpecifierPluginsList();
    return StructOrError.fromStruct(VirtualHost.Route.RouteAction.ClusterWeight.create(
        return StructOrError.fromStruct(
        return StructOrError.fromError(
    for (io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy config

    switch (proto.getClusterSpecifierCase()) {
import java.util.List;
    List<HashPolicy> hashPolicies = new ArrayList<>();
        } catch (PatternSyntaxException e) {
        denominator = 1_000_000;
      default:
      case CLUSTER:
      try {
  }
              UnsignedInteger.MAX_VALUE.longValue(), clusterWeightSum));
        break;
      if (typeUrl.equals(TYPE_URL_FILTER_CONFIG)) {
              terminal, headerCfg.getHeaderName(), regEx, regExSubstitute);
        return StructOrError.fromError("No base_interval specified in retry_backoff");
      }
          String regExSubstitute = null;
      io.envoyproxy.envoy.config.route.v3.RouteMatch proto) {

    @Override
  }
  @VisibleForTesting
    return StructOrError.fromStruct(overrideConfigs);
  private static StructOrError<VirtualHost.Route.RouteAction.RetryPolicy> parseRetryPolicy(
        return StructOrError.fromStruct(PathMatcher.fromRegEx(safeRegEx));
    return false;
            isXdsAuthorityRewriteEnabled && args.getServerInfo().isTrustedXdsServer()
  private static PluginConfig parseClusterSpecifierPlugin(ClusterSpecifierPlugin pluginProto)
    if (plugin == null) {
  @Nullable
          "VirtualHost [" + proto.getName() + "] contains invalid HttpFilter config: "
import io.envoyproxy.envoy.type.v3.FractionalPercent;
    if (proto.hasRuntimeFraction()) {
        pathMatch.getStruct(), headerMatchers, fractionMatch));
    return virtualHosts;
import java.util.EnumSet;
          return StructOrError.fromStruct(VirtualHost.Route.RouteAction.forClusterSpecifierPlugin(
    Duration maxBackoff = Durations.fromMillis(250);
  @Override
                "ClusterSpecifierPlugin for [" + pluginName + "] not found");
      overrideConfigs.put(name, filterConfig.config);
        io.envoyproxy.envoy.config.route.v3.FilterConfig filterConfig;
      RetryBackOff retryBackOff = retryPolicyProto.getRetryBackOff();
import com.google.common.collect.ImmutableList;
      return null;
      }
      if (headerMatcher.getErrorDetail() != null) {
  static final class RdsUpdate implements ResourceUpdate {
        return StructOrError.fromStruct(
  }
  static StructOrError<RouteAction> parseRouteAction(
            policy = HashPolicy.forChannelId(terminal);

    for (io.envoyproxy.envoy.config.route.v3.VirtualHost virtualHostProto
        parseOverrideFilterConfigs(proto.getTypedPerFilterConfigMap(), filterRegistry);
        case FILTER_STATE:
    return ((RouteConfiguration) unpackedResource).getName();

    List<VirtualHost> virtualHosts = new ArrayList<>(routeConfig.getVirtualHostsCount());
            return StructOrError.fromError("RouteAction contains invalid ClusterWeight: "
        return true;
  }
        }
      }
                  && proto.getAutoHostRewrite().getValue()));
        List<io.envoyproxy.envoy.config.route.v3.WeightedCluster.ClusterWeight> clusterWeights
      RouteConfiguration routeConfig, FilterRegistry filterRegistry, XdsResourceType.Args args)
    for (io.envoyproxy.envoy.config.route.v3.Route routeProto : proto.getRoutesList()) {
      throws ResourceInvalidException {
    if (proto.hasRetryPolicy()) {
    try {
    }
      return null;
    if (!(unpackedResource instanceof RouteConfiguration)) {
          ClusterWeight parsedWeight = clusterWeightOrError.getStruct();
    ConfigOrError<? extends PluginConfig> pluginConfigOrError = plugin.parsePlugin(rawConfig);
    }
  @Nullable // Return null if we ignore the given policy.
  @Nullable

        String rawPattern = proto.getSafeRegex().getRegex();
    List<HeaderMatcher> headerMatchers = new ArrayList<>();

 * See the License for the specific language governing permissions and
  }
    if (overrideConfigs.getErrorDetail() != null) {
      boolean terminal = config.getTerminal();
        }
              config.getHeader();
          return null;
  }
      case PREFIX:
    }
  }
import com.google.common.annotations.VisibleForTesting;
        throw new ResourceInvalidException(
import com.google.protobuf.util.Durations;
  @VisibleForTesting
  private static StructOrError<VirtualHost> parseVirtualHost(
      this.virtualHosts = Collections.unmodifiableList(
    List<Route> routes = new ArrayList<>(proto.getRoutesCount());
    }
import com.google.common.base.Splitter;
        if (routeAction.getErrorDetail() != null) {
        if (Durations.compare(maxBackoff, Durations.fromMillis(1)) < 0) {
    }
      Set<String> optionalPlugins, XdsResourceType.Args args) {
          rawConfig = newTypedStruct.getValue();

  }
      if (provider == null) {

    TypedExtensionConfig extension = pluginProto.getExtension();
        initialBackoff = Durations.fromMillis(1);
  }
    StructOrError<Map<String, Filter.FilterConfig>> overrideConfigs =
    RetryPolicy retryPolicy = null;
          return StructOrError.fromError("No cluster found in weighted cluster list");
    }
      io.envoyproxy.envoy.config.route.v3.RouteAction proto, FilterRegistry filterRegistry,
   * should be ignored.
          PluginConfig pluginConfig = pluginConfigMap.get(pluginName);
      return null;
      Status.Code code;
       Map<String, PluginConfig> pluginConfigMap,
  protected boolean isFullStateOfTheWorld() {

      fractionMatch = parsedFraction.getStruct();
      return StructOrError.fromError(

import java.util.Map;
      if (Durations.compare(initialBackoff, Durations.ZERO) <= 0) {
  @VisibleForTesting
  @Nullable

      }
      io.envoyproxy.envoy.config.route.v3.WeightedCluster.ClusterWeight proto,
  @VisibleForTesting
        List<ClusterWeight> weightedClusters = new ArrayList<>();

          }

        break;
  public String typeUrl() {
      }
          .add("virtualHosts", virtualHosts)
  /**
    public String toString() {
      }
      case NON_FORWARDING_ACTION:
          if (headerCfg.hasRegexRewrite() && headerCfg.getRegexRewrite().hasPattern()) {
      }
        proto.getName(),
  }
          optionalPlugins.add(pluginName);
}
  static XdsRouteConfigureResource getInstance() {
      StructOrError<RetryPolicy> retryPolicyOrError = parseRetryPolicy(proto.getRetryPolicy());
          safeRegEx = Pattern.compile(rawPattern);
        timeoutNano = Durations.toNanos(maxStreamDuration.getGrpcTimeoutHeaderMax());
          "Route [" + proto.getName() + "] contains invalid RouteMatch: "
        typeUrl = typedStruct.getTypeUrl();
    }
    String name = proto.getName();
        return StructOrError.fromError("Unknown path match type");
  }
      case UNRECOGNIZED:
        Splitter.on(',').omitEmptyStrings().trimResults().split(retryPolicyProto.getRetryOn());
            Route.forNonForwardingAction(routeMatch.getStruct(), overrideConfigs));
          }
    return pluginConfigOrError.config;
                  + routeAction.getErrorDetail());
      io.envoyproxy.envoy.config.route.v3.VirtualHost proto, FilterRegistry filterRegistry,
      default:
  static boolean enableRouteLookup = GrpcUtil.getFlag("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
      }
  static final String ADS_TYPE_URL_RDS =
      return StructOrError.fromError(e.getMessage());
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
        }
              "max_interval in retry_backoff cannot be less than base_interval");
            "HttpFilter [" + name + "](" + typeUrl + ") is required but unsupported");
      if (!pluginProto.getIsOptional()) {
        }
import io.grpc.xds.VirtualHost.Route;
      Map<String, Any> rawFilterConfigMap, FilterRegistry filterRegistry) {
              parseClusterWeight(clusterWeight, filterRegistry);
        return StructOrError.fromError("base_interval in retry_backoff must be positive");

      } catch (InvalidProtocolBufferException e) {
      "type.googleapis.com/envoy.config.route.v3.RouteConfiguration";
    String pluginName = extension.getName();
    }
        return null;
  public boolean shouldRetrieveResourceKeysForArgs() {
        denominator = 10_000;
  protected RdsUpdate doParse(XdsResourceType.Args args, Message unpackedMessage)
  @VisibleForTesting
      case FILTER_ACTION:
        code = Status.Code.valueOf(retryOn.toUpperCase(Locale.US).replace('-', '_'));
              + overrideConfigsOrError.getErrorDetail());
            throw new ResourceInvalidException(
          Status.Code.RESOURCE_EXHAUSTED, Status.Code.UNAVAILABLE));
        retryPolicy = retryPolicyOrError.getStruct();
    Map<String, FilterConfig> overrideConfigs = new HashMap<>();
package io.grpc.xds;
      if (policy != null) {
      case SAFE_REGEX:
          rawConfig = typedStruct.getValue();
      if (this == o) {
              anyConfig.unpack(io.envoyproxy.envoy.config.route.v3.FilterConfig.class);
                + clusterWeightOrError.getErrorDetail());
      switch (config.getPolicySpecifierCase()) {
    @Override
  private static final boolean isXdsAuthorityRewriteEnabled = GrpcUtil.getFlag(


    boolean caseSensitive = proto.getCaseSensitive().getValue();


    List<Status.Code> retryableStatusCodes = retryableStatusCodesBuilder.build();

      StructOrError<VirtualHost> virtualHost =

        }
    }
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;
      boolean isOptional = false;
import java.util.Objects;
                && proto.getAutoHostRewrite().getValue()));
    }
import javax.annotation.Nullable;
    }
              namedPluginConfig, hashPolicies, timeoutNano, retryPolicy,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Collections;
        try {
          io.envoyproxy.envoy.config.route.v3.RouteAction.HashPolicy.Header headerCfg =
  }
            "FilterConfig [" + name + "] contains invalid proto: " + e);
      }
  static final String HASH_POLICY_FILTER_STATE_KEY = "io.grpc.channel_id";
        anyConfig = filterConfig.getConfig();
  @VisibleForTesting
  static StructOrError<HeaderMatcher> parseHeaderMatcher(
          return null;
        pluginProto, ClusterSpecifierPluginRegistry.getDefaultRegistry());
   * {@link RouteAction} or an error message. Returns {@code null} if the RouteAction
      return StructOrError.fromError(pathMatch.getErrorDetail());
 *
    int numerator = proto.getNumerator();
          return StructOrError.fromError(
import java.util.HashMap;
      }
      ClusterSpecifierPlugin pluginProto, ClusterSpecifierPluginRegistry registry)
  private static final Set<Status.Code> SUPPORTED_RETRYABLE_CODES =
      io.envoyproxy.envoy.config.route.v3.Route proto, FilterRegistry filterRegistry,
            // Skip route if the plugin is not registered, but it is optional.
    ImmutableList.Builder<Status.Code> retryableStatusCodesBuilder = ImmutableList.builder();
    }
  // TODO(zdapeng): need to discuss how to handle unsupported values.
    return parseClusterSpecifierPlugin(
    if (!(unpackedMessage instanceof RouteConfiguration)) {
        case HEADER:
    for (io.envoyproxy.envoy.config.route.v3.HeaderMatcher hmProto : proto.getHeadersList()) {
  @Override
 * you may not use this file except in compliance with the License.
            isXdsAuthorityRewriteEnabled && args.getServerInfo().isTrustedXdsServer()
      FilterRegistry filterRegistry) {
    }
  @VisibleForTesting
        } else {
    switch (proto.getDenominator()) {
    return StructOrError.fromStruct(VirtualHost.create(
import io.envoyproxy.envoy.config.core.v3.TypedExtensionConfig;
    }
    if (retryPolicyProto.hasRetryBackOff()) {
      }
      retryableStatusCodesBuilder.add(code);
        return null;
            proto.getCluster(), hashPolicies, timeoutNano, retryPolicy,
  protected String extractResourceName(Message unpackedResource) {
        default:
  }
        if (pluginConfig != null) {
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
      Map<String, PluginConfig> pluginConfigMap,

        timeoutNano = Durations.toNanos(maxStreamDuration.getMaxStreamDuration());
  static StructOrError<PathMatcher> parsePathMatcher(
    return false;
   */
            if (optionalPlugins.contains(pluginName)) {
        } catch (InvalidProtocolBufferException e) {
      StructOrError<HeaderMatcher> headerMatcher = parseHeaderMatcher(hmProto);
      case ROUTE:
   * Parses the RouteAction config. The returned result may contain a (parsed form)
    }
      }
  }
import java.util.Locale;
            Route.forAction(routeMatch.getStruct(), routeAction.getStruct(), overrideConfigs));
import io.grpc.xds.ClusterSpecifierPlugin.NamedPluginConfig;
    }
            return StructOrError.fromError(
          Pattern regEx = null;
        }
    if (enableRouteLookup) {
import io.grpc.xds.VirtualHost.Route.RouteMatch;
    switch (proto.getActionCase()) {
      }
          NamedPluginConfig namedPluginConfig = NamedPluginConfig.create(pluginName, pluginConfig);
      Map<String, PluginConfig> pluginConfigMap,
        }
    @Override
import io.grpc.xds.VirtualHost.Route.RouteAction.HashPolicy;
      } catch (IllegalArgumentException e) {

          break;
      case CLUSTER_HEADER:
      if (virtualHost.getErrorDetail() != null) {
        if (isOptional) {
      }
      if (!SUPPORTED_RETRYABLE_CODES.contains(code)) {
import com.github.udpa.udpa.type.v1.TypedStruct;

      Set<String> optionalPlugins, XdsResourceType.Args args) {
 *     http://www.apache.org/licenses/LICENSE-2.0
      case HUNDRED:
  @Override
      case PATH:
            PathMatcher.fromPrefix(proto.getPrefix(), caseSensitive));
      Matchers.HeaderMatcher headerMatcher = MatcherParser.parseHeaderMatcher(proto);
    if (overrideConfigs.getErrorDetail() != null) {
            parseRouteAction(proto.getRoute(), filterRegistry, pluginConfigMap,
      throw new ResourceInvalidException(pluginConfigOrError.errorDetail);
              return null;
        }
