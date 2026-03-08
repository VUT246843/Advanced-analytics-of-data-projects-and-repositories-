        @Nullable S2AStub stub) {
    @Override
            }
    }
import java.util.List;
import io.netty.channel.ChannelInboundHandlerAdapter;
    public List<Object> getReads() {
          },
      this.stub = stub;
      this.channelPool = channelPool;
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0

      this.service = service;
import java.util.Optional;
      readComplete = true;
      for (Object msg : reads) {

        Channel channel,
import io.grpc.Channel;
              ctx.pipeline().remove(this);
        @Nullable S2AIdentity localIdentity, ObjectPool<Channel> channelPool,
  static final class S2AClientProtocolNegotiatorFactory
import io.grpc.netty.GrpcHttp2ConnectionHandler;
import io.netty.channel.ChannelHandlerContext;
 * you may not use this file except in compliance with the License.
            public void onSuccess(SslContext sslContext) {
 *
import io.grpc.internal.GrpcUtil;
              ChannelHandler handler =
      }
   * connections using the S2A.
 *
   *     closed in tests.
              // Delegate the rest of the handshake to the TLS handler. and remove the 
 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.common.util.concurrent.ListenableFuture;
    public void channelReadComplete(ChannelHandlerContext unused) {
  @VisibleForTesting
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
        GrpcHttp2ConnectionHandler grpcHandler,
   * @param stub the stub to use to communicate with S2A. If none is provided the channelPool
    private final @Nullable S2AStub stub;
              ctx.fireExceptionCaught(t);
      BufferReadsHandler bufferReads = new BufferReadsHandler();
      return S2AProtocolNegotiator.createForClient(channelPool, localIdentity, stub);
        s2aStub = this.stub;
                          com.google.common.base.Optional.of(new Runnable() {
      this.localIdentity = localIdentity;
                  InternalProtocolNegotiators.tls(
      } else {
import com.google.common.net.HostAndPort;
                          }),
 */
import com.google.common.annotations.VisibleForTesting;
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
        String hostname,
            @Override
        return new S2AProtocolNegotiator(channelPool, Optional.of(localIdentity), stub);
                          SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR),
      return DEFAULT_PORT;

    private final @Nullable Channel channel;
      }
      reads.add(msg);
    @Override
   * @return a factory for creating a client-side protocol negotiator.
    @Override
          service);
      checkNotNull(channelPool, "Channel pool should not be null.");
      @Nullable S2AStub stub) {
import com.google.common.util.concurrent.MoreExecutors;
      this.channelPool = channelPool;
    }
import com.google.errorprone.annotations.ThreadSafe;
  }
import static com.google.common.base.Preconditions.checkNotNull;

    private final ObjectPool<Channel> channelPool;
   *
    private S2AProtocolNegotiationHandler(
  @VisibleForTesting static final int DEFAULT_PORT = 443;
      return SCHEME;
      this.hostname = hostname;
    }
                      .newHandler(grpcHandler);
          // here and then manually add 'next' when we call fireProtocolNegotiationEvent()
          },
      return HostAndPort.fromString(authority).getHost();
  @VisibleForTesting

    }
      }
   * Creates a {@code S2AProtocolNegotiatorFactory} configured for a client to establish secure
      if (localIdentity == null) {
    }
      return reads;
  }
    @Override

        ObjectPool<Channel> channelPool, @Nullable S2AIdentity localIdentity,
   */
        super.channelReadComplete(ctx);
      }
          service.submit(() -> SslContextFactory.createForClient(s2aStub, hostname, localIdentity));
      checkNotNull(service, "service should not be null.");
              // bufferReads handler.

        this.channel = channelPool.getObject();
    }
              fireProtocolNegotiationEvent(ctx);
    @Override
          new ChannelHandlerAdapter() {
}
          grpcHandler.getNegotiationLogger());
  }
    public AsciiString scheme() {

      this.stub = stub;
            @Override
              ctx.pipeline().remove(bufferReads);
  public static InternalProtocolNegotiator.ClientFactory createClientFactory(
      // Buffer all reads until the TLS Handler is added.
 * Unless required by applicable law or agreed to in writing, software
      }
import com.google.common.util.concurrent.FutureCallback;
        @Nullable S2AStub stub) {

 * See the License for the specific language governing permissions and
      S2AStub s2aStub;
        s2aStub = S2AStub.newInstance(S2AServiceGrpc.newStub(channel));
import io.grpc.netty.InternalProtocolNegotiators;
  private S2AProtocolNegotiatorFactory() {}
      }
   * @param s2aChannelPool a pool of shared channels that can be used to connect to the S2A.
import com.google.common.util.concurrent.Futures;
      implements InternalProtocolNegotiator.ClientFactory {
          // handler but we don't have a next handler _yet_. So we "disable" superclass's behavior
import java.util.ArrayList;

        checkNotNull(channel, "Channel to S2A should not be null");
   * @param localIdentity the identity of the client; if none is provided, the S2A will use the

    protected void handlerAdded0(ChannelHandlerContext ctx) {
import io.grpc.netty.InternalProtocolNegotiator;
import static com.google.common.base.Preconditions.checkArgument;
    private final Optional<S2AIdentity> localIdentity;
          grpcHandler, channel, localIdentity, hostname, service, stub);
    private S2AProtocolNegotiator(ObjectPool<Channel> channelPool,
      if (authority == null) {
    }
  /**
  }
    @VisibleForTesting
import io.netty.handler.ssl.SslContext;
      this.stub = stub;
    private boolean readComplete;
    @Override
                              s2aStub.close();
            @Override
import io.grpc.internal.SharedResourcePool;
import com.google.s2a.proto.v2.S2AServiceGrpc;
      }
          // superclass (InternalProtocolNegotiators.ProtocolNegotiationHandler) expects 'next'


    }
package io.grpc.s2a.internal.handshaker;
  }
 * You may obtain a copy of the License at
    @Override
      super(
    S2AClientProtocolNegotiatorFactory(

    private final @Nullable S2AStub stub;
      Futures.addCallback(
import io.grpc.netty.InternalProtocolNegotiators.ProtocolNegotiationHandler;
  static final class S2AProtocolNegotiator implements ProtocolNegotiator {
/** Factory for performing negotiation of a secure channel using the S2A. */

 * Copyright 2024 The gRPC Authors
    private final ListeningExecutorService service =
  private static final class S2AProtocolNegotiationHandler extends ProtocolNegotiationHandler {

            }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            }
    private final GrpcHttp2ConnectionHandler grpcHandler;
import com.google.common.util.concurrent.ListeningExecutorService;
      String hostname = getHostNameFromAuthority(grpcHandler.getAuthority());
      if (this.stub == null) {
      this.grpcHandler = grpcHandler;
                            @Override
  private static final AsciiString SCHEME = AsciiString.of("https");
public final class S2AProtocolNegotiatorFactory {
import io.grpc.internal.ObjectPool;
import java.util.concurrent.Executors;
/*
      this.localIdentity = localIdentity;
    private final Optional<S2AIdentity> localIdentity;
        Optional<S2AIdentity> localIdentity,
    private final @Nullable S2AIdentity localIdentity;

    }

                            public void run() {
                          null, null)
   *     will be used to create the stub. This is exposed for verifying the stream to S2A gets


        return null;
        @Nullable S2AStub stub) {

    private final ListeningExecutorService service;
            public void handlerAdded(ChannelHandlerContext ctx) {

import io.netty.util.AsciiString;
    @Override

    private final String hostname;
        Optional<S2AIdentity> localIdentity, @Nullable S2AStub stub) {
  static class BufferReadsHandler extends ChannelInboundHandlerAdapter {
      this.localIdentity = localIdentity;
    static S2AProtocolNegotiator createForClient(
      @Nullable S2AIdentity localIdentity, ObjectPool<Channel> s2aChannelPool,
    public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
    private @Nullable Channel channel = null;
    }

    @Override
import javax.annotation.Nullable;
    public int getDefaultPort() {
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
    private final ObjectPool<Channel> channelPool;
    return new S2AClientProtocolNegotiatorFactory(localIdentity, s2aChannelPool, stub);
            public void onFailure(Throwable t) {
              ctx.pipeline().addAfter(ctx.name(), /* name= */ null, handler);

 *
                            }
   *     client's default identity.
        return new S2AProtocolNegotiator(channelPool, Optional.empty(), stub);
      if (readComplete) {
      this.channel = channel;
        super.channelRead(ctx, msg);

      if (this.stub == null) {
    static @Nullable String getHostNameFromAuthority(@Nullable String authority) {
    public void close() {
        ListeningExecutorService service,
    }
      ctx.pipeline().addBefore(ctx.name(), /* name= */ null, bufferReads);
    }
    }

        channelPool.returnObject(channel);
                          sslContext,
    private final List<Object> reads = new ArrayList<>();
import static com.google.common.base.Strings.isNullOrEmpty;
      service.shutdown();

    public void channelRead(ChannelHandlerContext unused, Object msg) {
import io.netty.channel.ChannelHandler;
    }
  /** Negotiates the TLS handshake using S2A. */
      checkNotNull(grpcHandler, "grpcHandler should not be null.");
@ThreadSafe
    public ProtocolNegotiator newNegotiator() {
          new FutureCallback<SslContext>() {
    private final @Nullable S2AStub stub;

import io.netty.channel.ChannelHandlerAdapter;
      if (channel != null) {
      checkArgument(!isNullOrEmpty(hostname), "hostname should not be null or empty.");
      ListenableFuture<SslContext> sslContextFuture =
      return new S2AProtocolNegotiationHandler(
      } else {
          sslContextFuture,
        MoreExecutors.listeningDecorator(Executors.newFixedThreadPool(1));

    checkNotNull(s2aChannelPool, "S2A channel pool should not be null.");
