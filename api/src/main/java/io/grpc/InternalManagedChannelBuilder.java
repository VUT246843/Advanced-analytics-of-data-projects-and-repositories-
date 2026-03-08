 * Unless required by applicable law or agreed to in writing, software

 */
    return builder.addMetricSink(metricSink);
 * you may not use this file except in compliance with the License.
 * Internal accessors for {@link ManagedChannelBuilder}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    return builder.interceptWithTarget(factory);
 */
 *

public final class InternalManagedChannelBuilder {
  private InternalManagedChannelBuilder() {}
package io.grpc;
  public static <T extends ManagedChannelBuilder<T>> T interceptWithTarget(
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
  public static <T extends ManagedChannelBuilder<T>> T addMetricSink(
  }
}
  public interface InternalInterceptorFactory extends ManagedChannelBuilder.InterceptorFactory {}
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
 *
 * See the License for the specific language governing permissions and
      ManagedChannelBuilder<T> builder, InternalInterceptorFactory factory) {

      ManagedChannelBuilder<T> builder, MetricSink metricSink) {
 *

 * Copyright 2024 The gRPC Authors
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
@Internal

 * limitations under the License.
