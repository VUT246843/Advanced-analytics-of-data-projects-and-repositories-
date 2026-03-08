 */
   * Modifications to the metadata within this method will be seen by interceptors and the
          .toString();
      return callOptions;
   * Headers has been received from the server.
   * headers}, so implementations must not access the metadata after returning. Modifications to the
  public void outboundHeaders() {
    }
    /**
   *

   * Information providing context to the call became available.
     */
      /**
    private final CallOptions callOptions;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")


       * @since 1.40.0

        this.isHedging = isHedging;
      this.isHedging = isHedging;
    /**

     * @since 1.40.0
      /**
     * Whether the stream is hedging.
     * @since 1.40.0
   * @param trailers the received trailing metadata
        return new StreamInfo(callOptions, previousAttempts, isTransparentRetry, isHedging);
     *
 *

   * metadata within this method will be seen by interceptors and the application.
          .setCallOptions(callOptions)
     * @since 1.21.0
   * Name resolution is completed and the connection starts getting established. This method is only
   */

  /**
 */
    public boolean isTransparentRetry() {
  }
 * you may not use this file except in compliance with the License.
     */
   */

  public void inboundHeaders() {
        this.previousAttempts = previousAttempts;
  /**

     * Creates a {@link ClientStreamTracer} for a new client stream.  This is called inside the
import javax.annotation.concurrent.ThreadSafe;

      }
    private final boolean isHedging;
    /**
       * Set the number of preceding attempts of the RPC.
  }
        return this;

  public void createPendingStream() {
   * Headers has been received from the server. This method does not pass ownership to {@code
          .add("previousAttempts", previousAttempts)
  /**
      public Builder setPreviousAttempts(int previousAttempts) {
      public Builder setCallOptions(CallOptions callOptions) {
     * Whether the stream is a transparent retry.
   */
  /**
  /**

     *
   * Factory class for {@link ClientStreamTracer}.
      public Builder setIsHedging(boolean isHedging) {
     * @since 1.20.0
  public abstract static class Factory {
     * Creates an empty Builder.
     * @param headers the mutable headers of the stream. It can be safely mutated within this
        CallOptions callOptions, int previousAttempts, boolean isTransparentRetry,
       * @since 1.74.0
 *     http://www.apache.org/licenses/LICENSE-2.0
     * @param info information about the stream
     *
    public boolean isHedging() {
  }
    private final int previousAttempts;
     *

       * @since 1.40.0
     * Converts this StreamInfo into a new Builder.
 * Unless required by applicable law or agreed to in writing, software
   * @param headers the received header metadata
   * @since 1.40.0
  }
 * {@link StreamTracer} for the client-side.

  public void addOptionalLabel(String key, String value) {
     */
       *
      /**
       *
    public int getPreviousAttempts() {
      private int previousAttempts;
   * @since 1.17.0
   *
/*
       * Sets whether the stream is hedging.
     *
   */
     * Builds {@link StreamInfo} objects.
    }
       */
      }

          .add("callOptions", callOptions)
  @Internal
    public Builder toBuilder() {
     *        method.  Changes made to it will be sent by the stream.  It should not be saved
    }
   * this information. The streams that are processed immediately on ready transports by the time

  }
  /**
       */
/**
      CallOptions.Key.create("io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED");
        return this;
      private boolean isHedging;
       * Sets whether the stream is a transparent retry.
     *
    @Override
  public static final class StreamInfo {

      this.previousAttempts = previousAttempts;
    public String toString() {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")
        this.callOptions = checkNotNull(callOptions, "callOptions cannot be null");
    }
   * result. If the call option is not set, the call did not experience name resolution delay.
     *

    public static final class Builder {
        boolean isHedging) {
      /**
   * retry policy, are not ready. Asynchronously gRPC internally does the name resolution to get
    /**
   *

   */
     *        because it is not safe for read or write after the method returns.
        this.isTransparentRetry = isTransparentRetry;
      return MoreObjects.toStringHelper(this)
 * You may obtain a copy of the License at
 * limitations under the License.
   * Headers has been sent to the socket.

     */
   */
      this.isTransparentRetry = isTransparentRetry;
import com.google.common.base.MoreObjects;
    inboundHeaders();
     * Returns the number of preceding attempts for the RPC.
   * Indicates how long the call was delayed, in nanoseconds, due to waiting for name resolution
  /**
      this.callOptions = checkNotNull(callOptions, "callOptions");
     */
   *
   *
      }

    }
   * application.
}
  /**
    public static Builder newBuilder() {
        return this;
  public void inboundTrailers(Metadata trailers) {
    /**
  }

      }
    }
   * Information about a stream.
  /**
   *     not be seen by client interceptors and the application.
    }
    /**
   * The stream is being created on a ready transport.
 * Copyright 2017 The gRPC Authors
    public CallOptions getCallOptions() {
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
    private final boolean isTransparentRetry;
  /**
      throw new UnsupportedOperationException("Not implemented");
    }

import static com.google.common.base.Preconditions.checkNotNull;
    }
      Builder() {
    /**
  public void inboundHeaders(Metadata headers) {
   */
   * {@code trailers}, so implementations must not access the metadata after returning.
      return new Builder()
package io.grpc;

  public void streamCreated(@Grpc.TransportAttr Attributes transportAttrs, Metadata headers) {
     * @since 1.21.0
      return previousAttempts;
   * </p>gRPC buffers the client call if the remote address and configurations, e.g. timeouts and
       * Builds a new StreamInfo.
 *
      private CallOptions callOptions = CallOptions.DEFAULT;
      public Builder setIsTransparentRetry(boolean isTransparentRetry) {
          .add("isHedging", isHedging)
     */
public abstract class ClientStreamTracer extends StreamTracer {
          .setIsHedging(isHedging);
    }
   */
    /**
   * @param headers the mutable initial metadata. Modifications to it will be sent to the socket but
       */
   * the RPC comes do not go through the pending process, thus this callback will not be invoked.
      }
     */
  public static final CallOptions.Key<Long> NAME_RESOLUTION_DELAYED =
     * transport when it's creating the stream.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * <p>Note this class doesn't override {@code equals()} and {@code hashCode}, as is the case for
   * invoked on the streams that encounter such delay.
   */
     * Returns the effective CallOptions of the call.
   * @since 1.20.0
       *
 * See the License for the specific language governing permissions and


 *
   * {@link CallOptions}.

    StreamInfo(

      return isTransparentRetry;
        return this;
      /**
 * distributed under the License is distributed on an "AS IS" BASIS,
   *
          .setIsTransparentRetry(isTransparentRetry)
     * @since 1.74.0
 * Licensed under the Apache License, Version 2.0 (the "License");
          .add("isTransparentRetry", isTransparentRetry)
   *
       * Sets the effective CallOptions of the call.  This field is optional.
   */
       */
       */
   * Trailing metadata has been received from the server. This method does not pass ownership to
  }
     */
      return new Builder();
     *
      public StreamInfo build() {
  }
     * @since 1.21.0
      }
      return isHedging;
          .setPreviousAttempts(previousAttempts)

@ThreadSafe
  }
      private boolean isTransparentRetry;
