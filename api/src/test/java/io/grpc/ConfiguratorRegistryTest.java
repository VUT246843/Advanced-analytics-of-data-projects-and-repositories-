
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();

      assertThat(ConfiguratorRegistry.getDefaultRegistry().getConfigurators())
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
 *
  }
    @Override
      NoopConfigurator noopConfigurator = new NoopConfigurator();

  @Test
 * You may obtain a copy of the License at

 * distributed under the License is distributed on an "AS IS" BASIS,
 */
import org.junit.runner.RunWith;
          .isEqualTo(configurators);
      assertThat(ConfiguratorRegistry.getDefaultRegistry().getConfigurators()).isEmpty();
      try {

  private final StaticTestingClassLoader classLoader =
  @Test
        fail("should have failed for calling setConfigurators() again");
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
    Class<?> runnable = classLoader.loadClass(StaticTestingClassLoaderSet.class.getName());
      }
      } catch (IllegalStateException e) {
 * Copyright 2022 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static com.google.common.truth.Truth.assertThat;

  public void setGlobalConfigurators_twice() throws Exception {
      ConfiguratorRegistry.getDefaultRegistry()
@RunWith(JUnit4.class)

      assertThat(ConfiguratorRegistry.getDefaultRegistry().getConfigurators())
  public void setConfigurators() throws Exception {
    Class<?> runnable = classLoader.loadClass(StaticTestingClassLoaderSetTwice.class.getName());

              .containsExactly(noopConfigurator);
/*
      new StaticTestingClassLoader(
  public static final class StaticTestingClassLoaderSetTwice implements Runnable {
    }
public class ConfiguratorRegistryTest {
  }
            .setConfigurators(Arrays.asList(new NoopConfigurator()));
  public static final class StaticTestingClassLoaderGetBeforeSet implements Runnable {
            StaticTestingClassLoaderGetBeforeSet.class.getName());
        classLoader.loadClass(
          .setConfigurators(Arrays.asList(new NoopConfigurator()));
  public void getBeforeSet() throws Exception {
  @Test
    public void run() {
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
import java.util.Arrays;


    }
              .setConfigurators(Arrays.asList(noopConfigurator));
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

  // UsedReflectively
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();

    }
import org.junit.runners.JUnit4;
      ConfiguratorRegistry.getDefaultRegistry()
 * limitations under the License.
      List<Configurator> configurators = Arrays.asList(new NoopConfigurator());
    public void run() {
import static org.junit.Assert.fail;
  public static final class StaticTestingClassLoaderSet implements Runnable {
}
    public void run() {
import java.util.List;
        assertThat(e).hasMessageThat().isEqualTo("Configurators are already set");
      assertThat(InternalConfiguratorRegistry.getConfiguratorsCallCountBeforeSet()).isEqualTo(1);
          getClass().getClassLoader(), Pattern.compile("io\\.grpc\\.[^.]+"));
      ConfiguratorRegistry.getDefaultRegistry().setConfigurators(configurators);
  private static class NoopConfigurator implements Configurator {}
package io.grpc;
 *
  }
  }
        ConfiguratorRegistry.getDefaultRegistry()

    Class<?> runnable =

 *
    @Override
import org.junit.Test;
import java.util.regex.Pattern;
    @Override
