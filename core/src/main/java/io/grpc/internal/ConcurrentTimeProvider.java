 * distributed under the License is distributed on an "AS IS" BASIS,
/**
  public long currentTimeNanos() {

  }
 * Licensed under the Apache License, Version 2.0 (the "License");
}
 * See the License for the specific language governing permissions and
 * limitations under the License.

 * Copyright 2024 The gRPC Authors
 * {@link TimeProvider}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
 *
  @Override
/*


final class ConcurrentTimeProvider implements TimeProvider {
 * Unless required by applicable law or agreed to in writing, software
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 */

 * you may not use this file except in compliance with the License.
    return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
 * {@link ConcurrentTimeProvider} resolves ConcurrentTimeProvider which implements
import java.util.concurrent.TimeUnit;
 *
package io.grpc.internal;
 *
