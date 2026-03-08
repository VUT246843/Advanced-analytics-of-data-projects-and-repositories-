import com.google.auto.value.AutoValue;
/** Represents a network locality. */
 * Unless required by applicable law or agreed to in writing, software
 *
  public abstract String subZone();
/*

 * limitations under the License.
  }
 *
@Internal
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at

public abstract class Locality {
 *
    return new io.grpc.xds.client.AutoValue_Locality(region, zone, subZone);
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
  public abstract String region();


import io.grpc.Internal;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static Locality create(String region, String zone, String subZone) {
}
 */
package io.grpc.xds.client;
  public abstract String zone();

 * Copyright 2021 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0

@AutoValue
