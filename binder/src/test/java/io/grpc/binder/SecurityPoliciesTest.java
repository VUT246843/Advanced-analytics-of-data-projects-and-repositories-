    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
            ImmutableList.of(getSha256Hash(SIG1), getSha256Hash(SIG2)));
    assertThat(policy.checkAuthorization(MY_UID).getCode()).isEqualTo(Status.OK.getCode());
    installPackages(OTHER_UID, info);
        newBuilder()
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
        newBuilder()


  public void testIsDeviceOwner_succeedsForDeviceOwner() throws Exception {

    assertThat(policy.checkAuthorization(OTHER_UID_SAME_SIGNATURE).getCode())
  public void testOneOfSignature_failsIfAllSignaturesDoNotMatch() throws Exception {
        SecurityPolicies.hasSignatureSha256Hash(
    policy = SecurityPolicies.isProfileOwnerOnOrganizationOwnedDevice(appContext);
    PackageInfo info =
        SecurityPolicies.allOf(

    policy =
            packageManager, ImmutableSet.of(ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION));

      testOneOfSignatureSha256Hash_failsIfPackageNameDoNotMatchAndOneOfSignatureHashesMatch()
            .setPackageName(OTHER_UID_PACKAGE_NAME)
  }
    PackageInfo info2 =
  private static final Signature SIG1 = new Signature("1234");
    installPackages(OTHER_UID, info);
            .build();

    installPackages(OTHER_UID_SAME_SIGNATURE, info);

  public void testOneOfSignature_succeedsIfPackageNameAndOneOfSignaturesMatch() throws Exception {
        SecurityPolicies.hasSignatureSha256Hash(
            .setPermission(ACCESS_FINE_LOCATION, REQUESTED_PERMISSION_GRANTED)
  @Test

import android.content.Context;
            .build();



    assertThat(policy.checkAuthorization(MY_UID).getDescription()).contains("Not allowed: second");
        newBuilder()

  private static PackageInfoBuilder newBuilder() {
  public void testIsProfileOwnerOnOrgOwned_failsForProfileOwnerOnNonOrgOwned() throws Exception {

    assertThat(policy.checkAuthorization(OTHER_UID).getCode())


    return Hashing.sha256().hashBytes(signature.toByteArray()).asBytes();
  public void testOneOfSignatures_succeedsIfPackageNameAndSignaturesMatch() throws Exception {
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
        SecurityPolicies.anyOf(

  @Config(sdk = Config.OLDEST_SDK)

    // THEN UID for package that doesn't have SIG1 will not be authorized
            .setPermission(ACCESS_FINE_LOCATION, REQUESTED_PERMISSION_GRANTED)
            .setPermission(ACCESS_FINE_LOCATION, 0)

    PackageInfo info =
    PackageInfo infoSamePerms =
    installPackages(OTHER_UID, info);
  public void testAnyOf_succeedsIfAnySecurityPoliciesAllowed() throws Exception {
  }
            .setPackageName(OTHER_UID_PACKAGE_NAME)
import android.os.Process;
    assertThat(policy.checkAuthorization(MY_UID).getCode())

      throws Exception {
        packageInfo.requestedPermissionsFlags = requestedPermissionsFlags;
    installPackages(OTHER_UID, info);
  }

    private final AtomicInteger numCalls = new AtomicInteger(0);
    installPackages(OTHER_UID, info);
            packageManager,
    policy = SecurityPolicies.hasSignature(packageManager, OTHER_UID_PACKAGE_NAME, SIG2);
        SecurityPolicies.oneOfSignatureSha256Hash(
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
    shadowOf(devicePolicyManager).setOrganizationOwnedDeviceWithManagedProfile(false);
  @Test
import static com.google.common.base.Preconditions.checkState;
    }
    assertThat(policy.checkAuthorization(MY_UID).getCode())
public final class SecurityPoliciesTest {
    String[] packageNames = new String[packageInfo.length];
  public void testHasSignatureSha256Hash_succeedsIfPackageNameAndSignatureHashMatch()

    // THEN UID for package that has SIG1 but different package name will not be authorized

  @Test
        .contains(WRITE_EXTERNAL_STORAGE);
        SecurityPolicies.oneOfSignatureSha256Hash(
            .setPermission(ACCESS_FINE_LOCATION, REQUESTED_PERMISSION_GRANTED)
            new SecurityPolicy() {

    policy =
        newBuilder()

    policy = SecurityPolicies.isProfileOwnerOnOrganizationOwnedDevice(appContext);
    PackageInfo info =

      }
        SecurityPolicies.oneOfSignatures(
              }
  public void testAllOf_succeedsIfAllSecurityPoliciesAllowed() throws Exception {
    policy = SecurityPolicies.isProfileOwnerOnOrganizationOwnedDevice(appContext);
    installPackages(OTHER_UID, info);
    private Signature[] signatures;

import com.google.common.collect.ImmutableList;
    public PackageInfoBuilder setPackageName(String packageName) {
  }
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());
            appContext.getPackageName(),

            packageManager,
      PackageInfo packageInfo = new PackageInfo();
  public void

        SecurityPolicies.oneOfSignatureSha256Hash(
            packageManager, ImmutableSet.of(ACCESS_FINE_LOCATION, WRITE_EXTERNAL_STORAGE));
          throws Exception {


  public void testHasPermissions_failsIfPackageDoesNotHaveOnePermission() throws Exception {
    @Override
            .setPackageName(OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME)


  @Test

  @Test


  @Config(sdk = Config.OLDEST_SDK)

    assertThat(policy.checkAuthorization(OTHER_UID_UNKNOWN).getCode())
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
    PackageInfo info =
        .isEqualTo(Status.UNAUTHENTICATED.getCode());
            .setSignatures(new Signature("1234"))
    PackageInfo info =


        .contains(OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME);

    PackageInfo info =
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())

    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());
  public void testIsDeviceOwner_failsWhenNoPackagesForUid() throws Exception {
              public Status checkAuthorization(int uid) {

  private void installPackages(int uid, PackageInfo... packageInfo) {
    // THEN UID for package that has SIG2 will be authorized
import static org.robolectric.Shadows.shadowOf;
    policy = SecurityPolicies.permissionDenied(PERMISSION_DENIED_REASONS);
  }
    assertThat(policy.checkAuthorization(MY_UID).getDescription()).contains("Not allowed: first");
  public void testHasPermissions_failsIfPackageDoesNotHavePermissions() throws Exception {
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
import static android.content.pm.PackageInfo.REQUESTED_PERMISSION_GRANTED;
  public void testHasSignature_succeedsIfPackageNameAndSignaturesMatch() throws Exception {

      return this;

        .isEqualTo(Status.PERMISSION_DENIED.getCode());
        .isEqualTo(Status.PERMISSION_DENIED.getCode());

    policy = SecurityPolicies.isProfileOwner(appContext);

import org.junit.Before;
        .contains(ACCESS_FINE_LOCATION);
import org.robolectric.annotation.Config;
  @Test

  @Test

  private static final String OTHER_UID_PACKAGE_NAME = "other.package";
  public void testIsProfileOwner_failsWhenNoPackagesForUid() throws Exception {


      return this;
 * Copyright 2020 The gRPC Authors
      if (this.signatures != null) {
  }
    installPackages(OTHER_UID, info);
            .setPermission(ACCESS_COARSE_LOCATION, REQUESTED_PERMISSION_GRANTED)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
              @Override
  @Test
    policy =
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
import com.google.common.hash.Hashing;
    installPackages(OTHER_UID, info);

  }
  }

    assertThat(policy.checkAuthorization(MY_UID).getDescription())
  public void testIsProfileOwner_failsForNotProfileOwner() throws Exception {
    assertThat(policy.checkAuthorization(OTHER_UID_SAME_SIGNATURE).getCode())
    devicePolicyManager =

    installPackages(OTHER_UID, info);
  }
            .setPackageName(OTHER_UID_PACKAGE_NAME)
        .isEqualTo(PERMISSION_DENIED_REASONS);
    PackageInfo info =
        newBuilder()
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
            .setPackageName(OTHER_UID_PACKAGE_NAME)
            .setPermission(WRITE_EXTERNAL_STORAGE, 0)
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
  public void testAnyOf_failsIfNoSecurityPolicyIsAllowed() throws Exception {
    public PackageInfo build() {
    policy =

    // THEN UID for package that doesn't have SIG1 or SIG2 will not be authorized


    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
            .setPackageName(OTHER_UID_PACKAGE_NAME)
  public void testHasSignatureSha256Hash_failsIfSignatureHashDoesNotMatch() throws Exception {
    installPackages(MY_UID, info1);
  @Test
  private static final Signature SIG2 = new Signature("4321");

 * See the License for the specific language governing permissions and
    PackageInfo info =

  }
        packageInfo.signatures = this.signatures;
    assertThat(policy.checkAuthorization(OTHER_UID_SAME_SIGNATURE).getCode())
            .setPackageName(OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME)
      throws Exception {
  }
  }
  }
            packageManager, OTHER_UID_PACKAGE_NAME, ImmutableList.of(SIG2));
  }
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
  }
  @Test
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
            .setPermission(ACCESS_FINE_LOCATION, REQUESTED_PERMISSION_GRANTED)

    installPackages(OTHER_UID, info);

  @Test
    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())
 * limitations under the License.

  @Config(sdk = 30)
  public void testOneOfSignatureSha256Hash_succeedsIfPackageNameAndSignatureHashMatch()
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
            packageManager, OTHER_UID_PACKAGE_NAME, ImmutableList.of(getSha256Hash(SIG2)));
  }
  @Config(sdk = 29)
    PackageInfo info =
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  @Test

    policy = SecurityPolicies.hasPermissions(packageManager, ImmutableSet.of(ACCESS_FINE_LOCATION));
  public void testIsProfileOwnerOnOrgOwned_failsForSdkLevelTooLow() throws Exception {
        packageInfo.requestedPermissions = requestedPermissions;
    policy =
              @Override
    // THEN UID for package that has SIG1 but different package name will not be authorized
  public void testIsProfileOwner_succeedsForProfileOwner() throws Exception {
    }

            SecurityPolicies.internalOnly(),
      return Status.OK;
  }
  }
    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())
            .build();
    policy =
              }
    PackageInfo info =

            .setPackageName(OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME)
  @Test

        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
    PackageInfo info =
  @Test
            packageManager, OTHER_UID_PACKAGE_NAME, getSha256Hash(SIG2));
    policy =
            this.permissions.keySet().toArray(new String[this.permissions.size()]);
  @Config(sdk = 30)
 * You may obtain a copy of the License at
    policy = SecurityPolicies.hasSignature(packageManager, appContext.getPackageName(), SIG1);
  public void testIsProfileOwnerOnOrgOwned_succeedsForProfileOwnerOnOrgOwned() throws Exception {
      packageInfo.packageName = this.packageName;
      packageNames[i] = packageInfo[i].packageName;
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  @Test
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
import java.util.concurrent.atomic.AtomicInteger;
    }

    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
    shadowOf(packageManager).setPackagesForUid(uid, packageNames);
  public void testHasSignature_failsIfUidUnknown() throws Exception {
  }
    installPackages(OTHER_UID, info);
            ImmutableList.of(SIG1, new Signature("1314")));
import android.content.ComponentName;
        newBuilder()
    for (int i = 0; i < packageInfo.length; i++) {
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
      throws Exception {
    assertThat(recordingPolicy.numCalls.get()).isEqualTo(0);
        .isEqualTo(Status.PERMISSION_DENIED.getCode());

  private Context appContext;

 * you may not use this file except in compliance with the License.
package io.grpc.binder;
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());
  }

  public void testOneOfSignatureSha256Hash_failsIfPackageNameMatchAndOneOfSignatureHashesNotMatch()
            .setPackageName(OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME)
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());

    installPackages(OTHER_UID, info);
 *
import org.junit.Test;
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
    PackageInfo info =
    installPackages(OTHER_UID, info);
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
    policy = SecurityPolicies.hasSignature(packageManager, appContext.getPackageName(), SIG1);
    // THEN UID for package that has SIG2 but different package name will not be authorized
  }


    installPackages(OTHER_UID, info);
    shadowOf(devicePolicyManager).setOrganizationOwnedDeviceWithManagedProfile(true);
    shadowOf(devicePolicyManager).setDeviceOwner(new ComponentName(OTHER_UID_PACKAGE_NAME, "foo"));
  @Test
    PackageInfo info1 =
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());
    }
  @Test
            packageManager, ImmutableSet.of(ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION));
    PackageInfo infoNoPerms =
import static android.Manifest.permission.ACCESS_COARSE_LOCATION;

      throws Exception {
            .build();
            .build();
            .setPermission(WRITE_EXTERNAL_STORAGE, 0)
        SecurityPolicies.hasPermissions(

    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());

 *
    PackageInfo info =
  public void testHasPermissions_sharedUserId_succeedsIfAllPackageHavePermissions()

      return this;
  private static final int OTHER_UID = MY_UID + 1;
            packageManager, OTHER_UID_PACKAGE_NAME, getSha256Hash(SIG1));
            SecurityPolicies.permissionDenied("Not allowed SecurityPolicy"));
    packageManager = appContext.getPackageManager();
    assertThat(policy.checkAuthorization(MY_UID).getCode()).isEqualTo(Status.OK.getCode());
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
  @Test
    installPackages(OTHER_UID, info);
  }

  public void testIsProfileOwnerOnOrgOwned_failsForNotProfileOwner() throws Exception {
    PackageInfo info =
    PackageInfo info =
  public void testAllOf_failsIfOneSecurityPoliciesNotAllowed() throws Exception {
    policy = SecurityPolicies.isDeviceOwner(appContext);

            .setPermission(ACCESS_FINE_LOCATION, REQUESTED_PERMISSION_GRANTED)

            .build();
            .build();
    policy = SecurityPolicies.isDeviceOwner(appContext);
    PackageInfo info =
            .build();
@RunWith(RobolectricTestRunner.class)
 *
            .build();
  }
        newBuilder()
    }
        .isEqualTo(Status.UNAUTHENTICATED.getCode());
    assertThat(policy.checkAuthorization(MY_UID).getCode()).isEqualTo(Status.OK.getCode());


      numCalls.incrementAndGet();
    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())
    policy = SecurityPolicies.anyOf(SecurityPolicies.internalOnly(), recordingPolicy);
import static android.Manifest.permission.ACCESS_FINE_LOCATION;
    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())
            },
  }
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
    policy = SecurityPolicies.internalOnly();
            appContext.getPackageName(),
  @Config(sdk = Config.OLDEST_SDK)
  }
      return packageInfo;
      this.signatures = signatures;
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
                return Status.UNAUTHENTICATED.withDescription("Not allowed: second");
    installPackages(OTHER_UID, info);
  }


    // THEN UID for package that has SIG2 will be authorized
  @Config(sdk = Config.OLDEST_SDK)
    public Status checkAuthorization(int uid) {
  @Config(sdk = Config.OLDEST_SDK)
  private DevicePolicyManager devicePolicyManager;


    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
  }
    policy =
    policy =

import java.util.HashMap;
  }

            packageManager, OTHER_UID_PACKAGE_NAME, ImmutableList.of(SIG1, SIG2));
  }
  }
    installPackages(OTHER_UID, info);


  }
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
    PackageInfo info =
  @Test
        .contains("Not allowed SecurityPolicy");
      }

  private static final int MY_UID = Process.myUid();
            packageManager, appContext.getPackageName(), getSha256Hash(SIG1));
    policy = SecurityPolicies.hasSignature(packageManager, OTHER_UID_PACKAGE_NAME, SIG1);

      this.packageName = packageName;
    PackageInfo info =
    installPackages(OTHER_UID, info, infoNoPerms);
        String[] requestedPermissions =
        SecurityPolicies.oneOfSignatures(
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
            OTHER_UID_PACKAGE_NAME,
            .setPackageName(OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME)
    // THEN UID for package that has SIG2 will be authorized
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());




        .isEqualTo(PERMISSION_DENIED_REASONS);
import android.app.admin.DevicePolicyManager;
  private static class PackageInfoBuilder {
          requestedPermissionsFlags[i] = this.permissions.get(requestedPermissions[i]);
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
        }

    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());
    }
  @Test
  public void testIsDeviceOwner_failsForNotDeviceOwner() throws Exception {

    assertThat(policy.checkAuthorization(MY_UID).getCode())

              public Status checkAuthorization(int uid) {
    return new PackageInfoBuilder();
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
            packageManager,
import static com.google.common.truth.Truth.assertThat;
            .setPermission(ACCESS_FINE_LOCATION, REQUESTED_PERMISSION_GRANTED)
        SecurityPolicies.hasPermissions(
        SecurityPolicies.oneOfSignatures(
    @SuppressWarnings("deprecation") // 'signatures': We don't yet support signing cert rotation.
            ImmutableList.of(getSha256Hash(SIG1), getSha256Hash(SIG2)));
  @Test
import android.content.pm.PackageManager;
            new SecurityPolicy() {
    policy =
    shadowOf(devicePolicyManager).setProfileOwner(new ComponentName(OTHER_UID_PACKAGE_NAME, "foo"));
    // THEN UID for package that has SIG2 will be authorized
  }

    public PackageInfoBuilder setSignatures(Signature... signatures) {

  }
    policy = SecurityPolicies.isProfileOwner(appContext);
  @Test
  public void setUp() {
  }
        (DevicePolicyManager) appContext.getSystemService(Context.DEVICE_POLICY_SERVICE);
    policy = SecurityPolicies.isDeviceOwner(appContext);
import com.google.common.collect.ImmutableSet;
import android.content.pm.PackageInfo;

    policy =


  private PackageManager packageManager;
  @Test
            .setPermission(ACCESS_COARSE_LOCATION, REQUESTED_PERMISSION_GRANTED)
    PackageInfo info =


        SecurityPolicies.hasPermissions(
    installPackages(OTHER_UID, info);
  public void testHasPermissions_succeedsIfPackageHasPermissions() throws Exception {
    PackageInfo info =

}
        newBuilder()
    policy = SecurityPolicies.allOf(SecurityPolicies.internalOnly());
  }
  public void testHasSignatureSha256Hash_failsIfPackageNameDoesNotMatch() throws Exception {
    policy =
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  }
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
        SecurityPolicies.hasSignatureSha256Hash(
    appContext = ApplicationProvider.getApplicationContext();
    policy =
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
            .setPermission(ACCESS_COARSE_LOCATION, REQUESTED_PERMISSION_GRANTED)

            .setPackageName(OTHER_UID_PACKAGE_NAME)
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
    installPackages(OTHER_UID, info);
  private static final String OTHER_UID_SAME_SIGNATURE_PACKAGE_NAME = "other.package.samesignature";
      this.permissions.put(permissionName, permissionFlag);
        newBuilder().setPackageName(appContext.getPackageName()).setSignatures(SIG1).build();

  public void testInternalOnly() throws Exception {
            .setSignatures(SIG1)
 * distributed under the License is distributed on an "AS IS" BASIS,
import androidx.test.core.app.ApplicationProvider;
import org.robolectric.RobolectricTestRunner;
  private static final class RecordingPolicy extends SecurityPolicy {

        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  private static final int OTHER_UID_SAME_SIGNATURE = MY_UID + 2;

    assertThat(policy.checkAuthorization(MY_UID).getDescription())
    private String packageName;

        .isEqualTo(Status.PERMISSION_DENIED.getCode());
    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())
        .isEqualTo(Status.UNAUTHENTICATED.getCode());
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
    installPackages(OTHER_UID_SAME_SIGNATURE, info2);


    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())

            });

        SecurityPolicies.hasPermissions(packageManager, ImmutableSet.of(WRITE_EXTERNAL_STORAGE));
        SecurityPolicies.oneOfSignatureSha256Hash(
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());


            .setPermission(WRITE_EXTERNAL_STORAGE, 0)
  @SuppressWarnings("deprecation")
    // THEN UID for package that has SIG2 will be authorized

        int[] requestedPermissionsFlags = new int[requestedPermissions.length];
  public void testHasSignature_failsIfPackageNameDoesNotMatch() throws Exception {
    policy =
      if (!this.permissions.isEmpty()) {
        .contains(WRITE_EXTERNAL_STORAGE);
    installPackages(OTHER_UID, info);
/*
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
        for (int i = 0; i < requestedPermissions.length; i++) {
  @Test
            .setPermission(ACCESS_COARSE_LOCATION, REQUESTED_PERMISSION_GRANTED)
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();

    PackageInfo info =
      throws Exception {
import io.grpc.Status;
  private static final int OTHER_UID_UNKNOWN = MY_UID + 4;
  @Test
  @Test
    // THEN UID for package that has SIG2 will be authorized
  @Test
  @Test
        newBuilder()

      shadowOf(packageManager).installPackage(packageInfo[i]);
                return Status.PERMISSION_DENIED.withDescription("Not allowed: first");
            .build();
  @Test
    shadowOf(devicePolicyManager).setProfileOwner(new ComponentName(OTHER_UID_PACKAGE_NAME, "foo"));

  @Before
  public void testHasPermissions_sharedUserId_failsIfOnePackageHasNoPermissions() throws Exception {
  @Test
import org.junit.runner.RunWith;
  }

    installPackages(OTHER_UID, info);
    installPackages(OTHER_UID_SAME_SIGNATURE, info);
        newBuilder()
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());

    PackageInfo info =
    policy = SecurityPolicies.isProfileOwner(appContext);
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
            ImmutableList.of(getSha256Hash(SIG1), getSha256Hash(SIG2)));
    installPackages(OTHER_UID, info, infoSamePerms);

    PackageInfo info =
  public void testHasSignature_failsIfSignatureDoesNotMatch() throws Exception {
    assertThat(policy.checkAuthorization(OTHER_UID).getCode()).isEqualTo(Status.OK.getCode());
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
  @Test
        .contains(OTHER_UID_PACKAGE_NAME);
 * Unless required by applicable law or agreed to in writing, software
            .build();
  }

    public PackageInfoBuilder setPermission(String permissionName, int permissionFlag) {
  @Test

      checkState(this.packageName != null, "packageName is a mandatory field");
  @Test
    shadowOf(devicePolicyManager).setProfileOwner(new ComponentName(OTHER_UID_PACKAGE_NAME, "foo"));

        .isEqualTo(Status.PERMISSION_DENIED.getCode());
            .setSignatures(SIG1)
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
  @Test

    // THEN UID for package that has SIG1 but different package name will not be authorized
  private static final String PERMISSION_DENIED_REASONS = "some reasons";

  @Test
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
    PackageInfo info =
 * Licensed under the Apache License, Version 2.0 (the "License");
    policy = SecurityPolicies.isProfileOwnerOnOrganizationOwnedDevice(appContext);

    PackageInfo info =

    assertThat(policy.checkAuthorization(OTHER_UID).getDescription())
  public void testIsProfileOwnerOnOrgOwned_failsWhenNoPackagesForUid() throws Exception {
    // THEN UID for package that doesn't have SIG1 will not be authorized
    policy = SecurityPolicies.isProfileOwner(appContext);
  private SecurityPolicy policy;
  }
    assertThat(policy.checkAuthorization(OTHER_UID).getCode())
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
  }


  }
import android.content.pm.Signature;
            .setPermission(ACCESS_COARSE_LOCATION, REQUESTED_PERMISSION_GRANTED)

        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
        .isEqualTo(Status.UNAUTHENTICATED.getCode());

    RecordingPolicy recordingPolicy = new RecordingPolicy();
    policy =
        newBuilder().setPackageName(OTHER_UID_PACKAGE_NAME).setSignatures(SIG2).build();
    policy =

        .contains(OTHER_UID_PACKAGE_NAME);

  }

            packageManager,
  private static byte[] getSha256Hash(Signature signature) {

  public void testPermissionDenied() throws Exception {

            appContext.getPackageName(),

  public void testOneOfSignatureSha256Hash_succeedsIfPackageNameAndOneOfSignatureHashesMatch()
        newBuilder()
            .setSignatures(SIG1)

    private final HashMap<String, Integer> permissions = new HashMap<>();

