     */
     *
     * Sets or clears the {@link android.content.Context#BIND_ALLOW_OOM_MANAGEMENT} flag.
      return setFlag(BIND_NOT_PERCEPTIBLE, newValue);
     * target {@link android.app.Service} to be created and whether in-flight calls will keep it in
     */
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
     * Sets or clears the {@link android.content.Context#BIND_NOT_FOREGROUND} flag.
     *
  public Builder toBuilder() {
 * An immutable set of flags affecting the behavior of {@link android.content.Context#bindService}.
   * <p>Callers should start with {@code DEFAULTS.toBuilder()} instead.
 * You may obtain a copy of the License at
import android.os.Build;
  /** Returns a new instance of {@link Builder} with the same set of flags as {@code this}. */
    public Builder setImportant(boolean newValue) {
   */

      return new BindServiceFlags(flags);

        flags |= flag;
      }
    }
    public Builder setAllowActivityStarts(boolean newValue) {
    return "BindServiceFlags{" + toHexString(flags) + "}";
 */
        flags &= ~flag;
    }
    /**
    }
    }
    /**
import static android.content.Context.BIND_ALLOW_ACTIVITY_STARTS;
  }
     *
     */
    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)

    @RequiresApi(api = 29)

      } else {

     * existence absent any other binding in the system.
   *
     * Sets or clears the {@link android.content.Context#BIND_WAIVE_PRIORITY} flag.
  }
import static android.content.Context.BIND_WAIVE_PRIORITY;
  }
     * <p>See {@link android.content.Context#BIND_AUTO_CREATE} for more.
     */
     * @return this, for fluent construction
    BindServiceFlags that = (BindServiceFlags) o;
    private int flags;
  public boolean equals(Object o) {
    /**
    if (o == null || getClass() != o.getClass()) {
    private Builder setFlag(int flag, boolean newValue) {
  }
    }
    this.flags = flags;

     * Sets or clears the {@link android.content.Context#BIND_NOT_PERCEPTIBLE} flag.
    }
    return new Builder(0);
     * @return this, for fluent construction

     *
  public static final class Builder {
    /**

    private Builder(int flags) {
   * Returns the sum of all set flags as an int suitable for passing to ({@link
      return setFlag(BIND_INCLUDE_CAPABILITIES, newValue);
    }
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
 * javadoc for each setter discusses each supported flag's semantics at the gRPC layer.
 *

     */
    }
     *
   * A set of default flags suitable for most applications.
     * other reason (if ever). See also {@link io.grpc.CallOptions#withWaitForReady()}.
import static android.content.Context.BIND_AUTO_CREATE;

  static Builder newBuilder() {
    }

import static java.lang.Integer.toHexString;
     * @return this, for fluent construction
import static android.content.Context.BIND_ABOVE_CLIENT;
     *
     * Returns a new instance of {@link BindServiceFlags} that reflects the state of this builder.
     *
      return setFlag(BIND_ALLOW_ACTIVITY_STARTS, newValue);

    }
/**

  public int toInteger() {
     */
     * @return this, for fluent construction
     * @return this, for fluent construction
import static android.content.Context.BIND_NOT_PERCEPTIBLE;
     *
    @RequiresApi(api = 29)
import static android.content.Context.BIND_INCLUDE_CAPABILITIES;
    /**
    if (this == o) {
  @Override
import static android.content.Context.BIND_ALLOW_OOM_MANAGEMENT;

    public Builder setWaivePriority(boolean newValue) {
  }

    return flags == that.flags;
  public static final BindServiceFlags DEFAULTS = newBuilder().setAutoCreate(true).build();
     *
     *
   * <p>The {@link Builder#setAutoCreate} flag is guaranteed to be set.
    /**
/*
      return setFlag(BIND_ADJUST_WITH_ACTIVITY, newValue);
    public Builder setIncludeCapabilities(boolean newValue) {
  }
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
     */
 * distributed under the License is distributed on an "AS IS" BASIS,
import static android.content.Context.BIND_IMPORTANT;
 * you may not use this file except in compliance with the License.
import static android.content.Context.BIND_NOT_FOREGROUND;


     * @return this, for fluent construction
   *

      return setFlag(BIND_ALLOW_OOM_MANAGEMENT, newValue);

    public Builder setAdjustWithActivity(boolean newValue) {
 *
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
     * @return this, for fluent construction
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
     * Sets or clears the {@link android.content.Context#BIND_ADJUST_WITH_ACTIVITY} flag.
     *
  public int hashCode() {
     *
    }
      if (newValue) {
  @Override
    /**
     *
    public Builder setNotPerceptible(boolean newValue) {
    return flags;
    /**
  private final int flags;
     * Sets or clears the {@code android.content.Context#BIND_ALLOW_ACTIVITY_STARTS} flag.
 * <p>Only flags suitable for use with gRPC/binderchannel are available to manipulate here. The
  /**
     *
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
     * @return this, for fluent construction
    /**
import androidx.annotation.RequiresApi;
 *
package io.grpc.binder;
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.

     * Sets or clears the {@link android.content.Context#BIND_IMPORTANT} flag.
}
    /**
     */
    return flags;
 * See the License for the specific language governing permissions and
    }
     * @return this, for fluent construction

     */
      this.flags = flags;
    }
      return setFlag(BIND_IMPORTANT, newValue);
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
    return new Builder(flags);

     *
     */

    public Builder setNotForeground(boolean newValue) {
  }
  @Override
     */
     * Controls whether sending a call over the associated {@link io.grpc.Channel} will cause the
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
     * <p>This flag has no additional meaning at the gRPC layer. See the Android docs for more.
import static android.content.Context.BIND_ADJUST_WITH_ACTIVITY;
    public Builder setAboveClient(boolean newValue) {

 *
 * Copyright 2021 The gRPC Authors
     * Sets or clears the {@link android.content.Context#BIND_ABOVE_CLIENT} flag.
     * <p>If false, RPCs will not succeed until the remote Service comes into existence for some
     *
     *
      return false;
     * Sets or clears the {@link android.content.Context#BIND_INCLUDE_CAPABILITIES} flag.
      return this;
   */
    public BindServiceFlags build() {
  public String toString() {
  /** Builds an instance of {@link BindServiceFlags}. */
      return setFlag(BIND_WAIVE_PRIORITY, newValue);
 * limitations under the License.
     *
    }
     * @return this, for fluent construction
     *
    }
      return setFlag(BIND_NOT_FOREGROUND, newValue);
      return setFlag(BIND_ABOVE_CLIENT, newValue);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * Unless required by applicable law or agreed to in writing, software
   */
     *
     *
    public Builder setAllowOomManagement(boolean newValue) {
   * Returns a new instance of {@link Builder} with *no* flags set.
    /**
   * android.content.Context#bindService}.
    public Builder setAutoCreate(boolean newValue) {

public final class BindServiceFlags {
  }
  private BindServiceFlags(int flags) {
  /**
      return true;

      return setFlag(BIND_AUTO_CREATE, newValue);
