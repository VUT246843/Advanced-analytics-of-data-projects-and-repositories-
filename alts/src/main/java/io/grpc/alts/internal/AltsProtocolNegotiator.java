      lazyHandshakerChannel.close();

    private final LazyChannel lazyHandshakerChannel;

    }
        TsiHandshaker handshaker =
      new AsyncSemaphore(getAltsMaxConcurrentHandshakes());
     * Creates Negotiator Factory, which will either use the targetServiceAccounts and
    private static Attributes.Key<String> loadClusterNameAttrKey() {
      ChannelHandler thh = new TsiHandshakeHandler(
      } catch (URISyntaxException e) {
      return DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES;
  }
    public ProtocolNegotiator newNegotiator() {
   * ClientAltsProtocolNegotiatorFactory is a factory for doing client side negotiation of an ALTS
            "Unable to load xDS endpoint cluster name key, this may be expected", e);
import io.grpc.Status;
    @Override
    /** Returns the cached channel to the channel pool. */
    public AsciiString scheme() {

          gnh, nettyHandshaker, new AltsHandshakeValidator(), handshakeSemaphore,
  }
/**
    private final LazyChannel lazyHandshakerChannel;
        ObjectPool<Channel> handshakerChannelPool) {
        return !CFE_CLUSTER_AUTHORITY_NAME.equals(uri.getHost())
    synchronized Channel get() {
      boolean isXdsDirectPath = false;
      }
        @Nullable String authority, ChannelLogger negotiationLogger) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Override
            grpcHandler.getEagAttributes().get(clusterNameAttrKey));
          new ClientTsiHandshakerFactory(targetServiceAccounts, lazyHandshakerChannel);
      }
  /** Channel created from a channel pool lazily. */
  static final class ServerAltsProtocolNegotiator implements ProtocolNegotiator {

      ObjectPool<Channel> handshakerChannelPool) {
    }
 *
 *

            "GRPC_ALTS_MAX_CONCURRENT_HANDSHAKES environment variable set to invalid value.");
          @Nullable String authority, ChannelLogger negotiationLogger) {
  private static final class AltsHandshakeValidator extends TsiHandshakeHandler.HandshakeValidator {
    @Override
              altsContext.getPeerRpcVersions());
      this.clusterNameAttrKey = clusterNameAttrKey;
          handshakerFactory.newHandshaker(grpcHandler.getAuthority(), negotiationLogger);
      if (effectiveMaxConcurrentHandshakes < 0) {
        TsiHandshakerFactory handshakerFactory, LazyChannel lazyHandshakerChannel) {
      TsiHandshaker handshaker =
      return 443;
    }
      }
              .build();
      implements InternalProtocolNegotiator.ClientFactory {
          RpcProtocolVersionsUtil.checkRpcProtocolVersions(

            new AltsHandshakerOptions(RpcProtocolVersionsUtil.getRpcProtocolVersions()),
 * you may not use this file except in compliance with the License.


      // Checks peer Rpc Protocol Versions in the ALTS auth context. Fails the connection if
      if (clusterNameAttrKey != null) {
    }
            handshakerFactory.newHandshaker(grpcHandler.getAuthority(), negotiationLogger); 
    }
    private final ImmutableList<String> targetServiceAccounts;
import java.util.List;
  @VisibleForTesting
      }
          negotiationLogger);
      if (channel != null) {
        SslContext sslContext,
        new ServerTsiHandshakerFactory(), lazyHandshakerChannel);
      ChannelLogger negotiationLogger = grpcHandler.getNegotiationLogger();
    @Override
            "Unable to load xDS endpoint cluster name key, this may be expected", e);
    public void close() {
      ChannelHandler thh = new TsiHandshakeHandler(
    final LazyChannel lazyHandshakerChannel = new LazyChannel(handshakerChannelPool);
 * limitations under the License.
import io.grpc.netty.GrpcHttp2ConnectionHandler;
          sslContext,
import io.grpc.netty.InternalProtocolNegotiators;
    static Attributes.Key<String> clusterNameAttrKey = loadClusterNameAttrKey();
import io.grpc.ChannelLogger;
      if (clusterName == null) {
      "GRPC_ALTS_MAX_CONCURRENT_HANDSHAKES";
        return true;
import io.netty.util.AsciiString;
      ChannelHandler securityHandler;
      lazyHandshakerChannel.close();
      Attributes.Key.create("internal:AUTH_CONTEXT_KEY");


  @Grpc.TransportAttr
        List<String> targetServiceAccounts,
 * Unless required by applicable law or agreed to in writing, software
        logger.log(Level.FINE,
    }
    }
                + altsContext.getPeerRpcVersions();
    private final ObjectPool<Channel> channelPool;
        ObjectPool<Channel> handshakerChannelPool,
        NettyTsiHandshaker nettyHandshaker = new NettyTsiHandshaker(handshaker);

        channel = channelPool.returnObject(channel);
        isXdsDirectPath = isDirectPathCluster(
    /**
        securityHandler = new TsiHandshakeHandler(
    @VisibleForTesting

      implements InternalProtocolNegotiator.ClientFactory {
import io.netty.channel.ChannelHandler;
 *     http://www.apache.org/licenses/LICENSE-2.0
     */

   */
    public AsciiString scheme() {

    }
  }
  private static final class ClientTsiHandshakerFactory implements TsiHandshakerFactory {
  private static final class ClientAltsProtocolNegotiator implements ProtocolNegotiator {

            "Unable to load xDS endpoint cluster name key, this may be expected", e);
  static final String ALTS_MAX_CONCURRENT_HANDSHAKES_ENV_VARIABLE =
package io.grpc.alts.internal;
      if (isXdsDirectPath) {
    }
      return new GoogleDefaultProtocolNegotiator(
      this.channelPool = checkNotNull(channelPool, "channelPool");
    ServerAltsProtocolNegotiator(
    }
      ChannelHandler gnh = InternalProtocolNegotiators.grpcNegotiationHandler(grpcHandler);
     * handshakerChannelPool, or the sslContext.

    final class ServerTsiHandshakerFactory implements TsiHandshakerFactory {
    @Override
  public static final Attributes.Key<TsiPeer> TSI_PEER_KEY =
import io.grpc.InternalChannelz.OtherSecurity;
    public AsciiString scheme() {
import io.grpc.internal.ObjectPool;
            negotiationLogger);
    private final ImmutableList<String> targetServiceAccounts;
        ImmutableList<String> targetServiceAccounts,
        return true; // Shouldn't happen, but assume ALTS.
/*
    synchronized void close() {
      return SCHEME;
          new Security(new OtherSecurity("alts", Any.pack(altsContext.context))));
  static int getAltsMaxConcurrentHandshakes(String altsMaxConcurrentHandshakes) {
    }
  public static final class GoogleDefaultProtocolNegotiatorFactory
import java.net.URISyntaxException;
        ImmutableList<String> targetServiceAccounts, ObjectPool<Channel> handshakerChannelPool) {

 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.protobuf.Any;
    @Override

      if (clusterName.startsWith(DIRECT_PATH_SERVICE_CFE_CLUSTER_PREFIX)) {
      Attributes.Key<String> key = null;
            negotiationLogger);
      }
    try {
      TsiHandshaker handshaker =
import io.grpc.SecurityLevel;
 * You may obtain a copy of the License at
    }
import static com.google.common.base.Preconditions.checkNotNull;
      lazyHandshakerChannel.close();

      }
      try {
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
          handshakerFactory.newHandshaker(/* authority= */ null, negotiationLogger);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      this.lazyHandshakerChannel = new LazyChannel(handshakerChannelPool);
    }
          new AltsClientOptions.Builder()
      } catch (ClassNotFoundException e) {
    @Override
    }
import com.google.common.collect.ImmutableList;

        throw Status.UNAVAILABLE.withDescription(errorMessage).asRuntimeException();
      this.handshakerChannelPool = checkNotNull(handshakerChannelPool, "handshakerChannelPool");

  public static final class ClientAltsProtocolNegotiatorFactory
      }
          negotiationLogger);

      this.lazyHandshakerChannel = checkNotNull(lazyHandshakerChannel, "lazyHandshakerChannel");
      }
  public static ProtocolNegotiator serverAltsProtocolNegotiator(
  static final class LazyChannel {
    private final SslContext sslContext;

      this.handshakerFactory = checkNotNull(handshakerFactory, "handshakerFactory");
import io.grpc.InternalChannelz.Security;
     * channel.
      if (channel == null) {

   * Creates a protocol negotiator for ALTS on the server side.
              .setTargetName(authority)
public final class AltsProtocolNegotiator {
      } catch (NoSuchFieldException e) {
              RpcProtocolVersionsUtil.getRpcProtocolVersions(),

      ChannelHandler wuah = InternalProtocolNegotiators.waitUntilActiveHandler(thh,
      this.handshakerChannelPool = checkNotNull(handshakerChannelPool, "handshakerChannelPool");
        URI uri = new URI(clusterName);
      RpcVersionsCheckResult checkResult =
    public void close() {
      this.targetServiceAccounts = checkNotNull(targetServiceAccounts, "targetServiceAccounts");
      AltsInternalContext altsContext = (AltsInternalContext) peerObject;
import io.grpc.Attributes;
  @Grpc.TransportAttr
  }
          SecurityLevel.PRIVACY_AND_INTEGRITY,
    private final LazyChannel lazyHandshakerChannel;
    }
    return new ServerAltsProtocolNegotiator(
        return AltsTsiHandshaker.newServer(
    @VisibleForTesting
 * See the License for the specific language governing permissions and
      ChannelHandler gnh = InternalProtocolNegotiators.grpcNegotiationHandler(grpcHandler);
    public ClientAltsProtocolNegotiatorFactory(
      return AltsTsiHandshaker.newClient(

import io.grpc.Grpc;

      @Override
    private final TsiHandshakerFactory handshakerFactory;
      ChannelHandler gnh = InternalProtocolNegotiators.grpcNegotiationHandler(grpcHandler);
    return getAltsMaxConcurrentHandshakes(

      if (!clusterName.startsWith("xdstp:")) {
        // If authority AND path match our CFE checks, use TLS; otherwise use ALTS.
     */
        securityHandler = InternalProtocolNegotiators.clientTlsHandler(
      this.sslContext = checkNotNull(sslContext, "sslContext");
    }
    private final ObjectPool<Channel> handshakerChannelPool;
    private final TsiHandshakerFactory handshakerFactory;
      }
 * security on the wire, similar to Netty's {@code SslHandler}.
        Class<?> klass = Class.forName("io.grpc.xds.InternalXdsAttributes");
    }
            || !uri.getPath().startsWith(CFE_CLUSTER_RESOURCE_NAME_PREFIX);
          negotiationLogger);
          targetServiceAccounts,
  }
  /**
 * A gRPC {@link ProtocolNegotiator} for ALTS. This class creates a Netty handler that provides ALTS
    } catch (NumberFormatException e) {
    public GoogleDefaultProtocolNegotiatorFactory(
      return DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES;
    private final Attributes.Key<String> clusterNameAttrKey;
  private static final Logger logger = Logger.getLogger(AltsProtocolNegotiator.class.getName());
      logger.finest("ALTS Server ProtocolNegotiator Closed");

  private AltsProtocolNegotiator() {}
    public SecurityDetails validatePeerObject(Object peerObject) throws GeneralSecurityException {
        assert authority == null;
        System.getenv(ALTS_MAX_CONCURRENT_HANDSHAKES_ENV_VARIABLE));
      return SCHEME;
  /**
        key = (Attributes.Key<String>) klass.getField("ATTR_CLUSTER_NAME").get(null);
    @Nullable
      }
      return key;
import io.grpc.Channel;
      this.handshakerFactory =
      this.handshakerFactory =
      return effectiveMaxConcurrentHandshakes;
    public TsiHandshaker newHandshaker(
  private static final AsciiString SCHEME = AsciiString.of("https");
    private final SslContext sslContext;
import io.grpc.alts.internal.RpcProtocolVersionsUtil.RpcVersionsCheckResult;
        return DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES;
    @Override
  }
      NettyTsiHandshaker nettyHandshaker = new NettyTsiHandshaker(handshaker);
      } catch (IllegalAccessException e) {
  private static int getAltsMaxConcurrentHandshakes() {
        logger.warning(
    @Override
      return wuah;
    ClientAltsProtocolNegotiator(

      ChannelLogger negotiationLogger = grpcHandler.getNegotiationLogger();

            HandshakerServiceGrpc.newStub(lazyHandshakerChannel.get()),
      Attributes.Key.create("internal:TSI_PEER");
          handshakerChannelPool,
  private static final class GoogleDefaultProtocolNegotiator implements ProtocolNegotiator {
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;

      return wuah;
    public int getDefaultPort() {
    }
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
import java.util.logging.Logger;
          negotiationLogger);
  @VisibleForTesting static final int DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES = 32;
    private final TsiHandshakerFactory handshakerFactory;
    }
}
    }
import com.google.common.annotations.VisibleForTesting;
            gnh, sslContext, grpcHandler.getAuthority(), negotiationLogger);
      ChannelHandler wuah = InternalProtocolNegotiators.waitUntilActiveHandler(securityHandler,

  /**
    @VisibleForTesting
  private static final String CFE_CLUSTER_RESOURCE_NAME_PREFIX =
  }
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
   * A Protocol Negotiator factory which can switch between ALTS and TLS based on EAG Attrs.
        @Nullable Attributes.Key<String> clusterNameAttrKey) {
  public static final Attributes.Key<Object> AUTH_CONTEXT_KEY =
    GoogleDefaultProtocolNegotiator(
  @VisibleForTesting
          handshakerChannelPool);
    private final ObjectPool<Channel> handshakerChannelPool;
          new ClientTsiHandshakerFactory(targetServiceAccounts, lazyHandshakerChannel);

      }
              .setRpcProtocolVersions(RpcProtocolVersionsUtil.getRpcProtocolVersions())
  }
        logger.log(Level.FINE,
              .setTargetServiceAccounts(targetServiceAccounts)

    if (altsMaxConcurrentHandshakes == null) {

      this.targetServiceAccounts = ImmutableList.copyOf(targetServiceAccounts);
import io.grpc.netty.InternalProtocolNegotiator;


      return 443;
          negotiationLogger);
import java.util.logging.Level;
    }
      return new SecurityDetails(
    }
   */


          gnh, nettyHandshaker, new AltsHandshakeValidator(), handshakeSemaphore,

    private final ImmutableList<String> targetServiceAccounts;
    private final LazyChannel lazyHandshakerChannel;
      "/envoy.config.cluster.v3.Cluster/google_cfe_";
  }
    @Override
    LazyChannel(ObjectPool<Channel> channelPool) {
      this.lazyHandshakerChannel = new LazyChannel(handshakerChannelPool);

        return false;

        channel = channelPool.getObject();
          "GRPC_ALTS_MAX_CONCURRENT_HANDSHAKES environment variable set to invalid value.");
        return false;
            "Local Rpc Protocol Versions "
          HandshakerServiceGrpc.newStub(lazyHandshakerChannel.get()),
      return SCHEME;
import javax.annotation.Nullable;
      }
    }
      return new ClientAltsProtocolNegotiator(
    }
    @Override
    }
  }
  }
        SslContext sslContext) {
      return wuah;
 */
// TODO(carl-mastrangelo): rename this AltsProtocolNegotiators.
import java.net.URI;
        ObjectPool<Channel> handshakerChannelPool,
    }

      logger.finest("ALTS Server ProtocolNegotiator Closed");
 */
    @Override

      this.targetServiceAccounts = ImmutableList.copyOf(targetServiceAccounts);
        List<String> targetServiceAccounts,
      return channel;
      logger.warning(
  private static final String DIRECT_PATH_SERVICE_CFE_CLUSTER_PREFIX = "google_cfe_";
      ChannelHandler wuah = InternalProtocolNegotiators.waitUntilActiveHandler(thh,
                + RpcProtocolVersionsUtil.getRpcProtocolVersions()
          negotiationLogger);
      if (!checkResult.getResult()) {
    public int getDefaultPort() {
    }
    @Nullable
      try {
        logger.log(Level.FINE,
      } else {
import io.netty.handler.ssl.SslContext;
  @VisibleForTesting
      NettyTsiHandshaker nettyHandshaker = new NettyTsiHandshaker(handshaker);
    @Override
        String errorMessage =
          targetServiceAccounts,
 * Copyright 2018 The gRPC Authors
      this.sslContext = checkNotNull(sslContext, "checkNotNull");
import java.security.GeneralSecurityException;
      this.lazyHandshakerChannel = checkNotNull(lazyHandshakerChannel, "lazyHandshakerChannel");

     * If channel is null, gets a channel from the channel pool, otherwise, returns the cached
          clusterNameAttrKey);
   */
    /**

          handshakerOptions,
    @SuppressWarnings("unchecked")

 *
      AltsClientOptions handshakerOptions =
    private Channel channel;
      ChannelLogger negotiationLogger = grpcHandler.getNegotiationLogger();
      public TsiHandshaker newHandshaker(
    public ProtocolNegotiator newNegotiator() {
    }
      // Rpc Protocol Versions mismatch.
      "traffic-director-c2p.xds.googleapis.com";
    @Override
    @Nullable

    }
                + " are not compatible with peer Rpc Protocol Versions "
      int effectiveMaxConcurrentHandshakes = Integer.parseInt(altsMaxConcurrentHandshakes);
    @Override
            gnh, nettyHandshaker, new AltsHandshakeValidator(), handshakeSemaphore,
  private static final AsyncSemaphore handshakeSemaphore =
        ImmutableList<String> targetServiceAccounts, LazyChannel lazyHandshakerChannel) {
  private static final String CFE_CLUSTER_AUTHORITY_NAME =
    public void close() {
    private boolean isDirectPathCluster(String clusterName) {
    ClientTsiHandshakerFactory(
   * channel.

