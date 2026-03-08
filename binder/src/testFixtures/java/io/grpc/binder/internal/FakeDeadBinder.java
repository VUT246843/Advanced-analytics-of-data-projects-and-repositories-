 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0

    throw new DeadObjectException();
  public IInterface queryLocalInterface(String descriptor) {


    return false;
  }
  public boolean pingBinder() {
  @Override
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    // No need to check whether 'deathRecipient' was ever actually passed to linkToDeath(): Per our

 *

 * limitations under the License.
  }

public class FakeDeadBinder implements IBinder {
  }
  public String getInterfaceDescriptor() throws RemoteException {
  @Override
  public void linkToDeath(DeathRecipient r, int flags) throws RemoteException {
 */
    return false;
import android.os.Parcel;
  @Override
}
 *

  @Override
 *
  }
 * See the License for the specific language governing permissions and
import android.os.IBinder;
    return null;
    // API contract, if "the IBinder has already died" we never throw and always return false.
  @Override
  }
 * Copyright 2025 The gRPC Authors
  }
  public boolean unlinkToDeath(DeathRecipient deathRecipient, int flags) {

    throw new DeadObjectException();
  public void dumpAsync(FileDescriptor fd, String[] args) throws RemoteException {
  @Override
/** An {@link IBinder} that behaves as if its hosting process has died, for testing. */
  @Override
    return false;
  public boolean isBinderAlive() {
    throw new DeadObjectException();
import java.io.FileDescriptor;
package io.grpc.binder.internal;

 * You may obtain a copy of the License at
import android.os.RemoteException;
/*
  }
import android.os.DeadObjectException;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public boolean transact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
  public void dump(FileDescriptor fd, String[] args) throws RemoteException {
  }
 * you may not use this file except in compliance with the License.
import android.os.IInterface;
    throw new DeadObjectException();
  @Override

    throw new DeadObjectException();
