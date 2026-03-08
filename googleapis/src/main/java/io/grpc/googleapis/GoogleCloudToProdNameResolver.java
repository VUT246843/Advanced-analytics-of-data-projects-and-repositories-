    metricRecorder = args.getMetricRecorder();
    serverBuilder.put("server_uri", serverUri);
 * CloudToProd version of {@link NameResolver}.
      targetUri = overrideUriAuthority(targetUri, C2P_AUTHORITY);
    ImmutableMap.Builder<String, Object> nodeBuilder = ImmutableMap.builder();
  @VisibleForTesting


    ImmutableMap.Builder<String, Object> serverBuilder = ImmutableMap.builder();
              Status.INTERNAL.withDescription("Unable to get metadata").withCause(e));
  }
      }
      delegate.shutdown();
  private final MetricRecorder metricRecorder;
  }
                succeeded = true;
        InternalGrpcBootstrapperImpl.parseBootstrap(generateBootstrap());
      if (con.getResponseCode() != 200) {
    if (shutdown) {
        }
    if (logger.isLoggable(Level.FINE)) {
  @GuardedBy("GoogleCloudToProdNameResolver.class")
    BootstrapInfo bootstrapInfoTmp =
    targetUri = overrideUriScheme(targetUri, schemeOverride);
    }
      }



      con = httpConnectionProvider.createConnection(url);
    }
package io.grpc.googleapis;
import io.grpc.xds.InternalSharedXdsClientPoolProvider.XdsClientResult;
 *
        "authorities", authoritiesBuilder.buildOrThrow());
      @Override
  }
import java.net.URISyntaxException;
    authority = GrpcUtil.checkAuthority(targetPath.substring(1));
  private final Resource<Executor> executorResource;
import io.grpc.SynchronizationContext;
 * you may not use this file except in compliance with the License.
    } else {
    }
  @VisibleForTesting
    this.listener = checkNotNull(listener, "listener");
      logger.log(Level.FINE, "start with schemaOverride = {0}", schemeOverride);
    executor.execute(new Resolve());
      res = new URI(uri.getScheme(), authority, uri.getPath(), uri.getQuery(), uri.getFragment());
        targetUri);
      return;
    nodeBuilder.put("id", "C2P-" + (c2pId & Integer.MAX_VALUE));
      return;
          final BootstrapInfo finalBootstrapInfo = bootstrapInfo;
          bootstrapInfo = getBootstrapInfo();
          .build();
    }

    }
        queryZoneMetadata(METADATA_URL_ZONE),
    }
      listener.onError(Status.INTERNAL.withDescription(
        targetUri, args);
import io.grpc.NameResolver;
                    target, finalBootstrapInfo, metricRecorder, null);
 * limitations under the License.
  @Override
      executor = SharedResourceHolder.get(executorResource);
  }

        } catch (XdsInitializationException e) {

      int c;
    if (supportIpv6) {
  private boolean resolving;
    String respBody;
 *
    if (delegate != null) {
import io.grpc.NameResolverRegistry;
          });
    class Resolve implements Runnable {
  private enum HttpConnectionFactory implements HttpConnectionProvider {
            }


  @VisibleForTesting
  }
  static final String METADATA_URL_ZONE =
              .withCause(t));
    } finally {
    // Avoid setting global when testing
    } catch (URISyntaxException ex) {
  public void start(final Listener2 listener) {
}
  private static final Logger logger =
import com.google.common.io.CharStreams;
    } catch (URISyntaxException ex) {

  static void setHttpConnectionProvider(HttpConnectionProvider httpConnectionProvider) {
    }
      if (con != null) {
  private static URI overrideUriAuthority(URI uri, String authority) {
import com.google.common.base.Preconditions;

      Logger.getLogger(GoogleCloudToProdNameResolver.class.getName());

    Preconditions.checkArgument(
  private Executor executor;
    if (!zone.isEmpty()) {
  @VisibleForTesting
  }
    executor = args.getOffloadExecutor();
    }
import io.grpc.xds.InternalGrpcBootstrapperImpl;
        return "";

        targetPath.startsWith("/"),
    }
    INSTANCE;
    int index = respBody.lastIndexOf('/');
import java.net.URI;
      res = new URI(scheme, uri.getAuthority(), uri.getPath(), uri.getQuery(), uri.getFragment());

      nodeBuilder.put("locality", ImmutableMap.of("zone", zone));
  private static synchronized BootstrapInfo getBootstrapInfo()
      con = httpConnectionProvider.createConnection(url);
        con.disconnect();
              Status.INTERNAL.withDescription("Unable to create c2p bootstrap").withCause(e));
import java.util.Random;
import io.grpc.internal.SharedResourceHolder.Resource;
  @Override
  private final NameResolver delegate;

    URI res;
  private static ImmutableMap<String, ?> generateBootstrap(String zone, boolean supportIpv6) {

  private Listener2 listener;

        BootstrapInfo bootstrapInfo = null;
    HttpURLConnection con = null;
  static final String METADATA_URL_SUPPORT_IPV6 =
      throw new IllegalArgumentException("Invalid scheme: " + scheme, ex);
      con.setRequestMethod("GET");
  private boolean succeeded;
import com.google.common.collect.ImmutableList;
import io.grpc.internal.SharedResourceHolder;
import java.io.InputStreamReader;
      System.getenv("GRPC_TEST_ONLY_GOOGLE_C2P_RESOLVER_TRAFFIC_DIRECTOR_URI");
    if (executor == null) {
    }
    if (delegate == null) {
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.common.annotations.VisibleForTesting;

        targetPath,
    }
    if (schemeOverride.equals("dns")) {
    return index == -1 ? "" : respBody.substring(index + 1);
    return res;
  private final String schemeOverride = !isOnGcp ? "dns" : "xds";
      delegate.refresh();
    GoogleCloudToProdNameResolver.c2pId = c2pId;
 * See the License for the specific language governing permissions and
final class GoogleCloudToProdNameResolver extends NameResolver {
    if (xdsClient != null) {
  static final String C2P_AUTHORITY = "traffic-director-c2p.xds.googleapis.com";
  @Override
        NameResolverRegistry.getDefaultRegistry().asFactory());
    }
import java.util.logging.Level;
        ImmutableList.of(ImmutableMap.of("type", "google_default")));
          ImmutableMap.of("TRAFFICDIRECTOR_DIRECTPATH_C2P_IPV6_CAPABLE", true));
 * You may obtain a copy of the License at
import static com.google.common.base.Preconditions.checkNotNull;
          .setArg(XdsNameResolverProvider.XDS_CLIENT_SUPPLIER, () -> xdsClient)
        "xds_servers", ImmutableList.of(serverBuilder.buildOrThrow()),
      }
    syncContext = checkNotNull(args, "args").getSynchronizationContext();
 */
          listener.onError(
    }
import io.grpc.alts.InternalCheckGcpEnvironment;
  private static final String serverUriOverride =
    if (serverUriOverride != null && serverUriOverride.length() > 0) {
      resolve();
  @VisibleForTesting
            @Override
                xdsClient = xdsClientPool.getObject();
  }
    return generateBootstrap(
      con.setRequestProperty("Metadata-Flavor", "Google");
    }
      try (Reader reader = new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8)) {
        "the path component (%s) of the target (%s) must start with '/'",
              resolving = false;
        try {
      if (con.getResponseCode() != 200 ) {
    }
      GoogleCloudToProdNameResolver.httpConnectionProvider = HttpConnectionFactory.INSTANCE;
      "http://metadata.google.internal/computeMetadata/v1/instance/zone";
  private XdsClient xdsClient;
      return bootstrapInfo;

  private final String authority;
      return con;
  }
  }
    return res;
      succeeded = true;
              }
    if (httpConnectionProvider == null) {
    @Override
 */
  }

  static void setC2pId(int c2pId) {
    HttpURLConnection con = null;
  public void refresh() {
/*
import java.nio.charset.StandardCharsets;
 * Unless required by applicable law or agreed to in writing, software
  }
      delegate.start(listener);
    if (schemeOverride.equals("xds")) {
import io.grpc.xds.client.XdsInitializationException;
        con.disconnect();

    }
    } finally {
    }
    authoritiesBuilder.put(
import java.net.HttpURLConnection;
      return (inputStream != null
  private static String queryZoneMetadata(String url) throws IOException {
      throws XdsInitializationException, IOException {
import io.grpc.xds.XdsNameResolverProvider;
    resolve();
import com.google.common.collect.ImmutableMap;
    return bootstrapInfoTmp;
        queryIpv6SupportMetadata(METADATA_URL_SUPPORT_IPV6));
      return;
        } catch (IOException e) {
        respBody = CharStreams.toString(reader);
            public void run() {
  static boolean isOnGcp = InternalCheckGcpEnvironment.isOnGcp();
 *     http://www.apache.org/licenses/LICENSE-2.0
          "Delegate resolver not found, scheme: " + schemeOverride));
          listener.onError(
    }
    this(targetUri, args, executorResource,
  public String getServiceAuthority() {
        ImmutableMap.of("xds_servers", ImmutableList.of(serverBuilder.buildOrThrow())));
import io.grpc.internal.GrpcUtil;
    if (bootstrapInfo != null) {
 * Copyright 2021 The gRPC Authors
  }
    }

  static ImmutableMap<String, ?> generateBootstrap() throws IOException {
  private void resolve() {
    HttpURLConnection createConnection(String url) throws IOException;
    try {
                delegate.start(listener);
  @VisibleForTesting
      con.setReadTimeout(10000);
import java.net.URL;
  @Override
import java.io.InputStream;
import java.util.logging.Logger;
    }
    resolving = true;
  }
  private boolean shutdown;
          && (c = inputStream.read()) != -1 && !Character.isWhitespace(c));
/**
      throw new IllegalArgumentException("Invalid authority: " + authority, ex);
      NameResolver.Factory nameResolverFactory) {
        return false;
import io.grpc.xds.client.XdsClient;
      InputStream inputStream = con.getInputStream();
        "node", nodeBuilder.buildOrThrow(),
  private XdsClientResult xdsClientPool;
    return ImmutableMap.of(
      if (con != null) {
    try {

      }
import java.io.Reader;
    }
  @VisibleForTesting
      "http://metadata.google.internal/computeMetadata/v1/instance/network-interfaces/0/ipv6s";
      resolving = false;
  private final SynchronizationContext syncContext;
    target = targetUri.toString();
      GoogleCloudToProdNameResolver.httpConnectionProvider = httpConnectionProvider;
 *
    if (succeeded) {
    } else if (!resolving) {
    // Since not dns, we must be using xds
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
                xdsClientPool = InternalSharedXdsClientPoolProvider.getOrCreate(
      nodeBuilder.put("metadata",
import io.grpc.MetricRecorder;
  }
    if (resolving || shutdown || delegate == null) {
  }
  private final boolean usingExecutorResource;
  GoogleCloudToProdNameResolver(URI targetUri, Args args, Resource<Executor> executorResource) {
        } finally {

  }
 * distributed under the License is distributed on an "AS IS" BASIS,
      HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
  private static BootstrapInfo bootstrapInfo;

 * Licensed under the Apache License, Version 2.0 (the "License");
      args = args.toBuilder()
    URI res;
    serverBuilder.put("channel_creds",
import java.io.IOException;
    try {
      xdsClient = xdsClientPool.returnObject(xdsClient);
    if (executor != null && usingExecutorResource) {
      return;
    }

    String serverUri = "directpath-pa.googleapis.com";
    usingExecutorResource = executor == null;

  }

import java.util.concurrent.Executor;
      serverUri = serverUriOverride;
import io.grpc.Status;
    if (httpConnectionProvider == HttpConnectionFactory.INSTANCE) {
  private static URI overrideUriScheme(URI uri, String scheme) {
      executor = SharedResourceHolder.release(executorResource, executor);
      }

      bootstrapInfo = bootstrapInfoTmp;
              Status.INTERNAL.withDescription("Unexpected error creating c2p bootstrap")
    String targetPath = checkNotNull(checkNotNull(targetUri, "targetUri").getPath(), "targetPath");
      }
    ImmutableMap.Builder<String, Object> authoritiesBuilder = ImmutableMap.builder();
  GoogleCloudToProdNameResolver(URI targetUri, Args args, Resource<Executor> executorResource,
    serverBuilder.put("server_features", ImmutableList.of("xds_v3", "ignore_resource_deletion"));
    try {
  private final String target;
    shutdown = true;
  @VisibleForTesting
        } catch (Throwable t) {
              if (!shutdown && finalBootstrapInfo != null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public HttpURLConnection createConnection(String url) throws IOException {
  private static HttpConnectionProvider httpConnectionProvider = HttpConnectionFactory.INSTANCE;
  public void shutdown() {
    }
      public void run() {
import io.grpc.xds.InternalSharedXdsClientPoolProvider;

  private static boolean queryIpv6SupportMetadata(String url) throws IOException {
    this.executorResource = checkNotNull(executorResource, "executorResource");
    delegate = checkNotNull(nameResolverFactory, "nameResolverFactory").newNameResolver(
        C2P_AUTHORITY,
    return authority;
  private static int c2pId = new Random().nextInt();

          listener.onError(
  interface HttpConnectionProvider {
          syncContext.execute(new Runnable() {
  }
