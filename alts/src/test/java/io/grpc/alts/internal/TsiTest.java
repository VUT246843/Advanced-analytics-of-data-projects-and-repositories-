        alloc);
 *
        Collections.singletonList(plaintextBuffer),
public final class TsiTest {
    String message = "hello world";
    TsiFrameProtector receiver = handshakers.getServer().createFrameProtector(alloc);

    ByteBuf protect = ref.register(protectOut.get(0));
    List<Object> unprotectOut = new ArrayList<>();
    TsiFrameProtector serverProtector = handshakers.getServer().createFrameProtector(alloc);
    serverProtector.destroy();
    } catch (AEADBadTagException ex) {
            protectOut.add(buf);
    List<Object> unprotectOut = new ArrayList<>();
    TsiFrameProtector sender = handshakers.getClient().createFrameProtector(alloc);
  public static void pingPongSmallFrameSmallBufferTest(
    serverProtector.destroy();
        alloc);
    serverProtector.destroy();
        }

  static void performHandshake(int transportBufferSize, Handshakers handshakers)
    TsiHandshaker clientHandshaker = handshakers.getClient();
        },

import io.netty.buffer.ByteBuf;
        handshakers.getServer().createFrameProtector(frameSize, alloc);
          }
  /** Ping pong test with exact frame size. */

    } catch (AEADBadTagException ex) {
  private TsiTest() {}
  }
        handshakers.getClient().createFrameProtector(frameProtectorOverhead + 3, alloc);
 * Copyright 2018 The gRPC Authors

  }
    sender.protectFlush(
          }
    TsiFrameProtector serverProtector =
    sender.protectFlush(
    public Handshakers(TsiHandshaker client, TsiHandshaker server) {
    ((Buffer) transportBuffer).limit(0); // Start off with an empty buffer

    ByteBuf plaintextBuffer = Unpooled.wrappedBuffer(message.getBytes(UTF_8));
    }
 * you may not use this file except in compliance with the License.
    clientProtector.destroy();
          @Override
    sendMessage(clientProtector, serverProtector, 1, EXAMPLE_MESSAGE1, ref);
import java.security.GeneralSecurityException;
    sendMessage(serverProtector, clientProtector, -1, EXAMPLE_MESSAGE1, ref);



  public static void handshakeSmallBufferTest(Handshakers handshakers)
    }
    receiver.destroy();



    sendMessage(serverProtector, clientProtector, EXAMPLE_MESSAGE2_LEN, EXAMPLE_MESSAGE2, ref);
  }
    sendMessage(clientProtector, serverProtector, -1, EXAMPLE_MESSAGE1, ref);
      throws GeneralSecurityException {
    for (Object unprotect : unprotectOut) {
    TsiFrameProtector receiver = handshakers.getServer().createFrameProtector(alloc);
    while (protect.isReadable()) {

  /** Test corrupted counter. */
      }
          }
      this.server = server;
    assertThat(unprotectOut.size()).isEqualTo(1);
    String message = "hello world";
      plaintextRecvd.writeBytes(unprotectBuf);
    TsiFrameProtector serverProtector =
    TsiHandshaker serverHandshaker = handshakers.getServer();
package io.grpc.alts.internal;
    }
    TsiFrameProtector sender = handshakers.getClient().createFrameProtector(alloc);
            + FakeChannelCrypter.getTagBytes();
      int frameProtectorOverhead, Handshakers handshakers, RegisterRef ref)
      receiver.unprotect(protect, unprotectOut, alloc);
    ByteBuf protect = ref.register(protectOut.get(0));
import java.util.ArrayList;
        },
      String message,
          @Override

    private final TsiHandshaker server;
    final List<ByteBuf> protectOut = new ArrayList<>();
    TsiFrameProtector clientProtector =
          @Override
      receiver.unprotect(protect, unprotectOut, alloc);

      throws GeneralSecurityException {
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_RE);
    public TsiHandshaker getClient() {
    // We send messages using small non-aligned buffers. We use 3 and 5, small primes.
  private static final String DECRYPTION_FAILURE_RE = "Tag mismatch|BAD_DECRYPT";

  public static class Handshakers {
  /** Ping pong test with small frame size. */

 *
  public static void pingPongSmallFrameTest(
import java.nio.ByteBuffer;
    ByteBuf plaintextBuffer = Unpooled.wrappedBuffer(message.getBytes(UTF_8));
        alloc);
      TsiFrameProtector sender,
    List<Object> unprotectOut = new ArrayList<>();
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
          @Override
    assertThat(protectOut.size()).isEqualTo(1);
  public static void corruptedCiphertextTest(Handshakers handshakers, RegisterRef ref)
        Collections.singletonList(plaintextBuffer),
    String message = "hello world";
      throws GeneralSecurityException {
    }
            protectOut.add(buf);
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
        Collections.singletonList(plaintextBuffer),

        alloc);
          }
        EXAMPLE_MESSAGE1.getBytes(UTF_8).length

  /** Ping pong test with small buffer size. */


    try {
            handshaker.processBytesFromPeer(transportBuffer);
    // Unprotect once to increase receiver counter.
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_RE);
    try {
  }
            + AltsTsiFrameProtector.getHeaderBytes()
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);

    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
    final List<ByteBuf> protectOut = new ArrayList<>();
    TsiFrameProtector clientProtector = handshakers.getClient().createFrameProtector(alloc);
    List<Object> unprotectOut = new ArrayList<>();
            handshaker.getBytesToSendToPeer(transportBuffer);
  /** A {@code TsiHandshaker} pair for running tests. */



    private final TsiHandshaker client;
    final List<ByteBuf> protectOut = new ArrayList<>();
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);

 */
    ByteBuffer transportBuffer = ByteBuffer.wrap(transportBufferBytes);



  }


        Collections.singletonList(plaintextBuffer),
  }
    serverProtector.destroy();

          if (handshaker.isInProgress()) {
          public void accept(ByteBuf buf) {
  }
    List<Object> unprotectOut = new ArrayList<>();
    sender.protectFlush(
    protect.setByte(tagIdx, protect.getByte(tagIdx) + 1);

  public static void pingPongSmallBufferTest(Handshakers handshakers, RegisterRef ref)
    sender.destroy();



            ((Buffer) transportBuffer).flip();

    TsiFrameProtector clientProtector =
  private static final int EXAMPLE_MESSAGE2_LEN = EXAMPLE_MESSAGE2.getBytes(UTF_8).length;
      throws GeneralSecurityException {
    assertThat(protectOut.size()).isEqualTo(1);
import static org.junit.Assert.fail;
      throws GeneralSecurityException {
          @Override

      return server;
import io.netty.buffer.UnpooledByteBufAllocator;


      fail("Exception expected");
          }
  private static final UnpooledByteBufAllocator alloc = UnpooledByteBufAllocator.DEFAULT;
        },
    } catch (AEADBadTagException ex) {
  /** Test corrupted tag. */
  private static final String EXAMPLE_MESSAGE2 = "oysteroystersoysterseateateat";
      RegisterRef ref)


    sendMessage(serverProtector, clientProtector, -1, EXAMPLE_MESSAGE2, ref);
    sendMessage(serverProtector, clientProtector, EXAMPLE_MESSAGE2_LEN, EXAMPLE_MESSAGE2, ref);
 * limitations under the License.

import io.grpc.alts.internal.TsiFrameProtector.Consumer;
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
  /** Test corrupted ciphertext. */

    sendMessage(clientProtector, serverProtector, EXAMPLE_MESSAGE1_LEN, EXAMPLE_MESSAGE1, ref);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    receiver.unprotect(protect.slice(), unprotectOut, alloc);
          public void accept(ByteBuf buf) {
    ByteBuf protect = ref.register(protectOut.get(0));
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
    protect.setByte(ciphertextIdx, protect.getByte(ciphertextIdx) + 1);
          public void accept(ByteBuf buf) {
        Collections.singletonList(plaintextBuffer),

import javax.crypto.AEADBadTagException;
    assertThat(protectOut.size()).isEqualTo(1);
    sender.protectFlush(
    final List<ByteBuf> protectOut = new ArrayList<>();
        },
      receiver.unprotect(buf, unprotectOut, alloc);

  private static void sendMessage(
            protectOut.add(buf);
      receiver.unprotect(protect, unprotectOut, alloc);
      fail("Exception expected");

    ByteBuf plaintextBuffer = Unpooled.wrappedBuffer(message.getBytes(UTF_8));
import static com.google.common.truth.Truth.assertThat;
      return client;
    serverProtector.destroy();
        new Consumer<ByteBuf>() {
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_RE);
  /**
    // We send messages using small non-aligned buffers. We use 3 and 5, small primes.

        new Consumer<ByteBuf>() {
      for (TsiHandshaker handshaker : new TsiHandshaker[] {clientHandshaker, serverHandshaker}) {

      throws GeneralSecurityException {
    assertThat(protectOut.size()).isEqualTo(1);
    receiver.destroy();
      ByteBuf unprotectBuf = ref.register((ByteBuf) unprotect);
/** Utility class that provides tests for implementations of {@link TsiHandshaker}. */
        new Consumer<ByteBuf>() {
  private static final String EXAMPLE_MESSAGE1 = "hello world";

  public static void pingPongTest(Handshakers handshakers, RegisterRef ref)
    sendMessage(serverProtector, clientProtector, EXAMPLE_MESSAGE2_LEN, EXAMPLE_MESSAGE2, ref);
  }
    clientProtector.destroy();
  }
    int frameSize =
  static int getDefaultTransportBufferSize() {
    }
      assertThat(ex).hasMessageThat().containsMatch(DECRYPTION_FAILURE_RE);

   * Performs a handshake between the client handshaker and server handshaker using a transport of
      throws GeneralSecurityException {
    TsiFrameProtector clientProtector =
    clientProtector.destroy();
    sendMessage(serverProtector, clientProtector, 1, EXAMPLE_MESSAGE2, ref);
    TsiFrameProtector sender = handshakers.getClient().createFrameProtector(alloc);
 *     http://www.apache.org/licenses/LICENSE-2.0

    ByteBuf protect = ref.register(protectOut.get(0));
    sender.protectFlush(
  }
   * length transportBufferSize.
        handshakers.getServer().createFrameProtector(frameProtectorOverhead + 5, alloc);
        alloc);
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
 * Unless required by applicable law or agreed to in writing, software
    sender.destroy();
        new Consumer<ByteBuf>() {
    while (clientHandshaker.isInProgress() || serverHandshaker.isInProgress()) {
    byte[] transportBufferBytes = new byte[transportBufferSize];
  }
import io.grpc.alts.internal.ByteBufTestUtils.RegisterRef;
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
    ByteBuf plaintextBuffer = Unpooled.wrappedBuffer(message.getBytes(UTF_8));
      fail("Exception expected");
            ((Buffer) transportBuffer).clear();
          // Process any bytes on the wire.
    return DEFAULT_TRANSPORT_BUFFER_SIZE;
        int size = Math.min(protect.readableBytes(), recvFragmentSize);
   */
      fail("Exception expected");


  }
    receiver.destroy();
      throws GeneralSecurityException {

      sender.unprotect(protect.slice(), unprotectOut, alloc);
          public void accept(ByteBuf buf) {
  public static void corruptedCounterTest(Handshakers handshakers, RegisterRef ref)
import java.util.Collections;
        buf = protect.readSlice(size);

    TsiFrameProtector receiver = handshakers.getServer().createFrameProtector(alloc);
          if (transportBuffer.hasRemaining()) {
    clientProtector.destroy();
      }
    TsiFrameProtector serverProtector =
    }
      throws GeneralSecurityException {
            protectOut.add(buf);
    }
    sendMessage(clientProtector, serverProtector, -1, EXAMPLE_MESSAGE1, ref);
    ByteBuf plaintextBuffer = Unpooled.wrappedBuffer(message.getBytes(UTF_8));
        handshakers.getClient().createFrameProtector(frameSize, alloc);
    } catch (AEADBadTagException ex) {
  public static void reflectedCiphertextTest(Handshakers handshakers, RegisterRef ref)
    try {
      int recvFragmentSize,

  public static void handshakeTest(Handshakers handshakers) throws GeneralSecurityException {
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
 * You may obtain a copy of the License at
    sender.destroy();
    ByteBuf plaintextRecvd = getDirectBuffer(message.getBytes(UTF_8).length, ref);
    final List<ByteBuf> protectOut = new ArrayList<>();

    receiver.destroy();
    sendMessage(clientProtector, serverProtector, EXAMPLE_MESSAGE1_LEN, EXAMPLE_MESSAGE1, ref);
        handshakers.getServer().createFrameProtector(frameProtectorOverhead + 5, alloc);
          // Put new bytes on the wire, if needed.
 * Licensed under the Apache License, Version 2.0 (the "License");
    serverHandshaker.extractPeer();
import static java.nio.charset.StandardCharsets.UTF_8;
    performHandshake(9, handshakers);
    }
            protectOut.add(buf);

}
    performHandshake(DEFAULT_TRANSPORT_BUFFER_SIZE, handshakers);
  }
  private static final int DEFAULT_TRANSPORT_BUFFER_SIZE = 2048;
    assertThat(protectOut.size()).isEqualTo(1);
  }
    clientHandshaker.extractPeer();
      throws GeneralSecurityException {
  /** Test reflected ciphertext. */
          public void accept(ByteBuf buf) {

    clientProtector.destroy();

    ref.register((ByteBuf) unprotectOut.get(0));
    TsiFrameProtector receiver = handshakers.getServer().createFrameProtector(alloc);
 * See the License for the specific language governing permissions and
      int frameProtectorOverhead, Handshakers handshakers, RegisterRef ref)
 *
      throws GeneralSecurityException {
/*

import io.netty.buffer.Unpooled;
  public static void pingPongExactFrameSizeTest(Handshakers handshakers, RegisterRef ref)
  public static void corruptedTagTest(Handshakers handshakers, RegisterRef ref)
    public TsiHandshaker getServer() {
    sender.destroy();

  private static final int EXAMPLE_MESSAGE1_LEN = EXAMPLE_MESSAGE1.getBytes(UTF_8).length;
    try {
          }

      TsiFrameProtector receiver,
      if (recvFragmentSize > 0) {

        },
    TsiFrameProtector sender = handshakers.getClient().createFrameProtector(alloc);


import java.nio.Buffer;
        handshakers.getClient().createFrameProtector(frameProtectorOverhead + 3, alloc);
import java.util.List;
  /** Ping pong test. */
    int tagIdx = protect.writerIndex() - 1;
  }
    }
    assertThat(plaintextRecvd).isEqualTo(Unpooled.wrappedBuffer(message.getBytes(UTF_8)));
  /** Sends a message between the sender and receiver. */
      this.client = client;
    int ciphertextIdx = protect.writerIndex() - FakeChannelCrypter.getTagBytes() - 2;
    TsiFrameProtector clientProtector = handshakers.getClient().createFrameProtector(alloc);
          }
      throws GeneralSecurityException {
        if (handshaker.isInProgress()) {
      ByteBuf buf = protect;



    sendMessage(clientProtector, serverProtector, EXAMPLE_MESSAGE1_LEN, EXAMPLE_MESSAGE1, ref);

    ByteBuf protect = ref.register(protectOut.get(0));

    String message = "hello world";
    TsiFrameProtector serverProtector = handshakers.getServer().createFrameProtector(alloc);
import static io.grpc.alts.internal.ByteBufTestUtils.getDirectBuffer;
  /** Ping pong test with small frame and small buffer. */
        new Consumer<ByteBuf>() {
