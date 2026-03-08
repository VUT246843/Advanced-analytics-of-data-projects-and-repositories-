    if (eventLoopGroup != null) {
  }
   * @since 1.3.0

public final class NettyChannelBuilder extends ForwardingChannelBuilder2<NettyChannelBuilder> {

      protocolNegotiator.close();
  void setStatsRecordStartedRpcs(boolean value) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }

    return this;
  /**
      case PLAINTEXT_UPGRADE:
   * but is not generally less than 8 KiB and may be unlimited.

   * <p>It's an optional parameter. If the user has not provided an Channel type or ChannelFactory
   * @throws IllegalArgumentException if soft and/or max is non-positive, or max smaller than
  private ObjectPool<? extends EventLoopGroup> eventLoopGroupPool = DEFAULT_EVENT_LOOP_GROUP_POOL;
  @CanIgnoreReturnValue
    @Override

  /**
   *
  }
import java.util.Map;
 * See the License for the specific language governing permissions and
      this.channelFactory = channelFactory;
      return GrpcUtil.authorityFromHostAndPort(inetAddress.getHostString(), inetAddress.getPort());
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">HTTP/2's
  /**
    checkArgument(max >= 0, "negative max");
    }
  static ProtocolNegotiator createProtocolNegotiatorByType(
    this.maxHeaderListSize = bytes;
import com.google.errorprone.annotations.InlineMe;
  public NettyChannelBuilder maxInboundMessageSize(int max) {
   */
  }
  public NettyChannelBuilder maxInboundMetadataSize(int bytes) {
        serverAddress = proxiedAddr.getTargetAddress();
    public int getDefaultPort() {
   *
  private final Map<ChannelOption<?>, Object> channelOptions = new HashMap<>();
      if (proxiedAddr != null) {
      return group;
   * Creates a new builder with the given target string that will be resolved by
        boolean keepAliveWithoutCalls,
    checkArgument(initialFlowControlWindow > 0, "initialFlowControlWindow must be positive");
    }
  /**
   * for using Netty Channel types other than SocketChannel.
   * your application won't start.

      }
    @Override


  @CanIgnoreReturnValue
              softLimitHeaderListSize,
  }

   * @param max the hard size limit of received metadata
    return this;
    checkState(!freezeProtocolNegotiatorFactory,
      ProtocolNegotiator localNegotiator = protocolNegotiator;

    boolean nonProvided = channelFactory == DEFAULT_CHANNEL_FACTORY
   * initial flow control window size of {@link #DEFAULT_FLOW_CONTROL_WINDOW}.
    }
              keepAliveTimeoutNanos,
        new NettyChannelTransportFactoryBuilder(),
import io.grpc.internal.ClientTransportFactory;
    this.softLimitHeaderListSize = bytes;
    return forTarget(GrpcUtil.authorityFromHostAndPort(host, port));
    private final Class<? extends SocketAddress> transportSocketType;
  public NettyChannelBuilder keepAliveWithoutCalls(boolean enable) {
  public NettyChannelBuilder channelFactory(ChannelFactory<? extends Channel> channelFactory) {
  @CanIgnoreReturnValue
   * Similar to {@link #channelFactory(ChannelFactory)} above but allows the
  @CanIgnoreReturnValue
      groupPool.returnObject(group);
   * Creates a new builder with the given host and port.
  public NettyChannelBuilder keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
      autoFlowControl = "true";
  }
 * limitations under the License.
   *
  }
        default:
  /**
import io.netty.channel.Channel;
      }
      return createProtocolNegotiatorByType(negotiationType, localSslContext,
              serverAddress,
  @Override
        autoFlowControl,
  public static NettyChannelBuilder forAddress(SocketAddress serverAddress,
    checkArgument(max > soft,
  NettyChannelBuilder disableCheckAuthority() {
  }
        long keepAliveTimeoutNanos,
  @VisibleForTesting
    return this;
     * @since 1.16.0
   * {@inheritDoc}
    managedChannelImplBuilder = new ManagedChannelImplBuilder(address,
        new NettyChannelTransportFactoryBuilder(),
  @CanIgnoreReturnValue

    this.managedChannelImplBuilder.setStatsEnabled(value);
  public NettyChannelBuilder maxHeaderListSize(int maxHeaderListSize) {
 *     http://www.apache.org/licenses/LICENSE-2.0

import io.grpc.internal.ManagedChannelImplBuilder;
   * GrpcSslContexts}, but options could have been overridden.
    switch (negotiationType) {

    }
            proxiedAddr.getUsername(),
              options.getEagAttributes(),
        case TLS:
    private final long keepAliveTimeNanos;
      }
      Runnable tooManyPingsRunnable = new Runnable() {
      ClientTransportFactory factory =
   */
              options.getUserAgent(),
  @CanIgnoreReturnValue


   * {@link NioSocketChannel} must use {@link io.netty.channel.nio.NioEventLoopGroup}, otherwise
  NettyChannelBuilder setTransportTracerFactory(TransportTracer.Factory transportTracerFactory) {
      case PLAINTEXT:
   * {@link #createSocketAddress}.  The default implementation is a no-op.
        long keepAliveTimeNanos,
import io.grpc.ManagedChannelBuilder;
     * Called by gRPC to pick local socket to bind to.  This may be called multiple times.
  void assertEventLoopAndChannelType() {
    }
     *        with the address.
   * SSL/TLS context to use instead of the system default. It must have been configured with {@link
   * @deprecated Use {@link #maxInboundMetadataSize} instead
  public NettyChannelBuilder keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {

    return Collections.singleton(InetSocketAddress.class);
     * Subclasses are expected to override this method.
          keepAliveTimeNanosState.backoff();
              keepAliveWithoutCalls,
  }
  private int maxInboundMessageSize = GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;

   * @param soft the soft size limit of received metadata
        new NettyChannelDefaultPortProvider());
  }
  }
 *
              localNegotiator,
    return forTarget(GrpcUtil.authorityFromHostAndPort(host, port), creds);
   * when the channel is built, the builder will use the default one which is static.
      new ReflectiveChannelFactory<>(Utils.DEFAULT_CLIENT_CHANNEL_TYPE);
import io.netty.channel.ChannelOption;
import static io.grpc.internal.GrpcUtil.KEEPALIVE_TIME_NANOS_DISABLED;
   * Sets the maximum size of metadata allowed to be received. This is cumulative size of the
   */
  }
        channelCreds, callCreds,
  }
  }
    maxInboundMessageSize = max;
    this.flowControlWindow = initialFlowControlWindow;
              useGetForSafeMethods,
    this.managedChannelImplBuilder.enableCheckAuthority();
import io.grpc.internal.ObjectPool;
        @Override
      this.useGetForSafeMethods = useGetForSafeMethods;
package io.grpc.netty;
   * than this limit is received it will not be processed and the RPC will fail with

    if (keepAliveTimeNanos >= AS_LARGE_AS_INFINITE) {
   * entries with some overhead, as defined for
   * tuning.
   * {@link NioSocketChannel} based {@link ChannelFactory} must use {@link
  public NettyChannelBuilder usePlaintext() {
    FromChannelCredentialsResult result = ProtocolNegotiators.from(creds);
   * {@link io.grpc.NameResolver}.
              maxMessageSize,
    }
        SocketAddress remoteAddress, @EquivalentAddressGroup.Attr Attributes attrs) {
    private final ObjectPool<? extends EventLoopGroup> groupPool;
      return new SwapChannelCredentialsResult(factory, result.callCredentials);
    }
  void setStatsRecordFinishedRpcs(boolean value) {
      @Nullable Class<? extends SocketAddress> transportSocketType) {
import io.grpc.HttpConnectProxiedSocketAddress;
   */
import io.grpc.internal.KeepAliveManager;
   * This class is meant to be overriden with a custom implementation of
  }
  }
  /**
    private final TransportTracer.Factory transportTracerFactory;
   *     no compatibility check is performed between channel transport and name-resolver addresses.
  public NettyChannelBuilder channelFactory(ChannelFactory<? extends Channel> channelFactory,
        boolean useGetForSafeMethods,
  @Override
      return address.toString();
  void protocolNegotiatorFactory(ProtocolNegotiator.ClientFactory protocolNegotiatorFactory) {
   */

    this.freezeProtocolNegotiatorFactory = true;
      return transport;
   * {@link io.grpc.NameResolver}.
  private LocalSocketPicker localSocketPicker;
  /**
  int getDefaultPort() {
  /**
}

        transportSocketType);
  }
   * tuning, use {@link #flowControlWindow(int)}. By default, auto flow control is enabled with
   */
        keepAliveTimeNanos,
      HttpConnectProxiedSocketAddress proxiedAddr = options.getHttpConnectProxiedSocketAddress();
   */

      closed = true;
   */
        && eventLoopGroupPool == DEFAULT_EVENT_LOOP_GROUP_POOL;
import io.grpc.netty.ProtocolNegotiators.FromChannelCredentialsResult;
  }
   *
      this.keepAliveWithoutCalls = keepAliveWithoutCalls;
      SslContext sslContext,
        keepAliveWithoutCalls,
          localSslContext = GrpcSslContexts.forClient().build();
import io.grpc.internal.GrpcUtil;
   */
              channelFactory,
  @Override
   */
import static io.grpc.internal.GrpcUtil.DEFAULT_KEEPALIVE_TIMEOUT_NANOS;
    }
    public ConnectionClientTransport newClientTransport(
  }
  @VisibleForTesting
        LocalSocketPicker localSocketPicker,
   * flow control tuning using bandwidth-delay product algorithm. To disable auto flow control
   * ignore this value applications should consider it a hint.
  private final class NettyChannelDefaultPortProvider implements ChannelBuilderDefaultPortProvider {
    // maxInboundMetadataSize will take precedence be applied before soft limit check.

    }
    this.freezeProtocolNegotiatorFactory = true;
        localNegotiator = ProtocolNegotiators.httpProxy(
    private final ChannelFactory<? extends Channel> channelFactory;
        softLimitHeaderListSize,
    if (result.error != null) {
    }
        new NettyChannelTransportFactoryBuilder(),
   * {@code Integer.MAX_VALUE} disables the enforcement. The default is implementation-dependent,
        transportSocketType);
    public void close() {
    }
  /**
   *
   * Equivalent to using {@link #negotiationType(NegotiationType)} with {@code TLS}.
              maxHeaderListSize,
  public static NettyChannelBuilder forTarget(String target) {
   */
   * chance of failing increases as the metadata size approaches the hard limit.

    if (!(protocolNegotiatorFactory instanceof DefaultProtocolNegotiator)) {
   * Sets the maximum size of header list allowed to be received. This is cumulative size of the
      return transportSocketType == null ? null
   * Specifies the channel type to use, by default we use {@code EpollSocketChannel} if available,
        SocketAddress serverAddress, ClientTransportOptions options, ChannelLogger channelLogger) {
import io.grpc.internal.ConnectionClientTransport;

   * @param channelType the type of {@link Channel} to use.
    return channelType(channelType, null);
        }
    keepAliveTimeoutNanos = timeUnit.toNanos(keepAliveTimeout);
   * method, since that API permits delaying DNS lookups and noticing changes to DNS. If an
    if (autoFlowControl == null) {
    public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {

              group,
    private final int flowControlWindow;
import java.util.Collections;
  @CanIgnoreReturnValue
  /**
  /**
  }
  @CanIgnoreReturnValue
  public static class LocalSocketPicker {
      checkState(!closed, "The transport factory is closed.");
   */
  }
  @CanIgnoreReturnValue
   * {@inheritDoc}
    return this;
              autoFlowControl,
  }

   * <p>You must also provide corresponding {@link #channelType(Class)} or {@link
  }
import static com.google.common.base.Preconditions.checkNotNull;
              flowControlWindow,
      throw new IllegalArgumentException(result.error);
              keepAliveTimeNanos,
  }
   * {@link Channel} implementation has no no-args constructor.
        channelFactory,
      this.transportTracerFactory = transportTracerFactory;
              channelLogger,
import io.grpc.EquivalentAddressGroup;
        return;
   * tuning; use {@link #initialFlowControlWindow(int)} to enable auto flow control tuning. If not
     *
      switch (negotiationType) {
  public NettyChannelBuilder negotiationType(NegotiationType type) {
      // Do nothing for compatibility
      return this;
    if (address instanceof InetSocketAddress) {
      return protocolNegotiatorFactory.getDefaultPort();
import io.grpc.ForwardingChannelBuilder2;

   * when the channel is built, the builder will use the default one which is static.
    private final LocalSocketPicker localSocketPicker;

    assertEventLoopAndChannelType();
              autoFlowControl,
   * HTTP/2's SETTINGS_MAX_HEADER_LIST_SIZE</a>. The default is 8 KiB.
   * @return this
  private static String getAuthorityFromAddress(SocketAddress address) {
   * bytes of overhead per entry.
import static com.google.common.base.Preconditions.checkArgument;
    this.channelFactory = checkNotNull(channelFactory, "channelFactory");

   *     no compatibility check is performed between channel transport and name-resolver addresses.
    return this;
              Ticker.systemTicker());
    return this;
  public NettyChannelBuilder initialFlowControlWindow(int initialFlowControlWindow) {
import io.grpc.Internal;
import io.netty.channel.ReflectiveChannelFactory;
  private boolean autoFlowControl = DEFAULT_AUTO_FLOW_CONTROL;
   * <p>The channel won't take ownership of the given EventLoopGroup. It's caller's responsibility
    this.managedChannelImplBuilder.setStatsRecordRealTimeMetrics(value);
  @Override

  /**

  @CanIgnoreReturnValue
  }
   * <p>You must also provide corresponding {@link #eventLoopGroup(EventLoopGroup)}. For example,
  }
import javax.annotation.Nullable;
    }
   * @since 1.16.0
  @InlineMe(replacement = "this.maxInboundMetadataSize(maxHeaderListSize)")
              maxMessageSize,
import java.net.InetSocketAddress;
  NettyChannelBuilder(
import com.google.common.base.Ticker;
  public NettyChannelBuilder channelType(Class<? extends Channel> channelType,
      this.softLimitHeaderListSize = softLimitHeaderListSize;
    return new NettyChannelBuilder(serverAddress);
import com.google.common.base.Optional;
    this.maxHeaderListSize = max;
   *
   * @param channelFactory the {@link ChannelFactory} to use.
     * @return a {@link SocketAddress} suitable for binding, or else {@code null}.
    checkArgument(keepAliveTime > 0L, "keepalive time must be positive");
      return buildTransportFactory();
   *
   */
        int softLimitHeaderListSize,
      ObjectPool<? extends Executor> executorPool) {
        ChannelFactory<? extends Channel> channelFactory,
/*
  private boolean keepAliveWithoutCalls;
import java.util.Collection;

   * Specifies a channel option. As the underlying channel as well as network implementation may
  public NettyChannelBuilder flowControlWindow(int flowControlWindow) {
  void setStatsEnabled(boolean value) {
      FromChannelCredentialsResult result = ProtocolNegotiators.from(channelCreds);
  }
              softLimitHeaderListSize,
        negotiator,
import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
  private static final ObjectPool<? extends EventLoopGroup> DEFAULT_EVENT_LOOP_GROUP_POOL =
  }

  }
              transportTracerFactory,

@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1784")
import com.google.errorprone.annotations.CanIgnoreReturnValue;
   * unresolved InetSocketAddress is passed in, then it will remain unresolved.
  /**
        "maxInboundMetadataSize must be greater than softLimitHeaderListSize");
    public ProtocolNegotiator newNegotiator() {
import io.netty.channel.EventLoopGroup;
      if (result.error != null) {
        bothProvided || nonProvided,
  @Deprecated
      if (closed) {
        int flowControlWindow,
    this.eventLoopGroupPool = checkNotNull(eventLoopGroupPool, "eventLoopGroupPool");
   *
    return channelFactory(channelFactory, null);

  @CanIgnoreReturnValue
   *
   *
    channelOptions.put(option, value);
import javax.net.ssl.SSLException;

    ((DefaultProtocolNegotiator) protocolNegotiatorFactory).negotiationType = type;
    managedChannelImplBuilder = new ManagedChannelImplBuilder(target,
   * @param transportSocketType the associated {@link SocketAddress} type. If {@code null}, then
    keepAliveWithoutCalls = enable;
      return null;
    DEFAULT_AUTO_FLOW_CONTROL = Boolean.parseBoolean(autoFlowControl);

    private final boolean autoFlowControl;
              keepAliveTimeoutNanos,
    this.protocolNegotiatorFactory = checkNotNull(negotiator, "negotiator");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        getAuthorityFromAddress(address),
   * Sets the size of metadata that clients are advised to not exceed. When a metadata with size
  @Internal
    }
   * #channelFactory(ChannelFactory)} corresponding to the given {@code EventLoopGroup}. For
import java.net.SocketAddress;

          localSocketPicker != null ? localSocketPicker : new LocalSocketPicker();
    return maxInboundMetadataSize(maxHeaderListSize);
        maxHeaderListSize,
   * Creates a new builder with the given host and port.
      ProtocolNegotiator.ClientFactory negotiator) {
  private long keepAliveTimeoutNanos = DEFAULT_KEEPALIVE_TIMEOUT_NANOS;
      String target, ChannelCredentials channelCreds, CallCredentials callCreds,

  @Override
          throw new AssertionError(negotiationType + " not handled");
    return channelFactory(new ReflectiveChannelFactory<>(channelType),
    return this;
  }
   * Sets the flow control window in bytes. Setting flowControlWindow disables auto flow control
      case TLS:
   * @throws IllegalArgumentException if bytes is non-positive
 * Copyright 2014 The gRPC Authors
              groupPool,
        = checkNotNull(protocolNegotiatorFactory, "protocolNegotiatorFactory");
              localSocketPicker,
import io.grpc.ExperimentalApi;
        throw new IllegalArgumentException("Unsupported negotiationType: " + negotiationType);
          new NettyClientTransport(
   * for using Netty Channel types other than SocketChannel. {@link #forAddress(String, int)} should
import io.grpc.internal.AtomicBackoff;
import com.google.common.annotations.VisibleForTesting;
   * Similar to {@link #channelType(Class)} above but allows the
  public NettyChannelBuilder sslContext(SslContext sslContext) {

      };
  /**
  }
    @Override
      checkArgument(sslContext.isClient(),
    checkArgument(flowControlWindow > 0, "flowControlWindow must be positive");
   */


    private NegotiationType negotiationType = NegotiationType.TLS;

  /**
  private final boolean freezeProtocolNegotiatorFactory;
   * #channelType(Class)}.
  NettyChannelBuilder eventLoopGroupPool(ObjectPool<? extends EventLoopGroup> eventLoopGroupPool) {
              maxHeaderListSize,
  private final class NettyChannelTransportFactoryBuilder implements ClientTransportFactoryBuilder {
import com.google.errorprone.annotations.CheckReturnValue;
   */
    private final long keepAliveTimeoutNanos;
  @CanIgnoreReturnValue
   * @since 1.3.0
  public NettyChannelBuilder maxInboundMetadataSize(int soft, int max) {
  private final ManagedChannelImplBuilder managedChannelImplBuilder;
    this.flowControlWindow = flowControlWindow;
  }
        boolean autoFlowControl,
 *
              channelOptions,
      }
      this.channelOptions = new HashMap<ChannelOption<?>, Object>(channelOptions);
   * SETTINGS_MAX_HEADER_LIST_SIZE</a>. It sums the bytes from each entry's key and value, plus 32
      }
      keepAliveTimeNanos = KEEPALIVE_TIME_NANOS_DISABLED;
   * Creates Netty transports. Exposed for internal use, as it should be private.
              keepAliveWithoutCalls,
  }
  /**
  }
import io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider;
  private ProtocolNegotiator.ClientFactory protocolNegotiatorFactory
      return eventLoopGroupPool(new FixedObjectPool<>(eventLoopGroup));

    checkNotNull(channelType, "channelType");
   * If true, indicates that the transport may use the GET method for RPCs, and may include the
   * <p>It's an optional parameter. If the user has not provided an EventGroupLoop when the channel
   * Equivalent to using {@link #negotiationType(NegotiationType)} with {@code PLAINTEXT}.
  public static NettyChannelBuilder forAddress(String host, int port, ChannelCredentials creds) {
        int maxHeaderListSize,
    return new NettyChannelBuilder(target, creds, result.callCredentials, result.negotiator);
 * Licensed under the Apache License, Version 2.0 (the "License");
    keepAliveTimeoutNanos = KeepAliveManager.clampKeepAliveTimeoutInNanos(keepAliveTimeoutNanos);
      throw new IllegalArgumentException(result.error);
    @Override
            proxiedAddr.getHeaders(),
    private boolean closed;

    }
    checkArgument(soft > 0, "softLimitHeaderListSize must be > 0");

    private final int maxHeaderListSize;
               "Cannot change security when using ChannelCredentials");
              options.getAuthority(),



  @Override
   * <p>It's an optional parameter. If the user has not provided an Channel type or ChannelFactory
      this.keepAliveBackoff = new AtomicBackoff("keepalive time nanos", keepAliveTimeNanos);
  @CanIgnoreReturnValue

        Map<ChannelOption<?>, ?> channelOptions,
    NettyTransportFactory(
      this.transportSocketType = transportSocketType;
    private final int softLimitHeaderListSize;
    checkArgument(keepAliveTimeout > 0L, "keepalive timeout must be positive");

   * Sets the negotiation type for the HTTP/2 connection.
 *
      = new DefaultProtocolNegotiator();
import io.netty.channel.ChannelFactory;
  /**

  /**
    return this;
    this.protocolNegotiatorFactory

    public int getDefaultPort() {
  public <T> NettyChannelBuilder withOption(ChannelOption<T> option, T value) {
    return this;
    if (result.error != null) {
  /**
  @CanIgnoreReturnValue
    FromChannelCredentialsResult result = ProtocolNegotiators.from(creds);
              channelFactory,
   */
   * otherwise using {@link NioSocketChannel}.
        new NettyChannelTransportFactoryBuilder(),
  @CanIgnoreReturnValue

    managedChannelImplBuilder = new ManagedChannelImplBuilder(
  NettyChannelBuilder enableCheckAuthority() {
   */
     * @param remoteAddress the remote address to connect to.
    }
     * @param attrs the Attributes present on the {@link io.grpc.EquivalentAddressGroup} associated
  @CanIgnoreReturnValue
  @CanIgnoreReturnValue
    public ClientTransportFactory buildClientTransportFactory() {
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">
  public NettyChannelBuilder localSocketPicker(@Nullable LocalSocketPicker localSocketPicker) {

   * io.netty.channel.nio.NioEventLoopGroup}, otherwise your application won't start.
   */
   * Creates a new builder with the given target string that will be resolved by
    this.autoFlowControl = true;
          : Collections.singleton(transportSocketType);

    return this;
  /**
  }
    public SocketAddress createSocketAddress(
      if (negotiationType == NegotiationType.TLS && localSslContext == null) {
              keepAliveTimeNanosState.get(),
              tooManyPingsRunnable,
      InetSocketAddress inetAddress = (InetSocketAddress) address;
    return this;
      this.group = groupPool.getObject();
      NettyClientTransport transport =
   */
    private final Map<ChannelOption<?>, ?> channelOptions;
    this.managedChannelImplBuilder.setStatsRecordRetryMetrics(value);
        try {
   */

      checkNotNull(channelCreds, "channelCreds");
      this.keepAliveTimeoutNanos = keepAliveTimeoutNanos;
  @CanIgnoreReturnValue
  /**
        Class<? extends SocketAddress> transportSocketType) {
    ProtocolNegotiator negotiator = protocolNegotiatorFactory.newNegotiator();
    }
               "Cannot change security when using ChannelCredentials");
    return eventLoopGroupPool(DEFAULT_EVENT_LOOP_GROUP_POOL);
    return this;
  void setTracingEnabled(boolean value) {
 * You may obtain a copy of the License at
    return new NettyTransportFactory(
   *
    return this;
import io.grpc.Attributes;
              result.negotiator.newNegotiator(),
import io.grpc.internal.SharedResourcePool;
   * request body in the query params.
  }
  }
import java.util.concurrent.TimeUnit;

      // Do nothing for compatibility
      return this;
   * larger than the soft limit is encountered there will be a probability the RPC will fail. The
  }
   * @return this
   * caller to specify the socket-type associated with the channelFactory.


        return ProtocolNegotiators.plaintext();
  }
 * A builder to help simplify construction of channels using the Netty transport.
  }
   * noticing changes to DNS. If an unresolved InetSocketAddress is passed in, then it will remain
    checkState(
  NettyChannelBuilder(String target) {
   * @since 1.68.0

    if (!(protocolNegotiatorFactory instanceof DefaultProtocolNegotiator)) {
    this.softLimitHeaderListSize = soft;
    checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
  }
        public void run() {
    this.managedChannelImplBuilder.disableCheckAuthority();
   *     soft
        case PLAINTEXT_UPGRADE:
   * If non-{@code null}, attempts to create connections bound to a local port.
        transportTracerFactory,
 */
   *
    ((DefaultProtocolNegotiator) protocolNegotiatorFactory).sslContext = sslContext;
    boolean bothProvided = channelFactory != DEFAULT_CHANNEL_FACTORY
        target, channelCreds, callCreds,

          managedChannelImplBuilder.getOffloadExecutorPool());
  public NettyChannelBuilder eventLoopGroup(@Nullable EventLoopGroup eventLoopGroup) {
  }
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">
  }
   */
  @CanIgnoreReturnValue
        ProtocolNegotiator protocolNegotiator,
    this.transportSocketType = transportSocketType;
   */
import java.util.concurrent.ScheduledExecutorService;

  public static NettyChannelBuilder forAddress(String host, int port) {
  @CanIgnoreReturnValue
  }
      // TODO(carl-mastrangelo): Pass channelLogger in.
        localSocketPicker,
    private final AtomicBackoff keepAliveBackoff;
    return this;
   * @since 1.3.0
import io.grpc.ChannelCredentials;
    @Override
 */
   */
import io.netty.handler.ssl.SslContext;
    }
              useGetForSafeMethods,
import io.grpc.internal.FixedObjectPool;
      GrpcSslContexts.ensureAlpnAndH2Enabled(sslContext.applicationProtocolNegotiator());
  public static NettyChannelBuilder forTarget(String target, ChannelCredentials creds) {
   * HTTP/2's SETTINGS_MAX_HEADER_LIST_SIZE</a>. The default is 8 KiB.
    private final EventLoopGroup group;
    private final boolean useGetForSafeMethods;
    checkState(!freezeProtocolNegotiatorFactory,
    negotiationType(NegotiationType.TLS);
      this.protocolNegotiator = checkNotNull(protocolNegotiator, "protocolNegotiator");
              transportSocketType);

  NettyChannelBuilder(SocketAddress address) {
    this.managedChannelImplBuilder.setTracingEnabled(value);
    this.localSocketPicker = localSocketPicker;
        new NettyChannelDefaultPortProvider());
import io.grpc.CallCredentials;
              transportTracerFactory.create(),
  }
 * you may not use this file except in compliance with the License.
        && eventLoopGroupPool != DEFAULT_EVENT_LOOP_GROUP_POOL;
    this.transportTracerFactory = transportTracerFactory;
   * <p>This is cumulative size of the metadata. The precise calculation is
        keepAliveTimeoutNanos,
  @CanIgnoreReturnValue
   *
   *
      // Bump keepalive time to infinite. This disables keepalive.
    this.freezeProtocolNegotiatorFactory = false;
    keepAliveTimeNanos = KeepAliveManager.clampKeepAliveTimeInNanos(keepAliveTimeNanos);
  private int maxHeaderListSize = GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE;
   */
        case PLAINTEXT:
        "Both EventLoopGroup and ChannelType should be provided or neither should be");
  private Class<? extends SocketAddress> transportSocketType = InetSocketAddress.class;
      final AtomicBackoff.State keepAliveTimeNanosState = keepAliveBackoff.getState();
  private static final ChannelFactory<? extends Channel> DEFAULT_CHANNEL_FACTORY =
   * {@link #forAddress(String, int, ChannelCredentials)} should generally be preferred over this
   * for
import java.util.HashMap;
    }
  }
      SharedResourcePool.forResource(Utils.DEFAULT_WORKER_EVENT_LOOP_GROUP);
      @Nullable Class<? extends SocketAddress> transportSocketType) {

      this.maxHeaderListSize = maxHeaderListSize;
            proxiedAddr.getProxyAddress(),
      this.autoFlowControl = autoFlowControl;
import java.util.concurrent.Executor;
        useGetForSafeMethods,

    @Nullable
    return managedChannelImplBuilder;
   * <p>You either use this or {@link #channelFactory(io.netty.channel.ChannelFactory)} if your
  static Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {

  private long keepAliveTimeNanos = KEEPALIVE_TIME_NANOS_DISABLED;
  /**
    this.protocolNegotiatorFactory = checkNotNull(negotiator, "negotiator");
   *
  public static NettyChannelBuilder forAddress(SocketAddress serverAddress) {
  private final class DefaultProtocolNegotiator implements ProtocolNegotiator.ClientFactory {
  /**
    return this;
          new NettyTransportFactory(
    @Override
      ChannelCredentials creds) {
   * Sets the initial flow control window in bytes. Setting initial flow control window enables auto
  public NettyChannelBuilder useTransportSecurity() {

   * implementation-dependent, but implementations are encouraged to follow the calculation used
   * Sets the maximum message size allowed for a single gRPC frame. If an inbound messages larger

  }

   */
   * to shut it down when it's desired.
    this.managedChannelImplBuilder.setStatsRecordFinishedRpcs(value);
   * headers with some overhead, as defined for
        eventLoopGroupPool,
import static com.google.common.base.Preconditions.checkState;
   * {@inheritDoc}
/**
        new NettyChannelDefaultPortProvider());
  NettyChannelBuilder(
    managedChannelImplBuilder = new ManagedChannelImplBuilder(address,
  }
  @CanIgnoreReturnValue
    checkState(!freezeProtocolNegotiatorFactory,
              flowControlWindow,
               "Cannot change security when using ChannelCredentials");
   *
              localSocketPicker,
            proxiedAddr.getPassword(),
   *
   * additional information to create the {@code Channel}. Otherwise, recommend to use {@link
    public SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds) {
   * Creates a new builder with the given server address. This factory method is primarily intended
   * @param transportSocketType the associated {@link SocketAddress} type. If {@code null}, then
  public static final int DEFAULT_FLOW_CONTROL_WINDOW = 1024 * 1024;
    return this;
      this.localSocketPicker =
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4917")
        getAuthorityFromAddress(address),

  /**
          return GrpcUtil.DEFAULT_PORT_SSL;

    this.freezeProtocolNegotiatorFactory = false;
   */
 * Unless required by applicable law or agreed to in writing, software
  // 1MiB.
   * RESOURCE_EXHAUSTED.
        return ProtocolNegotiators.tls(sslContext, executorPool, Optional.absent(), null, null);
      this.flowControlWindow = flowControlWindow;
   */
          return GrpcUtil.DEFAULT_PORT_PLAINTEXT;
      default:
      this.maxMessageSize = maxMessageSize;
  public NettyChannelBuilder channelType(Class<? extends Channel> channelType) {
    return protocolNegotiatorFactory.getDefaultPort();
    keepAliveTimeNanos = timeUnit.toNanos(keepAliveTime);
    return this;
    return this;
              channelOptions,
   *
  protected ManagedChannelBuilder<?> delegate() {
    private final int maxMessageSize;
    public ScheduledExecutorService getScheduledExecutorService() {
  void setStatsRecordRealTimeMetrics(boolean value) {
        flowControlWindow,
    // Clear the soft limit setting, by setting soft limit to maxInboundMetadataSize. The
      SocketAddress address, ChannelCredentials channelCreds, CallCredentials callCreds,
  @VisibleForTesting
      NegotiationType negotiationType,
   */
        maxInboundMessageSize,
  @CanIgnoreReturnValue
    @Override
        ObjectPool<? extends EventLoopGroup> groupPool,
import io.grpc.internal.TransportTracer;

        int maxMessageSize,
    } else {
   * caller to specify the socket-type associated with the channelType.
    @Override
    private SslContext sslContext;
      ProtocolNegotiator.ClientFactory negotiator) {
  /**
            protocolNegotiator);
        } catch (SSLException ex) {
    this.autoFlowControl = false;
  static {
  }
  void setStatsRecordRetryMetrics(boolean value) {

          "Server SSL context can not be used for client channel");
  }
   * @since 1.17.0
  @CanIgnoreReturnValue
   * usually only used if the specific {@code Channel} requires complex logic which requires
   * generally be preferred over this method, since that API permits delaying DNS lookups and
   * is built, the builder will use the default one which is static.
  }
   * <p>Default: <code>TLS</code>
   *
     */

        }
import io.grpc.ChannelLogger;
    return new NettyChannelBuilder(target);
  private int softLimitHeaderListSize = GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE;
        channelOptions,
        TransportTracer.Factory transportTracerFactory,
  /**
  private TransportTracer.Factory transportTracerFactory = TransportTracer.getDefaultFactory();
        return ProtocolNegotiators.plaintextUpgrade();
    negotiationType(NegotiationType.PLAINTEXT);
   * called, the default value is {@link #DEFAULT_FLOW_CONTROL_WINDOW}) with auto flow control
        return null;
import io.netty.channel.socket.nio.NioSocketChannel;
  private static final boolean DEFAULT_AUTO_FLOW_CONTROL;
  ClientTransportFactory buildTransportFactory() {
   * example, {@link io.netty.channel.nio.NioEventLoopGroup} requires {@link NioSocketChannel}
    return new NettyChannelBuilder(serverAddress, creds, result.callCredentials, result.negotiator);

  @Override
  /**

   * unresolved.

   * @param bytes the maximum size of received metadata
  /**
   * Provides an EventGroupLoop to be used by the netty transport.
    /**
  private static final long AS_LARGE_AS_INFINITE = TimeUnit.DAYS.toNanos(1000L);
   */
  }

    if (sslContext != null) {
  }
          throw new RuntimeException(ex);
  /**
  private static final class NettyTransportFactory implements ClientTransportFactory {
   * Creates a new builder with the given server address. This factory method is primarily intended
  @Override
   * Specifies the {@link ChannelFactory} to create {@link Channel} instances. This method is
  private final boolean useGetForSafeMethods = false;

        new NettyChannelDefaultPortProvider());
    private final ProtocolNegotiator protocolNegotiator;
    @Override
      this.groupPool = groupPool;
    private final boolean keepAliveWithoutCalls;
  private int flowControlWindow = DEFAULT_FLOW_CONTROL_WINDOW;
    String autoFlowControl = System.getenv("GRPC_EXPERIMENTAL_AUTOFLOWCONTROL");
      SslContext localSslContext = sslContext;
   * <p>You must also provide corresponding {@link #eventLoopGroup(EventLoopGroup)}. For example,
    this.managedChannelImplBuilder.setStatsRecordStartedRpcs(value);
    }
      this.keepAliveTimeNanos = keepAliveTimeNanos;
    }
  private ChannelFactory<? extends Channel> channelFactory = DEFAULT_CHANNEL_FACTORY;
    return this;
@CheckReturnValue
  }
    }
