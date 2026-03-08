
  }
  public void shutdown() {
  public void start(SubchannelStateListener listener) {
  public ChannelLogger getChannelLogger() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    delegate().shutdown();
    return delegate().getAllAddresses();
import io.grpc.ExperimentalApi;
}
import com.google.common.base.MoreObjects;
 * Unless required by applicable law or agreed to in writing, software
  @Override
 *
  public List<EquivalentAddressGroup> getAllAddresses() {
  @Override
   * Returns the underlying Subchannel.
  public Channel asChannel() {
  @Override
 */

 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  }

  public Object getInternalSubchannel() {
 * Licensed under the Apache License, Version 2.0 (the "License");



  @Override
  protected abstract Subchannel delegate();
 *
  @Override
  public void requestConnection() {
  @Override
 * you may not use this file except in compliance with the License.
import io.grpc.Channel;
  public Attributes getAttributes() {

 * distributed under the License is distributed on an "AS IS" BASIS,
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
import io.grpc.LoadBalancer.Subchannel;
import io.grpc.EquivalentAddressGroup;
  }
import io.grpc.Attributes;
  /**
    delegate().updateAddresses(addrs);

  public String toString() {
  @Override
 * limitations under the License.
  }
    return delegate().asChannel();
import java.util.List;
  }
  @Override
  }

  }
    delegate().requestConnection();
   */
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  public void updateAddresses(List<EquivalentAddressGroup> addrs) {
 * Copyright 2019 The gRPC Authors

    return delegate().getConnectedAddressAttributes();
  }

public abstract class ForwardingSubchannel extends LoadBalancer.Subchannel {
import io.grpc.LoadBalancer.SubchannelStateListener;
package io.grpc.util;
 * You may obtain a copy of the License at
/*
    return delegate().getAttributes();
    delegate().start(listener);

import io.grpc.LoadBalancer;
 * See the License for the specific language governing permissions and

  }
  @Override
  @Override
  public Attributes getConnectedAddressAttributes() {
    return delegate().getChannelLogger();

  @Override
    return delegate().getInternalSubchannel();
  }
import io.grpc.ChannelLogger;
  }

