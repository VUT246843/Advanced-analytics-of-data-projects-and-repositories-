            method,
        info,
  public void alwaysUsePutOption_usesHttpPut() {
  @Test
import static org.mockito.Mockito.times;
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
    }
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
    verify(cronetStream, times(1)).read(isA(ByteBuffer.class));
            transport,
  }
            false,
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
import io.grpc.CallOptions;
            callback,
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
            "https://www.google.com:443",
    Status status = statusCaptor.getValue();
    // Haven't request any message, so no callback is called here.
    buffer.put((byte) 0 /* UNCOMPRESSED */);
    // Receive one message
        .processTrailers(trailers(Status.UNAUTHENTICATED.getCode().value()));
        .closed(isA(Status.class), isA(RpcProgress.class), isA(Metadata.class));
        mock(BidirectionalStream.Builder.class);
  }
    CronetException exception = mock(CronetException.class);
            isA(String.class), isA(BidirectionalStream.Callback.class), isA(Executor.class));
        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));
    buffer.put(bytes);
        .processTrailers(trailers(Status.PERMISSION_DENIED.getCode().value()));
import static org.mockito.Mockito.verify;
        new UrlResponseInfoImpl(
package io.grpc.cronet;
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
            false,
import static org.junit.Assert.assertTrue;

    clientStream.request(1);
    callback.onReadCompleted(cronetStream, null, ByteBuffer.allocate(0), true);
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
            CallOptions.DEFAULT.withOption(CronetClientStream.CRONET_ANNOTATION_KEY, annotation),
            lock,
            headers,
    verify(builder, atLeast(2)).addHeader(isA(String.class), isA(String.class));

    clientStream.abstractClientStreamSink().writeFrame(null, true, true, 1);
            false,
    when(builder.build()).thenReturn(cronetStream);
 *
            lock,
    ByteBuffer fakeBuffer = ByteBuffer.allocateDirect(8);
        new UrlResponseInfoImpl(
/*
      this.factory = factory;
    clientStream =
 * See the License for the specific language governing permissions and
            CallOptions.DEFAULT,
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
import static org.mockito.ArgumentMatchers.eq;
    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(factory);
            metadata,
    public void run() {
            false /* alwaysUsePut */,
        cronetStream,
  @Mock private BidirectionalStream.Builder builder;
            true);
    UrlResponseInfo info =
    verify(factory)
    verify(clientListener, times(0)).messagesAvailable(isA(MessageProducer.class));
            100,
    verify(clientListener)
  @Mock private ClientStreamListener clientListener;
            false);
    when(factory.newBidirectionalStreamBuilder(
  private MethodDescriptor<?, ?> method = TestMethodDescriptors.voidMethod();
            StatsTraceContext.NOOP,
            metadata,
    assertTrue(status.isOk());
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);

    WritableBuffer writableBuffer = allocator.allocate(request.length());

            callback,
            "cronet",
    ((CronetClientStream.BidirectionalStreamCallback) callback).processTrailers(trailers(0));
  @Before
import java.nio.charset.StandardCharsets;
            transportTracer,
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);


    CronetClientStream stream =
    BidirectionalStream.Builder builder =
import static org.junit.Assert.assertFalse;
            method,
        mock(BidirectionalStream.Builder.class);
@RunWith(RobolectricTestRunner.class)
    verify(cronetStream, times(1)).read(isA(ByteBuffer.class));
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    clientStream.cancel(Status.DEADLINE_EXCEEDED);

    callback.onFailed(cronetStream, info, exception);
  }
            "https://www.google.com:443",
            false);

import java.util.concurrent.Executor;
    // addRequestAnnotation should be called since we add the option CRONET_ANNOTATION_KEY above.
    verify(cronetStream, times(3)).flush();
    Status status = statusCaptor.getValue();
    callback.onResponseHeadersReceived(cronetStream, info);
    ((CronetClientStream.BidirectionalStreamCallback) callback).processTrailers(trailers(0));
    verify(transport, times(0)).finishStream(eq(clientStream), isA(Status.class));
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);

    verify(cronetStream, times(5)).write(isA(ByteBuffer.class), eq(false));
    ((CronetClientStream.BidirectionalStreamCallback) callback)
    // finishStream calls transportReportStatus.

      stream.transportState().start(factory);

            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))
        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));
    // Report trailer and endOfStream
    // Receive response header
        .closed(statusCaptor.capture(), isA(RpcProgress.class), trailerCaptor.capture());
    verify(clientListener, times(1))
import static org.junit.Assert.assertEquals;

    // Receive cronet's endOfStream
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
    callback.onSucceeded(cronetStream, info);
      buffers[i] = allocator.allocate(requests[i].length());
    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(factory);
            lock,
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
            lock,
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
    callback.setStream(stream);
            transport,
            StatsTraceContext.NOOP,
    verify(cronetStream, times(1)).write(bufferCaptor.capture(), isA(Boolean.class));
    verify(builder).build();
    verify(clientListener, times(1))

        .newBidirectionalStreamBuilder(
import org.robolectric.annotation.Config;
      // The 3rd and 5th writeFrame calls have flush=true.
    assertEquals(
        .closed(isA(Status.class), isA(RpcProgress.class), isA(Metadata.class));
            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))
    headers.put(GrpcUtil.CONTENT_TYPE_KEY, "to-be-removed");
public final class CronetClientStreamTest {
    CronetClientStream stream =
    when(factory.newBidirectionalStreamBuilder(
    return buffer;
    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(getFactory);
            false,
    Object annotation = new Object();
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
  public void streamFailedAfterTrailerReceived() {
    headers.put(":status", status);
    callback.onStreamReady(cronetStream);
  @SuppressWarnings("deprecation")

        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));



            urlCaptor.capture(), isA(BidirectionalStream.Callback.class), isA(Executor.class));
            false /* alwaysUsePut */,
    // Stream is ready.
    // Stream has already finished so OK status should be reported.
  public void streamSucceededWithGrpcError() {
  }
        false);
    when(factory.newBidirectionalStreamBuilder(


            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))
    }
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
            executor,
            "cronet",
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
        new UrlResponseInfoImpl(
    callback.setStream(clientStream);
    ((CronetClientStream.BidirectionalStreamCallback) callback).processTrailers(trailers(0));
    callback.setStream(stream);
    // Receive trailer
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
  public void streamFailedAfterTrailerAndEndOfStreamReceived() {
    Map<String, String> trailers = new HashMap<>();
  @Test
    CallOptions callOptions = CronetClientStream.withAnnotation(CallOptions.DEFAULT, annotation1);
    CronetException exception = mock(CronetException.class);

    callback.onCanceled(cronetStream, null);
    stream.start(clientListener);
    when(factory.newBidirectionalStreamBuilder(
        "application/grpc",
  }
import org.mockito.junit.MockitoJUnit;
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
  }
    UrlResponseInfo info =
        .thenReturn(builder);

            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))
    verify(factory)
  }
    verify(cronetStream, times(2)).write(isA(ByteBuffer.class), isA(Boolean.class));
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
    verify(clientListener, times(1)).messagesAvailable(isA(MessageProducer.class));
    WritableBuffer[] buffers = new WritableBuffer[5];
            executor,
        .newBidirectionalStreamBuilder(
        .newBidirectionalStreamBuilder(

 *     http://www.apache.org/licenses/LICENSE-2.0
  @Mock private CronetClientTransport transport;
        .newBidirectionalStreamBuilder(


        info,
  @Mock private StreamBuilderFactory factory;
    buffer.putInt(bytes.length);
            metadata,
    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());
  }
    verify(transport).finishStream(eq(clientStream), isA(Status.class));
  }
        false);
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
  @Test
        "test-trailer-value",
  public void idempotentMethod_usesHttpPut() {
        MethodDescriptor.<Void, Void>newBuilder()
import org.junit.runner.RunWith;
    // write call.
            "https://www.google.com:443",
    @SuppressWarnings("GuardedBy")
    callback.setStream(stream);
    verify(builder, times(4)).addHeader(any(String.class), any(String.class));
    // Receive response header
    verify(transport).finishStream(eq(clientStream), isA(Status.class));
    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());

        new UrlResponseInfoImpl(

    stream.start(clientListener);
  public void streamSucceeded() {
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
        "test-value", metadata.get(Metadata.Key.of("test-key", Metadata.ASCII_STRING_MARSHALLER)));
            eq("https://www.google.com:443"),
    verify(clientListener, times(0))
import static org.mockito.Mockito.mock;
    private final StreamBuilderFactory factory;
import java.util.HashMap;
            false);
    assertEquals(Status.DEADLINE_EXCEEDED.getCode(), status.getCode());
    callback.onWriteCompleted(cronetStream, null, fakeBuffer, false);
        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));
    callback.onReadCompleted(cronetStream, null, ByteBuffer.allocate(0), true);

        .newBidirectionalStreamBuilder(
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
  public void getUnaryRequest() {
            "https://www.google.com:443",
        .thenReturn(builder);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    // Receive response header
    verify(transport, times(1)).finishStream(eq(clientStream), statusCaptor.capture());
            false /* alwaysUsePut */,
            100,
    callback.setStream(stream);
            CallOptions.DEFAULT,
    when(getFactory.newBidirectionalStreamBuilder(
    // Receive cronet's endOfStream
    String[] requests = new String[5];
import static org.mockito.ArgumentMatchers.any;

import org.junit.Rule;
    Status status = statusCaptor.getValue();
 * Unless required by applicable law or agreed to in writing, software
            CallOptions.DEFAULT,
  }
            100,
        createMessageFrame("response".getBytes(StandardCharsets.UTF_8)),
    clientStream.transportState().transportReportStatus(Status.UNAVAILABLE, false, new Metadata());
    // halfClose will trigger sending.
import java.nio.ByteBuffer;
    // BidirectionalStream.read will not be called again after receiving endOfStream(empty buffer).
            transport,
import static org.mockito.ArgumentMatchers.isA;
}
import java.util.List;
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
    stream.writeMessage(new ByteArrayInputStream(msg));
    clientStream.abstractClientStreamSink().writeFrame(writableBuffer, false, true, 1);
    clientStream.transportState().transportReportStatus(Status.UNAVAILABLE, false, new Metadata());
  @Test
import org.mockito.Mock;
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
  public void withAnnotation() {
            callback,

    // Request one message
            getMethod,

    private CronetClientStream stream;
    verify(factory)
  @Test
import org.robolectric.RobolectricTestRunner;
  @Test
    clientStream.transportState().transportReportStatus(Status.UNAVAILABLE, false, new Metadata());

        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
    // finishStream calls transportReportStatus.
    callback.onFailed(cronetStream, info, exception);
    clientStream.request(2);
    // Receive trailer
        .newBidirectionalStreamBuilder(
            executor,
    callback.onReadCompleted(cronetStream, null, ByteBuffer.allocate(0), true);
    Status status = statusCaptor.getValue();
    CronetClientStream stream =
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
 * You may obtain a copy of the License at
    stream.start(clientListener);
            .setFullMethodName("/service/method")
  }
    Status status = statusCaptor.getValue();

            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))

    verify(factory)
    UrlResponseInfo info =
    Status status = statusCaptor.getValue();
    Object annotation2 = new Object();
        new UrlResponseInfoImpl(
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
    UrlResponseInfo info =
  public void reservedHeadersStripped() {
        .thenReturn(builder);
  public void reportTrailersWhenTrailersReceivedAfterReadClosed() {
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);

    for (int i = 0; i < 5; ++i) {
    verify(factory)
    callback.onResponseHeadersReceived(cronetStream, info);
        .newBidirectionalStreamBuilder(
    Metadata metadata = metadataCaptor.getValue();
    ByteBuffer buffer = ByteBuffer.allocate(1 + 4 + bytes.length);
  }
  private static ByteBuffer createMessageFrame(byte[] bytes) {
    // Read is not called until we receive the response header.
    when(getBuilder.build()).thenReturn(cronetStream);
            100,
  }
        new UrlResponseInfoImpl(
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
      buffers[i].write(requests[i].getBytes(StandardCharsets.UTF_8), 0, requests[i].length());
    verify(clientListener)
    verify(cronetStream, times(0)).write(isA(ByteBuffer.class), isA(Boolean.class));
    clientStream.start(clientListener);
    verify(builder).addHeader(GrpcUtil.USER_AGENT_KEY.name(), userAgent);
    // We still haven't built the stream or sent anything.
    verify(clientListener).headersRead(metadataCaptor.capture());
    verify(builder, times(0)).setHttpMethod(any(String.class));
import com.google.common.io.BaseEncoding;
    assertEquals(Status.UNAUTHENTICATED.getCode(), status.getCode());
 * limitations under the License.
    callback.onStreamReady(cronetStream);
        "application/grpc",
    callback.onStreamReady(cronetStream);
        .newBidirectionalStreamBuilder(
@Config(sdk = Build.VERSION_CODES.P)
    headers.put("content-type", "application/grpc");
 * you may not use this file except in compliance with the License.
    ArgumentCaptor<Metadata> trailerCaptor = ArgumentCaptor.forClass(Metadata.class);
  @Test
            transportTracer,
  }
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
    void setStream(CronetClientStream stream) {
    verify(transport).finishStream(eq(clientStream), isA(Status.class));
import io.grpc.internal.TransportTracer;
    verify(cronetStream, times(0)).write(isA(ByteBuffer.class), isA(Boolean.class));
            true,

            "https://www.google.com:443",
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    byte[] msg = "request".getBytes(StandardCharsets.UTF_8);
    assertEquals(

    callback.onResponseHeadersReceived(cronetStream, info);
    verify(clientListener, times(0))
    Object annotation1 = new Object();
 *

    callback.onResponseHeadersReceived(cronetStream, info);

import org.junit.Before;
    callback.onSucceeded(cronetStream, info);

    // All pending data has been sent. onWriteCompleted callback will not trigger any additional
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
    verify(cronetStream, times(2)).read(isA(ByteBuffer.class));
            executor,
    callback.onStreamReady(cronetStream);
    assertFalse(status.isOk());
    verify(builder, times(0)).addRequestAnnotation(isA(Object.class));
    // finishStream calls transportReportStatus.
import java.io.ByteArrayInputStream;
    assertEquals(
    callback.onResponseHeadersReceived(cronetStream, info);

  public void cancelStream() {
    verify(cronetStream, times(1)).write(isA(ByteBuffer.class), eq(true));
            isA(String.class), isA(BidirectionalStream.Callback.class), isA(Executor.class));
            transportTracer,
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
import static org.mockito.Mockito.atLeast;
            true,
    return new ArrayList<>(trailers.entrySet());
    Status status = statusCaptor.getValue();
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =

    @Override
            transport,
    verify(cronetStream, times(0)).write(isA(ByteBuffer.class), isA(Boolean.class));
        .thenReturn(getBuilder);
            false /* alwaysUsePut */,
  public void setUp() {

      assertNotNull(stream);
    when(factory.newBidirectionalStreamBuilder(
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
    verify(cronetStream, times(0)).write(isA(ByteBuffer.class), isA(Boolean.class));

            .build();

  @Test
    // Receive response header
            method,
  @Test
  @Test
  }
            .setRequestMarshaller(marshaller)
  }


  @Test
import static org.junit.Assert.assertNotNull;
            transport,

        .newBidirectionalStreamBuilder(

            StatsTraceContext.NOOP,
            isA(BidirectionalStream.Callback.class),
            transport,

        cronetStream,
  @Test

            StatsTraceContext.NOOP,
        .thenReturn(builder);
            executor,
import io.grpc.internal.StreamListener.MessageProducer;
            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))
            false);
import io.grpc.Metadata;
            "https://www.google.com/service/method",
import org.chromium.net.impl.UrlResponseInfoImpl;
  public void reportTrailersWhenTrailersReceivedBeforeReadClosed() {
        new CronetClientStream(
            "cronet",
  CronetClientStream clientStream;
        new CronetClientStream(
            true);
    }
            method,
  private Metadata metadata = new Metadata();
import java.nio.Buffer;
            true,
import static org.mockito.Mockito.when;
            100,
    callback.onResponseHeadersReceived(cronetStream, info);
    verify(getFactory, times(0))
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
            callback,
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
    clientStream.abstractClientStreamSink().writeFrame(null, true, true, 1);
    stream.start(clientListener);
            callback,

    verify(clientListener, times(1)).messagesAvailable(isA(MessageProducer.class));

    callback.onResponseHeadersReceived(cronetStream, info);

  @Test
    verify(cronetStream).start();
        .newBidirectionalStreamBuilder(
        mock(BidirectionalStream.Builder.class);
    BidirectionalStream.Builder builder =

    // 5 writes are called.
    when(factory.newBidirectionalStreamBuilder(
            transportTracer,
        new UrlResponseInfoImpl(
import io.grpc.internal.StatsTraceContext;
    trailers.put("test-trailer-key", "test-trailer-value");
    // Verify recevied headers.
 *
            StatsTraceContext.NOOP,
  @Test
  }
  private MethodDescriptor.Marshaller<Void> marshaller = TestMethodDescriptors.voidMarshaller();
    ArgumentCaptor<ByteBuffer> bufferCaptor = ArgumentCaptor.forClass(ByteBuffer.class);
    Map<String, String> headers = new HashMap<>();
    callback.onReadCompleted(cronetStream, null, ByteBuffer.allocate(0), true);
  private static List<Map.Entry<String, String>> responseHeader(String status) {
    verify(cronetStream, times(1)).write(isA(ByteBuffer.class), isA(Boolean.class));
            callback,
        new CronetClientStream(

        "https://www.google.com/service/method?" + BaseEncoding.base64().encode(msg),
        new CronetClientStream(
  public void read() {
  }
            executor,
    verify(builder).addRequestAnnotation(annotation);
    headers.put("test-key", "test-value");
    // Stream should be built with request payload in the header.
    verify(cronetStream, times(2)).flush();
    verify(factory)
  private static List<Map.Entry<String, String>> trailers(int status) {
            "cronet",
    Metadata.Key<String> userKey = Metadata.Key.of("user-key", Metadata.ASCII_STRING_MARSHALLER);
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
  private final Object lock = new Object();

import io.grpc.internal.ClientStreamListener;
            true /* alwaysUsePut */,
  private final Executor executor = Runnable::run;
            executor,
    verify(clientListener)
            .setSafe(true)
            callOptions,
    verify(factory)
    headers.put(GrpcUtil.USER_AGENT_KEY, "to-be-removed");
    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(factory);
  public void streamFailedAfterResponseHeaderReceived() {
            false /* alwaysUsePut */,
    CronetException exception = mock(CronetException.class);
    UrlResponseInfo info =
    verify(cronetStream, times(1)).flush();
import org.mockito.ArgumentCaptor;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    // Nothing happens and stream fails
    verify(builder).addHeader(userKey.name(), "user-value");
            false /* alwaysUsePut */,
 */
  }
    verify(clientListener)
    verify(builder).setHttpMethod("PUT");
            userAgent,

    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    CronetWritableBufferAllocator allocator = new CronetWritableBufferAllocator();
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
    callback.onResponseHeadersReceived(cronetStream, info);
        metadata.get(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER)));
  @Test
    // At least content type and trailer headers are set.
    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());
    verify(clientListener)

  public void startStream() {
    // Verify trailer
    // Receive response header

            metadata,
            false);
    verify(builder).setHttpMethod("PUT");
    // addRequestAnnotation should only be called when we explicitly add the CRONET_ANNOTATION_KEY
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
    verify(builder).addRequestAnnotation(annotation1);
    Metadata headers = new Metadata();
        .thenReturn(builder);
import org.chromium.net.UrlResponseInfo;
        mock(BidirectionalStream.Builder.class);
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
            callback,
  @Test
    verify(cronetStream, times(1)).flush();
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
            .setIdempotent(true)
        createMessageFrame("response1".getBytes(StandardCharsets.UTF_8)),
    verify(cronetStream, times(2)).flush();
    ((CronetClientStream.BidirectionalStreamCallback) callback)
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
import io.grpc.testing.TestMethodDescriptors;
import org.chromium.net.CronetException;
    verify(cronetStream, times(0)).read(isA(ByteBuffer.class));

    CronetWritableBufferAllocator allocator = new CronetWritableBufferAllocator();

  }
        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));
    writableBuffer.write(request.getBytes(StandardCharsets.UTF_8), 0, request.length());
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
        new CronetClientStream(
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
            "https://www.google.com:443",

    trailers.put("grpc-status", String.valueOf(status));
    verify(cronetStream, times(2)).read(isA(ByteBuffer.class));
    // Report trailer but not endOfStream.
        trailers.get(Metadata.Key.of("test-trailer-key", Metadata.ASCII_STRING_MARSHALLER)));
    ((Buffer) buffer).position(request.length());

        new UrlResponseInfoImpl(
 * distributed under the License is distributed on an "AS IS" BASIS,
    // Send the first data frame.
      clientStream.abstractClientStreamSink().writeFrame(buffers[i], false, i == 2 || i == 4, 1);
            StatsTraceContext.NOOP,

    callback.onWriteCompleted(cronetStream, null, fakeBuffer, false);

            metadata,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(Status.UNAUTHENTICATED.getCode(), status.getCode());
    CronetClientStream stream =
    assertEquals(Status.OK.getCode(), status.getCode());
    verify(builder).addRequestAnnotation(annotation2);
  @Test
  }
    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(factory);
    // Cancel the stream
  @Mock private BidirectionalStream cronetStream;
    callback.setStream(stream);
            eq(executor));
            CallOptions.DEFAULT,
    assertEquals(
    // BidirectionalStream.write is not called because stream is not ready yet.

    clientStream.abstractClientStreamSink().writeFrame(null, true, true, 1);
    // 5 onWriteCompleted callbacks for previous writes.
 * Copyright 2016 The gRPC Authors
    ArgumentCaptor<String> urlCaptor = ArgumentCaptor.forClass(String.class);
  }
    verify(clientListener, times(1)).messagesAvailable(isA(MessageProducer.class));
    when(builder.build()).thenReturn(cronetStream);
    verify(factory)
  public void addCronetRequestAnnotation_deprecated() {
            transportTracer,
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
    verify(factory)
    // We will not create BidirectionalStream until we have the full request.
            .setType(MethodDescriptor.MethodType.UNARY)
    callback.onFailed(cronetStream, info, exception);
        .newBidirectionalStreamBuilder(
    verify(factory)
    assertEquals(
    BidirectionalStream.Builder getBuilder =

    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
    callback.onWriteCompleted(cronetStream, null, buffer, false);
    callback.setStream(stream);
    CronetClientStream stream =
            idempotentMethod,
    verify(cronetStream, times(1)).read(isA(ByteBuffer.class));
        new CronetClientStream(
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
    clientStream.transportState().transportReportStatus(Status.UNAVAILABLE, false, new Metadata());


            lock,
    verify(cronetStream, times(5)).write(isA(ByteBuffer.class), eq(false));
import java.util.ArrayList;
    SetStreamFactoryRunnable(StreamBuilderFactory factory) {
    trailers.put("content-type", "application/grpc");
    Metadata trailers = trailerCaptor.getValue();
        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));
import android.os.Build;
            new ArrayList<>(), 200, "", responseHeader("200"), false, "", "", 0);
import io.grpc.cronet.CronetChannelBuilder.StreamBuilderFactory;
import io.grpc.internal.GrpcUtil;
    verify(cronetStream, times(2)).read(isA(ByteBuffer.class));
            transportTracer,
    verify(builder).addHeader("te", GrpcUtil.TE_TRAILERS);
    clientStream.request(2);
    callback.onReadCompleted(cronetStream, info, ByteBuffer.allocate(0), true);
import java.util.Map;
            "cronet",
import io.grpc.internal.WritableBuffer;
    clientStream.request(1);
    verify(factory)
            method,
    callback.onStreamReady(cronetStream);
            .setResponseMarshaller(marshaller)
        .newBidirectionalStreamBuilder(

import org.chromium.net.BidirectionalStream;
    UrlResponseInfo info =
    MethodDescriptor<?, ?> getMethod =
            transportTracer,

    CronetException exception = mock(CronetException.class);

    UrlResponseInfo info =
    BidirectionalStream.Callback callback = callbackCaptor.getValue();
            transport,
  private static class SetStreamFactoryRunnable implements Runnable {
  }
    MethodDescriptor<?, ?> idempotentMethod = method.toBuilder().setIdempotent(true).build();

    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(factory);
    verify(getFactory)
    CronetClientStream stream =

    // Receive trailer first
        .thenReturn(builder);
    stream.start(clientListener);
    verify(transport).finishStream(eq(clientStream), isA(Status.class));
    callOptions = CronetClientStream.withAnnotation(callOptions, annotation2);
  private final TransportTracer transportTracer = TransportTracer.getDefaultFactory().create();
    headers.put(GrpcUtil.TE_HEADER, "to-be-removed");
            lock,
    // to CallOptions.
import io.grpc.MethodDescriptor;
    // Receive trailer
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
    // Stream has already finished so OK status should be reported.
    Status status = statusCaptor.getValue();
  public void streamFailed() {

        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
    // Send end of stream. write will be immediately called since stream is ready.
    return new ArrayList<>(headers.entrySet());
    ((Buffer) fakeBuffer).position(8);
    headers.put(userKey, "user-value");
        .newBidirectionalStreamBuilder(
    verify(cronetStream, times(1)).read(isA(ByteBuffer.class));
        .newBidirectionalStreamBuilder(
            "cronet",
    // Create 5 frames to send.
    callback.onReadCompleted(
            lock,
    callback.onReadCompleted(
    stream.halfClose();
    verify(getBuilder).setHttpMethod("GET");
    Status status = statusCaptor.getValue();
    // Verify recevied headers.
    callback.onWriteCompleted(cronetStream, null, fakeBuffer, false);
        trailers.get(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER)));


      requests[i] = "request" + i;
    callback.onFailed(cronetStream, null, exception);
            CallOptions.DEFAULT,
import org.junit.Test;
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
            100,
    verify(clientListener)
    assertEquals(Status.PERMISSION_DENIED.getCode(), status.getCode());
    // finishStream calls transportReportStatus.
    UrlResponseInfo info =
    String userAgent = "cronet";
    SetStreamFactoryRunnable callback = new SetStreamFactoryRunnable(factory);
        .closed(statusCaptor.capture(), isA(RpcProgress.class), isA(Metadata.class));
    callback.onWriteCompleted(cronetStream, null, fakeBuffer, false);

import io.grpc.Status;

    }
    verify(getFactory, times(0))
  public void write() {
        urlCaptor.getValue());
    BidirectionalStream.Builder builder =
    when(builder.build()).thenReturn(cronetStream);

    stream.start(clientListener);
    verify(builder).addHeader(GrpcUtil.CONTENT_TYPE_KEY.name(), GrpcUtil.CONTENT_TYPE_GRPC);
            metadata,
        .newBidirectionalStreamBuilder(
    ((CronetClientStream.BidirectionalStreamCallback) callback)
            isA(String.class), callbackCaptor.capture(), isA(Executor.class));
        .processTrailers(trailers(Status.UNAUTHENTICATED.getCode().value()));
            StatsTraceContext.NOOP,
        new CronetClientStream(
            100,
    when(builder.build()).thenReturn(cronetStream);
    // Verify error status.
    ByteBuffer buffer = bufferCaptor.getValue();
    // Send endOfStream
import io.grpc.internal.ClientStreamListener.RpcProgress;
    callback.onWriteCompleted(cronetStream, null, fakeBuffer, false);
            any(String.class), any(BidirectionalStream.Callback.class), any(Executor.class)))
    verify(factory)

import org.mockito.junit.MockitoRule;
    String request = "request";
    StreamBuilderFactory getFactory = mock(StreamBuilderFactory.class);
      this.stream = stream;
