      public Config(Status resolvedAddressesResult, ConnectivityState state) {
import com.google.common.collect.Iterables;
    assertThat(fooBalancers).hasSize(1);
            ImmutableMap.of(
    assertCurrentPickerIsBufferPicker();
    helper0.updateBalancingState(
      }
          when(childBalancer.acceptResolvedAddresses(any(ResolvedAddresses.class)))
      helper.updateBalancingState(
  private void assertCurrentPicker(ConnectivityState state, PickResult result) {
        new PriorityChildConfig(newChildConfig(fooLbProvider, fooConfig0), true);
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
        new PriorityChildConfig(newChildConfig(fakeLbProvider, new Object()), true);

  }
    assertThat(fooHelpers).hasSize(2);
  private final List<LoadBalancer> barBalancers = new ArrayList<>();
        .build();
            .setLoadBalancingPolicyConfig(priorityLbConfig)
    Status status = Status.DATA_LOSS.withDescription("fake error");
    static final class Config {
    final Subchannel subchannel3 = mock(Subchannel.class);

 *
    assertThat(fooBalancers).hasSize(1);
        resolvedAddresses.toBuilder()
  @Test
    final Subchannel subchannel1 = mock(Subchannel.class);

    fakeClock.forwardTime(15, TimeUnit.MINUTES);
import io.grpc.LoadBalancer.Subchannel;
    assertCurrentPickerReturnsError(Status.Code.DATA_LOSS, "foo");
        ResolvedAddresses.newBuilder()
import io.grpc.LoadBalancer.FixedResultPicker;
        ResolvedAddresses.newBuilder()
    public void handleNameResolutionError(Status status) {}
import io.grpc.Status;


    PriorityChildConfig priorityChildConfig1 =
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),
    priorityLb = new PriorityLoadBalancer(helper);
 * you may not use this file except in compliance with the License.
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
        new PriorityLbConfig(
    }
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    priorityLbConfig =
        IDLE,
@RunWith(JUnit4.class)
    helper2.updateBalancingState(
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
          .setLoadBalancingPolicyConfig(new PriorityLbConfig(

        }
  public void noDuplicateOverallBalancingStateUpdate() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    helper0.updateBalancingState(IDLE, EMPTY_PICKER);
    PriorityChildConfig priorityChildConfig0 =
  public void tearDown() {

import io.grpc.internal.TestUtils.StandardLoadBalancerProvider;
          public PickResult pickSubchannel(PickSubchannelArgs args) {
import static org.mockito.ArgumentMatchers.isA;
    verify(balancer2, never()).shutdown();
    ResolvedAddresses resolvedAddresses = ResolvedAddresses.newBuilder()
    assertThat(Iterables.getOnlyElement(addressesReceived.getAddresses()).getAddresses())
        .build();
        public void uncaughtException(Thread t, Throwable e) {
            ImmutableList.of("p0", "p1"));
        ResolvedAddresses.newBuilder()
        new SubchannelPicker() {
            .build());
  }
  public void connectingResetFailOverIfSeenReadyOrIdleSinceTransientFailure() {
  @Test
        new PriorityLbConfig(
    LoadBalancer fooBalancer1 = Iterables.getLast(fooBalancers);
    // any further balancing state update should be ignored.
        .updateBalancingState(connectivityStateCaptor.capture(), pickerCaptor.capture());

        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);

    final Subchannel subchannel2 = mock(Subchannel.class);

    doReturn(syncContext).when(helper).getSynchronizationContext();

          config.state, new FixedResultPicker(PickResult.withError(Status.INTERNAL)));
    }
    priorityLb.acceptResolvedAddresses(
    helper0.updateBalancingState(
    priorityHelper0.refreshNameResolution();
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.ABORTED)));
import io.grpc.LoadBalancerProvider;
    assertThat(fooBalancers).hasSize(1);
import static org.mockito.Mockito.inOrder;

    // p0 goes to CONNECTING
    assertThat(addressesReceived.getLoadBalancingPolicyConfig()).isEqualTo(newBarConfig);

                new PriorityChildConfig(newChildConfig(barLbProvider, newBarConfig), true)),
      return 5;
    @Override
import com.google.common.collect.ImmutableList;

    // Nothing important about this verify, other than to provide a baseline
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
    Object fooConfig1 = new Object();
    Status status = priorityLb.acceptResolvedAddresses(
  @Test
    // p2 gets IDLE
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1,
        .updateBalancingState(eq(IDLE), pickerReturns(PickResult.withNoResult()));
    assertThat(fooBalancers).hasSize(3);
        new FixedResultPicker(PickResult.withError(Status.DATA_LOSS.withDescription("foo"))));
    helper3.updateBalancingState(
    assertThat(status.getCode()).isNotEqualTo(Status.Code.OK);
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);

    assertThat(addressesReceived.getAttributes()).isEqualTo(attributes);
          }
  private static class FakeLoadBalancerProvider extends LoadBalancerProvider {
      return true;

        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    PriorityChildConfig priorityChildConfig1 =
        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
    verify(helper).refreshNameResolution();
    }
    assertThat(addressesReceived.getLoadBalancingPolicyConfig()).isEqualTo(fooConfig1);
    verify(balancer0, never()).shutdown();
    }
            ImmutableMap.of(
        });
        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    helper0.updateBalancingState(
    verify(helper, times(2))

    assertThat(fooHelpers).hasSize(2);
  private final FakeClock fakeClock = new FakeClock();
    // Deactivate child balancer get deleted.

  @Rule public final MockitoRule mockitoRule = MockitoJUnit.rule();
    assertThat(status.getCode()).isNotEqualTo(Status.Code.OK);
import static org.mockito.Mockito.atLeastOnce;

        new SubchannelPicker() {
    Helper priorityHelper1 = Iterables.getLast(fooHelpers);
  @Test
    assertThat(barBalancers).hasSize(1);
        Status.INTERNAL, TRANSIENT_FAILURE);
        resolvedAddresses.toBuilder()
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    assertCurrentPicker(CONNECTING, PickResult.withNoResult());
            return PickResult.withSubchannel(subchannel0);
        });
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.ABORTED)));
    PriorityLbConfig priorityLbConfig =
          }
    assertThat(status.getCode()).isEqualTo(Status.Code.OK);
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    status = priorityLb.acceptResolvedAddresses(
import org.junit.Rule;
    helper2.updateBalancingState(
    assertThat(fooBalancers).hasSize(2);
  @Test
    PriorityChildConfig priorityChildConfig1 =
            .build());
    LoadBalancer fooBalancer0 = Iterables.getOnlyElement(fooBalancers);

        new PriorityLbConfig(
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
                "p2", priorityChildConfig2),
                "p0", newPriorityChildConfig(lbProvider, okTf, true),
    priorityLb.acceptResolvedAddresses(
    @Override
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    // p0 gets back to READY
        ResolvedAddresses.newBuilder()
  }
        @Override
    helper1.updateBalancingState(IDLE, EMPTY_PICKER); // Stop timer for p1
    PriorityChildConfig priorityChildConfig1 =
    verify(barBalancer0, times(2)).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
  static class FakeLoadBalancer extends LoadBalancer {
                    lbProvider, new CannedLoadBalancer.Config(Status.INTERNAL, CONNECTING), true)),
    Helper helper2 = Iterables.getLast(fooHelpers);
    }
import org.junit.After;
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);

    assertThat(fooHelpers).hasSize(4);

    assertCurrentPicker(IDLE, PickResult.withNoResult());
  public void failoverTimerNotRestartedOnDupConnecting() {
      verify(lb).shutdown();
    assertCurrentPickerIsBufferPicker();
    assertCurrentPickerIsBufferPicker();
public class PriorityLoadBalancerTest {
    Helper helper0 = Iterables.getOnlyElement(fooHelpers);
    private Helper helper;
    public Status acceptResolvedAddresses(ResolvedAddresses addresses) {

  @Test
    assertLatestConnectivityState(CONNECTING);
                "p1", newPriorityChildConfig(lbProvider, internalTf, true),
        new SubchannelPicker() {
          }
        new PriorityLbConfig(
            .setLoadBalancingPolicyConfig(priorityLbConfig)
    verify(fooLb0).handleNameResolutionError(status);
            ImmutableList.of("p0", "p1", "p2")))
    assertCurrentPickerPicksSubchannel(subchannel0);
    Helper helper1 = Iterables.getLast(fooHelpers);
    }
import java.net.SocketAddress;

      Config config = (Config) addresses.getLoadBalancingPolicyConfig();
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
    Attributes.Key<String> fooKey = Attributes.Key.create("fooKey");
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
            ImmutableMap.of("p1",
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
                "p2", newPriorityChildConfig(lbProvider, okTf, true)),
    LoadBalancer barBalancer0 = Iterables.getOnlyElement(barBalancers);
    assertThat(barBalancers).hasSize(1);
    return GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(provider, config);
    assertThat(fooHelpers).hasSize(1);

            ImmutableList.of("p1"));
    assertThat(fooHelpers).hasSize(3);
    private CannedLoadBalancer(Helper helper) {
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
        ResolvedAddresses.newBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
    fakeClock.forwardTime(5, TimeUnit.SECONDS);
    assertThat(fooBalancers).hasSize(1);
    private final Helper helper;
    // p0 gets back to READY
        new PriorityLbConfig(
                "p1", newPriorityChildConfig(lbProvider, okTf, true),
        new PriorityLbConfig(

    assertThat(addressesReceived.getAddresses()).isEmpty();
      this.helper = helper;
    assertCurrentPickerIsBufferPicker();
  private final List<Helper> fooHelpers = new ArrayList<>();

    status = priorityLb.acceptResolvedAddresses(

    verify(fooBalancer1).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
          TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.INTERNAL)));
            ImmutableList.of("p0", "p1")))
        EMPTY_PICKER);
      assertThat(error.getDescription()).contains(expectedDescription);
    @Override
import org.mockito.Mock;

        IDLE,
        ResolvedAddresses.newBuilder()
        READY,
      new StandardLoadBalancerProvider("foo_policy") {

  @Test
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
          fooHelpers.add(helper);
            ImmutableList.of("p0", "p1"));
    inOrder.verify(helper, never())
  private static final SubchannelPicker EMPTY_PICKER
    LoadBalancer balancer1 = Iterables.getLast(fooBalancers);
import static io.grpc.ConnectivityState.CONNECTING;
    // p3 timeout then the channel should stay in CONNECTING
    PriorityChildConfig priorityChildConfig0 =

      return config.resolvedAddressesResult;
    // p0 fails over to p2 and picker is updated to p2's existing picker.

    helper0.updateBalancingState(
        EMPTY_PICKER);
}
    priorityHelper1.refreshNameResolution();
            .build());
            .setLoadBalancingPolicyConfig(priorityLbConfig)
    helper0.updateBalancingState(
            ImmutableList.of("p0", "p1", "p2", "p3"));
        }
      verify(lb).shutdown();
    PriorityLbConfig priorityLbConfig =

            .build());
    // no failover happened
    verify(fooLb0, never()).handleNameResolutionError(status);

    assertThat(fooHelpers).hasSize(2);
 * Unless required by applicable law or agreed to in writing, software
    public String getPolicyName() {
        this.resolvedAddressesResult = resolvedAddressesResult;
            .build());
    assertCurrentPickerReturnsError(Status.Code.DATA_LOSS, "foo");
    assertThat(addressesReceived.getLoadBalancingPolicyConfig()).isEqualTo(barConfig0);
    assertThat(fooHelpers).hasSize(1);
            return PickResult.withSubchannel(subchannel2);
            .setLoadBalancingPolicyConfig(priorityLbConfig)
    for (LoadBalancer lb : barBalancers) {
            ImmutableList.of("p0", "p1"));
  private void assertCurrentPickerIsBufferPicker() {
    assertThat(status.getCode()).isEqualTo(Status.Code.OK);


        super("echo");
          throw new AssertionError(e);
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    status = Status.UNAVAILABLE.withDescription("fake error");
    @Override

    assertCurrentPicker(READY, PickResult.withSubchannel(expectedSubchannelToPick));
            ImmutableMap.of(

  private void assertCurrentPickerReturnsError(
    verify(fooBalancer1, never()).shutdown();
        EMPTY_PICKER);
import com.google.common.collect.ImmutableMap;
import io.grpc.internal.FakeClock;
        new SubchannelPicker() {

            .setLoadBalancingPolicyConfig(priorityLbConfig)
                "p1", newPriorityChildConfig(
        ResolvedAddresses.newBuilder()

    FakeLoadBalancer(Helper helper) {
    verify(balancer1, never()).shutdown();

      Status.Code expectedCode, String expectedDescription) {
  }
    public void shutdown() {}
    PriorityLbConfig priorityLbConfig =
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig;
    helper2.updateBalancingState(
    assertThat(fooBalancers).hasSize(4);
        READY,
    // p1 fails then the picker should have error status updated to p3
            ImmutableList.of("p0")))
                "p2", priorityChildConfig2, "p3", priorityChildConfig3),
    verify(fooBalancer0).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
  private void assertLatestConnectivityState(ConnectivityState expectedState) {
import io.grpc.SynchronizationContext;
  public void acceptResolvedAddresses_propagatesChildFailures() {
    assertThat(status.getCode()).isNotEqualTo(Status.Code.OK);
          @Override
                    lbProvider, new CannedLoadBalancer.Config(Status.OK, CONNECTING), true),
          }
import static org.mockito.Mockito.never;
    public void shutdown() {
          fooBalancers.add(childBalancer);
          barBalancers.add(childBalancer);
        IDLE,

    Helper helper2 = Iterables.getLast(fooHelpers);
    // no failover happened
  public void setUp() {
      new StandardLoadBalancerProvider("bar_policy") {
    LoadBalancer balancer3 = Iterables.getLast(fooBalancers);
 *
    LoadBalancerProvider lbProvider = new CannedLoadBalancer.Provider();
    // p0 fails over to p3 immediately since p1 already timeout and p2 already in TRANSIENT_FAILURE.
import java.net.InetSocketAddress;
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), false);

    PriorityChildConfig priorityChildConfig3 =
  }
          @Override
    // p0 fails over to p2 and picker is updated to p2's existing picker.
    ResolvedAddresses resolvedAddresses = ResolvedAddresses.newBuilder()
        EMPTY_PICKER);
    priorityLbConfig =
        new PriorityLbConfig(
        CONNECTING,
    assertThat(fooBalancers).hasSize(1);
              .thenReturn(Status.OK);
        IDLE,
            .setAddresses(newAddresses)
    helper0.updateBalancingState(
    // p2 gets back to READY
        TRANSIENT_FAILURE,
    verify(helper, never()).refreshNameResolution();
      }
    assertThat(addressesReceived.getAttributes()).isEqualTo(attributes);
    PriorityLbConfig priorityLbConfig =

    helper0.updateBalancingState(

    assertCurrentPickerIsBufferPicker();

  }
                    lbProvider, new CannedLoadBalancer.Config(Status.INTERNAL, CONNECTING), true)),
    // failover happens
        new PriorityLbConfig(
    helper0.updateBalancingState(
    PriorityChildConfig priorityChildConfig0 =
    // New update: p0 and p2 deleted; p1 config changed.
  }
        .setAddresses(ImmutableList.of())
            ImmutableMap.of(
          when(childBalancer.acceptResolvedAddresses(any(ResolvedAddresses.class)))
  @Test
    Status error =
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    priorityLb.acceptResolvedAddresses(
    helper0.updateBalancingState(
    // p0 gets IDLE.
    }

    assertThat(fooBalancers).hasSize(2);
            ImmutableList.of("p0", "p1"));
    public boolean isAvailable() {
    List<EquivalentAddressGroup> addresses = ImmutableList.of(eag);
    status = priorityLb.acceptResolvedAddresses(
    EquivalentAddressGroup newEag = new EquivalentAddressGroup(newSocketAddress);
    // p2 gets back to IDLE

            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    InOrder inOrder = inOrder(helper);
    @Override
    // p0 fails over to p3 immediately since p1 already timeout and p2 already in TRANSIENT_FAILURE.
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
          .setLoadBalancingPolicyConfig(new PriorityLbConfig(
  @Test
        pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class)).getStatus();
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
                "p2", priorityChildConfig2, "p3", priorityChildConfig3),
    assertThat(error.getCode()).isEqualTo(expectedCode);
    assertCurrentPickerPicksSubchannel(subchannel1);
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
      };
    // LB shutdown and subchannel state change can happen simultaneously. If shutdown runs first,
    // p0 gets READY.
  private PriorityLoadBalancer priorityLb;
      return "foo";
        ResolvedAddresses.newBuilder()

    Object fooConfig0 = new Object();
    assertLatestConnectivityState(CONNECTING);
  }

  private final LoadBalancerProvider barLbProvider =
  @Before
            ImmutableList.of("p0", "p1"));
 * You may obtain a copy of the License at
    PriorityChildConfig priorityChildConfig1 =
        });
    ResolvedAddresses addressesReceived = resolvedAddressesCaptor.getValue();

      this.helper = helper;
            .setLoadBalancingPolicyConfig(priorityLbConfig)
        EMPTY_PICKER);
  }

    assertCurrentPickerPicksSubchannel(subchannel3);

        .containsExactly(socketAddress);
      final ConnectivityState state;
    priorityLb.acceptResolvedAddresses(
    Object fooConfig1 = new Object();

    // p3 fails then the picker should still be waiting on p1
        });
        .build();
      new Thread.UncaughtExceptionHandler() {
    verify(barBalancer0, never()).shutdown();
        public LoadBalancer newLoadBalancer(Helper helper) {
    PriorityLbConfig priorityLbConfig =
          .build());
    inOrder.verify(helper, times(2))
    PriorityChildConfig priorityChildConfig1 =
        new PriorityChildConfig(newChildConfig(fooLbProvider, fooConfig0), true);
            .setLoadBalancingPolicyConfig(priorityLbConfig)
import org.mockito.Captor;
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
        ResolvedAddresses.newBuilder()
    // Simulate fallback to priority p1.
    // Cause seenReadyOrIdleSinceTransientFailure = true
            .setLoadBalancingPolicyConfig(priorityLbConfig)
            ImmutableList.of("p0", "p1", "p2")))
          return childBalancer;
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
    public void handleNameResolutionError(Status error) {
    @Override
    addressesReceived = resolvedAddressesCaptor.getValue();
    PriorityLbConfig priorityLbConfig =
                "p1", newPriorityChildConfig(

    PriorityChildConfig priorityChildConfig1 =
        IDLE,
          public PickResult pickSubchannel(PickSubchannelArgs args) {
        EMPTY_PICKER);
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    Helper helper0 = Iterables.getOnlyElement(fooHelpers);
          @Override
    PriorityChildConfig priorityChildConfig0 =
    Helper helper0 = Iterables.getOnlyElement(fooHelpers);
  public void typicalPriorityFailOverFlowWithIdleUpdate() {
import io.grpc.EquivalentAddressGroup;
    assertThat(addressesReceived.getLoadBalancingPolicyConfig()).isEqualTo(fooConfig0);
  }
import static org.mockito.ArgumentMatchers.eq;
    LoadBalancer balancer2 = Iterables.getLast(fooBalancers);
      @Override
        new FixedResultPicker(PickResult.withError(Status.DATA_LOSS.withDescription("bar"))));
import io.grpc.LoadBalancer;

    // resolution update without priority change does not trigger failover
    Helper helper0 = Iterables.getOnlyElement(fooHelpers);

        new PriorityChildConfig(newChildConfig(fakeLbProvider, new Object()), false);
        resolvedAddresses.toBuilder()
                "p0", newPriorityChildConfig(lbProvider, internalTf, true)),
    // p1 fails then the picker should have error status updated to p3
    }
    assertCurrentPicker(CONNECTING, PickResult.withNoResult());

    assertLatestConnectivityState(CONNECTING);
import static org.mockito.Mockito.times;
    assertThat(status.getCode()).isEqualTo(Status.Code.OK);
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),
    EquivalentAddressGroup eag = new EquivalentAddressGroup(socketAddress);
    PriorityChildConfig priorityChildConfig0 =
    // p0 fails over to p1 immediately.
    }
    }
    verify(helper, atLeastOnce())
        resolvedAddresses.toBuilder()
  }
        });
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    assertThat(fooHelpers).hasSize(4);
    helper0.updateBalancingState(
    // Deactivate child balancer get deleted.
    assertThat(fooHelpers).hasSize(1);
    eag = AddressFilter.setPathFilter(eag, ImmutableList.of("p1"));
    // p0 goes to CONNECTING
    // Nothing important about this verify, other than to provide a baseline
 */
    helper0.updateBalancingState(
    @Override
            .build());
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
    assertThat(addressesReceived.getAttributes()).isEqualTo(attributes);
    priorityLb.acceptResolvedAddresses(
    PriorityLbConfig priorityLbConfig =
            .build());
  }


import io.grpc.util.GracefulSwitchLoadBalancer;
    assertThat(fooBalancers).hasSize(1);

import static org.mockito.Mockito.verifyNoMoreInteractions;
    // P1's activation will refresh name resolution
    LoadBalancerProvider lbProvider = new CannedLoadBalancer.Provider();
      return Status.OK;
    }
  public void idleToConnectingDoesNotTriggerFailOver() {
    inOrder.verify(helper)
    addressesReceived = resolvedAddressesCaptor.getValue();
    LoadBalancer fooLb0 = Iterables.getOnlyElement(fooBalancers);
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1,
  static final class CannedLoadBalancer extends LoadBalancer {
  }
    assertThat(fooBalancers).hasSize(2);
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),


    PriorityChildConfig priorityChildConfig0 =
    public LoadBalancer newLoadBalancer(Helper helper) {
          .build());
    assertLatestConnectivityState(state);
import java.util.List;


    Attributes attributes =
    Status status = priorityLb.acceptResolvedAddresses(
    }
import io.grpc.LoadBalancer.SubchannelPicker;
    helper2.updateBalancingState(

    fakeClock.forwardTime(15, TimeUnit.MINUTES);
    assertThat(fooBalancers).hasSize(2);
    LoadBalancer balancer0 = Iterables.getLast(fooBalancers);
  private final LoadBalancerProvider fooLbProvider =


    fakeClock.forwardTime(10, TimeUnit.SECONDS);
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
        new PriorityLbConfig(ImmutableMap.of("p0", priorityChildConfig0), ImmutableList.of("p0"));
            .build());
    verify(helper).updateBalancingState(eq(CONNECTING), isA(SubchannelPicker.class));
    // A single pre-existing child failure propagates
 * Copyright 2020 The gRPC Authors
    assertThat(fooHelpers).hasSize(2);

    // Updating a child propagates status
    Helper helper3 = Iterables.getLast(fooHelpers);
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
    PriorityChildConfig priorityChildConfig3 =
    helper0.updateBalancingState(
    assertThat(fooHelpers).hasSize(1);

  }
    // p2 gets READY
          }
 *
    assertThat(fooHelpers).hasSize(3);
  }

            ImmutableList.of("p0", "p1")))
 *     http://www.apache.org/licenses/LICENSE-2.0
    helper2.updateBalancingState(
 * limitations under the License.
    // no failover happened
      }
          .build());

    // p1 timeout, and fails over to p2
import java.util.concurrent.TimeUnit;
        new SubchannelPicker() {
    // p0 gets IDLE.
    Object fooConfig0 = new Object();
    helper0.updateBalancingState(
    SocketAddress socketAddress = new InetSocketAddress(8080);
        new PriorityLbConfig(ImmutableMap.of("p1", priorityChildConfig1), ImmutableList.of("p1"));
    }
    assertCurrentPicker(CONNECTING, PickResult.withNoResult());
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    helper0.updateBalancingState(
  }
  @Captor ArgumentCaptor<ConnectivityState> connectivityStateCaptor;
  }
    assertThat(fooBalancers).hasSize(1);
          .setLoadBalancingPolicyConfig(new PriorityLbConfig(
    priorityHelper0.updateBalancingState(READY, mock(SubchannelPicker.class));
    priorityLb.acceptResolvedAddresses(
    clearInvocations(helper);
            .build());
/** Tests for {@link PriorityLoadBalancer}. */
        EMPTY_PICKER);
    PriorityChildConfig priorityChildConfig1 =
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
        new PriorityLbConfig(
        IDLE,

      helper.updateBalancingState(
            ImmutableMap.of(
    assertCurrentPickerIsBufferPicker();
    verify(balancer1, never()).shutdown();
  @Captor ArgumentCaptor<ResolvedAddresses> resolvedAddressesCaptor;
        new PriorityChildConfig(newChildConfig(fooLbProvider, fooConfig1), true);
    @Override
    verifyNoMoreInteractions(helper);
    priorityLb.acceptResolvedAddresses(
import io.grpc.Attributes;
    PriorityChildConfig priorityChildConfig2 =
        new FixedResultPicker(PickResult.withError(Status.DATA_LOSS.withDescription("foo"))));
    assertThat(pickResult).isEqualTo(result);
    PriorityLbConfig priorityLbConfig =
        EMPTY_PICKER);
    Helper priorityHelper0 = Iterables.getOnlyElement(fooHelpers);  // priority p0
    PriorityLbConfig priorityLbConfig =
    // Since P1's activation wasn't noticed by the result status, it triggered name resolution
    // address update, name resolution error will not be propagated to it.
                "p0", newPriorityChildConfig(lbProvider, okTf, true),
    priorityLb.handleNameResolutionError(status);
  }
        new PriorityLbConfig(
    }
      public LoadBalancer newLoadBalancer(Helper helper) {
                "p0", newPriorityChildConfig(
    verify(fooBalancer0).shutdown();
        READY,
import static io.grpc.ConnectivityState.READY;
    LoadBalancerProvider lbProvider = new CannedLoadBalancer.Provider();
          .setLoadBalancingPolicyConfig(new PriorityLbConfig(
    assertCurrentPicker(CONNECTING, PickResult.withNoResult());
          LoadBalancer childBalancer = mock(LoadBalancer.class);
        public LoadBalancer newLoadBalancer(Helper helper) {
    assertThat(fooHelpers).hasSize(1);
        EMPTY_PICKER);
    priorityLb.acceptResolvedAddresses(
    PriorityLbConfig priorityLbConfig =
    assertCurrentPickerIsBufferPicker();

    verify(fooLb0, never()).shutdown();
    PriorityChildConfig priorityChildConfig1 =
        this.state = state;
    assertThat(fooHelpers).hasSize(1);
    priorityLb.acceptResolvedAddresses(
    PriorityChildConfig priorityChildConfig0 =

    fakeClock.forwardTime(10, TimeUnit.SECONDS);
          .build());
    SocketAddress newSocketAddress = new InetSocketAddress(8081);
    final Subchannel subchannel4 = mock(Subchannel.class);
import static org.mockito.Mockito.mock;
    return new PriorityChildConfig(newChildConfig(provider, config), ignoreRefresh);
  @Test
    Status status = priorityLb.acceptResolvedAddresses(

    priorityLb.shutdown();
    assertThat(fooBalancers).hasSize(2);
                "p0", newPriorityChildConfig(lbProvider, internalTf, true)),
    assertCurrentPickerPicksSubchannel(subchannel0);
    Object newBarConfig = new Object();
    assertThat(fooHelpers).hasSize(1);
            ImmutableList.of("p0", "p1", "p2"));
import org.mockito.junit.MockitoRule;

    PriorityChildConfig priorityChildConfig1 =
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),
    }
  }
    PriorityChildConfig priorityChildConfig0 =

            .setLoadBalancingPolicyConfig(newPriorityLbConfig)

  @Test
    assertCurrentPickerPicksSubchannel(subchannel3);
    inOrder.verify(helper)
        ResolvedAddresses.newBuilder()
    // p0 gets back to IDLE
    LoadBalancer balancer0 = Iterables.getLast(fooBalancers);
    assertThat(fooBalancers).hasSize(1);
    assertLatestConnectivityState(CONNECTING);
        TRANSIENT_FAILURE,
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
    assertCurrentPickerPicksSubchannel(subchannel4);
    // p0 gets IDLE.
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    doReturn(fakeClock.getScheduledExecutorService()).when(helper).getScheduledExecutorService();
  public void typicalPriorityFailOverFlow() {
        @Override
    Helper helper1 = Iterables.getLast(fooHelpers);
    fakeClock.forwardTime(15, TimeUnit.MINUTES);
import org.mockito.ArgumentCaptor;
  }

            .setAddresses(addresses)
    for (LoadBalancer lb : fooBalancers) {
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1,
import org.mockito.InOrder;
    // p0 goes to CONNECTING, reset failover timer
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
            ImmutableList.of("p0", "p1"));


    verify(fooBalancer0, never()).shutdown();
      });
    @Override
        ResolvedAddresses.newBuilder()
            ImmutableList.of("p0", "p1", "p2", "p3"));
            return PickResult.withSubchannel(subchannel1);
    assertCurrentPickerIsBufferPicker();
    LoadBalancer balancer1 = Iterables.getLast(fooBalancers);
    // p1 timeout, and fails over to p2
import org.junit.runners.JUnit4;
import io.grpc.LoadBalancer.PickResult;
 * Licensed under the Apache License, Version 2.0 (the "License");
    List<EquivalentAddressGroup> newAddresses = ImmutableList.of(newEag);
  private PriorityChildConfig newPriorityChildConfig(

    assertCurrentPickerIsBufferPicker();
import static org.mockito.Mockito.clearInvocations;
    assertCurrentPickerPicksSubchannel(subchannel2);
    newEag = AddressFilter.setPathFilter(newEag, ImmutableList.of("p1"));
          public PickResult pickSubchannel(PickSubchannelArgs args) {
    verify(helper).updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));

    FakeLoadBalancerProvider fakeLbProvider = new FakeLoadBalancerProvider();
    assertThat(fooHelpers).hasSize(2);
            .build());
    priorityLb.acceptResolvedAddresses(
            .setLoadBalancingPolicyConfig(priorityLbConfig)

        .setAddresses(ImmutableList.of())
        READY,
    assertThat(fooHelpers).hasSize(1);
            .build());
      };
    // p3 timeout then the channel should stay in CONNECTING
        TRANSIENT_FAILURE,
  }
        new FixedResultPicker(PickResult.withError(Status.DATA_LOSS.withDescription("bar"))));
/*
          public PickResult pickSubchannel(PickSubchannelArgs args) {
    final Subchannel subchannel0 = mock(Subchannel.class);
    // Fail over to p1.
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
          @Override

                    lbProvider, new CannedLoadBalancer.Config(Status.OK, TRANSIENT_FAILURE), true),
  public void bypassReresolutionRequestsIfConfiged() {
    priorityLb.acceptResolvedAddresses(
        IDLE,

    assertCurrentPickerPicksSubchannel(subchannel2);
          public PickResult pickSubchannel(PickSubchannelArgs args) {
        .setAttributes(Attributes.EMPTY)
    verify(helper, times(4)).updateBalancingState(any(), any());
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.UNAVAILABLE)));
        .setAttributes(Attributes.EMPTY)
            ImmutableList.of("p0"));
    LoadBalancer fooLb1 = Iterables.getLast(fooBalancers);
    public int getPriority() {
    verify(barBalancer0).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
  public void handleNameResolutionError() {
        .setAddresses(ImmutableList.of())
            .build());
    // p0 gets READY.
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
            .build());
import static io.grpc.LoadBalancerMatchers.pickerReturns;
            .build());
    helper2.updateBalancingState(
        new SubchannelPicker() {
  private final List<LoadBalancer> fooBalancers = new ArrayList<>();
        return new CannedLoadBalancer(helper);
          return childBalancer;
              .thenReturn(Status.OK);
        IDLE,
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
    priorityLb.shutdown();
        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
        IDLE,
    assertLatestConnectivityState(CONNECTING);
          .build());

import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig;
    @Override

    assertLatestConnectivityState(TRANSIENT_FAILURE);

      final Status resolvedAddressesResult;
    verify(balancer3).shutdown();
    helper0.updateBalancingState(
        new PriorityChildConfig(newChildConfig(barLbProvider, barConfig0), true);
    assertThat(status.getCode()).isEqualTo(Status.Code.OK);
            .setAttributes(attributes)
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),
    // fooLb0 is deactivated but not yet deleted. However, because it is delisted by the latest

          @Override
        EMPTY_PICKER);
        .setAttributes(Attributes.EMPTY)
        .updateBalancingState(eq(CONNECTING), any());
    inOrder.verify(helper)
        ResolvedAddresses.newBuilder()
  @Captor ArgumentCaptor<SubchannelPicker> pickerCaptor;
  private void assertCurrentPickerPicksSubchannel(Subchannel expectedSubchannelToPick) {

    priorityHelper0.updateBalancingState(
        new PriorityLbConfig(
    assertThat(addressesReceived.getAddresses()).isEmpty();
        READY,
    helper0.updateBalancingState(
    assertThat(barBalancers).isEmpty();
        }
    PriorityChildConfig priorityChildConfig0 =
    addressesReceived = resolvedAddressesCaptor.getValue();

    assertThat(connectivityStateCaptor.getValue()).isEqualTo(expectedState);
    assertThat(fooBalancers).hasSize(4);
            ImmutableMap.of("p0", priorityChildConfig0),
    status = priorityLb.acceptResolvedAddresses(
    // p3 fails then the picker should still be waiting on p1
import io.grpc.LoadBalancer.ResolvedAddresses;
  @After
            return PickResult.withSubchannel(subchannel3);
          .setLoadBalancingPolicyConfig(new PriorityLbConfig(
  }
        READY,
  }
    assertThat(barBalancers).hasSize(1);
    assertLatestConnectivityState(CONNECTING);
          @Override
            ImmutableList.of("p0")))
    Helper priorityHelper0 = Iterables.getOnlyElement(fooHelpers);  // priority p0
    helper0.updateBalancingState(

    assertThat(fooBalancers).hasSize(3);
import org.junit.runner.RunWith;
          LoadBalancer childBalancer = mock(LoadBalancer.class);

    Status status = priorityLb.acceptResolvedAddresses(
        TRANSIENT_FAILURE,
import io.grpc.LoadBalancer.Helper;
      LoadBalancerProvider provider, Object config, boolean ignoreRefresh) {
    // p0 keeps repeating CONNECTING, no reset of failover timer

            ImmutableList.of("p0", "p1"));
    PriorityLbConfig priorityLbConfig =
    helper0.updateBalancingState(CONNECTING, EMPTY_PICKER);
  }
    PriorityChildConfig priorityChildConfig1 =

    verify(balancer0, never()).shutdown();
  public void readyToConnectDoesNotFailOverButUpdatesPicker() {
import static org.mockito.ArgumentMatchers.any;
    // p0 gets back to IDLE
    verify(helper).refreshNameResolution();
    helper0.updateBalancingState(CONNECTING, EMPTY_PICKER);
import static org.mockito.Mockito.when;
    priorityLb.handleNameResolutionError(status);
            .setLoadBalancingPolicyConfig(priorityLbConfig)
            .setLoadBalancingPolicyConfig(priorityLbConfig)

            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),
            return PickResult.withSubchannel(subchannel4);
    helper0.updateBalancingState(
    assertThat(status.getCode()).isEqualTo(Status.Code.OK);
        .updateBalancingState(eq(IDLE), pickerReturns(PickResult.withNoResult()));
    // p2 fails but does not affect overall picker
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
 * See the License for the specific language governing permissions and
    Helper helper0 = Iterables.getOnlyElement(fooHelpers);
        ResolvedAddresses.newBuilder()
    // Fail over to p2.

import static org.mockito.Mockito.doReturn;
    priorityLb.acceptResolvedAddresses(
        Attributes.newBuilder().set(Attributes.Key.create("fakeKey"), "fakeValue").build();
            ImmutableMap.of(
    assertThat(fooBalancers).hasSize(2);
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), true);
        new PriorityChildConfig(newChildConfig(fooLbProvider, fooConfig1), true);
import static org.mockito.Mockito.verify;
    // p0 keeps repeating CONNECTING, failover happens
    verify(helper, never()).refreshNameResolution();
        resolvedAddresses.toBuilder()
    assertThat(fooBalancers).hasSize(2);
    final Subchannel subchannel0 = mock(Subchannel.class);
import static com.google.common.truth.Truth.assertThat;

    PriorityLbConfig newPriorityLbConfig =
  @Mock private Helper helper;
          }
            .setLoadBalancingPolicyConfig(priorityLbConfig)
        ResolvedAddresses.newBuilder()
      return new FakeLoadBalancer(helper);
          .setLoadBalancingPolicyConfig(new PriorityLbConfig(
    CannedLoadBalancer.Config okTf = new CannedLoadBalancer.Config(Status.OK, TRANSIENT_FAILURE);
    assertThat(addressesReceived.getAttributes()).isEqualTo(Attributes.EMPTY);
    ResolvedAddresses resolvedAddresses = ResolvedAddresses.newBuilder()

            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())

    assertCurrentPickerIsBufferPicker();
  private final SynchronizationContext syncContext = new SynchronizationContext(
    PriorityChildConfig priorityChildConfig0 =
    if (expectedDescription != null) {
    LoadBalancer balancer3 = Iterables.getLast(fooBalancers);
            ImmutableMap.of("p0", priorityChildConfig0, "p1", priorityChildConfig1),
            .setLoadBalancingPolicyConfig(priorityLbConfig)
        .containsExactly(newSocketAddress);
    Helper helper3 = Iterables.getLast(fooHelpers);

    Helper helper0 = Iterables.getOnlyElement(fooHelpers);
    fakeClock.forwardTime(5, TimeUnit.SECONDS);
import org.junit.Before;
                "p0", newPriorityChildConfig(
      public Provider() {

    assertThat(fooBalancers).hasSize(1);
      = new FixedResultPicker(PickResult.withNoResult());
import org.junit.Test;
    verify(balancer2, never()).shutdown();
    CannedLoadBalancer.Config internalTf = new CannedLoadBalancer.Config(
    LoadBalancer balancer2 = Iterables.getLast(fooBalancers);
import io.grpc.ConnectivityState;
    verify(fooLb1).handleNameResolutionError(status);
          .build());
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
  public void raceBetweenShutdownAndChildLbBalancingStateUpdate() {
    assertThat(fakeClock.getPendingTasks()).isEmpty();
  }
  private Object newChildConfig(LoadBalancerProvider provider, Object config) {
        new PriorityLbConfig(
    helper3.updateBalancingState(
package io.grpc.xds;
import io.grpc.LoadBalancer.PickSubchannelArgs;
    fakeClock.forwardTime(5, TimeUnit.SECONDS);
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
        new PriorityChildConfig(newChildConfig(fooLbProvider, new Object()), false);
    helper1.updateBalancingState(
import static io.grpc.ConnectivityState.IDLE;
  @Test
    helper0.updateBalancingState(CONNECTING, EMPTY_PICKER);
        });
        resolvedAddresses.toBuilder()
  }
            .build());
    // p0 fails over to p1 immediately.
    PriorityChildConfig priorityChildConfig2 =

    assertThat(fooBalancers).hasSize(1);
                "p2", newPriorityChildConfig(lbProvider, okTf, true)),
  public void failoverTimer_propagatesChildFailures() {
    priorityLb.acceptResolvedAddresses(
        ResolvedAddresses.newBuilder()

    verify(fooBalancer1).shutdown();
    assertCurrentPickerIsBufferPicker();

import org.mockito.junit.MockitoJUnit;
    verify(helper).refreshNameResolution();
            .setLoadBalancingPolicyConfig(priorityLbConfig)
    assertThat(fooBalancers).hasSize(1);
    // p2 fails but does not affect overall picker
  public void failover_propagatesChildFailures() {
    assertThat(fooHelpers).hasSize(1);
    // tryNewPriority() propagates status
          public PickResult pickSubchannel(PickSubchannelArgs args) {

        @Override

import java.util.ArrayList;
  @Test
            return PickResult.withSubchannel(subchannel0);
    Helper helper1 = Iterables.getLast(fooHelpers);
    Object barConfig0 = new Object();
    PriorityChildConfig priorityChildConfig0 =
            .setAttributes(Attributes.newBuilder().set(fooKey, "barVal").build())
  @Test
    verify(balancer3).shutdown();
    helper1.updateBalancingState(
    PriorityChildConfig priorityChildConfig2 =
    static final class Provider extends StandardLoadBalancerProvider {

  public void acceptResolvedAddresses() {
    assertCurrentPickerIsBufferPicker();
    assertThat(Iterables.getOnlyElement(addressesReceived.getAddresses()).getAddresses())
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
