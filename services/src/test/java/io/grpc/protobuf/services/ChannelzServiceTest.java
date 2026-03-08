 *
        observer);
    return response.getValue();
import io.grpc.channelz.v1.GetServersResponse;
        GetTopChannelsResponse.newBuilder().setEnd(true).build(),
  @Test
    @SuppressWarnings("unchecked")
    assertSocketNotFound(socket.getLogId().getId());
  @Test
  }

 * See the License for the specific language governing permissions and
  public void getSocket() throws Exception {
    assertEquals(
            .setEnd(true)
  }
import static org.mockito.Mockito.mock;

    return response.getValue();
  private void assertChannelNotFound(long id) {
 */
    StreamObserver<GetServerResponse> observer = mock(StreamObserver.class);
            .newBuilder()
    assertEquals(
    StreamObserver<GetSocketResponse> observer = mock(StreamObserver.class);
    verify(observer).onCompleted();
    verify(observer).onNext(response.capture());
import io.grpc.channelz.v1.GetChannelResponse;
            .setServer(ChannelzProtoUtil.toServer(server))
  }
  public void getServers_empty() {
  private GetServerResponse getServerHelper(long id) {
            .build(),
import io.grpc.channelz.v1.GetTopChannelsResponse;
    @SuppressWarnings("unchecked")

  // small value to force pagination
  @Test
public class ChannelzServiceTest {
        GetChannelResponse
    TestChannel root = new TestChannel();

        getTopChannelHelper(0));
 * Licensed under the Apache License, Version 2.0 (the "License");
            .addChannel(ChannelzProtoUtil.toChannel(root))
    assertSubchannelNotFound(subchannel.getLogId().getId());
import io.grpc.InternalChannelz;
  }
    service.getChannel(GetChannelRequest.newBuilder().setChannelId(id).build(), observer);
  private ChannelzService service = new ChannelzService(channelz, MAX_PAGE_SIZE);
 * Copyright 2018 The gRPC Authors
    assertEquals(
    assertEquals(
 *
import io.grpc.channelz.v1.GetSocketRequest;
  }
            .build(),
    verify(observer).onCompleted();
    channelz.addRootChannel(root);
        GetSocketResponse
  @Test
  @Test
    service.getSubchannel(GetSubchannelRequest.newBuilder().setSubchannelId(id).build(), observer);
    assertEquals(
    TestServer server = new TestServer();
  private GetSubchannelResponse getSubchannelHelper(long id) {
    TestChannel subchannel = new TestChannel();
    StreamObserver<GetChannelResponse> observer = mock(StreamObserver.class);
    ArgumentCaptor<Exception> exceptionCaptor = ArgumentCaptor.forClass(Exception.class);
@RunWith(JUnit4.class)
import org.junit.Test;
            .addServer(ChannelzProtoUtil.toServer(server))
    Status s = Status.fromThrowable(exceptionCaptor.getValue());
            .newBuilder()

    StreamObserver<GetSubchannelResponse> observer = mock(StreamObserver.class);
    channelz.addSubchannel(subchannel);
import io.grpc.channelz.v1.GetSubchannelRequest;
import static org.junit.Assert.assertEquals;
    service.getServer(GetServerRequest.newBuilder().setServerId(id).build(), observer);
 *
  @Test
 * Unless required by applicable law or agreed to in writing, software

    @SuppressWarnings("unchecked")

  public void getChannel() throws ExecutionException, InterruptedException {
    ArgumentCaptor<Exception> exceptionCaptor = ArgumentCaptor.forClass(Exception.class);
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
        GetTopChannelsResponse

 * You may obtain a copy of the License at
    verify(observer).onNext(response.capture());
    ArgumentCaptor<GetSocketResponse> response
    StreamObserver<GetTopChannelsResponse> observer = mock(StreamObserver.class);
import io.grpc.channelz.v1.GetSubchannelResponse;
/*
    service.getServers(


  public void getServers_onePage() throws Exception {
    verify(observer).onNext(response.capture());
import static org.mockito.Mockito.verify;
    service.getSocket(GetSocketRequest.newBuilder().setSocketId(id).build(), observer);
import io.grpc.channelz.v1.GetServersRequest;
  public void getTopChannels_empty() {
    return responseCaptor.getValue();
        GetTopChannelsRequest.newBuilder().setStartChannelId(startId).build(),
  public void getTopChannels_onePage() throws Exception {
        = ArgumentCaptor.forClass(GetSubchannelResponse.class);
package io.grpc.protobuf.services;
        = ArgumentCaptor.forClass(GetSocketResponse.class);

  private GetServersResponse getServersHelper(long startId) {
    verify(observer).onError(exceptionCaptor.capture());
import io.grpc.stub.StreamObserver;
    assertWithMessage(s.toString()).that(s.getCode()).isEqualTo(Status.Code.NOT_FOUND);
    assertWithMessage(s.toString()).that(s.getCode()).isEqualTo(Status.Code.NOT_FOUND);

    assertEquals(
    channelz.addClientSocket(socket);
    StreamObserver<GetSocketResponse> observer = mock(StreamObserver.class);
        getSocketHelper(socket.getLogId().getId()));


import static com.google.common.truth.Truth.assertWithMessage;

    StreamObserver<GetSubchannelResponse> observer = mock(StreamObserver.class);



            .newBuilder()
  private void assertServerNotFound(long id) {
        getServersHelper(0));
    TestSocket socket = new TestSocket();
    verify(observer).onError(exceptionCaptor.capture());
  private GetSocketResponse getSocketHelper(long id) {
  private static final int MAX_PAGE_SIZE = 1;
    TestChannel root = new TestChannel();
  }
 * limitations under the License.
  }
            .build(),
  public void getServer() throws ExecutionException, InterruptedException {

    Status s = Status.fromThrowable(exceptionCaptor.getValue());
    assertServerNotFound(server.getLogId().getId());
  }

import io.grpc.Status;
import io.grpc.channelz.v1.GetSocketResponse;
            .setSocket(ChannelzProtoUtil.toSocket(socket))
    StreamObserver<GetChannelResponse> observer = mock(StreamObserver.class);
    assertEquals(

}
    ArgumentCaptor<GetServersResponse> responseCaptor
    TestServer server = new TestServer();
    verify(observer).onCompleted();
        = ArgumentCaptor.forClass(GetTopChannelsResponse.class);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertChannelNotFound(root.getLogId().getId());
  private final InternalChannelz channelz = new InternalChannelz();
    ArgumentCaptor<Exception> exceptionCaptor = ArgumentCaptor.forClass(Exception.class);


    Status s = Status.fromThrowable(exceptionCaptor.getValue());
    Status s = Status.fromThrowable(exceptionCaptor.getValue());
    return response.getValue();
    verify(observer).onNext(response.capture());

  }
    assertWithMessage(s.toString()).that(s.getCode()).isEqualTo(Status.Code.NOT_FOUND);
import io.grpc.protobuf.services.ChannelzTestHelper.TestSocket;
  }
        getServerHelper(server.getLogId().getId()));
        GetSubchannelResponse
    assertSubchannelNotFound(subchannel.getLogId().getId());
  private GetChannelResponse getChannelHelper(long id) {
    @SuppressWarnings("unchecked")
        = ArgumentCaptor.forClass(GetServersResponse.class);
    StreamObserver<GetServerResponse> observer = mock(StreamObserver.class);
            .newBuilder()
    channelz.removeClientSocket(socket);
  }
 * you may not use this file except in compliance with the License.
    assertServerNotFound(server.getLogId().getId());
    channelz.removeRootChannel(root);
        observer);
    assertSocketNotFound(socket.getLogId().getId());
            .build(),
    channelz.addServer(server);
    ArgumentCaptor<GetChannelResponse> response
    @SuppressWarnings("unchecked")
            .newBuilder()
        GetServerResponse
import org.mockito.ArgumentCaptor;
    service.getChannel(GetChannelRequest.newBuilder().setChannelId(id).build(), observer);
    ArgumentCaptor<GetSubchannelResponse> response
        getServersHelper(0));

  private void assertSubchannelNotFound(long id) {
        = ArgumentCaptor.forClass(GetChannelResponse.class);
  @Test
    StreamObserver<GetServersResponse> observer = mock(StreamObserver.class);
import io.grpc.channelz.v1.GetChannelRequest;

import java.util.concurrent.ExecutionException;

        getTopChannelHelper(0));
    @SuppressWarnings("unchecked")
    verify(observer).onError(exceptionCaptor.capture());
  @Test
  private void assertSocketNotFound(long id) {
            .setSubchannel(ChannelzProtoUtil.toSubchannel(subchannel))
  }
    verify(observer).onNext(responseCaptor.capture());
  }
import io.grpc.channelz.v1.GetServerRequest;
  }
  }
            .newBuilder()
  private GetTopChannelsResponse getTopChannelHelper(long startId) {
  public void getSubchannel() throws Exception {

  }
import io.grpc.channelz.v1.GetServerResponse;
    channelz.removeSubchannel(subchannel);
        GetServersResponse.newBuilder().setEnd(true).build(),
    verify(observer).onError(exceptionCaptor.capture());
    verify(observer).onCompleted();
    @SuppressWarnings("unchecked")

    channelz.addRootChannel(root);
            .build(),
    ArgumentCaptor<GetTopChannelsResponse> responseCaptor
    service.getSubchannel(GetSubchannelRequest.newBuilder().setSubchannelId(id).build(), observer);
    @SuppressWarnings("unchecked")
    assertChannelNotFound(root.getLogId().getId());
    channelz.removeServer(server);
            .build(),
    service.getTopChannels(
        getChannelHelper(root.getLogId().getId()));
    @SuppressWarnings("unchecked")
    service.getSocket(GetSocketRequest.newBuilder().setSocketId(id).build(), observer);
            .setEnd(true)
    verify(observer).onNext(responseCaptor.capture());
            .setChannel(ChannelzProtoUtil.toChannel(root))
    @SuppressWarnings("unchecked")

import io.grpc.protobuf.services.ChannelzTestHelper.TestChannel;
        getSubchannelHelper(subchannel.getLogId().getId()));
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.channelz.v1.GetTopChannelsRequest;

    assertWithMessage(s.toString()).that(s.getCode()).isEqualTo(Status.Code.NOT_FOUND);
import org.junit.runner.RunWith;
    return responseCaptor.getValue();
    service.getServer(GetServerRequest.newBuilder().setServerId(id).build(), observer);
    ArgumentCaptor<Exception> exceptionCaptor = ArgumentCaptor.forClass(Exception.class);
    verify(observer).onCompleted();
import org.junit.runners.JUnit4;
    assertEquals(
    return response.getValue();
    verify(observer).onCompleted();
        GetServersRequest.newBuilder().setStartServerId(startId).build(),
import io.grpc.protobuf.services.ChannelzTestHelper.TestServer;

    channelz.addServer(server);

  }
        GetServersResponse
    ArgumentCaptor<GetServerResponse> response = ArgumentCaptor.forClass(GetServerResponse.class);

