import com.google.common.annotations.VisibleForTesting;
  }
      }
        if (config == null) {
  private static final String BOOTSTRAP_CONFIG_SYS_PROPERTY = "io.grpc.xds.bootstrapConfig";
class GrpcBootstrapperImpl extends BootstrapperImpl {
  String bootstrapConfigFromEnvVar = System.getenv(BOOTSTRAP_CONFIG_SYS_ENV_VAR);
  @GuardedBy("GrpcBootstrapperImpl.class")

        }


      }
  @VisibleForTesting
                                                          String serverUri)
  GrpcBootstrapperImpl() {
    } else {
          "Cannot find bootstrap configuration\n"
      jsonContent = bootstrapConfigFromEnvVar != null
import io.grpc.xds.client.XdsInitializationException;
        Map<String, ?> config = JsonUtil.getObject(channelCreds, "config");
        return provider.newChannelCredentials(config);
    if (channelCredentials == null) {
    String jsonContent;
 * See the License for the specific language governing permissions and
    if (rawChannelCredsList == null || rawChannelCredsList.isEmpty()) {
              + "- " + BOOTSTRAP_PATH_SYS_ENV_VAR + "\n"
      }
          ? bootstrapConfigFromEnvVar : bootstrapConfigFromSysProp;
  private static BootstrapInfo defaultBootstrap;

   *   <li>A filesystem path defined by environment variable "GRPC_XDS_BOOTSTRAP"</li>
  String bootstrapPathFromSysProp = System.getProperty(BOOTSTRAP_PATH_SYS_PROPERTY);
   *   <li>A filesystem path defined by Java System Property "io.grpc.xds.bootstrap"</li>
    return channelCredentials;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import io.grpc.ChannelCredentials;
    return info;
    if (jsonContent == null) {
   * <ol>
      jsonContent = reader.readFile(filePath);
import java.util.Map;
  protected String getJsonContent() throws XdsInitializationException, IOException {
      } else {
  @Override
      throws XdsInitializationException {

package io.grpc.xds;
  }
    }
  }
import com.google.common.collect.ImmutableMap;
    BootstrapInfo info = super.bootstrap(rawData);
  @VisibleForTesting
}
    return jsonContent;
      String type = JsonUtil.getString(channelCreds, "type");

      throws XdsInitializationException {
import java.util.List;
   * Gets the bootstrap config as JSON. Searches the config (or file of config) with the
              + "- " + BOOTSTRAP_CONFIG_SYS_PROPERTY + "\n\n");
import io.grpc.xds.client.BootstrapperImpl;
  private static final String BOOTSTRAP_PATH_SYS_ENV_VAR = "GRPC_XDS_BOOTSTRAP";
  @Override
   * following order:
import io.grpc.xds.client.XdsLogger;
 * Licensed under the Apache License, Version 2.0 (the "License");
      if (provider != null) {
      logger.log(XdsLogger.XdsLogLevel.INFO, "Reading bootstrap from " + filePath);
    }
        bootstrapPathFromEnvVar != null ? bootstrapPathFromEnvVar : bootstrapPathFromSysProp;
          config = ImmutableMap.of();
    if (info.servers().isEmpty()) {
  public BootstrapInfo bootstrap(Map<String, ?> rawData) throws XdsInitializationException {
  @Override
  }
 * You may obtain a copy of the License at
  private static final String BOOTSTRAP_CONFIG_SYS_ENV_VAR = "GRPC_XDS_BOOTSTRAP_CONFIG";
          .getProvider(type);
        parseChannelCredentials(JsonUtil.checkObjectList(rawChannelCredsList), serverUri);
      if (defaultBootstrapOverride == null) {
 *
      XdsCredentialsProvider provider =  XdsCredentialsRegistry.getDefaultRegistry()

            "Invalid bootstrap: server " + serverUri + " with 'channel_creds' type unspecified");
  }
    super();
    defaultBootstrapOverride = rawBootstrap;
              + "Environment variables searched:\n"
 *
  private static ChannelCredentials parseChannelCredentials(List<Map<String, ?>> jsonList,
    if (filePath != null) {
    }

  static synchronized void setDefaultBootstrapOverride(Map<String, ?> rawBootstrap) {

/*
  String bootstrapPathFromEnvVar = System.getenv(BOOTSTRAP_PATH_SYS_ENV_VAR);
    for (Map<String, ?> channelCreds : jsonList) {
import io.grpc.internal.JsonUtil;
    return null;
 * limitations under the License.
      throws XdsInitializationException {
 *     http://www.apache.org/licenses/LICENSE-2.0
   *   <li>Java System Property value of "io.grpc.xds.bootstrapConfig"</li>

    }
        throw new XdsInitializationException(
 * Unless required by applicable law or agreed to in writing, software
        defaultBootstrap = new GrpcBootstrapperImpl().bootstrap(defaultBootstrapOverride);
  }
    if (defaultBootstrap == null) {
import javax.annotation.Nullable;
   *   <li>Environment variable value of "GRPC_XDS_BOOTSTRAP_CONFIG"</li>
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
              + "- " + BOOTSTRAP_PATH_SYS_PROPERTY + "\n"
  @GuardedBy("GrpcBootstrapperImpl.class")

  String bootstrapConfigFromSysProp = System.getProperty(BOOTSTRAP_CONFIG_SYS_PROPERTY);
 */
              + "- " + BOOTSTRAP_CONFIG_SYS_ENV_VAR + "\n\n"
      throw new XdsInitializationException(

  private static final String BOOTSTRAP_PATH_SYS_PROPERTY = "io.grpc.xds.bootstrap";
    }
          "Invalid bootstrap: server " + serverUri + " 'channel_creds' required");
    }
  @VisibleForTesting

    }
    return defaultBootstrap;
          "Server " + serverUri + ": no supported channel credentials found");
  private static ChannelCredentials getChannelCredentials(Map<String, ?> serverConfig,
                                                            String serverUri)
  static synchronized BootstrapInfo defaultBootstrap() throws XdsInitializationException {
  private static Map<String, ?> defaultBootstrapOverride;
      throw new XdsInitializationException("Invalid bootstrap: 'xds_servers' is empty");
  protected Object getImplSpecificConfig(Map<String, ?> serverConfig, String serverUri)
   */
              + "Java System Properties searched:\n"
        defaultBootstrap = new GrpcBootstrapperImpl().bootstrap();
 * Copyright 2024 The gRPC Authors
      throw new XdsInitializationException(
import java.io.IOException;
      throw new XdsInitializationException(

   * </ol>
  @VisibleForTesting
  @Nullable
    return getChannelCredentials(serverConfig, serverUri);
 * you may not use this file except in compliance with the License.
  }
    List<?> rawChannelCredsList = JsonUtil.getList(serverConfig, "channel_creds");
    String filePath =
   *
      if (type == null) {
 *
      logger.log(XdsLogger.XdsLogLevel.INFO, "Reading bootstrap file from {0}", filePath);
    ChannelCredentials channelCredentials =
  /**
