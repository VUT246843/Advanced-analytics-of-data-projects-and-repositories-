    List<EquivalentAddressGroup> balancerAddrs = resolveBalancerAddresses();
  }
    super.setResourceResolver(resourceResolver);
      logger.log(Level.FINE, "SRV lookup failure", srvRecordsException);
  GrpclbNameResolver(
  }
final class GrpclbNameResolver extends DnsNameResolver {
 * addresses via service records.
      }
    Level level = Level.WARNING;
      result.attributes =
        logger.log(level, "Can't find address for SRV record " + record, e);
            new EquivalentAddressGroup(Collections.unmodifiableList(sockAddrs), attrs));
 */
    super.setAddressResolver(addressResolver);
          srvRecords = resourceResolver.resolveSrv(GRPCLB_NAME_PREFIX + getHost());
    ResourceResolver resourceResolver = getResourceResolver();

    return Collections.unmodifiableList(balancerAddresses);
        List<SocketAddress> sockAddrs = new ArrayList<>(addrs.size());
    return super.getHost();
  }
      } catch (Exception e) {
        // people expect to see it without the dot.
              .set(GrpclbConstants.ATTR_LB_ADDRS, balancerAddrs)

      }
        // But we want to use the trailing dot for the IP lookup. The dot makes the name absolute
  @Override
 *
  @VisibleForTesting
 * See the License for the specific language governing permissions and
      try {
  static void setEnableTxt(boolean enableTxt) {
    }
  }
  private static final Logger logger = Logger.getLogger(GrpclbNameResolver.class.getName());
import java.util.ArrayList;
 * you may not use this file except in compliance with the License.
    return result;
  @Override
        }
import io.grpc.NameResolver;
        if (!getHost().equals("metadata.google.internal.")) {
import java.util.logging.Level;
 * Licensed under the Apache License, Version 2.0 (the "License");
    List<SrvRecord> srvRecords = Collections.emptyList();
    for (SrvRecord record : srvRecords) {
 * Unless required by applicable law or agreed to in writing, software
 * @see SecretGrpclbNameResolverProvider
import com.google.common.base.Stopwatch;


/**
    InternalResolutionResult result = super.doResolve(!balancerAddrs.isEmpty());
  }
      @Nullable String nsAuthority,
import java.util.logging.Logger;
  protected InternalResolutionResult doResolve(boolean forceTxt) {
    }

  protected String getHost() {
        for (InetAddress addr : addrs) {
        String authority = record.host.substring(0, record.host.length() - 1);
package io.grpc.grpclb;
        // Strip trailing dot for appearance's sake. It _should_ be fine either way, but most
 * A DNS-based {@link NameResolver} with gRPC LB specific add-ons for resolving balancer
    }
  @VisibleForTesting
}
        List<? extends InetAddress> addrs = addressResolver.resolveAddress(record.host);
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2020 The gRPC Authors
          sockAddrs.add(new InetSocketAddress(addr, record.port));
import java.util.List;
      Args args,
          level = Level.FINE;
import io.grpc.EquivalentAddressGroup;

import io.grpc.internal.SharedResourceHolder.Resource;
  protected void setAddressResolver(AddressResolver addressResolver) {
    if (srvRecordsException != null) {
    DnsNameResolver.enableTxt = enableTxt;
      } catch (Exception e) {
        // This host behaves "unconventionally" with SRV records - we exclude it here.
      String name,
    } else if (balancerAddressesException != null && balancerAddresses.isEmpty()) {
          Attributes.newBuilder()
                .build();
  protected void setResourceResolver(ResourceResolver resourceResolver) {
import java.util.Collections;
        srvRecordsException = e;

 */
              .build();
    }
import com.google.common.annotations.VisibleForTesting;
        }
  // From https://github.com/grpc/proposal/blob/master/A5-grpclb-in-dns.md
import java.net.InetAddress;
  }
import java.util.concurrent.Executor;
      logger.log(Level.FINE, "SRV-provided hostname lookup failure", balancerAddressesException);
    super(nsAuthority, name, args, executorResource, stopwatch, isAndroid);
      try {
      Resource<Executor> executorResource,
        if (balancerAddressesException == null) {

        }

 *
import javax.annotation.Nullable;
  private static final String GRPCLB_NAME_PREFIX = "_grpclb._tcp.";
          balancerAddressesException = e;
import io.grpc.Attributes;
    Exception balancerAddressesException = null;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

/*
    if (resourceResolver != null) {
        balancerAddresses.add(
    List<EquivalentAddressGroup> balancerAddresses = new ArrayList<>(srvRecords.size());
  private List<EquivalentAddressGroup> resolveBalancerAddresses() {
        Attributes attrs =

import io.grpc.internal.DnsNameResolver;
 * limitations under the License.
  @VisibleForTesting
  @Override
            Attributes.newBuilder()
 *
  @Override
 * You may obtain a copy of the License at
    if (!balancerAddrs.isEmpty()) {

  }
 *     http://www.apache.org/licenses/LICENSE-2.0
        // instead of relative and so will avoid the search list like that in resolv.conf.
      boolean isAndroid) {
import java.net.InetSocketAddress;
    Exception srvRecordsException = null;
 *
import java.net.SocketAddress;
      Stopwatch stopwatch,
                .set(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY, authority)
  @VisibleForTesting
