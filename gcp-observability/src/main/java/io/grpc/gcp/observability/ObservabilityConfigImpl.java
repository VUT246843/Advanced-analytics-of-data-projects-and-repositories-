      clientLogFilters = Collections.emptyList();
  }
      return;

      wildCardFilter = extractMethodOrServicePattern(
      } else {
  public boolean isEnableCloudTracing() {
      parseLoggingObject(rawCloudLoggingObject, clientFiltersBuilder, serverFiltersBuilder);
 * you may not use this file except in compliance with the License.
    parse(configFileContent);
    }
    }
import com.google.common.collect.ImmutableList;
 *
    return config;
    Map<String, ?> rawCloudMonitoringObject = JsonUtil.getObject(config, "cloud_monitoring");
      enableCloudTracing = true;
final class ObservabilityConfigImpl implements ObservabilityConfig {
    if (clientLogFilters == null) {
  private static void parseLoggingObject(
    if (methodsList != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    ImmutableMap.Builder<String, String> builder = new ImmutableMap.Builder<>();

    String configFileContent =
  }


  @Override
  @Override
        maxMessageBytes != null ? maxMessageBytes.intValue() : 0,
    List<String> methodsList = JsonUtil.getListOfStrings(logFilterMap, "methods");
  private boolean enableCloudMonitoring = false;

      clientLogFilters = Collections.emptyList();
          "'labels' needs to be a map of <string, string>");
      ImmutableSet.Builder<String> methodsSetBuilder) {
import com.google.common.collect.ImmutableMap;
  }
        servicesSetBuilder.build(),
  private String projectId = null;
    }
    Map<String, ?> rawCloudLoggingObject = JsonUtil.getObject(config, "cloud_logging");


    return enableCloudTracing;
  }
  private static final Pattern METHOD_NAME_REGEX =
 *
}
      enableCloudMonitoring = true;
 * You may obtain a copy of the License at
      } else if ("*".equals(matcher.group(5))) {
  private List<LogFilter> clientLogFilters;
    if (rawCustomTagsObject != null) {
    List<Map<String, ?>> jsonRpcEvents = JsonUtil.checkObjectList(rpcEvents);
  private static Map<String, String> parseCustomTags(Map<String, ?> rawCustomTags) {
      config.parseFile(configFile);

    if (serverLogFilters == null) {
    Sampler defaultSampler = Samplers.probabilitySampler(0.0);
import java.nio.file.Files;
    return globalFilter;
  private static String fetchProjectId(String configProjectId) {
  void parse(String config) throws IOException {
      checkArgument(
      filters.add(parseJsonLogFilter(jsonClientRpcEvent));
import io.grpc.internal.JsonUtil;
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (rpcEvents == null) {
        excludeFilter);

import java.util.regex.Pattern;
  }

  private static boolean extractMethodOrServicePattern(List<String> patternList, boolean exclude,
      .getLogger(ObservabilityConfigImpl.class.getName());
  @Override
 * Unless required by applicable law or agreed to in writing, software
    if (config.isEmpty()) {

  private boolean enableCloudLogging = false;


    return new LogFilter(
  }
    // {@link io.opencensus.trace.samplers.ProbabilitySampler#shouldSample}
    String projectId = configProjectId != null ? configProjectId : getDefaultGcpProjectId();
import java.io.IOException;
  }
    boolean globalFilter = false;
import io.opencensus.trace.Sampler;
  }
      sampler = parseTracingObject(rawCloudTracingObject);
  }
    if (rawCloudMonitoringObject != null) {

  @Override
  private static final String CONFIG_FILE_ENV_VAR_NAME = "GRPC_GCP_OBSERVABILITY_CONFIG_FILE";
      }
  @Override
    return projectId;
    }
    return 1 - samplingRate < EPSILON ? Samplers.alwaysSample()
        globalFilter = true;
/**
    ObservabilityConfigImpl config = new ObservabilityConfigImpl();

      serverLogFilters = serverFiltersBuilder.build();
 *     http://www.apache.org/licenses/LICENSE-2.0

    }
  @Override
    ImmutableSet.Builder<String> servicesSetBuilder = new ImmutableSet.Builder<>();
      builder.put(entry.getKey(), (String) entry.getValue());
    }

    return sampler;

import com.google.cloud.ServiceOptions;
    String configFile = System.getenv(CONFIG_FILE_ENV_VAR_NAME);
      return;
  @Override
  private List<LogFilter> serverLogFilters;
      customTags = Collections.emptyMap();
  }
      Map<String, ?> rawLoggingConfig,
  // Tolerance for floating-point comparisons.
  private Map<String, String> customTags;
  public boolean isEnableCloudMonitoring() {
    return builder.build();
      config.parse(System.getenv(CONFIG_ENV_VAR_NAME));

  }
    return customTags;
  public List<LogFilter> getClientLogFilters() {
    }
    return clientLogFilters;
  private static LogFilter parseJsonLogFilter(Map<String, ?> logFilterMap) {
    // Using alwaysSample() instead of probabilitySampler() because according to
  private static final Logger logger = Logger
      if ("*".equals(methodOrServicePattern)) {
    return enableCloudLogging;
    Integer maxMessageBytes = JsonUtil.getNumberAsInteger(logFilterMap, "max_message_bytes");
    ImmutableSet.Builder<String> methodsSetBuilder = new ImmutableSet.Builder<>();
    }
    checkArgument(config != null, CONFIG_ENV_VAR_NAME + " value is null!");
        : Samplers.probabilitySampler(samplingRate);
      serverLogFilters = Collections.emptyList();
  static ObservabilityConfigImpl getInstance() throws IOException {
    return enableCloudMonitoring;
          entry.getValue() instanceof String,
  }
        wildCardFilter,
      ImmutableList.Builder<LogFilter> clientFiltersBuilder = new ImmutableList.Builder<>();
      enableCloudLogging = true;
  }
import java.util.Collections;
  }
  private static final String CONFIG_ENV_VAR_NAME = "GRPC_GCP_OBSERVABILITY_CONFIG";
    if (samplingRate == null) {
    checkArgument(config != null, "Invalid configuration");
    for (Map.Entry<String, ?> entry: rawCustomTags.entrySet()) {
  public List<LogFilter> getServerLogFilters() {
 *
      clientLogFilters = clientFiltersBuilder.build();

    boolean excludeFilter =

    }
      serverLogFilters = Collections.emptyList();
  @SuppressWarnings("unchecked")

    if (customTags == null) {
    }
  public String getProjectId() {
 * See the License for the specific language governing permissions and
    return ServiceOptions.getDefaultProjectId();

    return serverLogFilters;
  }
    }
 * gRPC GcpObservability configuration processor.
      ImmutableList.Builder<LogFilter> serverFiltersBuilder = new ImmutableList.Builder<>();
package io.grpc.gcp.observability;
import java.util.logging.Level;
  public Sampler getSampler() {
      customTags = Collections.emptyMap();
        checkArgument(!exclude, "cannot have 'exclude' and '*' wildcard in the same filter");

  }

    projectId = fetchProjectId(JsonUtil.getString(config, "project_id"));
        methodsSetBuilder.build(),
    boolean wildCardFilter = false;
    // If project_id is not specified in config, get default GCP project id from the environment
 * limitations under the License.
    return projectId;
    for (String methodOrServicePattern : patternList) {
    Integer maxHeaderBytes = JsonUtil.getNumberAsInteger(logFilterMap, "max_metadata_bytes");
    Map<String, ?> rawCustomTagsObject = JsonUtil.getObject(config, "labels");
  void parseFile(String configFile) throws IOException {
    parseRpcEvents(JsonUtil.getList(rawLoggingConfig, "client_rpc_events"), clientFilters);
        methodsSetBuilder.add(methodOrServicePattern);
import com.google.common.collect.ImmutableSet;
 */

/*
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } else {
        "'sampling_rate' needs to be between [0.0, 1.0]");
import java.util.Map;
import java.util.List;
import java.util.logging.Logger;
import java.nio.file.Paths;
  public boolean isEnableCloudLogging() {
    parseRpcEvents(JsonUtil.getList(rawLoggingConfig, "server_rpc_events"), serverFilters);
        servicesSetBuilder.add(service);
    parseConfig((Map<String, ?>) JsonParser.parse(config));
 */

 * Copyright 2022 The gRPC Authors
  }
  @Override
      Pattern.compile("^([*])|((([\\w.]+)/((?:\\w+)|[*])))$");
        new String(Files.readAllBytes(Paths.get(configFile)), StandardCharsets.UTF_8);
  private static final double EPSILON = 1e-6;
      customTags = parseCustomTags(rawCustomTagsObject);
      ImmutableSet.Builder<String> servicesSetBuilder,
    if (rawCloudLoggingObject != null) {
        maxHeaderBytes != null ? maxHeaderBytes.intValue() : 0,
    Map<String, ?> rawCloudTracingObject = JsonUtil.getObject(config, "cloud_trace");
  }

  }

import java.nio.charset.StandardCharsets;
    if (rawCloudTracingObject != null) {

      ImmutableList.Builder<LogFilter> serverFilters) {
    for (Map<String, ?> jsonClientRpcEvent : jsonRpcEvents) {
    checkArgument(samplingRate >= 0.0 && samplingRate <= 1.0,
    if (configFile != null) {
          matcher.matches(), "invalid service or method filter : " + methodOrServicePattern);
      return defaultSampler;
    }

              methodsList, excludeFilter, servicesSetBuilder, methodsSetBuilder);
  private boolean enableCloudTracing = false;
  private static void parseRpcEvents(List<?> rpcEvents, ImmutableList.Builder<LogFilter> filters) {
  private static Sampler parseTracingObject(Map<String, ?> rawCloudTracingConfig) {
    }
  public Map<String, String> getCustomTags() {
      ImmutableList.Builder<LogFilter> clientFilters,
    checkArgument(projectId != null, "Unable to detect project_id");
        Boolean.TRUE.equals(JsonUtil.getBoolean(logFilterMap, "exclude"));

    logger.log(Level.FINEST, "Found project ID : ", projectId);
import io.grpc.internal.JsonParser;
  private Sampler sampler;
  private static String getDefaultGcpProjectId() {
      checkArgument(
      Matcher matcher = METHOD_NAME_REGEX.matcher(methodOrServicePattern);
import static com.google.common.base.Preconditions.checkArgument;
    }
  private void parseConfig(Map<String, ?> config) {
    // there is a (very) small chance of *not* sampling if probability = 1.00.
        String service = matcher.group(4);
    Double samplingRate = JsonUtil.getNumberAsDouble(rawCloudTracingConfig, "sampling_rate");
    checkArgument(!configFileContent.isEmpty(), CONFIG_FILE_ENV_VAR_NAME + " is empty!");


    }
import io.opencensus.trace.samplers.Samplers;
import java.util.regex.Matcher;
