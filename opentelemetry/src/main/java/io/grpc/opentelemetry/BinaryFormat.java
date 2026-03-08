 *                   representing the trace_flags.
  public byte[] toBytes(SpanContext spanContext) {
    TraceFlags traceFlags = TraceFlags.getDefault();
      if (serialized.length < ALL_FORMAT_LENGTH) {
 *               <li>trace_flags = {1};
 *               <li>TraceId: (field_id = 0, len = 16, default = &#34;0000000000000000&#34;) -
 *
 *             <ul>
  private static final int SPAN_ID_OFFSET = SPAN_ID_FIELD_ID_OFFSET + ID_SIZE;
 *               <li>span_id = {97, 98, 99, 100, 101, 102, 103, 104};
import static com.google.common.base.Preconditions.checkNotNull;
    } else {
 *             </ul>
 *
 *                   representing the span_id.
    bytes[VERSION_ID_OFFSET] = VERSION_ID;
  private static final BinaryFormat INSTANCE = new BinaryFormat();
  private static final byte ID_SIZE = 1;
import io.opentelemetry.api.trace.TraceState;
import java.util.Arrays;

 *                   98, 99, 100, 101, 102, 103, 104, 2, 1}

import io.opentelemetry.api.trace.TraceFlags;
 *         <li>version_format: &lt;field&gt;&lt;field&gt;
    return SpanContext.create(traceId, spanId, traceFlags, TraceState.getDefault());
  private static final int REQUIRED_FORMAT_LENGTH = 3 * ID_SIZE + TRACE_ID_SIZE + SPAN_ID_SIZE;
 */
    byte[] bytes = new byte[ALL_FORMAT_LENGTH];
    }

 * You may obtain a copy of the License at
          Arrays.copyOfRange(serialized, pos + ID_SIZE, pos + ID_SIZE + TRACE_ID_SIZE));
      pos += ID_SIZE + TRACE_ID_SIZE;
import io.grpc.Metadata;
 *               <li>{0, 0, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 1, 97,
    if (serialized[pos] == TRACE_ID_FIELD_ID) {
      traceFlags = TraceFlags.fromByte(serialized[pos + ID_SIZE]);
      spanId = SpanId.fromBytes(
  public static BinaryFormat getInstance() {
 * you may not use this file except in compliance with the License.
    checkNotNull(serialized, "bytes");
import io.opentelemetry.api.trace.TraceId;
  private static final byte TRACE_ID_FIELD_ID = 0;
    bytes[SPAN_ID_FIELD_ID_OFFSET] = SPAN_ID_FIELD_ID;
 *                   16-byte array representing the trace_id.
}
 *       <ul>
      throw new IllegalArgumentException("Invalid input: truncated");
 * <ul>
  private static final int TRACE_FLAG_OFFSET = TRACE_FLAG_FIELD_ID_OFFSET + ID_SIZE;
 *               <li>TraceFlags: (field_id = 2, len = 1, default = &#34;0&#34;) - 1-byte array
 *       </ul>
  }
 *   <li>Binary value: &lt;version_id&gt;&lt;version_format&gt;
 *         <li>Fields MUST be encoded using the field id order (smaller to higher).
 * </ul>
  }

import io.opentelemetry.api.trace.SpanId;
  private static final int TRACE_ID_SIZE = TraceId.getLength() / 2;
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
          Arrays.copyOfRange(serialized, pos + ID_SIZE, pos + ID_SIZE + SPAN_ID_SIZE));

      throw new IllegalArgumentException("Invalid input: expected trace ID at offset " + pos);
  private static final int VERSION_ID_OFFSET = 0;
 */
    return bytes;
 * Licensed under the Apache License, Version 2.0 (the "License");


  private static final int TRACE_FLAG_FIELD_ID_OFFSET = SPAN_ID_OFFSET + SPAN_ID_SIZE;
    if (serialized.length == 0 || serialized[0] != VERSION_ID) {
 *   <li>For version_id = 0:
    if (serialized[pos] == SPAN_ID_FIELD_ID) {
    }
 *         <li>Fields:
    checkNotNull(spanContext, "spanContext");
 * Unless required by applicable law or agreed to in writing, software
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   <li>version_id: 1-byte representing the version id.
    System.arraycopy(spanContext.getTraceIdBytes(), 0, bytes, TRACE_ID_OFFSET, TRACE_ID_SIZE);
    bytes[TRACE_ID_FIELD_ID_OFFSET] = TRACE_ID_FIELD_ID;
/**
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
      pos += ID_SIZE + SPAN_ID_SIZE;
    if (serialized.length > pos && serialized[pos] == TRACE_FLAG_FIELD_ID) {
 * <p>BinaryFormat format:
 * Copyright 2024 The gRPC Authors
  private static final int SPAN_ID_SIZE = SpanId.getLength() / 2;
  private static final int TRACE_FLAG_SIZE = TraceFlags.getLength() / 2;
 *         <li>Valid value example:
    } else {
final class BinaryFormat implements Metadata.BinaryMarshaller<SpanContext> {
    bytes[TRACE_FLAG_OFFSET] = spanContext.getTraceFlags().asByte();
      }
 *               <li>trace_id = {64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79}
    System.arraycopy(spanContext.getSpanIdBytes(), 0, bytes, SPAN_ID_OFFSET, SPAN_ID_SIZE);
    String traceId;
  private static final byte TRACE_FLAG_FIELD_ID = 2;
  private static final int TRACE_ID_FIELD_ID_OFFSET = VERSION_ID_OFFSET + ID_SIZE;
  public SpanContext parseBytes(byte[] serialized) {



 *  Binary encoded {@link SpanContext} for context propagation. This is adapted from OpenCensus
 *
      traceId = TraceId.fromBytes(

 *
 *         <li>field_format: &lt;field_id&gt;&lt;field_format&gt;
    int pos = 1;
 *               <li>version_id = 0;
 *               <li>SpanId: (field_id = 1, len = 8, default = &#34;00000000&#34;) - 8-byte array
        throw new IllegalArgumentException("Invalid input: truncated");
/*
package io.grpc.opentelemetry;
    }
  private static final int ALL_FORMAT_LENGTH = REQUIRED_FORMAT_LENGTH + ID_SIZE + TRACE_FLAG_SIZE;
  }
 *             <ul>

  @Override
  private static final byte SPAN_ID_FIELD_ID = 1;
      throw new IllegalArgumentException("Invalid input: expected span ID at offset " + pos);
      throw new IllegalArgumentException("Unsupported version.");
  private static final int TRACE_ID_OFFSET = TRACE_ID_FIELD_ID_OFFSET + ID_SIZE;
  private static final int SPAN_ID_FIELD_ID_OFFSET = TRACE_ID_OFFSET + TRACE_ID_SIZE;
    String spanId;
    bytes[TRACE_FLAG_FIELD_ID_OFFSET] = TRACE_FLAG_FIELD_ID;

    if (serialized.length < REQUIRED_FORMAT_LENGTH) {
    return INSTANCE;
  private static final byte VERSION_ID = 0;
import io.opentelemetry.api.trace.SpanContext;
    }
 *  binary format.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *             </ul>
