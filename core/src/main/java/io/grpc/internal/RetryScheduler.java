
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  void reset();
   */

public interface RetryScheduler {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at

 * Copyright 2023 The gRPC Authors
 *
 *
package io.grpc.internal;
   * Resets the scheduler, effectively cancelling any future retry operation.
   */
 * and the number of attempt is defined by implementing classes. Implementations should assure
   * has already been scheduled.
 * you may not use this file except in compliance with the License.
}
   * A request to schedule a future retry (or retries) for a failed operation. Noop if an operation
 */
 * Unless required by applicable law or agreed to in writing, software
 *
 * See the License for the specific language governing permissions and
 * This interface is used to schedule future retry attempts for a failed operation. The retry delay
 * limitations under the License.
 * that only one future retry operation is ever scheduled at a time.
  /**

  void schedule(Runnable retryOperation);
/**
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
