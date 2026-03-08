    void accept(T t);
 *     http://www.apache.org/licenses/LICENSE-2.0
  void destroy();
   *
public interface TsiFrameProtector {
  /**
      throws GeneralSecurityException;
 */

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

import io.netty.buffer.ByteBufAllocator;
 */
 *
 * This object protects and unprotects netty buffers once the handshake is done.
 *
  /** Must be called to release all associated resources (instance cannot be used afterwards). */
  }
 * Licensed under the Apache License, Version 2.0 (the "License");


      throws GeneralSecurityException;

 * Unless required by applicable law or agreed to in writing, software
   *     buffers
package io.grpc.alts.internal;
  void protectFlush(
 * You may obtain a copy of the License at
 * <p>Implementations of this object must be thread compatible.
 * Copyright 2018 The gRPC Authors
import java.security.GeneralSecurityException;
   * @param alloc is used to allocate new buffers for the protected frames
  /** A mirror of java.util.function.Consumer without the Java 8 dependency. */
import io.netty.buffer.ByteBuf;
   * @param alloc is used to allocate new buffers for the unprotected frames
/*
 * See the License for the specific language governing permissions and
      List<ByteBuf> unprotectedBufs, Consumer<ByteBuf> ctxWrite, ByteBufAllocator alloc)
import java.util.List;
   * @param unprotectedBufs contain the payload that will be protected

   */

  /**
   * @param ctxWrite is called with buffers containing protected frames and must release the given
 *
 * you may not use this file except in compliance with the License.
   * Unprotects the buffers by removing the framing and decrypting/checking MACs.
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
}
   *
/**
  interface Consumer<T> {
   * Protects the buffers by performing framing and encrypting/appending MACs.
  void unprotect(ByteBuf in, List<Object> out, ByteBufAllocator alloc)
   * @param in contains (partial) protected frames
   * @param out is only used to append unprotected payload buffers
   */
