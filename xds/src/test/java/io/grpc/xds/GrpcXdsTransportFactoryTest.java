
  }
    public void onStatusReceived(Status status) {
import io.grpc.InsecureServerCredentials;
    @Override
 * You may obtain a copy of the License at
  public void setup() throws Exception {
          public void onError(Throwable t) {
          @Override

/*
 * Unless required by applicable law or agreed to in writing, software
    Exception expectedException = new IllegalStateException("Test cancel stream.");
            .create(
import java.util.concurrent.LinkedBlockingQueue;
    private SettableFuture<Status> endFuture = SettableFuture.create();
import com.google.common.util.concurrent.SettableFuture;
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(realStatus.getCause()).isEqualTo(expectedException);
      @Override
  public void tearDown() {
import io.grpc.stub.StreamObserver;
  private static class FakeEventHandler implements
      XdsTransportFactory.EventHandler<DiscoveryResponse> {
import io.grpc.xds.client.Bootstrapper;
          }
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest;
    xdsTransport.shutdown();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(realStatus.getDescription()).isEqualTo("Cancelled by XdsClientImpl");
 */
          @Override
                .build());
  }
      }
package io.grpc.xds;

    }
    FakeEventHandler fakeEventHandler = new FakeEventHandler();
import io.grpc.Grpc;
import org.junit.Test;
        StreamObserver<DiscoveryRequest> requestObserver = new StreamObserver<DiscoveryRequest>() {
  private Server server;

  }
import java.util.concurrent.BlockingQueue;
    server = Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())
                .setVersionInfo(value.getVersionInfo())
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse;
import org.junit.runner.RunWith;
 *
                    "localhost:" + server.getPort(), InsecureChannelCredentials.create()));
      ready.set(true);

        DiscoveryRequest.newBuilder().setVersionInfo("v1").setResponseNonce("2024").build());
          public void onCompleted() {
import io.grpc.Status;
    };

 *
import org.junit.runners.JUnit4;

          }
@RunWith(JUnit4.class)
 * you may not use this file except in compliance with the License.
        .start();
  private BindableService echoAdsService() {
    assertThat(response.getNonce()).isEqualTo("2024");
      public StreamObserver<DiscoveryRequest> streamAggregatedResources(

  }
import io.grpc.BindableService;
 * See the License for the specific language governing permissions and
}
    private final BlockingQueue<DiscoveryResponse> respQ = new LinkedBlockingQueue<>();
 * Copyright 2024 The gRPC Authors
            responseObserver.onError(t);
      endFuture.set(status);

  public void callApis() throws Exception {
        .addService(echoAdsService())
public class GrpcXdsTransportFactoryTest {
        AggregatedDiscoveryServiceGrpc.getStreamAggregatedResourcesMethod();
    MethodDescriptor<DiscoveryRequest, DiscoveryResponse> methodDescriptor =
import java.util.concurrent.TimeUnit;
    @Override
import io.grpc.xds.client.XdsTransportFactory;
  @After
    private SettableFuture<Boolean> ready = SettableFuture.create();
    DiscoveryResponse response = fakeEventHandler.respQ.poll(5000, TimeUnit.MILLISECONDS);
    }
 *
            responseObserver.onNext(DiscoveryResponse.newBuilder()
  @Test
    server.shutdown();
 *     http://www.apache.org/licenses/LICENSE-2.0
        .build()
        return requestObserver;

    streamingCall.sendMessage(
          final StreamObserver<DiscoveryResponse> responseObserver) {
        xdsTransport.createStreamingCall(methodDescriptor.getFullMethodName(),
 * limitations under the License.
  @Before
    streamingCall.sendError(expectedException);
import io.envoyproxy.envoy.service.discovery.v3.AggregatedDiscoveryServiceGrpc;
import io.grpc.Server;

    }
            responseObserver.onCompleted();
    @Override
  }
    streamingCall.start(fakeEventHandler);
    public void onRecvMessage(DiscoveryResponse message) {
    XdsTransportFactory.XdsTransport xdsTransport =

      respQ.offer(message);
    public void onReady() {
        };
          @Override
    return new AggregatedDiscoveryServiceGrpc.AggregatedDiscoveryServiceImplBase() {
          public void onNext(DiscoveryRequest value) {
    assertThat(response.getVersionInfo()).isEqualTo("v1");
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.After;

    assertThat(fakeEventHandler.ready.get(5000, TimeUnit.MILLISECONDS)).isTrue();
import io.grpc.InsecureChannelCredentials;
        new GrpcXdsTransportFactory(null)
import static com.google.common.truth.Truth.assertThat;


    Status realStatus = fakeEventHandler.endFuture.get(5000, TimeUnit.MILLISECONDS);
          }

        methodDescriptor.getRequestMarshaller(), methodDescriptor.getResponseMarshaller());
import org.junit.Before;
    assertThat(realStatus.getCode()).isEqualTo(Status.CANCELLED.getCode());
    XdsTransportFactory.StreamingCall<DiscoveryRequest, DiscoveryResponse> streamingCall =
                .setNonce(value.getResponseNonce())
import io.grpc.MethodDescriptor;

                Bootstrapper.ServerInfo.create(
