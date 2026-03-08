 * See the License for the specific language governing permissions and
/*

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
 * all the servers and channels associated with the binary log are terminated.
 * Copyright 2018, gRPC Authors All rights reserved.

 * limitations under the License.
 */
 */
      ServerMethodDefinition<ReqT, RespT> oMethodDef);
 *
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
/**
import java.io.Closeable;
 * A binary log that can be installed on a channel or server. {@link #close} must be called after

 *
 *
 *     http://www.apache.org/licenses/LICENSE-2.0

package io.grpc;
 * Licensed under the Apache License, Version 2.0 (the "License");
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4017")
public abstract class BinaryLog implements Closeable {
  public abstract <ReqT, RespT> ServerMethodDefinition<?, ?> wrapMethodDefinition(
  public abstract Channel wrapChannel(Channel channel);

}
