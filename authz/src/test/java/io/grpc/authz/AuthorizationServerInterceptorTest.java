
    String policy = "{ \"name\": \"abc\",, }";
import java.io.IOException;
      assertThat(ioe).hasMessageThat().contains("at line 1 column 18 path $.name");
  public void invalidPolicyFailsStaticAuthzInterceptorCreation() throws Exception {
        + " ],"
import org.junit.Test;
  public void validPolicyCreatesStaticAuthzInterceptor() throws Exception {
  @Test

}
import static org.junit.Assert.fail;
      assertThat(ioe).hasMessageThat().contains("malformed JSON");
 *
        + "   }"
        + "       \"principals\": ["
import static org.junit.Assert.assertNotNull;
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
        + "   }"
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        + " ]"
        + "     \"source\": {"
        + "         \"spiffe://foo.com\""
      fail("exception expected");
        + "     \"name\": \"allow_all\""
    } catch (IOException ioe) {
 * limitations under the License.
 * Copyright 2022 The gRPC Authors

    String policy = "{"
 *
        + "     \"name\": \"deny_foo\","
package io.grpc.authz;

 * You may obtain a copy of the License at
    try {

        + "   {"
        + " \"name\" : \"authz\","
      AuthorizationServerInterceptor.create(policy);
 */
  }
        + "       ]"
/*
  @Test
        + " \"deny_rules\": ["
import org.junit.runners.JUnit4;

    }
    assertNotNull(AuthorizationServerInterceptor.create(policy));
public class AuthorizationServerInterceptorTest {
import static com.google.common.truth.Truth.assertThat;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runner.RunWith;
 * distributed under the License is distributed on an "AS IS" BASIS,
        + "}";
        + "   {"
  }
        + "     }"
 * Unless required by applicable law or agreed to in writing, software
        + " \"allow_rules\": ["
@RunWith(JUnit4.class)
