  }
  public static int getTagBytes() {

      if (tag.readByte() != TAG_BYTE) {
  public void destroy() {
    return TAG_BYTES;
import io.netty.buffer.ByteBuf;
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    return TAG_BYTES;

    checkState(!destroyCalled);
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
  private static final byte TAG_BYTE = (byte) 0xa1;
  public void decrypt(ByteBuf out, ByteBuf ciphertextAndTag) throws GeneralSecurityException {

 * Copyright 2018 The gRPC Authors
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
}
 * you may not use this file except in compliance with the License.
 * limitations under the License.

/*
    for (ByteBuf buf : ciphertext) {
package io.grpc.alts.internal;

  public void decrypt(ByteBuf out, ByteBuf tag, List<ByteBuf> ciphertext)
        out.writeByte(TAG_BYTE);

import static com.google.common.base.Preconditions.checkState;
  @Override
      out.writeBytes(buf);
public final class FakeChannelCrypter implements ChannelCrypterNetty {
    }
    checkState(!destroyCalled);
      for (int i = 0; i < TAG_BYTES; ++i) {
import java.security.GeneralSecurityException;
  }
  @Override
 */
    destroyCalled = true;
import javax.crypto.AEADBadTagException;
 * You may obtain a copy of the License at
    while (tag.isReadable()) {

  private boolean destroyCalled = false;
  public int getSuffixLength() {
      out.writeBytes(buf);
 * See the License for the specific language governing permissions and
  }

        throw new AEADBadTagException("Tag mismatch!");
  }

    checkState(!destroyCalled);
    ByteBuf ciphertext = ciphertextAndTag.readSlice(ciphertextAndTag.readableBytes() - TAG_BYTES);
  @Override
 * Unless required by applicable law or agreed to in writing, software
  public void encrypt(ByteBuf out, List<ByteBuf> plain) throws GeneralSecurityException {
 *
      }
  private static final int TAG_BYTES = 16;
    }
    for (ByteBuf buf : plain) {
 *

  @Override
    decrypt(out, /*tag=*/ ciphertextAndTag, Collections.singletonList(ciphertext));
      throws GeneralSecurityException {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
import java.util.Collections;
import java.util.List;

  }
