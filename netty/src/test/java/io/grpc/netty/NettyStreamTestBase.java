  public void setUp() {
  protected Http2Stream http2Stream;
    verify(listener()).onReady();
  protected Channel channel;
  public void notifiedOnReadyAfterWriteCompletes() throws IOException {
    byte[] msg = smallMessage();
import java.io.InputStream;
    stream.flush();
    doAnswer(new Answer<Void>() {
  protected byte[] smallMessage() {

import static org.mockito.Mockito.doAnswer;
    assertTrue(stream.isReady());
    stream.writeMessage(new ByteArrayInputStream(msg));
      }
    assertTrue(stream.isReady());
        Runnable runnable = (Runnable) invocation.getArguments()[0];
import java.util.Queue;

    int size = smallMessage.length * 10 * 1024;
  protected abstract T createStream();
    byte[] largeMessage = new byte[size];
import static org.junit.Assert.assertNull;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static java.nio.charset.StandardCharsets.US_ASCII;
    byte[] smallMessage = smallMessage();
    stream.flush();
  protected abstract Queue<InputStream> listenerMessageQueue();

 * Base class for Netty stream unit tests.
    for (int ix = 0; ix < size; ix += smallMessage.length) {
  }

import org.mockito.Mock;
  }
    stream.request(1);
  @Test
  @Test


    when(channel.newPromise()).thenReturn(new DefaultChannelPromise(channel));
    ChannelPromise uncompletedPromise = new DefaultChannelPromise(channel);
    sendHeadersIfServer();
import org.mockito.stubbing.Answer;

  protected abstract StreamListener listener();


  @Mock


  @Mock
  protected ChannelPromise promise;
 * You may obtain a copy of the License at

 * See the License for the specific language governing permissions and
import org.junit.Test;

import static org.mockito.Mockito.never;

  protected static final String MESSAGE = "hello world";
package io.grpc.netty;
    when(pipeline.firstContext()).thenReturn(ctx);
    when(eventLoop.inEventLoop()).thenReturn(true);

import io.grpc.internal.StreamListener;
import io.netty.channel.DefaultChannelPromise;
  public void inboundMessageShouldCallListener() throws Exception {
      ((NettyServerStream) stream).transportState()
    assertTrue(stream.isReady());
import static io.grpc.netty.NettyTestUtil.messageFrame;


  protected WriteQueue writeQueue;
import org.mockito.invocation.InvocationOnMock;

          .inboundDataReceived(messageFrame(MESSAGE), false);
    }
    if (stream instanceof NettyServerStream) {
    when(writeQueue.enqueue(any(QueuedCommand.class), anyBoolean())).thenReturn(uncompletedPromise);
import java.io.ByteArrayInputStream;
import io.netty.channel.Channel;
  @Mock


 *     http://www.apache.org/licenses/LICENSE-2.0
    when(channel.writeAndFlush(any())).thenReturn(completedPromise);
  }
    stream.flush();
    assertTrue(stream.isReady());
  /** Set up for test. */
  @Test
  // ChannelPromise has too many methods to implement; we stubbed all necessary methods of Future.
 */
    stream.writeMessage(new ByteArrayInputStream(msg));
    stream.writeMessage(new ByteArrayInputStream(msg));
    InputStream message = listenerMessageQueue().poll();
    byte[] msg = largeMessage();

public abstract class NettyStreamTestBase<T extends Stream> {
      @Override
    when(channel.eventLoop()).thenReturn(eventLoop);
 *
  @Test
    // Make sure the writes don't complete so we "back up"
          .transportDataReceived(messageFrame(MESSAGE), false);
    }
        runnable.run();
    assertTrue(stream.isReady());
    when(http2Stream.id()).thenReturn(STREAM_ID);
    when(writeQueue.enqueue(any(QueuedCommand.class), anyBoolean())).thenReturn(uncompletedPromise);
  @SuppressWarnings("DoNotMock")
import org.mockito.junit.MockitoJUnit;

    sendHeadersIfServer();
 * Licensed under the Apache License, Version 2.0 (the "License");
      public Void answer(InvocationOnMock invocation) throws Throwable {
  private ChannelPipeline pipeline;
import org.junit.Rule;
  }
  protected T stream;
    assertFalse(stream.isReady());

        return null;
import io.netty.channel.EventLoop;
import static org.mockito.Mockito.verify;
    when(channel.voidPromise()).thenReturn(new DefaultChannelPromise(channel));
    // The channel.write future is set up to automatically complete, indicating that the write is
import io.netty.buffer.UnpooledByteBufAllocator;
  }
import io.netty.channel.ChannelPromise;
  }
  }
    verify(listener(), never()).onReady();
    ChannelPromise uncompletedPromise = new DefaultChannelPromise(channel);
import io.netty.handler.codec.http2.Http2Stream;

import io.grpc.netty.WriteQueue.QueuedCommand;
import java.io.IOException;
  protected abstract void closeStream();
import static org.junit.Assert.assertTrue;
    stream = createStream();
    assertNull("no additional message expected", listenerMessageQueue().poll());
    verify(listener(), never()).onReady();
  @Mock
}
  protected byte[] largeMessage() {


 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
      System.arraycopy(smallMessage, 0, largeMessage, ix, smallMessage.length);
  public void shouldBeReadyForDataAfterWritingSmallMessage() throws IOException {
  @Mock
  }
    return MESSAGE.getBytes(US_ASCII);

  @Rule
    ChannelPromise completedPromise = new DefaultChannelPromise(channel)
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
  @Mock
  public void shouldBeImmediatelyReadyForData() {
 *
  private ChannelHandlerContext ctx;
  protected EventLoop eventLoop;
 * Copyright 2014 The gRPC Authors
import io.netty.channel.ChannelHandlerContext;
        .setSuccess();

    // done.
 * Unless required by applicable law or agreed to in writing, software
  @Before
    }).when(eventLoop).execute(any(Runnable.class));
import io.netty.channel.ChannelPipeline;
/*
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.anyBoolean;
  @Test
 *
    // Verify that inbound flow control window update has been disabled for the stream.
import io.grpc.internal.Stream;
    } else {
 */

  public final MockitoRule mocks = MockitoJUnit.rule();
    return largeMessage;


  public void shouldNotBeReadyForDataAfterWritingLargeMessage() throws IOException {
    sendHeadersIfServer();
      ((NettyClientStream) stream).transportState()
 * limitations under the License.
    assertTrue(stream.isReady());
  protected static final int STREAM_ID = 1;

    when(channel.alloc()).thenReturn(UnpooledByteBufAllocator.DEFAULT);
import org.junit.Before;
    // Make sure the writes don't complete so we "back up"

  @Mock
import org.mockito.junit.MockitoRule;
    when(writeQueue.enqueue(any(QueuedCommand.class), anyBoolean())).thenReturn(completedPromise);
/**
  protected abstract void sendHeadersIfServer();
    when(channel.pipeline()).thenReturn(pipeline);
import static org.junit.Assert.assertFalse;
    assertEquals(MESSAGE, NettyTestUtil.toString(message));
    byte[] msg = largeMessage();
    when(channel.write(any())).thenReturn(completedPromise);
