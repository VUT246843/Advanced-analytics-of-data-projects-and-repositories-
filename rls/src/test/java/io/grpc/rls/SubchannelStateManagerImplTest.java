  @Test
      SubchannelStateManager stateManager = new SubchannelStateManagerImpl();
        continue;
        .isEqualTo(ConnectivityState.TRANSIENT_FAILURE);




    assertThat(subchannelStateManager.getState("known"))
  @Test

  public void getAggregateState_multipleSubchannels() {
    for (ConnectivityState value : ConnectivityState.values()) {

  public void getAggregatedStatus_single() {
        .isEqualTo(ConnectivityState.READY);
 *

        .isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
 *


        .isEqualTo(ConnectivityState.TRANSIENT_FAILURE);

    assertThat(subchannelStateManager.getAggregatedState())
 *
    subchannelStateManager.updateState("known", ConnectivityState.SHUTDOWN);
    subchannelStateManager.updateState("channel1", ConnectivityState.TRANSIENT_FAILURE);

      stateManager.updateState("foo", value);
      }
        .isEqualTo(ConnectivityState.READY);

      if (value == ConnectivityState.SHUTDOWN) {
  public void getState_known() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
 * Unless required by applicable law or agreed to in writing, software
  }
    assertThat(subchannelStateManager.getState("known"))
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
import static com.google.common.truth.Truth.assertThat;

    assertThat(subchannelStateManager.getAggregatedState())
      assertThat(stateManager.getAggregatedState()).isEqualTo(value);
    assertThat(subchannelStateManager.getState("channel2"))
    subchannelStateManager.updateState("channel2", ConnectivityState.SHUTDOWN);
        .isEqualTo(ConnectivityState.IDLE);
}
    assertThat(subchannelStateManager.getState("unknown")).isNull();
 * limitations under the License.

    assertThat(subchannelStateManager.getState("channel1"))
@RunWith(JUnit4.class)
 * Copyright 2020 The gRPC Authors
 */


    subchannelStateManager.updateState("channel1", ConnectivityState.CONNECTING);
  }
    assertThat(subchannelStateManager.getState("known")).isNull();
    assertThat(subchannelStateManager.getAggregatedState())
  @Test
import io.grpc.ConnectivityState;
  private SubchannelStateManager subchannelStateManager = new SubchannelStateManagerImpl();
        .isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
    subchannelStateManager.updateState("known", ConnectivityState.TRANSIENT_FAILURE);
  }
    subchannelStateManager.updateState("channel1", ConnectivityState.READY);
    subchannelStateManager.updateState("known", ConnectivityState.TRANSIENT_FAILURE);
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
 * You may obtain a copy of the License at
    assertThat(subchannelStateManager.getAggregatedState())

    subchannelStateManager.updateState("channel2", ConnectivityState.READY);

 * See the License for the specific language governing permissions and
    assertThat(subchannelStateManager.getAggregatedState())
  public void getState_shutdown_unregistersSubchannel() {

import org.junit.Test;
  }
        .isEqualTo(ConnectivityState.READY);


package io.grpc.rls;
public class SubchannelStateManagerImplTest {

    }
  }
import org.junit.runners.JUnit4;

  public void getAggregatedStatus_none() {
  public void getState_unknown() {
        .isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
/*
  @Test
