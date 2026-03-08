    }

            .build()
            .withComment("Derived from NIST test vector 2")
            .withNonce("12153524c0895e81b2c28465")
          .isEqualTo(bufferSize - testVector.plaintext.length);
        TestVector.builder()
            .withAad("68f2e77696ce7ae8e2ca4ec588e54d002e58495c")
      return this;
public final class AesGcmHkdfAeadCrypterTest {
                    + "c6cd09debb29230a94c0cee15903656f85edb6fc509b1b28216382172ecbcc31e1e9b1")
                    + "c8cf09afb1663daa7b4017e6fc2c177c0c087c0df1162129952213cee1bc6e9c8495dd705e1f"
          ByteBuffer.wrap(testVector.plaintext),
                    + "f878e6cc3577768085c50a0e98fda6cbb8")
            .withNonce("12153524c0895e81b2c28465")
            .withPlaintext(
                    + "600dde")
            .withPlaintext("")
  private static class TestVectorBuilder {
      new TestVector[] {
            .withNonce("cafebabefacedbaddfcaf888")
      AesGcmHkdfAeadCrypter aeadCrypter = new AesGcmHkdfAeadCrypter(testVector.key);
            .withCiphertext("85e873e002f6ebdc4060954eb8675508")
                    + "cf0e2449a6b525b16aedf5aa0de657ba637b39")
            .withNonce("7ae8e2ca4ec500012e58495c")
import org.junit.runner.RunWith;
            .withAad(
      AesGcmHkdfAeadCrypter aeadCrypter = new AesGcmHkdfAeadCrypter(testVector.key);
                "d609b1f056637a0d46df998d88e5222ab2c2846512153524c0895e8108000f10111213141516171819"
                    + "363738393a3b3c3d3e3f404142434445464748490008")
    }
            .withNonce("000000000000000000000000")
                    + "363738393a3b0006")
            .build(),
                    + "363738393a0002")
            .build(),
                "88ee087fd95da9fbf6725aa9d757b0cd89ef097ed85ca8faf7735ba8d656b1cc8aec0a7ddb5fabf9f4"
            .withComment("Derived from IEEE 2.8.1 61-byte crypt")
      return this;
            .withCiphertext(
                "013fe00b5f11be7f866d0cbbc55a7a90003ee10a5e10bf7e876c0dbac45b7b91033de2095d13bc7d84"
            .withNonce("ca7ebabefacedbaddecaf888")
    }
                    + "a1bd5fb9a573590fba908e9c7a46c1f7ba0905d1b55ffda4")
          && plaintext == null
            .withKey(
      this.ciphertext = BaseEncoding.base16().lowerCase().decode(ciphertext);
      aad = builder.aad;
            .build(),
  private static class TestVector {
                "d9313225f88406e5a55909c5aff5269a86a7a9531534f7da2e4c303d8a318a721c3c0c95956809532f"
            .build(),
/*
            .withComment("Derived from IEEE 2.2.1 60-byte crypt")
                    + "fab7ba")
            .withComment(
            .withAad("e20106d7cd0df0761e8dcd3d88e54c2a76d457ed")
            .withComment("Derived from NIST test vector 1")
            .withCiphertext("813f0e630f96fb2d030f58d83f5cdfd0")
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435"
      assertWithMessage(msg).that(exactCiphertext).isEqualTo(testVector.ciphertext);
            .withNonce("f0761e8dcd3d000176d457ed")
            .withPlaintext(
            .withCiphertext(
                    + "1a1b1c1d1e1f202122232425262728292a2b2c2d2e2f30313233340001")
            .withComment("Derived from IEEE 2.8.2 61-byte crypt")
            .withNonce("000000000000000000000000")
            .withCiphertext(
                    + "22232425262728292a2b2c2d2e2f303132333435363738393a0003")
            .withComment("Derived from IEEE 2.3.1 60-byte auth")

import org.junit.Test;
            .build(),
      byte[] ciphertext = new byte[bufferSize];
            .withAad(
  /*
                "d609b1f056637a0d46df998d88e5222ab2c2846512153524c0895e8108000f10111213141516171819"
                    + "cd3f07")
            .withCiphertext("cca20eecda6283f09bb3543dd99edb9b")
                    + "cf0e2449a6b525b16aedf5aa0de657ba637b39")
          && key == null
        TestVector.builder()
                "Derived from adapted NIST test vector 4"
            .withComment("Derived from IEEE  2.6.1 61-byte crypt")
 */
                    + " for KDF counter boundary (flip nonce bit 16)")
            .withNonce("cafebabefacedbaddecaf888")
            .withCiphertext("3ea0b584f3c85e93f9320ea591699efb")

  @Test
            .withAad("feedfacedeadbeeffeedfacedeadbeefabaddad2")
import org.junit.runners.JUnit4;


                    + "ff1ea2")
                    + "48494a4b4c4d0007")
                "958ec3f6d60afeda99efd888f175e5fcd4c87b9bcc5c2f5426253a8b506296c8c43309ab2adb593946"
            .withAad(
                    + "cd3f07")
                    + "48494a4b4c4d0007")
            .build(),
                    + "3d")
            .withKey(
            .withAad("84c5d513d2aaf6e5bbd2727788e52f008932d6127cfde9f9e33724c6")
                "68f2e77696ce7ae8e2ca4ec588e541002e58495c08000f101112131415161718191a1b1c1d1e1f2021"
    TestVectorBuilder withCiphertext(String ciphertext) {
            .withCiphertext(
          .isEqualTo(bufferSize - testVector.ciphertext.length);
            .build(),
                    + "020202")
            .withNonce("7cfde9f9e33724c68932d612")
        TestVector.builder()
      i++;
            .withComment(
 * limitations under the License.
  public void testVectorDecrypt() throws GeneralSecurityException {

          && nonce == null
      byte[] exactCiphertext = Arrays.copyOf(ciphertext, testVector.ciphertext.length);
      ciphertext = builder.ciphertext;
      aeadCrypter.encrypt(
                    + "3bab4a0754b7dd68ca4de7ea2531b625eda01f89312b2ab957d5c7f8568dd95fcdcd1f")
            .withNonce("cafebabefacedb2ddecaf888")
            .withPlaintext("")
        TestVector.builder()
            .withKey(
          .that(ciphertextBuffer.remaining())
          && ciphertext == null) {
            .build(),
      if (comment == null
      assertWithMessage(msg).that(exactPlaintext).isEqualTo(testVector.plaintext);
                "0db4cf956b5f97eca4eab82a6955307f9ae02a32dd7d93f83d66ad04e1cfdc5182ad12abdea5bbb619"

            .withKey(
            .withCiphertext("51e9a8cb23ca2512c8256afff8e72d681aca19a1148ac115e83df4888cc00d11")
    byte[] aad;
            .withPlaintext("")
                "e650d3c0fb879327f2d03287fa93cd07342b136215adbca00c3bd5099ec41832b1d18e0423ed26bb12"
            .withCiphertext(
            .withNonce("7cfde9f9e33724c68932d612")
                "ad7a2bd03eac835a6f620fdcb506b345ac7b2ad13fad825b6e630eddb407b244af7829d23cae81586d"
                "feffe9928665731c6d6a8f9467308308fffee8938764721d6c6b8e9566318209fcfdeb908467711e6f"
            .withPlaintext(
                    + "850aac0223d0cf92c83db80795c3a17ecc1248bb00591712b1ae71e268164196252162810b"
  }
                    + "cf0e2449a6b525b16aedf5aa0de657ba637b39")
            .withKey(
 * See the License for the specific language governing permissions and
            .withKey(

                    + "cf0e2449a6b525b16aedf5aa0de657ba637b391aafd255")
      return new TestVector(this);
                    + "cf0e2449a6b525b16aedf5aa0de657ba637b39")
            .withPlaintext(
    byte[] ciphertext;
                    + "ff1ea2")
 * Unless required by applicable law or agreed to in writing, software
            .withKey(
                    + "6f0eb9")
            .withCiphertext(
import com.google.common.io.BaseEncoding;
                "1018ed5a1402a86516d6576d70b2ffccca261b94df88b58f53b64dfba435d18b2f6e3b7869f9353d4a"
 *
    TestVectorBuilder withNonce(String nonce) {
    TestVectorBuilder withPlaintext(String plaintext) {
                "84c5d513d2aaf6e5bbd2727788e523008932d6127cfde9f9e33724c608000f10111213141516171819"
                "071b113b0ca743fecccf3d051f737382061a103a0da642ffcdce3c041e727283051913390ea541fcce"
            .withAad("d609b1f056637a0d46df998d88e52e00b2c2846512153524c0895e81")
    TestVector(TestVectorBuilder builder) {
      this.comment = comment;
      comment = builder.comment;
      plaintext = builder.plaintext;
   *  http://www.ieee802.org/1/files/public/docs2011/bn-randall-test-vectors-0511-v1.pdf
            .withCiphertext("b232cc1da5117bf15003734fa599d271")
                "e3c08a8f06c6e3ad95a70557b23f75483ce33021a9c72b7025666204c69c0b72e1c2888d04c4e1af97"
        TestVector.builder()
                    + "688d96")
            .build(),
            .withPlaintext(
    byte[] nonce;
   *  IEEE vectors from:
                "b44d072011cd36d272a9b7a98db9aa90cbc5c67b93ddce67c854503214e2e896ec7e9db649ed4bcf6f"
/** Unit tests for {@link AesGcmHkdfAeadCrypter}. */
                "ad7a2bd03eac835a6f620fdcb506b345ac7b2ad13fad825b6e630eddb407b244af7829d23cae81586d"
                    + "04")
        TestVector.builder()
        TestVector.builder()
                    + "0005")
    for (TestVector testVector : testVectors) {
            .withCiphertext(
        TestVector.builder()
                "fbd528448d0346bfa878634864d407a35a039de9db2f1feb8e965b3ae9356ce6289441d77f8f0df294"
            .withCiphertext(
                    + "7058ab")
            .withKey(
            .withComment("Derived from IEEE 2.6.2 61-byte crypt")
                "d9313225f88406e5a55909c5aff5269a86a7a9531534f7da2e4c303d8a318a721c3c0c95956809532f"
import java.util.Arrays;
            .withKey(
 *
                "e20106d7cd0df0761e8dcd3d88e5400076d457ed08000f101112131415161718191a1b1c1d1e1f2021"
                "d9313225f88406e5a55909c5aff5269a86a7a9531534f7da2e4c303d8a318a721c3c0c95956809532f"
                    + "00")
   * expandedKey = (key||(key ^ {0x01, .., 0x01})||key ^ {0x02,..,0x02}))[0:44].
            .withKey(
            .withAad("feedfacedeadbeeffeedfacedeadbeefabaddad2")
            .build(),
            .withPlaintext("")
                    + "28a1f4c644a949fc31dc9279706ddba33f")
            .withAad("")
        TestVector.builder()
                    + "c8cf09afb1663daa7b4017e6fc2c177c0c087c4764565d077e9124001ddb27fc0848c5")
                "88ee087fd95da9fbf6725aa9d757b0cd89ef097ed85ca8faf7735ba8d656b1cc8aec0a7ddb5fabf9f4"
                    + "32ecd5d09a056d70be583f0d10829d9387d07d33d872e490")
                    + "688d96")
      this.aad = BaseEncoding.base16().lowerCase().decode(aad);
                    + "688d96")
  public void testVectorEncrypt() throws GeneralSecurityException {
            .withCiphertext(
    final byte[] ciphertext;
                    + "2e5e5965f29a19f99416b0016b54585d12553783ba59e9f782e82e097c336bf7989f08")
    }
    final byte[] plaintext;
    }
                "db3d25719c6b0a3ca6145c159d5c6ed9aff9c6e0b79f17019ea923b8665ddf52137ad611f0d1bf417a"
            .withComment("Derived from IEEE 2.3.2 60-byte auth")
            .withPlaintext(
    byte[] plaintext;
            .withKey(
            .withCiphertext(
  }
                    + "600dde")
  }
            .withCiphertext("58837a10562b0f1f8edbe58ca55811d3")
      int bufferSize = testVector.ciphertext.length;
  }
            .withAad("feedfacedeadbeeffeedfacedeadbeefabaddad2")
                    + "d89068")
                    + "7058ab")
                    + "a50755")
    for (TestVector testVector : testVectors) {
                "d9313225f88406e5a55909c5aff5269a86a7a9531534f7da2e4c303d8a318a721c3c0c95956809532f"
 *     http://www.apache.org/licenses/LICENSE-2.0
                    + "22232425262728292a2b2c2d2e2f303132333435363738393a3b3c3d3e3f4041424344454647"
            .withCiphertext(
            .withNonce("12153524c0895e81b2c28465")
package io.grpc.alts.internal;
            .withKey(
            .withCiphertext(
        TestVector.builder()
                "4c973dbc7364621674f8b5b89e5c15511fced9216490fb1c1a2caa0ffe0407e54e953fbe7166601476"
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333400"
                "1018ed5a1402a86516d6576d70b2ffccca261b94df88b58f53b64dfba435d18b2f6e3b7869f9353d4a"
                "feffe9928665731c6d6a8f9467308308fffee8938764721d6c6b8e9566318209fcfdeb908467711e6f"
            .build(),
        TestVector.builder()
          .that(plaintextBuffer.remaining())
            .withComment("Derived from IEEE 2.2.2 60-byte crypt")
                    + "1a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435363738393a3b3c3d3e3f"
                "feffe9928665731c6d6a8f9467308308fffee8938764721d6c6b8e9566318209fcfdeb908467711e6f"
            .withNonce("7ae8e2ca4ec500012e58495c")
                "83c093b58de7ffe1c0da926ac43fb3609ac1c80fee1b624497ef942e2f79a82381c291b78fe5fde3c2"
            .build(),
                "83c093b58de7ffe1c0da926ac43fb3609ac1c80fee1b624497ef942e2f79a82381c291b78fe5fde3c2"
                    + " for KDF counter boundary (flip nonce bit 15)")
    TestVectorBuilder withKey(String key) {
@RunWith(JUnit4.class)
            .withNonce("7cfde9f9e33724c68932d612")
          testVector.nonce);
                "Derived from adapted NIST test vector 4"
            .withComment("Derived from IEEE 2.5.2 65-byte auth")
            .withComment("Derived from NIST test vector 3")
}
                "Derived from adapted NIST test vector 4"
                "e20106d7cd0df0761e8dcd3d88e5400076d457ed08000f101112131415161718191a1b1c1d1e1f2021"
            .withNonce("7cfde9f9e33724c68932d612")
 * you may not use this file except in compliance with the License.
          ByteBuffer.wrap(testVector.ciphertext),

        TestVector.builder()
    TestVectorBuilder withComment(String comment) {
            .withComment("Derived from NIST test vector 4")
      return this;
                "8af37ea5684a4d81d4fd817261fd9743099e7e6a025eaacf8e54b124fb5743149e05cb89f4a49467fe"
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435"
            .withAad("")
                    + "22232425262728292a2b2c2d2e2f303132333435363738393a3b3c3d3e3f4041424344454647"
    String comment;
            .withPlaintext(
    static TestVectorBuilder builder() {
          plaintextBuffer,
            .build(),
      byte[] exactPlaintext = Arrays.copyOf(plaintext, testVector.plaintext.length);
                    + "6f0eb9")
                    + "363738393a3b0006")
            .withCiphertext("c2722ff6ca29a257718a529d1f0c6a3b")
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435"
            .withAad("feedfacedeadbeeffeedfacedeadbeefabaddad2")
                "4c973dbc7364621674f8b5b89e5c15511fced9216490fb1c1a2caa0ffe0407e54e953fbe7166601476"
            .withKey(
            .withAad("d609b1f056637a0d46df998d88e52e00b2c2846512153524c0895e81")
            .withKey(
            .withKey(
            .withCiphertext("77e5a44c21eb07188aacbd74d1980e97")
                "fd96b715b93a13346af51e8acdf792cdc7b2686f8574c70e6b0cbf16291ded427ad73fec48cd298e05"
import java.security.GeneralSecurityException;
      key = builder.key;
    int i = 0;
            .withPlaintext("00000000000000000000000000000000")
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435"
            .withCiphertext("294e028bf1fe6f14c4e8f7305c933eb5")
                "e3c08a8f06c6e3ad95a70557b23f75483ce33021a9c72b7025666204c69c0b72e1c2888d04c4e1af97"
            .withAad(
      String msg = "Failure for test vector " + i + " " + testVector.comment;

          ciphertextBuffer,
            .withComment("Derived from IEEE 2.1.1 54-byte auth")
        TestVector.builder()
            .withAad(
                    + "a50755")
            .withKey(
                "Derived from adapted NIST test vector 4"
            .withKey(
            .withNonce("f0761e8dcd3d000176d457ed")
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333400"
                    + "1a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435363738393a3b3c3d3e3f"
            .withCiphertext(
            .build(),
            .withAad("e20106d7cd0df0761e8dcd3d88e54c2a76d457ed")
            .withNonce("f0761e8dcd3d000176d457ed")
                "0000000000000000000000000000000001010101010101010101010101010101020202020202020202"
            .build(),
                    + "0005")
                    + "b8f8133e77f659132502bad63f5713d57d0c11e0f871ed")
            .withComment("Derived from IEEE 2.1.2 54-byte auth")
        TestVector.builder()
        TestVector.builder()
      }
            .withAad(
                    + "688d96")
   */

 * You may obtain a copy of the License at
                "feffe9928665731c6d6a8f9467308308fffee8938764721d6c6b8e9566318209fcfdeb908467711e6f"
      this.plaintext = BaseEncoding.base16().lowerCase().decode(plaintext);
            .withComment(
            .build(),
      this.nonce = BaseEncoding.base16().lowerCase().decode(nonce);
            .withKey(
                "071b113b0ca743fecccf3d051f737382061a103a0da642ffcdce3c041e727283051913390ea541fcce"
            .withPlaintext(
            .withPlaintext(
  @Test
            .withNonce("cafebabefacedbaddecaf888")
      aeadCrypter.decrypt(
      String msg = "Failure for test vector " + i + " " + testVector.comment;
    byte[] key;
   *  http://csrc.nist.gov/groups/ST/toolkit/BCM/documents/proposedmodes/gcm/gcm-revised-spec.pdf
                "68f2e77696ce7ae8e2ca4ec588e541002e58495c08000f101112131415161718191a1b1c1d1e1f2021"
import java.nio.ByteBuffer;
    int i = 0;
            .withKey(
            .withAad(
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435"

                "691d3ee909d7f54167fd1ca0b5d769081f2bde1aee655fdbab80bd5295ae6be76b1f3ceb0bd5f74365"
                "feffe9928665731c6d6a8f9467308308fffee8938764721d6c6b8e9566318209fcfdeb908467711e6f"
                "691d3ee909d7f54167fd1ca0b5d769081f2bde1aee655fdbab80bd5295ae6be76b1f3ceb0bd5f74365"
    }
            .withAad("")
                "d9313225f88406e5a55909c5aff5269a86a7a9531534f7da2e4c303d8a318a721c3c0c95956809532f"
    }
                "1641f28ec13afcc8f7903389787201051644914933e9202bb9d06aa020c2a67ef51dfe7bc00a856c55"
                    + "1a1b1c1d1e1f202122232425262728292a2b2c2d2e2f30313233340001")
            .withKey(
   *
            .withPlaintext(
      // The plaintext buffer might require space for the tag to decrypt (e.g., for conscrypt).
                    + "7ca85e45afe106ff9c7569d335d086ae6c03f00987ccd6")
            .withPlaintext("")
                    + "22232425262728292a2b2c2d2e2f303132333435363738393a0003")
      byte[] plaintext = new byte[bufferSize];

    }
                    + "363738393a0002")

    final byte[] key;
 * distributed under the License is distributed on an "AS IS" BASIS,
        TestVector.builder()
                    + "cf0e2449a6b525b16aedf5aa0de657ba637b39")
  private static final TestVector[] testVectors =
        TestVector.builder()
                    + "020202")
                "013fe00b5f11be7f866d0cbbc55a7a90003ee10a5e10bf7e876c0dbac45b7b91033de2095d13bc7d84"
                    + "688d96")
            .build(),
            .withAad(
      return new TestVectorBuilder();
 * Copyright 2018 The gRPC Authors
    }
        TestVector.builder()
                "feffe9928665731c6d6a8f9467308308fffee8938764721d6c6b8e9566318209fcfdeb908467711e6f"
          testVector.nonce);
                    + "688d96")
            .build(),
                    + "fab7ba")
            .withComment("Derived from IEEE 2.4.2 54-byte crypt")
        TestVector.builder()
            .withPlaintext(
            .withCiphertext(
            .withPlaintext(
            .withAad("feedfacedeadbeeffeedfacedeadbeefabaddad2")
            .withComment(
            .build(),
 * Licensed under the Apache License, Version 2.0 (the "License");
          ByteBuffer.wrap(testVector.aad),
            .withComment("Derived from IEEE 2.7.1 79-byte crypt")
            .withKey(
      assertWithMessage(msg)
                    + "04")
                "b68f6300c2e9ae833bdc070e24021a3477118e78ccf84e11a485d861476c300f175353d5cdf92008a4"
    }
      };
            .withPlaintext("")

            .withAad("68f2e77696ce7ae8e2ca4ec588e54d002e58495c")
            .withNonce("12153524c0895e81b2c28465")
            .withComment("Derived from IEEE 2.5.1 65-byte auth")

    final byte[] nonce;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        TestVector.builder()
            .build(),


            .withComment("Derived from IEEE 2.7.2 79-byte crypt")

            .build(),
            .withPlaintext("")
        TestVector.builder()
      int bufferSize = testVector.ciphertext.length;
        TestVector.builder()
        TestVector.builder()
    TestVectorBuilder withAad(String aad) {
                "ff1910d35ad7e5657890c7c560146fd038707f204b66edbc3d161f8ace244b985921023c436e3a1c35"
      i++;
      return this;
            .withKey(
   * Key expanded by setting
            .withAad("84c5d513d2aaf6e5bbd2727788e52f008932d6127cfde9f9e33724c6")
                "08000f101112131415161718191a1b1c1d1e1f202122232425262728292a2b2c2d2e2f303132333435"
      nonce = builder.nonce;
        TestVector.builder()
                "84c5d513d2aaf6e5bbd2727788e523008932d6127cfde9f9e33724c608000f10111213141516171819"
          && aad == null
      this.key = BaseEncoding.base16().lowerCase().decode(key);
import static com.google.common.truth.Truth.assertWithMessage;
      return this;
                    + "891f37ea438b223e3bf2bdc53d4c5a74fb680bb312a8dec6f7252cbcd7f5799750ad78")
      ByteBuffer ciphertextBuffer = ByteBuffer.wrap(ciphertext);
                    + "d89068")
    }
                    + " for KDF counter boundary (flip nonce bit 64)")
        throw new IllegalStateException("All fields must be set before calling build().");
            .withComment("Derived from IEEE 2.4.1 54-byte crypt")
            .withKey(
      return this;
    TestVector build() {
            .withNonce("7ae8e2ca4ec500012e58495c")

    final String comment;
                    + "f4")
                "d9313225f88406e5a55909c5aff5269a86a7a9531534f7da2e4c303d8a318a721c3c0c95956809532f"
                    + "2541d95e80811e04e706b1498f2c407c7fb234f8cc01a647550ee6b557b35a7e3945381821"
      assertWithMessage(msg)
                    + " for KDF counter boundary (flip nonce bit 63)")
                "0000000000000000000000000000000001010101010101010101010101010101020202020202020202"
          ByteBuffer.wrap(testVector.aad),
            .withPlaintext(
            .build(),
            .withNonce("cafebbbefacedbaddecaf888")
                "c0121e6c954d0767f96630c33450999791b2da2ad05c4190169ccad9ac86ff1c721e3d82f2ad22ab46"
            .withPlaintext("")
      ByteBuffer plaintextBuffer = ByteBuffer.wrap(plaintext);
            .withPlaintext(
            .withKey(
 *
            .withPlaintext("")
            .withNonce("f0761e8dcd3d000176d457ed")
    final byte[] aad;
            .build(),
   * NIST vectors from:
                    + "363738393a3b3c3d3e3f404142434445464748490008")
            .withNonce("7ae8e2ca4ec500012e58495c")
