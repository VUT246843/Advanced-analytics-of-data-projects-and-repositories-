
package io.grpc;
    public String getMessageEncoding() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 * Tests for {@link DecompressorRegistry}.
   * This test will likely change once encoders are advertised
      return is;
 * See the License for the specific language governing permissions and
  }
    public InputStream decompress(InputStream is) throws IOException {

      return "dummy";
    assertTrue(registry.getAdvertisedMessageEncodings()
  }


import org.junit.runner.RunWith;
 *
 * you may not use this file except in compliance with the License.
        DecompressorRegistry.getDefaultInstance().getKnownMessageEncodings());
    assertFalse(registry.getAdvertisedMessageEncodings()

import java.io.InputStream;
 * Unless required by applicable law or agreed to in writing, software
        DecompressorRegistry.getDefaultInstance().lookupDecompressor("identity"));
 */

 * Copyright 2015 The gRPC Authors
/**
  }
import static org.junit.Assert.assertNotNull;
   */
    @Override
    registry = registry.with(dummyDecompressor, true);
    assertNotNull("Expected gzip to be registered",

import static org.junit.Assert.assertTrue;

  private static final class Dummy implements Decompressor {
  public void registerDecompressor_nonadvertisedDecompressor() {
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void getKnownMessageEncodings_checkDefaultMessageEncodingsExist() {

    assertEquals(knownEncodings,
/*
 * limitations under the License.
  public void lookupDecompressor_checkDefaultMessageEncodingsExist() {
import java.util.HashSet;
import org.junit.runners.JUnit4;
  public void registerDecompressor_advertisedDecompressor() {
    knownEncodings.add("gzip");
    assertTrue(registry.getAdvertisedMessageEncodings().isEmpty());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertNotNull("Expected identity to be registered",


  private DecompressorRegistry registry = DecompressorRegistry.emptyInstance();
    }
  public void getAdvertisedMessageEncodings_noEncodingsAdvertised() {
import static org.junit.Assert.assertEquals;
    knownEncodings.add("identity");
  }
    Set<String> knownEncodings = new HashSet<>();
import java.util.Set;
        DecompressorRegistry.getDefaultInstance().lookupDecompressor("gzip"));


    // Explicitly put the names in, rather than link against MessageEncoding
        .contains(dummyDecompressor.getMessageEncoding()));
    }
}
  @Test
 *
import org.junit.Test;
 *
public class DecompressorRegistryTest {
import static org.junit.Assert.assertFalse;
 * You may obtain a copy of the License at
  }
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.io.IOException;


  /*
    @Override

  @Test
  }
    registry = registry.with(dummyDecompressor, false);
@RunWith(JUnit4.class)
  @Test
        .contains(dummyDecompressor.getMessageEncoding()));
  private final Dummy dummyDecompressor = new Dummy();
  @Test
