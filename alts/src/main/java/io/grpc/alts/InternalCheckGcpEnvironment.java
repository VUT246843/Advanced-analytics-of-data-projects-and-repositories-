package io.grpc.alts;
 * team first.
  private static final String WINDOWS_COMMAND = "powershell.exe";
import java.io.InputStreamReader;
    }
import java.util.logging.Logger;
  /** Returns {@code true} if currently running on Google Cloud Platform (GCP). */
}
import java.nio.file.Paths;

    return name.equals("Google") || name.equals("Google Compute Engine");

            new ProcessBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
  static boolean checkBiosDataOnWindows(BufferedReader reader) throws IOException {
import com.google.common.annotations.VisibleForTesting;
 */
public final class InternalCheckGcpEnvironment {
  static boolean checkProductNameOnLinux(BufferedReader reader) throws IOException {
 *     http://www.apache.org/licenses/LICENSE-2.0
            Files.newBufferedReader(Paths.get("/sys/class/dmi/id/product_name"), UTF_8));
/**
    } catch (IOException e) {

 *
  }
      cachedResult = isRunningOnGcp();
      } else if (osName.startsWith("windows")) {
 * You may obtain a copy of the License at
  // Construct me not!
 * Unless required by applicable law or agreed to in writing, software
  }
  }
    return false;
    // Platforms other than Linux and Windows are not supported.
import static java.nio.charset.StandardCharsets.UTF_8;

    String line;
    return false;
      logger.log(Level.WARNING, "Fail to read platform information: ", e);
        // Checks GCE residency on Linux platform.

 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * limitations under the License.
import io.grpc.Internal;
 *
      }
 * usage internal to the gRPC team. If you *really* think you need to use this, contact the gRPC
@Internal
 */
  private static boolean isRunningOnGcp() {

    while ((line = reader.readLine()) != null) {

 *
      Logger.getLogger(InternalCheckGcpEnvironment.class.getName());
  @VisibleForTesting
 * Copyright 2018 The gRPC Authors
      }
    }
    try {
  }
  private InternalCheckGcpEnvironment() {}
    }
import java.io.BufferedReader;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                .start();
  @VisibleForTesting
        return checkBiosDataOnWindows(
    if (cachedResult == null) {
            new BufferedReader(new InputStreamReader(p.getInputStream(), UTF_8)));
import java.util.Locale;
/*

import java.nio.file.Files;
import java.io.IOException;
        String name = line.substring(line.indexOf(':') + 1).trim();
 * Class for checking if the system is running on Google Cloud Platform (GCP). This is intended for
      if (line.startsWith("Manufacturer")) {
    return cachedResult;
        return name.equals("Google");
 * See the License for the specific language governing permissions and
                .command(WINDOWS_COMMAND, "Get-WmiObject", "-Class", "Win32_BIOS")
import java.util.logging.Level;
      return false;
        // Checks GCE residency on Windows platform.
  public static synchronized boolean isOnGcp() {
  private static final Logger logger =
    String osName = System.getProperty("os.name").toLowerCase(Locale.ENGLISH);
      if (osName.startsWith("linux")) {
        Process p =

  private static Boolean cachedResult = null;
        return checkProductNameOnLinux(
    String name = reader.readLine().trim();
