 * Internal accessor. Do not use.

 *
 */
      final Marshaller<ReqT> reqMarshaller,
 * Copyright 2018 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
      final Marshaller<RespT> respMarshaller) {
  }
public final class InternalClientInterceptors {
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.MethodDescriptor.Marshaller;
 * Unless required by applicable law or agreed to in writing, software
      final ClientInterceptor interceptor,

}
  public static <ReqT, RespT> ClientInterceptor wrapClientInterceptor(
 * Licensed under the Apache License, Version 2.0 (the "License");
    return ClientInterceptors.wrapClientInterceptor(interceptor, reqMarshaller, respMarshaller);
 *
 * You may obtain a copy of the License at
/*
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
 *
 */
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc;
 * limitations under the License.

@Internal
