  }
    }
   * @see SslContextBuilder#forServer(InputStream, InputStream, String)
      } else {
   * List of ALPN/NPN protocols in order of preference.
      } else if (ConscryptLoader.isConscrypt(provider)) {
  private static SslProvider defaultSslProvider() {
      builder.protocols("TLSv1.2");
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static final String HTTP2_VERSION = "h2";

      return SslProvider.OPENSSL;
  }
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1784")
    } else {
      logger.log(Level.FINE, "Selecting JDK with provider {0}", provider);
      }
  @CanIgnoreReturnValue
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (SUN_PROVIDER_NAME.equals(jdkProvider.getName())) {
        if (JettyTlsUtil.isJava9AlpnAvailable()) {
    return configure(SslContextBuilder.forServer(keyCertChainFile, keyFile));
   *

      if (JettyTlsUtil.isJettyAlpnConfigured()) {
        }

            .sslProvider(SslProvider.OPENSSL)
  public static SslContextBuilder configure(SslContextBuilder builder) {
        }
        apc = NPN;
    static {
        ConscryptHolder.UNAVAILABILITY_CAUSE);
    return configure(SslContextBuilder.forServer(keyCertChainFile, keyFile, keyPassword));
      }
        } else {
      logger.log(Level.FINE, "Selecting OPENSSL");
   * Creates an SslContextBuilder with ciphers and APN appropriate for gRPC.
        throw new IllegalArgumentException(
  /**
          apc = NPN;
  @SuppressWarnings("deprecation")
  @CanIgnoreReturnValue
   * Set ciphers and APN appropriate for gRPC. Precisely what is set is permitted to change, so if
      return SslProvider.JDK;

    logger.log(Level.INFO, "Jetty ALPN unavailable (this may be normal)",
 * limitations under the License.
      io.netty.handler.ssl.ApplicationProtocolNegotiator alpnNegotiator) {
  private static final ApplicationProtocolConfig NPN = new ApplicationProtocolConfig(
 */
      } else {
            jdkProvider.getName() + " selected, but Java 9+ ALPN unavailable");
/*
        return configure(builder, jdkProvider);
import io.netty.handler.codec.http2.Http2SecurityUtil;
 *
   * @see #configure(SslContextBuilder)
        || BCJSSE_PROVIDER_NAME.equals(jdkProvider.getName())) {
   */
        if (OpenSsl.isAlpnSupported()) {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1784")
  }
      case JDK: {
          throw new IllegalArgumentException(
      Protocol.ALPN,
}
  /**
          return provider;
  }
import io.netty.handler.ssl.ApplicationProtocolConfig;
  // The "h2" string identifies HTTP/2 when used over TLS
 * you may not use this file except in compliance with the License.
import static com.google.common.base.Preconditions.checkArgument;
package io.grpc.netty;

import io.grpc.internal.ConscryptLoader;
  public static SslContextBuilder forClient() {
        throw new IllegalArgumentException("Unsupported provider: " + provider);
  private GrpcSslContexts() {}
 * Copyright 2015 The gRPC Authors
  }
   */

  /**
    Provider provider = findJdkProvider();
        apc = ALPN;
   */
   * These configs use ACCEPT due to limited support in OpenSSL.  Actual protocol enforcement is
   */
   * @see SslContextBuilder#forServer(File, File, String)
            || JettyTlsUtil.isJava9AlpnAvailable()) {

  private static final Logger logger = Logger.getLogger(GrpcSslContexts.class.getName());
import io.netty.handler.ssl.ApplicationProtocolConfig.SelectedListenerFailureBehavior;
        .applicationProtocolConfig(apc)
        JettyTlsUtil.getJettyAlpnUnavailabilityCause());
    logger.log(Level.INFO, "netty-tcnative unavailable (this may be normal)",
        if (JettyTlsUtil.isJettyAlpnConfigured()
import java.util.Collections;
      case OPENSSL: {

      } else if (JettyTlsUtil.isJettyNpnConfigured()) {
  @CanIgnoreReturnValue
      SelectedListenerFailureBehavior.ACCEPT,
import com.google.errorprone.annotations.CanIgnoreReturnValue;
  public static SslContextBuilder forServer(InputStream keyCertChain, InputStream key) {
import java.io.InputStream;
        if (jdkProvider == null) {
        return builder
 * You may obtain a copy of the License at
        }
    }
      return ConscryptHolder.PROVIDER;
    } else if (IBM_PROVIDER_NAME.equals(jdkProvider.getName())
   *
   */
   *
  private static final String OPENJSSE_PROVIDER_NAME = "OpenJSSE";
      }
          || OPENJSSE_PROVIDER_NAME.equals(provider.getName())
    return configure(SslContextBuilder.forServer(keyCertChain, key, keyPassword));
 * Utility for configuring SslContext for gRPC.

   * Set ciphers and APN appropriate for gRPC. Precisely what is set is permitted to change, so if
  private static Provider findJdkProvider() {
  }
   * @see SslContextBuilder#forServer(InputStream, InputStream)
      Collections.unmodifiableList(Arrays.asList(HTTP2_VERSION));
  /**
        apc = ALPN;
   *
            .applicationProtocolConfig(apc);
              "Could not find Jetty NPN/ALPN or Conscrypt as installed JDK providers");
   */
import java.util.Arrays;
            || JettyTlsUtil.isJettyNpnConfigured()

        cause = null;
  private static final String IBM_PROVIDER_NAME = "IBMJSSE2";
   * @see #configure(SslContextBuilder)
        .sslContextProvider(jdkProvider);
   * an application requires particular settings it should override the options set here.
   * Set ciphers and APN appropriate for gRPC. Precisely what is set is permitted to change, so if
      }
      Protocol.NPN,
   * @see SslContextBuilder#forServer(File, File)
    ApplicationProtocolConfig apc;
  public static SslContextBuilder forServer(
        .sslProvider(SslProvider.JDK)
      SelectorFailureBehavior.NO_ADVERTISE,
   */

   */
  public static SslContextBuilder forServer(
        OpenSsl.unavailabilityCause());
 * See the License for the specific language governing permissions and
        alpnNegotiator.protocols());
   */
 */
        "Could not find TLS ALPN provider; "
   *
import java.security.Security;
      Provider provider;
  private static final ApplicationProtocolConfig NPN_AND_ALPN = new ApplicationProtocolConfig(
      if (SUN_PROVIDER_NAME.equals(provider.getName())) {
      apc = ALPN;

    checkArgument(alpnNegotiator.protocols() != null && !alpnNegotiator.protocols().isEmpty(),
  /*
        throw new IllegalArgumentException(
    }
import io.netty.handler.ssl.ApplicationProtocolConfig.Protocol;
      }

        "This ALPN config does not support HTTP/2. Expected %s, but got %s'.",
      NEXT_PROTOCOL_VERSIONS);
    if (ConscryptHolder.PROVIDER != null) {
      SelectedListenerFailureBehavior.ACCEPT,
          || BCJSSE_PROVIDER_NAME.equals(provider.getName())) {
 * Unless required by applicable law or agreed to in writing, software
    }
    throw new IllegalStateException(
   * done in ProtocolNegotiators.
   * @see #configure(SslContextBuilder)

  public static SslContextBuilder configure(SslContextBuilder builder, Provider jdkProvider) {
  }
            .ciphers(Http2SecurityUtil.CIPHERS, SupportedCipherSuiteFilter.INSTANCE)
    switch (provider) {
      } else if (IBM_PROVIDER_NAME.equals(provider.getName())
    return configure(SslContextBuilder.forServer(keyCertChain, key));

  /**
    logger.log(Level.INFO, "Java 9 ALPN API unavailable (this may be normal)");
    static final Provider PROVIDER;
import java.io.File;
  }
import java.security.Provider;
    }

      } catch (Throwable t) {

    return null;
public class GrpcSslContexts {
        Provider jdkProvider = findJdkProvider();
      NEXT_PROTOCOL_VERSIONS);
          return provider;
  /**
        apc = ALPN;
  public static SslContextBuilder forServer(File keyCertChainFile, File keyFile) {
      InputStream keyCertChain, InputStream key, String keyPassword) {
    return builder

      default:
    } else if (ConscryptLoader.isConscrypt(jdkProvider)) {
        alpnNegotiator.protocols().contains(HTTP2_VERSION),
  private static final List<String> NEXT_PROTOCOL_VERSIONS =
   */
   * an application requires particular settings it should override the options set here.
  private static class ConscryptHolder {
   * Creates an SslContextBuilder with ciphers and APN appropriate for gRPC.
        .ciphers(Http2SecurityUtil.CIPHERS, SupportedCipherSuiteFilter.INSTANCE)
        provider = ConscryptLoader.newProvider();
    return configure(builder, defaultSslProvider());
import io.netty.handler.ssl.SslProvider;
      // Jetty ALPN/NPN only supports one of NPN or ALPN
 *
      // TODO: Conscrypt triggers failures in the TrustManager.
import io.grpc.ExperimentalApi;
  }
      // https://github.com/grpc/grpc-java/issues/7765
      if (JettyTlsUtil.isJava9AlpnAvailable()) {
        + "no working netty-tcnative, Conscrypt, or Jetty NPN/ALPN available");
   * Returns OpenSSL if available, otherwise returns the JDK provider.
  static void ensureAlpnAndH2Enabled(
import io.netty.handler.ssl.SslContextBuilder;
@SuppressWarnings("deprecation")


        cause = t;
    }
    logger.log(Level.INFO, "Conscrypt not found (this may be normal)",

      }
  private static final String BCJSSE_PROVIDER_NAME = "BCJSSE";

 *     http://www.apache.org/licenses/LICENSE-2.0
      UNAVAILABILITY_CAUSE = cause;
        provider = null;
      PROVIDER = provider;
      SelectedListenerFailureBehavior.ACCEPT,
      SelectorFailureBehavior.NO_ADVERTISE,
  }
      File keyCertChainFile, File keyFile, String keyPassword) {
      Protocol.NPN_AND_ALPN,
    if (provider != null) {
import io.netty.handler.ssl.OpenSsl;
        }
/**
      Throwable cause;
    checkArgument(alpnNegotiator != null, "ALPN must be configured");

  public static SslContextBuilder configure(SslContextBuilder builder, SslProvider provider) {
import java.util.logging.Level;
      SelectorFailureBehavior.NO_ADVERTISE,
    for (Provider provider : Security.getProviders("SSLContext.TLS")) {
  }
      } else if (JettyTlsUtil.isJava9AlpnAvailable()) {
  /**
            jdkProvider.getName() + " selected, but Java 9+ and Jetty NPN/ALPN unavailable");
    if (OpenSsl.isAvailable()) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Creates an SslContextBuilder with ciphers and APN appropriate for gRPC.
      try {
          apc = NPN_AND_ALPN;
   * @see #configure(SslContextBuilder)
import java.util.logging.Logger;
  /**
      NEXT_PROTOCOL_VERSIONS);
  /*
    static final Throwable UNAVAILABILITY_CAUSE;
   */
  }
        return provider;
   * @see #configure(SslContextBuilder)
        "ALPN must be enabled and list HTTP/2 as a supported protocol.");
import io.netty.handler.ssl.SupportedCipherSuiteFilter;

import io.netty.handler.ssl.ApplicationProtocolConfig.SelectorFailureBehavior;
   * @see SslContextBuilder#forClient()
  private static final ApplicationProtocolConfig ALPN = new ApplicationProtocolConfig(
        ApplicationProtocolConfig apc;
        || OPENJSSE_PROVIDER_NAME.equals(jdkProvider.getName())
   * an application requires particular settings it should override the options set here.
   * Creates an SslContextBuilder with ciphers and APN appropriate for gRPC.
import java.util.List;
   * Creates an SslContextBuilder with ciphers and APN appropriate for gRPC.
    checkArgument(
  private static final String SUN_PROVIDER_NAME = "SunJSSE";
 *
  /**
        HTTP2_VERSION,
      throw new IllegalArgumentException("Unknown provider; can't configure: " + jdkProvider);
    return configure(SslContextBuilder.forClient());
