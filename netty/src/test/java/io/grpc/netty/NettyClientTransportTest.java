          TimeUnit.SECONDS.toNanos(10L), TimeUnit.SECONDS.toNanos(1L),
    }
      throws GeneralSecurityException {
      NettyClientHandler.enablePerRpcAuthorityCheck = false;;
      assertThat(tcpUserTimeoutOption).isNotNull();
      new Rpc(transport, new Metadata()).halfClose().waitForResponse();
  }
    private boolean isConnected = false;
  @Test
    // Wait for the response for the stream that was actually created.
    return getRootCause(t.getCause());
        pingResult.setException(cause.asException());
      SettableFuture<Void> connected = SettableFuture.create();
      NettyClientHandler.enablePerRpcAuthorityCheck = false;
  }
      } catch (IOException ex) {

        newTransport(newNegotiator(), DEFAULT_MAX_MESSAGE_SIZE, 1, null, true);
    final ClientStream stream;
      public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
    callMeMaybe(transport.start(clientTransportListener));
    if (!enableKeepAlive) {
  private static class NoopHandler extends ChannelDuplexHandler {
    startServer(maxStreamsPerConnection, maxHeaderListSize, serverListener);

    }
    }
            TransportTracer.getDefaultFactory(),
    for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
          + "failed for authority '[2001:db8:3333:4444:5555:6666:1.2.3.4]:12345'");
      public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise)

          new ReflectiveChannelFactory<>(Utils.DEFAULT_CLIENT_CHANNEL_TYPE), epollGroup);
    @Override public void run() {}
    startServer();
            GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
      // Send a single RPC and wait for the response.
        throw new AssertionError("Could not find expected error", ex);

    // Wait for the RPCs to complete.
    Rpc rpc = new Rpc(transport).halfClose();
import org.junit.runner.RunWith;
 * Licensed under the Apache License, Version 2.0 (the "License");
        // Make sure that the Http2ChannelClosedException got replaced with the real cause of
    }

    private final GrpcHttp2ConnectionHandler grpcHandler;
import org.junit.After;
        // Just echo back the message.
import io.grpc.internal.ServerTransportListener;

      } else {
import java.security.GeneralSecurityException;

    startServer();
    for (int index = 0; index < 2; ++index) {

    @Override
            channelz);
import io.netty.channel.ChannelFactory;
    startServer();
  }
    Metadata responseHeaders = new Metadata();
    // initialize the client and server Executor pool
import io.grpc.ServerStreamTracer;
      this.connected = connected;
    authority = GrpcUtil.authorityFromHostAndPort(address.getHostString(), address.getPort());
        null /* user agent */, true /* keep alive */);
    InputStream serverCert = TlsTesting.loadCert("server1.pem");
        DEFAULT_MAX_MESSAGE_SIZE, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null, false,
    assertTrue("Unexpected: " + s, s.contains("NettyClientTransport"));

    return transport;
    rpc.waitForResponse();
import io.netty.channel.nio.NioEventLoopGroup;
    verify(clientTransportListener, timeout(5000)).transportReady();
      return t;
import io.grpc.internal.ServerStream;
  @Test
        GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null /* user agent */, false /* keep alive */);
import java.net.SocketAddress;
    public EchoServerListener(Metadata responseHeaders) {
    Attributes serverTransportAttrs = serverTransportAttributesList.poll(1, TimeUnit.SECONDS);
    @Override
      NettyClientTransport transport = newTransport(newNegotiator());
        assertThat(sre).hasCauseThat().hasCauseThat().isInstanceOf(SSLException.class);
      epollGroup.shutdownGracefully();
    assertTrue(config instanceof SocketChannelConfig);
  static class FakeClientTransportListener implements ManagedClientTransport.Listener {
    final SettableFuture<Void> closedFuture = SettableFuture.create();

import io.grpc.MethodDescriptor.Marshaller;
            Attributes.EMPTY,
    server.start(serverListener);
  }

        .build();
import io.grpc.StatusException;
  public void huffmanCodingShouldNotBePerformed() throws Exception {

    }
        Throwable t = getRootCause(e);
      if (!(getRootCause(ex) instanceof CantConstructChannelError)) {
        new NettyServer(
  }
            failureStatus.asRuntimeException());
  public void keepAliveEnabled_shouldSetTcpUserTimeout() throws Exception {
    Metadata headers = serverListener.streamListeners.get(0).headers;
import com.google.common.base.Ticker;
    }
      assertThat(status.getDescription()).isEqualTo("Peer hostname verification during rpc "


import org.junit.Before;
import io.netty.buffer.ByteBuf;
    NettyClientTransport transport = newTransport(newNegotiator());
            .setFullMethodName("testService/test")
      } catch (ExecutionException ex) {
    }
    // Verify that the received headers contained the User-Agent.
    try {
import io.netty.channel.EventLoopGroup;
  @Test
        assertThat(sre).hasCauseThat().isInstanceOf(SSLHandshakeException.class);

    }

          return transportAttrs;

        if (msg instanceof ByteBuf) {


    NettyClientHandler.enablePerRpcAuthorityCheck = true;
      StatusException sre = (StatusException) ex.getCause();
import io.grpc.InternalChannelz;
  @Test
    GrpcHttp2ConnectionHandler grpcHandler;
    EchoServerStreamListener(ServerStream stream, Metadata headers) {

        }
      assertSame(failureStatus.getCode(), actual.getCode());
    assertNotNull(rpc.stream.getAttributes().get(Grpc.TRANSPORT_ATTR_SSL_SESSION));
  @Test
    try {
  private static final SslContext SSL_CONTEXT = createSslContext();

   * executor passing in, and without resource leak after closing the negotiator.
      rpc.waitForClose();
    negotiator.close();
      return handler = new NoopHandler(grpcHandler);
      rpcs.add(new Rpc(transport).halfClose());
    DefaultEventLoopGroup group = new DefaultEventLoopGroup(1);
            new SocketPicker(),
  }
    final NoopProtocolNegotiator negotiator = new NoopProtocolNegotiator();
          throws Exception {
    }
            GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
    } catch (ExecutionException ex) {

  public void authorityOverrideInCallOptions_doesntMatchServerPeerHost_newStreamCreationFails()

import java.util.Map;
      long keepAliveTimeNanos = TimeUnit.MILLISECONDS.toNanos(keepAliveTimeMillis);
      assertTrue("Missing exceeds maximum from: " + status.getDescription(),
      NettyClientTransport transport = newTransport(newNegotiator());
  public void getEagAttributes_negotiatorHandler() throws Exception {

              new FakeClientTransportListener(connected);
      Status status = Status.fromThrowable(e);
    }

    }
            DEFAULT_WINDOW_SIZE,
      Status actual = ((StatusException) ex.getCause()).getStatus();
import static io.grpc.internal.GrpcUtil.KEEPALIVE_TIME_NANOS_DISABLED;
    SslContext clientContext = GrpcSslContexts.forClient().trustManager(caCert).build();

          .isWithin(5.0).of((double) keepAliveTimeoutMillis);


  }

 * Tests for {@link NettyClientTransport}.
  }
import io.netty.util.ReferenceCountUtil;
import static org.mockito.Mockito.timeout;


            DEFAULT_WINDOW_SIZE,



            DEFAULT_WINDOW_SIZE,
  private Runnable tooManyPingsRunnable = new Runnable() {
        rpc.waitForClose();
      @Override
    public void log(ChannelLogLevel level, String message) {}
  public void tlsNegotiationServerExecutorShouldSucceed() throws Exception {
import io.netty.channel.Channel;
        TimeUnit.SECONDS.toNanos(10L), TimeUnit.SECONDS.toNanos(1L),
    }
  }

    assertTrue(pingResult.isDone());
import io.grpc.ClientStreamTracer;
    address = TestUtils.testServerAddress((InetSocketAddress) server.getListenSocketAddress());
      @Override


      if (status.isOk()) {
  };
            MAX_CONNECTION_AGE_NANOS_DISABLED,

      // Port number is removed by {@link X509AuthorityVerifier}.
      callMeMaybe(transport.start(fakeClientTransportListener));
import io.grpc.internal.DisconnectError;
            0,
    NettyClientTransport transport = newTransport(newNegotiator(),
      listener.responseFuture.get(10, TimeUnit.SECONDS);
    Rpc rpc = new Rpc(transport).halfClose();
      assertThat(fakeClientTransportListener.isConnected()).isTrue();
    } catch (Exception ex) {
    NettyClientTransport transport = newTransport(new NoopProtocolNegotiator());
  }
    TrackingObjectPoolForTest clientExecutorPool = new TrackingObjectPoolForTest();
      assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
    // Allow the response payloads of up to 1 byte.
    startServer();
    public void halfClosed() {
            tooManyPingsRunnable,
        assertThat(status.getDescription()).isEqualTo("Peer hostname verification during rpc "

  @Test
            keepAliveTimeNano,
  @Test
          TimeoutException {
    assertNull(transport.keepAliveManager());

        fail("Expected exception in starting stream");
                      .trustManager(new FakeTrustManager(x509ExtendedTrustManager)).build());
    Rpc[] rpcs = new Rpc[] { new Rpc(transport), new Rpc(transport), new Rpc(transport) };
        assertFalse(t instanceof StreamBufferingEncoder.Http2ChannelClosedException);
import io.grpc.netty.NettyTestUtil.TrackingObjectPoolForTest;
      new Rpc(transport, new Metadata(), "foo.test.google.fr").waitForResponse();
  }
            address,

  private static class Rpc {
    NoopHandler handler;
import io.netty.channel.socket.nio.NioServerSocketChannel;
    InputStream clientCert = TlsTesting.loadCert("client.pem");
   */

    new Rpc(transport, new Metadata(), "foo.test.google.in").waitForResponse();
    NettyClientTransport transport = newTransport(npn);
  @Test
    }
      return Utils.HTTP;

    }

        @Override
    }
      stream.request(1);
  private final List<NettyClientTransport> transports = new ArrayList<>();
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_NANOS_DISABLED;
    }
      assertThat(transport.channel().config().getOption(ChannelOption.SO_KEEPALIVE))
    } catch (Exception ex) {
    Rpc rpc = new Rpc(transport).halfClose();
    for (X509Certificate cert : certs) {
        .trustManager(caCert)
    verify(clientTransportListener, timeout(5000)).transportReady();
 * distributed under the License is distributed on an "AS IS" BASIS,
        assertThat(((InvocationTargetException) ex.getCause().getCause()).getTargetException())
        }
          .isInstanceOf(CertificateException.class);
  private static final class StringMarshaller implements Marshaller<String> {
import org.junit.Test;
import javax.net.ssl.SSLException;
      return this;
    verify(clientTransportListener, timeout(5000)).transportReady();
      this.grpcHandler = grpcHandler;


          stream.request(1);
            new SocketPicker(),
      rpc.waitForClose();
import io.netty.channel.ChannelHandler;

      stream.halfClose();
    }
      fail("expected to find UTF-8 encoded 'a's in the header");


            false,
      }

    final List<Rpc> rpcs = new ArrayList<>(transports.size());
          DEFAULT_MAX_MESSAGE_SIZE, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, "testUserAgent", true,

      }
            false,
            TestUtils.testServerAddresses(new InetSocketAddress(0)),
  private NettyServer server;
      InputStream key = TlsTesting.loadCert("server1.key");
  }
    public FakeTrustManager(X509TrustManager x509ExtendedTrustManager) {

    @Override
          serverTransportAttributesList.add(transportAttrs);
  private final class EchoServerListener implements ServerListener {
  }
    final List<EchoServerStreamListener> streamListeners =
    verify(clientTransportListener, timeout(5000)).transportReady();
  public void authorityOverrideInCallOptions_portNumberAndIpv6_isStrippedForPeerVerification()
        closedFuture.setException(e);
import io.netty.util.AsciiString;
  @Test
  private void startServer(ServerListener serverListener) throws IOException {
    final SettableFuture<Void> responseFuture = SettableFuture.create();
            Ticker.systemTicker());
  }
  private ProtocolNegotiator newNegotiator() throws IOException, GeneralSecurityException {
/**
import static org.junit.Assert.assertEquals;

      @Override
  private static final String LONG_STRING_OF_A = Strings.repeat("a", 128);
    }
    assertEquals(1, serverListener.streamListeners.size());
            maxHeaderListSize,
        .trustManager(caCert)
      try {
    headers.put(Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER),
  public static class CantConstructChannel extends NioSocketChannel {
import io.grpc.Status.Code;
    }
    eagAttributes = Attributes.newBuilder()
        .clientAuth(ClientAuth.REQUIRE)
            group,

              new FakeClientTransportListener(connected);
    assertNotNull(transport.keepAliveManager());
import javax.net.ssl.TrustManager;

    }
    callMeMaybe(transport.start(clientTransportListener));
    try {
    rpc.waitForResponse();
            new TransportTracer(),
            DEFAULT_SERVER_KEEPALIVE_TIME_NANOS,

    callMeMaybe(transport.start(clientTransportListener));
import com.google.common.base.Optional;
                .isInstanceOf(CertificateException.class);
import javax.net.ssl.SSLHandshakeException;
  @SuppressWarnings("InlineMeInliner") // Requires Java 11
    authority = GrpcUtil.authorityFromHostAndPort(address.getHostString(), address.getPort());
      assertEquals(Status.Code.UNAVAILABLE, sre.getStatus().getCode());

/*
    final Status failureStatus = Status.UNAVAILABLE.withDescription("oh noes!");
    Rpc rpc = new Rpc(transport).halfClose();
    // Only allow a single stream active at a time.
    }
          TimeUnit.MILLISECONDS.toNanos(keepAliveTimeMillis),
import io.grpc.internal.ServerStreamListener;

            true,
      assertThat(actual.getDescription()).contains(failureStatus.getDescription());
        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
  @Test
      try {
    assertEquals(true, clientExecutorPool.isInUse());
    final NoopProtocolNegotiator negotiator = new NoopProtocolNegotiator();
    ClientTransport.PingCallback pingCallback = new ClientTransport.PingCallback() {
      TimeoutException {
  public void keepAliveDisabled() throws Exception {
      startServer();

    Map<ChannelOption<?>, Object> channelOptions = new HashMap<>();
      this(transport, new Metadata(), null);
import io.netty.handler.codec.http2.StreamBufferingEncoder;
    public void transportShutdown(Status s, DisconnectError e) {}
        GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null /* user agent */, true /* keep alive */);

      SettableFuture<Void> connected = SettableFuture.create();
    public void onReady() {
 * Copyright 2014 The gRPC Authors

import javax.net.ssl.X509ExtendedTrustManager;
      // Send a single RPC and wait for the response.
  public void overrideDefaultUserAgent() throws Exception {
    if (!foundExpectedHeaderBytes.get()) {
      fail("expected exception");
import static org.junit.Assert.fail;
    InputStream serverKey = TlsTesting.loadCert("server1.key");
    }
  public void authorityOverrideInCallOptions_noX509ExtendedTrustManager_newStreamCreationFails()
        .build();
    @Override
    public EchoServerListener() {
  private static class CantConstructChannelError extends Error {}

            maxHeaderListSize,
    return null;
      int maxHeaderListSize, String userAgent, boolean enableKeepAlive, long keepAliveTimeNano,
  public void channelFactoryShouldNNotSetSocketOptionKeepAlive() throws Exception {

        .keyManager(clientCert, clientKey)
              new FakeClientTransportListener(connected);
      transport.shutdown(Status.UNAVAILABLE);
    callMeMaybe(transport.start(clientTransportListener));
      new Rpc(transport, new Metadata()).halfClose().waitForResponse();
        new ReflectiveChannelFactory<>(NioSocketChannel.class), group);
        stream.writeMessage(message);
            channelOptions,
            negotiator,
          keepAliveTimeNanos, keepAliveTimeNanos,
            new FakeChannelLogger(),
            maxHeaderListSize,
    NettyClientTransport transport = newTransport(ProtocolNegotiators.plaintext(),
  @Test

 */
        // the shutdown.
    assume().that(Utils.isEpollAvailable()).isTrue();

import static io.grpc.internal.GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS;
        assertThat(status.getDescription()).isEqualTo("Can't allow authority override in rpc "
  @Test

    public void headersRead(Metadata headers) {
  }
  }
      assertThat(transport.channel().config().getOption(tcpUserTimeoutOption)).isEqualTo(0);
    }
import io.grpc.Attributes;

          new FakeClientTransportListener(connected);
  private void startServer(int maxStreamsPerConnection, int maxHeaderListSize,
    }
  public void failingToConstructChannelShouldFailGracefully() throws Exception {

    int soLinger = 123;
        rpcs[i].waitForClose();

          .isNull();

    NettyClientHandler.enablePerRpcAuthorityCheck = true;
  public void authorityOverrideInCallOptions_portNumberInAuthority_isStrippedForPeerVerification()
      if (authorityOverride != null) {

 * Unless required by applicable law or agreed to in writing, software
import com.google.common.base.Strings;
          negotiator.handler.exceptionCaught(
              transport.channel().pipeline().context(negotiator.handler),
    authority = GrpcUtil.authorityFromHostAndPort(address.getHostString(), address.getPort());
            false,
        throws CertificateException {
        .build();

    // Create 3 streams, but don't half-close. The transport will buffer the second and third.
      } catch (ExecutionException ex) {
    }
    }
      EventLoopGroup group) {
import com.google.errorprone.annotations.concurrent.GuardedBy;
      pingResult.get();
  private void startServer(int maxStreamsPerConnection, int maxHeaderListSize) throws IOException {
      stream.start(listener);
      NettyClientHandler.enablePerRpcAuthorityCheck = false;;
      NettyClientTransport transport = newTransport(newNegotiator(),
  private ProtocolNegotiator negotiator = ProtocolNegotiators.serverTls(SSL_CONTEXT);
    transport.ping(pingCallback, clock.getScheduledExecutorService());
    public void transportInUse(boolean inUse) {}
        fail("Expected the RPC to fail");
import static java.nio.charset.StandardCharsets.UTF_8;
 * You may obtain a copy of the License at
    assertThat(fakeClientTransportListener.isConnected()).isTrue();

    KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
import io.grpc.util.CertificateUtils;
    } catch (IOException ex) {
import io.grpc.internal.ServerTransport;

  /**
        Status status = ((StatusException) ex.getCause()).getStatus();
  public void getAttributes_negotiatorHandler() throws Exception {
            new TransportTracer(),
    transports.add(transport);
  }
import java.io.ByteArrayInputStream;
  }

  }
          new ReflectiveChannelFactory<>(LocalChannel.class), group);
          "No subject alternative names matching IP address 2001:db8:3333:4444:5555:6666:1.2.3.4 "
  private static class FakeTrustManager implements X509TrustManager {
        (X509TrustManager) getX509ExtendedTrustManager(TlsTesting.loadCert("ca.pem")));

      callMeMaybe(transport.start(fakeClientTransportListener));
    public void channelRead(ChannelHandlerContext ctx, Object msg) {
      assertEquals(Code.RESOURCE_EXHAUSTED, status.getCode());

      // default TCP_USER_TIMEOUT=0 (use the system default)
    if (r != null) {
    InputStream serverCert = TlsTesting.loadCert("server1.pem");
    @Override
      stream.flush();
    callMeMaybe(transport.start(clientTransportListener));
            Ticker.systemTicker());
    ChannelConfig config = transport.channel().config();
      this.delegate = x509ExtendedTrustManager;
    @Override
    startServer();
  private static TrustManager getX509ExtendedTrustManager(InputStream rootCerts)
    try {
import io.netty.channel.ChannelPromise;

      };
import io.grpc.internal.GrpcUtil;
    address = TestUtils.testServerAddress(new InetSocketAddress(12345));
    static final MethodDescriptor<String, String> METHOD =
      NettyClientTransport transport = newTransport(result.negotiator.newNegotiator());
    }
    // Send a single RPC on each transport.
  public void addDefaultUserAgent() throws Exception {

import io.netty.handler.ssl.ClientAuth;
      // Use an Error because we've seen cases of channels failing to construct due to classloading
import org.junit.Rule;

    @Nullable
      assertThat(tcpUserTimeoutOption).isNotNull();
    EventLoopGroup epollGroup = Utils.DEFAULT_WORKER_EVENT_LOOP_GROUP.create();
    }
      fail("Expected the stream to fail.");

      int maxHeaderListSize, String userAgent, boolean enableKeepAlive) {
    transports.clear();
    int keepAliveTimeMillis = 12345670;

    @Override
      return isConnected;
  }
    Rpc rpc = new Rpc(transport);
    } finally {
  @Test
    new Rpc(transport).halfClose().waitForResponse();
import java.lang.reflect.InvocationTargetException;
import org.mockito.junit.MockitoRule;
      this.responseHeaders = responseHeaders;
      fail("expected to find UTF-8 encoded 'a's in the response header sent by the server");
        assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
      }
          status.getDescription().contains("exceeds maximum"));
            maxMsgSize,
    verify(clientTransportListener, timeout(5000)).transportTerminated();
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    @Override
      r.run();
    NoopProtocolNegotiator negotiator = new NoopProtocolNegotiator();
      fail("The stream should have been failed due to server received header exceeds header list"
import java.net.InetSocketAddress;
      @Override
    connected.get(10, TimeUnit.SECONDS);
            false,
            1,

  @Test

    InputStream clientKey = TlsTesting.loadCert("client.key");
  }
    public void close() {}
        LONG_STRING_OF_A);
    final Status failureStatus = Status.UNAVAILABLE.withDescription("oh noes!");
  }
    try {
    // Create a couple client transports.
import io.grpc.Metadata;
    when(clientTransportListener.filterTransport(any())).thenAnswer(i -> i.getArguments()[0]);
          .waitForResponse();
              (X509TrustManager) getX509ExtendedTrustManager(caCert);
   * of X509ExtendedTrustManager (this is not testable in ProtocolNegotiatorsTest without creating
    if (server != null) {
        throw new RuntimeException(ex);
    final NettyClientTransport transport = newTransport(negotiator);
    negotiator = ProtocolNegotiators.serverPlaintext();
    // Send a dummy RPC in order to ensure that the updated SETTINGS_MAX_CONCURRENT_STREAMS
import static org.mockito.Mockito.when;
      @Override

      fail("expected exception");
  public void testToString() throws Exception {
    } catch (IOException ex) {
    }
      // problems (like mixing different versions of Netty), and those involve Errors.
  @Test
    }
    verify(clientTransportListener, timeout(5000)).transportReady();

    startServer();
    } finally {
  }
import org.mockito.junit.MockitoJUnit;
      try {
      }
        DEFAULT_MAX_MESSAGE_SIZE, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, "testUserAgent", true,
    }

    startServer();
      }
    responseHeaders.put(Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER),

    Rpc rpc = new Rpc(transport).halfClose();
    verify(clientTransportListener, timeout(5000)).transportReady();
    callMeMaybe(transport.start(fakeClientTransportListener));
      rpc.waitForClose();
    @Override
        .build();
  }
    }

 * you may not use this file except in compliance with the License.
    assertFalse(pingResult.isDone());
    NettyClientTransport transport = newTransport(newNegotiator());
  }
        new ReflectiveChannelFactory<>(NioSocketChannel.class), group);
  /**
  }
    }
    private final X509TrustManager delegate;
    @Override

    public void transportTerminated() {}
    NettyClientTransport transport =
  }
  }
  }
      }
    @Override
import io.grpc.internal.ClientStream;
            authority,
import io.grpc.testing.TlsTesting;
      }

            MAX_RST_COUNT_DISABLED,
          status.getDescription());
  @Test
  public void setSoLingerChannelOption() throws IOException, GeneralSecurityException {
            foundExpectedHeaderBytes.set(true);
import io.netty.channel.socket.SocketChannelConfig;
    callMeMaybe(transport.start(clientTransportListener));
        LONG_STRING_OF_A);
    }
    }
          new ClientStreamTracer[]{ new ClientStreamTracer() {} });
      ks.load(null, null);
      return new ByteArrayInputStream(value.getBytes(UTF_8));
 *
    startServer();
      stream.writeMessage(new ByteArrayInputStream(MESSAGE.getBytes(UTF_8)));

    FakeClock clock = new FakeClock();
    assertEquals(clientAddr, rpc.stream.getAttributes().get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR));

    public void transportReady() {
    // verify SO_LINGER has been set

        new NettyClientTransport(
  public void authorityOverrideInCallOptions_notMatches_flagDisabled_createsStream()
                .getMessage()).isEqualTo(
   */
    };
      Status status = ((StatusException) rootCause).getStatus();
import io.grpc.internal.TransportTracer;
    for (int i = 1; i < rpcs.length; i++) {
    @Override
    trustManagerFactory.init(ks);
      return new ServerTransportListener() {
    InputStream serverKey = TlsTesting.loadCert("server1.key");
      FakeClientTransportListener fakeClientTransportListener =
    } finally {
    final NettyClientTransport transport = newTransport(negotiator);
import io.grpc.Grpc;
        .isTrue();


    }
            authority,


    });

import io.grpc.internal.ServerListener;

      throws IOException, InterruptedException, GeneralSecurityException, ExecutionException,
    verify(clientTransportListener, timeout(5000).times(2)).transportReady();
    }
    NettyClientTransport transport =
    assertEquals(false, clientExecutorPool.isInUse());
    callMeMaybe(transport.start(clientTransportListener));
import io.netty.channel.ChannelConfig;
  private static class NoopProtocolNegotiator implements ProtocolNegotiator {
    verify(clientTransportListener, timeout(5000)).transportReady();
          new ReflectiveChannelFactory<>(Utils.DEFAULT_CLIENT_CHANNEL_TYPE), epollGroup);
    });
    return ProtocolNegotiators.tls(clientContext,
      assertThat(fakeClientTransportListener.isConnected()).isTrue();
            new HashMap<ChannelOption<?>, Object>(),
    @Override
        TimeUnit.SECONDS.toNanos(10L), TimeUnit.SECONDS.toNanos(1L),
    public void serverShutdown() {
import io.grpc.CallOptions;
    verify(clientTransportListener, timeout(5000)).transportReady();
  }
        if (msg instanceof ByteBuf) {
        pingResult.set(roundTripTimeNanos);

      keepAliveTimeNano = KEEPALIVE_TIME_NANOS_DISABLED;
import static org.junit.Assert.assertTrue;
    NettyClientTransport transport = newTransport(ProtocolNegotiators.plaintext(),
      connected.get(10, TimeUnit.SECONDS);
            channelFactory,
    }
  }
    SettableFuture<Void> connected = SettableFuture.create();
            null,
      throw new RuntimeException(ex);
import io.grpc.internal.ClientTransport;
  @Before
      rpc.waitForClose();

import io.netty.channel.ChannelDuplexHandler;
    /** Constructor. It doesn't work. Feel free to try. But it doesn't work. */
    }
    @Override
  private static final class TestClientStreamListener implements ClientStreamListener {
    }
      Status status = ((StatusException) ex.getCause()).getStatus();
import java.util.ArrayList;
  public void teardown() throws Exception {
            negotiator,
    new Rpc(transport).halfClose().waitForResponse();

      throw new CantConstructChannelError();
            false,
    for (Rpc rpc : rpcs) {

    negotiator = ProtocolNegotiators.serverPlaintext();
  }
    rpc.waitForResponse();
    NettyClientHandler.enablePerRpcAuthorityCheck = true;
            new ReflectiveChannelFactory<>(CantConstructChannel.class),
import javax.net.ssl.TrustManagerFactory;
      NettyClientTransport transport = newTransport(newNegotiator());

  }
  private static final class SocketPicker extends LocalSocketPicker {
        Status status = ((StatusException) ex.getCause()).getStatus();
  @Test
      connected.get(10, TimeUnit.SECONDS);
            DEFAULT_MAX_MESSAGE_SIZE,
  }

    assertTrue("Unexpected: " + s, s.contains(address.toString()));
      NettyClientHandler.enablePerRpcAuthorityCheck = false;;
      FakeClientTransportListener fakeClientTransportListener =
        .set(Attributes.Key.create("trash"), "value")
    address = TestUtils.testServerAddress(new InetSocketAddress(12345));
    NettyClientTransport transport = newTransport(newNegotiator());
import javax.security.auth.x500.X500Principal;

          + " size limit!");
        StatusException e = status.asException();
    try {
      assertSame(failureStatus.getCode(), actual.getCode());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public void log(ChannelLogLevel level, String messageFormat, Object... args) {}
      try {
public class NettyClientTransportTest {
    negotiator = ProtocolNegotiators.serverTls(sslContext, serverExecutorPool);
      callMeMaybe(transport.start(fakeClientTransportListener));
    public InputStream stream(String value) {
      new Rpc(transport).halfClose().waitForResponse();

            false,
      FakeClientTransportListener fakeClientTransportListener =
    } catch (ExecutionException ex) {
   * Verifies that we can create multiple TLS client transports from the same builder.
    startServer();
    assertEquals(false, clientExecutorPool.isInUse());
      Status status = Status.fromThrowable(e);
      ks.setCertificateEntry(principal.getName("RFC2253"), cert);
  public void setup() {
    }
    @GuardedBy("this")
    if (!foundExpectedHeaderBytes.get()) {

    NettyClientTransport transport = newTransport(newNegotiator(), DEFAULT_MAX_MESSAGE_SIZE,
        Optional.absent(), null, null);
    assertNotNull(clientAddr);
        TimeUnit.SECONDS.toNanos(10L), TimeUnit.SECONDS.toNanos(1L),

  public void creatingMultipleTlsTransportsShouldSucceed() throws Exception {
            address,
      fail("expected exception");
        receivedHeaders.get(USER_AGENT_KEY));
  }
            maxHeaderListSize,
    SocketAddress clientAddr = serverTransportAttrs.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
    address = TestUtils.testServerAddress(new InetSocketAddress(12345));
    transport.channel().pipeline().fireExceptionCaught(failureStatus.asRuntimeException());
import javax.annotation.Nullable;
    assertSame(eagAttributes, npn.grpcHandler.getEagAttributes());
    int keepAliveTimeMillis = 12345670;
   * accessors for the internal state of negotiator whether it has a X509ExtendedTrustManager,
    Metadata receivedHeaders = serverListener.streamListeners.get(0).headers;
import org.junit.runners.JUnit4;
    public void fail(ChannelHandlerContext ctx, Throwable cause) {
                + "failed for authority 'foo.test.google.in'");
    try {
    }
        DEFAULT_MAX_MESSAGE_SIZE, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null, false,
      Rpc rpc = new Rpc(transport, new Metadata(), "foo.test.google.in");
    assertEquals(true, serverExecutorPool.isInUse());
    public AsciiString scheme() {

   * Verifies that we can successfully build a server and client negotiator with tls and the

    try {
      server.shutdown();
import io.grpc.MethodDescriptor;
    NettyClientTransport transport = newTransport(newNegotiator(),
import java.util.List;
  }
    public SocketAddress createSocketAddress(SocketAddress remoteAddress, Attributes attrs) {
    @Override
      fail("expected exception");
          GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null /* user agent */, false /* keep alive */,
    } finally {
      connected.get(10, TimeUnit.SECONDS);
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
          stream.writeHeaders(responseHeaders, true);
    void waitForClose() throws InterruptedException, ExecutionException, TimeoutException {
      fail("Expected exception");
    }
        stream.flush();
  private NettyClientTransport newTransport(ProtocolNegotiator negotiator, int maxMsgSize,
    transport.channel().eventLoop().execute(new Runnable() {
  private NettyClientTransport newTransport(ProtocolNegotiator negotiator) {
      X500Principal principal = cert.getSubjectX500Principal();
   * a fake X509TrustManager not implementing X509ExtendedTrustManager but wraps the real
      InputStream caCert = TlsTesting.loadCert("ca.pem");
    final NettyClientTransport transport = newTransport(negotiator);
      public void run() {
    callMeMaybe(transport.start(clientTransportListener));
        }
      ProtocolNegotiators.FromChannelCredentialsResult result =
    } finally {
    // has been received by the remote endpoint.
  public void channelFactoryShouldSetSocketOptionKeepAlive() throws Exception {
    NoopProtocolNegotiator npn = new NoopProtocolNegotiator();

    ProtocolNegotiator negotiator = ProtocolNegotiators.tls(clientContext, clientExecutorPool,
import io.netty.channel.ReflectiveChannelFactory;
            new HashMap<ChannelOption<?>, Object>(),
    @Override
import io.netty.channel.socket.nio.NioSocketChannel;
    @Override
    NettyClientTransport transport =
    startServer();
    // Verify that the received headers contained the User-Agent.
            .setType(MethodDescriptor.MethodType.UNARY)
  }
            KEEPALIVE_TIME_NANOS_DISABLED,
          GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null /* user agent */, true /* keep alive */,
import static io.grpc.internal.GrpcUtil.USER_AGENT_KEY;
      NettyClientTransport transport = newTransport(newNegotiator(), DEFAULT_MAX_MESSAGE_SIZE,
    public void closed(Status status) {
  @Test
   * This test tests the case of TlsCredentials passed to ProtocolNegotiators not having an instance
  private static SslContext createSslContext() {
      // Shouldn't really happen, as we're not loading any data.
    new Rpc(transport, new Metadata()).halfClose().waitForResponse();
import io.grpc.internal.FakeClock;
import static com.google.common.truth.TruthJUnit.assume;
      }
    InputStream clientCert = TlsTesting.loadCert("client.pem");

    rpcs[0].waitForResponse();
    verify(clientTransportListener, timeout(5000)).transportTerminated();
    verify(clientTransportListener, timeout(5000)).transportReady();
    NettyClientTransport transport = newTransport(newNegotiator(),
  }
    public void messagesAvailable(MessageProducer producer) {
    SslContext sslContext = GrpcSslContexts.forServer(serverCert, serverKey)

  @Test
    try {
            .build();
 *
import static org.mockito.Mockito.verify;
    assertEquals(GrpcUtil.getGrpcUserAgent("netty", null), headers.get(USER_AGENT_KEY));
    server =

      callMeMaybe(transport.start(clientTransportListener));
import static io.netty.handler.codec.http2.Http2CodecUtil.DEFAULT_WINDOW_SIZE;
      FakeClientTransportListener fakeClientTransportListener =
  public void huffmanCodingShouldNotBePerformedOnServer() throws Exception {
    address = TestUtils.testServerAddress(new InetSocketAddress(12345));
    }

    serverListener.transports.get(0).channel().pipeline().firstContext().close();
      InputStream serverCert = TlsTesting.loadCert("server1.pem");
      }
    TrustManagerFactory trustManagerFactory =
  @Mock
    }

    FakeClientTransportListener fakeClientTransportListener =

    }
import static org.junit.Assert.assertFalse;
          + " size limit!");
import java.util.concurrent.atomic.AtomicBoolean;
    authority = GrpcUtil.authorityFromHostAndPort(address.getHostString(), address.getPort());
          stream.setListener(listener);
  }
    }
  private final InternalChannelz channelz = new InternalChannelz();

    startServer();
            Collections.<ServerStreamTracer.Factory>emptyList(),
      assertThat((double) transport.channel().config().getOption(tcpUserTimeoutOption))
      fail("Expected exception");
    Metadata responseHeaders;
    Rpc(NettyClientTransport transport) {
    final SettableFuture<Object> pingResult = SettableFuture.create();
    transport.channel().eventLoop().execute(new Runnable() {

    // after starting the server, the Executor in the server pool should be used

      Throwable rootCause = getRootCause(e);
            new HashMap<ChannelOption<?>, Object>(),
            group,
    public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {
    final TestClientStreamListener listener = new TestClientStreamListener();
  @Test
      return null;
import io.grpc.internal.ClientStreamListener;
      NettyClientTransport transport = newTransport(negotiator);
    negotiator = ProtocolNegotiators.serverPlaintext();
  private void callMeMaybe(Runnable r) {
    NettyClientHandler.enablePerRpcAuthorityCheck = true;
        return trustManager;
    String s = newTransport(newNegotiator()).toString();
      assertSame(failureStatus, ((StatusException) ex.getCause()).getStatus());
      stream.close(Status.OK, new Metadata());
    callMeMaybe(transport.start(clientTransportListener));
        super.write(ctx, msg, promise);
        .keyManager(clientCert, clientKey)
  // java.security.cert.CertificateException: Illegal given domain name: foo.test.google.fr:12345
            MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE,

  private NettyClientTransport newTransport(ProtocolNegotiator negotiator, int maxMsgSize,
    for (NettyClientTransport transport : transports) {
import java.util.concurrent.LinkedBlockingQueue;
            new ReflectiveChannelFactory<>(NioSocketChannel.class),
import java.util.Collections;
            foundExpectedHeaderBytes.set(true);
  private final NioEventLoopGroup group = new NioEventLoopGroup(1);
      ChannelOption<Integer> tcpUserTimeoutOption = Utils.maybeGetTcpUserTimeoutOption();
    } catch (ExecutionException ex) {
  public void keepAliveEnabled() throws Exception {
    startServer();
    X509Certificate[] certs = CertificateUtils.getX509Certificates(rootCerts);
    public X509Certificate[] getAcceptedIssuers() {
        responseFuture.set(null);
          TimeoutException {
  private Throwable getRootCause(Throwable t) {
import java.util.concurrent.TimeUnit;
                + "when X509ExtendedTrustManager is not available");
 * See the License for the specific language governing permissions and
import io.netty.handler.ssl.SslContext;
    } catch (ExecutionException ex) {

      rpc.waitForResponse();
    } finally {
    transport.channel().pipeline().addFirst(new ChannelDuplexHandler() {
    @Override
            Attributes.EMPTY,
import io.grpc.internal.ManagedClientTransport;
    public void messagesAvailable(MessageProducer producer) {
      new LinkedBlockingQueue<>();
    }
    assertEquals(false, serverExecutorPool.isInUse());
    startServer();
          }
      fail("The stream should have been failed due to client received header exceeds header list"
    callMeMaybe(transport.start(clientTransportListener));
      ServerListener serverListener) throws IOException {

import java.io.InputStream;
        @Override
import java.io.IOException;
      }
  public void channelExceptionDuringNegotiatonPropagatesToStatus() throws Exception {
          streamListeners.add(listener);
        responseFuture.setException(e);
    @Override
      if (trustManager instanceof X509ExtendedTrustManager) {
        assertThat(((InvocationTargetException) ex.getCause().getCause()).getTargetException()
import static org.junit.Assert.assertNull;
 * limitations under the License.
          TimeUnit.MILLISECONDS.toNanos(keepAliveTimeoutMillis),


      ChannelOption<Integer> tcpUserTimeoutOption = Utils.maybeGetTcpUserTimeoutOption();

        DEFAULT_MAX_MESSAGE_SIZE, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, "testUserAgent", true);
    InputStream clientKey = TlsTesting.loadCert("client.key");

import io.grpc.internal.FixedObjectPool;
import static com.google.common.truth.Truth.assertThat;
  private final LinkedBlockingQueue<Attributes> serverTransportAttributesList =

    public void onReady() {
          EchoServerStreamListener listener = new EchoServerStreamListener(stream, headers);
            1L,

    } catch (ExecutionException e) {

        closedFuture.set(null);
    callMeMaybe(transport.start(clientTransportListener));

    NettyClientTransport transport = newTransport(newNegotiator());
        try {
      }
    clock.runDueTasks();
      transports.add((NettyServerTransport) transport);
        new NettyClientTransport(
  }
            KEEPALIVE_TIME_NANOS_DISABLED,
    }
        } catch (Exception ex) {
    assertThat(transport.channel().config().getOption(ChannelOption.SO_KEEPALIVE))
    @Override
  public void authorityOverrideInCallOptions_matchesServerPeerHost_newStreamCreationSucceeds()
    startServer(new EchoServerListener(responseHeaders));
    rpc.waitForResponse();
      public void onSuccess(long roundTripTimeNanos) {
            DEFAULT_MAX_MESSAGE_SIZE,
  @After

import static org.junit.Assert.assertSame;

    // Now wait for both listeners to be closed.

    // Now forcibly terminate the connection from the server side.
    }
  public void maxHeaderListSizeShouldBeEnforcedOnClient() throws Exception {
      callMeMaybe(transport.start(clientTransportListener));
  // Without removing the port number part that {@link X509AuthorityVerifier} does, there will be a
    static final String MESSAGE = "hello";
        throw new AssertionError("Could not find expected error", ex);

import io.grpc.TlsChannelCredentials;
        stream.setAuthority(authorityOverride);


  }
      }
    ProtocolNegotiator negotiator = ProtocolNegotiators.tls(clientContext, null);
    AtomicBoolean foundExpectedHeaderBytes = new AtomicBoolean(false);
  /**

      if (!(getRootCause(ex) instanceof CantConstructChannelError)) {
    verify(clientTransportListener, timeout(5000)).transportTerminated();

        rpc.waitForClose();
      ctx.pipeline().addAfter(ctx.name(), null, grpcHandler);
    callMeMaybe(transport.start(clientTransportListener));
        // Client cert verification is after handshake in TLSv1.3
          .getMessage()).isEqualTo(
            DEFAULT_MAX_MESSAGE_SIZE,
      callMeMaybe(transport.start(fakeClientTransportListener));
    EventLoopGroup epollGroup = Utils.DEFAULT_WORKER_EVENT_LOOP_GROUP.create();
      long keepAliveTimeoutNano, ChannelFactory<? extends Channel> channelFactory,
      this.headers = headers;
  private void startServer() throws IOException {
      assertThat(fakeClientTransportListener.isConnected()).isTrue();
    startServer(100, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE);
   * hence the need to test it in this class instead). To establish a successful handshake we create
            new FakeChannelLogger(),
    negotiator = ProtocolNegotiators.serverPlaintext();
import javax.net.ssl.X509TrustManager;
      @Override
    verify(clientTransportListener, timeout(5000)).transportTerminated();
        assertThat(sre).hasCauseThat().hasMessageThat().contains("SSLV3_ALERT_HANDSHAKE_FAILURE");
    public String parse(InputStream stream) {
import java.util.HashMap;
  private final EchoServerListener serverListener = new EchoServerListener();
    startServer();
      }
    assertEquals(address, rpc.stream.getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR));
    try {
package io.grpc.netty;
        negotiator.handler.fail(transport.channel().pipeline().context(negotiator.handler),
    // EAG Attributes are available before the negotiation is complete
  }
      NettyClientHandler.enablePerRpcAuthorityCheck = false;
            Collections.synchronizedList(new ArrayList<EchoServerStreamListener>());
    callMeMaybe(transport.start(clientTransportListener));

    }
    }
        public void transportTerminated() {}

      }
  public void bufferedStreamsShouldBeClosedWhenConnectionTerminates() throws Exception {
    Metadata headers = new Metadata();
 *
    // Throwing is useless in this method, because Netty doesn't propagate the exception
            new FixedObjectPool<>(group),
    SslContext clientContext = GrpcSslContexts.forClient()

import java.util.concurrent.ExecutionException;
    final List<NettyServerTransport> transports = new ArrayList<>();
    public NoopHandler(GrpcHttp2ConnectionHandler grpcHandler) {
            DEFAULT_WINDOW_SIZE,
    callMeMaybe(transport.start(clientTransportListener));
      throw new GeneralSecurityException(ex);
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
            .setResponseMarshaller(StringMarshaller.INSTANCE)
  }
   * X509ExtendedTrustManager.
            new FakeChannelLogger(),
      return GrpcSslContexts.forServer(serverCert, key).build();
      Status actual = ((StatusException) ex.getCause()).getStatus();
@IgnoreJRERequirement
  public void handlerExceptionDuringNegotiatonPropagatesToStatus() throws Exception {
            userAgent,

    assertNotNull(serverTransportAttrs);
          TimeoutException {
        throws CertificateException {
      assertEquals("RST_STREAM closed stream. HTTP/2 error code: PROTOCOL_ERROR",
    try {
      }
    });
      }
              ProtocolNegotiators.from(TlsChannelCredentials.newBuilder()
      delegate.checkServerTrusted(x509Certificates, s);

          METHOD, headers, CallOptions.DEFAULT,
    }

        // Expected.

            GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
    final Status failureStatus = Status.UNAVAILABLE.withDescription("oh noes!");
    } finally {
            0,
import java.security.cert.CertificateException;
    Rpc halfClose() {

  @Test
    NettyClientTransport transport = newTransport(newNegotiator());
      new Rpc(transport, new Metadata(), "[2001:db8:3333:4444:5555:6666:1.2.3.4]:12345")
          throws IOException, InterruptedException, GeneralSecurityException, ExecutionException,
    callMeMaybe(transport.start(clientTransportListener));
    Rpc rpc = new Rpc(transport).halfClose();
  }
        public void streamCreated(ServerStream stream, String method, Metadata headers) {
    NettyClientTransport transport = newTransport(negotiator);

    startServer();
    transports.add(transport);
    try {
          }
            keepAliveTimeoutNano,
    // Add a handler to the client pipeline to inspect server's response
        MethodDescriptor.<String, String>newBuilder()
          throws IOException, InterruptedException, GeneralSecurityException, ExecutionException,
    InputStream caCert = TlsTesting.loadCert("ca.pem");
      }
          throws IOException, InterruptedException, GeneralSecurityException, ExecutionException,
    @Override
      InputStream message;
    static final StringMarshaller INSTANCE = new StringMarshaller();
            maxStreamsPerConnection,
    public ChannelHandler newHandler(final GrpcHttp2ConnectionHandler grpcHandler) {
    SslContext clientContext = GrpcSslContexts.forClient()
      group.shutdownGracefully(0, 10, TimeUnit.SECONDS);
    void waitForResponse() throws InterruptedException, ExecutionException, TimeoutException {
      if (producer.next() != null) {
            DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS,
    callMeMaybe(transport.start(clientTransportListener));
    startServer();
    negotiator = ProtocolNegotiators.serverTls(sslContext);
            new FixedObjectPool<>(group),

  private static final class EchoServerStreamListener implements ServerStreamListener {
  @Test
import java.nio.charset.StandardCharsets;
  @Test
import static org.mockito.ArgumentMatchers.any;
  @Test
    verify(clientTransportListener, timeout(5000)).transportReady();
        new NettyClientTransport(
    assertEquals(false, serverExecutorPool.isInUse());
              failureStatus.asRuntimeException());
            new HashMap<ChannelOption<?>, Object>(),
              + "found");
          String data = ((ByteBuf) msg).toString(StandardCharsets.UTF_8);


    public void checkClientTrusted(X509Certificate[] x509Certificates, String s)

            null /* user agent */,
import io.grpc.Status;
      this.stream = stream;
  }
      callMeMaybe(transport.start(fakeClientTransportListener));
    startServer();
  }
    }
  private ManagedClientTransport.Listener clientTransportListener;
          throws IOException, InterruptedException, GeneralSecurityException, ExecutionException,
    startServer();

    assertEquals(GrpcUtil.getGrpcUserAgent("netty", "testUserAgent"),
      throws IOException, InterruptedException, GeneralSecurityException, ExecutionException,
            address,
  private String authority;

    startServer(100, 1);
      this(new Metadata());

    NettyClientTransport transport =




  }
      // Just close when the client closes.
    }
  }
      new Rpc(transport, new Metadata(), "foo.test.google.fr:12345").waitForResponse();
    AtomicBoolean foundExpectedHeaderBytes = new AtomicBoolean(false);
 */
            Ticker.systemTicker());
      public void run() {
    try {
    }
          if (data.contains(LONG_STRING_OF_A)) {
    callMeMaybe(transport.start(clientTransportListener));
  @Test
            new SocketPicker(),
    NettyClientHandler.enablePerRpcAuthorityCheck = true;
    final Metadata headers;
      ReferenceCountUtil.release(msg);
      this(transport, headers, null);
import org.mockito.Mock;
  public void maxMessageSizeShouldBeEnforced() throws Throwable {
    assertEquals(1, serverListener.streamListeners.size());

  public void keepAliveDisabled_shouldNotSetTcpUserTimeout() throws Exception {
    } catch (Exception e) {
      stream = transport.newStream(
      connected.get(10, TimeUnit.SECONDS);
  @Test
        1, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, null, true);

    } finally {

    // Don't trust ca.pem, so that client auth fails
    assertNotNull(transport.getAttributes());
        assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
      // on some linux based system, the integer value may have error (usually +-1)
            GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
    }
        fail("Expected exception in starting stream");
    @Override
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
      synchronized (this) {

  public void clientStreamGetsAttributes() throws Exception {
    channelOptions.put(ChannelOption.SO_LINGER, soLinger);
    }
  @Test
    assume().that(Utils.isEpollAvailable()).isTrue();
      assertThat(fakeClientTransportListener.isConnected()).isTrue();

    @Override
          TimeoutException {
    public FakeClientTransportListener(SettableFuture<Void> connected) {
import java.security.cert.X509Certificate;
      assertThat(actual.getDescription()).contains(failureStatus.getDescription());
            .setRequestMarshaller(StringMarshaller.INSTANCE)
    @Override
      while ((message = producer.next()) != null) {
            false,
import static io.grpc.netty.NettyServerBuilder.MAX_RST_COUNT_DISABLED;
    try {

      X509TrustManager x509ExtendedTrustManager =
import io.grpc.internal.testing.TestUtils;
      SettableFuture<Void> connected = SettableFuture.create();
  }
            Attributes.EMPTY,
        new ReflectiveChannelFactory<>(NioSocketChannel.class), group);
    }
      SettableFuture<Void> connected = SettableFuture.create();
    NettyClientTransport transport = newTransport(newNegotiator(), DEFAULT_MAX_MESSAGE_SIZE,
      }
            false,
  public void maxHeaderListSizeShouldBeEnforcedOnServer() throws Exception {
    if (t.getCause() == null) {
    callMeMaybe(transport.start(clientTransportListener));
    startServer(1, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE);
    @Override
    }
  }
   */
        new ReflectiveChannelFactory<>(NioSocketChannel.class), group);
    }

          throw new RuntimeException(ex);
      TimeoutException {

import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;

    for (NettyClientTransport transport : transports) {
      delegate.checkClientTrusted(x509Certificates, s);
            new FakeClientTransportListener(connected);
      this.grpcHandler = grpcHandler;
        TimeUnit.SECONDS.toNanos(10L), TimeUnit.SECONDS.toNanos(1L),
    authority = GrpcUtil.authorityFromHostAndPort(address.getHostString(), address.getPort());
            eagAttributes,
  }
    }
    final NettyClientTransport transport = newTransport(negotiator);

        isConnected = true;
    // Send a single RPC and wait for the response.
            authority,
    negotiator = ProtocolNegotiators.serverPlaintext();
        @Override
      Rpc rpc = new Rpc(transport, new Metadata(), "foo.test.google.in");
}
    int keepAliveTimeoutMillis = 1234567;
    new Rpc(transport, headers).halfClose().waitForResponse();
  public void negotiationFailurePropagatesToStatus() throws Exception {
      } else {
      listener.closedFuture.get(10, TimeUnit.SECONDS);
    private final SettableFuture<Void> connected;
    callMeMaybe(transport.start(clientTransportListener));
    assertEquals(soLinger, ((SocketChannelConfig) config).getSoLinger());
      if (sre.getCause() instanceof SSLHandshakeException) {
            false,
      ctx.fireExceptionCaught(cause);

  }
import io.netty.channel.local.LocalChannel;
        }
      assertEquals(status.toString(), Status.Code.INTERNAL, status.getCode());

            MAX_CONNECTION_IDLE_NANOS_DISABLED,

        public Attributes transportReady(Attributes transportAttrs) {
import java.util.concurrent.TimeoutException;

    transports.add(transport);
    }
          new FakeClientTransportListener(connected);
            tooManyPingsRunnable,
    verify(clientTransportListener, timeout(5000)).transportReady();
    startServer();
import static org.junit.Assert.assertNotNull;
    transport.channel().pipeline().addFirst(new ChannelDuplexHandler() {
    InputStream caCert = TlsTesting.loadCert("ca.pem");
    callMeMaybe(transport.start(clientTransportListener));
  @Test

    verify(clientTransportListener, timeout(5000)).transportReady();
      assertThat(((InvocationTargetException) ex.getCause().getCause()).getTargetException())
  }
    Rpc(NettyClientTransport transport, Metadata headers, String authorityOverride) {
    Rpc(NettyClientTransport transport, Metadata headers) {

  }
    @Override
    }

    public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
    callMeMaybe(transport.start(clientTransportListener));
      epollGroup.shutdownGracefully();
            false,
    try {
import static io.grpc.internal.GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIME_NANOS;
    });
      connected.set(null);
      NettyClientTransport transport = newTransport(newNegotiator());
    }
    group.shutdownGracefully(0, 10, TimeUnit.SECONDS);

    this.negotiator.close();
      connected.get(10, TimeUnit.SECONDS);

      callMeMaybe(transport.start(clientTransportListener));
    }
  public void tlsNegotiationFailurePropagatesToStatus() throws Exception {


            new TransportTracer(),
    }
    TrackingObjectPoolForTest serverExecutorPool = new TrackingObjectPoolForTest();
      startServer();
      SettableFuture<Void> connected = SettableFuture.create();
      assertThat(((InvocationTargetException) ex.getCause().getCause()).getTargetException()
    Rpc rpc = new Rpc(transport).halfClose();
      callMeMaybe(transport.start(clientTransportListener));

    // closing the negotiators should return the executors back to pool, and release the resource
  }
  }
      } catch (ExecutionException e) {
      public void onFailure(Status cause) {
    } catch (Exception e) {
    try {
  @Test
        .build();
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_IDLE_NANOS_DISABLED;
            newNegotiator(),
    } catch (ExecutionException ex) {
    public void checkServerTrusted(X509Certificate[] x509Certificates, String s)

            false,
            tooManyPingsRunnable,
      startServer();
import io.netty.channel.DefaultEventLoopGroup;
    // after starting the client, the Executor in the client pool should be used
      FakeClientTransportListener fakeClientTransportListener =
import io.grpc.ChannelLogger;
  @Test

    // set SO_LINGER option
    }
  @Test
  private Attributes eagAttributes = Attributes.EMPTY;
            newNegotiator(),
    return newTransport(negotiator, DEFAULT_MAX_MESSAGE_SIZE, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
          if (((ByteBuf) msg).toString(StandardCharsets.UTF_8).contains(LONG_STRING_OF_A)) {
    try {
    startServer(100, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE, serverListener);
    final ServerStream stream;
      startServer();
    @Override
        assertThat(sre).hasCauseThat().hasMessageThat().contains("CERTIFICATE_REQUIRED");
        .clientAuth(ClientAuth.NONE)
    InputStream caCert = TlsTesting.loadCert("ca.pem");
    // Should not throw
      // Prevent any data being passed to NettyClientHandler
import com.google.common.io.ByteStreams;
    try {
                "No subject alternative DNS name matching foo.test.google.in found.");
      NettyClientTransport transport = newTransport(newNegotiator(), DEFAULT_MAX_MESSAGE_SIZE,
    new Rpc(transport).halfClose().waitForResponse();
  @Test
      // Send a single RPC and wait for the response.
  private static final class FakeChannelLogger extends ChannelLogger {
  }
    synchronized boolean isConnected() {
      startServer();
  private InetSocketAddress address;
      rpc.waitForResponse();
import com.google.common.util.concurrent.SettableFuture;
    startServer();
  }

    Rpc rpc = new Rpc(transport).halfClose();
        return new String(ByteStreams.toByteArray(stream), UTF_8);

        }

      assertThat(fakeClientTransportListener.isConnected()).isTrue();
@RunWith(JUnit4.class)
      return delegate.getAcceptedIssuers();

 *     http://www.apache.org/licenses/LICENSE-2.0
    public CantConstructChannel() {
    SslContext sslContext = GrpcSslContexts.forServer(serverCert, serverKey)
    return newTransport(negotiator, maxMsgSize, maxHeaderListSize, userAgent, enableKeepAlive,
      assertEquals(Status.Code.INTERNAL, status.getCode());
import java.security.KeyStore;
            group,
import io.netty.channel.ChannelHandlerContext;
    try {
    ProtocolNegotiator negotiator = newNegotiator();
    public ServerTransportListener transportCreated(final ServerTransport transport) {
      }

import io.netty.channel.ChannelOption;

    // And RPCs and PINGs should fail cleanly, reporting the failure
        super.channelRead(ctx, msg);
import io.grpc.netty.NettyChannelBuilder.LocalSocketPicker;
