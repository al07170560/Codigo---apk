package com.facebook.react.views.debuggingoverlay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebuggingOverlay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0007J\u0016\u0010\u0017\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J\b\u0010\u0019\u001a\u00020\u0014H\u0007J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "traceUpdatePaint", "Landroid/graphics/Paint;", "traceUpdatesToDisplayMap", "Ljava/util/HashMap;", "", "Lcom/facebook/react/views/debuggingoverlay/TraceUpdate;", "Lkotlin/collections/HashMap;", "traceUpdateIdToCleanupRunnableMap", "Ljava/lang/Runnable;", "highlightedElementsPaint", "highlightedElementsRectangles", "", "Landroid/graphics/RectF;", "setTraceUpdates", "", "traceUpdates", "", "setHighlightedElementsRectangles", "elementsRectangles", "clearElementsHighlights", "onDraw", "canvas", "Landroid/graphics/Canvas;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DebuggingOverlay extends View {
    private final Paint highlightedElementsPaint;
    private List<RectF> highlightedElementsRectangles;
    private final HashMap<Integer, Runnable> traceUpdateIdToCleanupRunnableMap;
    private final Paint traceUpdatePaint;
    private final HashMap<Integer, TraceUpdate> traceUpdatesToDisplayMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebuggingOverlay(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.traceUpdatePaint = new Paint();
        this.traceUpdatesToDisplayMap = new HashMap<>();
        this.traceUpdateIdToCleanupRunnableMap = new HashMap<>();
        this.highlightedElementsPaint = new Paint();
        this.highlightedElementsRectangles = new ArrayList();
        this.traceUpdatePaint.setStyle(Paint.Style.STROKE);
        this.traceUpdatePaint.setStrokeWidth(6.0f);
        this.highlightedElementsPaint.setStyle(Paint.Style.FILL);
        this.highlightedElementsPaint.setColor(-859248897);
    }

    public final void setTraceUpdates(List<TraceUpdate> traceUpdates) {
        Intrinsics.checkNotNullParameter(traceUpdates, "traceUpdates");
        for (TraceUpdate traceUpdate : traceUpdates) {
            int traceUpdateId = traceUpdate.getId();
            if (this.traceUpdateIdToCleanupRunnableMap.containsKey(Integer.valueOf(traceUpdateId))) {
                Runnable runnable = this.traceUpdateIdToCleanupRunnableMap.get(Integer.valueOf(traceUpdateId));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                this.traceUpdateIdToCleanupRunnableMap.remove(Integer.valueOf(traceUpdateId));
            }
            this.traceUpdatesToDisplayMap.put(Integer.valueOf(traceUpdateId), traceUpdate);
        }
        invalidate();
    }

    public final void setHighlightedElementsRectangles(List<RectF> elementsRectangles) {
        Intrinsics.checkNotNullParameter(elementsRectangles, "elementsRectangles");
        this.highlightedElementsRectangles = elementsRectangles;
        invalidate();
    }

    public final void clearElementsHighlights() {
        this.highlightedElementsRectangles.clear();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        for (TraceUpdate traceUpdate : this.traceUpdatesToDisplayMap.values()) {
            Intrinsics.checkNotNullExpressionValue(traceUpdate, "next(...)");
            TraceUpdate traceUpdate2 = traceUpdate;
            this.traceUpdatePaint.setColor(traceUpdate2.getColor());
            canvas.drawRect(traceUpdate2.getRectangle(), this.traceUpdatePaint);
            final int traceUpdateId = traceUpdate2.getId();
            Runnable block = new Runnable() { // from class: com.facebook.react.views.debuggingoverlay.DebuggingOverlay$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DebuggingOverlay.onDraw$lambda$1(this.f$0, traceUpdateId);
                }
            };
            if (!this.traceUpdateIdToCleanupRunnableMap.containsKey(Integer.valueOf(traceUpdateId))) {
                this.traceUpdateIdToCleanupRunnableMap.put(Integer.valueOf(traceUpdateId), block);
                UiThreadUtil.runOnUiThread(block, 2000L);
            }
        }
        for (RectF elementRectangle : this.highlightedElementsRectangles) {
            canvas.drawRect(elementRectangle, this.highlightedElementsPaint);
        }
    }

    static final void onDraw$lambda$1(DebuggingOverlay this$0, int $traceUpdateId) {
        this$0.traceUpdatesToDisplayMap.remove(Integer.valueOf($traceUpdateId));
        this$0.traceUpdateIdToCleanupRunnableMap.remove(Integer.valueOf($traceUpdateId));
        this$0.invalidate();
    }
}
