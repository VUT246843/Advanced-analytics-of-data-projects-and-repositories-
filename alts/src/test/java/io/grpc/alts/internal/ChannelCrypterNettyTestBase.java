    frameDecrypt.tag = out.slice(out.readerIndex() + out.readableBytes() - tagLen, tagLen);
    FrameDecrypt frameDecrypt = frameDecryptOfEncrypt(frameEncrypt);
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_MESSAGE_RE);
    FrameEncrypt frameEncrypt = new FrameEncrypt();
  public void reflection() throws GeneralSecurityException {
    ByteBuf cipher1 = getDirectBuffer(outLen - lastLen - tagLen, ref);
    ByteBuf out;
import io.netty.buffer.Unpooled;

        }
  public void corruptMessage() throws GeneralSecurityException {

  }
    int outLen = out.readableBytes();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    frameDecrypt.out = getDirectBuffer(out.readableBytes(), ref);
    // Call decrypt overload that takes ciphertext and tag.
    }
import io.netty.util.ReferenceCounted;
    }
import static com.google.common.truth.Truth.assertThat;
import java.util.Collections;

  FrameEncrypt createFrameEncrypt(String message) {
    assertThat(frameEncrypt.plain.get(0).slice(0, frameDecrypt.out.readableBytes()))
import java.util.ArrayList;
  @Test
    client.encrypt(frameEncrypt2.out, frameEncrypt2.plain);
  @Test
 * limitations under the License.
import static org.junit.Assert.fail;


    } catch (AEADBadTagException ex) {

 * See the License for the specific language governing permissions and

  }

    List<ByteBuf> ciphertext;
      fail("Exception expected");
    client.encrypt(frameEncrypt.out, frameEncrypt.plain);

    frame.out = getDirectBuffer(messageBytes.length + client.getSuffixLength(), ref);
    cipher1.writeBytes(out, 0, outLen - lastLen - tagLen);

        .isEqualTo(frameDecrypt.out);
    try {
 *
  }
    server.decrypt(frameDecrypt.out, frameEncrypt.out);
      assertThat(frameEncrypt.plain.get(0).slice(0, frameDecrypt.out.readableBytes()))
          .isEqualTo(frameDecrypt.out);
}
    client.encrypt(frameEncrypt.out, frameEncrypt.plain);
    } catch (AEADBadTagException ex) {
    FrameEncrypt frame = new FrameEncrypt();
    FrameDecrypt frameDecrypt2 = frameDecryptOfEncrypt(frameEncrypt);
  private static final String DECRYPTION_FAILURE_MESSAGE_RE = "Tag mismatch|BAD_DECRYPT";
      fail("Exception expected");
import static io.grpc.alts.internal.ByteBufTestUtils.getRandom;
  }
  public void encryptDecryptLarge() throws GeneralSecurityException {
/*
 * you may not use this file except in compliance with the License.
      client.decrypt(frameDecrypt.out, frameDecrypt.tag, frameDecrypt.ciphertext);

package io.grpc.alts.internal;
    frameEncrypt.plain = Collections.singletonList(plain);
  }
  @Test

      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_MESSAGE_RE);
    plain1.writeBytes(messageBytes, 0, messageBytes.length - lastLen);
    String message = "Hello world";
  static final class FrameDecrypt {

  protected final List<ReferenceCounted> references = new ArrayList<>();

    client.encrypt(frameEncrypt.out, frameEncrypt.plain);
 * Licensed under the Apache License, Version 2.0 (the "License");
    FrameEncrypt frameEncrypt = createFrameEncrypt(message);
    frameDecrypt.ciphertext =
  }
    } catch (AEADBadTagException ex) {
    return frame;
        .isEqualTo(frameDecrypt.out);
    server.decrypt(frameDecrypt.out, frameDecrypt.tag, frameDecrypt.ciphertext);
    }
    } catch (AEADBadTagException ex) {
    FrameEncrypt frameEncrypt = createFrameEncrypt(message);
    FrameDecrypt frameDecrypt1 = frameDecryptOfEncrypt(frameEncrypt);
    int tagLen = client.getSuffixLength();
      fail("Exception expected");
    }
    try {
  static final class FrameEncrypt {

    ByteBuf plain1 = getDirectBuffer(messageBytes.length - lastLen, ref);
public abstract class ChannelCrypterNettyTestBase {
    frame.plain = Collections.singletonList(plain);
    cipher2.writeBytes(out, outLen - tagLen - lastLen, lastLen);
 *
    FrameDecrypt frameDecrypt = frameDecryptOfEncrypt(frameEncrypt);
  public void encryptDecryptComposite() throws GeneralSecurityException {
    String message = "Hello world";
    FrameDecrypt frameDecrypt = new FrameDecrypt();

    assertThat(frameEncrypt.plain.get(0).slice(0, frameDecrypt.out.readableBytes()))

      client.decrypt(frameDecrypt.out, frameDecrypt.tag, frameDecrypt.ciphertext);

    frameEncrypt.out.setByte(3, frameEncrypt.out.getByte(3) + 1);
    try {
    ByteBuf out = frameEncrypt.out;
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_MESSAGE_RE);
    }
  public void encryptDecryptMultiple() throws GeneralSecurityException {
    frameEncrypt.plain = Collections.singletonList(plain);
          }
import io.netty.buffer.ByteBuf;
import static java.nio.charset.StandardCharsets.UTF_8;
    FrameEncrypt frameEncrypt2 = createFrameEncrypt(message);
    client.encrypt(frameEncrypt.out, frameEncrypt.plain);
  FrameDecrypt frameDecryptOfEncrypt(FrameEncrypt frameEncrypt) {
    String message = "Hello world";
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void encryptDecrypt() throws GeneralSecurityException {
    int lastLen = 2;
    FrameDecrypt frameDecrypt = frameDecryptOfEncrypt(frameEncrypt);
  @Test
        @Override
  @Test
        Collections.singletonList(out.slice(out.readerIndex(), out.readableBytes() - tagLen));
    byte[] messageBytes = message.getBytes(UTF_8);
  @Test
 * You may obtain a copy of the License at
import static io.grpc.alts.internal.ByteBufTestUtils.getDirectBuffer;
  public ChannelCrypterNetty client;
 * Unless required by applicable law or agreed to in writing, software
    FrameEncrypt frameEncrypt = createFrameEncrypt(message);
    for (int i = 0; i < 512; ++i) {
  }
    frameEncrypt.out = getDirectBuffer(plain.readableBytes() + client.getSuffixLength(), ref);
  }

import org.junit.Test;

    ByteBuf tag;
    String message = "Hello world";
        .isEqualTo(frameDecrypt.out);
    ByteBuf cipher2 = getDirectBuffer(lastLen, ref);
import java.util.List;
    plain.writeBytes(messageBytes);
    String message = "Hello world";
import javax.crypto.AEADBadTagException;
    server.decrypt(frameDecrypt.out, frameDecrypt.tag, frameDecrypt.ciphertext);


      FrameDecrypt frameDecrypt = frameDecryptOfEncrypt(frameEncrypt);
    client.encrypt(frameEncrypt.out, frameEncrypt.plain);
  }
    frameDecrypt.out = getDirectBuffer(out.readableBytes(), ref);
  }
    ByteBuf plain = Unpooled.wrappedBuffer(plain1, plain2);
 */
    ByteBuf out;
  @Test
  public void replayMessage() throws GeneralSecurityException {
 *
  private final RegisterRef ref =
    FrameDecrypt frameDecrypt = frameDecryptOfEncrypt(frameEncrypt2);
 *     http://www.apache.org/licenses/LICENSE-2.0
      client.decrypt(frameDecrypt.out, frameDecrypt.tag, frameDecrypt.ciphertext);

/** Abstract class for unit tests of {@link ChannelCrypterNetty}. */

    String message = "Hello world";
  @Test
      fail("Exception expected");

    ByteBuf cipher = Unpooled.wrappedBuffer(cipher1, cipher2);
  public void skipMessage() throws GeneralSecurityException {
import java.security.GeneralSecurityException;
  }
    FrameDecrypt frameDecrypt = new FrameDecrypt();
    server.decrypt(frameDecrypt1.out, frameDecrypt1.tag, frameDecrypt1.ciphertext);
            references.add(buf);
        public ByteBuf register(ByteBuf buf) {
    frameDecrypt.tag = out.slice(out.readerIndex() + out.readableBytes() - tagLen, tagLen);

      client.encrypt(frameEncrypt.out, frameEncrypt.plain);
      };
      server.decrypt(frameDecrypt.out, frameDecrypt.tag, frameDecrypt.ciphertext);
    FrameEncrypt frameEncrypt = new FrameEncrypt();
    client.encrypt(frameEncrypt1.out, frameEncrypt1.plain);
      new RegisterRef() {
    ByteBuf out = frameEncrypt.out;
import io.grpc.alts.internal.ByteBufTestUtils.RegisterRef;
    ByteBuf plain2 = getDirectBuffer(lastLen, ref);
    return frameDecrypt;
    String message = "Hello world";
    FrameDecrypt frameDecrypt = frameDecryptOfEncrypt(frameEncrypt);
    ByteBuf plain = getRandom(17 * 1024, ref);

    assertThat(frameEncrypt.plain.get(0).slice(0, frameDecrypt.out.readableBytes()))

    FrameEncrypt frameEncrypt1 = createFrameEncrypt(message);
      server.decrypt(frameDecrypt2.out, frameDecrypt2.tag, frameDecrypt2.ciphertext);
      FrameEncrypt frameEncrypt = createFrameEncrypt(message);
    FrameEncrypt frameEncrypt = createFrameEncrypt(message);
    ByteBuf plain = getDirectBuffer(messageBytes.length, ref);
          return buf;
  }
    frameEncrypt.out = getDirectBuffer(messageBytes.length + client.getSuffixLength(), ref);
  public ChannelCrypterNetty server;
    byte[] messageBytes = message.getBytes(UTF_8);
    client.encrypt(frameEncrypt.out, frameEncrypt.plain);
 * Copyright 2018 The gRPC Authors
    frameDecrypt.ciphertext = Collections.singletonList(cipher);
    List<ByteBuf> plain;
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_MESSAGE_RE);
          if (buf != null) {
    int tagLen = client.getSuffixLength();
    try {
    plain2.writeBytes(messageBytes, messageBytes.length - lastLen, lastLen);
