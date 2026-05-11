# KASHTA-KALA: Complete Standard Operating Procedure (SOP)

## Master Development Document for AI-Assisted Android App Development

---

# DOCUMENT HEADER

```
Document Title:    Kashta-Kala Android App — Complete SOP & Build Instructions
Project Number:    MindMatrix VTU Internship Project #62
Version:           1.0 (Final)
Prepared For:      AI Code Generation Tool (Cursor / GitHub Copilot / Any AI IDE)
Platform:          Android (Kotlin + Android Studio)
Architecture:      MVVM + Room Database + Bottom Navigation
Total Screens:     6 Screens (4 Main + 2 Sub-screens)
```

---

# PART 1: PROJECT FOUNDATION

## 1.1 The Problem Being Solved

Local carpenters and furniture makers in small towns are highly skilled craftsmen but they face one critical business problem: **they cannot show modern furniture designs to their customers.** They rely on old printed catalogs or ask customers to imagine the final product from a verbal description. This leads to:

- Customer dissatisfaction when the final product does not match expectations
- Lost sales because customers cannot visualize modern designs
- No professional way to present a price estimate
- No digital portfolio to show past work to new customers

## 1.2 The Solution — What This App Does

**Kashta-Kala** (meaning "Wood Art" in Hindi) is a mobile sales tool built specifically for the local carpenter. It is NOT a complex enterprise app. It is a simple, visual, 4-screen tool that solves four specific problems:

| Problem | Solution Module |
|---|---|
| Cannot show modern designs | Design Catalog — pre-loaded furniture photos |
| Cannot estimate wood needed | Material Estimator — math formula tool |
| Cannot give professional quote | Price Quote Builder — cost calculator |
| Cannot show past work | My Portfolio — personal photo gallery |

## 1.3 Who Uses This App

**Primary User:** A local carpenter (may not be tech-savvy)
**Secondary User:** The carpenter's customer (views the screen alongside the carpenter)
**Usage Context:** In-person sales meeting, workshop, or customer's home

**This means the UI must be:**
- Large images (customer is viewing from a distance)
- Minimal text input (carpenter may type slowly)
- No complex menus (must be learnable in under 5 minutes)
- Works offline (no internet dependency)

---

# PART 2: COMPLETE TECHNICAL SPECIFICATION

## 2.1 Technology Stack (Do Not Deviate)

```
Language:          Kotlin (NOT Java)
IDE:               Android Studio (Hedgehog or newer)
Minimum SDK:       API 24 (Android 7.0) — covers 95%+ of devices
Target SDK:        API 34 (Android 14)
Architecture:      MVVM (Model-View-ViewModel)
Database:          Room DB (SQLite wrapper)
Image Loading:     Glide 4.15.1
Navigation:        Bottom Navigation Bar (Material Design)
Async Operations:  Kotlin Coroutines + LiveData
Build System:      Gradle (Kotlin DSL preferred)
```

## 2.2 Complete Project Folder Structure

The AI must create this exact folder structure. Do not add unnecessary complexity.

```
app/
├── src/
│   └── main/
│       ├── java/com/kashtakala/app/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── db/
│       │   │   │   ├── AppDatabase.kt
│       │   │   │   ├── dao/
│       │   │   │   │   ├── FavouriteDao.kt
│       │   │   │   │   ├── QuoteDao.kt
│       │   │   │   │   └── PortfolioDao.kt
│       │   │   │   └── entities/
│       │   │   │       ├── FavouriteEntity.kt
│       │   │   │       ├── QuoteEntity.kt
│       │   │   │       └── PortfolioEntity.kt
│       │   │   └── models/
│       │   │       └── FurnitureItem.kt
│       │   ├── ui/
│       │   │   ├── catalog/
│       │   │   │   ├── CatalogFragment.kt
│       │   │   │   ├── CatalogAdapter.kt
│       │   │   │   └── FurnitureDetailActivity.kt
│       │   │   ├── estimator/
│       │   │   │   └── EstimatorFragment.kt
│       │   │   ├── quote/
│       │   │   │   ├── QuoteFragment.kt
│       │   │   │   └── QuoteHistoryAdapter.kt
│       │   │   └── portfolio/
│       │   │       ├── PortfolioFragment.kt
│       │   │       └── PortfolioAdapter.kt
│       │   └── viewmodel/
│       │       ├── CatalogViewModel.kt
│       │       ├── EstimatorViewModel.kt
│       │       ├── QuoteViewModel.kt
│       │       └── PortfolioViewModel.kt
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_main.xml
│       │   │   ├── activity_furniture_detail.xml
│       │   │   ├── fragment_catalog.xml
│       │   │   ├── fragment_estimator.xml
│       │   │   ├── fragment_quote.xml
│       │   │   ├── fragment_portfolio.xml
│       │   │   ├── item_furniture_card.xml
│       │   │   ├── item_quote_history.xml
│       │   │   └── item_portfolio_photo.xml
│       │   ├── drawable/
│       │   ├── navigation/
│       │   │   └── bottom_nav_menu.xml
│       │   ├── values/
│       │   │   ├── colors.xml
│       │   │   ├── strings.xml
│       │   │   └── themes.xml
│       │   └── raw/
│       │       └── furniture_data.json
│       └── AndroidManifest.xml
└── build.gradle.kts
```

## 2.3 Complete build.gradle Dependencies

The AI must add ALL of these dependencies. Copy exactly:

```kotlin
// build.gradle.kts (Module: app)

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

android {
    namespace = "com.kashtakala.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.kashtakala.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Navigation (Bottom Nav)
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.6")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.6")

    // ViewModel + LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // Glide (Image Loading)
    implementation("com.github.bumptech.glide:glide:4.16.0")
    kapt("com.github.bumptech.glide:compiler:4.16.0")

    // Kotlin Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Activity Result API (for camera/gallery)
    implementation("androidx.activity:activity-ktx:1.8.2")
}
```

## 2.4 AndroidManifest.xml — Required Permissions

```xml
<manifest>
    <!-- Internet not needed — app is fully offline -->
    
    <!-- Camera Permission -->
    <uses-permission android:name="android.permission.CAMERA" />
    
    <!-- Storage Permissions -->
    <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"
        android:maxSdkVersion="32" />
    <uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />

    <application
        android:name=".KashtaKalaApplication"
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="Kashta-Kala"
        android:theme="@style/Theme.KashtaKala">

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".ui.catalog.FurnitureDetailActivity"
            android:exported="false"
            android:parentActivityName=".MainActivity" />

    </application>
</manifest>
```

---

# PART 3: DATABASE DESIGN (Room DB)

## 3.1 Entity 1 — FavouriteEntity

```kotlin
// data/db/entities/FavouriteEntity.kt
@Entity(tableName = "favourites")
data class FavouriteEntity(
    @PrimaryKey
    val furnitureId: Int,        // matches FurnitureItem.id
    val addedAt: Long = System.currentTimeMillis()
)
```

## 3.2 Entity 2 — QuoteEntity

```kotlin
// data/db/entities/QuoteEntity.kt
@Entity(tableName = "quotes")
data class QuoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val customerName: String,
    val materialCost: Double,
    val labourCost: Double,
    val totalCost: Double,
    val furnitureType: String,    // e.g., "Sofa", "Bed"
    val woodType: String,         // e.g., "Teak"
    val estimatedSqFt: Double,
    val createdAt: Long = System.currentTimeMillis(),
    val dateString: String        // human readable: "15 Jan 2025"
)
```

## 3.3 Entity 3 — PortfolioEntity

```kotlin
// data/db/entities/PortfolioEntity.kt
@Entity(tableName = "portfolio")
data class PortfolioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val photoUri: String,         // URI string of the image
    val caption: String = "",     // optional label
    val addedAt: Long = System.currentTimeMillis()
)
```

## 3.4 DAO Interfaces

```kotlin
// FavouriteDao.kt
@Dao
interface FavouriteDao {
    @Query("SELECT * FROM favourites")
    fun getAllFavourites(): LiveData<List<FavouriteEntity>>

    @Query("SELECT furnitureId FROM favourites")
    suspend fun getAllFavouriteIds(): List<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavourite(favourite: FavouriteEntity)

    @Query("DELETE FROM favourites WHERE furnitureId = :id")
    suspend fun removeFavourite(id: Int)

    @Query("SELECT COUNT(*) FROM favourites WHERE furnitureId = :id")
    suspend fun isFavourite(id: Int): Int
}

// QuoteDao.kt
@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes ORDER BY createdAt DESC")
    fun getAllQuotes(): LiveData<List<QuoteEntity>>

    @Insert
    suspend fun saveQuote(quote: QuoteEntity): Long

    @Delete
    suspend fun deleteQuote(quote: QuoteEntity)
}

// PortfolioDao.kt
@Dao
interface PortfolioDao {
    @Query("SELECT * FROM portfolio ORDER BY addedAt DESC")
    fun getAllPhotos(): LiveData<List<PortfolioEntity>>

    @Insert
    suspend fun addPhoto(photo: PortfolioEntity): Long

    @Delete
    suspend fun deletePhoto(photo: PortfolioEntity)
}
```

## 3.5 AppDatabase.kt

```kotlin
@Database(
    entities = [FavouriteEntity::class, QuoteEntity::class, PortfolioEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favouriteDao(): FavouriteDao
    abstract fun quoteDao(): QuoteDao
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashta_kala_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
```

---

# PART 4: DATA MODEL — Furniture Items

## 4.1 FurnitureItem Data Class

```kotlin
// data/models/FurnitureItem.kt
data class FurnitureItem(
    val id: Int,
    val name: String,           // "Modern L-Shape Sofa"
    val category: String,       // "Sofa", "Bed", "Cabinet"
    val imageResId: Int,        // R.drawable.sofa_01
    val description: String,
    val estimatedDays: Int,     // days to build
    val difficultyLevel: String // "Basic", "Intermediate", "Expert"
)
```

## 4.2 Pre-loaded Furniture Data (Static List)

The app must ship with at least 12 furniture items. This data is hardcoded in the ViewModel — no network call needed:

```kotlin
// Inside CatalogViewModel.kt
val furnitureList = listOf(
    FurnitureItem(1, "Modern L-Shape Sofa", "Sofa", R.drawable.sofa_lshape,
        "Contemporary L-shaped sofa with cushioned armrests", 7, "Intermediate"),
    FurnitureItem(2, "3-Seater Fabric Sofa", "Sofa", R.drawable.sofa_3seater,
        "Classic 3-seater with wooden legs", 5, "Basic"),
    FurnitureItem(3, "King Size Platform Bed", "Bed", R.drawable.bed_platform,
        "Low-profile platform bed with headboard", 6, "Intermediate"),
    FurnitureItem(4, "Single Bed with Storage", "Bed", R.drawable.bed_storage,
        "Single bed with pull-out drawer storage", 4, "Basic"),
    FurnitureItem(5, "Sliding Door Wardrobe", "Cabinet", R.drawable.wardrobe_sliding,
        "6-door sliding wardrobe with mirror", 8, "Expert"),
    FurnitureItem(6, "TV Entertainment Unit", "Cabinet", R.drawable.tv_unit,
        "Wall-mounted TV unit with shelves", 4, "Basic"),
    FurnitureItem(7, "Study Desk with Bookshelf", "Desk", R.drawable.desk_study,
        "L-shaped study desk with built-in bookshelf", 5, "Intermediate"),
    FurnitureItem(8, "Dining Table 6-Seater", "Table", R.drawable.dining_6seater,
        "Rectangular dining table with 6 chairs", 6, "Intermediate"),
    FurnitureItem(9, "Shoe Rack Cabinet", "Cabinet", R.drawable.shoe_rack,
        "Tall shoe rack with 8 shelves", 3, "Basic"),
    FurnitureItem(10, "Dressing Table with Mirror", "Table", R.drawable.dressing_table,
        "Vanity dressing table with large mirror", 4, "Basic"),
    FurnitureItem(11, "Corner Bookshelf", "Cabinet", R.drawable.bookshelf_corner,
        "5-tier corner bookshelf", 3, "Basic"),
    FurnitureItem(12, "Coffee Table Set", "Table", R.drawable.coffee_table,
        "Center table with 2 side tables", 4, "Intermediate")
)
```

**IMPORTANT NOTE FOR AI:** All image resources (R.drawable.sofa_lshape, etc.) must be placeholder images added to the `res/drawable` folder. Use furniture-related royalty-free images or Material Design placeholder drawables. The images are the MOST important visual element of this app.

---

# PART 5: SCREEN-BY-SCREEN DETAILED SPECIFICATION

---

## SCREEN 1: DESIGN CATALOG (Tab 1 — Home)

### Purpose
This is the first screen the carpenter opens. It shows a visual gallery of modern furniture designs. The carpenter scrolls through this with the customer to choose a style they like.

### UI Generation Prompt (for Google Stitch / v0 / Figma AI)
```
Design an Android mobile app screen called "Design Catalog" for a carpenter's sales tool app 
called Kashta-Kala. 

LAYOUT REQUIREMENTS:
- Top: App bar with title "Kashta-Kala" in a warm brown/wood color (#5D4037)
- Main body: 2-column grid of furniture image cards using RecyclerView
- Each card: Large image (takes 80% of card height), furniture name below in small bold text
- Each card: Small heart icon (♥) in top-right corner of image — unfilled by default, 
  filled red when favourited
- Bottom: Material Design Bottom Navigation Bar with 4 tabs: 
  [Catalog icon] [Estimator icon] [Quote icon] [Portfolio icon]
- Optional: Floating Action Button (FAB) with filter icon to filter by category

COLOR SCHEME: Warm wood tones — Primary: #5D4037 (Brown), Accent: #FF8F00 (Amber), 
Background: #FFF8F5 (Warm White)

STYLE: Visual-heavy. Images dominate. Minimal text. Clean and modern. 
Professional enough to show to customers.
```

### XML Layout Specification — fragment_catalog.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<CoordinatorLayout>
    
    <!-- Toolbar -->
    <AppBarLayout>
        <Toolbar
            title="Kashta-Kala"
            subtitle="Design Catalog"
            backgroundColor="#5D4037"
            titleTextColor="#FFFFFF" />
        
        <!-- Category Filter Chips (horizontal scrollable) -->
        <HorizontalScrollView>
            <ChipGroup>
                <Chip text="All" />
                <Chip text="Sofa" />
                <Chip text="Bed" />
                <Chip text="Cabinet" />
                <Chip text="Table" />
                <Chip text="Desk" />
            </ChipGroup>
        </HorizontalScrollView>
    </AppBarLayout>

    <!-- Main Grid -->
    <RecyclerView
        id="@+id/rvCatalog"
        layoutManager="GridLayoutManager"
        spanCount="2"
        padding="8dp" />

    <!-- Empty State (visible when no items) -->
    <LinearLayout
        id="@+id/layoutEmpty"
        visibility="gone">
        <ImageView src="@drawable/ic_furniture_empty" />
        <TextView text="No designs found" />
    </LinearLayout>

</CoordinatorLayout>
```

### XML Layout Specification — item_furniture_card.xml

```xml
<!-- Each card in the grid -->
<MaterialCardView
    cornerRadius="12dp"
    elevation="4dp"
    margin="6dp">

    <ConstraintLayout>
        
        <!-- Furniture Image — takes 75% of card height -->
        <ImageView
            id="@+id/imgFurniture"
            scaleType="centerCrop"
            height="200dp"
            width="match_parent" />

        <!-- Heart/Favourite Icon — top right overlay on image -->
        <ImageView
            id="@+id/imgHeart"
            src="@drawable/ic_heart_outline"
            size="28dp"
            tint="#FF5252"
            position="top_end"
            margin="8dp" />

        <!-- Furniture Name -->
        <TextView
            id="@+id/tvFurnitureName"
            textStyle="bold"
            textSize="13sp"
            padding="8dp" />

        <!-- Category Tag -->
        <TextView
            id="@+id/tvCategory"
            textSize="11sp"
            textColor="#888888"
            paddingBottom="8dp" />

    </ConstraintLayout>
</MaterialCardView>
```

### CatalogAdapter.kt Logic

```kotlin
class CatalogAdapter(
    private val onItemClick: (FurnitureItem) -> Unit,
    private val onFavouriteClick: (FurnitureItem, Boolean) -> Unit
) : RecyclerView.Adapter<CatalogAdapter.ViewHolder>() {

    private var items = listOf<FurnitureItem>()
    private var favouriteIds = setOf<Int>()

    fun submitList(newItems: List<FurnitureItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    fun updateFavourites(ids: Set<Int>) {
        favouriteIds = ids
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        val isFavourite = item.id in favouriteIds

        // Load image with Glide
        Glide.with(holder.itemView)
            .load(item.imageResId)
            .centerCrop()
            .placeholder(R.drawable.placeholder_furniture)
            .into(holder.binding.imgFurniture)

        // Set heart icon state
        holder.binding.imgHeart.setImageResource(
            if (isFavourite) R.drawable.ic_heart_filled 
            else R.drawable.ic_heart_outline
        )

        // Click listeners
        holder.itemView.setOnClickListener { onItemClick(item) }
        holder.binding.imgHeart.setOnClickListener {
            onFavouriteClick(item, !isFavourite)
        }
    }
}
```

### CatalogViewModel.kt Logic

```kotlin
class CatalogViewModel(application: Application) : AndroidViewModel(application) {
    
    private val db = AppDatabase.getDatabase(application)
    private val favouriteDao = db.favouriteDao()

    // Static furniture list (pre-loaded)
    val allFurnitureItems = furnitureList  // the list defined in Part 4.2

    // Live favourites from database
    val favouriteIds: LiveData<Set<Int>> = favouriteDao.getAllFavourites()
        .map { list -> list.map { it.furnitureId }.toSet() }

    // Category filter
    private val _selectedCategory = MutableLiveData("All")
    
    val filteredItems: LiveData<List<FurnitureItem>> = _selectedCategory.map { category ->
        if (category == "All") allFurnitureItems
        else allFurnitureItems.filter { it.category == category }
    }

    fun toggleFavourite(item: FurnitureItem, addToFavourite: Boolean) {
        viewModelScope.launch {
            if (addToFavourite) {
                favouriteDao.addFavourite(FavouriteEntity(item.id))
            } else {
                favouriteDao.removeFavourite(item.id)
            }
        }
    }

    fun filterByCategory(category: String) {
        _selectedCategory.value = category
    }
}
```

### Sub-Screen 1A: Furniture Detail Screen

**Trigger:** User taps on any furniture image card

**Purpose:** Full-screen view of the furniture design with details and a button to go to Estimator

**Layout — activity_furniture_detail.xml:**
```
SCREEN LAYOUT (top to bottom):
┌─────────────────────────────────────┐
│ ← Back Button                       │
│                                     │
│  [LARGE FURNITURE IMAGE — 50% of   │
│   screen height, full width]        │
│                                     │
│  ♥ [Furniture Name — Large Bold]   │
│  Category Tag                       │
│  ─────────────────────────────      │
│  Description text                   │
│  Estimated build time: X days       │
│  Difficulty: Intermediate           │
│  ─────────────────────────────      │
│                                     │
│  [ESTIMATE MATERIALS FOR THIS]      │
│  [━━━━━━━━━ Button ━━━━━━━━━━]     │
│                                     │
└─────────────────────────────────────┘
```

**"Estimate Materials" Button Action:**
- Passes `furnitureItem.name` and `furnitureItem.category` as Intent extras to MainActivity
- MainActivity switches to Estimator tab and pre-fills the furniture type field

---

## SCREEN 2: MATERIAL ESTIMATOR (Tab 2)

### Purpose
The carpenter inputs the dimensions of the furniture the customer wants. The app calculates how much wood (in square feet) is needed. This prevents over-buying or under-buying wood.

### UI Generation Prompt (for Google Stitch / v0 / Figma AI)
```
Design an Android utility screen called "Material Estimator" for a carpenter app called 
Kashta-Kala.

LAYOUT REQUIREMENTS (top to bottom):
- App bar: "Material Estimator" title with wood-colored background (#5D4037)
- Section 1 — Dimensions Input:
  * Label: "Enter Furniture Dimensions"
  * Three input fields in a row or stacked: Length (ft), Width (ft), Height (ft)
  * All fields: numeric keyboard, hint text showing unit (e.g., "Length in feet")
  * Unit toggle: small toggle button to switch between Feet and Inches
- Section 2 — Wood Selection:
  * Label: "Select Wood Type"
  * Dropdown spinner with options: Plywood, Solid Wood, MDF, Teak
  * Below dropdown: small info text showing wastage % for selected wood
- Section 3 — Action:
  * Large orange "CALCULATE" button, full width, 56dp height
- Section 4 — Result Card (appears after calculation):
  * MaterialCardView with light amber background
  * Shows: Base Area, Volume, Wastage %, Total Material Needed
  * Bold large number showing final sq ft needed
  * Button: "Create Quote with These Numbers" (navigates to Tab 3)

COLOR SCHEME: Same as app — Brown primary, Amber accent, Warm white background
STYLE: Functional, clean, numeric-focused. No unnecessary decorations.
```

### Material Calculation Logic (CRITICAL — Must Be Accurate)

```kotlin
// EstimatorViewModel.kt

data class EstimationResult(
    val baseArea: Double,       // L × W
    val volume: Double,         // L × W × H
    val wastagePercent: Int,    // 10, 15, or 20
    val wastageAmount: Double,  // baseArea × (wastage/100)
    val totalMaterial: Double,  // baseArea + wastageAmount
    val woodType: String,
    val unit: String            // "sq ft" or "sq m"
)

// Wastage percentages by wood type
val wastageMap = mapOf(
    "Plywood"    to 10,   // 10% wastage
    "MDF"        to 12,   // 12% wastage  
    "Solid Wood" to 15,   // 15% wastage
    "Teak"       to 20    // 20% wastage (most expensive, most careful)
)

fun calculate(
    lengthFt: Double, 
    widthFt: Double, 
    heightFt: Double, 
    woodType: String
): EstimationResult {
    
    val baseArea = lengthFt * widthFt          // sq ft
    val volume = lengthFt * widthFt * heightFt  // cubic ft
    val wastagePercent = wastageMap[woodType] ?: 10
    val wastageAmount = baseArea * (wastagePercent / 100.0)
    val totalMaterial = baseArea + wastageAmount

    return EstimationResult(
        baseArea = String.format("%.2f", baseArea).toDouble(),
        volume = String.format("%.2f", volume).toDouble(),
        wastagePercent = wastagePercent,
        wastageAmount = String.format("%.2f", wastageAmount).toDouble(),
        totalMaterial = String.format("%.2f", totalMaterial).toDouble(),
        woodType = woodType,
        unit = "sq ft"
    )
}

// VALIDATION LOGIC — Must check before calculating
fun validateInputs(length: String, width: String, height: String): String? {
    if (length.isBlank() || width.isBlank() || height.isBlank()) 
        return "Please fill all dimension fields"
    if (length.toDoubleOrNull() == null || length.toDouble() <= 0)
        return "Length must be a positive number"
    if (width.toDoubleOrNull() == null || width.toDouble() <= 0)
        return "Width must be a positive number"
    if (height.toDoubleOrNull() == null || height.toDouble() <= 0)
        return "Height must be a positive number"
    if (length.toDouble() > 50 || width.toDouble() > 50)
        return "Dimensions seem too large. Please check values."
    return null  // null means valid
}
```

### TEST CASE — AI Must Verify This Works

```
INPUT:  Length = 10 ft, Width = 8 ft, Height = 0.5 ft, Wood = Plywood
EXPECTED OUTPUT:
  Base Area    = 80 sq ft   (10 × 8)
  Volume       = 40 cu ft   (10 × 8 × 0.5)
  Wastage      = 10%
  Wastage Amt  = 8 sq ft    (80 × 0.10)
  TOTAL        = 88 sq ft   (80 + 8)
```

### Result Display Card Layout

```
┌─────────────────────────────────┐
│ 🪵 Estimation Result            │
│ ─────────────────────────────── │
│ Base Area:          80.00 sq ft │
│ Volume:             40.00 cu ft │
│ Wood Type:          Plywood     │
│ Wastage (10%):       8.00 sq ft │
│ ─────────────────────────────── │
│ TOTAL NEEDED:                   │
│        88.00 sq ft              │  ← Large bold text
│                                 │
│ [  CREATE QUOTE WITH THIS  ]    │  ← Amber button
└─────────────────────────────────┘
```

### "Create Quote" Button Behavior
When tapped, it must:
1. Navigate to Tab 3 (Price Quote)
2. Pass `totalMaterial` value (88.00) to the Quote screen
3. Quote screen receives this and pre-fills the material quantity field

---

## SCREEN 3: PRICE QUOTE BUILDER (Tab 3)

### Purpose
After estimating wood, the carpenter needs to give the customer a total price. This screen calculates the cost and saves it as a record.

### UI Generation Prompt (for Google Stitch / v0 / Figma AI)
```
Design an Android screen called "Price Quote Builder" for a carpenter app called Kashta-Kala.

LAYOUT REQUIREMENTS — this screen has TWO sections stacked vertically with a divider:

TOP SECTION — Quote Input Form:
- Title: "Build a New Quote"
- Input: Customer Name (text field)
- Input: Furniture Type (pre-filled if coming from Estimator, else editable text)
- Input: Material Quantity (sq ft — pre-filled from Estimator result)
- Input: Material Cost per sq ft (₹ — numeric)
- Input: Labour Rate per day (₹ — numeric)
- Input: Number of Days to Build (numeric)
- Auto-calculated display: "Material Cost Total = qty × rate"
- Auto-calculated display: "Labour Cost Total = days × rate"
- Large display: "TOTAL ESTIMATE: ₹ XXXXX" — prominent, bold, large font
- Button: "SAVE QUOTE" — full width, brown background

BOTTOM SECTION — Quote History:
- Title: "Saved Quotes"
- RecyclerView list of all saved quotes
- Each list item: Customer name, furniture type, total price, date
- Swipe left to delete a quote
- Tap to view quote details

COLOR SCHEME: Brown and amber. Professional look. 
STYLE: Clean invoice/form style. Customer-facing — must look trustworthy.
```

### Quote Calculation Logic

```kotlin
// QuoteViewModel.kt

data class QuoteCalculation(
    val materialTotal: Double,    // materialQty × materialCostPerSqFt
    val labourTotal: Double,      // labourRatePerDay × numberOfDays
    val grandTotal: Double        // materialTotal + labourTotal
)

fun calculateQuote(
    materialQty: Double,          // from Estimator (e.g., 88.0 sq ft)
    materialCostPerSqFt: Double,  // carpenter inputs (e.g., ₹50 per sq ft)
    labourRatePerDay: Double,     // carpenter inputs (e.g., ₹800 per day)
    numberOfDays: Int             // carpenter inputs (e.g., 7 days)
): QuoteCalculation {
    val materialTotal = materialQty * materialCostPerSqFt
    val labourTotal = labourRatePerDay * numberOfDays
    val grandTotal = materialTotal + labourTotal
    
    return QuoteCalculation(
        materialTotal = materialTotal,
        labourTotal = labourTotal,
        grandTotal = grandTotal
    )
}

// EXAMPLE:
// materialQty = 88 sq ft × ₹50/sqft = ₹4,400
// labourRate  = ₹800/day × 7 days   = ₹5,600
// TOTAL       = ₹4,400 + ₹5,600     = ₹10,000
```

### Quote Form Validation

```kotlin
fun validateQuoteForm(
    customerName: String,
    materialQty: String,
    materialCost: String,
    labourRate: String,
    days: String
): String? {
    if (customerName.isBlank()) return "Customer name is required"
    if (materialQty.isBlank() || materialQty.toDoubleOrNull() == null)
        return "Enter valid material quantity"
    if (materialCost.isBlank() || materialCost.toDoubleOrNull() == null)
        return "Enter valid material cost per sq ft"
    if (labourRate.isBlank() || labourRate.toDoubleOrNull() == null)
        return "Enter valid labour rate"
    if (days.isBlank() || days.toIntOrNull() == null || days.toInt() < 1)
        return "Enter valid number of days"
    return null
}
```

### Quote History Item Layout — item_quote_history.xml

```
Each item in the saved quotes list looks like:
┌────────────────────────────────────────┐
│ 👤 Ramesh Kumar          15 Jan 2025  │
│    3-Seater Sofa • Teak               │
│    ─────────────────────────────────  │
│    Material: ₹4,400  Labour: ₹5,600  │
│                           TOTAL: ₹10,000 ← Bold amber │
│                              [Share] [Delete]          │
└────────────────────────────────────────┘
```

### Save Quote Function

```kotlin
fun saveQuote(
    customerName: String,
    furnitureType: String,
    woodType: String,
    estimatedSqFt: Double,
    materialCost: Double,
    labourCost: Double
) {
    viewModelScope.launch {
        val total = materialCost + labourCost
        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        
        val quote = QuoteEntity(
            customerName = customerName,
            furnitureType = furnitureType,
            woodType = woodType,
            estimatedSqFt = estimatedSqFt,
            materialCost = materialCost,
            labourCost = labourCost,
            totalCost = total,
            dateString = dateFormat.format(Date())
        )
        quoteDao.saveQuote(quote)
        // Post success message to UI
        _saveSuccess.postValue(true)
    }
}
```

---

## SCREEN 4: MY PORTFOLIO (Tab 4)

### Purpose
The carpenter uploads photos of their own real finished work. When showing the app to new customers, they can see both the "design catalog" (what is possible) AND the "portfolio" (what this specific carpenter has actually built).

### UI Generation Prompt (for Google Stitch / v0 / Figma AI)
```
Design an Android screen called "My Portfolio" for a carpenter's personal gallery in 
an app called Kashta-Kala.

LAYOUT REQUIREMENTS (top to bottom):
- App bar: "My Portfolio" title
- Top Action Area:
  * Two buttons side by side: 
    📷 "Camera" button (outlined style) and 🖼️ "Gallery" button (outlined style)
  * OR a single "Add Photo +" FAB in the bottom-right corner
- Empty State (when no photos added):
  * Centered illustration and text: "Your work gallery is empty"
  * Subtext: "Tap + to add photos of your finished furniture"
- Main Grid (when photos exist):
  * StaggeredGridLayoutManager OR GridLayoutManager with 2 columns
  * Each photo takes equal space in the grid
  * Photos fill the screen visually — NO large borders or margins
  * Long-press on any photo shows a delete confirmation dialog
- Each photo item: Just the image — no text overlay needed

STYLE: Instagram-like photo grid. Clean, minimal. Photos are the hero content.
BEHAVIOR NOTE: This is LOCAL ONLY. Photos are stored on device, not uploaded to cloud.
```

### Portfolio Image Picker Logic

```kotlin
// PortfolioFragment.kt — Image picker setup

// Request camera/gallery permissions properly
private val requestPermissionLauncher = registerForActivityResult(
    ActivityResultContracts.RequestMultiplePermissions()
) { permissions ->
    val cameraGranted = permissions[Manifest.permission.CAMERA] ?: false
    val storageGranted = permissions[Manifest.permission.READ_MEDIA_IMAGES] ?: false
    
    if (cameraGranted || storageGranted) {
        showPhotoSourceDialog()
    } else {
        showPermissionDeniedMessage()
    }
}

// Gallery picker
private val galleryLauncher = registerForActivityResult(
    ActivityResultContracts.GetContent()
) { uri: Uri? ->
    uri?.let { 
        // Take persistent permission for this URI
        context?.contentResolver?.takePersistableUriPermission(
            it, Intent.FLAG_GRANT_READ_URI_PERMISSION
        )
        viewModel.addPhoto(it.toString()) 
    }
}

// Camera capture
private val cameraLauncher = registerForActivityResult(
    ActivityResultContracts.TakePicture()
) { success: Boolean ->
    if (success) {
        tempCameraUri?.let { viewModel.addPhoto(it.toString()) }
    }
}

// Show dialog to choose Camera or Gallery
private fun showPhotoSourceDialog() {
    MaterialAlertDialogBuilder(requireContext())
        .setTitle("Add Photo")
        .setItems(arrayOf("📷 Take Photo", "🖼️ Choose from Gallery")) { _, which ->
            when (which) {
                0 -> openCamera()
                1 -> galleryLauncher.launch("image/*")
            }
        }
        .show()
}

// Long press to delete
// In PortfolioAdapter: 
holder.binding.imgPhoto.setOnLongClickListener {
    showDeleteConfirmation(item)
    true
}
```

### PortfolioViewModel.kt

```kotlin
class PortfolioViewModel(application: Application) : AndroidViewModel(application) {
    
    private val portfolioDao = AppDatabase.getDatabase(application).portfolioDao()
    
    val allPhotos: LiveData<List<PortfolioEntity>> = portfolioDao.getAllPhotos()

    fun addPhoto(uriString: String) {
        viewModelScope.launch {
            portfolioDao.addPhoto(PortfolioEntity(photoUri = uriString))
        }
    }

    fun deletePhoto(photo: PortfolioEntity) {
        viewModelScope.launch {
            portfolioDao.deletePhoto(photo)
        }
    }
}
```

---

# PART 6: NAVIGATION & SCREEN CONNECTION MAP

## 6.1 Navigation Architecture

```
MainActivity.kt
    │
    ├── Bottom Navigation Bar (always visible at bottom)
    │        │
    │        ├── Tab 1: CatalogFragment      (R.id.nav_catalog)
    │        ├── Tab 2: EstimatorFragment    (R.id.nav_estimator)
    │        ├── Tab 3: QuoteFragment        (R.id.nav_quote)
    │        └── Tab 4: PortfolioFragment    (R.id.nav_portfolio)
    │
    └── FurnitureDetailActivity (launched from CatalogFragment via Intent)
```

## 6.2 Complete Navigation Flow Diagram

```
APP LAUNCH
    │
    ▼
[SPLASH / MainActivity loads]
    │
    ▼
┌─────────────────────────────────────────────────────────┐
│                  DESIGN CATALOG (Tab 1)                  │
│                                                         │
│  [Furniture Grid - 2 columns]                           │
│  • Tap ♥ heart → toggleFavourite() → saves to Room DB   │
│  • Tap image → opens FurnitureDetailActivity            │
│  • Tap Category chip → filters the grid                 │
│                                                         │
└─────────────────────────────────────────────────────────┘
    │                           │
    │ Tap image card            │ Tap bottom nav tab
    ▼                           ▼
┌─────────────────────┐   ┌────────────────────────────────┐
│ FURNITURE DETAIL     │   │   MATERIAL ESTIMATOR (Tab 2)  │
│ (Full screen)        │   │                                │
│                      │   │ [Input: L, W, H dimensions]    │
│ Large image          │   │ [Dropdown: Wood type]          │
│ Name + Description   │   │ [CALCULATE button]             │
│ Build time           │   │                                │
│                      │   │ Results Card:                  │
│ [ESTIMATE MATERIALS] │──▶│ • Base area, volume           │
│  button              │   │ • Wastage %, total material    │
└─────────────────────┘   │                                │
    │ back button          │ [CREATE QUOTE] button          │
    ▼                      │        │                       │
[CatalogFragment]          └────────┼───────────────────────┘
                                    │
                    passes totalSqFt value (e.g., 88.0)
                                    │
                                    ▼
                    ┌───────────────────────────────────┐
                    │    PRICE QUOTE BUILDER (Tab 3)    │
                    │                                   │
                    │ [Customer Name input]             │
                    │ [Material qty — PRE-FILLED 88.0]  │
                    │ [Material cost/sqft input]        │
                    │ [Labour rate/day input]           │
                    │ [Number of days input]            │
                    │                                   │
                    │ Live calculated total: ₹10,000    │
                    │                                   │
                    │ [SAVE QUOTE] button               │
                    │         │                         │
                    │         ▼                         │
                    │  [Quote History List]             │
                    │  Swipe left to delete             │
                    │  Tap to view details              │
                    └───────────────────────────────────┘

┌───────────────────────────────────┐
│      MY PORTFOLIO (Tab 4)        │
│                                   │
│ (Operates independently)          │
│                                   │
│ [+ Add Photo button/FAB]          │
│         │                         │
│    ┌────┴────┐                    │
│    │         │                    │
│  Camera   Gallery                 │
│  picker    picker                 │
│    │         │                    │
│    └────┬────┘                    │
│         ▼                         │
│  [Photo Grid — 2 columns]        │
│  Long press → Delete dialog      │
└───────────────────────────────────┘
```

## 6.3 Data Passing Between Screens

### Path 1: Catalog → Detail → Estimator
```kotlin
// In CatalogAdapter — tap on card:
val intent = Intent(context, FurnitureDetailActivity::class.java).apply {
    putExtra("FURNITURE_ID", item.id)
    putExtra("FURNITURE_NAME", item.name)
    putExtra("FURNITURE_CATEGORY", item.category)
}
context.startActivity(intent)

// In FurnitureDetailActivity — tap "Estimate Materials":
// Uses setResult() to return to MainActivity and switch tab
val resultIntent = Intent().apply {
    putExtra("GO_TO_ESTIMATOR", true)
    putExtra("FURNITURE_NAME", furnitureName)
}
setResult(Activity.RESULT_OK, resultIntent)
finish()
```

### Path 2: Estimator → Quote (with data)
```kotlin
// In EstimatorFragment — tap "Create Quote":
// Store result in shared ViewModel OR use SharedPreferences

// RECOMMENDED: Use a SharedViewModel accessible from both fragments
class SharedDataViewModel : ViewModel() {
    val estimatedSqFt = MutableLiveData<Double>()
    val furnitureTypeForQuote = MutableLiveData<String>()
    val woodTypeForQuote = MutableLiveData<String>()
}

// In EstimatorFragment after calculation:
sharedViewModel.estimatedSqFt.value = result.totalMaterial
bottomNavigation.selectedItemId = R.id.nav_quote  // switch to Quote tab

// In QuoteFragment — onViewCreated:
sharedViewModel.estimatedSqFt.observe(viewLifecycleOwner) { sqFt ->
    if (sqFt != null && sqFt > 0) {
        binding.etMaterialQty.setText(sqFt.toString())
    }
}
```

## 6.4 Bottom Navigation XML — bottom_nav_menu.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android">

    <item
        android:id="@+id/nav_catalog"
        android:icon="@drawable/ic_catalog"
        android:title="Catalog" />

    <item
        android:id="@+id/nav_estimator"
        android:icon="@drawable/ic_ruler"
        android:title="Estimator" />

    <item
        android:id="@+id/nav_quote"
        android:icon="@drawable/ic_quote"
        android:title="Quote" />

    <item
        android:id="@+id/nav_portfolio"
        android:icon="@drawable/ic_portfolio"
        android:title="Portfolio" />

</menu>
```

## 6.5 MainActivity.kt Setup

```kotlin
class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private val sharedViewModel: SharedDataViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navController = findNavController(R.id.nav_host_fragment)
        val appBarConfig = AppBarConfiguration(
            setOf(R.id.nav_catalog, R.id.nav_estimator, 
                  R.id.nav_quote, R.id.nav_portfolio)
        )
        
        setupActionBarWithNavController(navController, appBarConfig)
        binding.bottomNavigation.setupWithNavController(navController)
    }
}
```

---

# PART 7: UI DESIGN SYSTEM

## 7.1 Color Palette

```xml
<!-- res/values/colors.xml -->
<resources>
    <!-- Primary Colors — Wood Theme -->
    <color name="primary">#5D4037</color>          <!-- Dark Brown -->
    <color name="primary_light">#8D6E63</color>    <!-- Medium Brown -->
    <color name="primary_dark">#3E2723</color>     <!-- Very Dark Brown -->
    
    <!-- Accent Colors -->
    <color name="accent">#FF8F00</color>           <!-- Amber/Gold -->
    <color name="accent_light">#FFB300</color>     <!-- Light Amber -->
    
    <!-- Background Colors -->
    <color name="background">#FFF8F5</color>       <!-- Warm White -->
    <color name="surface">#FFFFFF</color>          <!-- Pure White for cards -->
    <color name="surface_variant">#FFF3E0</color>  <!-- Very light amber -->
    
    <!-- Text Colors -->
    <color name="text_primary">#212121</color>     <!-- Almost Black -->
    <color name="text_secondary">#757575</color>   <!-- Grey -->
    <color name="text_on_primary">#FFFFFF</color>  <!-- White text on brown bg -->
    
    <!-- Functional Colors -->
    <color name="heart_red">#FF5252</color>        <!-- Favourite heart -->
    <color name="success_green">#4CAF50</color>    <!-- Save success -->
    <color name="error_red">#F44336</color>        <!-- Error states -->
    <color name="divider">#E0E0E0</color>          <!-- List dividers -->
</resources>
```

## 7.2 Typography

```xml
<!-- Use Material Design typography -->
<!-- App Name: Playfair Display Bold (or default serif bold) -->
<!-- Body Text: Roboto Regular -->
<!-- Numbers/Prices: Roboto Mono or Roboto Bold -->

<!-- Text sizes -->
<!-- Screen Title: 20sp -->
<!-- Card Title: 14sp bold -->
<!-- Body: 14sp regular -->
<!-- Caption: 12sp -->
<!-- Large Price Display: 28sp bold amber -->
```

## 7.3 Component Specifications

```
BUTTONS:
- Primary: Brown background (#5D4037), white text, 8dp corner radius, 56dp height
- Secondary: Amber (#FF8F00), white text, 8dp corner radius
- Outlined: Brown border, brown text, transparent background

CARDS:
- Corner radius: 12dp
- Elevation: 4dp
- Background: White (#FFFFFF)

INPUTS:
- Style: Outlined (Material Design)
- Corner radius: 8dp
- Active stroke: Brown (#5D4037)

BOTTOM NAVIGATION:
- Background: White
- Selected icon/text: Brown (#5D4037)
- Unselected: Grey (#9E9E9E)
- Add top shadow/elevation: 8dp

SPACING SYSTEM:
- Screen margin: 16dp
- Between sections: 24dp
- Between related items: 8dp
- Card internal padding: 12dp
```

---

# PART 8: COMPLETE SUCCESS CRITERIA & TEST CASES

## 8.1 Functional Test Cases

| Test ID | Feature | Test Steps | Expected Result | Pass/Fail |
|---|---|---|---|---|
| TC01 | Catalog loads | Open app | 12 furniture images visible in 2-col grid | |
| TC02 | Favourite toggle | Tap heart on Sofa card | Heart fills red, toast says "Added to favourites" | |
| TC03 | Favourite persists | Restart app after TC02 | Sofa heart still filled red | |
| TC04 | Calculation accuracy | L=10, W=8, H=0.5, Wood=Plywood | Shows 88.00 sq ft total | |
| TC05 | Invalid input | Leave Length field empty, tap Calculate | Shows "Please fill all dimension fields" error | |
| TC06 | Quote creation | Fill all quote fields, tap Save | Toast says "Quote saved!", appears in history | |
| TC07 | Quote persists | Restart app after TC06 | Quote still in history list | |
| TC08 | Quote delete | Swipe left on saved quote | Quote removed from list | |
| TC09 | Portfolio add | Tap +, choose Gallery, select photo | Photo appears in 2-col grid | |
| TC10 | Portfolio delete | Long press on portfolio photo | Confirm dialog appears, on confirm photo removed | |
| TC11 | Navigation | Tap all 4 nav tabs rapidly 5 times | No crashes, smooth transitions | |
| TC12 | Data flow | Calculate on Estimator, tap "Create Quote" | Quote screen opens with material qty pre-filled | |
| TC13 | Category filter | Tap "Sofa" chip in catalog | Only sofa items visible | |

## 8.2 Edge Cases to Handle

```kotlin
// Must handle these situations gracefully:

1. Empty states:
   - Catalog with no favourites filtered → show "No favourites yet"
   - Quote history empty → show "No quotes saved yet"
   - Portfolio empty → show "Add your first work photo"

2. Input validation:
   - Decimal inputs: "10.5" feet must work
   - Very large values: show "Please check your dimensions"
   - Non-numeric input: prevent with inputType="numberDecimal"

3. Permission denied:
   - Camera denied → show explanation dialog with "Go to Settings" option
   - Storage denied → show appropriate message

4. Image loading errors:
   - Glide error placeholder → show a wood texture placeholder image

5. Database operations:
   - All Room DB operations MUST be on background thread (use Coroutines)
   - Never call Room queries on Main thread — app will crash
```

---

# PART 9: BUILD & SETUP INSTRUCTIONS

## 9.1 Step-by-Step Setup for the AI/Developer

```
STEP 1 — Create Android Studio Project
- Open Android Studio
- New Project → Empty Views Activity
- Name: KashtaKala
- Package: com.kashtakala.app
- Language: Kotlin
- Minimum SDK: API 24
- Click Finish

STEP 2 — Add All Dependencies
- Open build.gradle (Module: app)
- Copy ALL dependencies from Part 2.3 of this document
- Click "Sync Now"

STEP 3 — Create Folder Structure
- Create all packages as specified in Part 2.2
- Right-click on java folder → New → Package

STEP 4 — Set Up Room Database
- Create all 3 Entity files (Part 3.1, 3.2, 3.3)
- Create all 3 DAO files (Part 3.4)
- Create AppDatabase.kt (Part 3.5)
- Build project → fix any kapt annotation errors

STEP 5 — Add Drawable Resources
- Add at least 12 furniture images to res/drawable/
- Add icon drawables: ic_heart_outline, ic_heart_filled, ic_catalog, 
  ic_ruler, ic_quote, ic_portfolio
- Add a placeholder image: placeholder_furniture.png

STEP 6 — Create XML Layouts
- Create all layout files as specified in Part 5
- Use ViewBinding (enabled in build.gradle)

STEP 7 — Implement MainActivity + Navigation
- Set up BottomNavigationView
- Create nav graph with 4 fragments
- Implement SharedDataViewModel

STEP 8 — Implement Each Fragment + ViewModel
- Build in this order: Catalog → Estimator → Quote → Portfolio
- Test each one before moving to next

STEP 9 — Wire Up Data Flow
- Test Estimator → Quote data passing
- Test Catalog → Detail → Estimator navigation

STEP 10 — Polish & Test
- Test all 13 test cases from Part 8.1
- Fix all crashes
- Polish UI to match color scheme
```

## 9.2 Common Errors & Fixes

```
ERROR: "Cannot access database on main thread"
FIX: Wrap all DAO calls in viewModelScope.launch { }

ERROR: "kapt not found" 
FIX: Add id("kotlin-kapt") to plugins block in build.gradle

ERROR: Images not loading in RecyclerView
FIX: Check Glide dependency added, check image file names in drawable

ERROR: Bottom navigation not switching fragments
FIX: Check nav graph IDs match bottom_nav_menu.xml item IDs exactly

ERROR: Camera URI null
FIX: Create the file URI before launching camera using FileProvider

ERROR: App crashes on permission denial
FIX: Always check permission result before proceeding with camera/gallery
```

---

# PART 10: DELIVERABLES CHECKLIST

## What the Final App Must Have

```
SCREENS (All 4 main + 1 sub-screen):
☐ Design Catalog — 2-column grid with heart favouriting
☐ Furniture Detail — full screen image with "Estimate" button  
☐ Material Estimator — dimensions input + calculation result
☐ Price Quote Builder — cost calculator + saved quote history
☐ My Portfolio — 2-column photo grid with camera/gallery upload

DATABASE (Room DB — 3 tables):
☐ Favourites table — persists liked furniture IDs
☐ Quotes table — persists all saved price quotes
☐ Portfolio table — persists photo URIs

NAVIGATION:
☐ Bottom Navigation Bar — always visible, 4 tabs
☐ Catalog → Detail → Estimator flow works
☐ Estimator → Quote data passing works (sq ft pre-filled)

FUNCTIONALITY:
☐ Heart toggle persists after app restart
☐ Material calculation accurate (verify TC04 test case)
☐ Quote saves with customer name and date
☐ Portfolio picks from camera AND gallery
☐ Long press deletes portfolio photo

UI QUALITY:
☐ Images dominate all screens (visual-heavy)
☐ Color scheme consistent (brown + amber)
☐ No crashes on any screen
☐ Empty states shown when lists are empty
☐ Input validation works (no crashes on empty inputs)

SUBMISSION:
☐ App builds without errors
☐ All 6 success criteria from original project doc pass
☐ README.md with setup instructions
```

---

# DOCUMENT FOOTER

```
Document:       Kashta-Kala Complete SOP v1.0
Project:        MindMatrix VTU Internship Program — Project #62
App Name:       Kashta-Kala (Digital Design Catalog for Carpenters)
Platform:       Android (Kotlin + MVVM + Room DB)
Screens:        4 main screens + 1 detail sub-screen
Database:       3 Room tables (Favourites, Quotes, Portfolio)

This SOP is a self-contained build document. 
An AI coding tool should be able to build this complete 
Android application using only this document as reference.

All logic, all layouts, all data models, all navigation flows,
and all test cases are documented within this SOP.
```

---

> **HOW TO USE THIS DOCUMENT WITH AN AI CODING TOOL:**
> Copy this entire document and paste it into Cursor AI, GitHub Copilot Chat, or any AI IDE. Then type: *"Build the complete Kashta-Kala Android app exactly as described in this SOP document. Start with the project structure, then the database, then each screen in order."* The AI has everything it needs to generate the full working app.