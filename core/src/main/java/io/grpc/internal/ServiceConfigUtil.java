
    public Map<String, ?> getRawConfigValue() {
      } else {
import static com.google.common.base.Preconditions.checkState;
 * Helper utility to work with service configs.
  }
    EnumSet<Status.Code> codes = EnumSet.noneOf(Status.Code.class);
    public String toString() {
        // between 0 and maxTokens.
        // Service name to use in the health-checking request.
  }

        }
  @Nullable
          "There are " + lbConfig.size() + " fields in a LoadBalancingConfig object. Exactly one"
      if (o instanceof LbConfig) {
 * Copyright 2018 The gRPC Authors
    }
      }
          .toString();
  /**

    }
    Set<Status.Code> codes = getListOfStatusCodesAsSet(retryPolicy, retryableStatusCodesKey);
    /* schema as follows

 * Unless required by applicable law or agreed to in writing, software
  static Map<String, ?> getHedgingPolicyFromMethodConfig(Map<String, ?> methodConfig) {
    return JsonUtil.getStringAsDuration(methodConfig, "timeout");
    return JsonUtil.getStringAsDuration(hedgingPolicy, "hedgingDelay");
    }
import static com.google.common.base.Verify.verify;
  @Nullable
   */
      return provider;
  /**

        {"round_robin": {}}
    */

  public static ConfigOrError selectLbPolicyFromList(
    @Override
   * for that policy.
    }
    if (serviceConfig == null) {
import io.grpc.internal.RetriableStream.Throttle;
    }
import io.grpc.LoadBalancerRegistry;
  }
  static List<Map<String, ?>> getNameListFromMethodConfig(

  public static LbConfig unwrapLoadBalancingConfig(Map<String, ?> lbConfig) {
  @Nullable
  }
        if (!policiesTried.isEmpty()) {
    @Override

  }
   * Returns the number of nanoseconds of timeout for the given method config.
  }

          .add("policyName", policyName)
   */
 */

import com.google.common.base.MoreObjects;
      Map<String, ?> serviceConfig) {
    return JsonUtil.getString(healthCheckedServiceConfig, "serviceName");
      return Objects.hashCode(provider, config);
        "serviceName": string
    for (Map<String, ?> rawChildPolicy : list) {

  }
    }

      return MoreObjects.toStringHelper(this)
      Map<String, ?> methodConfig) {
            "Can not convert status code " + status + " to Status.Code, because its type is "

    /* schema as follows
        int codeValue = statusD.intValue();
          }
    @Nullable
    float maxTokens = JsonUtil.getNumberAsDouble(throttling, "maxTokens").floatValue();
import java.util.Map;
      String policy = lbConfig.getPolicyName();
    if (statuses == null) {
import io.grpc.NameResolver.ConfigOrError;
  @Nullable
    }

    private final Map<String, ?> rawConfigValue;
    List<String> policiesTried = new ArrayList<>();
  }
        LoadBalancerProvider provider,
    if (lbConfig.size() != 1) {
  static Long getPerAttemptRecvTimeoutNanosFromRetryPolicy(Map<String, ?> retryPolicy) {
        code = Status.fromCodeValue(codeValue).getCode();
 * you may not use this file except in compliance with the License.
    checkState(tokenRatio > 0f, "tokenRatio should be greater than zero");
      List<LbConfig> lbConfigs, LoadBalancerRegistry lbRegistry) {
    return JsonUtil.getNumberAsInteger(hedgingPolicy, "maxAttempts");
      // No LoadBalancingConfig found.  Fall back to the deprecated LoadBalancingPolicy
            "fallbackPolicy": [...],
    }
 * <p>This class contains helper methods to parse service config JSON values into Java types.
    List<?> statuses = JsonUtil.getList(obj, key);
      lbConfigs.addAll(JsonUtil.getListOfObjects(
   * ServiceConfigUtil.PolicySelection} as its config value.
              Level.FINEST,
        }
   * A LoadBalancingConfig that includes the policy name (the key) and its raw config value (parsed
            "childPolicy": [...],
        policy = policy.toLowerCase(Locale.ROOT);
/**
  static String getServiceFromName(Map<String, ?> name) {
      LoadBalancerProvider provider = lbRegistry.getProvider(policy);
        try {

      if (this == o) {
  /**
  @Nullable
   * (map) with exactly one entry, where the key is the policy name and the value is a config object
    if (serviceConfig.containsKey(loadBalancingConfigKey)) {

    return Collections.unmodifiableList(result);
  private ServiceConfigUtil() {}
    }
   */
  }
import java.util.logging.Level;
      return null;
    checkState(maxTokens > 0f, "maxToken should be greater than zero");
   */
      return null;
  }
import com.google.common.base.VerifyException;
    return new Throttle(maxTokens, tokenRatio);
      ],
   *
 *
  }
 * See the License for the specific language governing permissions and
  }
  /**
    // TODO(dapengzhang0): check if this is null.
        // The amount of tokens to add on each successful RPC. Typically this will
  static Long getInitialBackoffNanosFromRetryPolicy(Map<String, ?> retryPolicy) {
    */
  }
   * Fetches the health-checked service config from service config. {@code null} if can't find one.
    public LoadBalancerProvider getProvider() {
 */
      Map<String, ?> serviceConfig) {
    }
      return Collections.unmodifiableSet(EnumSet.noneOf(Status.Code.class));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import java.util.Collections;

  public static final class LbConfig {
   * Unwrap a LoadBalancingConfig JSON object into a {@link LbConfig}.  The input is a JSON object
    /* schema as follows
   * can't find one.
  }
      "retryThrottling": {
        policiesTried.add(policy);
      return null;
      return false;
  }
  @Nullable
  static List<Map<String, ?>> getMethodConfigFromServiceConfig(
    if (list == null) {
    public boolean equals(Object o) {
          .add("config", config)
import static com.google.common.base.Preconditions.checkNotNull;
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
        }
    return JsonUtil.getBoolean(methodConfig, "waitForReady");
            new PolicySelection(provider, parsedLbPolicyConfig.getConfig()));
        throw new VerifyException(

import io.grpc.LoadBalancerProvider;

        ConfigOrError parsedLbPolicyConfig =
import com.google.common.base.Objects;
    return codes;
  }
      }
  static Integer getMaxAttemptsFromHedgingPolicy(Map<String, ?> hedgingPolicy) {

    @Override
  /**

  }
          .add("rawConfigValue", rawConfigValue)
    {
        Status.UNKNOWN.withDescription(
    return JsonUtil.getString(name, "method");
  static Set<Status.Code> getRetryableStatusCodesFromRetryPolicy(Map<String, ?> retryPolicy) {
    }
    return JsonUtil.getNumberAsInteger(methodConfig, "maxResponseMessageBytes");
        LbConfig other = (LbConfig) o;
    return JsonUtil.getString(name, "service");
        "tokenRatio": number
              "{0} specified by Service Config are not available", policiesTried);
    }
  }
   * JSON).
    verify(!codes.contains(Status.Code.OK), "%s must not contain OK", retryableStatusCodesKey);
import javax.annotation.Nullable;
    @Nullable
package io.grpc.internal;
    return JsonUtil.getObject(methodConfig, "retryPolicy");

  }
    return Collections.unmodifiableSet(codes);
      }
          .add("provider", provider)
          {

 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.EnumSet;
  @Nullable
  }

    private final String policyName;
        // places are supported.
  static Boolean getWaitForReadyFromMethodConfig(Map<String, ?> methodConfig) {
   */

  @Nullable
    public int hashCode() {
      }
 *
      }
        //
    }
        // This field is required and must be greater than zero.
    ArrayList<LbConfig> result = new ArrayList<>();
import java.util.Set;
    return ConfigOrError.fromError(

      "healthCheckConfig": {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    return JsonUtil.getNumberAsInteger(methodConfig, "maxRequestMessageBytes");
  static Map<String, ?> getRetryPolicyFromMethodConfig(Map<String, ?> methodConfig) {
        // This field is required and must be greater than zero. Up to 3 decimal
        "maxTokens": number,
    {
    verify(codes != null, "%s is required in retry policy", retryableStatusCodesKey);
    verify(!codes.contains(Status.Code.OK), "%s must not contain OK", nonFatalStatusCodesKey);
    return JsonUtil.getObject(methodConfig, "hedgingPolicy");
  /**
import java.util.List;
      } else {
  private static Set<Status.Code> getListOfStatusCodesAsSet(Map<String, ?> obj, String key) {
   * @return duration nanoseconds, or {@code null} if it isn't present.
    }
    final Object config;
  @Nullable
  /**
  @VisibleForTesting
    return JsonUtil.getListOfObjects(methodConfig, "name");
  public static List<Map<String, ?>> getLoadBalancingConfigsFromServiceConfig(
    return Collections.unmodifiableList(lbConfigs);
      @Nullable Map<String, ?> healthCheckedServiceConfig) {
      return Objects.hashCode(policyName, rawConfigValue);
    public boolean equals(Object o) {
  @Nullable
          code = Status.Code.valueOf((String) status);
    }
  @Nullable
          && Objects.equal(config, that.config);
          serviceConfig, loadBalancingConfigKey));
    return new LbConfig(key, JsonUtil.getObject(lbConfig, key));
    for (Object status : statuses) {

  @Nullable

        },
        return true;
  }
      }
      return null;
        if (parsedLbPolicyConfig.getError() != null) {
  @Nullable
        // The number of tokens starts at maxTokens. The token_count will always be
    return JsonUtil.getStringAsDuration(retryPolicy, "initialBackoff");
      }
    return JsonUtil.getStringAsDuration(retryPolicy, "maxBackoff");

  private static Set<Status.Code> getStatusCodesFromList(List<?> statuses) {
        Double statusD = (Double) status;
      if (provider == null) {
  static Double getBackoffMultiplierFromRetryPolicy(Map<String, ?> retryPolicy) {
import com.google.common.annotations.VisibleForTesting;

    }
  static Long getTimeoutFromMethodConfig(Map<String, ?> methodConfig) {
import java.util.logging.Logger;
      "loadBalancingConfig": [
    }
          throw new VerifyException("Status code " + status + " is not valid", iae);
    public LbConfig(String policyName, Map<String, ?> rawConfigValue) {
      if (o == null || getClass() != o.getClass()) {
  static Throttle getThrottlePolicy(@Nullable Map<String, ?> serviceConfig) {
      if (policy != null) {
    }
    return JsonUtil.getListOfObjects(serviceConfig, "methodConfig");
        // be some number between 0 and 1, e.g., 0.1.
    @Override
        } catch (IllegalArgumentException iae) {
    if (serviceConfig == null) {

      String policy = JsonUtil.getString(serviceConfig, "loadBalancingPolicy");
  public static final class PolicySelection {
  static Integer getMaxRequestMessageBytesFromMethodConfig(Map<String, ?> methodConfig) {
    public String getPolicyName() {
        lbConfigs.add(fakeConfig);
  @Nullable
    return JsonUtil.getObject(serviceConfig, "healthCheckConfig");
  @Nullable
  public static Map<String, ?> getHealthCheckedService(@Nullable  Map<String, ?> serviceConfig) {
  }
      return null;
          .toString();
    String nonFatalStatusCodesKey = "nonFatalStatusCodes";
    Set<Status.Code> codes = getListOfStatusCodesAsSet(hedgingPolicy, nonFatalStatusCodesKey);
    final LoadBalancerProvider provider;
  static Set<Status.Code> getNonFatalStatusCodesFromHedgingPolicy(Map<String, ?> hedgingPolicy) {

    String loadBalancingConfigKey = "loadBalancingConfig";
      return policyName;
    public PolicySelection(
      PolicySelection that = (PolicySelection) o;
    public String toString() {
    @Override
      return rawConfigValue;


  @Nullable

    if (codes == null) {
    }
    if (throttling == null) {
public final class ServiceConfigUtil {
import java.util.ArrayList;
    List<Map<String, ?>> lbConfigs = new ArrayList<>();
    }
    }
    */
        verify((double) codeValue == statusD, "Status code %s is not integral", status);
  @Nullable

    }

    if (lbConfigs.isEmpty()) {
      codes.add(code);
      result.add(unwrapLoadBalancingConfig(rawChildPolicy));
  }

  }
    public Object getConfig() {

    {
    String key = lbConfig.entrySet().iterator().next().getKey();
      this.policyName = checkNotNull(policyName, "policyName");
    return JsonUtil.getNumberAsDouble(retryPolicy, "backoffMultiplier");
 *
    /** Constructs a PolicySelection with selected LB provider and the deeply parsed LB config. */

      Status.Code code;
                + status.getClass());
            && rawConfigValue.equals(other.rawConfigValue);
    @Override
  /**

    String retryableStatusCodesKey = "retryableStatusCodes";
    return JsonUtil.getStringAsDuration(retryPolicy, "perAttemptRecvTimeout");
    }
    for (LbConfig lbConfig : lbConfigs) {
}
      return Objects.equal(provider, that.provider)
 * limitations under the License.
  }
   */
      "loadBalancingPolicy": "ROUND_ROBIN"  // The deprecated policy key
        return policyName.equals(other.policyName)
      }
        {"xds" :
        return ConfigOrError.fromConfig(
    return codes;
      this.rawConfigValue = checkNotNull(rawConfigValue, "rawConfigValue");
  static String getMethodFromName(Map<String, ?> name) {

    public int hashCode() {
  }
        @Nullable Object config) {


  public static List<LbConfig> unwrapLoadBalancingConfigList(List<Map<String, ?>> list) {
      return MoreObjects.toStringHelper(this)
  @Nullable
          Logger.getLogger(ServiceConfigUtil.class.getName()).log(
    if (healthCheckedServiceConfig == null) {
    Map<String, ?> throttling = JsonUtil.getObject(serviceConfig, "retryThrottling");
  }
      this.provider = checkNotNull(provider, "provider");
      this.config = config;
  }
      } else if (status instanceof String) {
 *
   * Parses and selects a load balancing policy from a non-empty list of raw configs. If selection
    }
   * is successful, the returned ConfigOrError object will include a {@link
   * Given a JSON list of LoadBalancingConfigs, and convert it into a list of LbConfig.
        verify(code.value() == statusD.intValue(), "Status code %s is not valid", status);
        //
      throw new RuntimeException(
 * You may obtain a copy of the License at
      return null;
  @Nullable
import java.util.Locale;
        Map<String, ?> fakeConfig = Collections.singletonMap(policy, Collections.emptyMap());
   * Extracts load balancing configs from a service config.

      if (status instanceof Double) {
  public static String getHealthCheckedServiceName(

  static Long getMaxBackoffNanosFromRetryPolicy(Map<String, ?> retryPolicy) {
  static Integer getMaxAttemptsFromRetryPolicy(Map<String, ?> retryPolicy) {
  }
  static Long getHedgingDelayNanosFromHedgingPolicy(Map<String, ?> hedgingPolicy) {

        return false;
    }
    return getStatusCodesFromList(statuses);
          return parsedLbPolicyConfig;
            provider.parseLoadBalancingPolicyConfig(lbConfig.getRawConfigValue());
            "None of " + policiesTried + " specified by Service Config are available."));
    return JsonUtil.getNumberAsInteger(retryPolicy, "maxAttempts");
   */
        // Convert the policy to a config, so that the caller can handle them in the same way.
    float tokenRatio = JsonUtil.getNumberAsDouble(throttling, "tokenRatio").floatValue();
  @Nullable


   */
          + " is expected. Config=" + lbConfig);
   * Fetches the health-checked service name from health-checked service config. {@code null} if
    }
  static Integer getMaxResponseMessageBytesFromMethodConfig(Map<String, ?> methodConfig) {

      return config;
/*
import io.grpc.Status;

