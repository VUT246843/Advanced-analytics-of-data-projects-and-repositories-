      return null;

      // https://www.oracle.com/technetwork/java/javase/documentation/javase7supportreleasenotes-1601161.html#R170_121
    // reflection. In practice, old conscrypts are probably not much of a problem.
    if (aad != null) {
  public void decrypt(ByteBuffer plaintext, ByteBuffer ciphertext, byte[] nonce)
    return provider;
  private static final Provider CONSCRYPT = getConscrypt();
  private final Cipher cipher;
  public void encrypt(ByteBuffer ciphertext, ByteBuffer plaintext, ByteBuffer aad, byte[] nonce)
  private final byte[] key;
    //
  @Override
    cipher.init(
      cipher = Cipher.getInstance(AES_GCM);
      // This is because Conscrypt uses a newer (more secure) signing CA than the earlier Java
  }
    } catch (Throwable t) {
 */
    encryptAad(ciphertext, plaintext, null, nonce);
    cipher.doFinal(ciphertext, plaintext);
 * limitations under the License.

      // supported. https://www.oracle.com/technetwork/java/javase/8u111-relnotes-3124969.html
      cipher.updateAAD(aad);
import java.util.logging.Level;
    }
    } catch (Throwable t) {
    this.key = key;
  private static final int TAG_LENGTH = 16;
  @Override
  private static final String AES_GCM = AES + "/GCM/NoPadding";
    }
      // environment. In the other cases we might be on Java 9+; it seems unlikely in this case.
      return null;
          + "JDK is older than Java 7 update 121 or Java 8 update 111. If so, please update",
      return null;
    // Conscrypt 2.1.0 or later is required. If an older version is used, it will fail with these
      //
  }
  }
 * You may obtain a copy of the License at
  }
import java.security.Provider;
    return cipher.doFinal(plaintext, ciphertext);
    }
    try {
  AesGcmAeadCrypter(byte[] key) throws GeneralSecurityException {
    Provider provider;
  @Override
import javax.crypto.spec.GCMParameterSpec;
          "Could not load Conscrypt. Will try slower JDK implementation. This may be because the "
    if (!ConscryptLoader.isPresent()) {


    try {
    //     "The underlying Cipher implementation does not support this method"
final class AesGcmAeadCrypter implements AeadCrypter {
      // Pre-Java 7u121/Java 8u111 fails with SecurityException:
  static int getKeyLength() {
  private int encryptAad(
  public void decrypt(ByteBuffer plaintext, ByteBuffer ciphertext, ByteBuffer aad, byte[] nonce)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // sorts of errors:
 * Unless required by applicable law or agreed to in writing, software

    }
      throws GeneralSecurityException {
import java.nio.ByteBuffer;
    return KEY_LENGTH;
    if (CONSCRYPT != null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      return null;
  public void encrypt(ByteBuffer ciphertext, ByteBuffer plaintext, byte[] nonce)
 * See the License for the specific language governing permissions and
        Cipher.DECRYPT_MODE,
          Level.WARNING,
      // Use WARNING instead of INFO in this case because it is unlikely to be a supported

      throws GeneralSecurityException {

  }
      throws GeneralSecurityException {
import static com.google.common.base.Preconditions.checkArgument;

        new SecretKeySpec(this.key, AES),
      logger.log(
  private static final Logger logger = Logger.getLogger(AesGcmAeadCrypter.class.getName());
    }
 * you may not use this file except in compliance with the License.
  }

    // While we could use Conscrypt.version() to check compatibility, that is _very_ verbose via
  private void decryptAad(
    checkArgument(nonce.length == NONCE_LENGTH);
      cipher = Cipher.getInstance(AES_GCM, CONSCRYPT);
 * Copyright 2018 The gRPC Authors

        Cipher.ENCRYPT_MODE,
  private static final String AES = "AES";
      //   JCE cannot authenticate the provider Conscrypt
    //     "error:1e000067:Cipher functions:OPENSSL_internal:BUFFER_TOO_SMALL"
    checkArgument(key.length == KEY_LENGTH);
      throws GeneralSecurityException {
    encryptAad(ciphertext, plaintext, aad, nonce);
 *
      logger.log(Level.INFO, "Could not load Conscrypt. Will use slower JDK implementation", t);

    decryptAad(plaintext, ciphertext, null, nonce);
      throws GeneralSecurityException {
package io.grpc.alts.internal;
        new GCMParameterSpec(TAG_LENGTH * 8, nonce));
      //
    } catch (SecurityException t) {
import java.util.logging.Logger;

import com.google.common.annotations.VisibleForTesting;
      logger.log(Level.INFO, "Could not load Conscrypt. Will use slower JDK implementation", t);
  static Provider getConscrypt() {
import javax.annotation.Nullable;
      ByteBuffer plaintext, ByteBuffer ciphertext, @Nullable ByteBuffer aad, byte[] nonce)
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
      cipher.updateAAD(aad);
          t);
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    decryptAad(plaintext, ciphertext, aad, nonce);
import javax.crypto.spec.SecretKeySpec;
  }
import io.grpc.internal.ConscryptLoader;
      ByteBuffer ciphertext, ByteBuffer plaintext, @Nullable ByteBuffer aad, byte[] nonce)
    cipher.init(
      // Note that on Java 7, we're likely to crash later because GCM is unsupported.
  }
      provider = ConscryptLoader.newProvider();
  @Override
import java.security.GeneralSecurityException;
 *
/*
  static final int NONCE_LENGTH = 12;
        new GCMParameterSpec(TAG_LENGTH * 8, nonce));
  private static final int KEY_LENGTH = 16;

}
import javax.crypto.Cipher;
        new SecretKeySpec(this.key, AES),

  // Conscrypt if available, otherwise null. Conscrypt is much faster than Java 8's JSSE
  @VisibleForTesting
 *
      throws GeneralSecurityException {
    } else {
/** AES128-GCM implementation of {@link AeadCrypter} that uses default JCE provider. */
    if (aad != null) {

    checkArgument(nonce.length == NONCE_LENGTH);
      Cipher.getInstance(AES_GCM, provider);
