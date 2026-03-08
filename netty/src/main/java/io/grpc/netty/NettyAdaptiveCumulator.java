        // adjusted so they correspond to the to the readable portion of the slice.
   * <p>We assume that implementations of {@link ByteBufAllocator#calculateNewCapacity(int, int)},
    this.composeMinSize = composeMinSize;
        // and combine it with the fact that SlicedByteBuf duplicates have their indexes
         *   Unwrapping buffers is unsafe, and potential benefit of fast writes may not be
        //
  }

        newTail.release();
   */

    if (shouldCompose(composite, in, composeMinSize)) {
   * into always selecting compose strategy.
    if (composite.numComponents() == 0) {
   * <p>It is necessary as a protection from a potential attack on the {@link
        // Until the issue is fixed, we manually adjust the indexes of the removed component.
  /**
        // Take ownership of the tail.
   * @param composeMinSize Determines the minimal size of the buffer that should be composed (added
      composite.addFlattenedComponents(true, in);
  void addInput(ByteBufAllocator alloc, CompositeByteBuf composite, ByteBuf in) {
      mergeWithCompositeTail(alloc, composite, in);
   * Append the given {@link ByteBuf} {@code in} to {@link CompositeByteBuf} {@code composite} by
        // Ideal case: the tail isn't shared, and can be expanded to the required capacity.
 */
    int componentCount = composite.numComponents();
   * <p>The goal is to prevent {@code O(n^2)} runtime in a pathological case, that forces copying

  public final ByteBuf cumulate(ByteBufAllocator alloc, ByteBuf cumulation, ByteBuf in) {
      }
   * "Adaptive" cumulator: cumulate {@link ByteBuf}s by dynamically switching between merge and
 *     http://www.apache.org/licenses/LICENSE-2.0
   * both tail and the buffer must be copied, the tail is reallocated (or fully replaced) with a new
  /**
   * the last component (the tail) by performing a memory copy.
   * achieve runtime amortization.
      }
        // isn't idempotent. An example is provided in https://github.com/netty/netty/issues/12844.
      // Release it to prevent a leak.
    int inputSize = in.readableBytes();
   * the tail capacity and only copies the incoming buffer into available memory. Otherwise, when
    int tailComponentIndex = composite.numComponents() - 1;
         * - note that maxFastWritableBytes() would normally allow a fast expansion of PooledByteBuf
 * you may not use this file except in compliance with the License.
   *                       the incoming buffer is appended to the tail, and the new component is not
   *

  @Override
  /**
        // indexes that should've been on the composite.component() in the first place.

   * compose strategies.
/*
   *

    }
      if (cumulation instanceof CompositeByteBuf && cumulation.refCnt() == 1) {
   * <p>This cumulator applies a heuristic to make a decision whether to track a reference to the
  @VisibleForTesting
        newTail = tail.retain();
      if (tail.refCnt() == 1 && !tail.isReadOnly() && newTailSize <= tail.maxCapacity()) {
        // new components to the end
        // We use this implementation detail (internalComponent() returning a *SlicedByteBuf),
   *                       added.
    if (!cumulation.isReadable()) {
  static void mergeWithCompositeTail(
         * The tail is a readable non-composite buffer, so writeBytes() handles everything for us.
    } else {
      cumulation.release();
      newTail = null;
    int tailSize = composite.writerIndex() - tailStart;
        }
   * expanding or replacing the tail component of the {@link CompositeByteBuf}.
        // Also release any new buffer allocated if we're not returning it
   *
  NettyAdaptiveCumulator(int composeMinSize) {
    try {
      }
  static boolean shouldCompose(CompositeByteBuf composite, ByteBuf in, int composeMinSize) {
        newTail.writeBytes(in);
        newTail.setIndex(sliceDuplicate.readerIndex(), sliceDuplicate.writerIndex());
   *
         *   allocated, and the capacity calculated with alloc.calculateNewCapacity()
  @SuppressWarnings("ReferenceEquality")
      addInput(alloc, composite, in);
   */
    int tailSize = composite.writerIndex() - tailStart;

 * Unless required by applicable law or agreed to in writing, software
    return tailSize + inputSize >= composeMinSize;


   */
        // Hence composite.internalComponent().duplicate() returns a buffer with the
 * "Adaptive" cumulator: cumulate {@link ByteBuf}s by dynamically switching between merge and

    ByteBuf newTail = null;
      // Remove the old tail, reset writer index.
      } else {
   * compose strategies.
   * compute to read the cumulation.
  private final int composeMinSize;
import com.google.common.annotations.VisibleForTesting;
         *   as pronounced because the capacity is doubled with each reallocation.
 * Licensed under the Apache License, Version 2.0 (the "License");
   * buffer of exponentially increasing capacity (bounded to {@link #composeMinSize}) to ensure
        // buffer, but doesn't set the indexes.
    Preconditions.checkArgument(composeMinSize >= 0, "composeMinSize must be non-negative");
    }
   *                       of the last component (tail) and the incoming buffer is below this value,
    }
      } else {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * compose strategies.
        composite = alloc.compositeBuffer(Integer.MAX_VALUE)
         * - ensureWritable() performs a fast resize when possible (f.e. PooledByteBuf simply
         *
   * bytes to the tail, when a write (or a fast write) is possible.
            .setBytes(tailSize, in, in.readerIndex(), inputSize)
         *   is not called because CompositeByteBuf.component() returns a duplicate, wrapped buffer.
      // Input buffer was successfully merged with the tail.
          composite.capacity(composite.writerIndex());

    } finally {
 * Copyright 2020 The gRPC Authors
   * runtime {@code O(n^2)} is amortized to {@code O(n)}.
        newTail.setBytes(0, composite, tailStart, tailSize)
        // The tail is shared, or not expandable. Replace it with a new buffer of desired capacity.
import io.netty.buffer.ByteBufAllocator;
      // New tail's ownership transferred to the composite buf.
            .addFlattenedComponents(true, cumulation);

        // In certain cases, removing the CompositeByteBuf component, and then adding it back
      return true;
        newTail = alloc.buffer(alloc.calculateNewCapacity(newTailSize, Integer.MAX_VALUE));
 *
 */
   * which doubles buffer capacity by normalizing it to the closest power of two. This assumption
   * incoming buffer, below which they are merged. The sum of the tail and the incoming buffer is
        /*
        //
        // We must release if the ownership was not transferred as otherwise it may produce a leak
   * <p>Otherwise, the tail is replaced with a new buffer, with the capacity increased enough to
    int newTailSize = inputSize + tailSize;
      // The total size of the new data and the last component are below the threshold. Merge them.
  }
          composite.release();
  @VisibleForTesting
   *

 * limitations under the License.
        if (composite.writerIndex() != composite.capacity()) {
   * are similar to {@link io.netty.buffer.AbstractByteBufAllocator#calculateNewCapacity(int, int)},
    CompositeByteBuf composite = null;
   * to track each one in a separate buffer. The cost is memory overhead for each buffer, and extra
        in.readerIndex(in.writerIndex());
      // Store readerIndex to avoid out of bounds writerIndex during component replacement.
      if (in != null) {
   * "Adaptive" cumulator: cumulate {@link ByteBuf}s by dynamically switching between merge and
      return in;
      composite.addFlattenedComponents(true, newTail);
import io.netty.buffer.CompositeByteBuf;
   * <p>Implemented heuristic establishes a minimal threshold for the total size of the tail and
        in.release();
}
        composite = (CompositeByteBuf) cumulation;
  @VisibleForTesting
/**
      ByteBufAllocator alloc, CompositeByteBuf composite, ByteBuf in) {
      // Add back the new tail.
         */
      int prevReader = composite.readerIndex();
   * used to avoid a case where attacker alternates the size of data packets to trick the cumulator
        }
    ByteBuf tail = composite.component(tailComponentIndex);
      // Must be the last line in the try because we release it only on success.
    } finally {
        // the slice() into the readable portion of the underlying buffer.
class NettyAdaptiveCumulator implements Cumulator {
   *
      // If new tail's ownership isn't transferred to the composite buf.
   * the tail component into a new buffer, for each incoming single-byte buffer. We append the new
  }
        // TODO(https://github.com/netty/netty/issues/12844): remove when we use Netty with
   * is verified in unit tests for this method.
        //   the issue fixed.
 * See the License for the specific language governing permissions and
  }
    }
   *
   *                       as a new component of the {@link CompositeByteBuf}). If the total size
import io.netty.buffer.ByteBuf;
package io.grpc.netty;
        ByteBuf sliceDuplicate = composite.internalComponent(tailComponentIndex).duplicate();
   * buffer with bytes received from the network stack in an array ("zero-copy"), or to merge into
   * when an attacker sends TCP packages containing a single byte of data, and forcing the cumulator
    int tailStart = composite.toByteIndex(tailComponentIndex);
      composite.readerIndex(prevReader);
      return composite;
            .writerIndex(newTailSize);
      if (newTail != null) {
    }
      }
      in.release();

 *

    int inputSize = in.readableBytes();
      composite.removeComponent(tailComponentIndex).setIndex(0, tailStart);
 * You may obtain a copy of the License at
        // Writer index must equal capacity if we are going to "write"
         *   updates its boundary to the end of consecutive memory run assigned to this buffer)
        // To get the right indexes we use the fact that composite.internalComponent() returns
        if (composite != null && composite != cumulation) {
   *
    try {
         * - when the required size doesn't fit into writableBytes(), a new buffer is
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * io.netty.handler.codec.ByteToMessageDecoder#COMPOSITE_CUMULATOR}. Consider a pathological case
        // indexes. Under the hood the CompositeByteBuf returns a duplicate() of the underlying
import com.google.common.base.Preconditions;
        // This happens because the buffer returned by composite.component() has out-of-sync
    int tailStart = composite.toByteIndex(componentCount - 1);
 *
import io.netty.handler.codec.ByteToMessageDecoder.Cumulator;
      in = null;
   * <p>Merging strategy attempts to minimize unnecessary memory writes. When possible, it expands
