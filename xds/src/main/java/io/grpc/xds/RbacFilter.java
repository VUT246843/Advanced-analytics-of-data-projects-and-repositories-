        return createSourceIpMatcher(sourceIp);
      try {
          .sorted((a,b) -> a.getKey().compareTo(b.getKey()))
    if (proto.getName().startsWith("grpc-")) {
          Principal.Authenticated proto) {
    List<Matcher> anyMatch = new ArrayList<>();

        List<Matcher> nextMatchers = new ArrayList<>();

    }
        case ALLOW:
    return SourceIpMatcher.create(Matchers.CidrMatcher.create(

      List<Entry<String, Policy>> sortedPolicyEntries = rbacConfig.getPoliciesMap().entrySet()
  private static OrMatcher parsePrincipalList(List<Principal> principals) {
      case DIRECT_REMOTE_IP:
          andMatch.add(parsePermission(p));
  }
  private static AuthenticatedMatcher parseAuthenticatedMatcher(
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.PathMatcher;
        @Override
                                                  @Nullable FilterConfig overrideConfig) {
 * you may not use this file except in compliance with the License.
    }
    } catch (UnknownHostException ex) {
import io.grpc.Status;
          io.envoyproxy.envoy.type.matcher.v3.StringMatcher proto) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          + "header name is not allowed.");
 * limitations under the License.
        return createDestinationPortMatcher(permission.getDestinationPort());
import io.grpc.ServerInterceptor;
        return ConfigOrError.fromConfig(RbacConfig.create(null));
  }
    return new ServerInterceptor() {
          nextMatchers.add(parsePrincipal(next));
      case URL_PATH:
 *
      } catch (InvalidProtocolBufferException e) {
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC;
    public boolean isServerFilter() {
          return ConfigOrError.fromError(
        return parseDestinationPortRangeMatcher(permission.getDestinationPortRange());
      anyMatch.add(parsePrincipal(principal));
            resolve(cidrRange), cidrRange.getPrefixLen().getValue()));
              "Unknown rbacConfig action type: " + rbacConfig.getAction());
        return parseHeaderMatcher(permission.getHeader());
import java.net.UnknownHostException;
        rbacProto = anyMessage.unpack(RBAC.class);
      default:
    checkNotNull(config, "config");
    return RequestedServerNameMatcher.create(MatcherParser.parseStringMatcher(proto));
        CidrRange sourceIp = principal.getSourceIp();

    return OrMatcher.create(anyMatch);
 * Copyright 2021 The gRPC Authors
        }
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.DestinationPortRangeMatcher;
          }
            return new ServerCall.Listener<ReqT>(){};
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.OrMatcher;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AlwaysTrueMatcher;
import java.util.logging.Logger;
    public RbacFilter newInstance(String name) {
      if (!(rawProtoMessage instanceof Any)) {
      default:
        }
    if (":scheme".equals(proto.getName())) {
import java.util.logging.Level;
      for (Map.Entry<String, Policy> entry: sortedPolicyEntries) {
        case LOG:
            resolve(cidrRange), cidrRange.getPrefixLen().getValue()));
    final GrpcAuthorizationEngine authEngine = new GrpcAuthorizationEngine(config);
      }
    }
import com.google.protobuf.Any;
      if (!(rawProtoMessage instanceof Any)) {
        return AndMatcher.create(andMatch);

  }
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.DestinationPortMatcher;

      Any anyMessage = (Any) rawProtoMessage;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.RequestedServerNameMatcher;
import io.envoyproxy.envoy.config.rbac.v3.Principal;
  private RbacFilter() {}

      case NOT_RULE:
          "type.googleapis.com/envoy.extensions.filters.http.rbac.v3.RBAC";
        return parseRequestedServerNameMatcher(permission.getRequestedServerName());
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.InvertMatcher;
      case PATH:
    @Override
          return ConfigOrError.fromError("Encountered error parsing policy: " + e);
    }

        return InvertMatcher.create(parsePrincipal(principal.getNotId()));
      }
      case SOURCE_IP: {
    public ConfigOrError<RbacConfig> parseFilterConfig(Message rawProtoMessage) {
                "Unknown permission rule case: " + permission.getRuleCase());
        }
          policyMatchers.add(PolicyMatcher.create(entry.getKey(),
          .stream()
    return authConfig == null ? null : generateAuthorizationInterceptor(authConfig);
        rbacPerRoute = anyMessage.unpack(RBACPerRoute.class);
      case METADATA: // hard coded, never match.
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthHeaderMatcher;

        return parsePathMatcher(permission.getUrlPath());
  @Override
          io.envoyproxy.envoy.type.matcher.v3.PathMatcher proto) {
 *
import java.util.Map;
                "Authorization result for serverCall {0}: {1}, matching policy: {2}.",
  }
package io.grpc.xds;
      io.envoyproxy.envoy.config.rbac.v3.RBAC rbacConfig = rbac.getRules();
    }

          }
}
      if (!rbac.hasRules()) {
    checkNotNull(config, "config");
    }
        return createSourceIpMatcher(principal.getDirectRemoteIp());
      } catch (InvalidProtocolBufferException e) {
      if (rbacPerRoute.hasRbac()) {
        // pre-dates the deprecation.
import io.envoyproxy.envoy.type.v3.Int32Range;
      case OR_IDS:

final class RbacFilter implements Filter {
        return InvertMatcher.create(AlwaysTrueMatcher.INSTANCE);
      case NOT_ID:
        return AlwaysTrueMatcher.INSTANCE;
 * Licensed under the Apache License, Version 2.0 (the "License");
          .collect(Collectors.toList());
            call.close(status, new Metadata());
        return parsePrincipalList(principal.getOrIds().getIdsList());
        return ConfigOrError.fromError("Invalid config type: " + rawProtoMessage.getClass());
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.Matcher;

  static final String TYPE_URL =

                "Unknown principal identifier case: " + principal.getIdentifierCase());

    }
    Matchers.StringMatcher matcher = MatcherParser.parseStringMatcher(proto.getPrincipalName());
    }
import io.grpc.xds.internal.Matchers;
  }

  private static Matcher parsePrincipal(Principal principal) {
import io.envoyproxy.envoy.config.core.v3.CidrRange;
import io.grpc.ServerCallHandler;
      case AUTHENTICATED:
          if (logger.isLoggable(Level.FINE)) {
        @SuppressWarnings("deprecation")
      default:
    return AuthHeaderMatcher.create(MatcherParser.parseHeaderMatcher(proto));
      case RULE_NOT_SET:
  }
          break;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthenticatedMatcher;
import com.google.protobuf.InvalidProtocolBufferException;
    return DestinationIpMatcher.create(Matchers.CidrMatcher.create(
import javax.annotation.Nullable;
      case REQUESTED_SERVER_NAME:
  private static PathMatcher parsePathMatcher(
          authAction = GrpcAuthorizationEngine.Action.DENY;
        return parseRbacConfig(rbacPerRoute.getRbac());
      switch (rbacConfig.getAction()) {
  }
        try {
  }
          }
      case DESTINATION_PORT_RANGE:
    }
      }
/** RBAC Http filter implementation. */
      case URL_PATH:
        return AndMatcher.create(nextMatchers);
      RBACPerRoute rbacPerRoute;
 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.protobuf.Message;
import io.envoyproxy.envoy.config.rbac.v3.Policy;

import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthConfig;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.DestinationIpMatcher;
        for (Principal next : principal.getAndIds().getIdsList()) {
          break;
      } else {
  }
          "type.googleapis.com/envoy.extensions.filters.http.rbac.v3.RBACPerRoute";
import java.util.Map.Entry;
  }
  private static DestinationPortMatcher createDestinationPortMatcher(int port) {
        return parseAuthenticatedMatcher(principal.getAuthenticated());
  private static DestinationIpMatcher createDestinationIpMatcher(CidrRange cidrRange) {
  @Nullable
        return PathMatcher.create(MatcherParser.parseStringMatcher(proto.getPath()));
        return createSourceIpMatcher(principal.getRemoteIp());
          io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto) {
        throw new IllegalArgumentException(
      case HEADER:
      config = overrideConfig;
import java.util.List;
          if (policy.hasCondition() || policy.hasCheckedCondition()) {
      }
    switch (principal.getIdentifierCase()) {

  private static RequestedServerNameMatcher parseRequestedServerNameMatcher(
    }
        case DENY:
  public ServerInterceptor buildServerInterceptor(FilterConfig config,
      case METADATA: // hard coded, never match.
    @Override

        } catch (Exception e) {
 */
    @Override

              parsePermissionList(policy.getPermissionsList()),
      }
/*
  private static final RbacFilter INSTANCE = new RbacFilter();
        return InvertMatcher.create(AlwaysTrueMatcher.INSTANCE);


import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine;
        for (Permission p : permission.getAndRules().getRulesList()) {
  }
  private static final String TYPE_URL_OVERRIDE_CONFIG =

      List<GrpcAuthorizationEngine.PolicyMatcher> policyMatchers = new ArrayList<>();
 *

        return createDestinationIpMatcher(permission.getDestinationIp());
        List<Matcher> andMatch = new ArrayList<>();
      return new String[] {TYPE_URL, TYPE_URL_OVERRIDE_CONFIG};
import io.grpc.ServerCall;
        return ConfigOrError.fromError("Invalid proto: " + e);
        return parseHeaderMatcher(principal.getHeader());
    public ConfigOrError<RbacConfig> parseFilterConfigOverride(Message rawProtoMessage) {
 * You may obtain a copy of the License at
import java.util.stream.Collectors;
                final Metadata headers, ServerCallHandler<ReqT, RespT> next) {
  private static OrMatcher parsePermissionList(List<Permission> permissions) {
      case AND_RULES:
  private ServerInterceptor generateAuthorizationInterceptor(AuthConfig config) {
  private static final Logger logger = Logger.getLogger(RbacFilter.class.getName());
      case DESTINATION_IP:
  }
    }
        return ConfigOrError.fromError("Invalid proto: " + e);
 * Unless required by applicable law or agreed to in writing, software
      case IDENTIFIER_NOT_SET:
              parsePrincipalList(policy.getPrincipalsList())));
      return parseRbacConfig(rbacProto);
    if (overrideConfig != null) {
import static com.google.common.base.Preconditions.checkNotNull;
                final ServerCall<ReqT, RespT> call,

    switch (permission.getRuleCase()) {
      GrpcAuthorizationEngine.Action authAction;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.SourceIpMatcher;
      }
                "Policy.condition and Policy.checked_condition must not set: " + entry.getKey());
                new Object[]{call, authResult.decision(), authResult.matchingPolicyName()});
 *     http://www.apache.org/licenses/LICENSE-2.0
        return parsePermissionList(permission.getOrRules().getRulesList());
        }
      }
        return parsePathMatcher(principal.getUrlPath());
        throw new IllegalArgumentException(
import io.grpc.xds.internal.MatcherParser;
      try {
    @Override
    };

      anyMatch.add(parsePermission(permission));
        case UNRECOGNIZED:
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBACPerRoute;

      throw new IllegalArgumentException("Invalid header matcher config: [grpc-] prefixed "
    @Override
          Policy policy = entry.getValue();
      Any anyMessage = (Any) rawProtoMessage;
      }
    AuthConfig authConfig = ((RbacConfig) config).authConfig();
  private static InetAddress resolve(CidrRange cidrRange) {
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.PolicyMatcher;
      throw new IllegalArgumentException("IP address can not be found: " + ex);
    }
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AndMatcher;
        public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(

      case OR_RULES:
            return ConfigOrError.fromError(
        default:
    return DestinationPortMatcher.create(port);
    switch (proto.getRuleCase()) {
      case AND_IDS:
        return AlwaysTrueMatcher.INSTANCE;

    }
      case REMOTE_IP:
    return AuthenticatedMatcher.create(matcher);
      return InetAddress.getByName(cidrRange.getAddressPrefix());
      case DESTINATION_PORT:
        // gRFC A41 has identical handling of source_ip as remote_ip and direct_remote_ip and
    for (Permission permission : permissions) {
    static ConfigOrError<RbacConfig> parseRbacConfig(RBAC rbac) {
    }
  private static AuthHeaderMatcher parseHeaderMatcher(
          authAction = GrpcAuthorizationEngine.Action.ALLOW;
    try {
  static final class Provider implements Filter.Provider {
    return DestinationPortRangeMatcher.create(range.getStart(), range.getEnd());
      return ConfigOrError.fromConfig(RbacConfig.create(
          if (GrpcAuthorizationEngine.Action.DENY.equals(authResult.decision())) {
      return true;
          AuthDecision authResult = authEngine.evaluate(headers, call);
      }
          return ConfigOrError.fromConfig(RbacConfig.create(null));
    public String[] typeUrls() {
  }
      throw new IllegalArgumentException("Invalid header matcher config: header name [:scheme] "
      case RULE_NOT_SET:
    return OrMatcher.create(anyMatch);
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthDecision;
    }
          + "is not allowed.");
import io.envoyproxy.envoy.config.rbac.v3.Permission;
  private static Matcher parsePermission(Permission permission) {
            Status status = Status.PERMISSION_DENIED.withDescription("Access Denied");
          return next.startCall(call, headers);
        return InvertMatcher.create(parsePermission(permission.getNotRule()));
      case ANY:

 * See the License for the specific language governing permissions and
  }
            logger.log(Level.FINE,
        return ConfigOrError.fromConfig(RbacConfig.create(null));
      case HEADER:
  private static DestinationPortRangeMatcher parseDestinationPortRangeMatcher(Int32Range range) {

      RBAC rbacProto;
        return ConfigOrError.fromError("Invalid config type: " + rawProtoMessage.getClass());
import java.util.ArrayList;
import java.net.InetAddress;
      return INSTANCE;
          AuthConfig.create(policyMatchers, authAction)));
  private static SourceIpMatcher createSourceIpMatcher(CidrRange cidrRange) {
        throw new IllegalArgumentException(
    for (Principal principal: principals) {
  }
import io.grpc.Metadata;
      case ANY:
                "Unknown path matcher rule type: " + proto.getRuleCase());
    List<Matcher> anyMatch = new ArrayList<>();
  }
