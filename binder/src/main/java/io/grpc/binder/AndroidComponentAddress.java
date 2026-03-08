
 * <p>Optionally contains a {@link UserHandle} that must be considered wherever the {@link Intent}
    UserHandle targetUser;
   * or, if not present, its fully qualified {@link ComponentName}.
   * Creates an address referencing the specified {@link android.app.Service} component and using
   *
 *
      return new AndroidComponentAddress(bindIntent, targetUser);
   */
 * The target of an Android {@link android.app.Service} binding.
     * all other fields, for convenience.
   */

import android.content.ComponentName;

  public String asAndroidAppUri() {
  /**
 * <p>Consists of an explicit {@link Intent} that identifies an {@link android.os.IBinder} returned
 * is evaluated.
   */
     *
  /**
 * action, data URI, type and category set). See <a
      intentForHashCode = intentForHashCode.cloneFilter().setPackage(null);
    }
  @Override
  public static AndroidComponentAddress forComponent(ComponentName component) {
    builder.append("]");
    this.targetUser = targetUser;
    }
   * Creates an address for the given {@link android.app.Service} instance with the default binding

  public static AndroidComponentAddress forContext(Context context) {
    StringBuilder builder = new StringBuilder("AndroidComponentAddress[");

   * Returns this address as an explicit {@link Intent} suitable for passing to {@link
   *
  /** Fluently builds instances of {@link AndroidComponentAddress}. */
     */
  @Nullable
    } else {

      // factory methods. Oddly, a ComponentName is not enough.
   * <p>Returns the {@link UserHandle}, or null which means that the Android user hosting the


    Intent intentForHashCode = bindIntent;
   */
  /** Returns the {@link ComponentName} of this binding {@link Intent}, or null if one isn't set. */
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
      builder.append(targetUser);

 * by {@link ComponentName} or let Android resolve it using the Intent's other fields (package,
    builder.append(bindIntent);
  public int hashCode() {
   * current process will be used.

   */
     * Sets the binding {@link Intent} to one with the specified 'component' and default values for

   * <p>A multi-tenant {@link android.app.Service} can call this from its {@link
    }

import android.os.UserHandle;
  public static class Builder {
   * Filters</a> for more.
      this.bindIntent = intent.cloneFilter();
public final class AndroidComponentAddress extends SocketAddress {
  public Intent asBindIntent() {
  public static Builder newBuilder() {
   * is non-null, {@link Context#bindServiceAsUser} should be called instead.
  /**
  public static AndroidComponentAddress forBindIntent(Intent intent) {
    Intent bindIntent;

    // Intents compare filterEquals() but have different filterHashCode() values. It's always safe
     */
   * Creates an address referencing a {@link android.app.Service} hosted by this application and
  @Nullable
   * the default binding {@link Intent}.
     * of connection.
   * listening address.
 *

    return intentForHashCode.filterHashCode();
    if (targetUser != null) {
    /**
    public Builder setBindIntentFromComponent(ComponentName component) {
   * @param applicationPackage The package name of the application containing the server.

    return getPackage();

    return bindIntent.cloneFilter(); // Intent is mutable so return a copy.
    public Builder setTargetUser(@Nullable UserHandle targetUser) {
      AndroidComponentAddress that = (AndroidComponentAddress) obj;
  @Override
   */
    public Builder setBindIntent(Intent intent) {
     * The device must also be running Android SDK version 30 or higher.
}
        "'bindIntent' must be explicit. Specify either a package or ComponentName.");
      this.bindIntent = new Intent(ApiConstants.ACTION_BIND).setComponent(component);
      return bindIntent.getComponent().getPackageName();
     * <p>One of the "android.permission.INTERACT_ACROSS_XXX" permissions is required. The exact one
  }
 *
import android.content.Intent;
     * <p>See https://developer.android.com/guide/app-compatibility/restrictions-non-sdk-interfaces
  }
 * Filters</a> for more.
import javax.annotation.Nullable;
    return forComponent(new ComponentName(applicationPackage, serviceClassName));
     * in the same or different apps, and the version of Android in use. See {@link
    return false;
   * Returns the package target of the wrapped {@link Intent}, either from its package restriction
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
   *
     *
  public ComponentName getComponent() {
    return forComponent(new ComponentName(context, cls));
      return this;
  }


      return this;
      return this;
import static com.google.common.base.Preconditions.checkState;
    if (intentForHashCode.getPackage() != null) {
   * @throws IllegalArgumentException if 'intent' isn't "explicit"
import static com.google.common.base.Preconditions.checkArgument;
  /**
 */
      // itself is immutable so multiple instances built from here can safely share 'bindIntent'.
    /**
   * Creates an address referencing a {@link android.app.Service} in another application and using
/*
    }

     * Intent#getComponent()}) or package restriction ({@link Intent#getPackage()}).
  }
     * Sets the binding {@link Intent} to one having the "filter matching" fields of 'intent'.
   * <p><code>intent</code> must be "explicit", i.e. having either a target component ({@link
 * android.os.IBinder} IPC interface, we provide default values for the binding {@link Intent}
     * have runtime visibility of &#064;SystemApi's and hold certain &#064;SystemApi permissions.
  private final UserHandle targetUser; // null means the same user that hosts this process.
  }
   *
  }
  @Override
    return targetUser;
   * <p>See {@link android.content.ComponentName} and {@link Intent#getPackage()}.
/**
     */
      checkState(bindIntent != null, "Required property 'bindIntent' unset");
    Intent intentForUri = bindIntent;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * by some Service's {@link android.app.Service#onBind(Intent)} method. You can specify that Service
 * href="https://developer.android.com/guide/components/bound-services">Bound Services Overview</a>
 *
 *
   * <p>See {@link Intent#URI_ANDROID_APP_SCHEME} for details.
    return intentForUri.toUri(URI_ANDROID_APP_SCHEME);
  @Nullable
  }
import android.content.Context;
    }
        new Intent(ApiConstants.ACTION_BIND).setComponent(component), null);
          && Objects.equal(this.targetUser, that.targetUser);
   */
  public UserHandle getTargetUser() {
   * <p>NB: The returned Intent does not specify a target Android user. If {@link #getTargetUser()}
   * Intent#getComponent()}) or package restriction ({@link Intent#getPackage()}). See <a
 * Unless required by applicable law or agreed to in writing, software
 *
 * fields, namely, an action of {@link ApiConstants#ACTION_BIND}, an empty category set and null
      return bindIntent.getPackage();

  /**
  }
    }
    if (bindIntent.getPackage() != null) {
    checkArgument(
  }
    return forLocalComponent(context, context.getClass());
  }
import io.grpc.ExperimentalApi;
     *
    this.bindIntent = bindIntent;
  public static AndroidComponentAddress forRemoteComponent(
     *
   * Returns the Authority which is the package name of the target app.
    public AndroidComponentAddress build() {
  /**
 * type and data URI.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10173")
   *
     * depends on the calling user's relationship to the target user, whether client and server are
 *
   */
      intentForUri = intentForUri.cloneFilter().setPackage(getComponent().getPackageName());
    return bindIntent.getComponent();
      // URI_ANDROID_APP_SCHEME requires an "explicit package name" which isn't set by any of our
 * You may obtain a copy of the License at
   * @param serviceClassName The full class name of the Android Service to bind to.
import static android.content.Intent.URI_ANDROID_APP_SCHEME;
   *
    // Clear a (usually redundant) package filter to work around an Android >= 31 bug where certain
  private static final long serialVersionUID = 0L;
    }
        bindIntent.getComponent() != null || bindIntent.getPackage() != null,
  }
    return builder.toString();
 * limitations under the License.
   * android.app.Service#onBind(Intent)} method to locate an appropriate {@link io.grpc.Server} by


 * Copyright 2020 The gRPC Authors
     * for details on which apps can call the underlying &#064;SystemApi's needed to make this type
  }
    return new AndroidComponentAddress(
      builder.append("@");
  }
  /**
     * <p>Connecting to a server in a different Android user is uncommon and requires the client app
   */
     * Specifies the Android user in which the built Address' bind Intent will be evaluated.
import com.google.common.base.Objects;
      String applicationPackage, String serviceClassName) {
  public String getPackage() {
   * href="https://developer.android.com/guide/components/intents-filters">Intents and Intent
  }
   */
    }
  private AndroidComponentAddress(Intent bindIntent, @Nullable UserHandle targetUser) {
   * Creates a new address that uses the "filter matching" fields of <code>intent</code> as the
      this.targetUser = targetUser;
    return new AndroidComponentAddress(intent.cloneFilter(), null);
  }
    // to include fewer fields in the hashCode() computation.
package io.grpc.binder;
    /**
     * <p>'intent' must be "explicit", i.e. having either a target component ({@link
  public String getAuthority() {
   * using the default binding {@link Intent}.

  public static AndroidComponentAddress forLocalComponent(Context context, Class<?> cls) {
  /**
   *
   * {@link Intent}.
    }
   * Context#bindService}.
   *
 * and <a href="https://developer.android.com/guide/components/intents-filters">Intents and Intent
    if (intentForUri.getPackage() == null) {

  private final Intent bindIntent; // "Explicit", having either a component or package restriction.
   * Identifies the Android user in which the bind Intent will be evaluated.

    return new Builder();
  /**
 * <p>{@link #equals(Object)} uses {@link Intent#filterEquals(Intent)} semantics to compare Intents.
   * binding {@link Intent}.
   * Returns this address as an "android-app://" uri.
   * the default binding {@link Intent}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10173")
 * <p>For convenience in the common case where a {@link android.app.Service} exposes just one {@link
  public String toString() {
import java.net.SocketAddress;
    if (obj instanceof AndroidComponentAddress) {

  }
  /**
      return bindIntent.filterEquals(that.bindIntent)
     * Context#bindServiceAsUser}, the essential underlying Android API, for details.
  public boolean equals(Object obj) {
      // We clone any incoming mutable intent in the setter, not here. AndroidComponentAddress
