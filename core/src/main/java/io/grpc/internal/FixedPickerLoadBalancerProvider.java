 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Override
      this.helper = requireNonNull(helper, "helper");
final class FixedPickerLoadBalancerProvider extends LoadBalancerProvider {
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
      return acceptAddressesStatus;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
    public FixedPickerLoadBalancer(Helper helper) {

import static java.util.Objects.requireNonNull;

    return 5;
  public String getPolicyName() {
 * distributed under the License is distributed on an "AS IS" BASIS,
}
    return new FixedPickerLoadBalancer(helper);
  private final class FixedPickerLoadBalancer extends LoadBalancer {
  public boolean isAvailable() {
  }

    this.picker = requireNonNull(picker, "picker");

    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    private final Helper helper;
    @Override
 * You may obtain a copy of the License at
  public int getPriority() {
    }
    }

 * Copyright 2026 The gRPC Authors
      helper.updateBalancingState(state, picker);


import io.grpc.LoadBalancer;

  }
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
    return "fixed_picker_lb_internal";
 *
  private final Status acceptAddressesStatus;
  private final LoadBalancer.SubchannelPicker picker;
  @Override
import io.grpc.Status;
    @Override
    }
  }
  @Override
    public void handleNameResolutionError(Status error) {
 * limitations under the License.
  }

/** A LB provider whose LB always uses the same picker. */

  @Override
      ConnectivityState state, LoadBalancer.SubchannelPicker picker, Status acceptAddressesStatus) {
 */

      helper.updateBalancingState(state, picker);
    this.state = requireNonNull(state, "state");
    return true;

  public FixedPickerLoadBalancerProvider(

import io.grpc.ConnectivityState;
    this.acceptAddressesStatus = requireNonNull(acceptAddressesStatus, "acceptAddressesStatus");
import io.grpc.LoadBalancerProvider;
package io.grpc.internal;
  }
  }
  private final ConnectivityState state;
    public void shutdown() {}
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and

/*
  @Override
