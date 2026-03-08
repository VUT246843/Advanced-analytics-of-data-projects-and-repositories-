  @Override
package io.grpc.rls;
          .create(

      ChildLoadBalancingPolicy lbPolicy = ChildLoadBalancingPolicy
    return true;
    try {
  @Override

 *
    } catch (Exception e) {
 * you may not use this file except in compliance with the License.

                  checkNotNull(JsonUtil.getList(rawLoadBalancingConfigPolicy, "childPolicy"))));
public final class RlsLoadBalancerProvider extends LoadBalancerProvider {
              JsonUtil.getString(rawLoadBalancingConfigPolicy, "childPolicyConfigTargetFieldName"),
 * Copyright 2020 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.rls.RlsProtoData.RouteLookupConfig;
 */
  public boolean isAvailable() {
              JsonUtil.checkObjectList(
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawLoadBalancingConfigPolicy) {
 *

}
      Map<String, ?> routeLookupChannelServiceConfig =
 * io.grpc.LoadBalancerRegistry#getProvider} with the name "rls_experimental".
      return ConfigOrError.fromError(
    }
              .withDescription("can't parse config: " + e.getMessage())
import io.grpc.NameResolver.ConfigOrError;
 * You may obtain a copy of the License at
@Internal
  }
              .withCause(e));
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.LoadBalancerProvider;
  @Override

  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public int getPriority() {
import io.grpc.rls.LbPolicyConfiguration.ChildLoadBalancingPolicy;
    return "rls_experimental";
          JsonUtil.getObject(rawLoadBalancingConfigPolicy, "routeLookupChannelServiceConfig");
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    return new RlsLoadBalancer(helper);
          new LbPolicyConfiguration(routeLookupConfig, routeLookupChannelServiceConfig, lbPolicy));
  }
 * The provider for the "rls_experimental" balancing policy.  This class should not be directly
import io.grpc.Status;

import io.grpc.internal.JsonUtil;
 * See the License for the specific language governing permissions and
  public String getPolicyName() {

      return ConfigOrError.fromConfig(
  }
import io.grpc.rls.RlsProtoConverters.RouteLookupConfigConverter;
      RouteLookupConfig routeLookupConfig = new RouteLookupConfigConverter()
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
          Status.UNAVAILABLE
/**
    return 6;
  @Override
  }
import io.grpc.LoadBalancer;
import java.util.Map;
 * limitations under the License.
import static com.google.common.base.Preconditions.checkNotNull;
          .convert(JsonUtil.getObject(rawLoadBalancingConfigPolicy, "routeLookupConfig"));
 * referenced in code.  The policy should be accessed through {@link
import io.grpc.Internal;
 * Unless required by applicable law or agreed to in writing, software
 *

/*
