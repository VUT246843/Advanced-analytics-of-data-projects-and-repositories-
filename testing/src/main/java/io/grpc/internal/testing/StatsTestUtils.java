    public void end(EndSpanOptions options) {}
        ImmutableMap<TagKey, TagValue> tags, ImmutableMap<Measure, Number> metrics) {
import io.opencensus.trace.AttributeValue;
 * distributed under the License is distributed on an "AS IS" BASIS,
        : ImmutableMap.<TagKey, TagValue>of();
    @Override

    protected Iterator<Tag> getIterator() {

import java.util.Iterator;
  private static final String EXTRA_TAG_HEADER_VALUE_PREFIX = "extratag:";
     * Returns the value of a metric, or {@code null} if not found.

    /**
     */
 * See the License for the specific language governing permissions and
    public final ImmutableMap<TagKey, TagValue> tags;
import io.opencensus.tags.Tag;
    /**
    @Override
import io.opencensus.tags.TagMetadata;
    }
    public static class Builder extends SpanBuilder {


import io.opencensus.tags.unsafe.ContextUtils;

import static java.nio.charset.StandardCharsets.UTF_8;
import io.opencensus.stats.Measure;
          SpanContext.create(

    @Override
    @Override
      tagsBuilder.putAll(tags);
import java.util.concurrent.TimeUnit;
        return null;
 * Unless required by applicable law or agreed to in writing, software

  /**
    public MetricsRecord pollRecord() {
  public static final class FakeTagContext extends TagContext {
      metrics.put(measure, value);
  }

            .build();
  }

      return getCurrentRecordSink().poll(timeout, unit);
     * Creates a MockableSpan with a random trace ID and span ID.
    }
  public static final class FakeStatsRecorder extends StatsRecorder {
      if (extraTagValue == null) {
    }
    @Override



          } else if (value instanceof Long) {

  }
}
  }
      if (serializedString.startsWith(EXTRA_TAG_HEADER_VALUE_PREFIX)) {
        return this;
    public FakeStatsRecorder() {

      @Override
      super(context, options);
      this.recordSink = statsRecorder.getCurrentRecordSink();
    }

    return tags instanceof FakeTagContext
    @Override
     */
      FakeTagContext context = new FakeTagContext(ImmutableMap.copyOf(tagsBuilder));
import java.util.Random;
    public final Map<Measure, Number> metrics = Maps.newHashMap();
              TraceId.generateRandomId(random),
        return tagger.emptyBuilder()
    @Override
     * contexts will not show up in {@link #pollRecord}.  Useful for isolating the records between
    public synchronized void rolloverRecords() {
    @Nullable
    }

    public byte[] toByteArray(TagContext tags) {
import io.opencensus.trace.Link;
      return FakeTagContext.EMPTY;

     * test cases.
import com.google.common.base.Function;

    @Override
          Number value = m.getValue();

    private FakeStatsRecord(FakeStatsRecorder statsRecorder) {
    private MockableSpan(SpanContext context, @Nullable EnumSet<Options> options) {
    private final BlockingQueue<MetricsRecord> recordSink;
    public ImmutableMap<TagKey, TagValue> getTags() {
  public static class MetricsRecord {
      @Override
import io.opencensus.trace.EndSpanOptions;
      long longValue = (long) (Math.abs(doubleValue) + 0.0001);

    private final FakeTagger tagger = new FakeTagger();
    }
    @Override
import io.opencensus.trace.SpanContext;
    public String toString() {
      recordSink.add(new MetricsRecord(getTags(tags), ImmutableMap.copyOf(metrics)));
import static com.google.common.base.Preconditions.checkNotNull;
    private FakeTagContext(ImmutableMap<TagKey, TagValue> tags) {
      @Override
import io.opencensus.trace.SpanBuilder;
      return Iterators.transform(
import io.opencensus.stats.MeasureMap;
    public TagContext fromByteArray(byte[] bytes) throws TagContextDeserializationException {
    }
          new Function<Map.Entry<TagKey, TagValue>, Tag>() {
    public TagContextBuilder currentBuilder() {
import io.opencensus.tags.TagKey;
    }
        longValue = -longValue;
package io.grpc.internal.testing;
import java.util.concurrent.BlockingQueue;
     * Returns the value of a metric converted to long, or throw if not found.

      tagsBuilder.remove(key);
    @Override
 *
import io.grpc.Context;
     *
    }
  }
 *
import io.opencensus.tags.TagContextBuilder;

  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            @Override
    @Override
    }
  private StatsTestUtils() {
    public static MockableSpan generateRandomSpan(Random random) {
      this.tags = tags;
    private static final TagMetadata METADATA_PROPAGATING =
 */



    public void addAnnotation(String description, Map<String, AttributeValue> attributes) {}
    public MeasureMap put(Measure.MeasureDouble measure, double value) {
      }
      }

import com.google.common.collect.Maps;
import io.opencensus.tags.TagContext;


    }
    }
    private MetricsRecord(
      this.tags = tags;
      }
      } else {
  public static final TagKey EXTRA_TAG = TagKey.create("/rpc/test/extratag");
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      String serializedString = new String(bytes, UTF_8);
import com.google.common.collect.Iterators;
     */
  public static class FakeTagContextBuilder extends TagContextBuilder {
        return this;
import io.opencensus.trace.Annotation;
    @Override

     */

    public final ImmutableMap<Measure, Number> metrics;
    @Override
import javax.annotation.Nullable;


      Double doubleValue = getMetric(measure);
    public void addLink(Link link) {}
    public Scope buildScoped() {
 * you may not use this file except in compliance with the License.
   * called.
    @Override
  }

      for (Map.Entry<Measure, Number> m : metrics.entrySet()) {

     * Disconnect this tagger with the contexts it has created so far.  The records from those
import java.util.List;
      public SpanBuilder setSampler(Sampler sampler) {
    }
              return Tag.create(entry.getKey(), entry.getValue(), METADATA_PROPAGATING);
    @Override
   */
      return "[tags=" + tags + "]";
      throw new UnsupportedOperationException();
 * Copyright 2016 The gRPC Authors
      return longValue;


    @Override

     * <p>Not {@code final} to allow easy mocking.
import java.util.concurrent.LinkedBlockingQueue;

import io.opencensus.trace.SpanId;
import io.opencensus.tags.propagation.TagContextBinarySerializer;
                TagValue.create(serializedString.substring(EXTRA_TAG_HEADER_VALUE_PREFIX.length())))
      }
    // This needs to be synchronized with getCurrentRecordSink() which may run concurrently.
      return this;
    }
  }
    public TagContextBuilder remove(TagKey key) {
      return "[tags=" + tags + ", metrics=" + metrics + "]";

import io.opencensus.tags.propagation.TagContextDeserializationException;
   * #pollRecord()} and {@link #pollRecord(long, TimeUnit)}, until {@link #rolloverRecords} is

import java.util.EnumSet;
      records = new LinkedBlockingQueue<>();

            .putLocal(EXTRA_TAG,
    public void record(TagContext tags) {
        }

  // This method handles the default TagContext, which isn't an instance of FakeTagContext.
          throw new AssertionError("Unexpected measure value type: " + value.getClass().getName());
      TagValue extraTagValue = getTags(tags).get(EXTRA_TAG);
    }
   */
  public static final class FakeTagContextBinarySerializer extends TagContextBinarySerializer {
    public Scope withTagContext(TagContext tags) {
    public TagContext getCurrentTagContext() {
import io.opencensus.trace.TraceOptions;
    }
    public Double getMetric(Measure measure) {
          tags.entrySet().iterator(),
    }
    }
      this.metrics = metrics;
      return tags;


    /**
    /**
    private final Map<TagKey, TagValue> tagsBuilder = Maps.newHashMap();
    @Override
    }
      }
import io.opencensus.tags.TagMetadata.TagTtl;

          if (value instanceof Double) {
              TraceOptions.DEFAULT),
      return this;
            public Tag apply(@Nullable Map.Entry<TagKey, TagValue> entry) {
      return ContextUtils.getValue(Context.current());
    }
    private synchronized BlockingQueue<MetricsRecord> getCurrentRecordSink() {
    @Override
/*
    @Override
import io.opencensus.tags.TagValue;


    @Override
  }
    private FakeTagContextBuilder(Map<TagKey, TagValue> tags) {
import io.opencensus.common.Scope;
      throw new UnsupportedOperationException();
    @Override
          null);
            }
    }
      metrics.put(measure, value);
     * Mockable implementation for the {@link SpanBuilder} class.
  }
        return this;
import com.google.common.collect.ImmutableMap;
import io.opencensus.trace.Span;

  private static ImmutableMap<TagKey, TagValue> getTags(TagContext tags) {
import io.opencensus.tags.Tagger;
  // TODO(bdrutu): Remove this class after OpenCensus releases support for this class.

  public static final class FakeStatsRecord extends MeasureMap {
   * A {@link Tagger} implementation that saves metrics records to be accessible from {@link
      return null;
    }
  public static final class FakeTagger extends Tagger {
    }
      @Override
        ? ((FakeTagContext) tags).getTags()
      public Span startSpan() {
    @Override
    /**
      return records;
    @Override
    public TagContextBuilder put(TagKey key, TagValue value) {
              SpanId.generateRandomId(random),
      public SpanBuilder setParentLinks(List<Span> parentLinks) {


            return (Double) value;
    }
    public void record() {
    public MeasureMap newMeasureMap() {
import io.opencensus.trace.TraceId;

      if (doubleValue < 0) {
      public SpanBuilder setRecordEvents(boolean recordEvents) {

      throw new UnsupportedOperationException();
    public TagContext build() {
      return new FakeStatsRecord(this);
      }

    }
    public MeasureMap put(Measure.MeasureLong measure, long value) {
import io.opencensus.trace.MessageEvent;
      throw new UnsupportedOperationException();
            return (double) (Long) value;
    private final ImmutableMap<TagKey, TagValue> tags;
   * This tag will be propagated by {@link FakeTagger} on the wire.
      return new MockableSpan(

      return getCurrentRecordSink().poll();

      return (EXTRA_TAG_HEADER_VALUE_PREFIX + extraTagValue.asString()).getBytes(UTF_8);
    @SuppressWarnings("deprecation")
 *
    @Override
      return new FakeTagContextBuilder(ImmutableMap.<TagKey, TagValue>of());
          });
      rolloverRecords();
import io.opencensus.trace.Sampler;
        new FakeTagContext(ImmutableMap.<TagKey, TagValue>of());
 * Licensed under the Apache License, Version 2.0 (the "License");

    }
  }
    public FakeTagContext empty() {
    }
      return new FakeTagContextBuilder(getTags(tags));
 * You may obtain a copy of the License at
    }

          }

      tagsBuilder.put(key, value);
     *
    public void addAnnotation(Annotation annotation) {}
      return this;


public class StatsTestUtils {
    }
    public void putAttributes(Map<String, AttributeValue> attributes) {}
        if (m.getKey().equals(measure)) {
    public long getMetricAsLongOrFail(Measure measure) {
    }
    public FakeTagContextBuilder toBuilder(TagContext tags) {
     */
  public static class MockableSpan extends Span {
      return this;
      }

        throw new TagContextDeserializationException("Malformed value");
      }

    private static final FakeTagContext EMPTY =
import io.opencensus.stats.StatsRecorder;
 * limitations under the License.
    }
      checkNotNull(doubleValue, "Measure not found: %s", measure.getName());


    public TagContextBuilder emptyBuilder() {
        throw new UnsupportedOperationException("TagContext must contain EXTRA_TAG");
      return context;
    }
        TagMetadata.create(TagTtl.UNLIMITED_PROPAGATION);
import java.util.Map;
    @SuppressWarnings("deprecation")
    @Override
    }

    public void addMessageEvent(MessageEvent messageEvent) {}
    }
    @Override
    public String toString() {
    public MetricsRecord pollRecord(long timeout, TimeUnit unit) throws InterruptedException {
    private BlockingQueue<MetricsRecord> records;
