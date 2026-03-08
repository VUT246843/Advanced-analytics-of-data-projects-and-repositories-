import io.grpc.LoadBalancerProvider;

 */
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Do not instantiate
  public static LoadBalancerProvider getChildProvider(Object config) {
    return (LoadBalancerProvider) ((GracefulSwitchLoadBalancer.Config) config).childFactory;


 *
 * Copyright 2024 The gRPC Authors
 *
 */
    return ((GracefulSwitchLoadBalancer.Config) config).childConfig;
/*
 * limitations under the License.
  public static Object getChildConfig(Object config) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  private GracefulSwitchLoadBalancerAccessor() {
public final class GracefulSwitchLoadBalancerAccessor {

 * You may obtain a copy of the License at
  }
 * Unless required by applicable law or agreed to in writing, software
 *
}
 * Accessors for white-box testing involving GracefulSwitchLoadBalancer.

  }
/**
package io.grpc.util;
 * Licensed under the Apache License, Version 2.0 (the "License");
