

  public PickDetailsConsumer getPickDetailsConsumer() {
 */

public final class PickSubchannelArgsImpl extends PickSubchannelArgs {
    return pickDetailsConsumer;
      return true;
 * Copyright 2016 The gRPC Authors

 *
  private final CallOptions callOptions;
  public CallOptions getCallOptions() {
    PickSubchannelArgsImpl that = (PickSubchannelArgsImpl) o;

/** Implementation of {@link PickSubchannelArgs}. */
  @Override
  @Override
    if (this == o) {
/*
    return "[method=" + method + " headers=" + headers + " callOptions=" + callOptions + "]";
    return method;
 *
import static com.google.common.base.Preconditions.checkNotNull;
   */
    return Objects.equal(callOptions, that.callOptions)
    }
    return Objects.hashCode(callOptions, headers, method, pickDetailsConsumer);
import io.grpc.LoadBalancer.PickDetailsConsumer;
        && Objects.equal(headers, that.headers)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
  public boolean equals(Object o) {

      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
    this.headers = checkNotNull(headers, "headers");
package io.grpc.internal;
    return callOptions;
  @Override
      return false;
 * limitations under the License.
  }
  public Metadata getHeaders() {
  @Override
  private final Metadata headers;
  }
  @Override
  private final PickDetailsConsumer pickDetailsConsumer;
  @Override
 * Unless required by applicable law or agreed to in writing, software

  }
    if (o == null || getClass() != o.getClass()) {
 * See the License for the specific language governing permissions and
    this.callOptions = checkNotNull(callOptions, "callOptions");
    }
  public MethodDescriptor<?, ?> getMethodDescriptor() {
  }
  public int hashCode() {
 *     http://www.apache.org/licenses/LICENSE-2.0

      PickDetailsConsumer pickDetailsConsumer) {
    this.method = checkNotNull(method, "method");
  @Override
        && Objects.equal(method, that.method)
   * Creates call args object for given method with its call options, metadata.
import io.grpc.Metadata;

import com.google.common.base.Objects;
 *
  }
import io.grpc.LoadBalancer.PickSubchannelArgs;
import io.grpc.CallOptions;
  public PickSubchannelArgsImpl(

 * you may not use this file except in compliance with the License.
}
  }
    return headers;

        && Objects.equal(pickDetailsConsumer, that.pickDetailsConsumer);
  public final String toString() {
  private final MethodDescriptor<?, ?> method;
import io.grpc.MethodDescriptor;
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 * You may obtain a copy of the License at
  /**
    this.pickDetailsConsumer = checkNotNull(pickDetailsConsumer, "pickDetailsConsumer");
