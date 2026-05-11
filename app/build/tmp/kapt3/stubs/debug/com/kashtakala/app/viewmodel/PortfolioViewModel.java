package com.kashtakala.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/kashtakala/app/viewmodel/PortfolioViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "allPhotos", "Landroidx/lifecycle/LiveData;", "", "Lcom/kashtakala/app/data/db/entities/PortfolioEntity;", "getAllPhotos", "()Landroidx/lifecycle/LiveData;", "portfolioDao", "Lcom/kashtakala/app/data/db/dao/PortfolioDao;", "addPhoto", "", "uriString", "", "deletePhoto", "photo", "app_debug"})
public final class PortfolioViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kashtakala.app.data.db.dao.PortfolioDao portfolioDao = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.db.entities.PortfolioEntity>> allPhotos = null;
    
    public PortfolioViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.db.entities.PortfolioEntity>> getAllPhotos() {
        return null;
    }
    
    public final void addPhoto(@org.jetbrains.annotations.NotNull()
    java.lang.String uriString) {
    }
    
    public final void deletePhoto(@org.jetbrains.annotations.NotNull()
    com.kashtakala.app.data.db.entities.PortfolioEntity photo) {
    }
}