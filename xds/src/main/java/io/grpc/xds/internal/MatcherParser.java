      case SAFE_REGEX_MATCH:
 * Licensed under the Apache License, Version 2.0 (the "License");
              proto.getName(), suffixMatch, proto.getInvertMatch());
                "Unknown StringMatcher match pattern: " + proto.getMatchPatternCase());
      case EXACT:
      default:

        @SuppressWarnings("deprecation") // gRFC A63: support indefinitely
/*
      case MATCHPATTERN_NOT_SET:
      case PREFIX_MATCH:
        return Matchers.HeaderMatcher.forExactValue(
 * See the License for the specific language governing permissions and
 * limitations under the License.
      case HEADERMATCHSPECIFIER_NOT_SET:
        @SuppressWarnings("deprecation") // gRFC A63: support indefinitely
  /** Translates envoy proto HeaderMatcher to internal HeaderMatcher.*/
      case SUFFIX_MATCH:
 * Unless required by applicable law or agreed to in writing, software
        return Matchers.HeaderMatcher.forPrefix(
    switch (proto.getHeaderMatchSpecifierCase()) {
 * Copyright 2021 The gRPC Authors
        String suffixMatch = proto.getSuffixMatch();
      case SUFFIX:
              proto.getRangeMatch().getStart(), proto.getRangeMatch().getEnd());
          io.envoyproxy.envoy.config.route.v3.HeaderMatcher proto) {
  }
        return Matchers.StringMatcher.forContains(proto.getContains());
              proto.getName(), containsMatch, proto.getInvertMatch());
 *
              proto.getName(), safeRegExMatch, proto.getInvertMatch());
        return Matchers.HeaderMatcher.forString(
    }

        return Matchers.StringMatcher.forSuffix(proto.getSuffix(), proto.getIgnoreCase());
 * distributed under the License is distributed on an "AS IS" BASIS,
}
import com.google.re2j.Pattern;
        return Matchers.StringMatcher.forSafeRegEx(
              proto.getName(), proto.getPresentMatch(), proto.getInvertMatch());
package io.grpc.xds.internal;
        } catch (PatternSyntaxException e) {
      case CONTAINS_MATCH:
  public static Matchers.StringMatcher parseStringMatcher(
      case CONTAINS:
        @SuppressWarnings("deprecation") // gRFC A63: support indefinitely
      case PREFIX:
          proto.getName(), parseStringMatcher(proto.getStringMatch()), proto.getInvertMatch());
                "HeaderMatcher [" + proto.getName() + "] contains malformed safe regex pattern: "
            io.envoyproxy.envoy.type.matcher.v3.StringMatcher proto) {
      case RANGE_MATCH:
          throw new IllegalArgumentException(
        return Matchers.HeaderMatcher.forSuffix(
        return Matchers.HeaderMatcher.forSafeRegEx(
        String exactMatch = proto.getExactMatch();
                Pattern.compile(proto.getSafeRegex().getRegex()));
        throw new IllegalArgumentException(
              proto.getName(), rangeMatch, proto.getInvertMatch());
        }
                        + e.getMessage());
                "Unknown header matcher type: " + proto.getHeaderMatchSpecifierCase());
 * you may not use this file except in compliance with the License.
          safeRegExMatch = Pattern.compile(rawPattern);
  /** Translate StringMatcher envoy proto to internal StringMatcher. */
 * You may obtain a copy of the License at
        return Matchers.StringMatcher.forPrefix(proto.getPrefix(), proto.getIgnoreCase());
        try {
        String containsMatch = proto.getContainsMatch();
        return Matchers.HeaderMatcher.forPresent(
 *

  }
      default:
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        String prefixMatch = proto.getPrefixMatch();
        return Matchers.HeaderMatcher.forRange(
                        proto.getName(), exactMatch, proto.getInvertMatch());
        return Matchers.StringMatcher.forExact(proto.getExact(), proto.getIgnoreCase());
// TODO(zivy@): may reuse common matchers parsers.
    }
              proto.getName(), prefixMatch, proto.getInvertMatch());
  public static Matchers.HeaderMatcher parseHeaderMatcher(
        String rawPattern = proto.getSafeRegexMatch().getRegex();
    switch (proto.getMatchPatternCase()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
        @SuppressWarnings("deprecation") // gRFC A63: support indefinitely
        Pattern safeRegExMatch;
      case EXACT_MATCH:
        Matchers.HeaderMatcher.Range rangeMatch = Matchers.HeaderMatcher.Range.create(
 *
        throw new IllegalArgumentException(
      case STRING_MATCH:
      case SAFE_REGEX:
        @SuppressWarnings("deprecation") // gRFC A63: support indefinitely
public final class MatcherParser {
      case PRESENT_MATCH:

        return Matchers.HeaderMatcher.forContains(
import com.google.re2j.PatternSyntaxException;
