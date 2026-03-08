 * changes, old resources are closed to avoid old config usages.
  }
      return closers.size();
    private final long id = closerId.getAndIncrement();
 *
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector;
  @GuardedBy("lock")
 *
    }
import java.util.concurrent.atomic.AtomicLong;
      Preconditions.checkState(closers.add(closer), "closer already registered");

  public void deregister(Closer closer) {


    }
  }

    private final Runnable closer;
  // Avoid HashSet since it does not decrease in size, forming a high water mark.
      oldClosers = closers;
    }
import java.util.Comparator;
 * Copyright 2021 The gRPC Authors
      return selector;

final class FilterChainSelectorManager {
  }

    /** {@code closer} may be run multiple times. */
  }
  public void updateSelector(FilterChainSelector newSelector) {
/**
    synchronized (lock) {
    @Override public int compare(Closer c1, Closer c2) {
  @GuardedBy("lock")
  private static class CloserComparator implements Comparator<Closer> {
    }
import com.google.common.annotations.VisibleForTesting;
  public static final class Closer {
 */
    synchronized (lock) {
  }
    }
  private FilterChainSelector selector;
 * you may not use this file except in compliance with the License.
    }
import com.google.common.base.Preconditions;
 * You may obtain a copy of the License at
import com.google.errorprone.annotations.concurrent.GuardedBy;
  int getRegisterCount() {
  }
    synchronized (lock) {
  public FilterChainSelector register(Closer closer) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Maintains the current xDS selector and any resources using that selector. When the selector
 */
 * Unless required by applicable law or agreed to in writing, software
    }

    TreeSet<Closer> oldClosers;
      return selector;
      closers = new TreeSet<Closer>(closers.comparator());

      closers.remove(closer);
    synchronized (lock) {
  /** Only safe to be called by code that is responsible for updating the selector.  */
    }
/*

 * limitations under the License.
  private TreeSet<Closer> closers = new TreeSet<Closer>(new CloserComparator());

    for (Closer closer : oldClosers) {
    public Closer(Runnable closer) {
      selector = newSelector;
      closer.closer.run();
package io.grpc.xds;
      this.closer = Preconditions.checkNotNull(closer, "closer");
  private static final AtomicLong closerId = new AtomicLong();
  private final Object lock = new Object();
 * See the License for the specific language governing permissions and
  @VisibleForTesting
    synchronized (lock) {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public FilterChainSelector getSelectorToUpdateSelector() {
      return Long.compare(c1.id, c2.id);
import java.util.TreeSet;
 * distributed under the License is distributed on an "AS IS" BASIS,

 *

 *     http://www.apache.org/licenses/LICENSE-2.0
}
