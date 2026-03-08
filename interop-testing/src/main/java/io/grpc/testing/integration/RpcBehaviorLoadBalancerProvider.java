      return delegateLb;
   * assures that the rpc-behavior metadata header gets added to all calls.
    @Override
import io.grpc.LoadBalancer.Helper;

 * You may obtain a copy of the License at
  /**

import io.grpc.NameResolver.ConfigOrError;
  static class RpcBehaviorPicker extends SubchannelPicker {
      return delegateHelper;
    void setRpcBehavior(String rpcBehavior) {
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawLoadBalancingPolicyConfig) {
  }

      this.delegateLb = delegateLb;
      return delegatePicker.pickSubchannel(args);
  public boolean isAvailable() {
  @Override
      delegateLb.handleResolvedAddresses(resolvedAddresses);
 * you may not use this file except in compliance with the License.
import io.grpc.internal.JsonUtil;
    @Override

 * https://github.com/grpc/grpc/blob/master/doc/xds-test-descriptions.md#server
import io.grpc.LoadBalancer;
   */

}
    RpcBehaviorLoadBalancer(RpcBehaviorHelper helper, LoadBalancer delegateLb) {
public class RpcBehaviorLoadBalancerProvider extends LoadBalancerProvider {
 * <p>For more details on what behaviors can be specified, please see:
    return 5;


import javax.annotation.Nonnull;
  static class RpcBehaviorHelper extends ForwardingLoadBalancerHelper {
  }
          ((RpcBehaviorConfig) resolvedAddresses.getLoadBalancingPolicyConfig()).rpcBehavior);
    protected Helper delegate() {
    }

    @Override
    private static final String RPC_BEHAVIOR_HEADER_KEY = "rpc-behavior";
import io.grpc.LoadBalancer.SubchannelPicker;
 * <p>Initial use case is to prove that a custom load balancer can be configured by the control

  public String getPolicyName() {
  public LoadBalancer newLoadBalancer(Helper helper) {
      helper.setRpcBehavior(
    }

   * Includes the rpc-behavior metadata entry on each subchannel pick.
    private final SubchannelPicker delegatePicker;
import io.grpc.LoadBalancerRegistry;
 * configured by observing a specific RPC behavior by the server(s).
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Metadata;

import io.grpc.Status;
    }
  @Override
      this.helper = helper;

 *
   */
    if (rpcBehavior == null) {
   */
    }


import io.grpc.util.ForwardingLoadBalancer;
  static class RpcBehaviorLoadBalancer extends ForwardingLoadBalancer {
  }
 */
    public PickResult pickSubchannel(PickSubchannelArgs args) {
      this.rpcBehavior = rpcBehavior;

  static class RpcBehaviorConfig {
/*
import io.grpc.LoadBalancer.PickSubchannelArgs;
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.ConnectivityState;
    return ConfigOrError.fromConfig(new RpcBehaviorConfig(rpcBehavior));
 *
    RpcBehaviorHelper rpcBehaviorHelper = new RpcBehaviorHelper(helper);
      this.delegateHelper = delegateHelper;
    private final Helper delegateHelper;
      return delegateLb.acceptResolvedAddresses(resolvedAddresses);
  }

      return ConfigOrError.fromError(
  }
import io.grpc.util.ForwardingLoadBalancerHelper;
   * RpcBehaviorPicker} that injects the rpc-behavior metadata entry.
 * Copyright 2022 The gRPC Authors
  /**
          Status.UNAVAILABLE.withDescription("no 'rpcBehavior' defined"));
package io.grpc.testing.integration;
    public void handleResolvedAddresses(ResolvedAddresses resolvedAddresses) {
 * "rpc-behavior" metadata entry that is sent to the server. This will cause the test server to
      this.rpcBehavior = rpcBehavior;
      this.rpcBehavior = rpcBehavior;
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {

    }
 *
    return new RpcBehaviorLoadBalancer(rpcBehaviorHelper,
          .put(Metadata.Key.of(RPC_BEHAVIOR_HEADER_KEY, Metadata.ASCII_STRING_MARSHALLER),
    }
    @Override

 * looks for an "rpc_behavior" field in its configuration and includes the value in the
    @Override
  }
      helper.setRpcBehavior(
 * Licensed under the Apache License, Version 2.0 (the "License");
/**

    }
  @Override
    RpcBehaviorHelper(Helper delegateHelper) {
 * plane via xDS. An interop test will configure this LB and then verify it has been correctly
  }
      this.delegatePicker = delegatePicker;
import io.grpc.LoadBalancer.PickResult;
    @Override
   * Wraps the picker that is provided when the balancing change updates with the {@link
    final String rpcBehavior;
 *
 * limitations under the License.
    private String rpcBehavior;
      args.getHeaders()
        @Nonnull SubchannelPicker newPicker) {
    public void updateBalancingState(@Nonnull ConnectivityState newState,
          ((RpcBehaviorConfig) resolvedAddresses.getLoadBalancingPolicyConfig()).rpcBehavior);

            .newLoadBalancer(rpcBehaviorHelper));
    String rpcBehavior = JsonUtil.getString(rawLoadBalancingPolicyConfig, "rpcBehavior");
    return true;
 * io.grpc.util.RoundRobinLoadBalancer.
 *     http://www.apache.org/licenses/LICENSE-2.0

    }
    private final LoadBalancer delegateLb;
    }
    return "test.RpcBehaviorLoadBalancer";
    RpcBehaviorConfig(String rpcBehavior) {
  @Override
  public int getPriority() {


  }
 *
      delegateHelper.updateBalancingState(newState, new RpcBehaviorPicker(newPicker, rpcBehavior));
 * Provides a xDS interop test {@link LoadBalancer} designed to work with {@link XdsTestServer}. It
 */
    }
 * behave in a predefined way. Endpoint picking logic is delegated to the
    }



  }
    private final RpcBehaviorHelper helper;
    RpcBehaviorPicker(SubchannelPicker delegatePicker, String rpcBehavior) {
        LoadBalancerRegistry.getDefaultRegistry().getProvider("round_robin")
  /**

import io.grpc.LoadBalancerProvider;
              rpcBehavior);
 * See the License for the specific language governing permissions and
    protected LoadBalancer delegate() {
    }
 * Unless required by applicable law or agreed to in writing, software
    private final String rpcBehavior;

import java.util.Map;
   * Delegates all calls to another LB and wraps the given helper in {@link RpcBehaviorHelper} that
