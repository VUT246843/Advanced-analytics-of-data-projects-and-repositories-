 * Licensed under the Apache License, Version 2.0 (the "License");
}

 */
   *
 * Copyright 2018 The gRPC Authors
 * if (buffer.hasRemaining()) tsiFrameProtector.unprotect(buffer, messageBuffer);
   * @return a new TsiFrameProtector.
 *
 * TsiFrameProtector tsiFrameProtector = tsiHandshaker.createFrameProtector(MAX_FRAME_SIZE);
  TsiFrameProtector createFrameProtector(ByteBufAllocator alloc);
 * }</pre>
 *   assert(!buffer.hasRemaining());
   * Process the bytes received from the peer.
 *
   *
   */
   * frame protector is created.
   * frame protector is created.
 * yourCheckPeerMethod(tsiHandshaker.extractPeer());
import java.nio.ByteBuffer;
 *     assert(!buffer.hasRemaining());
   * Returns the peer extracted from a completed handshake.
public interface TsiHandshaker {
   */
 *     tsiHandshaker.getBytesToSendToPeer(buffer.clear());
  /**
 * See the License for the specific language governing permissions and
   */
 *

  /**
  Object extractPeerObject() throws GeneralSecurityException;
   *

/**
   * @return the extracted peer.

 * limitations under the License.
 *
  boolean isInProgress();
   */
   * Creates a frame protector from a completed handshake. No other methods may be called after the
  /**
   * @return true, if the handshake is still in progress, false otherwise.
 * <p>A typical usage of this object would be:
  /**
  /**
   * @return true, if the handshake has all the data it needs to process and false, if the method
   */
 * ByteBuffer buffer = allocateDirect(ALLOCATE_SIZE);
   * @return the extracted peer.
 *   }


 * You may obtain a copy of the License at
/*
   * Closes resources.
  /**
 *     yourTransportSendMethod(buffer.flip());
  /**
   * @param bytes The buffer containing the handshake bytes from the peer.

 * you may not use this file except in compliance with the License.
   * @param maxFrameSize the requested max frame size, the callee is free to ignore.
 *   if (!tsiHandshaker.isInProgress()) break;
 * distributed under the License is distributed on an "AS IS" BASIS,

   *
 * while (true) {
   *     must be called again to complete processing.
   * @param alloc used for allocating ByteBufs.
 *
 * }
  TsiFrameProtector createFrameProtector(int maxFrameSize, ByteBufAllocator alloc);

   * Returns true if and only if the handshake is still in progress.
   *
 * This object protects and unprotects buffers once the handshake is done.
 */
  /**
 *   }
 *
 *   while (true) {
 *     if (tsiHandshaker.processBytesFromPeer(buffer.flip())) break;
  void getBytesToSendToPeer(ByteBuffer bytes) throws GeneralSecurityException;
 * <p>Implementations of this object must be thread compatible.
 *     assert(!buffer.hasRemaining());  // Guaranteed by yourTransportReceiveMethod(...)
   * @return a new TsiFrameProtector.
import io.netty.buffer.ByteBufAllocator;
   * @param alloc used for allocating ByteBufs.
  boolean processBytesFromPeer(ByteBuffer bytes) throws GeneralSecurityException;
   *
   * @param bytes The buffer to put handshake bytes.
   * Creates a frame protector from a completed handshake. No other methods may be called after the
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *

 *     yourTransportReceiveMethod(buffer.clear());
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.alts.internal;
 *   if (!tsiHandshaker.isInProgress()) break;
   */
  void close();
 *     if (!buffer.hasRemaining()) break;
 *   while (true) {
import java.security.GeneralSecurityException;
  TsiPeer extractPeer() throws GeneralSecurityException;
   */
   * Gets bytes that need to be sent to the peer.
   * Returns the peer extracted from a completed handshake.
 * <pre>{@code
 * Unless required by applicable law or agreed to in writing, software
