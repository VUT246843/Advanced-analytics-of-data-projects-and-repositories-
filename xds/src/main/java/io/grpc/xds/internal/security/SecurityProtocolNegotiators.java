      this.grpcHandler = grpcHandler;
  @VisibleForTesting
      }
    }

import java.security.cert.CertStoreException;
              ctx.pipeline().addAfter(ctx.name(), null, handler);
    }
                  new ServerSecurityHandler(
  private static final class ServerSecurityProtocolNegotiator implements ProtocolNegotiator {
  /** Attribute key for SslContextProviderSupplier (used from client) for a subchannel. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            GrpcHttp2ConnectionHandler grpcHandler,
              ctx.pipeline().remove(this);
              new Object[]{ctx.channel().remoteAddress(), ctx.channel().localAddress()});
    @Override

          return;
                  new Object[]{grpcHandler.getAuthority(), ctx.name()});
      this.fallbackProtocolNegotiator = fallbackProtocolNegotiator;
      checkNotNull(grpcHandler, "grpcHandler");
import io.grpc.Grpc;

      super(
            @Override
  private static final Logger logger
    }
              logger.log(


      this.sslContextProviderSupplier = sslContextProviderSupplier;
                  sslContextAndTm.getKey()).newHandler(grpcHandler);
      this.fallbackProtocolNegotiator = fallbackNegotiator;
          ctx.pipeline()
   * Returns a {@link InternalProtocolNegotiator.ClientFactory}.
              ctx.pipeline().remove(bufferReads);
  }
  static final class HandlerPickerHandler
import java.util.AbstractMap;
    @Override

          new ChannelHandlerAdapter() {
              ctx.fireExceptionCaught(throwable);
          return;
          logger.log(Level.FINE, "Using fallback credentials for connection from {0} to {1}",
import io.netty.channel.ChannelHandlerContext;

import io.netty.channel.ChannelHandler;
          },
              .replace(
  @VisibleForTesting
            }
import com.google.common.base.Strings;
      }
    protected void handlerAdded0(final ChannelHandlerContext ctx) {
                  "ClientSecurityHandler.updateSslContext authority={0}, ctx.name={1}",
  }
    @Override
              // Delegate rest of handshake to TLS handler
 * Unless required by applicable law or agreed to in writing, software
        autoSniSanValidationDoesNotApply = true;
      } else {
 * Copyright 2019 The gRPC Authors
          },
        SslContextProviderSupplier sslContextProviderSupplier = InternalProtocolNegotiationEvent
  public static final Attributes.Key<SslContextProviderSupplier>
      ctx.pipeline().addBefore(ctx.name(), null, bufferReads);
      = Logger.getLogger(SecurityProtocolNegotiators.class.getName());
                      sslContextAndTm.getKey(), sni, sslContextAndTm.getValue())
            public void updateSslContextAndExtendedX509TrustManager(
 * context.

      final BufferReadsHandler bufferReads = new BufferReadsHandler();
  public static final Attributes.Key<SslContextProviderSupplier>
    public void close() {}
    return new ServerFactory(fallbackNegotiator);
@VisibleForTesting

              ChannelHandler handler =
        @Nullable ProtocolNegotiator fallbackProtocolNegotiator) {
    @Override
          ctx.fireUserEventTriggered(pne);
            ctx.fireExceptionCaught(new CertStoreException("No certificate source found!"));
                  null,
      ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER =
      if (localSslContextProviderSupplier == null) {
    public ProtocolNegotiator newNegotiator(ObjectPool<? extends Executor> offloadExecutorPool) {
import io.grpc.internal.GrpcUtil;
    public ProtocolNegotiator newNegotiator() {
                AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm) {

      if (readComplete) {
    }
    }
    @Override

import io.grpc.netty.ProtocolNegotiationEvent;
import io.grpc.netty.InternalProtocolNegotiator;
              }
                  this,
    public ServerSecurityProtocolNegotiator(
  // Prevent instantiation.
              ctx.fireExceptionCaught(throwable);
    @Override
  }
          new ChannelHandlerAdapter() {

import io.grpc.Attributes;

            public void updateSslContextAndExtendedX509TrustManager(
      reads.add(msg);
import io.grpc.xds.EnvoyServerProtoData;
                  Level.FINEST,
        checkNotNull(
        super.userEventTriggered(ctx, evt);
    }
          fallbackProtocolNegotiator.newNegotiator(offloadExecutorPool));
        }

              // Delegate rest of handshake to TLS handler
      if (sniToUse.isEmpty()) {
  }
      ctx.pipeline().addBefore(ctx.name(), null, bufferReads);
      this.fallbackProtocolNegotiator = fallbackProtocolNegotiator;
      extends ChannelInboundHandlerAdapter {
        throws Exception {
    @Override
              + "for connection from {0} to {1}",
      return new ServerSecurityProtocolNegotiator(
    HandlerPickerHandler(
  static final class ServerSecurityHandler

      String sniToUse = upstreamTlsContext.getAutoHostSni()
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
import java.util.List;
      Attributes.Key.create("io.grpc.xds.internal.security.server.sslContextProviderSupplier");
  }
        super.channelReadComplete(ctx);
    }
      logger.log(Level.SEVERE, "exceptionCaught", cause);
      } else {
      this.sslContextProviderSupplier = sslContextProviderSupplier;
          new SslContextProvider.Callback(ctx.executor()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
                ctx.pipeline().remove(bufferReads);

 */
      ctx.fireExceptionCaught(cause);
      sni = sniToUse;
            }
            SslContextProviderSupplier sslContextProviderSupplier) {
      final BufferReadsHandler bufferReads = new BufferReadsHandler();
        }
                      grpcHandler, sslContextProviderSupplier));

                  InternalProtocolNegotiators.tls(
   * @param fallbackNegotiator protocol negotiator to use as fallback.
              ctx.pipeline().remove(this);
 * limitations under the License.
          extends InternalProtocolNegotiators.ProtocolNegotiationHandler {
      ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER =

      @Nullable InternalProtocolNegotiator.ServerFactory fallbackNegotiator) {
            @Override
        String endpointHostname) {
      logger.log(Level.SEVERE, "exceptionCaught", cause);
      @Nullable InternalProtocolNegotiator.ClientFactory fallbackNegotiator) {
    public void close() {}
          && !Strings.isNullOrEmpty(endpointHostname)
    private final GrpcHttp2ConnectionHandler grpcHandler;
    public int getDefaultPort() {
    @Nullable private final ProtocolNegotiator fallbackProtocolNegotiator;
                fireProtocolNegotiationEvent(ctx);
      super(
        GrpcHttp2ConnectionHandler grpcHandler,
            }
  public static InternalProtocolNegotiator.ServerFactory serverProtocolNegotiatorFactory(
      sslContextProviderSupplier.updateSslContext(
          autoSniSanValidationDoesNotApply);
    private ServerFactory(InternalProtocolNegotiator.ServerFactory fallbackNegotiator) {
    }
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
 * you may not use this file except in compliance with the License.
    public void channelReadComplete(ChannelHandlerContext ctx) {
      UpstreamTlsContext upstreamTlsContext = ((UpstreamTlsContext) tlsContext);

                AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm) {

  private static final class ServerFactory implements InternalProtocolNegotiator.ServerFactory {
import com.google.common.annotations.VisibleForTesting;
          if (fallbackProtocolNegotiator == null) {
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) {
      readComplete = true;

        GrpcHttp2ConnectionHandler grpcHandler,
      EnvoyServerProtoData.BaseTlsContext tlsContext = sslContextProviderSupplier.getTlsContext();

  }
          }, grpcHandler.getNegotiationLogger());
      this.grpcHandler = grpcHandler;
import javax.net.ssl.X509TrustManager;
                .getAttributes(pne).get(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER);
          ctx.pipeline()
        @Nullable ProtocolNegotiator fallbackProtocolNegotiator) {
          // handler but we don't have a next handler _yet_. So we "disable" superclass's behavior
    }
              }
            public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
            return;
              if (!ctx.isRemoved()) {
          new SslContextProvider.Callback(ctx.executor()) {

              ChannelHandler handler = InternalProtocolNegotiators.serverTls(
      this.fallbackProtocolNegotiator = fallbackProtocolNegotiator;

          }
      for (Object msg : reads) {
      SslContextProviderSupplier localSslContextProviderSupplier =
      this.fallbackProtocolNegotiator = fallbackNegotiator;
        autoSniSanValidationDoesNotApply = false;
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
          // superclass (InternalProtocolNegotiators.ProtocolNegotiationHandler) expects 'next'
import java.util.logging.Level;
    @Override
      if (evt instanceof ProtocolNegotiationEvent) {
  @Grpc.TransportAttr
  private SecurityProtocolNegotiators() {
    @Nullable private final ProtocolNegotiator fallbackProtocolNegotiator;
        } else {
import java.util.logging.Logger;

  }
      }
            public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
      }
          grpcHandler.getEagAttributes().get(ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER);
          // here and then manually add 'next' when we call fireProtocolNegotiationEvent()

  static final class ClientSecurityHandler
    String getSni() {
      return GrpcUtil.DEFAULT_PORT_SSL;
    @Override
          logger.log(Level.FINE, "No sslContextProviderSupplier found in filterChainMatch "

          sniToUse = grpcHandler.getAuthority();
    public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
    @VisibleForTesting
}
  private static final class ClientFactory implements InternalProtocolNegotiator.ClientFactory {
  }
/**
import static com.google.common.base.Preconditions.checkNotNull;
    }
            @Override
      return sni;
          // handler but we don't have a next handler _yet_. So we "disable" superclass's behavior
   *
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
 * You may obtain a copy of the License at
  }

      this.grpcHandler = checkNotNull(grpcHandler, "grpcHandler");

      checkNotNull(grpcHandler, "grpcHandler");
    }
    private final boolean autoSniSanValidationDoesNotApply;
    return new ClientFactory(fallbackNegotiator);


    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
            @Override
    @Override
import io.netty.util.AsciiString;

    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
    /** Constructor. */
  @VisibleForTesting
    private final GrpcHttp2ConnectionHandler grpcHandler;
      return new ClientSecurityProtocolNegotiator(fallbackProtocolNegotiator.newNegotiator());
    private final InternalProtocolNegotiator.ClientFactory fallbackProtocolNegotiator;
 * See the License for the specific language governing permissions and


    private boolean readComplete;
          // here and then manually add 'next' when we call fireProtocolNegotiationEvent()
import io.grpc.netty.GrpcHttp2ConnectionHandler;
    public AsciiString scheme() {
      ctx.fireExceptionCaught(cause);
    ServerSecurityHandler(
  private static final AsciiString SCHEME = AsciiString.of("http");
import java.util.concurrent.Executor;

    }
          ctx.fireUserEventTriggered(pne);
    }
              fireProtocolNegotiationEvent(ctx);
    }
    private final List<Object> reads = new ArrayList<>();
    }
/*
    @Override
      return new ClientSecurityHandler(grpcHandler, localSslContextProviderSupplier,
        return fallbackProtocolNegotiator.newHandler(grpcHandler);
import io.grpc.netty.InternalProtocolNegotiators;
import io.grpc.xds.internal.XdsInternalAttributes;
    ClientSecurityProtocolNegotiator(@Nullable ProtocolNegotiator fallbackProtocolNegotiator) {
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause)
        SslContextProviderSupplier sslContextProviderSupplier,
      Attributes.Key.create("io.grpc.xds.internal.security.SslContextProviderSupplier");
  public static InternalProtocolNegotiator.ClientFactory clientProtocolNegotiatorFactory(
   */
                      .newHandler(grpcHandler);
  @VisibleForTesting

    @Override

                  null,
    }
  /**
    }
    @Override
    }



    }
            }


      return SCHEME;
  }
          ? endpointHostname : upstreamTlsContext.getSni();
            }
      extends InternalProtocolNegotiators.ProtocolNegotiationHandler {
    private final InternalProtocolNegotiator.ServerFactory fallbackProtocolNegotiator;
  private static class BufferReadsHandler extends ChannelInboundHandlerAdapter {
              new Object[]{ctx.channel().remoteAddress(), ctx.channel().localAddress()});
    ClientSecurityHandler(
import javax.annotation.Nullable;

      sslContextProviderSupplier.updateSslContext(


 */
                  fallbackProtocolNegotiator.newHandler(grpcHandler));
 *     http://www.apache.org/licenses/LICENSE-2.0
      return SCHEME;
              if (ctx.isRemoved()) {
    private final GrpcHttp2ConnectionHandler grpcHandler;
    private final SslContextProviderSupplier sslContextProviderSupplier;
              .replace(
 *
          }, grpcHandler.getNegotiationLogger());
      // check if SslContextProviderSupplier was passed via attributes
      }
 *
        if (sslContextProviderSupplier == null) {
    }
    public AsciiString scheme() {

        if (CertificateUtils.useChannelAuthorityIfNoSniApplicable) {
    private final String sni;
import io.grpc.netty.InternalProtocolNegotiationEvent;
        super.channelRead(ctx, msg);
    @Override
import io.netty.channel.ChannelHandlerAdapter;
      return new HandlerPickerHandler(grpcHandler, fallbackProtocolNegotiator);
          // superclass (InternalProtocolNegotiators.ProtocolNegotiationHandler) expects 'next'




    @Override

import io.netty.handler.ssl.SslContext;
  }
            }
import java.util.ArrayList;
                ctx.pipeline().addAfter(ctx.name(), null, handler);
                return;

          grpcHandler.getEagAttributes().get(XdsInternalAttributes.ATTR_ADDRESS_NAME));

    @Nullable private final ProtocolNegotiator fallbackProtocolNegotiator;
import io.netty.channel.ChannelInboundHandlerAdapter;
            fallbackProtocolNegotiator, "No TLS config and no fallbackProtocolNegotiator!");
          false);

            @Override
import io.grpc.xds.internal.security.trust.CertificateUtils;
            public void onException(Throwable throwable) {
  static final class ClientSecurityProtocolNegotiator implements ProtocolNegotiator {
    }
    protected void handlerAdded0(final ChannelHandlerContext ctx) {
            public void onException(Throwable throwable) {
    @Override

    private final SslContextProviderSupplier sslContextProviderSupplier;
 *
    @VisibleForTesting

public final class SecurityProtocolNegotiators {
            @Override
                  this,
package io.grpc.xds.internal.security;
import io.grpc.internal.ObjectPool;
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
        ProtocolNegotiationEvent pne = (ProtocolNegotiationEvent)evt;
    private ClientFactory(InternalProtocolNegotiator.ClientFactory fallbackNegotiator) {

 * Provides client and server side gRPC {@link ProtocolNegotiator}s to provide the SSL
