        usePutForIdempotentMethods);
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
 * You may obtain a copy of the License at
   * Sets the Cronet channel to always use PUT instead of POST. Defaults to false.

    throw new UnsupportedOperationException("call forAddress() instead");
      this.useGetForSafeMethods = useGetForSafeMethods;
      if (network != null) {
   */
    return new CronetChannelBuilder(host, port, cronetEngine);
  }
      this.trafficStatsTag = trafficStatsTag;
        null);
        scheduledExecutorService,
   * the channel is built, the builder will use a static cached thread pool.
  @CanIgnoreReturnValue
import io.grpc.internal.TransportTracer;
 */
 * limitations under the License.
    trafficStatsTag = tag;
    private final Executor executor;

      this.trafficStatsTagSet = trafficStatsTagSet;
  /**
  private CronetChannelBuilder(String host, int port, CronetEngine cronetEngine) {
      this.network = network;
    private final boolean usePutForIdempotentMethods;
import java.util.Collections;

  /**
   * @return the builder to facilitate chaining.

    private final ScheduledExecutorService timeoutService;
   * multiplexed sockets (e.g. HTTP/2 and QUIC) will only be allowed if all channels have the same
      }
   */
import io.grpc.Internal;
        boolean useGetForSafeMethods,
import io.grpc.internal.SharedResourceHolder;
   * on behalf of another application. Caller must hold {@link
    private final boolean alwaysUsePut;
      return null;
      return builder;
import com.google.common.util.concurrent.MoreExecutors;
package io.grpc.cronet;
  public static CronetChannelBuilder forAddress(String name, int port) {
  @DoNotCall("Unsupported. Use forAddress(String, int, CronetEngine) instead")
  private int maxMessageSize = DEFAULT_MAX_MESSAGE_SIZE;
    private final CronetEngine cronetEngine;

        boolean trafficStatsUidSet,
      this.timeoutService = usingSharedScheduler
    @Override
    @Override

        MoreExecutors.directExecutor(),
import org.chromium.net.BidirectionalStream;

    public ScheduledExecutorService getScheduledExecutorService() {
  private int trafficStatsUid;

        builder.setTrafficStatsTag(trafficStatsTag);
  /**

      return timeoutService;
        new TaggingStreamFactory(
    return this;
    private final Network network;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.cronetEngine = Preconditions.checkNotNull(cronetEngine, "cronetEngine");
      return new CronetClientTransport(streamFactory, inetSocketAddr, options.getAuthority(),
  public static CronetChannelBuilder forTarget(String target) {
import io.grpc.internal.ConnectionClientTransport;
      this.trafficStatsUidSet = trafficStatsUidSet;
    return this;
  /**
  public static CronetChannelBuilder forAddress(String host, int port, CronetEngine cronetEngine) {
   * @return the builder to facilitate chaining.

    }
   */
  ClientTransportFactory buildTransportFactory() {
   *     Tags between 0xFFFFFF00 and 0xFFFFFFFF are reserved and used internally by system services
import static com.google.common.base.Preconditions.checkNotNull;
  protected ManagedChannelBuilder<?> delegate() {
/*
  private ScheduledExecutorService scheduledExecutorService;
    checkArgument(maxMessageSize >= 0, "maxMessageSize must be >= 0");
  @Internal

  }


    return this;
        TransportTracer transportTracer,
 *
      this.usePutForIdempotentMethods = usePutForIdempotentMethods;
   */
import java.net.InetSocketAddress;
 * Unless required by applicable law or agreed to in writing, software
      }

 * Copyright 2016 The gRPC Authors

        String url, BidirectionalStream.Callback callback, Executor executor) {
   *     like {@link android.app.DownloadManager} when performing traffic on behalf of an
  static class CronetTransportFactory implements ClientTransportFactory {
    this.maxMessageSize = maxMessageSize;

    TaggingStreamFactory(
            network),
      if (usingSharedScheduler) {
   * may adversely effect performance by prohibiting connection sharing. In other words use of
   * android.Manifest.permission#UPDATE_DEVICE_STATS} permission. By default traffic is
  }
  CronetChannelBuilder setTrafficStatsUid(int uid) {
import io.grpc.ChannelLogger;
    private final StreamBuilderFactory streamFactory;
  }
    public SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds) {
  /**
  private Network network;
        CronetEngine cronetEngine,

    trafficStatsUidSet = true;
        InetSocketAddress.createUnresolved(host, port),
      if (trafficStatsTagSet) {
public final class CronetChannelBuilder extends ForwardingChannelBuilder2<CronetChannelBuilder> {

  public CronetChannelBuilder maxMessageSize(int maxMessageSize) {
    private final int maxMessageSize;
    return new CronetTransportFactory(
    @Override
    private final boolean usingSharedScheduler;
        alwaysUsePut,
        useGetForSafeMethods,
  public CronetChannelBuilder scheduledExecutorService(
            trafficStatsTagSet,
 *
      this.transportTracer = Preconditions.checkNotNull(transportTracer, "transportTracer");
        int trafficStatsTag,
        boolean alwaysUsePut,
        Executor executor,
  private boolean alwaysUsePut = false;
        GrpcUtil.authorityFromHostAndPort(host, port),
   * If true, indicates that the transport may use the GET method for RPCs, and may include the
import java.util.concurrent.ScheduledExecutorService;
        builder.bindToNetwork(network.getNetworkHandle());
  private final TransportTracer.Factory transportTracerFactory = TransportTracer.getDefaultFactory();
    Preconditions.checkNotNull(cronetEngine, "cronetEngine");
   *
import javax.annotation.Nullable;
   */

   * request body in the query params.
  }
          ? SharedResourceHolder.get(GrpcUtil.TIMER_SERVICE) : timeoutService;
        StreamBuilderFactory streamFactory,
  @DoNotCall("Unsupported. Use forAddress(String, int, CronetEngine) instead")
  }
  /**
    private final boolean trafficStatsUidSet;
    }
   * android.net.TrafficStats} for more information. Designed for use when performing an operation
   * If true, indicates that the transport may use the PUT method for RPCs.
   * Sets the maximum message size allowed to be received on the channel. If not called,
import io.grpc.internal.GrpcUtil;
        SocketAddress addr, ClientTransportOptions options, ChannelLogger channelLogger) {

            trafficStatsTag,
    public abstract BidirectionalStream.Builder newBidirectionalStreamBuilder(
        int trafficStatsUid,
  }
          alwaysUsePut, transportTracer, useGetForSafeMethods, usePutForIdempotentMethods);
    }
      return Collections.singleton(InetSocketAddress.class);
   * the tag value were set to 0.
   *
  }
   * attributed to UID of caller.
        int maxMessageSize,
 * distributed under the License is distributed on an "AS IS" BASIS,
   *     application.
import com.google.common.annotations.VisibleForTesting;
    public void close() {
}
import io.grpc.ExperimentalApi;
    throw new UnsupportedOperationException("call forAddress(String, int, CronetEngine) instead");
   * @since 1.12.0
          options.getUserAgent(), options.getEagAttributes(), executor, maxMessageSize,

          cronetEngine
    @Override
  }
  /**
   * <p><b>NOTE:</b>Setting a tag disallows sharing of sockets with channels with other tags, which
import io.grpc.internal.ManagedChannelImplBuilder;
   */
    private final TransportTracer transportTracer;
   * Provides a custom scheduled executor service.
  private final boolean useGetForSafeMethods = false;
   * @param uid the UID to attribute socket traffic caused by this channel.
  private final CronetEngine cronetEngine;
   * StreamBuilderFactory impl that applies TrafficStats tags to stream builders that are produced.
   * may adversely effect performance by prohibiting connection sharing. In other words use of
import android.net.Network;
      this.alwaysUsePut = alwaysUsePut;
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
    return managedChannelImplBuilder;
/** Convenience class for building channels with the cronet transport. */
  /**
        transportTracerFactory.create(),
 * you may not use this file except in compliance with the License.
    return this;
        return buildTransportFactory();
    }

   * Always fails.  Call {@link #forAddress(String, int, CronetEngine)} instead.
    private final boolean trafficStatsTagSet;
    }
    private final int trafficStatsTag;
      }
    public BidirectionalStream.Builder newBidirectionalStreamBuilder(
   *
import java.net.SocketAddress;
    trafficStatsTagSet = true;
      public ClientTransportFactory buildClientTransportFactory() {
            cronetEngine,
   * <p><b>NOTE:</b>Setting a UID disallows sharing of sockets with channels with other UIDs, which
    this.alwaysUsePut = enable;
      BidirectionalStream.Builder builder =
   * method isn't called), then Android accounts for the socket traffic caused by this channel as if

import io.grpc.internal.ClientTransportFactory;
import java.util.concurrent.Executor;
   */
  public CronetChannelBuilder alwaysUsePut(boolean enable) {
@ExperimentalApi("There is no plan to make this API stable, given transport API instability")
   * @param tag the tag value used to when accounting for socket traffic caused by this channel.
import com.google.errorprone.annotations.DoNotCall;

    }
    return this;
    this.scheduledExecutorService =
   * channel. See {@link android.net.TrafficStats} for more information. If no tag is set (e.g. this
            trafficStatsUidSet,
  private int trafficStatsTag;
   * Always fails.  Call {@link #forAddress(String, int, CronetEngine)} instead.
    }
      @Override
        boolean usePutForIdempotentMethods) {
  private final ManagedChannelImplBuilder managedChannelImplBuilder;
   *
   */

    trafficStatsUid = uid;

  private boolean trafficStatsTagSet;


        @Nullable ScheduledExecutorService timeoutService,
        maxMessageSize,
   * @return this
    @Override
   * Sets specific UID to use when accounting socket traffic caused by this channel. See {@link
import org.chromium.net.CronetEngine;
        new CronetChannelTransportFactoryBuilder(),

    @Override
        SharedResourceHolder.release(GrpcUtil.TIMER_SERVICE, timeoutService);
    final class CronetChannelTransportFactoryBuilder implements ClientTransportFactoryBuilder {
   * UID set.
      this.streamFactory = streamFactory;
    managedChannelImplBuilder = new ManagedChannelImplBuilder(
   *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    private CronetTransportFactory(
    this.network = network;
  public static abstract class StreamBuilderFactory {
import io.grpc.ChannelCredentials;
   *
    private final boolean useGetForSafeMethods;
import static com.google.common.base.Preconditions.checkArgument;
      InetSocketAddress inetSocketAddr = (InetSocketAddress) addr;


  private boolean trafficStatsUidSet;
  @VisibleForTesting
              .newBidirectionalStreamBuilder(url, callback, executor);
        boolean trafficStatsTagSet,
  /**
    }
   * <p>It's an optional parameter. If the user has not provided a scheduled executor service when
  }
import io.grpc.ForwardingChannelBuilder2;
 * See the License for the specific language governing permissions and
import java.util.Collection;
      this.cronetEngine = cronetEngine;
    private final int trafficStatsUid;
  private static class TaggingStreamFactory extends StreamBuilderFactory {


import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
    return this;
  /** Creates a new builder for the given server host, port and CronetEngine. */
  @Override
    }
  CronetChannelBuilder bindToNetwork(@Nullable Network network) {

  /** BidirectionalStream.Builder factory used for getting the gRPC BidirectionalStream. */
  }
import com.google.common.base.Preconditions;
   * Sets {@link android.net.TrafficStats} tag to use when accounting socket traffic caused by this
      ScheduledExecutorService scheduledExecutorService) {
   */
   * multiplexed sockets (e.g. HTTP/2 and QUIC) will only be allowed if all channels have the same
import com.google.errorprone.annotations.CanIgnoreReturnValue;
        Network network) {
  @Nullable
   */
        checkNotNull(scheduledExecutorService, "scheduledExecutorService");

        String url, BidirectionalStream.Callback callback, Executor executor);
  }
      this.trafficStatsUid = trafficStatsUid;
    public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
  /** Sets the network ID to use for this channel traffic. */
      if (trafficStatsUidSet) {
            trafficStatsUid,
  /**
        builder.setTrafficStatsUid(trafficStatsUid);
      usingSharedScheduler = timeoutService == null;
   *
import io.grpc.ManagedChannelBuilder;
   * socket tag.
      this.maxMessageSize = maxMessageSize;
 *
    public ConnectionClientTransport newClientTransport(
  }
  }
      }
   * defaults to {@link io.grpc.internal.GrpcUtil#DEFAULT_MAX_MESSAGE_SIZE}.
      this.executor = Preconditions.checkNotNull(executor, "executor");
  CronetChannelBuilder setTrafficStatsTag(int tag) {
  private final boolean usePutForIdempotentMethods = false;
