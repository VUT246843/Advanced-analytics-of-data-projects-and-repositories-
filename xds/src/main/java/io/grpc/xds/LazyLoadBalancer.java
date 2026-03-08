 * you may not use this file except in compliance with the License.
    @Override
  @Override
 * Unless required by applicable law or agreed to in writing, software
    return delegate.acceptResolvedAddresses(resolvedAddresses);
    public void handleNameResolutionError(Status error) {}
      }
}
    public void shutdown() {}
      activate().requestConnection();
  public static final class Factory extends LoadBalancer.Factory {

      this.delegate = Preconditions.checkNotNull(delegate, "delegate");
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    private final LoadBalancer.Factory delegateFactory;
import io.grpc.Status;
    }
      updatedBalancingState = true;

    @Override
    }

      initializeBalancingState();

        helper.getSynchronizationContext().execute(LazyDelegate.this::activate);

    }
    private Status error;
      if (delegate != this) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    private LoadBalancer activate() {



      if (addresses != null) {
        return PickResult.withNoResult();
    @Override
      }
  public LazyLoadBalancer(Helper helper, LoadBalancer.Factory delegateFactory) {
/**

    @Override
      @Override
        return delegate;
      this.error = error;
    }
    return delegate;
  }
    @Override
    private final LoadBalancer.Factory delegate;
      return new LazyLoadBalancer(helper, delegate);
        delegate.handleNameResolutionError(error);
  }
    }
import io.grpc.ConnectivityState;
      public PickResult pickSubchannel(PickSubchannelArgs args) {
      }
      delegate = new NoopLoadBalancer();
  }
    public LazyDelegate(Helper helper, LoadBalancer.Factory delegateFactory) {
  }
    private ResolvedAddresses addresses;

 *
    }
      // Preserve addresses, because even old addresses may be used by the real policy
      return delegate;
    }
      return Status.OK;
import io.grpc.LoadBalancer;
    private boolean updatedBalancingState;
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
    public Factory(LoadBalancer.Factory delegate) {
  protected LoadBalancer delegate() {

        // activate() is a no-op after shutdown()
package io.grpc.xds;
 *     http://www.apache.org/licenses/LICENSE-2.0
  private LoadBalancer delegate;
      delegate = delegateFactory.newLoadBalancer(helper);
      helper.updateBalancingState(ConnectivityState.IDLE, new LazyPicker());
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * A load balancer that starts in IDLE instead of CONNECTING. Once it starts connecting, it
  }
  }
  private final class LazyDelegate extends LoadBalancer {
 * Copyright 2024 The gRPC Authors
      this.error = null;

    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
import io.grpc.util.ForwardingLoadBalancer;
    @Override
    public void handleNameResolutionError(Status error) {
    public void requestConnection() {
    private final Helper helper;


 * instantiates its delegate.
 * You may obtain a copy of the License at
      this.addresses = resolvedAddresses;
    @Override
      }
      this.delegateFactory = Preconditions.checkNotNull(delegateFactory, "delegateFactory");
    }
    }
    @Override public LoadBalancer newLoadBalancer(Helper helper) {
      this.helper = Preconditions.checkNotNull(helper, "helper");


        delegate.acceptResolvedAddresses(addresses);
    private void initializeBalancingState() {
    this.delegate = new LazyDelegate(helper, delegateFactory);

final class LazyLoadBalancer extends ForwardingLoadBalancer {
 */
      if (updatedBalancingState) {
 */
 *
    }
 * See the License for the specific language governing permissions and
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      if (error != null) {
  private static final class NoopLoadBalancer extends LoadBalancer {
 * limitations under the License.
    public void shutdown() {
/*
      }
    private final class LazyPicker extends SubchannelPicker {
import com.google.common.base.Preconditions;

      initializeBalancingState();


    }
      return Status.OK;
        return;
