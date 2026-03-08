      method = builder.setFullMethodName("SimpleService2/not_exist").build();
      }
}
import io.grpc.Status.Code;
/** Unit tests for HedgingPolicy. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Map<String, ?> serviceConfig = (Map<String, ?>) serviceConfigObj;

  public void getRetryPolicies_hedgingDisabled() throws Exception {
              serviceConfig,
              TimeUnit.MILLISECONDS.toNanos(2100),
      @SuppressWarnings("unchecked")

      StringBuilder sb = new StringBuilder();
 * You may obtain a copy of the License at
      assertThat(channelServiceConfig.getMethodConfig(method).hedgingPolicy).isNull();
      assertThat(channelServiceConfig.getMethodConfig(method).hedgingPolicy).isEqualTo(
      @SuppressWarnings("unchecked")
  }
 *
      }
              /* maxRetryAttemptsLimit= */ 3,
      MethodDescriptor<Void, Void> method =
 * Licensed under the Apache License, Version 2.0 (the "License");

              /* maxRetryAttemptsLimit= */ 3,

  @Test
    try {

 *
      method = builder.setFullMethodName("SimpleService1/Foo1").build();
 * Unless required by applicable law or agreed to in writing, software
import java.io.InputStreamReader;


    BufferedReader reader = null;
              3,

    }
 * See the License for the specific language governing permissions and
      method = builder.setFullMethodName("SimpleService2/Foo2").build();
import static org.junit.Assert.assertTrue;
          builder.setFullMethodName("SimpleService1/Foo1").build();
      assertTrue(serviceConfigObj instanceof Map);
      String line;
    }
      assertThat(channelServiceConfig.getMethodConfig(method)).isNull();
    try {
              TimeUnit.MILLISECONDS.toNanos(100),
              ImmutableSet.of(Code.UNAVAILABLE)));
/*
  @Test
      StringBuilder sb = new StringBuilder();
              serviceConfig,
 * you may not use this file except in compliance with the License.
          "/io/grpc/internal/test_hedging_service_config.json"), "UTF-8"));
        reader.close();
        sb.append(line).append('\n');
      assertThat(channelServiceConfig.getMethodConfig(method).hedgingPolicy).isEqualTo(
import com.google.common.collect.ImmutableSet;
package io.grpc.internal;
              ImmutableSet.of(Code.UNAVAILABLE, Code.RESOURCE_EXHAUSTED)));
      Map<String, ?> serviceConfig = (Map<String, ?>) serviceConfigObj;

          ManagedChannelServiceConfig.fromServiceConfig(

 * limitations under the License.
      }
      reader = new BufferedReader(new InputStreamReader(RetryPolicyTest.class.getResourceAsStream(

import io.grpc.MethodDescriptor;
          "/io/grpc/internal/test_hedging_service_config.json"), "UTF-8"));
      Object serviceConfigObj = JsonParser.parse(sb.toString());
              /* maxHedgedAttemptsLimit= */ 4,
      method = builder.setFullMethodName("not_exist/Foo1").build();
      ManagedChannelServiceConfig channelServiceConfig =
import org.junit.Test;
 * distributed under the License is distributed on an "AS IS" BASIS,
public class HedgingPolicyTest {
          ManagedChannelServiceConfig.fromServiceConfig(
  public void getHedgingPolicies() throws Exception {
  }
    BufferedReader reader = null;
      assertThat(channelServiceConfig.getMethodConfig(method).hedgingPolicy).isEqualTo(
      assertThat(channelServiceConfig.getMethodConfig(method).hedgingPolicy).isNull();
      MethodDescriptor<Void, Void> method = builder.setFullMethodName("not/exist").build();
        sb.append(line).append('\n');
              /* maxHedgedAttemptsLimit= */ 4,
      reader = new BufferedReader(new InputStreamReader(RetryPolicyTest.class.getResourceAsStream(
 */
import static com.google.common.truth.Truth.assertThat;
    } finally {
      method = builder.setFullMethodName("SimpleService1/not_exist").build();

      MethodDescriptor.Builder<Void, Void> builder = TestMethodDescriptors.voidMethod().toBuilder();
              4,
              /* retryEnabled= */ true,
      ManagedChannelServiceConfig channelServiceConfig =
      if (reader != null) {
              4,
      while ((line = reader.readLine()) != null) {

              TimeUnit.MILLISECONDS.toNanos(100),
 *
          new HedgingPolicy(
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runner.RunWith;

              /* loadBalancingConfig= */ null);
        reader.close();
import org.junit.runners.JUnit4;
          new HedgingPolicy(
import java.util.Map;

      assertThat(channelServiceConfig.getMethodConfig(method)).isNull();
import java.io.BufferedReader;
      MethodDescriptor.Builder<Void, Void> builder = TestMethodDescriptors.voidMethod().toBuilder();
      Object serviceConfigObj = JsonParser.parse(sb.toString());
 * Copyright 2018 The gRPC Authors
              /* loadBalancingConfig= */ null);
              /* retryEnabled= */ false,
          new HedgingPolicy(
@RunWith(JUnit4.class)
import java.util.concurrent.TimeUnit;
      }
      if (reader != null) {
              ImmutableSet.of(Code.UNAVAILABLE)));
import io.grpc.testing.TestMethodDescriptors;
      String line;
      while ((line = reader.readLine()) != null) {
    } finally {
      assertTrue(serviceConfigObj instanceof Map);
