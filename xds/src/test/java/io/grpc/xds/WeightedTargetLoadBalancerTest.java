
    // Update new weighted target config for a typical workflow.
import io.grpc.LoadBalancer.FixedResultPicker;
            new WeightedChildPicker(weights[2], subchannelPickers[2]),
    Status status = weightedTargetLb.acceptResolvedAddresses(
  private static class FakeLoadBalancerProvider extends LoadBalancerProvider {
        // {foo, 40, config3}
        "target4",
    Object fakeValue = new Object();
      new Thread.UncaughtExceptionHandler() {
 *
    new InetSocketAddress(8081),
import org.mockito.junit.MockitoJUnit;

  }
import static io.grpc.ConnectivityState.CONNECTING;
 *     http://www.apache.org/licenses/LICENSE-2.0
        // {foo, 10, config0}
      assertThat(resolvedAddresses.getLoadBalancingPolicyConfig()).isEqualTo(configs[i]);
  @Test
  }
  }
import org.junit.Before;
            .build());
import static org.mockito.Mockito.times;
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
      return "bar_policy";
    private Helper helper;
    @Override
import io.grpc.EquivalentAddressGroup;

        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
    // Another child balancer goes to READY.
 * See the License for the specific language governing permissions and
    }
    }
    for (int i = 0; i < childBalancers.size(); i++) {
      return Status.OK;
import io.grpc.LoadBalancer.Helper;
    for (LoadBalancer childBalancer : childBalancers) {
      fooLbCreated++;
    @Override
    new InetSocketAddress(8084)
import static org.mockito.Mockito.atLeast;
  private final SocketAddress[] socketAddresses = {
      weights[0], newChildConfig(fooLbProvider, configs[0]));
    assertThat(fooLbCreated).isEqualTo(2);

      verify(childBalancers.get(i), atLeastOnce())
        .containsExactly(new WeightedChildPicker(weights[2], subchannelPickers[2]));
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    public LoadBalancer newLoadBalancer(Helper helper) {
            new WeightedChildPicker(weights[1], failurePickers[1]),
        "target3", new WeightedPolicySelection(
  @Test
        new WeightedPolicySelection(
    }
        mock(SubchannelPicker.class),
      return 5;
    // Error after child balancers created.



 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(pickResult.getStatus().getCode()).isEqualTo(Status.Code.DATA_LOSS);
            newWeights[0], newChildConfig(barLbProvider, newConfigs[0])),
        "target1",
@RunWith(JUnit4.class)
    @Override
  };
    childHelpers.get(2).updateBalancingState(READY, subchannelPickers[2]);
        ResolvedAddresses.newBuilder()
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
    childHelpers.get(0).updateBalancingState(TRANSIENT_FAILURE, failurePickers[0]);
    assertThat(childHelpers).hasSize(5);
import io.grpc.LoadBalancer.PickResult;
        "target0", weightedLbConfig0,
import io.grpc.LoadBalancer.ResolvedAddresses;
    // their updates.
      return 5;

            .build());
      assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.ABORTED);


    // any further balancing state update should be ignored.
        .containsExactly(
    }
          throw new AssertionError(e);
  @Test
      LoadBalancer childBalancer = mock(LoadBalancer.class);
    overallPicker = (WeightedRandomPicker) pickerCaptor.getValue();
    assertThat(overallPicker.weightedChildPickers)
    Map<String, WeightedPolicySelection> targets = ImmutableMap.of(
import org.mockito.ArgumentCaptor;
  }
        // {foo, 10, config0}
    eag1 = AddressFilter.setPathFilter(eag1, ImmutableList.of("target1"));
  @Test
    verify(helper, atLeast(2))
      return true;
    public void handleNameResolutionError(Status error) {
      assertThat(resolvedAddresses.getAttributes().get(fakeKey)).isEqualTo(fakeValue);
    clearInvocations(helper);
 */
    @Override
    Map<String, WeightedPolicySelection> targets = ImmutableMap.of(
import java.net.InetSocketAddress;
        new WeightedPolicySelection(
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    verifyNoMoreInteractions(helper);
import com.google.common.collect.ImmutableList;
    @Override
  }
    @Override
      return "foo";
            newWeights[3], newChildConfig(fooLbProvider, newConfigs[3])));
  private Object newChildConfig(LoadBalancerProvider provider, Object config) {
  @Mock
    public String getPolicyName() {
    final SubchannelPicker[] failurePickers = new SubchannelPicker[]{
import static io.grpc.ConnectivityState.READY;
        "target0", weightedLbConfig0,
    }
            new WeightedChildPicker(weights[3], subchannelPickers[3]));
    weightedTargetLb.acceptResolvedAddresses(
    }
        // {foo, 10, config0}
        // {bar, 30, config2}
    when(helper.getSynchronizationContext()).thenReturn(syncContext);
    }
 * Copyright 2020 The gRPC Authors
import static org.mockito.Mockito.verify;

    assertThat(overallPicker.weightedChildPickers)
    assertThat(fooLbCreated).isEqualTo(3); // One more foo LB created for target4
import io.grpc.util.GracefulSwitchLoadBalancer;
    verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
  @Before
import java.util.Map;
    @Override
    int[] newWeights = new int[]{11, 22, 33, 44};
    @Override
      childBalancers.add(childBalancer);
import org.junit.runners.JUnit4;
            new WeightedChildPicker(weights[0], subchannelPickers[0]),
        ResolvedAddresses.newBuilder()
    lbRegistry.register(fooLbProvider);
    weightedChildHelper0.updateBalancingState(READY, mock(SubchannelPicker.class));
    }
    eag0 = AddressFilter.setPathFilter(eag0, ImmutableList.of("target0"));
            weights[0], newChildConfig(fakeLbProvider, configs[0])),
            .setAddresses(ImmutableList.of(eag0, eag1, eag2, eag3))
import io.grpc.Status;
    // Child configs updated.
import java.net.SocketAddress;
    @Override

    ArgumentCaptor<SubchannelPicker> pickerCaptor = ArgumentCaptor.forClass(SubchannelPicker.class);
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(socketAddresses[2]);
    childHelpers.get(0).updateBalancingState(READY, subchannelPickers[0]);


  public void acceptResolvedAddresses() {
import org.junit.Rule;
      verify(childBalancers.get(i)).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
import org.mockito.Mock;
            new WeightedChildPicker(weights[0], subchannelPickers[0]),

  // the update was triggered by the parent LB that will handle triggering the overall state update.
 * Unless required by applicable law or agreed to in writing, software
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(socketAddresses[3]);

    // Even when a child return an error from the update, the other children should still receive
import com.google.common.collect.Iterables;

            new WeightedChildPicker(weights[3], failurePickers[3]));
  private final WeightedPolicySelection weightedLbConfig1 = new WeightedPolicySelection(
import io.grpc.xds.WeightedRandomPicker.WeightedChildPicker;
            new WeightedChildPicker(weights[0], failurePickers[0]),
  }
  public void handleNameResolutionError() {
    weightedTargetLb.acceptResolvedAddresses(
        mock(SubchannelPicker.class)};
      barLbCreated++;
        "target1", weightedLbConfig1,
    }
    weightedTargetLb.acceptResolvedAddresses(
            .build());
      helper.updateBalancingState(

 *

      weights[3], newChildConfig(fooLbProvider, configs[3]));
      weights[1], newChildConfig(barLbProvider, configs[1]));
            weights[3], newChildConfig(fakeLbProvider, configs[3])));
    overallPicker = (WeightedRandomPicker) pickerCaptor.getValue();
  }
import java.util.List;

  private Helper helper;
    childHelpers.get(1).updateBalancingState(TRANSIENT_FAILURE, failurePickers[1]);

            .build());
    verify(helper, times(3)).updateBalancingState(eq(READY), pickerCaptor.capture());
    @Override
    FakeLoadBalancerProvider fakeLbProvider = new FakeLoadBalancerProvider();
  static class FakeLoadBalancer extends LoadBalancer {
        // {foo, 40, config3}
import org.junit.runner.RunWith;
    Map<String, WeightedPolicySelection> targets = ImmutableMap.of(
        public void uncaughtException(Thread t, Throwable e) {
import static org.mockito.Mockito.when;
    childHelpers.get(2).updateBalancingState(TRANSIENT_FAILURE, failurePickers[2]);
    WeightedRandomPicker overallPicker = (WeightedRandomPicker) pickerCaptor.getValue();

    weightedTargetLb.shutdown();
    verify(helper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
    assertThat(pickerCaptor.getValue()).isInstanceOf(WeightedRandomPicker.class);
            .build());
        "target0", weightedLbConfig0,
    public int getPriority() {
    weightedTargetLb = new WeightedTargetLoadBalancer(helper);
    // Another child balancer goes to READY.
    Map<String, WeightedPolicySelection> targets = ImmutableMap.of(
            .setAttributes(Attributes.newBuilder().set(fakeKey, fakeValue).build())
      return 5;
      weights[2],  newChildConfig(barLbProvider, configs[2]));
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedTargetConfig;
        "target2", weightedLbConfig2,
    lbRegistry.register(barLbProvider);
  private final LoadBalancerProvider fooLbProvider = new LoadBalancerProvider() {
    EquivalentAddressGroup eag0 = new EquivalentAddressGroup(socketAddresses[0]);
import static io.grpc.LoadBalancerMatchers.pickerReturns;
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
import org.mockito.junit.MockitoRule;
  private int fooLbCreated;

  private final int[] weights = {10, 20, 30, 40};
import static org.mockito.Mockito.mock;
    public boolean isAvailable() {
import static org.mockito.Mockito.clearInvocations;
    assertThat(overallPicker.weightedChildPickers)
    new InetSocketAddress(8080),
            newWeights[2], newChildConfig(fooLbProvider, newConfigs[2])),
import io.grpc.Attributes;
import static org.mockito.ArgumentMatchers.any;
        // {bar, 20, config1}

        ResolvedAddresses.newBuilder()
        new FixedResultPicker(PickResult.withError(Status.DATA_LOSS))
  private final SynchronizationContext syncContext = new SynchronizationContext(
    }
      when(childBalancer.acceptResolvedAddresses(any())).thenReturn(Status.OK);
        // {bar, 30, config2}
 * limitations under the License.
  private final List<LoadBalancer> childBalancers = new ArrayList<>();
    public int getPriority() {
    // But since those calls happen during the handling of teh resolved addresses of the parent
  public void balancingStateUpdatedFromChildBalancers() {
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
    }
      when(childBalancer.acceptResolvedAddresses(any())).thenReturn(Status.OK);
        "target1", weightedLbConfig1,
    }
}
import static org.mockito.Mockito.never;
 *

    @Override
          TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.INTERNAL)));
  public void noDuplicateOverallBalancingStateUpdate() {

    verify(helper, times(4)).updateBalancingState(eq(READY), pickerCaptor.capture());
      return childBalancer;
      assertThat(resolvedAddressesCaptor.getValue().getLoadBalancingPolicyConfig())

    // Subchannels to be created for each child balancer.

    eag2 = AddressFilter.setPathFilter(eag2, ImmutableList.of("target2"));
        // {bar, 30, config2}
      return "foo_policy";
    verify(helper, never()).updateBalancingState(
    assertThat(overallPicker.weightedChildPickers)
        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
      ResolvedAddresses resolvedAddresses = resolvedAddressesCaptor.getValue();

            .setLoadBalancingPolicyConfig(new WeightedTargetConfig(targets))

import io.grpc.LoadBalancer;
    public void shutdown() {
    @Override
        "target3", weightedLbConfig3);
      });

import io.grpc.SynchronizationContext;
        new WeightedPolicySelection(
    verify(helper, times(2))
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
  public void raceBetweenShutdownAndChildLbBalancingStateUpdate() {
            .setLoadBalancingPolicyConfig(new WeightedTargetConfig(targets))
  private final LoadBalancerProvider barLbProvider = new LoadBalancerProvider() {
    @Override
  private final Object[] configs = {"config0", "config1", "config3", "config4"};
    // target0 removed. target1, target2, target3 changed weight and config. target4 added.
    weightedTargetLb.handleNameResolutionError(Status.ABORTED);
        "target1", weightedLbConfig1);
            .build());
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Both of the two child LB policies will call the helper to update the balancing state.
    // WeightedTargetLLoadBalancer, the overall balancing state should only be updated once.
    }
          .containsExactly(socketAddresses[i]);
 * you may not use this file except in compliance with the License.
        ResolvedAddresses.newBuilder()
    }
        new FixedResultPicker(PickResult.withError(Status.CANCELLED)),

        .containsExactly(
  }

      verify(childBalancer).handleNameResolutionError(statusCaptor.capture());
          .isEqualTo("target" + i);

      return true;
    return GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(provider, config);
  private int barLbCreated;
    };
    for (int i = 1; i < childBalancers.size(); i++) {
            new WeightedChildPicker(weights[2], failurePickers[2]),
      assertThat(Iterables.getOnlyElement(resolvedAddresses.getAddresses()).getAddresses())
    // LB shutdown and subchannel state change can happen simultaneously. If shutdown runs first,
    assertThat(barLbCreated).isEqualTo(2);
    verify(helper).updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
    }
  private final LoadBalancerRegistry lbRegistry = new LoadBalancerRegistry();
            .setLoadBalancingPolicyConfig(new WeightedTargetConfig(newTargets))
        mock(SubchannelPicker.class),
      childBalancers.add(childBalancer);
    public String getPolicyName() {
            .setLoadBalancingPolicyConfig(new WeightedTargetConfig(targets))

    verify(helper).updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
    ArgumentCaptor<ResolvedAddresses> resolvedAddressesCaptor =
  public void setUp() {
    verify(helper).updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));

  private final WeightedPolicySelection weightedLbConfig0 = new WeightedPolicySelection(
      assertThat(resolvedAddresses.getAttributes().get(WeightedTargetLoadBalancer.CHILD_NAME))
    final SubchannelPicker[] subchannelPickers = new SubchannelPicker[]{
    assertThat(barLbCreated).isEqualTo(2);
  private final WeightedPolicySelection weightedLbConfig2 = new WeightedPolicySelection(

    assertThat(childHelpers).hasSize(4);
    FakeLoadBalancer(Helper helper) {
    // Another child balancer goes to READY.
            new WeightedChildPicker(weights[2], subchannelPickers[2]),
            new WeightedChildPicker(weights[3], subchannelPickers[3]));
            newWeights[1], newChildConfig(barLbProvider, newConfigs[1])),

    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
      this.helper = helper;
    public int getPriority() {
    childHelpers.get(3).updateBalancingState(TRANSIENT_FAILURE, failurePickers[3]);
      LoadBalancer childBalancer = mock(LoadBalancer.class);
    assertThat(status.getCode()).isEqualTo(acceptReturnStatus.getCode());
    childHelpers.get(3).updateBalancingState(READY, subchannelPickers[3]);
  private LoadBalancer weightedTargetLb;
    assertThat(status.isOk()).isTrue();
        new WeightedPolicySelection(

        "target3", weightedLbConfig3);
        "target3",
    Map<String, WeightedPolicySelection> newTargets = ImmutableMap.of(


      return childBalancer;
    eag3 = AddressFilter.setPathFilter(eag3, ImmutableList.of("target3"));
    public String getPolicyName() {
    weightedTargetLb.acceptResolvedAddresses(
package io.grpc.xds;
    verify(helper).updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
      childHelpers.add(helper);
        .containsExactly(
        // {bar, 20, config1}

      verify(childBalancer).shutdown();

    status = weightedTargetLb.acceptResolvedAddresses(
        "target2", weightedLbConfig2,
        ResolvedAddresses.newBuilder()
    when(childBalancers.get(2).acceptResolvedAddresses(any())).thenReturn(acceptReturnStatus);
      return true;
    Map<String, WeightedPolicySelection> targets = ImmutableMap.of(

          .isEqualTo(newConfigs[i - 1]);
      childHelpers.add(helper);
        "target0", new WeightedPolicySelection(
import com.google.common.collect.ImmutableMap;
    Object[] newConfigs = new Object[]{"newConfig1", "newConfig2", "newConfig3", "newConfig4"};
import static org.mockito.ArgumentMatchers.eq;
  @Test
            new WeightedChildPicker(weights[3], subchannelPickers[3]));
        "target1", weightedLbConfig1,
    }
/** Tests for {@link WeightedTargetLoadBalancer}. */
  };
  private final List<Helper> childHelpers = new ArrayList<>();
    // Error before any child balancer created.
    ArgumentCaptor<SubchannelPicker> pickerCaptor = ArgumentCaptor.forClass(SubchannelPicker.class);
        "target3", weightedLbConfig3);
  public void tearDown() {
        "target2", weightedLbConfig2,

import static org.mockito.Mockito.atLeastOnce;

  }
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedPolicySelection;

    }
        new FixedResultPicker(PickResult.withError(Status.DATA_LOSS)),
    assertThat(childBalancers).hasSize(5);
    new InetSocketAddress(8083),
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);

    }
    }
        .containsExactly(
import io.grpc.LoadBalancerRegistry;
    @Override
public class WeightedTargetLoadBalancerTest {
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    }
    Status acceptReturnStatus = Status.UNAVAILABLE.withDescription("Didn't like something");
import static org.mockito.Mockito.verifyNoMoreInteractions;
        eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));
    public LoadBalancer newLoadBalancer(Helper helper) {

    Attributes.Key<Object> fakeKey = Attributes.Key.create("fake_key");
import io.grpc.LoadBalancer.SubchannelPicker;

      return new FakeLoadBalancer(helper);
    overallPicker = (WeightedRandomPicker) pickerCaptor.getValue();
import static com.google.common.truth.Truth.assertThat;
  private final WeightedPolicySelection weightedLbConfig3 = new WeightedPolicySelection(
import org.junit.After;
        "target0", weightedLbConfig0,

/*
  // When the ChildHelper is asked to update the overall balancing state, it should not do that if
        new FixedResultPicker(PickResult.withError(Status.ABORTED)),
    for (LoadBalancer childBalancer : childBalancers) {
  };
    // One of READY child balancers goes to TRANSIENT_FAILURE.
            .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
  }
            .setLoadBalancingPolicyConfig(new WeightedTargetConfig(targets))
        // {foo, 40, config3}
        @Override

  @After
import io.grpc.LoadBalancerProvider;
    public boolean isAvailable() {
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(socketAddresses[1]);
    // All child balancers go to TRANSIENT_FAILURE.
import io.grpc.LoadBalancer.PickSubchannelArgs;
import java.util.ArrayList;
        // {bar, 20, config1}
    verify(childBalancers.get(0)).shutdown();
    public LoadBalancer newLoadBalancer(Helper helper) {


        mock(SubchannelPicker.class),
    // One child balancer goes to TRANSIENT_FAILURE.
          .acceptResolvedAddresses(resolvedAddressesCaptor.capture());
    public boolean isAvailable() {
        ArgumentCaptor.forClass(ResolvedAddresses.class);
        "target2",
    assertThat(childBalancers).hasSize(4);

    Helper weightedChildHelper0 = childHelpers.iterator().next();
    overallPicker = (WeightedRandomPicker) pickerCaptor.getValue();
            .setLoadBalancingPolicyConfig(new WeightedTargetConfig(targets))

    weightedTargetLb.handleNameResolutionError(Status.DATA_LOSS);
import org.junit.Test;
        ResolvedAddresses.newBuilder()
    assertThat(overallPicker.weightedChildPickers)
    verify(helper, times(1)).updateBalancingState(any(), any());
        }
    @Override
    weightedTargetLb.shutdown();
