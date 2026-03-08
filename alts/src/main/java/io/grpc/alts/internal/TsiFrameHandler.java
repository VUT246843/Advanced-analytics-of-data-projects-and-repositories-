/**
  }
 * limitations under the License.
import java.util.List;
  @Override
  private PendingWriteQueue pendingUnprotectedWrites;
      }
    protector.unprotect(in, out, ctx.alloc());

    ctx.close(promise);
import io.grpc.alts.internal.TsiFrameProtector.Consumer;
/*
  }
    aggregatePromise.doneAllocatingPromises();

 */
  private void doClose(ChannelHandlerContext ctx) {
    // We're done writing, start the flow of promise events.
    closeInitiated = true;

 * See the License for the specific language governing permissions and
    protector.protectFlush(bufs, new ProtectedFrameWriteFlusher(), ctx.alloc());
  protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
    } finally {
      if (pendingUnprotectedWrites != null && !pendingUnprotectedWrites.isEmpty()) {
    } finally {
    if (protector == null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  private TsiFrameProtector protector;
  public void flush(final ChannelHandlerContext ctx) throws GeneralSecurityException {
      bufs.add(in.retain());
  }
 * You may obtain a copy of the License at
        protector.destroy();
    ctx.deregister(promise);
    while (!pendingUnprotectedWrites.isEmpty()) {
  public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
  @Override
      // Remove and release the buffer and add its promise to the aggregate.
        ctx.writeAndFlush(byteBuf, aggregatePromise.newPromise());
  // Only here to fulfill ChannelOutboundHandler
    super.handlerAdded(ctx);
    pendingUnprotectedWrites = new PendingWriteQueue(checkNotNull(ctx));

    // Flushes can happen after close, but only when there are no pending writes.
  public void deregister(ChannelHandlerContext ctx, ChannelPromise promise) {
        flush(ctx);

    }
  // Only here to fulfill ChannelOutboundHandler
  public void disconnect(ChannelHandlerContext ctx, ChannelPromise promise) {

}
 *
  public void close(ChannelHandlerContext ctx, ChannelPromise promise) {
      pendingUnprotectedWrites = null;
    }

    if (!msg.isReadable()) {
  public void write(ChannelHandlerContext ctx, Object message, ChannelPromise promise) {
    final ProtectedPromise aggregatePromise =
    final class ProtectedFrameWriteFlusher implements Consumer<ByteBuf> {
      promise.setSuccess();
      @Override
  public void connect(
      return;
    this.protector = checkNotNull(protector, "protector");
 * Copyright 2018 The gRPC Authors
  private void destroyProtectorAndWrites() {
      ByteBuf in = (ByteBuf) pendingUnprotectedWrites.current();

  @Override

      // Return early if there's nothing to write. Otherwise protector.protectFlush() below may
  @Override
  }
  public void handlerRemoved0(ChannelHandlerContext ctx) throws Exception {
 *
import java.util.logging.Logger;
      // protection framing.
      }
  @Override
import java.util.ArrayList;
  }
  @Override
    }
    ByteBuf msg = (ByteBuf) message;
  }
    List<ByteBuf> bufs = new ArrayList<>(pendingUnprotectedWrites.size());
 * Unless required by applicable law or agreed to in writing, software
    ctx.disconnect(promise);
 * you may not use this file except in compliance with the License.

      logger.log(Level.FINE, "Ignored error on flush before close", e);
    destroyProtectorAndWrites();
  }
    }
  }
  }
      // flush any remaining writes before close
import io.netty.channel.PendingWriteQueue;
      ChannelHandlerContext ctx,

  public void read(ChannelHandlerContext ctx) {
import io.netty.channel.ChannelOutboundHandler;
      aggregatePromise.addUnprotectedPromise(pendingUnprotectedWrites.remove());
      promise.setFailure(new IllegalStateException("write() called after close()"));
      try {
      return;
 */
    checkState(protector != null, "decode() called after close()");
  // Only here to fulfill ChannelOutboundHandler
      }
  }
      ChannelPromise promise) {
        new ProtectedPromise(ctx.channel(), ctx.executor(), pendingUnprotectedWrites.size());
    ctx.read();
    if (protector != null) {
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      if (!pendingUnprotectedWrites.isEmpty()) {
  // Only here to fulfill ChannelOutboundHandler
 *


    }
 *     http://www.apache.org/licenses/LICENSE-2.0
      // Nothing to encode.
  @Override

import java.security.GeneralSecurityException;
 * must not be made before the TSI handshake is complete.
import io.netty.buffer.ByteBuf;
  @Override
  @SuppressWarnings("FutureReturnValueIgnored") // for setSuccess
  @Override

    } catch (GeneralSecurityException e) {

    pendingUnprotectedWrites.add(msg, promise);
 * Encrypts and decrypts TSI Frames. Writes are buffered here until {@link #flush} is called. Writes

    assert pendingUnprotectedWrites == null;
  private static final Logger logger = Logger.getLogger(TsiFrameHandler.class.getName());
    }
import io.netty.channel.ChannelHandlerContext;

    try {
    ctx.bind(localAddress, promise);
  }
public final class TsiFrameHandler extends ByteToMessageDecoder implements ChannelOutboundHandler {

import java.net.SocketAddress;
import static com.google.common.base.Preconditions.checkState;
    doClose(ctx);
  private boolean closeInitiated;
      public void accept(ByteBuf byteBuf) {
  @Override
  }
      SocketAddress remoteAddress,
  @SuppressWarnings("FutureReturnValueIgnored") // for aggregatePromise.doneAllocatingPromises
    // Just add the message to the pending queue. We'll write it on the next flush.
      } finally {
  public TsiFrameHandler(TsiFrameProtector protector) {

    if (closeInitiated) {
      return;
    }
        pendingUnprotectedWrites.removeAndFailAll(
  public void bind(ChannelHandlerContext ctx, SocketAddress localAddress, ChannelPromise promise) {
            new ChannelException("Pending write on teardown of TSI handler"));
import static com.google.common.base.Preconditions.checkNotNull;
    ctx.connect(remoteAddress, localAddress, promise);
        protector = null;
import io.netty.channel.ChannelPromise;
    doClose(ctx);
      destroyProtectorAndWrites();
      return;
import java.util.logging.Level;
    if (pendingUnprotectedWrites == null || pendingUnprotectedWrites.isEmpty()) {
import io.netty.channel.ChannelException;
    try {
    // Drain the unprotected writes.


  @Override
    }
import io.netty.handler.codec.ByteToMessageDecoder;
package io.grpc.alts.internal;
  }
      SocketAddress localAddress,

      }
    checkState(protector != null, "flush() called after close()");
  }


 * Licensed under the Apache License, Version 2.0 (the "License");
      // not check for "no-data" and go on writing the 0-byte "data" to the socket with the
