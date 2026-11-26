package com.swmansion.rnscreens.gamma.stack.header;

import android.R;
import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderType;
import com.swmansion.rnscreens.utils.DimensionUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackHeaderAppBarLayout.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \f2\u00020\u0001:\u0003\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout;", "Lcom/google/android/material/appbar/AppBarLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "getToolbar", "()Lcom/google/android/material/appbar/MaterialToolbar;", "Small", "Collapsing", "Companion", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout$Collapsing;", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout$Small;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class StackHeaderAppBarLayout extends AppBarLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ StackHeaderAppBarLayout(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public abstract MaterialToolbar getToolbar();

    private StackHeaderAppBarLayout(Context context) {
        super(context);
        CoordinatorLayout.LayoutParams $this$_init__u24lambda_u240 = new CoordinatorLayout.LayoutParams(-1, -2);
        $this$_init__u24lambda_u240.setBehavior(new StackHeaderAppBarLayoutBehavior());
        setLayoutParams($this$_init__u24lambda_u240);
        setLiftOnScroll(true);
        setFitsSystemWindows(true);
    }

    /* JADX INFO: compiled from: StackHeaderAppBarLayout.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout$Small;", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "getToolbar", "()Lcom/google/android/material/appbar/MaterialToolbar;", "managedTitleView", "Landroidx/appcompat/widget/AppCompatTextView;", "getManagedTitleView$react_native_screens_debug", "()Landroidx/appcompat/widget/AppCompatTextView;", "setManagedTitleView$react_native_screens_debug", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Small extends StackHeaderAppBarLayout {
        private AppCompatTextView managedTitleView;
        private final MaterialToolbar toolbar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Small(Context context) {
            super(context, null);
            Intrinsics.checkNotNullParameter(context, "context");
            MaterialToolbar $this$toolbar_u24lambda_u240 = new MaterialToolbar(context);
            $this$toolbar_u24lambda_u240.setElevation(0.0f);
            $this$toolbar_u24lambda_u240.setLayoutParams(new AppBarLayout.LayoutParams(-1, -2));
            this.toolbar = $this$toolbar_u24lambda_u240;
            addView(getToolbar());
        }

        @Override // com.swmansion.rnscreens.gamma.stack.header.StackHeaderAppBarLayout
        public MaterialToolbar getToolbar() {
            return this.toolbar;
        }

        /* JADX INFO: renamed from: getManagedTitleView$react_native_screens_debug, reason: from getter */
        public final AppCompatTextView getManagedTitleView() {
            return this.managedTitleView;
        }

        public final void setManagedTitleView$react_native_screens_debug(AppCompatTextView appCompatTextView) {
            this.managedTitleView = appCompatTextView;
        }
    }

    /* JADX INFO: compiled from: StackHeaderAppBarLayout.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout$Collapsing;", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout;", "context", "Landroid/content/Context;", "type", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", "<init>", "(Landroid/content/Context;Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;)V", "getType", "()Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "getToolbar", "()Lcom/google/android/material/appbar/MaterialToolbar;", "collapsingToolbarLayout", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "getCollapsingToolbarLayout$react_native_screens_debug", "()Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Collapsing extends StackHeaderAppBarLayout {
        private final CollapsingToolbarLayout collapsingToolbarLayout;
        private final MaterialToolbar toolbar;
        private final StackHeaderType type;

        /* JADX INFO: compiled from: StackHeaderAppBarLayout.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StackHeaderType.values().length];
                try {
                    iArr[StackHeaderType.MEDIUM.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[StackHeaderType.LARGE.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final StackHeaderType getType() {
            return this.type;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Collapsing(Context context, StackHeaderType type) {
            Pair pair;
            super(context, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            MaterialToolbar $this$toolbar_u24lambda_u241 = new MaterialToolbar(context);
            $this$toolbar_u24lambda_u241.setElevation(0.0f);
            CollapsingToolbarLayout.LayoutParams $this$toolbar_u24lambda_u241_u24lambda_u240 = new CollapsingToolbarLayout.LayoutParams(-1, DimensionUtilsKt.resolveDimensionAttr(context, R.attr.actionBarSize));
            boolean z = true;
            $this$toolbar_u24lambda_u241_u24lambda_u240.setCollapseMode(1);
            $this$toolbar_u24lambda_u241.setLayoutParams($this$toolbar_u24lambda_u241_u24lambda_u240);
            this.toolbar = $this$toolbar_u24lambda_u241;
            Collapsing $this$collapsingToolbarLayout_u24lambda_u243 = this;
            switch (WhenMappings.$EnumSwitchMapping$0[$this$collapsingToolbarLayout_u24lambda_u243.type.ordinal()]) {
                case 1:
                    pair = new Pair(Integer.valueOf(com.google.android.material.R.attr.collapsingToolbarLayoutMediumStyle), Integer.valueOf(com.google.android.material.R.attr.collapsingToolbarLayoutMediumSize));
                    break;
                case 2:
                    pair = new Pair(Integer.valueOf(com.google.android.material.R.attr.collapsingToolbarLayoutLargeStyle), Integer.valueOf(com.google.android.material.R.attr.collapsingToolbarLayoutLargeSize));
                    break;
                default:
                    throw new IllegalStateException("[RNScreens] Invalid header mode.".toString());
            }
            int styleAttr = ((Number) pair.component1()).intValue();
            int sizeAttr = ((Number) pair.component2()).intValue();
            CollapsingToolbarLayout $this$collapsingToolbarLayout_u24lambda_u243_u24lambda_u242 = new CollapsingToolbarLayout(context, null, styleAttr);
            $this$collapsingToolbarLayout_u24lambda_u243_u24lambda_u242.setLayoutParams(new AppBarLayout.LayoutParams(-1, DimensionUtilsKt.resolveDimensionAttr(context, sizeAttr)));
            $this$collapsingToolbarLayout_u24lambda_u243_u24lambda_u242.addView($this$collapsingToolbarLayout_u24lambda_u243.getToolbar());
            this.collapsingToolbarLayout = $this$collapsingToolbarLayout_u24lambda_u243_u24lambda_u242;
            if (this.type != StackHeaderType.MEDIUM && this.type != StackHeaderType.LARGE) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("[RNScreens] Collapsing StackHeaderAppBarLayout must be MEDIUM or LARGE type.".toString());
            }
            addView(this.collapsingToolbarLayout);
        }

        @Override // com.swmansion.rnscreens.gamma.stack.header.StackHeaderAppBarLayout
        public MaterialToolbar getToolbar() {
            return this.toolbar;
        }

        /* JADX INFO: renamed from: getCollapsingToolbarLayout$react_native_screens_debug, reason: from getter */
        public final CollapsingToolbarLayout getCollapsingToolbarLayout() {
            return this.collapsingToolbarLayout;
        }
    }

    /* JADX INFO: compiled from: StackHeaderAppBarLayout.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout$Companion;", "", "<init>", "()V", "create", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout;", "context", "Landroid/content/Context;", "type", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: StackHeaderAppBarLayout.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StackHeaderType.values().length];
                try {
                    iArr[StackHeaderType.SMALL.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[StackHeaderType.MEDIUM.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[StackHeaderType.LARGE.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StackHeaderAppBarLayout create(Context context, StackHeaderType type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    return new Small(context);
                case 2:
                case 3:
                    return new Collapsing(context, type);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
