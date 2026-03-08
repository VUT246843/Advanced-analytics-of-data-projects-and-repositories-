import com.google.protobuf.ByteString;
   * protocol, thus we need to truncate to the right size.
    // If we have a HandshakeResult, we are done.
   * Starts a client handshake. A GeneralSecurityException is thrown if the handshaker service is
    return resp.getOutFrames().asReadOnlyByteBuffer();
  public boolean isFinished() {
  AltsHandshakerClient(
  public ByteBuffer next(ByteBuffer inBytes) throws GeneralSecurityException {
    try {

   */
  }

    return status;
    StartServerHandshakeReq.Builder startServerReq =
  }
    // If we have an error status, we are done.
import io.grpc.alts.internal.HandshakerServiceGrpc.HandshakerServiceStub;
    if (status.getCode() != Status.Code.OK.value()) {
      throw new GeneralSecurityException(e);
  }
      return true;
  private void setStartClientFields(HandshakerReq.Builder req) {
  /** Returns the result data of the handshake, if the handshake is completed. */
import java.io.IOException;
    }
    try {
    result.getKeyData().substring(0, KEY_LENGTH).copyTo(key, 0);
    if (handshakerOptions.getRpcProtocolVersions() != null) {
    return RECORD_PROTOCOL;
      resp = handshakerStub.send(req.build());
   * @return the frame to give to the peer.
  private final AltsHandshakerStub handshakerStub;
   * Parses a handshake response, setting the status, result, and closing the handshaker, as needed.
import java.nio.ByteBuffer;
    HandshakerResp resp;
      logger.log(ChannelLogLevel.DEBUG, "Send ALTS handshake request to upstream");
  private boolean closed = false;
  public void close() {
  /** Closes the connection. */
      return true;

    handshakerOptions = options;
  }
  private static final int KEY_LENGTH = AltsChannelCrypter.getKeyLength();
      throw new GeneralSecurityException(e);
  /** Sets the start server fields for the passed handshake request. */
    }
    if (result.getKeyData().size() < KEY_LENGTH) {
   * @return the frame to give to the peer.
    return false;
  }
 * Unless required by applicable law or agreed to in writing, software
    } catch (IOException | InterruptedException e) {
      AltsClientOptions clientOptions = (AltsClientOptions) handshakerOptions;

  public HandshakerStatus getStatus() {
            .addRecordProtocols(RECORD_PROTOCOL);
   * interrupted or fails. Note that isFinished() must be false before this function is called.
    if (handshakerOptions.getRpcProtocolVersions() != null) {
  }
    ((Buffer) inBytes).position(inBytes.position() + resp.getBytesConsumed());
    StartClientHandshakeReq.Builder startClientReq =
 * See the License for the specific language governing permissions and

    return resp.getOutFrames().asReadOnlyByteBuffer();
  }
  /**
    return key;
import io.grpc.ChannelLogger;
import com.google.common.annotations.VisibleForTesting;
    }
      resp = handshakerStub.send(req.build());
   * data returned from the handshake may be more than the key length required for the record
  @VisibleForTesting
      }
  public byte[] getKey() {
  AltsHandshakerClient(
    startClientReq.setMaxFrameSize(AltsTsiFrameProtector.getMaxFrameSize());
  /**

   */
    if (result != null) {
      close();
        StartClientHandshakeReq.newBuilder()
    Preconditions.checkState(!isFinished(), "Handshake has already finished.");
  }
    this.handshakerStub = handshakerStub;

  }

  private final ChannelLogger logger;
    Preconditions.checkState(!isFinished(), "Handshake has already finished.");
    }

            .addApplicationProtocols(APPLICATION_PROTOCOL)
    setStartServerFields(req, inBytes);

   * service is interrupted or fails. Note that isFinished() must be false before this function is
   * Returns the resulting key of the handshake, if the handshake is completed. Note that the key
  }


    }
    }
   * @throws GeneralSecurityException or IllegalStateException
  /**
  public ByteBuffer startClientHandshake() throws GeneralSecurityException {
      startClientReq.setRpcVersions(handshakerOptions.getRpcProtocolVersions());
class AltsHandshakerClient {
      return null;
    Preconditions.checkState(!isFinished(), "Handshake has already finished.");
  private void handleResponse(HandshakerResp resp) throws GeneralSecurityException {
 *
      close();
        startClientReq.setTargetName(clientOptions.getTargetName());
    HandshakerReq.Builder req = HandshakerReq.newBuilder();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.logger = logger;
  /** Returns true if the handshake is complete. */
  static String getRecordProtocol() {
      for (String serviceAccount : clientOptions.getTargetServiceAccounts()) {
  public HandshakerResult getResult() {
  private HandshakerStatus status;
    }
package io.grpc.alts.internal;
   *
  }
    if (closed) {
      resp = handshakerStub.send(req.build());
    }
      AltsHandshakerStub handshakerStub, AltsHandshakerOptions options, ChannelLogger logger) {
  /** Returns the handshake status. */
      }
    try {
    startServerReq.setMaxFrameSize(AltsTsiFrameProtector.getMaxFrameSize());
  private static final String RECORD_PROTOCOL = "ALTSRP_GCM_AES128_REKEY";
      throw new GeneralSecurityException(error);
      logger.log(ChannelLogLevel.DEBUG, error);
  private static final String APPLICATION_PROTOCOL = "grpc";
    return result;
  /** Starts a new handshake interacting with the handshaker service. */
    handleResponse(resp);
    if (resp.hasResult()) {

    req.setClientStart(startClientReq);
    }
    }
    // Sets the default values.
   * @param inBytes the bytes received from the peer.
 * Copyright 2018 The gRPC Authors
  /**

        StartServerHandshakeReq.newBuilder()
        HandshakerReq.newBuilder()
 */
  private HandshakerResult result;
      logger.log(ChannelLogLevel.DEBUG, "Send ALTS handshake request to upstream");
import java.security.GeneralSecurityException;
 * You may obtain a copy of the License at
   * called.
   * @param inBytes the bytes received from the peer.
    req.setServerStart(startServerReq);
      logger.log(ChannelLogLevel.DEBUG, "Receive ALTS handshake response from upstream");

    return resp.getOutFrames().asReadOnlyByteBuffer();
    handleResponse(resp);
    } catch (IOException | InterruptedException e) {
   * Starts a server handshake. A GeneralSecurityException is thrown if the handshaker service is
      throw new IllegalStateException("Could not get enough key data from the handshake.");
  private final AltsHandshakerOptions handshakerOptions;
  /**
import com.google.common.base.Strings;
    // Sets handshaker options.
 * limitations under the License.
   */
  }
   * @throws GeneralSecurityException or IllegalStateException
    HandshakerReq.Builder req = HandshakerReq.newBuilder();
    closed = true;
   * Processes the next bytes in a handshake. A GeneralSecurityException is thrown if the handshaker
      return;
    handshakerStub = new AltsHandshakerStub(stub);
/** An API for conducting handshakes via ALTS handshaker service. */

  }
    return APPLICATION_PROTOCOL;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * @throws GeneralSecurityException or IllegalStateException
    if (handshakerOptions instanceof AltsClientOptions) {
            .putHandshakeParameters(HandshakeProtocol.ALTS.getNumber(), serverParameters)
      String error = "Handshaker service error: " + status.getDetails();
   */
                    .setInBytes(ByteString.copyFrom(inBytes.duplicate()))
        startClientReq.addTargetIdentitiesBuilder().setServiceAccount(serviceAccount);
    }
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
      result = resp.getResult();
      HandshakerServiceStub stub, AltsHandshakerOptions options, ChannelLogger logger) {
    ((Buffer) inBytes).position(inBytes.position() + resp.getBytesConsumed());
   *
    this.logger = logger;

            .setNext(
                NextHandshakeMessageReq.newBuilder()
      startServerReq.setRpcVersions(handshakerOptions.getRpcProtocolVersions());
      logger.log(ChannelLogLevel.DEBUG, "Receive ALTS handshake response from upstream");
  /** Sets the start client fields for the passed handshake request. */
 * you may not use this file except in compliance with the License.
    HandshakerReq.Builder req =
 *
            .setHandshakeSecurityProtocol(HandshakeProtocol.ALTS)
    HandshakerResp resp;

  private void setStartServerFields(HandshakerReq.Builder req, ByteBuffer inBytes) {
  public ByteBuffer startServerHandshake(ByteBuffer inBytes) throws GeneralSecurityException {
    HandshakerResp resp;
  static String getApplicationProtocol() {
import io.grpc.Status;
    if (result == null) {
   * interrupted or fails. Note that isFinished() must be false before this function is called.
/*
      if (!Strings.isNullOrEmpty(clientOptions.getTargetName())) {
    handleResponse(resp);
                    .build());
}

    if (status != null && status.getCode() != Status.Code.OK.value()) {
    }
    byte[] key = new byte[KEY_LENGTH];
 *
            .setInBytes(ByteString.copyFrom(inBytes.duplicate()));
    }
import io.grpc.ChannelLogger.ChannelLogLevel;
    } catch (IOException | InterruptedException e) {
    handshakerStub.close();
    handshakerOptions = options;
   */
    ServerHandshakeParameters serverParameters =
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
      throw new GeneralSecurityException(e);
    status = resp.getStatus();
import java.nio.Buffer;

            .addApplicationProtocols(APPLICATION_PROTOCOL)
  }
   * @return the frame to give to the peer.
    setStartClientFields(req);
        ServerHandshakeParameters.newBuilder().addRecordProtocols(RECORD_PROTOCOL).build();
import com.google.common.base.Preconditions;
