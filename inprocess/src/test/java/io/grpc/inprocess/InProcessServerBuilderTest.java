        builder1.buildTransportServers(new ArrayList<ServerStreamTracer.Factory>());

}
    ObjectPool<ScheduledExecutorService> expectedPool =
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.concurrent.ScheduledExecutorService;
  }

  @Test
import org.junit.runners.JUnit4;
 * you may not use this file except in compliance with the License.

    InProcessServerBuilder builder1 = builder.scheduledExecutorService(scheduledExecutorService);

 * Copyright 2018 The gRPC Authors

    assertNotNull(name2);

    assertNotEquals(name1, name2);
    String name2 = InProcessServerBuilder.generateName();
    InProcessServerBuilder builder = InProcessServerBuilder.forName("foo");
import org.junit.runner.RunWith;
    assertFalse(name1.isEmpty());
    InProcessServer server =

    ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool =
  @Test
/**
    InProcessServer server =
    assertNotNull(name1);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.junit.Assert.assertFalse;

    InProcessServerBuilder builder = InProcessServerBuilder.forName("foo");
        builder.buildTransportServers(new ArrayList<ServerStreamTracer.Factory>());

    ScheduledExecutorService expected = expectedPool.getObject();
import io.grpc.internal.SharedResourcePool;

  }
 *
import static org.junit.Assert.assertNotNull;

import io.grpc.internal.ObjectPool;
  public void scheduledExecutorService_custom() {
 * See the License for the specific language governing permissions and
    assertFalse(name2.isEmpty());
    assertSame(expected, actual);
  }
/*
    scheduledExecutorServicePool.returnObject(actual);
import io.grpc.internal.FakeClock;
        new FakeClock().getScheduledExecutorService();
@RunWith(JUnit4.class)
    assertSame(scheduledExecutorService, scheduledExecutorServicePool.getObject());
import io.grpc.ServerStreamTracer;
        server.getScheduledExecutorServicePool();
 * You may obtain a copy of the License at
        server.getScheduledExecutorServicePool();
 */
 * Unit tests for {@link InProcessServerBuilder}.
 *
  @Test
 */
 * Unless required by applicable law or agreed to in writing, software
import static io.grpc.internal.GrpcUtil.TIMER_SERVICE;
  public void generateName() {
    assertSame(builder, builder1);

    scheduledExecutorServicePool.returnObject(scheduledExecutorService);
package io.grpc.inprocess;
    expectedPool.returnObject(expected);
 *


 * limitations under the License.
public class InProcessServerBuilderTest {
 * distributed under the License is distributed on an "AS IS" BASIS,

import org.junit.Test;
    ScheduledExecutorService scheduledExecutorService =
    ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool =
import static org.junit.Assert.assertSame;

    String name1 = InProcessServerBuilder.generateName();
    ScheduledExecutorService actual = scheduledExecutorServicePool.getObject();
import java.util.ArrayList;
  public void scheduledExecutorService_default() {
        SharedResourcePool.forResource(TIMER_SERVICE);
 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.junit.Assert.assertNotEquals;
