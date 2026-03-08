}
 * Unless required by applicable law or agreed to in writing, software
/**

  /** Returns the current nano time. */
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.internal;
 */
 *
 * into unit tests.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
  TimeProvider SYSTEM_TIME_PROVIDER = TimeProviderResolverFactory.resolveTimeProvider();
 * See the License for the specific language governing permissions and
public interface TimeProvider {
 */
 * limitations under the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
/*
 * Time source representing the current system time in nanos. Used to inject a fake clock
  long currentTimeNanos();

 * Copyright 2017 The gRPC Authors
 * You may obtain a copy of the License at
 *

