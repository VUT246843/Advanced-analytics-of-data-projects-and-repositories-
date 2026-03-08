 * */
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
  /**
 */
 * See the License for the specific language governing permissions and
import java.util.concurrent.Executor;
 * Unless required by applicable law or agreed to in writing, software
  @Nullable
/**
 * you may not use this file except in compliance with the License.
/*

 *
}
 *
  <ReqT, RespT> Executor getExecutor(ServerCall<ReqT, RespT> call, Metadata metadata);
public interface ServerCallExecutorSupplier {
 * Defines what executor handles the server call, based on each RPC call information at runtime.
   * It should never throw. It should return null to fallback to the default executor.
 *
 * Copyright 2021 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.Nullable;
   * Returns an executor to handle the server call.
   * */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8274")

package io.grpc;
 * Licensed under the Apache License, Version 2.0 (the "License");

 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

