      @Override
      X509Certificate[] chain = CertificateUtils.getX509Certificates(server1Chain);
    List<String> alpnList = Arrays.asList("managed_mtls", "h2");
        .isInstanceOf(ProtocolNegotiators.PlaintextProtocolNegotiatorServerFactory.class);
        error.set(cause);
        Http2ConnectionEncoder encoder,
        ApplicationProtocolConfig.Protocol.ALPN,
  }
    // the channel is already active.
import io.grpc.InternalChannelz;
      assertThat(sre).hasCauseThat().isInstanceOf(SSLHandshakeException.class);
  @Test
        .keyManager(clientCert, key)
        "authority", elg, noopLogger, Optional.absent(),
    }
  @Test
    serverChannel.close();
    LocalAddress addr = new LocalAddress("local");
    // SslHandler fires userEventTriggered() before channelInactive()

        .sync()
    assertThat(result.callCredentials).isNull();
        ProtocolNegotiators.httpProxy(proxy, null, null, null, ProtocolNegotiators.plaintext());
        .trustManager(trustManagerFactory.getTrustManagers())
    assertThat(gh.attrs.get(Grpc.TRANSPORT_ATTR_SSL_SESSION)).isInstanceOf(SSLSession.class);
    InputStream key = TlsTesting.loadCert("server1.key");
    // normally NettyClientTransport will add WBAEH which kick start the ProtocolNegotiation,
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
        .childHandler(new ChannelHandlerAdapter() {})
        error.set(cause);
        .sync()
              msg == NettyClientHandler.NOOP_MESSAGE, "First message should be NOOP_MESSAGE");

  private static class FakeGrpcHttp2ConnectionHandler extends GrpcHttp2ConnectionHandler {
      // sync should fail if we are in this block.

      latch.countDown();
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
    pipeline.addLast(handler);
        .clientAuth(TlsServerCredentials.ClientAuth.OPTIONAL)
  private final GrpcHttp2ConnectionHandler grpcHandler =
    assertTrue(channel.isOpen());
      write.sync();
          }
          .keyManager(server1Cert, server1Key)
    ClientTransportFactory clientFactory = NettyChannelBuilder
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();
        .channelRead(ArgumentMatchers.<ChannelHandlerContext>any(), objectCaptor.capture());
        .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
    assertThat(result.error).isNull();
        return "managed_mtls";
    } finally {
    if (!completed) {

    assertThat(result.callCredentials).isSameInstanceAs(callCredentials);
  }
    final AtomicReference<Throwable> error = new AtomicReference<>();
  }

    boolean completed = gh.negotiated.await(TIMEOUT_SECONDS, TimeUnit.SECONDS);
            assertTrue(ctx.channel().isActive());
                .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, localAddr)
  private Channel server;
    caCert = TestUtils.loadCert("ca.pem");
    ChannelHandler errorCapture = new ChannelInboundHandlerAdapter() {
    Channel serverChannel = new ServerBootstrap().group(elg).channel(LocalServerChannel.class)
    // If we were using the real grpcHandler, this would have been the HTTP/2 preface
    b = (ByteBuf) objectCaptor.getAllValues().get(1);
    assertNull(grpcHandlerCtx);
    InternalChannelz.Tls tls = expectSuccessfulHandshake(channelCreds, serverCreds);

      public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
  public void fromClient_unknown() {
        .bind(addr);
    assertThat(result.error).contains("FAKE");
        .childHandler(new ChannelInitializer<Channel>() {
  public void setUp() throws Exception {
    try {
      this.securityInfo = securityInfo;
        .keyManager(server1Cert, server1Key)
  @Test

    channelHandlerCtx = pipeline.context(handler);
          new ServerCredentials() {},
        .channel();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    @Override
  @Test
    InputStream key = TlsTesting.loadCert("client.key");
  @Test
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorClientFactory.class);
    pipeline.addLast(handler);

    assertThat(result.error).isNotNull();
import io.grpc.SecurityLevel;
    pipeline.replace(SslHandler.class, null, goodSslHandler);
            InetSocketAddress.createUnresolved("localhost", 80), null, "user", "pass", null));
  public void tls_failsOnNullSslContext() {
 * you may not use this file except in compliance with the License.

        super.handlerAdded(ctx);
        server.getListenSocketAddress(),

    ProtocolNegotiator nego =



    InternalServer server = NettyServerBuilder
import org.junit.runner.RunWith;
    LocalAddress proxy = new LocalAddress("httpProxy_completes");
        .isEqualTo(Status.Code.UNAVAILABLE);
        .applicationProtocolConfig(apn).build();
import io.grpc.ChoiceChannelCredentials;
  @Test
    channelHandlerCtx = pipeline.context(handler);

    channel.eventLoop().submit(NOOP_RUNNABLE).sync();
                .build());
    }
    // Wait for sending initial request to complete

          InsecureServerCredentials.create(),
        ProtocolNegotiators.from(new ChannelCredentials() {
      keyStore.setKeyEntry("key", CertificateUtils.getPrivateKey(server1Key), new char[0], chain);
        .bind(proxy).sync().channel();
        ProtocolNegotiators.from(TlsChannelCredentials.newBuilder().requireFakeFeature().build());
import org.junit.Rule;
          protected void initChannel(Channel ch) throws Exception {
      DefaultHttp2Connection conn = new DefaultHttp2Connection(/*server=*/ false);
        .channel(LocalServerChannel.class)
    TrustManagerFactory trustManagerFactory =
    KeyStore certStore = KeyStore.getInstance(KeyStore.getDefaultType());
    ProtocolNegotiators.FromServerCredentialsResult result =
  }


      @Override
import io.netty.handler.codec.http.HttpServerUpgradeHandler.UpgradeCodec;
    b = (ByteBuf) objectCaptor.getAllValues().get(1);
  }
        .handler(wbaeh)
            super.handlerAdded(ctx);
    assertThat(result.error).isNull();
          InsecureChannelCredentials.create()));
    WriteBufferingAndExceptionHandler wbaeh = new WriteBufferingAndExceptionHandler(ch);
    // This is not part of the ClientTls negotiation, but shows that the negotiation event happens


      for (X509Certificate cert : CertificateUtils.getX509Certificates(ca)) {
    assertThat(result.error).isNull();
        new WaitUntilActiveHandler(new ChannelHandlerAdapter() {
        // do not propagate channelActive().
    assertThat(result.error).isNotNull();
      result = captor.getValue();
    assertThat(result.error).isNull();
import java.util.Collections;
        .childHandler(new ChannelInboundHandlerAdapter())
        .register().sync().channel();
  private InternalChannelz.Tls expectSuccessfulHandshake(
      @Override
    assertEquals(1234, hostPort.port);
  }
    }
        .buildTransportFactory();
        .forAddress("localhost", 0, channelCreds)

            @Override
    }
import static org.mockito.Mockito.verify;
      ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    assertThat(result.negotiator)

      verify(clientTransportListener, timeout(TIMEOUT_SECONDS * 1000)).transportReady();
  }
    ProtocolNegotiators.FromServerCredentialsResult result =
    assertTrue(latch.await(TIMEOUT_SECONDS, TimeUnit.SECONDS));
  @Test

    final String golden = "testData";
    // No h2 protocol was specified, so there should be an error, (normally handled by WBAEH)
    assertTrue("No CONNECT: " + request, request.startsWith("CONNECT specialHost:314 "));
    assertTrue("No custom header: " + request, 
import io.grpc.InsecureChannelCredentials;
    assertThat(result.negotiator).isSameInstanceAs(factory);
                .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, addr)
    try (InputStream ca = TlsTesting.loadCert("ca.pem")) {
      assertTrue("failed to negotiated", write.await(TIMEOUT_SECONDS, TimeUnit.SECONDS));


    server.shutdown();
        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
    serverContext.writeAndFlush(bb("HTTP/1.1 200 OK\r\n\r\n", serverContext.channel())).sync();
    assertThat(error.get()).hasMessageThat().contains("bad");
                .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.NONE)
      logger.setFilter(new Filter() {
          .setAuthority(TestUtils.TEST_SERVER_HOST),
    assertThat(gh.attrs.get(GrpcAttributes.ATTR_SECURITY_LEVEL)).isEqualTo(SecurityLevel.NONE);
      NettyClientHandler.writeBufferingAndRemove(ctx.channel());
    InternalChannelz.Tls tls = expectSuccessfulHandshake(channelCreds, serverCreds);
  }

  public void tlsHandler_userEventTriggeredNonSslEvent() throws Exception {
  @Test



    CallCredentials callCredentials = mock(CallCredentials.class);
    List<String> alpnList = Arrays.asList("managed_mtls", "h2");
    channel.connect(serverChannel.localAddress());
import io.netty.channel.ChannelInboundHandler;
        .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
        .channelRead(ArgumentMatchers.<ChannelHandlerContext>any(), objectCaptor.capture());
      serverSslContext = GrpcSslContexts.forServer(server1Chain, server1Key).build();

      public String applicationProtocol() {
    engine.setUseClientMode(true);
    ArgumentCaptor<Object> objectCaptor = ArgumentCaptor.forClass(Object.class);
import io.grpc.InternalChannelz.Security;
public class ProtocolNegotiatorsTest {
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorClientFactory.class);
  }
import io.netty.channel.ChannelInboundHandlerAdapter;
        .trustManager(caCert)
  }
import java.security.cert.CertificateException;
    ChannelFuture sf = new ServerBootstrap()
        ProtocolNegotiators.from(NettyChannelCredentials.create(factory));
  }
        new HttpServerUpgradeHandler(serverCodec, ucf);

        .channel();
    ChannelHandler ch = nego.newHandler(gh);
  @Test
import io.netty.handler.ssl.SslContext;

        .group(group)
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
    ArgumentCaptor<Object> objectCaptor = ArgumentCaptor.forClass(Object.class);
        new KickStartHandler(nego.newHandler(FakeGrpcHttp2ConnectionHandler.noopHandler()));
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorClientFactory.class);
    // Wait for initialization to complete
  public void httpProxy_nullAddressNpe() {
    pipeline.addLast(handler);
import java.util.Arrays;
    assertFalse(negotiationFuture.isDone());
    };

  public void tlsHandler_userEventTriggeredSslEvent_handshakeFailure() throws Exception {
      throws Exception {
    WriteBufferingAndExceptionHandler clientWbaeh =
    assertThat(e).hasMessageThat().isEqualTo("sslContext");
  @Test
        certStore.setCertificateEntry(cert.getSubjectX500Principal().getName("RFC2253"), cert);
import static org.junit.Assert.assertEquals;
    ProtocolNegotiator.ServerFactory factory = mock(ProtocolNegotiator.ServerFactory.class);
        .build();
    public Attributes transportReady(Attributes attributes) {
    certStore.load(null);

    @Override
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();

      return "foo.test.google.fr";
        proxy, headers, null, null, ProtocolNegotiators.plaintext());

    s.close();
          new ChannelCredentials() {

  }
    }
          }
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
            latch.countDown();
  public void waitUntilActiveHandler_channelActive() throws Exception {
    private Security securityInfo;
    pipeline.fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
  }
    // ProxyHandler is incompatible with EmbeddedChannel because when channelRegistered() is called
    channel.connect(host).sync();

    ProtocolNegotiators.FromChannelCredentialsResult result =
        .group(group)

      this.next = checkNotNull(next, "next");
    ProtocolNegotiator.ClientFactory factory = mock(ProtocolNegotiator.ClientFactory.class);
    // Wait for initialization to complete
    };
        .bind(addr)
      public String applicationProtocol() {
import java.net.SocketAddress;
    assertThat(result.callCredentials).isNull();
    pipeline.addLast(handler);
    ProtocolNegotiators.FromServerCredentialsResult result =

import org.mockito.ArgumentMatchers;
        mock(ChannelLogger.class));
        .channel(LocalServerChannel.class)
import io.grpc.netty.ProtocolNegotiators.HostPort;
          .requireFakeFeature()
    }
        .channel();
      }
    assertEquals(1, latch.getCount());
      ProtocolNegotiators.logSslEngineDetails(

        return "managed_mtls";
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();

    objectCaptor = ArgumentCaptor.forClass(Object.class);

  @Test

    InputStream serverCert = TlsTesting.loadCert("server1.pem");
          .transportShutdown(captor.capture(), any(DisconnectError.class));
    keyStore.load(null);
import org.junit.runners.JUnit4;


    assertThat(result.negotiator).isNull();
    assertThat(result.callCredentials).isNull();
    ChannelHandlerContext serverContext = contextCaptor.getValue();
    TrustManagerFactory trustManagerFactory =

        ProtocolNegotiators.from(InsecureServerCredentials.create());
    pipeline.addLast(new WriteBufferingAndExceptionHandler(handler));
    write.sync();
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
import io.netty.handler.codec.http2.Http2ServerUpgradeCodec;
    serverChannel.close();
        .channel(LocalChannel.class)
    assertNotNull(ProtocolNegotiators.httpProxy(
      }
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;
    chan = cf.channel();
  @Test
    b.release();
      runnable.run();
  public void plaintextUpgradeNegotiator() throws Exception {
import static org.mockito.Mockito.mock;

  }


  }
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
    assertTrue(
    // Verify custom headers are present in the CONNECT request
          InsecureChannelCredentials.create(),
  @BeforeClass
        request.contains("X-Custom-Header: custom-value"));
  public void fromClient_tls_trustManager()
            latch.countDown();
import io.grpc.testing.TlsTesting;
        .channel(LocalServerChannel.class)
  @Test
        ctx.pipeline().remove(ctx.name());

        serverListener.waitForShutdown(TIMEOUT_SECONDS * 1000, TimeUnit.MILLISECONDS));
        ctx.pipeline().addLast(handler);
import io.grpc.internal.ServerStream;
    final HttpServerUpgradeHandler serverUpgradeHandler =
  @Test
    ChannelFuture sf = new ServerBootstrap()
    sf.sync();
            super.handlerAdded(ctx);
          },
    NullPointerException e = assertThrows(NullPointerException.class,
        .withAttributes(
    @Override
import javax.net.ssl.SSLException;
    @Override

    serverContext.writeAndFlush(bb(response, serverContext.channel())).sync();
        .build();
    channelHandlerCtx = pipeline.context(handler);
    }
import java.security.cert.X509Certificate;
        .keyManager(server1Cert, server1Key)
        return "h2";
      @Override
import io.netty.channel.ChannelDuplexHandler;
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);

import java.util.logging.LogRecord;
    ChannelHandler next = new ChannelInboundHandlerAdapter() {
import io.grpc.ServerCredentials;
    };
  }

    } finally {
    serverContext.writeAndFlush(bb("HTTP/1.1 200 OK\r\n\r\n", serverContext.channel())).sync();
        .register();

      });


      @Override
        () -> ProtocolNegotiators.httpProxy(null, null, "user", "pass", 
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
  }
              throw new UnsupportedOperationException();
    Channel s = new ServerBootstrap()
import io.netty.buffer.ByteBuf;
    };
      }
        ApplicationProtocolConfig.Protocol.ALPN,
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
            assertTrue(ctx.channel().isActive());
import static org.junit.Assert.assertNotNull;
    serverChannel.close();

    assertThat(((ClientTlsProtocolNegotiator) result.negotiator.newNegotiator())
    Channel serverChannel = new ServerBootstrap().group(elg).channel(LocalServerChannel.class)
      return latch.await(timeout, unit);
    assertNull(grpcHandlerCtx);
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()
    Mockito.verify(mockHandler)
import javax.net.ssl.SSLSession;
        .isInstanceOf(ProtocolNegotiators.PlaintextProtocolNegotiatorClientFactory.class);
      ChannelCredentials channelCreds, ServerCredentials serverCreds) throws Exception {
  public void waitUntilActiveHandler_firesNegotiation() throws Exception {
    final AtomicReference<Object> event = new AtomicReference<>();

    public Queue<ServerTransport> transports = new ArrayDeque<>();
    ProtocolNegotiationEvent actual = (ProtocolNegotiationEvent) event.get();
  }
    pipeline.addLast(errorCapture);
    // No h2 protocol was specified, so there should be an error, (normally handled by WBAEH)
    channelHandlerCtx = pipeline.context(handler);
      throws Exception {
  public void clientTlsHandler_closeDuringNegotiation() throws Exception {
        return "badprotocol";
import java.util.ArrayDeque;
    elg.shutdownGracefully();
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();
    // normally NettyClientTransport will add WBAEH which kick start the ProtocolNegotiation,
    assertThat(result.negotiator).isNull();
    // normally NettyClientTransport will add WBAEH which kick start the ProtocolNegotiation,
  @Test
  @Test

    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
    pipeline.addLast(handler);
  }
import io.grpc.internal.ServerListener;
  }

    static FakeGrpcHttp2ConnectionHandler noopHandler() {
 *
  }

import io.netty.handler.ssl.SslHandler;

    private final CountDownLatch negotiated = new CountDownLatch(1);
        @Override
    ProtocolNegotiators.FromChannelCredentialsResult result =
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()

    // the channel is already active.
    result = ProtocolNegotiators.from(ChoiceServerCredentials.create(
    FakeGrpcHttp2ConnectionHandler(ChannelPromise channelUnused,
    ApplicationProtocolConfig apn = new ApplicationProtocolConfig(
    pipeline.replace(SslHandler.class, null, goodSslHandler);

 *

  public void tls_hostAndPort() {
        ctx.close();
  }
          return false;
    DefaultEventLoopGroup elg = new DefaultEventLoopGroup(1);
    pipeline.fireUserEventTriggered(sslEvent);

    @Override public void run() {}
  private static class MockServerTransportListener implements ServerTransportListener {
        .build();
  public void fromClient_choice_unknown() {

    if (chan != null) {
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
    Channel c = new Bootstrap()

      return new FakeGrpcHttp2ConnectionHandler(
        .build();
        ProtocolNegotiators.from(TlsChannelCredentials.newBuilder()
    client.shutdownNow(Status.UNAVAILABLE.withDescription("trash it"));
    SslHandler goodSslHandler = new SslHandler(engine, false) {

    Mockito.verify(mockHandler).channelActive(contextCaptor.capture());
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
    assertThat(result.error).isNull();
        .bind(proxy).sync().channel();
    pipeline.fireChannelInactive();
    @Override

import javax.net.ssl.SSLEngine;
    SslHandler badSslHandler = new SslHandler(engine, false) {
import java.util.logging.Level;
import io.grpc.Status;

      checkNotNull(ctx, "handleProtocolNegotiationCompleted cannot be called before handlerAdded");
      assertThat(stats.security.tls).isNotNull();
    pipeline.fireUserEventTriggered(nonSslEvent);
 * Copyright 2015 The gRPC Authors
    pipeline.addLast(errorCapture);
    };

import org.junit.rules.Timeout;
    b.release();
    String request = b.toString(UTF_8);
    };
    Mockito.verify(mockHandler)
  public void fromClient_insecure() {
        .register().sync().channel();
import java.util.List;
    SslHandler goodSslHandler = new SslHandler(engine, false) {
    final String golden = "isThisThingOn?";
    ManagedClientTransport.Listener clientTransportListener =
    // invalid.
    trustManagerFactory.init(certStore);
    ProtocolNegotiators.FromChannelCredentialsResult result =
    ManagedClientTransport client = clientFactory.newClientTransport(
          checkState(
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorServerFactory.class);

import static org.mockito.Mockito.timeout;
    ByteBuf request = (ByteBuf) objectCaptor.getValue();
        new WaitUntilActiveHandler(new ChannelHandlerAdapter() {
    }
        boolean noop,
    ClientTlsHandler handler = new ClientTlsHandler(grpcHandler, sslContext,
    SocketAddress host = InetSocketAddress.createUnresolved("specialHost", 314);
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
          @Override
        mock(ManagedClientTransport.Listener.class);
        ProtocolNegotiators.from(TlsChannelCredentials.create());
        "authority", elg, noopLogger, Optional.absent(),
    ArgumentCaptor<ChannelHandlerContext> contextCaptor =
    pipeline.fireUserEventTriggered(sslEvent);
      return attributes;
    if (sre.getCause() instanceof SSLHandshakeException) {
      this.noop = noop;
        error.set(cause);
    pipeline.replace(SslHandler.class, null, goodSslHandler);
    assertThat(result.negotiator)
import io.netty.channel.Channel;
    Status status = expectFailedHandshake(channelCreds, serverCreds);
        new KickStartHandler(nego.newHandler(FakeGrpcHttp2ConnectionHandler.noopHandler()));
      @Override
    assertThat(((X509Certificate) tls.remoteCert).getSubjectX500Principal().getName())
import javax.net.ssl.SSLContext;
      ctx.pipeline().addBefore(ctx.name(), null, new ChannelOutboundHandlerAdapter() {
        return "badprotocol";
      @Override
        .channel(LocalServerChannel.class)
  @Test

import static org.junit.Assert.assertTrue;
            }
    LocalAddress addr = new LocalAddress("plaintextUpgradeNegotiator");
import org.mockito.ArgumentCaptor;
        request.contains("Proxy-Authorization: Bearer token123"));
  @Test
  @Test

    negotiationFuture.sync();
    }
import javax.net.ssl.SSLHandshakeException;
    @Override
    verify(clientTransportListener, timeout(TIMEOUT_SECONDS * 1000)).transportTerminated();
        .connect(addr)

    assertThat(result.callCredentials).isNull();
    // mocking the behavior using KickStartHandler.
  }
        .trustManager(caCert)
import io.netty.channel.ChannelPromise;

      negotiated.countDown();
  }
        .channel();
      public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
    Channel c = new Bootstrap()
    channelHandlerCtx = pipeline.context(handler);
      logger.setFilter(oldFilter);
  }
      }
import io.grpc.internal.TestUtils.NoopChannelLogger;
    assertNotNull(grpcHandlerCtx);
        new WriteBufferingAndExceptionHandler(pn.newHandler(gh));
        .applicationProtocolConfig(apn).build();
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()

    // mocking the behavior using KickStartHandler.
    assertThat(result.negotiator)
    assertTrue(pipeline.first() instanceof SslHandler);
    boolean completed = gh.negotiated.await(TIMEOUT_SECONDS, TimeUnit.SECONDS);
            Attributes.newBuilder()


        return new Http2ServerUpgradeCodec(FakeGrpcHttp2ConnectionHandler.newHandler());

        .group(group)
  }
        .buildTransportServers(Collections.<ServerStreamTracer.Factory>emptyList());
  public void httpProxy_completes() throws Exception {
    group.shutdownGracefully();
    InputStream clientCert = TlsTesting.loadCert("client.pem");
  public void fromServer_unsupportedTls() throws Exception {
    KeyManagerFactory keyManagerFactory =

      // Add a temp handler that verifies first message is a NOOP_MESSAGE
    ProtocolNegotiators.FromChannelCredentialsResult result =
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
    assertThat(((ClientTlsProtocolNegotiator) result.negotiator.newNegotiator())
  private static void callMeMaybe(Runnable runnable) {
        .hasX509ExtendedTrustManager()).isTrue();
    assertThat(result.callCredentials).isNull();
            @Override
        public boolean isLoggable(LogRecord record) {
    ChannelFuture write = c.writeAndFlush(NettyClientHandler.NOOP_MESSAGE);
      server.close();
      ChannelCredentials channelCreds, ServerCredentials serverCreds, boolean expectSuccess)

import static org.mockito.ArgumentMatchers.any;
        () -> ProtocolNegotiators.httpProxy(
        .keyManager(server1Cert, server1Key)
    HostPort hostPort = ProtocolNegotiators.parseAuthority("bad_host:1234");
      ChannelCredentials channelCreds, ServerCredentials serverCreds) throws Exception {
        return "h2";
        .trustManager(caCert)
        .isInstanceOf(ProtocolNegotiators.PlaintextProtocolNegotiatorClientFactory.class);
    private static FakeGrpcHttp2ConnectionHandler newHandler(boolean noop) {
        ProtocolNegotiators.from(new ServerCredentials() {});
    assertThat(result.negotiator)
    pipeline.fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
          .build());
import javax.net.ssl.TrustManagerFactory;
    }
    private ChannelHandlerContext ctx;
            }
  @Test
  public void tlsHandler_userEventTriggeredSslEvent_supportedProtocolH2() throws Exception {
    // because of netty/netty#11604 we need to check for both TLSv1.2 and v1.3 behaviors

        .sync()
    private Attributes attrs;
    pipeline.replace(SslHandler.class, null, goodSslHandler);
import io.netty.channel.ChannelHandlerContext;
  private static final int TIMEOUT_SECONDS = 60;

import io.grpc.InsecureServerCredentials;
    assertThat(((ClientTlsProtocolNegotiator) result.negotiator.newNegotiator())
    public boolean waitForShutdown(long timeout, TimeUnit unit) throws InterruptedException {
      DefaultHttp2ConnectionDecoder decoder =
    pipeline.replace(SslHandler.class, null, badSslHandler);
    server = sf.channel();

      assertThat(sre).hasCauseThat().hasMessageThat().contains("CERTIFICATE_REQUIRED");

  private static final Runnable NOOP_RUNNABLE = new Runnable() {
  public void fromClient_choice() {
    HostPort hostPort = ProtocolNegotiators.parseAuthority("authority:1234");
  }
        getClientTlsProtocolNegotiator(), null);
  public void waitUntilActiveHandler_handlerAdded() throws Exception {
  @Test
    LocalAddress addr = new LocalAddress("local");
        .clientAuth(TlsServerCredentials.ClientAuth.OPTIONAL)
    }
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorClientFactory.class);
      ctx.pipeline().replace(ctx.name(), null, next);
    return (InternalChannelz.Tls) expectHandshake(channelCreds, serverCreds, true);
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
    KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
import java.util.Queue;
  public void tls_host() {
  @Test
import io.netty.buffer.ByteBufUtil;
            .trustManager(TlsTesting.loadCert("ca.pem")).build());
  @Test
    assertEquals(-1, hostPort.port);
  @Test
      throws Exception {
          @Override
            .newHandler(FakeGrpcHttp2ConnectionHandler.noopHandler());
          },


    EventLoopGroup elg = new DefaultEventLoopGroup(1);
        ApplicationProtocolConfig.SelectorFailureBehavior.NO_ADVERTISE,

  }
    };
    assertThat(result.negotiator).isNull();
        .channel(LocalChannel.class)
  @Test
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
      // Client cert verification is after handshake in TLSv1.3
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorClientFactory.class);
    pipeline.fireUserEventTriggered(sslEvent);
    ChannelHandler handler =

  }
    pipeline.addLast(handler);
    headers.put("Proxy-Authorization", "Bearer token123");
      }
    Mockito.verify(mockHandler)
  public void clientTlsHandler_userEventTriggeredSslEvent_supportedProtocolH2() throws Exception {
    Channel serverChannel = new ServerBootstrap()
    }
    ChannelHandler errorCapture = new ChannelInboundHandlerAdapter() {
import io.grpc.internal.ServerTransportListener;
    channel.close().sync();
    assertNull(grpcHandlerCtx);
  public void from_tls_clientAuthNone_noClientCert() throws Exception {
    DefaultEventLoopGroup elg = new DefaultEventLoopGroup(1);
import io.grpc.StatusException;
        .build();
    assertNull(grpcHandlerCtx);
  public void httpProxy_customHeaders() throws Exception {

        .contains("CN=*.test.google.com");
import io.grpc.ChannelLogger;

  private SslContext sslContext;
    pipeline.addLast(handler);
    FakeGrpcHttp2ConnectionHandler gh = FakeGrpcHttp2ConnectionHandler.newHandler();
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
  }
    LocalAddress proxy = new LocalAddress("httpProxy_500");
  @Test
    c.connect(addr).sync();

  public void from_tls_clientAuthRequire_noClientCert() throws Exception {
import io.grpc.internal.InternalServer;

  private static class MockServerListener implements ServerListener {
    serverChannel.close();
    assertThat(pendingWrite.cause()).isInstanceOf(StatusRuntimeException.class);
  private Object expectHandshake(
      super(channelUnused, decoder, encoder, initialSettings, negotiationLogger);
    try (InputStream ca = TlsTesting.loadCert("ca.pem")) {
    assertThat(result.callCredentials).isNull();
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
    ProtocolNegotiators.FromChannelCredentialsResult result =
    assertThat(gh.securityInfo.tls).isNotNull();
import java.security.KeyStoreException;

    ProtocolNegotiators.FromChannelCredentialsResult result =
  public void tlsHandler_failsOnNullEngine() {
        .sync()
    assertThat(tls.remoteCert).isNull();
      assertThat(sre).hasCauseThat().hasMessageThat().contains("SSLV3_ALERT_HANDSHAKE_FAILURE");
    assertThat(((X509Certificate) tls.remoteCert).getSubjectX500Principal().getName())
        .trustManager(caCert)
    assertThat(result.callCredentials).isNull();
    // in the right order.
  }
      Http2Settings settings = new Http2Settings();
      public void userEventTriggered(ChannelHandlerContext ctx, Object evt) {
    assertNotNull(grpcHandlerCtx);
    public KickStartHandler(ChannelHandler next) {
@RunWith(JUnit4.class)
  @Test
    };
    assertThat(result.negotiator)
  }
    pipeline.fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
      public String applicationProtocol() {
            throw new UnsupportedOperationException();
        .handler(clientWbaeh)
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
/*
          }));
import org.junit.Test;
  }
        .register().sync().channel();
import io.netty.handler.codec.http2.DefaultHttp2Connection;
  }
      for (X509Certificate cert : CertificateUtils.getX509Certificates(ca)) {
    assertThat(event.get()).isInstanceOf(ProtocolNegotiationEvent.class);
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;

      public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        .register();
    ChannelHandler sh =
  public void fromClient_unsupportedTls() {
    InputStream key = TlsTesting.loadCert("server1.key");
    ChannelHandlerContext serverContext = contextCaptor.getValue();
import io.netty.handler.ssl.ApplicationProtocolConfig;
    Channel channel = new Bootstrap().group(elg).channel(LocalChannel.class).handler(handler)
    pipeline.addLast(handler);
    ChannelFuture negotiationFuture = channel.writeAndFlush(bb(golden, channel));
        .handler(handler)
    Channel channel = new Bootstrap().group(elg).channel(LocalChannel.class).handler(handler)
  }
  @Test
    public void transportTerminated() {}

          public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
    ProtocolNegotiators.FromServerCredentialsResult result =
  }
    certStore.load(null);
    // Wait for sending initial request to complete
            public ChannelCredentials withoutBearerTokens() {

    public void serverShutdown() {
    assertThat(result.negotiator)
    pipeline.replace(SslHandler.class, null, goodSslHandler);
      @Override
  @Test
import static org.junit.Assert.assertFalse;
        .channel(LocalChannel.class).group(group)
  private static File server1Cert;

import io.grpc.ChoiceServerCredentials;
    }

        ProtocolNegotiators.from(ChoiceServerCredentials.create(

          new DefaultHttp2ConnectionEncoder(conn, new DefaultHttp2FrameWriter());
    channel.connect(host).sync();
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
  @Test
        ProtocolNegotiators.from(NettyServerCredentials.create(factory));
    public String getAuthority() {
      if (noop) {

        ArgumentCaptor.forClass(ChannelHandlerContext.class);
        new ClientTransportFactory.ClientTransportOptions()
    String response = "HTTP/1.1 500 OMG\r\nContent-Length: 4\r\n\r\noops";
import javax.net.ssl.KeyManagerFactory;
  public void from_tls_clientAuthOptional_clientCert() throws Exception {
    public void streamCreated(ServerStream stream, String method, Metadata headers) {}
    assertThat(error.get()).hasMessageThat().contains("Unable to find compatible protocol");
    SslHandler badSslHandler = new SslHandler(engine, false) {

    Map<String, String> headers = new java.util.HashMap<>();
  public void from_tls_managers() throws Exception {
    // A non ssl event should not cause the grpcHandler to be in the pipeline yet.
import java.security.KeyStore;
          }
    assertTrue("No CONNECT: " + request, request.startsWith("CONNECT example.com:443 "));
      }
  @Test
      } else {
    server = sf.channel();
    ChannelHandler errorCapture = new ChannelInboundHandlerAdapter() {
    }
import java.util.logging.Filter;
    assertTrue("No proxy authorization: " + request,
    ArgumentCaptor<ChannelHandlerContext> contextCaptor =
        .contains("CN=*.test.google.com");
        .group(elg)
    ProtocolNegotiator nego = ProtocolNegotiators.plaintextUpgrade();
    static FakeGrpcHttp2ConnectionHandler newHandler() {
    ProtocolNegotiator nego =
      this.attrs = attrs;
        ApplicationProtocolConfig.SelectorFailureBehavior.NO_ADVERTISE,
import org.junit.rules.DisableOnDebug;
    assertEquals(Status.Code.UNAVAILABLE, status.getCode());
  @Test
    assertEquals(golden, preface);
    pn.close();
  private static ByteBuf bb(String s, Channel c) {
          ctx.pipeline().remove(this);
    assertThat(gh.securityInfo).isNull();

        ProtocolNegotiators.from(ChoiceChannelCredentials.create(
    assertEquals(golden, preface);
        .childHandler(mockHandler)

  @Test
    pipeline.addLast(errorCapture);
      throw new AssertionError("neither wrote nor negotiated");
    final HttpServerCodec serverCodec = new HttpServerCodec();

  }
    assertEquals(-1, hostPort.port);
         InputStream server1Key = TlsTesting.loadCert("server1.key")) {
import io.netty.handler.codec.http.HttpServerUpgradeHandler;
            throws Exception {
              throw new UnsupportedOperationException();
    ByteBuf b = (ByteBuf) objectCaptor.getValue();

        ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT,
  @Test
  public void tearDown() {
  }
    SocketAddress localAddr = c.localAddress();
    DefaultEventLoopGroup elg = new DefaultEventLoopGroup(1);

    ApplicationProtocolConfig apn = new ApplicationProtocolConfig(
    };
import org.junit.Before;
    pipeline.fireUserEventTriggered(sslEvent);
    WaitUntilActiveHandler handler =
    Channel serverChannel = new ServerBootstrap().group(elg).channel(LocalServerChannel.class)
    chan = cf.channel();
import io.netty.handler.ssl.SslHandshakeCompletionEvent;
      ctx.pipeline().fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
    Mockito.verify(mockHandler, times(2))
    assertThat(gh.attrs.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR)).isEqualTo(addr);

  private static ChannelLogger noopLogger = new NoopChannelLogger();

    channelHandlerCtx = pipeline.context(handler);
  @Test
            ch.pipeline().addLast(serverCodec, serverUpgradeHandler);
        ProtocolNegotiators.from(InsecureChannelCredentials.create());
        alpnList);
    if (!completed) {
  }
import java.io.InputStream;
  }
    assertFalse(negotiationFuture.isDone());
import io.grpc.internal.GrpcAttributes;

    Object result;
import static java.nio.charset.StandardCharsets.UTF_8;
    ChannelHandler handler =

    assertThat(result.error).isNull();
    assertThat(result.error).isNull();
      @Override

    ChannelFuture cf = new Bootstrap()
          TlsChannelCredentials.create()));
        .forPort(0, serverCreds)
 * Licensed under the Apache License, Version 2.0 (the "License");
    pipeline.fireUserEventTriggered(sslEvent);
import io.grpc.netty.ProtocolNegotiators.WaitUntilActiveHandler;
        .sync()
    }
    ChannelFuture pendingWrite = channel.writeAndFlush(NettyClientHandler.NOOP_MESSAGE);
        getClientTlsProtocolNegotiator(), null);
    if (server != null) {
          InsecureChannelCredentials.create(), callCredentials));
    assertTrue("No trailing newline: " + request, request.endsWith("\r\n\r\n"));
    };

    keyManagerFactory.init(keyStore, new char[0]);
  public void fromServer_choice() throws Exception {



      public UpgradeCodec newUpgradeCodec(CharSequence protocol) {
  @Test
        .childHandler(mockHandler)
    Object nonSslEvent = new Object();
import io.grpc.ServerStreamTracer;
            .trustManager(trustManagerFactory.getTrustManagers()).build());
    ChannelHandler errorCapture = new ChannelInboundHandlerAdapter() {
          new ServerCredentials() {}));
        .trustManager(caCert)
  @Test
    Logger logger = Logger.getLogger(ProtocolNegotiators.class.getName());

    b.release();
    ChannelHandler handler =
    assertThat(actual).isEqualTo(expectedEvent);
      }
  @Rule public final TestRule globalTimeout = new DisableOnDebug(Timeout.seconds(TIMEOUT_SECONDS));

    final String golden = "isThisThingOn?";
    final CountDownLatch latch = new CountDownLatch(1);
 * See the License for the specific language governing permissions and
      @Override
    ChannelFuture write = channel.writeAndFlush(NettyClientHandler.NOOP_MESSAGE);
    objectCaptor = ArgumentCaptor.forClass(Object.class);
  @Test
  }
    private final boolean noop;
    sslContext = GrpcSslContexts.forServer(serverCert, key).build();
    try (InputStream ca = TlsTesting.loadCert("ca.pem")) {
    public void handleProtocolNegotiationCompleted(Attributes attrs, Security securityInfo) {
    assertThat(result.callCredentials).isNull();
    assertThat(gh.attrs.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR)).isEqualTo(addr);
    return ByteBufUtil.writeUtf8(c.alloc(), s);
import java.security.NoSuchAlgorithmException;
        alpnList);
        .channelRead(any(ChannelHandlerContext.class), objectCaptor.capture());
        .channel(LocalChannel.class)
  }
  }
import static com.google.common.base.Preconditions.checkState;
  public void tlsHandler_handlerAddedAddsSslHandler() throws Exception {
import org.junit.After;
    return (Status) expectHandshake(channelCreds, serverCreds, false);
      channel.close();
import io.grpc.internal.DisconnectError;

    channel.close();
    // Wait for initialization to complete
      }
        Http2Settings initialSettings,
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
    SslContext serverSslContext;

    ClientTlsHandler handler = new ClientTlsHandler(grpcHandler, sslContext,
    assertThat(result.negotiator).isSameInstanceAs(factory);
      assertTrue("failed to negotiated", write.await(TIMEOUT_SECONDS, TimeUnit.SECONDS));
    // the channel is already active.
          TlsChannelCredentials.create(), callCredentials));
    assertThat(result.negotiator).isNull();
    } else {
          }
}
      assertThrows(ProxyConnectException.class, negotiationFuture::sync);
import io.grpc.internal.ManagedClientTransport;
import io.netty.channel.local.LocalServerChannel;
  }
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();
    InputStream key = TlsTesting.loadCert("server1.key");
        .register()
    }
import io.netty.bootstrap.Bootstrap;
            public ChannelCredentials withoutBearerTokens() {
    pipeline.fireUserEventTriggered(sslEvent);

    ChannelHandler lateAddingHandler = new ChannelInboundHandlerAdapter() {
    trustManagerFactory.init(certStore);
    @Override

    ChannelInboundHandler mockHandler = mock(ChannelInboundHandler.class);
  public void from_tls_clientAuthOptional_noClientCert() throws Exception {
    result = ProtocolNegotiators.from(ChoiceChannelCredentials.create(

        alpnList);
        public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise)
      this.ctx = ctx;

    assertThat(result.negotiator).isNull();

        "authority", null, noopLogger, Optional.absent(),

 */
        .group(group)
  public void fromClient_composite() {
    ProtocolNegotiators.FromServerCredentialsResult result =
        .group(group)
      @Override
import static org.junit.Assert.assertNull;
        .build();
  }
  };
        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
    ClientTlsHandler handler = new ClientTlsHandler(grpcHandler, sslContext,
    callMeMaybe(client.start(clientTransportListener));
        TlsTesting.loadCert("ca.pem")).build(),
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
        .channelRead(ArgumentMatchers.<ChannelHandlerContext>any(), objectCaptor.capture());
    public ServerTransportListener transportCreated(ServerTransport transport) {
import io.netty.handler.codec.http.HttpServerUpgradeHandler.UpgradeCodecFactory;
        ChannelLogger negotiationLogger) {
import static com.google.common.truth.Truth.assertThat;
  public void serverTlsHandler_userEventTriggeredSslEvent_supportedProtocolCustom()


  @Test
    channelHandlerCtx = pipeline.context(handler);

    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
        .keyManager(server1Cert, server1Key)
        .keyManager(server1Cert, server1Key)

        .trustManager(trustManagerFactory.getTrustManagers())
      // sync should fail if we are in this block.
      }
    MockServerListener serverListener = new MockServerListener();
import io.netty.channel.ChannelHandler;
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
    server.start(serverListener);
        .bind(addr)

    assertTrue(channel.isOpen());
    }
    final WaitUntilActiveHandler handler =
        KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());

        ProtocolNegotiators.from(CompositeChannelCredentials.create(
            ProtocolNegotiators.plaintext()));
    assertThrows(NullPointerException.class,
    pipeline.replace(SslHandler.class, null, badSslHandler);
        .channel();
        .trustManager(caCert)
        () -> ProtocolNegotiators.tls(null, null));
        }, noopLogger);
        .handler(lateAddingHandler)
  @Test
            @Override
        .bind(proxy).sync().channel();
      }
    // Wait for sending initial request to complete
  public void from_tls_clientAuthRequire_clientCert() throws Exception {
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()
  public void clientTlsHandler_userEventTriggeredSslEvent_unsupportedProtocol() throws Exception {
  }
  @Test
      super.handleProtocolNegotiationCompleted(attrs, securityInfo);
        .isInstanceOf(ProtocolNegotiators.TlsProtocolNegotiatorServerFactory.class);


import io.netty.channel.DefaultEventLoop;
    Mockito.verify(mockHandler).channelActive(contextCaptor.capture());
    }
  }
        .register()
import org.junit.BeforeClass;
    HostPort hostPort = ProtocolNegotiators.parseAuthority("[::1]");
    }
        error.set(cause);
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
        .build();

  public void engineLog() {
  @Test

    assertThat(result.error).isNull();
import io.grpc.StatusRuntimeException;
    ArgumentCaptor<Object> objectCaptor = ArgumentCaptor.forClass(Object.class);
      clientSslContext = GrpcSslContexts.forClient().trustManager(ca).build();
        .isEqualTo("CN=*.test.google.com,O=Example\\, Co.,L=Chicago,ST=Illinois,C=US");
    assertNull(grpcHandlerCtx);

    chan.pipeline().fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
    }
    assertThat(result.error).isNull();
    assertThat(result.error).isNotNull();
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()
        null, Optional.absent(), null, "");
    assertEquals(1, latch.getCount());
    assertNotNull(grpcHandlerCtx);

      chan.close();
  public void fromServer_tls() throws Exception {
        .childHandler(serverWbaeh)
  private ClientTlsProtocolNegotiator getClientTlsProtocolNegotiator() throws SSLException {
    server1Key = TestUtils.loadCert("server1.key");
    Mockito.verify(mockHandler, times(2))
  public void fromClient_netty() {
    assertThat(result.negotiator).isNull();
import io.grpc.netty.ProtocolNegotiators.ServerTlsHandler;
    assertTrue(latch.await(TIMEOUT_SECONDS, TimeUnit.SECONDS));
 *
        event.set(evt);
      write.sync();
    assertEquals("[::1]", hostPort.host);

  @Test

        .trustManager(caCert)
        ProtocolNegotiators.plaintext()));
import java.io.File;
    assertThrows(NullPointerException.class,
    ProtocolNegotiators.FromChannelCredentialsResult result =
    assertThat(result.error).isNull();
    };
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
    FakeGrpcHttp2ConnectionHandler gh = FakeGrpcHttp2ConnectionHandler.newHandler();
import io.grpc.Grpc;
    channel.connect(host).sync();
    pipeline.addLast(handler);

    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
            }
    assertThat(result.negotiator)
    channel.eventLoop().submit(NOOP_RUNNABLE).sync();
import io.netty.channel.ChannelInitializer;
  @Test
    ChannelHandlerContext serverContext = contextCaptor.getValue();
  private static File caCert;
import io.netty.channel.ChannelFuture;
      }
    assertThat(result.error).isNull();
    WriteBufferingAndExceptionHandler serverWbaeh = new WriteBufferingAndExceptionHandler(sh);
  public void fromServer_netty() {
        .isInstanceOf(ProtocolNegotiators.PlaintextProtocolNegotiatorServerFactory.class);
  private static final class KickStartHandler extends ChannelDuplexHandler {
    channelHandlerCtx = pipeline.context(handler);
        .hasX509ExtendedTrustManager()).isTrue();
        .build();
      public String applicationProtocol() {

  private Channel chan;
    private final CountDownLatch latch = new CountDownLatch(1);
    pipeline.fireUserEventTriggered(sslEvent);
import io.netty.channel.local.LocalChannel;
    ProtocolNegotiators.FromChannelCredentialsResult result =

 * limitations under the License.
        .trustManager(caCert)
    chan.connect(addr).sync();
    ChannelFuture negotiationFuture = channel.writeAndFlush(bb(golden, channel));

    ServerCredentials serverCreds = TlsServerCredentials.create(server1Cert, server1Key);
    ProtocolNegotiators.FromServerCredentialsResult result = ProtocolNegotiators.from(
          new ServerCredentials() {},
    }
      throws Exception {
    UpgradeCodecFactory ucf = new UpgradeCodecFactory() {
    assertThat(result.callCredentials).isNull();
  public void tls_invalidHost() throws SSLException {
import io.netty.bootstrap.ServerBootstrap;

  @Test
    ChannelHandlerContext grpcHandlerCtx = pipeline.context(grpcHandler);
    return new ClientTlsProtocolNegotiator(GrpcSslContexts.forClient().trustManager(
        });
 *     http://www.apache.org/licenses/LICENSE-2.0
    pipeline.fireUserEventTriggered(sslEvent);
  }
          TlsServerCredentials.create(server1Cert, server1Key),
        .childHandler(mockHandler)
    @Override
    ChannelInboundHandler mockHandler = mock(ChannelInboundHandler.class);
        .keyManager(keyManagerFactory.getKeyManagers())
    assertNull(chan.pipeline().context(WaitUntilActiveHandler.class));
        .sync()
  @Test
        .build();

        getClientTlsProtocolNegotiator(), null);
        TlsServerCredentials.newBuilder()
  public void fromClient_tls_systemDefault() {
import static org.junit.Assert.assertThrows;
    ProtocolNegotiator nego = ProtocolNegotiators.httpProxy(
        .isInstanceOf(ProtocolNegotiators.PlaintextProtocolNegotiatorClientFactory.class);

import io.netty.channel.DefaultEventLoopGroup;
    assertThat(error.get()).hasMessageThat().contains("Unable to find compatible protocol");
  @Test
    ChannelFuture negotiationFuture = channel.writeAndFlush(bb(golden, channel));
    } else {
    ProtocolNegotiators.FromChannelCredentialsResult result =

        .group(group)
    // Bad protocol was specified, so there should be an error, (normally handled by WBAEH)

    try {
      verify(clientTransportListener, timeout(TIMEOUT_SECONDS * 1000))
      }
    ProtocolNegotiationEvent expectedEvent = ProtocolNegotiationEvent.DEFAULT
    assertThat(tls.remoteCert).isNull();
    KeyStore certStore = KeyStore.getInstance(KeyStore.getDefaultType());
    InternalChannelz.Tls tls = expectSuccessfulHandshake(channelCreds, serverCreds);
  public void clientTlsHandler_userEventTriggeredSslEvent_supportedProtocolCustom()
        getClientTlsProtocolNegotiator(), null);

      return new MockServerTransportListener();
      result = stats.security.tls;
      public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
    sslContext = GrpcSslContexts.forServer(serverCert, key)
        return "badproto";
    engine = SSLContext.getDefault().createSSLEngine();
    SocketAddress addr = new LocalAddress("addr");
import io.netty.channel.embedded.EmbeddedChannel;
import com.google.common.base.Optional;
    Mockito.verify(mockHandler).channelActive(contextCaptor.capture());
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
          @Override
        certStore.setCertificateEntry(cert.getSubjectX500Principal().getName("RFC2253"), cert);
    ClientTlsProtocolNegotiator pn = new ClientTlsProtocolNegotiator(clientSslContext,
      transports.add(transport);
        Http2ConnectionDecoder decoder,
    chan.connect(addr).sync();


  }

    }
        ProtocolNegotiators.serverTls(serverSslContext)
    ProtocolNegotiators.FromServerCredentialsResult result =
    final CountDownLatch latch = new CountDownLatch(1);
      return newHandler(true);
        .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
        .build();
    negotiationFuture.sync();
  private ChannelHandlerContext channelHandlerCtx;
  }
        InputStream server1Chain = TlsTesting.loadCert("server1.pem")) {
    SslContext clientSslContext;
    String request = b.toString(UTF_8);
import java.io.IOException;
        InetSocketAddress.createUnresolved("localhost", 80), null, null, null,
    if (expectSuccess) {
      }
    pipeline.addLast(errorCapture);
import io.grpc.internal.ServerTransport;
          @Override
import org.mockito.Mockito;
  public void fromServer_insecure() {
    LocalAddress proxy = new LocalAddress("httpProxy_customHeaders");
  private Status expectFailedHandshake(
        ProtocolNegotiators.from(ChoiceChannelCredentials.create(



    assertThat(Status.fromThrowable(pendingWrite.cause()).getCode())
    InternalChannelz.Tls tls = expectSuccessfulHandshake(channelCreds, serverCreds);

    result = ProtocolNegotiators.from(CompositeChannelCredentials.create(
    clientFactory.close();
          new ChannelCredentials() {


      public String applicationProtocol() {
  private EmbeddedChannel channel = new EmbeddedChannel();
          public ChannelCredentials withoutBearerTokens() {
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
        .keyManager(server1Cert, server1Key)
        ArgumentCaptor.forClass(ChannelHandlerContext.class);
  }
        "authority", elg, noopLogger, Optional.absent(),
      @Override
  }
package io.grpc.netty;
import java.net.InetSocketAddress;
    ClientTlsHandler handler = new ClientTlsHandler(grpcHandler, sslContext,
import static org.mockito.Mockito.times;
    assertThat(gh.attrs.get(GrpcAttributes.ATTR_SECURITY_LEVEL))

    pipeline = channel.pipeline();
        .bind(addr)
      return newHandler(false);
      public String applicationProtocol() {
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
  }
    DefaultEventLoopGroup elg = new DefaultEventLoopGroup(1);
    server1Cert = TestUtils.loadCert("server1.pem");

    channelHandlerCtx = pipeline.context(handler);


import io.netty.handler.codec.http.HttpServerCodec;
    };
      public void channelActive(ChannelHandlerContext ctx) throws Exception {
        .handler(new WaitUntilActiveHandler(next, noopLogger))
    ChannelInboundHandler mockHandler = mock(ChannelInboundHandler.class);
  public void fromServer_choice_unknown() {
          public void handlerAdded(ChannelHandlerContext ctx) throws Exception {

  }
      @Override
    pipeline.addLast(handler);
    assertThat(result.callCredentials).isSameInstanceAs(callCredentials);
  @Test
          TlsServerCredentials.create(server1Cert, server1Key)));
        ApplicationProtocolConfig.SelectorFailureBehavior.NO_ADVERTISE,
import java.util.concurrent.CountDownLatch;

    InternalChannelz.Tls tls = expectSuccessfulHandshake(channelCreds, serverCreds);
        @Override
        ProtocolNegotiators.from(TlsChannelCredentials.newBuilder()
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.util.CertificateUtils;
  private SSLEngine engine;
        .trustManager(caCert)
  }
    // ProxyHandler is incompatible with EmbeddedChannel because when channelRegistered() is called
import java.util.logging.Logger;
    channelHandlerCtx = pipeline.context(handler);

    final AtomicReference<Throwable> error = new AtomicReference<>();
    ChannelHandler handler = new ServerTlsHandler(grpcHandler, sslContext, null);
      assertThat(stats.security).isNotNull();
      DefaultHttp2ConnectionEncoder encoder =
    InputStream serverCert = TlsTesting.loadCert("server1.pem");
    pipeline = channel.pipeline();
    // mocking the behavior using KickStartHandler.
import io.netty.channel.ChannelHandlerAdapter;
    assertThat(gh.securityInfo).isNotNull();
import io.netty.channel.local.LocalAddress;
      public String applicationProtocol() {
    ByteBuf b = (ByteBuf) objectCaptor.getValue();
    assertThat(result.error).isNull();
    assertThat(result.callCredentials).isNull();
          // We still want to the log method to be exercised, just not printed to stderr.
    assertThat(result.error).isNull();
  public void clientTlsHandler_firesNegotiation() throws Exception {
    try (InputStream server1Key = TlsTesting.loadCert("server1.key");
import org.junit.rules.TestRule;

    channel.close();

import io.grpc.CallCredentials;
        ProtocolNegotiators.from(TlsServerCredentials.create(server1Cert, server1Key));
    // Even though it looks like a port, we treat it as part of the authority, since the host is
    };
        .childHandler(new ChannelHandlerAdapter() {})
    request.release();
          new ChannelCredentials() {
        .hasX509ExtendedTrustManager()).isTrue();
    SocketAddress host = InetSocketAddress.createUnresolved("example.com", 443);
  }
  private static File server1Key;
    assertThrows(NullPointerException.class,
  }
    ChannelFuture cf = new Bootstrap()
              throw new UnsupportedOperationException();
    assertThat(result.negotiator)
    ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
        }
        .build();
    SocketAddress host = InetSocketAddress.createUnresolved("specialHost", 314);
        .isEqualTo(SecurityLevel.PRIVACY_AND_INTEGRITY);
        .applicationProtocolConfig(apn).build();
import io.netty.channel.ChannelPipeline;
    assertThat(result.error).isNull();
    sslContext = GrpcSslContexts.forServer(serverCert, key)
        .build();
    b.release();

    InputStream serverCert = TlsTesting.loadCert("server1.pem");
    s.close();

  public void httpProxy_nullUserPassNoException() throws Exception {
        .channel();
    sslContext = GrpcSslContexts.forClient()
  public void httpProxy_nullNegotiatorNpe() {
    try (InputStream server1Chain = TlsTesting.loadCert("server1.pem");
        })
  public void fromServer_unknown() {
    assertThat(result.error).isNotNull();
    ArgumentCaptor<ChannelHandlerContext> contextCaptor =

    String preface = b.toString(UTF_8);
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.grpc.Attributes;
    assertThat(result.error).contains("FAKE");
    assertTrue("No host header: " + request, request.contains("host: specialHost:314"));
import io.grpc.ChannelCredentials;
  public void serverTlsHandler_userEventTriggeredSslEvent_unsupportedProtocolCustom()
        new KickStartHandler(nego.newHandler(FakeGrpcHttp2ConnectionHandler.noopHandler()));
    assertNull(chan.pipeline().context(WaitUntilActiveHandler.class));
    assertTrue("No trailing newline: " + request, request.endsWith("\r\n\r\n"));
    DefaultEventLoopGroup elg = new DefaultEventLoopGroup(1);
    Filter oldFilter = logger.getFilter();
    assertThat(result.negotiator)
        null, Optional.absent(), null, null);
  @Before
        .keyManager(server1Cert, server1Key)

          new DefaultHttp2ConnectionDecoder(conn, encoder, new DefaultHttp2FrameReader());
    Channel s = new ServerBootstrap()
  }
    ApplicationProtocolConfig apn = new ApplicationProtocolConfig(
    pipeline.addLast(handler);
        .trustManager(caCert)

    assertThat(error.get()).hasMessageThat().contains("Unable to find compatible protocol");
  @Test
    Channel channel = new Bootstrap().group(elg).channel(LocalChannel.class).handler(handler)
    return result;
import io.grpc.Metadata;
  public void fromClient_tls_CaCertsInputStream() throws IOException {
    }
    Channel channel = new Bootstrap()
import java.util.Map;
          Level.INFO, channelHandlerCtx, "message", new Exception("bad"));
        () -> ProtocolNegotiators.serverTls(null));

    SocketAddress addr = new LocalAddress("addr");
    }
import io.netty.handler.codec.http2.Http2Settings;
      }
    c.closeFuture().sync();
  @Test
  }
        ProtocolNegotiators.httpProxy(proxy, null, null, null, ProtocolNegotiators.plaintext());
          TlsChannelCredentials.create(),
import io.grpc.netty.ProtocolNegotiators.ClientTlsHandler;
      throws KeyStoreException, CertificateException, IOException, NoSuchAlgorithmException {

        .bind(addr);
 * distributed under the License is distributed on an "AS IS" BASIS,
    private final ChannelHandler next;
import io.grpc.CompositeChannelCredentials;
  @Test
        ctx.pipeline().fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
        }
      });

  }
      FakeGrpcHttp2ConnectionHandler.newHandler();
    String preface = b.toString(UTF_8);
import java.util.concurrent.TimeUnit;
  public void from_tls_clientAuthNone_clientCert() throws Exception {
    assertEquals("bad_host:1234", hostPort.host);
import static com.google.common.base.Preconditions.checkNotNull;


    };
    assertNotNull(grpcHandlerCtx);
    InternalChannelz.Tls tls = expectSuccessfulHandshake(channelCreds, serverCreds);


        .trustManager(caCert)
    Object sslEvent = new SslHandshakeCompletionEvent(new RuntimeException("bad"));
import io.grpc.TlsServerCredentials;
    if (runnable != null) {
    // Use convenience API to better match most user's usage
          /*channelUnused=*/ null, decoder, encoder, settings, noop, noopLogger);

    final AtomicReference<Throwable> error = new AtomicReference<>();
  }

import io.grpc.internal.testing.TestUtils;
          promise.trySuccess();
  }
  @Test

    c.close();
  private ChannelPipeline pipeline = channel.pipeline();
        .group(group)
  public void tlsHandler_userEventTriggeredSslEvent_unsupportedProtocol() throws Exception {
        ApplicationProtocolConfig.Protocol.ALPN,
    headers.put("X-Custom-Header", "custom-value");
        ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT,
        .group(group)
import io.netty.handler.proxy.ProxyConnectException;
    SslHandler goodSslHandler = new SslHandler(engine, false) {
  }
    List<String> alpnList = Arrays.asList("managed_mtls", "h2");
  public void httpProxy_500() throws Exception {
        // Although specified here, address is ignored because we never call build.



    c.pipeline().fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
      InternalChannelz.SocketStats stats = serverListener.transports.poll().getStats().get();
        .channel(LocalChannel.class)
    assertEquals("authority", hostPort.host);

    DefaultEventLoopGroup elg = new DefaultEventLoopGroup(1);
    }
import io.netty.channel.EventLoopGroup;
        ProtocolNegotiators.from(ChoiceServerCredentials.create(
    }
        .channel(LocalServerChannel.class)
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()
          InsecureServerCredentials.create()));
    assertThat(result.negotiator)

import io.grpc.netty.ProtocolNegotiators.ClientTlsProtocolNegotiator;
    assertThat(result.negotiator)
    // No h2 protocol was specified, so there should be an error, (normally handled by WBAEH)
      assertThat(sre).hasCauseThat().hasCauseThat().isInstanceOf(SSLException.class);
    ProtocolNegotiators.FromChannelCredentialsResult result =
  }

        }, noopLogger);
import java.util.concurrent.atomic.AtomicReference;
  private final EventLoopGroup group = new DefaultEventLoop();
      }
        .keyManager(keyManagerFactory.getKeyManagers())
  public static void loadCerts() throws Exception {
import io.grpc.TlsChannelCredentials;
      @Override
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    SslHandler goodSslHandler = new SslHandler(engine, false) {
            public ChannelCredentials withoutBearerTokens() {
        ArgumentCaptor.forClass(ChannelHandlerContext.class);
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
        .keyManager(server1Cert, server1Key)
    Object sslEvent = SslHandshakeCompletionEvent.SUCCESS;
        .build();
    StatusException sre = status.asException();
    }
    SslHandler goodSslHandler = new SslHandler(engine, false) {
    assertThat(result.negotiator)
    pipeline = channel.pipeline();
      }
    sf.sync();
    assertFalse(negotiationFuture.isDone());
    // ProxyHandler is incompatible with EmbeddedChannel because when channelRegistered() is called
    assertThat(tls.remoteCert).isNull();
        .channelRead(ArgumentMatchers.<ChannelHandlerContext>any(), objectCaptor.capture());
      throw new AssertionError("neither wrote nor negotiated");

import io.grpc.internal.ClientTransportFactory;
    assertThat(((X509Certificate) tls.remoteCert).getSubjectX500Principal().getName())
  }
      }
 * You may obtain a copy of the License at

        ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT,
    ServerCredentials serverCreds = TlsServerCredentials.newBuilder()
  @After
