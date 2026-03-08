  @Test
    }
    try {
  }
  }
  private void delayedCancel(BlockingClientCall<Integer, Integer> biDiStream, String message) {

    // Write after cancel should throw an exception
      assertFalse(biDiStream.write(1));
        public void onNext(Integer value) {
    try {
    assertThat(System.currentTimeMillis() - start).isLessThan(DELAY_MILLIS);
    } catch (StatusException e) {
    assertEquals(Integer.valueOf(20), biDiStream.read(200, TimeUnit.MILLISECONDS));
    }
          if (!autoRequest) {
    void readValueFromClient() {
    }
          // For testing ReqResp actions
 *
    long start = System.currentTimeMillis();
    delayedAddValue(DELAY_MILLIS, 12);
import io.grpc.MethodDescriptor.MethodType;
      channel.shutdownNow();
    } catch (StatusException e) {
    // verify activity !ready and !writeable
    delayedWriteEnable(500);
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,

  }
    void disableAutoRequest() {
            testMethod.sendValueToClient(cur);
  private static final MethodDescriptor<Integer, Integer> BIDI_STREAMING_METHOD =
          throw new RuntimeException(e);
        CallOptions.DEFAULT);
    }
      fail("No exception thrown by read after cancel");
          throw new RuntimeException(e);

        }
  public void testCancel() throws Exception {
    ServerServiceDefinition service = ServerServiceDefinition.builder(
  }
  @Test
  private Server server;
    for (Integer value : values) {
import io.grpc.stub.ServerCallsTest.IntegerMarshaller;
      }
 * Copyright 2023 The gRPC Authors
      if (!autoRequest) {
    assertTrue(biDiStream.isEitherReadOrWriteReady());
    assertEquals(Integer.valueOf(10), biDiStream.read(DELAY_MILLIS, TimeUnit.MILLISECONDS));
    void sendError(Throwable t) {
      serverCallObserver = (ServerCallStreamObserver<Integer>) responseObserver;
package io.grpc.stub;
import static org.junit.Assert.assertNotNull;


          .setRequestMarshaller(new IntegerMarshaller())
        done = biDiStream.write(100, 1, TimeUnit.SECONDS);
    assertTrue(biDiStream.isReadReady());
        CallOptions.DEFAULT);
        CallOptions.DEFAULT);
      autoRequest = false;

  private IntegerTestMethod testMethod;
    Integer[] valuesIn = new Integer[valuesOut.length];
 * You may obtain a copy of the License at
import io.grpc.MethodDescriptor;
    new Thread("delayedHalfClose") {
    // after cancel tests
    delayedAddValue(300, valuesOut);
    timeTaken = System.nanoTime() - start;
          i++;

        logger.info("Read timed out for " + i);
          for (Integer cur : values) {
        @Override
import java.util.concurrent.TimeoutException;
  @Test
      assertThat(e.getMessage()).containsMatch("after.*halfClose.*cancel");
            serverCallObserver.onNext(value);
    Integer value = biDiStream.read(100, TimeUnit.SECONDS);
    testMethod.sendValueToClient(50);

    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
 * limitations under the License.
    ServerCallStreamObserver<Integer> serverCallObserver;
    start = System.nanoTime();
    start = System.currentTimeMillis();
    Integer req = 2;
    }
    }
    delayedCancel(biDiStream, "cancel read");
        .addMethod(BIDI_STREAMING_METHOD, ServerCalls.asyncBidiStreamingCall(testMethod))

        CallOptions.DEFAULT);
    assertFalse(biDiStream.isEitherReadOrWriteReady());
    // read only ready

import io.grpc.inprocess.InProcessChannelBuilder;
import io.grpc.StatusException;
        CallOptions.DEFAULT);
    Integer[] values = {13, 14, 15, 16};
import org.junit.runner.RunWith;
    start = System.nanoTime();
        }

  public void testWriteSuccess_withBlocking() throws Exception {
    assertThat(timeTaken).isLessThan(DELAY_NANOS);
import io.grpc.stub.ServerCalls.BidiStreamingMethod;
    while (!biDiStream.isWriteReady()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
    testMethod.sendValuesToClient(51, 52);
import java.util.logging.Logger;
      start = System.currentTimeMillis();
      }
  }

    assertNotNull(biDiStream.read(DELAY_MILLIS * 2, TimeUnit.MILLISECONDS));
    }.start();
  }

@RunWith(JUnit4.class)
    //  verify activity ready
  }
      start = System.currentTimeMillis();
 * See the License for the specific language governing permissions and
    assertFalse(biDiStream.isWriteReady());
    // both ready
        if ((valuesIn[i] = biDiStream.read(50, TimeUnit.MILLISECONDS)) != null) {
    delayedWriteEnable(500);
  private void delayedAddValue(int delayMillis, Integer... values) {

    if (biDiStream != null) {
          Thread.sleep(BlockingClientCallTest.DELAY_MILLIS);
  @Test
    Status closedStatus = biDiStream.getClosedStatus();

  @Test
          Thread.sleep(delayMillis);
    delayedAddValue(DELAY_MILLIS, values);
  }
          }
  public void sanityTest() throws Exception {
import io.grpc.ServiceDescriptor;
    assertEquals(Integer.valueOf(21), biDiStream.read(200, TimeUnit.MILLISECONDS));
    try {

  private static final Logger logger = Logger.getLogger(BlockingClientCallTest.class.getName());
    delayedWriteEnable(100);
      for (int cur : values) {
    String descr = "too many small numbers";
    }
    assertEquals(descr, closedStatus.getDescription());
        CallOptions.DEFAULT);
    assertThat(timeTaken).isLessThan(DELAY_NANOS * 2);
      serverCallObserver.onError(t);

    biDiStream.halfClose();

    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
    @Override
    long start = System.currentTimeMillis();
    testMethod.disableAutoRequest();
 * Unless required by applicable law or agreed to in writing, software

    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        @Override

      assertThat(System.currentTimeMillis() - start).isLessThan(2 * DELAY_MILLIS);
    biDiStream.write(req, 3, TimeUnit.SECONDS);
      assertNull("Can't disable auto request after invoke has been called", serverCallObserver);
        CallOptions.DEFAULT);
    try {
    new Thread("delayedCancel") {
        }
    try {
      } else {
    assertThat(timeTaken).isLessThan(DELAY_NANOS * 2);
    assertEquals(4, count);
    }
    }
    new Thread("delayedAddValue " + values.length) {
      biDiStream.write(30);
    timeTaken = System.nanoTime() - start;
    channel = InProcessChannelBuilder.forName("go-with-the-flow" + tag).directExecutor().build();



    } catch (TimeoutException t) {
    server = InProcessServerBuilder.forName("go-with-the-flow" + tag).directExecutor()
        try {
      try {
        public void onCompleted() {
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void tearDown() {
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
      @Override
          .setFullMethodName("some/method")
import org.junit.Test;

      assertThat(System.currentTimeMillis() - start).isLessThan(200);
  public static final long DELAY_NANOS = TimeUnit.MILLISECONDS.toNanos(DELAY_MILLIS);
    testMethod.disableAutoRequest();

import static com.google.common.truth.Truth.assertThat;
        try {
    } catch (StatusException e) {

    assertNull(biDiStream.read(2, TimeUnit.SECONDS));
      // ignore since expected
    assertFalse(biDiStream.isReadReady());

    assertTrue(biDiStream.isEitherReadOrWriteReady());
          // no-op
          throw new RuntimeException(e);
      }
import io.grpc.Server;
          .setType(MethodType.BIDI_STREAMING)

import io.grpc.Status.Code;
import static org.junit.Assert.assertTrue;
        CallOptions.DEFAULT);
 * distributed under the License is distributed on an "AS IS" BASIS,
          if (value > 1000) {

    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
    assertThat(timeTaken).isAtLeast(DELAY_NANOS);
      count++;

    // Have server send a value
      fail("write did not throw an exception when called after halfClose");
    assertFalse(biDiStream.isWriteReady());
    long timeTaken = System.nanoTime() - start;
    while (!done) {
  public void testReadsAndWritesInterleaved_BlockingWrites() throws Exception {
    }
    assertThat(System.currentTimeMillis() - start).isLessThan(DELAY_MILLIS);
    int iteration = 0;
    assertTrue(biDiStream.isEitherReadOrWriteReady());


    } catch (IllegalStateException e) {
  }
    assertEquals(Integer.valueOf(50), biDiStream.read());
      Thread.sleep(20);
  @Test
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
      return new StreamObserver<Integer>() {
      Integer readValue = biDiStream.read(DELAY_MILLIS * 2, TimeUnit.MILLISECONDS);
import static org.junit.Assert.assertNull;
    }
    // Neither ready

      fail("Unexpected read success instead of timeout.  Value was: " + value);


  @Test
      }
import io.grpc.ManagedChannel;
    assertFalse(biDiStream.isEitherReadOrWriteReady());
    testMethod.disableAutoRequest();

    assertTrue(biDiStream.isWriteReady());
        Status.FAILED_PRECONDITION.withDescription(descr).asRuntimeException());

    }.start();
        try {
      assertNull(biDiStream.read(2 * DELAY_MILLIS, TimeUnit.MILLISECONDS));
      assertEquals(Status.CANCELLED.getCode(), e.getStatus().getCode());
    }
  public interface Thunk { void apply(); } // supports passing void method w/out args
    boolean autoRequest = true;
      @Override

      } catch (TimeoutException e) {

    }
  }
    delayedWriteEnable(500);
        } catch (InterruptedException e) {
    testMethod.disableAutoRequest();
            serverCallObserver.request(1);
  public void setUp() throws Exception {

      fail("Expected timeout");
  public static final int DELAY_MILLIS = 2000;
    }
    }
 */
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel, BIDI_STREAMING_METHOD,
  }
        biDiStream.read(100, TimeUnit.MILLISECONDS);
    testMethod.sendValueToClient(11);
    assertTrue(biDiStream.write(40));

    assertFalse(biDiStream.isReadReady());
      server.shutdownNow();
 *
    // new read after cancel immediately throws an exception


        CallOptions.DEFAULT);
    public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
    assertThat(System.currentTimeMillis() - start).isLessThan(700);
    assertTrue(biDiStream.isWriteReady());
        } catch (InterruptedException e) {
        serverCallObserver.disableAutoRequest();
        }
    testMethod.sendValuesToClient(20, 21, 22);
    }
    assertNull(biDiStream.read(DELAY_MILLIS * 2, TimeUnit.MILLISECONDS));


    for (int i = 0; i < valuesOut.length && iteration++ < (20 + valuesOut.length); ) {
    delayedVoidMethod(delayMillis, testMethod::readValueFromClient);

  public void testIsActivityReady() throws Exception {

    }
  public void testReadSuccess_withoutBlocking() throws Exception {
          .setResponseMarshaller(new IntegerMarshaller())
    testMethod.disableAutoRequest();
    assertEquals(Code.FAILED_PRECONDITION, closedStatus.getCode());
    // Have server push a value
    assertThat(timeTaken).isGreaterThan(DELAY_NANOS);


import org.junit.After;
    biDiStream.cancel("cancel write", new RuntimeException("Test requested close"));
  @After
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
    try {
      assertEquals(Status.CANCELLED.getCode(), e.getStatus().getCode());
    // Do a writeOrRead
import io.grpc.CallOptions;
import io.grpc.Status;
      public void run() {
      fail("No exception doing write after cancel");
    void halfClose() {
    } catch (IllegalStateException e) {
    testMethod.sendValuesToClient(10, 11, 12);

    long timeTaken = System.nanoTime() - start;
    try {


        }
  @Test
public class BlockingClientCallTest {
      assertFalse(biDiStream.write(2));
    // write only ready


import java.util.concurrent.TimeUnit;
        .build();

import static org.junit.Assert.assertArrayEquals;
          .build();
  public void testClose_withException() throws Exception {
    assertTrue(biDiStream.write(41, 0, TimeUnit.NANOSECONDS));
    assertArrayEquals(valuesOut, valuesIn);
    // One value waiting

      MethodDescriptor.<Integer, Integer>newBuilder()

    long start = System.nanoTime();
    biDiStream.halfClose();
    long tag = System.nanoTime();
    long start = System.currentTimeMillis();
      if (!biDiStream.isWriteReady() && biDiStream.isReadReady()) {
        .addService(service).build().start();
      }
    assertTrue(biDiStream.write(1000, 2 * DELAY_MILLIS, TimeUnit.MILLISECONDS));
    // read terminated
  @Test
    assertTrue(biDiStream.isWriteReady());
        CallOptions.DEFAULT);
    boolean done = false;
 * you may not use this file except in compliance with the License.
    // verify new writes throw an illegalStateException
    int count = 0;
      };
    assertEquals(Integer.valueOf(22), biDiStream.read(200, TimeUnit.MILLISECONDS));
    }

          }

            new ServiceDescriptor("some", BIDI_STREAMING_METHOD))
    // mark complete
  }
  private static class IntegerTestMethod implements BidiStreamingMethod<Integer, Integer> {
    assertFalse(biDiStream.isWriteReady());
        }
      // ignore

      public void run() {
      serverCallObserver.onNext(value);

          method.apply();
        @Override
      assertThat(e.getMessage()).startsWith("FAILED_PRECONDITION");
    delayedVoidMethod(100, testMethod::halfClose);
import static org.junit.Assert.fail;
    long start = System.nanoTime();
      @Override
      Integer value = biDiStream.read(200, TimeUnit.MILLISECONDS);

    }.start();
    }

  private void delayedWriteEnable(int delayMillis) {
          serverCallObserver.onCompleted();
    // Two values waiting
    assertEquals(Code.OK, biDiStream.getClosedStatus().getCode());
      serverCallObserver.request(1);

      biDiStream.cancel("In teardown", null);
      serverCallObserver.onCompleted();

    Integer[] valuesOut = {1001, 10022, 1003};
import org.junit.Before;

    assertEquals(Integer.valueOf(51), biDiStream.read());

          Thread.sleep(delayMillis);
        sendValueToClient(cur);

    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
  }
    assertNotNull(value);
    void sendValueToClient(int value) {
    testMethod.sendError(
    assertEquals(Integer.valueOf(52), biDiStream.read());
import org.junit.runners.JUnit4;
/*
      assertThat(e.getMessage()).contains("cancel");

  }
        public void onError(Throwable t) {
    if (server != null) {
    testMethod.sendValueToClient(40);
    }
      assertNull(biDiStream.read(2, TimeUnit.SECONDS));

    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,
  @Before
import static org.junit.Assert.assertEquals;
  }
  public void testReadNonblocking_whenWriteBlocked() throws Exception {
          biDiStream.cancel(message, new RuntimeException("Test requested close"));
import io.grpc.inprocess.InProcessServerBuilder;
      }
  private void delayedVoidMethod(int delayMillis, Thunk method) {
        }
 *
    assertThat(timeTaken).isLessThan(TimeUnit.MILLISECONDS.toNanos(100));
    private void sendValuesToClient(int ...values) {
  }
      biDiStream.read(1, TimeUnit.SECONDS);
import static org.junit.Assert.assertFalse;

    biDiStream.halfClose();
        } catch (InterruptedException e) {

    assertTrue(biDiStream.isReadReady());
  private BlockingClientCall<Integer, Integer> biDiStream;
    assertNotNull(biDiStream.read(1, TimeUnit.MILLISECONDS));
      assertThat(System.currentTimeMillis() - start).isLessThan(200);
        CallOptions.DEFAULT);
    } catch (TimeoutException ignore) {
  }
}
          }

    assertFalse(biDiStream.isWriteReady());
        CallOptions.DEFAULT);
  @Test
  public void testWriteAfterCloseThrows() throws Exception {
  @Test
    testMethod.sendValueToClient(10);
  public void testReadSuccess_withBlocking() throws Exception {
      }
    assertTrue(biDiStream.isEitherReadOrWriteReady());
    biDiStream = ClientCalls.blockingBidiStreamingCall(channel,  BIDI_STREAMING_METHOD,

  private ManagedChannel channel;
      public void run() {

  }
    if (channel != null) {
    testMethod = new IntegerTestMethod();
      assertEquals(value, readValue);
  public void testReadsAndWritesInterleaved_withBlocking() throws Exception {
import io.grpc.ServerServiceDefinition;
