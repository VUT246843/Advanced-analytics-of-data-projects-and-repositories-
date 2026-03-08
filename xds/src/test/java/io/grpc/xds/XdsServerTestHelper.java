  }
    }
  private static final String NODE_ID =
    }
        Executor executor) {
      "projects/42/networks/default/nodes/5c85b298-6f5b-4722-b74a-f7d1f0ccf5ad";
            0,
        tlsContext, tlsContextForDefaultFilterChain, tlsContextManager);
        String target, BootstrapInfo bootstrapInfo, MetricRecorder metricRecorder) {
      Status status = Status.NOT_FOUND.withDescription("Resource not found: " + resourceName);
package io.grpc.xds;
      //
 * Licensed under the Apache License, Version 2.0 (the "License");
      throw new UnsupportedOperationException("Should not be called");

    EnvoyServerProtoData.FilterChainMatch filterChainMatch1 =

    private XdsClient xdsClient;
    }
          xdsClient.shutdown();
  static EnvoyServerProtoData.Listener buildTestListener(
        EnvoyServerProtoData.FilterChainMatch.create(
    private void execute(Runnable action) {
    }
import java.util.Map;
 *
    }
      execute(() -> rdsWatchers.get(resourceName).onResourceChanged(StatusOr.fromValue(update)));
      RdsUpdate update = new RdsUpdate(virtualHosts);
        throw new RuntimeException(e);
    @Nullable
    }
  static final class FakeXdsClient extends XdsClient {

import javax.annotation.Nullable;
    }
            httpMaxStreamDurationNano, virtualHosts, null));
                    "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),
      });
    public synchronized <T extends ResourceUpdate>  void cancelXdsResourceWatch(
      FakeXdsClient xdsClient, ImmutableList<Integer> sourcePorts,

import io.grpc.xds.Filter.NamedFilterConfig;
    xdsClient.deliverLdsUpdate(listenerUpdate);
import io.grpc.InsecureChannelCredentials;
    }
            ImmutableList.of(),
      this.xdsClient = xdsClient;
            ImmutableList.of(),
      return null;
        List<VirtualHost> virtualHosts) {
      // Note that this doesn't guarantee that any of the RDS watchers are created.
      deliverLdsUpdate(ImmutableList.of(filterChain), defaultFilterChain);
    }
    @Nullable private volatile Executor serverExecutor;
    }
      return shutdown;
            0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
          return xdsClient;
      TlsContextManager tlsContextManager) {
    @Override
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
      deliverRdsUpdate(resourceName, ImmutableList.of(virtualHost));
import static com.google.common.truth.Truth.assertThat;

    EnvoyServerProtoData.Listener listener = buildTestListener("listener1", "0.0.0.0:0",
          .node(BOOTSTRAP_NODE)
import io.grpc.Status;
    void deliverLdsUpdate(FilterChain filterChain, @Nullable FilterChain defaultFilterChain) {
import java.util.HashMap;

import java.util.concurrent.CountDownLatch;
    @Nullable ResourceWatcher<LdsUpdate> ldsWatcher;
    FakeXdsClientPoolFactory(XdsClient xdsClient) {
      }
      shutdown = true;
        implements XdsClientPoolFactory {
import java.util.ArrayList;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  // Implementation details:
        ldsWatcher.onResourceChanged(StatusOr.fromValue(update));
    void deliverLdsUpdate(
  private static final String SERVER_URI = "trafficdirector.googleapis.com";
                                     EnvoyServerProtoData.DownstreamTlsContext tlsContext,
          serverExecutor = executor;
/**
      try {
            ImmutableList.of(),
                                     TlsContextManager tlsContextManager) {
public class XdsServerTestHelper {
    @Override
            0,
      serverExecutor.execute(action);

import io.grpc.xds.EnvoyServerProtoData.FilterChain;
      awaitLdsResource(DEFAULT_TIMEOUT);
    EnvoyServerProtoData.Listener listener =
      } catch (ExecutionException | TimeoutException e) {

    EnvoyServerProtoData.Listener listener = buildTestListener(
 *     http://www.apache.org/licenses/LICENSE-2.0
      // - Happen after the server started watching LDS.
        case "RDS":
import io.grpc.internal.ObjectPool;
      }
      return Collections.singletonList("fake-target");
        }
    public TlsContextManager getSecurityConfig() {
  static void generateListenerUpdate(FakeXdsClient xdsClient,
      execute(() -> ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate)));
      // Tests should use setExpectedRdsCount(int) and awaitRds() for that.
                  SERVER_URI, InsecureChannelCredentials.create())))
 * you may not use this file except in compliance with the License.
    public synchronized <T extends ResourceUpdate> void watchXdsResource(
          ldsWatcher = null;
 * Unless required by applicable law or agreed to in writing, software

        throw new IllegalStateException("xDS resource update after watcher cancel");
            ConnectionSourceType.ANY,
 * You may obtain a copy of the License at
        public XdsClient getObject() {
        XdsResourceType<T> type, String resourceName, ResourceWatcher<T> watcher) {
  static final Map<String, ?> RAW_BOOTSTRAP = ImmutableMap.of(
    @Override
      return new ObjectPool<XdsClient>() {
  static final Bootstrapper.BootstrapInfo BOOTSTRAP_INFO =
    void deliverLdsUpdate(LdsUpdate ldsUpdate) {
        ImmutableList.of(), tlsContext, null, tlsContextManager);
    EnvoyServerProtoData.FilterChain filterChain1 = EnvoyServerProtoData.FilterChain.create(
      "node", ImmutableMap.of(

        ResourceWatcher<T> watcher,
          ImmutableMap.of(
    }

          ldsWatcher = (ResourceWatcher<LdsUpdate>) watcher;
        LdsUpdate update = LdsUpdate.forApiListener(HttpConnectionManager.forVirtualHosts(
        EnvoyServerProtoData.FilterChainMatch.create(
                  ImmutableMap.of(
      "server_listener_resource_name_template", "grpc/server?udpa.resource.listening_address=%s",
    void deliverRdsUpdate(String resourceName, List<VirtualHost> virtualHosts) {
    }
import io.grpc.xds.client.XdsResourceType;
    EnvoyServerProtoData.FilterChainMatch defaultFilterChainMatch =
    private CountDownLatch rdsCount = new CountDownLatch(1);
 * Copyright 2020 The gRPC Authors
          return null;
              Bootstrapper.ServerInfo.create(
        }
            ImmutableList.of(),
    @Override
            ImmutableList.of(),
import io.grpc.StatusOr;
      EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain,
          ldsResource = null;
          assertThat(ldsWatcher).isNotNull();
          "id", NODE_ID),
  static void generateListenerUpdate(
        String resourceName,
      switch (resourceType.typeName()) {
    }
/*
    @Override
import io.grpc.xds.client.XdsClient;

import java.time.Duration;

      } catch (InterruptedException e) {
import java.util.Arrays;
        tlsContextManager);
    }

import java.util.Collections;
    public ObjectPool<XdsClient> getOrCreate(
            ImmutableList.of(),
    private boolean shutdown;
    @Override
import io.grpc.xds.client.EnvoyProtoData;
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;

    public void awaitRds(Duration timeout) throws InterruptedException, TimeoutException {
}
      return BOOTSTRAP_INFO;
    }
            ImmutableList.of(),
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(listener);
      String name, String address, ImmutableList<Integer> sourcePorts,

        List<FilterChain> filterChains,

      execute(() -> ldsWatcher.onResourceChanged(StatusOr.fromStatus(status)));
          break;
      TlsContextManager tlsContextManager) {
          serverExecutor = null;
          assertThat(rdsWatchers.put(resourceName, (ResourceWatcher<RdsUpdate>)watcher)).isNull();
    @Nullable SettableFuture<String> ldsResource = SettableFuture.create();
        case "LDS":
    private String awaitLdsResource(Duration timeout) {
      // - Are executed within the sync context of the server.
        "listener1", "0.0.0.0:7000", sourcePorts,
import io.grpc.MetricRecorder;

import java.util.List;
        public XdsClient returnObject(Object object) {
      EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain,
            name, address, ImmutableList.of(filterChain1), defaultFilterChain, Protocol.TCP);
import io.grpc.xds.EnvoyServerProtoData.ConnectionSourceType;
import com.google.common.collect.ImmutableList;
            "");
    @Override
      Status status = Status.NOT_FOUND.withDescription("Resource not found: " + resourceName);
        Thread.currentThread().interrupt();
        return ldsResource.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
 * distributed under the License is distributed on an "AS IS" BASIS,
        "filter-chain-foo", filterChainMatch1, httpConnectionManager, tlsContext,
    }
  }
                      "type", "insecure")))
  private static final EnvoyProtoData.Node BOOTSTRAP_NODE =
                    ImmutableMap.<String, FilterConfig>of());
import io.envoyproxy.envoy.config.core.v3.SocketAddress.Protocol;
      rdsCount = new CountDownLatch(count);
        @Override
    public synchronized boolean isShutDown() {
      if (serverExecutor != null) {
    public ObjectPool<XdsClient> get(String target) {
    }
      if (!rdsCount.await(timeout.toMillis(), TimeUnit.MILLISECONDS)) {
          break;
  static final class FakeXdsClientPoolFactory
        throw new TimeoutException("Timeout " + timeout + " waiting for RDSs");
      }
            sourcePorts,
import io.grpc.xds.client.Bootstrapper;
 */
      // This method ensures that all watcher updates:
      ));

            "");

          .serverListenerResourceNameTemplate("grpc/server?udpa.resource.listening_address=%s")
import java.util.concurrent.TimeUnit;
  }
              "server_uri", SERVER_URI,
            VirtualHost.create(
      EnvoyServerProtoData.DownstreamTlsContext tlsContext,
    }
    public synchronized void shutdown() {
import io.grpc.xds.XdsListenerResource.LdsUpdate;
        tlsContextForDefaultFilterChain, tlsContextManager);
    }
        case "RDS":
      execute(() -> {
    void deliverRdsResourceNotFound(String resourceName) {
      String resourceName = awaitLdsResource(DEFAULT_TIMEOUT);
  // 2. Use `serverExecutor` via `execute()` in methods where XdsClientImpl uses watcher's executor.
          rdsCount.countDown();

    void deliverLdsUpdateWithApiListener(long httpMaxStreamDurationNano,

 *
      "xds_servers", ImmutableList.of(
          ldsResource.set(resourceName);
          break;
    @SuppressWarnings("unchecked")
            ImmutableList.of(),
    public void setExpectedRdsCount(int count) {
        @Nullable FilterChain defaultFilterChain) {
        XdsResourceType<T> resourceType,
import com.google.common.collect.ImmutableMap;
  }

      if (ldsResource == null) {
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(listener);
            ConnectionSourceType.ANY,

      };
import io.grpc.xds.EnvoyServerProtoData.Listener;
    public BootstrapInfo getBootstrapInfo() {
      }
    void deliverLdsResourceNotFound() {
    }
import io.grpc.xds.Filter.FilterConfig;
    final Map<String, ResourceWatcher<RdsUpdate>> rdsWatchers = new HashMap<>();

    @Override
    @Override
          assertThat(ldsWatcher).isNull();
    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(5);

              "channel_creds", ImmutableList.of(
        case "LDS":
      this.savedBootstrapInfo = bootstrapInfo;
 */
    }
import com.google.common.util.concurrent.SettableFuture;
 *
 * Helper methods related to {@link XdsServerBuilder} and related classes.
import io.grpc.xds.VirtualHost.Route;
 * limitations under the License.
      deliverLdsUpdate(LdsUpdate.forTcpListener(Listener.create("listener", "0.0.0.0:1",
      EnvoyServerProtoData.DownstreamTlsContext tlsContext,
    VirtualHost virtualHost =
          rdsWatchers.remove(resourceName);
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
      execute(() -> rdsWatchers.get(resourceName).onResourceChanged(StatusOr.fromStatus(status)));
import java.util.concurrent.Executor;
      EnvoyProtoData.Node.newBuilder().setId(NODE_ID).build();
      }
        @Override
          //re-register is not allowed.

      }


          break;
 * See the License for the specific language governing permissions and
          .build();
import java.util.concurrent.TimeoutException;
            ImmutableList.of(),
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(

    void deliverRdsUpdate(String resourceName, VirtualHost virtualHost) {
    BootstrapInfo savedBootstrapInfo;
import java.util.concurrent.ExecutionException;
        default:
        default:
        "filter-chain-bar", defaultFilterChainMatch, httpConnectionManager,
  }
        assertThat(executor).isEqualTo(serverExecutor);

    public List<String> getTargets() {
          ImmutableList.copyOf(filterChains), defaultFilterChain, Protocol.TCP)));
      Bootstrapper.BootstrapInfo.builder()
        throw new RuntimeException("Can't resolve LDS resource name in " + timeout, e);
    xdsClient.deliverLdsUpdate(listenerUpdate);
    }


    return listener;
          .servers(Arrays.asList(
      switch (type.typeName()) {
        EnvoyServerProtoData.Listener.create(



  // 1. Use `synchronized` in methods where XdsClientImpl uses its own `syncContext`.
