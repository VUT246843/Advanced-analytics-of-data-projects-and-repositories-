
     */

  /**
   * Callbacks for consuming incoming RPC messages.
 *
    public void onReady() {}
   *     headers have already been sent
  public Attributes getAttributes() {
 * Copyright 2014 The gRPC Authors

   * {@link CompressorRegistry}.  Default gRPC servers support the "gzip" compressor.
   * result in excessive buffering within the call.
  public SecurityLevel getSecurityLevel() {
   * is complete. The call implementation will need additional time to complete the RPC and during
   * <p>This abstract class's implementation always returns {@code true}. Implementations generally
     * {@link #sendMessage}) without requiring excessive buffering internally. This event is
   * <p>It is safe to call this even if the client does not support the compression format chosen.

   *
   * Returns properties of a single call.
   * <p>This method is safe to call from multiple threads without external synchronization.
   * @return non-{@code null} Attributes container
   * <p>This method may safely be called concurrently from multiple threads.
   * <p>If {@code false}, {@link Listener#onReady()} will be called after {@code isReady()}
     * However, the client is not guaranteed to have received all messages.
 *
 *
   * similar.
    // noop
   *
   * Gets the authority this call is addressed to.
  /**

   */
   * Enables per-message compression, if an encoding type has been negotiated.  If no message
 *
   * This can be approximated by looking for the SSLSession, but that doesn't work for ALTS and
   *
   */
   */
    /**
   * but may not have any effect if compression is not enabled on the call.
   * without requiring excessive buffering internally. This event is
   *
   * @return the authority string. {@code null} if not available.
   * Cancellations can be caused by timeouts, explicit cancel by client, network errors, and
   *
 * @param <RespT> parsed type of response message.
   * The {@link MethodDescriptor} for the call.
   * <p>Servers use this mechanism to provide back-pressure to the client for flow-control.
   * <p>Since {@link Metadata} is not thread-safe, the caller must not access (read or write) {@code
import javax.annotation.Nullable;
   * calling this method again.
     * since the client will not process any further messages. Cancellations can be caused by

public abstract class ServerCall<ReqT, RespT> {
   */
     *
   * notification should be expected, independent of {@code status}. Otherwise {@link
  public abstract void sendHeaders(Metadata headers);
 * Applications are expected to utilize normal messages for such signals, as a response
   * this time the client is still able to cancel the request or a network error might cause the
   * to avoid leaking inappropriate state (e.g., clearing the ThreadLocal before returning).
   * <p>This method implies the caller completed processing the RPC, but it does not imply the RPC
  /**

   *
  /**
   * {@link Listener#onComplete} or {@link Listener#onCancel} instead. This method is not
   * headers} after this point.
     * @param message a received request message.
    /**
   * {@link #isReady()} will return false. A call may ignore this property if
   *
   * Returns {@code true} when the call is cancelled and the server is encouraged to abort
     * messages.
    /**
   * transitions to {@code true}.
  }
 * You may obtain a copy of the License at
  // TODO(ejona86): We need to decide what to do in the case of server closing with non-cancellation
   * <p>Determining the level of security offered by the transport for RPCs on server-side.
   * Send a response message. Messages are the primary form of communication associated with

   * @param numMessages the requested number of messages to be delivered to the listener.
}
    return SecurityLevel.NONE;
   * @param headers metadata to send prior to any response body.
     * The call was cancelled and the server is encouraged to abort processing to save resources,
   * processing to save resources, since the client will not be processing any further methods.
 */
  /**

   *
   * just a suggestion and the application is free to ignore it, however doing so may
 * limitations under the License.
/*

   * A hint to the call that specifies how many bytes must be queued before
    return true;
 *
   */
     *
 * you may not use this file except in compliance with the License.
  /**
   * @throws IllegalStateException if {@code close} has been called, a message has been sent, or
  @Nullable
   * RPC to fail. If you wish to know when the call is actually completed/closed, you have to use
   * interleave calls to multiple instances, so implementations using ThreadLocals must be careful
    public void onHalfClose() {}
 * <p>Headers must be sent before any messages, which must be sent before closing.
   *
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
     */
   * override the method.
  public void setMessageCompression(boolean enabled) {
 * Unless required by applicable law or agreed to in writing, software
   * close, which is guaranteed before completion.
   * Close the call with the provided status. No further sending or receiving will occur. If {@link
   */
  public boolean isReady() {
   * @param compressor the name of the compressor to use.
 * <p>DO NOT MOCK: Use InProcessTransport and make a fake server instead.
    // noop
   * {@link Listener#onMessage(Object)}. Once {@code numMessages} have been delivered
     * <em>another</em> {@code onReady()} callback.
   *
    return null;
  /**
   * <p>Any contexts are guaranteed to arrive before any messages, which are guaranteed before half
     * The call is considered complete and {@link #onCancel} is guaranteed not to be called.
   * no further request messages will be delivered until more messages are requested by
   * <p>Attributes originate from the transport and can be altered by {@link ServerTransportFilter}.
package io.grpc;

   * Sets the compression algorithm for this call.  This compression is utilized for sending.  If
     * timeouts, explicit cancellation by the client, network errors, etc.
   */
   * Returns the level of security guarantee in communications
   * @param numBytes The number of bytes that must be queued. Must be a

   *
  /**
  /**

  public abstract void request(int numMessages);
   * unsupported. This may only be set before any messages are sent.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0

   *
   */
  }
    return Attributes.EMPTY;
   * Listener#onCancel} has been or will be called.
 * Licensed under the Apache License, Version 2.0 (the "License");
   * <p>Implementations are free to block for extended periods of time. Implementations are not
   * @throws IllegalStateException if call is already {@code close}d

   *
   * @throws IllegalArgumentException if the compressor name can not be found.
 * See the License for the specific language governing permissions and
 * @param <ReqT> parsed type of request message.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    checkArgument(numBytes > 0, "numBytes must be positive: %s", numBytes);
  public String getAuthority() {
  /**
     * <p>Because there is a processing delay to deliver this notification, it is possible for
     * <p>There will be no further callbacks for the call.

     */

  }
   * necessarily invoked when Listener.onCancel() is called.
   *
   *
 * but applications may use it directly if they need to.
  public abstract boolean isCancelled();
   * The implementation will handle negotiation with the client and may fall back to no compression.
   */
   *                 positive integer.
   *
    /**
     * The client completed all message sending. However, the call may still be cancelled.
 * request-response even though this is the most common pattern. Calls may stream any number of
 *
   * Requests up to the given number of messages from the call to be delivered to
   * @param message response message.
     */
  /**
     * <p>There will be no further callbacks for the call.
 * requests and responses. This API is generally intended for use by generated handlers,
   *
  public abstract MethodDescriptor<ReqT, RespT> getMethodDescriptor();
     * This indicates that the call may now be capable of sending additional messages (via
   * only be called once and cannot be called after calls to {@link #sendMessage} or {@link #close}.
   * the server does not support the compression algorithm, the call will fail.  This method may
   *
  /**


   * maybe some future TLS approaches. May return a lower security level when it cannot be
   * only be called before {@link #sendHeaders}.  The compressor to use will be looked up in the
   */
   * encoding has been negotiated, this is a no-op. By default per-message compression is enabled,
  /**
   *
    public void onComplete() {}
   */
 * naturally acknowledges its request.
  public abstract void sendMessage(RespT message);
 */
     * {@code true}. If {@code isReady() == false} the normal expectations apply, so there would be
   * an instance from multiple threads, but only one call simultaneously. A single thread may
    /**
 * distributed under the License is distributed on an "AS IS" BASIS,
   *
 * <p>Methods are guaranteed to be non-blocking. Implementations are not required to be thread-safe.
  @Grpc.TransportAttr
   */
  public void setOnReadyThreshold(int numBytes) {
   * Send response header metadata prior to sending a response message. This method may
   * <p>Since {@link Metadata} is not thread-safe, the caller must not access (read or write) {@code
     * notifications by checking {@code isReady()}'s current value instead of assuming it is now
  }
   * determined precisely.

  /**
     * A request message has been received. For streaming calls, there may be zero or more request
   *
   * Status#isOk} is {@code false}, then the call is said to have failed.
   * trailers} after this point.
  // a case then we either get to generate a half close or purposefully omit it.
     */
     *
   * If {@code true}, indicates that the call is capable of sending additional messages
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4692")

 *

   * required to be thread-safe, but they must not be thread-hostile. The caller is free to call
  }
  }
   * RPCs. Multiple response messages may exist for streaming calls.
   *
   * @return non-{@code null} SecurityLevel enum
   *
     * just a suggestion and the application is free to ignore it, however doing so may
  public abstract void close(Status status, Metadata trailers);
import static com.google.common.base.Preconditions.checkArgument;
 * <p>No generic method for determining message receipt or providing acknowledgement is provided.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1779")
    public void onCancel() {}
  public void setCompression(String compressor) {
     *
    public void onMessage(ReqT message) {}
     * concurrent writes to cause {@code isReady() == false} within this callback. Handle "spurious"
   * @throws IllegalStateException if headers not sent or call is {@link #close}d
     * result in excessive buffering within the call.
 * Encapsulates a single call received from a remote client. Calls may not simply be unary
 *
  // before client half closes. It may be that we treat such a case as an error. If we permit such
  public abstract static class Listener<ReqT> {
   * <p>If no errors or cancellations are known to have occurred, then a {@link Listener#onComplete}
   */
  }
/**
