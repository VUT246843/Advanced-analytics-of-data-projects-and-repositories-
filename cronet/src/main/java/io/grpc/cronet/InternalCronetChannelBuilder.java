  public static void setTrafficStatsTag(CronetChannelBuilder builder, int tag) {
 * You may obtain a copy of the License at
   * may adversely effect performance by prohibiting connection sharing. In other words use of

  /**
   * android.net.TrafficStats} for more information. Designed for use when performing an operation
  private InternalCronetChannelBuilder() {}
import io.grpc.Internal;
 * Copyright 2019 The gRPC Authors
   */
import android.net.Network;
   * android.Manifest.permission#UPDATE_DEVICE_STATS} permission. By default traffic is
   * Sets specific UID to use when accounting socket traffic caused by this channel. See {@link
  }
public final class InternalCronetChannelBuilder {
   * UID set.
    builder.setTrafficStatsTag(tag);
  /**
   *
 *
 */
   */

   * <p><b>NOTE:</b>Setting a tag disallows sharing of sockets with channels with other tags, which
   * <p><b>NOTE:</b>Setting a UID disallows sharing of sockets with channels with other UIDs, which
 * distributed under the License is distributed on an "AS IS" BASIS,
   * the tag value were set to 0.
  // Prevent instantiation
    builder.setTrafficStatsUid(uid);
 * Unless required by applicable law or agreed to in writing, software
   * attributed to UID of caller.
   * channel. See {@link android.net.TrafficStats} for more information. If no tag is set (e.g. this
 *
    builder.bindToNetwork(network);
   * Sets {@link android.net.TrafficStats} tag to use when accounting socket traffic caused by this
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Sets the network {@link android.net.Network} to use when relying traffic by this channel. */
   * multiplexed sockets (e.g. HTTP/2 and QUIC) will only be allowed if all channels have the same
}

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");

 */
import org.checkerframework.checker.nullness.qual.Nullable;
   *

 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
 *
@Internal
  public static void setTrafficStatsUid(CronetChannelBuilder builder, int uid) {

 * limitations under the License.
   * method isn't called), then Android accounts for the socket traffic caused by this channel as if
   * multiplexed sockets (e.g. HTTP/2 and QUIC) will only be allowed if all channels have the same
  }
/**
  public static void bindToNetwork(CronetChannelBuilder builder, @Nullable Network network) {
 * Internal {@link CronetChannelBuilder} accessor. This is intended for usage internal to the gRPC
   * on behalf of another application. Caller must hold {@link
/*
   * may adversely effect performance by prohibiting connection sharing. In other words use of
package io.grpc.cronet;
   * socket tag.
 * team. If you *really* think you need to use this, contact the gRPC team first.

