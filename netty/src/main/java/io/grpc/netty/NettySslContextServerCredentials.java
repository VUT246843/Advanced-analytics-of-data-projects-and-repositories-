import io.netty.handler.ssl.SslContext;
   */
  public static ServerCredentials create(SslContext sslContext) {
    GrpcSslContexts.ensureAlpnAndH2Enabled(sslContext.applicationProtocolNegotiator());
import io.grpc.ExperimentalApi;
 * Unless required by applicable law or agreed to in writing, software
    Preconditions.checkArgument(sslContext.isServer(),

/*
  private NettySslContextServerCredentials() {}
   * Create a credential using Netty's SslContext as configuration. It must have been configured
 * distributed under the License is distributed on an "AS IS" BASIS,
/** A credential that performs TLS with Netty's SslContext as configuration. */
import com.google.common.base.Preconditions;
 *
@ExperimentalApi("There is no plan to make this API stable, given transport API instability")
  }
 */
    return NettyServerCredentials.create(ProtocolNegotiators.serverTlsFactory(sslContext));

import io.grpc.ServerCredentials;
package io.grpc.netty;
 *     http://www.apache.org/licenses/LICENSE-2.0
        "Client SSL context can not be used for server");
 * You may obtain a copy of the License at
}
 *
 *
   * with {@link GrpcSslContexts}, but options could have been overridden.
 * you may not use this file except in compliance with the License.
 * limitations under the License.
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2020 The gRPC Authors
public final class NettySslContextServerCredentials {
 * See the License for the specific language governing permissions and


