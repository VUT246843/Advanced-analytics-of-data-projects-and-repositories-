 * The client-side transport typically encapsulating a single connection to a remote
   * least one endpoint responded, but doesn't imply the availability of other endpoints (if there

 * You may obtain a copy of the License at
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
   * remote endpoint may throw {@link UnsupportedOperationException}.
}
import io.grpc.InternalChannelz.SocketStats;
   * invoked using the given executor.
 * eventually be issued on different connections.  All methods on the transport and its callbacks
/*
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
import javax.annotation.concurrent.ThreadSafe;
import io.grpc.MethodDescriptor;
   *
   * completed (either successfully or unsuccessfully).
   * @param method the descriptor of the remote method to be called for this stream.
 * distributed under the License is distributed on an "AS IS" BASIS,
     * Invoked when a ping is acknowledged. The given argument is the round-trip time of the ping,
  /**
   * @param callOptions runtime options of the call
   * <p>Pings are not necessarily sent to the same endpoint, thus a successful ping only means at
     * in nanoseconds.

 * limitations under the License.
 * you may not use this file except in compliance with the License.
      // Using array for tracers instead of a list or composition for better performance.

 *
/**
   *
@ThreadSafe
   * creation fails for any reason, {@link ClientStreamListener#closed} will be called to provide
   */
     * Invoked when a ping fails. The given argument is the cause of the failure.

      ClientStreamTracer[] tracers);
 *
     *
   * A callback that is invoked when the acknowledgement to a {@link #ping} is received. Exactly one
     * @param roundTripTimeNanos the round-trip duration between the ping being sent and the
import io.grpc.Metadata;
import io.grpc.Status;
  /**
     *     acknowledgement received
   * <p>This is an optional method. Transports that do not have any mechanism by which to ping the

   * Creates a new stream for sending messages to a remote end-point.
   *
public interface ClientTransport extends InternalInstrumented<SocketStats> {
   * @param headers to send at the beginning of the call
  interface PingCallback {
import java.util.concurrent.Executor;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2016 The gRPC Authors
     */
import io.grpc.CallOptions;
   */
   *
 *

   * <p>This method is called under the {@link io.grpc.Context} of the {@link io.grpc.ClientCall}.
   *        the load balancer's pick result and otherwise is a no-op tracer.
   * of the two methods should be called per {@link #ping}.
  ClientStream newStream(
   * is any).
   *
  // TODO(nmittler): Consider also throwing for stopping.
 */
    void onSuccess(long roundTripTimeNanos);
  /**
import io.grpc.InternalInstrumented;
 * Unless required by applicable law or agreed to in writing, software

   */
    void onFailure(Status cause);
package io.grpc.internal;
   * @return the newly created stream.
   * <p>This method returns immediately and does not wait for any validation of the request. If
 * are expected to execute quickly.
     */

    /**
    /**
     * @param cause the cause of the ping failure
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  void ping(PingCallback callback, Executor executor);
   * the error information. Any sent messages for this stream will be buffered until creation has
     *
   * Pings a remote endpoint. When an acknowledgement is received, the given callback will be
 */
import io.grpc.ClientStreamTracer;
 * server. However, streams created before the client has discovered any server address may
   * @param tracers a non-empty array of tracers. The last element in it is reserved to be set by
