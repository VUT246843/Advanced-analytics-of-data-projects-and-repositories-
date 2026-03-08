
      assertThat(gotBoundEvent).isFalse();

      this.bindServiceFlags = bindServiceFlags;
          "Interrupted exception when we shouldn't have been able to wait.", inte);
  @Test
    assertThat(binding.isSourceContextCleared()).isFalse();
 * Copyright 2020 The gRPC Authors
import org.robolectric.annotation.Config;
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.UNAVAILABLE);
import io.grpc.Status.Code;
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.CANCELLED);
  @Config(sdk = 30)
    binding.bind();
 * you may not use this file except in compliance with the License.
import android.os.UserHandle;
    }
      fail("Lock held on binding");
    return userHandle;
    shadowApplication = shadowOf(appContext);
    shadowApplication.setThrowInBindService(securityException);
  }
    binding.bind();

    private Observer observer;
    assertThat(binding.isSourceContextCleared()).isTrue();
  }
    assertThat(binding.isSourceContextCleared()).isTrue();
    shadowOf(getMainLooper()).idle();
  @Test
  public void testBindReturnsNull() throws Exception {
    shadowOf(appContext.getPackageManager()).addOrUpdateService(serviceInfo);
    allowBindDeviceAdminForUser(appContext, adminComponent, user10);
  }

    userParcel.recycle();
    shadowOf(getMainLooper()).idle();
  public void setUp() {
    assertThat(observer.gotUnboundEvent).isTrue();
package io.grpc.binder.internal;
    binding =
      assertNoLockHeld();
import io.grpc.binder.internal.Bindable.Observer;
import org.robolectric.shadows.ShadowApplication;
    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
    assertThat(observer.gotBoundEvent).isFalse(); // We won't have had time to get the binder.
  }
    assertThat(observer.gotBoundEvent).isFalse();
    binding = newBuilder().setTargetComponent(serviceComponent).build();
    shadowOf(getMainLooper()).idle();
import static org.junit.Assert.fail;



    binding.bind();
    shadowOf(getMainLooper()).idle();
    assertThat(observer.gotUnboundEvent).isTrue();
  @Test
  public void testBindServiceAsUser_returnsErrorWhenSdkBelowR() {
  }
        newBuilder()
      this.bindIntent.setAction(bindAction);
    assertThat(serviceInfo.packageName).isEqualTo(serviceComponent.getPackageName());


    binding.bind();
  /** Generate UserHandles the hard way. */
  @Test
    binding.bind();
  @Mock IBinder mockBinder;
import org.mockito.junit.MockitoRule;
    assertThat(observer.gotUnboundEvent).isTrue();
      return this;
    }
    shadowOf(appContext.getPackageManager()).addOrUpdateService(serviceInfo);
    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
        .isEqualTo("Device policy admin binding requires Android R+");
import static com.google.common.truth.Truth.assertThat;
    UserHandle userHandle = generateUserHandle(/* userId= */ 12345);
    binding.unbind();
 * You may obtain a copy of the License at

  public void testBindDisconnect() throws Exception {
    assertThat(serviceInfo.name).isEqualTo(serviceComponent.getClassName());
    assertThat(resolvedServiceInfo.processName).isEqualTo(serviceInfo.processName);

  @Test
    }
    shadowOf(getMainLooper()).idle();
 *

    binding =
      this.binder = binder;
  private class TestObserver implements Bindable.Observer {
    assertThat(binding.isSourceContextCleared()).isTrue();
    shadowApplication.getBoundServiceConnections().get(0).onNullBinding(serviceComponent);
import javax.annotation.Nullable;
    public Status unboundReason;
  @Config(sdk = 33)
  }
    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();

    assertThat(observer.gotBoundEvent).isFalse();
import org.mockito.junit.MockitoJUnit;

  public void testResolveWithUnsupportedTargetUserHandle() throws Exception {
  @Test
    shadowApplication.getBoundServiceConnections().get(0).onServiceDisconnected(serviceComponent);
  }
    binding.unbind();
    shadowApplication.getBoundServiceConnections().get(0).onNullBinding(serviceComponent);

  @Test
import android.app.Application;
    binding = newBuilder().setBindingAction("foo").build();
        .setSourceContext(appContext)
/*
    assertThat(observer.gotBoundEvent).isFalse();
    assertThat(observer.unboundReason.getCause()).isEqualTo(securityException);
    binding.bind();
      return new ServiceBinding(
    binding.bind();

  public void testBindSecurityException() throws Exception {
  public void testBindReturnsNullQuickly() throws Exception {

    assertThat(binding.isSourceContextCleared()).isTrue();
    shadowOf(appContext.getPackageManager()).removeService(serviceComponent);
    assertThat(observer.gotUnboundEvent).isFalse();
    assertThat(observer.gotBoundEvent).isTrue();
    serviceInfo.processName = "x"; // ServiceInfo has no equals() so look for one distinctive field.

  @Test
import io.grpc.binder.BinderChannelCredentials;

    } catch (InterruptedException inte) {
  @Test
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.UNAVAILABLE);
  @Test

    StatusException statusException = assertThrows(StatusException.class, binding::resolve);

import static android.os.Looper.getMainLooper;
    assertThat(binding.isSourceContextCleared()).isFalse();
    }
import android.os.Parcel;
    private Context sourceContext;

  @Config(sdk = 30)
  @Test
            .setTargetComponent(doesNotExistService)
    binding = newBuilder().setTargetUserHandle(userHandle).build();
    binding = newBuilder().setTargetUserHandle(userHandle).build();
  }
  @Config(sdk = 28)
          targetUserHandle,

        .setObserver(observer);
        BinderChannelCredentials channelCredentials) {

    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
    binding.unbind();
            .setChannelCredentials(BinderChannelCredentials.forDevicePolicyAdmin(adminComponent))

    assertThat(observer.gotBoundEvent).isTrue();
          bindServiceFlags,
  @Config(sdk = 29)
    shadowApplication.declareComponentUnbindable(serviceComponent);
    shadowOf(getMainLooper()).idle();
    } catch (IllegalMonitorStateException ime) {
    public void onBound(IBinder binder) {

  }
  }

    assertThat(statusException.getStatus().getDescription()).contains("does.not.exist");
  public void testResolveNonExistentServiceWithTargetUserThrows() throws Exception {
    shadowOf(getMainLooper()).idle();
    shadowOf(getMainLooper()).idle();
  }
  }
    shadowOf(getMainLooper()).idle();
    binding.bind();
    // Robolectric just ignores the user arg to resolveServiceAsUser() so this is all we can do.
            .build();
    assertThat(observer.gotBoundEvent).isTrue();
 *

    allowBindDeviceAdminForUser(appContext, adminComponent, user0);
    assertThat(statusException.getStatus().getDescription()).contains("SDK_INT >= R");
            .setTargetUserHandle(generateUserHandle(/* userId= */ 12345))
import org.junit.Before;
    }
    assertThat(statusException.getStatus().getDescription()).contains("does.not.exist");
    assertThat(binding.isSourceContextCleared()).isTrue();
    // The internal context is cleared. Try using the object to make sure it doesn't NPE.

    ComponentName doesNotExistService = new ComponentName("does.not.exist", "NoService");
        newBuilder()

    public ServiceBindingBuilder setTargetComponent(ComponentName targetComponent) {
  private ServiceBinding binding;
    }
  }
import android.content.Context;
    assertThat(observer.gotBoundEvent).isFalse();
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
import android.os.Build;
    userParcel.writeInt(userId);
    shadowOf(appContext.getPackageManager()).addOrUpdateService(serviceInfo);
    ComponentName adminComponent = new ComponentName(appContext, "DevicePolicyAdmin");

    assertThat(observer.gotUnboundEvent).isTrue();
  private Application appContext;
    UserHandle userHandle = new UserHandle(userParcel);
    shadowOf(getMainLooper()).idle();

    shadowOf(getMainLooper()).idle();
    assertThat(statusException.getStatus().getDescription()).contains("12345");


  public void testBind() throws Exception {
}


    assertThat(observer.gotUnboundEvent).isFalse();
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.UNIMPLEMENTED);
  @Config(sdk = 28)

  public void testBindDisconnectQuickly() throws Exception {
    assertThat(binding.isSourceContextCleared()).isTrue();
import org.junit.runner.RunWith;
          bindIntent,
  public void testResolveNonExistentServiceThrows() throws Exception {
      return this;
      // Expected.
    assertThat(observer.gotUnboundEvent).isTrue();
    UserHandle userHandle = generateUserHandle(/* userId= */ 12345);
    assertThat(se.getStatus().getCode()).isEqualTo(Code.UNIMPLEMENTED);
            .build();

    shadowApplication.setUnbindServiceCallsOnServiceDisconnected(false);
    binding.bind();
    ServiceInfo serviceInfo = binding.getConnectedServiceInfo();
  private ServiceInfo serviceInfo = new ServiceInfo();
      unboundReason = reason;
    assertThat(binding.isSourceContextCleared()).isTrue();
    try {
    @Nullable private UserHandle targetUserHandle = null;
public final class ServiceBindingTest {

  public void testResolve() throws Exception {

          observer);

    public ServiceBinding build() {
    private int bindServiceFlags;
    public ServiceBindingBuilder setSourceContext(Context sourceContext) {
    shadowOf(getMainLooper()).idle();
    assertThat(Build.VERSION.SDK_INT).isEqualTo(Build.VERSION_CODES.R);
    shadowOf(devicePolicyManager).setDeviceOwner(admin);
    userParcel.setDataPosition(0);
      this.observer = observer;
    binding.bind();
    private BinderChannelCredentials channelCredentials = BinderChannelCredentials.forDefault();
            .setTargetUserHandle(user0)
  public void testDevicePolicyBlind_returnsErrorWhenSdkBelowR() {
    @Override
    assertThat(observer.gotUnboundEvent).isTrue();
    assertThat(observer.gotBoundEvent).isFalse();
import org.junit.Test;
  public void testGetConnectedServiceInfoThrows() throws Exception {
    assertThat(observer.gotBoundEvent).isFalse(); // We won't have had a chance to get the binder.
  }
  private ShadowApplication shadowApplication;

    assertThat(observer.gotBoundEvent).isTrue();
          channelCredentials,
            .setTargetComponent(serviceComponent)
import io.grpc.StatusException;
    assertThat(observer.unboundReason.getDescription())
  }

    UserHandle user0 = generateUserHandle(/* userId= */ 0);
  }
    assertThat(shadowApplication.getBoundServiceConnections()).isNotEmpty();

    assertThat(observer.gotUnboundEvent).isTrue();
    binding.bind();
  @Config(sdk = 33)
    assertThat(observer.gotUnboundEvent).isTrue();
    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
    assertThat(binding.isSourceContextCleared()).isTrue();

    binding.bind();
      binding.wait(1);
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.CANCELLED);
  }
  @Config(sdk = {28}) // For onNullBinding.
  @Test
  private void assertNoLockHeld() {
    shadowOf(getMainLooper()).idle();
    assertThat(observer.unboundReason).isNull();
  public void testBindingIntent() throws Exception {
    }
  @Test
    assertThat(statusException.getStatus().getCode()).isEqualTo(Code.INTERNAL);
  }

    }
    shadowOf(getMainLooper()).idle();
  public void testBindFailure() throws Exception {
    assertThat(observer.unboundReason.getDescription())
  }
      gotUnboundEvent = true;
    binding = newBuilder().setTargetUserHandle(generateUserHandle(/* userId= */ 0)).build();
    binding =
      throw new AssertionError(
        newBuilder()
          sourceContext,
  @Before
        .isEqualTo("Cross user Channel requires Android R+");
          ContextCompat.getMainExecutor(sourceContext),

  }
  @Test
    appContext = ApplicationProvider.getApplicationContext();

    public IBinder binder;
    DevicePolicyManager devicePolicyManager = context.getSystemService(DevicePolicyManager.class);
    assertThat(serviceInfo.packageName).isEqualTo(serviceComponent.getPackageName());
  public void testGetConnectedServiceInfo() throws Exception {
    binding.unbind();
    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
    assertThat(binding.isSourceContextCleared()).isFalse();


  public void testUnbindBind() throws Exception {

    binding.bind();
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.INTERNAL);
    StatusException se = assertThrows(StatusException.class, binding::getConnectedServiceInfo);
  }
      assertNoLockHeld();
    public void onUnbound(Status reason) {
    return new ServiceBindingBuilder()
    // Because unbinding happened so quickly, we won't have gotten the bind event.
    shadowOf(getMainLooper()).idle();
    shadowApplication.setBindServiceCallsOnServiceConnectedDirectly(false);
            .build();
    assertThat(statusException.getStatus().getCode()).isEqualTo(Code.UNIMPLEMENTED);
    assertThat(observer.gotUnboundEvent).isFalse();
        new Intent("foo").setComponent(serviceComponent), serviceComponent, mockBinder);
    assertThat(observer.gotUnboundEvent).isFalse();
  private ServiceBindingBuilder newBuilder() {
    StatusException statusException = assertThrows(StatusException.class, binding::resolve);
    public ServiceBindingBuilder setChannelCredentials(
    assertThat(observer.gotBoundEvent).isTrue();
    binding.bind();
    shadowOf(getMainLooper()).idle();
    assertThat(observer.binder).isSameInstanceAs(mockBinder);
    binding = newBuilder().setTargetUserHandle(generateUserHandle(/* userId= */ 0)).build();
import java.util.Arrays;
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.PERMISSION_DENIED);
@RunWith(RobolectricTestRunner.class)
    assertThat(shadowApplication.getBoundServiceConnections()).isNotEmpty();
    shadowOf(devicePolicyManager).setBindDeviceAdminTargetUsers(Arrays.asList(user));
 * distributed under the License is distributed on an "AS IS" BASIS,

  @Test
      assertThat(gotUnboundEvent).isFalse();
  }

 */

  private ComponentName serviceComponent;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import android.content.Intent;
      Context context, ComponentName admin, UserHandle user) {
            .setTargetUserHandle(user10)
  @Rule public MockitoRule mocks = MockitoJUnit.rule();
      return this;
    SecurityException securityException = new SecurityException();

    assertThat(observer.binder).isSameInstanceAs(mockBinder);
        .setFlags(BIND_AUTO_CREATE)
            .setChannelCredentials(BinderChannelCredentials.forDevicePolicyAdmin(adminComponent))
  }
  @Test
    public boolean gotBoundEvent;
    binding.bind();
  public void testBindUnbind() throws Exception {
  }

    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
        .setTargetComponent(serviceComponent)
  }
    public ServiceBindingBuilder setTargetUserHandle(UserHandle targetUserHandle) {



    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.CANCELLED);
  }
  public void testBindUnbindQuickly() throws Exception {
    assertThat(binding.isSourceContextCleared()).isFalse();
 * limitations under the License.
    binding = newBuilder().setTargetUserHandle(generateUserHandle(/* userId= */ 0)).build();
  }
    assertThat(resolvedServiceInfo.processName).isEqualTo(serviceInfo.processName);
import org.junit.Rule;
      this.targetUserHandle = targetUserHandle;
  private static UserHandle generateUserHandle(int userId) {
    assertThat(binding.isSourceContextCleared()).isTrue();
    shadowApplication.setComponentNameAndServiceForBindService(serviceComponent, mockBinder);

    public boolean gotUnboundEvent;
    ComponentName doesNotExistService = new ComponentName("does.not.exist", "NoService");
    assertThat(observer.gotBoundEvent).isTrue();
import static android.content.Context.BIND_AUTO_CREATE;
    shadowApplication.setComponentNameAndServiceForBindServiceForIntent(
    ServiceInfo serviceInfo = binding.getConnectedServiceInfo();
    binding = newBuilder().build();
  }
    assertThat(observer.gotBoundEvent).isTrue();
import androidx.test.core.app.ApplicationProvider;

    binding.bind();
import android.app.admin.DevicePolicyManager;
  @Test
      return this;
import static org.robolectric.Shadows.shadowOf;
 * Unless required by applicable law or agreed to in writing, software
  public void testUnbind() throws Exception {
import org.mockito.Mock;
  public void testBindWithDeviceAdmin() throws Exception {
    }
    private Intent bindIntent = new Intent();
  }
    public ServiceBindingBuilder setObserver(Observer observer) {
    StatusException statusException = assertThrows(StatusException.class, binding::resolve);
    binding = newBuilder().setTargetComponent(serviceComponent).build();
    serviceInfo.processName = "x"; // ServiceInfo has no equals() so look for one distinctive field.
import android.content.pm.ServiceInfo;
    assertThat(shadowApplication.getBoundServiceConnections()).isNotEmpty();
    assertThat(observer.binder).isSameInstanceAs(mockBinder);
      this.bindIntent.setComponent(targetComponent);
      this.channelCredentials = channelCredentials;
    binding = newBuilder().setTargetComponent(doesNotExistService).build();
  @Test
    shadowOf(getMainLooper()).idle();
    assertThat(statusException.getStatus().getCode()).isEqualTo(Code.UNIMPLEMENTED);
    public ServiceBindingBuilder setFlags(int bindServiceFlags) {
    shadowOf(getMainLooper()).idle();

    assertThat(shadowApplication.getBoundServiceConnections()).isNotEmpty();
 *
    assertThat(binding.isSourceContextCleared()).isTrue();
  @Test
  }
    binding.unbind();

    shadowOf(getMainLooper()).idle();
    serviceInfo.packageName = serviceComponent.getPackageName();
  @Test
  private TestObserver observer;
    @Override
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.UNIMPLEMENTED);
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.CANCELLED);

  }
    }

  public void testResolveWithTargetUserHandle() throws Exception {
import android.os.IBinder;
  @Test

    binding.unbind();
  public void testCallsAfterUnbindDontCrash() throws Exception {
  @Config(sdk = 30)
  public void testBindService_doesNotThrowInternalErrorWhenSdkAtLeastR() {
import io.grpc.Status;
  private static void allowBindDeviceAdminForUser(
      return this;
    serviceComponent = new ComponentName("DUMMY", "SERVICE");

  @Config(sdk = {28}) // For onNullBinding.
  public void testBindWithTargetUserHandle() throws Exception {
    assertThat(observer.gotBoundEvent).isFalse();
    binding.bind();

import org.robolectric.RobolectricTestRunner;
    shadowApplication.getBoundServiceConnections().get(0).onServiceDisconnected(serviceComponent);
    shadowOf(getMainLooper()).idle();
 *     http://www.apache.org/licenses/LICENSE-2.0
    ComponentName adminComponent = new ComponentName(appContext, "DevicePolicyAdmin");
    assertThat(observer.gotUnboundEvent).isTrue();
  @Test
 * See the License for the specific language governing permissions and
    shadowOf(getMainLooper()).idle();
    UserHandle user10 = generateUserHandle(/* userId= */ 10);
  }
import static org.junit.Assert.assertThrows;

    ServiceInfo resolvedServiceInfo = binding.resolve();

      gotBoundEvent = true;
      return this;

    binding.bind();
    shadowOf(getMainLooper()).idle();
  }
    assertThat(observer.gotUnboundEvent).isTrue();
    Parcel userParcel = Parcel.obtain();
    assertThat(serviceInfo.name).isEqualTo(serviceComponent.getClassName());
import android.content.ComponentName;
    assertThat(observer.binder).isSameInstanceAs(mockBinder);
  private static class ServiceBindingBuilder {
    shadowOf(getMainLooper()).idle();
  @Test
    ServiceInfo resolvedServiceInfo = binding.resolve();

    serviceInfo.name = serviceComponent.getClassName();
    shadowOf(getMainLooper()).idle();
      return this;
    shadowOf(getMainLooper()).idle();
  public void testInitialState() throws Exception {
    // Don't call onServiceDisconnected() upon unbindService(), just like the real Android doesn't.
    assertThat(binding.isSourceContextCleared()).isTrue();
    assertThat(observer.gotBoundEvent).isTrue();
    shadowOf(getMainLooper()).idle();
      this.sourceContext = sourceContext;
    observer = new TestObserver();
import androidx.core.content.ContextCompat;

    }

  @Test
    binding.bind();
    shadowOf(getMainLooper()).idle();
  @Test
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.INTERNAL);
    shadowApplication.setComponentNameAndServiceForBindService(null, null);
    public ServiceBindingBuilder setBindingAction(String bindAction) {
    assertThat(observer.unboundReason.getCode()).isEqualTo(Code.UNIMPLEMENTED);
    assertThat(shadowApplication.getBoundServiceConnections()).isEmpty();
