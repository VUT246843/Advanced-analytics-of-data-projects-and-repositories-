
    public void onError(Throwable t) {
    // bdpPing variations.
        .addResponseParameters(ResponseParameters.newBuilder().setSize(streamSize / 16))
import io.grpc.netty.InternalProtocolNegotiators;
  }
import org.junit.runner.RunWith;
        NettyServerBuilder
   * Resets client/server and their flow control windows.
    }
import io.grpc.Server;

    @Override

    StreamingOutputCallRequest.Builder builder = StreamingOutputCallRequest.newBuilder()
    serverPort = server.getPort();
    proxy.start();
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.netty.InternalNettyChannelBuilder;
    proxy.start();
 * See the License for the specific language governing permissions and
    try {
      return lastWindow;
      }

  }
  public void smallBdp() throws InterruptedException, IOException {
    if (proxy != null) {
      = new CapturingProtocolNegotiationFactory();
 * Copyright 2016 The gRPC Authors
      @Override
      throw new RuntimeException(e);

import org.junit.Before;
  // in milliseconds
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Main testing method. Streams 2 MB of data from a server and records the final window and
    // (one extra update causes a 2x difference and one missed update causes a .5x difference)
  /**
        .addResponseParameters(ResponseParameters.newBuilder().setSize(streamSize / 4))

  private static final int MED_LAT = 10;
import org.junit.After;
    proxy = new TrafficControlProxy(serverPort, HIGH_BAND, MED_LAT, TimeUnit.MILLISECONDS);
    NettyChannelBuilder channelBuilder =

        .addResponseParameters(ResponseParameters.newBuilder().setSize(streamSize / 2));
    private class CapturingProtocolNegotiator implements ProtocolNegotiator {
    }
import io.grpc.ManagedChannel;

            .negotiationType(NegotiationType.PLAINTEXT);
import static org.junit.Assert.assertTrue;
    channel = channelBuilder.build();
  @Test

      public void close() {
    public int waitFor(long duration, TimeUnit unit) throws InterruptedException {
    proxy = new TrafficControlProxy(serverPort, LOW_BAND, MED_LAT, TimeUnit.MILLISECONDS);
      expectedWindow = window;
    assertTrue("Window was " + lastWindow + " expecting " + expectedWindow,
  public void endTest() throws IOException {
      }
      Http2Stream connectionStream = grpcHandler.connection().connectionStream();
      server = builder.build().start();
    assertTrue("Window was " + lastWindow + " expecting " + expectedWindow,
    // deal with cases that either don't cause a window update or hit max window
  }
      latch.countDown();
import io.grpc.stub.StreamObserver;
  public void largeBdp() throws InterruptedException, IOException {
  @Before
  private int serverPort;
@RunWith(JUnit4.class)
   * Simple stream observer to measure elapsed time of the call.

import io.grpc.testing.integration.Messages.ResponseParameters;
    @Override
            .initialFlowControlWindow(clientFlowControlWindow)
   */
    proxy.start();
  }
 * You may obtain a copy of the License at
    }
  @Ignore("enable once 2 pings between data is no longer necessary")
      throw new RuntimeException(t);
    }
    }
  private static final int TINY_WINDOW = 1;
    startServer(REGULAR_WINDOW);
  private static final int REGULAR_WINDOW = 64 * 1024;
    boolean wasCompleted;
        }
 * you may not use this file except in compliance with the License.
    proxyPort = proxy.getPort();
  /**
  private static final int HIGH_BAND = 30 * 1024 * 1024;
        return delegate.scheme();
    createAndStartChannel(REGULAR_WINDOW);
        AtomicReference<GrpcHttp2ConnectionHandler> grpcHandlerRef, long window) {


        NettyChannelBuilder
 * limitations under the License.
  private TrafficControlProxy proxy;
    public ProtocolNegotiator buildProtocolNegotiator() {
    public void onCompleted() {
        delegate.close();
      this.grpcHandlerRef = grpcHandlerRef;
import java.net.InetSocketAddress;
import io.grpc.testing.integration.Messages.StreamingOutputCallRequest;

        new TestServiceImpl(Executors.newScheduledThreadPool(2)),
   */
    ServerBuilder<?> builder =
    int lastWindow;


    }


    createAndStartChannel(TINY_WINDOW);
        expectedWindow < 2 * lastWindow);
          if (wasCompleted) {
      latch.countDown();
  // in bytes
    builder.addService(ServerInterceptors.intercept(

  }
    InternalNettyChannelBuilder.setProtocolNegotiatorFactory(channelBuilder, capturingPnFactory);
      proxy.shutDown();
import io.grpc.netty.GrpcHttp2ConnectionHandler;
  private static final int LOW_BAND = 2 * 1024 * 1024;
import io.netty.util.AsciiString;
    doTest(HIGH_BAND, MED_LAT);
    createAndStartChannel(REGULAR_WINDOW);
}
/*

 * distributed under the License is distributed on an "AS IS" BASIS,
  @After
  }
    @Override

          lastWindow = curWindow;
    // Range looks large, but this allows for only one extra/missed window update plus
    TestServiceGrpc.TestServiceStub stub = TestServiceGrpc.newStub(channel);
  private static class TestStreamObserver implements StreamObserver<StreamingOutputCallResponse> {
      channel.shutdownNow();
    proxy = new TrafficControlProxy(serverPort, HIGH_BAND, MED_LAT, TimeUnit.MILLISECONDS);
        } else if (!wasCompleted) {
        if (curWindow >= expectedWindow) {
import java.util.concurrent.Executors;
 *
    if (channel != null) {
import org.junit.Ignore;

        return delegate.newHandler(grpcHandler);

    int lastWindow = observer.waitFor(5, TimeUnit.SECONDS);
    final long expectedWindow;
import java.util.concurrent.TimeUnit;
    final CountDownLatch latch = new CountDownLatch(1);
   */
    server.shutdownNow();
  }
import com.google.common.collect.ImmutableList;
  private int proxyPort;
    @Override
  @Test
import io.grpc.netty.InternalNettyChannelBuilder.ProtocolNegotiatorFactory;
            .forAddress(new InetSocketAddress("localhost", proxyPort))
  private Server server;
 */
import io.grpc.netty.NettyServerBuilder;
    StreamingOutputCallRequest request = builder.build();
import java.io.IOException;

  private static final int MAX_WINDOW = 8 * 1024 * 1024;
  }

import io.netty.channel.ChannelHandler;
        .addResponseParameters(ResponseParameters.newBuilder().setSize(streamSize / 16))
      public AsciiString scheme() {
        ImmutableList.<ServerInterceptor>of()));


    AtomicReference<GrpcHttp2ConnectionHandler> grpcHandlerRef = new AtomicReference<>();

      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
          wasCompleted = true;
    final AtomicReference<GrpcHttp2ConnectionHandler> grpcHandlerRef;
        .addResponseParameters(ResponseParameters.newBuilder().setSize(streamSize / 8))
  /**
    int streamSize = 1 * 1024 * 1024;

import java.util.concurrent.CountDownLatch;
    public TestStreamObserver(

   * average bandwidth usage.

      return new CapturingProtocolNegotiator();

import io.grpc.ServerInterceptors;
  public void verySmallWindowMakesProgress() throws InterruptedException, IOException {

    }
            return;
      latch.await(duration, unit);
      }
    proxyPort = proxy.getPort();
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
    doTest(HIGH_BAND, MED_LAT);
          onCompleted();
            .forAddress(new InetSocketAddress("localhost", 0))
import org.junit.Test;
    expectedWindow = Math.min(MAX_WINDOW, Math.max(expectedWindow, REGULAR_WINDOW));
  public void initTest() {
  private void startServer(int serverFlowControlWindow) {
import io.grpc.netty.NegotiationType;
    TestStreamObserver observer =
import io.grpc.ServerBuilder;
      int curWindow = grpcHandler.decoder().flowController().initialWindowSize(connectionStream);
import io.netty.handler.codec.http2.Http2Stream;
        lastWindow < 2.2 * expectedWindow);

package io.grpc.testing.integration;
        new TestStreamObserver(capturingPnFactory.grpcHandlerRef, expectedWindow);
  // in bytes
  }
 *
 * Unless required by applicable law or agreed to in writing, software
      synchronized (this) {
      @Override

            .initialFlowControlWindow(serverFlowControlWindow);
        CapturingProtocolNegotiationFactory.this.grpcHandlerRef.set(grpcHandler);
          }
  }
import org.junit.runners.JUnit4;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.atomic.AtomicReference;
    long expectedWindow = latency * (bandwidth / TimeUnit.SECONDS.toMillis(1));
import io.grpc.ServerInterceptor;
      GrpcHttp2ConnectionHandler grpcHandler = grpcHandlerRef.get();
  private ManagedChannel channel;
public class NettyFlowControlTest {
      }
    public void onNext(StreamingOutputCallResponse value) {
    } catch (IOException e) {
    proxyPort = proxy.getPort();

      @Override
    doTest(LOW_BAND, MED_LAT);
  private void doTest(int bandwidth, int latency) throws InterruptedException {
  private void createAndStartChannel(int clientFlowControlWindow) {
 *
  private static class CapturingProtocolNegotiationFactory implements ProtocolNegotiatorFactory {
    }

    stub.streamingOutputCall(request, observer);
          lastWindow = curWindow;

  @Test
import io.grpc.testing.integration.Messages.StreamingOutputCallResponse;
    }
    }
  private final CapturingProtocolNegotiationFactory capturingPnFactory
      final ProtocolNegotiator delegate = InternalProtocolNegotiators.plaintext();
import io.grpc.netty.NettyChannelBuilder;
