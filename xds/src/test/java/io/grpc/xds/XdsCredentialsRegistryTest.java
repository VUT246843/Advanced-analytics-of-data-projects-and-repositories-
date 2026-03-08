

    } catch (IllegalArgumentException e) {
import static com.google.common.truth.Truth.assertThat;
 */
      return config;
  }
    }

 * limitations under the License.
  @Test
 *
      throw new UnsupportedOperationException();
        @Override
    XdsCredentialsRegistry reg = new XdsCredentialsRegistry();
public class XdsCredentialsRegistryTest {
import io.grpc.xds.XdsCredentialsRegistry;
          return new SampleChannelCredentials(config);
  @Test
          return null;
        }
/*
  }
    private final boolean isAvailable;
  }
    reg.register(p3);
            XdsCredentialsRegistry.getDefaultRegistry().providers();
    SampleChannelCredentials(Map<String, ?> config) {
  @Test
    XdsCredentialsProvider p1 = new BaseCredsProvider(true, 5, credsName);
    public int priority() {
      return priority;
      this.priority = priority;
    assertThat(registry.getProvider(credsName1).newChannelCredentials(null)).isNull();
    XdsCredentialsRegistry registry = new XdsCredentialsRegistry();
        public ChannelCredentials newChannelCredentials(Map<String, ?> config) {

    String credsName = "sampleCredsName";
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ImmutableMap<String, String> sampleConfig = ImmutableMap.of("a", "b");
  }

import java.util.Map;
      });
    reg.deregister(p1);
  public void deregister() {
    XdsCredentialsRegistry reg = new XdsCredentialsRegistry();
        @Override
      this.isAvailable = isAvailable;
    XdsCredentialsRegistry reg = new XdsCredentialsRegistry();
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(registry.getProvider(credsName2).getName()).isEqualTo(credsName2);
    XdsCredentialsProvider p3 = new BaseCredsProvider(true, 5, credsName);
 *
 * Unless required by applicable law or agreed to in writing, software
    Map<String, XdsCredentialsProvider> providers =
        public ChannelCredentials newChannelCredentials(Map<String, ?> config) {
    reg.register(p3);

import com.google.common.collect.ImmutableMap;
    List<Class<?>> classes = XdsCredentialsRegistry.getHardCodedClasses();
  public void register_unavailableProviderThrows() {
import static org.junit.Assert.assertEquals;
      reg.register(new BaseCredsProvider(false, 5, "creds"));
import org.junit.runners.JUnit4;
/** Unit tests for {@link XdsCredentialsRegistry}. */
  @Test
import static org.junit.Assert.assertSame;
    XdsCredentialsProvider p5 = new BaseCredsProvider(true, 8, credsName);

    }
import io.grpc.xds.XdsCredentialsProvider;
      assertThat(e).hasMessageThat().contains("name");
    }
    }
        new BaseCredsProvider(true, 5, credsName) {
        new BaseCredsProvider(true, 7, credsName2) {
    String credsName = "sampleCredsName";
    ChannelCredentials creds = registry.providers().get(credsName)
    }
    XdsCredentialsProvider p2 = new BaseCredsProvider(true, 5, credsName);
    public ChannelCredentials withoutBearerTokens() {
        public ChannelCredentials newChannelCredentials(Map<String, ?> config) {

 *
import static org.junit.Assert.fail;
    @Override
    XdsCredentialsRegistry registry = new XdsCredentialsRegistry();
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
        .newChannelCredentials(sampleConfig);
        GoogleDefaultXdsCredentialsProvider.class,
        .isEqualTo(TlsXdsCredentialsProvider.class);
    public BaseCredsProvider(boolean isAvailable, int priority, String name) {
import java.util.List;
}
  public void getProvider_null() {
        InsecureXdsCredentialsProvider.class,
      });
    XdsCredentialsProvider p1 = new BaseCredsProvider(true, 5, credsName);
    reg.register(p2);
    @Override
 * you may not use this file except in compliance with the License.

    registry.register(
  public void provider_sorted() {
        @Override
  private static class SampleChannelCredentials extends ChannelCredentials {
  }
  public void getClassesViaHardcoded_classesPresent() throws Exception {
import io.grpc.xds.internal.InsecureXdsCredentialsProvider;
  @Test


    }
    private final String name;
    assertThat(reg.getProvider(credsName)).isSameInstanceAs(p3);
      this.config = config;
  }
    assertThat(registry.getProvider(credsName1).getName()).isEqualTo(credsName1);
    reg.register(p5);
      fail("Should throw");
    registry.register(
        }
 * You may obtain a copy of the License at
    XdsCredentialsProvider p3 = new BaseCredsProvider(true, 8, credsName);

    String credsName2 = "sampleCreds2";
        }
      return isAvailable;

    assertThat(reg.getProvider(credsName)).isSameInstanceAs(p1);
    assertThat(providers.get("tls").getClass())
    @Override
    XdsCredentialsProvider p2 = new BaseCredsProvider(true, 3, credsName);
      this.name = name;
    } catch (NullPointerException e) {

  public void channelCredentials_multiSuccessful() {
    assertThat(registry.getProvider(credsName2).newChannelCredentials(null)).isNotNull();
        new BaseCredsProvider(true, 5, credsName1) {
@RunWith(JUnit4.class)
      return this;
      assertThat(e).hasMessageThat().contains("isAvailable() returned false");
    assertThat(reg.getProvider(credsName)).isSameInstanceAs(p3);
          return new SampleChannelCredentials(config);
    reg.register(p2);
  public void channelCredentials_successful() {
        .isEqualTo(GoogleDefaultXdsCredentialsProvider.class);
import io.grpc.ChannelCredentials;

    protected String getName() {
    private final int priority;
  @Test

 * Copyright 2022 The gRPC Authors
  }
    }
      });
        TlsXdsCredentialsProvider.class);
  }

import org.junit.Test;
    public ChannelCredentials newChannelCredentials(Map<String, ?> config) {
    assertThat(classes).containsExactly(
    public Map<String, ?> getConfig() {
import io.grpc.xds.internal.TlsXdsCredentialsProvider;
    assertEquals(sampleConfig, ((SampleChannelCredentials)creds).getConfig());


    public boolean isAvailable() {
      XdsCredentialsRegistry.getDefaultRegistry().getProvider(null);
    try {
    private final Map<String, ?> config;

    @Override
 * See the License for the specific language governing permissions and
    assertThat(providers.get("google_default").getClass())
    try {
    reg.register(p4);

  public void defaultRegistry_providers() {
import io.grpc.xds.internal.GoogleDefaultXdsCredentialsProvider;

    assertThat(providers).hasSize(3);
    reg.deregister(p2);
      return name;
    String credsName = "sampleCredsName";
    @Override
    String credsName1 = "sampleCreds1";
    assertThat(reg.providers()).isEmpty();

      fail("Should throw");

import org.junit.runner.RunWith;
    XdsCredentialsProvider p4 = new BaseCredsProvider(true, 3, credsName);
  }
    registry.register(
    assertThat(reg.getProvider(credsName)).isSameInstanceAs(p1);
    }

    }

  }
    assertSame(SampleChannelCredentials.class, creds.getClass());

 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.xds;
  private static class BaseCredsProvider extends XdsCredentialsProvider {
    reg.register(p1);
    reg.register(p1);
  @Test
    }
    assertThat(providers.get("insecure").getClass())
        .isEqualTo(InsecureXdsCredentialsProvider.class);

