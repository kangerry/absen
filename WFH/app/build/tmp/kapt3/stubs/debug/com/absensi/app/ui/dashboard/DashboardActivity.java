package com.absensi.app.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0012\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0011H\u0014J\b\u0010\u001d\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/absensi/app/ui/dashboard/DashboardActivity;", "Lcom/absensi/app/ui/BaseActivity;", "Lcom/absensi/app/ui/dashboard/DashboardViewModel;", "()V", "binding", "Lcom/absensi/app/databinding/ActivityDashboardBinding;", "refreshCheckInJob", "Lkotlinx/coroutines/Job;", "createViewModel", "repository", "Lcom/absensi/app/data/repository/AbsensiRepository;", "sessionManager", "Lcom/absensi/app/utils/SessionManager;", "hasLocationPermission", "", "isPast2100", "maybeResumeTracking", "", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "refreshLastCheckInInfo", "app_debug"})
public final class DashboardActivity extends com.absensi.app.ui.BaseActivity<com.absensi.app.ui.dashboard.DashboardViewModel> {
    private com.absensi.app.databinding.ActivityDashboardBinding binding;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job refreshCheckInJob;
    
    public DashboardActivity() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    protected com.absensi.app.ui.dashboard.DashboardViewModel createViewModel(@org.jetbrains.annotations.NotNull()
    com.absensi.app.data.repository.AbsensiRepository repository, @org.jetbrains.annotations.NotNull()
    com.absensi.app.utils.SessionManager sessionManager) {
        return null;
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void refreshLastCheckInInfo() {
    }
    
    @java.lang.Override()
    public void onBackPressed() {
    }
    
    private final boolean isPast2100() {
        return false;
    }
    
    private final void maybeResumeTracking() {
    }
    
    private final boolean hasLocationPermission() {
        return false;
    }
    
    @java.lang.Override()
    protected void onActivityResult(int requestCode, int resultCode, @org.jetbrains.annotations.Nullable()
    android.content.Intent data) {
    }
}