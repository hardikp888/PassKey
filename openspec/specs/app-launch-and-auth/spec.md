# app-launch-and-auth Specification

## Purpose
Describes what happens when the app starts: the animated splash screen, the first-launch routing, and the optional biometric gate before the credential list is shown. Documents existing behavior (reverse-specified from code).

## Requirements

### Requirement: Splash screen
The app SHALL open on a splash screen that plays a MotionLayout animation, and SHALL decide the next destination only after the animation completes.

#### Scenario: Animation completes
- **WHEN** the splash animation finishes
- **THEN** the app routes according to first-launch state and biometric availability

### Requirement: First-launch routing
The app SHALL track whether it is the first launch using a persisted boolean flag (default `true`). On first launch the splash SHALL navigate to the tutorial instead of authenticating.

#### Scenario: First launch
- **WHEN** the splash animation completes and the first-launch flag is true
- **THEN** the app navigates to the tutorial screen

#### Scenario: Flag cleared
- **WHEN** the home screen is shown
- **THEN** the first-launch flag is set to false and subsequent launches skip the tutorial

### Requirement: Biometric gate
On non-first launches the app SHALL show a system biometric prompt (title "PassKey", subtitle "Log in using your biometric credential") if the device can authenticate with biometrics. If biometrics are unavailable (no hardware, hardware unavailable, none enrolled, or any other status) the app SHALL go straight to the home screen.

#### Scenario: Biometrics available
- **WHEN** the device reports `BIOMETRIC_SUCCESS`
- **THEN** the biometric prompt is shown

#### Scenario: Biometrics unavailable
- **WHEN** the device cannot authenticate with biometrics
- **THEN** the home screen opens with no authentication

#### Scenario: Authentication succeeds
- **WHEN** the biometric prompt reports success
- **THEN** no navigation is performed by the success callback (see Known Gaps)

#### Scenario: Authentication error
- **WHEN** the biometric prompt reports an error (including user cancel or lockout)
- **THEN** the app navigates to the home screen

### Requirement: Navigation after splash
Navigating from the splash to the home screen SHALL remove the splash from the back stack.

#### Scenario: Back from home
- **WHEN** the user presses back on the home screen
- **THEN** the app exits instead of returning to the splash

## Known Gaps (observed behavior, not endorsed)
- The biometric `onAuthenticationError` callback navigates to home, so cancelling or failing authentication **grants access** to the credential list.
- `onAuthenticationSucceeded` is not overridden, so successful authentication leaves the user on the splash screen.
- Device credential (PIN/pattern) fallback is not offered.
- There is no re-lock when the app returns from background.
