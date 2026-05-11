package com.kashtakala.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016J\u0016\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/kashtakala/app/viewmodel/CatalogViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "allFurnitureItems", "", "Lcom/kashtakala/app/data/models/FurnitureItem;", "getAllFurnitureItems", "()Ljava/util/List;", "favouriteDao", "Lcom/kashtakala/app/data/db/dao/FavouriteDao;", "favouriteIds", "Landroidx/lifecycle/LiveData;", "", "", "getFavouriteIds", "()Landroidx/lifecycle/LiveData;", "filteredItems", "getFilteredItems", "selectedCategory", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "filterByCategory", "", "category", "toggleFavourite", "item", "addToFavourite", "", "app_debug"})
public final class CatalogViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kashtakala.app.data.db.dao.FavouriteDao favouriteDao = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.kashtakala.app.data.models.FurnitureItem> allFurnitureItems = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.Set<java.lang.Integer>> favouriteIds = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> selectedCategory = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.models.FurnitureItem>> filteredItems = null;
    
    public CatalogViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kashtakala.app.data.models.FurnitureItem> getAllFurnitureItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.Set<java.lang.Integer>> getFavouriteIds() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.models.FurnitureItem>> getFilteredItems() {
        return null;
    }
    
    public final void filterByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
    }
    
    public final void toggleFavourite(@org.jetbrains.annotations.NotNull()
    com.kashtakala.app.data.models.FurnitureItem item, boolean addToFavourite) {
    }
}