      verifyNoMoreInteractions(listener);
      SizeEnforcingInputStream stream =
import org.junit.Before;
      if (useGzipInflatingBuffer) {
    assertNull(tracer.nextInboundEvent());
    public void sizeEnforcingInputStream_readBelowLimit() throws IOException {
      deframer.request(1);

            try {
    }
        deframer.setFullStreamDecompressor(new GzipInflatingBuffer() {
    @Test
    public void sizeEnforcingInputStream_readByteBelowLimit() throws IOException {
import static com.google.common.truth.Truth.assertThat;
    int count = sizes.length / 2;
      checkStats(tracer, transportTracer.getStats(), fakeClock,  useGzipInflatingBuffer, 1, 1);
      return baos.toByteArray();
      verifyNoMoreInteractions(listener);
import java.util.Locale;
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
      checkSizeEnforcingInputStreamStats(tracer, 3);
import org.junit.runners.Parameterized.Parameters;
 * you may not use this file except in compliance with the License.
            ArgumentCaptor.forClass(StreamListener.MessageProducer.class);
import static org.mockito.Mockito.times;
      try {
 * distributed under the License is distributed on an "AS IS" BASIS,
      verify(listener, atLeastOnce()).bytesRead(anyInt());
   * Verify stats were published through the tracer.
    public void endOfStreamCallbackShouldWaitForMessageDelivery() {
            }
    public void endOfStreamShouldNotifyEndOfStream() {
 *
      try {
import io.grpc.internal.MessageDeframer.Listener;
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
      assertEquals(Bytes.asList(new byte[1000]), bytes(producer.getValue().next()));
    @Test

import com.google.common.io.ByteStreams;
    @Test
      SizeEnforcingInputStream stream =
      verify(listener).deframerClosed(false);
    }

    private TestBaseStreamTracer tracer = new TestBaseStreamTracer();
      checkStats(tracer, transportTracer.getStats(), fakeClock, useGzipInflatingBuffer, 1, 1);
      verify(listener).messagesAvailable(producer.capture());
import static org.mockito.Mockito.doAnswer;
      stream.close();
      deframer.request(1);
    }
      verifyNoMoreInteractions(listener);
    }
    @Test
        checkStats(
    }
              DEFAULT_MAX_MESSAGE_SIZE, statsTraceCtx, transportTracer);
    }
    @Test
      byte[] header = new byte[]{1, 0, 0, 0, (byte) payload.length};
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
    @Test
              new MessageDeframer.SizeEnforcingInputStream(in, 2, statsTraceCtx);
      assertEquals(
      assertEquals(Bytes.asList(new byte[]{3}), bytes(producer.getValue().next()));
   *
  }

import org.mockito.ArgumentMatchers;

      SizeEnforcingInputStream stream =

      verify(listener, times(2)).messagesAvailable(producer.capture());
      long skipped = stream.skip(4);
      deframer.request(1);
import org.mockito.ArgumentCaptor;
import static org.junit.Assert.assertTrue;
        stream.close();
      checkSizeEnforcingInputStreamStats(tracer, 3);
      } finally {
    private ArgumentCaptor<StreamListener.MessageProducer> producer =
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));

              Bytes.concat(new byte[]{0, 0, 0, 3, (byte) 232}, new byte[1000])));
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
      verify(listener, atLeastOnce()).bytesRead(anyInt());
    } catch (IOException ex) {
    private StatsTraceContext statsTraceCtx = new StatsTraceContext(new StreamTracer[]{tracer});
    }
            true,
      stream.close();

      deframer.closeWhenComplete();
      checkStats(tracer, transportTracer.getStats(), fakeClock, useGzipInflatingBuffer, 1, 1, 2, 2);
      expectedUncompressedSize += sizes[i * 2 + 1];
  }
import java.util.List;

      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
        StatusRuntimeException e = assertThrows(StatusRuntimeException.class, () -> stream.skip(4));
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
      deframer.request(1);
        StatusRuntimeException e = assertThrows(StatusRuntimeException.class, () -> {

  }

      checkStats(tracer, transportTracer.getStats(), fakeClock, false);

    }
      checkSizeEnforcingInputStreamStats(tracer, 3);

import org.junit.runners.Parameterized;
      checkStats(tracer, transportTracer.getStats(), fakeClock, false);
    assertEquals(count, transportStats.messagesReceived);
    private MessageDeframer deframer = new MessageDeframer(listener, Codec.Identity.NONE,
            7 /* msg size */ + 2 /* second buffer adds two bytes of overhead in deflate block */,
              new MessageDeframer.SizeEnforcingInputStream(in, 4, statsTraceCtx);
      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 1, 3}));
      assertEquals(
      verify(listener).messagesAvailable(producer.capture());
      verify(listener).deframerClosed(false);
            fakeClock,
      checkStats(tracer, transportTracer.getStats(), fakeClock, true, 29, 1000);
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      assertEquals(Bytes.asList(), bytes(producer.getValue().next()));
    public void largerFrameSize() {
            8 /* compressed size */, 1000);
      verifyNoMoreInteractions(listener);
  }

      }
    public void deliverIsReentrantSafe() {
 *
              return null;
      SizeEnforcingInputStream stream =
              compressed ? -1 : sizes[i * 2 + 1]),


 *
    }
import static org.junit.Assume.assumeTrue;
      deframer.request(1);
      checkSizeEnforcingInputStreamStats(tracer, 3);
              Bytes.asList(new byte[]{3, 14, 1, 5, 9, 2, 6}), bytes(producer.getValue().next()));
    // SizeEnforcingInputStream only reports uncompressed bytes
            7);
      }
      deframer.deframe(buffer(new byte[1]));
  private static void checkSizeEnforcingInputStreamStats(
            .isEqualTo("RESOURCE_EXHAUSTED: Decompressed gRPC message exceeds maximum size 2");
    @Before
  @RunWith(JUnit4.class)
          })
import java.io.OutputStream;
import java.util.Collection;
      verify(listener).deframerClosed(false);
      assertEquals(3, read);
    }
import static org.junit.Assert.assertEquals;
      throw new RuntimeException(ex);
      verify(listener).messagesAvailable(producer.capture());


            public Void answer(InvocationOnMock invocation) throws Throwable {
      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 1, 3}));
import org.junit.runners.JUnit4;
    assertNull(tracer.nextInboundEvent());

  }
import io.grpc.internal.testing.TestStreamTracer.TestBaseStreamTracer;
      checkSizeEnforcingInputStreamStats(tracer, 3);
      }
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
    public void payloadSplitBetweenBuffers() {
      verifyNoMoreInteractions(listener);
      verifyNoMoreInteractions(listener);
      verify(listener).deframerClosed(true);
        new TransportTracer.Factory(fakeClock.getTimeProvider()).create();
      assertEquals(0L, transportStats.lastMessageReceivedTimeNanos);
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
              new MessageDeframer.SizeEnforcingInputStream(in, 3, statsTraceCtx);
      stream.close();
            () -> stream.read(buf, 0, buf.length));

      } finally {
              new MessageDeframer.SizeEnforcingInputStream(in, 4, statsTraceCtx);
      stream.close();
      deframer.deframe(buffer(new byte[0]));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    @Test
    assertNull(tracer.nextOutboundEvent());
        });
import java.io.ByteArrayOutputStream;
        assertThat(e).hasMessageThat()
@RunWith(Enclosed.class)
        deframer.request(1); // process the 20-byte empty GZIP stream, to get stalled=true
    @Test
      } else {
 * Unless required by applicable law or agreed to in writing, software
import com.google.common.primitives.Bytes;
      long skipped = stream.skip(2); // foo|
      verify(listener).deframerClosed(false);
    private StatsTraceContext statsTraceCtx = new StatsTraceContext(new StreamTracer[]{tracer});
              new MessageDeframer.SizeEnforcingInputStream(in, 3, statsTraceCtx);
    private Listener listener = mock(Listener.class);
          while (stream.read() != -1) {

      deframer.deframe(buffer(new byte[]{0, 0, 1, 3}));
      zip.close();
        });
      deframer.closeWhenComplete();
      verifyNoMoreInteractions(listener);
      }
    }
      GZIPOutputStream zip = new GZIPOutputStream(baos);
      // stream currently looks like: |foo
      }
    }
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
/**
    assertEquals(0, tracer.getInboundWireSize());
      verifyNoMoreInteractions(listener);
          String.format(Locale.US, "inboundMessageRead(%d, %d, %d)", i, sizes[i * 2],
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
      }
      return Bytes.asList(ByteStreams.toByteArray(in));

        checkStats(tracer, transportTracer.getStats(), fakeClock,true,
      verify(listener).messagesAvailable(producer.capture());

      assertEquals(2, streams.size());
      } finally {
  private static void checkStats(
    public void sizeEnforcingInputStream_readAtLimit() throws IOException {
import java.io.ByteArrayInputStream;
  private static ReadableBuffer buffer(byte[] bytes) {
    assertEquals(0, sizes.length % 2);
    try {
    }
      }
    public void frameHeaderSplitBetweenBuffers() {
      SizeEnforcingInputStream stream =
    public void smallCombinedPayloads() {
    }
      verify(listener, atLeastOnce()).bytesRead(anyInt());
    if (count > 0) {
    @Parameter // Automatically set by test runner, must be public
      verify(listener).messagesAvailable(producer.capture());
      stream.mark(10); // any large number will work.
      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 1, 3, 0, 0, 0, 0, 2, 14, 15}));
    @Test
    public void sizeEnforcingInputStream_readByteAtLimit() throws IOException {
      deframer.setFullStreamDecompressor(new GzipInflatingBuffer());
  public static class WithAndWithoutFullStreamCompressionTests {

import static org.mockito.Mockito.atLeast;
      verifyNoMoreInteractions(listener);
      stream.skip(2); // foo|
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      deframer.deframe(buffer(new byte[]{0, 0}));
    @Test

      ByteArrayOutputStream baos = new ByteArrayOutputStream();

      verify(listener, atLeastOnce()).bytesRead(anyInt());
      assertEquals(3, skipped);

            .isEqualTo("RESOURCE_EXHAUSTED: Decompressed gRPC message exceeds maximum size 2");


import io.grpc.internal.MessageDeframer.SizeEnforcingInputStream;
      deframer.request(1);
    assertEquals(expectedWireSize, tracer.getInboundWireSize());
      deframer = new MessageDeframer(listener, new Codec.Gzip(), DEFAULT_MAX_MESSAGE_SIZE,

    }
      if (useGzipInflatingBuffer) {
      checkSizeEnforcingInputStreamStats(tracer, 3);
    @Test
              gzipCompressingStream.close();
              buffer.readBytes(gzipCompressingStream, buffer.readableBytes());

    @Test

      zip.write(bytes);
      int read = stream.read(buf, 0, buf.length);
      deframer.request(1);
}
          @Override
              super.addGzippedBytes(ReadableBuffers.wrap(gzippedOutputStream.toByteArray()));
    public void endOfStreamWithPartialMessageShouldNotifyDeframerClosedWithPartialMessage() {
  public static class SizeEnforcingInputStreamTests {
   * @param transportStats the transport level stats counters
      assertEquals("inboundMessage(" + i + ")", tracer.nextInboundEvent());
    public void endOfStreamWithInvalidGzipBlockShouldNotifyDeframerClosedWithPartialMessage() {
      deframer.closeWhenComplete();
      verify(listener).messagesAvailable(producer.capture());
          public void addGzippedBytes(ReadableBuffer buffer) {
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
import java.util.Arrays;


          .messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
      deframer.request(1);
    long expectedUncompressedSize = 0;
      SizeEnforcingInputStream stream =
        stream.close();

    return ReadableBuffers.wrap(bytes);
      assertEquals(2, skipped);
      });
      verify(listener).deframerClosed(true);
              new MessageDeframer.SizeEnforcingInputStream(in, 3, statsTraceCtx);
      SizeEnforcingInputStream stream =
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
import java.util.concurrent.TimeUnit;
      checkStats(tracer, transportTracer.getStats(), fakeClock, useGzipInflatingBuffer, 2, 2);



    }
      }
      int read = stream.read(buf, 0, buf.length);
    @Test
      assertEquals(Bytes.asList(new byte[1000]), bytes(producer.getValue().next()));
      deframer.deframe(ReadableBuffers.wrap(
          .when(listener)
        StatusRuntimeException e = assertThrows(StatusRuntimeException.class,
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
              new MessageDeframer.SizeEnforcingInputStream(in, 2, statsTraceCtx);
import java.util.zip.GZIPOutputStream;
              ByteArrayOutputStream gzippedOutputStream = new ByteArrayOutputStream();
      verify(listener, atLeastOnce()).bytesRead(anyInt());
    @Test
      boolean compressed, long... sizes) {
              {false}, {true}
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);

    @Test
   * @param sizes in the format {wire0, uncompressed0, wire1, uncompressed1, ...}
      stream.close();
import io.grpc.Codec;
import io.grpc.InternalChannelz.TransportStats;
      SizeEnforcingInputStream stream =
      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 2, 3, 14}));
      assertEquals(3, read);
  private static List<Byte> bytes(InputStream in) {
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
import static org.junit.Assert.assertThrows;
import org.junit.Test;

    @Test
      byte[] payload = compress(new byte[1000]);

      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 7, 3, 14, 1, 5, 9}));
        checkStats(tracer, transportTracer.getStats(), fakeClock, false, 1000, 1000);
      assertEquals(Bytes.asList(new byte[]{14, 15}), bytes(streams.get(1).next()));
      checkStats(tracer, transportTracer.getStats(), fakeClock, useGzipInflatingBuffer, 0, 0);
      SizeEnforcingInputStream stream =
    @Test

    }
          }
      deframer.request(1);
   * @param clock the fakeClock to verify timestamp
              statsTraceCtx, transportTracer);
    }

      long skipped = stream.skip(4);

      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 0}));


      doAnswer(
      deframer.deframe(buffer(new byte[]{2, 6}));


      while (stream.read() != -1) {
            }
        assertThat(e).hasMessageThat()
import static org.mockito.Mockito.verify;
      verifyNoMoreInteractions(listener);
  }
      if (useGzipInflatingBuffer) {
      verify(listener).messagesAvailable(producer.capture());
    public static Collection<Object[]> data() {


      deframer.deframe(buffer(new byte[]{0, 0, 0, 0, 1, 3}));
     * Auto called by test.
  @RunWith(Parameterized.class)
    private TransportTracer transportTracer =
    }
      deframer.request(1);
    public void sizeEnforcingInputStream_markReset() throws IOException {
import org.junit.runners.Parameterized.Parameter;
 * limitations under the License.
    } else {


      verifyNoMoreInteractions(listener);
      checkStats(tracer, transportTracer.getStats(), fakeClock, false);
    public void sizeEnforcingInputStream_skipBelowLimit() throws IOException {
public class MessageDeframerTest {
      assertEquals(Bytes.asList(new byte[]{3, 14}), bytes(producer.getValue().next()));
      byte[] buf = new byte[10];
import java.io.InputStream;
    assertEquals(expectedUncompressedSize, tracer.getInboundUncompressedSize());
    @Test
 * You may obtain a copy of the License at

      return Arrays.asList(new Object[][]{
    }

import static org.mockito.Mockito.atLeastOnce;
/*
    public void sizeEnforcingInputStream_readAboveLimit() throws IOException {
      assertEquals(Bytes.asList(new byte[]{3}), bytes(producer.getValue().next()));
              new MessageDeframer.SizeEnforcingInputStream(in, 4, statsTraceCtx);
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);

        checkStats(tracer, transportTracer.getStats(), fakeClock, false, 7, 7);
     */
import java.io.IOException;

 * Copyright 2014 The gRPC Authors
      verifyNoMoreInteractions(listener);
    @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
            @Override
    /**
    } catch (IOException ex) {
      verifyNoMoreInteractions(listener);
      stream.reset(); // f|oo
          new Answer<Void>() {
      assertThat(transportStats.lastMessageReceivedTimeNanos)
import org.mockito.stubbing.Answer;
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    @Test
  /**
              new MessageDeframer.SizeEnforcingInputStream(in, 3, statsTraceCtx);
      SizeEnforcingInputStream stream =
      assertEquals(Bytes.asList(new byte[]{3}), bytes(producer.getValue().next()));
        assertThat(e).hasMessageThat()
      TestBaseStreamTracer tracer, long uncompressedSize) {
    public void sizeEnforcingInputStream_skipAtLimit() throws IOException {
      byte[] buf = new byte[10];
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
import org.junit.experimental.runners.Enclosed;

    }
          }
        stream.close();
    }
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      }
            tracer,
    public boolean useGzipInflatingBuffer;
      stream.close();
  private static byte[] compress(byte[] bytes) {
    public void sizeEnforcingInputStream_skipAboveLimit() throws IOException {
import io.grpc.StatusRuntimeException;
    public void sizeEnforcingInputStream_readByteAboveLimit() throws IOException {
                      gzippedOutputStream);
      checkSizeEnforcingInputStreamStats(tracer, 3);
            .isEqualTo("RESOURCE_EXHAUSTED: Decompressed gRPC message exceeds maximum size 2");
      throw new AssertionError(ex);
      verifyNoMoreInteractions(listener);
      try {
import static org.junit.Assert.assertNull;
            transportTracer.getStats(),

 * See the License for the specific language governing permissions and
import static org.mockito.ArgumentMatchers.anyInt;
    @Test
      ByteArrayInputStream in = new ByteArrayInputStream("foo".getBytes(StandardCharsets.UTF_8));
    assertNull(tracer.nextOutboundEvent());
              new MessageDeframer.SizeEnforcingInputStream(in, 2, statsTraceCtx);
      verifyNoMoreInteractions(listener);
      } else {
          tracer.nextInboundEvent());
      verifyNoMoreInteractions(listener);
      assertEquals(3, skipped);
package io.grpc.internal;
 */
    private TestBaseStreamTracer tracer = new TestBaseStreamTracer();
import static org.mockito.Mockito.verifyNoMoreInteractions;
        verify(listener, atLeast(1)).bytesRead(anyInt());
    public void setUp() {
      deframer.closeWhenComplete();
      verify(listener, atLeastOnce()).bytesRead(anyInt());
import java.nio.charset.StandardCharsets;
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      checkStats(tracer, transportTracer.getStats(), fakeClock, useGzipInflatingBuffer, 1, 1);
      // Create new deframer to allow writing bytes directly to the GzipInflatingBuffer
    try {
              throw new RuntimeException(e);
      deframer.request(1);
            DEFAULT_MAX_MESSAGE_SIZE, statsTraceCtx, transportTracer);
    }

      byte[] buf = new byte[10];
      expectedWireSize += sizes[i * 2];
      verify(listener).messagesAvailable(producer.capture());
  }
      if (useGzipInflatingBuffer) {

      verify(listener).messagesAvailable(producer.capture());
      deframer.deframe(buffer(Bytes.concat(header, payload)));

    for (int i = 0; i < count; i++) {
import org.junit.runner.RunWith;
    }
      List<StreamListener.MessageProducer> streams = producer.getAllValues();
      while (stream.read() != -1) {
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
    public void simplePayload() {
    @Parameters(name = "{index}: useGzipInflatingBuffer={0}")
    public void emptyPayload() {
 */
    public void endOfStreamWithPayloadShouldNotifyEndOfStream() {
      assertEquals(Bytes.asList(new byte[]{3}), bytes(streams.get(0).next()));
import org.mockito.invocation.InvocationOnMock;
    }
            } catch (IOException e) {

    assertEquals(uncompressedSize, tracer.getInboundUncompressedSize());
      verifyNoMoreInteractions(listener);
      assertTrue(payload.length < 100);
              deframer.request(1);
      deframer.closeWhenComplete();
      deframer.request(2);
      fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
      deframer.deframe(buffer(new byte[1]));
      deframer.closeWhenComplete();
    }
    private final FakeClock fakeClock = new FakeClock();
    }
    @Test
      stream.skip(1); // f|oo
 * Tests for {@link MessageDeframer}.
      MessageDeframer deframer = new MessageDeframer(listener, Codec.Identity.NONE,
      TestBaseStreamTracer tracer, TransportStats transportStats, FakeClock clock,
    @Test
    long expectedWireSize = 0;
      verify(listener, atLeastOnce()).bytesRead(anyInt());
      assumeTrue("test only valid for full-stream compression", useGzipInflatingBuffer);
              OutputStream gzipCompressingStream = new GZIPOutputStream(
import static org.mockito.Mockito.mock;
      assertEquals(Bytes.asList(new byte[]{3}), bytes(producer.getValue().next()));
      deframer.request(1);
import io.grpc.StreamTracer;
    public void compressed() {
    }

          .isEqualTo(clock.getTimeProvider().currentTimeNanos());

      stream.close();
   */
