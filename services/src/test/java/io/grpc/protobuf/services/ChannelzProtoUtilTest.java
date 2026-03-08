          TcpIpAddress
        socketOptionTcpInfo,
    ChannelStats stats =
    DomainSocketAddress uds = new DomainSocketAddress(path);
        GetServerSocketsResponse
    assertEquals(subchannelRef, ChannelzProtoUtil.toSubchannelRef(subchannel));
            .addChannel(channelProto)
            new InternalChannelz.SocketOptions.Builder().build()))
        return name;
  private final SocketOption sockOptLingerDisabled =
  }
  public void toSocket_withDataWithOptions() throws Exception {

        Address.newBuilder().setUdsAddress(
import io.grpc.channelz.v1.GetServersResponse;

                          .setTcpiRetransmits(72)
            .newBuilder()
  public void toSocketRef() {
import java.net.InetSocketAddress;
                  .build())
      .build();
        .setChannelRef(channel)
        Address.newBuilder().setOtherAddress(

      .setSocketId(socket.getLogId().getId())

      .setLastMessageReceivedTimestamp(Timestamps.fromNanos(10))
  @Test
      .setSacked(713)
    assertEquals(
    for (ConnectivityState connectivityState : ConnectivityState.values()) {
  }
        ChannelzProtoUtil.toAddress(inet4));
  }
  private final SocketRef listenSocketRef = SocketRef

  }
                .setIpAddress(ByteString.copyFrom(inet4.getAddress().getAddress()))
            .build(),
            .addListenSocket(listenSocketRef)
      .build();
    assertEquals(
import static org.mockito.Mockito.when;
      .setRto(78)
                          .setTcpiSndMss(710)
        ChannelzProtoUtil.toSocketOptionTcpInfo(channelzTcpInfo));
      .setReordering(728)
  public void toState() {
      .setRcvWscale(77)


  private final ChannelRef channelRef = ChannelRef
            .build(),
        .setSockets(ImmutableList.<InternalWithLogId>of(socket))
                          .setTcpiLastAckSent(718)
import io.grpc.InternalChannelz;
import java.net.SocketAddress;
                          .setTcpiPmtu(721)
      .newBuilder()
                    .setNumEventsLogged(1234)
  public void toAddress_inet() throws Exception {
          severity.name(),
    assertEquals(
  private final Server serverProto = Server
import io.grpc.InternalChannelz.SocketStats;
import io.grpc.channelz.v1.Address.OtherAddress;
      .setTcpipAddress(
  public void toSubchannel_noChildren() throws Exception {
        .build(),

          connectivityState.name(),
            .newBuilder()
  public void toSocketOptionLinger() {

            .newBuilder()
        GetServerSocketsResponse.getDefaultInstance(),
        .build();
                          .setTcpiRto(78)
      .setCallsFailed(3)

import com.google.protobuf.util.Timestamps;
      .setCallsFailed(3)
import io.grpc.InternalChannelz.ServerList;
      .setRcvMss(711)
                          .setTcpiCaState(71)


 */
        ChannelzProtoUtil.toSocket(socket));
    assertThat(
  public void socketSecurityTls() throws Exception {
            .addOption(socketOptionTcpInfo)
  @Test
        GetTopChannelsResponse
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(

  private final TestListenSocket listenSocket = new TestListenSocket();
            .addSubchannelRef(subchannelRef)
import com.google.common.collect.ImmutableMap;
            .addSubchannelRef(ChannelzProtoUtil.toSubchannelRef(subchannel2))
    assertEquals(
    assertEquals(serverData, ChannelzProtoUtil.toServerData(server.serverStats));
      .build();
            new ServerSocketsList(Collections.<InternalWithLogId>emptyList(), false)));
        Security.newBuilder().setTls(
      .newBuilder()
    assertEquals(
import io.grpc.protobuf.services.ChannelzTestHelper.TestListenSocket;
            .addChannel(ChannelzProtoUtil.toChannel(channel2))
  private final TestChannel subchannel = new TestChannel();
        .newBuilder()
  public void toGetTopChannelsResponse() {
  public void toAddress_other() throws Exception {
            .build(),
            .addAllEvents(Arrays.asList(protoEvent1, protoEvent2))
        .containsExactly(sockOptAdditional);
              Any.newBuilder()

      = new InternalChannelz.TcpInfo.Builder()
            .setNumEventsLogged(1234)
                ImmutableList.<InternalInstrumented<ChannelStats>>of(channel), false)));
        .build();

      SocketOption.newBuilder()
            .newBuilder()
    // no options
        .setTimestampNanos(34)
    assertEquals(

  @Test
import io.grpc.channelz.v1.ChannelTraceEvent;
    assertEquals(

        .build();
        socketDataWithDataNoSockOpts
      .setFackets(716)

        .setSubchannels(ImmutableList.<InternalWithLogId>of(subchannel1))
  }
  @Test
  private static ChannelStats.Builder toBuilder(ChannelStats stats) {
    // 2 results, end
                      SocketOptionTcpInfo.newBuilder()
      .setProbes(73)
      .newBuilder()
        .setValue("some-made-up-value2")
  public void toChannel() throws Exception {
  @Test
        GetServersResponse.getDefaultInstance(),
  private static SocketOptions.Builder toBuilder(SocketOptions options) {
  public void toSubchannel_subchannelChildren() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
  public void toServerRef() {
        ChannelzProtoUtil.toSubchannel(subchannel));
  private final ChannelTrace channelTrace = ChannelTrace
  }
        .build();
      .newBuilder()
                  .setTypeUrl("type.googleapis.com/grpc.channelz.v1.SocketOptionTcpInfo")
    assertEquals(
            .setEnd(true)
  @Test

                          .setDuration(Durations.fromMillis(200))
  }

            .setRef(socketRef)
      .newBuilder()
    assertThat(
        GetServerSocketsResponse
            .setTypeUrl("type.googleapis.com/grpc.channelz.v1.GetChannelRequest")
    for (Map.Entry<String, String> entry : options.others.entrySet()) {
    if (!stats.subchannels.isEmpty()) {
    TestSocket socket2 = new TestSocket();
                .addOption("SO_MADE_UP_OPTION", "some-made-up-value")
 * you may not use this file except in compliance with the License.
        .newBuilder()
  }
  @Test
import io.grpc.protobuf.services.ChannelzTestHelper.TestServer;

  private final TestServer server = new TestServer();
        .setCallsSucceeded(stats.callsSucceeded)
          .setAdditional(
import io.grpc.channelz.v1.Server;
    when(remote.getEncoded()).thenReturn("remotecert".getBytes(StandardCharsets.UTF_8));
            .toBuilder()
      .newBuilder()
      .setCallsStarted(1)
              .setIpAddress(ByteString.copyFrom(
        .setTarget(stats.target)
import io.grpc.channelz.v1.Socket;
    // 1 result, paginated
      .setLocalFlowControlWindow(Int64Value.newBuilder().setValue(11))
 * distributed under the License is distributed on an "AS IS" BASIS,
                          .setTcpiLost(714)
        .build();
    assertEquals(socketRef, ChannelzProtoUtil.toSocketRef(socket));
        sockOptTimeout200ms, ChannelzProtoUtil.toSocketOptionTimeout("SO_TIMEOUT", 200));
    if (!stats.sockets.isEmpty()) {
            .build(),
                          .setTcpiUnacked(712)

      .newBuilder()
  }
          .build();
            .build(),
    SocketOptions.Builder builder = new SocketOptions.Builder()
        serverProto
            Tls.newBuilder()
      .setCreationTimestamp(Timestamps.fromNanos(1000))
    assertEquals(
        ChannelzProtoUtil.toGetTopChannelResponse(
          .setAdditional(
import io.grpc.channelz.v1.ServerRef;
            .setData(
  private final SocketOption sockOptAdditional = SocketOption
        ChannelzProtoUtil.toChannel(channel));
import io.grpc.InternalChannelz.ChannelStats;
            new ServerList(
    assertEquals(ChannelTraceEvent.Severity.CT_UNKNOWN, ChannelzProtoUtil.toSeverity(null));
  private final ChannelData subchannelData = ChannelData
package io.grpc.protobuf.services;
      .setLastAckSent(718)
  }
            .setEnd(true)
import io.grpc.channelz.v1.GetTopChannelsResponse;
 * See the License for the specific language governing permissions and
                    .setEvents(Arrays.asList(event1, event2))
 * limitations under the License.
  @Test
      builder.addOption(entry.getKey(), entry.getValue());
            new ServerSocketsList(ImmutableList.<InternalWithLogId>of(socket), false)));
    assertEquals(
  public void toSocketData() throws Exception {
    assertEquals(
      .build();
      .setRetransmits(72)
      .setKeepAlivesSent(8)
                          .toByteString()))
        ChannelzProtoUtil.toGetServersResponse(
import java.security.cert.Certificate;
    // what is packed here is not important, just pick some proto message
  }
import io.grpc.InternalChannelz.ChannelTrace.Event.Severity;
        .addListenSockets(
            new RootChannelList(
                  .setValue(
  public void toSocketOptionAdditional() {
        channelProto
import java.util.Collections;
        .setChannelTrace(new InternalChannelz.ChannelTrace.Builder()
                          .setTcpiSndWscale(76)
      .build();
        .build();
    assertEquals(
        sockOptAdditional,
      .setRef(channelRef)
            .addSubchannelRef(ChannelzProtoUtil.toSubchannelRef(otherSubchannel))
      .setAto(79)
      .setLastAckRecv(720)
              Any.newBuilder()
        ChannelzProtoUtil.toSubchannel(subchannel));
    assertEquals(
        .build();
        ChannelzProtoUtil.toSocketOptionsList(
import io.grpc.channelz.v1.ChannelConnectivityState;
      .setStreamsFailed(5)
          TcpIpAddress
        ChannelzProtoUtil.toGetServerSocketsResponse(
            .toBuilder()
        .build(),
        = new SocketOptions(null, null, null, ImmutableMap.of("test_name", "test_value"));
    subchannel.stats = toBuilder(subchannel.stats)
            .build(),
      public String toString() {
      .setValue("some-made-up-value")
                  .build())
      .setMessagesReceived(7)
                .setLocalCertificate(ByteString.copyFrom("localcert", StandardCharsets.UTF_8)))
    return new ServerStats.Builder()
                          .setTcpiProbes(73)

                          .setTcpiRtt(723)
import static org.junit.Assert.assertEquals;
  private final ServerData serverData = ServerData
  @Test
          ChannelzProtoUtil.toState(connectivityState).name()); // OK because test isn't proguarded.
        .build(),
import io.netty.channel.unix.DomainSocketAddress;
      .setLastCallStartedTimestamp(Timestamps.fromNanos(4))
                          .setTcpiRetrans(715)
        .setLastCallStartedNanos(stats.lastCallStartedNanos)
        ChannelzProtoUtil.toSocket(socket).getSecurity());

    Event event2 = new Event.Builder()
      .setRcvSsthresh(722)
  public void toSocketOptionTcpInfo() {
                SocketData
            .build(),

            new RootChannelList(
        .setTcpInfo(channelzTcpInfo)
            .build(),
            .newBuilder()

        subchannelProto.toBuilder()
            .setChannelTrace(
    assertEquals(
    // multiple listen sockets
                    .build())
        .setCallsFailed(stats.callsFailed)
            .build(),
    // with options
  @Test
      builder.setSockets(stats.sockets);
            .build(),
            .addSocketRef(socketRef)
                  ((InetSocketAddress) socket.remote).getAddress().getAddress()))
            .newBuilder()
                  .setTypeUrl("type.googleapis.com/grpc.channelz.v1.SocketOptionTimeout")
        .setSeverity(ChannelTraceEvent.Severity.CT_INFO)
import io.grpc.channelz.v1.SocketOptionLinger;
                    .setCreationTimeNanos(1000)
          .build();
import io.grpc.channelz.v1.SubchannelRef;

              .setIpAddress(ByteString.copyFrom(
  @Test
                ImmutableList.<InternalInstrumented<ChannelStats>>of(channel), true)));
    assertEquals(serverProto, ChannelzProtoUtil.toServer(server));
import io.grpc.InternalChannelz.ServerStats;
    // 2 results, end
        .setData(subchannelData)
        socketDataWithDataNoSockOpts,
    channel.stats = toBuilder(channel.stats)
                    .newBuilder(socketDataWithDataNoSockOpts)
/*
    TestServer server2 = new TestServer();
  }
        .addListenSockets(stats.listenSockets);
      .setSocketId(id(listenSocket))
    assertThat(

        new InternalChannelz.Tls("TLS_NULL_WITH_NULL_NULL", local, remote));
 *
            .build(),
  }
import static com.google.common.truth.Truth.assertThat;
  @Test
    assertEquals(serverRef, ChannelzProtoUtil.toServerRef(server));
              Any.newBuilder()
  @Test
                new InternalChannelz.ChannelTrace.Builder()
        .setState(stats.state)
import io.grpc.channelz.v1.GetServerSocketsResponse;
      .setCallsSucceeded(2)

    assertEquals(

      .setLastDataRecv(719)
            new ServerList(Collections.<InternalInstrumented<ServerStats>>emptyList(), false)));
                          .build()
        .setSocketOptionLingerSeconds(10)
    ChannelStats.Builder builder = new ChannelStats.Builder()
  @Test
  }
                          .setTcpiLastDataRecv(719)
    String path = "/tmp/foo";
  @Test
            .toBuilder()


      .newBuilder()
      .setTcpipAddress(
    assertEquals(
      .newBuilder()
  @Test
  private final InternalChannelz.TcpInfo channelzTcpInfo
                .setStandardName("TLS_NULL_WITH_NULL_NULL")
        .setDescription("event1")
  @Test
import io.grpc.channelz.v1.ChannelData;
        .build();
    assertEquals(sockOptlinger10s, ChannelzProtoUtil.toSocketOptionLinger(10));
  public void channelTrace_withEvents() {
        ChannelzProtoUtil.toServer(server));
    }
    TestChannel otherSubchannel = new TestChannel();
        ChannelzProtoUtil.toSocket(socket));
              .setPort(1234))
            new InternalChannelz.OtherSecurity("other_security", packed));
    assertEquals(
  }

        .build();
      .setRtt(723)
        .setName("SO_MADE_UP_OPTION2")
            ChannelzProtoUtil.toSocket(socket).getSecurity());
                  ((InetSocketAddress) listenSocket.listenAddress).getAddress().getAddress()))
      .newBuilder()
        ChannelzProtoUtil.toSocketOptionsList(
            .toBuilder()
      .setName(listenSocket.toString())
              .newBuilder()
  public void toSocketOptionsList() {
    assertEquals(
      .setCallsSucceeded(2)

      .build();
                          .setTcpiSndSsthresh(725)

                .addOption("SO_MADE_UP_OPTION2", "some-made-up-value2")
  @Test
      .setData(serverData)
        .build();
                      SocketOptionTimeout.newBuilder()
        .build();
  @Test
            .build(),
  public void toSocket_withDataNoOptions() throws Exception {
        .build();

  public void toChannelRef() {
          .setName("SO_LINGER")
import io.grpc.channelz.v1.ChannelTrace;

    assertEquals(
      .build();
            .setLocal(localAddress)
            .addSocketRef(ChannelzProtoUtil.toSocketRef(socket2))
        .build();
  @Test

          .setName("TCP_INFO")
        .setCallsStarted(stats.callsStarted)
    assertEquals(
            .toBuilder()
import java.util.Arrays;
            .setLocalCertificate(ByteString.copyFrom("localcert", StandardCharsets.UTF_8))
            .addSocketRef(socketRef)
            new InternalChannelz.SocketOptions.Builder()
          .setAdditional(
      .setNumEventsLogged(1234)
      .setAdvmss(727)
    assertThat(
        .setSubchannels(ImmutableList.<InternalWithLogId>of(subchannel, otherSubchannel))
            .setEnd(true)
                .addOption("SO_MADE_UP_OPTION", "some-made-up-value")
    subchannel.stats = toBuilder(subchannel.stats)
    TestSocket otherSocket = new TestSocket();
            .build(),
      .setName("SO_MADE_UP_OPTION")
                          .setTcpiLastAckRecv(720)
import io.grpc.InternalChannelz.ServerSocketsList;
        ChannelzProtoUtil.toGetTopChannelResponse(
  private final ChannelData channelData = ChannelData
 * You may obtain a copy of the License at
        .setSubchannels(ImmutableList.<InternalWithLogId>of(subchannel1, subchannel2))
    InetSocketAddress inet4 = new InetSocketAddress(Inet4Address.getByName("10.0.0.1"), 1000);
        .newBuilder()
  @Test
import com.google.protobuf.ByteString;
    assertEquals(
            .addSocketRef(socketRef)
 * Copyright 2018 The gRPC Authors
      .setSubchannelId(subchannel.getLogId().getId())
        ChannelzProtoUtil.toChannel(channel));
      .build();
            new RootChannelList(
              .newBuilder()
    Event event1 = new Event.Builder()
 *
      .setCallsStarted(1)
            .addChannel(channelProto)
      SocketOption.newBuilder()
      .setLastLocalStreamCreatedTimestamp(Timestamps.fromNanos(2))
  }

    assertEquals(
                .setFilename(path))
}
        ChannelzProtoUtil.toSocket(socket).getSecurity());
import io.grpc.channelz.v1.Security;
      .setName(subchannel.toString())

              .newBuilder()
      .setData(channelData)
    server.serverStats = toBuilder(server.serverStats)
            .build(),
        .build();
            .toBuilder()
        ChannelzProtoUtil.toGetServerSocketsResponse(
  @Test
            .setEnd(true)
                          .setDuration(Durations.fromSeconds(10))
        .setTimestamp(Timestamps.fromNanos(34))
          .build();
            .addSocketRef(socketRef)
        toBuilder(channel.stats)
    assertEquals(
    TestChannel subchannel2 = new TestChannel();
  }
      .build();
  }
        .setSockets(ImmutableList.<InternalWithLogId>of(socket, otherSocket))
            .build(),

  public void channelTrace_withoutEvents() {
    assertEquals(sockOptLingerDisabled, ChannelzProtoUtil.toSocketOptionLinger(-1));
      .build();
  private final Address remoteAddress = Address
                    .addOption(
        .addListenSockets(ImmutableList.<InternalInstrumented<SocketStats>>of(listenSocket))
            .newBuilder()
  @Test
            .toBuilder()
            new RootChannelList(
  }
                          .setActive(true)
            .addListenSocket(listenSocketRef)
                .setName(name))
      assertEquals(
  @Test
import com.google.protobuf.MessageLite;
    socket.security = new InternalChannelz.Security(
                .newBuilder()
        .setLastCallStartedNanos(stats.lastCallStartedNanos);
            OtherAddress

        .setSubchannelRef(subchannel)
  public void toSeverity() {
    assertEquals(ChannelzProtoUtil.extractChannelData(stats), protoStats);
    final String name = "my name";

              .setPort(1000))
    assertEquals(
      .setState(ChannelConnectivityState.newBuilder().setState(State.READY))
import io.grpc.channelz.v1.SocketData;
      .setTarget("sometarget")

      .setSndCwnd(726)
        .setRef(subchannelRef)

    assertEquals(
        .setSubchannelRef(subchannelRef)
            .build(),
                          .setTcpiRcvMss(711)

                ImmutableList.<InternalInstrumented<ServerStats>>of(server, server2), true)));
        Socket
  @Test

                        SocketOption
                          .setTcpiRttvar(724)
      .setName(socket.toString())
  }

 *     http://www.apache.org/licenses/LICENSE-2.0
                          .setTcpiAto(79)
  }
      .setServerId(server.getLogId().getId())
  private final ServerRef serverRef = ServerRef
    // no listen sockets
      .build();
                          .setTcpiFackets(716)
      @Override
    SocketRef otherListenSocketRef = ChannelzProtoUtil.toSocketRef(otherListenSocket);
        .setTimestampNanos(12)
import com.google.protobuf.Int64Value;
                          .setTcpiBackoff(74)
            .addServer(serverProto)
            .build(),
        GetServerSocketsResponse
            new InternalChannelz.SocketOptions.Builder().setSocketOptionTimeoutMillis(200).build()))
                .setPort(1000))
            .addSocketRef(ChannelzProtoUtil.toSocketRef(otherSocket))
            Tls.newBuilder()
        ChannelzProtoUtil.toGetServersResponse(
  public void toSubchannelRef() {
      builder.setSubchannels(stats.subchannels);
    assertEquals(State.UNKNOWN, ChannelzProtoUtil.toState(null));
    // 2 results, end

        .setDescription("event2")
    // 1 result, end
                            .setValue("listen_option_value")))

        .setSeverity(Severity.CT_ERROR)
    return builder;
        .setSubchannels(ImmutableList.<InternalWithLogId>of(subchannel))
    when(local.getEncoded()).thenReturn("localcert".getBytes(StandardCharsets.UTF_8));
                  .build())
import static org.mockito.Mockito.mock;

                ImmutableList.<InternalInstrumented<ChannelStats>>of(channel, channel2), true)));
      .setBackoff(74)
  }
import io.grpc.channelz.v1.Security.Tls;
            .setRef(socketRef)
            .build(),
  public void toSubchannel_socketChildren() throws Exception {
            .addServer(serverProto)
import io.grpc.channelz.v1.Address.UdsAddress;
import io.grpc.channelz.v1.Address;
            .build(),
        Any.newBuilder()
                          .setTcpiOptions(75)
  private final SocketOption sockOptlinger10s =

    Any packed =
            .build(),
      .setName(channel.toString())
  private final Address localAddress = Address
import io.grpc.channelz.v1.ChannelConnectivityState.State;
      .setState(ChannelConnectivityState.newBuilder().setState(State.READY))
      .build();
            .build(),
@RunWith(JUnit4.class)
      assertEquals(

    assertEquals(channelData, ChannelzProtoUtil.extractChannelData(channel.stats));
    assertEquals(
    assertEquals(
            .newBuilder()
      .setUnacked(712)
                .newBuilder()
        Socket
            new InternalChannelz.SocketOptions.Builder().setSocketOptionLingerSeconds(10).build()))
        ChannelzProtoUtil.toGetTopChannelResponse(
    }
    assertEquals(
      SocketOption.newBuilder()
            .setData(
      .newBuilder()
    return builder;
              Any.newBuilder()
        Socket
    assertEquals(

        .setChannelRef(channelRef)
  private final Channel channelProto = Channel
    // empty results
    server.serverStats = toBuilder(server.serverStats)
    ChannelStats stats = toBuilder(channel.stats)
 * Licensed under the Apache License, Version 2.0 (the "License");
            .setRemote(remoteAddress)
import io.grpc.channelz.v1.GetChannelRequest;

            .addSubchannelRef(ChannelzProtoUtil.toSubchannelRef(subchannel1))
            .addChannel(channelProto)
    SocketAddress other = new SocketAddress() {
      .newBuilder()
        ChannelzProtoUtil.extractSocketData(socket.getStats().get()));
        GetServersResponse
    assertThat(
import io.grpc.channelz.v1.Security.OtherSecurity;
import io.grpc.channelz.v1.Address.TcpIpAddress;
    assertEquals(
  @Test
            .addSubchannelRef(ChannelzProtoUtil.toSubchannelRef(subchannel1))
import com.google.protobuf.Any;

        Address.newBuilder().setTcpipAddress(
  public void toGetServerSocketsResponse() {
                .build()))
    TestChannel channel2 = new TestChannel();
        ChannelzProtoUtil.toGetServersResponse(
            .addServer(serverProto)
  }
            .addOption(sockOptlinger10s)
            .toBuilder()
        subchannelProto
  public void toSocket_noDataWithOptions() throws Exception {
      .setRttvar(724)
  public void extractChannelData() {
import io.grpc.channelz.v1.SocketOptionTcpInfo;
      .setStreamsSucceeded(4)
  public void extractSocketData() throws Exception {
            .toBuilder()
    }

import io.grpc.channelz.v1.ServerData;
            .newBuilder()
            .setData(socketDataWithDataNoSockOpts)
        = new InternalChannelz.Security(
  private final Address listenAddress = Address
          TcpIpAddress
      .build();
                SocketData
 *
        .setTrace(channelTrace
        ChannelzProtoUtil.toSocketOptionAdditional("SO_MADE_UP_OPTION", "some-made-up-value"));
import org.junit.Test;
import io.grpc.InternalInstrumented;
            .addServer(ChannelzProtoUtil.toServer(server2))
      .setRef(serverRef)
                          .setTcpiRcvWscale(77)
            new ServerSocketsList(ImmutableList.<InternalWithLogId>of(socket, socket2), true)));
    assertEquals(
                    .newBuilder()
        ChannelzProtoUtil.toSubchannel(subchannel));
      .newBuilder()

    // empty results
                  .setTypeUrl("type.googleapis.com/grpc.channelz.v1.SocketOptionLinger")
  }
                Collections.<InternalInstrumented<ChannelStats>>emptyList(), true)));
      .setCallsStarted(1)
      .setLastRemoteStreamCreatedTimestamp(Timestamps.fromNanos(3))
            .setRemoteCertificate(ByteString.copyFrom("remotecert", StandardCharsets.UTF_8)))
import java.nio.charset.StandardCharsets;
    assertEquals(channelProto, ChannelzProtoUtil.toChannel(channel));
        .containsExactly(sockOptTimeout200ms);
                          .setTcpiReordering(728)
                          .setTcpiSacked(713)
        ChannelzProtoUtil.extractSocketData(socket.getStats().get()));
            .build(),
        .setCallsStarted(stats.callsStarted)
    }
    socket.security
        .setSocketOptionLingerSeconds(options.lingerSeconds);
        Security.newBuilder().setOther(

    assertEquals(
    SocketOption otherOption = SocketOption
        subchannelProto.toBuilder()
                        SocketOption.newBuilder()

            new ServerList(ImmutableList.<InternalInstrumented<ServerStats>>of(server), false)));
      .setSndSsthresh(725)
            .setRemoteCertificate(ByteString.copyFrom("remotecert", StandardCharsets.UTF_8)))
        .setCallsFailed(stats.callsFailed)
  private static ServerStats.Builder toBuilder(ServerStats stats) {
      .setState(70)
            .build(),
        socketDataWithDataNoSockOpts
  private final TestSocket socket = new TestSocket();
import com.google.common.collect.ImmutableList;
            .setStandardName("TLS_NULL_WITH_NULL_NULL")
        .isEmpty();
  private final SocketOption sockOptTimeout200ms =
            new ServerSocketsList(ImmutableList.<InternalWithLogId>of(socket), true)));
                            .setName("test_name").setValue("test_value")))

  private final SubchannelRef subchannelRef = SubchannelRef
  public void toGetServersResponse() {
import static io.grpc.InternalChannelz.id;
            .build(),

        GetServersResponse
            Tls.newBuilder()
    assertEquals(
    }
                          .setTcpiLastDataSent(717)
      .setCallsFailed(3)
            TcpIpAddress
      .setStreamsStarted(1)

                .build()))
      .setLastDataSent(717)
  public void toServerData() throws Exception {
    ChannelData protoStats = channelData.toBuilder().setTrace(channelTrace).build();
                          .setTcpiState(70)
            .setEnd(true)
    socket.socketOptions = toBuilder(socket.socketOptions)
import io.grpc.ConnectivityState;
          .build();
      .setSndMss(710)
        ChannelzProtoUtil.toSocket(listenSocket));
                          .toByteString())
          .setName("SO_LINGER")
  @Test
    MessageLite contents = GetChannelRequest.newBuilder().setChannelId(1).build();
        GetServersResponse
import io.grpc.InternalWithLogId;
    socket.security = new InternalChannelz.Security(
    // empty results
        .build();
                            .setName("listen_option")
  @Test
  }
import org.junit.runner.RunWith;
      .setTcpipAddress(
            .setValue(contents.toByteString())
        ChannelzProtoUtil.toSocket(socket).getSecurity());
import io.grpc.InternalChannelz.SocketOptions;
      .setLastMessageSentTimestamp(Timestamps.fromNanos(9))
      .newBuilder()
        ChannelzProtoUtil.toSubchannel(subchannel));
                  .setValue(
      .build();
  }
                          .toByteString())
            UdsAddress
import io.grpc.channelz.v1.SocketOptionTimeout;
                          .setTcpiSndCwnd(726)
      .setCallsSucceeded(2)
      .setRemoteFlowControlWindow(Int64Value.newBuilder().setValue(12))
          ChannelzProtoUtil.toSeverity(severity).name()); // OK because test isn't proguarded.
        subchannelProto,
  @Test
  }
  private final SocketOption socketOptionTcpInfo =
        .build();
        .setSeverity(ChannelTraceEvent.Severity.CT_ERROR)
  }
import com.google.protobuf.util.Durations;
            .setRef(listenSocketRef)
            .build())
      .setRetrans(715)
        Security.newBuilder().setTls(
import java.net.Inet4Address;

                  .setValue(SocketOptionLinger.getDefaultInstance().toByteString())
  }

            OtherSecurity.newBuilder().setName("other_security").setValue(packed))

public final class ChannelzProtoUtilTest {
    assertEquals(ChannelzProtoUtil.extractChannelData(stats), protoStats);
import io.grpc.channelz.v1.SocketOption;
    Certificate local = mock(Certificate.class);
        ChannelzProtoUtil.toGetServersResponse(
        ChannelzProtoUtil.toSubchannel(subchannel));
        .setCallsSucceeded(stats.callsSucceeded)
          .setName("SO_TIMEOUT")
      .setCaState(71)

import io.grpc.InternalChannelz.RootChannelList;
        .toBuilder()
  public void toSocketOptionTimeout() {
    // 1 result, end
  }
  private final Subchannel subchannelProto = Subchannel
    assertEquals(
        .build();
  }
import io.grpc.InternalChannelz.ChannelTrace.Event;
                          .build()

  }
import io.grpc.protobuf.services.ChannelzTestHelper.TestChannel;
                      SocketOptionLinger.newBuilder()
import io.grpc.channelz.v1.Channel;
        .setTimestamp(Timestamps.fromNanos(12))
        .containsExactly(sockOptlinger10s);
            .addSubchannelRef(subchannelRef)
        ChannelzProtoUtil.toAddress(uds));
    assertEquals(
import io.grpc.channelz.v1.Subchannel;
import io.grpc.protobuf.services.ChannelzTestHelper.TestSocket;
    subchannel.stats = toBuilder(subchannel.stats)
    assertEquals(
      .setChannelId(channel.getLogId().getId())
      .newBuilder()
            .setEnd(true)
      .setLost(714)
    TestChannel subchannel1 = new TestChannel();
import io.grpc.channelz.v1.ChannelRef;
        Security.newBuilder().setTls(
  private final TestChannel channel = new TestChannel();
                  .setValue(
      SocketOption.newBuilder()
            .addSocketRef(socketRef)
    assertEquals(channelRef, ChannelzProtoUtil.toChannelRef(channel));
            ImmutableList.<InternalInstrumented<SocketStats>>of(otherListenSocket))
    // 1 listen socket
      .setMessagesSent(6)
        ChannelzProtoUtil.toSocketOptionsList(
      .build();
    // 1 result, paginated
        ChannelzProtoUtil.toSocketOptionsList(
  private final SocketRef socketRef = SocketRef
    ChannelTraceEvent protoEvent1 = ChannelTraceEvent
  public void socketSecurityOther() throws Exception {

                          .build()
            .build(),
        serverProto
        .setSocketOptionTimeoutMillis(options.soTimeoutMillis)
  public void toServer() throws Exception {
        .setDescription("event1")

        .containsExactly(sockOptAdditional, otherOption);

            .build();
                .newBuilder()
    Certificate remote = mock(Certificate.class);

  @Test
      .setLastCallStartedTimestamp(Timestamps.fromNanos(4))
        .setDescription("event2")

            .setLocal(listenAddress)
    socket.socketOptions
  }
        subchannelProto
import org.junit.runners.JUnit4;
  public void toAddress_uds() throws Exception {
      .newBuilder()
        channelProto
        ChannelzProtoUtil.toGetServerSocketsResponse(
    ChannelData protoStats = channelData
        GetTopChannelsResponse
            .build(),
      .setTarget("sometarget")
            .setStandardName("TLS_NULL_WITH_NULL_NULL")
      .build();
  @Test
                            .newBuilder()

            .newBuilder()
            .setCreationTimeNanos(1000)
    socket.security = new InternalChannelz.Security(

        .newBuilder()
        .setSeverity(Severity.CT_INFO)
            .setLocal(localAddress)

            .newBuilder()
import io.grpc.channelz.v1.SocketRef;
          .setAdditional(
      .setLastCallStartedTimestamp(Timestamps.fromNanos(4))
            new InternalChannelz.SocketOptions
            new ServerList(ImmutableList.<InternalInstrumented<ServerStats>>of(server), true)));


  }
        ChannelzProtoUtil.toGetServerSocketsResponse(
              .setIpAddress(ByteString.copyFrom(
                  .setTypeUrl("type.googleapis.com/grpc.channelz.v1.SocketOptionLinger")

            .build();
        new InternalChannelz.Tls("TLS_NULL_WITH_NULL_NULL", /*localCert=*/ null, remote));
      .setName(server.toString())
                  ((InetSocketAddress) socket.local).getAddress().getAddress()))
      }
                    .addOption(
              .setPort(1000))
  private final SocketData socketDataWithDataNoSockOpts = SocketData
            .setRemote(remoteAddress)
                          .setTcpiAdvmss(727)
    subchannel.stats = toBuilder(subchannel.stats)
      .setSndWscale(76)
  }
        ChannelzProtoUtil.toGetTopChannelResponse(
        ChannelzProtoUtil.toServer(server));
    for (Severity severity : Severity.values()) {
        ChannelzProtoUtil.toAddress(other));
      .setPmtu(721)
        new InternalChannelz.Tls("TLS_NULL_WITH_NULL_NULL", local, /*remoteCert=*/ null));
      .build();
    channel.stats = toBuilder(channel.stats)
    ChannelTraceEvent protoEvent2 = ChannelTraceEvent
  @Test
            .newBuilder()
    // 1 result, paginated
        GetTopChannelsResponse.newBuilder().setEnd(true).build(),
        ChannelzProtoUtil.toSocketOptionsList(
            .addListenSocket(otherListenSocketRef)
        ChannelzProtoUtil.extractSocketData(socket.getStats().get()));
  }
import java.util.Map;
        GetTopChannelsResponse
      .setOptions(75)

    };
                .Builder()
    TestListenSocket otherListenSocket = new TestListenSocket();
            .build())
    // 1 result, end
                          .setTcpiRcvSsthresh(722)
  @Test

