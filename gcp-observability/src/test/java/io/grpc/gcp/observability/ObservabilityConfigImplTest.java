          + "    \"project_id\": \"grpc-testing\",\n"
      + "    }"
    assertThat(logFilterList.get(0).excludePattern).isFalse();
  private static final String CLIENT_LOG_FILTERS = "{\n"
 * Unless required by applicable law or agreed to in writing, software
/*
    assertThat(observabilityConfig.getClientLogFilters()).isEmpty();
  public void probabilisticSampler() throws IOException {
    Sampler sampler = observabilityConfig.getSampler();
    List<LogFilter> logFilterList = observabilityConfig.getServerLogFilters();
  @Test
    assertTrue(observabilityConfig.isEnableCloudTracing());
          + "    }\n"
    try {
          + "        \"exclude\": true\n"
      + "      \"sampling_rate\": -0.75\n"
    } catch (IllegalArgumentException iae) {
    assertThat(observabilityConfig.getProjectId()).isEqualTo("grpc-testing");
    observabilityConfig.parse(VALID_LOG_FILTERS);
      + "        \"max_message_bytes\": 2048\n"
  @Test
    assertThat(clientLogFilters.get(0).excludePattern).isFalse();
      assertThat(iae.getMessage()).isEqualTo(
 * See the License for the specific language governing permissions and
      + "        \"max_metadata_bytes\": 16,\n"
    assertThat(observabilityConfig.getServerLogFilters()).isEmpty();
  private static final String ENABLE_CLOUD_MONITORING_AND_TRACING = "{\n"

      + "}";
      + "}";
      assertThat(iae.getMessage()).isEqualTo("GRPC_GCP_OBSERVABILITY_CONFIG value is null!");

  }
  }
    Files.write(
    Map<String, String> customTags = observabilityConfig.getCustomTags();
  @Rule public TemporaryFolder tempFolder = new TemporaryFolder();

      + "        \"max_message_bytes\": 64\n"
    assertThat(observabilityConfig.getSampler()).isNull();
  public void enableCloudTracing() throws IOException {
  @Test
      + "        \"max_metadata_bytes\": 32,\n"
      "{\n"
  }
    assertThat(logFilters.get(1).services).isEqualTo(Collections.singleton("Service2"));
    try {
      + "        \"methods\": [\"*\"],\n"
          + "        \"methods\": [\"service4/*\", \"Service2/*\"],\n"
  }
      + "    \"project_id\": \"grpc-testing\",\n"

    assertThat(logFilterList.get(1).services).isEqualTo(Collections.singleton("Service2"));
    }
    assertThat(logFilters.get(1).messageBytes).isEqualTo(0);
  private static final String GLOBAL_TRACING_BAD_PROBABILISTIC_SAMPLER = "{\n"
 *     http://www.apache.org/licenses/LICENSE-2.0
  private static final String LOG_FILTER_INVALID_METHOD =
          + "      \"SERVICE_NAME\" : \"payment-service\",\n"
    assertThat(logFilters.get(1).matchAll).isFalse();
  @Test
          + "      \"SOURCE_VERSION\" : \"J2e1Cf\",\n"
          + "    }\n"
    }
import org.junit.Test;
      + "}";
      fail("exception expected!");
    assertThat(logFilterList.get(1).excludePattern).isTrue();
    assertThat(observabilityConfig.getProjectId()).isEqualTo("grpc-testing");
  }
    assertThat(logFilterList.get(0).headerBytes).isEqualTo(32);
    assertTrue(observabilityConfig.isEnableCloudMonitoring());
      observabilityConfig.parse(LOG_FILTER_GLOBAL_EXCLUDE);
 *
    assertThat(logFilterList).hasSize(1);
      + "}";
      "{\n"

  public void validLogFilter() throws Exception {
 * you may not use this file except in compliance with the License.
    assertThat(sampler).isEqualTo(Samplers.probabilitySampler(0.0));
    List<LogFilter> logFilterList = observabilityConfig.getServerLogFilters();
    assertTrue(observabilityConfig.isEnableCloudTracing());
          "cannot have 'exclude' and '*' wildcard in the same filter");
      + "    }\n"
    observabilityConfig.parse(EMPTY_CONFIG);
          "'sampling_rate' needs to be between [0.0, 1.0]");

  public void configFileLogFilters() throws Exception {
  }
    assertThat(logFilters).hasSize(2);
      + "    }"
      + "    \"project_id\": \"grpc-testing\",\n"
    assertThat(logFilterList.get(1).matchAll).isFalse();
    assertThat(logFilters.get(0).headerBytes).isEqualTo(4096);
      + "    ]\n"
          + "    \"labels\": {\n"

    assertThat(sampler).isNotNull();
  }
import java.nio.charset.StandardCharsets;
    } catch (IllegalArgumentException iae) {
    assertThat(logFilterList.get(0).headerBytes).isEqualTo(4096);
  public void enableCloudMonitoring() throws IOException {
    assertThat(customTags).containsEntry("ENTRYPOINT_SCRIPT", "entrypoint.sh");
    try {
          + "    }\n"

    assertThat(logFilters.get(0).messageBytes).isEqualTo(2048);
          + "}";
  }
    assertThat(logFilterList.get(0).messageBytes).isEqualTo(64);
      + "    \"cloud_trace\": {\n"
    assertThat(clientLogFilters.get(0).headerBytes).isEqualTo(4096);
      + "    \"project_id\": \"grpc-testing\",\n"
import io.opencensus.trace.Sampler;
    Set<String> expectedMethods = Stream.of("service1/method4", "service2/method234")
 * Copyright 2022 The gRPC Authors
    assertThat(clientLogFilters.get(0).messageBytes).isEqualTo(0);
  }
  public void customTags() throws IOException {
import static com.google.common.truth.Truth.assertThat;
        .isEqualTo(Collections.singleton("service2.Service4/method4"));
    assertThat(logFilterList).hasSize(2);
  private static final String CUSTOM_TAGS = "{\n"
    assertThat(logFilterList.get(1).services).isEqualTo(expectedServices);
  private static final String BAD_CUSTOM_TAGS =

    observabilityConfig.parseFile(configFile.getAbsolutePath());
      "{\n"
    assertThat(logFilterList).hasSize(2);
    assertThat(logFilterList.get(0).services).isEqualTo(Collections.singleton("service.Service1"));
      + "}";
          + "    \"server_rpc_events\": [{\n"
}
    assertThat(logFilterList.get(0).matchAll).isTrue();
  public void setProjectId() throws IOException {
    assertThat(observabilityConfig.getProjectId()).isNull();
          + "}";
  private static final String LOG_FILTER_GLOBAL_EXCLUDE =
          + "    \"client_rpc_events\": [{\n"
    observabilityConfig.parse(TRACING_DEFAULT_SAMPLER);
      + "   {\n"
  public void globalLogFilterExclude() throws IOException {
    } catch (IllegalArgumentException iae) {
      + "    \"project_id\": \"grpc-testing\",\n"
      observabilityConfig.parse(null);
      observabilityConfig.parse(LOG_FILTER_INVALID_METHOD);
      + "    \"project_id\": \"grpc-testing\",\n"
          + "    }"

    assertThat(serverLogFilters.get(0).excludePattern).isFalse();

          + "}";
          + "    ]\n"
import java.io.IOException;
import static org.junit.Assert.fail;
  @Test
    assertTrue(observabilityConfig.isEnableCloudMonitoring());
    } catch (IllegalArgumentException iae) {
    assertTrue(observabilityConfig.isEnableCloudLogging());

      fail("exception expected!");
      + "    ],\n"
  @Test
import org.junit.Rule;
  @Test
              "'labels' needs to be a map of <string, string>");
      + "    },"
 */

import java.util.Map;
    observabilityConfig.parse(CUSTOM_TAGS);
    }
    assertThat(sampler).isNotNull();
    assertThat(logFilterList.get(0).excludePattern).isFalse();
  public void emptyConfigFile() throws IOException {
      + "    \"server_rpc_events\": [{\n"
      + "        \"methods\": [\"service.Service1/*\", \"service2.Service4/method4\"],\n"
  public void setServerLogFilters() throws IOException {
  }
          + "        \"max_metadata_bytes\": 32,\n"
import java.io.File;
    assertThat(sampler).isNotNull();
    assertThat(logFilterList.get(1).methods)
    assertThat(logFilterList.get(1).excludePattern).isTrue();
      + "    \"cloud_logging\": {\n"
import org.junit.runners.JUnit4;
    observabilityConfig.parse(SERVER_LOG_FILTERS);
          "GRPC_GCP_OBSERVABILITY_CONFIG_FILE is empty!");
    assertThat(serverLogFilters.get(0).headerBytes).isEqualTo(32);
  public void logFilterInvalidMethod() throws IOException {
      + "    \"cloud_trace\": {\n"
      fail("exception expected!");
      + "        \"max_message_bytes\": 64\n"

    }
    assertThat(logFilterList.get(0).matchAll).isFalse();
        Paths.get(configFile.getAbsolutePath()),
    assertFalse(observabilityConfig.isEnableCloudLogging());
    assertThat(customTags).containsEntry("SERVICE_NAME", "payment-service");

          + "        \"max_message_bytes\": 15,\n"
  public void neverSampler() throws IOException {
        .isEqualTo(Collections.singleton("service1/Method2"));

          + "    \"cloud_monitoring\": {},\n"
  @Test
          + "        \"max_message_bytes\": 64\n"
  private static final String VALID_LOG_FILTERS = "{\n"
      assertThat(iae.getMessage()).isEqualTo(

          + "    \"project_id\": \"grpc-testing\",\n"
    assertThat(logFilterList.get(0).matchAll).isFalse();
    try {
    assertThat(customTags).containsEntry("SOURCE_VERSION", "J2e1Cf");
      + "    }\n"
      + "    \"server_rpc_events\": [{\n"
  @Test
  }
  }
      + "    \"project_id\": \"grpc-testing\",\n"
    }
      + "    \"project_id\": \"grpc-testing\",\n"
    observabilityConfig.parse(TRACING_NEVER_SAMPLER);
    assertTrue(observabilityConfig.isEnableCloudTracing());
    assertThat(serverLogFilters.get(0).services).isEmpty();
public class ObservabilityConfigImplTest {
    assertTrue(observabilityConfig.isEnableCloudTracing());
  private static final String TRACING_DEFAULT_SAMPLER = "{\n"
          + "      \"SERVICE_NAME\" : { \"SUB_SERVICE_NAME\" : \"payment-service\"},\n"
import java.util.List;
 *
import java.util.stream.Collectors;
  private static final String TRACING_ALWAYS_SAMPLER = "{\n"
    assertThat(logFilters.get(0).methods).isEmpty();
          + "      \"ENTRYPOINT_SCRIPT\" : \"entrypoint.sh\"\n"
import java.nio.file.Paths;
  @Test
  @Test
    assertThat(logFilterList.get(1).methods).isEmpty();
      + "    }\n"
  @Test
      assertThat(iae.getMessage()).contains(
      + "    \"cloud_trace\": {}\n"
    assertThat(serverLogFilters.get(0).matchAll).isTrue();
    assertThat(logFilterList.get(1).messageBytes).isEqualTo(0);
    assertThat(serverLogFilters.get(0).methods).isEmpty();
          + "    \"cloud_logging\": {\n"
import org.junit.rules.TemporaryFolder;
import io.grpc.gcp.observability.ObservabilityConfig.LogFilter;
        .isEqualTo(expectedMethods);
    assertThat(logFilters.get(0).services).isEmpty();
      + "        \"max_metadata_bytes\": 4096,\n"
    observabilityConfig.parse(CLIENT_LOG_FILTERS);
  @Test
      + "      \"sampling_rate\": 0.00\n"
    assertThat(observabilityConfig.getCustomTags()).isEmpty();
  @Test
      + "    \"cloud_trace\": {}\n"
          + "        \"max_metadata_bytes\": 20\n"
          + "        \"methods\": [\"service1/Method2\", \"*\"],\n"
  private static final String EMPTY_CONFIG = "{}";
  }
    assertTrue(observabilityConfig.isEnableCloudLogging());
    Sampler sampler = observabilityConfig.getSampler();
  private static final String ENABLE_CLOUD_MONITORING = "{\n"
    List<LogFilter> clientLogFilters = observabilityConfig.getClientLogFilters();
      + "        \"methods\": [\"service1/Method2\", \"Service2/*\"],\n"

          + "}";
    assertThat(clientLogFilters).hasSize(1);
    assertThat(clientLogFilters.get(0).services).isEmpty();
      + "    \"project_id\": \"grpc-testing\",\n"
      assertThat(iae.getMessage()).isEqualTo(

    assertThat(clientLogFilters.get(0).matchAll).isTrue();
          + "}";
      + "    ]\n"
      + "}";

 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(sampler).isNotNull();
  private static final String TRACING_PROBABILISTIC_SAMPLER = "{\n"

  @Test
      + "    \"cloud_trace\": {\n"
  }
    assertTrue(observabilityConfig.isEnableCloudTracing());
    } catch (IllegalArgumentException iae) {
    observabilityConfig.parse(LOG_FILTERS);

  @Test
    assertThat(sampler).isEqualTo(Samplers.probabilitySampler(0.75));
      + "    \"client_rpc_events\": [{\n"
      + "        \"methods\": [\"*\"],\n"

          + "    \"cloud_logging\": {\n"
    assertFalse(observabilityConfig.isEnableCloudTracing());
    assertThat(logFilters.get(0).headerBytes).isEqualTo(4096);
  @Test
    assertTrue(observabilityConfig.isEnableCloudLogging());
      fail("exception expected!");

      + "    \"cloud_trace\": {}\n"
      + "    \"client_rpc_events\": [{\n"

      + "}";
  ObservabilityConfigImpl observabilityConfig = new ObservabilityConfigImpl();
      + "}";
  }
    assertThat(logFilterList.get(0).services).isEmpty();

      assertThat(iae.getMessage()).isEqualTo(
  private static final String ENABLE_CLOUD_TRACE = "{\n"

      + "    \"cloud_logging\": {\n"
          + "        \"methods\": [\"service1/method4\", \"service2/method234\"],\n"
      + "    }\n"
    assertTrue(observabilityConfig.isEnableCloudLogging());
  public void defaultSampler() throws IOException {
    assertThat(logFilterList.get(0).services).isEmpty();
  }
    assertThat(sampler).isEqualTo(Samplers.alwaysSample());
          + "    },"
    assertFalse(observabilityConfig.isEnableCloudMonitoring());
  public void badProbabilisticSampler_error() throws IOException {


import static org.junit.Assert.assertTrue;
      + "    ]\n"

      + "        \"methods\": [\"*\"],\n"
import org.junit.runner.RunWith;
    assertThat(sampler).isEqualTo(Samplers.probabilitySampler(0.00));

    assertThat(observabilityConfig.getProjectId()).isEqualTo("grpc-testing");
      + "    \"project_id\": \"grpc-testing\",\n"
      + "    \"cloud_monitoring\": {}\n"
  public void badCustomTags() throws IOException {
      + "      \"sampling_rate\": 0.75\n"
      observabilityConfig.parse(BAD_CUSTOM_TAGS);


          + "    \"project_id\": \"grpc-testing\",\n"
    observabilityConfig.parse(TRACING_ALWAYS_SAMPLER);
          + "        \"methods\": [\"s*&%ervice1/Method2\", \"*\"],\n"
      + "    \"project_id\": \"grpc-testing\",\n"
  @Test
        CLIENT_LOG_FILTERS.getBytes(StandardCharsets.US_ASCII));
    assertTrue(observabilityConfig.isEnableCloudTracing());
    assertThat(logFilters.get(0).excludePattern).isFalse();
  }
    } catch (IllegalArgumentException iae) {
      + "    \"project_id\": \"grpc-testing\",\n"
  }
      + "    }"
  private static final String LOG_FILTERS = "{\n"
      + "    }\n"
    assertThat(observabilityConfig.getProjectId()).isEqualTo("grpc-testing");
    assertThat(logFilterList.get(1).headerBytes).isEqualTo(0);
          + "    }"
    assertThat(logFilters.get(1).messageBytes).isEqualTo(0);
    assertThat(logFilterList.get(0).methods)
    assertThat(logFilters.get(0).matchAll).isTrue();
    Sampler sampler = observabilityConfig.getSampler();

  }
    assertThat(clientLogFilters.get(0).methods).isEmpty();
@RunWith(JUnit4.class)
import java.util.Collections;
    assertTrue(observabilityConfig.isEnableCloudLogging());
  public void nullConfig() throws IOException {
      + "    \"cloud_monitoring\": {},\n"
      + "    \"cloud_logging\": {\n"
      fail("exception expected!");
  public void logFilters() throws IOException {
    try {

    observabilityConfig.parse(ENABLE_CLOUD_MONITORING_AND_TRACING);



  public void setClientLogFilters() throws IOException {
          + "        \"exclude\": true\n"
    List<LogFilter> serverLogFilters = observabilityConfig.getServerLogFilters();
    assertThat(observabilityConfig.getProjectId()).isEqualTo("grpc-testing");
import java.util.Set;
      + "}";

          + "      \"SOURCE_VERSION\" : \"J2e1Cf\",\n"
          + "    ]\n"
      fail("exception expected!");

      + "    }\n"
          + "    \"labels\": {\n"
      + "    \"project_id\": \"grpc-testing\",\n"
 * Licensed under the Apache License, Version 2.0 (the "License");
          + "    }\n"

      + "    }"
          + "    }"
      + "}";
  public void emptyConfig() throws IOException {
  @Test
    assertThat(logFilterList.get(0).messageBytes).isEqualTo(64);
      + "}";
    assertThat(logFilters.get(1).excludePattern).isTrue();

    assertThat(logFilters.get(1).headerBytes).isEqualTo(0);
          + "      \"ENTRYPOINT_SCRIPT\" : \"entrypoint.sh\"\n"

    observabilityConfig.parse(ENABLE_CLOUD_TRACE);
    assertThat(logFilterList.get(1).headerBytes).isEqualTo(0);
    assertThat(logFilterList.get(0).methods).isEmpty();
    assertThat(logFilterList.get(0).messageBytes).isEqualTo(2048);
    Set<String> expectedServices = Stream.of("service4", "Service2")
  }
    assertThat(logFilterList.get(0).methods)
    List<LogFilter> logFilterList = observabilityConfig.getClientLogFilters();
          + "   {\n"
    observabilityConfig.parse(ENABLE_CLOUD_MONITORING);
      + "        \"max_metadata_bytes\": 4096\n"
import java.nio.file.Files;

        .collect(Collectors.toCollection(HashSet::new));
import java.util.stream.Stream;
    assertFalse(observabilityConfig.isEnableCloudLogging());
          + "        \"max_metadata_bytes\": 20,\n"
          + "    \"project_id\": \"grpc-testing\",\n"
package io.grpc.gcp.observability;
          + "    }\n"
import io.opencensus.trace.samplers.Samplers;
      observabilityConfig.parseFile(configFile.getAbsolutePath());
    assertThat(customTags).hasSize(3);
  private static final String SERVER_LOG_FILTERS = "{\n"
        .isEqualTo(Collections.singleton("service1/Method2"));
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(logFilters.get(1).headerBytes).isEqualTo(0);
    File configFile = tempFolder.newFile();
    assertThat(logFilterList.get(0).excludePattern).isFalse();
  public void enableCloudMonitoringAndTracing() throws IOException {
      + "    \"cloud_trace\": {\n"
    observabilityConfig.parse(PROJECT_ID);
    assertThat(logFilterList.get(1).messageBytes).isEqualTo(0);
      + "}";
  private static final String TRACING_NEVER_SAMPLER = "{\n"


      + "        \"exclude\": true\n"
          + "    \"project_id\": \"grpc-testing\",\n"
    try {
 *
  }
    }
      + "      \"sampling_rate\": 1.00\n"
    assertThat(serverLogFilters).hasSize(1);
    assertThat(logFilters.get(1).methods)
    Sampler sampler = observabilityConfig.getSampler();

  private static final String PROJECT_ID = "{\n"
    assertThat(serverLogFilters.get(0).messageBytes).isEqualTo(64);
    List<LogFilter> logFilters = observabilityConfig.getClientLogFilters();
          + "    \"cloud_logging\": {},\n"
import java.util.HashSet;

  @Test
        .collect(Collectors.toCollection(HashSet::new));
    assertThat(logFilters.get(0).messageBytes).isEqualTo(2048);
  @Test
    assertThat(logFilterList.get(0).headerBytes).isEqualTo(16);
    assertThat(logFilters).hasSize(2);
          "invalid service or method filter");
 * You may obtain a copy of the License at
    File configFile = tempFolder.newFile();
          + "    \"cloud_logging\": {\n"
import static org.junit.Assert.assertFalse;

          + "    \"client_rpc_events\": [{\n"
    assertThat(logFilterList.get(1).matchAll).isFalse();
  public void alwaysSampler() throws IOException {
      + "    }\n"
      observabilityConfig.parse(GLOBAL_TRACING_BAD_PROBABILISTIC_SAMPLER);
          + "    ]\n"

    observabilityConfig.parse(TRACING_PROBABILISTIC_SAMPLER);
    assertTrue(observabilityConfig.isEnableCloudLogging());
    assertTrue(observabilityConfig.isEnableCloudLogging());
      + "    \"cloud_logging\": {}\n"

