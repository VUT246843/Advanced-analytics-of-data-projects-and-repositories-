   * @param handler to dispatch calls to.

    return handler;
   *
    this.method = method;
  /**
  private ServerMethodDefinition(MethodDescriptor<ReqT, RespT> method,
    return method;
  public static <ReqT, RespT> ServerMethodDefinition<ReqT, RespT> create(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
  private final MethodDescriptor<ReqT, RespT> method;
 * You may obtain a copy of the License at

   *
    return new ServerMethodDefinition<>(method, handler);
  }
 */
      MethodDescriptor<ReqT, RespT> method,
   * @param handler to bind to a cloned instance of this.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2014 The gRPC Authors
   * @return a new instance.
   * Create a new method definition with a different call handler.
    return new ServerMethodDefinition<>(method, handler);
  public ServerMethodDefinition<ReqT, RespT> withServerCallHandler(
 * limitations under the License.
  }
 *
 * Definition of a method exposed by a {@link Server}.
package io.grpc;
 *
  /**
 * @see ServerServiceDefinition
      ServerCallHandler<ReqT, RespT> handler) {
  /** The {@code MethodDescriptor} for this method. */
  public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
 */
  private final ServerCallHandler<ReqT, RespT> handler;
  /** Handler for incoming calls. */

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");

 * you may not use this file except in compliance with the License.

      ServerCallHandler<ReqT, RespT> handler) {
  }
 *
}

 * Unless required by applicable law or agreed to in writing, software
      ServerCallHandler<ReqT, RespT> handler) {
  }
   * Create a new instance.
  }
    this.handler = handler;
public final class ServerMethodDefinition<ReqT, RespT> {
   * @return a cloned instance of this with the new handler bound.
   */
/**
 *
  public ServerCallHandler<ReqT, RespT> getServerCallHandler() {
 * See the License for the specific language governing permissions and
   * @param method the {@link MethodDescriptor} for this method.

/*
