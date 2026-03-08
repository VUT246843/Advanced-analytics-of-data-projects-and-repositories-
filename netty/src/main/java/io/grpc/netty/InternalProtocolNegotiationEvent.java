  public static Security getSecurity(ProtocolNegotiationEvent event) {

/*
 * You may obtain a copy of the License at
 * Internal accessor for {@link ProtocolNegotiationEvent}.
 * limitations under the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
  public static ProtocolNegotiationEvent withAttributes(
 *
 * Copyright 2019 The gRPC Authors
    return event.getSecurity();
  }
import javax.annotation.Nullable;
      ProtocolNegotiationEvent event, Attributes attributes) {

 * Licensed under the Apache License, Version 2.0 (the "License");
}
import io.grpc.Internal;

  }


 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private InternalProtocolNegotiationEvent() {}
  }
 * Unless required by applicable law or agreed to in writing, software
    return ProtocolNegotiationEvent.DEFAULT;
import io.grpc.Attributes;

import io.grpc.InternalChannelz.Security;

  public static ProtocolNegotiationEvent getDefault() {
    return event.withAttributes(attributes);
 *
  @Nullable
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  public static ProtocolNegotiationEvent withSecurity(
 * See the License for the specific language governing permissions and
      ProtocolNegotiationEvent event, @Nullable Security security) {
 * you may not use this file except in compliance with the License.
@Internal
    return event.withSecurity(security);
 *
    return event.getAttributes();
package io.grpc.netty;
  }
public final class InternalProtocolNegotiationEvent {
 */

/**
  public static Attributes getAttributes(ProtocolNegotiationEvent event) {
