      }
      return new AutoValue_EnvoyServerProtoData_FilterChain(
      return new AutoValue_EnvoyServerProtoData_OutlierDetection(intervalNanos,

            enforcementPercentage, minimumHosts, requestVolume);
    public static DownstreamTlsContext fromEnvoyProtoDownstreamTlsContext(
        @Nullable Integer minimumHosts,
    abstract Integer stdevFactor();
      if (this == o) {
      if (!(o instanceof BaseTlsContext)) {
    @Nullable
    }
      super(commonTlsContext);
      DownstreamTlsContext that = (DownstreamTlsContext) o;
    abstract FailurePercentageEjection failurePercentageEjection();
    abstract Integer enforcementPercentage();
    }
    abstract SuccessRateEjection successRateEjection();
    abstract ImmutableList<Integer> sourcePorts();
        ImmutableList<String> serverNames, String transportProtocol) {

    @Nullable

 * Defines gRPC data types for Envoy protobuf messages used in xDS protocol on the server side,
    }
      return new AutoValue_EnvoyServerProtoData_FailurePercentageEjection(threshold,

      // If success rate enforcement has been turned completely off, don't configure this ejection.
    static Listener create(
    @Nullable
          destinationPort, prefixRanges, applicationProtocols, sourcePrefixRanges,

    abstract FilterChain defaultFilterChain();
    public static UpstreamTlsContext fromEnvoyProtoUpstreamTlsContext(
    EXTERNAL
      return new DownstreamTlsContext(downstreamTlsContext.getCommonTlsContext(),
    abstract ImmutableList<String> serverNames();
        @Nullable String address,

 * distributed under the License is distributed on an "AS IS" BASIS,

package io.grpc.xds;
          ? Durations.toNanos(envoyOutlierDetection.getBaseEjectionTime()) : null;

            ? envoyOutlierDetection.getEnforcingFailurePercentage().getValue() : null;
            ? envoyOutlierDetection.getSuccessRateRequestVolume().getValue() : null;
  abstract static class CidrRange {
    abstract Long maxEjectionTimeNanos();
        successRateEjection = SuccessRateEjection.create(stdevFactor, enforcementPercentage,
        ImmutableList<String> applicationProtocols, ImmutableList<CidrRange> sourcePrefixRanges,
    // Match a connection originating from the same host.
  abstract static class SuccessRateEjection {
      return new AutoValue_EnvoyServerProtoData_CidrRange(
        successRateEjection = null;
  /**
  @AutoValue

          enforcementPercentage, minimumHosts, requestVolume);
    @Override
      }
    public CommonTlsContext getCommonTlsContext() {
    }


    }
      return new UpstreamTlsContext(upstreamTlsContext);
            ? envoyOutlierDetection.getEnforcingSuccessRate().getValue() : null;
  @AutoValue
    // TODO(sanjaypujare): flatten structure by moving FilterChainMatch class members here.
          baseEjectionTimeNanos, maxEjectionTimeNanos, maxEjectionPercentage, successRateEjection,
      return autoHostSni;
    abstract ImmutableList<FilterChain> filterChains();
            downstreamTlsContext) {

          + "\nauto_sni_san_validation=" + autoSniSanValidation
   */
    abstract int destinationPort();
          addressPrefix, prefixLen);
  /**

          downstreamTlsContext == null
    @VisibleForTesting
      if (envoyOutlierDetection.hasEnforcingFailurePercentage()
      return "DownstreamTlsContext{"
    abstract SslContextProviderSupplier sslContextProviderSupplier();
        String name,
    abstract Protocol protocol();

      return new AutoValue_EnvoyServerProtoData_FilterChainMatch(
 *
          + requireClientCertificate
      if (o == null || getClass() != o.getClass()) {

    @Nullable
      return sni;
            ? envoyOutlierDetection.getFailurePercentageMinimumHosts().getValue() : null;
        Integer minimumHosts = envoyOutlierDetection.hasFailurePercentageMinimumHosts()
        @Nullable Integer minimumHosts,
        io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext
    @Nullable



    abstract FilterChainMatch filterChainMatch();
  enum ConnectionSourceType {
      if (!super.equals(o)) {
    // Any connection source matches.

        downstreamTlsContext.hasRequireClientCertificate());
  abstract static class FilterChainMatch {
    public boolean getAutoSniSanValidation() {
      super(upstreamTlsContext.getCommonTlsContext());
      return new AutoValue_EnvoyServerProtoData_SuccessRateEjection(stdevFactor,
    abstract HttpConnectionManager httpConnectionManager();

          defaultFilterChain, protocol);
  }
      Integer maxEjectionPercentage = envoyOutlierDetection.hasMaxEjectionPercent()
    private final boolean requireClientCertificate;

        @Nullable FailurePercentageEjection failurePercentageEjection) {
    }
            ? envoyOutlierDetection.getSuccessRateStdevFactor().getValue() : null;


        return false;
              ? null : new SslContextProviderSupplier(downstreamTlsContext, tlsContextManager);
   * included.
            minimumHosts, requestVolume);
      return Objects.hashCode(commonTlsContext);
    }


    public DownstreamTlsContext(

    }
        io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext

    static OutlierDetection fromEnvoyOutlierDetection(
   *
      return Objects.hash(super.hashCode(), requireClientCertificate);
import com.google.common.annotations.VisibleForTesting;
    }

 *
    public String toString() {


          + "\nauto_host_sni=" + autoHostSni
    }
      }
        @Nullable Long maxEjectionTimeNanos,
      return create(intervalNanos, baseEjectionTimeNanos, maxEjectionTimeNanos,

 * See the License for the specific language governing permissions and
    public int hashCode() {
          && envoyOutlierDetection.getEnforcingSuccessRate().getValue() == 0) {

   * Corresponds to Envoy proto message {@link
      Long baseEjectionTimeNanos = envoyOutlierDetection.hasBaseEjectionTime()
    @Nullable
        return false;

    abstract Integer enforcementPercentage();
 * you may not use this file except in compliance with the License.
    public boolean getAutoHostSni() {
   * io.envoyproxy.envoy.config.cluster.v3.OutlierDetection}. Only the fields supported by gRPC are
          name, filterChainMatch, httpConnectionManager, sslContextProviderSupplier);
    abstract ImmutableList<CidrRange> prefixRanges();
  abstract static class Listener {

   * Corresponds to Envoy proto message
    public int hashCode() {

      BaseTlsContext that = (BaseTlsContext) o;
   * Corresponds to Envoy proto message {@link io.envoyproxy.envoy.config.listener.v3.FilterChain}.
 * similar to how {@link EnvoyProtoData} defines it for the client side.
    private final boolean autoHostSni;
    }

    abstract Integer maxEjectionPercent();

/**
        @Nullable DownstreamTlsContext downstreamTlsContext,
        return true;
          + commonTlsContext
  @AutoValue
    abstract Integer requestVolume();
      this.requireClientCertificate = requireClientCertificate;

        ImmutableList<FilterChain> filterChains,

          ? envoyOutlierDetection.getMaxEjectionPercent().getValue() : null;
      return requireClientCertificate == that.requireClientCertificate;
  /**
      if (envoyOutlierDetection.hasEnforcingSuccessRate()
  abstract static class OutlierDetection {
    abstract String name();
        Integer requestVolume = envoyOutlierDetection.hasFailurePercentageRequestVolume()
    }
    protected BaseTlsContext(CommonTlsContext commonTlsContext) {

    }
    @Nullable

   * <p>Protobuf Duration fields are represented in their string format (e.g. "10s").
        String name,
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Nullable
  }


 * You may obtain a copy of the License at
    }
      return commonTlsContext;
 */
    @Nullable
    @Nullable
  }


          ? Durations.toNanos(envoyOutlierDetection.getMaxEjectionTime()) : null;
  }
    public boolean equals(Object o) {
      return Objects.equals(commonTlsContext, that.commonTlsContext);
 */
      this.autoHostSni = upstreamTlsContext.getAutoHostSni();
      }
    @Nullable
          ? Durations.toNanos(envoyOutlierDetection.getInterval()) : null;
        @Nullable Integer enforcementPercentage,

        failurePercentageEjection = FailurePercentageEjection.create(threshold,
      this.autoSniSanValidation = false;
    }
    abstract Long baseEjectionTimeNanos();
        Integer enforcementPercentage = envoyOutlierDetection.hasEnforcingSuccessRate()
        return false;
            upstreamTlsContext) {
          maxEjectionPercentage, successRateEjection, failurePercentageEjection);
  // Prevent instantiation.



    abstract int prefixLen();
import java.net.InetAddress;
        io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext
    // Match a connection originating from a different host.
      } else {
    @Nullable
public final class EnvoyServerProtoData {
        @Nullable Integer requestVolume) {

        @Nullable Integer enforcementPercentage,
            ? envoyOutlierDetection.getFailurePercentageThreshold().getValue() : null;
import java.util.Objects;
        Integer threshold = envoyOutlierDetection.hasFailurePercentageThreshold()

        HttpConnectionManager httpConnectionManager,
    // Must be unique per server instance (except the default chain).

    public boolean equals(Object o) {
   * {@link io.envoyproxy.envoy.config.listener.v3.FilterChainMatch}.
 * Copyright 2020 The gRPC Authors
    @Nullable
        @Nullable Protocol protocol) {
            upstreamTlsContext) {
    static FailurePercentageEjection create(
          + '}';
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

    abstract Integer minimumHosts();
   */
  abstract static class FailurePercentageEjection {
      this.autoHostSni = false;
          enforcementPercentage, minimumHosts, requestVolume);
import com.google.auto.value.AutoValue;
      FailurePercentageEjection failurePercentageEjection;
    @Override
  @AutoValue
    abstract Long intervalNanos();
        @Nullable SuccessRateEjection successRateEjection,

import io.grpc.Internal;

      } else {
    @VisibleForTesting

    }
          + "\nsni=" + sni
    abstract String transportProtocol();
          && envoyOutlierDetection.getEnforcingFailurePercentage().getValue() == 0) {
    abstract ConnectionSourceType connectionSourceType();
      return "UpstreamTlsContext{"
        @Nullable Integer requestVolume) {
  public static final class DownstreamTlsContext extends BaseTlsContext {
  abstract static class FilterChain {
  /**
          + "commonTlsContext=" + commonTlsContext
        @Nullable Long baseEjectionTimeNanos,
    }
          connectionSourceType, sourcePorts, serverNames, transportProtocol);
        FilterChainMatch filterChainMatch,
    static OutlierDetection create(
    @Nullable
   */
    public String getSni() {

            ? envoyOutlierDetection.getSuccessRateMinimumHosts().getValue() : null;
import io.grpc.xds.internal.security.SslContextProviderSupplier;
      Long intervalNanos = envoyOutlierDetection.hasInterval()
    @Nullable
        TlsContextManager tlsContextManager) {
  @AutoValue
    }

  }

      SuccessRateEjection successRateEjection;
      this.autoSniSanValidation = upstreamTlsContext.getAutoSniSanValidation();
import io.envoyproxy.envoy.config.core.v3.SocketAddress.Protocol;
    @Override
   * related classes.
    static CidrRange create(InetAddress addressPrefix, int prefixLen) {
        @Nullable Integer maxEjectionPercentage,
        Integer enforcementPercentage = envoyOutlierDetection.hasEnforcingFailurePercentage()
   */
  private EnvoyServerProtoData() {
      return requireClientCertificate;
          + ", requireClientCertificate="
      SslContextProviderSupplier sslContextProviderSupplier =
        @Nullable Integer stdevFactor,

            ? envoyOutlierDetection.getFailurePercentageRequestVolume().getValue() : null;
  public static final class UpstreamTlsContext extends BaseTlsContext {
    static FilterChain create(
    public String toString() {
        Integer minimumHosts = envoyOutlierDetection.hasSuccessRateMinimumHosts()
    }
 *
        @Nullable Integer threshold,
   * Corresponds to Envoy proto message {@link io.envoyproxy.envoy.config.listener.v3.Listener} and


  }
        CommonTlsContext commonTlsContext, boolean requireClientCertificate) {


      Long maxEjectionTimeNanos = envoyOutlierDetection.hasMaxEjectionTime()
      }




 * Unless required by applicable law or agreed to in writing, software
      }
    abstract ImmutableList<CidrRange> sourcePrefixRanges();

    public UpstreamTlsContext(CommonTlsContext commonTlsContext) {
  }
        ConnectionSourceType connectionSourceType, ImmutableList<Integer> sourcePorts,
    }
  }
    static SuccessRateEjection create(
    abstract Integer requestVolume();
    ANY,
    @Nullable
    SAME_IP_OR_LOOPBACK,
import javax.annotation.Nullable;
          failurePercentageEjection);
  }
    abstract String address();
  @AutoValue


    private final String sni;
@Internal
  }
      super(commonTlsContext);
      if (this == o) {

    public UpstreamTlsContext(
    }
    @Nullable

    @VisibleForTesting
  }
}
        @Nullable FilterChain defaultFilterChain,
        return true;

/*
    public boolean isRequireClientCertificate() {
    protected final CommonTlsContext commonTlsContext;

      return new AutoValue_EnvoyServerProtoData_Listener(name, address, filterChains,
    @Nullable

    abstract Integer threshold();
    private final boolean autoSniSanValidation;

    public static FilterChainMatch create(int destinationPort,

    abstract InetAddress addressPrefix();
          + "}";
import com.google.common.collect.ImmutableList;
import static com.google.common.base.Preconditions.checkNotNull;
  public abstract static class BaseTlsContext {
        failurePercentageEjection = null;


  }
        ImmutableList<CidrRange> prefixRanges,

 * Licensed under the Apache License, Version 2.0 (the "License");
    }
        io.envoyproxy.envoy.config.cluster.v3.OutlierDetection envoyOutlierDetection) {
    }
        Integer requestVolume = envoyOutlierDetection.hasSuccessRateRequestVolume()
        @Nullable Long intervalNanos,
      return autoSniSanValidation;
      this.sni = upstreamTlsContext.getSni();
    @Override
    abstract Integer minimumHosts();
      this.commonTlsContext = checkNotNull(commonTlsContext, "commonTlsContext cannot be null.");
        Integer stdevFactor = envoyOutlierDetection.hasSuccessRateStdevFactor()
    @Override
          + "commonTlsContext="
import io.grpc.xds.client.EnvoyProtoData;
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
  @AutoValue
      }
    }


    abstract ImmutableList<String> applicationProtocols();

    @Override
import com.google.protobuf.util.Durations;
    abstract String name();
      this.sni = null;
