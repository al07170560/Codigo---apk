package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.R;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SimpleDraweeView extends GenericDraweeView {

    @Nullable
    private static Supplier<? extends AbstractDraweeControllerBuilder> sDraweecontrollerbuildersupplier;

    @Nullable
    private AbstractDraweeControllerBuilder mControllerBuilder;

    public static void initialize(Supplier<? extends AbstractDraweeControllerBuilder> draweeControllerBuilderSupplier) {
        sDraweecontrollerbuildersupplier = draweeControllerBuilderSupplier;
    }

    public static void shutDown() {
        sDraweecontrollerbuildersupplier = null;
    }

    public SimpleDraweeView(Context context, GenericDraweeHierarchy hierarchy) {
        super(context, hierarchy);
        init(context, null);
    }

    public SimpleDraweeView(Context context) {
        super(context);
        init(context, null);
    }

    public SimpleDraweeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public SimpleDraweeView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context, attrs);
    }

    public SimpleDraweeView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context, attrs);
    }

    private void init(Context context, @Nullable AttributeSet attrs) {
        int resId;
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("SimpleDraweeView#init");
            }
            if (isInEditMode()) {
                Drawable topLevelDrawable = getTopLevelDrawable();
                if (topLevelDrawable != null) {
                    topLevelDrawable.setVisible(true, false);
                    topLevelDrawable.invalidateSelf();
                }
            } else {
                Preconditions.checkNotNull(sDraweecontrollerbuildersupplier, "SimpleDraweeView was not initialized!");
                this.mControllerBuilder = sDraweecontrollerbuildersupplier.get();
            }
            if (attrs != null) {
                TypedArray gdhAttrs = context.obtainStyledAttributes(attrs, R.styleable.SimpleDraweeView);
                try {
                    if (gdhAttrs.hasValue(R.styleable.SimpleDraweeView_actualImageUri)) {
                        setImageURI(Uri.parse(gdhAttrs.getString(R.styleable.SimpleDraweeView_actualImageUri)), (Object) null);
                    } else if (gdhAttrs.hasValue(R.styleable.SimpleDraweeView_actualImageResource) && (resId = gdhAttrs.getResourceId(R.styleable.SimpleDraweeView_actualImageResource, -1)) != -1) {
                        if (isInEditMode()) {
                            setImageResource(resId);
                        } else {
                            setActualImageResource(resId);
                        }
                    }
                    gdhAttrs.recycle();
                } catch (Throwable th) {
                    gdhAttrs.recycle();
                    throw th;
                }
            }
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
        } catch (Throwable th2) {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
            throw th2;
        }
    }

    public AbstractDraweeControllerBuilder getControllerBuilder() {
        return (AbstractDraweeControllerBuilder) Preconditions.checkNotNull(this.mControllerBuilder);
    }

    public void setImageRequest(@Nullable ImageRequest request) {
        AbstractDraweeControllerBuilder controllerBuilder = (AbstractDraweeControllerBuilder) Preconditions.checkNotNull(this.mControllerBuilder);
        DraweeController controller = controllerBuilder.setImageRequest(request).setOldController(getController()).build();
        setController(controller);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        setImageURI(uri, (Object) null);
    }

    public void setImageURI(@Nullable String uriString) {
        setImageURI(uriString, (Object) null);
    }

    public void setImageURI(@Nullable Uri uri, @Nullable Object callerContext) {
        DraweeController controller = ((AbstractDraweeControllerBuilder) Preconditions.checkNotNull(this.mControllerBuilder)).setCallerContext(callerContext).setUri(uri).setOldController(getController()).build();
        setController(controller);
    }

    public void setImageURI(@Nullable String uriString, @Nullable Object callerContext) {
        Uri uri = uriString != null ? Uri.parse(uriString) : null;
        setImageURI(uri, callerContext);
    }

    public void setActualImageResource(int resourceId) {
        setActualImageResource(resourceId, null);
    }

    public void setActualImageResource(int resourceId, @Nullable Object callerContext) {
        setImageURI(UriUtil.getUriForResourceId(resourceId), callerContext);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
    }
}
