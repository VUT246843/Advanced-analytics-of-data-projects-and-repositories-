    }
            List<EquivalentAddressGroup> equivalentAddressGroup = addresses.stream()
import com.google.common.collect.ImmutableMap;
}
    @Override
import java.util.Arrays;
import java.net.SocketAddress;
    @Override
 */
            this.listener.onError(Status.UNAVAILABLE.withDescription("Unable to resolve host ").withCause(e));


                )
                        Stream.iterate(NameResolveServer.startPort, p -> p + 1)
        return new InetSocketAddress(address.getHostName(), address.getPort());
        this.resolve();

            ResolutionResult resolutionResult = ResolutionResult.newBuilder()
                                .map(port -> new InetSocketAddress("localhost", port))

    }
        // This is a fake name resolver, so we just hard code the address here.
                    .collect(Collectors.toList());
        return "no host";

                    .map(this::addrToEquivalentAddressGroup)
    public void shutdown() {
                    // every socket address is a single EquivalentAddressGroup, so they can be accessed randomly

import java.util.stream.Collectors;
    public void start(Listener2 listener) {
        List<InetSocketAddress> addresses = addrStore.get(uri.getPath().substring(1));
            return uri.getHost();

import java.net.InetSocketAddress;
package io.grpc.examples.nameresolve;
/*
        try {
    }
                    .map(Arrays::asList)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.NameResolver;
import java.util.List;
        return new EquivalentAddressGroup(addrList);

    }
                    .setAddresses(equivalentAddressGroup)
        this.listener = listener;
                .put(exampleServiceName,
    }

                    .build();

 * See the License for the specific language governing permissions and


 *

import io.grpc.Status;
        // Be consistent with behavior in grpc-go, authority is saved in Host field of URI.
            // when error occurs, notify listener
import static io.grpc.examples.loadbalance.LoadBalanceClient.exampleServiceName;
    }
    public String getServiceAuthority() {
        addrStore = ImmutableMap.<String, List<InetSocketAddress>>builder()
        if (uri.getHost() != null) {

        }

        } catch (Exception e) {
    public ExampleNameResolver(URI targetUri) {
    private SocketAddress toSocketAddress(InetSocketAddress address) {
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
    private EquivalentAddressGroup addrToEquivalentAddressGroup(List<SocketAddress> addrList) {
                    .map(this::toSocketAddress)
 * limitations under the License.
                .build();
                                .collect(Collectors.toList())
        this.resolve();
    }
    }

                                .limit(NameResolveServer.serverCount)
 * distributed under the License is distributed on an "AS IS" BASIS,
    private void resolve() {
public class ExampleNameResolver extends NameResolver {
    private Listener2 listener;
 * Unless required by applicable law or agreed to in writing, software
    private final Map<String, List<InetSocketAddress>> addrStore;
    @Override
import io.grpc.EquivalentAddressGroup;
 * You may obtain a copy of the License at
    @Override
    private final URI uri;
        }
 *
 *
import java.net.URI;
                    // convert to socket address

import java.util.stream.Stream;
import java.util.Map;
            this.listener.onResult(resolutionResult);
        this.uri = targetUri;
 * Copyright 2022 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
    public void refresh() {
