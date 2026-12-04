# Universal compatibility policy

This branch follows the official EngineHub/WorldEdit `version/7.4.x` source and retains the adapter targets declared upstream:

- Minecraft 1.21.4, 1.21.5, 1.21.6, 1.21.9, 1.21.11
- Minecraft 26.1, 26.2, 26.3

The build uses Java 25, matching the upstream `primaryJavaRelease` and Gradle CI toolchain. Runtime checks use Java 25 so the exact built artifact can be tested without lowering the class-file/source baseline or dropping newer adapters.

The universal workflow builds and tests the complete upstream project, then checks plugin startup on Paper and Folia for every adapter target. A passing startup test proves loading only; it does not by itself establish full gameplay, editing, region-safety, or feature compatibility.

No automated release workflow is enabled on this branch. Release remains blocked until Paper and Folia functional tests, including real WorldEdit edit operations and Folia region ownership checks, pass on the same exact commit SHA across the declared target matrix.
