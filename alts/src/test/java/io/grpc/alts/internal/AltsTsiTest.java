  private Handshakers newHandshakers() {
  private final List<ReferenceCounted> references = new ArrayList<>();
  @Test
    public void close() {}
    assertEquals(1, clientPeer.getProperties().size());
  }
  }
            recordProtocols = req.getClientStart().getRecordProtocolsList();

  public void corruptedCounter() throws GeneralSecurityException {
 */

    MockAltsHandshakerStub serverStub = new MockAltsHandshakerStub();

  }
import org.junit.Before;
  }

  @Test
 * See the License for the specific language governing permissions and
  }
  private AltsHandshakerClient client;
    for (ReferenceCounted reference : references) {
import io.netty.buffer.ByteBuf;

        @Override
  @Test
  }
        started = true;
                    .getRecordProtocolsList();
import io.netty.util.ResourceLeakDetector;
      new RegisterRef() {
  public void pingPongSmallBuffer() throws GeneralSecurityException {
            break;
      }
import static org.junit.Assert.assertEquals;
    return new Handshakers(clientHandshaker, serverHandshaker);
}

  public void handshake() throws GeneralSecurityException {
        if (req.getReqOneofCase().getNumber() != 3) {
    public HandshakerResp send(HandshakerReq req) {
  private AltsHandshakerClient server;
 * Unless required by applicable law or agreed to in writing, software
        serverPeer.getProperty("service_account").getValue());
            return MockAltsHandshakerResp.getErrorResponse();
  }
  }
      } else {
      reference.release();
    TsiTest.corruptedCiphertextTest(newHandshakers(), ref);
          case 1:
          case 2:
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
  }


    TsiTest.pingPongTest(newHandshakers(), ref);
    ResourceLeakDetector.setLevel(Level.PARANOID);
    AltsHandshakerOptions handshakerOptions = new AltsHandshakerOptions(null);
          return buf;
    @Override
    TsiTest.corruptedCounterTest(newHandshakers(), ref);
        }
        int bytesConsumed = 0;
          }
    NoopChannelLogger channelLogger = new NoopChannelLogger();
import com.google.common.testing.GcFinalization;
  @Test
                    .get(HandshakeProtocol.ALTS.getNumber())
  public void corruptedTag() throws GeneralSecurityException {

    TsiTest.pingPongSmallFrameTest(OVERHEAD, newHandshakers(), ref);
import io.grpc.alts.internal.ByteBufTestUtils.RegisterRef;
    Handshakers handshakers = newHandshakers();
  }
    TsiHandshaker serverHandshaker = new AltsTsiHandshaker(false, server, channelLogger);
    MockAltsHandshakerStub clientStub = new MockAltsHandshakerStub();
  }
    TsiHandshaker clientHandshaker = new AltsTsiHandshaker(true, client, channelLogger);

import io.grpc.internal.TestUtils.NoopChannelLogger;
  }
  public void pingPongSmallFrameSmallBuffer() throws GeneralSecurityException {
import io.grpc.alts.internal.TsiTest.Handshakers;
    TsiTest.pingPongExactFrameSizeTest(newHandshakers(), ref);
import org.junit.Test;
package io.grpc.alts.internal;
    @Override
        return MockAltsHandshakerResp.getFinishedResponse(req.getNext().getInBytes().size());
    // Use MockAltsHandshakerStub for all the tests.
    TsiTest.performHandshake(TsiTest.getDefaultTransportBufferSize(), handshakers);
import org.junit.runners.JUnit4;
  @Test
import io.netty.util.ReferenceCounted;
    TsiTest.reflectedCiphertextTest(newHandshakers(), ref);
  @Test
/** Unit tests for {@link AltsTsiHandshaker}. */
        clientPeer.getProperty("service_account").getValue());
 * limitations under the License.
  private static class MockAltsHandshakerStub extends AltsHandshakerStub {
 * You may obtain a copy of the License at
  public void tearDown() {
    references.clear();
  @Test
                req.getServerStart()
/*
    server = new AltsHandshakerClient(serverStub, handshakerOptions, channelLogger);


    TsiTest.pingPongSmallBufferTest(newHandshakers(), ref);
          return MockAltsHandshakerResp.getErrorResponse();
    assertEquals(

            references.add(buf);
  @Test
 *

    assertEquals(1, serverPeer.getProperties().size());

  }
  private static final int OVERHEAD =
 *
  public void corruptedCiphertext() throws GeneralSecurityException {
        return MockAltsHandshakerResp.getOkResponse(bytesConsumed);
public class AltsTsiTest {
        // Expect handshake next message.
      };
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(
    private boolean started = false;
  @Before
import java.security.GeneralSecurityException;

 *
import java.util.List;
 *     http://www.apache.org/licenses/LICENSE-2.0

        }
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void reflectedCiphertext() throws GeneralSecurityException {
 * distributed under the License is distributed on an "AS IS" BASIS,

  public void pingPong() throws GeneralSecurityException {
    client = new AltsHandshakerClient(clientStub, handshakerOptions, channelLogger);
      if (started) {
    TsiPeer serverPeer = handshakers.getServer().extractPeer();
  @Test
        switch (req.getReqOneofCase().getNumber()) {
  @Test
import io.netty.util.ResourceLeakDetector.Level;
    NoopChannelLogger channelLogger = new NoopChannelLogger();
    TsiTest.corruptedTagTest(newHandshakers(), ref);
    TsiTest.handshakeTest(newHandshakers());
  }
        MockAltsHandshakerResp.getTestPeerAccount(),
            recordProtocols =

          if (buf != null) {
  private final RegisterRef ref =
@RunWith(JUnit4.class)
        if (recordProtocols.isEmpty()) {
    GcFinalization.awaitFullGc();
 * Copyright 2018 The gRPC Authors
  @After
          return MockAltsHandshakerResp.getErrorResponse();
    }
            break;
    }
    TsiTest.handshakeSmallBufferTest(newHandshakers());
                    .getHandshakeParametersMap()
  public void pingPongSmallFrame() throws GeneralSecurityException {
      FakeChannelCrypter.getTagBytes() + AltsTsiFrameProtector.getHeaderBytes();
    TsiPeer clientPeer = handshakers.getClient().extractPeer();
  public void verifyHandshakePeer() throws Exception {
        }

          default:
        MockAltsHandshakerResp.getTestPeerAccount(),
  @Test
  public void pingPongExactFrameSize() throws GeneralSecurityException {
  }
  }

        public ByteBuf register(ByteBuf buf) {
  public void setUp() throws Exception {
    TsiTest.pingPongSmallFrameSmallBufferTest(OVERHEAD, newHandshakers(), ref);
        }


  public void handshakeSmallBuffer() throws GeneralSecurityException {
import java.util.ArrayList;
            bytesConsumed = req.getServerStart().getInBytes().size();
import org.junit.After;
        List<String> recordProtocols;
    // Increase our chances to detect ByteBuf leaks.
  @Test
