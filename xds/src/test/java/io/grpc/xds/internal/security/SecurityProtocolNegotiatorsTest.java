    }
    ClientSecurityHandler clientSecurityHandler =
    UpstreamTlsContext upstreamTlsContext = CommonTlsContextTestsUtil.buildUpstreamTlsContext(
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, null);
    doNothing().when(logger).log(any(ChannelLogLevel.class), anyString());
        CommonTlsContextTestsUtil
            new TlsContextManagerImpl(bootstrapInfoForClient));

    channelHandlerCtx = pipeline.context(SecurityProtocolNegotiators.ServerSecurityHandler.class);
    assertThat(((ClientSecurityHandler) newHandler).getSni()).isEqualTo(FAKE_AUTHORITY);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;

  @Test
        }, false);
  @Test
        .buildBootstrapInfo("google_cloud_private_spiffe-server", SERVER_1_KEY_FILE,
    ClientSecurityProtocolNegotiator pn =
              new SslContextProviderSupplier(downstreamTlsContext, tlsContextManager)).build();
    } catch (NullPointerException expected) {
    CommonCertProviderTestUtils.register0();
            future.set(sslContextAndTm);
        }, false);
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
import io.netty.channel.ChannelHandlerContext;

  private static final String SNI_IN_UTC = "sni-in-upstream-tls-context";

    ChannelHandler mockChannelHandler = mock(ChannelHandler.class);
    FakeClock executor = new FakeClock();
    assertThat(iterator.next().getValue()).isSameInstanceAs(mockChannelHandler);
        CommonTlsContextTestsUtil
 *
            Attributes.newBuilder()
          new DefaultHttp2ConnectionEncoder(conn, new DefaultHttp2FrameWriter());
    assertThat(newHandler).isInstanceOf(ClientSecurityHandler.class);
    SslContextProviderSupplier sslContextProviderSupplier =
            CLIENT_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);
      pn.newHandler(grpcHandler);
      FakeGrpcHttp2ConnectionHandler.newHandler();
    GrpcHttp2ConnectionHandler mockHandler = mock(GrpcHttp2ConnectionHandler.class);

                .set(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER,
    channel.runPendingTasks();
      throws InterruptedException, TimeoutException, ExecutionException {
          @Override
        .contains("ProtocolNegotiators.ServerTlsHandler");

 * Unless required by applicable law or agreed to in writing, software
    UpstreamTlsContext upstreamTlsContext =
            CLIENT_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);
 * Copyright 2019 The gRPC Authors
            CLIENT_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);
  private static final String FAKE_AUTHORITY = "authority";
import io.netty.handler.codec.http2.Http2Settings;
    public String getAuthority() {
    channel.runPendingTasks(); // need this for tasks to execute on eventLoop
        ChannelPromise channelUnused,
    ProtocolNegotiator mockProtocolNegotiator = mock(ProtocolNegotiator.class);
    pipeline.addLast(clientSecurityHandler);
  }

            future.set(sslContextAndTm);
import static io.grpc.xds.internal.security.SecurityProtocolNegotiators.ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER;
  }
    executor.runDueTasks();
    pipeline.addLast(clientSecurityHandler);
    channelHandlerCtx = pipeline.context(handlerPickerHandler);

  }
    // ProtocolNegotiators.ClientTlsHandler.class not accessible, get canonical name
    // kick off protocol negotiation: should replace HandlerPickerHandler with ServerSecurityHandler
    // we need InetSocketAddress instead of EmbeddedSocketAddress as localAddress for this test
    Object fromFuture = future.get(2, TimeUnit.SECONDS);
                    new SslContextProviderSupplier(upstreamTlsContext, mockTlsContextManager))
    pipeline.addLast(handlerPickerHandler);
    assertNotNull(channelHandlerCtx); // non-null since we just added it
        }, false);
      DefaultHttp2Connection conn = new DefaultHttp2Connection(/*server=*/ false);
import java.util.AbstractMap;
import static org.mockito.Mockito.doNothing;
import io.grpc.xds.internal.security.certprovider.CommonCertProviderTestUtils;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
    pipeline.addLast(handlerPickerHandler);
  public void clientSecurityHandler_addLast()

  @Test
    channelHandlerCtx = pipeline.context(SecurityProtocolNegotiators.ServerSecurityHandler.class);
    SslContextProviderSupplier sslContextProviderSupplier =
    assertThat(iterator.next().getValue()).isInstanceOf(SslHandler.class);
        };

    SslContextProviderSupplier sslContextProviderSupplier =

 * you may not use this file except in compliance with the License.
        new SslContextProviderSupplier(upstreamTlsContext,
          @Override
    channelHandlerCtx = pipeline.context(clientSecurityHandler);
    channel.runPendingTasks(); // need this for tasks to execute on eventLoop
              AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm) {
import java.util.concurrent.TimeUnit;
    final SettableFuture<Object> future = SettableFuture.create();
    assertThat(channelHandlerCtx).isNotNull();
    channel.checkException();
      throws InterruptedException, TimeoutException, ExecutionException {
    // kick off protocol negotiation: should replace HandlerPickerHandler with ServerSecurityHandler
  @Test
    ProtocolNegotiationEvent event = InternalProtocolNegotiationEvent.getDefault();
  public void serverSecurityHandler_defaultDownstreamTlsContext_expectFallbackProtocolNegotiator()
        CommonTlsContext.newBuilder().build());
import io.netty.handler.ssl.SslHandler;
        Http2ConnectionDecoder decoder,
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
            grpcHandler, null);
        new SslContextProviderSupplier(upstreamTlsContext,
    UpstreamTlsContext upstreamTlsContext = CommonTlsContextTestsUtil.buildUpstreamTlsContext(
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
      assertThat(expected)

    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
    CommonCertProviderTestUtils.register0();
    SecurityProtocolNegotiators.HandlerPickerHandler handlerPickerHandler =
    when(mockHandler.getEagAttributes())

    }
  }
    assertThat(fromFuture).isInstanceOf(AbstractMap.SimpleImmutableEntry.class);
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE,
    ProtocolNegotiationEvent event = InternalProtocolNegotiationEvent.getDefault();
            CA_PEM_FILE, null, null, null, null, null);
        new SslContextProviderSupplier(downstreamTlsContext, tlsContextManager);
import io.grpc.ChannelLogger.ChannelLogLevel;
                .build());
import static org.mockito.ArgumentMatchers.anyString;
    pipeline.addLast(handlerPickerHandler);
    // we need InetSocketAddress instead of EmbeddedSocketAddress as localAddress for this test
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
      throws IOException {
    when(mockProtocolNegotiator.newHandler(grpcHandler)).thenReturn(mockChannelHandler);
    } catch (Exception e) {
          }
    CommonCertProviderTestUtils.register(executor);
    final SettableFuture<Object> future = SettableFuture.create();
    Iterator<Map.Entry<String, ChannelHandler>> iterator = pipeline.iterator();
  @Test
    ClientSecurityHandler clientSecurityHandler =
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
            new TlsContextManagerImpl(bootstrapInfoForClient));
    Object fromFuture = future.get(5, TimeUnit.SECONDS);
    ChannelHandler mockChannelHandler = mock(ChannelHandler.class);
    // no more handlers in the pipeline
import org.junit.Test;
    CommonCertProviderTestUtils.register(executor);
          public void updateSslContextAndExtendedX509TrustManager(
          }

    assertThat(newHandler).isInstanceOf(ClientSecurityHandler.class);
import io.netty.handler.ssl.SslContext;
    channel.runPendingTasks(); // need this for tasks to execute on eventLoop
    doNothing().when(logger).log(any(ChannelLogLevel.class), anyString());
    try {
        new SslContextProviderSupplier(upstreamTlsContext,
    Bootstrapper.BootstrapInfo bootstrapInfoForServer = CommonBootstrapperTestUtils
            return new InetSocketAddress("172.168.2.2", 90);
          .contains("No TLS config and no fallbackProtocolNegotiator!");
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", true);
            Attributes.newBuilder()
    Iterator<Map.Entry<String, ChannelHandler>> iterator = pipeline.iterator();
      DefaultHttp2ConnectionEncoder encoder =
          @Override
    CommonCertProviderTestUtils.register(executor);
        new SslContextProviderSupplier(upstreamTlsContext,
                .set(XdsInternalAttributes.ATTR_ADDRESS_NAME, FAKE_AUTHORITY)
import java.net.InetSocketAddress;
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, HOSTNAME);
    sslContextProviderSupplier
    ChannelLogger logger = mock(ChannelLogger.class);
          public SocketAddress localAddress() {
    UpstreamTlsContext upstreamTlsContext =
import java.io.IOException;
      super(channelUnused, decoder, encoder, initialSettings, new NoopChannelLogger());
    CommonCertProviderTestUtils.register0();
    assertThat(iterator.hasNext()).isFalse();
          @Override
    SslContextProviderSupplier sslContextProviderSupplier =
              AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm) {
    pipeline.fireUserEventTriggered(sslEvent);
    FakeClock executor = new FakeClock();
    pipeline.addLast(handlerPickerHandler);
import io.netty.handler.codec.http2.DefaultHttp2Connection;
        CommonTlsContextTestsUtil.buildUpstreamTlsContext(
    static FakeGrpcHttp2ConnectionHandler newHandler() {
    when(mockHandler.getEagAttributes())
import java.util.Iterator;
  public void serverSecurityHandler_nullTlsContext_expectFallbackProtocolNegotiator() {
  @Test
          @Override
        .thenReturn(
 *     http://www.apache.org/licenses/LICENSE-2.0


public class SecurityProtocolNegotiatorsTest {
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
          public void updateSslContextAndExtendedX509TrustManager(
import io.grpc.xds.TlsContextManager;
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE,
import org.junit.runner.RunWith;
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, HOSTNAME);
    TlsContextManagerImpl tlsContextManager = new TlsContextManagerImpl(bootstrapInfoForServer);
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
      DefaultHttp2ConnectionDecoder decoder =
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
            "google_cloud_private_spiffe-server", true, true);
          public SocketAddress remoteAddress() {
import io.grpc.xds.internal.security.SecurityProtocolNegotiators.ClientSecurityHandler;
            CLIENT_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);

    assertNotNull(channelHandlerCtx);
    sslContextProviderSupplier
    channel.runPendingTasks();
import io.netty.channel.embedded.EmbeddedChannel;
            new TlsContextManagerImpl(bootstrapInfoForClient));
    assertThat(channelHandlerCtx).isNotNull(); // should find HandlerPickerHandler
    assertThat(channelHandlerCtx).isNotNull(); // HandlerPickerHandler still there
    pipeline.addLast(clientSecurityHandler);

    channel =
    }
import java.util.concurrent.TimeoutException;
    ChannelLogger logger = mock(ChannelLogger.class);
import static com.google.common.truth.Truth.assertThat;
  public void serverSecurityHandler_addLast()
          protected void onException(Throwable throwable) {
import static org.junit.Assert.assertNotNull;
    SslContextProviderSupplier sslContextProviderSupplier =
    pipeline.remove(clientSecurityHandler);
package io.grpc.xds.internal.security;
            grpcHandler, mockProtocolNegotiator);
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
            CommonTlsContext.newBuilder().build(), "", true, false);
        new SslContextProviderSupplier(upstreamTlsContext,
    ClientSecurityProtocolNegotiator pn =
import io.grpc.netty.ProtocolNegotiationEvent;
      channel.checkException();

    CommonCertProviderTestUtils.register0();

import io.grpc.internal.TestUtils.NoopChannelLogger;
    SslContextProviderSupplier sslContextProviderSupplier =


import io.netty.handler.ssl.SslHandshakeCompletionEvent;
import io.grpc.netty.GrpcHttp2ConnectionHandler;
    SecurityProtocolNegotiators.HandlerPickerHandler handlerPickerHandler =
  }
            new TlsContextManagerImpl(bootstrapInfoForClient));

import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
          }
    FakeClock executor = new FakeClock();
    assertThat(iterator.hasNext()).isFalse();
  }
import static org.junit.Assert.fail;
  @Test
    }
      assertThat(e).hasMessageThat().contains("No certificate source found!");
                .set(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER,
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
import org.junit.runners.JUnit4;
  @Test
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, "");
  private static final String HOSTNAME = "hostname";
    channelHandlerCtx = pipeline.context(clientSecurityHandler);
import io.grpc.xds.internal.security.SecurityProtocolNegotiators.ClientSecurityProtocolNegotiator;
        new ClientSecurityProtocolNegotiator(/* fallbackProtocolNegotiator= */ null);
 * limitations under the License.
  @Test
    assertThat(channelHandlerCtx).isNull();
    ClientSecurityHandler clientSecurityHandler =
    SecurityProtocolNegotiators.HandlerPickerHandler handlerPickerHandler =
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
        "google_cloud_private_spiffe-client", true, SNI_IN_UTC, false);
  }
        new ClientSecurityProtocolNegotiator(InternalProtocolNegotiators.plaintext());

    UpstreamTlsContext upstreamTlsContext =
    assertThat(iterator.next().getValue()).isSameInstanceAs(mockChannelHandler);
    FakeGrpcHttp2ConnectionHandler(
    CommonCertProviderTestUtils.register(executor);
        .updateSslContext(new SslContextProvider.Callback(MoreExecutors.directExecutor()) {
    FakeClock executor = new FakeClock();
    when(mockHandler.getNegotiationLogger()).thenReturn(logger);
    channel.runPendingTasks();
    ClientSecurityHandler clientSecurityHandler =
    assertThat(channelHandlerCtx).isNull();
    ClientSecurityHandler clientSecurityHandler =
    // kick off protocol negotiation.
  @Test
    assertThat(newHandler).isNotNull();
            return new InetSocketAddress("172.168.1.1", 80);
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, HOSTNAME);
  }
    assertThat(clientSecurityHandler.getSni()).isEqualTo(SNI_IN_UTC);
    assertThat(clientSecurityHandler.getSni()).isEqualTo(SNI_IN_UTC);
    Iterator<Map.Entry<String, ChannelHandler>> iterator = pipeline.iterator();
            SERVER_1_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);
            future.set(sslContextAndTm);

        = new ClientSecurityProtocolNegotiator(mockProtocolNegotiator);
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
    // pipeline should have SslHandler and ClientTlsHandler
  }
 * See the License for the specific language governing permissions and
          }
        "google_cloud_private_spiffe-client", true, SNI_IN_UTC, true);
          new DefaultHttp2ConnectionDecoder(conn, encoder, new DefaultHttp2FrameReader());
    ChannelHandler newHandler = pn.newHandler(mockHandler);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_KEY_FILE;
    assertThat(channelHandlerCtx).isNull();

    assertThat(channelHandlerCtx).isNull();
        .thenReturn(
        new SecurityProtocolNegotiators.HandlerPickerHandler(

            new TlsContextManagerImpl(bootstrapInfoForClient));
    // ProtocolNegotiators.ServerTlsHandler.class is not accessible, get canonical name
      Http2Settings settings = new Http2Settings();
    assertThat(clientSecurityHandler.getSni()).isEqualTo(SNI_IN_UTC);
import java.util.Map;
    pipeline = channel.pipeline();


            grpcHandler, mockProtocolNegotiator);
  public void clientSecurityProtocolNegotiatorNewHandler_noFallback_expectException() {
          }
          protected void onException(Throwable throwable) {
        new SecurityProtocolNegotiators.HandlerPickerHandler(
/*

  @Test
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE,
  public void clientSecurityProtocolNegotiatorNewHandler_fireProtocolNegotiationEvent()

        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE,

    assertThat(channelHandlerCtx).isNull();
    // kick off protocol negotiation

import io.grpc.xds.client.Bootstrapper;
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils
        .contains("ProtocolNegotiators.ClientTlsHandler");
import java.util.concurrent.ExecutionException;
    channelHandlerCtx = pipeline.context(clientSecurityHandler);
    ClientSecurityHandler clientSecurityHandler =

                .build());
      throws InterruptedException, TimeoutException, ExecutionException {
      return FAKE_AUTHORITY;
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
          }
import java.security.cert.CertStoreException;
    assertThat(iterator.next().getValue().getClass().getCanonicalName())
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.withAttributes(event, attr));
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE, CLIENT_PEM_FILE,
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, HOSTNAME);
  public void clientSecurityProtocolNegotiator_autoHostSni_hostnamePassedToClientSecurityHandlr() {
            .toBuilder().set(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER, null).build();
          }
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
        new SecurityProtocolNegotiators.HandlerPickerHandler(grpcHandler,
            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", true);
import static org.mockito.Mockito.mock;
  }
    executor.runDueTasks();
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
    assertThat(newHandler).isSameInstanceAs(mockChannelHandler);
            CLIENT_PEM_FILE, CA_PEM_FILE, null, null, null, null, null);
import io.netty.channel.ChannelHandler;
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
    ProtocolNegotiator mockProtocolNegotiator = mock(ProtocolNegotiator.class);
    Iterator<Map.Entry<String, ChannelHandler>> iterator = pipeline.iterator();
import io.grpc.xds.internal.XdsInternalAttributes;
  @Test
    ChannelHandler newHandler = pn.newHandler(grpcHandler);
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
        .updateSslContext(new SslContextProvider.Callback(MoreExecutors.directExecutor()) {
    UpstreamTlsContext upstreamTlsContext =
    assertThat(fromFuture).isInstanceOf(AbstractMap.SimpleImmutableEntry.class);

  public void sniInClientSecurityHandler_autoHostSniIsFalse_usesSniFromUpstreamTlsContext() {

      fail("exception expected!");
        new SecurityProtocolNegotiators.HandlerPickerHandler(
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
          @Override
    assertThat(executor.runDueTasks()).isEqualTo(1);
    channel =
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.withAttributes(event, attr));
    channel.runPendingTasks();
    // pipeline should only have SslHandler and ServerTlsHandler
    // kick off protocol negotiation
    ProtocolNegotiator mockProtocolNegotiator = mock(ProtocolNegotiator.class);

                InternalProtocolNegotiators.serverPlaintext());
      return new FakeGrpcHttp2ConnectionHandler(
  }
    try {

 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.common.util.concurrent.MoreExecutors;
          /*channelUnused=*/ null, decoder, encoder, settings);
@RunWith(JUnit4.class)
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
  private ChannelHandlerContext channelHandlerCtx;
    Object fromFuture = future.get(2, TimeUnit.SECONDS);
          }

          @Override
  private ChannelPipeline pipeline = channel.pipeline();
    assertThat(channelHandlerCtx).isNotNull(); // should find HandlerPickerHandler
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
    SslContextProviderSupplier sslContextProviderSupplier =
    assertThat(iterator.next().getValue()).isInstanceOf(SslHandler.class);
    channel.runPendingTasks();
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;
          protected void onException(Throwable throwable) {
        Http2ConnectionEncoder encoder,
    when(mockHandler.getNegotiationLogger()).thenReturn(logger);
        CommonTlsContextTestsUtil
    when(mockProtocolNegotiator.newHandler(grpcHandler)).thenReturn(mockChannelHandler);
  }
    SecurityProtocolNegotiators.HandlerPickerHandler handlerPickerHandler =
        .updateSslContext(new SslContextProvider.Callback(MoreExecutors.directExecutor()) {
        new SslContextProviderSupplier(upstreamTlsContext,
  private EmbeddedChannel channel = new EmbeddedChannel();

    channelHandlerCtx = pipeline.context(clientSecurityHandler);
        new SslContextProviderSupplier(upstreamTlsContext,
  public void clientSecurityProtocolNegotiatorNewHandler_handleHandlerRemoved() {
    // kick off protocol negotiation.
    Attributes attr = InternalProtocolNegotiationEvent.getAttributes(event)
      assertThat(e).isInstanceOf(CertStoreException.class);
    Bootstrapper.BootstrapInfo bootstrapInfoForClient = CommonBootstrapperTestUtils

    TlsContextManager mockTlsContextManager = mock(TlsContextManager.class);
    assertTrue(channel.isOpen());
import io.netty.channel.ChannelPromise;
    UpstreamTlsContext upstreamTlsContext =
import static org.mockito.Mockito.when;
  public void clientSecurityProtocolNegotiatorNewHandler_noTlsContextAttribute() {

    Attributes attr = InternalProtocolNegotiationEvent.getAttributes(event)
 */
    GrpcHttp2ConnectionHandler mockHandler = mock(GrpcHttp2ConnectionHandler.class);
        "google_cloud_private_spiffe-client", true, SNI_IN_UTC, true);


import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_KEY_FILE;
  public void clientSecurityProtocolNegotiatorNewHandler_withTlsContextAttribute() {
        new EmbeddedChannel() {
import io.grpc.xds.client.CommonBootstrapperTestUtils;
          .hasMessageThat()
  @Test
 *
import javax.net.ssl.X509TrustManager;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
    SslContextProviderSupplier sslContextProviderSupplier =
          }
  private final GrpcHttp2ConnectionHandler grpcHandler =

            future.set(throwable);
            new TlsContextManagerImpl(bootstrapInfoForClient));
    channelHandlerCtx = pipeline.context(clientSecurityHandler);
    assertThat(channelHandlerCtx).isNotNull(); // should find HandlerPickerHandler

    ClientSecurityProtocolNegotiator pn

          @Override
        };

  }
            future.set(throwable);
    sslContextProviderSupplier
    assertThat(channelHandlerCtx).isNull();
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE, CLIENT_PEM_FILE,
  @Test
    UpstreamTlsContext upstreamTlsContext = CommonTlsContextTestsUtil.buildUpstreamTlsContext(
  public void sniInClientSecurityHandler_autoHostSniIsTrue_usesEndpointHostname() {
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void sniInClientSecurityHandler_autoHostSni_endpointHostnameIsNull_usesSniFromUtc() {
  private static final class FakeGrpcHttp2ConnectionHandler extends GrpcHttp2ConnectionHandler {
import io.grpc.internal.FakeClock;

    assertThat(newHandler).isNotNull();
import io.grpc.netty.InternalProtocolNegotiationEvent;
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
import io.grpc.ChannelLogger;
import static org.mockito.ArgumentMatchers.any;
        CommonTlsContextTestsUtil.buildDownstreamTlsContext(
    assertThat(executor.runDueTasks()).isEqualTo(1);
                    new SslContextProviderSupplier(upstreamTlsContext, mockTlsContextManager))
 *
        CommonTlsContextTestsUtil
    final SettableFuture<Object> future = SettableFuture.create();
import com.google.common.util.concurrent.SettableFuture;
            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", true);

import io.netty.channel.ChannelPipeline;

    UpstreamTlsContext upstreamTlsContext = CommonTlsContextTestsUtil.buildUpstreamTlsContext(
    channelHandlerCtx = pipeline.context(handlerPickerHandler);
              AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm) {
    // kick off protocol negotiation.
    ChannelHandler mockChannelHandler = mock(ChannelHandler.class);

          public void updateSslContextAndExtendedX509TrustManager(
    @Override
            future.set(throwable);
    ClientSecurityProtocolNegotiator pn =
  public void sniInClientSecurityHandler_autoHostSni_endpointHostnameIsEmpty_usesSniFromUtc() {
        .buildBootstrapInfo("google_cloud_private_spiffe-client", CLIENT_KEY_FILE,
/** Unit tests for {@link SecurityProtocolNegotiators}. */
    channel.runPendingTasks(); // need this for tasks to execute on eventLoop
        new ClientSecurityProtocolNegotiator(InternalProtocolNegotiators.plaintext());
    ClientSecurityHandler clientSecurityHandler =
            .toBuilder().set(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER,
 * You may obtain a copy of the License at
            .buildUpstreamTlsContext("google_cloud_private_spiffe-client", true, "", true);
            return new InetSocketAddress("172.168.1.1", 80);
    ChannelHandler newHandler = pn.newHandler(mockHandler);
  public void nullTlsContext_nullFallbackProtocolNegotiator_expectException() {
            CA_PEM_FILE, null, null, null, null, null);
import io.grpc.netty.InternalProtocolNegotiators;
  }
        Http2Settings initialSettings) {
    assertThat(channelHandlerCtx).isNotNull(); // should find HandlerPickerHandler
        new ClientSecurityHandler(grpcHandler, sslContextProviderSupplier, HOSTNAME);
            new TlsContextManagerImpl(bootstrapInfoForClient));
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
import java.net.SocketAddress;
    }
    when(mockProtocolNegotiator.newHandler(grpcHandler)).thenReturn(mockChannelHandler);
    assertThat(newHandler).isNotNull();

import io.grpc.Attributes;

    assertThat(fromFuture).isInstanceOf(AbstractMap.SimpleImmutableEntry.class);
  }
    assertThat(clientSecurityHandler.getSni()).isEqualTo(HOSTNAME);
        new EmbeddedChannel() {

          public SocketAddress localAddress() {
    assertThat(iterator.next().getValue().getClass().getCanonicalName())
    pipeline = channel.pipeline();
  @Test
  }
    DownstreamTlsContext downstreamTlsContext =
import static org.junit.Assert.assertTrue;

    channel.runPendingTasks(); // need this for tasks to execute on eventLoop
          @Override
      fail("exception expected!");
    TlsContextManager mockTlsContextManager = mock(TlsContextManager.class);
    // no more handlers in the pipeline
    pipeline.fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
}

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
