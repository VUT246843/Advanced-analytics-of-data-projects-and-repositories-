  private static class AsciiStringByteSupplier extends ByteSupplier {
 * <a href="https://github.com/OpenHFT/Zero-Allocation-Hashing/blob/master/src/main/java/net/openhft/hashing/XxHash.java">

      v2 = Long.rotateLeft(v2, 31);
      checkArgument(offset + len <= src.length, "offset + len > src length");
      hash = (hash * P1) + P4;
    return finalize(hash);
    return finalize(hash);
    }

import java.nio.ByteOrder;
    }
    return hashBytes(supplier);

    @Override
    abstract long bytes();
      hash = Long.rotateLeft(hash, 11) * P1;
/*
      hash = (hash * P1) + P4;

      hash ^= v4;
    }
    input = Long.rotateLeft(input, 31);

    public long next64() {
        v2 = Long.rotateLeft(v2, 31);
      v1 *= P1;
    }
    ByteSupplier supplier = new AsciiStringByteSupplier(input);
      v4 *= P1;
    private final byte[] src;
    hash ^= hash >>> 33;
    hash = Long.rotateLeft(hash, 11) * P1;
    private PlainByteSupplier(byte[] src, int offset, int len) {
    @Override
  private static class PlainByteSupplier extends ByteSupplier {
      return ((next16() & 0xFFFF) | ((next16() & 0xFFFF) << 16));
    }
      return remain;
    hash ^= (input & 0xFFFFFFFFL) * P1;
      v3 = Long.rotateLeft(v3, 31);
  long hashBytes(byte[] bytes) {
    return hashShort((short) input);


import static com.google.common.base.Preconditions.checkArgument;
    ByteSupplier supplier = new PlainByteSupplier(bytes, offset, len);
      hash ^= v1;

  }
  }

      hash ^= v2;
  long hashByte(byte input) {
    this.seed = seed;
    @Override
      hash = (hash * P1) + P4;
      hash ^= (supplier.next32() & 0xFFFFFFFFL) * P1;
    private AsciiStringByteSupplier(String str) {
package io.grpc.xds;
 */
 *

    hash = Long.rotateLeft(hash, 27) * P1 + P4;
    }
  // Primes if treated as unsigned

    }
    public byte next8() {
    }
        v1 *= P1;
      remain = len;
/**

      this.bytes = str.length();
      return ((next32() & 0xFFFFFFFFL) | ((next32() & 0xFFFFFFFFL) << 32));

  private abstract static class ByteSupplier {
/*
      v2 *= P2;
        v1 = Long.rotateLeft(v1, 31);
  long hashInt(int input) {
      v1 = Long.rotateLeft(v1, 31);
 *

      pos = offset;
        v3 = Long.rotateLeft(v3, 31);
  }
  private static final long P3 = 1609587929392839161L;
      return (long) bytes - pos;
    long hash;

      v2 *= P1;
    while (supplier.remaining() != 0) { //treat as unsigned bytes
      v4 *= P2;
    ByteSupplier supplier = new PlainByteSupplier(bytes);
    hash *= P2;
    }
      hash ^= k1;
    private final String str;
  }

  }
 * Copyright 2021 Higher Frequency Trading http://www.higherfrequencytrading.com

      k1 = Long.rotateLeft(k1, 31);
    hash *= P3;
    hash ^= input;
      long v2 = seed + P2;
    while (supplier.remaining() >= 8) {
      return src[pos++];
    @Override
    if (supplier.remaining() >= 32) {
    public long bytes() {
      this.str = checkNotNull(str, "str");

    long hash = seed + P5 + 4;

  private static final long P1 = -7046029288634856825L;
    hash ^= hash >>> 32;
 * Forked from zero-allocation-hashing-0.14 (https://github.com/OpenHFT/Zero-Allocation-Hashing).
    @Override
    private final int len;
    public int next32() {
          + Long.rotateLeft(v3, 12)
    return finalize(hash);
  private final long voidHash;
    }


    input *= P2;
 */

}

        v3 *= P1;
    long hash = seed + P5 + 8;
    return hashBytes(supplier);
    return finalize(hash);
      v3 *= P2;
      long v1 = seed + P1 + P2;
      hash = seed + P5;


 * http://www.apache.org/licenses/LICENSE-2.0
      remain--;
        v2 += supplier.next64() * P2;
    hash ^= (input & 0xFFL) * P5;

  private static final long P4 = -8796714831421723037L;
  }
 * <p>This implementation is a simplified version adapted from
      long v3 = seed;
    @Override
    input = byteOrder == ByteOrder.LITTLE_ENDIAN ? input : Integer.reverseBytes(input);
  private static final long P2 = -4417276706812531889L;
    }
  long hashAsciiString(String input) {

 * Licensed under the Apache License, Version 2.0 (the "License");
    hash += supplier.bytes();
    long hash = seed + P5 + 2;
      checkArgument(offset <= src.length, "offset > src length");
      return len;
        v2 *= P1;
    hash ^= ((input >> 8) & 0xFFL) * P5;
        v4 = Long.rotateLeft(v4, 31);

  private static final ByteOrder byteOrder = ByteOrder.nativeOrder();
  }

  private final long seed;


    private final int bytes;
      long k1 = supplier.next64();
        v4 += supplier.next64() * P2;
    char next16() {
      this.src = checkNotNull(src, "src");
      v4 = Long.rotateLeft(v4, 31);
    hash = Long.rotateLeft(hash, 11) * P1;
    private int pos;
    }
    hash ^= (input & 0xFF) * P5;

  long hashChar(char input) {
 * OpenHFT/Zero-Allocation-Hashing</a>.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      hash = (Long.rotateLeft(hash, 27) * P1) + P4;
      k1 *= P2;
  }

  XxHash64(long seed) {
  private static long finalize(long hash) {
    hash = Long.rotateLeft(hash, 23) * P2 + P3;
          + Long.rotateLeft(v4, 18);
      v1 *= P2;


      return (byte) str.charAt(pos++);

  long hashShort(short input) {
import static com.google.common.base.Preconditions.checkNotNull;
    private PlainByteSupplier(byte[] src) {
 */
  private static final long P5 = 2870177450012600261L;
    public byte next8() {
  }
      hash = (Long.rotateLeft(hash, 23) * P2) + P3;
      long v4 = seed - P1;
  private long hashBytes(ByteSupplier supplier) {
      this(src, 0, src.length);
    return finalize(hash);
  long hashLong(long input) {
final class XxHash64 {
    private int remain;
 * The XxHash is a fast, non-cryptographic, 64-bit hash function that has excellent avalanche

        v3 += supplier.next64() * P2;
    public long remaining() {
    }
      hash ^= v3;
    input = byteOrder == ByteOrder.LITTLE_ENDIAN ? input : Short.reverseBytes(input);
    input = byteOrder == ByteOrder.LITTLE_ENDIAN ? input : Long.reverseBytes(input);
    long hash = seed + P5 + 1;
 * You may obtain a copy of the License at

    this.voidHash = finalize(seed + P5);

      hash = (hash * P1) + P4;
    }
    hash = Long.rotateLeft(hash, 11) * P1;


          + Long.rotateLeft(v2, 7)

 * limitations under the License.
        v1 += supplier.next64() * P2;

      } while (supplier.remaining() >= 32);
      k1 *= P1;
    input *= P1;
    abstract long remaining();
    }
    return voidHash;
    abstract byte next8();
    }
  }
 *



 * See the License for the specific language governing permissions and
  }
  }
 *
    return hashBytes(supplier);
  long hashBytes(byte[] bytes, int offset, int len) {
 * Unless required by applicable law or agreed to in writing, software
    private int pos;
      do {

      hash = Long.rotateLeft(v1, 1)
    public long bytes() {
        v4 *= P1;
  long hashVoid() {
  }
  }
      this.len = len;

    hash ^= hash >>> 29;
      return bytes;
 * distributed under the License is distributed on an "AS IS" BASIS,
    public long remaining() {
  static final XxHash64 INSTANCE = new XxHash64(0);
 * and 2-way bit independence properties.
  }

      hash ^= (supplier.next8() & 0xFF) * P5;

 * Modified by the gRPC Authors
    } else {
      return (char) ((next8() & 0xFF) | ((next8() & 0xFF) << 8));
 * you may not use this file except in compliance with the License.
    return hash;
      v3 *= P1;
    if (supplier.remaining() >= 4) { //treat as unsigned ints
