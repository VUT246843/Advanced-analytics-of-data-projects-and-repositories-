   git fetch upstream

   ```bash
   GitHub (DO NOT click the merge button on the GitHub page):
MAJOR=1 MINOR=7 PATCH=0 # Set appropriately for new release
   
- Mac OS X 10.14.6
     "${VERSION_FILES[@]}"
   ``1.8.0-SNAPSHOT``).
---------------------
    outputs of each script is combined into a single folder and then processed
Upgrade dependencies after the release so they can be well-tested before the
   sed -i 's/[0-9]\+\.[0-9]\+\.[0-9]\+\(.*CURRENT_GRPC_VERSION\)/'$MAJOR.$MINOR.$((PATCH+1))-SNAPSHOT'\1/' \
Upgrade the Gradle plugins in `settings.gradle` and the Gradle version in
When happy with the dependency upgrades, update the versions in `MODULE.bazel`,

    [grpc-io](https://groups.google.com/forum/#!forum/grpc-io)
    *Make sure that any backports are reflected in the release notes.*
   'release blocker' label with special care.
    git add -A javadoc
    git commit -m "Javadoc for $MAJOR.$MINOR.$PATCH"
    git checkout -b bump-readme master
    (`grpc-io@googlegroups.com`) with the title `gRPC-Java v$MAJOR.$MINOR.$PATCH
    generation instructions][gcr-image]. Summary:
    # Create a PR with the `release notes: no` label and run ad-hoc test against your PR
    ```bash
Test by doing a regular build. For each step, if a dependency cannot be


   git push upstream v$MAJOR.$MINOR.x
Build Environments
   version. _Also_ update the version numbers for protoc if the protobuf library
  examples/example-*/build.gradle
- Ubuntu 14.04 with Docker 13.03.0 that runs CentOS 7

[gcr-image]: https://github.com/grpc/grpc/blob/master/tools/interop_matrix/README.md#step-by-step-instructions-for-adding-a-gcr-image-for-a-new-release-for-compatibility-test
14. Update README.md. Cherry-pick the commit that updated the README.md into the
- Windows 7 64-bit with Visual Studio



   closed. Be aware of the issues with the [TODO:release blocker][] label.
    patch -p1 < ga.patch
   Commit the result:
  )
  examples/android/clientcache/app/build.gradle
   # Change version to remove -SNAPSHOT

1. Verify there are no open issues in the release milestone. Open issues should
./gradlew checkForUpdates
    unzip -d javadoc grpc-all-javadoc.jar
   # Also update protoc version to match protobuf version in gradle/libs.versions.toml.
     compiler/src/test{,Lite}/golden/Test{,Deprecated}Service.java.txt
4. Change root build files to remove "-SNAPSHOT" for the next release version
    old releases. Generate one for the new release by following the [GCR image
   git checkout -b release-v$MAJOR.$MINOR.$PATCH

  examples/MODULE.bazel
   (e.g. `0.7.0`). Commit the result and make a tag:
    # Commit the changes
   git commit -a -m "Bump version to $MAJOR.$MINOR.$PATCH"
  examples/android/strictmode/app/build.gradle
How to Create a Release of GRPC Java (for Maintainers Only)
   ```

    Released`. The email content should link to the GitHub release notes and
   git push -u origin release-v$MAJOR.$MINOR.$PATCH
6. Go through PR review and push the release tag and updated release branch to
   ```bash


  MODULE.bazel
    include a copy of them.
2. Ensure that the Google-internal steps  
   sed -i s/$MAJOR.$MINOR.$PATCH/$MAJOR.$((MINOR+1)).0/ \
convention of `v<major>.<minor>.x`, while the tags include the patch version
   git merge --ff-only release-v$MAJOR.$MINOR.$PATCH
   ```bash
   # Change version to next minor (and keep -SNAPSHOT)

     git shortlog -e --format='%s (%h)' "$(git merge-base upstream/v$MAJOR.$((MINOR-1)).x upstream/v$MAJOR.$MINOR.x)"..upstream/v$MAJOR.$MINOR.x | cat && \
    rm grpc-all-javadoc.jar
   ./gradlew build
     $(git log --pretty=format:%H --grep "^Start $MAJOR.$((MINOR+1)).0 development cycle" upstream/master)^
  build.gradle
   at go/grpc-java/releasing#before-tagging-a-release are completed.
  examples/example-*/pom.xml
    docker_image=us-docker.pkg.dev/grpc-testing/testing-images-public/grpc_interop_java:v$MAJOR.$MINOR.$PATCH \
   echo "## gRPC Java $MAJOR.$MINOR.0 Release Notes" && echo && \
    git commit --all -m "[interop] Add grpc-java $MAJOR.$MINOR.$PATCH to client_matrix.py"
9. Once all of the artifacts have been pushed to the staging repository, the
   ${EDITOR:-nano -w} README.md
7. Move items out of the release milestone that didn't make the cut. Issues that

   ```
   Consider reaching out to the assignee for the status update.
Branching the Release
   Central on the [OSSRH site](https://central.sonatype.org/publish/publish-portal-ossrh-staging-api/#deploying).
    ```
   git tag -a v$MAJOR.$MINOR.$PATCH -m "Version $MAJOR.$MINOR.$PATCH"
   repository can then be `released`, which will begin the process of pushing

        tools/interop_matrix/testcases/java__master
[TODO:release blocker]: https://github.com/grpc/grpc-java/issues?q=label%3A%22TODO%3Arelease+blocker%22
6. Create a milestone for the next release.
Tagging the Release

    git push upstream gh-pages
12. Add [Release Notes](https://github.com/grpc/grpc-java/releases) for the new tag.
    rm -r javadoc/META-INF/
    [config.yaml](https://github.com/grpc/grpc.io/blob/master/config.yaml) of

would be used to create all `v1.7` tags (e.g. `v1.7.0`, `v1.7.1`).
We deploy GRPC to Maven Central under the following systems:
```bash
    the grpc.io repository. Create a PR and go through the review process.
-------------------
   sed -i 's/-SNAPSHOT\(.*CURRENT_GRPC_VERSION\)/\1/' "${VERSION_FILES[@]}"
   ```
    It runs three jobs on Kokoro, one on each platform. See their scripts:
   in the process). You can see the complete process for releasing to Maven
    15 minutes after publishing:
11. Update gh-pages with the new Javadoc. Generally the file is on repo1
   git checkout -b v$MAJOR.$MINOR.x \
15. Update version referenced by tutorials. Update `params.grpc_vers.java` in
     git log --oneline "$(git merge-base v$MAJOR.$((MINOR-1)).0 upstream/v$MAJOR.$MINOR.x)"..v$MAJOR.$((MINOR-1)).0^
   ```
===============================================================
   the new artifacts to Maven Central (the staging repository will be destroyed
Post-release upgrades
5. Continue with Google-internal steps at go/grpc-java/releasing, but stop
    `linux_artifacts.sh`, `windows.bat`, and `macos.sh`. The mvn-artifacts/
---------------------
    git push --set-upstream origin bump-readme
   # Bump documented gRPC versions.
     compiler/src/test{,Lite}/golden/Test{,Deprecated}Service.java.txt
```
   
    ```bash
    ```
7. Close the release milestone.
    git pull --ff-only upstream gh-pages

----------------
   git push upstream v$MAJOR.$MINOR.x
    git cherry-pick v$MAJOR.$MINOR.$PATCH^
   git pull upstream v$MAJOR.$MINOR.x

them before continuing, and set them again when resuming.
`v<major>.<minor>.<patch>`. For example, the same branch `v1.7.x`

    rm -r javadoc/

upgraded, add a comment. Create issues in other projects for breakages, and in

  examples/android/routeguide/app/build.gradle
the SNAPSHOT version. Our release branches follow the naming

3. Go through PR review and submit.
   git checkout -b bump-version master
   git push upstream v$MAJOR.$MINOR.$PATCH
   ```bash
[TODO:backport]: https://github.com/grpc/grpc-java/issues?q=label%3ATODO%3Abackport
   git checkout v$MAJOR.$MINOR.x
    Verify the current version is [live on grpc.io](https://grpc.io/grpc-java/javadoc/).


    docker pull us-docker.pkg.dev/grpc-testing/testing-images-public/grpc_interop_java:v$MAJOR.$MINOR.$PATCH
1. Review the issues in the current release [milestone](https://github.com/grpc/grpc-java/milestones)
10. We have containers for each release to detect compatibility regressions with
   ```bash
   git commit -a -m "Update README etc to reference $MAJOR.$MINOR.$PATCH"
   git commit -a -m "Start $MAJOR.$((MINOR+1)).0 development cycle"
5. Change root build files to the next snapshot version (e.g. `0.7.1-SNAPSHOT`).
   repository should have been closed by `upload_artifacts.sh`. Closing triggers
    ```
    Create a PR and go through the review process
     echo && echo && echo "Backported commits in previous release:" && \
Common Variables
   [TODO:release blocker][] nor [TODO:backport][] issues (open or closed), or
   ./gradlew build
    git checkout gh-pages
   ./gradlew build
   git checkout v$MAJOR.$MINOR.x
Many of the following commands expect release-specific variables to be set. Set
VERSION_FILES=(
   ```
   Raise a PR and set the base branch of the PR to v$MAJOR.$MINOR.x of the upstream grpc-java repo.
Upgrade the regular dependencies in `gradle/libs.versions.toml`, except for
   version was updated since the last release.

`repositories.bzl`, and the various `pom.xml` and `build.gradle` files in
   that they are tracking an issue for a different branch.

8. Begin compiling release notes. This produces a starting point:
   several sanity checks on the repository. If this completes successfully, the
  core/src/main/java/io/grpc/internal/GrpcUtil.java
    # If you haven't previously configured docker:
------------------
    ${EDITOR:-nano -w} tools/interop_matrix/client_matrix.py

   ```

3. For vMajor.Minor.x branch, change `README.md` to refer to the next release

```bash
    # In main grpc repo, add the new version to matrix
4. Create the release branch starting just before your commit and push it to GitHub:
```
     "${VERSION_FILES[@]}"
   either be deferred or resolved and the fix backported. Verify there are no
   sed -i s/$MAJOR.$MINOR.$PATCH/$MAJOR.$MINOR.$((PATCH+1))-SNAPSHOT/ \
`gradle/wrapper/gradle-wrapper.properties`. Make sure to read the release notes
    master branch.
  examples/pom.xml
2. For `master`, change root build files to the next minor snapshot (e.g.
   before `Auto releasing using kokoro`.
    by `upload_artifacts.sh`, which signs the files and uploads to Sonatype.
   ```bash

  examples/android/helloworld/app/build.gradle
next release.
for each dependency upgraded. Test by doing a regular build.
The first step in the release process is to create a release branch and bump
Netty and netty-tcnative. To find available upgrades:
`examples/`.
        --upload_images --language java


   ```bash
gRPC for things that will need a migration effort.
   for issues that won't make the cut. Check if any of them can be
   may be backported should stay in the release milestone. Treat issues with the
  examples/build.gradle

8. Trigger build as described in "Auto releasing using kokoro" at

13. Notify the Community. Post a release announcement to
   go/grpc-java/releasing.
    gcloud auth configure-docker us-docker.pkg.dev
Other systems may also work, but we haven't verified them.

   # Change version to next patch and add -SNAPSHOT
   git commit -a -m "Bump version to $MAJOR.$MINOR.$((PATCH+1))-SNAPSHOT"
   sed -i s/-SNAPSHOT// compiler/src/test{,Lite}/golden/Test{,Deprecated}Service.java.txt
    ```bash
   ```

   sed -i 's/[0-9]\+\.[0-9]\+\.[0-9]\+\(.*CURRENT_GRPC_VERSION\)/'$MAJOR.$((MINOR+1)).0'\1/' \
    wget -O grpc-all-javadoc.jar "https://repo1.maven.org/maven2/io/grpc/grpc-all/$MAJOR.$MINOR.$PATCH/grpc-all-$MAJOR.$MINOR.$PATCH-javadoc.jar"
    tools/interop_matrix/create_matrix_images.py --git_checkout --release=v$MAJOR.$MINOR.$PATCH \

