
      String certName,
  }
                    certName,
  public static EnvoyServerProtoData.DownstreamTlsContext
    }
  @SuppressWarnings("deprecation")
  }
    return EnvoyServerProtoData.DownstreamTlsContext.fromEnvoyProtoDownstreamTlsContext(
      buildUpstreamTlsContextForCertProviderInstance(
 * Unless required by applicable law or agreed to in writing, software
  /** Helper method to build UpstreamTlsContext with SNI info. */
                              .setCertificateName(certName));
              .setCertificateName(validationContextCertName))))
          String certInstanceName,
  public static EnvoyServerProtoData.DownstreamTlsContext buildDownstreamTlsContext(
        commonInstanceName,
          CertificateProviderPluginInstance.newBuilder()
import java.util.concurrent.Executor;
      List<String> expectedApnProtos) {
            .setCaCertificateProviderInstance(CertificateProviderPluginInstance.newBuilder()

    }
    return buildUpstreamTlsContextForCertProviderInstance(
          boolean requireClientCert) {
          .setCommonTlsContext(commonTlsContext);
    }
  }
            certName,
    CommonTlsContext commonTlsContext = null;
            builder, rootInstanceName, rootCertName, staticCertValidationContext);

      String rootCertName,
 * You may obtain a copy of the License at
      String commonInstanceName, boolean hasRootCert,
  }
    if (certInstanceName != null) {
    }
    CommonTlsContext.Builder builder = CommonTlsContext.newBuilder();
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateProviderPluginInstance;
      Iterable<String> alpnNames) {
              .setInstanceName(validationContextCertInstanceName)
        buildCommonTlsContextForCertProviderInstance(
          @Nullable String rootCertName,
      buildNewUpstreamTlsContextForCertProviderInstance(
  public static EnvoyServerProtoData.UpstreamTlsContext buildUpstreamTlsContext(

  }
                    rootInstanceName,
import java.util.AbstractMap;
    }
    return builder.build();
            certName,
            staticCertValidationContext),
      buildDownstreamTlsContextForCertProviderInstance(
      contextBuilder = CertificateValidationContext.newBuilder();
          String rootCertName,

      String rootCertName,
import javax.net.ssl.X509TrustManager;
  private static CommonTlsContext.Builder addCertificateValidationContext(
        null,
    } else {
    }
import javax.annotation.Nullable;
      Iterable<String> alpnProtocols,
package io.grpc.xds.internal.security;
                              .setInstanceName(certInstanceName)
      CommonTlsContext.Builder builder,
          @Nullable String certInstanceName,

      Iterable<String> alpnProtocols,
          CertificateValidationContext staticCertValidationContext,
        .addAllAlpnProtocols(alpnNames)
        buildTestDownstreamTlsContext(certName, validationContextName, true));
  }
      throws IOException, CertificateException {
        /* alpnProtocols= */ null,
          @Nullable String certName,
import java.io.IOException;
  public static EnvoyServerProtoData.UpstreamTlsContext
  /** Helper method to build UpstreamTlsContext with SNI info for CertProvider tests. */
          Iterable<String> alpnProtocols,
        .setDefaultValidationContext(contextBuilder));
        commonInstanceName,
                              .setCertificateName(certName));
  public static EnvoyServerProtoData.DownstreamTlsContext buildTestInternalDownstreamTlsContext(
  public static final String SERVER_1_SPIFFE_PEM_FILE = "server1_spiffe.pem";
      String validationContextCertInstanceName, String validationContextCertName,
        UpstreamTlsContext.newBuilder()
          @Nullable String rootInstanceName,
  public static void doChecksOnSslContext(boolean server,
          CertificateValidationContext staticCertValidationContext) {
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
          String rootInstanceName,
            staticCertValidationContext), requireClientCert);
  private static CommonTlsContext buildCommonTlsContextForCertProviderInstance(
        buildCommonTlsContextForCertProviderInstance(
      String certName,
          CertificateValidationContext staticCertValidationContext) {
      return CertificateUtils.getX509Certificates(cert)[0];
  private static CommonTlsContext buildCommonTlsContextWithAdditionalValues(
              .build();
        sni,
    }
    @Override

          @Nullable String rootCertName,
            .setAutoSniSanValidation(autoSniSanValidation)
    return buildDownstreamTlsContextForCertProviderInstance(
          Iterable<String> alpnProtocols,
  public static final String CLIENT_PEM_FILE = "client.pem";
import io.grpc.xds.EnvoyServerProtoData;
    TestCallback testCallback = new TestCallback(executor);

          @Nullable String rootInstanceName,

  static DownstreamTlsContext buildDownstreamTlsContext(
    @Override
  /** Helper method to get the value thru callback with a user passed executor. */
  public static final String CLIENT_KEY_FILE = "client.key";
      updatedSslContext = sslContext;
   * a synchronous callback - so need to provide a listener.
            .setSni(sni);
    if (staticCertValidationContext == null) {
              builder.setTlsCertificateProviderInstance(
          String certName,
  static EnvoyServerProtoData.UpstreamTlsContext buildUpstreamTlsContext(
    public void onException(Throwable throwable) {
  }

    if (server) {
  private static CommonTlsContext.Builder addNewCertificateValidationContext(
  }
                              .setInstanceName(certInstanceName)
public class CommonTlsContextTestsUtil {
      assertThat(apnProtos).isEqualTo(expectedApnProtos);
  /** Helper method to build CommonTlsContext using deprecated certificate provider field. */
                  .setExact("spiffe://grpc-sds-testing.svc.id.goog/ns/default/sa/bob")
        hasIdentityCert ? commonInstanceName : null,
    builder =
      CommonTlsContext commonTlsContext, boolean requireClientCert) {
          .setDefaultValidationContext(certificateValidationContextBuilder
 *     http://www.apache.org/licenses/LICENSE-2.0

import io.grpc.util.CertificateUtils;
              builder.setTlsCertificateCertificateProviderInstance(
        buildDownstreamTlsContext(commonTlsContext, requireClientCert));
        CommonTlsContext commonTlsContext, String sni, boolean autoHostSni,
      builder =
      String certInstanceName,
    return builder.setCombinedValidationContext(CombinedCertificateValidationContext.newBuilder()
  /** Helper method to build DownstreamTlsContext for CertProvider tests. */
        .build();
  /** Helper method to build UpstreamTlsContext for CertProvider tests. */
        addCertificateValidationContext(
      return builder;
  }
            rootCertName,
          @Nullable String certInstanceName,
  }
      CertificateProviderPluginInstance providerInstance =
  }
    UpstreamTlsContext.Builder upstreamTlsContext =
      String rootInstanceName,
        "", false, false);
        null,
    }
            rootInstanceName,
      super(executor);
  }
    if (staticCertValidationContext == null && rootInstanceName == null) {


    }
 * you may not use this file except in compliance with the License.
                    rootCertName,
          @Nullable String rootInstanceName,
        buildNewCommonTlsContextForCertProviderInstance(
import com.google.common.util.concurrent.MoreExecutors;
    return buildInternalDownstreamTlsContext(
            .setRequireClientCertificate(BoolValue.of(requireClientCert));
    CertificateValidationContext.Builder certificateValidationContextBuilder
            rootCertName,
            addNewCertificateValidationContext(
    if (certInstanceName != null) {
import com.google.protobuf.BoolValue;
        /* requireClientCert= */ requireClientCertificate);
    if (expectedApnProtos != null) {
          CertificateValidationContext staticCertValidationContext) {
    } else {

  public static EnvoyServerProtoData.UpstreamTlsContext buildUpstreamTlsContext(


  }
                      CertificateProviderPluginInstance.newBuilder()
  public static TestCallback getValueThruCallback(SslContextProvider provider) {
        AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContext) {
            alpnProtocols,
      String certInstanceName,
          @Nullable String certName,
    List<String> apnProtos = sslContextAndTm.getKey().applicationProtocolNegotiator().protocols();
  public static final String SERVER_1_PEM_FILE = "server1.pem";
              .setCertificateName(rootCertName)
            staticCertValidationContext),
      contextBuilder.setCaCertificateProviderInstance(CertificateProviderPluginInstance.newBuilder()
import io.grpc.internal.testing.TestUtils;
  /** Helper method for creating DownstreamTlsContext values with names. */
      CertificateValidationContext staticCertValidationContext) {
    return buildUpstreamTlsContext(commonTlsContext, "", false, false);
    return CommonTlsContext.newBuilder()
            rootInstanceName,
          String sni,

  }
          .setCertificateName(certName))
   */
      buildUpstreamTlsContextForCertProviderInstance(
      "sni-test-certs/bad_wildcard_dns_certificate.pem";
      assertThat(sslContextAndTm.getKey().isServer()).isTrue();
    return builder.build();
          boolean requireClientCert) {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext;
    assertThat(apnProtos).isNotNull();
      String certName, String validationContextName) {
    }
          String rootCertName,
            alpnProtocols,
  public static final String BAD_CLIENT_PEM_FILE = "badclient.pem";
    }
  /**
  }
  public static final String SERVER_1_KEY_FILE = "server1.key";
}
        null,
   */
/** Utility class for client and server ssl provider tests. */
    public void updateSslContextAndExtendedX509TrustManager(
  public static EnvoyServerProtoData.UpstreamTlsContext
  /** Bad/untrusted server certs. */
    return EnvoyServerProtoData.DownstreamTlsContext.fromEnvoyProtoDownstreamTlsContext(
      String certName, String validationContextCertName, boolean useSans) {
    return buildUpstreamTlsContextForCertProviderInstance(
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
        DownstreamTlsContext.newBuilder()
  }
            certName,
      assertThat(sslContextAndTm.getKey().isClient()).isTrue();
        .setCombinedValidationContext(CombinedCertificateValidationContext.newBuilder()
    }
                  .build()) : Arrays.asList(),
  public static final String CA_PEM_FILE = "ca.pem";

              StringMatcher.newBuilder()
      assertThat(apnProtos).contains("h2");
  }
          @Nullable String certInstanceName,
  public static final String BAD_WILDCARD_DNS_PEM_FILE =
    if (alpnProtocols != null) {

import java.security.cert.X509Certificate;

    CertificateValidationContext.Builder contextBuilder;
            .setAutoHostSni(autoHostSni)
  /** takes additional values and creates CombinedCertificateValidationContext as needed. */
    builder =
          Iterable<String> alpnProtocols,
 *
      String rootInstanceName,
    return buildInternalDownstreamTlsContext(
      String rootInstanceName,
        upstreamTlsContext.build());
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
    return getValueThruCallback(provider, MoreExecutors.directExecutor());
  public static String getTempFileNameForResourcesFile(String resFile) throws IOException {
            rootInstanceName,
          .setInstanceName(rootInstanceName)
  public static final String SERVER_0_KEY_FILE = "server0.key";
      validationContextBuilder = validationContextBuilder.setCaCertificateProviderInstance(
          boolean autoSniSanValidation) {
            rootInstanceName,
    return buildUpstreamTlsContext(
      String certInstanceName, String certName,
          Iterable<String> alpnProtocols,
    "", false, false);
    }
  }
    DownstreamTlsContext.Builder downstreamTlsContextBuilder =
  public static EnvoyServerProtoData.UpstreamTlsContext
        CommonTlsContext commonTlsContext) {
          boolean autoHostSni,

            rootCertName,
      String commonInstanceName, boolean hasIdentityCert) {
                              .setInstanceName(certInstanceName)
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
            certInstanceName,
  public static final String SPIFFE_TRUST_MAP_FILE = "spiffebundle.json";
                      CertificateProviderPluginInstance.newBuilder()
  static EnvoyServerProtoData.UpstreamTlsContext buildUpstreamTlsContext(
    return buildDownstreamTlsContext(commonTlsContext, /* requireClientCert= */ false);

    return builder.build();
          "cert-instance-name", certName,
    CommonTlsContext.Builder builder = CommonTlsContext.newBuilder();
          CommonTlsContext.Builder builder,

    return downstreamTlsContextBuilder.build();
              builder.setTlsCertificateProviderInstance(
    if (rootInstanceName != null) {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext;

  public static CommonTlsContext buildCommonTlsContextWithDeprecatedCertProviderInstance(
  public static final String CLIENT_SPIFFE_PEM_FILE = "client_spiffe.pem";
        addCertificateValidationContext(
        false);
          providerInstance);
  /** Helper method to build UpstreamTlsContext for multiple test classes. */
                    builder, rootInstanceName, rootCertName, staticCertValidationContext);
  /** Helper method to build DownstreamTlsContext for multiple test classes. */
            builder, rootInstanceName, rootCertName, staticCertValidationContext);
    }
import static com.google.common.truth.Truth.assertThat;
          @Nullable String rootInstanceName,
        "default",
    } else {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static final String BAD_SERVER_PEM_FILE = "badserver.pem";
          Iterable<String> alpnProtocols,

    if (rootInstanceName != null) {
          @Nullable String certName,
          .setInstanceName(certInstanceName)

    if (certInstanceName != null) {
    return builder.setValidationContext(validationContextBuilder);
            : CertificateValidationContext.newBuilder();
  }
   * Helper method to build UpstreamTlsContext for above tests. Called from other classes as well.
          useSans ? Arrays.asList(

  static EnvoyServerProtoData.DownstreamTlsContext buildInternalDownstreamTlsContext(
    public AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> updatedSslContext;
          CertificateValidationContext staticCertValidationContext,

          CertificateValidationContext staticCertValidationContext,
  }
      builder.addAllAlpnProtocols(alpnProtocols);
 *
          @Nullable String rootCertName,
      updatedThrowable = throwable;
import java.security.cert.CertificateException;
      builder.setValidationContext(contextBuilder.build());
 * See the License for the specific language governing permissions and
  public static final String BAD_SERVER_KEY_FILE = "badserver.key";
  /**
        hasRootCert ? commonInstanceName : null,
   * Helper method to build UpstreamTlsContext with SNI info.
  /** Helper method to build UpstreamTlsContext for CertProvider tests. */
      String commonInstanceName, boolean hasIdentityCert, String sni, boolean autoHostSni) {
import java.util.Arrays;
import java.util.List;
    if (alpnProtocols != null) {
  public static EnvoyServerProtoData.DownstreamTlsContext
        .setTlsCertificateProviderInstance(CertificateProviderPluginInstance.newBuilder()
      Iterable<StringMatcher> matchSubjectAltNames,
        .addAllMatchSubjectAltNames(matchSubjectAltNames);
            certName,
    public TestCallback(Executor executor) {
    if (certName != null || validationContextCertName != null || useSans) {
            alpnProtocols,
  private static CommonTlsContext buildNewCommonTlsContextForCertProviderInstance(
    return TestUtils.loadCert(resFile).getAbsolutePath();
          .setCertificateName(rootCertName));
  public static TestCallback getValueThruCallback(SslContextProvider provider, Executor executor) {
        buildCommonTlsContextForCertProviderInstance(
        sni, autoHostSni, autoSniSanValidation);

 * Copyright 2020 The gRPC Authors
        hasRootCert ? "ROOT" : null,
  public static final String BAD_CLIENT_KEY_FILE = "badclient.key";
        hasIdentityCert ? commonInstanceName : null,
      boolean requireClientCertificate) {
    }
        hasIdentityCert ? "default" : null,
      String rootCertName,
      downstreamTlsContextBuilder = downstreamTlsContextBuilder
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
        hasIdentityCert ? "default" : null,
    CommonTlsContext.Builder builder = CommonTlsContext.newBuilder();
      CommonTlsContext commonTlsContext, boolean requireClientCert) {
    provider.addCallback(testCallback);
/*
  public static final String SPIFFE_TRUST_MAP_1_FILE = "spiffebundle1.json";
      buildNewDownstreamTlsContextForCertProviderInstance(
      CertificateValidationContext staticCertValidationContext) {
        null);
          @Nullable String rootInstanceName,
    builder =
        staticCertValidationContext != null ? staticCertValidationContext.toBuilder()
    public Throwable updatedThrowable;
          CertificateValidationContext staticCertValidationContext) {
          @Nullable String certInstanceName,
          @Nullable String rootCertName,
      AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm,
          @Nullable String certInstanceName,
    try (InputStream cert = TlsTesting.loadCert(resourceName)) {
    return buildUpstreamTlsContext(
            rootCertName,

    }
    return EnvoyServerProtoData.UpstreamTlsContext.fromEnvoyProtoUpstreamTlsContext(
  }
            buildNewCommonTlsContextForCertProviderInstance(
  public static DownstreamTlsContext buildTestDownstreamTlsContext(

  public static X509Certificate getCertFromResourceName(String resourceName)
                    certInstanceName,
      builder =
          String rootInstanceName,
  public static class TestCallback extends SslContextProvider.Callback {
 */
   * Helper method to get the value thru directExecutor callback. Because of directExecutor this is
            certInstanceName,
  /** Helper method to build DownstreamTlsContext for CertProvider tests. */
    CertificateValidationContext.Builder validationContextBuilder =
      builder.addAllAlpnProtocols(alpnProtocols);
                    staticCertValidationContext), requireClientCert);
          "cert-instance-name", validationContextCertName,
          @Nullable String rootCertName,
    }
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext.CombinedCertificateValidationContext;
  /** Helper method to build internal DownstreamTlsContext for multiple test classes. */
  /** Perform some simple checks on sslContext. */
          @Nullable String certName,
    }
    if (commonTlsContext != null) {
  }
  public static final String SERVER_0_PEM_FILE = "server0.pem";
  }
        "ROOT",
          Arrays.asList("managed-tls"));
  /** Helper method to build DownstreamTlsContext for multiple test classes. */
        boolean autoSniSanValidation) {
                    alpnProtocols,
  /** Gets a cert from contents of a resource. */
        /* staticCertValidationContext= */ null,
import java.io.InputStream;
                      CommonTlsContext.CertificateProviderInstance.newBuilder()
          @Nullable String certName,
            certInstanceName,

import io.netty.handler.ssl.SslContext;
        = CertificateValidationContext.newBuilder()
      // Use deprecated field (field 11) instead of current field (field 14)
   */
  }

    if (alpnProtocols != null) {

      CertificateValidationContext staticCertValidationContext) {
      commonTlsContext = buildCommonTlsContextWithAdditionalValues(
            .setCommonTlsContext(commonTlsContext)
import io.grpc.testing.TlsTesting;
        commonInstanceName,
    @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
        autoHostSni,
            certInstanceName,

                              .setCertificateName(certName));
          Iterable<String> alpnProtocols,
      builder =
  }
    return testCallback;
        "ROOT",
      builder.addAllAlpnProtocols(alpnProtocols);
              .setInstanceName(rootInstanceName)
      contextBuilder = staticCertValidationContext.toBuilder();
  /**
            staticCertValidationContext),
    return buildUpstreamTlsContext(
            alpnProtocols,
