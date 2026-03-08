        }

  public void handshakeShouldSucceed() throws GeneralSecurityException {

      fail("Exception expected");
import java.lang.reflect.Method;
import static org.junit.Assert.fail;
  public void handshakerMethodsMatch() {
        serverHandshaker,
  }
    R apply(T t);

        return;
   * methods are otherwise the same.
    }
      ByteBuf clientData = ref(alloc.buffer(1));


    for (ReferenceCounted reference : references) {

    } catch (IllegalStateException ex) {
  public void extractPeer_failsBeforeHandshake() throws GeneralSecurityException {
    if (buf != null) {
    doHandshake();
      }
      new NettyTsiHandshaker(null);
      actualMethods.add(m.getName());
  @Test
    } catch (IllegalStateException ex) {

  public void extractPeer_notNull() throws GeneralSecurityException {
    try {
  }
  }
      clientHandshaker.getBytesToSendToPeer(clientData);
    assertTrue(serverHandshaker.isInProgress());
      references.add(buf);

    } catch (NullPointerException ex) {

   * NettyTsiHandshaker just converts {@link ByteBuffer} to {@link ByteBuf}, so check that the other
      if (!(clientHandshaker.isInProgress() || serverHandshaker.isInProgress())) {

  private void doHandshake() throws GeneralSecurityException {

  /** A mirror of java.util.function.Function without the Java 8 dependency. */
    doHandshake();
    doHandshake(

      clientHandshaker.getBytesToSendToPeer(clientData);
import io.netty.util.ReferenceCounted;
import io.netty.buffer.ByteBuf;
public class NettyTsiHandshakerTest {
    assertNotNull(serverHandshaker.extractPeerObject());
      new NettyTsiHandshaker(FakeTsiHandshaker.newFakeHandshakerServer());
          }

 *
      // Do nothing.
          return;


import org.junit.After;
/*
  }
  @Test

  @Test
        clientHandshaker.processBytesFromPeer(serverData);
import static org.junit.Assert.assertFalse;
  public void failsOnNullHandshaker() {
    assertFalse(serverHandshaker.isInProgress());
  @Test
    try {

    }
    assertFalse(clientHandshaker.isInProgress());
    }
        });
      clientHandshaker.extractPeer();
      expectedMethods.add(m.getName());
  static void doHandshake(
    for (int i = 0; i < 1024; i++) {
  /**
 * See the License for the specific language governing permissions and
  private final NettyTsiHandshaker clientHandshaker =
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void extractPeerObject_failsBeforeHandshake() throws GeneralSecurityException {
    assertNotNull(clientHandshaker.extractPeerObject());
      ByteBufAllocator alloc,
import io.netty.buffer.ByteBufAllocator;
      }
import java.nio.ByteBuffer;
      ByteBuf clientData = ref.apply(alloc.buffer());
      new NettyTsiHandshaker(FakeTsiHandshaker.newFakeHandshakerClient());
      // Do nothing.
      serverHandshaker.getBytesToSendToPeer(serverData);
   */

package io.grpc.alts.internal;
      }
  @Test
          public ByteBuf apply(ByteBuf buf) {
        serverHandshaker.processBytesFromPeer(clientData);

    }
    for (Method m : TsiHandshaker.class.getDeclaredMethods()) {
    try {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@RunWith(JUnit4.class)
      reference.release(reference.refCnt());
    doHandshake();
      }
    fail("Failed to process the handshake frame.");
            return ref(buf);
    }
 *
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
import static com.google.common.truth.Truth.assertThat;
  private ByteBuf ref(ByteBuf buf) {
      fail("Exception expected");
      NettyTsiHandshaker clientHandshaker,
  private final UnpooledByteBufAllocator alloc = UnpooledByteBufAllocator.DEFAULT;
    assertTrue(clientHandshaker.isInProgress());
        if (serverHandshaker.processBytesFromPeer(clientData)) {
  }
      if (clientData.isReadable()) {
      fail("Exception expected");
  }
import org.junit.runners.JUnit4;

    List<String> expectedMethods = new ArrayList<>();
  }
      throws GeneralSecurityException {
  private final NettyTsiHandshaker serverHandshaker =
  }
  private final List<ReferenceCounted> references = new ArrayList<>();
        alloc,
      NettyTsiHandshaker serverHandshaker,
    for (Method m : NettyTsiHandshaker.class.getDeclaredMethods()) {
      clientHandshaker.extractPeerObject();
import org.junit.Test;
  }
    assertNotNull(clientHandshaker.extractPeer());

          @Override
 * You may obtain a copy of the License at
  @Test
  @Test
import org.junit.runner.RunWith;
      // Do nothing.
  @Test
  }
    }
  @Test
        new Function<ByteBuf, ByteBuf>() {
 * Copyright 2018 The gRPC Authors
    }
    doHandshake();
  private interface Function<T, R> {
    assertThat(actualMethods).containsAtLeastElementsIn(expectedMethods);
          // Done.
    // Get the server response handshake frames.
    return buf;
import io.netty.buffer.UnpooledByteBufAllocator;
  public void processPeerHandshakeShouldAcceptPartialFrames() throws GeneralSecurityException {
  public void isInProgress() throws GeneralSecurityException {


  }

    for (int i = 0; i < 10; i++) {
  public void extractPeerObject_notNull() throws GeneralSecurityException {
import java.security.GeneralSecurityException;
  public void teardown() {
    assertNotNull(serverHandshaker.extractPeer());
        clientHandshaker,
      if (serverData.isReadable()) {
      Function<ByteBuf, ByteBuf> ref)
 * limitations under the License.
      if (clientData.isReadable()) {

      ByteBuf serverData = ref.apply(alloc.buffer());

    }
    }
    throw new AssertionError("Failed to complete the handshake.");
import static org.junit.Assert.assertNotNull;

}
 */
  }
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
  @After
 * Unless required by applicable law or agreed to in writing, software
import java.util.ArrayList;
    List<String> actualMethods = new ArrayList<>();
import static org.junit.Assert.assertTrue;
import java.util.List;
