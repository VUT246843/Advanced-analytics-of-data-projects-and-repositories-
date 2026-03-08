    assertThat(instrument2.getRequiredLabelKeys()).isEqualTo(REQUIRED_LABEL_KEYS);
    assertThat(registry.getMetricInstruments().size()).isEqualTo(1);
        "testMetric1", DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
 * limitations under the License.
  }
  private static final String UNIT_1 = "unit1";
  public void registerLongHistogramSuccess() {
        REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, DISABLED);
    DoubleHistogramMetricInstrument instrument3 = registry.registerDoubleHistogram(
  public void registerLongCounterSuccess() {
    LongCounterMetricInstrument instrument2 = registry.registerLongCounter(
    assertThat(instrument2.getName()).isEqualTo(METRIC_NAME_1);
  @Test(expected = IllegalStateException.class)
        REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, DISABLED);
    assertThat(instrument3.getDescription()).isEqualTo(DESCRIPTION_1);
        OPTIONAL_LABEL_KEYS, DISABLED);
        OPTIONAL_LABEL_KEYS, DISABLED);
        METRIC_NAME_1, DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
    assertThat(instrument.getOptionalLabelKeys()).isEqualTo(OPTIONAL_LABEL_KEYS);
  @Test
  }
  public void registerDoubleCounterSuccess() {
    registry.registerLongHistogram(METRIC_NAME_1, DESCRIPTION_2, UNIT_2, LONG_HISTOGRAM_BUCKETS,
    assertThat(registry.getMetricInstruments().size()).isEqualTo(1);
  }
    registry.registerLongHistogram(METRIC_NAME_1, DESCRIPTION_1, UNIT_1, LONG_HISTOGRAM_BUCKETS,
        OPTIONAL_LABEL_KEYS, ENABLED);
    assertThat(instrument4.getOptionalLabelKeys()).isEqualTo(OPTIONAL_LABEL_KEYS);
    assertThat(instrument.getName()).isEqualTo(METRIC_NAME_1);
  public void registerLongHistogramDuplicateName() {
import org.junit.runner.RunWith;
        OPTIONAL_LABEL_KEYS, ENABLED);
  @Test(expected = IllegalStateException.class)
  }
    registry.registerDoubleCounter(METRIC_NAME_1, DESCRIPTION_2, UNIT_2, REQUIRED_LABEL_KEYS,
    int initialCapacity = INITIAL_INSTRUMENT_CAPACITY;
  @Test
  private static final boolean ENABLED = true;
    assertThat(instrument2.getDescription()).isEqualTo(DESCRIPTION_1);
 * you may not use this file except in compliance with the License.
        OPTIONAL_LABEL_KEYS, ENABLED);
  @Test(expected = IllegalStateException.class)
    assertThat(instrument4.isEnableByDefault()).isTrue();
  private static final ImmutableList<String> REQUIRED_LABEL_KEYS = ImmutableList.of("KEY1", "KEY2");
    registry.registerDoubleHistogram(METRIC_NAME_1, DESCRIPTION_1, UNIT_1, DOUBLE_HISTOGRAM_BUCKETS,
  public void resizeMetricInstrumentsCapacityIncrease() {
import static io.grpc.MetricInstrumentRegistry.INITIAL_INSTRUMENT_CAPACITY;
    assertThat(registry.getMetricInstruments().size()).isEqualTo(1);


  public void getMetricInstrumentsMultipleRegistered() {
  }
        METRIC_NAME_1, DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
  private static final ImmutableList<Double> DOUBLE_HISTOGRAM_BUCKETS = ImmutableList.of(0.01, 0.1);
  @Test
  }
import static com.google.common.truth.Truth.assertThat;

    assertThat(instrument4.getName()).isEqualTo(METRIC_NAME_1);
 * See the License for the specific language governing permissions and
    assertThat(instrument3.getName()).isEqualTo(METRIC_NAME_1);
  private static final String UNIT_2 = "unit2";
}
  private static final String METRIC_NAME_1 = "testMetric1";
    assertThat(instrument3.isEnableByDefault()).isTrue();
    assertThat(registry.getMetricInstruments().contains(instrument4)).isTrue();

        OPTIONAL_LABEL_KEYS, ENABLED);
    LongGaugeMetricInstrument instrument4 = registry.registerLongGauge(
    assertThat(instrument4.getUnit()).isEqualTo(UNIT_1);
  @Test
    DoubleCounterMetricInstrument instrument = registry.registerDoubleCounter(
        OPTIONAL_LABEL_KEYS, DISABLED);


  @Test
    assertThat(registry.getMetricInstruments().size()).isEqualTo(1);
    assertThat(registry.getMetricInstruments().contains(instrument)).isTrue();
    assertThat(instrument4.getDescription()).isEqualTo(DESCRIPTION_1);
  private static final String DESCRIPTION_2 = "description2";
    LongCounterMetricInstrument instrument2 = registry.registerLongCounter(
        OPTIONAL_LABEL_KEYS, DISABLED);

    assertThat(instrument.isEnableByDefault()).isTrue();
    registry.registerDoubleCounter(METRIC_NAME_1, DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS,
    assertThat(instrument2.getOptionalLabelKeys()).isEqualTo(OPTIONAL_LABEL_KEYS);
  @Test(expected = IllegalStateException.class)


        METRIC_NAME_1, DESCRIPTION_1, UNIT_1, LONG_HISTOGRAM_BUCKETS, REQUIRED_LABEL_KEYS,
    assertThat(instrument4.getBucketBoundaries()).isEqualTo(LONG_HISTOGRAM_BUCKETS);
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(instrument4.getOptionalLabelKeys()).isEqualTo(OPTIONAL_LABEL_KEYS);
 */
        OPTIONAL_LABEL_KEYS, ENABLED);
 *
  @Test(expected = IllegalStateException.class)
    for (int i = 0; i < initialCapacity + 1; i++) {
  private static final String DESCRIPTION_1 = "description1";
package io.grpc;
 *     http://www.apache.org/licenses/LICENSE-2.0
      testRegistry.registerLongHistogram("name" + i, "desc", "unit", ImmutableList.of(),
  private static final ImmutableList<String> OPTIONAL_LABEL_KEYS = ImmutableList.of(
  }
        OPTIONAL_LABEL_KEYS, ENABLED);
import java.util.List;

    registry.registerLongGauge(METRIC_NAME_1, DESCRIPTION_2, UNIT_2, REQUIRED_LABEL_KEYS,
    DoubleCounterMetricInstrument instrument1 = registry.registerDoubleCounter(

    assertThat(instrument2.isEnableByDefault()).isTrue();
    registry.registerLongCounter(METRIC_NAME_1, DESCRIPTION_2, UNIT_2, REQUIRED_LABEL_KEYS,
    assertThat(instrument4.getDescription()).isEqualTo(DESCRIPTION_1);
public class MetricInstrumentRegistryTest {
 *
 * Unless required by applicable law or agreed to in writing, software
    assertThat(instruments.size()).isEqualTo(3);
          ImmutableList.of(), ImmutableList.of(), true);

  @Test
  public void registerLongCounterDuplicateName() {
    assertThat(instrument4.getRequiredLabelKeys()).isEqualTo(REQUIRED_LABEL_KEYS);
 */
 *
    List<MetricInstrument> instruments = registry.getMetricInstruments();
  }
    assertThat(instrument.getRequiredLabelKeys()).isEqualTo(REQUIRED_LABEL_KEYS);
/*
  }
  @Test
  }
    assertThat(instruments.contains(instrument1)).isTrue();
    assertThat(instrument.getUnit()).isEqualTo(UNIT_1);
  public void registerLongGaugeSuccess() {
    assertThat(instrument3.getUnit()).isEqualTo(UNIT_1);
    assertThat(instrument3.getRequiredLabelKeys()).isEqualTo(REQUIRED_LABEL_KEYS);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    assertThat(registry.getMetricInstruments().contains(instrument2)).isTrue();
        "testMetric3", DESCRIPTION_2, UNIT_2, DOUBLE_HISTOGRAM_BUCKETS, REQUIRED_LABEL_KEYS,
  private MetricInstrumentRegistry registry = new MetricInstrumentRegistry();

    // Registering enough instruments to trigger resize
  private static final ImmutableList<Long> LONG_HISTOGRAM_BUCKETS = ImmutableList.of(1L, 10L);
  public void registerDoubleHistogramSuccess() {
    assertThat(instrument.getDescription()).isEqualTo(DESCRIPTION_1);
    assertThat(registry.getMetricInstruments().contains(instrument4)).isTrue();
    assertThat(instruments.contains(instrument3)).isTrue();
    assertThat(instrument4.getUnit()).isEqualTo(UNIT_1);
        REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
  public void registerDoubleHistogramDuplicateName() {
  public void registerDoubleCounterDuplicateName() {
    registry.registerDoubleHistogram(METRIC_NAME_1, DESCRIPTION_2, UNIT_2, DOUBLE_HISTOGRAM_BUCKETS,
    }
    assertThat(registry.getMetricInstruments().contains(instrument3)).isTrue();
        REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
    MetricInstrumentRegistry testRegistry = new MetricInstrumentRegistry();
    assertThat(instrument3.getBucketBoundaries()).isEqualTo(DOUBLE_HISTOGRAM_BUCKETS);
    assertThat(instrument4.getName()).isEqualTo(METRIC_NAME_1);
    assertThat(instrument3.getOptionalLabelKeys()).isEqualTo(OPTIONAL_LABEL_KEYS);
import com.google.common.collect.ImmutableList;
        "testMetric2", DESCRIPTION_2, UNIT_2, REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, DISABLED);
    registry.registerLongCounter(METRIC_NAME_1, DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS,

import org.junit.runners.JUnit4;
    LongHistogramMetricInstrument instrument4 = registry.registerLongHistogram(
@RunWith(JUnit4.class)
        METRIC_NAME_1, DESCRIPTION_1, UNIT_1, DOUBLE_HISTOGRAM_BUCKETS, REQUIRED_LABEL_KEYS,
/**
    DoubleHistogramMetricInstrument instrument3 = registry.registerDoubleHistogram(
        METRIC_NAME_1, DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS,
 * Copyright 2024 The gRPC Authors
 * Unit test for {@link MetricInstrumentRegistry}.
  private static final boolean DISABLED = false;

 * distributed under the License is distributed on an "AS IS" BASIS,

import org.junit.Test;
      "OPTIONAL_KEY_1");
    assertThat(testRegistry.getMetricInstruments().size()).isGreaterThan(initialCapacity);
    assertThat(registry.getMetricInstruments().size()).isEqualTo(1);
    registry.registerDoubleCounter(METRIC_NAME_1, DESCRIPTION_1, UNIT_1, REQUIRED_LABEL_KEYS,
  public void registerLongGaugeDuplicateName() {
  }

    assertThat(instrument4.getRequiredLabelKeys()).isEqualTo(REQUIRED_LABEL_KEYS);
    assertThat(instruments.contains(instrument2)).isTrue();
  }
    assertThat(instrument2.getUnit()).isEqualTo(UNIT_1);

 * You may obtain a copy of the License at
    assertThat(instrument4.isEnableByDefault()).isTrue();

