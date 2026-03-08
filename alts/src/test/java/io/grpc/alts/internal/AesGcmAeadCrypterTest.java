import org.conscrypt.Conscrypt;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2020 The gRPC Authors
  public void getConscrypt_worksWhenConscryptIsAvailable() {

}
import org.junit.runners.JUnit4;
package io.grpc.alts.internal;
  @Test
 * limitations under the License.
import static com.google.common.truth.Truth.assertThat;
 *
 * You may obtain a copy of the License at
    assume().that(Conscrypt.isAvailable()).isTrue();
import org.junit.runner.RunWith;
 * Unless required by applicable law or agreed to in writing, software
import static com.google.common.truth.TruthJUnit.assume;
 *

 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
@RunWith(JUnit4.class)
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(AesGcmAeadCrypter.getConscrypt()).isNotNull();
public final class AesGcmAeadCrypterTest {

  }
/*
 * you may not use this file except in compliance with the License.

 *
import org.junit.Test;
 *     http://www.apache.org/licenses/LICENSE-2.0
