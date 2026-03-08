 * You may obtain a copy of the License at

      if (current instanceof LeastRequestLoadBalancerProvider) {
    ConfigOrError configOrError =
  private final LeastRequestLoadBalancerProvider provider = new LeastRequestLoadBalancerProvider();
          throw new AssertionError(e);

}
        public void uncaughtException(Thread t, Throwable e) {
  public void parseLoadBalancingConfig_invalid_tooSmallSize() throws IOException {
import org.junit.Test;
    fail("LeastRequestLoadBalancerProvider not registered");
  }
import io.grpc.xds.LeastRequestLoadBalancer.LeastRequestConfig;
        .isInstanceOf(LeastRequestLoadBalancer.class);
    String lbConfig = "{\"choiceCount\" : -10}";

  public void providesLoadBalancer() {
  public void parseLoadBalancingConfig_invalidInteger() throws IOException {

import io.grpc.LoadBalancer.Helper;
        LoadBalancerProvider.class, getClass().getClassLoader())) {
import io.grpc.NameResolver.ConfigOrError;
  }
  }
 *
    for (LoadBalancerProvider current : InternalServiceProviders.getCandidatesViaServiceLoader(
  @Test
 *
    Map<String, ?> lbConfig = parseJsonObject("{\"choiceCount\" : \"NaN\"}");
import io.grpc.SynchronizationContext;
      }

    assertThat(config.choiceCount).isEqualTo(LeastRequestLoadBalancerProvider.MAX_CHOICE_COUNT);
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
  public void parseLoadBalancingConfig_choiceCountCappedAtMax() throws IOException {
  private static Map<String, ?> parseJsonObject(String json) throws IOException {
    assertThat(config.choiceCount)
    assertThat(configOrError.getError()).isNotNull();
    assertThat(configOrError.getError().getCode()).isEqualTo(Code.UNAVAILABLE);
  @Test
  public void parseLoadBalancingConfig_valid() throws IOException {
 * limitations under the License.
  }
    assertThat(configOrError.getError()).isNotNull();
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(configOrError.getError().getCode()).isEqualTo(Code.UNAVAILABLE);
 * distributed under the License is distributed on an "AS IS" BASIS,
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(config.choiceCount).isEqualTo(3);
    LeastRequestConfig config = (LeastRequestConfig) configOrError.getConfig();
    String lbConfig = "{\"choiceCount\" : 11}";
    ConfigOrError configOrError =
  }
  @Test
import io.grpc.Status.Code;

package io.grpc.xds;
    assertThat(configOrError.getError()).isNotNull();



import static org.junit.Assert.fail;
@RunWith(JUnit4.class)
import static org.mockito.Mockito.when;
        provider.parseLoadBalancingPolicyConfig(lbConfig);
import org.junit.runners.JUnit4;
 *
      });
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void provided() {
        .isEqualTo(LeastRequestLoadBalancerProvider.DEFAULT_CHOICE_COUNT);
  }
import static org.mockito.Mockito.mock;

    ConfigOrError configOrError =
/*
 */
    assertThat(configOrError.getConfig()).isNotNull();
    }
  @Test
        @Override
  @Test
    ConfigOrError configOrError =

 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
    Helper helper = mock(Helper.class);
public class LeastRequestLoadBalancerProviderTest {
import io.grpc.InternalServiceProviders;
import io.grpc.LoadBalancerProvider;
  @Test
  public void parseLoadBalancingConfig_missingChoiceCount_useDefaults() throws IOException {
 * See the License for the specific language governing permissions and
    assertThat(provider.newLoadBalancer(helper))
 * you may not use this file except in compliance with the License.
 * Copyright 2021 The gRPC Authors
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    LeastRequestConfig config = (LeastRequestConfig) configOrError.getConfig();
    assertThat(configOrError.getError().getDescription())
    when(helper.getAuthority()).thenReturn(AUTHORITY);
        .isEqualTo("Invalid 'choiceCount' in least_request_experimental config");
import java.util.Map;
import java.io.IOException;
  }
    String lbConfig = "{}";
/** Unit tests for {@link LeastRequestLoadBalancerProvider}. */
import org.junit.runner.RunWith;
  }
    ConfigOrError configOrError =
  public void parseLoadBalancingConfig_invalid_negativeSize() throws IOException {
      new Thread.UncaughtExceptionHandler() {
    ConfigOrError configOrError =
  private static final String AUTHORITY = "foo.googleapis.com";
    String lbConfig = "{\"choiceCount\" : 1}";
    when(helper.getSynchronizationContext()).thenReturn(syncContext);
    String lbConfig = "{\"choiceCount\" : 3}";
    assertThat(configOrError.getConfig()).isNotNull();
    assertThat(configOrError.getError().getDescription()).isEqualTo(
import static com.google.common.truth.Truth.assertThat;

    return (Map<String, ?>) JsonParser.parse(json);
        }
  private final SynchronizationContext syncContext = new SynchronizationContext(
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
 * Unless required by applicable law or agreed to in writing, software
  @SuppressWarnings("unchecked")
    LeastRequestConfig config = (LeastRequestConfig) configOrError.getConfig();
        "Failed to parse least_request_experimental LB config: " + lbConfig);
    assertThat(configOrError.getError().getDescription())
import io.grpc.internal.JsonParser;

        .isEqualTo("Invalid 'choiceCount' in least_request_experimental config");
  }

        return;
  @Test
    assertThat(configOrError.getConfig()).isNotNull();
