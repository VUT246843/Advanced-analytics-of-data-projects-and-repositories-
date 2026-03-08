  @Nullable
      = new ConcurrentHashMap<>();
        return this;
import java.net.SocketAddress;

      }
      public Builder setSndCwnd(int sndCwnd) {
      this.backoff = backoff;
    }
        return this;

  }
        return this;
    return withLogId.getLogId().getId();
@Internal
      public Builder setProbes(int probes) {
    public final int lost;
    public final long numEventsLogged;
      public Builder setLastDataSent(int lastDataSent) {
            Level.FINE,

      private Integer lingerSeconds;
  }
          return this;
  /**
      }
  public static InternalChannelz instance() {
  private final ConcurrentMap<Long, InternalInstrumented<SocketStats>> otherSockets

        this.target = target;
        return this;
      public Builder setRetrans(int retrans) {
    public final long lastRemoteStreamCreatedTimeNanos;
import com.google.common.base.MoreObjects;
        return this;
        return this;
    }
        return this;
     */
      this.sndWscale = sndWscale;
      this.callsFailed = callsFailed;
    return rootChannels.get(id);
      this.advmss = advmss;
        return this;
  public static final class Security {

  public static final class SocketOptions {
      this.end = end;
    @Nullable public final Security security;
    TcpInfo(int state, int caState, int retransmits, int probes, int backoff, int options,
package io.grpc;
  // An InProcessTransport can appear in both otherSockets and perServerSockets simultaneously
  }
      this.rto = rto;
    add(otherSockets, socket);
  }
    public final long localFlowControlWindow;

    remove(servers, server);
      this.lastAckSent = lastAckSent;
    @Nullable
    }
          remoteCert = peerCerts[0];
      this.lastCallStartedNanos = lastCallStartedNanos;
  public InternalInstrumented<ChannelStats> getChannel(long id) {
        this.rtt = rtt;
    public final boolean end;
  public InternalInstrumented<ChannelStats> getRootChannel(long id) {
      }
    }
  public static final class Tls {
      @Override

      // the oneof child_ref field in proto: one of channelRef and channelRef
      this.sockets = sockets;

        return this;
        this.lastCallStartedNanos = lastCallStartedNanos;
            callsSucceeded,
        return this;
      this.listenSockets = checkNotNull(listenSockets);
    public final int advmss;
    public Tls(SSLSession session) {
          "the 'any' object must be of type com.google.protobuf.Any");

          any == null || any.getClass().getName().endsWith("com.google.protobuf.Any"),
        return this;
      this.any = any;
          String description, Severity severity, long timestampNanos,
        long streamsFailed,
    public Security(Tls tls) {
        return this;

  @Nullable
      this.socketOptions = checkNotNull(socketOptions);
    while (iterator.hasNext() && channelList.size() < maxPageSize) {
      private Long numEventsLogged;
      }
        this.creationTimeNanos = creationTimeNanos;
      this.sndSsthresh = sndSsthresh;

      Certificate localCert = null;
        others.put(name, Integer.toString(value));
              channelRef == null || subchannelRef == null,
      }
    assert serverSockets != null;
          this.listenSockets.add(checkNotNull(ss, "null listen socket"));
      }
    public final int retransmits;
  }

        this.subchannelRef = subchannelRef;
       */
  /** Returns a server. */
  private final ConcurrentNavigableMap<Long, InternalInstrumented<ChannelStats>> rootChannels

    @Nullable public final SocketAddress local;
      this.sockets = checkNotNull(sockets);

            state,
      this.lost = lost;
    add(serverSockets, socket);
public final class InternalChannelz {
        return this;

    return new RootChannelList(channelList, !iterator.hasNext());
      }
        checkNotNull(numEventsLogged, "numEventsLogged");
      private int options;
    @Nullable public final Certificate localCert;

  @Nullable
      }
  private final ConcurrentMap<Long, InternalInstrumented<ChannelStats>> subchannels


      }
    private static final long serialVersionUID = -7883772124944661414L;
      this.subchannels = checkNotNull(subchannels);
  }

  /** Returns a channel. */
        this.retransmits = retransmits;
        = new ArrayList<>();
        this.lost = lost;
      }
  }
    public final String cipherSuiteStandardName;
        return this;

  private static <T extends InternalInstrumented<?>> void remove(Map<Long, T> map, T object) {
       */
  public InternalInstrumented<ChannelStats> getSubchannel(long id) {
      }
  /** Returns socket refs for a server. */
        this.rcvWscale = rcvWscale;
        return MoreObjects.toStringHelper(this)
      private int unacked;
    public SocketOptions(
    @Nullable
      this.end = end;
        return this;
    public final boolean end;
    public final long keepAlivesSent;
    /**
              + "neither can have both");
        return Objects.hashCode(description, severity, timestampNanos, channelRef, subchannelRef);
        return this;
      private int lastAckRecv;
    /** Creates an instance. */
      public Builder setChannelTrace(ChannelTrace channelTrace) {

            .toString();
        }
      }

      Certificate[] localCerts = session.getLocalCertificates();
      this.retrans = retrans;
  public static long id(InternalWithLogId withLogId) {
      this.callsStarted = callsStarted;
        return this;
  public void addServerSocket(

    }

      this.keepAlivesSent = keepAlivesSent;
  public InternalInstrumented<ServerStats> getServer(long id) {
        public Builder setDescription(String description) {
      }
      public final String description;
  public void addListenSocket(InternalInstrumented<SocketStats> socket) {
    }
  @VisibleForTesting
      }
          this.description = description;
  }
  }
    public final String name;
        List<InternalWithLogId> subchannels,
      private int probes;



    public final List<InternalInstrumented<ChannelStats>> channels;
        @Nullable SocketAddress remote,
      }

      public Builder setRttvar(int rttvar) {
          checkNotNull(severity, "severity");
    ServerSocketMap serverSockets = perServerSockets.get(serverId);

      return null;
        return this;
        return this;
    public final List<InternalWithLogId> sockets;
        return this;
        return new SocketOptions(timeoutMillis, lingerSeconds, tcpInfo, others);
        long lastCallStartedNanos,

      }

      private List<Event> events = Collections.emptyList();
    }
      this.events = events;
  }

          this.severity = severity;
  public InternalInstrumented<SocketStats> getSocket(long id) {
      }
      private Long creationTimeNanos;
        return this;
  public static final class OtherSecurity {
      public Builder setRetransmits(int retransmits) {
import java.util.concurrent.ConcurrentNavigableMap;
    public final long lastCallStartedNanos;
    /** Creates an instance. */
  }
    public final OtherSecurity other;
            channelTrace,
    private ChannelTrace(long numEventsLogged, long creationTimeNanos, List<Event> events) {
    public final long creationTimeNanos;
  /** Adds a server socket. */
    Iterator<InternalInstrumented<ServerStats>> iterator
  }
    }
      }
        return serverSocket;
      this.sacked = sacked;
    public static final class Builder {
      if (serverSocket != null) {

  public ServerList getServers(long fromId, int maxPageSize) {
    public final int backoff;
        return this;
      /** The value of {@link java.net.Socket#getSoLinger()}.
    public final List<InternalWithLogId> sockets;

      this.servers = checkNotNull(servers);
      public int hashCode() {
      public Builder setLastAckRecv(int lastAckRecv) {
  public static final class ServerList {

    /**
  public void removeRootChannel(InternalInstrumented<ChannelStats> channel) {
    public RootChannelList(List<InternalInstrumented<ChannelStats>> channels, boolean end) {
        this.backoff = backoff;
    }
      = new ConcurrentSkipListMap<>();
      private long callsFailed;
  private InternalInstrumented<SocketStats> getServerSocket(long id) {
    public final long messagesSent;
    public final int lastAckSent;
    public final long lastMessageReceivedTimeNanos;
    public Security(OtherSecurity other) {
    public final int rcvMss;
      }
  public static final class SocketStats {
      private long callsFailed;
        private InternalWithLogId subchannelRef;
      private String target;
  public void addClientSocket(InternalInstrumented<SocketStats> socket) {
      this.other = checkNotNull(other);
      this.pmtu = pmtu;
      private int retransmits;
  private static <T extends InternalInstrumented<?>> void add(Map<Long, T> map, T object) {
      public Builder setRcvSsthresh(int rcvSsthresh) {

    public ServerStats(

      this.tcpInfo = tcpInfo;
    List<InternalWithLogId> socketList = new ArrayList<>(maxPageSize);
        long remoteFlowControlWindow) {

        this.state = state;
        this.description = description;
    }
    List<InternalInstrumented<ChannelStats>> channelList
        return this;

        checkNotNull(creationTimeNanos, "creationTimeNanos");
      private int sndCwnd;
        int sndWscale, int rcvWscale, int rto, int ato, int sndMss, int rcvMss, int unacked,
    public final int sndWscale;


        this.severity = checkNotNull(severity, "severity");

     * Creates an instance.
        return this;
        = new ArrayList<>(maxPageSize);
    public final long messagesReceived;
          "channels can have subchannels only, subchannels can have either sockets OR subchannels, "

  public ServerSocketsList getServerSockets(long serverId, long fromId, int maxPageSize) {
    add(rootChannels, rootChannel);
      public Builder addOption(String name, boolean value) {
        this.state = state;

  }
    public final List<Event> events;
      public ServerStats build() {

      private long lastCallStartedNanos;


      private int rttvar;
      public Builder setAdvmss(int advmss) {
    assert prev != null;
  @Immutable
  }

      this.retransmits = retransmits;
    assert prev.isEmpty();

        int lastDataRecv, int lastAckRecv, int pmtu, int rcvSsthresh, int rtt, int rttvar,
        this.lastAckRecv = lastAckRecv;
        private Long timestampNanos;
    T prev = map.put(object.getLogId().getId(), object);
      public Builder setTcpInfo(TcpInfo tcpInfo) {

        private InternalWithLogId channelRef;
      this.security = security;
import java.util.Iterator;
  }
        }
      this.tls = null;


      public Builder setLastAckSent(int lastAckSent) {
 *
  }
    public final int ato;
        this.events = Collections.unmodifiableList(new ArrayList<>(events));
              && Objects.equal(subchannelRef, that.subchannelRef);
      /** Sets the listen sockets. */
      private final Map<String, String> others = new HashMap<>();
     */
      }

      public Builder setReordering(int reordering) {
  }
      this.numEventsLogged = numEventsLogged;
      private List<InternalWithLogId> sockets = Collections.emptyList();
    List<InternalInstrumented<ServerStats>> serverList
          // The javadoc of getPeerCertificate states that the peer's own certificate is the first
      public Builder setFackets(int fackets) {
      public Builder setCallsFailed(long callsFailed) {
    public final Tls tls;
    public final int sacked;
        this.sockets = Collections.unmodifiableList(checkNotNull(sockets));
      public Builder setSndSsthresh(int sndSsthresh) {
          checkNotNull(timestampNanos, "timestampNanos");
      }
    public final int rttvar;

  public boolean containsServer(InternalLogId serverRef) {
      private int retrans;
        this.rttvar = rttvar;
      private int rcvWscale;
      this.channelTrace = channelTrace;
        return this;
  @Nullable

      }
     * A constructor only for testing.
  /** Adds a root channel. */

    return servers.get(id);
      }
      }
      }
      private long callsSucceeded;
            e);
import java.util.Collections;
    public final List<InternalInstrumented<ServerStats>> servers;
    public static final class Builder {
        ConnectivityState state,
    }
            .add("severity", severity)
      this.lastMessageSentTimeNanos = lastMessageSentTimeNanos;
    public final int sndCwnd;
        return this;
      }
      public ChannelTrace build() {
        // peer cert is not available
 */

    public final int rto;
  private static final class ServerSocketMap
      }
            .add("description", description)
  /** Returns a server list. */

      private ChannelTrace channelTrace;

    public final int retrans;
    @Nullable public final TcpInfo tcpInfo;
      private long callsSucceeded;
 *     http://www.apache.org/licenses/LICENSE-2.0
      public Builder setLastCallStartedNanos(long lastCallStartedNanos) {
      }
        return new TcpInfo(
    public final Object any;
/**
    remove(socketsOfServer, socket);
    ServerSocketMap serverSockets = perServerSockets.get(id(server));

        return this;
    // Can be null if plaintext
      public Builder setState(ConnectivityState state) {
  public static final class ServerStats {
        return this;

    return getServerSocket(id);
      this.other = null;
          return this;
      }
    public final long callsFailed;
      public Builder addOption(String name, int value) {
      public final Severity severity;
        @Nullable Integer timeoutMillis,
      this.creationTimeNanos = creationTimeNanos;
      public Builder setSacked(int sacked) {
      public Builder setNumEventsLogged(long numEventsLogged) {
      }
      this.localFlowControlWindow = localFlowControlWindow;
    }
        return this;
  }
        return this;
  }
    public TransportStats(
            state, caState, retransmits, probes, backoff, options, sndWscale, rcvWscale,

      }
      }

 * See the License for the specific language governing permissions and
   */
        long callsStarted,
      InternalInstrumented<ServerStats> server, InternalInstrumented<SocketStats> socket) {
      this.lastLocalStreamCreatedTimeNanos = lastLocalStreamCreatedTimeNanos;


      this.probes = probes;
        this.numEventsLogged = numEventsLogged;
    @Nullable public final Integer lingerSeconds;

      public Builder setBackoff(int backoff) {
    assert prev == null;
      private TcpInfo tcpInfo;
      this.cipherSuiteStandardName = cipherSuiteStandardName;
      /** Builds a new ChannelTrace instance. */
    private ChannelStats(
    return contains(otherSockets, transportRef);

 *
    }
        this.lastDataRecv = lastDataRecv;
  }
  public void removeSubchannel(InternalInstrumented<ChannelStats> subchannel) {
          @Nullable InternalWithLogId channelRef, @Nullable InternalWithLogId subchannelRef) {
      this.streamsStarted = streamsStarted;
      private long callsStarted;
    return subchannels.get(id);
import java.util.HashMap;
            lastCallStartedNanos,
      public Builder setCallsSucceeded(long callsSucceeded) {
        long messagesReceived,
              && timestampNanos == that.timestampNanos
  public RootChannelList getRootChannels(long fromId, int maxPageSize) {
      this.unacked = unacked;
        this.unacked = unacked;
      public TcpInfo build() {
    /**
 * you may not use this file except in compliance with the License.
  public static final class TransportStats {
        TransportStats data,
    Iterator<InternalInstrumented<SocketStats>> iterator
  }
      InternalInstrumented<SocketStats> serverSocket = perServerSockets.get(id);
        long callsFailed,
        this.rcvMss = rcvMss;


      private int sacked;
    public final long remoteFlowControlWindow;
    /** Creates an instance. */
        return this;
      private int reordering;
      public Builder setCallsStarted(long callsStarted) {
        this.options = options;
      checkNotNull(others);
      this.data = data;
      public Builder setSubchannels(List<InternalWithLogId> subchannels) {
 * distributed under the License is distributed on an "AS IS" BASIS,
        this.callsFailed = callsFailed;
            subchannels,

        log.log(
        long lastRemoteStreamCreatedTimeNanos,
    public final long lastLocalStreamCreatedTimeNanos;
  }
    @Nullable public final SocketAddress remote;

    }
    public final int lastDataRecv;
        return this;
            callsSucceeded,
              && Objects.equal(severity, that.severity)
      }
    public final long callsSucceeded;
      this.callsStarted = callsStarted;
    return contains(subchannels, subchannelRef);
      public Builder setLastCallStartedNanos(long lastCallStartedNanos) {
    public final long lastMessageSentTimeNanos;
        long streamsSucceeded,
      /** Builds an instance. */
      }
      this.callsSucceeded = callsSucceeded;

  public void addSubchannel(InternalInstrumented<ChannelStats> subchannel) {
import javax.net.ssl.SSLSession;
      }
      public String toString() {
      = new ConcurrentSkipListMap<>();
  }
            rto, ato, sndMss, rcvMss, unacked, sacked, lost, retrans, fackets, lastDataSent,

    public final long streamsFailed;
      this.localCert = localCert;
      extends ConcurrentSkipListMap<Long, InternalInstrumented<SocketStats>> {
        checkState(subchannels.isEmpty());
        CT_UNKNOWN, CT_INFO, CT_WARNING, CT_ERROR

    public final List<InternalWithLogId> subchannels;
        private String description;
      this.sndMss = sndMss;
        this.sndCwnd = sndCwnd;
        this.lingerSeconds = lingerSeconds;
      }
  }
    ServerSocketMap prev = perServerSockets.put(id(server), new ServerSocketMap());
        long localFlowControlWindow,
}
            callsStarted,

      private int sndSsthresh;
          return this;
    public final Map<String, String> others;
    public final int options;
      /**

          return this;

        @Nullable ChannelTrace channelTrace,
  }
    public ServerSocketsList(List<InternalWithLogId> sockets, boolean end) {

     */
      this.lastAckRecv = lastAckRecv;
        return this;
    for (ServerSocketMap perServerSockets : perServerSockets.values()) {
              "at least one of channelRef and subchannelRef must be null");
      this.lastDataSent = lastDataSent;
  // A convenience class to avoid deeply nested types.
    ServerSocketMap socketsOfServer = perServerSockets.get(id(server));
    public final boolean end;
        this.advmss = advmss;
    add(subchannels, subchannel);
    public final String target;

      this.soTimeoutMillis = timeoutMillis;
     */
        return this;
    public final int reordering;
        this.rcvSsthresh = rcvSsthresh;
        this.sndMss = sndMss;
      this.state = state;
  @Immutable
      this.remoteCert = remoteCert;
    public final ConnectivityState state;
    assert prev == null;
  }
      /** The value of {@link java.net.Socket#getSoTimeout()}. */
    public final int rcvSsthresh;
      this.messagesSent = messagesSent;
    @Nullable public final Integer soTimeoutMillis;
      public SocketOptions build() {


    return INSTANCE;
      this.lastDataRecv = lastDataRecv;
    public final int pmtu;
      public ChannelStats build() {

  /** Returns a socket. */
    return null;
      this.lastRemoteStreamCreatedTimeNanos = lastRemoteStreamCreatedTimeNanos;
      /** Sets the subchannels. */
      socketList.add(iterator.next());
      this.callsFailed = callsFailed;
      private int fackets;
     * @param name the name.
      public Builder setCreationTimeNanos(long creationTimeNanos) {


      this.rcvSsthresh = rcvSsthresh;
  }
    }


    remove(otherSockets, socket);
      } catch (SSLPeerUnverifiedException e) {
        Certificate[] peerCerts = session.getPeerCertificates();
      this.target = target;
      this.cipherSuiteStandardName = cipherSuiteName;
    }

    public final long streamsSucceeded;
    public static final class Builder {
      return clientSocket;
import java.security.cert.Certificate;
        long lastCallStartedNanos,
    add(otherSockets, socket);

            .add("subchannelRef", subchannelRef)
  }
    @Nullable
  }
  /** Removes a server. */

  }
      this.others = Collections.unmodifiableMap(new HashMap<>(others));
      this.end = end;
      private Event(
      }
      this.sndCwnd = sndCwnd;
        this.retrans = retrans;
        }



            .add("timestampNanos", timestampNanos)
       */


      private int state;
  @Immutable
      checkState(
import java.util.Map;
  @Immutable
     */
      private int lastAckSent;
        public Builder setChannelRef(InternalWithLogId channelRef) {
      private int backoff;
    }

  private final ConcurrentMap<Long, ServerSocketMap> perServerSockets
          return Objects.equal(description, that.description)
      private int caState;
      }
    /** Creates an instance. */
      private int rcvSsthresh;

  @Immutable
        this.callsFailed = callsFailed;
      this.streamsSucceeded = streamsSucceeded;
  public static final class ServerSocketsList {
        this.callsStarted = callsStarted;
      checkState(
        SocketOptions socketOptions,
        }
        this.fackets = fackets;
        this.channelTrace = channelTrace;
        int sndSsthresh, int sndCwnd, int advmss, int reordering) {
        this.pmtu = pmtu;
      this.lingerSeconds = lingerSeconds;
      this.tls = checkNotNull(tls);
      public Builder setUnacked(int unacked) {
      /**
    public final int unacked;

        this.reordering = reordering;
  private static final InternalChannelz INSTANCE = new InternalChannelz();
            listenSockets);
 * Licensed under the Apache License, Version 2.0 (the "License");
      public Builder setAto(int ato) {
import java.util.concurrent.ConcurrentHashMap;
  public boolean containsClientSocket(InternalLogId transportRef) {
      this.remoteCert = remoteCert;
       * Builds an instance.
      }
        this.sacked = sacked;
import com.google.common.annotations.VisibleForTesting;
        if (peerCerts != null) {
  }
      this.lastCallStartedNanos = lastCallStartedNanos;
      public Builder setOptions(int options) {
        }

  }
      public Builder setSockets(List<InternalWithLogId> sockets) {
        return this;
        Map<String, String> others) {
    public final List<InternalInstrumented<SocketStats>> listenSockets;
        this.tcpInfo = tcpInfo;
        Security security) {
    }
     * Creates an instance.
  }
          this.timestampNanos = timestampNanos;
  private final ConcurrentNavigableMap<Long, InternalInstrumented<ServerStats>> servers
              && Objects.equal(channelRef, that.channelRef)
  public static final class ChannelTrace {
    public final long callsStarted;
      private int lost;
      this.streamsFailed = streamsFailed;
      this.reordering = reordering;
      @Nullable public final InternalWithLogId channelRef;
    remove(otherSockets, socket);
    InternalInstrumented<SocketStats> clientSocket = otherSockets.get(id);
        String target,
      }
        }
import java.util.ArrayList;
import javax.net.ssl.SSLPeerUnverifiedException;
import java.util.concurrent.ConcurrentMap;
      public Builder setSndWscale(int sndWscale) {
        public Builder setTimestampNanos(long timestampNanos) {
      private int pmtu;
     * @param any a com.google.protobuf.Any object

    @Nullable public final ChannelTrace channelTrace;
      }
    @Immutable
    // TODO(zpencer): report socket flags and other info
  }
        return this;
    }
      private long callsStarted;
        this.callsStarted = callsStarted;
        return new ChannelTrace(numEventsLogged, creationTimeNanos, events);
        return this;
    }
          return this;
      public Builder setSocketOptionLingerSeconds(Integer lingerSeconds) {

        return this;
    }
      this.rttvar = rttvar;
        int sacked, int lost, int retrans, int fackets, int lastDataSent, int lastAckSent,
  }
  public boolean containsSubchannel(InternalLogId subchannelRef) {
      public Builder setState(int state) {
        this.timeoutMillis = timeoutMillis;
    public OtherSecurity(String name, @Nullable Object any) {
import javax.annotation.Nullable;
        }
 * Unless required by applicable law or agreed to in writing, software
        this.probes = probes;
  @VisibleForTesting
  }
       * Builds an instance.
    public final SocketOptions socketOptions;
      = new ConcurrentHashMap<>();

      public Builder setCallsStarted(long callsStarted) {
        this.callsSucceeded = callsSucceeded;
    public static final class Event {
      }

  }
       * Note: SO_LINGER is typically expressed in seconds.
      private Integer timeoutMillis;

      this.localCert = localCert;
      private int ato;
    public SocketStats(
      }
      try {

import java.util.logging.Logger;
        public Builder setSeverity(Severity severity) {
      this.local = checkNotNull(local, "local socket");
        checkState(sockets.isEmpty());
        return new ServerStats(
      this.callsSucceeded = callsSucceeded;
      public Builder addOption(String name, String value) {
import static com.google.common.base.Preconditions.checkNotNull;
          this.subchannelRef = subchannelRef;
  }
    if (serverSockets == null) {

    assert socketsOfServer != null;
      public Builder addListenSockets(List<InternalInstrumented<SocketStats>> listenSockets) {
        return this;
      public Builder setCallsFailed(long callsFailed) {
      private int sndWscale;
            target,
    return new ServerSocketsList(socketList, !iterator.hasNext());
import java.util.logging.Level;
  public void removeClientSocket(InternalInstrumented<SocketStats> socket) {
      this.caState = caState;
        @Nullable SocketAddress local,

import com.google.common.base.Objects;
        checkNotNull(listenSockets, "listenSockets");
      private int advmss;
 */
      }
          Event that = (Event) o;
      this.state = state;
      public final long timestampNanos;
        return this;
        return false;
        this.caState = caState;
  public static final class TcpInfo {
        for (InternalInstrumented<SocketStats> ss : listenSockets) {
        others.put(name, Boolean.toString(value));
          checkState(
            String.format("Peer cert not available for peerHost=%s", session.getPeerHost()),
        long lastMessageReceivedTimeNanos,
   * A data class to represent a channel's stats.
      public enum Severity {
      public Builder setRcvMss(int rcvMss) {
      @Nullable public final InternalWithLogId subchannelRef;
        = rootChannels.tailMap(fromId).values().iterator();
        if (o instanceof Event) {

        return new ChannelStats(
            lastAckSent, lastDataRecv, lastAckRecv, pmtu, rcvSsthresh, rtt, rttvar, sndSsthresh,
     * Creates an instance.
    public final int fackets;
          return new Event(description, severity, timestampNanos, channelRef, subchannelRef);
  /**
    return map.containsKey(id.getId());
  public void removeServer(InternalInstrumented<ServerStats> server) {
  /** Adds a socket. */
        long callsSucceeded,
        public Event build() {
 * This is an internal API. Do NOT use.
      }
      this.remoteFlowControlWindow = remoteFlowControlWindow;
        List<InternalInstrumented<SocketStats>> listenSockets) {
      public Builder setSocketOptionTimeoutMillis(Integer timeoutMillis) {
      if (localCerts != null) {
        this.timestampNanos = timestampNanos;
      }
  }
    Iterator<InternalInstrumented<ChannelStats>> iterator

  private static <T extends InternalInstrumented<?>> boolean contains(
        @Nullable TcpInfo tcpInfo,
  public void addRootChannel(InternalInstrumented<ChannelStats> rootChannel) {
            sockets);
        long messagesSent,
        long keepAlivesSent,
    }

    ServerSocketMap prev = perServerSockets.remove(id(server));
            .add("channelRef", channelRef)
    remove(subchannels, subchannel);
        return this;


  public void removeServerSocket(
    @Nullable public final TransportStats data;
    }
 * You may obtain a copy of the License at
        = servers.tailMap(fromId).values().iterator();
      public static final class Builder {
  }
        return this;
 * limitations under the License.
      }
            callsStarted,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }
    public final int probes;

    if (clientSocket != null) {
      }
        this.sndSsthresh = sndSsthresh;

  public static final class ChannelStats {

    public static final class Builder {
  @VisibleForTesting
    public final long callsStarted;
      @Override
      = new ConcurrentHashMap<>();
      }
  /** Returns a subchannel. */
      public Builder setEvents(List<Event> events) {
    // In netty, the value of a channel option may be null.
      this.name = checkNotNull(name);
        long callsSucceeded,
  }
      }
        this.lastCallStartedNanos = lastCallStartedNanos;
        return this;
  }

 *

/*
  private static final Logger log = Logger.getLogger(InternalChannelz.class.getName());
      private ConnectivityState state;
        = serverSockets.tailMap(fromId).values().iterator();

      public Builder setSndMss(int sndMss) {

  public void removeListenSocket(InternalInstrumented<SocketStats> socket) {
      private int rto;
            callsFailed,
    /** Creates an instance. */
    public final int sndMss;
        long lastMessageSentTimeNanos,
          checkNotNull(description, "description");
      }

      private int lastDataRecv;
        others.put(name, checkNotNull(value));
      private int rcvMss;
    return contains(servers, serverRef);
        return this;
    public final int state;
      this.messagesReceived = messagesReceived;
        this.subchannels = Collections.unmodifiableList(checkNotNull(subchannels));
        return this;
      this.fackets = fackets;

            callsFailed,
      }
        long callsFailed,
        return this;
  public InternalChannelz() {
      this.ato = ato;
      public boolean equals(Object o) {
  public void addServer(InternalInstrumented<ServerStats> server) {
 * Copyright 2018 The gRPC Authors

            sndCwnd, advmss, reordering);
        return this;
    /**
  @VisibleForTesting
    return rootChannels.get(id);
        return this;
   * A data class to represent transport stats.
    remove(rootChannels, channel);
      public Builder setRto(int rto) {
import javax.annotation.concurrent.Immutable;

        long callsStarted,
      public Builder setRcvWscale(int rcvWscale) {
          this.channelRef = channelRef;
  }
    assert prev != null;
      public Builder setCaState(int caState) {
      }

      /** Sets the sockets. */
        private Severity severity;
        localCert = localCerts[0];
    public ServerList(List<InternalInstrumented<ServerStats>> servers, boolean end) {
        long lastLocalStreamCreatedTimeNanos,

      public Builder setLost(int lost) {
      private int sndMss;



      public Builder setRtt(int rtt) {
  @Nullable
    public final int lastAckRecv;
    public Tls(String cipherSuiteName, Certificate localCert, Certificate remoteCert) {
   */
        this.lastDataSent = lastDataSent;
  }

      serverList.add(iterator.next());
        }
      this.channels = checkNotNull(channels);
            lastCallStartedNanos,
      }
    while (socketList.size() < maxPageSize && iterator.hasNext()) {
      Map<Long, T> map, InternalLogId id) {
      this.rtt = rtt;

        this.rto = rto;
    public final long streamsStarted;
      Certificate remoteCert = null;

  public static final class RootChannelList {
        this.sndWscale = sndWscale;
    /**
    public final int caState;
    }
import java.util.List;
  /** Adds a subchannel. */
        return this;
      channelList.add(iterator.next());
      }
     * Creates an instance.
    public static final class Builder {
import static com.google.common.base.Preconditions.checkState;
      }
    return new ServerList(serverList, !iterator.hasNext());
      }
        this.ato = ato;

      this.rcvWscale = rcvWscale;
    T prev = map.remove(id(object));
        List<InternalWithLogId> sockets) {
        this.callsSucceeded = callsSucceeded;
      this.rcvMss = rcvMss;

        }
    public final int rcvWscale;

    public final long lastCallStartedNanos;
          subchannels.isEmpty() || sockets.isEmpty(),

    }
      private int lastDataSent;
        @Nullable Integer lingerSeconds,
  /** Returns a {@link RootChannelList}. */
    public final long callsSucceeded;
      this.remote = remote;
      public Builder setCallsSucceeded(long callsSucceeded) {
        public Builder setSubchannelRef(InternalWithLogId subchannelRef) {
      }

        /** Builds a new Event instance. */
     * Creates an instance.
      this.lastMessageReceivedTimeNanos = lastMessageReceivedTimeNanos;



        return this;
      private int rtt;
    }
      }

        return this;
    public final int sndSsthresh;
import java.util.concurrent.ConcurrentSkipListMap;
    public final long callsFailed;
      }
    public final int lastDataSent;
      @Override
      this.options = options;
        return this;
    public final int rtt;
      public Builder setTarget(String target) {
      private long lastCallStartedNanos;

      public List<InternalInstrumented<SocketStats>> listenSockets = new ArrayList<>();
    while (iterator.hasNext() && serverList.size() < maxPageSize) {
      String cipherSuiteStandardName = session.getCipherSuite();
  /** Removes a server socket. */
    /**
      }
      }
      InternalInstrumented<ServerStats> server, InternalInstrumented<SocketStats> socket) {

      public Builder setPmtu(int pmtu) {


     */
      public Builder setLastDataRecv(int lastDataRecv) {
        this.channelRef = channelRef;
    add(servers, server);
        this.lastAckSent = lastAckSent;
          // element of the list.
    }
      private List<InternalWithLogId> subchannels = Collections.emptyList();
      }
    @Nullable public final Certificate remoteCert;
      }
        long streamsStarted,
      }
  /** Adds a server. */
  /** Unwraps a {@link InternalLogId} to return a {@code long}. */
