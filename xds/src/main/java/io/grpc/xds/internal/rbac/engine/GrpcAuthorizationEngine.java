

    @Override
    /**
  /** Negate matcher.*/
}
    }
  public abstract static class RequestedServerNameMatcher implements Matcher {
      if (policyMatcher.matches(args)) {
    }
      if (delegate() == null) {
      return delegate().matches(args.getDestinationIp());
      return new AutoValue_GrpcAuthorizationEngine_AuthHeaderMatcher(delegate);
  }
import com.google.common.io.BaseEncoding;
    static AuthDecision create(Action decisionType, @Nullable String matchingPolicy) {
    @Override
        if (m.matches(args)) {
   *
      }
      return addr == null ? null : ((InetSocketAddress) addr).getAddress();
      if (sslSession == null) {
   * Implements a top level {@link Matcher} for a single RBAC policy configuration per envoy
    public abstract int start();
    public static AuthConfig create(List<PolicyMatcher> policies, Action action) {
      return "/" + serverCall.getMethodDescriptor().getFullMethodName();
    }

      checkNotNull(matchers, "matchers");
        Collection<List<?>> names = cert.getSubjectAlternativeNames();

import java.util.ArrayList;
import java.net.SocketAddress;



      if (":method".equals(headerName)) {
    }
    public boolean matches(EvaluateArgs args) {
import java.util.Collections;
      }
  public abstract static class AlwaysTrueMatcher implements Matcher {
      return new AutoValue_GrpcAuthorizationEngine_DestinationIpMatcher(delegate);
      return false;
import java.util.logging.Level;
  @AutoValue
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.

    private static final int URI_SAN = 6;


    public abstract String name();
    }
    public boolean matches(EvaluateArgs args) {
   * identifier based on the authorization engine evaluation. */
 */
  private static final Logger log = Logger.getLogger(GrpcAuthorizationEngine.class.getName());
 * limitations under the License.
    @Override
  }
     * */
  @AutoValue
    public abstract OrMatcher principals();
    /** Matches when all of the matchers match. */
    @Nullable
    }
        if (delegate().matches(name)) {

      SSLSession sslSession = serverCall.getAttributes().get(Grpc.TRANSPORT_ATTR_SSL_SESSION);

      }
        }

import java.util.Collection;
  }

    }
      }
          return true;
        return null;
      return new AutoValue_GrpcAuthorizationEngine_OrMatcher(ImmutableList.copyOf(matchers));


      return new AutoValue_GrpcAuthorizationEngine_PolicyMatcher(name, permissions, principals);
    public static OrMatcher create(Matcher...matchers) {
   * protocol:
  }
      return new AutoValue_GrpcAuthorizationEngine_AuthConfig(
    return AuthDecision.create(decisionType, firstMatch);

      return addr == null ? -1 : ((InetSocketAddress) addr).getPort();


    ALLOW,
      return port() == args.getDestinationPort();
 * will be returned. If not matched at all, the opposite action type is returned as a result.

  public abstract static class PolicyMatcher implements Matcher {
          key = Metadata.Key.of(headerName, Metadata.BINARY_BYTE_MARSHALLER);



public final class GrpcAuthorizationEngine {
  public abstract static class InvertMatcher implements Matcher {
      } catch (SSLPeerUnverifiedException | CertificateParsingException ex) {
  @AutoValue
  public abstract static class DestinationPortMatcher implements Matcher {
import io.grpc.Metadata;


    public abstract Matchers.HeaderMatcher delegate();
      if (principalNames == null) {
  /**

        return "POST";
    @Nullable

        if (values == null) {
      return true;

      return delegate().matches(args.getSourceIp());

    // https://github.com/envoyproxy/envoy/blob/63619d578e1abe0c1725ea28ba02f361466662e1/api/envoy/config/rbac/v3/rbac.proto#L238-L240
   * considered not match until we stop ignoring them.
    public static DestinationPortRangeMatcher create(int start, int end) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @AutoValue
      return deserializeHeader(headerName);
  /** Always true matcher.*/
 *
  private static final class EvaluateArgs {
  }
      }
      return OrMatcher.create(Arrays.asList(matchers));
    @Override
  @AutoValue
    checkNotNull(serverCall, "serverCall");
      checkNotNull(matchers, "matchers");
      }
    private Collection<String> getPrincipalNames() {
    }
    @Override
          if (!principalNames.isEmpty()) {
      } catch (IllegalArgumentException e) {
    public abstract ImmutableList<? extends Matcher> anyMatch();
      }
        return serverCall.getAuthority();
        try {
    }
    public boolean matches(EvaluateArgs args) {
  }
  @AutoValue
    }
        checkNotNull(matcher, "matcher");
    public boolean matches(EvaluateArgs args) {

  @AutoValue
        }
        Certificate[] certs = sslSession.getPeerCertificates();
import com.google.common.base.Joiner;
        }
 */
        }
        firstMatch = policyMatcher.name();
    }
    public abstract Matchers.StringMatcher delegate();
    public abstract Matchers.StringMatcher delegate();
    }
            return Collections.unmodifiableCollection(principalNames);
      }
     * https://github.com/envoyproxy/envoy/blob/3975bf5dadb43421907bbc52df57c0e8539c9a06/api/envoy/config/rbac/v3/rbac.proto#L253
        log.log(Level.FINE, "Unexpected getPrincipalNames error.", ex);
  /**
    public static DestinationIpMatcher create(Matchers.CidrMatcher delegate) {
    }
    public abstract Matcher toInvertMatcher();
/**

      }
          return Collections.singleton("");
    /** Matches when any of the matcher matches. */
          for (List<?> name : names) {
    @Override
    @Nullable
    private InetAddress getSourceIp() {
      return permissions().matches(args) && principals().matches(args);
    @Nullable
    public static SourceIpMatcher create(Matchers.CidrMatcher delegate) {
    public static AlwaysTrueMatcher INSTANCE =
    public abstract int port();
      return new AutoValue_GrpcAuthorizationEngine_PathMatcher(delegate);
        key = Metadata.Key.of(headerName, Metadata.ASCII_STRING_MARSHALLER);
          return true;
    }
      return new AutoValue_GrpcAuthorizationEngine_DestinationPortMatcher(port);
     * Returns empty string collection if no valid certificate and no
        if (certs == null || certs.length < 1) {
        Iterable<byte[]> values = metadata.getAll(key);
      }
  public abstract static class SourceIpMatcher implements Matcher {
    public static AuthenticatedMatcher create(@Nullable Matchers.StringMatcher delegate) {
  }
    public abstract Action action();
    public boolean matches(EvaluateArgs args) {
   * <p>Currently we only support matching some of the request fields. Those unsupported fields are
        }
  public AuthDecision evaluate(Metadata metadata, ServerCall<?,?> serverCall) {

 * See the License for the specific language governing permissions and
    /** Start of the range is inclusive. End of the range is exclusive.*/
import io.grpc.Grpc;

    }

        Metadata.Key<byte[]> key;
    public abstract Matchers.StringMatcher delegate();


  public enum Action {
  @AutoValue
import javax.net.ssl.SSLPeerUnverifiedException;
 * You may obtain a copy of the License at
        break;
              principalNames.add((String) name.get(1));
    public abstract Action decision();

import java.net.InetAddress;

        return Joiner.on(",").join(encoded);
            if (URI_SAN == (Integer) name.get(0)) {
    private InetAddress getDestinationIp() {
    }
    @Override
  @AutoValue
              principalNames.add((String) name.get(1));
      return delegate().matches(args.getHeader(delegate().name()));
    private String getHeader(String headerName) {

    }
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
  @AutoValue
      }
      }

        }
import com.google.auto.value.AutoValue;
      return new AutoValue_GrpcAuthorizationEngine_AuthenticatedMatcher(delegate);
      }

    }
    public boolean matches(EvaluateArgs args) {
    public abstract String matchingPolicyName();
        return null;
    public static AndMatcher create(List<? extends Matcher> matchers) {

        if (names != null) {
    public boolean matches(EvaluateArgs args) {
      try {
  }
  /** Instantiated with envoy policyMatcher configuration. */

    private int getDestinationPort() {
    checkNotNull(metadata, "metadata");
      if ("te".equals(headerName)) {
    public boolean matches(EvaluateArgs args) {
      return new AutoValue_GrpcAuthorizationEngine_RequestedServerNameMatcher(delegate);
  @AutoValue
import java.security.cert.CertificateParsingException;
  }
        return Collections.singleton(cert.getSubjectX500Principal().getName());
    }

  @AutoValue
      if ("host".equals(headerName)) {

import com.google.common.collect.ImmutableList;
      }
    if (Action.DENY.equals(authConfig.action()) == (firstMatch == null)) {
            if (DNS_SAN == (Integer) name.get(0)) {
    }
          return Collections.singleton("");
import io.grpc.xds.internal.Matchers;
          return null;
     * Returns null for unauthenticated connection.

 * <p>One GrpcAuthorizationEngine is initialized with one action type and a list of policies.
  private final AuthConfig authConfig;
    public static DestinationPortMatcher create(int port) {
 *
        } catch (IllegalArgumentException e) {
  @AutoValue
    }
import java.security.cert.X509Certificate;
 * Licensed under the Apache License, Version 2.0 (the "License");

      SocketAddress addr = serverCall.getAttributes().get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR);

/*

  public abstract static class DestinationIpMatcher implements Matcher {
  }
  }
    }

        if (cert.getSubjectX500Principal() == null
    public static AuthHeaderMatcher create(Matchers.HeaderMatcher delegate) {
    DENY,
          for (List<?> name : names) {
  }
        return false;
      return new AutoValue_GrpcAuthorizationEngine_AndMatcher(ImmutableList.copyOf(matchers));
    boolean matches(EvaluateArgs args);
    }
      return new AutoValue_GrpcAuthorizationEngine_DestinationPortRangeMatcher(start, end);
    /**
      }
    public abstract Matchers.CidrMatcher delegate();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return true;
  }
          return Collections.singleton("");
      SocketAddress addr = serverCall.getAttributes().get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR);
    EvaluateArgs args = new EvaluateArgs(metadata, serverCall);
    public boolean matches(EvaluateArgs args) {
    public static RequestedServerNameMatcher create(Matchers.StringMatcher delegate) {
  @AutoValue
import java.util.logging.Logger;
      return new AutoValue_GrpcAuthorizationEngine_InvertMatcher(matcher);
    }
  @AutoValue
    private String deserializeHeader(String headerName) {
      return new AutoValue_GrpcAuthorizationEngine_AuthDecision(decisionType, matchingPolicy);
    public boolean matches(EvaluateArgs args) {
    }
    private EvaluateArgs(Metadata metadata, ServerCall<?,?> serverCall) {
  public GrpcAuthorizationEngine(AuthConfig authConfig) {
          }
import java.util.Arrays;
            || cert.getSubjectX500Principal().getName() == null) {
    }
        checkNotNull(matcher, "matcher");

 * https://www.envoyproxy.io/docs/envoy/latest/api-v3/config/rbac/v3/rbac.proto
        }
 * Implementation of gRPC server access control based on envoy RBAC protocol:
     */
  }
  }
   * https://www.envoyproxy.io/docs/envoy/latest/api-v3/config/rbac/v3/rbac.proto#config-rbac-v3-policy.
import java.util.Locale;
    public static InvertMatcher create(Matcher matcher) {
     * https://github.com/envoyproxy/envoy/blob/0fae6970ddaf93f024908ba304bbd2b34e997a51/envoy/ssl/connection.h#L70
    }
      for (String name : principalNames) {
    }
      return AndMatcher.create(Arrays.asList(matchers));
    public abstract ImmutableList<? extends Matcher> allMatch();
import java.net.InetSocketAddress;
      this.serverCall = serverCall;
   */
        }
import java.security.cert.Certificate;
    }
    private static final int DNS_SAN = 2;
    public boolean matches(EvaluateArgs args) {
    /** Constructs a matcher for one RBAC policy. */
  }
    public boolean matches(EvaluateArgs args) {
          encoded.add(BaseEncoding.base64().omitPadding().encode(v));
     * principal names we are interested in.
            }
      return  port >= start() && port < end();
    }
    public abstract Matchers.CidrMatcher delegate();
          return false;
 *
      return false;
          }
      log.log(Level.FINER, "Matching principal names: {0}", new Object[]{principalNames});
        return getPath();
        return Collections.singleton("");
    for (PolicyMatcher policyMatcher : authConfig.policies()) {
      for (Matcher m : anyMatch()) {
    @Override
    @Override
    public abstract OrMatcher permissions();
      int port = args.getDestinationPort();
    @Override
 * Policies are examined sequentially in order in an any match fashion, and the first matched policy
    String firstMatch = null;
      SocketAddress addr = serverCall.getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
    public abstract int end();
      return values == null ? null : Joiner.on(",").join(values);
     * Passing in null will match all authenticated user, i.e. SSL session is present.
      return "";
    public static AndMatcher create(Matcher...matchers) {
        return true;

          }
  /** Return the auth decision for the request argument against the policies. */

  }
            return Collections.unmodifiableCollection(principalNames);
    @Nullable
    }
package io.grpc.xds.internal.rbac.engine;

  public abstract static class AndMatcher implements Matcher {
  public abstract static class DestinationPortRangeMatcher implements Matcher {
import javax.net.ssl.SSLSession;
import java.util.List;
        if (cert == null) {
   * An authorization decision provides information about the decision type and the policy name
          return null;
  public abstract static class OrMatcher implements Matcher {
          }
        }

    }
  }
      decisionType = Action.ALLOW;
        }
  public abstract static class AuthConfig {
  /** Represents authorization config policy that the engine will evaluate against. */
  public abstract static class AuthHeaderMatcher implements Matcher {

    private String getRequestedServerName() {
    private final Metadata metadata;
      this.metadata = metadata;
      for (Matcher m : allMatch()) {
  }
      // Null means unauthenticated connection.
    }
      return delegate().matches(args.getPath());
  public interface Matcher {

      for (Matcher matcher : matchers) {


        headerName = "host";

      return addr == null ? null : ((InetSocketAddress) addr).getAddress();
    }
      try {
      return !toInvertMatcher().matches(args);
        if (!m.matches(args)) {
      Collection<String> principalNames = args.getPrincipalNames();
        new AutoValue_GrpcAuthorizationEngine_AlwaysTrueMatcher();
      return delegate().matches(args.getRequestedServerName());

  public abstract static class PathMatcher implements Matcher {

        List<String> encoded = new ArrayList<>();
    }
      if (":authority".equals(headerName)) {
  public abstract static class AuthDecision {
    public static PolicyMatcher create(String name, OrMatcher permissions, OrMatcher principals) {
        X509Certificate cert = (X509Certificate)certs[0];
    public static OrMatcher create(List<? extends Matcher> matchers) {

 *
    private final ServerCall<?,?> serverCall;
      return new AutoValue_GrpcAuthorizationEngine_SourceIpMatcher(delegate);
    public abstract ImmutableList<PolicyMatcher> policies();
    @Override
      for (Matcher matcher : matchers) {
          if (!principalNames.isEmpty()) {
        return null;
      if (":path".equals(headerName)) {
            }
    }
    }
      if (headerName.endsWith(Metadata.BINARY_HEADER_SUFFIX)) {
      }
      headerName = headerName.toLowerCase(Locale.ROOT);
          ImmutableList.copyOf(policies), action);
    private String getPath() {
    @Override
 * Copyright 2021 The gRPC Authors
      // Connection is authenticated, so returns match when delegated string matcher is not present.
    public boolean matches(EvaluateArgs args) {
    }
      Metadata.Key<String> key;
    }
import static com.google.common.base.Preconditions.checkNotNull;
    this.authConfig = authConfig;
        List<String> principalNames = new ArrayList<>();
      Iterable<String> values = metadata.getAll(key);


      }
  public abstract static class AuthenticatedMatcher implements Matcher {
    Action decisionType = Action.DENY;
import javax.annotation.Nullable;

import io.grpc.ServerCall;
    @Override
    }
    public static PathMatcher create(Matchers.StringMatcher delegate) {

        for (byte[] v : values) {
