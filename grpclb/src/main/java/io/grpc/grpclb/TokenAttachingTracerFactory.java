  public boolean equals(Object other) {
        delegate().streamCreated(transportAttrs, headers);
  @Override

    if (!(other instanceof TokenAttachingTracerFactory)) {
      protected ClientStreamTracer delegate() {
          headers.put(GrpclbConstants.TOKEN_METADATA_KEY, token);
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
  }
 *
/**
  }


        if (token != null) {
import javax.annotation.Nullable;
      ClientStreamTracer.StreamInfo info, Metadata headers) {
  @Override
    return Objects.hashCode(delegate);
        Attributes eagAttrs =
 */
 * Copyright 2019 The gRPC Authors


    this.delegate = delegate;
        return clientStreamTracer;
  private static final ClientStreamTracer NOOP_TRACER = new ClientStreamTracer() {};
    if (delegate == null) {
  }
      }

import io.grpc.Attributes;
  TokenAttachingTracerFactory(@Nullable ClientStreamTracer.Factory delegate) {
      public void streamCreated(Attributes transportAttrs, Metadata headers) {
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
        String token = eagAttrs.get(GrpclbConstants.TOKEN_ATTRIBUTE_KEY);
  public ClientStreamTracer newClientStreamTracer(
    class TokenPropagationTracer extends ForwardingClientStreamTracer {
import com.google.common.base.Objects;
import io.grpc.internal.ForwardingClientStreamTracer;
 */
 * You may obtain a copy of the License at
package io.grpc.grpclb;
    }
  @Override
import io.grpc.Metadata;
 * Wraps a {@link ClientStreamTracer.Factory}, retrieves tokens from transport attributes and
final class TokenAttachingTracerFactory extends ClientStreamTracer.Factory {
  private final ClientStreamTracer.Factory delegate;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 *
 *
        headers.discardAll(GrpclbConstants.TOKEN_METADATA_KEY);
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.ClientStreamTracer;
  @Nullable
      return NOOP_TRACER;
    }
    return new TokenPropagationTracer();
    }
    final ClientStreamTracer clientStreamTracer = delegate.newClientStreamTracer(info, headers);
    return Objects.equal(delegate, ((TokenAttachingTracerFactory) other).delegate);
 * See the License for the specific language governing permissions and
import io.grpc.internal.GrpcAttributes;
 * Licensed under the Apache License, Version 2.0 (the "License");
      @Override
      @Override
}
 * distributed under the License is distributed on an "AS IS" BASIS,

      return false;



        }
  }
 * attaches them to headers.  This is only used in the PICK_FIRST mode.
      }
  public int hashCode() {
            checkNotNull(transportAttrs.get(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS), "eagAttrs");
