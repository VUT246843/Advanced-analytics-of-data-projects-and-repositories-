import io.grpc.InternalServiceProviders;
  public void registered() {
        InternalServiceProviders.getCandidatesViaServiceLoader(
import io.grpc.LoadBalancerProvider;
        "{"

    fail("RandomSubsettingLoadBalancerProvider not registered");
        + ", LB policy config={subsetSize=3.0}");
 * limitations under the License.

import static com.google.common.truth.Truth.assertThat;
import io.grpc.LoadBalancer.Helper;
        return;

    Helper helper = mock(Helper.class);
    assertThat(error.getDescription()).isEqualTo(
  }
        .isInstanceOf(RandomSubsettingLoadBalancer.class);
 * Copyright 2025 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
        "UNAVAILABLE: None of [random_policy] specified by Service Config are available.");
  private static Map<String, ?> parseJsonObject(String json) throws IOException {
/*
@RunWith(JUnit4.class)
  @Test
  }
    return (Map<String, ?>) JsonParser.parse(json);
import org.junit.Test;
 */
        + "{subsetSize=3.0, childPolicy=[{random_policy={}}]}");
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
            + "\"childPolicy\" : [{\"round_robin\" : {}}]"
 * You may obtain a copy of the License at
        "UNAVAILABLE: No child LB config specified");

    for (LoadBalancerProvider current :
  }
    assertThat(error.getDescription()).isEqualTo(
import java.io.IOException;

        provider.parseLoadBalancingPolicyConfig(parseJsonObject(invalidChildPolicyConfig));
}
        .isEqualTo(
    assertThat(configOrError.getError().toString())
import static org.junit.Assert.fail;
  }
    ConfigOrError configOrError =
        "Failed to parse child in random_subsetting_experimental"

import org.junit.runners.JUnit4;

    assertThat(configOrError.getError()).isNotNull();
 * Licensed under the Apache License, Version 2.0 (the "License");
    String validConfig =
import io.grpc.internal.JsonParser;
  @Test
    assertThat(configOrError.getError()).isNotNull();
        "Failed to parse child in random_subsetting_experimental, LB policy config="
    RandomSubsettingLoadBalancerConfig actualConfig =
  @SuppressWarnings("unchecked")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(error.getCause().getMessage()).isEqualTo(
 *
            + "\"subsetSize\": 3, "
  }
            LoadBalancerProvider.class, getClass().getClassLoader())) {
    assertThat(actualConfig.subsetSize).isEqualTo(3);
  @Test
                .toString());
    ConfigOrError configOrError =
      }

 * you may not use this file except in compliance with the License.
            Status.UNAVAILABLE
import io.grpc.Status;

import org.junit.runner.RunWith;

        (RandomSubsettingLoadBalancerConfig) configOrError.getConfig();
    assertThat(error.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
 * distributed under the License is distributed on an "AS IS" BASIS,
        actualConfig.childConfig).getPolicyName()).isEqualTo("round_robin");
    assertThat(GracefulSwitchLoadBalancerAccessor.getChildProvider(
  public void providesLoadBalancer() {
    ConfigOrError configOrError =
    assertThat(error.getCause().getMessage()).contains(
  public void parseConfigReturnsErrorWhenChildPolicyMissing() throws IOException {
import static org.mockito.Mockito.mock;
            + "}";
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(validConfig));
import io.grpc.util.RandomSubsettingLoadBalancer.RandomSubsettingLoadBalancerConfig;
  }
  public void parseConfigReturnsErrorWhenChildPolicyInvalid() throws IOException {
  }
            + "\"subsetSize\": 3, "
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(emptyConfig));
  @Test

    assertThat(error.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  private final RandomSubsettingLoadBalancerProvider provider =
 *
    }
    assertThat(configOrError.getError()).isNotNull();


        "{"
      new RandomSubsettingLoadBalancerProvider();
package io.grpc.util;
            + "\"childPolicy\" : [{\"random_policy\" : {}}]"
                .withDescription(
                    "Subset size missing in random_subsetting_experimental, LB policy config={}")
    assertThat(configOrError.getConfig()).isNotNull();
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(missingChildPolicyConfig));
    Status error = configOrError.getError();

  @Test
    Status error = configOrError.getError();
  public void parseConfigRequiresSubsetSize() throws IOException {
import io.grpc.NameResolver.ConfigOrError;
    ConfigOrError configOrError =

    assertThat(provider.newLoadBalancer(helper))

    String emptyConfig = "{}";
 * See the License for the specific language governing permissions and
public class RandomSubsettingLoadBalancerProviderTest {
    String invalidChildPolicyConfig =

  public void parseValidConfig() throws IOException {
  @Test
            + "}";
import java.util.Map;
      if (current instanceof RandomSubsettingLoadBalancerProvider) {
    String missingChildPolicyConfig = "{\"subsetSize\": 3}";
