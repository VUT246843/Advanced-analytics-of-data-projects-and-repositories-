import com.google.common.primitives.Ints;

package io.grpc.alts.internal;
    private final ChannelCrypterNetty crypter;
import io.netty.buffer.ByteBufAllocator;
/*
          unprotectedBuf.writerIndex(unprotectedBuf.writerIndex() - suffixBytes);
      }
  public void destroy() {
  public AltsTsiFrameProtector(
      } finally {

            break;
public final class AltsTsiFrameProtector implements TsiFrameProtector {
      ByteBuf protectedBuf;
  }
      crypter.destroy();
      long unprotectedBytes = 0;
/** Frame protector that uses the ALTS framing. */
        ByteBuf buf = unhandledBufs.get(unhandledIdx);
      checkState(header != null, "Cannot unprotect after destroy.");
          buf.release();
        ciphertextsAndTags.add(lastBuf.readSlice(payloadSize + suffixBytes));
    private ChannelCrypterNetty crypter;
          unhandledIdx++;
  static int getHeaderTypeFieldBytes() {
        firstFrameTag.release();
        default:
      this.crypter = crypter;

 * Licensed under the Apache License, Version 2.0 (the "License");
      if (lastFrameUnprotectedBytes == 0) {
  public void unprotect(ByteBuf in, List<Object> out, ByteBufAllocator alloc)
      decodeFrame(alloc, out);
          protectedBuf.writeIntLE(unprotectedBytesLeft + HEADER_TYPE_FIELD_BYTES + suffixBytes);
              (frameIdx == frameNum - 1) ? lastFrameUnprotectedBytes : maxUnprotectedBytesPerFrame;

      unprotector.destroy();
              // The remainder of in will be part of the next frame.
    unprotector.unprotect(in, out, alloc);
      }
          // We use the whole buffer.
      while (lastBuf.readableBytes() >= HEADER_BYTES + suffixBytes) {

          }

 */
  }

  }
      }
        return protectedBuf.retain();
  @Override
        unprotectedBuf.release();

        throws GeneralSecurityException {

          firstFrameTag.writeBytes(buf, requiredSuffixBytes);

        if (lastBuf.readableBytes() < frameSize) {
    private void decodeFrame(ByteBufAllocator alloc, List<Object> out)
            if (in.readableBytes() <= unprotectedBytesLeft) {
      long frameNum = unprotectedBytes / maxUnprotectedBytesPerFrame + 1;
    private void clearState() {
      List<ByteBuf> firstFrameCiphertext = new ArrayList<>();
  static int getHeaderTypeDefault() {
        ByteBuf buf = in.readRetainedSlice(in.readableBytes());
        lastFrameUnprotectedBytes = maxUnprotectedBytesPerFrame;
      unhandledBytes = 0;

      unhandledBufs.clear();
      // We get the ciphertexts of the first frame and copy over the tag into a single buffer.
            } else {
    unprotector = new Unprotector(crypter, alloc);
          int unprotectedBytesLeft =
      // We leave space for suffixBytes to allow for in-place encryption. This allows for calling
      } finally {
  }
      unhandledBufs.clear();
  }
      // Compute number of frames and allocate a single buffer for all frames.
    return HEADER_TYPE_FIELD_BYTES;
          handleHeader();
  public static int getMaxFrameSize() {
      if (header != null) {
      state = DeframerState.READ_PROTECTED_PAYLOAD;
    }
      this.maxUnprotectedBytesPerFrame = maxProtectedFrameBytes - HEADER_BYTES - suffixBytes;
        }
      state = DeframerState.READ_HEADER;
import static com.google.common.base.Preconditions.checkState;
      }
    private ByteBuf handlePayload(ByteBufAllocator alloc) throws GeneralSecurityException {
          unhandledIdx++;

          firstFrameCiphertext.add(buf.readSlice(requiredCiphertextBytes));
        if (buf.readableBytes() <= requiredSuffixBytes) {

          }
    private List<ByteBuf> unhandledBufs = new ArrayList<>(16);
    checkArgument(len <= in.writableBytes());
          firstFrameTag.writeBytes(buf);
      crypter = null;
        }
          if (unhandledBytes < requiredProtectedBytes) {
          verify(out.writableBytes() == suffixBytes);
      firstFrameTag.clear();
      }
            return;
        if (buf.readableBytes() <= requiredCiphertextBytes) {
      }
        } else {
        } else {

      }
        unhandledBuf.release();
            return;
}
  }
        ByteBuf out = writeSlice(unprotectedBuf, firstFrameUnprotectedLen + suffixBytes);
          }
              bufferIdx++;
      ByteBuf protectedBuf = alloc.directBuffer(Ints.checkedCast(protectedBytes));
    private final int suffixBytes;
      checkArgument(
    private void handleHeader() {
    private final int suffixBytes;
          requiredSuffixBytes -= buf.readableBytes();
  /** Create a new AltsTsiFrameProtector. */

          "Invalid header field: frame size too large");
        }
              Ints.checkedCast(requiredUnprotectedBytesCompleteFrames + suffixBytes));
    return out.writerIndex(0);
        // Break and undo read if we don't have the complete frame yet.
          lastBuf.readerIndex(lastBuf.readerIndex() - HEADER_LEN_FIELD_BYTES);
          requiredProtectedBytes >= suffixBytes, "Invalid header field: frame size too small");
  private static final int MAX_FRAME_SIZE = 128 * 1024;
      addUnhandled(in);
        frameNum--;
import java.security.GeneralSecurityException;
      int lastFrameUnprotectedBytes = (int) (unprotectedBytes % maxUnprotectedBytesPerFrame);

        protectedBuf = handleUnprotected(unprotectedBufs, alloc);
  @Override
      ByteBuf lastBuf = unhandledBufs.get(unhandledIdx);
      int firstFrameUnprotectedLen = requiredCiphertextBytes;
 *
        }

      if (protectedBuf != null) {
    }
      try {
  private static final int MIN_FRAME_SIZE = 16 * 1024;
  private static final int HEADER_TYPE_FIELD_BYTES = 4;
    ByteBuf out = in.slice(in.writerIndex(), len);
        protectedBuf.writerIndex(protectedBuf.capacity());

      List<Integer> unprotectedLens = new ArrayList<>();
    private ByteBuf header;
 * limitations under the License.
          unhandledIdx++;
      while (requiredCiphertextBytes > 0) {
      }
      this.header = alloc.directBuffer(HEADER_BYTES);
        // Read frame size.
        protectedBuf.readerIndex(0);
      if (in.isReadable()) {
  public static int getHeaderBytes() {
    private long unhandledBytes = 0;
            }
        verify(out.writableBytes() == suffixBytes);
      }
              // The complete buffer belongs to this frame.
    private int unhandledIdx = 0;

  // Frame size negotiation extends frame size range to [MIN_FRAME_SIZE, MAX_FRAME_SIZE].
      long requiredUnprotectedBytesCompleteFrames = firstFrameUnprotectedLen;

      checkArgument(frameType == HEADER_TYPE_DEFAULT, "Invalid header field: frame type");
  private enum DeframerState {
        header.release();
    }
        }
      throws GeneralSecurityException {
        ByteBuf in = unhandledBufs.get(unhandledIdx);
      for (ByteBuf unhandledBuf : unhandledBufs) {
    private int requiredProtectedBytes;

            ByteBuf in = unprotectedBufs.get(bufferIdx);

      int maxProtectedFrameBytes, ChannelCrypterNetty crypter, ByteBufAllocator alloc) {
          crypter.decrypt(out, ciphertextsAndTags.get(frameIdx));
      for (int bufIdx = 0; bufIdx < (keepLast ? bufsSize - 1 : bufsSize); ++bufIdx) {
      switch (state) {
      }
      throws GeneralSecurityException {
      unhandledIdx = 0;
        unhandledBufs.add(lastBuf);
        int frameSize = lastBuf.readIntLE();
      long protectedBytes = frameNum * (HEADER_BYTES + suffixBytes) + unprotectedBytes;
    }
          // Ownership of the backing buffer remains with protectedBuf.
      int bufsSize = unhandledBufs.size();
            unprotectedBuf = handlePayload(alloc);
        crypter.decrypt(out, firstFrameTag, firstFrameCiphertext);
    return MAX_FRAME_SIZE;
          // Write header (at most LIMIT_MAX_ALLOWED_FRAME_BYTES).
  private static final int HEADER_TYPE_DEFAULT = 6;
            out.add(unprotectedBuf);
        header.writeBytes(in, headerBytesToRead);
        }
    }
    }
        int bufferIdx = 0;
      while (true) {
    private DeframerState state = DeframerState.READ_HEADER;

    @SuppressWarnings("fallthrough")
        int payloadSize = frameSize - HEADER_TYPE_FIELD_BYTES - suffixBytes;
      }
  private static final int HEADER_LEN_FIELD_BYTES = 4;
 * you may not use this file except in compliance with the License.

      List<ByteBuf> ciphertextsAndTags = new ArrayList<>();
  }
          } finally {
      this.suffixBytes = crypter.getSuffixLength();
  private static final int LIMIT_MAX_ALLOWED_FRAME_SIZE = 1024 * 1024;
      }
            // Ownership of the buffer backing in remains with unprotectedBufs.
import java.util.List;
    return LIMIT_MAX_ALLOWED_FRAME_SIZE;
              framePlain.add(in);

      ByteBuf unprotectedBuf =
          throw new AssertionError("impossible enum value");
        // Update sizes for frame.
      }
  }
          ByteBuf frameOut = writeSlice(protectedBuf, unprotectedBytesLeft + suffixBytes);
    void unprotect(ByteBuf in, List<Object> out, ByteBufAllocator alloc)
  }
  public static int getMinFrameSize() {
        for (int frameIdx = 0; frameIdx < frameNum; ++frameIdx) {
    }

    private ByteBuf handleUnprotected(List<ByteBuf> unprotectedBufs, ByteBufAllocator alloc)
    Protector(int maxProtectedFrameBytes, ChannelCrypterNetty crypter) {
    }
          alloc.directBuffer(
      try {

  private final Protector protector;

        List<ByteBuf> unprotectedBufs, Consumer<ByteBuf> ctxWrite, ByteBufAllocator alloc)
    }
          if (unprotectedBuf != null) {
              framePlain.add(in.readSlice(unprotectedBytesLeft));
      try {
        unhandledBufs.add(buf);

 * Unless required by applicable law or agreed to in writing, software
    void destroy() {
  static int getHeaderLenFieldBytes() {
  }
    READ_HEADER,
  static int getLimitMaxAllowedFrameSize() {
        firstFrameTag = null;
        throws GeneralSecurityException {
      if (keepLast) {
    private ByteBuf firstFrameTag;
      checkArgument(
    void destroy() {
      int requiredSuffixBytes = suffixBytes;
          if (unhandledBytes < HEADER_BYTES) {
          break;
    READ_PROTECTED_PAYLOAD
  }
    private void addUnhandled(ByteBuf in) {

        throws GeneralSecurityException {

          List<ByteBuf> framePlain = new ArrayList<>();
  public void protectFlush(
      this.suffixBytes = crypter.getSuffixLength();
  private static ByteBuf writeSlice(ByteBuf in, int len) {
      }
        if (!in.isReadable()) {
        throws GeneralSecurityException {
          while (unprotectedBytesLeft > 0) {
    }
          // We use the whole buffer.
import static com.google.common.base.Verify.verify;
        // Check the type header.
              unprotectedBytesLeft -= in.readableBytes();

      // doFinal in the JCE implementation which can be optimized better than update and doFinal.
      if (firstFrameTag != null) {
    void protectFlush(

        // Create a new frame (except for out buffer).
        for (ByteBuf buf : unprotectedBufs) {
          verify(!frameOut.isWritable());
      checkState(crypter != null, "Cannot protectFlush after destroy.");
        unprotectedBytes += buf.readableBytes();
      } finally {
          if (requiredSuffixBytes == 0) {
      ByteBuf lastBuf = unhandledBufs.get(bufsSize - 1);
        case READ_HEADER:
        ByteBuf buf = unhandledBufs.get(unhandledIdx);
          break;
        }


      header.clear();
          firstFrameCiphertext.add(buf);

    maxProtectedFrameBytes = Math.min(LIMIT_MAX_ALLOWED_FRAME_SIZE, maxProtectedFrameBytes);
          // fall through
    protector.protectFlush(unprotectedBufs, ctxWrite, alloc);
  }
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          requiredProtectedBytes <= LIMIT_MAX_ALLOWED_FRAME_SIZE - HEADER_BYTES,
import io.netty.buffer.ByteBuf;
    Unprotector(ChannelCrypterNetty crypter, ByteBufAllocator alloc) {
      boolean keepLast = lastBuf.isReadable();
          crypter.encrypt(frameOut, framePlain);
        unprotectedLens.add(payloadSize);
      }
        unhandledBytes -= headerBytesToRead;
    }
 *
      requiredProtectedBytes = 0;
  }
        checkArgument(lastBuf.readIntLE() == 6);
          ByteBuf unprotectedBuf;
          try {
 *     http://www.apache.org/licenses/LICENSE-2.0
          requiredCiphertextBytes -= buf.readableBytes();
  @Override
    return MIN_FRAME_SIZE;
  }
      protector.destroy();
      List<ByteBuf> unprotectedBufs, Consumer<ByteBuf> ctxWrite, ByteBufAllocator alloc)
 *
            clearState();
          }
      }
      requiredProtectedBytes = header.readIntLE() - HEADER_TYPE_FIELD_BYTES;
        int headerBytesToRead = Math.min(in.readableBytes(), header.writableBytes());
  }

      // Shared with Unprotector and destroyed there.
      // Empty plaintext not allowed since this should be handled as no-op in layer above.
      for (ByteBuf buf : unprotectedBufs) {
 * distributed under the License is distributed on an "AS IS" BASIS,
        requiredUnprotectedBytesCompleteFrames += payloadSize;
        unhandledBytes = lastBuf.readableBytes();
    return HEADER_LEN_FIELD_BYTES;
    }
  static final class Protector {
      int requiredCiphertextBytes = requiredProtectedBytes - suffixBytes;
    return HEADER_TYPE_DEFAULT;
    private final int maxUnprotectedBytesPerFrame;
    return HEADER_BYTES;
          }
      this.firstFrameTag = alloc.directBuffer(suffixBytes);
          }
      this.crypter = crypter;
          break;
        for (int frameIdx = 0; frameIdx < ciphertextsAndTags.size(); ++frameIdx) {
 * See the License for the specific language governing permissions and
 * Copyright 2018 The gRPC Authors
import java.util.ArrayList;
 * You may obtain a copy of the License at
  static final class Unprotector {
        unprotectedBuf.writerIndex(unprotectedBuf.writerIndex() - suffixBytes);

              unprotectedBytesLeft = 0;
      }
          protectedBuf.writeIntLE(HEADER_TYPE_DEFAULT);
        unhandledBytes += buf.readableBytes();
    in.writerIndex(in.writerIndex() + len);
        return unprotectedBuf.retain();
        unhandledBufs.get(bufIdx).release();
        header = null;
      checkArgument(unprotectedBytes > 0);

        ctxWrite.accept(protectedBuf);
  private static final int HEADER_BYTES = HEADER_LEN_FIELD_BYTES + HEADER_TYPE_FIELD_BYTES;
import static com.google.common.base.Preconditions.checkArgument;
          out = writeSlice(unprotectedBuf, unprotectedLens.get(frameIdx) + suffixBytes);
    } finally {
      verify(unhandledIdx == unhandledBufs.size() - 1);
    protector = new Protector(maxProtectedFrameBytes, crypter);
      int frameType = header.readIntLE();
    try {
        protectedBuf.release();

  private final Unprotector unprotector;
      // We get the remaining ciphertexts and tags contained in the last buffer.
      while (header.isWritable()) {
    checkArgument(maxProtectedFrameBytes > HEADER_BYTES + crypter.getSuffixLength());
          requiredCiphertextBytes = 0;

        case READ_PROTECTED_PAYLOAD:
