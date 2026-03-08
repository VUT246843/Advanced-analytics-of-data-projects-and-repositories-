/*
        .certProviders(certProviders)
          + "          \"api_type\": \"GRPC\",\n"

    if (spiffeTrustMap != null) {
              .serverListenerResourceNameTemplate("grpc/server")
  }
        fakeClock,
                "xdstp:///envoy.config.listener.v3.Listener/%s",
 * See the License for the specific language governing permissions and
  }
              .certProviders(certProviders)
 *
          + "          }]\n" // end grpc_services
 * Unless required by applicable law or agreed to in writing, software
  private static final String SERVER_URI_EMPTY_AUTHORITY = "trafficdirector3.googleapis.com";
  public static final String RDS_RESOURCE = "route-configuration.googleapis.com";
import java.util.Map;
  /** Creates a test bootstrap info object. */

        .authorities(ImmutableMap.of(
        fakeClock.getTimeProvider(),
 *
              "file_watcher", (Map<String, ?>) JsonParser.parse(FILE_WATCHER_CONFIG));
    boolean oldValue = BootstrapperImpl.enableXdsFallback;
    if (certInstanceName2 != null) {
          + "                \"sts_service\": {\n"
          + "                  \"subject_token_path\": \"/etc/secret/sajwt.token\"\n"
      certProviders.put(certInstanceName2, certificateProviderInfo);

      throw new RuntimeException(ioe);
      throw new AssertionError(e);

          + "                  \"token_exchange_service\": \"securetoken.googleapis.com\",\n"
          + "        },\n" // end server
        new HashMap<>();

      config.put("spiffe_trust_bundle_map_file", spiffeTrustMap);
          + "            },\n" // end google_grpc
                                              BackoffPolicy.Provider backoffPolicyProvider,
      String trustCa2, @Nullable String spiffeTrustMap) {
      Bootstrapper.BootstrapInfo bootstrapInfo =
          + "            \"time_out\": {\"seconds\": 10}\n"
            "",
    try {
                    SERVER_URI_CUSTOM_AUTHORITY, CHANNEL_CREDENTIALS))),
import io.grpc.ChannelCredentials;
                                              XdsTransportFactory xdsTransportFactory,
                ImmutableList.of(Bootstrapper.ServerInfo.create(
        trustCa2 = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(trustCa2);
      }
          + "        \"certificate_lifetime\": {\"seconds\": 86400},\n"
        privateKey2 = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(privateKey2);
            Bootstrapper.AuthorityInfo.create(
      return bootstrapInfo;
}
          Bootstrapper.BootstrapInfo.builder()
        privateKey1 = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(privateKey1);
import io.grpc.internal.JsonParser;
        bootstrapInfo,
          Bootstrapper.CertificateProviderInfo.create(
import io.grpc.internal.FakeClock;
        spiffeTrustMap = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(spiffeTrustMap);
      String certInstanceName1, @Nullable String privateKey1,
        xdsTransportFactory,
 * you may not use this file except in compliance with the License.
      }
              .node(EnvoyProtoData.Node.newBuilder().build())
      config.put("certificate_file", cert2);
      }
                                              FakeClock fakeClock,
      certificateProviderInfo =
  }
        trustCa1 = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(trustCa1);
          + "              \"channel_credentials\": {\"google_default\": {}},\n"
    }
import java.util.ArrayList;
        fakeClock.getScheduledExecutorService(),

        messagePrinter,
          + "        \"renewal_grace_period\": {\"seconds\": 3600},\n"
import io.grpc.xds.client.Bootstrapper.ServerInfo;
              .build();
          + "        \"key_size\": 2048,\n"
          + "              \"call_credentials\": [{\n"
              "testca", (Map<String, ?>) JsonParser.parse(MESHCA_CONFIG));
          ImmutableMap.of("gcp_id", gcpId, "file_provider", fileProvider);
      Bootstrapper.CertificateProviderInfo fileProvider =
    return oldValue;
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
    EnvoyProtoData.Node node = EnvoyProtoData.Node.newBuilder().setId("node-id").build();
      config.put("private_key_file", privateKey2);
      @Nullable String trustCa1, String certInstanceName2, String privateKey2, String cert2,
  private static final String SERVER_URI_CUSTOM_AUTHORITY = "trafficdirector2.googleapis.com";
    return Bootstrapper.BootstrapInfo.builder()
    HashMap<String, String> config = new HashMap<>();
      if (cert1 != null) {
        xdsClientMetricReporter);
    config.put("private_key_file", privateKey1);
          + "            \"google_grpc\": {\n"
import java.io.IOException;
  public static final String EDS_RESOURCE = "cluster-load-assignment.googleapis.com";
        config.put("spiffe_trust_bundle_map_file", spiffeTrustMap);
import com.google.common.collect.ImmutableMap;
 * Licensed under the Apache License, Version 2.0 (the "License");
public class CommonBootstrapperTestUtils {
import java.util.List;
import com.google.common.collect.ImmutableList;
    }
   * Populates with temp file paths.
      if (spiffeTrustMap != null) {
                                              FakeClock fakeClock,
  private static final ChannelCredentials CHANNEL_CREDENTIALS = InsecureChannelCredentials.create();
                                              XdsTransportFactory xdsTransportFactory,
 */
  public static boolean setEnableXdsFallback(boolean target) {
  @SuppressWarnings("unchecked")
          + "                }\n"
 *
   * Build {@link Bootstrapper.BootstrapInfo} for certProviderInstance tests.
      if (spiffeTrustMap != null) {
        Bootstrapper.CertificateProviderInfo.create("file_watcher", config);
      }
        .build();
        .servers(ImmutableList.<ServerInfo>of())
    try {
  }
    Bootstrapper.CertificateProviderInfo certificateProviderInfo =
        .servers(serverInfos)
                                              XdsClientMetricReporter xdsClientMetricReporter) {
        .node(EnvoyProtoData.Node.newBuilder().build())
          + "              }]\n" // end call_credentials
      config.put("ca_certificate_file", trustCa2);
            Bootstrapper.CertificateProviderInfo.create("file-watcher", ImmutableMap.of())))
    } catch (IOException e) {
          + "        \"key_type\": \"RSA\",\n"
import io.grpc.internal.BackoffPolicy;
        .node(node)
  public static XdsClientImpl createXdsClient(Bootstrapper.BootstrapInfo bootstrapInfo,
    certProviders.put(certInstanceName1, certificateProviderInfo);
                                              MessagePrettyPrinter messagePrinter,
import io.grpc.xds.internal.security.TlsContextManagerImpl;
  public static Bootstrapper.BootstrapInfo buildBootstrapInfo(
                                              XdsClientMetricReporter xdsClientMetricReporter) {
      Bootstrapper.CertificateProviderInfo gcpId =
          + "        \"server\": {\n"
  public static Bootstrapper.BootstrapInfo buildBootStrap(List<String> serverUris) {
 * limitations under the License.
    for (String uri : serverUris) {
import javax.annotation.Nullable;
    } catch (IOException ioe) {
    return Bootstrapper.BootstrapInfo.builder()
        messagePrinter,
        backoffPolicyProvider,
  public static final String LDS_RESOURCE = "listener.googleapis.com";
    config.put("certificate_file", cert1);
    }
    config.put("ca_certificate_file", trustCa1);
 * distributed under the License is distributed on an "AS IS" BASIS,
        cert1 = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(cert1);
 * You may obtain a copy of the License at
        .certProviders(ImmutableMap.of("cert-instance-name",

            "authority.xds.com",
        xdsClientMetricReporter);
   */
          Bootstrapper.CertificateProviderInfo.create("file_watcher", config);
                    SERVER_URI_EMPTY_AUTHORITY, CHANNEL_CREDENTIALS)))))
      if (trustCa1 != null) {
  public static XdsClientImpl createXdsClient(List<String> serverUris,
        buildBootStrap(serverUris),

  private static final String FILE_WATCHER_CONFIG = "{\"path\": \"/etc/secret/certs\"}";
    HashMap<String, Bootstrapper.CertificateProviderInfo> certProviders =

          Bootstrapper.CertificateProviderInfo.create(
          + "      }";
  public static final String CDS_RESOURCE = "cluster.googleapis.com";
  public static Bootstrapper.BootstrapInfo getTestBootstrapInfo() {
      }

 * Copyright 2020 The gRPC Authors
    BootstrapperImpl.enableXdsFallback = target;
                                              BackoffPolicy.Provider backoffPolicyProvider,
      "{\n"
                                              MessagePrettyPrinter messagePrinter,
 *     http://www.apache.org/licenses/LICENSE-2.0
  public static final String SERVER_URI = "trafficdirector.googleapis.com";
        backoffPolicyProvider,
      if (privateKey2 != null) {
      if (privateKey1 != null) {
        fakeClock.getStopwatchSupplier(),
      if (cert2 != null) {
      Map<String, Bootstrapper.CertificateProviderInfo> certProviders =
    }

    }
      }
  }

            Bootstrapper.AuthorityInfo.create(
      serverInfos.add(ServerInfo.create(uri, CHANNEL_CREDENTIALS, false, true, false, false));
package io.grpc.xds.client;
                ImmutableList.of(Bootstrapper.ServerInfo.create(
      config = new HashMap<>();
        xdsTransportFactory,
      @Nullable String cert1,
      }

      }
      if (trustCa2 != null) {
import io.grpc.InsecureChannelCredentials;
  }
import java.util.HashMap;
        cert2 = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(cert2);
    return createXdsClient(
    // get temp file for each file
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          + "          \"grpc_services\": [{\n"
          + "              \"target_uri\": \"meshca.com\",\n"
        new TlsContextManagerImpl(bootstrapInfo),
    List<ServerInfo> serverInfos = new ArrayList<>();
  private static final String MESHCA_CONFIG =
              .servers(ImmutableList.<Bootstrapper.ServerInfo>of())
  /**
    return new XdsClientImpl(
          + "        \"location\": \"https://container.googleapis.com/v1/project/test-project1/locations/test-zone2/clusters/test-cluster3\"\n"
        .build();
                "xdstp://authority.xds.com/envoy.config.listener.v3.Listener/%s",
