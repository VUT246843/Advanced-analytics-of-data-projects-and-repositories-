import com.google.common.io.BaseEncoding;
        value = getter.get(carrier, GRPC_TRACE_BIN_HEADER);
import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;
import javax.annotation.Nullable;

 * Copyright 2024 The gRPC Authors
    if (getter == null) {
    } else {
 *
    try {
import io.grpc.Metadata;
        b = ((MetadataGetter) getter).getBinary((Metadata) carrier, GRPC_TRACE_BIN_HEADER);
      new GrpcTraceBinContextPropagator(BinaryFormat.getInstance());
  @Override
      }
  }
    SpanContext spanContext;
    }
  @Override
 * text format, depending on the capabilities of the provided {@link TextMapGetter} and
      log.log(Level.FINE, "Set grpc-trace-bin spanContext failed", e);
    } catch (Exception e) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.opentelemetry.context.propagation.TextMapSetter;
  }
 * {@link TextMapSetter}.
 * See the License for the specific language governing permissions and
        return context;

  private static final Logger log = Logger.getLogger(GrpcTraceBinContextPropagator.class.getName());
import java.util.logging.Level;
        log.log(Level.FINE, "Get 'grpc-trace-bin' from getter failed", e);
        log.log(Level.FINE, "Base64-decode spanContext bytes failed", e);
      return context;
 *     http://www.apache.org/licenses/LICENSE-2.0

import com.google.common.annotations.VisibleForTesting;
 *
import io.opentelemetry.context.propagation.TextMapPropagator;
 */
      } catch (Exception e) {
      try {
 *  A {@link TextMapPropagator} for transmitting "grpc-trace-bin" span context.
    this.binaryFormat = checkNotNull(binaryFormat, "binaryFormat");
        }
      } catch (Exception e) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      return context;
    }
import io.grpc.ExperimentalApi;
  }
      }
          return context;
    if (!spanContext.isValid()) {
    try {
        log.log(Level.FINE, "Get 'grpc-trace-bin' from MetadataGetter failed", e);
 *  encoding and decoding will be used when communicating with the carrier API. But gRPC uses
          log.log(Level.FINE, "No grpc-trace-bin present in carrier");
  public <C> void inject(Context context, @Nullable C carrier, TextMapSetter<C> setter) {
 * limitations under the License.
 *  <p>This propagator can transmit the "grpc-trace-bin" context in either binary or Base64-encoded
import io.opentelemetry.context.propagation.TextMapGetter;
    return INSTANCE;

      return context;
      return Context.root();
    byte[] b;
    if (!spanContext.isValid()) {
    }
  public Collection<String> fields() {
/*
  public static GrpcTraceBinContextPropagator defaultInstance() {
import java.util.Collections;
    if (context == null) {
 *  header, avoiding the need for Base64 encoding.
public final class GrpcTraceBinContextPropagator implements TextMapPropagator {
        if (b == null) {
    }
        return context;
 *
      byte[] b = binaryFormat.toBytes(spanContext);
import io.opentelemetry.api.trace.SpanContext;
      spanContext = binaryFormat.parseBytes(b);
          return context;
  }
 *  it with gRPC's metadata-based getter/setter, and the propagator can directly transmit the binary
 */

      }
package io.grpc.opentelemetry;
        if (value == null) {
      String value;
  private static final GrpcTraceBinContextPropagator INSTANCE =
 * Licensed under the Apache License, Version 2.0 (the "License");
        }

          log.log(Level.FINE, "No grpc-trace-bin present in carrier");
/**
        setter.set(carrier, GRPC_TRACE_BIN_HEADER, BASE64_ENCODING_OMIT_PADDING.encode(b));
    return context.with(Span.wrap(spanContext));
 * Unless required by applicable law or agreed to in writing, software
  private final Metadata.BinaryMarshaller<SpanContext> binaryFormat;
  public static final String GRPC_TRACE_BIN_HEADER = "grpc-trace-bin";
      if (setter instanceof MetadataSetter) {
      return;
import java.util.logging.Logger;
        b = BaseEncoding.base64().decode(value);
    if (context == null || setter == null) {
 * You may obtain a copy of the License at
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/11400")
      return;

import static com.google.common.base.Preconditions.checkNotNull;
        return context;
      } else {
 *  <p>If the {@code TextMapGetter} and {@code TextMapSetter} only support text format, Base64
 * you may not use this file except in compliance with the License.
import io.opentelemetry.context.Context;

  @Override

      try {
import io.opentelemetry.api.trace.Span;

    } catch (Exception e) {

    }
  GrpcTraceBinContextPropagator(Metadata.BinaryMarshaller<SpanContext> binaryFormat) {
 *
  @VisibleForTesting
    }
}

 *
  public <C> Context extract(Context context, @Nullable C carrier, TextMapGetter<C> getter) {
    }
      }
        ((MetadataSetter) setter).set((Metadata) carrier, GRPC_TRACE_BIN_HEADER, b);
      } catch (Exception e) {
    }
    return Collections.singleton(GRPC_TRACE_BIN_HEADER);
    SpanContext spanContext = Span.fromContext(context).getSpanContext();
    if (getter instanceof MetadataGetter) {
  }
      try {
      log.log(Level.FINE, "Failed to parse tracing header", e);
import java.util.Collection;
