 *
   */
 *
 * you may not use this file except in compliance with the License.
/*
   * Create a {@link Metadata.Key} for passing a Parcelable object in the metadata of an RPC,
import io.grpc.binder.internal.MetadataHelper;
  private ParcelableUtils() {}
  }
 * See the License for the specific language governing permissions and
    return Metadata.Key.of(name, new MetadataHelper.ParcelableMetadataMarshaller<P>(creator, true));
 *
  public static <P extends Parcelable> Metadata.Key<P> metadataKeyForImmutableType(
  }

import android.os.Parcelable;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * Utility methods for using Android Parcelable objects with gRPC.
   *
   *
   * copying for in-process calls).
      String name, Parcelable.Creator<P> creator) {
   * treating instances as mutable.
  /**
 */
   */

 * You may obtain a copy of the License at

package io.grpc.binder;
   * Create a {@link Metadata.Key} for passing a Parcelable object in the metadata of an RPC,

   * <p><b>Note:<b/>Parcelables can only be sent across in-process and binder channels.
   * <p><b>Note:<b/>Parcelables can only be sent across in-process and binder channels.


 * distributed under the License is distributed on an "AS IS" BASIS,
   * treating instances as immutable. Immutability may be used for optimization purposes (e.g. Not
 * Copyright 2020 The gRPC Authors
/**
 *
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        name, new MetadataHelper.ParcelableMetadataMarshaller<P>(creator, false));
      String name, Parcelable.Creator<P> creator) {
 * <p>This class models the same pattern as the {@code ProtoLiteUtils} class.
 * limitations under the License.
public final class ParcelableUtils {
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static <P extends Parcelable> Metadata.Key<P> metadataKey(
}
    return Metadata.Key.of(
import io.grpc.Metadata;
 */
