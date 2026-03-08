        @Override
   * @param namesAndValues an array of interleaved names and values, with each name
  private byte[] name(int i) {
    if (key.serializesToStreams()) {
     * @param value to serialize
  }
      return key.parseBytes(toBytes());
    return sb.append(')').toString();
    private final Key<T> key;

    T parseBytes(byte[] serialized) {
 * <p>Keys are allowed to be associated with more than one value.
      }
     * @param value to serialize
    abstract T parseBytes(byte[] serialized);
    namesAndValues[i * 2 + 1] = value;
   * </ul>
      return new LazyValue<>(checkNotNull(getBinaryStreamMarshaller(key)), value);
   * <p>Only the following ASCII characters are allowed in the names of keys:
 * <p>This class is not thread safe, implementations should ensure that header reads and writes do
    name(size, key.asciiName());
  public interface BinaryStreamMarshaller<T> {
     * @param serialized value of metadata to parse
    }
    if (isEmpty()) {
   * Constructor called by the transport layer when it receives binary metadata. Metadata will
    namesAndValues[i * 2] = name;
          for (; idx < size; idx++) {
  }
   */
    }
     */
        if (pseudo && tChar == ':' && i == 0) {
     * @return a parsed instance of type T
  }
          return value;
   * <p>Both {@link BinaryMarshaller#toBytes} and {@link BinaryMarshaller#parseBytes} methods do not
      return ByteStreams.toByteArray(stream);
   *     described by {@link InternalMetadata#newMetadataWithParsedValues}.
          throw new NoSuchElementException();
    }
    }
      checkArgument(
    @Override
  private byte[] valueAsBytes(int i) {
          BINARY_HEADER_SUFFIX);
     *
    for (; readIdx < size; readIdx++) {
   * <p>Note this has to be the subset of valid characters in {@code field-content} from RFC 7230
    return size * 2;
   * <li>digits: {@code 0-9}
   *
  }
    return null;
  }
            new RuntimeException("exception to show backtrace"));
   * its marshaller, and the marshaller can be mutable though not recommended.
   */
  private static class LazyStreamBinaryKey<T> extends Key<T> {
     * @param serialized value of metadata to parse
  Metadata(int usedNames, byte[]... binaryValues) {
          !name.endsWith(BINARY_HEADER_SUFFIX),
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4691")
   */
     */
    byte[] toBytes(T value) {
      return;
   * @param value value
  private void expand(int newCapacity) {
  @Nullable
     * class comment of {@link io.grpc.Metadata.AsciiMarshaller}. Otherwise the output may be
        @Override
   */
        synchronized (this) {
    }
   * mutate the passed in array.

      } else {
    StringBuilder sb = new StringBuilder("Metadata(");
  int headerCount() {
    @Override
  }
      BitSet valid = new BitSet(0x7f);
    }

import com.google.common.base.Preconditions;
  private int len() {
    /**
      expand(Math.max(len() * 2, 8));
      return nameBytes;
   * Merge values from the given set of keys into this set of metadata. If a key is present in keys,
     */
    /**
    abstract byte[] toBytes(T value);
    }
    private LazyStreamBinaryKey(String name, BinaryStreamMarshaller<T> marshaller) {
   * <p>This method is intended for transport use only.
      super(name, false /* not pseudo */, marshaller);
    }
   *

   * Section 3.2.6 and RFC5234 Section B.1
      }
        name(size, other.name(i));
  /**
    }
    byte[][] serialized = new byte[len()][];
    private AsciiKey(String name, boolean pseudo, AsciiMarshaller<T> marshaller) {
      value(writeIdx, value(readIdx));
  /**

  private Object valueAsBytesOrStream(int i) {
    }
   * <li>uppercase letters: {@code A-Z} (normalized to lower)
   * <p>The returned individual byte arrays <em>must not</em> be modified. However, the top level
   * return a copy of the byte array. Do _not_ modify the byte arrays of either the arguments or
    }
   * <p>Its value is {@code "-bin"}. An ASCII header's name must not end with this.

import java.io.ByteArrayInputStream;
  /**

    @Override
  private static class AsciiKey<T> extends Key<T> {
   * <ul>
        }
      }


          name,
  /** Marshaller for metadata values that are serialized into raw binary. */
      this.name = validateName(this.originalName.toLowerCase(Locale.ROOT), pseudo);
        return true;

   * <p>This should be used when raw bytes are favored over un-serialized version of object. Can be
          "ASCII header is named %s.  Only binary headers may end with %s",
      if (i != 0) {
    return (byte[]) namesAndValues[i * 2];

    private final TrustedAsciiMarshaller<T> marshaller;
  // The scaled version of size.
   *
      for (char c = 'a'; c <= 'z'; c++) {
          marshaller.toAsciiString(value), "null marshaller.toAsciiString()");
  /**
import java.nio.ByteBuffer;

 * not occur in multiple threads concurrently.
  }
      new AsciiMarshaller<String>() {
  private void name(int i, byte[] name) {
      Key<?> key = (Key<?>) o;
     * Parse a serialized metadata value from an ASCII string.

     * @return serialized version of value
          }
      return marshaller.parseStream(new ByteArrayInputStream(serialized));
   *
        valid.set(c);
      this.marshaller = marshaller;
      if (marshallerClass.isInstance(marshaller)) {
      if (o == null || getClass() != o.getClass()) {
      return null;
   * discarded by the transport, or the call may fail.
import java.util.logging.Level;
    Arrays.fill(namesAndValues, writeIdx * 2, len(), null);
    int newSize = writeIdx;
   * Section 3.2.
     * @param marshallerClass The type we expect the marshaller to be.
     * <p>The returned byte arrays <em>must not</em> be modified.
          return false;
    }
    public final boolean equals(Object o) {
  }
  /**
    }
     */
    T parseBytes(byte[] serialized) {
import static com.google.common.base.Preconditions.checkArgument;
  }
    InputStream toStream() {
  @Nullable
  private void maybeExpand() {
        ret = ret != null ? ret : new ArrayList<T>();
      if (bytesEqual(key.asciiName(), name(i))) {
              return hasNext;
     * Serialize a metadata value to a ASCII string that contains only the characters listed in the


    }
   * <p>Names are byte arrays as described according to the {@link #serialize}
  private int cap() {


          }
    }
    }
   * @param other The source of the new key values.
  public String toString() {
    if (!isEmpty()) {
   * @see <a href="https://tools.ietf.org/html/rfc7230#section-3.2.6">RFC7230</a>
     * @param value to serialize
   * @param usedNames the number of names
 * Provides access to read and write metadata values to be exchanged during a call.
   * Serializes all metadata entries, leaving some values as {@link InputStream}s.
import java.util.ArrayList;
   */
    <T2> T2 toObject(Key<T2> key) {
    size = newSize;
        continue;

    public final String name() {
   * @see <a href="https://tools.ietf.org/html/rfc5234#appendix-B.1">RFC5234</a>
    Preconditions.checkNotNull(key, "key");
    }
    @Override
  private void value(int i, byte[] value) {
      for (int i = 0; i < size; i++) {
   *
        return false;
   * Remove all values for the given key without returning them. This is a minor performance
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <p>This is a purely additive operation, because a single key can be associated with multiple
        : "Odd number of key-value pairs " + namesAndValues.length;
    LazyValue(BinaryStreamMarshaller<T> marshaller, T value) {
import com.google.common.io.BaseEncoding;
    int readIdx = 0;
          "Binary header is named %s. It must end with %s",
   * </ul>

      int writeIdx = i * 2;
      if (bytesEqual(key.asciiName(), name(readIdx))) {
      size -= 1;
package io.grpc;
    }
import com.google.common.annotations.VisibleForTesting;
     *
   * comment of {@link AsciiMarshaller}. Otherwise the output may be considered invalid and
    private final byte[] nameBytes;
  static final BaseEncoding BASE64_ENCODING_OMIT_PADDING = BaseEncoding.base64().omitPadding();
      checkNotNull(n, "name");
      int readIdx = (i + 1) * 2;
import java.util.logging.Logger;
    }
   *
    byte[] toBytes(T value) {

    private int startIdx;
    @Nullable
  /**
      asciiKeys.put(ByteBuffer.wrap(key.asciiName()), key);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6575")
     * @return a parsed instance of type T
  public abstract static class Key<T> {
   * double encoding/decoding.
      for (int i = 0; i < n.length(); i++) {
      serialized[i * 2 + 1] = valueAsBytesOrStream(i);
     * <p>This method is intended for transport use only.
  }
  public interface AsciiMarshaller<T> {
    }
    } else {
        }
    private IterableAt(Key<T> key, int startIdx) {
     */
    public Iterator<T> iterator() {
}
    for (int i = 0; i < other.size; i++) {
   * conforming field names, they will still be sent. In this way, unknown metadata fields are
    if (value instanceof byte[]) {
    return false;
            + "connection-specific headers which are not to be forwarded. There is probably an "
    /**
     * Creates a key for an ASCII header.
     */
      }
        return true;
    } else {
      serialized[i * 2] = name(i);
      }
     * Returns whether this key will be serialized to bytes lazily.
   * Key for metadata entries. Allows for parsing and serialization of metadata.
    @SuppressWarnings("unchecked")
          if (serialized == null) {
        serialized[i * 2] = name(i);
   * Adds the {@code key, value} pair. If {@code key} already has values, {@code value} is added to
import java.util.Iterator;
   * method. Values are either byte arrays or {@link InputStream}s.
   *
      }
    private final BinaryStreamMarshaller<T> marshaller;
   * <li>lowercase letters: {@code a-z}
    assert (namesAndValues.length & 1) == 0
   *
        }
      value(writeIdx, value(readIdx));
    for (Key<?> key : keys) {
  public <T> boolean remove(Key<T> key, T value) {
    /**
    return Collections.unmodifiableSet(ks);
    public static <T> Key<T> of(String name, BinaryStreamMarshaller<T> marshaller) {
   */
  }
    }

   *
    return namesAndValues[i * 2 + 1];
    @VisibleForTesting
    // Multiply by two since namesAndValues is interleaved.
    try {
    }
        if (marshaller != null) {
     * @param name Must contain only the valid key characters as defined in the class comment. Must
    /**
  /**
import java.util.Locale;
  private static class BinaryKey<T> extends Key<T> {
      sb.append(headerName).append('=');

 * Unless required by applicable law or agreed to in writing, software
  private static final class TrustedAsciiKey<T> extends Key<T> {
        public boolean hasNext() {
    }
    }
    }
   *
   * mutate the passed in array.
    }
   */
      this.marshaller = marshaller;
     * @return a parsed instance of type T
  // The unscaled number of headers present.
      name(writeIdx, name(readIdx));
        return valueAsT(i, key);


   * fields.
    /** Keys have a name and a stream marshaller used for serialization. */
    private volatile byte[] serialized;
    public final int hashCode() {
      return streamToBytes(checkNotNull(marshaller.toStream(value), "null marshaller.toStream()"));

    }
        @Override
   */
    // immutable in case we decide to change the implementation later.
      return marshaller.parseAsciiString(serialized);
import static com.google.common.base.Preconditions.checkNotNull;
     *
     */
 *
   */
   *
     */
  @Nullable
    } else {
    } catch (IOException ioe) {
      System.arraycopy(namesAndValues, 0, serialized, 0, len());
  }
          "Binary header is named %s. It must end with %s",
   */
    if (isEmpty()) {
     * @return serialized version of value
    for (int i = 0; i < size; i++) {
  /**
        BinaryStreamMarshaller<T2> marshaller = getBinaryStreamMarshaller(key);
    /**
 * Copyright 2014 The gRPC Authors
    /**


    this(usedNames, (Object[]) binaryValues);
     * @param name Must contain only the valid key characters as defined in the class comment. Must
    private Key(String name, boolean pseudo, Object marshaller) {
  interface TrustedAsciiMarshaller<T> {
    }
    @SuppressWarnings("EqualsGetClass")
    // TODO (louiscryan): Migrate to ByteString
    int readIdx = 0;
      }
import java.util.Collections;
     *
        sb.append(',');

    byte[] toAsciiString(T value);
  /** A binary key for values which should be serialized lazily to {@link InputStream}s. */
     *     end with {@link #BINARY_HEADER_SUFFIX}.
      writeIdx++;
      return marshaller.parseAsciiString(new String(serialized, US_ASCII));
  }
     * Gets this keys (implementation-specific) marshaller, or null if the
    /**
    }
    public static <T> Key<T> of(String name, AsciiMarshaller<T> marshaller) {
  public <T> void put(Key<T> key, T value) {
      checkArgument(name.length() > BINARY_HEADER_SUFFIX.length(), "empty key name");


        continue;
   *
  }
     * @param stream of metadata to parse
  }
   * <ul>
    Preconditions.checkNotNull(other, "other");
      if (!value.equals(stored)) {
/**
   * <p>Note that a key is immutable but it may not be deeply immutable, because the key depends on
    String toAsciiString(T value);
      };
    size = usedNames;
      return ((LazyValue<?>) value).toObject(key);
   * @param key key for value
    }
import com.google.common.io.ByteStreams;
        return marshallerClass.cast(marshaller);
     */
  }
    } else {
     * considered invalid and discarded by the transport, or the call may fail.
    return namesAndValues != null ? namesAndValues.length : 0;
     *

  }
    private BinaryKey(String name, BinaryMarshaller<T> marshaller) {
     * Creates a key for a binary header, serializing to input streams.
  }
      this.value = value;
  }


  /** Marshaller for metadata values that are serialized to an InputStream. */
   * Returns set of all keys in store.
   *
     * Creates a key for a binary header.
    if (other.isEmpty()) {
    /** Valid characters for field names as defined in RFC7230 and RFC5234. */
  /** checks when {@link #namesAndValues} is null or has no elements. */
      value(size, key.toBytes(value));
  public interface BinaryMarshaller<T> {
    }
   * Removes the first occurrence of {@code value} for {@code key}.
    private final String name;
   * @see <a href="https://github.com/grpc/grpc/blob/master/doc/PROTOCOL-HTTP2.md">Wire Spec</a>
        continue;
    if (isEmpty() || remaining < other.len()) {

   * <li>special characters: {@code -_.}
  /**
   */



    private static BitSet generateValidTChars() {
  }

     *
    size++;
        serialized[i * 2 + 1] = valueAsBytes(i);
    /**
   * @throws NullPointerException if key or value is null

   * helpful in situations where more processing to bytes is needed on application side, avoids
 * you may not use this file except in compliance with the License.
    /**
    /**
  }
    }
      return n;
   * @return the parsed metadata entry or null if there are none.

  }
    /**
      if (this == o) {

  }
   * <p>This method is intended for transport use only.
  }
  byte[][] serialize() {

    /**
    Object value = value(i);
   * accurate if Metadata is mutated.
   *

      if (!bytesEqual(key.asciiName(), name(i))) {
    /** Keys have a name and a binary marshaller used for serialization. */
  private boolean isEmpty() {
     */
      return key.parseBytes((byte[]) value);
      int readLen = len() - readIdx;
      expand(cap());
            + "should remove all headers it references as well. See RFC 7230 section 6.1",
    /**
    size = newSize;
        maybeExpand();
  /**
        }
   * values.
   * <p>This should be used with ASCII strings that only contain the characters listed in the class
            "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for "
  private final class IterableAt<T> implements Iterable<T> {
import java.util.Arrays;
   * @throws NullPointerException if {@code key} or {@code value} is null

 */


          if (hasNext) {
   * Simple metadata marshaller that encodes bytes as is.
   * result[i*2+1] are values.

  /**
      this.key = key;
     */
          }
   * <li>Space: {@code 0x20}, but must not be at the beginning or at the end of the value. Leading
        return new IterableAt<>(key, i);
              hasNext = true;
     */
          name.endsWith(BINARY_HEADER_SUFFIX),
    int writeIdx = 0;
          !name.endsWith(BINARY_HEADER_SUFFIX),
     */
      for (char c = '0'; c <= '9'; c++) {
   *     or trailing whitespace may not be preserved.
        private boolean hasNext = true;
    /**
  }
    for (; readIdx < size; readIdx++) {
   *

    Set<String> ks = Sets.newHashSetWithExpectedSize(size);
 * Licensed under the Apache License, Version 2.0 (the "License");

    for (int i = 0; i < size; i++) {
    Map<ByteBuffer, Key<?>> asciiKeys = Maps.newHashMapWithExpectedSize(keys.size());
  private void value(int i, Object value) {
      if (bytesEqual(key.asciiName(), name(i))) {
      }
  Object[] serializePartial() {
    T parseBytes(byte[] serialized);

     *
  }
    }
   * <p>This is done by linear search, so if it is followed by {@link #get} or {@link #getAll},

    static <T> LazyValue<T> create(Key<T> key, T value) {
import javax.annotation.concurrent.Immutable;
   *
    T parseAsciiString(byte[] serialized);
     *
          return marshaller.parseStream(toStream());
  }
   * Returns true if a value is defined for the given key.
    byte[] asciiName() {
      String headerName = new String(name(i), US_ASCII);
    }
      return Preconditions.checkNotNull(
    }
import java.util.Map;
    @Nullable
     * class comment of {@link AsciiMarshaller}. Otherwise the output may be considered invalid and
     */
    @Override

      return originalName;
    /** A value set by the application. */
      return encoded.getBytes(US_ASCII);
    private final AsciiMarshaller<T> marshaller;
    byte[] toBytes(T value) {
      }
        }

    public String toString() {
    }
   *
    return ret;
      expand(len() + other.len());
      valid.set('_');
      System.arraycopy(namesAndValues, readIdx, namesAndValues, writeIdx, readLen);
     * @param value to serialize
        }
      // Reallocate an array of Object.
        public T next() {
    @Override
   * the value must contain only characters listed in the class comments of {@link AsciiMarshaller}
        char tChar = n.charAt(i);
  public Set<String> keys() {
  /**
    }
          return serialized;
      value(size, LazyValue.create(key, value));
      valid.set('-');
      Preconditions.checkArgument(


   *

    this.namesAndValues = namesAndValues;
 *
    /**
    }
      this.marshaller = Preconditions.checkNotNull(marshaller, "marshaller");
   *
      }
          }
  // Expands to exactly the desired capacity.


    Arrays.fill(namesAndValues, writeIdx * 2, len(), null);
    T parseBytes(byte[] serialized) {
 *
 * You may obtain a copy of the License at
   * then all of the associated values will be copied over.
  @SuppressWarnings("deprecation") // The String ctor is deprecated, but fast.

  }
      super(name, pseudo, marshaller);
   *     (at even indices) represented by a byte array, and values (at odd indices) as
  Metadata(byte[]... binaryValues) {
  Metadata(int usedNames, Object[] namesAndValues) {
    for (int i = 0; i < size; i++) {
   * <p>It produces serialized names and values interleaved. result[i*2] are names, while
      if (bytesEqual(key.asciiName(), name(i))) {
     * @return a parsed instance of type T
@NotThreadSafe
   * Returns all the metadata entries named 'name', in the order they were received, parsed as T, or
    Object[] newNamesAndValues = new Object[newCapacity];
    maybeExpand();
   * even if it does not conform to the above limitations. Additionally, if metadata contains non
    @Override
        valid.set(c);
   */
            if (bytesEqual(key.asciiName(), name(idx))) {
   * Constructor called by the transport layer when it receives binary metadata. Metadata will
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }

     * Returns the original name used to create this key.
   * Constructor called by the transport layer when it receives partially-parsed metadata.
    }
      return;
    byte[] toBytes() {
    }
    }
      return "Key{name='" + name + "'}";
    }
    InputStream toStream(T value);

   * <li>ASCII visible characters ({@code 0x21-0x7E}).
      return new LazyStreamBinaryKey<>(name, marshaller);
    int writeIdx = 0;

      return marshaller.parseBytes(serialized);
        }
   * parsed, serialized and preserved, but never interpreted. They are similar to protobuf unknown
          continue;
    Object value = value(i);
   * A specialized plain ASCII marshaller. Both input and output are assumed to be valid header
  private Object[] namesAndValues;

    private final Object marshaller;
     */
      throw new RuntimeException("failure reading serialized stream", ioe);
  /**
    boolean serializesToStreams() {
            VALID_T_CHARS.get(tChar), "Invalid character '%s' in key name '%s'", tChar, n);
    T parseAsciiString(String serialized);
          name,
   * @param usedNames the number of names
    private TrustedAsciiKey(String name, boolean pseudo, TrustedAsciiMarshaller<T> marshaller) {
          name,
    }
     *
   * Returns the last metadata entry added with the name 'name' parsed as T.
     *
    static <T> Key<T> of(String name, boolean pseudo, TrustedAsciiMarshaller<T> marshaller) {
    }
   * Metadata will mutate the passed in array.
   */
      return ((LazyValue<?>) value).toStream();

    public static <T> Key<T> of(String name, BinaryMarshaller<T> marshaller) {
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6575")
    return false;
import javax.annotation.concurrent.NotThreadSafe;
      ks.add(new String(name(i), 0 /* hibyte */));
  /** Remove all values for the given key. If there were no values, {@code null} is returned. */
   * @param keys The subset of matching key we want to copy, if they exist in the source.
      return ((LazyValue<?>) value).toBytes();

    if (value instanceof byte[]) {
  @Override


   * the end. Duplicate values for the same key are permitted.
  /** Internal holder for values which are serialized/de-serialized lazily. */
  static final class LazyValue<T> {
    return serialized;
          name,
      this.originalName = checkNotNull(name, "name");
      }
   * Simple metadata marshaller that encodes strings as is.
    static <T> Key<T> of(String name, boolean pseudo, AsciiMarshaller<T> marshaller) {
 * limitations under the License.
     * Serialize a metadata value to bytes.
      return of(name, false, marshaller);
  private <T> T valueAsT(int i, Key<T> key) {
import static java.nio.charset.StandardCharsets.US_ASCII;
   *
        public String toAsciiString(String value) {
  public Metadata() {}

     * @return a parsed instance of type T
      }
      this.marshaller = checkNotNull(marshaller, "marshaller is null");
  private int size;

    /**

import java.util.List;
      return new TrustedAsciiKey<>(name, pseudo, marshaller);
  /** Constructor called by the application layer when it wants to send metadata. */
    }
    List<T> ret = null;
  public void merge(Metadata other) {
  }
  /**
    }
    int newSize = writeIdx;
    private final T value;

     * @param name Must contain only the valid key characters as defined in the class comment. Must
    }
   * <p>Note this has to be the subset of valid HTTP/2 token characters as defined in RFC7230
      }
   * <p>Produces serialized names and values interleaved. result[i*2] are names, while
        continue;
  @Nullable
      checkArgument(!n.isEmpty(), "token must have at least 1 tchar");
        @Override


   * following characters:
  public <T> Iterable<T> removeAll(Key<T> key) {
    return size;
      if (n.equals("connection")) {
  public <T> T get(Key<T> key) {
   *
     * Parse a serialized metadata value from an ASCII string.
      return name;
      }
      super(name, false /* not pseudo */, marshaller);
        public String parseAsciiString(String serialized) {
    private final String originalName;

    byte[] toBytes(T value) {
    }
    private final BinaryMarshaller<T> marshaller;

    if (namesAndValues instanceof byte[][]) {
    namesAndValues[i * 2 + 1] = value;
  public static final BinaryMarshaller<byte[]> BINARY_BYTE_MARSHALLER =
     */
    }
   */
   * <p>Names are ASCII string bytes that contains only the characters listed in the class comment
            }
      // Only validates after normalization, so we exclude uppercase.
     */
      }

      return checkNotNull(marshaller.toStream(value), "null marshaller.toStream()");
    return Arrays.equals(left, right);

   * All binary headers should have this suffix in their names. Vice versa.
    return serialized;
    @Override
   * return values.

  public <T> void discardAll(Key<T> key) {
     * Serializes a metadata value to an {@link InputStream}.
      valid.set('.');
    this(binaryValues.length / 2, binaryValues);
      writeIdx++;
   * null if there are none. The iterator is not guaranteed to be "live." It may or may not be

        value(size, other.value(i));
        sb.append(headerValue);
     * Serialize a metadata value to bytes.
      if (key.serializesToStreams()) {
    return null;
  }
      return Preconditions.checkNotNull(marshaller.toBytes(value), "null marshaller.toBytes()");
    @Override
        @Override
   */
   * of {@link Key}. If the name ends with {@code "-bin"}, the value can be raw binary. Otherwise,
  /**
    return size == 0;
    for (int i = 0; i < size; i++) {
        private int idx = startIdx;
            return true;
     * @return the marshaller object for this key, or null.
      super(name, pseudo, marshaller);
     * Parse a serialized metadata value from bytes.
    for (int i = 0; i < size; i++) {
      return (BinaryStreamMarshaller<T>) key.getMarshaller(BinaryStreamMarshaller.class);
   * <h3>Valid characters in key names</h3>
      }

      if (asciiKeys.containsKey(wrappedNamed)) {
public final class Metadata {
import java.util.Set;
  public void merge(Metadata other, Set<Key<?>> keys) {
            + "HTTP/1 conversion bug. Simply removing the Connection header is not enough; you "
     *
  }
  }
  /**
    if (isEmpty()) {
   * Perform a simple merge of two sets of metadata.
    private final BinaryStreamMarshaller<T> marshaller;
            Level.WARNING,
     *


     *
     * Returns true if the two objects are both Keys, and their names match (case insensitive).
    T parseStream(InputStream stream);

   * <p>This is a strict subset of the HTTP field-name rules. Applications may not send or receive
        ret.add(valueAsT(readIdx, key));
     *
   *
      if (bytesEqual(key.asciiName(), name(readIdx))) {
  }
     *
     * Serialize a metadata value to a ASCII string that contains only the characters listed in the
 *
  /** Returns the total number of key-value headers in this metadata, including duplicates. */
  }
          BINARY_HEADER_SUFFIX);
    size += other.size;
   *
    }
    namesAndValues = newNamesAndValues;
    }
      return value;
   */
  private static final Logger logger = Logger.getLogger(Metadata.class.getName());
    if (namesAndValues instanceof byte[][]) {
   * array may be modified.
          "ASCII header is named %s.  Only binary headers may end with %s",
   *
  private boolean bytesEqual(byte[] left, byte[] right) {
/*
            serialized = streamToBytes(toStream());
          marshaller.toAsciiString(value), "null marshaller.toAsciiString()");
      return valid;
      if (serialized == null) {
      checkArgument(
   *
  @Immutable
            return valueAsT(idx++, key);
          return value;
          BINARY_HEADER_SUFFIX);
      return null;

            hasNext = false;
        }
      };

   * Serialize all the metadata entries.
     * Parse a serialized metadata value from bytes.
      this.nameBytes = this.name.getBytes(US_ASCII);
      return true;
    }

   * prefer calling them directly and checking the return value against {@code null}.
   */
  }
  private Object value(int i) {
        }

    Preconditions.checkNotNull(value, "value");
      this.marshaller = checkNotNull(marshaller, "marshaller is null");
      return new BinaryKey<>(name, marshaller);
      T stored = valueAsT(i, key);
        checkArgument(

        public void remove() {
    }
   *
        public byte[] parseBytes(byte[] serialized) {

  }
    T parseBytes(byte[] serialized) {
      name(writeIdx, name(readIdx));

      checkArgument(name.length() > BINARY_HEADER_SUFFIX.length(), "empty key name");
     * marshaller is not of the given type.
    Preconditions.checkNotNull(key, "key");

import com.google.common.collect.Maps;
    /** Keys have a name and an ASCII marshaller used for serialization. */
    int remaining = cap() - len();
    @Override
    for (int i = size - 1; i >= 0; i--) {
   *
          BINARY_HEADER_SUFFIX);
    Object value = value(i);
      return Collections.emptySet();
      Preconditions.checkArgument(
    /**
      this.marshaller = Preconditions.checkNotNull(marshaller, "marshaller");
  }
          name.endsWith(BINARY_HEADER_SUFFIX),
      }

        }
  /**
      String encoded = Preconditions.checkNotNull(
     */
      return name.hashCode();
    if (len() == 0 || len() == cap()) {
    private static String validateName(String n, boolean pseudo) {
  /**
      name(size, null);
   * ASCII.
        String headerValue = new String(valueAsBytes(i), US_ASCII);
    @Override
  }
    } else {
        logger.log(
    for (int i = 0; i < size; i++) {
     */
      }

  public static final AsciiMarshaller<String> ASCII_STRING_MARSHALLER =
     * @param serialized value of metadata to parse
    System.arraycopy(other.namesAndValues, 0, namesAndValues, len(), other.len());

      return name.equals(key.name);
   * optimization if you do not need the previous values.
      return new Iterator<T>() {
 * See the License for the specific language governing permissions and
          if (hasNext()) {
import java.util.NoSuchElementException;
      new BinaryMarshaller<byte[]>() {
      }
  public boolean containsKey(Key<?> key) {
      return (byte[]) value;
    public final String originalName() {
    boolean serializesToStreams() {
     * Parses a serialized metadata value from an {@link InputStream}.
   *
   */
import java.io.IOException;
     *     end with {@link #BINARY_HEADER_SUFFIX}.

     * Returns the normalized name for this key.
    }
   * @return {@code true} if {@code value} removed; {@code false} if {@code value} was not present
   */
     *
     * @return serialized version of value, or null if value cannot be transmitted.
      value(size, (byte[]) null);
    Preconditions.checkNotNull(value, "value");
        public byte[] toBytes(byte[] value) {
    Object[] serialized = new Object[len()];

    }
import java.util.BitSet;
    @Override
    }
      ByteBuffer wrappedNamed = ByteBuffer.wrap(other.name(i));
          throw new UnsupportedOperationException();
        sb.append(BASE64_ENCODING_OMIT_PADDING.encode(valueAsBytes(i)));
  }
     * @param serialized value of metadata to parse


    // Multiply by two since namesAndValues is interleaved.
  public <T> Iterable<T> getAll(final Key<T> key) {
     *     <b>not</b> end with {@link #BINARY_HEADER_SUFFIX}
    byte[] toBytes(T value);
  /**

  /**
     * @param value to serialize
  }
    /**
      return true;

    @Override
   */
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.Nullable;
   * result[i*2+1] are values.
    // Use ByteBuffer for equals and hashCode.

    }
      this.startIdx = startIdx;
      return new AsciiKey<>(name, pseudo, marshaller);



     * @return serialized version of value
import java.io.InputStream;

      return false;
  private static byte[] streamToBytes(InputStream stream) {
      };
        size++;
import com.google.common.collect.Sets;
    }
      System.arraycopy(namesAndValues, 0, newNamesAndValues, 0, len());
   *
     * discarded by the transport, or the call may fail.
   * @return unmodifiable Set of keys
 *
  @Immutable

   * metadata with invalid key names. However, the gRPC library may preserve any metadata received
      }
     * Get the name as bytes using ASCII-encoding.
    if (value instanceof byte[]) {
    }
    final <M> M getMarshaller(Class<M> marshallerClass) {
 */
     * @return serialized version of value, or null if value cannot be transmitted.
  }
  public static final String BINARY_HEADER_SUFFIX = "-bin";
   * Marshaller for metadata values that are serialized into ASCII strings. The strings contain only
    private static <T> BinaryStreamMarshaller<T> getBinaryStreamMarshaller(Key<T> key) {

      if (headerName.endsWith(BINARY_HEADER_SUFFIX)) {
    }

          return serialized;
    private static final BitSet VALID_T_CHARS = generateValidTChars();
    /** Keys have a name and an ASCII marshaller used for serialization. */
        @Override
  }
        @Override
    }
      return serialized;
  }
