
      @Override
    public void unprotect(ByteBuf in, List<Object> out, ByteBufAllocator alloc)
    Object actual = channel.readOutbound();
import java.security.GeneralSecurityException;
      public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
    channel.checkException();
 * Unless required by applicable law or agreed to in writing, software
    channel.checkException();
public class TsiFrameHandlerTest {

import org.junit.Test;


    assertThat(actual).isEqualTo(msg);
/*
    ByteBuf msg = Unpooled.copiedBuffer("message after closed", CharsetUtil.UTF_8);
import static com.google.common.truth.Truth.assertWithMessage;

        // We have to call flush while doing a close, since close() tears down the pipeline
 * you may not use this file except in compliance with the License.

  }
    channel.close().sync();
    assertThat(channel.outboundMessages()).isEmpty();
  private final TsiFrameHandler tsiFrameHandler = new TsiFrameHandler(new IdentityFrameProtector());
    channel.pipeline().addFirst(new ChannelOutboundHandlerAdapter() {
 * Copyright 2018 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
    ByteBuf msg = Unpooled.copiedBuffer("message after handshake failed", CharsetUtil.UTF_8);

      throw new AssertionError(

        ByteBufAllocator alloc) throws GeneralSecurityException {
  private final EmbeddedChannel channel = new EmbeddedChannel(tsiFrameHandler);
    channel.writeAndFlush(msg);
    channel.close().sync();
    } catch (Exception e) {
import org.junit.rules.DisableOnDebug;
import org.junit.rules.Timeout;
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.util.List;
        // immediately after.
    channel.checkException();
    assertWithMessage("pending write should be flushed on close").that(actual).isEqualTo(msg);


package io.grpc.alts.internal;
/** Unit tests for {@link TsiFrameHandler}. */
    Object actual = channel.readOutbound();
 * See the License for the specific language governing permissions and
    channel.writeAndFlush(msg);
    channel.write(msg);
  @Test
 *
    channel.close().sync();
  }
  }
import io.netty.buffer.ByteBufAllocator;

    ByteBuf msg = Unpooled.copiedBuffer("message after handshake failed", CharsetUtil.UTF_8);

      }
    });
          "Any attempt after close should be ignored without out exception", e);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    try {
 *
import org.junit.runner.RunWith;
        ctxWrite.accept(unprotectedBuf);
  @Test
import io.netty.buffer.ByteBuf;

  public final TestRule globalTimeout = new DisableOnDebug(Timeout.seconds(5));
  }
  }
    channel.write(msg);
import io.netty.channel.ChannelHandlerContext;

    assertThat(channel.outboundMessages()).isEmpty();
        channel.flush();
    assertWithMessage("pending write should be flushed on close").that(actual).isEqualTo(msg);
import org.junit.Rule;
  public void close_shouldFlushRemainingMessage() throws InterruptedException {
    }
    @Override
import org.junit.rules.TestRule;
 */
  @Test
    }
  public void writeAndFlush_shouldBeIgnoredAfterClose() throws InterruptedException {
import io.netty.buffer.Unpooled;
  public void writeAndFlush_handshakeSucceed() throws InterruptedException {
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;
    @Override
 * You may obtain a copy of the License at
      for (ByteBuf unprotectedBuf : unprotectedBufs) {
    ByteBuf msg = Unpooled.copiedBuffer("message after handshake finished", CharsetUtil.UTF_8);


  @Test
    channel.close().sync();
    Object actual = channel.readOutbound();
        super.close(ctx, promise);
 *

import io.netty.channel.embedded.EmbeddedChannel;
      out.add(in.toString(CharsetUtil.UTF_8));
}

 * limitations under the License.
@RunWith(JUnit4.class)
    @Override
import static com.google.common.truth.Truth.assertThat;
  private static final class IdentityFrameProtector implements TsiFrameProtector {


import io.netty.channel.ChannelPromise;


  @Rule

    public void protectFlush(List<ByteBuf> unprotectedBufs, Consumer<ByteBuf> ctxWrite,
      channel.checkException();
  public void flushAfterCloseShouldWork() throws InterruptedException {
    public void destroy() {}
      }
    }

        throws GeneralSecurityException {
    assertThat(channel.outboundMessages()).isEmpty();
import io.netty.util.CharsetUtil;
import io.netty.channel.ChannelOutboundHandlerAdapter;
