# credential-editing Specification

## Purpose
Describes adding, viewing, editing and deleting a single credential. Documents existing behavior.

## Requirements

### Requirement: Add credential form
The add screen SHALL provide fields: Title (autocomplete over portal names), Username, Password, Confirm Password, a save FAB and a back arrow in the toolbar.

#### Scenario: Successful save
- **WHEN** title and password are non-blank and confirm password equals password (case-sensitive)
- **THEN** a credential is inserted with the current timestamp and an icon resolved from the title, and the app returns to the previous screen

#### Scenario: Blank title
- **WHEN** save is tapped with a blank title
- **THEN** the title field shows "Please enter title for your credential" and nothing is saved

#### Scenario: Blank password
- **WHEN** title is valid and password is blank
- **THEN** the password field shows "Please enter your password" and nothing is saved

#### Scenario: Confirm mismatch or blank
- **WHEN** confirm password is blank or differs from password
- **THEN** the confirm field shows "Password and confirm password not match" and nothing is saved

#### Scenario: Error clearing
- **WHEN** a field's input layout gains focus
- **THEN** its error is cleared

#### Scenario: Username optional
- **WHEN** username is blank
- **THEN** the credential is still saved

#### Scenario: Validation order
- **WHEN** several fields are invalid
- **THEN** only the first error (title, then password, then confirm) is shown

### Requirement: View credential
The view screen SHALL show the title (toolbar and body), icon, username and password. The password is shown as plain text; there is no reveal/hide toggle and no copy action. Edit and delete FABs SHALL be provided.

#### Scenario: Open view screen
- **WHEN** a credential is opened from the list
- **THEN** its title, icon, username and plain-text password are displayed

#### Scenario: Tap edit
- **WHEN** the edit FAB is tapped
- **THEN** the edit screen opens for that credential

### Requirement: Edit credential
The edit screen SHALL pre-fill title, username, password and confirm password from the selected credential, apply the same validation as the add screen, and on save update the row with the same `id`, a refreshed timestamp and a re-resolved icon.

#### Scenario: After edit
- **WHEN** an edit is saved
- **THEN** the app pops back, and the view screen (built from navigation arguments) may still show pre-edit data

### Requirement: Delete credential
Tapping delete on the view screen SHALL delete the credential immediately and return to the list.

#### Scenario: No confirmation
- **WHEN** delete is tapped
- **THEN** the credential is removed with no confirmation dialog and no undo

## Known Gaps
- No password strength check, generator, copy-to-clipboard, or duplicate-title detection.
- Validation logic and icon lookup are duplicated across add, edit, view and list code.
- Screenshots are not blocked (no `FLAG_SECURE`) on screens that show passwords.
