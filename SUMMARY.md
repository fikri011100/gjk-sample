\# Product Requirements Document (PRD)

\## Customizable Transaction Summary Page – Android (Jetpack Compose)



\*\*Platform:\*\* Android  

\*\*Technology:\*\* Kotlin, Jetpack Compose  

\*\*Feature:\*\* Transaction Summary / Ride History Detail  

\*\*Version:\*\* 1.0



\---



\## 1. Overview



\### 1.1 Background



The application requires a transaction summary page that displays complete information about a completed transportation transaction.



Based on the provided GoRide and GoCar screenshots, the page consists of several UI sections, including transaction information, service information, driver information, trip details, payment details, promotional content, and action buttons.



Although both screens share a similar structure, some sections and their presentation differ depending on the transportation service and transaction type.



The objective is to build a reusable and customizable Transaction Summary Page using Kotlin Jetpack Compose. The UI must be configurable without requiring changes to the main screen implementation whenever a new service type or layout variation is introduced.



\### 1.2 Objectives



\- Create a reusable transaction summary screen using Jetpack Compose.

\- Support different transaction layouts using a shared component architecture.

\- Allow sections to be shown, hidden, reordered, and customized.

\- Support dynamic transaction information from API responses.

\- Support customizable colors, typography, spacing, icons, and promotional content.

\- Maintain consistent UI behavior across Android screen sizes.

\- Keep the bottom action area accessible while users scroll through the page.



\### 1.3 References



The implementation uses two UI references:



\*\*Reference A – GoRide transaction summary\*\*

\- Service branding and transaction status.

\- Driver rating section.

\- Driver profile and contact actions.

\- Missing-item information.

\- Pickup and destination information.

\- Payment summary.

\- Help and download receipt buttons.



\*\*Reference B – GoCar transaction summary\*\*

\- Service branding and transaction status.

\- Promotional and loyalty content.

\- Pickup and destination information.

\- Detailed payment breakdown.

\- Split payment action.

\- Help and download receipt buttons.



\---



\## 2. Scope



\### 2.1 In Scope



1\. Transaction summary screen layout.

2\. Reusable Jetpack Compose UI components.

3\. Dynamic transaction data rendering.

4\. Configurable section visibility and ordering.

5\. Configurable component styles.

6\. Dynamic payment breakdown.

7\. Sticky bottom action buttons.

8\. Multiple service layout variations.

9\. Responsive Android UI.

10\. Preview and testing support for different configurations.



\### 2.2 Out of Scope



\- Actual ride booking functionality.

\- Payment processing.

\- Driver location tracking.

\- Backend transaction management.

\- Actual receipt generation and PDF processing.

\- Backend implementation of promotional campaigns.

\- Driver rating submission logic.



These functions can be integrated through callbacks or existing application services.



\---



\## 3. User Interface Requirements



\### 3.1 Overall Screen Structure



The screen must consist of three main layout areas:



1\. \*\*Top Navigation:\*\* Back button and page title.

2\. \*\*Scrollable Content:\*\* Transaction information and configurable content sections.

3\. \*\*Sticky Bottom Action:\*\* Help, download receipt, and optional additional actions.



The top navigation and bottom action area should remain accessible while the content area scrolls.



\### 3.2 Component Structure



| Component | Description | Configurable |

|---|---|---|

| TopAppBar | Back button and page title | Yes |

| TransactionHeader | Service logo, service type, date, status, transaction ID | Yes |

| PromoSection | Promotional banner or loyalty information | Yes |

| RatingSection | Driver rating and star selection | Yes |

| DriverSection | Driver photo, name, vehicle, license plate, contact buttons | Yes |

| InformationBanner | Additional information or missing-item reminder | Yes |

| TripDetailSection | Pickup and destination information | Yes |

| PaymentDetailSection | Payment breakdown and payment methods | Yes |

| AdditionalAction | Split payment or additional transaction actions | Yes |

| BottomActionBar | Help and download receipt buttons | Yes |



Each component must be independent and reusable.



\---



\## 4. Functional Requirements



\### FR-01: Dynamic Transaction Header



Display transaction information based on the selected transaction.



Required data:

\- Service name.

\- Service logo.

\- Service category or label.

\- Transaction date.

\- Transaction time.

\- Transaction status.

\- Transaction reference number.



The component must support different service branding and status labels.



Example:



\*\*GoRide\*\*

\- GoRide Hemat

\- Senin, 26 Jan, 17:52

\- Sudah sampai tujuan



\*\*GoCar\*\*

\- GoCar Murah

\- 30 Nov, 07:11

\- Sudah sampai tujuan



\### FR-02: Customizable Sections



The main screen must support dynamic section configuration.



Each section must support:

\- Visibility control.

\- Display order.

\- Custom title.

\- Background color.

\- Text color.

\- Padding and spacing.

\- Optional divider.

\- Component-specific settings.



Example:



A GoRide layout can display:

\- Rating section.

\- Driver section.

\- Missing-item information.

\- Trip details.

\- Payment summary.



A GoCar layout can display:

\- Promotional section.

\- Trip details.

\- Detailed payment information.

\- Split payment action.



The screen must not require a separate hardcoded implementation for every service.



\### FR-03: Driver Information



Display:

\- Driver profile picture.

\- Driver name.

\- Vehicle type.

\- Vehicle registration number.

\- Phone call button.

\- Chat button.



Driver information must be optional because not every transaction type requires driver details.



Interaction:

\- Phone button invokes the configured call action.

\- Chat button invokes the configured chat action.



\### FR-04: Driver Rating



Display a configurable rating section.



Requirements:

\- Support 1–5 stars.

\- Support configurable title and descriptions.

\- Support selected and unselected star states.

\- Support enabling or disabling rating interaction.

\- Allow hiding the entire component.



\### FR-05: Trip Details



Display pickup and destination information.



Required fields:

\- Pickup label.

\- Pickup location.

\- Destination label.

\- Destination location.

\- Distance (optional).



The layout must support long addresses without overflowing the screen.



The pickup and destination indicators should be configurable through icons or custom assets.



\### FR-06: Payment Details



Support two payment presentation modes:



\*\*A. Compact Payment Summary\*\*



Example:

\- Bayar dengan GoPay Coins: 66

\- Bayar dengan GoPay Later: Rp9.434



\*\*B. Detailed Payment Breakdown\*\*



Example:

\- Biaya Perjalanan: Rp130.400

\- Biaya jasa aplikasi: Rp14.500

\- Ongkos tol: Rp9.500

\- Diskon Voucher: -Rp15.000

\- Total: Rp139.400

\- Bayar pakai PayLater: Rp139.236

\- Bayar pakai GoPay Coins: 164



Requirements:

\- Payment items must be dynamically generated.

\- Support positive and negative amounts.

\- Support different payment methods.

\- Support configurable labels and ordering.

\- Support optional dividers.

\- Support total amount highlighting.

\- Support optional currency and unit formatting.



\### FR-07: Promotional Section



Support configurable promotional content.



Requirements:

\- Optional promotional banner.

\- Custom image or illustration.

\- Custom title and description.

\- Optional CTA button.

\- Configurable background.

\- Configurable visibility.



The promotional section must not affect other components when disabled.



\### FR-08: Bottom Action Bar



The bottom action bar must remain fixed at the bottom of the screen.



Default actions:

1\. Bantuan.

2\. Download bukti.



Optional action:

\- Split payment.



Requirements:

\- Support one or multiple buttons.

\- Allow custom labels.

\- Allow custom icons.

\- Support outlined and filled button styles.

\- Support custom button colors.

\- Support loading and disabled states.

\- Allow actions to be hidden independently.



The bottom action area must account for Android system navigation insets.



\### FR-09: Customizable Layout



The screen configuration must support the following:



| Configuration | Expected Behavior |

|---|---|

| Section visibility | Show or hide individual sections |

| Section ordering | Change the sequence of sections |

| Section styling | Change background, text, and component appearance |

| Component spacing | Customize padding and margins |

| Typography | Customize text size and weight |

| Payment mode | Compact or detailed |

| Button configuration | Change label, style, and action |

| Service branding | Change logo, label, and theme |

| Promotional content | Change image, text, and CTA |



\---



\## 5. Technical Requirements



\### 5.1 Technology Stack



| Layer | Technology |

|---|---|

| Programming Language | Kotlin |

| UI Framework | Jetpack Compose |

| UI Architecture | MVVM |

| State Management | StateFlow |

| Dependency Injection | Existing application DI framework |

| Image Loading | Coil |

| Data Serialization | Kotlin Serialization or Gson |

| Design System | Material 3 with custom theme |



\### 5.2 Recommended Architecture



Use a component-based architecture.



Suggested package structure:



```text

transaction/

├── data/

│   ├── model/

│   │   ├── Transaction.kt

│   │   ├── Driver.kt

│   │   ├── TripDetail.kt

│   │   └── PaymentDetail.kt

│   └── repository/

│

├── domain/

│   ├── model/

│   └── usecase/

│

├── presentation/

│   ├── screen/

│   │   └── TransactionSummaryScreen.kt

│   │

│   ├── components/

│   │   ├── TransactionTopBar.kt

│   │   ├── TransactionHeader.kt

│   │   ├── PromoSection.kt

│   │   ├── RatingSection.kt

│   │   ├── DriverSection.kt

│   │   ├── InformationBanner.kt

│   │   ├── TripDetailSection.kt

│   │   ├── PaymentDetailSection.kt

│   │   └── BottomActionBar.kt

│   │

│   ├── config/

│   │   ├── TransactionUiConfig.kt

│   │   └── TransactionSectionConfig.kt

│   │

│   ├── viewmodel/

│   │   └── TransactionSummaryViewModel.kt

│   │

│   └── state/

│       └── TransactionSummaryUiState.kt

│

└── theme/

&#x20;   ├── Color.kt

&#x20;   ├── Type.kt

&#x20;   └── Shape.kt

```



\### 5.3 Data Model



Transaction data must be separated from UI configuration.



Example:



```kotlin

data class Transaction(

&#x20;   val id: String,

&#x20;   val serviceName: String,

&#x20;   val serviceLabel: String?,

&#x20;   val serviceLogo: String?,

&#x20;   val transactionDate: String,

&#x20;   val transactionTime: String,

&#x20;   val status: String,

&#x20;   val driver: Driver?,

&#x20;   val trip: TripDetail,

&#x20;   val payments: List<PaymentDetail>,

&#x20;   val ratingEnabled: Boolean = false

)



data class Driver(

&#x20;   val name: String,

&#x20;   val photoUrl: String?,

&#x20;   val vehicle: String?,

&#x20;   val plateNumber: String?,

&#x20;   val phoneNumber: String?

)



data class TripDetail(

&#x20;   val pickup: String,

&#x20;   val destination: String,

&#x20;   val distanceKm: Double?

)



data class PaymentDetail(

&#x20;   val label: String,

&#x20;   val amount: Long,

&#x20;   val type: PaymentType

)



enum class PaymentType {

&#x20;   FARE,

&#x20;   SERVICE\_FEE,

&#x20;   TOLL,

&#x20;   DISCOUNT,

&#x20;   TOTAL,

&#x20;   PAYMENT\_METHOD,

&#x20;   OTHER

}

```



The `amount` field should contain a numeric value rather than preformatted currency text. Formatting should be performed by the UI layer or a dedicated formatter.



\### 5.4 UI Configuration Model



Create a dedicated configuration model to control screen presentation.



Example:



```kotlin

data class TransactionUiConfig(

&#x20;   val pageTitle: String = "Rangkuman transaksi",

&#x20;   val sections: List<SectionConfig>,

&#x20;   val theme: TransactionTheme,

&#x20;   val bottomActions: List<ActionConfig>

)



data class SectionConfig(

&#x20;   val id: String,

&#x20;   val visible: Boolean = true,

&#x20;   val order: Int,

&#x20;   val title: String? = null,

&#x20;   val backgroundColor: Long? = null,

&#x20;   val showDivider: Boolean = true,

&#x20;   val padding: Int = 16

)



data class TransactionTheme(

&#x20;   val primaryColor: Long,

&#x20;   val backgroundColor: Long,

&#x20;   val textColor: Long,

&#x20;   val secondaryTextColor: Long

)



data class ActionConfig(

&#x20;   val id: String,

&#x20;   val label: String,

&#x20;   val style: ActionStyle,

&#x20;   val visible: Boolean = true,

&#x20;   val enabled: Boolean = true

)



enum class ActionStyle {

&#x20;   PRIMARY,

&#x20;   OUTLINED,

&#x20;   TEXT

}

```



For production, component-specific settings should be represented with typed configuration objects or a sealed configuration model rather than relying entirely on generic fields.



\### 5.5 Section Identification



Use stable section identifiers.



Example:



```kotlin

object TransactionSectionId {

&#x20;   const val HEADER = "header"

&#x20;   const val PROMO = "promo"

&#x20;   const val RATING = "rating"

&#x20;   const val DRIVER = "driver"

&#x20;   const val INFO\_BANNER = "info\_banner"

&#x20;   const val TRIP\_DETAIL = "trip\_detail"

&#x20;   const val PAYMENT\_DETAIL = "payment\_detail"

&#x20;   const val ADDITIONAL\_ACTION = "additional\_action"

}

```



The UI renderer should use these identifiers to determine which component to display.



\### 5.6 Compose Screen Implementation



Recommended screen structure:



```kotlin

@Composable

fun TransactionSummaryScreen(

&#x20;   transaction: Transaction,

&#x20;   config: TransactionUiConfig,

&#x20;   onBack: () -> Unit,

&#x20;   onHelp: () -> Unit,

&#x20;   onDownloadReceipt: () -> Unit,

&#x20;   onRatingSubmit: (Int) -> Unit,

&#x20;   onActionClick: (String) -> Unit

) {

&#x20;   Scaffold(

&#x20;       topBar = {

&#x20;           TransactionTopBar(

&#x20;               title = config.pageTitle,

&#x20;               onBack = onBack

&#x20;           )

&#x20;       },

&#x20;       bottomBar = {

&#x20;           BottomActionBar(

&#x20;               actions = config.bottomActions,

&#x20;               onActionClick = onActionClick

&#x20;           )

&#x20;       }

&#x20;   ) { innerPadding ->



&#x20;       LazyColumn(

&#x20;           modifier = Modifier

&#x20;               .fillMaxSize()

&#x20;               .padding(innerPadding)

&#x20;       ) {

&#x20;           // Render visible sections according

&#x20;           // to their configured order.

&#x20;       }

&#x20;   }

}

```



The actual implementation should render sections from the configuration instead of manually placing every component inside the screen.



Recommended renderer:



```kotlin

@Composable

fun TransactionSectionRenderer(

&#x20;   section: SectionConfig,

&#x20;   transaction: Transaction

) {

&#x20;   when (section.id) {

&#x20;       TransactionSectionId.HEADER -> {

&#x20;           TransactionHeaderSection(transaction)

&#x20;       }



&#x20;       TransactionSectionId.PROMO -> {

&#x20;           PromoSection()

&#x20;       }



&#x20;       TransactionSectionId.RATING -> {

&#x20;           RatingSection()

&#x20;       }



&#x20;       TransactionSectionId.DRIVER -> {

&#x20;           DriverSection(transaction.driver)

&#x20;       }



&#x20;       TransactionSectionId.TRIP\_DETAIL -> {

&#x20;           TripDetailSection(transaction.trip)

&#x20;       }



&#x20;       TransactionSectionId.PAYMENT\_DETAIL -> {

&#x20;           PaymentDetailSection(transaction.payments)

&#x20;       }

&#x20;   }

}

```



This example illustrates the rendering concept. Production components should receive their component-specific configuration and relevant callbacks.



\---



\## 6. Default Layout Configurations



The application should provide predefined configurations for different transaction types.



\### 6.1 Configuration A – GoRide Style



Default section order:



| Order | Section | Visibility |

|---|---|---|

| 1 | Transaction Header | Visible |

| 2 | Promotional Banner | Visible |

| 3 | Driver Rating | Visible |

| 4 | Driver Information | Visible |

| 5 | Information Banner | Visible |

| 6 | Trip Details | Visible |

| 7 | Payment Details | Visible |

| 8 | Bottom Action Bar | Visible |



Payment presentation: Compact.



Bottom actions:

\- Bantuan.

\- Download bukti.



\### 6.2 Configuration B – GoCar Style



Default section order:



| Order | Section | Visibility |

|---|---|---|

| 1 | Transaction Header | Visible |

| 2 | Promotional / Loyalty Section | Visible |

| 3 | Trip Details | Visible |

| 4 | Payment Details | Visible |

| 5 | Additional Action | Optional |

| 6 | Bottom Action Bar | Visible |



Payment presentation: Detailed.



Bottom actions:

\- Bantuan.

\- Download bukti.



Additional action:

\- Split payment.



\### 6.3 Important Customization Rule



The configurations above must be presets, not separate screen implementations.



Both configurations must use the same `TransactionSummaryScreen` and reusable UI components.



\---



\## 7. UI/UX Requirements



\### 7.1 Responsive Layout



\- Support common Android device widths.

\- Use `dp` for layout dimensions.

\- Use `sp` for typography.

\- Avoid fixed screen heights.

\- Use scrollable content for long transactions.

\- Prevent text and component overflow.

\- Support system status bar and navigation bar insets.



\### 7.2 Scrolling Behavior



The main content must be vertically scrollable.



The top app bar and bottom action bar should remain fixed.



When the bottom action bar is displayed, the last content section must not be hidden behind it.



Use `LazyColumn` to support dynamic section collections.



\### 7.3 Visual Consistency



\- Use shared typography definitions.

\- Use reusable spacing values.

\- Use centralized theme configuration.

\- Support custom images and icons.

\- Avoid hardcoding branding assets inside individual components.



\### 7.4 Accessibility



\- Provide content descriptions for meaningful icons.

\- Maintain readable text contrast.

\- Provide sufficiently large interactive touch targets.

\- Support Android font scaling.

\- Provide accessible labels for buttons.



\---



\## 8. Non-Functional Requirements



| Requirement | Description |

|---|---|

| Maintainability | Components must be independently maintainable |

| Reusability | Components should be usable on multiple transaction screens |

| Performance | Avoid unnecessary recompositions |

| Scalability | Support additional transaction service types |

| Reliability | Handle missing or optional transaction data |

| Responsiveness | Support different Android screen sizes |

| Testability | Support UI testing and Compose previews |



\---



\## 9. Testing Requirements



\### 9.1 UI Testing



Test the following:



1\. All configured sections are displayed correctly.

2\. Hidden sections are not rendered.

3\. Section ordering follows configuration.

4\. Optional driver information is handled correctly.

5\. Compact payment layout works correctly.

6\. Detailed payment layout works correctly.

7\. Long pickup and destination text does not overflow.

8\. Bottom actions remain accessible while scrolling.

9\. Buttons trigger the correct callbacks.

10\. Promotional content can be enabled or disabled.



\### 9.2 Configuration Testing



Verify the following scenarios:



| Scenario | Expected Result |

|---|---|

| Hide driver section | Driver section disappears |

| Hide rating section | Rating section disappears |

| Change section order | UI follows new order |

| Change theme color | Configured color is applied |

| Change payment mode | Payment layout changes |

| Add payment item | New item appears automatically |

| Remove promotional section | Remaining sections retain their layout |

| Disable an action | Action becomes disabled |

| Add a new section type | Renderer supports the new component |



\### 9.3 Device Testing



Test using:

\- Small Android screens.

\- Standard Android screens.

\- Large Android screens.

\- Different Android API levels.

\- Different font scaling settings.



\---



\## 10. Acceptance Criteria



The implementation is considered complete when:



1\. A single reusable Transaction Summary screen supports both reference layouts.

2\. The screen uses Kotlin Jetpack Compose.

3\. Transaction data is separated from UI configuration.

4\. Sections can be enabled or disabled without modifying the main screen.

5\. Sections can be reordered through configuration.

6\. Component appearance can be customized through configuration.

7\. Payment items are generated dynamically.

8\. Bottom action buttons remain fixed and functional.

9\. The UI handles optional and missing data.

10\. The implementation passes the defined UI and configuration tests.



\---



\## 11. Implementation Phases



| Phase | Task | Deliverable |

|---|---|---|

| 1 | Analyze UI references and define components | Component specification |

| 2 | Create transaction and UI configuration models | Kotlin data models |

| 3 | Build reusable Compose components | Component library |

| 4 | Implement dynamic section renderer | Configurable screen |

| 5 | Implement GoRide and GoCar presets | Two working layout variants |

| 6 | Implement interaction callbacks | Functional action buttons |

| 7 | Perform UI and device testing | Test results |

| 8 | Refinement and optimization | Production-ready screen |



\---



\## 12. Final Technical Recommendation



Use a \*\*data-driven, component-based architecture\*\*.



The main screen should only be responsible for:

\- Reading transaction data.

\- Reading UI configuration.

\- Ordering sections.

\- Rendering the appropriate components.

\- Handling user interactions through callbacks.



Each UI component should manage its own visual presentation and receive its configuration through parameters.



The recommended architecture is:



```text

Transaction Data

&#x20;      |

&#x20;      v

Transaction UI Configuration

&#x20;      |

&#x20;      v

TransactionSummaryScreen

&#x20;      |

&#x20;      v

Section Renderer

&#x20;      |

&#x20;      +---- Transaction Header

&#x20;      |

&#x20;      +---- Promo Section

&#x20;      |

&#x20;      +---- Rating Section

&#x20;      |

&#x20;      +---- Driver Section

&#x20;      |

&#x20;      +---- Trip Detail

&#x20;      |

&#x20;      +---- Payment Detail

&#x20;      |

&#x20;      +---- Additional Action

&#x20;      |

&#x20;      v

Sticky Bottom Action Bar

```



\*\*Important:\*\* Avoid creating separate screens such as `GoRideTransactionScreen` and `GoCarTransactionScreen`. Instead, create one shared screen with different configuration presets.



This approach allows new transaction layouts to be introduced by adding or updating configurations, while keeping the existing Jetpack Compose components reusable and maintainable.

