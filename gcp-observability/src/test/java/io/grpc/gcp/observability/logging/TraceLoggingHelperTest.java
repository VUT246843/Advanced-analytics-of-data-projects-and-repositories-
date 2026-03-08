
  public void setUp() {
 * You may obtain a copy of the License at
package io.grpc.gcp.observability.logging;
    assertThat(logEntry.getSpanId()).isEqualTo("731e102335b7a5a0");
    assertThat(logEntry.getTrace())
    SpanContext spanContext = SpanContext.create(
  }
    traceLoggingHelper.enhanceLogEntry(logEntryBuilder, spanContext);
 */
import io.opencensus.trace.Tracestate;
      SpanContext spanContext) {
import org.junit.runner.RunWith;
import com.google.cloud.logging.LogEntry;
  public void enhanceLogEntry_AddBlankSpanContextToLogEntry() {
  @Test
  private static LogEntry getEnhancedLogEntry(TraceLoggingHelper traceLoggingHelper,
 */
 *
    assertThat(logEntry.getSpanId()).isEqualTo("de52e84d13dd232d");
import io.opencensus.trace.SpanContext;
}

        SpanId.fromLowerBase16("de52e84d13dd232d"),
import io.opencensus.trace.TraceOptions;
 *
    LogEntry logEntry = getEnhancedLogEntry(traceLoggingHelper, spanContext);
  private static final String PROJECT = "PROJECT";

 * Tests for {@link TraceLoggingHelper}.
import org.junit.Test;

        EMPTY_TRACESTATE);
 * distributed under the License is distributed on an "AS IS" BASIS,
    return logEntryBuilder.build();
  }
        .isEqualTo("projects/PROJECT/traces/5ce724c382c136b2a67bb447e6a6bd27");
 * See the License for the specific language governing permissions and
/*

 * Licensed under the Apache License, Version 2.0 (the "License");
  }

        TraceOptions.builder().setIsSampled(false).build(),
 *
@RunWith(JUnit4.class)
  @Test
import static com.google.common.truth.Truth.assertThat;
        .isEqualTo("projects/PROJECT/traces/00000000000000000000000000000000");
  @Test
 * you may not use this file except in compliance with the License.
import io.opencensus.trace.TraceId;
import org.junit.runners.JUnit4;

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(logEntry.getTrace())
        TraceOptions.builder().setIsSampled(true).build(),
  }
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.Before;

        EMPTY_TRACESTATE);
        TraceId.fromLowerBase16("5ce724c382c136b2a67bb447e6a6bd27"),
        SpanId.fromLowerBase16("731e102335b7a5a0"),

public class TraceLoggingHelperTest {
  @Before
    LogEntry logEntry = getEnhancedLogEntry(traceLoggingHelper, spanContext);
  public void enhanceLogEntry_AddNonSampledSpanContextToLogEntry() {
import io.opencensus.trace.SpanId;
    assertThat(logEntry.getTraceSampled()).isTrue();
  private static TraceLoggingHelper traceLoggingHelper;
 * Unless required by applicable law or agreed to in writing, software
    LogEntry logEntry = getEnhancedLogEntry(traceLoggingHelper, spanContext);
    SpanContext spanContext = SpanContext.create(
    assertThat(logEntry.getSpanId()).isEqualTo("0000000000000000");
    assertThat(logEntry.getTraceSampled()).isFalse();
        TraceId.fromLowerBase16("649a8a64db2d0c757fd06bb1bfe84e2c"),
    assertThat(logEntry.getTrace())
  }
  public void enhanceLogEntry_AddSampledSpanContextToLogEntry() {
    traceLoggingHelper = new TraceLoggingHelper(PROJECT);
    assertThat(logEntry.getTraceSampled()).isFalse();
/**

 * Copyright 2023 The gRPC Authors
        .isEqualTo("projects/PROJECT/traces/649a8a64db2d0c757fd06bb1bfe84e2c");
    LogEntry.Builder logEntryBuilder = LogEntry.newBuilder(null);
  private static final Tracestate EMPTY_TRACESTATE = Tracestate.builder().build();
    SpanContext spanContext = SpanContext.INVALID;
