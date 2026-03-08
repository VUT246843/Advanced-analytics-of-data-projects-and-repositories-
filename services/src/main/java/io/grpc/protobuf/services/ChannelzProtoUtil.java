    return ret;
    return builder.build();
      default:
  static Security toSecurity(InternalChannelz.Security security) {

  static GetServersResponse toGetServersResponse(ServerList servers) {
import com.google.protobuf.util.Timestamps;
      Tls.Builder tlsBuilder
    ChannelStats stats = getFuture(subchannel.getStats());
          .setMessagesSent(s.messagesSent)
      }
      TransportStats s = socketStats.data;
            .withDescription("The entity's stats can not be retrieved. "
  }
import java.util.Map;
        .setTcpiRcvMss(i.rcvMss)
  private static List<ChannelTraceEvent> toChannelTraceEvents(List<Event> events) {
import io.grpc.channelz.v1.Security;
import java.util.concurrent.ExecutionException;
    }
import com.google.protobuf.Any;
import io.grpc.channelz.v1.Server;
        .build();
    }
        .setTcpiOptions(i.options)
      builder.setSecurity(toSecurity(socketStats.security));
  private static ChannelTrace toChannelTrace(InternalChannelz.ChannelTrace channelTrace) {
      builder.setUdsAddress(
      builder.setTrace(toChannelTrace(stats.channelTrace));

      return Severity.CT_UNKNOWN;
        .newBuilder()
 */
  }
    return SocketOption.newBuilder()
import io.grpc.InternalChannelz.ServerList;
              .setIpAddress(
        .setCreationTimestamp(Timestamps.fromNanos(channelTrace.creationTimeNanos))
        .setTcpiPmtu(i.pmtu)
        .setTcpiBackoff(i.backoff)
      lingerOpt = SocketOptionLinger.getDefaultInstance();
        .setServerId(obj.getLogId().getId())
        .newBuilder()
    return Collections.unmodifiableList(channelTraceEvents);
    SocketStats socketStats = getFuture(obj.getStats());
        .build();
        .setSocketId(obj.getLogId().getId())
    ChannelStats stats = getFuture(channel.getStats());
  public static final String TCP_INFO = "TCP_INFO";
import io.grpc.channelz.v1.Channel;
import io.grpc.channelz.v1.SocketData;
    if (security.tls != null) {
          .setStreamsStarted(s.streamsStarted)
    } else {
        .setName(obj.toString())
        .setTcpiSndSsthresh(i.sndSsthresh)
        .setTcpiRttvar(i.rttvar)
        .setName(obj.toString())
        .setRef(toServerRef(obj))
}
  public static final String SO_TIMEOUT = "SO_TIMEOUT";
import io.grpc.channelz.v1.Security.Tls;
    // do not instantiate.

        .newBuilder()
      if (ret == null) {
        .setTcpiRtt(i.rtt)
    Preconditions.checkNotNull(name);
import io.grpc.channelz.v1.SocketOptionTimeout;
    if (stats.channelTrace != null) {
  }
        .setLocal(toAddress(socketStats.local));
      lingerOpt = SocketOptionLinger

 * Unless required by applicable law or agreed to in writing, software
  }
  }
    if (state == null) {
  static ServerData toServerData(ServerStats stats) {
import io.grpc.Status;
      case SHUTDOWN:
          tlsBuilder.setRemoteCertificate(ByteString.copyFrom(
          .setActive(true)
      return Security.newBuilder().setTls(tlsBuilder).build();
  private static Any packToAny(String typeName, MessageLite value) {
        .setCallsStarted(stats.callsStarted)
              .newBuilder()
        .setTcpiLost(i.lost)
        return State.READY;
import io.grpc.channelz.v1.Socket;
  }
    return Any.newBuilder()
  private ChannelzProtoUtil() {
  }
              .build());
        .build();
    }
              .setSeverity(toSeverity(event.severity))
        .newBuilder()
      if (security.other.any != null) {
/*
  }
    return SocketOption.newBuilder()
    }

import java.util.List;
    } catch (ExecutionException e) {
  static ChannelRef toChannelRef(InternalWithLogId obj) {
    }
        .setTcpiRcvSsthresh(i.rcvSsthresh)
import io.grpc.channelz.v1.ChannelTraceEvent;

        .setName(SO_LINGER)
          .setLastMessageSentTimestamp(
import com.google.protobuf.Int64Value;
    ChannelData.Builder builder = ChannelData.newBuilder();
        .setNumEventsLogged(channelTrace.numEventsLogged)
              .newBuilder()
  }
      builder.setRemote(toAddress(socketStats.remote));
    }
import java.security.cert.CertificateEncodingException;
          .setStreamsFailed(s.streamsFailed)
    for (InternalInstrumented<ServerStats> s : servers.servers) {
    SocketData.Builder builder = SocketData.newBuilder();

    }
    builder.setTarget(stats.target)
    return responseBuilder.build();
      }
        .setCallsFailed(stats.callsFailed)
    Preconditions.checkNotNull(security);
              .setTimestamp(Timestamps.fromNanos(event.timestampNanos));
        return Severity.CT_INFO;
import java.net.SocketAddress;
        .setData(toServerData(stats));
        return Severity.CT_WARNING;

import com.google.common.base.Preconditions;
    }
      case CT_WARNING:
      default:
  }
      }

  private static <T> T getFuture(ListenableFuture<T> future) {
 *
      builder
import java.util.ArrayList;
  }
        .setData(extractChannelData(stats));
        .newBuilder()
  static Severity toSeverity(Event.Severity severity) {

    }
        .setRef(toSubchannelRef(subchannel))
import io.grpc.channelz.v1.ChannelTrace;
      responseBuilder.addServer(ChannelzProtoUtil.toServer(s));
  // A version of Any.pack() that works with protolite.
        .build();
          .setLastRemoteStreamCreatedTimestamp(
import io.grpc.InternalChannelz.ChannelStats;
import io.grpc.channelz.v1.SocketOptionTcpInfo;
import io.grpc.InternalChannelz;
        .newBuilder()
import java.util.Collections;
        .setState(toChannelConnectivityState(stats.state))
    Preconditions.checkState(stats.sockets.isEmpty() || stats.subchannels.isEmpty());
import io.grpc.channelz.v1.ChannelRef;
        .setTcpiAdvmss(i.advmss)
    return ServerRef
        .setLastCallStartedTimestamp(Timestamps.fromNanos(stats.lastCallStartedNanos))
      case TRANSIENT_FAILURE:
 * A static utility class for turning internal data structures into protos.
            .asRuntimeException();
    } else {
        "one of tls or othersecurity must be non null");
      subchannelBuilder.addSubchannelRef(toSubchannelRef(childSubchannel));
    Subchannel.Builder subchannelBuilder = Subchannel
import io.grpc.InternalChannelz.ServerSocketsList;
          .setRemoteFlowControlWindow(
        .setEnd(rootChannels.end);
        .setCallsStarted(stats.callsStarted)
      }
    Channel.Builder channelBuilder = Channel
    } else {
import io.grpc.InternalWithLogId;
        .newBuilder()
    GetServersResponse.Builder responseBuilder = GetServersResponse
    final SocketOptionLinger lingerOpt;
import io.grpc.channelz.v1.SubchannelRef;
  }
    Server.Builder builder = Server
      builder.setOtherAddress(OtherAddress.newBuilder().setName(address.toString()).build());
              Timestamps.fromNanos(s.lastMessageSentTimeNanos))
    return responseBuilder.build();
    if (severity == null) {
 * <p>Works with both regular and lite protos.
                    .setDuration(Durations.fromMillis(timeoutMillis))
      ret.add(toSocketOptionAdditional(entry.getKey(), entry.getValue()));
    return ServerData
    }
          = Tls.newBuilder().setStandardName(security.tls.cipherSuiteStandardName);
/**
package io.grpc.protobuf.services;
        .setChannelId(obj.getLogId().getId())
    }
import io.grpc.channelz.v1.ChannelData;
        .setCallsSucceeded(stats.callsSucceeded)
import com.google.protobuf.util.Durations;
              Int64Value.of(s.localFlowControlWindow))
        .setTcpiRcvWscale(i.rcvWscale)
            packToAny(
        .setAdditional(
    Preconditions.checkNotNull(options);
  static SocketOption toSocketOptionAdditional(String name, String value) {
        .setName(obj.toString())
    Preconditions.checkNotNull(name);

  }
  static Address toAddress(SocketAddress address) {
        }
import io.grpc.channelz.v1.SocketOption;
    }
import io.grpc.channelz.v1.GetTopChannelsResponse;

        return State.TRANSIENT_FAILURE;
import java.net.InetSocketAddress;
              .setDescription(event.description)
    Address.Builder builder = Address.newBuilder();
      channelTraceEvents.add(builder.build());
        .setName(name)
  }
        return Severity.CT_ERROR;
import io.grpc.channelz.v1.SocketRef;
  static SocketData extractSocketData(SocketStats socketStats) {
                + "If this is an InProcessTransport this is expected.")
  }
        .setEnd(servers.end);
          .setMessagesReceived(s.messagesReceived)
          UdsAddress
          .setKeepAlivesSent(s.keepAlivesSent)
    GetServerSocketsResponse.Builder responseBuilder = GetServerSocketsResponse
        builder.setChannelRef(toChannelRef(event.channelRef));
import com.google.protobuf.MessageLite;
 * You may obtain a copy of the License at
final class ChannelzProtoUtil {
      }
    if (options.tcpInfo != null) {
        .build();
        .setTcpiLastDataRecv(i.lastDataRecv)
  }


import com.google.protobuf.ByteString;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        logger.log(Level.FINE, "Caught exception", e);
    return builder.build();
    return responseBuilder.build();
    return subchannelBuilder.build();
    return ChannelRef
    Preconditions.checkState(
      return Security.newBuilder().setOther(builder).build();
          .setLastLocalStreamCreatedTimestamp(
      builder.setTcpipAddress(
 * limitations under the License.
        .setSubchannelId(obj.getLogId().getId())
  static SubchannelRef toSubchannelRef(InternalWithLogId obj) {
              Timestamps.fromNanos(s.lastRemoteStreamCreatedTimeNanos))
import io.grpc.channelz.v1.Address.OtherAddress;
      T ret = future.get();
import io.grpc.channelz.v1.ChannelConnectivityState;
        .setAdditional(packToAny("SocketOptionLinger", lingerOpt))
        .setLastCallStartedTimestamp(Timestamps.fromNanos(stats.lastCallStartedNanos));
import io.grpc.channelz.v1.ServerData;
    builder.addAllOption(toSocketOptionsList(socketStats.socketOptions));
 * See the License for the specific language governing permissions and
import io.grpc.ConnectivityState;
  }
    switch (state) {

import io.grpc.channelz.v1.ChannelConnectivityState.State;
import java.util.logging.Logger;
      case CT_INFO:
    // listen sockets do not have remote nor data
import io.grpc.channelz.v1.ServerRef;
  }
  }
                    .build()))
      throw Status.INTERNAL.withCause(e).asRuntimeException();
    for (InternalInstrumented<SocketStats> listenSocket : stats.listenSockets) {
import io.grpc.InternalChannelz.ChannelTrace.Event;
    }
        if (security.tls.localCert != null) {
    return ChannelConnectivityState.newBuilder().setState(toState(s)).build();
  }
      ChannelTraceEvent.Builder builder =
    }
        return State.IDLE;
          tlsBuilder.setLocalCertificate(ByteString.copyFrom(
        return State.CONNECTING;
          .setDuration(Durations.fromSeconds(lingerSeconds))
      return ret;
        .setTcpiRto(i.rto)
      try {
  private static final Logger logger = Logger.getLogger(ChannelzProtoUtil.class.getName());
    }
  }
              .setFilename(address.toString()) // DomainSocketAddress.toString returns filename
    }

    }
      subchannelBuilder.addSocketRef(toSocketRef(childSocket));
    if (options.lingerSeconds != null) {
  static SocketOption toSocketOptionTcpInfo(InternalChannelz.TcpInfo i) {
      ret.add(toSocketOptionLinger(options.lingerSeconds));

    try {
          .build();
import io.grpc.InternalChannelz.SocketStats;
import io.grpc.channelz.v1.Subchannel;
        .setTcpiCaState(i.caState)
      builder.addListenSocket(toSocketRef(listenSocket));
    }
  static ServerRef toServerRef(InternalWithLogId obj) {
    return builder.build();
    }
    GetTopChannelsResponse.Builder responseBuilder = GetTopChannelsResponse
        .build();
        .setTcpiState(i.state)

  static ChannelData extractChannelData(InternalChannelz.ChannelStats stats) {
        return State.SHUTDOWN;
    for (InternalWithLogId childSocket : stats.sockets) {
        .build();
          .setLastMessageReceivedTimestamp(
  }

      responseBuilder.addSocketRef(ChannelzProtoUtil.toSocketRef(s));
    return SocketOption.newBuilder().setName(name).setValue(value).build();
import io.grpc.channelz.v1.SocketOptionLinger;
      case CT_ERROR:
  static Socket toSocket(InternalInstrumented<SocketStats> obj) {
  }
  static SocketRef toSocketRef(InternalWithLogId obj) {
import io.grpc.channelz.v1.ChannelTraceEvent.Severity;
 *
              Timestamps.fromNanos(s.lastMessageReceivedTimeNanos))
  }
  }
        .setAdditional(packToAny("SocketOptionTcpInfo", tcpInfo))
import io.grpc.channelz.v1.Security.OtherSecurity;
        .build();

  static ChannelConnectivityState toChannelConnectivityState(ConnectivityState s) {
import io.grpc.channelz.v1.GetServersResponse;
  static State toState(ConnectivityState state) {
      responseBuilder.addChannel(ChannelzProtoUtil.toChannel(c));
    builder.setData(extractSocketData(socketStats));
        }
      channelBuilder.addSubchannelRef(toSubchannelRef(subchannel));
        .setTcpiRetrans(i.retrans)
  static GetServerSocketsResponse toGetServerSocketsResponse(ServerSocketsList serverSockets) {
                  ByteString.copyFrom(inetAddress.getAddress().getAddress()))
    if (socketStats.data != null) {
        .setTcpiLastAckRecv(i.lastAckRecv)
        .setEnd(serverSockets.end);
import com.google.common.util.concurrent.ListenableFuture;
      case IDLE:
    for (InternalWithLogId childSubchannel : stats.subchannels) {
import io.grpc.InternalChannelz.RootChannelList;
      case CONNECTING:
 *     http://www.apache.org/licenses/LICENSE-2.0
        .setTcpiProbes(i.probes)

        builder.setValue((Any) security.other.any);
                SocketOptionTimeout.newBuilder()
 *
  }
 */
    if (address instanceof InetSocketAddress) {
 * you may not use this file except in compliance with the License.
      OtherSecurity.Builder builder = OtherSecurity.newBuilder().setName(security.other.name);
import java.util.logging.Level;
      if (event.channelRef != null) {
        .setTcpiReordering(i.reordering)
  static Subchannel toSubchannel(InternalInstrumented<ChannelStats> subchannel) {
              security.tls.remoteCert.getEncoded()));
        .setTcpiLastAckSent(i.lastAckSent)
    Preconditions.checkNotNull(address);
    return ChannelTrace.newBuilder()

      return State.UNKNOWN;
        .newBuilder()
  }
    }

      InetSocketAddress inetAddress = (InetSocketAddress) address;

      throw Status.INTERNAL.withCause(e).asRuntimeException();
    if (options.soTimeoutMillis != null) {
  public static final String SO_LINGER = "SO_LINGER";
    }
        .setName(obj.toString())
    Socket.Builder builder = Socket.newBuilder()
              Int64Value.of(s.remoteFlowControlWindow));
        .build();
    for (InternalInstrumented<ChannelStats> c : rootChannels.channels) {
    ServerStats stats = getFuture(obj.getStats());
    Preconditions.checkNotNull(value);
import io.grpc.InternalChannelz.ServerStats;
  static Channel toChannel(InternalInstrumented<ChannelStats> channel) {
  static List<SocketOption> toSocketOptionsList(InternalChannelz.SocketOptions options) {
import io.grpc.channelz.v1.Address;
                "SocketOptionTimeout",
        builder.setSubchannelRef(toSubchannelRef(event.subchannelRef));
    }
    List<SocketOption> ret = new ArrayList<>();
        .setCallsFailed(stats.callsFailed)
        .setTcpiSndMss(i.sndMss)
import io.grpc.InternalChannelz.TransportStats;
        .setName(TCP_INFO)
              .setPort(inetAddress.getPort())

        .setCallsSucceeded(stats.callsSucceeded)
        .setTcpiSndCwnd(i.sndCwnd)
        .build();
          .setLocalFlowControlWindow(
              Timestamps.fromNanos(s.lastLocalStreamCreatedTimeNanos))
    } else if (address.getClass().getName().endsWith("io.netty.channel.unix.DomainSocketAddress")) {
        throw Status.UNIMPLEMENTED
    return builder.build();
        .setRef(toChannelRef(channel))
    for (InternalWithLogId subchannel : stats.subchannels) {
import io.grpc.InternalInstrumented;
    }
        .setTcpiRetransmits(i.retransmits)
        .setTcpiLastDataSent(i.lastDataSent)
        .newBuilder()
  }


    }
        security.tls != null ^ security.other != null,
        .setTcpiUnacked(i.unacked)
import io.grpc.channelz.v1.Address.UdsAddress;
      } catch (CertificateEncodingException e) {
    if (lingerSeconds >= 0) {
        if (security.tls.remoteCert != null) {
  static SocketOption toSocketOptionLinger(int lingerSeconds) {
    return builder.build();
          .newBuilder()
        .setValue(value.toByteString())
  static GetTopChannelsResponse toGetTopChannelResponse(RootChannelList rootChannels) {
        .setRef(toSocketRef(obj))

    return SocketRef


          TcpIpAddress
              .build());
        .setTypeUrl("type.googleapis.com/grpc.channelz.v1." + typeName)
        .addAllEvents(toChannelTraceEvents(channelTrace.events))
      case READY:
    if (socketStats.security != null) {
    SocketOptionTcpInfo tcpInfo = SocketOptionTcpInfo.newBuilder()
    switch (severity) {

    for (Event event : events) {
        .setTcpiAto(i.ato)
              security.tls.localCert.getEncoded()));
        return State.UNKNOWN;
          .setStreamsSucceeded(s.streamsSucceeded)
    for (Map.Entry<String, String> entry : options.others.entrySet()) {
      if (event.subchannelRef != null) {
    if (socketStats.remote != null) {
    for (InternalWithLogId s : serverSockets.sockets) {
  static Server toServer(InternalInstrumented<ServerStats> obj) {
 *
        .setTcpiSacked(i.sacked)
 * Copyright 2018 The gRPC Authors
    List<ChannelTraceEvent> channelTraceEvents = new ArrayList<>();

        return Severity.CT_UNKNOWN;
import io.grpc.channelz.v1.Address.TcpIpAddress;
    return SubchannelRef
    return SocketOption.newBuilder()
        .setData(extractChannelData(stats));
        .build();
        .setTcpiFackets(i.fackets)
  static SocketOption toSocketOptionTimeout(String name, int timeoutMillis) {
 * distributed under the License is distributed on an "AS IS" BASIS,
        .setTcpiSndWscale(i.sndWscale)
        .newBuilder()
import io.grpc.channelz.v1.GetServerSocketsResponse;
 * Licensed under the Apache License, Version 2.0 (the "License");

      ret.add(toSocketOptionTimeout(SO_TIMEOUT, options.soTimeoutMillis));

    return channelBuilder.build();
        .newBuilder()
    } catch (InterruptedException e) {
          ChannelTraceEvent.newBuilder()
      ret.add(toSocketOptionTcpInfo(options.tcpInfo));
