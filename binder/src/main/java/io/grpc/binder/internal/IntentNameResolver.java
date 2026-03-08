  public void start(Listener2 listener) {
    // bind to it. But all this is pointless with grpc-binder, which already goes even further by
    Set<String> categories = input.getCategories();
 * Licensed under the Apache License, Version 2.0 (the "License");
        .build();


    Intent output = new Intent();
    if (queryNeeded) {
  }
    for (ResolveInfo resolveInfo : queryResults) {
import com.google.common.util.concurrent.MoreExecutors;
        .setAddressesOrError(StatusOr.fromValue(addresses))
      // if things change rapidly. Just make a note to start a new query when this one finishes.
    filter.addAction(Intent.ACTION_PACKAGE_REMOVED);

  @Override
  @Override
import android.os.UserHandle;

      // One or more resolve() requests arrived while we were working on the last one. Just one
      // There's already a query in-flight but (2) says we need at least one more. Our sequential
    List<ResolveInfo> intentServices =
  // Returns a new Intent with the same action, data and categories as 'input'.
    // Model each matching android.app.Service as an EAG (server) with a single address.
    int flags = 0;
          // Servers discovered in PackageManager are especially untrusted. After all, any app can
      // Don't match direct-boot-unaware Services that can't presently be created. We'll query again
    // Don't bother copying package or ComponentName either, since we're about to set that.
    this.targetUserContext =
    // Ensures start()'s work runs before resolve()'s' work, and both run before shutdown()'s.
  private boolean shutdown;
  }
      queryResultFuture.addListener(this::onQueryComplete, syncContext);
    if (Build.VERSION.SDK_INT >= 24) {
import android.content.ComponentName;
  @Override
    filter.addAction(Intent.ACTION_PACKAGE_REPLACED);
    }
    checkState(queryResultFuture.isDone());
                  .setBindIntent(prototypeBindIntent) // Makes a copy.
    // not trusting addresses at all! Instead, we rely on SecurityPolicy, which won't allow a
  private final Context targetUserContext;
    Listener2 listener = checkNotNull(this.listener);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        output.addCategory(category);
import android.content.pm.ResolveInfo;
import android.os.Build;

  private static Context createContextForTargetUserOrThrow(Context context, UserHandle targetUser) {
  private final SynchronizationContext syncContext;
  private final Intent targetIntent; // Never mutated.

    return intentServices;
    return "localhost";
  private final ServiceConfigParser serviceConfigParser;
              AndroidComponentAddress.newBuilder()
    this.serviceConfigParser = args.getServiceConfigParser();
    // We can't block here in 'syncContext' so we offload PackageManager queries to an Executor.
  }
            listener.onResult2(result);
    }
      queryResultFuture = Futures.submit(this::queryPackageManager, sequentialExecutor);
    return ResolutionResult.newBuilder()
    resolve();
          // declare any intent filter it wants! Require pre-authorization so that unauthorized apps
    IntentFilter filter = new IntentFilter();
    try {
  IntentNameResolver(Intent targetIntent, Args args) {
  private void resolve() {
    targetUserContext.registerReceiver(receiver, filter);
 * distributed under the License is distributed on an "AS IS" BASIS,
        queryResultFuture, // Already isDone() so this execute()s immediately.
        checkNotNull(args.getArg(ApiConstants.SOURCE_ANDROID_CONTEXT), "SOURCE_ANDROID_CONTEXT")
import io.grpc.NameResolver;
          public void onFailure(Throwable t) {
      // results. ACTION_BOOT_COMPLETED would work too but it's delivered with lower priority.
      Attributes.newBuilder()
    // 2. At least one query-and-report-to-listener AFTER every PackageManager state change.
  private void onQueryComplete() {
    checkState(!shutdown, "Resolver is shutdown");
          .build();

 * AndroidComponentAddress} that match it by manifest intent filter.
import io.grpc.binder.AndroidComponentAddress;
  }
import android.content.BroadcastReceiver;
import io.grpc.SynchronizationContext;
  @EquivalentAddressGroup.Attr
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.ArrayList;
          @Override
import io.grpc.EquivalentAddressGroup;
    // connection to an unauthorized server UID no matter how you got there.
    return output;
/**
            listener.onResult2(
    if (!shutdown) {
    this.listener = checkNotNull(listener);
  // Accessed only on 'syncContext'.

 *
        // Empty service config means we get the default 'pick_first' load balancing policy.
      // that's when `directBootAware=false` services become visible in queryIntentServices()
    filter.addAction(Intent.ACTION_PACKAGE_CHANGED);
}
    filter.addDataScheme("package");
            .getApplicationContext();
      queryNeeded = true;
    }
  @Override
      flags |= PackageManager.MATCH_DIRECT_BOOT_AUTO;
      sequentialExecutor.execute(this::maybeUnregisterReceiver);
      }
    syncContext.throwIfNotInThisSynchronizationContext();
import java.util.List;
        targetUserContext.getPackageManager().queryIntentServices(intent, flags);
    if (intentServices == null || intentServices.isEmpty()) {
    checkState(this.listener == null, "Already started!");
package io.grpc.binder.internal;
import java.util.Set;
    filter.addAction(Intent.ACTION_PACKAGE_ADDED);
 * you may not use this file except in compliance with the License.

  }
          .set(ApiConstants.PRE_AUTH_SERVER_OVERRIDE, true)
      targetUserContext.unregisterReceiver(receiver);
    if (categories != null) {
    // But offloading complicates things a bit because other calls can arrive while we wait for the
  private void maybeUnregisterReceiver() {
    this.targetUser = args.getArg(ApiConstants.TARGET_ANDROID_USER);

      prototypeBindIntent.setComponent(
      for (String category : categories) {
      // Get off the main thread and into the correct SynchronizationContext.
    }
                    .build());
  @Nullable private Listener2 listener; // != null after start().
      throw new IllegalArgumentException(
import com.google.common.collect.ImmutableMap;
/*
          new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name));
  public String getServiceAuthority() {
    Context context =
 * limitations under the License.
    public void onReceive(Context context, Intent intent) {
    sequentialExecutor.execute(this::registerReceiver);
import static io.grpc.binder.internal.SystemApis.createContextAsUser;
      // being explicit here avoids an android.os.strictmode.ImplicitDirectBootViolation.
    // Capture non-final `listener` here while we're on 'syncContext'.
    // Avoid a spurious UnsafeIntentLaunchViolation later. Since S, Android's StrictMode is very
        .setServiceConfig(serviceConfigParser.parseServiceConfig(ImmutableMap.of()))
      shutdown = true;
  @Nullable private final UserHandle targetUser; // null means same user that hosts this process.
  @SuppressLint("UnprotectedReceiver") // All of these are protected system broadcasts.
    if (shutdown) {
        checkNotNull(args.getOffloadExecutor(), "NameResolver.Args.getOffloadExecutor()");
          .asException();
    this.targetIntent = targetIntent;
    }

  }
    }
  }
      // Clients running in direct boot mode must refresh() when the user is unlocked because
    @Override

      // follow-on query can subsume all of them.

  public void shutdown() {
          // don't even get a chance to run onCreate()/onBind().
    if (queryResultFuture == null) {
          "TARGET_ANDROID_USER NameResolver.Arg requires SDK_INT >= R and @SystemApi visibility");


      queryNeeded = false;
 * You may obtain a copy of the License at
import android.content.pm.PackageManager;
    if (receiver != null) { // NameResolver API contract appears to allow shutdown without start().
      receiver = null;
  @Nullable private ListenableFuture<ResolutionResult> queryResultFuture; // != null when querying.
          @Override
import static com.google.common.base.Preconditions.checkState;
    } catch (ReflectiveOperationException e) {
import com.google.common.util.concurrent.FutureCallback;
        },
      // Executor would be enough to ensure (1) but we also don't want a backlog of work to build up

 *
    }
                  .build(),

    // results. We keep 'listener' up-to-date with the latest state in PackageManager by doing:
    output.setAction(input.getAction());

    this.syncContext = args.getSynchronizationContext();
import android.content.IntentFilter;

    syncContext.throwIfNotInThisSynchronizationContext();
    List<EquivalentAddressGroup> addresses = new ArrayList<>();
    queryResultFuture = null;
 */
    // conservative, marking any Intent parsed from a string as suspicious and complaining when you
    }

  private final Executor sequentialExecutor;
  private static final Attributes CONSTANT_EAG_ATTRS =
  }
 * A {@link NameResolver} that resolves Android-standard "intent:" target URIs to the list of {@link
import android.annotation.SuppressLint;
                    .setAddressesOrError(StatusOr.fromStatus(Status.fromThrowable(t)))
    receiver = new PackageChangeReceiver();
          }


    this.sequentialExecutor = MoreExecutors.newSequentialExecutor(offloadExecutor);
      offloadExecutor.execute(syncContext::drain);
 *
import com.google.common.util.concurrent.ListenableFuture;
      // Must be the same as when ServiceBinding's call to bindService() returns false.
import java.util.concurrent.Executor;
  }
      // after the user is unlocked. The MATCH_DIRECT_BOOT_AUTO behavior is actually the default but
  }
    // 1. Only one query-and-report-to-listener operation at a time.
    output.setData(input.getData());
    } else {
  @Nullable private PackageChangeReceiver receiver; // != null when registered
      targetUserContext.registerReceiver(receiver, new IntentFilter(Intent.ACTION_USER_UNLOCKED));
import android.content.Intent;
    // This Executor is nominally optional but all grpc-java Channels provide it since 1.25.
import io.grpc.Attributes;
      resolve();
import io.grpc.StatusException;
  private List<ResolveInfo> queryIntentServices(Intent intent) throws StatusException {
import io.grpc.StatusOr;
  private void registerReceiver() {
  }
    checkState(receiver == null, "Already registered!");
        new FutureCallback<ResolutionResult>() {
    }
    syncContext.throwIfNotInThisSynchronizationContext();
              CONSTANT_EAG_ATTRS));
    checkState(queryResultFuture != null);
          .withDescription("Service not found for intent " + intent)

  private boolean queryNeeded;
      syncContext.executeLater(IntentNameResolver.this::resolve);
import static com.google.common.base.Preconditions.checkNotNull;

    checkState(listener != null, "Not started!");

  private final Executor offloadExecutor;

 * Copyright 2025 The gRPC Authors
import javax.annotation.Nullable;
    List<ResolveInfo> queryResults = queryIntentServices(targetIntent);

import com.google.common.util.concurrent.Futures;

final class IntentNameResolver extends NameResolver {
  }

  private ResolutionResult queryPackageManager() throws StatusException {
      return createContextAsUser(context, targetUser, /* flags= */ 0); // @SystemApi since R.
import io.grpc.Status;
 * Unless required by applicable law or agreed to in writing, software
                  .setTargetUser(targetUser)
        syncContext); // Already on 'syncContext' but addCallback() is faster than try/get/catch.
    this.offloadExecutor =
      throw Status.UNIMPLEMENTED
          new EquivalentAddressGroup(
    }
import android.content.Context;
    Futures.addCallback(
 */
  public void refresh() {
      return;
                ResolutionResult.newBuilder()
          }
          public void onSuccess(ResolutionResult result) {
        targetUser != null ? createContextForTargetUserOrThrow(context, targetUser) : context;
 * See the License for the specific language governing permissions and
  // Accessed only on `sequentialExecutor`
  private static Intent sanitize(Intent input) {
      addresses.add(
    // Don't bother copying extras and flags since AndroidComponentAddress (rightly) ignores them.
    resolve();
    }

    if (Build.VERSION.SDK_INT >= 29) {
  final class PackageChangeReceiver extends BroadcastReceiver {
    Intent prototypeBindIntent = sanitize(targetIntent);

import io.grpc.binder.ApiConstants;
    }

