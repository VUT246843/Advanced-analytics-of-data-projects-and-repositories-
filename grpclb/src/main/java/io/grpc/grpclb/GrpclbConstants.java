}
 * See the License for the specific language governing permissions and
  public static final Attributes.Key<Boolean> ATTR_LB_PROVIDED_BACKEND =
      Metadata.Key.of("lb-token", Metadata.ASCII_STRING_MARSHALLER);
import io.grpc.ExperimentalApi;
public final class GrpclbConstants {
      Attributes.Key.create("lb-token");

 * you may not use this file except in compliance with the License.
   * will send this token with any requests sent to the associated server.
      Attributes.Key.create("io.grpc.grpclb.GrpclbConstants.ATTR_LB_ADDR_AUTHORITY");
   */

  public static final Attributes.Key<String> ATTR_LB_ADDR_AUTHORITY =
   * Whether this EquivalentAddressGroup was provided by a GRPCLB server. It would be rare for this
   */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1782")
 * Unless required by applicable law or agreed to in writing, software

   * Attribute key for gRPC LB server addresses.
import io.grpc.Attributes;
   */
 */
   * The opaque token given by the remote balancer for each returned server address.  The client
  public static final Attributes.Key<List<EquivalentAddressGroup>> ATTR_LB_ADDRS =

/*
   * The naming authority of a gRPC LB server address.  It is an address-group-level attribute,
 * Constants for the GRPCLB load-balancer.
/**

 * You may obtain a copy of the License at

  @EquivalentAddressGroup.Attr
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  /**
  @EquivalentAddressGroup.Attr
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.grpclb;
  /**
   */
import io.grpc.EquivalentAddressGroup;
 */
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
  public static final Metadata.Key<String> TOKEN_METADATA_KEY =
   * value to be {@code false}; generally it would be better to not have the key present at all.
 * Copyright 2016 The gRPC Authors
   * For passing LB tokens via the EAG attributes.
import java.util.List;
 * limitations under the License.
      Attributes.Key.create("io.grpc.grpclb.GrpclbConstants.ATTR_LB_ADDRS");
  /**

   * present when the address group is a LoadBalancer.
   */

 *
  /**
  private GrpclbConstants() { }
import io.grpc.Metadata;
      Attributes.Key.create("io.grpc.grpclb.GrpclbConstants.ATTR_LB_PROVIDED_BACKEND");
  @EquivalentAddressGroup.Attr

  static final Attributes.Key<String> TOKEN_ATTRIBUTE_KEY =
  /**
