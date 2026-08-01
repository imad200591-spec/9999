# Changes in this patch

- Added Chapter entity, ChapterDao, ChapterRepository and implementation.
- Bumped Room DB version to 2 and added migration 1->2 to create chapters table.
- EditorViewModel now saves drafts as Chapter entries in DB (via ChapterRepository).
- Added RepositoryModule binding for ChapterRepositoryImpl.
- Added a basic instrumented test for ChapterDao (androidTest) and test deps in build.gradle.

Notes:
- I included fallbackToDestructiveMigration for development; replace with strict migrations for production.
- The instrumented test requires Android instrumentation runner when executed on device/emulator.
