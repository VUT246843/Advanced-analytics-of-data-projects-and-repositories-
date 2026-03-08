 * <p>This also assumes byte arrays are created by the BlockPool class, and should be returned to it
import javax.annotation.concurrent.NotThreadSafe;
 */
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
    blockIndex += 1;

 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
@NotThreadSafe

 * A simple InputStream from a 2-dimensional byte array.
        BlockPool.releaseBlock(currentBlock);
  @Override
  private int blockOffset;
    }
    int bytesRead = len - stillToRead;
package io.grpc.binder.internal;
      } else {
    if (blocks != null && blockIndex < blocks.length) {
      if (blockOffset == currentBlock.length) {

/*
    }
  @Nullable private byte[] currentBlock;
      if (stillToRead == 0) {
      }
  public void close() {
    return res;
      currentBlock = null;
  public int available() {
    if (currentBlock != null) {
 *
    this.blocks = blocks;
  }
    this.available = available;
          nextBlock();
   *
          BlockPool.releaseBlock(block);
  public int drainTo(OutputStream output) throws IOException {
import com.google.common.primitives.Ints;

   *
 * when this class is closed.
  @Override

 * You may obtain a copy of the License at
   */
 * limitations under the License.
 * <p>Used to provide message data from incoming blocks of data. It is assumed that all byte arrays
      currentBlock = blocks[blockIndex];
      available -= n;
   * @param block The single byte array block, ownership of which is passed to this instance.
    }
import io.grpc.KnownLength;

  private boolean closed;
        break;
      return res;
  /**
  BlockInputStream(byte[] block) {
  BlockInputStream(byte[][] blocks, int available) {
  private int blockIndex;
      available -= n;
      int n = Math.min(currentBlock.length - blockOffset, available);
final class BlockInputStream extends InputStream implements KnownLength, Drainable {
        blockOffset += n;
      closed = true;
      off += n;

      output.write(currentBlock, blockOffset, n);
    int res = available;
      blocks = null;
      nextBlock();
}
   * Creates a new stream with a single block.
    } else {
  private void nextBlock() {
      currentBlock = null;

  public int read(byte[] data, int off, int len) throws IOException {
    while (currentBlock != null) {
  }
 *
  private int available;
        for (byte[] block : blocks) {
  }
        nextBlock();
   *     passed to this instance.
        }
   *     than) the total size of all byte arrays in blocks.
    this.blocks = null;
    }
    int stillToRead = len;
    return available;
    return -1;
      int n = Ints.min(stillToRead, currentBlock.length - blockOffset, available);
  }
    blockOffset = 0;
      currentBlock = blocks[0];
 *
      return bytesRead;

        }
      stillToRead -= n;
    }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2020 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
      }
   * @param available The number of bytes available in total. This may be less than (but never more
 * Unless required by applicable law or agreed to in writing, software
      if (blocks != null) {
  }
import io.grpc.Drainable;
      int res = currentBlock[blockOffset++];


 *
  @Nullable private byte[][] blocks;
import javax.annotation.Nullable;
 * See the License for the specific language governing permissions and
    if (blocks.length > 0) {
    }
  @Override
   * @param blocks A two dimensional byte array containing the data. Ownership of all blocks is
    available = block.length;
      available -= 1;
    return -1;
      }
    if (bytesRead > 0 || available > 0) {
  public int read() throws IOException {
/**
 * you may not use this file except in compliance with the License.
        if (blockOffset == currentBlock.length) {
import java.io.InputStream;
   * Creates a new stream from a sequence of blocks.
  }
    currentBlock = block.length > 0 ? block : null;
  }
    while (available > 0) {
   */
    if (!closed) {
      System.arraycopy(currentBlock, blockOffset, data, off, n);
import java.io.IOException;
import java.io.OutputStream;
    }
      } else if (currentBlock != null) {
        nextBlock();
  }
  /**
 */
 * passed in the constructor of this this class are owned by the new instance.
