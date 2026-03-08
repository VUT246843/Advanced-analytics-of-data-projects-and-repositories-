        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
  // TODO(zdapeng): disallow zero perAttemptRecvTimeout if hedging is not enabled once we support
    assertThat(methodInfo.retryPolicy).isNull();
        new PickSubchannelArgsImpl(
  }
        "name", ImmutableList.of(ImmutableMap.of()), "retryPolicy", retryPolicy);
        .buildOrThrow();
        .put("backoffMultiplier", 1.5D)
    Map<String, ?> name2 = ImmutableMap.of("service", "service", "method", "method");
    try {
  }
    assertThat(methodInfo.timeoutNanos).isEqualTo(MILLISECONDS.toNanos(4321));
        .isEqualTo(MILLISECONDS.toNanos(2500));
    assertThat(methodInfo.timeoutNanos).isEqualTo(MILLISECONDS.toNanos(1234));
                + "{\"serviceName\": \"COVID-19\", "
    assertThat(methodInfo.retryPolicy).isNull();
  @Test
    assertThat(ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, true, 5, 5, null))
    Map<String, ?> rawServiceConfig =
    Map<String, ?> name1 = ImmutableMap.of("service", "service", "method", "method");
        .build();
    MethodDescriptor<?, ?> method = methodForName("service1", "method1");
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  }
    Map<String, ?> methodConfig = ImmutableMap.of(
        "timeout", "1.234s",
import static com.google.common.truth.Truth.assertThat;
        .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
    MethodInfo methodInfoFromDefaultConfigSelector =
        .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
import static io.grpc.MethodDescriptor.MethodType.UNARY;
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    ManagedChannelServiceConfig mcsc =
        .put("retryableStatusCodes", ImmutableList.of())
    assertThat(e).hasMessageThat().isEqualTo("missing service name for method method1");
  @Test
        () -> ManagedChannelServiceConfig.fromServiceConfig(serviceConfig, true, 3, 4, null));
 * You may obtain a copy of the License at
import static io.grpc.Status.Code.UNAVAILABLE;
        .buildOrThrow();
    ManagedChannelServiceConfig mcsc =
  @Test
  public void retryConfig_PerAttemptRecvTimeoutUnsetAllowedIfRetryableStatusCodesNonempty() {

  //   hedge_on_per_try_timeout.

        () -> ManagedChannelServiceConfig.fromServiceConfig(serviceConfig, true, 3, 4, null));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runners.JUnit4;

    assertThat(e).hasMessageThat().isEqualTo("Duplicate service service");

 *
import org.junit.Test;
 *     http://www.apache.org/licenses/LICENSE-2.0
        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig1, methodConfig2));
        () -> ManagedChannelServiceConfig.fromServiceConfig(serviceConfig, true, 3, 4, null));
        ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, false, 0, 0, null);
        .put("perAttemptRecvTimeout", "0s")
  }
    assertThat(mcsc.getHealthCheckingConfig()).isNull();
        () -> ManagedChannelServiceConfig.fromServiceConfig(serviceConfig, true, 3, 4, null));
        parseConfig(
        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
    Map<String, ?> serviceConfig =
            .put("backoffMultiplier", 1.5D)
  public void retryConfig_emptyRetriableStatusCodesAllowedWithPerAttemptRecvTimeoutGiven() {
        .put("backoffMultiplier", 1.5D)
        .put("retryableStatusCodes", ImmutableList.of())
                + "\"description\": \"I can't visit korea, because of you\"}}");
  @Test

@RunWith(JUnit4.class)

    Map<String, ?> name1 = ImmutableMap.of("service", "service1", "method", "method1");

    InternalConfigSelector configSelector = serviceConfig.getDefaultConfigSelector();
import io.grpc.Metadata;
    Map<String, ?> name1 = ImmutableMap.of("service", "service");
import java.util.Map;
            .put("retryableStatusCodes", ImmutableList.of("UNAVAILABLE"))
    Map<String, ?> methodConfig = ImmutableMap.of(
        .put("maxAttempts", 3.0D)
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void createManagedChannelServiceConfig_failsOnMethodNameWithEmptyServiceName() {
  public void createManagedChannelServiceConfig_failsOnDuplicateServiceMultipleConfig() {
        ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, false, 0, 0, null);
    Map<String, ?> methodConfig = ImmutableMap.of(
        .isNotNull();
  }
  public void retryConfig_emptyRetriableStatusCodesNotAllowedWithPerAttemptRecvTimeoutUnset() {
  @Test

        ManagedChannelServiceConfig
      ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, true, 5, 5, null);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,

import com.google.common.collect.ImmutableMap;
    Map<String, ?> methodConfig = ImmutableMap.of("name", ImmutableList.of(name1, name2));
    Map<String, ?> methodConfig = ImmutableMap.of("name", ImmutableList.of(name));
 * limitations under the License.

 *
import io.grpc.testing.TestMethodDescriptors;
    assertThat(methodInfo.retryPolicy).isNull();
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
 */
    serviceConfig =
  @Test
import static org.junit.Assert.fail;
  @Test
    Map<String, ?> retryPolicy = ImmutableMap.<String, Object>builder()
  public void createManagedChannelServiceConfig_failsOnDuplicateService() {
    assertThat(methodInfoFromDefaultConfigSelector)
  @Test
        .setFullMethodName(service + "/" + method)
  public void createManagedChannelServiceConfig_failsOnDuplicateMethod() {
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
/*
    assertThat(e).hasMessageThat().isEqualTo("missing service name for method method1");
    Map<String, ?> serviceConfig = ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
  }
    assertThat(healthCheckingConfig).isNotNull();
    Map<String, ?> retryPolicy = ImmutableMap.<String, Object>builder()
 * you may not use this file except in compliance with the License.
            .put("maxBackoff", "10s")
      assertThat(e).hasMessageThat().contains(
        .put("maxAttempts", 3.0D)
    Map<String, ?> name2 = ImmutableMap.of("service", "service");
    Map<String, ?> rawServiceConfig =
package io.grpc.internal;
import io.grpc.InternalConfigSelector;
  public void createManagedChannelServiceConfig_failsOnMissingServiceName() {


    assertThat(methodInfo.retryPolicy.maxAttempts).isEqualTo(2);
    Map<String, ?> methodConfig = ImmutableMap.of("name", ImmutableList.of(name1, name2));
            .buildOrThrow());
        .containsExactly(
    ManagedChannelServiceConfig serviceConfig =
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.CallOptions;
        .put("initialBackoff", "1s")
    } catch (IllegalArgumentException e) {

    Map<String, ?> methodConfig = ImmutableMap.of(
        .setType(UNARY)
    assertThat(methodInfo.timeoutNanos).isEqualTo(MILLISECONDS.toNanos(4321));
    assertThat(methodInfo.retryPolicy.perAttemptRecvTimeoutNanos)
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(methodInfo.retryPolicy.retryableStatusCodes).containsExactly(UNAVAILABLE);
          "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
    Map<String, ?> methodConfig = ImmutableMap.of("name", ImmutableList.of(name));
        "name", ImmutableList.of(name), "timeout", "1.234s");
            .fromServiceConfig(Collections.<String, Object>emptyMap(), true, 3, 4, null);
    Map<String, ?> retryPolicy = ImmutableMap.<String, Object>builder()
        .buildOrThrow();
  private static Map<String, Object> parseConfig(String json) throws Exception {
    ManagedChannelServiceConfig serviceConfig =
        .put("maxBackoff", "10s")

        "timeout", "4.321s");
    assertThat(e).hasMessageThat().isEqualTo("Duplicate service service");
    Map<String, ?> rawServiceConfig =
    Map<String, ?> serviceConfig = ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
  public void managedChannelServiceConfig_shouldHandleNoHealthCheckingConfig() throws Exception {
    Map<String, ?> name1 = ImmutableMap.of("service", "service");
import static java.util.concurrent.TimeUnit.MILLISECONDS;
    Map<String, ?> name = ImmutableMap.of("method", "method");
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    Map<String, ?> name = ImmutableMap.of("service", "", "method", "method1");
        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
  }
    Result result = configSelector.selectConfig(

}
import io.grpc.MethodDescriptor;
    Map<String, ?> defaultMethodConfig = ImmutableMap.of(
        .isNotNull();
  @Test
    return MethodDescriptor.<Void, Void>newBuilder()

    assertThat(methodInfo.timeoutNanos).isEqualTo(MILLISECONDS.toNanos(1234));
        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
        ((ManagedChannelServiceConfig) result.getConfig()).getMethodConfig(method);
    assertThat(ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, true, 5, 5, null))
        .put("maxBackoff", "10s")
  // For now we allow perAttemptRecvTimeout being zero although it does not make sense.
        () -> ManagedChannelServiceConfig.fromServiceConfig(serviceConfig, true, 3, 4, null));
    Map<String, ?> name = ImmutableMap.of("method", "method1");
    Map<String, ?> serviceConfig = ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
  }
            .put("maxAttempts", 3.0D)
    assertThat(methodInfo.retryPolicy).isNull();
            "serviceName", "COVID-19", "description", "I can't visit korea, because of you");
        "name", ImmutableList.of(ImmutableMap.of()), "retryPolicy", retryPolicy);
 * See the License for the specific language governing permissions and
    Map<String, ?> healthCheckingConfig = mcsc.getHealthCheckingConfig();
  }

    // retry enabled

  }
 *
    assertThat(methodInfo.timeoutNanos).isEqualTo(MILLISECONDS.toNanos(1234));
        "name", ImmutableList.of(ImmutableMap.of()),
    Map<String, ?> rawServiceConfig =
  @Test
    Map<String, ?> rawServiceConfig =
    methodInfo = serviceConfig.getMethodConfig(methodForName("service2", "methodX"));


    MethodInfo methodInfo = serviceConfig.getMethodConfig(methodForName("service1", "method1"));

    methodInfo = serviceConfig.getMethodConfig(methodForName("service1", "methodX"));
    methodInfo = serviceConfig.getMethodConfig(methodForName("service1", "methodX"));
  @Test
    Map<String, ?> name2 = ImmutableMap.of("service", "service2");
    Map<String, ?> methodConfig = ImmutableMap.of(

        .put("maxAttempts", 3.0D)
        .isNotNull();
    assertThat(e).hasMessageThat().isEqualTo("missing service name for method method");
  }
import com.google.common.collect.ImmutableList;
      fail("The expected IllegalArgumentException is not thrown");
        ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, true, 3, 4, null);
  @Test
        .put("retryableStatusCodes", ImmutableList.of("UNAVAILABLE"))
  }
        ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, true, 2, 0, null);
  }
        .put("perAttemptRecvTimeout", "2.5s")
    Map<String, ?> methodConfig = ImmutableMap.of(
        .put("maxBackoff", "10s")
    assertThat(e).hasMessageThat().isEqualTo("Duplicate method name service/method");
        ImmutableMap.builder()
        .put("retryableStatusCodes", ImmutableList.of())
        .put("backoffMultiplier", 1.5D)
  @SuppressWarnings("unchecked")
        .put("initialBackoff", "1s")
    Map<String, ?> retryPolicy = ImmutableMap.<String, Object>builder()
        ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig, defaultMethodConfig));
  }
  public void createManagedChannelServiceConfig_failsOnMethodNameWithoutServiceName() {
    // retry disabled

    Map<String, ?> rawServiceConfig =
    Map<String, ?> serviceConfig = ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));

    assertThat(healthCheckingConfig)
  }
        .put("maxAttempts", 3.0D)

    methodInfo = serviceConfig.getMethodConfig(methodForName("service1", "method1"));
  public void retryConfig_AllowPerAttemptRecvTimeoutZero() {
        "name", ImmutableList.of(ImmutableMap.of()), "retryPolicy", retryPolicy);
import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;

    Map<String, ?> rawServiceConfig =
  public void managedChannelServiceConfig_shouldParseHealthCheckingConfig() throws Exception {
        .put("initialBackoff", "1s")
import io.grpc.LoadBalancer.PickDetailsConsumer;
    Map<String, ?> methodConfig = ImmutableMap.of("name", ImmutableList.of(name));
    }

  public void getDefaultConfigSelectorFromConfig() {
        "retryPolicy",
    Map<String, ?> methodConfig2 = ImmutableMap.of("name", ImmutableList.of(name2));
    return (Map<String, Object>) JsonParser.parse(json);
    Map<String, ?> serviceConfig = ImmutableMap.of("methodConfig", ImmutableList.of(methodConfig));
            .put("perAttemptRecvTimeout", "2.5s")
  private static MethodDescriptor<?, ?> methodForName(String service, String method) {
        .put("maxBackoff", "10s")
  public void managedChannelServiceConfig_parseMethodConfig() {
            .put("initialBackoff", "1s")
import java.util.Collections;

    Map<String, ?> methodConfig1 = ImmutableMap.of("name", ImmutableList.of(name1));
 * Copyright 2020 The gRPC Authors
        .buildOrThrow();
  }
public class ManagedChannelServiceConfigTest {
        .put("initialBackoff", "1s")
        "name", ImmutableList.of(name1, name2),
import io.grpc.InternalConfigSelector.Result;
    Map<String, ?> name2 = ImmutableMap.of("service", "service");
import org.junit.runner.RunWith;
        () -> ManagedChannelServiceConfig.fromServiceConfig(serviceConfig, true, 3, 4, null));

        "name", ImmutableList.of(ImmutableMap.of()), "retryPolicy", retryPolicy);
    assertThat(ManagedChannelServiceConfig.fromServiceConfig(rawServiceConfig, true, 5, 5, null))
        .isEqualTo(serviceConfig.getMethodConfig(method));
            method, new Metadata(), CallOptions.DEFAULT, new PickDetailsConsumer() {}));
    Map<String, ?> name = ImmutableMap.of("service", "service1", "method", "method1");
  @Test
  @Test
            "{\"healthCheckConfig\": "
        .put("backoffMultiplier", 1.5D)
import static org.junit.Assert.assertThrows;
