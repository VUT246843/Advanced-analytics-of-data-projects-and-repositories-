/*
 * limitations under the License.

        SharedResourceHolder.get(TIMER_SERVICE),
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.internal.FakeClock;
 *

 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2018 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
        new FakeClock().getScheduledExecutorService();
import org.junit.runners.JUnit4;

 * See the License for the specific language governing permissions and
import java.util.concurrent.ScheduledExecutorService;
import static com.google.common.truth.Truth.assertThat;
import org.junit.runner.RunWith;
    ClientTransportFactory transportFactory = builder.buildTransportFactory();
    InProcessChannelBuilder builder = InProcessChannelBuilder.forName("foo");
 * you may not use this file except in compliance with the License.
    assertThat(transportFactory.swapChannelCredentials(mock(ChannelCredentials.class))).isNull();
package io.grpc.inprocess;
    assertSame(builder, builder1);
import io.grpc.internal.SharedResourceHolder;
    assertSame(scheduledExecutorService, clientTransportFactory.getScheduledExecutorService());
}
 *
 */
 *
    ScheduledExecutorService scheduledExecutorService =


  }
import static io.grpc.internal.GrpcUtil.TIMER_SERVICE;
    assertSame(
import io.grpc.ChannelCredentials;
public class InProcessChannelBuilderTest {
 */
import org.junit.Test;
    InProcessChannelBuilder builder = InProcessChannelBuilder.forName("foo");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    clientTransportFactory.close();

/**
  @Test
  @Test
    InProcessChannelBuilder builder1 = builder.scheduledExecutorService(scheduledExecutorService);
        clientTransportFactory.getScheduledExecutorService());
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
import io.grpc.internal.ClientTransportFactory;
  }


    InProcessChannelBuilder builder = InProcessChannelBuilder.forName("foo");
    ClientTransportFactory clientTransportFactory = builder.buildTransportFactory();
  public void transportFactoryDoesNotSupportSwapChannelCreds() {

        TIMER_SERVICE, clientTransportFactory.getScheduledExecutorService());
    SharedResourceHolder.release(
import static org.mockito.Mockito.mock;
import static org.junit.Assert.assertSame;

    clientTransportFactory.close();

  public void scheduledExecutorService_custom() {
@RunWith(JUnit4.class)
  public void scheduledExecutorService_default() {
  @Test
    ClientTransportFactory clientTransportFactory = builder1.buildTransportFactory();
 * Unit tests for {@link InProcessChannelBuilder}.
