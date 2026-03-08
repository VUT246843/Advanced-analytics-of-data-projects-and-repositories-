    @Override public void operationComplete(ChannelFuture future) throws Exception {
import io.netty.channel.Channel;
            filtered.add(filterChain);
      }
          checkNotNull(filterChainSelectorManager, "filterChainSelectorManager");
@SuppressWarnings("FutureReturnValueIgnored") // Netty doesn't follow this pattern
      channel.writeAndFlush(gracefulCloseCommand)
      if (drainGraceNanosObj != null) {
                          AtomicReference<ServerRoutingConfig> defaultRoutingConfig) {
        }
          if (sourcePortsToMatch.isEmpty()) {
      }
      }
      // TODO(zivy): merge into one key and take care of this outer class visibility.
  /**

package io.grpc.xds;
import static io.grpc.xds.internal.security.SecurityProtocolNegotiators.ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER;
        for (FilterChain filterChain : filterChains) {
          return new SelectedConfig(defaultRoutingConfig, defaultSslContextProviderSupplier);
import java.util.concurrent.Executor;
                filterOnSourceType(filterChains, remoteAddr.getAddress(), localAddr.getAddress());
import io.grpc.netty.InternalProtocolNegotiationEvent;
        filterChains = filterOnSourcePort(filterChains, remoteAddr.getPort());
import io.grpc.netty.InternalProtocolNegotiator;
      private final Map<FilterChain, AtomicReference<ServerRoutingConfig>> routingConfigs;
                  filterChainMatch.connectionSourceType();
    private final InternalProtocolNegotiator.ServerFactory delegate;
          }
import io.netty.channel.ChannelFuture;

      }
    }

        public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
      }
        filterChains = filterOnIpAddress(filterChains, localAddr.getAddress(), true);
          checkNotNull(filterChainSelectorManager, "filterChainSelectorManager");
              continue;

      pne = InternalProtocolNegotiationEvent.withAttributes(pne, attr);
        return defaultSslContextProviderSupplier;
            .add("routingConfigs", routingConfigs)
        }

        ArrayList<FilterChain> topOnes = new ArrayList<>(filterChains.size());
              + "not be possible as ClientXdsClient validated the chains for uniqueness.");
          null, new AtomicReference<ServerRoutingConfig>());
              CidrMatcher matcher = CidrMatcher.create(cidrAddr, prefixLen);
      this.closer = checkNotNull(closer, "closer");
          int currentMatchingPrefixLen = getMatchingPrefixLength(
      if (config == null) {
      this.grpcHandler = checkNotNull(grpcHandler, "grpcHandler");
        this.defaultRoutingConfig = checkNotNull(defaultRoutingConfig, "defaultRoutingConfig");
      // destination_port present => Always fail match
  private static final class SelectedConfig {
                    sourceAddress.isLoopbackAddress()
      SslContextProviderSupplier getDefaultSslContextProviderSupplier() {
import io.netty.channel.ChannelHandler;
    @Override public void run() {
    private final FilterChainSelectorManager filterChainSelectorManager;
      }
      // use prefix_ranges (CIDR) and get the most specific matches
            FilterChainSelectorManager filterChainSelectorManager,
        return null;
      this.delegate = checkNotNull(delegate, "delegate");
          }
 *
                  filterChain.filterChainMatch(), address, forDestination);
      this.channel = checkNotNull(channel, "channel");
            filtered.add(filterChain);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      checkNotNull(selector, "selector");
            }
import java.util.ArrayList;

      FilterChainSelectorManager.Closer closer = new FilterChainSelectorManager.Closer(
      }
import static io.grpc.xds.XdsAttributes.ATTR_FILTER_CHAIN_SELECTOR_MANAGER;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.xds.EnvoyServerProtoData.CidrRange;
        ctx.close().addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
        super.userEventTriggered(ctx, evt);
 * Unless required by applicable law or agreed to in writing, software
      @VisibleForTesting
  }
        filterChains = filterOnTransportProtocol(filterChains);
            filteredOnMatch.add(filterChain);
    @Nullable
        ArrayList<FilterChain> filtered = new ArrayList<>(filterChains.size());
import java.util.Collections;
              Collection<FilterChain> filterChains, InetAddress address, boolean forDestination) {
          implements InternalProtocolNegotiator.ServerFactory {
        return filtered;
      ctx.channel().closeFuture().addListener(
          if (filterChainMatch.applicationProtocols().isEmpty()) {
 *
    private final ProtocolNegotiator delegate;
  private static class FilterChainSelectorManagerDeregister implements ChannelFutureListener {
              Collection<FilterChain> filterChains) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.netty.channel.ChannelInboundHandlerAdapter;
import static io.grpc.xds.XdsServerWrapper.ATTR_SERVER_ROUTING_CONFIG;
    private final GrpcHttp2ConnectionHandler grpcHandler;
        drainGraceTimeUnit = TimeUnit.NANOSECONDS;

            }

      @Nullable

      @Override
          FilterChainMatch filterChainMatch = filterChain.filterChainMatch();
        return;

              .build();
      }
  static final class FilterChainMatchingHandler extends ChannelInboundHandlerAdapter {

       * Throws IllegalStateException when no exact one match, and we should close the connection.
          ConnectionSourceType sourceType =
        filterChains =
        if (defaultRoutingConfig.get() != null) {
          matchingPrefixLength = -1;
            InternalProtocolNegotiator.ServerFactory delegate) {
          new GracefullyShutdownChannelRunnable(ctx.channel(), drainGraceTime, drainGraceTimeUnit));
      // reject if filer-chain-match has server_name(s)
  }
        this.routingConfigs = checkNotNull(routingConfigs, "routingConfigs");
    private final Channel channel;
          FilterChainMatchingProtocolNegotiators.class.getName());
          }
          FilterChainMatch filterChainMatch = filterChain.filterChainMatch();
              Collection<FilterChain> filterChains) {
      return new FilterChainMatchingNegotiator();
    private final AtomicReference<ServerRoutingConfig> routingConfig;
    @Override
          if (matching) {
import io.grpc.xds.internal.security.SslContextProviderSupplier;
      private static Collection<FilterChain> filterOnServerNames(
          String transportProtocol = filterChainMatch.transportProtocol();
          boolean matching = false;
          if (sourceType == ConnectionSourceType.SAME_IP_OR_LOOPBACK) {
        if (cidrRanges.isEmpty()) { // if there is no CidrRange assume 0-length match
import io.grpc.xds.EnvoyServerProtoData.FilterChain;

          new FilterChainSelectorManagerDeregister(filterChainSelectorManager, closer));
            final ObjectPool<? extends Executor> offloadExecutorPool) {
import io.netty.channel.ChannelHandlerContext;

            if (isIPv6 == cidrIsIpv6) {
        }
            .add("defaultSslContextProviderSupplier", defaultSslContextProviderSupplier)
        return matchingPrefixLength;
      FilterChainSelector selector = filterChainSelectorManager.register(closer);
                        : filterChainMatch.sourcePrefixRanges();
      }

        }
  @VisibleForTesting
          "xds_drain", drainGraceTime, drainGraceTimeUnit);
      private static Collection<FilterChain> filterOnDestinationPort(
          checkNotNull(filterChainSelectorManager, "filterChainSelectorManager");




        filterChains = filterOnDestinationPort(filterChains);
          FilterChainMatch filterChainMatch = filterChain.filterChainMatch();
    }
        @Override
      this.routingConfig = checkNotNull(routingConfig, "routingConfig");
        @Override
            }
            ProtocolNegotiator delegate) {
        for (FilterChain filterChain : filterChains) {

        filterChains = filterOnServerNames(filterChains);
    public FilterChainSelectorManagerDeregister(
              int prefixLen = cidrRange.prefixLen();
          if (currentMatchingPrefixLen >= 0) {
   * The FilterChain level configuration.
        return topOnes;
    public FilterChainMatchingNegotiatorServerFactory(
              InetAddress destAddress) {
                            || sourceAddress.isAnyLocalAddress()
      @VisibleForTesting

                forDestination
      @VisibleForTesting
      FilterChainSelector(Map<FilterChain, AtomicReference<ServerRoutingConfig>> routingConfigs,

          }
      }
      this.filterChainSelectorManager =
      if (!(evt instanceof ProtocolNegotiationEvent)) {
 * Licensed under the Apache License, Version 2.0 (the "License");
        }
          } else if (sourcePortsToMatch.contains(sourcePort)) {
    }
      private static Collection<FilterChain> filterOnSourcePort(
      Long drainGraceNanosObj = grpcHandler.getEagAttributes().get(ATTR_DRAIN_GRACE_NANOS);

          } else if (sourceType == ConnectionSourceType.EXTERNAL) {
import io.grpc.xds.EnvoyServerProtoData.ConnectionSourceType;
import io.grpc.netty.ProtocolNegotiationEvent;
      SelectedConfig config = selector.select(
      ctx.fireUserEventTriggered(pne);
                          @Nullable SslContextProviderSupplier defaultSslContextProviderSupplier,
import io.grpc.xds.XdsServerWrapper.ServerRoutingConfig;
 * See the License for the specific language governing permissions and
        List<CidrRange> cidrRanges =
      public static final FilterChainSelector NO_FILTER_CHAIN = new FilterChainSelector(
                  routingConfigs.get(selected), selected.sslContextProviderSupplier());
          FilterChainMatch filterChainMatch = filterChain.filterChainMatch();
            InetAddress cidrAddr = cidrRange.addressPrefix();
 * You may obtain a copy of the License at
          }
          List<Integer> sourcePortsToMatch = filterChainMatch.sourcePorts();

      }

              if (matcher.matches(address) && prefixLen > matchingPrefixLength) {
            filtered.add(filterChain);
        ArrayList<FilterChain> filtered = new ArrayList<>(filterChains.size());
 */
import java.util.logging.Logger;
            filtered.add(filterChain);
    public GracefullyShutdownChannelRunnable(
          return SCHEME;
  }

              Collection<FilterChain> filterChains, int sourcePort) {
        return filtered;
        // current list of top ones
    static final class FilterChainSelector {
          return new SelectedConfig(
    private final FilterChainSelectorManager.Closer closer;
          if (filterChainMatch.serverNames().isEmpty()) {
              topOnes.clear();

    private SelectedConfig(AtomicReference<ServerRoutingConfig> routingConfig,
            filteredOnEmpty.add(filterChain);
import com.google.common.annotations.VisibleForTesting;
        }
import io.grpc.netty.GrpcHttp2ConnectionHandler;
        }
        this(routingConfigs, null, new AtomicReference<>());
        log.log(Level.WARNING, "Connection from {0} to {1} has no matching filter chain. Closing",

   */
        public AsciiString scheme() {
        return defaultRoutingConfig;
import io.netty.channel.ChannelFutureListener;
        ArrayList<FilterChain> filteredOnEmpty = new ArrayList<>(filterChains.size());
      private static Collection<FilterChain> filterOnApplicationProtocols(
            matching = !sourceAddress.isLoopbackAddress() && !sourceAddress.isAnyLocalAddress();

import java.net.InetSocketAddress;
            matching =
        filterChains = filterOnApplicationProtocols(filterChains);
        }
import io.grpc.xds.internal.Matchers.CidrMatcher;
          } else { // ANY or null
        // match against source port is more specific than match against empty list
          }
          FilterChainMatch filterChainMatch = filterChain.filterChainMatch();
}
import io.grpc.internal.ObjectPool;
  }
      // reject if filer-chain-match has non-empty application_protocols
            .add("defaultRoutingConfig", defaultRoutingConfig)
        Channel channel, long drainGraceTime, @Nullable TimeUnit drainGraceTimeUnit) {
import java.net.Inet6Address;

        } else {
        ArrayList<FilterChain> filtered = new ArrayList<>(filterChains.size());

 * you may not use this file except in compliance with the License.
      private static int getMatchingPrefixLength(
        return MoreObjects.toStringHelper(this)
    private final SslContextProviderSupplier sslContextProviderSupplier;
import java.util.concurrent.atomic.AtomicReference;
              Collection<FilterChain> filterChains, InetAddress sourceAddress,
      /**
    @Nullable
      SelectedConfig select(InetSocketAddress localAddr, InetSocketAddress remoteAddr) {
import static io.grpc.xds.XdsAttributes.ATTR_DRAIN_GRACE_NANOS;

        this.defaultSslContextProviderSupplier = defaultSslContextProviderSupplier;
        return routingConfigs;
/**
              FilterChainMatch filterChainMatch, InetAddress address, boolean forDestination) {
        ArrayList<FilterChain> filtered = new ArrayList<>(filterChains.size());
/*
  private static final AsciiString SCHEME = AsciiString.of("http");
      Attributes attr = InternalProtocolNegotiationEvent.getAttributes(pne).toBuilder()
        boolean isIPv6 = address instanceof Inet6Address;
       */
import com.google.protobuf.UInt32Value;
          if (Strings.isNullOrEmpty(transportProtocol) || "raw_buffer".equals(transportProtocol)) {
  private static final Logger log = Logger.getLogger(
        if (filterChains.size() == 1) {
        }
              }

          (InetSocketAddress) ctx.channel().remoteAddress());
        for (FilterChain filterChain : filterChains) {
        for (FilterChain filterChain : filterChains) {
 *
  private static class GracefullyShutdownChannelRunnable implements Runnable {

          if (filterChainMatch.destinationPort()
      private static Collection<FilterChain> filterOnIpAddress(
        ArrayList<FilterChain> filteredOnMatch = new ArrayList<>(filterChains.size());
      }
                        ? filterChainMatch.prefixRanges()
    }
    }
            GrpcHttp2ConnectionHandler grpcHandler,
        ArrayList<FilterChain> filtered = new ArrayList<>(filterChains.size());
            if (currentMatchingPrefixLen > topMatchingPrefixLen) {
import io.grpc.Attributes;
    private final FilterChainSelectorManager filterChainSelectorManager;
      long drainGraceTime = 0;

import javax.annotation.Nullable;
    }
        int matchingPrefixLength;
        for (FilterChain filterChain : filterChains) {
        return filteredOnMatch.isEmpty() ? filteredOnEmpty : filteredOnMatch;
              .set(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER, config.sslContextProviderSupplier)
import com.google.common.base.Strings;
    @Override
            .toString();
        return;
 * */
      }
              topMatchingPrefixLen = currentMatchingPrefixLen;

          .addListener(ChannelFutureListener.CLOSE_ON_FAILURE);

      this.drainGraceTimeUnit = drainGraceTimeUnit;
  }
      }

          }

            if (currentMatchingPrefixLen < topMatchingPrefixLen) {
              Collection<FilterChain> filterChains) {
            filtered.add(filterChain);
            boolean cidrIsIpv6 = cidrAddr instanceof Inet6Address;
      private static Collection<FilterChain> filterOnSourceType(
            topOnes.add(filterChain);
import java.net.InetAddress;
      }
        for (FilterChain filterChain : filterChains) {

      filterChainSelectorManager.deregister(closer);
          }
          for (CidrRange cidrRange : cidrRanges) {
        int topMatchingPrefixLen = -1;
              Collections.<FilterChain, AtomicReference<ServerRoutingConfig>>emptyMap(),
              .set(ATTR_SERVER_ROUTING_CONFIG, config.routingConfig)

        }

          FilterChainMatch filterChainMatch = filterChain.filterChainMatch();
          FilterChainSelectorManager filterChainSelectorManager =
          (InetSocketAddress) ctx.channel().localAddress(),
        filterChains = filterOnIpAddress(filterChains, remoteAddr.getAddress(), false);
      private final SslContextProviderSupplier defaultSslContextProviderSupplier;
      this.filterChainSelectorManager =
          }
        return filtered;
    }

import com.google.common.base.MoreObjects;
                            || sourceAddress.equals(destAddress);
        drainGraceTime = drainGraceNanosObj;
      AtomicReference<ServerRoutingConfig> getDefaultRoutingConfig() {
        Collection<FilterChain> filterChains = routingConfigs.keySet();
        for (FilterChain filterChain : filterChains) {

import static com.google.common.base.Preconditions.checkNotNull;
  static final class FilterChainMatchingNegotiatorServerFactory
        FilterChainSelectorManager.Closer closer) {
        public void close() {
                  delegate.newNegotiator(offloadExecutorPool));
                           @Nullable SslContextProviderSupplier sslContextProviderSupplier) {
import java.util.Map;
    FilterChainMatchingHandler(
      private static Collection<FilterChain> filterOnTransportProtocol(
 * Handles L4 filter chain match for the connection based on the xds configuration.
              Collection<FilterChain> filterChains) {
    }
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {

import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
      private final AtomicReference<ServerRoutingConfig> defaultRoutingConfig;
          return new FilterChainMatchingHandler(grpcHandler, filterChainSelectorManager,
      class FilterChainMatchingNegotiator implements ProtocolNegotiator {
        FilterChainSelectorManager filterChainSelectorManager,
final class FilterChainMatchingProtocolNegotiators {
                  == UInt32Value.getDefaultInstance().getValue()) {
  private FilterChainMatchingProtocolNegotiators() {

        @Override
import io.grpc.netty.InternalGracefulServerCloseCommand;

        }
import java.util.concurrent.TimeUnit;

 * Copyright 2021 The gRPC Authors
      this.sslContextProviderSupplier = sslContextProviderSupplier;
          FilterChain selected = Iterables.getOnlyElement(filterChains);
      public String toString() {
      ProtocolNegotiationEvent pne = (ProtocolNegotiationEvent) evt;
          throw new IllegalStateException("Found more than one matching filter chains. This should "
    private final TimeUnit drainGraceTimeUnit;
        if (filterChains.size() > 1) {
      Map<FilterChain, AtomicReference<ServerRoutingConfig>> getRoutingConfigs() {
    public ProtocolNegotiator newNegotiator(
      this.drainGraceTime = drainGraceTime;
        return filtered;
      Object gracefulCloseCommand = InternalGracefulServerCloseCommand.create(
import java.util.Collection;
      }
      // reject if filer-chain-match has non-empty transport protocol other than "raw_buffer"
      }
      TimeUnit drainGraceTimeUnit = null;
                matchingPrefixLength = prefixLen;
import io.grpc.xds.EnvoyServerProtoData.FilterChainMatch;
              grpcHandler.getEagAttributes().get(ATTR_FILTER_CHAIN_SELECTOR_MANAGER);
import io.netty.util.AsciiString;
    }
import java.util.logging.Level;

import com.google.common.collect.Iterables;
        }
            new Object[] {ctx.channel().remoteAddress(), ctx.channel().localAddress()});
      }
          matchingPrefixLength = 0;
  }
 * limitations under the License.
        }
    private final long drainGraceTime;
    }
      ctx.pipeline().replace(this, null, delegate.newHandler(grpcHandler));
            matching = true;
      this.delegate = checkNotNull(delegate, "delegate");


        }

      FilterChainSelector(Map<FilterChain, AtomicReference<ServerRoutingConfig>> routingConfigs) {
      }
        return filtered;
import java.util.List;
