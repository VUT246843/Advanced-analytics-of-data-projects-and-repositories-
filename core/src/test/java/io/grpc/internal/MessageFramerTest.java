    assertEquals(1, allocator.allocCount);
  }
    verifyNoMoreInteractions(sink);
import org.mockito.Captor;
    writeKnownLength(framer, new byte[]{3});

import java.util.Locale;
    verifyNoMoreInteractions(sink);
  }
import static org.mockito.Mockito.verifyNoInteractions;
  @Test
    assertEquals(1, allocator.allocCount);
  }

    framer.flush();
  public void frameHeaderSplitBetweenSinks() {

    public WritableBuffer allocate(int capacityHint) {
    verify(sink).deliverFrame(toWriteBufferWithMinSize(new byte[] {1, 3}, 12), false, true, 0);
    writeUnknownLength(framer, new byte[1000]);

    }
  @Test
import io.grpc.internal.testing.TestStreamTracer.TestBaseStreamTracer;
 */

    framer.flush();
    framer.flush();
    writeKnownLength(framer, new byte[0]);
    ByteWritableBuffer buffer = frameCaptor.getAllValues().get(0);
    byte[] data = new byte[5];
    }
          tracer.nextOutboundEvent());
    checkStats(0, 0);
 * Licensed under the Apache License, Version 2.0 (the "License");
  public final MockitoRule mocks = MockitoJUnit.rule();
    public int writableBytes() {
    framer.flush();
    // Check the header
    byteBuf.order(ByteOrder.BIG_ENDIAN);
  }
    framer.close();
  public void largerFrameSize() {
 * Tests for {@link MessageFramer}.
    writeUnknownLength(framer, new byte[0]);
    writeKnownLength(framer, new byte[]{3, 14});
  }
      public void deliverFrame(
  }
    framer = new MessageFramer(sink, allocator, statsTraceCtx);
import org.junit.runners.JUnit4;
  public void dontCompressIfNotRequested() {
      return new ByteWritableBuffer(Math.min(maxSize, Math.max(capacityHint, minSize)));
    verify(sink).deliverFrame(frameCaptor.capture(), eq(false), eq(true), eq(1));
    checkStats(1000, 1000);
    framer.setMessageCompression(true);
    writeKnownLength(framer, new byte[]{3, 14});
    checkStats(0, 0);
    buffer.write(data, 0, data.length);
    assertEquals(1, allocator.allocCount);
        .setMessageCompression(false);
  }

        return false;
/**
    checkStats(0, 0);
      data = new byte[maxFrameSize];
    for (int i = 0; i < count; i++) {

    verifyNoMoreInteractions(sink);
    // MessageDeframerTest tests with a client-side StatsTraceContext, so here we test with a
    }
          count++;

    // compressed.
    assertEquals(buffer.data.length - 5 , length);
    return buffer;
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {0, 0, 0, 0, 2}), false, false, 0);
  }
    assertTrue(length < 1000);
    byte[] data;
    public int maxSize;
    ByteWritableBuffer buffer = frameCaptor.getValue();
      assertEquals("outboundMessage(" + i + ")", tracer.nextOutboundEvent());
        }
  public void flushIsIdempotent() {
import static org.mockito.Mockito.times;
/*
    assertEquals(0, sizes.length % 2);
    checkStats(2, 2);
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.mockito.Mock;
  static class ByteWritableBuffer implements WritableBuffer {
    assertEquals(5, frameCaptor.getAllValues().get(0).readableBytes());
    allocator = new BytesWritableBufferAllocator(12, 12);
      return data.length - writeIdx;
  }
  public void compressed() {
  public void smallPayloadsShouldBeCombined() {
    @Override
    int size() {

    assertEquals(3, allocator.allocCount);
import static org.junit.Assert.assertEquals;
    assertEquals(frameCaptor.getAllValues().get(1).size(), length);

    checkStats(1000, 1000);
    // The GRPC header is written first as a separate frame.
    framer.flush();
  private static WritableBuffer toWriteBuffer(byte[] data) {
    public int readableBytes() {
    allocator = new BytesWritableBufferAllocator(12, 12);
    framer.close();
    verify(sink).deliverFrame(
    // Check the header
    framer = new MessageFramer(sink, allocator, statsTraceCtx);
import org.junit.Rule;
    verifyNoInteractions(sink);
    @Override

import java.io.BufferedInputStream;
  private MessageFramer.Sink sink;
  @Test

    data[3] = 3;




  @Test
  @Test
    framer.close();
            toWriteBuffer(new byte[] {0, 0, 0, 0, 3, 3, 14, 1, 0, 0, 0, 0}), false, false, 2);
        toWriteBuffer(new byte[] {0, 0, 0, 0, 8, 3, 14, 1, 5, 9, 2, 6}), false, false, 1);
  }
    writeKnownLength(framer, new byte[]{14});

      return readableBytes() == other.readableBytes()
      return writeIdx;


    // One alloc for the header
import org.mockito.junit.MockitoJUnit;
import java.io.ByteArrayInputStream;
      System.arraycopy(bytes, srcIndex, data, writeIdx, length);
    assertEquals(1000, length);
  @Test
      @Override
import java.nio.ByteOrder;
    allocator = new BytesWritableBufferAllocator(100, Integer.MAX_VALUE);
import java.nio.ByteBuffer;
  }
  public void closeWithoutBufferedFrameGivesNullBuffer() {
  /** Set up for test. */
 * distributed under the License is distributed on an "AS IS" BASIS,
    // Check the header
      if (!(buffer instanceof ByteWritableBuffer)) {

    assertEquals(0x0, buffer.data[0]);
        toWriteBuffer(new byte[] {0, 0, 0, 0, 7, 3, 14, 1, 5, 9, 2, 6}), true, true, 1);
    // TODO(carl-mastrangelo): add framer.flush() here.

  @Test
          framer.close();
    framer = new MessageFramer(reentrant, allocator, statsTraceCtx);
    verifyNoMoreInteractions(sink);
    BytesWritableBufferAllocator(int minSize, int maxSize) {
    framer.flush();
    verifyNoMoreInteractions(sink);
    assertEquals(500, frameCaptor.getAllValues().get(2).readableBytes());
  static class BytesWritableBufferAllocator implements WritableBufferAllocator {

    public void write(byte[] bytes, int srcIndex, int length) {
 * Copyright 2014 The gRPC Authors
    assertEquals(0x1, buffer.data[0]);
    verifyNoMoreInteractions(sink);
        toWriteBuffer(new byte[] {0, 0, 0, 0, 1, 3, 0, 0, 0, 0, 1, 14}), false, true, 2);
    // setMessageCompression should default to true

import io.grpc.Codec;

 * you may not use this file except in compliance with the License.

    ByteWritableBuffer buffer = frameCaptor.getAllValues().get(0);
        .setCompressor(new Codec.Gzip());
    checkStats(2, 2);
    writeKnownLength(framer, new byte[1000]);
  }
    assertEquals(1, allocator.allocCount);
    byteBuf.order(ByteOrder.BIG_ENDIAN);
    // On flush third buffer written with flish = true
    framer.flush();
  }
import static org.junit.Assert.assertTrue;
  @Test
package io.grpc.internal;

    writeUnknownLength(framer, new byte[]{3, 14});
    public boolean equals(Object buffer) {
  private final TestBaseStreamTracer tracer = new TestBaseStreamTracer();
    // We purposefully don't check the last byte of length, since that depends on how exactly it
 *
  }

      }
    int length = byteBuf.getInt();
    verify(sink).deliverFrame(frameCaptor.capture(), eq(false), eq(true), eq(1));
    allocator = new BytesWritableBufferAllocator(100, Integer.MAX_VALUE);

  }
import static org.mockito.Mockito.verify;
    // The GRPC header is written first as a separate frame
    framer.flush();
    writeKnownLength(framer, new byte[]{3, 14, 1, 5, 9, 2, 6, 5});
    framer.flush();
    long expectedUncompressedSize = 0;

    assertNull(tracer.nextInboundEvent());
    verify(sink).deliverFrame(

    writeKnownLength(framer, new byte[1000]);

    framer.writePayload(new BufferedInputStream(new ByteArrayInputStream(bytes)));
    assertEquals(0x0, buffer.data[0]);
  private static WritableBuffer toWriteBufferWithMinSize(byte[] data, int minFrameSize) {
    verifyNoMoreInteractions(sink);
        if (count == 0) {
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {0, 0, 0, 0, 0}), false, true, 1);
    // Header and first chunk written with flush = false
public class MessageFramerTest {
  public void setUp() {
      return Arrays.hashCode(data) + writableBytes() + readableBytes();
 * See the License for the specific language governing permissions and
      expectedUncompressedSize += sizes[i * 2 + 1];
  @Test
import io.grpc.StreamTracer;
    checkStats(1000, 1000);

    @Override
    }
    public int hashCode() {

   * @param sizes in the format {wire0, uncompressed0, wire1, uncompressed1, ...}
import org.junit.Test;
    statsTraceCtx = new StatsTraceContext(new StreamTracer[]{tracer});
   * Verify stats were published through the tracer.

    int count = sizes.length / 2;
    ByteWritableBuffer buffer = frameCaptor.getAllValues().get(0);
    // compressed.
    framer.flush();
    // The message count is only bumped when a message is completely written.
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {0, 0, 0, 0, 0}), false, true, 1);
    }

    ByteBuffer byteBuf = ByteBuffer.wrap(buffer.data, 1, 4);
  }
   *
  public void closeCombinedWithFullSink() {
    verify(sink).deliverFrame(frameCaptor.capture(), eq(false), eq(true), eq(1));
  public void emptyPayloadYieldsFrame() {
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {0, 0, 0, 0, 0}), false, true, 1);
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {5}), false, true, 0);
    return toWriteBufferWithMinSize(data, 0);
  @Test
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {0, 0, 0, 0, 2, 3, 14}), false, true, 1);

 * Unless required by applicable law or agreed to in writing, software
import org.mockito.junit.MockitoRule;

      }

    framer.setCompressor(new Codec.Gzip());
    framer = new MessageFramer(sink, allocator, statsTraceCtx)
  }
  public void closeIsRentrantSafe() {
      this.maxSize = maxSize;
    ByteBuffer byteBuf = ByteBuffer.wrap(buffer.data, 1, 4);
    assertEquals(expectedWireSize, tracer.getOutboundWireSize());
  private MessageFramer framer;
    framer.flush();

    // compressed data should be smaller than uncompressed data.
import static org.mockito.Mockito.verifyNoMoreInteractions;
  @Test
  @Test
    writeKnownLength(framer, new byte[1000]);
    allocator = new BytesWritableBufferAllocator(100, Integer.MAX_VALUE);
    writeKnownLength(framer, new byte[]{3, 14});
    // Force payload to be split into two chunks
    checkStats(8, 8);
      allocCount++;
  public void dontCompressIfNoEncoding() {
    checkStats(length, 1000);
    @Override

    verify(sink).deliverFrame(
      data[writeIdx++] = b;
    }
    @Override
 */


          && Arrays.equals(Arrays.copyOf(data, readableBytes()),
      assertEquals(
    }
  /**
    framer = new MessageFramer(sink, allocator, statsTraceCtx);
    assertEquals(2, allocator.allocCount);
    framer.flush();
  public void payloadSplitBetweenSinks() {
    writeKnownLength(framer, new byte[]{3, 14, 1, 5, 9, 2, 6});
    @Override
  }
import static org.junit.Assert.assertNull;
  public void simpleUnknownLengthPayload() {
          WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {
  private ArgumentCaptor<ByteWritableBuffer> frameCaptor;
    checkStats(7, 7);
  @Test

import java.util.Arrays;
    // The message count is only bumped when a message is completely written.
    };
  }
    verify(sink).deliverFrame(frameCaptor.capture(), eq(false), eq(true), eq(1));
import org.junit.runner.RunWith;
  }
  public void simplePayload() {
    // server-side StatsTraceContext.
    @Override
import static org.mockito.ArgumentMatchers.eq;
    framer = new MessageFramer(sink, allocator, statsTraceCtx);
    public void write(byte b) {
    ByteWritableBuffer(int maxFrameSize) {
    verifyNoMoreInteractions(sink);
        .setCompressor(new Codec.Gzip())
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {0, 0, 0, 0, 2, 3, 14}), false, true, 1);
    // The GRPC header is written first as a separate frame
  @Before

    byte[] data = new byte[1005];
          fail("received event from reentrant call to close");

  }
          String.format(
    }

    verifyNoMoreInteractions(sink);
    public int allocCount = 0;
    checkStats(3, 3, 1, 1);
    verify(sink).deliverFrame(toWriteBuffer(new byte[] {3, 14}), false, true, 1);
    framer = new MessageFramer(sink, allocator, statsTraceCtx);
      ByteWritableBuffer other = (ByteWritableBuffer) buffer;
    framer.flush();
    writeKnownLength(framer, new byte[]{3});
    verify(sink).deliverFrame(frameCaptor.capture(), eq(false), eq(true), eq(1));
    // header has fixed length of 5 and specifies correct length
  public void emptyUnknownLengthPayloadYieldsFrame() {
    assertEquals(500, frameCaptor.getAllValues().get(1).readableBytes());
  @Test
  public void largerFrameSizeUnknownLength() {
      writeIdx += length;
 *
  }
    ByteBuffer byteBuf = ByteBuffer.wrap(buffer.data, 1, 4);
    assertEquals(2, allocator.allocCount);

    verify(sink, times(2)).deliverFrame(frameCaptor.capture(), eq(false), eq(false), eq(0));
    assertNull(tracer.nextOutboundEvent());

  private BytesWritableBufferAllocator allocator =
      this.minSize = minSize;
        } else {
      expectedWireSize += sizes[i * 2];
import static org.junit.Assert.fail;
    data[4] = (byte) 232;
    verify(sink).deliverFrame(frameCaptor.capture(), eq(false), eq(false), eq(0));


import org.junit.Before;

    assertEquals(2, allocator.allocCount);
    }
@RunWith(JUnit4.class)
import org.mockito.ArgumentCaptor;
    framer.flush();
    public int minSize;
    assertEquals(toWriteBuffer(data), buffer);
    MessageFramer.Sink reentrant = new MessageFramer.Sink() {
      return writeIdx;
 *
  @Mock

      new BytesWritableBufferAllocator(1000, 1000);
    verifyNoMoreInteractions(sink);

  private void checkStats(long... sizes) {

    int length = byteBuf.getInt();
  private StatsTraceContext statsTraceCtx;
    @Override
  @Captor
    writeKnownLength(framer, new byte[1000]);
    framer = new MessageFramer(sink, allocator, statsTraceCtx)
    assertEquals(1, allocator.allocCount);
    writeKnownLength(framer, new byte[]{});
    verifyNoMoreInteractions(sink);
    long expectedWireSize = 0;
  public void zeroLengthCompressibleMessageIsNotCompressed() {
    data[3] = 3;
    // Header is written first, then payload
  private static void writeUnknownLength(MessageFramer framer, byte[] bytes) {
    assertEquals(1000, length);
      data = null;
  }
    }
    writeKnownLength(framer, new byte[]{3, 14, 1});

    verifyNoMoreInteractions(sink);
    verifyNoMoreInteractions(sink);
    framer.writePayload(new ByteArrayInputStream(bytes));
}
    verifyNoMoreInteractions(sink);
    data[4] = (byte) 232;
    // We purposefully don't check the last byte of length, since that depends on how exactly it
    }
    checkStats(2, 2);
    framer = new MessageFramer(sink, allocator, statsTraceCtx)
    checkStats();
 * limitations under the License.

    allocator = new BytesWritableBufferAllocator(500, 500);
    assertEquals(buffer.data.length - 5 , length);
  @Test
    byteBuf.order(ByteOrder.BIG_ENDIAN);
  }
    checkStats(1, 1, 1, 1);
    assertEquals(1, allocator.allocCount);
    private int writeIdx;
              Locale.US, "outboundMessageSent(%d, %d, %d)", i, sizes[i * 2], sizes[i * 2 + 1]),
 *     http://www.apache.org/licenses/LICENSE-2.0

  @Rule
  }
        .setMessageCompression(true);
    allocator = new BytesWritableBufferAllocator(0, 10000);
      int count = 0;

    ByteWritableBuffer buffer = new ByteWritableBuffer(Math.max(data.length, minFrameSize));
  private static void writeKnownLength(MessageFramer framer, byte[] bytes) {
    assertEquals(1, allocator.allocCount);
            Arrays.copyOf(other.data, readableBytes()));
    assertEquals(expectedUncompressedSize, tracer.getOutboundUncompressedSize());
    framer.flush();
    assertEquals(toWriteBuffer(data), frameCaptor.getAllValues().get(0));
    checkStats(1000, 1000);

    public void release() {
    verify(sink).deliverFrame(
    assertEquals(1005, buffer.size());
    int length = byteBuf.getInt();
    assertEquals(0, allocator.allocCount);
    verify(sink).deliverFrame(null, true, true, 0);
  @Test

   */
 * You may obtain a copy of the License at
    verifyNoMoreInteractions(sink);

  @Test
    verifyNoMoreInteractions(sink);
