      }
    checkDifferentInstances(
    }
    TestCertificateProvider testCertificateProvider =
    verify(mockWatcher1, never()).updateTrustedRoots(ArgumentMatchers.<X509Certificate>anyList());
    List<X509Certificate> testList1 = ImmutableList.of(cert1);
import org.junit.Before;
    }
    registerPlugin("plugin1");
  public void onePluginTwoInstances_notifyError() {
        mockWatcher1, handle1, certProviderProvider1, mockWatcher2, handle2, certProviderProvider2);
  }
    verify(mockWatcher2, times(1)).updateTrustedRoots(eq(testList));
 * Licensed under the Apache License, Version 2.0 (the "License");
    handle2.close();
    CertificateProviderStore.Handle handle = certificateProviderStore.createOrGetProvider(
import org.mockito.invocation.InvocationOnMock;
                    "cert-name1", "plugin1", "config", mockWatcher, true);
            new Answer<CertificateProvider>() {

    PrivateKey testKey = mock(PrivateKey.class);
        .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
  public void onePluginSameConfig_sameInstance() {
    registerPlugin("plugin1");
  @Test
    assertThat(handle1.certProvider).isSameInstanceAs(handle2.certProvider);
    testCertificateProvider.getWatcher().onError(Status.CANCELLED);
  @Test
import org.junit.Test;
  public void notifyCertUpdatesNotSupported_expectException() {
    assertThat(testCertificateProvider1.certProviderProvider)
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
 *
    CertificateProvider.Watcher mockWatcher = mock(CertificateProvider.Watcher.class);
        .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
    verify(mockWatcher2, times(1)).updateCertificate(eq(testKey), eq(testList));
    CertificateProviderStore.Handle handle2 = certificateProviderStore.createOrGetProvider(
import static org.mockito.Mockito.reset;
  public void onePluginDifferentConfig_differentInstance() {
    } catch (IllegalArgumentException expected) {

    assertThat(handle1).isNotSameInstanceAs(handle2);
    CertificateProviderStore.Handle handle2 = certificateProviderStore.createOrGetProvider(
        .isSameInstanceAs(certProviderProvider1);
              @Override
    handle1.close();
    assertThat(testCertificateProvider.closeCalled).isEqualTo(0);
    handle2.close();
    // updates sent to the second watcher

    handle1.close();
      CertificateProviderProvider certProviderProvider2) {
  @Test
import org.junit.runner.RunWith;
            .createOrGetProvider("cert-name1", "plugin1", "config", mockWatcher, false)) {
  }
            any(CertificateProvider.DistributorWatcher.class),
            .hasMessageThat()

    verify(mockWatcher2, times(1)).updateCertificate(eq(testKey), eq(testList));
        .isSameInstanceAs(certProviderProvider2);

                "cert-name1", "plugin2", "config", mockWatcher2, true);
                "cert-name1", "plugin1", "config2", mockWatcher2, true);
    handle2.close();
    final CertificateProviderProvider certProviderProvider =
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
    CertificateProviderStore.Handle handle2 = certificateProviderStore.createOrGetProvider(
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
  }
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
    // now add the second watcher
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
import static org.mockito.ArgumentMatchers.any;
    testCertificateProvider.getWatcher().updateTrustedRoots(testList);
    reset(mockWatcher2);
  @Test

            .isEqualTo("Provider does not support Certificate Updates.");
    verify(mockWatcher1, never())
  @Test
    CertificateProviderProvider certProviderProvider1 = registerPlugin("plugin1");
public class CertificateProviderStoreTest {
      fail("exception expected");
                "cert-name1", "plugin1", "config", mockWatcher1, true);
import static org.mockito.Mockito.times;
  private boolean throwExceptionForCertUpdates;
    throwExceptionForCertUpdates = true;
  public void onePluginDifferentCertName_differentInstance() {
  }
    X509Certificate cert = mock(X509Certificate.class);
    testCertificateProvider.getWatcher().updateCertificate(testKey, testList);
import io.grpc.Status;
                    throwExceptionForCertUpdates);
    X509Certificate cert1 = mock(X509Certificate.class);

                "cert-name1", "plugin1", "config", mockWatcher2, true);
import org.mockito.stubbing.Answer;
      CertificateProviderStore.Handle handle2,
  @Test
  public void pluginNotRegistered_expectException() {
  private CertificateProviderStore certificateProviderStore;
    handle1.close();
            "cert-name1", "plugin1", "config", mockWatcher2, true);
        (TestCertificateProvider) handle1.certProvider;
              }
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
      assertThat(expected)
                "cert-name1", "plugin1", "config", mockWatcher1, true);
}
 * Unless required by applicable law or agreed to in writing, software
      try {
  public void pluginUnregistered_expectException() {
    testCertificateProvider1.getWatcher().updateCertificate(testKey1, testList1);
 * You may obtain a copy of the License at
    assertThat(handle1.certProvider).isNotSameInstanceAs(handle2.certProvider);
  public void setUp() {
    assertThat(testCertificateProvider.closeCalled).isEqualTo(1);
    certificateProviderStore = new CertificateProviderStore(certificateProviderRegistry);
    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);
  public void onePluginSameConfig_secondWatcherAfterFirstNotify() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void notifyCertUpdatesNotSupported_expectExceptionOnSecondCall() {
    verify(mockWatcher1, never())
import java.security.PrivateKey;
    CertificateProvider.Watcher mockWatcher = mock(CertificateProvider.Watcher.class);
    reset(mockWatcher1);
                            "cert-name1", "plugin1", "config", mockWatcher2, true);
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
    PrivateKey testKey = mock(PrivateKey.class);
            anyBoolean()))
    // and none to first one
import static org.mockito.Mockito.never;
    X509Certificate cert2 = mock(X509Certificate.class);
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
    assertThat(distWatcher.downstreamWatchers).hasSize(2);
    assertThat(distWatcher.downstreamWatchers).hasSize(2);
import org.junit.runners.JUnit4;
          .hasMessageThat()
    verify(mockWatcher1, never()).onError(any(Status.class));
        .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
    assertThat(handle1.certProvider).isSameInstanceAs(handle2.certProvider);
  public void onePluginDifferentNotifyValue_sameInstance() {
    CertificateProvider.DistributorWatcher distWatcher1 = testCertificateProvider1.getWatcher();
    CertificateProvider.DistributorWatcher distWatcher = testCertificateProvider.getWatcher();
            "cert-name1", "plugin1", "config", mockWatcher, true);
import static com.google.common.truth.Truth.assertThat;
    try {
                Object[] args = invocation.getArguments();
  @Before
                "cert-name2", "plugin1", "config", mockWatcher2, true);
        fail("exception expected");
import static org.mockito.ArgumentMatchers.anyBoolean;
    CertificateProvider.Watcher mockWatcher = mock(CertificateProvider.Watcher.class);
      CertificateProviderStore.Handle unused1 =
    }
  }
    verify(mockWatcher2, never()).onError(eq(Status.CANCELLED));
    assertThat(distWatcher1.downstreamWatchers).hasSize(1);
    assertThat(testCertificateProvider2.closeCalled).isEqualTo(1);
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
    certificateProviderRegistry = new CertificateProviderRegistry();
 *
            "cert-name1", "plugin1", "config", mockWatcher1, true);
    registerPlugin("plugin1");
    }
  private static void checkDifferentInstances(
    verify(mockWatcher2, never())
        (TestCertificateProvider) handle1.certProvider;
    return certProviderProvider;
  @Test
    assertThat(handle1.certProvider).isInstanceOf(TestCertificateProvider.class);

    testCertificateProvider2.getWatcher().updateCertificate(testKey2, testList2);
    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);

      CertificateProviderProvider certProviderProvider1,
      CertificateProviderStore.Handle handle1,
    checkDifferentInstances(
  @Test

    reset(mockWatcher1);
    verify(mockWatcher2, times(1)).onError(eq(Status.CANCELLED));
    CertificateProviderProvider certProviderProvider = registerPlugin("plugin1");
    testCertificateProvider.getWatcher().updateTrustedRoots(testList);
 *
    CertificateProviderProvider unused = registerPlugin("plugin1");
      CertificateProvider.Watcher mockWatcher2,
              "cert-name1", "plugin1", "config", mockWatcher, true);
      CertificateProviderStore.Handle unused = certificateProviderStore.createOrGetProvider(
      fail("exception expected");
    try (CertificateProviderStore.Handle unused =
      fail("exception expected");
import static org.mockito.Mockito.mock;
    CertificateProvider.Watcher mockWatcher = mock(CertificateProvider.Watcher.class);

    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);
    assertThat(distWatcher2.downstreamWatchers).hasSize(1);
  public void twoPlugins_differentInstance() {
 * See the License for the specific language governing permissions and
        assertThat(expected)
    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);
            .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
  }
@RunWith(JUnit4.class)
/*
 */
    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);
    assertThat(testCertificateProvider1.closeCalled).isEqualTo(1);
    when(certProviderProvider.createCertificateProvider(
    verify(mockWatcher2, times(1)).updateTrustedRoots(eq(testList));
    registerPlugin("plugin1");
  }
    reset(mockWatcher1);
              public CertificateProvider answer(InvocationOnMock invocation) throws Throwable {
    verify(mockWatcher1, times(1)).updateTrustedRoots(eq(testList));
    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);
    assertThat(distWatcher.downstreamWatchers).hasSize(1);
    verify(mockWatcher1, times(1)).updateCertificate(eq(testKey), eq(testList));

    assertThat(testCertificateProvider.startCalled).isEqualTo(1);
    PrivateKey testKey1 = mock(PrivateKey.class);
    handle.close();
    CertificateProviderStore.Handle unused = certificateProviderStore.createOrGetProvider(
    testCertificateProvider.getWatcher().updateTrustedRoots(testList);
    CertificateProviderProvider certProviderProvider = registerPlugin("plugin1");
    certificateProviderRegistry.deregister(certificateProviderProvider);
    reset(mockWatcher1);
    throwExceptionForCertUpdates = true;

  }
                    (CertificateProvider.DistributorWatcher) args[1];
    assertThat(testCertificateProvider2.startCalled).isEqualTo(1);
import static org.junit.Assert.fail;
    when(certProviderProvider.getName()).thenReturn(pluginName);
    testCertificateProvider.getWatcher().updateCertificate(testKey, testList);
    CertificateProviderProvider certificateProviderProvider = registerPlugin("plugin1");
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
  }
        mockWatcher1, handle1, certProviderProvider, mockWatcher2, handle2, certProviderProvider);
    verify(mockWatcher1, never())
import java.util.List;
    try {
    CertificateProviderProvider unused = registerPlugin("plugin1");
  }
    List<X509Certificate> testList = ImmutableList.of(cert);
    List<X509Certificate> testList2 = ImmutableList.of(cert2);
            any(Object.class),

    List<X509Certificate> testList = ImmutableList.of(cert);

  }
    CertificateProvider.DistributorWatcher distWatcher = testCertificateProvider.getWatcher();
    verify(mockWatcher1, times(1)).updateTrustedRoots(eq(testList));
    verify(mockWatcher2, times(1)).updateCertificate(eq(testKey), eq(testList));
    X509Certificate cert = mock(X509Certificate.class);
    } catch (IllegalArgumentException expected) {
      assertThat(expected).hasMessageThat().isEqualTo("Provider not found for plugin1");
                "cert-name1", "plugin1", "config", mockWatcher2, false);
        (TestCertificateProvider) handle2.certProvider;
    TestCertificateProvider testCertificateProvider =
  }
    CertificateProviderStore.Handle handle2 = certificateProviderStore.createOrGetProvider(
        mockWatcher1, handle1, certProviderProvider, mockWatcher2, handle2, certProviderProvider);
          .isEqualTo("Provider does not support Certificate Updates.");
    TestCertificateProvider testCertificateProvider2 =
    } catch (UnsupportedOperationException expected) {
      CertificateProvider.Watcher mockWatcher1,

    CertificateProviderProvider certProviderProvider2 = registerPlugin("plugin2");
  @Test
        (TestCertificateProvider) handle1.certProvider;

    verify(mockWatcher1, times(1)).updateCertificate(eq(testKey), eq(testList));
    CertificateProviderStore.Handle handle2 = certificateProviderStore.createOrGetProvider(
    assertThat(handle1).isNotSameInstanceAs(handle2);
    throwExceptionForCertUpdates = false;
    checkDifferentInstances(
    // but not errors!

    TestCertificateProvider testCertificateProvider =
 * you may not use this file except in compliance with the License.

    TestCertificateProvider testCertificateProvider1 =
    verify(mockWatcher1, times(1)).onError(eq(Status.CANCELLED));
            });
                "cert-name1", "plugin1", "config", mockWatcher1, true);
    assertThat(testCertificateProvider1.startCalled).isEqualTo(1);
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
import com.google.common.collect.ImmutableList;
  private CertificateProviderRegistry certificateProviderRegistry;
    reset(mockWatcher2);
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
                "cert-name1", "plugin1", "config", mockWatcher1, true);
    try {
                boolean notifyCertUpdates = (Boolean) args[2];
            (TestCertificateProvider) handle1.certProvider;
    verify(mockWatcher2, times(1)).updateTrustedRoots(eq(testList));
        .then(
      assertThat(expected).hasMessageThat().isEqualTo("Provider not found for plugin1");
    testCertificateProvider.getWatcher().onError(Status.CANCELLED);
        certificateProviderStore.createOrGetProvider(
    PrivateKey testKey2 = mock(PrivateKey.class);
                "cert-name1", "plugin1", "config", mockWatcher, true);
import static org.mockito.ArgumentMatchers.eq;
  private CertificateProviderProvider registerPlugin(String pluginName) {

  }
    CertificateProviderStore.Handle handle2 = certificateProviderStore.createOrGetProvider(
import org.mockito.ArgumentMatchers;
/** Unit tests for {@link CertificateProviderStore}. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    CertificateProvider.Watcher mockWatcher2 = mock(CertificateProvider.Watcher.class);

      handle = certificateProviderStore.createOrGetProvider(
                CertificateProvider.DistributorWatcher watcher =
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
      } catch (UnsupportedOperationException expected) {
 * limitations under the License.
  @Test
    assertThat(testCertificateProvider2.certProviderProvider)
                "cert-name1", "plugin1", "config", mockWatcher1, true);
    certificateProviderRegistry.register(certProviderProvider);
                return new TestCertificateProvider(
    CertificateProvider.DistributorWatcher distWatcher2 = testCertificateProvider2.getWatcher();
    CertificateProvider.Watcher mockWatcher1 = mock(CertificateProvider.Watcher.class);
    testCertificateProvider.getWatcher().updateCertificate(testKey, testList);
package io.grpc.xds.internal.security.certprovider;
    verify(mockWatcher2, times(1)).updateCertificate(eq(testKey2), eq(testList2));
        mock(CertificateProviderProvider.class);
import static org.mockito.Mockito.verify;
    CertificateProviderStore.Handle handle1 = certificateProviderStore.createOrGetProvider(
        certificateProviderStore
    verify(mockWatcher1, times(1)).updateCertificate(eq(testKey1), eq(testList1));
              "cert-name1", "plugin1", "config", mockWatcher, true);
                            "cert-name1", "plugin1", "config", mockWatcher1, true);
    verify(mockWatcher1, times(1)).onError(eq(Status.CANCELLED));
 * Copyright 2020 The gRPC Authors
  }
import static org.mockito.Mockito.when;
import java.security.cert.X509Certificate;
                Object config = args[0];
            certificateProviderStore.createOrGetProvider(

                    watcher, notifyCertUpdates, config, certProviderProvider,
