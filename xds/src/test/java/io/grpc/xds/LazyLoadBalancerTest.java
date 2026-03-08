 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      throw new UnsupportedOperationException();
    @Override
import io.grpc.Metadata;
    SubchannelPicker picker;
import io.grpc.testing.TestMethodDescriptors;
import java.util.Arrays;
    LazyLoadBalancer lb = new LazyLoadBalancer(helper, new LoadBalancer.Factory() {
}

    }
/** Unit test for {@link io.grpc.xds.LazyLoadBalancer}. */
/*
 * limitations under the License.
 * Copyright 2025 The gRPC Authors
import io.grpc.ManagedChannel;
    @Override
    lb.shutdown();
 * Unless required by applicable law or agreed to in writing, software
    @Override
import io.grpc.LoadBalancer.SubchannelPicker;
      });

    picker.pickSubchannel(args);

      this.picker = newPicker;

  public void pickerIsNoopAfterEarlyShutdown() {
    }
@RunWith(JUnit4.class)
      @Override
      CallOptions.DEFAULT,
  class FakeHelper extends LoadBalancer.Helper {
        .build());
import io.grpc.LoadBalancer.ResolvedAddresses;
      }
import io.grpc.LoadBalancer;

 *     http://www.apache.org/licenses/LICENSE-2.0
    public String getAuthority() {
      return "localhost";
    ConnectivityState state;
package io.grpc.xds;
    @Override
public final class LazyLoadBalancerTest {
import org.junit.runners.JUnit4;
import org.junit.Test;
      new Metadata(),
    public SynchronizationContext getSynchronizationContext() {

  private LoadBalancer.PickSubchannelArgs args = new PickSubchannelArgsImpl(
    }
  }
  private FakeHelper helper = new FakeHelper();
    }
import io.grpc.ConnectivityState;
import static com.google.common.truth.Truth.assertThat;
import io.grpc.CallOptions;
      TestMethodDescriptors.voidMethod(),

      return syncContext;
        .setAddresses(Arrays.asList())
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
    SubchannelPicker picker = helper.picker;
 *
import io.grpc.internal.PickSubchannelArgsImpl;
    assertThat(picker).isNotNull();
 * You may obtain a copy of the License at

import org.junit.runner.RunWith;
        throw new AssertionError("unexpected");
    });
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
 * you may not use this file except in compliance with the License.

  @Test
 *

 */
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
import io.grpc.EquivalentAddressGroup;

      new LoadBalancer.PickDetailsConsumer() {});
  private SynchronizationContext syncContext =
    lb.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
      public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
import io.grpc.SynchronizationContext;
        throw new AssertionError(e);
      new SynchronizationContext((t, e) -> {
      this.state = newState;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
