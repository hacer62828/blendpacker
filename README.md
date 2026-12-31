# BlendPacker

A native Android app concept for turning 3D project archives into one portable Blender `.blend` file.

## Current status

**UI prototype (0.1.0).** The Android project and GitHub Actions APK build are set up. The actual Blender-compatible conversion engine is **not yet integrated**, so this version does not generate `.blend` files yet. The app deliberately reports this instead of creating a fake or invalid file.

## Build

Push to `main` or run **Actions → Android APK → Run workflow**. Download the `BlendPacker-debug-apk` artifact from the completed workflow.

## Planned conversion pipeline

1. Read ZIP / GLB / GLTF using Android's Storage Access Framework.
2. Extract and validate the model and referenced textures.
3. Convert the glTF scene to Blender data using a real Blender-compatible engine.
4. Pack image resources into the project.
5. Save and validate a genuine `.blend` file.

## Important engineering requirement

A valid `.blend` file is Blender's native project format. Renaming a GLB or ZIP file to `.blend` is not conversion. The remaining major task is integrating a Blender build/runtime compatible with Android (or another genuinely compatible implementation).
