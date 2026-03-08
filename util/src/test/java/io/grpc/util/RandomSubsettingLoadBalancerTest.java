import static com.google.common.truth.Truth.assertThat;
        subsetSize, mockChildLbProvider, childConfig);
      for (EquivalentAddressGroup eag : resolvedAddrCaptor.getValue().getAddresses()) {
        public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
            .setLoadBalancingPolicyConfig(config)
  @Test
  public void backendsCanBeDistributedEvenly_subsetting100_10_5() {
    Object childConfig = "someConfig";
        ssl.onSubchannelState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    BackendDetails(List<EquivalentAddressGroup> servers,
  public void setUp() {
        @Override
import org.mockito.stubbing.Answer;
    RandomSubsettingLoadBalancerConfig config = createRandomSubsettingLbConfig(
    FakeSocketAddress(String name) {
    }
import io.grpc.EquivalentAddressGroup;
 * limitations under the License.
  public void backendsCanBeDistributedEvenly_subsetting100_100_5() {
  }

            @Override

}
      int clientsCount, int serversCount, int subsetSize, int expectedMaxConnections) {

 * Copyright 2025 The gRPC Authors
 */
import io.grpc.LoadBalancer.ResolvedAddresses;
                }
  }
      }

    Object childConfig = "someConfig";
 *


    assertThat(maxConnections).isAtMost(expectedMaxConnections);
        ResolvedAddresses.newBuilder()

    assertThat(insubset).isEqualTo(subsetSize);
 * You may obtain a copy of the License at
        }
      };
  // verifies: https://github.com/grpc/proposal/blob/master/A68_graphics/subsetting100-100-5.png
import static org.mockito.ArgumentMatchers.any;

              .build();
    return new BackendDetails(servers, subchannels);
    RandomSubsettingLoadBalancerConfig config = createRandomSubsettingLbConfig(
import java.util.Map;
      this.subchannelStateListeners = Maps.newLinkedHashMap();

  public void handleNameResolutionError() {
      Subchannel subchannel = mock(Subchannel.class);
          return new RoundRobinLoadBalancer(helper);
    assertThat(resolvedAddrCaptor.getValue().getLoadBalancingPolicyConfig()).isEqualTo(childConfig);


  private BackendDetails backendDetails;
  }
      EquivalentAddressGroup addressGroup = new EquivalentAddressGroup(addr);
      this.name = name;
    Map<List<EquivalentAddressGroup>, Subchannel> subchannels = Maps.newLinkedHashMap();
            .setLoadBalancingPolicyConfig(config)
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
      loadBalancer.acceptResolvedAddresses(resolvedAddresses);
  private static class FakeSocketAddress extends SocketAddress {
                   Map<List<EquivalentAddressGroup>, Subchannel> subchannels) {
/*

      LoadBalancer.SubchannelStateListener ssl =

import static org.mockito.Mockito.when;
    loadBalancer.acceptResolvedAddresses(resolvedAddresses);
  private ArgumentCaptor<ResolvedAddresses> resolvedAddrCaptor;
    List<EquivalentAddressGroup> servers = Lists.newArrayList();

  }
        public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
      new TestUtils.StandardLoadBalancerProvider("foo_policy") {
  @Test

    loadBalancer.acceptResolvedAddresses(
import java.util.List;
  // verifies: https://github.com/grpc/proposal/blob/master/A68_graphics/subsetting500-10-5.png
      RandomSubsettingLoadBalancerConfig config = configs.get(i);
import io.grpc.LoadBalancer.Subchannel;
@RunWith(JUnit4.class)
        insubset += 1;
    List<RandomSubsettingLoadBalancerConfig> configs = Lists.newArrayList();
    RandomSubsettingLoadBalancerConfig config = createRandomSubsettingLbConfig(
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
            .build());
            .build());
  public void backendsCanBeDistributedEvenly_subsetting2000_100_5() {
    return new RandomSubsettingLoadBalancer.RandomSubsettingLoadBalancerConfig.Builder()
import java.util.Arrays;
  private final LoadBalancerProvider roundRobinLbProvider =
    private final List<EquivalentAddressGroup> servers;
import org.mockito.junit.MockitoJUnit;
    }
    int subsetSize = 3;
      servers.add(addressGroup);
            .setAddresses(ImmutableList.copyOf(backendDetails.servers))
  }
    for (int i = 0; i < clientsCount; i++) {
          return mockChildLb;
          new Answer<Subchannel>() {
import static org.mockito.Mockito.mock;
  }
  @Test
      assertThat(resolvedAddrCaptor.getValue().getAddresses().size()).isEqualTo(config.subsetSize);
    verify(mockChildLb).shutdown();
import io.grpc.LoadBalancerProvider;

      new TestUtils.StandardLoadBalancerProvider("round_robin") {
import static org.mockito.Mockito.doAnswer;

        ResolvedAddresses.newBuilder()
    int backendSize = 5;
        subsetSize, mockChildLbProvider, childConfig);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private RandomSubsettingLoadBalancerConfig createRandomSubsettingLbConfig(
  }
    Object childConfig = "someConfig";
    private final Map<List<EquivalentAddressGroup>, Subchannel> subchannels;

              final Subchannel subchannel = backendDetails.subchannels.get(args.getAddresses());
              }).when(subchannel).start(any(SubchannelStateListener.class));
  private class BackendDetails {

    verify(mockChildLb).acceptResolvedAddresses(resolvedAddrCaptor.capture());
 * you may not use this file except in compliance with the License.
            .setLoadBalancingPolicyConfig(config)

import org.mockito.Mock;
              when(subchannel.getAttributes()).thenReturn(args.getAttributes());

import org.mockito.Captor;
import io.grpc.Status;

 *
              CreateSubchannelArgs args = (CreateSubchannelArgs) invocation.getArguments()[0];
  }
    for (Subchannel subchannel : backendDetails.subchannels.values()) {

        subsetSize, roundRobinLbProvider, childConfig);
      // Verify ChildLB is only getting subsetSize ResolvedAddresses each time
  @Test
import static org.mockito.Mockito.atLeastOnce;
          connectionsByServer.put(addr, prev + 1);
      this.subchannels = subchannels;

    final String name;
          ResolvedAddresses.newBuilder()
import com.google.common.collect.ImmutableList;
      int subsetSize, LoadBalancerProvider childLbProvider, Object childConfig) {
      }
    loadBalancer = new RandomSubsettingLoadBalancer(mockHelper, seed);
public class RandomSubsettingLoadBalancerTest {


    }
import io.grpc.ConnectivityState;
              when(subchannel.getAllAddresses()).thenReturn(args.getAddresses());
  @Mock

      ResolvedAddresses resolvedAddresses =

          });
    verifyConnectionsByServer(2000, 10, 5, 1200);
    }
    Object childConfig = null;
package io.grpc.util;
      subchannels.put(Arrays.asList(addressGroup), subchannel);
        }

import org.junit.Rule;

    int subsetSize = 3;


import org.junit.runners.JUnit4;
                  return null;
    verifyConnectionsByServer(500, 10, 5, 600);
              .setAddresses(ImmutableList.copyOf(backendDetails.servers))
  public void backendsCanBeDistributedEvenly_subsetting100_100_25() {


            .build();


            .build();
        subsetSize, mockChildLbProvider, childConfig);
 *

    verifyConnectionsByServer(100, 100, 5, 15);
              doAnswer(new Answer<Void>() {

              return subchannel;
            .setChildConfig(newChildConfig(childLbProvider, childConfig))
  @Rule
            }

  // verifies: https://github.com/grpc/proposal/blob/master/A68_graphics/subsetting100-10-5.png
    RandomSubsettingLoadBalancerConfig config = createRandomSubsettingLbConfig(
  private LoadBalancer.Helper mockHelper;

    verify(mockChildLb).handleNameResolutionError(Status.DEADLINE_EXCEEDED);
import org.junit.runner.RunWith;

    ResolvedAddresses resolvedAddresses =
      SocketAddress addr = new FakeSocketAddress("server" + i);
  @Test
  @Test
    Map<SocketAddress, Integer> connectionsByServer = Maps.newLinkedHashMap();
    int maxConnections = Collections.max(connectionsByServer.values());
  }
  private RandomSubsettingLoadBalancer loadBalancer;
    return GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(provider, config);
            .setSubsetSize(subsetSize)
import java.net.SocketAddress;
  public void acceptResolvedAddresses_roundRobinChildLbPolicy() {
    loadBalancer.acceptResolvedAddresses(
    backendDetails = setupBackends(serversCount);
    loadBalancer.acceptResolvedAddresses(resolvedAddresses);
  }
      configs.add(createRandomSubsettingLbConfig(subsetSize, mockChildLbProvider, childConfig));
    verifyConnectionsByServer(100, 100, 25, 40);
  @Before
import com.google.common.collect.Maps;
      verify(mockChildLb, atLeastOnce()).acceptResolvedAddresses(resolvedAddrCaptor.capture());
  private SocketAddress mockSocketAddress;
        }
    loadBalancer.handleNameResolutionError(Status.DEADLINE_EXCEEDED);
  }
  public void acceptResolvedAddresses_mockedChildLbPolicy() {
                  subchannelStateListeners.put(subchannel,
        @Override
  private Object newChildConfig(LoadBalancerProvider provider, Object config) {
    }
import org.mockito.ArgumentCaptor;

    assertThat(resolvedAddrCaptor.getValue().getAddresses().size()).isEqualTo(subsetSize);
 * See the License for the specific language governing permissions and
      loadBalancer = new RandomSubsettingLoadBalancer(mockHelper, i);
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.mockito.Mockito.verify;
import io.grpc.LoadBalancer.CreateSubchannelArgs;
import org.mockito.invocation.InvocationOnMock;
    int seed = 0;
  @Test
        ResolvedAddresses.newBuilder()
                public Void answer(InvocationOnMock invocation) throws Throwable {
  private LoadBalancer mockChildLb;

  private final LoadBalancerProvider mockChildLbProvider =
 * Unless required by applicable law or agreed to in writing, software


            .setAddresses(ImmutableList.copyOf(backendDetails.servers))
    ResolvedAddresses resolvedAddresses =
                @Override

  // verifies: https://github.com/grpc/proposal/blob/master/A68_graphics/subsetting2000-10-5.png


  @Mock

import org.junit.Test;
    }
import org.junit.Before;
import io.grpc.internal.TestUtils;
import io.grpc.util.RandomSubsettingLoadBalancer.RandomSubsettingLoadBalancerConfig;

      when(mockHelper.createSubchannel(any(LoadBalancer.CreateSubchannelArgs.class))).then(
    Object childConfig = "someConfig";
    verifyConnectionsByServer(100, 10, 5, 65);
  }
import io.grpc.ConnectivityStateInfo;

    int insubset = 0;
import com.google.common.collect.Lists;
            .setLoadBalancingPolicyConfig(config)
import org.mockito.junit.MockitoRule;
      return "FakeSocketAddress-" + name;
              .setLoadBalancingPolicyConfig(config)
  }
    }
    for (int i = 0; i < backendCount; i++) {
  public void shutdown() {
  public final MockitoRule mockitoRule = MockitoJUnit.rule();
        for (SocketAddress addr : eag.getAddresses()) {
    @Override
    int subsetSize = 2;
  @Mock
import io.grpc.LoadBalancer.SubchannelStateListener;
      if (ssl != null) { // it might be null if it's not in the subset.
            .setAddresses(ImmutableList.of(new EquivalentAddressGroup(mockSocketAddress)))
    backendDetails = setupBackends(backendSize);
                        (SubchannelStateListener) invocation.getArguments()[0]);
        ResolvedAddresses.newBuilder()
  public void verifyConnectionsByServer(

            public Subchannel answer(InvocationOnMock invocation) throws Throwable {
            .setAddresses(ImmutableList.of(new EquivalentAddressGroup(mockSocketAddress)))

  private BackendDetails setupBackends(int backendCount) {
          Integer prev = connectionsByServer.getOrDefault(addr, 0);
  // verifies https://github.com/grpc/proposal/blob/master/A68_graphics/subsetting100-100-25.png
import java.util.Collections;
    private final Map<Subchannel, LoadBalancer.SubchannelStateListener> subchannelStateListeners;
  public void backendsCanBeDistributedEvenly_subsetting500_10_5() {
            .build();
    int subsetSize = 2;


  @Test
    loadBalancer.shutdown();
    for (int i = 0; i < clientsCount; i++) {
  @Captor

      };
  @Test
  }
      this.servers = servers;
          backendDetails.subchannelStateListeners.get(subchannel);
    public String toString() {
import io.grpc.LoadBalancer;

