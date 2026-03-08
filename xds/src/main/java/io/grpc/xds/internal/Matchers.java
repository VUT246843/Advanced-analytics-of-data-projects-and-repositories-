
    /** The request header value should exactly match the specified value. */
 *
      BigInteger cidrInt = new BigInteger(cidr);
    // The input string has this prefix.
    public abstract StringMatcher stringMatcher();
      checkNotNull(name, "name");
    // Matches header value an integer value in the range.
    public static StringMatcher forSuffix(String suffix, boolean ignoreCase) {

 * Copyright 2021 The gRPC Authors
    public abstract String name();
        @Nullable Boolean present, @Nullable String prefix,
      return new AutoValue_Matchers_CidrMatcher(addressPrefix, prefixLen);
          false/* doesn't matter */);
    @Nullable
      BigInteger addrInt = new BigInteger(addr);
    abstract InetAddress addressPrefix();
      } else {
    public static CidrMatcher create(InetAddress addressPrefix, int prefixLen) {

    /** The request header value should exist. */

              && numValue <= range().end();
 * You may obtain a copy of the License at
  @AutoValue
/**
    /** Constructs a CidrMatcher with this prefix and prefix length.

    public abstract String exactValue();
          ignoreCase);
      byte[] cidr = addressPrefix().getAddress();
      return StringMatcher.create(null, null, null, null, contains,
    /** Returns the matching result. */
    @AutoValue
    }
      }

import javax.annotation.Nullable;
    abstract Pattern regEx();
    public static HeaderMatcher forSafeRegEx(String name, Pattern safeRegEx, boolean inverted) {
  /** Matcher for HTTP request headers. */
    @Nullable
    }
    }

      return HeaderMatcher.create(name, null, null, null, null, null, suffix, null, null, inverted);
    /** The input string should have the prefix. */
        long numValue;
    public static StringMatcher forPrefix(String prefix, boolean ignoreCase) {
      } else if (prefix() != null) {
    /** The request header value should be within the range. */
          ignoreCase);
    // Matches header value with the regular expression pattern.
    /** Returns the matching result for this string. */
      if (args == null) {
        name, null, null, null, null, null, null, null, stringMatcher, inverted);

import com.google.re2j.Pattern;

    // Matches header value with the suffix.
    /** The request header value should have this suffix. */

      return StringMatcher.create(exact, null, null, null, null,
    @Nullable
        boolean ignoreCase) {
    abstract int prefixLen();
      return new AutoValue_Matchers_FractionMatcher(numerator, denominator);
    public boolean matches(InetAddress address) {
    public static HeaderMatcher forContains(String name, String contains, boolean inverted) {
      checkNotNull(contains, "contains");
     * */
        return false;
    public abstract String contains();
    public abstract static class Range {
      byte[] addr = address.getAddress();
    @Nullable
    }

    // Matches exact header value.
    abstract String prefix();
      checkNotNull(safeRegEx, "safeRegEx");
        baseMatch = present();
      return HeaderMatcher.create(name, null, null, range, null, null, null, null, null, inverted);
      return StringMatcher.create(null, null, null, regEx, null,

 * See the License for the specific language governing permissions and
            ? args.toLowerCase(Locale.ROOT).endsWith(suffix().toLowerCase(Locale.ROOT))
    }
      int shiftAmount = 8 * cidr.length - prefixLen();


      return HeaderMatcher.create(
import java.net.InetAddress;
public final class Matchers {
      } else if (suffix() != null) {
        return args.contains(contains());
      } else if (contains() != null) {
    private static StringMatcher create(@Nullable String exact, @Nullable String prefix,
  public abstract static class StringMatcher {
        String name, StringMatcher stringMatcher, boolean inverted) {
  }
        return ignoreCase()
      if (value == null) {
        } catch (NumberFormatException ignored) {
      public abstract long start();
            ? exact().equalsIgnoreCase(args)
      } else if (prefix() != null) {
    }
      public abstract long end();
        baseMatch = stringMatcher().matches(value);

    }

    // Matches header value with the substring.

    }
  @AutoValue
    }
      return new AutoValue_Matchers_StringMatcher(exact, prefix, suffix, regEx, contains,
      if (exact() != null) {
        baseMatch = value.endsWith(suffix());
    public static HeaderMatcher forSuffix(String name, String suffix, boolean inverted) {
 * argument in the input matches a predefined matching pattern.
          numValue = Long.parseLong(value);

    }
      return HeaderMatcher.create(
    /** Returns matching result for this address. */
      }
      public static Range create(long start, long end) {
    // Matches header presence.
 * you may not use this file except in compliance with the License.
  // Prevent instantiation.

package io.grpc.xds.internal;
 * Unless required by applicable law or agreed to in writing, software
            : args.startsWith(prefix());
    @Nullable
      return StringMatcher.create(null, prefix, null, null, null,
    abstract String suffix();
      } else if (present() != null) {

    /** The request header value should have this substring. */
        baseMatch = exactValue().equals(value);

 * distributed under the License is distributed on an "AS IS" BASIS,

    }
    @Nullable
        return new AutoValue_Matchers_HeaderMatcher_Range(start, end);
    private static HeaderMatcher create(String name, @Nullable String exactValue,

    }


     * Do not provide string addressPrefix constructor to avoid IO exception handling.
      return StringMatcher.create(null, null, suffix, null, null,
      } else if (contains() != null) {
    }
    public abstract int denominator();
import java.math.BigInteger;
          ignoreCase);
          baseMatch = false;
    abstract String contains();


    public boolean matches(String args) {

      }

    public static StringMatcher forExact(String exact, boolean ignoreCase) {
    // Whether the matching semantics is inverted. E.g., present && !inverted -> !present
 * limitations under the License.

    }
    public abstract boolean inverted();
    }
      checkNotNull(name, "name");

    public abstract String suffix();
    public abstract Range range();

        return ignoreCase()
  public abstract static class CidrMatcher {
    public abstract Pattern safeRegEx();
        @Nullable String suffix, @Nullable String contains,
        name, null, null, null, null, null, null, contains, null, inverted);
      if (address == null) {
      return HeaderMatcher.create(
      checkNotNull(name, "name");
      return baseMatch != inverted();
      cidrInt = cidrInt.shiftRight(shiftAmount);
      checkNotNull(exact, "exact");
      return HeaderMatcher.create(
        baseMatch = safeRegEx().matches(value);

    public static StringMatcher forSafeRegEx(Pattern regEx) {
    @Nullable

    public static FractionMatcher create(int numerator, int denominator) {
    // The input string has this substring.
    public static HeaderMatcher forString(
  /** Represents various ways to match a string .*/
    // The input string has this suffix.
        name, null, safeRegEx, null, null, null, null, null, null, inverted);

      checkNotNull(range, "range");
      checkNotNull(suffix, "suffix");
        baseMatch = value.startsWith(prefix());
    }

    @Nullable
    public boolean matches(@Nullable String value) {
    /** The input string should exactly matches the specified string. */
    public static HeaderMatcher forRange(String name, Range range, boolean inverted) {
      } else if (suffix() != null) {
    @Nullable
    // The input string matches the regular expression.
    /** The input string should match this pattern. */
 * Licensed under the Apache License, Version 2.0 (the "License");
  /** Matcher to evaluate whether an IPv4 or IPv6 address is within a CIDR range. */
}
        @Nullable Pattern safeRegEx, @Nullable Range range,
    }
    @Nullable
  /** Represents a fractional value. */
    /** Represents an integer range. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Name of the header to be matched.
    }
 *
      return regEx().matches(args);
        return ignoreCase()
      if (exactValue() != null) {
      }
  private Matchers() {}

        return present() != null && present() == inverted();


      checkNotNull(name, "name");

    }
      addrInt = addrInt.shiftRight(shiftAmount);
    public abstract int numerator();
    /** The request header value should match the regular expression pattern. */
  public abstract static class FractionMatcher {
        @Nullable String suffix, @Nullable Pattern regEx, @Nullable String contains,
  }
import static com.google.common.base.Preconditions.checkNotNull;
    /** The input string should have the suffix. */

  @AutoValue
    public static StringMatcher forContains(String contains) {
 *
    /** The request header value should have this prefix. */
 */
      if (addr.length != cidr.length) {
        try {
 */
      return HeaderMatcher.create(name, null, null, null, null, prefix, null, null, null, inverted);

        baseMatch = value.contains(contains());
    @Nullable
        @Nullable StringMatcher stringMatcher, boolean inverted) {
      checkNotNull(prefix, "prefix");

      checkNotNull(regEx, "regEx");
        name, exactValue, null, null, null, null, null, null, null, inverted);

    @Nullable
import com.google.auto.value.AutoValue;
    // Matches header value with the string matcher.
  @AutoValue
 * Provides a group of request matchers. A matcher evaluates an input and tells whether certain
      } else if (range() != null) {
    public static HeaderMatcher forExactValue(String name, String exactValue, boolean inverted) {

      boolean baseMatch;
      }
      checkNotNull(contains, "contains");
    public static HeaderMatcher forPresent(String name, boolean present, boolean inverted) {
            : args.endsWith(suffix());
    /** The input string should contain this substring. */
    @Nullable
  }
          prefix, suffix, contains, stringMatcher, inverted);
    /** The request header value should match this stringMatcher. */
        }
  }
    abstract String exact();
import java.util.Locale;
    // If true, exact/prefix/suffix matching should be case insensitive.
          ignoreCase);
        return false;
          baseMatch = numValue >= range().start()

      checkNotNull(name, "name");
        return false;
      checkNotNull(name, "name");
      checkNotNull(stringMatcher, "stringMatcher");
      } else if (safeRegEx() != null) {
    }
      checkNotNull(name, "name");
      }
    abstract boolean ignoreCase();
    }
      checkNotNull(suffix, "suffix");
      checkNotNull(prefix, "prefix");
    // Matches header value with the prefix.
      checkNotNull(name, "name");
    public static HeaderMatcher forPrefix(String name, String prefix, boolean inverted) {
 *     http://www.apache.org/licenses/LICENSE-2.0
      return cidrInt.equals(addrInt);
    public abstract Boolean present();
      checkNotNull(exactValue, "exactValue");
/*

            : exact().equals(args);
      return HeaderMatcher.create(
          false/* doesn't matter */);
  public abstract static class HeaderMatcher {
      return new AutoValue_Matchers_HeaderMatcher(name, exactValue, safeRegEx, range, present,

    public abstract String prefix();
      }
            ? args.toLowerCase(Locale.ROOT).startsWith(prefix().toLowerCase(Locale.ROOT))

        name, null, null, null, present, null, null, null, null, inverted);
      checkNotNull(name, "name");

