/*
 */

      ServerCredentials serverCredentials) {
  /** Creates a {@link ServerCredentials} that will use the provided {@code negotiator}. */
 */
 *
package io.grpc.netty;
   * @throws IllegalArgumentException if unable to convert
  public static ServerCredentials create(InternalProtocolNegotiator.ServerFactory negotiator) {
    final class ServerFactory implements InternalProtocolNegotiator.ServerFactory {
   * this method when possible.
    return NettyServerCredentials.create(negotiator);
import io.grpc.internal.ObjectPool;
 * limitations under the License.

      @Override
    }

   * {@link #create(io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator)} is preferred over
  }
   */
public final class InternalNettyServerCredentials {
  /**

import io.grpc.Internal;
 * Copyright 2020 The gRPC Authors


 *
 * You may obtain a copy of the License at
          ObjectPool<? extends Executor> offloadExecutorPool) {
 *     http://www.apache.org/licenses/LICENSE-2.0
      public InternalProtocolNegotiator.ProtocolNegotiator newNegotiator(
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.Executor;
  }
   * Creates a {@link ServerCredentials} that will use the provided {@code negotiator}. Use of
   * Converts a {@link ServerCredentials} to a negotiator, in similar fashion as for a new server.
    return new ServerFactory();
   *

            result.negotiator.newNegotiator(offloadExecutorPool));
      throw new IllegalArgumentException(result.error);
  public static ServerCredentials create(InternalProtocolNegotiator.ProtocolNegotiator negotiator) {
 *
    }
  /**
        ProtocolNegotiators.from(serverCredentials);
        return new InternalProtocolNegotiator.ProtocolNegotiatorAdapter(
 * gRPC team. If you *really* think you need to use this, contact the gRPC team first.
 * Internal {@link NettyServerCredentials} accessor.  This is intended for usage internal to the
    return NettyServerCredentials.create(ProtocolNegotiators.fixedServerFactory(negotiator));
@Internal
  private InternalNettyServerCredentials() {}
  public static InternalProtocolNegotiator.ServerFactory toNegotiator(
      }
  }
    final ProtocolNegotiators.FromServerCredentialsResult result =
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (result.error != null) {
/**
   */
 * See the License for the specific language governing permissions and
}
 * you may not use this file except in compliance with the License.
import io.grpc.ServerCredentials;
