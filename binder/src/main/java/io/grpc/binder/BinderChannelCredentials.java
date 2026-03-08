import android.content.ComponentName;

 * See the License for the specific language governing permissions and
    return new BinderChannelCredentials(null);
  public ChannelCredentials withoutBearerTokens() {

  public ComponentName getDevicePolicyAdminComponentName() {
}
   */
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
/** Additional arbitrary arguments to establish a Android binder connection channel. */
    return this;
package io.grpc.binder;
   */
   */
   * @param devicePolicyAdminComponentName the admin component to be specified with
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ChannelCredentials;
 *
  }
import javax.annotation.Nullable;
  private BinderChannelCredentials(@Nullable ComponentName devicePolicyAdminComponentName) {
  @RequiresApi(26)
    return new BinderChannelCredentials(devicePolicyAdminComponentName);
   * Creates a BinderChannelCredentials to be used with DevicePolicyManager API.
  @Nullable private final ComponentName devicePolicyAdminComponentName;
  /**
 * Copyright 2022 The gRPC Authors
 * limitations under the License.
public final class BinderChannelCredentials extends ChannelCredentials {
   * @return a BinderChannelCredentials
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
   * Returns the admin component to be specified with DevicePolicyManager
import androidx.annotation.RequiresApi;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/10173")
/*
 * you may not use this file except in compliance with the License.
  }
    return devicePolicyAdminComponentName;
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
   * bindDeviceAdminServiceAsUser API.
  }
 */

import io.grpc.ExperimentalApi;
 * You may obtain a copy of the License at


   * @return a BinderChannelCredentials

  }
   *
   *     DevicePolicyManager.bindDeviceAdminServiceAsUser API.


  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
    this.devicePolicyAdminComponentName = devicePolicyAdminComponentName;
  public static BinderChannelCredentials forDefault() {
      ComponentName devicePolicyAdminComponentName) {

   * Creates the default BinderChannelCredentials.
 *
   *
  public static BinderChannelCredentials forDevicePolicyAdmin(
  @Nullable
 *
