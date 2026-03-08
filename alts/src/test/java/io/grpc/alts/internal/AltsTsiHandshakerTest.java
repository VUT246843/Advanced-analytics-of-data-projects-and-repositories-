
import org.junit.runner.RunWith;
  }
import static org.mockito.Mockito.verify;
  }

    return builder.build();


    verify(mockServer, never()).next(ArgumentMatchers.<ByteBuffer>any());
  }
    assertEquals(
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
        serverPeer.getProperty(AltsTsiHandshaker.TSI_SERVICE_ACCOUNT_PEER_PROPERTY).getValue());
          .setMaxRpcVersion(


                  .setMajor(TEST_MAX_RPC_VERSION_MAJOR)
  }
  private static final String TEST_KEY_DATA = "super secret 123";
    verify(mockClient, never()).next(ArgumentMatchers.<ByteBuffer>any());
    when(mockServer.startServerHandshake(transportBuffer)).thenReturn(outputFrame);
  public void processBytesFromPeerStartServer() throws Exception {
    ByteBuffer outputFrame = ByteBuffer.allocate(OUT_FRAME_SIZE);
  private static final int OUT_FRAME_SIZE = 100;
  private static final String TEST_CLIENT_SERVICE_ACCOUNT = "client@developer.gserviceaccount.com";

    // Mock transport buffer all consumed by processBytesFromPeer and there is an output frame.
            .setKeyData(ByteString.copyFromUtf8(TEST_KEY_DATA))
import org.junit.Test;
    TsiPeer serverPeer = handshakerServer.extractPeer();

@RunWith(JUnit4.class)
    try {
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
      fail("Expected IllegalStateException");
    assertFalse(handshakerClient.processBytesFromPeer(transportBuffer));
 * limitations under the License.
  private static final String TEST_APPLICATION_PROTOCOL = "grpc";
  private AltsHandshakerClient mockServer;
      assertEquals("Handshake is not complete.", expected.getMessage());
import static org.mockito.Mockito.mock;
      assertEquals("Handshaker did not consume any bytes.", expected.getMessage());
  public void setUp() throws Exception {


    try {
    ByteBuffer outputFrame = ByteBuffer.allocate(OUT_FRAME_SIZE);

    AltsInternalContext serverContext = (AltsInternalContext) handshakerServer.extractPeerObject();
    assertEquals(TEST_CLIENT_SERVICE_ACCOUNT, serverContext.getPeerServiceAccount());
 * Licensed under the Apache License, Version 2.0 (the "License");
    } catch (IllegalStateException expected) {
      builder.setLocalIdentity(
    assertEquals(TEST_RPC_PROTOCOL_VERSIONS, clientContext.getPeerRpcVersions());
                  .setMinor(TEST_MAX_RPC_VERSION_MINOR)
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
    verify(mockClient, never()).startServerHandshake(ArgumentMatchers.<ByteBuffer>any());
    when(mockClient.startClientHandshake()).thenReturn(outputFrame);
    assertTrue(handshakerClient.processBytesFromPeer(transportBuffer));
    } catch (IllegalStateException expected) {

  public void processBytesFromPeerNoBytesConsumed() throws Exception {
    // Expect processBytesFromPeer return False, because more data are needed from the peer.
    ByteBuffer emptyOutputFrame = ByteBuffer.allocate(0);
  @Test
 * You may obtain a copy of the License at
    when(mockClient.startClientHandshake()).thenReturn(outputFrame);
  }
 * Copyright 2018 The gRPC Authors
    when(mockServer.startServerHandshake(transportBuffer)).thenReturn(emptyOutputFrame);
    handshakerClient = new AltsTsiHandshaker(true, mockClient, channelLogger);
    verify(mockClient, never()).startServerHandshake(ArgumentMatchers.<ByteBuffer>any());
    NoopChannelLogger channelLogger = new NoopChannelLogger();

            .setPeerRpcVersions(TEST_RPC_PROTOCOL_VERSIONS);
    when(mockServer.isFinished()).thenReturn(false);
          .setMinRpcVersion(
              RpcProtocolVersions.Version.newBuilder()
      builder.setPeerIdentity(
    assertEquals(TEST_RECORD_PROTOCOL, serverContext.getRecordProtocol());
 *
import org.junit.Before;
    ((Buffer) transportBuffer).position(transportBuffer.limit());
import org.mockito.ArgumentMatchers;
  @Test
import static org.junit.Assert.assertTrue;
    handshakerServer = new AltsTsiHandshaker(false, mockServer, channelLogger);
 *
              RpcProtocolVersions.Version.newBuilder()
    verify(mockClient, never()).startClientHandshake();

    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
      fail("Expected IllegalStateException");
    verify(mockServer, never()).next(ArgumentMatchers.<ByteBuffer>any());
    assertFalse(handshakerServer.processBytesFromPeer(transportBuffer));
}

    mockServer = mock(AltsHandshakerClient.class);
    ((Buffer) transportBuffer).position(transportBuffer.limit());
      handshakerClient.extractPeerObject();
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
  @Test

    when(mockClient.isFinished()).thenReturn(false);
    when(mockServer.isFinished()).thenReturn(false);
    ByteBuffer outputFrame = ByteBuffer.allocate(OUT_FRAME_SIZE);
  private static final int TEST_MIN_RPC_VERSION_MINOR = 1;
    when(mockClient.getResult()).thenReturn(getHandshakerResult(/* isClient = */ true));
        TEST_CLIENT_SERVICE_ACCOUNT,
    ByteBuffer outputFrame = ByteBuffer.allocate(OUT_FRAME_SIZE);
    when(mockClient.isFinished()).thenReturn(false);
import java.nio.Buffer;
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

            .setApplicationProtocol(TEST_APPLICATION_PROTOCOL)

    HandshakerResult.Builder builder =
    when(mockServer.getResult()).thenReturn(getHandshakerResult(/* isClient = */ false));
    } catch (IllegalStateException expected) {
 */
    when(mockServer.isFinished()).thenReturn(true);
      builder.setPeerIdentity(
    ((Buffer) transportBuffer).position(transportBuffer.limit());
    assertTrue(handshakerClient.processBytesFromPeer(transportBuffer));

    verify(mockServer, never()).startClientHandshake();
        .thenReturn(outputFrame);
import static org.mockito.Mockito.when;
    assertEquals(TEST_APPLICATION_PROTOCOL, clientContext.getApplicationProtocol());
  private static final String TEST_RECORD_PROTOCOL = "ALTSRP_GCM_AES128";
  public void extractClientPeerSuccess() throws Exception {
  private AltsHandshakerClient mockClient;
    when(mockServer.startServerHandshake(ArgumentMatchers.<ByteBuffer>any()))
    assertEquals(
    verify(mockServer, never()).startClientHandshake();
    verify(mockServer, never()).startClientHandshake();

  public void processBytesFromPeerFalseStart() throws Exception {
    when(mockClient.next(transportBuffer)).thenReturn(outputFrame);
import io.grpc.internal.TestUtils.NoopChannelLogger;
    when(mockServer.startServerHandshake(transportBuffer)).thenReturn(emptyOutputFrame);
      handshakerClient.extractPeer();
    ByteBuffer outputFrame = ByteBuffer.allocate(OUT_FRAME_SIZE);
          Identity.newBuilder().setServiceAccount(TEST_SERVER_SERVICE_ACCOUNT).build());
  public void processBytesFromPeerClientNextFinished() throws Exception {

                  .setMajor(TEST_MIN_RPC_VERSION_MAJOR)
    when(mockClient.isFinished()).thenReturn(false);
      fail("Expected IllegalStateException");
import com.google.protobuf.ByteString;
    if (isClient) {

import static org.junit.Assert.fail;
  public void processBytesFromPeerStartServerEmptyOutput() throws Exception {
  public void processBytesFromPeerStartServerFinished() throws Exception {
    assertEquals(TEST_APPLICATION_PROTOCOL, serverContext.getApplicationProtocol());
    assertEquals(TEST_CLIENT_SERVICE_ACCOUNT, clientContext.getLocalServiceAccount());
    mockClient = mock(AltsHandshakerClient.class);
    when(mockServer.isFinished()).thenReturn(false);
  }
  }
    }
import static org.junit.Assert.assertFalse;
    handshakerClient.getBytesToSendToPeer(transportBuffer);
  public void extractServerPeerSuccess() throws Exception {
  }
  @Test
                  .build())
  public void processBytesFromPeerClientNext() throws Exception {
    assertTrue(handshakerServer.processBytesFromPeer(transportBuffer));
    assertEquals(1, serverPeer.getProperties().size());
    when(mockClient.isFinished()).thenReturn(true);
  @Test
  @Before
import static org.mockito.Mockito.never;
  private AltsTsiHandshaker handshakerServer;
 * See the License for the specific language governing permissions and


import org.junit.runners.JUnit4;
    assertEquals(TEST_RECORD_PROTOCOL, clientContext.getRecordProtocol());
    ByteBuffer outputFrame = ByteBuffer.allocate(OUT_FRAME_SIZE);
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
    }
  public void extractPeerObjectFailure() throws Exception {

    // Mock transport buffer all consumed by processBytesFromPeer and output frame is empty.

  @Test
          .build();
  @Test
    when(mockClient.next(transportBuffer)).thenReturn(outputFrame);
    when(mockServer.isFinished()).thenReturn(true);
    verify(mockServer, never()).next(ArgumentMatchers.<ByteBuffer>any());
  private static final int TEST_MAX_RPC_VERSION_MINOR = 2;
    assertEquals(TEST_RPC_PROTOCOL_VERSIONS, serverContext.getPeerRpcVersions());
    }
  private static final String TEST_SERVER_SERVICE_ACCOUNT = "server@developer.gserviceaccount.com";
 *

                  .setMinor(TEST_MIN_RPC_VERSION_MINOR)
    handshakerServer.getBytesToSendToPeer(transportBuffer);
    handshakerServer.processBytesFromPeer(transportBuffer);
  private AltsTsiHandshaker handshakerClient;
  @Test
  }
 * Unless required by applicable law or agreed to in writing, software
          Identity.newBuilder().setServiceAccount(TEST_CLIENT_SERVICE_ACCOUNT).build());
  @Test
    TsiPeer clientPeer = handshakerClient.extractPeer();

        clientPeer.getProperty(AltsTsiHandshaker.TSI_SERVICE_ACCOUNT_PEER_PROPERTY).getValue());
  private static final RpcProtocolVersions TEST_RPC_PROTOCOL_VERSIONS =
    assertEquals(1, clientPeer.getProperties().size());
  }
import static org.junit.Assert.assertEquals;
 *     http://www.apache.org/licenses/LICENSE-2.0
    try {
      assertTrue(handshakerServer.processBytesFromPeer(transportBuffer));
    assertEquals(TEST_SERVER_SERVICE_ACCOUNT, clientContext.getPeerServiceAccount());
    verify(mockServer, never()).startClientHandshake();
    verify(mockClient, never()).startServerHandshake(ArgumentMatchers.<ByteBuffer>any());
    } else {
          Identity.newBuilder().setServiceAccount(TEST_SERVER_SERVICE_ACCOUNT).build());
    when(mockClient.startClientHandshake()).thenReturn(outputFrame);
package io.grpc.alts.internal;
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
        HandshakerResult.newBuilder()
  }
    // Mock handshake complete after processBytesFromPeer.
public class AltsTsiHandshakerTest {
    AltsInternalContext clientContext = (AltsInternalContext) handshakerClient.extractPeerObject();
          Identity.newBuilder().setServiceAccount(TEST_CLIENT_SERVICE_ACCOUNT).build());
  @Test
    assertTrue(handshakerServer.processBytesFromPeer(transportBuffer));
import java.nio.ByteBuffer;
      builder.setLocalIdentity(
    handshakerClient.getBytesToSendToPeer(transportBuffer);
    when(mockServer.startServerHandshake(transportBuffer)).thenReturn(outputFrame);
      assertEquals("Handshake is not complete.", expected.getMessage());

                  .build())
    ByteBuffer emptyOutputFrame = ByteBuffer.allocate(0);
  @Test
    assertEquals(TEST_SERVER_SERVICE_ACCOUNT, serverContext.getLocalServiceAccount());
  }
            .setRecordProtocol(TEST_RECORD_PROTOCOL)

    verify(mockServer, never()).next(ArgumentMatchers.<ByteBuffer>any());
  private HandshakerResult getHandshakerResult(boolean isClient) {
  public void extractPeerFailure() throws Exception {

    when(mockClient.isFinished()).thenReturn(true);

  }
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
    handshakerClient.getBytesToSendToPeer(transportBuffer);
/** Unit tests for {@link AltsTsiHandshaker}. */
      RpcProtocolVersions.newBuilder()
  private static final int TEST_MIN_RPC_VERSION_MAJOR = 2;
    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
  private static final int TEST_MAX_RPC_VERSION_MAJOR = 3;

    ByteBuffer transportBuffer = ByteBuffer.allocate(TRANSPORT_BUFFER_SIZE);
        TEST_SERVER_SERVICE_ACCOUNT,
    }
  private static final int TRANSPORT_BUFFER_SIZE = 200;
