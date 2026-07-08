package com.absensi.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0003]^_B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ.\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u0019J.\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020\'H\u0086@\u00a2\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020\'H\u0086@\u00a2\u0006\u0002\u0010)J\u0018\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010.J$\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u000b2\u0006\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010#J\u0006\u00103\u001a\u00020\u0018J\u000e\u00104\u001a\u000205H\u0086@\u00a2\u0006\u0002\u00106J\u001a\u00107\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0018\u000108J\u000e\u00109\u001a\u00020:H\u0086@\u00a2\u0006\u0002\u00106J\b\u0010;\u001a\u0004\u0018\u00010\u0018J\u000e\u0010<\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u00106J\u001e\u0010=\u001a\u00020>2\u0006\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010#J\u000e\u0010?\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u00106J\u0006\u0010@\u001a\u00020 J(\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00182\b\u0010E\u001a\u0004\u0018\u00010\u0018H\u0086@\u00a2\u0006\u0002\u0010FJ\u000e\u0010G\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00106J\u000e\u0010H\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00106J\u000e\u0010I\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00106J&\u0010J\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010KJ&\u0010L\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010KJ\u001e\u0010M\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010NJ\u0010\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0018H\u0002J\u0016\u0010R\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020TH\u0086@\u00a2\u0006\u0002\u0010UJ\u000e\u0010V\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00106J\u0016\u0010W\u001a\u00020 2\u0006\u0010X\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010YJ\u001e\u0010Z\u001a\u00020 2\u0006\u0010[\u001a\u00020\u00182\u0006\u0010X\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\\R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006`"}, d2 = {"Lcom/absensi/app/data/repository/AbsensiRepository;", "", "api", "Lcom/absensi/app/data/api/AbsensiApi;", "db", "Lcom/absensi/app/data/db/AbsensiDatabase;", "sessionManager", "Lcom/absensi/app/utils/SessionManager;", "(Lcom/absensi/app/data/api/AbsensiApi;Lcom/absensi/app/data/db/AbsensiDatabase;Lcom/absensi/app/utils/SessionManager;)V", "attendances", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/absensi/app/data/db/AttendanceEntity;", "getAttendances", "()Lkotlinx/coroutines/flow/Flow;", "cachedTrackingSettings", "Lcom/absensi/app/data/repository/AbsensiRepository$TrackingSettings;", "absenMasuk", "photoFile", "Ljava/io/File;", "latitude", "", "longitude", "timestamp", "", "(Ljava/io/File;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "absenPulang", "cacheOfflineAttendance", "", "entity", "(Lcom/absensi/app/data/db/AttendanceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePassword", "", "oldPassword", "newPassword", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadAttendanceMonthlyExcel", "Lokhttp3/ResponseBody;", "year", "", "month", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadAttendanceMonthlyPdf", "downloadFile", "", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttendanceHistory", "Lcom/absensi/app/data/model/AttendanceResponse;", "startDate", "endDate", "getCachedUserName", "getHomeLocation", "Lcom/absensi/app/data/model/HomeLocationResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastCheckIn", "Lkotlin/Triple;", "getProfile", "Lcom/absensi/app/data/repository/AbsensiRepository$ProfileData;", "getToken", "getTrackingSettings", "getWfhTracking", "Lcom/absensi/app/data/model/WfhTrackingResponse;", "hasOpenAttendanceToday", "isWfhWhitelist", "login", "Lcom/absensi/app/data/repository/AbsensiRepository$LoginResult;", "identity", "password", "deviceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "refreshWhitelistFromServer", "reportMockGps", "saveLocationOffline", "(DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLocationUpdate", "setHomeLocation", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stringPart", "Lokhttp3/RequestBody;", "value", "submitAttendance", "request", "Lcom/absensi/app/data/model/AttendanceRequest;", "(Lcom/absensi/app/data/model/AttendanceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncLocationLogs", "uploadProfilePhoto", "file", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadWfhReport", "date", "(Ljava/lang/String;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LoginResult", "ProfileData", "TrackingSettings", "app_debug"})
public final class AbsensiRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.absensi.app.data.api.AbsensiApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.absensi.app.data.db.AbsensiDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.absensi.app.utils.SessionManager sessionManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.absensi.app.data.db.AttendanceEntity>> attendances = null;
    @org.jetbrains.annotations.Nullable()
    private com.absensi.app.data.repository.AbsensiRepository.TrackingSettings cachedTrackingSettings;
    
    public AbsensiRepository(@org.jetbrains.annotations.NotNull()
    com.absensi.app.data.api.AbsensiApi api, @org.jetbrains.annotations.NotNull()
    com.absensi.app.data.db.AbsensiDatabase db, @org.jetbrains.annotations.NotNull()
    com.absensi.app.utils.SessionManager sessionManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.absensi.app.data.db.AttendanceEntity>> getAttendances() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String identity, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.Nullable()
    java.lang.String deviceId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.repository.AbsensiRepository.LoginResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object submitAttendance(@org.jetbrains.annotations.NotNull()
    com.absensi.app.data.model.AttendanceRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object cacheOfflineAttendance(@org.jetbrains.annotations.NotNull()
    com.absensi.app.data.db.AttendanceEntity entity, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getToken() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object refreshWhitelistFromServer(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final boolean isWfhWhitelist() {
        return false;
    }
    
    private final okhttp3.RequestBody stringPart(java.lang.String value) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object absenMasuk(@org.jetbrains.annotations.NotNull()
    java.io.File photoFile, double latitude, double longitude, @org.jetbrains.annotations.NotNull()
    java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.db.AttendanceEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.Triple<java.lang.Double, java.lang.Double, java.lang.String> getLastCheckIn() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object absenPulang(@org.jetbrains.annotations.NotNull()
    java.io.File photoFile, double latitude, double longitude, @org.jetbrains.annotations.NotNull()
    java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.db.AttendanceEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadWfhReport(@org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    java.io.File file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadProfilePhoto(@org.jetbrains.annotations.NotNull()
    java.io.File file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAttendanceHistory(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.absensi.app.data.model.AttendanceResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getWfhTracking(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.WfhTrackingResponse> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object changePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String oldPassword, @org.jetbrains.annotations.NotNull()
    java.lang.String newPassword, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTrackingSettings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.repository.AbsensiRepository.TrackingSettings> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveLocationOffline(double latitude, double longitude, @org.jetbrains.annotations.NotNull()
    java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object sendLocationUpdate(double latitude, double longitude, @org.jetbrains.annotations.NotNull()
    java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncLocationLogs(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.repository.AbsensiRepository.ProfileData> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object downloadFile(@org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super byte[]> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCachedUserName() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object downloadAttendanceMonthlyPdf(int year, int month, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super okhttp3.ResponseBody> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object downloadAttendanceMonthlyExcel(int year, int month, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super okhttp3.ResponseBody> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object logout(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getHomeLocation(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.HomeLocationResponse> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setHomeLocation(double latitude, double longitude, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object reportMockGps(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object hasOpenAttendanceToday(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/absensi/app/data/repository/AbsensiRepository$LoginResult;", "", "success", "", "mustChangePassword", "(ZZ)V", "getMustChangePassword", "()Z", "getSuccess", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class LoginResult {
        private final boolean success = false;
        private final boolean mustChangePassword = false;
        
        public LoginResult(boolean success, boolean mustChangePassword) {
            super();
        }
        
        public final boolean getSuccess() {
            return false;
        }
        
        public final boolean getMustChangePassword() {
            return false;
        }
        
        public final boolean component1() {
            return false;
        }
        
        public final boolean component2() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.absensi.app.data.repository.AbsensiRepository.LoginResult copy(boolean success, boolean mustChangePassword) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bH\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00eb\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u009d\u0002\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010N\u001a\u00020OH\u00d6\u0001J\t\u0010P\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001c\u00a8\u0006Q"}, d2 = {"Lcom/absensi/app/data/repository/AbsensiRepository$ProfileData;", "", "name", "", "nip", "nik", "employeeType", "position", "golongan", "workUnit", "status", "tipeAsn", "joinDate", "contractStartDate", "contractEndDate", "placeOfBirth", "dateOfBirth", "gender", "religion", "maritalStatus", "bloodType", "phone", "email", "lastEducation", "currentEducation", "photoUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBloodType", "()Ljava/lang/String;", "getContractEndDate", "getContractStartDate", "getCurrentEducation", "getDateOfBirth", "getEmail", "getEmployeeType", "getGender", "getGolongan", "getJoinDate", "getLastEducation", "getMaritalStatus", "getName", "getNik", "getNip", "getPhone", "getPhotoUrl", "getPlaceOfBirth", "getPosition", "getReligion", "getStatus", "getTipeAsn", "getWorkUnit", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class ProfileData {
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String name = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String nip = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String nik = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String employeeType = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String position = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String golongan = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String workUnit = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String status = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String tipeAsn = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String joinDate = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String contractStartDate = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String contractEndDate = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String placeOfBirth = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String dateOfBirth = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String gender = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String religion = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String maritalStatus = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String bloodType = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String phone = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String email = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String lastEducation = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String currentEducation = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String photoUrl = null;
        
        public ProfileData(@org.jetbrains.annotations.Nullable()
        java.lang.String name, @org.jetbrains.annotations.Nullable()
        java.lang.String nip, @org.jetbrains.annotations.Nullable()
        java.lang.String nik, @org.jetbrains.annotations.Nullable()
        java.lang.String employeeType, @org.jetbrains.annotations.Nullable()
        java.lang.String position, @org.jetbrains.annotations.Nullable()
        java.lang.String golongan, @org.jetbrains.annotations.Nullable()
        java.lang.String workUnit, @org.jetbrains.annotations.Nullable()
        java.lang.String status, @org.jetbrains.annotations.Nullable()
        java.lang.String tipeAsn, @org.jetbrains.annotations.Nullable()
        java.lang.String joinDate, @org.jetbrains.annotations.Nullable()
        java.lang.String contractStartDate, @org.jetbrains.annotations.Nullable()
        java.lang.String contractEndDate, @org.jetbrains.annotations.Nullable()
        java.lang.String placeOfBirth, @org.jetbrains.annotations.Nullable()
        java.lang.String dateOfBirth, @org.jetbrains.annotations.Nullable()
        java.lang.String gender, @org.jetbrains.annotations.Nullable()
        java.lang.String religion, @org.jetbrains.annotations.Nullable()
        java.lang.String maritalStatus, @org.jetbrains.annotations.Nullable()
        java.lang.String bloodType, @org.jetbrains.annotations.Nullable()
        java.lang.String phone, @org.jetbrains.annotations.Nullable()
        java.lang.String email, @org.jetbrains.annotations.Nullable()
        java.lang.String lastEducation, @org.jetbrains.annotations.Nullable()
        java.lang.String currentEducation, @org.jetbrains.annotations.Nullable()
        java.lang.String photoUrl) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getName() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getNip() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getNik() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getEmployeeType() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPosition() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getGolongan() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getWorkUnit() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getStatus() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getTipeAsn() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getJoinDate() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getContractStartDate() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getContractEndDate() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPlaceOfBirth() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getDateOfBirth() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getGender() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getReligion() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getMaritalStatus() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getBloodType() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPhone() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getEmail() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getLastEducation() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getCurrentEducation() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getPhotoUrl() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component10() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component12() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component13() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component14() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component15() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component16() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component17() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component18() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component19() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component20() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component21() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component22() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component23() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component7() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.absensi.app.data.repository.AbsensiRepository.ProfileData copy(@org.jetbrains.annotations.Nullable()
        java.lang.String name, @org.jetbrains.annotations.Nullable()
        java.lang.String nip, @org.jetbrains.annotations.Nullable()
        java.lang.String nik, @org.jetbrains.annotations.Nullable()
        java.lang.String employeeType, @org.jetbrains.annotations.Nullable()
        java.lang.String position, @org.jetbrains.annotations.Nullable()
        java.lang.String golongan, @org.jetbrains.annotations.Nullable()
        java.lang.String workUnit, @org.jetbrains.annotations.Nullable()
        java.lang.String status, @org.jetbrains.annotations.Nullable()
        java.lang.String tipeAsn, @org.jetbrains.annotations.Nullable()
        java.lang.String joinDate, @org.jetbrains.annotations.Nullable()
        java.lang.String contractStartDate, @org.jetbrains.annotations.Nullable()
        java.lang.String contractEndDate, @org.jetbrains.annotations.Nullable()
        java.lang.String placeOfBirth, @org.jetbrains.annotations.Nullable()
        java.lang.String dateOfBirth, @org.jetbrains.annotations.Nullable()
        java.lang.String gender, @org.jetbrains.annotations.Nullable()
        java.lang.String religion, @org.jetbrains.annotations.Nullable()
        java.lang.String maritalStatus, @org.jetbrains.annotations.Nullable()
        java.lang.String bloodType, @org.jetbrains.annotations.Nullable()
        java.lang.String phone, @org.jetbrains.annotations.Nullable()
        java.lang.String email, @org.jetbrains.annotations.Nullable()
        java.lang.String lastEducation, @org.jetbrains.annotations.Nullable()
        java.lang.String currentEducation, @org.jetbrains.annotations.Nullable()
        java.lang.String photoUrl) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\f\u00a8\u0006\u001c"}, d2 = {"Lcom/absensi/app/data/repository/AbsensiRepository$TrackingSettings;", "", "baseIntervalMinutes", "", "officeLat", "", "officeLng", "radiusMeters", "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getBaseIntervalMinutes", "()I", "getOfficeLat", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOfficeLng", "getRadiusMeters", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/absensi/app/data/repository/AbsensiRepository$TrackingSettings;", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
    public static final class TrackingSettings {
        private final int baseIntervalMinutes = 0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double officeLat = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double officeLng = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double radiusMeters = null;
        
        public TrackingSettings(int baseIntervalMinutes, @org.jetbrains.annotations.Nullable()
        java.lang.Double officeLat, @org.jetbrains.annotations.Nullable()
        java.lang.Double officeLng, @org.jetbrains.annotations.Nullable()
        java.lang.Double radiusMeters) {
            super();
        }
        
        public final int getBaseIntervalMinutes() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getOfficeLat() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getOfficeLng() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getRadiusMeters() {
            return null;
        }
        
        public final int component1() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.absensi.app.data.repository.AbsensiRepository.TrackingSettings copy(int baseIntervalMinutes, @org.jetbrains.annotations.Nullable()
        java.lang.Double officeLat, @org.jetbrains.annotations.Nullable()
        java.lang.Double officeLng, @org.jetbrains.annotations.Nullable()
        java.lang.Double radiusMeters) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}