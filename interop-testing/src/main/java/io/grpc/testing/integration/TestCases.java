 * Enum of interop test cases.
 *     http://www.apache.org/licenses/LICENSE-2.0
  CACHEABLE_UNARY("cacheable unary rpc sent using GET"),
   * matching is done case insensitive.

  CLIENT_COMPRESSED_UNARY("client compressed unary request"),
      "google default credentials, i.e. GoogleManagedChannel based auth"),
 * Copyright 2016 The gRPC Authors
  SERVER_STREAMING("single request with response streaming"),
   * Returns a description of the test case.

/**
    return name().toLowerCase(Locale.ROOT);
  GOOGLE_DEFAULT_CREDENTIALS(
 */
package io.grpc.testing.integration;
    return description;

 * Unless required by applicable law or agreed to in writing, software
  SERVER_COMPRESSED_STREAMING("server per-message compression on stream"),
  /**
  EMPTY_STREAM("A stream that has zero-messages in both directions"),
    this.description = description;
  CUSTOM_METADATA("unary and full duplex calls with metadata"),
 *
   */
    return TestCases.valueOf(s.toUpperCase(Locale.ROOT));
   * Returns the {@link TestCases} matching the string {@code s}. The
  }
  @Override
  }
   */
  SERVICE_ACCOUNT_CREDS("large_unary with compute engine auth"),
  CLIENT_COMPRESSED_STREAMING_NOPROBE(

  }
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  CHANNEL_SOAK("sends 'soak_iterations' large_unary rpcs in a loop, each on a new channel"),
  }
  SERVER_COMPRESSED_UNARY("server compressed unary response"),
  public String toString() {
  CANCEL_AFTER_BEGIN("cancel stream after starting it"),
 * You may obtain a copy of the License at
}

  RPC_SOAK("sends 'soak_iterations' large_unary rpcs in a loop, each on the same channel"),
  PICK_FIRST_UNARY("all requests are sent to one server despite multiple servers are resolved"),
  LARGE_UNARY("single request and (large) response"),
import java.util.Locale;
  TestCases(String description) {
  STATUS_CODE_AND_MESSAGE("request error code and message"),
  COMPUTE_ENGINE_CREDS("large_unary with service_account auth"),
  ORCA_OOB("report backend metrics out-of-band");
  VERY_LARGE_REQUEST("very large request"),
 *
    Preconditions.checkNotNull(s, "s");
  UNIMPLEMENTED_METHOD("call an unimplemented RPC method"),
/*
public enum TestCases {
  UNIMPLEMENTED_SERVICE("call an unimplemented RPC service"),
  /**
  CLIENT_COMPRESSED_STREAMING("client per-message compression on stream"),
 *
  TIMEOUT_ON_SLEEPING_SERVER("timeout before receiving a response"),
  JWT_TOKEN_CREDS("JWT-based auth"),
  CLIENT_STREAMING("request streaming with single response"),
  PER_RPC_CREDS("per rpc raw oauth2 access token auth"),
  public String description() {
  PING_PONG("full-duplex ping-pong streaming"),
 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.common.base.Preconditions;
  ORCA_PER_RPC("report backend metrics per query"),
  COMPUTE_ENGINE_CHANNEL_CREDENTIALS("large unary with compute engine channel builder"),
  private final String description;
  CANCEL_AFTER_FIRST_RESPONSE("cancel on first response"),
  OAUTH2_AUTH_TOKEN("raw oauth2 access token auth"),
 */


 * See the License for the specific language governing permissions and
      "client compressed unary request (skip initial feature-probing request)"),
  SPECIAL_STATUS_MESSAGE("special characters in status message"),
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
  CLIENT_COMPRESSED_UNARY_NOPROBE(

  public static TestCases fromString(String s) {
  EMPTY_UNARY("empty (zero bytes) request and response"),
      "client per-message compression on stream (skip initial feature-probing request)"),
