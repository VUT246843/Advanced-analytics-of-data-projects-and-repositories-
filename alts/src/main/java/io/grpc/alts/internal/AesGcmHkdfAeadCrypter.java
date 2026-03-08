  private final byte[] nonceBuffer = new byte[NONCE_LENGTH];

    checkArgument(key.length == KEY_LENGTH);
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
package io.grpc.alts.internal;
    maybeRekey(nonce);
    aeadCrypter.decrypt(plaintext, ciphertext, aad, nonceBuffer);
    for (int i = 0; i < NONCE_LENGTH; i++) {
  }
      }
    aeadCrypter.decrypt(plaintext, ciphertext, nonceBuffer);
 * Copyright 2018 The gRPC Authors
      throws GeneralSecurityException {
  @Override
  private static boolean arrayEqualOn(byte[] a, int aPos, byte[] b, int bPos, int length) {
  }

 * See the License for the specific language governing permissions and
  private AeadCrypter aeadCrypter;
  // Use remaining bytes of 64-bit counter included in nonce for key derivation.
    mac.init(new SecretKeySpec(key, mac.getAlgorithm()));
 * key is computed as HKDF-expand(kdfKey, nonce[2..7]), i.e., the first 2 bytes are ignored to

 * Licensed under the Apache License, Version 2.0 (the "License");

    int aeKeyLen = AesGcmAeadCrypter.getKeyLength();
import java.util.Arrays;

 * {@link AeadCrypter} implementation based on {@link AesGcmAeadCrypter} with nonce-based rekeying
      if (a[aPos + i] != b[bPos + i]) {
 * using HKDF-expand and random nonce-mask that is XORed with the given nonce/counter. The AES-GCM
    maybeRekey(nonce);
/*
  }
    maskNonce(nonceBuffer, nonceMask, nonce);
  AesGcmHkdfAeadCrypter(byte[] key) {
import java.nio.ByteBuffer;

    System.arraycopy(nonce, KDF_COUNTER_OFFSET, kdfCounter, 0, KDF_COUNTER_LENGTH);
    mac.update((byte) 0x01);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    this.nonceMask = Arrays.copyOfRange(key, KDF_KEY_LENGTH, KDF_KEY_LENGTH + NONCE_LENGTH);
      throws GeneralSecurityException {
  @Override
 * are ignored to allow for optimizations (use same AEAD context for both directions, store counter
    for (int i = 0; i < length; i++) {
    if (aeadCrypter != null

      return;
  private static byte[] hkdfExpandSha256(byte[] key, byte[] info) throws GeneralSecurityException {

    maskNonce(nonceBuffer, nonceMask, nonce);
    mac.update(info);

  private final byte[] nonceMask;
  }
    maybeRekey(nonce);

  private void maybeRekey(byte[] nonce) throws GeneralSecurityException {
  }
  }
import javax.crypto.Mac;
  private static final int KDF_KEY_LENGTH = 32;
}
  }
 */
  private static final int NONCE_LENGTH = AesGcmAeadCrypter.NONCE_LENGTH;
    checkArgument(nonce.length == NONCE_LENGTH);
    return true;

 *
    this.kdfKey = Arrays.copyOf(key, KDF_KEY_LENGTH);

  // Rekey after 2^(2*8) = 2^16 operations by ignoring the first 2 nonce bytes for key derivation.

 *
  }

    aeadCrypter.encrypt(ciphertext, plaintext, nonceBuffer);
import javax.crypto.spec.SecretKeySpec;
      throws GeneralSecurityException {
  private static void maskNonce(byte[] nonceBuffer, byte[] nonceMask, byte[] nonce) {
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
  public void encrypt(ByteBuffer ciphertext, ByteBuffer plaintext, ByteBuffer aad, byte[] nonce)
import static com.google.common.base.Preconditions.checkArgument;
      throws GeneralSecurityException {
    }
    maybeRekey(nonce);
  static int getKeyLength() {
 * require rekeying only after 2^16 operations and the last 4 bytes (including the direction bit)
        return false;
  public void decrypt(ByteBuffer plaintext, ByteBuffer ciphertext, byte[] nonce)
  private static final int KEY_LENGTH = KDF_KEY_LENGTH + NONCE_LENGTH;
  public void encrypt(ByteBuffer ciphertext, ByteBuffer plaintext, byte[] nonce)
  public void decrypt(ByteBuffer plaintext, ByteBuffer ciphertext, ByteBuffer aad, byte[] nonce)
    aeadCrypter.encrypt(ciphertext, plaintext, aad, nonceBuffer);

  private final byte[] kdfCounter = new byte[KDF_COUNTER_LENGTH];
import java.security.GeneralSecurityException;
    maskNonce(nonceBuffer, nonceMask, nonce);
  }
    }
  private static final int KDF_COUNTER_OFFSET = 2;
    return mac.doFinal();
  private final byte[] kdfKey;
        && arrayEqualOn(nonce, KDF_COUNTER_OFFSET, kdfCounter, 0, KDF_COUNTER_LENGTH)) {
  }
  private static final int KDF_COUNTER_LENGTH = 6;
      nonceBuffer[i] = (byte) (nonceMask[i] ^ nonce[i]);
 * You may obtain a copy of the License at
    Mac mac = Mac.getInstance("HMACSHA256");
    aeadCrypter = new AesGcmAeadCrypter(aeKey);
final class AesGcmHkdfAeadCrypter implements AeadCrypter {
  @Override
 */
    byte[] aeKey = Arrays.copyOf(hkdfExpandSha256(kdfKey, kdfCounter), aeKeyLen);
 * you may not use this file except in compliance with the License.
 *

    return KEY_LENGTH;
  @Override
 * Unless required by applicable law or agreed to in writing, software
 * as unsigned long and boolean for direction).
    maskNonce(nonceBuffer, nonceMask, nonce);
