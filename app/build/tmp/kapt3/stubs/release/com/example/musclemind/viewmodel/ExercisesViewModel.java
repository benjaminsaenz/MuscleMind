package com.example.musclemind.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001a\u001a\u00020\u0018J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0007J\u0006\u0010\u001d\u001a\u00020\u0018J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R7\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\""}, d2 = {"Lcom/example/musclemind/viewmodel/ExercisesViewModel;", "Landroidx/lifecycle/ViewModel;", "routineRepo", "Lcom/example/musclemind/repository/RoutineRepository;", "(Lcom/example/musclemind/repository/RoutineRepository;)V", "_currentRoutine", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "currentRoutine", "", "getCurrentRoutine", "()Ljava/util/List;", "exercises", "Lcom/example/musclemind/model/Exercise;", "getExercises", "<set-?>", "Lcom/example/musclemind/model/RoutineEntity;", "savedRoutines", "getSavedRoutines", "setSavedRoutines", "(Ljava/util/List;)V", "savedRoutines$delegate", "Landroidx/compose/runtime/MutableState;", "addToRoutine", "", "exercise", "clearRoutine", "deleteRoutine", "id", "loadRoutines", "removeFromRoutine", "exId", "saveRoutine", "name", "app_release"})
public final class ExercisesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.Nullable()
    private final com.example.musclemind.repository.RoutineRepository routineRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.musclemind.model.Exercise> exercises = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.snapshots.SnapshotStateList<java.lang.String> _currentRoutine = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState savedRoutines$delegate = null;
    
    public ExercisesViewModel(@org.jetbrains.annotations.Nullable()
    com.example.musclemind.repository.RoutineRepository routineRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.musclemind.model.Exercise> getExercises() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getCurrentRoutine() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.musclemind.model.RoutineEntity> getSavedRoutines() {
        return null;
    }
    
    private final void setSavedRoutines(java.util.List<com.example.musclemind.model.RoutineEntity> p0) {
    }
    
    public final void addToRoutine(@org.jetbrains.annotations.NotNull()
    com.example.musclemind.model.Exercise exercise) {
    }
    
    public final void removeFromRoutine(@org.jetbrains.annotations.NotNull()
    java.lang.String exId) {
    }
    
    public final void clearRoutine() {
    }
    
    public final void saveRoutine(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void loadRoutines() {
    }
    
    public final void deleteRoutine(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public ExercisesViewModel() {
        super();
    }
}