      this.authority = Preconditions.checkNotNull(authority, "authority");
import java.nio.channels.ClosedChannelException;
    @Override
          tlsCreds.incomprehensible(understoodTlsFeatures);
  static final class PlaintextHandler extends ProtocolNegotiationHandler {
                unavailableException("Failed ALPN negotiation: Unable to find compatible protocol");
        this.port = hostPort.port;
    return new TlsProtocolNegotiatorServerFactory(sslContext);
      this.error = error;
  static final class ClientTlsHandler extends ProtocolNegotiationHandler {
      // which causes the upgrade headers to be added

    }

    }
      super.handlerAdded(ctx);
    public final String error;

      return peerHost;
        @Nullable HttpHeaders httpHeaders,

    return httpHeaders;
    }
   * 6b. [Tail], GHCH, [Head]
          tmf.init((KeyStore) null);

      }
 * Licensed under the Apache License, Version 2.0 (the "License");
        }
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
  static HostPort parseAuthority(String authority) {
    }
      ProtocolNegotiationEvent existingPne = getProtocolNegotiationEvent();

final class ProtocolNegotiators {
    protected final void fireProtocolNegotiationEvent(ChannelHandlerContext ctx) {
       * original socket address.  The SSL engine doesn't use this port number when contacting the
      return plaintextUpgrade();
          .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, ctx.channel().remoteAddress())
   *
      builder.append("    Jetty ALPN");
    public void close() {}
      X509TrustManager x509ExtendedTrustManager, String sni) {
    @Override
  public static ProtocolNegotiator.ClientFactory tlsClientFactory(SslContext sslContext,
 * See the License for the specific language governing permissions and


  }
       * using -1 here, it forces the SSL implementation to treat it as invalid.
        SslHandshakeCompletionEvent handshakeEvent = (SslHandshakeCompletionEvent) evt;
    }
import io.grpc.ChannelLogger.ChannelLogLevel;
    private final SslContext sslContext;
    protected ProtocolNegotiationHandler(ChannelHandler next, ChannelLogger negotiationLogger) {
  static final class PlaintextProtocolNegotiatorServerFactory

    }

    return tls(sslContext, null, Optional.absent(), x509ExtendedTrustManager, null);
    }
      super(next, negotiationLogger);
        fireProtocolNegotiationEvent(ctx, sslHandler.engine().getSession());
      } else {
      }

      if (this.callCredentials != null) {
    builder.append(sslHandler.applicationProtocol());
  /**
    @Override
      return FromChannelCredentialsResult.error(
   * Common {@link ProtocolNegotiator}s used by gRPC.  Protocol negotiation follows a pattern to

      } else if (evt instanceof SslHandshakeCompletionEvent) {
      httpHeaders.add(entry.getKey(), entry.getValue());
   */

      return x509ExtendedTrustManager != null;
            new ByteArrayInputStream(tlsCreds.getCertificateChain()),
  }
        pne = (ProtocolNegotiationEvent) evt;
        } else if (tlsCreds.getRootCertificates() != null) {
            // Successfully negotiated the protocol.
      return new FakeSslSession(peerHost);
    public void close() {
      }
    }
        userEventTriggered0(ctx, evt);
      this.next = Preconditions.checkNotNull(next, "next");
    }
        super.userEventTriggered(ctx, evt);
    }
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
      // NettyChannelBuilder. Instead, we expect `negotiator' to be closed by NettyTransportFactory.
  /**
      handlerAdded0(ctx);
   * added to the pipeline writes to the {@link io.netty.channel.Channel} may happen immediately,

    private final SslContext sslContext;
    builder.append(Arrays.toString(engine.getSupportedCipherSuites()));
        ChannelLogger negotiationLogger) {

    protected void protocolNegotiationEventTriggered(ChannelHandlerContext ctx) {
  public static ProtocolNegotiator tls(SslContext sslContext,
 */
      if (evt instanceof ProtocolNegotiationEvent) {

      super.userEventTriggered(ctx, evt);

   */
    }
      }

          Preconditions.checkNotNull(factory, "factory"), null, null);

        this.executor = executorPool.getObject();
    }
      ProtocolNegotiator negotiator) {
  }
            new FixedKeyManagerFactory(tlsCreds.getKeyManagers())));
  }
       * invalid authority is provided (like "bad_cert"), picking the original port and passing it
import java.util.EnumSet;
    ClientTlsHandler(ChannelHandler next, SslContext sslContext, String authority,
   * Create a server plaintext handler factory for gRPC.
      if (error != null) {
    public ProtocolNegotiator newNegotiator(ObjectPool<? extends Executor> offloadExecutorPool) {
  static class ProtocolNegotiationHandler extends ChannelDuplexHandler {
    }
   * replaces itself with the next handler, and fires a PNE containing the addresses.  Continuing
    }
      final ProtocolNegotiator negotiator) {
  }
  }
          grpcHandler.getNegotiationLogger());
   *
    builder.append("\n    Supported protocols=");
    builder.append("\n    Enabled protocols=");
    private final SslContext sslContext;
      implements ProtocolNegotiator.ServerFactory {

    @Override
    }
    builder.append(Arrays.toString(engine.getEnabledProtocols()));
        fireProtocolNegotiationEvent(ctx);
        if (handshakeCompleteRunnable.isPresent()) {
        ProtocolNegotiationEvent protocolNegotiationEvent = (ProtocolNegotiationEvent) evt;
          .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.NONE)
 * Common {@link ProtocolNegotiator}s used by gRPC.
  }
  public static FromChannelCredentialsResult from(ChannelCredentials creds) {
      return peerHost;

          return FromServerCredentialsResult.error(
      Preconditions.checkNotNull(callCreds, "callCreds");
      if (tlsCreds.getKeyManagers() != null) {
    } else if (JettyTlsUtil.isJettyAlpnConfigured()) {
        log.log(Level.FINE, "Exception building SslContext", ex);
      @Override
    @Override public int getDefaultPort() {
    String host;
  /**
    Preconditions.checkNotNull(sslContext, "sslContext");
        builder.trustManager(new FixedTrustManagerFactory(trustManagers));
import io.grpc.Status;
        }
  }

    class ProxyNegotiator implements ProtocolNegotiator {
      NettyChannelCredentials nettyCreds = (NettyChannelCredentials) creds;
    }
    public TlsProtocolNegotiatorClientFactory(SslContext sslContext,
}
      Security security = new Security(new Tls(session));
  }
      implements ProtocolNegotiator.ServerFactory {
  @VisibleForTesting
        return new ProxyProtocolNegotiationHandler(
  }
        sslContext = builder.build();
  }
    } else {
    return new ProtocolNegotiator() {
          logSslEngineDetails(Level.FINE, ctx, "TLS negotiation failed for new client.", null);
        CallCredentials creds, String error) {

  }

   * Waits for the channel to be active, and then installs the next Handler.  Using this allows
    private Executor executor;
          TlsServerCredentials.Feature.MTLS, TlsServerCredentials.Feature.CUSTOM_MANAGERS);
      this.error = error;
import java.net.URI;
   */
    private final int port;
        ctx.pipeline().replace(ctx.name(), null, next);
      public void close() {
import io.grpc.CompositeChannelCredentials;
  @VisibleForTesting
      }
    Http2UpgradeAndGrpcHandler(String authority, GrpcHttp2ConnectionHandler next) {
      } else if (tlsCreds.getPrivateKey() != null) {
      ctx.pipeline().addBefore(ctx.name(), /* name= */ null, nettyProxyHandler);

    }
    public String getPeerHost() {
          tlsCreds.incomprehensible(understoodServerTlsFeatures);
    private final String peerHost;
import io.netty.handler.codec.http.HttpClientUpgradeHandler;

import io.netty.handler.ssl.SslContext;
   */
      ctx.pipeline().replace(ctx.name(), /* newName= */ null, next);
      this.sslContext = Preconditions.checkNotNull(sslContext, "sslContext");
              "Failed protocol negotiation: Unable to find compatible protocol"));
        builder.trustManager(new FixedTrustManagerFactory(tlsCreds.getTrustManagers()));

        case REQUIRE:
import com.google.common.base.Preconditions;
        SocketAddress address,
      ObjectPool<? extends Executor> executorPool, Optional<Runnable> handshakeCompleteRunnable,
   * may happen immediately, even before the TLS Handshake is complete.

import java.security.KeyStore;
      if (!incomprehensible.isEmpty()) {
        return FromChannelCredentialsResult.error(
      negotiationLogger.log(ChannelLogLevel.INFO, "{0} completed", negotiatorName);
import io.grpc.internal.ObjectPool;
      this.x509ExtendedTrustManager = x509ExtendedTrustManager;
   * even before it is active.
      } catch (SSLException | GeneralSecurityException ex) {
          .build();
      HttpClientCodec httpClientCodec = new HttpClientCodec();
      }
  @Nullable
        }
    }
import io.netty.handler.proxy.HttpProxyHandler;
        }
    private final ChannelHandler next;
    @Override
      return Utils.HTTP;

      Security security = new Security(new Tls(session));
      protocolNegotiationEventReceived = true;
      // Still propagate channelActive to the new handler.

        return scheme;
import io.grpc.ServerCredentials;
      @Override

  /**
          new DefaultHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.GET, "/");
          TrustManagerFactory tmf = TrustManagerFactory.getInstance(
          new Http2UpgradeAndGrpcHandler(grpcHandler.getAuthority(), grpcHandler);
    builder.append("\nSSLEngine Details: [\n");
        replaceOnActive(ctx);
    private final String negotiatorName;
    ServerTlsHandler(ChannelHandler next,
    }

  @VisibleForTesting
      return FromChannelCredentialsResult.error(error.substring(2));
      this.negotiatorName = getClass().getSimpleName().replace("Handler", "");

       */
        super.userEventTriggered(ctx, evt);
      return FromServerCredentialsResult.negotiator(nettyCreds.getNegotiator());
      final ObjectPool<? extends Executor> executorPool) {
      HttpClientUpgradeHandler upgrader =
      } else {
        this.executor = this.executorPool.getObject();
          break;
    }
   * <p>Additionally, each handler may fire a {@link ProtocolNegotiationEvent PNE} just after
    }
  /**
      this.negotiationLogger = next.getNegotiationLogger();
          Throwable t = handshakeEvent.cause();
      return tls(sslContext, x509ExtendedTrustManager);
import javax.net.ssl.SSLException;
    PlaintextHandler(ChannelHandler next, ChannelLogger negotiationLogger) {
      SSLParameters sslParams = sslEngine.getSSLParameters();

      }
      } // else use system default
      SSLEngine sslEngine = sslContext.newEngine(ctx.alloc());
    @IgnoreJRERequirement
   * Returns a {@link ProtocolNegotiator} that ensures the pipeline is set up so that TLS will
      if (userName == null || password == null) {
      ctx.pipeline().addBefore(ctx.name(), /* name= */ null, this.executor != null
    }
              .set(GrpcAttributes.ATTR_AUTHORITY_VERIFIER, (authority) -> Status.OK)
  private static RuntimeException unavailableException(String msg) {
   */
        error.append(result.error);
      EnumSet.of(
    } else {
      ctx.fireUserEventTriggered(pne);
   * 1.  {@link ProtocolNegotiator#newHandler() PN.H}, created.
import io.grpc.internal.GrpcAttributes;
import io.grpc.ChannelLogger;
   * Returns a {@link io.netty.channel.ChannelHandler} that ensures that the {@code handler} is
   */

            t = Status.UNAVAILABLE

      return activeHandler;
      public AsciiString scheme() {
          "Unsupported credential type: " + creds.getClass().getName());

import java.util.Arrays;
            new ByteArrayInputStream(tlsCreds.getPrivateKey()),
      }
    }
      // To keep their own reference to executor from executorPool, we use an extra (unused)
    private final String peerHost;
  public static ProtocolNegotiator plaintext() {
            propagateTlsComplete(ctx, handler.engine().getSession());
      if (!incomprehensible.isEmpty()) {
  public static ProtocolNegotiator httpProxy(final SocketAddress proxyAddress,
      return FromServerCredentialsResult.negotiator(serverTlsFactory(sslContext));
import io.netty.util.AsciiString;
        authority = sni;
      ChannelHandler upgradeHandler =
    protected final ProtocolNegotiationEvent getProtocolNegotiationEvent() {
    @Override

    }
    @Override

        sslEngine = sslContext.newEngine(ctx.alloc());
      ctx.pipeline().addBefore(ctx.name(), null, upgrader);
   * 4.  [Tail], WBAEH, WUAH, [Head]
    public static FromChannelCredentialsResult negotiator(

    public TlsProtocolNegotiatorServerFactory(SslContext sslContext) {
  /**
    private final ChannelHandler next;
      return new FromChannelCredentialsResult(
    protected void protocolNegotiationEventTriggered(ChannelHandlerContext ctx) {
  private static final Logger log = Logger.getLogger(ProtocolNegotiators.class.getName());
   *
      if (protocolNegotiationEventReceived) {
        authority = null;
      return FromServerCredentialsResult.error(
import io.grpc.CallCredentials;
import io.netty.handler.codec.http.DefaultHttpRequest;
  /*
    SSLEngine engine = sslHandler.engine();
      switch (tlsCreds.getClientAuth()) {
        ChannelLogger negotiationLogger) {
      builder.append(" (").append(OpenSsl.versionString()).append("), ");
import javax.net.ssl.TrustManager;
   */
                  new ByteArrayInputStream(tlsCreds.getRootCertificates())));
    private final X509TrustManager x509ExtendedTrustManager;
   */
    }
      } else {
      TlsChannelCredentials tlsCreds = (TlsChannelCredentials) creds;
        this.host = hostPort.host;
      this.x509TrustManager = x509TrustManager;
      }
   * 3.  [Tail], WBAEH, IH, [Head]
      return Utils.HTTP;

  static final class PlaintextProtocolNegotiatorClientFactory
   */
    @Nullable private final HttpHeaders httpHeaders;
    protected void userEventTriggered0(ChannelHandlerContext ctx, Object evt) throws Exception {
      ctx.writeAndFlush(upgradeTrigger).addListener(
    return new PlaintextUpgradeProtocolNegotiator();
                (X509TrustManager) x509ExtendedTrustManager));
import java.net.SocketAddress;
      implements ProtocolNegotiator.ClientFactory {
      fireProtocolNegotiationEvent(ctx);
      return pne;
        authority = grpcHandler.getAuthority();
      super.channelActive(ctx);
  }
    protected final void replaceProtocolNegotiationEvent(ProtocolNegotiationEvent pne) {
        }
    public static FromServerCredentialsResult error(String error) {
    @Override
      }
          }
        SslContext sslContext,
   *

      }
        SslHandler sslHandler = ctx.pipeline().get(SslHandler.class);
      public AsciiString scheme() {
      return FromChannelCredentialsResult.negotiator(nettyCreds.getNegotiator());
      return plaintext();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        ChannelLogger negotiationLogger = http2Handler.getNegotiationLogger();
    private final X509TrustManager x509ExtendedTrustManager;
    public GrpcNegotiationHandler(GrpcHttp2ConnectionHandler next) {
    public ClientTlsProtocolNegotiator(SslContext sslContext,
  }

      // This method is not normally called, because we use httpProxy on a per-connection basis in
 * limitations under the License.
  }
import io.netty.handler.codec.http.HttpVersion;
      if (ctx.channel().isActive()) {
            "TLS features not understood: " + incomprehensible);
    boolean protocolNegotiationEventReceived;
        callCreds = new CompositeCallCredentials(this.callCredentials, callCreds);
    public final void handlerAdded(ChannelHandlerContext ctx) throws Exception {
      if (evt instanceof ProtocolNegotiationEvent) {
    }
          break;
    public final void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
            // On channelInactive(), SslHandler creates its own ClosedChannelException and
        }
    }
          handshakeCompleteRunnable.get().run();
      this.x509ExtendedTrustManager = x509ExtendedTrustManager;
import com.google.common.base.Optional;

      // for every connection.
import io.grpc.internal.GrpcUtil;
    builder.append("\n    Enabled ciphers=");
      // no-op
  }
    return new PlaintextProtocolNegotiator();

      return serverPlaintext();
  public static ProtocolNegotiator.ClientFactory plaintextUpgradeClientFactory() {
        x509ExtendedTrustManager, sni);
import io.grpc.InternalChannelz.Security;
      }
    @Override
      Set<TlsServerCredentials.Feature> incomprehensible =
      replaceProtocolNegotiationEvent(existingPne.withAttributes(attrs));

      X509TrustManager x509ExtendedTrustManager) {
import io.grpc.ChannelCredentials;
    private void replaceOnActive(ChannelHandlerContext ctx) {
      negotiationLogger.log(ChannelLogLevel.INFO, "Http2Upgrade started");

          trustManagers = Arrays.asList(CertificateUtils.createTrustManager(
  static final class GrpcNegotiationHandler extends ChannelInboundHandlerAdapter {
      this.handshakeCompleteRunnable = handshakeCompleteRunnable;
  static final class PlaintextProtocolNegotiator implements ProtocolNegotiator {
      this.pne = Preconditions.checkNotNull(pne);
    private final GrpcHttp2ConnectionHandler next;
      Set<TlsChannelCredentials.Feature> incomprehensible =
    @ForOverride
      }

      X509TrustManager x509ExtendedTrustManager) {
    builder.append("\n    Want Client Auth: ");

        fireProtocolNegotiationEvent(ctx);
 * Copyright 2015 The gRPC Authors
    @Override

    builder.append(engine.getWantClientAuth());
   * Converts generic Map of headers to Netty's HttpHeaders.
          if (t instanceof ClosedChannelException) {
    }
    }


      super.handlerAdded(ctx);
    }
            Exception ex =
        case OPTIONAL:
    final AsciiString scheme = negotiator.scheme();
import io.grpc.InternalChannelz.Tls;
    @Override
   * 5.  [Tail], WBAEH, {@link GrpcNegotiationHandler}, [Head]
        throw new AssertionError("BUG! No key");

      upgradeTrigger.headers().add(HttpHeaderNames.HOST, authority);
      return sslEngine.getSSLParameters();
  }
          new PlaintextHandler(grpcNegotiationHandler, grpcHandler.getNegotiationLogger());
      this.negotiator = negotiator;

import io.netty.handler.codec.http.HttpMethod;
    private FromChannelCredentialsResult(ProtocolNegotiator.ClientFactory negotiator,
      checkState(this.pne != null, "previous protocol negotiation event hasn't triggered");

    } else if (creds instanceof InsecureChannelCredentials) {
      this.next = Preconditions.checkNotNull(next, "next");
      /*
      }
        nettyProxyHandler = new HttpProxyHandler(address, userName, password, httpHeaders);
  public static ProtocolNegotiator.ClientFactory plaintextClientFactory() {
   * Returns null if the map is null or empty.
    @VisibleForTesting
  }
            tlsCreds.getPrivateKeyPassword());
 *
          SslHandler handler = ctx.pipeline().get(SslHandler.class);
        if (!sslContext.applicationProtocolNegotiator().protocols().contains(
        }
   */

   * Adapts a {@link ProtocolNegotiationEvent} to the {@link GrpcHttp2ConnectionHandler}.
      return serverTls(sslContext, offloadExecutorPool);
import java.util.logging.Logger;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
      SslContextBuilder builder = GrpcSslContexts.forClient();
      this.negotiator = negotiator;
  }

          // Later handlers are expected to overwrite this.
   * be negotiated, the {@code handler} is added and writes to the {@link io.netty.channel.Channel}

      this.sslEngine = sslEngine;

   * This is due to the tight coupling between the upgrade handler and the HTTP/2 handler.

              "Unknown TlsServerCredentials.ClientAuth value: " + tlsCreds.getClientAuth());
    @Override
      }
      }
          trustManagers = tlsCreds.getTrustManagers();
    StringBuilder builder = new StringBuilder(msg);
          new PlaintextHandler(upgradeHandler, grpcHandler.getNegotiationLogger());
      } else if (evt == HttpClientUpgradeHandler.UpgradeEvent.UPGRADE_SUCCESSFUL) {

        FromServerCredentialsResult result = from(innerCreds);
import io.netty.handler.codec.http.HttpHeaderNames;
    } else if (creds instanceof CompositeChannelCredentials) {
    } else if (creds instanceof InsecureServerCredentials) {
    private final SslContext sslContext;
   * the pipeline small, and limits the interaction between handlers.
    private final ProtocolNegotiator protocolNegotiator;
        error.append(", ");
    private final SSLEngine sslEngine;
        HostPort hostPort = parseAuthority(authority);
      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler http2Handler) {
      port = uri.getPort();
  private ProtocolNegotiators() {
        negotiationLogger.log(ChannelLogLevel.INFO, "Http2Upgrade finished");
          x509ExtendedTrustManager);

      @Override
      this.negotiationLogger = Preconditions.checkNotNull(negotiationLogger, "negotiationLogger");
        default:
    public void close() {}
      this.callCredentials = creds;
 * you may not use this file except in compliance with the License.
   * this negotiator doesn't follow the pattern of "just one handler doing negotiation at a time."

import javax.net.ssl.SSLParameters;
import java.util.Map;
    return new HostPort(host, port);
    public FixedProtocolNegotiatorServerFactory(ProtocolNegotiator protocolNegotiator) {
      this.sslContext = Preconditions.checkNotNull(sslContext, "sslContext");
  public static ProtocolNegotiator serverTls(final SslContext sslContext,
    WaitUntilActiveHandler(ChannelHandler next, ChannelLogger negotiationLogger) {
   * be negotiated, the {@code handler} is added and writes to the {@link io.netty.channel.Channel}
              .build();
      return from(compCreds.getChannelCredentials())
      this.handshakeCompleteRunnable = handshakeCompleteRunnable;
        } else {

    }
    builder.append("\n    TLS Protocol: ");
    private void fireProtocolNegotiationEvent(ChannelHandlerContext ctx, SSLSession session) {
  static final class PlaintextUpgradeProtocolNegotiator implements ProtocolNegotiator {
    } else {
      if (tlsCreds.getKeyManagers() != null) {
    }
      this.sslContext = Preconditions.checkNotNull(sslContext, "sslContext");

      } else if (sni != null) {
    builder.append("\n]");
      final @Nullable String proxyPassword,

  @VisibleForTesting
    } else if (creds instanceof ChoiceServerCredentials) {
        ChannelHandler gnh = new GrpcNegotiationHandler(handler);
    private void propagateTlsComplete(ChannelHandlerContext ctx, SSLSession session) {
    }
      }
 * Unless required by applicable law or agreed to in writing, software
    SslEngineWrapper(SSLEngine sslEngine, String peerHost) {
        @Nullable String password,
    } else if (creds instanceof NettyChannelCredentials) {

    private final String sni;
      // reference here forces the executor to stay alive, which prevents it from being re-created
          return result;
            logSslEngineDetails(Level.FINER, ctx, "TLS negotiation succeeded.", null);
  public static ProtocolNegotiator.ServerFactory fixedServerFactory(
      if (handshakeCompleteRunnable.isPresent()) {
    private FromServerCredentialsResult(ProtocolNegotiator.ServerFactory negotiator, String error) {
        pne = (ProtocolNegotiationEvent) evt;
    }
            ctx.fireExceptionCaught(ex);
      this.peerHost = peerHost;
    public ProtocolNegotiator newNegotiator(ObjectPool<? extends Executor> offloadExecutorPool) {
  static final class HostPort {
        } else { // else use system default
            negotiationLogger);
    private final SslContext sslContext;
        HttpHeaders httpHeaders = toHttpHeaders(headers);
        if (!handshakeEvent.isSuccess()) {
        error.append(result.error);
      sslParams.setEndpointIdentificationAlgorithm("HTTPS");
   */
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
            CertificateUtils.getX509ExtendedTrustManager(trustManagers);
    if (creds instanceof TlsServerCredentials) {
        if (result.error == null) {

   * protocol negotiation.  Handlers should strongly consider extending this handler.

      executor = executorPool.getObject();
 *     http://www.apache.org/licenses/LICENSE-2.0
      }

      @Nullable Throwable t) {

      SslContextBuilder builder;
import io.netty.handler.ssl.SslHandshakeCompletionEvent;
  private static HttpHeaders toHttpHeaders(@Nullable Map<String, String> headers) {
      if (this.executorPool != null) {
    @Nullable private final String userName;
    protected void userEventTriggered0(ChannelHandlerContext ctx, Object evt) throws Exception {

        return FromServerCredentialsResult.error(
       * remote server, but rather it is used for other things like SSL Session caching.  When an
    private final String authority;
  @VisibleForTesting
   * A negotiator that only does plain text.
import io.netty.channel.ChannelHandlerContext;
    log.log(level, builder.toString(), t);
    @Override
      if ("".equals(sni)) {
        X509TrustManager x509TrustManager) {
      ChoiceServerCredentials choiceCreds = (ChoiceServerCredentials) creds;
              .contains(handler.applicationProtocol())) {
    }
      } catch (SSLException ex) {
    @Override
      builder.append("    Jetty NPN");
      port = -1;
      ctx.pipeline().addBefore(ctx.name(), null, httpClientCodec);

 * You may obtain a copy of the License at
      if (evt instanceof ProxyConnectionEvent) {
      // Trigger the HTTP/1.1 plaintext upgrade protocol by issuing an HTTP request
        builder = GrpcSslContexts.forServer(

        FromChannelCredentialsResult result = from(innerCreds);
import com.google.common.annotations.VisibleForTesting;
    protected void handlerAdded0(ChannelHandlerContext ctx) {
          authority, this.executor, negotiationLogger, handshakeCompleteRunnable, this,
            proxyAddress, httpHeaders, proxyUsername, proxyPassword, protocolNegotiationHandler,
            logSslEngineDetails(Level.FINE, ctx, "TLS negotiation failed.", ex);
        ClientTlsProtocolNegotiator clientTlsProtocolNegotiator,

   * 2.  [Tail], {@link WriteBufferingAndExceptionHandler WBAEH}, [Head]
import io.netty.handler.codec.http.DefaultHttpHeaders;

    @Override

  }
          trustManagers = Arrays.asList(tmf.getTrustManagers());
    }
      final @Nullable Map<String, String> headers, final @Nullable String proxyUsername,
      if (executorPool != null) {
          if (sslContext.applicationProtocolNegotiator().protocols()

   * may happen immediately, even before the TLS Handshake is complete.
    }
      Http2ClientUpgradeCodec upgradeCodec = new Http2ClientUpgradeCodec(next);
    public final String error;
   * @param executorPool a dedicated {@link Executor} pool for time-consuming TLS tasks
import io.grpc.InsecureChannelCredentials;

      ctx.fireUserEventTriggered(pne.withAttributes(attrs).withSecurity(security));
   */
      ChannelHandler grpcNegotiationHandler = new GrpcNegotiationHandler(grpcHandler);
    @Override public int getDefaultPort() {
    public String getPeerHost() {
        Optional<Runnable> handshakeCompleteRunnable,
          } else {
    private final Optional<Runnable> handshakeCompleteRunnable;
  static final class TlsProtocolNegotiatorClientFactory
import io.netty.handler.ssl.SslHandler;
    }
          break;
import javax.net.ssl.SSLEngine;

    private SSLEngine sslEngine;


    SslHandler sslHandler = ctx.pipeline().get(SslHandler.class);
      this.address = Preconditions.checkNotNull(address, "address");
  }
              TrustManagerFactory.getDefaultAlgorithm());
        checkState(pne == null, "pre-existing negotiation: %s < %s", pne, evt);
    @Override public int getDefaultPort() {
      if (authority != null) {
    }
      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler handler) {
   * Returns a {@link ProtocolNegotiator} that ensures the pipeline is set up so that TLS will
                .withCause(t)
import java.util.logging.Level;

    protected void protocolNegotiationEventTriggered(ChannelHandlerContext ctx) {
    }
      for (ServerCredentials innerCreds : choiceCreds.getCredentialsList()) {
    private final ChannelLogger negotiationLogger;

  /**
    builder.append(engine.getSession().getProtocol());

    Preconditions.checkNotNull(negotiator, "negotiator");
import io.grpc.ChoiceServerCredentials;

      } else {
   * once that handler's part of negotiation is complete.  This can be seen in the
          ? new SslHandler(sslEngine, false, this.executor)
    }
      StringBuilder error = new StringBuilder();
  /**
      builder.append("Version: 0x").append(Integer.toHexString(OpenSsl.version()));
      this.negotiationLogger = Preconditions.checkNotNull(negotiationLogger, "negotiationLogger");
   * other type of {@link ProtocolNegotiator} to continue negotiating protocol using proxy.
          builder.clientAuth(io.netty.handler.ssl.ClientAuth.OPTIONAL);
    FakeSslSession(String peerHost) {
/*
  static final class WaitUntilActiveHandler extends ProtocolNegotiationHandler {
    }
        ChannelHandler protocolNegotiationHandler = negotiator.newHandler(http2Handler);
    @Override

      ChannelHandler plaintextHandler =
          ctx.fireExceptionCaught(t);
  public static ProtocolNegotiator plaintextUpgrade() {
    }
  /**
        return FromChannelCredentialsResult.error(
            new ByteArrayInputStream(tlsCreds.getPrivateKey()),
      ChannelHandler plaintextHandler =
      }
            // WriteBufferingAndExceptionHandler
        ctx.fireExceptionCaught(unavailableException("HTTP/2 upgrade rejected"));
   * simplify the pipeline.   The pipeline should look like:
package io.grpc.netty;
    @ForOverride

import javax.net.ssl.X509TrustManager;
      }
    private Executor executor;
    private ProtocolNegotiationEvent pne;
      try {
      if (this.executorPool != null && this.executor != null) {
      return FromChannelCredentialsResult.negotiator(plaintextClientFactory());
    private final X509TrustManager x509TrustManager;
      host = uri.getHost();
 */

    Preconditions.checkNotNull(proxyAddress, "proxyAddress");

import io.netty.channel.ChannelFutureListener;
        throw new IllegalArgumentException(
    }

        final ObjectPool<? extends Executor> executorPool) {
    }
      return GrpcUtil.DEFAULT_PORT_PLAINTEXT;
   * @param executorPool a dedicated {@link Executor} pool for time-consuming TLS tasks
 *
      Attributes attrs = pne.getAttributes().toBuilder()
  private static final class FixedProtocolNegotiatorServerFactory
    builder.append(engine.getNeedClientAuth());
    public AsciiString scheme() {
    private ProtocolNegotiationEvent pne;

  /**
    final Executor executor;
      builder.append("ALPN supported: ").append(SslProvider.isAlpnSupported(SslProvider.OPENSSL));
      NettyServerCredentials nettyCreds = (NettyServerCredentials) creds;

  }
   * 6a. [Tail], WBAEH, {@link GrpcHttp2ConnectionHandler GHCH}, [Head]
  }
        super.userEventTriggered(ctx, evt);
      StringBuilder error = new StringBuilder();
          "Unsupported credential type: " + creds.getClass().getName());
  public static ProtocolNegotiator.ServerFactory serverPlaintextFactory() {
    final String host;
            new ByteArrayInputStream(tlsCreds.getCertificateChain()),
      this.sni = sni;
    }
    if (uri.getHost() != null) {
      this.host = host;
          logSslEngineDetails(Level.FINE, ctx, "TLS negotiation failed for new client.", null);
      for (ChannelCredentials innerCreds : choiceCreds.getCredentialsList()) {
  }
    }
          null, null, Preconditions.checkNotNull(error, "error"));
                                              X509TrustManager x509ExtendedTrustManager) {

import java.io.ByteArrayInputStream;
          : new SslHandler(sslEngine, false));
import java.util.Set;
            "Unable to create SslContext: " + ex.getMessage());
    protected void protocolNegotiationEventTriggered(ChannelHandlerContext ctx) {
      }
    return new TlsProtocolNegotiatorClientFactory(sslContext, x509ExtendedTrustManager);
  }
    private final Optional<Runnable> handshakeCompleteRunnable;
    }
    for (Map.Entry<String, String> entry : headers.entrySet()) {


        this.port = 0;


    protected void handlerAdded0(ChannelHandlerContext ctx) throws Exception {
      builder.append("    JDK9 ALPN");
    private ProtocolNegotiationEvent pne = ProtocolNegotiationEvent.DEFAULT;
          ctx.fireExceptionCaught(handshakeEvent.cause());
    @Override
import io.netty.handler.ssl.SslContextBuilder;
    private final SocketAddress address;
    @Override
      HttpProxyHandler nettyProxyHandler;
       * in would mean that the port might used under the assumption that it was correct.   By
      this.negotiatorName = negotiatorName;
   * <p>Typically, PN.H with be an instance of {@link InitHandler IH}, which is a trivial handler
      ChannelHandler gnh = new GrpcNegotiationHandler(grpcHandler);
    public ProxyProtocolNegotiationHandler(
      builder.append("    OpenSSL, ");
      if (evt instanceof SslHandshakeCompletionEvent) {
import javax.net.ssl.SSLSession;
import io.grpc.TlsServerCredentials;

      }
    builder.append("\n    Need Client Auth: " );
    public final CallCredentials callCredentials;
   * Returns a {@link ProtocolNegotiator} used for upgrading to HTTP/2 from HTTP/1.x.
  /**
          .build();
 * distributed under the License is distributed on an "AS IS" BASIS,
        builder = GrpcSslContexts.configure(SslContextBuilder.forServer(
      } else {
    }
  }
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
        X509TrustManager x509ExtendedTrustManager, String sni) {

    @Override
          .withCallCredentials(compCreds.getCallCredentials());
    public SSLParameters getSSLParameters() {
import io.grpc.internal.NoopSslSession;
    @Override
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
   */
    }
    @Override public ProtocolNegotiator newNegotiator() {
      } else {
    @Override
   * replacing itself.  Handlers should capture user events of type PNE, and re-trigger the events
      }
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
          .set(Grpc.TRANSPORT_ATTR_SSL_SESSION, session)
   */

    @Override
      ProtocolNegotiationEvent existingPne = getProtocolNegotiationEvent();
                sslHandler.applicationProtocol())) {
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
      if (evt instanceof ProtocolNegotiationEvent) {
  }
      return;

  }
  }
            // such exception is from channelInactive() and emulate the normal behavior of
  /**
import io.grpc.SecurityLevel;
  static final class ClientTlsProtocolNegotiator implements ProtocolNegotiator {



        negotiator.close();
          .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, ctx.channel().localAddress())
import io.grpc.ChoiceChannelCredentials;
      super(next, negotiationLogger);

      checkState(pne != null, "previous protocol negotiation event hasn't triggered");
      super(next, negotiationLogger);
    return Status.UNAVAILABLE.withDescription(msg).asRuntimeException();
    public static FromServerCredentialsResult negotiator(ProtocolNegotiator.ServerFactory factory) {

  private static final EnumSet<TlsChannelCredentials.Feature> understoodTlsFeatures =
      String authority;
    return new PlaintextUpgradeProtocolNegotiatorClientFactory();
        sslEngine = sslContext.newEngine(ctx.alloc(), host, port);
  }
      ChannelHandler cth = new ClientTlsHandler(gnh, sslContext,
    protected void userEventTriggered0(ChannelHandlerContext ctx, Object evt) throws Exception {
    public AsciiString scheme() {
        SslHandshakeCompletionEvent handshakeEvent = (SslHandshakeCompletionEvent) evt;
  static void logSslEngineDetails(Level level, ChannelHandlerContext ctx, String msg,
            // propagates it before the actual channelInactive(). So we assume here that any

import io.netty.channel.ChannelDuplexHandler;
      this.sslContext = Preconditions.checkNotNull(sslContext, "sslContext");
      Attributes attrs = existingPne.getAttributes().toBuilder()
      Attributes attrs = existingPne.getAttributes().toBuilder()
      return new WaitUntilActiveHandler(cth, negotiationLogger);
import io.netty.handler.ssl.SslProvider;
          return result;
   * subsequent handlers to assume the channel is active and ready to send.  Additionally, this a

    } else {
   * Acts as a combination of Http2Upgrade and {@link GrpcNegotiationHandler}.  Unfortunately,
  }
      implements ProtocolNegotiator.ClientFactory {
          ? new SslHandler(sslEngine, false, this.executor)
      @Override
        builder.keyManager(new FixedKeyManagerFactory(tlsCreds.getKeyManagers()));
      } else {
        return FromChannelCredentialsResult.negotiator(tlsClientFactory(builder.build(),
    @Nullable private final String password;
  static final class ProxyProtocolNegotiationHandler extends ProtocolNegotiationHandler {
      return FromServerCredentialsResult.negotiator(serverPlaintextFactory());
        error.append(", ");
        Executor executor, ChannelLogger negotiationLogger,
   * {@link ProtocolNegotiationEvent}, with the connection addresses.
        fireProtocolNegotiationEvent(ctx);
      }
  }
  /**
  static final class SslEngineWrapper extends NoopSslEngine {
      implements ProtocolNegotiator.ClientFactory {

  static final class TlsProtocolNegotiatorServerFactory
        super.userEventTriggered0(ctx, evt);
  public static FromServerCredentialsResult from(ServerCredentials creds) {
import io.netty.handler.proxy.ProxyConnectionEvent;
      this.next = Preconditions.checkNotNull(next, "next");
      this.protocolNegotiator =
      return protocolNegotiator;
  }
  static final class Http2UpgradeAndGrpcHandler extends ChannelInboundHandlerAdapter {
      } else {

                .withDescription("Connection closed while performing TLS negotiation")
    private final GrpcHttp2ConnectionHandler next;
      executor = null;
    }

    @Override
    public HostPort(String host, int port) {
import io.grpc.Grpc;

    }
      host = authority;
   * Create a server TLS handler for HTTP/2 capable of using ALPN/NPN.
   * replaces itself with a "next" handler once its part of negotiation is complete.  This keeps
          return;
      TlsServerCredentials tlsCreds = (TlsServerCredentials) creds;
import io.grpc.TlsChannelCredentials;
        if (result.error == null) {
    }
  public static ProtocolNegotiator serverTls(final SslContext sslContext) {
          Preconditions.checkNotNull(protocolNegotiator, "protocolNegotiator");
  }
      }
        }
      return null;

        return this;
  /**
  static final class FakeSslSession extends NoopSslSession {
        builder.keyManager(
      CompositeChannelCredentials compCreds = (CompositeChannelCredentials) creds;
    }
      ChannelLogger negotiationLogger = grpcHandler.getNegotiationLogger();
      replaceProtocolNegotiationEvent(existingPne.withAttributes(attrs));
      @Override
      }
      }
      // The handlers here can out-live the {@link ProtocolNegotiator}.
          builder.clientAuth(io.netty.handler.ssl.ClientAuth.REQUIRE);
      fireProtocolNegotiationEvent(ctx);
            protocolNegotiationEvent.getAttributes(), protocolNegotiationEvent.getSecurity());
    private final ObjectPool<? extends Executor> executorPool;
      }
   */
      @Override
  public static ProtocolNegotiator serverPlaintext() {
import java.security.GeneralSecurityException;

    return new ProxyNegotiator();
    @Override public ProtocolNegotiator newNegotiator() {
          .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY)
    }
    if (engine instanceof OpenSslEngine) {
        ChannelHandler next,
  @VisibleForTesting
  public static ProtocolNegotiator tls(SslContext sslContext,
      }
    if (executorPool != null) {

 *
    @Override
        if (tlsCreds.getTrustManagers() != null) {


    if (headers == null || headers.isEmpty()) {
          new HttpClientUpgradeHandler(httpClientCodec, upgradeCodec, /*maxContentLength=*/ 1000);
    }
    }
            "TLS features not understood: " + incomprehensible);
    HttpHeaders httpHeaders = new DefaultHttpHeaders();
      public void close() {
    @Override
import io.netty.handler.codec.http.HttpClientCodec;
import io.grpc.CompositeCallCredentials;
          return;
            tlsCreds.getPrivateKeyPassword());
          }
    }
        checkState(pne == null, "negotiation already started");

          .set(Grpc.TRANSPORT_ATTR_SSL_SESSION, session)
      implements ProtocolNegotiator.ServerFactory {
        ChannelHandler sth = new ServerTlsHandler(gnh, sslContext, executorPool);
      } else if (tlsCreds.getRootCertificates() != null) {

    builder.append(Arrays.toString(engine.getEnabledCipherSuites()));

    }
        ctx.pipeline().remove(ctx.name());
      ctx.pipeline().addBefore(ctx.name(), /* name= */ null, this.executor != null
  private static final class PlaintextUpgradeProtocolNegotiatorClientFactory
      } else {
    return new PlaintextProtocolNegotiatorClientFactory();
    public AsciiString scheme() {
    @Override
      return new FromChannelCredentialsResult(negotiator, callCreds, null);
    }

   * A Proxy handler follows {@link ProtocolNegotiationHandler} pattern. Upon successful proxy
      return Utils.HTTPS;
    boolean hasX509ExtendedTrustManager() {
      SslContext sslContext;
        replaceOnActive(ctx);
    protected ProtocolNegotiationHandler(ChannelHandler next, String negotiatorName,
      this.httpHeaders = httpHeaders;
    }
import io.grpc.InsecureServerCredentials;
    private Executor executor;
  }
          .set(GrpcAttributes.ATTR_AUTHORITY_VERIFIER, new X509AuthorityVerifier(
      this.port = port;
  }
    public FromChannelCredentialsResult withCallCredentials(CallCredentials callCreds) {
      this.sslContext = Preconditions.checkNotNull(sslContext, "sslContext");
import com.google.errorprone.annotations.ForOverride;
    builder.append(Arrays.toString(engine.getSupportedProtocols()));


   * Returns a {@link ProtocolNegotiator} that does HTTP CONNECT proxy negotiation.

        builder.trustManager(new ByteArrayInputStream(tlsCreds.getRootCertificates()));

      ChoiceChannelCredentials choiceCreds = (ChoiceChannelCredentials) creds;
    }

  /**

   * with IH and WUAH:
          executorPool.returnObject(executor);
    final int port;
    } else if (JettyTlsUtil.isJava9AlpnAvailable()) {
  @VisibleForTesting
    private final ChannelLogger negotiationLogger;
    public ProtocolNegotiator newNegotiator(ObjectPool<? extends Executor> offloadExecutorPool) {


      checkState(pne != null, "previous protocol negotiation event hasn't triggered");
      negotiationLogger.log(ChannelLogLevel.DEBUG, "{0} started", negotiatorName);
    public SSLSession getHandshakeSession() {
    public final ProtocolNegotiator.ServerFactory negotiator;
    if (creds instanceof TlsChannelCredentials) {
    };
        super.userEventTriggered(ctx, evt);
    public static FromChannelCredentialsResult error(String error) {
import io.netty.channel.ChannelHandler;
          .build();

      this.userName = userName;
      }
      }
  }
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
      ChannelHandler activeHandler = new WaitUntilActiveHandler(plaintextHandler,
import io.netty.channel.ChannelInboundHandlerAdapter;
    return new ClientTlsProtocolNegotiator(sslContext, executorPool, handshakeCompleteRunnable,
      this.executorPool = executorPool;
import javax.net.ssl.TrustManagerFactory;
      return new FromServerCredentialsResult(null, Preconditions.checkNotNull(error, "error"));
      if (host != null) {

    private final String host;
    if (!log.isLoggable(level)) {
        checkState(pne != null, "negotiation not yet complete");
   * ProtocolNegotiationHandler is a convenience handler that makes it easy to follow the rules for
    }
          builder.clientAuth(io.netty.handler.ssl.ClientAuth.NONE);
import javax.annotation.Nullable;
        List<TrustManager> trustManagers;
    int port;
    } else if (creds instanceof NettyServerCredentials) {
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
      return FromServerCredentialsResult.error(error.substring(2));
  /** A tuple of (host, port). */
        next.handleProtocolNegotiationCompleted(pne.getAttributes(), pne.getSecurity());
    }
      this.peerHost = peerHost;
                .asRuntimeException();
import java.util.concurrent.Executor;
  static final class ServerTlsHandler extends ChannelInboundHandlerAdapter {
        if (handshakeEvent.isSuccess()) {
  }
    }

      Attributes attrs = existingPne.getAttributes().toBuilder()
      } else if (evt == HttpClientUpgradeHandler.UpgradeEvent.UPGRADE_REJECTED) {
    }
      super(next, negotiationLogger);
      DefaultHttpRequest upgradeTrigger =
        next.handleProtocolNegotiationCompleted(
    }

   *
      return new FromServerCredentialsResult(Preconditions.checkNotNull(factory, "factory"), null);
      try {
    @Override
    }
   */
        nettyProxyHandler = new HttpProxyHandler(address, httpHeaders);

  }
              sslEngine, x509TrustManager))
    builder.append("\n    Application Protocol: ");
import io.netty.handler.ssl.OpenSslEngine;
          .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY)
   * 3.  [Tail], WBAEH, PN.H, [Head]
    URI uri = GrpcUtil.authorityToUri(Preconditions.checkNotNull(authority, "authority"));
    return serverTls(sslContext, null);

import io.netty.handler.codec.http2.Http2ClientUpgradeCodec;
      return GrpcUtil.DEFAULT_PORT_PLAINTEXT;
  }
        handshakeCompleteRunnable.get().run();
      if (tlsCreds.getTrustManagers() != null) {
        this.host = null;
        protocolNegotiationEventTriggered(ctx);
    @Override public ProtocolNegotiator newNegotiator() {
        pne = (ProtocolNegotiationEvent) evt;
   * {@link WaitUntilActiveHandler WUAH}, which waits until the channel is active.  Once active, it
        ObjectPool<? extends Executor> executorPool, Optional<Runnable> handshakeCompleteRunnable,
import static com.google.common.base.Preconditions.checkState;
import io.netty.handler.ssl.OpenSsl;
        case NONE:
    return new PlaintextProtocolNegotiatorServerFactory();
      replaceProtocolNegotiationEvent(existingPne.withAttributes(attrs).withSecurity(security));
      return new FromChannelCredentialsResult(
          TlsChannelCredentials.Feature.MTLS, TlsChannelCredentials.Feature.CUSTOM_MANAGERS);
  public static final class FromServerCredentialsResult {
   */
    }
  private static final EnumSet<TlsServerCredentials.Feature> understoodServerTlsFeatures =
          : new SslHandler(sslEngine, false));
    public final ProtocolNegotiator.ClientFactory negotiator;
      super.handlerAdded(ctx);
      return GrpcUtil.DEFAULT_PORT_SSL;
  public static final class FromChannelCredentialsResult {
   * connection, this handler will install {@code next} handler which should be a handler from
      EnumSet.of(

       * Implementation note: We pick -1 as the port here rather than deriving it from the
      } else if (tlsCreds.getPrivateKey() != null) {
/**
    @Override
        @Nullable String userName,
   * that can return the {@code scheme()} of the negotiation.  IH, and each handler after,
    } else if (creds instanceof ChoiceChannelCredentials) {

    }

    }
            "Unexpected error converting ServerCredentials to Netty SslContext", ex);
        return Utils.HTTPS;
        ProtocolNegotiator.ClientFactory factory) {
    } else if (JettyTlsUtil.isJettyNpnConfigured()) {
      sslEngine.setSSLParameters(sslParams);
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        return new WaitUntilActiveHandler(sth, handler.getNegotiationLogger());
      return new WaitUntilActiveHandler(plaintextHandler, grpcHandler.getNegotiationLogger());
    }
    @Override
      }
          ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
      }
    return new FixedProtocolNegotiatorServerFactory(negotiator);
    @Override
      this.password = password;
import io.grpc.Attributes;
      this.executor = executor;
  }
    return new PlaintextProtocolNegotiator();
        this.executorPool.returnObject(this.executor);

  }
  }
    }
      } else {
          ctx.fireExceptionCaught(unavailableException(
        TrustManager x509ExtendedTrustManager =
   * Create a server plaintext handler for gRPC.
  /**
    builder.append("\n    Supported ciphers=");
import io.grpc.internal.CertificateUtils;
      this.next = Preconditions.checkNotNull(next, "next");
   * Create a server TLS handler for HTTP/2 capable of using ALPN/NPN.
        ctx.pipeline().replace(ctx.name(), null, next);


      if (evt instanceof ProtocolNegotiationEvent) {

        if (executorPool != null && executor != null) {
    }
      this.next = Preconditions.checkNotNull(next, "next");
    }
      ProtocolNegotiationEvent existingPne = getProtocolNegotiationEvent();
    }
      } else {
  public static ProtocolNegotiator.ServerFactory serverTlsFactory(SslContext sslContext) {
