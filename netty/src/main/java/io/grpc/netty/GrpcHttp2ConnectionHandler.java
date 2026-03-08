   * @throws UnsupportedOperationException if on server-side
   */
  }
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
   * @param attrs arbitrary attributes passed after protocol negotiation (eg. SSLSession).
}
  /**
    return Attributes.EMPTY;
import io.netty.channel.ChannelPromise;
 * Copyright 2016 The gRPC Authors
   * Returns the channel logger for the given channel context.
 * gRPC wrapper for {@link Http2ConnectionHandler}.
   * but with no {@link io.grpc.InternalChannelz.Security}.
  protected final ChannelPromise channelUnused;
   *
      ChannelPromise channelUnused,
  }
import javax.annotation.Nullable;
   * <p>It must me called after negotiation is completed but before given handler is added to the
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Same as {@link #handleProtocolNegotiationCompleted(
   *
   * Calling this method indicates that the channel will no longer be used.  This method is roughly
 * Unless required by applicable law or agreed to in writing, software
   * context.
  }

 * you may not use this file except in compliance with the License.
    return negotiationLogger;
    this.negotiationLogger = negotiationLogger;
/*
  }
 *
  /**
  /**
   * @deprecated Use the two argument method instead.
   */

   *   Attributes, io.grpc.InternalChannelz.Security)}
   * channel.
      Http2ConnectionDecoder decoder,
      Attributes attrs, InternalChannelz.Security securityInfo) {
import io.grpc.ChannelLogger;
    super(decoder, encoder, initialSettings);
    this.channelUnused = channelUnused;
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
   */
   */
  public Attributes getEagAttributes() {
  /**
   */
  @SuppressWarnings("InlineMeSuggester") // the caller should consider providing securityInfo
   * Triggered on protocol negotiation completion.
  @Deprecated
      Http2Settings initialSettings,
 */
  }
    channelUnused.setSuccess(null);
  }
  private final ChannelLogger negotiationLogger;
  @SuppressWarnings("FutureReturnValueIgnored")

   *

      Http2ConnectionEncoder encoder,
  @SuppressWarnings("this-escape")
      ChannelLogger negotiationLogger) {
  public void notifyUnused() {

import io.grpc.Internal;

 *     http://www.apache.org/licenses/LICENSE-2.0

  public ChannelLogger getNegotiationLogger() {
  public String getAuthority() {
import io.netty.handler.codec.http2.Http2Settings;
import io.grpc.InternalChannelz;
import static com.google.common.base.Preconditions.checkState;
 * See the License for the specific language governing permissions and
  public void handleProtocolNegotiationCompleted(

 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Attributes;
package io.grpc.netty;
   * useful if the channel will soon be deregistered from the executor and used in a non-Netty
 */
 *

@Internal
  protected GrpcHttp2ConnectionHandler(

import io.netty.handler.codec.http2.Http2ConnectionHandler;
/**
  }
   *
    checkState(negotiationLogger != null, "NegotiationLogger must not be null");
  /** Get the attributes of the EquivalentAddressGroup used to create this transport. */
   * Returns the authority of the server. Only available on the client-side.
  @Nullable
public abstract class GrpcHttp2ConnectionHandler extends Http2ConnectionHandler {
    handleProtocolNegotiationCompleted(attrs, /*securityInfo=*/ null);
    throw new UnsupportedOperationException();
   * @param securityInfo informs channelz about the security protocol.
  public void handleProtocolNegotiationCompleted(Attributes attrs) {
 *
  /**
 * limitations under the License.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * the same as calling {@link #close} on the channel, but leaving the channel alive.  This is
