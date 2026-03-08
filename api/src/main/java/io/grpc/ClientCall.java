  /**
 * naturally acknowledges its request.
    return true;
     *
   * should be called when no more messages will be sent from the client.
   * @param <T> type of message received.
 *
   * useful debug information. Both argument being null may log warnings and result in suboptimal
 * manner, and notifies gRPC library to receive additional response after one is consumed by
     * result in excessive buffering within the ClientCall.
   * performance. Also note that the provided information will not be sent to the server.
  public void setMessageCompression(boolean enabled) {
  /**
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2607")

   * messages the server is willing to accept for the operation.
   * Returns additional properties of the call. May only be called after {@link Listener#onHeaders}
   */
   * will be received. The server is informed of cancellations, but may not stop processing the
  public abstract static class Listener<T> {
  public abstract void cancel(@Nullable String message, @Nullable Throwable cause);
  public abstract void request(int numMessages);
public abstract class ClientCall<ReqT, RespT> {
   * @param numMessages the requested number of messages to be delivered to the listener. Must be
 * <h4>Flow-control in Streaming RPC</h4>
   * @throws IllegalStateException if call is already {@code halfClose()}d or {@link #cancel}ed
 *   call.start(listener, headers);
   * without requiring excessive buffering internally. This event is
   *
   * <p>Message delivery is guaranteed to be sequential in the order received. In addition, the
 *
 *
 *       }
 *   call.request(1);
   */
   * @param responseListener receives response messages
   */
 *       while (call.isReady()) {
    public void onHeaders(Metadata headers) {}
   *
     *
     *
     * <em>another</em> {@code onReady()} callback.
   * Requests up to the given number of messages from the call to be delivered to
   * <p>Since {@link Metadata} is not thread-safe, the caller must not access (read or write) {@code
 * <p>Instances are created
   * {@code cancel()}ed {@code ClientCall} has no effect.
   * encoding has been negotiated, this is a no-op. By default per-message compression is enabled,
 *       // Notify gRPC to receive one additional response.
  /**
     * leak resources.
  }
  /**
 * <p>{@link #start} must be called prior to calling any other methods, with the exception of
    /**
 * An instance of a call to a remote method. A call will send zero or more
     * The ClientCall has been closed. Any additional calls to the {@code ClientCall} will not be
    public void onMessage(T message) {}
 *
   * Start a call, using {@code responseListener} for processing response messages.
   *
     * @param trailers metadata provided at call completion.
  public Attributes getAttributes() {
  /**
 *   }
 *     public void onReady() {
   *
   */

     * {@code trailers} after this point.
     * <p>If {@code status} returns false for {@link Status#isOk()}, then the call failed.

     * <p>Since {@link Metadata} is not thread-safe, the caller must not access (read or write)
 *   call.halfClose();
  /**

 *   // Notify gRPC to receive one response. Without this line, onMessage() would never be called.
  }
 *     }
 *           return;
   * result in excessive buffering within the call.
 * the permitted operations on {@code ClientCall} (but it may impact whether they do anything).
  public boolean isReady() {
   * @throws IllegalStateException (optional) if called before permitted
   *
   * <p>If {@code false}, {@link Listener#onReady()} will be called after {@code isReady()}
 * <p>There is a race between {@link #cancel} and the completion/failure of the RPC in other ways.
  /**
  public abstract void sendMessage(ReqT message);
   * to avoid leaking inappropriate state (e.g., clearing the ThreadLocal before returning).
     * {@link MethodDescriptor.MethodType#SERVER_STREAMING}, this callback may not be fired. Calls
   * @return non-{@code null} attributes
   * transitions to {@code true}.
 * See the License for the specific language governing permissions and
     * <p>This method should not throw. If this method throws, there is no way to be notified of the
   * <p>It is recommended that at least one of the arguments to be non-{@code null}, to provide
 *   // wait for listener.onMessage()
   *
   * specified (e.g. {@link Integer#MAX_VALUE}).
 *

   * {@link Listener#onMessage(Object)}. No additional messages will be delivered.
 *
     * just a suggestion and the application is free to ignore it, however doing so may
   * Close the call for request message sending. Incoming response messages are unaffected.  This
 * <pre>
   * @throws IllegalStateException if call is not {@code start()}ed
 * Unless required by applicable law or agreed to in writing, software
 *         if (nextRequest == null) {  // No more requests to send
   *
   * @throws IllegalArgumentException if numMessages is negative
  public abstract void halfClose();
 *   call = channel.newCall(bidiStreamingMethod, callOptions);
     * server. An empty {@link Metadata} object is passed if no trailers are received.

 * <pre>
     * concurrent writes to cause {@code isReady() == false} within this callback. Handle "spurious"
     * A response message has been received. May be called zero or more times depending on whether
 * by a {@link Channel} and used by stubs to invoke their remote behavior.
     *
  @Grpc.TransportAttr
   * at a time.
     * exception. Implementations should therefore be careful of exceptions which can accidentally 
 *
   * @param message if not {@code null}, will appear as the description of the CANCELLED status
   * <p>No other methods on this class can be called after this method has been called.
 * requests produced by a fictional <code>makeNextRequest()</code> in a flow-control-compliant
 *
 * reasons for doing so would be the need to interact with flow-control or when acting as a generic
 * <p>There is no interaction between the states on the {@link Listener Listener} and {@link
 *   call.sendMessage(message);
     *
 *
   *
 * If {@link #cancel} won the race, {@link Listener#onClose Listener.onClose()} is called with
   * required to be thread-safe, but they must not be thread-hostile. The caller is free to call
   */

     * processed by the server. No further receiving will occur and no further notifications will be
 * {@link #cancel}. Whereas {@link #cancel} must not be followed by any other methods,
 * but can be called more than once, while only the first one has effect.

  }
   * <p>If called multiple times, the number of messages able to delivered will be the sum of the
   * IllegalStateException} or return arbitrary {@code Attributes}.
 * a fictional <code>processResponse()</code>.
 *
   */
 *       processResponse(response);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public void onReady() {}
import javax.annotation.Nullable;
 *     &#64;Override
     * notifications by checking {@code isReady()}'s current value instead of assuming it is now
 * {@link Status#CANCELLED CANCELLED}. Otherwise, {@link Listener#onClose Listener.onClose()} is

     *
 * Copyright 2014 The gRPC Authors
 * ClientCall}, i.e., if {@link Listener#onClose Listener.onClose()} is called, it has no bearing on
 * <p>More advanced usages may consume this interface directly as opposed to using a stub. Common
 * <p>DO NOT MOCK: Use InProcessServerBuilder and make a test server instead.
 *     public void onMessage(FooResponse response) {
   *
  }
 * You may obtain a copy of the License at
     */
  /**
   *
     * {@link #sendMessage}) without requiring excessive buffering internally. This event is
   *                    non-negative.

    // noop
   * Prevent any further processing for this {@code ClientCall}. No further messages may be sent or
 *     http://www.apache.org/licenses/LICENSE-2.0
   * may be called at any time.
   *

   *
/**
   * <p>If the type of the call is either {@link MethodDescriptor.MethodType#UNARY} or
   *
 *           call.halfClose();
 * called with whatever status the RPC was finished. We ensure that at most one is called.
   * calls.
 *         call.sendMessage(nextRequest);
 *     }
package io.grpc;
     * An additional block of trailer metadata may be received at the end of the call from the
   * <p>It must be called prior to any other method on this class, except for {@link #cancel} which
    /**
     * The response headers have been received. Headers always precede messages.
   * override the method.
 *
 * @param <RespT> type of message received one or more times from the server.
 */
   */
   * <p>Implementations are free to block for extended periods of time. Implementations are not
   *
   * Enables per-message compression, if an encoding type has been negotiated.  If no message
     * {@code true}. If {@code isReady() == false} the normal expectations apply, so there would be
 *
     * <p>Because there is a processing delay to deliver this notification, it is possible for
 * Applications are expected to utilize normal payload messages for such signals, as a response
   */
   * false. Calls that send exactly one message should not check this method.
   *

 *   call.request(1);
     * @param message returned by the server
   * listener methods will not be accessed concurrently. While it is not guaranteed that the same
   *
  /**
 * limitations under the License.
 *
     * This indicates that the ClientCall may now be capable of sending additional messages (via
     * the call response is empty, a single message or a stream of messages.
     */
   * headers} after this point.
     * @param status the result of the remote call.
   * interleave calls to multiple instances, so implementations using ThreadLocals must be careful
 *     &#64;Override
 *
   * {@link MethodDescriptor.MethodType#SERVER_STREAMING}, this method may persistently return
 * </pre>
 * <p>Methods are guaranteed to be non-blocking. Not thread-safe except for {@link #request}, which
     * made.
   *
     * <p>If the type of a call is either {@link MethodDescriptor.MethodType#UNARY} or

     */
   * @param headers which can contain extra call metadata, e.g. authentication credentials.
    public void onClose(Status status, Metadata trailers) {}
     * that send exactly one message should not await this callback.
   * an instance from multiple threads, but only one call simultaneously. A single thread may
   * Send a request message to the server. May be called zero or more times depending on how many
   *                               called.
 * proxy for arbitrary operations.
 */
 * </pre>
   * @param cause if not {@code null}, will appear as the cause of the CANCELLED status
 * may be called from any thread.
 *   listener = new ClientCall.Listener&lt;FooResponse&gt;() {
 *
   * <p>This method is safe to call from multiple threads without external synchronization.
 *         }
     *
     * {@code headers} after this point.
 * you may not use this file except in compliance with the License.
 *
    /**
 *         FooRequest nextRequest = makeNextRequest();
   * thread will always be used, it is guaranteed that only a single thread will access the listener
 * Licensed under the Apache License, Version 2.0 (the "License");
     * @param headers containing metadata sent by the server at the start of the response.
   * @param message message to be sent to the server.
 * distributed under the License is distributed on an "AS IS" BASIS,
   * If {@code true}, indicates that the call is capable of sending additional messages
   * Callbacks for receiving metadata, response messages and completion status from the server.
     * <p>Since {@link Metadata} is not thread-safe, the caller must not access (read or write)
   * @throws IllegalStateException if a method (including {@code start()}) on this class has been
   */
   * just a suggestion and the application is free to ignore it, however doing so may
   * <p>This abstract class's implementation always returns {@code true}. Implementations generally
   * or {@link Listener#onClose}. If called prematurely, the implementation may throw {@code
   * @throws IllegalStateException if call is {@link #halfClose}d or explicitly {@link #cancel}ed
 * @param <ReqT> type of message sent one or more times to the server.

 * <p>No generic method for determining message receipt or providing acknowledgement is provided.
/*
 * <h4>Simple Unary (1 request, 1 response) RPC</h4>
   *
}
   * call. Cancellation is permitted even if previously {@link #halfClose}d. Cancelling an already
     */
     *
 * <h3>Usage examples</h3>
    /**
 *
   *

  public abstract void start(Listener<RespT> responseListener, Metadata headers);
   * <p>If it is desired to bypass inbound flow control, a very large number of messages can be
   * but may not have any effect if compression is not enabled on the call.
     *
 *   call.start(listener, headers);
    return Attributes.EMPTY;
 *       call.request(1);
 * <p>The following snippet demonstrates a bi-directional streaming case, where the client sends
 *   call = channel.newCall(unaryMethod, callOptions);
 * request messages to the server and receive zero or more response messages back.
