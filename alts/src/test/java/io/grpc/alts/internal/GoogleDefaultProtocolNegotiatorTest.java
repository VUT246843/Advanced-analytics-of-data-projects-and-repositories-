    @Test
      originalClusterNameAttrKey =

        @Override
      subtest_altsHandler(attrs);
    @Test
      // it throw early.
 */
      Attributes attrs =
    Attributes.Key<String> getClusterNameAttrKey() {
 * limitations under the License.
    }
      when(mockHandler.getEagAttributes()).thenReturn(eagAttributes);
      Attributes attrs = Attributes.newBuilder().set(
 * you may not use this file except in compliance with the License.
      chan.pipeline().fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());

import io.grpc.ChannelLogger.ChannelLogLevel;
    @Test
      Attributes attrs = Attributes.newBuilder().set(
    Attributes.Key<String> getClusterNameAttrKey() {
import io.grpc.ChannelLogger;
import static org.mockito.ArgumentMatchers.anyString;
      googleProtocolNegotiator.close();
          failure.set(cause);
              "//example.com/envoy.config.cluster.v3.Cluster/google_cfe_")
        return null;
      Attributes attrs = Attributes.newBuilder().set(
          XDS_CLUSTER_NAME_ATTR_KEY, "google_cfe_api.googleapis.com").build();
      }
      SslContext sslContext = GrpcSslContexts.forClient().build();
 *
      GrpcHttp2ConnectionHandler mockHandler = mock(GrpcHttp2ConnectionHandler.class);
      subtest_altsHandler(attrs);
          ImmutableList.<String>of(),
      subtest_altsHandler(attrs);
    public void altsHandler_googleCfe_federation() {
      // Add the negotiator handler last, but to the front. Putting this in ctor above would make
    }
import static org.mockito.Mockito.mock;
  public static class WithXdsInClasspath extends HandlerSelectionTest {
}
      Attributes attrs = Attributes.newBuilder().set(

  }
      when(mockHandler.getEagAttributes()).thenReturn(eagAttributes);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2018 The gRPC Authors
    @Before
import io.grpc.netty.GrpcHttp2ConnectionHandler;
      EmbeddedChannel chan = new EmbeddedChannel(exceptionCaught);
    @Test

          XDS_CLUSTER_NAME_ATTR_KEY, "//").build();
          .build();
import io.grpc.netty.GrpcSslContexts;

    @Test
      chan.pipeline().fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
    private ProtocolNegotiator googleProtocolNegotiator;
import com.google.common.collect.ImmutableList;
      ChannelHandler exceptionCaught = new ChannelInboundHandlerAdapter() {
      when(mockHandler.getNegotiationLogger()).thenReturn(logger);
      GrpcHttp2ConnectionHandler mockHandler = mock(GrpcHttp2ConnectionHandler.class);

import io.netty.channel.ChannelHandlerContext;
      subtest_altsHandler(attrs);
    public void tearDown() {
 * You may obtain a copy of the License at

    @Test
/*
import io.netty.channel.ChannelInboundHandlerAdapter;
          .newNegotiator();
    public void altsHandler_xdsCluster() {

    private final ObjectPool<Channel> handshakerChannelPool = new ObjectPool<Channel>() {
    @Test
      subtest_tlsHandler(attrs);
import io.grpc.netty.InternalProtocolNegotiationEvent;
      subtest_tlsHandler(Attributes.EMPTY);
 * distributed under the License is distributed on an "AS IS" BASIS,

public final class GoogleDefaultProtocolNegotiatorTest {
  @RunWith(JUnit4.class)
import org.junit.experimental.runners.Enclosed;
import java.util.concurrent.atomic.AtomicReference;


    }
      ChannelHandler h = googleProtocolNegotiator.newHandler(mockHandler);
    };
      AltsProtocolNegotiator.GoogleDefaultProtocolNegotiatorFactory.clusterNameAttrKey =
      when(mockHandler.getAuthority()).thenReturn("authority");
      EmbeddedChannel chan = new EmbeddedChannel(h);
  }
import io.netty.handler.ssl.SslContext;
      };
      ChannelHandler h = googleProtocolNegotiator.newHandler(mockHandler);
      // Check that the message complained about the ALTS code, rather than SSL.  ALTS throws on

    void subtest_tlsHandler(Attributes eagAttributes) {
    }
          Attributes.newBuilder().set(XDS_CLUSTER_NAME_ATTR_KEY, "api.googleapis.com").build();
import org.junit.Before;
      public Channel returnObject(Object object) {

      Attributes attrs = Attributes.newBuilder().set(
    private static final Attributes.Key<String> XDS_CLUSTER_NAME_ATTR_KEY =
import io.grpc.ManagedChannel;

      subtest_tlsHandler(attrs);
package io.grpc.alts.internal;
      subtest_altsHandler(attrs);
          getClusterNameAttrKey();
      }
    @Override
    }
@RunWith(Enclosed.class)
          XDS_CLUSTER_NAME_ATTR_KEY,
    public void altsHandler_googleCfe_invalidUri() {
          "//traffic-director-c2p.xds.googleapis.com/envoy.config.cluster.v3.Cluster/google_gfe")
              XDS_CLUSTER_NAME_ATTR_KEY,
    void subtest_altsHandler(Attributes eagAttributes) {
              + "envoy.config.cluster.v3.Cluster/google_cfe_example/apis")
    // Same as io.grpc.xds.InternalXdsAttributes.ATTR_CLUSTER_NAME
  @RunWith(JUnit4.class)
      @Override
import org.junit.After;
      googleProtocolNegotiator = new AltsProtocolNegotiator.GoogleDefaultProtocolNegotiatorFactory(


  public abstract static class HandlerSelectionTest {
          .build();
          AltsProtocolNegotiator.GoogleDefaultProtocolNegotiatorFactory.clusterNameAttrKey;
        ((ManagedChannel) object).shutdownNow();
          "xdstp://traffic-director-c2p.xds.googleapis.com/"

    @Nullable
    public void tlsHandler_googleCfe() {
import static org.mockito.ArgumentMatchers.any;
          .build();
import static org.mockito.Mockito.doNothing;
 *     http://www.apache.org/licenses/LICENSE-2.0
      assertThat(failure.get()).hasMessageThat().contains("TsiHandshakeHandler");

      // being added, so it's hard to catch it at the right time to make this assertion.

      ChannelLogger logger = mock(ChannelLogger.class);
import io.grpc.Channel;

          handshakerChannelPool,


    }
    }


      AltsProtocolNegotiator.GoogleDefaultProtocolNegotiatorFactory.clusterNameAttrKey =
    public void tlsHandler_emptyAttributes() {
    @Nullable
        return InProcessChannelBuilder.forName("test").build();
        }
      final AtomicReference<Throwable> failure = new AtomicReference<>();

      public Channel getObject() {
import static org.mockito.Mockito.when;
import org.junit.runner.RunWith;
    }
      assertThat(chan.pipeline().first().getClass().getSimpleName()).isEqualTo("SslHandler");

    public void setUp() throws Exception {
          super.exceptionCaught(ctx, cause);
    public void tlsHanlder_googleCfe() {
      when(mockHandler.getNegotiationLogger()).thenReturn(logger);
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
import org.junit.runners.JUnit4;
  }
        Attributes.Key.create("io.grpc.xds.InternalXdsAttributes.clusterName");
    @Override
    }
          XDS_CLUSTER_NAME_ATTR_KEY,
 * Unless required by applicable law or agreed to in writing, software
    }
      return null;
    abstract Attributes.Key<String> getClusterNameAttrKey();
import io.netty.channel.embedded.EmbeddedChannel;
    }
      doNothing().when(logger).log(any(ChannelLogLevel.class), anyString());
 *
          XDS_CLUSTER_NAME_ATTR_KEY, "xdstp1://").build();
import io.grpc.Attributes;
import io.grpc.inprocess.InProcessChannelBuilder;
  public static class WithoutXdsInClasspath extends HandlerSelectionTest {
      @Override
      chan.pipeline().addFirst(h);
 * Licensed under the Apache License, Version 2.0 (the "License");
      ChannelLogger logger = mock(ChannelLogger.class);
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
    }
    @After
    }
import io.grpc.internal.ObjectPool;
          originalClusterNameAttrKey;
      Attributes attrs = Attributes.newBuilder().set(
    @Nullable
import static com.google.common.truth.Truth.assertThat;
import io.netty.channel.ChannelHandler;
          sslContext)
import javax.annotation.Nullable;
    @Test
  @RunWith(JUnit4.class)
    public void altsHanlder_nonGoogleCfe_pathNotMatch() {
    public void altsHanlder_nonGoogleCfe_authorityNotMatch() {
import org.junit.Test;
    }

 *
 * See the License for the specific language governing permissions and
      doNothing().when(logger).log(any(ChannelLogLevel.class), anyString());

      return XDS_CLUSTER_NAME_ATTR_KEY;
    private Attributes.Key<String> originalClusterNameAttrKey;
