
        lastMessageSentTimeNanos,
    } else {
        lastMessageReceivedTimeNanos,
      return;
  private FlowControlReader flowControlWindowReader;
   */
  private long streamsStarted;
        flowControlWindowReader == null ? -1 : flowControlWindowReader.read().remoteBytes;

 * See the License for the specific language governing permissions and
    long localFlowControlWindow =
  private long lastRemoteStreamCreatedTimeNanos;
}
  public void setFlowControlWindowReader(FlowControlReader flowControlWindowReader) {
    private final TimeProvider timeProvider;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void reportLocalStreamStarted() {
 * Unless required by applicable law or agreed to in writing, software
  public TransportTracer() {
   * Reports that a message was successfully received. This method is thread safe.
      this.timeProvider = timeProvider;
    FlowControlWindows read();
  private long streamsFailed;
  private long lastLocalStreamCreatedTimeNanos;
import com.google.common.annotations.VisibleForTesting;
    if (numMessages == 0) {
 * You may obtain a copy of the License at


    keepAlivesSent++;
    }
 *
    public TransportTracer create() {
  }

        messagesReceived.value(),
        flowControlWindowReader == null ? -1 : flowControlWindowReader.read().localBytes;
  private long lastMessageSentTimeNanos;
    public final long localBytes;

    lastRemoteStreamCreatedTimeNanos = timeProvider.currentTimeNanos();
    lastMessageSentTimeNanos = timeProvider.currentTimeNanos();
 */
        messagesSent,
      return new TransportTracer(timeProvider);
    streamsStarted++;
    messagesReceived.add(1);
  // deframing happens on the application thread, and there's no easy way to avoid synchronization

import static io.grpc.internal.TimeProvider.SYSTEM_TIME_PROVIDER;
   */
 *
package io.grpc.internal;

  public void reportMessageSent(int numMessages) {
   */
  public interface FlowControlReader {
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Registers a {@link FlowControlReader} that can be used to read the local and remote flow

  private static final Factory DEFAULT_FACTORY = new Factory(SYSTEM_TIME_PROVIDER);
  private TransportTracer(TimeProvider timeProvider) {
   */
  }
   * Called by the server to report a stream has started.
  }
  }
  }
  public void reportStreamClosed(boolean success) {
/*
    }
  public void reportRemoteStreamStarted() {

import io.grpc.InternalChannelz.TransportStats;
        localFlowControlWindow,
  /**
  public static Factory getDefaultFactory() {

   * Reports that some messages were successfully sent. {@code numMessages} must be at least 0.
  }
    public final long remoteBytes;
    messagesSent += numMessages;
    this.timeProvider = SYSTEM_TIME_PROVIDER;
 *
    this.timeProvider = timeProvider;
  }



    lastLocalStreamCreatedTimeNanos = timeProvider.currentTimeNanos();
  /**
/**
      streamsSucceeded++;
  }
   * An interface for reading the local and remote flow control windows of the transport.
        lastLocalStreamCreatedTimeNanos,
  private long messagesSent;
        keepAlivesSent,
    lastMessageReceivedTimeNanos = timeProvider.currentTimeNanos();
 * limitations under the License.
        streamsFailed,
 * A class for gathering statistics about a transport. This is an experimental feature.
        remoteFlowControlWindow);
  private long keepAlivesSent;
  }


 *     http://www.apache.org/licenses/LICENSE-2.0
   * Reports that a keep alive message was sent.
   * Returns a read only set of current stats.
  }
   * control window sizes.
    public FlowControlWindows(long localBytes, long remoteBytes) {
    if (success) {
   */
 * Can only be called from the transport thread unless otherwise noted.
  /**
  /**
  }
 * Copyright 2017 The gRPC Authors
    streamsStarted++;
   */
  }
  public void reportMessageReceived() {
public final class TransportTracer {
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");



   * A container that holds the local and remote flow control window sizes.
    return DEFAULT_FACTORY;
  public static final class Factory {
  private volatile long lastMessageReceivedTimeNanos;
      this.localBytes = localBytes;
  /**
  private final TimeProvider timeProvider;
  public TransportStats getStats() {
    }
  /**
   */

        streamsSucceeded,
import com.google.common.base.Preconditions;
   * Reports that a stream closed with the specified Status.
    return new TransportStats(
   */
  public static final class FlowControlWindows {
    }
        streamsStarted,
   * Called by the client to report a stream has started.

   */
    long remoteFlowControlWindow =
  private final LongCounter messagesReceived = LongCounterFactory.create();
  /**

    }
  /**
   */

      streamsFailed++;
  }
    @VisibleForTesting
  /**
  private long streamsSucceeded;
    this.flowControlWindowReader = Preconditions.checkNotNull(flowControlWindowReader);
 */
      this.remoteBytes = remoteBytes;
  public void reportKeepAliveSent() {
        lastRemoteStreamCreatedTimeNanos,
    public Factory(TimeProvider timeProvider) {
