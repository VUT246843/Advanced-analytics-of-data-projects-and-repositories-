  }
  }
    sendListenerUpdate(localAddress, tlsContext1, null,

import io.envoyproxy.envoy.config.core.v3.SocketAddress.Protocol;

            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
    callUpdateSslContext(returnedSupplier);
    final SettableFuture<Server> start = SettableFuture.create();
import org.junit.runner.RunWith;
  private void callUpdateSslContext(SslContextProviderSupplier sslContextProviderSupplier) {

      DefaultHttp2Connection conn = new DefaultHttp2Connection(/*server=*/ false);

    Executors.newSingleThreadExecutor().execute(new Runnable() {

import com.google.common.util.concurrent.SettableFuture;
      public void run() {
        .generateListenerUpdate(xdsClient, ImmutableList.of(1234), tlsContext2,
    SslContextProvider sslContextProvider2 = mock(SslContextProvider.class);
    sendListenerUpdate(new InProcessSocketAddress("test1"), null, null, tlsContextManager);
            tlsContextManager);
    xdsServerWrapper = new XdsServerWrapper("0.0.0.0:" + PORT, mockBuilder, listener,
            .generateListenerUpdate(xdsClient, ImmutableList.of(), tlsContext,
    XdsServerTestHelper
import org.junit.Rule;
        try {
    @Override
  public void nonInetSocketAddress_expectNull() throws Exception {
    } catch (TimeoutException ex) {
import com.google.common.collect.ImmutableList;
import static io.grpc.xds.internal.security.SecurityProtocolNegotiators.ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER;
    Executors.newSingleThreadExecutor().execute(new Runnable() {
  @Mock
  @Test
    localAddress = new InetSocketAddress(ipLocalAddress, PORT);
    assertThat(sslContextProviderSupplier).isNotNull();
    when(mockServer.isShutdown()).thenReturn(false);
      }
        EnvoyServerProtoData.Listener.create(
            getSslContextProviderSupplier(selectorManager.getSelectorToUpdateSelector());
    static FakeGrpcHttp2ConnectionHandler newHandler() {
        }
    };
  public void setUp() {
    assertThat(returnedSupplier.getTlsContext()).isSameInstanceAs(tlsContext2);
    assertThat(getSslContextProviderSupplier(selector)).isNull();
        @Override
import io.netty.channel.ChannelHandler;
      throws Exception {
      start.get(START_WAIT_AFTER_LISTENER_MILLIS, TimeUnit.MILLISECONDS);
    callUpdateSslContext(returnedSupplier);
        } catch (Exception ex) {
  Server mockServer;
      @Override
        sslSet.set(InternalProtocolNegotiationEvent.getAttributes(e)
    GrpcHttp2ConnectionHandler grpcHandler = FakeGrpcHttp2ConnectionHandler.newHandler();
        } catch (Exception ex) {
  private XdsServerWrapper xdsServerWrapper;
    }
    Executors.newSingleThreadExecutor().execute(new Runnable() {
package io.grpc.xds;
      public SocketAddress localAddress() {
      public SocketAddress remoteAddress() {
        }
        .isNull();

  private static final int PORT = 7000;
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;
  private DownstreamTlsContext tlsContext3;
import static org.mockito.Mockito.times;
            .thenReturn(sslContextProvider1);
            .thenReturn(sslContextProvider3);

    final SettableFuture<Server> start = SettableFuture.create();
          return localAddress;
    assertThat(returnedSupplier.getTlsContext()).isSameInstanceAs(tlsContext1);
 * Unless required by applicable law or agreed to in writing, software

    sendListenerUpdate(localAddress, tlsContext1, null,
    public String getAuthority() {
import static com.google.common.truth.Truth.assertThat;
import org.mockito.junit.MockitoJUnit;
    pipeline = channel.pipeline();

    xdsServerWrapper.shutdown();
    SslContextProvider.Callback callback = mock(SslContextProvider.Callback.class);
                    tlsContextForDefaultFilterChain, tlsContextManager);
    when(tlsContextManager.findOrCreateServerSslContextProvider(eq(tlsContext1)))
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
    callUpdateSslContext(returnedSupplier);
          start.setException(ex);
import static io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector.NO_FILTER_CHAIN;
    InetAddress ipLocalAddress = InetAddress.getByName("10.1.2.3");
        public SocketAddress localAddress() {
  private FakeXdsClient xdsClient = new FakeXdsClient();
import java.net.SocketAddress;
      return new FakeGrpcHttp2ConnectionHandler(
    when(tlsContextManager.findOrCreateServerSslContextProvider(eq(tlsContext1)))
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
import io.grpc.Status;
    verify(tlsContextManager, never())

            getSslContextProviderSupplier(selectorManager.getSelectorToUpdateSelector());
        return localAddress;
    SslContextProviderSupplier returnedSupplier =
  public void emptyFilterChain_expectNull() throws Exception {
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
  }
    }
  public void releaseOldSupplierOnTemporaryError_noClose() throws Exception {
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector;
    localAddress = new InetSocketAddress(ipLocalAddress, PORT);
          start.set(xdsServerWrapper.start());
 *
    pipeline.fireUserEventTriggered(event);
 *     http://www.apache.org/licenses/LICENSE-2.0
    final InetSocketAddress remoteAddress = new InetSocketAddress(ipRemoteAddress, 1234);
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
    assertThat(selectorManager.getSelectorToUpdateSelector()).isSameInstanceAs(NO_FILTER_CHAIN);
    InetAddress ipLocalAddress = InetAddress.getByName("10.1.2.3");
import static org.mockito.Mockito.verify;
    SslContextProviderSupplier returnedSupplier =
    FilterChainSelector selector = selectorManager.getSelectorToUpdateSelector();
import static org.mockito.Mockito.timeout;
            ChannelPromise channelUnused,
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
    }
        @Override
  }
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
    SslContextProvider sslContextProvider3 = mock(SslContextProvider.class);
    XdsServerTestHelper
            ImmutableList.of(),
    FakeGrpcHttp2ConnectionHandler(
  @Before
      super(channelUnused, decoder, encoder, initialSettings, new NoopChannelLogger());
  }
            Http2ConnectionDecoder decoder,
import java.util.concurrent.TimeUnit;
      @Override
  private XdsServingStatusListener listener;
    SslContextProviderSupplier returnedSupplier =
        return remoteAddress;
          return localAddress;
import static org.junit.Assert.fail;
    channel = new EmbeddedChannel() {
    ProtocolNegotiator mockDelegate = mock(ProtocolNegotiator.class);
    start.get(START_WAIT_AFTER_LISTENER_MILLIS, TimeUnit.MILLISECONDS);
        } catch (Exception ex) {
        public SocketAddress localAddress() {
  }
    returnedSupplier = getSslContextProviderSupplier(selectorManager.getSelectorToUpdateSelector());
import io.grpc.xds.XdsServerTestHelper.FakeXdsClient;

 * Licensed under the Apache License, Version 2.0 (the "License");
      public void run() {
      }
import io.netty.handler.codec.http2.Http2Settings;
    sendListenerUpdate(localAddress, tlsContext2, null,
            tlsContext3, tlsContextManager);
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import io.netty.handler.codec.http2.DefaultHttp2Connection;
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
      @Override
        ctx.pipeline().remove(this);

 *
          start.setException(ex);
            .get(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER));
  @Mock private TlsContextManager tlsContextManager;
    try {
  @Mock
    ProtocolNegotiationEvent event = InternalProtocolNegotiationEvent.getDefault();

            XdsServerTestHelper.RAW_BOOTSTRAP, FilterRegistry.newRegistry());
            selectorManager, new FakeXdsClientPoolFactory(xdsClient),
          start.set(xdsServerWrapper.start());
          return remoteAddress;
    });

 * Copyright 2020 The gRPC Authors
import java.net.InetAddress;
    start.get(START_WAIT_AFTER_LISTENER_MILLIS, TimeUnit.MILLISECONDS);
    when(tlsContextManager.findOrCreateServerSslContextProvider(eq(tlsContext2)))
    Status status = Status.NOT_FOUND.withDescription("not-found Error");

            Http2Settings initialSettings) {
        ProtocolNegotiationEvent e = (ProtocolNegotiationEvent)evt;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    });
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT3", "VA3");
import static org.mockito.Mockito.never;
    when(tlsContextManager.findOrCreateServerSslContextProvider(eq(tlsContext3)))
 * you may not use this file except in compliance with the License.
  }
import io.netty.channel.ChannelHandlerContext;
    verify(tlsContextManager, times(1)).releaseServerSslContextProvider(eq(sslContextProvider3));
 *
import static org.mockito.Mockito.when;
        try {
    InetAddress ipLocalAddress = InetAddress.getByName("10.1.2.3");
 */
import io.grpc.ServerBuilder;
    sslContextProviderSupplier.updateSslContext(callback, false);
    assertThat(getSslContextProviderSupplier(selectorManager.getSelectorToUpdateSelector()))
    final InetSocketAddress localAddress = new InetSocketAddress(ipLocalAddress, PORT);
              /*channelUnused=*/ null, decoder, encoder, settings);
        }
            new FilterChainMatchingHandler(grpcHandler, manager, mockDelegate);
  }
  public void releaseOldSupplierOnNotFound_verifyClose() throws Exception {
  @Test
    InetAddress ipRemoteAddress = InetAddress.getByName("10.4.5.6");

        try {
  private FilterChainSelectorManager selectorManager = new FilterChainSelectorManager();
            tlsContextManager);
import org.mockito.junit.MockitoRule;
import java.net.InetSocketAddress;
 * limitations under the License.
    pipeline = channel.pipeline();
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(tcpListener);
  private DownstreamTlsContext tlsContext2;
  @Test
      }
import io.grpc.xds.XdsListenerResource.LdsUpdate;
/** Migration test XdsServerWrapper from previous XdsClientWrapperForServerSds. */
    verify(listener, timeout(5000)).onNotServing(any());
    channel = new EmbeddedChannel() {
            "listener1",

          DownstreamTlsContext tlsContextForDefaultFilterChain, TlsContextManager tlsContextManager)
          FilterChainSelector selector) throws Exception {
  private DownstreamTlsContext tlsContext1;
    FilterChainSelectorManager manager = new FilterChainSelectorManager();
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    EnvoyServerProtoData.Listener tcpListener =

import io.grpc.inprocess.InProcessSocketAddress;
        public SocketAddress remoteAddress() {
    verify(tlsContextManager, times(1)).releaseServerSslContextProvider(eq(sslContextProvider1));
        @Override
    assertThat(returnedSupplier.getTlsContext()).isSameInstanceAs(tlsContext1);
      @Override
    SslContextProvider sslContextProvider1 = mock(SslContextProvider.class);
@RunWith(JUnit4.class)
      return "authority";
    pipeline.addLast(filterChainMatchingHandler);
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
  }
    assertThat(xdsClient.ldsResource).isNull();
  public void registerServerWatcher_notifyNotFound() throws Exception {
import io.netty.channel.ChannelInboundHandlerAdapter;
import static org.mockito.Mockito.any;
          start.set(xdsServerWrapper.start());
    FilterChainMatchingHandler filterChainMatchingHandler =
      fail("Start should throw exception");

        public SocketAddress remoteAddress() {
  private ChannelPipeline pipeline;
    SslContextProvider sslContextProvider1 = mock(SslContextProvider.class);
  @Mock
  @Test
            .thenReturn(sslContextProvider1);
    verify(listener, timeout(5000)).onServing();
import io.grpc.xds.internal.security.SslContextProvider;

      DefaultHttp2ConnectionDecoder decoder =
      }
      Http2Settings settings = new Http2Settings();
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(status));
 * distributed under the License is distributed on an "AS IS" BASIS,

import io.grpc.xds.XdsServerBuilder.XdsServingStatusListener;
    InetAddress ipRemoteAddress = InetAddress.getByName("10.4.5.6");
 * See the License for the specific language governing permissions and
      DefaultHttp2ConnectionEncoder encoder =
    SslContextProvider sslContextProvider1 = mock(SslContextProvider.class);
import io.grpc.xds.internal.security.SslContextProviderSupplier;
import static org.mockito.Mockito.mock;

import io.grpc.Server;
          final SocketAddress localAddress, DownstreamTlsContext tlsContext,
  private static final class FakeGrpcHttp2ConnectionHandler extends GrpcHttp2ConnectionHandler {
        }
  public void releaseOldSupplierOnChangedOnShutdown_verifyClose() throws Exception {
    assertThat(returnedSupplier.getTlsContext()).isSameInstanceAs(tlsContext1);
    };
          return remoteAddress;
  }
            "0.0.0.0:7000",
    verify(tlsContextManager, times(1)).releaseServerSslContextProvider(eq(sslContextProvider1));

 * You may obtain a copy of the License at
        }
      }
            Protocol.TCP);
      assertThat(start.isDone()).isFalse();
  @Test
    when(tlsContextManager.findOrCreateServerSslContextProvider(eq(tlsContext1)))
  private ServerBuilder<?> mockBuilder;
import static org.mockito.Mockito.reset;
    verify(tlsContextManager, never()).releaseServerSslContextProvider(eq(sslContextProvider1));
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
    };
import java.util.concurrent.TimeoutException;
import java.util.concurrent.Executors;
            null,
        }
public class XdsClientWrapperForServerSdsTestMisc {
import io.grpc.netty.ProtocolNegotiationEvent;
import io.netty.channel.ChannelPromise;
              new DefaultHttp2ConnectionDecoder(conn, encoder, new DefaultHttp2FrameReader());
    Status status = Status.NOT_FOUND.withDescription("Resource not found: " + ldsWatched);

  private SslContextProviderSupplier getSslContextProviderSupplier(
import io.grpc.internal.TestUtils.NoopChannelLogger;
    when(mockBuilder.build()).thenReturn(mockServer);
    }
import org.junit.Before;
  private InetSocketAddress localAddress;
    InetAddress ipLocalAddress = InetAddress.getByName("10.1.2.3");
        .thenReturn(sslContextProvider1);
}

            tlsContextManager);
    channel.runPendingTasks();
    tlsContext2 =
import static org.mockito.ArgumentMatchers.eq;
      public void run() {
    xdsClient.ldsWatcher.onAmbientError(Status.CANCELLED);
      public void userEventTriggered(ChannelHandlerContext ctx, Object evt) {
    ChannelHandler next = new ChannelInboundHandlerAdapter() {
import org.mockito.Mock;
    InetAddress ipRemoteAddress = InetAddress.getByName("10.4.5.6");
/*
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(status));
    sendListenerUpdate(localAddress, tlsContext1, null,
  private void sendListenerUpdate(
          start.setException(ex);
    verify(listener, timeout(5000)).onServing();
    localAddress = new InetSocketAddress(ipLocalAddress, PORT);
    InetAddress ipLocalAddress = InetAddress.getByName("10.1.2.3");
import io.grpc.netty.GrpcHttp2ConnectionHandler;
import io.grpc.xds.XdsServerTestHelper.FakeXdsClientPoolFactory;
    final SettableFuture<SslContextProviderSupplier> sslSet = SettableFuture.create();
            .thenReturn(sslContextProvider2);
    verify(tlsContextManager, never()).releaseServerSslContextProvider(eq(sslContextProvider1));

    verify(tlsContextManager, times(1)).releaseServerSslContextProvider(eq(sslContextProvider2));
    callUpdateSslContext(returnedSupplier);
    tlsContext1 =
    channel = new EmbeddedChannel() {
    callUpdateSslContext(returnedSupplier);
    final InetSocketAddress remoteAddress = new InetSocketAddress(ipRemoteAddress, 1111);
  }
    localAddress = new InetSocketAddress(ipLocalAddress, PORT);
    };
        .findOrCreateServerSslContextProvider(any(DownstreamTlsContext.class));
  }
    manager.updateSelector(selector);
import org.junit.Test;

    returnedSupplier = getSslContextProviderSupplier(selectorManager.getSelectorToUpdateSelector());

  @Test
                .get(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER));
    final SettableFuture<Server> start = SettableFuture.create();
        @Override
    return sslSet.get();
      @Override
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromValue(listenerUpdate));
            tlsContextManager);
    final InetSocketAddress remoteAddress = new InetSocketAddress(ipRemoteAddress, 1234);
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler;
  public void releaseOldSupplierOnChanged_noCloseDueToLazyLoading() throws Exception {
    sslSet.set(InternalProtocolNegotiationEvent.getAttributes(event)
  private EmbeddedChannel channel;
    pipeline = channel.pipeline();
    tlsContext3 =
  @Test
        getSslContextProviderSupplier(selectorManager.getSelectorToUpdateSelector());
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
      @Override
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:" + PORT);
import io.grpc.netty.InternalProtocolNegotiationEvent;
  private static final int START_WAIT_AFTER_LISTENER_MILLIS = 100;
import io.netty.channel.embedded.EmbeddedChannel;
            Http2ConnectionEncoder encoder,
        }
    });
    reset(tlsContextManager);
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
              new DefaultHttp2ConnectionEncoder(conn, new DefaultHttp2FrameWriter());
      }
import io.grpc.StatusOr;
import org.junit.runners.JUnit4;
    assertThat(returnedSupplier.getTlsContext()).isSameInstanceAs(tlsContext3);
