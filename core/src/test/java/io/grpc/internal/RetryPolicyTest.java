
  public void getThrottle() throws Exception {
 * Copyright 2018 The gRPC Authors
          new RetryPolicy(
      assertTrue(serviceConfigObj instanceof Map);
              ImmutableSet.of(Code.UNAVAILABLE)));
      }
      assertThat(channelServiceConfig.getMethodConfig(method).retryPolicy).isEqualTo(
  @Test
      while ((line = reader.readLine()) != null) {
import io.grpc.internal.RetriableStream.Throttle;
import static org.junit.Assert.assertEquals;
 */
              /* loadBalancingConfig= */ null);
    } finally {
      method = builder.setFullMethodName("SimpleService1/not_exist").build();
      assertThat(channelServiceConfig.getMethodConfig(method).retryPolicy).isEqualTo(
      assertThat(channelServiceConfig.getMethodConfig(method).retryPolicy).isNull();

public class RetryPolicyTest {
      assertTrue(serviceConfigObj instanceof Map);
        reader.close();

      }
 * limitations under the License.
        sb.append(line).append('\n');
      method = builder.setFullMethodName("SimpleService2/not_exist").build();
    }

import io.grpc.testing.TestMethodDescriptors;
          builder.setFullMethodName("SimpleService1/Foo1").build();
              null,
              ImmutableSet.of(Code.UNAVAILABLE, Code.RESOURCE_EXHAUSTED)));

      MethodDescriptor<Void, Void> method =
              4,
      method = builder.setFullMethodName("not_exist/Foo1").build();
    try {
              TimeUnit.MILLISECONDS.toNanos(1000),
              /* maxHedgedAttemptsLimit= */ 3,
      String line;
      assertThat(channelServiceConfig.getMethodConfig(method)).isNull();
              null,
    try {
      if (reader != null) {
        sb.append(line).append('\n');
  }
              /* maxRetryAttemptsLimit= */ 4,
/** Unit tests for RetryPolicy. */
}
    BufferedReader reader = null;
 * See the License for the specific language governing permissions and
              TimeUnit.MILLISECONDS.toNanos(100),
              TimeUnit.MILLISECONDS.toNanos(1000),
/*
import java.io.InputStreamReader;
package io.grpc.internal;
    }
      reader = new BufferedReader(new InputStreamReader(RetryPolicyTest.class.getResourceAsStream(
              serviceConfig,
          "/io/grpc/internal/test_retry_service_config.json"), "UTF-8"));
import java.util.concurrent.TimeUnit;

 * Unless required by applicable law or agreed to in writing, software
              parseDouble("3"),
          ManagedChannelServiceConfig.fromServiceConfig(
          new RetryPolicy(
      reader = new BufferedReader(new InputStreamReader(RetryPolicyTest.class.getResourceAsStream(

              3,
  }
      @SuppressWarnings("unchecked")
              ImmutableSet.of(Code.UNAVAILABLE)));
import org.junit.runners.JUnit4;
      Map<String, ?> serviceConfig = (Map<String, ?>) serviceConfigObj;
      Map<String, ?> serviceConfig = (Map<String, ?>) serviceConfigObj;
      StringBuilder sb = new StringBuilder();
      MethodDescriptor.Builder<Void, Void> builder = TestMethodDescriptors.voidMethod().toBuilder();
import com.google.common.collect.ImmutableSet;
      assertTrue(serviceConfigObj instanceof Map);
      String line;
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at

import static org.junit.Assert.assertTrue;
      assertThat(channelServiceConfig.getMethodConfig(method).retryPolicy).isNull();
      Object serviceConfigObj = JsonParser.parse(sb.toString());
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.Test;
import org.junit.runner.RunWith;

              /* retryEnabled= */ false,
      while ((line = reader.readLine()) != null) {
      @SuppressWarnings("unchecked")
              /* maxHedgedAttemptsLimit= */ 3,
        reader.close();
              4,
      assertEquals(new Throttle(10f, 0.1f), throttle);
 *
import static java.lang.Double.parseDouble;


          "/io/grpc/internal/test_retry_service_config.json"), "UTF-8"));
      reader = new BufferedReader(new InputStreamReader(RetryPolicyTest.class.getResourceAsStream(
      StringBuilder sb = new StringBuilder();
      Throttle throttle = ServiceConfigUtil.getThrottlePolicy(serviceConfig);
import java.io.BufferedReader;
              /* retryEnabled= */ true,
    BufferedReader reader = null;
      String line;
      ManagedChannelServiceConfig channelServiceConfig =
        reader.close();
      if (reader != null) {
              TimeUnit.MILLISECONDS.toNanos(100),
    } finally {
              null,
    } finally {
      Object serviceConfigObj = JsonParser.parse(sb.toString());

  }
import java.util.Map;
              /* maxRetryAttemptsLimit= */ 4,
 *     http://www.apache.org/licenses/LICENSE-2.0

import static com.google.common.truth.Truth.assertThat;
      while ((line = reader.readLine()) != null) {
 *
      Map<String, ?> serviceConfig = (Map<String, ?>) serviceConfigObj;
          new RetryPolicy(
        sb.append(line).append('\n');
              serviceConfig,
@RunWith(JUnit4.class)
      if (reader != null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      Object serviceConfigObj = JsonParser.parse(sb.toString());
              parseDouble("2"),
              /* loadBalancingConfig= */ null);
    try {

      }
      method = builder.setFullMethodName("SimpleService2/Foo2").build();
      ManagedChannelServiceConfig channelServiceConfig =
  @Test
      @SuppressWarnings("unchecked")

import io.grpc.Status.Code;
      StringBuilder sb = new StringBuilder();
  public void getRetryPolicies() throws Exception {
              TimeUnit.MILLISECONDS.toNanos(2100),
    BufferedReader reader = null;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      method = builder.setFullMethodName("SimpleService1/Foo1").build();
      }

  @Test
  public void getRetryPolicies_retryDisabled() throws Exception {
      }
              TimeUnit.MILLISECONDS.toNanos(2200),
      assertThat(channelServiceConfig.getMethodConfig(method).retryPolicy).isEqualTo(
          ManagedChannelServiceConfig.fromServiceConfig(
      MethodDescriptor<Void, Void> method = builder.setFullMethodName("not/exist").build();
      assertThat(channelServiceConfig.getMethodConfig(method)).isNull();

          "/io/grpc/internal/test_retry_service_config.json"), "UTF-8"));
              parseDouble("2"),
import io.grpc.MethodDescriptor;
      }

    }
      MethodDescriptor.Builder<Void, Void> builder = TestMethodDescriptors.voidMethod().toBuilder();
 *
