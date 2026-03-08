 * distributed under the License is distributed on an "AS IS" BASIS,
 */
    ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
    }

  @Override

 * limitations under the License.
}
package io.grpc.benchmarks;
  public void cancel(String message, Throwable cause) {
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
  }

import io.grpc.Channel;
import io.grpc.ClientInterceptor;
import io.grpc.CallOptions;
 *
    this.call = call;
      throw new NullPointerException("No previous call");
    if (call == null) {
    return call;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.MethodDescriptor;
 *
/** Interceptor that lets you cancel the most recent call made. This class is not thread-safe. */
    call.cancel(message, cause);
 * Copyright 2018, gRPC Authors All rights reserved.

 *

  private ClientCall<?, ?> call;
 * Licensed under the Apache License, Version 2.0 (the "License");
class CancellableInterceptor implements ClientInterceptor {
import io.grpc.ClientCall;
  public <ReqT,RespT> ClientCall<ReqT,RespT> interceptCall(
 * You may obtain a copy of the License at
      MethodDescriptor<ReqT,RespT> method, CallOptions callOptions, Channel next) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 * Unless required by applicable law or agreed to in writing, software
/*
