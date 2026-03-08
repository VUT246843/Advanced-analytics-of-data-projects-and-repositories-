  protected final int softLimitHeaderListSize;
      int delta = initialConnectionWindow - currentSize;
    // Only used in testing
      return true;
 *
      // Need to double the data here to account for targetWindow being set to twice the data below
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
        elapsedTime = 1;
 * Base class for all Netty gRPC handlers. This class standardizes exception handling (always
    }
  }
 * Copyright 2015 The gRPC Authors
    }
      return pinging;
   */
      lastTargetWindow = targetWindow;
    }
      setDataSizeSincePing(dataSize);
    private int pingFrequencyMultiplier;
   * Sends initial connection window to the remote endpoint if necessary.


    public void updateWindow() throws Http2Exception {
      pinging = pingOut;
      int dataForCheck = getDataSincePing() + dataLength + paddingLength;
      // causes us to send a ping one data packet earlier, but makes startup faster if there are
      // responsible for storing the appropriate status and shutting down the connection.
      int currentWindow = fc.initialWindowSize(connection().connectionStream());
        lastTargetWindow =
  }
import io.netty.channel.ChannelHandlerContext;
    @VisibleForTesting

    // During a graceful shutdown, wait until all streams are closed.
      long bandwidth = (getDataSincePing() * TimeUnit.SECONDS.toNanos(1)) / elapsedTime;
  private final FlowControlPinger flowControlPing;
      }
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
    private int lastTargetWindow;
  private void sendInitialConnectionWindow() throws Http2Exception {

      PingLimiter pingLimiter,
  private boolean initialWindowSent = false;
    public FlowControlPinger(PingLimiter pingLimiter) {
  private static final long GRACEFUL_SHUTDOWN_NO_TIMEOUT = -1;
import io.netty.handler.codec.http2.Http2LocalFlowController;
    return ctx;
    this.autoTuneFlowControlOn = autoFlowControl;
      // small packets before big ones.
  }
        sendPing(ctx());
    sendInitialConnectionWindow();
      int targetWindow = Math.min(getDataSincePing() * 2, MAX_WINDOW_SIZE);

    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    private int pingCount;
package io.grpc.netty;
  protected final int maxHeaderListSize;
      fc.incrementWindowSize(connection().connectionStream(), increase);

    boolean isPingAllowed();

import io.netty.handler.codec.http2.Http2Settings;


      }
        return;
  @VisibleForTesting
    }
import com.google.common.annotations.VisibleForTesting;
      lastBandwidth = bandwidth;
      pingFrequencyMultiplier = 1;

    public void onDataRead(int dataLength, int paddingLength) {
    @VisibleForTesting
      this.pingLimiter = pingLimiter;
    }
      Preconditions.checkNotNull(pingLimiter, "pingLimiter");
  }
    gracefulShutdownTimeoutMillis(GRACEFUL_SHUTDOWN_NO_TIMEOUT);
      ChannelLogger negotiationLogger,
 */
    }
      return pingReturn;
    private int pingReturn;
  }
      decoder().flowController().incrementWindowSize(connectionStream, delta);
      if (!autoTuneFlowControlOn) {
    return flowControlPing;

      return BDP_MEASUREMENT_PING;
    @Override public boolean isPingAllowed() {

  public final void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
  /**

    @VisibleForTesting
      if (!autoTuneFlowControlOn) {

    int getPingReturn() {
      // added at the end of this method, so will be available in the next check.  This at worst
      long elapsedTime = (ticker.read() - lastPingTime);
   */
  private static final class AllowPingLimiter implements PingLimiter {
    int getPingCount() {
    }
    private void setPinging(boolean pingOut) {
      Http2Settings settings = new Http2Settings();
      super.exceptionCaught(ctx, cause);
 * Unless required by applicable law or agreed to in writing, software
      lastPingTime = ticker.read();
      Http2LocalFlowController fc = decoder().flowController();
      Http2Settings initialSettings,

      Http2ConnectionDecoder decoder,
      pingReturn++;
  }
    int getDataSincePing() {
    if (pingLimiter == null) {

   * Class for handling flow control pinging and flow control window updates as necessary.
import io.grpc.ChannelLogger;

    super.handlerAdded(ctx);

  private static final long BDP_MEASUREMENT_PING = 1234;

      }


      }


      return dataSizeSincePing;
 * Licensed under the Apache License, Version 2.0 (the "License");
    this.flowControlPing = new FlowControlPinger(pingLimiter);
    }
  final class FlowControlPinger {
    private void sendPing(ChannelHandlerContext ctx) {

  }
      ctx.flush();
import io.netty.handler.codec.http2.Http2Exception;
    private void setDataSizeSincePing(int dataSize) {
  private boolean autoTuneFlowControlOn;
      boolean autoFlowControl,
    this.initialConnectionWindow = initialSettings.initialWindowSize() == null ? -1 :
    } else {
    }
/**
    public static final int MAX_BACKOFF = 10;
      int currentSize = connection().local().flowController().windowSize(connectionStream);

    @VisibleForTesting
    autoTuneFlowControlOn = isOn;

    private void incrementDataSincePing(int increase) {
      lastPingTime = ticker.read() ;
  @Override
  private ChannelHandlerContext ctx;
  public interface PingLimiter {
    private boolean pinging;
    if (!initialWindowSent && ctx.channel().isActive()) {
    if (embedded == null) {
      initialWindowSent = true;
    this.softLimitHeaderListSize = softLimitHeaderListSize;
    }

    public long payload() {

    sendInitialConnectionWindow();
import com.google.common.base.Preconditions;
    super.channelActive(ctx);
    }
  @VisibleForTesting
 * distributed under the License is distributed on an "AS IS" BASIS,
      settings.initialWindowSize(targetWindow);
  private final Ticker ticker;
      if (!isPinging() && pingLimiter.isPingAllowed()

    private long lastBandwidth; // bytes per nanosecond
      if (lastTargetWindow == 0) {
      pingFrequencyMultiplier = 0; // react quickly when size is changing
  }
      setPinging(false);

/*
      if (bandwidth <= lastBandwidth || targetWindow <= currentWindow) {

    private static final int MAX_WINDOW_SIZE = 8 * 1024 * 1024;
 * See the License for the specific language governing permissions and
        return;
    this.maxHeaderListSize = maxHeaderListSize;
  /** Controls whether PINGs like those for BDP are permitted to be sent at the current time. */
    }
abstract class AbstractNettyHandler extends GrpcHttp2ConnectionHandler {

  }
          && dataForCheck * 2 >= lastTargetWindow * pingFrequencyMultiplier) {
      incrementDataSincePing(dataLength + paddingLength);
        initialSettings.initialWindowSize();
      // There was no embedded Http2Exception, assume it's a connection error. Subclasses are

    }
    // Extract the connection window from the settings if it was set.
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http2.Http2ConnectionDecoder;

      setDataSizeSincePing(currentSize + increase);
import java.util.concurrent.TimeUnit;
 */
  public void handlerAdded(ChannelHandlerContext ctx) throws Exception {

        setPinging(true);
      ChannelPromise channelUnused,
  AbstractNettyHandler(
  protected static final int MIN_ALLOCATED_CHUNK = 16 * 1024;
 * limitations under the License.
      Http2ConnectionEncoder encoder,
    Http2Exception embedded = getEmbeddedHttp2Exception(cause);
    private int dataSizeSincePing;
    }
  void setAutoTuneFlowControl(boolean isOn) {
    // Sends connection preface if we haven't already.
  public void channelActive(ChannelHandlerContext ctx) throws Exception {
import static io.netty.handler.codec.http2.Http2CodecUtil.getEmbeddedHttp2Exception;

      dataSizeSincePing = dataSize;
  @Override
 * you may not use this file except in compliance with the License.
import static com.google.common.base.Preconditions.checkNotNull;
  protected final ChannelHandlerContext ctx() {

import io.netty.handler.codec.http2.Http2Stream;
 * You may obtain a copy of the License at
      int currentSize = getDataSincePing();
      Ticker ticker,
import com.google.common.base.Ticker;

    }
      // Note that we are double counting around the ping initiation as the current data will be
      Http2Stream connectionStream = connection().connectionStream();

      return MAX_WINDOW_SIZE;
 *
      int softLimitHeaderListSize) {
      encoder().writePing(ctx, false, BDP_MEASUREMENT_PING, ctx.newPromise());
  }
      pingLimiter = new AllowPingLimiter();
      onError(ctx, /* outbound= */ false, cause);
      fc.initialWindowSize(targetWindow);
      frameWriter().writeSettings(ctx(), settings, ctx().newPromise());
      int maxHeaderListSize,
    void setDataSizeAndSincePing(int dataSize) {
        pingFrequencyMultiplier = Math.min(pingFrequencyMultiplier + 1, MAX_BACKOFF);
    this.ctx = ctx;
      setDataSizeSincePing(0);
    super(channelUnused, decoder, encoder, initialSettings, negotiationLogger);
            decoder().flowController().initialWindowSize(connection().connectionStream());
    }
  FlowControlPinger flowControlPing() {
    // Sends the connection preface if we haven't already.
      int increase = targetWindow - currentWindow;
    private long lastPingTime;
}
      // Calculate new window size by doubling the observed BDP, but cap at max window
  }
    public int maxWindow() {
    }
 *
    private final PingLimiter pingLimiter;
        return;

      return pingCount;
      pingCount++;
 * shutdown the connection) as well as sending the initial connection window at startup.
  /**
      }
    private boolean isPinging() {
      if (elapsedTime == 0) {
      }

    this.ticker = checkNotNull(ticker, "ticker");
  private final int initialConnectionWindow;
