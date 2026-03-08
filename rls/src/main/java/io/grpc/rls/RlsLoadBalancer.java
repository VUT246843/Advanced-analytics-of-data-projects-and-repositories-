    LbPolicyConfiguration lbPolicyConfiguration =
                .setHelper(helper)
      routeLookupClient = null;
        ConnectivityState.TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
    }

    @Override
    this.helper = checkNotNull(helper, "helper");
 * You may obtain a copy of the License at
import io.grpc.ChannelLogger.ChannelLogLevel;
      routeLookupClient.close();
  @VisibleForTesting
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
package io.grpc.rls;
import io.grpc.ChannelLogger;

  @Override
      routeLookupClient = null;
      logger.log(ChannelLogLevel.DEBUG, "closing the routeLookupClient because of RLS LB shutdown");
    }
      routeLookupClient.close();
  public void shutdown() {
import javax.annotation.Nullable;
import io.grpc.Status;
    }
      routeLookupClient.requestConnection();
    checkNotNull(lbPolicyConfiguration, "Missing RLS LB config");
      logger.log(ChannelLogLevel.DEBUG, "A new RLS LB config received: {0}", lbPolicyConfiguration);
/**
  }
import com.google.common.annotations.VisibleForTesting;
    CachingRlsLbClient.Builder get();
        routeLookupClient =

 * See the License for the specific language governing permissions and
  @Nullable
/*

   * testing.
  public void requestConnection() {

      this.lbPolicyConfiguration = lbPolicyConfiguration;
        if (routeLookupClient != null) {
      // TODO(creamsoup) allow incremental service config update. for initial use case, it is 

  @Override
  }
  @Override
  RlsLoadBalancer(Helper helper) {
                    new ChildLbResolvedAddressFactory(
  static final class DefaultCachingRlsLbClientBuilderProvider
  }
    logger = helper.getChannelLogger();
}
    public CachingRlsLbClient.Builder get() {
  }
  private final ChannelLogger logger;
  private LbPolicyConfiguration lbPolicyConfiguration;
      //  not required.
        }
      boolean needToConnect = this.lbPolicyConfiguration == null
  private final Helper helper;
        logger.log(

        new ChildLbResolvedAddressFactory(
      return CachingRlsLbClient.newBuilder().setThrottler(AdaptiveThrottler.builder().build());
 * Implementation of {@link LoadBalancer} backed by route lookup service.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
import static com.google.common.base.Preconditions.checkNotNull;
                .build();
  /**
      lbPolicyConfiguration = null;
    if (routeLookupClient != null) {
   */
    logger.log(ChannelLogLevel.DEBUG, "Rls lb created. Authority: {0}", helper.getAuthority());
  @Nullable
 *
        logger.log(ChannelLogLevel.DEBUG, "RLS lookup service changed, need to connect");
    helper.updateBalancingState(
            resolvedAddresses.getAddresses(), resolvedAddresses.getAttributes()));
import io.grpc.LoadBalancer;
  private CachingRlsLbClient routeLookupClient;
 */
    }
      implements CachingRlsLbClientBuilderProvider {
    }
 */
  interface CachingRlsLbClientBuilderProvider {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
final class RlsLoadBalancer extends LoadBalancer {

 * Copyright 2020 The gRPC Authors
import io.grpc.ConnectivityState;
  }
 * you may not use this file except in compliance with the License.
      }

  }
        (LbPolicyConfiguration) resolvedAddresses.getLoadBalancingPolicyConfig();
    if (!lbPolicyConfiguration.equals(this.lbPolicyConfiguration)) {
  @Override
          routeLookupClient.close();
 *
 * Unless required by applicable law or agreed to in writing, software
                        resolvedAddresses.getAddresses(), resolvedAddresses.getAttributes()))

 * distributed under the License is distributed on an "AS IS" BASIS,
                .get()
          || !this.lbPolicyConfiguration.getRouteLookupConfig().lookupService().equals(
    if (routeLookupClient != null) {
  public void handleNameResolutionError(final Status error) {
            cachingRlsLbClientBuilderProvider

    if (routeLookupClient != null) {

          lbPolicyConfiguration.getRouteLookupConfig().lookupService());
 * limitations under the License.
                .setLbPolicyConfig(lbPolicyConfiguration)
                .setResolvedAddressesFactory(
      logger.log(ChannelLogLevel.DEBUG, "closing the routeLookupClient on a name resolution error");
  CachingRlsLbClientBuilderProvider cachingRlsLbClientBuilderProvider =
      if (needToConnect) {

    return routeLookupClient.acceptResolvedAddressFactory(
 *     http://www.apache.org/licenses/LICENSE-2.0
      new DefaultCachingRlsLbClientBuilderProvider();
   * Provides {@link CachingRlsLbClient.Builder} with default settings. This is useful for
 *
            ChannelLogLevel.DEBUG, "LbPolicyConfiguration updated to {0}", lbPolicyConfiguration);
