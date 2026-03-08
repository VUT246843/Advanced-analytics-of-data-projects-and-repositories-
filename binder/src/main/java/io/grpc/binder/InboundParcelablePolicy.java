    public Builder setAcceptParcelableMetadataValues(boolean acceptParcelableMetadataValues) {
 *
    private boolean acceptParcelableMessages = DEFAULT.acceptParcelableMessages;
  }
 * dealing with some platform-defined objects), so this policy allows them to be supported.

 * You may obtain a copy of the License at
 * side-effects, their use is generally discouraged. Some use cases require them though (E.g. when
     *
 * See the License for the specific language governing permissions and
    /** Sets whether the policy should accept parcelable metadata values. */
 * <p>Parcelables can arrive as RPC messages, or as metadata values (in headers or footers). The

    }
      return this;
 * Licensed under the Apache License, Version 2.0 (the "License");
      int maxParcelableMetadataSize) {
    public Builder setMaxParcelableMetadataSize(int maxParcelableMetadataSize) {
import com.google.common.base.Preconditions;
  }
public final class InboundParcelablePolicy {
      boolean acceptParcelableMetadataValues,

 *     http://www.apache.org/licenses/LICENSE-2.0
  public static Builder newBuilder() {

  }
  public static final int MAX_PARCELABLE_METADATA_SIZE = 32 * 1024;
 */
 * <p>Since parcelables are generally error prone and parsing a parcelable can have unspecified
 * you may not use this file except in compliance with the License.
      new InboundParcelablePolicy(false, false, MAX_PARCELABLE_METADATA_SIZE);
  private final boolean acceptParcelableMetadataValues;
    this.acceptParcelableMessages = acceptParcelableMessages;
     */
    private int maxParcelableMetadataSize = DEFAULT.maxParcelableMetadataSize;


 */
      return new InboundParcelablePolicy(
  private InboundParcelablePolicy(
          acceptParcelableMetadataValues, acceptParcelableMessages, maxParcelableMetadataSize);
      this.maxParcelableMetadataSize = maxParcelableMetadataSize;
    public Builder setAcceptParcelableMessages(boolean acceptParcelableMessages) {
  }
    return maxParcelableMetadataSize;

 *
      this.acceptParcelableMessages = acceptParcelableMessages;
 * Unless required by applicable law or agreed to in writing, software
          "Parcelable metadata size can't exceed MAX_PARCELABLE_METADATA_SIZE.");
      return this;

  public static final class Builder {

     * Sets the maximum allowed total size of parcelables in metadata.
    this.maxParcelableMetadataSize = maxParcelableMetadataSize;
      this.acceptParcelableMetadataValues = acceptParcelableMetadataValues;
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Contains the policy for accepting inbound parcelable objects.
    }
    this.acceptParcelableMetadataValues = acceptParcelableMetadataValues;

  }
/**
  public boolean shouldAcceptParcelableMetadataValues() {
      return this;
 * Copyright 2020 The gRPC Authors
  private final boolean acceptParcelableMessages;

     * @param maxParcelableMetadataSize must not exceed {@link #MAX_PARCELABLE_METADATA_SIZE}
 *

    /** Sets whether the policy should accept parcelable messages. */
  private final int maxParcelableMetadataSize;
  }
    return acceptParcelableMessages;
package io.grpc.binder;
 *

}
  /** A builder for InboundParcelablePolicy. */
    return new Builder();
    }
 * can be updated to accept one or both cases.
  public int getMaxParcelableMetadataSize() {
    public InboundParcelablePolicy build() {
 *
 * default is to reject both cases, failing the RPC with a PERMISSION_DENED status code. This policy
          maxParcelableMetadataSize <= MAX_PARCELABLE_METADATA_SIZE,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Preconditions.checkArgument(
  /** The maximum allowed total size of Parcelables in metadata. */
  public boolean shouldAcceptParcelableMessages() {
    return acceptParcelableMetadataValues;
 * limitations under the License.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
      boolean acceptParcelableMessages,
    }
import io.grpc.ExperimentalApi;

    /**


  public static final InboundParcelablePolicy DEFAULT =
    private boolean acceptParcelableMetadataValues = DEFAULT.acceptParcelableMetadataValues;
