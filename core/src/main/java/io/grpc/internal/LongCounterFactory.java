 */
  /**
      return new AtomicLongCounter();
 * You may obtain a copy of the License at
   * Creates a LongCounter.
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * A factory for creating {@link LongCounter} objects. The concrete implementation returned may
 * See the License for the specific language governing permissions and
 *
 * be platform dependent.
  }

 * Unless required by applicable law or agreed to in writing, software
final class LongCounterFactory {
 *
   */
 * you may not use this file except in compliance with the License.
package io.grpc.internal;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static LongCounter create() {
 * Copyright 2017 The gRPC Authors
      return new ReflectionLongAdderCounter();
    } else {
    if (ReflectionLongAdderCounter.isAvailable()) {
/**
}
 */
    }
