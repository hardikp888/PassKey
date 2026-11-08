# credential-storage Specification

## Purpose
Describes how credentials (title/username/password entries, named "PassKey" in code, not WebAuthn passkeys) are modeled and persisted on the device. Documents existing behavior.

## Requirements

### Requirement: Credential data model
A credential SHALL have: `id` (auto-generated integer primary key), `title` (required), `username` (default empty), `password` (required), `confirmPassword` (required, duplicate of password), `image` (integer resource id, default 0) and `time` (string timestamp, format `dd/M/yyyy hh:mm:ss`, device default locale).

#### Scenario: Timestamp
- **WHEN** a credential is created or edited
- **THEN** `time` is set to the current local date/time in `dd/M/yyyy hh:mm:ss` format

### Requirement: Local persistence
Credentials SHALL be stored in a local Room (SQLite) database named `PassKeyDatabase`, table `passkey`, schema version 2. Passwords are stored as plain text.

#### Scenario: Insert conflict
- **WHEN** an insert conflicts with an existing primary key
- **THEN** the insert is ignored

#### Scenario: Update
- **WHEN** a credential is updated
- **THEN** the row with the same id is replaced

### Requirement: Observable list
The full set of credentials SHALL be exposed as a `LiveData<List<PassKey>>` so the UI refreshes automatically on any change. No ordering is specified (row order in practice).

#### Scenario: Data changes
- **WHEN** any row is inserted, updated or deleted
- **THEN** observers receive the new full list

### Requirement: Schema migration
Upgrading from version 1 to 2 SHALL add a nullable `time` TEXT column. Any other missing migration SHALL fall back to destructive migration (dropping all stored credentials).

#### Scenario: Unknown migration path
- **WHEN** the database version has no migration path
- **THEN** the database is dropped and recreated empty

### Requirement: Threading
Database access SHALL run on the main thread (`allowMainThreadQueries`).

#### Scenario: Write on UI thread
- **WHEN** a ViewModel inserts, updates or deletes a credential
- **THEN** the call executes synchronously on the main thread

### Requirement: First-launch preference
A SharedPreferences file (`androidhive-welcome`) SHALL persist the boolean `IsFirstTimeLaunch`.

#### Scenario: Fresh install
- **WHEN** the preference has never been written
- **THEN** `isFirstTimeLaunch` reads as true

### Requirement: Dependency injection
The app SHALL use Hilt (singleton `PreferenceRepository`, `PassKeyDatabase`, `PassKeyRepository`) with ViewModels injected via `@ViewModelInject`.

#### Scenario: Shared instances
- **WHEN** several screens request the repository
- **THEN** they all receive the same singleton backed by one database instance

### Requirement: Project structure
The code SHALL be split into an `app` module (UI, ViewModels, DI, portal catalog) and a `repository` module (Room entity/DAO/database, repositories, Firebase helper). Targets: minSdk 19, compile/targetSdk 29.

#### Scenario: Module boundary
- **WHEN** UI code needs data
- **THEN** it goes through ViewModels to `PassKeyRepository` in the `repository` module

## Known Gaps
- Passwords are stored unencrypted, contrary to tutorial copy.
- `allowBackup="true"` lets credentials be included in device backups.
- `confirmPassword` is persisted redundantly.
- `FirebaseManager` (Firestore collections `passkey_2` and `feature_request`) exists in the repository module but is never called; no credential data is sent to Firebase. Analytics collection is disabled in the manifest. The INTERNET permission is still declared.
- `PassKeyDao.getPassKey` and `getPassKeys` are unused.
- The `Category` enum is empty and unused.
