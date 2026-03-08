    //   num->num   => ":num"    num->gap   => "::"
 * limitations under the License.
import java.net.Inet6Address;
 * Copyright 2022 The gRPC Authors
    }
        if (lastWasNumber) {
          buf.append(':');
/*
    if (ip instanceof Inet4Address) {
          buf.append("::");
      // For IPv4, Java's formatting is good enough.

package io.grpc.gcp.observability.interceptors;
      }
        buf.append(Integer.toHexString(hextets[i]));
 *
    //   gap->num   => "num"     gap->gap   => ""
        }
    checkArgument(ip instanceof Inet6Address);
    for (int i = 0; i < hextets.length; i++) {
 * Unless required by applicable law or agreed to in writing, software
      boolean thisIsNumber = hextets[i] >= 0;
        }
          bestRunLength = runLength;
import com.google.common.primitives.Ints;
final class InetAddressUtil {
    checkNotNull(ip);
    boolean lastWasNumber = false;

}
// This is copied from guava 20.0 because it is a @Beta api
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        }
      return ip.getHostAddress();
 *
          runStart = i;
 * you may not use this file except in compliance with the License.
        runStart = -1;
    int runStart = -1;
import java.util.Arrays;
      } else if (runStart >= 0) {
  private static final int IPV6_PART_COUNT = 8;

      lastWasNumber = thisIsNumber;
    int bestRunLength = -1;
      }
 */
    if (bestRunLength >= 2) {
  }
    //   start->num => "num"     start->gap => "::"
 * distributed under the License is distributed on an "AS IS" BASIS,
    for (int i = 0; i < hextets.length; i++) {
import java.net.Inet4Address;
    return hextetsToIPv6String(hextets);
    }
import static com.google.common.base.Preconditions.checkArgument;
    byte[] bytes = ip.getAddress();
 * See the License for the specific language governing permissions and
    }
  private static void compressLongestRunOfZeroes(int[] hextets) {
 *
    compressLongestRunOfZeroes(hextets);
      Arrays.fill(hextets, bestRunStart, bestRunStart + bestRunLength, -1);
        if (runLength > bestRunLength) {

        }
import java.net.InetAddress;
    StringBuilder buf = new StringBuilder(39);
          bestRunStart = runStart;
    int bestRunStart = -1;
    for (int i = 0; i < hextets.length + 1; i++) {
      hextets[i] = Ints.fromBytes((byte) 0, (byte) 0, bytes[2 * i], bytes[2 * i + 1]);
        if (runStart < 0) {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
    return buf.toString();
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (i < hextets.length && hextets[i] == 0) {
 * You may obtain a copy of the License at

        if (i == 0 || lastWasNumber) {
    int[] hextets = new int[IPV6_PART_COUNT];
  }

  }
        int runLength = i - runStart;
  private static String hextetsToIPv6String(int[] hextets) {
    // While scanning the array, handle these state transitions:
import static com.google.common.base.Preconditions.checkNotNull;

      } else {
    }
  public static String toAddrString(InetAddress ip) {
      if (thisIsNumber) {
