  /**
import io.netty.util.ReferenceCountUtil;
import io.grpc.Status;
    }
          Status.INTERNAL.withDescription(
  @Override
      // Do not special case GracefulServerCloseCommand, as we don't want to cause handshake
    failWrites(status.asRuntimeException());
      }

      }
      failCause = cause;
    // correct, so here are the cases and how they are correctly handled:
      if (logger.isLoggable(Level.FINE)) {
  private void failWrites(Throwable cause) {
    Status status = Status.UNAVAILABLE.withDescription(
    Status status = Status.UNAVAILABLE.withDescription(
      ReferenceCountUtil.release(msg);
      public void operationComplete(ChannelFuture future) {
import io.netty.channel.ChannelHandlerContext;
import java.util.logging.Logger;
        ctx.close();
    // 3.  active, prev==null: this is the first error, close
      Status status = Status.INTERNAL.withDescription("Buffer removed before draining writes");
    writing = true;
    failWrites(status.asRuntimeException());
 * i.e.  before it's active or the TLS Handshake is complete.
import io.netty.channel.ChannelPromise;

   * Propagate failures to all buffered writes.
            logger.log(Level.FINE, "Failed closing channel", future.cause());

    /*

  private static final Logger logger =
    }
     * seems to work but multiple flushes don't ...
  }
              .asRuntimeException());
   */
    ChannelWrite(Object msg, ChannelPromise promise) {
import io.netty.channel.ChannelDuplexHandler;
import io.netty.buffer.ByteBuf;
    // 4a. active, prev!=null[channelInactive]: impossible, no-op
 *

     * Swallowing any flushes is not only an optimization but also required

    if (!ctx.channel().isActive() || writing) {
    while (!bufferedWrites.isEmpty()) {
      promise.setFailure(failCause);
     * flushes while the handshake is still ongoing, then the handshake "randomly"
 * you may not use this file except in compliance with the License.
      @Override

      ReferenceCountUtil.release(write.msg);
    // handler triggers an exception in close(), avoid being reentrant.  This is not obviously
      ChannelHandlerContext ctx,
        @Override
  public void close(ChannelHandlerContext ctx, ChannelPromise future) throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
    // 2. !active, prev!=null: the channel is inactive, no-op
      failWrites(status.asRuntimeException());
 * Licensed under the Apache License, Version 2.0 (the "License");
      write.promise.setFailure(cause);
      logger.log(Level.FINE, "Ignoring duplicate failure", cause);
  }
          }
  private static final class ChannelWrite {
     */
    // in the queue can't be messed up.
  }
      SocketAddress localAddress,
  /**
    // 4b. active, prev!=null[close]: close() cannot succeed, no point in calling ctx.close().
      Logger.getLogger(WriteBufferingAndExceptionHandler.class.getName());

  public void channelRead(ChannelHandlerContext ctx, Object msg) {
  }
    this.next = checkNotNull(next, "next");
     * times out. Not sure at this point why this is happening. Doing a single flush
 * See the License for the specific language governing permissions and
      this.msg = msg;
  @Override
      }
  @Override
import io.netty.buffer.ByteBufUtil;
import java.net.SocketAddress;
    super.handlerAdded(ctx);
    }
      // failures.
import io.netty.channel.ChannelFuture;
    // new writes that have to be added to the end of queue in order to not
        }
    final Object msg;
   */
   */
      ctx.write(write.msg, write.promise);
    // Check to see if the channel is active and this is the first failure.  If a downstream


      this.promise = promise;
  private final ChannelHandler next;
 * Unless required by applicable law or agreed to in writing, software
}
 * Copyright 2019 The gRPC Authors
import java.util.Queue;
  }
 */
      if (msg instanceof GracefulCloseCommand || msg instanceof ForcefulCloseCommand) {
    if (!bufferedWrites.isEmpty()) {

    }
            new Object[] {loggedMsg, ctx.pipeline().names()});
    final ChannelPromise promise;
  @Override
          if (!future.isSuccess()) {
    // 4d. active, prev!=null[connect]: impossible, channel can't be active after a failed connect.
      }
      SocketAddress remoteAddress,
    super.handlerRemoved(ctx);
        public void operationComplete(ChannelFuture future) {
    // Make sure that method can't be reentered, so that the ordering
import java.util.ArrayDeque;
  private boolean flushRequested;

    // mess up the ordering.
      ChannelWrite write = bufferedWrites.poll();
        // Still enqueue the command in case the HTTP/2 handler is already on the pipeline
  /**
    } finally {
  public void flush(ChannelHandlerContext ctx) {
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
    }
  @SuppressWarnings("FutureReturnValueIgnored")
  /**
   * it needs to be watched.
      ctx.close().addListener(new LogOnFailure());
     * for the SslHandler to work correctly. If the SslHandler receives multiple
  @Override
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
import static com.google.common.base.Preconditions.checkNotNull;
   * will fail immediately.
    try {
   * {@link #writeBufferedAndRemove(ChannelHandlerContext)}.
    assert cause != null;
    failWrites(status.asRuntimeException());
    Status status = Utils.statusFromThrowable(cause)
  }
    super.connect(ctx, remoteAddress, localAddress, promise);
/**
      final class LogOnFailure implements ChannelFutureListener {
        // No point in continuing negotiation
   * Connect failures do not show up as {@link #channelInactive} or {@link #exceptionCaught}, so
  /**
      ChannelWrite write = bufferedWrites.poll();
 * limitations under the License.
   * If we are still performing protocol negotiation, then this will propagate failures to all
   * Calls to this method will not trigger an immediate flush. The flush will be deferred until
  private final Queue<ChannelWrite> bufferedWrites = new ArrayDeque<>();
  /**
      bufferedWrites.add(new ChannelWrite(msg, promise));
    super.close(ctx, future);
        "Connection closed while performing protocol negotiation for " + ctx.pipeline().names());
  }
    }
    while (!bufferedWrites.isEmpty()) {
  public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) {
    final class ConnectListener implements ChannelFutureListener {


      return;
   * called, or we have somehow failed. If we have already failed in the past, then the write
   * buffered writes.
  @Override
    promise.addListener(new ConnectListener());
 */
        logger.log(
          ctx,
    ctx.pipeline().addBefore(ctx.name(), null, next);
  WriteBufferingAndExceptionHandler(ChannelHandler next) {
      ctx.flush();
import java.util.logging.Level;
          failWrites(future.cause());
            Level.FINE,
 * {@link #failWrites(Throwable)} is called. This handler allows us to
            "Unexpected channelRead()->{0} reached end of pipeline {1}",
  @Override
    } else {
  private Throwable failCause;
    }
    // 4c. active, prev!=null[handlerRemoved]: channel will be closed out-of-band by buffered write.
/*
  public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
  @SuppressWarnings("FutureReturnValueIgnored")
      ChannelPromise promise) throws Exception {
  }
  }

import io.netty.channel.ChannelHandler;
    flushRequested = true;
    // kick off protocol negotiation.
   * If this channel becomes inactive, then notify all buffered writes that we failed.
  }
 *
        Object loggedMsg = msg instanceof ByteBuf ? ByteBufUtil.hexDump((ByteBuf) msg) : msg;
    // 1. !active, prev==null: the channel is inactive, no-op
    }
    }
    }
  final void writeBufferedAndRemove(ChannelHandlerContext ctx) {
  private boolean writing;
      exceptionCaught(
  }
      ReferenceCountUtil.safeRelease(msg);
final class WriteBufferingAndExceptionHandler extends ChannelDuplexHandler {
  public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
    } else {
    if (ctx.channel().isActive() && previousFailure == null) {

        .augmentDescription("Channel Pipeline: " + ctx.pipeline().names());
 *

import io.netty.channel.ChannelFutureListener;

              "channelRead() missed by ProtocolNegotiator handler: " + msg)
    // TODO(carl-mastrangelo): remove the isActive check and just fail if not yet ready.
    ctx.pipeline().remove(this);
  @Override
  public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
    if (failCause != null) {
    }
        if (!future.isSuccess()) {
    if (flushRequested) {

        }
        "Connection closing while performing protocol negotiation for " + ctx.pipeline().names());
  @Override
    if (failCause == null) {
  @SuppressWarnings("FutureReturnValueIgnored")
   */
   * Buffers the write until either {@link #writeBufferedAndRemove(ChannelHandlerContext)} is
    Throwable previousFailure = failCause;
    ctx.pipeline().fireUserEventTriggered(ProtocolNegotiationEvent.DEFAULT);
 * Buffers all writes until either {@link #writeBufferedAndRemove(ChannelHandlerContext)} or
  public void channelInactive(ChannelHandlerContext ctx) {


  public void connect(
    // Removal has to happen last as the above writes will likely trigger
 * write to a {@link io.netty.channel.Channel} before we are allowed to write to it officially
  }
package io.grpc.netty;
