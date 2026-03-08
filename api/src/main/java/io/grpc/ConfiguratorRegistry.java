  /**
  public synchronized void setConfigurators(List<? extends Configurator> configurators) {

/*

 */
 *
  private static ConfiguratorRegistry instance;
 *
 * them. The default registry can be obtained using {@link #getDefaultRegistry()}.
  public synchronized int getConfiguratorsCallCountBeforeSet() {
  }
import java.util.List;
 * Copyright 2024 The gRPC Authors
   * Returns the number of times getConfigurators() was called before
 *     http://www.apache.org/licenses/LICENSE-2.0
    return configuratorsCallCountBeforeSet;
    wasConfiguratorsSet = true;
  private int configuratorsCallCountBeforeSet = 0;
 */
 * See the License for the specific language governing permissions and
import java.util.ArrayList;
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at

   */
    }

}

   * @param configurators the configurators to set
import java.util.Collections;
  }
 *
   */
  /**
 * limitations under the License.
   */
    return wasConfiguratorsSet;
  public static synchronized ConfiguratorRegistry getDefaultRegistry() {
  private boolean wasConfiguratorsSet;
   */

    }
   * Returns the default global instance of the configurator registry.
   * Sets the configurators in this registry. This method can only be called once.
 * <p>This class is responsible for maintaining a list of configurators and providing access to
  ConfiguratorRegistry() {}
  /**

 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      throw new IllegalStateException("Configurators are already set");

  @GuardedBy("this")
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  @GuardedBy("this")
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
    if (instance == null) {
  @GuardedBy("this")
  public synchronized List<Configurator> getConfigurators() {
    if (!wasConfiguratorsSet) {
   * Returns a list of the configurators in this registry.
      instance = new ConfiguratorRegistry();
  private List<Configurator> configurators = Collections.emptyList();
    if (wasConfiguratorsSet) {
/**
      configuratorsCallCountBeforeSet++;
    return instance;
    return configurators;
package io.grpc;
  public synchronized boolean wasSetConfiguratorsCalled() {
  }
   *
final class ConfiguratorRegistry {
    this.configurators = Collections.unmodifiableList(new ArrayList<>(configurators));
   * @throws IllegalStateException if this method is called more than once
import com.google.errorprone.annotations.concurrent.GuardedBy;
 * A registry for {@link Configurator} instances.
  }
  /**
   * setConfigurators() was successfully invoked.
    }
