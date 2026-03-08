 * Licensed under the Apache License, Version 2.0 (the "License");
  /** Acquire a block of standard size. */
  /**
 * limitations under the License.
   * small enough that it shouldn't significantly affect the memory usage of a large app, but large
    if (block.length == BLOCK_SIZE) {
 * requested. Currently, blocks of standard size are retained in the pool, when released, but we
      blockPool.offer(block);
}
  }
 * could chose to change this strategy.
   */
import java.util.concurrent.LinkedBlockingQueue;
    }

  }

  private BlockPool() {}
 * distributed under the License is distributed on an "AS IS" BASIS,
  static void releaseBlock(byte[] block) {
 * See the License for the specific language governing permissions and
 * into standard-sized blocks, we only need a byte array allocation to read the last block.
 * Manages a pool of byte-array blocks.
 *
 *
import io.grpc.internal.GrpcUtil;

 * you may not use this file except in compliance with the License.
  /**
   * The size of each standard block. (Currently 16k) The block size must be at least as large as
 *
      byte[] block = blockPool.poll();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        return block;
 * Unless required by applicable law or agreed to in writing, software

 * Copyright 2020 The gRPC Authors

/**
      }
 * <p>When writing data though, we can use a fixed-size buffer, so when large messages are split
 *
      if (block != null) {
  static byte[] acquireBlock() {
   */
  static byte[] acquireBlock(int size) {

import java.util.Queue;

 * <p>This class maintains a pool of blocks of standard size, but also provides smaller blocks when
/*
    if (size == BLOCK_SIZE) {
    return acquireBlock(BLOCK_SIZE);
   * enough that it should to reduce allocation churn while gRPC is in use.
    return new byte[size];
 * byte array of size N. This means we can't simply read into a large block and be done with it, we
 * need to allocate a new buffer specifically. Boo, Android.

  /** A pool of byte arrays of standard size. We don't use any blocking methods of this instance. */
  /** Release a now-unused block. */
  }
  private static final int BLOCK_POOL_SIZE = 128 * 1024 / BLOCK_SIZE;
final class BlockPool {

 */
package io.grpc.binder.internal;

  private static final Queue<byte[]> blockPool = new LinkedBlockingQueue<>(BLOCK_POOL_SIZE);
 *
  private static final int BLOCK_SIZE = Math.max(16 * 1024, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE);
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Acquire a block of the specified size. */
 */
   * Maximum number of blocks to keep around. (Max 128k). This limit is a judgement call. 128k is
   * the maximum header list size.
 * <p>Unfortunately, the Android Parcel api only allws us to read a block of N bytes when we have a
 * You may obtain a copy of the License at
 *
    }
