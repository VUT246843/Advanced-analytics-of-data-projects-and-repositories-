
  }
 * You may obtain a copy of the License at
}
 *
  AtomicLongCounter() {
    return counter.get();
 * Copyright 2017 The gRPC Authors
 */

 * Licensed under the Apache License, Version 2.0 (the "License");

 * An implementation of {@link LongCounter} that is just an {@link AtomicLong}.
/*
/**
  public void add(long delta) {
   * Creates an {@link AtomicLongCounter}.
   */
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *

 */
package io.grpc.internal;
 * you may not use this file except in compliance with the License.
  @Override
 * Unless required by applicable law or agreed to in writing, software

 * distributed under the License is distributed on an "AS IS" BASIS,
  private final AtomicLong counter = new AtomicLong();
  }
  @Override
 * limitations under the License.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  public long value() {
final class AtomicLongCounter implements LongCounter {
    counter.getAndAdd(delta);
 *

import java.util.concurrent.atomic.AtomicLong;
  /**
