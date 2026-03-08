        /*messagesSent=*/ 6,
final class ChannelzTestHelper {
          .toString();
              socketOptions,
  }
}
          .toString();

              transportStats,
    @Override
 *
import io.grpc.InternalChannelz.ServerStats;
          .add("logId", getLogId())
  }
    public String toString() {
    @Override
    SocketAddress local = new InetSocketAddress("10.0.0.1", 1000);

      return MoreObjects.toStringHelper(this)
 * limitations under the License.
        .setSubchannels(Collections.<InternalWithLogId>emptyList())
    }

        .setCallsStarted(1)
    }
    ChannelStats stats = new ChannelStats.Builder()
        .setLastCallStartedNanos(4)
    public String toString() {

              new SocketOptions.Builder().addOption("listen_option", "listen_option_value").build(),
    public InternalLogId getLogId() {
    }
              security));
    public ListenableFuture<ServerStats> getStats() {
    SocketAddress remote = new InetSocketAddress("10.0.0.2", 1000);
import io.grpc.InternalChannelz.SocketStats;
    public ListenableFuture<SocketStats> getStats() {
        /*keepAlivesSent=*/ 8,
    @Override
    @Override
      return id;
 * See the License for the specific language governing permissions and
        .setSockets(Collections.<InternalWithLogId>emptyList())
/*
      ret.set(stats);
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.util.concurrent.ListenableFuture;
 * You may obtain a copy of the License at
import java.net.SocketAddress;
      return MoreObjects.toStringHelper(this)
 *
import io.grpc.InternalInstrumented;
    private final InternalLogId id =
        InternalLogId.allocate("channel-or-subchannel", /*details=*/ null);
    }

 *
    @Override
          new SocketStats(
              remote,
          .toString();
      ret.set(
        /*lastLocalStreamCreatedTimeNanos=*/ 2,


    }
          .toString();
        /*messagesReceived=*/ 7,
              /*security=*/ null));


        /*callsFailed=*/ 3,
import com.google.common.util.concurrent.SettableFuture;
        /*remoteFlowControlWindow=*/ 12);
      SettableFuture<SocketStats> ret = SettableFuture.create();
    }
import io.grpc.InternalChannelz.TransportStats;
      return id;
 * Licensed under the Apache License, Version 2.0 (the "License");
    @Override
    private final InternalLogId id = InternalLogId.allocate("listensocket", /*details=*/ null);
    public String toString() {
          .add("logId", getLogId())
    }
      return id;
    public InternalLogId getLogId() {
      SettableFuture<ServerStats> ret = SettableFuture.create();
    SocketAddress listenAddress = new InetSocketAddress("10.0.0.1", 1234);
    @Override
    private final InternalLogId id = InternalLogId.allocate("socket", /*details=*/ null);
  static final class TestServer implements InternalInstrumented<ServerStats> {
  static final class TestChannel implements InternalInstrumented<ChannelStats> {
          .add("logId", getLogId())
      return ret;
        /*localFlowControlWindow=*/ 11,

 * Unless required by applicable law or agreed to in writing, software
    TransportStats transportStats = new TransportStats(
      return MoreObjects.toStringHelper(this)
 * Test class definitions that will be used in the proto utils test as well as
import com.google.common.base.MoreObjects;
  }
              /*remote=*/ null,
    @Override

/**
  static final class TestSocket implements InternalInstrumented<SocketStats> {

        /*streamsFailed=*/ 5,
      ret.set(
      return ret;
        /*lastCallStartedNanos=*/ 4,
  }

      SettableFuture<SocketStats> ret = SettableFuture.create();
    public String toString() {
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Override

    public ListenableFuture<SocketStats> getStats() {
    @Override
import io.grpc.InternalWithLogId;
        = new InternalChannelz.SocketOptions.Builder().build();
    }
 * channelz service test.
      ret.set(serverStats);
    InternalChannelz.SocketOptions socketOptions
        .setState(ConnectivityState.READY)
 * Copyright 2018 The gRPC Authors
        .build();
    private final InternalLogId id = InternalLogId.allocate("server", /*details=*/ null);
 *     http://www.apache.org/licenses/LICENSE-2.0
    ServerStats serverStats = new ServerStats(
    public InternalLogId getLogId() {
 */
import java.net.InetSocketAddress;
    }
        /*streamsSucceeded=*/ 4,
      return MoreObjects.toStringHelper(this)

        .setTarget("sometarget")
              listenAddress,
        /*streamsStarted=*/ 1,
    public InternalLogId getLogId() {
import io.grpc.InternalChannelz.ChannelStats;
 */
        .setCallsSucceeded(2)

  static final class TestListenSocket implements InternalInstrumented<SocketStats> {
        Collections.<InternalInstrumented<SocketStats>>emptyList());

    @Override
        /*lastMessageReceivedTimeNanos=*/ 10,
      return id;
        /*callsSucceeded=*/ 2,
import io.grpc.InternalChannelz.SocketOptions;
import java.util.Collections;
      SettableFuture<ChannelStats> ret = SettableFuture.create();
      return ret;
    public ListenableFuture<ChannelStats> getStats() {

        /*lastRemoteStreamCreatedTimeNanos=*/ 3,
 * you may not use this file except in compliance with the License.
    }
    @Override
import io.grpc.InternalChannelz;
      return ret;
        .setCallsFailed(3)
import io.grpc.InternalLogId;
    }
import io.grpc.ConnectivityState;
          .add("logId", getLogId())
              /*data=*/ null,
        /*callsStarted=*/ 1,

        /*lastMessageSentTimeNanos=*/ 9,
package io.grpc.protobuf.services;
              local,
    Security security = null;
          new SocketStats(

import io.grpc.InternalChannelz.Security;
