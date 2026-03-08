 */
    String targetName = "foo";
 * distributed under the License is distributed on an "AS IS" BASIS,
        new AltsClientOptions.Builder()
 * You may obtain a copy of the License at
    assertThat(options.getTargetServiceAccounts())
            .build();
 * limitations under the License.
        .containsAtLeast(serviceAccount1, serviceAccount2);
                RpcProtocolVersions.Version.newBuilder().setMajor(2).setMinor(1).build())
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
    String serviceAccount1 = "bar1";
    AltsClientOptions options =
            .build();
import org.junit.runners.JUnit4;
 * Licensed under the Apache License, Version 2.0 (the "License");
/** Unit tests for {@link AltsClientOptions}. */
}

import org.junit.Test;
    RpcProtocolVersions rpcVersions =
package io.grpc.alts.internal;
            .setMaxRpcVersion(
    String serviceAccount2 = "bar2";
 *
import com.google.common.collect.ImmutableList;
  public void setAndGet() throws Exception {
 * See the License for the specific language governing permissions and
import static com.google.common.truth.Truth.assertThat;
        RpcProtocolVersions.newBuilder()

 *
 * Unless required by applicable law or agreed to in writing, software

/*
    assertThat(options.getTargetName()).isEqualTo(targetName);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
  }
            .setTargetName(targetName)
    assertThat(options.getRpcProtocolVersions()).isEqualTo(rpcVersions);

  @Test
                RpcProtocolVersions.Version.newBuilder().setMajor(2).setMinor(1).build())

    ImmutableList<String> serviceAccounts = ImmutableList.of(serviceAccount1, serviceAccount2);
import org.junit.runner.RunWith;

 * Copyright 2018 The gRPC Authors
public final class AltsClientOptionsTest {
@RunWith(JUnit4.class)
            .setMinRpcVersion(
            .setRpcProtocolVersions(rpcVersions)

            .setTargetServiceAccounts(serviceAccounts)
