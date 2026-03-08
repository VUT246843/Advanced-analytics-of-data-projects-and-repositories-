  @Override
      existing = stateMap.remove(name);
    }
/** Implementation of {@link SubchannelStateManager}. */

      stateMultiset.remove(existing);
 * See the License for the specific language governing permissions and

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 * limitations under the License.
  public ConnectivityState getState(String name) {
        .toString();
  }
package io.grpc.rls;
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final Multiset<ConnectivityState> stateMultiset = HashMultiset.create();
    }
import static com.google.common.base.Preconditions.checkNotNull;


import javax.annotation.Nullable;
    }

      }
/*
  @Override
  private ConnectivityState currentState;
  public ConnectivityState getAggregatedState() {
import com.google.common.collect.HashMultiset;
 * You may obtain a copy of the License at
    return currentState;
import com.google.common.collect.Multiset;
    } else if (stateMultiset.contains(ConnectivityState.TRANSIENT_FAILURE)) {
  public void updateState(String name, ConnectivityState newState) {
      currentState = ConnectivityState.READY;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
import io.grpc.ConnectivityState;
 */
  public String toString() {
  @Override

    } else {
      currentState = ConnectivityState.TRANSIENT_FAILURE;
    if (newState == ConnectivityState.SHUTDOWN) {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      currentState = ConnectivityState.IDLE;
    ConnectivityState existing;
    if (existing != null) {
 * Copyright 2020 The gRPC Authors
      // empty or shutdown
 * you may not use this file except in compliance with the License.
      stateMultiset.add(newState);

  @Nullable
    return MoreObjects.toStringHelper(this)
}
      if (currentState != ConnectivityState.TRANSIENT_FAILURE) {
  }
        .add("stateMap", stateMap)
    if (stateMultiset.contains(ConnectivityState.READY)) {
    checkNotNull(name, "name");
import java.util.HashMap;
      existing = stateMap.put(name, newState);
    return stateMap.get(checkNotNull(name, "name"));
    } else {
import com.google.common.base.MoreObjects;
    checkNotNull(newState, "newState");
        currentState = ConnectivityState.CONNECTING;
 *
 * Unless required by applicable law or agreed to in writing, software
      currentState = ConnectivityState.IDLE;
final class SubchannelStateManagerImpl implements SubchannelStateManager {
  private final HashMap<String, ConnectivityState> stateMap = new HashMap<>();
    } else if (stateMultiset.contains(ConnectivityState.CONNECTING)) {

    } else if (stateMultiset.contains(ConnectivityState.IDLE)) {

  }
 *
