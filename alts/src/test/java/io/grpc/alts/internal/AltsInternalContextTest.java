  }
    peerIdentity.putAllAttributes(testPeerAttributes);
  private static final SecurityLevel TEST_SECURITY_LEVEL = SecurityLevel.INTEGRITY_AND_PRIVACY;
                    .build())
            .setPeerRpcVersions(rpcVersions)
import org.junit.Before;
  public void testAltsInternalContext() {
    assertEquals(TEST_PEER_SERVICE_ACCOUNT, context.getPeerServiceAccount());
                    .setMinor(TEST_MAX_RPC_VERSION_MINOR)
    testPeerAttributes.put(TEST_PEER_ATTRIBUTES_KEY, TEST_PEER_ATTRIBUTES_VALUE);
    assertEquals(TEST_RECORD_PROTOCOL, context.getRecordProtocol());
                    .setMajor(TEST_MIN_RPC_VERSION_MAJOR)
            .setRecordProtocol(TEST_RECORD_PROTOCOL)
/*
    assertEquals(TEST_APPLICATION_PROTOCOL, context.getApplicationProtocol());
 *
                    .build())
 *     http://www.apache.org/licenses/LICENSE-2.0
                RpcProtocolVersions.Version.newBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
        .setServiceAccount(TEST_PEER_SERVICE_ACCOUNT);
    testPeerAttributes = new HashMap<String, String>();
  }
            .setPeerIdentity(peerIdentity)
  private static final String TEST_PEER_SERVICE_ACCOUNT = "peer@gserviceaccount.com";
    Identity.Builder peerIdentity = Identity.newBuilder()
    assertEquals(TEST_SECURITY_LEVEL, context.getSecurityLevel());
 * Copyright 2018 The gRPC Authors
  private static final String TEST_PEER_ATTRIBUTES_KEY = "peer";
  private static final int TEST_MIN_RPC_VERSION_MAJOR = 2;

import java.util.Map;
  private static final String TEST_RECORD_PROTOCOL = "ALTSRP_GCM_AES128";
                    .setMinor(TEST_MIN_RPC_VERSION_MINOR)

  private Map<String, String> testPeerAttributes;
import java.util.HashMap;
 * See the License for the specific language governing permissions and
            .setMaxRpcVersion(
@RunWith(JUnit4.class)

    assertEquals(TEST_LOCAL_SERVICE_ACCOUNT, context.getLocalServiceAccount());
  private static final int TEST_MAX_RPC_VERSION_MAJOR = 3;
  private static final int TEST_MIN_RPC_VERSION_MINOR = 1;
import org.junit.Test;
 *

        HandshakerResult.newBuilder()
  private RpcProtocolVersions rpcVersions;
package io.grpc.alts.internal;
/** Unit tests for {@link AltsInternalContext}. */
import org.junit.runner.RunWith;
public final class AltsInternalContextTest {
  public void setUp() {
 *
}
    assertEquals(testPeerAttributes, context.getPeerAttributes());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
        .get(TEST_PEER_ATTRIBUTES_KEY));
            .setLocalIdentity(Identity.newBuilder().setServiceAccount(TEST_LOCAL_SERVICE_ACCOUNT))
import org.junit.runners.JUnit4;
  @Before
            .setMinRpcVersion(
    assertEquals(rpcVersions, context.getPeerRpcVersions());
  private static final String TEST_APPLICATION_PROTOCOL = "grpc";

 * limitations under the License.
 * you may not use this file except in compliance with the License.
            .setApplicationProtocol(TEST_APPLICATION_PROTOCOL)
                RpcProtocolVersions.Version.newBuilder()


  private static final String TEST_PEER_ATTRIBUTES_VALUE = "attributes";
    handshakerResult =
                    .setMajor(TEST_MAX_RPC_VERSION_MAJOR)
  private HandshakerResult handshakerResult;
            .build();
  private static final String TEST_LOCAL_SERVICE_ACCOUNT = "local@gserviceaccount.com";
 * Licensed under the Apache License, Version 2.0 (the "License");
    rpcVersions =
  private static final int TEST_MAX_RPC_VERSION_MINOR = 5;
import static org.junit.Assert.assertEquals;
    AltsInternalContext context = new AltsInternalContext(handshakerResult);
    assertEquals(TEST_PEER_ATTRIBUTES_VALUE, context.getPeerAttributes()
  @Test
            .build();
 * Unless required by applicable law or agreed to in writing, software
        RpcProtocolVersions.newBuilder()
