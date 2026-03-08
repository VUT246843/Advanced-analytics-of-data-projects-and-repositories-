            null,
    verify(mockTlsContextManager, times(1))
    mockSslContextProvider = mock(SslContextProvider.class);
      buildUpstreamTlsContext("google_cloud_private_spiffe", true);
  private void callUpdateSslContext() {
    verify(mockTlsContextManager, times(1))
    SslContextProvider.Callback mockCallback = mock(SslContextProvider.Callback.class);
  }
    callUpdateSslContext();
import java.util.concurrent.Executor;
    verify(mockTlsContextManager, times(1))
import static org.mockito.Mockito.never;
    supplier.close();
    verify(mockCallback, times(1))
 */
    ArgumentCaptor<SslContextProvider.Callback> callbackCaptor =
    upstreamTlsContext =
    Exception exception = new Exception("test");
  private SslContextProvider.Callback mockCallback;
            .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
    SslContextProvider.Callback capturedCallback = callbackCaptor.getValue();
        .updateSslContextAndExtendedX509TrustManager(eq(mockSslContextAndTm));
    callUpdateSslContext();
    supplier.updateSslContext(mockCallback, false);
    verify(mockTlsContextManager, never())
    verify(mockTlsContextManager, times(2))
        .releaseClientSslContextProvider(eq(mockSslContextProvider));
                .setSystemRootCerts(
    supplier.updateSslContext(mockCallback, false);

 * You may obtain a copy of the License at
        .releaseClientSslContextProvider(eq(mockSslContextProvider));
import org.mockito.junit.MockitoRule;
    ArgumentCaptor<SslContextProvider.Callback> callbackCaptor =

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .releaseClientSslContextProvider(null);

    SslContextProvider.Callback capturedCallback = callbackCaptor.getValue();
    verify(mockTlsContextManager, times(3))

  public void autoHostSniFalse_usesSniFromUpstreamTlsContext() {
import javax.net.ssl.X509TrustManager;
        mock(AbstractMap.SimpleImmutableEntry.class);
  public void testClose() {
        .releaseClientSslContextProvider(eq(mockSslContextProvider));
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(mockCallback, times(1))
    verify(mockTlsContextManager, times(1))
            .addCallback(callbackCaptor.capture());
    @SuppressWarnings("unchecked")
    callUpdateSslContext();
    callUpdateSslContext();

  public void testClose_nullSslContextProvider() {
  @Test
    verify(mockTlsContextManager, times(1))
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.mockito.Mockito.times;
    @SuppressWarnings("unchecked")
    capturedCallback.updateSslContextAndExtendedX509TrustManager(mockSslContextAndTm);


        .releaseClientSslContextProvider(eq(mockSslContextProvider));
  @Mock private Executor mockExecutor;
    verify(mockTlsContextManager, times(0))
  }
 * Unit tests for {@link SslContextProviderSupplier}.
    SslContextProvider.Callback capturedCallback = callbackCaptor.getValue();
  public void get_onException() {
 * Unless required by applicable law or agreed to in writing, software
import static org.mockito.Mockito.doReturn;
    assertThat(capturedCallback).isNotNull();
    prepareSupplier();
  private SslContextProvider mockSslContextProvider;
        .releaseClientSslContextProvider(any(SslContextProvider.class));
    mockCallback = mock(SslContextProvider.Callback.class);
  @Test
                .build());
import org.mockito.ArgumentCaptor;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.buildUpstreamTlsContext;
    prepareSupplier();
import static org.mockito.Mockito.doThrow;
            .when(mockTlsContextManager)
    verify(mockSslContextProvider, times(1))
 *
            .releaseClientSslContextProvider(any(SslContextProvider.class));
        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
    supplier.updateSslContext(mockCallback, false);
        .releaseClientSslContextProvider(any(SslContextProvider.class));
    capturedCallback.onException(exception);
    SslContextProvider.Callback mockCallback = mock(SslContextProvider.Callback.class);
    verify(mockTlsContextManager, times(0))
        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
        .releaseClientSslContextProvider(any(SslContextProvider.class));
            "cert-default",
    verify(mockCallback, times(1))
    verify(mockSslContextProvider, times(1)).addCallback(callbackCaptor.capture());
            "root-default",
    verify(mockTlsContextManager, times(3))
    doReturn(mockExecutor).when(mockCallback).getExecutor();
    AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> mockSslContextAndTm =
/**
    AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> mockSslContextAndTm =
import static org.mockito.ArgumentMatchers.any;
    verify(mockTlsContextManager, times(3))
 * limitations under the License.
    assertThat(capturedCallback).isNotNull();
    assertThat(capturedCallback).isNotNull();
}

        .updateSslContextAndExtendedX509TrustManager(eq(mockSslContextAndTm));
    ArgumentCaptor<SslContextProvider.Callback> callbackCaptor =
    verify(mockSslContextProvider, times(1)).addCallback(callbackCaptor.capture());
        ArgumentCaptor.forClass(SslContextProvider.Callback.class);

        .releaseClientSslContextProvider(eq(mockSslContextProvider));
    doReturn(mockSslContextProvider)
                    CertificateValidationContext.SystemRootCerts.getDefaultInstance())
        CommonTlsContextTestsUtil.buildNewUpstreamTlsContextForCertProviderInstance(
 * distributed under the License is distributed on an "AS IS" BASIS,
            .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
    SslContextProvider.Callback mockCallback = mock(SslContextProvider.Callback.class);
  @Mock private TlsContextManager mockTlsContextManager;
    verify(mockTlsContextManager, times(1))
import static org.mockito.Mockito.verify;
        ArgumentCaptor.forClass(SslContextProvider.Callback.class);
    verify(mockTlsContextManager, times(1))
  @Test
  }
  }
    verify(mockCallback, times(1)).onException(eq(exception));
import org.mockito.junit.MockitoJUnit;
        .updateSslContextAndExtendedX509TrustManager(eq(mockSslContextAndTm));
  public void systemRootCertsWithMtls_callbackExecutedFromProvider() {
    assertThat(capturedCallback).isNotNull();
  private EnvoyServerProtoData.UpstreamTlsContext upstreamTlsContext =
package io.grpc.xds.internal.security;
    prepareSupplier();
    callUpdateSslContext();
        .releaseClientSslContextProvider(eq(mockSslContextProvider));
  }
 * See the License for the specific language governing permissions and
import java.util.AbstractMap;
import static com.google.common.truth.Truth.assertThat;
        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
  }

import io.grpc.xds.EnvoyServerProtoData;
public class SslContextProviderSupplierTest {
    doThrow(new NullPointerException()).when(mockTlsContextManager)
    verify(mockTlsContextManager, times(2))
    verify(mockSslContextProvider, times(1)).addCallback(callbackCaptor.capture());
        mock(AbstractMap.SimpleImmutableEntry.class);
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
        mock(AbstractMap.SimpleImmutableEntry.class);

  }
import static org.mockito.Mockito.mock;
/*
        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
    supplier.updateSslContext(mockCallback, false);
  private void prepareSupplier() {
import org.junit.runners.JUnit4;
import org.junit.Rule;
    prepareSupplier();
    supplier = new SslContextProviderSupplier(upstreamTlsContext, mockTlsContextManager);
  @Test
        ArgumentCaptor.forClass(SslContextProvider.Callback.class);
  @Test
 */
    ArgumentCaptor<SslContextProvider.Callback> callbackCaptor =
    verify(mockTlsContextManager, times(0))
    verify(mockTlsContextManager, times(2))
    @SuppressWarnings("unchecked")
 * you may not use this file except in compliance with the License.
        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
        ArgumentCaptor.forClass(SslContextProvider.Callback.class);


    AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> mockSslContextAndTm =
 *
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import org.junit.Test;
@RunWith(JUnit4.class)
import io.grpc.xds.TlsContextManager;
    SslContextProvider.Callback capturedCallback = callbackCaptor.getValue();
 * Copyright 2020 The gRPC Authors
    supplier.updateSslContext(mockCallback, false);
import org.mockito.Mock;
  private SslContextProviderSupplier supplier;
            null,
    supplier.close();
import static org.mockito.ArgumentMatchers.eq;
 *
    capturedCallback.updateSslContextAndExtendedX509TrustManager(mockSslContextAndTm);

        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));

  }
            "gcp_id",
import io.netty.handler.ssl.SslContext;
import org.junit.runner.RunWith;
    prepareSupplier();
    verify(mockTlsContextManager, times(3))
    prepareSupplier();
        .findOrCreateClientSslContextProvider(eq(upstreamTlsContext));
  public void get_updateSecret() {
    callUpdateSslContext();
            CertificateValidationContext.newBuilder()
    capturedCallback.updateSslContextAndExtendedX509TrustManager(mockSslContextAndTm);
