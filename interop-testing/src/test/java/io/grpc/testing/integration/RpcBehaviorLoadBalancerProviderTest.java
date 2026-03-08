 * See the License for the specific language governing permissions and

  public void acceptResolvedAddressesDelegated() {
import com.google.common.collect.ImmutableMap;
public class RpcBehaviorLoadBalancerProviderTest {
    RpcBehaviorLoadBalancer lb = new RpcBehaviorLoadBalancer(new RpcBehaviorHelper(mockHelper),


import io.grpc.ConnectivityState;
    helper.setRpcBehavior("error-code-15");
        .setAttributes(Attributes.newBuilder().build()).build();
  @Mock
        .parseLoadBalancingPolicyConfig(
  }
    verify(mockDelegateLb).acceptResolvedAddresses(resolvedAddresses);
 * You may obtain a copy of the License at
  public final MockitoRule mocks = MockitoJUnit.rule();
/*
    ResolvedAddresses resolvedAddresses = buildResolvedAddresses(buildConfig());
import org.mockito.junit.MockitoRule;
import io.grpc.internal.PickSubchannelArgsImpl;

  }
import org.junit.Test;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  public void pickerAddsRpcBehaviorMetadata() {

        .setAddresses(ImmutableList.of(
    lb.acceptResolvedAddresses(resolvedAddresses);
 * Copyright 2022 The gRPC Authors
  @Test
            new EquivalentAddressGroup(new SocketAddress() {
    RpcBehaviorHelper helper = new RpcBehaviorHelper(mockHelper);

            ImmutableMap.of("foo", "bar")).getError();

        .get(Metadata.Key.of("rpc-behavior", Metadata.ASCII_STRING_MARSHALLER))).isEqualTo(
import io.grpc.testing.integration.RpcBehaviorLoadBalancerProvider.RpcBehaviorConfig;
  }
  }
import com.google.common.collect.ImmutableList;
    Status status = new RpcBehaviorLoadBalancerProvider().parseLoadBalancingPolicyConfig(
  }
import static org.mockito.ArgumentMatchers.isA;
import io.grpc.Metadata;
  public void helperWrapsPicker() {
import io.grpc.Status;
    assertThat(args.getHeaders()
    verify(mockDelegateLb).handleResolvedAddresses(resolvedAddresses);
    assertThat(buildConfig().rpcBehavior).isEqualTo("error-code-15");
import io.grpc.LoadBalancer.SubchannelPicker;
import java.net.SocketAddress;

  @Mock

 * limitations under the License.
        .setLoadBalancingPolicyConfig(config)
        "error-code-15");
  private ResolvedAddresses buildResolvedAddresses(RpcBehaviorConfig config) {
import io.grpc.EquivalentAddressGroup;
@RunWith(JUnit4.class)

    helper.updateBalancingState(ConnectivityState.READY, mockPicker);
    assertThat(status.getDescription()).contains("rpcBehavior");
  }
}
  public void handleResolvedAddressesDelegated() {
 *
  @Test
        isA(RpcBehaviorPicker.class));
  public void parseValidConfig() {
 * Unless required by applicable law or agreed to in writing, software
  private RpcBehaviorConfig buildConfig() {
import io.grpc.LoadBalancer.Helper;
 */
/**
import io.grpc.LoadBalancer;
 * you may not use this file except in compliance with the License.
  }
import io.grpc.testing.integration.RpcBehaviorLoadBalancerProvider.RpcBehaviorLoadBalancer;
import org.mockito.junit.MockitoJUnit;
 * Unit tests for {@link RpcBehaviorLoadBalancerProvider}.
    RpcBehaviorLoadBalancer lb = new RpcBehaviorLoadBalancer(new RpcBehaviorHelper(mockHelper),
import io.grpc.CallOptions;
  }
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.verify;
        mockDelegateLb);
import io.grpc.testing.integration.RpcBehaviorLoadBalancerProvider.RpcBehaviorHelper;
 */
  private SubchannelPicker mockPicker;

  @Test

    return resolvedAddresses;
import org.mockito.Mock;
 * distributed under the License is distributed on an "AS IS" BASIS,
            ImmutableMap.of("rpcBehavior", "error-code-15")).getConfig();
  private Helper mockHelper;
import io.grpc.Attributes;
  @Test
import org.junit.runner.RunWith;
  @Test
import io.grpc.testing.TestMethodDescriptors;
    new RpcBehaviorPicker(mockPicker, "error-code-15").pickSubchannel(args);
import io.grpc.testing.integration.RpcBehaviorLoadBalancerProvider.RpcBehaviorPicker;
import static org.mockito.ArgumentMatchers.eq;

 *     http://www.apache.org/licenses/LICENSE-2.0

    ResolvedAddresses resolvedAddresses = ResolvedAddresses.newBuilder()
    lb.handleResolvedAddresses(resolvedAddresses);

        new Metadata(), CallOptions.DEFAULT, new LoadBalancer.PickDetailsConsumer() {});

import org.junit.Rule;
    RpcBehaviorConfig config = (RpcBehaviorConfig) new RpcBehaviorLoadBalancerProvider()
    verify(mockHelper).updateBalancingState(eq(ConnectivityState.READY),
import io.grpc.LoadBalancer.ResolvedAddresses;
        mockDelegateLb);
package io.grpc.testing.integration;
  private LoadBalancer mockDelegateLb;
  @Mock
 *
            })))

    PickSubchannelArgsImpl args = new PickSubchannelArgsImpl(TestMethodDescriptors.voidMethod(),
  public void parseInvalidConfig() {
  @Rule
    return config;

import static com.google.common.truth.Truth.assertThat;
    ResolvedAddresses resolvedAddresses = buildResolvedAddresses(buildConfig());
  @Test
