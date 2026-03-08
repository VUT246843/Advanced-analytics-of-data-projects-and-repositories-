
 * Licensed under the Apache License, Version 2.0 (the "License");
    return ServerInterceptors.wrapMethod(definition, wrappedMethod);
 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc;
 * Accessor to internal methods of {@link ServerInterceptors}.
 */
 * Copyright 2017 The gRPC Authors
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
 *

      ServerInterceptor interceptor, ServerCallHandler<ReqT, RespT> callHandler) {
 *
/**
      ServerMethodDefinition<WrapReqT, WrapRespT> wrapMethod(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
public final class InternalServerInterceptors {
}
  }
      final ServerMethodDefinition<OrigReqT, OrigRespT> definition,
@Internal
 * you may not use this file except in compliance with the License.
    return ServerInterceptors.InterceptCallHandler.create(interceptor, callHandler);
 *     http://www.apache.org/licenses/LICENSE-2.0
  public static <OrigReqT, OrigRespT, WrapReqT, WrapRespT>
  public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> interceptCallHandlerCreate(
  private InternalServerInterceptors() {
      final MethodDescriptor<WrapReqT, WrapRespT> wrappedMethod) {
  }
 * See the License for the specific language governing permissions and
  }

 *

/*
