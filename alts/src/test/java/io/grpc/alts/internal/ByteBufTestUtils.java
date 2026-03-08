    Preconditions.checkArgument(num > 0);
 * See the License for the specific language governing permissions and
import java.util.ArrayList;
import io.netty.buffer.Unpooled;
    int fragmentSize = buf.readableBytes() / num;
    buf.writeBytes(bytes);
  /** Get random bytes. */
/*
      int readBytes = num == 0 ? buf.readableBytes() : fragmentSize;
    ByteBuf out = in.slice(in.writerIndex(), len);
public final class ByteBufTestUtils {
      num--;
      ByteBuf tmpBuf = getDirectBuffer(readBytes, ref);
  // The {@code ref} argument can be used to register the buffer for {@code release}.
    random.nextBytes(bytes);
 *
 *
    return fragmentedBufs;
    byte[] bytes = new byte[len];
import java.util.Random;
    ByteBuf register(ByteBuf buf);
import com.google.common.base.Preconditions;
  /** Fragment byte buffer into multiple pieces. */
 * You may obtain a copy of the License at
  public static List<ByteBuf> fragmentByteBuf(ByteBuf in, int num, RegisterRef ref) {
 * you may not use this file except in compliance with the License.
package io.grpc.alts.internal;
    ByteBuf buf = getDirectBuffer(len, ref);
    while (buf.isReadable()) {
    ByteBuf buf = in.slice();
  public static ByteBuf getDirectBuffer(int len, RegisterRef ref) {
  }
 */
import java.security.SecureRandom;
import java.util.List;

      fragmentedBufs.add(tmpBuf);
 * limitations under the License.
  public static ByteBuf getRandom(int len, RegisterRef ref) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 *

  }
  }
 * Unless required by applicable law or agreed to in writing, software
  }
  public interface RegisterRef {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2018 The gRPC Authors
  }


    List<ByteBuf> fragmentedBufs = new ArrayList<>(num);
    return out.writerIndex(0);
}
  // TODO: allow the allocator to be passed in.

 * distributed under the License is distributed on an "AS IS" BASIS,

import io.netty.buffer.ByteBuf;
    in.writerIndex(in.writerIndex() + len);

    return buf;

    return ref.register(Unpooled.directBuffer(len));
    }
  static ByteBuf writeSlice(ByteBuf in, int len) {
      tmpBuf.writeBytes(buf, readBytes);
  private static final Random random = new SecureRandom();
 * Licensed under the Apache License, Version 2.0 (the "License");
    Preconditions.checkArgument(len <= in.writableBytes());
