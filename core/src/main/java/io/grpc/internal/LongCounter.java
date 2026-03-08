 */
 * See the License for the specific language governing permissions and

 * Copyright 2017 The gRPC Authors

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
public interface LongCounter {
 *
 * You may obtain a copy of the License at
  void add(long delta);
 * An interface for a long base counter.
 * distributed under the License is distributed on an "AS IS" BASIS,
  /** Returns the value of this counter. */

 * Unless required by applicable law or agreed to in writing, software
 */
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
/**
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  long value();
}
package io.grpc.internal;
  /** Adds the delta to this counter. */
/*
