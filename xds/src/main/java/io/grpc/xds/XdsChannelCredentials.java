 * Unless required by applicable law or agreed to in writing, software
import io.grpc.netty.InternalNettyChannelCredentials;
   * @param fallback Credentials to fall back to.

import io.grpc.ChannelCredentials;
   * Creates credentials to be configured by xDS, falling back to other credentials if no
   * TLS configuration is provided by xDS.
 * Copyright 2020 The gRPC Authors
  private XdsChannelCredentials() {} // prevent instantiation
 *

 *
 */
  public static ChannelCredentials create(ChannelCredentials fallback) {
}
/*
import io.grpc.netty.InternalProtocolNegotiator;
 * See the License for the specific language governing permissions and
import static com.google.common.base.Preconditions.checkNotNull;
  }
  /**
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/7514")
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
public class XdsChannelCredentials {
   * @throws IllegalArgumentException if fallback is unable to be used
        SecurityProtocolNegotiators.clientProtocolNegotiatorFactory(fallbackNegotiator));
package io.grpc.xds;
   *

 * you may not use this file except in compliance with the License.
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return InternalNettyChannelCredentials.create(
 * distributed under the License is distributed on an "AS IS" BASIS,

import io.grpc.xds.internal.security.SecurityProtocolNegotiators;
   *
        InternalNettyChannelCredentials.toNegotiator(checkNotNull(fallback, "fallback"));
    InternalProtocolNegotiator.ClientFactory fallbackNegotiator =

 * You may obtain a copy of the License at
import io.grpc.ExperimentalApi;
