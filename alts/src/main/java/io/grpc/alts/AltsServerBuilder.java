    delegate.fallbackHandlerRegistry(fallbackRegistry);
  }
    return this;
  public AltsServerBuilder fallbackHandlerRegistry(HandlerRegistry fallbackRegistry) {
  @Override
  public Server build() {


  public AltsServerBuilder addTransportFilter(ServerTransportFilter filter) {
 *
  /** Creates a gRPC server builder for the given port. */
  @Override
    return delegate;
 */
    return this;
  /** {@inheritDoc} */
  @Override
    return this;
 *
  protected ServerBuilder<?> delegate() {
    NettyServerBuilder nettyDelegate = NettyServerBuilder.forAddress(new InetSocketAddress(port));
import io.grpc.ExperimentalApi;
    return this;
import io.grpc.ServerBuilder;
    this.delegate = nettyDelegate;
  @Override
  private final AltsServerCredentials.Builder credentialsBuilder =


  @Override
  }
  /** {@inheritDoc} */
  @Override
    delegate.addTransportFilter(filter);
    return this;


  }
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.ServerTransportFilter;
  public AltsServerBuilder intercept(ServerInterceptor interceptor) {
   * is running on Google Cloud Platform.
  /** {@inheritDoc} */
  @Override
import io.grpc.HandlerRegistry;
 */
  }
 * you may not use this file except in compliance with the License.
  /**
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4151")
  public AltsServerBuilder directExecutor() {
/**
    delegate.addService(service);
  @Override
  /** {@inheritDoc} */
    delegate.decompressorRegistry(registry);
  }
import java.io.File;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
   * Enables untrusted ALTS for testing. If this function is called, we will not check whether ALTS
    return this;
  }
 * Unless required by applicable law or agreed to in writing, software
import java.net.InetSocketAddress;
  public AltsServerBuilder enableUntrustedAltsForTesting() {
  /** {@inheritDoc} */
import io.grpc.netty.NettyServerBuilder;
  public AltsServerBuilder decompressorRegistry(DecompressorRegistry registry) {
 *
    throw new UnsupportedOperationException("Can't set TLS settings for ALTS");
import java.util.concurrent.TimeUnit;

  @Override

    return this;
  }
import io.grpc.BindableService;
 * You may obtain a copy of the License at
    delegate.intercept(interceptor);
import io.grpc.Server;
    delegate.protocolNegotiator(credentialsBuilder.buildProtocolNegotiator());
public final class AltsServerBuilder extends ForwardingServerBuilder<AltsServerBuilder> {
    return delegate.build();
    return new AltsServerBuilder(nettyDelegate);

   */
    return this;
    return this;
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.DecompressorRegistry;


  private final NettyServerBuilder delegate;
    return this;
 * Copyright 2018 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public AltsServerBuilder addService(BindableService bindableService) {
import io.grpc.ServerStreamTracer;
    return this;
    delegate.handshakeTimeout(timeout, unit);
  /** {@inheritDoc} */

  }
  }
import io.grpc.ServerServiceDefinition;
  /** Sets a new handshaker service address for testing. */
 * a production server on Google Cloud Platform.
  }
  public AltsServerBuilder addService(ServerServiceDefinition service) {
}
    delegate.addService(bindableService);
  /** {@inheritDoc} */
import io.grpc.ServerInterceptor;

  }
 * See the License for the specific language governing permissions and
  }
  public static AltsServerBuilder forPort(int port) {
  @Override
package io.grpc.alts;

  public AltsServerBuilder executor(Executor executor) {
      new AltsServerCredentials.Builder();
  }
  }
  public AltsServerBuilder handshakeTimeout(long timeout, TimeUnit unit) {

  /** {@inheritDoc} */

import io.grpc.CompressorRegistry;
    return this;
    return this;
  }
  /** {@inheritDoc} */
  public AltsServerBuilder addStreamTracerFactory(ServerStreamTracer.Factory factory) {
  /** {@inheritDoc} */
  private AltsServerBuilder(NettyServerBuilder nettyDelegate) {
  public AltsServerBuilder compressorRegistry(CompressorRegistry registry) {
  }
    credentialsBuilder.enableUntrustedAltsForTesting();
 * gRPC secure server builder used for ALTS. This class adds on the necessary ALTS support to create
  public AltsServerBuilder setHandshakerAddressForTesting(String handshakerAddress) {

    delegate.compressorRegistry(registry);
  }



  @Override
  public AltsServerBuilder useTransportSecurity(File certChain, File privateKey) {
    delegate.addStreamTracerFactory(factory);
    credentialsBuilder.setHandshakerAddressForTesting(handshakerAddress);
    delegate.directExecutor();

  }
import io.grpc.ForwardingServerBuilder;
import java.util.concurrent.Executor;
/*
    delegate.executor(executor);
  /** {@inheritDoc} */
  /** {@inheritDoc} */
  /** {@inheritDoc} */
 * limitations under the License.
  @Override
