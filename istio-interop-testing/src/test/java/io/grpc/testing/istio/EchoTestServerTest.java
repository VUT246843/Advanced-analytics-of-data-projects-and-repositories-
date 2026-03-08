            .build();
 */

        responseObserver.onError((Throwable) response);
import io.grpc.stub.MetadataUtils;
    assertThat(lines).contains("RequestHeader=header1:value1");
import io.istio.test.Echo.EchoRequest;
    }
    assertEquals(2, echoTestServer.servers.size());
        ForwardEchoResponse.newBuilder().addOutput("line 3").build());
    echoTestServer.blockUntilShutdown();

      fail("exception expected");
    assertThat(content).contains(prefix + "RequestHeader=test-key2:test-value2");
        .setMessage("test-message1")
    assertThat(headers).hasSize(1);
    String prefix = "[" + i + " body] ";
        Grpc.newChannelBuilderForAddress("localhost", port1, InsecureChannelCredentials.create());
    List<Header> headers = receivedRequest.getHeadersList();
  public void nonGrpcForwardEchoTest() throws IOException, InterruptedException {
    assertThat(content.get(0))
}
    assertEquals(processedArgs.get("--tls"), ImmutableList.of("18443", "19443"));
            .setUrl("redis://192.168.1.1") // non grpc protocol
        null);
            .build();
import static org.junit.Assert.fail;
      responseObserver.onError(new IllegalArgumentException("Unknown type in responsesToReturn"));
          + " --port=\"8080\" --port=\"3333\" --version=\"v1\" --istio-version=3 --crt=/cert.crt"
    assertThat(forwardServiceForNonGrpc.receivedRequests).hasSize(1);
 *
    assertEquals(2, outputs.size());
    String[] splitArgs = TEST_ARGS.split(" ");
        ForwardEchoRequest.newBuilder()
import com.google.common.collect.ImmutableSet;
    metadata.put(Metadata.Key.of("header2", Metadata.ASCII_STRING_MARSHALLER), "value2");
import com.google.common.base.Splitter;
import static com.google.common.truth.Truth.assertThat;
        responseObserver.onCompleted();

      receivedRequests.add(request);

    assertEquals(1, outputs.size());
import java.util.ArrayList;
            .setQps(100)
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
    EchoRequest echoRequest = EchoRequest.newBuilder()
      "--bind_ip", "--istio-version", "--bind_localhost", "--grpc", "--tls",

        StreamObserver<ForwardEchoResponse> responseObserver) {
            .setMessage("non-grpc-forward-echo-test-message3")
 * Licensed under the Apache License, Version 2.0 (the "License");

    List<String> outputs = forwardEchoResponse.getOutputList();
                Header.newBuilder().setKey("test-key2").setValue("test-value2").build())
            "\"19443\"",

    receivedRequest = forwardServiceForNonGrpc.receivedRequests.remove(0);
    try {
    assertEquals(processedArgs.get("--bind_ip"), ImmutableList.of("18082"));
          + " --tcp=\"19090\" --port=\"18443\" --tls=18443 --tcp=\"16060\" --server_first=16060"
        "test-host",
        EchoTestServiceGrpc.newBlockingStub(channel);
    int nonGrpcEchoServerPort = nonGrpcEchoServer.getPort();
    ManagedChannelBuilder<?> channelBuilder =
import io.grpc.InsecureChannelCredentials;
import static org.junit.Assert.assertEquals;
import io.grpc.Server;

import java.util.Set;
import io.grpc.StatusRuntimeException;
/**
      validateOutput(outputs.get(i), i);

/*

        ImmutableList.of(),
    ForwardEchoResponse forwardEchoResponse = stub.forwardEcho(forwardEchoRequest);
    List<String> content = Splitter.on('\n').splitToList(output);
    nonGrpcEchoServer.shutdown();
            .addHeaders(
    echoTestServer.blockUntilShutdown();
    @Override
    int port2 = echoTestServer.servers.get(1).getPort();
    ManagedChannel channel = channelBuilder.build();
    assertThat(ports).containsExactly(17070, 17071);

        null);
    assertEquals(ImmutableList.of("192.168.1.10:7072"), processedArgs.get("--forwarding-address"));
        "test-host",
    long duration = Duration.between(start, end).toMillis();
  private static final String TEST_ARGS_PORTS =
    forwardServiceForNonGrpc.receivedRequests = new ArrayList<>();
        "test-host",
        Grpc.newChannelBuilderForAddress("localhost", port, InsecureChannelCredentials.create());
    assertThat(lines).contains("Echo=test-message1");
        ImmutableList.of(0, 0),
        Status.UNIMPLEMENTED.asRuntimeException());
    assertThat(receivedRequest.getUrl()).isEqualTo("http2://192.168.1.1");

 * Unit tests for {@link EchoTestServer}.

    ManagedChannelBuilder<?> channelBuilder =
    } catch (StatusRuntimeException e) {
    EchoTestServer echoTestServer = new EchoTestServer();

import java.time.Instant;


    assertThat(receivedRequest.getQps()).isEqualTo(100);
        ImmutableList.of(),
    forwardEchoResponse = stub.forwardEcho(forwardEchoRequest);

    Instant end = Instant.now();


        ForwardEchoRequest.newBuilder()
    ManagedChannel channel = channelBuilder.build();
            .addHeaders(
    List<String> outputs = forwardEchoResponse.getOutputList();
    ports = EchoTestServer.getPorts(processedArgs, "--grpc");
import com.google.common.collect.ImmutableList;
    forwardServiceForNonGrpc.responsesToReturn.add(
import io.istio.test.Echo.ForwardEchoResponse;
    echoTestServer.stopServers();
    assertThat(lines).contains("RequestHeader=header2:value2");
    assertEquals(processedArgs.get("--metrics"), ImmutableList.of("15014"));
    assertThat(ports).containsExactly(34012, 12034);
  }
            .setQps(100)
    EchoResponse echoResponse = stub.echo(echoRequest);
    EchoTestServiceGrpc.EchoTestServiceBlockingStub stub =

    echoTestServer.blockUntilShutdown();
 * limitations under the License.
    echoTestServer.runServers(
    assertEquals(processedArgs.get("--key"), ImmutableList.of("/cert.key"));

    echoTestServer.runServers(
    forwardEchoRequest =
    ManagedChannel channel = channelBuilder.build();

    List<Object> responsesToReturn;
    assertEquals(processedArgs.get("--grpc"), ImmutableList.of("\"17070\"", "\"17071\""));

    echoTestServer.stopServers();
            "\"18443\"",
            .addHeaders(
import io.istio.test.EchoTestServiceGrpc.EchoTestServiceImplBase;
            .setMessage("non-grpc-forward-echo-test-message2")
          + " --tcp=\"19091\" --tcp=\"16061\" --server_first=16061 --port=\"18081\""
    outputs = forwardEchoResponse.getOutputList();
            .setUrl("grpc://localhost:" + port2)
    ports = EchoTestServer.getPorts(processedArgs, "--tls");
    assertThat(duration).isAtLeast(COUNT_OF_REQUESTS_TO_FORWARD * 10L);

                Header.newBuilder().setKey("test-key3").setValue("test-value3").build())
    Set<String> lines = ImmutableSet.copyOf(echoMessage.split("\n"));
import io.istio.test.Echo.Header;


import io.grpc.InsecureServerCredentials;
        ImmutableList.of(0),
      Object response = responsesToReturn.remove(0);
            .setUrl("http2://192.168.1.1") // non grpc protocol
   */
            .withInterceptors(MetadataUtils.newAttachHeadersInterceptor(metadata));
            "\"18084\"",
import org.junit.Test;
  }
    }
public class EchoTestServerTest {
            .addHeaders(
    ForwardServiceForNonGrpcImpl forwardServiceForNonGrpc = new ForwardServiceForNonGrpcImpl();
  }
    assertEquals(processedArgs.get("--istio-version"), ImmutableList.of("3"));

        ImmutableList.of(),
      assertThat(e.getStatus()).isEqualTo(Status.UNIMPLEMENTED);
  }
package io.grpc.testing.istio;
        ForwardEchoRequest.newBuilder()
import java.util.Map;
  private static final String[] EXPECTED_KEY_SET = {
            .setCount(1)
          + " --grpc=\"17071\" --port=\"19443\" --tls=19443 --port=\"18082\" --bind_ip=18082"
            .setCount(1)
import java.io.IOException;
    metadata.put(Metadata.Key.of("header1", Metadata.ASCII_STRING_MARSHALLER), "value1");

    assertNotEquals(0, port);
          + " --tcp=\"19090\" --port=\"18443\" --tls=18443 --tcp=16060 --server_first=16060"
    EchoTestServer echoTestServer = new EchoTestServer();
    assertThat(ports).containsExactly(18080, 8080, 18081, 18082, 19443, 18083, 18084, 18085,
    assertEquals(processedArgs.get("--crt"), ImmutableList.of("/cert.crt"));
    Map<String, List<String>> processedArgs = EchoTestServer.preprocessArgs(splitArgs);
    assertThat(receivedRequest.getCount()).isEqualTo(COUNT_OF_REQUESTS_TO_FORWARD);

        ForwardEchoRequest.newBuilder()
    assertThat(outputs.get(1)).isEqualTo("line 2");
    nonGrpcEchoServer.awaitTermination(5, TimeUnit.SECONDS);
    assertThat(outputs.get(0)).isEqualTo("line 3");
            .build();

    assertThat(receivedRequest.getUrl()).isEqualTo("redis://192.168.1.1");
import java.util.List;
    assertEquals(processedArgs.get("--tcp"), ImmutableList.of("\"19090\"", "\"16060\"",
  private static class ForwardServiceForNonGrpcImpl extends EchoTestServiceImplBase {
        ImmutableList.of(),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    ForwardEchoRequest forwardEchoRequest =
import io.istio.test.EchoTestServiceGrpc;
            .setMessage("forward-echo-test-message")
            .setUrl("http://www.example.com") // non grpc protocol
  @Test
    int port1 = echoTestServer.servers.get(0).getPort();
            .setTimeoutMicros(2000_000L) // 2000 millis
        .isEqualTo(String.format("[%d] grpcecho.Echo(forward-echo-test-message)", i));
            .addHeaders(
    ports = EchoTestServer.getPorts(processedArgs, "--xds-grpc-server");
    forwardEchoRequest =
import io.grpc.Metadata;
  public void forwardEchoTest() throws IOException, InterruptedException {
    assertThat(content).contains(prefix + "StatusCode=200");
  }
    assertEquals(1, echoTestServer.servers.size());
          + " --tcp=\"19091\" --tcp=\"16061\" --server_first=16061 --port=\"18081\""

    List<ForwardEchoRequest> receivedRequests;
    public void forwardEcho(ForwardEchoRequest request,
        ImmutableList.of(0, 0),
    String[] splitArgs = TEST_ARGS_PORTS.split(" ");
        processedArgs.get("--port"),
        Grpc.newChannelBuilderForAddress("localhost", port1, InsecureChannelCredentials.create());
            .setQps(100)
import static org.junit.Assert.assertNotEquals;
            .setMessage("non-grpc-forward-echo-test-message1")
          + " --grpc=\"17071\" --port=\"19443\" --tls=\"19443\" --port=\"18082\" --bind_ip=18082"
import org.junit.runner.RunWith;
            .setCount(COUNT_OF_REQUESTS_TO_FORWARD)
    forwardServiceForNonGrpc.responsesToReturn.add(
    assertThat(receivedRequest.getMessage()).isEqualTo("non-grpc-forward-echo-test-message1");
    assertEquals(processedArgs.get("--server_first"), ImmutableList.of("16060", "16061"));

    EchoTestServiceGrpc.EchoTestServiceBlockingStub stub =
                Header.newBuilder().setKey("test-key2").setValue("test-value2").build())
        "\"19091\"","\"16061\"","\"19092\""));
import java.util.concurrent.TimeUnit;
  }
  public void echoTest() throws IOException, InterruptedException {
      "--cluster", "--key", "--tcp", "--crt", "--metrics", "--port", "--version"
        ImmutableList.of(


    assertEquals(processedArgs.keySet(), ImmutableSet.copyOf(EXPECTED_KEY_SET));
                "", false);
    assertEquals(2, echoTestServer.servers.size());
 * Copyright 2022 The gRPC Authors
          + " --key=/cert.key --xds-grpc-server=12034 --xds-grpc-server=\"34012\"";
      } else if (response instanceof ForwardEchoResponse) {
    }
  @Test
  /**
    assertEquals(processedArgs.get("--bind_localhost"), ImmutableList.of("18084"));

            .addHeaders(
            .setQps(100)
  private static void validateOutput(String output, int i) {
 * See the License for the specific language governing permissions and
            "\"18080\"",
      "--metrics=15014 --cluster=\"cluster-0\" --port=\"18080\" --grpc=\"17070\" --port=\"18085\""
    assertThat(forwardServiceForNonGrpc.receivedRequests).hasSize(1);
            .setTimeoutMicros(5000_000L) // 5000 millis
            "\"18085\"",
   * Emulate the Go Echo server that receives the non-grpc protocol requests.

        3333, 18443);
    echoTestServer.runServers(
    assertThat(lines).contains("Hostname=test-host");

    ForwardEchoRequest forwardEchoRequest =
import io.istio.test.Echo.ForwardEchoRequest;
      "--server_first", "--forwarding-address",
    Set<Integer> ports = EchoTestServer.getPorts(processedArgs, "--port");
  };
            "\"8080\"",
  @Test
        "0.0.0.0:7072",
    Map<String, List<String>> processedArgs = EchoTestServer.preprocessArgs(splitArgs);
    assertThat(headers.get(0).getKey()).isEqualTo("test-key3");
  static final int COUNT_OF_REQUESTS_TO_FORWARD = 60;
 * you may not use this file except in compliance with the License.

    assertThat(content).contains(prefix + "RequestHeader=test-key1:test-value1");
 * You may obtain a copy of the License at
          + " --port=\"18084\" --bind_localhost=18084 --tcp=\"19092\" --port=\"18083\""
    int port1 = echoTestServer.servers.get(0).getPort();
          + " --key=/cert.key --forwarding-address=192.168.1.10:7072";
            "\"3333\""));
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(receivedRequest.getCount()).isEqualTo(1);
  public void preprocessArgsPortsTest() {
                Header.newBuilder().setKey("test-key1").setValue("test-value1").build())
    assertThat(lines).contains("StatusCode=200");
        null);
            .setTimeoutMicros(2000_000L) // 2000 millis
    assertThat(content.size()).isAtLeast(7); // see echo implementation
    EchoTestServiceGrpc.EchoTestServiceBlockingStub stub =
    assertEquals(COUNT_OF_REQUESTS_TO_FORWARD, outputs.size());
    assertNotEquals(0, echoTestServer.servers.get(1).getPort());
    forwardServiceForNonGrpc.responsesToReturn.add(
    assertThat(receivedRequest.getMessage()).isEqualTo("non-grpc-forward-echo-test-message2");

    receivedRequest = forwardServiceForNonGrpc.receivedRequests.remove(0);
    assertThat(ports).containsExactly(18443, 19443);

    echoTestServer.stopServers();
    Server nonGrpcEchoServer =
        .build();
@RunWith(JUnit4.class)
            "\"18083\"",
    assertEquals(
    Instant start = Instant.now();
 *
        "0.0.0.0:7072",
import io.grpc.stub.StreamObserver;
    ForwardEchoResponse forwardEchoResponse = stub.forwardEcho(forwardEchoRequest);
import org.junit.runners.JUnit4;
    assertThat(content).contains(prefix + "RequestHeader=x-request-id:" + i);
    EchoTestServer echoTestServer = new EchoTestServer();
            .build();
        ImmutableList.of(),

                Header.newBuilder().setKey("test-key1").setValue("test-value1").build())

import io.istio.test.Echo.EchoResponse;
        EchoTestServiceGrpc.newBlockingStub(channel);
                Header.newBuilder().setKey("test-key1").setValue("test-value1").build())
  public void preprocessArgsTest() {
import java.time.Duration;
    assertThat(receivedRequest.getUrl()).isEqualTo("http://www.example.com");
            .setCount(COUNT_OF_REQUESTS_TO_FORWARD)
 *
import io.grpc.ManagedChannelBuilder;
    assertThat(lines).contains("Host=localhost:" + port);
    String echoMessage = echoResponse.getMessage();
  @Test
import io.grpc.Grpc;
        EchoTestServer.runServer(
    ForwardEchoRequest receivedRequest = forwardServiceForNonGrpc.receivedRequests.remove(0);
    assertThat(receivedRequest.getMessage()).isEqualTo("non-grpc-forward-echo-test-message3");
    int port = echoTestServer.servers.get(0).getPort();

      "--metrics=15014 --cluster=\"cluster-0\" --port=\"18080\" --grpc=17070 --port=18085"
  }
    assertEquals(processedArgs.get("--cluster"), ImmutableList.of("\"cluster-0\""));
    assertThat(headers.get(0).getValue()).isEqualTo("test-value3");

          + " --port=\"18084\" --bind_localhost=18084 --tcp=\"19092\" --port=\"18083\""

    Metadata metadata = new Metadata();
        responseObserver.onNext((ForwardEchoResponse) response);
        EchoTestServiceGrpc.newBlockingStub(channel)
    for (int i = 0; i < COUNT_OF_REQUESTS_TO_FORWARD; i++) {

    assertThat(forwardServiceForNonGrpc.receivedRequests).hasSize(1);
        "0.0.0.0:" + nonGrpcEchoServerPort,
      }
    assertThat(content).contains(prefix + "Hostname=test-host");

            0, forwardServiceForNonGrpc.bindService(), InsecureServerCredentials.create(),
      if (response instanceof Throwable) {
  private static final String TEST_ARGS =
    ManagedChannelBuilder<?> channelBuilder =
            "\"18081\"",
    assertThat(outputs.get(0)).isEqualTo("line 1");
        ForwardEchoResponse.newBuilder().addOutput("line 1").addOutput("line 2").build());
        ImmutableList.of(),
import io.grpc.ManagedChannel;
            "\"18082\"",
      ForwardEchoResponse unused = stub.forwardEcho(forwardEchoRequest);
import io.grpc.Status;
 */
            .setTimeoutMicros(2000_000L) // 2000 millis
          + " --port=\"8080\" --port=3333 --version=\"v1\" --istio-version=3 --crt=/cert.crt"
    forwardServiceForNonGrpc.responsesToReturn = new ArrayList<>();
