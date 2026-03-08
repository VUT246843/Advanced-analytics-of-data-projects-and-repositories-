 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    delegate().handleResolvedAddresses(resolvedAddresses);
 * Licensed under the Apache License, Version 2.0 (the "License");

 * limitations under the License.
  public void handleResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    return delegate().canHandleEmptyAddressListFromNameResolution();
  public boolean canHandleEmptyAddressListFromNameResolution() {
package io.grpc.util;
 */
  protected abstract LoadBalancer delegate();
import io.grpc.ExperimentalApi;
  }
import io.grpc.Status;

import com.google.common.base.MoreObjects;
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
 * You may obtain a copy of the License at
  }
}
    delegate().requestConnection();
 * Copyright 2018 The gRPC Authors
 * you may not use this file except in compliance with the License.
public abstract class ForwardingLoadBalancer extends LoadBalancer {
 *
    delegate().handleSubchannelState(subchannel, stateInfo);
  }
  public void handleNameResolutionError(Status error) {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
  public void shutdown() {
 * See the License for the specific language governing permissions and

import io.grpc.LoadBalancer;

    delegate().handleNameResolutionError(error);
  @Deprecated
  @Override
  @Override
  public void handleSubchannelState(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Subchannel subchannel, ConnectivityStateInfo stateInfo) {
  }
  }
  public String toString() {
 *
  @Override
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  /**
 * Unless required by applicable law or agreed to in writing, software
/*
  @Override


  @Override
  public void requestConnection() {
 *

import io.grpc.ConnectivityStateInfo;
    delegate().shutdown();
  @Override

  }

   */
   * Returns the underlying balancer.

