 *
import java.util.concurrent.TimeUnit;
        + " \"name\" : \"authz\","
import org.junit.Test;
@RunWith(JUnit4.class)
          Executors.newSingleThreadScheduledExecutor());
  @Test
        + " \"allow_rules\": ["
  }
        + "         \"spiffe://foo.com\""
        + " ]"
        + "     \"name\": \"allow_all\""
  public void invalidPolicyFailsAuthzInterceptorCreation() throws Exception {
    try {
        + "       ]"
        + " \"deny_rules\": ["
    File policyFile = File.createTempFile("temp", "json");
 * Copyright 2022 The gRPC Authors
        + "   {"
  @Test
      fail("exception expected");
        + "   }"
import java.util.concurrent.Executors;
 * You may obtain a copy of the License at
import java.nio.file.Files;
    File policyFile = File.createTempFile("temp", "json");
}
        + "     \"name\": \"deny_foo\","


    File policyFile = File.createTempFile("temp", "json");
 */
 * See the License for the specific language governing permissions and
        + " ]"
public class FileWatcherAuthorizationServerInterceptorTest {
        + " \"name\" : \"authz\","
    policyFile.deleteOnExit();
        + "   }"
  public void invalidRefreshIntervalFailsScheduleRefreshes() throws Exception {
  }
  public void validPolicyCreatesFileWatcherAuthzInterceptor() throws Exception {
    Files.write(Paths.get(policyFile.getAbsolutePath()), policy.getBytes(UTF_8));
      fail("exception expected");
/*
    String policy = "{"
 * Unless required by applicable law or agreed to in writing, software
        + " \"allow_rules\": ["

import static org.junit.Assert.fail;
        + "}";
        + " ],"
    try {
import static org.junit.Assert.assertNotNull;
      interceptor.scheduleRefreshes(0, TimeUnit.SECONDS, 
import org.junit.runner.RunWith;
        + "   {"
import org.junit.runners.JUnit4;
  }
import java.io.IOException;
 * you may not use this file except in compliance with the License.
    FileWatcherAuthorizationServerInterceptor interceptor = 
import java.nio.file.Paths;
        FileWatcherAuthorizationServerInterceptor.create(policyFile);
    assertNotNull(interceptor);
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.authz;
        + "   {"
 *
    policyFile.deleteOnExit();
      assertThat(ioe).hasMessageThat().contains("malformed");
        + "     \"name\": \"allow_all\""
        + "     }"
 * Licensed under the Apache License, Version 2.0 (the "License");
    }

 *
        FileWatcherAuthorizationServerInterceptor.create(policyFile);
 *     http://www.apache.org/licenses/LICENSE-2.0
        + "   }"
  @Test
        + "     \"source\": {"
    assertNotNull(interceptor);
    Files.write(Paths.get(policyFile.getAbsolutePath()), policy.getBytes(UTF_8));

        + "       \"principals\": ["
    } catch (IllegalArgumentException iae) {
    String policy = "{"
      assertThat(iae).hasMessageThat().isEqualTo(
    Files.write(Paths.get(policyFile.getAbsolutePath()), policy.getBytes(UTF_8));
    policyFile.deleteOnExit();
    }
    } catch (IOException ioe) {
    FileWatcherAuthorizationServerInterceptor interceptor = 
        + "}";
    String policy = "{ \"name\": \"abc\",, }";

          "Refresh interval must be greater than 0");
import java.io.File;
      FileWatcherAuthorizationServerInterceptor.create(policyFile);
import static java.nio.charset.StandardCharsets.UTF_8;
import static com.google.common.truth.Truth.assertThat;
