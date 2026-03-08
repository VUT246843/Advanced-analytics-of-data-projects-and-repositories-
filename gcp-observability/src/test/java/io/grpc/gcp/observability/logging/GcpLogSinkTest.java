      .putFields("callId", Value.newBuilder().setStringValue(CALL_ID).build())
  }

    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
      assertThat(entry.getLabels()).isEqualTo(expectedEmptyLabels);
  private ObservabilityConfig mockConfig;
import io.opencensus.trace.TraceOptions;
    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
import static org.mockito.Mockito.verify;
    String projectId = "PROJECT";
        mockConfig, Collections.emptySet(), new TraceLoggingHelper(DEST_PROJECT_NAME));
    mockSink.write(LOG_PROTO, null);
      .putFields("logger", Value.newBuilder().setStringValue(
import org.mockito.Mock;
    sink.write(LOG_PROTO, null);
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
      assertThat(entry.getPayload().getData()).isEqualTo(EXPECTED_STRUCT_LOG_PROTO);
    Map<String, String> expectedEmptyLabels = new HashMap<>();
  private static final Struct EXPECTED_STRUCT_LOG_PROTO = Struct.newBuilder()

    verifyNoMoreInteractions(mockLogging);
  private static final String SERVICE_NAME = "service";
      assertThat(entry.getLogName()).isEqualTo(EXPECTED_LOG_NAME);


  private static final long SEQ_ID = 1;
 * See the License for the specific language governing permissions and
    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
import java.util.Map;
    }
    // Client log with default span context
  }
    when(mockConfig.isEnableCloudTracing()).thenReturn(true);
  public void verifyWrite() throws Exception {
    }
        TraceId.fromLowerBase16("4c6af40c499951eb7de2777ba1e4fefa"),
        Tracestate.builder().build());
import io.grpc.gcp.observability.ObservabilityConfig;

  private static final Duration TIMEOUT = Durations.fromMillis(1234);
import com.google.cloud.logging.LogEntry;
  }
  public void verifyNoTraceDataInLogs_withTraceDisabled() throws Exception {
          .putFields("timeout", Value.newBuilder().setStringValue("1.234s").build())
import com.google.protobuf.Struct;
  private Logging mockLogging;
      LogEntry entry = it.next();
    sink.write(LOG_PROTO, null);
  @Mock
    mockSink.write(serverLogProto , SpanContext.INVALID);

    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
    Sink mockSink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
      assertThat(entry.getTraceSampled()).isFalse();

import java.util.Iterator;
    when(mockConfig.isEnableCloudTracing()).thenReturn(false);
  }

        mockConfig, Collections.emptySet(), traceLoggingHelper);
    System.out.println(logEntrySetCaptor.getValue());

  @SuppressWarnings("unchecked")
      LogEntry entry = it.next();
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
      LogEntry entry = it.next();
  @Test
  @Test
  @SuppressWarnings("unchecked")
    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
import io.opencensus.trace.TraceId;

    CharSequence spanIdSeq = "de52e84d13dd232d";
  }
  }
 *
    TraceLoggingHelper traceLoggingHelper = new TraceLoggingHelper(DEST_PROJECT_NAME);
  @Test
    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());
 *
import com.google.cloud.logging.Logging;
  public final MockitoRule mockito = MockitoJUnit.rule();
    sink.close();
      LogEntry entry = it.next();
    sink.write(LOG_PROTO, null);
    verifyNoMoreInteractions(mockLogging);
    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
    GcpLogSink sink = new GcpLogSink(mockLogging, projectId,
        TraceOptions.builder().setIsSampled(true).build(),
      .setMethodName(METHOD_NAME)
        mockConfig, Collections.emptySet(), new TraceLoggingHelper(DEST_PROJECT_NAME));
    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());

      .setPayload(io.grpc.observabilitylog.v1.Payload.newBuilder().setTimeout(TIMEOUT))
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;
        (Class) Collection.class);
  private static final String DEST_PROJECT_NAME = "PROJECT";
    }
  public void verifyWriteWithTags() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.mockito.Mockito.verifyNoInteractions;

      .setType(EventType.CLIENT_HEADER)
/**
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
    Map<String, String> expectedLabels = GcpLogSink.getCustomTags(emptyCustomTags
    );
  private static final GrpcLogRecord LOG_PROTO = GrpcLogRecord.newBuilder()
      .build();
import io.opencensus.trace.SpanId;
      assertThat(entry.getLogName()).isEqualTo(EXPECTED_LOG_NAME);
    when(mockConfig.getCustomTags()).thenReturn(emptyCustomTags);
import static org.mockito.Mockito.when;
      assertThat(entry.getPayload().getData()).isEqualTo(EXPECTED_STRUCT_LOG_PROTO);
      LogEntry entry = it.next();
    }
import org.junit.Rule;
      assertThat(entry.getTrace()).isEqualTo(expectedTrace);
  public void emptyCustomTags_setSourceProject() {
    SpanId spanId = SpanId.fromLowerBase16(spanIdSeq);
  @Rule
    sink.write(LOG_PROTO, null);
import org.mockito.ArgumentCaptor;
    GcpLogSink sink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
    // Server log
        "projects/" + DEST_PROJECT_NAME + "/traces/00000000000000000000000000000000";

    mockSink.write(LOG_PROTO, validSpanContext);
 */
  }
import com.google.protobuf.Value;
        TraceOptions.builder().setIsSampled(traceSampled).build(),
        SpanId.fromLowerBase16("de52e84d13dd232d"),

 * Unless required by applicable law or agreed to in writing, software

        (Class) Collection.class);
import java.util.Collections;
import org.mockito.junit.MockitoJUnit;
  @Test
      .setServiceName(SERVICE_NAME)
      LogEntry entry = it.next();
    String expectedTrace = "projects/" + DEST_PROJECT_NAME + "/traces/" + traceIdSeq;
import io.opencensus.trace.SpanContext;
    verify(mockLogging).close();
    mockSink.write(LOG_PROTO, validSpanContext);
import java.util.HashMap;
  private static final String AUTHORITY = "authority";
    TraceLoggingHelper traceLoggingHelper = new TraceLoggingHelper(DEST_PROJECT_NAME);
      .build();
    SpanContext validSpanContext = SpanContext.create(
      assertThat(entry.getSpanId()).isEqualTo("" + spanIdSeq);
      assertThat(entry.getPayload().getData()).isEqualTo(EXPECTED_STRUCT_LOG_PROTO);
        mockConfig, Collections.emptySet(), traceLoggingHelper);
    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());
      "microservices.googleapis.com%2Fobservability%2Fgrpc";
import org.mockito.junit.MockitoRule;
import com.google.protobuf.Duration;
      assertThat(entry.getTrace()).isNull(); // Field not present
  @Test
      LogEntry entry = it.next();
  @SuppressWarnings("unchecked")
      ImmutableMap.of("KEY1", "Value1",
      assertThat(entry.getTraceSampled()).isFalse(); // Default value
      LogEntry entry = it.next();
    }
        (Class) Collection.class);
      .putFields("sequenceId", Value.newBuilder().setStringValue(String.valueOf(SEQ_ID)).build())
@RunWith(JUnit4.class)
  public void verifyExclude() throws Exception {
    }
  }
      .setSequenceId(SEQ_ID)
  @SuppressWarnings("unchecked")

import java.util.Collection;
 * Licensed under the Apache License, Version 2.0 (the "License");
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
 */
  @Test
        (Class) Collection.class);
        Tracestate.builder().build());

      assertThat(entry.getPayload().getData()).isEqualTo(EXPECTED_STRUCT_LOG_PROTO);
 * You may obtain a copy of the License at
  public void verifyTraceDataLogs_withNullSpanContext() throws Exception {
    TraceLoggingHelper traceLoggingHelper = new TraceLoggingHelper(DEST_PROJECT_NAME);
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
    }
  private static final ImmutableMap<String, String> CUSTOM_TAGS =

    GcpLogSink sink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
    sink.write(LOG_PROTO, null);
  private static final String EXPECTED_LOG_NAME =
 * distributed under the License is distributed on an "AS IS" BASIS,
          String.valueOf(EventType.CLIENT_HEADER)).build())
  public void emptyCustomTags_labelsNotSet() {

    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());
      .putFields("type", Value.newBuilder().setStringValue(
    verifyNoInteractions(mockLogging);
    boolean traceSampled = true;
      assertThat(entry.getLabels()).isEqualTo(expectedLabels);
    GcpLogSink sink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
  @Mock
import static org.mockito.Mockito.verifyNoMoreInteractions;
    SpanContext validSpanContext = SpanContext.create(traceId, spanId,
/*
 * Tests for {@link GcpLogSink}.

public class GcpLogSinkTest {
import org.junit.runner.RunWith;
    when(mockConfig.getCustomTags()).thenReturn(CUSTOM_TAGS);
    mockSink.write(LOG_PROTO , SpanContext.INVALID);
    Map<String, String> emptyCustomTags = null;
    String expectedSpanId = "0000000000000000";
    String expectedTrace =

      .putFields("authority", Value.newBuilder().setStringValue(AUTHORITY).build())
    TraceId traceId = TraceId.fromLowerBase16(traceIdSeq);
      assertThat(entry.getSpanId()).isEqualTo(expectedSpanId);
  @Test
          .build();
      assertThat(entry.getPayload().getData()).isEqualTo(EXPECTED_STRUCT_LOG_PROTO);
        mockConfig, Collections.singleton("service"), new TraceLoggingHelper(DEST_PROJECT_NAME));
      assertThat(entry.getSpanId()).isEqualTo(expectedSpanId);
  public void verifyClose() throws Exception {
  private static final Struct struct =
    GrpcLogRecord serverLogProto = LOG_PROTO.toBuilder().setLogger(EventLogger.SERVER).build();

      .putFields("serviceName", Value.newBuilder().setStringValue(SERVICE_NAME).build())
import static org.mockito.Mockito.times;
      assertThat(entry.getLabels()).isEqualTo(CUSTOM_TAGS);
    Sink mockSink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
  //       .putFields("timeout", Value.newBuilder().setStringValue("1.234s").build())
  }
    verifyNoMoreInteractions(mockLogging);
      assertThat(entry.getTrace()).isEqualTo(expectedTrace);
      .putFields("methodName", Value.newBuilder().setStringValue(METHOD_NAME).build())
 * limitations under the License.
        mockConfig, Collections.emptySet(), traceLoggingHelper);
      assertThat(entry.getTraceSampled()).isFalse();
import io.grpc.observabilitylog.v1.GrpcLogRecord;

    when(mockConfig.getCustomTags()).thenReturn(CUSTOM_TAGS);
import org.junit.runners.JUnit4;
import io.opencensus.trace.Tracestate;
package io.grpc.gcp.observability.logging;

      assertThat(entry.getTraceSampled()).isEqualTo(traceSampled);
        mockConfig, Collections.emptySet(), new TraceLoggingHelper(DEST_PROJECT_NAME));
      Struct.newBuilder()
    Map<String, String> emptyCustomTags = null;

  @Test
    Sink mockSink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
    }
      .putFields("payload", Value.newBuilder().setStructValue(struct).build())

import com.google.common.collect.ImmutableMap;
 * Copyright 2022 The gRPC Authors
      assertThat(entry.getPayload().getData()).isEqualTo(EXPECTED_STRUCT_LOG_PROTO);
 * you may not use this file except in compliance with the License.
          String.valueOf(EventLogger.CLIENT)).build())

    GcpLogSink sink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
      .setAuthority(AUTHORITY)
    verify(mockLogging, times(1)).write(anyIterable());

}
 *
  private static final String CALL_ID = "d155e885-9587-4e77-81f7-3aa5a443d47f";
      .setCallId(CALL_ID)
  @SuppressWarnings("unchecked")
      assertThat(entry.getSpanId()).isNull(); // Field not present
  @SuppressWarnings("unchecked")
    for (Iterator<LogEntry> it = logEntrySetCaptor.getValue().iterator(); it.hasNext(); ) {
    when(mockConfig.isEnableCloudTracing()).thenReturn(true);
    Sink mockSink = new GcpLogSink(mockLogging, DEST_PROJECT_NAME,
      "KEY2", "VALUE2");
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());

    verify(mockLogging, times(2)).write(logEntrySetCaptor.capture());
  public void verifyTraceDataInLogs_withValidSpanContext() throws Exception {
      assertThat(entry.getTrace()).isEqualTo(expectedTrace);
    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
        (Class) Collection.class);
    when(mockConfig.getCustomTags()).thenReturn(emptyCustomTags);
import org.junit.Test;
    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());
        (Class) Collection.class);

import static com.google.common.truth.Truth.assertThat;
    verify(mockLogging, times(1)).write(logEntrySetCaptor.capture());
import static org.mockito.ArgumentMatchers.anyIterable;
        (Class) Collection.class);
    ArgumentCaptor<Collection<LogEntry>> logEntrySetCaptor = ArgumentCaptor.forClass(
        mockConfig, Collections.emptySet(), new TraceLoggingHelper(DEST_PROJECT_NAME));
  @SuppressWarnings("unchecked")
  private static final String METHOD_NAME = "method";
  @Test
        mockConfig, Collections.emptySet(), new TraceLoggingHelper(DEST_PROJECT_NAME));
      .setLogger(EventLogger.CLIENT)
  // gRPC is expected to always use this log name when reporting to GCP cloud logging.
    CharSequence traceIdSeq = "4c6af40c499951eb7de2777ba1e4fefa";
import com.google.protobuf.util.Durations;
