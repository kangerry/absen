package com.absensi.app.ui.tracking;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000267B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0014J\b\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\'H\u0014J\b\u0010(\u001a\u00020$H\u0014J\b\u0010)\u001a\u00020$H\u0014J\u0010\u0010*\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010+\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020$H\u0002J\b\u0010.\u001a\u00020$H\u0002J\b\u0010/\u001a\u00020$H\u0002J\b\u00100\u001a\u00020$H\u0002J\b\u00101\u001a\u00020$H\u0002J\b\u00102\u001a\u00020$H\u0002J\u0010\u00103\u001a\u00020$2\u0006\u00104\u001a\u000205H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00068"}, d2 = {"Lcom/absensi/app/ui/tracking/TrackingActivity;", "Lcom/absensi/app/ui/BaseActivity;", "Lcom/absensi/app/ui/tracking/TrackingViewModel;", "()V", "binding", "Lcom/absensi/app/databinding/ActivityTrackingBinding;", "dateFormat", "Ljava/text/SimpleDateFormat;", "endDate", "", "homeCircle", "Lorg/osmdroid/views/overlay/Polygon;", "markerEnd", "Lorg/osmdroid/views/overlay/Marker;", "markerHome", "markerMyLocation", "markerStart", "pathLayer", "Lorg/osmdroid/views/overlay/Polyline;", "refreshTrackingStatusJob", "Lkotlinx/coroutines/Job;", "startDate", "buildCircle", "center", "Lorg/osmdroid/util/GeoPoint;", "radiusMeters", "", "buildSummaryText", "payload", "Lcom/absensi/app/data/model/WfhTrackingResponse;", "createViewModel", "repository", "Lcom/absensi/app/data/repository/AbsensiRepository;", "sessionManager", "Lcom/absensi/app/utils/SessionManager;", "load", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "render", "renderMap", "setupList", "setupMap", "showDateRangePicker", "showMyLocation", "startTrackingStatusRefresh", "stopTrackingStatusRefresh", "updateDateLabel", "updateTrackingStatus", "debugState", "Lcom/absensi/app/utils/DebugState;", "SegmentAdapter", "SegmentViewHolder", "app_debug"})
public final class TrackingActivity extends com.absensi.app.ui.BaseActivity<com.absensi.app.ui.tracking.TrackingViewModel> {
    private com.absensi.app.databinding.ActivityTrackingBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final java.text.SimpleDateFormat dateFormat = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String startDate;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String endDate;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job refreshTrackingStatusJob;
    @org.jetbrains.annotations.Nullable()
    private org.osmdroid.views.overlay.Polyline pathLayer;
    @org.jetbrains.annotations.Nullable()
    private org.osmdroid.views.overlay.Marker markerHome;
    @org.jetbrains.annotations.Nullable()
    private org.osmdroid.views.overlay.Marker markerStart;
    @org.jetbrains.annotations.Nullable()
    private org.osmdroid.views.overlay.Marker markerEnd;
    @org.jetbrains.annotations.Nullable()
    private org.osmdroid.views.overlay.Marker markerMyLocation;
    @org.jetbrains.annotations.Nullable()
    private org.osmdroid.views.overlay.Polygon homeCircle;
    
    public TrackingActivity() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    protected com.absensi.app.ui.tracking.TrackingViewModel createViewModel(@org.jetbrains.annotations.NotNull()
    com.absensi.app.data.repository.AbsensiRepository repository, @org.jetbrains.annotations.NotNull()
    com.absensi.app.utils.SessionManager sessionManager) {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void updateTrackingStatus(com.absensi.app.utils.DebugState debugState) {
    }
    
    private final void setupMap() {
    }
    
    private final void setupList() {
    }
    
    private final void load() {
    }
    
    private final void updateDateLabel() {
    }
    
    private final void showDateRangePicker() {
    }
    
    private final void render(com.absensi.app.data.model.WfhTrackingResponse payload) {
    }
    
    private final java.lang.String buildSummaryText(com.absensi.app.data.model.WfhTrackingResponse payload) {
        return null;
    }
    
    private final void renderMap(com.absensi.app.data.model.WfhTrackingResponse payload) {
    }
    
    private final org.osmdroid.views.overlay.Polygon buildCircle(org.osmdroid.util.GeoPoint center, double radiusMeters) {
        return null;
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    private final void startTrackingStatusRefresh() {
    }
    
    private final void stopTrackingStatusRefresh() {
    }
    
    private final void showMyLocation() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0014\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/absensi/app/ui/tracking/TrackingActivity$SegmentAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/absensi/app/ui/tracking/TrackingActivity$SegmentViewHolder;", "items", "", "Lcom/absensi/app/data/model/WfhTrackingSegment;", "onClick", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "update", "newItems", "app_debug"})
    static final class SegmentAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.absensi.app.ui.tracking.TrackingActivity.SegmentViewHolder> {
        @org.jetbrains.annotations.NotNull()
        private java.util.List<com.absensi.app.data.model.WfhTrackingSegment> items;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.absensi.app.data.model.WfhTrackingSegment, kotlin.Unit> onClick = null;
        
        public SegmentAdapter(@org.jetbrains.annotations.NotNull()
        java.util.List<com.absensi.app.data.model.WfhTrackingSegment> items, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.absensi.app.data.model.WfhTrackingSegment, kotlin.Unit> onClick) {
            super();
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.absensi.app.ui.tracking.TrackingActivity.SegmentViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.ViewGroup parent, int viewType) {
            return null;
        }
        
        @java.lang.Override()
        public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
        com.absensi.app.ui.tracking.TrackingActivity.SegmentViewHolder holder, int position) {
        }
        
        @java.lang.Override()
        public int getItemCount() {
            return 0;
        }
        
        public final void update(@org.jetbrains.annotations.NotNull()
        java.util.List<com.absensi.app.data.model.WfhTrackingSegment> newItems) {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/absensi/app/ui/tracking/TrackingActivity$SegmentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "app_debug"})
    static final class SegmentViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        
        public SegmentViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.View view) {
            super(null);
        }
    }
}