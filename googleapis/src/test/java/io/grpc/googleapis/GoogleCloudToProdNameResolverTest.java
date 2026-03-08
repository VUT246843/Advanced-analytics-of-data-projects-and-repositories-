import io.grpc.internal.SharedResourceHolder.Resource;
import io.grpc.NameResolver.Args;
    Map<String, ?> server = Iterables.getOnlyElement(
      .setScheduledExecutorService(fakeExecutor.getScheduledExecutorService())
  }
      }
  private static final String ZONE = "us-central1-a";
import io.grpc.Status.Code;
    nsRegistry.register(new FakeNsProvider("xds"));
    }
      .setServiceConfigParser(mock(ServiceConfigParser.class))
    createResolver();
    assertThat(delegatedResolver.keySet()).containsExactly("xds");
        "id", "C2P-991614323",
    resolver.start(mockListener);
              new ByteArrayInputStream(("/" + ZONE).getBytes(StandardCharsets.UTF_8)));
    Map<String, ?> node = (Map<String, ?>) bootstrap.get("node");
    };
      public HttpURLConnection createConnection(String url) throws IOException {
 *

import io.grpc.internal.FakeClock;

    verify(mockListener).onError(errorCaptor.capture());
import org.mockito.junit.MockitoRule;
/*
      .setSynchronizationContext(syncContext)
        "locality", ImmutableMap.of("zone", ZONE),

  }
  @Test
import io.grpc.MetricRecorder;
      });
      .setProxyDetector(GrpcUtil.DEFAULT_PROXY_DETECTOR)
  public void generateBootstrap_ipv6() throws IOException {
        "channel_creds", ImmutableList.of(ImmutableMap.of("type", "google_default")),
    GoogleCloudToProdNameResolver.isOnGcp = originalIsOnGcp;
    responseToIpV6 = "";
import io.grpc.SynchronizationContext;
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
import io.grpc.Status;
  private final SynchronizationContext syncContext = new SynchronizationContext(
import org.mockito.junit.MockitoJUnit;
import static org.mockito.Mockito.verify;
        "traffic-director-c2p.xds.googleapis.com",
 * Licensed under the Apache License, Version 2.0 (the "License");
    createResolver();
    GoogleCloudToProdNameResolver.setHttpConnectionProvider(httpConnections);

public class GoogleCloudToProdNameResolverTest {
    assertThat(authorities).containsExactly(
import com.google.common.collect.ImmutableList;
import java.util.List;
import io.grpc.internal.GrpcUtil;
          when(con.getInputStream()).thenReturn(
import java.net.URI;
      resolver.shutdown();
        NameResolver resolver = mock(NameResolver.class);
    verify(Iterables.getOnlyElement(delegatedResolver.values())).start(mockListener);
        "server_features", ImmutableList.of("xds_v3", "ignore_resource_deletion"));
    Map<String, ?> server = Iterables.getOnlyElement(
        }
import java.io.ByteArrayInputStream;
import org.junit.After;
        "id", "C2P-991614323",

        "locality", ImmutableMap.of("zone", ZONE));
    private FakeNsProvider(String scheme) {


  @SuppressWarnings("unchecked")
          return con;
  private GoogleCloudToProdNameResolver resolver;
  public void generateBootstrap_noIpV6() throws IOException {
          return con;
        when(con.getResponseCode()).thenThrow(new IOException("unknown error"));
    originalIsOnGcp = GoogleCloudToProdNameResolver.isOnGcp;

    resolver = new GoogleCloudToProdNameResolver(

    Map<String, ?> node = (Map<String, ?>) bootstrap.get("node");
      return true;
  @Test

    assertThat(node).containsExactly(
    if (resolver != null) {
    fakeExecutor.runDueTasks();
    GoogleCloudToProdNameResolver.setC2pId(new Random(1).nextInt());
    public NameResolver newNameResolver(URI targetUri, Args args) {
  private final Resource<Executor> fakeExecutorResource = new Resource<Executor>() {
  @SuppressWarnings("unchecked")
    @Override
  public void tearDown() {
    Map<String, ?> authorities = (Map<String, ?>) bootstrap.get("authorities");
  @Test

      @Override
  private final NameResolver.Args args = NameResolver.Args.newBuilder()

        return con;
      public HttpURLConnection createConnection(String url) throws IOException {
  };
  }
      return null;
    HttpConnectionProvider httpConnections = new HttpConnectionProvider() {
package io.grpc.googleapis;
    @Override
import java.util.concurrent.Executor;
  @After
    GoogleCloudToProdNameResolver.isOnGcp = false;
    @Override
        (List<Map<String, ?>>) bootstrap.get("xds_servers"));
    protected boolean isAvailable() {
import static com.google.common.truth.Truth.assertThat;
        when(con.getResponseCode()).thenReturn(200);
        }
  }
  private static final URI TARGET_URI = URI.create("google-c2p:///googleapis.com");
  private NameResolver.Listener2 mockListener;
 *
        return resolver;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ChannelLogger;
    verify(Iterables.getOnlyElement(delegatedResolver.values())).start(mockListener);
  }
      return 5;
  @Test
  private static final int DEFAULT_PORT = 887;
import io.grpc.NameResolver.ServiceConfigParser;
    assertThat(delegatedResolver.keySet()).containsExactly("dns");
import org.mockito.ArgumentCaptor;
        HttpURLConnection con = mock(HttpURLConnection.class);
  }
        public void uncaughtException(Thread t, Throwable e) {
  public void notOnGcp_DelegateToDns() {
import org.junit.Before;
 *

    protected int priority() {
}
    responseToIpV6 = null;
  @Mock
  private boolean originalIsOnGcp;
        "id", "C2P-991614323",


        } else if (url.equals(GoogleCloudToProdNameResolver.METADATA_URL_SUPPORT_IPV6)) {
import io.grpc.NameResolverRegistry;
import org.junit.runner.RunWith;
      return scheme;
    @Override
import static org.mockito.Mockito.mock;
 * distributed under the License is distributed on an "AS IS" BASIS,
        TARGET_URI, args, fakeExecutorResource, nsRegistry.asFactory());
        if (url.equals(GoogleCloudToProdNameResolver.METADATA_URL_ZONE)) {
import io.grpc.googleapis.GoogleCloudToProdNameResolver.HttpConnectionProvider;
import org.junit.Rule;
import com.google.common.collect.ImmutableMap;
    Map<String, ?> bootstrap = GoogleCloudToProdNameResolver.generateBootstrap();
    }
    private final String scheme;
            when(con.getInputStream()).thenReturn(
  @Test
        "metadata", ImmutableMap.of("TRAFFICDIRECTOR_DIRECTPATH_C2P_IPV6_CAPABLE", true));

import org.mockito.Mock;

    }

  }
    nsRegistry.register(new FakeNsProvider("dns"));
 * you may not use this file except in compliance with the License.
  private final FakeClock fakeExecutor = new FakeClock();
  }
      return fakeExecutor.getScheduledExecutorService();
      new Thread.UncaughtExceptionHandler() {
    public void close(Executor instance) {}

@RunWith(JUnit4.class)
    public Executor create() {
  @Before


    }
import java.net.HttpURLConnection;
        "server_uri", "directpath-pa.googleapis.com",

      this.scheme = scheme;
        delegatedResolver.put(scheme, resolver);
  private void createResolver() {
  public final MockitoRule mocks = MockitoJUnit.rule();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      verify(Iterables.getOnlyElement(delegatedResolver.values())).shutdown();
  public void onGcpAndNoProvidedBootstrap_DelegateToXds() {
 * Copyright 2021 The gRPC Authors
    @Override
import org.junit.Test;
        HttpURLConnection con = mock(HttpURLConnection.class);
    assertThat(errorCaptor.getValue().getCode()).isEqualTo(Code.INTERNAL);
  private final NameResolverRegistry nsRegistry = new NameResolverRegistry();
      @Override
import com.google.common.collect.Iterables;
      .setChannelLogger(mock(ChannelLogger.class))
 * limitations under the License.
    }
    @Override
      .setMetricRecorder(new MetricRecorder() {})
    createResolver();
        "traffic-director-c2p.xds.googleapis.com",
    public String getDefaultScheme() {
import java.util.Map;
        ImmutableMap.of("xds_servers", ImmutableList.of(server)));
  public void failToQueryMetadata() {
      if (scheme.equals(targetUri.getScheme())) {
import static org.mockito.Mockito.when;

    GoogleCloudToProdNameResolver.isOnGcp = true;
  public void emptyResolverMeetadataValue() throws IOException {
    Map<String, ?> node = (Map<String, ?>) bootstrap.get("node");
      }
  private String responseToIpV6 = "1:1:1";
  }
import java.nio.charset.StandardCharsets;
  }
    Map<String, ?> bootstrap = GoogleCloudToProdNameResolver.generateBootstrap();
 */
    GoogleCloudToProdNameResolver.setHttpConnectionProvider(httpConnections);
  @Rule
                new ByteArrayInputStream(responseToIpV6.getBytes(StandardCharsets.UTF_8)));

import java.util.HashMap;
    HttpConnectionProvider httpConnections = new HttpConnectionProvider() {
  @Captor
import java.util.Random;
    assertThat(node).containsExactly(
    resolver.start(mockListener);
    assertThat(authorities).containsExactly(
import org.junit.runners.JUnit4;
        "channel_creds", ImmutableList.of(ImmutableMap.of("type", "google_default")),
  private ArgumentCaptor<Status> errorCaptor;
    }
  private final class FakeNsProvider extends NameResolverProvider {
    assertThat(node).containsExactly(

          if (responseToIpV6 != null) {
        "server_uri", "directpath-pa.googleapis.com",
        throw new AssertionError("Unknown http query");
      .setDefaultPort(DEFAULT_PORT)
    assertThat(server).containsExactly(
        @Override
import java.io.IOException;
import io.grpc.NameResolverProvider;
    assertThat(server).containsExactly(
    resolver.start(mockListener);
import io.grpc.NameResolver;
      }
    Map<String, ?> authorities = (Map<String, ?>) bootstrap.get("authorities");
    assertThat(errorCaptor.getValue().getDescription()).isEqualTo("Unable to get metadata");
  @Test
  public void setUp() {
        "locality", ImmutableMap.of("zone", ZONE));
import org.mockito.Captor;
        "server_features", ImmutableList.of("xds_v3", "ignore_resource_deletion"));
      .build();
        (List<Map<String, ?>>) bootstrap.get("xds_servers"));

          throw new AssertionError(e);
    GoogleCloudToProdNameResolver.isOnGcp = true;
  @SuppressWarnings("unchecked")
    };
  private final Map<String, NameResolver> delegatedResolver = new HashMap<>();
 * Unless required by applicable law or agreed to in writing, software
    Map<String, ?> bootstrap = GoogleCloudToProdNameResolver.generateBootstrap();
    GoogleCloudToProdNameResolver.setHttpConnectionProvider(null);
          }

    }
        ImmutableMap.of("xds_servers", ImmutableList.of(server)));
    fakeExecutor.runDueTasks();
