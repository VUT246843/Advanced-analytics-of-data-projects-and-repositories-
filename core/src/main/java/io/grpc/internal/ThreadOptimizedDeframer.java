 * A {@code Deframer} that optimizations by taking over part of the thread safety.
  /**
 * See the License for the specific language governing permissions and
 *
package io.grpc.internal;
  @Override
 * limitations under the License.
 */
 * Copyright 2019 The gRPC Authors
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
  void request(int numMessages);
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
   * throw exceptions in case of deframer error.
/*
 */
}

 *
   */
   * Behaves like {@link Deframer#request(int)} except it can be called from any thread. Must not
 * Licensed under the Apache License, Version 2.0 (the "License");
public interface ThreadOptimizedDeframer extends Deframer {
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,

