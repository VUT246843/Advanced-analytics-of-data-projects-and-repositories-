  protected BootstrapInfo.Builder bootstrapBuilder(Map<String, ?> rawData)
import com.google.common.annotations.VisibleForTesting;

  }
        } else {
  protected abstract String getJsonContent() throws IOException, XdsInitializationException;
    return bootstrap(rawBootstrap);
import io.grpc.internal.GrpcUtil.GrpcBuildVersion;
        if (rawAuthorityServers == null || rawAuthorityServers.isEmpty()) {
  /**
      throws XdsInitializationException {
  @VisibleForTesting
      "GRPC_EXPERIMENTAL_XDS_DATA_ERROR_HANDLING";
    }
    ImmutableList.Builder<ServerInfo> servers = ImmutableList.builder();

 *     http://www.apache.org/licenses/LICENSE-2.0
      // "For forward compatibility reasons, the client will ignore any entry in the list that it
    builder.serverListenerResourceNameTemplate(serverResourceId);
    Map<String, ?> rawAuthoritiesMap =
    List<Map<String, ?>> serverConfigList = JsonUtil.checkObjectList(rawServerConfigs);
        }
      Map<String, CertificateProviderInfo> certProviders = new HashMap<>(certProvidersBlob.size());
  @VisibleForTesting
        nodeBuilder.setMetadata(metadata);

        logger.log(XdsLogLevel.INFO, "cert provider: {0}, plugin name: {1}", name, pluginName);
  }
      boolean resourceTimerIsTransientError = false;
      if (cluster != null) {

  public static final String GRPC_EXPERIMENTAL_XDS_DATA_ERROR_HANDLING =
    }
    }
      logger.log(
    }
      for (String authorityName : rawAuthoritiesMap.keySet()) {
 * You may obtain a copy of the License at
  @Override

    Node.Builder nodeBuilder = Node.newBuilder();


 *
        clientDefaultListener);
        }
        } else if (!clientListnerTemplate.startsWith(prefix)) {
    if (clientDefaultListener != null) {
import io.grpc.internal.JsonUtil;

 *
import com.google.common.collect.ImmutableMap;
        JsonUtil.getString(rawData, "client_default_listener_resource_name_template");
import java.util.Map;
          zone = JsonUtil.getString(rawLocality, "zone");
        Map<String, ?> config = checkForNull(JsonUtil.getObject(valueMap, "config"), "config");
    logger.log(XdsLogLevel.INFO, "Configured with {0} xDS servers", rawServerConfigs.size());
/*
 * Copyright 2021 The gRPC Authors
      }
    return builder;
  }
    if (certProvidersBlob != null) {
      servers = ImmutableList.of(servers.get(0));
   */
        XdsLogLevel.INFO, "server_listener_resource_name_template: {0}", serverResourceId);
   */
      throw new XdsInitializationException("Invalid bootstrap: 'xds_servers' does not exist.");
    builder.servers(servers);

  }
      return new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8);
            authorityName, AuthorityInfo.create(clientListnerTemplate, authorityServers));
            CertificateProviderInfo.create(pluginName, config);
    try {
      jsonContent = getJsonContent();
      logger.log(XdsLogLevel.INFO, "Configured with {0} cert providers", certProvidersBlob.size());
      }
      SERVER_FEATURE_RESOURCE_TIMER_IS_TRANSIENT_ERROR = "resource_timer_is_transient_error";
      }
    if (value == null) {
    }
    for (Map<String, ?> serverConfig : serverConfigList) {
      }
    List<?> rawServerConfigs = JsonUtil.getList(rawData, "xds_servers");
    nodeBuilder.setUserAgentVersion(buildVersion.getImplementationVersion());
}
      Object implSpecificConfig = getImplSpecificConfig(serverConfig, serverUri);
          ignoreResourceDeletion = true;
        }
              resourceTimerIsTransientError, failOnDataErrors));
            rawAuthorityServers = ImmutableList.of(rawAuthorityServers.get(0));
              serverFeatures != null
      "envoy.lb.does_not_support_overprovisioning";
      }
   * Reads and parses bootstrap config. The config is expected to be in JSON format.
    logger.log(

  }
        String zone = "";
        String clientListnerTemplate =
        nodeBuilder.setLocality(locality);
      boolean ignoreResourceDeletion = false;
        failOnDataErrors = xdsDataErrorHandlingEnabled
  protected FileReader reader = LocalFileReader.INSTANCE;
        String subZone = "";
    GrpcBuildVersion buildVersion = GrpcUtil.getGrpcBuildVersion();


    }
        logger.log(XdsLogLevel.INFO, "Server features: {0}", serverFeatures);
import io.grpc.InternalLogId;
            && serverFeatures.contains(SERVER_FEATURE_RESOURCE_TIMER_IS_TRANSIENT_ERROR);
    } catch (IOException e) {
      if (metadata != null) {
    INSTANCE;
      throw new XdsInitializationException("Fail to read bootstrap file", e);
  @SuppressWarnings("unchecked")
  }
  @VisibleForTesting


  protected abstract Object getImplSpecificConfig(Map<String, ?> serverConfig, String serverUri)
    }
  public void setFileReader(FileReader reader) {
import java.util.List;

  private List<ServerInfo> parseServerInfos(List<?> rawServerConfigs, XdsLogger logger)
            XdsLogLevel.INFO, "client_listener_resource_name_template: {0}", clientListnerTemplate);
public abstract class BootstrapperImpl extends Bootstrapper {
        JsonUtil.getString(rawData, "server_listener_resource_name_template");

        String prefix = XDSTP_SCHEME + "//" + authorityName + "/";
    String readFile(String path) throws IOException;
import java.nio.charset.StandardCharsets;
  protected enum LocalFileReader implements FileReader {
      // does not understand, regardless of type."
          authorityServers = servers;
  public static final String CLIENT_FEATURE_DISABLE_OVERPROVISIONING =
      servers.add(
      }

    } catch (IOException e) {
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
 * you may not use this file except in compliance with the License.
    String jsonContent;
import io.grpc.internal.JsonParser;
    }
      }
  static boolean enableXdsFallback = GrpcUtil.getFlag(GRPC_EXPERIMENTAL_XDS_FALLBACK, true);
    try {
import java.util.HashMap;
  private static final String
        Locality locality = Locality.create(region, zone, subZone);
      rawBootstrap = (Map<String, ?>) JsonParser.parse(jsonContent);

  protected BootstrapperImpl() {
    return value;
import java.nio.file.Paths;
    if (rawServerConfigs == null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


        logger.log(XdsLogLevel.INFO, "xDS server authority: {0}", authorityName);
    String clientDefaultListener =
  private static final String SERVER_FEATURE_TRUSTED_XDS_SERVER = "trusted_xds_server";
    Map<String, ?> certProvidersBlob = JsonUtil.getObject(rawData, "certificate_providers");
    }
    nodeBuilder.setUserAgentName(buildVersion.getUserAgent());
                  && serverFeatures.contains(SERVER_FEATURE_TRUSTED_XDS_SERVER),
        certProviders.put(name, certificateProviderInfo);
        nodeBuilder.setCluster(cluster);
    logger.log(
      if (id != null) {
      String serverUri = JsonUtil.getString(serverConfig, "server_uri");
 * See the License for the specific language governing permissions and
      if (serverUri == null) {
        logger.log(XdsLogLevel.INFO, "Node id: {0}", id);
    if (rawAuthoritiesMap != null) {
    Map<String, ?> rawNode = JsonUtil.getObject(rawData, "node");

 */

          authorityServers = parseServerInfos(rawAuthorityServers, logger);

import io.grpc.internal.GrpcUtil;
      throw new XdsInitializationException(
    builder.node(nodeBuilder.build());
  public interface FileReader {
      throws XdsInitializationException;
  public static boolean xdsDataErrorHandlingEnabled
      throws XdsInitializationException {
            region, zone, subZone);
      if (serverFeatures != null) {
  }
  /**
          region = JsonUtil.getString(rawLocality, "region");
    }
        XdsLogLevel.INFO, "client_default_listener_resource_name_template: {0}",

 * limitations under the License.
      String cluster = JsonUtil.getString(rawNode, "cluster");
      throw new XdsInitializationException("Failed to parse JSON", e);
        Map<String, ?> valueMap = JsonUtil.getObject(certProvidersBlob, name);
        CertificateProviderInfo certificateProviderInfo =
import com.google.common.collect.ImmutableList;
          ServerInfo.create(serverUri, implSpecificConfig, ignoreResourceDeletion,
    @Override
  public static final String CLIENT_FEATURE_RESOURCE_IN_SOTW = "xds.config.resource-in-sotw";
          throw new XdsInitializationException(
            JsonUtil.getString(rawAuthority, "client_listener_resource_name_template");
    Map<String, ?> rawBootstrap;
        }
      builder.certProviders(certProviders);
    nodeBuilder.addClientFeatures(CLIENT_FEATURE_DISABLE_OVERPROVISIONING);
        List<?> rawAuthorityServers = JsonUtil.getList(rawAuthority, "xds_servers");
  @VisibleForTesting
      }
    String serverResourceId =
      String id = JsonUtil.getString(rawNode, "id");
import io.grpc.xds.client.EnvoyProtoData.Node;
        String pluginName =
          subZone = JsonUtil.getString(rawLocality, "sub_zone");


      Map<String, ?> rawLocality = JsonUtil.getObject(rawNode, "locality");
  private static final String SERVER_FEATURE_IGNORE_RESOURCE_DELETION = "ignore_resource_deletion";
  public BootstrapInfo bootstrap() throws XdsInitializationException {
  public BootstrapInfo bootstrap(Map<String, ?> rawData) throws XdsInitializationException {
      builder.authorities(authorityInfoMapBuilder.buildOrThrow());
        if (clientListnerTemplate == null) {
            checkForNull(JsonUtil.getString(valueMap, "plugin_name"), "plugin_name");
          clientListnerTemplate = prefix + "envoy.config.listener.v3.Listener/%s";
        if (rawLocality.containsKey("sub_zone")) {
  // Server features.
        if (rawLocality.containsKey("zone")) {
 */
import java.io.IOException;
    if (servers.size() > 1 && !enableXdsFallback) {
        List<ServerInfo> authorityServers;
 * Unless required by applicable law or agreed to in writing, software
          if (rawAuthorityServers.size() > 1 && !enableXdsFallback) {
    logger = XdsLogger.withLogId(InternalLogId.allocate("bootstrapper", null));
 *

        String region = "";
      "GRPC_EXPERIMENTAL_XDS_FALLBACK";
    BootstrapInfo.Builder builder = BootstrapInfo.builder();
/**
        }

      if (rawLocality != null) {
    return servers.build();
  @Override
        logger.log(
    List<ServerInfo> servers = parseServerInfos(rawServerConfigs, logger);
 * distributed under the License is distributed on an "AS IS" BASIS,


        Map<String, ?> rawAuthority = JsonUtil.getObject(rawAuthoritiesMap, authorityName);

  // Client features.
        if (serverFeatures.contains(SERVER_FEATURE_IGNORE_RESOURCE_DELETION)) {
      builder.clientDefaultListenerResourceNameTemplate(clientDefaultListener);
        logger.log(XdsLogLevel.INFO, "Locality region: {0}, zone: {1}, subZone: {2}",
        }
    logger.log(XdsLogLevel.INFO, "Build version: {0}", buildVersion);
 * A {@link Bootstrapper} implementation that reads xDS configurations from local file system.
        throw new XdsInitializationException("Invalid bootstrap: missing 'server_uri'");
          }
        if (rawLocality.containsKey("region")) {
    return bootstrapBuilder(rawData).build();
              "client_listener_resource_name_template: '" + clientListnerTemplate
    nodeBuilder.addClientFeatures(CLIENT_FEATURE_RESOURCE_IN_SOTW);
  public static final String GRPC_EXPERIMENTAL_XDS_FALLBACK =

    nodeBuilder.setBuildVersion(buildVersion.toString());
    if (rawNode != null) {
      boolean failOnDataErrors = false;
   * Reads the content of the file with the given path in the file system.
import java.nio.file.Files;
            && serverFeatures.contains(SERVER_FEATURE_FAIL_ON_DATA_ERRORS);
import io.grpc.Internal;
@Internal
  protected final XdsLogger logger;
  private static final String SERVER_FEATURE_FAIL_ON_DATA_ERRORS = "fail_on_data_errors";
          "Invalid bootstrap: '" + fieldName + "' does not exist.");
        resourceTimerIsTransientError = xdsDataErrorHandlingEnabled
    logger.log(XdsLogLevel.DEBUG, "Bootstrap configuration:\n{0}", rawBootstrap);
      List<?> serverFeatures = JsonUtil.getList(serverConfig, "server_features");
      for (String name : certProvidersBlob.keySet()) {
          XdsLogLevel.INFO, "Configured with {0} xDS server authorities", rawAuthoritiesMap.size());
package io.grpc.xds.client;
      Map<String, ?> metadata = JsonUtil.getObject(rawNode, "metadata");
  @VisibleForTesting
      logger.log(XdsLogLevel.INFO, "xDS server URI: {0}", serverUri);
  private static <T> T checkForNull(T value, String fieldName) throws XdsInitializationException {

                  + "' does not start with " + prefix);
    this.reader = reader;
      = GrpcUtil.getFlag(GRPC_EXPERIMENTAL_XDS_DATA_ERROR_HANDLING, false);
        logger.log(XdsLogLevel.INFO, "Node cluster: {0}", cluster);
    ImmutableMap.Builder<String, AuthorityInfo> authorityInfoMapBuilder = ImmutableMap.builder();
        nodeBuilder.setId(id);


        JsonUtil.getObject(rawData, "authorities");
 * Licensed under the Apache License, Version 2.0 (the "License");
        authorityInfoMapBuilder.put(
    }
    public String readFile(String path) throws IOException {
  }
  }
