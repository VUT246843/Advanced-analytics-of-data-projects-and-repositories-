
          "When tail is expanded, the number of components in the cumulation must not change")
      assertEquals(1, composite.refCnt());
    }
    private NettyAdaptiveCumulator throwingCumulator;
    @Test
    private ByteBuf in;
      //        r        w

        if (in != null) {
import com.google.common.collect.ImmutableList;


      ByteBuf replacedTail = composite.component(composite.numComponents() - 1);
    @Test
      // Composite component count shouldn't change.
      CompositeByteBuf cumulation = (CompositeByteBuf) cumulator.cumulate(alloc, contiguous, in);
        throwingCumulator.cumulate(mockAlloc, contiguous, in);
import org.junit.runners.JUnit4;

          // so it's not added to the composite byte buf. The tail is added as the first component.
 *


import io.netty.buffer.CompositeByteBuf;

    @Test
                                                       ByteBuf buffer) {
      assertEquals(expectedReallocatedTailCapacity, replacedTail.capacity());
      // cumulation will contain the discarded part of the tail: "---".
    @Test
      ByteBuf head = alloc.buffer().writeBytes(compositeHeadData.getBytes(US_ASCII));
          throw expectedError;
import static org.mockito.Mockito.mock;
    @Before
      in.writeCharSequence(inSuffixOverFastBytes, US_ASCII);
    @Parameters(name = "composeMinSize={0}, tailData=\"{1}\", inData=\"{2}\"")
      assertTailExpanded(EXPECTED_TAIL_DATA.concat(inSuffixOverFastBytes), expectedTailCapacity);
      // Composite cumulation is retained and owns the new tail.
    // Represent data as immutable ASCII Strings for easy and readable ByteBuf equality assertions.
      assertWithMessage("Incoming buffer is fully read").that(in.isReadable()).isFalse();

    @After
    public void mergeWithCompositeTail_tailExpandable_reallocateInMemory() {
      String tailSuffixFullCapacity = Strings.repeat("a", tail.maxWritableBytes());
          headData
        // Initial composite cumulation owned by the caller in this case, so it isn't released.
      // Execute the merge logic.
      assume().that(tail.readableBytes() + in.readableBytes()).isAtLeast(composeMinSize);
        // Because of error, ownership shouldn't have changed so should not have been released.
      // apply fastWrite technique. Even when fast write is possible, it will fall back to
    public void cumulate_compositeCumulation_inputReleasedOnError() {
      assertWithMessage("Replaced tail released once.")
      // Incoming data and indexes:
          // Test without the "head" component. Empty string is equivalent of fully read buffer,
        in = null; // On success it would be released
      CompositeByteBuf composite = alloc.compositeBuffer().addFlattenedComponents(true, contiguous);
      return cartesianProductParams(compositeHeadData, compositeReaderIndex);
      composite.addFlattenedComponents(true, tail);
      // 1. Initial readable bytes of the tail not changed
    @Test
  /**

      cumulation.release();
        }
      } finally {
      ByteBuf cumulation = cumulator.cumulate(alloc, contiguous, in);
    public void tearDown() {
    @Test
package io.grpc.netty;
    }
          ByteBufUtil.writeAscii(alloc, "56789"));

      int newTailSize = tail.readableBytes() + in.readableBytes();
      // After tail is changes for each test scenario, it's added to the composite buffer.
      // 3. Discardable bytes (0 < discardable < readerIndex) of the incoming buffer are discarded.
    private final ByteBuf contiguous = ByteBufUtil.writeAscii(alloc, DATA_INITIAL);
    @Test
      // 1. Discardable bytes (0 < discardable < readerIndex) of the tail are discarded.
    @Test
 * Copyright 2020 The gRPC Authors
      int cumulationOriginalComponentsNum = composite.numComponents();
      //     r   w
        public CompositeByteBuf addFlattenedComponents(boolean increaseWriterIndex,
      CompositeByteBuf composite = alloc.compositeBuffer().addFlattenedComponents(true, contiguous);
 * distributed under the License is distributed on an "AS IS" BASIS,
    }

        assertEquals(0, compositeThrows.numComponents());
     * <p>Test cases when the cumulation contains components, other than tail, and could be

      tail = alloc.buffer(TAIL_DATA.length(), TAIL_MAX_CAPACITY)
  }
 */
      // The default state of the tail before each test: tail is full, but expandable (the data uses
      // Verify the capacity of reallocated tail.
      int expectedReallocatedTailCapacity = alloc
      assume().withMessage("Netty 4.1.111 doesn't work with NettyAdaptiveCumulator")
      List<?> inData = ImmutableList.of("", DATA_INCOMING);
      tail = ByteBufUtil.writeAscii(alloc, tailData);
        fail("Cumulator didn't throw");
      // Fill in tail to the maxCapacity.
    private ByteBuf tail;
      // Both in and contiguous are retained by cumulation.
      assertEquals(DATA_INCOMING, composite.component(1).toString(US_ASCII));
      NettyAdaptiveCumulator cumulator = new NettyAdaptiveCumulator(1024);
      assertEquals(1, contiguous.refCnt());
      // int tailFastCapacity = tail.writerIndex() + tail.maxFastWritableBytes();
      try {
      // Verify resulting cumulation.
      assertEquals(DATA_INITIAL, cumulation.component(0).toString(US_ASCII));
      // on the CompositeByteBuf, adding the tail back results in the discarded bytes of the tail
import org.junit.Test;
    private static final String INCOMING_DATA_READABLE = "+incoming";
        // New buffer released
      };
          0,
      in = ByteBufUtil.writeAscii(alloc, inData);
    private static final String DATA_INITIAL = "0123";
    }
      // 1. Full composite head, including discardable bytes
      // not added to the cumulator during setUp() stage. It is to be manipulated by tests to
      tail.writeCharSequence(tailSuffixFullCapacity, US_ASCII);
import com.google.common.collect.Lists;




      composite.readerIndex(compositeReaderIndexBounded);

          // To limit the testing scope to NettyAdaptiveCumulator.cumulate(), always compose
    }


    @Test
      int expectedCumulationCapacity = compositeHeadData.length() + expectedTailReadable.length();

      composite.addFlattenedComponents(true, tail);
      assertExpectedCumulation(newTail, expectedTailReadableData, compositeReaderIndexBounded);
        compositeRo.release();
      composite.addFlattenedComponents(true, tail);
        assertEquals(0, tail.refCnt());

      assume().that(composite.numComponents()).isGreaterThan(0);
      // discard+incoming
      // The reader index only looks at what's readable in the composite byte buf, so
     * Cartesian product of the test values.


    public void cumulate_notReadableCumulation_replacedWithInputAndReleased() {
      int fitCapacity = tail.capacity() + INCOMING_DATA_READABLE.length();
    public static Collection<Object[]> params() {
    // Composite buffer to be used in tests.

      // discardable bytes of head and tail doesn't count.

      // what NettyAdaptiveCumulator.cumulate() does in the case the cumulation has refCnt != 1.
    private static final String TAIL_DATA_READABLE = "tail";
    public void mergeWithCompositeTail_tailExpandable_write() {
import org.junit.runners.Parameterized.Parameters;
  }
      // Writer index at the end
    private static final ByteBufAllocator alloc = new UnpooledByteBufAllocator(false);
import static com.google.common.truth.TruthJUnit.assume;
      assertEquals(1, in.refCnt());
    public void mergeWithCompositeTail_tailNotExpandable_mergedReleaseOnThrow() {

      // Start with a regular cumulation and add the buf as the only component.
        fail("Cumulator didn't throw");
        assertSame(expectedError, actualError);
      List<?> composeMinSize = ImmutableList.of(0, 9, 10, 11, Integer.MAX_VALUE);


      assertThat(in.readableBytes()).isAtMost(tail.maxWritableBytes());
        ByteBuf newTail, String expectedTailReadable, int expectedReaderIndex) {


      assertThat(in.readableBytes()).isAtMost(tail.writableBytes());
  private static Collection<Object[]> cartesianProductParams(List<?>... lists) {
    }
        // Composite cumulation is retained
      assertEquals(1, in.refCnt());
    }
      // Confirm it fits.
      in.release();
import org.junit.runners.Parameterized;

      assertFalse(contiguous.isReadable());
      composite.readerIndex(compositeReaderIndexBounded);
      return cartesianProductParams(composeMinSize, tailData, inData);
        @Override

import static org.mockito.ArgumentMatchers.anyInt;
      @SuppressWarnings("InlineMeInliner") // Requires Java 11

          .that(newTailDataDiscardable).isEqualTo(TAIL_DATA_DISCARDABLE);
public class NettyAdaptiveCumulatorTest {
    }
    // Use pooled allocator to have maxFastWritableBytes() behave differently than writableBytes().
      CompositeByteBuf compositeThrows = new CompositeByteBuf(alloc, false, Integer.MAX_VALUE,
      // Note that addFlattenedComponents() does not add completely read buffer, which covers
      composite.addFlattenedComponents(true, tail);
    public void shouldCompose_emptyComposite() {
      // cover different cases.
    }
        }
      // Verify expanded capacity.
        @Override
        public CompositeByteBuf addFlattenedComponents(boolean increaseWriterIndex,
        assertEquals(0, newComposite.refCnt());
      // The "tail" component. It also represents existing data in the cumulator, but it's
        void addInput(ByteBufAllocator alloc, CompositeByteBuf composite, ByteBuf in) {
    @Test
      assume().that(composite.numComponents()).isEqualTo(0);
    private ByteBuf in;
     * Cartesian product of the test values.
     * partially read. This is needed to verify the correctness if reader and writer indexes of the
      // If the reader index of the tail is not manually corrected, the resulting
      ByteBuf newTail = composite.component(composite.numComponents() - 1);
     */
      contiguous.readerIndex(contiguous.writerIndex());
    private CompositeByteBuf composite;
  }
import static com.google.common.truth.Truth.assertThat;
      @SuppressWarnings("InlineMeInliner") // Requires Java 11
      // ----tail

     */
        assertEquals(0, in.refCnt());
        new UnsupportedOperationException();
    private static final int TAIL_MAX_CAPACITY = 128;

      // Verify the readable part of the cumulation:
 *     http://www.apache.org/licenses/LICENSE-2.0

import org.junit.runners.Parameterized.Parameter;
          .that(tail.refCnt()).isEqualTo(taiOriginalRefCount - 1);
 * limitations under the License.
        // Because of error, ownership shouldn't have changed so should not have been released.
      // Make input larger than tailFastCapacity
      };
      // only the internal Component offsets. When the cumulator attempts to append the input to
        assertEquals(1, compositeThrows.refCnt());
   * Miscellaneous tests for {@link NettyAdaptiveCumulator#mergeWithCompositeTail} that don't

      CompositeByteBuf compositeRo = new CompositeByteBuf(alloc, false, Integer.MAX_VALUE,
    public void tearDown() {
    private static final String TAIL_DATA_DISCARDABLE = "---";
import io.netty.buffer.ByteBuf;
 *
      ByteBuf newTail = alloc.buffer(alloc.calculateNewCapacity(newTailSize, Integer.MAX_VALUE));
      // After the tail is added to the composite cumulator, advance the reader index to
      assertEquals(DATA_CUMULATED, composite.toString(US_ASCII));

    }
      // original underlying buffer.
      // Read composite1 buf to the beginning of the numbers.
      int expectedTailCapacity = alloc.calculateNewCapacity(newTailSize, Integer.MAX_VALUE);
      CompositeByteBuf cumulation = (CompositeByteBuf) cumulator.cumulate(alloc, composite2,
      CompositeByteBuf composite2 =
      assertEquals(1, in.refCnt());

    private final ByteBufAllocator alloc = new PooledByteBufAllocator();
import org.junit.Before;
      assertThat(cumulation.numComponents()).isEqualTo(1);
    private static final String DATA_INITIAL = "0123";
      // 2. Expanded tail readable bytes
      }
import static org.junit.Assert.assertFalse;
      // Because the readerIndex on the tail buffer is not adjusted during the read operation

    }

      assertThat(in.readableBytes()).isGreaterThan(tail.maxFastWritableBytes());
      int tailFastCapacity = tail.writerIndex() + tail.maxFastWritableBytes();
 *
      // And new writer index at the new data's length.
      cumulation.release();
    private static final String EXPECTED_TAIL_DATA = "tail+incoming";
    }
  }
  }
    private static final int TAIL_READER_INDEX = TAIL_DATA_DISCARDABLE.length();
import static org.junit.Assert.assertTrue;
          .writeBytes(INCOMING_DATA_READABLE.getBytes(US_ASCII))
        }
          // Test with the "head" component, so the tail is added as the second component.
      assertThat(composite2.toString(US_ASCII)).isEqualTo("01234");
    }
      // The old tail must be released once (have one less reference).
    }
        // Input must be released unless its ownership has been to the composite cumulation.
      assertTailExpanded(EXPECTED_TAIL_DATA, tailFastCapacity);
      NettyAdaptiveCumulator.mergeWithCompositeTail(alloc, composite, in);
      int newTailSize =  tail.readableBytes() + inSuffixOverFastBytes.length();
      // all initial capacity, but not maximum capacity).
import io.netty.buffer.ByteBufAllocator;

        assertSame(expectedError, actualError);
          throw throwingCumulatorError;
          tail) {
        assertSame(throwingCumulatorError, actualError);
      assertEquals(1, cumulation.refCnt());
      assertEquals(expectedReaderIndex, composite.readerIndex());
      // Cumulation capacity includes:
    private final ByteBuf in = ByteBufUtil.writeAscii(alloc, DATA_INCOMING);
      composite.addFlattenedComponents(true, tail.asReadOnly());
        assertEquals(1, in.refCnt());
    @Parameters(name = "compositeHeadData=\"{0}\", compositeReaderIndex={1}")
      } finally {
      int compositeReaderIndexBounded = Math.min(compositeReaderIndex, composite.writerIndex());

      assertEquals(expectedNewTailCapacity, newTail.capacity());
    private void assertTailExpanded(String expectedTailReadableData, int expectedNewTailCapacity) {
      assertExpectedCumulation(replacedTail, expectedTailReadable, compositeReaderIndexBounded);
@RunWith(Enclosed.class)
        in = null; // On success it would be released
      composite.addFlattenedComponents(true, head);
      //
  @RunWith(JUnit4.class)

    @Before
import static org.junit.Assert.fail;


      // 2. Discardable bytes (0 < discardable < readerIndex) of the incoming buffer are discarded.
      };
import io.netty.buffer.UnpooledByteBufAllocator;
      // Confirm that the tail can be expanded fast to fit the incoming data.
      List<?> tailData = ImmutableList.of("", DATA_INITIAL);
      cumulator = new NettyAdaptiveCumulator(0) {

          // Within the head (when present) or the tail
      // The "head" component. It represents existing data in the cumulator.
    }
        assertEquals(0, newTail.refCnt());
      // Discardable bytes (0 < discardable < readerIndex) of the tail are kept as is.
      assertEquals(DATA_INCOMING, cumulation.component(1).toString(US_ASCII));
    /**
  public static class ShouldComposeTests {
      // Create underlying buffer spacious enough for the test data.
        fail("Cumulator didn't throw");
    // Buffers for testing
import static com.google.common.truth.Truth.assertWithMessage;
      // Verify incoming buffer.
    @Test
      assertTailExpanded(EXPECTED_TAIL_DATA, fitCapacity);
  }
      composite.release();

    public void shouldCompose_composeMinSizeReached() {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
        fail("Cumulator didn't throw");
 * You may obtain a copy of the License at
    }
      assertTailReplaced();
      // Confirm the assumption that new capacity is produced by alloc.calculateNewCapacity().

      assertWithMessage("Incoming buffer is released").that(in.refCnt()).isEqualTo(0);
      } catch (UnsupportedOperationException actualError) {
        if (in != null) {
import org.junit.runner.RunWith;

      // Return our instance of new composite to ensure it's released.
      assume().that(composite.numComponents()).isGreaterThan(0);
      assume().that(tail.readableBytes() + in.readableBytes()).isLessThan(composeMinSize);
      // 1. Readable composite head (initial) data
          composite.addFlattenedComponents(true, in);
          "",
      buf.setByte(5, '*').setByte(11, '$');
      } catch (UnsupportedOperationException actualError) {
      // Throws an error on adding incoming buffer.
      assertEquals(TAIL_READER_INDEX, newTail.readerIndex());
      throwingCumulator = new NettyAdaptiveCumulator(0) {

/*
    private static final String DATA_INCOMING = "456789";
    private NettyAdaptiveCumulator cumulator;
        NettyAdaptiveCumulator.mergeWithCompositeTail(alloc, compositeThrows, in);
    return false;  // Disabled detection because it was unreliable
    @Before

import static org.mockito.Mockito.when;
 * you may not use this file except in compliance with the License.
      ByteBufAllocator mockAlloc = mock(ByteBufAllocator.class);
      assertEquals(DATA_CUMULATED, cumulation.toString(US_ASCII));
      List<?> compositeReaderIndex = ImmutableList.of(
        // Input must be released unless its ownership has been to the composite cumulation.
      String inSuffixOverFastBytes = Strings.repeat("a", tailFastCapacity + 1);
        }
      // produce different buffer write scenarios based on different tail's capacity.
      // 3. Readable part of the incoming data
        assertEquals(1, in.refCnt());
      // Correctness check: we still have a single component, and this component is still the
          .that(usingPre4_1_111_Netty()).isTrue();
    }
      String expectedCumulationData =
      String newTailDataDiscardable = newTail.toString(0, newTail.readerIndex(), US_ASCII);
      try {

      composite.release();
      assertEquals(TAIL_READER_INDEX + expectedTailReadableData.length(),
    private final UnsupportedOperationException throwingCumulatorError =
        // Composite cumulation loses the tail
      // Wrap composite1 into another cumulation. This is similar to
  private static boolean usingPre4_1_111_Netty() {

      } catch (UnsupportedOperationException actualError) {
    @Test
      // Composite writer index must be at the end.
    public static Collection<Object[]> params() {
        void addInput(ByteBufAllocator alloc, CompositeByteBuf composite, ByteBuf in) {
          .writeBytes(TAIL_DATA.getBytes(US_ASCII))
import static org.junit.Assert.assertSame;
import org.junit.After;
          alloc.compositeBuffer(8).addFlattenedComponents(true, composite1);
        assertEquals(1, composite.refCnt());
      assertEquals(expectedTailReadable.length(), replacedTail.writerIndex());
      assertEquals(expectedCumulationCapacity, composite.capacity());
      assertEquals(DATA_INITIAL, composite.component(0).toString(US_ASCII));

    public void setUp() {

      // Tail data and indexes:
          // Within the tail, even if the head is present
    public void cumulate_contiguousCumulation_inputAndNewCompositeReleasedOnError() {
      final UnsupportedOperationException expectedError = new UnsupportedOperationException();
      CompositeByteBuf newComposite = alloc.compositeBuffer(Integer.MAX_VALUE);
      // Verify the readable part of the expanded tail:
        // Previous cumulation is non-composite, so cumulator will create anew composite and add
        // Previous cumulation released because it was owned by the new composite cumulation.
      // The previous operation does not adjust the read indexes of the underlying buffers,
    return Lists.transform(Lists.cartesianProduct(lists), List::toArray);
                                                       ByteBuf buffer) {
          throw expectedError;
     * the indexes out-of-sync with {@code CompositeByteBuf.Component} offsets.

    }
      // Replace '2' with '*', and '8' with '$'.
      // the tail buffer, it extracts it from the cumulation, writes to it, and then adds it back.
      assertThat(in.readableBytes()).isAtMost(tail.maxFastWritableBytes());

    public void mergeWithCompositeTail_outOfSyncComposite() {
import io.netty.buffer.ByteBufUtil;

    @Test
  public static class MergeWithCompositeTailMiscTests {
      // If it's corrected, it will only contain the numbers.
        composite.release();
      // 2. Readable part of the tail
          compositeHeadData.concat(expectedTailReadable).substring(expectedReaderIndex);
      assertFalse(NettyAdaptiveCumulator.shouldCompose(composite, in, composeMinSize));
          headData.length() - 2,
    public void shouldCompose_composeMinSizeNotReached() {
      // Both in and contiguous are retained by cumulation.
          .that(usingPre4_1_111_Netty()).isTrue();
      composite = alloc.compositeBuffer(Integer.MAX_VALUE);
        // Composite cumulation loses the tail
        // both buffers to it.
      assertEquals(1, contiguous.refCnt());
      // reallocating a larger buffer.

    }
      // Reader index must stay where it was
        // Composite cumulation is retained
    @After

      List<?> compositeHeadData = ImmutableList.of(
          .readerIndex(TAIL_READER_INDEX);

    public void mergeWithCompositeTail_tailExpandable_mergedReleaseOnThrow() {
      // In retained by cumulation.
      }

          in.release();
     */

        assertEquals(1, compositeRo.refCnt());
        @Override
    public void mergeWithCompositeTail_tailExpandable_fastWrite() {


      int taiOriginalRefCount = tail.refCnt();
      // to be added back to the cumulator as if they were never read.
          .that(composite.numComponents()).isEqualTo(originalNumComponents);
      int tailFastCapacity =
    // DRY sacrificed to improve readability.
  @RunWith(Parameterized.class)
        assertSame(throwingCumulatorError, actualError);
      assertTailReplaced();
import io.netty.buffer.PooledByteBufAllocator;

      in = alloc.buffer()
    private void assertExpectedCumulation(
      // 3. Readable bytes of the incoming buffer are fully read and appended to the tail.
     * composite cumulation after the merge.
      composite.addFlattenedComponents(true, tail);
      } finally {
      // Verify incoming buffer.
    @Parameter public String compositeHeadData;
      }
          tail.asReadOnly()) {
        assertEquals(0, in.refCnt());
      tail.release();
    /**
      int compositeReaderIndexBounded = Math.min(compositeReaderIndex, composite.writerIndex());
    }
      // 4. Readable bytes of the incoming buffer are fully read and appended to the tail.
  public static class CumulateTests {
      assertTrue(NettyAdaptiveCumulator.shouldCompose(composite, in, composeMinSize));
      ByteBuf buf = alloc.buffer(32).writeBytes("---01234".getBytes(US_ASCII));
     *
      assertThat(cumulation.toString(US_ASCII)).isEqualTo("01*34567$9");
    private static final String TAIL_DATA =  TAIL_DATA_DISCARDABLE + TAIL_DATA_READABLE;
      // Make incoming data fit into tail capacity.
      // Confirm that the tail can only fit incoming data via reallocation.
      assertEquals(1, newTail.refCnt());
    private final ByteBufAllocator alloc = new PooledByteBufAllocator();
          .writeBytes(INCOMING_DATA_DISCARDABLE.getBytes(US_ASCII))
      assume().withMessage("Netty 4.1.111 doesn't work with NettyAdaptiveCumulator")
    }
    // Represent data as immutable ASCII Strings for easy and readable ByteBuf equality assertions.

    private static final String DATA_INCOMING = "456789";
      // To avoid undesirable buffer unwrapping, at the moment adaptive cumulator is set not
      assertWithMessage(

import static org.junit.Assert.assertEquals;
      };
      // the case when compositeHeadData parameter is an empty string.
    private static final String INCOMING_DATA_DISCARDABLE = "discard";
    public void mergeWithCompositeTail_tailNotExpandable_shared() {
    @Parameter(1) public String tailData;
      assertWithMessage("Incoming buffer is fully read").that(in.isReadable()).isFalse();
      // All fits, so tail capacity must stay the same.
      CompositeByteBuf composite1 = alloc.compositeBuffer(8).addFlattenedComponents(true, buf);
    }
    public void cumulate_contiguousCumulation_newCompositeFromContiguousAndInput() {
        throwingCumulator.cumulate(alloc, composite, in);

      assertEquals(0, replacedTail.readerIndex());

      // Since tail discardable bytes are discarded, new reader index must be reset to 0.
      assertWithMessage("Incoming buffer is released").that(in.refCnt()).isEqualTo(0);
      assertSame(composite, cumulator.cumulate(alloc, composite, in));
    private void assertTailReplaced() {
  @RunWith(Parameterized.class)
import static io.netty.util.CharsetUtil.US_ASCII;


        assertEquals(0, compositeRo.numComponents());
      );
import org.junit.experimental.runners.Enclosed;

    }
    @Test
          // Reader in the beginning

      } catch (UnsupportedOperationException actualError) {
    @Test
        // Contiguous still managed by the cumulation
      final UnsupportedOperationException expectedError = new UnsupportedOperationException();
      composite = alloc.compositeBuffer();
        assertEquals(1, contiguous.refCnt());
   */
      assertEquals(expectedTailReadable, replacedTail.toString(US_ASCII));
      // Return our instance of the new buffer to ensure it's released.
      composite.release();
      assertEquals(expectedCumulationData, composite.toString(US_ASCII));
    public void mergeWithCompositeTail_tailNotExpandable_maxCapacityReached() {
        assertEquals(0, contiguous.refCnt());
      composite.addFlattenedComponents(true, tail);
      ByteBufAllocator alloc = new UnpooledByteBufAllocator(false);
      assertEquals(expectedCumulationCapacity, composite.writerIndex());
    private CompositeByteBuf composite;

      assertThat(cumulation.toString(US_ASCII)).isEqualTo("0123456789");
    }

      );
import com.google.common.base.Strings;
      int originalNumComponents = composite.numComponents();
    }
      tail.retain();
    @Parameter public int composeMinSize;
      assertWithMessage("After tail expansion, its discardable bytes should be unchanged")
    @Test
      assertThat(composite1.readCharSequence(3, US_ASCII).toString()).isEqualTo("---");
    @Parameter(2) public String inData;
    public void cumulate_compositeCumulation_inputAppendedAsANewComponent() {
        }
          alloc.calculateNewCapacity(EXPECTED_TAIL_DATA.length(), Integer.MAX_VALUE);
      // Verify resulting cumulation.
    private ByteBuf tail;
          in.release();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      // Verify the readable part of the expanded tail:
      assertEquals(1, cumulation.refCnt());
        compositeThrows.release();



      //
      // Handle the case when reader index is beyond all readable bytes of the cumulation.
    @Test
      // Note that addFlattenedComponents() will not add a new component when tail is not readable.
          .readerIndex(INCOMING_DATA_DISCARDABLE.length());

      assertEquals(1, composite.refCnt());
      ByteBufAllocator mockAlloc = mock(ByteBufAllocator.class);

  public static class MergeWithCompositeTailTests {
        }
    public void setUp() {
    private static final String DATA_CUMULATED = "0123456789";
     * Test the issue with {@link CompositeByteBuf#component(int)} returning a ByteBuf with
    @Parameter(1) public int compositeReaderIndex;
      // Composite component count shouldn't change.
      assertTailReplaced();
 * Unless required by applicable law or agreed to in writing, software
      assertEquals(expectedTailReadableData, newTail.toString(US_ASCII));
import java.util.Collection;
      // Composite Reader index must stay where it was.
    public void mergeWithCompositeTail_tailNotExpandable_readOnly() {
      String expectedTailReadable = tail.toString(US_ASCII) + in.toString(US_ASCII);
      assertTrue(NettyAdaptiveCumulator.shouldCompose(composite, in, composeMinSize));
      // 2. Readable bytes of the tail are kept as is
      String headData = "head";
      tail.capacity(fitCapacity);
    public void setUp() {
          headData.length() + 2
}

      try {
      assertEquals(cumulationOriginalComponentsNum, composite.numComponents());
          .calculateNewCapacity(expectedTailReadable.length(), Integer.MAX_VALUE);
  @RunWith(JUnit4.class)
      when(mockAlloc.buffer(anyInt())).thenReturn(newTail);
      when(mockAlloc.compositeBuffer(anyInt())).thenReturn(newComposite);
      // Tail capacity is extended to its fast capacity.
      NettyAdaptiveCumulator.mergeWithCompositeTail(alloc, composite, in);
    /**
      assertEquals(0, in.readableBytes());
        // Tail released
    }
        @Override
      assertEquals(DATA_INCOMING, cumulation.toString(US_ASCII));
      try {
      }
        NettyAdaptiveCumulator.mergeWithCompositeTail(mockAlloc, compositeRo, in);
        // New composite cumulation hasn't been returned to the caller, so it must be released.
import java.util.List;
 * See the License for the specific language governing permissions and
          newTail.writerIndex());
   * fit into {@link MergeWithCompositeTailTests}, and require custom-crafted scenarios.
      assertEquals(0, contiguous.refCnt());
