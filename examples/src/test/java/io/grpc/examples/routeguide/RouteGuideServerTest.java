    result = routeNoteCaptor.getAllValues().get(timesOnNext - 2);
    Point p2 = Point.newBuilder().setLongitude(2).setLatitude(2).build();
import org.junit.Rule;
    inProcessChannel = grpcCleanup.register(



import io.grpc.inprocess.InProcessServerBuilder;
        .setLocation(Point.newBuilder().setLongitude(4).setLatitude(4).build())
    assertTrue(latch.await(1, TimeUnit.SECONDS));

    Feature f4 = Feature.newBuilder()
    RouteGuideGrpc.RouteGuideStub stub = RouteGuideGrpc.newStub(inProcessChannel);
 */
  }
    verify(responseObserver, timeout(100).times(++timesOnNext)).onNext(routeNoteCaptor.capture());
    verify(responseObserver, timeout(100).times(timesOnNext)).onNext(routeNoteCaptor.capture());
        .build();
    features.add(f1);
    final List<Feature> result = new ArrayList<Feature>();
/**
            latch.countDown();

  public void recordRoute() {
    verify(responseObserver, never()).onNext(any(RouteNote.class));
    feature = stub.getFeature(point);
          @Override
 */
    // run

    RouteGuideGrpc.RouteGuideStub stub = RouteGuideGrpc.newStub(inProcessChannel);
    features.add(f4);
 *

        .setLo(Point.newBuilder().setLongitude(0).setLatitude(0).build())
    Point p1 = Point.newBuilder().setLongitude(1000).setLatitude(1000).build();
    assertEquals("m3", result.getMessage());
public class RouteGuideServerTest {
    StreamObserver<RouteNote> requestObserver = stub.routeChat(responseObserver);
import io.grpc.testing.GrpcCleanupRule;
    requestObserver.onNext(n6);
    Feature f2 = Feature.newBuilder().setLocation(p2).setName("f2").build();
    Feature f3 = Feature.newBuilder()
 * For demonstrating how to write gRPC unit test only.
 *
          }
  public void getFeature() {
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();


  @Test
  /**

    Feature f4 = Feature.newBuilder().setLocation(p4).build(); // unamed
 * directExecutor() makes it easier to have deterministic tests.
    // Create a client channel and register for automatic graceful shutdown.
  @Test
    requestObserver.onCompleted();
    assertEquals(unnamedFeature, feature);
    requestObserver.onNext(p3);
          public void onError(Throwable t) {
  private ManagedChannel inProcessChannel;
          }
    verify(responseObserver, never()).onNext(any(RouteNote.class));

  @Test

    verify(responseObserver, timeout(100)).onCompleted();
        .setLocation(Point.newBuilder().setLongitude(3).setLatitude(3).build())
 * Unit tests for {@link RouteGuideServer}.
    requestObserver.onNext(p1);

import java.util.Collection;
    assertEquals(p1, result.getLocation());

 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.examples.routeguide;
    Point p3 = Point.newBuilder().setLongitude(3000).setLatitude(3000).build();
    Point point = Point.newBuilder().setLongitude(1).setLatitude(1).build();
    assertEquals(p2, result.getLocation());
    assertEquals(2, summary.getFeatureCount());
import static org.mockito.Mockito.timeout;
    assertEquals(namedFeature, feature);
    timesOnNext += 2;

import io.grpc.ManagedChannel;
    assertEquals("m5", result.getMessage());
 * See the License for the specific language governing permissions and
    features.add(f3);
  public void listFeatures() throws Exception {
    features.add(f2);
    Rectangle rect = Rectangle.newBuilder()
    verify(responseObserver, timeout(100).times(timesOnNext)).onNext(routeNoteCaptor.capture());
  }
import org.junit.runner.RunWith;
import static org.mockito.Mockito.verify;

        InProcessServerBuilder.forName(serverName).directExecutor(), 0, features);
    requestObserver.onCompleted();
          public void onCompleted() {
    verify(responseObserver, never()).onError(any(Throwable.class));
import static org.junit.Assert.assertTrue;
    // Use directExecutor for both InProcessServerBuilder and InProcessChannelBuilder can reduce the
    features.add(f3);

    RouteNote n2 = RouteNote.newBuilder().setLocation(p2).setMessage("m2").build();
    StreamObserver<Point> requestObserver = stub.recordRoute(responseObserver);
    Point p4 = Point.newBuilder().setLongitude(4000).setLatitude(4000).build();
import static org.mockito.Mockito.mock;
    verify(responseObserver, timeout(100)).onCompleted();
    // Generate a unique in-process server name.
import java.util.concurrent.CountDownLatch;
  public void routeChat() {
 * {@link io.grpc.examples.helloworld.HelloWorldServerTest}.

    server = new RouteGuideServer(

        new StreamObserver<Feature>() {
 * You may obtain a copy of the License at
    requestObserver.onNext(p4);
    Feature f1 = Feature.newBuilder()
    ArgumentCaptor<RouteNote> routeNoteCaptor = ArgumentCaptor.forClass(RouteNote.class);
        .setLocation(Point.newBuilder().setLongitude(2).setLatitude(2).build())


 * Licensed under the Apache License, Version 2.0 (the "License");
        (StreamObserver<RouteSummary>) mock(StreamObserver.class);
   */
    verify(responseObserver, never()).onError(any(Throwable.class));
    assertEquals(45, summary.getDistance()); // 45 is the hard coded distance from p1 to p4.
    String serverName = InProcessServerBuilder.generateName();
 *
  @After
  @Test
    StreamObserver<RouteNote> responseObserver =
        .setHi(Point.newBuilder().setLongitude(10).setLatitude(10).build())
import org.junit.After;
import io.grpc.inprocess.InProcessChannelBuilder;
    result = routeNoteCaptor.getAllValues().get(timesOnNext - 3);
            result.add(value);
    server.start();
 * <p>For basic unit test examples see {@link io.grpc.examples.helloworld.HelloWorldClientTest} and
    features.add(namedFeature);
    features.add(f1);
    Feature unnamedFeature = Feature.newBuilder()
    // allow some ms to let client receive the response. Similar usage later on.
    assertEquals("m1", result.getMessage());
 * Unless required by applicable law or agreed to in writing, software
    final CountDownLatch latch = new CountDownLatch(1);
        .build(); // not inside rect

    stub.listFeatures(rect, responseObserver);
    requestObserver.onNext(n1);
    int timesOnNext = 0;
        };
import org.mockito.ArgumentCaptor;
        .build();

    assertEquals(p1, result.getLocation());
    requestObserver.onNext(n5);
    timesOnNext += 3;
import java.util.List;
    assertEquals(p1, result.getLocation());
    // needed if no directExecutor were used, just for demo purpose.

    verify(responseObserver, timeout(100)).onNext(routeSummaryCaptor.capture());
    routeNoteCaptor = ArgumentCaptor.forClass(RouteNote.class);
import org.junit.Before;
    RouteNote n1 = RouteNote.newBuilder().setLocation(p1).setMessage("m1").build();
        .setName("name").setLocation(point).build();
  }
import static junit.framework.TestCase.fail;
import java.util.Arrays;
    server.stop();
    features.add(f2);
    requestObserver.onNext(p2);

    // feature found in the server
    StreamObserver<Feature> responseObserver =
    Feature feature = stub.getFeature(point);
import io.grpc.stub.StreamObserver;
    verify(responseObserver, timeout(100).times(++timesOnNext)).onNext(routeNoteCaptor.capture());
    features.add(f4);

  }
    result = routeNoteCaptor.getAllValues().get(timesOnNext - 1);
    result = routeNoteCaptor.getAllValues().get(timesOnNext - 2);
  private RouteGuideServer server;
    RouteNote n5 = RouteNote.newBuilder().setLocation(p1).setMessage("m5").build();

        InProcessChannelBuilder.forName(serverName).directExecutor().build());
    features = new ArrayList<>();
          public void onNext(Feature value) {
        .setName("f1")
    Feature f1 = Feature.newBuilder().setLocation(p1).build(); // unamed

    Point p1 = Point.newBuilder().setLongitude(1).setLatitude(1).build();
    result = routeNoteCaptor.getAllValues().get(timesOnNext - 1);
    routeNoteCaptor = ArgumentCaptor.forClass(RouteNote.class);
 * you may not use this file except in compliance with the License.
    Feature f2 = Feature.newBuilder()
    StreamObserver<RouteSummary> responseObserver =
    RouteNote n3 = RouteNote.newBuilder().setLocation(p1).setMessage("m3").build();
        .setName("f2")
    RouteNote n4 = RouteNote.newBuilder().setLocation(p2).setMessage("m4").build();
        .setName("f3")
    @SuppressWarnings("unchecked")
import static org.junit.Assert.assertEquals;
  public void tearDown() throws Exception {
    assertEquals("m1", result.getMessage());
    assertEquals("m1", result.getMessage());
    assertEquals("m3", result.getMessage());
    RouteGuideGrpc.RouteGuideStub stub = RouteGuideGrpc.newStub(inProcessChannel);
    assertEquals("m2", result.getMessage());
  }

        .build(); // unamed
import java.util.ArrayList;
    routeNoteCaptor = ArgumentCaptor.forClass(RouteNote.class);
    @SuppressWarnings("unchecked")
 * distributed under the License is distributed on an "AS IS" BASIS,
          @Override
    assertEquals(Arrays.asList(f2, f3), result);
    ArgumentCaptor<RouteSummary> routeSummaryCaptor = ArgumentCaptor.forClass(RouteSummary.class);
@RunWith(JUnit4.class)
import org.junit.Test;
 *
  public void setUp() throws Exception {
    // usage timeouts and latches in test. But we still add timeout and latches where they would be
 * Not intended to provide a high code coverage or to test every major usecase.
  }
   * This rule manages automatic graceful shutdown for the registered channel at the end of test.
          @Override
}
        .setLocation(Point.newBuilder().setLongitude(-1).setLatitude(-1).build())
    requestObserver.onNext(n2);
    RouteSummary summary = routeSummaryCaptor.getValue();
          }
  @Rule
    verify(responseObserver, never()).onNext(any(RouteNote.class));

        (StreamObserver<RouteNote>) mock(StreamObserver.class);



 *
    requestObserver.onNext(n3);
/*
    assertEquals(p1, result.getLocation());
    // setup
import static org.mockito.Mockito.never;
 * Copyright 2016 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
    // verify
        .setName("").setLocation(point).build();
            fail();
    assertEquals(p1, result.getLocation());
        .build();
    RouteGuideGrpc.RouteGuideBlockingStub stub = RouteGuideGrpc.newBlockingStub(inProcessChannel);
    RouteNote result = routeNoteCaptor.getValue();
  private Collection<Feature> features;


import java.util.concurrent.TimeUnit;
    RouteNote n6 = RouteNote.newBuilder().setLocation(p1).setMessage("m6").build();
import org.junit.runners.JUnit4;
    requestObserver.onNext(n4);
    Feature namedFeature = Feature.newBuilder()
    result = routeNoteCaptor.getAllValues().get(timesOnNext - 1);
    assertEquals(p1, result.getLocation());
    Feature f3 = Feature.newBuilder().setLocation(p3).setName("f3").build();
    // feature not found in the server
    Point p2 = Point.newBuilder().setLongitude(2000).setLatitude(2000).build();
  @Before
import static org.mockito.ArgumentMatchers.any;
    verify(responseObserver, never()).onNext(any(RouteSummary.class));
