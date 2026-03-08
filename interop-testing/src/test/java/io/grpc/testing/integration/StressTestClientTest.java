        .build();

  public final Timeout globalTimeout = Timeout.seconds(15);
    StressTestClient client = new StressTestClient();
      GaugeResponse gauge1 =

  }
    assertEquals("foo.test.google.fr", client.serverHostOverride());
    // Connect to the metrics service
import static org.junit.Assert.assertTrue;


    assertEquals(1, client.channelsPerServer());
  @Test
 * limitations under the License.
          "localhost:" + client.getMetricServerPort(), InsecureChannelCredentials.create())
      assertEquals(gaugeName, gauge1.getName());
 * distributed under the License is distributed on an "AS IS" BASIS,
        "--test_cases=empty_unary:20,large_unary:50,server_streaming:30",

    assertTrue(client.useTls());
  public void gaugesShouldBeExported() throws Exception {
      allGauges = ImmutableList.copyOf(stub.getAllGauges(EmptyMessage.getDefaultInstance()));
import org.junit.Test;
 *     http://www.apache.org/licenses/LICENSE-2.0

        new TestCaseWeightPair(TestCases.EMPTY_UNARY, 20),
import io.grpc.testing.integration.Metrics.GaugeResponse;

          stub.getGauge(Metrics.GaugeRequest.newBuilder().setName(gaugeName).build());

import org.junit.runners.JUnit4;
    while (allGauges.size() < gaugeNames.size()) {
        "--num_channels_per_server=10",
 * Copyright 2016 The gRPC Authors
    });
public class StressTestClientTest {
    assertEquals(addresses, client.addresses());
    List<TestCaseWeightPair> testCases = Arrays.asList(
    assertNull(client.customCredentialsType());
        "/stress_test/server_0/channel_0/stub_1/qps");
    assertEquals(20, client.durationSecs());
import java.util.List;
 *
import static org.junit.Assert.assertNull;
  public void ipv6AddressesShouldBeSupported() {
    assertEquals(2, client.addresses().size());
  @Test
    }
import io.grpc.testing.integration.Metrics.EmptyMessage;
import io.grpc.InsecureChannelCredentials;
import org.junit.rules.Timeout;
      assertTrue("qps: " + gauge1.getLongValue(), gauge1.getLongValue() > 0);
  }
    assertEquals("google_default_credentials", client.customCredentialsType());
        ImmutableList.copyOf(stub.getAllGauges(EmptyMessage.getDefaultInstance()));

    ManagedChannel ch = Grpc.newChannelBuilder(

    TestServiceServer server = new TestServiceServer();
 */
  public void defaults() {
import static com.google.common.collect.Sets.newHashSet;
        "--server_addresses=localhost:8080,localhost:8081,localhost:8082",
    assertEquals(-1, client.durationSecs());
 * See the License for the specific language governing permissions and
        "--server_host_override=foo.test.google.fr",
    assertTrue("gauges: " + gaugeNames, gaugeNames.isEmpty());
        "--metrics_log_rate_secs=60"
import org.junit.Rule;
      assertTrue("gaugeName: " + gaugeName, gaugeNames.contains(gaugeName));
        new TestCaseWeightPair(TestCases.LARGE_UNARY, 50),

    assertEquals(testCases, client.testCaseWeightPairs());
 * you may not use this file except in compliance with the License.

    assertEquals(-1, client.metricsLogRateSecs());
    server.start();
        "--custom_credentials_type=google_default_credentials",
    List<InetSocketAddress> addresses = Arrays.asList(new InetSocketAddress("localhost", 8080),
  }
    assertTrue(client.useTestCa());
}
        "--num_stubs_per_channel=5",
    assertEquals(9090, client.metricsPort());

        "--metrics_port=9090",

    assertTrue(client.testCaseWeightPairs().isEmpty());
    StressTestClient client = new StressTestClient();
    assertEquals(8081, client.metricsPort());
    assertEquals(new InetSocketAddress("0:0:0:0:0:0:0:1", 8080), client.addresses().get(0));
      gaugeNames.remove(gauge.getName());
 *

    client.parseArgs(new String[] {

import io.grpc.Grpc;
        "--use_test_ca=true",
    server.stop();
    }
/** Unit tests for {@link StressTestClient}. */
import io.grpc.testing.integration.StressTestClient.TestCaseWeightPair;
import org.junit.runner.RunWith;
    client.parseArgs(new String[] {

    Set<String> gaugeNames = newHashSet("/stress_test/server_0/channel_0/stub_0/qps",
  @Test
import java.util.Set;

    List<GaugeResponse> allGauges =
      String gaugeName = gauge.getName();


    client.startMetricsService();
import static org.junit.Assert.assertEquals;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        new TestCaseWeightPair(TestCases.SERVER_STREAMING, 30));
import static java.util.Collections.singletonList;
    assertEquals(5, client.stubsPerChannel());
        "--num_stubs_per_channel=2"});
    assertEquals(60, client.metricsLogRateSecs());
package io.grpc.testing.integration;
    client.parseArgs(new String[] {"--test_cases=empty_unary:1",
 * You may obtain a copy of the License at
 *

    assertEquals(new InetSocketAddress("1:2:3:4:f:e:a:b", 8083), client.addresses().get(1));
        "--use_test_ca=true",
        "--use_tls=true",
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Rule
  public void allCommandlineSwitchesAreSupported() {
        "--server_host_override=foo.test.google.fr",
        new InetSocketAddress("localhost", 8081), new InetSocketAddress("localhost", 8082));

import io.grpc.ManagedChannel;
    assertEquals(10, client.channelsPerServer());
 * Unless required by applicable law or agreed to in writing, software
import java.util.Arrays;
    // Wait until gauges have been exported
/*
    MetricsServiceGrpc.MetricsServiceBlockingStub stub = MetricsServiceGrpc.newBlockingStub(ch);
        "--use_tls=true",
  @Test
  }

    assertEquals(singletonList(new InetSocketAddress("localhost", 8080)), client.addresses());
    for (GaugeResponse gauge : allGauges) {
    assertEquals(1, client.stubsPerChannel());
        "--test_duration_secs=20",
import java.net.InetSocketAddress;


@RunWith(JUnit4.class)
import com.google.common.collect.ImmutableList;
    client.runStressTest();
    StressTestClient client = new StressTestClient();
    server.parseArgs(new String[]{"--port=" + 0, "--use_tls=true"});
      assertTrue("qps: " + gauge.getLongValue(), gauge.getLongValue() > 0);
    client.shutdown();
    StressTestClient client = new StressTestClient();
        "--server_addresses=[0:0:0:0:0:0:0:1]:8080,[1:2:3:4:f:e:a:b]:8083"});
        "--server_addresses=localhost:" + server.getPort(), "--metrics_port=" + 0,
      Thread.sleep(100);
