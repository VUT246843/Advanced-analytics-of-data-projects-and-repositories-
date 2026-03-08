      this.payloadBuilder = payload;
        List<String> numList = new ArrayList<String>();
    private PayloadBuilderHelper(T payload, boolean truncated) {
      String methodName,

      pair.payloadBuilder.setStatusMessage(statusDescription);
 */
    checkNotNull(status, "status");
        .setMethodName(methodName)
      String authority,
    }
    sink.write(logEntryBuilder.build(), spanContext);
      String methodName,
  /**

        "maxMessageBytes must be non negative");
import java.util.logging.Logger;
          + "of GrpcLogRecord proto will not be logged");
  }
    sink.write(logEntryBuilder.build(), spanContext);
        .setType(EventType.SERVER_TRAILER)
  }
   */
   * Logs the request header. Binary logging equivalent of logClientHeader.
  void logServerHeader(
    String statusDescription = status.getDescription();

  static PayloadBuilderHelper<Payload.Builder> createMessageProto(
        builder.setType(Address.Type.IPV6)
    checkNotNull(authority, "authority");
    Joiner joiner = Joiner.on(",").skipNulls();
    GrpcLogRecord.Builder logEntryBuilder = GrpcLogRecord.newBuilder()

      String serviceName,
      String callId,
 *
    GrpcLogRecord.Builder logEntryBuilder = GrpcLogRecord.newBuilder()
      }
      SpanContext spanContext) {
      return deadline0;
 *     http://www.apache.org/licenses/LICENSE-2.0
    byte[] statusDetailBytes = metadata.get(STATUS_DETAILS_KEY);
  void logHalfClose(
    PayloadBuilderHelper<Payload.Builder> pair =
   */
      String methodName,
      GrpcLogRecord.EventLogger eventLogger,
    checkNotNull(authority, "authority");
      Collections.singletonList(
            Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER));
          // observabilitylog proto
   */
            || eventType == EventType.SERVER_MESSAGE,
    boolean truncated = false;
    }
      pair.payloadBuilder.setTimeout(timeout);
    sink.write(logEntryBuilder.build(), spanContext);
    // of logging request header
        .setServiceName(serviceName)
import com.google.protobuf.Duration;
  private final Sink sink;
    sink.write(logEntryBuilder.build(), spanContext);
    }
      if (key.endsWith(Metadata.BINARY_HEADER_SUFFIX)) {
    // 2. byte[]
      String serviceName,
        metadataValue = joiner.join(numList);
    checkNotNull(callId, "callId");
  }
 * Helper class for GCP observability logging.
              numList.add(BASE64_ENCODING_OMIT_PADDING.encode(element));
    return builder.build();
    if (deadline0 == null) {
        Iterable<String> metadataValues = metadata.getAll(
    GrpcLogRecord.Builder logEntryBuilder = GrpcLogRecord.newBuilder()
    } else {
  }

import io.grpc.Deadline;
    // Following is a temporary workaround to log if message is of following types :
    checkNotNull(callId, "callId");
  static final Metadata.Key<byte[]> STATUS_DETAILS_KEY =
    checkNotNull(authority, "authority");
        .setPayloadTruncated(pair.truncated)
          // grpc-status-details-bin is already logged in `status_details` field of the
    }

    return deadline0.minimum(deadline1);

  /**
   * Logs the server trailer.
  }
    if (pair != null) {
      String serviceName,
    }
 *
      @Nullable SocketAddress peerAddress,
      GrpcLogRecord.EventLogger eventLogger,
      // null on client side
        .setMethodName(methodName)
    // Logging peer address only on the first incoming event. On server side, peer address will
    checkNotNull(serviceName, "serviceName");
        .setAuthority(authority)
      String callId,
import javax.annotation.Nullable;
  /**
 */
      if (!forceInclude) {
      boolean forceInclude = ALWAYS_INCLUDED_METADATA.contains(key);
    }
      String authority,
      GrpcLogRecord.EventLogger eventLogger,
      EventLogger eventLogger,
        maxMessageBytes < message.length);
    GrpcLogRecord.Builder logEntryBuilder = GrpcLogRecord.newBuilder()
  }
      builder.setType(Address.Type.TYPE_UNKNOWN).setAddress(address.toString());
import com.google.rpc.Code;
      String callId,


    return new PayloadBuilderHelper<>(payloadBuilder, truncated);
    int desiredBytes = 0;
import com.google.protobuf.ByteString;
      EventType eventType,
import java.util.Set;
      // To avoid a compiled time dependency on grpc-netty, we check against the
    if (message instanceof com.google.protobuf.Message) {
        .setType(EventType.SERVER_HEADER)
    checkNotNull(methodName, "methodName");
      SpanContext spanContext) {

        .setMethodName(methodName)
      int maxHeaderBytes,
    if (messageBytesArray != null) {
   * Logs the RPC message.
    payloadBuilder.setMessageLength(messageLength);
    if (address instanceof InetSocketAddress) {
import io.opencensus.trace.SpanContext;
import java.util.ArrayList;
  private static final Set<String> ALWAYS_INCLUDED_METADATA = new HashSet<>(
    T payloadBuilder;
        .setServiceName(serviceName)
      Metadata metadata,
    payloadBuilder.setMessage(messageData);
import static com.google.common.base.Preconditions.checkArgument;
        .setLogger(eventLogger)
        .setServiceName(serviceName)
        .setMethodName(methodName)
      String authority,
        .setPayload(pair.payloadBuilder)
    if (maxMessageBytes > 0) {
 * Copyright 2022 The gRPC Authors
    checkNotNull(callId, "callId");
    Payload.Builder payloadBuilder = Payload.newBuilder();
        .setPayloadTruncated(pair.truncated)
      String methodName,
import io.grpc.gcp.observability.logging.Sink;
import io.grpc.Status;
 * you may not use this file except in compliance with the License.
        peerAddress == null || eventLogger == GrpcLogRecord.EventLogger.CLIENT,
      }
            });
  // TODO(DNVindhya): Evaluate if we need following clause for metadata logging in GcpObservability
      String serviceName,
    } else {
      long seqId,
    if (peerAddress != null) {
  void logClientHeader(
        metadataValues.forEach(
        .setAuthority(authority)
    }
        "maxHeaderBytes must be non negative");
        peerAddress == null || eventLogger == GrpcLogRecord.EventLogger.SERVER,
      }
        "peerAddress can only be specified for client");
      String metadataValue;
@Internal
      }
        createMetadataProto(metadata, maxHeaderBytes);
        .setCallId(callId);
import java.net.InetSocketAddress;
        "peerAddress can only be specified for client");
import java.util.List;
    checkNotNull(authority, "authority");
        .setLogger(eventLogger)
    // 1. com.google.protobuf.Message

   */

    } else if (address.getClass().getName().equals("io.netty.channel.unix.DomainSocketAddress")) {
  private static final Set<String> NEVER_INCLUDED_METADATA = new HashSet<>(
   * Checks deadline for timeout.

      String serviceName,
        .setType(EventType.CLIENT_HALF_CLOSE)
        .setSequenceId(seqId)
   */
/*
    int messageLength = message.length;
      builder.setType(Address.Type.UNIX)
  }

   *  @param sink sink
      if (!forceInclude && metadataBytesAfterAdd > maxHeaderBytes) {
  static Address socketAddressToProto(SocketAddress address) {
  /**
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;
        Iterable<byte[]> metadataValues =
    checkNotNull(methodName, "methodName");
  <T> void logRpcMessage(
      SpanContext spanContext) {
      payloadBuilder.putMetadata(key, metadataValue);
   */
    return streamAttributes.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
      String methodName,
import java.util.HashSet;
  static Deadline min(@Nullable Deadline deadline0, @Nullable Deadline deadline1) {
  }
import io.grpc.Internal;
      int maxHeaderBytes) {
    if (statusDescription != null) {
      } else if (inetAddress instanceof Inet6Address) {
      SpanContext spanContext) {
import java.net.Inet4Address;
import io.grpc.observabilitylog.v1.GrpcLogRecord;
      long seqId,
        .setMethodName(methodName)

            .setAddress(InetAddressUtil.toAddrString(inetAddress));
      return deadline1;
    Payload.Builder payloadBuilder = Payload.newBuilder();
      String callId,
        .setSequenceId(seqId)
import java.net.SocketAddress;
import java.util.logging.Level;
      SpanContext spanContext) {
      String authority,
/**
      logEntryBuilder.setPeer(socketAddressToProto(peerAddress));
    checkNotNull(serviceName, "serviceName");
        .setAuthority(authority)
          STATUS_DETAILS_KEY.name()));
    }
        continue;
public class LogHelper {
    int totalMetadataBytes = 0;

        .setSequenceId(seqId)
    checkNotNull(metadata, "metadata");
      GrpcLogRecord.EventLogger eventLogger,
  /**
      @Nullable SocketAddress peerAddress,
import java.net.InetAddress;
   *
      int maxHeaderBytes,
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Logs cancellation.
      }
  }
   * Retrieves socket address.
    if (timeout != null) {
    checkArgument(maxMessageBytes >= 0,
import io.grpc.Attributes;
    checkNotNull(callId, "callId");
    checkNotNull(authority, "authority");
          .setAddress(address.toString());
        .setPayload(pair.payloadBuilder)
  static final class PayloadBuilderHelper<T> {
      Metadata metadata,
      String authority,
    checkNotNull(address, "address");
 * Unless required by applicable law or agreed to in writing, software
    if (peerAddress != null) {
        .setCallId(callId);
        .setType(EventType.CLIENT_HEADER)
    // TODO(DNVindhya): Implement conversion of generics to ByteString
      long seqId,
      GrpcLogRecord.EventLogger eventLogger,
    checkNotNull(message, "message");
        .setPayloadTruncated(pair.truncated)
      } else {
    checkNotNull(callId, "callId");

import java.net.Inet6Address;
  static PayloadBuilderHelper<Payload.Builder> createMetadataProto(Metadata metadata,
        builder.setAddress(address.toString());

      String authority,
    checkNotNull(methodName, "methodName");
    checkNotNull(methodName, "methodName");
      @Nullable SocketAddress peerAddress,
        .setLogger(eventLogger)
  void logCancel(
      Status status,

  public LogHelper(Sink sink) {
        createMetadataProto(metadata, maxHeaderBytes);
        builder.setType(Address.Type.IPV4)
      long seqId,
    if (statusDetailBytes != null) {
        .setSequenceId(seqId)
    return new PayloadBuilderHelper<>(payloadBuilder,

}
    }
        .setSequenceId(seqId)
    checkNotNull(serviceName, "serviceName");
  /**
    sink.write(logEntryBuilder.build(), spanContext);
import java.util.Collections;
        ByteString.copyFrom(message, 0, desiredBytes);
        "peerAddress can only be specified by server");
    for (String key : metadata.keys()) {
    }
        .setLogger(eventLogger)
   * Creates a LogHelper instance.

            .setAddress(InetAddressUtil.toAddrString(inetAddress));
    PayloadBuilderHelper<Payload.Builder> pair =
      long seqId,
      Metadata.Key.of(
    checkArgument(
      logEntryBuilder.setPeer(socketAddressToProto(peerAddress));
    PayloadBuilderHelper<Payload.Builder> pair = null;
    checkNotNull(methodName, "methodName");
        truncated = true;
      String serviceName,
    }
      logEntryBuilder.setPeer(socketAddressToProto(peerAddress));
 * You may obtain a copy of the License at
import static com.google.common.base.Preconditions.checkNotNull;

    }
        continue;
        .setCallId(callId);
      // runtime class name.
    ByteString messageData =
    checkArgument(


    pair.payloadBuilder.setStatusCode(Code.forNumber(status.getCode().value()));
      builder.setIpPort(((InetSocketAddress) address).getPort());
    }
    checkArgument(
    PayloadBuilderHelper<Payload.Builder> pair =
        .setType(EventType.CANCEL)
      Metadata metadata,
      String callId,
        metadataValue = joiner.join(metadataValues);
    checkNotNull(authority, "authority");
import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;

    checkNotNull(callId, "callId");
        .setAuthority(authority)
      @Nullable Duration timeout,
        .setPayload(pair.payloadBuilder)
          "grpc-status-details-bin",
        eventType == EventType.CLIENT_MESSAGE
  }
  /**
          .setPayloadTruncated(pair.truncated);
      int metadataBytesAfterAdd = totalMetadataBytes + key.length() + metadataValue.length();
          Metadata.BINARY_BYTE_MARSHALLER);
import com.google.common.base.Joiner;
    GrpcLogRecord.Builder logEntryBuilder = GrpcLogRecord.newBuilder()
  private static final Logger logger = Logger.getLogger(LogHelper.class.getName());
        createMetadataProto(metadata, maxHeaderBytes);
            (element) -> {
    }
        .setServiceName(serviceName)
        .setLogger(eventLogger)
      } else {
        .setCallId(callId);
import io.grpc.observabilitylog.v1.Address;
    sink.write(logEntryBuilder.build(), spanContext);
    byte[] messageBytesArray = null;
      if (NEVER_INCLUDED_METADATA.contains(key)) {
        .setCallId(callId);
        .setCallId(callId);
        .setAuthority(authority)
   * Logs the response header. Binary logging equivalent of logServerHeader.
 * limitations under the License.
      pair.payloadBuilder.setStatusDetails(ByteString.copyFrom(statusDetailBytes));
    boolean truncated;
import io.grpc.Grpc;

      String methodName,
  }
    checkArgument(maxHeaderBytes >= 0,
      logger.log(Level.WARNING, "message is of UNKNOWN type, message and payload_size fields "
    checkArgument(
        .setSequenceId(seqId)

            metadata.getAll(Metadata.Key.of(key, Metadata.BINARY_BYTE_MARSHALLER));
      byte[] message, int maxMessageBytes) {
  /**
    checkNotNull(methodName, "methodName");
        logger.log(Level.SEVERE, "unknown type of InetSocketAddress: {}", address);
      String callId,
   */
        // force included keys do not count towards the size limit
        .setLogger(eventLogger)
      T message,
      this.truncated = truncated;
        peerAddress == null || eventLogger == GrpcLogRecord.EventLogger.CLIENT,
    checkNotNull(serviceName, "serviceName");
        totalMetadataBytes = metadataBytesAfterAdd;
      int maxMessageBytes,
  }
    checkNotNull(serviceName, "serviceName");
  }
  // Leaving the implementation for now as is to have same behavior across Java and Go
        .setServiceName(serviceName)
    if (peerAddress != null) {
      SpanContext spanContext) {
      desiredBytes = Math.min(maxMessageBytes, messageLength);
    this.sink = sink;
   */
        .setServiceName(serviceName)
        "event type must correspond to client message or server message");
    checkNotNull(serviceName, "serviceName");
        .setMethodName(methodName)
      Collections.singletonList(
  static SocketAddress getPeerAddress(Attributes streamAttributes) {
import io.grpc.observabilitylog.v1.Payload;
 * distributed under the License is distributed on an "AS IS" BASIS,
      int maxHeaderBytes,
  // TODO(DNVindhya): Define it in one places(TBD) to make it easily accessible from everywhere
 *
   * Logs half close.
      long seqId,
      pair = createMessageProto(messageBytesArray, maxMessageBytes);
 * See the License for the specific language governing permissions and
    if (deadline1 == null) {
import io.grpc.Metadata;
      messageBytesArray = (byte[]) message;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    GrpcLogRecord.Builder logEntryBuilder = GrpcLogRecord.newBuilder()

      messageBytesArray = ((com.google.protobuf.Message) message).toByteArray();
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
        .setAuthority(authority)
      if (inetAddress instanceof Inet4Address) {
    } else if (message instanceof byte[]) {
      logEntryBuilder.setPayload(pair.payloadBuilder)
package io.grpc.gcp.observability.interceptors;
   */
        .setType(eventType)
  void logTrailer(
    }
    Address.Builder builder = Address.newBuilder();
      InetAddress inetAddress = ((InetSocketAddress) address).getAddress();
  /**
          "grpc-trace-bin"));
