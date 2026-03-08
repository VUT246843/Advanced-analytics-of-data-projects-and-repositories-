    SubchannelStateListener listener = getRealForMockSubChannel(subchannel).listener;
 * longer direct children of the loadbalancer.
    verify(helper, atLeast(0)).getSynchronizationContext();
      getSubchannelMap().put(addrs, oldTarget);
import static org.mockito.ArgumentMatchers.eq;
      FakeSocketAddress that = (FakeSocketAddress) o;
        return false;

      return mock(ChannelLogger.class);
import static org.mockito.Mockito.verifyNoMoreInteractions;
  public static int getNumFilteredPendingTasks(FakeClock fakeClock) {
  protected Helper delegate() {
  }
      return name.hashCode();
  public static final class FakeSocketAddress extends SocketAddress {
    return fakeClock.getScheduledExecutorService();
    private static final long serialVersionUID = 0L;
      }
import static org.mockito.Mockito.verify;
      return "FakeSocketAddress-" + name;
    }
    CreateSubchannelArgs args;
  protected TestSubchannel createRealSubchannel(CreateSubchannelArgs args) {
      realToMockSubChannelMap.put(delegate, subchannel);
import io.grpc.Attributes;

    @Override
  public abstract Map<List<EquivalentAddressGroup>, Subchannel> getSubchannelMap();
        @Override
    // Old PF and new PF reverse calling order of updateBlaancingState and refreshNameResolution



    public void requestConnection() {
  }
    @Override
  }
import java.util.concurrent.ScheduledExecutorService;
  @Override
    Subchannel subchannel = getSubchannelMap().get(args.getAddresses());
    getRealForMockSubChannel(subchannel).channel = channel;

    return "Test Helper";
  }
      getSubchannelMap().put(args.getAddresses(), subchannel);
      for (EquivalentAddressGroup eag : getAllAddresses()) {
      List<EquivalentAddressGroup> oldAddrs = args.getAddresses();

    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
import static org.mockito.Mockito.mock;
    }

    @Override
  private TestSubchannel getRealForMockSubChannel(Subchannel mock) {
import static org.mockito.Mockito.atLeast;
  @Override
    @Override

        }
    Channel channel;

 */
    return realSc;
    return syncContext;
 * those maps need to be defined in the Test class.
    inOrder.verify(helper).refreshNameResolution();
    @Override
    }

 * and track the subchannels as is needed with petiole policies where the subchannels are no
      inOrder.verify(helper).updateBalancingState(eq(state), pickerCaptor.capture());
 *
  public SubchannelStateListener getSubchannelStateListener(Subchannel subchannel) {
    public int hashCode() {

  public AbstractTestHelper() {
      }
 * You may obtain a copy of the License at
    }
import org.mockito.ArgumentCaptor;
import io.grpc.ConnectivityState;
    }
  }
                                               ArgumentCaptor<SubchannelPicker> pickerCaptor) {
      public void uncaughtException(Thread t, Throwable e) {
      throw new IllegalArgumentException("subchannel has not been started");
  }
    public boolean equals(Object o) {

    if (realSc == null) {
    @Override
    public Channel asChannel() {
    @Override
      };
  public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {

 * Copyright 2023 The gRPC Authors
      this.args = args.toBuilder().setAddresses(addrs).build();
    return listener;
    }
    @Override
    }

    return fakeClock.getPendingTasks(NOT_START_NEXT_CONNECTION).size();
    this(new FakeClock(), new SynchronizationContext(new Thread.UncaughtExceptionHandler() {
    }
  private final SynchronizationContext syncContext;

    }
    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();
import static com.google.common.base.Preconditions.checkNotNull;
    }
  }

  }

      }
import io.grpc.internal.PickFirstLoadBalancerProvider;
import io.grpc.SynchronizationContext;
    SubchannelStateListener listener;
    @Override

    if (!PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
  }
  public AbstractTestHelper(FakeClock fakeClock, SynchronizationContext syncContext) {
  }
      if (args.getAddresses().equals(addrs)) {
  }
 * <p>Helper mockHelper = mock(Helper.class, delegatesTo(new TestHelper()));</p>
      this.args = args;
      realSc = (TestSubchannel) mock;
  }


/*

  }

 * Unless required by applicable law or agreed to in writing, software
  public void setChannel(Subchannel subchannel, Channel channel) {
    protected Subchannel delegate() {
      subchannel = mock(Subchannel.class, delegatesTo(delegate));
      getSubchannelMap().remove(oldAddrs);

 *
    }


      return channel;
  public static void verifyNoMoreMeaningfulInteractions(Helper helper) {
    public Attributes getAttributes() {
  }
  protected final Map<Subchannel, Subchannel> realToMockSubChannelMap = new HashMap<>();
package io.grpc.util;
import io.grpc.LoadBalancer.SubchannelPicker;
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
import static org.mockito.AdditionalAnswers.delegatesTo;
import io.grpc.LoadBalancer.CreateSubchannelArgs;
        getSubchannelMap().remove(Collections.singletonList(eag));
 * with<br>
  }
import io.grpc.ConnectivityStateInfo;
import java.util.List;
  public static void verifyNoMoreMeaningfulInteractions(Helper helper, InOrder inOrder) {
  @Override
    }
                                                Helper helper,
    if (subchannel == null) {
    this.fakeClock = fakeClock;


    return subchannel;


public abstract class AbstractTestHelper extends ForwardingLoadBalancerHelper {
 * <br>
 *

import io.grpc.LoadBalancer.Helper;
import io.grpc.Channel;
      }

  public SynchronizationContext getSynchronizationContext() {
        throw new RuntimeException(e);
    public void start(SubchannelStateListener listener) {
 * you may not use this file except in compliance with the License.
    }
  @Override
 */
    }
    inOrder.verifyNoMoreInteractions();
import io.grpc.LoadBalancer.SubchannelStateListener;
    verify(helper, atLeast(0)).getScheduledExecutorService();

    }
 * See the License for the specific language governing permissions and
    }
    // no-op
      TestSubchannel delegate = createRealSubchannel(args);
  }
import io.grpc.internal.FakeClock;
 * A real class that can be used as a delegate of a mock Helper to provide more real representation
  public Subchannel createSubchannel(CreateSubchannelArgs args) {
      Subchannel oldTarget = getSubchannelMap().get(oldAddrs);
    @Override
    public String toString() {
    public List<EquivalentAddressGroup> getAllAddresses() {
    // do nothing, should have been done in the wrapper helpers
  private final Map<Subchannel, TestSubchannel> mockToRealSubChannelMap = new HashMap<>();
    FakeSocketAddress(String name) {
import java.util.Collections;
      return this.name.equals(that.name);

  @Override
    if (listener == null) {
import java.util.HashMap;
      if (!(o instanceof FakeSocketAddress)) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Map;
        return; // no changes so it's a no-op
  }
    TestSubchannel realSc = mockToRealSubChannelMap.get(mock);
import java.net.SocketAddress;
import io.grpc.LoadBalancer.Subchannel;
      return "Mock Subchannel" + args.toString();
 * TestHelper will need to define accessors for the maps that information is store within as
  }
    throw new UnsupportedOperationException("This helper class is only for use in this test");
    }
    return new TestSubchannel(args);
  private final FakeClock fakeClock;
  }
      new FakeClock.TaskFilter() {
import io.grpc.ChannelLogger;
      this.name = name;
    getSubchannelStateListener(subchannel).onSubchannelState(newState);
    final String name;

    }
/**

    @Override
  public String toString() {
      mockToRealSubChannelMap.put(subchannel, delegate);
import io.grpc.EquivalentAddressGroup;
    @Override
  public static void refreshInvokedAndUpdateBS(InOrder inOrder, ConnectivityState state,
    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();

    this.syncContext = syncContext;

 *     http://www.apache.org/licenses/LICENSE-2.0
    public String toString() {

  @Override
  public ScheduledExecutorService getScheduledExecutorService() {
 *

    public TestSubchannel(CreateSubchannelArgs args) {
        public boolean shouldAccept(Runnable command) {
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
  }
import org.mockito.InOrder;
  @Override
    public void shutdown() {
      this.listener = checkNotNull(listener, "listener");
      @Override
    }));


          return !command.toString().contains("StartNextConnection");
 * limitations under the License.
      return args.getAttributes();
      // Ignore, we will manually update state
 * \@mock Helper mockHelper<br>
}
      return args.getAddresses();
  public void deliverSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState) {
 * To use it replace <br>
    @Override



    verifyNoMoreInteractions(helper);
    public ChannelLogger getChannelLogger() {
    }
  public static final FakeClock.TaskFilter NOT_START_NEXT_CONNECTION =

      inOrder.verify(helper).updateBalancingState(eq(state), pickerCaptor.capture());
 * <br>
    super();
  public void refreshNameResolution() {
      throw new UnsupportedOperationException("Only to be used in tests");
  protected class TestSubchannel extends ForwardingSubchannel {
 * distributed under the License is distributed on an "AS IS" BASIS,


