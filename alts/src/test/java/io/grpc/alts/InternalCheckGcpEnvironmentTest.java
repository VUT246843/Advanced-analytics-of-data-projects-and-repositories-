    reader = new BufferedReader(new StringReader("Manufacturer : LENOVO"));
public final class InternalCheckGcpEnvironmentTest {
import org.junit.Test;
 * Copyright 2018 The gRPC Authors
    assertFalse(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
  public void checkGcpLinuxPlatformData() throws Exception {

import java.io.StringReader;
    reader = new BufferedReader(new StringReader("Google Compute Engine"));

    assertFalse(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
import static org.junit.Assert.assertFalse;
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.alts;
    assertTrue(InternalCheckGcpEnvironment.checkProductNameOnLinux(reader));
    reader = new BufferedReader(new StringReader("Google Compute Engine    "));

 * Licensed under the Apache License, Version 2.0 (the "License");
/*
  @Test

 *

  public void checkGcpWindowsPlatformData() throws Exception {
    reader = new BufferedReader(new StringReader("Product : Google"));
import org.junit.runner.RunWith;
import static org.junit.Assert.assertTrue;
    reader = new BufferedReader(new StringReader("Manufacturer :   Google    "));
 *     http://www.apache.org/licenses/LICENSE-2.0
    reader = new BufferedReader(new StringReader("Manufacturer : Google Compute Engine"));
 *
    assertFalse(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
    reader = new BufferedReader(new StringReader("HP Z440 Workstation"));
import org.junit.runners.JUnit4;
    assertTrue(InternalCheckGcpEnvironment.checkProductNameOnLinux(reader));
 * limitations under the License.
@RunWith(JUnit4.class)
    assertTrue(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
    assertTrue(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
 * you may not use this file except in compliance with the License.
}
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
 */

    assertTrue(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
    BufferedReader reader;
    BufferedReader reader;
    reader = new BufferedReader(new StringReader("BIOSVersion : 1.0\nManufacturer : Google\n"));
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  @Test
    reader = new BufferedReader(new StringReader("Manufacturer:Google"));
  }
    reader = new BufferedReader(new StringReader("Manufacturer : Google"));
    reader = new BufferedReader(new StringReader("Google"));
    assertFalse(InternalCheckGcpEnvironment.checkProductNameOnLinux(reader));
import java.io.BufferedReader;
 *
    assertTrue(InternalCheckGcpEnvironment.checkProductNameOnLinux(reader));
    assertTrue(InternalCheckGcpEnvironment.checkBiosDataOnWindows(reader));
