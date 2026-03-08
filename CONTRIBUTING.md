- Exceptions to the rules can be made if there's a compelling reason for doing so.
[Contributor License Agreement](https://easycla.lfx.linuxfoundation.org/). When
style configurations are commonly useful. For IntelliJ 14, copy the style to
[Eclipse](https://raw.githubusercontent.com/google/styleguide/gh-pages/eclipse-java-google-style.xml)


and
you make a PR, a CLA bot will provide a link for the process.
- Follow [typical Git commit message](https://cbea.ms/git-commit/#seven-rules)
  commits unless the reviewer agrees. PRs are squashed when merging.
Guide](https://google.github.io/styleguide/javaguide.html). Our

If you are new to github, please start by reading [Pull Request howto](https://help.github.com/articles/about-pull-requests/)
- Keep your PR up to date with upstream/master (if there are merge conflicts, we can't really merge your change).
and [contribution guidelines](https://github.com/grpc/grpc-community/blob/master/CONTRIBUTING.md) before proceeding.
 
Style, and set the Scheme to `GoogleStyle`.
## Code style

  **why** the change is being made. Link to a GitHub issue if it exists. The

  If your change is mostly for a single module (e.g., other module changes are
- Create **small PRs** that are narrowly focused on **addressing a single concern**. We often times receive PRs that are trying to fix several things at a time, but only one fix is considered acceptable, nothing gets merged and both author's & review's time is wasted. Create more PRs to address different concerns and everyone will be happy.
  proposal](https://github.com/grpc/proposal).
 
  you have a single commit when creating the PR.
  structure. Have a good **commit description** as a record of **what** and
  commit description makes a good PR description and is auto-copied by GitHub if

## Legal requirements
We definitely welcome your patches and contributions to gRPC! Please read the gRPC
  or API change, consider starting with a [gRFC
[IntelliJ](https://raw.githubusercontent.com/google/styleguide/gh-pages/intellij-java-google-style.xml)

See [COMPILING.md](COMPILING.md). Specifically, you'll generally want to set

  wasting time on an inappropriate approach. If you are suggesting a behavioral
How to get your contributions merged smoothly and quickly.

- For speculative changes, consider opening an issue and discussing it to avoid
`skipCodegen=true` so you don't need to deal with the C++ compilation.
  "Add HTTP/2 faster-than-light support to gRPC Netty" it is more terse as
`~/.IdeaIC14/config/codestyles/`, start IntelliJ, go to File > Settings > Code

organization's [governance rules](https://github.com/grpc/grpc-community/blob/master/governance.md)

- **All tests need to be passing** before your change can be merged. We recommend you **run tests locally** before creating your PR to catch breakages early on. Also, `./gradlew build` (`gradlew build` on Windows) **must not introduce any new warnings**.
  trivial), prefix your commit summary with the module name changed. Instead of
 
  that you'll need to address before merging. Address comments with additional
In order to protect both you and ourselves, you will need to sign the

# How to contribute
- Don't fix code style and formatting unless you are already changing that line
  to address an issue. If you do want to fix formatting or style, do that in a
  commits so the reviewer can review just the changes; do not squash reviewed


We follow the [Google Java Style
## Compiling
## Guidelines for Pull Requests
build automatically will provide warnings for style issues.
  separate PR.

- Unless your PR is trivial, you should expect there will be reviewer comments

  "netty: Add faster-than-light support".
