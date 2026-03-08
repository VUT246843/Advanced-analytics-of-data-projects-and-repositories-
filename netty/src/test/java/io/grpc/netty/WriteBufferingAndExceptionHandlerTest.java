      Status status = Status.fromThrowable(e);

package io.grpc.netty;
        .group(group)
      wf.sync();
import io.netty.channel.local.LocalServerChannel;
    // won't be able to fail the writes with the correct exception.
          public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) {
  }
            assertFalse(flush.getAndSet(true));


  public void uncaughtReadFails() throws Exception {
    assertThat(write.get().getClass()).isSameInstanceAs(Object.class);

            closes.getAndIncrement();
        .group(group)
        new WriteBufferingAndExceptionHandler(new ChannelHandlerAdapter() {});
    ChannelFuture cf = new Bootstrap()
import static org.junit.Assert.assertFalse;
    } catch (Exception e) {
  @After
            super.flush(ctx);
        .channel(LocalChannel.class)
  @Test
        .handler(handler)
        .channel(LocalChannel.class)
  public void channelInactiveFailuresPropagated() throws Exception {
    chan.close().sync();
    ChannelFuture sf = new ServerBootstrap()
    ChannelFuture sf = new ServerBootstrap()
    final AtomicBoolean handlerAdded = new AtomicBoolean();
      assertThat(status.getDescription())
import org.junit.runners.JUnit4;
    chan.connect(addr);
    sf.sync();
    ChannelFuture sf = new ServerBootstrap()
      Status status = Status.fromThrowable(e);

    try {
    } catch (Exception e) {
import io.netty.channel.DefaultEventLoop;
  public void tearDown() throws InterruptedException {
    chan.flush();
    chan = cf.channel();
import io.netty.channel.ChannelHandlerAdapter;

    }).sync();
      Status status = Status.fromThrowable(e);
    chan = cf.channel();
    cf.sync();
          .contains("Connection closed while performing protocol negotiation");

        .handler(handler)
        .group(group)
    chan = cf.channel();
    server = sf.channel();
    server = sf.channel();
  public final TestRule timeout = new DisableOnDebug(Timeout.seconds(TIMEOUT_SECONDS));

      fail();
        .bind(addr);

        new WriteBufferingAndExceptionHandler(new ChannelDuplexHandler() {
      assertThat(status.getDescription())
    chan.connect(new LocalAddress("bogus"));
    } catch (Exception e) {
    LocalAddress addr = new LocalAddress("local");
                ctx.pipeline().context(WriteBufferingAndExceptionHandler.class).name());
    chan.eventLoop().submit(new Runnable() {
    try {
import io.netty.channel.ChannelDuplexHandler;
    group.shutdownGracefully(0, 10, TimeUnit.SECONDS).sync();
    assertFalse(flush.get());
        .bind(addr);
        new WriteBufferingAndExceptionHandler(new ChannelHandlerAdapter() {});
}
      assertThat(status.getDescription()).contains("channelRead() missed");
 *
  @Test
        .group(group)
          public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
    ChannelFuture wf = chan.writeAndFlush(new Object());
    }
  private Channel server;
        .handler(handler)
          }
import io.netty.channel.ChannelFuture;
    cf.sync();
    sf.sync();
        .childHandler(new ChannelHandlerAdapter() {})
      assertThat(e).hasMessageThat().contains("connection refused");
    WriteBufferingAndExceptionHandler handler =
    chan.connect(addr);
    LocalAddress addr = new LocalAddress("local");
    cf.sync();
 */
        .handler(handler)
 *
      wf.sync();
  }
    final AtomicBoolean flush = new AtomicBoolean();
        .childHandler(new ChannelHandlerAdapter() {})
import io.netty.channel.local.LocalChannel;
        .channel(LocalServerChannel.class)
    WriteBufferingAndExceptionHandler handler =
  @Test
        .channel(LocalChannel.class)
    LocalAddress addr = new LocalAddress("local");
        .childHandler(new ChannelHandlerAdapter() {})
        .handler(handler)
      wf.sync();
        });
        .channel(LocalChannel.class)

    ChannelFuture cf = new Bootstrap()
  }
      }
        .bind(addr);
    chan = cf.channel();
@RunWith(JUnit4.class)
            assertNull(write.getAndSet(msg));
 * Licensed under the Apache License, Version 2.0 (the "License");
    LocalAddress addr = new LocalAddress("local");
    ChannelFuture cf = new Bootstrap()
          @Override
    try {
    chan = cf.channel();
 * limitations under the License.
    }


import io.netty.channel.ChannelHandlerContext;
    ChannelFuture wf = chan.writeAndFlush(new Object());
            super.close(ctx, promise);
    // Write before connect.  In the event connect fails, the pipeline is torn down and the handler
import java.util.concurrent.atomic.AtomicReference;
      chan.close().sync();
      Status status = Status.fromThrowable(e);
    assertNull(write.get());
  public void connectionFailuresPropagated() throws Exception {
      assertThat(status.getCode()).isEqualTo(Code.INTERNAL);
import static com.google.common.truth.Truth.assertThat;
        .group(group)
    assertThat(chan.pipeline().toMap().values()).doesNotContain(handler);

      wf.sync();
import java.util.concurrent.atomic.AtomicBoolean;
    cf.sync();
    ChannelFuture sf = new ServerBootstrap()
          @Override
        .group(group)
      Status status = Status.fromThrowable(e);
import java.net.ConnectException;
      assertThat(e).isInstanceOf(ConnectException.class);
      wf.sync();
            ctx.pipeline().remove(
    WriteBufferingAndExceptionHandler handler =
      fail();
    final AtomicReference<Object> write = new AtomicReference<>();
  @Test
        });
    chan.connect(addr);
import java.util.concurrent.atomic.AtomicInteger;
    }
  @Rule
import org.junit.After;
  @Test
  }
        .register();
    cf.sync();
        .register();
    assertTrue(flush.get());
        .childHandler(new ChannelHandlerAdapter() {})
import io.netty.buffer.Unpooled;
import io.grpc.Status.Code;
  }
        .bind(addr);
        .bind(addr);
        .channel(LocalChannel.class)
import org.junit.rules.TestRule;
        .register();
      public void run() {
import static org.junit.Assert.fail;
    } catch (Exception e) {
    chan.write(new Object());
  public void writesBuffered() throws Exception {
        .group(group)
import io.netty.channel.local.LocalAddress;
        .channel(LocalServerChannel.class)
        .channel(LocalChannel.class)
    sf.sync();
  }
        .channel(LocalServerChannel.class)
import io.netty.channel.EventLoop;
    }
    try {
  private static final long TIMEOUT_SECONDS = 10;
import static org.junit.Assert.assertNull;
  @Test
    assertThat(chan.pipeline().context(handler)).isNull();
    cf.sync();
          }
        .register();
    ChannelFuture cf = new Bootstrap()
    sf.sync();
    ChannelFuture wf = chan.writeAndFlush(new Object());
    LocalAddress addr = new LocalAddress("local");
          @Override
    cf.sync();
        new WriteBufferingAndExceptionHandler(new ChannelHandlerAdapter() {
    sf.sync();
    LocalAddress addr = new LocalAddress("local");
        new WriteBufferingAndExceptionHandler(new ChannelHandlerAdapter() {});
    chan = cf.channel();

  }

    WriteBufferingAndExceptionHandler handler =
        .group(group)
        .group(group)
        .channel(LocalChannel.class)
  public void channelCloseFailuresPropagated() throws Exception {
        .handler(handler)
    WriteBufferingAndExceptionHandler handler =
    WriteBufferingAndExceptionHandler handler =


    chan = cf.channel();


    if (server != null) {
        .channel(LocalServerChannel.class)
 *     http://www.apache.org/licenses/LICENSE-2.0
            ctx.fireExceptionCaught(Status.ABORTED.withDescription("zap").asRuntimeException());
    WriteBufferingAndExceptionHandler handler =

        .register();
      assertThat(status.getDescription()).contains("Buffer removed");
    server = sf.channel();
    ChannelFuture sf = new ServerBootstrap()

 * distributed under the License is distributed on an "AS IS" BASIS,

            super.handlerAdded(ctx);
/**
 *
import org.junit.Test;
import static org.junit.Assert.assertTrue;
import io.netty.channel.Channel;
  @Test
        .group(group)
    ChannelFuture cf = new Bootstrap()
    LocalAddress addr = new LocalAddress("local");
        new WriteBufferingAndExceptionHandler(new ChannelHandlerAdapter() {});
 * you may not use this file except in compliance with the License.
            assertFalse(handlerAdded.getAndSet(true));
  @Test
import org.junit.rules.Timeout;

    assertThat(chan.pipeline().context(handler)).isNotNull();


    sf.sync();
      fail();
        .group(group)
public class WriteBufferingAndExceptionHandlerTest {
  public void uncaughtExceptionFailuresPropagated() throws Exception {
    server = sf.channel();
      fail();
/*

          }
  private final EventLoop group = new DefaultEventLoop();
    chan.pipeline().fireExceptionCaught(Status.ABORTED.withDescription("zap").asRuntimeException());
      server.close().sync();
  public void handlerRemovedFailuresPropagated() throws Exception {
import io.netty.channel.ChannelPromise;
        .childHandler(new ChannelHandlerAdapter() {})

          }
    chan = cf.channel();
    final WriteBufferingAndExceptionHandler handler =
    }
          public void handlerRemoved(ChannelHandlerContext ctx) {
          @Override
        .register();
        new WriteBufferingAndExceptionHandler(new ChannelHandlerAdapter() {});
    if (chan != null) {
    } catch (Exception e) {
    ChannelFuture sf = new ServerBootstrap()
          }
  }

      @Override
        .group(group)
        });
import io.netty.bootstrap.Bootstrap;
import org.junit.Rule;
    ChannelFuture wf = chan.writeAndFlush(new Object());
    }
        .register();
    } catch (Exception e) {
    ChannelFuture wf = chan.writeAndFlush(new Object());
        .group(group)
        .group(group)
    chan.pipeline().removeFirst();

    try {
import org.junit.rules.DisableOnDebug;
      fail();
 */
        .register();

        .handler(handler)

 * Unless required by applicable law or agreed to in writing, software
import static org.junit.Assert.assertEquals;
 * Copyright 2019 The gRPC Authors
    cf.sync();
        .channel(LocalServerChannel.class)

    server = sf.channel();
    sf.sync();
      assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
      wf.sync();
      assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    chan.connect(addr);
    final AtomicInteger closes = new AtomicInteger();
      fail();

        .channel(LocalServerChannel.class)
    chan.pipeline().fireChannelRead(Unpooled.copiedBuffer(new byte[] {'a'}));
  private Channel chan;
        .childHandler(new ChannelHandlerAdapter() {})
            promise.setSuccess();
import java.util.concurrent.TimeUnit;
    server = sf.channel();
    assertNull(write.get());
import io.netty.bootstrap.ServerBootstrap;
        .handler(handler)
    try {
    chan.connect(addr);
    ChannelFuture wf = chan.writeAndFlush(new Object());
        handler.writeBufferedAndRemove(chan.pipeline().context(handler));
    server = sf.channel();
          @Override
        new WriteBufferingAndExceptionHandler(new ChannelOutboundHandlerAdapter() {
  }
        .bind(addr);
import io.grpc.Status;
    ChannelFuture cf = new Bootstrap()
import io.netty.channel.ChannelOutboundHandlerAdapter;
    chan.connect(addr).sync();
    ChannelFuture cf = new Bootstrap()
    chan.pipeline().fireChannelInactive();
    assertTrue(handlerAdded.get());
 * Tests for {@link WriteBufferingAndExceptionHandler}.
      assertThat(status.getCode()).isEqualTo(Code.INTERNAL);
    ChannelFuture sf = new ServerBootstrap()
        .group(group)

          .contains("Connection closing while performing protocol negotiation");
        .childHandler(new ChannelHandlerAdapter() {})
import org.junit.runner.RunWith;
    chan.connect(addr).sync();
        .channel(LocalChannel.class)
        .channel(LocalServerChannel.class)
  public void uncaughtException_closeAtMostOnce() throws Exception {
        .bind(addr);

          public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
 * You may obtain a copy of the License at
    assertEquals(1, closes.get());
          public void flush(ChannelHandlerContext ctx) throws Exception {
            // Simulates a loop between this handler and the WriteBufferingAndExceptionHandler.
    chan.close();
    ChannelFuture cf = new Bootstrap()
    }
      assertThat(status.getDescription()).contains("zap");
      assertThat(status.getCode()).isEqualTo(Code.ABORTED);
