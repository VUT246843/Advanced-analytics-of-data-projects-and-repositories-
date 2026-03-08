    verify(credentials).getRequestMetadata(eq(expectedUri));
    }

  private MetadataApplier applier;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
        new GoogleAuthLibraryCallCredentials(credentials);
        }
    Status status = statusCaptor.getValue();
    GoogleAuthLibraryCallCredentials callCredentials =
    assertEquals(Status.Code.UNAUTHENTICATED, status.getCode());
        Map<String, List<String>> metadata;
    Iterable<String> authorization = headers.getAll(AUTHORIZATION);


    GoogleAuthLibraryCallCredentials callCredentials =
    Status status = statusCaptor.getValue();
  }
import java.security.PrivateKey;
      return authority;
        || "https://example.com:123/a.service".equals(payload.get("aud")));
    assertArrayEquals(new String[]{"Bearer allyourbase"},
    }).when(credentials).getRequestMetadata(
    };
  }
    when(credentials.getRequestMetadata(eq(expectedUri))).thenThrow(exception);
    values.put("Authorization", "token1");

        new GoogleAuthLibraryCallCredentials(credentials);


import com.google.auth.oauth2.GoogleCredentials;

    boolean retryable = true;
    Exception exception = new RuntimeException("Broken");
    values.put("Authorization", "token1");
      return method;


    // Anything less than PRIVACY_AND_INTEGRITY should fail
    assertArrayEquals("token3".getBytes(US_ASCII), Iterables.get(extraAuthorization, 0));
    Mockito.when(factory.create()).thenThrow(new AssertionError());
  @SuppressWarnings("unchecked")
    @Override
            .setHttpTransportFactory(factory)
    values.put("Extra-Authorization-bin", "dG9rZW40");  // bytes "token4" in base64
    }
        new GoogleAuthLibraryCallCredentials(credentials);
  @Test
    verify(applier).apply(headersCaptor.capture());

    String[] parts = token.split("\\.", 3);
        new GoogleAuthLibraryCallCredentials(credentials);

    final String authority;
  @After
  public void serviceUri() throws Exception {
 *
  public void serviceAccountToJwt() throws Exception {
    verify(applier).apply(headersCaptor.capture());
      .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())

import static org.junit.Assert.assertTrue;
 * you may not use this file except in compliance with the License.
    final Credentials credentials = GoogleCredentials.create(token);
import com.google.auth.RequestMetadataCallback;
        new RequestInfoImpl(SecurityLevel.INTEGRITY), executor, applier);
            .build();
    Metadata headers = headersCaptor.getValue();

    verify(applier).fail(statusCaptor.capture());
    verify(credentials).getRequestMetadata(eq(new URI("https://example.com/a.service")));

  private static final SecurityLevel SECURITY_LEVEL = SecurityLevel.PRIVACY_AND_INTEGRITY;

    verify(credentials).getRequestMetadata(eq(expectedUri));
import com.google.common.collect.LinkedListMultimap;
import static org.mockito.Mockito.verify;
            .setPrivateKeyId("test-private-key-id")
        Iterables.toArray(authorization, String.class));
    GoogleAuthLibraryCallCredentials callCredentials =
  }
 */

    assertEquals(0, runPendingRunnables());
    private final boolean retryable;
      privateKey = CertificateUtils.getPrivateKey(server1Key);
import com.google.auth.http.HttpTransportFactory;
import io.grpc.CallCredentials.MetadataApplier;
      "Extra-Authorization-bin", Metadata.BINARY_BYTE_MARSHALLER);


  }
    String jsonHeader = new String(BaseEncoding.base64Url().decode(parts[0]), US_ASCII);
  public void setUp() throws Exception {
      this.authority = authority;

import static org.junit.Assert.assertEquals;
      @Override

    Iterable<String> authorization = headers.getAll(AUTHORIZATION);
  @Test
import org.junit.runners.JUnit4;
    verify(credentials).getRequestMetadata(eq(new URI("https://example.com:123/a.service")));
  private URI expectedUri = URI.create("https://testauthority/a.service");
    String jsonPayload = new String(BaseEncoding.base64Url().decode(parts[1]), US_ASCII);
        .thenReturn(null, Multimaps.asMap(values), null);
  private Executor executor = new Executor() {
  }
import java.io.InputStream;


    GoogleAuthLibraryCallCredentials callCredentials =
  private Credentials credentials;

    @Override public int getRetryCount() {
  }
import org.junit.Test;
            .build();

    verify(credentials).getRequestMetadata(eq(expectedUri));
  public void credentialsReturnNullMetadata() throws Exception {
    Exception exception = new RetryableException(retryable);
  }
    GoogleAuthLibraryCallCredentials callCredentials =

import com.google.common.collect.Iterables;
    assertEquals("test-quota-project-id", Iterables.getOnlyElement(headers.getAll(quotaProject)));

    Iterable<String> authorization = headers.getAll(AUTHORIZATION);
  }
    RequestInfoImpl(String authority, SecurityLevel securityLevel) {

      public Void answer(InvocationOnMock invocation) {
    @Override
            .setPrivateKey(privateKey)

    RequestInfoImpl(SecurityLevel securityLevel) {
import java.util.ArrayList;
  private static final Metadata.Key<String> AUTHORIZATION = Metadata.Key.of("Authorization",
    final AccessToken token = new AccessToken("allyourbase", new Date(Long.MAX_VALUE));
        return null;

    runPendingRunnables();
    }
    Metadata headers = headersCaptor.getValue();
import org.junit.After;
  @Captor
    // JWT is reasonably long. Normal tokens aren't.
      Metadata.ASCII_STRING_MARSHALLER);
    Map<?, ?> payload = (Map<?, ?>) JsonParser.parse(jsonPayload);
    public String getAuthority() {
  @Mock
  }
    Map<?, ?> header = (Map<?, ?>) JsonParser.parse(jsonHeader);

    when(credentials.getRequestMetadata(eq(expectedUri))).thenReturn(Multimaps.asMap(values));
        new RequestInfoImpl("example.com:123"), executor, applier);
    values.put("Authorization", "token1");
    }
      }
import io.grpc.SecurityLevel;
    assertEquals("test-email@example.com", payload.get("iss"));
    }
      return Attributes.EMPTY;
      .build();


            .setClientEmail("test-email@example.com")
    GoogleAuthLibraryCallCredentials callCredentials =
    assertEquals(exception, status.getCause());

    assertArrayEquals(new String[]{"Bearer allyourbase"},
    Iterable<String> authorization = headerList.get(1).getAll(AUTHORIZATION);
  @Test
    values.put("Authorization", "token2");
import static org.mockito.Mockito.times;
        return token;
    callCredentials.applyRequestMetadata(new RequestInfoImpl("example.com:123"), executor, applier);
import com.google.auth.oauth2.ServiceAccountCredentials;
  }
    Metadata headers = headersCaptor.getValue();
    runPendingRunnables();
    callCredentials.applyRequestMetadata(
    assertTrue("https://example.com/".equals(payload.get("aud"))
import java.io.IOException;
    doAnswer(new Answer<Void>() {
    List<Metadata> headerList = headersCaptor.getAllValues();
    callCredentials.applyRequestMetadata(
    GoogleAuthLibraryCallCredentials callCredentials =
    assertEquals("test-email@example.com", payload.get("sub"));
    assertEquals(0, headerList.get(2).keys().size());
    for (int i = 0; i < 3; i++) {
        any(Executor.class),
    OAuth2Credentials credentials = new OAuth2Credentials() {
      this.retryable = retryable;
    verify(applier).apply(headersCaptor.capture());
    Iterable<String> authorization = headers.getAll(AUTHORIZATION);
    }


    RequestInfoImpl(String authority) {
      public AccessToken refreshAccessToken() throws IOException {
import io.grpc.testing.TlsTesting;
    public SecurityLevel getSecurityLevel() {
    assertArrayEquals("token4".getBytes(US_ASCII), Iterables.get(extraAuthorization, 1));


        Iterables.getOnlyElement(headers.getAll(AUTHORIZATION)).substring("Bearer ".length());
    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);

    verify(applier, times(3)).apply(headersCaptor.capture());

        Credentials mock = (Credentials) invocation.getMock();
import static org.mockito.Mockito.when;
package io.grpc.auth;
import io.grpc.internal.JsonParser;
      super("Broken");
    verify(applier).fail(statusCaptor.capture());

            .setPrivateKeyId("test-private-key-id")
  }
    Metadata.Key<String> quotaProject = Metadata.Key
    assertEquals(Status.Code.UNAUTHENTICATED, status.getCode());
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
import java.util.concurrent.Executor;

    boolean retryable = false;
    Status status = statusCaptor.getValue();
  }
    assertEquals(IllegalArgumentException.class, status.getCause().getClass());
    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);
          callback.onFailure(ex);

          return null;
    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);

    final SecurityLevel securityLevel;
    verify(credentials, times(3)).getRequestMetadata(eq(expectedUri));
import static org.junit.Assert.assertArrayEquals;
        ServiceAccountCredentials.newBuilder()

    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);
    verify(applier).apply(headersCaptor.capture());
    try (InputStream server1Key = TlsTesting.loadCert("server1.key")) {
        new GoogleAuthLibraryCallCredentials(credentials);
    Metadata headers = headersCaptor.getValue();
    callCredentials.applyRequestMetadata(
    final AccessToken token = new AccessToken("allyourbase", new Date(Long.MAX_VALUE));
  private static final String AUTHORITY = "testauthority";
  public void tearDown() {
    return savedPendingRunnables.size();
      this(authority, SECURITY_LEVEL);
    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);

    Status status = statusCaptor.getValue();
    when(credentials.getRequestMetadata(eq(expectedUri))).thenThrow(exception);
        } catch (Exception ex) {
    }
        Iterables.toArray(authorization, String.class));
            .setClientId("test-client")

import java.net.URI;
            .setClientEmail("test-email@example.com")
        new GoogleAuthLibraryCallCredentials(credentials, null);
import io.grpc.Status;
  }
    }
  @Test
    verify(applier).fail(statusCaptor.capture());

  };
 * Licensed under the Apache License, Version 2.0 (the "License");
        new GoogleAuthLibraryCallCredentials(credentials);
    ServiceAccountCredentials credentials =
    assertTrue(authorization[0], authorization[0].startsWith("Bearer "));
  public void credentialsFailsWithRetryableRetryableException() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
    String[] authorization = Iterables.toArray(headers.getAll(AUTHORIZATION), String.class);
import static java.nio.charset.StandardCharsets.US_ASCII;
    when(credentials.getRequestMetadata(eq(expectedUri)))
    ServiceAccountCredentials credentials =
  private static final Metadata.Key<byte[]> EXTRA_AUTHORIZATION = Metadata.Key.of(
  }

    @Override


      r.run();
    // google-auth-library-java 0.25.2 began stripping the grpc service name from the audience.
    Exception exception = new RetryableException(retryable);
    assertNull(GoogleAuthLibraryCallCredentials.createJwtHelperOrNull(null));
import com.google.auth.oauth2.OAuth2Credentials;
      this.securityLevel = securityLevel;
      callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);
    assertEquals("test-private-key-id", header.get("kid"));

    GoogleAuthLibraryCallCredentials callCredentials =
        callback.onSuccess(metadata);
  @Mock
            .setQuotaProjectId("test-quota-project-id")
    GoogleAuthLibraryCallCredentials callCredentials =
    verify(applier).fail(statusCaptor.capture());
    public RetryableException(boolean retryable) {
import com.google.auth.Retryable;
    verify(credentials).getRequestMetadata(eq(expectedUri));
        ServiceAccountCredentials.newBuilder()

    Status status = statusCaptor.getValue();


    ArrayList<Runnable> savedPendingRunnables = pendingRunnables;
    GoogleAuthLibraryCallCredentials callCredentials =
import io.grpc.MethodDescriptor;
import org.mockito.ArgumentCaptor;
import java.util.List;
import org.mockito.Mockito;

    pendingRunnables = new ArrayList<>();

    @Override
    when(credentials.getRequestMetadata(eq(expectedUri))).thenReturn(Multimaps.asMap(values));
          metadata = mock.getRequestMetadata(uri);
 */
    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);
    for (Runnable r : savedPendingRunnables) {
    assertArrayEquals(new String[]{"token1", "token2"},
    verify(applier).apply(headersCaptor.capture());
      .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
    public MethodDescriptor<?, ?> getMethodDescriptor() {
    assertEquals(0, headerList.get(0).keys().size());
        any(URI.class),
  }
import org.junit.runner.RunWith;
  @Test
    assertTrue(authorization[0], authorization[0].length() > 300);
        new GoogleAuthLibraryCallCredentials(credentials);
}
  @Captor
    assertEquals(3, headerList.size());
import org.mockito.junit.MockitoRule;
    String token =
  public void jwtAccessCredentialsInRequestMetadata() throws Exception {
    when(credentials.getRequestMetadata(eq(expectedUri))).thenThrow(exception);
    // Allow tests to pass with both the old and new versions for a while to avoid an atomic upgrade
    verify(credentials).getRequestMetadata(eq(expectedUri));
import com.google.common.collect.ListMultimap;

  private MethodDescriptor<Void, Void> method = MethodDescriptor.<Void, Void>newBuilder()

import java.util.Date;
    }
    assertEquals(exception, status.getCause());
      @Override
        .of("X-Goog-User-Project", Metadata.ASCII_STRING_MARSHALLER);
        new GoogleAuthLibraryCallCredentials(credentials);
    callCredentials.applyRequestMetadata(
    final Credentials credentials = GoogleCredentials.create(token);
import org.mockito.Captor;
    verify(applier).fail(statusCaptor.capture());
    }
import org.junit.Before;
  private int runPendingRunnables() {

      privateKey = CertificateUtils.getPrivateKey(server1Key);
    ListMultimap<String, String> values = LinkedListMultimap.create();
import org.mockito.stubbing.Answer;
import org.mockito.Mock;
import io.grpc.util.CertificateUtils;
    assertArrayEquals(new String[]{"token1"}, Iterables.toArray(authorization, String.class));
        RequestMetadataCallback callback = (RequestMetadataCallback) invocation.getArguments()[2];
    // everywhere google-auth-library-java is used.
 * Tests for {@link GoogleAuthLibraryCallCredentials}.
    }
import io.grpc.CallCredentials;
import org.mockito.junit.MockitoJUnit;
        URI uri = (URI) invocation.getArguments()[0];

    values.put("Extra-Authorization-bin", "dG9rZW4z");  // bytes "token3" in base64
    public Attributes getTransportAttrs() {
  @Test
/**
        Iterables.toArray(authorization, String.class));
import static org.junit.Assert.assertNull;
        new RequestInfoImpl(SecurityLevel.PRIVACY_AND_INTEGRITY), executor, applier);
  @Test
      return 0;
        new GoogleAuthLibraryCallCredentials(credentials);
        any(RequestMetadataCallback.class));
  private ArgumentCaptor<Status> statusCaptor;
import com.google.common.io.BaseEncoding;
  @Test
  }
      return retryable;
import org.junit.Rule;

  @Test
    ListMultimap<String, String> values = LinkedListMultimap.create();
  @Rule
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    final AccessToken token = new AccessToken("allyourbase", new Date(Long.MAX_VALUE));

    assertEquals(Status.Code.UNAUTHENTICATED, status.getCode());
  @Before
import org.mockito.invocation.InvocationOnMock;
  private ArgumentCaptor<Metadata> headersCaptor;
        try {
 *
    }
    callCredentials.applyRequestMetadata(new RequestInfoImpl(), executor, applier);
    assertArrayEquals(new String[]{"token1"},

        new RequestInfoImpl(SecurityLevel.NONE), executor, applier);
    }
    assertEquals(0, pendingRunnables.size());
    }
import com.google.auth.Credentials;
      pendingRunnables.add(r);
import java.util.Map;
import io.grpc.Metadata;

import io.grpc.testing.TestMethodDescriptors;
 * Unless required by applicable law or agreed to in writing, software
      }
    GoogleAuthLibraryCallCredentials callCredentials =
    assertEquals(1, runPendingRunnables());
    verify(applier).apply(headersCaptor.capture());
        new GoogleAuthLibraryCallCredentials(credentials);
  public final MockitoRule mocks = MockitoJUnit.rule();

      this(AUTHORITY, SECURITY_LEVEL);

    GoogleAuthLibraryCallCredentials callCredentials =
import static org.mockito.ArgumentMatchers.any;
  public void copyCredentialsToHeaders() throws Exception {
        new GoogleAuthLibraryCallCredentials(credentials);
    Iterable<byte[]> extraAuthorization = headers.getAll(EXTRA_AUTHORIZATION);
import com.google.auth.oauth2.AccessToken;

      .setFullMethodName("a.service/method")
    callCredentials.applyRequestMetadata(
    assertEquals(1, authorization.length);
      return securityLevel;
    values.put("Extra-Authorization-bin", "dG9rZW4z1");  // invalid base64
  private final class RequestInfoImpl extends CallCredentials.RequestInfo {
 * You may obtain a copy of the License at
    }
  public void credentialsFailsWithRuntimeException() throws Exception {

        Iterables.toArray(authorization, String.class));
        new RequestInfoImpl("example.com:443"), executor, applier);
@RunWith(JUnit4.class)
            .setPrivateKey(privateKey)
    ListMultimap<String, String> values = LinkedListMultimap.create();
  private ArrayList<Runnable> pendingRunnables = new ArrayList<>();
public class GoogleAuthLibraryCallCredentialsTest {
    PrivateKey privateKey;
  @Test
import com.google.common.collect.Multimaps;
 *
    Metadata headers = headersCaptor.getValue();
    when(credentials.getRequestMetadata(eq(expectedUri))).thenReturn(Multimaps.asMap(values));
  public void googleCredential_privacyAndIntegrityAllowed() {

      .setType(MethodDescriptor.MethodType.UNKNOWN)
 * See the License for the specific language governing permissions and
  @Test
  }
  @Test
          // Default to calling the blocking method, since it is easier to mock
    ListMultimap<String, String> values = LinkedListMultimap.create();
        new GoogleAuthLibraryCallCredentials(credentials);
  public void oauthClassesNotInClassPath() throws Exception {
  @Test
  public void invalidBase64() throws Exception {
    HttpTransportFactory factory = Mockito.mock(HttpTransportFactory.class);
/*
  }

  private static class RetryableException extends IOException implements Retryable {
  public void credentialsFailsWithUnretryableRetryableException() throws Exception {

    RequestInfoImpl() {
    @Override public void execute(Runnable r) {

      this(AUTHORITY, securityLevel);
    GoogleAuthLibraryCallCredentials callCredentials =

    @Override public boolean isRetryable() {
    PrivateKey privateKey;
    Metadata headers = headersCaptor.getValue();
import io.grpc.Attributes;
    assertEquals(2, Iterables.size(extraAuthorization));
 * limitations under the License.
    try (InputStream server1Key = TlsTesting.loadCert("server1.key")) {
    assertEquals(exception, status.getCause());
 * Copyright 2016 The gRPC Authors

    assertEquals(Status.Code.UNAVAILABLE, status.getCode());
    assertEquals(Status.Code.UNAUTHENTICATED, status.getCode());
  public void googleCredential_integrityDenied() {
  public void oauth2Credential() {
    verify(credentials).getRequestMetadata(eq(expectedUri));

