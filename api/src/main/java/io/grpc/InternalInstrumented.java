 * You may obtain a copy of the License at
 *
 * See the License for the specific language governing permissions and

 * you may not use this file except in compliance with the License.
 * An internal class. Do not use.
 * Copyright 2017 The gRPC Authors
 * support instrumentation, then the future will return a {@code null}.
/**
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
}
@Internal
 *

 */
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Returns the stats object.
 * limitations under the License.
package io.grpc;
  ListenableFuture<T> getStats();

 */
 * <p>An interface for types that <b>may</b> support instrumentation. If the actual type does not

/*
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
   */
public interface InternalInstrumented<T> extends InternalWithLogId {
import com.google.common.util.concurrent.ListenableFuture;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
