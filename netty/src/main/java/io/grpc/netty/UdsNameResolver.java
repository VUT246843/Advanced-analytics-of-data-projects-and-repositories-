  public String getServiceAuthority() {

 */
  public void shutdown() {}
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override

    this.listener = checkNotNull(listener, "listener");
    List<EquivalentAddressGroup> servers = new ArrayList<>(1);
 *


  /**
    resolve();
  @Override
import static com.google.common.base.Strings.isNullOrEmpty;
  private final String authority;
 * You may obtain a copy of the License at
    // UDS is inherently local. According to https://github.com/grpc/grpc/blob/master/doc/naming.md,
import com.google.common.base.Preconditions;
    resolve();
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void refresh() {
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
  UdsNameResolver(String authority, String targetPath, Args args) {
  private void resolve() {
 *
  }
    ResolutionResult.Builder resolutionResultBuilder = ResolutionResult.newBuilder();
import io.netty.channel.unix.DomainSocketAddress;

 *
 * you may not use this file except in compliance with the License.
final class UdsNameResolver extends NameResolver {
 * Unless required by applicable law or agreed to in writing, software
    // this is expressed in the target URI either by using a blank authority, like "unix:///sock",
import java.util.ArrayList;

  }
    resolutionResultBuilder.setAddressesOrError(StatusOr.fromValue(servers));
    listener.onResult2(resolutionResultBuilder.build());
   * @param authority authority of the 'unix:' URI to resolve, or null if target has no authority

    // TODO(jdcormie): Allow the explicit authority string "localhost"?
    servers.add(new EquivalentAddressGroup(new DomainSocketAddress(authority)));

 * limitations under the License.
    return this.authority;
}
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
import static com.google.common.base.Preconditions.checkArgument;
  public void start(Listener2 listener) {
import io.grpc.EquivalentAddressGroup;
    // or by omitting authority completely, e.g. "unix:/sock".
import java.util.List;
package io.grpc.netty;
    Preconditions.checkState(this.listener == null, "already started");
   */

 * Copyright 2022 The gRPC Authors
import io.grpc.StatusOr;
   *
import io.grpc.NameResolver;

    checkArgument(isNullOrEmpty(authority), "authority not supported: %s", authority);
  }
  private NameResolver.Listener2 listener;
/*
  @Override
   * @param targetPath path of the 'unix:' URI to resolve
    this.authority = targetPath;
 * See the License for the specific language governing permissions and
import static com.google.common.base.Preconditions.checkNotNull;
   * Constructs a new instance of UdsNameResolver.
