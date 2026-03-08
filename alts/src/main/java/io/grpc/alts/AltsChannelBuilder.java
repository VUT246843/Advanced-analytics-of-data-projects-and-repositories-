/*
    return delegate;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return new AltsChannelBuilder(target);
   * Enables untrusted ALTS for testing. If this function is called, we will not check whether ALTS
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * communication between two cloud VMs using ALTS.
import io.grpc.internal.GrpcUtil;
  public static AltsChannelBuilder forAddress(String name, int port) {

  @Override
  public AltsChannelBuilder addTargetServiceAccount(String targetServiceAccount) {
import io.grpc.netty.NettyChannelBuilder;
public final class AltsChannelBuilder extends ForwardingChannelBuilder2<AltsChannelBuilder> {

  private final NettyChannelBuilder delegate;
        credentialsBuilder.buildProtocolNegotiatorFactory());
  public static AltsChannelBuilder forTarget(String target) {
 */
        delegate(),
 * You may obtain a copy of the License at
  public ManagedChannel build() {

  protected NettyChannelBuilder delegate() {
    return delegate().build();
   */

  ProtocolNegotiator getProtocolNegotiatorForTest() {
import io.grpc.ForwardingChannelBuilder2;
   * Adds an expected target service accounts. One of the added service accounts should match peer
 * See the License for the specific language governing permissions and
  }
  }
 *
    return this;
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.alts;
  /**
 * Unless required by applicable law or agreed to in writing, software


    credentialsBuilder.addTargetServiceAccount(targetServiceAccount);

  }
 *
import io.grpc.ExperimentalApi;
    credentialsBuilder.setHandshakerAddressForTesting(handshakerAddress);
import io.grpc.ManagedChannelBuilder;
 * distributed under the License is distributed on an "AS IS" BASIS,
    delegate = NettyChannelBuilder.forTarget(target);
  /** "Overrides" the static method in {@link ManagedChannelBuilder}. */
    return this;
 * ALTS version of {@code ManagedChannelBuilder}. This class sets up a secure and authenticated
  public AltsChannelBuilder setHandshakerAddressForTesting(String handshakerAddress) {
    credentialsBuilder.enableUntrustedAltsForTesting();

import javax.annotation.Nullable;
import io.grpc.netty.InternalNettyChannelBuilder;
  /**

    return this;
  }
  public AltsChannelBuilder enableUntrustedAltsForTesting() {
  }
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
 * limitations under the License.
   * service account in the handshaker result. Otherwise, the handshake fails.


   */
    return credentialsBuilder.buildProtocolNegotiatorFactory().newNegotiator();
  /** Sets a new handshaker service address for testing. */
      new AltsChannelCredentials.Builder();
   * is running on Google Cloud Platform.


  private final AltsChannelCredentials.Builder credentialsBuilder =
  /** "Overrides" the static method in {@link ManagedChannelBuilder}. */
    return forTarget(GrpcUtil.authorityFromHostAndPort(name, port));
 * Copyright 2018 The gRPC Authors
 *
  @Nullable
/**
  }
    InternalNettyChannelBuilder.setProtocolNegotiatorFactory(
  private AltsChannelBuilder(String target) {
  }
}
  }
import com.google.common.annotations.VisibleForTesting;
import io.grpc.ManagedChannel;
 * you may not use this file except in compliance with the License.
  }
  @Override
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4151")
  @VisibleForTesting
