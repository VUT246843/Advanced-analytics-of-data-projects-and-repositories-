interface SubchannelStateManager {

 * You may obtain a copy of the License at
 *
  ConnectivityState getAggregatedState();
import javax.annotation.Nullable;
  @VisibleForTesting
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 * you may not use this file except in compliance with the License.
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
 */
  void updateState(String name, ConnectivityState newState);
   * unregisters the subchannel.


  @Nullable
   * Returns current subchannel state for given subchannel name if exists, otherwise returns
 *     http://www.apache.org/licenses/LICENSE-2.0
}
import com.google.common.annotations.VisibleForTesting;
 * See the License for the specific language governing permissions and
   */
  /**
 *
   * {@code null}.
 */
package io.grpc.rls;
   * Registers and updates state for given subchannel. {@link ConnectivityState#SHUTDOWN}
 * Copyright 2020 The gRPC Authors

  /**
  ConnectivityState getState(String name);
/*


 *
  /** Returns representative subchannel status from all registered subchannels. */
import io.grpc.ConnectivityState;
 * SubchannelStateManager manages {@link ConnectivityState} of child subchannels.
