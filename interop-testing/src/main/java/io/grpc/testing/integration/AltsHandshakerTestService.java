      @Override
      public void onNext(HandshakerReq value) {
      }

  private static final Logger log = Logger.getLogger(AltsHandshakerTestService.class.getName());
    random.nextBytes(k);
              resp = HandshakerResp.newBuilder()
              break;
  public StreamObserver<HandshakerReq> doHandshake(
              expectState = State.CLIENT_INIT;
                .setMajor(2).setMinor(1)
import io.grpc.alts.internal.HandshakerResp;
              responseObserver.onNext(initClient);

/**
        log.log(Level.INFO, "onError " + t);
                .setMajor(2).setMinor(1)
            case SERVER_INIT:
                  .setBytesConsumed(FIXED_LENGTH_OUTPUT)
 * limitations under the License.
  private final ByteString fakeOutput = data(FIXED_LENGTH_OUTPUT);
        .setPeerRpcVersions(RpcProtocolVersions.newBuilder()
  }

  }
 *
      @Override
            default:
                  .build();
                .build())
    byte[] k = new byte[len];
              break;
              expectState = State.SERVER_INIT;
              responseObserver.onNext(resp);
  private HandshakerResult getResult() {
        .setMaxFrameSize(131072)
              responseObserver.onNext(initServer);
                  .setOutFrames(fakeOutput)
                  .setResult(getResult())
              throw new RuntimeException("unknown state");
                  .setOutFrames(fakeOutput)
        .build();
              checkState(CLIENT_START.equals(value.getReqOneofCase()));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
import static com.google.common.base.Preconditions.checkState;
            .setMinRpcVersion(Version.newBuilder()
        .setKeyData(secret)
                  .build();
              HandshakerResp initClient = HandshakerResp.newBuilder()
                  .build();
        .setPeerIdentity(Identity.newBuilder()
 * */
  private ByteString data(int len) {
              log.log(Level.FINE, "server finished response " + resp);
import io.grpc.stub.StreamObserver;
import io.grpc.alts.internal.RpcProtocolVersions.Version;
              HandshakerResp resp = HandshakerResp.newBuilder()

public class AltsHandshakerTestService extends HandshakerServiceImplBase {
      }
import io.grpc.alts.internal.RpcProtocolVersions;
  private enum State {
        synchronized (AltsHandshakerTestService.this) {
                  .build();
              break;
            case CLIENT_FINISH:
        .setRecordProtocol("ALTSRP_GCM_AES128_REKEY")

              checkState(SERVER_START.equals(value.getReqOneofCase()));
    };
            case CLIENT_INIT:
      @Override
  private State expectState = State.CLIENT_INIT;
              log.log(Level.FINE, "init client response " + initClient);
package io.grpc.testing.integration;
 * distributed under the License is distributed on an "AS IS" BASIS,
    CLIENT_INIT,
                  .setResult(getResult())
 * you may not use this file except in compliance with the License.
          switch (expectState) {
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
            .setServiceAccount("123456789-compute@developer.gserviceaccount.com")
}
import static io.grpc.alts.internal.HandshakerReq.ReqOneofCase.CLIENT_START;
              responseObserver.onNext(resp);
              checkState(NEXT.equals(value.getReqOneofCase()));
        responseObserver.onCompleted();

    SERVER_INIT,
      }
                  .setBytesConsumed(FIXED_LENGTH_OUTPUT)
            .setMaxRpcVersion(Version.newBuilder()
            .build())
 */
import io.grpc.alts.internal.HandshakerResult;
      public void onError(Throwable t) {
              expectState = State.SERVER_FINISH;
            case SERVER_FINISH:
              expectState = State.CLIENT_FINISH;
import java.util.logging.Logger;
  private final ByteString secret = data(128);

      final StreamObserver<HandshakerResp> responseObserver) {
 * Copyright 2021 The gRPC Authors
  }
        log.log(Level.FINE, "request received: " + value);
import com.google.protobuf.ByteString;

import java.util.Random;
              break;
import static io.grpc.alts.internal.HandshakerReq.ReqOneofCase.NEXT;
import io.grpc.alts.internal.HandshakerReq;
              log.log(Level.FINE, "client finished response " + resp);
                  .setBytesConsumed(FIXED_LENGTH_OUTPUT)
  private final Random random = new Random();
  @Override
        }
/*

      public void onCompleted() {
import java.util.logging.Level;
    return HandshakerResult.newBuilder().setApplicationProtocol("grpc")
import io.grpc.alts.internal.HandshakerServiceGrpc.HandshakerServiceImplBase;


 *
    SERVER_FINISH
    return new StreamObserver<HandshakerReq>() {
    CLIENT_FINISH,
import io.grpc.alts.internal.Identity;
              HandshakerResp initServer = HandshakerResp.newBuilder()
 * A fake HandshakeService for ALTS integration testing in non-gcp environments.
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
                .build())
              log.log(Level.FINE, "init server response" + initServer);
    return ByteString.copyFrom(k);
            .build())
  private static final int FIXED_LENGTH_OUTPUT = 16;
                  .setOutFrames(fakeOutput)
  }
          }
import static io.grpc.alts.internal.HandshakerReq.ReqOneofCase.SERVER_START;
 *
