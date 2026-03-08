    }
    public Builder addTargetServiceAccount(String targetServiceAccount) {
 * Provides secure and authenticated communication between two cloud VMs using ALTS.
    /**
              HandshakerServiceChannel.getHandshakerChannelForTesting(handshakerAddress));
      handshakerChannelPool =
    }
import io.netty.channel.ChannelHandlerAdapter;
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
  }
          ctx.fireExceptionCaught(status.asRuntimeException());
 * Unless required by applicable law or agreed to in writing, software
      return new FailingProtocolNegotiator(status);

import io.netty.channel.ChannelHandlerContext;
    @Override
    }

    private final Status status;
  }
    /**

    }
        if (enableUntrustedAlts) {
    private ObjectPool<Channel> handshakerChannelPool =
      return SCHEME;
      return this;
      return this;
              "Untrusted ALTS mode is enabled and we cannot guarantee the trustworthiness of the "
    }

 *
    }
    private final Status status;
          logger.log(
      if (!InternalCheckGcpEnvironment.isOnGcp()) {
    }
    InternalProtocolNegotiator.ClientFactory buildProtocolNegotiatorFactory() {
        } else {
          return new FailingProtocolNegotiatorFactory(status);
import io.netty.util.AsciiString;
    }
/*
    }
 * See the License for the specific language governing permissions and
      implements InternalProtocolNegotiator.ClientFactory {

    return newBuilder().build();
    }
  public static ChannelCredentials create() {
      // Instead of using the default shared channel to the handshaker service, create a separate
import java.util.logging.Level;
  public static Builder newBuilder() {
import io.grpc.ExperimentalApi;
  public static final class Builder {
          SharedResourcePool.forResource(
    @Override
import io.grpc.alts.internal.AltsProtocolNegotiator.ClientAltsProtocolNegotiatorFactory;

import io.grpc.ChannelCredentials;
      enableUntrustedAlts = true;

import io.grpc.netty.InternalProtocolNegotiator;
      }
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * distributed under the License is distributed on an "AS IS" BASIS,
    /** Sets a new handshaker service address for testing. */

    public int getDefaultPort() {
              "ALTS is only allowed to run on Google Cloud Platform");
import io.netty.channel.ChannelHandler;

    @Override
     * service account in the handshaker result. Otherwise, the handshake fails.
public final class AltsChannelCredentials {

  }
}
 */
    }
    @Override
        }
    public Builder enableUntrustedAltsForTesting() {

 *     http://www.apache.org/licenses/LICENSE-2.0

     */
  static final class FailingProtocolNegotiator implements ProtocolNegotiator {
          targetServiceAccountsBuilder.build(), handshakerChannelPool);
              Level.WARNING,
 * You may obtain a copy of the License at
    public Builder setHandshakerAddressForTesting(String handshakerAddress) {

     */
/**
 *

 * Copyright 2020 The gRPC Authors
      return 443;
     * Adds an expected target service accounts. One of the added service accounts should match peer
import io.grpc.Status;
      this.status = status;

    @Override
 * limitations under the License.
  private AltsChannelCredentials() {}
  private static final Logger logger = Logger.getLogger(AltsChannelCredentials.class.getName());
    return new Builder();
import java.util.logging.Logger;

    public AsciiString scheme() {
 */

    public FailingProtocolNegotiator(Status status) {
     * ALTS is running on Google Cloud Platform.
 *
import io.grpc.netty.InternalNettyChannelCredentials;

  }
      return InternalNettyChannelCredentials.create(buildProtocolNegotiatorFactory());
    private boolean enableUntrustedAlts;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4151")
      // resource to the test address.
    public ProtocolNegotiator newNegotiator() {
        SharedResourcePool.forResource(HandshakerServiceChannel.SHARED_HANDSHAKER_CHANNEL);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4151")
      targetServiceAccountsBuilder.add(targetServiceAccount);
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
        @Override public void handlerAdded(ChannelHandlerContext ctx) {
  private static final class FailingProtocolNegotiatorFactory

      this.status = status;

import io.grpc.internal.SharedResourcePool;
    private final ImmutableList.Builder<String> targetServiceAccountsBuilder =
                  + "ALTS handshaker service");
      return new ChannelHandlerAdapter() {
import io.grpc.netty.GrpcHttp2ConnectionHandler;
      };
import io.grpc.internal.ObjectPool;

        ImmutableList.builder();
    public FailingProtocolNegotiatorFactory(Status status) {
package io.grpc.alts;
      return new ClientAltsProtocolNegotiatorFactory(
  private static final AsciiString SCHEME = AsciiString.of("https");
  }
     * Enables untrusted ALTS for testing. If this function is called, we will not check whether
    public ChannelCredentials build() {
 * Licensed under the Apache License, Version 2.0 (the "License");
          Status status = Status.INTERNAL.withDescription(
        }
    public void close() {}

import io.grpc.Channel;
import com.google.common.collect.ImmutableList;
      return this;
