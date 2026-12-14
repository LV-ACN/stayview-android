# STAY-4 / JIRA-4: Redesign Room Listing Screen (Android)

**Type:** Story  
**Priority:** High  
**Sprint:** Sprint 24 — Q4 Refresh  
**Assignee:** Workshop Participant  
**Reporter:** Sarah Chen, Product Manager  
**Epic:** Guest Experience Modernization  
**Platform:** Android (Kotlin / Jetpack Compose)

Synthetic, no-MCP stand-in. Use with `figma-stay4-ios-design.png` (shared visual reference) and `figma-stay4-android-spec.md`. This replaces Atlassian MCP for participants unable to connect to Jira.

## Summary
Redesign the Android Room Listing screen to match the supplied Room Listing V2 reference. Introduce vertically stacked full-width cards with 16:9 hero artwork, amenity icons and multi-select filters, loyalty points, and a sold-out waitlist state. Gate the redesign behind `room-listing-v2`; V1 remains unchanged when disabled.

## Acceptance criteria
- **AC-1:** Each V2 room card has a 16:9 hero with a bottom dark gradient containing room name and nightly price, sourced from the Room model.
- **AC-2:** Show at most five amenity icons derived from `room.amenities`, with accessible descriptions; do not invent amenities.
- **AC-3:** Retain Category and Guests filters. Add horizontally scrolling amenity chips with multi-select **AND** matching, combined with the existing category and minimum-guest filters.
- **AC-4:** Show an amber `Earn ~{points} pts` badge only when `room.available && room.loyaltyDiscount`; points = `room.pricePerNight * 10`.
- **AC-5:** Unavailable rooms show a visually muted card, centered `Sold out` label and `Join Waitlist` button. Tapping the unavailable card must not navigate to room detail; the waitlist button records an intent without navigation.
- **AC-6:** Register `room-listing-v2` disabled by default in the Android feature-flag mechanism. An explicit debug/test override enables V2; the disabled state renders the existing V1 unchanged. Do not assume the iOS `-FF_ROOM_LISTING_V2 YES` launch argument works on Android.
- **AC-7:** Preserve existing screen-view and navigation analytics. Record `room_listing_amenity_filter_click` (amenity key), `room_listing_room_card_v2_click` (room_id, price), and `room_listing_waitlist_click` (room_id) on taps, without duplicate events.
- **AC-8:** Existing Android UI tests for V1 pass with the flag off; Compose UI tests verify V2 content, interactions, accessibility, and V1 fallback.
- **AC-9:** Unit tests cover AND filter semantics, category/guest combinations, loyalty arithmetic, available/sold-out behavior, and feature-flag states.
- **AC-10:** No material startup or scroll performance regression versus the repository baseline. If a documented baseline exists, use its thresholds; otherwise record and compare baseline and V2 measurements without inventing thresholds.

## Design
Reference screenshot: `docs/jira_figma_artifacts/figma-stay4-ios-design.png` (shared visual target; Android implementation uses Compose). Frame name for Android deliverables: **Room Listing V2 — Android**. If configured, use `figmaDesignUrl` and `figmaFrameName` in `docs/workshop-config.json`; do not assume an Android Figma frame URL exists.

Key changes: navy title, teal chips and links, Category and Guests controls, horizontally scrollable amenities, one-column room cards, 16:9 gradient hero, category pill, conditional amber loyalty badge, stars/rating, amenity icons, bed/guest information, sold-out waitlist overlay, and a bottom help strip.

## Technical notes
- Implement in the existing Android Room Listing screen/composable; introduce a separate `RoomCardV2` composable and preserve the V1 card implementation.
- Use Kotlin, Jetpack Compose, Material 3 components, `LazyColumn`, `LazyRow`/horizontal scrolling, `FilterChip`, `Button`, and `Modifier.clickable` only where appropriate.
- Reuse actual repository model, navigation, analytics, filter, and flag APIs. The iOS paths and SwiftUI APIs in the original reference are **not** Android file paths.
- Keep the existing screen heading `Our Rooms & Suites` and its test semantics. Expose stable test tags such as `roomCardV2_<id>` and accessible button labels.
- Prefer local illustration/gradient placeholders when the model has no image URL. Do not introduce image, review-count, or square-footage fields without a data source.
- Use a debug build configuration, instrumentation argument, or repository-supported flag override for deterministic test activation. Document the actual switch used.
- Maintain existing analytics naming conventions and avoid emitting both parent-card and child-button click events for one tap.

## Out of scope
Room Detail redesign, backend/network changes, fabricated room fields, dedicated tablet layout, and navigation chrome redesign.

## Definition of done
V2 matches the supplied screenshot's structure; all acceptance criteria pass; V1 remains unchanged when disabled; Android unit/UI tests and baseline performance checks are documented.
