    this.transport = checkNotNull(transport, "transport");
  }
  public void setRawMethodName(MethodDescriptor<?, ?> descriptor, Object o) {
 * Accesses internal data and methods.  Do not use this.
  }
 * Copyright 2016 The gRPC Authors
public final class InternalMethodDescriptor {
/*
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *

 * limitations under the License.
@Internal

 *
  @SuppressWarnings("EnumOrdinal")


package io.grpc;
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
  public Object geRawMethodName(MethodDescriptor<?, ?> descriptor) {

 */
    // TODO(carl-mastrangelo): maybe restrict access to this.
  }
  @SuppressWarnings("EnumOrdinal")
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
}
import static com.google.common.base.Preconditions.checkNotNull;
  private final InternalKnownTransport transport;
    return descriptor.getRawMethodName(transport.ordinal());
 * See the License for the specific language governing permissions and
 *
  public InternalMethodDescriptor(InternalKnownTransport transport) {
 *     http://www.apache.org/licenses/LICENSE-2.0

 * distributed under the License is distributed on an "AS IS" BASIS,
    descriptor.setRawMethodName(transport.ordinal(), o);
