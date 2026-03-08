import org.junit.runners.JUnit4;
    map.getOrCreate(CLUSTER, EDS_SERVICE_NAME);
 *
    assertThat(counters).isEmpty();

    assertThat(counters.get(CLUSTER).get(EDS_SERVICE_NAME)).isNotNull();
 * you may not use this file except in compliance with the License.
    AtomicLong counter = map.getOrCreate(CLUSTER, EDS_SERVICE_NAME);
        return ref.isEnqueued();
  }
import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;



    assertThat(counters.get(CLUSTER)).isNotNull();
    assertThat(counter.get()).isEqualTo(0);
  @Test
    @SuppressWarnings("UnusedVariable")
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");

    });
        return ref.isEnqueued();
    });
    @SuppressWarnings("UnusedVariable") // assign to null for GC only
package io.grpc.xds;
      }
 */
public class SharedCallCounterMapTest {
      @SuppressWarnings("deprecation") // Use refersTo(null) once we require Java 17+
 * See the License for the specific language governing permissions and
    final CounterReference ref = counters.get(CLUSTER).get(EDS_SERVICE_NAME);

import org.junit.runner.RunWith;
  public void gcAndRecreate() {
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
/*
  private final Map<String, Map<String, CounterReference>> counters = new HashMap<>();
/**
    counter = null;
      @Override
import io.grpc.xds.SharedCallCounterMap.CounterReference;
}
    AtomicLong counter2 = map.getOrCreate(CLUSTER, EDS_SERVICE_NAME);
  }

      public boolean isDone() {
import static com.google.common.truth.Truth.assertThat;
 * limitations under the License.
 * You may obtain a copy of the License at
      public boolean isDone() {
    GcFinalization.awaitDone(new FinalizationPredicate() {
  private static final String EDS_SERVICE_NAME = null;
  private final SharedCallCounterMap map = new SharedCallCounterMap(counters);
 * Unless required by applicable law or agreed to in writing, software
  public void autoCleanUp() {
import java.util.HashMap;
 *
import com.google.common.testing.GcFinalization;
@RunWith(JUnit4.class)
    AtomicLong counter1 = map.getOrCreate(CLUSTER, EDS_SERVICE_NAME);
    counter = null;
  public void sharedCounterInstance() {
    GcFinalization.awaitDone(new FinalizationPredicate() {
      }
  private static final String CLUSTER = "cluster-foo.googleapis.com";

 * Copyright 2019 The gRPC Authors
  @Test
    AtomicLong counter = map.getOrCreate(CLUSTER, EDS_SERVICE_NAME);
import com.google.common.testing.GcFinalization.FinalizationPredicate;
  }
 *
 * Tests for {@link SharedCallCounterMap}.
      @Override
    map.cleanQueue();

import org.junit.Test;
      @SuppressWarnings("deprecation") // Use refersTo(null) once we require Java 17+
    final CounterReference ref = counters.get(CLUSTER).get(EDS_SERVICE_NAME);
    assertThat(counter2).isSameInstanceAs(counter1);
 * distributed under the License is distributed on an "AS IS" BASIS,
