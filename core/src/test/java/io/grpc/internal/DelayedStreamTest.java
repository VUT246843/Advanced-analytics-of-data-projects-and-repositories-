 * You may obtain a copy of the License at
    callMeMaybe(stream.setStream(mock(ClientStream.class)));
      public void onReady() {
    inOrder.verify(listener).onReady();
    inOrder.verify(realStream).writeMessage(same(message));
    verifyNoMoreInteractions(listener);
  }
    stream.halfClose();
    InOrder inOrder = inOrder(realStream);
 */
    verify(realStream).request(2);
  }
        @Override

    }));
    verify(realStream, times(2)).isReady();
    stream.writeMessage(message);
    InputStream message = mock(InputStream.class);
    inOrder.verify(realStream).setCompressor(any(Compressor.class));
import static com.google.common.truth.Truth.assertThat;
    stream.optimizeForDirectExecutor();
    stream.start(listener);

    stream.start(listener);
    stream.request(1);
  @Test
    verify(listener).closed(status, RpcProgress.PROCESSED, trailers);
    callMeMaybe(stream.setStream(realStream));
    stream.cancel(Status.CANCELLED);
  }
        onReadyCalled = true;
  }
import static org.mockito.Mockito.times;
    delayedListener.messagesAvailable(producer);

import org.mockito.stubbing.Answer;
    ClientStreamListener delayedListener = listenerCaptor.getValue();

  @Test
    stream.setCompressor(mock(Compressor.class));
  @Test
import java.util.concurrent.TimeUnit;
      }
  }
    final InOrder inOrder = inOrder(listener);
    final Status status = Status.UNKNOWN.withDescription("unique status");
import org.junit.runners.JUnit4;

    verify(realStream).halfClose();
    inOrder.verify(realStream).setMaxOutboundMessageSize(10);
    stream.setCompressor(mock(Compressor.class));
  public void startThenSetStreamThenCancelled() {
      public boolean isReady() {
 *
    listenerCaptor.getValue().onReady();
import io.grpc.Codec;
    stream.setMessageCompression(false);
    verify(realStream).start(any(ClientStreamListener.class));
import io.grpc.internal.ClientStreamListener.RpcProgress;
  @Test
    verify(realStream).request(1);
    stream.halfClose();
    final InputStream message1 = mock(InputStream.class);
import static org.junit.Assert.assertNotNull;
 * {@link ClientCallImpl} so we don't check it here.
    stream.start(listener);
  public void cancelThenSetStream() {
    stream.setDecompressorRegistry(DecompressorRegistry.emptyInstance());
    verifyNoMoreInteractions(realStream);
    assertTrue(stream.isReady());
import static org.mockito.ArgumentMatchers.eq;
    stream.start(listener);

    verify(listener).onReady();
/**
    Runnable runnable = stream.setStream(realStream);
    stream.setDecompressorRegistry(DecompressorRegistry.getDefaultInstance());
import static org.mockito.Mockito.doAnswer;
    verify(realStream).setMessageCompression(false);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    callMeMaybe(runnable);
    final Metadata trailers = new Metadata();
  }
        Attributes.newBuilder().set(Attributes.Key.<String>create("fakeKey"), "fakeValue").build();
  }
    delayedListener.headersRead(headers);
    final Metadata headers = new Metadata();
import io.grpc.internal.SingleMessageProducer;
    stream.writeMessage(message);
    callMeMaybe(stream.setStream(realStream));


import java.io.InputStream;
    stream.setMaxOutboundMessageSize(10);
    stream.flush();
    assertEquals(Attributes.EMPTY, stream.getAttributes());
    stream.start(listener);

    stream.start(listener);

    inOrder.verify(realStream).getAttributes();

      @Override
  @Captor private ArgumentCaptor<ClientStreamListener> listenerCaptor;
    inOrder.verify(realStream).flush();
    InsightBuilder insight = new InsightBuilder();
    verify(realStream).request(1);
  public void setStreamTwice() {
import org.mockito.ArgumentCaptor;
  @Rule
  }
    stream.writeMessage(message);
import static org.mockito.Mockito.verify;
import io.grpc.Attributes;
import io.grpc.Status;
    callMeMaybe(stream.setStream(new NoopClientStream() {
    stream.appendTimeoutInsight(insight);
    inOrder.verify(listener).onReady();
        passedListener.messagesAvailable(producer1);
    callMeMaybe(stream.setStream(realStream));
    assertNull(stream.setStream(realStream));
  }
    callMeMaybe(stream.setStream(realStream));
    when(realStream.getAttributes()).thenReturn(attributes);
  public void appendTimeoutInsight_realStreamSet() {
    inOrder.verify(realStream).setMaxInboundMessageSize(10);
  }
    callMeMaybe(stream.setStream(realStream));
    }));

  @Test
    stream.setAuthority(authority);
    stream.request(2);
import static org.mockito.Mockito.never;
    delayedListener.onReady();
    verify(realStream).setDecompressorRegistry(DecompressorRegistry.getDefaultInstance());
import static org.junit.Assert.assertNull;
    stream.cancel(Status.CANCELLED);
    inOrder.verify(realStream).request(1);
import static org.mockito.ArgumentMatchers.any;
      public void start(ClientStreamListener passedListener) {
    stream.start(listener);
    inOrder.verify(realStream).setDecompressorRegistry(any(DecompressorRegistry.class));
    verify(realStream, never()).isReady();
    stream.setMaxInboundMessageSize(10);

    verifyNoMoreInteractions(realStream);
      @Override
    assertNotNull(runnable);


  }
/*
  @Mock private ClientStream realStream;

import static org.junit.Assert.assertEquals;
    stream.start(listener);
  @Test
    verify(listener).headersRead(headers);
  }

    inOrder.verify(listener).messagesAvailable(producer2);
  @Test
    final InputStream message2 = mock(InputStream.class);
  @Test
    verify(realStream).cancel(same(Status.CANCELLED));
    inOrder.verify(realStream).setDecompressorRegistry(any(DecompressorRegistry.class));
    verify(realStream, times(2)).flush();
      }
  @Test
  public void appendTimeoutInsight_notStarted() {
import org.mockito.junit.MockitoRule;
    stream.cancel(status);
    when(realStream.isReady()).thenReturn(true);

    Runnable runnable = stream.setStream(realStream);
    stream.setFullStreamDecompression(false);
  @Test
}
    verifyNoMoreInteractions(realStream);
    Attributes attributes =

    final Status status = Status.UNKNOWN.withDescription("unique status");
    callMeMaybe(runnable);
    verify(listener).messagesAvailable(producer);
    callMeMaybe(stream.setStream(realStream));
    verify(realStream).start(same(listener));


    final SingleMessageProducer producer1 = new SingleMessageProducer(message1);
          insight.appendKeyValue("remote_addr", "127.0.0.1:443");
    callMeMaybe(stream.setStream(realStream));
    verify(realStream).cancel(same(Status.CANCELLED));
    stream.appendTimeoutInsight(insight);
    assertThat(insight.toString()).matches("\\[test_op_delay=[0-9]+ns\\, was_still_waiting]");
  @Test
  }
    callMeMaybe(stream.setStream(realStream));
    stream.cancel(Status.CANCELLED);
        // This call to the listener should end up being delayed.
    callMeMaybe(stream.setStream(realStream));
import static org.mockito.Mockito.verifyNoMoreInteractions;


  @Test
    verify(realStream).setMessageCompression(false);
    stream.start(listener);
    inOrder.verify(realStream).start(any(ClientStreamListener.class));
import static org.mockito.ArgumentMatchers.same;
    doAnswer(new Answer<Void>() {
    stream.setAuthority("auth");
    stream.setFullStreamDecompression(false);

 * Copyright 2015 The gRPC Authors
    stream.start(listener);
    stream.start(listener);
    stream.flush();
  public void setStream_isReady() {

    assertFalse(stream.isReady());
  @Test(expected = IllegalStateException.class)
    inOrder.verify(realStream).setDeadline(any(Deadline.class));
    stream.start(listener);
    assertFalse(stream.isReady());
import static org.mockito.Mockito.when;
    inOrder.verify(realStream).setAuthority("auth");
    InOrder inOrder = inOrder(realStream);
    stream.setMessageCompression(false);
    stream.writeMessage(message);


import static org.mockito.Mockito.mock;
  @Test
    Status status = Status.CANCELLED.withDescription("that was quick");
    stream.start(listener);
import org.junit.Rule;
package io.grpc.internal;
  public void request_beforeStart() {
    inOrder.verify(realStream).optimizeForDirectExecutor();
    verify(realStream, times(2)).writeMessage(message);
    stream.request(1);
          return null;
    callMeMaybe(stream.setStream(realStream));
    inOrder.verify(realStream).setFullStreamDecompression(false);
  @Test
    inOrder.verify(realStream).writeMessage(same(message));
  }
  public void startThenSetRealStream() {
    verify(realStream).flush();

    stream.request(1);

  public final MockitoRule mocks = MockitoJUnit.rule();
  }
    stream.isReady();
    inOrder.verify(realStream).setMaxInboundMessageSize(10);
  public void flush_beforeStart() {
  @Test(expected = IllegalStateException.class)
    stream.request(4);
  public void setStream_setAuthority() {
    stream.optimizeForDirectExecutor();
    stream.start(listener);
    verifyNoMoreInteractions(realStream);
  public void setStream_flush() {
    verify(realStream).setMessageCompression(true);
        passedListener.headersRead(headers);
  public void setStream_flowControl() {
    stream.start(isReadyListener);
      @Override
    verify(realStream).start(listenerCaptor.capture());
    stream.setDecompressorRegistry(DecompressorRegistry.emptyInstance());
    final Metadata trailers = new Metadata();
 *


  public void startThenCancelled() {


import io.grpc.Deadline;

    final SingleMessageProducer producer = new SingleMessageProducer(message);
  }
    stream.start(listener);
    delayedListener.closed(status, RpcProgress.PROCESSED, trailers);
    verify(listener).onReady();
import org.mockito.junit.MockitoJUnit;
  @Test(expected = IllegalStateException.class)
    stream.writeMessage(message);

    }
    verify(realStream).setMessageCompression(true);
  @Test
    inOrder.verify(realStream).optimizeForDirectExecutor();
  public void listener_allQueued() {
    stream.setMaxOutboundMessageSize(10);
  public void halfClose_beforeStart() {
    stream.setAuthority("auth");
        passedListener.onReady();
    InputStream message = new ByteArrayInputStream(new byte[]{'a'});
    inOrder.verify(realStream).setDeadline(any(Deadline.class));
    InOrder inOrder = inOrder(realStream);
  public void setStream_getAttributes() {
  public void drainPendingCallRacesCancel() {
    inOrder.verify(realStream).cancel(Status.CANCELLED);
import java.io.ByteArrayInputStream;
  }
    verify(realStream).setCompressor(Codec.Identity.NONE);
    inOrder.verify(listener).headersRead(headers);
    stream.cancel(Status.CANCELLED);
        // If onReady was not delayed, then passthrough==false and isReady will return false.
  }
        passedListener.onReady();
        return true;
    stream.start(listener);
import static org.mockito.Mockito.inOrder;
  }
    callMeMaybe(stream.setStream(new NoopClientStream() {
        listener.onReady();
    assertThat(insight.toString()).isEqualTo("[]");
 * Licensed under the Apache License, Version 2.0 (the "License");
    delayedListener.onReady();
    final SingleMessageProducer producer2 = new SingleMessageProducer(message2);
 *
        passedListener.closed(status, RpcProgress.PROCESSED, trailers);
    stream.start(listener);
    stream.cancel(Status.CANCELLED);

    verify(realStream).request(3);
    stream.setMessageCompression(true);
    assertNotNull(runnable);
  @Test
    stream.start(mock(ClientStreamListener.class));
      }


    inOrder.verify(realStream).setAuthority(authority);
    final Metadata headers = new Metadata();
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  @Test
  public void listener_noQueued() {
 * limitations under the License.
import io.grpc.Compressor;
    inOrder.verify(listener).messagesAvailable(producer1);
    InputStream message = new ByteArrayInputStream(new byte[]{'a'});
 * See the License for the specific language governing permissions and
    InsightBuilder insight = new InsightBuilder();
      public void start(ClientStreamListener listener) {
    InOrder inOrder = inOrder(realStream);

  @Mock private ClientStreamListener listener;
import io.grpc.DecompressorRegistry;
public class DelayedStreamTest {
    inOrder.verify(realStream).setAuthority("auth");

import org.mockito.Mock;
import static org.junit.Assert.assertTrue;

  @Test
      }).when(realStream).appendTimeoutInsight(any(InsightBuilder.class));

    stream.request(1);

        passedListener.messagesAvailable(producer2);
import io.grpc.Metadata;
    }
  @Test(expected = IllegalStateException.class)

    inOrder.verify(realStream).setMaxOutboundMessageSize(10);
    assertTrue(isReadyListener.onReadyCalled);
  public void setStream_sendsAllMessages() {
    verify(listener).onReady();
import org.mockito.Captor;
    verify(realStream).request(4);
    verify(realStream, times(3)).writeMessage(message);
    IsReadyListener isReadyListener = new IsReadyListener();
  @Test(expected = IllegalStateException.class)

@RunWith(JUnit4.class)
        assertTrue(stream.isReady());
    stream.setCompressor(Codec.Identity.NONE);
    stream.setDeadline(Deadline.after(1, TimeUnit.MINUTES));
    inOrder.verify(realStream).setCompressor(any(Compressor.class));
  public void setStream_halfClose() {
        }
    class IsReadyListener extends NoopClientStreamListener {
    final String authority = "becauseIsaidSo";

import static org.junit.Assert.assertFalse;
import org.junit.runner.RunWith;
    InputStream message = mock(InputStream.class);
    assertEquals(attributes, stream.getAttributes());

  public void appendTimeoutInsight_realStreamNotSet() {
  @Test
    callMeMaybe(stream.setStream(realStream));
 */
  }
 * you may not use this file except in compliance with the License.
 * Tests for {@link DelayedStream}.  Most of the state checking is enforced by

    verify(realStream).start(listenerCaptor.capture());

    stream.setMaxInboundMessageSize(10);

      boolean onReadyCalled;
    verify(listener).closed(eq(Status.CANCELLED), any(RpcProgress.class), any(Metadata.class));
  public void cancel_beforeStart() {
    callMeMaybe(stream.setStream(realStream));
    verify(realStream).start(any(ClientStreamListener.class));
    stream.flush();
  private DelayedStream stream = new DelayedStream("test_op");
    stream.writeMessage(message);
  public void setStream_setMessageCompression() {
    if (r != null) {


    stream.appendTimeoutInsight(insight);
  }
    stream.flush();
 * Unless required by applicable law or agreed to in writing, software

  }
        .matches("\\[test_op_delay=[0-9]+ns, remote_addr=127\\.0\\.0\\.1:443\\]");
  }

    InsightBuilder insight = new InsightBuilder();
  }
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
        public Void answer(InvocationOnMock in) {
  }
  public void setStreamThenStartThenCancelled() {
    inOrder.verify(realStream).setFullStreamDecompression(false);
    stream.setDeadline(Deadline.after(1, TimeUnit.MINUTES));
  }

    stream.start(listener);
        verifyNoMoreInteractions(listener);
      r.run();
    inOrder.verify(realStream).start(any(ClientStreamListener.class));
  @Test

  public void writeMessage_beforeStart() {
    stream.request(3);
    stream.flush();
  public void setStreamThenStart() {
      }
    stream.start(listener);
    stream.start(listener);
      @Override
  @Test(expected = IllegalStateException.class)
    final InputStream message = mock(InputStream.class);
    verify(realStream).isReady();
    inOrder.verify(listener).closed(status, RpcProgress.PROCESSED, trailers);
    ClientStreamListener delayedListener = listenerCaptor.getValue();
import org.mockito.InOrder;
    stream.start(listener);
    inOrder.verify(realStream).start(listenerCaptor.capture());
import org.junit.Test;

  }


    verify(realStream).flush();
    callMeMaybe(stream.setStream(realStream));
import org.mockito.invocation.InvocationOnMock;
    verify(realStream).start(same(listener));
  public void listener_onReadyDelayedUntilPassthrough() {

    stream.setMessageCompression(true);
          InsightBuilder insight = (InsightBuilder) in.getArguments()[0];
  @Test
    assertThat(insight.toString())
    callMeMaybe(stream.setStream(realStream));
  public void start_afterStart() {
    stream.getAttributes();
  }
  private void callMeMaybe(Runnable r) {
