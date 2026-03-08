
        for (SecurityPolicy policy : securityPolicies) {
    Preconditions.checkArgument(securityPolicies.length > 0, "securityPolicies must not be empty");
        for (Signature signature : signatures) {
        }
   *
    return new SecurityPolicy() {
    Preconditions.checkNotNull(packageManager);
  }
  private static SecurityPolicy anyPackageWithUidSatisfies(
   *     signature that satisfies {@code signatureCheckFunction}.
      }
   *
          // Reject multiply-signed apks because of b/13678484
        "Rejected by device owner policy. No packages found for UID.",
  public static SecurityPolicy isProfileOwnerOnOrganizationOwnedDevice(Context applicationContext) {
  }
        String[] packages = applicationContext.getPackageManager().getPackagesForUid(uid);
   */
    String[] packages = packageManager.getPackagesForUid(uid);
      String errorMessageForNoPackages,
   */
  }
              "Rejected by permission check security policy. "
      String packageName,
            ? Status.OK
   * <p>Policies will be checked in the order that they are passed. If a policy allows access,
        return uid == MY_UID
   * <p>A client, on the other hand, should only use {@link #hasPermissions} policies that require
    };
    Preconditions.checkArgument(!requiredSignatures.isEmpty(), "requiredSignatures");
  private static boolean checkPackageSignature(
    boolean packageNameMatched = false;
    ImmutableList.Builder<byte[]> immutableListBuilder = ImmutableList.builder();
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
    }
import android.content.pm.PackageManager;
      return false;
   *
    return oneOfSignatures(packageManager, packageName, ImmutableList.of(requiredSignature));
import com.google.common.collect.ImmutableSet;
  }
   * @param permissions all permissions that the calling package needs to have
        "Rejected by profile owner on organization-owned device policy");
  public static SecurityPolicy permissionDenied(String description) {
import com.google.common.hash.Hashing;
              toReturn.getCause().addSuppressed(append.getCause());
            return checkAuth;
      @Override
          }
        pkg -> devicePolicyManager.isDeviceOwnerApp(pkg),
   *     satisfies any signature constraints return {@code true} if {@code packageName} has a
 * You may obtain a copy of the License at
      return Status.UNAUTHENTICATED.withDescription(
    Preconditions.checkArgument(securityPolicies.length > 0, "securityPolicies must not be empty");
   * <p>The gRPC framework assumes that a {@link SecurityPolicy}'s verdict for a given peer UID will
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
import com.google.errorprone.annotations.CheckReturnValue;
          "Rejected by permission check security policy. No packages found for uid");
      public Status checkAuthorization(int uid) {
  }
   * @throws NullPointerException if any of the inputs are {@code null}.
package io.grpc.binder;
   * @param packageName the package name of the allowed package.
      }
   * Creates a default {@link SecurityPolicy} that allows access only to callers with the same UID
public final class SecurityPolicies {
      PackageManager packageManager,
      if (Arrays.equals(hash, signatureHash)) {
  }
   * <p>A server using {@link #hasPermissions} must, as part of its RPC API contract, require
    Preconditions.checkNotNull(securityPolicies, "securityPolicies");
import android.content.pm.PackageInfo;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
        }
          if (!checkAuth.isOk()) {
  private static final int MY_UID = Process.myUid();
    return anyPackageWithUidSatisfies(
      Predicate<Signature> signatureCheckFunction) {
        return checkPermissions(uid, packageManager, permissions);

      if (checkPackageSignature(packageManager, pkg, requiredSignatures::contains)) {

   * requiredSignature}.

   * <p>If all policies deny access, the {@link io.grpc.Status} returned by {@code
   */
   * Creates {@link SecurityPolicy} which checks if the app is a device owner app. See {@link
      }
    Status denied = Status.PERMISSION_DENIED.withDescription(description);
import android.os.Build.VERSION;
   * persist even if the subject is later granted all required {@code permissions}.
      Preconditions.checkArgument(requiredSignatureSha256Hash.length == SHA_256_BYTES_LENGTH);
            return true;
      @Override
   * install-time permissions which cannot change.
   */
      packageNameMatched = true;
   * @throws IllegalArgumentException if {@code securityPolicies} is empty.
  }
    if (packages == null) {
   * @param securityPolicies the security policies that all must allow access.
    for (String pkg : packages) {
      }
          return true;
            packageManager.getPackageInfo(packageName, PackageManager.GET_SIGNING_CERTIFICATES);
          if (signatureCheckFunction.apply(signature)) {
        continue;

   * @throws IllegalArgumentException if {@code requiredSignatures} is empty.
          if (condition.apply(pkg)) {
  private static Status checkUidSha256Signature(
  private static boolean checkSignatureSha256HashesMatch(
    Preconditions.checkNotNull(packageName, "packageName");
  private static Status checkPermissions(
          Status checkAuth = policy.checkAuthorization(uid);
 *
    };

  public static SecurityPolicy isProfileOwner(Context applicationContext) {
   * @throws NullPointerException if any of the inputs are {@code null}.
   *
   *
      String packageName,
      ImmutableList<Signature> requiredSignatures) {
   * @throws IllegalArgumentException if {@code permissions} is empty
 * Copyright 2020 The gRPC Authors
        return denied;
  }
   * clients to request and receive all {@code permissions} before making a call. This is in line
   * Creates a {@link SecurityPolicy} which checks if the caller has all of the given permissions
   *     package.
   * using them.

 * See the License for the specific language governing permissions and
                ? packageInfo.signingInfo.getApkContentsSigners()
  /**
    PackageInfo packageInfo;
          (signature) ->
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")

            if (toReturn.getCause() != null) {

  /**

import android.content.pm.Signature;
          pkg,
      @Override
  /**
   */
      }
/** Static factory methods for creating standard security policies. */
          Arrays.copyOf(requiredSignatureSha256Hash, requiredSignatureSha256Hash.length));
    };

      ImmutableList<byte[]> requiredSignatureSha256Hashes) {
   *
          Status append = iter.next();
   *
import androidx.annotation.RequiresApi;

  private static SecurityPolicy anyOfSecurityPolicy(SecurityPolicy... securityPolicies) {
    return new SecurityPolicy() {
      public Status checkAuthorization(int uid) {
    for (String pkg : packages) {
    for (Signature requiredSignature : requiredSignaturesImmutable) {
 * limitations under the License.
   * matches {@code requiredSignatureSha256Hash}.
      Signature signature, List<byte[]> expectedSignatureSha256Hashes) {
    return false;
   */
                "Rejected by (internal-only) security policy");
        "Rejected by (SHA-256 hash signature check) security policy. Package name matched: "
   * granted. And so without special care, a {@link #hasPermissions} denial could incorrectly
        }
            packageManager, uid, packageName, requiredSignaturesHashesImmutable);
    return oneOfSignatureSha256Hash(
      PackageManager packageManager,
   *
import com.google.common.base.Preconditions;
        (DevicePolicyManager) applicationContext.getSystemService(Context.DEVICE_POLICY_SERVICE);
    return false;
    return Status.PERMISSION_DENIED.withDescription(
      }

   * @throws IllegalArgumentException if {@code securityPolicies} is empty.
    } catch (NameNotFoundException nnfe) {
   * @param packageName the package name of the allowed package.
      if (checkPackageSignature(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      PackageManager packageManager, String packageName, Collection<Signature> requiredSignatures) {
    byte[] signatureHash = getSha256Hash(signature);
  }
      }
      public Status checkAuthorization(int uid) {
      public Status checkAuthorization(int uid) {
  private static Status checkUidSignature(
        return toReturn;
   * Creates a {@link SecurityPolicy} that allows access if *any* of the specified {@code
    Preconditions.checkArgument(!requiredSignatureSha256Hashes.isEmpty());
      }

  }
    return new SecurityPolicy() {

   * first failed policy.
    try {
   * as the current process.
  public static SecurityPolicy allOf(SecurityPolicy... securityPolicies) {
   * {@code securityPolicies} allow access.
@CheckReturnValue
  public static ServerSecurityPolicy serverInternalOnly() {
    }
    DevicePolicyManager devicePolicyManager =
      }
            + packageNameMatched);

import io.grpc.ExperimentalApi;
   * organization-owned device. See {@link DevicePolicyManager}.
   * DevicePolicyManager}.
  public static SecurityPolicy hasSignatureSha256Hash(
        }
    Preconditions.checkNotNull(permissions, "permissions");
   * @param packageName the package name of the allowed package.
    }
        (DevicePolicyManager) applicationContext.getSystemService(Context.DEVICE_POLICY_SERVICE);
 * Unless required by applicable law or agreed to in writing, software
    return new SecurityPolicy() {
   * @throws NullPointerException if any of the inputs are {@code null}
        for (SecurityPolicy policy : securityPolicies) {
   * be granted or revoked by the user at any time and so using the {@link #hasPermissions} {@link
      }
                && devicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile(),
    Preconditions.checkArgument(!permissions.isEmpty(), "permissions");
  /**
        packageManager, packageName, ImmutableList.of(requiredSignatureSha256Hash));
      PackageManager packageManager,
   * checkAuthorization} will included the concatenated descriptions of the failed policies and
          }
        }
  private SecurityPolicies() {}
        Signature[] signatures =
import java.util.List;
        return checkUidSha256Signature(
  /**
              toReturn = toReturn.withCause(append.getCause());
   * Creates a {@link SecurityPolicy} that allows access if and only if *all* of the specified
    return anyOfSecurityPolicy(securityPolicies);
      List<byte[]> requiredSignatureSha256Hashes) {
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
        pkg ->
  /**
        "Rejected by profile owner policy");
   * Creates {@link SecurityPolicy} which checks if the app is a profile owner app. See {@link
   * @param requiredSignatureSha256Hashes the SHA-256 digests of the signatures of the allowed
    DevicePolicyManager devicePolicyManager =
   * @throws IllegalArgumentException if {@code requiredSignatureSha256Hash} is not of length 32.
    Preconditions.checkNotNull(packageManager, "packageManager");
   * securityPolicies} allow access.
   *
        if (packageManager.checkPermission(permission, pkg) != PackageManager.PERMISSION_GRANTED) {

    }

        while (iter.hasNext()) {
import io.grpc.Status;
    return Status.OK;
        "Rejected by device owner policy");
      }
  @SuppressWarnings("deprecation") // For PackageInfo.signatures
   * @throws IllegalArgumentException if {@code requiredSignatureSha256Hashes} is empty, or if any
        return Status.OK;
    return new SecurityPolicy() {
  /**

      String errorMessageForDenied) {
  public static SecurityPolicy internalOnly() {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
   *
      PackageManager packageManager, ImmutableSet<String> permissions) {
          Status checkAuth = policy.checkAuthorization(uid);
        for (String pkg : packages) {
      for (String permission : permissions) {
   * expectedSignatureSha256Hashes}.
            return Status.OK;
    return new ServerSecurityPolicy();

        "Rejected by signature check security policy. Package name matched: " + packageNameMatched);
        return Status.OK;
    for (byte[] requiredSignatureSha256Hash : requiredSignatureSha256Hashes) {

 *
import java.util.ArrayList;
                  + pkg
   * Checks if the signature of {@code packageName} matches one of the given signatures.
  }
  @SuppressLint("PackageManagerGetSignatures") // We only allow 1 signature.
        }
  }
   * Creates {@link SecurityPolicy} which checks if the app is a profile owner app on an
      int uid,
    return new SecurityPolicy() {
  public static SecurityPolicy oneOfSignatures(
          packageManager,
    for (String pkg : packages) {
import android.annotation.SuppressLint;
  }
            packageInfo.signingInfo.hasMultipleSigners()
   *
        "Rejected by profile owner on organization-owned device policy. No packages found for UID.",
    };
   * @param securityPolicies the security policies that will be checked.
          toReturn = toReturn.augmentDescription(append.getDescription());
import android.app.admin.DevicePolicyManager;
import java.util.Arrays;

   * @param requiredSignatures the allowed signatures of the allowed package.
 * you may not use this file except in compliance with the License.

import java.util.Iterator;
    for (byte[] hash : expectedSignatureSha256Hashes) {
  /**

      @Override
        return true;
    DevicePolicyManager devicePolicyManager =
      int uid,
/*
    return new SecurityPolicy() {
        if (packageInfo.signatures == null || packageInfo.signatures.length != 1) {
        }
  }
        packageInfo = packageManager.getPackageInfo(packageName, PackageManager.GET_SIGNATURES);
  }
  public static SecurityPolicy hasPermissions(
      PackageManager packageManager,
        return Status.PERMISSION_DENIED.withDescription(errorMessageForDenied);
        continue;
  }
        if (packageInfo.signingInfo == null) {
      if (Build.VERSION.SDK_INT >= 28) {
   * Creates {@link SecurityPolicy} which checks if the SHA-256 hash of the package signature
  }
          if (checkAuth.isOk()) {
    return allOfSecurityPolicy(securityPolicies);

 */
                && devicePolicyManager.isProfileOwnerApp(pkg)

  /**
      @Override
        }
          if (append.getCause() != null) {
          return false;
          return Status.PERMISSION_DENIED.withDescription(
        if (signatureCheckFunction.apply(packageInfo.signatures[0])) {

  }
   * Checks if the SHA-256 hash of the {@code signature} matches one of the {@code
      public Status checkAuthorization(int uid) {
          }
          "Rejected by (SHA-256 hash signature check) security policy");
      }
        "Rejected by profile owner policy. No packages found for UID.",
   */
   * with official Android guidance to request and confirm receipt of runtime permissions before
          // (See PackageManagerGetSignatures suppression above).
    }
  /** Returns SHA-256 hash of the provided signature. */
      return Status.UNAUTHENTICATED.withDescription("Rejected by signature check security policy");
        applicationContext,
  public static SecurityPolicy oneOfSignatureSha256Hash(
    };
   * SecurityPolicy} comes with certain special responsibilities.
      }
   */
  /**
      Context applicationContext,
import com.google.common.base.Predicate;
   */
  /**
    return Status.PERMISSION_DENIED.withDescription(
import android.os.Process;
  }
    };
   * @throws NullPointerException if any of the inputs are {@code null}.
        }
   *
          return false;
    };

      @Override
   * requiredSignatures}.
   * SecurityPolicy} hold all required {@code permissions} *before* making use of it. Android kills

  private static byte[] getSha256Hash(Signature signature) {
        (DevicePolicyManager) applicationContext.getSystemService(Context.DEVICE_POLICY_SERVICE);
   * @throws NullPointerException if any of the inputs are {@code null}.
        if (packages == null || packages.length == 0) {
  public static SecurityPolicy anyOf(SecurityPolicy... securityPolicies) {
      public Status checkAuthorization(int uid) {
   * @param packageName the package name of the allowed package.
   * @param requiredSignature the allowed signature of the allowed package.
          return Status.UNAUTHENTICATED.withDescription(errorMessageForNoPackages);
   * Creates {@link SecurityPolicy} which checks if the SHA-256 hash of the package signature
    if (packages == null) {
      public Status checkAuthorization(int uid) {
      }
   * not change over the lifetime of any process with that UID. But Android runtime permissions can
    Preconditions.checkNotNull(securityPolicies, "securityPolicies");
        Iterator<Status> iter = failed.iterator();
        applicationContext,
      String packageName,
    }
          failed.add(checkAuth);
    return anyPackageWithUidSatisfies(
}
   */
import android.os.Build;

  public static io.grpc.binder.SecurityPolicy isDeviceOwner(Context applicationContext) {
   * DevicePolicyManager}.
  }
      PackageManager packageManager, String packageName, byte[] requiredSignatureSha256Hash) {
  private static SecurityPolicy allOfSecurityPolicy(SecurityPolicy... securityPolicies) {
  /**
        pkg -> devicePolicyManager.isProfileOwnerApp(pkg),
import android.content.Context;

   *     of the {@code requiredSignatureSha256Hashes} are not of length 32.
    Preconditions.checkNotNull(requiredSignatureSha256Hashes);
        packageInfo =
      if (!packageName.equals(pkg)) {
      @Override
   *
                : packageInfo.signingInfo.getSigningCertificateHistory();

    Preconditions.checkNotNull(packageName);
            } else {
   * Creates a {@link SecurityPolicy} which checks if the package signature matches any of {@code
    ImmutableList<Signature> requiredSignaturesImmutable = ImmutableList.copyOf(requiredSignatures);
      if (!packageName.equals(pkg)) {
      Predicate<String> condition,

    };
      String packageName,
   * attach any additional causes as suppressed throwables. The status code will be that of the
                  + permission);
    Preconditions.checkNotNull(packageManager, "packageManager");
                  + " does not have permission "
      @Override
        Status toReturn = iter.next();
  /**
    }
      int uid, PackageManager packageManager, ImmutableSet<String> permissions) {
    return anyPackageWithUidSatisfies(
      return Status.UNAUTHENTICATED.withDescription(
            return checkAuth;
    String[] packages = packageManager.getPackagesForUid(uid);

    boolean packageNameMatched = false;
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
          }
   * an app's processes when it loses any permission but the same isn't true when a permission is
import java.util.Collection;
import com.google.common.collect.ImmutableList;
      } else {

        List<Status> failed = new ArrayList<>();
  private static final int SHA_256_BYTES_LENGTH = 32;
    Preconditions.checkNotNull(requiredSignatures, "requiredSignatures");
            VERSION.SDK_INT >= 30
  public static SecurityPolicy hasSignature(
        return Status.OK;
      Preconditions.checkNotNull(requiredSignatureSha256Hash);
      packageNameMatched = true;
      immutableListBuilder.add(
   * matches any of {@code requiredSignatureSha256Hashes}.
      Preconditions.checkNotNull(requiredSignature);
      }
   * @throws NullPointerException if any of the inputs are {@code null}.
  }
   * Creates a {@link SecurityPolicy} which checks if the package signature matches {@code
   */
   * @param packageName the package to be checked
    }

   */
 *
   * @param requiredSignatureSha256Hash the SHA-256 digest of the signature of the allowed package.
      public Status checkAuthorization(int uid) {
    if (packages == null || packages.length == 0) {
              checkSignatureSha256HashesMatch(signature, requiredSignatureSha256Hashes))) {

   * from {@code permissions}.
            }
   */
          }
    ImmutableList<byte[]> requiredSignaturesHashesImmutable = immutableListBuilder.build();
    return Hashing.sha256().hashBytes(signature.toByteArray()).asBytes();
  }
import android.content.pm.PackageManager.NameNotFoundException;
    String[] packages = packageManager.getPackagesForUid(uid);
   * @param signatureCheckFunction {@link Predicate} that takes a signature and verifies if it
        applicationContext,
        }
   * subsequent policies will not be checked.

   * <p>In particular, callers must ensure that the *subjects* of the returned {@link
    return new SecurityPolicy() {
      PackageManager packageManager, String packageName, Signature requiredSignature) {

   * @throws NullPointerException if any of the inputs are {@code null}.
        return checkUidSignature(packageManager, uid, packageName, requiredSignaturesImmutable);
            : Status.PERMISSION_DENIED.withDescription(
