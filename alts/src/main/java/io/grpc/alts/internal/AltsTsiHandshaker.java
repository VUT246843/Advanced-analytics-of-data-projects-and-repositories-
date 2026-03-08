  public void close() {
    }
   * Process the bytes received from the peer.
  }
  /**
   *
    // is gRPC Go or peer uses an old binary).
   * @return true, if the handshake is still in progress, false otherwise.
  }
  @Override
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
    byte[] key = handshaker.getKey();
    }
import java.util.List;
  private final boolean isClient;
   *
import java.util.ArrayList;
   */
    // bytes.
   * @return the extracted peer.
    List<TsiPeer.Property<?>> peerProperties = new ArrayList<>();


    logger.log(ChannelLogLevel.INFO, "Maximum frame size value is {0}.", maxFrameSize);
   * Returns true if and only if the handshake is still in progress.
  /**
  public static TsiHandshaker newClient(
      outputFrameAlias = outputFrame.duplicate();
  /**
/**
    this.logger = logger;
  private final ChannelLogger logger;
   */
    checkState(bytes.remaining() < remaining, "Handshaker did not consume any bytes.");
      boolean isClient,
 * You may obtain a copy of the License at
    }
    }
 */
import static com.google.common.base.Preconditions.checkState;
        // The server needs bytes to process before it can start the handshake.
import io.grpc.ChannelLogger;
   * @param maxFrameSize the requested max frame size, the callee is free to ignore.
    this.isClient = isClient;
 *
    this.isClient = isClient;
  }
import java.nio.Buffer;
 */
    return !handshaker.isFinished() || outputFrame.hasRemaining();
   */
    handshaker.close();
    if (outputFrame == null) { // A null outputFrame indicates we haven't started the handshake.
      AltsHandshakerOptions options,
        new TsiPeer.StringProperty(
 * Licensed under the Apache License, Version 2.0 (the "License");
    // There are still remaining bytes. Thus we need to continue processing the bytes.
    // If we're the client and we haven't given an output frame, we shouldn't be processing any
    if (outputFrame != null && outputFrame.hasRemaining()) {
    return new AltsTsiFrameProtector(maxFrameSize, new AltsChannelCrypter(key, isClient), alloc);
public final class AltsTsiHandshaker implements TsiHandshaker {
   */
    return new AltsTsiHandshaker(true, stub, options, logger);
      outputFrame = handshaker.next(bytes);
import com.google.common.base.Preconditions;
    // If handshake has finished or we already have bytes to write, just return true.
  @Override
  @Override
    Preconditions.checkState(key.length == AltsChannelCrypter.getKeyLength(), "Bad key length.");
import io.grpc.ChannelLogger.ChannelLogLevel;
 *

  public static final String TSI_SERVICE_ACCOUNT_PEER_PROPERTY = "service_account";
  AltsTsiHandshaker(boolean isClient, AltsHandshakerClient handshaker, ChannelLogger logger) {
 *

  public boolean isInProgress() {
    // If we already have bytes to write, just return.
      checkState(!isClient, "Client handshaker should not process any frame at the beginning.");
package io.grpc.alts.internal;
    handshaker = new AltsHandshakerClient(stub, options, logger);
    Preconditions.checkState(!isInProgress(), "Handshake is not complete.");
  public TsiFrameProtector createFrameProtector(ByteBufAllocator alloc) {


      HandshakerServiceStub stub,
 * See the License for the specific language governing permissions and
  }
  public Object extractPeerObject() throws GeneralSecurityException {
  }

  /**
   * @return a new TsiFrameProtector.
   */
      logger.log(ChannelLogLevel.DEBUG, "Receive ALTS handshake from downstream");
      ChannelLogger logger) {
  @Override

    if (!bytes.hasRemaining()) {
   *
    return createFrameProtector(AltsTsiFrameProtector.getMinFrameSize(), alloc);
    }
import io.netty.buffer.ByteBufAllocator;
      outputFrame = handshaker.startServerHandshake(bytes);
  /**
  public TsiFrameProtector createFrameProtector(int maxFrameSize, ByteBufAllocator alloc) {
    bytes.put(outputFrameAlias);
      maxFrameSize = Math.min(peerMaxFrameSize, AltsTsiFrameProtector.getMaxFrameSize());
  /** Starts a new TSI handshaker with client options. */
  @Override
   * Returns the peer extracted from a completed handshake.
      maxFrameSize = Math.max(AltsTsiFrameProtector.getMinFrameSize(), maxFrameSize);
        return;
/*
   *     must be called again to complete processing.
  }

    // Prevent infinite loop by checking some bytes are consumed by handshaker.
    Preconditions.checkState(!isInProgress(), "Handshake is not complete.");
import io.grpc.alts.internal.HandshakerServiceGrpc.HandshakerServiceStub;
    return processBytesFromPeer(bytes);
      ((Buffer) outputFrameAlias).limit(outputFrameAlias.position() + bytes.remaining());
 * Copyright 2018 The gRPC Authors
    Preconditions.checkState(!isInProgress(), "Handshake is not complete.");
   * Returns the peer extracted from a completed handshake.
      }
   * @param bytes The buffer containing the handshake bytes from the peer.
  public void getBytesToSendToPeer(ByteBuffer bytes) throws GeneralSecurityException {
  }
    int peerMaxFrameSize = handshaker.getResult().getMaxFrameSize();
  }

   * @return true, if the handshake has all the data it needs to process and false, if the method

  }
   *
   *
   * Creates a frame protector from a completed handshake. No other methods may be called after the
    int remaining = bytes.remaining();
    return new TsiPeer(peerProperties);
      } else {
   */
  @Override
    if (outputFrame == null && isClient) {
    peerProperties.add(
  public TsiPeer extractPeer() throws GeneralSecurityException {

   * @return the extracted peer.
  private final AltsHandshakerClient handshaker;
   * @param bytes The buffer to put handshake bytes.
      return true;
  public boolean processBytesFromPeer(ByteBuffer bytes) throws GeneralSecurityException {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  @Override
    ByteBuffer outputFrameAlias = outputFrame;
  private ByteBuffer outputFrame;
import com.google.common.annotations.VisibleForTesting;
   * @param alloc used for allocating ByteBufs.
    if (outputFrame.remaining() > bytes.remaining()) {
    return new AltsInternalContext(handshaker.getResult());

   * @return a new TsiFrameProtector.
    }
      return true;
 * limitations under the License.
    }
 * you may not use this file except in compliance with the License.
import java.security.GeneralSecurityException;
   */
    // Frame size negotiation is not performed if the peer does not send max frame size (e.g. peer
    // Write as many bytes as we are able.

  }
    this.handshaker = handshaker;
      HandshakerServiceStub stub, AltsHandshakerOptions options, ChannelLogger logger) {
    }


  /**
    } else {
   * frame protector is created.
    logger.log(ChannelLogLevel.DEBUG, "Send ALTS request to downstream");
  public static TsiHandshaker newServer(
      return false;
   * Gets bytes that need to be sent to the peer.
            TSI_SERVICE_ACCOUNT_PEER_PROPERTY,
import java.nio.ByteBuffer;
  /** Creates a new TsiHandshaker for use by the server. */

    // Call handshaker service to process the bytes.
  private AltsTsiHandshaker(

        outputFrame = handshaker.startClientHandshake();
   *
    if (peerMaxFrameSize != 0) {
   * Creates a frame protector from a completed handshake. No other methods may be called after the
    ((Buffer) outputFrame).position(outputFrameAlias.position());

 * Negotiates a grpc channel key to be used by the TsiFrameProtector, using ALTs handshaker service.
  /**
  }
   *
}
      return true;
   * frame protector is created.
        logger.log(ChannelLogLevel.DEBUG, "Initial ALTS handshake to downstream");

    if (handshaker.isFinished() || outputFrame.hasRemaining()) {
    return new AltsTsiHandshaker(false, stub, options, logger);
    // We have done processing input bytes, but no bytes to write. Thus we need more data.
            handshaker.getResult().getPeerIdentity().getServiceAccount()));
  /** Creates a new TsiHandshaker for use by the client. */
   * @param alloc used for allocating ByteBufs.
    this.logger = logger;
      HandshakerServiceStub stub, AltsHandshakerOptions options, ChannelLogger logger) {

      if (isClient) {
  @VisibleForTesting
    if (outputFrame == null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
