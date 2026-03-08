 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.CallCredentials;

      CallCredentials.MetadataApplier applier) {
/**
    applier.apply(headers);
 * Unless required by applicable law or agreed to in writing, software
  public void applyRequestMetadata(
 */
final class FakeCallCredentials extends CallCredentials {
}
 *
 */
import java.util.concurrent.Executor;

    headers.put(key, value);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*



 *
 * See the License for the specific language governing permissions and
  public <T> FakeCallCredentials(Metadata.Key<T> key, T value) {
 * you may not use this file except in compliance with the License.
  @Override
 * CallCredentials that provides a single, fixed header.
      CallCredentials.RequestInfo requestInfo,
 * You may obtain a copy of the License at
  private final Metadata headers;
      Executor appExecutor,
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2020 The gRPC Authors
 * limitations under the License.
 *
import io.grpc.Metadata;
  }
package io.grpc.internal;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    headers = new Metadata();
