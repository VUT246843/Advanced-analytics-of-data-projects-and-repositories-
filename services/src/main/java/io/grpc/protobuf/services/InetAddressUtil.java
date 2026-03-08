    checkNotNull(ip);
      if (thisIsNumber) {
    boolean lastWasNumber = false;
 *
      // For IPv4, Java's formatting is good enough.
        if (runStart < 0) {
    }
          buf.append(':');
  }
      if (i < hextets.length && hextets[i] == 0) {
    //   start->num => "num"     start->gap => "::"
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        runStart = -1;
      Arrays.fill(hextets, bestRunStart, bestRunStart + bestRunLength, -1);
    int[] hextets = new int[IPV6_PART_COUNT];
    compressLongestRunOfZeroes(hextets);
    if (ip instanceof Inet4Address) {
        int runLength = i - runStart;
        if (lastWasNumber) {
import java.net.InetAddress;
        }
  private static void compressLongestRunOfZeroes(int[] hextets) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
import java.util.Arrays;


 * Unless required by applicable law or agreed to in writing, software
 *
      }
          bestRunLength = runLength;
  }
  private static String hextetsToIPv6String(int[] hextets) {
    return hextetsToIPv6String(hextets);
    byte[] bytes = ip.getAddress();
import com.google.common.primitives.Ints;
// This is copied from guava 20.0 because it is a @Beta api
    int bestRunLength = -1;
        }

      lastWasNumber = thisIsNumber;
    if (bestRunLength >= 2) {
  }
    int bestRunStart = -1;
      boolean thisIsNumber = hextets[i] >= 0;

        if (i == 0 || lastWasNumber) {
import java.net.Inet6Address;
    checkArgument(ip instanceof Inet6Address);
import static com.google.common.base.Preconditions.checkNotNull;

        }
        }
    //   gap->num   => "num"     gap->gap   => ""
 * you may not use this file except in compliance with the License.
    for (int i = 0; i < hextets.length + 1; i++) {
  private static final int IPV6_PART_COUNT = 8;
 * limitations under the License.
    //   num->num   => ":num"    num->gap   => "::"
import static com.google.common.base.Preconditions.checkArgument;
        buf.append(Integer.toHexString(hextets[i]));
    // While scanning the array, handle these state transitions:
 * See the License for the specific language governing permissions and
    for (int i = 0; i < hextets.length; i++) {
          buf.append("::");
    int runStart = -1;
 * You may obtain a copy of the License at

    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      hextets[i] = Ints.fromBytes((byte) 0, (byte) 0, bytes[2 * i], bytes[2 * i + 1]);
          bestRunStart = runStart;
      return ip.getHostAddress();
}
    }
    return buf.toString();
package io.grpc.protobuf.services;
      } else {
final class InetAddressUtil {
 *
import java.net.Inet4Address;
    StringBuilder buf = new StringBuilder(39);
          runStart = i;
    for (int i = 0; i < hextets.length; i++) {

  public static String toAddrString(InetAddress ip) {
    }
 * Copyright 2018 The gRPC Authors
/*
      } else if (runStart >= 0) {
        if (runLength > bestRunLength) {
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
