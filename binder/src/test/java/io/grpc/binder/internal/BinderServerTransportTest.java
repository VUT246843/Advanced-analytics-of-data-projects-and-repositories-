        .build();
      this.binderDecorator = binderDecorator;
import io.grpc.ServerStreamTracer;

    List<ServerStreamTracer.Factory> streamTracerFactories;
@RunWith(RobolectricTestRunner.class)
 * Licensed under the Apache License, Version 2.0 (the "License");
        .transact(anyInt(), any(Parcel.class), isNull(), anyInt());

    shadowOf(Looper.getMainLooper()).idle();
    public BinderServerTransportBuilder setAttributes(Attributes attributes) {
    assertThat(transportListener.isTerminated()).isTrue();
import io.grpc.internal.MockServerTransportListener;

 *
import org.mockito.Mock;

    transport.start(transportListener);
    }
      return this;

  // Provide defaults so that we can "include only relevant details in tests."
  BinderServerTransport transport;
    shadowOf(Looper.getMainLooper()).idle();
        .setCallbackBinder(mockBinder);
  }
    // Make the binder fail the setup transaction.
package io.grpc.binder.internal;
  }
 * limitations under the License.
  BinderServerTransportBuilder newBinderServerTransportBuilder() {
import io.grpc.internal.FixedObjectPool;
    assertThat(transportListener.isTerminated()).isTrue();
import android.os.Parcel;
}
 * you may not use this file except in compliance with the License.

import io.grpc.Status;
import io.grpc.internal.ObjectPool;
 * convers edge cases not exercised by AbstractTransportTest, but it deals with the
      this.callbackBinder = callbackBinder;
 *

    transport = newBinderServerTransportBuilder().setCallbackBinder(mockBinder).build();
    shadowOf(Looper.getMainLooper()).idle();
    transport.shutdownNow(Status.UNKNOWN.withDescription("reasons"));
  public void setUp() throws Exception {

  private final ScheduledExecutorService executorService = new MainThreadScheduledExecutorService();
  public void testStartAfterShutdownNoIdle() throws Exception {
import org.junit.Rule;
import static com.google.common.truth.Truth.assertThat;
  @Test
    shadowOf(Looper.getMainLooper()).idle();
import android.os.RemoteException;
  }
import android.os.Looper;
    Attributes attributes;
import java.util.concurrent.ScheduledExecutorService;

    assertThat(transportListener.isTerminated()).isTrue();

  public void testClientBinderIsDeadOnArrival() throws Exception {
        ObjectPool<ScheduledExecutorService> executorServicePool) {
import org.mockito.junit.MockitoJUnit;
 * Copyright 2020 The gRPC Authors
/**

    transport = newBinderServerTransportBuilder().build();
        OneWayBinderProxy.Decorator binderDecorator) {
    OneWayBinderProxy.Decorator binderDecorator;
      this.attributes = attributes;
    transport.shutdownNow(Status.UNKNOWN.withDescription("reasons"));
    public BinderServerTransportBuilder setExecutorServicePool(
  @Mock IBinder mockBinder;

        .setBinderDecorator(OneWayBinderProxy.IDENTITY_DECORATOR)

 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runner.RunWith;
    doThrow(new RemoteException())
import static org.robolectric.Shadows.shadowOf;
    }
  @Test
    shadowOf(Looper.getMainLooper()).idle();
  }
  }
        List<ServerStreamTracer.Factory> streamTracerFactories) {
import static org.mockito.ArgumentMatchers.isNull;
    transport.start(transportListener);
import static org.mockito.Mockito.doThrow;
    return new BinderServerTransportBuilder()

 * distributed under the License is distributed on an "AS IS" BASIS,

    IBinder callbackBinder;
      this.executorServicePool = executorServicePool;
        .setCallbackBinder(new FakeDeadBinder())
 * Unless required by applicable law or agreed to in writing, software
      return this;
import java.util.List;
    }
import org.junit.Test;
        .when(mockBinder)
public final class BinderServerTransportTest {
  @Rule public MockitoRule mocks = MockitoJUnit.rule();
      return this;
          executorServicePool, attributes, streamTracerFactories, binderDecorator, callbackBinder);
    transport.start(transportListener);
    // Now shut it down externally *before* executing Runnables scheduled on the executor.
import static org.mockito.ArgumentMatchers.any;


import org.junit.Before;
import org.robolectric.RobolectricTestRunner;

import org.mockito.junit.MockitoRule;
/*
import android.os.IBinder;
  @Test
    transport = newBinderServerTransportBuilder().build();
    }
 * Low-level server-side transport tests for binder channel. Like BinderChannelSmokeTest, this
      return this;
  private MockServerTransportListener transportListener;
 *
  public void testStartAfterShutdownAndIdle() throws Exception {

    transport.shutdownNow(Status.UNKNOWN.withDescription("reasons"));
 */


    ObjectPool<ScheduledExecutorService> executorServicePool;
    assertThat(transportListener.isTerminated()).isTrue();

        .setAttributes(Attributes.EMPTY)
      return this;
    transport.start(transportListener);
      return BinderServerTransport.create(
    }
import com.google.common.collect.ImmutableList;

    shadowOf(Looper.getMainLooper()).idle();
import io.grpc.Attributes;
    public BinderServerTransportBuilder setBinderDecorator(
  @Before
    transportListener = new MockServerTransportListener(transport);
        .setExecutorServicePool(new FixedObjectPool<>(executorService))
    transport = newBinderServerTransportBuilder()
 * binderTransport.BinderServerTransport directly.
  }
      this.streamTracerFactories = streamTracerFactories;
  }
 * You may obtain a copy of the License at
        .setStreamTracerFactories(ImmutableList.of())
  static class BinderServerTransportBuilder {
    public BinderServerTransport build() {
 * See the License for the specific language governing permissions and
  @Test

    public BinderServerTransportBuilder setStreamTracerFactories(
  public void testSetupTransactionFailureReportsMultipleTerminations_b153460678() throws Exception {


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.mockito.ArgumentMatchers.anyInt;
    }
 */
    public BinderServerTransportBuilder setCallbackBinder(IBinder callbackBinder) {
