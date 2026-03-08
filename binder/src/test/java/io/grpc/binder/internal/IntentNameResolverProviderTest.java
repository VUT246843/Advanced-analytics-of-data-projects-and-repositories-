    assertThat(resultCaptor.getValue().getAddressesOrError()).isNotNull();

import io.grpc.NameResolver.ResolutionResult;
  private static SynchronizationContext newSynchronizationContext() {
import androidx.test.core.app.ApplicationProvider;
  private NameResolver.Args newNameResolverArgs() {
    syncContext.execute(() -> resolver.start(mockListener));
  }
  public void testResolutionWithBadUri_throwsIllegalArg() throws Exception {
    syncContext.execute(resolver::shutdown);

import io.grpc.NameResolver.ServiceConfigParser;
  @Test
    NameResolver resolver = provider.newNameResolver(uri, args);
 * Unless required by applicable law or agreed to in writing, software
}

 * See the License for the specific language governing permissions and
    return new SynchronizationContext(
        .setServiceConfigParser(mock(ServiceConfigParser.class))
    assertThat(resultCaptor.getValue().getAddressesOrError()).isNotNull();
    return NameResolver.Args.newBuilder()
import org.mockito.Captor;
    assertThat(provider.getDefaultScheme())
    assertThrows(
    assertThat(provider.newNameResolver(Uri.create("random://uri"), args)).isNull();
  public void testResolverForIntentScheme_returnsResolver() throws Exception {
    assertThat(resolver).isNotNull();
 * you may not use this file except in compliance with the License.
import org.mockito.Mock;
  }
        .setSynchronizationContext(syncContext)
@RunWith(RobolectricTestRunner.class)
    assertThat(resolver.getServiceAuthority()).isEqualTo("localhost");
import org.junit.Test;
/** A test for IntentNameResolverProvider. */
  public void setUp() {
  @Test
import org.mockito.ArgumentCaptor;
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final SynchronizationContext syncContext = newSynchronizationContext();
  @Captor public ArgumentCaptor<ResolutionResult> resultCaptor;
  @Test

  public void testProviderScheme_returnsIntentScheme() throws Exception {
    NameResolver resolver = provider.newNameResolver(uri, args);
        () -> provider.newNameResolver(Uri.create("intent:xxx#Intent;e.x=1;end;"), args));
        });
    verify(mockListener).onResult2(resultCaptor.capture());
        .build();
 * Copyright 2025 The gRPC Authors
import static org.junit.Assert.assertThrows;

import org.mockito.junit.MockitoTestRule;
        .setArg(ApiConstants.SOURCE_ANDROID_CONTEXT, appContext)
import io.grpc.binder.ApiConstants;
package io.grpc.binder.internal;
import static org.robolectric.Shadows.shadowOf;
import org.junit.runner.RunWith;
public final class IntentNameResolverProviderTest {
  }

    URI uri = new URI("intent://authority/path#Intent;action=action;scheme=scheme;end");
  public void testNoResolverForUnknownScheme_returnsNull() throws Exception {
import io.grpc.NameResolverProvider;
        .setOffloadExecutor(ContextCompat.getMainExecutor(appContext))
    syncContext.execute(resolver::shutdown);
import static org.mockito.Mockito.mock;
        (thread, exception) -> {
    shadowOf(getMainLooper()).idle();

import java.net.URI;
  }
import io.grpc.Uri;
  @Rule public MockitoTestRule mockitoTestRule = MockitoJUnit.testRule(this);

        .setProxyDetector((target) -> null) // No proxies here.
    shadowOf(getMainLooper()).idle();
        .isEqualTo(IntentNameResolverProvider.ANDROID_INTENT_SCHEME);
  private final Application appContext = ApplicationProvider.getApplicationContext();
 *
 *
  }
  @Test
  public void testResolverForIntentScheme_returnsResolver_javaNetUri() throws Exception {
  @Mock public NameResolver.Listener2 mockListener;
  @Test
/*
import org.junit.Rule;
  }

    shadowOf(getMainLooper()).idle();
        IllegalArgumentException.class,
 * You may obtain a copy of the License at
          throw new AssertionError(exception);
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(resolver).isNotNull();
 *     http://www.apache.org/licenses/LICENSE-2.0
import android.app.Application;
import static org.mockito.Mockito.verify;
import androidx.core.content.ContextCompat;
    assertThat(resolver.getServiceAuthority()).isEqualTo("localhost");

import static android.os.Looper.getMainLooper;

import org.junit.Before;
  }
  private NameResolverProvider provider;
import org.mockito.junit.MockitoJUnit;
    syncContext.execute(() -> resolver.start(mockListener));
    shadowOf(getMainLooper()).idle();
  @Before
  }
    Uri uri = Uri.create("intent:#Intent;action=action;end");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final NameResolver.Args args = newNameResolverArgs();
import io.grpc.NameResolver;
import static com.google.common.truth.Truth.assertThat;
 */
 *
    provider = new IntentNameResolverProvider();
        .setDefaultPort(-1)
    verify(mockListener).onResult2(resultCaptor.capture());
  /** Returns a new test-specific {@link NameResolver.Args} instance. */



import io.grpc.SynchronizationContext;
import org.robolectric.RobolectricTestRunner;
