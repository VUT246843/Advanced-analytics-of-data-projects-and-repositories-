}
      grpc {}
Development snapshots are available in [Sonatypes's snapshot
    artifact = "com.google.protobuf:protoc:3.25.8"
  </extensions>


      <groupId>kr.motd.maven</groupId>
  }
to gRPC and has weaker API guarantees than the core API under package `io.grpc`.
protobuf {
  <groupId>io.grpc</groupId>
<dependency>
---------------
[Android example](https://github.com/grpc/grpc-java/tree/v1.79.0/examples/android)
Java version | gRPC Branch
        <pluginId>grpc-java</pluginId>
-------------


  protoc {
```
protocol-buffers compiler that generates Stub interfaces out of `.proto` files,
are standalone projects that showcase the usage of gRPC.
Generated Code


  generateProtoTasks {
      <configuration>
[![GitHub Actions Linux Testing](https://github.com/grpc/grpc-java/actions/workflows/testing.yml/badge.svg?branch=master)](https://github.com/grpc/grpc-java/actions/workflows/testing.yml?branch=master)
(an [Error Prone](https://github.com/google/error-prone) plugin)

compiling on Alpine Linux, you may want to use the [Alpine grpc-java package][]
    <td><b>Mailing List:</b></td>
</dependency>
    grpc {
        <pluginArtifact>io.grpc:protoc-gen-grpc-java:1.79.0:exe:${os.detected.classifier}</pluginArtifact>
If you are making changes to gRPC-Java, see the [compiling
plugins {
      </configuration>
unintended `@ExperimentalApi` consumption in non-library code.
4. The Binder transport is for Android cross-process communication on a single

Please see the [Security Readme](SECURITY.md).
    artifact = "com.google.protobuf:protoc:3.25.8"
[![Branch-adjusted Line Coverage Status](https://codecov.io/gh/grpc/grpc-java/branch/master/graph/badge.svg)](https://codecov.io/gh/grpc/grpc-java)
guide](https://grpc.io/docs/languages/java/quickstart) or the more explanatory [gRPC
For protobuf-based codegen integrated with the Maven build system, you can use
and `src/test/proto` directories along with an appropriate plugin.
      artifact = 'io.grpc:protoc-gen-grpc-java:1.79.0'
`os-maven-plugin`'s
      <version>0.6.1</version>
  <version>1.79.0</version>
bindings to whatever datamodel/IDL/interface you are adapting. gRPC comes with

use protobuf-gradle-plugin but specify the 'lite' options:
    }
```
        </execution>
  <artifactId>grpc-netty-shaded</artifactId>
that depends on gRPC. It may also be used to check for `@Internal` usage or
implementation 'io.grpc:grpc-protobuf-lite:1.79.0'
but bindings to other datamodel/IDL are easy and encouraged.

### Stub
    </extension>
[grpc-java-api-checker](https://github.com/grpc/grpc-java-api-checker)

TLS usage on Android typically requires Play Services Dynamic Security Provider.
   dependency management and is easier to upgrade within many applications.
  generateProtoTasks {
  <scope>runtime</scope>


layer to address cross-cutting concerns such as logging, monitoring, auth, etc.
  plugins {
For Android protobuf-based codegen integrated with the Gradle build system, also
  }
<table>
runtimeOnly 'io.grpc:grpc-netty-shaded:1.79.0'
      </executions>
    }
  <plugins>
      <artifactId>os-maven-plugin</artifactId>
<dependency>
```gradle

        <execution>
3. The in-process transport is for when a server is in the same process as the
  <extensions>
different implementations. Note the transport layer API is considered internal


========================================
The prebuilt protoc-gen-grpc-java binary uses glibc on Linux. If you are
High-level Components

[protobuf-gradle-plugin]: https://github.com/google/protobuf-gradle-plugin
For [Bazel](https://bazel.build), use the [`proto_library`](https://github.com/bazelbuild/rules_proto)
   There is a "grpc-netty-shaded" version of this transport. It is generally

```
      task.plugins {
      }
a [plugin](https://github.com/google/grpc-java/blob/master/compiler) to the

Or for Gradle with non-Android, add to your dependencies:

        grpc { option 'lite' }
For a guided tour, take a look at the [quick start


  protoc {
  <version>1.79.0</version>

      }

protobuf {
[use Maven](https://github.com/bazelbuild/rules_jvm_external)
We recommend using the
    grpc {
```gradle
            <goal>compile-custom</goal>
may depend on should not use these APIs.
      <version>1.7.1</version>
[![Line Coverage Status](https://coveralls.io/repos/grpc/grpc-java/badge.svg?branch=master&service=github)](https://coveralls.io/github/grpc/grpc-java?branch=master)
implementation 'io.grpc:grpc-stub:1.79.0'
subject to change in future releases, and library code that other projects
Getting Started
you can use [protobuf-gradle-plugin][]:
Download [the JARs][]. Or for Maven with non-Android, add to your `pom.xml`:
*Channel*, and *Transport*.
[![Join the chat at https://gitter.im/grpc/grpc](https://badges.gitter.im/grpc/grpc.svg)](https://gitter.im/grpc/grpc?utm_source=badge&utm_medium=badge&utm_campaign=pr-badge&utm_content=badge)

------------
  <artifactId>grpc-protobuf</artifactId>
  }
      artifact = 'io.grpc:protoc-gen-grpc-java:1.79.0'
for fixes and releases. See [gRFC P5 JDK Version Support
```xml

    <plugin>
[android-java-8]: https://developer.android.com/studio/write/java8-support#supported_features
gRPC-Java - An RPC library and framework
    </plugin>
[protobuf-maven-plugin]: https://www.xolstice.org/protobuf-maven-plugin/
Policy][P5-jdk-version-support].
  <groupId>io.grpc</groupId>
<dependency>
gRPC-Java supports Java 8 and later. Android minSdkVersion 23 (Marshmallow) and
How to Build

          <goals>

should not be used by gRPC users. APIs annotated with `@ExperimentalApi` are


   on [Netty](https://netty.io). It is not officially supported on Android.
    <td><b>Homepage:</b></td>
        java { option 'lite' }
            <goal>compile</goal>
    all()*.plugins {
APIs annotated with `@Internal` are for internal use by the gRPC library and
The Stub layer is what is exposed to most developers and provides type-safe
For [Bazel](https://bazel.build), you can either

```
  <version>1.79.0</version>
The Channel layer is an abstraction over Transport handling that is suitable for
[the JARs]:
For protobuf-based codegen, you can put your proto files in the `src/main/proto`
which uses musl instead.
later are supported with [Java 8 language desugaring][android-java-8].
```
```xml
<build>
    <extension>
Older Java versions are not directly supported, but a branch remains available
    }
At a high level there are three distinct layers to the library: *Stub*,
API Stability

gRPC comes with multiple Transport implementations:
For non-Android protobuf-based codegen integrated with the Gradle build system,
   client. It is used frequently for testing, while also being safe for

    all().each { task ->
--------------
For Android client, use `grpc-okhttp` instead of `grpc-netty-shaded` and
</dependency>
1. The Netty-based HTTP/2 transport is the main transport implementation based
      task.builtins {

  </plugins>
[P5-jdk-version-support]: https://github.com/grpc/proposal/blob/master/P5-jdk-version-support.md#proposal
  <tr>
implementation 'io.grpc:grpc-okhttp:1.79.0'
    <td><a href="https://groups.google.com/forum/#!forum/grpc-io">grpc-io@googlegroups.com</a></td>
[Alpine grpc-java package]: https://pkgs.alpinelinux.org/package/edge/community/x86_64/grpc-java
  </tr>

</dependency>
and `load("@io_grpc_grpc_java//:java_grpc_library.bzl", "java_grpc_library")` (from this project), as in
### Transport
The Transport layer does the heavy lifting of putting and taking bytes off the
  <groupId>io.grpc</groupId>
}
---------------------

to check for usages of `@ExperimentalApi` and `@Internal` in any library code
The [examples](https://github.com/grpc/grpc-java/tree/v1.79.0/examples) and the
[this example `BUILD.bazel`](https://github.com/grpc/grpc-java/blob/master/examples/BUILD.bazel).
}
and the [`java_proto_library`](https://bazel.build/reference/be/java#java_proto_library) (no `load()` required) 
wire. The interfaces to it are abstract just enough to allow plugging in of
```gradle
instructions](COMPILING.md).
```
Download
https://search.maven.org/search?q=g:io.grpc%20AND%20v:1.79.0

implementation 'io.grpc:grpc-stub:1.79.0'
plugins {
Stub layer. It is intended to be easy for application frameworks to use this
</table>
repository](https://central.sonatype.com/repository/maven-snapshots/).
[protobuf-maven-plugin][] (Eclipse and NetBeans users should also look at
   [Okio](https://square.github.io/okio/) and forked low-level parts of
      <groupId>org.xolstice.maven.plugins</groupId>

(with the GAVs from above), or use `@io_grpc_grpc_java//api` et al (see below).
7            | 1.41.x


interception/decoration and exposes more behavior to the application than the
  }
      <artifactId>protobuf-maven-plugin</artifactId>
### Channel
------------ | -----------
--------
  </tr>
    id 'com.google.protobuf' version '0.9.5'
}
`grpc-protobuf-lite` instead of `grpc-protobuf`:


  <tr>
implementation 'io.grpc:grpc-protobuf:1.79.0'
   production use.
          </goals>
   preferred over using the Netty-based transport directly as it requires less

    }
    id 'com.google.protobuf' version '0.9.5'
  <artifactId>grpc-stub</artifactId>
-------------------
  }

      <executions>
</build>

[IDE documentation](https://github.com/trustin/os-maven-plugin#issues-with-eclipse-m2e-or-other-ides)):
Supported Platforms
```gradle
        <protocArtifact>com.google.protobuf:protoc:3.25.8:exe:${os.detected.classifier}</protocArtifact>
2. The OkHttp-based HTTP/2 transport is a lightweight transport based on
  plugins {
basics](https://grpc.io/docs/languages/java/basics).
   device.
  }

   [OkHttp](https://square.github.io/okhttp/). It is mainly for use on Android.
    <td><a href="https://grpc.io/">grpc.io</a></td>

