import io.grpc.netty.InternalNettyServerCredentials;
        SecurityProtocolNegotiators.serverProtocolNegotiatorFactory(fallbackNegotiator));
  public static ServerCredentials create(ServerCredentials fallback) {
 * Unless required by applicable law or agreed to in writing, software
  private XdsServerCredentials() {} // prevent instantiation
 *
 * limitations under the License.

}
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
import io.grpc.netty.InternalProtocolNegotiator;
 *
   * @param fallback Credentials to fall back to.
 * See the License for the specific language governing permissions and
import io.grpc.ExperimentalApi;

  /**
import io.grpc.ServerCredentials;
 * Copyright 2020 The gRPC Authors
import static com.google.common.base.Preconditions.checkNotNull;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
        InternalNettyServerCredentials.toNegotiator(checkNotNull(fallback, "fallback"));
public class XdsServerCredentials {

    return InternalNettyServerCredentials.create(
/*
   *

 * distributed under the License is distributed on an "AS IS" BASIS,
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/7514")
 *
package io.grpc.xds;
   */
   *
   * @throws IllegalArgumentException if fallback is unable to be used
    InternalProtocolNegotiator.ServerFactory fallbackNegotiator =
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.xds.internal.security.SecurityProtocolNegotiators;
   * Creates credentials to be configured by xDS, falling back to other credentials if no
 * you may not use this file except in compliance with the License.
   * TLS configuration is provided by xDS.
 * You may obtain a copy of the License at
