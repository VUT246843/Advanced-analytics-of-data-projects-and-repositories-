   * converted to string and recorded.
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
  public String toString() {
  /**
 * limitations under the License.

 * Builds a concise and readable string that gives insight of the concerned part of the system.  The
    buffer.add(String.valueOf(insight));
   * Appends a piece of information which is a key-value , which will be formatted into {@code
  public InsightBuilder append(@Nullable Object insight) {
   */
   */
  public InsightBuilder appendKeyValue(String key, @Nullable Object value) {
/*
import javax.annotation.Nullable;
  }
 * resulted string is made up of a list of short strings, each of which gives out a piece of
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
    return this;
import java.util.ArrayList;
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.internal;

 */
  /**
   * "key=value"}.  Value's {@code toString()} or {@code null} is immediately recorded.
public final class InsightBuilder {
    return buffer.toString();
   */
   * Get the resulting string.
  }

 */
}
   * Appends a piece of information which is a plain string.  The given object is immediately
 * Licensed under the Apache License, Version 2.0 (the "License");

  }

 * Copyright 2019 The gRPC Authors
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
 * information.

    return this;
  private final ArrayList<String> buffer = new ArrayList<>();
  @Override
    buffer.add(key + "=" + value);
 *
