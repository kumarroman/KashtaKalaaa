package com.kashtakala.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\fJ6\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016J0\u0010\'\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020!2\u0006\u0010%\u001a\u00020!2\u0006\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020!R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006*"}, d2 = {"Lcom/kashtakala/app/viewmodel/QuoteViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_saveSuccess", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "allQuotes", "Landroidx/lifecycle/LiveData;", "", "Lcom/kashtakala/app/data/db/entities/QuoteEntity;", "getAllQuotes", "()Landroidx/lifecycle/LiveData;", "quoteDao", "Lcom/kashtakala/app/data/db/dao/QuoteDao;", "saveSuccess", "getSaveSuccess", "calculateQuote", "Lcom/kashtakala/app/viewmodel/QuoteCalculation;", "materialQty", "", "materialCostPerSqFt", "labourRatePerDay", "numberOfDays", "", "consumeSaveSuccess", "", "deleteQuote", "quote", "saveQuote", "customerName", "", "furnitureType", "woodType", "estimatedSqFt", "materialCost", "labourCost", "validateQuoteForm", "labourRate", "days", "app_debug"})
public final class QuoteViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kashtakala.app.data.db.dao.QuoteDao quoteDao = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.db.entities.QuoteEntity>> allQuotes = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _saveSuccess = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> saveSuccess = null;
    
    public QuoteViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.db.entities.QuoteEntity>> getAllQuotes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getSaveSuccess() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kashtakala.app.viewmodel.QuoteCalculation calculateQuote(double materialQty, double materialCostPerSqFt, double labourRatePerDay, int numberOfDays) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String validateQuoteForm(@org.jetbrains.annotations.NotNull()
    java.lang.String customerName, @org.jetbrains.annotations.NotNull()
    java.lang.String materialQty, @org.jetbrains.annotations.NotNull()
    java.lang.String materialCost, @org.jetbrains.annotations.NotNull()
    java.lang.String labourRate, @org.jetbrains.annotations.NotNull()
    java.lang.String days) {
        return null;
    }
    
    public final void saveQuote(@org.jetbrains.annotations.NotNull()
    java.lang.String customerName, @org.jetbrains.annotations.NotNull()
    java.lang.String furnitureType, @org.jetbrains.annotations.NotNull()
    java.lang.String woodType, double estimatedSqFt, double materialCost, double labourCost) {
    }
    
    public final void deleteQuote(@org.jetbrains.annotations.NotNull()
    com.kashtakala.app.data.db.entities.QuoteEntity quote) {
    }
    
    public final void consumeSaveSuccess() {
    }
}