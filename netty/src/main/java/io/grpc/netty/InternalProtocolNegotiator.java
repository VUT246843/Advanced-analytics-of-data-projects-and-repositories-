

    }

    @Override
    }
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Override ProtocolNegotiator newNegotiator(ObjectPool<? extends Executor> offloadExecutorPool);
 */


 *
  }
import io.netty.channel.ChannelHandler;
      return negotiator.scheme();
 *
  public interface ClientFactory extends io.grpc.netty.ProtocolNegotiator.ClientFactory {
  static final class ProtocolNegotiatorAdapter
public final class InternalProtocolNegotiator {
@Internal

  }
    }
 * Internal accessor for {@link ProtocolNegotiator}.
import io.grpc.Internal;

 *     http://www.apache.org/licenses/LICENSE-2.0
      negotiator.close();
/*
import io.grpc.internal.ObjectPool;
  public interface ServerFactory extends io.grpc.netty.ProtocolNegotiator.ServerFactory {

    public void close() {
  public interface ProtocolNegotiator extends io.grpc.netty.ProtocolNegotiator {}
    @Override ProtocolNegotiator newNegotiator();
 */
import io.netty.util.AsciiString;
    private final io.grpc.netty.ProtocolNegotiator negotiator;

package io.grpc.netty;
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
    @Override
/**
import com.google.common.base.Preconditions;
    @Override

 * Copyright 2019 The gRPC Authors
 *
      return negotiator.newHandler(grpcHandler);
  }
}
    public AsciiString scheme() {

    }
      this.negotiator = Preconditions.checkNotNull(negotiator, "negotiator");

import java.util.concurrent.Executor;
      implements InternalProtocolNegotiator.ProtocolNegotiator {
  private InternalProtocolNegotiator() {}
    public ProtocolNegotiatorAdapter(io.grpc.netty.ProtocolNegotiator negotiator) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
    public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
