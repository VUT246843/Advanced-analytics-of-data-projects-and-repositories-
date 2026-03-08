
 *
        @Override
  }


    this(msg, 0);

 *     http://www.apache.org/licenses/LICENSE-2.0
        public TestParcelable[] newArray(int size) {
public class TestParcelable implements Parcelable {

  public int describeContents() {
}
import android.os.Parcelable;
  }
import android.os.Parcel;
  private final String msg;

 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
/** A parcelable for testing. */
      };

    this.msg = msg;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return false;
    parcel.writeString(msg);
      return msg.equals(((TestParcelable) other).msg);
        public TestParcelable createFromParcel(Parcel parcel) {
  @Override
 * You may obtain a copy of the License at

    }
  public boolean equals(Object other) {
      new Parcelable.Creator<TestParcelable>() {
 * you may not use this file except in compliance with the License.
        }
  }
    return contents;
  @Override
  private final int contents;
        @Override
    if (other instanceof TestParcelable) {
  public static final Parcelable.Creator<TestParcelable> CREATOR =
 *
/*
  public TestParcelable(String msg, int contents) {
        }
 *
  }
          return new TestParcelable[size];
    return msg.hashCode();
package io.grpc.binder.internal;
 */
  @Override

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * Copyright 2020 The gRPC Authors
  @Override
  public TestParcelable(String msg) {
          return new TestParcelable(parcel.readString(), 0);
  public void writeToParcel(Parcel parcel, int flags) {
  public int hashCode() {
    this.contents = contents;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
  }


