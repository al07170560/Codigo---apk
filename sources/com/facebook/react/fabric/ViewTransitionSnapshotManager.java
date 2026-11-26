package com.facebook.react.fabric;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ViewTransitionSnapshotManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000bH\u0003J\b\u0010\u0016\u001a\u00020\u0013H\u0003J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nJ \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003J\u0016\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nJ\u0006\u0010!\u001a\u00020\u0013J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020#H\u0016J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020#H\u0017J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020#H\u0016J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020#H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\f8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/facebook/react/fabric/ViewTransitionSnapshotManager;", "Lcom/facebook/react/bridge/UIManagerListener;", "uiManager", "Lcom/facebook/react/fabric/FabricUIManager;", "mountingManager", "Lcom/facebook/react/fabric/mounting/MountingManager;", "<init>", "(Lcom/facebook/react/fabric/FabricUIManager;Lcom/facebook/react/fabric/mounting/MountingManager;)V", "viewSnapshots", "Ljava/util/LinkedHashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/LinkedHashMap;", "pendingTargets", "listenerRegistered", "", "mainHandler", "Landroid/os/Handler;", "onBitmapCaptured", "", "reactTag", "bitmap", "ensureListenerRegistered", "captureViewSnapshot", "surfaceId", "captureHardwareBitmap", "view", "Landroid/view/View;", "window", "Landroid/view/Window;", "setViewSnapshot", "sourceTag", "targetTag", "clearPendingSnapshots", "willDispatchViewUpdates", "Lcom/facebook/react/bridge/UIManager;", "willMountItems", "didMountItems", "didDispatchMountItems", "didScheduleMountItems", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewTransitionSnapshotManager implements UIManagerListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean listenerRegistered;
    private final Handler mainHandler;
    private final MountingManager mountingManager;
    private final LinkedHashMap<Integer, Integer> pendingTargets;
    private final FabricUIManager uiManager;
    private final LinkedHashMap<Integer, Bitmap> viewSnapshots;

    public ViewTransitionSnapshotManager(FabricUIManager uiManager, MountingManager mountingManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        this.uiManager = uiManager;
        this.mountingManager = mountingManager;
        this.viewSnapshots = new LinkedHashMap<>();
        this.pendingTargets = new LinkedHashMap<>();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: compiled from: ViewTransitionSnapshotManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"Lcom/facebook/react/fabric/ViewTransitionSnapshotManager$Companion;", "", "<init>", "()V", "captureSoftwareBitmap", "Landroid/graphics/Bitmap;", "view", "Landroid/view/View;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap captureSoftwareBitmap(View view) {
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                int width$iv = view.getWidth();
                int height$iv = view.getHeight();
                Bitmap.Config config$iv = Bitmap.Config.ARGB_8888;
                Bitmap bitmap = Bitmap.createBitmap(width$iv, height$iv, config$iv);
                Intrinsics.checkExpressionValueIsNotNull(bitmap, "Bitmap.createBitmap(width, height, config)");
                view.draw(new Canvas(bitmap));
                return bitmap;
            }
            return null;
        }
    }

    private final void onBitmapCaptured(int reactTag, Bitmap bitmap) {
        this.viewSnapshots.put(Integer.valueOf(reactTag), bitmap);
        if (this.pendingTargets.containsKey(Integer.valueOf(reactTag))) {
            ensureListenerRegistered();
        }
    }

    private final void ensureListenerRegistered() {
        if (!this.listenerRegistered) {
            this.listenerRegistered = true;
            this.uiManager.addUIManagerEventListener(this);
        }
    }

    public final void captureViewSnapshot(final int reactTag, final int surfaceId) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.ViewTransitionSnapshotManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ViewTransitionSnapshotManager.captureViewSnapshot$lambda$2(this.f$0, surfaceId, reactTag);
            }
        });
    }

    static final void captureViewSnapshot$lambda$2(ViewTransitionSnapshotManager this$0, int $surfaceId, int $reactTag) {
        Activity currentActivity;
        SurfaceMountingManager smm = this$0.mountingManager.getSurfaceManager($surfaceId);
        if (smm != null && smm.getViewExists($reactTag)) {
            View view = smm.getView($reactTag);
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                return;
            }
            if (!ReactNativeFeatureFlags.viewTransitionUseHardwareBitmapAndroid() || Build.VERSION.SDK_INT < 26) {
                Bitmap it = INSTANCE.captureSoftwareBitmap(view);
                if (it != null) {
                    this$0.onBitmapCaptured($reactTag, it);
                    return;
                }
                return;
            }
            Context context = view.getContext();
            Window window = null;
            ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
            if (reactContext != null && (currentActivity = reactContext.getCurrentActivity()) != null) {
                window = currentActivity.getWindow();
            }
            if (window == null) {
                Bitmap it2 = INSTANCE.captureSoftwareBitmap(view);
                if (it2 != null) {
                    this$0.onBitmapCaptured($reactTag, it2);
                    return;
                }
                return;
            }
            this$0.captureHardwareBitmap(view, $reactTag, window);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    private final void captureHardwareBitmap(final View view, final int reactTag, Window window) {
        final ViewTransitionSnapshotManager viewTransitionSnapshotManager;
        Bitmap it;
        int[] location = new int[2];
        view.getLocationInWindow(location);
        final int viewWidth = view.getWidth();
        final int viewHeight = view.getHeight();
        if (viewWidth > 0 && viewHeight > 0) {
            Rect viewRect = new Rect(location[0], location[1], location[0] + viewWidth, location[1] + viewHeight);
            int windowWidth = window.getDecorView().getWidth();
            int windowHeight = window.getDecorView().getHeight();
            Rect clampedRect = new Rect(RangesKt.coerceAtLeast(viewRect.left, 0), RangesKt.coerceAtLeast(viewRect.top, 0), RangesKt.coerceAtMost(viewRect.right, windowWidth), RangesKt.coerceAtMost(viewRect.bottom, windowHeight));
            if (clampedRect.isEmpty()) {
                return;
            }
            int width$iv = clampedRect.width();
            int height$iv = clampedRect.height();
            Bitmap.Config config$iv = Bitmap.Config.ARGB_8888;
            final Bitmap clampedBitmap = Bitmap.createBitmap(width$iv, height$iv, config$iv);
            Intrinsics.checkExpressionValueIsNotNull(clampedBitmap, "Bitmap.createBitmap(width, height, config)");
            final int offsetX = clampedRect.left - viewRect.left;
            final int offsetY = clampedRect.top - viewRect.top;
            try {
                viewTransitionSnapshotManager = this;
                try {
                    try {
                        PixelCopy.request(window, clampedRect, clampedBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.facebook.react.fabric.ViewTransitionSnapshotManager$$ExternalSyntheticLambda2
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i) {
                                ViewTransitionSnapshotManager.captureHardwareBitmap$lambda$4(viewWidth, viewHeight, clampedBitmap, offsetX, offsetY, viewTransitionSnapshotManager, reactTag, view, i);
                            }
                        }, viewTransitionSnapshotManager.mainHandler);
                    } catch (IllegalArgumentException e) {
                        clampedBitmap.recycle();
                        it = INSTANCE.captureSoftwareBitmap(view);
                        if (it != null) {
                            viewTransitionSnapshotManager.onBitmapCaptured(reactTag, it);
                        }
                    }
                } catch (IllegalArgumentException e2) {
                    clampedBitmap.recycle();
                    it = INSTANCE.captureSoftwareBitmap(view);
                    if (it != null) {
                        viewTransitionSnapshotManager.onBitmapCaptured(reactTag, it);
                    }
                }
            } catch (IllegalArgumentException e3) {
                viewTransitionSnapshotManager = this;
            }
        }
    }

    static final void captureHardwareBitmap$lambda$4(int $viewWidth, int $viewHeight, Bitmap $clampedBitmap, int $offsetX, int $offsetY, ViewTransitionSnapshotManager this$0, int $reactTag, View $view, int copyResult) {
        if (copyResult != 0) {
            $clampedBitmap.recycle();
            Bitmap it = INSTANCE.captureSoftwareBitmap($view);
            if (it != null) {
                this$0.onBitmapCaptured($reactTag, it);
                return;
            }
            return;
        }
        Bitmap.Config config$iv = Bitmap.Config.ARGB_8888;
        Bitmap fullBitmap = Bitmap.createBitmap($viewWidth, $viewHeight, config$iv);
        Intrinsics.checkExpressionValueIsNotNull(fullBitmap, "Bitmap.createBitmap(width, height, config)");
        new Canvas(fullBitmap).drawBitmap($clampedBitmap, $offsetX, $offsetY, (Paint) null);
        $clampedBitmap.recycle();
        this$0.onBitmapCaptured($reactTag, fullBitmap);
    }

    public final void setViewSnapshot(final int sourceTag, final int targetTag) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.ViewTransitionSnapshotManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewTransitionSnapshotManager.setViewSnapshot$lambda$6(this.f$0, sourceTag, targetTag);
            }
        });
    }

    static final void setViewSnapshot$lambda$6(ViewTransitionSnapshotManager this$0, int $sourceTag, int $targetTag) {
        this$0.pendingTargets.put(Integer.valueOf($sourceTag), Integer.valueOf($targetTag));
        if (this$0.viewSnapshots.containsKey(Integer.valueOf($sourceTag))) {
            this$0.ensureListenerRegistered();
        }
    }

    public final void clearPendingSnapshots() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.ViewTransitionSnapshotManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ViewTransitionSnapshotManager.clearPendingSnapshots$lambda$7(this.f$0);
            }
        });
    }

    static final void clearPendingSnapshots$lambda$7(ViewTransitionSnapshotManager this$0) {
        this$0.viewSnapshots.clear();
        this$0.pendingTargets.clear();
        if (this$0.listenerRegistered) {
            this$0.listenerRegistered = false;
            this$0.uiManager.removeUIManagerEventListener(this$0);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        for (Map.Entry<Integer, Integer> entry : this.pendingTargets.entrySet()) {
            int sourceTag = entry.getKey().intValue();
            int targetTag = entry.getValue().intValue();
            SurfaceMountingManager smm = this.mountingManager.getSurfaceManagerForView(targetTag);
            if (smm != null && (bitmap = this.viewSnapshots.get(Integer.valueOf(sourceTag))) != null) {
                smm.applyViewSnapshot(targetTag, bitmap);
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }
}
