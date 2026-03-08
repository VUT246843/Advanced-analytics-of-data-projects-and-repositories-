    @Override
    RouteGuideServer server = new RouteGuideServer(8980);
     * Gets the feature at the given point.
        }
    server = serverBuilder.addService(new RouteGuideService(features))
import static java.lang.Math.min;
      return prevNotes != null ? prevNotes : notes;
    }
    server.blockUntilShutdown();
     * @param location the location to check.
  /**
     * number of known features visited, total distance traveled, and total time spent.
  /** Create a RouteGuide server using serverBuilder as a base and features as data. */

     */
          pointCount++;

import java.util.concurrent.ConcurrentMap;
  private static final Logger logger = Logger.getLogger(RouteGuideServer.class.getName());
      this.features = features;
     * @param responseObserver the observer that will receive the features.
     * @param request the requested location for the feature.
        }
     * @return an observer to handle requested message/location pairs.
          }
 *
        int pointCount;
            featureCount++;
        int distance;
   * <p>See route_guide.proto for details of the methods.
    }
        public void onCompleted() {

     *
  public RouteGuideServer(ServerBuilder<?> serverBuilder, int port, Collection<Feature> features) {
      return Feature.newBuilder().setName("").setLocation(location).build();
    /**
          // Now add the new note to the list
    private final Collection<Feature> features;

import io.grpc.InsecureServerCredentials;

          previous = point;
        @Override
      double deltaLon = lon2 - lon1;
  /**
     * @return The feature object at the point. Note that an empty name indicates no feature.
      int left = min(request.getLo().getLongitude(), request.getHi().getLongitude());
     */
      int right = max(request.getLo().getLongitude(), request.getHi().getLongitude());
          }
package io.grpc.examples.routeguide;
    RouteGuideService(Collection<Feature> features) {
    @Override


    public StreamObserver<Point> recordRoute(final StreamObserver<RouteSummary> responseObserver) {
          notes.add(note);
          responseObserver.onNext(feature);
        public void onNext(RouteNote note) {
import static java.lang.Math.sqrt;

    public void listFeatures(Rectangle request, StreamObserver<Feature> responseObserver) {
      double a = sin(deltaLat / 2) * sin(deltaLat / 2)
import java.util.Collection;
      responseObserver.onCompleted();
            responseObserver.onNext(prevNote);
}
        try {
  }
     * Gets all features contained within the given bounding {@link Rectangle}.
     *


import java.net.URL;
      double lon1 = toRadians(RouteGuideUtil.getLongitude(start));
  private static class RouteGuideService extends RouteGuideGrpc.RouteGuideImplBase {
        int lon = feature.getLocation().getLongitude();
        new ConcurrentHashMap<Point, List<RouteNote>>();
      List<RouteNote> prevNotes = routeNotes.putIfAbsent(location, notes);
    /**
 */


import static java.lang.Math.atan2;
          List<RouteNote> notes = getOrCreateNotes(note.getLocation());

     * exists, an unnamed feature is returned at the provided location.

        }
     * Get the notes list for the given location. If missing, create it.
    }
  public RouteGuideServer(int port, URL featureFile) throws IOException {
      };

      server.awaitTermination();
import java.util.List;
import static java.lang.Math.toRadians;
        if (feature.getLocation().getLatitude() == location.getLatitude()
  /**
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
    if (server != null) {
  public static void main(String[] args) throws Exception {
    }

        }
 *
import io.grpc.stub.StreamObserver;
     * The formula is based on http://mathforum.org/library/drmath/view/51879.html.
        System.err.println("*** server shut down");
          logger.log(Level.WARNING, "recordRoute cancelled");
    });


import io.grpc.Grpc;
    public StreamObserver<RouteNote> routeChat(final StreamObserver<RouteNote> responseObserver) {
    logger.info("Server started, listening on " + port);
 * A sample gRPC server that serve the RouteGuide (see route_guide.proto) service.
      @Override
        @Override
      // No feature was found, return an unnamed feature.
   */
  /** Stop serving requests and shutdown resources. */
      int top = max(request.getLo().getLatitude(), request.getHi().getLatitude());

    this(Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create()),
          responseObserver.onCompleted();
        Point previous;
   * Our implementation of RouteGuide service.
  }
        public void onError(Throwable t) {
    server.start();
    private static int calcDistance(Point start, Point end) {
        @Override
    Runtime.getRuntime().addShutdownHook(new Thread() {
      double c = 2 * atan2(sqrt(a), sqrt(1 - a));
          // Respond with all previous notes at this location.
     * Receives a stream of message/location pairs, and responds with a stream of all previous
 *

  }
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
import java.util.concurrent.ConcurrentHashMap;
import io.grpc.Server;
     *
import io.grpc.ServerBuilder;
  public RouteGuideServer(int port) throws IOException {
    @Override
    private final ConcurrentMap<Point, List<RouteNote>> routeNotes =

      public void run() {
  private void blockUntilShutdown() throws InterruptedException {
      return new StreamObserver<Point>() {
 * Copyright 2015 The gRPC Authors
          responseObserver.onCompleted();
     * @param request the bounding rectangle for the requested features.
      responseObserver.onNext(checkFeature(request));
import java.util.concurrent.TimeUnit;
  }
          }
 * you may not use this file except in compliance with the License.
      int bottom = min(request.getLo().getLatitude(), request.getHi().getLatitude());
import java.io.IOException;

     * @return an observer to receive the requested route points.
        }
        @Override

     * @param start The starting point
    }
        .build();

            distance += calcDistance(previous, point);
import static java.lang.Math.sin;
      int r = 6371000; // earth radius in meters
    /**
     * Gets the {@link Feature} at the requested {@link Point}. If no feature at that location
   * Await termination on the main thread since the grpc library uses daemon threads.

        public void onCompleted() {
        }
        @Override
      }
        @Override
     */
          + cos(lat1) * cos(lat2) * sin(deltaLon / 2) * sin(deltaLon / 2);
import java.util.logging.Logger;
    public void getFeature(Point request, StreamObserver<Feature> responseObserver) {
        port, RouteGuideUtil.parseFeatures(featureFile));
      for (Feature feature : features) {
  /** Start serving requests. */
    /**
        if (lon >= left && lon <= right && lat >= bottom && lat <= top) {
    /**
          // For each point after the first, add the incremental distance from the previous point to
          long seconds = NANOSECONDS.toSeconds(System.nanoTime() - startTime);
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);

 */
    /**
        if (!RouteGuideUtil.exists(feature)) {
        }
        public void onError(Throwable t) {

    private Feature checkFeature(Point location) {
   *
      return new StreamObserver<RouteNote>() {
    server.start();
        }
     *
        int lat = feature.getLocation().getLatitude();
          RouteGuideServer.this.stop();

    }
     */
     */
        int featureCount;
      };
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final int port;
     * Calculate the distance between two points using the "haversine" formula.
public class RouteGuideServer {
      }
   * Main method.  This comment makes the linter happy.
          if (previous != null) {
  }

              .setFeatureCount(featureCount).setDistance(distance)
          return feature;
   */
    this.port = port;
 * See the License for the specific language governing permissions and
          // the total distance value.
     * Gets a stream of points, and responds with statistics about the "trip": number of points,
          if (RouteGuideUtil.exists(checkFeature(point))) {
/**
          logger.log(Level.WARNING, "routeChat cancelled");
import java.util.Collections;
     * @param responseObserver the observer that will receive the feature at the requested point.


      double lat2 = toRadians(RouteGuideUtil.getLatitude(end));

      return (int) (r * c);
     */
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.logging.Level;
    if (server != null) {
import static java.lang.Math.max;
     * messages at each of those locations.
            && feature.getLocation().getLongitude() == location.getLongitude()) {
import java.util.ArrayList;
     *
    }
    }
  }
    }
  }

          e.printStackTrace(System.err);
          for (RouteNote prevNote : notes.toArray(new RouteNote[0])) {
 * limitations under the License.
  private final Server server;
 * You may obtain a copy of the License at
        public void onNext(Point point) {
     * @param responseObserver an observer to receive the stream of previous messages.
/*
import static java.lang.Math.cos;
   */
 * Unless required by applicable law or agreed to in writing, software
import static java.util.concurrent.TimeUnit.NANOSECONDS;
      responseObserver.onCompleted();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
              .setElapsedTime((int) seconds).build());
      double lat1 = toRadians(RouteGuideUtil.getLatitude(start));
  public void stop() throws InterruptedException {
      for (Feature feature : features) {
     * @return The distance between the points in meters
        } catch (InterruptedException e) {
    @Override
      double deltaLat = lat2 - lat1;
     *
    this(port, RouteGuideUtil.getDefaultFeaturesFile());
    /**
      List<RouteNote> notes = Collections.synchronizedList(new ArrayList<>());
        final long startTime = System.nanoTime();
      double lon2 = toRadians(RouteGuideUtil.getLongitude(end));
  /** Create a RouteGuide server listening on {@code port} using {@code featureFile} database. */
    private List<RouteNote> getOrCreateNotes(Point location) {
      }
        }
          continue;
 * distributed under the License is distributed on an "AS IS" BASIS,
     * @param responseObserver an observer to receive the response summary.
        }
          responseObserver.onNext(RouteSummary.newBuilder().setPointCount(pointCount)
     */
  public void start() throws IOException {
     * @param end The end point
