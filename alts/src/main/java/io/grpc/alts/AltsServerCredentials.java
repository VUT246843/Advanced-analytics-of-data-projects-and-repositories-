    }
  }
    /**
 * You may obtain a copy of the License at
  }
    InternalProtocolNegotiator.ProtocolNegotiator buildProtocolNegotiator() {
  public static ServerCredentials create() {
 *
 *
 */
     * Enables untrusted ALTS for testing. If this function is called, we will not check whether
import io.grpc.ServerCredentials;
  public static Builder newBuilder() {
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Channel;
    public ServerCredentials build() {
/**
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4151")
          Status status = Status.INTERNAL.withDescription(
 * See the License for the specific language governing permissions and
    }
     * ALTS is running on Google Cloud Platform.
        }
              Level.WARNING,
import io.grpc.ExperimentalApi;

 * distributed under the License is distributed on an "AS IS" BASIS,
    return new Builder();
 *
  private AltsServerCredentials() {}
 * Copyright 2018 The gRPC Authors
/*
    return newBuilder().build();

      }
 * Unless required by applicable law or agreed to in writing, software
          SharedResourcePool.forResource(
public final class AltsServerCredentials {
    /** Sets a new handshaker service address for testing. */
 * a production server on Google Cloud Platform.
      return AltsProtocolNegotiator.serverAltsProtocolNegotiator(handshakerChannelPool);
    public Builder setHandshakerAddressForTesting(String handshakerAddress) {
        SharedResourcePool.forResource(HandshakerServiceChannel.SHARED_HANDSHAKER_CHANNEL);
  public static final class Builder {

    private boolean enableUntrustedAlts;
import io.grpc.Status;
      return this;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.internal.SharedResourcePool;
  }
import java.util.logging.Level;

      handshakerChannelPool =
import io.grpc.alts.internal.AltsProtocolNegotiator;
}
      return this;
    }
      if (!InternalCheckGcpEnvironment.isOnGcp()) {
          return new AltsChannelCredentials.FailingProtocolNegotiator(status);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4151")
              HandshakerServiceChannel.getHandshakerChannelForTesting(handshakerAddress));
      enableUntrustedAlts = true;
                  + "ALTS handshaker service");
import java.util.logging.Logger;
package io.grpc.alts;
    }
import io.grpc.netty.InternalNettyServerCredentials;

  private static final Logger logger = Logger.getLogger(AltsServerCredentials.class.getName());
              "Untrusted ALTS mode is enabled and we cannot guarantee the trustworthiness of the "
      // resource to the test address.
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
      return InternalNettyServerCredentials.create(buildProtocolNegotiator());

 * limitations under the License.


              "ALTS is only allowed to run on Google Cloud Platform");

    public Builder enableUntrustedAltsForTesting() {

import io.grpc.netty.InternalProtocolNegotiator;
import io.grpc.internal.ObjectPool;
      // Instead of using the default shared channel to the handshaker service, create a separate
        if (enableUntrustedAlts) {
        } else {
    private ObjectPool<Channel> handshakerChannelPool =
 * you may not use this file except in compliance with the License.
          logger.log(
 * gRPC secure server builder used for ALTS. This class adds on the necessary ALTS support to create

     */
