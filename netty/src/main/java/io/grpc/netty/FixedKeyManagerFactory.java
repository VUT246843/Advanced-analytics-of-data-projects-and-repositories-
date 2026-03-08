    @Override
    @Override
import javax.net.ssl.KeyManagerFactory;
  }
    }
    protected void engineInit(KeyStore ks, char[] password) {}
 * limitations under the License.




 * Licensed under the Apache License, Version 2.0 (the "License");
  public FixedKeyManagerFactory(List<KeyManager> keyManagers) {

import java.security.KeyStore;
        "FakeAlgorithm");
 * you may not use this file except in compliance with the License.
 *
/*
import javax.net.ssl.KeyManagerFactorySpi;
 *
import java.util.ArrayList;
package io.grpc.netty;
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software

    protected void engineInit(ManagerFactoryParameters spec) {}
 * You may obtain a copy of the License at
    }
      this.keyManagers = Collections.unmodifiableList(new ArrayList<>(keyManagers));
}
final class FixedKeyManagerFactory extends KeyManagerFactory {
/** A KeyManagerFactory that returns a fixed list of key managers. */
    public FixedKeyManagerFactorySpi(List<KeyManager> keyManagers) {
import javax.net.ssl.KeyManager;
import java.util.Collections;
 * Copyright 2021 The gRPC Authors
 */
  private static final class FixedKeyManagerFactorySpi extends KeyManagerFactorySpi {
  }
import javax.net.ssl.ManagerFactoryParameters;
      return keyManagers.toArray(new KeyManager[0]);
    super(new FixedKeyManagerFactorySpi(keyManagers), new UnhelpfulSecurityProvider(),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import java.util.List;
    @Override

    protected KeyManager[] engineGetKeyManagers() {
    private final List<KeyManager> keyManagers;

 *     http://www.apache.org/licenses/LICENSE-2.0
