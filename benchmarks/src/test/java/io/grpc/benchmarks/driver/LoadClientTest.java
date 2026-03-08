      loadClient.shutdownNow();
    double logBase = 1;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      logBase = logBase * resolution;
    assertEquals(1000.0, stats.getLatencies().getMaxSeen(), 0.0);
      int bucketCount = stats.getLatencies().getBucket(i);
    loadClient.delay(10);
public class LoadClientTest {
    loadClient.delay(1000);
  @After

  }
    loadClient.delay(1000);

 */
    loadClient = new LoadClient(config.build());
    config.setOutstandingRpcsPerChannel(1);
    loadClient.delay(10);
 * distributed under the License is distributed on an "AS IS" BASIS,
        assertEquals(3, bucketCount);

import io.grpc.benchmarks.proto.Stats;

 * limitations under the License.

      base = logBase - 1;
    loadClient.delay(1);
        assertEquals(4, bucketCount);
/*
@RunWith(JUnit4.class)
  @Test

 */
    }
      if (base > 1.0 && base / resolution < 1.0) {
 * You may obtain a copy of the License at
  }
  public void testHistogramToStatsConversion() throws Exception {
import static junit.framework.TestCase.assertTrue;

import org.junit.After;
 *
        assertEquals(2, bucketCount);
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
    loadClient.delay(100);
    loadClient.delay(1000);
        .setRespSize(1);
    loadClient.delay(100);
    double base = 0;
    config.getHistogramParamsBuilder().setMaxPossible(maxPossible)
import static junit.framework.TestCase.assertEquals;
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
    if (loadClient != null) {
package io.grpc.benchmarks.driver;
    Control.ClientConfig.Builder config = Control.ClientConfig.newBuilder();
      } else if (base > 10.0 && base / resolution < 10.0) {
}
        assertEquals(1, bucketCount);
    double resolution = 1.01;
    Stats.ClientStats stats = loadClient.getStats();
    assertEquals(10.0, stats.getLatencies().getCount(), 0.0);
import org.junit.Test;
        .setResolution(resolution - 1.0);
import org.junit.runner.RunWith;
    config.setRpcType(Control.RpcType.UNARY);
    config.setClientType(Control.ClientType.SYNC_CLIENT);
  public void tearDown() {

    loadClient.delay(1000);
      } else {
    assertTrue(base > 10000);

    config.getLoadParamsBuilder().getClosedLoopBuilder();
 * Tests for {@link LoadClient}.
      } else if (base > 100.0 && base / resolution < 100.0) {
    config.addServerTargets("localhost:9999");
 *
      } else if (base > 1000.0 && base / resolution < 1000.0) {
    loadClient.delay(100);
        .setReqSize(1)
    for (int i = 0; i < stats.getLatencies().getBucketCount(); i++) {

  private LoadClient loadClient;
      }
    assertTrue(base / resolution <= 10000);
 * See the License for the specific language governing permissions and
 *
    double maxPossible = 10000.0;
    config.setClientChannels(1);
 * Copyright 2016 The gRPC Authors
import io.grpc.benchmarks.proto.Control;
    }

import org.junit.runners.JUnit4;
    config.getPayloadConfigBuilder().getSimpleParamsBuilder()
        assertEquals(0, bucketCount);
    assertEquals(1.0, stats.getLatencies().getMinSeen(), 0.0);
