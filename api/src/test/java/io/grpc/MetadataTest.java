      }
  /** A pattern commonly used to avoid unnecessary serialization of immutable objects. */
  @Test
  }
        .addEqualityGroup(new Object(){})
      assertEquals("İ", "i".toUpperCase());
    metadata.discardAll(KEY);
  }

    assertEquals("CASE", k2.originalName());
import com.google.common.io.ByteStreams;
    @Override
/**

    }
  @Test

    h.put(Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER), "ascii");


 * See the License for the specific language governing permissions and
    assertEquals(lance, raw.get(KEY));
import static org.junit.Assert.assertFalse;
    // Check that the casing is preserved.
      Metadata.Key<String> keyUpperCase
    t.put(Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER), "ascii");
    public int read() throws IOException {
    public boolean equals(Object o) {
    Fish salmon = new Fish("salmon");

      };
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    }

  public void mergeExpands() {
  public void verifyToString_usingBinary() {
  @Test
import org.junit.runner.RunWith;
    Metadata h = new Metadata();


      Fish fish = (Fish) o;
    h.put(Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER), "ascii");
    assertEquals(serialized[0], metadata.serialize()[0]);

  @Test
          = Metadata.Key.of("IF-MODIFIED-SINCE", Metadata.ASCII_STRING_MARSHALLER);
    assertEquals(salmon, FISH_STREAM_MARSHALLER.parseStream((InputStream) serialized[3]));
 * Copyright 2014 The gRPC Authors
 * Tests for {@link Metadata}.
import java.util.Locale;
 *     http://www.apache.org/licenses/LICENSE-2.0
    public InputStream toStream(Fish fish) {
    Metadata h1 = new Metadata();
        () -> Metadata.Key.of("nonbinary", FISH_MARSHALLER));

    h.put(KEY_IMMUTABLE, salmon);
  }
    assertEquals("Metadata(test=ascii,test-bin=YmluYXJ5)", t.toString());
    h.put(KEY_STREAMED, salmon);
        }
      return "Fish(" + name + ")";
 *
    } catch (IllegalArgumentException e) {
  public void testGetAllNoRemove() {
    Fish salmon = new Fish("salmon");
import java.io.ByteArrayInputStream;
    assertNull(metadata.getAll(KEY));
    assertThat(e).hasMessageThat()
      byte[][] bytes = metadata.serialize();
  }
    Metadata h = new Metadata(KEY.asciiName(), LANCE_BYTES);

    assertEquals(Arrays.asList(lance, lance), Lists.newArrayList(metadata.removeAll(KEY)));

    Fish lance = new Fish(LANCE);
  public void streamedValueDifferentKey() {
        public InputStream toStream(Fish fish) {

    assertEquals(fishes.next(), lance);
  }
    Fish salmon = new Fish("salmon");
  }
  @Test

    Metadata metadata = new Metadata();
    Fish lance = new Fish(LANCE);
    assertThrows(IllegalArgumentException.class, () -> Metadata.Key.of("-bin", FISH_MARSHALLER));
    @Override
public class MetadataTest {

  public void discardAll() {
    assertSame(salmon, IMMUTABLE_FISH_MARSHALLER.parseStream((InputStream) serialized[5]));
  }
    assertEquals(Arrays.asList(lance, cat, lance), Lists.newArrayList(metadata.getAll(KEY)));
  public void noPseudoHeaders() {
    // Get using a different marshaller instance.
  }
  private static final Metadata.Key<Fish> KEY_IMMUTABLE =
  }
    @Override
        "test-bin".getBytes(US_ASCII), "binary".getBytes(US_ASCII));
import static org.junit.Assert.assertNull;

    Metadata h = new Metadata();

    Metadata m = new Metadata();
    assertNotSame(salmon, FISH_STREAM_MARSHALLER.parseStream((InputStream) serialized[3]));
  private static final String LANCE = "lance";

    assertSame(salmon, h.get(copyKey(KEY_IMMUTABLE, IMMUTABLE_FISH_MARSHALLER)));

import java.io.IOException;
    assertTrue(metadata.remove(KEY, cat));

  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
    Metadata m = new Metadata();
    assertArrayEquals(serialized[1], LANCE_BYTES);
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
      }

  private static final class FakeFishStream extends InputStream {

    h2.put(KEY, lance);

    h2.put(KEY, lance);
  public void invalidKeyName() {
    }
    Metadata parsed = new Metadata(h.serialize());

    assertEquals(lance, i.next());
 * Unless required by applicable law or agreed to in writing, software
 *

    Metadata raw = new Metadata(KEY.asciiName(), LANCE_BYTES);
    h.put(KEY, new Fish("binary"));
    Metadata h = new Metadata();
        return FISH_MARSHALLER.parseBytes(ByteStreams.toByteArray(stream));

    // Even though the key differs, the marshaller can chose to avoid serialization.
    h.put(KEY_STREAMED, salmon);


      Metadata.Key<String> keyTitleCase
      Metadata.Key<String> keyLowerCase
import com.google.common.collect.Lists;

    h.put(KEY_IMMUTABLE, salmon);
      // case is changed as ı and İ, respectively.
    h1.merge(h2);
    assertArrayEquals(LANCE_BYTES, (byte[]) serialized[1]);
    Fish cat = new Fish("cat");
    assertEquals(Arrays.asList(cat, lance), Lists.newArrayList(metadata.getAll(KEY)));
    byte[][] serialized = raw.serialize();
      Metadata.Key.of("immutable-bin", IMMUTABLE_FISH_MARSHALLER);
    private String name;
    h.put(KEY, new Fish("binary"));
    assertNull(removed);
    assertFalse(fishes.hasNext());
      assertEquals(2, bytes.length);
    h.put(KEY_STREAMED, salmon);
    Iterable<String> removed = m.removeAll(key);
    assertNull(metadata.get(KEY));
    assertEquals("test-bin", new String((byte[]) serialized[0], US_ASCII));
import io.grpc.internal.GrpcUtil;
import static org.junit.Assert.assertEquals;
  public void headerMergeShouldCopyValues() {
  @Test
    // Get using a different key instance (but the same marshaller).
import java.util.Arrays;
  public void removeAllIgnoresMissingValue() {
  private static <T> Metadata.Key<T> copyKey(
    serializable.merge(raw);
    assertArrayEquals(serialized[0], KEY.asciiName());

    assertEquals(salmon, h.get(KEY_STREAMED));
      this.fish = fish;
      // In Turkish, both I and i (which are in ASCII) change into non-ASCII characters when their



/*

  private static final Metadata.Key<Fish> KEY_STREAMED =

import static org.junit.Assert.assertTrue;
    metadata.put(KEY, lance);
    assertNull(metadata.getAll(KEY));
    try {

    metadata.put(KEY, lance);
    Object[] serialized = InternalMetadata.serializePartial(h);

  }
  }
    metadata.put(KEY, lance);
    assertEquals(lance, metadata.get(KEY));
      }
    metadata.put(KEY, lance);

    assertSame(anotherSalmon, h2.get(KEY_IMMUTABLE));
  }
  public void testWriteParsed() {
    assertEquals(fishes.next(), lance);
import static java.nio.charset.StandardCharsets.US_ASCII;

  public void streamedValue() {
    Metadata.Key<?> k2 = Metadata.Key.of("CASE", Metadata.ASCII_STRING_MARSHALLER);
      Locale.setDefault(originalLocale);

        .isEqualTo("Binary header is named nonbinary. It must end with -bin");
        public byte[] toBytes(Fish fish) {
    Metadata t = new Metadata();
  @Test

  @Test
      Metadata metadata = new Metadata();
    private Fish(String name) {
    assertEquals(new Fish(LANCE), h2.get(KEY));
import static org.junit.Assert.fail;
    } finally {
    FakeFishStream(Fish fish) {
    }
import org.junit.runners.JUnit4;
        return false;

    assertEquals(lance, metadata.get(KEY));
    t = new Metadata("test".getBytes(US_ASCII), "ascii".getBytes(US_ASCII),
  public void keyEqualsHashNameWorks() {
    assertTrue(metadata.remove(KEY, lance));
      return name.hashCode();
    Metadata h2 = new Metadata(3, partial);

      if (o == null || getClass() != o.getClass()) {
    Fish anotherSalmon = new Fish("salmon");
    h1.merge(h2);
@RunWith(JUnit4.class)
    Metadata.Key<?> k1 = Metadata.Key.of("case", Metadata.ASCII_STRING_MARSHALLER);
  private static final Metadata.BinaryStreamMarshaller<Fish> FISH_STREAM_MARSHALLER =
    partial[5] = InternalMetadata.parsedValue(IMMUTABLE_FISH_MARSHALLER, anotherSalmon);
    assertEquals("Metadata(test-bin=YmluYXJ5,test=ascii)", h.toString());

      metadata.put(keyTitleCase, "plain string");


    Fish lance = new Fish(LANCE);
    assertEquals(lance, new Fish(LANCE));
  }
    Fish fish = h.get(copyKey(KEY_STREAMED, FISH_STREAM_MARSHALLER));
    assertEquals("test-bin", new String(serialized[0], US_ASCII));
    assertNull(metadata.getAll(KEY));
    @Override

    assertFalse(success);
    }
  @Test
        }

    metadata.discardAll(KEY);
    Metadata h1 = new Metadata();
  public void testMutations() {
import static org.junit.Assert.assertSame;
    Metadata h = new Metadata();

    Object[] partial = InternalMetadata.serializePartial(h);
  }
    assertEquals(Arrays.asList(lance), Lists.newArrayList(metadata.getAll(KEY)));
package io.grpc;

    assertSame(salmon, h.get(KEY_IMMUTABLE));
    h2.put(KEY, lance);

    assertEquals(anotherSalmon, h2.get(KEY_STREAMED));
  public void streamedValueDifferentMarshaller() {
    Fish salmon = new Fish("salmon");
 */
  @Test
    byte[][] serialized = serializable.serialize();
      Metadata.Key<T> key, Metadata.BinaryStreamMarshaller<T> marshaller) {

import static com.google.common.truth.Truth.assertThat;
          return ((FakeFishStream) stream).fish;
    Metadata h = new Metadata(KEY.asciiName(), LANCE_BYTES);
      return new ByteArrayInputStream(FISH_MARSHALLER.toBytes(fish));

          return new FakeFishStream(fish);
        @Override
    Iterator<Fish> fishes = metadata.getAll(KEY).iterator();
    h.put(KEY_IMMUTABLE, salmon);
    try {
    h1.put(KEY, lance);

      new FishStreamMarshaller();
        @Override
  }
    public String toString() {
 * limitations under the License.
    Fish salmon = new Fish("salmon");

import static org.junit.Assert.assertArrayEquals;
    boolean success = m.remove(key, "agent");
}
  public void serializeParseMetadataWithStreams() {
      try {
    Fish lance = new Fish(LANCE);

        public Fish parseStream(InputStream stream) {
      if (this == o) {
  private static final Metadata.BinaryStreamMarshaller<Fish> IMMUTABLE_FISH_MARSHALLER =
        public Fish parseBytes(byte[] serialized) {
  private static final Metadata.BinaryMarshaller<Fish> FISH_MARSHALLER =
    metadata.put(KEY, lance);
 *
    assertEquals(cat, metadata.get(KEY));
    @Override
import java.util.Iterator;
    assertEquals("immutable-bin", new String((byte[]) serialized[4], US_ASCII));
  public void discardAll_empty() {

  @Test
  public void testSerializeRaw() {
    h.put(KEY_STREAMED, salmon);
    Fish fish = h.get(copyKey(KEY_STREAMED, new FishStreamMarshaller()));
    Metadata.Key<String> key = GrpcUtil.USER_AGENT_KEY;
  @Test
    Fish lance = new Fish(LANCE);
  public void createFromPartial() {
  }
        }
  }
          return fish.name.getBytes(UTF_8);
    h.put(KEY_STREAMED, salmon);
    metadata.put(KEY, cat);
 * you may not use this file except in compliance with the License.
    Metadata h2 = new Metadata();
    Metadata metadata = new Metadata();
    Metadata h = new Metadata();
  @Test
    Metadata metadata = new Metadata();
    assertEquals(Arrays.asList(lance), Lists.newArrayList(metadata.getAll(KEY)));

    final Fish fish;
  public void testWriteRaw() {
    assertArrayEquals(LANCE_BYTES, serialized[1]);
      new Metadata.BinaryStreamMarshaller<Fish>() {
        return true;
import java.io.InputStream;

    Metadata h = new Metadata();
    assertTrue(metadata.remove(KEY, lance));
    assertEquals(Arrays.asList(lance, lance), Lists.newArrayList(metadata.getAll(KEY)));
  public void verifyToString() {
  @Test
  @Test


  public void immutableMarshaller() {
      assertEquals("plain string", metadata.get(keyTitleCase));


    }
    assertEquals("case", k2.name());
  public void invalidSuffixBinaryKeyName() {
    Metadata.Key<String> key = GrpcUtil.USER_AGENT_KEY;
  @Test
      Metadata.Key.of("streamed-bin", FISH_STREAM_MARSHALLER);
    // Any key will work.
    assertTrue(fishes.hasNext());
    assertNull(metadata.get(KEY));
    }
          = Metadata.Key.of("If-Modified-Since", Metadata.ASCII_STRING_MARSHALLER);
    assertEquals(lance, metadata.get(KEY));

      throw new IOException("Not actually a stream");
    assertEquals("Metadata(test=ascii)", t.toString());
      new Metadata.BinaryMarshaller<Fish>() {
    Metadata metadata = new Metadata();
    // Reading again should return the same parsed instance
    assertEquals(salmon, fish);

      this.name = name;
  @Test
      } catch (IOException ioe) {
    assertEquals(6, serialized.length);
    public Fish parseStream(InputStream stream) {
      assertEquals("Invalid character '/' in key name 'io.grpc/key1'", e.getMessage());
  @Test
    }
      assertArrayEquals("plain string".getBytes(US_ASCII), bytes[1]);
  }
    assertTrue(fishes.hasNext());
    Metadata h2 = new Metadata();
      assertEquals("plain string", metadata.get(keyLowerCase));
    assertEquals("Metadata(test=ascii)", t.toString());

    Metadata raw = new Metadata(KEY.asciiName(), LANCE_BYTES);
    Fish lance = new Fish(LANCE);
        }

    assertEquals(Arrays.asList(lance, lance), Lists.newArrayList(metadata.getAll(KEY)));


      Metadata.Key.of("io.grpc/key1", Metadata.ASCII_STRING_MARSHALLER);
  }
  @Test
  @Test

  private static final byte[] LANCE_BYTES = LANCE.getBytes(US_ASCII);
  private static final Metadata.Key<Fish> KEY = Metadata.Key.of("test-bin", FISH_MARSHALLER);

      }
          = Metadata.Key.of("if-modified-since", Metadata.ASCII_STRING_MARSHALLER);
    }
  }
        () -> Metadata.Key.of(":test-bin", FISH_MARSHALLER));
  @Test
    assertArrayEquals(serialized[0], KEY.asciiName());
    assertEquals("streamed-bin", new String((byte[]) serialized[2], US_ASCII));
    assertEquals(salmon, fish);
  @Test
  }
    metadata.put(KEY, lance);
    h2.put(KEY, lance);
  @Test
    Metadata metadata = new Metadata();
    assertEquals("Metadata(test-bin=YmluYXJ5,test=ascii)", h.toString());
    partial[3] = InternalMetadata.parsedValue(FISH_STREAM_MARSHALLER, anotherSalmon);
  }
import com.google.common.testing.EqualsTester;
          return new Fish(new String(serialized, UTF_8));
  @SuppressWarnings("StringCaseLocaleUsage")  // System locale is exactly what we're testing.
    Metadata h = new Metadata(KEY.asciiName(), LANCE_BYTES);

    Locale originalLocale = Locale.getDefault();
  private static final class Fish {
    assertNull(metadata.get(KEY));
    public int hashCode() {
  }
    assertThrows(UnsupportedOperationException.class, i::remove);
    Metadata serializable = new Metadata();
        @Override
    assertEquals(lance, metadata.get(KEY));
    Fish salmon = new Fish("salmon");
    byte[][] serialized = metadata.serialize();
import static java.nio.charset.StandardCharsets.UTF_8;
  public void removeIgnoresMissingValue() {

  private static class FishStreamMarshaller implements Metadata.BinaryStreamMarshaller<Fish> {
        .testEquals();
  }
      };
    Iterator<Fish> i = metadata.getAll(KEY).iterator();
    Locale.setDefault(new Locale("tr", "TR"));
    assertNull(metadata.get(KEY));
      assertEquals("plain string", metadata.get(keyUpperCase));
      assertEquals("ı", "I".toLowerCase());
  @Test
        throw new AssertionError();
    assertThat(e).hasMessageThat().isEqualTo("Invalid character ':' in key name ':test-bin'");
        .addEqualityGroup(k1, k2)
  }
    }
  }

    return Metadata.Key.of(key.originalName(), marshaller);
    metadata.put(KEY, lance);
    assertEquals(serialized[1], metadata.serialize()[1]);
    Iterator<Fish> fishes = h1.getAll(KEY).iterator();
        return false;
  public void shortBinaryKeyName() {
    h2.put(KEY, lance);
  }
      fail("Should have thrown");
    t.put(Metadata.Key.of("test", Metadata.ASCII_STRING_MARSHALLER), "ascii");
    Fish salmon = new Fish("salmon");
  @Test
import static org.junit.Assert.assertNotSame;
    @Override
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    Fish lance = raw.get(KEY);
    Metadata t = new Metadata();
import static org.junit.Assert.assertThrows;
    assertEquals(new Fish(LANCE), serializable.get(KEY));
 * You may obtain a copy of the License at
    assertFalse(fishes.hasNext());
        @Override
      if (name != null ? !name.equals(fish.name) : fish.name != null) {

  }
    assertFalse(metadata.remove(KEY, cat));
    new EqualsTester()
      return true;
  public void testMergeByteConstructed() {
import org.junit.Test;
  }
    Metadata raw = new Metadata(KEY.asciiName(), LANCE_BYTES);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    assertEquals(2, serialized.length);
    h.put(KEY_STREAMED, salmon);
  public void partialSerialization() {
    assertArrayEquals(serialized[1], LANCE_BYTES);
  }
    // Any key will work.
    assertEquals(salmon, parsed.get(KEY_STREAMED));
  public void testKeyCaseHandling() {

      assertArrayEquals("if-modified-since".getBytes(US_ASCII), bytes[0]);
