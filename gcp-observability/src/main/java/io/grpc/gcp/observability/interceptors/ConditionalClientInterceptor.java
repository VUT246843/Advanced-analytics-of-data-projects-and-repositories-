    this.delegate = checkNotNull(delegate, "delegate");
 * See the License for the specific language governing permissions and
import io.grpc.MethodDescriptor;

 * Copyright 2022 The gRPC Authors
 * A client interceptor that conditionally calls a delegated interceptor.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.ClientCall;
 * You may obtain a copy of the License at
  public ConditionalClientInterceptor(ClientInterceptor delegate,
    if (!predicate.test(method, callOptions)) {
      CallOptions callOptions, Channel next) {
    return delegate.interceptCall(method, callOptions, next);
 *
import io.grpc.Channel;
public final class ConditionalClientInterceptor implements ClientInterceptor {
 *
    }
  }
/**
import io.grpc.CallOptions;
import java.util.function.BiPredicate;
import static com.google.common.base.Preconditions.checkNotNull;
      BiPredicate<MethodDescriptor<?, ?>, CallOptions> predicate) {
 * you may not use this file except in compliance with the License.


  private final BiPredicate<MethodDescriptor<?, ?>, CallOptions> predicate;
 *
    this.predicate = checkNotNull(predicate, "predicate");
import io.grpc.Internal;
/*
}
 */
 */


 *     http://www.apache.org/licenses/LICENSE-2.0
@Internal
package io.grpc.gcp.observability.interceptors;

      return next.newCall(method, callOptions);
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  }

 * Unless required by applicable law or agreed to in writing, software
  private final ClientInterceptor delegate;
import io.grpc.ClientInterceptor;
  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method,
