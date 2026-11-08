# portal-icons Specification

## Purpose
Describes the built-in catalog of portals (websites/services) that powers title autocomplete and per-credential icons. Documents existing behavior.

## Requirements

### Requirement: Portal catalog
The app SHALL ship a hardcoded catalog of 147 portals (`Utils.getPortals()`), each with an id, a display title and an icon resource. It includes social networks, banks (HDFC, ICICI, SBI, Kotak, Citi, Capital One), Indian services (EPFO, Income Tax, Paytm, UPI/BHIM, Flipkart), developer tools and generic icons (lock, mail, phone, wifi, computer).

#### Scenario: Suggestions offered
- **WHEN** the user types in the Title field
- **THEN** catalog titles are offered as autocomplete suggestions

### Requirement: Title autocomplete
The Title field on the add and edit screens SHALL suggest portal titles from the catalog. The user MAY still enter any free-text title.

#### Scenario: Custom title
- **WHEN** a title matches no portal
- **THEN** the credential is saved normally with the default password icon

### Requirement: Icon resolution
The icon for a credential SHALL be resolved at display time by finding the first catalog entry whose title is contained in the credential title (case-insensitive substring), falling back to the generic password icon (`ic_password`).

#### Scenario: Partial match
- **WHEN** a credential is titled "My Gmail account"
- **THEN** the Gmail icon is shown

#### Scenario: Multiple matches
- **WHEN** a title contains several catalog names
- **THEN** the match earliest in catalog order wins (e.g. "Git" before "Github"-style titles)

#### Scenario: No match
- **WHEN** no catalog title is contained in the credential title
- **THEN** the generic password icon is shown

## Known Gaps
- Catalog contains duplicates and inconsistent casing (e.g. "Spotify"/"spotify", "Computer"/"Pc", "Google Play"/"google_play").
- A second map, `Utils.loadPortals()`, is defined but not used.
- `Portal.id` and the stored `PassKey.image` field are not used for icon display; icons are re-derived from the title.
- Short titles such as "Go", "Line" or "Git" can match unrelated credentials.
