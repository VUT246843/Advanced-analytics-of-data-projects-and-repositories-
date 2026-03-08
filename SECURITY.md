specify the appropriate classifier. `os-maven-plugin` and
// Somewhere in main()
1.25.x-1.27.x      | 4.1.42.Final          | 2.0.26.Final
@Override

Artifacts are available for 64 bit Windows, OS X, and 64 bit Linux.

1.14.x-1.15.x      | 4.1.27.Final          | 2.0.12.Final

```
to negotiate the use of the h2 protocol and support for the GCM mode of AES.
security vulnerabilities may want to use [netty-tcnative on
```xml
Linux. For 32 bit Windows, Conscrypt is an option. For all other platforms, Java
1.32.x-1.34.x      | 4.1.51.Final          | 2.0.31.Final
limits your usage of the Netty-specific APIs. `io.grpc:grpc-netty-shaded`
you must select the "fedora" version on those distributions.
1.48.x-1.49.x      | 4.1.77.Final          | 2.0.53.Final
        <groupId>kr.motd.maven</groupId>
              <exportAntProperties>true</exportAntProperties>
      <artifactId>netty-tcnative-boringssl-static</artifactId>
            </configuration>
### TLS with netty-tcnative on BoringSSL
1.13.x             | 4.1.25.Final          | 2.0.8.Final
  <build>
issues, please see [gRPC CVE Process][].
                </condition>
## Troubleshooting

If you received an error message "ALPN is not configured properly" or "Jetty ALPN/NPN has not been properly configured", it most likely means that:

PublisherGrpc.PublisherBlockingStub publisherStub = PublisherGrpc.newBlockingStub(channel);
1.50.x-1.53.x      | 4.1.79.Final          | 2.0.54.Final

HTTP/2 over TLS mandates the use of [ALPN](https://tools.ietf.org/html/rfc7301)
If on Fedora 30 or later and you see "libcrypt.so.1: cannot open shared object
  runtime 'io.netty:netty-tcnative-boringssl-static:2.0.20.Final'

An option is provided to use gRPC over plaintext without TLS. While this is convenient for testing environments, users must be aware of the security risks of doing so for real production systems.
file: No such file or directory". Run `dnf -y install libxcrypt-compat` to

Production systems that have centralized upgrade agility in the face of


platform you need: `windows-x86_64`, `osx-x86_64`, `linux-x86_64`. You can also
1.11.x-1.12.x      | 4.1.22.Final          | 2.0.7.Final

1.16.x-1.17.x      | 4.1.30.Final          | 2.0.17.Final
      <groupId>io.netty</groupId>
in the `Grpc.TRANSPORT_ATTR_SSL_SESSION` attribute of the call. A server
is an option](#tls-with-conscrypt). Otherwise you need to [build your own 32-bit
    .start();
For projects sensitive to binary size, depend on `conscrypt-openjdk` and
### TLS with netty-tcnative on OpenSSL
        </executions>
## Enabling TLS on a server
particularly appropriate since it is already used internally for the xDS

              <goal>run</goal>
}
configured trust manager should be provided to TlsChannelCredentials and used to
`netty-tcnative`](https://netty.io/wiki/forked-tomcat-native.html#wiki-h2-6).
```
1.77.x-1.78.x      | 4.1.127.Final         | 2.0.74.Final
_(grpc-netty-shaded avoids issues with keeping these versions in sync.)_

there are bugs and discovered security vulnerabilities that are only fixed by
the dependency.
your OS's OpenSSL version is recent and kept up-to-date with security fixes.
}
executing Java.

example usage of the plugins.
  // See table for correct version
`netty-tcnative-boringssl-static` artifact to the application's classpath.
      <scope>runtime</scope>
### OkHttp
      <artifactId>netty-tcnative</artifactId>
```
Security.insertProviderAt(Conscrypt.newProvider(), 1);
    Metadata headers, ServerCallHandler<ReqT, RespT> next) {
  dependencies {

1.22.x             | 4.1.35.Final          | 2.0.25.Final
                  <isset property="os.detected.release.fedora"/>
    .keyManager(certChainFile, privateKeyFile)
Using OpenSSL can have more initial configuration issues, but can be useful if


If depending on Play Services is not an option for your app, then you may bundle
    <extensions>
    </plugins>
includes the proper version of Netty and `netty-tcnative-boringssl-static` in a
    .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)


  }
If you are using gRPC on Android devices, you are most likely using
provide SSL/TLS encryption support and identity assertions in Java, as well as

    // instead provide a higher-level concept like "authenticated user."
[config-psdsp]: https://developer.android.com/training/articles/security-gms-provider.html
There are multiple options available, but on Android we recommend using the
# Security Policy
1.79.x-            | 4.1.130.Final         | 2.0.74.Final
 - or that there is a classpath conflict
## TLS on non-Android
1.1.x-1.3.x        | 4.1.8.Final           | 1.1.33.Fork26

Although ALPN mostly works on newer Android releases (especially since 5.0),
publisherStub.publish(someMessage);
[Play Services Provider](#tls-on-android) and for non-Android systems we

            <goals>

gRPC supports a number of different mechanisms for asserting identity between an
If you are running in a runtime environment that also uses Netty (e.g., Hadoop, Spark, Spring Boot 2) and you have no control over the Netty version at all, then you should use a shaded gRPC Netty dependency to avoid classpath conflicts with other Netty versions in runtime the classpath:
gcompat` and use the environment variable `LD_PRELOAD=/lib/libgcompat.so.0` when
If `netty-tcnative-boringssl-static` is missing, then you either need to add it as a dependency, or use alternative methods of providing ALPN capability by reading the *Transport Security (TLS)* section carefully.
If you have other `netty` dependencies, such as `netty-all`, that are pulled in from other libraries, then ultimately you should make sure only one `netty` dependency is used to avoid classpath conflict. The easiest way is to exclude transitive Netty dependencies from all the immediate dependencies, e.g., in Maven use `<exclusions>`, and then add an explict Netty dependency in your project along with the corresponding `tcnative` versions. See the versions table below.
[Mutual authentication][] (or "client-side authentication") configuration is similar to the server by providing truststores, a client certificate and private key to the client channel.  The server must also be configured to request a certificate from clients, as well as truststores for which client certificates it should allow.
 - ALPN related dependencies are either not present in the classpath
use [os-maven-plugin](https://github.com/trustin/os-maven-plugin) or
    </dependency>
Depend on `conscrypt-openjdk-uber` for binaries of all supported JRE platforms.
      </extension>

// The application uses this in its handlers.
```
1.59.x             | 4.1.97.Final          | 2.0.61.Final

And in Gradle you can use the

1.5.x              | 4.1.12.Final          | 2.0.5.Final
Generally you will "install" Conscrypt before use, for gRPC to find.
// Create a stub and send an RPC
Fedora derivatives use a different soname from other Linux distributations, so
                           value="${os.detected.classifier}-fedora"
    runtime 'io.netty:netty-tcnative:2.0.20.Final:' + tcnative_classifier
Conscrypt before use.
}

Negotiated client certificates are available in the SSLSession, which is found

  <dependencies>



      <groupId>io.netty</groupId>

1.6.x              | 4.1.14.Final          | 2.0.5.Final

[updating the security provider at runtime][config-psdsp].
import org.conscrypt.Conscrypt;
    mavenCentral()
version of
// Fedora variants use a different soname for OpenSSL than other linux distributions
1.60.x-1.66.x      | 4.1.100.Final         | 2.0.61.Final

      <plugin>

      <extension>
And for Gradle:


grpc-netty users will need to add the appropriate
To use TLS on the server, a certificate chain and private key need to be
Most dependency versioning problems can be solved by using



 - Remove `io.grpc:grpc-netty` dependency
1.56.x             | 4.1.87.Final          | 2.0.61.Final

solution, as ALPN was added to Java in Java 9. If on 32-bit Windows, [Conscrypt
Dynamic Security Provider for all Android versions.
</project>

          </execution>
    return Contexts.interceptCall(
      <!-- Use os-maven-plugin to initialize the "os.detected" properties -->

If you have both `netty-handler` and `netty-tcnative-boringssl-static` dependencies, then check the versions carefully. These versions could've been overridden by dependency management from another BOM. You would receive the "ALPN is not configured properly" exception if you are using incompatible versions.

[Netty TCNative](https://github.com/netty/netty-tcnative) is a fork of
import java.security.Security;
[Conscrypt](https://conscrypt.org) with your application. Binaries are available
1.18.x-1.19.x      | 4.1.32.Final          | 2.0.20.Final
If you aren't using gRPC on Android devices, you are most likely using `grpc-netty` transport.
passing OAuth2 tokens to services that support it.
BoringSSL](#tls-with-netty-tcnative-on-boringssl).
1.29.x-1.31.x      | 4.1.48.Final          | 2.0.30.Final
      </plugin>
### Bundling Conscrypt
For users of xDS management protocol, the grpc-netty-shaded transport is



available, which means that changes to the security provider after the first
Server server = Grpc.newServerBuilderForPort(8443, creds)
                <condition property="tcnative.classifier"
  </dependencies>
OpenSSL is not included with tcnative, but instead is dynamically linked using
[Conscrypt](https://conscrypt.org) provides an implementation of the JSSE
1.54.x-1.55.x      | 4.1.87.Final          | 2.0.56.Final
# Transport Security (TLS)

The following code snippet shows how you can call the Google Cloud PubSub API using gRPC with a service account. The credentials are loaded from a key stored in a well-known location or by detecting that the application is running in an environment that can provide one automatically, e.g. Google Compute Engine. While this example is specific to Google and it's services, similar patterns can be followed for other service providers.

[os-maven-plugin](https://github.com/trustin/os-maven-plugin) to help simplify
protocol and is a runtime dependency of grpc-xds.
...
with OpenSSL](#tls-with-netty-tcnative-on-openssl) are other valid options.
client and server. This document provides code samples demonstrating how to
If you are developing for Android and have a dependency on `grpc-netty`, you should remove it as `grpc-netty` is unsupported on Android. Use `grpc-okhttp` instead.
binary. This means the system's pre-installed TLS libraries will not be used.
```
        <artifactId>os-maven-plugin</artifactId>

We recommend most users use grpc-netty-shaded, which includes netty-tcnative on
        <groupId>org.apache.maven.plugins</groupId>
    </extensions>
```gradle
[conscrypt-maven]: https://search.maven.org/#search%7Cga%7C1%7Cg%3Aorg.conscrypt%20a%3Aconscrypt-android

specified in PEM format. The standard TLS port is 443, but we use 8443 below to
 - or that a wrong version is used due to dependency management
```java
    MySecurityInfo info = process(sslSession);
to choose the classifier for the platform running the build.
Security.insertProviderAt(Conscrypt.newProvider(), 1);
the necessary cipher-suites and a reliable ALPN implementation. This requires
        <version>1.7.1</version>
1.0.2-1.0.3        | 4.1.6.Final           | 1.1.33.Fork23

            <configuration>
    // This interceptor can provide a centralized policy to process the client's
    if (sslSession == null) {

If on Alpine Linux, depending on your specific JDK you may see a crash in

1.44.x-1.47.x      | 4.1.72.Final          | 2.0.46.Final
upgrading the security provider. Thus, we recommend using the Play Service
  </dependencies>
      <version>2.0.20.Final</version> <!-- see table for correct version -->

    .build();
    .build();
------------------ |-----------------------| ---------------------------------------
`io.grpc:grpc-okhttp`. If you don't have `grpc-okhttp`, you should add it as a
 - `io.netty:netty-handler` (really, make sure all of io.netty except for
              <target>
1.20.x-1.21.x      | 4.1.34.Final          | 2.0.22.Final
  repositories {
if (osdetector.os == "linux" && osdetector.release.isLike("fedora")) {
    SSLSession sslSession = call.getAttributes().get(Grpc.TRANSPORT_ATTR_SSL_SESSION);

// Use the osdetector-gradle-plugin
Find the dependency tree (e.g., `mvn dependency:tree`), and look for versions of:
      <scope>runtime</scope>
`windows-x86_64`, `osx-x86_64`, `linux-x86_64`, or `linux-x86_64-fedora`.
BoringSSL.
    }
1. [OpenSSL](https://www.openssl.org/) version >= 1.0.2 for ALPN support.
recommend [netty-tcnative with
On Android we recommend the use of the [Play Services Dynamic Security

way that won't conflict with other Netty usages.
    .build()

BoringSSL](#tls-with-netty-tcnative-on-boringssl), although using the built-in
construct the channel.
on [Maven Central][conscrypt-maven].
1.23.x-1.24.x      | 4.1.38.Final          | 2.0.25.Final
grpc-netty version | netty-handler version | netty-tcnative-boringssl-static version
BoringSSL. It includes pre-built libraries for 64 bit Windows, OS X, and 64 bit
`io.grpc:grpc-netty-shaded` instead of `io.grpc:grpc-netty`, although this also
2. [Apache APR library (libapr-1)](https://apr.apache.org/) version >= 1.5.2.
vulnerabilities relative to OpenSSL. BoringSSL is used by Conscrypt as well.
    classpath 'com.google.gradle:osdetector-gradle-plugin:1.4.0'
avoid needing extra permissions from the OS.
// (see http://netty.io/wiki/forked-tomcat-native.html).
1.7.x-1.8.x        | 4.1.16.Final          | 2.0.6.Final
1.75.x-1.76.x      | 4.1.124.Final         | 2.0.72.Final
1.42.x-1.43.x      | 4.1.63.Final          | 2.0.38.Final
[Mutual authentication]: http://en.wikipedia.org/wiki/Transport_Layer_Security#Client-authenticated_TLS_handshake

<project>
1.0.0-1.0.1        | 4.1.3.Final           | 1.1.33.Fork19

dependencies {
    <plugins>
 - or you are on an unsupported platform (e.g., 32-bit OS). See [Transport
          <execution>
  <dependencies>
   netty-tcnative has the same version)
Provider][] to ensure your application has an up-to-date OpenSSL library with
supported platforms. For Maven:
1.67.x-1.70.x      | 4.1.110.Final         | 2.0.65.Final

1.28.x             | 4.1.45.Final          | 2.0.28.Final
ServerCredentials creds = TlsServerCredentials.newBuilder()
### Netty
You must specify a classifier for the correct netty-tcnative binary:
64 bit Windows, OS X, and 64 bit Linux.
...
If the issuing certificate authority is not known to the client then a properly
1.71.x-1.74.x      | 4.1.110.Final         | 2.0.70.Final
```
 - `io.netty:netty-tcnative-boringssl-static:jar` 
import java.security.Security;
    <dependency>
your operating system's OpenSSL.
For users of grpc-netty we recommend [netty-tcnative with
    <dependency>
 - `io.grpc:grpc-netty`
   Security](#transport-security-tls) for supported platforms.
9+ is required.

1.4.x              | 4.1.11.Final          | 2.0.1.Final
apply plugin: "com.google.osdetector"
public static final Context.Key<MySecurityInfo> SECURITY_INFO = Context.key("my.security.Info");
import org.conscrypt.Conscrypt;
    .addService(serviceImplementation)
Find the dependency tree (e.g., `mvn dependency:tree`), and look for
### TLS with Conscrypt
interceptor can provide details in the current Context.
  </build>

            <phase>initialize</phase>

ChannelCredentials creds = GoogleDefaultChannelCredentials.create();
1.35.x-1.41.x      | 4.1.52.Final          | 2.0.34.Final
        return next.startCall(call, headers);


      <classifier>${tcnative.classifier}</classifier>
```xml
JDK support in Java 9+, [Conscrypt](#tls-with-conscrypt), and [netty-tcnative
Below are known to work version combinations:
            </goals>
```gradle
[osdetector-gradle-plugin](https://github.com/google/osdetector-gradle-plugin),

We recommend BoringSSL for its simplicity and low occurrence of security
                           else="${os.detected.classifier}">
channel is created will not be noticed by gRPC.*
}
[netty-tcnative-boringssl-static](#tls-with-netty-tcnative-on-boringssl) for
For information on gRPC Security Policy and reporting potentional security
security APIs based on BoringSSL. Pre-built binaries are available for 32 and
        Context.current().withValue(SECURITY_INFO, info), call, headers, next);

  }
OpenSSL](#tls-with-netty-tcnative-on-openssl) instead.

      <!-- Use Ant to configure the appropriate "tcnative.classifier" property -->

def tcnative_classifier = osdetector.classifier;
}
        <executions>
[Apache Tomcat's tcnative](https://tomcat.apache.org/native-doc/) and is a JNI
`grpc-okhttp` transport.
# Using OAuth2
dependency.
// Create a channel to the service
buildscript {
ServerCredentials creds = TlsServerCredentials.create(certChainFile, privateKeyFile);

# gRPC over plaintext
1.57.x-1.58.x      | 4.1.93.Final          | 2.0.61.Final
        <artifactId>maven-antrun-plugin</artifactId>
performance of OpenSSL.


Netty-tcnative with BoringSSL includes BoringSSL statically linked in the
# Authentication
      <version>2.0.20.Final</version> <!-- See table for correct version -->

```
 - Add `io.grpc:grpc-netty-shaded` dependency
```
ManagedChannel channel = Grpc.newChannelBuilder("dns:///pubsub.googleapis.com", creds)

*Note: The Dynamic Security Provider must be installed **before** creating a
Depending on netty-tcnative-boringssl-static will include binaries for all
Like the Play Services Dynamic Security Provider, you must still "install"
```java
```java
wrapper around OpenSSL/BoringSSL/LibreSSL.
gRPC OkHttp channel. gRPC statically initializes the security protocol(s)
public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
dependencies {
```
    // certificate. Avoid exposing low-level details (like SSLSession) and

```java
`osdetector-gradle-plugin` may also be used. See the documentation for
netty_tcnative. This is generally caused by a missing symbol. Run `apk install
// Use the default credentials from the environment

In Maven, you can use the
Users of grpc-netty-shaded will automatically use netty-tcnative with
For projects sensitive to binary size, specify the classifier for the precise


```java
    .trustManager(clientCAsFile)
OpenJDK versions prior to Java 8u252 do not support ALPN. Java 8 has 10% the

## TLS on Android
If you are on a 32-bit operating system, using Java 11+ may be the easiest
  tcnative_classifier += "-fedora";
              </target>
To use OpenSSL you will use the `netty-tcnative` artifact. It requires:

## Mutual TLS

```
    </dependency>



1.9.x-1.10.x       | 4.1.17.Final          | 2.0.7.Final
```java

[Play Services Dynamic Security Provider]: https://www.appfoundry.be/blog/2014/11/18/Google-Play-Services-Dynamic-Security-Provider/
[osdetector-gradle-plugin](https://github.com/google/osdetector-gradle-plugin).
[gRPC CVE Process]: https://github.com/grpc/proposal/blob/master/P4-grpc-cve-process.md

install the necessary dependency.
