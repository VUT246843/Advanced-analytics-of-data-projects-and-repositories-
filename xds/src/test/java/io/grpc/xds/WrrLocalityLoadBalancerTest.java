 * Unless required by applicable law or agreed to in writing, software

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import static org.mockito.Mockito.when;
    // With no locality weights, we should get a TRANSIENT_FAILURE.
  private LoadBalancerProvider mockChildProvider;
        pickerReturns(PickResult.withError(status)));
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedPolicySelection;
  @Rule
  /**

  }
      }
   */
    // A two locality cluster with a mock child LB policy.
import static com.google.common.truth.Truth.assertThat;

import org.mockito.junit.MockitoRule;
import io.grpc.xds.WrrLocalityLoadBalancer.WrrLocalityConfig;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
        mockWeightedTargetLb);
        }
import io.grpc.util.GracefulSwitchLoadBalancer;
      private FakeSocketAddress(String name) {
  public void configEquality() {
import org.mockito.junit.MockitoJUnit;
            .build());

    WrrLocalityConfig wlConfig = new WrrLocalityConfig(childPolicy);
import io.grpc.Status;
    String localityOne = "localityOne";
import static org.mockito.ArgumentMatchers.eq;
    //    .get(XdsAttributes.ATTR_LOCALITY_WEIGHTS)).isNull();
            makeAddress("addr2", localityTwo, 2)));
    WeightedTargetConfig wtConfig = (WeightedTargetConfig) config;

  @Mock
    //assertThat(resolvedAddressesCaptor.getValue().getAttributes()
    Object childPolicy = newChildConfig(mockChildProvider, null);

import io.grpc.LoadBalancerRegistry;
package io.grpc.xds;

}
  }
    verify(mockHelper).getAuthority();
 *
import org.junit.runners.JUnit4;

 * See the License for the specific language governing permissions and
    if (localityWeight != null) {
 */
        ImmutableList.of(
  }
    when(mockChildProvider.newLoadBalancer(isA(Helper.class))).thenReturn(mockChildLb);
    WrrLocalityConfig differentConfig = new WrrLocalityConfig(
      });
 * You may obtain a copy of the License at
    assertThat(wtConfig.targets).containsEntry(localityTwo,
      public String toString() {
 *
    assertThat(config).isInstanceOf(WeightedTargetConfig.class);
        ImmutableList.of(makeAddress("addr", "test-locality", 1)));
  @Before
    new EqualsTester().addEqualityGroup(configOne, configTwo).addEqualityGroup(differentConfig)
    deliverAddresses(wlConfig, ImmutableList.of(makeAddress("addr1", "test-locality", 1)));
      @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
    verify(mockHelper).updateBalancingState(
        }
  @Captor

    // Assert that the child policy and the locality weights were correctly mapped to a
        return name;
  public void setUp() {
  }
        return Objects.equals(name, that.name);

import org.mockito.Captor;
    return GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(provider, config);

  private LoadBalancerRegistry lbRegistry = new LoadBalancerRegistry();
        this.name = name;
  public final MockitoRule mockito = MockitoJUnit.rule();
    // in a ResolvedAddresses attribute.
    return AddressFilter.setPathFilter(eag, Collections.singletonList(locality));
 * Tests for {@link WrrLocalityLoadBalancerProvider}.
    Attributes.Builder attrBuilder = Attributes.newBuilder()



  private LoadBalancerProvider mockWeightedTargetProvider;
import com.google.common.testing.EqualsTester;
 * Licensed under the Apache License, Version 2.0 (the "License");
    deliverAddresses(wlConfig,
  @Test
    loadBalancer.acceptResolvedAddresses(
import io.grpc.ConnectivityState;
 *
    // WeightedTargetConfig.

    verify(mockHelper).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE),
    WrrLocalityConfig configTwo = new WrrLocalityConfig(newChildConfig(mockChildProvider, null));
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
    WrrLocalityConfig wlConfig = new WrrLocalityConfig(childPolicy);
      private final String name;
import static org.mockito.ArgumentMatchers.isA;
    loadBalancer.shutdown();
    verify(mockWeightedTargetLb).handleNameResolutionError(status);
          return false;


  @Mock
  @Test
    }
    assertThat(wtConfig.targets).hasSize(2);

import static io.grpc.xds.XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME;
import io.grpc.LoadBalancer.ResolvedAddresses;
        attrBuilder.build());
import io.grpc.LoadBalancer;
import java.net.SocketAddress;
import org.junit.Rule;
import org.junit.Test;
        new WeightedPolicySelection(2, childPolicy));

    deliverAddresses(new WrrLocalityConfig(newChildConfig(mockChildProvider, null)),
  private static EquivalentAddressGroup makeAddress(final String name, String locality,
  public void localityWeightAttributeNotPropagated() {
        }
import static io.grpc.LoadBalancerMatchers.pickerReturns;

  }
        ResolvedAddresses.newBuilder().setAddresses(addresses).setLoadBalancingPolicyConfig(config)
        pickerReturns(PickResult.withError(status)));

  public void acceptResolvedAddresses_noLocalityWeights() {
    verify(mockWeightedTargetLb).shutdown();
  public void shutdown() {
      public boolean equals(Object o) {
import io.grpc.Attributes;
    class FakeSocketAddress extends SocketAddress {

        ImmutableList.of(makeAddress("addr1", "test-locality", 1)));
  private LoadBalancer mockWeightedTargetLb;
  @Test
    lbRegistry.register(mockWeightedTargetProvider);
      new Thread.UncaughtExceptionHandler() {
    when(mockWeightedTargetProvider.getPolicyName()).thenReturn(WEIGHTED_TARGET_POLICY_NAME);
  }
      attrBuilder.set(XdsAttributes.ATTR_LOCALITY_WEIGHT, localityWeight);

  }
  private Object newChildConfig(LoadBalancerProvider provider, Object config) {
      @Override
          return true;
      @Override
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedTargetConfig;
  private Helper mockHelper;
    EquivalentAddressGroup eag = new EquivalentAddressGroup(new FakeSocketAddress(name),
    }
import io.grpc.EquivalentAddressGroup;
        FakeSocketAddress that = (FakeSocketAddress) o;
    loadBalancer = new WrrLocalityLoadBalancer(mockHelper, lbRegistry);
  public void handleNameResolutionError_noChildLb() {

  }
      }
@RunWith(JUnit4.class)
    WrrLocalityConfig configOne = new WrrLocalityConfig(newChildConfig(mockChildProvider, null));
public class WrrLocalityLoadBalancerTest {
        public void uncaughtException(Thread t, Throwable e) {
        return Objects.hash(name);
import java.util.List;

  @Mock

      }
import org.junit.Before;
    // The child config is delivered wrapped in the wrr_locality config and the locality weights
  private LoadBalancer mockChildLb;
    Object config = resolvedAddressesCaptor.getValue().getLoadBalancingPolicyConfig();
    when(mockChildProvider.getPolicyName()).thenReturn("round_robin");
    assertThat(wtConfig.targets).containsEntry(localityOne,
    when(mockHelper.getSynchronizationContext()).thenReturn(syncContext);
import static org.mockito.Mockito.never;

    String localityTwo = "localityTwo";
import io.grpc.LoadBalancer.Helper;


          throw new AssertionError(e);
    // The child config is delivered wrapped in the wrr_locality config and the locality weights
    loadBalancer.handleNameResolutionError(status);
/**
    deliverAddresses(new WrrLocalityConfig(newChildConfig(mockChildProvider, null)),
    Status status = Status.DEADLINE_EXCEEDED.withDescription("too slow");
    deliverAddresses(wlConfig, ImmutableList.of(makeAddress("addr", "test-locality", null)));
        .testEquals();
        eq(ConnectivityState.TRANSIENT_FAILURE),
      public int hashCode() {
        newChildConfig(mockChildProvider, "config"));

   * Create a locality-labeled address.
  @Mock

import static org.mockito.Mockito.verify;
  @Test
      Integer localityWeight) {
    verify(mockWeightedTargetLb).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
        if (!(o instanceof FakeSocketAddress)) {
    // in a ResolvedAddresses attribute.
    // Assert that the child policy and the locality weights were correctly mapped to a
    // A two locality cluster with a mock child LB policy.
    verify(mockWeightedTargetLb).acceptResolvedAddresses(resolvedAddressesCaptor.capture());
        pickerReturns(Status.Code.UNAVAILABLE));
  @Mock
            makeAddress("addr1", localityOne, 1),
  }
      }
import io.grpc.SynchronizationContext;
    Object childPolicy = newChildConfig(mockChildProvider, null);

    Object childPolicy = newChildConfig(mockChildProvider, null);

    verify(mockHelper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE),
  public void acceptResolvedAddresses() {
import org.mockito.Mock;

    // WeightedTargetConfig.
        @Override
  private ArgumentCaptor<ResolvedAddresses> resolvedAddressesCaptor;
  @Test
        new WeightedPolicySelection(1, childPolicy));
  private void deliverAddresses(WrrLocalityConfig config, List<EquivalentAddressGroup> addresses) {
  }
    lbRegistry.register(mockWeightedTargetProvider);
  @Test

import java.util.Objects;
    Status status = Status.DEADLINE_EXCEEDED.withDescription("down low");
 * limitations under the License.
  public void handleNameResolutionError_withChildLb() {
  private final SynchronizationContext syncContext = new SynchronizationContext(
/*
        if (this == o) {
    when(mockWeightedTargetProvider.newLoadBalancer(isA(Helper.class))).thenReturn(

    when(mockWeightedTargetProvider.isAvailable()).thenReturn(true);
 * you may not use this file except in compliance with the License.
    WrrLocalityConfig wlConfig = new WrrLocalityConfig(childPolicy);
import org.mockito.ArgumentCaptor;


import io.grpc.LoadBalancer.PickResult;
import org.junit.runner.RunWith;
import io.grpc.LoadBalancerProvider;
    loadBalancer.handleNameResolutionError(status);
        .set(EquivalentAddressGroup.ATTR_LOCALITY_NAME, locality);
 * Copyright 2022 The gRPC Authors
  }
  private WrrLocalityLoadBalancer loadBalancer;

