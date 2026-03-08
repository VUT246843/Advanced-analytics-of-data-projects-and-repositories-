                      .withDescription("Failed to get Google default credentials")
    private CallCredentials altsCallCredentials;

 * Unless required by applicable law or agreed to in writing, software
          /* targetServiceAccounts= */ ImmutableList.<String>of(),
 * You may obtain a copy of the License at
import io.grpc.CompositeChannelCredentials;
      return new GoogleDefaultProtocolNegotiatorFactory(
 * Credentials appropriate to contact Google services. This class sets up a secure channel using
    return newBuilder().build();
  public static Builder newBuilder() {
        sslContext = GrpcSslContexts.forClient().build();
   * Builder for {@link GoogleDefaultChannelCredentials} instances.
import io.grpc.netty.InternalNettyChannelCredentials;
import io.grpc.netty.InternalProtocolNegotiator;
  public static ChannelCredentials create() {
 * Copyright 2020 The gRPC Authors
 * you may not use this file except in compliance with the License.
      }
import io.grpc.CallCredentials;
   */
    }
    /** Constructs GoogleDefaultChannelCredentials with an ALTS-specific call credential. */
                      .withCause(e));
import io.grpc.auth.MoreCallCredentials;
              ? tlsCallCreds
      altsCallCredentials = callCreds;
   * Creates Google default credentials uses a secure channel with ALTS if applicable and uses TLS
      SslContext sslContext;
      try {
   * Returns a new instance of {@link Builder}.
          tlsCallCreds =
              new FailingCallCredentials(
    }
  }
      ChannelCredentials nettyCredentials =

/*
          sslContext);
  /**
    public Builder callCredentials(CallCredentials callCreds) {
 * See the License for the specific language governing permissions and
/**
 */
 *
              : new DualCallCredentials(tlsCallCreds, altsCallCredentials);

import com.google.auth.oauth2.GoogleCredentials;
    return new Builder();
   *
      return this;
 */
        throw new RuntimeException(e);
import io.grpc.netty.GrpcSslContexts;

      callCredentials = callCreds;
import javax.net.ssl.SSLException;
        } catch (IOException e) {
      }
   */
public final class GoogleDefaultChannelCredentials {
   * @since 1.43.0

    public ChannelCredentials build() {
        try {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private GoogleDefaultChannelCredentials() {}
 * ALTS if applicable and uses TLS as fallback.

import com.google.common.collect.ImmutableList;
    /** Constructs GoogleDefaultChannelCredentials with a given call credential. */
 * distributed under the License is distributed on an "AS IS" BASIS,
      return this;
      } catch (SSLException e) {
  /**
import io.grpc.alts.internal.AltsProtocolNegotiator.GoogleDefaultProtocolNegotiatorFactory;
    private Builder() {}
}
          SharedResourcePool.forResource(HandshakerServiceChannel.SHARED_HANDSHAKER_CHANNEL),
 * limitations under the License.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
   *

    private static InternalProtocolNegotiator.ClientFactory createClientFactory() {

import java.io.IOException;
package io.grpc.alts;
   * as fallback.
import io.grpc.internal.SharedResourcePool;
    }
        }
    }
          tlsCallCreds = MoreCallCredentials.from(GoogleCredentials.getApplicationDefault());
 *


 *     http://www.apache.org/licenses/LICENSE-2.0
          InternalNettyChannelCredentials.create(createClientFactory());
   */
      return CompositeChannelCredentials.create(nettyCredentials, callCreds);
import io.netty.handler.ssl.SslContext;
import io.grpc.ChannelCredentials;

    /** Builds a GoogleDefaultChannelCredentials instance. */
      CallCredentials callCreds =
  /**
   * @since 1.43.0
          altsCallCredentials == null
    public Builder altsCallCredentials(CallCredentials callCreds) {
  }
 *
                  Status.UNAUTHENTICATED
  public static final class Builder {
import io.grpc.Status;
      CallCredentials tlsCallCreds = callCredentials;
    private CallCredentials callCredentials;
      if (tlsCallCreds == null) {
