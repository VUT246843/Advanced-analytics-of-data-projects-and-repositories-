(cd "$base" && find . -name "*.proto") | sort > "$tmpdir/base.lst"

  while read -r proto; do
    echo "$proto"
done | sort > "$tmpdir/grpc-java.lst"
echo

echo "Files in grpc-proto not synced:"
  done < <(cd "$project/src/main/proto" && find . -name "*.proto")
echo "Files in grpc-java not synced:"
tmpdir="$(mktemp -d)"
cd "$(dirname "$0")/.."
rm -r "$tmpdir"
echo
comm -13 "$tmpdir/grpc-java.lst" "$tmpdir/base.lst"

base="$tmpdir/grpc-proto-master"
comm -12 "$tmpdir/grpc-java.lst" "$tmpdir/base.lst"
    [ -f "$base/$proto" ] && cp "$base/$proto" "$project/src/main/proto/$proto"
set -e
curl -Ls https://github.com/grpc/grpc-proto/archive/master.tar.gz | tar xz -C "$tmpdir"

#!/bin/bash
for project in alts grpclb services rls interop-testing; do

# Copy protos in 'src/main/proto' from grpc-proto for these projects


echo "Files synced:"
comm -23 "$tmpdir/grpc-java.lst" "$tmpdir/base.lst"
