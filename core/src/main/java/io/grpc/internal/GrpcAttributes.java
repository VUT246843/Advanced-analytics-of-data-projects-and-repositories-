 */
import io.grpc.EquivalentAddressGroup;
  public static final Attributes.Key<SecurityLevel> ATTR_SECURITY_LEVEL =
   * Attribute key for the attributes of the {@link EquivalentAddressGroup} ({@link
   * client-side-only transport attribute, and available right after the transport is started.
 * See the License for the specific language governing permissions and
  public static final Attributes.Key<AuthorityVerifier> ATTR_AUTHORITY_VERIFIER =
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
      Attributes.Key.create("io.grpc.internal.GrpcAttributes.securityLevel");
 * you may not use this file except in compliance with the License.
          Attributes.Key.create("io.grpc.internal.GrpcAttributes.authorityVerifier");
}

import io.grpc.Attributes;
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
 *
  /**
 * You may obtain a copy of the License at

 * Copyright 2017 The gRPC Authors
import io.grpc.SecurityLevel;
import io.grpc.Grpc;
   */

/**
   * EquivalentAddressGroup#getAttributes}) that the transport's server address is from.  This is a
  public static final Attributes.Key<Attributes> ATTR_CLIENT_EAG_ATTRS =
 *
  @Grpc.TransportAttr
public final class GrpcAttributes {
 */
  /**
  @Grpc.TransportAttr

  private GrpcAttributes() {}
   * assumed.
package io.grpc.internal;
 * limitations under the License.

   * The security level of the transport.  If it's not present, {@link SecurityLevel#NONE} should be
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * Special attributes that are only useful to gRPC.
      Attributes.Key.create("io.grpc.internal.GrpcAttributes.clientEagAttrs");
