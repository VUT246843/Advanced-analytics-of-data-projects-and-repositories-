
import io.grpc.CallOptions;
                new ClientTransportOptions(),
        method, new Metadata(), CallOptions.DEFAULT, tracers);
    assertSame(builder, builder1);

import org.junit.Rule;

                new InetSocketAddress("localhost", 443),
    ClientTransportFactory clientTransportFactory = builder.buildTransportFactory();
        TIMER_SERVICE, clientTransportFactory.getScheduledExecutorService());
    CronetChannelBuilder builder1 = builder.scheduledExecutorService(scheduledExecutorService);
package io.grpc.cronet;
import io.grpc.internal.SharedResourceHolder;
 *
            transportFactory.newClientTransport(
        method, new Metadata(), CallOptions.DEFAULT, tracers);
  public void scheduledExecutorService_custom() {
    CronetChannelBuilder builder = CronetChannelBuilder.forAddress("address", 1234, mockEngine);
        CronetChannelBuilder.forAddress("address", 1234, mockEngine).alwaysUsePut(true);
import org.chromium.net.CronetEngine;
  public void channelBuilderReadBufferSize_changeReflected() throws Exception {
  @Mock private CronetEngine mockEngine;
    CronetChannelBuilder builder = CronetChannelBuilder.forAddress("address", 1234, mockEngine);
                channelLogger);
        (CronetTransportFactory) builder.buildTransportFactory();
        (CronetClientTransport)

        (CronetTransportFactory) builder.buildTransportFactory();
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  @Test
    assertFalse(stream.idempotent);
        (CronetTransportFactory) builder.buildTransportFactory();
  @Test
    CronetClientTransport transport =
import org.junit.runner.RunWith;
import java.util.concurrent.ScheduledExecutorService;
                new InetSocketAddress("localhost", 443),
            transportFactory.newClientTransport(
import static org.junit.Assert.assertSame;
            transportFactory.newClientTransport(
import static org.junit.Assert.assertEquals;

import org.mockito.Mock;
    CronetClientTransport transport =

  public void alwaysUsePut_defaultsToFalse() throws Exception {

    CronetClientStream stream = transport.newStream(
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
      new ClientStreamTracer[]{ new ClientStreamTracer() {} };
  @Test
  }
        (CronetTransportFactory) builder.buildTransportFactory();
 * Copyright 2016 The gRPC Authors
    assertEquals(4 * 1024, stream.readBufferSize);
    CronetClientStream stream = transport.newStream(
import org.mockito.junit.MockitoRule;
    CronetChannelBuilder builder = CronetChannelBuilder.forAddress("address", 1234, mockEngine);
        CallOptions.DEFAULT.withOption(CRONET_READ_BUFFER_SIZE_KEY, 32 * 1024), tracers);
 * You may obtain a copy of the License at
                channelLogger);
import static io.grpc.cronet.CronetClientStream.CRONET_READ_BUFFER_SIZE_KEY;
    CronetClientTransport transport =
  }
                new ClientTransportOptions(),
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

            transportFactory.newClientTransport(
 *
    CronetChannelBuilder builder = CronetChannelBuilder.forAddress("address", 1234, mockEngine);
  }
import io.grpc.ChannelLogger;
    CronetTransportFactory transportFactory =
        method, new Metadata(),
  public void scheduledExecutorService_default() {
    ScheduledExecutorService scheduledExecutorService = mock(ScheduledExecutorService.class);
    SharedResourceHolder.release(
  }
  }
  public void channelBuilderReadBufferSize_defaultsTo4Kb() throws Exception {
    ClientTransportFactory clientTransportFactory = builder1.buildTransportFactory();
    CronetClientStream stream = transport.newStream(
}
  }
                channelLogger);
        (CronetClientTransport)
import static org.mockito.Mockito.mock;
import java.net.InetSocketAddress;
 *     http://www.apache.org/licenses/LICENSE-2.0
        (CronetClientTransport)
import static io.grpc.internal.GrpcUtil.TIMER_SERVICE;
  @Test
  private final ClientStreamTracer[] tracers =

import io.grpc.Metadata;
import io.grpc.testing.TestMethodDescriptors;
import static org.junit.Assert.assertTrue;
                new InetSocketAddress("localhost", 443),

  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
        SharedResourceHolder.get(TIMER_SERVICE),

@Config(sdk = Build.VERSION_CODES.P)
import org.junit.Test;
  private MethodDescriptor<?, ?> method = TestMethodDescriptors.voidMethod();
    assertSame(scheduledExecutorService, clientTransportFactory.getScheduledExecutorService());
 * See the License for the specific language governing permissions and

/*
  @Test

import static org.junit.Assert.assertFalse;

        method, new Metadata(), CallOptions.DEFAULT, tracers);
 * you may not use this file except in compliance with the License.
import io.grpc.internal.ClientTransportFactory;

                new InetSocketAddress("localhost", 443),
    CronetClientTransport transport =
    clientTransportFactory.close();
    CronetChannelBuilder builder =
    assertSame(


  @Mock private ChannelLogger channelLogger;
    CronetClientStream stream = transport.newStream(
    CronetChannelBuilder builder = CronetChannelBuilder.forAddress("address", 1234, mockEngine);
  public void alwaysUsePutTrue_cronetStreamIsIdempotent() throws Exception {
import io.grpc.ClientStreamTracer;
    clientTransportFactory.close();
    assertTrue(stream.idempotent);
    CronetTransportFactory transportFactory =
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.cronet.CronetChannelBuilder.CronetTransportFactory;

import android.os.Build;

    assertEquals(32 * 1024, stream.readBufferSize);
 * limitations under the License.
import org.robolectric.annotation.Config;
                channelLogger);
    CronetTransportFactory transportFactory =
import org.robolectric.RobolectricTestRunner;
                new ClientTransportOptions(),
import io.grpc.MethodDescriptor;
                new ClientTransportOptions(),
@RunWith(RobolectricTestRunner.class)

import org.mockito.junit.MockitoJUnit;
public final class CronetChannelBuilderTest {
        clientTransportFactory.getScheduledExecutorService());
        (CronetClientTransport)
    CronetTransportFactory transportFactory =
