
 */

@RunWith(JUnit4.class)
  @Test
      }
import java.util.concurrent.ScheduledExecutorService;

    InProcessServer s =
 * You may obtain a copy of the License at
    });
import io.grpc.internal.ServerTransportListener;
/*
        count++;
  @Test
import io.grpc.internal.ServerListener;
import java.util.Collections;

    Truth.assertThat(pool.count).isEqualTo(0);
import io.grpc.internal.ObjectPool;
    }
  public void getPort_notStarted() throws Exception {
 * Copyright 2016 The gRPC Authors
      }
      @Override public void serverShutdown() {}
    s.shutdown();

        return null;
      public ScheduledExecutorService returnObject(Object returned) {
    class RefCountingObjectPool implements ObjectPool<ScheduledExecutorService> {
 *
    s.start(new ServerListener() {
import org.junit.runner.RunWith;
}

 * limitations under the License.
 * you may not use this file except in compliance with the License.
        new InProcessServer(builder, Collections.<ServerStreamTracer.Factory>emptyList());
 * See the License for the specific language governing permissions and
      @Override public ServerTransportListener transportCreated(ServerTransport transport) {
public class InProcessServerTest {
    Truth.assertThat(s.getListenSocketAddress()).isEqualTo(new InProcessSocketAddress("name"));
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.internal.FakeClock;
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Test;
  private InProcessServerBuilder builder = InProcessServerBuilder.forName("name");
  public void serverHoldsRefToScheduler() throws Exception {
import io.grpc.ServerStreamTracer;
  }
 *
      @Override
    Truth.assertThat(pool.count).isEqualTo(0);
    Truth.assertThat(pool.count).isEqualTo(1);
        count--;
      public ScheduledExecutorService getObject() {
    builder.schedulerPool = pool;
  }
import org.junit.runners.JUnit4;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }



 * Licensed under the Apache License, Version 2.0 (the "License");

        return ses;
    RefCountingObjectPool pool = new RefCountingObjectPool();

package io.grpc.inprocess;
        new InProcessServer(builder, Collections.<ServerStreamTracer.Factory>emptyList());
    final ScheduledExecutorService ses = new FakeClock().getScheduledExecutorService();
      @Override
    InProcessServer s =
import io.grpc.internal.ServerTransport;
        throw new UnsupportedOperationException();
import com.google.common.truth.Truth;
      private int count;
 *
