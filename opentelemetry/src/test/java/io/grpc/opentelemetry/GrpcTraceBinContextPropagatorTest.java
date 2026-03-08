import org.junit.Test;
    Context context =
import java.util.Map;
    }
  private static final String TRACE_HEADER_NOT_SAMPLED =
            SpanContext.create(
            GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, Metadata.BINARY_BYTE_MARSHALLER),
  @Test
import io.grpc.Metadata;
  private final String goldenHeaderEncodedSampled = encode(TRACE_HEADER_SAMPLED);
    assertTrue(Arrays.equals(injected, bytes));
  @Test
    assertThat(grpcTraceBinContextPropagator.extract(Context.current(), carrier, getter))
  }
  public void extract_metadata_nullCarrier() {
            return null;
  @Test
        withSpanContext(

          return carrier.get(key);
 * You may obtain a copy of the License at

    verify_inject_map(TraceFlags.getSampled(), goldenHeaderEncodedSampled);
    Map<String, String> carrier = new HashMap<>();
 *



  @Test
  }
        .isSameInstanceAs(Context.current());
  }
  @Test
        public Iterable<String> keys(Map<String, String> carrier) {


    return BASE64_ENCODING_OMIT_PADDING.encode(hexStringToByteArray(hex));
  }

  public void extract_map_NotSampledContext() {
        Context.current(), new Metadata(), MetadataGetter.getInstance()))
    Metadata carrier = new Metadata();
  }
        Context.current(), carrier, MetadataGetter.getInstance()))

    return data;
    verify_extract_metadata(TraceFlags.getSampled(), TRACE_HEADER_SAMPLED);
  public void extract_map_SampledContext() {
  public void inject_metadata_invalidSpan() {
import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;
  }
            SpanContext.create(
  public void inject_map_invalidBinaryFormat() {
  }
 * See the License for the specific language governing permissions and
    grpcTraceBinContextPropagator.inject(context, null,
        new Metadata.BinaryMarshaller<SpanContext>() {


  private final String goldenHeaderEncodedNotSampled = encode(TRACE_HEADER_NOT_SAMPLED);
                TRACE_ID_BASE16, SPAN_ID_BASE16, TraceFlags.getSampled(), TraceState.getDefault()),
import org.junit.runners.JUnit4;
      "0000" + TRACE_ID_BASE16 + "01" + SPAN_ID_BASE16 + "0200";
            GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, Metadata.BINARY_BYTE_MARSHALLER),
    Context result = grpcTraceBinContextPropagator.extract(Context.current(), carrier,
import io.opentelemetry.context.propagation.TextMapSetter;
import com.google.common.collect.ImmutableMap;
    grpcTraceBinContextPropagator.inject(context, carrier, setter);
    verify_extract_map(TraceFlags.getSampled(), goldenHeaderEncodedSampled);
  @Test
          @Override
  }
        @Nullable
        .containsExactly(
  }
    int len = s.length();
        (TextMapSetter<Map<String, String>>) (ignored, key, value) -> carrier.put(key, value));
                TRACE_ID_BASE16, SPAN_ID_BASE16, traceFlags, TraceState.getDefault()),
  private static Context withSpanContext(SpanContext spanContext, Context context) {
          public byte[] toBytes(SpanContext value) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2024 The gRPC Authors
    assertThat(grpcTraceBinContextPropagator.extract(
  public void inject_map_Nothing() {
    assertThat(carrier).isEmpty();
    Metadata carrier = new Metadata();
    verify_inject_metadata(TraceFlags.getDefault(), hexStringToByteArray(TRACE_HEADER_NOT_SAMPLED));
    Context context =
    assertThat(getSpanContext(result)).isEqualTo(SpanContext.create(
import io.opentelemetry.api.trace.Span;
  public void inject_map_invalidSpan() {

  }
  private static SpanContext getSpanContext(Context context) {

        }
          }
        .isSameInstanceAs(Context.current());
    carrier.put(Metadata.Key.of(
  }
            Context.current());

            throw new IllegalArgumentException("failed to byte");
          return carrier.keySet();
    Metadata carrier = new Metadata();

        hexStringToByteArray(TRACE_HEADER_SAMPLED));
 * distributed under the License is distributed on an "AS IS" BASIS,
  }

        new Metadata.BinaryMarshaller<SpanContext>() {
  }
    GrpcTraceBinContextPropagator propagator = new GrpcTraceBinContextPropagator(
                TRACE_ID_BASE16, SPAN_ID_BASE16, traceFlags, TraceState.getDefault()),
  @Test
  private static final String TRACE_HEADER_SAMPLED =
    verify_extract_metadata(TraceFlags.getDefault(), TRACE_HEADER_NOT_SAMPLED);
          public byte[] toBytes(SpanContext value) {
    Metadata carrier = new Metadata();
        withSpanContext(
  }
  private static final String SPAN_ID_BASE16 = "e384981d65129fa3";
    return Span.fromContext(context).getSpanContext();

  }
        public String get(Map<String, String> carrier, String key) {
        .isSameInstanceAs(Context.current());
            Context.current());
  public void extract_metadata_SampledContext() {
  @Test
  @Test
    propagator.inject(context, carrier, setter);
        MetadataGetter.getInstance());
  private static byte[] hexStringToByteArray(String s) {
    Context context = withSpanContext(SpanContext.getInvalid(), Context.current());
    carrier.put(Metadata.Key.of(
package io.grpc.opentelemetry;
    verify_inject_metadata(TraceFlags.getSampled(), hexStringToByteArray(TRACE_HEADER_SAMPLED));

  @Test
}
    Map<String, String> carrier = ImmutableMap.of(
    Map<String, String> carrier = new HashMap<>();
/*
  public void inject_metadata_nullCarrier() {
            Context.current());
          @Override
    assertThat(carrier.keys()).isEmpty();
            SpanContext.create(
        withSpanContext(
  @Test
  }
  public void extract_metadata_nothing() {
            GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, goldenHeader);
                TRACE_ID_BASE16, SPAN_ID_BASE16, TraceFlags.getSampled(), TraceState.getDefault()),
  }
            Context.current());
    Map<String, String> carrier = new HashMap<>();
public class GrpcTraceBinContextPropagatorTest {

  }
  }
  private static final String TRACE_ID_BASE16 = "e384981d65129fa3e384981d65129fa3";
    byte[] injected = metadata.get(Metadata.Key.of(
    assertThat(getSpanContext(result)).isEqualTo(SpanContext.create(
  }

      new TextMapGetter<Map<String, String>>() {
import javax.annotation.Nullable;
  @Test
          }
  public void inject_map_NotSampledContext() {
  }
import java.util.Arrays;
  @Test

  }
    carrier.put(Metadata.Key.of(
            throw new IllegalArgumentException("failed to byte");
          }
  private void verify_inject_map(TraceFlags traceFlags, String goldenHeader) {
    Map<String, String> carrier = new HashMap<>();
    grpcTraceBinContextPropagator.inject(context, carrier, setter);
    return context.with(Span.wrap(spanContext));
    Map<String, String> carrier = new HashMap<>();
        TRACE_ID_BASE16, SPAN_ID_BASE16, traceFlags, TraceState.getDefault()));
    assertThat(carrier)

    Context context =
          @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        });
    assertThat(carrier).hasSize(0);
  public void inject_metadata_SampledContext() {
    byte[] data = new byte[len / 2];
        TRACE_ID_BASE16, SPAN_ID_BASE16, traceFlags, TraceState.getDefault()));
            Context.current());
            SpanContext.create(
  @Test
  public void inject_map_nullContext() {
        .isSameInstanceAs(Context.current());

import static org.junit.Assert.assertTrue;
  public void extract_map_nothing() {
  }
    assertThat(carrier)
    grpcTraceBinContextPropagator.inject(context, metadata, MetadataSetter.getInstance());
import io.opentelemetry.context.propagation.TextMapGetter;
import io.opentelemetry.context.Context;
      data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
@RunWith(JUnit4.class)
 * Unless required by applicable law or agreed to in writing, software
          }
    Metadata carrier = new Metadata();
  @Test
            return new byte[0];

  public void inject_metadataSetter_NotSampledContext() {
    grpcTraceBinContextPropagator.inject(null, carrier, setter);
  public void extract_metadataGetter_NotSampledContext() {
  @Test
        hexStringToByteArray("0100" + TRACE_ID_BASE16 + "01" + SPAN_ID_BASE16 + "0201"));
  public void inject_metadata_Nothing() {

    Context context =
    assertThat(propagator.extract(Context.current(), carrier, MetadataGetter.getInstance()))
  }
    assertThat(grpcTraceBinContextPropagator.extract(

    verify_inject_map(TraceFlags.getDefault(), goldenHeaderEncodedNotSampled);
          public SpanContext parseBytes(byte[] serialized) {
    Context context = withSpanContext(SpanContext.getInvalid(), Context.current());
import io.opentelemetry.api.trace.TraceState;
        withSpanContext(
    assertThat(carrier.keys()).isEmpty();
  @Test
    assertThat(grpcTraceBinContextPropagator.extract(
            GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, Metadata.BINARY_BYTE_MARSHALLER),
    grpcTraceBinContextPropagator.inject(Context.current(), carrier, MetadataSetter.getInstance());
  @Test
    Map<String, String> carrier = new HashMap<>();
  public void extract_metadata_invalidBinaryFormatVersion() {
    Metadata metadata = new Metadata();
  @Test
 */
        GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, Metadata.BINARY_BYTE_MARSHALLER));
import java.util.HashMap;
  private static final TextMapSetter<Map<String, String>> setter = Map::put;
    Context result = grpcTraceBinContextPropagator.extract(Context.current(), carrier, getter);
        GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, goldenHeader);
    Context context =

      GrpcTraceBinContextPropagator.defaultInstance();
        .isSameInstanceAs(Context.current());


  }
  }
  @Test
        @Override

import org.junit.runner.RunWith;
        });
        .containsExactly(

 * limitations under the License.
    grpcTraceBinContextPropagator.inject(context, null, MetadataSetter.getInstance());
      "0000" + TRACE_ID_BASE16 + "01" + SPAN_ID_BASE16 + "0201";
                TRACE_ID_BASE16, SPAN_ID_BASE16, TraceFlags.getSampled(), TraceState.getDefault()),
    verify_extract_map(TraceFlags.getDefault(), goldenHeaderEncodedNotSampled);
  public void inject_map_SampledContext() {


  private void verify_extract_map(TraceFlags traceFlags, String goldenHeader) {
    GrpcTraceBinContextPropagator propagator = new GrpcTraceBinContextPropagator(
    for (int i = 0; i < len; i += 2) {
 *
        withSpanContext(
        }
            SpanContext.create(
  }

import io.opentelemetry.api.trace.TraceFlags;
  private static String encode(String hex) {
  public void extract_metadata_invalidBinaryFormat() {
            GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, goldenHeaderEncodedSampled);
  private static final TextMapGetter<Map<String, String>> getter =
  private void verify_inject_metadata(TraceFlags traceFlags, byte[] bytes) {
  }
import io.opentelemetry.api.trace.SpanContext;
    Map<String, String> carrier = new HashMap<>();
  private final GrpcTraceBinContextPropagator grpcTraceBinContextPropagator =
    grpcTraceBinContextPropagator.inject(Context.current(), carrier, setter);
          + Character.digit(s.charAt(i + 1), 16));
        @Override
 * you may not use this file except in compliance with the License.


    grpcTraceBinContextPropagator.inject(context, carrier, MetadataSetter.getInstance());
      };
    assertThat(carrier).isEmpty();
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void inject_map_nullCarrier() {
        hexStringToByteArray(hex));
  }
import static com.google.common.truth.Truth.assertThat;
    assertThat(carrier).hasSize(0);
 *
  @Test
          public SpanContext parseBytes(byte[] serialized) {
  private void verify_extract_metadata(TraceFlags traceFlags, String hex) {
          @Override
        Context.current(), null, MetadataGetter.getInstance()))
