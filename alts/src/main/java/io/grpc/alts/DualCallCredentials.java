 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (AltsContextUtil.check(requestInfo.getTransportAttrs())) {
import java.util.concurrent.Executor;
 *
/*


  }
 */
 *
 * You may obtain a copy of the License at
    tlsCallCredentials = tlsCallCreds;
package io.grpc.alts;
 * Copyright 2024 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    altsCallCredentials = altsCallCreds;
    } else {
 *
 * limitations under the License.
    }
 * See the License for the specific language governing permissions and
  private final CallCredentials altsCallCredentials;
}
      CallCredentials.MetadataApplier applier) {
/**
  }
final class DualCallCredentials extends CallCredentials {
      tlsCallCredentials.applyRequestMetadata(requestInfo, appExecutor, applier);
import io.grpc.CallCredentials;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * {@code CallCredentials} that will pick the right credentials based on whether the established
  @Override
      altsCallCredentials.applyRequestMetadata(requestInfo, appExecutor, applier);
  public DualCallCredentials(CallCredentials tlsCallCreds, CallCredentials altsCallCreds) {

      Executor appExecutor,
      CallCredentials.RequestInfo requestInfo,


  private final CallCredentials tlsCallCredentials;
  public void applyRequestMetadata(
 * connection is ALTS or TLS.
 */
