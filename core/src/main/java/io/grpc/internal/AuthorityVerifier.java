 *
 * limitations under the License.

}
import io.grpc.Status;
 * distributed under the License is distributed on an "AS IS" BASIS,
/** Verifier for the outgoing authority pseudo-header against peer cert. */

 *
 * you may not use this file except in compliance with the License.
 * Copyright 2025 The gRPC Authors
/*
 * Unless required by applicable law or agreed to in writing, software
 */
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.internal;
  Status verifyAuthority(String authority);

 * See the License for the specific language governing permissions and
public interface AuthorityVerifier {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
