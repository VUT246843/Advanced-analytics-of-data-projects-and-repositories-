
      ImmutableMap.of("shuffleAddressList", true));
                Any.pack(ClientSideWeightedRoundRobin.newBuilder()
    return ServiceConfigUtil.unwrapLoadBalancingConfig(

  private void assertResourceInvalidExceptionThrown(Cluster cluster, boolean enableLeastRequest,

  private static final String CUSTOM_POLICY_FIELD_KEY = "choiceCount";
  private LbConfig newLbConfig(Cluster cluster, boolean enableLeastRequest)

  private Cluster newCluster(Policy... policies) {

                      Any.pack(ClientSideWeightedRoundRobin.newBuilder()
    LoadBalancerRegistry.getDefaultRegistry().register(CUSTOM_POLICY_PROVIDER);

 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                          .setBlackoutPeriod(Duration.newBuilder().setSeconds(287).build())
  }
        .setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder().addPolicies(CUSTOM_POLICY))
      return;
  @Test


import io.envoyproxy.envoy.config.cluster.v3.Cluster.RingHashLbConfig.HashFunction;
      ImmutableMap.of("blackoutPeriod","287s", "enableOobLoadReport", true,
                    .setMaximumRingSize(UInt64Value.of(RING_HASH_MAX_RING_SIZE))

      throws ResourceInvalidException {
      ImmutableMap.of("childPolicy", ImmutableList.of(
 *
              .setHashFunction(RingHash.HashFunction.XX_HASH).build()))).build();
  }
    public LoadBalancer newLoadBalancer(Helper helper) {
        LoadBalancerConfigFactory.newConfig(cluster, enableLeastRequest));
  @Test

  }
  // to the round_robin that is also provided.
import com.google.protobuf.UInt32Value;
    LoadBalancerRegistry.getDefaultRegistry().register(CUSTOM_POLICY_PROVIDER);
              .setMaximumRingSize(UInt64Value.of(RING_HASH_MAX_RING_SIZE))
  public void leastRequest_legacy() throws ResourceInvalidException {
  @Test
  private static final LbConfig VALID_LEAST_REQUEST_CONFIG = new LbConfig(
    assertResourceInvalidExceptionThrown(cluster, true, "Invalid ring hash function");
      ImmutableMap.of("choiceCount", (double) LEAST_REQUEST_CHOICE_COUNT));
    assertResourceInvalidExceptionThrown(cluster, true,
  private static final int LEAST_REQUEST_CHOICE_COUNT = 10;
public class LoadBalancerConfigFactoryTest {
                              FloatValue.newBuilder().setValue(1.75F).build())
import org.junit.After;
import static org.junit.Assert.fail;
                    .setBlackoutPeriod(Duration.newBuilder().setNanos(1000000000).build())
import io.grpc.LoadBalancerProvider;
    @Override
        .setLeastRequestLbConfig(
    Cluster cluster = Cluster.newBuilder().setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder()

  // When a provider for the custom wrr_locality child policy is NOT available and no alternative
  public void weightedRoundRobin_invalid() throws ResourceInvalidException {


 *     http://www.apache.org/licenses/LICENSE-2.0
              buildWrrPolicy( // Wheee...

  private static final LbConfig VALID_CUSTOM_CONFIG_IN_WRR = new LbConfig(
  @Test

import io.grpc.LoadBalancer.Helper;
  private static final FakeCustomLoadBalancerProvider CUSTOM_POLICY_PROVIDER
  // When a provider for the custom wrr_locality child policy is NOT available, we should fall back
  public void roundRobin() throws ResourceInvalidException {
    public String getPolicyName() {
 * You may obtain a copy of the License at
          ImmutableList.of(ImmutableMap.of("round_robin", ImmutableMap.of()))));

      TypedExtensionConfig.newBuilder().setTypedConfig(Any.pack(
        .setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder().addPolicies(LEAST_REQUEST_POLICY))
import com.google.common.collect.ImmutableList;
  @Test
          PickFirst.newBuilder().setShuffleAddressList(true)
      ImmutableMap.of("childPolicy",
import com.google.protobuf.FloatValue;
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_ROUND_ROBIN_CONFIG);
  @Test
    assertThat(
        .addPolicies(buildWrrPolicy(CUSTOM_POLICY, ROUND_ROBIN_POLICY))).build();
    fail("ResourceInvalidException not thrown");
                  "type.googleapis.com/" + CUSTOM_POLICY_NAME).setValue(
 * Copyright 2022 The gRPC Authors

  private static final LbConfig VALID_ROUND_ROBIN_CONFIG = new LbConfig("wrr_locality_experimental",
import io.grpc.LoadBalancerRegistry;
      return 5;
import com.github.xds.type.v3.TypedStruct;
import com.google.protobuf.Duration;
  }
    } catch (ResourceInvalidException e) {
import com.google.protobuf.Value;

  private static final Policy WRR_POLICY = Policy.newBuilder()

import io.grpc.internal.JsonUtil;
                    .setEnableOobLoadReport(

      String expectedMessage) {
import org.junit.runners.JUnit4;
            .setName("backend")
  }
  private static final LbConfig VALID_CUSTOM_CONFIG = new LbConfig(CUSTOM_POLICY_NAME,
      "wrr_locality_experimental", ImmutableMap.of("childPolicy", ImmutableList.of(
          RingHash.newBuilder().setMinimumRingSize(UInt64Value.of(RING_HASH_MIN_RING_SIZE))
import io.envoyproxy.envoy.extensions.load_balancing_policies.least_request.v3.LeastRequest;
  private static Policy buildWrrPolicy(Policy... childPolicy) {
import static com.google.common.truth.Truth.assertThat;
                      Struct.newBuilder().putFields(CUSTOM_POLICY_FIELD_KEY,
 */


              .setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
    }
  private static final String CUSTOM_POLICY_NAME = "myorg.MyCustomLeastRequestPolicy";
    }
import io.grpc.LoadBalancer;
        LoadBalancingPolicy.newBuilder().addPolicies(buildWrrPolicy(CUSTOM_POLICY))).build();
  public void deregisterCustomProvider() {
  @Test
    Cluster cluster = Cluster.newBuilder().setLbPolicy(LbPolicy.RING_HASH).setRingHashLbConfig(
    public boolean isAvailable() {
    public int getPriority() {
  @Test
  private static final Policy PICK_FIRST_POLICY = Policy.newBuilder().setTypedExtensionConfig(

  public void customLbInWrr_providerRegistered_udpa() throws ResourceInvalidException {
    Cluster cluster = Cluster.newBuilder()
  }
  }
  public void customRootLb_providerRegistered() throws ResourceInvalidException {
 * you may not use this file except in compliance with the License.
                    .setHashFunction(RingHash.HashFunction.MURMUR_HASH_2).build()))).build());


      = new FakeCustomLoadBalancerProvider();
        .build();
    @Override
  public void pickFirst() throws ResourceInvalidException {
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_WRR_CONFIG);
        Policy.newBuilder().setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
    assertThat(newLbConfig(newCluster(CUSTOM_POLICY), false)).isEqualTo(VALID_CUSTOM_CONFIG);
    assertResourceInvalidExceptionThrown(cluster, true, "invalid ring hash function");
                RingHash.newBuilder().setMinimumRingSize(UInt64Value.of(RING_HASH_MIN_RING_SIZE))
        .build();
    LbConfig lbConfig = newLbConfig(cluster, true);
 *
  @Test
    return Cluster.newBuilder().setLoadBalancingPolicy(
  public void roundRobin_legacy() throws ResourceInvalidException {
  private static final LbConfig VALID_RING_HASH_CONFIG = new LbConfig("ring_hash_experimental",
import com.google.protobuf.Struct;
  public void ringHash_invalidHash() {
                          buildWrrPolicy(
            .build()))).build();
              .build();
    List<LbConfig> childConfigs = ServiceConfigUtil.unwrapLoadBalancingConfigList(
  }
  public void customLbInWrr_providerNotRegistered() throws ResourceInvalidException {
                                        buildWrrPolicy(
      ImmutableMap.of(VALID_CUSTOM_CONFIG.getPolicyName(),
  @Test
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy.Policy;
  // child policy is provided, the configuration is invalid.
      ImmutableMap.of(CUSTOM_POLICY_FIELD_KEY, CUSTOM_POLICY_FIELD_VALUE));

          LeastRequest.newBuilder().setChoiceCount(UInt32Value.of(LEAST_REQUEST_CHOICE_COUNT))
                      buildWrrPolicy(
  @Test
import io.envoyproxy.envoy.extensions.load_balancing_policies.wrr_locality.v3.WrrLocality;
  @After
          VALID_CUSTOM_CONFIG.getRawConfigValue()))));
  }
                                                ROUND_ROBIN_POLICY))))))))))))))))))).build();

 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(lbConfig.getPolicyName()).isEqualTo("wrr_locality_experimental");
        RingHashLbConfig.newBuilder().setHashFunction(HashFunction.MURMUR_HASH_2)).build();
                          Value.newBuilder().setNumberValue(CUSTOM_POLICY_FIELD_VALUE).build()))
 * See the License for the specific language governing permissions and
 *
                buildWrrPolicy( // ...eee...
        .setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
            LoadBalancingPolicy.newBuilder().addPolicies(
  public void leastRequest() throws ResourceInvalidException {

  public void customLbInWrr_providerNotRegistered_noFallback() throws ResourceInvalidException {
    Cluster cluster = Cluster.newBuilder()
                .setChoiceCount(UInt32Value.of(LEAST_REQUEST_CHOICE_COUNT))).build();
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_ROUND_ROBIN_CONFIG);
  @Test

                  .setTypedConfig(

        "Maximum LB config recursion depth reached");
      TypedExtensionConfig.newBuilder().setTypedConfig(Any.pack(
    Cluster cluster = newCluster(buildWrrPolicy(ROUND_ROBIN_POLICY));
                    buildWrrPolicy(
            .build())

  }
  private static final Policy LEAST_REQUEST_POLICY = Policy.newBuilder().setTypedExtensionConfig(
 * Unless required by applicable law or agreed to in writing, software
    }
  public void ringHash() throws ResourceInvalidException {
        .addPolicies(buildWrrPolicy(CUSTOM_POLICY, ROUND_ROBIN_POLICY))).build();

        RingHashLbConfig.newBuilder().setMinimumRingSize(UInt64Value.of(RING_HASH_MIN_RING_SIZE))
    System.setProperty("io.grpc.xds.experimentalEnableLeastRequest", "true");

import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LeastRequestLbConfig;
    Cluster cluster = Cluster.newBuilder()
                                    buildWrrPolicy(
    Cluster cluster = Cluster.newBuilder().setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder()
    }
  }
                LoadBalancingPolicy.newBuilder().addAllPolicies(Lists.newArrayList(childPolicy)))
    LoadBalancerRegistry.getDefaultRegistry().register(CUSTOM_POLICY_PROVIDER);
                  .build()))).build();
import io.grpc.internal.ServiceConfigUtil.LbConfig;

    @Override
    try {
                          .setEnableOobLoadReport(
import java.util.List;
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
                        buildWrrPolicy(
              TypedStruct.newBuilder().setTypeUrl(
                                          buildWrrPolicy(
 * distributed under the License is distributed on an "AS IS" BASIS,
                                              buildWrrPolicy(
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy;
  }
                                      buildWrrPolicy(
    Cluster cluster = newCluster(buildWrrPolicy(Policy.newBuilder()
import com.google.common.collect.Lists;
  }

            .setTypedConfig(Any.pack(
      assertThat(e).hasMessageThat().contains(expectedMessage);
      "least_request_experimental",
                        BoolValue.newBuilder().setValue(true).build())

      ImmutableMap.of("minRingSize", (double) RING_HASH_MIN_RING_SIZE, "maxRingSize",
                              BoolValue.newBuilder().setValue(true).build())

    Cluster cluster = newCluster(buildWrrPolicy(WRR_POLICY));
  }
  public void ringHash_legacy() throws ResourceInvalidException {
  private static final long RING_HASH_MAX_RING_SIZE = 2;
  public void leastRequest_notEnabled() {

        .addPolicies(buildWrrPolicy(CUSTOM_POLICY_UDPA, ROUND_ROBIN_POLICY))).build();
  }
                          .build()))
    assertResourceInvalidExceptionThrown(cluster, false, "Invalid LoadBalancingPolicy");
                                buildWrrPolicy(
  public void customRootLb_providerNotRegistered() throws ResourceInvalidException {
          com.github.udpa.udpa.type.v1.TypedStruct.newBuilder().setTypeUrl(
  public void ringHash_invalidHash_legacy() {
@RunWith(JUnit4.class)

    Cluster cluster = Cluster.newBuilder().setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder()
  public void customLbInWrr_providerRegistered() throws ResourceInvalidException {
                      Value.newBuilder().setNumberValue(CUSTOM_POLICY_FIELD_VALUE).build()))
      newLbConfig(cluster, enableLeastRequest);
    return Policy.newBuilder().setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
  @Test
  private static final double CUSTOM_POLICY_FIELD_VALUE = 2;
      return CUSTOM_POLICY_NAME;
import io.envoyproxy.envoy.extensions.load_balancing_policies.pick_first.v3.PickFirst;
  }
  @Test
                                  buildWrrPolicy(


  }
                    .build()))
    assertThat(newLbConfig(cluster, false)).isEqualTo(VALID_ROUND_ROBIN_CONFIG);
  private static final Policy CUSTOM_POLICY_UDPA = Policy.newBuilder().setTypedExtensionConfig(
              .build()))).build();

    Cluster cluster = Cluster.newBuilder()
        .setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder().addPolicies(PICK_FIRST_POLICY))
  @Test
import io.grpc.internal.ServiceConfigUtil;
      TypedExtensionConfig.newBuilder().setTypedConfig(
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_RING_HASH_CONFIG);
    Cluster cluster = Cluster.newBuilder().setLbPolicy(LbPolicy.LEAST_REQUEST).build();
          "errorUtilizationPenalty", 1.75F )))));
                  buildWrrPolicy( // ...eee!
  @Test
  }
        .build();
package io.grpc.xds;
  }

/**

                            buildWrrPolicy(
  // use it.
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_LEAST_REQUEST_CONFIG);

                              buildWrrPolicy(
        .build();
    Cluster cluster = Cluster.newBuilder().setLoadBalancingPolicy(
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_PICK_FIRST_CONFIG);
  @Test
        .setLoadBalancingPolicy(
                  .setName("backend")

                          .setErrorUtilizationPenalty(
    assertResourceInvalidExceptionThrown(cluster, false, "Invalid LoadBalancingPolicy");
    assertThat(newLbConfig(cluster, false)).isEqualTo(VALID_CUSTOM_CONFIG_IN_WRR);
import com.google.protobuf.Any;
    assertThat(newLbConfig(cluster, true)).isEqualTo(VALID_RING_HASH_CONFIG);
              .build()))).build();
    @Override
        LoadBalancingPolicy.newBuilder().addAllPolicies(Lists.newArrayList(policies))).build();
  }


                      "type.googleapis.com/" + CUSTOM_POLICY_NAME).setValue(

  private static final long RING_HASH_MIN_RING_SIZE = 1;
      return null;
    assertResourceInvalidExceptionThrown(cluster, false, "unsupported lb policy");

import io.envoyproxy.envoy.config.cluster.v3.Cluster.RingHashLbConfig;
        LEAST_REQUEST_CHOICE_COUNT);
import org.junit.runner.RunWith;
                                            buildWrrPolicy(
            .setTypedConfig(
                  Struct.newBuilder().putFields(CUSTOM_POLICY_FIELD_KEY,

    Cluster cluster = Cluster.newBuilder().setLbPolicy(LbPolicy.RING_HASH).setRingHashLbConfig(
  @Test
 * Unit test for {@link LoadBalancerConfigFactory}.
  @Test
  private static final LbConfig VALID_WRR_CONFIG = new LbConfig("wrr_locality_experimental",
import io.envoyproxy.envoy.extensions.load_balancing_policies.ring_hash.v3.RingHash;
            LeastRequestLbConfig.newBuilder()
 * limitations under the License.
        JsonUtil.getListOfObjects(lbConfig.getRawConfigValue(), "childPolicy"));
  // use it. This one uses the legacy UDPA TypedStruct that is also supported.
          TypedExtensionConfig.newBuilder().setTypedConfig(Any.pack(
  private static final Policy RING_HASH_POLICY = Policy.newBuilder().setTypedExtensionConfig(
import io.envoyproxy.envoy.extensions.load_balancing_policies.round_robin.v3.RoundRobin;
import io.envoyproxy.envoy.config.core.v3.TypedExtensionConfig;
  private static final Policy ROUND_ROBIN_POLICY = Policy.newBuilder().setTypedExtensionConfig(
import com.google.protobuf.UInt64Value;

import com.google.protobuf.BoolValue;
    Cluster cluster = Cluster.newBuilder().setLbPolicy(LbPolicy.LEAST_REQUEST)
import org.junit.Test;
  private static final Policy CUSTOM_POLICY = Policy.newBuilder().setTypedExtensionConfig(

import com.google.common.collect.ImmutableMap;
    }
        .setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder().addPolicies(RING_HASH_POLICY))
import io.envoyproxy.envoy.extensions.load_balancing_policies.client_side_weighted_round_robin.v3.ClientSideWeightedRoundRobin;
    assertThat(childConfigs.get(0).getPolicyName()).isEqualTo("least_request_experimental");

            .setMaximumRingSize(UInt64Value.of(RING_HASH_MAX_RING_SIZE))
            .setHashFunction(HashFunction.XX_HASH)).build();
    LoadBalancerRegistry.getDefaultRegistry().deregister(CUSTOM_POLICY_PROVIDER);
/*

          (double) RING_HASH_MAX_RING_SIZE));
  public void maxRecursion() {
        "Invalid duration in weighted round robin config");
  }
        JsonUtil.getNumberAsLong(childConfigs.get(0).getRawConfigValue(), "choiceCount")).isEqualTo(
        .setTypedConfig(Any.pack(WrrLocality.newBuilder().setEndpointPickingPolicy(

  public void weightedRoundRobin() throws ResourceInvalidException {
      TypedExtensionConfig.newBuilder().setTypedConfig(Any.pack(

    assertResourceInvalidExceptionThrown(cluster, false,
                  .build())
    Cluster cluster = newCluster(
      return true;



  // When a provider for the endpoint picking custom policy is available, the configuration should
      TypedExtensionConfig.newBuilder().setTypedConfig(Any.pack(
  }
  // When a provider for the endpoint picking custom policy is available, the configuration should

  private static final LbConfig VALID_PICK_FIRST_CONFIG = new LbConfig(
}
  }
      "pick_first",
  }
        .build()));
    Cluster cluster = Cluster.newBuilder().setLbPolicy(LbPolicy.ROUND_ROBIN).build();


    assertThat(newLbConfig(cluster, false)).isEqualTo(VALID_CUSTOM_CONFIG_IN_WRR);
    Cluster cluster = Cluster.newBuilder()
          Any.pack(RoundRobin.getDefaultInstance()))).build();
              .build()))).build();
  }
      ImmutableMap.of("weighted_round_robin",
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LbPolicy;
  private static class FakeCustomLoadBalancerProvider extends LoadBalancerProvider {
