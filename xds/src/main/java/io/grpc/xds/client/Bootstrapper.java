import io.grpc.Internal;
      return new AutoValue_Bootstrapper_CertificateProviderInfo(
    /** Returns the cert-providers config map. */
    public static AuthorityInfo create(
  public abstract static class AuthorityInfo {
  @Internal

     * </ul>
      return new AutoValue_Bootstrapper_BootstrapInfo.Builder()
  /**
import com.google.common.annotations.VisibleForTesting;
 * You may obtain a copy of the License at

      public abstract Builder serverListenerResourceNameTemplate(
     * name.
     * channel. Used only when the channel is created using an "xds:" URI with this authority
    public abstract Object implSpecificConfig();

     *

          resourceTimerIsTransientError, failOnDataErrors);

    /**

     * <p>The token "%s", if present in this string, will be replaced with the service authority
    /**
 * you may not use this file except in compliance with the License.
import com.google.common.collect.ImmutableMap;
     * <li>A gRPC server is created and the "server_listener_resource_name_template" field is an
   */
    @VisibleForTesting
     * map.
public abstract class Bootstrapper {
  }
     * "xdstp:" URI.</li>
import static com.google.common.base.Preconditions.checkArgument;
     * <p>Return value must start with {@code "xdstp://<authority_name>/"}.

 * Unless required by applicable law or agreed to in writing, software

    public abstract String clientDefaultListenerResourceNameTemplate();
    }

    public abstract ImmutableMap<String, ?> config();
   * Returns bootstrap configuration given by the raw data in JSON format.
     */
@Internal
import java.util.List;
  /**
          false, false, false, false);
   * Data class containing the results of reading bootstrap.
import com.google.auto.value.AutoValue;
  /**
/**
     *



import java.util.Map;

 */
     * <ul>
     *
     * authority of the URI will be used to select the relevant configuration in the
    /**

          .authorities(ImmutableMap.<String, AuthorityInfo>of());

import javax.annotation.Nullable;
     * <p>Defaults to the top-level server list {@link BootstrapInfo#servers()}. Must not be empty.
    }

 * See the License for the specific language governing permissions and

    public static ServerInfo create(

        boolean resourceTimerIsTransientError, boolean failOnDataErrors) {
  @Internal
     *
     * <p>The token "%s", if present in this string, will be replaced with %-encoded
 * limitations under the License.
     * the IP and port on which the server is listening. If the template starts with "xdstp:",
    public abstract static class Builder {
   * Map that represents the config for that plugin.

    public abstract ImmutableMap<String, AuthorityInfo> authorities();
     * "authorities" map. The token "%s", if present in this string, will be replaced with
     * authority.</li>
  @AutoValue
    /** Returns the node identifier to be included in xDS requests. */
     * authority of the URI will be used to select the relevant configuration in the "authorities"

  public abstract BootstrapInfo bootstrap() throws XdsInitializationException;
     *
import io.grpc.xds.client.EnvoyProtoData.Node;
  public static final String XDSTP_SCHEME = "xdstp:";
     * <p>If the same server is listed in multiple authorities, the entries will be de-duped (i.e.,
    /**
    public abstract ImmutableMap<String, CertificateProviderInfo> certProviders();
     *
import com.google.common.collect.ImmutableList;
     * A map of authority name to corresponding configuration.
   */

    @VisibleForTesting
     */
      public abstract Builder servers(List<ServerInfo> servers);
  }
    /**
     * "xdstp:" URI.</li>
     * A template for the name of the Listener resource to subscribe to for a gRPC client channel.

    public abstract boolean resourceTimerIsTransientError();
   * Data class containing Certificate provider information: the plugin-name and an opaque
     * starts with "xdstp:", the replaced string will be %-encoded.
    public abstract ImmutableList<ServerInfo> servers();
    public static ServerInfo create(String target, @Nullable Object implSpecificConfig) {
          CertificateProviderInfo> certProviders);
    throw new UnsupportedOperationException();

      return new AutoValue_Bootstrapper_AuthorityInfo(
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
        String clientListenerResourceNameTemplate, List<ServerInfo> xdsServers) {
     * <p>If starts with "xdstp:", will be interpreted as a new-style name, in which case the
      public abstract Builder authorities(Map<String, AuthorityInfo> authorities);
   * Data class containing xDS server information, such as server URI and channel credentials
 * Loads configuration information to bootstrap gRPC's integration of xDS protocol.
 *
     * resources for both authorities will be fetched on the same ADS stream).
  @Internal
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
     * <p>In any of those cases, it is an error if the specified authority is not present in this
/*
     *
    @AutoValue.Builder
    public abstract boolean ignoreResourceDeletion();
      return new AutoValue_Bootstrapper_ServerInfo(target, implSpecificConfig,
    @VisibleForTesting
     * <li>A gRPC client channel is created using an "xds:" URI that includes  an
  }
   * to be used for communication.
    public abstract String target();
  /**
     * but the "client_default_listener_resource_name_template" field above turns it into an

  @AutoValue
    public static Builder builder() {

    public abstract Node node();
 *
     */
     *
    }
          String clientDefaultListenerResourceNameTemplate);
  @AutoValue
     * <p>Defaults to {@code "%s"}.
     *
  public BootstrapInfo bootstrap(Map<String, ?> rawData) throws XdsInitializationException {
     * service authority (i.e., the path part of the target URI used to create the gRPC channel).
     *

   */
     * map.
      return new AutoValue_Bootstrapper_ServerInfo(target, implSpecificConfig,
    @VisibleForTesting
      public abstract Builder certProviders(@Nullable Map<String,
    @Nullable
        boolean ignoreResourceDeletion, boolean isTrustedXdsServer,
    public abstract String serverListenerResourceNameTemplate();

}
     *

     * <p>This is used in the following cases:
    public abstract boolean failOnDataErrors();
     *

 *
  public abstract static class ServerInfo {
     * Used only when the channel is created with an "xds:" URI with no authority.
    @Nullable
     */

    public abstract String clientListenerResourceNameTemplate();
  @AutoValue
     *
     * <p>There is no default; if unset, xDS-based server creation fails.
      public abstract BootstrapInfo build();
  public abstract static class BootstrapInfo {
    /** Returns the list of xDS servers to be connected to. Must not be empty. */
          ignoreResourceDeletion, isTrustedXdsServer,

     *
          pluginName, ImmutableMap.copyOf(config));


    }
          @Nullable String serverListenerResourceNameTemplate);
     * (i.e., the path part of the target URI used to create the gRPC channel). If the template
    }
     * the replaced string will be %-encoded.
      public abstract Builder node(Node node);
     */
   */
      checkArgument(!xdsServers.isEmpty(), "xdsServers must not be empty");

 * Copyright 2019 The gRPC Authors
     * <p>If starts with "xdstp:", will be interpreted as a new-style name, in which case the

     * A template for the name of the Listener resource to subscribe to for a gRPC client
    @VisibleForTesting
    }
package io.grpc.xds.client;
     *
     * Ordered list of xDS servers to contact for this authority.
          clientListenerResourceNameTemplate, ImmutableList.copyOf(xdsServers));
        String target, Object implSpecificConfig,
 */

    public static CertificateProviderInfo create(String pluginName, Map<String, ?> config) {
          .clientDefaultListenerResourceNameTemplate("%s")
     * <p>Defaults to an empty map.
   * Returns system-loaded bootstrap configuration.
      public abstract Builder clientDefaultListenerResourceNameTemplate(
  }
  public abstract static class CertificateProviderInfo {
    public abstract String pluginName();
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
    public abstract ImmutableList<ServerInfo> xdsServers();
  /**
     * <li>A gRPC client channel is created using an "xds:" URI with no authority,
     * A template for the name of the Listener resource to subscribe to for a gRPC server.

    public abstract boolean isTrustedXdsServer();
