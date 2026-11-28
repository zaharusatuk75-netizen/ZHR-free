ZHR FREE - starter project
Minecraft Java 1.16.5 / Fabric / PojavLauncher

This is the first GUI-only stage:
- Five opaque black panels
- White/grey labels
- Categories: Combat, Movement, Visuals, Player, Miscellaneous
- Right Shift opens/closes the GUI
- No gameplay modules are implemented yet

Build:
1. Open this project in a Gradle-compatible Java IDE or on a computer with Gradle.
2. Use Java 8 for Minecraft 1.16.5.
3. Run: gradle build
4. The mod jar will be in build/libs/

For PojavLauncher:
1. Install Fabric for Minecraft 1.16.5 in PojavLauncher.
2. Put the built zhr-free-1.0.0.jar into the instance's mods folder.
3. Start that Fabric 1.16.5 profile.

Note: This is starter source code, not a prebuilt APK or ready-made JAR.

ONLINE BUILD (GitHub Actions):
1. Create a GitHub repository and upload all project files, including the hidden .github folder.
2. Open the repository's Actions tab.
3. Choose "Build ZHR FREE" and press "Run workflow" (or push to main/master).
4. When the run finishes successfully, open it and download the artifact named
   "ZHR-FREE-Minecraft-1.16.5".
5. The artifact is a ZIP containing the built mod JAR.

The workflow uses Java 17 and Gradle 7.3.3. The first build may reveal dependency
or legacy Loom compatibility issues; if so, the build log will identify what needs fixing.
