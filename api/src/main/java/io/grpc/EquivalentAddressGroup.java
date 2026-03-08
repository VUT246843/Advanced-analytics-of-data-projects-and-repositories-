    // Avoids creating an iterator on the underlying array list.
  /**
   */
  private final Attributes attrs;

   *
  /**
   * Annotation for {@link EquivalentAddressGroup}'s attributes. It follows the annotation semantics
 *
import java.util.List;
  public int hashCode() {
    if (addrs.size() != that.addrs.size()) {
   * Recognize that the server that provided the authority can trivially impersonate the service.
      Attributes.Key.create("io.grpc.EquivalentAddressGroup.LOCALITY");
   * authority override.
   * List constructor without {@link Attributes}.
  /**

    EquivalentAddressGroup that = (EquivalentAddressGroup) other;
 * Copyright 2015 The gRPC Authors
  /**
import java.util.Collections;
    // EquivalentAddressGroup is intended to contain a small number of addresses for the same
    if (!attrs.equals(that.attrs)) {
    }
  }

  public @interface Attr {}
  /**
  @Documented
    return attrs;
   * twice that of another endpoint, it is intended to receive twice the load.
  public EquivalentAddressGroup(SocketAddress addr, @Attr Attributes attrs) {
   * Returns true if the given object is also an {@link EquivalentAddressGroup} with an equal
    for (int i = 0; i < addrs.size(); i++) {
 *
   * Returns the attributes.
  @Attr
}
   * Singleton constructor without Attributes.

import java.lang.annotation.Documented;
   * defined by {@link Attributes}.
  public EquivalentAddressGroup(SocketAddress addr) {
  @Override
 * Unless required by applicable law or agreed to in writing, software
   * <p>The authority <strong>must</strong> be from a trusted source, because if the authority is

 * A group of {@link SocketAddress}es that are considered equivalent when channel makes connections.
    return "[" + addrs + "/" + attrs + "]";
 */
   */
      return false;
  /**


   * {@link SocketAddress} docs say that the addresses are immutable, so we cache the hashCode.
   */
  public boolean equals(Object other) {
   */

   */
 *
   * Must not be zero. The weight is proportional to the other endpoints; if an endpoint's weight is
    this.attrs = Preconditions.checkNotNull(attrs, "attrs");
  }
    return hashCode;

  private final int hashCode;

  }
    this(Collections.singletonList(addr), attrs);
   */
 * See the License for the specific language governing permissions and
 * them is equally sufficient. They do have order. An address appears earlier on the list is likely
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6138")
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.ArrayList;
import java.lang.annotation.RetentionPolicy;

   * Endpoint weight for load balancing purposes. While the type is Long, it must be a valid uint32.
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
   */
import java.net.SocketAddress;
  /**
      if (!addrs.get(i).equals(that.addrs.get(i))) {
import java.lang.annotation.Retention;
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (!(other instanceof EquivalentAddressGroup)) {
  @Retention(RetentionPolicy.SOURCE)
  }
  @Override
  }
    this.addrs = Collections.unmodifiableList(new ArrayList<>(addrs));
  public String toString() {
      Attributes.Key.create("io.grpc.EquivalentAddressGroup.ATTR_WEIGHT");
    if (this == other) {
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4972")
      }
  @Override
    this(addrs, Attributes.EMPTY);
  /**
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
  }
  public EquivalentAddressGroup(List<SocketAddress> addrs, @Attr Attributes attrs) {
    return true;
   * The name of the locality that this EquivalentAddressGroup is in.
    // Attributes may contain mutable objects, which means Attributes' hashCode may change over
  public static final Attributes.Key<String> ATTR_LOCALITY_NAME =
    this(addr, Attributes.EMPTY);
  }
  }
   * However, if the channel has overridden authority via
 *
import com.google.common.base.Preconditions;
   * tampered with, RPCs may be sent to attackers which may leak sensitive user data. If the
    }
   */
   * List constructor with {@link Attributes}.

      Attributes.Key.create("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    Preconditions.checkArgument(!addrs.isEmpty(), "addrs is empty");
   * authority was acquired by doing I/O, the communication must be authenticated (e.g., via TLS).
      return false;
  public EquivalentAddressGroup(List<SocketAddress> addrs) {
   *

public final class EquivalentAddressGroup {
/**
    }
  /**
      return true;
  static final Attributes.Key<Long> ATTR_WEIGHT =
    hashCode = this.addrs.hashCode();
   * considered equal at one point in time and not equal at another (due to concurrent mutation of
  private final List<SocketAddress> addrs;
   * The authority to be used when constructing Subchannels for this EquivalentAddressGroup.

 * You may obtain a copy of the License at
 * limitations under the License.
    }
  public static final Attributes.Key<String> ATTR_AUTHORITY_OVERRIDE =
package io.grpc;

   * Singleton constructor with Attributes.
    // is no longer done, so this no longer needs summarization.
   * {@link ManagedChannelBuilder#overrideAuthority(String)}, the transport will use the channel's
    // time, thus we don't cache Attributes' hashCode.
   * attribute values).
 * you may not use this file except in compliance with the License.
   */
  public Attributes getAttributes() {

  /**
    }
 * to be tried earlier.
  public List<SocketAddress> getAddresses() {
/*
  /**
   * <p>Note that if the attributes include mutable values, it is possible for two objects to be
 * <p>Usually the addresses are addresses resolved from the same host name, and connecting to any of
  @Attr
        return false;
   * Returns an immutable list of the addresses.
      return false;
   */
   */
    return addrs;
   * address list and equal attribute values.
 */
  @Attr
    // endpoint(e.g., IPv4/IPv6). Aggregating many groups into a single EquivalentAddressGroup
    // Avoids creating an iterator on the underlying array list.
