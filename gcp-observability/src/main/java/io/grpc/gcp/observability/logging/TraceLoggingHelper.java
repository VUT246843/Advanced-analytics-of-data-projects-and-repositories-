import com.google.common.annotations.VisibleForTesting;
  }
    builder.setTraceSampled(spanContext.getTraceOptions().isSampled());
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
    addTracingData(tracePrefix, spanContext, builder);


  private final String tracePrefix;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      String tracePrefix, SpanContext spanContext, LogEntry.Builder builder) {
 * Copyright 2023 The gRPC Authors
import io.opencensus.trace.SpanContext;
  }
    builder.setTrace(formatTraceId(tracePrefix, spanContext.getTraceId()));
package io.grpc.gcp.observability.logging;
    this.tracePrefix = "projects/" + projectId + "/traces/";;
  private static String formatTraceId(String tracePrefix, TraceId traceId) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
import io.grpc.Internal;
  void enhanceLogEntry(LogEntry.Builder builder, SpanContext spanContext) {
    builder.setSpanId(spanContext.getSpanId().toLowerBase16());

  }
 * See the License for the specific language governing permissions and
 * limitations under the License.
}
  private static void addTracingData(
/*
 *
  @VisibleForTesting
  public TraceLoggingHelper(String projectId) {


 * You may obtain a copy of the License at
import com.google.cloud.logging.LogEntry;
 *     http://www.apache.org/licenses/LICENSE-2.0
 *

    return tracePrefix + traceId.toLowerBase16();
@Internal
import io.opencensus.trace.TraceId;

 * distributed under the License is distributed on an "AS IS" BASIS,
 *

 */
public class TraceLoggingHelper {
