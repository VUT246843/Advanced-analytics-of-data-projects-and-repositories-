import io.grpc.channelz.v1.ChannelzGrpc;
 * limitations under the License.
 *
import com.google.common.collect.Iterables;
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runners.JUnit4;
  }
 */
    assertThat(channelz.getServiceDescriptor().getName()).isEqualTo(ChannelzGrpc.SERVICE_NAME);
    ServerServiceDefinition channelz =
@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and
  @Test
 *
        Iterables.getOnlyElement(AdminInterface.getStandardServices());
 * Unless required by applicable law or agreed to in writing, software
}

package io.grpc.services;
import io.grpc.ServerServiceDefinition;
 * You may obtain a copy of the License at
import static com.google.common.truth.Truth.assertThat;
 * distributed under the License is distributed on an "AS IS" BASIS,
/*


import org.junit.runner.RunWith;
import org.junit.Test;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public class AdminInterfaceChannelzTest {
 * Copyright 2021 The gRPC Authors
 * you may not use this file except in compliance with the License.

  public void autoChannelz() {

