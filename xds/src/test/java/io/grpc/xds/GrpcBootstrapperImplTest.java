import io.grpc.xds.client.CommonBootstrapperTestUtils;
    bootstrapper.bootstrap();
    String rawData = "{"
        + "  ]\n"
    String rawData = "{\n"
    assertThat(serverInfo.ignoreResourceDeletion()).isTrue();
            .setLocality(Locality.create("ENVOY_REGION", "ENVOY_ZONE", "ENVOY_SUBZONE"))
            .setCluster("ENVOY_CLUSTER")
        + "      ]\n"
        + "  \"xds_servers\": [\n"
        .isEqualTo("Invalid bootstrap: 'xds_servers' does not exist.");
        .isInstanceOf(TlsChannelCredentials.class);
public class GrpcBootstrapperImplTest {
            + "      \"plugin_name\": \"file_watcher\",\n"
            + "        \"key_size\": 2048,\n"
    BootstrapInfo info = bootstrapper.bootstrap();

            + "    }\n"
        + "      \"sub_zone\": \"ENVOY_SUBZONE\"\n"
        + "    }\n"
    try {
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
    assertThat(serverInfoList.get(1).implSpecificConfig())
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
  public void parseBootstrap_missingConfig() {
import io.grpc.TlsChannelCredentials;
  @Test

            + "  \"xds_servers\": [],\n"
        + "}";

    bootstrapper.bootstrapPathFromSysProp = null;
        + "      \"server_features\": [null, {}, 3, true, \"unexpected\", \"trusted_xds_server\"]\n"

        + "}";
        + "      \"channel_creds\": [\n"
        + "  ]\n"
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.xds.client.BootstrapperImpl;
        + "      \"TRAFFICDIRECTOR_NETWORK_NAME\": \"VPC_NETWORK_NAME\"\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
            + "    {\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
            + "      \"config\": \"badValue\"\n"
    // Defaults to top-level servers.
  public void serverFeatureIgnoreResourceDeletion() throws XdsInitializationException {
import org.junit.Assert;
    authorityInfo = info.authorities().get("a.com");
        + "}";
        + "        {\"type\": \"unsupported\"}\n"
        + "    \"locality\": {\n"
            + "        \"renewal_grace_period\": {\"seconds\": 3600},\n"
  }
  }
    assertThat(gcpId.pluginName()).isEqualTo("meshca");
        + "    },\n"
        + "      \"channel_creds\": [\n"
            + "                  \"subject_token_path\": \"/etc/secret/sajwt.token\"\n"
        + "}";
    }
            + "      \"plugin_name\": 234,\n"
            + "    },\n" // end gcp_id
        + "      ],\n"
            + "  }\n"
        + "}";
        + "      \"TRAFFICDIRECTOR_NETWORK_NAME\": \"VPC_NETWORK_NAME\"\n"
            + "        {\"type\": \"insecure\"}\n"
  }
            + "                  \"token_exchange_service\": \"securetoken.googleapis.com\",\n"
            + "              \"call_credentials\": [{\n"
    assertThat(authorityInfo.xdsServers()).hasSize(1);
  private String originalBootstrapPathFromSysProp;
    info = bootstrapper.bootstrap();

    XdsInitializationException e = Assert.assertThrows(XdsInitializationException.class,
        + "    }\n"
            + "        \"server\": {\n"

        + "  \"xds_servers\": [\n"
        + "  },\n"

  }
  @Test
import java.util.List;
    assertThat(info.authorities()).isEmpty();

                    "TRAFFICDIRECTOR_NETWORK_NAME",
      bootstrapper.bootstrap();
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    CommonBootstrapperTestUtils.setEnableXdsFallback(originalExperimentalXdsFallbackFlag);
            + "      \"config\": {\"path\": \"/etc/secret/certs\"}\n"
        + "  ]\n"
    assertThat(authorityInfo.xdsServers()).hasSize(1);
import com.google.common.collect.Iterables;
    String rawData = "{\n"
            + "                }\n"
            + "          }]\n" // end grpc_services
            .setId("ENVOY_NODE_ID")
    String rawData = "{\n"

  }
  public void parseBootstrap_unsupportedServerChannelCreds() {
            + "        \"location\": \"https://container.googleapis.com/v1/project/test-project1/locations/test-zone2/clusters/test-cluster3\"\n"
            + "    {\n"
            + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "      \"channel_creds\": [\n"
            + "        },\n" // end server
            + "              \"target_uri\": \"meshca.com\",\n"
            + "      \"config\": {\"path\": \"/etc/secret/certs\"}\n"
            + "              \"target_uri\": \"meshca.com\",\n"
            + "                }\n"
        + "    \"locality\": {\n"
        + "      \"channel_creds\": [\n"
        + "}";
            + "              \"call_credentials\": [{\n"
            + "          \"grpc_services\": [{\n"
    String rawData = "{\n"
        + "    \"metadata\": {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));

        + "    }\n"
        + "  ]\n"
      bootstrapper.bootstrap();
        + "        {\"type\": \"insecure\"}\n"
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
        + "}";
            + "        },\n" // end server
    assertThat(serverInfo.failOnDataErrors()).isTrue();
  public void fallbackToConfigFromSysProp() throws XdsInitializationException {
import com.google.common.collect.ImmutableMap;
        getNodeBuilder()
        + "  ]\n"
    return new BootstrapperImpl.FileReader() {
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
    }

    assertThat(info.authorities()).hasSize(1);
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
        + "      ]\n"
  private static final String BOOTSTRAP_FILE_PATH = "/fake/fs/path/bootstrap.json";
    assertThat(info.node()).isEqualTo(
  }
      bootstrapper.bootstrap();

                    "VPC_NETWORK_NAME"))
  }
            + "    }\n"
        + "        {\"type\": \"insecure\"}\n"
      bootstrapper.bootstrap();
        + "  \"node\": {\n"
    BootstrapInfo info = bootstrapper.bootstrap();

import static com.google.common.truth.Truth.assertThat;
        + "      \"server_features\": [\"fail_on_data_errors\"]\n"

/*
import java.io.IOException;
        + "      \"server_features\": [\"xds_v3\", \"ignore_resource_deletion\"]\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
                    "TRAFFICDIRECTOR_INTERCEPTION_PORT",
  @Test
    assertThat(serverInfo.ignoreResourceDeletion()).isTrue();
    BootstrapInfo info = bootstrapper.bootstrap();
        + "      \"channel_creds\": [\n"
  @Test
        + "      ]\n"
        + "        {\"type\": \"insecure\"}"
            + "    \"file_provider\": {\n"
        + "    \"id\": \"ENVOY_NODE_ID\",\n"
    AuthorityInfo authorityInfo = info.authorities().get("a.com");
        + "  ]\n"
        + "      \"region\": \"ENVOY_REGION\",\n"
                    "VPC_NETWORK_NAME"))
            + "    \"file_provider\": {\n"
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
        "{\n"
            + "        },\n" // end server
    String rawData =
        + "  \"xds_servers\": [\n"
        + "    {\n"
        + "    }\n"
            + "      \"channel_creds\": [\n"
            + "      \"plugin_name\": \"file_watcher\",\n"
        + "      ]\n"
    assertThat(info.node()).isEqualTo(getNodeBuilder().build());
    String rawData = "{\n"
        + "        {\"type\": \"insecure\"}\n"
import io.grpc.xds.client.Bootstrapper.AuthorityInfo;

        + "    {\n"
        + "  \"node\": {\n"

        + "  ]\n"
  }
        + "  ]\n"
        + "  ]\n"
    try {
            + "    \"file_provider\": {\n"
    bootstrapper.bootstrapConfigFromEnvVar = rawData;

        + "      \"channel_creds\": [\n"
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
  public void serverFeature_failOnDataErrors_requiresEnvVar() throws XdsInitializationException {
    String rawData = "{\n"
    assertThat(info.node()).isEqualTo(getNodeBuilder().build());
  public void restoreEnvironment() {
import io.grpc.xds.client.Locality;
            + "          }]\n" // end grpc_services
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "  ]\n"
            + "      \"config\": {\n"
    String rawData = "{\n"
            + "                \"sts_service\": {\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    BootstrapInfo info = bootstrapper.bootstrap();
        + "  \"authorities\": {\n"
    bootstrapper.bootstrapPathFromSysProp = null;
    bootstrapper.bootstrap();
  @Test
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "    {\n"
        + "  },\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "    }\n"
    assertThat(info.servers()).hasSize(1);
    String rawData = "{\n"
        + "}";
            + "              }]\n" // end call_credentials
    bootstrapper.bootstrapConfigFromEnvVar = null;
  public void fallbackToConfigFromEnvVar() throws XdsInitializationException {

 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.Map;
  public void setUp() {
            + "        \"key_type\": \"RSA\",\n"
  public void parseBootstrap_badConfig() throws XdsInitializationException {
        + "      \"channel_creds\": [\n"
        + "      \"TRAFFICDIRECTOR_INTERCEPTION_PORT\": \"ENVOY_PORT\",\n"
        + "      \"channel_creds\": [\n"
        bootstrapper::bootstrap);
            .build());
  public void parseBootstrap_certProviderInstances() throws XdsInitializationException {
        + "  \"xds_servers\": [\n"
        + "}";
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"

            + "        \"server\": {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
    BootstrapperImpl.xdsDataErrorHandlingEnabled = true;
            + "                \"sts_service\": {\n"
  @Test
        .isEqualTo("Server " + SERVER_URI + ": no supported channel credentials found");
    String rawData = "{\n"
        getNodeBuilder()
            + "      \"channel_creds\": [\n"
        + "      ]\n"
        + "      ]\n"
        + "    \"locality\": {},\n"
  }
package io.grpc.xds;
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "      \"zone\": \"ENVOY_ZONE\",\n"
  @Test
            + "    \"gcp_id\": {\n"
        + "      \"server_features\": [\"fail_on_data_errors\"]\n"
        getNodeBuilder()
      fail("exception expected");
        + "    {\n"
            + "}";
        return rawData;
            + "            \"time_out\": {\"seconds\": 10}\n"
        + "  \"xds_servers\": [\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "  }\n"
    } catch (XdsInitializationException expected) {
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    String rawData = "{\n"
      fail("should fail");
    final String customPath = "/home/bootstrap.json";
  }
}
      bootstrapper.bootstrap();
        + "      \"channel_creds\": [\n"
            + "      }\n" // end config
                ImmutableMap.of(
  public void parseBootstrap_multipleXdsServers() throws XdsInitializationException {
        + "  \"xds_servers\": [\n"
  }
        + "    \"cluster\": \"ENVOY_CLUSTER\",\n"
            .setLocality(Locality.create("", "", ""))
  }
        bootstrapper::bootstrap);
            + "              \"channel_credentials\": {\"google_default\": {}},\n"
import org.junit.After;
        + "    }\n"
                    "ENVOY_PORT",
        + "}";
        + "    }\n"
        + "      \"channel_creds\": [\n"

            + "              \"call_credentials\": [{\n"
    bootstrapper.bootstrapConfigFromSysProp = null;
    bootstrapper.bootstrapPathFromEnvVar = null;
  public void parseBootstrap_grpcServerResourceId() throws XdsInitializationException {
            + "    },\n" // end gcp_id
        + "  },\n"
    return
        + "        {\"type\": \"insecure\"}\n"
        "{\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "    {\n"
  }
  public void notFound() {
        + "      ]\n"
        + "  },\n"
    try {
            + "      \"config\": {\"path\": \"/etc/secret/certs\"}\n"
  }
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
 *
  private static BootstrapperImpl.FileReader createFileReader(
import io.grpc.InsecureChannelCredentials;
        .isEqualTo("xdstp://a.com/envoy.config.listener.v3.Listener/%s");
import io.grpc.xds.client.Bootstrapper.ServerInfo;
        + "        {\"type\": \"insecure\"}\n"
        + "  \"xds_servers\": [\n"
        + "  },\n"
        + "      \"channel_creds\": [\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
    assertThat(authorityInfo.xdsServers().get(0).target()).isEqualTo(SERVER_URI);
        + "    {\n"
    assertThat(serverInfoList.get(0).target())
    bootstrapper.bootstrap();
            + "  \"certificate_providers\": {\n"
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
      bootstrapper.bootstrap();
    String rawData = "{\n"
  }
  }
        + "    }\n"
            + "                  \"subject_token_path\": \"/etc/secret/sajwt.token\"\n"
            + "      \"plugin_name\": \"meshca\",\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "    {\n"
                ImmutableMap.of(

        + "        {\"type\": \"insecure\"}\n"
        + "}";
        + "        {\"type\": \"insecure\"}\n"
    String rawData = "{\n"
            + "              \"target_uri\": \"meshca.com\",\n"

    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);

        .isEqualTo("xdstp://a.com/faketype/%s");
            + "        \"key_type\": \"RSA\",\n"
  public void badFederationConfig() {
    assertThat(certProviders).isNotNull();
      throws XdsInitializationException {
            + "  \"xds_servers\": [],\n"
        + "      \"server_features\": []\n"
        + "      \"channel_creds\": [\n"
        + "    }\n"
        + "  \"authorities\": {\n"
    BootstrapInfo info = bootstrapper.bootstrap();
      assertThat(expected).hasMessageThat().contains("value '234.0' for key 'plugin_name' in");
            .addClientFeatures(GrpcBootstrapperImpl.CLIENT_FEATURE_RESOURCE_IN_SOTW);
  }
            + "        \"key_type\": \"RSA\",\n"
        + "      \"server_features\": [\"trusted_xds_server\"]\n"
            + "      \"plugin_name\": \"meshca\"\n"
        + "        {\"type\": \"insecure\"}\n"
    assertThat(serverInfo.ignoreResourceDeletion()).isFalse();
            + "        \"certificate_lifetime\": {\"seconds\": 86400},\n"
      public String readFile(String path) throws IOException {
        + "        {\"type\": \"insecure\"}\n"


        + "    {\n"
        + "      \"sub_zone\": \"ENVOY_SUBZONE\"\n"
    Bootstrapper.CertificateProviderInfo gcpId = certProviders.get("gcp_id");
        + "    \"id\": \"ENVOY_NODE_ID\",\n"
    try {
 */
  @Test
    info = bootstrapper.bootstrap();
        + "        }\n"
            + "  \"certificate_providers\": {\n"
import io.grpc.internal.GrpcUtil;
        + "}";
        + "  \"xds_servers\": [\n"
            + "  \"server_listener_resource_name_template\": \"grpc/serverx=%s\"\n"
  public void parseBootstrap_serverWithoutServerUri() throws XdsInitializationException {
        + "      ],\n"
        + "    {\n"
  }
    originalBootstrapConfigFromSysProp = bootstrapper.bootstrapConfigFromSysProp;
        + "      ],\n"
        .isEqualTo("trafficdirector-bar.googleapis.com:443");
      }
            + "    \"file_provider\": {\n"
        + "  \"xds_servers\": [\n"
        + "        {\"type\": \"insecure\"}\n"
  public void parseBootstrap_noXdsServers() {
        + "  \"xds_servers\": [\n"
    } catch (XdsInitializationException expected) {
            + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "  \"xds_servers\": [\n"
        + "    {\n"
    bootstrapper.bootstrapConfigFromEnvVar = null;
        + "    {\n"
    originalBootstrapPathFromSysProp = bootstrapper.bootstrapPathFromSysProp;
            + "    \"gcp_id\": {\n"
            + "            \"google_grpc\": {\n"
    try {
  public void parseBootstrap_badPluginName() throws XdsInitializationException {
        + "  ]\n"
        + "  \"xds_servers\": [\n"
  private static final String SERVER_URI = "trafficdirector.googleapis.com:443";
        + "  \"authorities\": {\n"
        bootstrapper::bootstrap);
            + "  \"xds_servers\": [],\n"
 *
    XdsInitializationException e = assertThrows(XdsInitializationException.class,
    bootstrapper.bootstrapPathFromEnvVar = null;
            .setUserAgentVersion(buildVersion.getImplementationVersion())
            .setLocality(Locality.create("ENVOY_REGION", "ENVOY_ZONE", "ENVOY_SUBZONE"))
        + "    \"id\": \"ENVOY_NODE_ID\",\n"
        + "    }\n"
 * Licensed under the Apache License, Version 2.0 (the "License");
            + "      }\n" // end config

    Map<String, ?> meshCaConfig = gcpId.config();
        + "      ]\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);

    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "                  \"token_exchange_service\": \"securetoken.googleapis.com\",\n"
    assertThat(info.authorities()).hasSize(1);

            + "}";
        + "        {\"type\": \"tls\"}\n"
            + "  \"certificate_providers\": {\n"
            + "      \"config\": {\"path\": \"/etc/secret/certs\"}\n"
        + "    }\n"
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
@RunWith(JUnit4.class)
    assertThat(serverInfoList.get(1).target())
        + "    \"metadata\": {\n"
        + "}";
    XdsInitializationException e = Assert.assertThrows(XdsInitializationException.class,
            .setCluster("ENVOY_CLUSTER")
            .addClientFeatures(GrpcBootstrapperImpl.CLIENT_FEATURE_DISABLE_OVERPROVISIONING)
  @Test
            + "        \"key_size\": 2048,\n"
  }
        + "  ]\n"

        + "      \"TRAFFICDIRECTOR_NETWORK_NAME\": \"VPC_NETWORK_NAME\"\n"
  }
        + "        {\"type\": \"insecure\"}\n"
        + "    }\n"
    bootstrapper.bootstrapPathFromSysProp = null;
        + "  \"xds_servers\": [\n"
    // Should be false when env var is not enabled
  @Test

    assertThat(info.servers()).hasSize(1);
  public void serverFeature_failOnDataErrors() throws XdsInitializationException {
import static org.junit.Assert.assertThrows;
                    "TRAFFICDIRECTOR_NETWORK_NAME",
        + "  ]\n"
    saveEnvironment();
  private final GrpcBootstrapperImpl bootstrapper = new GrpcBootstrapperImpl();
        "{\n"
    }
    Bootstrapper.CertificateProviderInfo fileProvider = certProviders.get("file_provider");
  @Before
        Node.newBuilder()
        + "    }\n"
    // Only ignore_resource_deletion feature enabled: confirm it's on, and xds_v3 is off.
  @Test
    assertThat(e).hasMessageThat()
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
          "client_listener_resource_name_template: 'xdstp://wrong/' does not start with "
    assertThat(serverInfo.ignoreResourceDeletion()).isFalse();
    bootstrapper.bootstrapPathFromEnvVar = BOOTSTRAP_FILE_PATH;
        + "      ]\n"
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
        + "    }\n"
                    "ENVOY_PORT",
        + "          ]\n"
        + "  \"xds_servers\": [\n"
      fail("exception expected");
        + "    {\n"
        + "    }\n"
    assertThat(serverInfo.isTrustedXdsServer()).isTrue();
            .build());
    BootstrapInfo info = bootstrapper.bootstrap();
        + "        {\"type\": \"tls\"}, {\"type\": \"loas\"}\n"
    Map<String, Bootstrapper.CertificateProviderInfo> certProviders = info.certProviders();
        + "    \"a.com\": {\n"
        + "    {\n"
  public void useV2ProtocolByDefault() throws XdsInitializationException {
    assertThat(fileProvider.config()).isInstanceOf(Map.class);
    originalBootstrapPathFromEnvVar = bootstrapper.bootstrapPathFromEnvVar;
        + "      \"sub_zone\": \"ENVOY_SUBZONE\"\n"
    assertThat(info.servers()).hasSize(2);
        + "      \"channel_creds\": [\n"
  public void fallbackToFilePathFromSystemProperty() throws XdsInitializationException {
        .isEqualTo("xdstp://a.com/v1.Listener/id-%s");
            + "                \"sts_service\": {\n"
        + "  ],\n"
import io.grpc.xds.client.XdsInitializationException;
        "{\n"

  @Test
    bootstrapper.bootstrapConfigFromSysProp = originalBootstrapConfigFromSysProp;
        + "      \"region\": \"ENVOY_REGION\",\n"
        + "      \"zone\": \"ENVOY_ZONE\",\n"
        + "  \"node\": {\n"
  }
        + "      \"channel_creds\": [\n"
        + "    {\n"

            .setBuildVersion(buildVersion.toString())
        + "  ]\n"
        + "    {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "  }\n"
            + "              \"channel_credentials\": {\"google_default\": {}},\n"
        + "    },\n"
            + "    },\n" // end gcp_id
        + "    {\n"
          .isEqualTo("Invalid bootstrap: 'plugin_name' does not exist.");
      assertThat(e).hasMessageThat().isEqualTo(
            + "    \"gcp_id\": {\n"
            + "            },\n" // end google_grpc
            + "  }\n"
            + "        \"renewal_grace_period\": {\"seconds\": 3600},\n"
        + "        {\"type\": \"insecure\"}\n"
            + "      \"config\": {\n"

    assertThat(meshCaConfig.get("key_size")).isEqualTo(2048);
            .setMetadata(
        bootstrapper::bootstrap);
        + "    {\n"
    assertThat(fileProvider.pluginName()).isEqualTo("file_watcher");
    originalBootstrapConfigFromEnvVar = bootstrapper.bootstrapConfigFromEnvVar;
import io.grpc.xds.client.Bootstrapper;
                    "TRAFFICDIRECTOR_INTERCEPTION_PORT",
  }
        assertThat(path).isEqualTo(expectedPath);
        + "  \"xds_servers\": [\n"
        + "    },\n"
        + "      ]\n"
        + "    \"metadata\": {\n"
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "        {\"type\": \"insecure\"}\n"
    BootstrapperImpl.xdsDataErrorHandlingEnabled = false;
        + "      ],\n"
        + "        {\"type\": \"insecure\"}\n"
        + "    }\n"
        + "  ]\n"
            .build());
        + "      \"client_listener_resource_name_template\": \"xdstp://a.com/v1.Listener/id-%s\"\n"
        + "  ]\n"
    assertThat(e).hasMessageThat()
        + "      \"region\": \"ENVOY_REGION\",\n"

      assertThat(expected).hasMessageThat().startsWith("Cannot find bootstrap configuration");
    assertThat(serverInfo.failOnDataErrors()).isFalse();
    } catch (XdsInitializationException expected) {
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
    BootstrapInfo info = bootstrapper.bootstrap();
            .setCluster("ENVOY_CLUSTER")
  public void parseBootstrap_emptyServers_throws() {
            + "    },\n" // end gcp_id
        + "    }\n"
        + "}";
        + "  ]\n"

        + "  \"client_default_listener_resource_name_template\": \"xdstp://a.com/faketype/%s\",\n"
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
            + "  }\n"
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
        + "}";
        + "    \"metadata\": {\n"
        + "    {\n"
  private String originalBootstrapConfigFromSysProp;
            + "        \"location\": \"https://container.googleapis.com/v1/project/test-project1/locations/test-zone2/clusters/test-cluster3\"\n"
        + "      ],\n"
    String rawData = "{\n"
import io.grpc.xds.client.EnvoyProtoData.Node;
      fail("should fail");
import org.junit.Before;
            + "  \"xds_servers\": [],\n"

    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "  ],\n"
            + "            },\n" // end google_grpc

        + "      ]\n"
                    "TRAFFICDIRECTOR_NETWORK_NAME",
        + "      \"channel_creds\": [\n"

  public void parseBootstrap_missingPluginName() {

  public void parseAuthorities() throws Exception {
    assertThat(info.clientDefaultListenerResourceNameTemplate()).isEqualTo("%s");
            .setId("ENVOY_NODE_ID")

        + "      \"server_features\": [\"ignore_resource_deletion\"]\n"
  }
        + "}";
        + "    }\n"
 * you may not use this file except in compliance with the License.


    assertThat(info.servers()).hasSize(1);
    } catch (ClassCastException expected) {
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "      \"channel_creds\": [\n"
        + "  \"node\": {\n"
    BootstrapInfo info = bootstrapper.bootstrap();
            + "        \"certificate_lifetime\": {\"seconds\": 86400},\n"
    String rawData =
        + "}";
        + "      \"channel_creds\": [\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
    String rawData = "{\n"

    String rawData = "{\n"
        + "      \"zone\": \"ENVOY_ZONE\",\n"
    bootstrapper.bootstrapConfigFromEnvVar = originalBootstrapConfigFromEnvVar;
    bootstrapper.bootstrapPathFromSysProp = originalBootstrapPathFromSysProp;
 * Unless required by applicable law or agreed to in writing, software
        + "}";

    String rawData = "{\n"
  }
 * You may obtain a copy of the License at
        + "      ]\n"
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
        + "    }\n"
                    "TRAFFICDIRECTOR_INTERCEPTION_PORT",
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "  \"xds_servers\": [\n"
            + "  \"xds_servers\": [\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
            + "  \"xds_servers\": [\n"
        + "}";

        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "  ]\n "
  private void saveEnvironment() {
        + "        {\"type\": \"unsupported\"}, {\"type\": \"insecure\"}, {\"type\": \"tls\"}\n"
    bootstrapper.setFileReader(createFileReader(customPath, rawData));
        + "      ]\n"
        + "}";
  public void parseBootstrap_useFirstSupportedChannelCredentials()
        + "    }\n"
        + "      \"channel_creds\": [\n"
      assertThat(expected)
          .hasMessageThat()
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
 * Copyright 2019 The gRPC Authors
        + "  ]\n"
  @Test

  @Test
  private boolean originalExperimentalXdsFallbackFlag;
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());

        + "  \"xds_servers\": [\n"

        + "      \"channel_creds\": [\n"
        + "    }\n"
    }
    assertThat(info.serverListenerResourceNameTemplate()).isEqualTo("grpc/serverx=%s");
        + "    {\n"
    String rawData = "{\n"
    String rawData =
        + "    }\n"
            + "        \"key_size\": 2048,\n"
        + "      \"TRAFFICDIRECTOR_NETWORK_NAME\": \"VPC_NETWORK_NAME\"\n"
            + "      \"config\": {\n"
            + "                  \"token_exchange_service\": \"securetoken.googleapis.com\",\n"
  @Test
            + "          \"grpc_services\": [{\n"
            + "                  \"subject_token_path\": \"/etc/secret/sajwt.token\"\n"
        + "      \"TRAFFICDIRECTOR_INTERCEPTION_PORT\": \"ENVOY_PORT\",\n"
        + "        {\"type\": \"insecure\"}\n"
    BootstrapInfo info = bootstrapper.bootstrap();
    GrpcBuildVersion buildVersion = GrpcUtil.getGrpcBuildVersion();
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
                    "ENVOY_PORT",
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
        + "      \"channel_creds\": [\n"

            + "}";
            + "        \"server\": {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
                ImmutableMap.of(
        + "    \"id\": \"ENVOY_NODE_ID\",\n"
    verifyNoInteractions(reader);
        + "      \"channel_creds\": [\n"
    try {

        + "    }\n"

        + "      \"server_features\": [\"xds_v3\"]\n"
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
  @Test
        + "  \"xds_servers\": [\n"
        + "    }\n"
            + "          \"grpc_services\": [{\n"
  }
        + "  },\n"
        + "          \"channel_creds\": [\n"
        + "      \"TRAFFICDIRECTOR_INTERCEPTION_PORT\": \"ENVOY_PORT\",\n"
        + "    }\n"
            + "}";
        + "      ]\n"
  private static Node.Builder getNodeBuilder() {
        + "      \"server_uri\": \"" + SERVER_URI + "\"\n"
        .isInstanceOf(InsecureChannelCredentials.class);
            + "      \"plugin_name\": \"file_watcher\",\n"

    assertThat(gcpId.config()).isInstanceOf(Map.class);
            + "        \"certificate_lifetime\": {\"seconds\": 86400},\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "  ]\n"
    }

        + "    \"locality\": {\n"
    bootstrapper.bootstrapPathFromSysProp = customPath;
            + "    \"file_provider\": {\n"
    BootstrapInfo info = bootstrapper.bootstrap();
import io.grpc.internal.GrpcUtil.GrpcBuildVersion;
    String rawData = "{\n"
  }
            + "      ]\n"
    BootstrapInfo info = bootstrapper.bootstrap();
            + "        {\"type\": \"insecure\"}\n"
  @Test
        + "    }\n"
            + "            \"google_grpc\": {\n"
    } catch (ClassCastException expected) {
        + "    \"cluster\": \"ENVOY_CLUSTER\",\n"
        + "    }\n"
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
  public void parseBootstrap_IgnoreIrrelevantFields() throws XdsInitializationException {
  }
  @Test
  }
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "}";
  @Test
  public void serverFeatureTrustedXdsServer() throws XdsInitializationException {
        + "      \"channel_creds\": [\n"
        + "}";
            + "        \"location\": \"https://container.googleapis.com/v1/project/test-project1/locations/test-zone2/clusters/test-cluster3\"\n"
        + "      ]\n"
    assertThat(e).hasMessageThat().isEqualTo("Invalid bootstrap: missing 'server_uri'");
        .isEqualTo("Invalid bootstrap: server " + SERVER_URI + " 'channel_creds' required");
  @Test
        + "    }\n"
        + "      ]\n"
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
        + "  \"xds_servers\": [\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    assertThat(authorityInfo.clientListenerResourceNameTemplate())
    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
  public void serverFeatures_ignoresUnknownValues() throws XdsInitializationException {
        + "      \"TRAFFICDIRECTOR_INTERCEPTION_PORT\": \"ENVOY_PORT\",\n"
          .hasMessageThat()
    String rawData = "{\n"
            + "      }\n" // end config
        + "      \"TRAFFICDIRECTOR_NETWORK_NAME\": \"VPC_NETWORK_NAME\"\n"
            + "    }\n"
    assertThat(info.clientDefaultListenerResourceNameTemplate())
                    "VPC_NETWORK_NAME"))
        + "    }\n"
            .setId("ENVOY_NODE_ID")
  @Test
      fail("exception expected");
        bootstrapper::bootstrap);
        + "    \"cluster\": \"ENVOY_CLUSTER\",\n"
    String rawData = "{\n"
        + "  \"xds_servers\": [\n"
    BootstrapInfo info = bootstrapper.bootstrap();
      final String expectedPath, final String rawData) {
        + "      \"channel_creds\": [\n"
        + "  \"xds_servers\": [\n"
        + "}";
        + "      \"client_listener_resource_name_template\": \"xdstp://wrong/\"\n"
 *
        + "        {\n"
        + "    {\n"
            + "                }\n"
        + "  }\n"
            + "            \"time_out\": {\"seconds\": 10}\n"
  public void useV3ProtocolIfV3FeaturePresent() throws XdsInitializationException {
      @Override
  @Test
            + "}";

  private String originalBootstrapConfigFromEnvVar;

        + "    \"id\": \"ENVOY_NODE_ID\",\n"
        + "      \"TRAFFICDIRECTOR_INTERCEPTION_PORT\": \"ENVOY_PORT\",\n"
  @After
            + "      \"config\": {\"path\": \"/etc/secret/certs\"}\n"

            + "              \"channel_credentials\": {\"google_default\": {}},\n"
import static org.mockito.Mockito.mock;
import org.junit.runner.RunWith;
  public void parseClientDefaultListenerResourceNameTemplate() throws Exception {
    bootstrapper.bootstrapPathFromEnvVar = null;
        + "  ]\n"
    BootstrapInfo info = bootstrapper.bootstrap();
      fail("exception expected");

        + "  \"xds_servers\": [\n"
            + "              }]\n" // end call_credentials
  @Test
        + "  ]\n"

  private String originalBootstrapPathFromEnvVar;
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "  \"certificate_providers\": {\n"
    assertThat(info.node()).isEqualTo(
    info = bootstrapper.bootstrap();
            + "      \"plugin_name\": \"meshca\",\n"
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            .setUserAgentName(buildVersion.getUserAgent())
  public void serverFeatureIgnoreResourceDeletion_xdsV3() throws XdsInitializationException {
        + "      \"sub_zone\": \"ENVOY_SUBZONE\"\n"
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
  }
        + "    {\n"
    assertThat(info.node()).isEqualTo(
    originalExperimentalXdsFallbackFlag = CommonBootstrapperTestUtils.setEnableXdsFallback(true);
    bootstrapper.bootstrapConfigFromSysProp = rawData;
        + "    \"cluster\": \"ENVOY_CLUSTER\",\n"
        "{\n"
    }
            + "              }]\n" // end call_credentials
    // Defaults to "xdstp://<authority_name>>/envoy.config.listener.v3.Listener/%s"
    assertThat(authorityInfo.clientListenerResourceNameTemplate())
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
        + "  ]\n"
        + "  \"xds_servers\": [\n"
  }
    BootstrapInfo info = bootstrapper.bootstrap();
            + "          \"api_type\": \"GRPC\",\n"
    bootstrapper.bootstrapPathFromEnvVar = originalBootstrapPathFromEnvVar;
  }
        + "        {\"type\": \"insecure\"}\n"
        + "      ],\n"
        + "}";
        + "          \"server_uri\": \"td2.googleapis.com:443\",\n"
            + "          \"api_type\": \"GRPC\",\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "  \"node\": {\n"
import static org.junit.Assert.fail;
    rawData = "{\n"
        + "      ],\n"
        + "      ],\n"
            + "            },\n" // end google_grpc
            + "          }]\n" // end grpc_services
    BootstrapperImpl.FileReader reader = mock(BootstrapperImpl.FileReader.class);
    List<ServerInfo> serverInfoList = info.servers();
        + "    \"locality\": {\n"
        + "      \"ignore\": \"something irrelevant\","
        + "    {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "    }\n"

            + "}";
    assertThat(serverInfo.isTrustedXdsServer()).isTrue();
            + "  \"certificate_providers\": {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "      \"zone\": \"ENVOY_ZONE\",\n"
    XdsInitializationException e = assertThrows(XdsInitializationException.class,
    rawData = "{\n"
    XdsInitializationException e = assertThrows(XdsInitializationException.class,
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
        + "      \"xds_servers\": [\n"
    bootstrapper.setFileReader(reader);
/** Unit tests for {@link Bootstrapper}. */
    assertThat(serverInfo.implSpecificConfig()).isInstanceOf(InsecureChannelCredentials.class);
    bootstrapper.setFileReader(mock(BootstrapperImpl.FileReader.class));
  }
    String rawData =
        + "    }\n"

            + "          \"api_type\": \"GRPC\",\n"
        + "        {\"type\": \"insecure\"}\n"

      assertThat(expected)
  @Test
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
    };
            .setMetadata(
        + "    \"a.com\": {\n"
    String rawData = "{\n"
    String rawData =
    assertThat(authorityInfo.xdsServers().get(0).target()).isEqualTo("td2.googleapis.com:443");
        + "}";
  }


  public void parseBootstrap_missingServerChannelCreds() {
            + "            \"time_out\": {\"seconds\": 10}\n"
  @Test
 * limitations under the License.
        + "    \"a.com\": {\n"
import static org.mockito.Mockito.verifyNoInteractions;
    assertThat(e).hasMessageThat()
import org.junit.runners.JUnit4;
        + "  \"xds_servers\": [\n"
            + "      \"plugin_name\": \"meshca\",\n"
        + "  \"xds_servers\": [\n"
    bootstrapper.setFileReader(mock(BootstrapperImpl.FileReader.class));
    bootstrapper.bootstrapPathFromEnvVar = null;
    rawData = "{\n"

        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    BootstrapInfo info = bootstrapper.bootstrap();
    String rawData = "{\n"
    // ignore_resource_deletion features enabled: confirm both are on.
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
            + "      ]\n"
        + "        {\"type\": \"insecure\"}\n"

  }

        + "  \"ignore\": \"something irrelevant\"\n"
  public void parseBootstrap_singleXdsServer() throws XdsInitializationException {
        + "    }\n"
            + "    }\n"
          .isEqualTo("Invalid bootstrap: 'config' does not exist.");

  @Test
            + "  ],\n"
            + "            \"google_grpc\": {\n"
            .setMetadata(
        + "    \"metadata\": {\n"
            + "      \"plugin_name\": \"file_watcher\",\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    BootstrapInfo info = bootstrapper.bootstrap();
        + "      \"channel_creds\": [\n"

    assertThat(serverInfo.target()).isEqualTo(SERVER_URI);
            + "    },\n" // end gcp_id
        + "}";
  @Test
  @Test
              + "xdstp://a.com/");
        + "    {\n"
        + "  },\n"
        + "      \"server_uri\": \"trafficdirector-bar.googleapis.com:443\",\n"
        + "      ]\n"
    String rawData = "{\n"
        .isEqualTo("trafficdirector-foo.googleapis.com:443");
        + "    {\n"
    assertThat(e).hasMessageThat().isEqualTo("Invalid bootstrap: 'xds_servers' is empty");
  }
        + "    }\n"
            + "        \"renewal_grace_period\": {\"seconds\": 3600},\n"
            + "    }\n"
import org.junit.Test;
            + "    \"gcp_id\": {\n"
            + "    \"gcp_id\": {\n"
    bootstrapper.setFileReader(createFileReader(BOOTSTRAP_FILE_PATH, rawData));
      assertThat(expected).hasMessageThat().contains("value 'badValue' for key 'config' in");
            + "    }\n"
    } catch (XdsInitializationException e) {
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
    assertThat(serverInfoList.get(0).implSpecificConfig())
  @Test
    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
        + "    \"cluster\": \"ENVOY_CLUSTER\",\n"
        + "    },\n"

        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "    },\n"
        + "      \"region\": \"ENVOY_REGION\",\n"
        + "      \"server_uri\": \"" + SERVER_URI + "\",\n"
        + "            {\"type\": \"insecure\"}\n"

    ServerInfo serverInfo = Iterables.getOnlyElement(info.servers());
        + "  ]\n"
        + "    {\n"
        + "      \"server_uri\": \"trafficdirector-foo.googleapis.com:443\",\n"
        + "        {\"type\": \"insecure\"}\n"
  @Test
