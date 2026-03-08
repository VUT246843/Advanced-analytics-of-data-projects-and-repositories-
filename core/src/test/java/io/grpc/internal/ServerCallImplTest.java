  @Test

  @Test

    Attributes attributes = Attributes.newBuilder()
      MethodDescriptor.<Long, Long>newBuilder()

    call.setOnReadyThreshold(10);
    } catch (IllegalStateException expected) {
          .setFullMethodName("service/method")
      MethodDescriptor.<Long, Long>newBuilder()
    assertFalse(call.isCancelled());
    assertNull(context.cancellationCause());
    verify(callListener).onComplete();
        tracer, PerfMark.createTag());
    assertEquals(0, before.callsStarted);
    when(stream.getAttributes()).thenReturn(attributes);
import io.grpc.ServerCall;
import org.mockito.ArgumentCaptor;
    assertFalse(call.isReady());
        DecompressorRegistry.getDefaultInstance(),
  }
  @Test

  @Test
    // canceling the call should short circuit future halfClosed() calls.
          .build();
    ServerStreamListenerImpl<Long> streamListener =
        () -> call.sendMessage(1234L));
    verify(callListener).onMessage(1234L);
    verify(stream).writeHeaders(headers, false);
  public void streamListener_unexpectedRuntimeException() {
    verify(callListener).onReady();
        serverCallTracer,
    IllegalStateException e = assertThrows(IllegalStateException.class,
  public void callTracer_failure() {
  public void sendMessage_serverSendsOne_closeOnSecondCall_appRunToCompletion_unary() {
    streamListener.closed(Status.CANCELLED);
  }
  }
    final String description = "test description";
  public void sendMessage_failsIfheadersUnsent() {
    serverCall.sendMessage(1L);
          .setType(MethodType.UNARY)
    verify(stream).writeHeaders(headers, false);

  private Context.CancellableContext context;
    ServerStreamListenerImpl<Long> streamListener =
        PerfMark.createTag());
        PerfMark.createTag());
    when(stream.getAttributes()).thenReturn(null);
      MethodDescriptor<Long, Long> method) {
      assertEquals(1, after.callsFailed);


import io.grpc.Status;
    when(stream.getAuthority()).thenReturn("fooapi.googleapis.com");
      assertEquals(1, after.callsSucceeded);
  }


  @Test


        DecompressorRegistry.getDefaultInstance(), CompressorRegistry.getDefaultInstance(),

        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
    sendMessage_serverSendsOne_closeOnSecondCall(UNARY_METHOD);
    ServerStats after = afterBuilder.build();
    sendMessage_serverSendsOne_closeOnSecondCall_appRunToCompletion(UNARY_METHOD);
import io.grpc.internal.ServerCallImpl.ServerStreamListenerImpl;
import org.junit.Test;
    serverCall.close(Status.OK, new Metadata());
        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
package io.grpc.internal;
  }
        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
  }
    verify(callListener).onHalfClose();
  }
}
        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
    assertEquals(ServerCallImpl.TOO_MANY_RESPONSES, statusCaptor.getValue().getDescription());
    // required boilerplate
    Metadata headers = new Metadata();

        () -> call.sendHeaders(headers));
    assertThat(e).hasMessageThat().isEqualTo("sendHeaders has already been called");
      return new ByteArrayInputStream(value.toString().getBytes(UTF_8));
  }
        DecompressorRegistry.getDefaultInstance(),
    call.sendHeaders(new Metadata());
    assertTrue(context.isCancelled());
  @Test

    serverCall.sendMessage(1L);
      MethodDescriptor<Long, Long> method) {

  @Test
    // App runs to completion but everything is ignored
  public void getAuthority() {
    call.sendHeaders(new Metadata());

    call.sendMessage(1234L);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
    @Override
 * Copyright 2015 The gRPC Authors
      } catch (Exception e) {
import org.junit.Rule;
          .build();
    assertEquals(Status.Code.INTERNAL, statusCaptor.getValue().getCode());
    Metadata headers = new Metadata();

  @Test
  }
import static org.mockito.Mockito.doThrow;
  }
    // The call considers cancellation to be an exceptional situation so it should
import static org.mockito.Mockito.when;


    ServerStreamListenerImpl<Long> streamListener =
  private static class LongMarshaller implements Marshaller<Long> {

import io.grpc.Attributes;
 * Unless required by applicable law or agreed to in writing, software
  }
  @Test

  }

    serverCall.sendHeaders(new Metadata());
  private void sendMessage_serverSendsOne_closeOnSecondCall(

  public void sendMessage_serverSendsOne_closeOnSecondCall_appRunToCompletion_clientStreaming() {
  }
  }
import java.io.InputStreamReader;
          .setResponseMarshaller(new LongMarshaller())
    call.sendHeaders(headers);

  public void getNullAuthority() {


        .when(callListener)
  }
 * You may obtain a copy of the License at


    ServerStreamListenerImpl<Long> streamListener =
    assertNull(call.getAuthority());
    verify(stream).cancel(isA(Status.class));
    streamListener.halfClosed();
        CompressorRegistry.getDefaultInstance(),


    verify(stream, times(1)).cancel(any(Status.class));
    call.setMessageCompression(true);


  @Test
  public void sendMessage_serverSendsOne_closeOnSecondCall_unary() {
  @Test
        requestHeaders,
        .onMessage(any(Long.class));
  @Test
  }


  }
import static org.mockito.Mockito.times;
 *
    call.request(10);
    verify(callListener).onReady();
    when(stream.isReady()).thenReturn(true);
    public InputStream stream(Long value) {
    call.sendHeaders(new Metadata());
    context = Context.ROOT.withCancellation();
        method,
  @Test
 *
        () -> call.sendMessage(1234L));

    verify(callListener).onHalfClose();
    headers.put(CONTENT_LENGTH_KEY, "123");
    Metadata headers = new Metadata();
    streamListener.messagesAvailable(new SingleMessageProducer(UNARY_METHOD.streamRequest(1234L)));

    verify(callListener).onCancel();
    callTracer0(Status.UNKNOWN);
  private final CallTracer serverCallTracer = CallTracer.getDefaultFactory().create();
  public void request() {

import static org.junit.Assert.assertEquals;

import org.mockito.junit.MockitoRule;

    verify(callListener).onMessage(1234L);

    ServerStats before = beforeBuilder.build();
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

  private final Metadata requestHeaders = new Metadata();
        throw new RuntimeException(e);
  @Test
    callTracer0(Status.OK);

  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    call = new ServerCallImpl<>(stream, UNARY_METHOD, requestHeaders, context,
import static io.grpc.internal.GrpcUtil.CONTENT_LENGTH_KEY;

    tracer.updateBuilder(beforeBuilder);
        stream,

        stream,
  public void sendHeader_firstCall() {

  private static final MethodDescriptor<Long, Long> UNARY_METHOD =

    ServerStats.Builder afterBuilder = new ServerStats.Builder();
    call.close(Status.OK, new Metadata());

  public void setUp() {

  @Mock private ServerStream stream;
    }
  private void sendMessage_serverSendsOne_closeOnSecondCall_appRunToCompletion(
          .setRequestMarshaller(new LongMarshaller())
import static org.junit.Assert.assertThrows;
    // canceling the call should short circuit future halfClosed() calls.
  @Test
  public void streamListener_onReady_onlyOnce() {

  public void sendMessage_serverSendsOne_closeOnSecondCall_clientStreaming() {

    IllegalStateException e = assertThrows(IllegalStateException.class,
    // canceling the call should short circuit future halfClosed() calls.


  @Test
    call.sendMessage(1234L);
  @Test
    final Metadata metadata = new Metadata();
    @Override
    }
    serverCall.sendMessage(1L);
import org.junit.runners.JUnit4;
import static org.mockito.ArgumentMatchers.any;
  }

    }
import static org.junit.Assert.assertNull;
import io.grpc.MethodDescriptor.Marshaller;
  public void serverSendsOne_canErrorWithoutResponse() {
        requestHeaders,
    assertEquals("fooapi.googleapis.com", call.getAuthority());
import io.grpc.InternalChannelz.ServerStats;
/*


import java.io.InputStream;
        requestHeaders,
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    assertThat(e).hasMessageThat().isEqualTo("unexpected exception");

    assertNull(headers.get(CONTENT_LENGTH_KEY));
    verify(stream).setMessageCompression(true);
    streamListener.closed(Status.CANCELLED);

    assertThat(e).hasMessageThat().isEqualTo("sendHeaders has not been called");

    CallTracer tracer = CallTracer.getDefaultFactory().create();

    assertEquals(1, after.callsStarted);
    ServerCallImpl<Long, Long> serverCall = new ServerCallImpl<>(
  @Test
    doThrow(new RuntimeException("unexpected exception"))
        serverCallTracer,
 *     http://www.apache.org/licenses/LICENSE-2.0
          .setResponseMarshaller(new LongMarshaller())
    streamListener.closed(Status.CANCELLED);
  }
        DecompressorRegistry.getDefaultInstance(), CompressorRegistry.getDefaultInstance(),
          .setFullMethodName("service/method")
  }
  public void streamListener_messageRead() {
  @Test
import static org.junit.Assert.fail;
        serverCallTracer, PerfMark.createTag());
    call.sendHeaders(new Metadata());
import io.grpc.Context;
      }
    assertThat(e).hasMessageThat().isEqualTo("call is closed");
    InputStream inputStream = UNARY_METHOD.streamRequest(1234L);

  public void isReady() {
    streamListener.messagesAvailable(new SingleMessageProducer(UNARY_METHOD.streamRequest(1234L)));
import com.google.common.io.CharStreams;
    verify(stream).getAttributes();
    IllegalStateException e = assertThrows(IllegalStateException.class,
  public void setOnReadyThreshold() {
  @Test

  private void serverSendsOne_okFailsOnMissingResponse(
import static org.mockito.ArgumentMatchers.isA;
  @Test
import static java.nio.charset.StandardCharsets.UTF_8;
  }
import org.mockito.Mock;
    verify(stream, times(1)).writeMessage(any(InputStream.class));
  }
    doThrow(new RuntimeException("bad")).when(stream).writeMessage(isA(InputStream.class));
    streamListener.messagesAvailable(new SingleMessageProducer(UNARY_METHOD.streamRequest(1234L)));
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  public void sendMessage_closesOnFailure() {
    sendMessage_serverSendsOne_closeOnSecondCall_appRunToCompletion(CLIENT_STREAMING_METHOD);
 */
    IllegalStateException e = assertThrows(IllegalStateException.class,
 * limitations under the License.
import io.grpc.DecompressorRegistry;
    streamListener.onReady();
  public void serverSendsOne_okFailsOnMissingResponse_clientStreaming() {
  }
    SingleMessageProducer producer = new SingleMessageProducer(inputStream);
    verify(stream).request(10);
  private ServerCallImpl<Long, Long> call;
    assertEquals(SecurityLevel.NONE, call.getSecurityLevel());

        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
    serverCall.sendMessage(1L);
    assertEquals(ServerCallImpl.MISSING_RESPONSE, statusCaptor.getValue().getDescription());

    when(stream.getAuthority()).thenReturn(null);

import static com.google.common.truth.Truth.assertThat;
  }
    ServerStreamListenerImpl<Long> streamListener =
    if (status.isOk()) {

  private void callTracer0(Status status) {
  public void sendHeader_contentLengthDiscarded() {
import static org.junit.Assert.assertNotNull;
  @Test
    public Long parse(InputStream stream) {
    serverCall.close(Status.OK, new Metadata());
  @Test
  @Test
import static org.mockito.ArgumentMatchers.same;
    ServerStreamListenerImpl<Long> streamListener =
    streamListener.closed(Status.OK);
    assertThat(e).hasMessageThat().isEqualTo("call is closed");
  }
    ServerStreamListenerImpl<Long> streamListener =
    call = new ServerCallImpl<>(stream, UNARY_METHOD, requestHeaders, context,
  public void streamListener_halfClosed_onlyOnce() {
  }
  public void streamListener_messageRead_onlyOnce() {
        CompressorRegistry.getDefaultInstance(),

import org.junit.runner.RunWith;
  public void streamListener_closedCancelled() {
import io.grpc.SecurityLevel;
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
        CompressorRegistry.getDefaultInstance(),
    streamListener.onReady();
    serverCall.sendMessage(1L);
  @Test

  @Test
  private static final MethodDescriptor<Long, Long> CLIENT_STREAMING_METHOD =
    call.sendHeaders(new Metadata());
import io.grpc.Metadata;
        () -> call.sendHeaders(headers));
    streamListener.onReady();
  public void getNullSecurityLevel() {
    verify(stream).setOnReadyThreshold(10);
import java.io.ByteArrayInputStream;
  @Mock private ServerCall.Listener<Long> callListener;
    RuntimeException e = assertThrows(RuntimeException.class,
    verify(stream).getAttributes();
    tracer.updateBuilder(afterBuilder);
  }
  @Test
    try {
    assertTrue(call.isReady());
    call.close(Status.CANCELLED, new Metadata());
    verify(stream, times(1)).writeMessage(any(InputStream.class));
 * See the License for the specific language governing permissions and
    verify(stream).getAuthority();
    verify(stream, times(1)).cancel(statusCaptor.capture());
    call.sendHeaders(headers);

    call.close(Status.CANCELLED, new Metadata());

  public void setMessageCompression() {
    // end: required boilerplate
import io.perfmark.PerfMark;
        stream,
    serverSendsOne_okFailsOnMissingResponse(CLIENT_STREAMING_METHOD);
@RunWith(JUnit4.class)
public class ServerCallImplTest {
  }
        PerfMark.createTag());
    streamListener.closed(Status.CANCELLED);
        DecompressorRegistry.getDefaultInstance(),
  }
  }
    verify(stream, times(1)).close(same(status), same(metadata));
    assertNotNull(context.cancellationCause());
  @Test
        context,
 *
    serverCall.sendHeaders(new Metadata());
  }
  @Test
    ServerStats.Builder beforeBuilder = new ServerStats.Builder();
  @Test

    streamListener.halfClosed();
    streamListener.halfClosed();
  public void streamListener_closedOk() {
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
          .setType(MethodType.UNARY)
  }
  }
      try {
        method,
  public void streamListener_halfClosed() {
    } else {
        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
    verify(stream, times(1)).writeMessage(any(InputStream.class));
  }
    assertEquals(SecurityLevel.INTEGRITY, call.getSecurityLevel());
    }
import org.junit.Before;
  public void sendHeader_failsOnSecondCall() {
import static org.mockito.Mockito.verify;
    ServerCallImpl<Long, Long> serverCall = new ServerCallImpl<>(

    // not be cancelled with an OK status.
    verify(stream, times(1)).cancel(statusCaptor.capture());
        method,
    Metadata headers = new Metadata();
  }
import io.grpc.MethodDescriptor.MethodType;
  @Test

      // noop
  }
    final Status status = Status.RESOURCE_EXHAUSTED.withDescription(description);
    ServerCallImpl<Long, Long> serverCall = new ServerCallImpl<>(
import io.grpc.MethodDescriptor;
    call.close(status, new Metadata());
    verify(stream).writeMessage(isA(InputStream.class));
        context,
  public void getSecurityLevel() {
          .setRequestMarshaller(new LongMarshaller())


        return Long.parseLong(CharStreams.toString(new InputStreamReader(stream, UTF_8)));
    assertEquals(Status.Code.INTERNAL, statusCaptor.getValue().getCode());
      fail("calling a second time should still cause an error");
  @Before
import static org.mockito.Mockito.never;
  @Test
        () -> streamListener.messagesAvailable(producer));
  @Test
import org.mockito.junit.MockitoJUnit;

      serverCall.close(Status.OK, new Metadata());

import io.grpc.CompressorRegistry;
  public void sendMessage_failsOnClosed() {
    serverSendsOne_okFailsOnMissingResponse(UNARY_METHOD);
        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);

    // trying to send a second message causes gRPC to close the underlying stream
  public void streamListener_onReady() {
    assertTrue(context.isCancelled());
  public void sendMessage() {
    sendMessage_serverSendsOne_closeOnSecondCall(CLIENT_STREAMING_METHOD);
  public void sendHeader_failsOnClosed() {
  }
    call.close(status, metadata);
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.INTEGRITY).build();
    verify(stream, never()).close(any(Status.class), any(Metadata.class));
  public void serverSendsOne_okFailsOnMissingResponse_unary() {
        context,
        new ServerCallImpl.ServerStreamListenerImpl<>(call, callListener, context);
    verify(stream).getAuthority();


    call.sendMessage(123L);

  }

  @Test
  public void callTracer_success() {
    assertEquals(0, before.lastCallStartedNanos);
    ServerStreamListenerImpl<Long> streamListener =
      MethodDescriptor<Long, Long> method) {
        serverCallTracer,
 * you may not use this file except in compliance with the License.

    ServerStreamListenerImpl<Long> streamListener =
