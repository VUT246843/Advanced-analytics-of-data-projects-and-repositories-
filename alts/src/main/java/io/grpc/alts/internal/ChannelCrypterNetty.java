   * Decrypt ciphertext into the given output buffer and check tag.

 */
  void encrypt(ByteBuf out, List<ByteBuf> plain) throws GeneralSecurityException;
   *     and have enough space to hold all ciphertext buffers and the tag, i.e., it must have
   *
   *     ownership of these buffers.
  /** Must be called to release all associated resources (instance cannot be used afterwards). */
  /**
   * @param out the unprotected input will be written into this buffer. The buffer must be direct
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
   *     and have enough space to hold all ciphertext buffers and the tag, i.e., it must have
import java.util.List;
   *     Decrypt does not take ownership of this buffer.
   *     have enough space to hold all input buffers and the tag. Encrypt does not take ownership of
 * You may obtain a copy of the License at

   *     this buffer.
   *     additional space for the tag, even though this space will be unused in the final result.
package io.grpc.alts.internal;
  /**
 * and output streams. Both decrypt and encrypt gather their input from a list of Netty {@link
 * ByteBuf} instances.
import java.security.GeneralSecurityException;

   * @param ciphertextAndTag single buffer containing ciphertext and tag that should be unprotected.
 * See the License for the specific language governing permissions and
   *
  void decrypt(ByteBuf out, ByteBuf ciphertextAndTag) throws GeneralSecurityException;
}
   * Decrypt ciphertext into the given output buffer and check tag.
   *     modify or take ownership of these buffers.
 * Unless required by applicable law or agreed to in writing, software
   * @param ciphertext the buffers that should be unprotected (excluding the tag). Decrypt does not
  void decrypt(ByteBuf out, ByteBuf tag, List<ByteBuf> ciphertext) throws GeneralSecurityException;
/*
   * @param out the unprotected input will be written into this buffer. The buffer must be direct
 *
   *     this buffer.
 *
 * implementations that provide privacy and integrity. All methods should be thread-compatible.

  int getSuffixLength();
public interface ChannelCrypterNetty {
  /**
/**
   *     Decrypt does not take ownership of this buffer.
   */
   * Encrypt plaintext into output buffer.

   * @param tag the tag appended to the ciphertext. Decrypt does not modify or take ownership of
import io.netty.buffer.ByteBuf;
   *     The buffer must be direct and either completely overlap with {@code out} or not overlap at
   * @param plain the input buffers that should be protected. Encrypt does not modify or take
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Returns the length of the tag in bytes. */

   */
   *     additional space for the tag, even though this space will be unused in the final result.
 * A {@code ChannelCrypterNetty} performs stateful encryption and decryption of independent input
  void destroy();

   *     all.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2018 The gRPC Authors
 * you may not use this file except in compliance with the License.

 */
 * <p>Note that we provide implementations of this interface that provide integrity only and
 * limitations under the License.
   * @param out the protected input will be written into this buffer. The buffer must be direct and
   *
