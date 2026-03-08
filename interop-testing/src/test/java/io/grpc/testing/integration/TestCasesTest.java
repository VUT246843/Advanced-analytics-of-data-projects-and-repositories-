  }
  public void testCaseNamesShouldMapToEnums() {
    };
    // names of testcases as defined in the interop spec
    // additional test cases
    String[] additionalTestCases = {
}
      "compute_engine_creds",
    Set<TestCases> testCaseSet = new HashSet<>(testCases.length);
 *
    String[] testCases = {
 *
/**
      "server_compressed_unary",
      "google_default_credentials",
import static org.junit.Assert.assertEquals;
      "very_large_request",
      "orca_oob"
      "client_compressed_streaming",
      "orca_per_rpc",
 * you may not use this file except in compliance with the License.

import org.junit.Test;
      "channel_soak",
  @Test(expected = IllegalArgumentException.class)

      "unimplemented_method",
      "client_compressed_unary_noprobe",

      "per_rpc_creds",
import java.util.HashSet;
    assertEquals(TestCases.values().length, testCaseSet.size());
 * distributed under the License is distributed on an "AS IS" BASIS,
      "empty_stream",
@RunWith(JUnit4.class)
      "server_compressed_streaming",
/*
public class TestCasesTest {
    };

    fromString("does_not_exist_1234");
      "empty_unary",
  public void unknownStringThrowsException() {
      "client_compressed_unary",
      "service_account_creds",

 * Unit tests for {@link TestCases}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      "rpc_soak"
      "compute_engine_channel_credentials",
    for (String testCase : testCases) {

    for (String testCase : additionalTestCases) {
      "oauth2_auth_token",
      "client_compressed_streaming_noprobe",
    assertEquals(testCases.length + additionalTestCases.length, TestCases.values().length);
      testCaseSet.add(TestCases.fromString(testCase));
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
 *
      "ping_pong",
      "custom_metadata",
import org.junit.runners.JUnit4;
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
      "timeout_on_sleeping_server",
package io.grpc.testing.integration;
import org.junit.runner.RunWith;
 */
      "jwt_token_creds",


      "pick_first_unary",
 * Copyright 2016 The gRPC Authors
 */
      "large_unary",
      "cancel_after_first_response",
      "server_streaming",
    }
 * limitations under the License.
      "cacheable_unary",
      "cancel_after_begin",
      testCaseSet.add(TestCases.fromString(testCase));
      "status_code_and_message",

 * Unless required by applicable law or agreed to in writing, software
      "special_status_message",
  @Test
import java.util.Set;
 * Licensed under the Apache License, Version 2.0 (the "License");

import static io.grpc.testing.integration.TestCases.fromString;
      "unimplemented_service",
      "client_streaming",
