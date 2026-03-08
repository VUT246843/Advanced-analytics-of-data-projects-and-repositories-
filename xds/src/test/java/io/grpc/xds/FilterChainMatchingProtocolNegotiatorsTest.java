            ImmutableList.of(),
    assertThat(sslSet.get()).isEqualTo(filterChain.sslContextProviderSupplier());
    EnvoyServerProtoData.DownstreamTlsContext tlsContext2 =
            ImmutableList.of(),
    // 10.2.2.0/24 doesn't match LOCAL_IP
  private static final HttpConnectionManager HTTP_CONNECTION_MANAGER = createRds("routing-config");
            EnvoyServerProtoData.ConnectionSourceType.ANY,
  public void destPrefixRange_moreSpecificWith2Wins()
    static FakeGrpcHttp2ConnectionHandler newHandler() {
    FilterChainMatchingHandler filterChainMatchingHandler =
            new HashMap<FilterChain, AtomicReference<ServerRoutingConfig>>(), null, noopConfig));
            tlsContextMatch, tlsContextManager);
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
    channel.runPendingTasks();
            ImmutableList.of(),
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);

    EnvoyServerProtoData.DownstreamTlsContext tlsContext1 =
            tlsContextManager);
            "");
            0,
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);

    EnvoyServerProtoData.DownstreamTlsContext tlsContextLessSpecific =
            ImmutableList.of(),
    EnvoyServerProtoData.FilterChain filterChainWithMismatch =

    assertThat(sslSet.get().getTlsContext())
            EnvoyServerProtoData.FilterChain.create(
                InetAddresses.forString(REMOTE_IP), 32)),
    EnvoyServerProtoData.FilterChainMatch filterChainMatch5 =
    public String getAuthority() {
  @Rule

    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            ImmutableList.of(),
                    filterChainLessSpecific, randomConfig("no-match")),
                InetAddresses.forString("10.4.2.0"), 24)),

      assertThat(sslSet.isDone()).isFalse();
        ImmutableMap.<Route, ServerInterceptor>of());
            "");
import java.util.HashMap;
            ImmutableList.of(),
    setupChannel("172.168.1.1", "172.168.2.2", 90, filterChainMatchingHandler);
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
      DefaultHttp2Connection conn = new DefaultHttp2Connection(/*server=*/ false);
    return new ChannelInboundHandlerAdapter() {
    pipeline.fireUserEventTriggered(event);
        EnvoyServerProtoData.FilterChainMatch.create(
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(),
    pipeline.fireUserEventTriggered(event);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
            ImmutableList.of(),
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
      DefaultHttp2ConnectionDecoder decoder =
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT4", "VA4");
      fail("expect exception!");
    EnvoyServerProtoData.DownstreamTlsContext defaultTlsContext =
            ImmutableList.of(),
    selectorManager.updateSelector(new FilterChainSelector(
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
    pipeline.fireUserEventTriggered(event);
    // gets selected
    EnvoyServerProtoData.FilterChain filterChainWithMatch = EnvoyServerProtoData.FilterChain.create(
    EnvoyServerProtoData.FilterChainMatch filterChainMatchWithMismatch =
   * Create 6 filterChains: - 1st filter chain has dest port & specific prefix range but is
            ImmutableList.of(),
  private static ChannelHandler captureAttrHandler(
  }
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);

            ImmutableList.of(),
    FilterChainMatchingHandler filterChainMatchingHandler =
                    "filter-chain-bar", filterChainMatchLessSpecific, HTTP_CONNECTION_MANAGER,
            ImmutableList.of(),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextWithDestPort =

    EnvoyServerProtoData.FilterChainMatch defaultFilterChainMatch =
  public void destPortFails_returnDefaultFilterChain() throws Exception {
    EnvoyServerProtoData.DownstreamTlsContext tlsContext2 =
    channelHandlerCtx = pipeline.context(filterChainMatchingHandler);
          throws Exception {
    FilterChainMatchingHandler filterChainMatchingHandler =
    EnvoyServerProtoData.FilterChainMatch filterChainMatchLessSpecific =
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
                EnvoyServerProtoData.CidrRange.create(
            ImmutableList.of(),
    selectorManager.updateSelector(new FilterChainSelector(
            ImmutableList.of(),
import io.grpc.xds.Filter.NamedFilterConfig;
            EnvoyServerProtoData.FilterChain.create(
            EnvoyServerProtoData.ConnectionSourceType.EXTERNAL,
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
            ImmutableMap.of(filterChainLessSpecific, randomConfig("no-match"),
                    tlsContextManager);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
            ImmutableList.of(),
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
    channel.runPendingTasks();
            ImmutableList.of(),
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    FilterChainMatchingHandler filterChainMatchingHandler =
import java.util.concurrent.atomic.AtomicReference;
    EnvoyServerProtoData.FilterChainMatch filterChainMatch2 =

                    tlsContextLessSpecific, tlsContextManager);
    EnvoyServerProtoData.FilterChainMatch filterChainMatchLessSpecific =
                    InetAddresses.forString("10.1.2.0"), 30)),
    channel.runPendingTasks();
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
  public void destPrefixRangeMatch() throws Exception {
        EnvoyServerProtoData.FilterChainMatch.create(
                    tlsContextLessSpecific, tlsContextManager);
                EnvoyServerProtoData.CidrRange.create(
        "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER,
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
                InetAddresses.forString("10.4.2.2"), 31)),
            EnvoyServerProtoData.ConnectionSourceType.ANY,
import org.mockito.junit.MockitoJUnit;
            ImmutableList.of("managed-mtls", "h2") /* applicationProtocol */,
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
    FilterChainMatchingHandler filterChainMatchingHandler =
            ChannelPromise channelUnused,

            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
    assertThat(channelHandlerCtx).isNotNull();
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");

            ImmutableList.of(),
            EnvoyServerProtoData.FilterChain.create(
    selectorManager.updateSelector(new FilterChainSelector(
    pipeline = channel.pipeline();

            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
    EnvoyServerProtoData.FilterChainMatch filterChainMatchMoreSpecific =
    selectorManager.updateSelector(new FilterChainSelector(
import io.netty.channel.ChannelPipeline;
                    "filter-chain-foo", filterChainMatchWithDestPort, HTTP_CONNECTION_MANAGER,
          public SocketAddress remoteAddress() {
import java.util.Collections;
                    .getDefaultInstance());
            ImmutableList.of(),

            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "ROOTCA");
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
    // next 5 use prefix range: 4 with prefixLen of 30 and last one with 29
                    "filter-chain-bar", filterChainMatchMoreSpecific, HTTP_CONNECTION_MANAGER,
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
    assertThat(sslSet.get()).isEqualTo(
          + "should not be possible as ClientXdsClient validated the chains for uniqueness.");
    pipeline.fireUserEventTriggered(event);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");

                    filterChainLessSpecific, randomConfig("no-match")),
                InetAddresses.forString("10.2.2.0"), 24)),


  private FilterChainSelectorManager selectorManager = new FilterChainSelectorManager();
    EnvoyServerProtoData.FilterChain filterChainWithMatch = EnvoyServerProtoData.FilterChain.create(
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
            ImmutableList.of(),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
        EnvoyServerProtoData.FilterChainMatch.create(
                InetAddresses.forString("10.4.2.0"), 24)),
            "filter-chain-3", filterChainMatch3, HTTP_CONNECTION_MANAGER, tlsContext3,
            "");
        "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
        "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
import io.grpc.xds.EnvoyServerProtoData.FilterChain;
            ImmutableList.of() /* sourcePrefixRanges */,
            EnvoyServerProtoData.FilterChain.create(
            0,
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
            0 /* destinationPort */,
            "");
    assertThat(sslSet.get()).isEqualTo(filterChainWithMatch.sslContextProviderSupplier());
    EnvoyServerProtoData.FilterChain filterChainWithDestPort =
    channel.runPendingTasks();
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
            ImmutableList.of(),
    FilterChainMatchingHandler filterChainMatchingHandler =
          ImmutableMap.<Route, ServerInterceptor>of()));
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT6", "VA6");
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            defaultFilterChain.sslContextProviderSupplier(), noopConfig));
            ImmutableList.of(),
            ImmutableMap.of(filterChainLessSpecific, randomConfig("no-match"),
                InetAddresses.forString("FE80:0:0:0:0:0:0:0"), 60)),
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
import java.net.SocketAddress;
    pipeline.addLast(matchingHandler);
import io.netty.handler.codec.http2.DefaultHttp2Connection;
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
import org.junit.After;
                EnvoyServerProtoData.CidrRange.create(
            tlsContextManager);
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(defaultTlsContext);
import org.junit.runners.JUnit4;
    FilterChainMatchingHandler filterChainMatchingHandler =


    selectorManager.updateSelector(new FilterChainSelector(

            ImmutableList.of() /* sourcePorts */,
    EnvoyServerProtoData.FilterChainMatch filterChainMatch6 =
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMatch);
            new HashMap<FilterChain, AtomicReference<ServerRoutingConfig>>(), null, noopConfig));
            ImmutableMap.of(filterChainMoreSpecificWith2, noopConfig,


                    InetAddresses.forString("10.1.2.0"), 30)),
            ImmutableList.of(),
        EnvoyServerProtoData.FilterChainMatch.create(
            EnvoyServerProtoData.FilterChain.create(
            EnvoyServerProtoData.ConnectionSourceType.ANY,

            mock(TlsContextManager.class));
            ImmutableList.of(),
  @Test
      @Override
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
            ImmutableMap.of(filterChainLessSpecific, randomConfig("no-match"),
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(
            ImmutableList.of(),
  }
            ImmutableList.of("managed-mtls"),
    ChannelHandler next = new ChannelInboundHandlerAdapter() {
            .getTlsCertificateProviderInstance()
                    tlsContextMismatch, tlsContextManager);

            0,
            ImmutableList.of(),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMoreSpecific =
        "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
            tlsContextManager);
            ImmutableList.of(),
          EnvoyServerProtoData.ConnectionSourceType.ANY,
    channel.runPendingTasks();
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    pipeline.fireUserEventTriggered(event);
                EnvoyServerProtoData.CidrRange.create(
            "filter-chain-foo", filterChainMatch, HTTP_CONNECTION_MANAGER, tlsContext,
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    map.put(filterChain6, randomConfig("6"));
                InetAddresses.forString("10.1.2.0"), 29)),
import io.netty.channel.ChannelHandler;
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
 * limitations under the License.

            ImmutableList.of(),
            tlsContextManager);
  public void destPrefixRangeIpv6_moreSpecificWins()
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("no-match")));
        EnvoyServerProtoData.FilterChainMatch.create(
    channel.runPendingTasks();
            ImmutableList.of(),
            tlsContextManager);
    EnvoyServerProtoData.DownstreamTlsContext tlsContext3 =
  public final MockitoRule mocks = MockitoJUnit.rule();
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
  public void tearDown() {
    assertThat(sslSet.get().getTlsContext().getCommonTlsContext()
            ImmutableList.of(),
  private static final class FakeGrpcHttp2ConnectionHandler extends GrpcHttp2ConnectionHandler {
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
    EnvoyServerProtoData.DownstreamTlsContext tlsContextLessSpecific =
            "filter-chain-foo", filterChainMatchWithMatch, HTTP_CONNECTION_MANAGER, tlsContextMatch,

    EnvoyServerProtoData.FilterChain filterChainMoreSpecific =
        EnvoyServerProtoData.FilterChainMatch.create(
            "filter-chain-bar", filterChainMatch2, HTTP_CONNECTION_MANAGER, tlsContext2,
      return new FakeGrpcHttp2ConnectionHandler(
    assertThat(sslSet.get()).isEqualTo(filterChainMoreSpecific.sslContextProviderSupplier());
  @Test
            tlsContextManager);
    EnvoyServerProtoData.FilterChainMatch filterChainMatchLessSpecific =
        EnvoyServerProtoData.FilterChainMatch.create(
            "");
            ImmutableList.of(),
    assertThat(sslSet.get()).isEqualTo(filterChainSourcePortMatch.sslContextProviderSupplier());
    }
        tlsContextManager);
    EnvoyServerProtoData.FilterChain filterChainMoreSpecific =
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT3", "ROOTCA");
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
            ImmutableList.of(),
  private final AtomicReference<ServerRoutingConfig> noopConfig = new AtomicReference<>(
    EnvoyServerProtoData.FilterChainMatch filterChainMatchMoreSpecific =
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
  public void filterSelectorChange_drainsConnection() {
    EnvoyServerProtoData.FilterChainMatch filterChainMatchWithMatch =
            "");
    selectorManager.updateSelector(new FilterChainSelector(
            EnvoyServerProtoData.FilterChain.create(
    ChannelHandler next = new ChannelInboundHandlerAdapter();
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
        ProtocolNegotiationEvent e = (ProtocolNegotiationEvent)evt;

            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
  final SettableFuture<AtomicReference<ServerRoutingConfig>> routingSettable =
    channel.runPendingTasks();
  public void destPrefixRange_emptyListLessSpecific()
            "");
            0,
            ImmutableList.of(),
          ImmutableList.of(),
            ImmutableList.of(),
    setupChannel("172.168.1.1", "172.168.2.2", 90, filterChainMatchingHandler);
            "");

            "");
            "");
    pipeline.fireUserEventTriggered(event);

    EnvoyServerProtoData.FilterChain filterChainLessSpecific =
            EnvoyServerProtoData.ConnectionSourceType.ANY,
                    "filter-chain-bar", filterChainMatchMoreSpecific, HTTP_CONNECTION_MANAGER,
            tlsContextForDefaultFilterChain, tlsContextManager);
      ServerRoutingConfig.create(ImmutableList.<VirtualHost>of(),
    channel.runPendingTasks();
  private ChannelPipeline pipeline;
      channel.checkException();
    channel.runPendingTasks();
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            tlsContextManager);
            "filter-chain-foo", filterChainMatch1, HTTP_CONNECTION_MANAGER, tlsContext1,
    assertThat(sslSet.get()).isEqualTo(defaultFilterChain.sslContextProviderSupplier());
                    tlsContextManager);
            ImmutableList.of(),
            ImmutableMap.of(filterChainMoreSpecificWith2, noopConfig,
  }
    channel.runPendingTasks();
  }

            ImmutableMap.of(filterChainWithMatch, noopConfig),
        new AtomicReference<ServerRoutingConfig>()));
    pipeline.fireUserEventTriggered(event);
import io.grpc.internal.TestUtils.NoopChannelLogger;
            0,
      assertThat(ise).hasMessageThat().isEqualTo("Found more than one matching filter chains. This "
    EnvoyServerProtoData.DownstreamTlsContext tlsContext =
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMatch =
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMoreSpecificWith2);
package io.grpc.xds;
        EnvoyServerProtoData.FilterChainMatch.create(
                    tlsContextWithDestPort, tlsContextManager);
            ImmutableList.of(),
            PORT,
  }
            "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
import io.grpc.netty.InternalProtocolNegotiationEvent;
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMatch);
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    EnvoyServerProtoData.FilterChain filterChainLessSpecific =
            EnvoyServerProtoData.FilterChain.create(

            "");
    EnvoyServerProtoData.DownstreamTlsContext tlsContext1 =
            ImmutableList.of(),
            ImmutableList.of(),
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
      channel.close();

    assertThat(channelHandlerCtx).isNotNull();
            EnvoyServerProtoData.ConnectionSourceType.ANY,
                .get(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER));
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    channel.runPendingTasks();


            ImmutableList.of(),

            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            defaultFilterChain.sslContextProviderSupplier(), noopConfig));
    EnvoyServerProtoData.FilterChain filterChainEmptySourcePorts =
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);

        EnvoyServerProtoData.FilterChainMatch.create(
            ImmutableList.of(),
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMoreSpecific);
    pipeline.fireUserEventTriggered(event);
                    "filter-chain-foo", filterChainMatchLessSpecific, HTTP_CONNECTION_MANAGER,
        ImmutableMap.<Route, ServerInterceptor>of())
                    tlsContextMoreSpecific,
            EnvoyServerProtoData.FilterChain.create(
    selectorManager.updateSelector(new FilterChainSelector(ImmutableMap.of(filterChain, noopConfig),
  }
                EnvoyServerProtoData.CidrRange.create(
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
    channelHandlerCtx = pipeline.context(filterChainMatchingHandler);
    EnvoyServerProtoData.DownstreamTlsContext tlsContext2 =
    FilterChainMatchingHandler filterChainMatchingHandler =
    } catch (IllegalStateException ise) {
                    tlsContextLessSpecific, tlsContextManager);
            map, defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
            EnvoyServerProtoData.ConnectionSourceType.ANY,
    channel.runPendingTasks();
    EnvoyServerProtoData.FilterChain filterChainMoreSpecificWith2 =
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            0,
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    return HttpConnectionManager.forRdsName(0L, name,
            ImmutableList.of(),
    EnvoyServerProtoData.FilterChainMatch filterChainMatchMoreSpecificWith2 =
            ImmutableList.of(),
            tlsContextManager);
        tlsContextManager);
}
        "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, defaultTlsContext,
            .isSameInstanceAs(tlsContextForDefaultFilterChain);
    EnvoyServerProtoData.DownstreamTlsContext tlsContextLessSpecific =
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
    // has prefix range with prefixLen of 29: gets eliminated in step 2
            ImmutableMap.of(filterChainWithMatch, noopConfig),
            defaultFilterChain.sslContextProviderSupplier(), noopConfig));
    selectorManager.updateSelector(new FilterChainSelector(
      channel.runPendingTasks();
    assertThat(channelHandlerCtx).isNotNull();

    EnvoyServerProtoData.DownstreamTlsContext tlsContextMoreSpecific =

    assertThat(sslSet.isDone()).isTrue();
  }
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
            ImmutableList.of(),


    EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain =
            ImmutableList.of(),
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);


  }
  }
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            "" /* transportProtocol */);
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContext0Length);

            0,
    FilterChainMatchingHandler filterChainMatchingHandler =
            "");
  }
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            EnvoyServerProtoData.ConnectionSourceType.ANY,
  final SettableFuture<SslContextProviderSupplier> sslSet = SettableFuture.create();
            ImmutableList.of(),
            ImmutableList.of(
          ImmutableList.of(),
            "");
            ImmutableList.of(
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
            ImmutableMap.of(filterChain, randomConfig("no-match")),
  public void singleFilterChainWithoutAlpn() throws Exception {
            new HashMap<FilterChain, AtomicReference<ServerRoutingConfig>>(),
                InetAddresses.forString("10.4.2.2"), 31)),
        "filter-chain-7", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
    EnvoyServerProtoData.FilterChain filterChainLessSpecific =
  }
                    tlsContextMoreSpecificWith2, tlsContextManager);

            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
      public void userEventTriggered(ChannelHandlerContext ctx, Object evt) {
            mock(TlsContextManager.class));
            "filter-chain-foo", filterChainMatchWithMatch, HTTP_CONNECTION_MANAGER,
    selectorManager.updateSelector(new FilterChainSelector(
  @Test
            Http2ConnectionDecoder decoder,
    if (channel.isActive()) {
            ImmutableList.of(),
            ImmutableList.of(),
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
            0,
public class FilterChainMatchingProtocolNegotiatorsTest {
            ImmutableList.of(),
        "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER,
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
            ImmutableList.of(),

  public void filterChain_5stepMatch() throws Exception {
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMatch =
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
                    tlsContextManager);
                EnvoyServerProtoData.CidrRange.create(
        EnvoyServerProtoData.FilterChainMatch.create(
    EnvoyServerProtoData.FilterChainMatch filterChainMatchWithMatch =
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
                    "filter-chain-foo", filterChainMatchWithMismatch, HTTP_CONNECTION_MANAGER,
    assertThat(channel.readOutbound().getClass().getName())
            tlsContextForDefaultFilterChain, tlsContextManager);
  @Test
            new ArrayList<NamedFilterConfig>());

    assertThat(sslSet.get()).isEqualTo(defaultFilterChain.sslContextProviderSupplier());
    }
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);

            ImmutableList.of(),
  public void sourcePrefixRange_2Matchers_expectException() {
            ImmutableList.of(),
    EnvoyServerProtoData.DownstreamTlsContext tlsContext6 =
  private final GrpcHttp2ConnectionHandler grpcHandler =
            ImmutableMap.of(filterChainWithMismatch, randomConfig("no-match")),
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    EnvoyServerProtoData.FilterChainMatch filterChainMatch1 =

    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMoreSpecific);
  @Test
  public void noFilterChainMatch_noDefaultSslContext() {
    EnvoyServerProtoData.FilterChainMatch filterChainMatchMoreSpecificWith2 =
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    assertThat(selectorManager.getRegisterCount()).isEqualTo(0);
              new DefaultHttp2ConnectionEncoder(conn, new DefaultHttp2FrameWriter());
            0,
            ImmutableMap.of(filterChainEmptySourcePorts, randomConfig("no-match"),
            "" /* transportProtocol */);
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            EnvoyServerProtoData.ConnectionSourceType.ANY /* sourceType */,
  }
            0 /* destinationPort */,
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
import io.netty.channel.ChannelPromise;
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
            ImmutableList.of("managed-mtls"),
                InetAddresses.forString("10.1.2.2"), 31)),
            ImmutableList.of(),
    FilterChainMatchingHandler filterChainMatchingHandler =
import io.netty.channel.ChannelHandlerContext;
    EnvoyServerProtoData.FilterChain filterChain1 = EnvoyServerProtoData.FilterChain.create(
        EnvoyServerProtoData.FilterChainMatch.create(

                    tlsContextManager);
            name, Collections.singletonList("auth"), new ArrayList<Route>(),
    EnvoyServerProtoData.FilterChainMatch filterChainMatch0Length =
          final SettableFuture<SslContextProviderSupplier> sslSet,
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    assertThat(sslSet.get()).isEqualTo(defaultFilterChain.sslContextProviderSupplier());
            filterChainMoreSpecificWith2.sslContextProviderSupplier());
    channel.runPendingTasks();
            ImmutableList.of(),
                    InetAddresses.forString("FE80:0000:0000:0000:0202:0:0:0"), 80)),
            EnvoyServerProtoData.ConnectionSourceType.ANY,
  }
    channelHandlerCtx = pipeline.context(filterChainMatchingHandler);

          ImmutableList.of(),
    ServerRoutingConfig routingConfig = ServerRoutingConfig.create(
    pipeline.fireUserEventTriggered(event);
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
  public void destPrefixRange_moreSpecificWins()

import com.google.common.collect.ImmutableList;
            "");
    EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain =
            ImmutableList.of(),
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
      }
            "");
            ImmutableList.of(),
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
            defaultFilterChain.sslContextProviderSupplier(), noopConfig));
    assertThat(sslSet.get()).isEqualTo(filterChainMoreSpecific.sslContextProviderSupplier());
        "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
    FilterChainMatchingHandler filterChainMatchingHandler =
        tlsContextManager);
import com.google.common.util.concurrent.SettableFuture;
      return "authority";
            Http2ConnectionEncoder encoder,
            ImmutableList.of(),
    channelHandlerCtx = pipeline.context(next);
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    assertThat(sslSet.isDone()).isTrue();
import io.grpc.netty.ProtocolNegotiationEvent;
            ImmutableList.of(),
                    InetAddresses.forString(LOCAL_IP), 32)),
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
  private void setupChannel(final String localIp, final String remoteIp, final int remotePort,
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            PORT,
            "tls" /* transportProtocol */);
  public void sourceTypeMismatch_returnDefaultFilterChain() throws Exception {
                    "filter-chain-bar", filterChainMatchMoreSpecific, HTTP_CONNECTION_MANAGER,
    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
  @Test
    EnvoyServerProtoData.FilterChain filterChain2 = EnvoyServerProtoData.FilterChain.create(
        EnvoyServerProtoData.FilterChainMatch.create(
import com.google.common.net.InetAddresses;
    return new AtomicReference<>(
            EnvoyServerProtoData.ConnectionSourceType.ANY,
    assertThat(sslSet.get()).isEqualTo(defaultFilterChain.sslContextProviderSupplier());
              /*channelUnused=*/ null, decoder, encoder, settings);
            mock(TlsContextManager.class));

            "");
            ImmutableMap.of(filterChain1, noopConfig, filterChain2, noopConfig),
            ImmutableList.of() /* sourcePorts */,
import io.grpc.xds.internal.security.SslContextProviderSupplier;
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);

            EnvoyServerProtoData.ConnectionSourceType.ANY,
            0,
            "");
    return DownstreamTlsContext.fromEnvoyProtoDownstreamTlsContext(
            ImmutableList.of(),
    assertThat(channelHandlerCtx).isNull();
    pipeline.fireUserEventTriggered(event);
            0 /* destinationPort */,
    EnvoyServerProtoData.FilterChainMatch filterChainMatchLessSpecific =
            ImmutableList.of(),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain =

  public void sourcePortMatch_exactMatchWinsOverEmptyList() throws Exception {

    EnvoyServerProtoData.FilterChain defaultFilterChain =
                InetAddresses.forString("10.1.2.0"), 24)),
  public void nofilterChainMatch_defaultSslContext() throws Exception {
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
    channel.runPendingTasks();
          "");
            ImmutableList.of(),
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
  public void destPrefixRangeMismatch_returnDefaultFilterChain()
  @Test
        EnvoyServerProtoData.FilterChainMatch.create(
    assertThat(routingSettable.get()).isEqualTo(noopConfig);

    assertThat(routingSettable.get()).isEqualTo(noopConfig);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");

        EnvoyServerProtoData.FilterChainMatch.create(
            ImmutableList.of(
                    filterChainSourcePortMatch, noopConfig),
    setupChannel(LOCAL_IP, LOCAL_IP, 15000, filterChainMatchingHandler);
                    tlsContextMoreSpecific,
  @Test
        EnvoyServerProtoData.FilterChainMatch.create(
import io.grpc.netty.GrpcHttp2ConnectionHandler;
            ImmutableList.of() /* applicationProtocol */,
            ImmutableList.of(15000, 8000),
  }
            ImmutableList.of(
        };
            ImmutableList.of(
        tlsContextForDefaultFilterChain, tlsContextManager);
            ImmutableList.of(),
            EnvoyServerProtoData.ConnectionSourceType.ANY,
    Object msg = channel.readOutbound();
      assertThat(channelHandlerCtx).isNotNull();
            "filter-chain-bar", filterChainMatch2, HTTP_CONNECTION_MANAGER, tlsContext2,
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    try {
        EnvoyServerProtoData.FilterChainMatch.create(
            ImmutableList.of(
    channel.runPendingTasks();
            "");
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMoreSpecificWith2 =
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
    channelHandlerCtx = pipeline.context(filterChainMatchingHandler);
    pipeline.fireUserEventTriggered(event);
                EnvoyServerProtoData.CidrRange.create(
    EnvoyServerProtoData.FilterChainMatch filterChainMatch2 =
    setupChannel("172.168.1.1", "172.168.1.2", 80, filterChainMatchingHandler);
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    setupChannel("FE80:0000:0000:0000:0202:B3FF:FE1E:8329", "2001:DB8::8:800:200C:417A",
import com.google.common.collect.ImmutableMap;
    FilterChainMatchingHandler filterChainMatchingHandler =
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextForDefaultFilterChain);
    FilterChainMatchingHandler filterChainMatchingHandler =
            ImmutableList.of() /* applicationProtocol */,
            EnvoyServerProtoData.ConnectionSourceType.SAME_IP_OR_LOOPBACK,
    EnvoyServerProtoData.FilterChainMatch filterChainMatch2 =

    EnvoyServerProtoData.FilterChain filterChainWithMismatch =
      EnvoyServerProtoData.FilterChainMatch.create(
    };

    // Force return value to Object, to avoid confusing javac of the type passed to assertThat()

            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
      super(channelUnused, decoder, encoder, initialSettings, new NoopChannelLogger());
                    InetAddresses.forString("10.1.0.0"), 16),
  private ProtocolNegotiator mockDelegate;
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector;
            "");
  }
                InetAddresses.forString("8.0.0.0"), 5)),
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
                    "filter-chain-5", filterChainMatch5, HTTP_CONNECTION_MANAGER, tlsContext5,
    channel.runPendingTasks();
          throws Exception {

    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContext5);
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
            0,
    map.put(filterChain4, randomConfig("4"));
            EnvoyServerProtoData.ConnectionSourceType.SAME_IP_OR_LOOPBACK,
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
                    InetAddresses.forString("10.1.2.0"), 30)),
        new EmbeddedChannel() {
    EnvoyServerProtoData.FilterChain filterChainSourcePortMatch =
            ImmutableList.of(),
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(),
    map.put(filterChain3, randomConfig("3"));


        EnvoyServerProtoData.FilterChainMatch.create(
    selectorManager.updateSelector(new FilterChainSelector(
            ImmutableList.of(),


    EnvoyServerProtoData.DownstreamTlsContext tlsContextMoreSpecific =
          @Override
            ImmutableList.of(),

    channel =
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);

            EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
  @Test
      DefaultHttp2ConnectionEncoder encoder =
            ImmutableList.of(),
        tlsContextManager);
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            ImmutableList.of(),
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
    EnvoyServerProtoData.FilterChain filterChain4 =
    selectorManager.updateSelector(new FilterChainSelector(
            ImmutableMap.<String, FilterConfig>of());

    map.put(filterChain5, noopConfig);
@RunWith(JUnit4.class)
 * Unless required by applicable law or agreed to in writing, software
  @SuppressWarnings("FutureReturnValueIgnored")
    assertThat(sslSet.get()).isEqualTo(filterChainWithMatch.sslContextProviderSupplier());
                EnvoyServerProtoData.CidrRange.create(
  public void sourceTypeLocal() throws Exception {
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(),
                    InetAddresses.forString("10.4.2.0"), 24),
    EnvoyServerProtoData.FilterChainMatch filterChainMatchMoreSpecific =
  private static final int PORT = 7000;
        .isEqualTo("io.grpc.netty.GracefulServerCloseCommand");
  }

                    "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER,
    };
  public void singleFilterChainWithAlpn() throws Exception {
                    tlsContextEmptySourcePorts, tlsContextManager);
import org.mockito.junit.MockitoRule;
  private EmbeddedChannel channel;
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);

    FilterChainMatchingHandler filterChainMatchingHandler =
    pipeline.fireUserEventTriggered(event);
                EnvoyServerProtoData.CidrRange.create(
    EnvoyServerProtoData.FilterChain filterChain2 = EnvoyServerProtoData.FilterChain.create(
  @Test
                    "filter-chain-foo", filterChainMatchMoreSpecificWith2, HTTP_CONNECTION_MANAGER,
    );
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
 * Licensed under the Apache License, Version 2.0 (the "License");
            ImmutableList.of(),
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
            ImmutableList.of(),
            ImmutableList.of() /* sourcePrefixRanges */,
        defaultSsl, noopConfig));
 * You may obtain a copy of the License at
                    tlsContextMoreSpecificWith2, tlsContextManager);
    EnvoyServerProtoData.FilterChainMatch filterChainMatchSourcePortMatch =
          throws Exception {
            ImmutableList.of(),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain =
                InetAddresses.forString("10.2.2.0"), 0)),
            "");
            EnvoyServerProtoData.FilterChain.create(
import static org.mockito.Mockito.mock;
  private ChannelHandlerContext channelHandlerCtx;
          throws Exception {
  @Test
    assertThat(sslSet.get()).isEqualTo(
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
              new DefaultHttp2ConnectionDecoder(conn, encoder, new DefaultHttp2FrameReader());
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
            new HashMap<FilterChain, AtomicReference<ServerRoutingConfig>>(),
                EnvoyServerProtoData.CidrRange.create(
    selectorManager.updateSelector(new FilterChainSelector(
 *
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
                    tlsContextForDefaultFilterChain, tlsContextManager);
        EnvoyServerProtoData.FilterChainMatch.create(
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
            EnvoyServerProtoData.ConnectionSourceType.ANY /* sourceType */,
                    tlsContextManager);
          0,
            defaultFilterChain.sslContextProviderSupplier(), noopConfig));
  private static AtomicReference<ServerRoutingConfig> randomConfig(String domain) {
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
            0,
            ImmutableList.of(
            EnvoyServerProtoData.ConnectionSourceType.ANY,
import static org.junit.Assert.fail;
                EnvoyServerProtoData.CidrRange.create(
    }
  @Test
    selectorManager.updateSelector(new FilterChainSelector(
import io.grpc.ServerInterceptor;
            defaultFilterChain.sslContextProviderSupplier(), noopConfig));
                    "filter-chain-foo", filterChainMatchWithMismatch, HTTP_CONNECTION_MANAGER,
  @Test
            "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER,
          throws Exception {
            0,
    selectorManager.updateSelector(new FilterChainSelector(
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
  }
    EnvoyServerProtoData.FilterChainMatch filterChainMatchLessSpecific =
import static io.grpc.xds.internal.security.SecurityProtocolNegotiators.ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER;
            "filter-chain-foo", filterChainMatch1, HTTP_CONNECTION_MANAGER, tlsContext1,
            0,
    EnvoyServerProtoData.FilterChain filterChain3 = EnvoyServerProtoData.FilterChain.create(
        null, new AtomicReference<ServerRoutingConfig>()));
    EnvoyServerProtoData.FilterChainMatch filterChainMatch1 =
    selectorManager.updateSelector(new FilterChainSelector(
  public void dest0LengthPrefixRange()
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
        tlsContextManager);
                    InetAddresses.forString("10.4.2.0"), 24),
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
            ImmutableList.of() /* prefixRange */,
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContext);
    // has prefix ranges with one not matching and source type local: gets eliminated in step 3
            ImmutableList.of() /* sourcePrefixRanges */,
      @Override
            ImmutableList.of() /* sourcePorts */,
            .getCertificateName()).isEqualTo("CERT3");
  private EnvoyServerProtoData.DownstreamTlsContext createTls() {
                    "filter-chain-foo", filterChainMatchLessSpecific, HTTP_CONNECTION_MANAGER,
    EnvoyServerProtoData.FilterChain filterChainMoreSpecific =
            tlsContext0Length, tlsContextManager);
            ImmutableMap.of(filterChainWithDestPort,
          }
            EnvoyServerProtoData.FilterChain.create(
                    tlsContextSourcePortMatch, tlsContextManager);
          final SettableFuture<AtomicReference<ServerRoutingConfig>> routingSettable) {
      Http2Settings settings = new Http2Settings();
    EnvoyServerProtoData.FilterChain filterChainLessSpecific =
            0,
    EnvoyServerProtoData.DownstreamTlsContext tlsContext4 =
    assertThat(sslSet.get()).isEqualTo(filterChain5.sslContextProviderSupplier());
            ImmutableList.of("server1", "server2") /* serverNames */,
    EnvoyServerProtoData.DownstreamTlsContext tlsContext1 =
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
import io.grpc.xds.XdsServerWrapper.ServerRoutingConfig;
        sslSet.set(InternalProtocolNegotiationEvent.getAttributes(e)
import static io.grpc.xds.XdsServerWrapper.ATTR_SERVER_ROUTING_CONFIG;
    selectorManager.updateSelector(new FilterChainSelector(

            ImmutableMap.of(filterChainWithMismatch, randomConfig("no-match")),
            "filter-chain-1", filterChainMatch1, HTTP_CONNECTION_MANAGER, tlsContext1,
  }
    EnvoyServerProtoData.FilterChain filterChain2 = EnvoyServerProtoData.FilterChain.create(

    pipeline.fireUserEventTriggered(event);
import org.junit.runner.RunWith;
        EnvoyServerProtoData.FilterChainMatch.create(
            0,
                    InetAddresses.forString("10.4.2.0"), 24),

   * source-prefix range. - 5th step: out of 2 one with matching source port gets picked

    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
        ServerRoutingConfig.create(ImmutableList.of(createVirtualHost(domain)),
            EnvoyServerProtoData.ConnectionSourceType.ANY,
        tlsContextForDefaultFilterChain, tlsContextManager);
    EnvoyServerProtoData.DownstreamTlsContext tlsContextEmptySourcePorts =
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    EnvoyServerProtoData.FilterChainMatch filterChainMatch3 =
            ImmutableList.of(),
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
            ImmutableList.of(),
            ImmutableList.of() /* serverNames */,
    FilterChainMatchingHandler filterChainMatchingHandler =
  @Test
    EnvoyServerProtoData.FilterChainMatch filterChainMatch =
  @Mock private TlsContextManager tlsContextManager;
    EnvoyServerProtoData.FilterChainMatch filterChainMatchWithDestPort =
  /**
import static org.mockito.Mockito.when;
    channelHandlerCtx = pipeline.context(next);

            ImmutableMap.of(filterChain1, randomConfig("1"), filterChain2, randomConfig("2")),
import io.netty.channel.embedded.EmbeddedChannel;
      channelHandlerCtx = pipeline.context(filterChainMatchingHandler);
  }

    EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain =
            ImmutableList.of(),
    selectorManager.updateSelector(new FilterChainSelector(
            ImmutableList.of(16000, 9000),
    EnvoyServerProtoData.FilterChainMatch filterChainMatch1 =
            ImmutableList.of(),
            ImmutableList.of(),
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
 *
    pipeline.fireUserEventTriggered(event);
            EnvoyServerProtoData.FilterChain.create(
  @Test
    pipeline.fireUserEventTriggered(event);
                    filterChainMoreSpecific, noopConfig),
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
    pipeline.fireUserEventTriggered(event);

          }
 * Copyright 2021 The gRPC Authors
  @After
  @Test
            ImmutableList.of(),
            ImmutableList.of(),
import static com.google.common.truth.Truth.assertThat;

    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
        EnvoyServerProtoData.FilterChainMatch.create(
            ImmutableList.of(),
                EnvoyServerProtoData.CidrRange.create(
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
                    InetAddresses.forString(REMOTE_IP), 32)),
            ImmutableList.of(),

    selectorManager.updateSelector(new FilterChainSelector(
    FilterChainMatchingHandler filterChainMatchingHandler =
                    InetAddresses.forString("192.168.2.0"), 24),
            ImmutableList.of(),
    EnvoyServerProtoData.FilterChain filterChain1 = EnvoyServerProtoData.FilterChain.create(
    EnvoyServerProtoData.DownstreamTlsContext tlsContextSourcePortMatch =
                    InetAddresses.forString("10.4.2.2"), 31)),
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            Http2Settings initialSettings) {
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
   * with local source_type. - 3 advance to 4th step: more specific 2 get picked based on
    EnvoyServerProtoData.DownstreamTlsContext tlsContext0Length =
  }
          ImmutableList.of(),
            ImmutableList.of(),

    assertThat(routingSettable.get()).isEqualTo(noopConfig);

    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextForDefaultFilterChain);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
            EnvoyServerProtoData.FilterChain.create(

    selectorManager.updateSelector(new FilterChainSelector(
    FilterChainMatchingHandler filterChainMatchingHandler =
        ProtocolNegotiationEvent e = (ProtocolNegotiationEvent)evt;

  @Test

    assertThat(sslSet.get()).isEqualTo(defaultFilterChain.sslContextProviderSupplier());
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
    channel.runPendingTasks();
            EnvoyServerProtoData.FilterChain.create(
  @Test
    map.put(filterChain2, randomConfig("2"));
  }
        EnvoyServerProtoData.FilterChainMatch.create(
import io.grpc.xds.Filter.FilterConfig;

            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
        EnvoyServerProtoData.FilterChainMatch.create(
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    map.put(filterChain1, randomConfig("1"));
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextLessSpecific =

 */
    // has dest port and specific prefix ranges: gets eliminated in step 1
    EnvoyServerProtoData.FilterChain filterChainMoreSpecificWith2 =
            EnvoyServerProtoData.ConnectionSourceType.SAME_IP_OR_LOOPBACK,
  }
                EnvoyServerProtoData.CidrRange.create(
            0,
        "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null,
            0,
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "ROOTCA");
    }

                    tlsContextMoreSpecific, tlsContextManager);
        EnvoyServerProtoData.FilterChainMatch.create(
            ImmutableList.of(),
            ImmutableList.of(7000, 15000),
    EnvoyServerProtoData.DownstreamTlsContext tlsContext3 =
  public void filterChainMatch_unsupportedMatchers() throws Exception {
  private static final String LOCAL_IP = "10.1.2.3";  // dest
        EnvoyServerProtoData.FilterChainMatch.create(
import io.grpc.xds.VirtualHost.Route;
            ImmutableList.of(),
    selectorManager.updateSelector(new FilterChainSelector(
                InetAddresses.forString("10.1.2.0"), 24)),
            ImmutableList.of(),
  @Test
            ImmutableList.of(),
        EnvoyServerProtoData.FilterChainMatch.create(
                InetAddresses.forString("10.1.0.0"), 16)) /* prefixRange */,
            0,
                InetAddresses.forString("10.1.2.2"), 31)),
    channel.runPendingTasks();
 * See the License for the specific language governing permissions and
                EnvoyServerProtoData.CidrRange.create(
    // has single prefix range: and less specific source prefix range: gets eliminated in step 4
            ImmutableList.of(),
                    InetAddresses.forString("10.4.2.0"), 24),
            "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER,

                    filterChainMoreSpecific, noopConfig),
    assertThat(msg).isNull();
  @Mock
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
            ImmutableList.of(),
    // has prefix ranges with both matching and source type external but non matching source port:

 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextSourcePortMatch);
            ImmutableList.of(),
      }
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMismatch =
    assertThat(routingSettable.get()).isEqualTo(noopConfig);

                    InetAddresses.forString("192.168.10.2"), 32)),
                    "filter-chain-bar", filterChainMatchLessSpecific, HTTP_CONNECTION_MANAGER,
    selectorManager.updateSelector(new FilterChainSelector(
/*
    return VirtualHost.create(
            ImmutableList.of(),
    @Override

            EnvoyServerProtoData.ConnectionSourceType.ANY /* sourceType */,
            EnvoyServerProtoData.FilterChain.create(
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
            EnvoyServerProtoData.FilterChain.create(
            ImmutableMap.of(filterChain0Length, noopConfig),
            EnvoyServerProtoData.FilterChain.create(
    channel.runPendingTasks();
            ImmutableList.of(),
  @Test
                EnvoyServerProtoData.CidrRange.create(
    assertThat(channel.closeFuture().isDone()).isFalse();
 *     http://www.apache.org/licenses/LICENSE-2.0
            ImmutableList.of(),
    assertThat(channelHandlerCtx).isNull();
        EnvoyServerProtoData.FilterChainMatch.create(
            ImmutableList.of(),
    EnvoyServerProtoData.FilterChain filterChain0Length = EnvoyServerProtoData.FilterChain.create(
    assertThat(channelHandlerCtx).isNotNull();
            EnvoyServerProtoData.FilterChain.create(
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMoreSpecific);

  private ProtocolNegotiationEvent event = InternalProtocolNegotiationEvent.getDefault();
import io.netty.channel.ChannelInboundHandlerAdapter;
    EnvoyServerProtoData.FilterChain filterChain6 =
                .get(ATTR_SERVER_ROUTING_CONFIG));
            "filter-chain-baz", defaultFilterChainMatch, HTTP_CONNECTION_MANAGER, tlsContext3,
            defaultFilterChain.sslContextProviderSupplier(),
            ImmutableList.of() /* serverNames */,
  }
    // 10.2.2.0/24 doesn't match LOCAL_IP
            return new InetSocketAddress(localIp, 80);

    EnvoyServerProtoData.FilterChainMatch filterChainMatchEmptySourcePorts =
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT3", "VA3");
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            "filter-chain-bar", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER,
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT2", "VA2");
    assertThat(sslSet.get()).isEqualTo(defaultSsl);
          public SocketAddress localAddress() {
            ImmutableList.of(),
    // has prefix ranges with both matching and source type external and matching source port: this
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);

    FilterChainMatchingHandler filterChainMatchingHandler =
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
import io.netty.handler.codec.http2.Http2Settings;
            ImmutableList.of(),
                    "filter-chain-bar", filterChainMatchSourcePortMatch, HTTP_CONNECTION_MANAGER,
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            ImmutableList.of(),
   * specific than the remaining 4. - 4 advance to 3rd step: source type external eliminates one
    }
    channel.runPendingTasks();
                InetAddresses.forString("10.0.0.0"), 8)) /* prefixRange */,
            ImmutableList.of(),
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            ImmutableList.of(),
    EnvoyServerProtoData.FilterChainMatch filterChainMatch4 =
            EnvoyServerProtoData.ConnectionSourceType.ANY,
            0,
                    "filter-chain-foo", filterChainMatchMoreSpecificWith2, HTTP_CONNECTION_MANAGER,
            "");
            ImmutableList.of(),
  }
            "");
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler;
    assertThat(sslSet.get()).isEqualTo(filterChainMoreSpecific.sslContextProviderSupplier());
    assertThat(sslSet.isDone()).isTrue();
                InetAddresses.forString("10.1.2.0"), 30)),
                ImmutableList.of(createVirtualHost("virtual")),
 * you may not use this file except in compliance with the License.
            0,
    assertThat(channelHandlerCtx).isNotNull();
            EnvoyServerProtoData.ConnectionSourceType.ANY,
                    "filter-chain-4", filterChainMatch4, HTTP_CONNECTION_MANAGER, tlsContext4,
  }
          @Override
                .get(ATTR_SERVER_SSL_CONTEXT_PROVIDER_SUPPLIER));
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));
        EnvoyServerProtoData.FilterChainMatch.create(
  public void sourcePrefixRange_moreSpecificWith2Wins()
            ImmutableList.of(),
                    InetAddresses.forString("10.1.2.0"), 24),
    setupChannel(LOCAL_IP, REMOTE_IP, 15000, filterChainMatchingHandler);
   * eliminated due to dest port - 5 advance to next step: 1 is eliminated due to being less
import org.mockito.Mock;
            0,
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT5", "VA5");
                    filterChainMoreSpecific, noopConfig),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMismatch =
                    "filter-chain-foo", filterChainMatchEmptySourcePorts, HTTP_CONNECTION_MANAGER,
    pipeline.fireUserEventTriggered(event);
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
                    InetAddresses.forString("192.168.2.0"), 24)),
            0,
            "filter-chain-2", filterChainMatch2, HTTP_CONNECTION_MANAGER, tlsContext2,
        tlsContextManager);
            "filter-chain-foo", filterChainMatch0Length, HTTP_CONNECTION_MANAGER,
            ImmutableList.of(),
                new AtomicReference<ServerRoutingConfig>(routingConfig)),
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
    Map<FilterChain, AtomicReference<ServerRoutingConfig>> map = new HashMap<>();
            ImmutableList.of(),
            tlsContextForDefaultFilterChain, tlsContextManager);

                    tlsContextMismatch, tlsContextManager);
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
            io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext
   */
    EnvoyServerProtoData.FilterChainMatch filterChainMatch =
        tlsContextManager);
    EnvoyServerProtoData.FilterChainMatch filterChainMatchWithMismatch =
    EnvoyServerProtoData.DownstreamTlsContext tlsContext =
            defaultFilterChain.sslContextProviderSupplier(), randomConfig("default")));

import org.junit.Test;
                InetAddresses.forString("10.4.0.0"), 16)),
                    tlsContextLessSpecific, tlsContextManager);
            filterChainMoreSpecificWith2.sslContextProviderSupplier());
            ImmutableList.of(),
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
                    InetAddresses.forString("10.1.0.0"), 16),
    EnvoyServerProtoData.DownstreamTlsContext tlsContextLessSpecific =
  }
        tlsContextManager);
            EnvoyServerProtoData.ConnectionSourceType.ANY,

            "");
import java.util.ArrayList;
    assertThat(channel.closeFuture().isDone()).isTrue();
            "");

        EnvoyServerProtoData.FilterChainMatch.create(
            0,
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
        routingSettable.set(InternalProtocolNegotiationEvent.getAttributes(e)
            ImmutableList.of(),

          throws Exception {
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
import java.util.Map;
    ChannelHandler next = captureAttrHandler(sslSet, routingSettable);
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
            ImmutableList.of(),
            ImmutableList.of(),
 *
    FilterChainMatchingHandler filterChainMatchingHandler =

            "");
  private static HttpConnectionManager createRds(String name) {
import org.junit.Rule;
          ImmutableList.of(),
            15000, filterChainMatchingHandler);
    EnvoyServerProtoData.FilterChain filterChainLessSpecific =
    pipeline.fireUserEventTriggered(event);
    EnvoyServerProtoData.DownstreamTlsContext tlsContextForDefaultFilterChain =
            "filter-chain-baz", DEFAULT_FILTER_CHAIN_MATCH, HTTP_CONNECTION_MANAGER, null, null);
            ImmutableList.of(),
          FakeGrpcHttp2ConnectionHandler.newHandler();
    EnvoyServerProtoData.FilterChain filterChain1 = EnvoyServerProtoData.FilterChain.create(
  }
            tlsContextManager);
        sslSet.set(InternalProtocolNegotiationEvent.getAttributes(e)
            ImmutableList.of(),
    assertThat(sslSet.get().getTlsContext()).isSameInstanceAs(tlsContextMoreSpecificWith2);
    SslContextProviderSupplier defaultSsl = new SslContextProviderSupplier(createTls(),
                    "filter-chain-6", filterChainMatch6, HTTP_CONNECTION_MANAGER, tlsContext6,
            ImmutableList.of(),
    EnvoyServerProtoData.FilterChain filterChain5 =
                            FilterChainMatchingHandler matchingHandler) {
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
            0,
            "filter-chain-foo", filterChainMatch, HTTP_CONNECTION_MANAGER, tlsContext,
    when(mockDelegate.newHandler(grpcHandler)).thenReturn(next);
    EnvoyServerProtoData.DownstreamTlsContext tlsContext5 =
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
    EnvoyServerProtoData.DownstreamTlsContext tlsContextMoreSpecificWith2 =
  }
          throws Exception {
      public void userEventTriggered(ChannelHandlerContext ctx, Object evt) {
  private static VirtualHost createVirtualHost(String name) {
            ImmutableList.of(EnvoyServerProtoData.CidrRange.create(
                EnvoyServerProtoData.CidrRange.create(
    assertThat(routingSettable.get()).isEqualTo(noopConfig);
    pipeline.fireUserEventTriggered(event);
        EnvoyServerProtoData.FilterChainMatch.create(
        EnvoyServerProtoData.FilterChainMatch.create(
    ChannelHandlerContext channelHandlerCtx = pipeline.context(filterChainMatchingHandler);
            0,
  private static final String REMOTE_IP = "10.4.2.3"; // source
import java.net.InetSocketAddress;
    // gets eliminated in step 5
                    tlsContextLessSpecific, tlsContextManager);
    assertThat(sslSet.get()).isEqualTo(filterChain0Length.sslContextProviderSupplier());
                    "filter-chain-foo", filterChainMatchLessSpecific, HTTP_CONNECTION_MANAGER,
            "");
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
        EnvoyServerProtoData.FilterChainMatch.create(
            "");
            EnvoyServerProtoData.FilterChain.create(
      SettableFuture.create();
    FilterChainMatchingHandler filterChainMatchingHandler =
    FakeGrpcHttp2ConnectionHandler(
    pipeline.fireUserEventTriggered(event);
            ImmutableList.of(),
            return new InetSocketAddress(remoteIp, remotePort);
            new FilterChainMatchingHandler(grpcHandler, selectorManager, mockDelegate);
            null, new AtomicReference<ServerRoutingConfig>()));

  private static final EnvoyServerProtoData.FilterChainMatch DEFAULT_FILTER_CHAIN_MATCH =
            ImmutableList.of(
            "");
                EnvoyServerProtoData.CidrRange.create(
