 *     http://www.apache.org/licenses/LICENSE-2.0
public final class NettySslContextChannelCredentials {
/*
  /**
@ExperimentalApi("There is no plan to make this API stable, given transport API instability")
  public static ChannelCredentials create(SslContext sslContext) {
    return NettyChannelCredentials.create(ProtocolNegotiators.tlsClientFactory(sslContext, null));
 */
 * Copyright 2020 The gRPC Authors
package io.grpc.netty;
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ExperimentalApi;
import com.google.common.base.Preconditions;
    Preconditions.checkArgument(sslContext.isClient(),
/** A credential that performs TLS with Netty's SslContext as configuration. */
import io.grpc.ChannelCredentials;
import io.netty.handler.ssl.SslContext;
 *
 * Unless required by applicable law or agreed to in writing, software


 * limitations under the License.
        "Server SSL context can not be used for client channel");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
  private NettySslContextChannelCredentials() {}
  }

    GrpcSslContexts.ensureAlpnAndH2Enabled(sslContext.applicationProtocolNegotiator());
   */
   * Create a credential using Netty's SslContext as configuration. It must have been configured
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
}
 *
   * with {@link GrpcSslContexts}, but options could have been overridden.
 * See the License for the specific language governing permissions and

