  private int maxInboundMetadataSize = Integer.MAX_VALUE;
    @Override
  /**


  @Override
import io.grpc.internal.ManagedChannelImplBuilder;
import io.grpc.ExperimentalApi;
    this.scheduledExecutorService =
          options.getEagAttributes(), includeCauseWithStatus, assumedMessageSize);
  public static InProcessChannelBuilder forName(String name) {
      public ClientTransportFactory buildClientTransportFactory() {
    // https://github.com/grpc/grpc-java/issues/2284
      this.maxInboundMetadataSize = maxInboundMetadataSize;
      this.assumedMessageSize = assumedMessageSize;
    return this;
  /**
    } else {
   * @since 1.11.0

   * the enforcement. Defaults to no limit ({@code Integer.MAX_VALUE}).
   *

}
  }
  /**
    return forAddress(new InProcessSocketAddress(checkNotNull(name, "name")));
      if (closed) {
 * limitations under the License.
      managedChannelImplBuilder.disableRetry();
    checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
        throw new IllegalStateException("The transport factory is closed.");

import io.grpc.internal.ConnectionClientTransport;
   */
    }

 * you may not use this file except in compliance with the License.
   * @return this
  }
   * For the in-process implementation, this is not a concern.
    // In-process transport should not record its traffic to the stats module.
 * <p>The channel is intended to be fully-featured, high performance, and useful in testing.
public final class InProcessChannelBuilder extends
   * Provides a custom scheduled executor service.
    return this;
  }

    final class InProcessChannelTransportFactoryBuilder implements ClientTransportFactoryBuilder {
  }
      timerService = useSharedTimer
import java.util.concurrent.ScheduledExecutorService;
  private long assumedMessageSize = -1;
 *
  @Override
    ForwardingChannelBuilder2<InProcessChannelBuilder> {
    }
  /** Does nothing. */
   * @return a new builder
    public ScheduledExecutorService getScheduledExecutorService() {
    this.managedChannelImplBuilder.setStatsEnabled(value);
   * @return a new builder

    }
import io.grpc.ChannelLogger;
import io.grpc.ChannelCredentials;

  }
   * information from the status to avoid leaking information to untrusted clients, and
 *
import com.google.errorprone.annotations.DoNotCall;

    public ConnectionClientTransport newClientTransport(
    }
    return this;
  }
    this.maxInboundMetadataSize = bytes;

  public InProcessChannelBuilder propagateCauseWithStatus(boolean enable) {
 */
   * Create a channel builder that will connect to the server referenced by the given target URI.
   * @return this
    return this;
  public InProcessChannelBuilder keepAliveWithoutCalls(boolean enable) {
  @Override
    }
    private final boolean includeCauseWithStatus;
    this.transportIncludeStatusCause = enable;
   *
   * Create a channel builder that will connect to the server with the given name.
 *     http://www.apache.org/licenses/LICENSE-2.0

      if (closed) {
import java.util.concurrent.TimeUnit;
    return new InProcessChannelBuilder(null, checkNotNull(target, "target"));
  private ScheduledExecutorService scheduledExecutorService;
          ? SharedResourceHolder.get(GrpcUtil.TIMER_SERVICE) : scheduledExecutorService;
      return new InProcessTransport(
   *

    }
    private long assumedMessageSize;
  @Override
   * Does nothing.
   */
  public InProcessChannelBuilder keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
      ScheduledExecutorService scheduledExecutorService) {
    public void close() {
    return this;
    private final ScheduledExecutorService timerService;
      return timerService;

   */
   *
import io.grpc.internal.SharedResourceHolder;
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.inprocess;
  protected ManagedChannelBuilder<?> delegate() {
  }
 * <p>For usage examples, see {@link InProcessServerBuilder}.
    return managedChannelImplBuilder;
  @DoNotCall("Unsupported. Use forName() instead")

  /**
    this.assumedMessageSize = assumedMessageSize;
    }
    return this;

   * @since 1.17.0
import javax.annotation.Nullable;

        int maxInboundMetadataSize, boolean includeCauseWithStatus, long assumedMessageSize) {
   * @return a new builder
        return;
   * Sets whether to include the cause with the status that is propagated
    return new InProcessClientTransportFactory(scheduledExecutorService,
  public static InProcessChannelBuilder forAddress(String name, int port) {
  /**
    return this;
   * @param assumedMessageSize length of InProcess transport's messageSize.
 *
import io.grpc.ManagedChannelBuilder;
   * <p>By default, this is set to false.
/**

  @Override
    @Override
   * @param target the identity of the server to connect to
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.internal.ClientTransportFactory;
import static com.google.common.base.Preconditions.checkArgument;
    }
  }
          addr, maxInboundMetadataSize, options.getAuthority(), options.getUserAgent(),
      closed = true;
        SharedResourceHolder.release(GrpcUtil.TIMER_SERVICE, timerService);
  /** Does nothing. */
  public InProcessChannelBuilder usePlaintext() {
  @Internal
    private final boolean useSharedTimer;
  public InProcessChannelBuilder useTransportSecurity() {
    managedChannelImplBuilder.setStatsRecordFinishedRpcs(false);
   * <p>There is potential for performance penalty when this setting is enabled, as the Metadata

   * the channel is built, the builder will use a static cached thread pool.
  }
  @Override
   * Always fails.  Call {@link #forName} instead.
  }
  }
   *
  public InProcessChannelBuilder maxInboundMetadataSize(int bytes) {
    return new InProcessChannelBuilder(checkNotNull(address, "address"), null);
      // TODO(carl-mastrangelo): Pass channelLogger in.
    return this;
      useSharedTimer = scheduledExecutorService == null;
   * Only intended for use with a custom name resolver.
  public InProcessChannelBuilder keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
   * Sets the maximum size of metadata allowed to be received. {@code Integer.MAX_VALUE} disables

   * messages for metrics and retry memory tracking. This can dramatically
import static com.google.common.base.Preconditions.checkNotNull;
    return super.maxInboundMessageSize(max);
    if (directAddress != null) {

   */
import java.net.SocketAddress;
    managedChannelImplBuilder.setStatsRecordStartedRpcs(false);

    return this;

   * currently negligible. But Metadata is free to change its implementation.
/*
   * @param address the address of the server to connect to
  /**
  /**
  public InProcessChannelBuilder maxInboundMessageSize(int max) {
    checkArgument(assumedMessageSize >= 0, "assumedMessageSize must be >= 0");
 * distributed under the License is distributed on an "AS IS" BASIS,
      return null;
   *
      this.includeCauseWithStatus = includeCauseWithStatus;

    managedChannelImplBuilder.setStatsRecordRetryMetrics(false);
 *
  public InProcessChannelBuilder assumedMessageSize(long assumedMessageSize) {
  static final class InProcessClientTransportFactory implements ClientTransportFactory {
  }
   * must actually be serialized. Since the current implementation of Metadata pre-serializes, it's
        checkNotNull(scheduledExecutorService, "scheduledExecutorService");
  @Override
 * See the License for the specific language governing permissions and
import io.grpc.ForwardingChannelBuilder2;
  /**
   *

          new InProcessChannelTransportFactoryBuilder(), null);
   * @throws IllegalArgumentException if bytes is non-positive
    public SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds) {
      }

   * @param name the identity of the server to connect to
   * Assumes RPC messages are the specified size. This avoids serializing
   * @param enable whether to include cause in status

   * Create a channel builder that will connect to the server referenced by the given address.
 *
   * improve performance when accurate message sizes are not needed and if
   * @throws IllegalArgumentException if assumedMessageSize is negative.
 * Builder for a channel that issues in-process requests. Clients identify the in-process server by
      managedChannelImplBuilder = new ManagedChannelImplBuilder(directAddress, "localhost",
   * forward from the InProcessTransport. This was added to make debugging failing
   * <p>It's an optional parameter. If the user has not provided a scheduled executor service when
 * Copyright 2015 The gRPC Authors
      managedChannelImplBuilder = new ManagedChannelImplBuilder(target,
   *
    @Override
      }
  public InProcessChannelBuilder scheduledExecutorService(
   */
    private final int maxInboundMetadataSize;
import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
import java.util.Collection;
   */

  }
  ClientTransportFactory buildTransportFactory() {
          new InProcessChannelTransportFactoryBuilder(), null);
   * to avoid sharing language-specific information with the client.
   * Creates InProcess transports. Exposed for internal use, as it should be private.
    if (!isEnabledSupportTracingMessageSizes) {
   * nothing else needs the serialized message.
   * @param bytes the maximum size of received metadata

        return buildTransportFactory();
  /** Does nothing. */
   * tests easier by showing the cause of the status.
      }
  private InProcessChannelBuilder(@Nullable SocketAddress directAddress, @Nullable String target) {
import io.grpc.Internal;
  /**

   *
    public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {

   */
   */
   *
 * its name.
    throw new UnsupportedOperationException("call forName() instead");

 */
   * Does nothing.
        @Nullable ScheduledExecutorService scheduledExecutorService,
            maxInboundMetadataSize, transportIncludeStatusCause, assumedMessageSize);
import java.util.Arrays;
  }
 * Unless required by applicable law or agreed to in writing, software
      }
  @Override
  /**
    @Override
   * @return this
  public static InProcessChannelBuilder forAddress(SocketAddress address) {
      @Override
 * You may obtain a copy of the License at
  public static InProcessChannelBuilder forTarget(String target) {
    private InProcessClientTransportFactory(
   * A default value of false maintains consistency with other transports which strip causal
   */
  }
   */
  }
import io.grpc.internal.GrpcUtil;
  }
    @Override
   */
        SocketAddress addr, ClientTransportOptions options, ChannelLogger channelLogger) {
    private boolean closed;
  /**
    }
import static io.grpc.inprocess.InProcessTransport.isEnabledSupportTracingMessageSizes;
  void setStatsEnabled(boolean value) {
  }
  }
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1783")

   * @return this
  private final ManagedChannelImplBuilder managedChannelImplBuilder;
      return Arrays.asList(InProcessSocketAddress.class, AnonymousInProcessSocketAddress.class);
      if (useSharedTimer) {
    // TODO(carl-mastrangelo): maybe throw an exception since this not enforced?
  private boolean transportIncludeStatusCause = false;
