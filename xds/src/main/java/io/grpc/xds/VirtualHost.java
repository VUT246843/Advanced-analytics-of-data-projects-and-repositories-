
        // The regular expression used to find portions to be replaced in the header value.
 *     http://www.apache.org/licenses/LICENSE-2.0
        return new AutoValue_VirtualHost_Route_RouteMatch(pathMatcher,
      @Nullable
          return create(null, null, regEx, false /* doesn't matter */);
import javax.annotation.Nullable;


            weightedClusters == null ? null : ImmutableList.copyOf(weightedClusters),
 * Unless required by applicable law or agreed to in writing, software
      return create(routeMatch, routeAction, filterConfigOverrides);
          return new AutoValue_VirtualHost_Route_RouteAction_RetryPolicy(
          boolean autoHostRewrite) {
 *
    abstract static class RouteAction {
}
            ImmutableList.copyOf(headerMatchers), fractionMatcher);

            Duration maxBackoff, @Nullable Duration perAttemptRecvTimeout) {

      static RouteAction forClusterSpecifierPlugin(
import io.grpc.xds.internal.Matchers.HeaderMatcher;
        // Only valid if type is HEADER.
      }
/*
        @Nullable

      abstract FractionMatcher fractionMatcher();
    }
 * you may not use this file except in compliance with the License.

              name, weight, ImmutableMap.copyOf(filterConfigOverrides));
          @Nullable Long timeoutNano,
        // The name of the request header that will be used to obtain the hash key.

      }
      private static RouteAction create(
          List<ClusterWeight> weightedClusters, List<HashPolicy> hashPolicies,
        // Only valid if type is HEADER.
        abstract Pattern regEx();
        abstract Duration maxBackoff();

      }
    abstract ImmutableMap<String, FilterConfig> filterConfigOverrides();
        return RouteAction.create(hashPolicies, timeoutNano, null, null, namedConfig, retryPolicy,
      @AutoValue
 * Licensed under the Apache License, Version 2.0 (the "License");
      abstract ImmutableList<ClusterWeight> weightedClusters();

          HEADER, CHANNEL_ID
          routeMatch, routeAction, ImmutableMap.copyOf(filterConfigOverrides));
          NamedPluginConfig namedConfig,
        // Exact full path to be matched.
        abstract String path();
          @Nullable RetryPolicy retryPolicy,
      // TODO(chengyuanzhang): maybe delete me.
      @VisibleForTesting
      }
 *
      abstract PathMatcher pathMatcher();
      }
      abstract boolean autoHostRewrite();

abstract class VirtualHost {
        abstract Duration perAttemptRecvTimeout();
  // The list of domains (host/authority header) that will be matched to this virtual host.

      String name, List<String> domains, List<Route> routes,
/** Represents an upstream virtual host. */
    @AutoValue
        }
      }
      static RouteAction forCluster(
      abstract static class PathMatcher {
        return RouteAction.create(
 * Copyright 2021 The gRPC Authors
    @Nullable
          @Nullable Long timeoutNano, @Nullable RetryPolicy retryPolicy, boolean autoHostRewrite) {
          List<HashPolicy> hashPolicies,
            timeoutNano,
    static Route forNonForwardingAction(RouteMatch routeMatch,
      @Nullable
      }
      @AutoValue
  abstract static class Route {

        return RouteMatch.create(PathMatcher.fromPath(path, true),
 * limitations under the License.
          return HashPolicy.create(Type.CHANNEL_ID, isTerminal, null, null, null);
        abstract String headerName();
      }
        abstract ImmutableList<Code> retryableStatusCodes();
 * distributed under the License is distributed on an "AS IS" BASIS,


          return new AutoValue_VirtualHost_Route_RouteAction_HashPolicy(type, isTerminal,
          List<HashPolicy> hashPolicies,
      abstract Long timeoutNano();

      return create(routeMatch, null, filterConfigOverrides);
        static PathMatcher fromRegEx(Pattern regEx) {
  abstract ImmutableList<String> domains();
      abstract ImmutableList<HashPolicy> hashPolicies();
        RouteMatch routeMatch, @Nullable RouteAction routeAction,

            autoHostRewrite);
        }
        // The string that should be substituted into matching portions of the header value.
import java.util.Collections;
            retryPolicy,

      abstract RetryPolicy retryPolicy();
  abstract String name();

      // List of hash policies to use for ring hash load balancing.
        Map<String, FilterConfig> filterConfigOverrides) {

        @Nullable
        static PathMatcher fromPath(String path, boolean caseSensitive) {
      @Nullable
      /** Matcher for HTTP request path. */
      return new AutoValue_VirtualHost_Route(
import io.grpc.xds.Filter.FilterConfig;
      abstract NamedPluginConfig namedClusterSpecifierPluginConfig();
      }
import com.google.re2j.Pattern;
import java.util.List;
      @AutoValue
        abstract boolean isTerminal();
  // The list of routes that will be matched, in order, for incoming requests.
            @Nullable Pattern regEx, @Nullable String regExSubstitution) {

        abstract boolean caseSensitive();
@AutoValue
          checkNotNull(prefix, "prefix");
          @Nullable RetryPolicy retryPolicy,
  @AutoValue
import com.google.common.collect.ImmutableMap;
import io.grpc.xds.ClusterSpecifierPlugin.NamedPluginConfig;
        }
      @AutoValue
    }
    abstract RouteAction routeAction();
          @Nullable RetryPolicy retryPolicy, boolean autoHostRewrite) {
        checkNotNull(weightedClusters, "weightedClusters");
      abstract static class HashPolicy {
          @Nullable String cluster,
        static RetryPolicy create(
    return new AutoValue_VirtualHost(name, ImmutableList.copyOf(domains),
        checkNotNull(cluster, "cluster");
import com.google.common.collect.ImmutableList;
import java.util.Map;

            String name, long weight, Map<String, FilterConfig> filterConfigOverrides) {



        }
 *
          return HashPolicy.create(Type.HEADER, isTerminal, headerName, regEx, regExSubstitution);
            Collections.<HeaderMatcher>emptyList(), null);


            ImmutableList.copyOf(hashPolicies),
      @Nullable
        // The flag that short-circuits the hash computing.
      // Configuration for the route's hashing policy if the upstream cluster uses a hashing load
        @Nullable
            @Nullable Pattern regEx, @Nullable String regExSubstitution) {
        // Only valid if type is HEADER.
  // The canonical name of this virtual host.
      }
        abstract ImmutableMap<String, FilterConfig> filterConfigOverrides();
    private static Route create(
          return create(path, null, null, caseSensitive);
        static PathMatcher fromPrefix(String prefix, boolean caseSensitive) {
          checkNotNull(headerName, "headerName");
        }
              perAttemptRecvTimeout);
            hashPolicies, timeoutNano, null, weightedClusters, null, retryPolicy, autoHostRewrite);
  }

import io.grpc.xds.internal.Matchers.FractionMatcher;
              initialBackoff,
      static RouteMatch create(PathMatcher pathMatcher,
        }

        private static PathMatcher create(@Nullable String path, @Nullable String prefix,
        // The specifier that indicates the component of the request to be hashed on.


        abstract int maxAttempts();
import io.grpc.Status.Code;
        static HashPolicy forHeader(boolean isTerminal, String headerName,
          return create(null, prefix, null, caseSensitive);
    }
import com.google.protobuf.Duration;
        // Regular expression pattern of the path to be matched.
          return new AutoValue_VirtualHost_Route_RouteMatch_PathMatcher(path, prefix, regEx,
          checkArgument(weight >= 0, "weight must not be negative");

        checkArgument(!weightedClusters.isEmpty(), "empty cluster list");
          return new AutoValue_VirtualHost_Route_RouteAction_ClusterWeight(

          checkNotNull(path, "path");
      abstract String cluster();

        @Nullable
              ImmutableList.copyOf(retryableStatusCodes),
        abstract Duration initialBackoff();
            cluster,
        Map<String, FilterConfig> filterConfigOverrides) {
 * See the License for the specific language governing permissions and
        checkNotNull(namedConfig, "namedConfig");
            namedConfig,
        abstract Type type();
        abstract long weight();
              maxBackoff,

        Map<String, FilterConfig> filterConfigOverrides) {
    }
      // balancer.
        private static HashPolicy create(Type type, boolean isTerminal, @Nullable String headerName,
        abstract String prefix();
      abstract ImmutableList<HeaderMatcher> headerMatchers();
    @AutoValue

    }

        // Path prefix to be matched.
    abstract RouteMatch routeMatch();
        }
package io.grpc.xds;


        // Whether case sensitivity is taken into account for matching.
      abstract static class ClusterWeight {
        abstract Pattern regEx();
            @Nullable Pattern regEx, boolean caseSensitive) {

              maxAttempts,
        return new AutoValue_VirtualHost_Route_RouteAction(

  abstract ImmutableList<Route> routes();

      @Nullable
    abstract static class RouteMatch {

      static RouteAction forWeightedClusters(
        abstract String regExSubstitution();
import com.google.auto.value.AutoValue;
import static com.google.common.base.Preconditions.checkArgument;


          String cluster, List<HashPolicy> hashPolicies, @Nullable Long timeoutNano,
        @Nullable
  abstract ImmutableMap<String, FilterConfig> filterConfigOverrides();

          @Nullable NamedPluginConfig namedConfig,
              headerName, regEx, regExSubstitution);
      abstract static class RetryPolicy {
          @Nullable Long timeoutNano,
        enum Type {

          @Nullable List<ClusterWeight> weightedClusters,

              caseSensitive);
            autoHostRewrite);
        static HashPolicy forChannelId(boolean isTerminal) {
            autoHostRewrite);

        @Nullable
        static ClusterWeight create(

      @Nullable
      static RouteMatch withPathExactOnly(String path) {
            int maxAttempts, List<Code> retryableStatusCodes, Duration initialBackoff,
      Map<String, FilterConfig> filterConfigOverrides) {


 */

          List<HeaderMatcher> headerMatchers, @Nullable FractionMatcher fractionMatcher) {
          checkNotNull(regEx, "regEx");
        return RouteAction.create(hashPolicies, timeoutNano, cluster, null, null, retryPolicy,
    static Route forAction(RouteMatch routeMatch, RouteAction routeAction,
        ImmutableList.copyOf(routes), ImmutableMap.copyOf(filterConfigOverrides));
          boolean autoHostRewrite) {

        }
        }
        }
import static com.google.common.base.Preconditions.checkNotNull;
import com.google.common.annotations.VisibleForTesting;
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        @Nullable
  public static VirtualHost create(
        abstract String name();


        // Only valid for full path matching or prefix matching.

  }
