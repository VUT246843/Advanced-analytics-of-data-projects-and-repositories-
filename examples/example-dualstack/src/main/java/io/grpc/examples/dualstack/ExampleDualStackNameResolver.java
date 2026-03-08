    }
    public void refresh() {
import io.grpc.Status;
        ImmutableMap.<String, List<List<SocketAddress>>>builder()
        this.uri = targetUri;
            List<EquivalentAddressGroup> eagList = new ArrayList<>();
 *     http://www.apache.org/licenses/LICENSE-2.0

            for (List<SocketAddress> endpoint : addresses) {
/*
                .collect(Collectors.toList())
import java.net.URI;

    // This is a fake name resolver, so we just hard code the address here.
 *
        this.resolve();



    }
 */
        this.resolve();

import io.grpc.NameResolver;
    }
        return Arrays.asList(
 *

        )
 * Unless required by applicable law or agreed to in writing, software
    }
import java.util.List;
        List<List<SocketAddress>> addresses = addrStore.get(uri.getPath().substring(1));
import java.util.stream.Collectors;
        try {
 * You may obtain a copy of the License at
 * each with 2 addresses (one IPv4 and one IPv6).
    private static List<SocketAddress> getLocalAddrs(int port) {
        .build();
    public String getServiceAuthority() {

    private void resolve() {

                eagList.add(new EquivalentAddressGroup(endpoint));
 * See the License for the specific language governing permissions and
    }
    @Override

import java.net.SocketAddress;
            new InetSocketAddress("127.0.0.1", port),
    @Override
            Arrays.stream(SERVER_PORTS)
                // every server is an EquivalentAddressGroup, so they can be accessed randomly
 * distributed under the License is distributed on an "AS IS" BASIS,
        } catch (Exception e){
public class ExampleDualStackNameResolver extends NameResolver {
    private final URI uri;
import java.util.Arrays;
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                .mapToObj(port -> getLocalAddrs(port))
import com.google.common.collect.ImmutableMap;
import io.grpc.EquivalentAddressGroup;
    private static final ImmutableMap<String, List<List<SocketAddress>>> addrStore =
        return uri.getPath().substring(1);
 * you may not use this file except in compliance with the License.
import java.util.ArrayList;

    static public final int[] SERVER_PORTS = {50051, 50052, 50053};
package io.grpc.examples.dualstack;
    @Override
    private Listener2 listener;

        .put("lb.example.grpc.io",
 * A fake name resolver that resolves to a hard-coded list of 3 endpoints (EquivalentAddressGropu)
            // when error occurs, notify listener
    public void shutdown() {
        this.listener = listener;
            this.listener.onResult(ResolutionResult.newBuilder().setAddresses(eagList).build());
 */

    public void start(Listener2 listener) {
 * limitations under the License.
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
            new InetSocketAddress("::1", port));
        }
    }
 *
import java.net.InetSocketAddress;
 * Copyright 2024 The gRPC Authors
    @Override
            this.listener.onError(Status.UNAVAILABLE.withDescription("Unable to resolve host ").withCause(e));
    public ExampleDualStackNameResolver(URI targetUri) {

/**

            }
