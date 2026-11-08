# credential-list Specification

## Purpose
Describes the home screen that lists stored credentials. Documents existing behavior.

## Requirements

### Requirement: List display
The home screen SHALL show every stored credential in a RecyclerView. Each row SHALL show the portal icon, the title, the username prefixed by the "user name" string resource, and the password in a password-type (masked) field.

#### Scenario: Live updates
- **WHEN** credentials are added, edited or deleted
- **THEN** the list refreshes automatically

#### Scenario: Empty database
- **WHEN** there are no credentials
- **THEN** the list is empty (no dedicated empty-state is implemented in code)

### Requirement: Open credential
Tapping a row SHALL navigate to the view screen for that credential.

#### Scenario: Tap row
- **WHEN** the user taps a credential row
- **THEN** the view screen opens with that credential

### Requirement: Add entry point
A floating action button SHALL navigate to the add-credential screen.

#### Scenario: Tap add
- **WHEN** the user taps the add FAB
- **THEN** the add-credential screen opens

## Known Gaps
- No search, sort, filter or grouping.
- No empty-state message.
