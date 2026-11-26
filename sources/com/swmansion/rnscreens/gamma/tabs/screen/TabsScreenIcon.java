package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.swmansion.rnscreens.gamma.helpers.IconResolution;
import com.swmansion.rnscreens.gamma.helpers.NoTintDrawable;
import com.swmansion.rnscreens.gamma.helpers.PropIconResolver;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TabsScreenIcon.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010(\u001a\u00020\u0006J\b\u0010)\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R/\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIcon;", "", "context", "Landroid/content/Context;", "onChanged", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "<set-?>", "", "drawableResourceName", "getDrawableResourceName", "()Ljava/lang/String;", "setDrawableResourceName", "(Ljava/lang/String;)V", "drawableResourceName$delegate", "Lkotlin/properties/ReadWriteProperty;", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", "tinting", "getTinting", "()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", "setTinting", "(Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;)V", "tinting$delegate", "imageUri", "getImageUri", "setImageUri", "imageUri$delegate", "value", "Landroid/graphics/drawable/Drawable;", "drawable", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "isInvalidated", "", "resolver", "Lcom/swmansion/rnscreens/gamma/helpers/PropIconResolver;", "rawDrawable", "appliedTinting", "resolveIfNeeded", "emit", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsScreenIcon {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreenIcon.class, "drawableResourceName", "getDrawableResourceName()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreenIcon.class, "tinting", "getTinting()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreenIcon.class, "imageUri", "getImageUri()Ljava/lang/String;", 0))};
    private TabsScreenIconTinting appliedTinting;
    private final Context context;
    private Drawable drawable;

    /* JADX INFO: renamed from: drawableResourceName$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty drawableResourceName;

    /* JADX INFO: renamed from: imageUri$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty imageUri;
    private boolean isInvalidated;
    private final Function0<Unit> onChanged;
    private Drawable rawDrawable;
    private final PropIconResolver resolver;

    /* JADX INFO: renamed from: tinting$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty tinting;

    public TabsScreenIcon(Context context, Function0<Unit> onChanged) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        this.context = context;
        this.onChanged = onChanged;
        Delegates delegates = Delegates.INSTANCE;
        final Object initialValue$iv = null;
        this.drawableResourceName = new ObservableProperty<String>(initialValue$iv) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenIcon$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, String oldValue, String newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (!Intrinsics.areEqual(newValue, oldValue)) {
                    this.isInvalidated = true;
                }
            }
        };
        Delegates delegates2 = Delegates.INSTANCE;
        final Object initialValue$iv2 = TabsScreenIconTinting.DEFAULT;
        this.tinting = new ObservableProperty<TabsScreenIconTinting>(initialValue$iv2) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenIcon$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, TabsScreenIconTinting oldValue, TabsScreenIconTinting newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (newValue != oldValue) {
                    this.isInvalidated = true;
                }
            }
        };
        Delegates delegates3 = Delegates.INSTANCE;
        final Object initialValue$iv3 = null;
        this.imageUri = new ObservableProperty<String>(initialValue$iv3) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenIcon$special$$inlined$observable$3
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, String oldValue, String newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (!Intrinsics.areEqual(newValue, oldValue)) {
                    this.isInvalidated = true;
                }
            }
        };
        this.resolver = new PropIconResolver();
        this.appliedTinting = TabsScreenIconTinting.DEFAULT;
    }

    public final String getDrawableResourceName() {
        return (String) this.drawableResourceName.getValue(this, $$delegatedProperties[0]);
    }

    public final void setDrawableResourceName(String str) {
        this.drawableResourceName.setValue(this, $$delegatedProperties[0], str);
    }

    public final TabsScreenIconTinting getTinting() {
        return (TabsScreenIconTinting) this.tinting.getValue(this, $$delegatedProperties[1]);
    }

    public final void setTinting(TabsScreenIconTinting tabsScreenIconTinting) {
        Intrinsics.checkNotNullParameter(tabsScreenIconTinting, "<set-?>");
        this.tinting.setValue(this, $$delegatedProperties[1], tabsScreenIconTinting);
    }

    public final String getImageUri() {
        return (String) this.imageUri.getValue(this, $$delegatedProperties[2]);
    }

    public final void setImageUri(String str) {
        this.imageUri.setValue(this, $$delegatedProperties[2], str);
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final void resolveIfNeeded() {
        if (!this.isInvalidated) {
            return;
        }
        this.isInvalidated = false;
        this.resolver.resolve(this.context, getDrawableResourceName(), getImageUri(), new Function1() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenIcon$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabsScreenIcon.resolveIfNeeded$lambda$3(this.f$0, (IconResolution) obj);
            }
        });
    }

    static final Unit resolveIfNeeded$lambda$3(TabsScreenIcon this$0, IconResolution result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result, IconResolution.Unchanged.INSTANCE)) {
            if (this$0.getTinting() != this$0.appliedTinting) {
                this$0.emit();
            }
        } else {
            if (!(result instanceof IconResolution.Resolved)) {
                throw new NoWhenBranchMatchedException();
            }
            this$0.rawDrawable = ((IconResolution.Resolved) result).getDrawable();
            this$0.emit();
        }
        return Unit.INSTANCE;
    }

    private final void emit() {
        this.appliedTinting = getTinting();
        Drawable it = this.rawDrawable;
        if (it == null) {
            it = null;
        } else if (getTinting() == TabsScreenIconTinting.ORIGINAL) {
            it = new NoTintDrawable(it);
        }
        if (it != this.drawable) {
            this.drawable = it;
            this.onChanged.invoke();
        }
    }
}
