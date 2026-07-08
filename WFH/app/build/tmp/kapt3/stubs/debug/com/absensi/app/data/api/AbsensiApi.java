package com.absensi.app.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\nJ6\u0010\u000b\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J6\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0003\u0010\u0016\u001a\u00020\u00142\b\b\u0003\u0010\u0017\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u0019J6\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0003\u0010\u0016\u001a\u00020\u00142\b\b\u0003\u0010\u0017\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u00122\b\b\u0001\u0010\u001c\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u001dJ(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\b\b\u0001\u0010 \u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020$H\u00a7@\u00a2\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020\'H\u00a7@\u00a2\u0006\u0002\u0010%J\"\u0010(\u001a\u00020)2\b\b\u0001\u0010 \u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\"J\u0018\u0010*\u001a\u00020+2\b\b\u0001\u0010\u000e\u001a\u00020,H\u00a7@\u00a2\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010%J\u000e\u0010/\u001a\u000200H\u00a7@\u00a2\u0006\u0002\u0010%J\u000e\u00101\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010%J\u0018\u00102\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u000203H\u00a7@\u00a2\u0006\u0002\u00104J\u0018\u00105\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u000206H\u00a7@\u00a2\u0006\u0002\u00107J\u0018\u00108\u001a\u00020\u00032\b\b\u0001\u0010\u000e\u001a\u000209H\u00a7@\u00a2\u0006\u0002\u0010:J\u0018\u0010;\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010<J\"\u0010=\u001a\u00020\r2\b\b\u0001\u0010>\u001a\u00020\u00072\b\b\u0001\u0010?\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010@\u00a8\u0006A"}, d2 = {"Lcom/absensi/app/data/api/AbsensiApi;", "", "absenMasuk", "Lcom/absensi/app/data/model/AttendanceResponse;", "photo", "Lokhttp3/MultipartBody$Part;", "latitude", "Lokhttp3/RequestBody;", "longitude", "timestamp", "(Lokhttp3/MultipartBody$Part;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "absenPulang", "changePassword", "Lcom/absensi/app/data/model/SimpleResponse;", "body", "Lcom/absensi/app/data/model/ChangePasswordRequest;", "(Lcom/absensi/app/data/model/ChangePasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadAttendanceMonthlyExcel", "Lokhttp3/ResponseBody;", "year", "", "month", "employeeId", "lateRule", "", "(IIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadAttendanceMonthlyPdf", "downloadFile", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttendanceHistory", "", "startDate", "endDate", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomeLocation", "Lcom/absensi/app/data/model/HomeLocationResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSettings", "Lcom/absensi/app/data/model/SettingsResponse;", "getWfhTracking", "Lcom/absensi/app/data/model/WfhTrackingResponse;", "login", "Lcom/absensi/app/data/model/AuthResponse;", "Lcom/absensi/app/data/model/AuthRequest;", "(Lcom/absensi/app/data/model/AuthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "me", "Lcom/absensi/app/data/model/MeResponse;", "reportMockGps", "sendLocationLog", "Lcom/absensi/app/data/model/LocationLogRequest;", "(Lcom/absensi/app/data/model/LocationLogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setHomeLocation", "Lcom/absensi/app/data/model/HomeLocationRequest;", "(Lcom/absensi/app/data/model/HomeLocationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitAttendance", "Lcom/absensi/app/data/model/AttendanceRequest;", "(Lcom/absensi/app/data/model/AttendanceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadProfilePhoto", "(Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadWfhReport", "date", "wfhReport", "(Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface AbsensiApi {
    
    @retrofit2.http.POST(value = "api/auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.absensi.app.data.model.AuthRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.AuthResponse> $completion);
    
    @retrofit2.http.POST(value = "api/absensi")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitAttendance(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.absensi.app.data.model.AttendanceRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.AttendanceResponse> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/absen/masuk")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object absenMasuk(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part photo, @retrofit2.http.Part(value = "latitude")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody latitude, @retrofit2.http.Part(value = "longitude")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody longitude, @retrofit2.http.Part(value = "timestamp")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.AttendanceResponse> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/absen/pulang")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object absenPulang(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part photo, @retrofit2.http.Part(value = "latitude")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody latitude, @retrofit2.http.Part(value = "longitude")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody longitude, @retrofit2.http.Part(value = "timestamp")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.AttendanceResponse> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/absen/wfh-report")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadWfhReport(@retrofit2.http.Part(value = "date")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody date, @retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part wfhReport, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.POST(value = "api/location-log")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendLocationLog(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.absensi.app.data.model.LocationLogRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.POST(value = "api/location-log/mock-gps")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object reportMockGps(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.GET(value = "api/settings")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSettings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SettingsResponse> $completion);
    
    @retrofit2.http.GET(value = "api/home-location")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getHomeLocation(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.HomeLocationResponse> $completion);
    
    @retrofit2.http.POST(value = "api/home-location")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object setHomeLocation(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.absensi.app.data.model.HomeLocationRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.GET(value = "api/absensi")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAttendanceHistory(@retrofit2.http.Query(value = "start_date")
    @org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @retrofit2.http.Query(value = "end_date")
    @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.absensi.app.data.model.AttendanceResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/auth/logout")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logout(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.POST(value = "api/auth/change-password")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changePassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.absensi.app.data.model.ChangePasswordRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.GET(value = "api/auth/me")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object me(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.MeResponse> $completion);
    
    @retrofit2.http.GET(value = "api/wfh/tracking")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getWfhTracking(@retrofit2.http.Query(value = "start_date")
    @org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @retrofit2.http.Query(value = "end_date")
    @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.WfhTrackingResponse> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/auth/photo")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadProfilePhoto(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part photo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.absensi.app.data.model.SimpleResponse> $completion);
    
    @retrofit2.http.Streaming()
    @retrofit2.http.GET(value = "api/reports/attendance/pdf")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object downloadAttendanceMonthlyPdf(@retrofit2.http.Query(value = "year")
    int year, @retrofit2.http.Query(value = "month")
    int month, @retrofit2.http.Query(value = "employee_id")
    int employeeId, @retrofit2.http.Query(value = "late_rule")
    @org.jetbrains.annotations.NotNull()
    java.lang.String lateRule, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super okhttp3.ResponseBody> $completion);
    
    @retrofit2.http.Streaming()
    @retrofit2.http.GET(value = "api/reports/attendance/excel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object downloadAttendanceMonthlyExcel(@retrofit2.http.Query(value = "year")
    int year, @retrofit2.http.Query(value = "month")
    int month, @retrofit2.http.Query(value = "employee_id")
    int employeeId, @retrofit2.http.Query(value = "late_rule")
    @org.jetbrains.annotations.NotNull()
    java.lang.String lateRule, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super okhttp3.ResponseBody> $completion);
    
    @retrofit2.http.GET()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object downloadFile(@retrofit2.http.Url()
    @org.jetbrains.annotations.NotNull()
    java.lang.String url, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super okhttp3.ResponseBody> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}