  @SuppressWarnings("unchecked")
  private static List<Map<String, ?>> checkObjectList(Object o) {
    String lbConfig = "{ \"xds\" : \"I thought I was a config.\" }";
      ServiceConfigUtil.unwrapLoadBalancingConfigList(checkObjectList(JsonParser.parse(lbConfig)));
    String lbConfig = "[ "
 * you may not use this file except in compliance with the License.
  @Test
    try {
        + "\"childPolicy\" : [{\"round_robin\" : {}}, {\"lbPolicy2\" : {\"key\" : \"val\"}}]"
    } catch (Exception e) {
        ServiceConfigUtil.unwrapLoadBalancingConfig(checkObject(JsonParser.parse(lbConfig)));
  @Test

 *
        + "},"
  }
    } catch (Exception e) {

  }
 */
    }

  public void unwrapLoadBalancingConfig() throws Exception {
    assertThat(config.getPolicyName()).isEqualTo("xds_experimental");
  @Test
  }
                "{\"grpclb\" : {} }")))).inOrder();
import org.junit.Test;
    assertThat(config.getRawConfigValue()).isEqualTo(JsonParser.parse(
  @SuppressWarnings("unchecked")
  @Test
    try {
        + "{\"grpclb\" : {} } ]";
  }
  public void unwrapLoadBalancingConfig_failOnTooManyFields() throws Exception {
    // A LoadBalancingConfig should not have more than one field.

/**
 *

    return (Map<String, ?>) o;
    List<LbConfig> configs =
            checkObjectList(JsonParser.parse(lbConfig)));
    } catch (Exception e) {
        + "\"childPolicy\" : [{\"round_robin\" : {}}, {\"lbPolicy2\" : {\"key\" : \"val\"}}]"
        ServiceConfigUtil.unwrapLoadBalancingConfig(checkObject(JsonParser.parse(
      ServiceConfigUtil.unwrapLoadBalancingConfig(checkObject(JsonParser.parse(lbConfig)));
  @Test
  public void unwrapLoadBalancingConfig_failWhenConfigIsString() throws Exception {
                + "{\"unknown_field\" : \"dns:///balancer.example.com:8080\"} }"))),
    }
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // A LoadBalancingConfig should not exactly one field.
      fail("Should throw");
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  public void unwrapLoadBalancingConfigList_failOnMalformedConfig() throws Exception {
        ServiceConfigUtil.unwrapLoadBalancingConfig(checkObject(JsonParser.parse(
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
import java.util.List;

import org.junit.runner.RunWith;
      assertThat(e).hasMessageThat().contains("There are 2 fields");
 * Unless required by applicable law or agreed to in writing, software

public class ServiceConfigUtilTest {
    String lbConfig = "{\"xds_experimental\" : { "
/*


  public void unwrapLoadBalancingConfig_failOnEmptyObject() throws Exception {
  }
      fail("Should throw");
        + "{\"xds_experimental\" : \"I thought I was a config\" },"
import java.util.Map;
        + "\"grpclb\" : {} }";
 * See the License for the specific language governing permissions and

      assertThat(e).hasMessageThat().contains("There are 0 fields");

 * You may obtain a copy of the License at
import org.junit.runners.JUnit4;
    try {
      ServiceConfigUtil.unwrapLoadBalancingConfig(checkObject(JsonParser.parse(lbConfig)));
      assertThat(e).hasMessageThat().contains("is not object");
    }
    return (List<Map<String, ?>>) o;
  public void unwrapLoadBalancingConfigList() throws Exception {
      assertThat(e).hasMessageThat().contains("is not object");
    LbConfig config =
    String lbConfig = "{\"xds_experimental\" : { "
import static org.junit.Assert.fail;
  @Test
@RunWith(JUnit4.class)
 * Unit test for {@link ServiceConfigUtil}.
package io.grpc.internal;

        + "}}";
        + "{\"xds_experimental\" : {\"unknown_field\" : \"dns:///balancer.example.com:8080\"} },"
import static com.google.common.truth.Truth.assertThat;
    String lbConfig = "{}";
    } catch (Exception e) {
}
                "{\"xds_experimental\" : "
    // The value of the config should be a JSON dictionary (map)
 * Copyright 2019 The gRPC Authors
    try {
  private static Map<String, ?> checkObject(Object o) {
    String lbConfig = "[ "
    }
        ServiceConfigUtil.unwrapLoadBalancingConfigList(
import io.grpc.internal.ServiceConfigUtil.LbConfig;
            + "}"));

        + "{\"grpclb\" : {} } ]";
      ServiceConfigUtil.unwrapLoadBalancingConfig(checkObject(JsonParser.parse(lbConfig)));
    assertThat(configs).containsExactly(
 * limitations under the License.
      fail("Should throw");
            "{\"childPolicy\" : [{\"round_robin\" : {}}, {\"lbPolicy2\" : {\"key\" : \"val\"}}]"
 */
      fail("Should throw");
