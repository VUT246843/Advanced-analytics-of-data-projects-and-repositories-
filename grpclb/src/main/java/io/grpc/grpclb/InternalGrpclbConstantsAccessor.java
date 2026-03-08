  public static final Attributes.Key<String> ATTR_LB_ADDR_AUTHORITY =
 * Copyright 2020 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
 * limitations under the License.
import io.grpc.Internal;
import io.grpc.Attributes;
  // Prevent instantiation.
package io.grpc.grpclb;

 * Licensed under the Apache License, Version 2.0 (the "License");
public final class InternalGrpclbConstantsAccessor {
  private InternalGrpclbConstantsAccessor() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * You may obtain a copy of the License at
}
import io.grpc.EquivalentAddressGroup;



      GrpclbConstants.ATTR_LB_ADDR_AUTHORITY;
 * Internal {@link GrpclbConstants} accessor. This is intended for usage internal to the gRPC
 */
 *
      GrpclbConstants.ATTR_LB_ADDRS;
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0

  @EquivalentAddressGroup.Attr
 *
 * See the License for the specific language governing permissions and
  }
/*
/**
import java.util.List;
  public static final Attributes.Key<List<EquivalentAddressGroup>> ATTR_LB_ADDRS =
 */
 * team. If you *really* think you need to use this, contact the gRPC team first.

@Internal
