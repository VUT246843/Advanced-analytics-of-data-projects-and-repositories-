
  }
   * seconds} value must be in the range [-315,576,000,000, +315,576,000,000]. The {@code nanos}
        String.format("value '%s' for key '%s' is not an integer", value, key));
  /**
   */
    // we did over/under flow, if the sign is negative we should return MAX otherwise MIN
      }
    Object value = obj.get(key);

  /**
    }

  public static Boolean getBoolean(Map<String, ?> obj, String key) {
   */
      throw new ParseException("Invalid duration string: " + value, 0);
 * Copyright 2019 The gRPC Authors
   * Gets a number from an object for the given key.  If the key is not present, this returns null.
    if ((a ^ b) < 0 | (a ^ naiveSum) >= 0) {
   * Gets a list from an object for the given key.  If the key is not present, this returns null.
    if (value instanceof Double) {

 * Licensed under the Apache License, Version 2.0 (the "License");
  private static long parseDuration(String value) throws ParseException {
      nanos += NANOS_PER_SECOND; // no overflow— nanos is negative (and we're adding)
        return false;
   * Gets a number from an object for the given key, casted to an long.  If the key is not
    assert key != null;
      }
 *
   */
      return naiveSum;
      negative = true;
  }
   * If the value is not a String, throws an exception.
    return checkStringList(list);
    if (seconds < DURATION_SECONDS_MIN || seconds > DURATION_SECONDS_MAX) {
  /**
   * is not present, this returns null.  If the value is not a List or an entry is not a string,
    String secondValue = value.substring(0, value.length() - 1);
        String.format("value %s for key '%s' is not a float", value, key));

            String.format("value '%s' for key '%s' is not a long integer", value, key));
      }
   * If the value is not a List, throws an exception.
   */
  public static Integer getNumberAsInteger(Map<String, ?> obj, String key) {
      } catch (NumberFormatException e) {
    }
      return null;
  private static int parseNanos(String value) throws ParseException {
  /**
  }
            String.format("value '%s' for key '%s' is not a double", value, key));
import static com.google.common.math.LongMath.checkedAdd;
      seconds = -seconds;
      throw new IllegalArgumentException(String.format(
   */
  public static List<String> getListOfStrings(Map<String, ?> obj, String key) {
  private static long normalizedDuration(long seconds, int nanos) {
 * limitations under the License.
      if (i < value.length()) {
import javax.annotation.Nullable;
  public static List<String> checkStringList(List<?> rawList) {
    }
      try {
   * <p>Copy of {@link com.google.common.math.LongMath#saturatedAdd}.</p>
              + "Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. "
    // Must ended with "s".
   * present, this returns null.  If the value does not represent an integer, throws an exception.
      throw new RuntimeException(e);
      throw new ClassCastException(
    }
    for (int i = 0; i < rawList.size(); i++) {
        String.format("value '%s' for key '%s' in '%s' is not a number", value, key, obj));
    assert key != null;
  }
    if (!obj.containsKey(key)) {
        return Float.parseFloat((String) value);
    }
    if (!(value instanceof Boolean)) {

   *
  @Nullable
   * Gets a string from an object for the given key.  If the key is not present, this returns null.
    }
    if (nanos < -999999999L || nanos >= NANOS_PER_SECOND) {

  @SuppressWarnings("unchecked")
  public static Long getStringAsDuration(Map<String, ?> obj, String key) {
      value = value.substring(1);

    }
   */
    Object value = obj.get(key);
   * Gets a string from an object for the given key, parsed as a duration (defined by protobuf).  If
                Locale.US,
    }
    }
    if (value.isEmpty() || value.charAt(value.length() - 1) != 's') {
    if (value instanceof String) {
  /**
    if (!obj.containsKey(key)) {
 * Helper utility to work with JSON values in Java types. Includes the JSON dialect used by
   */
  public static List<?> getList(Map<String, ?> obj, String key) {
    throw new IllegalArgumentException(
    if (value instanceof String) {
 *
 */
   * Gets a list from an object for the given key, and verifies all entries are objects.  If the key
      return null;
    Object value = obj.get(key);
  private static final int NANOS_PER_SECOND = 1_000_000_000;
      }
    }

   * Gets a number from an object for the given key.  If the key is not present, this returns null.
    }
    if (value.charAt(0) == '-') {
          String.format("value '%s' for key '%s' in '%s' is not object", value, key, obj));
   * contains a value that is not a String, throws an exception.
    if (pointPosition != -1) {

      return null;
      return l;
  public static List<Map<String, ?>> checkObjectList(List<?> rawList) {
    throw new IllegalArgumentException(
      }
   * Returns true if the given number of seconds and nanos is a valid {@code Duration}. The {@code
    if (list == null) {
      throw new ParseException("Duration value is out of range.", 0);
  /**
    if (!obj.containsKey(key)) {
   */
  /**
      return null;

   */
   * Returns the sum of {@code a} and {@code b} unless it would overflow or underflow in which case
      // overflow, return.
    if (!obj.containsKey(key)) {
    if (!(value instanceof Map)) {
        return Integer.parseInt((String) value);
          String.format("value '%s' for key '%s' in '%s' is not Boolean", value, key, obj));
    }
      nanos -= NANOS_PER_SECOND; // no overflow— nanos is positive (and we're subtracting)
      nanoValue = secondValue.substring(pointPosition + 1);
    if (!obj.containsKey(key)) {
    if (seconds < 0 || nanos < 0) {
  }
/*
        throw new ClassCastException(
      seconds++; // no overflow since seconds is negative (and we're incrementing)
    if (!(value instanceof List)) {
  }
   * <p><b>Note:</b> Durations less than one second are represented with a 0 {@code seconds} field
   * Parse from a string to produce a duration.  Copy of
  public static Double getNumberAsDouble(Map<String, ?> obj, String key) {
    }
    }

          throw new ParseException("Invalid nanoseconds.", 0);
    }
      return null;
    }
      // If a and b have different signs or a has the same sign as the result then there was no
    }
    return true;
   *
                "value '%s' for idx %d in '%s' is not string", rawList.get(i), i, rawList));
   * value must be in the range [-999,999,999, +999,999,999].
   *
    assert key != null;
 */
      try {
    int nanos = nanoValue.isEmpty() ? 0 : parseNanos(nanoValue);
   */
    if (!obj.containsKey(key)) {
   * exception.
 *
      return null;
   *
    if (negative) {
    String nanoValue = "";
      nanos %= NANOS_PER_SECOND;
  @SuppressWarnings("unchecked")
    String value = getString(obj, key);
  public static List<Map<String, ?>> getListOfObjects(Map<String, ?> obj, String key) {

  public static Map<String, ?> getObject(Map<String, ?> obj, String key) {
  }
  @Nullable
      Double d = (Double) value;
    Object value = obj.get(key);
    if (nanos <= -NANOS_PER_SECOND || nanos >= NANOS_PER_SECOND) {
  /**
                key));
      return false;
  @SuppressWarnings("unchecked")
 * See the License for the specific language governing permissions and
  public static Long getNumberAsLong(Map<String, ?> obj, String key) {
    }
  /**
   * <p>Copy of {@link com.google.protobuf.util.Duration#isValid}.</p>

    }
      result = result * 10;
    if (!durationIsValid(seconds, nanos)) {
   * is not present, this returns null.  If the value is not a List or an entry is not an object,
      throw new ClassCastException(
  /**
    if (seconds < 0) {
   * {@link com.google.protobuf.util.Durations#parse}.
   * {@code Long.MAX_VALUE} or {@code Long.MIN_VALUE} is returned, respectively.
    return saturatedAdd(TimeUnit.SECONDS.toNanos(seconds), nanos);
    }
    if (!obj.containsKey(key)) {
  }
  }
   * @return A Duration parsed from the string.
    long seconds = Long.parseLong(secondValue);
   * If the value does not represent a float, throws an exception.
  /**
   */
  public static Float getNumberAsFloat(Map<String, ?> obj, String key) {
    } catch (ParseException e) {
    }
   */
    assert key != null;
        return Long.parseLong((String) value);
   * present, this returns null.  If the value does not represent a long integer, throws an
   * @throws ParseException if parsing fails.
      throw new ClassCastException(
   */
        throw new ClassCastException("Number expected to be long: " + d);
   * Gets an object from an object for the given key.  If the key is not present, this returns null.
      int i = d.intValue();
    return checkObjectList(list);
    return (List<String>) rawList;
      } catch (NumberFormatException e) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assert key != null;
    }
package io.grpc.internal;
  @Nullable
        throw new IllegalArgumentException(
  }
   * Gets a list from an object for the given key, and verifies all entries are strings.  If the key
        if (value.charAt(i) < '0' || value.charAt(i) > '9') {
      throw new ClassCastException(
        throw new IllegalArgumentException(
        result += value.charAt(i) - '0';

}
      try {
                Locale.US, "value %s for idx %d in %s is not object", rawList.get(i), i, rawList));
      return null;
 *     http://www.apache.org/licenses/LICENSE-2.0
      nanos = -nanos;
    if (seconds < 0 && nanos > 0) {
    try {
  @SuppressWarnings("ShortCircuitBoolean")
    }
    throw new IllegalArgumentException(
        }
  }
      throw new ParseException("Invalid duration string: " + value, 0);
   * If the given list contains a value that is not a Map, throws an exception.

    int pointPosition = secondValue.indexOf('.');
  /**
          String.format("value '%s' for key '%s' in '%s' is not List", value, key, obj));
            String.format("string value '%s' for key '%s' cannot be parsed as a float", value,

        throw new IllegalArgumentException(
    }
      if (!(rawList.get(i) instanceof Map)) {
    } catch (IllegalArgumentException e) {
   * If the value is not a Boolean, throws an exception.
    for (int i = 0; i < 9; ++i) {
    }
    Object value = obj.get(key);
   * the key is not present, this returns null.  If the value is not a String or not properly
    return (List<Map<String, ?>>) rawList;
    List<?> list = getList(obj, key);
      return (Double) value;
   * value for the {@code nanos} field must be of the same sign as the {@code seconds} field.
    }
    List<?> list = getList(obj, key);
  @Nullable
  }
  // Math.addExact() requires Android API level 24
  public static String getString(Map<String, ?> obj, String key) {
  }
   * throws an exception.
          "Duration is not valid. See proto definition for valid values. "
    Object value = obj.get(key);
import java.util.concurrent.TimeUnit;
    return (Map<String, ?>) value;
   *
    assert key != null;
    Object value = obj.get(key);
      return parseDuration(value);
 * You may obtain a copy of the License at
    }
 * Unless required by applicable law or agreed to in writing, software
    }
    return (Boolean) value;
      } catch (NumberFormatException e) {
import java.util.Locale;
    assert key != null;
    if (value instanceof Double) {
      return null;
    try {
    }
public class JsonUtil {
  @Nullable
    if (value == null) {
  }
   * formatted, throws an exception.
      return null;
        throw new IllegalArgumentException(
              + "Nanos must have the same sign as seconds", seconds, nanos));
  }
   * Copy of {@link com.google.protobuf.util.Durations#normalizedDuration}.
      secondValue = secondValue.substring(0, pointPosition);
    if (!obj.containsKey(key)) {
  }
   * Gets a boolean from an object for the given key.  If the key is not present, this returns null.
  @SuppressWarnings({"NarrowingCompoundAssignment", "InlineMeInliner"})
        throw new ClassCastException("Number expected to be integer: " + d);
        return Double.parseDouble((String) value);
    boolean negative = false;
      return normalizedDuration(seconds, nanos);
    }
    long naiveSum = a + b;

   * Casts a list of unchecked JSON values to a list of checked objects in Java type.
    int result = 0;
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
/**
   * Gets a number from an object for the given key, casted to an integer.  If the key is not
  private static boolean durationIsValid(long seconds, int nanos) {
      return false;
   * throws an exception.
      return i;
      try {
   * Copy of {@link com.google.protobuf.util.Timestamps#parseNanos}.

    return result;
  /**
      return null;
    Object value = obj.get(key);
      seconds--; // no overflow since seconds is positive (and we're decrementing)
  }
      }
    }
      seconds = checkedAdd(seconds, nanos / NANOS_PER_SECOND);
    }
   * If the value is not a Map, throws an exception.
      }
            String.format(
      if (l != d) {
      if (i != d) {
            String.format(
  /**
    if (value instanceof Double) {
  /**
  @Nullable
    return (String) value;
   * If the value does not represent a double, throws an exception.
    if (value instanceof Float) {
      return (Float) value;
 * Protocol Buffers.
    if (list == null) {
import java.util.Map;
      }
  @Nullable
  private static long saturatedAdd(long a, long b) {
      if (!(rawList.get(i) instanceof String)) {

    assert key != null;
    }

   */
  }
  /**
      }
import java.util.List;
    }
      long l = d.longValue();
      }
    if (value instanceof String) {
              + "Nanos (%s) must be in range [-999,999,999, +999,999,999]. "
        String.format("value '%s' for key '%s' is not a long integer", value, key));
    for (int i = 0; i < rawList.size(); i++) {
    }
 * you may not use this file except in compliance with the License.
    }
  private static final long DURATION_SECONDS_MAX = 315576000000L;
  /**
      if (seconds > 0 || nanos > 0) {
   * and a positive or negative {@code nanos} field. For durations of one second or more, a non-zero
      } catch (NumberFormatException e) {
    }
            String.format("value '%s' for key '%s' is not an integer", value, key));
import java.text.ParseException;
  @Nullable
    }
    if (seconds > 0 && nanos < 0) {
    }
    throw new IllegalArgumentException(

    return Long.MAX_VALUE + ((naiveSum >>> (Long.SIZE - 1)) ^ 1);
      Double d = (Double) value;
      return null;
    return (List<?>) value;
  /**
   */
    if (value instanceof String) {
    if (!(value instanceof String)) {
    }
    }

  private static final long DURATION_SECONDS_MIN = -315576000000L;
   * Casts a list of unchecked JSON values to a list of String. If the given list
   */
  @Nullable
          String.format("value '%s' for key '%s' in '%s' is not String", value, key, obj));
   */
        throw new ClassCastException(
