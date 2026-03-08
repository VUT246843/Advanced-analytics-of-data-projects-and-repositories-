
 * You may obtain a copy of the License at
  }

    try {
    class MockChannelBuilder extends ForwardingChannelBuilder2<MockChannelBuilder> {
    ManagedChannelRegistry registry = new ManagedChannelRegistry();
      throw new UnsupportedOperationException();
    assertThat(
  }
    registry.register(new ErrorProvider());
      public NewChannelBuilderResult newChannelBuilder(
      return null;
      @Override
    }
    registry.register(new BaseProvider(true, 4) {
    return Arrays.asList(new Object[][] {{true}, {false}});
    @Override

 * Licensed under the Apache License, Version 2.0 (the "License");
    public String getDefaultScheme() {
    class SocketAddress2 extends SocketAddress {
      public NewChannelBuilderResult newChannelBuilder(
    protected boolean isAvailable() {
 * Copyright 2020 The gRPC Authors
      @Override
        return Collections.singleton(SocketAddress1.class);



    try {
    class SocketAddress1 extends SocketAddress {

        return NewChannelBuilderResult.channelBuilder(mcb);
    } catch (ManagedChannelRegistry.ProviderNotFoundException ex) {

    private final String defaultScheme;
    }
      @Override

      }
    });
      public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {

              String passedTarget, ChannelCredentials passedCreds) {

  }
    ManagedChannelRegistry registry = new ManagedChannelRegistry();
              String passedTarget, ChannelCredentials passedCreds) {
    class MockChannelBuilder extends ForwardingChannelBuilder2<MockChannelBuilder> {
    assertThat(reg.providers()).containsExactly(p1, p2, p3).inOrder();
import org.junit.runners.Parameterized.Parameters;
 * distributed under the License is distributed on an "AS IS" BASIS,
      reg.register(new BaseProvider(false, 5));
    class SocketAddress1 extends SocketAddress {
      @Override
      ErrorProvider() {
import java.util.Collection;
          String passedTarget, ChannelCredentials passedCreds) {
      registry.newChannelBuilder(nameResolverRegistry, "sc1:" + target, creds);
    reg.register(p2);

    registry.register(new BaseProvider(true, 5) {
    registry.register(new BaseProvider(true, 4) {
    });
        fail("Should not be called");
          String passedTarget, ChannelCredentials passedCreds) {
      }
  public void provider_sorted() {
        return Collections.emptySet();
        return Collections.singleton(SocketAddress1.class);

      }
    protected ManagedChannelBuilder<?> builderForAddress(String name, int port) {
  }
    protected int priority() {
    });
    class SocketAddress1 extends SocketAddress {
      }
        mcb);
    });
    reg.register(p3);
    protected int priority() {
      this.isAvailable = isAvailable;
      assertThat(ex).hasMessageThat().contains(errorString);
    final ManagedChannelBuilder<?> mcb = new MockChannelBuilder();
    ManagedChannelProvider p1 = new BaseProvider(true, 5);
      }
      fail("Should throw");
    protected ManagedChannelBuilder<?> builderForTarget(String target) {
    ManagedChannelRegistry registry = new ManagedChannelRegistry();
    }
    public BaseNameResolverProvider(boolean isAvailable, int priority, String defaultScheme) {
    assertThat(registry.newChannelBuilder(target, creds)).isSameInstanceAs(mcb);
      throw new UnsupportedOperationException();
    reg.register(p1);

    }


      }

        mcb);
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
      assertThat(ex).hasMessageThat().contains("SocketAddress1");
    ManagedChannelProvider p3 = new BaseProvider(true, 8);
      public NewChannelBuilderResult newChannelBuilder(
  public void setUp() {
    ManagedChannelProvider p4 = new BaseProvider(true, 3);
    class SocketAddress2 extends SocketAddress {
  @Test

    assertThat(
    assertThat(
    nameResolverRegistry.register(new BaseNameResolverProvider(true, 5, "sc1") {
      @Override
    ManagedChannelRegistry reg = new ManagedChannelRegistry();
        super(true, 5);
      public NewChannelBuilderResult newChannelBuilder(
      }

        return NewChannelBuilderResult.channelBuilder(mcb);
  @Test
    @Override

      fail("expected exception");
    }
        throw new AssertionError();
    reg.register(p1);
  @Rule public final FlagResetRule flagResetRule = new FlagResetRule();

  @Before
 */

      }

      @Override
      }
        throw new UnsupportedOperationException();
import static org.junit.Assert.fail;

      @Override
    }
import java.net.URI;
import java.net.InetSocketAddress;
    registry.register(new BaseProvider(true, 3) {
        return Collections.singleton(SocketAddress2.class);
        fail("Should not be called");
    });
    assertThat(registry.newChannelBuilder(nameResolverRegistry, target, creds)).isSameInstanceAs(
        mcb);
      public NewChannelBuilderResult newChannelBuilder(
    }
      this.priority = priority;
        return Collections.singleton(SocketAddress1.class);
      assertThat(ex).hasMessageThat().contains("No functional channel service provider found");
    reg.register(p2);

      fail("expected exception");
    } catch (ManagedChannelRegistry.ProviderNotFoundException ex) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    });
    ManagedChannelRegistry registry = new ManagedChannelRegistry();
    try {
      throw new UnsupportedOperationException();
    try {
 *
  }


        throw new UnsupportedOperationException();
      return defaultScheme;
    }
    });
 * Unless required by applicable law or agreed to in writing, software

    final ManagedChannelBuilder<?> mcb = new MockChannelBuilder();
      assertThat(ex).hasMessageThat().contains("SocketAddress2");
    reg.deregister(p2);
      @Override


      }


  }
        return ImmutableSet.of(SocketAddress1.class, SocketAddress2.class);
          String passedTarget, ChannelCredentials passedCreds) {
        assertThat(passedCreds).isSameInstanceAs(creds);
  private static class BaseNameResolverProvider extends NameResolverProvider {
      @Override public ManagedChannelBuilder<?> delegate() {
    });
  public void newChannelBuilder_emptySet_asDefault() {


              String passedTarget, ChannelCredentials passedCreds) {
      @Override public ManagedChannelBuilder<?> delegate() {
    }
    class ErrorProvider extends BaseProvider {
      return priority;
    @Override

      @Override
      }
      }
import org.junit.Test;
      return isAvailable;
      @Override

    ManagedChannelRegistry registry = new ManagedChannelRegistry();
      @Override
        return Collections.singleton(SocketAddress1.class);
    });
    reg.register(p3);
    assertThat(reg.providers()).containsExactly(p1, p3).inOrder();
    registry.register(new BaseProvider(true, 5) {
      }
import org.junit.runners.Parameterized;
    flagResetRule.setFlagForTest(FeatureFlags::setRfc3986UrisEnabled, enableRfc3986UrisParam);

    });
    }
      @Override
/** Unit tests for {@link ManagedChannelRegistry}. */
        return Collections.singleton(SocketAddress1.class);
        throw new UnsupportedOperationException();
  @Test
    ManagedChannelRegistry reg = new ManagedChannelRegistry();
        return Collections.singleton(SocketAddress2.class);
 * you may not use this file except in compliance with the License.
      }
  public void newChannelBuilder_providerReturnsNonNull() {
    class MockChannelBuilder extends ForwardingChannelBuilder2<MockChannelBuilder> {
    ManagedChannelProvider p3 = new BaseProvider(true, 5);
      }
  @Test
      @Override
/*
    nameResolverRegistry.register(new BaseNameResolverProvider(true, 6, "sc2") {

        throw new UnsupportedOperationException();

    }
    private final boolean isAvailable;
      public NewChannelBuilderResult newChannelBuilder(
      public NewChannelBuilderResult newChannelBuilder(
    nameResolverRegistry.register(new BaseNameResolverProvider(true, 5, "sc1") {
    private final int priority;
    assertThat(reg.providers()).isEmpty();
      public NewChannelBuilderResult newChannelBuilder(
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
      }
      return isAvailable;
    ManagedChannelProvider p2 = new BaseProvider(true, 5);
        throw new AssertionError();
 * limitations under the License.
    class SocketAddress1 extends SocketAddress {
    @Override
        return NewChannelBuilderResult.error("dodging");

    } catch (IllegalArgumentException e) {
package io.grpc;
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
    } catch (ManagedChannelRegistry.ProviderNotFoundException ex) {
    }
  public static Iterable<Object[]> data() {
@RunWith(Parameterized.class)
import org.junit.runner.RunWith;
    reg.register(p5);
      @Override
      this.priority = priority;
    }
  public void newChannelBuilder_noSchemeUsesDefaultScheme() {
        registry.newChannelBuilder(nameResolverRegistry, "sc1:" + target, creds)).isSameInstanceAs(

    }
          String passedTarget, ChannelCredentials passedCreds) {
    ManagedChannelProvider p2 = new BaseProvider(true, 3);
        return NewChannelBuilderResult.channelBuilder(mcb);
        return NewChannelBuilderResult.error(errorString);
      }
    }
      @Override public ManagedChannelBuilder<?> delegate() {
    registry.register(new BaseProvider(true, 5) {
      this.isAvailable = isAvailable;

        fail("Should not be called");

import com.google.common.collect.ImmutableSet;
      registry.newChannelBuilder(target, creds);
  @Test
    private final int priority;
    }
    final ManagedChannelBuilder<?> mcb = new MockChannelBuilder();

        return NewChannelBuilderResult.channelBuilder(mcb);
      assertThat(ex).hasMessageThat().contains(ErrorProvider.class.getName());
      @Override

      public NewChannelBuilderResult newChannelBuilder(
    }
  }
  }
      registry.newChannelBuilder(target, creds);
  public void newChannelBuilder_usesScheme() {
      public NewChannelBuilderResult newChannelBuilder(
    ManagedChannelProvider p1 = new BaseProvider(true, 5);
  @Test
      @Override

      }
  public void newChannelBuilder_providerReturnsError() {
      assertThat(ex).hasMessageThat().contains("grpc-netty");
      fail("expected exception");
  @Test
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
      return priority;
  }
  }

        throw new AssertionError();
    registry.register(new BaseProvider(true, 4) {
  @Test
import org.junit.Before;
      public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
  @Parameters(name = "enableRfc3986UrisParam={0}")
    }
      @Override
public class ManagedChannelRegistryTest {
import java.net.SocketAddress;
    ManagedChannelRegistry reg = new ManagedChannelRegistry();
      assertThat(ex).hasMessageThat().contains("does not support 1 or more of");
      }
      @Override
    final ManagedChannelBuilder<?> mcb = new MockChannelBuilder();
  }

    });
  public void newChannelBuilder_unsupportedSocketAddressTypes() {
      }
    registry.register(new BaseProvider(true, 4) {
  @Test

      public NewChannelBuilderResult newChannelBuilder(
    ManagedChannelProvider p5 = new BaseProvider(true, 8);
    class MockChannelBuilder extends ForwardingChannelBuilder2<MockChannelBuilder> {
        assertThat(passedTarget).isSameInstanceAs(target);
      @Override
      @Override
  public void newChannelBuilder_badUri() {
  @Test
    }
        throw new AssertionError();
    assertThat(reg.providers()).containsExactly(p3, p5, p1, p2, p4).inOrder();
      }
      @Override public ManagedChannelBuilder<?> delegate() {
      }
  public void newChannelBuilder_noProvider() {
    protected boolean isAvailable() {
import static com.google.common.truth.Truth.assertThat;

    @Override
    @Override
    ManagedChannelRegistry registry = new ManagedChannelRegistry();
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
    });
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
  public void getProvider_noProvider() {
      this.defaultScheme = defaultScheme;
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
        registry.newChannelBuilder(nameResolverRegistry, ":testing123", creds)).isSameInstanceAs(
  @Test
      }

    });
          String passedTarget, ChannelCredentials passedCreds) {
import org.junit.runners.Parameterized.Parameter;
  };
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
    }
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
  }
        throw new AssertionError();
  private static class BaseProvider extends ManagedChannelProvider {
    reg.register(p4);
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {

    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
    @Override
    final ManagedChannelBuilder<?> mcb = new MockChannelBuilder();
      }
    }
    nameResolverRegistry.register(new BaseNameResolverProvider(true, 5, "sc1") {
    public ChannelCredentials withoutBearerTokens() {
              String passedTarget, ChannelCredentials passedCreds) {
      public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
      }
    @Override
    }
 * See the License for the specific language governing permissions and
      }
import java.util.Collections;

        throw new UnsupportedOperationException();
    }
  }
    registry.register(new BaseProvider(true, 4) {

      @Override
  private String target = "testing123";
    }
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
    final String errorString = "brisking";
    }
 *

    class MockChannelBuilder extends ForwardingChannelBuilder2<MockChannelBuilder> {
  }
      }
      assertThat(e).hasMessageThat().contains("isAvailable() returned false");

  private ChannelCredentials creds = new ChannelCredentials() {
      public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
    assertThat(new ManagedChannelRegistry().provider()).isNull();
    private final boolean isAvailable;
import org.junit.Rule;
    protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
    @Override
import io.grpc.FlagResetRule;
  public void deregister() {
        mcb);
}
  }
        fail("Should not be called");
      return Collections.singleton(InetSocketAddress.class);
              String passedTarget, ChannelCredentials passedCreds) {
    ManagedChannelRegistry registry = new ManagedChannelRegistry();

  @Test
        registry.newChannelBuilder(nameResolverRegistry, "sc1:" + target, creds)).isSameInstanceAs(
  @Parameter public boolean enableRfc3986UrisParam;
      }
    }
    });
      @Override public ManagedChannelBuilder<?> delegate() {
    public BaseProvider(boolean isAvailable, int priority) {
    ManagedChannelRegistry registry = new ManagedChannelRegistry();
      @Override
    registry.register(new BaseProvider(true, 4) {
 *
    @Override

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        return Collections.singleton(SocketAddress1.class);

    }
  }
    }
              String passedTarget, ChannelCredentials passedCreds) {
        fail("Should not be called");
      protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
import java.util.Arrays;
  public void register_unavailableProviderThrows() {
        return NewChannelBuilderResult.channelBuilder(mcb);
