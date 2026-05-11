package com.kashtakala.app.data.db.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\fH\'J\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0011"}, d2 = {"Lcom/kashtakala/app/data/db/dao/FavouriteDao;", "", "addFavourite", "", "favourite", "Lcom/kashtakala/app/data/db/entities/FavouriteEntity;", "(Lcom/kashtakala/app/data/db/entities/FavouriteEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFavouriteIds", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFavourites", "Landroidx/lifecycle/LiveData;", "isFavourite", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFavourite", "app_debug"})
@androidx.room.Dao()
public abstract interface FavouriteDao {
    
    @androidx.room.Query(value = "SELECT * FROM favourites")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.kashtakala.app.data.db.entities.FavouriteEntity>> getAllFavourites();
    
    @androidx.room.Query(value = "SELECT furnitureId FROM favourites")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllFavouriteIds(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.Integer>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addFavourite(@org.jetbrains.annotations.NotNull()
    com.kashtakala.app.data.db.entities.FavouriteEntity favourite, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM favourites WHERE furnitureId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object removeFavourite(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM favourites WHERE furnitureId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object isFavourite(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}