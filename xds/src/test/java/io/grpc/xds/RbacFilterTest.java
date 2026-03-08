    ServerCall<Void, Void> mockServerCall = mock(ServerCall.class);
    PathMatcher pathMatcher = PathMatcher.newBuilder()
      ruleBuilder.putPolicies("list-policy", policy1);
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
    principalList = Arrays.asList(Principal.newBuilder().build());

    assertThat(decision.decision()).isEqualTo(GrpcAuthorizationEngine.Action.DENY);
    FILTER_PROVIDER.newInstance(name).buildServerInterceptor(original, override)
  @SuppressWarnings({"unchecked", "deprecation"})

import io.grpc.MethodDescriptor;
    }
 * Unless required by applicable law or agreed to in writing, software
    ConfigOrError<?> result = parse(permissionList, principalList);
    ServerCallHandler<Void, Void> mockHandler = mock(ServerCallHandler.class);
import io.envoyproxy.envoy.config.rbac.v3.Principal;
    return RbacFilter.Provider.parseRbacConfig(buildRbac(permissionList, principalList));
            Permission.newBuilder().setNotRule(

    @SuppressWarnings("deprecation")
    verifyNoMoreInteractions(mockServerCall);
  }

    ConfigOrError<RbacConfig> result = parse(permissionList, principalList);
  @Test
import com.google.common.collect.ImmutableList;
  }
import io.grpc.Grpc;
import static org.mockito.Mockito.verifyNoMoreInteractions;
    RBACPerRoute rbacPerRoute = RBACPerRoute.newBuilder().setRbac(
            .set(Grpc.TRANSPORT_ATTR_SSL_SESSION, sslSession)
  @Test
import static org.mockito.Mockito.verify;
  @SuppressWarnings("unchecked")
    PolicyMatcher policyMatcher = PolicyMatcher.create("policy-matcher",
    Any proto = Any.pack(rawProto);
import org.junit.Test;
    policyMatcher = PolicyMatcher.create("policy-matcher-override",
    Attributes attr = Attributes.newBuilder()

                                                      List<Principal> principalList) {
    HeaderMatcher headerMatcher2 = HeaderMatcher.newBuilder()
    List<Principal> principalList = Arrays.asList(
}
  public void headerParser() {

    assertThat(result.errorDetail).isNotNull();

  private ConfigOrError<RbacConfig> parse(List<Permission> permissionList,
    assertThat(ascFirst.config).isEqualTo(ascLast.config);
    assertThat(result.errorDetail).isNotNull();
    assertThat(captor.getValue().getCode()).isEqualTo(Status.PERMISSION_DENIED.getCode());
    ServerCall<Void,Void> serverCall = mock(ServerCall.class);
    assertThat(result.errorDetail).isNull();


                    .setPrincipalName(STRING_MATCHER).build()).build());
    assertThat(FILTER_PROVIDER.isClientFilter()).isFalse();
    when(mockServerCall.getAttributes()).thenReturn(attr);
        .setRules(ruleBuilder.build()).build();
    return Policy.newBuilder()
            OrMatcher.create(AlwaysTrueMatcher.INSTANCE));
  @SuppressWarnings("deprecation")
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBACPerRoute;
    result = FILTER_PROVIDER.parseFilterConfig(Any.pack(rawProto));
    when(mockServerCall.getAttributes()).thenReturn(attr);
/*
  }
            new GrpcAuthorizationEngine(((RbacConfig)result.config).authConfig());
        + "cyMatcher{name\\u003dpsm-interop-authz-policy-20230514-0917-er2uh_td_rbac_rule_";

            new GrpcAuthorizationEngine(((RbacConfig)result.config).authConfig());
            new GrpcAuthorizationEngine(((RbacConfig)result.config).authConfig());
  }
            .setFullMethodName(PATH)
 * You may obtain a copy of the License at
    GrpcAuthorizationEngine engine =
  private static final String PATH = "auth";
  }
            .build();
  private static Policy createSimplePolicyUsingLists(int id) {
    assertThat(result.errorDetail).isNull();
import io.envoyproxy.envoy.config.core.v3.CidrRange;
            .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress("10.10.10.0",9090))
    when(serverCall.getMethodDescriptor()).thenReturn(method().build());
      List<Integer> ids, boolean listsFirst) {
    List<Principal> principalList = Arrays.asList(

import java.security.cert.X509Certificate;
  @Test
    return metadata;
  }
            .addAllPermissions(permissionList)
import static org.mockito.Mockito.mock;
    when(serverCall.getAttributes()).thenReturn(attributes);
                    .build()).build();
            .setRules(buildRbacRule("policy-name", Action.DENY,
            ).build());
    List<Principal> principalList = Arrays.asList(
import static org.mockito.ArgumentMatchers.eq;
    verifyNoMoreInteractions(mockServerCall);
import org.mockito.ArgumentCaptor;
    ConfigOrError<RbacConfig> ascLast = FILTER_PROVIDER.parseFilterConfig(Any.pack(rawProto));
    when(serverCall.getAttributes()).thenReturn(attributes);
    X509Certificate mockCert = mock(X509Certificate.class);
        Permission.newBuilder().setDestinationPortRange(
            .addIds(Principal.newBuilder().setDirectRemoteIp(cidrRange).build())
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.PolicyMatcher;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.DestinationPortMatcher;
    Permission permissionMetadata = Permission.newBuilder().setMetadata(metadataMatcher).build();
                                             List<Principal> principalList) {

import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.OrMatcher;
            Principal.newBuilder().setUrlPath(pathMatcher).build());
    rawProto = buildComplexRbac(ImmutableList.of(1, 2, 3, 4, 5, 6), false);
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AlwaysTrueMatcher;
  @SuppressWarnings("unchecked")
 *
        Principal.newBuilder().setHeader(headerMatcher2).build());
        Principal.newBuilder().setAndIds(Principal.Set.newBuilder()
  private io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC buildComplexRbac(
    assertThat(result.errorDetail).isNull();
    CidrRange cidrRange = CidrRange.newBuilder().setAddressPrefix("10.10." + id + ".0")
    Attributes attributes = Attributes.newBuilder()
    verify(mockServerCall).getAttributes();
    when(sslSession.getPeerCertificates()).thenReturn(new X509Certificate[]{mockCert});
    assertThat(override).isEqualTo(RbacConfig.create(null));
        .build();
import static org.mockito.Mockito.when;
    when(serverCall.getMethodDescriptor()).thenReturn(method().build());
  private ConfigOrError<RbacConfig> parseOverride(List<Permission> permissionList,
@RunWith(JUnit4.class)
 */
            .setRules(RBAC.newBuilder().setAction(Action.DENY)
  public void portRangeParser() {
            .addRules(Permission.newBuilder().setDestinationIp(cidrRange).build())
            .setPath(StringMatcher.newBuilder().build()).build();
    ServerCall<Void, Void> mockServerCall = mock(ServerCall.class);
import static org.mockito.ArgumentMatchers.any;
    GrpcAuthorizationEngine engine =
            Permission.newBuilder().setUrlPath(pathMatcher).build());


            Principal.newBuilder().setAndIds(Principal.Set.newBuilder()
  public void ipPortParser() {
        .setPrefixLen(UInt32Value.of(24)).build();
            .interceptCall(mockServerCall, new Metadata(), mockHandler);
    ServerCall<Void,Void> serverCall = mock(ServerCall.class);
    ServerCall<Void,Void> serverCall = mock(ServerCall.class);
            OrMatcher.create(AlwaysTrueMatcher.INSTANCE));
    when(mockCert.getSubjectAlternativeNames()).thenReturn(
  @SuppressWarnings("unchecked")

    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
  }
  public void compositeRules() {
            GrpcAuthorizationEngine.Action.ALLOW);
  private static final StringMatcher STRING_MATCHER =
    verify(mockServerCall).close(captor.capture(), any(Metadata.class));
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InetSocketAddress("10.10.10.0", 1))
    verify(mockHandler).startCall(eq(mockServerCall), any(Metadata.class));
    Message rawProto = buildRbac(permissionList, principalList);
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
    assertThat(result.errorDetail).isNull();
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
          List<Permission> permissionList, List<Principal> principalList) {
    List<Permission> permissionList = Arrays.asList(
  private io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC buildRbac(


            .build();
  public void headerParser_headerName() {
  }
import io.grpc.testing.TestMethodDescriptors;
  }
  @SuppressWarnings("unchecked")
 * See the License for the specific language governing permissions and
    authconfig = AuthConfig.create(Collections.singletonList(policyMatcher),
            Permission.newBuilder().setOrRules(Permission.Set.newBuilder().addRules(
    List<Permission> permissionList = Arrays.asList(
import io.envoyproxy.envoy.config.rbac.v3.Permission;
    Message rawProto = io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
import io.envoyproxy.envoy.type.matcher.v3.MetadataMatcher;
    CidrRange cidrRange = CidrRange.newBuilder().setAddressPrefix("10.10.10.0")
  @Test
    ConfigOrError<RbacConfig> result = parseOverride(permissionList, principalList);
    List<Principal> principalList = Arrays.asList(

        ).build());
 * Licensed under the Apache License, Version 2.0 (the "License");
    List<Permission> permissionList = Arrays.asList(
  @Test
    verify(mockServerCall).getAttributes();
  }
                    .addIds(Principal.newBuilder().setDirectRemoteIp(cidrRange).build())
            Int32Range.newBuilder().setStart(1010).setEnd(65535).build()

            .interceptCall(mockServerCall, new Metadata(), mockHandler);
  @Test

            .addRules(Permission.newBuilder().setDestinationPort(9090).build()).build()
  @Test
            OrMatcher.create(DestinationPortMatcher.create(20)),
            .setResponseMarshaller(TestMethodDescriptors.voidMarshaller());
  }
    List<Principal> principalList = Arrays.asList(
    assertThat(ascFirst.config).isEqualTo(decFirst.config);

    permissionList = Arrays.asList(Permission.newBuilder().build());
    rawProto = buildComplexRbac(ImmutableList.of(6, 5, 4, 3, 2, 1), true);
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
  private static Metadata metadata(String key, String value) {
import com.google.protobuf.Any;
        .addAllPrincipals(principalList).build();
    ServerCall<Void,Void> serverCall = mock(ServerCall.class);
    authconfig =  AuthConfig.create(Collections.singletonList(policyMatcher),
            .setName("party").setExactMatch("win").build();
            .build()).build());

                    .addIds(Principal.newBuilder().setRemoteIp(cidrRange).build())
                    .putPolicies("policy-name",

    Attributes attributes = Attributes.newBuilder()
import io.grpc.Attributes;
    assertThat(result.errorDetail).isNotNull();
    HeaderMatcher headerMatcher = HeaderMatcher.newBuilder()

            .build();

  }
        FILTER_PROVIDER.newInstance(name).buildServerInterceptor(original, override);
package io.grpc.xds;
                    .addIds(Principal.newBuilder().setSourceIp(cidrRange).build())
  public void testOrderIndependenceOfPolicies() {
            Principal.newBuilder().setHeader(headerMatcher).build());
  @Test
  @SuppressWarnings({"unchecked", "deprecation"})
        Principal.newBuilder().setRemoteIp(
            buildRbac(permissionList, principalList)).build();
    Metadata metadata = new Metadata();
    RbacConfig original = RbacConfig.create(authconfig);
    assertThat(result.errorDetail).isNull();
        .addAllPermissions(permissionList)
 *
import org.junit.runner.RunWith;
    ConfigOrError<?> result = parseRaw(permissionList, principalList);
    RBACPerRoute rbacPerRoute = RBACPerRoute.newBuilder().build();
    assertThat(interceptor).isNull();
            OrMatcher.create(DestinationPortMatcher.create(99999)),
    AuthDecision decision = engine.evaluate(metadata("party", "win"), serverCall);
  @Test
    PolicyMatcher policyMatcher = PolicyMatcher.create("policy-matcher",
            .interceptCall(mockServerCall, new Metadata(), mockHandler);
  @Test



        Permission.newBuilder().setHeader(headerMatcher).build());
    List<Principal> principalList = Arrays.asList(
    assertThat(decision.decision()).isEqualTo(GrpcAuthorizationEngine.Action.DENY);
    List<Principal> principalList = Arrays.asList(
  private static RBAC buildRbacRule(String policyName, Action action,

    GrpcAuthorizationEngine engine =
            GrpcAuthorizationEngine.Action.DENY);
import io.envoyproxy.envoy.type.v3.Int32Range;
    ConfigOrError<RbacConfig> decFirst = FILTER_PROVIDER.parseFilterConfig(Any.pack(rawProto));
import org.junit.runners.JUnit4;
    SSLSession sslSession = mock(SSLSession.class);
import io.grpc.xds.Filter.FilterConfig;
  public void ignoredConfig() {
import io.grpc.ServerInterceptor;
    Message rawProto = buildComplexRbac(ImmutableList.of(1, 2, 3, 4, 5, 6), true);
        ).build());
            .build();
    Attributes attributes = Attributes.newBuilder()
    override = RbacConfig.create(authconfig);
    when(serverCall.getMethodDescriptor()).thenReturn(method().build());
 * Copyright 2021 The gRPC Authors
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
  private final String name = "theFilterName";
    return FILTER_PROVIDER.parseFilterConfigOverride(proto);
  private MethodDescriptor.Builder<Void, Void> method() {
    }
    ConfigOrError<?> result = parse(permissionList, principalList);
    ConfigOrError<RbacConfig> result = parseOverride(permissionList, principalList);
                    .build()).build());
        Permission.newBuilder().setAndRules(Permission.Set.newBuilder()
    return RBAC.newBuilder().setAction(action)
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress("10.10.10.0",9090))
    AuthConfig authconfig =  AuthConfig.create(Collections.singletonList(policyMatcher),
    return MethodDescriptor.<Void,Void>newBuilder()
import java.util.List;

        new GrpcAuthorizationEngine(((RbacConfig)result.config).authConfig());
        ).build());
            .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress("1::", 20))
    return io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
    Any proto = Any.pack(rbacPerRoute);
import io.envoyproxy.envoy.type.matcher.v3.PathMatcher;
    assertThat(decision.decision()).isEqualTo(GrpcAuthorizationEngine.Action.DENY);
    assertThat(decision.decision()).isEqualTo(GrpcAuthorizationEngine.Action.DENY);
  }
  }
            .addIds(Principal.newBuilder().setRemoteIp(cidrRange).build())
  }
import io.envoyproxy.envoy.config.route.v3.HeaderMatcher;
    List<Permission> permissionList = Arrays.asList(
  }
    Principal principalMetadata = Principal.newBuilder().setMetadata(metadataMatcher).build();

import io.envoyproxy.envoy.config.rbac.v3.RBAC;

  @Test
  public void authenticatedParser() throws Exception {
    String base = "filterConfig\\u003dRbacConfig{authConfig\\u003dAuthConfig{policies\\u003d[Poli"
      ruleBuilder.putPolicies(base + id, createSimplePolicyUsingLists(id));
 * limitations under the License.
    Policy policy1 = createSimplePolicyUsingLists(0);


                                                      List<Principal> principalList) {
    List<Permission> permissionList = Arrays.asList(
import io.grpc.Metadata;
            Principal.newBuilder().setNotId(principalMetadata).build());
  public void overrideConfig() {
            Permission.newBuilder().setAndRules(Permission.Set.newBuilder()
    RBAC.Builder ruleBuilder = RBAC.newBuilder().setAction(Action.DENY);
import static org.mockito.Mockito.never;
  }
  @Test

    assertThat(result.errorDetail).isNull();
        .putPolicies(policyName, Policy.newBuilder()
    GrpcAuthorizationEngine engine =
    GrpcAuthorizationEngine engine =

  public void pathParser() {
    return io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine;
    List<Principal> principalList = Arrays.asList(
            .setRules(RBAC.newBuilder().setAction(Action.LOG)
    Attributes attr = Attributes.newBuilder()

    FILTER_PROVIDER.newInstance(name).buildServerInterceptor(RbacConfig.create(authconfig), null)
            OrMatcher.create(DestinationPortMatcher.create(99999)),

               Permission.newBuilder().setRequestedServerName(STRING_MATCHER).build()).build());
 *     http://www.apache.org/licenses/LICENSE-2.0
            .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress("1::", 20))
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthDecision;
      ruleBuilder.putPolicies("list-policy", policy1);

    List<Permission> permissionList = Arrays.asList(
public class RbacFilterTest {
    ServerCall<Void,Void> serverCall = mock(ServerCall.class);
    }
            .addAllPrincipals(principalList).build())
    MetadataMatcher metadataMatcher = MetadataMatcher.newBuilder().build();
    assertThat(result.config).isInstanceOf(RbacConfig.class);
    assertThat(FILTER_PROVIDER.isServerFilter()).isTrue();
            .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InetSocketAddress("10.10.10.0", 1))
            GrpcAuthorizationEngine.Action.ALLOW);
    assertThat(captor.getValue().getDescription()).isEqualTo("Access Denied");
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    ConfigOrError<?> result = parse(permissionList, principalList);
  private ConfigOrError<RbacConfig> parseRaw(List<Permission> permissionList,
 * you may not use this file except in compliance with the License.
    List<Permission> permissionList = Arrays.asList(
  private static final RbacFilter.Provider FILTER_PROVIDER = new RbacFilter.Provider();
    ServerCallHandler<Void, Void> mockHandler = mock(ServerCallHandler.class);
import java.util.Collections;
import java.util.Arrays;
            .setPrefixLen(UInt32Value.of(24)).build();
  @Test

    PathMatcher pathMatcher = PathMatcher.newBuilder().setPath(STRING_MATCHER).build();
        .setName(":scheme").setExactMatch("win").build();
            new GrpcAuthorizationEngine(result.config.authConfig());
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthConfig;
import io.grpc.ServerCall;
            .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
  }
    if (listsFirst) {
                            Policy.newBuilder().setCondition(Expr.newBuilder().build()).build())

            Principal.newBuilder().setAuthenticated(Authenticated.newBuilder()
import io.grpc.ServerCallHandler;
        .build();
    metadata.put(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER), value);
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
    ServerInterceptor interceptor =
import javax.net.ssl.SSLSession;
    assertThat(result.config).isEqualTo(RbacConfig.create(null));
    AuthConfig authconfig = AuthConfig.create(Collections.singletonList(policyMatcher),
import java.net.InetSocketAddress;
                permissionList, principalList)).build();
    HeaderMatcher headerMatcher = HeaderMatcher.newBuilder()
    return FILTER_PROVIDER.parseFilterConfig(proto);
    @SuppressWarnings("deprecation")
                    .putPolicies("policy-name", Policy.newBuilder().build()).build()).build();
import com.google.protobuf.Message;

    List<Permission> permissionList = Arrays.asList(
    when(serverCall.getAttributes()).thenReturn(attributes);
  @SuppressWarnings({"unchecked", "deprecation"})
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            GrpcAuthorizationEngine.Action.ALLOW);
import io.envoyproxy.envoy.config.rbac.v3.RBAC.Action;
import io.envoyproxy.envoy.config.rbac.v3.Principal.Authenticated;
/** Tests for {@link RbacFilter}. */
            CidrRange.newBuilder().setAddressPrefix("10.10.10.0")

    assertThat(decision.decision()).isEqualTo(GrpcAuthorizationEngine.Action.ALLOW);
  @SuppressWarnings("unchecked")
import io.grpc.MethodDescriptor.MethodType;
    result = parse(permissionList, principalList);
  public void handleException() {
            Permission.newBuilder().setUrlPath(pathMatcher).build());
            Principal.newBuilder().setUrlPath(pathMatcher).build());
  }
        .setName("grpc--feature").setExactMatch("win").build();
import io.grpc.Status;
    ConfigOrError<? extends FilterConfig> result = parse(permissionList, principalList);
                    permissionMetadata).build()).build());
    assertThat(result.errorDetail).isNotNull();
import static com.google.common.truth.Truth.assertThat;
    ConfigOrError<RbacConfig> ascFirst = FILTER_PROVIDER.parseFilterConfig(Any.pack(rawProto));


    ServerCall<Void,Void> serverCall = mock(ServerCall.class);
    List<Permission> permissionList = Arrays.asList(
            new GrpcAuthorizationEngine(result.config.authConfig());
    for (Integer id : ids) {
    ConfigOrError<RbacConfig> result = FILTER_PROVIDER.parseFilterConfig(Any.pack(rawProto));
          StringMatcher.newBuilder().setExact("/" + PATH).setIgnoreCase(true).build();
            .setType(MethodType.BIDI_STREAMING)
  public void filterType_serverOnly() {
    verify(mockHandler, never()).startCall(eq(mockServerCall), any(Metadata.class));
import com.google.protobuf.UInt32Value;
    Message rawProto = io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
import io.envoyproxy.envoy.config.rbac.v3.Policy;
      List<Permission> permissionList, List<Principal> principalList) {
            Arrays.<List<?>>asList(Arrays.asList(2, "/" + PATH)));
  }
  }
  public void testAuthorizationInterceptor() {
                    .addRules(Permission.newBuilder().setDestinationPort(9090).build()).build()
    verify(mockHandler).startCall(eq(mockServerCall), any(Metadata.class));
            OrMatcher.create(AlwaysTrueMatcher.INSTANCE));
            Permission.newBuilder().setHeader(headerMatcher).build());
                    .addRules(Permission.newBuilder().setDestinationIp(cidrRange).build())

                .setPrefixLen(UInt32Value.of(24)).build()
    FILTER_PROVIDER.newInstance(name).buildServerInterceptor(RbacConfig.create(authconfig), null)
    List<Principal> principalList = Arrays.asList(
    if (!listsFirst) {
    RbacConfig override = FILTER_PROVIDER.parseFilterConfigOverride(Any.pack(rbacPerRoute)).config;
    GrpcAuthorizationEngine engine =
 *
import com.google.api.expr.v1alpha1.Expr;
    assertThat(decision.decision()).isEqualTo(GrpcAuthorizationEngine.Action.DENY);
