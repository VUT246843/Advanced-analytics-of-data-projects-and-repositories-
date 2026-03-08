            RpcProtocolVersions.newBuilder()
                .build());
        Version.newBuilder().setMajor(2).setMinor(1).build(),
import io.grpc.alts.internal.RpcProtocolVersionsUtil.RpcVersionsCheckResult;
    checkResult =
        Version.newBuilder().setMajor(2).setMinor(1).build(),
    assertTrue(checkResult.getResult());
            RpcProtocolVersions.newBuilder()
                .build());
    // local.max > peer.max and local.min = peer.min
                .build());
    assertEquals(null, checkResult.getHighestCommonVersion());
            Version.newBuilder().setMajor(3).setMinor(2).build()));
    checkResult =
 *
    checkResult =
        Version.newBuilder().setMajor(2).setMinor(1).build(),
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
    // local.max < peer.max and local.min < peer.min
@RunWith(JUnit4.class)
                .setMaxRpcVersion(Version.newBuilder().setMajor(6).setMinor(5).build())
    assertTrue(checkResult.getResult());

public final class RpcProtocolVersionsUtilTest {
                .build());
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())

        RpcProtocolVersionsUtil.checkRpcProtocolVersions(

 * Unless required by applicable law or agreed to in writing, software
import org.junit.runners.JUnit4;
                .setMaxRpcVersion(Version.newBuilder().setMajor(3).setMinor(2).build())
    // local.max < peer.max and local.min = peer.min
    // local.max = peer.max and local.min > peer.min
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
import static org.junit.Assert.assertTrue;
            RpcProtocolVersions.newBuilder()
                .setMaxRpcVersion(Version.newBuilder().setMajor(3).setMinor(2).build())
    assertEquals(
                .build());
            RpcProtocolVersions.newBuilder()
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
 *     http://www.apache.org/licenses/LICENSE-2.0
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(4).setMinor(3).build())
    RpcVersionsCheckResult checkResult =
        checkResult.getHighestCommonVersion());
            RpcProtocolVersions.newBuilder()
    assertEquals(null, checkResult.getHighestCommonVersion());
                .setMaxRpcVersion(Version.newBuilder().setMajor(6).setMinor(5).build())
    checkResult =
            RpcProtocolVersions.newBuilder()
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
    assertEquals(
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
        Version.newBuilder().setMajor(2).setMinor(1).build(),
 *
    assertTrue(
                .build());
        checkResult.getHighestCommonVersion());
                .build(),
            RpcProtocolVersions.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
            Version.newBuilder().setMajor(2).setMinor(1).build()));
    assertEquals(
            RpcProtocolVersions.newBuilder()
 * you may not use this file except in compliance with the License.
                .setMaxRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
    assertFalse(
 */
            RpcProtocolVersions.newBuilder()
    checkResult =
            RpcProtocolVersions.newBuilder()
            Version.newBuilder().setMajor(2).setMinor(3).build(),
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
    // local.max = peer.max and local.min < peer.min
            RpcProtocolVersions.newBuilder()
                .setMaxRpcVersion(Version.newBuilder().setMajor(4).setMinor(3).build())
                .build(),
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
    assertEquals(null, checkResult.getHighestCommonVersion());
        Version.newBuilder().setMajor(2).setMinor(1).build(),
    assertTrue(checkResult.getResult());
/** Unit tests for {@link RpcProtocolVersionsUtil}. */
    assertEquals(
                .setMaxRpcVersion(Version.newBuilder().setMajor(1).setMinor(0).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMaxRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
    assertFalse(checkResult.getResult());
            RpcProtocolVersions.newBuilder()
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
    assertEquals(
            RpcProtocolVersions.newBuilder()
package io.grpc.alts.internal;
    // local.max > peer.max and local.min < peer.min
        RpcProtocolVersionsUtil.isGreaterThanOrEqualTo(
                .build(),
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
}
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .build(),
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .build());
  @Test

            Version.newBuilder().setMajor(3).setMinor(2).build(),
        RpcProtocolVersionsUtil.isGreaterThanOrEqualTo(
  }
        Version.newBuilder().setMajor(2).setMinor(1).build(),
            RpcProtocolVersions.newBuilder()
            Version.newBuilder().setMajor(3).setMinor(2).build(),
                .build(),
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
import org.junit.runner.RunWith;
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
            RpcProtocolVersions.newBuilder()
    assertTrue(checkResult.getResult());
                .build(),
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
                .setMinRpcVersion(Version.newBuilder().setMajor(4).setMinor(3).build())
  public void compareVersions() throws Exception {
    // no overlap, local < peer
    assertFalse(
    // max is smaller than min
                .build());
    assertTrue(checkResult.getResult());
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(0).build())
                .build());
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
    assertTrue(checkResult.getResult());
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
            RpcProtocolVersions.newBuilder()
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
    checkResult =
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // all equal
                .build(),
        RpcProtocolVersionsUtil.isGreaterThanOrEqualTo(
import io.grpc.alts.internal.RpcProtocolVersions.Version;

 * limitations under the License.
    checkResult =
    assertEquals(
  @Test
        checkResult.getHighestCommonVersion());
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
        RpcProtocolVersionsUtil.isGreaterThanOrEqualTo(
            Version.newBuilder().setMajor(3).setMinor(2).build(),
    assertFalse(checkResult.getResult());
            Version.newBuilder().setMajor(2).setMinor(1).build()));
                .build(),
    // no overlap, max < min
    checkResult =
        Version.newBuilder().setMajor(2).setMinor(1).build(),
  public void checkRpcVersions() throws Exception {
    checkResult =
                .setMaxRpcVersion(Version.newBuilder().setMajor(3).setMinor(2).build())
                .build());
    assertEquals(
 * distributed under the License is distributed on an "AS IS" BASIS,
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
    assertFalse(checkResult.getResult());
    assertTrue(checkResult.getResult());
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
            RpcProtocolVersions.newBuilder()
            RpcProtocolVersions.newBuilder()
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(6).setMinor(5).build())
            Version.newBuilder().setMajor(3).setMinor(2).build()));
/*
                .build());
 * See the License for the specific language governing permissions and
                .build());

                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
            RpcProtocolVersions.newBuilder()
    assertTrue(
        checkResult.getHighestCommonVersion());
    assertFalse(checkResult.getResult());
            RpcProtocolVersions.newBuilder()
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
    assertEquals(null, checkResult.getHighestCommonVersion());
            RpcProtocolVersions.newBuilder()
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
            RpcProtocolVersions.newBuilder()
            RpcProtocolVersions.newBuilder()
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
                .setMaxRpcVersion(Version.newBuilder().setMajor(3).setMinor(2).build())
        Version.newBuilder().setMajor(2).setMinor(1).build(),
    checkResult =
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
                .setMaxRpcVersion(Version.newBuilder().setMajor(3).setMinor(2).build())
                .build(),
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
    assertTrue(
    // local.max > peer.max and local.min > peer.min
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
                .setMinRpcVersion(Version.newBuilder().setMajor(0).setMinor(0).build())
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
        RpcProtocolVersionsUtil.isGreaterThanOrEqualTo(
    assertEquals(
                .setMaxRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
            RpcProtocolVersions.newBuilder()
import org.junit.Test;
                .build());
            Version.newBuilder().setMajor(3).setMinor(2).build()));
                .setMaxRpcVersion(Version.newBuilder().setMajor(3).setMinor(2).build())
    checkResult =
                .build(),
 * Copyright 2018 The gRPC Authors
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
import static org.junit.Assert.assertEquals;
        checkResult.getHighestCommonVersion());
                .build(),
 *
        Version.newBuilder().setMajor(2).setMinor(1).build(),
    checkResult =
  }
        checkResult.getHighestCommonVersion());
                .setMinRpcVersion(Version.newBuilder().setMajor(2).setMinor(1).build())
        checkResult.getHighestCommonVersion());
        RpcProtocolVersionsUtil.checkRpcProtocolVersions(
    assertEquals(
            RpcProtocolVersions.newBuilder()
            RpcProtocolVersions.newBuilder()
    // no overlap, local > peer
    assertTrue(checkResult.getResult());
                .build(),
        checkResult.getHighestCommonVersion());
            Version.newBuilder().setMajor(3).setMinor(1).build(),
import static org.junit.Assert.assertFalse;
                .build(),
                .setMinRpcVersion(Version.newBuilder().setMajor(1).setMinor(2).build())
    assertTrue(checkResult.getResult());
        checkResult.getHighestCommonVersion());
    // local.max < peer.max and local.min > peer.min
