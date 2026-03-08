      assertThat(cce).hasMessageThat().isEqualTo(
        .build();
        + "     \"name\": \"allow_dev\","
  }
    RBAC expected_allow_rbac = 
                    .build()).build())
                    .addRules(Permission.newBuilder()
                                                .setExact("foo").build())
        + "   {"
  public void incorrectRulesType() throws Exception {
      assertThat(iae).hasMessageThat().isEqualTo("rule \"name\" is absent or empty");
      assertThat(iae).hasMessageThat().isEqualTo("Unsupported \"key\" :method");
                .setOrIds(
        + "         {"
    try {
  public void emptySourceAndRequest() throws Exception {
        + " \"name\" : \"authz\" ,"
                                    .addRules(Permission.newBuilder()
    String policy = "{ \"name\": \"authz\" }";
package io.grpc.authz;
        + "}";
        + " ]"
        + "       ]"
        + "   {"
            Policy.newBuilder()
    List<RBAC> rbacs = AuthorizationPolicyTranslator.translate(policy);
            .build())
        + "       ]"
                                .setUrlPath(PathMatcher.newBuilder()
        + "           \"key\": \"dev-path\""
                                        .setExact("/pkg.service/foo").build()).build()).build())
                    Principal.Set.newBuilder()
  @Test
  public void unsupportedPseudoHeaders() throws Exception {
  @Test
        + "     \"request\": {"
    try {
                            .addRules(Permission.newBuilder()
        + "     \"name\": \"allow_access\","
        + " ]"
        .setAction(Action.ALLOW)
        + "       ]"
                                        .setHeader(HeaderMatcher.newBuilder()
        + " \"allow_rules\" : ["
            .addPermissions(Permission.newBuilder()
  @Test
 *
        + " \"name\" : \"authz\" ,"
                                        .setHeader(HeaderMatcher.newBuilder()
  public void missingHeaderValues() throws Exception {
                                        .setHeader(HeaderMatcher.newBuilder()

        + "     }"
                    .addIds(Principal.newBuilder()
    } catch (IllegalArgumentException iae) {
                                            .setName("dev-path")
      AuthorizationPolicyTranslator.translate(policy);
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
                                            .build())
        + "   }"
        .build();
  public void missingAllowRules() throws Exception {
                            .addRules(Permission.newBuilder()
            .build()).build();
                        .setAuthenticated(Authenticated.newBuilder()

        + "}";
        + "   },"
        RBAC.newBuilder()
        + "   {"
        + "           \"values\": ["
  @Test
    }
  }
        + "   }"
  public void unsupportedGrpcPrefixHeaders() throws Exception {
                                .setExact("spiffe://*.com").build()).build()).build())
        + "           \"values\": ["
            .addPrincipals(Principal.newBuilder().setAny(true))
  }
      AuthorizationPolicyTranslator.translate(policy);
                                            .build())
      AuthorizationPolicyTranslator.translate(policy);
  public void missingSourceAndRequest() throws Exception {
    List<RBAC> rbacs = AuthorizationPolicyTranslator.translate(policy);
        + "           \"key\": \"key-2\","
  @Test
                            .addRules(Permission.newBuilder()
            .addPrincipals(Principal.newBuilder().setAny(true))
    }
                    .build()))
      AuthorizationPolicyTranslator.translate(policy);
    }
  }
                                        .build())
      fail("exception expected");
        + "           \"values\": ["
        + "       ]"
        + "       ],"
  public void parseSourceSuccess() throws Exception {
                                    .setRegex(".+").build()).build()).build())
        + "     \"request\": {"
      AuthorizationPolicyTranslator.translate(policy);
        .setAction(Action.DENY)
        + "       \"headers\": ["
  public void missingHeaderKey() throws Exception {
        + "         }"
                            .build()).build())
        + "   }"
    try {
    String policy = "{"
        + " \"allow_rules\": ["
        + "     \"source\": {"
    String policy = "{"
                                                .setSafeRegex(RegexMatcher.newBuilder()
        + " ]"
        + "   {"
                    .addRules(Permission.newBuilder()
  @Test
                                            .build())
                            .addRules(Permission.newBuilder()
                        .setAuthenticated(Authenticated.newBuilder()
        + " ]"
        + "         \"/pkg.service/bar*\""
                        .setAndRules(Permission.Set.newBuilder()
    String policy = "{"
        .putPolicies("authz_allow_all", 
        RBAC.newBuilder()
        + "     \"name\": \"allow_access\","
                        .setAuthenticated(Authenticated.newBuilder()
                                        .build())
import io.envoyproxy.envoy.config.rbac.v3.RBAC;
        + "     \"name\": \"allow_all\","
            .build())
        + " \"name\" : \"authz\" ,"
            .addPermissions(Permission.newBuilder()
        + "           \"key\": \":method\","
        + "     \"name\": \"allow_access2\","

 * distributed under the License is distributed on an "AS IS" BASIS,
        + "     \"name\": \"deny_access\","
    RBAC expected_rbac = 
                .setAndRules(Permission.Set.newBuilder()
  public void parseRequestSuccess() throws Exception {
        + "           \"key\": \"Host\","
      assertThat(iae).hasMessageThat().isEqualTo("\"allow_rules\" is absent");
        + "   {"
        + "   }"
import io.envoyproxy.envoy.config.rbac.v3.Principal;
        + "         }"
        + "       \"paths\": ["
      AuthorizationPolicyTranslator.translate(policy);
    String policy = "{ \"name\": \"abc\",, }";
        + "   }"
  }
        + "       \"headers\": ["
      fail("exception expected");
    try {
        + "     }"


 * you may not use this file except in compliance with the License.
        + "   }"

    } catch (IllegalArgumentException iae) {
                                    .addRules(Permission.newBuilder()

        + "}";
            Policy.newBuilder()
                            .setPrincipalName(StringMatcher.newBuilder()
        + "     \"name\": \"deny_users\","
    } catch (IOException ioe) {
        + "   }"
      AuthorizationPolicyTranslator.translate(policy);
        + "}";
 *
import java.io.IOException;

        + "             \"*\""
      assertThat(iae).hasMessageThat().isEqualTo("\"values\" is absent or empty");
    } catch (IllegalArgumentException iae) {
                    .build()))
        + " \"allow_rules\" : ["
        + "       \"headers\": ["
        + "         \"spiffe://bar*\","
        + " ],"
        + "           \"values\": ["
        + "         }"

        + "     \"request\": {"
        + "   {"
    } catch (IllegalArgumentException iae) {
    String policy = "{"
          "value '[abc]' for key 'name' in '{name=[abc]}' is not String");
 * Copyright 2021 The gRPC Authors
    String policy = "{ \"name\": [\"abc\"] }";

/*
                    .addIds(Principal.newBuilder()
                                .setOrRules(Permission.Set.newBuilder()
        + "             \"*bar\""
        + "     \"name\": \"allow_dev\","
  @Test
 * limitations under the License.
    }
        + "     \"name\": \"allow_any\","
        + "       \"headers\": ["
        + "         \"*baz\""
        .putPolicies("authz_deny_users", 
      assertThat(iae).hasMessageThat().isEqualTo("\"values\" is absent or empty");
        + "       ]"
        + " ]"
        + "   }"
import io.envoyproxy.envoy.config.rbac.v3.Principal.Authenticated;
    try {
        + "   {"
  @Test
        .putPolicies("authz_allow_any", 
  @Test
                        .setAuthenticated(Authenticated.newBuilder()
        + "   {"
    String policy = "{"
        + "     \"request\": {"
        + "             \"foo\""
                            .build()).build())
  }
        + " \"allow_rules\" : {}"
        + "       ]"
      fail("exception expected");
    String policy = "{"
        + "     \"request\": {"
                            .setPrincipalName(StringMatcher.newBuilder()
 *
                                            .setStringMatch(StringMatcher.newBuilder()
        + "         {"
        + "           ]"
        + "}";
                        .setAuthenticated(Authenticated.newBuilder()
    try {
      assertThat(iae).hasMessageThat().isEqualTo("\"name\" is absent or empty");
        + " \"name\" : \"authz\" ,"
    } catch (IllegalArgumentException iae) {
        + "       \"headers\": ["
import static com.google.common.truth.Truth.assertThat;
        + "}";

                                        .build())
                                                .setPrefix("/dev/path/").build())
        + "       ]"
      assertThat(iae).hasMessageThat().isEqualTo("\"key\" is absent or empty");
                                        .setSuffix("baz").build()).build()).build())
        + " ]"
        + " \"name\" : \"abc\" ,"
            .addPermissions(Permission.newBuilder().setAny(true))
      AuthorizationPolicyTranslator.translate(policy);
        + " \"deny_rules\": ["
                                        .setHeader(HeaderMatcher.newBuilder()
    assertEquals(2, rbacs.size());
      fail("exception expected");
        + "           \"key\": \"key-1\","
        + "         }"
    try {
        + "             \"foo\","
        RBAC.newBuilder()
        + "     }"
                                .setUrlPath(PathMatcher.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
        + " ]"
                            .build()).build())


                        .setOrRules(Permission.Set.newBuilder()
        + " \"name\" : \"authz\" ,"
        + "         {"
                                .setOrRules(Permission.Set.newBuilder()
        + "           ]"
        + "         {"
    String policy = "{"
        + "   {"
                    Principal.Set.newBuilder()
        + "       \"headers\": ["
  @Test
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher;
        + "         },"
 * You may obtain a copy of the License at
        + "       \"paths\": ["
    String policy = "{"
        + " \"deny_rules\": ["
        + "           ]"
        + "   }"
    assertEquals(expected_rbac, rbacs.get(0));

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }

    assertEquals(expected_rbac, rbacs.get(0));
    assertEquals(2, rbacs.size());
import org.junit.runner.RunWith;
            .build())
        .putPolicies("authz_allow_all", 
    }
        + "           \"key\": \"grpc-xxx\","
        + "         {"
    }
    List<RBAC> rbacs = AuthorizationPolicyTranslator.translate(policy);
                                                .setSuffix("bar").build())
        + "     }"
  }
    assertEquals(expected_allow_rbac, rbacs.get(1));
      fail("exception expected");
        + " \"allow_rules\" : ["
        + "     \"source\": {"
    } catch (ClassCastException cce) {
 *     http://www.apache.org/licenses/LICENSE-2.0
                .setOrIds(
        + " \"allow_rules\": ["
    String policy = "{"
    List<RBAC> rbacs = AuthorizationPolicyTranslator.translate(policy);
        + " \"allow_rules\": ["
                                            .build())
  @Test

        .build();
    }
                    .build()).build())
  public void unsupportedHostHeaders() throws Exception {
    String policy = "{"
        + "         {"
        + "         \"spiffe://foo.com\","
  }
    RBAC expected_rbac = 
    try {
import io.envoyproxy.envoy.config.rbac.v3.Permission;
        + " ]"
    RBAC expected_allow_rbac = 
    } catch (IllegalArgumentException iae) {
        + "   {}"
        + "       ]"
import org.junit.Test;
        + " ],"
                    .addIds(Principal.newBuilder()
        + "     \"name\": \"allow_access\","
        + "         }"

  }
                                    .build()).build()).build()).build()).build()))
      fail("exception expected");
    } catch (IllegalArgumentException iae) {
        + "}";
  public void missingAuthorizationPolicyName() throws Exception {
            .addPrincipals(Principal.newBuilder().setAny(true))
        + "             \"foo\""
        + "             \"foo\""
                            .setPrincipalName(StringMatcher.newBuilder()
        + " \"allow_rules\": ["
  }
            .addPermissions(Permission.newBuilder().setAny(true))
        + "     \"source\": {},"
        + "         {}"
        + " ]"
        + "     }"
                                .setExact("spiffe://foo.com").build()).build()).build())
    String policy = "{"
import static org.junit.Assert.assertEquals;
                    .addRules(Permission.newBuilder()
                                .setSuffix("baz").build()).build()).build())
public class AuthorizationPolicyTranslatorTest {
    assertEquals(1, rbacs.size());
            Policy.newBuilder()
        + "       ]"
                                                    .setRegex(".+").build()).build())
        + " \"name\" : \"authz\" ,"
        RBAC.newBuilder()
  }
    try {
    try {
      AuthorizationPolicyTranslator.translate(policy);
                                    .build()).build())
      fail("exception expected");
import io.envoyproxy.envoy.type.matcher.v3.PathMatcher;
        + " \"allow_rules\": ["
        + "     \"request\": {}"
        + "     \"name\": \"allow_dev\","
        + "         \"spiffe://*.com\""
            .addPrincipals(Principal.newBuilder().setAny(true))
        + "           \"values\": [\"/dev/path/*\"]"
  @Test
      AuthorizationPolicyTranslator.translate(policy);
        + "       \"headers\": ["
        + "         \"/pkg.service/foo\","
            Policy.newBuilder()
    } catch (IllegalArgumentException iae) {
        + "           ]"
    assertEquals(expected_deny_rbac, rbacs.get(0));
        + " \"name\" : \"authz\" ,"
    assertEquals(expected_deny_rbac, rbacs.get(0));
                                            .setName("key-2")
    }
      fail("exception expected");
                .setAndRules(Permission.Set.newBuilder()
        + " \"name\" : \"abc\" ,"
 * Unless required by applicable law or agreed to in writing, software
 */
            .build()).build();
            .addPermissions(Permission.newBuilder().setAny(true))
        + "}";
                            .setPrincipalName(StringMatcher.newBuilder()
          "value '{}' for key 'allow_rules' in '{name=abc, allow_rules={}}' is not List");
    }

        + "   }"
        + "   {"
        .putPolicies("authz_allow_access2",
        + "   {"
        + " \"allow_rules\": ["
    try {
      assertThat(ioe).hasMessageThat().contains("malformed JSON");
        + "           \"key\": \"dev-path\","
        + " ]"
    }
        + "         {"
    RBAC expected_deny_rbac = 
            .build()).build();
 * See the License for the specific language governing permissions and
import io.envoyproxy.envoy.config.rbac.v3.RBAC.Action;
    assertEquals(1, rbacs.size());
                    .addIds(Principal.newBuilder()
    String policy = "{"
  public void emptyHeaderValues() throws Exception {
        + "       \"principals\": ["
  @Test
                    .addRules(Permission.newBuilder()
        + "         {"
        + "     }"
import java.util.List;
        + " \"name\" : \"authz\" ,"
        + "}";
  }
        + "     }"
        + "         }"
        + "}";
                            .setPrincipalName(StringMatcher.newBuilder()
            .addPermissions(Permission.newBuilder().setAny(true))
                                .setSafeRegex(RegexMatcher.newBuilder()
    } catch (ClassCastException cce) {
    try {
                            .addRules(Permission.newBuilder()
    String policy = "{}";
}
                                            .setName("key-1")
        + "         \"*baz\","
  }
    }
        + "     \"name\": \"allow_access1\","
@RunWith(JUnit4.class)
        + "           \"key\": \"dev-path\","
                .setAndRules(Permission.Set.newBuilder()
        + "         \"*\""
            Policy.newBuilder()
        + "   {"
                                            .setStringMatch(StringMatcher.newBuilder()
            .addPrincipals(Principal.newBuilder()
      assertThat(iae).hasMessageThat().isEqualTo("Unsupported \"key\" Host");
        .putPolicies("authz_allow_access1",
import org.junit.runners.JUnit4;
  }
        .setAction(Action.DENY)
  public void missingRuleName() throws Exception {

            .addPermissions(Permission.newBuilder()
        .putPolicies("authz_deny_access", 
  @Test
      fail("exception expected");
        + " \"name\" : \"authz\" ,"
            .build())
                        .build())
                                    .addRules(Permission.newBuilder()
                                .setPrefix("spiffe://bar").build()).build()).build())
        + "   }"
            Policy.newBuilder()
        + "       ]"
        RBAC.newBuilder()
        + "         }"
            .addPrincipals(Principal.newBuilder().setAny(true))
      fail("exception expected");
        + "       \"principals\": ["
        + "}";
                                        .build())
import io.envoyproxy.envoy.config.route.v3.HeaderMatcher;
        + "   }"
                                    .setPath(StringMatcher.newBuilder()
                            .addRules(Permission.newBuilder()
import io.envoyproxy.envoy.config.rbac.v3.Policy;
        + "     \"request\": {"
      assertThat(iae).hasMessageThat().isEqualTo("Unsupported \"key\" grpc-xxx");
        + "     }"
                                    .build()).build())
                                    .addRules(Permission.newBuilder()
        .setAction(Action.ALLOW)
        + "     }"
                                .setOrRules(Permission.Set.newBuilder()
                        .setOrRules(Permission.Set.newBuilder()
      fail("exception expected");
        + "     \"request\": {"
      AuthorizationPolicyTranslator.translate(policy);
        + " \"allow_rules\": ["
        + "}";
                                    .setPath(StringMatcher.newBuilder()
        + "     \"request\": {"
        + "       \"headers\": ["
                                            .setStringMatch(StringMatcher.newBuilder()
            .addPrincipals(Principal.newBuilder()
  @Test
  }
        + "     }"
        + " \"allow_rules\": ["
        + " ]"
    }
      fail("exception expected");
    assertEquals(expected_allow_rbac, rbacs.get(1));
        + "       ]"
    RBAC expected_deny_rbac = 
    } catch (IllegalArgumentException iae) {
  @Test
  public void incorrectAuthorizationPolicyName() throws Exception {
      assertThat(cce).hasMessageThat().isEqualTo(
      AuthorizationPolicyTranslator.translate(policy);
                                        .setPrefix("/pkg.service/bar").build()).build()).build())
                                            .setName("key-1")
        .setAction(Action.ALLOW)
        + "           ]"
        + "     \"name\": \"allow_all\""
        + "           \"values\": ["
  public void invalidPolicy() throws Exception {
        + " \"name\" : \"authz\" ,"
        + "     \"request\": {"
        + "     }"
            Policy.newBuilder()
                                    .setPath(StringMatcher.newBuilder()
        .setAction(Action.ALLOW)
                        .setAndRules(Permission.Set.newBuilder()
      assertThat(ioe).hasMessageThat().contains("at line 1 column 18 path $.name");
import static org.junit.Assert.fail;
        + "           \"values\": []"
                    .addIds(Principal.newBuilder()
                                .setUrlPath(PathMatcher.newBuilder()
                                            .setStringMatch(StringMatcher.newBuilder()
        RBAC.newBuilder()
        + "   {"
