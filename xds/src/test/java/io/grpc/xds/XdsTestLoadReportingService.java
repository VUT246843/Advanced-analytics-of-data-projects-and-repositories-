      @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
      @Override
    return new StreamObserver<LoadStatsRequest>() {
 * This dummy implementation is just used to allow tests that utilize load reporting to successfully
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse;
package io.grpc.xds;

 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 *
import io.grpc.stub.StreamObserver;
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest;
  @Override

      public void onCompleted() {
 * See the License for the specific language governing permissions and
/*
    LoadReportingServiceGrpc.LoadReportingServiceImplBase {
}
        responseObserver.onError(t);
      public void onNext(LoadStatsRequest request) {
        responseObserver.onNext(LoadStatsResponse.newBuilder().build());
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
      StreamObserver<LoadStatsResponse> responseObserver) {
 */
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
      public void onError(Throwable t) {

        responseObserver.onCompleted();

  }
 * connect to a test control plane server. It can be later expanded to e.g. store the requests it
      }

    };
      @Override
 * Unless required by applicable law or agreed to in writing, software
 * receives for tests to verify.
  public StreamObserver<LoadStatsRequest> streamLoadStats(
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
final class XdsTestLoadReportingService extends

/**
 *
import io.envoyproxy.envoy.service.load_stats.v3.LoadReportingServiceGrpc;
 * Copyright 2023 The gRPC Authors
