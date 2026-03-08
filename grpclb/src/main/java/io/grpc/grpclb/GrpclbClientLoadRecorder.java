 *
    private volatile boolean headersSent;
      }

    callsStartedUpdater.getAndIncrement(this);
  }
   * Generate the report with the data recorded this LB stream since the last report.
import java.util.Map;
  ClientStats generateLoadReport() {
      callsFinishedKnownReceivedUpdater =
  @SuppressWarnings("unused")
    for (Map.Entry<String, LongHolder> entry : localCallsDroppedPerToken.entrySet()) {
import com.google.protobuf.util.Timestamps;
  private static final AtomicLongFieldUpdater<GrpclbClientLoadRecorder> callsFinishedUpdater =
  private static final AtomicLongFieldUpdater<GrpclbClientLoadRecorder> callsStartedUpdater =
import io.grpc.Metadata;

      holder.num++;

    this.time = checkNotNull(time, "time provider");
  private Map<String, LongHolder> callsDroppedPerToken = new HashMap<>(1);
final class GrpclbClientLoadRecorder extends ClientStreamTracer.Factory {
  }
import javax.annotation.concurrent.ThreadSafe;
  GrpclbClientLoadRecorder(TimeProvider time) {
  private static final AtomicLongFieldUpdater<GrpclbClientLoadRecorder> callsFailedToSendUpdater =
 * span of an LB stream with the remote load-balancer.
      headersSent = true;
    }
      }
  private static final AtomicLongFieldUpdater<GrpclbClientLoadRecorder>
        .setNumCallsStarted(callsStartedUpdater.getAndSet(this, 0))
import java.util.HashMap;
/*

 * You may obtain a copy of the License at
 *
      AtomicLongFieldUpdater.newUpdater(GrpclbClientLoadRecorder.class, "callsStarted");
    synchronized (this) {
    @Override

import io.grpc.Status;
    }
  @Override
    synchronized (this) {
    public void inboundMessage(int seqNo) {
  private static final class LongHolder {

import java.util.Collections;
        callsDroppedPerToken.put(token, (holder = new LongHolder()));
      }
      if ((holder = callsDroppedPerToken.get(token)) == null) {
  // Specific finish types
    public void streamClosed(Status status) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ClientStreamTracer;

              .build());
   */
  }
    }
}

        .setNumCallsFinishedKnownReceived(callsFinishedKnownReceivedUpdater.getAndSet(this, 0));
 *
          ClientStatsPerToken.newBuilder()
    @Override
              GrpclbClientLoadRecorder.class, "callsFinishedKnownReceived");
  /**
          AtomicLongFieldUpdater.newUpdater(
  @SuppressWarnings("unused")
    return new StreamTracer();
 * See the License for the specific language governing permissions and
        callsFailedToSendUpdater.getAndIncrement(GrpclbClientLoadRecorder.this);
import io.grpc.internal.TimeProvider;
        callsDroppedPerToken = new HashMap<>(localCallsDroppedPerToken.size());
import io.grpc.lb.v1.ClientStatsPerToken;

  }
    }
  public ClientStreamTracer newClientStreamTracer(

  private volatile long callsFinishedKnownReceived;
      AtomicLongFieldUpdater.newUpdater(GrpclbClientLoadRecorder.class, "callsFailedToSend");

import io.grpc.lb.v1.ClientStats;
  }
    public void inboundHeaders() {

    return statsBuilder.build();
      anythingReceived = true;
  private final TimeProvider time;
@ThreadSafe
      }
 * Copyright 2017 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
        .setTimestamp(Timestamps.fromNanos(time.currentTimeNanos()))
  @SuppressWarnings("unused")
      ClientStreamTracer.StreamInfo info, Metadata headers) {

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
  @SuppressWarnings("unused")
  private volatile long callsStarted;
    private volatile boolean anythingReceived;
      if (anythingReceived) {
/**

 */
      callsFinishedUpdater.getAndIncrement(GrpclbClientLoadRecorder.this);
package io.grpc.grpclb;

 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
  private volatile long callsFinished;
  }
   * Records that a request has been dropped as instructed by the remote balancer.
    long num;
              .setNumCalls(entry.getValue().num)


    ClientStats.Builder statsBuilder =
      AtomicLongFieldUpdater.newUpdater(GrpclbClientLoadRecorder.class, "callsFinished");
        localCallsDroppedPerToken = callsDroppedPerToken;
        callsFinishedKnownReceivedUpdater.getAndIncrement(GrpclbClientLoadRecorder.this);
 * you may not use this file except in compliance with the License.
      statsBuilder.addCallsFinishedWithDrop(
    Map<String, LongHolder> localCallsDroppedPerToken = Collections.emptyMap();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    callsFinishedUpdater.getAndIncrement(this);
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
 * Record and aggregate client-side load data for GRPCLB.  This records load occurred during the
    callsStartedUpdater.getAndIncrement(this);
  @GuardedBy("this")
              .setLoadBalanceToken(entry.getKey())
        .setNumCallsFinished(callsFinishedUpdater.getAndSet(this, 0))

      if (!callsDroppedPerToken.isEmpty()) {
    }
    public void outboundHeaders() {
    @Override
import com.google.errorprone.annotations.concurrent.GuardedBy;
      LongHolder holder;
 */
      anythingReceived = true;
  private volatile long callsFailedToSend;
        ClientStats.newBuilder()
  private class StreamTracer extends ClientStreamTracer {
        .setNumCallsFinishedWithClientFailedToSend(callsFailedToSendUpdater.getAndSet(this, 0))
  /**
import static com.google.common.base.Preconditions.checkNotNull;
      if (!headersSent) {
    @Override
    }
  void recordDroppedRequest(String token) {

    }
