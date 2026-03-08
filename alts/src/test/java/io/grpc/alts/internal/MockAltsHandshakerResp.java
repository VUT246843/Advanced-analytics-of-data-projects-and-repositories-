  }
 * limitations under the License.
  private static final String TEST_OUT_FRAME = "output frame";
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static byte[] initializeTestKeyData() {
  static String getTestPeerAccount() {
    ((Buffer) buffer).flip();
 *
  static HandshakerResp getOkResponse(int bytesConsumed) {
    return resp.build();
            .build());
 * Copyright 2018 The gRPC Authors
  private static final byte[] TEST_KEY_DATA = initializeTestKeyData();
    resp.setStatus(HandshakerStatus.newBuilder().setCode(Status.Code.OK.value()).build());
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  /** Returns a mock output frame. */
package io.grpc.alts.internal;
class MockAltsHandshakerResp {
import com.google.protobuf.ByteString;
    buffer.putInt(frameSize);
import java.util.Random;

    resp.setResult(result.build());
  }
 *

  }
    return TEST_PEER_ACCOUNT;
  /** Returns a mock final handshaker response with handshake result. */

    ByteBuffer buffer = ByteBuffer.allocate(FRAME_HEADER_SIZE + frameSize);
    buffer.order(ByteOrder.LITTLE_ENDIAN);
    buffer.put(TEST_OUT_FRAME.getBytes(UTF_8));
  private static final String TEST_ERROR_DETAILS = "handshake error";


    HandshakerResp.Builder resp = HandshakerResp.newBuilder();
  /** Returns a mock normal handshaker response. */
import java.nio.ByteBuffer;
    return TEST_KEY_DATA;
    resp.setOutFrames(getOutFrame());
  static String getTestErrorDetails() {
  static ByteString getOutFrame() {
 * You may obtain a copy of the License at
  }
  /** Returns a mock normal handshaker response. */
    random.nextBytes(randombytes);
    resp.setStatus(HandshakerStatus.newBuilder().setCode(Status.Code.OK.value()).build());
  static HandshakerResp getEmptyOutFrameResponse(int bytesConsumed) {
import java.nio.Buffer;
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Status;
import static java.nio.charset.StandardCharsets.UTF_8;


  private static final int FRAME_HEADER_SIZE = 4;
    return resp.build();
    resp.setBytesConsumed(bytesConsumed);
 */

    return resp.build();
 * you may not use this file except in compliance with the License.

    HandshakerResp.Builder resp = HandshakerResp.newBuilder();
  static byte[] getTestKeyData() {
            .setPeerIdentity(Identity.newBuilder().setServiceAccount(TEST_PEER_ACCOUNT).build())
  static HandshakerResp getErrorResponse() {
  private static final String TEST_PEER_ACCOUNT = "peer@developer.gserviceaccount.com";
            .setLocalIdentity(Identity.newBuilder().setServiceAccount(TEST_LOCAL_ACCOUNT).build())
 * Unless required by applicable law or agreed to in writing, software
    byte[] randombytes = new byte[AltsChannelCrypter.getKeyLength()];
            .setKeyData(ByteString.copyFrom(TEST_KEY_DATA));
    HandshakerResp.Builder resp = HandshakerResp.newBuilder();
  }
}
    resp.setStatus(
 * distributed under the License is distributed on an "AS IS" BASIS,
    return resp.build();
    return ByteString.copyFrom(buffer);
import java.nio.ByteOrder;
    Random random = new SecureRandom();
    HandshakerResult.Builder result =
    return randombytes;
  private static final String TEST_APPLICATION_PROTOCOL = "grpc";
/*
  }
/** A class for mocking ALTS Handshaker Responses. */
  }
    return TEST_ERROR_DETAILS;
        HandshakerResult.newBuilder()
        HandshakerStatus.newBuilder()

    resp.setStatus(HandshakerStatus.newBuilder().setCode(Status.Code.OK.value()).build());

    resp.setBytesConsumed(bytesConsumed);
    HandshakerResp.Builder resp = HandshakerResp.newBuilder();
    resp.setOutFrames(getOutFrame());
            .setCode(Status.Code.UNKNOWN.value())
    resp.setBytesConsumed(bytesConsumed);
            .setRecordProtocol(TEST_RECORD_PROTOCOL)
    int frameSize = TEST_OUT_FRAME.length();
  }
  static HandshakerResp getFinishedResponse(int bytesConsumed) {
  /** Returns a mock error handshaker response. */
import java.security.SecureRandom;
 * See the License for the specific language governing permissions and


  private static final String TEST_RECORD_PROTOCOL = "ALTSRP_GCM_AES128";
            .setDetails(TEST_ERROR_DETAILS)
            .setApplicationProtocol(TEST_APPLICATION_PROTOCOL)
  private static final String TEST_LOCAL_ACCOUNT = "local@developer.gserviceaccount.com";
