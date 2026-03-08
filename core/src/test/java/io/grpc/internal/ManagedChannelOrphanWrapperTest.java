 *
    private ManagedChannel channel;
 *     http://www.apache.org/licenses/LICENSE-2.0
    // Try to capture the log output but without causing terminal noise.  Adding the filter must
 */
 *

      public boolean isLoggable(LogRecord record) {
    });
      final AtomicInteger numOrphans = new AtomicInteger();
    }

    }
      return false;
  public void orphanedChannelsAreLogged() {
    channelImpl = null;
    channelImpl.application = app;
  private static final class ChannelWithApplicationRef extends TestManagedChannel {
    // reference cycle from being GCed.
import java.util.concurrent.TimeUnit;
    private ApplicationWithChannelRef application;
  public void refCycleIsGCed() {
package io.grpc.internal;
import io.grpc.MethodDescriptor;
import java.util.logging.Logger;
import java.util.logging.Filter;
    channel = null;
import java.util.ArrayList;
      orphanLogger.setFilter(oldFilter);
    public String authority() {
    GcFinalization.awaitClear(appWeakRef);
    @Override
import java.util.logging.Level;
      assertThat(lr.getParameters()).asList().containsExactly(channelString).inOrder();
    ConcurrentMap<ManagedChannelReference, ManagedChannelReference> refs =
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
    // channel remains, so ensure that our tracking of orphaned channels does not prevent this
}
      return null;
        assertEquals(1, records.size());
  }
import static org.junit.Assert.assertEquals;
    Filter oldFilter = orphanLogger.getFilter();

        new ReferenceQueue<>();
      @Override
import org.junit.runner.RunWith;
 * limitations under the License.
        new ConcurrentHashMap<>();

import java.lang.ref.ReferenceQueue;
    app = null;
import java.util.concurrent.ConcurrentHashMap;
      synchronized (records) {
      assertThat(lr.getMessage()).contains("shutdown");
        MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
      return null;
import org.junit.runners.JUnit4;
    assertEquals(0, refs.size());
      return false;
      LogRecord lr;
    ApplicationWithChannelRef app = new ApplicationWithChannelRef();
    @SuppressWarnings("UnusedVariable")
 * See the License for the specific language governing permissions and
        lr = records.get(0);
    @Override
    try {
import java.util.List;
      }
    @SuppressWarnings("UnusedVariable")
        new WeakReference<>(app);

    }
import org.junit.Test;
  }
    public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
    @SuppressWarnings("UnusedVariable")
        new ManagedChannelOrphanWrapper(channelImpl, refqueue, refs);

    }
        }
import io.grpc.ClientCall;
import java.util.concurrent.ConcurrentMap;
      }
      return false;
import com.google.common.testing.GcFinalization.FinalizationPredicate;


 * distributed under the License is distributed on an "AS IS" BASIS,
    ConcurrentMap<ManagedChannelReference, ManagedChannelReference> refs =
    Logger orphanLogger = Logger.getLogger(ManagedChannelOrphanWrapper.class.getName());
      channel = null;
        new ConcurrentHashMap<>();
          records.add(record);
@RunWith(JUnit4.class)
    app.channel = channel;
 *
        return false;
      assertEquals("unexpected extra orphans", 1, numOrphans.get());


    @SuppressWarnings("UnusedVariable")
    public ManagedChannel shutdown() {
    public boolean isTerminated() {
      assertEquals(0, refs.size());
    ManagedChannel mc = new TestManagedChannel();
    ReferenceQueue<ManagedChannelOrphanWrapper> refqueue =

        synchronized (records) {
              return numOrphans.get() > 0;
import io.grpc.internal.ManagedChannelOrphanWrapper.ManagedChannelReference;
    }
  }
    orphanLogger.setFilter(new Filter() {
public final class ManagedChannelOrphanWrapperTest {
    }
          });

          new FinalizationPredicate() {
import com.google.common.testing.GcFinalization;
    final List<LogRecord> records = new ArrayList<>(1);
    // Simulate the application and channel going out of scope. A ref cycle between app and
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  }
    String channelString = mc.toString();
    @Override
    } finally {
    @Override
import java.util.concurrent.atomic.AtomicInteger;
    }
    @Override
    @Override
      return null;
 * You may obtain a copy of the License at
    ChannelWithApplicationRef channelImpl = new ChannelWithApplicationRef();
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            @Override
 * Unless required by applicable law or agreed to in writing, software
    WeakReference<ApplicationWithChannelRef> appWeakRef =
  private static final class ApplicationWithChannelRef {
import java.util.logging.LogRecord;

    // be done before clearing the ref or else it might be missed.
    ManagedChannelOrphanWrapper channel =
 * Copyright 2018 The gRPC Authors
    public boolean isShutdown() {
              numOrphans.getAndAdd(ManagedChannelReference.cleanQueue(refqueue));

import io.grpc.CallOptions;
      return null;


    @Override

import static com.google.common.truth.Truth.assertThat;
 * you may not use this file except in compliance with the License.
      GcFinalization.awaitDone(

    @SuppressWarnings("UnusedVariable")
    assertEquals(1, refs.size());
    @SuppressWarnings("UnusedVariable")
import java.lang.ref.WeakReference;
      assertEquals(Level.SEVERE, lr.getLevel());
  private static class TestManagedChannel extends ManagedChannel {
            }
import io.grpc.ManagedChannel;
    ManagedChannelOrphanWrapper channel = new ManagedChannelOrphanWrapper(mc, refqueue, refs);
  @Test

    public ManagedChannel shutdownNow() {
        new ReferenceQueue<>();
  }

  @Test
            public boolean isDone() {
    final ReferenceQueue<ManagedChannelOrphanWrapper> refqueue =

