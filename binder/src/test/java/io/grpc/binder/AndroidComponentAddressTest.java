import static android.content.Intent.URI_ANDROID_APP_SCHEME;
        .testEquals();
  @Test
import java.net.URISyntaxException;
                .setBindIntentFromComponent(hostComponent)
    assertThat(addr.getPackage()).isEqualTo("com.foo");
  @Test
 * you may not use this file except in compliance with the License.
  }
  public void testPostCreateIntentMutation() {
            .setAction("foo")
  @Test
import static com.google.common.truth.Truth.assertThat;
                .build(),
import com.google.common.testing.EqualsTester;
  public void testPostBuildIntentMutation() {
                    .setComponent(new ComponentName("pkg", "cls"))))
import org.junit.runner.RunWith;
  }
                    .setComponent(hostComponent)))
    new EqualsTester()
    IllegalStateException ise =
            IllegalStateException.class,
  public void testPackageFilterEquality30AndUp() {
    AndroidComponentAddress addr = AndroidComponentAddress.forContext(appContext);
  @Test
  private final ComponentName hostComponent = new ComponentName(appContext, appContext.getClass());
  @Test
  }
  }
                new Intent()
    try {
            .addCategory("another-category");
            .setData(Uri.EMPTY)
import android.os.UserHandle;
  public void testAsAndroidAppUriSdk30() throws URISyntaxException {

                new Intent().setAction("action").setComponent(new ComponentName("pkg", "cls"))))
 */
                new Intent()
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public final class AndroidComponentAddressTest {
    Intent bindIntent = new Intent().setAction("foo-action").setComponent(hostComponent);
                .build())

        AndroidComponentAddress.forRemoteComponent("com.foo", "com.foo.Service");
import androidx.test.core.app.ApplicationProvider;
            AndroidComponentAddress.forBindIntent(
  @Config(sdk = 30)
      parcel.writeInt(userId);
    AndroidComponentAddress addr =

  public void testUnequalTargetUsers() {
                .build())
  @Test
import android.net.Uri;
                new Intent(ApiConstants.ACTION_BIND).setComponent(hostComponent)),

  @Config(sdk = 29)
                    .setAction("custom-action")
                new Intent().setAction("action").setComponent(new ComponentName("pkg", "cls"))),
    AndroidComponentAddress addr = AndroidComponentAddress.forBindIntent(bindIntent);
    }
        AndroidComponentAddress.forBindIntent(
    Parcel parcel = Parcel.obtain();
import android.os.Parcel;
            AndroidComponentAddress.newBuilder()

@RunWith(RobolectricTestRunner.class)
                .setBindIntent(new Intent().setAction("custom-action").setComponent(hostComponent))
    assertThat(addr.getComponent()).isEqualTo(addrClone.getComponent());
        .testEquals();
                    .setType("some-type")
    assertThat(addr.getComponent()).isNull();
  }
 * You may obtain a copy of the License at
import static org.junit.Assert.assertThrows;
                .setPackage("com.foo")
        AndroidComponentAddress.forBindIntent(
        AndroidComponentAddress.forBindIntent(
        .addEqualityGroup(
                .setBindIntentFromComponent(hostComponent)
                .setTargetUser(newUserHandle(11))
            new Intent().setPackage("com.foo").setAction(ApiConstants.ACTION_BIND));
        assertThrows(
            AndroidComponentAddress.forBindIntent(
    // Can't test for equality because URI_ANDROID_APP_SCHEME adds a (redundant) package filter.
 *
  public void testTargetPackageNullComponentName() {
  @Test
/*
import android.content.Intent;
  public void testBuilderMissingRequired() {
  @Test
  public void testComponent() {

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(addr.asBindIntent().getAction()).isEqualTo("foo-action");
      parcel.recycle();

  private static UserHandle newUserHandle(int userId) {
  @Test
    assertThat(addr).isEqualTo(addrClone);
  @Config(sdk = 30)

            AndroidComponentAddress.forBindIntent(

            AndroidComponentAddress.newBuilder()
 * See the License for the specific language governing permissions and

        .addEqualityGroup(
  private final Context appContext = ApplicationProvider.getApplicationContext();
        .addEqualityGroup(
                new Intent().setAction("custom-action").setComponent(hostComponent)),
        AndroidComponentAddress.forBindIntent(
  }
            Intent.parseUri(addr.asAndroidAppUri(), URI_ANDROID_APP_SCHEME));

            Intent.parseUri(addr.asAndroidAppUri(), URI_ANDROID_APP_SCHEME));
      return new UserHandle(parcel);
    assertThat(addr.getAuthority()).isEqualTo(appContext.getPackageName());
            AndroidComponentAddress.forBindIntent(
  }
    new EqualsTester()
    AndroidComponentAddress addr =
  public void testEquality() {
            AndroidComponentAddress.forRemoteComponent("appy.mcappface", ".McActivity"))
            AndroidComponentAddress.forContext(appContext),
import org.robolectric.RobolectricTestRunner;

            .addCategory("some-category")
        .addEqualityGroup(
        AndroidComponentAddress.forRemoteComponent("com.foo", "com.foo.Service");
 * distributed under the License is distributed on an "AS IS" BASIS,
            AndroidComponentAddress.forComponent(hostComponent),
    AndroidComponentAddress addrClone =
        .addEqualityGroup(
import org.robolectric.annotation.Config;
    Intent bindIntent =
        .addEqualityGroup(AndroidComponentAddress.forLocalComponent(appContext, getClass()))
                .setComponent(new ComponentName("com.foo", "com.foo.BarService"))
            new Intent()
            AndroidComponentAddress.newBuilder()
        .addEqualityGroup(
                .setTargetUser(null)
  @Config(sdk = 29)
    assertThat(addr.asBindIntent().filterEquals(bindIntent)).isTrue();

    bindIntent.setAction("bar-action");
            .setType("sometype")
    Intent bindIntent = new Intent().setAction("foo-action").setComponent(hostComponent);
        .addEqualityGroup(
  public void testPackageFilterEqualityPre30() {
    } finally {
        .testEquals();
            AndroidComponentAddress.forBindIntent(
                    .setAction("action")
                .setAction(ApiConstants.ACTION_BIND));
                .build())
  }
            .setComponent(new ComponentName("pkg", "cls"))
import org.junit.Test;
 * limitations under the License.
import android.content.ComponentName;
            AndroidComponentAddress.forBindIntent(
  @Test
    AndroidComponentAddress addr =
  @Test
                    .setPackage("pkg")

        .addEqualityGroup(
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    AndroidComponentAddress addr = AndroidComponentAddress.forBindIntent(bindIntent);
  }
package io.grpc.binder;

                appContext.getPackageName(), appContext.getClass().getName()),
    assertThat(addr.getPackage()).isEqualTo("com.foo");
        .addEqualityGroup(
        AndroidComponentAddress.newBuilder().setBindIntent(bindIntent).build();
                .setTargetUser(null)

  @Test
                .setBindIntentFromComponent(hostComponent)
  public void testAsAndroidAppUriSdk29() throws URISyntaxException {
    AndroidComponentAddress addr =
  }
                .setBindIntentFromComponent(hostComponent)
            AndroidComponentAddress.newBuilder()
        new Intent()
        .testEquals();
 *
            AndroidComponentAddress.forRemoteComponent(

                .build())
 * Copyright 2020 The gRPC Authors

    assertThat(ise.getMessage()).contains("bindIntent");
            () -> AndroidComponentAddress.newBuilder().setTargetUser(newUserHandle(123)).build());

                new Intent()
        .addEqualityGroup(
    bindIntent.setAction("bar-action");
  public void testAsBindIntent() {
            AndroidComponentAddress.newBuilder()
  }
 *
  @Test
                .setTargetUser(newUserHandle(10))
            AndroidComponentAddress.forBindIntent(
  }

            AndroidComponentAddress.newBuilder()
  public void testTargetPackageNonNullComponentName() {
    assertThat(addr.getAuthority()).isEqualTo(addrClone.getAuthority());
import android.content.Context;
                .setBindIntentFromComponent(hostComponent)
                .build())
    AndroidComponentAddress addr = AndroidComponentAddress.forComponent(hostComponent);
    AndroidComponentAddress addr =
                .setTargetUser(newUserHandle(10))
                    .setComponent(new ComponentName("pkg", "cls"))))
 * Unless required by applicable law or agreed to in writing, software
                    .setAction("action")
    AndroidComponentAddress addrClone =
      parcel.setDataPosition(0);
    new EqualsTester()
}
                .setTargetUser(null)
    new EqualsTester()
  public void testAuthority() {
  @Test
    assertThat(addr.getComponent()).isSameInstanceAs(hostComponent);
                    .setPackage("pkg")
    assertThat(addr.asBindIntent().getAction()).isEqualTo("foo-action");
  }
            AndroidComponentAddress.forLocalComponent(appContext, appContext.getClass()),
