      ThreadFactory threadFactory) {
    return getEpollChannelOption("TCP_USER_TIMEOUT");
      throw new RuntimeException("Cannot load EpollEventLoopGroup", e);
  }
      if (forceHeapBuffer || !defaultPreferDirect) {
    private final int numEventLoops;
      throw new RuntimeException("Exception while checking Epoll availability", e);

  }
      instance.shutdownGracefully(0, 0, TimeUnit.SECONDS);
        PooledByteBufAllocator.defaultNumHeapArena(),
      Class<? extends Channel> channelType = Class
      return Status.UNAVAILABLE.withDescription("unresolved address").withCause(t);
import java.util.logging.Logger;
import static io.netty.util.CharsetUtil.UTF_8;
    try {
      return false;
    private final Http2FlowController remote;
  }
      // Use Netty's DefaultThreadFactory in order to get the benefit of FastThreadLocal.
      throw new RuntimeException("Cannot create Epoll EventLoopGroup", e);

      return value.length * 4 / 3;
      String allocType = System.getProperty("io.netty.allocator.type", "pooled");
        default:
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2InboundHeaders;
        // ClosedChannelException, with a cause that provides more information, which is exactly
/**
      }
          new Object[] { forceHeapBuffer, defaultPreferDirect });

        return new NioServerSocketChannel();
      if (numEventLoops == 0 && System.getProperty("io.netty.eventLoopThreads") == null) {
  public static Http2Headers convertClientHeaders(Metadata headers,
  }
    if (t instanceof ClosedChannelException) {
import static io.grpc.internal.TransportFrameUtil.toHttp2Headers;
    } else {
      return name;
      // Fast path - sometimes copy.
        toHttp2Headers(headers),
      maxOrder = 8;
      extraT.initCause(t);
    int i = 0;
    Integer timeoutMillis = config.getOption(SO_TIMEOUT);

    // Discard any application supplied duplicates of the reserved headers
        return ByteBufAllocatorPreferHeapHolder.allocator;
        (double) (h2HeadersSize - softLimitHeaderListSize) / (double) (maxHeaderListSize
        logger.log(Level.FINE, "Using unpooled allocator");

      throw new RuntimeException("Cannot load EpollDomainSocketChannel", e);
import io.netty.channel.EventLoopGroup;
    public String toString() {
  public static int getH2HeadersSize(Http2Headers http2Headers) {
      this.eventLoopGroupType = eventLoopGroupType;
              .invoke(null);
    }
    if (s.getCode() != Status.Code.UNKNOWN) {
    }
  // Must call when epoll is available
    if (t instanceof DecoderException && t.getCause() instanceof SSLException) {
      for (int i = 0; i < h.numHeaders(); i++) {
  }
        // will make sure no direct buffer is ever created.
    }
        case EPOLL:
  static InternalChannelz.SocketOptions getSocketOptions(Channel channel) {
    private final Http2Stream connectionStream;
      return size;
  }
  // This class is initialized on first use, thus provides delayed allocator creation.
    } catch (ClassNotFoundException e) {
    }
      DEFAULT_BOSS_EVENT_LOOP_GROUP = new DefaultEventLoopGroupResource(
      return Status.INTERNAL.withDescription("http2 exception").withCause(t);
  }
  static ChannelOption<Integer> maybeGetTcpUserTimeoutOption() {
    Preconditions.checkNotNull(method, "method");
    }
  private static final int HEADER_ENTRY_OVERHEAD = 32;
      Class<? extends ServerChannel> serverSocketChannel =
      // See the implementation of MultithreadEventLoopGroup.  DEFAULT_EVENT_LOOP_THREADS there
   */
      DEFAULT_SERVER_CHANNEL_FACTORY = nioServerChannelFactory();
    }
    } catch (Exception e) {
        preferDirect,
      throw new RuntimeException("Cannot load EpollSocketChannel", e);
            - softLimitHeaderListSize);
      AsciiString authority,
      return (Throwable)
      return false;

        size += HEADER_ENTRY_OVERHEAD;
    Preconditions.checkNotNull(authority, "authority");
        // Assuming neither gRPC nor netty are using allocator.directBuffer() to request
        // flush can be the first operation to notice the closure. Those exceptions are a
    }
      int parallelism,
      GrpcHttp2InboundHeaders h = (GrpcHttp2InboundHeaders) http2Headers;
 */
 * Copyright 2014 The gRPC Authors
      // doesn't have the original closure information. Proper error processing requires remembering
  private static final Logger logger = Logger.getLogger(Utils.class.getName());
    if (http2Headers instanceof GrpcHttp2InboundHeaders) {
import io.netty.channel.ChannelFactory;
  /**
    }
      switch (eventLoopGroupType) {
    if (t instanceof Http2Exception) {
 * See the License for the specific language governing permissions and
import io.grpc.InternalMetadata;
import com.google.common.base.Preconditions;
      // See the implementation of PooledByteBufAllocator.  DEFAULT_MAX_ORDER in there is
    return null;
    if (t instanceof UnresolvedAddressException) {
    return seq.toString().getBytes(UTF_8);

    } catch (ClassNotFoundException e) {
    private static final ByteBufAllocator allocator = createByteBufAllocator(false);
          .forName("io.netty.channel.epoll.EpollSocketChannel").asSubclass(Channel.class);
        preferDirect ? PooledByteBufAllocator.defaultNumDirectArena() : 0,

      return Class


import static io.netty.channel.ChannelOption.SO_LINGER;
  private static Throwable getEpollUnavailabilityCause() {
          .forName("io.netty.channel.epoll.EpollDomainSocketChannel").asSubclass(Channel.class);
      GrpcHttp2InboundHeaders h = (GrpcHttp2InboundHeaders) http2Headers;
import io.netty.buffer.UnpooledByteBufAllocator;
      public ServerChannel newChannel() {
import java.util.Locale;
  public static final Class<? extends Channel> DEFAULT_CLIENT_CHANNEL_TYPE;
    Integer lingerSeconds = config.getOption(SO_LINGER);
  }
    DefaultEventLoopGroupResource(

    }

      if (bytes[bytes.length - suffix.length + i] != suffix[i]) {

import io.grpc.Metadata;
import io.grpc.netty.NettySocketSupport.NativeSocketOptions;
import io.netty.handler.codec.http2.Http2Exception;
    if (t instanceof IOException) {
    }
import io.grpc.Status;
      maxOrder = PooledByteBufAllocator.defaultMaxOrder();
    // the binary header is not decoded yet, no need to add overhead.
  public static ByteBufAllocator getByteBufAllocator(boolean forceHeapBuffer) {
    // arbitrary binary data, not just ASCII.
  private static <T> ChannelOption<T> getEpollChannelOption(String optionName) {
  private static Constructor<? extends EventLoopGroup> epollEventLoopGroupConstructor() {
      }

import io.netty.buffer.ByteBufAllocator;
        userAgent);
    public EventLoopGroup create() {
    }
 *
    } catch (ClassNotFoundException e) {
  @Nullable
        throw new RuntimeException("ChannelOption(" + optionName + ") is not available", e);
              .asSubclass(ServerChannel.class);
        defaultPath,
      return Status.UNAVAILABLE.withDescription("ssl exception").withCause(t);
      EPOLL_EVENT_LOOP_GROUP_CONSTRUCTOR = epollEventLoopGroupConstructor();
    headers.discardAll(GrpcUtil.USER_AGENT_KEY);
      return InternalMetadata.newMetadata(h.numHeaders(), h.namesAndValues());
      EPOLL_EVENT_LOOP_GROUP_CONSTRUCTOR = null;
  private static final byte[] binaryHeaderSuffixBytes =
    if (lingerSeconds != null) {
  public static final AsciiString HTTP_GET_METHOD = AsciiString.of("GET");
  public static final ChannelFactory<? extends ServerChannel> DEFAULT_SERVER_CHANNEL_FACTORY;
import static io.grpc.internal.GrpcUtil.CONTENT_TYPE_KEY;
import io.grpc.InternalChannelz;
      Metadata.BINARY_HEADER_SUFFIX.getBytes(US_ASCII);
            (ChannelOption<T>) Class.forName("io.netty.channel.epoll.EpollChannelOption")
            maybeAddBinaryHeaderOverhead(h.namesAndValues()[2 * i], h.namesAndValues()[2 * i + 1]);
    FlowControlReader(Http2Connection connection) {
      // ClosedChannelException is used for all operations after the Netty channel is closed. But it
  }
  }
    }
    }
        method,
    byte[][] headerValues = new byte[http2Headers.size() * 2][];
  public static final Resource<EventLoopGroup> NIO_BOSS_EVENT_LOOP_GROUP

/*
      for (Map.Entry<String, String> entry : nativeOptions.otherInfo.entrySet()) {
  public static final Class<? extends Channel> EPOLL_DOMAIN_CLIENT_CHANNEL_TYPE;
  }

          return createEpollEventLoopGroup(numEventLoops, threadFactory);
    }
    NIO,
  // Must call when epoll is available
  }
  public static final AsciiString CONTENT_TYPE_HEADER = AsciiString.of(CONTENT_TYPE_KEY.name());
      return Status.UNKNOWN.withDescription("channel closed").withCause(extraT);
            System.getProperty("io.grpc.netty.useCustomAllocator", "true"))) {
          remote.windowSize(connectionStream));
  static {
    private static final ByteBufAllocator allocator = createByteBufAllocator(true);
    for (Map.Entry<CharSequence, CharSequence> entry : http2Headers) {


      throw new RuntimeException("Cannot load EpollServerSocketChannel", e);
    if (bytes == null || suffix == null || bytes.length < suffix.length) {
  public static final Resource<EventLoopGroup> DEFAULT_WORKER_EVENT_LOOP_GROUP;
      // 11, which makes chunk size to be 8192 << 11 = 16 MiB.  We want the chunk size to be
  public static final AsciiString STATUS_OK = AsciiString.of("200");
      return false;
    Status s = Status.fromThrowable(t);
      return channelType;
    }
      logger.log(Level.FINE, "Epoll is not available, using Nio.", getEpollUnavailabilityCause());
      DEFAULT_CLIENT_CHANNEL_TYPE = epollChannelType();
    headers.discardAll(GrpcUtil.TE_HEADER);
      }
      DEFAULT_SERVER_CHANNEL_FACTORY = new ReflectiveChannelFactory<>(epollServerChannelType());
          local.windowSize(connectionStream),

      headerValues[i++] = bytes(entry.getKey());
    };

        this.numEventLoops = numEventLoops;
    // Discard any application supplied duplicates of the reserved headers
  }
  public static boolean shouldRejectOnMetadataSizeSoftLimitExceeded(
      int size = 0;
        continue;

      b.setSocketOptionLingerSeconds(lingerSeconds);
    if (http2Headers instanceof GrpcHttp2InboundHeaders) {
  }
    double failProbability =
  private static byte[][] convertHeadersToArray(Http2Headers http2Headers) {
    } catch (ClassNotFoundException e) {
      DEFAULT_WORKER_EVENT_LOOP_GROUP = NIO_WORKER_EVENT_LOOP_GROUP;
          Class
    ChannelConfig config = channel.config();
  private static boolean endsWith(byte[] bytes, byte[] suffix) {

              .getDeclaredMethod("isAvailable")
      b.setSocketOptionTimeoutMillis(timeoutMillis);
  public static Metadata convertHeaders(Http2Headers http2Headers) {
      headerValues[i++] = bytes(entry.getValue());
      remote = connection.local().flowController();
    }
import io.netty.handler.codec.http2.Http2Headers;


      }


      return (boolean) (Boolean)
class Utils {
      this.name = name;
  public static final AsciiString CONTENT_TYPE_GRPC = AsciiString.of(GrpcUtil.CONTENT_TYPE_GRPC);
    }
    } catch (NoSuchMethodException e) {
    for (Map.Entry<ChannelOption<?>, Object> opt : config.getOptions().entrySet()) {
  // This class is initialized on first use, thus provides delayed allocator creation.
  public static final AsciiString TE_HEADER = AsciiString.of(GrpcUtil.TE_HEADER.name());
      connectionStream = connection.connectionStream();
    @Override
    }

    private final EventLoopGroupType eventLoopGroupType;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http2.Http2Stream;
  @CheckReturnValue
    // The API allows returning null but not sure if it can happen in practice.
    }
    if (timeoutMillis != null) {
import java.lang.reflect.Constructor;
          .newInstance(parallelism, threadFactory);
  }
      ChannelOption<?> key = opt.getKey();
      EPOLL_DOMAIN_CLIENT_CHANNEL_TYPE = epollDomainSocketChannelType();
      return str.isEntireArrayUsed() ? str.array() : str.toByteArray();
      Object value = opt.getValue();

      logger.log(
    if (endsWith(name, binaryHeaderSuffixBytes)) {
    private final String name;
      try {
    NativeSocketOptions nativeOptions
      } catch (Exception e) {
    } catch (Exception e) {
      return EPOLL_EVENT_LOOP_GROUP_CONSTRUCTOR
        size += h.namesAndValues()[2 * i].length;
    } catch (ClassNotFoundException e) {
  static final class FlowControlReader implements TransportTracer.FlowControlReader {

  public static Status statusFromThrowable(Throwable t) {
    public void close(EventLoopGroup instance) {
        return UnpooledByteBufAllocator.DEFAULT;
      return InternalMetadata.newMetadata(h.numHeaders(), h.namesAndValues());
  @VisibleForTesting
    }
    // Decide default channel types and EventLoopGroup based on Epoll availability
    return new ChannelFactory<ServerChannel>() {
    return value.length;
      return new TransportTracer.FlowControlWindows(
import io.netty.channel.ChannelOption;
    try {
 */
import io.netty.util.AsciiString;
      b.addOption(key.name(), String.valueOf(value));
      size += entry.getKey().length();
    } else {
    }

        b.addOption(entry.getKey(), entry.getValue());
import javax.annotation.Nullable;
import com.google.common.annotations.VisibleForTesting;
    }

        scheme,
  private static final class ByteBufAllocatorPreferDirectHolder {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    Preconditions.checkNotNull(defaultPath, "defaultPath");
}
  }
    }
    checkState(EPOLL_EVENT_LOOP_GROUP_CONSTRUCTOR != null, "Epoll is not available");
          Class
              .forName("io.netty.channel.epoll.Epoll")

    try {
    // The Netty AsciiString class is really just a wrapper around a byte[] and supports
    }
      // this is normal if netty-epoll runtime dependency doesn't exist.
      ThreadFactory threadFactory = new DefaultThreadFactory(name, /* daemon= */ true);
      DEFAULT_BOSS_EVENT_LOOP_GROUP = NIO_BOSS_EVENT_LOOP_GROUP;
        return
    return InternalMetadata.newMetadata(convertHeadersToArray(http2Headers));
  }
      // the error that occurred before this one and using it instead.
      // the _present window_ provided by the remote that allows data to be sent. They are
      @Override
      Class<? extends Channel> channelType = Class
  public static Http2Headers convertServerHeaders(Metadata headers) {
  }
  }
      boolean defaultPreferDirect = PooledByteBufAllocator.defaultPreferDirect();

              .forName("io.netty.channel.epoll.Epoll")
import com.google.errorprone.annotations.CheckReturnValue;
    headers.discardAll(GrpcUtil.TE_HEADER);
        return Status.UNAVAILABLE.withDescription("channel closed").withCause(t);
import io.netty.handler.codec.http2.Http2FlowController;
  private static final class DefaultEventLoopGroupResource implements Resource<EventLoopGroup> {
      GrpcHttp2InboundHeaders h = (GrpcHttp2InboundHeaders) http2Headers;
    try {
    return b.build();
      return ByteBufAllocator.DEFAULT;
  }
      AsciiString method,
   * null.
    if (System.getProperty("io.netty.allocator.maxOrder") == null) {
import java.util.logging.Level;
      return s;
        return false;
import static io.netty.channel.ChannelOption.SO_TIMEOUT;
          .getConstructor(Integer.TYPE, ThreadFactory.class);
    return GrpcHttp2OutboundHeaders.serverResponseHeaders(toHttp2Headers(headers));
      }
    return size;
      local = connection.remote().flowController();
 *     http://www.apache.org/licenses/LICENSE-2.0
        authority,
        // specifically for direct buffers, which is true as I just checked, setting arenas to 0
    }

        maxOrder,
      size += HEADER_ENTRY_OVERHEAD;
import static io.grpc.internal.TransportFrameUtil.toRawSerializedHeaders;
      AsciiString str = (AsciiString) seq;
  private static int maybeAddBinaryHeaderOverhead(byte[] name, byte[] value) {
    try {
      logger.log(Level.FINE, "Using default allocator");
    }
    }
import java.util.concurrent.TimeUnit;
    return new PooledByteBufAllocator(
    headers.discardAll(CONTENT_TYPE_KEY);
  private Utils() {
    public TransportTracer.FlowControlWindows read() {
    EPOLL
      return channelType;
      // opposites.
    }
        int numEventLoops, String name, EventLoopGroupType eventLoopGroupType) {
 * you may not use this file except in compliance with the License.
      size += entry.getValue().length();
      logger.log(Level.FINE, "Forcing maxOrder=" + maxOrder);
 * limitations under the License.

import io.netty.util.concurrent.DefaultThreadFactory;
import java.io.IOException;
import io.netty.handler.codec.http2.Http2Connection;
    // Slow path - copy.
    }

        PooledByteBufAllocator.defaultUseCacheForAllThreads());
import io.netty.channel.ChannelConfig;
      int h2HeadersSize, int softLimitHeaderListSize, int maxHeaderListSize) {
import static com.google.common.base.Preconditions.checkState;
          1, "grpc-default-boss-ELG", EventLoopGroupType.EPOLL);
  public static Http2Headers convertTrailers(Metadata trailers, boolean headersSent) {
    int size = 0;
      return serverSocketChannel;
    }
      DEFAULT_WORKER_EVENT_LOOP_GROUP = new DefaultEventLoopGroupResource(
      EPOLL_DOMAIN_CLIENT_CHANNEL_TYPE = null;
        PooledByteBufAllocator.defaultSmallCacheSize(),


    logger.log(Level.FINE, "Creating allocator, preferDirect=" + preferDirect);
 * Unless required by applicable law or agreed to in writing, software
  // Must call when epoll is available
    if (Boolean.parseBoolean(
import java.util.Map;


  @Nullable
  private static ByteBufAllocator createByteBufAllocator(boolean preferDirect) {
        = NettySocketSupport.getNativeSocketOptions(channel);
 * You may obtain a copy of the License at

      throw new RuntimeException("EpollEventLoopGroup constructor not found", e);
import java.nio.channels.ClosedChannelException;
import io.netty.channel.ServerChannel;
        case NIO:
  }
        // If the remote closes the connection while the event loop is processing, then a write or

              .forName("io.netty.channel.epoll.EpollServerSocketChannel")
      // look.
    @Override
 *

    return InternalMetadata.newMetadata(convertHeadersToArray(http2Headers));
import javax.net.ssl.SSLException;
import io.netty.channel.ReflectiveChannelFactory;
 *
      // zpencer: Can a netty option be null?

          return new NioEventLoopGroup(numEventLoops, threadFactory);
  // Must call when epoll is available
  private static final Constructor<? extends EventLoopGroup> EPOLL_EVENT_LOOP_GROUP_CONSTRUCTOR;
import io.netty.util.NettyRuntime;
      //
  private static Class<? extends ServerChannel> epollServerChannelType() {
      // Netty uses an exception that has no stack trace, while we would never hope to show this to
      if (allocType.toLowerCase(Locale.ROOT).equals("unpooled")) {
    } else {


        this.numEventLoops = NettyRuntime.availableProcessors();
    }
      // 'local' in Netty is the _controller_ that controls inbound data. 'local' in Channelz is
    // Let's be paranoid and do null checking just in case.
      }
import io.netty.channel.Channel;
      return e;
    if (isEpollAvailable()) {
  }
import io.grpc.internal.TransportTracer;
    return s;
    return true;
      // allocation from PooledByteBufAllocator.  Here we reduce the default number of threads by
package io.grpc.netty;
  public static final Resource<EventLoopGroup> DEFAULT_BOSS_EVENT_LOOP_GROUP;
import io.grpc.internal.SharedResourceHolder.Resource;
      if (t.getCause() != null) {

  private static EventLoopGroup createEpollEventLoopGroup(
      // defaults to NettyRuntime.availableProcessors() * 2.  We don't think we need that many
    return GrpcHttp2OutboundHeaders.serverResponseTrailers(toHttp2Headers(trailers));
  static boolean isEpollAvailable() {
  }
import io.netty.channel.nio.NioEventLoopGroup;
import io.grpc.internal.GrpcUtil;
import static java.nio.charset.StandardCharsets.US_ASCII;
  }
import java.nio.channels.UnresolvedAddressException;
  private static Class<? extends Channel> epollChannelType() {
      if (key.equals(SO_LINGER) || key.equals(SO_TIMEOUT)) {
    // Prevents instantiation
        PooledByteBufAllocator.defaultPageSize(),
  public static Metadata convertTrailers(Http2Headers http2Headers) {
import io.netty.handler.codec.DecoderException;
    return toRawSerializedHeaders(headerValues);
      DEFAULT_CLIENT_CHANNEL_TYPE = NioSocketChannel.class;
      return Status.UNAVAILABLE.withDescription("io exception").withCause(t);
  public static final AsciiString HTTP = AsciiString.of("http");
      AsciiString userAgent) {
    if (http2Headers instanceof GrpcHttp2InboundHeaders) {

  @SuppressWarnings("unchecked")
    } catch (Exception e) {
    }
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    headers.discardAll(CONTENT_TYPE_KEY);
        // what we'd hope for.
  public static final AsciiString USER_AGENT = AsciiString.of(GrpcUtil.USER_AGENT_KEY.name());
      logger.log(Level.FINE, "Using default maxOrder=" + maxOrder);
          "Using custom allocator: forceHeapBuffer={0}, defaultPreferDirect={1}",
    try {
import java.util.concurrent.ThreadFactory;
      } else {
    int maxOrder;
      // users, if it happens having the extra information may provide a small hint of where to
 * Common utility methods.


  public static final AsciiString HTTP_METHOD = AsciiString.of(GrpcUtil.HTTP_METHOD);
              .invoke(null);
    if (seq instanceof AsciiString) {

   * Returns TCP_USER_TIMEOUT channel option for Epoll channel if Epoll is available, otherwise
    private final Http2FlowController local;

      return convertServerHeaders(trailers);
    if (!headersSent) {
    headers.discardAll(GrpcUtil.USER_AGENT_KEY);
      ClosedChannelException extraT = new ClosedChannelException();
      }
      AsciiString scheme,
      // 2MiB, thus reducing the maxOrder to 8.
        return ByteBufAllocatorPreferDirectHolder.allocator;
  }
  }

                .get(null);
      // threads.  The overhead of a thread includes file descriptors and at least one chunk
import io.netty.channel.socket.nio.NioServerSocketChannel;
          .forName("io.netty.channel.epoll.EpollEventLoopGroup").asSubclass(EventLoopGroup.class)
    @Override

  private static Class<? extends Channel> epollDomainSocketChannelType() {
import io.netty.buffer.PooledByteBufAllocator;
        size +=
      // Constants are pooled, so there should only be one instance of each constant
      = new DefaultEventLoopGroupResource(0, "grpc-nio-worker-ELG", EventLoopGroupType.NIO);
    if (h2HeadersSize < softLimitHeaderListSize) {

    }
  }
    return Math.random() < failProbability;
    @Override
      }
  public static final AsciiString TE_TRAILERS = AsciiString.of(GrpcUtil.TE_TRAILERS);
          0, "grpc-default-worker-ELG", EventLoopGroupType.EPOLL);
      b.setTcpInfo(nativeOptions.tcpInfo); // may be null
  public static final AsciiString HTTPS = AsciiString.of("https");
                .getField(optionName)
  private static final class ByteBufAllocatorPreferHeapHolder {
      }
  private static ChannelFactory<ServerChannel> nioServerChannelFactory() {
  private static byte[] bytes(CharSequence seq) {
          Level.FINE,
    if (isEpollAvailable()) {
              .getDeclaredMethod("unavailabilityCause")
    }
  public static final Resource<EventLoopGroup> NIO_WORKER_EVENT_LOOP_GROUP
    }
  }
  }
      AsciiString defaultPath,
  @Nullable
    for (int i = 0; i < suffix.length; i++) {
 * Licensed under the Apache License, Version 2.0 (the "License");


    if (nativeOptions != null) {
    return GrpcHttp2OutboundHeaders.clientRequestHeaders(

    }
  private enum EventLoopGroupType {
    }
    InternalChannelz.SocketOptions.Builder b = new InternalChannelz.SocketOptions.Builder();
    for (Map.Entry<CharSequence, CharSequence> entry : http2Headers) {
      }
      // half.
          Class
      } else {
  }
      = new DefaultEventLoopGroupResource(1, "grpc-nio-boss-ELG", EventLoopGroupType.NIO);
      // in java, SO_TIMEOUT only applies to receiving
    try {
        PooledByteBufAllocator.defaultNormalCacheSize(),
      }
          throw new AssertionError("Unknown/Unsupported EventLoopGroupType: " + eventLoopGroupType);
