import io.grpc.xds.client.XdsClient;

 * Copyright 2024 The gRPC Authors
  ObjectPool<XdsClient> get(String target);
      String target, BootstrapInfo bootstrapInfo, MetricRecorder metricRecorder);

}
 */
import io.grpc.MetricRecorder;
import io.grpc.internal.ObjectPool;
  @Nullable
/*

 *
 * See the License for the specific language governing permissions and
 *

  List<String> getTargets();
interface XdsClientPoolFactory {
 * You may obtain a copy of the License at
import java.util.List;
 * you may not use this file except in compliance with the License.
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
  ObjectPool<XdsClient> getOrCreate(
import javax.annotation.Nullable;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,

package io.grpc.xds;
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
 *
