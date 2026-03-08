   * Gets the default features file from classpath.
  }
  /**

  public static double getLatitude(Point location) {
   * Gets the longitude for the given point.
  }
/*
   */
      Reader reader = new InputStreamReader(input, Charset.forName("UTF-8"));
import java.net.URL;
 */
 * You may obtain a copy of the License at
  private static final double COORD_FACTOR = 1e7;
      }
        return database.getFeatureList();
   */
  public static boolean exists(Feature feature) {
 * Common utilities for the RouteGuide demo.
 * limitations under the License.
  /**

  }
  }
import java.io.InputStream;
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 *
import java.io.Reader;
import com.google.protobuf.util.JsonFormat;

 * Copyright 2015 The gRPC Authors
    return RouteGuideServer.class.getResource("route_guide_db.json");
 *
import java.nio.charset.Charset;
 * you may not use this file except in compliance with the License.
    return location.getLongitude() / COORD_FACTOR;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.io.IOException;
 * See the License for the specific language governing permissions and
/**
      input.close();
   * Parses the JSON input file containing the list of features.
  public static List<Feature> parseFeatures(URL file) throws IOException {
  /**
   * Gets the latitude for the given point.
        FeatureDatabase.Builder database = FeatureDatabase.newBuilder();
package io.grpc.examples.routeguide;
 *
   */
   */
      } finally {


        JsonFormat.parser().merge(reader, database);

import java.io.InputStreamReader;
  public static URL getDefaultFeaturesFile() {
 *     http://www.apache.org/licenses/LICENSE-2.0

    InputStream input = file.openStream();
    return location.getLatitude() / COORD_FACTOR;
    } finally {
    try {
        reader.close();
      try {
 * Unless required by applicable law or agreed to in writing, software
   * Indicates whether the given feature exists (i.e. has a valid name).
    }
  /**

  /**
 */
   */
    return feature != null && !feature.getName().isEmpty();
import java.util.List;
}
  public static double getLongitude(Point location) {
public class RouteGuideUtil {
