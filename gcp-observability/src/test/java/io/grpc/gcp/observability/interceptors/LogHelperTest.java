          HEADER_LIMIT,
            .setStatusCode(Code.forNumber(Status.INTERNAL.getCode().value()))
import java.io.InputStream;
import java.net.InetSocketAddress;
          SpanContext.INVALID);
              .setType(EventType.SERVER_MESSAGE)
          EventType.SERVER_MESSAGE,
            .setType(Address.Type.TYPE_UNKNOWN)
      Tracestate.builder().build());
      verify(sink).write(
    String authority = "authority";
  }
 */
            .setMethodName(methodName)
      Metadata.Key.of("a", Metadata.ASCII_STRING_MARSHALLER);
      verify(sink).write(base, CLIENT_SPAN_CONTEXT);
    // peerAddress is not null (error on server)
    InetAddress address = InetAddress.getByName("127.0.0.1");
      // Copied from guava com.google.common.io.ByteStreams because its API is unstable (beta)
    return builder.build();
    assertThat(messageTestHelper(bytes, 0))
            .setAuthority(authority)
  }
          EventType.SERVER_MESSAGE,
        .isEqualTo(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
              .setLogger(EventLogger.SERVER)
  // Copied from internal
      logHelper.logTrailer(
import io.grpc.Attributes;
            .setIpPort(12345)
}
          null,
    return builder.build();
    assertThat(LogHelper.socketAddressToProto(unknownSocket))
            io.grpc.observabilitylog.v1.Payload.newBuilder()
    }
            .build());
        metadataToProtoTestHelper(EventType.SERVER_HEADER, nonEmptyMetadata,
      logHelper.logClientHeader(

      verify(sink).write(
    // not truncated: enough for all keys
        .isEqualTo(GrpcLogRecord.newBuilder()
            Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build()));
          callId,
import java.net.SocketAddress;
          seqId,
    @Override
    {
    byte[] bytes
  @Test
    long seqId = 1;
          HEADER_LIMIT,
    assertThat(messageTestHelper(bytes, limit))

import org.junit.Test;
    public static long copy(InputStream from, OutputStream to) throws IOException {
/*
        return parseHelper(stream);
              .build(),
    Payload.Builder payloadBuilder = Payload.newBuilder()
import static org.junit.Assert.fail;
        builder.getPayload().toBuilder()
  @Test
                .putMetadata("b", DATA_B)
        stream.close();
          HEADER_LIMIT,
  @Test
          EventLogger.CLIENT,
  public void alwaysLoggedMetadata_grpcTraceBin() {
      fail();
    // logged on server
    int port = 12345;
    } catch (IllegalArgumentException expected) {
          timeout,
            EventType.CLIENT_HEADER, new Metadata(), Integer.MAX_VALUE))
  }
          seqId,
  @Test
          EventType.CLIENT_MESSAGE,
            .setType(EventType.SERVER_TRAILER)
  @Test
          seqId,
          seqId,
              .setLogger(EventLogger.SERVER)
              .build(),
      logHelper.logRpcMessage(
          base.toBuilder()
    String methodName = "method";
import java.io.IOException;
        .isEqualTo(GrpcLogRecord.newBuilder()
    public byte[] parse(InputStream stream) {
 * Copyright 2022 The gRPC Authors
    assertThat(pair.payloadBuilder.build().getMetadataMap().containsKey(key.name())).isTrue();
                .build());
          MESSAGE_LIMIT,
    }
  }
          callId,

    }
    String methodName = "method";
    PayloadBuilderHelper<Payload.Builder> pair
        .setSequenceId(seqId)
          serviceName,
    }
    public static byte[] toByteArray(InputStream in) throws IOException {
/**
          seqId,
      } finally {
  }
    SocketAddress unknownSocket = new SocketAddress() {
                        .setMessageLength(bytes.length))
    Metadata metadata = new Metadata();
          SERVER_SPAN_CONTEXT);
    nonEmptyMetadata.put(KEY_B, DATA_B);
    int limit = 10;
          break;
            .build());
          methodName,
          message,
            .setStatusMessage("test description")
    InetAddress address = InetAddress.getByName("2001:db8:0:0:0:0:2:1");
    // peerAddress is not null (error on client)
  private static GrpcLogRecord metadataToProtoTestHelper(
          EventLogger.CLIENT,
            io.grpc.observabilitylog.v1.Payload.newBuilder()
import java.io.ByteArrayInputStream;
    int port = 12345;
          EventLogger.SERVER,
    InetAddress address = InetAddress.getByName("127.0.0.1");
          callId,
    }
          authority,
                .putMetadata("b", DATA_B)
    GrpcLogRecord.Builder builder = messageTestHelper(message, MESSAGE_LIMIT)

  }
      logHelper.logTrailer(
        }
          serviceName,
                        ByteString.copyFrom(bytes))
    }
    GrpcLogRecord.Builder builder =
          serviceName,
      logHelper.logServerHeader(
    long seqId = 1;
 * you may not use this file except in compliance with the License.
  @Test
              .setPayload(base.getPayload().toBuilder().clearStatusMessage().build())
          EventLogger.SERVER,
        .isEqualTo(
      SpanId.fromLowerBase16("a5b7704614fe903d"),

    assertFalse(pair.truncated);
              .build(),
import static org.junit.Assert.assertFalse;
    // logged on client
        = "this is a long message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA".getBytes(
    // enough for first key value
    nonEmptyMetadata.put(KEY_A, DATA_A);
  private final Sink sink = mock(GcpLogSink.class);

 */
            .build());
    metadata.put(key, new byte[1]);

import io.opencensus.trace.SpanId;
        .setCallId(callId);
    assertSame(
    // response message, logged on client

      }
          base.toBuilder()
            .setLogger(EventLogger.CLIENT)
          nonEmptyMetadata,

              .setLogger(EventLogger.SERVER)
 *
          authority,
          EventLogger.CLIENT,
              .setLogger(EventLogger.SERVER)
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;
          authority,
              .setPeer(LogHelper.socketAddressToProto(peerAddress))
          authority,
      verify(sink).write(
        .isEqualTo(
          base.toBuilder()
    metadata.put(key, new byte[1]);
                                truncatedMessage.getBytes(StandardCharsets.US_ASCII)))
      assertThat(expected).hasMessageThat().contains("peerAddress can only be specified by server");
            io.grpc.observabilitylog.v1.Payload.newBuilder()
      fail();
          methodName,
import io.opencensus.trace.SpanContext;
    String serviceName = "service";
    GrpcLogRecord base = builder.build();

    /** maximum buffer to be read is 16 KB. */
      Tracestate.builder().build());
  public void socketToProto_ipv6() throws Exception {
package io.grpc.gcp.observability.interceptors;
          CLIENT_SPAN_CONTEXT);
          CLIENT_SPAN_CONTEXT);
          methodName,
          SERVER_SPAN_CONTEXT);
import java.util.HashMap;
    // request message, logged on server
          .contains("peerAddress can only be specified for client");

      return total;
          HEADER_LIMIT,
import io.grpc.gcp.observability.logging.GcpLogSink;
          methodName,

import java.net.InetAddress;
              .setLogger(EventLogger.SERVER)
          EventLogger.CLIENT,
      logHelper.logRpcMessage(
    builder.setAuthority(authority);
          EventLogger.CLIENT,
                .putMetadata("a", DATA_A)
    String methodName = "method";

        .setType(EventType.CLIENT_MESSAGE)
    // peer address is null
          CLIENT_SPAN_CONTEXT);
          methodName,
        .isEqualTo(Address
    InetSocketAddress peer = new InetSocketAddress(address, port);
      verify(sink).write(base, CLIENT_SPAN_CONTEXT);
    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 29).payloadBuilder.build())
          callId,
          callId,
                Payload.newBuilder()
          CLIENT_SPAN_CONTEXT);
        peer,
            .setMethodName(methodName)
    }
      checkNotNull(to);

                .build());
            GrpcLogRecord.newBuilder()
          CLIENT_SPAN_CONTEXT);
          peer,
          statusDescription.getCode().toStatus(),
        .isEqualTo(Address
          peerAddress,
  @Test
    {
      verify(sink).write(
          CLIENT_SPAN_CONTEXT);
    Duration timeout = Durations.fromMillis(1234);
  }
          methodName,
      }
import io.grpc.observabilitylog.v1.GrpcLogRecord;
    }
    /** Returns the byte array. */
import io.grpc.Status;
        .isEqualTo(GrpcLogRecord.newBuilder()
          authority,
          serviceName,
  }
          message,
                .putAllMetadata(new HashMap<>())
    // response message, logged on server
    {
    {
import io.grpc.observabilitylog.v1.Address;
      }
    } catch (IllegalArgumentException expected) {
 *     http://www.apache.org/licenses/LICENSE-2.0

            io.grpc.observabilitylog.v1.Payload.newBuilder()
                .setPayload(
    PayloadBuilderHelper<Payload.Builder> pair
                .putMetadata("a", DATA_A)
      try {
          CLIENT_SPAN_CONTEXT);
          statusDescription,

    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 9).payloadBuilder.build())
          authority,
  private static final Metadata.Key<String> KEY_C =
      EventType type, Metadata metadata, int maxHeaderBytes) {
          methodName,
    byte[] bytes
          serviceName,
    Status statusDescription = Status.INTERNAL.withDescription("test description");
    PayloadBuilderHelper<Payload.Builder> pair =
    InetSocketAddress socketAddress = new InetSocketAddress(address, port);
          serviceName,
    {
import com.google.protobuf.ByteString;

          base.toBuilder()
          callId,
          EventLogger.CLIENT,
      verify(sink).write(
                .build());
          methodName,
          seqId,
import io.opencensus.trace.TraceId;
            .setPayload(
          SERVER_SPAN_CONTEXT);
          CLIENT_SPAN_CONTEXT);
          seqId,
          peerAddress,

              .clearPeer()
    }
      TraceOptions.builder().setIsSampled(true).build(),

          nonEmptyMetadata,
    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 0).payloadBuilder.build())
            .setType(EventType.SERVER_HEADER)
          callId,
      logHelper.logRpcMessage(
  @Test
                .build());
        = LogHelper.createMessageProto(message, maxMessageBytes);
          callId,
          EventLogger.SERVER,
          serviceName,
    {
        = "this is a long message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA".getBytes(
  @Test
  public void setUp() {
        StandardCharsets.US_ASCII);
          EventLogger.SERVER,
  private final Metadata nonEmptyMetadata = new Metadata();
      SpanId.fromLowerBase16("de52e84d13dd232d"),
    {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
          authority,
  @Test
  // Used only in tests
            io.grpc.observabilitylog.v1.Payload.newBuilder().putMetadata("a", DATA_A).build());
    // timeout is null
  // Copied from internal
    String authority = "authority";
          seqId,
          HEADER_LIMIT,
          EventLogger.SERVER,
          serviceName,
        .setMethodName(methodName)
    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 19).payloadBuilder.build())
          SpanContext.INVALID);
 * Unless required by applicable law or agreed to in writing, software
        StandardCharsets.US_ASCII);
  }
                .putMetadata("a", DATA_A)
                    .setMessage(
            .build());
  public void socketToProto_unknown() {
        throw new RuntimeException(e);
          serviceName,
public class LogHelperTest {

          statusDescription,
          nonEmptyMetadata,
          peer,

      return out.toByteArray();
    assertNull(LogHelper.getPeerAddress(Attributes.EMPTY));
          nonEmptyMetadata,
        .isEqualTo(
            .setType(EventType.CLIENT_HEADER)

          EventLogger.CLIENT,
    byte[] message = new byte[100];
            .setType(EventType.CLIENT_HEADER)
    {
    GrpcLogRecord.Builder builder =
          CLIENT_SPAN_CONTEXT);
  private static final int HEADER_LIMIT = 10;
    @Override
                .build());
      logHelper.logServerHeader(
    InetSocketAddress peerAddress = new InetSocketAddress(address, port);
          CLIENT_SPAN_CONTEXT);

          authority,
          callId,
      @Override
            .build());
    String callId = "d155e885-9587-4e77-81f7-3aa5a443d47f";
          callId,
    // this is a ipv6 link local address
      Metadata.Key.of("b", Metadata.ASCII_STRING_MARSHALLER);
import static org.junit.Assert.assertNull;
                .putMetadata("c", DATA_C)
    builder.setPayload(pair.payloadBuilder);
    }
  @Test

  }
    {
            .toBuilder()
  }
@SuppressWarnings("AddressSelection") // It will only be one address
        .setAuthority(authority)
    PayloadBuilderHelper<Payload.Builder> pair
  public void logTrailer() throws Exception {
      byte[] buf = new byte[MAX_BUFFER_LENGTH];
  @Test

      assertThat(expected).hasMessageThat()
                .putMetadata("b", DATA_B)
      public String toString() {
          serviceName,
            .setMethodName(methodName)
    int zeroHeaderBytes = 0;
          HEADER_LIMIT,
              .build(),
      return new ByteArrayInputStream(value);
        = Metadata.Key.of("grpc-trace-bin", Metadata.BINARY_BYTE_MARSHALLER);
          callId,
    String authority = "authority";
          seqId,
      verify(sink).write(base, CLIENT_SPAN_CONTEXT);
  private static final String DATA_A = "aaaaaaaaa";
            .setServiceName(serviceName)
          authority,
            .setServiceName(serviceName)
          peerAddress,
        .isEqualTo(GrpcLogRecord.newBuilder()
          callId,
          CLIENT_SPAN_CONTEXT);
  }
        LogHelper.getPeerAddress(

          EventLogger.SERVER,
    // request message
      logHelper.logClientHeader(
    assertThat(metadataToProtoTestHelper(
    {
import io.opencensus.trace.TraceOptions;
import static org.mockito.Mockito.verify;
  }
  }
  @Test
  private static final SpanContext CLIENT_SPAN_CONTEXT = SpanContext.create(

              .clearPeer()
    // logged on client
            .setAddress("2001:db8::2:1") // RFC 5952 section 4: ipv6 canonical form required
  @Test
 *
          SERVER_SPAN_CONTEXT);
    }
  private static GrpcLogRecord messageTestHelper(byte[] message, int maxMessageBytes) {
    builder.setPeer(LogHelper.socketAddressToProto(peer));
          MESSAGE_LIMIT,
        .setServiceName(serviceName)
import org.junit.runners.JUnit4;
          nonEmptyMetadata,
            .setType(Address.Type.IPV6)
          HEADER_LIMIT,

    {
    }
                .setPayloadTruncated(true)
      verify(sink).write(
          serviceName,
          timeout,
    builder.setType(type);
          CLIENT_SPAN_CONTEXT);
    }
                Payload.newBuilder().putAllMetadata(new HashMap<>()))
      TraceId.fromLowerBase16("549a8a64db2d0c757fdf6bb1bfe84e2c"),
          methodName,

        = Metadata.Key.of("grpc-status-details-bin", Metadata.BINARY_BYTE_MARSHALLER);
          MESSAGE_LIMIT,
        if (r == -1) {
                .putAllMetadata(new HashMap<>())
        .isEqualTo(
          EventLogger.CLIENT,
          callId,
    Metadata.Key<byte[]> key
    InetSocketAddress socketAddress = new InetSocketAddress(address, port);
import static com.google.common.base.Preconditions.checkNotNull;
          nonEmptyMetadata,
      logHelper.logClientHeader(
            .setCallId(callId);
    assertThat(LogHelper.socketAddressToProto(socketAddress))
  public void messageToProto() {
    GrpcLogRecord base = builder.build();
      logHelper.logClientHeader(
          base.toBuilder()
          nonEmptyMetadata,
                Payload.newBuilder()
  public void messageToProto_truncated() {
      try {

  public void neverLoggedMetadata_grpcStatusDetailsBin() {
  }

 * Licensed under the Apache License, Version 2.0 (the "License");
    // not enough bytes for first key value
                .build());
          methodName,
  }
          seqId,
            io.grpc.observabilitylog.v1.Payload.newBuilder()
        to.write(buf, 0, r);
  public void getPeerAddressTest() throws Exception {
        .isEqualTo(Address.newBuilder()
    assertThat(metadataToProtoTestHelper(
  }
      logHelper.logServerHeader(
        .isEqualTo(
            .setCallId(callId);
            .newBuilder()
            .build());
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
          authority,
    builder.setPayloadTruncated(pair.truncated);
 *
          methodName,
import com.google.protobuf.Duration;

            .setPayload(
          callId,
          HEADER_LIMIT,
    String truncatedMessage = "this is a ";
    String serviceName = "service";
            .setPayload(payloadBuilder)
        = LogHelper.createMetadataProto(metadata, unlimitedHeaderBytes);
          serviceName,
              .build(),
          nonEmptyMetadata,
          EventType.CLIENT_MESSAGE,
            HEADER_LIMIT)
    nonEmptyMetadata.put(KEY_C, DATA_C);
    builder.setPayload(builder.getPayload().toBuilder().setTimeout(timeout).build());
          seqId,
    InetAddress address = InetAddress.getByName("127.0.0.1");
            .setSequenceId(seqId)
              .build(),
          seqId,
    long seqId = 1;
          null,
          HEADER_LIMIT,
          callId,
    }
          null,
import io.grpc.Metadata;

    try {
          SERVER_SPAN_CONTEXT);
      checkNotNull(from);
 * distributed under the License is distributed on an "AS IS" BASIS,


      } catch (IOException e) {
      logHelper.logTrailer(
      verify(sink).write(
          base.toBuilder()
  @Test
    builder.setPayload(pair.payloadBuilder);
        .toBuilder()
    String callId = "d155e885-9587-4e77-81f7-3aa5a443d47f";
            .setSequenceId(seqId)

        return IoUtils.toByteArray(stream);
                    .setMessageLength(bytes.length))

        metadataToProtoTestHelper(EventType.SERVER_HEADER, nonEmptyMetadata,
          seqId,
import com.google.rpc.Code;
  private static final SpanContext SERVER_SPAN_CONTEXT = SpanContext.create(
            HEADER_LIMIT)
            .setPayloadTruncated(true)
    }
    String callId = "d155e885-9587-4e77-81f7-3aa5a443d47f";
              .clearPayload()
              .build(),
import io.grpc.observabilitylog.v1.Payload;
    }

            EventType.CLIENT_HEADER, nonEmptyMetadata, Integer.MAX_VALUE))

          seqId,
    // Test edge cases for >= 2 key values
    builder.setPayloadTruncated(pair.truncated);
            .setType(Address.Type.IPV4)
          authority,
 * limitations under the License.
    // status description is null
  public void metadataToProto() {
    builder.setPayload(
          EventLogger.CLIENT,
  private static final int MESSAGE_LIMIT = Integer.MAX_VALUE;
          methodName,
@RunWith(JUnit4.class)
      logHelper.logRpcMessage(
        .putMetadata("a", DATA_A)
    // 0 byte limit not enough for any metadata
      }
        return "some-socket-address";
            .setAddress("127.0.0.1")

 * See the License for the specific language governing permissions and
  public static final Marshaller<byte[]> BYTEARRAY_MARSHALLER = new ByteArrayMarshaller();
  }
            .setCallId(callId);
            .setSequenceId(seqId)
    GrpcLogRecord.Builder builder =
    Metadata.Key<byte[]> key
  @Test
          HEADER_LIMIT,
              .clearPeer()
        total += r;
          null,
              .clearPayloadTruncated()
    assertThat(LogHelper.socketAddressToProto(socketAddress))
          HEADER_LIMIT,
import io.grpc.gcp.observability.interceptors.LogHelper.PayloadBuilderHelper;
    // logged on server
    String serviceName = "service";
import java.io.ByteArrayOutputStream;
          authority,

            HEADER_LIMIT)
    // logged on client
import io.grpc.MethodDescriptor.Marshaller;
    GrpcLogRecord.Builder builder = GrpcLogRecord.newBuilder();
  public void metadataToProto_empty() {
                    Payload.newBuilder()
        = LogHelper.createMetadataProto(metadata, maxHeaderBytes);
          methodName,
            io.grpc.observabilitylog.v1.Payload.newBuilder().putMetadata("a", DATA_A).build());
        .isEqualTo(
          authority,
  private static final String DATA_C = "ccccccccc";
      logHelper.logTrailer(
          SERVER_SPAN_CONTEXT);
import static org.junit.Assert.assertTrue;
          "message",
          null,
            .setLogger(EventLogger.CLIENT)
  private static final Metadata.Key<String> KEY_A =
            .setAuthority(authority)
          callId,
          authority,
      Metadata.Key.of("c", Metadata.ASCII_STRING_MARSHALLER);
    GrpcLogRecord.Builder builder = GrpcLogRecord.newBuilder();
          methodName,
  }
          base.toBuilder()

          EventLogger.CLIENT,
  public void metadataToProto_truncated() {
          base.toBuilder()
          serviceName,
    }
        .setLogger(EventLogger.CLIENT)
  }
            .toBuilder()
    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 10).payloadBuilder.build())
        LogHelper.createMetadataProto(metadata, zeroHeaderBytes);
          EventType.CLIENT_MESSAGE,
                        .setMessage(
import java.io.OutputStream;
    };
    assertFalse(pair.truncated);
            .toBuilder()
    }
          SERVER_SPAN_CONTEXT);
  private static final String DATA_B = "bbbbbbbbb";
    InetSocketAddress peerAddress = new InetSocketAddress(address, port);
            .setIpPort(12345)
          MESSAGE_LIMIT,
    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 20).payloadBuilder.build())
      TraceOptions.builder().setIsSampled(true).build(),
    }
                    .setMessageLength(bytes.length))
    String methodName = "method";
            .putMetadata("b", DATA_B)
          timeout,
          base.toBuilder()
        int r = from.read(buf);
import org.junit.runner.RunWith;
      verify(sink).write(
 * You may obtain a copy of the License at
    }
    InetAddress address = InetAddress.getByName("127.0.0.1");
    // message is not of type : com.google.protobuf.Message or byte[]
              .build(),
    public InputStream stream(byte[] value) {
            .build());
import io.opencensus.trace.Tracestate;
      while (true) {
      verify(sink).write(base, CLIENT_SPAN_CONTEXT);
import static com.google.common.truth.Truth.assertThat;

 * Tests for {@link LogHelper}.
      logHelper.logRpcMessage(
          CLIENT_SPAN_CONTEXT);
    int port = 12345;

          serviceName,
    try {
      TraceId.fromLowerBase16("4c6af40c499951eb7de2777ba1e4fefa"),
import org.junit.Before;
  public void socketToProto_ipv4() throws Exception {
          seqId,
          authority,
              .build(),
        .isEqualTo(

            .setServiceName(serviceName)
    {
          serviceName,
  private final LogHelper logHelper = new LogHelper(sink);
    int port = 12345;
  @Before
        metadataToProtoTestHelper(EventType.CLIENT_HEADER, nonEmptyMetadata,
          MESSAGE_LIMIT,
          nonEmptyMetadata,
      verify(sink).write(
  public void logRequestHeader() throws Exception {
              .build(),
    {
    String authority = "authority";
import java.nio.charset.StandardCharsets;
    /** Copies the data from input stream to output stream. */
          serviceName,

          SERVER_SPAN_CONTEXT);

import static org.junit.Assert.assertSame;
    assertThat(LogHelper.createMetadataProto(nonEmptyMetadata, 30).payloadBuilder.build())
          SERVER_SPAN_CONTEXT);
    SocketAddress peer = new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 1234);
            .build());
          peerAddress,
                            ByteString.copyFrom(
    String callId = "d155e885-9587-4e77-81f7-3aa5a443d47f";
          CLIENT_SPAN_CONTEXT);
  static final class ByteArrayMarshaller implements Marshaller<byte[]> {
    int port = 12345;

      verify(sink).write(
import io.grpc.gcp.observability.logging.Sink;
              .setType(EventType.SERVER_MESSAGE)
  static final class IoUtils {
          null,
    GrpcLogRecord base = builder.build();
          methodName,
          nonEmptyMetadata,
          seqId,
              .setPayload(base.getPayload().toBuilder().clearTimeout().build())
            .setType(EventType.CLIENT_HEADER)
  public void metadataToProto_setsTruncated() {
  private static final Metadata.Key<String> KEY_B =
    builder.setPeer(LogHelper.socketAddressToProto(peerAddress));
          base.toBuilder()
import io.grpc.Grpc;
    assertThat(pair.payloadBuilder.getMetadataMap()).isEmpty();
          CLIENT_SPAN_CONTEXT);
    String serviceName = "service";
          statusDescription,
    long seqId = 1;
    GrpcLogRecord base = builder.build();
    private byte[] parseHelper(InputStream stream) throws IOException {
  public void logResponseHeader() throws Exception {
            .setAddress("some-socket-address")
      copy(in, out);
                .putMetadata("c", DATA_C);
    {
    private static final int MAX_BUFFER_LENGTH = 16384;

    int unlimitedHeaderBytes = Integer.MAX_VALUE;
    // logged on server
      long total = 0;
  }
import static org.mockito.Mockito.mock;
  public void logRpcMessage() {
    assertTrue(LogHelper.createMetadataProto(nonEmptyMetadata, 0).truncated);
    assertThat(messageTestHelper(bytes, Integer.MAX_VALUE))
    Metadata metadata = new Metadata();
            .setLogger(EventLogger.CLIENT)
          authority,
          message,

            .newBuilder()
            .setPayload(
import com.google.protobuf.util.Durations;

          methodName,
          nonEmptyMetadata,

          message,
