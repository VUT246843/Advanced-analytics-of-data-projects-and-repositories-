
      ConnectivityStateInfo.forNonError(ConnectivityState.READY);
    createSubchannelArgs = createSubchannelArgsCaptor.getValue();
@RunWith(JUnit4.class)

 * you may not use this file except in compliance with the License.
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import io.grpc.LoadBalancer.Subchannel;
import io.grpc.ConnectivityStateInfo;
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.grpclb.CachedSubchannelPool.ShutdownSubchannelTask;
import static org.mockito.Mockito.atMost;
          when(subchannel.getAllAddresses()).thenReturn(args.getAddresses());
    assertThat(clock.getPendingTasks(SHUTDOWN_TASK_FILTER)).isEmpty();
      new EquivalentAddressGroup(new FakeSocketAddress("fake-address-2"), Attributes.EMPTY);
      return;
import org.mockito.invocation.InvocationOnMock;
    }

package io.grpc.grpclb;
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    pool.returnSubchannel(subchannel1, READY_STATE);
  public void subchannelExpireAfterReturned() {
  public void setUp() {
    verify(subchannel2, never()).shutdown();
    assertThat(clock.numPendingTasks()).isEqualTo(0);
    pool.returnSubchannel(subchannel2, READY_STATE);
    Subchannel subchannel2 = pool.takeOrCreateSubchannel(EAG1, ATTRS2);
    assertThat(clock.getPendingTasks(SHUTDOWN_TASK_FILTER)).hasSize(2);
          mockSubchannels.add(subchannel);
import io.grpc.grpclb.SubchannelPool.PooledSubchannelStateListener;
  }
    verify(subchannel1).shutdown();
        public Subchannel answer(InvocationOnMock invocation) throws Throwable {
  @Before
 * You may obtain a copy of the License at

    pool.clear();
    Subchannel subchannel1 = pool.takeOrCreateSubchannel(EAG1, ATTRS1);

    Subchannel subchannel2a = pool.takeOrCreateSubchannel(EAG2, ATTRS2);
    Subchannel subchannel1 = pool.takeOrCreateSubchannel(EAG1, ATTRS1);
        }
    assertThat(clock.getPendingTasks(SHUTDOWN_TASK_FILTER)).hasSize(1);
    pool.returnSubchannel(subchannel3, READY_STATE);
  private static final Attributes.Key<String> ATTR_KEY = Attributes.Key.create("test-attr");
    when(helper.getScheduledExecutorService()).thenReturn(clock.getScheduledExecutorService());
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());

    clock.forwardTime(SHUTDOWN_TIMEOUT_MS - 1, MILLISECONDS);

  public void subchannelReused() {
import static com.google.common.truth.Truth.assertThat;
          return command.toString().contains(ShutdownSubchannelTask.class.getSimpleName());
    pool.returnSubchannel(subchannel1, READY_STATE);

  }

    // Sanity checks
    InOrder inOrder = Mockito.inOrder(helper);
      new EquivalentAddressGroup(new FakeSocketAddress("fake-address-1"), Attributes.EMPTY);
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
import io.grpc.Attributes;
          Subchannel subchannel = mock(Subchannel.class);
    verify(subchannel2).shutdown();
  public void clear() {
  private final ArrayList<Subchannel> mockSubchannels = new ArrayList<>();
  @Test
    assertThat(subchannel2).isNotSameInstanceAs(subchannel1);
  }
/*
    when(helper.getSynchronizationContext()).thenReturn(syncContext);
          when(subchannel.getAttributes()).thenReturn(args.getAttributes());
  public void returnDuplicateAddressSubchannel() {
import io.grpc.LoadBalancer.Helper;
    assertThat(createSubchannelArgs.getAttributes()).isEqualTo(ATTRS2);

    verify(subchannel3, never()).shutdown();
    pool.returnSubchannel(subchannel1, READY_STATE);
    verify(subchannel2, never()).shutdown();
    Subchannel subchannel2 = pool.takeOrCreateSubchannel(EAG2, ATTRS2);
  @Test
 */
 * distributed under the License is distributed on an "AS IS" BASIS,

import static org.mockito.Mockito.never;
  private final PooledSubchannelStateListener listener = mock(
          CreateSubchannelArgs args = (CreateSubchannelArgs) invocation.getArguments()[0];
        public void uncaughtException(Thread t, Throwable e) {
    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
    // subchannel1 expires. subchannel2 is (SHUTDOWN_TIMEOUT_MS - 1) away from expiration.
    Subchannel subchannel1 = pool.takeOrCreateSubchannel(EAG1, ATTRS1);
    assertThat(clock.getPendingTasks(SHUTDOWN_TASK_FILTER)).hasSize(1);
    assertThat(createSubchannelArgs.getAddresses()).containsExactly(EAG2);
      new Thread.UncaughtExceptionHandler() {
}
    assertThat(subchannel2).isNotNull();
    // subchannel1 is 1ms away from expiration.
        public void onSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState) {
          return subchannel;
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());

      }));
        public boolean shouldAccept(Runnable command) {
    pool.registerListener(listener);
import org.mockito.ArgumentCaptor;
    Subchannel subchannel1 = pool.takeOrCreateSubchannel(EAG1, ATTRS1);

    pool.returnSubchannel(subchannel3, READY_STATE);
    assertThat(createSubchannelArgs.getAddresses()).containsExactly(EAG1);
  private static final FakeClock.TaskFilter SHUTDOWN_TASK_FILTER =
  private static final Attributes ATTRS2 = Attributes.newBuilder().set(ATTR_KEY, "2").build();
          // The task is wrapped by SynchronizationContext, so we can't compare the type
    // subchannel1 expires SHUTDOWN_TIMEOUT_MS after being returned
  private static final EquivalentAddressGroup EAG1 =

    assertThat(clock.numPendingTasks()).isEqualTo(0);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2018 The gRPC Authors
    verify(listener, atLeast(0))
      = ArgumentCaptor.forClass(CreateSubchannelArgs.class);
  private final SynchronizationContext syncContext = new SynchronizationContext(
      new FakeClock.TaskFilter() {
    createSubchannelArgs = createSubchannelArgsCaptor.getValue();
import org.mockito.InOrder;
    verify(subchannel2).shutdown();
import io.grpc.internal.FakeClock;

    assertThat(subchannel1a).isSameInstanceAs(subchannel1);
import static org.mockito.Mockito.atLeast;
 * See the License for the specific language governing permissions and
    assertThat(subchannel2a).isNotSameInstanceAs(subchannel2);
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
          throw new AssertionError(e);
import static org.mockito.Mockito.when;
        @Override

    clock.forwardTime(SHUTDOWN_TIMEOUT_MS - 1, MILLISECONDS);
  }
import org.junit.Before;
    clock.forwardTime(1, MILLISECONDS);
  @Test
    assertThat(createSubchannelArgs.getAttributes()).isEqualTo(ATTRS2);
    // Returning the same subchannel twice has no effect.
        }
    Subchannel subchannel3 = pool.takeOrCreateSubchannel(EAG2, ATTRS2);
import static io.grpc.grpclb.CachedSubchannelPool.SHUTDOWN_TIMEOUT_MS;
import static org.mockito.Mockito.mock;
 * Unless required by applicable law or agreed to in writing, software

    // This will cancel the shutdown timer for subchannel1
      }).when(helper).createSubchannel(any(CreateSubchannelArgs.class));
/** Unit tests for {@link CachedSubchannelPool}. */
    clock.forwardTime(SHUTDOWN_TIMEOUT_MS - 1, MILLISECONDS);
      };
  }

  private final SubchannelPool pool = new CachedSubchannelPool(helper);
        }
        @Override
import org.mockito.Mockito;
import io.grpc.EquivalentAddressGroup;
          syncContext.throwIfNotInThisSynchronizationContext();
import java.util.ArrayList;
    assertThat(createSubchannelArgs.getAddresses()).containsExactly(EAG1);
import static org.mockito.Mockito.verifyNoMoreInteractions;
        .onSubchannelState(any(Subchannel.class), any(ConnectivityStateInfo.class));
import static org.mockito.Mockito.verify;
    assertThat(subchannel1).isNotNull();
import io.grpc.SynchronizationContext;
    verify(subchannel1).shutdown();
 *
  

        }
    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
    pool.returnSubchannel(subchannel2, READY_STATE);

      verify(subchannel, atMost(1)).shutdown();
    verifyNoMoreInteractions(listener);
        @Override
  private static final EquivalentAddressGroup EAG2 =
    clock.forwardTime(1, MILLISECONDS);
      AdditionalAnswers.delegatesTo(new PooledSubchannelStateListener() {
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
    // subchannel2 expires SHUTDOWN_TIMEOUT_MS after being returned
 *
    // If the subchannel being returned has an address that is the same as a subchannel in the pool,
    clock.forwardTime(1, MILLISECONDS);
    // subchanne2 expires.


    pool.returnSubchannel(subchannel2, READY_STATE);
    Subchannel subchannel2 = pool.takeOrCreateSubchannel(EAG2, ATTRS2);
    doAnswer(new Answer<Subchannel>() {
    InOrder inOrder = Mockito.inOrder(helper);
import org.mockito.stubbing.Answer;
    verify(subchannel2).shutdown();
import org.junit.runner.RunWith;
  }
    // subchannel1 is 1ms away from expiration.
    verify(subchannel1, never()).shutdown();
import org.junit.runners.JUnit4;
public class CachedSubchannelPoolTest {


  @After
    assertThat(createSubchannelArgs.getAttributes()).isEqualTo(ATTRS1);
    pool.returnSubchannel(subchannel2, READY_STATE);

 * limitations under the License.
    createSubchannelArgs = createSubchannelArgsCaptor.getValue();
    verify(subchannel1a).shutdown();
        @Override

    assertThat(subchannel2).isNotNull();
    Subchannel subchannel2 = pool.takeOrCreateSubchannel(EAG2, ATTRS2);
    for (Subchannel subchannel : mockSubchannels) {

    assertThat(subchannel1).isNotSameInstanceAs(subchannel2);
          // directly.
import static org.mockito.Mockito.doAnswer;
    assertThat(createSubchannelArgs.getAddresses()).containsExactly(EAG2);
    // pool will create a new channel for EAG2 when requested
  private final FakeClock clock = new FakeClock();

    assertThat(subchannel1).isNotNull();
    Subchannel subchannel3 = pool.takeOrCreateSubchannel(EAG2, ATTRS1);
    verify(subchannel1, never()).shutdown();
import org.junit.After;
  private static final ConnectivityStateInfo READY_STATE =
import org.junit.Test;
  public void wrapUp() {
    Subchannel subchannel1a = pool.takeOrCreateSubchannel(EAG1, ATTRS1);
  private final Helper helper = mock(Helper.class);
    verify(subchannel3, never()).shutdown();
 *
  private static final Attributes ATTRS1 = Attributes.newBuilder().set(ATTR_KEY, "1").build();
    verify(subchannel1a, never()).shutdown();
      PooledSubchannelStateListener.class,

    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());

    verify(subchannel2, never()).shutdown();
    assertThat(clock.numPendingTasks()).isEqualTo(0);
import io.grpc.ConnectivityState;
import org.mockito.AdditionalAnswers;
    pool.returnSubchannel(subchannel1a, READY_STATE);
    assertThat(clock.getPendingTasks(SHUTDOWN_TASK_FILTER)).hasSize(2);

    clock.forwardTime(SHUTDOWN_TIMEOUT_MS - 1, MILLISECONDS);

    assertThat(createSubchannelArgs.getAttributes()).isEqualTo(ATTRS1);
import static org.mockito.ArgumentMatchers.any;
    assertThat(createSubchannelArgs.getAttributes()).isEqualTo(ATTRS2);
    verify(subchannel1).shutdown();
    assertThat(subchannel2).isNotSameInstanceAs(subchannel1);
  private final ArgumentCaptor<CreateSubchannelArgs> createSubchannelArgsCaptor

    // the returned subchannel will be shut down.

      });
    assertThat(createSubchannelArgs.getAddresses()).containsExactly(EAG2);
    clock.forwardTime(SHUTDOWN_TIMEOUT_MS - 1, MILLISECONDS);
    verify(subchannel1, never()).shutdown();

    }
    pool.returnSubchannel(subchannel1, READY_STATE);
    if (mockSubchannels.isEmpty()) {
