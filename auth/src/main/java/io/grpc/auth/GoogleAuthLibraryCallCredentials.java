  }
      // token.
    } else {
      log.log(Level.FINE, "Failed to load GoogleCredentials", ex);
      return creds;
      public void onSuccess(Map<String, List<String>> metadata) {
          return creds;
    public JwtHelper(Class<?> rawServiceAccountClass, ClassLoader loader)
        Method getter = serviceAccountClass.getMethod("getQuotaProjectId");
      build = builderClass.getMethod("build");
import io.grpc.SecurityLevel;
    }
     * </ul>
          pair.apply(creds, builder);

  public GoogleAuthLibraryCallCredentials(Credentials creds) {
      return new JwtHelper(rawServiceAccountClass, loader);
final class GoogleAuthLibraryCallCredentials extends io.grpc.CallCredentials
    try {
    }
      for (String key : metadata.keySet()) {
  private static URI removePort(URI uri) throws StatusException {
    if (uri.getPort() == defaultPort) {
    try {
      // channels. This catches all return values from GoogleCredentials.getApplicationDefault().
    if (requirePrivacy && security != SecurityLevel.PRIVACY_AND_INTEGRITY) {
    } catch (ClassNotFoundException ex) {
     * <ul>
      RequestInfo info, Executor appExecutor, final MetadataApplier applier) {
      public void onFailure(Throwable e) {
import java.util.List;
            }
    // Credentials is expected to manage caching internally if the metadata is fetched over
        } else {
import java.util.logging.Logger;
     *   <li> Something unexpected happens </li>
   * for a service to know that the JWT was intended for it. The URI will commonly be verified with
    try {
  }
import com.google.common.io.BaseEncoding;
  @Nullable
        return (Credentials) build.invoke(builder);
    }
    return headers;
    this(creds, jwtHelper);
      return;
            headers.put(headerKey, BaseEncoding.base64().decode(value));
      if (!serviceAccountClass.isInstance(creds)) {
        } catch (Throwable t) {
 */
     * @param creds the Credentials to convert
import java.net.URI;
      Class<? extends Credentials> jwtClass = Class.forName(
     * @return either the original Credentials or a fully formed ServiceAccountJwtAccessCredentials.
        Method getter = serviceAccountClass.getMethod("getPrivateKeyId");

            caughtException);
        Method setter = builderClass.getMethod("setPrivateKeyId", getter.getReturnType());
 * limitations under the License.
      {

   * @return Whether a specific executor is needed or if any executor can be used
          .asSubclass(Credentials.class);
    creds.getRequestMetadata(uri, appExecutor, new RequestMetadataCallback() {
  @Override
  }
        // Call builder.build()
 * See the License for the specific language governing permissions and
  @Nullable
      return Class.forName("com.google.auth.appengine.AppEngineCredentials");
          applier.fail(Status.UNAUTHENTICATED
    if (GOOGLE_CREDENTIALS_CLASS != null) {
   * Generate a JWT-specific service URI. The URI is simply an identifier with enough information
import java.lang.reflect.Method;
  private static final Class<?> APP_ENGINE_CREDENTIALS_CLASS

          }
import io.grpc.InternalMayRequireSpecificExecutor;
  @VisibleForTesting
        if (scopes.size() != 0) {
    return uri;
    }

        Object builder = newJwtBuilder.invoke(null);
      }
    public Credentials tryServiceAccountToJwt(Credentials creds) {
  @Override
        methodPairs.add(new MethodPair(getter, setter));
            "Failed converting service account credential to JWT. This is unexpected",
    }
  private static URI serviceUri(String authority, MethodDescriptor<?, ?> method)
            Level.WARNING,
        caughtException = ex;

          }
  }
    } catch (NoSuchMethodException ex) {
        throws ClassNotFoundException, NoSuchMethodException {
        try {
  private static Metadata toHeaders(@Nullable Map<String, List<String>> metadata) {
  private final boolean requirePrivacy;
        if (e instanceof Retryable && ((Retryable) e).isRetryable()) {
  private final boolean requiresSpecificExecutor;
  private static Class<? extends Credentials> loadGoogleCredentialsClass() {

      caughtException = ex;
  @Nullable
          "com.google.auth.oauth2.ServiceAccountJwtAccessCredentials", false, loader)
      }
        Method getter = serviceAccountClass.getMethod("getClientId");
      serviceAccountClass = rawServiceAccountClass.asSubclass(Credentials.class);
  }
      // this reference. Unfortunately this will initialize the class.
  }
    }
  }
      = Logger.getLogger(GoogleAuthLibraryCallCredentials.class.getName());
   * This method is to support the hack for AppEngineCredentials which need to run on a
    }
import io.grpc.Metadata;
      log.log(Level.FINE, "AppEngineCredentials not available in classloader", ex);
      uri = new URI(scheme, authority, path, null, null);
      applier.fail(Status.UNAUTHENTICATED
    URI uri;
    Exception caughtException;
   */
        }
    if (jwtHelper != null) {
    } catch (URISyntaxException e) {
              .withDescription("Failed computing credential metadata")
            if (lastMetadata == null || lastMetadata != metadata) {

  static JwtHelper createJwtHelperOrNull(ClassLoader loader) {
    private final Method builderSetter;
      }
        caughtException = ex;
    } catch (ClassNotFoundException ex) {
          synchronized (GoogleAuthLibraryCallCredentials.this) {
              .withCause(e));
        methodPairs.add(new MethodPair(getter, setter));

          .withCause(e).asException();
          applier.fail(Status.UNAUTHENTICATED
            headers.put(headerKey, value);
        throws InvocationTargetException, IllegalAccessException {
      applier.fail(e.getStatus());
    }
      uri = serviceUri(authority, info.getMethodDescriptor());
    return rawGoogleCredentialsClass.asSubclass(Credentials.class);
        return creds;
import static com.google.common.base.Preconditions.checkNotNull;
    final String scheme = "https";
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  @VisibleForTesting
    private MethodPair(Method getter, Method builderSetter) {
    private void apply(Credentials credentials, Object builder)
    private final List<MethodPair> methodPairs;
import java.util.Map;
    private final Method getScopes;
        creds = serviceAccountClass.cast(creds);
    final URI uri;
    if (metadata != null) {
    }
              + "Observed security level: " + security));

 * distributed under the License is distributed on an "AS IS" BASIS,
     * This method tries to convert a {@link Credentials} object to a
}
    // The default port must not be present. Alternative ports should be present.
            headers = lastHeaders;

    boolean requirePrivacy = false;
      throw Status.UNAUTHENTICATED.withDescription("Unable to construct service URI for auth")
    }
        Method setter = builderClass.getMethod("setClientId", getter.getReturnType());
    }
     *   <li> The ServiceAccountCredentials has scopes</li>
    String path = "/" + method.getServiceName();
        if (key.endsWith("-bin")) {
  final Credentials creds;
      return null;
          Metadata.Key<byte[]> headerKey = Metadata.Key.of(key, Metadata.BINARY_BYTE_MARSHALLER);
      // Specify loader so it can be overridden in tests
  /**
import io.grpc.StatusException;
      this.builderSetter = builderSetter;
      rawGoogleCredentialsClass = Class.forName("com.google.auth.oauth2.GoogleCredentials");
      Class<?> builderClass = newJwtBuilder.getReturnType();
  }
    });
      getScopes = serviceAccountClass.getMethod("getScopes");
    } catch (ClassNotFoundException ex) {
        applier.apply(headers);
  GoogleAuthLibraryCallCredentials(Credentials creds, JwtHelper jwtHelper) {
          // Leave as-is, since the scopes may limit access within the service.
      // All GoogleCredentials instances are bearer tokens and should only be used on private
    }

          uri.getPath(), uri.getQuery(), uri.getFragment());
    final int defaultPort = 443;
          return;
        Metadata headers;
import java.util.logging.Level;
 */
        }
          for (String value : metadata.get(key)) {
      log.log(Level.WARNING, "Failed to create JWT helper. This is unexpected", caughtException);
    if (caughtException != null) {
import com.google.auth.Credentials;
      requiresSpecificExecutor = false;
        }
  public boolean isSpecificExecutorRequired() {
      if (caughtException != null) {
        for (MethodPair pair : this.methodPairs) {

    }
  }
/*
      return new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), -1 /* port */,
      this.getter = getter;
 *
    }
  private static class MethodPair {
  @VisibleForTesting
      // Failure is a bug in this class, but we still choose to gracefully recover
 * Wraps {@link Credentials} as a {@link io.grpc.CallCredentials}.

      = loadGoogleCredentialsClass();
  private static final Class<? extends Credentials> GOOGLE_CREDENTIALS_CLASS
      try {
      = loadAppEngineCredentials();
  private static final JwtHelper jwtHelper
    }
    private final Method getter;
    try {

      }
    String authority = checkNotNull(info.getAuthority(), "authority");
              .withCause(e));
import java.util.ArrayList;
      }
import java.net.URISyntaxException;
    this.creds = creds;
    try {

    try {
      } catch (IllegalAccessException ex) {
  }
    // the network.
      methodPairs = new ArrayList<>();
import com.google.auth.Retryable;
import io.grpc.MethodDescriptor;
    this.requirePrivacy = requirePrivacy;
  public void applyRequestMetadata(
      = createJwtHelperOrNull(GoogleAuthLibraryCallCredentials.class.getClassLoader());
        // Failure is a bug in this class, but we still choose to gracefully recover

      requiresSpecificExecutor = APP_ENGINE_CREDENTIALS_CLASS.isInstance(creds);
        }
          for (String value : metadata.get(key)) {
        }
      }

import com.google.common.annotations.VisibleForTesting;
        methodPairs.add(new MethodPair(getter, setter));
   */

        methodPairs.add(new MethodPair(getter, setter));
  @VisibleForTesting
          = Class.forName("com.google.auth.oauth2.ServiceAccountCredentials", false, loader);
 *
      builderSetter.invoke(builder, getter.invoke(credentials));
        Method setter = builderClass.getMethod("setQuotaProjectId", getter.getReturnType());

    SecurityLevel security = info.getSecurityLevel();
   * specific thread.
      {
import java.util.Collection;
package io.grpc.auth;
    if (APP_ENGINE_CREDENTIALS_CLASS == null) {
        // Some implementations may pass null metadata.
        Method getter = serviceAccountClass.getMethod("getClientEmail");
      throw Status.UNAUTHENTICATED.withDescription(
 * Copyright 2016 The gRPC Authors
        Method setter = builderClass.getMethod("setPrivateKey", getter.getReturnType());
      }
    return requiresSpecificExecutor;
          applier.fail(Status.UNAVAILABLE
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }
  /**
    Class<?> rawGoogleCredentialsClass;
           "Unable to construct service URI after removing port").withCause(e).asException();
      newJwtBuilder = jwtClass.getDeclaredMethod("newBuilder");
  private static Class<?> loadAppEngineCredentials() {
              lastMetadata = metadata;
              .withDescription("Failed to convert credential metadata")
    /**

      }
    try {
  private static final Logger log
      return null;
      throws StatusException {
      // Can't use a loader as it disables ProGuard's reference detection and would fail to rename
    private final Class<? extends Credentials> serviceAccountClass;
 *

              .withCause(t));
   * a simple string equality check.
      @Override
  }
import io.grpc.Status;
     */
  private Metadata lastHeaders;
        // Re-use the headers if getRequestMetadata() returns the same map. It may return a
/**
      return null;

        Method getter = serviceAccountClass.getMethod("getPrivateKey");
        Collection<?> scopes = (Collection<?>) getScopes.invoke(creds);
      }
        } else {
    // Always use HTTPS, by definition.
    }
      {
import java.util.concurrent.Executor;

 * you may not use this file except in compliance with the License.

    Metadata headers = new Metadata();
import javax.annotation.Nullable;
    }
     * ServiceAccountJwtAccessCredentials.  The original credentials will be returned if:
        // different map based on the provided URI, i.e., for JWT. However, today it does not
    implements InternalMayRequireSpecificExecutor {
      requirePrivacy = GOOGLE_CREDENTIALS_CLASS.isInstance(creds);
      rawServiceAccountClass
      caughtException = ex;


    private final Method newJwtBuilder;
              .withDescription("Credentials failed to obtain metadata")
      {
          // Let the call be retried with UNAVAILABLE.
  static class JwtHelper {
    } catch (URISyntaxException e) {
      @Override
      // This should be checked before upgrading the Service Account to JWT, as JWT is also a bearer
      uri = removePort(uri);
      Exception caughtException;
    // Cache the value so we only need to try to load the class once
        // cache JWT and so we won't bother tring to save its return value based on the URI.


 *     http://www.apache.org/licenses/LICENSE-2.0
        Method setter = builderClass.getMethod("setClientEmail", getter.getReturnType());
    checkNotNull(creds, "creds");
import java.lang.reflect.InvocationTargetException;
      } catch (InvocationTargetException ex) {
      return;
          }
        // Create the JWT Credentials Builder
     *   <li> The Credentials is not a ServiceAccountCredentials</li>
 * You may obtain a copy of the License at
import com.google.auth.RequestMetadataCallback;
          .withDescription("Credentials require channel with PRIVACY_AND_INTEGRITY security level. "
        log.log(
    private final Method build;
      creds = jwtHelper.tryServiceAccountToJwt(creds);
    return null;

  }
    } catch (ClassNotFoundException ex) {
      }

      {
          Metadata.Key<String> headerKey = Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER);
    Class<?> rawServiceAccountClass;

              lastHeaders = toHeaders(metadata);
        // Get things from the credentials, and set them on the builder.
 * Unless required by applicable law or agreed to in writing, software
        methodPairs.add(new MethodPair(getter, setter));
  private Map<String, List<String>> lastMetadata;
    } catch (StatusException e) {
