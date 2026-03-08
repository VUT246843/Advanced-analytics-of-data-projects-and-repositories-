        .thenReturn(MockAltsHandshakerResp.getErrorResponse());
                    .putHandshakeParameters(
    assertEquals(IN_BYTES_SIZE - BYTES_CONSUMED, inBytes.remaining());
  public void startClientHandshakeFailure() throws Exception {
import org.junit.runner.RunWith;
      assertThat(ex).hasMessageThat().contains(MockAltsHandshakerResp.getTestErrorDetails());
      assertThat(ex).hasMessageThat().contains(MockAltsHandshakerResp.getTestErrorDetails());
    HandshakerReq req =
    ByteBuffer outFrame = handshaker.next(inBytes);

import org.junit.Test;
    assertEquals(IN_BYTES_SIZE - BYTES_CONSUMED, inBytes.remaining());
    clientOptions =
    assertEquals(ByteString.copyFrom(outFrame), MockAltsHandshakerResp.getOutFrame());
      fail("Exception expected");
 *
    assertEquals(ByteString.copyFrom(outFrame), MockAltsHandshakerResp.getOutFrame());
    assertEquals(0, outFrame.remaining());

                      HandshakeProtocol.ALTS.getNumber(),
    } catch (GeneralSecurityException ex) {
import org.mockito.ArgumentMatchers;
    assertEquals(IN_BYTES_SIZE - BYTES_CONSUMED, inBytes.remaining());
  @Test
                    .setMaxFrameSize(AltsTsiFrameProtector.getMaxFrameSize())
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
  }
    assertEquals(ByteString.copyFrom(outFrame), MockAltsHandshakerResp.getOutFrame());
                        Identity.newBuilder().setServiceAccount(TEST_TARGET_SERVICE_ACCOUNT))
  private static final int BYTES_CONSUMED = 30;
            .setTargetName(TEST_TARGET_NAME)
        .thenReturn(MockAltsHandshakerResp.getFinishedResponse(BYTES_CONSUMED));
    verify(mockStub).send(req);
  @Test
  @Test
  @Test
            .build();
            .setClientStart(
  public void nextFailure() throws Exception {
    assertNull(handshaker.getResult());
  @Test
@RunWith(JUnit4.class)
    } catch (GeneralSecurityException ex) {
            .setMaxRpcVersion(
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
import io.grpc.internal.TestUtils.NoopChannelLogger;
    ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
    verify(mockStub).send(req);

            .setTargetServiceAccounts(ImmutableList.of(TEST_TARGET_SERVICE_ACCOUNT))
import java.security.GeneralSecurityException;
    try {
    assertNull(handshaker.getKey());


        new AltsClientOptions.Builder()
    }
import static org.junit.Assert.assertFalse;
    assertArrayEquals(handshaker.getKey(), MockAltsHandshakerResp.getTestKeyData());
                    .setTargetName(TEST_TARGET_NAME)
            .build();
  private static final String TEST_TARGET_SERVICE_ACCOUNT = "peer service account";
  private static final int PREFIX_POSITION = 20;
 *
        .thenReturn(MockAltsHandshakerResp.getErrorResponse());
import com.google.protobuf.ByteString;

                StartServerHandshakeReq.newBuilder()
import java.nio.Buffer;
import org.junit.runners.JUnit4;
  private static final String TEST_TARGET_NAME = "target name";
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
  private AltsHandshakerClient handshaker;
                RpcProtocolVersions.Version.newBuilder().setMajor(3).setMinor(4).build())


                    .addTargetIdentities(
 * Unless required by applicable law or agreed to in writing, software
        .thenReturn(MockAltsHandshakerResp.getOkResponse(0));
 * you may not use this file except in compliance with the License.
 * Copyright 2018 The gRPC Authors
  }
        .thenReturn(MockAltsHandshakerResp.getErrorResponse());
    ByteBuffer outFrame = handshaker.startServerHandshake(inBytes);
  @Test
  }
    assertEquals(IN_BYTES_SIZE - BYTES_CONSUMED, inBytes.remaining());
        HandshakerReq.newBuilder()
      fail("Exception expected");

package io.grpc.alts.internal;

                    .build())
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.mockito.Mockito.when;
        .thenReturn(MockAltsHandshakerResp.getOkResponse(0));
                      ServerHandshakeParameters.newBuilder()
  public void setRpcVersions() throws Exception {
    try {
    verify(mockStub).send(reqCaptor.capture());

  @Test

        .thenReturn(MockAltsHandshakerResp.getOkResponse(BYTES_CONSUMED));
  public void startServerHandshakeFailure() throws Exception {
import static com.google.common.truth.Truth.assertThat;

    assertNull(handshaker.getResult());
      handshaker.startServerHandshake(inBytes);
    ByteBuffer outFrame = handshaker.startClientHandshake();
    NoopChannelLogger channelLogger = new NoopChannelLogger();
import static org.junit.Assert.assertEquals;
import com.google.common.collect.ImmutableList;
  }
    ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
    assertNull(handshaker.getKey());
    assertFalse(handshaker.isFinished());
  @Before
      ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
    ByteBuffer outFrame = handshaker.startServerHandshake(inBytes);
    assertFalse(handshaker.isFinished());

    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
import java.nio.ByteBuffer;
        .thenReturn(MockAltsHandshakerResp.getOkResponse(BYTES_CONSUMED));
  public void setUp() {
    assertEquals(PREFIX_POSITION + BYTES_CONSUMED, inBytes.position());
    ByteBuffer outFrame = handshaker.next(inBytes);
    RpcProtocolVersions rpcVersions =
import static org.junit.Assert.fail;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");

  @Test
    assertFalse(handshaker.isFinished());

    ((Buffer) inBytes).position(PREFIX_POSITION);
  public void startClientHandshakeWithOptions() throws Exception {

 * limitations under the License.

      handshaker.startClientHandshake();
                    .addApplicationProtocols(AltsHandshakerClient.getApplicationProtocol())
/** Unit tests for {@link AltsHandshakerClient}. */
  private static final int IN_BYTES_SIZE = 100;
        HandshakerReq.newBuilder()
    } catch (GeneralSecurityException ex) {
  @Test
  }
            .setTargetServiceAccounts(ImmutableList.of(TEST_TARGET_SERVICE_ACCOUNT))
                          .build())
import static org.junit.Assert.assertNull;
  private AltsClientOptions clientOptions;
    assertEquals(ByteString.copyFrom(outFrame), MockAltsHandshakerResp.getOutFrame());


    handshaker.startClientHandshake();
public class AltsHandshakerClientTest {
    assertEquals(IN_BYTES_SIZE - BYTES_CONSUMED - PREFIX_POSITION, inBytes.remaining());



    assertTrue(handshaker.isFinished());
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
    assertEquals(0, outFrame.remaining());
        .thenReturn(MockAltsHandshakerResp.getOkResponse(BYTES_CONSUMED));
import static org.mockito.Mockito.mock;


  }
        new AltsClientOptions.Builder()
    ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
    }
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void nextFinished() throws Exception {
    ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);

            .setRpcProtocolVersions(rpcVersions)
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
    ByteBuffer outFrame = handshaker.next(inBytes);
    assertNull(handshaker.getResult());
            .build();
  public void startServerHandshakeEmptyOutFrame() throws Exception {
  private AltsHandshakerStub mockStub;
import org.junit.Before;
                    .setInBytes(ByteString.copyFrom(ByteBuffer.allocate(IN_BYTES_SIZE)))

    assertEquals(IN_BYTES_SIZE - BYTES_CONSUMED, inBytes.remaining());
}
        .thenReturn(MockAltsHandshakerResp.getEmptyOutFrameResponse(BYTES_CONSUMED));
                StartClientHandshakeReq.newBuilder()
                    .setHandshakeSecurityProtocol(HandshakeProtocol.ALTS)
            .setMinRpcVersion(

  }

  public void nextSuccess() throws Exception {
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
            .setServerStart(
    mockStub = mock(AltsHandshakerStub.class);
    handshaker = new AltsHandshakerClient(mockStub, clientOptions, channelLogger);

  }

    try {
  @Test
    assertNull(handshaker.getResult());
    assertNull(handshaker.getKey());
 * You may obtain a copy of the License at
    assertNull(handshaker.getKey());
  }

import static org.junit.Assert.assertArrayEquals;
    handshaker = new AltsHandshakerClient(mockStub, clientOptions, channelLogger);
        RpcProtocolVersions.newBuilder()

  }
  }
  public void startServerHandshakeSuccess() throws Exception {
    }
    ByteBuffer outFrame = handshaker.startServerHandshake(inBytes);
    ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
    ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
        .thenReturn(MockAltsHandshakerResp.getOkResponse(0));
import static org.mockito.Mockito.verify;

    assertNull(handshaker.getResult());
  @Test
  @Test

    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
            .build();
    ArgumentCaptor<HandshakerReq> reqCaptor = ArgumentCaptor.forClass(HandshakerReq.class);
  }
  public void nextEmptyOutFrame() throws Exception {

    ByteBuffer outFrame = handshaker.startClientHandshake();
    assertNull(handshaker.getResult());
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
                    .build())
                    .addApplicationProtocols(AltsHandshakerClient.getApplicationProtocol())
  public void startServerHandshakeWithPrefixBuffer() throws Exception {

    assertNull(handshaker.getKey());
      assertThat(ex).hasMessageThat().contains(MockAltsHandshakerResp.getTestErrorDetails());
            .setTargetName(TEST_TARGET_NAME)
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))
/*
    when(mockStub.send(ArgumentMatchers.<HandshakerReq>any()))

    assertEquals(ByteString.copyFrom(outFrame), MockAltsHandshakerResp.getOutFrame());

    assertNull(handshaker.getKey());
                    .addRecordProtocols(AltsHandshakerClient.getRecordProtocol())
    HandshakerReq req =

      fail("Exception expected");
            .build();
    NoopChannelLogger channelLogger = new NoopChannelLogger();
      ByteBuffer inBytes = ByteBuffer.allocate(IN_BYTES_SIZE);
    assertFalse(handshaker.isFinished());
                RpcProtocolVersions.Version.newBuilder().setMajor(5).setMinor(6).build())
    assertFalse(handshaker.isFinished());
    clientOptions =
  public void startClientHandshakeSuccess() throws Exception {
 */
                          .addRecordProtocols(AltsHandshakerClient.getRecordProtocol())
import static org.junit.Assert.assertTrue;
                    .setMaxFrameSize(AltsTsiFrameProtector.getMaxFrameSize())
    assertFalse(handshaker.isFinished());
        .thenReturn(MockAltsHandshakerResp.getEmptyOutFrameResponse(BYTES_CONSUMED));
import org.mockito.ArgumentCaptor;
    assertEquals(rpcVersions, reqCaptor.getValue().getClientStart().getRpcVersions());
    assertEquals(ByteString.copyFrom(outFrame), MockAltsHandshakerResp.getOutFrame());
      handshaker.next(inBytes);
