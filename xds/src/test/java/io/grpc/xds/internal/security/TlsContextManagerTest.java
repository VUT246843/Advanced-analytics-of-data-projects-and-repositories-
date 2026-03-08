
        tlsContextManagerImpl.findOrCreateServerSslContextProvider(downstreamTlsContext);
    UpstreamTlsContext upstreamTlsContext =
import org.mockito.junit.MockitoJUnit;
            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", false);
    assertThat(serverSecretProvider).isNotNull();
        tlsContextManagerImpl.findOrCreateClientSslContextProvider(upstreamTlsContext);
  }
    SslContextProvider serverSecretProvider =
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;

        .buildBootstrapInfo("google_cloud_private_spiffe-server", SERVER_1_KEY_FILE,
 *
    assertThat(clientSecretProvider1).isSameInstanceAs(clientSecretProvider);
    SslContextProvider serverSecretProvider1 =
  @Test
    SslContextProvider clientSecretProvider =
 *

    UpstreamTlsContext upstreamTlsContext1 =
    assertThat(clientSecretProvider).isSameInstanceAs(mockProvider);
        tlsContextManagerImpl.findOrCreateServerSslContextProvider(downstreamTlsContext);
    DownstreamTlsContext downstreamTlsContext =
  @Rule public final MockitoRule mockitoRule = MockitoJUnit.rule();
    SslContextProvider serverSecretProvider1 =
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;

import static com.google.common.truth.Truth.assertThat;
        CommonTlsContextTestsUtil
    verify(mockProvider, times(1)).close();
  }
    SslContextProvider serverSecretProvider =
 * Copyright 2019 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}

import static org.mockito.Mockito.never;
    DownstreamTlsContext downstreamTlsContext1 =
 * limitations under the License.
            "cert-instance2", true, true);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_KEY_FILE;

  @Test
        CommonTlsContextTestsUtil.buildUpstreamTlsContext("cert-instance-2", true);
  }
    when(mockClientFactory.create(upstreamTlsContext)).thenReturn(mockProvider);

            "google_cloud_private_spiffe-server", false, false);
    when(mockProvider.getUpstreamTlsContext()).thenReturn(upstreamTlsContext);
    verify(mockProvider, never()).close();
    assertThat(clientSecretProvider).isNotNull();
    UpstreamTlsContext upstreamTlsContext =
        CommonTlsContextTestsUtil
 * distributed under the License is distributed on an "AS IS" BASIS,
            "google_cloud_private_spiffe-server", false, false);

import org.junit.Rule;
            SERVER_1_PEM_FILE, CA_PEM_FILE, "cert-instance2", SERVER_0_KEY_FILE, SERVER_0_PEM_FILE,
    Bootstrapper.BootstrapInfo bootstrapInfoForServer = CommonBootstrapperTestUtils
 */
/*
    TlsContextManagerImpl tlsContextManagerImpl = new TlsContextManagerImpl(bootstrapInfoForClient);
package io.grpc.xds.internal.security;
    SslContextProvider mockProvider = mock(SslContextProvider.class);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
    TlsContextManagerImpl tlsContextManagerImpl = new TlsContextManagerImpl(bootstrapInfoForClient);
        CommonTlsContextTestsUtil


    DownstreamTlsContext downstreamTlsContext =
import org.junit.Test;
/** Unit tests for {@link TlsContextManagerImpl}. */
        tlsContextManagerImpl.findOrCreateClientSslContextProvider(upstreamTlsContext1);
 * Licensed under the Apache License, Version 2.0 (the "License");
        tlsContextManagerImpl.findOrCreateClientSslContextProvider(upstreamTlsContext);
  @Mock ValueFactory<DownstreamTlsContext, SslContextProvider> mockServerFactory;
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
    assertThat(serverSecretProvider).isSameInstanceAs(mockProvider);
  @Test
    tlsContextManagerImpl.releaseClientSslContextProvider(mockProvider);
public class TlsContextManagerTest {
import static org.mockito.Mockito.verify;
            CA_PEM_FILE, "cert-instance-2", CLIENT_KEY_FILE, CLIENT_PEM_FILE, CA_PEM_FILE, null);
  @Test
  }
    when(mockProvider.getDownstreamTlsContext()).thenReturn(downstreamTlsContext);
        tlsContextManagerImpl.findOrCreateServerSslContextProvider(downstreamTlsContext);
    assertThat(clientSecretProvider).isNotNull();

        CommonTlsContextTestsUtil.buildDownstreamTlsContext(
    TlsContextManagerImpl tlsContextManagerImpl = new TlsContextManagerImpl(bootstrapInfoForServer);
  public void createServerSslContextProvider() {
import io.grpc.xds.internal.security.ReferenceCountingMap.ValueFactory;
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE, CLIENT_PEM_FILE,

import org.junit.runner.RunWith;
    tlsContextManagerImpl.releaseServerSslContextProvider(mockProvider);
    SslContextProvider mockProvider = mock(SslContextProvider.class);
        new TlsContextManagerImpl(mockClientFactory, mockServerFactory);
            "google_cloud_private_spiffe-server", false, false);
  public void createServerSslContextProvider_releaseInstance() {
    UpstreamTlsContext upstreamTlsContext =
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_KEY_FILE;
  public void createClientSslContextProvider_differentInstance() {
  public void createServerSslContextProvider_differentInstance() {
    SslContextProvider serverSecretProvider =
import static org.mockito.Mockito.mock;
        CommonTlsContextTestsUtil.buildDownstreamTlsContext(

        new TlsContextManagerImpl(mockClientFactory, mockServerFactory);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_PEM_FILE;
        tlsContextManagerImpl.findOrCreateServerSslContextProvider(downstreamTlsContext1);

  }
        tlsContextManagerImpl.findOrCreateClientSslContextProvider(upstreamTlsContext);

  @Mock ValueFactory<UpstreamTlsContext, SslContextProvider> mockClientFactory;
    SslContextProvider clientSecretProvider =
 *
        CommonTlsContextTestsUtil.buildDownstreamTlsContext(
            CA_PEM_FILE, null, null, null, null, null);
            SERVER_1_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);
    TlsContextManagerImpl tlsContextManagerImpl = new TlsContextManagerImpl(bootstrapInfoForServer);
    assertThat(serverSecretProvider1).isSameInstanceAs(serverSecretProvider);

    SslContextProvider clientSecretProvider1 =
 * See the License for the specific language governing permissions and
            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", true);
  public void createClientSslContextProvider_releaseInstance() {
 * you may not use this file except in compliance with the License.

import io.grpc.xds.client.Bootstrapper;
    assertThat(serverSecretProvider1).isNotNull();
  @Test
        .buildBootstrapInfo("google_cloud_private_spiffe-server", SERVER_1_KEY_FILE,
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
    verify(mockProvider, times(1)).close();
import org.mockito.Mock;
  public void createClientSslContextProvider() {

import org.mockito.junit.MockitoRule;
        tlsContextManagerImpl.findOrCreateServerSslContextProvider(downstreamTlsContext);
    assertThat(clientSecretProvider1).isNotSameInstanceAs(clientSecretProvider);

    assertThat(serverSecretProvider).isNotNull();

            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", false);
    verify(mockProvider, never()).close();

 * Unless required by applicable law or agreed to in writing, software
    TlsContextManagerImpl tlsContextManagerImpl =
import org.junit.runners.JUnit4;
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE, CLIENT_PEM_FILE,
  }
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_KEY_FILE;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test

    TlsContextManagerImpl tlsContextManagerImpl =
    Bootstrapper.BootstrapInfo bootstrapInfoForServer = CommonBootstrapperTestUtils
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
        CommonTlsContextTestsUtil.buildDownstreamTlsContext(
import io.grpc.xds.client.CommonBootstrapperTestUtils;

        tlsContextManagerImpl.findOrCreateClientSslContextProvider(upstreamTlsContext);
    assertThat(serverSecretProvider1).isNotSameInstanceAs(serverSecretProvider);
@RunWith(JUnit4.class)
    SslContextProvider clientSecretProvider =
            CA_PEM_FILE, null);
    DownstreamTlsContext downstreamTlsContext =
 * You may obtain a copy of the License at
    SslContextProvider clientSecretProvider1 =

    when(mockServerFactory.create(downstreamTlsContext)).thenReturn(mockProvider);

