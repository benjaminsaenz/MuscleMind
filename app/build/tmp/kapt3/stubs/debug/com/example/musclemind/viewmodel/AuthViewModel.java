package com.example.musclemind.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0015J\u0016\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/example/musclemind/viewmodel/AuthViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/example/musclemind/repository/UserRepository;", "(Lcom/example/musclemind/repository/UserRepository;)V", "<set-?>", "Lcom/example/musclemind/model/UserEntity;", "currentUser", "getCurrentUser", "()Lcom/example/musclemind/model/UserEntity;", "setCurrentUser", "(Lcom/example/musclemind/model/UserEntity;)V", "currentUser$delegate", "Landroidx/compose/runtime/MutableState;", "", "isLoggedIn", "()Z", "setLoggedIn", "(Z)V", "isLoggedIn$delegate", "login", "", "email", "", "logout", "register", "name", "app_debug"})
public final class AuthViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.Nullable()
    private final com.example.musclemind.repository.UserRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState currentUser$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState isLoggedIn$delegate = null;
    
    public AuthViewModel(@org.jetbrains.annotations.Nullable()
    com.example.musclemind.repository.UserRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.musclemind.model.UserEntity getCurrentUser() {
        return null;
    }
    
    private final void setCurrentUser(com.example.musclemind.model.UserEntity p0) {
    }
    
    public final boolean isLoggedIn() {
        return false;
    }
    
    private final void setLoggedIn(boolean p0) {
    }
    
    public final void register(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String email) {
    }
    
    public final void login(@org.jetbrains.annotations.NotNull()
    java.lang.String email) {
    }
    
    public final void logout() {
    }
    
    public AuthViewModel() {
        super();
    }
}