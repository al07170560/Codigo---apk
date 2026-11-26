package com.facebook.react.views.text;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import com.facebook.react.R;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.text.internal.span.ReactClickableSpan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactTextViewAccessibilityDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 22\u00020\u0001:\u000223B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005H\u0014J\"\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\u0014\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0014J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0014J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J5\u0010\u001d\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u000e\u0010!\u001a\n\u0012\u0004\u0012\u0002H\u001e\u0018\u00010\"H\u0004¢\u0006\u0002\u0010#J\n\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0018\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010+\u001a\u00020)H\u0014J\u0012\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u0004\u0018\u0001012\u0006\u0010'\u001a\u00020\u0003H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate;", "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate;", "view", "Landroid/view/View;", "originalFocus", "", "originalImportantForAccessibility", "", "<init>", "(Landroid/view/View;ZI)V", "accessibilityLinks", "Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate$AccessibilityLinks;", "onVirtualViewKeyboardFocusChanged", "", "virtualViewId", "hasFocus", "onPerformActionForVirtualView", "action", "arguments", "Landroid/os/Bundle;", "getVisibleVirtualViews", "virtualViewIds", "", "getVirtualViewAt", "x", "", "y", "getLayoutFromHost", "Landroid/text/Layout;", "getFirstSpan", "T", ViewProps.START, ViewProps.END, "classType", "Ljava/lang/Class;", "(IILjava/lang/Class;)Ljava/lang/Object;", "getSpannedFromHost", "Landroid/text/Spanned;", "onInitializeAccessibilityNodeInfo", "host", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "onPopulateNodeForVirtualView", "node", "getBoundsInParent", "Landroid/graphics/Rect;", "accessibleLink", "Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate$AccessibilityLinks$AccessibleLink;", "getAccessibilityNodeProvider", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "Companion", "AccessibilityLinks", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactTextViewAccessibilityDelegate extends ReactAccessibilityDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AccessibilityLinks accessibilityLinks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactTextViewAccessibilityDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
        super(view, originalFocus, originalImportantForAccessibility);
        Intrinsics.checkNotNullParameter(view, "view");
        this.accessibilityLinks = (AccessibilityLinks) getHostView().getTag(R.id.accessibility_links);
    }

    /* JADX INFO: compiled from: ReactTextViewAccessibilityDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate$Companion;", "", "<init>", "()V", "setDelegate", "", "view", "Landroid/view/View;", "originalFocus", "", "originalImportantForAccessibility", "", "resetDelegate", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (!ViewCompat.hasAccessibilityDelegate(view)) {
                if (view.getTag(R.id.accessibility_role) != null || view.getTag(R.id.accessibility_state) != null || view.getTag(R.id.accessibility_actions) != null || view.getTag(R.id.react_test_id) != null || view.getTag(R.id.accessibility_collection_item) != null || view.getTag(R.id.accessibility_links) != null || view.getTag(R.id.role) != null) {
                    ViewCompat.setAccessibilityDelegate(view, new ReactTextViewAccessibilityDelegate(view, originalFocus, originalImportantForAccessibility));
                }
            }
        }

        public final void resetDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
            Intrinsics.checkNotNullParameter(view, "view");
            ViewCompat.setAccessibilityDelegate(view, new ReactTextViewAccessibilityDelegate(view, originalFocus, originalImportantForAccessibility));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected void onVirtualViewKeyboardFocusChanged(int virtualViewId, boolean hasFocus) {
        AccessibilityLinks accessibilityLinks;
        AccessibilityLinks.AccessibleLink link;
        ClickableSpan span;
        if (this.accessibilityLinks == null || (accessibilityLinks = this.accessibilityLinks) == null || (link = accessibilityLinks.getLinkById(virtualViewId)) == null || (span = (ClickableSpan) getFirstSpan(link.getStart(), link.getEnd(), ClickableSpan.class)) == null) {
            return;
        }
        if ((span instanceof ReactClickableSpan) && (getHostView() instanceof TextView)) {
            ((ReactClickableSpan) span).setKeyboardFocused(hasFocus);
            View hostView = getHostView();
            Intrinsics.checkNotNull(hostView, "null cannot be cast to non-null type android.widget.TextView");
            ((ReactClickableSpan) span).setFocusBgColor(((TextView) hostView).getHighlightColor());
            getHostView().invalidate();
            return;
        }
        if (getHostView() instanceof PreparedLayoutTextView) {
            if (hasFocus) {
                View hostView2 = getHostView();
                Intrinsics.checkNotNull(hostView2, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) hostView2).setSelection(link.getStart(), link.getEnd());
            } else {
                View hostView3 = getHostView();
                Intrinsics.checkNotNull(hostView3, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) hostView3).clearSelection();
            }
        }
    }

    @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.customview.widget.ExploreByTouchHelper
    protected boolean onPerformActionForVirtualView(int virtualViewId, int action, Bundle arguments) {
        AccessibilityLinks accessibilityLinks;
        AccessibilityLinks.AccessibleLink link;
        ClickableSpan span;
        if (this.accessibilityLinks == null || (accessibilityLinks = this.accessibilityLinks) == null || (link = accessibilityLinks.getLinkById(virtualViewId)) == null || (span = (ClickableSpan) getFirstSpan(link.getStart(), link.getEnd(), ClickableSpan.class)) == null || action != 16) {
            return false;
        }
        span.onClick(getHostView());
        return true;
    }

    @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.customview.widget.ExploreByTouchHelper
    protected void getVisibleVirtualViews(List<Integer> virtualViewIds) {
        Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
        AccessibilityLinks accessibilityLinks = this.accessibilityLinks;
        if (accessibilityLinks == null) {
            return;
        }
        int size = accessibilityLinks.size();
        for (int i = 0; i < size; i++) {
            virtualViewIds.add(Integer.valueOf(i));
        }
    }

    @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.customview.widget.ExploreByTouchHelper
    protected int getVirtualViewAt(float x, float y) {
        Spanned spanned;
        AccessibilityLinks accessibilityLinks = this.accessibilityLinks;
        if (accessibilityLinks == null || accessibilityLinks.size() == 0 || (!(getHostView() instanceof TextView) && !(getHostView() instanceof PreparedLayoutTextView))) {
            return Integer.MIN_VALUE;
        }
        float localX = x - getHostView().getPaddingLeft();
        float localY = y - getHostView().getPaddingTop();
        float localX2 = localX + getHostView().getScrollX();
        float localY2 = localY + getHostView().getScrollY();
        Layout layout = getLayoutFromHost();
        if (layout == null) {
            return Integer.MIN_VALUE;
        }
        int line = layout.getLineForVertical((int) localY2);
        int charOffset = layout.getOffsetForHorizontal(line, localX2);
        ClickableSpan clickableSpan = (ClickableSpan) getFirstSpan(charOffset, charOffset, ClickableSpan.class);
        if (clickableSpan == null || (spanned = getSpannedFromHost()) == null) {
            return Integer.MIN_VALUE;
        }
        int start = spanned.getSpanStart(clickableSpan);
        int end = spanned.getSpanEnd(clickableSpan);
        AccessibilityLinks.AccessibleLink link = accessibilityLinks.getLinkBySpanPos(start, end);
        if (link != null) {
            return link.getId();
        }
        return Integer.MIN_VALUE;
    }

    private final Layout getLayoutFromHost() {
        if (getHostView() instanceof PreparedLayoutTextView) {
            View hostView = getHostView();
            Intrinsics.checkNotNull(hostView, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) hostView).getPreparedLayout();
            if (preparedLayout != null) {
                return preparedLayout.getLayout();
            }
            return null;
        }
        if (getHostView() instanceof ReactTextView) {
            View hostView2 = getHostView();
            Intrinsics.checkNotNull(hostView2, "null cannot be cast to non-null type com.facebook.react.views.text.ReactTextView");
            if (((ReactTextView) hostView2).getPreparedLayout() != null) {
                View hostView3 = getHostView();
                Intrinsics.checkNotNull(hostView3, "null cannot be cast to non-null type com.facebook.react.views.text.ReactTextView");
                PreparedLayout preparedLayout2 = ((ReactTextView) hostView3).getPreparedLayout();
                if (preparedLayout2 != null) {
                    return preparedLayout2.getLayout();
                }
                return null;
            }
        }
        if (!(getHostView() instanceof TextView)) {
            return null;
        }
        View hostView4 = getHostView();
        Intrinsics.checkNotNull(hostView4, "null cannot be cast to non-null type android.widget.TextView");
        return ((TextView) hostView4).getLayout();
    }

    protected final <T> T getFirstSpan(int start, int end, Class<T> classType) {
        Spanned spannedFromHost = getSpannedFromHost();
        if (spannedFromHost == null) {
            return null;
        }
        Object[] spans = spannedFromHost.getSpans(start, end, classType);
        Intrinsics.checkNotNull(spans);
        if (spans.length == 0) {
            return null;
        }
        return (T) spans[0];
    }

    private final Spanned getSpannedFromHost() {
        Layout layout;
        Layout layout2;
        View host = getHostView();
        if (host instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) host).getPreparedLayout();
            CharSequence text = (preparedLayout == null || (layout2 = preparedLayout.getLayout()) == null) ? null : layout2.getText();
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
            return null;
        }
        if ((host instanceof ReactTextView) && ((ReactTextView) host).getPreparedLayout() != null) {
            PreparedLayout preparedLayout2 = ((ReactTextView) host).getPreparedLayout();
            CharSequence text2 = (preparedLayout2 == null || (layout = preparedLayout2.getLayout()) == null) ? null : layout.getText();
            if (text2 instanceof Spanned) {
                return (Spanned) text2;
            }
            return null;
        }
        if (!(host instanceof TextView)) {
            return null;
        }
        CharSequence text3 = ((TextView) host).getText();
        if (text3 instanceof Spanned) {
            return (Spanned) text3;
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        if (host instanceof PreparedLayoutTextView) {
            info.setText(((PreparedLayoutTextView) host).getText());
        }
    }

    @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.customview.widget.ExploreByTouchHelper
    protected void onPopulateNodeForVirtualView(int virtualViewId, AccessibilityNodeInfoCompat node) {
        Intrinsics.checkNotNullParameter(node, "node");
        AccessibilityLinks accessibilityLinks = this.accessibilityLinks;
        if (accessibilityLinks == null) {
            node.setContentDescription("");
            node.setBoundsInParent(new Rect(0, 0, 1, 1));
            return;
        }
        AccessibilityLinks.AccessibleLink accessibleTextSpan = accessibilityLinks.getLinkById(virtualViewId);
        if (accessibleTextSpan == null) {
            node.setContentDescription("");
            node.setBoundsInParent(new Rect(0, 0, 1, 1));
            return;
        }
        Rect bounds = getBoundsInParent(accessibleTextSpan);
        if (bounds == null) {
            node.setContentDescription("");
            node.setBoundsInParent(new Rect(0, 0, 1, 1));
            return;
        }
        node.setContentDescription(accessibleTextSpan.getDescription());
        node.addAction(16);
        node.setBoundsInParent(bounds);
        node.setClickable(true);
        node.setRoleDescription(getHostView().getResources().getString(R.string.link_description));
        node.setClassName(ReactAccessibilityDelegate.AccessibilityRole.INSTANCE.getValue(ReactAccessibilityDelegate.AccessibilityRole.BUTTON));
    }

    private final Rect getBoundsInParent(AccessibilityLinks.AccessibleLink accessibleLink) {
        if (!(getHostView() instanceof TextView) && !(getHostView() instanceof PreparedLayoutTextView)) {
            return new Rect(0, 0, getHostView().getWidth(), getHostView().getHeight());
        }
        Layout textViewLayout = getLayoutFromHost();
        if (textViewLayout == null) {
            return new Rect(0, 0, getHostView().getWidth(), getHostView().getHeight());
        }
        int startOffset = accessibleLink.getStart();
        int endOffset = accessibleLink.getEnd();
        int startOffsetLineNumber = textViewLayout.getLineForOffset(startOffset);
        int startLineEndOffset = textViewLayout.getLineEnd(startOffsetLineNumber);
        int endOffsetLineNumber = textViewLayout.getLineForOffset(endOffset);
        int endLineEndOffset = textViewLayout.getLineEnd(endOffsetLineNumber);
        if (startOffset <= startLineEndOffset && endOffset <= endLineEndOffset) {
            Rect rootRect = new Rect();
            double startXCoordinates = textViewLayout.getPrimaryHorizontal(startOffset);
            boolean isMultiline = startOffsetLineNumber != endOffsetLineNumber;
            textViewLayout.getLineBounds(startOffsetLineNumber, rootRect);
            int verticalOffset = getHostView().getScrollY() + getHostView().getPaddingTop();
            rootRect.top += verticalOffset;
            rootRect.bottom += verticalOffset;
            boolean isMultiline2 = isMultiline;
            rootRect.left = (int) (((double) rootRect.left) + ((((double) getHostView().getPaddingLeft()) + startXCoordinates) - ((double) getHostView().getScrollX())));
            if (isMultiline2) {
                return new Rect(rootRect.left, rootRect.top, rootRect.right, rootRect.bottom);
            }
            double endXCoordinates = textViewLayout.getPrimaryHorizontal(endOffset);
            return new Rect(rootRect.left, rootRect.top, (int) endXCoordinates, rootRect.bottom);
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.accessibilityLinks != null) {
            return superGetAccessibilityNodeProvider(host);
        }
        return null;
    }

    /* JADX INFO: compiled from: ReactTextViewAccessibilityDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate$AccessibilityLinks;", "", "text", "Landroid/text/Spanned;", "<init>", "(Landroid/text/Spanned;)V", "links", "", "Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate$AccessibilityLinks$AccessibleLink;", "getLinkById", "id", "", "getLinkBySpanPos", ViewProps.START, ViewProps.END, "size", "AccessibleLink", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccessibilityLinks {
        private final List<AccessibleLink> links;

        public AccessibilityLinks(final Spanned text) {
            Intrinsics.checkNotNullParameter(text, "text");
            List accessibleLinks = new ArrayList();
            ClickableSpan[] spans = (ClickableSpan[]) text.getSpans(0, text.length(), ClickableSpan.class);
            Intrinsics.checkNotNull(spans);
            if (!ReactTextViewAccessibilityDelegateKt.isWholeTextSingleLink(text, spans)) {
                if (spans.length > 1) {
                    ArraysKt.sortWith(spans, new Comparator() { // from class: com.facebook.react.views.text.ReactTextViewAccessibilityDelegate$AccessibilityLinks$special$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ClickableSpan it = (ClickableSpan) t;
                            ClickableSpan it2 = (ClickableSpan) t2;
                            return ComparisonsKt.compareValues(Integer.valueOf(text.getSpanStart(it)), Integer.valueOf(text.getSpanStart(it2)));
                        }
                    });
                }
                int length = spans.length;
                for (int i = 0; i < length; i++) {
                    ClickableSpan span = spans[i];
                    int start = text.getSpanStart(span);
                    int end = text.getSpanEnd(span);
                    if (start != end && start >= 0 && end >= 0 && start <= text.length() && end <= text.length()) {
                        AccessibleLink link = new AccessibleLink();
                        link.setDescription(text.subSequence(start, end).toString());
                        link.setStart(start);
                        link.setEnd(end);
                        link.setId(i);
                        accessibleLinks.add(link);
                    }
                }
            }
            this.links = accessibleLinks;
        }

        public final AccessibleLink getLinkById(int id) {
            for (AccessibleLink link : this.links) {
                if (link.getId() == id) {
                    return link;
                }
            }
            return null;
        }

        public final AccessibleLink getLinkBySpanPos(int start, int end) {
            for (AccessibleLink link : this.links) {
                if (link.getStart() == start && link.getEnd() == end) {
                    return link;
                }
            }
            return null;
        }

        public final int size() {
            return this.links.size();
        }

        /* JADX INFO: compiled from: ReactTextViewAccessibilityDelegate.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewAccessibilityDelegate$AccessibilityLinks$AccessibleLink;", "", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", ViewProps.START, "", "getStart", "()I", "setStart", "(I)V", ViewProps.END, "getEnd", "setEnd", "id", "getId", "setId", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AccessibleLink {
            private String description;
            private int end;
            private int id;
            private int start;

            public final String getDescription() {
                return this.description;
            }

            public final void setDescription(String str) {
                this.description = str;
            }

            public final int getStart() {
                return this.start;
            }

            public final void setStart(int i) {
                this.start = i;
            }

            public final int getEnd() {
                return this.end;
            }

            public final void setEnd(int i) {
                this.end = i;
            }

            public final int getId() {
                return this.id;
            }

            public final void setId(int i) {
                this.id = i;
            }
        }
    }
}
