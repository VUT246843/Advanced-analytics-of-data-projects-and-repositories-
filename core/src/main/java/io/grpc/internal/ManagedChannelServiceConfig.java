 * See the License for the specific language governing permissions and
    MethodInfo defaultMethodConfig = null;
          maxInboundMessageSize,
     * @param retryEnabled when false, the argument maxRetryAttemptsLimit will have no effect.
    if (methodInfo == null) {
        .add("serviceMethodMap", serviceMethodMap)
          && Objects.equal(this.retryPolicy, that.retryPolicy)
    }

              null,
    if (this == o) {
    ManagedChannelServiceConfig that = (ManagedChannelServiceConfig) o;
  private final Map<String, MethodInfo> serviceMethodMap;
          ? null : hedgingPolicy(hedgingPolicyMap, maxHedgedAttemptsLimit);
   */
            : null;

            serviceMethodMap,
 * limitations under the License.

      }
    this.healthCheckingConfig =
    return methodInfo;
          maxAttempts, hedgingDelayNanos,
    Map<String, ?> healthCheckingConfig =
    List<Map<String, ?>> methodConfigs =
    // TODO(carl-mastrangelo): add getters for these fields and make them private.
    }
    }
        String serviceName = ServiceConfigUtil.getServiceFromName(name);
      Long perAttemptRecvTimeout =
    if (retryEnabled) {
              defaultMethodConfig == null,
          "backoffMultiplier must be greater than 0: %s",
          "maxAttempts cannot be empty");
          hedgingPolicy);
              !serviceMethodMap.containsKey(fullMethodName),
 */
          ServiceConfigUtil.getMaxRequestMessageBytesFromMethodConfig(methodConfig);
      if (maxInboundMessageSize != null) {
import io.grpc.internal.RetriableStream.Throttle;
  Throttle getRetryThrottling() {
    return
          checkArgument(
    return retryThrottling;
}
      waitForReady = ServiceConfigUtil.getWaitForReadyFromMethodConfig(methodConfig);
      retryThrottling = ServiceConfigUtil.getThrottlePolicy(serviceConfig);
        CallOptions.Key.create("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
 * {@link ManagedChannelServiceConfig} is a fully parsed and validated representation of service
      double backoffMultiplier = checkNotNull(
  }
              fullMethodName);
    }
    final HedgingPolicy hedgingPolicy;
            "maxInboundMessageSize %s exceeds bounds", maxInboundMessageSize);

import java.util.Map;
              !serviceMap.containsKey(serviceName), "Duplicate service %s", serviceName);

    }
    return

      return null;
              healthCheckingConfig);
              loadBalancingConfig,
      }
      return Result.newBuilder()
import javax.annotation.Nullable;
import static com.google.common.base.Preconditions.checkArgument;

          perAttemptRecvTimeout == null || perAttemptRecvTimeout >= 0,
  private final Throttle retryThrottling;
  @Nullable
      }
          ServiceConfigUtil.getNonFatalStatusCodesFromHedgingPolicy(hedgingPolicy));
  }
            /* loadBalancingConfig= */ null,
            new HashMap<String, MethodInfo>(),

  private final MethodInfo defaultMethodConfig;
      return Objects.hashCode(
          ? null : retryPolicy(retryPolicyMap, maxRetryAttemptsLimit);

      if (!(other instanceof MethodInfo)) {
import java.util.HashMap;
      methodInfo = serviceMap.get(serviceName);
    }
      @Nullable Object loadBalancingConfig) {
      return Objects.equal(this.timeoutNanos, that.timeoutNanos)
  }
      this.config = config;
  /**
      int maxAttempts = checkNotNull(
          // Service scoped config
    return loadBalancingConfig;
      return new RetryPolicy(
      Set<Code> retryableCodes =
/**
    return MoreObjects.toStringHelper(this)
    final Integer maxInboundMessageSize;
    Map<String, MethodInfo> serviceMethodMap = new HashMap<>();
  /**
              serviceConfig);
    /** Converts the service config to config selector. */

  }
            defaultMethodConfig,
    this.retryThrottling = retryThrottling;
      checkArgument(
          ServiceConfigUtil.getPerAttemptRecvTimeoutNanosFromRetryPolicy(retryPolicy);
      int maxRetryAttemptsLimit,
        } else {
        healthCheckingConfig != null
  private final Map<String, ?> healthCheckingConfig;
          maxBackoffNanos > 0, "maxBackoff must be greater than 0: %s", maxBackoffNanos);
          ServiceConfigUtil.getHedgingDelayNanosFromHedgingPolicy(hedgingPolicy),
  public boolean equals(Object o) {
      Map<String, MethodInfo> serviceMap,
    private static HedgingPolicy hedgingPolicy(
          && Objects.equal(this.waitForReady, that.waitForReady)
    this.serviceMap = Collections.unmodifiableMap(new HashMap<>(serviceMap));
          .add("maxInboundMessageSize", maxInboundMessageSize)
 * Copyright 2019 The gRPC Authors
        .add("serviceMap", serviceMap)

          perAttemptRecvTimeout, retryableCodes);
    private static RetryPolicy retryPolicy(Map<String, ?> retryPolicy, int maxAttemptsLimit) {
          maxOutboundMessageSize,
          .add("hedgingPolicy", hedgingPolicy)
        ServiceConfigUtil.getMethodConfigFromServiceConfig(serviceConfig);
    public int hashCode() {
import io.grpc.Status.Code;
      @Nullable Map<String, ?> healthCheckingConfig) {
import io.grpc.CallOptions;

  Object getLoadBalancingConfig() {
  @Override
        Map<String, ?> methodConfig, boolean retryEnabled, int maxRetryAttemptsLimit,
      boolean retryEnabled,
      long maxBackoffNanos = checkNotNull(

    final Boolean waitForReady;
      List<Map<String, ?>> nameList =
  /** Returns an empty {@link ManagedChannelServiceConfig}. */
            retryThrottling,
      MethodInfo that = (MethodInfo) other;
     * Constructor.
      @Nullable MethodInfo defaultMethodConfig,

  @Nullable
    if (methodConfigs == null) {
    return Objects.hashCode(

    }
     *


/*
            maxInboundMessageSize >= 0,

              "Duplicate method name %s",
      long hedgingDelayNanos = checkNotNull(

 * Unless required by applicable law or agreed to in writing, software
      int maxHedgedAttemptsLimit,
  }
    public Result selectConfig(PickSubchannelArgs args) {
      }
          retryPolicy,
final class ManagedChannelServiceConfig {
    /**
   */
          perAttemptRecvTimeout != null || !retryableCodes.isEmpty(),
    final Integer maxOutboundMessageSize;
  @Nullable
  InternalConfigSelector getDefaultConfigSelector() {
   * Used as a fallback per-RPC config supplier when the attributes value of {@link

        checkArgument(
  private final Map<String, MethodInfo> serviceMap;
  }
   * config in this service config.
          ServiceConfigUtil.getMaxResponseMessageBytesFromMethodConfig(methodConfig);
              "Duplicate default method config in service config %s",
  MethodInfo getMethodConfig(MethodDescriptor<?, ?> method) {

        && Objects.equal(serviceMap, that.serviceMap)
              Strings.isNullOrEmpty(methodName), "missing service name for method %s", methodName);
          checkArgument(
          ServiceConfigUtil.getNameListFromMethodConfig(methodConfig);
    this.loadBalancingConfig = loadBalancingConfig;
          waitForReady,
          hedgingDelayNanos >= 0, "hedgingDelay must not be negative: %s", hedgingDelayNanos);
          .build();
  @Nullable
      retryPolicy = retryPolicyMap == null
      if (maxOutboundMessageSize != null) {
    }

    }
  }
            healthCheckingConfig);
   * Parses the Channel level config values (e.g. excludes load balancing)
          && Objects.equal(this.maxInboundMessageSize, that.maxInboundMessageSize)
  public String toString() {
          checkArgument(
        if (Strings.isNullOrEmpty(serviceName)) {
          ServiceConfigUtil.getBackoffMultiplierFromRetryPolicy(retryPolicy),
  @Nullable
      hedgingPolicy = hedgingPolicyMap == null
          .setConfig(config)
    // Try and do as much validation here before we swap out the existing configuration.  In case

              serviceMethodMap,
    if (methodInfo == null) {
        new ManagedChannelServiceConfig(
  public int hashCode() {
          .add("maxOutboundMessageSize", maxOutboundMessageSize)
      maxOutboundMessageSize =
    @Override

import com.google.common.base.MoreObjects;
  }
          checkArgument(
      checkArgument(maxAttempts >= 2, "maxAttempts must be greater than 1: %s", maxAttempts);
    return Objects.equal(defaultMethodConfig, that.defaultMethodConfig)
        && Objects.equal(loadBalancingConfig, that.loadBalancingConfig);
import io.grpc.MethodDescriptor;
import com.google.common.annotations.VisibleForTesting;
import static com.google.common.base.Preconditions.checkNotNull;
            loadBalancingConfig,

    static final CallOptions.Key<MethodInfo> KEY =
        .toString();
import com.google.common.base.Strings;
import java.util.Collections;
          ServiceConfigUtil.getMaxAttemptsFromHedgingPolicy(hedgingPolicy),
  static final class ServiceConfigConvertedSelector extends InternalConfigSelector {

  @Nullable

            maxOutboundMessageSize >= 0,
      return

   */
 */
import com.google.common.base.Objects;
  @Override
    final ManagedChannelServiceConfig config;
  @Nullable

      String serviceName = method.getServiceName();
          "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      maxAttempts = Math.min(maxAttempts, maxAttemptsLimit);

   * Equivalent of MethodConfig from a ServiceConfig with restrictions from Channel setting.
  @Nullable
 *
    }
            /* healthCheckingConfig= */ null);
import io.grpc.LoadBalancer.PickSubchannelArgs;
        && Objects.equal(retryThrottling, that.retryThrottling)
  }

          && Objects.equal(this.maxOutboundMessageSize, that.maxOutboundMessageSize)
            "maxOutboundMessageSize %s exceeds bounds", maxOutboundMessageSize);
      long initialBackoffNanos = checkNotNull(
      Map<String, ?> serviceConfig,
          "maxBackoff cannot be empty");
      Map<String, ?> hedgingPolicyMap =
    public boolean equals(Object other) {
      Map<String, ?> retryPolicyMap =
      MethodInfo info = new MethodInfo(
          backoffMultiplier > 0,

            /* retryThrottling= */ null,
    }
          ServiceConfigUtil.getRetryableStatusCodesFromRetryPolicy(retryPolicy);
 *     http://www.apache.org/licenses/LICENSE-2.0
      @Nullable Object loadBalancingConfig,
      return true;
  @VisibleForTesting
        new ManagedChannelServiceConfig(
    final RetryPolicy retryPolicy;
    Throttle retryThrottling = null;
 *
          defaultMethodConfig = info;
      checkArgument(
          ServiceConfigUtil.getMaxBackoffNanosFromRetryPolicy(retryPolicy),
        .add("retryThrottling", retryThrottling)
      if (nameList == null || nameList.isEmpty()) {
  static ManagedChannelServiceConfig fromServiceConfig(
            ? Collections.unmodifiableMap(new HashMap<>(healthCheckingConfig))
    this.defaultMethodConfig = defaultMethodConfig;
      }
            serviceMap,
        .add("loadBalancingConfig", loadBalancingConfig)
    // the input is invalid, we don't want to lose the existing configuration.
import java.util.Set;
        continue;
        Map<String, ?> hedgingPolicy, int maxAttemptsLimit) {
    public String toString() {
        .add("defaultMethodConfig", defaultMethodConfig)
        int maxHedgedAttemptsLimit) {


    Map<String, MethodInfo> serviceMap = new HashMap<>();
      maxAttempts = Math.min(maxAttempts, maxAttemptsLimit);
    }
          retryEnabled ? ServiceConfigUtil.getHedgingPolicyFromMethodConfig(methodConfig) : null;
    @Override
   * InternalConfigSelector#KEY} is not available. Returns {@code null} if there is no method

        String methodName = ServiceConfigUtil.getMethodFromName(name);
import java.util.List;
          retryEnabled ? ServiceConfigUtil.getRetryPolicyFromMethodConfig(methodConfig) : null;
    if (o == null || getClass() != o.getClass()) {
    return new ServiceConfigConvertedSelector(this);
          "initialBackoff cannot be empty");
    }

          serviceMethodMap.put(fullMethodName, info);
          initialBackoffNanos > 0,
    MethodInfo(
 * configuration data.
    return healthCheckingConfig;
          "initialBackoffNanos must be greater than 0: %s",
          backoffMultiplier);
import io.grpc.InternalConfigSelector;
        } else if (Strings.isNullOrEmpty(methodName)) {
          maxAttempts, initialBackoffNanos, maxBackoffNanos, backoffMultiplier,
  @Nullable
          && Objects.equal(this.hedgingPolicy, that.hedgingPolicy);
      return MoreObjects.toStringHelper(this)
      checkArgument(
          ServiceConfigUtil.getInitialBackoffNanosFromRetryPolicy(retryPolicy),
    private ServiceConfigConvertedSelector(ManagedChannelServiceConfig config) {
      methodInfo = defaultMethodConfig;
  }
package io.grpc.internal;
              serviceMap,
      checkArgument(

          "perAttemptRecvTimeout cannot be negative: %s",
          .add("timeoutNanos", timeoutNanos)
          ServiceConfigUtil.getMaxAttemptsFromRetryPolicy(retryPolicy),
          new ManagedChannelServiceConfig(
      return new HedgingPolicy(
      @Nullable Throttle retryThrottling,
        }
 *
      maxInboundMessageSize =
    MethodInfo methodInfo = serviceMethodMap.get(method.getFullMethodName());
    final Long timeoutNanos;
    }
          "backoffMultiplier cannot be empty");
 * You may obtain a copy of the License at
  @Override
          timeoutNanos,
      return false;
          .toString();
  }
  private final Object loadBalancingConfig;
  /**
    if (serviceMap.isEmpty() && serviceMethodMap.isEmpty() && defaultMethodConfig == null) {
 * distributed under the License is distributed on an "AS IS" BASIS,


          initialBackoffNanos);
      checkArgument(
  }
          String fullMethodName = MethodDescriptor.generateFullMethodName(serviceName, methodName);
        return false;
          serviceMap.put(serviceName, info);
          .add("waitForReady", waitForReady)
    @Override
 * you may not use this file except in compliance with the License.
            new HashMap<String, MethodInfo>(),
     */

      // this is surprising, but possible.
        defaultMethodConfig, serviceMethodMap, serviceMap, retryThrottling, loadBalancingConfig);
    }
    }
          .add("retryPolicy", retryPolicy)
        checkArgument(
        ServiceConfigUtil.getHealthCheckedService(serviceConfig);
        && Objects.equal(serviceMethodMap, that.serviceMethodMap)
  }
              retryThrottling,
    this.serviceMethodMap = Collections.unmodifiableMap(new HashMap<>(serviceMethodMap));
      checkArgument(maxAttempts >= 2, "maxAttempts must be greater than 1: %s", maxAttempts);
      Map<String, MethodInfo> serviceMethodMap,
            null,
          "hedgingDelay cannot be empty");
  static final class MethodInfo {
          perAttemptRecvTimeout);

 * Licensed under the Apache License, Version 2.0 (the "License");
      checkArgument(
      timeoutNanos = ServiceConfigUtil.getTimeoutFromMethodConfig(methodConfig);

  static ManagedChannelServiceConfig empty() {
      int maxAttempts = checkNotNull(

    @Override
    for (Map<String, ?> methodConfig : methodConfigs) {
      for (Map<String, ?> name : nameList) {
          // Method scoped config

  Map<String, ?> getHealthCheckingConfig() {
          methodConfig, retryEnabled, maxRetryAttemptsLimit, maxHedgedAttemptsLimit);
          "maxAttempts cannot be empty");
  ManagedChannelServiceConfig(
