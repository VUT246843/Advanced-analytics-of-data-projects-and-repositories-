
      @Override
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.security.NoSuchAlgorithmException;


      public void onNext(SessionReq req) {

      @Override
          responseObserver.onNext(writer.handleResponse(req));
 * Licensed under the Apache License, Version 2.0 (the "License");
        try {
  private final FakeWriter writer;
import java.util.logging.Logger;
      }
  public FakeS2AServer() throws InvalidKeySpecException, NoSuchAlgorithmException, IOException {
      }
    return new StreamObserver<SessionReq>() {
import java.security.spec.InvalidKeySpecException;
import com.google.s2a.proto.v2.SessionReq;
package io.grpc.s2a.internal.handshaker;
      public void onError(Throwable t) {

    this.writer = new FakeWriter();
      public void onCompleted() {
        }
 * limitations under the License.

/** A fake S2Av2 server that should be used for testing only. */
 * Unless required by applicable law or agreed to in writing, software
  private static final Logger logger = Logger.getLogger(FakeS2AServer.class.getName());
 * you may not use this file except in compliance with the License.
    };

public final class FakeS2AServer extends S2AServiceGrpc.S2AServiceImplBase {
 *
      @Override
 *
      }

 * distributed under the License is distributed on an "AS IS" BASIS,
/*
 * Copyright 2024 The gRPC Authors
    this.writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS).initializePrivateKey();
  public StreamObserver<SessionReq> setUpSession(StreamObserver<SessionResp> responseObserver) {
          responseObserver.onError(e);
        logger.info("Received a request from client.");
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
import com.google.s2a.proto.v2.SessionResp;
}  @Override
import io.grpc.stub.StreamObserver;
        responseObserver.onCompleted();
 *
        responseObserver.onError(t);
  }
 * You may obtain a copy of the License at
import java.io.IOException;
 * See the License for the specific language governing permissions and
import com.google.s2a.proto.v2.S2AServiceGrpc;
        } catch (IOException e) {
