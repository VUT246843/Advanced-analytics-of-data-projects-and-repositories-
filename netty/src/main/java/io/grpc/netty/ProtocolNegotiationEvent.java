  ProtocolNegotiationEvent withAttributes(Attributes attributes) {
    }
import io.grpc.Internal;
  ProtocolNegotiationEvent withSecurity(@Nullable Security security) {


  @Override
 * See the License for the specific language governing permissions and
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
      new ProtocolNegotiationEvent(Attributes.EMPTY, /*security=*/ null);
  private ProtocolNegotiationEvent(Attributes attributes, @Nullable Security security) {
/**

import io.grpc.InternalChannelz.Security;
 *
        .add("attributes", attributes)

import com.google.common.base.Objects;
  public boolean equals(Object other) {
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  public String toString() {

  }
  @Nullable
  static final ProtocolNegotiationEvent DEFAULT =
        .add("security", security)
      return false;

 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
  }
 * Unless required by applicable law or agreed to in writing, software
    if (!(other instanceof ProtocolNegotiationEvent)) {
  /**
  }

import io.grpc.Attributes;
  Attributes getAttributes() {
   */
        .toString();
 *     http://www.apache.org/licenses/LICENSE-2.0
    return new ProtocolNegotiationEvent(attributes, this.security);
 *
 */



public final class ProtocolNegotiationEvent {
    return security;
    return MoreObjects.toStringHelper(this)
    ProtocolNegotiationEvent that = (ProtocolNegotiationEvent) other;
import com.google.common.base.MoreObjects;
 * Represents a completion of a protocol negotiation stage.
    this.security = security;
import javax.annotation.Nullable;
  }
    this.attributes = checkNotNull(attributes, "attributes");
/*
import com.google.errorprone.annotations.CheckReturnValue;
  @Override
@Internal
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
  Security getSecurity() {
    return attributes;
    return Objects.equal(this.attributes, that.attributes)
  }

  }
    return Objects.hashCode(attributes, security);
  @Nullable
  @Override
  }
  public int hashCode() {

import static com.google.common.base.Preconditions.checkNotNull;
  private final Security security;
@CheckReturnValue
    return new ProtocolNegotiationEvent(this.attributes, security);
   * This method is not efficient and is intended for testing.
  private final Attributes attributes;
 * Copyright 2019 The gRPC Authors
        && Objects.equal(this.security, that.security);

}
package io.grpc.netty;

