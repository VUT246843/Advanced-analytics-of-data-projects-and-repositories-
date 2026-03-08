

    for (ClientStreamTracer tracer : tracers) {
  /** Construct a consumer with unchanging tracers array. */
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2024 The gRPC Authors
  @Override
 * Adapter for tracers into details consumers.
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
 *
import com.google.common.base.Preconditions;
import io.grpc.ClientStreamTracer;
    this.tracers = Preconditions.checkNotNull(tracers, "tracers");
  }
      tracer.addOptionalLabel(key, value);
  public PickDetailsConsumerImpl(ClientStreamTracer[] tracers) {

 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
    Preconditions.checkNotNull(value, "value");
 * you may not use this file except in compliance with the License.

    }
}
  private final ClientStreamTracer[] tracers;
    Preconditions.checkNotNull(key, "key");
 *
  public void addOptionalLabel(String key, String value) {
 */
 * See the License for the specific language governing permissions and
import io.grpc.LoadBalancer.PickDetailsConsumer;
 * Licensed under the Apache License, Version 2.0 (the "License");
final class PickDetailsConsumerImpl implements PickDetailsConsumer {
 *
package io.grpc.internal;
/*
 * limitations under the License.
