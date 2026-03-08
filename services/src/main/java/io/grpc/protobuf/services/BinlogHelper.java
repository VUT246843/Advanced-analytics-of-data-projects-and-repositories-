                /*peerAddress=*/ null);
    this.writer = writer;
        }
      @Override
            writer.logRpcMessage(
  private static final Set<String> NEVER_INCLUDED_METADATA = new HashSet<>(
    private TimeProvider timeProvider;
      GrpcLogEntry.Builder entryBuilder = newTimestampedBuilder()
          if (methodOrSvc.equals("*")) {
      }
  interface Factory {
        String[] parts = logConfig.split(";", 2);
    /**
                GrpcLogEntry.Logger.LOGGER_CLIENT,
                Level.INFO,
    @VisibleForTesting
      if (marshaller != BYTEARRAY_MARSHALLER) {
      Collections.singletonList(
import java.net.SocketAddress;
      io.grpc.binarylog.v1.Trailer.Builder trailerBuilder
    static String checkDigits(String s) {
        TimeProvider timeProvider,
          public void cancel(String message, Throwable cause) {
    if (maxMessageBytes > 0) {
        trailerBuilder.setStatusDetails(ByteString.copyFrom(statusDetailBytes));
                callId);
                  public void onClose(Status status, Metadata trailers) {
  private static Deadline min(@Nullable Deadline deadline0, @Nullable Deadline deadline1) {
                "Duplicate entry, this is fatal: " + configuration);
    FactoryImpl(BinaryLogSink sink, String configurationString) {
                headers,
                        method.getResponseMarshaller(),
        entryBuilder.setPeer(socketToProto(peerAddress));
          maxMsgBytes = optionalInt(parts[1].substring(1));
     */
          // An expression originally wrapped in curly braces; like {m:256,h:256}, {m:256}, {h:256}
          public void close(Status status, Metadata trailers) {
     */
      builder.setIpPort(((InetSocketAddress) address).getPort());
    /**
            super.onCancel();
                new SimpleForwardingClientCallListener<RespT>(responseListener) {
      sink.write(entryBuilder.build());
                callId,
        @Nullable SocketAddress peerAddress);
          "in grpc-java method names should not have a leading '/'. However this class will "
import java.util.concurrent.atomic.AtomicLong;
     */
        throw new IllegalArgumentException("Illegal log config pattern");
  // to set them. This key is a special well known key that set from the application layer, but
          int leftCurly = configuration.indexOf('{');
    Address.Builder builder = Address.newBuilder();

        logger.log(Level.SEVERE, "unknown type of InetSocketAddress: {}", address);
          = io.grpc.binarylog.v1.Trailer.newBuilder()
      this.perServiceLogs = Collections.unmodifiableMap(perServiceLogs);
    long currentTimeNanos();
          .setCallId(callId);
                "Duplicate entry, this is fatal: " + configuration);
        }
        // not all transports have the concept of authority
 *
              .setType(EventType.EVENT_TYPE_CLIENT_HALF_CLOSE)
      this.maxHeaderBytes = maxHeaderBytes;

        return new SimpleForwardingServerCallListener<ReqT>(next.startCall(wCall, headers)) {
import java.util.HashMap;
        if (parts.length == 2) {
      if (statusDetailBytes != null) {
            if (rightCurly != configuration.length() - 1) {
        final String authority = next.authority();
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
                globalLog == null,
        SocketAddress peer = getPeerSocket(call.getAttributes());
     *
          // force included keys do not count towards the size limit
        // null on client side
        long callId) {
      if (serviceLog != null) {
        int maxHeaderBytes,
        EventType eventType,
          .setLogger(logger)
    @Override
        entryBuilder.setPeer(socketToProto(peerAddress));
          "peerSocket can only be specified for client");
          .setPayloadTruncated(pair.truncated)
    boolean truncated;
          .setCallId(callId);
          maxMsgBytes = optionalInt(parts[0].substring(1));
import com.google.common.base.Preconditions;
                        seq.getAndIncrement(),
          peerAddress == null || logger == GrpcLogEntry.Logger.LOGGER_SERVER,
    public BinlogHelper getLog(String fullMethodName) {
                  public void onMessage(RespT message) {

      InetAddress inetAddress = ((InetSocketAddress) address).getAddress();
                        GrpcLogEntry.Logger.LOGGER_CLIENT,
                seq.getAndIncrement(),
        String methodName,
                GrpcLogEntry.Logger.LOGGER_SERVER,
                headers,
    void logClientHeader(
  }
  static Address socketToProto(SocketAddress address) {
        String key = new String(serialized[i], StandardCharsets.UTF_8);
      Preconditions.checkArgument(
  }
            peer);
                GrpcLogEntry.Logger.LOGGER_SERVER,
    };
          throw new IllegalArgumentException("Illegal log config pattern");
      } else {
      Preconditions.checkArgument(
        T message,
     */
import javax.annotation.concurrent.ThreadSafe;

      if (peerAddress != null) {
          "grpc-trace-bin"));
 * you may not use this file except in compliance with the License.
                        seq.getAndIncrement(),
     * Returns the number bytes of the message this writer will log, according to configuration.
              .setType(EventType.EVENT_TYPE_CANCEL)
          @Override
            new SinkWriterImpl(
          public void sendMessage(ReqT message) {
          @Override
          Metadata.BINARY_BYTE_MARSHALLER);
import com.google.common.annotations.VisibleForTesting;
      @Override

          }
 * Unless required by applicable law or agreed to in writing, software
      if (blacklistedMethods.contains(fullMethodName)) {
    abstract void logTrailer(

          .setMetadata(pair.proto)
          } else {
        final Deadline deadline = min(callOptions.getDeadline(), Context.current().getDeadline());
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
import java.util.logging.Level;
                seq.getAndIncrement(),
    return new ClientInterceptor() {
            writer.logRpcMessage(

          .setAddress(address.toString());
    int getMaxMessageBytes() {

          .setSequenceIdWithinCall(seq)
        writer.logClientHeader(
        BinaryLogSink sink,
          newTimestampedBuilder()
    }
                  .setMetadata(pair.proto))
import com.google.protobuf.Duration;
    }
          public void onCancel() {
          public void sendMessage(RespT message) {
import static com.google.common.base.Preconditions.checkArgument;
      }
import java.net.InetAddress;
                        seq.getAndIncrement(),
                !perMethodLogs.containsKey(blacklistedMethod),
    abstract void logClientHeader(
            logger.log(Level.INFO, "Global binlog: {0}", binlogOptionStr);
                        callId);
  static MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> createMetadataProto(
  static final class SinkWriterImpl extends SinkWriter {
    void logTrailer(
          .setLogger(logger)
        .newBuilder()
      }
                status,
          curBytes = bytesAfterAdd;
  // Normally 'grpc-' metadata keys are set from within gRPC, and applications are not allowed
     */
    if (serialized != null) {
      }
                  }

            // parse config for "*"
          final ServerCall<ReqT, RespT> call,
 * limitations under the License.
     * as determined by the binary logging configuration.

    @Nullable
          }
      }
            String blacklistedMethod = methodOrSvc.substring(1);
import io.grpc.ServerInterceptor;
            writer.logCancel(
    /** Parses the optional int of the form "" (max int) or ":123" (123). */
      this.proto = proto;

 * distributed under the License is distributed on an "AS IS" BASIS,


      return s;
      }
            throw new IllegalArgumentException("Illegal log config pattern: " + configuration);
    };
      }
      }
    return builder.build();
        int maxMessageBytes) {
              .setSequenceIdWithinCall(seq)
      } else if (inetAddress instanceof Inet6Address) {
        };
        ServerCall<ReqT, RespT> wCall = new SimpleForwardingServerCall<ReqT, RespT>(call) {
import java.nio.charset.StandardCharsets;
                !blacklistedMethods.contains(methodOrSvc),
            super.sendMessage(message);
        } else {
            methodOrSvc = configuration.substring(0, leftCurly);
                seq.getAndIncrement(),

        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        // not all transports have the concept of authority
      Collections.singletonList(
    @Override

          = createMetadataProto(metadata, maxHeaderBytes);

          public void sendHeaders(Metadata headers) {
      }

        Marshaller<T> marshaller,
    }
            timeout,
          }
          .setType(EventType.EVENT_TYPE_SERVER_HEADER)
            writer.logServerHeader(
      Preconditions.checkArgument(
                };
        EventType eventType,
                        trailers,
            writer.logTrailer(
        clientHeaderBuilder.setAuthority(authority);
                    super.onMessage(message);
          ServerCallHandler<ReqT, RespT> next) {

     * <p>If the {@code logConfig} is null, the returned binlog will have a limit of
        final int maxHeaderBytes;
          maxHeaderBytes = optionalInt(parts[0].substring(1));


          }
 *
    // This code is tightly coupled with Metadata's implementation
      BinlogHelper serviceLog = perServiceLogs.get(
        Metadata metadata,
    private final int maxHeaderBytes;
          .setLogger(logger)
    return deadline0.minimum(deadline1);
                !blacklistedMethods.contains(blacklistedMethod),
import java.util.Collections;
    @Override
     */
            writer.logClientHeader(
          }
        long seq,
          @Override
     */
      Preconditions.checkArgument(methodName != null, "methodName can not be null");
        long seq,
                GrpcLogEntry.Logger.LOGGER_CLIENT,
      GrpcLogEntry.Builder entryBuilder = newTimestampedBuilder()
    abstract void logServerHeader(
import com.google.protobuf.util.Timestamps;
     * Accepts a string in the format specified by the binary log spec.
          }
      byte[] message, int maxMessageBytes) {
        return new BinlogHelper(
     * Logs the cancellation.
     */
        long callId,
        GrpcLogEntry.Logger logger,

    }
            super.sendHeaders(headers);
      }
          .setLogger(logger)
        throw new IllegalStateException("Expected the BinaryLog's ByteArrayMarshaller");
        Status status,
                : Durations.fromNanos(deadline.timeRemaining(TimeUnit.NANOSECONDS));
      boolean trailersOnlyResponse = true;
                !perMethodLogs.containsKey(methodOrSvc),
          String binlogOptionStr;
                        status,
          }
          .setStatusCode(status.getCode().value())
  interface TimeProvider {

        entryBuilder.setPeer(socketToProto(peerAddress));
 * A binary log class that is configured for a specific {@link MethodDescriptor}.
      this.timeProvider = timeProvider;
          "grpc-status-details-bin",
        Marshaller<T> marshaller,
        metaBuilder.addEntry(
        };
                "Duplicate entry, this method was blacklisted: " + configuration);
    boolean truncated = false;
    private final Map<String, BinlogHelper> perServiceLogs;
        String methodName,
                call.getMethodDescriptor().getResponseMarshaller(),
 * You may obtain a copy of the License at

      if (peerAddress != null) {
    };
        }
        long callId,
    }
    GrpcLogEntry.Builder newTimestampedBuilder() {
    static int optionalInt(String s) {
            MetadataEntry.newBuilder().setKey(key).setValue(ByteString.copyFrom(value)));
      MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> pair

    @Override
    }
        // compute remaining time here.
          @Override
        long seq,
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    }
                message,
      public long currentTimeNanos() {
        byte[] value = serialized[i + 1];
     * Logs the client header. This method logs the appropriate number of bytes

    private final BinaryLogSink sink;
          @Override
        // null on server
                seq.getAndIncrement(),
          peerAddress == null || logger == GrpcLogEntry.Logger.LOGGER_CLIENT,
                        ? getPeerSocket(getAttributes()) : null;
                methodName,
      BinlogHelper methodLog = perMethodLogs.get(fullMethodName);
        @Nullable String authority,
     * as determined by the binary logging configuration.
            new SinkWriterImpl(
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
            writer.logCancel(
      }
            writer.logHalfClose(
     * Logs the server trailer. This method logs the appropriate number of bytes
    abstract void logHalfClose(long seq, GrpcLogEntry.Logger logger, long callId);
      if (methodLog != null) {
  @VisibleForTesting
      int desiredBytes = Math.min(maxMessageBytes, message.length);
      if (statusDescription != null) {
                  }
                seq.getAndIncrement(),
    return streamAttributes.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
              .setLogger(logger)
            super.start(wListener, headers);
        .setLength(message.length);
    if (deadline1 == null) {
              io.grpc.binarylog.v1.ServerHeader.newBuilder()


          }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        Metadata metadata,
      @Override
import java.util.Set;
      }
        @Nullable SocketAddress peerAddress);
        long callId,
import static com.google.common.base.Preconditions.checkState;
          // grpc-status-details-bin is already logged in a field of the binlog proto
            }
                        GrpcLogEntry.Logger.LOGGER_CLIENT,
        // null on server, can be non null on client if this is a trailer-only response
      sink.write(entryBuilder.build());
        final String methodName = method.getFullMethodName();
        final AtomicLong seq = new AtomicLong(1);
          Metadata headers,
  BinlogHelper(SinkWriter writer) {
      MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> pair
        builder.setAddress(address.toString());
     *
    BinlogHelper getLog(String fullMethodName);

import java.util.concurrent.TimeUnit;
          }
    io.grpc.binarylog.v1.Metadata.Builder metaBuilder = io.grpc.binarylog.v1.Metadata.newBuilder();
                seq.getAndIncrement(),
            perMethodLogs.put(methodOrSvc, createBinaryLog(sink, binlogOptionStr));
            authority,
                "Duplicate entry, this is fatal: " + configuration);
            binlogOptionStr = configuration.substring(leftCurly + 1, configuration.length() - 1);
            super.halfClose();
     * Returns a binlog with the correct header and message limits or {@code null} if the input
                        headers,
     * logging configuration.
    /**
    static boolean isServiceGlob(String input) {
    checkArgument(maxHeaderBytes >= 0, "maxHeaderBytes must be non negative");
        final AtomicLong seq = new AtomicLong(1);
            // parse config for a method, e.g. "-service/method"
                callId);
      return Integer.parseInt(s);
      try {
          }
          final MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
            seq.getAndIncrement(),
      for (int i = 0; i < serialized.length; i += 2) {
          .setSequenceIdWithinCall(seq)
                sink, TimeProvider.SYSTEM_TIME_PROVIDER, Integer.MAX_VALUE, Integer.MAX_VALUE));
      Metadata.Key.of(
          .setSequenceIdWithinCall(seq)
    }
    }
          .setMetadata(pair.proto);
    void logHalfClose(long seq, GrpcLogEntry.Logger logger, long callId) {
          @Override
            super.cancel(message, cause);
          maxMsgBytes = 0;
      }
import io.grpc.binarylog.v1.Address;

import io.grpc.ServerCallHandler;
  final SinkWriter writer;
                GrpcLogEntry.Logger.LOGGER_CLIENT,
        }

      }
  }
      if (authority != null) {
      return deadline1;
    }
                timeout,
        Metadata metadata,
import io.grpc.Context;
        }
     * Logs the server header. This method logs the appropriate number of bytes
          }


 * See the License for the specific language governing permissions and
              continue;
import java.util.logging.Logger;
          = createMetadataProto(metadata, maxHeaderBytes);
    }
    @Override
        };
        int bytesAfterAdd = curBytes + key.length() + value.length;
import com.google.protobuf.ByteString;

            }

        long seq,
import java.net.Inet6Address;
            checkState(
     */
          } else {
              .build());

        trailerBuilder.setStatusMessage(statusDescription);
    static BinlogHelper createBinaryLog(BinaryLogSink sink, @Nullable String logConfig) {
          }
                authority,
        return new BinlogHelper(
              .setSequenceIdWithinCall(seq)
      }
                method.getRequestMarshaller(),
          }
      return maxHeaderBytes;
        if (!forceInclude) {

                  @Override
        if (NEVER_INCLUDED_METADATA.contains(key)) {

        long callId);
import java.net.InetSocketAddress;
                  @Override
      }
        if (c < '0' || '9' < c) {
import io.grpc.Channel;
    checkNotNull(address, "address");

 *     http://www.apache.org/licenses/LICENSE-2.0
          throw new IllegalArgumentException("Illegal log config pattern");
                /*peerAddress=*/ null);
      this.blacklistedMethods = Collections.unmodifiableSet(blacklistedMethods);
      if (s.isEmpty()) {
    }
                new Object[] {service, binlogOptionStr});
        Deadline deadline = Context.current().getDeadline();
                callId);

                    writer.logTrailer(
  static MaybeTruncated<Message.Builder> createMessageProto(
            super.onMessage(message);
    @Override
                callId);
          if (methodOrSvc.isEmpty()) {
        GrpcLogEntry.Logger logger,
        boolean forceInclude = ALWAYS_INCLUDED_METADATA.contains(key);
          .setPayloadTruncated(pair.truncated)
import java.util.HashSet;
                    trailersOnlyResponse = false;
            throw new IllegalArgumentException("Illegal log config pattern");
          MethodDescriptor.extractFullServiceName(fullMethodName));
        long seq,
            checkState(
            checkState(
      this.perMethodLogs = Collections.unmodifiableMap(perMethodLogs);
      io.grpc.binarylog.v1.ClientHeader.Builder clientHeaderBuilder
            checkState(
      sink.write(
            headers,
      Map<String, BinlogHelper> perServiceLogs = new HashMap<>();
          } else if (isServiceGlob(methodOrSvc)) {
                Level.INFO,
     * Returns the number bytes of the header this writer will log, according to configuration.
          public void onHalfClose() {
      if (timeout != null) {

      this.maxMessageBytes = maxMessageBytes;
import io.grpc.InternalMetadata;

        String methodName = call.getMethodDescriptor().getFullMethodName();
          String methodOrSvc;
      return globalLog;

            perServiceLogs.put(service, createBinaryLog(sink, binlogOptionStr));
        // null on server, can be non null on client if this is a trailer-only response
        long callId,
    byte[][] serialized = InternalMetadata.serialize(metadata);
      long epochNanos = timeProvider.currentTimeNanos();

          // '*' for global, 'service/*' for service glob, or 'service/method' for fully qualified
/**
            super.sendMessage(message);
          @Override

import io.grpc.binarylog.v1.GrpcLogEntry;
                "Method binlog: method={0} config={1}",
          .setType(eventType)
                  public void onHeaders(Metadata headers) {
  @VisibleForTesting
        GrpcLogEntry.Logger logger,
        builder.setType(Address.Type.TYPE_IPV6)
                        EventType.EVENT_TYPE_SERVER_MESSAGE,
 * Licensed under the Apache License, Version 2.0 (the "License");
                    writer.logServerHeader(
import io.grpc.MethodDescriptor.Marshaller;
          peerAddress == null || logger == GrpcLogEntry.Logger.LOGGER_CLIENT,
      byte[] statusDetailBytes = metadata.get(STATUS_DETAILS_KEY);
      return deadline0;
      GrpcLogEntry.Builder entryBuilder = newTimestampedBuilder()
            super.close(status, trailers);
    void logServerHeader(
      Metadata metadata, int maxHeaderBytes) {
            methodOrSvc = configuration;
      if (inetAddress instanceof Inet4Address) {

      MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> pair
          public void halfClose() {
    @VisibleForTesting
                        callId,
import io.grpc.CallOptions;
      Set<String> blacklistedMethods = new HashSet<>();
/*
        @Nullable Duration timeout,
      }
    }
    Message.Builder msgBuilder = Message
  }
      BinlogHelper globalLog = null;
  @VisibleForTesting
          "peerSocket can only be specified for client");
                GrpcLogEntry.Logger.LOGGER_SERVER,
        GrpcLogEntry.Logger logger,
    /**
                  }
                call.getMethodDescriptor().getRequestMarshaller(),
      if (configurationString != null && configurationString.length() > 0) {
        builder.setType(Address.Type.TYPE_IPV4)
      sink.write(
        @Nullable SocketAddress peerAddress) {
    checkArgument(maxMessageBytes >= 0, "maxMessageBytes must be non negative");
        char c = s.charAt(i);
        Status status,
                sink, TimeProvider.SYSTEM_TIME_PROVIDER, maxHeaderBytes, maxMsgBytes));

          .setPayloadTruncated(pair.truncated)
                callId,
      Map<String, BinlogHelper> perMethodLogs = new HashMap<>();
  public ServerInterceptor getServerInterceptor(final long callId) {
          .setType(EventType.EVENT_TYPE_CLIENT_HEADER)
      for (int i = 0; i < s.length(); i++) {
            methodName,
                GrpcLogEntry.Logger.LOGGER_SERVER,
        long callId,
  @VisibleForTesting
import io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener;
import io.grpc.ClientInterceptor;
  }
      sink.write(entryBuilder.build());
        // The timeout should reflect the time remaining when the call is started, so do not
import io.grpc.ClientCall;
import java.util.Map;
                  @Override
              .setCallId(callId)
        GrpcLogEntry.Logger logger,
 */
      GrpcLogEntry.Builder entryBuilder = newTimestampedBuilder()
        // null on server

          !methodName.startsWith("/"),
              throw new IllegalArgumentException("Illegal log config pattern: " + configuration);
        GrpcLogEntry.Logger logger,

          STATUS_DETAILS_KEY.name()));
        @Nullable SocketAddress peerAddress);
                        message,
                callId,
          @Override
    abstract int getMaxMessageBytes();

        return serviceLog;
                    SocketAddress peer = trailersOnlyResponse
     * <p>{@code {h(:\d+)?}, {m(:\d+)?}, {h(:\d+)?,m(:\d+)?}}
            GrpcLogEntry.Logger.LOGGER_SERVER,
      sink.write(entryBuilder.build());
     * Logs the message message. The number of bytes logged is determined by the binary
      return input.endsWith("/*");
            : Durations.fromNanos(deadline.timeRemaining(TimeUnit.NANOSECONDS));
     * Accepts a full method name and returns the log that should be used.
  static final class MaybeTruncated<T> {
                    writer.logRpcMessage(
import io.grpc.MethodDescriptor;
    return new MaybeTruncated<>(metaBuilder, truncated);
            logger.log(
          if (!(parts[0].startsWith("h") && parts[1].startsWith("m"))) {
          }

      builder.setType(Address.Type.TYPE_UNKNOWN).setAddress(address.toString());
            writer.logHalfClose(
        GrpcLogEntry.Logger logger,
  abstract static class SinkWriter {
          newTimestampedBuilder()
                /*peerAddress=*/ null);
    }
                seq.getAndIncrement(),
    TimeProvider SYSTEM_TIME_PROVIDER = new TimeProvider() {
            // parse config for a service, e.g. "service/*"
                message,
                "Duplicate entry, this is fatal: " + configuration);
      builder.setType(Address.Type.TYPE_UNIX)
            .setAddress(InetAddressUtil.toAddrString(inetAddress));
    }
            checkState(
  // TODO(zpencer): move proto related static helpers into this class
  }
                seq.getAndIncrement(),
        return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
    if (address instanceof InetSocketAddress) {
    abstract int getMaxHeaderBytes();
  public ClientInterceptor getClientInterceptor(final long callId) {
    }

import io.grpc.binarylog.v1.Message;
          .setTrailer(trailerBuilder)
 * Copyright 2017 The gRPC Authors
import static io.grpc.protobuf.services.BinaryLogProvider.BYTEARRAY_MARSHALLER;
              .build());
            super.onHalfClose();
        }
import io.grpc.ServerCall;
            int rightCurly = configuration.indexOf('}', leftCurly);
import io.grpc.Metadata;
      Preconditions.checkArgument(
          .setMethodName("/" + methodName);
    } else if (address.getClass().getName().equals("io.netty.channel.unix.DomainSocketAddress")) {
      if (peerAddress != null) {
 */
                GrpcLogEntry.Logger.LOGGER_SERVER,
  }
    return new MaybeTruncated<>(msgBuilder, maxMessageBytes < message.length);
          } else if (methodOrSvc.startsWith("-")) {
      MaybeTruncated<Message.Builder> pair = createMessageProto((byte[]) message, maxMessageBytes);
  private static final Logger logger = Logger.getLogger(BinlogHelper.class.getName());
      // To avoid a compile time dependency on grpc-netty, we check against the runtime class name.
            globalLog = createBinaryLog(sink, binlogOptionStr);
}
      return GrpcLogEntry.newBuilder().setTimestamp(Timestamps.fromNanos(epochNanos));
    private final BinlogHelper globalLog;
    } else {
        Metadata metadata,
        String authority = call.getAuthority();
      return maxMessageBytes;
import javax.annotation.Nullable;
        final int maxMsgBytes;
            // parse config for a fully qualified method, e.g "serice/method"
      String statusDescription = status.getDescription();
            callId,
          .setCallId(callId);
    /**

            .setAddress(InetAddressUtil.toAddrString(inetAddress));
import io.grpc.binarylog.v1.MetadataEntry;
                        GrpcLogEntry.Logger.LOGGER_CLIENT,
 *
    /**
import io.grpc.Grpc;
            ClientCall.Listener<RespT> wListener =
                callId);
    private final Set<String> blacklistedMethods;
                EventType.EVENT_TYPE_SERVER_MESSAGE,
                        callId,
            String service = MethodDescriptor.extractFullServiceName(methodOrSvc);
            writer.logRpcMessage(
          .setType(EventType.EVENT_TYPE_SERVER_TRAILER)
    @Nullable
import java.net.Inet4Address;
@ThreadSafe
    /**
        clientHeaderBuilder.setTimeout(timeout);
    SinkWriterImpl(
  // See StatusProto.java
import io.grpc.binarylog.v1.GrpcLogEntry.EventType;
        return null;
              .setCallId(callId)
          .setClientHeader(clientHeaderBuilder)
  }
          = createMetadataProto(metadata, maxHeaderBytes);
      if (!s.startsWith(":")) {

      }
    abstract void logCancel(long seq, GrpcLogEntry.Logger logger, long callId);
                seq.getAndIncrement(),
    return new ServerInterceptor() {
        return Integer.MAX_VALUE;

    }
        long seq,
                GrpcLogEntry.Logger.LOGGER_CLIENT,
        @Nullable SocketAddress peerAddress) {
      if (logConfig == null) {
    }
    /** Returns {@code s}, after verifying it contains only digits. */
import io.grpc.Status;
          if (leftCurly == -1) {
    /**
            blacklistedMethods.add(blacklistedMethod);
          "event type must correspond to client message or server message");
                EventType.EVENT_TYPE_CLIENT_MESSAGE,
import io.grpc.Attributes;
     */
          = io.grpc.binarylog.v1.ClientHeader.newBuilder()
      } catch (NumberFormatException e) {
     */
        if (!forceInclude && bytesAfterAdd > maxHeaderBytes) {
          maxHeaderBytes = optionalInt(parts[0].substring(1));
                "Service binlog: service={0} config={1}",
    int getMaxHeaderBytes() {
  static final Metadata.Key<byte[]> STATUS_DETAILS_KEY =
    }
                    super.onHeaders(headers);
     * Returns true if the input string is a glob of the form: {@code <package-service>/*}.
        } else if (parts[0].startsWith("m")) {

import io.grpc.Deadline;
    private final int maxMessageBytes;
        @Nullable String authority,
            logger.log(
          truncated = true;
                EventType.EVENT_TYPE_CLIENT_MESSAGE,
          maxHeaderBytes = 0;
        for (String configuration : Splitter.on(',').split(configurationString)) {
  // represents a com.google.rpc.Status and is given special first class treatment.
      }
                !perServiceLogs.containsKey(service),
            checkState(
    T proto;
              || eventType == EventType.EVENT_TYPE_SERVER_MESSAGE,
      this.sink = sink;
      s = checkDigits(s.substring(1));
    }

        @Nullable Duration timeout,
          "peerSocket can only be specified for server");
        GrpcLogEntry.Logger logger,
import com.google.protobuf.util.Durations;
  @VisibleForTesting
        @Nullable SocketAddress peerAddress) {
     * is malformed. The input should be a string that is in one of these forms:
        long seq,
            if (blacklistedMethod.length() == 0) {
        Metadata metadata,
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
      }
          .setPayloadTruncated(pair.truncated)
      }

          continue;

        return methodLog;
    @Override
        final Duration timeout = deadline == null ? null
            final Duration timeout = deadline == null ? null
  }
  }
          eventType == EventType.EVENT_TYPE_CLIENT_MESSAGE

     * Integer.MAX_VALUE.
                seq.getAndIncrement(),
import com.google.common.base.Splitter;

                "Duplicate entry, this is fatal: " + configuration);
      this.globalLog = globalLog;
                    super.onClose(status, trailers);
          public void start(final ClientCall.Listener<RespT> responseListener, Metadata headers) {
        // null on client side
    private final Map<String, BinlogHelper> perMethodLogs;
      checkNotNull(sink, "sink");
    }
      Preconditions.checkArgument(
    @Override
          .setSequenceIdWithinCall(seq)
  static final class FactoryImpl implements Factory {
                new Object[] {methodOrSvc, binlogOptionStr});
  }
    checkNotNull(metadata, "metadata");
        Metadata metadata,

        long callId,
                message,
          .setServerHeader(
          public void onMessage(ReqT message) {
final class BinlogHelper {
    void logCancel(long seq, GrpcLogEntry.Logger logger, long callId) {
                trailers,
    /** Returns the current nano time. */
    <T> void logRpcMessage(
        throw new IllegalArgumentException("Illegal log config pattern");
            binlogOptionStr = null;

    @Override
      }
                        peer);
package io.grpc.protobuf.services;
          @Override

        } else if (parts[0].startsWith("h")) {
     * as determined by the binary logging configuration.
                callId);
    checkNotNull(message, "message");
                        getPeerSocket(getAttributes()));
      msgBuilder.setData(ByteString.copyFrom(message, 0, desiredBytes));
          .setCallId(callId);
    }
          @Override
          .setMessage(pair.proto)
                callId);
      int curBytes = 0;

      this.truncated = truncated;
          continue;
              .setLogger(logger)
  private static final Set<String> ALWAYS_INCLUDED_METADATA = new HashSet<>(
  }
  }
  }
            // option without the curly braces
    if (deadline0 == null) {
        long seq,
    private MaybeTruncated(T proto, boolean truncated) {
    /**
        T message,
  static SocketAddress getPeerSocket(Attributes streamAttributes) {
                GrpcLogEntry.Logger.LOGGER_SERVER,
    abstract <T> void logRpcMessage(
    /**
              + "add one to be consistent with language agnostic conventions.");
import static com.google.common.base.Preconditions.checkNotNull;
    /**
