---
name: compile-libbox-android
description: Compiles proxy platform `sing-box` mobile library named `Libbox` for Android target.
---

Use version specified by user. If version opted-out, use latest stable version. Avoid beta versions.

1. Go up a level from the root project directory (e.g. via `cd ..`).
2. Find repository directory named `sing-box` and open it. If it's not present,
   clone GitHub [repository](https://github.com/SagerNet/sing-box).
3. Checkout cloned repository to git tag corresponding to necessary version.
4. Compile `Libbox` via `make lib_android` command.
5. Find project module that `build.gradle` file contains `libs/libbox.aar` dependency.
   * If project contains such module, place output `libbox.aar` (usually placed at root of
     `sing-box` repository) file from cloned repository to project. Replace if it already exists.
   * If project does not contain such module, analyze project structure and find most appropriate
     place for sing-box dependency. Then place file to `*module_root*/libs/libbox.aar` path,
     add necessary implementation to module `build.gradle` file.
6. Validate project sync ends successfully. If not, try to fix it. Ignore errors that unrelated with
   `libbox.aar` methods.
