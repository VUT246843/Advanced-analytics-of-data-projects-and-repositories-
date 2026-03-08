
   */
     */
     * underlying status remains same.
   * Otherwise, creates and returns a new {@code Subchannel} with the given {@code eag} and {@code
/*
    void onSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState);
     * Handles a state change on a Subchannel. The behavior is similar to {@link
@NotThreadSafe
   * Puts a {@link Subchannel} back to the pool.  From this point the Subchannel is owned by the
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ConnectivityStateInfo;
 *

  Subchannel takeOrCreateSubchannel(EquivalentAddressGroup eag, Attributes defaultAttributes);
 */
interface SubchannelPool {
  /**
   * Shuts down all subchannels in the pool immediately.
   */
     * <p>When a subchannel is reused, subchannel state change event will be triggered even if the
   */
}
 *


import javax.annotation.concurrent.NotThreadSafe;
/**
    /**
  /**
 *
     * io.grpc.LoadBalancer.SubchannelStateListener}.
   * pool, and the caller should stop referencing to this Subchannel.
  void registerListener(PooledSubchannelStateListener listener);
  void returnSubchannel(Subchannel subchannel, ConnectivityStateInfo lastKnownState);
import io.grpc.EquivalentAddressGroup;
 * distributed under the License is distributed on an "AS IS" BASIS,

 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
package io.grpc.grpclb;
 * See the License for the specific language governing permissions and
  /**
   */
  }
   * defaultAttributes}.
 * you may not use this file except in compliance with the License.

 * limitations under the License.
   * Takes a {@link Subchannel} from the pool for the given {@code eag} if there is one available.
   * Registers a listener to received Subchannel status updates.

  interface PooledSubchannelStateListener {
 *
 * Unless required by applicable law or agreed to in writing, software
  /**
import io.grpc.Attributes;

 * Copyright 2018 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Receives state changes for a pooled {@link Subchannel}.
import io.grpc.LoadBalancer.Subchannel;
     *
  void clear();
 * Manages life-cycle of Subchannels for {@link GrpclbState}.
   */
 */


 * <p>All methods are run from the ChannelExecutor that the helper uses.
  /**
