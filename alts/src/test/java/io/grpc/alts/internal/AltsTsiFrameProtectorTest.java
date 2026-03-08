
    } catch (IllegalArgumentException ex) {


    return buf;
    ByteBuf plain = getRandom(payloadBytes, ref);
 *
    ByteBuf out2 = ref((ByteBuf) out.get(1));

    assertThat(in.readableBytes()).isEqualTo(0);
 * you may not use this file except in compliance with the License.
  }
    ByteBuf frameOut2 = writeSlice(outFrame, payloadBytes2 + FakeChannelCrypter.getTagBytes());
  }
      unprotector.unprotect(in, out, alloc);
    unprotector.unprotect(protectedBuf, out, alloc);
    assertThat(out1).isEqualTo(plain);
                + payloadBytes,
        @Override
  public void parserHeader_frameLengthNegativeFails() throws GeneralSecurityException {
    unprotector.destroy();

            ref);
      unprotector.unprotect(protectedBuf, out, alloc);
    AltsTsiFrameProtector.Unprotector unprotector =
    references.clear();
    in.writeIntLE(6);
  @Before
    outFrame.writeIntLE(
  }

    List<Object> out = new ArrayList<>();
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    crypter.encrypt(frameOut1, framePlain1);
import org.junit.After;
    List<Object> out = new ArrayList<>();
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    // when the remainder of the header is given.
    plain.readerIndex(0);
      assertThat(ex).hasMessageThat().contains("Invalid header field: frame type");

    FakeChannelCrypter crypter = new FakeChannelCrypter();
  public void parserHeader_frameZeroOk() throws GeneralSecurityException {
    ByteBuf frameOut2 = writeSlice(protectedBuf, payloadBytes2 + FakeChannelCrypter.getTagBytes());
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);
    outFrame.writeIntLE(6);
import com.google.common.testing.GcFinalization;
                + FakeChannelCrypter.getTagBytes()
  @After

            + payloadBytes1
  }
    unprotector.unprotect(protectedBuf, out, alloc);

        getDirectBuffer(
    }

    in.writeIntLE(-1);
    protectedBuf.writeIntLE(
  public void parseFrame_twoFramesNoFragment() throws GeneralSecurityException {
    int payloadBytes1 = 1024;
  @Test
    in.writeIntLE(6);
  @Test
    assertThat(outFrame.refCnt()).isEqualTo(1);
import static io.grpc.alts.internal.ByteBufTestUtils.getRandom;
    // This is an invalid header length field, make sure it triggers an error
          }
    crypter.encrypt(frameOut2, framePlain2);
import java.security.GeneralSecurityException;
        getDirectBuffer(
    unprotector.unprotect(in1, out, alloc);
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    List<ByteBuf> framePlain2 = Collections.singletonList(plain);

  }



  @Test

    List<Object> out = new ArrayList<>();
    outFrame.writeIntLE(6);
    List<Object> out = new ArrayList<>();
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
    try {
  }
    AltsTsiFrameProtector.Unprotector unprotector =
    protectedBuf.writeIntLE(6);
    outFrame.writeIntLE(
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
            references.add(buf);
    crypter.encrypt(frameOut1, framePlain1);
            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);

    int payloadBytes2 = payloadBytes - payloadBytes1;
    List<ByteBuf> framePlain1 = Collections.singletonList(plain.readSlice(payloadBytes1));
            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);
  @Test
    in.writeIntLE(FRAME_MIN_SIZE);
    int payloadBytes = 1536;
    in.writeIntLE(6);
import org.junit.Before;

            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);

    }
    unprotector.destroy();
    ByteBuf emptyBuf = getDirectBuffer(0, ref);
      fail("Exception expected");
            payloadBytes
                + AltsTsiFrameProtector.getHeaderBytes()),
    AltsTsiFrameProtector.Unprotector unprotector =

    assertThat(out.size()).isEqualTo(1);
                + payloadBytes
    ByteBuf in1 = in.readSlice(AltsTsiFrameProtector.getHeaderBytes() - 1);
    ByteBuf in1 = in.readSlice(AltsTsiFrameProtector.getHeaderBytes() - 1);
 * distributed under the License is distributed on an "AS IS" BASIS,
                + payloadBytes
    ByteBuf frameOut1 = writeSlice(protectedBuf, payloadBytes1 + FakeChannelCrypter.getTagBytes());

      fail("Exception expected");
    in.writeIntLE(
    try {
            + payloadBytes2
    List<ByteBuf> framePlain1 = Collections.singletonList(plain.readSlice(payloadBytes1));
    unprotector.destroy();
  public void setUp() {
import java.util.List;
        getDirectBuffer(
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
    in.writeIntLE(FRAME_MIN_SIZE);
  private final List<ReferenceCounted> references = new ArrayList<>();
        AltsTsiFrameProtector.getLimitMaxAllowedFrameSize()
 *
        AltsTsiFrameProtector.getLimitMaxAllowedFrameSize()
    unprotector.destroy();
    // The protectedBuf is buffered inside the unprotector.
    }
import io.netty.util.ResourceLeakDetector.Level;
    ByteBuf in = getDirectBuffer(AltsTsiFrameProtector.getHeaderBytes(), ref);


    List<Object> out = new ArrayList<>();
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;

    assertThat(protectedBuf.refCnt()).isEqualTo(1);
  private static final int FRAME_MIN_SIZE =
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
            2 * (AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes())
            ref);
            + 1);
    List<Object> out = new ArrayList<>();
    in.writeIntLE(6);
    ByteBuf outFrame =
    ResourceLeakDetector.setLevel(Level.PARANOID);
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
    unprotector.unprotect(emptyBuf, out, alloc);
    assertThat(out.size()).isEqualTo(2);
    protectedBuf.writeIntLE((byte) -1);
        getDirectBuffer(

        public ByteBuf register(ByteBuf buf) {
    ByteBuf in =

                + AltsTsiFrameProtector.getHeaderBytes(),
    int payloadBytes = 1536;

    outFrame.writeIntLE(6);
            + FakeChannelCrypter.getTagBytes());
            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);
    for (ReferenceCounted reference : references) {
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
      };
  @Test
    unprotector.unprotect(outFrame, out, alloc);


    AltsTsiFrameProtector.Unprotector unprotector =
    protectedBuf.writeIntLE(
      assertThat(ex).hasMessageThat().contains("Invalid header field: frame size too small");
      assertThat(ex).hasMessageThat().contains("Invalid header field: frame size too large");
    List<Object> out = new ArrayList<>();
                + FakeChannelCrypter.getTagBytes(),
    try {
    assertThat(out.size()).isEqualTo(1);
  private final RegisterRef ref =
import static io.grpc.alts.internal.ByteBufTestUtils.writeSlice;
import io.netty.util.ReferenceCounted;
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
    ByteBuf out1 = ref((ByteBuf) out.get(0));
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
    }
    assertThat(in2.readableBytes()).isEqualTo(0);
        getDirectBuffer(
                + AltsTsiFrameProtector.getHeaderBytes()
 *
    // Increase our chances to detect ByteBuf leaks.
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
    int payloadBytes = 1024;
  }

  }
  public void parserHeader_frameTooSmall() throws GeneralSecurityException {
    unprotector.destroy();
    assertThat(protectedBuf.refCnt()).isEqualTo(2);
import static com.google.common.truth.Truth.assertThat;
import io.grpc.alts.internal.ByteBufTestUtils.RegisterRef;
}
    unprotector.destroy();
import java.util.ArrayList;
    int payloadBytes1 = 1024;

            + payloadBytes1
    } catch (IllegalArgumentException ex) {
  }
    } catch (IllegalArgumentException ex) {
            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);
@RunWith(JUnit4.class)
  }
    assertThat(protectedBuf.readableBytes()).isEqualTo(0);
    int payloadBytes2 = payloadBytes - payloadBytes1;

    in.writeIntLE(
      reference.release();
  public void parserHeader_frameTypeInvalid() throws GeneralSecurityException {
        getDirectBuffer(

    try {
        getDirectBuffer(

    unprotector.unprotect(in, out, alloc);

    int payloadBytes2 = payloadBytes - payloadBytes1;
            + payloadBytes1
import org.junit.runners.JUnit4;
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    in.writeIntLE(FRAME_MIN_SIZE - 1);
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
  }
            + payloadBytes
  @Test
    ByteBuf outFrame =
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
 */
import io.netty.buffer.ByteBufAllocator;
/*
    ByteBuf in2 = in.readSlice(1);
    crypter.encrypt(frameOut1, framePlain1);
  @Test
  }
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
  public void parserHeader_frameOkFragment() throws GeneralSecurityException {
    unprotector.destroy();
      assertThat(ex).hasMessageThat().contains("Invalid header field: frame size too small");


            ref);
            + FakeChannelCrypter.getTagBytes());

    in.writeIntLE(FRAME_MIN_SIZE);
  }

    List<Object> out = new ArrayList<>();
    assertThat(in.readableBytes()).isEqualTo(0);
import io.netty.buffer.ByteBuf;
      AltsTsiFrameProtector.getHeaderTypeFieldBytes() + FakeChannelCrypter.getTagBytes();
    try {
      new RegisterRef() {
    unprotector.destroy();
            + FakeChannelCrypter.getTagBytes());
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
    if (buf != null) {
    assertThat(out.size()).isEqualTo(1);
    ByteBuf plain = getRandom(payloadBytes, ref);
    }
      fail("Exception expected");
  public void parseFrame_oneFrameNoFragment() throws GeneralSecurityException {
    assertThat(out1).isEqualTo(plain);
      fail("Exception expected");
    List<ByteBuf> framePlain2 = Collections.singletonList(plain);
      fail("Exception expected");
        protectedBuf.readSlice(
  @Test
      assertThat(ex).hasMessageThat().contains("Invalid header field: frame size too small");
        out,
    crypter.encrypt(frameOut, framePlain);
    ByteBuf in =
    int payloadBytes1 = 1024;
    ByteBuf frameOut1 = writeSlice(outFrame, payloadBytes1 + FakeChannelCrypter.getTagBytes());
    protectedBuf.writeIntLE(6);
    unprotector.unprotect(
  }
            + payloadBytes2
    } catch (IllegalArgumentException ex) {
    assertThat(out.size()).isEqualTo(1);
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
  public void parserHeader_frameTooLarge() throws GeneralSecurityException {
import io.netty.util.ResourceLeakDetector;
    List<ByteBuf> framePlain = Collections.singletonList(plain);
    FakeChannelCrypter crypter = new FakeChannelCrypter();
  @Test
    unprotector.destroy();
    List<Object> out = new ArrayList<>();
package io.grpc.alts.internal;
    ByteBuf in =
      unprotector.unprotect(in, out, alloc);
    in.writeIntLE(5);
    ByteBuf protectedBuf =
    ByteBuf frameOut1 = writeSlice(protectedBuf, payloadBytes1 + FakeChannelCrypter.getTagBytes());
            + FakeChannelCrypter.getTagBytes());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    AltsTsiFrameProtector.Unprotector unprotector =
import org.junit.Test;
            + payloadBytes2

          return buf;
        getDirectBuffer(
import static org.junit.Assert.fail;

  private ByteBuf ref(ByteBuf buf) {
    protectedBuf.writeIntLE(
    unprotector.destroy();
    assertThat(outFrame.readableBytes()).isEqualTo(0);
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
            + FakeChannelCrypter.getTagBytes());
            2 * (AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes())
    ByteBuf in =
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
  @Test

    ByteBuf plain = getRandom(payloadBytes, ref);
        getDirectBuffer(

    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
            + FakeChannelCrypter.getTagBytes());
      references.add(buf);
    List<ByteBuf> framePlain1 = Collections.singletonList(plain.readSlice(payloadBytes1));
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
    FakeChannelCrypter crypter = new FakeChannelCrypter();
 * Copyright 2018 The gRPC Authors
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;

    protectedBuf.writeIntLE(6);

    unprotector.unprotect(outFrame, out, alloc);

    ByteBuf out1 = ref((ByteBuf) out.get(0));
    // Make sure that destroying twice does not throw.
  public void parserHeader_EmptyUnprotectNoRetain() throws GeneralSecurityException {
    assertThat(out1).isEqualTo(plain);
    AltsTsiFrameProtector.Unprotector unprotector =
    List<Object> out = new ArrayList<>();
  public void teardown() {
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    unprotector.unprotect(in2, out, alloc);
    FakeChannelCrypter crypter = new FakeChannelCrypter();
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
      assertThat(ex).hasMessageThat().contains("Invalid header field: frame size too small");
    // Make sure that unprotector does not hold onto buffered ByteBuf instance after destroy.

 * limitations under the License.
            AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes(), ref);
  }


    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
    AltsTsiFrameProtector.Unprotector unprotector =
    FakeChannelCrypter crypter = new FakeChannelCrypter();
            ref);
    AltsTsiFrameProtector.Unprotector unprotector =
    unprotector.unprotect(in, out, alloc);
  public void parseFrame_twoFramesFragmentSecond() throws GeneralSecurityException {
import java.util.Collections;
    assertThat(in1.readableBytes()).isEqualTo(0);
    plain.readerIndex(0);
    }
    List<ByteBuf> framePlain2 = Collections.singletonList(plain);
 * You may obtain a copy of the License at
  public void parseHeader_frameFailFragment() throws GeneralSecurityException {
    }
    ByteBuf in =
    AltsTsiFrameProtector.Unprotector unprotector =
    assertThat(out1).isEqualTo(plain.readSlice(payloadBytes1));
    AltsTsiFrameProtector.Unprotector unprotector =
            - AltsTsiFrameProtector.getHeaderLenFieldBytes()
    in.writeIntLE(6);
                + payloadBytes
    in.writeIntLE(FRAME_MIN_SIZE - 1);
    try {
    GcFinalization.awaitFullGc();
      fail("Exception expected");
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;

    ByteBuf out1 = ref((ByteBuf) out.get(0));
    ByteBuf in =

        getDirectBuffer(
    assertThat(out2).isEqualTo(plain);
        new AltsTsiFrameProtector.Unprotector(crypter, alloc);
  @Test
    AltsTsiFrameProtector.Unprotector unprotector =
        getDirectBuffer(
  @Test
    unprotector.destroy();
    protectedBuf.writeIntLE(6);
    ByteBuf protectedBuf =
    } catch (IllegalArgumentException ex) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void parserHeader_frameMaxOk() throws GeneralSecurityException {

        }
          if (buf != null) {
import org.junit.runner.RunWith;


    plain.readerIndex(0);
public class AltsTsiFrameProtectorTest {
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
 * See the License for the specific language governing permissions and
    unprotector.destroy();
    } catch (IllegalArgumentException ex) {
    ByteBuf plain = getRandom(payloadBytes, ref);
    unprotector.destroy();
/** Unit tests for {@link AltsTsiFrameProtector}. */

      unprotector.unprotect(in, out, alloc);
    in.writeIntLE(6);
                + AltsTsiFrameProtector.getHeaderBytes(),

    List<Object> out = new ArrayList<>();
    protectedBuf.writeIntLE(
    ByteBuf frameOut2 = writeSlice(protectedBuf, payloadBytes2 + FakeChannelCrypter.getTagBytes());

  }

    crypter.encrypt(frameOut2, framePlain2);

    }
    plain.readerIndex(0);


    assertThat(in1.readableBytes()).isEqualTo(0);
    assertThat(in2.readableBytes()).isEqualTo(0);
  @Test
    assertThat(protectedBuf.refCnt()).isEqualTo(1);

    AltsTsiFrameProtector.Unprotector unprotector =
    unprotector.destroy();
    assertThat(protectedBuf.refCnt()).isEqualTo(2);
    protectedBuf.writeIntLE(6);
            - AltsTsiFrameProtector.getHeaderLenFieldBytes());
            + FakeChannelCrypter.getTagBytes());
    ByteBuf out1 = ref((ByteBuf) out.get(0));

    ByteBuf frameOut = writeSlice(outFrame, payloadBytes + FakeChannelCrypter.getTagBytes());
    int payloadBytes = 1536;
            AltsTsiFrameProtector.getHeaderBytes()
    List<Object> out = new ArrayList<>();
    List<Object> out = new ArrayList<>();

    in.writeIntLE(6);
  public void parseFrame_twoFramesNoFragment_Leftover() throws GeneralSecurityException {
        alloc);
    crypter.encrypt(frameOut2, framePlain2);
    ByteBuf in =
import static io.grpc.alts.internal.ByteBufTestUtils.getDirectBuffer;
      unprotector.unprotect(in, out, alloc);
    ByteBufAllocator alloc = ByteBufAllocator.DEFAULT;
    unprotector.unprotect(in1, out, alloc);
    outFrame.writeIntLE(
    ByteBuf in2 = in.readSlice(1);
    AltsTsiFrameProtector.Unprotector unprotector =
    assertThat(outFrame.readableBytes()).isEqualTo(0);

      unprotector.unprotect(in2, out, alloc);
    FakeChannelCrypter crypter = new FakeChannelCrypter();
        AltsTsiFrameProtector.getHeaderTypeFieldBytes()
            2 * (AltsTsiFrameProtector.getHeaderBytes() + FakeChannelCrypter.getTagBytes())
    assertThat(emptyBuf.refCnt()).isEqualTo(1);
