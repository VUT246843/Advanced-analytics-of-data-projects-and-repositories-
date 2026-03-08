import static io.grpc.xds.XdsAttributes.ATTR_DRAIN_GRACE_NANOS;
            new FilterChainMatchingNegotiatorServerFactory(originalNegotiatorFactory));
            filterChainSelectorManager, xdsClientPoolFactory, bootstrapOverride, filterRegistry);
}
  /**
   */
    return this;

import io.grpc.ForwardingServerBuilder;
        drainGraceTime);
  }
public final class XdsServerBuilder extends ForwardingServerBuilder<XdsServerBuilder> {
import com.google.common.annotations.VisibleForTesting;

  private TimeUnit drainGraceTimeUnit = TimeUnit.MINUTES;
  /** Set the {@link XdsServingStatusListener} to receive "serving" and "not serving" states. */
    private final Logger logger;
import io.grpc.netty.InternalProtocolNegotiator;
    InternalNettyServerBuilder.eagAttributes(delegate, builder.build());
import io.grpc.netty.NettyServerBuilder;
          SharedXdsClientPoolProvider.getDefaultProvider();
    xdsServingStatusListener = new DefaultListener("port:" + port);
    this.drainGraceTimeUnit = drainGraceTimeUnit;
    private final String prefix;
  private AtomicBoolean isServerBuilt = new AtomicBoolean(false);

    if (this.xdsClientPoolFactory == SharedXdsClientPoolProvider.getDefaultProvider()) {

  }

import java.util.concurrent.TimeUnit;
  }
/**
        notServingDueToError = false;
import com.google.errorprone.annotations.DoNotCall;

        logger.warning("[" + prefix + "] Entering serving state.");
  /** Creates a gRPC server builder for the given port. */
   * terminate. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value are considered

    checkNotNull(serverCredentials, "serverCredentials");
    void onNotServing(Throwable throwable);
   */
    @Override

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override

    /** Callback invoked when server is forced to be "not serving" due to an error.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/7514")


/*
  private Map<String, ?> bootstrapOverride;
    }
   * update changes connection configuration, pre-existing connections stop accepting new RPCs to be
  private final FilterRegistry filterRegistry = FilterRegistry.getDefaultRegistry();
  }
    this.delegate = nettyDelegate;
    }
    NettyServerBuilder nettyDelegate = NettyServerBuilder.forPort(port, wrappedCredentials);
  public Server build() {
   * Sets the grace time when draining connections with outdated configuration. When an xDS config
import static io.grpc.xds.XdsAttributes.ATTR_FILTER_CHAIN_SELECTOR_MANAGER;
    return delegate;
    checkState(!isServerBuilt.get(), "Server already built!");
    InternalProtocolNegotiator.ServerFactory originalNegotiatorFactory =
import io.grpc.netty.InternalNettyServerBuilder;
import static com.google.common.base.Preconditions.checkState;
    ServerCredentials wrappedCredentials = InternalNettyServerCredentials.create(

    return delegate;
    checkNotNull(drainGraceTimeUnit, "drainGraceTimeUnit");
 * you may not use this file except in compliance with the License.
    }
    throw new UnsupportedOperationException(
  /**
 *
    @Override
import java.util.Map;
  public XdsServerBuilder drainGraceTime(long drainGraceTime, TimeUnit drainGraceTimeUnit) {
  public XdsServerBuilder xdsServingStatusListener(

 *
 */
  }
  public static ServerBuilder<?> forPort(int port) {
    if (drainGraceTimeUnit.toNanos(drainGraceTime) >= AS_LARGE_AS_INFINITE) {
     */
      if (notServingDueToError) {
  private long drainGraceTime = 10;

package io.grpc.xds;
    return this;

  }
  private static final long AS_LARGE_AS_INFINITE = TimeUnit.DAYS.toNanos(1000);
    return new XdsServerBuilder(nettyDelegate, port);
  @VisibleForTesting
    /** Callback invoked when server begins serving. */
    }
  }

      XdsServingStatusListener xdsServingStatusListener) {
            "Unsupported call - use forPort(int, ServerCredentials)");
    return new XdsServerWrapper("0.0.0.0:" + port, delegate, xdsServingStatusListener,
  private XdsClientPoolFactory xdsClientPoolFactory =
    this.xdsClientPoolFactory = checkNotNull(xdsClientPoolFactory, "xdsClientPoolFactory");
  }
   * the server using {@link #xdsServingStatusListener(XdsServingStatusListener)}.
  }
    this.drainGraceTime = drainGraceTime;

    this.port = port;
   * Allows providing bootstrap override, useful for testing.
  }
  public ServerBuilder<?> transportBuilder() {
    FilterChainSelectorManager filterChainSelectorManager = new FilterChainSelectorManager();
import io.grpc.Internal;
import io.grpc.netty.InternalNettyServerCredentials;
 * limitations under the License.
    checkState(isServerBuilt.compareAndSet(false, true), "Server already built!");
            InternalNettyServerCredentials.toNegotiator(serverCredentials);
  /**
      this.prefix = prefix;

    if (drainGraceTimeUnit != null) {

    public void onServing() {
  XdsServerBuilder xdsClientPoolFactory(XdsClientPoolFactory xdsClientPoolFactory) {
    boolean notServingDueToError;
    /** Log calls to onServing() following a call to onNotServing() at WARNING level. */
    checkArgument(drainGraceTime >= 0, "drain grace time must be non-negative: %s",

    void onServing();
  @DoNotCall("Unsupported. Use forPort(int, ServerCredentials) instead")
import static com.google.common.base.Preconditions.checkNotNull;
            .set(ATTR_FILTER_CHAIN_SELECTOR_MANAGER, filterChainSelectorManager);
   */
  public interface XdsServingStatusListener {
  private static class DefaultListener implements XdsServingStatusListener {

    }
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingNegotiatorServerFactory;
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
    }
import java.util.logging.Logger;

      drainGraceTimeUnit = null;
  public static XdsServerBuilder forPort(int port, ServerCredentials serverCredentials) {
      notServingDueToError = true;
 */
   * transport-specific configuration. Note this API will always be experimental.
        checkNotNull(xdsServingStatusListener, "xdsServingStatusListener");
  private XdsServerBuilder(NettyServerBuilder nettyDelegate, int port) {
  @Internal
 *
 * Copyright 2019 The gRPC Authors
    this.xdsServingStatusListener =
import static com.google.common.base.Preconditions.checkArgument;
      }
 * distributed under the License is distributed on an "AS IS" BASIS,
   * infinite. The default is 10 minutes.
    this.bootstrapOverride = checkNotNull(bootstrapOverride, "bootstrapOverride");
  /**
     * @param throwable cause of the error
import io.grpc.ServerBuilder;
    Attributes.Builder builder = Attributes.newBuilder()
   * Returns the delegate {@link NettyServerBuilder} to allow experimental level
  private XdsServingStatusListener xdsServingStatusListener;
 * You may obtain a copy of the License at
  private final NettyServerBuilder delegate;
   */
      builder.set(ATTR_DRAIN_GRACE_NANOS, drainGraceTimeUnit.toNanos(drainGraceTime));
import io.grpc.ExperimentalApi;
  }
  private final int port;
    DefaultListener(String prefix) {
   * complete. RPCs that do not complete in time will be cancelled, allowing the connection to
   * Applications can register this listener to receive "serving" and "not serving" states of
  protected ServerBuilder<?> delegate() {
    return this;
      logger = Logger.getLogger(DefaultListener.class.getName());
 * Licensed under the Apache License, Version 2.0 (the "License");
 * A version of {@link ServerBuilder} to create xDS managed servers.
 *     http://www.apache.org/licenses/LICENSE-2.0
   * replaced by new connections. RPCs on those pre-existing connections have the grace time to
      this.xdsClientPoolFactory = new SharedXdsClientPoolProvider();
  /** Default implementation of {@link XdsServingStatusListener} that logs at WARNING level. */
      logger.warning("[" + prefix + "] " + throwable.getMessage());
    public void onNotServing(Throwable throwable) {
  @Override
import io.grpc.Attributes;
import io.grpc.ServerCredentials;
import java.util.concurrent.atomic.AtomicBoolean;
    return this;
  public XdsServerBuilder overrideBootstrapForTest(Map<String, ?> bootstrapOverride) {
import io.grpc.Server;
