import java.security.GeneralSecurityException;
  @Override
    ByteBuf plainBuf = outBuf.slice(outBuf.writerIndex(), outBuf.writableBytes());
  @Override
  }
  void incrementInCounterForTesting(int n) throws GeneralSecurityException {
  void incrementOutCounterForTesting(int n) throws GeneralSecurityException {
    decrypt(out, cipherTextAndTag);
    return TAG_LENGTH;

  }
    checkArgument(bytesRead == out.writableBytes());
 *     http://www.apache.org/licenses/LICENSE-2.0
    ByteBuffer outBuffer = out.internalNioBuffer(out.writerIndex(), out.writableBytes());
    int bytesWritten = outBuffer.position() - outPosition;
    }
    int i = 0;
/** Performs encryption and decryption with AES-GCM using JCE. All methods are thread-compatible. */
    return oldCounter;
  }
    for (; i < COUNTER_OVERFLOW_LENGTH; i++) {
        break;
    for (int i = 0; i < n; i++) {
        ciphertextAndTag.nioBuffer(ciphertextAndTag.readerIndex(), bytesRead);
    // Copy plaintext buffers into outBuf for in-place encryption on single direct buffer.


  private final byte[] outCounter = new byte[COUNTER_LENGTH];

 *


  // The counter will overflow after 2^64 operations and encryption/decryption will stop working.
  private static final int TAG_LENGTH = 16;

  private static final int COUNTER_OVERFLOW_LENGTH = 8;

  private final AeadCrypter aeadCrypter;
    }
 * See the License for the specific language governing permissions and
      System.arraycopy(oldCounter, 0, counter, 0, counter.length);
    int outPosition = outBuffer.position();
  static int getKeyLength() {
      incrementOutCounter();

  private static final int COUNTER_LENGTH = 12;
  private final byte[] inCounter = new byte[COUNTER_LENGTH];

      throw new GeneralSecurityException("Counter has overflowed.");
  }
    return KEY_LENGTH;
 * you may not use this file except in compliance with the License.
  private static final int KEY_LENGTH = AesGcmHkdfAeadCrypter.getKeyLength();
  }
    verify(out.writableBytes() == TAG_LENGTH);
      if (counter[i] != (byte) 0x00) {
    aeadCrypter.encrypt(out, plain, counter);
    this.aeadCrypter = new AesGcmHkdfAeadCrypter(key);
  /** Increments the output counter, returning the previous (unincremented) value. */
  AltsChannelCrypter(byte[] key, boolean isClient) {


    ByteBuffer ciphertextAndTagBuffer =

    }
import java.util.List;

  /** Increments {@code counter}, store the unincremented value in {@code oldCounter}. */
final class AltsChannelCrypter implements ChannelCrypterNetty {
 */
 *


  }


  @VisibleForTesting
  public void decrypt(ByteBuf out, ByteBuf ciphertextAndTag) throws GeneralSecurityException {
import io.netty.buffer.ByteBuf;
    incrementCounter(outCounter, oldCounter);
package io.grpc.alts.internal;
}
    }
  }
    cipherTextAndTag.writeBytes(tag);
    for (int i = 0; i < n; i++) {
      incrementInCounter();

    out.writerIndex(out.writerIndex() + bytesWritten);

    aeadCrypter.decrypt(outBuffer, ciphertextAndTagBuffer, counter);
    incrementCounter(inCounter, oldCounter);
    checkArgument(key.length == KEY_LENGTH);
  private byte[] incrementInCounter() throws GeneralSecurityException {
 * distributed under the License is distributed on an "AS IS" BASIS,
    ByteBuffer plain = out.duplicate();
  public int getSuffixLength() {
  @Override
      plainBuf.writeBytes(inBuf);
    }
    return oldCounter;

    cipherTextAndTag.writerIndex(0);
 * Copyright 2018 The gRPC Authors

    int bytesWritten = out.position() - outPosition;
  }
    plainBuf.writerIndex(0);
  /** Increments the input counter, returning the previous (unincremented) value. */
    int bytesRead = ciphertextAndTag.readableBytes();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // Restore old counter value to ensure that encrypt and decrypt keep failing.
    for (ByteBuf inBuf : plainBufs) {
    verify(!outBuf.isWritable());
  public void destroy() {
    ciphertextAndTag.readerIndex(out.readerIndex() + bytesRead);
  static int getCounterLength() {
      }
  @VisibleForTesting
    counter[counter.length - 1] = (byte) 0x80;
  private final byte[] oldCounter = new byte[COUNTER_LENGTH];
import static com.google.common.base.Verify.verify;
    int outPosition = out.position();
    checkArgument(ciphertextAndTag.nioBufferCount() == 1);
    for (ByteBuf inBuf : ciphertextBufs) {
  }
    ByteBuf cipherTextAndTag = out.slice(out.writerIndex(), out.writableBytes());
    }
  }
 * You may obtain a copy of the License at
  @Override
      counter[i]++;

  @Override
      throws GeneralSecurityException {
    if (i == COUNTER_OVERFLOW_LENGTH) {
    checkArgument(outBuf.nioBufferCount() == 1);
  }
    outBuf.writerIndex(outBuf.writerIndex() + bytesWritten);
  public void decrypt(ByteBuf out, ByteBuf tag, List<ByteBuf> ciphertextBufs)

    plain.limit(out.limit() - TAG_LENGTH);
  }
 *
import com.google.common.annotations.VisibleForTesting;

  public void encrypt(ByteBuf outBuf, List<ByteBuf> plainBufs) throws GeneralSecurityException {
    System.arraycopy(counter, 0, oldCounter, 0, counter.length);
 * Licensed under the Apache License, Version 2.0 (the "License");
    byte[] counter = incrementOutCounter();
    return COUNTER_LENGTH;
    verify(outBuf.writableBytes() == plainBuf.readableBytes() + TAG_LENGTH);
 * Unless required by applicable law or agreed to in writing, software
    checkArgument(out.nioBufferCount() == 1);

    byte[] counter = incrementInCounter();
  }


 * limitations under the License.
import static com.google.common.base.Preconditions.checkArgument;
/*
    ByteBuffer out = outBuf.internalNioBuffer(outBuf.writerIndex(), outBuf.writableBytes());
    // no destroy required
import java.nio.ByteBuffer;
      cipherTextAndTag.writeBytes(inBuf);
    byte[] counter = isClient ? inCounter : outCounter;
  static void incrementCounter(byte[] counter, byte[] oldCounter) throws GeneralSecurityException {
  private byte[] incrementOutCounter() throws GeneralSecurityException {
