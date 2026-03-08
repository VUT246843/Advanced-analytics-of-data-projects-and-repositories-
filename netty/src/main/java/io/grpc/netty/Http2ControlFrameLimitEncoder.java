                ctx.close();
import io.netty.handler.codec.http2.Http2Error;
            if (newPromise == null) {
        ChannelPromise newPromise = handleOutstandingControlFrames(ctx, promise);
    }
    @Override
/*
    public ChannelFuture writePing(ChannelHandlerContext ctx, boolean ack, long data, ChannelPromise promise) {
                Http2Exception exception = Http2Exception.connectionError(Http2Error.ENHANCE_YOUR_CALM,
        if (!limitReached) {
        return super.writeSettingsAck(ctx, newPromise);
    }
 */
            outstandingControlFrames--;
    @Override
import io.netty.util.internal.logging.InternalLogger;
        public void operationComplete(ChannelFuture future) {
        @Override
        }
                        "Maximum number %d of outstanding control frames reached", maxOutstandingControlFrames);
            ChannelPromise newPromise = handleOutstandingControlFrames(ctx, promise);
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
        this.lifecycleManager = lifecycleManager;
        }
        if (newPromise == null) {
            if (outstandingControlFrames == maxOutstandingControlFrames) {
import io.netty.handler.codec.http2.Http2LifecycleManager;
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
    private int outstandingControlFrames;
 * Copyright 2019 The Netty Project
        ChannelPromise newPromise = handleOutstandingControlFrames(ctx, promise);
import io.netty.handler.codec.http2.Http2Exception;
    private Http2LifecycleManager lifecycleManager;
            ChannelHandlerContext ctx, int streamId, long errorCode, ChannelPromise promise) {
            }
    }
            return promise;
        if (newPromise == null) {

                        maxOutstandingControlFrames, ctx.channel(), exception);
    @Override
 * of control frames but will not consume our responses to these.
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * {@link DecoratingHttp2ConnectionEncoder} which guards against a remote peer that will trigger a massive amount
        return promise;
        // Only apply the limit to ping acks.
 *
    public ChannelFuture writeRstStream(
 * the License.
    public void lifecycleManager(Http2LifecycleManager lifecycleManager) {
            outstandingControlFrames++;
 * This encoder will tear-down the connection once we reached the configured limit to reduce the risk of DDOS.
                lifecycleManager.onError(ctx, true, exception);
        this.maxOutstandingControlFrames = ObjectUtil.checkPositive(maxOutstandingControlFrames,
        super(delegate);
    public ChannelFuture writeSettingsAck(ChannelHandlerContext ctx, ChannelPromise promise) {
                limitReached = true;
 */
import io.netty.channel.ChannelFuture;
        if (ack) {
            // We did not reach the limit yet, add the listener to decrement the number of outstanding control frames
                return promise;
 *

            return promise;
        }
            return promise.unvoid().addListener(outstandingControlFramesListener);
        }
    }

        }


    @Override
import io.netty.channel.ChannelHandlerContext;
                // First notify the Http2LifecycleManager and then close the connection.

import io.netty.channel.ChannelFutureListener;
            }
 * or implied. See the License for the specific language governing permissions and limitations under
    }

                // Let's try to flush once as we may be able to flush some of the control frames.
    private ChannelPromise handleOutstandingControlFrames(ChannelHandlerContext ctx, ChannelPromise promise) {
package io.grpc.netty;
                ctx.flush();
final class Http2ControlFrameLimitEncoder extends DecoratingHttp2ConnectionEncoder {
        return super.writePing(ctx, ack, data, promise);
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.netty.channel.ChannelPromise;
}
            }
 * The Netty Project licenses this file to you under the Apache License, version 2.0 (the

 * copy of the License at:
        super.lifecycleManager(lifecycleManager);
                "maxOutstandingControlFrames");
    }
                logger.info("Maximum number {} of outstanding control frames reached. Closing channel {}",
import io.netty.util.internal.ObjectUtil;
            if (outstandingControlFrames == maxOutstandingControlFrames) {
    private final int maxOutstandingControlFrames;

import io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder;
    private final ChannelFutureListener outstandingControlFramesListener = new ChannelFutureListener() {
    Http2ControlFrameLimitEncoder(Http2ConnectionEncoder delegate, int maxOutstandingControlFrames) {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(Http2ControlFrameLimitEncoder.class);
 * "License"); you may not use this file except in compliance with the License. You may obtain a
        return super.writeRstStream(ctx, streamId, errorCode, newPromise);
/**

 * Unless required by applicable law or agreed to in writing, software distributed under the License

            // once the promise was completed
            return super.writePing(ctx, ack, data, newPromise);
    };
    private boolean limitReached;
