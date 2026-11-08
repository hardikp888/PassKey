# onboarding-tutorial Specification

## Purpose
Describes the first-launch tutorial carousel. Documents existing behavior.

## Requirements

### Requirement: Tutorial pages
The tutorial SHALL present four swipeable pages in a ViewPager2, each with a colored background, an icon, a title and a description: "Manage Credentials", "Secure Storage", "Easy To Use", "Most Secure". A tab-style page indicator SHALL reflect the current page.

#### Scenario: Swiping
- **WHEN** the user swipes between pages
- **THEN** the page indicator and the button label update

### Requirement: Next / Got it button
A single button SHALL advance to the next page showing "NEXT" on pages 1-3 and "GOT IT" on the last page.

#### Scenario: Not on last page
- **WHEN** the user taps the button on page 1, 2 or 3
- **THEN** the carousel moves to the next page

#### Scenario: Last page
- **WHEN** the user taps "GOT IT" on page 4
- **THEN** the app navigates to the home screen and removes splash/tutorial from the back stack

### Requirement: No skip
The tutorial SHALL NOT provide a skip control; it is dismissed only by reaching the last page and tapping "GOT IT".

#### Scenario: Leaving early
- **WHEN** the user is on pages 1-3
- **THEN** the only ways forward are swiping or the NEXT button

## Known Gaps
- Tutorial copy claims data is "stored in encrypted form" and protected by "the most secure algorithm". The implementation does not encrypt stored credentials (see credential-storage).
