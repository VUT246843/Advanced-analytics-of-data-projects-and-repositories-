    } catch (GeneralSecurityException ex) {

    for (ReferenceCounted reference : references) {
 * you may not use this file except in compliance with the License.
    byte[] maxFirstPred = Arrays.copyOf(maxFirst, maxFirst.length);
import static com.google.common.truth.Truth.assertThat;
    incrementCounter(counter, oldCounter);
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
    server = new AltsChannelCrypter(new byte[AltsChannelCrypter.getKeyLength()], false);
    AltsChannelCrypter client =
@RunWith(JUnit4.class)
package io.grpc.alts.internal;
import org.junit.After;

 * See the License for the specific language governing permissions and
    byte[] oldCounter = new byte[AltsChannelCrypter.getCounterLength()];
      incrementCounter(counter, oldCounter);



    client.encrypt(frameEncrypt1.out, frameEncrypt1.plain);
    String message = "Hello world";
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.util.Arrays;
      reference.release();
import org.junit.runner.RunWith;
    } catch (GeneralSecurityException ex) {

          (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00
 *
  @Before
    assertThat(oldCounter).isEqualTo(maxSecondPred);
    }
          (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF,
    server.destroy();
    }

 *     http://www.apache.org/licenses/LICENSE-2.0
  public void overflowsServer() throws GeneralSecurityException {

 * Copyright 2018 The gRPC Authors
import java.security.GeneralSecurityException;
    byte[] counter = Arrays.copyOf(maxFirstPred, maxFirstPred.length);
          (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF,
    GcFinalization.awaitFullGc();
  public void tearDown() throws GeneralSecurityException {
      incrementCounter(counter, oldCounter);
    assertThat(oldCounter).isEqualTo(maxSecond);
import org.junit.Test;
import io.netty.util.ReferenceCounted;
import static org.junit.Assert.fail;

        };
      assertThat(ex).hasMessageThat().contains("Counter has overflowed");
  public void setUp() throws GeneralSecurityException {
        };

 * limitations under the License.
    incrementCounter(counter, oldCounter);
import org.junit.Before;
import io.netty.util.ResourceLeakDetector;

  }
    // Increase counters to get a new KDF counter value (first two bytes are skipped).

  }

    assertThat(counter).isEqualTo(maxFirst);
  public void encryptDecryptKdfCounterIncr() throws GeneralSecurityException {
        new AltsChannelCrypter(new byte[AltsChannelCrypter.getKeyLength()], true);
    ResourceLeakDetector.setLevel(Level.PARANOID);
    // Increase our chances to detect ByteBuf leaks.

    server.incrementInCounterForTesting(1 << 17);
    FrameEncrypt frameEncrypt1 = createFrameEncrypt(message);
    maxSecondPred[0]--;
        new byte[] {

    references.clear();

 *
 */
          (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF,
  @After
    assertThat(counter).isEqualTo(maxFirst);

    byte[] counter = Arrays.copyOf(maxSecondPred, maxSecondPred.length);
    byte[] oldCounter = new byte[AltsChannelCrypter.getCounterLength()];
  }
    server.decrypt(frameDecrypt2.out, frameDecrypt2.tag, frameDecrypt2.ciphertext);
    server.decrypt(frameDecrypt1.out, frameDecrypt1.tag, frameDecrypt1.ciphertext);
    try {
        .isEqualTo(frameDecrypt1.out);

    client.destroy();
import org.junit.runners.JUnit4;
    FrameDecrypt frameDecrypt1 = frameDecryptOfEncrypt(frameEncrypt1);
  }
    client = new AltsChannelCrypter(new byte[AltsChannelCrypter.getKeyLength()], true);


    FrameEncrypt frameEncrypt2 = createFrameEncrypt(message);
/** Unit tests for {@link AltsChannelCrypter}. */
  @Test

public final class AltsChannelCrypterTest extends ChannelCrypterNettyTestBase {

  }
}
    FrameDecrypt frameDecrypt2 = frameDecryptOfEncrypt(frameEncrypt2);
    assertThat(counter).isEqualTo(maxSecond);

    assertThat(frameEncrypt1.plain.get(0).slice(0, frameDecrypt1.out.readableBytes()))
      assertThat(ex).hasMessageThat().contains("Counter has overflowed");
 * Unless required by applicable law or agreed to in writing, software
    assertThat(oldCounter).isEqualTo(maxFirstPred);
        new byte[] {
    byte[] maxFirst =
      fail("Exception expected");
import static io.grpc.alts.internal.AltsChannelCrypter.incrementCounter;
    client.encrypt(frameEncrypt2.out, frameEncrypt2.plain);
    try {
    byte[] maxSecond =
 *
    AltsChannelCrypter server =
    assertThat(frameEncrypt2.plain.get(0).slice(0, frameDecrypt2.out.readableBytes()))
      fail("Exception expected");
    }
          (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF,
import com.google.common.testing.GcFinalization;
    client.incrementOutCounterForTesting(1 << 17);
          (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x80
        .isEqualTo(frameDecrypt2.out);
    assertThat(oldCounter).isEqualTo(maxFirst);
    maxFirstPred[0]--;


 * distributed under the License is distributed on an "AS IS" BASIS,
/*
import io.netty.util.ResourceLeakDetector.Level;


        new AltsChannelCrypter(new byte[AltsChannelCrypter.getKeyLength()], false);
    byte[] maxSecondPred = Arrays.copyOf(maxSecond, maxSecond.length);
    assertThat(counter).isEqualTo(maxSecond);
  public void overflowsClient() throws GeneralSecurityException {
  @Test
