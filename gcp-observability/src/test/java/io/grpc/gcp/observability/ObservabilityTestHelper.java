  }

 * Licensed under the Apache License, Version 2.0 (the "License");
    }
package io.grpc.gcp.observability;
  static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
      responseObserver.onCompleted();
}
 *     http://www.apache.org/licenses/LICENSE-2.0
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    SimpleResponse response = blockingStub.unaryRpc(request);
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  static String makeUnaryRpcViaClientStub(
              .setResponseMessage("Hello " + req.getRequestMessage())
 * Unless required by applicable law or agreed to in writing, software
/*
 * you may not use this file except in compliance with the License.
      responseObserver.onNext(response);
 * See the License for the specific language governing permissions and
import io.grpc.testing.protobuf.SimpleRequest;
    return response.getResponseMessage();
 * You may obtain a copy of the License at
 * Copyright 2022 The gRPC Authors
import io.grpc.testing.protobuf.SimpleResponse;

import io.grpc.testing.protobuf.SimpleServiceGrpc;
 *
 */

    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> responseObserver) {
          SimpleResponse.newBuilder()
      String requestMessage, SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub) {
public class ObservabilityTestHelper {

              .build();
 * limitations under the License.
    SimpleRequest request = SimpleRequest.newBuilder().setRequestMessage(requestMessage).build();
import io.grpc.stub.StreamObserver;
      SimpleResponse response =
    @Override

