  public int hashCode() {
      Attributes attributes,
import com.google.common.base.Objects;
  public boolean equals(Object other) {
    return Objects.hashCode(methodDescriptor, attributes, authority);
  @Override
final class ServerCallInfoImpl<ReqT, RespT> extends ServerCallInfo<ReqT, RespT> {

  @Nullable
package io.grpc.internal;
  @Override
      return false;
      MethodDescriptor<ReqT, RespT> methodDescriptor,


/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 *
  private final MethodDescriptor<ReqT, RespT> methodDescriptor;
    this.attributes = attributes;
    this.authority = authority;
  }
    return attributes;
    if (!(other instanceof ServerCallInfoImpl)) {
}
  private final Attributes attributes;
  private final String authority;
/*
 *

import io.grpc.Attributes;
  public Attributes getAttributes() {
  @Override
    }
import javax.annotation.Nullable;

 *
 * Copyright 2018 The gRPC Authors
import io.grpc.MethodDescriptor;
    this.methodDescriptor = methodDescriptor;
 * An implementation of {@link ServerCallInfo}.
    return Objects.equal(methodDescriptor, that.methodDescriptor)
 * See the License for the specific language governing permissions and
  }
      @Nullable String authority) {
    return authority;
 *     http://www.apache.org/licenses/LICENSE-2.0
  ServerCallInfoImpl(

 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at

 * you may not use this file except in compliance with the License.
  }
  @Override

 * distributed under the License is distributed on an "AS IS" BASIS,
        && Objects.equal(attributes, that.attributes)
  }
  @Override
  }
        && Objects.equal(authority, that.authority);
 * Unless required by applicable law or agreed to in writing, software
    ServerCallInfoImpl<?, ?> that = (ServerCallInfoImpl) other;
import io.grpc.ServerStreamTracer.ServerCallInfo;
 * limitations under the License.
 */

 */
    return methodDescriptor;
  public String getAuthority() {
  public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
