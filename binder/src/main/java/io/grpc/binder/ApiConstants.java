 *     http://www.apache.org/licenses/LICENSE-2.0
      Attributes.Key.create("pre-auth-server-override");
   * AndroidComponentAddress.Builder#setTargetUser(UserHandle)} for details.
   * themselves in a {@link android.app.Service#onBind(Intent)} call.
   * Lets you override a Channel's pre-auth configuration (see {@link
  public static final NameResolver.Args.Key<android.content.Context> SOURCE_ANDROID_CONTEXT =
 * See the License for the specific language governing permissions and
  /**
 *
  private ApiConstants() {}
 * You may obtain a copy of the License at
   * Specifies the Android user in which target URIs should be resolved.
   * "system app" client with special permissions. See {@link
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12191")
/*
   *
 *
   * the entry point to almost every other Android API.
import io.grpc.ExperimentalApi;

}
      NameResolver.Args.Key.create("target-android-user");
   */

 * limitations under the License.
   * <p>Connecting to a server in a different Android user is uncommon and can only be done by a
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
      NameResolver.Args.Key.create("source-android-context");
   *
   * can use this to force server pre-auth and prevent abuse.
import io.grpc.EquivalentAddressGroup;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import android.content.Intent;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10173")
  /**
import io.grpc.Attributes;
 * Unless required by applicable law or agreed to in writing, software
   */
public final class ApiConstants {
  /**

   * io.grpc.NameResolverProvider}s producing {@link AndroidComponentAddress}es should let clients

/** Constant parts of the gRPC binder transport public API. */
 */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
import io.grpc.NameResolver;
import android.os.UserHandle;
 * Copyright 2020 The gRPC Authors
   * Gives a {@link NameResolver} access to its Channel's "source" {@link android.content.Context},
  public static final Attributes.Key<Boolean> PRE_AUTH_SERVER_OVERRIDE =
   * <p>{@link UserHandle} can't reasonably be encoded in a target URI string. Instead, all {@link
   * <p>A {@link NameResolver} that discovers servers from an untrusted source like PackageManager
 * Licensed under the Apache License, Version 2.0 (the "License");
   * <p>See {@link BinderChannelBuilder#forTarget(String, android.content.Context)} for more.
   *
package io.grpc.binder;

 * you may not use this file except in compliance with the License.
   *


  public static final NameResolver.Args.Key<UserHandle> TARGET_ANDROID_USER =
   */
   */
   * BinderChannelBuilder#preAuthorizeServers(boolean)}) for a given {@link EquivalentAddressGroup}.
 *
   * The "action" part of the binding {@link Intent} that gRPC clients use by default to identify
   * address servers in another Android user using this argument.
   * <p>This argument is set automatically by {@link BinderChannelBuilder}. Any value passed to
  public static final String ACTION_BIND = "grpc.io.action.BIND";
   *
   * {@link io.grpc.ManagedChannelBuilder#setNameResolverArg} will be ignored.
  @EquivalentAddressGroup.Attr
