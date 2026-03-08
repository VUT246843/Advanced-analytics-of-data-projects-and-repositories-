    FakeNameResolverProvider nameResolverProvider = new FakeNameResolverProvider(expectedScheme);

      // expected
  public void validIpv4UriTarget() throws Exception {
      // expected
 *
    try {
      if (expectedScheme.equals(targetUri.getScheme())) {
      }

  public void validUriTarget() throws Exception {
    testValidTarget("dns:///%5B::1%5D:1234", "dns:///%5B::1%5D:1234",

    }
    FakeNameResolver(URI uri) {
  @Test

  }
    testValidTarget("dns://8.8.8.8/host#section[1]",
  public void validSquareBracketsInRfc2396UriFragment() throws Exception {
      fail("Should fail");
      assertThat(e).hasMessageThat().isEqualTo(
      return 5;

    public String getDefaultScheme() {
  private static NameResolverRegistry getTestRegistry(String expectedScheme) {
          "foo.googleapis.com:8080", nameResolverRegistry);
    FakeNameResolverProvider(String expectedScheme) {
        "dns://8.8.8.8/host#section[1]",
    testValidTarget("scheme:///foo.googleapis.com:8080", "scheme:///foo.googleapis.com:8080",
    assertThat(resolved.targetUri).isEqualTo(wrap(expectedUri));
    }
              "testscheme:///foo.googleapis.com:8080", nameResolverRegistry)
    nameResolverRegistry.register(nameResolverProvider);

 * See the License for the specific language governing permissions and
          ManagedChannelImplBuilder.getNameResolverProvider(target, nameResolverRegistry);
    }
        ManagedChannelImplBuilder.getNameResolverProvider(target, nameResolverRegistry);
  }
  private static class FakeNameResolverProvider extends NameResolverProvider {
  @Test

        new URI("defaultscheme", "", "//target", null));
    testValidTarget("dns:///127.0.0.1:1234", "dns:///127.0.0.1:1234",
public class ManagedChannelImplGetNameResolverTest {
  public void invalidIpv6UriTarget() throws Exception {
    NameResolverRegistry nameResolverRegistry = getTestRegistry("dns");
import org.junit.runner.RunWith;
    final String expectedScheme;
    testValidTarget("[::1]:1234", "defaultscheme:///%5B::1%5D:1234",

        new URI("defaultscheme", "", "/[valid]", null));
 *
  }
  @Test
    NameResolverRegistry nameResolverRegistry = getTestRegistry("testscheme");
    testInvalidTarget("dns:///[::1]:1234");
 *     http://www.apache.org/licenses/LICENSE-2.0
    testValidTarget("dns://8.8.8.8/host?section=[1]",
 */
        new URI("defaultscheme", "", "/[::1]:1234", null));
  public void validTargetWithInvalidDnsName() throws Exception {
    } catch (IllegalArgumentException e) {
  }
        new URI("dns", "[::1%eth0]:53", "/host", null, null));
  }
    try {
    final URI uri;
    protected boolean isAvailable() {
        new URI("dns", "", "/[::1]:1234", null));
    } catch (IllegalArgumentException e) {
  @Test
      return expectedScheme;
  public void validIpv6UriTarget() throws Exception {
    }
package io.grpc.internal;
  }
    testValidTarget("/target", "defaultscheme:////target",
import static io.grpc.internal.UriWrapper.wrap;
  private static class CustomSocketAddress extends SocketAddress {}
  @Test
        new URI("scheme", "", "/foo.googleapis.com:8080", null));
  @Test

  @Test
  @Test
      return uri.getAuthority();
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();

import org.junit.Test;
    }

      this.expectedScheme = expectedScheme;
  public void validIpv6UriWithJavaNetUriScopeName() throws Exception {
    NameResolverRegistry nameResolverRegistry = getTestRegistry(expectedUri.getScheme());
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {

    @Override public void start(final Listener2 listener) {}
  public void validTargetStartingWithSlash() throws Exception {
import org.junit.runners.JUnit4;

        new URI("dns", "8.8.8.8", "/host", "section=[1]", null));


  @Test
import java.net.URI;

  @Test
  public void validIpv4AuthorityTarget() throws Exception {
  public void invalidUriTarget() {
import static org.junit.Assert.fail;
  public void validTargetNoProvider() {
 * limitations under the License.
 * you may not use this file except in compliance with the License.
  @Test
  }
  }
 * You may obtain a copy of the License at
    testInvalidTarget("defaultscheme:///[invalid]");

      ManagedChannelImplBuilder.getNameResolverProvider(
    } catch (IllegalArgumentException e) {
      FakeNameResolverProvider nameResolverProvider = (FakeNameResolverProvider) resolved.provider;

  }
    @Override
  }

  }
import io.grpc.NameResolverProvider;
        return new FakeNameResolver(targetUri);
    try {
  private void testValidTarget(String target, String expectedUriString, URI expectedUri) {
  public void validAuthorityTarget() throws Exception {
import static com.google.common.truth.Truth.assertThat;
    return nameResolverRegistry;
@RunWith(JUnit4.class)
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
  }
          .checkAddressTypes(Collections.singleton(CustomSocketAddress.class));

/*
              + "'testscheme:///foo.googleapis.com:8080' not supported by transport");
    @Override public String getServiceAuthority() {
    @Override

import java.net.SocketAddress;
    testValidTarget("foo.googleapis.com:8080", "defaultscheme:///foo.googleapis.com:8080",

        new URI("defaultscheme", "", "/foo.googleapis.com:8080", null));


        new URI("dns", "8.8.8.8", "/host", null, "section[1]"));
  public void validTargetProviderAddrTypesNotSupported() {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,

    testValidTarget("[valid]", "defaultscheme:///%5Bvalid%5D",
    assertThat(resolved.targetUri.toString()).isEqualTo(expectedUriString);
  @Test

/** Unit tests for ManagedChannelImplBuilder#getNameResolverProvider(). */
import io.grpc.NameResolverRegistry;
    }
    ManagedChannelImplBuilder.ResolvedNameResolver resolved =
    }
 * Copyright 2015 The gRPC Authors
    testValidTarget("dns://[::1%eth0]:53/host",
          "Address types of NameResolver 'testscheme' for "
  @Test


      ManagedChannelImplBuilder.ResolvedNameResolver resolved =
    testValidTarget("127.0.0.1:1234", "defaultscheme:///127.0.0.1:1234",
  public void validSquareBracketsInRfc2396UriQuery() throws Exception {
  @Test
      return true;
  }
  }
  }
    }

import java.util.Collections;
      ManagedChannelImplBuilder.getNameResolverProvider(
        "dns://8.8.8.8/host?section=[1]",
}

      this.uri = uri;
  @Test
  }
import io.grpc.NameResolver;
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(resolved.provider).isInstanceOf(FakeNameResolverProvider.class);
  }
        new URI("defaultscheme", "", "/127.0.0.1:1234", null));
  public void validIpv6AuthorityTarget() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    @Override
  }
 *

        new URI("dns", "", "/127.0.0.1:1234", null));
    @Override

  private static class FakeNameResolver extends NameResolver {

  private void testInvalidTarget(String target) {
    }
      fail("Should have failed, but got resolver provider " + nameResolverProvider);

  }
    protected int priority() {
      return null;
        "dns://[::1%eth0]:53/host",

    @Override public void shutdown() {}
 * Unless required by applicable law or agreed to in writing, software
      fail("Should fail");
