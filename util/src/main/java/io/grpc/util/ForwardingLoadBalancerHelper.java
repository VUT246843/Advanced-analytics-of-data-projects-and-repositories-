  public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(String target) {
import io.grpc.ChannelLogger;
 * See the License for the specific language governing permissions and
    delegate().updateOobChannelAddresses(channel, eag);

  @Override
  public String getAuthority() {
  }
  }
 * you may not use this file except in compliance with the License.
  public void updateOobChannelAddresses(ManagedChannel channel, EquivalentAddressGroup eag) {
  public NameResolverRegistry getNameResolverRegistry() {
      String target, ChannelCredentials creds) {

  @Override
      ConnectivityState newState, SubchannelPicker newPicker) {
  }
  @Override

  }
  public ChannelLogger getChannelLogger() {
import java.util.List;
    return delegate().getMetricRecorder();
import io.grpc.NameResolverRegistry;
  public ChannelCredentials getChannelCredentials() {

import io.grpc.ManagedChannel;
import io.grpc.ConnectivityState;
  @Deprecated
import io.grpc.LoadBalancer.Subchannel;
  @Override
import io.grpc.MetricRecorder;
import io.grpc.EquivalentAddressGroup;
import io.grpc.ChannelCredentials;
  public String toString() {
  @Override
    delegate().refreshNameResolution();
  }

  @Override
import io.grpc.LoadBalancer;
    delegate().updateOobChannelAddresses(channel, eag);

  }
 * Copyright 2018 The gRPC Authors
 * limitations under the License.

  @Override
import com.google.common.base.MoreObjects;
import io.grpc.LoadBalancer.SubchannelPicker;
 * distributed under the License is distributed on an "AS IS" BASIS,
    return delegate().getSynchronizationContext();
    return delegate().getUnsafeChannelCredentials();
  public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(
    return delegate().createResolvingOobChannelBuilder(target, creds);

 * You may obtain a copy of the License at
  public MetricRecorder getMetricRecorder() {
  /**


    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  }
  }
  @Override
    return delegate().getChannelCredentials();
    return delegate().getNameResolverRegistry();
  public  ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
  }
  @Override


    return delegate().getAuthority();
  public void updateOobChannelAddresses(ManagedChannel channel, List<EquivalentAddressGroup> eag) {
/*
  public NameResolver.Args getNameResolverArgs() {
  }
  @Override
    return delegate().createOobChannel(eag, authority);


  public String getChannelTarget() {
  }
  public void updateBalancingState(
    return delegate().createSubchannel(args);
  @Override

    return delegate().getChannelLogger();
    return delegate().getScheduledExecutorService();

   * Returns the underlying helper.

  public  ManagedChannel createOobChannel(List<EquivalentAddressGroup> eag, String authority) {

    delegate().updateBalancingState(newState, newPicker);
  protected abstract LoadBalancer.Helper delegate();
    return delegate().getChannelTarget();
  public void refreshNameResolution() {
public abstract class ForwardingLoadBalancerHelper extends LoadBalancer.Helper {
import io.grpc.ExperimentalApi;
 *
  }
  }
    return delegate().getNameResolverArgs();
  public ManagedChannel createResolvingOobChannel(String target) {
 *     http://www.apache.org/licenses/LICENSE-2.0
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
  }
    return delegate().createResolvingOobChannel(target);
  @Deprecated
   */
  }
  @Override
  public ChannelCredentials getUnsafeChannelCredentials() {
import io.grpc.ManagedChannelBuilder;
  }

import io.grpc.NameResolver;
  @Override
  @Override
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

    delegate().ignoreRefreshNameResolutionCheck();
  @Override
}
  }
import io.grpc.LoadBalancer.CreateSubchannelArgs;
  @Override
  public SynchronizationContext getSynchronizationContext() {
    return delegate().createOobChannel(eag, authority);

  public ScheduledExecutorService getScheduledExecutorService() {
  }
    return delegate().createResolvingOobChannelBuilder(target);

  public Subchannel createSubchannel(CreateSubchannelArgs args) {
 *
  @Override

  @Override
  public void ignoreRefreshNameResolutionCheck() {
  @Override

import java.util.concurrent.ScheduledExecutorService;
package io.grpc.util;
  }
  }
  @Override

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.SynchronizationContext;
 *
  @Override
  @Override
 * Unless required by applicable law or agreed to in writing, software
  }
 */
