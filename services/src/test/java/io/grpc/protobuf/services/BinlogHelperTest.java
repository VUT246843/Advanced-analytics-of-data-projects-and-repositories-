      sinkWriterImpl.logRpcMessage(
      verify(mockSinkWriter).logTrailer(
  }
  public void getPeerSocketTest() {
    // receive server header
                    @Override
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
      verify(mockListener).onHeaders(same(serverInitial));
      verify(mockSinkWriter).logServerHeader(
  }
            callFuture.set(new BinlogHelper(mockSinkWriter)
        new AtomicReference<>();
      @Override

            .build();
            .toBuilder()
          Logger.LOGGER_CLIENT,

      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
      int zeroHeaderBytes = 0;
      verify(mockSinkWriter).logClientHeader(
      byte[] message, int maxMessageBytes) {
import static org.junit.Assert.fail;
      verifyNoMoreInteractions(mockSinkWriter);
          /*seq=*/ eq(5L),
          /*seq=*/ eq(5L),
    @Override
          Logger.LOGGER_CLIENT,

                  @Override
          same(request),
          eq(EventType.EVENT_TYPE_CLIENT_MESSAGE),
    } catch (IllegalArgumentException expected) {
  public void configBinLog_duplicates_service() throws Exception {
          seq,
          BYTEARRAY_MARSHALLER,
    assertEquals(a.writer.getMaxHeaderBytes(), b.writer.getMaxHeaderBytes());
          nonEmptyMetadata,
          Logger.LOGGER_CLIENT,
  @Test
      interceptedCall.start(mockListener, clientInitial);
        BinlogHelper.createMetadataProto(nonEmptyMetadata, 29).proto.build());
            .build();
                      return "the-authority";
          same(BYTEARRAY_MARSHALLER),
      verify(mockSinkWriter).logCancel(
              .clearPeer()
import com.google.protobuf.ByteString;
      Metadata.Key.of("c", Metadata.ASCII_STRING_MARSHALLER);
            .interceptCall(

          public Attributes getAttributes() {
    assertIllegalPatternDetected("bad");
        };
                    }
    // logger is server
        return new NoopClientCall<RequestT, ResponseT>() {
    // trailer only response
            .setCallId(callId)
    assertEquals(
  private SocketAddress peer;
          nonEmptyMetadata,
        MethodDescriptor.<byte[], byte[]>newBuilder()
  public void clientInterceptor() throws Exception {
  public void messageToProto_truncated() throws Exception {
          base.toBuilder()
            .setMessage(
    };
    assertNull(makeLog("p.s/m", "p.s/absent"));
    }
          public Attributes getAttributes() {
import org.junit.Before;
      verifyNoMoreInteractions(mockSinkWriter);
        BinlogHelper.socketToProto(socketAddress));
    }
    } catch (IllegalArgumentException expected) {
      verifyNoMoreInteractions(mockSinkWriter);
            .setAddress("127.0.0.1")
            .setPayloadTruncated(true)
          Logger.LOGGER_CLIENT,
  @Before
      @Override
import java.net.SocketAddress;
                channel);
    assertIllegalPatternDetected("h:1e8");
    assertNull(makeLog("*,-p.s/blacklisted", "p.s/blacklisted"));
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          eq(Logger.LOGGER_CLIENT),
          eq("service/method"),
          Metadata headers) {
  @Test
    {
    long callId = 1000;
        MethodDescriptor.<byte[], byte[]>newBuilder()

      sinkWriterImpl.logTrailer(
          ArgumentMatchers.<SocketAddress>isNull());
              .build());
  @Test
    @SuppressWarnings("unchecked")
  public void setUp() throws Exception {
            .build();
 * You may obtain a copy of the License at
        break;
            .addEntry(ENTRY_B)
    final AtomicReference<Metadata> actualServerInitial = new AtomicReference<>();
    Metadata metadata = new Metadata();
                CallOptions.DEFAULT,

          /*peerAddress=*/ null);
  }
            .setKey(KEY_A.name())
import io.grpc.binarylog.v1.Address;
          statusException.getTrailers(),

    assertSameLimits(
  private static final Metadata.Key<String> KEY_A =
      verify(sink).write(


            .setFullMethodName("service/method")
    peer = new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 1234);
    {
import com.google.protobuf.Duration;
            .newBuilder()
    assertNull(makeLog(configStr, "otherpackage.service/method"));
  }

        Address
                    .build()))
            .newBuilder()
          timeout,
    GrpcLogEntry.Builder builder =
        messageToProtoTestHelper(bytes, Integer.MAX_VALUE));
import com.google.protobuf.util.Durations;

      interceptedCall.get().sendHeaders(serverInitial);
          }

        io.grpc.binarylog.v1.Metadata
          methodName,
                    io.grpc.binarylog.v1.Metadata.getDefaultInstance()))
      Status status = Status.INTERNAL.withDescription("some description");
    long callId = 1000;
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          eq(CALL_ID));

                    public void sendMessage(byte[] message) {
            .setType(MethodType.UNKNOWN)
      interceptedListener.get().onClose(status, trailers);
import static org.junit.Assert.assertNotNull;
import org.junit.runners.JUnit4;
    builder.getTrailerBuilder()
    }
    long seq = 1;
      assertThat(expected).hasMessageThat().startsWith("Illegal log config pattern");
    // null peerAddress is required for server side
          eq(CALL_ID),
    assertSameLimits(MSG_FULL, makeLog(configStr, "package.service2/method_messageOnly"));
        MethodDescriptor.<byte[], byte[]>newBuilder()
        BinlogHelper.createMetadataProto(nonEmptyMetadata, 9).proto.build());
          .addDetails(
            .setCallId(callId)
      Metadata trailers = new Metadata();

      verify(mockSinkWriter).logHalfClose(
          same(trailers),
    builder.setType(type).setPayloadTruncated(pair.truncated);
        BinlogHelper.socketToProto(socketAddress));
          peerAddress);
          new SinkWriterImpl(mock(BinaryLogSink.class), null, maxHeaderBytes, maxMessageBytes));
import org.mockito.AdditionalMatchers;
        .withDeadline(
          Logger.LOGGER_CLIENT,
  private static final Metadata.Key<String> KEY_B =
    byte[] bytes
  @Test
    {
        new Builder().header(256).msg(Integer.MAX_VALUE).build(),
    }
import static io.grpc.protobuf.services.BinlogHelper.getPeerSocket;
      sinkWriterImpl.logServerHeader(
            .addEntry(ENTRY_A)
import static com.google.common.truth.Truth.assertThat;
        + "package.service1/both128{h:128;m:128},"
import com.google.common.collect.Iterables;
          same(status),
    // send client msg
      assertThat(expected).hasMessageThat().startsWith("Duplicate entry");
  }
          authority,
      public ServerCall.Listener<byte[]> startCall(
import io.grpc.protobuf.StatusProto;

      return this;
            .build();
  }
    Status statusDescription = Status.INTERNAL.withDescription("my description");
    // peerAddress is null
        = Metadata.Key.of("grpc-status-details-bin", Metadata.BINARY_BYTE_MARSHALLER);
          /*seq=*/ eq(7L),
            .setIpPort(12345)
          /*peerAddress=*/ null);
        eq(Logger.LOGGER_CLIENT),
      fail();
          callId,
    assertEquals(
      verify(sink).write(builder.build());
            .build(),
import static org.mockito.ArgumentMatchers.any;
    Metadata.Key<byte[]> key
  private static final int MESSAGE_LIMIT = Integer.MAX_VALUE;
    assertSameLimits(BOTH_FULL, makeLog("p.s/m", "p.s/m"));
            actualClientInitial.set(headers);
    assertSameLimits(MSG_256, makeLog("*{m:256}", "p.s/m"));
            .build(),
    Metadata.Key<byte[]> key
  }
                    public Attributes getAttributes() {
                CallOptions.DEFAULT.withDeadlineAfter(2, TimeUnit.SECONDS),


            any(GrpcLogEntry.Logger.class),
    Metadata metadata = new Metadata();

import java.util.concurrent.Executors;
  private final BinaryLogSink sink = mock(BinaryLogSink.class);
          /*seq=*/ eq(1L),
        any(Metadata.class),
          message,
          same(peer));
            interceptedListener.set((Listener<byte[]>) responseListener);
                          .newBuilder()
      // noop
          Logger.LOGGER_CLIENT,
      interceptedListener.get().onMessage(response);
  }
import io.grpc.binarylog.v1.ServerHeader;
                    .interceptCall(noopServerCall, new Metadata(), noopHandler);
          callId,
  @Test
          callId,
@RunWith(JUnit4.class)
              .build());
    callFuture.get().start(mockListener, new Metadata());
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
  private static final String DATA_B = "bbbbbbbbb";
          base.toBuilder()
              .build());
      verifyNoMoreInteractions(mockSinkWriter);
    return FactoryImpl.createBinaryLog(sink, logConfigStr);
        .setAuthority(authority)
      sinkWriterImpl.logServerHeader(
      Metadata trailers = new Metadata();
        io.grpc.binarylog.v1.Metadata
    assertSameLimits(
    } catch (IllegalArgumentException expected) {
import io.grpc.Metadata;
          eq(Logger.LOGGER_CLIENT),


  public void logTrailer() throws Exception {
                    }
        = "this is a long message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA".getBytes(US_ASCII);

      StatusException statusException
    verifyNoMoreInteractions(mockSinkWriter);
            .setPeer(BinlogHelper.socketToProto(peerAddress));
              .build());
import static org.mockito.ArgumentMatchers.same;
      Status status = Status.INTERNAL.withDescription("some description");
          eq(Logger.LOGGER_CLIENT),
import io.grpc.ClientCall;
      fail();
    Duration timeout = callOptTimeoutCaptor.getValue();
  public void clientDeadlineLogged_deadlineSetViaCallOption() {
  public void socketToProto_unix() throws Exception {
  }
    Context.current()
      verify(mockSinkWriter).logClientHeader(
        getPeerSocket(Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build()));
      @Override
    final AtomicReference<ServerCall<byte[], byte[]>> interceptedCall =
          }

          eq(Logger.LOGGER_SERVER),
  private static GrpcLogEntry messageToProtoTestHelper(
    Channel channel = new Channel() {
    assertSameLimits(
      Metadata clientInitial = new Metadata();
  public void socketToProto_ipv6() throws Exception {
          seq,
                      MethodDescriptor<RequestT, ResponseT> methodDescriptor,
          Logger.LOGGER_CLIENT,
    }
          callId,
import java.nio.charset.Charset;
    assertSameLimits(BOTH_FULL, makeOptions(null));
            .setValue(ByteString.copyFrom(DATA_C.getBytes(US_ASCII)))
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
    }
        messageToProtoTestHelper(bytes, limit));
          callId,
 * distributed under the License is distributed on an "AS IS" BASIS,

    String path = "/some/path";
    interceptedCall.start(mockListener, clientInitial);
      SinkWriterImpl truncatingWriter = new SinkWriterImpl(
          timeout,
          MESSAGE_LIMIT);
import io.grpc.protobuf.services.BinlogHelper.TimeProvider;
        makeLog("*{h:256;m}", "p.s/m"));
        .run(new Runnable() {
            MethodDescriptor<byte[], byte[]> method =
              .build());
              .setPeer(BinlogHelper.socketToProto(peerAddress))
  @Test

    Builder msg(int bytes) {
        makeLog("p.s/*{h;m:256}", "p.s/m"));
  public void clientDeadlineLogged_deadlineSetViaContext() throws Exception {
            interceptedListener.set((Listener<byte[]>) responseListener);
        builder.setTrailer(Trailer.newBuilder().setMetadata(pair.proto));
      Metadata trailers = new Metadata();
      new FactoryImpl(sink, "obviouslybad{");
        Address
    {
    // not truncated: enough for all keys
            .setLogger(Logger.LOGGER_CLIENT)
                    .setRequestMarshaller(BYTEARRAY_MARSHALLER)
          statusDescription,

      sinkWriterImpl.logServerHeader(
                      return mockListener;
    GrpcLogEntry base = messageToProtoTestHelper(message, MESSAGE_LIMIT).toBuilder()
                .interceptCall(
    // send client header
    {
      verify(mockSinkWriter).logTrailer(
    // this is a ipv6 link local address
          message,
          @Override
        return new NoopClientCall<RequestT, ResponseT>() {
                    .setLength(bytes.length)
          EventType.EVENT_TYPE_SERVER_MESSAGE,
        makeLog("p.s/m{h:256;m}", "p.s/m"));
  private final Metadata nonEmptyMetadata = new Metadata();
  }
    }
        = Metadata.Key.of("grpc-trace-bin", Metadata.BINARY_BYTE_MARSHALLER);
        GrpcLogEntry.newBuilder()
    assertSameLimits(HEADER_FULL, makeLog("p.s/m{h}", "p.s/m"));
    }

  @Test
      fail();
    // non null peerAddress is an error
            .setLogger(Logger.LOGGER_CLIENT)
  }
    final SettableFuture<Void> cancelCalled = SettableFuture.create();

        new BinlogHelper(mockSinkWriter)
    {
      public String toString() {
    assertSameLimits(MSG_256, makeLog("p.s/m{m:256}", "p.s/m"));
    assertSameLimits(HEADER_FULL, makeLog("*{h}", "p.s/m"));
    long seq = 1;
          ArgumentMatchers.<SocketAddress>isNull());
  private static final class Builder {
            .build(),
        });
      verify(sink).write(base);
  public void socketToProto_unknown() throws Exception {
    }
          eq(Logger.LOGGER_SERVER),
            anyLong(),
import static org.mockito.Mockito.verifyNoMoreInteractions;
      assertThat(expected).hasMessageThat().startsWith("Illegal log config pattern");
import io.grpc.NoopClientCall;
  }
          methodName,
        .build();
    assertIllegalPatternDetected("h:abc");
        .isAtMost(TimeUnit.MILLISECONDS.toNanos(750));
    {
            .getClientInterceptor(CALL_ID)
        .setStatusCode(Status.INTERNAL.getCode().value())

        .setType(EventType.EVENT_TYPE_CLIENT_MESSAGE)
      }
import io.grpc.binarylog.v1.MetadataEntry;

        GrpcLogEntry.newBuilder()
  public void logClientHeader() throws Exception {
            .setTimestamp(timestamp)
      verifyNoMoreInteractions(mockSinkWriter);
      interceptedCall.halfClose();
            .setAddress("some-socket-address")
                .getClientInterceptor(CALL_ID)
      assertSame(status, actualStatus.get());
  public void configBinLog_blacklist() {

  public void createLogFromOptionString_malformed() throws Exception {
    {
import static org.mockito.Mockito.verify;

          statusDescription.getCode().toStatus(), // strip the description
        "package.both256/*{h:256;m:256},"
    }
    assertSameLimits(MSG_FULL, makeLog("p.s/m{m}", "p.s/m"));
import static org.junit.Assert.assertFalse;
    // capture these manually because ClientCall can not be mocked
    SocketAddress unknownSocket = new SocketAddress() {
  public void serverInterceptor() throws Exception {
        });
    ArgumentCaptor<Duration> timeoutCaptor = ArgumentCaptor.forClass(Duration.class);
            .build(),
        .setSequenceIdWithinCall(1)
        key.name(),
        makeOptions("h:256;m"));
    assertDuplicatelPatternDetected("p.s/*,p.s/*{h:1;m:2}");
import com.google.protobuf.StringValue;
    try {
                    }
            ArgumentMatchers.<String>any(),
                      public String authority() {
    InetSocketAddress socketAddress = new InetSocketAddress(address, port);
                      .setStatusDetails(ByteString.copyFrom(statusProto.toByteArray()))
    try {
            .setSequenceIdWithinCall(seq)
import io.grpc.binarylog.v1.ClientHeader;
      verify(mockSinkWriter).logCancel(
      @Override
}

          Logger.LOGGER_CLIENT,
          peerAddress);
        new Builder().header(128).msg(128).build(), makeLog(configStr, "package.service1/both128"));
            .build(),
  }
          /*authority=*/ null,
    assertSameLimits(BOTH_256, makeLog(configStr, "package.both256/method3"));
  @Test
import io.grpc.binarylog.v1.GrpcLogEntry;
          Logger.LOGGER_SERVER,
          eq(Logger.LOGGER_SERVER),
            .setIpPort(12345)
  public void alwaysLoggedMetadata_grpcTraceBin() throws Exception {
          eq(CALL_ID));
          HEADER_LIMIT,
          @Override
      verifyNoMoreInteractions(mockSinkWriter);
    }
    assertSameLimits(BOTH_256, makeLog(configStr, "package.both256/method1"));
  private static final BinlogHelper MSG_FULL = new Builder().msg(Integer.MAX_VALUE).build();
 */
    assertSameLimits(HEADER_256, makeOptions("h:256"));
    ArgumentCaptor<Duration> callOptTimeoutCaptor = ArgumentCaptor.forClass(Duration.class);
                new Channel() {
        new Builder().header(Integer.MAX_VALUE).msg(256).build(),
    assertEquals(
        eq(CALL_ID),
            actualClientInitial.set(headers);
        createMetadataProto(metadata, zeroHeaderBytes);
          same(serverInitial),
                    .build())
    assertEquals(

import io.grpc.ServerCallHandler;
    }
      byte[] response = "this is a response".getBytes(US_ASCII);

          eq("the-authority"),
                channel);

  @Test
            .build(),
        .setStatusMessage("my description");
                      @Override
                    @Override
    assertNull(makeLog(configStr, "package.service1/absent"));
        /*seq=*/ eq(1L),
            .newBuilder()
        throw new IllegalArgumentException();
        BinlogHelper.createMetadataProto(nonEmptyMetadata, 0).proto.build());
          eq(4L),
          base.toBuilder()
      verify(mockSinkWriter).logTrailer(
  public void neverLoggedMetadata_grpcStatusDetilsBin() throws Exception {
        "*{h},"
    assertSameLimits(MSG_FULL, makeLog(configStr, "package.service2/method_messageOnly"));
                    .setLength(bytes.length)
    {
  public void clientInterceptor_trailersOnlyResponseLogsPeerAddress() throws Exception {

        new AtomicReference<>();
          eq(Logger.LOGGER_CLIENT),
    builder.getClientHeaderBuilder()
    } catch (IllegalArgumentException expected) {
    Duration timeout = Durations.fromMillis(1234);
      @Override
    assertEquals(
            .setType(MethodType.UNKNOWN)

                    .setData(ByteString.copyFrom(bytes))
  @Test
    }
          sink,
    try {
  @Test
        timeoutCaptor.capture(),
      halfCloseCalled.get(1, TimeUnit.SECONDS);
    Metadata clientInitial = new Metadata();
    assertIllegalPatternDetected("mad");

          MethodDescriptor.<byte[], byte[]>newBuilder()
    assertEquals(
            .build(),
  @Test
  }
    }
@SuppressWarnings("AddressSelection") // It will only be one address
                      .setMetadata(io.grpc.binarylog.v1.Metadata.getDefaultInstance()))
 *
    assertIllegalPatternDetected("");
            AdditionalMatchers.or(ArgumentMatchers.<String>isNull(), anyString()),
import io.grpc.protobuf.services.BinlogHelper.FactoryImpl;
                          MethodDescriptor<RequestT, ResponseT> methodDescriptor,

        .withDeadlineAfter(1, TimeUnit.SECONDS, Executors.newSingleThreadScheduledExecutor())
  }
      verify(mockSinkWriter).logRpcMessage(
          public void start(Listener<ResponseT> responseListener, Metadata headers) {
      verify(sink).write(
 * Copyright 2017 The gRPC Authors
  private void assertDuplicatelPatternDetected(String factoryConfigStr) {
              .setRequestMarshaller(BYTEARRAY_MARSHALLER)
        builder.setServerHeader(ServerHeader.newBuilder().setMetadata(pair.proto));
    nonEmptyMetadata.put(KEY_B, DATA_B);
  private static final MetadataEntry ENTRY_A =
    }
              .setLogger(Logger.LOGGER_SERVER)
  }
  @Test
      verify(sink).write(
import com.google.protobuf.Any;
      Metadata serverInitial = new Metadata();
                  public String authority() {
            halfCloseCalled.set(null);
    verify(mockSinkWriter)
    assertThat(pair.proto.getEntryBuilderList()).isEmpty();
          peerAddress);
      capturedListener.onHalfClose();
    verify(mockSinkWriter)
  @Test
          /*seq=*/ eq(3L),
  }
    final AtomicReference<Object> actualRequest = new AtomicReference<>();
        BinlogHelper.createMetadataProto(nonEmptyMetadata, 30).proto.build());

                    public void sendHeaders(Metadata headers) {
    // Warm-up JVM
      public String authority() {
          same(BYTEARRAY_MARSHALLER),
      capturedListener =
    Duration timeout = timeoutCaptor.getValue();
import io.grpc.protobuf.services.BinlogHelper.SinkWriterImpl;

    assertNull(makeLog("-p.s/blacklisted,p.s/*", "p.s/blacklisted"));
          @Override
        new Builder().header(Integer.MAX_VALUE).msg(256).build(),
      Metadata serverInitial = new Metadata();
    verify(mockSinkWriter).logClientHeader(
    final AtomicReference<Metadata> actualClientInitial = new AtomicReference<>();
  private static final int HEADER_LIMIT = 10;
    assertThat(Math.abs(expectedTimeRemaining - timeout))
  @Test

  }
          eq(Logger.LOGGER_CLIENT),
      verify(mockSinkWriter).logRpcMessage(
    long seq = 1;
    assertSameLimits(BOTH_FULL, makeLog("*", "p.s/m"));
    {
    };
    assertEquals(
          eq(CALL_ID));
        .setLogger(Logger.LOGGER_CLIENT)
    // the global config is in effect
    }
          /*seq=*/ eq(2L),
  private BinlogHelper makeLog(String factoryConfigStr, String lookup) {
            .build(),
            .setKey(KEY_C.name())
          statusException.getStatus(),
          @SuppressWarnings("unchecked")
  public void socketToProto_ipv4() throws Exception {

                ArgumentMatchers.<SocketAddress>any()));
    assertEquals(
      = Timestamp.newBuilder().setSeconds(9876).setNanos(54321).build();
    assertDuplicatelPatternDetected("p.s/*,p.s/*{h}");
    // send server header
    {
          same(BYTEARRAY_MARSHALLER),
  @Test
    GrpcLogEntry.Builder builder = GrpcLogEntry.newBuilder();
      fail();

      verify(mockListener).onCancel();
    assertSameLimits(BOTH_256, makeLog("p.s/*{h:256;m:256}", "p.s/m"));
          public void sendMessage(RequestT message) {
              .build());
      interceptedCall.sendMessage(request);
  private final SinkWriter mockSinkWriter = mock(SinkWriter.class);
    ClientCall<byte[], byte[]> interceptedCall =
    {
  private static final String DATA_C = "ccccccccc";
    InetSocketAddress socketAddress = new InetSocketAddress(address, port);
        + "package.service2/method_messageOnly{m}";
    GrpcLogEntry.Builder builder = GrpcLogEntry.newBuilder();
          same(status),
      case EVENT_TYPE_SERVER_HEADER:
                    @Override
                });
  private static final long CALL_ID = 0x1112131415161718L;
        };
import static org.mockito.ArgumentMatchers.eq;
          timeout,
            .setPeer(BinlogHelper.socketToProto(peerAddress));
          callId,

        BinlogHelper.createMetadataProto(nonEmptyMetadata, 20).proto.build());
    // cancel
        return new ServerCall.Listener<byte[]>() {};
      interceptedCall.cancel(null, null);
      }
    final AtomicReference<ClientCall.Listener<byte[]>> interceptedListener =

      case EVENT_TYPE_SERVER_TRAILER:

    };
    InetSocketAddress peerAddress = new InetSocketAddress(address, port);
        new BinlogHelper(mockSinkWriter)
  private BinlogHelper makeOptions(String logConfigStr) {
                MethodDescriptor.<byte[], byte[]>newBuilder()
        new Builder().header(256).msg(Integer.MAX_VALUE).build(),
              .build());

          eq(CALL_ID));
      sinkWriterImpl.logTrailer(
          eq(EventType.EVENT_TYPE_SERVER_MESSAGE),
    // receive server msg
  }

    }
        eq(Logger.LOGGER_SERVER),

            .addEntry(ENTRY_C)
          .build();
      verify(sink).write(
          same(request),
              .clearPeer()
    {
    Channel channel = new Channel() {
  }

    assertEquals(
    try {
            .setType(Address.Type.TYPE_IPV6)
    final ServerCallHandler<byte[], byte[]> noopHandler = new ServerCallHandler<byte[], byte[]>() {
        io.grpc.binarylog.v1.Metadata.getDefaultInstance(),
          eq(Logger.LOGGER_SERVER),
        anyString(),
        GrpcLogEntry.newBuilder()
import io.grpc.Status;
    ArgumentCaptor<Duration> callOptTimeoutCaptor = ArgumentCaptor.forClass(Duration.class);
                    .build())
    @SuppressWarnings("unchecked")
import io.grpc.binarylog.v1.Message;
      final MethodDescriptor<byte[], byte[]> method =
        new AtomicReference<>();
    assertEquals(
    final AtomicReference<byte[]> actualResponse = new AtomicReference<>();
          authority,
    );
                    .newBuilder()
    assertDuplicatelPatternDetected("p.s/m,-p.s/m");
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
    assertSameLimits(HEADER_256, makeLog("*{h:256}", "p.s/m"));

  }
    assertSameLimits(BOTH_FULL, makeLog("p.s/*{h;m}", "p.s/m"));
    assertSameLimits(
            .build(),
          eq("service/method"),
      verify(mockSinkWriter).logServerHeader(
    {
    GrpcLogEntry.Builder builder =
          same(clientInitial),
import io.grpc.MethodDescriptor;
      public MethodDescriptor<byte[], byte[]> getMethodDescriptor() {
            .setSequenceIdWithinCall(seq)
    assertNotNull(makeLog("-p.s/blacklisted,p.s/*", "p.s/allowed"));
    }
      interceptedListener.get().onClose(status, trailers);
  private static final MetadataEntry ENTRY_C =
          eq(EventType.EVENT_TYPE_CLIENT_MESSAGE),
import org.junit.runner.RunWith;
  @Test
 *
      verifyNoMoreInteractions(mockSinkWriter);
    assertNull(getPeerSocket(Attributes.EMPTY));
    // Test edge cases for >= 2 key values

    // important: deadline is read from the ctx where call was created
        metadataToProtoTestHelper(EventType.EVENT_TYPE_CLIENT_HEADER, nonEmptyMetadata, 10)
    return builder.build();
            EventType.EVENT_TYPE_CLIENT_HEADER, new Metadata(), Integer.MAX_VALUE));
            any(Metadata.class),
    };
    // no global config in effect
            .toBuilder()
        BinlogHelper.createMetadataProto(nonEmptyMetadata, 19).proto.build());
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
        .setTimestamp(timestamp)
    @SuppressWarnings("unchecked")
      new Builder().header(Integer.MAX_VALUE).msg(Integer.MAX_VALUE).build();
          Logger.LOGGER_SERVER,
    assertEquals(
          }
    assertSameLimits(MSG_FULL, makeLog("p.s/*{m}", "p.s/m"));
            .setType(EventType.EVENT_TYPE_CLIENT_HEADER)
      verifyNoMoreInteractions(mockSinkWriter);
    // capture these manually because ClientCall can not be mocked
    // authority is null
    assertSameLimits(MSG_256, makeOptions("m:256"));

 * See the License for the specific language governing permissions and
      Metadata clientInitial = new Metadata();

        Iterables.getOnlyElement(pair.proto.getEntryBuilderList()).getKey());
        metadataToProtoTestHelper(
        .interceptCall(noopServerCall, new Metadata(), noopHandler);
                    }
                          .build();
  }
          eq(CALL_ID),

    assertSameLimits(HEADER_256, makeLog("p.s/m{h:256}", "p.s/m"));
                  builder.getTrailerBuilder()
    }
          new BinlogHelper(mockSinkWriter)
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
import io.grpc.NoopServerCall;
          eq(CALL_ID));
        + "package.service2/method_messageOnly{m}";
                ArgumentMatchers.<SocketAddress>any()));
        anyString(),
      return this;
        + "package.both256/*{h:256;m:256},"
  private static final Charset US_ASCII = Charset.forName("US-ASCII");
          eq(CALL_ID));
                    }
                      return method;
                        ServerCall<byte[], byte[]> call,
            .setValue(ByteString.copyFrom(DATA_B.getBytes(US_ASCII)))
          /*seq=*/ eq(3L),
          /*seq=*/ eq(4L),
          public void run() {
    assertNotNull(makeLog("-p.s/method,*", "p.s/allowed"));
  public void configBinLog_multiConfig_noGlobal() throws Exception {
  @Test

    assertThat(Math.abs(TimeUnit.SECONDS.toNanos(1) - Durations.toNanos(timeout)))
          seq,
            callOptTimeoutCaptor.capture(),
          @Override
  public void configBinLog_duplicates_global() throws Exception {
  }

  @Test
            .build();
    }
    final SettableFuture<ClientCall<byte[], byte[]>> callFuture = SettableFuture.create();

            .setTimestamp(timestamp)
    MethodDescriptor<byte[], byte[]> method =
          seq,
                  public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
    assertSameLimits(
    } catch (IllegalStateException expected) {
import io.grpc.Attributes;
    int port = 12345;
                  }
    {
    int port = 12345;
                CallOptions.DEFAULT.withDeadlineAfter(1, TimeUnit.SECONDS),
    final AtomicReference<ClientCall.Listener<byte[]>> interceptedListener =
import io.grpc.Context;
  @Test
  }
          Logger.LOGGER_CLIENT,
    assertSameLimits(BOTH_256, makeOptions("h:256;m:256"));
import static io.grpc.protobuf.services.BinaryLogProvider.BYTEARRAY_MARSHALLER;
    assertEquals(
          .setMessage("status detail string")
          eq(Logger.LOGGER_CLIENT),
      verifyNoMoreInteractions(mockSinkWriter);
                    .build();
            anyLong(),
                    public MethodDescriptor<byte[], byte[]> getMethodDescriptor() {
  @Test
              .getServerInterceptor(CALL_ID)


          eq(CALL_ID),
            expectedDeadline, Executors.newSingleThreadScheduledExecutor())
            .setClientHeader(
          }
            .setLogger(Logger.LOGGER_CLIENT)
        return "some-socket-address";
          seq,
  private static void assertSameLimits(BinlogHelper a, BinlogHelper b) {

      FactoryImpl.createBinaryLog(sink, perSvcOrMethodConfig);
      verify(mockSinkWriter).logRpcMessage(
          }
          sink, timeProvider, zeroHeaderBytes, MESSAGE_LIMIT);
          nonEmptyMetadata,
    String methodName = "service/method";
    final AtomicReference<Object> actualRequest = new AtomicReference<>();
    public long currentTimeNanos() {

          authority,
              .setFullMethodName("service/method")
      new BinlogHelper.FactoryImpl(sink, factoryConfigStr);

 * Unless required by applicable law or agreed to in writing, software
    DomainSocketAddress socketAddress = new DomainSocketAddress(path);
          eq(Logger.LOGGER_CLIENT),
          EventType.EVENT_TYPE_CLIENT_MESSAGE,
              .setResponseMarshaller(BYTEARRAY_MARSHALLER)
    {
        .isAtMost(TimeUnit.MILLISECONDS.toNanos(750));
    {
            .interceptCall(
  }
          peerAddress);

        makeLog("p.s/m{h;m:256}", "p.s/m"));
        GrpcLogEntry.newBuilder()
            .build(),
    new BinlogHelper(mock(SinkWriter.class))
    assertFalse(pair.truncated);
    int maxHeaderBytes = 0;
            .setKey(KEY_B.name())
          /*seq=*/ eq(7L),

        any(Duration.class),
    final ServerCall<byte[], byte[]> noopServerCall = new NoopServerCall<byte[], byte[]>() {
  /** A builder class to make unit test code more readable. */
        BinlogHelper.socketToProto(socketAddress)
                    @Override
    {
    int limit = 10;

        .run(new Runnable() {
    call.start(mockListener, new Metadata());
    assertSameLimits(BOTH_256, makeLog(configStr, "package.both256/method3"));
      new SinkWriterImpl(
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
            .setValue(ByteString.copyFrom(DATA_A.getBytes(US_ASCII)))
            .newBuilder()
  }


                new BinlogHelper(mockSinkWriter)

          seq,
          callId,
                    .setResponseMarshaller(BYTEARRAY_MARSHALLER)
  public void metadataToProto() throws Exception {
  private final SinkWriter sinkWriterImpl =
    assertSameLimits(BOTH_256, makeLog(configStr, "package.both256/method1"));
import io.grpc.binarylog.v1.Trailer;
    }
        io.grpc.binarylog.v1.Metadata

          @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final byte[] message = new byte[100];
                    .newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
          nonEmptyMetadata,
                      @Override
  private void assertIllegalPatternDetected(String perSvcOrMethodConfig) {

    final AtomicReference<Metadata> actualClientInitial = new AtomicReference<>();
      Metadata.Key.of("a", Metadata.ASCII_STRING_MARSHALLER);
  @Test
            .addEntry(ENTRY_A)
    nonEmptyMetadata.put(KEY_C, DATA_C);
    {
            cancelCalled.set(null);
  }
  public void metadataToProto_setsTruncated() throws Exception {
          nonEmptyMetadata,
                      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
      sinkWriterImpl.logTrailer(
        new BinlogHelper(mockSinkWriter)
      verify(sink).write(
            EventType.EVENT_TYPE_CLIENT_HEADER, nonEmptyMetadata, Integer.MAX_VALUE));
          methodName,
                      }
            .setType(EventType.EVENT_TYPE_CLIENT_HEADER)
    {
            .setMessage(

    // The grammar specifies that if both h and m are present, h comes before m

              .setType(MethodType.UNKNOWN)
  public void serverDeadlineLogged() {
          public void cancel(String message, Throwable cause) {
                          CallOptions callOptions) {
import io.grpc.CallOptions;
import org.mockito.ArgumentMatchers;
      sinkWriterImpl.logClientHeader(
    @SuppressWarnings("unchecked")
      verify(sink).write(
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
    assertNull(makeLog("-p.s/blacklisted,*", "p.s/blacklisted"));
    InetAddress address = InetAddress.getByName("127.0.0.1");
    // status proto always logged if present (com.google.rpc.Status),
          same(BYTEARRAY_MARSHALLER),
          public void sendMessage(RequestT message) {

  public void badFactoryConfigStrDetected_empty() throws Exception {
  @Test
          eq(CALL_ID));
        ArgumentMatchers.<SocketAddress>isNull());
          seq,
    Context.current()
    {
          @Override
        .setCallId(callId)
      }
          base.toBuilder()
  @Test
        metadataToProtoTestHelper(
  }
      interceptedCall.get().sendMessage(response);
    String configStr =
      EventType type, Metadata metadata, int maxHeaderBytes) {
    MaybeTruncated<Message.Builder> pair
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
                method,
  }
          seq,
  private final Timestamp timestamp
  }

              .setLogger(Logger.LOGGER_SERVER)
          public void halfClose() {
    int maxMessageBytes = 0;
    }
          callId);
          eq(CALL_ID));
        return method;
          seq,

          /*peerAddress=*/ null);
                    .addEntry(ENTRY_C)
    {
  @Test
    {

      byte[] request = "this is a request".getBytes(US_ASCII);
        builder.setClientHeader(ClientHeader.newBuilder().setMetadata(pair.proto));

    }
    // peerAddress is non null (error for client side)
    // send server msg
      maxMessageBytes = bytes;
          statusDescription,
      verify(mockListener).onMessage(same(response));
            anyLong(),
  }
      verify(mockListener).onHalfClose();
            anyString(),
  public void messageToProto() throws Exception {
          /*seq=*/ eq(6L),
import io.grpc.ServerCall;
          same(trailers),
    int zeroHeaderBytes = 0;
  }
          methodName,
  @Test
    assertSame(
              .setLogger(Logger.LOGGER_SERVER)
          /*peerAddress=*/ null);
    InetAddress address = InetAddress.getByName("127.0.0.1");
  private static final BinlogHelper BOTH_FULL =
    assertIllegalPatternDetected("2");
      verifyNoMoreInteractions(mockSinkWriter);
          = StatusProto.toStatusException(statusProto, nonEmptyMetadata);

          }
  public void configBinLog_service() throws Exception {
                  new ServerCallHandler<byte[], byte[]>() {
    assertSameLimits(MSG_FULL, makeLog("*{m}", "p.s/m"));
            .newBuilder()

          Logger.LOGGER_CLIENT,
            .setAddress("/some/path")

          callId,
          seq,
    // capture these manually because ServerCall can not be mocked
            actualRequest.set(message);
      maxHeaderBytes = bytes;
  public void logRpcMessage() throws Exception {
    try {
                  new NoopServerCall<byte[], byte[]>() {
      cancelCalled.get(1, TimeUnit.SECONDS);
          base.toBuilder()
      verifyNoMoreInteractions(mockSinkWriter);
  private static final BinlogHelper HEADER_256 = new Builder().header(256).build();
          ArgumentMatchers.<SocketAddress>isNull());
      interceptedCall.get().close(status, trailers);
import io.grpc.binarylog.v1.GrpcLogEntry.EventType;
import static org.mockito.Mockito.mock;
          nonEmptyMetadata,
                    }));
    }
              .setType(EventType.EVENT_TYPE_SERVER_MESSAGE)
    // NumberFormatException
            .toBuilder()

  }
  private static final MetadataEntry ENTRY_B =
            .build(),
          eq(Logger.LOGGER_CLIENT),
import static org.junit.Assert.assertEquals;
        eq("service/method"),
          builder
      assertSame(response, actualResponse.get());
  @Test
    long timeout = Durations.toNanos(callOptTimeoutCaptor.getValue());
          callId);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          ArgumentMatchers.<Duration>isNull(),
          callId,
import static org.mockito.ArgumentMatchers.anyString;
    InetAddress address = InetAddress.getByName("2001:db8:0:0:0:0:2:1");
              .build());
    // status code is present but description is null
        ArgumentMatchers.<String>isNull(),
              .setClientHeader(builder.getClientHeader().toBuilder().clearTimeout().build())

    assertSameLimits(HEADER_FULL, makeLog(configStr, "otherpackage.service/method"));
  public void createLogFromOptionString() throws Exception {
      sinkWriterImpl.logTrailer(
        return "the-authority";
    assertIllegalPatternDetected("m:123;h:123");

                    return new NoopClientCall<>();
      sinkWriterImpl.logClientHeader(
                    public void close(Status status, Metadata trailers) {
    assertDuplicatelPatternDetected("-p.s/m,p.s/m");
    // no global config in effect
          /*peerAddress=*/ null);


          .setCode(Status.INTERNAL.getCode().value())
                    }
            .build();
  }
import java.util.concurrent.TimeUnit;
        break;
              .setTrailer(base.getTrailer().toBuilder().clearStatusMessage())

import io.grpc.protobuf.services.BinlogHelper.SinkWriter;
          same(status),
public final class BinlogHelperTest {
  public void configBinLog_global() throws Exception {
    }
          nonEmptyMetadata,

          eq(Logger.LOGGER_SERVER),
 * you may not use this file except in compliance with the License.
    assertFalse(pair.truncated);
    String authority = "authority";
    // 0 byte limit not enough for any metadata
                    .newBuilder()
  };

        messageToProtoTestHelper(bytes, 0));
          nonEmptyMetadata,
              .clearPeer()
    GrpcLogEntry.Builder builder =
                      actualStatus.set(status);
        io.grpc.binarylog.v1.Metadata
    } catch (IllegalArgumentException expected) {

                      interceptedCall.set(call);
    ClientCall<byte[], byte[]> interceptedCall =
      assertSame(request, actualRequest.get());
    int port = 12345;
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
      MetadataEntry

              .interceptCall(
package io.grpc.protobuf.services;
            .setType(Address.Type.TYPE_IPV4)
          base.toBuilder()
      sinkWriterImpl.logRpcMessage(
          }
          same(trailers),
    Deadline expectedDeadline = Deadline.after(2, TimeUnit.SECONDS);
                    method,

    }
    assertSameLimits(
    }
  public void configBinLog_duplicates_method() throws Exception {
  }
    // logger is server

    }
        ArgumentMatchers.<SocketAddress>isNull());
    assertEquals(
        makeLog("*{h;m:256}", "p.s/m"));
        = createMetadataProto(metadata, unlimitedHeaderBytes);
                    public String getAuthority() {
    }
            .setCallId(callId);
    assertEquals(
 * limitations under the License.
  public void configBinLog_method_absent() throws Exception {
        any(Metadata.class),
          same(response),
  private final BinlogHelper.TimeProvider timeProvider = new TimeProvider() {
        .setMethodName("/" + methodName)
      verify(mockListener).onMessage(same(request));
    long seq = 1;
          peerAddress);


  public void logServerHeader() throws Exception {
      // noop
          public void run() {
                    return null;
    MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> pair =
                  clientInitial,
    assertSameLimits(
    assertSameLimits(BOTH_FULL, makeLog("p.s/m{h;m}", "p.s/m"));
        metadataToProtoTestHelper(EventType.EVENT_TYPE_SERVER_HEADER, nonEmptyMetadata, 10)
          timeout,
    assertSameLimits(MSG_FULL, makeOptions("m"));
        new Builder().header(128).msg(128).build(), makeLog(configStr, "package.service1/both128"));
                    .newBuilder()
  private static final String DATA_A = "aaaaaaaaa";
          timeProvider,

        Address
    String truncatedMessage = "this is a ";
          authority,
            anyLong(),
            .setAddress("2001:db8::2:1") // RFC 5952 section 4: ipv6 canonical form required
                    }
      capturedListener.onMessage(request);
            .build();
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          callId,
    assertSameLimits(BOTH_256, makeLog("*{h:256;m:256}", "p.s/m"));
      fail();
                  });
    assertSameLimits(BOTH_FULL, makeLog("p.s/*", "p.s/m"));
  public void configBinLog_method() throws Exception {
          /*seq=*/ eq(2L),
import java.net.InetSocketAddress;
          base.toBuilder()
          ArgumentMatchers.<Duration>isNull(),
        new Builder().header(256).msg(Integer.MAX_VALUE).build(),
        MetadataEntry
    final MethodDescriptor<byte[], byte[]> method =
    verifyNoMoreInteractions(mockSinkWriter);
      }
          @Override
    // client half close

                    .getServerInterceptor(CALL_ID)
        Address.newBuilder()
          eq(CALL_ID),

        GrpcLogEntry.newBuilder()
          eq(CALL_ID),
            .setClientHeader(
  @Test
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
            AdditionalMatchers.or(ArgumentMatchers.<SocketAddress>isNull(),
import java.net.InetAddress;
    }
    assertDuplicatelPatternDetected("*{h},*{h:256}");
    }
              .setLogger(Logger.LOGGER_SERVER)
    assertIllegalPatternDetected("x;y");
        metadataToProtoTestHelper(EventType.EVENT_TYPE_SERVER_TRAILER, nonEmptyMetadata, 10)
            .setFullMethodName("service/method")
    ServerCall.Listener<byte[]> capturedListener;
  public void configBinLog_multiConfig_withGlobal() throws Exception {
    }


  @Test
    // receive trailer
            .addEntry(ENTRY_A)
    // client half close
                      return Attributes
    long callId = 1000;
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
      sinkWriterImpl.logClientHeader(
 *
                    @Override
  }
            .setFullMethodName("service/method")
      verifyNoMoreInteractions(mockSinkWriter);
  }
    }
    }
    metadata.put(key, new byte[1]);
    assertTrue(BinlogHelper.createMetadataProto(nonEmptyMetadata, 0).truncated);
import static io.grpc.protobuf.services.BinlogHelper.createMetadataProto;
        new Builder().header(Integer.MAX_VALUE).msg(256).build(),
          nonEmptyMetadata,
          }
import io.grpc.Deadline;
    }

                method,

            .setTimestamp(timestamp)
                ClientHeader.newBuilder().setMetadata(
  }
          eq(CALL_ID),
    assertEquals(
        return "the-authority";
import io.grpc.StatusException;
    };

    assertEquals(

          methodName,
            .newBuilder()
                method,
            .setType(Address.Type.TYPE_UNIX)
          nonEmptyMetadata,
    // cancel
  @Test
                    .setType(MethodType.UNKNOWN)
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
      }
            .getClientInterceptor(CALL_ID)
    assertIllegalPatternDetected("2;2");

          Logger.LOGGER_CLIENT,
    }
            .setType(Address.Type.TYPE_UNKNOWN)
          }
      assertSame(trailers, actualTrailers.get());
            .setType(MethodType.UNKNOWN)
              Any.pack(StringValue.newBuilder().setValue("arbitrarypayload").build()))
          /*peerAddress=*/ null);
    return new BinlogHelper.FactoryImpl(sink, factoryConfigStr).getLog(lookup);
    String configStr =
  }

    builder.setMessage(pair.proto).setPayloadTruncated(pair.truncated);
                      .setStatusMessage("status detail string")
            AdditionalMatchers.or(ArgumentMatchers.<String>isNull(), anyString()),
        io.grpc.binarylog.v1.Metadata
    {
        makeLog("p.s/*{h:256;m}", "p.s/m"));

    assertSameLimits(HEADER_FULL, makeLog(configStr, "package.service1/absent"));
                    new Channel() {
          @Override
  private static final BinlogHelper MSG_256 = new Builder().msg(256).build();
          peerAddress);
    final ServerCall.Listener<byte[]> mockListener = mock(ServerCall.Listener.class);
  public void metadataToProto_empty() throws Exception {
    Builder header(int bytes) {
    // logger is server
  private static final BinlogHelper HEADER_FULL = new Builder().header(Integer.MAX_VALUE).build();
  @Test
      Status status = Status.INTERNAL.withDescription("some description");

    assertSameLimits(HEADER_FULL, makeLog(configStr, "package.service2/absent"));
import io.grpc.MethodDescriptor.MethodType;
    int port = 12345;
      assertThat(expected).hasMessageThat().startsWith("Illegal log config pattern");
    ClientCall<byte[], byte[]> call =
import static org.mockito.ArgumentMatchers.anyLong;

        eq(CALL_ID),
    assertThat(Math.abs(TimeUnit.SECONDS.toNanos(2) - Durations.toNanos(timeout)))
/*
      verify(mockListener).onClose(same(status), same(trailers));
              .setTrailer(

          peerAddress);
            .addEntry(ENTRY_B)
        = BinlogHelper.createMetadataProto(metadata, maxHeaderBytes);
      truncatingWriter.logTrailer(
            .setType(MethodType.UNKNOWN)
          callId,
    verify(mockSinkWriter).logClientHeader(
          nonEmptyMetadata,
                        return null;
            .interceptCall(
      verify(mockSinkWriter).logRpcMessage(
      byte[] response = "this is a response".getBytes(US_ASCII);
          message,
          ServerCall<byte[], byte[]> call,
        MethodDescriptor.<byte[], byte[]>newBuilder()
    // not enough bytes for first key value
    {
    MethodDescriptor<byte[], byte[]> method =
    switch (type) {
import static org.junit.Assert.assertNull;
import com.google.common.util.concurrent.SettableFuture;
import com.google.protobuf.Timestamp;
            .addEntry(ENTRY_A)
  @Test
    }
          @Override
import io.grpc.binarylog.v1.GrpcLogEntry.Logger;
  }
                    .setFullMethodName("service/method")
      }
          @SuppressWarnings("unchecked")
    InetAddress address = InetAddress.getByName("127.0.0.1");
  }
    int unlimitedHeaderBytes = Integer.MAX_VALUE;
          BYTEARRAY_MARSHALLER,
      Metadata.Key.of("b", Metadata.ASCII_STRING_MARSHALLER);
    // enough for first key value
      verify(mockListener).onClose(same(status), same(trailers));
    // server message
    byte[] bytes
                    .setData(ByteString.copyFrom(truncatedMessage.getBytes(US_ASCII)))
    assertSameLimits(
    return builder.build();
    InetSocketAddress peerAddress = new InetSocketAddress(address, port);
    }
          eq(Logger.LOGGER_SERVER),
              .build());
    InetAddress address = InetAddress.getByName("127.0.0.1");
    assertSameLimits(HEADER_256, makeLog("p.s/*{h:256}", "p.s/m"));
    @SuppressWarnings("unchecked")
    nonEmptyMetadata.put(KEY_A, DATA_A);
    long callId = 1000;
    GrpcLogEntry base = builder.build();
        new Builder().header(256).msg(Integer.MAX_VALUE).build(),
                Message
          /*seq=*/ eq(2L),
            .newBuilder()
        .logClientHeader(
                    @Override

    // logger is server
          public void start(Listener<ResponseT> responseListener, Metadata headers) {
                      actualTrailers.set(trailers);
            any(Metadata.class),
        + "package.service1/both128{h:128;m:128},"
          eq(Logger.LOGGER_SERVER),
      assertSame(clientInitial, actualClientInitial.get());
        .setTimeout(timeout);
        peer,
          @Override
                    .addEntry(ENTRY_A)
              .build();
                      actualResponse.set(message);
    assertEquals(
                    @Override
                        Metadata headers) {
        = BinlogHelper.createMessageProto(message, maxMessageBytes);
import io.grpc.Channel;
                        return new NoopClientCall<>();
  @Test
    assertNull(makeLog(configStr, "package.service2/absent"));
      verifyNoMoreInteractions(mockSinkWriter);
    MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> pair
            .newBuilder()
          EventType.EVENT_TYPE_CLIENT_MESSAGE,
          same(clientInitial),
import org.mockito.ArgumentCaptor;

            .build(),

        makeOptions("h;m:256"));
          eq(EventType.EVENT_TYPE_SERVER_MESSAGE),
              .build());
          statusDescription,

          /*seq=*/ eq(1L),


      com.google.rpc.Status statusProto = com.google.rpc.Status.newBuilder()
import io.grpc.protobuf.services.BinlogHelper.MaybeTruncated;
          base.toBuilder()
                          .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer)
          seq,
          Logger.LOGGER_SERVER,
    GrpcLogEntry base = builder.build();

    {
      case EVENT_TYPE_CLIENT_HEADER:
  }
      capturedListener.onCancel();
      verify(sink).write(
    int port = 12345;
    // send trailer
        /*seq=*/ eq(1L),
/** Tests for {@link BinlogHelper}. */
            .newBuilder()
  }

  @Test
    // We expect the contents of the "grpc-timeout" header to be installed the context
                    .build())

      verify(mockSinkWriter).logHalfClose(
  private static GrpcLogEntry metadataToProtoTestHelper(
          same(peer));
      sinkWriterImpl.logClientHeader(
            .addEntry(ENTRY_A)
      verify(sink).write(base);
                Message
import static org.junit.Assert.assertTrue;
    assertSameLimits(HEADER_FULL, makeOptions("h"));
            .setMessage(
    assertEquals(a.writer.getMaxMessageBytes(), b.writer.getMaxMessageBytes());
        .logClientHeader(

          same(response),
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
          eq("the-authority"),

import java.util.concurrent.atomic.AtomicReference;
    final AtomicReference<Metadata> actualTrailers = new AtomicReference<>();
    BinlogHelper build() {
          seq,
                      }
      assertSame(serverInitial, actualServerInitial.get());
    assertSameLimits(BOTH_256, makeLog(configStr, "package.both256/method2"));
    assertNull(makeLog("p.s/*,-p.s/blacklisted", "p.s/blacklisted"));
                io.grpc.binarylog.v1.Metadata
  }
import static org.junit.Assert.assertSame;
        io.grpc.binarylog.v1.Metadata.getDefaultInstance(),
            any(GrpcLogEntry.Logger.class),
      sinkWriterImpl.logClientHeader(
                Message

        .getServerInterceptor(1234)

      @Override

  public void configBinLog_service_absent() throws Exception {
    assertSameLimits(BOTH_FULL, makeLog("*{h;m}", "p.s/m"));
    assertSameLimits(
  @Test
      return TimeUnit.SECONDS.toNanos(9876) + 54321;
      sinkWriterImpl.logRpcMessage(
                  }
            .setSequenceIdWithinCall(seq)
    }
        MetadataEntry
          same(serverInitial),
  }
          seq,
    {
  public void metadataToProto_truncated() throws Exception {
                  },
import io.grpc.Grpc;
    {
          seq,
    final AtomicReference<Status> actualStatus = new AtomicReference<>();
import io.netty.channel.unix.DomainSocketAddress;
            .build(),
              .setClientHeader(builder.getClientHeader().toBuilder().clearAuthority().build())
          seq,
          seq,
                    .addEntry(ENTRY_B)
  }
      verify(sink).write(
          BYTEARRAY_MARSHALLER,
    // receive client msg
        BinlogHelper.createMetadataProto(nonEmptyMetadata, 10).proto.build());
            .newBuilder()
          }
                    public ServerCall.Listener<byte[]> startCall(
import org.junit.Test;
          callId,
            .setPayloadTruncated(true)
          ArgumentMatchers.<SocketAddress>isNull());
      verify(sink).write(
                ClientHeader.newBuilder().setMetadata(
    assertDuplicatelPatternDetected("-p.s/m,-p.s/m");
        new Builder().header(Integer.MAX_VALUE).msg(256).build(),
    long expectedTimeRemaining = expectedDeadline.timeRemaining(TimeUnit.NANOSECONDS);
          /*seq=*/ eq(6L),
                  @Override
          nonEmptyMetadata,
                      actualServerInitial.set(headers);

    assertNull(makeLog("p.s/*", "p.other/m"));
    assertSameLimits(MSG_256, makeLog("p.s/*{m:256}", "p.s/m"));
            actualRequest.set(message);
        break;
                    .setLength(bytes.length)
        .isAtMost(TimeUnit.MILLISECONDS.toNanos(250));
    InetSocketAddress peerAddress = new InetSocketAddress(address, port);
            callOptTimeoutCaptor.capture(),
          callId,
            .newBuilder()
      default:
          Logger.LOGGER_SERVER,
            ServerCall.Listener<byte[]> unused =
  }
      verify(sink).write(base);

      }
      @Override
    {
  private static final Metadata.Key<String> KEY_C =
      new FactoryImpl(sink, "*,");

    assertIllegalPatternDetected("h:99999999999999");
            .build(),
      return new BinlogHelper(
  @Test
                      CallOptions callOptions) {
    assertSameLimits(
      fail();
    }
  @Test
    // the global config is in effect
    final SettableFuture<Void> halfCloseCalled = SettableFuture.create();
    metadata.put(key, new byte[1]);
  private static final BinlogHelper BOTH_256 = new Builder().header(256).msg(256).build();
        = "this is a long message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA".getBytes(US_ASCII);
            .setFullMethodName("service/method")
            AdditionalMatchers.or(ArgumentMatchers.<SocketAddress>isNull(),
      public String authority() {
    // timeout is null
    // begin call and receive client header
          /*timeout=*/ null,
    // logger is server
          base.toBuilder()
        BinlogHelper.socketToProto(unknownSocket));
    try {
          callId);
    assertSameLimits(HEADER_FULL, makeLog("p.s/*{h}", "p.s/m"));
    MaybeTruncated<io.grpc.binarylog.v1.Metadata.Builder> pair
            .getClientInterceptor(CALL_ID)
      byte[] request = "this is a request".getBytes(US_ASCII);
    MethodDescriptor<byte[], byte[]> method =
                    CallOptions.DEFAULT.withDeadlineAfter(10, TimeUnit.SECONDS),
  public void badFactoryConfigStrDetected() throws Exception {
    assertSameLimits(BOTH_256, makeLog("p.s/m{h:256;m:256}", "p.s/m"));
    assertSameLimits(BOTH_256, makeLog(configStr, "package.both256/method2"));
          eq(CALL_ID),
  @Test
            .addEntry(ENTRY_B)
          Logger.LOGGER_SERVER,
          same(peer));
      interceptedListener.get().onHeaders(serverInitial);
      verify(sink).write(
