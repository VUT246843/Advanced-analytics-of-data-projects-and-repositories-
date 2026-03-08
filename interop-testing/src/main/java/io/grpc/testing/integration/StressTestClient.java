          testCasesSinceLastMetricsCollection = 0;
  }
  @SuppressWarnings("FutureReturnValueIgnored")
        } catch (Exception ex) {
    ManagedChannelBuilder<?> builder;



      } else if ("custom_credentials_type".equals(key)) {
        long totalQps = 0;
      }
      /**

import io.grpc.ServerBuilder;
      return testCase.equals(that.testCase) && weight == that.weight;
    return durationSecs;
      Preconditions.checkArgument(durationSec >= -1, "durationSec must be gte -1.");

        throw new IllegalArgumentException("Illegal tuple format: '" + tupleStr + "'");
        for (TestCaseWeightPair testCaseWeightPair : testCaseWeightPairs) {
        channels.add(channel);
import java.util.concurrent.ScheduledExecutorService;
        }
      TestCases nextTestCase() {
  int channelsPerServer() {
      int weight = Integer.valueOf(nameWeight.get(1));
        metricsServer.shutdownNow();
      }
  void parseArgs(String[] args) {
      } else if ("metrics_port".equals(key)) {
          Worker worker =
 * You may obtain a copy of the License at
      Thread.currentThread().setName(gaugeName);
    try {

  }

      if ("help".equals(key)) {
              + "\n  --custom_credentials_type      Custom credentials type to use. Default "

  }
      @Override

        throw new UnsupportedOperationException();
              + "\n  --test_cases=<testcase_1:w_1>,<testcase_2:w_2>...<testcase_n:w_n>"
      System.exit(1);
  @VisibleForTesting
      tuples.add(asList(part0, part1));
    @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
          break;
  }
      WeightedTestCaseSelector(List<TestCaseWeightPair> testCaseWeightPairs) {
        durationSecs = Integer.valueOf(value);
        if (durationSecs >= METRICS_COLLECTION_INTERVAL_SECS) {
        usage = true;
    // Attempt an orderly shutdown, if the JVM is shutdown via a signal.
 * specifications</a> of the gRPC stress testing framework.
    }

        .start();
          tester.serverStreaming();
    }

      // Simplify debugging if the worker crashes / never terminates.
        usage = true;
    private void runTestCase(Tester tester, TestCases testCase) throws Exception {
  List<InetSocketAddress> addresses() {
        throw new RuntimeException(e);
          tester.unimplementedMethod();
        useTls = Boolean.parseBoolean(value);
  private final AtomicLong totalCallCount = new AtomicLong(0);
            "Unknown custom credentials: " + customCredentialsType);
    public boolean equals(Object other) {
        metricsPort = Integer.valueOf(value);

    }
          log.info("GAUGE: " + gauge);
 *
      tester.setEnableClientStreamTracers(false);
package io.grpc.testing.integration;
      }
      try {
import java.util.concurrent.atomic.AtomicLong;
import java.net.URISyntaxException;
      if (!arg.startsWith("--")) {
              .build();
      client.runStressTest();
      }
import java.util.concurrent.ConcurrentHashMap;


      protected int operationTimeoutMillis() {
    } finally {
    }
    return testCaseWeightPairs;
              + "\n"
  void startMetricsLogging() {
      if (customCredentialsType.equals("google_default_credentials")) {
  private static final int WORKER_GRACE_PERIOD_SECS = 30;
    threadpool = MoreExecutors.listeningDecorator(newFixedThreadPool(numThreads));
    } else {
      protected boolean metricsExpected() {
              + " testcase is run."
  }
      // Number of interop testcases run since the last time metrics have been updated.
      addresses.add(new InetSocketAddress(name, port));

        log.info("TOTAL QPS: " + totalQps);
  /**
    }
        channelCredentials = GoogleDefaultChannelCredentials.create();
        try {
      serverIdx++;
   * Service that exports the QPS metrics of the stress test.
      String part1 = tupleStr.substring(splitIdx + 1);
      }
      protected ManagedChannelBuilder<?> createChannelBuilder() {
import io.grpc.InsecureChannelCredentials;
  @VisibleForTesting
        ch.awaitTermination(1, SECONDS);

        return Worker.this.channel;
   * A stress test worker. Every stub has its own stress test worker.
        StreamObserver<Metrics.GaugeResponse> responseObserver) {
  private List<InetSocketAddress> addresses =
  @VisibleForTesting
  void runStressTest() throws Exception {
        case CANCEL_AFTER_FIRST_RESPONSE: {
import io.grpc.Server;

        responseObserver.onError(new StatusException(Status.NOT_FOUND));

    }
        client.shutdown();
    private final List<TestCaseWeightPair> testCaseWeightPairs;
   */

      log.log(Level.WARNING, "The stress test client encountered an error!", e);
              .setLongValue(qps)
      // heap in no time in a long running stress test with many requests.
        for (int j = 0; j < stubsPerChannel; j++) {
        System.err.println("Unknown argument: " + key);
        // Don't enforce a timeout when using the interop tests for the stress test client.

          tester.largeUnary();
  }

      String part0 = tupleStr.substring(0, splitIdx);
  }
    shutdown = true;
        int durationSec, String gaugeName) {
          break;
        return testCases.next();
    Preconditions.checkState(!shutdown, "client was shutdown.");
        break;

              .setName(gaugeName)
      }
        }
    }
  void shutdown() {

      channelCredentials = InsecureChannelCredentials.create();
 * Copyright 2016 The gRPC Authors
      // The client stream tracers that AbstractInteropTest installs by default would fill up the
    return builder.toString();
      for (int i = 0; i < channelsPerServer; i++) {
        channelsPerServer = Integer.valueOf(value);
    }
  private ManagedChannel createChannel(InetSocketAddress address) {

  @VisibleForTesting
          }
    String serverAddresses = "";
      } else if ("test_duration_secs".equals(key)) {
      } else {
import java.util.Iterator;
    } else {
  @VisibleForTesting
       */
      client.startMetricsService();
  }
import java.io.IOException;
    return tuples;
  void startMetricsService() throws IOException {
      } else if ("use_test_ca".equals(key)) {
          runTestCase(tester, testCaseSelector.nextTestCase());
  @VisibleForTesting
  }
    }
          break;
   */

        }
        }
 */
    private double computeDurationSecs(long lastMetricsCollectionTime) {

      builder = Grpc.newChannelBuilder(address.getHostString(), channelCredentials);
   * List of futures that {@link #blockUntilStressTestComplete()} waits for.
import io.grpc.Status;
      builder.append("\n      ")
        StreamObserver<Metrics.GaugeResponse> responseObserver) {

    for (ManagedChannel ch : channels) {
        serverAddresses = value;
              + "\n  --metrics_log_rate_secs=INT    The rate (in secs) to log collected metrics"
      log.log(Level.WARNING, "Error shutting down metrics service!", t);
   */
  private int durationSecs = -1;
      } else if ("metrics_log_rate_secs".equals(key)) {

 * A stress test client following the
    for (String tupleStr : Splitter.on(',').split(str)) {
    private final String gaugeName;
          Preconditions.checkNotNull(testCaseWeightPairs, "testCaseWeightPairs");
  String serverHostOverride() {
      testCaseWeightPairs.add(new TestCaseWeightPair(testCase, weight));
    }
    public void getGauge(Metrics.GaugeRequest request,
          tester.timeoutOnSleepingServer();

        }
    int numChannels = addresses.size() * channelsPerServer;
      if (gauge != null) {

 *     http://www.apache.org/licenses/LICENSE-2.0
  @VisibleForTesting
        useTestCa = Boolean.parseBoolean(value);
              + "\n    List of <testcase,weight> tuples. Weight is the relative frequency at which"
        return false;
            totalQps += gauge.getLongValue();
  }
        channelCredentials = TlsChannelCredentials.create();
      } catch (URISyntaxException e) {
    }
        }
      this.durationSec = durationSec == -1 ? null : durationSec;
  @VisibleForTesting

      if (metricsLoggingThreadpool != null) {


import com.google.common.util.concurrent.ListeningExecutorService;
      final Iterator<TestCases> testCases;
    List<String> tmp = new ArrayList<>();
import io.grpc.TlsChannelCredentials;
    private static final long METRICS_COLLECTION_INTERVAL_SECS = 5;
      } else if ("num_stubs_per_channel".equals(key)) {
      }

import java.util.ArrayList;

          break;
          throw new RuntimeException(ex);
    for (InetSocketAddress address : addresses) {
      @Override
      client.startMetricsLogging();
    }
      new ArrayList<>();
import com.google.common.base.Joiner;

  private ScheduledExecutorService metricsLoggingThreadpool;

    if (durationSecs == -1) {
      StressTestClient c = new StressTestClient();
    for (TestCases testCase : TestCases.values()) {

  @VisibleForTesting
      TestCases testCase = TestCases.fromString(nameWeight.get(0));
    for (List<String> namePort : parseCommaSeparatedTuples(addressesStr)) {

  private final Map<String, Metrics.GaugeResponse> gauges =
    }
      int splitIdx = tupleStr.lastIndexOf(':');
   * The main application allowing this client to be launched from the command line.
  }
  }
          long qps = (long) Math.ceil(testCasesSinceLastMetricsCollection / durationSecs);
    return customCredentialsType;
      builder.overrideAuthority(serverHostOverride);
          channelCredentials);
          .append(testCase.description());
      String gaugeName = request.getName();
  static class TestCaseWeightPair {
import io.grpc.ChannelCredentials;
          workerFutures.add(threadpool.submit(worker));
        case CANCEL_AFTER_BEGIN: {
import static java.util.Collections.shuffle;
      log.log(Level.INFO, "Total calls made: " + client.getTotalCallCount());
/*


              + "\n  --use_test_ca=true|false       Whether to trust our fake CA. Requires"

import io.grpc.alts.ComputeEngineChannelCredentials;
  @VisibleForTesting
import com.google.common.util.concurrent.Futures;
  private static String validTestCasesHelpText() {
    @Override
   */
  public static void main(String... args) throws Exception {
          if (gauge.getName().endsWith("/qps")) {
              + "\n                                 Defaults to server host"
    }
    public void run() {

  }
    Worker(ManagedChannel channel, List<TestCaseWeightPair> testCaseWeightPairs,
  int getMetricServerPort() {
import java.util.logging.Level;
              + "\n  --test_duration_secs=SECONDS   '-1' for no limit. Default: " + c.durationSecs

  @VisibleForTesting
      }
      }, metricsLogRateSecs, metricsLogRateSecs, SECONDS);
import io.grpc.StatusException;
  private Server metricsServer;

  }
    } else if (useTls) {
    return testCaseWeightPairs;
        .addService(new MetricsServiceImpl())
              + "\n  --metrics_port=PORT            Listening port of the metrics server."
      }
        responseObserver.onNext(gauge);
  private volatile boolean shutdown;
          tester.cancelAfterFirstResponse();
    return serverHostOverride;
        metricsLogRateSecs = Integer.valueOf(value);
  /**
          break;
      }
        customCredentialsType = value;
      if (parts.length != 2) {
        double durationSecs = computeDurationSecs(lastMetricsCollectionTime);
      long lastMetricsCollectionTime = initLastMetricsCollectionTime();
        testCaseWeightPairs = parseTestCases(value);
        responseObserver.onCompleted();
      Preconditions.checkArgument(weight >= 0, "weight must be positive.");
import io.grpc.testing.TlsTesting;
      tester.setUp();

 *
    }
              .build();
        case LARGE_UNARY:
        }
      for (Metrics.GaugeResponse gauge : gauges.values()) {

    return metricsServer.getPort();

      }
      if ("server_addresses".equals(key)) {
      responseObserver.onCompleted();
  }
  private static List<TestCaseWeightPair> parseTestCases(String testCasesStr) {
      protected ManagedChannel createChannel() {
    }
        case EMPTY_STREAM:
import io.grpc.ManagedChannel;
      @Override
    }
  @VisibleForTesting
import com.google.common.base.Preconditions;
        totalCallCount.incrementAndGet();
  int metricsLogRateSecs() {
    List<List<String>> tuples = new ArrayList<>();
      while (!Thread.currentThread().isInterrupted() && !shutdown
    }
        }
          for (int i = 0; i < testCaseWeightPair.weight; i++) {
 * limitations under the License.
      @Override
              + validTestCasesHelpText()
    for (String arg : args) {

  private final List<ListenableFuture<?>> workerFutures =
              + "\n  --use_tls=true|false           Whether to use TLS. Default: " + c.useTls
          gauges.put(gaugeName, gauge);
        for (Metrics.GaugeResponse gauge : gauges.values()) {
import com.google.common.annotations.VisibleForTesting;
          tester.cancelAfterBegin();
          tester.emptyUnary();
              + "\n  --num_channels_per_server=INT  Number of connections to each server address."
    List<TestCaseWeightPair> testCaseWeightPairs = new ArrayList<>();
    TestCaseWeightPair(TestCases testCase, int weight) {

  @VisibleForTesting
              + c.customCredentialsType
    return totalCallCount.get();
          .append(strTestcase)
      String strTestcase = testCase.toString();

              + " Default: " + c.channelsPerServer
import io.grpc.stub.StreamObserver;
      // TODO(buchgr): Implement tests requiring auth, once C++ supports it.

      }
              + " --use_tls=true"
      WeightedTestCaseSelector testCaseSelector = new WeightedTestCaseSelector(testCaseWeightPairs);
        return false;
    }
    Runtime.getRuntime().addShutdownHook(new Thread() {

        Preconditions.checkNotNull(testCaseWeightPairs, "testCaseWeightPairs");


import java.util.logging.Logger;
}
    try {

      }
      String key = parts[0];
  private long getTotalCallCount() {
    List<InetSocketAddress> addresses = new ArrayList<>();
      new ConcurrentHashMap<>();
              .newBuilder()
  private boolean useTestCa = false;
              .trustManager(TlsTesting.loadCert("ca.pem"))
    try {
      f.get(durationSecs + WORKER_GRACE_PERIOD_SECS, SECONDS);
  @VisibleForTesting

          break;
    }
    if (address.getPort() == 0) {
        stubsPerChannel = Integer.valueOf(value);


        testCasesSinceLastMetricsCollection++;
    private long initLastMetricsCollectionTime() {
      }
  private static List<List<String>> parseCommaSeparatedTuples(String str) {
      this.testCase = Preconditions.checkNotNull(testCase, "testCase");
 * distributed under the License is distributed on an "AS IS" BASIS,
        // TODO(zhangkun83): we may want to enable the real google Instrumentation implementation in
      } else if ("use_tls".equals(key)) {
  private static final Logger log = Logger.getLogger(StressTestClient.class.getName());
  private List<TestCaseWeightPair> testCaseWeightPairs = new ArrayList<>();
        }
        channelCredentials = ComputeEngineChannelCredentials.create();
  }
    }
  private int metricsLogRateSecs = -1;
          "Usage: [ARGS...]"
    }
        log.log(Level.WARNING, "Error shutting down channel!", t);
    if (metricsLogRateSecs > -1) {

    Preconditions.checkState(!shutdown, "client was shutdown.");
  }
        // stress tests.
    if (customCredentialsType != null) {
  boolean useTestCa() {
  int metricsPort() {
    try {

        // Fixes https://github.com/grpc/grpc-java/issues/1812
  private int stubsPerChannel = 1;
              + "\n    Default: " + serverAddressesToString(c.addresses)
    final int weight;
      }
        threadpool.shutdownNow();
      client.shutdown();
    } catch (Exception e) {
        case UNIMPLEMENTED_SERVICE: {
  @VisibleForTesting
        case SERVER_STREAMING:

  }
      if (useTestCa) {
        usage = true;
    return metricsLogRateSecs;

       * Randomly shuffled and cyclic sequence that contains each testcase proportionally
        return Integer.MAX_VALUE;
      }
      } else {
      return System.nanoTime() - SECONDS.toNanos(METRICS_COLLECTION_INTERVAL_SECS);
  }
    final TestCases testCase;
import static java.util.concurrent.Executors.newFixedThreadPool;
import io.grpc.alts.GoogleDefaultChannelCredentials;
        throw new IllegalArgumentException(
    }

  List<TestCaseWeightPair> testCaseWeightPairs() {
      String[] parts = arg.substring(2).split("=", 2);
      } catch (Throwable t) {
    // Interval at which the QPS stats of metrics service are updated.
import com.google.common.util.concurrent.MoreExecutors;

import java.net.URI;
        case UNIMPLEMENTED_METHOD: {

      usage = addresses.isEmpty();
      TestCaseWeightPair that = (TestCaseWeightPair) other;
        default:
  }

  private class MetricsServiceImpl extends MetricsServiceGrpc.MetricsServiceImplBase {
  int stubsPerChannel() {
    metricsServer = ServerBuilder.forPort(metricsPort)
        break;
        ManagedChannel channel = createChannel(address);

        break;
    }

    private final Integer durationSec;

      f.get();
/**
  }
      } else {
    } catch (Throwable t) {
      }
          break;
    return addresses;

  }
          .append(": ")
import com.google.common.base.Objects;
    } catch (Throwable t) {
    }
  private int metricsPort = 8081;
      } else if ("num_channels_per_server".equals(key)) {


              + " Default: " + c.metricsLogRateSecs
import com.google.common.collect.Iterators;
  }
    int numThreads = numChannels * stubsPerChannel;
 * Unless required by applicable law or agreed to in writing, software
  private int channelsPerServer = 1;
    return useTestCa;
      );
 * <a href="https://github.com/grpc/grpc/blob/master/tools/run_tests/stress_test/STRESS_CLIENT_SPEC.md">
    } else {
      }
      Long endTime = durationSec == null ? null : System.nanoTime() + SECONDS.toNanos(durationSecs);
  private class Worker implements Runnable {
      } else if (customCredentialsType.equals("compute_engine_channel_creds")) {
  /** Starts logging gauge information at a given rate (if rate > -1). */
    return builder.build();
  @VisibleForTesting
    }
        System.err.println("All arguments must be of the form --arg=value");
    class Tester extends AbstractInteropTest {
  private String serverHostOverride;
          throw new IllegalArgumentException("Unknown test case: " + testCase);
  private ListeningExecutorService threadpool;
      System.err.println(
  @VisibleForTesting
        responseObserver.onNext(gauge);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Collections;
        case CLIENT_STREAMING:


    return channelsPerServer;
            testCases.add(testCaseWeightPair.testCase);
    if (shutdown) {
 * you may not use this file except in compliance with the License.
 */

      }
  /**
        usage = true;
      if (splitIdx == -1) {

              + "\n  --num_stubs_per_channel=INT    Default: " + c.stubsPerChannel
      public void run() {
    if (testCaseWeightPairs.isEmpty()) {
      try {
import static java.util.Arrays.asList;
        Preconditions.checkArgument(testCaseWeightPairs.size() > 0);
  }
      } else if ("test_cases".equals(key)) {
    for (InetSocketAddress address : addresses) {
    private final ManagedChannel channel;
      tmp.add(uri.getAuthority());
        serverHostOverride = value;
              + "\n  --server_addresses=<name_1>:<port_1>,<name_2>:<port_2>...<name_N>:<port_N>"

    client.parseArgs(args);
      log.log(Level.WARNING, "Error shutting down threadpool.", t);
        }

import com.google.common.util.concurrent.ListenableFuture;
import static java.util.Collections.singletonList;

    if (serverHostOverride != null) {
        uri = new URI(null, null, address.getHostName(), address.getPort(), null, null, null);
import java.util.List;
      this.channel = Preconditions.checkNotNull(channel, "channel");

          break;
public class StressTestClient {
              + "\n                                 to have effect. Default: " + c.useTestCa

      String name = namePort.get(0);
  private String customCredentialsType;
      }

        try {
 *
      // '-1' indicates that the stress test runs until terminated by the user.
  private final List<ManagedChannel> channels = new ArrayList<>();
import io.grpc.Grpc;
 * See the License for the specific language governing permissions and
import io.grpc.ManagedChannelBuilder;
              + "\n  --server_host_override=HOST    Claimed identification expected of server."
          break;
    boolean usage = false;

        } catch (Exception e) {
        // May need to apply server host overrides to the addresses, so delay processing

    return stubsPerChannel;
        System.err.println("All arguments must start with '--': " + arg);
        this.testCases = Iterators.cycle(testCases);
      }
      return (System.nanoTime() - lastMetricsCollectionTime) / 1000000000.0;
      }
  }
          String gaugeName = String.format(
        ch.shutdownNow();
  }
          tester.clientStreaming();


       * to its weight.
      long testCasesSinceLastMetricsCollection = 0;
      metricsLoggingThreadpool = Executors.newScheduledThreadPool(1);
    return metricsPort;
      } else if ("server_host_override".equals(key)) {
    return useTls;
          Metrics.GaugeResponse gauge = Metrics.GaugeResponse
    public int hashCode() {
        case TIMEOUT_ON_SLEEPING_SERVER: {
      @Override

import java.util.Map;
          break;
          lastMetricsCollectionTime = System.nanoTime();
      }
        .build()

      }
              + "\n    Valid Testcases:"
    }
    if (usage) {
  private List<InetSocketAddress> parseServerAddresses(String addressesStr) {
          break;
      String value = parts[1];
  /**
      Metrics.GaugeResponse gauge = gauges.get(gaugeName);
    ListenableFuture<?> f = Futures.allAsList(workerFutures);
      if (metricsServer != null) {
    ChannelCredentials channelCredentials;
        break;
  @VisibleForTesting
    @Override

import java.util.concurrent.Executors;

        metricsLoggingThreadpool.shutdownNow();
    }

  String customCredentialsType() {
import static java.util.concurrent.TimeUnit.SECONDS;
    @Override
    for (List<String> nameWeight : parseCommaSeparatedTuples(testCasesStr)) {

        case PING_PONG:
              new Worker(channel, testCaseWeightPairs, durationSecs, gaugeName);
    }
      switch (testCase) {
    }
              Locale.US, "/stress_test/server_%d/channel_%d/stub_%d/qps", serverIdx, i, j);
      URI uri;
              + " Default: " + c.metricsPort
    if (!usage && !serverAddresses.isEmpty()) {
  int durationSecs() {
    }
      log.log(Level.WARNING, "Error shutting down metrics logging threadpool.", t);
    final StressTestClient client = new StressTestClient();
    public void getAllGauges(Metrics.EmptyMessage request,
      this.weight = weight;

  void blockUntilStressTestComplete() throws Exception {
    return Collections.unmodifiableList(addresses);
          tester.unimplementedService();
    int serverIdx = -1;
        shuffle(testCases);
      this.gaugeName = Preconditions.checkNotNull(gaugeName, "gaugeName");
  }

      return;
    }
      }
          throw new RuntimeException(e);
      this.testCaseWeightPairs =
      Tester tester = new Tester();
import com.google.common.base.Splitter;

      } else {
      return Objects.hashCode(testCase, weight);
          && (endTime == null || endTime - System.nanoTime() > 0)) {
        }
      if (!(other instanceof TestCaseWeightPair)) {
        case EMPTY_UNARY:
    return Joiner.on(',').join(tmp);
      addresses = parseServerAddresses(serverAddresses);

      return;

      builder = Grpc.newChannelBuilderForAddress(address.getHostString(), address.getPort(),
    });
      client.blockUntilStressTestComplete();
    }
  }
import java.util.Locale;
          tester.pingPong();
    Preconditions.checkState(!shutdown, "client was shutdown.");
        List<TestCases> testCases = new ArrayList<>();
      int port = Integer.valueOf(namePort.get(1));
  private boolean useTls = false;
      metricsLoggingThreadpool.scheduleAtFixedRate(() -> {
      singletonList(new InetSocketAddress("localhost", 8080));
    StringBuilder builder = new StringBuilder();
    } catch (Throwable t) {
    @Override
  }
          tester.emptyStream();
          channelCredentials = TlsChannelCredentials.newBuilder()
          }
    class WeightedTestCaseSelector {
      if (threadpool != null) {
  private static String serverAddressesToString(List<InetSocketAddress> addresses) {
import java.net.InetSocketAddress;
  boolean useTls() {
