  /**
    }
    }
    this.random = random;
        info("Result #" + i + ": {0}", feature);
    }
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
          public void onCompleted() {
        });
  @VisibleForTesting



   * features} with a variable delay in between. Prints the statistics when they are sent from the
    asyncStub = RouteGuideGrpc.newStub(channel);
      ex.printStackTrace();
      // Looking for features between 40, -75 and 42, -73.
      @Override
  /** Construct client for accessing RouteGuide server using the existing channel. */
 * Unless required by applicable law or agreed to in writing, software
          public void onError(Throwable t) {
  /**

      client.getFeature(409146138, -746188906);

      }
        Thread.sleep(random.nextInt(1000) + 500);
  /**

 * You may obtain a copy of the License at
   */
    blockingStub = RouteGuideGrpc.newBlockingStub(channel);
      for (int i = 0; i < numPoints; ++i) {
 *
              testHelper.onRpcError(t);
     * Used for verify/inspect error received from server.

  /**
        finishLatch.countDown();

    try {
            }
    }
  void setRandom(Random random) {
 * See the License for the specific language governing permissions and
  }
    }
    requestObserver.onCompleted();

          }
  }
    this.testHelper = testHelper;


          feature.getName(),
      info("Found no feature at {0}, {1}",
    info("*** RecordRoute");
        .setLocation(Point.newBuilder().setLatitude(lat).setLongitude(lon).build()).build();
  private final RouteGuideBlockingStub blockingStub;
    StreamObserver<RouteSummary> responseObserver = new StreamObserver<RouteSummary>() {

    info("*** RouteChat");
            RouteGuideUtil.getLongitude(point));
  }
            .getLatitude(), request.getLocation().getLongitude());
 */
    String target = "localhost:8980";
import io.grpc.ManagedChannel;
          testHelper.onMessage(summary);
    } catch (IOException ex) {
    info("*** ListFeatures: lowLat={0} lowLon={1} hiLat={2} hiLon={3}", lowLat, lowLon, hiLat,
package io.grpc.examples.routeguide;
    }
        warning("RecordRoute Failed: {0}", Status.fromThrowable(t));

  void setTestHelper(TestHelper testHelper) {

        }

    // Mark the end of requests
          }
    }
  }
   * Blocking server-streaming example. Calls listFeatures with a rectangle of interest. Prints each
    } catch (RuntimeException e) {
/*
        if (testHelper != null) {
  /**
    } catch (RuntimeException e) {
      client.listFeatures(400000000, -750000000, 420000000, -730000000);
    } else {
            info("Got message \"{0}\" at {1}, {2}", note.getMessage(), note.getLocation()
    Point request = Point.newBuilder().setLatitude(lat).setLongitude(lon).build();
              newNote("Third message", 10_000_000, 0), newNote("Fourth message", 10_000_000, 10_000_000)};
  private Random random = new Random();

            finishLatch.countDown();
          return;
        if (testHelper != null) {
 * Sample client code that makes gRPC calls to the server.
      for (RouteNote request : requests) {
 *
      CountDownLatch finishLatch = client.routeChat();
   * Only used for helping unit test.
      return;
        Feature feature = features.next();
      public void onCompleted() {
import io.grpc.StatusRuntimeException;
    void onRpcError(Throwable exception);
        System.err.println("");
    /**
  public static void main(String[] args) throws InterruptedException {
import io.grpc.InsecureChannelCredentials;
      // Cancel RPC
      return;
      features = RouteGuideUtil.parseFeatures(RouteGuideUtil.getDefaultFeaturesFile());
      // Feature missing.
 * limitations under the License.

    try {
import java.io.IOException;
  @VisibleForTesting
          }
    Rectangle request =
      warning("RPC failed: {0}", e.getStatus());
import io.grpc.stub.StreamObserver;
  private final RouteGuideStub asyncStub;
        testHelper.onRpcError(e);
import io.grpc.Status;
      throw e;
  interface TestHelper {
    if (!finishLatch.await(1, TimeUnit.MINUTES)) {
    StreamObserver<RouteNote> requestObserver =
      warning("recordRoute can not finish within 1 minutes");

            info("Finished RouteChat");
          {newNote("First message", 0, 0), newNote("Second message", 0, 10_000_000),
 *

    } catch (StatusRuntimeException e) {
    void onMessage(Message message);
   */
    logger.log(Level.WARNING, msg, params);
      }
      // Looking for a valid feature
 * distributed under the License is distributed on an "AS IS" BASIS,
  public RouteGuideClient(Channel channel) {
    if (args.length > 0) {
    // return the latch while receiving happens asynchronously
 * Copyright 2015 The gRPC Authors
import io.grpc.Channel;
            warning("RouteChat Failed: {0}", Status.fromThrowable(t));
      }
            summary.getFeatureCount(), summary.getDistance(), summary.getElapsedTime());
import java.util.logging.Level;

            if (testHelper != null) {
            if (testHelper != null) {
     */
      }
  /**
          testHelper.onMessage(feature);
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    try {
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (testHelper != null) {
          // Sending further requests won't error, but they will just be thrown away.
  }
      requestObserver.onError(e);
      RouteNote[] requests =
import com.google.protobuf.Message;
  public void recordRoute(List<Feature> features, int numPoints) throws InterruptedException {
      client.getFeature(0, 0);
    // Receiving happens asynchronously
     * Used for verify/inspect message received from server.
    info("*** GetFeature: lat={0} lon={1}", lat, lon);

  private static final Logger logger = Logger.getLogger(RouteGuideClient.class.getName());
        // Sleep for a bit before sending the next one.
        info("Sending message \"{0}\" at {1}, {2}", request.getMessage(), request.getLocation()
            + "Travelled {2} meters. It took {3} seconds.", summary.getPointCount(),
    Iterator<Feature> features;
      if (testHelper != null) {
  public void listFeatures(int lowLat, int lowLon, int hiLat, int hiLon) {
      }
    return RouteNote.newBuilder().setMessage(message)


          RouteGuideUtil.getLongitude(feature.getLocation()));
  /** Issues several different requests and then exits. */
 */
    /**
      }
        if (finishLatch.getCount() == 0) {
      // Cancel RPC
            }
            .setLo(Point.newBuilder().setLatitude(lowLat).setLongitude(lowLon).build())
        }
    }

      requestObserver.onError(e);


    try {
import java.util.concurrent.CountDownLatch;
   * Blocking unary call example.  Calls getFeature and prints the response.

    } finally {
      if (!finishLatch.await(1, TimeUnit.MINUTES)) {
    try {
      }
      RouteGuideClient client = new RouteGuideClient(channel);
      client.recordRoute(features, 10);
          // RPC completed or errored before we finished sending.
import java.util.Iterator;
      @Override
    }
import java.util.concurrent.TimeUnit;
  private void info(String msg, Object... params) {

        client.warning("routeChat can not finish within 1 minutes");
  }
          RouteGuideUtil.getLongitude(feature.getLocation()));

            finishLatch.countDown();
          @Override
      feature = blockingStub.getFeature(request);
      public void onError(Throwable t) {
   * server.
  private void warning(String msg, Object... params) {
    final CountDownLatch finishLatch = new CountDownLatch(1);
   */
      features = blockingStub.listFeatures(request);
      // Send numPoints points randomly selected from the features list.
   * Bi-directional example, which can only be asynchronous. Send some chat messages, and print any
/**
    };
      @Override
import java.util.logging.Logger;
   * response feature as it arrives.
      for (int i = 1; features.hasNext(); i++) {
   */
   */
}
        Point point = features.get(index).getLocation();
        System.exit(1);
import io.grpc.Grpc;
  }
import com.google.common.annotations.VisibleForTesting;
    StreamObserver<Point> requestObserver = asyncStub.recordRoute(responseObserver);
        testHelper.onMessage(feature);
          testHelper.onRpcError(t);

        requestObserver.onNext(point);
        System.err.println("Usage: [target]");
import io.grpc.examples.routeguide.RouteGuideGrpc.RouteGuideStub;
        asyncStub.routeChat(new StreamObserver<RouteNote>() {
  }

          public void onNext(RouteNote note) {
        finishLatch.countDown();

  public void getFeature(int lat, int lon) {
  }
   * Only used for unit test, as we do not want to introduce randomness in unit test.
        }
          RouteGuideUtil.getLatitude(feature.getLocation()),
      }
  private RouteNote newNote(String message, int lat, int lon) {
     */
        info("Finished RecordRoute");
    return finishLatch;
      // Record a few randomly selected points from the features file.
    try {
import io.grpc.examples.routeguide.RouteGuideGrpc.RouteGuideBlockingStub;
      // Send and receive some notes.
  @VisibleForTesting
    if (RouteGuideUtil.exists(feature)) {
    List<Feature> features;
            .setHi(Point.newBuilder().setLatitude(hiLat).setLongitude(hiLon).build()).build();
        Rectangle.newBuilder()
        testHelper.onRpcError(e);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        requestObserver.onNext(request);
  }
        }
      if (testHelper != null) {
      public void onNext(RouteSummary summary) {
      throw e;
   * Async client-streaming example. Sends {@code numPoints} randomly chosen points from {@code
public class RouteGuideClient {
  }
      }
 * you may not use this file except in compliance with the License.

    logger.log(Level.INFO, msg, params);
 * Licensed under the Apache License, Version 2.0 (the "License");
      if ("--help".equals(args[0])) {
          @Override
        info("Finished trip with {0} points. Passed {1} features. "
      }
    Feature feature;
    final CountDownLatch finishLatch = new CountDownLatch(1);
  private TestHelper testHelper;
        System.err.println("  target  The server to connect to. Defaults to " + target);

    requestObserver.onCompleted();
    } catch (StatusRuntimeException e) {
              testHelper.onMessage(note);
          RouteGuideUtil.getLatitude(feature.getLocation()),

   */
        int index = random.nextInt(features.size());
        .build();
   * chat messages that are sent from the server.
        if (testHelper != null) {

      target = args[0];
import java.util.Random;
      }

    // Mark the end of requests
          @Override
import java.util.List;
      info("Found feature called \"{0}\" at {1}, {2}",
  }
                .getLatitude(), note.getLocation().getLongitude());
  public CountDownLatch routeChat() {
      warning("RPC failed: {0}", e.getStatus());
        info("Visiting point {0}, {1}", RouteGuideUtil.getLatitude(point),
        hiLon);
