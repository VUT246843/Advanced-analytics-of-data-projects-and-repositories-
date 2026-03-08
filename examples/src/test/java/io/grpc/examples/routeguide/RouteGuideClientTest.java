 *
        };
              public void onError(Throwable t) {
        };

    responseObserverRef.get().onNext(fakeResponse2);
            Point.newBuilder().setLatitude(10_000_000).setLongitude(10_000_000).build()
    assertTrue(latch.await(1, TimeUnit.SECONDS));
        InProcessChannelBuilder.forName(serverName).directExecutor().build()));
                 rectangleDelivered.get());
        new RouteGuideImplBase() {
    Point requestPoint =  Point.newBuilder().setLatitude(-1).setLongitude(-1).build();
    verify(testHelper, never()).onRpcError(any(Throwable.class));
              final StreamObserver<RouteNote> responseObserver) {
    client.getFeature(-1, -1);
          public void listFeatures(Rectangle rectangle, StreamObserver<Feature> responseObserver) {
    final AtomicReference<Rectangle> rectangleDelivered = new AtomicReference<Rectangle>();
        };
  /**
  }
          }
          isForSleep = ! isForSleep;
    assertEquals(fakeError.getStatus(), Status.fromThrowable(errorCaptor.getValue()));
        .setPointCount(7)
    assertEquals(requestPoint, pointDelivered.get());
    final List<RouteNote> notesDelivered = new ArrayList<>();
 * Not intended to provide a high code coverage or to test every major usecase.
    final StatusRuntimeException fakeError = new StatusRuntimeException(Status.INVALID_ARGUMENT);
import java.util.ArrayList;
            pointDelivered.set(point);
  }
          @Override
        new RouteGuideImplBase() {

    RouteGuideImplBase getFeatureImpl =

            return requestObserver;
              }
        };
  /**

        .newBuilder()
    assertTrue(allRequestsDelivered.await(1, TimeUnit.SECONDS));
  /**
   * This rule manages automatic graceful shutdown for the registered server at the end of test.
              @Override
import io.grpc.testing.GrpcCleanupRule;
  private final TestHelper testHelper = mock(TestHelper.class);


                responseObserver.onNext(value);
         * Returns a number deterministically. If the random number is for sleep time, then return
  private final MutableHandlerRegistry serviceRegistry = new MutableHandlerRegistry();
    client.routeChat().await(1, TimeUnit.SECONDS);
            rectangleDelivered.set(rectangle);
  public void setUp() throws Exception {
            // send an error immediately
            responseObserver.onCompleted();
            responseObserver.onError(fakeError);
          }
    verify(testHelper).onRpcError(errorCaptor.capture());
  }

      new Random() {
   * Example for testing async client-streaming.
import java.util.concurrent.CountDownLatch;
              final StreamObserver<RouteSummary> responseObserver) {
    String serverName = InProcessServerBuilder.generateName();
              }
        {"First message", "Second message", "Third message", "Fourth message"};
        Feature.newBuilder().setName("feature 1").build();
import org.junit.Rule;
                messagesDelivered.add(value.getMessage());

    verify(testHelper).onRpcError(errorCaptor.capture());

    final StatusRuntimeException fakeError = new StatusRuntimeException(Status.INVALID_ARGUMENT);

  /**
    Point requestPoint =  Point.newBuilder().setLatitude(-1).setLongitude(-1).build();
            StreamObserver<RouteNote> requestObserver = new StreamObserver<RouteNote>() {
          public StreamObserver<Point> recordRoute(StreamObserver<RouteSummary> responseObserver) {
        new RouteGuideImplBase() {
          }
  /**
        /**

              }
    final List<RouteNote> notesDelivered = new ArrayList<>();
        new AtomicReference<StreamObserver<RouteNote>>();

        messagesDelivered);
import io.grpc.util.MutableHandlerRegistry;
  /**
              public void onCompleted() {
              public void onCompleted() {
    // implement the fake service
            };
    serviceRegistry.addService(listFeaturesImpl);
            // send two response messages

              @Override
    verify(testHelper, never()).onRpcError(any(Throwable.class));

  @Test
              @Override
    final Feature responseFeature =
            requestFeature1.getLocation()),
    RouteGuideImplBase routeChatImpl =
 * For demonstrating how to write gRPC unit test only.


          @Override
    responseObserverRef.get().onNext(fakeResponse1);
  }

  public void listFeatures() {
import io.grpc.inprocess.InProcessServerBuilder;
import static org.mockito.ArgumentMatchers.any;
        Feature.newBuilder().setName("dummyFeature").setLocation(responsePoint).build();


import io.grpc.StatusRuntimeException;

          public void getFeature(Point point, StreamObserver<Feature> responseObserver) {
    Point point2 = Point.newBuilder().setLatitude(2).setLongitude(2).build();
                     .build(),
              @Override
 * See the License for the specific language governing permissions and
            requestFeature2.getLocation(),

            StreamObserver<Point> requestObserver = new StreamObserver<Point>() {
    RouteNote fakeResponse1 = RouteNote.newBuilder().setMessage("dummy msg1").build();
            // send one response message

    // implement the fake service
              public void onError(Throwable t) {
import java.util.List;
            // let the rpc fail
 * <p>For basic unit test examples see {@link io.grpc.examples.helloworld.HelloWorldClientTest} and
              @Override

          }
import java.util.Arrays;
    final List<Feature> features = Arrays.asList(requestFeature1);
    final AtomicReference<Rectangle> rectangleDelivered = new AtomicReference<Rectangle>();
  @Before
    serviceRegistry.addService(recordRouteImpl);
          @Override
    // implement the fake service
            responseObserver.onError(fakeError);
              }
                allRequestsDelivered.countDown();
    assertEquals("First message", notesDelivered.get(0).getMessage());

        Arrays.asList("First message", "Second message", "Third message", "Fourth message"),
    // implement the fake service
            Point.newBuilder().setLatitude(0).setLongitude(10_000_000).build(),
          public StreamObserver<Point> recordRoute(
              }
    // Use a mutable service registry for later registering the service impl for each test case.
    client.setRandom(noRandomness);
          @Override
 * Unit tests for {@link RouteGuideClient}.
  public void recordRoute_serverError() throws Exception {
        new RouteGuideImplBase() {
    RouteGuideImplBase recordRouteImpl =
    ArgumentCaptor<Throwable> errorCaptor = ArgumentCaptor.forClass(Throwable.class);
                pointsDelivered.add(value);
@RunWith(JUnit4.class)
  public void routeChat_echoResponse() throws Exception {
                notesDelivered.add(value);

    final Feature requestFeature1 =

    final Feature responseFeature2 = Feature.newBuilder().setName("feature 2").build();
        Feature.newBuilder().setLocation(point1).build();

    responseObserverRef.get().onCompleted();
        Arrays.asList(
                     .setLo(Point.newBuilder().setLatitude(1).setLongitude(2).build())
              @Override
    assertEquals(fakeError.getStatus(), Status.fromThrowable(errorCaptor.getValue()));
    Point point3 = Point.newBuilder().setLatitude(3).setLongitude(3).build();
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Generate a unique in-process server name.
            };

import java.util.concurrent.atomic.AtomicReference;
              }
import org.junit.Before;
    // let server complete.
        boolean isForSleep;
    client.setTestHelper(testHelper);
          public void getFeature(Point point, StreamObserver<Feature> responseObserver) {
   */
   */
 * {@link io.grpc.examples.helloworld.HelloWorldServerTest}.
  @Rule
         */
   */
    // Let the server send out two simple response messages
  }
          public void listFeatures(Rectangle rectangle, StreamObserver<Feature> responseObserver) {

  @Test
    assertEquals(fakeError.getStatus(), Status.fromThrowable(errorCaptor.getValue()));
 * Copyright 2016 The gRPC Authors
        };
 * Unless required by applicable law or agreed to in writing, software
              public void onNext(RouteNote value) {
              @Override
    assertEquals(Rectangle.newBuilder()
        };

    verify(testHelper).onRpcError(errorCaptor.capture());
            responseObserver.onError(fakeError);

    final AtomicReference<Point> pointDelivered = new AtomicReference<Point>();
  public void recordRoute() throws Exception {
    serviceRegistry.addService(getFeatureImpl);
  @Test
/**
/*
              }
   * Example for testing bi-directional call.
  private RouteGuideClient client;
              }
    RouteGuideImplBase routeChatImpl =
    RouteGuideImplBase recordRouteImpl =
              }
          @Override

import static org.junit.Assert.assertTrue;
              }
    Point point1 = Point.newBuilder().setLatitude(1).setLongitude(1).build();
  @Test
  }
            // complete the response
    client.listFeatures(1, 2, 3, 4);
                 rectangleDelivered.get());
   */
              }
    final List<Point> pointsDelivered = new ArrayList<>();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Example for testing blocking server-streaming.
    final StatusRuntimeException fakeError = new StatusRuntimeException(Status.PERMISSION_DENIED);
import org.junit.runners.JUnit4;
 *
   */
  @Test
    client.recordRoute(features, 4);


    String[] messages =
                locationsDelivered.add(value.getLocation());
  }
    serviceRegistry.addService(getFeatureImpl);
        int index;
                responseObserver.onCompleted();
                     .setLo(Point.newBuilder().setLatitude(1).setLongitude(2).build())


        };
                responseObserver.onCompleted();
        new RouteGuideImplBase() {
  @Test

import java.util.Random;

              }


            return requestObserver;
  /**
 * you may not use this file except in compliance with the License.
    assertEquals(
   */
        new RouteGuideImplBase() {
    final StatusRuntimeException fakeError = new StatusRuntimeException(Status.DATA_LOSS);
          @Override
 * directExecutor() makes it easier to have deterministic tests.
  public void listFeatures_error() {
}
              public void onError(Throwable t) {

              }
   * Example for testing blocking unary call.

    CountDownLatch latch = client.routeChat();
    final CountDownLatch allRequestsDelivered = new CountDownLatch(1);
    verify(testHelper).onMessage(fakeResponse);


        requestFeature1, requestFeature2, requestFeature3);
            StreamObserver<Point> requestObserver = new StreamObserver<Point>() {
    assertEquals(fakeError.getStatus(), Status.fromThrowable(errorCaptor.getValue()));
            StreamObserver<RouteNote> requestObserver = new StreamObserver<RouteNote>() {
    final List<Point> locationsDelivered = new ArrayList<>();

 */
 * You may obtain a copy of the License at
            responseObserver.onNext(responseFeature);
    verify(testHelper).onMessage(responseFeature1);
import static org.mockito.Mockito.verify;
                responseObserver.onCompleted();


              public void onError(Throwable t) {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.examples.routeguide.RouteGuideClient.TestHelper;
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    verify(testHelper).onMessage(responseFeature1);
    serviceRegistry.addService(routeChatImpl);
   */
    verify(testHelper).onMessage(responseFeature);

    RouteGuideImplBase routeChatImpl =
              public void onNext(Point value) {
        pointsDelivered);
 * limitations under the License.
    for (int i = 0; i < 4; i++) {
 *
    RouteGuideImplBase listFeaturesImpl =
        public int nextInt(int bound) {
              public void onCompleted() {
    verify(testHelper).onRpcError(errorCaptor.capture());
  }
      };
    // request message sent and delivered for four times
    RouteGuideImplBase listFeaturesImpl =
        new RouteGuideImplBase() {
    RouteNote fakeResponse2 = RouteNote.newBuilder().setMessage("dummy msg2").build();
          @Override
    client.recordRoute(features, 4);
          }
    // implement the fake service
    final Feature responseFeature1 =
        Feature.newBuilder().setLocation(point2).build();
          @Override

    client.setRandom(noRandomness);
          int retVal = isForSleep ? -500 : (index++ % bound);
import static org.mockito.Mockito.never;
 *
    serviceRegistry.addService(recordRouteImpl);
        };
            return requestObserver;
        .setDistance(9)

    client = new RouteGuideClient(grpcCleanup.register(
  public void routeChat_errorResponse() throws Exception {
  /**
            responseObserver.onNext(responseFeature1);

            rectangleDelivered.set(rectangle);
          @Override
      verify(testHelper).onMessage(notesDelivered.get(i));
import org.mockito.ArgumentCaptor;
    serviceRegistry.addService(listFeaturesImpl);
            Point.newBuilder().setLatitude(0).setLongitude(0).build(),
    // implement the fake service
    serviceRegistry.addService(routeChatImpl);
              final StreamObserver<RouteNote> responseObserver) {
        }
import org.junit.runner.RunWith;
    client.routeChat().await(1, TimeUnit.SECONDS);
    final RouteSummary fakeResponse = RouteSummary
    RouteGuideImplBase getFeatureImpl =
  public void getFeature() {
          }
            requestFeature3.getLocation(),
        .build();
   * Example for testing async client-streaming.

            };
         * -500 so that {@code Thread.sleep(random.nextInt(1000) + 500)} sleeps 0 ms. Otherwise, it
            };
            Point.newBuilder().setLatitude(10_000_000).setLongitude(0).build(),
    }
            StreamObserver<RouteNote> requestObserver = new StreamObserver<RouteNote>() {
  @Test
import static org.mockito.Mockito.mock;

        new RouteGuideImplBase() {
                notesDelivered.add(value);

    // send requestFeature1, requestFeature2, requestFeature3, and then requestFeature1 again
    final List<Feature> features = Arrays.asList(
   * Example for testing bi-directional call.
        locationsDelivered);
    verify(testHelper, never()).onRpcError(any(Throwable.class));
              public void onNext(Point value) {
        .setElapsedTime(10)
    final List<String> messagesDelivered = new ArrayList<>();
package io.grpc.examples.routeguide;
    assertEquals(Rectangle.newBuilder()
    Point point1 = Point.newBuilder().setLatitude(1).setLongitude(1).build();
              }
            responseObserverRef.set(responseObserver);

import io.grpc.stub.StreamObserver;
   */
                     .build(),

 */
import java.util.concurrent.TimeUnit;
 *     http://www.apache.org/licenses/LICENSE-2.0


              @Override
        Arrays.asList(
import com.google.protobuf.Message;
              @Override
          }
            responseObserver.onCompleted();

    // implement the fake service
import io.grpc.Status;
      assertEquals(messages[i], notesDelivered.get(i).getMessage());

    assertEquals(requestPoint, pointDelivered.get());
    verify(testHelper).onMessage(responseFeature2);
    serviceRegistry.addService(routeChatImpl);

    // start routeChat
    final AtomicReference<StreamObserver<RouteNote>> responseObserverRef =

                responseObserver.onError(t);
              @Override
import org.junit.Test;
              @Override
        Feature.newBuilder().setLocation(point1).build();
    verify(testHelper, never()).onMessage(any(Message.class));
  }
          }
    final AtomicReference<Point> pointDelivered = new AtomicReference<Point>();
              public void onNext(RouteNote value) {
              public void onNext(RouteNote value) {
        .fallbackHandlerRegistry(serviceRegistry).directExecutor().build().start());
        .setFeatureCount(8)
              @Override
   * Example for testing blocking unary call.
              @Override
  /**
  private final Random noRandomness =
        };
        Feature.newBuilder().setLocation(point3).build();
   */
import io.grpc.examples.routeguide.RouteGuideGrpc.RouteGuideImplBase;
    // implement the fake service
import io.grpc.inprocess.InProcessChannelBuilder;
                responseObserver.onError(fakeError);
                responseObserver.onNext(fakeResponse);
public class RouteGuideClientTest {
            requestFeature1.getLocation(),
  @Test
        new RouteGuideImplBase() {
              public void onError(Throwable t) {
    verify(testHelper).onMessage(fakeResponse1);
                     .setHi(Point.newBuilder().setLatitude(3).setLongitude(4).build())
    // Allow some timeout for verify() if not using directExecutor
    ArgumentCaptor<Throwable> errorCaptor = ArgumentCaptor.forClass(Throwable.class);
        @Override
import static org.junit.Assert.assertEquals;
    Point responsePoint = Point.newBuilder().setLatitude(-123).setLongitude(-123).build();
 *
    verify(testHelper).onMessage(fakeResponse2);
   * Example for testing bi-directional call.
            responseObserver.onNext(responseFeature2);
  }

              @Override
            return requestObserver;
            return requestObserver;

              }
    final Feature responseFeature1 = Feature.newBuilder().setName("feature 1").build();
   * Example for testing blocking server-streaming.
          }
    client.listFeatures(1, 2, 3, 4);
    grpcCleanup.register(InProcessServerBuilder.forName(serverName)
    verify(testHelper, never()).onRpcError(any(Throwable.class));
    // and verify that the client receives them.
  public void routeChat_simpleResponse() throws Exception {
            pointDelivered.set(point);
          public StreamObserver<RouteNote> routeChat(
    ArgumentCaptor<Throwable> errorCaptor = ArgumentCaptor.forClass(Throwable.class);
          public StreamObserver<RouteNote> routeChat(StreamObserver<RouteNote> responseObserver) {
    Feature requestFeature2 =
    verify(testHelper, never()).onRpcError(any(Throwable.class));
          return retVal;
    Feature requestFeature1 =
    assertEquals(
  public void getFeature_error() {
    assertEquals(
  /**
            };
        ),
  @Test
    // implement the fake service
    ArgumentCaptor<Throwable> errorCaptor = ArgumentCaptor.forClass(Throwable.class);
          public StreamObserver<RouteNote> routeChat(
         * is for list index, then return incrementally (and cyclically).
                     .setHi(Point.newBuilder().setLatitude(3).setLongitude(4).build())
              public void onCompleted() {
   */
    client.getFeature(-1, -1);
            responseObserver.onNext(responseFeature1);

              public void onCompleted() {
              @Override

    Feature requestFeature3 =
