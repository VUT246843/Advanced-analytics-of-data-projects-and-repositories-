    State result = getNextState(sendState);
  private State receiveState;

  }
  private static final TsiHandshakerFactory clientHandshakerFactory =
  private void incrementSendState() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  private State getNextState(State state) {

        receiveState == State.CLIENT_FINISHED || receiveState == State.SERVER_FINISHED;

      incrementSendState();
      sendState = State.SERVER_NONE;
      }
                + " (length = "
    }
    boolean finishedReceiving =
    }
  public TsiFrameProtector createFrameProtector(int maxFrameSize, ByteBufAllocator alloc) {
  }

    if (frameParser.isComplete()) {
  }
        public TsiHandshaker newHandshaker(String authority, ChannelLogger logger) {
    return false;
        // We're still waiting for bytes from the peer, so bail.
    // Returns the next State. In order to advance to sendState=N, receiveState must be N-1.
    if (!sendBuffer.hasRemaining()) {
      logger.log(Level.FINE, "Buffered message: {0}", getNextMessage());
    NoopChannelLogger channelLogger = new NoopChannelLogger();
  public static TsiHandshakerFactory clientHandshakerFactory() {

        return null;
    // We use an all-zero key, since this is the fake handshaker.
    return createFrameProtector(AltsTsiFrameProtector.getMinFrameSize(), alloc);
    sendState = getNextState(sendState);
        return State.SERVER_FINISHED;

import java.security.GeneralSecurityException;
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
      int length = messageBytes.limit() - offset;

  }
  }
    return result == null ? "BAD STATE" : result.toString();
  private boolean isClient;

                + message.length()
  public static TsiHandshaker newFakeHandshakerClient() {
  }
    }
                + ") expected "
    CLIENT_FINISHED,
  private String getExpectedMessage() {
    }
      if (!message.equals(getExpectedMessage())) {
 * {@link TsiHandshaker} for documentation.
package io.grpc.alts.internal;
    }
    byte[] key = new byte[AltsChannelCrypter.getKeyLength()];
          return new FakeTsiHandshaker(true);
      default:
  public Object extractPeerObject() {
        }
        return;
  public TsiPeer extractPeer() {
 * A fake handshaker compatible with security/transport_security/fake_transport_security.h See
    Preconditions.checkState(!isInProgress(), "Handshake is not complete.");
    return clientHandshakerFactory.newHandshaker(null, channelLogger);

      };

    @SuppressWarnings("EnumOrdinal")
  protected FakeTsiHandshaker(boolean isClient) {

 * You may obtain a copy of the License at

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
    } else {
      return true;

      throw new UnsupportedOperationException("Can't call next() on last element: " + this);
  }
      }
  }
import static java.nio.charset.StandardCharsets.UTF_8;
      case CLIENT_NONE:
    SERVER_FINISHED;
  public boolean processBytesFromPeer(ByteBuffer bytes) throws GeneralSecurityException {
                + ")");

          return new FakeTsiHandshaker(false);
      receiveState = State.SERVER_NONE;
import java.nio.ByteBuffer;
  }
    public State next() {
  public TsiFrameProtector createFrameProtector(ByteBufAllocator alloc) {


        return values()[ordinal() + 1];
    if (sendState == State.CLIENT_FINISHED || sendState == State.SERVER_FINISHED) {

                + " (length = "
  @Override
    return !finishedSending || !finishedReceiving;
  private static final Logger logger = Logger.getLogger(FakeTsiHandshaker.class.getName());
      ByteBuffer messageBytes = frameParser.getRawFrame();
        throw new IllegalArgumentException(
  @Override
  private static final TsiHandshakerFactory serverHandshakerFactory =
 *
      return;
                + getExpectedMessage()
  }

import java.util.logging.Level;
      logger.log(Level.FINE, "Read message: {0}", message);
      case SERVER_INIT:
  }
            "Bad handshake message. Got "
  public static TsiHandshaker newFakeHandshakerServer() {
    CLIENT_NONE,
 *
      int offset = AltsFraming.getFramingOverhead();
    CLIENT_INIT,
  @Override
      if (sendState.next() != receiveState) {
      receiveState = State.CLIENT_NONE;
 * See the License for the specific language governing permissions and

    boolean finishedSending =

                + getExpectedMessage().length()
      incrementReceiveState();
      sendBuffer = AltsFraming.toFrame(payload, payload.remaining());
        return State.CLIENT_INIT;
  public void close() {
        return State.CLIENT_FINISHED;

      sendState = State.CLIENT_NONE;
  @Override
import java.util.logging.Logger;
      ByteBuffer payload = ByteBuffer.wrap(getNextMessage().getBytes(UTF_8));
    Preconditions.checkNotNull(bytes);

    switch (state) {

  }
      bytes.put(sendBuffer.get());
  private AltsFraming.Parser frameParser = new AltsFraming.Parser();
    return serverHandshakerFactory;
      new TsiHandshakerFactory() {
 */
public class FakeTsiHandshaker implements TsiHandshaker {
      case CLIENT_INIT:
    SERVER_INIT,
  }

      sendBuffer = null;
/**

    }
  @Override
    // If we're done, return nothing.
      }
  @Override
  private void incrementReceiveState() {
      };

      if (ordinal() + 1 < values().length) {
import io.grpc.alts.internal.TsiPeer.Property;
    State result = getNextState(receiveState);
/*
    return AltsInternalContext.getDefaultInstance();
        @Override
    }
        @Override

  }
    receiveState = getNextState(receiveState);
    if (isClient) {
                + message
    NoopChannelLogger channelLogger = new NoopChannelLogger();
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void getBytesToSendToPeer(ByteBuffer bytes) throws GeneralSecurityException {
  }
        public TsiHandshaker newHandshaker(String authority, ChannelLogger logger) {

 * you may not use this file except in compliance with the License.
  }
import com.google.common.base.Preconditions;
  public static TsiHandshakerFactory serverHandshakerFactory() {
  public boolean isInProgress() {
  private String getNextMessage() {
        sendState == State.CLIENT_FINISHED || sendState == State.SERVER_FINISHED;
    return serverHandshakerFactory.newHandshaker(null, channelLogger);

  }
import java.util.Collections;
    return clientHandshakerFactory;
  private ByteBuffer sendBuffer = null;
    while (bytes.hasRemaining() && sendBuffer.hasRemaining()) {

  enum State {

    frameParser.readBytes(bytes);
      new TsiHandshakerFactory() {
  }
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2018 The gRPC Authors
    }
    return result == null ? "BAD STATE" : result.toString();

    if (sendBuffer == null) {
 */
    Preconditions.checkNotNull(bytes);
        }
  private State sendState;
    // Prepare the next message, if needed.
        return State.SERVER_INIT;
      case SERVER_NONE:
  @Override
      String message = new String(messageBytes.array(), offset, length, UTF_8);
  }
    // No-op
      // Get ready to send the next message.

      @SuppressWarnings("ByteBufferBackingArray") // ByteBuffer is created using allocate()
    this.isClient = isClient;
 * limitations under the License.
import io.grpc.internal.TestUtils.NoopChannelLogger;
    SERVER_NONE,
    return new TsiPeer(Collections.<Property<?>>emptyList());
import io.grpc.ChannelLogger;
import io.netty.buffer.ByteBufAllocator;
    return new AltsTsiFrameProtector(maxFrameSize, new AltsChannelCrypter(key, isClient), alloc);
}
