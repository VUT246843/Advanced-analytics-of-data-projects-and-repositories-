        syncContext.execute(() ->
              .build();
  public void refCountedGetOrCreate_addsChildBeforeConfiguringChild() {
import io.grpc.LoadBalancer.ResolvedAddresses;
public class LbPolicyConfigurationTest {
        calledAlready.set(true);
      ChildLoadBalancingPolicy
import io.grpc.ConnectivityState;
      LoadBalancerRegistry.getDefaultRegistry().deregister(mockProvider);
      assertThat(e).hasMessageThat().contains("no valid childPolicy found");
    assertThat(childLbPolicy.getEffectiveChildPolicy("target"))
/*
  @Test
    factory.release(childPolicy2);
 *     http://www.apache.org/licenses/LICENSE-2.0
    try {

          .create("targetFieldName", ImmutableList.<Map<String, ?>>of());
    doReturn(lb).when(lbProvider).newLoadBalancer(any(Helper.class));
import java.util.Map;
    LoadBalancerProvider mockProvider = mock(LoadBalancerProvider.class);
            "targetFieldName",
      if (!calledAlready.get()) {
  }
    doReturn(ConfigOrError.fromConfig(new Object()))
        .containsExactly("foo", "bar", "targetFieldName", "target");

import io.grpc.NameResolver.ConfigOrError;
    }

  @Test
      factory.release(childPolicy);
@RunWith(JUnit4.class)

    try {
              .setAddresses(ImmutableList.<EquivalentAddressGroup>of())
import com.google.common.collect.ImmutableList;
 * you may not use this file except in compliance with the License.
          resolvedAddressFactory,
  @Before
    } catch (IllegalStateException e) {
            ImmutableMap.<String, Object>of("foo", "bar"),
 * See the License for the specific language governing permissions and
import org.junit.Test;
  private final RefCountedChildPolicyWrapperFactory factory =
    } catch (InvalidChildPolicyConfigException e) {
 */
  public void updateBalancingState_triggersListener() {
      return Status.OK;
import io.grpc.EquivalentAddressGroup;

import static com.google.common.truth.Truth.assertThat;
  });
    } catch (InvalidChildPolicyConfigException e) {
    assertThat(childPolicyWrapper.getPicker()).isEqualTo(childPicker);
  }
import io.grpc.LoadBalancer.Helper;
  }
    doReturn(mock(ChannelLogger.class)).when(helper).getChannelLogger();

              ImmutableMap.<String, Object>of(
    assertThat(childPolicy2).isEqualTo(childPolicy);
 * Copyright 2020 The gRPC Authors
      };
    } finally {
import static org.mockito.ArgumentMatchers.any;
  private final LoadBalancerProvider lbProvider = mock(LoadBalancerProvider.class);
  public void childLoadBalancingPolicy_noPolicyProvided() {
              lbProvider),
  private final ResolvedAddressFactory resolvedAddressFactory =
    // picker governs childPickers will be reported to parent LB
 *
package io.grpc.rls;
    SubchannelPicker childPicker = mock(SubchannelPicker.class);
    LoadBalancerRegistry.getDefaultRegistry().register(mockProvider);
        // list of children. In practice, this can be caused by CDS is_dynamic=true starting a watch
import io.grpc.rls.LbPolicyConfiguration.ChildLoadBalancingPolicy;
        }
import static org.junit.Assert.fail;
    when(lb.acceptResolvedAddresses(any(ResolvedAddresses.class))).thenReturn(Status.UNAVAILABLE);
    doReturn(syncContext).when(helper).getSynchronizationContext();
import io.grpc.LoadBalancer;
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.mockito.Mockito.times;
    String target = "target";
    verify(helper).updateBalancingState(ConnectivityState.READY, picker);
import io.grpc.rls.LbPolicyConfiguration.ChildPolicyWrapper.ChildPolicyReportingHelper;
        // Should end up calling this function again, as this child should already be added to the
      fail("parsing exception expected");

        @Override

    ChildPolicyWrapper childPolicy2 = factory.createOrGet(target);
import java.util.concurrent.atomic.AtomicBoolean;
  private final Helper helper = mock(Helper.class);
  }
      ChildLoadBalancingPolicy.create(
    doReturn(Status.OK).when(lb).acceptResolvedAddresses(any(ResolvedAddresses.class));
  public void childPolicyWrapper_refCounted() {
import org.mockito.ArgumentMatchers;
            mockProvider);
    ChildPolicyWrapper unused = factory.createOrGet("foo.google.com");
 * Unless required by applicable law or agreed to in writing, software
    }
import io.grpc.Status;

import io.grpc.ChannelLogger;

    ChildPolicyWrapper childPolicy = factory.createOrGet(target);
  @Test
    when(mockProvider.getPolicyName()).thenReturn("rls");
import io.grpc.rls.LbPolicyConfiguration.InvalidChildPolicyConfigException;
          ImmutableList.<Map<String, ?>>of(
  }
    }
import io.grpc.rls.LbPolicyConfiguration.RefCountedChildPolicyWrapperFactory;
            factory.acceptResolvedAddressFactory(resolvedAddressFactory));
      assertThat(e).hasMessageThat().contains("already released");
import io.grpc.LoadBalancerRegistry;
  private final SubchannelPicker picker = mock(SubchannelPicker.class);
  public void setUp() {
          return ResolvedAddresses.newBuilder()
import io.grpc.LoadBalancerProvider;

import org.junit.runner.RunWith;
    verify(lb, times(2)).acceptResolvedAddresses(any(ResolvedAddresses.class));
  }
          new ChildLoadBalancingPolicy(
    assertThat(factory.childPolicyMap).isEmpty();
      fail("should not be able to access already released policy");

  @Test
    try {
import com.google.common.collect.ImmutableMap;

    ChildPolicyWrapper childPolicyWrapper = factory.createOrGet("foo.google.com");
  private final SynchronizationContext syncContext = new SynchronizationContext((t, e) -> {
                  "rls", ImmutableMap.of(), "rls2", ImmutableMap.of())));
      }
    });
  }
  @Test
    when(lb.acceptResolvedAddresses(any(ResolvedAddresses.class))).thenAnswer(i -> {
    assertThat(factory.childPolicyMap.keySet()).containsExactly(target);

        // when XdsClient already has the cluster cached (e.g., from another channel).
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
    childPolicyReportingHelper.updateBalancingState(ConnectivityState.READY, childPicker);
    factory.createOrGet("target");
    assertThat(factory.childPolicyMap.keySet()).containsExactly(target);
import static org.mockito.Mockito.doReturn;
        public ResolvedAddresses create(Object childLbConfig) {
      new ResolvedAddressFactory() {
  }

  public void childLoadBalancingPolicy_effectiveChildPolicy() {
      new RefCountedChildPolicyWrapperFactory(
    LoadBalancerProvider mockProvider = mock(LoadBalancerProvider.class);
        new ChildLoadBalancingPolicy(
import org.junit.runners.JUnit4;
          new ChildLoadBalancerHelperProvider(helper, subchannelStateManager, picker));
 *
 * limitations under the License.

    assertThat(factory.childPolicyMap.keySet()).containsExactly(target);
  private final LoadBalancer lb = mock(LoadBalancer.class);

  public void childLoadBalancingPolicy_tooManyChildPolicies() {
    AtomicBoolean calledAlready = new AtomicBoolean();
    assertThat(childLbPolicy.getEffectiveLbProvider()).isEqualTo(mockProvider);

import io.grpc.LoadBalancer.SubchannelPicker;
    ChildLoadBalancingPolicy childLbPolicy =
    ChildPolicyReportingHelper childPolicyReportingHelper = childPolicyWrapper.getHelper();
    verify(helper).refreshNameResolution();
import io.grpc.rls.ChildLoadBalancerHelper.ChildLoadBalancerHelperProvider;
      assertThat(e).hasMessageThat()
import static org.mockito.Mockito.when;
              "targetFieldName",
  private final SubchannelStateManager subchannelStateManager = new SubchannelStateManagerImpl();
          "targetFieldName",
import static org.mockito.Mockito.mock;
  public void childPolicyWrapper_addressesRejected() {

      fail("parsing exception expected");
    throw new AssertionError(e);

          .contains("childPolicy should have exactly one loadbalancing policy");
import io.grpc.rls.LbPolicyConfiguration.ChildPolicyWrapper;
import io.grpc.SynchronizationContext;
  @Test
              ImmutableMap.<String, Object>of("foo", "bar"),
import static org.mockito.Mockito.verify;
    factory.release(childPolicy);
 *
import org.junit.Before;
    when(mockProvider.isAvailable()).thenReturn(true);

        .when(lbProvider).parseLoadBalancingPolicyConfig(ArgumentMatchers.<Map<String, ?>>any());
  @Test
}
