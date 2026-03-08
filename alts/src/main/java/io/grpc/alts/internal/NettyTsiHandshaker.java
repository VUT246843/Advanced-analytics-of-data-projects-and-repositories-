      return done;
        int prevPos = nioBuffer.position();
/*
 *
  /**
  TsiPeer extractPeer() throws GeneralSecurityException {
   * Returns true if and only if the handshake is still in progress.
  /**
        int prevPos = nioBuffer.position();
    return internalHandshaker.extractPeer();
    return internalHandshaker.extractPeerObject();

      out.writerIndex(out.writerIndex() + bytesWritten);
    return internalHandshaker.createFrameProtector(maxFrameSize, alloc);
        }
   */
 * A wrapper for a {@link io.grpc.alts.internal.TsiHandshaker} that accepts netty {@link ByteBuf}s.
      for (ByteBuffer nioBuffer : unwrapper.writableNioBuffers(out)) {

   *
    checkState(unwrapper != null, "protector already created");
  Object extractPeerObject() throws GeneralSecurityException {
  }
   * @return a new {@link io.grpc.alts.internal.TsiFrameProtector}.
import static com.google.common.base.Preconditions.checkState;
   */
  }
   * Creates a frame protector from a completed handshake. No other methods may be called after the
      }
 * limitations under the License.
          // This buffer has been fully read, continue to the next buffer.
   * @param out the buffer to receive the bytes.
 *
        if (!nioBuffer.hasRemaining()) {
        if (done) {
   * @param maxFrameSize the requested max frame size, the callee is free to ignore.
      int bytesRead = 0;
      boolean done = false;
  TsiFrameProtector createFrameProtector(ByteBufAllocator alloc) {

  /**
   * Process handshake data received from the remote peer.
  private BufUnwrapper unwrapper = new BufUnwrapper();
   * frame protector is created.
   * Returns the peer extracted from a completed handshake.

    }
    internalHandshaker = checkNotNull(handshaker);
    return internalHandshaker.isInProgress();
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    return internalHandshaker.createFrameProtector(alloc);
 * you may not use this file except in compliance with the License.
  }
        internalHandshaker.getBytesToSendToPeer(nioBuffer);
    }
    checkState(unwrapper != null, "protector already created");
   *
import io.netty.buffer.ByteBufAllocator;
 * See the License for the specific language governing permissions and
 *
   * Creates a frame protector from a completed handshake. No other methods may be called after the
        if (!nioBuffer.hasRemaining()) {

package io.grpc.alts.internal;
    unwrapper = null;
          // This buffer doesn't have any more space to write, go to the next buffer.
   */
  }
   *

   */
    internalHandshaker.close();
   * frame protector is created.

          break;
   *

        // buffers.
   * @return the extracted peer.
   * @return a new {@link io.grpc.alts.internal.TsiFrameProtector}.


        // If the buffer position was not changed, the frame has been completely read into the
/**
        done = internalHandshaker.processBytesFromPeer(nioBuffer);
      data.readerIndex(data.readerIndex() + bytesRead);
   */


  /**
import java.nio.ByteBuffer;
  }
      // Write as many bytes as possible into the buffer.
  public NettyTsiHandshaker(TsiHandshaker handshaker) {

        }
        }
        bytesRead += nioBuffer.position() - prevPos;
  TsiFrameProtector createFrameProtector(int maxFrameSize, ByteBufAllocator alloc) {
   *

          break;
  /**
   * @return {@code true}, if the handshake has all the data it needs to process and {@code false},
   */
        }

   * @return the extracted peer.
   *
      for (ByteBuffer nioBuffer : unwrapper.readableNioBuffers(data)) {
  /**
   *
   * Returns the peer extracted from a completed handshake.

          continue;
  void close() {
    try (BufUnwrapper unwrapper = this.unwrapper) {
        bytesWritten += nioBuffer.position() - prevPos;
  }
    unwrapper = null;
        if (nioBuffer.position() == prevPos) {
  boolean processBytesFromPeer(ByteBuf data) throws GeneralSecurityException {
          continue;
    checkState(!internalHandshaker.isInProgress());
 */
    try (BufUnwrapper unwrapper = this.unwrapper) {
  boolean isInProgress() {
    checkState(!internalHandshaker.isInProgress());
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Gets data that is ready to be sent to the to the remote peer. This should be called in a loop
   *     if the method must be called again to complete processing.
 * You may obtain a copy of the License at
 * Copyright 2018 The gRPC Authors
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 * Unless required by applicable law or agreed to in writing, software
import java.security.GeneralSecurityException;
import static com.google.common.base.Preconditions.checkNotNull;

 */
  /**
   * @return true, if the handshake is still in progress, false otherwise.
  }

      int bytesWritten = 0;
   */
  private final TsiHandshaker internalHandshaker;
   * until no bytes are written to the output buffer.

 * Licensed under the Apache License, Version 2.0 (the "License");
import io.netty.buffer.ByteBuf;
public final class NettyTsiHandshaker {
  void getBytesToSendToPeer(ByteBuf out) throws GeneralSecurityException {
      }
