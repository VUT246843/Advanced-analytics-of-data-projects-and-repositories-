        ImmutableList.of());

    MetricRecorder.Registration registration = recorder.registerBatchCallback(
  @Test
      recorder.recordLongGauge(
      registry.registerLongUpDownCounter("upDownCounter0", DESCRIPTION, UNIT,
    when(mockSink.getMeasuresSize()).thenReturn(4);
        .registerBatchCallback(any(Runnable.class), eq(longGaugeInstrument));
        ImmutableList.of());
    when(mockSink.registerBatchCallback(any(Runnable.class), eq(longGaugeInstrument)))
import org.junit.runners.JUnit4;
  }
    when(mockSink.getMeasuresSize()).thenReturn(4);
    recorder.addLongUpDownCounter(longUpDownCounterInstrument, -10, REQUIRED_LABEL_VALUES,
    when(mockSink.getMeasuresSize()).thenReturn(6);
import static org.mockito.ArgumentMatchers.eq;

          OPTIONAL_LABEL_KEYS, ENABLED);
    // Only once, for the one sink that called the callback.
  private List<MetricSink> sinks = Arrays.asList(mockSink, mockSink);

        OPTIONAL_LABEL_VALUES);
    recorder.addLongCounter(longCounterInstrument, 1, REQUIRED_LABEL_VALUES,

import static org.mockito.Mockito.mock;
import com.google.common.collect.ImmutableList;
import java.util.List;
    ArgumentCaptor<Runnable> callbackCaptor = ArgumentCaptor.forClass(Runnable.class);
    registration.close();
      MetricInstrumentRegistryAccessor.createMetricInstrumentRegistry();
        OPTIONAL_LABEL_VALUES);
import org.junit.Before;
  }
    when(mockSink.getMeasuresSize()).thenReturn(6);
  public void newRegisteredMetricUpdateMeasures() {
import io.grpc.LongGaugeMetricInstrument;
    // Long Histogram
        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
        OPTIONAL_LABEL_VALUES);
    callbackCaptor.getValue().run();
    }, longGaugeInstrument);
  public void recordLongHistogramMismatchedRequiredLabelValues() {

        .registerBatchCallback(callbackCaptor.capture(), eq(longGaugeInstrument));
  private MetricSink mockSink = mock(MetricSink.class);

  }
import io.grpc.LongCounterMetricInstrument;

 * See the License for the specific language governing permissions and
 */
        OPTIONAL_LABEL_VALUES);
import org.junit.runner.RunWith;
  private final LongGaugeMetricInstrument longGaugeInstrument =
/**
public class MetricRecorderImplTest {
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.mockito.Mockito.when;
    recorder.addDoubleCounter(doubleCounterInstrument, 1.0, REQUIRED_LABEL_VALUES,
import io.grpc.DoubleCounterMetricInstrument;
 */
  }
          IllegalArgumentException.class,
    verify(mockRegistration, times(2)).close();
    when(mockSink.registerBatchCallback(any(Runnable.class), eq(longGaugeInstrument)))

          OPTIONAL_LABEL_KEYS, ENABLED);
    callbackCaptor.getValue().run();
        OPTIONAL_LABEL_VALUES);

  public void addLongUpDownCounterMismatchedRequiredLabelValues() {
    recorder.recordLongHistogram(longHistogramInstrument, 99, REQUIRED_LABEL_VALUES,
              longGaugeInstrument, 99, REQUIRED_LABEL_VALUES, ImmutableList.of()));

    recorder.recordDoubleHistogram(doubleHistogramInstrument, 99.0, REQUIRED_LABEL_VALUES,
import static org.mockito.ArgumentMatchers.anyList;
  private static final boolean ENABLED = true;
          longGaugeInstrument, 99, REQUIRED_LABEL_VALUES, OPTIONAL_LABEL_VALUES);

    }, longGaugeInstrument);
        OPTIONAL_LABEL_VALUES);
          REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
    verify(mockSink, never()).updateMeasures(registry.getMetricInstruments());
    // Double Histogram

  @Test(expected = IllegalArgumentException.class)
        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));


        OPTIONAL_LABEL_VALUES);
    when(mockSink.getMeasuresSize()).thenReturn(5);
    recorder.recordLongHistogram(longHistogramInstrument, 99, REQUIRED_LABEL_VALUES,
}
  private final LongCounterMetricInstrument longCounterInstrument =
    verify(mockSink).recordLongGauge(
    when(mockSink.getMeasuresSize()).thenReturn(4);
  }
        ImmutableList.of());
        ImmutableList.of());
  public void addLongUpDownCounterMismatchedOptionalLabelValues() {
    recorder.addLongUpDownCounter(longUpDownCounterInstrument, -10, REQUIRED_LABEL_VALUES,

  @Test(expected = IllegalArgumentException.class)
        OPTIONAL_LABEL_VALUES);
  public void recordLongGaugeMismatchedRequiredLabelValues() {
  }
    verify(mockSink, times(2)).recordDoubleHistogram(eq(doubleHistogramInstrument),
    // Long Counter
    when(mockSink.getMeasuresSize()).thenReturn(4);
    verify(mockSink, times(2))

    recorder.addLongCounter(longCounterInstrument, 1, REQUIRED_LABEL_VALUES,
      assertThrows(
        eq(99D), eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
  }
        longGaugeInstrument, 99, REQUIRED_LABEL_VALUES, OPTIONAL_LABEL_VALUES);
    verify(mockSink, times(6)).updateMeasures(anyList());
    when(mockSink.getMeasuresSize()).thenReturn(6);
          () -> recorder.recordLongGauge(
 *     http://www.apache.org/licenses/LICENSE-2.0
        OPTIONAL_LABEL_VALUES);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");

  public void recordHistogram() {
  }
    recorder.recordLongHistogram(longHistogramInstrument, 99, REQUIRED_LABEL_VALUES,

    MetricRecorder.Registration registration = recorder.registerBatchCallback((recorder) -> {
 * Copyright 2024 The gRPC Authors
        .registerBatchCallback(callbackCaptor.capture(), eq(longGaugeInstrument));

    // Double Counter
    when(mockSink.registerBatchCallback(any(Runnable.class), eq(longGaugeInstrument)))
  @Test
  private final DoubleHistogramMetricInstrument doubleHistogramInstrument =
import static org.mockito.Mockito.times;
import java.util.Collections;
          OPTIONAL_LABEL_KEYS, ENABLED);
  @Test

    when(mockSink.getMeasuresSize()).thenReturn(0);

import io.grpc.DoubleHistogramMetricInstrument;
    when(mockSink.getMeasuresSize()).thenReturn(4);
  public void setUp() {
  @Test(expected = IllegalArgumentException.class)
import io.grpc.MetricRecorder;
      "VALUE2");
    MetricSink.Registration mockRegistration = mock(MetricSink.Registration.class);

      assertThrows(
  @Test(expected = IllegalArgumentException.class)
    verify(mockSink, times(2)).recordLongHistogram(eq(longHistogramInstrument), eq(99L),
        .addLongUpDownCounter(eq(longUpDownCounterInstrument), eq(-10L),
 *
    callbackCaptor.getValue().run();

import org.mockito.ArgumentCaptor;
  }
  @Test(expected = IllegalArgumentException.class)
        OPTIONAL_LABEL_VALUES);
    ArgumentCaptor<Runnable> callbackCaptor = ArgumentCaptor.forClass(Runnable.class);
  }
      registry.registerDoubleCounter("counter0", DESCRIPTION, UNIT, REQUIRED_LABEL_KEYS,
  }

    when(mockSink.registerBatchCallback(any(Runnable.class), eq(longGaugeInstrument)))
  private final LongUpDownCounterMetricInstrument longUpDownCounterInstrument =
        eq(99D), eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
  public void recordCallback() {
    MetricRecorder.Registration registration = recorder.registerBatchCallback((recorder) -> {

    verify(mockSink, times(2))
      "OPTIONAL_KEY_1");
    when(mockSink.getMeasuresSize()).thenReturn(4);

        .thenReturn(mock(MetricSink.Registration.class));
import io.grpc.LongHistogramMetricInstrument;
    MetricRecorder.Registration registration = recorder.registerBatchCallback((recorder) -> {
import static org.mockito.Mockito.never;
    when(mockSink.getMeasuresSize()).thenReturn(4);

        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
@RunWith(JUnit4.class)

  private static final ImmutableList<String> OPTIONAL_LABEL_VALUES = ImmutableList.of(
    when(mockSink.getMeasuresSize()).thenReturn(4);

  public void addLongCounterMismatchedOptionalLabelValues() {

  private final DoubleCounterMetricInstrument doubleCounterInstrument =

    verify(mockSink, times(2)).addLongCounter(eq(longCounterInstrument), eq(1L),

import io.grpc.MetricInstrumentRegistry;
 * limitations under the License.
              longGaugeInstrument, 99, ImmutableList.of(), OPTIONAL_LABEL_VALUES));
          Collections.emptyList(), REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
    recorder.recordDoubleHistogram(doubleHistogramInstrument, 99.0, REQUIRED_LABEL_VALUES,
import org.junit.Test;
 * Unit test for {@link MetricRecorderImpl}.
  public void addCounter() {
  @Before
        .registerBatchCallback(callbackCaptor.capture(), eq(longGaugeInstrument));
  @Test
    verify(mockSink, times(2)).addLongCounter(eq(longCounterInstrument), eq(1L),
    when(mockSink.getMeasuresSize()).thenReturn(4);
  public void addLongCounterMismatchedRequiredLabelValues() {
      registry.registerLongHistogram("histogram2", DESCRIPTION, UNIT,
          Collections.emptyList(), REQUIRED_LABEL_KEYS, OPTIONAL_LABEL_KEYS, ENABLED);
    verify(mockSink, times(2)).addDoubleCounter(eq(doubleCounterInstrument), eq(1D),
    recorder.addDoubleCounter(doubleCounterInstrument, 1.0, REQUIRED_LABEL_VALUES,
  public void recordDoubleHistogramMismatchedOptionalLabelValues() {
        .thenReturn(mock(MetricSink.Registration.class));
        (recorder) -> { }, longGaugeInstrument);
  public void recordLongHistogramMismatchedOptionalLabelValues() {
package io.grpc.internal;
    // Callback

  private static final ImmutableList<String> REQUIRED_LABEL_VALUES = ImmutableList.of("VALUE1",
import java.util.Arrays;

  @Test(expected = IllegalArgumentException.class)
        OPTIONAL_LABEL_VALUES);
  private static final String UNIT = "unit";

  private static final ImmutableList<String> REQUIRED_LABEL_KEYS = ImmutableList.of("KEY1", "KEY2");
    registration.close();
 *
        OPTIONAL_LABEL_VALUES);
  @Test(expected = IllegalArgumentException.class)
  }
    recorder.addDoubleCounter(doubleCounterInstrument, 1.0, REQUIRED_LABEL_VALUES,

  public void addDoubleCounterMismatchedOptionalLabelValues() {
import static org.junit.Assert.assertThrows;
  }

    registration.close();
        .thenReturn(mockRegistration);
  public void recordDoubleHistogramMismatchedRequiredLabelValues() {
import static org.mockito.Mockito.verify;

  @Test(expected = IllegalArgumentException.class)

        OPTIONAL_LABEL_VALUES);
        ImmutableList.of());
/*

    verify(mockSink, times(2))
    verify(mockSink, times(2)).updateMeasures(anyList());
    recorder.addLongUpDownCounter(longUpDownCounterInstrument, 1, REQUIRED_LABEL_VALUES,
 * you may not use this file except in compliance with the License.
  @Test

  private static final String DESCRIPTION = "description";
    when(mockSink.getMeasuresSize()).thenReturn(4);
    when(mockSink.getMeasuresSize()).thenReturn(4);
    verify(mockSink, times(2)).addDoubleCounter(eq(doubleCounterInstrument), eq(1D),
import io.grpc.MetricSink;
    verify(mockSink, times(8)).updateMeasures(registry.getMetricInstruments());
    recorder.recordLongHistogram(longHistogramInstrument, 99, ImmutableList.of(),
  public void recordLongGaugeMismatchedOptionalLabelValues() {

    }, longGaugeInstrument);
    recorder.addLongCounter(longCounterInstrument, 1, REQUIRED_LABEL_VALUES,

 * You may obtain a copy of the License at

    ArgumentCaptor<Runnable> callbackCaptor = ArgumentCaptor.forClass(Runnable.class);
      registry.registerLongCounter("counter1", DESCRIPTION, UNIT, REQUIRED_LABEL_KEYS,
    recorder.recordDoubleHistogram(doubleHistogramInstrument, 99.0, REQUIRED_LABEL_VALUES,
    recorder.addDoubleCounter(doubleCounterInstrument, 1.0, ImmutableList.of(),
  private final LongHistogramMetricInstrument longHistogramInstrument =
import io.grpc.MetricInstrumentRegistryAccessor;
      registry.registerDoubleHistogram("histogram1", DESCRIPTION, UNIT,

    verify(mockSink, times(2)).recordLongHistogram(eq(longHistogramInstrument), eq(99L),
    // Long UpDown Counter
  private MetricRecorder recorder;
          () -> recorder.recordLongGauge(
        .thenReturn(mock(MetricSink.Registration.class));
    verify(mockRegistration, never()).close();


  @Test(expected = IllegalArgumentException.class)
import static org.mockito.ArgumentMatchers.any;
        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
    verify(mockSink, times(2)).addLongUpDownCounter(eq(longUpDownCounterInstrument), eq(-10L),
  @Test(expected = IllegalArgumentException.class)

 * Unless required by applicable law or agreed to in writing, software
    verify(mockSink, times(2)).recordDoubleHistogram(eq(doubleHistogramInstrument),
  }
    verify(mockSink, times(2))
 *
    // Sink is initialized with zero measures, should trigger updateMeasures() on sinks
      registry.registerLongGauge("gauge0", DESCRIPTION, UNIT, REQUIRED_LABEL_KEYS,
        OPTIONAL_LABEL_VALUES);
  }
    recorder.addLongCounter(longCounterInstrument, 1, ImmutableList.of(),
  }
    recorder.addLongUpDownCounter(longUpDownCounterInstrument, 1, ImmutableList.of(),
    registration.close();
        OPTIONAL_LABEL_VALUES);
    verify(mockSink, times(2))
    verify(mockSink, times(10)).updateMeasures(registry.getMetricInstruments());
    verify(mockSink, never()).updateMeasures(registry.getMetricInstruments());
    verify(mockSink, times(12)).updateMeasures(anyList());
    verify(mockSink, never()).updateMeasures(registry.getMetricInstruments());
    verify(mockSink, times(4)).updateMeasures(anyList());
  public void addDoubleCounterMismatchedRequiredLabelValues() {

  private static final ImmutableList<String> OPTIONAL_LABEL_KEYS = ImmutableList.of(
import io.grpc.LongUpDownCounterMetricInstrument;
        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
    recorder.recordDoubleHistogram(doubleHistogramInstrument, 99.0, ImmutableList.of(),
            eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
          IllegalArgumentException.class,
      "OPTIONAL_VALUE_1");
  }
  @Test


        eq(REQUIRED_LABEL_VALUES), eq(OPTIONAL_LABEL_VALUES));
    recorder = new MetricRecorderImpl(sinks, registry);
  private MetricInstrumentRegistry registry =
