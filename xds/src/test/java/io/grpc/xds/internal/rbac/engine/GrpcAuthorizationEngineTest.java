    GrpcAuthorizationEngine.RequestedServerNameMatcher requestedServerNameMatcher =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void matchersEqualHashcode() throws Exception {
            OrMatcher.create(AlwaysTrueMatcher.INSTANCE), principal);
    engine = new GrpcAuthorizationEngine(
    when(serverCall.getAttributes()).thenReturn(attributes);
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthenticatedMatcher;

  @Test
    OrMatcher principal = OrMatcher.create(headerMatcher);

    when(mockCert.getSubjectX500Principal()).thenReturn(new X500Principal(""));
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
  @Before
  public final MockitoRule mocks = MockitoJUnit.rule();
import io.grpc.Grpc;
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
    decision = engine.evaluate(HEADER, serverCall);
    when(sslSession.getPeerCertificates()).thenReturn(certs);
    SourceIpMatcher sourceIpMatcher1 = SourceIpMatcher.create(
    policyMatcher = PolicyMatcher.create(POLICY_NAME,
import java.security.cert.X509Certificate;
    PathMatcher pathMatcher = PathMatcher.create(STRING_MATCHER);
  public void headerMatcher_pathHeader() {
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
import org.junit.Before;
    headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.DENY);
    OrMatcher permission = OrMatcher.create(pathMatcher, headerMatcher, destinationIpMatcher,
    Attributes attributes = Attributes.newBuilder()
    X509Certificate mockCert = mock(X509Certificate.class);
        Matchers.HeaderMatcher.forExactValue("foo", "bar", true));
package io.grpc.xds.internal.rbac.engine;
 * you may not use this file except in compliance with the License.
    X509Certificate[] certs = {TestUtils.loadX509Cert("server1.pem")};
  public void setUp() throws Exception {
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthDecision;
  public void headerMatcher_hardcodePostMethod() {
    AuthDecision decision = engine.evaluate(HEADER, serverCall);
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(
            .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InetSocketAddress(IP_ADDR2, PORT))
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.PolicyMatcher;

        .forExactValue(HEADER_KEY, HEADER_VALUE + 1, false));
    engine = new GrpcAuthorizationEngine(AuthConfig.create(Collections.singletonList(policyMatcher),
 *
    assertThat(decision.decision()).isEqualTo(Action.DENY);
  }
  }
    CidrMatcher ip1 = CidrMatcher.create(InetAddress.getByName(IP_ADDR1), 24);
 * See the License for the specific language governing permissions and
    Metadata metadata = new Metadata();
    assertThat(decision.matchingPolicyName()).isEqualTo(null);
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
    HEADER.put(Metadata.Key.of(HEADER_KEY, Metadata.ASCII_STRING_MARSHALLER), HEADER_VALUE);
  public void ipMatcher() throws Exception {
import org.mockito.junit.MockitoJUnit;
    assertThat(decision.decision()).isEqualTo(Action.DENY);
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
    // match any authenticated connection if StringMatcher not set in AuthenticatedMatcher
  @Test
    decision = engine.evaluate(HEADER, serverCall);
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.OrMatcher;
  }
    OrMatcher permission = OrMatcher.create(
    InvertMatcher invertMatcher = InvertMatcher.create(portRangeMatcher);
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.DENY));
            .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
  @Test
import org.junit.runner.RunWith;
    OrMatcher principal = OrMatcher.create(sourceIpMatcher);
    OrMatcher principal = OrMatcher.create(headerMatcher);
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
            .build();
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthConfig;
}
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
import static org.mockito.Mockito.when;
        InvertMatcher.create(DestinationPortMatcher.create(PORT + 1)));
import org.junit.Test;
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.Action;
        InvertMatcher.create(DestinationPortMatcher.create(PORT + 1)));
    policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
        destinationPortMatcher2, invertMatcher2, requestedServerNameMatcher2);
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.DENY);

        .build();
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(

    decision = engine.evaluate(HEADER, serverCall);

import javax.net.ssl.SSLSession;
            .setFullMethodName(PATH)
import java.net.InetSocketAddress;
    OrMatcher permission = OrMatcher.create(AlwaysTrueMatcher.INSTANCE);
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AuthHeaderMatcher;

import java.util.List;
        .forExactValue(":path", "/" + PATH, false));
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
import static java.nio.charset.StandardCharsets.US_ASCII;

        Arrays.asList(6, "*.test.google.fr")));
        Arrays.asList(10, "*.test.google.fr")));
        CidrMatcher.create(InetAddress.getByName(IP_ADDR1), 24));
 * limitations under the License.

    permission = OrMatcher.create(destIpMatcher, pathMatcher);
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
        AndMatcher.create(sourceIpMatcher1, AlwaysTrueMatcher.INSTANCE));
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.DestinationPortMatcher;
    decision = engine.evaluate(HEADER, serverCall);
  }
  private ServerCall<Void,Void> serverCall;
    when(sslSession.getPeerCertificates()).thenReturn(certs);
import javax.net.ssl.SSLPeerUnverifiedException;
    AuthDecision decision = engine.evaluate(HEADER, serverCall);
    PathMatcher pathMatcher = PathMatcher.create(STRING_MATCHER);
    assertThat(decision.matchingPolicyName()).isEqualTo(null);
    Attributes attributes = Attributes.newBuilder()
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
    AuthDecision decision = engine.evaluate(HEADER, serverCall);
    AuthDecision decision = engine.evaluate(HEADER, serverCall);
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.xds.internal.Matchers.StringMatcher;
  }
    engine = new GrpcAuthorizationEngine(
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InetSocketAddress(IP_ADDR2, PORT))
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
    metadata.put(Metadata.Key.of(HEADER_KEY + Metadata.BINARY_HEADER_SUFFIX,
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(
    when(serverCall.getMethodDescriptor()).thenReturn(method().build());
        .forExactValue(":method", "POST", false));

        CidrMatcher.create(InetAddress.getByName(IP_ADDR1), 24));
    OrMatcher permission = OrMatcher.create(
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.DestinationIpMatcher;
        Arrays.asList(2, "*.test.google.fr")));
  @Test
    AuthDecision decision = engine.evaluate(HEADER, serverCall);
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(
    DestinationIpMatcher destinationIpMatcher2 = DestinationIpMatcher.create(
import java.net.InetAddress;
  @Rule
import org.mockito.junit.MockitoRule;
        StringMatcher.forContains("TEST.google.fr"));
    when(serverCall.getAttributes()).thenReturn(attributes);
    OrMatcher principal = OrMatcher.create(AndMatcher.create(authMatcher, pathMatcher));
    decision = engine.evaluate(HEADER, serverCall);

        Matchers.HeaderMatcher.forExactValue("foo", "bar", true));
  @Mock
 *     http://www.apache.org/licenses/LICENSE-2.0
            Arrays.<List<?>>asList(Arrays.asList(6, "random")));

    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.ALLOW);
  private static final String HEADER_KEY = "header-key";
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AndMatcher;
        .forExactValue(HEADER_KEY, HEADER_VALUE, false));
        .set(Grpc.TRANSPORT_ATTR_SSL_SESSION, sslSession)

 * Unless required by applicable law or agreed to in writing, software
    decision = engine.evaluate(HEADER, serverCall);

  }
  private static final String POLICY_NAME = "policy-name";
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
 */
            AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
    PathMatcher pathMatcher2 = PathMatcher.create(STRING_MATCHER);
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, null)
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.ALLOW);
public class GrpcAuthorizationEngineTest {
        Arrays.asList(2, "*.test.google.fr"), Arrays.asList(6, "google.com"),
    AuthConfig config2 = AuthConfig.create(Collections.singletonList(policyMatcher2), Action.ALLOW);
import io.grpc.Metadata;
        StringMatcher.forExact("*.test.google.fr", false));
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
    OrMatcher permission2 = OrMatcher.create(pathMatcher2, headerMatcher2, destinationIpMatcher2,
  private static final String IP_ADDR1 = "10.10.10.0";
import io.grpc.MethodDescriptor;
        .forExactValue("Host", "google.com", false));
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
    OrMatcher principal = OrMatcher.create(pathMatcher);

    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
    AuthenticatedMatcher authMatcher = AuthenticatedMatcher.create(
    GrpcAuthorizationEngine.RequestedServerNameMatcher requestedServerNameMatcher2 =
    OrMatcher permission = OrMatcher.create(
    PolicyMatcher policyMatcher2 = PolicyMatcher.create(POLICY_NAME + "-2", permission, principal);
        Arrays.asList(6, "*.test.google.fr")));

  public void pathMatcher() {
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.DENY);
    principal = OrMatcher.create(headerMatcher, authMatcher);

    assertThat(decision.decision()).isEqualTo(Action.DENY);
    when(serverCall.getAttributes()).thenReturn(attributes);
        InvertMatcher.create(DestinationPortMatcher.create(PORT + 1))));
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(
    assertThat(decision.matchingPolicyName()).isEqualTo(null);
    OrMatcher permission = OrMatcher.create(
    assertThat(decision.decision()).isEqualTo(Action.DENY);
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.ALLOW);
    InvertMatcher invertMatcher2 = InvertMatcher.create(portRangeMatcher2);
            AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(

    AuthenticatedMatcher authMatcher = AuthenticatedMatcher.create(
        GrpcAuthorizationEngine.DestinationPortRangeMatcher.create(PORT, PORT + 1);
    PolicyMatcher policyMatcher1 = PolicyMatcher.create(POLICY_NAME, permission, principal);
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
    headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher

    OrMatcher permission = OrMatcher.create(authMatcher);
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
 * distributed under the License is distributed on an "AS IS" BASIS,
            BaseEncoding.base64().omitPadding().encode(HEADER_VALUE.getBytes(US_ASCII)), false));
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.DENY);
  }
        Arrays.asList(6, "*.test.google.fr"), Arrays.asList(2, "google.com")));
    Metadata metadata = new Metadata();
import java.util.Collections;
  }
        GrpcAuthorizationEngine.RequestedServerNameMatcher.create(STRING_MATCHER);
import io.grpc.ServerCall;
import io.grpc.testing.TestMethodDescriptors;
  }
import java.util.Arrays;
        Arrays.asList(2, "google.com"), Arrays.asList(6, "*.test.google.fr")));
        .build();
  @Test

  public void headerMatcher_binaryHeader() {
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.ALLOW);
            .forExactValue(HEADER_KEY + Metadata.BINARY_HEADER_SUFFIX, HEADER_VALUE, false));
  private SSLSession sslSession;
  @Test
import io.grpc.xds.internal.Matchers;
  private static final Metadata HEADER = metadata(HEADER_KEY, HEADER_VALUE);
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
    DestinationPortMatcher destinationPortMatcher = DestinationPortMatcher.create(PORT);
  private static final StringMatcher STRING_MATCHER = StringMatcher.forExact("/" + PATH, false);
    when(mockCert.getSubjectAlternativeNames()).thenReturn(
 * You may obtain a copy of the License at
    assertThat(config1.hashCode()).isEqualTo(config2.hashCode());
    OrMatcher principal = OrMatcher.create(headerMatcher);
  }
    doThrow(new SSLPeerUnverifiedException("bad")).when(sslSession).getPeerCertificates();
            OrMatcher.create(AlwaysTrueMatcher.INSTANCE), principal);
    PolicyMatcher policyMatcher1 = PolicyMatcher.create("match", permission, principal);
        Arrays.asList(2, "*.test.google.fr"), Arrays.asList(6, "google.com")));
    authMatcher = AuthenticatedMatcher.create(
 *
  }
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress(IP_ADDR1, 2))
  @Test
import com.google.common.io.BaseEncoding;
    OrMatcher principal2 = OrMatcher.create(authenticatedMatcher2,
        AndMatcher.create(sourceIpMatcher2, AlwaysTrueMatcher.INSTANCE));
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
        GrpcAuthorizationEngine.RequestedServerNameMatcher.create(STRING_MATCHER);
    PathMatcher pathMatcher = PathMatcher.create(STRING_MATCHER);
  private static final int PORT = 100;
    PolicyMatcher policyMatcher2 = PolicyMatcher.create("match", permission2, principal2);
        Metadata.BINARY_BYTE_MARSHALLER), HEADER_VALUE.getBytes(US_ASCII));
        GrpcAuthorizationEngine.DestinationPortRangeMatcher.create(PORT, PORT + 1);
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.ALLOW);
  private static final String IP_ADDR2 = "68.36.0.19";

    assertThat(config1).isEqualTo(config2);
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
import javax.security.auth.x500.X500Principal;
    AuthDecision decision = engine.evaluate(HEADER, serverCall);
  public void headerMatcher() {

  public void headerMatcher_aliasAuthorityAndHost() {
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
    principal = OrMatcher.create(headerMatcher);
    assertThat(decision.decision()).isEqualTo(Action.DENY);
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
  private MethodDescriptor.Builder<Void, Void> method() {
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.PathMatcher;
    OrMatcher principal = OrMatcher.create(headerMatcher);
            .setResponseMarshaller(TestMethodDescriptors.voidMarshaller());
    AuthenticatedMatcher authenticatedMatcher = AuthenticatedMatcher.create(STRING_MATCHER);
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
import io.grpc.MethodDescriptor.MethodType;
import com.google.common.collect.ImmutableList;
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress(IP_ADDR1, PORT))
    when(sslSession.getPeerCertificates()).thenReturn(new X509Certificate[]{mockCert});
    attributes = Attributes.newBuilder()

    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
            .setType(MethodType.BIDI_STREAMING)
    AuthConfig config1 = AuthConfig.create(Collections.singletonList(policyMatcher1), Action.ALLOW);
    decision = engine.evaluate(HEADER, serverCall);
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
  @Test
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
    assertThat(decision.decision()).isEqualTo(Action.DENY);
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);


        InvertMatcher.create(DestinationPortMatcher.create(PORT + 1)));
        destinationPortMatcher, invertMatcher, requestedServerNameMatcher);
    AuthenticatedMatcher authenticatedMatcher2 = AuthenticatedMatcher.create(STRING_MATCHER);
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
    metadata.put(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER), value);
    OrMatcher principal = OrMatcher.create(pathMatcher);
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
            .forExactValue(HEADER_KEY, HEADER_VALUE + "," + HEADER_VALUE, false));
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.ALLOW);
import org.mockito.Mock;
        InvertMatcher.create(DestinationPortMatcher.create(PORT + 1)));
    GrpcAuthorizationEngine.DestinationPortRangeMatcher portRangeMatcher =
    OrMatcher permission = OrMatcher.create(
    assertThat(decision.matchingPolicyName()).isEqualTo(null);
    GrpcAuthorizationEngine.DestinationPortRangeMatcher portRangeMatcher2 =

/*
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.AlwaysTrueMatcher;
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
  private static Metadata metadata(String key, String value) {
    X509Certificate[] certs = {TestUtils.loadX509Cert("badserver.pem")};

    AuthHeaderMatcher headerMatcher2 = AuthHeaderMatcher.create(
    PathMatcher pathMatcher = PathMatcher.create(STRING_MATCHER);
 *
    when(serverCall.getAttributes()).thenReturn(attributes);
import static org.mockito.Mockito.doThrow;
  private static final String PATH = "/auth/engine";
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
import static org.mockito.Mockito.mock;
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.DENY));
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InetSocketAddress(IP_ADDR2, PORT))
        AuthConfig.create(ImmutableList.of(policyMatcher1, policyMatcher2), Action.DENY));
import io.grpc.Attributes;
  }
    assertThat(decision.decision()).isEqualTo(Action.DENY);
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.SourceIpMatcher;
  @Mock
  }
    SourceIpMatcher sourceIpMatcher = SourceIpMatcher.create(ip2);
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
            .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress(IP_ADDR1, PORT))
  public void multiplePolicies() throws Exception {
import org.junit.runners.JUnit4;

  @Test
    DestinationIpMatcher destinationIpMatcher = DestinationIpMatcher.create(

    return metadata;
import static com.google.common.truth.Truth.assertThat;
    DestinationPortMatcher portMatcher = DestinationPortMatcher.create(PORT);
        StringMatcher.forSuffix("TEST.google.fr", true));
    return MethodDescriptor.<Void,Void>newBuilder()
    assertThat(decision.matchingPolicyName()).isEqualTo(null);
        .forExactValue(HEADER_KEY + Metadata.BINARY_HEADER_SUFFIX,
    PolicyMatcher policyMatcher = PolicyMatcher.create(POLICY_NAME, permission, principal);
import io.grpc.xds.internal.rbac.engine.GrpcAuthorizationEngine.InvertMatcher;

  public void authenticatedMatcher() throws Exception {
            Action.ALLOW));
@RunWith(JUnit4.class)
 * Copyright 2021 The gRPC Authors

import org.junit.Rule;
    engine = new GrpcAuthorizationEngine(
    Attributes attributes = Attributes.newBuilder()
        InvertMatcher.create(DestinationPortMatcher.create(PORT + 1)));

        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
    principal = OrMatcher.create(headerMatcher);
    when(serverCall.getAuthority()).thenReturn("google.com");

    CidrMatcher ip2 = CidrMatcher.create(InetAddress.getByName(IP_ADDR2), 24);
    DestinationPortMatcher destinationPortMatcher2 = DestinationPortMatcher.create(PORT);
    AuthDecision decision = engine.evaluate(metadata, serverCall);
    CidrMatcher ip1 = CidrMatcher.create(InetAddress.getByName(IP_ADDR1), 24);
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
        CidrMatcher.create(InetAddress.getByName(IP_ADDR1), 24));
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
    DestinationIpMatcher destIpMatcher = DestinationIpMatcher.create(ip1);
    assertThat(decision.matchingPolicyName()).isEqualTo(POLICY_NAME);
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InetSocketAddress("1.1.1.1", PORT))
    OrMatcher principal = OrMatcher.create(headerMatcher);
    DestinationIpMatcher destIpMatcher = DestinationIpMatcher.create(ip1);
        .build();
  private static final String HEADER_VALUE = "header-val";
    policyMatcher = PolicyMatcher.create(POLICY_NAME,
  @Test
    assertThat(engine.evaluate(HEADER, serverCall).decision()).isEqualTo(Action.DENY);
    OrMatcher permission = OrMatcher.create(AndMatcher.create(pathMatcher,
        AuthConfig.create(Collections.singletonList(policyMatcher), Action.ALLOW));
    assertThat(decision.decision()).isEqualTo(Action.ALLOW);
    // not match any unauthenticated connection
    GrpcAuthorizationEngine engine = new GrpcAuthorizationEngine(
import io.grpc.xds.internal.Matchers.CidrMatcher;
    permission = OrMatcher.create(AuthenticatedMatcher.create(null));
import io.grpc.internal.testing.TestUtils;
    AuthHeaderMatcher headerMatcher = AuthHeaderMatcher.create(Matchers.HeaderMatcher
        CidrMatcher.create(InetAddress.getByName(IP_ADDR1), 24));
    OrMatcher permission = OrMatcher.create(AndMatcher.create(portMatcher, destIpMatcher));
    OrMatcher principal = OrMatcher.create(authenticatedMatcher,
    when(mockCert.getSubjectAlternativeNames()).thenReturn(Arrays.<List<?>>asList(
    AuthDecision decision = engine.evaluate(new Metadata(), serverCall);
    SourceIpMatcher sourceIpMatcher2 = SourceIpMatcher.create(
