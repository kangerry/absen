package com.absensi.app.ui.riwayat;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J$\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00192\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/absensi/app/ui/riwayat/RiwayatActivity;", "Lcom/absensi/app/ui/BaseActivity;", "Lcom/absensi/app/ui/riwayat/RiwayatViewModel;", "()V", "adapter", "Lcom/absensi/app/ui/riwayat/RiwayatAdapter;", "binding", "Lcom/absensi/app/databinding/ActivityRiwayatBinding;", "createViewModel", "repository", "Lcom/absensi/app/data/repository/AbsensiRepository;", "sessionManager", "Lcom/absensi/app/utils/SessionManager;", "downloadMonthlyReport", "", "isPdf", "", "loadHistory", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openDownloadedFile", "uri", "Landroid/net/Uri;", "mime", "", "saveToDevice", "fileName", "body", "Lokhttp3/ResponseBody;", "setDownloadEnabled", "enabled", "showDatePicker", "initial", "onSelected", "Lkotlin/Function1;", "app_debug"})
public final class RiwayatActivity extends com.absensi.app.ui.BaseActivity<com.absensi.app.ui.riwayat.RiwayatViewModel> {
    private com.absensi.app.databinding.ActivityRiwayatBinding binding;
    private com.absensi.app.ui.riwayat.RiwayatAdapter adapter;
    
    public RiwayatActivity() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    protected com.absensi.app.ui.riwayat.RiwayatViewModel createViewModel(@org.jetbrains.annotations.NotNull()
    com.absensi.app.data.repository.AbsensiRepository repository, @org.jetbrains.annotations.NotNull()
    com.absensi.app.utils.SessionManager sessionManager) {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadHistory() {
    }
    
    private final void downloadMonthlyReport(boolean isPdf) {
    }
    
    private final void setDownloadEnabled(boolean enabled) {
    }
    
    private final android.net.Uri saveToDevice(java.lang.String fileName, java.lang.String mime, okhttp3.ResponseBody body) {
        return null;
    }
    
    private final void openDownloadedFile(android.net.Uri uri, java.lang.String mime) {
    }
    
    private final void showDatePicker(java.lang.String initial, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSelected) {
    }
}