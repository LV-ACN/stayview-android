# Room Listing V2 — Android · AI design spec (offline)

Use this file **together with** the provided room-listing screenshot and `JIRA-4.md` (STAY-4). It is an Android/Jetpack Compose adaptation of the supplied iOS visual reference, not a claim that a separate Android Figma frame was exported. Jira acceptance criteria take precedence in case of conflict.

| Asset | Path or reference |
|---|---|
| Design frame name | `Room Listing V2 — Android` (proposed Android naming) |
| Visual reference | `docs/jira_figma_artifacts/figma-stay4-ios-design.png` (supplied screenshot) |
| Jira requirements | `JIRA-4.md` / `STAY-4` |
| Optional Figma configuration | `figmaDesignUrl`, `figmaFrameName` in `docs/workshop-config.json`, only if actually configured |
| Feature flag | `room-listing-v2`, default off; Android-specific test/debug override |
| Units | **dp** for Compose layout, **sp** for typography; not SwiftUI pt |

**Provenance:** Synthetic offline Android design specification based on the supplied image and iOS workshop artifacts. Check model and API names against the actual Android starter repository before coding.

## Prompt for an AI coding assistant
> Implement Room Listing V2 in the StayView Android Room Listing composable using Kotlin and Jetpack Compose. Use the screenshot for visual layout, this spec for component types/states, and STAY-4 acceptance criteria for behavior. Create a separate RoomCardV2 composable, retain the existing V1 implementation, use existing model/filter/navigation/analytics APIs, and gate V2 behind room-listing-v2 (off by default). Do not port SwiftUI APIs or iOS source paths.

## Component type legend
| Type | Compose implementation | Behavior |
|---|---|---|
| Text | `Text` | Static content |
| Picker | Material 3 dropdown (`ExposedDropdownMenuBox` or existing selector) | Single category choice |
| Stepper | Row of minus/count/plus `IconButton`s | Guests 1–4 |
| Chip | Material 3 `FilterChip` | Amenity toggle, multi-select |
| Image | `Box` with placeholder illustration/gradient or existing image loader | Non-interactive hero |
| Badge | `Surface` / `Text` overlay | Category and conditional loyalty |
| Link | `TextButton` / clickable text | Detail navigation on available rooms |
| Button | `Button` / `OutlinedButton` | Waitlist action |
| Decorative icon | Material icon or local vector asset | Amenity representation; accessibility description |

## Screen regions, top to bottom

### 1. Title and introduction
- Portrait Android screen, edge-to-edge content respecting status/navigation bar insets (`WindowInsets.safeDrawing` or scaffold padding).
- Small teal uppercase kicker: **STAY A LITTLE LONGER**.
- Large bold navy title: **Our Rooms & Suites**.
- Gray subtitle: **Find your perfect room for a memorable stay.**
- Screenshot uses a 393-pixel-wide visual reference; implement responsive sizing in **dp** rather than hardcoding screenshot pixels.

### 2. Primary filter bar
Two rounded outlined controls arranged side by side in compact portrait:

| Control | Display | Behavior |
|---|---|---|
| Category | `CATEGORY` / `All` / chevron | Options from the existing model, such as all, standard, deluxe, family, suite |
| Guests | `GUESTS` / minus / `2` / plus | Minimum guests, clamp 1–4, filter `room.maxGuests >= selectedGuests` |

Retain existing category and guest filter behavior. No bed-type or price filter is required.

### 3. Amenity filter
- Heading: **Refine by amenities**; helper: **Choose what matters to you**.
- Horizontal scroll row of rounded chips, approximately 34 dp tall; no forced wrapping.
- Visible screenshot examples: **Wifi**, **Breakfast**, **Sea View**, **Minibar**, **City View** (the last may be partially clipped).
- Full options, only where present in the sample model: `wifi`, `breakfast`, `sea view`, `minibar`, `garden view`, `lounge`, `butler`, `city view`, `sofa bed`.
- Inactive: white background, subtle neutral outline, navy text. Selected: pale teal fill, teal border/text.
- Multiple selected amenities are matched using **AND** (`selectedAmenities.all { it in room.amenities }`), combined with category and guest constraints. Compare normalized lowercase strings.
- Each toggle emits `room_listing_amenity_filter_click` with the amenity key and accessible selected state.

### 4. Results header
- Thin neutral divider.
- Left: **Rooms that feel like yours** (bold navy).
- Right: filtered result count, e.g. **4 stays**, computed from data (not hardcoded).
- If no rooms match, show a readable empty state and retain filters so users can recover.

### 5. Room card list
| Property | Target |
|---|---|
| Layout | One vertical column using `LazyColumn` |
| Horizontal margin | About 16 dp on each side |
| Card corners | About 16 dp |
| Gap between cards | About 16 dp |
| Hero ratio | **16:9** (`Modifier.aspectRatio(16f / 9f)`) |
| Hero content | Placeholder scene/gradient when no image field exists |
| Hero overlay | Bottom navy-to-transparent gradient containing name and price in white |
| Body | Rating, amenity icons, divider, bed/guests, CTA |

**Card anatomy:**
1. Top-left white capsule with uppercase room category.
2. Top-right amber loyalty capsule only for available eligible rooms.
3. Bottom hero overlay: room name left, `{currency} {pricePerNight} / night` right. Format currency appropriately; screenshot example `₹8,500 / night`.
4. Rating: gold star treatment and numeric `room.rating`, e.g. `4.6`. Do not add review count.
5. Up to five amenity icons in pale rounded tiles.
6. Divider, bed type and maximum guests from the model.
7. Teal footer CTA for available rooms: **View room details →**.

### Amenity-to-icon mapping (suggested)
| Amenity | Android icon approach |
|---|---|
| wifi | Wi-Fi icon |
| breakfast | Restaurant / dining icon |
| sea view | Waves / water icon |
| city view | Apartment / location-city icon |
| garden view | Park / nature icon |
| minibar | Local bar icon |
| lounge | Weekend / sofa icon |
| butler | Room service icon |
| sofa bed | Bed icon |

Use icons available in the project's Material icon dependency or bundled vector assets; do not assume every extended icon is installed. Icon labels should remain accessible.

## Card variants

### A. Available: Harbor King and Family Queen examples
- **Harbor King:** category `DELUXE`; sample screenshot price `₹8,500 / night`, rating `4.6`, King bed, 2 guests, amber `✦ Earn ~85K pts` badge when loyalty-eligible.
- **Family Queen:** category `FAMILY`; sample screenshot price `₹9,800 / night`, rating `4.4`, Queen bed, 4 guests, no loyalty badge in reference.
- Room detail navigation is enabled for available rooms only. Emit `room_listing_room_card_v2_click` with room ID and price on navigation tap.
- Loyalty points are calculated as `pricePerNight * 10`; abbreviated display is optional (85,000 → ~85K), but never use a fabricated points field.

### B. Unavailable: Skyline Suite example
- Screenshot: category `SUITE`; price `₹18,000 / night`; rating `4.9`; King bed; 4 guests.
- Muted gray hero/card appearance (reference intent ~60% opacity), while keeping labels and buttons readable.
- Centered bold **Sold out** and outlined teal **Join Waitlist** button on hero.
- No loyalty badge, even if loyaltyDiscount is true.
- Card and **Get notified when available →** text must not open detail. Waitlist button records `room_listing_waitlist_click`; any secondary CTA should invoke the same waitlist intent, not navigate.
- No actual waitlist backend is required by this story.

## Bottom help strip
Full-width rounded light-gray panel beneath the room list with circular information icon, **Need help choosing? Chat with us.**, and teal **Talk to our team →** action. Keep implementation lightweight; use an existing contact route if available, otherwise do not invent a backend workflow.

## Color and typography
| Role | Intent |
|---|---|
| Headings | Dark navy, bold |
| Body | Muted blue-gray |
| Primary interactive accent | Teal |
| Loyalty | Amber / golden orange |
| Card background | White with subtle outline |
| Hero name/price | White over dark gradient |
| Sold-out state | Desaturated gray overlay with high-contrast action |

Use existing Android theme tokens and Material 3 typography. Prioritize hierarchy, contrast, touch targets (ideally ≥48 dp), and accessible font scaling over literal pixel matching.

## Interaction and analytics
| Control | Action | Result |
|---|---|---|
| Category dropdown | Select category | Filter list |
| Guest stepper | Increase/decrease | Filter by min guests |
| Amenity chip | Toggle | AND-filter and analytics |
| Available card / detail CTA | Tap | Navigate to detail; card click analytics |
| Sold-out card background | Tap | No navigation |
| Join Waitlist | Tap | Waitlist intent analytics, no detail navigation |
| Loyalty badge | None | Informational only |

Preserve the repository's existing room-list screen-view event. Prevent double-counting from nested clickable elements.

## Adaptive and accessibility behavior
- Compact portrait: single column, horizontal amenity scrolling.
- Larger font scales: allow text to wrap and card height to grow; no clipped CTA.
- Landscape/tablet: sensible responsive layout only; specialized two-column design is out of scope.
- Respect system bars, TalkBack reading order, selected chip semantics, contrast, and stable Compose test tags (`roomCardV2_<id>`).

## Android codebase mapping (verify actual names)
| Area | Recommended integration |
|---|---|
| Listing screen | Existing Room Listing composable/screen |
| V2 card | New `RoomCardV2.kt` composable |
| Filters | Existing filter state/model + new selected amenity set |
| Flag | Existing feature flag registry / debug override |
| Data | Existing Room and sample room source |
| Analytics | Existing Android analytics abstraction |
| Tests | JVM unit tests and Compose instrumentation UI tests |

These are responsibilities, **not verified file paths**. Do not copy the iOS `StayView/Features/Rooms/*.swift` paths or `FeatureFlags.isEnabled(_:)` API into Android.

## Visual and functional validation checklist
- [ ] Heading and existing Category/Guests filters retained.
- [ ] Horizontal amenities row; multi-select AND filtering.
- [ ] Count reflects filtered rooms; empty state works.
- [ ] One-column cards with 16:9 heroes and bottom gradient.
- [ ] Category and conditional loyalty badges correctly positioned.
- [ ] Currency, price, rating, bed, guests and amenities sourced from model.
- [ ] No more than five amenity icons per card.
- [ ] Sold-out state shows waitlist, no detail navigation or loyalty badge.
- [ ] Help strip shown beneath list.
- [ ] Feature flag off restores unchanged V1.
- [ ] Analytics, accessibility, unit tests and UI tests pass.

## Offline workshop kit
- `JIRA-4.md` (Android story)
- `figma-stay4-android-spec.md` (this document)
- `figma-stay4-ios-design.png` (shared screenshot; optionally copy/rename to `figma-stay4-android-design.png` for Android distribution)
- `docs/workshop-config.json` (only validated flag and design references)
