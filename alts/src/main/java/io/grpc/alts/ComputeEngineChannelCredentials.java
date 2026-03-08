  private ComputeEngineChannelCredentials() {}

    ChannelCredentials nettyCredentials =
      callCredentials = new FailingCallCredentials(
import io.netty.handler.ssl.SslContext;
import javax.net.ssl.SSLException;

import com.google.common.collect.ImmutableList;
        /* targetServiceAccounts= */ ImmutableList.<String>of(),
 * Copyright 2020 The gRPC Authors
}
    } else {
    } catch (SSLException e) {
import io.grpc.netty.GrpcSslContexts;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.netty.InternalProtocolNegotiator;
   * Creates credentials for Google Compute Engine. This class sets up a secure channel using ALTS
      throw new RuntimeException(e);
    }
      callCredentials = MoreCallCredentials.from(ComputeEngineCredentials.create());
 * Unless required by applicable law or agreed to in writing, software
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
 * class sets up a secure channel using ALTS if applicable and using TLS as fallback. It is a subset
        InternalNettyChannelCredentials.create(createClientFactory());
          Status.INTERNAL.withDescription(
    }
   */
import io.grpc.netty.InternalNettyChannelCredentials;
 *     http://www.apache.org/licenses/LICENSE-2.0
    try {
import com.google.auth.oauth2.ComputeEngineCredentials;
    return new GoogleDefaultProtocolNegotiatorFactory(
              "Compute Engine Credentials can only be used on Google Cloud Platform"));
 *
        SharedResourcePool.forResource(HandshakerServiceChannel.SHARED_HANDSHAKER_CHANNEL),
import io.grpc.auth.MoreCallCredentials;
    return CompositeChannelCredentials.create(nettyCredentials, callCredentials);
 * limitations under the License.
        sslContext);
import io.grpc.ChannelCredentials;
    if (InternalCheckGcpEnvironment.isOnGcp()) {

import io.grpc.CallCredentials;
import io.grpc.internal.SharedResourcePool;
 */
import io.grpc.alts.internal.AltsProtocolNegotiator.GoogleDefaultProtocolNegotiatorFactory;
public final class ComputeEngineChannelCredentials {
/**
  public static ChannelCredentials create() {
package io.grpc.alts;
      sslContext = GrpcSslContexts.forClient().build();
  private static InternalProtocolNegotiator.ClientFactory createClientFactory() {
/*
    CallCredentials callCredentials;
 *
 *

 * Credentials appropriate to contact Google services when running on Google Compute Engine. This
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
   * if applicable and using TLS as fallback.
  }
 * of the functionality provided by {@link GoogleDefaultChannelCredentials}.
    SslContext sslContext;
import io.grpc.CompositeChannelCredentials;
  /**
 * See the License for the specific language governing permissions and
import io.grpc.Status;
  }
 * you may not use this file except in compliance with the License.

