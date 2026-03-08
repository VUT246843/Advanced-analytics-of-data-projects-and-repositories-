public final class ParcelableInputStreamTest {
    parcel.setDataPosition(0);
      new TestParcelable("testing_with_fds", Parcelable.CONTENTS_FILE_DESCRIPTOR);
    ParcelableInputStream<TestParcelable> stream =
    assertThat(parceable).isEqualTo(testParcelable);
 *
 *
        ParcelableInputStream.forImmutableInstance(testParcelableWithFds, TestParcelable.CREATOR);
 * Licensed under the Apache License, Version 2.0 (the "License");

    ParcelableInputStream<TestParcelable> stream =
    TestParcelable parceable = stream.getParcelable();
    TestParcelable parceable = stream.getParcelable();
    assertThat(stream.getParcelable()).isSameInstanceAs(parceable);
    assertThat(clone).isEqualTo(testParcelable);


 * Copyright 2020 The gRPC Authors
  @Test
        ParcelableInputStream.forInstance(testParcelableWithFds, TestParcelable.CREATOR);
        ParcelableInputStream.forImmutableInstance(testParcelable, TestParcelable.CREATOR);
  }

        ParcelableInputStream.forInstance(testParcelable, TestParcelable.CREATOR);
    // We should return the parcelable directly.


  public void testGetParcelableWithFds() throws Exception {
    @SuppressWarnings("deprecation") // readParcelable(ClassLoader)'s replacement is only in 33+.
 * Unless required by applicable law or agreed to in writing, software
    ParcelableInputStream<TestParcelable> stream =

package io.grpc.binder.internal;
  }
    // But just once.

    TestParcelable parceable = stream.getParcelable();
 */
import org.robolectric.RobolectricTestRunner;
  public void testGetParcelable() throws Exception {
 * you may not use this file except in compliance with the License.
    // We should serialize/deserialize the parcelable.
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.io.ByteStreams;
  public void testAsRegularInputStreamFds() throws Exception {
        ParcelableInputStream.readFromParcel(parcel, getClass().getClassLoader());

    ParcelableInputStream<TestParcelable> stream =
    ParcelableInputStream<TestParcelable> stream =
  @Test
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    parcel.setDataPosition(0);
    ParcelableInputStream<TestParcelable> stream =
    ParcelableInputStream<TestParcelable> stream =
    Parcel parcel = Parcel.obtain();
    parcel.writeParcelable(testParcelable, 0);
    assertThat(clone).isEqualTo(testParcelable);
import org.junit.Test;
    assertThat(parceable).isNotSameInstanceAs(testParcelable);
  @Test
  @Test
  public void testAsRegularInputStream() throws Exception {
    parcel.setDataPosition(0);
  private final TestParcelable testParcelableWithFds =
    assertThat(parceable).isSameInstanceAs(testParcelable);
 *
  @Test

    byte[] data = ByteStreams.toByteArray(stream);
  public void testCreateFromParcel() throws Exception {
    assertThat(parceable).isEqualTo(testParcelableWithFds);

    assertThat(parceable).isNotSameInstanceAs(testParcelableWithFds);
  private final TestParcelable testParcelable = new TestParcelable("testing");


import android.os.Parcelable;
  @Test

    TestParcelable clone = parcel.readParcelable(getClass().getClassLoader());
import org.junit.runner.RunWith;
        ParcelableInputStream.forImmutableInstance(testParcelable, TestParcelable.CREATOR);
    ParcelableInputStream<TestParcelable> stream =
}
    TestParcelable parceable = stream.getParcelable();
  public void testWriteToParcel() throws Exception {
  }
    assertThat(stream.getParcelable()).isEqualTo(testParcelable);


  }
  public void testGetParcelableImmutable() throws Exception {

import android.os.Parcel;
    Parcel parcel = Parcel.obtain();
 * distributed under the License is distributed on an "AS IS" BASIS,

 * limitations under the License.
@RunWith(RobolectricTestRunner.class)
/*
  @Test
    Parcel parcel = Parcel.obtain();
    assertThat(data.length).isNotEqualTo(0);
    @SuppressWarnings("deprecation") // readParcelable(ClassLoader)'s replacement is only in 33+.

import static com.google.common.truth.Truth.assertThat;
 * See the License for the specific language governing permissions and
  }
  }
  }

    parcel.unmarshall(data, 0, data.length);
    TestParcelable clone = parcel.readParcelable(getClass().getClassLoader());
    byte[] data = ByteStreams.toByteArray(stream);
    stream.writeToParcel(parcel);
    // We should serialize/deserialize the parcelable.
 * You may obtain a copy of the License at

    // But just once.
  public void testGetParcelableImmutableWithFds() throws Exception {

        ParcelableInputStream.forInstance(testParcelableWithFds, TestParcelable.CREATOR);
    // We should return the parcelable directly.
    assertThat(parceable).isSameInstanceAs(testParcelableWithFds);
    assertThat(stream.getParcelable()).isSameInstanceAs(parceable);
        ParcelableInputStream.forInstance(testParcelable, TestParcelable.CREATOR);

