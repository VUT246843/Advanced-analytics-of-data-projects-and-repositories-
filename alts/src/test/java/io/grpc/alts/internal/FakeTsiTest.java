      ((Buffer) transportBuffer).clear();
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
          new String(transportBufferBytes, 4, transportBuffer.remaining(), UTF_8).trim());
  public void handshake() throws GeneralSecurityException {
          FakeTsiHandshaker.State.CLIENT_FINISHED.toString().trim(),
  public void corruptedCounter() throws GeneralSecurityException {
          }
    TsiTest.pingPongTest(newHandshakers(), ref);

          new String(transportBufferBytes, 4, transportBuffer.remaining(), UTF_8).trim());
      assertFalse(transportBuffer.hasRemaining());
    GcFinalization.awaitFullGc();
      serverHandshaker.processBytesFromPeer(transportBuffer);
import org.junit.runner.RunWith;
    TsiTest.pingPongExactFrameSizeTest(newHandshakers(), ref);
  public void corruptedTag() throws GeneralSecurityException {
          new String(transportBufferBytes, 4, transportBuffer.remaining(), UTF_8).trim());
        }


  }
  }
import static org.junit.Assert.assertFalse;
import io.grpc.alts.internal.ByteBufTestUtils.RegisterRef;
      clientHandshaker.processBytesFromPeer(transportBuffer);
  @Test

      reference.release();
      clientHandshaker.getBytesToSendToPeer(transportBuffer);
      assertEquals(
    try {
  @Test

 *

  public void reflectedCiphertext() throws GeneralSecurityException {

      assertFalse(transportBuffer.hasRemaining());
  public void corruptedCiphertext() throws GeneralSecurityException {
      assertFalse(transportBuffer.hasRemaining());
  @Test
        public ByteBuf register(ByteBuf buf) {
        @Override
    }
      clientHandshaker.getBytesToSendToPeer(transportBuffer);

      byte[] transportBufferBytes = new byte[TsiTest.getDefaultTransportBufferSize()];
      ((Buffer) transportBuffer).flip();
      assertEquals(
  private final RegisterRef ref =
  public void handshakeSmallBuffer() throws GeneralSecurityException {
import java.nio.ByteBuffer;
      clientHandshaker.processBytesFromPeer(transportBuffer);

      serverHandshaker.getBytesToSendToPeer(transportBuffer);
    TsiTest.reflectedCiphertextTest(newHandshakers(), ref);
import io.netty.buffer.ByteBuf;

      assertFalse(transportBuffer.hasRemaining());
import static org.junit.Assert.assertEquals;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      serverHandshaker.getBytesToSendToPeer(transportBuffer);
      ((Buffer) transportBuffer).clear();
  @Test
  public void setUp() {

      assertFalse(transportBuffer.hasRemaining());
          new String(transportBufferBytes, 4, transportBuffer.remaining(), UTF_8).trim());
  }
  public void pingPongSmallBuffer() throws GeneralSecurityException {
    TsiTest.handshakeSmallBufferTest(newHandshakers());
    TsiTest.corruptedTagTest(newHandshakers(), ref);
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    TsiHandshaker clientHandshaker = FakeTsiHandshaker.newFakeHandshakerClient();
import io.grpc.alts.internal.TsiTest.Handshakers;
    // Increase our chances to detect ByteBuf leaks.
 * you may not use this file except in compliance with the License.
  public void handshakeStateOrderTest() {
      // client shouldn't offer any more bytes
      ((Buffer) transportBuffer).flip();
  @Test
      ((Buffer) transportBuffer).flip();
  @Test

  @Before
          FakeTsiHandshaker.State.SERVER_FINISHED.toString().trim(),
    return new Handshakers(clientHandshaker, serverHandshaker);
  @Test
@RunWith(JUnit4.class)
      ((Buffer) transportBuffer).clear();
import com.google.common.testing.GcFinalization;
      new RegisterRef() {
  }
    TsiTest.corruptedCiphertextTest(newHandshakers(), ref);
  @Test
    TsiTest.pingPongSmallBufferTest(newHandshakers(), ref);
      ((Buffer) transportBuffer).flip();
      assertEquals(
 */
 * Copyright 2018 The gRPC Authors
  }
}
    TsiTest.pingPongSmallFrameSmallBufferTest(OVERHEAD, newHandshakers(), ref);
      FakeChannelCrypter.getTagBytes() + AltsTsiFrameProtector.getHeaderBytes();
    }
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
      assertEquals(
      ((Buffer) transportBuffer).clear();
  public void pingPong() throws GeneralSecurityException {
      clientHandshaker.getBytesToSendToPeer(transportBuffer);
  }
      ((Buffer) transportBuffer).clear();
      // client shouldn't offer any more bytes
  }
/** Unit tests for {@link TsiHandshaker}. */

  @Test
          if (buf != null) {
  }
          FakeTsiHandshaker.State.CLIENT_INIT.toString().trim(),
          return buf;

      ((Buffer) transportBuffer).flip();
 * Unless required by applicable law or agreed to in writing, software
      };



    TsiHandshaker serverHandshaker = FakeTsiHandshaker.newFakeHandshakerServer();
import java.util.List;
 * See the License for the specific language governing permissions and
import org.junit.Test;
 * limitations under the License.

  public void pingPongSmallFrame() throws GeneralSecurityException {
  }
  }

  }
      // server shouldn't offer any more bytes
import java.nio.Buffer;
    ResourceLeakDetector.setLevel(Level.PARANOID);

          FakeTsiHandshaker.State.SERVER_INIT.toString().trim(),
  }
      ((Buffer) transportBuffer).clear();
    } catch (GeneralSecurityException e) {

      clientHandshaker.getBytesToSendToPeer(transportBuffer);
    TsiTest.pingPongSmallFrameTest(OVERHEAD, newHandshakers(), ref);
      ((Buffer) transportBuffer).flip();
  @Test
      Handshakers handshakers = newHandshakers();

      ((Buffer) transportBuffer).flip();
      TsiHandshaker serverHandshaker = handshakers.getServer();
    TsiTest.handshakeTest(newHandshakers());
  public void tearDown() {

 * You may obtain a copy of the License at
public class FakeTsiTest {

    TsiTest.corruptedCounterTest(newHandshakers(), ref);
    for (ReferenceCounted reference : references) {
  private static Handshakers newHandshakers() {
      throw new AssertionError(e);
      serverHandshaker.getBytesToSendToPeer(transportBuffer);
      assertFalse(transportBuffer.hasRemaining());
  }
      ByteBuffer transportBuffer = ByteBuffer.wrap(transportBufferBytes);
import java.util.ArrayList;
      assertFalse(transportBuffer.hasRemaining());

package io.grpc.alts.internal;


 *

  public void pingPongSmallFrameSmallBuffer() throws GeneralSecurityException {

      ((Buffer) transportBuffer).limit(0); // Start off with an empty buffer
      ((Buffer) transportBuffer).clear();
import org.junit.runners.JUnit4;

      // server shouldn't offer any more bytes
import java.security.GeneralSecurityException;
      serverHandshaker.processBytesFromPeer(transportBuffer);
 *

import org.junit.After;
      TsiHandshaker clientHandshaker = handshakers.getClient();
import io.netty.util.ResourceLeakDetector.Level;
      serverHandshaker.getBytesToSendToPeer(transportBuffer);
  public void pingPongExactFrameSize() throws GeneralSecurityException {
      ((Buffer) transportBuffer).flip();
  @After
      ((Buffer) transportBuffer).clear();
      assertFalse(transportBuffer.hasRemaining());
  private static final int OVERHEAD =

import io.netty.util.ResourceLeakDetector;
  }
import io.netty.util.ReferenceCounted;

    references.clear();
            references.add(buf);
import static java.nio.charset.StandardCharsets.UTF_8;
  private final List<ReferenceCounted> references = new ArrayList<>();
  @Test
import org.junit.Before;
