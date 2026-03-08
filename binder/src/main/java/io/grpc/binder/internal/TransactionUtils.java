 */
    int pos = parcel.dataPosition();
  static final int FLAG_STATUS_DESCRIPTION = 0x20;
  static final int FLAG_MESSAGE_DATA = 0x2;
        }

    final Logger logger = Logger.getLogger(TransactionUtils.class.getName());
  private static String getTruncatedDescription(Status status) {
    }
 *
    parcel.setDataPosition(0);
  static TransactionHandler newCallerFilteringHandler(
  /**
 *
  private TransactionUtils() {}
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    if (desc != null && desc.length() > MAX_STATUS_DESCRIPTION_LENGTH) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
    Status status = Status.fromCodeValue((flags & STATUS_CODE_MASK) >> STATUS_CODE_SHIFT);

  static final int FLAG_SUFFIX = 0x4;
  static final int FLAG_OUT_OF_BAND_CLOSE = 0x8;
  static void fillInFlags(Parcel parcel, int flags) {
      int allowedCallingUid, TransactionHandler wrapped) {
import io.grpc.binder.internal.LeakSafeOneWayBinder.TransactionHandler;
          return false;
 * Copyright 2020 The gRPC Authors
  /** Set when the transaction contains rpc suffix data. */
 * Unless required by applicable law or agreed to in writing, software

  /** The maximum string length for a status description. */
final class TransactionUtils {
   * from the given `allowedCallingUid`.
      }
  /** Set when the transaction is an out-of-band close event. */
   * further transactions are required.
      parcel.writeString(desc);
   * When a transaction contains message data, this will be set if the message is only partial, and
      desc = desc.substring(0, MAX_STATUS_DESCRIPTION_LENGTH);
import io.grpc.MethodDescriptor.MethodType;
import android.os.Parcel;

import java.util.logging.Level;
  static Status readStatus(int flags, Parcel parcel) {
  }
    return desc;
  static boolean hasFlag(int flags, int flag) {
  static final int FLAG_MESSAGE_DATA_IS_PARTIAL = 0x80;
    return (flags & flag) != 0;
    };
    if (desc != null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return new TransactionHandler() {
    String desc = status.getDescription();
  /** Set when the included status data includes a description string. */

   * When a transaction contains client prefix data, this will be set if the rpc being made is
  /**
   */

 * limitations under the License.
      public boolean handleTransaction(int code, Parcel data) {
    }
  static final int FLAG_EXPECT_SINGLE_MESSAGE = 0x10;
  /** When a transaction contains message data, this will be set if the message is a parcelable. */
   */
    String desc = getTruncatedDescription(status);

  }
 * See the License for the specific language governing permissions and
  /** Set when the transaction contains some message data. */

      status = status.withDescription(parcel.readString());

    parcel.writeInt(flags);
  }


 * Licensed under the Apache License, Version 2.0 (the "License");

    return flags;
import java.util.logging.Logger;
package io.grpc.binder.internal;
    parcel.setDataPosition(pos);
   * Decorates the given {@link TransactionHandler} with a wrapper that only forwards transactions

   * or {@link MethodType#CLIENT_STREAMING}).
/** Constants and helpers for managing inbound / outbound transactions. */
  /**
  private static final int MAX_STATUS_DESCRIPTION_LENGTH = 1000;
      flags |= FLAG_STATUS_DESCRIPTION;
   */
    int flags = status.getCode().value() << STATUS_CODE_SHIFT;
  }
  static final int STATUS_CODE_SHIFT = 16;
  static final int FLAG_MESSAGE_DATA_IS_PARCELABLE = 0x40;


      @Override
        return wrapped.handleTransaction(code, data);
  }


}
 * you may not use this file except in compliance with the License.
/*
import io.grpc.Status;
  }
  static int writeStatus(Parcel parcel, Status status) {

        if (callingUid != allowedCallingUid) {
 *
   * expected to return a single message. (I.e the method type is either {@link MethodType#UNARY},
          logger.log(Level.WARNING, "dropped txn from " + callingUid + " !=" + allowedCallingUid);
import android.os.Binder;
  static final int STATUS_CODE_MASK = 0xff0000;

    if ((flags & FLAG_STATUS_DESCRIPTION) != 0) {
import javax.annotation.Nullable;
  static final int FLAG_PREFIX = 0x1;
  /** Set when the transaction contains rpc prefix data. */
        int callingUid = Binder.getCallingUid();
    return status;
  @Nullable
