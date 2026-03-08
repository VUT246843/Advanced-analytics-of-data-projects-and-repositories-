      }

        this.security = security;
      semaphore.release();
 * limitations under the License.
  }

        if (buf.isReadable()) {

        handshaker.getBytesToSendToPeer(buf);
    this(next, handshaker, handshakeValidator, null, negotiationLogger);
      boolean written = false;
          break;
  @Override
import io.grpc.Attributes;
  protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
  }
        fireProtocolNegotiationEvent(ctx, peer, authContext, details);
      semaphoreRelease();
/**
  protected void decodeLast(ChannelHandlerContext ctx, ByteBuf in, List<Object> out)
    this.handshakeValidator = checkNotNull(handshakeValidator, "handshakeValidator");

import io.netty.buffer.ByteBuf;
 * Unless required by applicable law or agreed to in writing, software
   * required to start the handshake and is returned when the handshake ends.
  protected void handlerRemoved0(ChannelHandlerContext ctx) throws Exception {
            if (!future.isSuccess()) {
  /**
        return security;
      ChannelHandlerContext ctx, TsiPeer peer, Object authContext, SecurityDetails details) {
      TsiFrameHandler framer;
  }
  private void semaphoreRelease() {
      } else {
    decode(ctx, in, out);
      private final SecurityLevel securityLevel;
  public void userEventTriggered(final ChannelHandlerContext ctx, Object evt) throws Exception {

import java.util.List;
              sendHandshake(ctx);
       * Constructs SecurityDetails.
       */
     */
      return ctx.newSucceededFuture();
public final class TsiHandshakeHandler extends ByteToMessageDecoder {
  @Override
import javax.annotation.Nullable;
      sendHandshake(ctx);
    if (handshaker.processBytesFromPeer(in) && handshaker.isInProgress()) {
        .set(AUTH_CONTEXT_KEY, authContext)
    if (semaphore != null) {
 * you may not use this file except in compliance with the License.

    ProtocolNegotiationEvent localPne = pne;
 * See the License for the specific language governing permissions and
import io.grpc.InternalChannelz.Security;
  @Override
      }

        ctx.pipeline().addAfter(ctx.pipeline().context(framer).name(), null, next);
      semaphoreAcquired = false;
import io.grpc.netty.ProtocolNegotiationEvent;
      public SecurityDetails(io.grpc.SecurityLevel securityLevel, @Nullable Security security) {
              return;

      ChannelHandler next, NettyTsiHandshaker handshaker, HandshakeValidator handshakeValidator,
  }
        }
import io.netty.channel.ChannelHandlerContext;
    this.next = checkNotNull(next, "next");
        } else {
  private final ChannelLogger negotiationLogger;
    negotiationLogger.log(ChannelLogLevel.INFO, "TsiHandshake finished");
        if (!success && protector != null) {
  private ChannelFuture semaphoreAcquire(ChannelHandlerContext ctx) {
      } finally {
    while (true) {
        acquire.addListener(new ChannelFutureListener() {
   */
import java.security.GeneralSecurityException;
    }
      ChannelFuture acquire = semaphoreAcquire(ctx);
      SecurityDetails details = handshakeValidator.validatePeerObject(authContext);



 * You may obtain a copy of the License at
    public static final class SecurityDetails {
 *
  }
        semaphoreAcquired = true;

      AsyncSemaphore semaphore, ChannelLogger negotiationLogger) {
import io.netty.handler.codec.ByteToMessageDecoder;
   * Constructs a TsiHandshakeHandler.
 * Copyright 2018 The gRPC Authors
          @Override public void operationComplete(ChannelFuture future) {
    if (evt instanceof ProtocolNegotiationEvent) {
    handshaker.close();
      try {
    }
    localPne = InternalProtocolNegotiationEvent.withSecurity(localPne, details.getSecurity());
        // adding framer and next handler after this handler before removing Decoder (current
        buf.release(written ? 1 : 2);
            }
import io.grpc.netty.InternalProtocolNegotiationEvent;
          ctx.writeAndFlush(buf).addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    } else {

    this.negotiationLogger = negotiationLogger;
  /**
    localPne = InternalProtocolNegotiationEvent.withAttributes(localPne, attrs.build());
              ctx.fireExceptionCaught(ex);
import io.netty.channel.ChannelFutureListener;
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, details.getSecurityLevel());
      checkState(pne == null, "negotiation already started");
    // TODO: Not sure why override is needed. Investigate if it can be removed.

      } catch (GeneralSecurityException e) {
 *
        });
import static io.grpc.alts.internal.AltsProtocolNegotiator.AUTH_CONTEXT_KEY;
      TsiPeer peer = handshaker.extractPeer();
   */

              ctx.fireExceptionCaught(future.cause());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (!handshaker.isInProgress()) {
        ctx.pipeline().addAfter(ctx.name(), null, framer);
            ctx.flush();
  private void fireProtocolNegotiationEvent(
      private final Security security;

      ChannelHandler next, NettyTsiHandshaker handshaker, HandshakeValidator handshakeValidator,
  private final ChannelHandler next;

      }
      public Security getSecurity() {
        // handler). This will prevents any missing read from decoder and/or unframed write from
  }
  private ProtocolNegotiationEvent pne;
            }
      if (acquire.isSuccess()) {
import io.netty.channel.ChannelFuture;
  private boolean semaphoreAcquired;

            }

              return;
        .set(TSI_PEER_KEY, peer)
    checkState(pne != null, "negotiation not yet complete");
      }
  }
            } catch (Exception ex) {
      Object authContext = handshaker.extractPeerObject();
      return semaphore.acquire(ctx);
    if (semaphore == null) {
    }
      super.userEventTriggered(ctx, evt);

        framer = new TsiFrameHandler(protector);
 *
        sendHandshake(ctx);
   * Constructs a TsHandshakeHandler. If a semaphore is provided, a permit from the semaphore is
      throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    // Process the data. If we need to send more data, do so now.
  private static final int HANDSHAKE_FRAME_SIZE = 1024;
import io.grpc.alts.internal.TsiHandshakeHandler.HandshakeValidator.SecurityDetails;
  /** Sends as many bytes as are available from the handshaker to the remote peer. */
import io.grpc.internal.GrpcAttributes;
      ByteBuf buf = ctx.alloc().buffer(HANDSHAKE_FRAME_SIZE).retain(); // refcnt = 2
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.SecurityLevel;
      public SecurityLevel getSecurityLevel() {
    this.semaphore = semaphore;
            try {
   */

import io.grpc.ChannelLogger.ChannelLogLevel;
      ChannelLogger negotiationLogger) {
}
  private final HandshakeValidator handshakeValidator;
    } else {

    /**
      TsiFrameProtector protector = handshaker.createFrameProtector(ctx.alloc());
        // next handler.
     * Validates a Tsi Peer object.
  private final NettyTsiHandshaker handshaker;
        throws GeneralSecurityException;
          written = true;
   * Validates a Tsi Peer object.
  public TsiHandshakeHandler(
        throw new GeneralSecurityException("TsiHandshakeHandler encountered exception", e);

            if (ctx.isRemoved()) {
      pne = (ProtocolNegotiationEvent) evt;
      boolean success = false;
  @SuppressWarnings("FutureReturnValueIgnored") // for addListener
  public abstract static class HandshakeValidator {
        }
  }
    public abstract SecurityDetails validatePeerObject(Object peerObject)
        this.securityLevel = checkNotNull(securityLevel, "securityLevel");
              semaphoreRelease();
  }
import io.grpc.ChannelLogger;
 * Performs The TSI Handshake.
      negotiationLogger.log(ChannelLogLevel.INFO, "TsiHandshake started");
  }
import static io.grpc.alts.internal.AltsProtocolNegotiator.TSI_PEER_KEY;
    this.handshaker = checkNotNull(handshaker, "handshaker");
  public TsiHandshakeHandler(
    }
    Attributes.Builder attrs = InternalProtocolNegotiationEvent.getAttributes(localPne).toBuilder()
          }
  }
/*
      /**
 *     http://www.apache.org/licenses/LICENSE-2.0
          protector.destroy();
      } finally {
      // createFrameProtector must be called last.

  private final AsyncSemaphore semaphore;
  /**
import io.netty.channel.ChannelHandler;
    // If the handshake is complete, transition to the framing state.
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
 */
    }
 */
    if (semaphoreAcquired) {
import static com.google.common.base.Preconditions.checkState;
      }
      }
        success = true;
      try {
    }
        ctx.pipeline().remove(ctx.name());
package io.grpc.alts.internal;
  private void sendHandshake(ChannelHandlerContext ctx) throws GeneralSecurityException {
            semaphoreAcquired = true;
    ctx.fireUserEventTriggered(localPne);
        return securityLevel;
  @Override
