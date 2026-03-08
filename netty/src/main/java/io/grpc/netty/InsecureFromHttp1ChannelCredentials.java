
 *
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@ExperimentalApi("There is no plan to make this API stable, given transport API instability")
import io.grpc.ChannelCredentials;
  }
  private InsecureFromHttp1ChannelCredentials() {}
 * Copyright 2020 The gRPC Authors
    return NettyChannelCredentials.create(ProtocolNegotiators.plaintextUpgradeClientFactory());
 *
 * See the License for the specific language governing permissions and
/** An insecure credential that upgrades from HTTP/1 to HTTP/2. */
  public static ChannelCredentials create() {

 * Licensed under the Apache License, Version 2.0 (the "License");
  /** Creates an insecure credential that will upgrade from HTTP/1 to HTTP/2. */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.netty;
/*
 * You may obtain a copy of the License at
 */
 * limitations under the License.

}
import io.grpc.ExperimentalApi;
 *

public final class InsecureFromHttp1ChannelCredentials {
 * distributed under the License is distributed on an "AS IS" BASIS,
