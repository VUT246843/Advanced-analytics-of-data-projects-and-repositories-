  private static final class SharedCallCounterMapHolder {
  }
    if (ref != null) {
    }
    AtomicLong counter = null;
/**
 * Copyright 2020 The gRPC Authors
import com.google.common.annotations.VisibleForTesting;
 * You may obtain a copy of the License at
    this.counters = checkNotNull(counters, "counters");
        ref.enqueue();

      this.cluster = cluster;
import javax.annotation.Nullable;
      if (counter == null) {
      }
    }
        counters.remove(ref.cluster);
import static com.google.common.base.Preconditions.checkNotNull;
      if (clusterCounter.isEmpty()) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@ThreadSafe
    }
  private SharedCallCounterMap() {
import java.util.HashMap;
      clusterCounter.remove(ref.edsServiceName);
    private final String cluster;
        continue;
    @Nullable
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final Map<String, Map<String, CounterReference>> counters;

 * See the License for the specific language governing permissions and

 *
    cleanQueue();
  static SharedCallCounterMap getInstance() {
      clusterCounters.put(edsServiceName, ref);
      counter = new AtomicLong();
    this(new HashMap<String, Map<String, CounterReference>>());
      }
 * distributed under the License is distributed on an "AS IS" BASIS,
      if (clusterCounter.get(ref.edsServiceName) != ref) {
    if (counter == null) {
 * The global map for holding circuit breaker atomic counters.

      ref = new CounterReference(counter, refQueue, cluster, edsServiceName);
  }
    Map<String, CounterReference> clusterCounters = counters.get(cluster);
      }
    CounterReference(AtomicLong counter, ReferenceQueue<AtomicLong> refQueue, String cluster,
 */
  }
    private static final SharedCallCounterMap instance = new SharedCallCounterMap();
 * you may not use this file except in compliance with the License.
    CounterReference ref = clusterCounters.get(edsServiceName);
  }
    if (clusterCounters == null) {


import java.lang.ref.WeakReference;
  static final class CounterReference extends WeakReference<AtomicLong> {
    while ((ref = (CounterReference) refQueue.poll()) != null) {
 */
      this.edsServiceName = edsServiceName;
  }
  @VisibleForTesting
  private final ReferenceQueue<AtomicLong> refQueue = new ReferenceQueue<>();
final class SharedCallCounterMap implements CallCounterProvider {
        @Nullable String edsServiceName) {
  }
    }
  }

 *
      super(counter, refQueue);
 * Unless required by applicable law or agreed to in writing, software
  public synchronized AtomicLong getOrCreate(String cluster, @Nullable String edsServiceName) {
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
    CounterReference ref;
 * limitations under the License.
import io.grpc.xds.XdsNameResolverProvider.CallCounterProvider;
 *

    return SharedCallCounterMapHolder.instance;
import javax.annotation.concurrent.ThreadSafe;
      counters.put(cluster, clusterCounters);
  @VisibleForTesting
/*
  @VisibleForTesting
      counter = ref.get();

      clusterCounters = new HashMap<>();
import java.util.concurrent.atomic.AtomicLong;
package io.grpc.xds;
import java.lang.ref.ReferenceQueue;
    return counter;
import java.util.Map;
  SharedCallCounterMap(Map<String, Map<String, CounterReference>> counters) {
    }


}

  void cleanQueue() {
    private final String edsServiceName;
      Map<String, CounterReference> clusterCounter = counters.get(ref.cluster);
