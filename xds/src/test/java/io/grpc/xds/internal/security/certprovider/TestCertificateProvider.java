package io.grpc.xds.internal.security.certprovider;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      String testca,
    @Override
      this.testCa = testCa;
    }
    startCalled++;
      DistributorWatcher watcher,
  }
      return new TestCertificateProvider(watcher, true, config, this, false);
/*
 *
 * limitations under the License.
  @Override
  /** Creates a TestCertificateProvider instance. */
  }
    @Override
 */
  }
    certificateProviderRegistry.register(mockProviderProviderTestCa);

 * Copyright 2020 The gRPC Authors


  CertificateProviderProvider certProviderProvider;
        String testCa, CertificateProvider.DistributorWatcher[] watcherCaptor, int index) {
      return testCa;
  }
 *
  static void createAndRegisterProviderProvider(
    private final int index;


}
  @Override
    }
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
  private static class TestCertificateProviderProvider implements CertificateProviderProvider {
  public void start() {
    super(watcher, notifyCertUpdates);
    }
 *
        new TestCertificateProviderProvider(testca, watcherCaptor, index);
    this.config = config;
      this.index = index;
  int startCalled = 0;
    }
      final int index) {
      throw new UnsupportedOperationException("Provider does not support Certificate Updates.");
      boolean throwExceptionForCertUpdates) {
  public TestCertificateProvider(
 * You may obtain a copy of the License at

 *     http://www.apache.org/licenses/LICENSE-2.0
    closeCalled++;
  public void close() {
    private final String testCa;

  Object config;
      CertificateProviderRegistry certificateProviderRegistry,
    if (throwExceptionForCertUpdates && notifyCertUpdates) {

 * distributed under the License is distributed on an "AS IS" BASIS,
      this.watcherCaptor = watcherCaptor;
    final CertificateProviderProvider mockProviderProviderTestCa =
    TestCertificateProviderProvider(
    public CertificateProvider createCertificateProvider(
  }
  int closeCalled = 0;
      boolean notifyCertUpdates,
    this.certProviderProvider = certificateProviderProvider;

    public String getName() {

public class TestCertificateProvider extends CertificateProvider {
      CertificateProviderProvider certificateProviderProvider,
      Object config,
      watcherCaptor[index] = watcher;
    private final CertificateProvider.DistributorWatcher[] watcherCaptor;
 * you may not use this file except in compliance with the License.
      final CertificateProvider.DistributorWatcher[] watcherCaptor,
        Object config, DistributorWatcher watcher, boolean notifyCertUpdates) {
 * Licensed under the Apache License, Version 2.0 (the "License");

