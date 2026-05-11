package com.kashtakala.app;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u0004\u0018\u00010\fJ\u001e\u0010\u001a\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001bJ\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0012\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J\u000e\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\fJ\u001e\u0010&\u001a\u00020\u001d2\u0006\u0010\'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\"\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006*"}, d2 = {"Lcom/kashtakala/app/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/kashtakala/app/databinding/ActivityMainBinding;", "navController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "navController$delegate", "Lkotlin/Lazy;", "<set-?>", "", "pendingFurnitureType", "getPendingFurnitureType", "()Ljava/lang/String;", "", "pendingMaterialQuantity", "getPendingMaterialQuantity", "()Ljava/lang/Double;", "Ljava/lang/Double;", "pendingQuoteFurnitureType", "getPendingQuoteFurnitureType", "pendingWoodType", "getPendingWoodType", "consumePendingFurnitureType", "consumePendingQuoteValues", "Lkotlin/Triple;", "handleIntent", "", "intent", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "openEstimator", "furnitureType", "openQuote", "totalMaterial", "woodType", "Companion", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.kashtakala.app.databinding.ActivityMainBinding binding;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String pendingFurnitureType;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Double pendingMaterialQuantity;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String pendingWoodType;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String pendingQuoteFurnitureType;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy navController$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_TARGET_TAB = "target_tab";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_FURNITURE_TYPE = "furniture_type";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_MATERIAL_QTY = "material_qty";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_WOOD_TYPE = "wood_type";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAB_ESTIMATOR = "estimator";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAB_QUOTE = "quote";
    @org.jetbrains.annotations.NotNull()
    public static final com.kashtakala.app.MainActivity.Companion Companion = null;
    
    public MainActivity() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPendingFurnitureType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getPendingMaterialQuantity() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPendingWoodType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPendingQuoteFurnitureType() {
        return null;
    }
    
    private final androidx.navigation.NavController getNavController() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onNewIntent(@org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    public final void openEstimator(@org.jetbrains.annotations.NotNull()
    java.lang.String furnitureType) {
    }
    
    public final void openQuote(double totalMaterial, @org.jetbrains.annotations.NotNull()
    java.lang.String woodType, @org.jetbrains.annotations.NotNull()
    java.lang.String furnitureType) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String consumePendingFurnitureType() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Triple<java.lang.Double, java.lang.String, java.lang.String> consumePendingQuoteValues() {
        return null;
    }
    
    private final void handleIntent(android.content.Intent intent) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/kashtakala/app/MainActivity$Companion;", "", "()V", "EXTRA_FURNITURE_TYPE", "", "EXTRA_MATERIAL_QTY", "EXTRA_TARGET_TAB", "EXTRA_WOOD_TYPE", "TAB_ESTIMATOR", "TAB_QUOTE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}