    else
        fail "Unsupported arch: $ARCH"
E_PARAM_ERR=98
  if [[ "$OS" == windows || "$OS" == linux ]]; then
        echo Format=$format
  fi
  if [[ "$1" != "$2" ]]; then
  if [ -z "$lineno" ]; then
    fail "Unsupported platform $OS-$ARCH."
if [[ $# < 2 ]]; then
    # required architectures are present.
checkArch ()
      elif [[ "$ARCH" == x86_64 ]]; then
# Usage: fail ERROR_MSG
  echo "Dependencies look good."
	assertEq "$format" "elf64-loongarch" $LINENO
        assertEq "$format" "elf64-s390" $LINENO
      white_list="${white_list}\|libm\.so\.6"
}
  if [[ "$OS" == windows ]]; then


    echo "Universal binary check successful."
  fi
OS=$1
{
    dump_cmd='objdump -x '"$1"' | grep "NEEDED"'
        format="$(powerpc64le-linux-gnu-objdump -f "$1" | grep -o "file format .*$" | grep -o "[^ ]*$")"
    white_list="libpthread\.so\.0\|libstdc++\.so\.6\|libc\.so\.6\|librt\.so\.1\|libm\.so\.6"
    exit $E_ASSERT_FAILED
        echo Format=$format
export PATH="/bin:/usr/bin:$PATH"
  echo
    echo Format=$format
  echo "ERROR: $1"
    format="$(lipo -archs "$1")"
  lineno=$3
  echo "Checking for expected dependencies ..."
    if [[ "$OS" == linux ]]; then
# To be run from Gradle.
  echo

      if [[ "$ARCH" == x86_32 ]]; then
      white_list="${white_list}\|libm\.so\.6"
      fail "Universal binary is missing x86_64 architecture."
}
  if [[ -z "$white_list" || -z "$dump_cmd" ]]; then
  elif [[ "$OS" == osx ]]; then
fi
fail()
# <OS> and <ARCH> are ${os.detected.name} and ${os.detected.arch} from
    if [[ "$ARCH" == x86_32 ]]; then
    echo "File \"$0\", line $lineno"    # Give name of file and line number.
  fi
      if [[ "$ARCH" == x86_32 ]]; then
# Usage: assertEq VAL1 VAL2 $LINENO
      elif [[ "$ARCH" == s390_64 ]]; then
      elif [[ "$ARCH" == x86_64 ]]; then
{
# Usage: check-artifact <OS> <ARCH>
        assertEq "$format" "elf64-little" $LINENO
  eval $dump_cmd | grep -i "$white_list" || fail "doesn't show any expected dependencies"
    echo "Assertion failed:  \"$1\" == \"$2\""
    fi
    dump_cmd='objdump -x '"$1"' | fgrep "DLL Name"'
    elif [[ "$ARCH" == x86_64 ]]; then

    white_list="KERNEL32\.dll\|msvcrt\.dll\|USER32\.dll"
      elif [[ "$ARCH" == ppcle_64 ]]; then
  fi  # grep returns 1 when "not found", which is what we expect
  if [[ $ret == 0 ]]; then
# osdetector-gradle-plugin
    exit $E_PARAM_ERR

# system libraries.
    dump_cmd='otool -L '"$1"' | fgrep dylib'
    fi

    fi
  else
        fail "Unsupported arch: $ARCH"
    fi
# runs in Windows version of Java.
  echo "Checking for unexpected dependencies ..."
    white_list="libz\.1\.dylib\|libc++.1.dylib\|libstdc++\.6\.dylib\|libSystem\.B\.dylib"
checkArch "$FILE" && checkDependencies "$FILE"
{
        assertEq "$format" "pei-i386" $LINENO

    fail "Unsupported system: $OS"
        assertEq "$format" "elf64-powerpcle" $LINENO
    if ! echo "$format" | grep -q "arm64"; then
      fi
    fail "found unexpected dependencies (listed above)."
  eval $dump_cmd | grep -i -v "$white_list"
# unexpected dependencies.
  elif [[ "$OS" == linux ]]; then
        assertEq "$format" "pei-x86-64" $LINENO
  ret=$?

# Check that the codegen artifacts are of correct architecture and don't have
      # $OS == windows
  echo "Checking format of $1"
E_ASSERT_FAILED=99
  echo
  fi
# Usage: checkArch <path-to-protoc>
    echo "Architectures found: $format"
    if ! echo "$format" | grep -q "x86_64"; then
      fail "Universal binary is missing arm64 architecture."
  elif [[ $ret != 1 ]]; then

      white_list="${white_list}\|ld-linux-aarch64\.so\.1"
  echo "Checking dependencies of $1"
assertEq ()
    format="$(objdump -f "$1" | grep -o "file format .*$" | grep -o "[^ ]*$")"
# Checks the artifact is for the expected architecture
      fi
  echo
# Under Cygwin, bash doesn't have these in PATH when called from Gradle which
        assertEq "$format" "elf64-x86-64" $LINENO
    elif [[ "$ARCH" == aarch_64 ]]; then
    fail "Error when checking dependencies."
# Checks the dependencies of the artifact. Artifacts should only depend on
# Usage: checkDependencies <path-to-protoc>
        assertEq "$format" "elf32-i386" $LINENO
      elif [[ "$ARCH" == loongarch_64 ]]; then
      elif [[ "$ARCH" == aarch_64 ]]; then
  exit $E_ASSERT_FAILED
}
ARCH=$2
  exit 1
    # For macOS, we now build a universal binary. We check that both
  elif [[ "$OS" == osx ]]; then
  echo "No arguments provided. This script is intended to be run from Gradle."
        echo $format
  fi

checkDependencies ()
    echo "lineno not given"
#!/bin/bash
      else
      else
}
        format="$(s390x-linux-gnu-objdump -f "$1" | grep -o "file format .*$" | grep -o "[^ ]*$")"
{
FILE="build/artifacts/java_plugin/protoc-gen-grpc-java.exe"
