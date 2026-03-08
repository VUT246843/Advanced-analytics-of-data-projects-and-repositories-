    ConfigOrError configOrError =
  public void parseLoadBalancingConfig_ringCapCanBeLowered() throws IOException {
import io.grpc.xds.RingHashOptions;
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
  public void parseLoadBalancingConfig_invalid_minGreaterThanMax() throws IOException {
    ConfigOrError configOrError =
        return;
    assertThat(configOrError.getConfig()).isNotNull();

        .isEqualTo("Invalid 'minRingSize'/'maxRingSize'");
  public void parseLoadBalancingConfig_requestHashHeaderSetWhenEnvVarSet() throws IOException {
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));


    String lbConfig =

import io.grpc.Status.Code;
  }
    assertThat(configOrError.getConfig()).isNotNull();
@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and
          provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
        String.format(
          throw new AssertionError(e);
      assertThat(config.toString()).contains("requestHashHeader=dummy-hash");
    assertThat(configOrError.getError()).isNotNull();
    System.setProperty(GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY, "true");
    String lbConfig =
    assertThat(config.maxRingSize).isEqualTo(RingHashOptions.MAX_RING_SIZE_CAP);
    assertThat(config.maxRingSize).isEqualTo(1);
  }
 * limitations under the License.
 *
      assertThat(config.requestHashHeader).isEqualTo("dummy-hash");
      RingHashConfig config = (RingHashConfig) configOrError.getConfig();
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
import org.junit.runner.RunWith;

        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));

    ConfigOrError configOrError =
    long ringSize = RingHashOptions.MAX_RING_SIZE_CAP + 1;
        String.format(
 * Copyright 2021 The gRPC Authors

  @Test
      assertThat(config.maxRingSize).isEqualTo(100L);
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
      String lbConfig = "{\"minRingSize\" : 10, \"maxRingSize\" : 100}";
import static org.mockito.Mockito.mock;
      assertThat(config.toString()).contains("minRingSize=10");
    assertThat(provider.newLoadBalancer(helper))
  }

    String lbConfig =
  @Test
          provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void parseLoadBalancingConfig_missingRingSize_useDefaults() throws IOException {
import static org.mockito.Mockito.when;
  }
        .isEqualTo("Invalid 'minRingSize'/'maxRingSize'");
  }
      assertThat(configOrError.getConfig()).isNotNull();
      assertThat(config.requestHashHeader).isEmpty();
      }
 * You may obtain a copy of the License at
    assertThat(config.requestHashHeader).isEmpty();
  public void parseLoadBalancingConfig_valid() throws IOException {
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
    fail("RingHashLoadBalancerProvider not registered");
  public void providesLoadBalancer() {
  private static final String AUTHORITY = "foo.googleapis.com";
import io.grpc.internal.JsonParser;
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(config.maxRingSize).isEqualTo(RingHashLoadBalancerProvider.DEFAULT_MAX_RING_SIZE);
 * Unless required by applicable law or agreed to in writing, software
    // Reset to avoid affecting subsequent test cases
        .isEqualTo("Invalid 'minRingSize'/'maxRingSize'");
    assertThat(configOrError.getError().getDescription())
    assertThat(configOrError.getError()).isNotNull();
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(config.minRingSize).isEqualTo(RingHashLoadBalancerProvider.DEFAULT_MIN_RING_SIZE);
      new UncaughtExceptionHandler() {
  @Test
      if (current instanceof RingHashLoadBalancerProvider) {
    }
    RingHashOptions.setRingSizeCap(1);
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(configOrError.getConfig()).isNotNull();
    String lbConfig = "{\"minRingSize\" : 0, \"maxRingSize\" : 100}";
import org.junit.Test;
      System.clearProperty(GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY);
        }
  public void parseLoadBalancingConfig_ringCapIsClampedTo8M() throws IOException {
  }
    } finally {
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
 *
  @Test
    assertThat(configOrError.getError().getDescription())
        public void uncaughtException(Thread t, Throwable e) {
      throws IOException {
      assertThat(config.toString()).contains("maxRingSize=100");

      ConfigOrError configOrError =
    ConfigOrError configOrError =

  @Test
import org.junit.runners.JUnit4;
import java.util.Locale;
    ConfigOrError configOrError =
    try {
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.xds.RingHashLoadBalancer.RingHashConfig;
  }
  private final RingHashLoadBalancerProvider provider = new RingHashLoadBalancerProvider();
      });
    assertThat(config.requestHashHeader).isEmpty();
    assertThat(configOrError.getConfig()).isNotNull();
    for (LoadBalancerProvider current : InternalServiceProviders.getCandidatesViaServiceLoader(
import io.grpc.NameResolver.ConfigOrError;
  }
  @Test
    RingHashOptions.setRingSizeCap(RingHashOptions.DEFAULT_RING_SIZE_CAP);
  public void provided() {
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
  public void parseLoadBalancingConfig_minRingSizeGreaterThanMaxRingSize() throws IOException {
            Locale.US, "{\"minRingSize\" : %d, \"maxRingSize\" : %d}", ringSize, ringSize);
  @Test
/*
    assertThat(config.minRingSize).isEqualTo(1);
  @Test
  public void parseLoadBalancingConfig_zeroMinRingSize() throws IOException {
    ConfigOrError configOrError =
 *
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
  @Test
    assertThat(config.minRingSize).isEqualTo(1);
          "{\"minRingSize\" : 10, \"maxRingSize\" : 100, \"requestHashHeader\" : \"dummy-hash\"}";
  }
  public void parseLoadBalancingConfig_requestHashHeaderUnsetWhenEnvVarSet_useDefaults()
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
      assertThat(config.maxRingSize).isEqualTo(100L);
        .isEqualTo("Invalid 'minRingSize'/'maxRingSize'");
import static com.google.common.truth.Truth.assertThat;
    assertThat(config.requestHashHeader).isEmpty();
      throws IOException {

    when(helper.getSynchronizationContext()).thenReturn(syncContext);
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    String lbConfig =
  @Test
    assertThat(configOrError.getError().getDescription())
import io.grpc.SynchronizationContext;
    String lbConfig = "{\"minRingSize\" : 100, \"maxRingSize\" : 10}";

  @Test
    }
    RingHashOptions.setRingSizeCap(RingHashOptions.DEFAULT_RING_SIZE_CAP);
import static org.junit.Assert.fail;
  }

    assertThat(config.minRingSize).isEqualTo(10L);
    long ringSize = 2;
    assertThat(config.requestHashHeader).isEmpty();
import io.grpc.LoadBalancerProvider;
    assertThat(configOrError.getError().getDescription())

 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
public class RingHashLoadBalancerProviderTest {
    when(helper.getAuthority()).thenReturn(AUTHORITY);
  }
    long ringSize = RingHashOptions.MAX_RING_SIZE_CAP + 1;
    assertThat(config.minRingSize).isEqualTo(10);
      "GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY";
            Locale.US, "{\"minRingSize\" : %d, \"maxRingSize\" : %d}", ringSize, ringSize);
        String.format(Locale.US, "{\"minRingSize\" : 10, \"maxRingSize\" : %d}", ringSize);
      String lbConfig =
      System.clearProperty(GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY);
    ConfigOrError configOrError =
    assertThat(configOrError.getError().getCode()).isEqualTo(Code.UNAVAILABLE);
    // Reset to avoid affecting subsequent test cases


    assertThat(configOrError.getError().getCode()).isEqualTo(Code.UNAVAILABLE);
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(config.minRingSize).isEqualTo(RingHashOptions.MAX_RING_SIZE_CAP);
  }
  private final SynchronizationContext syncContext = new SynchronizationContext(

      RingHashConfig config = (RingHashConfig) configOrError.getConfig();
  public void parseLoadBalancingConfig_ringCapCanBeRaised() throws IOException {
  }
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    long ringSize = 2;
import java.io.IOException;
import io.grpc.LoadBalancer.Helper;
    long ringSize = RingHashOptions.MAX_RING_SIZE_CAP;
    System.setProperty(GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY, "true");
    ConfigOrError configOrError =
        String.format(
    assertThat(config.maxRingSize).isEqualTo(1);
package io.grpc.xds;
    assertThat(config.minRingSize).isEqualTo(RingHashOptions.MAX_RING_SIZE_CAP);
    }
  @SuppressWarnings("unchecked")
    assertThat(configOrError.getError().getCode()).isEqualTo(Code.UNAVAILABLE);
  }
  @Test
    assertThat(config.minRingSize).isEqualTo(10L);
      assertThat(configOrError.getConfig()).isNotNull();
    RingHashOptions.setRingSizeCap(0);
    assertThat(configOrError.getConfig()).isNotNull();
      assertThat(config.minRingSize).isEqualTo(10L);
    ConfigOrError configOrError =
        LoadBalancerProvider.class, getClass().getClassLoader())) {
    assertThat(configOrError.getConfig()).isNotNull();
    ConfigOrError configOrError =
        @Override

  private static final String GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY =
import io.grpc.InternalServiceProviders;
  @Test
 */
  public void parseLoadBalancingConfig_ringTooLargeUsesCap() throws IOException {

/** Unit tests for {@link RingHashLoadBalancerProvider}. */

  public void parseLoadBalancingConfig_invalid_negativeSize() throws IOException {
    RingHashConfig config = (RingHashConfig) configOrError.getConfig();
    Helper helper = mock(Helper.class);
    assertThat(config.maxRingSize).isEqualTo(RingHashOptions.DEFAULT_RING_SIZE_CAP);
  @Test
        String.format(
    String lbConfig = "{\"minRingSize\" : 1000, \"maxRingSize\" : 100}";
    ConfigOrError configOrError =
      ConfigOrError configOrError =
    assertThat(config.maxRingSize).isEqualTo(100L);
    // Reset to avoid affecting subsequent test cases
    assertThat(config.maxRingSize).isEqualTo(RingHashOptions.MAX_RING_SIZE_CAP);
    String lbConfig = "{\"minRingSize\" : 10, \"maxRingSize\" : 100}";
    String lbConfig =
      assertThat(config.minRingSize).isEqualTo(10L);
 * you may not use this file except in compliance with the License.
    return (Map<String, ?>) JsonParser.parse(json);
    assertThat(config.requestHashHeader).isEmpty();
    RingHashOptions.setRingSizeCap(RingHashOptions.MAX_RING_SIZE_CAP + 1);
        .isInstanceOf(RingHashLoadBalancer.class);
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));
    assertThat(configOrError.getConfig()).isNotNull();
    assertThat(configOrError.getError()).isNotNull();
  public void parseLoadBalancingConfig_requestHashHeaderIgnoredWhenEnvVarNotSet()
import java.util.Map;
    try {
        "{\"minRingSize\" : 10, \"maxRingSize\" : 100, \"requestHashHeader\" : \"dummy-hash\"}";
    assertThat(config.requestHashHeader).isEmpty();

 *     http://www.apache.org/licenses/LICENSE-2.0
            Locale.US, "{\"minRingSize\" : %d, \"maxRingSize\" : %d}", ringSize, ringSize);
            Locale.US, "{\"minRingSize\" : %d, \"maxRingSize\" : %d}", ringSize, ringSize);
    RingHashOptions.setRingSizeCap(RingHashOptions.MAX_RING_SIZE_CAP);
        provider.parseLoadBalancingPolicyConfig(parseJsonObject(lbConfig));

    // Reset to avoid affecting subsequent test cases
    assertThat(configOrError.getError()).isNotNull();
    assertThat(config.requestHashHeader).isEmpty();
    assertThat(config.requestHashHeader).isEmpty();
  public void parseLoadBalancingConfig_ringCapLowerLimitIs1() throws IOException {
    RingHashOptions.setRingSizeCap(RingHashOptions.DEFAULT_RING_SIZE_CAP);
  private static Map<String, ?> parseJsonObject(String json) throws IOException {
    String lbConfig = "{}";
import java.lang.Thread.UncaughtExceptionHandler;
    assertThat(configOrError.getError().getCode()).isEqualTo(Code.UNAVAILABLE);
    String lbConfig = "{\"minRingSize\" : -10}";
    assertThat(config.maxRingSize).isEqualTo(100L);
    RingHashOptions.setRingSizeCap(RingHashOptions.DEFAULT_RING_SIZE_CAP);
  }
  @Test
}
    ConfigOrError configOrError =
    } finally {
    assertThat(configOrError.getConfig()).isNotNull();
    String lbConfig =
