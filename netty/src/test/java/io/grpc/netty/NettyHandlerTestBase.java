
    assertEquals(1, handler.flowControlPing().getPingCount());
    fakeClock().forwardNanos(5000);
    makeStream();
    return data.array();
      super(handlers);
 * Unless required by applicable law or agreed to in writing, software

    AbstractNettyHandler handler = setupPingTest();
        createEventLoop();
   */
  @CanIgnoreReturnValue
 *

@RunWith(JUnit4.class)
      int afterCount = handler.flowControlPing().getPingCount();
   * Does additional setup jobs. Call it manually when necessary.
    new DefaultHttp2FrameWriter().writeSettings(ctx, settings, newPromise());

import io.netty.channel.EventLoop;
  protected final ByteBuf goAwayFrame(int lastStreamId, int errorCode, ByteBuf data) {

    if (channel() != null) {
    flowControlWindow = 1024 * 1024;
    return "\000\000\000\000\rhello world".getBytes(UTF_8);
  }
    return writeQueue;
    this.flowControlWindow = 1024 * 8;
    FakeClockSupportedChanel(ChannelHandler... handlers) {
      return Math.max(future.getDelay(unit), 1L); // never return zero or negative delay.
    @Override
    assertEquals(flowControlWindow, before.remoteFlowControlWindow);
          }
    byte[] data10Kb = initXkbBuffer(10);
    return captureWrite(ctx);
   */
    AbstractNettyHandler handler = (AbstractNettyHandler) handler();
    fakeClock().forwardTime(20, TimeUnit.MILLISECONDS);
  }
          try {
  protected final ByteBuf headersFrame(int streamId, Http2Headers headers) {
  protected static final int STREAM_ID = 3;
    public boolean cancel(boolean mayInterruptIfRunning) {
  protected abstract AbstractStream stream() throws Exception;
    new DefaultHttp2FrameWriter().writeRstStream(ctx, streamId, errorCode, newPromise());
  private Http2FrameReader frameReader;
import io.netty.handler.codec.http2.Http2CodecUtil;
    connection().local().flowController().incrementWindowSize(
    int maxWindow = handler.flowControlPing().maxWindow();
  protected final EmbeddedChannel channel() {

    EventLoop eventLoop;
    channel = new FakeClockSupportedChanel();
import org.junit.Test;
  protected boolean autoFlowControl = false;

    Http2Stream connectionStream = connection().connectionStream();
      channel().releaseInbound();
  private WriteQueue writeQueue;
    int initialWindowSize = localFlowController.initialWindowSize();
    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE + 1000,
import static org.junit.Assert.assertEquals;
    readPingAck(pingData); // should resize window
    ChannelHandlerContext ctx = newMockContext();
import static org.mockito.Mockito.doAnswer;
    return handler;
    manualSetUp();
    new DefaultHttp2FrameWriter().writeHeaders(ctx, streamId, headers, 0, false, newPromise());
    long frameData = 123456;
    return future;

      channel().releaseOutbound();
  protected void manualSetUp() throws Exception {}
  @Test
    channel.pipeline().addLast(handler);

    readPingAck(pingData);
    ChannelHandlerContext ctx = newMockContext();
    makeStream();
    manualSetUp();
    fakeClock().forwardNanos(200);
    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
  @Test
  private EmbeddedChannel channel;
import static org.mockito.Mockito.mock;
  public void dataSizeSincePingAccumulates() throws Exception {
    }
    handler.setAutoTuneFlowControl(true);
    handler.setAutoTuneFlowControl(true);
  protected final Http2FrameWriter verifyWrite() {
  }

    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE, before.localFlowControlWindow);

    return verify(frameWriter);
        }
        public void run() {

  public void bdpPingLimitOutstanding() throws Exception {
        StatsTraceContext.NOOP);
  }
    Http2LocalFlowController localFlowController = connection().local().flowController();
    manualSetUp();
    return captureWrite(ctx);
  }
    return ctx;
import org.junit.runner.RunWith;
  protected final ChannelPromise newPromise() {
    int accumulator = wireSize;
    long pingData = handler.flowControlPing().payload();
    }
      }
    manualSetUp();

    channel.runPendingTasks();
  @Test
    Http2LocalFlowController localFlowController = connection().local().flowController();
    channelRead(dataFrame(3, false, buff.copy()));

  protected final TransportTracer transportTracer = new TransportTracer();


          } catch (Throwable t) {
              TimeUnit timeUnit = (TimeUnit) invocation.getArguments()[2];
      return false;
   * Must be called by subclasses to initialize the handler and channel.
    // If the window size is below a certain threshold, netty will wait to apply the update.
  public void windowShouldNotExceedMaxWindowSize() throws Exception {
  protected final Http2FrameWriter verifyWrite(VerificationMode verificationMode) {
              Long delay = (Long) invocation.getArguments()[1];
    manualSetUp();

  }

  }

  }
import io.grpc.internal.MessageFramer;
  protected ByteBuf grpcFrame(byte[] message) {

    return handler().connection();

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.netty.handler.codec.http2.Http2Connection;
      if (eventLoop == null) {
            Promise<Void> unused = setSuccess(null);
    assertEquals(flowControlWindow, after.remoteFlowControlWindow);
    readPingAck(pingData);
    when(ctx.channel()).thenReturn(channel);
 * limitations under the License.
import org.mockito.ArgumentCaptor;
    for (int i = 0; i <= 10; i++) {
    ChannelHandlerContext ctx = newMockContext();
 * you may not use this file except in compliance with the License.

import static org.mockito.Mockito.verify;
import io.netty.util.concurrent.ScheduledFuture;
import java.util.concurrent.Delayed;

import io.netty.channel.ChannelHandler;
              ByteBuf bytebuf = ((NettyWritableBuffer) frame).bytebuf();
            setFailure(t);
    final ByteBuf compressionFrame = Unpooled.buffer(message.length);
import static io.netty.handler.codec.http2.Http2CodecUtil.DEFAULT_WINDOW_SIZE;
    readXCopies(3, data10Kb); // initiate ping w/ first 10K packet
    for (ByteBuf buf : captor.getAllValues()) {
import static java.nio.charset.StandardCharsets.UTF_8;
    @Override
import org.junit.Assert;
  protected final byte[] contentAsArray() {
    channelRead(dataFrame(3, false, content()));
  }
          // scheduled tasks already.

import io.netty.util.concurrent.Promise;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
          }).when(eventLoop).schedule(any(Runnable.class), anyLong(), any(TimeUnit.class));
  @Test
import io.netty.handler.codec.http2.Http2Stream;
    handler.setAutoTuneFlowControl(true);

import io.netty.handler.codec.http2.Http2ConnectionHandler;
import java.util.concurrent.TimeUnit;
    TransportStats after = transportTracer.getStats();
          // else: The command itself, such as a shutdown task, might have cancelled all the

    int length = buff.readableBytes();
import io.netty.handler.codec.http2.Http2Exception;
    channelRead(dataFrame(3, false, content()));
    assertEquals(flowControlWindow, transportStats.remoteFlowControlWindow);
  }
    for (int i = 0; i < multiple * 1024 / 4; i++) {
    readXCopies(1, data1Kb); // initiate ping
  }
  @Test
  protected int flowControlWindow = DEFAULT_WINDOW_SIZE;
    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE, before.localFlowControlWindow);
  }
      super(eventLoop);

    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE, before.remoteFlowControlWindow);
    ChannelHandlerContext ctx = newMockContext();
    return captureWrite(ctx);
  protected final Http2Connection connection() {
    CompositeByteBuf composite = Unpooled.compositeBuffer();
    handler.flowControlPing().setDataSizeAndSincePing(maxWindow);
    return captureWrite(ctx);
              WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {
      composite.addComponent(buf);
      EventLoop realEventLoop = super.eventLoop();
    ByteBuf frame = grpcDataFrame(3, false, data);
  }

  protected final ByteBuf windowUpdate(int streamId, int delta) {

    handler.setAutoTuneFlowControl(true);
import static org.mockito.ArgumentMatchers.any;
    makeStream();
import static org.mockito.ArgumentMatchers.anyLong;

      accumulator += wireSize;
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;

    assertEquals(length * 3, handler.flowControlPing().getDataSincePing());
      if (future.cancel(mayInterruptIfRunning)) {
    MessageFramer framer = new MessageFramer(
  protected final ByteBuf serializeSettings(Http2Settings settings) {
  protected abstract void makeStream() throws Exception;
import static org.mockito.AdditionalAnswers.delegatesTo;
  @Test
      if (afterCount > beforeCount) {


  protected final T handler() {
    return compressionFrame;
    handler.setAutoTuneFlowControl(true);
import io.netty.handler.codec.http2.Http2FrameWriter;

      return future.compareTo(o);
  @After


    framer.writePayload(new ByteArrayInputStream(message));
    ChannelHandlerContext ctx = mock(ChannelHandlerContext.class);
    handler.setAutoTuneFlowControl(true);
  private final FakeClock fakeClock = new FakeClock();
        },
    makeStream();
  }
    for (int i = 0; i < copies; i++) {
        after.localFlowControlWindow);
    long payload = handler.flowControlPing().payload();
    return captureWrite(ctx);
  protected final ChannelHandlerContext ctx() {
    long pingData = handler.flowControlPing().payload();

import io.netty.buffer.Unpooled;
    channelRead(serializedSettings);
    AbstractNettyHandler handler = (AbstractNettyHandler) handler();
    }
    readPingAck(pingData); // should resize window
    buff.release();
  public void transportTracer_windowUpdate_remote() throws Exception {
      int beforeCount = handler.flowControlPing().getPingCount();
    byte[] data = initXkbBuffer(1);
    readXCopies(1, data40KbBuf); // no ping, already active
  private final class FakeClockScheduledNettyFuture extends DefaultPromise<Void>
  protected final ByteBuf rstStreamFrame(int streamId, int errorCode) {
 * Copyright 2014 The gRPC Authors


    return goAwayFrame(lastStreamId, 0, Unpooled.EMPTY_BUFFER);
  }
  protected final ByteBuf captureWrite(ChannelHandlerContext ctx) {

public abstract class NettyHandlerTestBase<T extends Http2ConnectionHandler> {
 * See the License for the specific language governing permissions and
  /**
            @Override


    AbstractNettyHandler handler = (AbstractNettyHandler) handler();



    long pingData = handler.flowControlPing().payload();
  }
    AbstractNettyHandler handler = (AbstractNettyHandler) handler();

  public void windowUpdateMatchesTarget() throws Exception {

  }
    makeStream();
  }

  @Test
import static org.mockito.Mockito.when;
              bytebuf.release();
  protected final WriteQueue writeQueue() {


    when(ctx.executor()).thenReturn(eventLoop);
    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE, transportStats.localFlowControlWindow);
    byte[] data40KbBuf = initXkbBuffer(40);
  protected abstract WriteQueue initWriteQueue();
  }
            if (frame != null) {
    readPingAck(pingData);
  }
      readXCopies(6, data40KbBuf); // initiate ping on i= {0, 1, 3, 6, 10}
    return captureWrite(ctx);
    manualSetUp();
            }
    channel.writeInbound(obj);
    void createEventLoop() {
    fakeClock().forwardNanos(2);

 * You may obtain a copy of the License at
    FakeClockScheduledNettyFuture(
    Http2Stream connectionStream = connection().connectionStream();
    frameWriter = mock(Http2FrameWriter.class, delegatesTo(new DefaultHttp2FrameWriter()));
  private void readXCopies(int copies, byte[] data) throws Exception {
        return;
    AbstractNettyHandler handler = (AbstractNettyHandler) handler();
  }
  protected final ByteBuf dataFrame(int streamId, boolean endStream, ByteBuf content) {
    public int compareTo(Delayed o) {
    }
    assertEquals(flowControlWindow + 8 * Http2CodecUtil.DEFAULT_WINDOW_SIZE,
    readXCopies(1, data1KbBuf); // no ping, too little data
    buff.writeLong(frameData);
          @Override
  public void transportTracer_windowSize() throws Exception {
    channelRead(frame);
    @Override
import io.netty.channel.ChannelFuture;
    this.flowControlWindow = 1024 * 64;
    assertEquals(1, handler.flowControlPing().getPingReturn());
      implements ScheduledFuture<Void> {
          new Answer<ScheduledFuture<Void>>() {
    EventLoop eventLoop = mock(EventLoop.class);
import io.netty.handler.codec.http2.Http2Settings;
  /**
    return dataFrame(streamId, endStream, grpcFrame(content));

      channelRead(grpcDataFrame(STREAM_ID, false, data)); // buffer it
  protected abstract T newHandler() throws Http2Exception;
  protected final void channelRead(Object obj) throws Exception {
  }
    assertEquals(3, handler.flowControlPing().getPingCount());
    return fakeClock;
  }

  }
    channelRead(dataFrame(3, false, buff.copy()));
import io.netty.buffer.ByteBufAllocator;

import io.netty.handler.codec.http2.Http2HeadersDecoder;

    long pingData = handler.flowControlPing().payload();
      }
        return super.cancel(mayInterruptIfRunning);
    }
    Assert.assertNotEquals(windowSizeA, windowSizeB);
    TransportStats transportStats = transportTracer.getStats();
  public void transportTracer_windowUpdate_local() throws Exception {
    writeQueue = initWriteQueue();
    AbstractNettyHandler handler = setupPingTest();
import org.mockito.invocation.InvocationOnMock;
    int windowSizeA = localFlowController.initialWindowSize();
import io.netty.buffer.CompositeByteBuf;
    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE, after.localFlowControlWindow);
  }
  public void tearDown() throws Exception {
package io.grpc.netty;
    Http2LocalFlowController localFlowController = connection().local().flowController();
    return Unpooled.copiedBuffer(contentAsArray());
 * distributed under the License is distributed on an "AS IS" BASIS,
    readXCopies(1, data1KbBuf); // should initiate a ping
    byte[] data1KbBuf = initXkbBuffer(1);

  }

    assertEquals(1, handler.flowControlPing().getPingCount());
    readPingAck(pingData); // should not resize window as bandwidth didn't increase
        new MessageFramer.Sink() {

    return captureWrite(ctx);
import io.grpc.internal.AbstractStream;
      channel().releaseOutbound();
    channelRead(dataFrame(3, false, buff.copy()));
        EventLoop eventLoop, final Runnable command, long delay, TimeUnit timeUnit) {
  @Test
import org.mockito.stubbing.Answer;
    }
      channelRead(grpcDataFrame(3, false, data));
          }
  }
  }

  }
    frameReader = new DefaultHttp2FrameReader(headersDecoder);
    int wireSize = data.length + 5; // 5 is the size of the header
      Runnable wrap = new Runnable() {
}
  protected final ChannelFuture enqueue(WriteQueue.QueuedCommand command) {
    readXCopies(6, data10Kb); // initiate ping with fist packet
    }

 * Base class for Netty handler unit tests.
import io.netty.handler.codec.http2.Http2Headers;
  @Test
    assertEquals(accumulator, handler.flowControlPing().getDataSincePing());
    new DefaultHttp2FrameWriter().writeData(ctx, streamId, content, 0, endStream, newPromise());
    }
  public void testPingBackoff() throws Exception {
 *
  }
  protected final ByteBuf pingFrame(boolean ack, long payload) {
import org.mockito.verification.VerificationMode;
    assertEquals(2 * accumulator, localFlowController.initialWindowSize(connectionStream));
    ByteBuf serializedSettings = windowUpdate(0, 1000);
    manualSetUp();
    ctx = channel.pipeline().context(handler);
    }
    assertEquals(initialWindowSize, localFlowController.initialWindowSize());
import static org.mockito.Mockito.atLeastOnce;
    channelRead(pingFrame(true, pingData));

    int windowSizeB = localFlowController.initialWindowSize();
    return ctx;
  }
    new DefaultHttp2FrameWriter().writeGoAway(ctx, lastStreamId, errorCode, data, newPromise());
    return handler;
  }
    assertEquals(1, handler.flowControlPing().getPingReturn());
    ChannelFuture future = writeQueue.enqueue(command, true);
  }
  public void transportTracer_windowSizeDefault() throws Exception {
    ByteBuffer data = ByteBuffer.allocate(1024 * multiple);
        @Override
            return;
      stream().request(1); // consume it

  private ChannelHandlerContext ctx;
    @Override
import io.netty.util.concurrent.DefaultPromise;
import java.nio.ByteBuffer;
              Runnable command = (Runnable) invocation.getArguments()[0];
  private Http2FrameWriter frameWriter;
        connection().local().flowController().windowSize(connection().connectionStream()));
  }
    TransportStats transportStats = transportTracer.getStats();
    channelRead(pingFrame(true, pingData));
      data.putInt(4 * i, 1111);
    long pingData = handler.flowControlPing().payload();
    byte[] data40KbBuf = initXkbBuffer(40);

  @Test
    public long getDelay(TimeUnit unit) {
      eventLoop = mock(EventLoop.class, delegatesTo(realEventLoop));
    AbstractNettyHandler handler = (AbstractNettyHandler) handler();
      return eventLoop;

  protected final ByteBuf goAwayFrame(int lastStreamId) {



        connection().connectionStream(), 8 * Http2CodecUtil.DEFAULT_WINDOW_SIZE);
    return frameWriter;
    readXCopies(2, data10Kb); // initiate ping on first
    }
    channelRead(pingFrame(true, payload));
  private final class FakeClockSupportedChanel extends EmbeddedChannel {
  }
    readXCopies(1, data1KbBuf); // ping again since had 160K data since last ping started
              compressionFrame.writeBytes(bytebuf);
    new DefaultHttp2FrameWriter().writeWindowUpdate(ctx, streamId, delta, newPromise());
    manualSetUp();
 *
    ByteBuf buff = ctx().alloc().buffer(16);
    assertEquals(6, handler.flowControlPing().getPingCount());
  protected final ChannelHandlerContext newMockContext() {
    for (int i = 0; i < 40; i++) {
    fakeClock().forwardNanos(100);
    TransportStats before = transportTracer.getStats();
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
/**
/*
    assertEquals(2, handler.flowControlPing().getPingCount());
            command.run();
 */
    return frameReader;
      }
  }
          }
  private T handler;
  }
    handler.flowControlPing().setDataSizeAndSincePing(200000);


import io.netty.buffer.UnpooledByteBufAllocator;

    TransportStats before = transportTracer.getStats();

  }
    ChannelHandlerContext ctx = newMockContext();
  }
      if (realEventLoop == null) {
    ArgumentCaptor<ByteBuf> captor = ArgumentCaptor.forClass(ByteBuf.class);
              return new FakeClockScheduledNettyFuture(eventLoop, command, delay, timeUnit);
import io.grpc.internal.FakeClock;
  @Test
      future = fakeClock.getScheduledExecutorService().schedule(wrap, delay, timeUnit);
      composite.writerIndex(composite.writerIndex() + buf.readableBytes());
    byte[] data1Kb = initXkbBuffer(1);
    assertEquals(Http2CodecUtil.DEFAULT_WINDOW_SIZE, transportStats.localFlowControlWindow);
  public void dataPingAckIsRecognized() throws Exception {
    makeStream();
import io.netty.buffer.ByteBuf;

    when(ctx.alloc()).thenReturn(UnpooledByteBufAllocator.DEFAULT);
    assertEquals(maxWindow, localFlowController.initialWindowSize(connectionStream));
import io.grpc.internal.WritableBuffer;
  }
    manualSetUp();
    return channel;
    readXCopies(4, data40KbBuf); // initiate ping


  }
      // should resize on 0

    return verify(frameWriter, verificationMode);
    AbstractNettyHandler handler = (AbstractNettyHandler) handler();
    final java.util.concurrent.ScheduledFuture<?> future;
    }
          public void deliverFrame(
  protected final Http2FrameWriter frameWriter() {
  public void bdpPingWindowResizing() throws Exception {


      fakeClock().forwardNanos(200);
      doAnswer(

    return channel.newPromise();

    channel().releaseOutbound();
    assertEquals(1, handler.flowControlPing().getPingCount());

    readPingAck(pingData); // should not resize window because of small target window

    TransportStats after = transportTracer.getStats();

    public EventLoop eventLoop() {

  }


  }
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
import org.junit.After;
import io.netty.channel.embedded.EmbeddedChannel;
  protected final void initChannel(Http2HeadersDecoder headersDecoder) throws Exception {


import io.netty.handler.codec.http2.Http2FrameReader;
        readPingAck(pingData); // should increase backoff multiplier

    // 40 is arbitrary, any number large enough to trigger a window update would work
    Assert.assertNotEquals(initialWindowSize, windowSizeA);
    framer.close();

  FakeClock fakeClock() {
import io.grpc.InternalChannelz.TransportStats;
  protected final ByteBuf grpcDataFrame(int streamId, boolean endStream, byte[] content) {
import io.netty.handler.codec.http2.Http2LocalFlowController;
  }
    }

    Assert.assertEquals(windowSizeA, localFlowController.initialWindowSize());
  @Test
  }
    handler = newHandler();
    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
  private AbstractNettyHandler setupPingTest() throws Exception {
import io.grpc.internal.StatsTraceContext;

            public ScheduledFuture<Void> answer(InvocationOnMock invocation) throws Throwable {

    fakeClock.forwardTime(1, TimeUnit.SECONDS);
  }
import java.io.ByteArrayInputStream;
    // Use a large increment to be sure that it exceeds the threshold.
    assertEquals(3, handler.flowControlPing().getPingCount());
import io.netty.channel.ChannelPromise;

        new NettyWritableBufferAllocator(ByteBufAllocator.DEFAULT),
    assertEquals(flowControlWindow, transportStats.remoteFlowControlWindow);
    manualSetUp();
    channelRead(pingFrame(true, pingData));
      };
 */
    manualSetUp();
      }
    ChannelHandlerContext ctx = newMockContext();
    handler.setAutoTuneFlowControl(true);
  protected final Http2FrameReader frameReader() {
import com.google.errorprone.annotations.CanIgnoreReturnValue;



    makeStream();
    new DefaultHttp2FrameWriter().writePing(ctx, ack, payload, newPromise());

import io.netty.channel.ChannelHandlerContext;

    verify(ctx, atLeastOnce()).write(captor.capture(), any(ChannelPromise.class));

          if (!isDone()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  private byte[] initXkbBuffer(int multiple) {
  private void readPingAck(long pingData) throws Exception {
import org.junit.runners.JUnit4;

    }
    ChannelHandlerContext ctx = newMockContext();

            }
  protected final ByteBuf content() {
    return composite;

import io.grpc.internal.TransportTracer;
  public void dataPingSentOnHeaderRecieved() throws Exception {
