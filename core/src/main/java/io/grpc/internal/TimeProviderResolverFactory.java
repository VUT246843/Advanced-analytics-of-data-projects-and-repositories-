 * Copyright 2024 The gRPC Authors
    }
final class TimeProviderResolverFactory {
 * you may not use this file except in compliance with the License.
      return new ConcurrentTimeProvider();
}

/**
 *
  static TimeProvider resolveTimeProvider() {
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
      Class.forName("java.time.Instant");

 * {@link TimeProviderResolverFactory} resolves Time providers.
package io.grpc.internal;
 * See the License for the specific language governing permissions and
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 *
    try {

 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
  }
      return new InstantTimeProvider();
 */
    } catch (ClassNotFoundException ex) {
 */
