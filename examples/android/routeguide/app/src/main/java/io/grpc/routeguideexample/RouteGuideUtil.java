
/*
 *
 * you may not use this file except in compliance with the License.
package io.grpc.routeguideexample;


 *
 * Copyright 2015 The gRPC Authors
  public static boolean exists(Feature feature) {
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and

    return feature != null && !feature.getName().isEmpty();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
  public static double getLatitude(Point location) {
 */
  }
  /** Indicates whether the given feature exists (i.e. has a valid name). */
 * Unless required by applicable law or agreed to in writing, software
    return location.getLongitude() / COORD_FACTOR;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

/** Common utilities for the RouteGuide demo. */
 * Licensed under the Apache License, Version 2.0 (the "License");
public class RouteGuideUtil {
  private static final double COORD_FACTOR = 1e7;
 * limitations under the License.
  /** Gets the latitude for the given point. */
  }

    return location.getLatitude() / COORD_FACTOR;
}
 *
  /** Gets the longitude for the given point. */
  public static double getLongitude(Point location) {
