      public List<String> resolveTxt(String host) throws Exception {
import org.mockito.junit.MockitoRule;
  }

 * Licensed under the Apache License, Version 2.0 (the "License");

import org.mockito.ArgumentMatchers;
import io.grpc.NameResolver.ServiceConfigParser;
        NameResolver.Args.newBuilder()
  public void setUp() {
        Iterables.getOnlyElement(result.getAttributes().get(GrpclbConstants.ATTR_LB_ADDRS));
  public void resolve_nullResourceResolver() throws Exception {
import org.junit.runners.JUnit4;

    resolver.setResourceResolver(mockResourceResolver);
import io.grpc.NameResolverRegistry;
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
    ResolutionResult result = resultCaptor.getValue();
    assertThat(result.getAttributes()).isEqualTo(Attributes.EMPTY);
    when(mockAddressResolver.resolveAddress(anyString())).thenThrow(new IOException("no addr"));
import java.io.IOException;
            new EquivalentAddressGroup(new InetSocketAddress(backendAddr, DEFAULT_PORT)));
    resolver.setAddressResolver(new AddressResolver() {
      @Override
    String lbName = "foo.example.com.";  // original name in SRV record
@RunWith(JUnit4.class)
    when(mockResourceResolver.resolveSrv(anyString()))
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
}
    when(mockAddressResolver.resolveAddress(anyString()))
import com.google.common.collect.Iterables;

  @Test
import static org.mockito.Mockito.mock;
    resolver.start(mockListener);
        .thenReturn(Collections.singletonList(lbAddr));
    assertThat(result.getServiceConfig()).isNull();
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
  }
      });
            .setProxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR)
    assertThat(resolvedBalancerAddr.getAttributes().get(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY))
        return Collections.emptyList();
      }
    assertThat(result.getAddressesOrError().getValue())
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
    assertThat(result.getServiceConfig()).isNull();
      @Override
    String lbName = "foo.example.com.";  // original name in SRV record

    InetAddress backendAddr = InetAddress.getByAddress(new byte[] {127, 0, 0, 0});
    InetAddress lbAddr = InetAddress.getByAddress(new byte[] {10, 1, 0, 0});
            .setDefaultPort(DEFAULT_PORT)
    when(mockAddressResolver.resolveAddress(hostName))
  private final FakeExecutorResource fakeExecutorResource = new FakeExecutorResource();
    resolver.setAddressResolver(mockAddressResolver);
        .thenReturn(
  @Test

    assertThat(fakeClock.runDueTasks()).isEqualTo(1);
 *
    verify(mockListener).onResult2(resultCaptor.capture());
    InetAddress lbAddr = InetAddress.getByAddress(new byte[] {10, 1, 0, 0});
 *     http://www.apache.org/licenses/LICENSE-2.0

import java.net.InetAddress;
import io.grpc.internal.DnsNameResolver.AddressResolver;
    Status errorStatus = resultCaptor.getValue().getAddressesOrError().getStatus();
  @Rule
    resolver.setAddressResolver(mockAddressResolver);
import io.grpc.ChannelLogger;
        .thenAnswer(new Answer<ConfigOrError>() {

    ResolutionResult result = resultCaptor.getValue();
    assertThat(registry.getProviderForScheme("dns").getClass().getName())
    assertThat(fakeClock.runDueTasks()).isEqualTo(1);
    assertThat(fakeClock.runDueTasks()).isEqualTo(1);
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
    assertThat(resolvedBalancerSockAddr.getPort()).isEqualTo(lbPort);
 * You may obtain a copy of the License at
/*
  }
    resolver.setResourceResolver(new ResourceResolver() {
            return ConfigOrError.fromConfig(args[0]);
import java.util.concurrent.Executor;

    int lbPort = 8080;
    resolver.setResourceResolver(resourceResolver);
 * you may not use this file except in compliance with the License.
    public Executor create() {
    verify(mockAddressResolver).resolveAddress(hostName);

    verify(mockResourceResolver).resolveSrv("_grpclb._tcp." + hostName);
    verify(mockListener).onResult2(resultCaptor.capture());
 * See the License for the specific language governing permissions and
    assertThat(errorStatus.getCause()).hasMessageThat().contains("no addr");
  private final class FakeExecutorResource implements Resource<Executor> {
public class GrpclbNameResolverTest {
        (InetSocketAddress) Iterables.getOnlyElement(

  @Test
    verify(mockResourceResolver).resolveTxt("_grpc_config." + hostName);
    ResolutionResult result = resultCaptor.getValue();
          throw new AssertionError(e);
    when(mockResourceResolver.resolveTxt(anyString()))
    NameResolver.Args args =
    assertThat(errorStatus.getCode()).isEqualTo(Code.UNAVAILABLE);
          }

    assertThat(resolvedBalancerSockAddr.getAddress()).isEqualTo(lbAddr);
    InetAddress backendAddr = InetAddress.getByAddress(new byte[] {127, 0, 0, 0});
            Iterables.getOnlyElement(result.getAddressesOrError().getValue()).getAddresses());

      }

    resolver.start(mockListener);
      new Thread.UncaughtExceptionHandler() {
    when(mockAddressResolver.resolveAddress(lbName))

        .thenReturn(Collections.singletonList(lbAddr));
    InetSocketAddress resolvedBackendAddr =
        @Override
            /* isAndroid */false);
import org.mockito.Captor;
    assertThat(result.getAttributes().get(GrpclbConstants.ATTR_LB_ADDRS)).isNull();
    });
    public void close(Executor instance) {}

import org.mockito.invocation.InvocationOnMock;
  public void resolve_nullResourceResolver_addressFailure() throws Exception {
            null, NAME, args, fakeExecutorResource, fakeClock.getStopwatchSupplier().get(),
  @Test
    assertThat(resolvedBalancerSockAddr.getPort()).isEqualTo(lbPort);
            Object[] args = invocation.getArguments();
 *
  private String hostName;
  }
          public ConfigOrError answer(InvocationOnMock invocation) {
import org.mockito.stubbing.Answer;
  public void resolve_addressAndBalancersLookupFail_neverLookupServiceConfig() throws Exception {
import org.junit.Before;
    SrvRecord srvRecord = new SrvRecord(lbName, 8080);
import java.net.UnknownHostException;
    verify(mockListener).onResult2(resultCaptor.capture());
            .build();
  private static final int DEFAULT_PORT = 887;
import org.mockito.junit.MockitoJUnit;
    @Override
    verify(mockResourceResolver).resolveSrv("_grpclb._tcp." + hostName);
        });
    @Override
        .containsExactly(
    assertThat(result.getServiceConfig().getConfig()).isNotNull();
    verify(mockResourceResolver).resolveSrv("_grpclb._tcp." + hostName);
 */
    ResourceResolver resourceResolver = null;
        (InetSocketAddress) Iterables.getOnlyElement(resolvedBalancerAddr.getAddresses());
    resolver.setAddressResolver(mockAddressResolver);
import org.junit.runner.RunWith;
  @Mock private NameResolver.Listener2 mockListener;
      public List<SrvRecord> resolveSrv(String host) throws Exception {
    resolver.setResourceResolver(resourceResolver);
          @Override
    assertThat(fakeClock.runDueTasks()).isEqualTo(1);
  }
  @Test
    when(mockResourceResolver.resolveSrv(anyString()))
        .thenThrow(new Exception("something like javax.naming.NamingException"));
    verify(mockResourceResolver).resolveSrv("_grpclb._tcp." + hostName);
            Collections.singletonList(
import org.junit.Test;
      }
        }
import java.util.List;
 * Copyright 2020 The gRPC Authors
import io.grpc.Attributes;
    resolver.start(mockListener);
        .thenReturn(Collections.singletonList(srvRecord));
    assertThat(result.getAttributes()).isEqualTo(Attributes.EMPTY);
  @Captor private ArgumentCaptor<ResolutionResult> resultCaptor;
            Iterables.getOnlyElement(result.getAddressesOrError().getValue()).getAddresses());
        return Collections.emptyList();
    when(mockResourceResolver.resolveSrv(anyString()))
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.internal.GrpcUtil;
  private static final String NAME = "foo.googleapis.com";
        .isEqualTo("foo.example.com");
    when(mockAddressResolver.resolveAddress(hostName))
  @Test
import io.grpc.NameResolver.ConfigOrError;

    resolver.setAddressResolver(mockAddressResolver);

 *

        .thenReturn(Collections.singletonList(srvRecord));
            .setChannelLogger(mock(ChannelLogger.class))
    int lbPort = 8080;
    resolver.setResourceResolver(mockResourceResolver);
  }
    assertThat(resolvedBackendAddr.getAddress()).isEqualTo(backendAddr);
import org.mockito.Mock;

        Iterables.getOnlyElement(result.getAttributes().get(GrpclbConstants.ATTR_LB_ADDRS));
    EquivalentAddressGroup resolvedBalancerAddr =
import io.grpc.NameResolver;
    assertThat(resolvedBackendAddr.getAddress()).isEqualTo(backendAddr);

    AddressResolver mockAddressResolver = mock(AddressResolver.class);
    verify(mockListener).onResult2(resultCaptor.capture());
  private GrpclbNameResolver resolver;
            .setServiceConfigParser(serviceConfigParser)
        return Collections.emptyList();
        .thenReturn(Collections.singletonList(backendAddr));
    EquivalentAddressGroup resolvedBalancerAddr =
    verify(mockResourceResolver, never()).resolveTxt("_grpc_config." + hostName);
        .thenReturn(Collections.<String>emptyList());
import org.mockito.ArgumentCaptor;
import io.grpc.Status.Code;
    resolver.setAddressResolver(mockAddressResolver);
  }
    resolver.setAddressResolver(mockAddressResolver);
import io.grpc.SynchronizationContext;
                "grpc_config=[{\"clientLanguage\": [\"java\"], \"serviceConfig\": {}}]"));

      return fakeClock.getScheduledExecutorService();
    resolver.setResourceResolver(mockResourceResolver);
        .isEqualTo("foo.example.com");
    when(mockResourceResolver.resolveTxt(anyString())).thenReturn(Collections.<String>emptyList());
  private final SynchronizationContext syncContext = new SynchronizationContext(
  public final MockitoRule mocks = MockitoJUnit.rule();
import io.grpc.internal.FakeClock;
import io.grpc.Status;
    ResolutionResult result = resultCaptor.getValue();
    assertThat(fakeClock.runDueTasks()).isEqualTo(1);
            .setSynchronizationContext(syncContext)
import io.grpc.internal.DnsNameResolver.SrvRecord;


    resolver =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    resolver.start(mockListener);
  public void resolve_addressFailure_stillLookUpBalancersAndServiceConfig() throws Exception {
    when(mockResourceResolver.resolveTxt(anyString()))
    verify(mockAddressResolver).resolveAddress(hostName);
import io.grpc.NameResolver.ResolutionResult;
    assertThat(result.getServiceConfig()).isNull();
import static com.google.common.truth.Truth.assertThat;
        .thenReturn(Collections.singletonList(backendAddr));
  @Test
        .thenThrow(new UnknownHostException("I really tried"));
import org.junit.Rule;
import io.grpc.EquivalentAddressGroup;

    Status errorStatus = resultCaptor.getValue().getAddressesOrError().getStatus();

import java.util.Collections;
import java.net.InetSocketAddress;
    assertThat(resolvedBalancerAddr.getAttributes().get(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY))
    assertThat(result.getAddressesOrError().getValue()).isEmpty();
import io.grpc.internal.SharedResourceHolder.Resource;
    resolver.setResourceResolver(mockResourceResolver);
import static org.mockito.Mockito.when;
        .thenReturn(Collections.singletonList(backendAddr));

  private final FakeClock fakeClock = new FakeClock();
    resolver.start(mockListener);
    InetAddress backendAddr = InetAddress.getByAddress(new byte[] {127, 0, 0, 0});
package io.grpc.grpclb;
        (InetSocketAddress) Iterables.getOnlyElement(resolvedBalancerAddr.getAddresses());

    assertThat(fakeClock.runDueTasks()).isEqualTo(1);
  public void provider_isRegistered() {
        .thenThrow(new Exception("something like javax.naming.NamingException"));
    InetSocketAddress resolvedBackendAddr =

    GrpclbNameResolver.setEnableTxt(true);
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
import static org.mockito.ArgumentMatchers.anyString;

  @Before
        .thenThrow(new UnknownHostException("I really tried"));
    assertThat(result.getAddressesOrError().getValue()).isEmpty();
        .thenThrow(new Exception("something like javax.naming.NamingException"));
  }

        new GrpclbNameResolver(
import static org.mockito.Mockito.never;
        public void uncaughtException(Thread t, Throwable e) {
    verify(mockAddressResolver).resolveAddress(hostName);
  }
    NameResolverRegistry registry = NameResolverRegistry.getDefaultRegistry();
    ResourceResolver resourceResolver = null;

    when(mockAddressResolver.resolveAddress(anyString()))
      public List<InetAddress> resolveAddress(String host) throws Exception {
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
    verify(mockListener).onResult2(resultCaptor.capture());
  @Test
  public void resolve_emptyResult() {
    assertThat(hostName).isEqualTo(NAME);

 * Unless required by applicable law or agreed to in writing, software

    assertThat(fakeClock.runDueTasks()).isEqualTo(1);

        (InetSocketAddress) Iterables.getOnlyElement(
    when(serviceConfigParser.parseServiceConfig(ArgumentMatchers.<String, Object>anyMap()))
    });
import static org.mockito.Mockito.verify;

  public void resolveAll_balancerLookupFails_stillLookUpServiceConfig() throws Exception {
    assertThat(resolvedBalancerSockAddr.getAddress()).isEqualTo(lbAddr);
        .isEqualTo("io.grpc.grpclb.SecretGrpclbNameResolverProvider$Provider");
    verify(mockResourceResolver).resolveTxt("_grpc_config." + hostName);
    when(mockResourceResolver.resolveSrv(anyString()))
    hostName = resolver.getHost();
 * limitations under the License.
    verify(mockResourceResolver).resolveTxt("_grpc_config." + hostName);
    lenient().when(mockResourceResolver.resolveTxt(anyString()))
    InetSocketAddress resolvedBalancerSockAddr =
    ResolutionResult result = resultCaptor.getValue();
    when(mockAddressResolver.resolveAddress(lbName))
    assertThat(errorStatus.getCode()).isEqualTo(Code.UNAVAILABLE);

    InetSocketAddress resolvedBalancerSockAddr =
  @Mock private ServiceConfigParser serviceConfigParser;
    ResourceResolver mockResourceResolver = mock(ResourceResolver.class);
    }
import io.grpc.internal.DnsNameResolver.ResourceResolver;
  }
    verify(mockAddressResolver).resolveAddress(hostName);
    verify(mockListener).onResult2(resultCaptor.capture());
    verify(mockListener).onResult2(resultCaptor.capture());

      @Override
import static org.mockito.Mockito.lenient;
  public void resolve_presentResourceResolver() throws Exception {
    resolver.start(mockListener);
    AddressResolver mockAddressResolver = mock(AddressResolver.class);
    resolver.start(mockListener);
/** Unit tests for {@link GrpclbNameResolver}. */
    when(mockAddressResolver.resolveAddress(hostName))
    SrvRecord srvRecord = new SrvRecord(lbName, 8080);
