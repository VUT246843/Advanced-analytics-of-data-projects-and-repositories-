    verify(bootstrapper, never()).bootstrap();
            .addService(fakeXdsService)
    ServerInfo server = ServerInfo.create(SERVER_URI, InsecureChannelCredentials.create());
    RefCountedXdsClientObjectPool xdsClientPool =
        Metadata metadata,
  }
import org.mockito.junit.MockitoJUnit;
package io.grpc.xds;
      Metadata.Key.of("Authorization", ASCII_STRING_MARSHALLER);
    assertThat(xdsClientPool.returnObject(xdsClient)).isNull();
  @Test
    BootstrapInfo bootstrapInfo =

    // Create xDS client that uses the CallCredentials on the transport
    assertThat(provider.getOrCreate(DUMMY_TARGET, bootstrapInfo, metricRecorder))

    RefCountedXdsClientObjectPool xdsClientPool =
import com.google.auth.oauth2.OAuth2Credentials;
import io.grpc.InsecureServerCredentials;

    SharedXdsClientPoolProvider provider = new SharedXdsClientPoolProvider();
  @Test
/*
  @Deprecated
    assertThat(provider.get(DUMMY_TARGET)).isSameInstanceAs(xdsClientPool);
    xdsClientPool.returnObject(xdsClient2);
  @Test

    assertThat(xdsClient.isShutDown()).isTrue();
      return tokenFuture.get(timeout, unit);
    assertThat(xdsClientPool.returnObject(xdsClient)).isNull();
    ServerInfo server = ServerInfo.create(SERVER_URI, InsecureChannelCredentials.create());
  private final Node node = Node.newBuilder().setId("SharedXdsClientPoolProviderTest").build();
    public String getTokenWithTimeout(long timeout, TimeUnit unit) throws Exception {
    @Override
    assertThat(xdsClient2).isNotSameInstanceAs(xdsClient1);
import io.grpc.MetricRecorder;
import io.grpc.ServerCall;
  @Mock private ResourceWatcher<LdsUpdate> ldsResourceWatcher;
        .isEqualTo("Bearer token");
  @Test
    assertThat(xdsClient.isShutDown()).isFalse();
    // Set up bootstrap & xDS client pool provider
    ObjectPool<XdsClient> xdsClientPool =
    // getObject once
 */
    xdsServer.shutdownNow();
  public void refCountedXdsClientObjectPool_delayedCreation() {
@RunWith(JUnit4.class)
        BootstrapInfo.builder().servers(Collections.singletonList(server)).node(node).build();
  private final MetricRecorder metricRecorder = new MetricRecorder() {};
 * Copyright 2020 The gRPC Authors
    CallCredentials sampleCreds =

    BootstrapInfo bootstrapInfo =
    BootstrapInfo bootstrapInfo =
import org.junit.Test;
    assertThat(provider.getOrCreate(DUMMY_TARGET, bootstrapInfo, metricRecorder))
import io.grpc.ServerInterceptor;
    // returnObject once
    // getObject twice
  @Mock
        provider.new RefCountedXdsClientObjectPool(bootstrapInfo, DUMMY_TARGET, metricRecorder);

    SharedXdsClientPoolProvider provider = new SharedXdsClientPoolProvider(bootstrapper);
import static org.mockito.Mockito.when;
import io.grpc.ServerCallHandler;
}
import com.google.auth.oauth2.AccessToken;
    BootstrapInfo bootstrapInfo =
  }
import io.grpc.xds.client.EnvoyProtoData.Node;
    String xdsServerUri = "localhost:" + xdsServer.getPort();
    xdsClientPool.returnObject(xdsClient);
        provider.new RefCountedXdsClientObjectPool(bootstrapInfo, DUMMY_TARGET, metricRecorder);
    assertThat(xdsClientPool.getXdsClientForTest()).isNull();
            .build()
 *     http://www.apache.org/licenses/LICENSE-2.0
      return next.startCall(serverCall, metadata);
import io.grpc.xds.SharedXdsClientPoolProvider.RefCountedXdsClientObjectPool;
    }
import com.google.common.util.concurrent.SettableFuture;
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    // Create custom xDS transport CallCredentials
    XdsClient xdsClient2 = xdsClientPool.getObject();
/** Tests for {@link SharedXdsClientPoolProvider}. */
    ServerInfo server = ServerInfo.create(SERVER_URI, InsecureChannelCredentials.create());
import io.grpc.Metadata;
    // Wait for xDS server to get the request and verify that it received the CallCredentials
    Server xdsServer =
        provider.getOrCreate(DUMMY_TARGET, metricRecorder, null);

        BootstrapInfo.builder().servers(Collections.singletonList(server)).node(node).build();
    XdsClient xdsClient = xdsClientPool.getObject();
  }
public class SharedXdsClientPoolProviderTest {
    SharedXdsClientPoolProvider provider = new SharedXdsClientPoolProvider();
import static org.mockito.Mockito.verifyNoMoreInteractions;
import org.mockito.Mock;
        Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())
    ServerInfo server = ServerInfo.create(xdsServerUri, InsecureChannelCredentials.create());


import io.grpc.xds.client.XdsClient;
    ObjectPool<XdsClient> xdsClientPool =
    XdsClient xdsClient = xdsClientPool.getObject();
    assertThat(callCredentialsInterceptor.getTokenWithTimeout(5, TimeUnit.SECONDS))

        BootstrapInfo.builder().servers(Collections.singletonList(server)).node(node).build();
  public void xdsClient_usesCallCredentials() throws Exception {
import io.grpc.xds.client.XdsInitializationException;
  @Rule
    private SettableFuture<String> tokenFuture = SettableFuture.create();
        BootstrapInfo.builder().servers(Collections.singletonList(server)).node(node).build();
        BootstrapInfo.builder().servers(Collections.singletonList(server)).node(node).build();
    // Set up fake xDS server
    XdsTestControlPlaneService fakeXdsService = new XdsTestControlPlaneService();

import org.junit.Rule;
            .intercept(callCredentialsInterceptor)
import io.grpc.xds.XdsListenerResource.LdsUpdate;
    assertThat(provider.get(DUMMY_TARGET)).isNotNull();
  public void refCountedXdsClientObjectPool_refCounted() {
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
    // returnObject twice
  private static final String DUMMY_TARGET = "dummy";

 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Server;
import org.mockito.junit.MockitoRule;
 * limitations under the License.
    ServerInfo server = ServerInfo.create(SERVER_URI, InsecureChannelCredentials.create());
    assertThat(provider.get(DUMMY_TARGET)).isNull();
    xdsClient.watchXdsResource(
        provider.new RefCountedXdsClientObjectPool(bootstrapInfo, DUMMY_TARGET, metricRecorder);
import io.grpc.CallCredentials;
  private class CallCredsServerInterceptor implements ServerInterceptor {
  private GrpcBootstrapperImpl bootstrapper;
        provider.getOrCreate(DUMMY_TARGET, bootstrapInfo, metricRecorder);
import org.junit.runner.RunWith;
import io.grpc.xds.client.XdsClient.ResourceWatcher;
    SharedXdsClientPoolProvider provider = new SharedXdsClientPoolProvider();
import static io.grpc.Metadata.ASCII_STRING_MARSHALLER;
 * you may not use this file except in compliance with the License.
  @Test
 * You may obtain a copy of the License at

    assertThat(xdsClient).isNotNull();
    BootstrapInfo bootstrapInfo =
    BootstrapInfo bootstrapInfo =
  }
import io.grpc.internal.ObjectPool;
        XdsListenerResource.getInstance(), "someLDSresource", ldsResourceWatcher);
    RefCountedXdsClientObjectPool xdsClientPool =
    assertThat(provider.get(DUMMY_TARGET)).isNotNull();
  private static final String SERVER_URI = "trafficdirector.googleapis.com";
    }
  public void refCountedXdsClientObjectPool_getObjectCreatesNewInstanceIfAlreadyShutdown() {
    xdsClientPool.returnObject(xdsClient);
    SharedXdsClientPoolProvider provider = new SharedXdsClientPoolProvider();
  static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY =
        BootstrapInfo.builder().servers(Collections.singletonList(server)).node(node).build();
    SharedXdsClientPoolProvider provider = new SharedXdsClientPoolProvider(bootstrapper);

            OAuth2Credentials.create(new AccessToken("token", /* expirationTime= */ null)));

    ServerInfo server = ServerInfo.create(SERVER_URI, InsecureChannelCredentials.create());
    verifyNoMoreInteractions(bootstrapper);
    assertThat(xdsClientPool.getXdsClientForTest()).isNotNull();
    assertThat(xdsClientPool.returnObject(xdsClient1)).isNull();

    // Clean up
import static org.mockito.Mockito.never;
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;

    verify(bootstrapper).bootstrap();

    assertThat(xdsClientPool.getObject()).isSameInstanceAs(xdsClient);
import static org.mockito.Mockito.verify;
    when(bootstrapper.bootstrap()).thenReturn(bootstrapInfo);
  }
  public final MockitoRule mocks = MockitoJUnit.rule();
import io.grpc.Grpc;
import io.grpc.xds.client.Bootstrapper.ServerInfo;
import static com.google.common.truth.Truth.assertThat;
import io.grpc.InsecureChannelCredentials;
  }
    assertThat(provider.get(DUMMY_TARGET)).isNull();
    CallCredsServerInterceptor callCredentialsInterceptor = new CallCredsServerInterceptor();
  public void sharedXdsClientObjectPool_deprecated() throws XdsInitializationException {


    ObjectPool<XdsClient> xdsClientPool =
            .start();

 *
    assertThat(provider.get(DUMMY_TARGET)).isSameInstanceAs(xdsClientPool);
 * See the License for the specific language governing permissions and
        .isSameInstanceAs(xdsClientPool);
        .isSameInstanceAs(xdsClientPool);
  public void sharedXdsClientObjectPool() throws XdsInitializationException {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        provider.getOrCreate("target", bootstrapInfo, metricRecorder, sampleCreds);
    assertThat(xdsClient1.isShutDown()).isTrue();
import java.util.concurrent.TimeUnit;
  }
        ServerCall<ReqT, RespT> serverCall,

import io.grpc.auth.MoreCallCredentials;
 *
import org.junit.runners.JUnit4;
    XdsClient xdsClient1 = xdsClientPool.getObject();
 * Licensed under the Apache License, Version 2.0 (the "License");

        MoreCallCredentials.from(
    XdsClient xdsClient = xdsClientPool.getObject();
        ServerCallHandler<ReqT, RespT> next) {
      tokenFuture.set(metadata.get(AUTHORIZATION_METADATA_KEY));

    verifyNoMoreInteractions(bootstrapper);
import java.util.Collections;
