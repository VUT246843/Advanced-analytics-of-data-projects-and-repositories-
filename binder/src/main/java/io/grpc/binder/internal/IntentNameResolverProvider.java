  }
  @Override
  @Override
import io.grpc.NameResolverProvider;
import static android.content.Intent.URI_INTENT_SCHEME;
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
  }
  @Override
import java.util.Objects;
  }
  @Override
      return null;
  @Override
import io.grpc.binder.AndroidComponentAddress;
import io.grpc.Uri;
    return true;
      return new IntentNameResolver(parseUriArg(targetUri.toString()), args);
 *
      return null;
  public boolean isAvailable() {
  private static Intent parseUriArg(String targetUri) {
import com.google.common.collect.ImmutableSet;
import io.grpc.NameResolver.Args;
  @Nullable


import java.net.URISyntaxException;
 * them to the list of {@link AndroidComponentAddress} that match by manifest intent filter.

    return ANDROID_INTENT_SCHEME;
/*
    try {
    if (Objects.equals(targetUri.getScheme(), ANDROID_INTENT_SCHEME)) {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.net.SocketAddress;
import java.net.URI;

    }
    } catch (URISyntaxException e) {
import javax.annotation.Nullable;
  }
    } else {
    return 3; // Lower than DNS so we don't accidentally become the default scheme for a registry.
      return Intent.parseUri(targetUri, URI_INTENT_SCHEME);
  public NameResolver newNameResolver(URI targetUri, final Args args) {
 */
import io.grpc.NameResolver;


  public int priority() {
package io.grpc.binder.internal;
    return ImmutableSet.of(AndroidComponentAddress.class);

 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  }
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0

  public ImmutableSet<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
      return new IntentNameResolver(parseUriArg(targetUri.toString()), args);

 * you may not use this file except in compliance with the License.
    } else {
public final class IntentNameResolverProvider extends NameResolverProvider {
 *
 * Copyright 2025 The gRPC Authors
 * A {@link NameResolverProvider} that handles Android-standard "intent:" target URIs, resolving
 */
  }
 * limitations under the License.
  @Override
  public String getDefaultScheme() {
  @Nullable
}
  static final String ANDROID_INTENT_SCHEME = "intent";
      throw new IllegalArgumentException(e);
import android.content.Intent;
 * Unless required by applicable law or agreed to in writing, software
    }
 * See the License for the specific language governing permissions and
  public NameResolver newNameResolver(Uri targetUri, final Args args) {
  }


    if (Objects.equals(targetUri.getScheme(), ANDROID_INTENT_SCHEME)) {
