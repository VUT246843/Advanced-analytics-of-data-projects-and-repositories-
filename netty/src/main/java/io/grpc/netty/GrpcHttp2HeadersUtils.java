        throw new AssertionError(); // Make flow control obvious to javac
        return scheme;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public CharSequence path() {
    }
    public CharSequence get(CharSequence csName) {
    @Override
      if (scheme != null) {
        return authority;
import io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder;
 * A headers utils providing custom gRPC implementations of {@link DefaultHttp2HeadersDecoder}.
    /**
import java.util.Collections;
    @Override
          str1.arrayOffset(), str1.length());
        appendNameAndValue(builder, PATH_HEADER, path, prependSeparator);
      if (te != null) {
      namesAndValues = new byte[numHeadersGuess * 2][];
    }
          returnValues.add(values[i / 2]);
      return get(Http2Headers.PseudoHeaderName.STATUS.value());
        authority = value;
      return path;
    private AsciiString scheme;
        CharSequence value, boolean prependSeparator) {
    }
        AsciiString value = values[i / 2];
    }
    }
        te = null;
      return PlatformDependent.equals(bytes0, offset0, bytes1, offset1, length0);
    }
      }
import static io.netty.handler.codec.http2.Http2Exception.connectionError;
      }
    }
     */
    @Override
      }
      }
   * and retrievial a O(n). Header name equality is not determined by the equals implementation of
      return equals(str0.array(), str0.arrayOffset(), str0.length(), str1.array(),
    protected int numHeaders() {
      List<CharSequence> returnValues = new ArrayList<>(4);
    }

    }
      if (i >= namesAndValuesIdx) {
      if (equals(TE_HEADER, name)) {
      if (authority != null) {
   * <p>Header names and values are stored in simple arrays, which makes insert run in O(1)
 * copy of the License at:

        size++;
      if (path != null) {
      }
    @Override
    private int namesAndValuesIdx;
      }
      } else if (equals(METHOD_HEADER, name)) {
        return null;
      if (isPseudoHeader(name)) {
import static io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR;
      builder.append(']');
    @Override
      AsciiString name = requireAsciiString(csName);
        addHeader(value, nameBytes, valueBytes);
    }
      return null;
        namesAndValues[dest] = namesAndValues[i];
    @Override
    }
      if (equals(PATH_HEADER, name)) {
  }
     * Returns the header names and values as bytes. An even numbered index contains the
        method = value;
      }
    @Override
import java.util.ArrayList;
    protected static boolean equals(AsciiString str0, AsciiString str1) {
      boolean prependSeparator = false;
    private void expandHeadersAndValues() {

    /**

      for (int i = 0; i < namesAndValuesIdx; i += 2) {

     */
        prependSeparator = true;
      if (method != null) {
    public List<CharSequence> getAll(CharSequence csName) {
      return returnValues;
      }
          return Collections.emptyList();
        return te;
  /**
      values = newValues;
      }
        appendNameAndValue(builder, entry.getKey(), entry.getValue(), prependSeparator);
      }
      if (te != null) {
      return builder.toString();
          return values[i / 2];
      AsciiString[] newValues = new AsciiString[newValuesLen];
    GrpcHttp2ResponseHeaders(int numHeadersGuess) {

      } else if (equals(AUTHORITY_HEADER, name)) {
   */

        te = value;
      } else {
    }

      }
 * Unless required by applicable law or agreed to in writing, software distributed under the License
    }
    }

 *
    }
      if (isPseudoHeader(name)) {
      return new GrpcHttp2RequestHeaders(numberOfHeadersGuess());
      return namesAndValuesToImmutableList().iterator();
  }
        }
    public CharSequence get(CharSequence csName) {
    private AsciiString[] values;
        if (equals(name, namesAndValues[i])) {


      AsciiString name = requireAsciiString(csName);
    }
/*
      return size;
        AsciiString curVal = value.subSequence(startPos, endPos, false);
 * http://www.apache.org/licenses/LICENSE-2.0
          return Collections.singletonList(value);
    GrpcHttp2InboundHeaders(int numHeadersGuess) {
    @Override


        startPos = indexOfComma + 1;
      byte[][] newNamesAndValues = new byte[newNamesAndValuesLen][];
    }
      if (authority != null) {
    protected static boolean isPseudoHeader(AsciiString str) {
        new AsciiString(Metadata.BINARY_HEADER_SUFFIX.getBytes(US_ASCII));
  }
    }
import com.google.common.io.BaseEncoding;
     *
      System.arraycopy(values, 0, newValues, 0, values.length);
   * other methods throw an {@link UnsupportedOperationException}.
      }

        builder.append(", ");
    }
 * you may not use this file except in compliance with the License.
      StringBuilder builder = new StringBuilder(getClass().getSimpleName()).append('[');

    }
        return wasPresent;
    @Override
      }

      return new GrpcHttp2ResponseHeaders(numberOfHeadersGuess());

        builder.append(", ");
   *
      System.arraycopy(namesAndValues, 0, newNamesAndValues, 0, namesAndValues.length);
import static io.netty.util.AsciiString.isUpperCase;

  /**
 */
   * <p>All {@link CharSequence} input parameters and return values are required to be of type
    }
      namesAndValuesIdx = dest;
    protected static AsciiString requireAsciiString(CharSequence cs) {
      AsciiString name = requireAsciiString(csName);
    protected Http2Headers add(AsciiString name, AsciiString value) {
      return scheme;
    protected AsciiString validateName(AsciiString str) {
    protected final String namesAndValuesToString() {

      }
    @Override

        appendNameAndValue(builder, TE_HEADER, te, prependSeparator);
    @Override
      return numHeaders();
      }
      }

 * the License.
        prependSeparator = true;
        prependSeparator = true;
    /**
      }
   */



    private static final AsciiString PATH_HEADER = AsciiString.of(":path");
        int indexOfComma = value.indexOf(',', startPos);
    }
     * This method is called in tests only.
      int size = 0;
      byte[] valueBytes;
        }

      AsciiString name = requireAsciiString(csName);
      super(numHeadersGuess);
      int offset = str.arrayOffset();
import io.netty.handler.codec.CharSequenceValueConverter;
package io.grpc.netty;

    @Override
    }
              connectionError(PROTOCOL_ERROR, "Duplicate %s header", name));
    }
    byte[][] namesAndValues() {
     */
        expandHeadersAndValues();
    @Override
  }
      return super.getAll(csName);
      int newNamesAndValuesLen = newValuesLen * 2;
        return Collections.singletonList((CharSequence) te);
      return (AsciiString) cs;
    public int size() {
   */
     * odd index number contains the corresponding header value.
  static final class GrpcHttp2ClientHeadersDecoder extends DefaultHttp2HeadersDecoder {
      return namesAndValues;
      if (equals(PATH_HEADER, name)) {
import static io.grpc.netty.Utils.TE_HEADER;
      AsciiString name = validateName(requireAsciiString(csName));
        appendNameAndValue(builder, SCHEME_HEADER, scheme, prependSeparator);
  abstract static class GrpcHttp2InboundHeaders extends AbstractHttp2Headers {

      builder.append(namesAndValuesToString()).append(']');
              "invalid header name '%s'", str));
      return str.isEntireArrayUsed() ? str.array() : str.toByteArray();
  /**
        values[dest / 2] = values[i / 2];
      return add(name, value);
     * <p>The array may contain several {@code null} values at the end. A {@code null} value an
        if (equals(name, namesAndValues[i])) {
      AsciiString value = requireAsciiString(csValue);
    public CharSequence scheme() {
        scheme = value;
    }
   *
      ArrayList<Map.Entry<CharSequence, CharSequence>> list = new ArrayList<>(values.length);
    @Override
      return authority;
      }

    @CanIgnoreReturnValue
      remove(name);
 * See the License for the specific language governing permissions and
   * {@link AsciiString}.
 *
 * Unless required by applicable law or agreed to in writing, software
      builder.append(name).append(": ").append(value);
      int length = str.length();
      int endPos = -1;
      for (int i = offset; i < offset + length; i++) {
    }
    }
   *
    private AsciiString path;
        prependSeparator = true;

 */
    }
    protected static boolean equals(AsciiString str0, byte[] str1) {
        }
/**
     * Returns the number of none-null headers in {@link #namesAndValues()}.
      } else if (equals(METHOD_HEADER, name)) {
      }


    @Override

    public Http2Headers set(CharSequence name, CharSequence value) {
          PlatformDependent.throwException(connectionError(PROTOCOL_ERROR,
      final byte[] data = str.array();
    protected static boolean equals(byte[] bytes0, int offset0, int length0, byte[] bytes1,
        return this;
    private static final AsciiString binaryHeaderSuffix =
      size += super.size();
  static final class GrpcHttp2RequestHeaders extends GrpcHttp2InboundHeaders {
          continue;
      }
    public CharSequence status() {
     * index means that all higher numbered indices also contain {@code null} values.
      if (method != null) {
        return path;
    GrpcHttp2ClientHeadersDecoder(long maxHeaderListSize) {
      return add(name, value);
      namesAndValues = newNamesAndValues;
   * <p>Unlike in {@link GrpcHttp2ResponseHeaders} the {@code :status} pseudo-header is not treated
        endPos = indexOfComma == AsciiString.INDEX_NOT_FOUND ? value.length() : indexOfComma;
 * The Netty Project licenses this file to you under the Apache License, version 2.0 (the

 * limitations under the License.
      return !str.isEmpty() && str.charAt(0) == ':';
    public List<CharSequence> getAll(CharSequence csName) {
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * Copyright 2016 The gRPC Authors
    protected GrpcHttp2InboundHeaders newHeaders() {
    }
        path = value;
      }
      return add(name, value);

 * or implied. See the License for the specific language governing permissions and limitations under
        // If binary headers, the value is base64 encoded.
        return false;
    private List<Map.Entry<CharSequence, CharSequence>> namesAndValuesToImmutableList() {
    }
   * A {@link Http2Headers} implementation optimized for inbound/received headers.
    public String toString() {
      byte[] nameBytes = bytes(name);
        size++;
      int i = 0;
        }
     *
        return method;
import io.grpc.Metadata;
      super(true, maxHeaderListSize);

        String name = new String(namesAndValues[i], US_ASCII);
      }

      return get(name) != null;
    }
        boolean wasPresent = te != null;
      }
      return true;
      return super.remove(name);
        setPseudoHeader(name, value);
        appendNameAndValue(builder, AUTHORITY_HEADER, authority, prependSeparator);
      int dest = i;
        return this;
      return builder.toString();
      } else {
      namesAndValues[namesAndValuesIdx] = valueBytes;
 */
      }
      for (; i < namesAndValuesIdx; i += 2) {
      return Collections.unmodifiableList(list);
      return this;
          return true;
      for (; i < namesAndValuesIdx; i += 2) {
import java.util.Iterator;
          setPseudoHeader(name, null);
    @Override

    private static final AsciiString AUTHORITY_HEADER = AsciiString.of(":authority");
        dest += 2;
    @Override
        if (equals(name, namesAndValues[i])) {
      for (int i = 0; i < namesAndValuesIdx; i += 2) {

      StringBuilder builder = new StringBuilder(getClass().getSimpleName()).append('[');
 *
      return set(name, AsciiString.of(CharSequenceValueConverter.INSTANCE.convertLong(value)));
import java.util.Map;
      AsciiString name = requireAsciiString(csName);
        if (equals(name, namesAndValues[i])) {
    private AsciiString te;
   * This class only implements the methods used by {@link NettyClientHandler} and tests. All
      }
    @Override
      StringBuilder builder = new StringBuilder();
    private AsciiString method;
        size++;
      }
      if (isPseudoHeader(name)) {
        }
      } else if (equals(AUTHORITY_HEADER, name)) {
      }
class GrpcHttp2HeadersUtils {
    private void addHeader(AsciiString value, byte[] nameBytes, byte[] valueBytes) {
      values = new AsciiString[numHeadersGuess];

      if (equals(TE_HEADER, name)) {
        list.add(new AbstractMap.SimpleImmutableEntry<CharSequence, CharSequence>(name, value));
      return method;
        if (isUpperCase(data[i])) {
      }
      return str;
      String namesAndValues = namesAndValuesToString();
        size++;
      namesAndValuesIdx++;
import static com.google.common.base.Preconditions.checkArgument;
        PlatformDependent.throwException(
          break;
  static final class GrpcHttp2ResponseHeaders extends GrpcHttp2InboundHeaders {
      values[namesAndValuesIdx / 2] = value;
      } else if (equals(SCHEME_HEADER, name)) {

    private static final AsciiString METHOD_HEADER = AsciiString.of(":method");
        }
      if (!(cs instanceof AsciiString)) {
    protected static byte[] bytes(AsciiString str) {
    }
      int newValuesLen = Math.max(2, values.length + values.length / 2);
/*
      if (prependSeparator) {
    public boolean contains(CharSequence name) {
      AsciiString value = requireAsciiString(csValue);
    private static final AsciiString SCHEME_HEADER = AsciiString.of(":scheme");
    public Http2Headers add(CharSequence csName, CharSequence csValue) {
    private byte[][] namesAndValues;
    }
 *     http://www.apache.org/licenses/LICENSE-2.0

      }
        if (value == null) {

 *
      }
        valueBytes = bytes(value);
import static java.nio.charset.StandardCharsets.US_ASCII;
      }
        return this;
    private AsciiString getPseudoHeader(AsciiString name) {
    public boolean remove(CharSequence csName) {
      AsciiString name = validateName(requireAsciiString(csName));
    protected CharSequence get(AsciiString name) {
    }
        appendNameAndValue(builder, METHOD_HEADER, method, prependSeparator);
      if (length0 != length1) {
      return get(name);
      namesAndValues[namesAndValuesIdx] = nameBytes;

        } else {
        valueBytes = BaseEncoding.base64().decode(curVal);
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
    @Override
      }
      boolean prependSeparator = false;
      AsciiString name = requireAsciiString(csName);
    }
        int offset1, int length1) {
 *

        size++;

    public Http2Headers add(CharSequence csName, CharSequence csValue) {
        namesAndValues[dest + 1] = namesAndValues[i + 1];
      for (int i = 0; i < namesAndValuesIdx; i += 2) {
    }
    public CharSequence method() {
    }
        throw new IllegalArgumentException("AsciiString expected. Was: " + cs.getClass().getName());
      if (builder.length() > 0 && namesAndValues.length() > 0) {
   * <p>This class only implements the methods used by {@link NettyServerHandler} and tests. All
        } else {

import java.util.List;
        if (getPseudoHeader(name) == null) {
    @Override
      if (scheme != null) {
   * special and is part of {@link #namesAndValues}.
}
import io.netty.handler.codec.http2.Http2Headers;

    public CharSequence authority() {
   * other methods throw an {@link UnsupportedOperationException}.
    }
        }
import io.netty.util.AsciiString;
   * array returned by {@link #namesAndValues()}.
        prependSeparator = true;
    }
      return namesAndValuesIdx / 2;


      }
          return false;
    GrpcHttp2RequestHeaders(int numHeadersGuess) {
      }
    protected GrpcHttp2InboundHeaders newHeaders() {
     * {@code byte[]} representation of a header name (in insertion order), and the subsequent
    @Override
import io.netty.util.internal.PlatformDependent;
          numHeadersGuess);

  }
    public Http2Headers setLong(CharSequence name, long value) {




      if (isPseudoHeader(name)) {
    GrpcHttp2ServerHeadersDecoder(long maxHeaderListSize) {
    }
      super(numHeadersGuess);
import java.util.AbstractMap;
      return get(name);
    }
      if (path != null) {
   * is, HTTP/2 request pseudo headers are stored in dedicated fields and are NOT part of the
     * <p>The values of binary headers (with a -bin suffix), are already base64 decoded.
    }
            connectionError(PROTOCOL_ERROR, "Illegal pseudo-header '%s' in request.", name));
    public Iterator<Map.Entry<CharSequence, CharSequence>> iterator() {
      }
      builder.append(namesAndValues);
      checkArgument(numHeadersGuess > 0, "numHeadersGuess needs to be positive: %s",
 * distributed under the License is distributed on an "AS IS" BASIS,
        AsciiString previous = getPseudoHeader(name);

    public boolean remove(CharSequence csName) {
   * A {@link GrpcHttp2InboundHeaders} implementation, optimized for HTTP/2 request headers. That

        return false;
          PlatformDependent.throwException(
    }
    @Override
      if (namesAndValuesIdx == namesAndValues.length) {
    }
 * Copyright 2014 The Netty Project
      while (endPos < value.length()) {
    }
        addHeader(curVal, nameBytes, valueBytes);
        return getPseudoHeader(name);
  static final class GrpcHttp2ServerHeadersDecoder extends DefaultHttp2HeadersDecoder {
      if (equals(TE_HEADER, name)) {
      return builder.toString();
 * You may obtain a copy of the License at
import com.google.errorprone.annotations.CanIgnoreReturnValue;

 * "License"); you may not use this file except in compliance with the License. You may obtain a
    private void setPseudoHeader(AsciiString name, AsciiString value) {
        AsciiString value = getPseudoHeader(name);
    protected static void appendNameAndValue(StringBuilder builder, CharSequence name,
      super(true, maxHeaderListSize);
      if (equals(TE_HEADER, name)) {
    public String toString() {
        }


        if (previous != null) {

      if (!name.endsWith(binaryHeaderSuffix)) {
      namesAndValuesIdx++;
      return equals(str0.array(), str0.arrayOffset(), str0.length(), str1, 0, str1.length);

   *


      for (Map.Entry<CharSequence, CharSequence> entry : namesAndValuesToImmutableList()) {
   * {@link CharSequence} type, but by comparing two names byte to byte.
      } else if (equals(SCHEME_HEADER, name)) {


    private AsciiString authority;
    public int size() {
      int startPos = 0;
 *
    @Override
