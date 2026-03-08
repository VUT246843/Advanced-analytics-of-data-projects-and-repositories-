        ServiceProviders.getCandidatesViaHardCoded(

  }
      assertNull(load(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR));
        public int getPriority(ServiceProvidersTestAbstractProvider provider) {
  @Test
import com.google.common.base.Supplier;
  @Test
          .getClass());
      // noop
  public static final class Available7Provider extends BaseProvider {
    if (candidates.isEmpty()) {
    try {
  }
      throw new AssertionError();
  public void getCandidatesViaHardCoded_failAtInit_moreCandidates() throws Exception {
    } finally {

    public int priority() {
    ClassLoader cl = new ReplacingClassLoader(getClass().getClassLoader(), serviceFile,
 * Copyright 2015 The gRPC Authors
  @Test
          ServiceProvidersTestAbstractProvider.class,
      Supplier<Iterable<Class<?>>> hardCoded,
  public void exceptionSurfacedToCaller_failAtInit() {
    } catch (FailAtAvailableProvider.AvailableException expected) {

    Iterator<ServiceProvidersTestAbstractProvider> candidates =
import static com.google.common.truth.Truth.assertThat;
      assertTrue("Expected NoSuchMethodException cause: " + expected.getCause(),
      ClassLoader cl,

    }
      return true;
    } finally {

  @Test
    assertSame(
      ServiceProviders.getCandidatesViaHardCoded(
    assertEquals(Available0Provider.class, candidates.next().getClass());


    public int priority() {
    }
    @Override
  public void getCandidatesViaHardCoded_skipsWrongClassType() throws Exception {
    assertEquals(Available7Provider.class, providers.get(0).getClass());
    public Available5Provider() {
import org.junit.runner.RunWith;
    } catch (FailAtPriorityProvider.PriorityException expected) {
    public int priority() {
 * You may obtain a copy of the License at
    Iterable<ServiceProvidersTestAbstractProvider> candidates =
            ServiceProvidersTestAbstractProvider.class,
  @After
    ClassLoader ccl = Thread.currentThread().getContextClassLoader();
    assertFalse(candidates.hasNext());
      PriorityAccessor<T> priorityAccessor) {
        super(true, 5);
          getClass().getClassLoader(),
  private final String serviceFile =
        @Override
          getClass().getClassLoader(),
  @Test
    }
      // noop
        Available7Provider.class,
      return true;
    // tries to load Available7 and UnavailableProvider, which has priority 10

    return ServiceProviders.loadAll(
                Available7Provider.class,
      // The exception should be surfaced to the caller
/** Unit tests for {@link ServiceProviders}. */
import static org.junit.Assert.fail;
      ClassLoader cl = new ReplacingClassLoader(
    } catch (ServiceConfigurationError expected) {
    @Override
  @Test
  }
public class ServiceProvidersTest {
    try {
      PriorityAccessor<T> priorityAccessor) {
      "META-INF/services/io.grpc.ServiceProvidersTestAbstractProvider";
  public static final class Available5Provider extends BaseProvider {
          ServiceProvidersTestAbstractProvider.class,
      // The exception should be surfaced to the caller
          "io/grpc/ServiceProvidersTestAbstractProvider-multipleProvider.txt");
    @Override
    @Override
package io.grpc;
        load(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR)

    public Available0Provider() {
          "io/grpc/ServiceProvidersTestAbstractProvider-empty.txt");
    try {
          ServiceProvidersTestAbstractProvider.class,
      Class<T> klass,
  @Test
        ServiceProviders.getCandidatesViaHardCoded(
  public void tearDown() {
import static org.junit.Assert.assertSame;
          return provider.isAvailable();
    try {
    public Iterable<Class<?>> get() {
import static org.junit.Assert.assertFalse;
    public boolean isAvailable() {
    }
      Thread.currentThread().setContextClassLoader(cl);
    }
/*
    assertFalse(candidates.iterator().hasNext());
      this.priority = priority;
  }
        @Override
      super(false, 10);

    }
  public static final class FailAtAvailableProvider extends ServiceProvidersTestAbstractProvider {
    return candidates.get(0);
    ClassLoader cl = new ReplacingClassLoader(getClass().getClassLoader(), serviceFile,
      super(true, 5);
  public static final class Available0Provider extends BaseProvider {
import java.util.ServiceConfigurationError;
  }
  private static class BaseProvider extends ServiceProvidersTestAbstractProvider {
      super(true, 7);
  }
  private static final PriorityAccessor<ServiceProvidersTestAbstractProvider> ACCESSOR =

          Available7Provider.class,
  }
  }
    public int priority() {
          load(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR)

      // noop
  public void unavailableProvider() {
  }
        }
  public void contextClassLoaderProvider() {
    class RandomClass {}

      new PriorityAccessor<ServiceProvidersTestAbstractProvider>() {
      // test that the context classloader is used as fallback
    public boolean isAvailable() {
    assertEquals(3, providers.size());
  }
      Class<T> klass,
          return provider.priority();
        load(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR)

      ClassLoader cl = new ReplacingClassLoader(
import com.google.common.collect.ImmutableList;
 *
            ServiceProvidersTestAbstractProvider.class,
    try {
  }
    public static final class PriorityException extends RuntimeException {}
        priorityAccessor);
          "io/grpc/ServiceProvidersTestAbstractProvider-doesNotExist.txt");
          ImmutableList.<Class<?>>of(FailAtInitProvider.class, Available0Provider.class));
    @Override
    assertThat(failingHardCodedAccessed).isFalse();
    try {
    assertEquals(Available7Provider.class, candidates.next().getClass());
    }
      // completely to avoid returning something unexpected.
    }
      fail("Exception expected");
  private boolean failingHardCodedAccessed;
  }
      fail("Expected exception");

          serviceFile,

    @Override
          serviceFile,
    }
import java.util.Collections;
      };

    }

        }
      ServiceProviders.getCandidatesViaHardCoded(
  }

    ClassLoader cl = new ReplacingClassLoader(getClass().getClassLoader(), serviceFile,
  @Test
 * you may not use this file except in compliance with the License.
  }
    assertEquals(Available5Provider.class, providers.get(1).getClass());
          getClass().getClassLoader(),

  public static final class UnavailableProvider extends BaseProvider {
  }
        ServiceLoader.load(klass, classLoader).iterator(),
    }
  public void getCandidatesViaHardCoded_multipleProvider() throws Exception {

        "io/grpc/ServiceProvidersTestAbstractProvider-unknownClassProvider.txt");
 * limitations under the License.
  @Test
        "io/grpc/ServiceProvidersTestAbstractProvider-failAtPriorityProvider.txt");
import static org.junit.Assert.assertNull;

            .iterator();
    try {
      this.isAvailable = isAvailable;
    }



  }
    ClassLoader cl = new ReplacingClassLoader(getClass().getClassLoader(), serviceFile,
      ClassLoader classLoader,
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void exceptionSurfacedToCaller_failAtPriority() {
 *
}
  public void unknownClassProvider() {
    List<T> candidates = loadAll(klass, hardCoded, cl, priorityAccessor);
      throw new RuntimeException("intentionally broken");
  }
@RunWith(JUnit4.class)
      fail("Expected exception");
          expected.getCause() instanceof NoSuchMethodException);
 * distributed under the License is distributed on an "AS IS" BASIS,
        "io/grpc/ServiceProvidersTestAbstractProvider-failAtInitProvider.txt");
  public void multipleProvider() throws Exception {
import java.util.List;
  private final Supplier<Iterable<Class<?>>> failingHardCoded = new Supplier<Iterable<Class<?>>>() {
      fail("Expected exception");
  public static final class FailAtPriorityProvider extends ServiceProvidersTestAbstractProvider {
      Thread.currentThread().setContextClassLoader(ccl);

    ClassLoader cl = new ReplacingClassLoader(getClass().getClassLoader(), serviceFile,
    }
import static org.junit.Assert.assertTrue;
      return priority;
      throw new PriorityException();

      loadAll(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR);
    private final int priority;

        "io/grpc/ServiceProvidersTestAbstractProvider-multipleProvider.txt");
    ClassLoader ccl = Thread.currentThread().getContextClassLoader();
      fail("Expected exception");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      fail("Expected exception");
  public void exceptionSurfacedToCaller_failAtAvailable() {
        klass,
          Collections.<Class<?>>singletonList(FailAtInitProvider.class));
    public static final class AvailableException extends RuntimeException {}
  public void noProvider() {
      ClassLoader rcll = new ReplacingClassLoader(
import io.grpc.InternalServiceProviders.PriorityAccessor;
      // Even though there is a working provider, if any providers fail then we should fail

import org.junit.Test;
        "io/grpc/ServiceProvidersTestAbstractProvider-failAtAvailableProvider.txt");
    }
            .getClass());
    @Override
      Supplier<Iterable<Class<?>>> hardCoded,
      throw new AvailableException();

      assertEquals(
import java.util.Iterator;

 *
    assertEquals(Available0Provider.class, providers.get(2).getClass());
  }

    }
    }
  }
    public UnavailableProvider() {
    }
    @Override
    } catch (ServiceConfigurationError expected) {
      return null;
import org.junit.runners.JUnit4;
      // noop
    ClassLoader cl = new ReplacingClassLoader(getClass().getClassLoader(), serviceFile,
  };
      loadAll(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR);
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    class PrivateClass extends BaseProvider {
      return 0;
        "io/grpc/ServiceProvidersTestAbstractProvider-unavailableProvider.txt");
  public void getCandidatesViaHardCoded_throwsErrorOnMisconfiguration() throws Exception {
      Thread.currentThread().setContextClassLoader(ccl);
  }
    } catch (ServiceConfigurationError e) {
    assertEquals(
    } catch (ServiceConfigurationError expected) {
      return 0;
  @Test
import org.junit.After;
      loadAll(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR);
  public static final class FailAtInitProvider extends ServiceProvidersTestAbstractProvider {

          serviceFile,
    public boolean isAvailable() {
import static org.junit.Assert.assertEquals;

        public boolean isAvailable(ServiceProvidersTestAbstractProvider provider) {
  }


      // noop
          .getClass());
    }
 */
      Thread.currentThread().setContextClassLoader(rcll);

    try {
import java.util.ServiceLoader;
    public BaseProvider(boolean isAvailable, int priority) {
  public void getCandidatesViaHardCoded_failAtInit() throws Exception {
        hardCoded,
  @Test
            ImmutableList.<Class<?>>of(
 * See the License for the specific language governing permissions and
    }
  private static <T> T load(

          Collections.<Class<?>>singletonList(PrivateClass.class));
    }
        Available7Provider.class,
    List<ServiceProvidersTestAbstractProvider> providers = loadAll(
            Collections.<Class<?>>singletonList(RandomClass.class));
    }
    } catch (ServiceConfigurationError expected) {
    @Override

                Available0Provider.class))
      fail("Expected exception");
 * Unless required by applicable law or agreed to in writing, software
      failingHardCodedAccessed = true;
      }
      loadAll(ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR);
    }
    }
  }

    }
  }
  private static <T> List<T> loadAll(
    try {
      // noop
      private PrivateClass() {
      return isAvailable;
  @Test
    public boolean isAvailable() {
    public FailAtInitProvider() {
    }
    }
    private final boolean isAvailable;

  @Test

        ServiceProvidersTestAbstractProvider.class, failingHardCoded, cl, ACCESSOR);
    public Available7Provider() {
      super(true, 0);
      ServiceProviders.getCandidatesViaHardCoded(
