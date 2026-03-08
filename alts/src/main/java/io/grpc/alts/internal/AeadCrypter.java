   * @param ciphertext the ciphertext and tag that should be decrypted.
 * distributed under the License is distributed on an "AS IS" BASIS,
   * @param aad additional data that is checked for authenticity.
      throws GeneralSecurityException;
 * You may obtain a copy of the License at
   * Decrypt ciphertext into plaintext buffer using the given nonce.
 * Licensed under the Apache License, Version 2.0 (the "License");
/*

   *
   * @param nonce the nonce that was used for the encryption.
  /**
   * @throws GeneralSecurityException if the tag is invalid or any of the inputs do not have the
  void encrypt(ByteBuffer ciphertext, ByteBuffer plaintext, ByteBuffer aad, byte[] nonce)
      throws GeneralSecurityException;
   *

   * @param ciphertext the ciphertext and tag that should be decrypted.
interface AeadCrypter {
 */
 * you may not use this file except in compliance with the License.
   */
 *     http://www.apache.org/licenses/LICENSE-2.0
  void decrypt(ByteBuffer plaintext, ByteBuffer ciphertext, ByteBuffer aad, byte[] nonce)
      throws GeneralSecurityException;
import java.nio.ByteBuffer;

 *
   * @throws GeneralSecurityException if ciphertext buffer is short or the nonce does not have the
 *
   */
   *     expected size.
   * @throws GeneralSecurityException if ciphertext buffer is short or the nonce does not have the

   *     expected size.
   * Encrypt plaintext into ciphertext buffer using the given nonce.
 *
  void decrypt(ByteBuffer plaintext, ByteBuffer ciphertext, byte[] nonce)
   */

   * @param plaintext the decrypted plaintext will be written into this buffer.
  /**
   */
   * @param nonce the unique nonce used for the encryption.
   * @throws GeneralSecurityException if the tag is invalid or any of the inputs do not have the
   * Decrypt ciphertext into plaintext buffer using the given nonce.
   * @param plaintext the input that should be encrypted.
  /**
   * @param ciphertext the encrypted plaintext and the tag will be written into this buffer.
}
 * limitations under the License.
   * @param ciphertext the encrypted plaintext and the tag will be written into this buffer.
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
import java.security.GeneralSecurityException;
  void encrypt(ByteBuffer ciphertext, ByteBuffer plaintext, byte[] nonce)
/**
   *     expected size.
 */
package io.grpc.alts.internal;
 * nonces. Authenticated additional data is supported.
   *
   * @param plaintext the decrypted plaintext will be written into this buffer.
   * @param nonce the unique nonce used for the encryption.

 * See the License for the specific language governing permissions and
   *     expected size.
   * @param plaintext the input that should be encrypted.
   * Encrypt plaintext into ciphertext buffer using the given nonce with authenticated data.
   * @param nonce the nonce that was used for the encryption.
   * @param aad additional data that should be authenticated, but not encrypted.
 * Copyright 2018 The gRPC Authors
      throws GeneralSecurityException;
 * {@code AeadCrypter} performs authenticated encryption and decryption for a fixed key given unique
   *
