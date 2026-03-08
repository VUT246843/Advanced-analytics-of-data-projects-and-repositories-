  /**
    boolean allProvided = channelFactory != Utils.DEFAULT_SERVER_CHANNEL_FACTORY
   * Sets the maximum size of header list allowed to be received. This is cumulative size of the
import io.netty.channel.socket.nio.NioServerSocketChannel;
  void setForceHeapBuffer(boolean value) {
   * @since 1.30.0
   */
   * Specifies a child channel option. As the underlying channel as well as network implementation
  @CanIgnoreReturnValue
   *
import static io.grpc.internal.GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS;
  }

    forceHeapBuffer = value;
   * {@code Integer.MAX_VALUE} disables the enforcement. The default is implementation-dependent,

   * <p>The server won't take ownership of the given EventLoopGroup. It's caller's responsibility
  /**
   * A simple solution to this problem is to call {@link io.grpc.Server#awaitTermination()} to
   * and thus an application with only daemon threads running besides the main thread will exit as

    protocolNegotiatorFactory = ProtocolNegotiators.serverTlsFactory(sslContext);
   */
  @Override
   * tuning; use {@link #initialFlowControlWindow(int)} to enable auto flow control tuning. If not

   *
  public NettyServerBuilder maxRstFramesPerWindow(int maxRstStream, int secondsPerWindow) {
    if (group != null) {
  /**
  @CanIgnoreReturnValue
  }
   * is reached, RPCs have the grace time to complete. RPCs that do not complete in time will be
   * and worker {@link EventLoopGroup}, otherwise your server won't start.

  public NettyServerBuilder maxHeaderListSize(int maxHeaderListSize) {
@CheckReturnValue
   * @param soft the soft size limit of received metadata
        permitKeepAliveWithoutCalls,
  /**
import static com.google.common.base.Preconditions.checkNotNull;

   * @since 1.3.0
  }
   */
   * Sets the flow control window in bytes. Setting flowControlWindow disables auto flow control
   * @return the server builder
import java.util.HashMap;
   */
  @CanIgnoreReturnValue
  /**


    this.serverImplBuilder.setStatsRecordStartedRpcs(value);
  private int flowControlWindow = DEFAULT_FLOW_CONTROL_WINDOW;
   * small value might be increased, and {@code Long.MAX_VALUE} nano seconds or an unreasonably
  }
   * ignore this value applications should consider it a hint.
   * #workerEventLoopGroup(EventLoopGroup)} and {@link #bossEventLoopGroup(EventLoopGroup)}. For
  }
    return this;
   * headers with some overhead, as defined for
  private long maxConnectionAgeGraceInNanos = MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;
   *
   * <p>It's an optional parameter. If the user has not provided an Channel type or ChannelFactory
   * Specifies the {@link ChannelFactory} to create {@link ServerChannel} instances. This method is
    return this;
   * NioServerSocketChannel} must use {@link io.netty.channel.nio.NioEventLoopGroup} for both boss
  }
  static final long MAX_CONNECTION_IDLE_NANOS_DISABLED = Long.MAX_VALUE;
  @Override
    this.listenAddresses.add(address);
  private TransportTracer.Factory transportTracerFactory = TransportTracer.getDefaultFactory();
  @CanIgnoreReturnValue
        eagAttributes,
        channelFactory,
   * @return this
   * #channelType(Class)}.
          "Client SSL context can not be used for server");
  @Override
  private static final long AS_LARGE_AS_INFINITE = TimeUnit.DAYS.toNanos(1000L);
  public NettyServerBuilder keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
   * @since 1.3.0
        keepAliveTimeoutInNanos,
  @CanIgnoreReturnValue
import io.netty.channel.EventLoopGroup;
import static io.grpc.internal.GrpcUtil.SERVER_KEEPALIVE_TIME_NANOS_DISABLED;
    keepAliveTimeInNanos = KeepAliveManager.clampKeepAliveTimeInNanos(keepAliveTimeInNanos);
  /**
   * SETTINGS_MAX_HEADER_LIST_SIZE</a>. It sums the bytes from each entry's key and value, plus 32
    }
  @CanIgnoreReturnValue
  @CanIgnoreReturnValue
    // Clear the soft limit setting, by setting soft limit to maxInboundMetadataSize. The
   * For example, Netty's {@link EventLoopGroup}s use daemon threads by default
   *
import com.google.errorprone.annotations.CanIgnoreReturnValue;
  public NettyServerBuilder useTransportSecurity(File certChain, File privateKey) {
  /**
      // This should likely be some other, easier to catch exception.
    keepAliveTimeoutInNanos =
        maxConcurrentCallsPerConnection,
  @CanIgnoreReturnValue
  public NettyServerBuilder sslContext(SslContext sslContext) {
               "Cannot change security when using ServerCredentials");
  }
   * initial flow control window size of {@link #DEFAULT_FLOW_CONTROL_WINDOW}.
 *
   */
  }
import io.grpc.internal.GrpcUtil;
    }
   *
  @CanIgnoreReturnValue
    boolean nonProvided = channelFactory == Utils.DEFAULT_SERVER_CHANNEL_FACTORY
  }
  }
  /**
   * Sets the {@link ProtocolNegotiator} to be used. Overrides the value specified in {@link
   * and worker {@link EventLoopGroup}, otherwise your server won't start.
  }
      SharedResourcePool.forResource(Utils.DEFAULT_BOSS_EVENT_LOOP_GROUP);
  }
  public NettyServerBuilder permitKeepAliveTime(long keepAliveTime, TimeUnit timeUnit) {

   *
   * but is not generally less than 8 KiB and may be unlimited.
   * <p>This is cumulative size of the metadata. The precise calculation is
   */
  private long maxConnectionIdleInNanos = MAX_CONNECTION_IDLE_NANOS_DISABLED;
    }
import java.util.concurrent.TimeUnit;
   * Sets a custom max connection idle time, connection being idle for longer than which will be
  private long maxConnectionAgeInNanos = MAX_CONNECTION_AGE_NANOS_DISABLED;
    return this;
    checkArgument(initialFlowControlWindow > 0, "initialFlowControlWindow must be positive");
   * when providing their own {@link EventLoopGroup}s.
  }
  public NettyServerBuilder channelFactory(ChannelFactory<? extends ServerChannel> channelFactory) {
   */
   * @param bytes the maximum size of received metadata
   */
  @Deprecated
        bossEventLoopGroupPool,
    if (maxConnectionAgeInNanos < MIN_MAX_CONNECTION_AGE_NANO) {
   */
   * @since 1.3.0
  public NettyServerBuilder maxConcurrentCallsPerConnection(int maxCalls) {
    checkArgument(bytes > 0, "maxInboundMetadataSize must be positive: %s", bytes);
   * continue to run even after the main thread has terminated. However, users have to be cautious
import io.grpc.ForwardingServerBuilder;
    this.protocolNegotiatorFactory = ProtocolNegotiators.fixedServerFactory(protocolNegotiator);
    this.listenAddresses.add(checkNotNull(listenAddress, "listenAddress"));
   */
        checkNotNull(workerEventLoopGroupPool, "workerEventLoopGroupPool");
  private long permitKeepAliveTimeInNanos = TimeUnit.MINUTES.toNanos(5);
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
   * gracefully terminated. Idleness duration is defined since the most recent time the number of
   */
      return bossEventLoopGroupPool(new FixedObjectPool<>(group));
 * Unless required by applicable law or agreed to in writing, software
  }
   * @param secondsPerWindow the positive number of seconds per period
   */
import com.google.errorprone.annotations.CheckReturnValue;
  private static final ObjectPool<? extends EventLoopGroup> DEFAULT_BOSS_EVENT_LOOP_GROUP_POOL =
  @CanIgnoreReturnValue
import io.grpc.ExperimentalApi;
   */
  private boolean forceHeapBuffer;
    keepAliveTimeInNanos = timeUnit.toNanos(keepAliveTime);
   * Creates a server builder configured with the given {@link SocketAddress}.
    this.flowControlWindow = initialFlowControlWindow;
  public static NettyServerBuilder forPort(int port) {
   * be increased. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value will disable
   *
   * @param port the port on which the server is to be bound.
    return this;

    checkArgument(keepAliveTime >= 0, "permit keepalive time must be non-negative: %s",
   *
  }
   * unreasonably large value are considered infinite.
   * max connection idle.
   * <p>You must also provide corresponding {@link io.netty.channel.Channel} type using {@link
   *
  @Internal
    }
      maxConnectionAgeGraceInNanos = MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;
   * builder will create one.
  @CanIgnoreReturnValue
    SslContext sslContext;
import io.grpc.internal.ObjectPool;
   * the future if the service becomes more restrictive. When unthrottled, keep-alives can cause a
  void setStatsRecordStartedRpcs(boolean value) {
    if (sslContext != null) {
   * RPCs on the connection. Defaults to {@code false}.
   * The maximum number of concurrent calls permitted for each incoming connection. Defaults to no
 * You may obtain a copy of the License at
  }

   * <p>It's an optional parameter. If the user has not provided an Channel type or ChannelFactory
      Utils.DEFAULT_SERVER_CHANNEL_FACTORY;

  public NettyServerBuilder maxInboundMetadataSize(int soft, int max) {
    checkArgument(keepAliveTimeout > 0L, "keepalive timeout must be positive: %s",
  /**
   * large value will disable keepalive.
   * to shut it down when it's desired.
  static final long MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE = Long.MAX_VALUE;
    this.serverImplBuilder.setStatsRecordRealTimeMetrics(value);
        softLimitHeaderListSize,

    ProtocolNegotiator negotiator = protocolNegotiatorFactory.newNegotiator(

        streamTracerFactories,
import io.grpc.internal.TransportTracer;
  private final ServerImplBuilder serverImplBuilder;
  private int maxHeaderListSize = GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE;
    checkState(!freezeProtocolNegotiatorFactory,
  @CanIgnoreReturnValue
  @Deprecated
    assertEventLoopsAndChannelType();
   * keep the main thread alive until the server has terminated.
  }
  void setStatsEnabled(boolean value) {
   * @param maxRstStream the positive limit of RST_STREAM frames per connection per period, or
   * @see #maxConnectionAge(long, TimeUnit)

        "maxInboundMetadataSize: %s must be greater than softLimitHeaderListSize: %s", max, soft);
   *

  /** {@inheritDoc} */
    } else {
        && workerEventLoopGroupPool == DEFAULT_WORKER_EVENT_LOOP_GROUP_POOL;
  }
   *

  }
  NettyServerBuilder bossEventLoopGroupPool(
   * Force using heap buffer when custom allocator is enabled.
  }
   * Specifies the channel type to use, by default we use {@code EpollServerSocketChannel} if
   *
    checkArgument(maxConnectionIdle > 0L, "max connection idle must be positive: %s",
   * for

import io.grpc.internal.SharedResourcePool;
        maxRstCount,
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">
    checkArgument(max > soft,
    } catch (SSLException e) {
import io.netty.handler.ssl.SslContext;
   * <p>It's an optional parameter. If the user has not provided one when the server is built, the
  /**
        channelOptions,
  /**
  }
    checkArgument(maxRstStream > 0, "maxRstStream must be positive");
   *
   *
  private int maxConcurrentCallsPerConnection = Integer.MAX_VALUE;
   * keep the main thread alive until the server has terminated.

    return new NettyServerBuilder(address, result.negotiator);
   *
      return buildTransportServers(streamTracerFactories);
   *
   * Specify the most aggressive keep-alive time clients are permitted to configure. The server will
   * io.netty.channel.nio.NioEventLoopGroup}, otherwise your server won't start.
   * tuning.
   * For example, Netty's {@link EventLoopGroup}s use daemon threads by default
   * Sets a custom max connection age, connection lasting longer than which will be gracefully
    return this;
        flowControlWindow,
  @CanIgnoreReturnValue
  static final int MAX_RST_COUNT_DISABLED = 0;
   * #channelType(Class)} and {@link #workerEventLoopGroup(EventLoopGroup)}. For example, {@link
    this.maxRstPeriodNanos = TimeUnit.SECONDS.toNanos(secondsPerWindow);
      protocolNegotiatorFactory = ProtocolNegotiators.serverPlaintextFactory();
    this.softLimitHeaderListSize = bytes;
    return channelFactory(new ReflectiveChannelFactory<>(channelType));
   * @since 1.17.0
    public InternalServer buildClientTransportServers(
    this.serverImplBuilder.setStatsEnabled(value);
        listenAddresses,
   * example, if the factory creates {@link NioServerSocketChannel} you must use {@link
   */
               "Cannot change security when using ServerCredentials");
    try {
   * @throws IllegalArgumentException if soft and/or max is non-positive, or max smaller than soft
   * Sets a custom keepalive timeout, the timeout for keepalive ping requests. An unreasonably small
    this.maxRstCount = maxRstStream;
    this.eagAttributes = checkNotNull(eagAttributes, "eagAttributes");
   *
   *
   * @since 1.3.0
  }
      return workerEventLoopGroupPool(new FixedObjectPool<>(group));
   *

   * <p>You must also provide corresponding {@link EventLoopGroup} using {@link
        keepAliveTimeInNanos,
import io.grpc.internal.ServerImplBuilder.ClientTransportServersBuilder;
        flowControlWindow);
               "Cannot change security when using ServerCredentials");
   * defaults to 4 MiB. The default provides protection to services who haven't considered the
      DEFAULT_BOSS_EVENT_LOOP_GROUP_POOL;
   * chance of failing increases as the metadata size approaches the hard limit.
  @InlineMe(replacement = "this.maxInboundMetadataSize(maxHeaderListSize)")
  @Override
  public static NettyServerBuilder forAddress(SocketAddress address) {

}
    return workerEventLoopGroupPool(DEFAULT_WORKER_EVENT_LOOP_GROUP_POOL);
    ProtocolNegotiators.FromServerCredentialsResult result = ProtocolNegotiators.from(creds);
  /**
   * @see #permitKeepAliveWithoutCalls(boolean)
    checkArgument(secondsPerWindow > 0, "secondsPerWindow must be positive");
  @Override
  @Override
  public <T> NettyServerBuilder withOption(ChannelOption<T> option, T value) {
    }
   * @return this
    this.channelFactory = checkNotNull(channelFactory, "channelFactory");
   *
  private static final long MIN_MAX_CONNECTION_AGE_NANO = TimeUnit.SECONDS.toNanos(1L);
    if (maxRstStream == Integer.MAX_VALUE) {
    this.maxMessageSize = bytes;
   * Sets a custom grace time for the graceful connection termination. Once the max connection age
 * A builder to help simplify the construction of a Netty-based GRPC server.
   * @since 1.3.0
   * <p>gRPC clients send RST_STREAM when they cancel RPCs, so some RST_STREAMs are normal and
    this.serverImplBuilder.setTracingEnabled(value);
   * Sets the maximum message size allowed to be received on the server. If not called,

    return this;


  @CanIgnoreReturnValue
      checkArgument(sslContext.isServer(),
        this.serverImplBuilder.getChannelz());
   * additional information to create the {@code ServerChannel}. Otherwise, recommend to use {@link
  public NettyServerBuilder bossEventLoopGroup(EventLoopGroup group) {
    checkArgument(flowControlWindow > 0, "flowControlWindow must be positive: %s",
   * and thus an application with only daemon threads running besides the main thread will exit as
   */
   * Sets a custom keepalive time, the delay time for sending next keepalive ping. An unreasonably
  /**
import static io.grpc.internal.GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIME_NANOS;
  }
  private long keepAliveTimeInNanos = DEFAULT_SERVER_KEEPALIVE_TIME_NANOS;
package io.grpc.netty;
   * try to detect clients exceeding this rate and when detected will forcefully close the
    return forAddress(new InetSocketAddress(port), creds);
   * added to it. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value will disable
   *     future release.
    checkArgument(maxCalls > 0, "max must be positive: %s", maxCalls);

  }
   * and {@link #maxConcurrentCallsPerConnection(int)}.

  private long maxRstPeriodNanos;
        maxMessageSize,
    if (maxConnectionAgeGraceInNanos >= AS_LARGE_AS_INFINITE) {
        transportTracerFactory,
    if (maxConnectionAgeInNanos >= AS_LARGE_AS_INFINITE) {
  }
   * addresses are compatible with the Netty channel type, and that they don't conflict with each
  private ChannelFactory<? extends ServerChannel> channelFactory =
 * limitations under the License.

   * value might be increased.

   * called, the default value is {@link #DEFAULT_FLOW_CONTROL_WINDOW}) with auto flow control
    }
/**
    this.bossEventLoopGroupPool = checkNotNull(bossEventLoopGroupPool, "bossEventLoopGroupPool");
  @CanIgnoreReturnValue
   * @see #permitKeepAliveTime(long, TimeUnit)
  NettyServerBuilder setTransportTracerFactory(TransportTracer.Factory transportTracerFactory) {
    return this;
   * @since 1.9.0
   * limit.
  @CanIgnoreReturnValue
  }
   * @since 1.4.0
import io.netty.channel.ChannelFactory;
   * bytes of overhead per entry.
import javax.net.ssl.SSLException;
  public NettyServerBuilder flowControlWindow(int flowControlWindow) {
   */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1784")
    this.workerEventLoopGroupPool =
  private ObjectPool<? extends EventLoopGroup> bossEventLoopGroupPool =
    checkArgument(maxConnectionAgeGrace >= 0L, "max connection age grace must be non-negative: %s",
  @Override
   */
  NettyServer buildTransportServers(
   * <p>Even though a default is defined that allows some keep-alives, clients must not use
   */
  }
    }
  private boolean autoFlowControl = true;
      keepAliveTimeInNanos = SERVER_KEEPALIVE_TIME_NANOS_DISABLED;
  }
 * you may not use this file except in compliance with the License.
    this.protocolNegotiatorFactory = checkNotNull(negotiatorFactory, "negotiatorFactory");
import com.google.common.annotations.VisibleForTesting;
  public NettyServerBuilder keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
   *
    // maxInboundMetadataSize will take precedence over soft limit check.
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
        autoFlowControl,
        this.serverImplBuilder.getExecutorPool());
  private ProtocolNegotiator.ServerFactory protocolNegotiatorFactory;
    return this;
    return serverImplBuilder;
import io.netty.channel.ReflectiveChannelFactory;
      sslContext = GrpcSslContexts.forServer(certChain, privateKey).build();
   * {@link ServerChannel} implementation has no no-args constructor.

      GrpcSslContexts.ensureAlpnAndH2Enabled(sslContext.applicationProtocolNegotiator());
  /**
import io.grpc.internal.FixedObjectPool;
   * Limits the rate of incoming RST_STREAM frames per connection to maxRstStream per
    return this;
   * @param max the hard size limit of received metadata
   * implementation-dependent, but implementations are encouraged to follow the calculation used
    @Override
  private final Map<ChannelOption<?>, Object> childChannelOptions = new HashMap<>();
        List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
    return this;
    return maxInboundMetadataSize(maxHeaderListSize);
   */
  @Override
  void setStatsRecordRealTimeMetrics(boolean value) {
  /**
   * @throws IllegalArgumentException if bytes is non-positive
        KeepAliveManager.clampKeepAliveTimeoutInNanos(keepAliveTimeoutInNanos);
  private final class NettyClientTransportServersBuilder implements ClientTransportServersBuilder {
import io.grpc.ServerBuilder;
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">HTTP/2's
        maxRstPeriodNanos,

    this.flowControlWindow = flowControlWindow;
      // Bump keepalive time to infinite. This disables keep alive.
import java.net.InetSocketAddress;
  /** Sets the EAG attributes available to protocol negotiators. Not for general use. */
    return this;
               "Cannot change security when using ServerCredentials");
   *     {@code Integer.MAX_VALUE} for unlimited
   *
    permitKeepAliveWithoutCalls = permit;
   *
  /**
  /**
  }
    this.transportTracerFactory = transportTracerFactory;
   * possibility of receiving large messages while trying to be large enough to not be hit in normal
  public static NettyServerBuilder forPort(int port, ServerCredentials creds) {
   * continue to run even after the main thread has terminated. However, users have to be cautious
import java.io.InputStream;
  /**
    this.freezeProtocolNegotiatorFactory = false;
  /**
    serverImplBuilder = new ServerImplBuilder(new NettyClientTransportServersBuilder());
   * <p>You must also provide corresponding {@link EventLoopGroup} using {@link
  @Override
    maxConnectionIdleInNanos = timeUnit.toNanos(maxConnectionIdle);

import io.grpc.Internal;
   * soon as the main thread completes.
   * @since 1.68.0
  private final boolean freezeProtocolNegotiatorFactory;
  }
    }
  }
    return this;
    }
   */
  public static NettyServerBuilder forAddress(SocketAddress address, ServerCredentials creds) {
  public NettyServerBuilder maxConnectionIdle(long maxConnectionIdle, TimeUnit timeUnit) {
      throw new RuntimeException(e);
   * have been configured with {@link GrpcSslContexts}, but options could have been overridden.
    return bossEventLoopGroupPool(DEFAULT_BOSS_EVENT_LOOP_GROUP_POOL);

  public NettyServerBuilder maxInboundMessageSize(int bytes) {
import io.grpc.internal.ServerImplBuilder;
    return this;
   *
  /**
      maxConnectionIdleInNanos = MAX_CONNECTION_IDLE_NANOS_DISABLED;
  private static final ObjectPool<? extends EventLoopGroup> DEFAULT_WORKER_EVENT_LOOP_GROUP_POOL =

  @CanIgnoreReturnValue
        && bossEventLoopGroupPool == DEFAULT_BOSS_EVENT_LOOP_GROUP_POOL
  @Internal
  @CanIgnoreReturnValue
      DEFAULT_WORKER_EVENT_LOOP_GROUP_POOL;

    return this;
   * Creates a server builder that will bind to the given port.
    keepAliveTimeoutInNanos = timeUnit.toNanos(keepAliveTimeout);
  private static final long MIN_MAX_CONNECTION_IDLE_NANO = TimeUnit.SECONDS.toNanos(1L);
 *
 *
      ObjectPool<? extends EventLoopGroup> workerEventLoopGroupPool) {


   * when providing their own {@link EventLoopGroup}s.
  /**
   * @return the server builder.
        maxConnectionAgeGraceInNanos,

  public NettyServerBuilder maxInboundMetadataSize(int bytes) {

   * impact of an attacker continually resetting RPCs before they complete, when combined with TLS
   * <p>You must also provide corresponding {@link io.netty.channel.Channel} type using {@link
        allProvided || nonProvided,
  public <T> NettyServerBuilder withChildOption(ChannelOption<T> option, T value) {

  @CanIgnoreReturnValue
  public NettyServerBuilder maxConnectionAgeGrace(long maxConnectionAgeGrace, TimeUnit timeUnit) {

   * #workerEventLoopGroup(EventLoopGroup)} and {@link #bossEventLoopGroup(EventLoopGroup)}. For
  @CanIgnoreReturnValue
    this.channelOptions.put(option, value);
  /**
  protected ServerBuilder<?> delegate() {
  /**
    if (group != null) {
        permitKeepAliveTimeInNanos,
  public NettyServerBuilder useTransportSecurity(InputStream certChain, InputStream privateKey) {
import java.util.ArrayList;
        "All of BossEventLoopGroup, WorkerEventLoopGroup and ChannelType should be provided or "
  private NettyServerBuilder(SocketAddress address) {
   *
   * NioServerSocketChannel} must use {@link io.netty.channel.nio.NioEventLoopGroup} for both boss
  public NettyServerBuilder initialFlowControlWindow(int initialFlowControlWindow) {
   */
    return this;
    maxConnectionAgeGraceInNanos = timeUnit.toNanos(maxConnectionAgeGrace);

  // 1MiB
    this.autoFlowControl = true;

   * Creates a server builder that will bind to the given port.
   * Sets the maximum size of metadata allowed to be received. This is cumulative size of the
      SharedResourcePool.forResource(Utils.DEFAULT_WORKER_EVENT_LOOP_GROUP);
import com.google.errorprone.annotations.InlineMe;
    checkState(!freezeProtocolNegotiatorFactory,
        && workerEventLoopGroupPool != DEFAULT_WORKER_EVENT_LOOP_GROUP_POOL;
    checkArgument(maxConnectionAge > 0L, "max connection age must be positive: %s",
   *
    if (maxConnectionIdleInNanos >= AS_LARGE_AS_INFINITE) {
        keepAliveTimeout);
  /**
    return this;
   * @deprecated Use {@link #maxInboundMetadataSize} instead
  }

    }
   * keep-alive without approval from the service owner. Otherwise, they may experience failures in
    this.protocolNegotiatorFactory = ProtocolNegotiators.serverPlaintextFactory();
    return this;
   * #channelType(Class)} and {@link #bossEventLoopGroup(EventLoopGroup)}. For example, {@link
    this.freezeProtocolNegotiatorFactory = true;
  /**
import io.grpc.internal.InternalServer;
  /**
    return new NettyServerBuilder(address);
   * usually only used if the specific {@code ServerChannel} requires complex logic which requires
   * @param address the socket address on which the server is to be bound.
   * significant amount of traffic and CPU usage, so clients and servers should be conservative in
    this.maxHeaderListSize = max;
   * available, otherwise using {@link NioServerSocketChannel}.
   * outstanding RPCs became zero or the connection establishment. An unreasonably small value might
    }
   *
  @CanIgnoreReturnValue
 *     http://www.apache.org/licenses/LICENSE-2.0
    serverImplBuilder = new ServerImplBuilder(new NettyClientTransportServersBuilder());
  public NettyServerBuilder workerEventLoopGroup(EventLoopGroup group) {
      protocolNegotiatorFactory = ProtocolNegotiators.serverTlsFactory(sslContext);
   * <p>The server won't take ownership of the given EventLoopGroup. It's caller's responsibility
   * Specifies a channel option. As the underlying channel as well as network implementation may
  /**
 */
  NettyServerBuilder(SocketAddress address, ProtocolNegotiator.ServerFactory negotiatorFactory) {

  private final Map<ChannelOption<?>, Object> channelOptions = new HashMap<>();
            + "neither should be");
   * tuning, use {@link #flowControlWindow(int)}. By default, auto flow control is enabled with
    checkState(!freezeProtocolNegotiatorFactory,
   */
   * Sets the size of metadata that clients are advised to not exceed. When a metadata with size
    protocolNegotiatorFactory = ProtocolNegotiators.serverTlsFactory(sslContext);
  void eagAttributes(Attributes eagAttributes) {
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">
  @Override
   * soon as the main thread completes.
  @CanIgnoreReturnValue
    permitKeepAliveTimeInNanos = timeUnit.toNanos(keepAliveTime);
        maxConnectionIdle);
import io.netty.channel.ChannelOption;

        maxConnectionAge);
   *
   */
   * flow control tuning using bandwidth-delay product algorithm. To disable auto flow control
  }
    this.childChannelOptions.put(option, value);
   *
  @Override
  }
   *
   * <p>It's an optional parameter. If the user has not provided one when the server is built, the
  @CanIgnoreReturnValue
  }
  private int maxRstCount;
  @InlineMe(replacement = "this.maxInboundMessageSize(maxMessageSize)")
  }
import java.util.Map;
   * @return the server builder.
   * <p>Grpc uses non-daemon {@link Thread}s by default and thus a {@link io.grpc.Server} will
import io.grpc.ServerStreamTracer;
   */
    this.maxConcurrentCallsPerConnection = maxCalls;
  private long keepAliveTimeoutInNanos = DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS;
import static com.google.common.base.Preconditions.checkState;
  }
   * cancelled, allowing the connection to terminate. {@code Long.MAX_VALUE} nano seconds or an
  @CanIgnoreReturnValue
  @CanIgnoreReturnValue


      List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
   * Sets the TLS context to use for encryption. Providing a context enables encryption. It must
        childChannelOptions,
    if (keepAliveTimeInNanos >= AS_LARGE_AS_INFINITE) {
   * builder will use the default one which is static.

  public NettyServerBuilder channelType(Class<? extends ServerChannel> channelType) {
    return this;
  @CanIgnoreReturnValue
  public NettyServerBuilder addListenAddress(SocketAddress listenAddress) {
  }
      // This should likely be some other, easier to catch exception.
   * @param port the port on which the server is to be bound.
   *
  private Attributes eagAttributes = Attributes.EMPTY;
   */
  private ObjectPool<? extends EventLoopGroup> workerEventLoopGroupPool =
import io.grpc.Attributes;
   * <p>By default there is no limit.
    return maxInboundMessageSize(maxMessageSize);
    checkState(!freezeProtocolNegotiatorFactory,
        maxHeaderListSize,
        keepAliveTime);
  }
    return this;
    this.maxHeaderListSize = bytes;

    } catch (SSLException e) {
    try {
    SslContext sslContext;
public final class NettyServerBuilder extends ForwardingServerBuilder<NettyServerBuilder> {
  @VisibleForTesting
    maxConnectionAgeInNanos = timeUnit.toNanos(maxConnectionAge);
   */


import java.io.File;
   * other.
import io.grpc.ServerCredentials;
   * <p>You either use this or {@link #channelFactory(io.netty.channel.ChannelFactory)} if your
      throw new RuntimeException(e);
   * io.netty.channel.nio.NioEventLoopGroup}, otherwise your server won't start.
  }

      maxConnectionAgeInNanos = MIN_MAX_CONNECTION_AGE_NANO;
    return new NettyServer(
  private final List<SocketAddress> listenAddresses = new ArrayList<>();
 * See the License for the specific language governing permissions and
   *
  @CanIgnoreReturnValue
   * @return the server builder
   * to shut it down when it's desired.
    return this;
   * Adds an additional address for this server to listen on.  Callers must ensure that all socket
    if (maxConnectionIdleInNanos < MIN_MAX_CONNECTION_IDLE_NANO) {

  public final NettyServerBuilder protocolNegotiator(ProtocolNegotiator protocolNegotiator) {
   * @deprecated Call {@link #maxInboundMessageSize} instead. This method will be removed in a
   * Provides the boss EventGroupLoop to the server.
    }
        negotiator,
      maxConnectionIdleInNanos = MIN_MAX_CONNECTION_IDLE_NANO;
  }
    this.listenAddresses.add(address);
    return this;
      maxRstStream = MAX_RST_COUNT_DISABLED;
  private int softLimitHeaderListSize = GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE;
  public NettyServerBuilder permitKeepAliveWithoutCalls(boolean permit) {
   * Creates a server builder configured with the given {@link SocketAddress}.
   * larger than the soft limit is encountered there will be a probability the RPC will fail. The
   */
    this.autoFlowControl = false;
    checkArgument(bytes >= 0, "bytes must be non-negative: %s", bytes);

    return this;
  @CanIgnoreReturnValue

   * A simple solution to this problem is to call {@link io.grpc.Server#awaitTermination()} to
  private int maxMessageSize = DEFAULT_MAX_MESSAGE_SIZE;
  void assertEventLoopsAndChannelType() {
        && bossEventLoopGroupPool != DEFAULT_BOSS_EVENT_LOOP_GROUP_POOL

      ObjectPool<? extends EventLoopGroup> bossEventLoopGroupPool) {
        maxConnectionAgeInNanos,
  void setTracingEnabled(boolean value) {
   * max connection age.
   * Sets the initial flow control window in bytes. Setting initial flow control window enables auto
  }
import java.net.SocketAddress;
  }
  }
  @CanIgnoreReturnValue
      sslContext = GrpcSslContexts.forServer(certChain, privateKey).build();
    return forAddress(new InetSocketAddress(port));
import java.util.List;
   * may ignore this value applications should consider it a hint.
   * secondsPerWindow. When exceeded on a connection, the connection is closed. This can reduce the
 */
   */
  public NettyServerBuilder maxConnectionAge(long maxConnectionAge, TimeUnit timeUnit) {
    if (result.error != null) {
   * Sets whether to allow clients to send keep-alive HTTP/2 PINGs even if there are no outstanding
    this.softLimitHeaderListSize = soft;
    return this;
  private boolean permitKeepAliveWithoutCalls;
   * <p>Grpc uses non-daemon {@link Thread}s by default and thus a {@link io.grpc.Server} will
  public NettyServerBuilder maxMessageSize(int maxMessageSize) {
   * when the channel is built, the builder will use the default one which is static.
   * usage.

   * @param address the socket address on which the server is to be bound.
   * #sslContext(SslContext)}.
  /**
   * HTTP/2's SETTINGS_MAX_HEADER_LIST_SIZE</a>. The default is 8 KiB.
    checkNotNull(channelType, "channelType");
      throw new IllegalArgumentException(result.error);
   * terminated. An unreasonably small value might be increased.  A random jitter of +/-10% will be
  @Override
    }
   *
    checkState(
   *
   * entries with some overhead, as defined for
    }
        maxConnectionIdleInNanos,
   * when the channel is built, the builder will use the default one which is static.
   * example, {@link NioServerSocketChannel} must use {@link
      maxConnectionAgeInNanos = MAX_CONNECTION_AGE_NANOS_DISABLED;
        workerEventLoopGroupPool,
    return this;
        forceHeapBuffer,
/*
  /**
  public static final int DEFAULT_FLOW_CONTROL_WINDOW = 1024 * 1024;
    return this;
   * setting this too low can cause errors for legimitate clients.
  @CanIgnoreReturnValue
  NettyServerBuilder workerEventLoopGroupPool(
    checkArgument(soft > 0, "softLimitHeaderListSize must be positive: %s", soft);
   * @since 1.3.0
  static final long MAX_CONNECTION_AGE_NANOS_DISABLED = Long.MAX_VALUE;
   * Provides the worker EventGroupLoop to the server.
   *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.netty.channel.ServerChannel;
import io.grpc.internal.KeepAliveManager;
   * HTTP/2's SETTINGS_MAX_HEADER_LIST_SIZE</a>. The default is 8 KiB.
  }
    checkArgument(keepAliveTime > 0L, "keepalive time must be positive：%s", keepAliveTime);
        maxConnectionAgeGrace);
 * Copyright 2014 The gRPC Authors
   * connection. The default is 5 minutes.
import static com.google.common.base.Preconditions.checkArgument;
   * what they use and accept.
