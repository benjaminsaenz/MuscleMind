package com.example.musclemind.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007J(\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/example/musclemind/viewmodel/LocationViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "getNearbyGyms", "", "Lkotlin/Pair;", "Lcom/example/musclemind/model/GymLocation;", "", "userLat", "userLon", "maxKm", "haversine", "lat1", "lon1", "lat2", "lon2", "app_release"})
public final class LocationViewModel extends androidx.lifecycle.ViewModel {
    
    public LocationViewModel() {
        super();
    }
    
    private final double haversine(double lat1, double lon1, double lat2, double lon2) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<kotlin.Pair<com.example.musclemind.model.GymLocation, java.lang.Double>> getNearbyGyms(double userLat, double userLon, double maxKm) {
        return null;
    }
}