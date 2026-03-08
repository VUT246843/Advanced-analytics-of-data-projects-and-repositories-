 */
 * See the License for the specific language governing permissions and
import io.grpc.InternalInstrumented;
 * limitations under the License.
package io.grpc.internal;

 *
 * distributed under the License is distributed on an "AS IS" BASIS,
   * unit tests.
  @VisibleForTesting
/*
abstract class AbstractSubchannel extends LoadBalancer.Subchannel {
 * you may not use this file except in compliance with the License.

 * The base interface of the Subchannels returned by {@link


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
   * Returns the InternalSubchannel as an {@code Instrumented<T>} for the sole purpose of channelz
 */
  /**
  abstract InternalInstrumented<ChannelStats> getInstrumentedInternalSubchannel();
 *     http://www.apache.org/licenses/LICENSE-2.0
/**
 *
 *
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
import io.grpc.InternalChannelz.ChannelStats;
 * io.grpc.LoadBalancer.Helper#createSubchannel}.
import io.grpc.LoadBalancer;
 * Copyright 2016 The gRPC Authors
}
import com.google.common.annotations.VisibleForTesting;
 * Licensed under the Apache License, Version 2.0 (the "License");
