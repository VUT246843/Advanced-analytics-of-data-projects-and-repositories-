import javax.net.ssl.ManagerFactoryParameters;
 */
 * See the License for the specific language governing permissions and
    @Override
  }
    private final List<TrustManager> trustManagers;

    }
 * Unless required by applicable law or agreed to in writing, software

import java.util.ArrayList;
    public FixedTrustManagerFactorySpi(List<TrustManager> trustManagers) {
import java.security.KeyStore;
      return trustManagers.toArray(new TrustManager[0]);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
  }

import java.util.Collections;
 * you may not use this file except in compliance with the License.
    super(new FixedTrustManagerFactorySpi(trustManagers), new UnhelpfulSecurityProvider(),
 *
}
    protected void engineInit(ManagerFactoryParameters spec) {}
    protected TrustManager[] engineGetTrustManagers() {
/*
 * Copyright 2021 The gRPC Authors
 *
      this.trustManagers = Collections.unmodifiableList(new ArrayList<>(trustManagers));
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.List;

package io.grpc.netty;
 *
    @Override
  private static final class FixedTrustManagerFactorySpi extends TrustManagerFactorySpi {
    @Override
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.TrustManagerFactorySpi;
final class FixedTrustManagerFactory extends TrustManagerFactory {

        "FakeAlgorithm");
 * You may obtain a copy of the License at
  public FixedTrustManagerFactory(List<TrustManager> trustManagers) {
/** A TrustManagerFactory that returns a fixed list of trust managers. */
    protected void engineInit(KeyStore ks) {}
 * Licensed under the Apache License, Version 2.0 (the "License");
import javax.net.ssl.TrustManager;
    }


 *     http://www.apache.org/licenses/LICENSE-2.0
