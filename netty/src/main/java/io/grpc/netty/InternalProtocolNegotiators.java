 * Unless required by applicable law or agreed to in writing, software
      @Override
   * negotiated, the server TLS {@code handler} is added and writes to the {@link
   * io.netty.channel.Channel} may happen immediately, even before the TLS Handshake is complete.

        executorPool, handshakeCompleteRunnable, extendedX509TrustManager, sni);
      }
import java.util.concurrent.Executor;
  public static InternalProtocolNegotiator.ProtocolNegotiator plaintext() {

import javax.net.ssl.X509TrustManager;

import io.grpc.ChannelLogger;
  /**
  public static InternalProtocolNegotiator.ProtocolNegotiator serverPlaintext() {


      @Override
    return new GrpcNegotiationHandler(next);
import io.grpc.internal.ObjectPool;
  /**

        return negotiator.newHandler(grpcHandler);
  /**
      }
  public static InternalProtocolNegotiator.ProtocolNegotiator tls(
  public static InternalProtocolNegotiator.ProtocolNegotiator serverTls(SslContext sslContext) {

 * Internal accessor for {@link ProtocolNegotiators}.
    }
      super(next, negotiatorName, negotiationLogger);
   */
      public void close() {
      public AsciiString scheme() {
    }
      public void close() {
        negotiator.close();
      }
      }

      @Override
    }
import io.grpc.netty.ProtocolNegotiators.GrpcNegotiationHandler;
  /**
        return negotiator.newHandler(grpcHandler);
    }
    final io.grpc.netty.ProtocolNegotiator negotiator = ProtocolNegotiators.serverTls(sslContext);
  }


    return new ServerPlaintextNegotiator();
   * be negotiated, the {@code handler} is added and writes to the {@link io.netty.channel.Channel}
 */
      ChannelLogger negotiationLogger) {
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
  public static ChannelHandler grpcNegotiationHandler(GrpcHttp2ConnectionHandler next) {
      @Override

  }

   * Internal version of {@link WaitUntilActiveHandler}.
 * distributed under the License is distributed on an "AS IS" BASIS,

    return new ServerTlsNegotiator();
      @Override
        return negotiator.scheme();
      public void close() {
   * may happen immediately, even before the TLS Handshake is complete.
        ChannelLogger negotiationLogger) {
        return negotiator.scheme();
 * Copyright 2019 The gRPC Authors
    return new TlsNegotiator();
package io.grpc.netty;
/**
      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
import io.grpc.netty.ProtocolNegotiators.ClientTlsHandler;

    final io.grpc.netty.ProtocolNegotiator negotiator = ProtocolNegotiators.serverPlaintext();
    final io.grpc.netty.ProtocolNegotiator negotiator = ProtocolNegotiators.tls(sslContext,
import io.netty.util.AsciiString;

    return new PlaintextNegotiator();
public final class InternalProtocolNegotiators {
          ObjectPool<? extends Executor> executorPool,
   */

   * Internal version of {@link GrpcNegotiationHandler}.
        Optional.absent(), null, null);
      X509TrustManager extendedX509TrustManager) {
      @Override
  }
      super(next, negotiationLogger);

}
      extends ProtocolNegotiators.ProtocolNegotiationHandler {
   * be negotiated, the {@code handler} is added and writes to the {@link io.netty.channel.Channel}
  }
 * See the License for the specific language governing permissions and

      }
      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
          String sni) {
 *
    return new WaitUntilActiveHandler(next, negotiationLogger);
    }
        return negotiator.scheme();
 *
        return negotiator.newHandler(grpcHandler);
/*
    protected ProtocolNegotiationHandler(ChannelHandler next, String negotiatorName,
 * limitations under the License.
    final io.grpc.netty.ProtocolNegotiator negotiator = ProtocolNegotiators.plaintext();
      ChannelHandler next, SslContext sslContext, String authority,
    final class ServerPlaintextNegotiator implements InternalProtocolNegotiator.ProtocolNegotiator {
        negotiator.close();
  }
    final class ServerTlsNegotiator implements InternalProtocolNegotiator.ProtocolNegotiator {

      ChannelLogger negotiationLogger) {
  /** Returns a {@link ProtocolNegotiator} for plaintext client channel. */
      public AsciiString scheme() {
import io.netty.handler.ssl.SslContext;
      public void close() {
   * may happen immediately, even before the TLS Handshake is complete.
        return negotiator.scheme();
 */
  /** Returns a {@link ProtocolNegotiator} for plaintext server channel. */

   * Returns a {@link ProtocolNegotiator} that ensures the pipeline is set up so that TLS will
        return negotiator.newHandler(grpcHandler);
    return new ClientTlsHandler(next, sslContext, authority, null, negotiationLogger,


 * Licensed under the Apache License, Version 2.0 (the "License");

   * Returns a {@link ProtocolNegotiator} that ensures the pipeline is set up so that TLS will be
  public static ChannelHandler waitUntilActiveHandler(ChannelHandler next,

  public static class ProtocolNegotiationHandler
  }
      }
      @Override
   */
  }
      @Override
 * you may not use this file except in compliance with the License.
      }


      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
   * Returns a {@link ProtocolNegotiator} that ensures the pipeline is set up so that TLS will
          Optional<Runnable> handshakeCompleteRunnable,

      public ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler) {
  public static InternalProtocolNegotiator.ProtocolNegotiator tls(SslContext sslContext,
        negotiator.close();
 *
   * @param executorPool a dedicated {@link Executor} pool for time-consuming TLS tasks
      @Override
    final class TlsNegotiator implements InternalProtocolNegotiator.ProtocolNegotiator {
      @Override

import com.google.common.base.Optional;
   */
      public AsciiString scheme() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          X509TrustManager extendedX509TrustManager,
      public AsciiString scheme() {
  private InternalProtocolNegotiators() {}
      @Override
      }
      @Override


        negotiator.close();
  }
  }
  public static ChannelHandler clientTlsHandler(
    return tls(sslContext, null, Optional.absent(), extendedX509TrustManager, sni);
      }
  /**
      }
    final class PlaintextNegotiator implements InternalProtocolNegotiator.ProtocolNegotiator {
    }

   */
import io.grpc.netty.ProtocolNegotiators.WaitUntilActiveHandler;
import io.netty.channel.ChannelHandler;
      }
    protected ProtocolNegotiationHandler(ChannelHandler next, ChannelLogger negotiationLogger) {
      SslContext sslContext, String sni,
 * You may obtain a copy of the License at
