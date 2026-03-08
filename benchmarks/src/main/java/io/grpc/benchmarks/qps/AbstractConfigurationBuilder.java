   * Returns the valid parameters supported by the configuration.


     * string.
  protected abstract Collection<Param> getParams();
    int column1Start = 2;
      sb.append(Strings.repeat(" ", column2Start - sb.length()));
import java.util.ArrayList;
    int column1Width = 0;
      return "Print this text.";
    for (Param param : params) {
      appliedParams.add(key);
  public final T build(String[] args) {
      }

      if (param.isRequired() && !appliedParams.contains(param.getName())) {
import com.google.common.base.Strings;
      return null;
    /**
  }
package io.grpc.benchmarks.qps;
import static java.lang.String.CASE_INSENSITIVE_ORDER;
 *     http://www.apache.org/licenses/LICENSE-2.0
      return "";
    String getDescription();
  @Override
        sb.append("[Required]\n");
  /**
    public String getName() {
 * Copyright 2015 The gRPC Authors
    }
      if (pair.length == 2) {
  }
  }
    public String getType() {
        builder.append(part.substring(0, length));
    public boolean isRequired() {
        }
     * true}.
    @Override
    /**
      if (param == null) {
    StringBuilder builder = new StringBuilder();
 * distributed under the License is distributed on an "AS IS" BASIS,
   */

    List<Param> params = new ArrayList<>();
   * Called by {@link #build(String[])} after verifying that all required options have been set.
 *
    return build0(config);
      return "help";
    for (Param param : params) {
/*

import java.util.Collection;
    }
    Set<String> appliedParams = new TreeSet<>(CASE_INSENSITIVE_ORDER);
      String key = pair[0];
        }

    params.add(HELP);
    void setValue(Configuration config, String value);

   * Performs any final validation and modifications to the configuration. If successful, returns
  private static String commandLineFlag(Param param) {
    /**

        if (length > maxLength) {
    System.out.println();
        if (pos < lineStart) {
    params.addAll(getParams());
          length = part.lastIndexOf(' ', maxPos - pos) + 1;
      }
        int length = part.length();
    for (String arg : args) {
      String[] pair = arg.substring(2).split("=", 2);
    for (Param param : getParams()) {
import static java.lang.Math.max;
      sb.append(commandLineFlag(param));
        int maxLength = maxPos - pos;
     * A description of this parameter used when printing usage.
    Map<String, Param> paramMap = getParamMap();
 *
   */
          builder.append(Strings.repeat(" ", lineStart - pos));
    /**


/**

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        sb.append("[Default=" + param.getDefaultValue() + "]\n");
   * A single application parameter supported by this builder.
        throw new IllegalArgumentException("Missing required option '--"
    public String getDescription() {
      String value = "";
     */
    String[] parts = text.split("\\n", -1);
  };

 * You may obtain a copy of the License at
    }
 */
      throw new UnsupportedOperationException();
  }
}
      }
  /**
      map.put(param.getName(), param);
        part = part.substring(length);
    @Override
import java.util.TreeSet;

      if (param.isRequired()) {
     */

 *
     */
  private static String wordWrap(String text, int startPos, int maxPos) {
    return builder.toString();
    boolean isRequired();
    /**
      }

      if (!arg.startsWith("--")) {

      System.out.println(sb);
      Param param = paramMap.get(key);
     * Sets this parameter on the given configuration instance.
 * Abstract base class for all {@link Configuration.Builder}s.
public abstract class AbstractConfigurationBuilder<T extends Configuration>
    for (Param param : getParams()) {
    implements Configuration.Builder<T> {
    boolean isBulleted = parts.length > 1;
      // If help was requested, just throw now to print out the usage.
        value = pair[1];
  @SuppressWarnings("InlineMeInliner") // String.repeat() requires Java 11
import java.util.Locale;
  protected abstract T build0(T config);
    }
   */
     * A string representation of the parameter type. If not applicable, just returns an empty

            length = part.length();
        throw new IllegalArgumentException("Unsupported argument: " + key);
    String getDefaultValue();
        sb.append(Strings.repeat(" ", column2Start));
      } else if (param.getDefaultValue() != null && !param.getDefaultValue().isEmpty()) {
      int lineStart = startPos;
      if (HELP.getName().equalsIgnoreCase(key)) {
    int pos = startPos;
      while (!part.isEmpty()) {
    }
  /**
     */
      }
      StringBuilder sb = new StringBuilder();
          if (length == 0) {
 * See the License for the specific language governing permissions and
  private Map<String, Param> getParamMap() {
            + param.getName() + "'.");
  /**
    }
        throw new IllegalArgumentException("All arguments must start with '--': " + arg);
   */
 * Unless required by applicable law or agreed to in writing, software
import java.util.List;
  }
   * the fully built configuration.


  protected abstract T newConfiguration();
import java.util.TreeMap;
    @Override


import java.util.Map;
      column1Width = max(commandLineFlag(param).length(), column1Width);
    String getType();

          }
    /**
    return map;
 * limitations under the License.
    public String getDefaultValue() {
    }
  public final void printUsage() {
     * configuration can be successfully built.
      sb.append(Strings.repeat(" ", column1Start));
    int column2Start = column1Start + column1Width + 2;
    Map<String, Param> map = new TreeMap<>(CASE_INSENSITIVE_ORDER);
    for (String part : parts) {



    String type = (!param.getType().isEmpty() ? '=' + param.getType() : "");
   * arguments.
    T config = newConfiguration();
  @Override
    return "--" + name + type;

      }

        // Wrap to the next line.
    }
     */

    @Override
 * you may not use this file except in compliance with the License.
    }
     * The default value used when not set explicitly. Ignored if {@link #isRequired()} is {@code
        pos = 0;


    @Override
    System.out.println("Usage: [ARGS...]");
 */
     */
    String name = param.getName().toLowerCase(Locale.ROOT);
          pos = lineStart;
    }
    public void setValue(Configuration config, String value) {
  protected interface Param {
    // Ensure that all required options have been provided.
      }
        lineStart = isBulleted ? startPos + 2 : startPos;
  @SuppressWarnings("InlineMeInliner") // String.repeat() requires Java 11
     * The name of the parameter as it would appear on the command-line.
    }
      String message = param.getDescription();
    String getName();

        throw new IllegalArgumentException("Help requested");
   * Creates a new configuration instance which will be used as the target for command-line
      return false;
  private static final Param HELP = new Param() {
        builder.append("\n");
import java.util.Set;
      param.setValue(config, value);
     * Indicates whether or not this parameter is required and must therefore be set before the
      sb.append(wordWrap(message, column2Start, 80));
        sb.append(Strings.repeat(" ", column2Start));
 * Licensed under the Apache License, Version 2.0 (the "License");
    @Override
    }
