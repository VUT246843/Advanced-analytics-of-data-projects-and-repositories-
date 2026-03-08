 *
  public static void configureChannelBuilder(ManagedChannelBuilder<?> channelBuilder) {
 */
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
  public static boolean wasSetConfiguratorsCalled() {
  }
 */

  }
 * See the License for the specific language governing permissions and
}
  public static void setConfigurators(List<InternalConfigurator> configurators) {
    return ConfiguratorRegistry.getDefaultRegistry().getConfigurators();
package io.grpc;

  }
      configurator.configureServerBuilder(serverBuilder);

 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 * Copyright 2024 The gRPC Authors
 * limitations under the License.
    }
public final class InternalConfiguratorRegistry {
  }
    return ConfiguratorRegistry.getDefaultRegistry().getConfiguratorsCallCountBeforeSet();
 *
 * Access internal global configurators.
      configurator.configureChannelBuilder(channelBuilder);
  public static void configureServerBuilder(ServerBuilder<?> serverBuilder) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
/*
import java.util.List;
 * distributed under the License is distributed on an "AS IS" BASIS,
    return ConfiguratorRegistry.getDefaultRegistry().wasSetConfiguratorsCalled();
    for (Configurator configurator : ConfiguratorRegistry.getDefaultRegistry().getConfigurators()) {
    for (Configurator configurator : ConfiguratorRegistry.getDefaultRegistry().getConfigurators()) {
 *
  public static List<?> getConfigurators() {

  private InternalConfiguratorRegistry() {}
  public static int getConfiguratorsCallCountBeforeSet() {


    }
@Internal
 * You may obtain a copy of the License at

/**
    ConfiguratorRegistry.getDefaultRegistry().setConfigurators(configurators);


