/**

      }
import io.grpc.internal.JsonParser;
import com.google.api.gax.batching.FlowController;
      addTraceData(grpcLogEntryBuilder, spanContext);
import java.util.Collections;
  }

    } catch (Exception e) {
  /** Lazily initialize cloud logging client to avoid circular initialization. Because cloud
  @VisibleForTesting
    this.servicesToExclude = checkNotNull(servicesToExclude, "servicesToExclude");
import com.google.common.annotations.VisibleForTesting;
            loggingDefaultBatchingSettings.getFlowControlSettings().toBuilder()
    if (!isTraceEnabled) {
   * Writes logs to GCP Cloud Logging.
 *
 * limitations under the License.
 * Copyright 2022 The gRPC Authors

    try {
      return;
        }
  /**
      "microservices.googleapis.com%2Fobservability%2Fgrpc";
   * Retrieves a single instance of GcpLogSink.
import com.google.common.collect.ImmutableMap;
  public void write(GrpcLogRecord logProto, SpanContext spanContext) {
      TraceLoggingHelper traceLoggingHelper) {
   *
              .setLogName(DEFAULT_LOG_NAME)
      LogEntry.Builder grpcLogEntryBuilder =

import java.util.Map;
      // TODO(DNVindhya): make sure all (int, long) values are not displayed as double
    traceLoggingHelper.enhanceLogEntry(builder, spanContext);
public class GcpLogSink implements Sink {
    this.projectId = projectId;
    }
      if (!customTags.isEmpty()) {
import java.util.Collection;
      logger.log(Level.SEVERE, "Caught exception while closing", e);
        .writeLogEntriesSettings().getBatchingSettings();

    } catch (FlowController.FlowControlRuntimeException e) {
  @SuppressWarnings("unchecked")
   * @param servicesToExclude service names for which log entries should not be generated
  @VisibleForTesting
 * Sink for Google Cloud Logging.

  private final Logger logger = Logger.getLogger(GcpLogSink.class.getName());
   * Closes Cloud Logging Client.
  @Override
    this.traceLoggingHelper = traceLoggingHelper;
  GcpLogSink(Logging loggingClient, String projectId,

      logger.log(Level.SEVERE, "Log entry = ", grpcLogEntryString);
    }
      }
   * @param projectId GCP project id to write logs
      synchronized (this) {
  }
 *
    if (!Strings.isNullOrEmpty(projectId)) {
                .build()).build();
import org.threeten.bp.Duration;
  private static final String DEFAULT_LOG_NAME =
  }

 * you may not use this file except in compliance with the License.
import io.grpc.gcp.observability.ObservabilityConfig;
    builder.setBatchingSettings(grpcLoggingVBatchingSettings);
      synchronized (this) {
    LoggingOptions.Builder builder = LoggingOptions.newBuilder();
                .setLimitExceededBehavior(FlowController.LimitExceededBehavior.ThrowException)
  }
import com.google.cloud.logging.Severity;
    return builder.build().getService();
    BatchingSettings loggingDefaultBatchingSettings = LoggingServiceV2StubSettings.newBuilder()
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
      GrpcLogRecord.EventType eventType = logProto.getType();
  void addTraceData(LogEntry.Builder builder, SpanContext spanContext) {
 * See the License for the specific language governing permissions and
  private final TraceLoggingHelper traceLoggingHelper;
    this.gcpLoggingClient = loggingClient;

import com.google.common.base.Strings;
   * logging APIs also uses gRPC. */
import com.google.cloud.logging.LogEntry;
              .setTimestamp(Instant.now());
      // For now, every value is being converted as string because of JsonFormat.printer().print
    this.isTraceEnabled = config.isEnableCloudTracing();

   */
      ObservabilityConfig config, Collection<String> servicesToExclude,
              .setSeverity(DEFAULT_LOG_LEVEL)
import java.util.logging.Logger;
import io.grpc.observabilitylog.v1.GrpcLogRecord;
        logger.log(Level.FINEST, "Writing gRPC event : {0} to Cloud Logging", eventType);
import com.google.api.gax.batching.BatchingSettings;

    String recordJson = printer.print(logProto);
      ObservabilityConfig config, Collection<String> servicesToExclude,
    if (customTags != null) {
    if (gcpLoggingClient == null) {
 * You may obtain a copy of the License at
        grpcLogEntryString = grpcLogEntry.toStructuredJsonString();
        gcpLoggingClient.write(Collections.singleton(grpcLogEntry));
      Map<String, Object> logProtoMap = protoToMapConverter(logProto);

    }
  private final String projectId;
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.cloud.logging.LoggingOptions;
      tagsBuilder.putAll(customTags);
import com.google.cloud.logging.Payload.JsonPayload;
      return;
    // Custom batching settings
      TraceLoggingHelper traceLoggingHelper) {
      if (grpcLogEntry != null) {
    }

    this.customTags = getCustomTags(config.getCustomTags());
    ImmutableMap.Builder<String, String> tagsBuilder = ImmutableMap.builder();
        if (gcpLoggingClient == null) {
      }
  }
    }
}
    LogEntry grpcLogEntry = null;
      logger.log(Level.WARNING, "Attempt to close after GcpLogSink is closed.");
package io.grpc.gcp.observability.logging;
                .setMaxOutstandingRequestBytes(52428800L) //50 MiB
          gcpLoggingClient = createLoggingClient();
  public GcpLogSink(String projectId,
import static com.google.common.base.Preconditions.checkNotNull;

    if (gcpLoggingClient == null) {
 */
import java.util.logging.Level;
    } catch (Exception e) {
    }
 *
import com.google.cloud.logging.Logging;
    }
@Internal
  public synchronized void close() {

  private volatile Logging gcpLoggingClient;
    return (Map<String, Object>) JsonParser.parse(recordJson);
    this(projectId, config, servicesToExclude, traceLoggingHelper);
  }
import com.google.cloud.logging.v2.stub.LoggingServiceV2StubSettings;
/*
      builder.setProjectId(projectId);
    return tagsBuilder.buildOrThrow();
   * @param logProto gRPC logging proto containing the message to be logged
import io.grpc.Internal;
      return;
  static Map<String, String> getCustomTags(Map<String, String> customTags) {
    }
    BatchingSettings grpcLoggingVBatchingSettings = loggingDefaultBatchingSettings.toBuilder()
      String grpcLogEntryString = null;


import java.io.IOException;
  /**
   */
  private final Collection<String> servicesToExclude;
  private final Map<String, String> customTags;
    JsonFormat.Printer printer = JsonFormat.printer();
 */
  private Map<String, Object> protoToMapConverter(GrpcLogRecord logProto)
import com.google.protobuf.util.JsonFormat;

 *     http://www.apache.org/licenses/LICENSE-2.0
import io.opencensus.trace.SpanContext;
      grpcLogEntry = grpcLogEntryBuilder.build();
      throws IOException {
      gcpLoggingClient.close();
  private final boolean isTraceEnabled;
 * Unless required by applicable law or agreed to in writing, software
          LogEntry.newBuilder(JsonPayload.of(logProtoMap))
  @Override
      }
        .setDelayThreshold(Duration.ofSeconds(1L)).setFlowControlSettings(
  private static final Severity DEFAULT_LOG_LEVEL = Severity.DEBUG;
  /**
    try {
      logger.log(Level.SEVERE, "Limit exceeded while writing log entry to cloud logging");
   *
 * Licensed under the Apache License, Version 2.0 (the "License");
  }

  Logging createLoggingClient() {
import java.time.Instant;
      logger.log(Level.SEVERE, "Caught exception while writing to Cloud Logging", e);
        grpcLogEntryBuilder.setLabels(customTags);
    if (servicesToExclude.contains(logProto.getServiceName())) {
