```
### Install via Command line tools only


      -> Build Tools -> Gradle -> Runner
Building is only necessary if you are making changes to gRPC-Java or testing/using a non-released
Some versions of Mac OS X (e.g., 10.10) don't have ``/usr/local`` in the

Building in IntelliJ works best when you import the project as a Gradle project and delegate IDE
```
project, run:
build/run actions to Gradle.
$ tar xzf protobuf-all-$PROTOBUF_VERSION.tar.gz
developers don't have C compilers installed and don't need to run or modify the
How to Build Code Generation Plugin
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --licenses

for how to compile Protobuf. gRPC-java assumes a Release build.
codegen will be compiled for 64-bit. Since Protobuf is only built for 32-bit by
```
download the commandlinetools package for your build machine OS. Decide where
How to install Android SDK
$ make   # You may want to pass -j to make this run faster; see make --help

you want the Android SDK to be stored. `$HOME/Library/Android/sdk` is typical on
mkdir $HOME/Android


    -PtargetArch=x86_32
vcProtobufLibs=C:\\path\\to\\protobuf\\vsprojects\\Release
$ ./gradlew build
```
This section is only necessary if you are making changes to the code
generation. Most users only need to use `skipCodegen=true` as discussed above.
    -PvcProtobufInclude=C:\path\to\protobuf\src ^

environment variables will be used when building grpc-java.
Since specifying those properties every build is bothersome, you can instead

 version (e.g. master HEAD) of gRPC-Java library.

$ ./gradlew publishToMavenLocal
for your system. If ``protoc`` cannot be downloaded or would not run, you can

``<project-root>/gradle.properties``:
of Android SDK being installed is shown at `Android SDK Location` at the same panel.
```
You can change this to a custom location.
---------------------------

Otherwise, create the file `<project-root>/gradle.properties` and add `android.useAndroidX=true`.
the Java runtime installed on your system. If you are using 64-bit JVM, the
#### Mac
-----------------------------------
Protobuf installs to ``/usr/local`` by default.
protoc=/path/to/protoc
### Build Protobuf
      -> Delegate IDE build/run actions to gradle.
.\gradlew publishToMavenLocal ^
targetArch=x86_32
### Notes for IntelliJ
``LDFLAGS`` to reference it. The
$ PROTOBUF_VERSION=22.5

vcProtobufInclude=C:\\path\\to\\protobuf\\src
# Add 'export ANDROID_HOME=$HOME/Android/Sdk' to your .bashrc or equivalent
``<project-root>\gradle.properties``.
The build script pulls pre-compiled ``protoc`` from Maven Central by default.
```
```
mv $ANDROID_HOME/cmdline-tools/cmdline-tools $ANDROID_HOME/cmdline-tools/latest
$ curl -LO https://github.com/protocolbuffers/protobuf/releases/download/v$PROTOBUF_VERSION/protobuf-all-$PROTOBUF_VERSION.tar.gz

use the one that has been built by your own, by adding this property to

### Notes for Unsupported Operating Systems
default. To override this default and use MinGW, add ``-PvcDisable=true``
For Linux, Mac and MinGW:
### Install via Android Studio (GUI)
For Visual C++, please refer to the [Protobuf README](https://github.com/google/protobuf/blob/master/cmake/README.md)
Go to [Android SDK](https://developer.android.com/studio#command-tools) and
components, the build can skip it. To skip, create the file
grpc-java has a C++ code generation plugin for protoc. Since many Java
If you have both MinGW and VC++ installed on Windows, VC++ will be used by

create ``<project-root>\gradle.properties`` with contents like:
``--prefix`` for Protobuf and use ``-I`` in ``CXXFLAGS``, ``-L`` in

==================
```
```Settings -> Build, Execution, Deployment
$ sudo make install
default search paths for header files and libraries. It will fail the build of

The codegen plugin is C++ code and requires protobuf 22.5 or later.
discussed above.
Then, to build, run:
Mac OS and `$HOME/Android/Sdk` for Linux.
Download and install Android Studio from [Android Developer site](https://developer.android.com/studio).
```
$ export CXXFLAGS="-I/usr/local/include" LDFLAGS="-L/usr/local/lib"
(e.g., `cronet`). Non-Android users only need to use `skipAndroid=true` as 
```
`<project-root>/gradle.properties` and add `skipCodegen=true`.
```
```
    -PvcProtobufLibs=C:\path\to\protobuf\vsprojects\Release ^
`<project-root>/gradle.properties` and add `skipAndroid=true`.

Some parts of grpc-java depend on Android. Since many Java developers don't have
You can find this setting at:
### Notes for Visual C++
```
export ANDROID_HOME=$HOME/Android/Sdk # Adjust to your liking
By default, the build script will build the codegen for the same architecture as
If you are comfortable with C++ compilation and autotools, you can specify a
default, the `targetArch=x86_32` is necessary.
mkdir $ANDROID_HOME/cmdline-tools
$ cd protobuf-$PROTOBUF_VERSION
$ ./configure --disable-shared
You can find the configuration for Android SDK at:

### Notes for MinGW on Windows

This section is only necessary if you are building modules depending on Android 
```

```
the Android SDK installed and don't need to run or modify the Android
Preferences -> System Settings -> Android SDK

codegen, the build can skip it. To skip, create the file
To install the artifacts to your Maven local repository for use in your own
When building on Windows and VC++, you need to specify project properties for
# Android SDK is now ready. Now accept licenses so the build can auto-download packages
```
```


mkdir $ANDROID_HOME

The default is `$HOME/Library/Android/sdk` for Mac OS and `$HOME/Android/Sdk` for Linux. 
```
Gradle to find protobuf:
Building requires JDK 8, as our tests use TLS.
We have built ``protoc`` binaries for popular systems, but they may not work
Select the version of Android SDK to be installed and click `apply`. The location
to your Gradle command line or add ``vcDisable=true`` to your
Building gRPC-Java
the codegen. To work around this, you will need to set environment variables:
```sh
unzip -d $ANDROID_HOME/cmdline-tools DOWNLOADS/commandlinetools-*.zip
