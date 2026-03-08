      return isAvailable;
      this.priority = priority;
import java.lang.Thread.UncaughtExceptionHandler;
 * Copyright 2016 The gRPC Authors
 */
        NameResolverProvider.class, getClass().getClassLoader())) {
    private final boolean isAvailable;
        });
  public void newNameResolver_providerReturnsNonNull_javaNetUri() {
  public void register_unavilableProviderThrows() {
      .setProxyDetector(mock(ProxyDetector.class))
        });
          public NameResolver newNameResolver(Uri passedUri, NameResolver.Args passedArgs) {
            fail("Should not be called");
 *
    assertThat(reg.providers().get(sameScheme)).isSameInstanceAs(p3);
 *

  @Test
          public NameResolver newNameResolver(URI passedUri, NameResolver.Args passedArgs) {
    NameResolverProvider p3 = new BaseProvider(true, 5);
        : InternalServiceProviders.getCandidatesViaServiceLoader(
  }
    List<Class<?>> classes = NameResolverRegistry.getHardCodedClasses();
    assertThat(registry.asFactory().newNameResolver(URI.create("///0.0.0.0:80"), args)).isNull();
    Map<String, NameResolverProvider> providers =
    Uri uri = ioGrpcUri;
    assertThat(factory.newNameResolver(ioGrpcUri, args)).isNull();

  @Test
        });
    assertThat(reg.providers().get(sameScheme)).isSameInstanceAs(p1);
        });

    @Override
  }
    assertThat(providers).hasSize(1);
          public NameResolver newNameResolver(Uri passedUri, NameResolver.Args passedArgs) {

      this.scheme = scheme;
        new BaseProvider(true, 3, uri.getScheme()) {
      throw new UnsupportedOperationException();

    NameResolverProvider p1 = new BaseProvider(true, 5);
    String sameScheme = p1.getDefaultScheme();

        .isInstanceOf(io.grpc.internal.DnsNameResolverProvider.class);
 *

      return priority;
  @Test
      .setSynchronizationContext(new SynchronizationContext(mock(UncaughtExceptionHandler.class)))
        new BaseProvider(true, 5, uri.getScheme()) {
  public void newNameResolver_providerReturnsNonNull_ioGrpcUri() {
    assertThat(reg.providers().get(sameScheme)).isSameInstanceAs(p3);
    assertThat(factory.getDefaultScheme()).isEqualTo("unknown");
  }
    reg.register(p3);
            return null;
      .setDefaultPort(8080)
import java.util.Map;
    assertThat(classes).containsExactly(io.grpc.internal.DnsNameResolverProvider.class);
    NameResolverRegistry reg = new NameResolverRegistry();


  }
  }
    registry.register(

            return null;
          public NameResolver newNameResolver(Uri passedUri, NameResolver.Args passedArgs) {
            assertThat(passedArgs).isSameInstanceAs(args);
    assertThat(registry.asFactory().getDefaultScheme()).isEqualTo(javaNetUri.getScheme());
            return null;
    public String getServiceAuthority() {
    assertThat(registry.asFactory().newNameResolver(URI.create("/0.0.0.0:80"), args)).isNull();
  public void newNameResolver_noProvider() {
        });
      .setServiceConfigParser(mock(ServiceConfigParser.class))
          @Override
      assertThat(e).hasMessageThat().contains("isAvailable() returned false");
    registry.register(
        new BaseProvider(true, 4, "other") {
  public void newNameResolver_providerReturnsNull_javaNetUri() {
  @Test
        return;
    final NameResolver nr = new DummyNameResolver();

        new BaseProvider(true, 5, javaNetUri.getScheme()) {
            return nr;
    for (NameResolverProvider current
    registry.register(
  }
    }
    @Override
  public void newNameResolver_providerReturnsNull_ioGrpcUri() {
    assertThat(registry.asFactory().newNameResolver(javaNetUri, args)).isNull();
            fail("Should not be called");
    public BaseProvider(boolean isAvailable, int priority, String scheme) {
    }
    NameResolverRegistry registry = new NameResolverRegistry();
    final NameResolver nr = new DummyNameResolver();
    registry.register(
  private final Uri ioGrpcUri = Uri.create("dns:///localhost");
  @Test
            return null;
  private static class BaseProvider extends NameResolverProvider {
          public NameResolver newNameResolver(Uri passedUri, NameResolver.Args passedArgs) {
        new BaseProvider(true, 3, uri.getScheme()) {

 * You may obtain a copy of the License at
        .isSameInstanceAs(nr);
  @Test
    assertThat(registry.asFactory().getDefaultScheme()).isEqualTo(ioGrpcUri.getScheme());
  public void provided() {
          @Override
          public NameResolver newNameResolver(URI passedUri, NameResolver.Args passedArgs) {

  public void newNameResolver_multipleScheme_ioGrpcUri() {
  public void newNameResolver_multipleScheme_javaNetUri() {
  public void provider_sorted() {
  public void getClassesViaHardcoded_classesPresent() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
        });
  @Test
            assertThat(passedUri).isSameInstanceAs(ioGrpcUri);
  @Test
import org.junit.runner.RunWith;
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
    NameResolverRegistry registry = new NameResolverRegistry();
import org.junit.runners.JUnit4;

    public void start(Listener2 listener) {
/*

      this.isAvailable = isAvailable;
    registry.register(
    assertThat(registry.asFactory().getDefaultScheme()).isEqualTo("dns");
    assertThat(providers.get("dns"))
    reg.register(p2);

            NameResolverRegistry.getDefaultRegistry().providers();
  }
            return nr;
          @Override
    reg.register(p5);
      this.scheme = null;
          }
    assertThat(factory.getDefaultScheme()).isEqualTo("unknown");
    }
  }
      this.isAvailable = isAvailable;
    assertThat(registry.asFactory().newNameResolver(Uri.create("OTHER:///0.0.0.0:80"), args))

import java.net.URI;
      if (current instanceof DnsNameResolverProvider) {
    @Override
          }
    NameResolverProvider p4 = new BaseProvider(true, 3);
          }
          @Override
          @Override
    NameResolver.Factory factory = new NameResolverRegistry().asFactory();
      throw new UnsupportedOperationException();
import org.junit.Test;
    }
      reg.register(new BaseProvider(false, 5));
  }
            throw new AssertionError();
    // 2 name resolvers from core
    protected int priority() {
            return null;

    private final String scheme;
    registry.register(
          @Override
    }
    NameResolverRegistry registry = new NameResolverRegistry();
            return null;
          }
  @Test
    public NameResolver newNameResolver(Uri targetUri, NameResolver.Args args) {
@RunWith(JUnit4.class)
          }
    @Override
  }
          }
    try {
            assertThat(passedArgs).isSameInstanceAs(args);
    public String getDefaultScheme() {
 * you may not use this file except in compliance with the License.


 * limitations under the License.
    assertThat(registry.asFactory().newNameResolver(URI.create("other:///0.0.0.0:80"), args))
            assertThat(passedUri).isSameInstanceAs(javaNetUri);
    @Override
  }
import java.util.List;
    } catch (IllegalArgumentException e) {
          @Override
    }
package io.grpc;
          public NameResolver newNameResolver(URI passedUri, NameResolver.Args passedArgs) {

    assertThat(registry.asFactory().newNameResolver(uri, args)).isNull();
    NameResolverRegistry registry = new NameResolverRegistry();
          }
        .isSameInstanceAs(nr);

        new BaseProvider(true, 4, uri.getScheme()) {
          }
    reg.register(p3);
        });
            throw new AssertionError();
    reg.register(p1);
    NameResolverProvider p3 = new BaseProvider(true, 8);
        new BaseProvider(true, 5, uri.getScheme()) {
  }
    String sameScheme = p1.getDefaultScheme();
    NameResolverProvider p5 = new BaseProvider(true, 8);
    NameResolverRegistry reg = new NameResolverRegistry();
    registry.register(
          public NameResolver newNameResolver(URI passedUri, NameResolver.Args passedArgs) {
        .isSameInstanceAs(nr);
      fail("Should throw");
    reg.deregister(p1);
    NameResolverProvider p2 = new BaseProvider(true, 5);
    assertThat(registry.asFactory().newNameResolver(Uri.create("other:///0.0.0.0:80"), args))
        new BaseProvider(true, 4, "other") {
  }
        new BaseProvider(true, 4, uri.getScheme()) {
  }
    assertThat(reg.providers()).isEmpty();
    final NameResolver nr = new DummyNameResolver();
  @Test
          }
      return scheme == null ? "scheme" + getClass().getSimpleName() : scheme;
    URI uri = javaNetUri;
  private final NameResolver.Args args = NameResolver.Args.newBuilder()

    registry.register(
    }
 * See the License for the specific language governing permissions and
      this.priority = priority;
    NameResolver.Factory factory = new NameResolverRegistry().asFactory();

}
      throw new UnsupportedOperationException();
        });

    NameResolverRegistry reg = new NameResolverRegistry();
import static org.junit.Assert.fail;
        });
    NameResolverProvider p1 = new BaseProvider(true, 5);
 * distributed under the License is distributed on an "AS IS" BASIS,
    public BaseProvider(boolean isAvailable, int priority) {
    NameResolverProvider p2 = new BaseProvider(true, 3);

        });
      throw new UnsupportedOperationException();
    assertThat(registry.asFactory().newNameResolver(uri, args)).isNull();
        .isEqualTo("dns");
import io.grpc.NameResolver.ServiceConfigParser;
    assertThat(factory.newNameResolver(javaNetUri, args)).isNull();
    }
    NameResolverRegistry registry = new NameResolverRegistry();
      .build();
    assertThat(registry.asFactory().newNameResolver(uri, args)).isNull();
    Uri uri = ioGrpcUri;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    public void shutdown() {
        });

  private static class DummyNameResolver extends NameResolver {
          @Override
    assertThat(registry.asFactory().newNameResolver(ioGrpcUri, args)).isNull();
import static org.mockito.Mockito.mock;
/** Unit tests for {@link NameResolverRegistry}. */
    NameResolverRegistry registry = new NameResolverRegistry();
import static com.google.common.truth.Truth.assertThat;
public class NameResolverRegistryTest {
        new BaseProvider(true, 5, uri.getScheme()) {
    @Override
          public NameResolver newNameResolver(URI passedUri, NameResolver.Args passedArgs) {
  @Test
          }
    assertThat(registry.asFactory().getDefaultScheme()).isEqualTo("dns");
    @Override
    }
    assertThat(NameResolverRegistry.getDefaultRegistry().asFactory().getDefaultScheme())
    registry.register(

    }
      .setChannelLogger(mock(ChannelLogger.class))
            return nr;
    }
          public NameResolver newNameResolver(Uri passedUri, NameResolver.Args passedArgs) {
    reg.register(p4);

  private final URI javaNetUri = URI.create("dns:///localhost");
      }
    URI uri = javaNetUri;
    reg.deregister(p2);
  public void deregister() {
  @Test

  public void baseProviders() {
          }
        });
        new BaseProvider(true, 5, uri.getScheme()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
          public NameResolver newNameResolver(URI passedUri, NameResolver.Args passedArgs) {
  @Test
    private final int priority;
          public NameResolver newNameResolver(Uri passedUri, NameResolver.Args passedArgs) {
    protected boolean isAvailable() {
    registry.register(

    assertThat(registry.asFactory().newNameResolver(uri, args)).isNull();
  public void getDefaultScheme_noProvider() {

          }
import io.grpc.internal.DnsNameResolverProvider;
    @Override
    assertThat(registry.asFactory().newNameResolver(URI.create("OTHER:///0.0.0.0:80"), args))
    reg.register(p2);
    assertThat(registry.asFactory().getDefaultScheme()).isEqualTo(uri.getScheme());
  @Test
    final NameResolver nr = new DummyNameResolver();
    registry.register(
            return nr;
  }
          @Override
        .isSameInstanceAs(nr);
    fail("DnsNameResolverProvider not registered");
    assertThat(reg.providers().get(sameScheme)).isSameInstanceAs(p1);
          @Override
    reg.register(p1);
      throw new UnsupportedOperationException();
    registry.register(
 * Unless required by applicable law or agreed to in writing, software
    assertThat(registry.asFactory().getDefaultScheme()).isEqualTo(uri.getScheme());
          @Override
  }
          @Override
        new BaseProvider(true, 5, ioGrpcUri.getScheme()) {
