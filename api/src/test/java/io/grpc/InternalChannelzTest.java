  }
    assertNull(channelz.getSubchannel(id(sub)));
import java.security.cert.Certificate;
  @Test
    InternalInstrumented<ChannelStats> root1 = create();
import io.grpc.InternalChannelz.SocketStats;
  public void getSubchannel() {
import io.grpc.InternalChannelz.ServerList;
      channelz.addServer(server2);
@RunWith(JUnit4.class)

    ServerList page = channelz.getServers(/*fromId=*/ 0, /*maxPageSize=*/ 1);
  }
    RootChannelList page = channelz.getRootChannels(/*fromId=*/ 0, /*maxPageSize=*/ 1);
    assertNull(channelz.getSubchannel(id(sub)));
  @Test

}
    InternalInstrumented<ServerStats> server1 = create();
    assertTrue(page.end);
      assertTrue(page1.end);

          = channelz.getRootChannels(/*fromId=*/ id(root1) + 1, /*maxPageSize=*/ 1);
      assertThat(page1.channels).containsExactly(root1);
import io.grpc.InternalChannelz.RootChannelList;
    channelz.addServer(server2);
    InternalInstrumented<ServerStats> server1 = create();
    assertNull(channelz.getSubchannel(id(root)));
    assertTrue(page2.end);

import io.grpc.InternalChannelz.Tls;
  }
 *
    InternalInstrumented<ServerStats> server = create();
    assertTrue(servers.end);
    ServerSocketsList list1


  public void tlsSecurityInfo() throws Exception {

      ServerList page = channelz.getServers(/*fromId=*/ 0, /*maxPageSize=*/ 1);
  }
      channelz.addRootChannel(root2);
      assertTrue(page.end);
      channelz.addServer(server1);
    when(session.getCipherSuite()).thenReturn("TLS_NULL_WITH_NULL_NULL");
  @Test
      }
    channelz.addRootChannel(root2);
    channelz.removeServerSocket(server, socket);
    assertEquals(local, tls.localCert);
import org.junit.runner.RunWith;
  }
  private final InternalChannelz channelz = new InternalChannelz();
    channelz.addServer(server2);
 * You may obtain a copy of the License at
    InternalInstrumented<SocketStats> socket2 = create();
    assertTrue(page.end);
  @Test


    {
  }
  }
  @Test
    channelz.addServer(server1);
    channelz.removeRootChannel(root);
    Certificate local = io.grpc.internal.testing.TestUtils.loadX509Cert("client.pem");
      assertTrue(page2.end);
    channelz.removeRootChannel(root1);

          = channelz.getServers(/*fromId=*/ id(server1) + 1, /*maxPageSize=*/ 1);
        = channelz.getRootChannels(/*fromId=*/ id(root1) + 1, /*maxPageSize=*/ 1);
    assertEmptyServerSocketsPage(id(server), id(socket));
import com.google.common.util.concurrent.ListenableFuture;
        = channelz.getServerSockets(id(server1), /*fromId=*/ 0, /*maxPageSize=*/ 2);
import static org.junit.Assert.assertEquals;
      @Override

      final InternalLogId id = InternalLogId.allocate("fake-type", /*details=*/ null);
    }
  public void getRootChannels_empty() {
    RootChannelList page = channelz.getRootChannels(/*fromId=*/ 0, /*maxPageSize=*/ 1);
  }

  @Test
  public void getRootChannels_onePage_multi() {
    channelz.addRootChannel(root1);

    ServerList page = channelz.getServers(/*fromId=*/ 0, /*maxPageSize=*/ 1);
    assertThat(page.channels).containsExactly(root1);
    channelz.addSubchannel(sub);
      }
    assertNotNull(emptyPage);

    InternalInstrumented<ChannelStats> root2 = create();
    assertThat(page.channels).isEmpty();
    channelz.removeClientSocket(socket);
  }

    assertThat(page.sockets).containsExactly(socket);
  @Test
    InternalInstrumented<ServerStats> server1 = create();
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
  public void getServers_remove() {
import static com.google.common.truth.Truth.assertThat;
  @Test
import org.junit.runners.JUnit4;
    assertTrue(page.end);

  }
    assertTrue(list1.end);
import io.grpc.InternalChannelz.ServerSocketsList;
    }
    channelz.addServer(server2);
    RootChannelList page = channelz.getRootChannels(/*fromId=*/ 0, /*maxPageSize=*/ 2);
    assertThat(page.servers).containsExactly(server1, server2);
  }
    assertTrue(page.end);
  public void getServers_empty() {
    assertNotNull(page);
      RootChannelList page1 = channelz.getRootChannels(/*fromId=*/ 0, /*maxPageSize=*/ 1);


  public void getSocket() {
  @Test
    assertFalse(page1.end);
import static org.mockito.Mockito.mock;
    InternalInstrumented<ChannelStats> root2 = create();
    when(session.getPeerCertificates()).thenReturn(new Certificate[]{remote});
    assertThat(list2.sockets).containsExactly(socket2);
import org.junit.Test;
 */
    channelz.addServer(server1);

    assertThat(page.servers).isEmpty();
      RootChannelList page2
    assertThat(page.servers).containsExactly(server1);
    channelz.addServer(server1);
      assertThat(page.servers).containsExactly(server2);
    ServerSocketsList emptyPage
    Certificate remote = io.grpc.internal.testing.TestUtils.loadX509Cert("server0.pem");
    InternalInstrumented<ServerStats> server2 = create();
  }

  @Test
    channelz.addServer(server1);
    assertEquals("TLS_NULL_WITH_NULL_NULL", tls.cipherSuiteStandardName);
    assertNull(channelz.getSocket(id(socket)));
    assertEmptyServerSocketsPage(id(server), id(socket));

  @Test
    assertThat(page2.servers).containsExactly(server2);

    channelz.addServer(server);
import static org.junit.Assert.assertSame;
    channelz.removeServer(server1);
  public void getChannel() {
    assertSame(root, channelz.getChannel(id(root)));
        = channelz.getServerSockets(serverId, socketId, /*maxPageSize=*/ 1);
      public InternalLogId getLogId() {
  @Test
  private void assertEmptyServerSocketsPage(long serverId, long socketId) {

public final class InternalChannelzTest {

    channelz.removeSubchannel(sub);
import static org.junit.Assert.assertNotNull;
    assertEquals(remote, tls.remoteCert);

    assertNotNull(list1);
      assertTrue(page.end);
    assertTrue(emptyPage.end);
    assertNull(channelz.getChannel(id(root)));
    {
    assertTrue(page.end);
 * Copyright 2018 The gRPC Authors
    InternalInstrumented<ServerStats> server2 = create();
    channelz.addServerSocket(server1, socket1);
    assertTrue(rootChannels.end);

  public void getRootChannels_paginate() {
    InternalInstrumented<ChannelStats> root = create();

package io.grpc;
    assertSame(socket, channelz.getSocket(id(socket)));
    ServerList servers = channelz.getServers(/*fromId=*/ 0, /*maxPageSize=*/ 1);
import static junit.framework.TestCase.assertTrue;
    ServerList page2


    assertThat(page1.channels).containsExactly(root1);
  public void serverSocket_noServer() {
  public void serverSocket() {
  public void getServers_paginate() {
      ServerList page
    channelz.addServerSocket(server2, socket2);
  }
  @Test
    assertFalse(page1.end);
    assertThat(servers.servers).isEmpty();
  }
import static io.grpc.InternalChannelz.id;
      channelz.addRootChannel(root1);
    InternalInstrumented<ServerStats> server1 = create();
  }
    channelz.addRootChannel(root1);
    assertTrue(page2.end);
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
    }
  private static <T> InternalInstrumented<T> create() {
    assertNotNull(list2);
    assertSame(sub, channelz.getSubchannel(id(sub)));
    InternalInstrumented<ServerStats> server2 = create();
    }
    assertTrue(page.end);
  public void serverSocket_eachServerSeparate() {

  }
  public void getServers_onePage() {
 *
    assertNull(channelz.getRootChannel(id(root)));
  public void getRootChannels_addAfterLastPage() {
    final SSLSession session = mock(SSLSession.class);
    assertThat(rootChannels.channels).isEmpty();
    assertTrue(list2.end);
    };
import static org.junit.Assert.assertNull;
    RootChannelList page1 = channelz.getRootChannels(/*fromId=*/ 0, /*maxPageSize=*/ 1);
 * distributed under the License is distributed on an "AS IS" BASIS,
      @Override
    InternalInstrumented<ChannelStats> root1 = create();
    when(session.getLocalCertificates()).thenReturn(new Certificate[]{local});
    InternalInstrumented<SocketStats> socket = create();
    ServerList page = channelz.getServers(/*fromId=*/ 0, /*maxPageSize=*/ 2);
    return new InternalInstrumented<T>() {
    InternalInstrumented<ChannelStats> sub = create();
  @Test
        = channelz.getServerSockets(id(server2), /*fromId=*/ 0, /*maxPageSize=*/2);

    InternalInstrumented<ServerStats> server1 = create();
    ServerSocketsList page
    InternalInstrumented<ServerStats> server2 = create();
        return id;
    channelz.addRootChannel(root);
  @Test
    channelz.addClientSocket(socket);
  public void getServers_addAfterLastPage() {
  }
    assertThat(page2.channels).containsExactly(root2);
    InternalInstrumented<ChannelStats> root1 = create();
  @Test
    assertNull(channelz.getServerSockets(/*serverId=*/ 1, /*fromId=*/0, /*maxPageSize=*/ 1));

import javax.net.ssl.SSLSession;
    channelz.addServerSocket(server, socket);
 *

  }
import static org.mockito.Mockito.when;

  public void getServers_onePage_multi() {


import io.grpc.InternalChannelz.ServerStats;
  public void getRootChannels_onePage() {
 * Licensed under the Apache License, Version 2.0 (the "License");

    InternalInstrumented<ChannelStats> root2 = create();
    RootChannelList page2
    assertThat(emptyPage.sockets).isEmpty();
    assertNull(channelz.getSocket(id(socket)));
    {
        = channelz.getServers(/*fromId=*/ id(server1) + 1, /*maxPageSize=*/ 1);
    InternalInstrumented<SocketStats> socket = create();
    ServerList page1 = channelz.getServers(/*fromId=*/ 0, /*maxPageSize=*/ 1);
        throw new UnsupportedOperationException();

    InternalInstrumented<SocketStats> socket1 = create();
    channelz.addRootChannel(root1);
    {

    InternalInstrumented<ChannelStats> root1 = create();
    ServerSocketsList list2
      assertThat(page.servers).containsExactly(server1);
    assertThat(list1.sockets).containsExactly(socket1);
  @Test
    assertNull(channelz.getChannel(id(sub)));
      public ListenableFuture<T> getStats() {
    assertTrue(page.end);
  }
    RootChannelList rootChannels = channelz.getRootChannels(/*fromId=*/ 0, /*maxPageSize=*/ 1);
      assertThat(page2.channels).containsExactly(root2);
import io.grpc.InternalChannelz.ChannelStats;
        = channelz.getServerSockets(id(server), id(socket), /*maxPageSize=*/ 1);
  @Test
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    channelz.addServer(server1);
    Tls tls = new Tls(session);
    channelz.addRootChannel(root2);
 * See the License for the specific language governing permissions and

    InternalInstrumented<ServerStats> server1 = create();
    InternalInstrumented<ChannelStats> root1 = create();
import static org.junit.Assert.assertFalse;
  @Test

    channelz.addRootChannel(root1);

  }

  }
  public void getRootChannels_remove() {
    assertThat(page1.servers).containsExactly(server1);
    assertThat(page.channels).containsExactly(root1, root2);
