    private Status upstreamError;

    assertThat(childBalancer2.shutdown).isTrue();
    Subchannel subchannel2 = mock(Subchannel.class);
    assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
    // Reactivate policy_a, balancing state update reflects the latest connectivity state and
  @Test
    for (FakeLoadBalancer childLb : childBalancers) {
    assertThat(childBalancer2.upstreamError.getDescription()).isEqualTo("unknown error");
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
    FakeLoadBalancerProvider(String policyName, boolean failing) {
    verify(helper, atLeast(2))
    public boolean isAvailable() {


    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
import org.junit.After;
    lbConfigInventory.put("childA", new Object());
        public void uncaughtException(Thread t, Throwable e) {
    public int getPriority() {
                XdsNameResolver.CLUSTER_SELECTION_KEY, clusterName),
    verify(helper, times(2))
    FakeLoadBalancer childBalancer2 = getChildBalancerByName("policy_b");  // policy_b
 */
import org.junit.runners.JUnit4;
        Status.UNKNOWN.withDescription("unknown error"));
        .filter(b -> b.name.equals("policy_b"))
import static org.mockito.Mockito.when;
package io.grpc.xds;
  private final class FakeLoadBalancer extends LoadBalancer {
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
  }
 * you may not use this file except in compliance with the License.
  private void deliverResolvedAddresses(final Map<String, String> childPolicies, boolean failing) {
    void deliverSubchannelState(final Subchannel subchannel, ConnectivityState state) {
    Subchannel subchannel = mock(Subchannel.class);
import static org.mockito.Mockito.times;
  public void acceptResolvedAddressesUpdatesChannelPicker() {
  ArgumentCaptor<SubchannelPicker> pickerCaptor;
    }
import io.grpc.MethodDescriptor.MethodType;
    assertThat(pickSubchannel(picker, "childB")).isEqualTo(PickResult.withNoResult());



    }

    assertThat(childBalancer1.upstreamError.getDescription()).isEqualTo("resolver error");
import java.util.Arrays;
    assertThat(childBalancers.stream()
          return PickResult.withSubchannel(subchannel);
import io.grpc.Status.Code;
        fakeLoadBalancerProviderCache.put(Arrays.asList(childPolicyName, failing), lbProvider);
            .build());
    // picker.
import io.grpc.internal.PickSubchannelArgsImpl;
    FakeLoadBalancer childBalancer2 = getChildBalancerByName("policy_b");
  private final Map<String, Object> lbConfigInventory = new HashMap<>();
    FakeLoadBalancer childBalancer2 = getChildBalancerByName("policy_b");
      FakeLoadBalancerProvider lbProvider =
    assertThat(childBalancers).hasSize(2);
    }
    assertThat(status.getDescription()).isEqualTo(
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(pickSubchannel(pickerCaptor.getValue(), "childA").getSubchannel())

            .setAddresses(Collections.<EquivalentAddressGroup>emptyList())
      Object policy =
    public void handleNameResolutionError(Status error) {
import io.grpc.LoadBalancer.PickDetailsConsumer;
        ClusterManagerLoadBalancer.DELAYED_CHILD_DELETION_TIME_MINUTES, TimeUnit.MINUTES);
        Status.UNAVAILABLE.withDescription("resolver error"));
  private ClusterManagerLoadBalancer clusterManagerLoadBalancer;
    }
      }
import static org.mockito.Mockito.atLeastOnce;
            TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(Status.INTERNAL)));
  private LoadBalancer.Helper helper;
  }
import org.mockito.ArgumentCaptor;
    clusterManagerLoadBalancer = new ClusterManagerLoadBalancer(helper);
          throw new AssertionError(e);
  public void handleNameResolutionError_afterChildLbsInstantiated_propagateToChildLbs() {
import io.grpc.LoadBalancer.ResolvedAddresses;
 * Unless required by applicable law or agreed to in writing, software
    @Override
      };
  }
  private Map<List<Object>, FakeLoadBalancerProvider> fakeLoadBalancerProviderCache
    FakeLoadBalancer childBalancer1 = getChildBalancerByName("policy_a");
      this.failing = failing;
      shutdown = true;
  }
          GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(lbProvider, childConfig);
      String childPolicyName = childPolicies.get(name);
        Status.UNAVAILABLE.withDescription("resolver error"));
    assertThat(pickSubchannel(picker, "childC")).isEqualTo(PickResult.withNoResult());
import java.util.ArrayList;
import io.grpc.Metadata;
    }
        }
    FakeLoadBalancer childBalancer = childBalancers.iterator().next();

import io.grpc.Status;
    // LB shutdown and subchannel state change can happen simultaneously. If shutdown runs first,


  private ClusterManagerConfig buildConfig(Map<String, String> childPolicies, boolean failing) {
        @Override

    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
    verify(helper).updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
      config = resolvedAddresses.getLoadBalancingPolicyConfig();
            MethodDescriptor.<Void, Void>newBuilder()

    verify(helper, times(1)).updateBalancingState(
    assertThat(childBalancer2.upstreamError.getCode()).isEqualTo(Code.UNKNOWN);
import io.grpc.SynchronizationContext;
    deliverResolvedAddresses(ImmutableMap.of("childB", "policy_b"));
    verify(helper).updateBalancingState(
import static org.mockito.ArgumentMatchers.eq;
 * limitations under the License.
    private final String name;
      this.helper = helper;
    // state was only updated once but that the new state reflects the state the child LB reported.
    assertThat(childBalancers).hasSize(2);
          fakeLoadBalancerProviderCache.get(Arrays.asList(childPolicyName, failing));
        .isEqualTo(subchannel2);
import static com.google.common.truth.Truth.assertThat;
    return new ClusterManagerConfig(childConfigs);
import static org.mockito.Mockito.verifyNoMoreInteractions;
  public void raceBetweenShutdownAndChildLbBalancingStateUpdate() {
    clearInvocations(helper);
  }
    picker = pickerCaptor.getValue();
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
        new PickSubchannelArgsImpl(
    assertThat(pickSubchannel(picker, "childA").getSubchannel()).isEqualTo(subchannel1);
                .setFullMethodName("/service/method")

    public LoadBalancer newLoadBalancer(Helper helper) {
    childBalancer1.deliverSubchannelState(subchannel, ConnectivityState.READY);
            new Metadata(),
    assertThat(pickSubchannel(picker, "childB")).isEqualTo(PickResult.withNoResult());
@RunWith(JUnit4.class)
      return Status.OK;
      = new HashMap<>();
    verifyNoMoreInteractions(helper);
      helper.updateBalancingState(state, picker);
  }

    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"), true);
  }
        .count()).isEqualTo(1);
/** Tests for {@link ClusterManagerLoadBalancer}. */

    // The test child LBs would have triggered state updates, let's make sure the overall balancing

  public void setUp() {
        eq(ConnectivityState.READY), any(SubchannelPicker.class));
import org.mockito.junit.MockitoJUnit;
 * See the License for the specific language governing permissions and

  @Test
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
    clusterManagerLoadBalancer.handleNameResolutionError(
    private final Helper helper;
import org.mockito.Mock;
    assertThat(childBalancers).hasSize(3);
    assertThat(childBalancer1.config).isEqualTo(lbConfigInventory.get("childA"));
  }

      childBalancers.remove(this);
    public String getPolicyName() {


import org.junit.runner.RunWith;
import io.grpc.LoadBalancer.PickSubchannelArgs;
  }
  private final SynchronizationContext syncContext = new SynchronizationContext(
import io.grpc.internal.FakeClock;
      if (lbProvider == null) {
    @Override
  @Before
    FakeLoadBalancer childBalancer1 = getChildBalancerByName("policy_a");  // policy_a (deactivated)
import io.grpc.LoadBalancer.Helper;
        return childLb;
      this.policyName = policyName;
    @Override
    assertThat(childBalancer2.upstreamError.getCode()).isEqualTo(Code.UNAVAILABLE);
import io.grpc.testing.TestMethodDescriptors;
    FakeLoadBalancer childBalancer3 = getChildBalancerByName("policy_c");
  @Test
        public PickResult pickSubchannel(PickSubchannelArgs args) {
import io.grpc.LoadBalancer.SubchannelPicker;

      childBalancers.add(balancer);
    assertThat(pickSubchannel(picker, "childA")).isEqualTo(PickResult.withNoResult());
    verify(helper, atLeastOnce()).updateBalancingState(
  private final class FakeLoadBalancerProvider extends LoadBalancerProvider {
import static org.mockito.Mockito.mock;
      assertThat(childLb.shutdown).isTrue();
      return balancer;
import static org.mockito.ArgumentMatchers.any;
    lbConfigInventory.put("childC", null);
      return true;
  public void handleNameResolutionError_notPropagateToDeactivatedChildLbs() {
    private final boolean failing;
    private Object config;
    for (FakeLoadBalancer childLb : childBalancers) {
import static org.mockito.Mockito.verify;
    FakeLoadBalancer childBalancer1 = getChildBalancerByName("policy_a");  // policy_a (deactivated)
import java.util.Collections;
import org.mockito.junit.MockitoRule;
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
            .setLoadBalancingPolicyConfig(buildConfig(childPolicies, failing))
    assertThat(childBalancer1.upstreamError.getCode()).isEqualTo(Code.UNAVAILABLE);
    fakeClock.forwardTime(
 *

    clusterManagerLoadBalancer.shutdown();
  @Captor
import org.junit.Test;
    when(helper.getSynchronizationContext()).thenReturn(syncContext);
                .build(),

    }
  }
import java.util.HashMap;
    FakeLoadBalancer childBalancer1 = getChildBalancerByName("policy_a");
      this.name = name;
    }
      return policyName;
    FakeLoadBalancer(String name, Helper helper, boolean failing) {
    verify(helper).updateBalancingState(
import static org.mockito.Mockito.clearInvocations;
            CallOptions.DEFAULT.withOption(
                .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
      SubchannelPicker picker = new SubchannelPicker() {


    childBalancer1.deliverSubchannelState(subchannel1, ConnectivityState.READY);
  @After
/*
            new PickDetailsConsumer() {});
    childBalancer.deliverSubchannelState(mock(Subchannel.class), ConnectivityState.READY);
  @Test
  private final List<FakeLoadBalancer> childBalancers = new ArrayList<>();

  }
    assertThat(childBalancer2.shutdown).isFalse();
import io.grpc.CallOptions;
        .filter(b -> b.name.equals("policy_a"))
import io.grpc.LoadBalancer.Subchannel;
    clusterManagerLoadBalancer.shutdown();
    Status status = pickSubchannel(picker, "childB").getStatus();
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
    FakeLoadBalancer childBalancer1 = getChildBalancerByName("policy_a");
    Subchannel subchannel1 = mock(Subchannel.class);


    verify(helper).updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
    }
        .isEqualTo(1);  // (delayed) shutdown because "childB" is removed
  public void updateBalancingStateFromChildBalancers() {
  private void deliverResolvedAddresses(final Map<String, String> childPolicies) {
 * Copyright 2020 The gRPC Authors
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
import static org.mockito.Mockito.never;
    }
  public void ignoreBalancingStateUpdateForDeactivatedChildLbs() {

      if (failing) {
    assertThat(childBalancer1.shutdown).isFalse();
import io.grpc.LoadBalancer.PickResult;

    assertThat(childBalancer1.upstreamError).isNull();
  }
  }
  private FakeLoadBalancer getChildBalancerByName(String name) {
}
  public void noDuplicateOverallBalancingStateUpdate() {
import io.grpc.ConnectivityState;
      return 0;  // doesn't matter
    private final boolean failing;
        eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
        eq(TRANSIENT_FAILURE), isA(SubchannelPicker.class));
  @Test
        }

import java.util.concurrent.TimeUnit;


    lbConfigInventory.put("childB", new Object());
    clusterManagerLoadBalancer.handleNameResolutionError(
 *
    // Receive an updated config.
  @Test
    when(helper.getScheduledExecutorService()).thenReturn(fakeClock.getScheduledExecutorService());
  }
import io.grpc.xds.ClusterManagerLoadBalancerProvider.ClusterManagerConfig;
    }

      new Thread.UncaughtExceptionHandler() {
import static org.mockito.Mockito.atLeast;
        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
    SubchannelPicker picker = pickerCaptor.getValue();
        eq(ConnectivityState.CONNECTING), any(SubchannelPicker.class));
import io.grpc.LoadBalancer;
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
    childBalancer2.deliverSubchannelState(subchannel2, ConnectivityState.READY);
  // same.
    assertThat(pickSubchannel(picker, "childA")).isEqualTo(PickResult.withNoResult());
    }
    @Override
    deliverResolvedAddresses(ImmutableMap.of("childB", "policy_b"));


import io.grpc.LoadBalancerProvider;
      });
    // delayed policy_b deletion
    assertThat(childBalancer2.config).isEqualTo(lbConfigInventory.get("childB"));
      }
public class ClusterManagerLoadBalancerTest {
 * Licensed under the Apache License, Version 2.0 (the "License");
        .count()).isEqualTo(1);
  // Prevent ClusterManagerLB from detecting different providers even when the configuration is the
import java.util.LinkedHashMap;
import io.grpc.EquivalentAddressGroup;
                .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
    }
      FakeLoadBalancer balancer = new FakeLoadBalancer(policyName, helper, failing);
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Override
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    return null;
        @Override
    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childC", "policy_c"));

    deliverResolvedAddresses(childPolicies, false);
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                .setType(MethodType.UNARY)
  public void handleNameResolutionError_beforeChildLbsInstantiated_returnErrorPicker() {
import com.google.common.collect.ImmutableMap;
  public void tearDown() {
  }
    assertThat(childBalancer3.config).isEqualTo(lbConfigInventory.get("childC"));
import io.grpc.util.GracefulSwitchLoadBalancer;
  @Mock

    deliverResolvedAddresses(ImmutableMap.of("childA", "policy_a", "childB", "policy_b"));
import org.junit.Before;
    }
    assertThat(pickSubchannel(pickerCaptor.getValue(), "childB").getSubchannel())
        helper.updateBalancingState(
    clusterManagerLoadBalancer.acceptResolvedAddresses(
    return picker.pickSubchannel(args);
import java.util.List;
    assertThat(childBalancers.stream()
        .isEqualTo(subchannel);
  private final FakeClock fakeClock = new FakeClock();
    private final String policyName;

    private boolean shutdown;
    SubchannelPicker picker = pickerCaptor.getValue();


 *
    Map<String, Object> childConfigs = new LinkedHashMap<>();
      Object childConfig = lbConfigInventory.get(name);
      }
    clusterManagerLoadBalancer.handleNameResolutionError(
  }
import static org.mockito.ArgumentMatchers.isA;
import org.mockito.Captor;
        "CDS encountered error: unable to find available subchannel for cluster childB");

    public void shutdown() {
    assertThat(childBalancers).hasSize(2);
import java.util.Map;
import io.grpc.MethodDescriptor;
  private static PickResult pickSubchannel(SubchannelPicker picker, String clusterName) {
    assertThat(fakeClock.numPendingTasks())
        ResolvedAddresses.newBuilder()
    @Override
    assertThat(childBalancer2.upstreamError.getDescription()).isEqualTo("resolver error");
      childConfigs.put(name, policy);

import org.junit.Rule;
    PickSubchannelArgs args =
  @Test
        lbProvider = new FakeLoadBalancerProvider(childPolicyName, failing);
    verify(helper, never()).updateBalancingState(
      upstreamError = error;
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(result.getStatus().getDescription()).isEqualTo("resolver error");
    // any further balancing state update should be ignored.
    for (String name : childPolicies.keySet()) {
  }
      if (childLb.name.equals(name)) {

    FakeLoadBalancer childBalancer2 = getChildBalancerByName("policy_b");
 * You may obtain a copy of the License at
  @Test
      this.failing = failing;


