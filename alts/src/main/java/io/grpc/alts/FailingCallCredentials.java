

/**
package io.grpc.alts;
    applier.fail(status);
  }
 */
 */

 *
      CallCredentials.MetadataApplier applier) {
 * Unless required by applicable law or agreed to in writing, software

      Executor appExecutor,
  }
      CallCredentials.RequestInfo requestInfo,
 * See the License for the specific language governing permissions and
 * {@code CallCredentials} that always fail the RPC.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.base.Preconditions;

  @Override
  public void applyRequestMetadata(
  public FailingCallCredentials(Status status) {
  private final Status status;
import io.grpc.Status;
 *
 * you may not use this file except in compliance with the License.
import io.grpc.CallCredentials;
 *
import java.util.concurrent.Executor;
 * Copyright 2020 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
/*
    this.status = Preconditions.checkNotNull(status, "status");
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
}
final class FailingCallCredentials extends CallCredentials {
 * Licensed under the Apache License, Version 2.0 (the "License");
