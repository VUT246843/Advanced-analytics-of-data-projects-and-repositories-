    if (valuesList == null || valuesList.isEmpty()) {
      throw new IllegalArgumentException("\"key\" is absent or empty");
    }
  private static Principal parseSource(Map<String, ?> source) {
    for (String value: valuesList) {
import java.util.ArrayList;
        permissions.add(Permission.newBuilder().setAny(true).build());
 */
    Permission.Set.Builder orSet = Permission.Set.newBuilder();
 */
import io.grpc.internal.JsonUtil;
    return policies;
}
        principals.add(parseSource(source));
          + (jsonObject == null ? null : jsonObject.getClass()));
      rbacs.add(
    if (objects == null || objects.isEmpty()) {
import io.envoyproxy.envoy.config.rbac.v3.Policy;
    String name = JsonUtil.getString(json, "name");
  }
 * Copyright 2021 The gRPC Authors
    if (key.charAt(0) == ':'
              PathMatcher.newBuilder().setPath(
    }
      }
  }
        permissions.add(parseRequest(request));
    if (name == null || name.isEmpty()) {
      throw new IllegalArgumentException(String.format("Unsupported \"key\" %s", key));
    List<String> valuesList = JsonUtil.getListOfStrings(header, "values");
      List<Permission> permissions = new ArrayList<>();

        RBAC.newBuilder()
    List<String> principalsList = JsonUtil.getListOfStrings(source, "principals");
      "host", "connection", "keep-alive", "proxy-authenticate", "proxy-authorization",
            .setStringMatch(getStringMatcher(value)).build()).build());     
          RBAC.newBuilder()
      policies.put(name + "_" + policyName, policy);
      return StringMatcher.newBuilder().setSuffix(value.substring(1)).build();
import io.envoyproxy.envoy.config.rbac.v3.RBAC;
      } else {
    } else if (value.startsWith("*")) {
            .setName(key)
 * limitations under the License.
   * Translates a gRPC authorization policy in JSON string to Envoy RBAC policies.
    Map<String, Policy> policies = new LinkedHashMap<String, Policy>();
    }
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
    } else if (value.endsWith("*")) {
      if (policyName == null || policyName.isEmpty()) {
      List<Principal> principals = new ArrayList<>();
  }
      Map<String, ?> source = JsonUtil.getObject(object, "source");
          .build());
 *

    if (pathsList != null && !pathsList.isEmpty()) {
        RegexMatcher.newBuilder().setRegex(".+").build()).build();
import com.google.common.collect.ImmutableList;
    for (String principal: principalsList) {           
   */
      String policyName = JsonUtil.getString(object, "name");
 * distributed under the License is distributed on an "AS IS" BASIS,
   * 2. Two RBAC policies, deny policy followed by allow policy.
            throws IllegalArgumentException, IOException {
            Authenticated.newBuilder().setPrincipalName(
      "te", "trailer", "transfer-encoding", "upgrade");
        .putAllPolicies(parseRules(objects, name))
      for (Map<String, ?> header: headersList) {           
import java.util.Locale;
  /** 
          .putAllPolicies(parseRules(objects, name))
    }
import java.util.LinkedHashMap;
import io.envoyproxy.envoy.config.rbac.v3.Principal;
   * On success, will return one of the following -
        principals.add(Principal.newBuilder().setAny(true).build());
      andSet.addRules(Permission.newBuilder().setOrRules(pathsSet.build()).build());
import java.util.Map;
import io.envoyproxy.envoy.config.rbac.v3.RBAC.Action;
import io.envoyproxy.envoy.type.matcher.v3.PathMatcher;
  private static Permission parseHeader(Map<String, ?> header) throws IllegalArgumentException {
    }
            HeaderMatcher.newBuilder()
      Permission.Set.Builder pathsSet = Permission.Set.newBuilder();
    return Permission.newBuilder().setAndRules(andSet.build()).build();
import java.io.IOException;
        headersSet.addRules(parseHeader(header));
    }
 * You may obtain a copy of the License at
      throw new IllegalArgumentException("\"allow_rules\" is absent");
    List<String> pathsList = JsonUtil.getListOfStrings(request, "paths"); 
import io.grpc.internal.JsonParser;
    if (principalsList == null || principalsList.isEmpty()) {
  private static final ImmutableList<String> UNSUPPORTED_HEADERS = ImmutableList.of(
      Permission.Set.Builder headersSet = Permission.Set.newBuilder();
            Permission.newBuilder().setUrlPath(
    Map<String, ?> json = (Map<String, ?>)jsonObject;
    if (objects != null && !objects.isEmpty()) {
    if (!(jsonObject instanceof Map)) {
      throw new IllegalArgumentException("\"name\" is absent or empty");
          Policy.newBuilder()
import io.envoyproxy.envoy.config.route.v3.HeaderMatcher;
    if (key == null || key.isEmpty()) {
      }
    String key = JsonUtil.getString(header, "key");
          Permission.newBuilder().setHeader(
    }
          .addAllPermissions(permissions)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }



    objects = JsonUtil.getListOfObjects(json, "allow_rules");
          Principal.newBuilder().setAuthenticated(
    }
    for (Map<String, ?> object: objects) {
    Principal.Set.Builder principalsSet = Principal.Set.newBuilder();
    return Principal.newBuilder().setOrIds(principalsSet.build()).build();
    List<RBAC> rbacs = new ArrayList<>();
    if (andSet.getRulesCount() == 0) {
  private static StringMatcher getStringMatcher(String value) {
 * Unless required by applicable law or agreed to in writing, software
      orSet.addRules(
  private static Permission parseRequest(Map<String, ?> request) throws IllegalArgumentException {
      if (request != null) {
/**
    return rbacs;
          .setAction(Action.DENY)
  }
      }
    rbacs.add(
    return Permission.newBuilder().setOrRules(orSet.build()).build();
                getStringMatcher(path)).build()).build());
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
      for (String path: pathsList) {           

      } else {
import io.envoyproxy.envoy.config.rbac.v3.Principal.Authenticated;
 * Translates a gRPC authorization policy in JSON string to Envoy RBAC policies.
  }
      return Permission.newBuilder().setAny(true).build();
      List<Map<String, ?>> objects, String name) throws IllegalArgumentException {
      }
              getStringMatcher(principal)).build()).build());

    }
    Permission.Set.Builder andSet = Permission.Set.newBuilder();
        || UNSUPPORTED_HEADERS.contains(key.toLowerCase(Locale.ROOT))) {
   * If the policy cannot be parsed or is invalid, an exception will be thrown.
        .setAction(Action.ALLOW)
  public static List<RBAC> translate(String authorizationPolicy) 
        .build());
      return StringMatcher.newBuilder().setPrefix(value.substring(0, value.length() - 1)).build();
package io.grpc.authz;
import java.util.List;
/*
   * 1. One allow RBAC policy or,
 *
      throw new IllegalArgumentException(
          .build();
      andSet.addRules(Permission.newBuilder().setAndRules(headersSet.build()).build());
        || key.startsWith("grpc-")
 * you may not use this file except in compliance with the License.
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher;
    List<Map<String, ?>> headersList = JsonUtil.getListOfObjects(request, "headers"); 
      principalsSet.addIds(
 *     http://www.apache.org/licenses/LICENSE-2.0
      Policy policy = 
    List<Map<String, ?>> objects = JsonUtil.getListOfObjects(json, "deny_rules");
      Map<String, ?> request = JsonUtil.getObject(object, "request");
      return StringMatcher.newBuilder().setSafeRegex(
    }
    if (headersList != null && !headersList.isEmpty()) {
class AuthorizationPolicyTranslator {
    }
  }
    Object jsonObject = JsonParser.parse(authorizationPolicy);
 *
  private static Map<String, Policy> parseRules(
    @SuppressWarnings("unchecked")
 * See the License for the specific language governing permissions and
    return StringMatcher.newBuilder().setExact(value).build();

        pathsSet.addRules(
      return Principal.newBuilder().setAny(true).build();
    }
import io.envoyproxy.envoy.config.rbac.v3.Permission;
      }
      if (source != null) {
      throw new IllegalArgumentException("\"values\" is absent or empty");

        throw new IllegalArgumentException("rule \"name\" is absent or empty");
    if (value.equals("*")) {
          "Authorization policy should be a JSON object. Found: "
          .addAllPrincipals(principals)
    }
