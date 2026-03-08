 *
import com.google.common.collect.ImmutableList;
  }
import static org.mockito.Mockito.verifyNoMoreInteractions;
    shadowOf(getMainLooper()).idle();
import static org.junit.Assert.assertThrows;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    shadowPackageManager.removeService(ANOTHER_COMPONENT_NAME);
  @Test
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
  public void testServiceAppearsUponBootComplete_pushesUpdatedAndroidComponentAddresses()
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
  public void testResolutionWithMultipleServicesAvailable_returnsAndroidComponentAddresses()
    Intent intent = newIntent();
    NameResolver nameResolver = newNameResolver(newIntent());

    if (intent.getAction() != null) {
    shadowPackageManager.addIntentFilterForService(ANOTHER_COMPONENT_NAME, serviceIntentFilter);
    syncContext.execute(() -> nameResolver.start(mockListener));
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
import org.mockito.Mock;
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
      if (data.getSchemeSpecificPart() != null) {
  @Config(sdk = 29)
    shadowOf(getMainLooper()).idle();
    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
  @Test
      }
  }
    appContext.sendBroadcast(unlockedBroadcast);
        .setDefaultPort(-1)
import io.grpc.NameResolver.ServiceConfigParser;
      throws Exception {
  private final Application appContext = ApplicationProvider.getApplicationContext();
    Intent intent = newIntent();
  }

        .isEqualTo(Status.UNIMPLEMENTED.getCode());
    shadowOf(getMainLooper()).idle();
import androidx.core.content.ContextCompat;
  }
import android.content.IntentFilter;

    shadowPackageManager.addServiceIfNotPresent(ANOTHER_COMPONENT_NAME);
    Set<String> categories = intent.getCategories();
    verify(mockListener, never()).onError(any());
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
        .setArg(ApiConstants.SOURCE_ANDROID_CONTEXT, appContext)
    shadowPackageManager.addIntentFilterForService(ANOTHER_COMPONENT_NAME, serviceIntentFilter);

    final ArrayList<Throwable> uncaught = new ArrayList<>();
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
  }

    IntentFilter serviceIntentFilter = newFilterMatching(intent);
 * limitations under the License.

        .isEqualTo(Status.UNIMPLEMENTED.getCode());
    intent.setAction("test.action");
        .containsExactly(
    }
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
  private static ImmutableList<AndroidComponentAddress> toAddressList(Intent... bindIntents) {
import androidx.test.core.app.ApplicationProvider;
    Intent intent = newIntent();

  public void testRefresh_collapsesMultipleRequestsIntoOneLookup() throws Exception {
      new ComponentName("org.blah", "AnotherComponent");
    syncContext.execute(() -> nameResolver.start(mockListener));
    shadowOf(getMainLooper()).idle();
    StatusOr<List<EquivalentAddressGroup>> eags = result.getAddressesOrError();

        .setOffloadExecutor(ContextCompat.getMainExecutor(appContext))
    shadowOf(getMainLooper()).idle();
    shadowOf(getMainLooper()).idle();
        .map(EquivalentAddressGroup::getAddresses)
import org.mockito.junit.MockitoTestRule;


        .containsExactly(toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)));
    return new IntentNameResolver(targetIntent, args);
    syncContext.execute(nameResolver::shutdown);
        .containsExactly(
    syncContext.execute(() -> nameResolver.start(mockListener));
  public void testExplicitResolutionByComponent_returnsRestrictedResults() throws Exception {
  public void testResolution_setsPreAuthEagAttribute() throws Exception {
    NameResolver nameResolver =
  // Extracts just the addresses from 'result's EquivalentAddressGroups.
  }
/*
    broadcastPackageChange(ACTION_PACKAGE_REPLACED, ANOTHER_COMPONENT_NAME.getPackageName());
            toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
import static android.os.Process.myUserHandle;
        filter.addCategory(category);
  @Test
        .containsExactly(
  private NameResolver newNameResolver(Intent targetIntent) {
  static final class RetainingUncaughtExceptionHandler implements UncaughtExceptionHandler {

    verify(mockListener).onResult2(resultCaptor.capture());
    return filter;
  @Test
    shadowOf(getMainLooper()).idle();

            getEagsOrThrow(resultCaptor.getValue()).stream()
  private NameResolver newNameResolver(Intent targetIntent, NameResolver.Args args) {
      uncaught.add(e);
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
    syncContext.execute(nameResolver::refresh); // Also ignored.
  }
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
      if (data.getScheme() != null) {
  @Config(sdk = 29)
    verify(mockListener, never()).onError(any());
    NameResolver resolver = newNameResolver(newIntent());
      throws Exception {
  }
    syncContext.execute(() -> nameResolver.start(mockListener));
  }
import org.junit.runner.RunWith;
    // Suppose this directBootAware=true Service appears in PackageManager before a user unlock.
        .setSynchronizationContext(syncContext)
    NameResolver.Args args =
    syncContext.execute(nameResolver::shutdown);
    syncContext.execute(() -> nameResolver.start(mockListener));
import static android.content.Intent.ACTION_PACKAGE_REPLACED;
    class SomeRuntimeException extends RuntimeException {}
 * Copyright 2025 The gRPC Authors
import org.robolectric.annotation.Config;
  /** Returns a new test-specific {@link NameResolver.Args} instance. */
    Uri data = intent.getData();
    ServiceInfo someServiceInfo = shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
    syncContext.execute(() -> nameResolver.start(mockListener));
  private void broadcastPackageChange(String action, String pkgName) {
import io.grpc.binder.ApiConstants;

    verify(mockListener).onResult2(resultCaptor.capture());
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
  private final SynchronizationContext syncContext = newSynchronizationContext();
   * <p>Exceptions will cause the test to fail with {@link AssertionError}.
                    .setBindIntent(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME))
            intent,
            toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
  @Test
    shadowOf(getMainLooper()).idle();
    shadowOf(getMainLooper()).idle();
    shadowOf(getMainLooper()).idle();
      builder.add(AndroidComponentAddress.forBindIntent(bindIntent));

        .setServiceConfigParser(mock(ServiceConfigParser.class));
            intent, newNameResolverArgs().setSynchronizationContext(syncContext).build());
import android.os.UserManager;
    NameResolver nameResolver =
    NameResolver nameResolver = newNameResolver(intent);
import android.os.UserHandle;
      for (String category : categories) {
    shadowOf(getMainLooper()).idle();
  private static Intent newIntent() {
 * Unless required by applicable law or agreed to in writing, software
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
        .containsExactly(toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)));
    shadowOf(getMainLooper()).idle();
        .collect(toImmutableList());
    shadowOf(getMainLooper()).idle();
  }
            toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
      }
  @Test
        shadowPackageManager.addServiceIfNotPresent(ANOTHER_COMPONENT_NAME);
import org.mockito.junit.MockitoJUnit;
    shadowPackageManager.addIntentFilterForService(ANOTHER_COMPONENT_NAME, serviceIntentFilter);
    shadowOf(appContext.getSystemService(UserManager.class)).setUserUnlocked(true);

    return new SynchronizationContext(

                    .build()));
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
import io.grpc.Status;
 * You may obtain a copy of the License at
    anotherServiceInfo.directBootAware = false;
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
    syncContext.execute(nameResolver::refresh);

    shadowPackageManager.addServiceIfNotPresent(ANOTHER_COMPONENT_NAME);

import static com.google.common.truth.Truth.assertThat;
import org.robolectric.shadows.ShadowPackageManager;
    unlockedBroadcast.putExtra(Intent.EXTRA_USER, userHandle);
    assertThat(shadowOf(appContext).getRegisteredReceivers()).isEmpty();
    Intent intent = newIntent();
        .containsExactly(toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
      }
    }
import org.junit.Rule;
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
import static org.robolectric.Shadows.shadowOf;
  @Test
    if (categories != null) {
 *

    syncContext.execute(() -> nameResolver.start(mockListener));
import io.grpc.SynchronizationContext;
import java.util.List;
  private static ImmutableList<List<SocketAddress>> getAddressesOrThrow(ResolutionResult result) {
    intent.setData(Uri.parse("grpc:ServiceName"));
        (thread, exception) -> {

import java.lang.Thread.UncaughtExceptionHandler;
    verify(mockListener).onResult2(resultCaptor.capture());


    NameResolver nameResolver = newNameResolver(intent);
    shadowOf(getMainLooper()).idle();

    shadowOf(getMainLooper()).idle();
import static android.os.Looper.getMainLooper;
    shadowOf(getMainLooper()).idle();
    Intent intent = newIntent();
  private final NameResolver.Args args = newNameResolverArgs().build();
    // TODO(b/331618070): Robolectric doesn't yet support ServiceInfo.directBootAware filtering.

    verify(mockListener, times(2)).onResult2(resultCaptor.capture());


    syncContext.execute(nameResolver::refresh); // Should queue a lookup to run when 1st finishes.
    verify(mockListener).onResult2(resultCaptor.capture());
    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
        filter.addDataSchemeSpecificPart(data.getSchemeSpecificPart(), 0);
import java.util.ArrayList;
    shadowPackageManager.addIntentFilterForService(ANOTHER_COMPONENT_NAME, serviceIntentFilter);
    verify(mockListener, never()).onError(any());
        newNameResolver(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME));
    shadowPackageManager.addServiceIfNotPresent(ANOTHER_COMPONENT_NAME);
      new ComponentName("com.foo.bar", "SomeComponent");
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
  }
    assertThat(exceptionHandler.uncaught.get(0)).isInstanceOf(SomeRuntimeException.class);
    assertThat(
    ServiceInfo anotherServiceInfo =
    Intent intent = newIntent();
    verify(mockListener).onResult2(resultCaptor.capture());




    syncContext.execute(() -> nameResolver.start(mockListener));
import static org.mockito.Mockito.mock;

public final class IntentNameResolverTest {
  }
    Intent intent = new Intent();
          throw new AssertionError(exception);
            toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
  private static List<EquivalentAddressGroup> getEagsOrThrow(ResolutionResult result) {
  @Test

  private static final ComponentName ANOTHER_COMPONENT_NAME =

  @Captor public ArgumentCaptor<ResolutionResult> resultCaptor;
    verify(mockListener).onResult2(any());
    verify(mockListener).onResult2(resultCaptor.capture());

    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
  }

    NameResolver nameResolver = newNameResolver(intent);

  private static IntentFilter newFilterMatching(Intent intent) {
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);

 * distributed under the License is distributed on an "AS IS" BASIS,
    syncContext.execute(nameResolver::shutdown);
    NameResolver nameResolver =

            toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)),
    assertThat(resolver).isNotNull();
  @Test

  public void testExplicitResolutionByPackage_returnsRestrictedResults() throws Exception {
    shadowOf(getMainLooper()).idle();
                    .setTargetUser(myUserHandle())
        });
import io.grpc.EquivalentAddressGroup;
    verify(mockListener).onResult2(resultCaptor.capture());
    doThrow(SomeRuntimeException.class).when(mockListener).onResult2(any());
    shadowOf(getMainLooper()).idle();
    return NameResolver.Args.newBuilder()

    }
    broadcastPackageChange(ACTION_PACKAGE_ADDED, SOME_COMPONENT_NAME.getPackageName());
  }
 */
    verify(mockListener, never()).onError(any());


    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
    ImmutableList.Builder<AndroidComponentAddress> builder = ImmutableList.builder();
  public void testTargetAndroidUser_pushesUpdatedAddresses() throws Exception {
  @Test

    shadowPackageManager.addServiceIfNotPresent(ANOTHER_COMPONENT_NAME);
    verify(mockListener, never()).onError(any());
    assertThat(shadowOf(appContext).getRegisteredReceivers()).isEmpty();
  private void broadcastUserUnlocked(UserHandle userHandle) {
  }
@RunWith(RobolectricTestRunner.class)
            ImmutableList.of(
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (data != null) {

    assertThat(resultCaptor.getValue().getAddressesOrError().getStatus().getCode())
    @SuppressWarnings("serial")

    assertThat(iae.getMessage()).contains("TARGET_ANDROID_USER");
import io.grpc.StatusOr;
    }
    syncContext.execute(nameResolver::refresh); // Should be ignored since a lookup is already Q'd.
    shadowOf(getMainLooper()).idle();
            toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
    Intent intent = newIntent();

            newNameResolverArgs().setArg(ApiConstants.TARGET_ANDROID_USER, myUserHandle()).build());


    assertThat(shadowOf(appContext).getRegisteredReceivers()).isEmpty();
    syncContext.execute(nameResolver::shutdown);
    for (Intent bindIntent : bindIntents) {
    syncContext.execute(() -> nameResolver.start(mockListener)); // Should kick off the 1st lookup.
import android.content.ComponentName;
  }
    assertThat(resolver.getServiceAuthority()).isEqualTo("localhost");
    Intent intent = newIntent();
        newNameResolver(
                .get(ApiConstants.PRE_AUTH_SERVER_OVERRIDE))
  private static SynchronizationContext newSynchronizationContext() {
  /**
    // Simulate support by waiting for a user unlock to add this !directBootAware Service.
    shadowPackageManager.addIntentFilterForService(ANOTHER_COMPONENT_NAME, serviceIntentFilter);
  }
    assertThat(resultCaptor.getValue().getAddressesOrError().getStatus().getCode())

  }
import static com.google.common.collect.ImmutableList.toImmutableList;
  public void testServiceRemoved_pushesUpdatedAndroidComponentAddresses() throws Exception {
        .setProxyDetector((target) -> null) // No proxies here.
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
    return newNameResolver(targetIntent, args);
    public void uncaughtException(@NonNull Thread t, @NonNull Throwable e) {

    NameResolver nameResolver = newNameResolver(intent);

    broadcastUserUnlocked(myUserHandle());
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
    verify(mockListener).onResult2(resultCaptor.capture());
    shadowOf(appContext.getSystemService(UserManager.class)).setUserUnlocked(false);
  private NameResolver.Args.Builder newNameResolverArgs() {
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
import android.app.Application;
    shadowOf(getMainLooper()).idle();
    verify(mockListener, never()).onError(any());
            toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)),
    syncContext.execute(nameResolver::shutdown);

 * you may not use this file except in compliance with the License.
    Intent broadcast = new Intent();
        newNameResolverArgs().setArg(ApiConstants.TARGET_ANDROID_USER, myUserHandle()).build();
  @Mock public NameResolver.Listener2 mockListener;
  private static final ComponentName SOME_COMPONENT_NAME =
    shadowOf(getMainLooper()).idle();
    syncContext.execute(() -> nameResolver.start(mockListener));
            toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)),
  public void testResolutionOnResultThrows_onErrorNotCalled() throws Exception {

 * See the License for the specific language governing permissions and
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))

        .containsExactly(toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)));
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
   */
    Intent unlockedBroadcast = new Intent(Intent.ACTION_USER_UNLOCKED);
import static org.mockito.Mockito.never;
    broadcast.setData(Uri.parse("package:" + pkgName));
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
  @Rule public MockitoTestRule mockitoTestRule = MockitoJUnit.testRule(this);
   *
      throw eags.getStatus().asRuntimeException();
                .collect(toImmutableList())
  }


import org.junit.Test;
  public void testTargetAndroidUser_notSupported_throwsWithHelpfulMessage() throws Exception {

        assertThrows(IllegalArgumentException.class, () -> newNameResolver(newIntent(), args));
import static org.mockito.Mockito.times;
    }
    return getEagsOrThrow(result).stream()
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
            toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)),
        newNameResolver(intent.cloneFilter().setPackage(ANOTHER_COMPONENT_NAME.getPackageName()));
import java.util.Set;
    }
import io.grpc.binder.AndroidComponentAddress;
    IllegalArgumentException iae =
        .containsExactly(toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)));
    if (!eags.hasValue()) {
    shadowOf(getMainLooper()).idle();



    verify(mockListener, never()).onError(any());
    verify(mockListener, never()).onError(any());

  @Test
}
    NameResolver nameResolver = newNameResolver(intent);
      shadowOf(appContext.getPackageManager());
    someServiceInfo.directBootAware = true;
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, newFilterMatching(intent));
  @Config(sdk = 30)
  @Test
import static org.mockito.Mockito.doThrow;
      filter.addAction(intent.getAction());

        .containsExactly(
  @Test
    RetainingUncaughtExceptionHandler exceptionHandler = new RetainingUncaughtExceptionHandler();
    verify(mockListener, never()).onError(any());
        newNameResolver(

import org.mockito.ArgumentCaptor;
  public void testResolverForIntentScheme_returnsResolverWithLocalHostAuthority() throws Exception {
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
    appContext.sendBroadcast(broadcast);
  }

    SynchronizationContext syncContext = new SynchronizationContext(exceptionHandler);
  }

    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
    syncContext.execute(nameResolver::shutdown);
        .containsExactly(
import io.grpc.NameResolver;
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
  }
import static android.content.Intent.ACTION_PACKAGE_ADDED;
                .get(0)
            toAddressList(intent.cloneFilter().setComponent(SOME_COMPONENT_NAME)),
    shadowPackageManager.addServiceIfNotPresent(SOME_COMPONENT_NAME);
 *     http://www.apache.org/licenses/LICENSE-2.0
    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
    verify(mockListener).onResult2(resultCaptor.capture());
    shadowPackageManager.addIntentFilterForService(ANOTHER_COMPONENT_NAME, serviceIntentFilter);
  public void testResolutionWithoutServicesAvailable_returnsUnimplemented() throws Exception {
import androidx.annotation.NonNull;
    return eags.getValue();
    verify(mockListener, never()).onError(any());
    broadcast.setAction(action);
    IntentFilter filter = new IntentFilter();

    shadowPackageManager.addIntentFilterForService(SOME_COMPONENT_NAME, serviceIntentFilter);
    NameResolver nameResolver =
package io.grpc.binder.internal;
        .isTrue();
    Intent intent = newIntent();
import android.content.pm.ServiceInfo;

        .containsExactly(toAddressList(intent.cloneFilter().setComponent(ANOTHER_COMPONENT_NAME)));
   * Returns a test {@link SynchronizationContext}.

    verifyNoMoreInteractions(mockListener);
import android.net.Uri;
  }
 *


        .containsExactly(

    syncContext.execute(nameResolver::shutdown);
  }
    syncContext.execute(() -> nameResolver.start(mockListener));
        filter.addDataScheme(data.getScheme());
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))

    // Adds another valid Service
    return builder.build();
    verifyNoMoreInteractions(mockListener);
import org.robolectric.RobolectricTestRunner;

  }

    assertThat(exceptionHandler.uncaught).hasSize(1);
    NameResolver nameResolver = newNameResolver(intent);


    verify(mockListener, never()).onError(any());
  // Converts given Intents to a list of ACAs, for convenient comparison with getAddressesOrThrow().
    verify(mockListener, never()).onError(any());
import static org.mockito.Mockito.verify;
import org.mockito.Captor;
    syncContext.execute(nameResolver::shutdown);
    assertThat(iae.getMessage()).contains("SDK_INT >= R");
    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
    verifyNoMoreInteractions(mockListener);
import java.net.SocketAddress;
    syncContext.execute(nameResolver::shutdown);
import io.grpc.NameResolver.ResolutionResult;
/** A test for IntentNameResolverProvider. */
    shadowOf(getMainLooper()).idle();

    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
  private final ShadowPackageManager shadowPackageManager =
    IntentFilter serviceIntentFilter = newFilterMatching(intent);
                AndroidComponentAddress.newBuilder()



    return intent;
import android.content.Intent;
    verify(mockListener, times(2)).onResult2(resultCaptor.capture());
    shadowPackageManager.addServiceIfNotPresent(ANOTHER_COMPONENT_NAME);
    shadowOf(getMainLooper()).idle();
  public void testRefresh_returnsSameAndroidComponentAddresses() throws Exception {
    Intent intent = newIntent();
import static org.mockito.ArgumentMatchers.any;
                .map(EquivalentAddressGroup::getAttributes)
    assertThat(getAddressesOrThrow(resultCaptor.getValue()))
    @Override
