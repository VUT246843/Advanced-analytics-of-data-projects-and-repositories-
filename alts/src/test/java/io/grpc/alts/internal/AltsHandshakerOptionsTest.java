package io.grpc.alts.internal;
/*
import org.junit.runners.JUnit4;
}
 *
            .setMinRpcVersion(
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and

 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
  @Test

 */
@RunWith(JUnit4.class)

 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
/** Unit tests for {@link AltsHandshakerOptions}. */

  public void setAndGet() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
public final class AltsHandshakerOptionsTest {
    AltsHandshakerOptions options = new AltsHandshakerOptions(rpcVersions);
                RpcProtocolVersions.Version.newBuilder().setMajor(2).setMinor(1).build())
 * Copyright 2018 The gRPC Authors
 *
 *
            .setMaxRpcVersion(
    RpcProtocolVersions rpcVersions =
import static com.google.common.truth.Truth.assertThat;
import org.junit.Test;
  }
        RpcProtocolVersions.newBuilder()
                RpcProtocolVersions.Version.newBuilder().setMajor(2).setMinor(1).build())
 * Licensed under the Apache License, Version 2.0 (the "License");


    assertThat(options.getRpcProtocolVersions()).isEqualTo(rpcVersions);
            .build();
