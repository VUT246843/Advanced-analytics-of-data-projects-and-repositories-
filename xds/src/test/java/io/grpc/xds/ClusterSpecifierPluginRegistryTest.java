 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
/*
import static com.google.common.truth.Truth.assertThat;
 * You may obtain a copy of the License at
            .get("type.googleapis.com/grpc.lookup.v1.RouteLookupClusterSpecifier"))
 *
 *

 * See the License for the specific language governing permissions and
/** Tests for {@link ClusterSpecifierPluginRegistry}. */
package io.grpc.xds;

}

 *
import org.junit.runners.JUnit4;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test

public class ClusterSpecifierPluginRegistryTest {
 */
        .isEqualTo(RouteLookupServiceClusterSpecifierPlugin.INSTANCE);
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2021 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
@RunWith(JUnit4.class)
  }
import org.junit.Test;
  public void pluginsInGlobaalInstance() {
import org.junit.runner.RunWith;
    assertThat(ClusterSpecifierPluginRegistry.getDefaultRegistry()
 * you may not use this file except in compliance with the License.
