package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.R;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.util.ReactFindViewUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 42\u00020\u0001:\u00041234B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0014J\u0016\u0010&\u001a\u00020\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070(H\u0014J\u0018\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0019H\u0014J\"\u0010,\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010 H\u0014J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\u0012\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0017\u001a\u00020\u0003H\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u000fR.\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate;", "Landroidx/customview/widget/ExploreByTouchHelper;", "hostView", "Landroid/view/View;", "originalFocus", "", "originalImportantForAccessibility", "", "<init>", "(Landroid/view/View;ZI)V", "getHostView", "()Landroid/view/View;", "accessibilityEventHandler", "Landroid/os/Handler;", "getAccessibilityEventHandler$annotations", "()V", "accessibilityActionsMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", ViewProps.ACCESSIBILITY_LABELLED_BY, "onInitializeAccessibilityNodeInfo", "", "host", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "onInitializeAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "performAccessibilityAction", "action", "args", "Landroid/os/Bundle;", "scheduleAccessibilityEventSender", "getVirtualViewAt", "x", "", "y", "getVisibleVirtualViews", "virtualViewIds", "", "onPopulateNodeForVirtualView", "virtualViewId", "node", "onPerformActionForVirtualView", "arguments", "getAccessibilityNodeProvider", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "superGetAccessibilityNodeProvider", "Role", "AccessibilityActionEvent", "AccessibilityRole", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactAccessibilityDelegate extends ExploreByTouchHelper {
    private static final int SEND_EVENT = 1;
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_DISABLED = "disabled";
    private static final String STATE_SELECTED = "selected";
    private static final String TAG = "ReactAccessibilityDelegate";
    private static final int TIMEOUT_SEND_ACCESSIBILITY_EVENT = 200;
    public static final String TOP_ACCESSIBILITY_ACTION_EVENT = "topAccessibilityAction";
    private static final String delimiter = ", ";
    private static final int delimiterLength = 2;
    private final HashMap<Integer, String> accessibilityActionsMap;
    private final Handler accessibilityEventHandler;
    private View accessibilityLabelledBy;
    private final View hostView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, Integer> actionIdMap = MapsKt.mapOf(TuplesKt.to("activate", Integer.valueOf(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK.getId())), TuplesKt.to("longpress", Integer.valueOf(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_LONG_CLICK.getId())), TuplesKt.to("increment", Integer.valueOf(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD.getId())), TuplesKt.to("decrement", Integer.valueOf(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD.getId())), TuplesKt.to("expand", Integer.valueOf(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND.getId())), TuplesKt.to(StackTraceHelper.COLLAPSE_KEY, Integer.valueOf(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE.getId())));
    private static int customActionCounter = 1056964608;
    private static final Map<String, Integer> customActionIdMap = new HashMap();

    private static /* synthetic */ void getAccessibilityEventHandler$annotations() {
    }

    protected final View getHostView() {
        return this.hostView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactAccessibilityDelegate(View hostView, boolean originalFocus, int originalImportantForAccessibility) {
        super(hostView);
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.hostView = hostView;
        this.accessibilityEventHandler = new Handler() { // from class: com.facebook.react.uimanager.ReactAccessibilityDelegate$accessibilityEventHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                View host = (View) msg.obj;
                if (host != null) {
                    host.sendAccessibilityEvent(4);
                }
            }
        };
        this.accessibilityActionsMap = new HashMap<>();
        this.hostView.setFocusable(originalFocus);
        this.hostView.setImportantForAccessibility(originalImportantForAccessibility);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        AccessibilityRole accessibilityRole;
        String accessibilityHint;
        Integer numValueOf;
        int actionId;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        if (host.getTag(R.id.accessibility_state_expanded) != null) {
            Object tag = host.getTag(R.id.accessibility_state_expanded);
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
            boolean accessibilityStateExpanded = ((Boolean) tag).booleanValue();
            info.addAction(accessibilityStateExpanded ? 524288 : 262144);
        }
        AccessibilityRole accessibilityRole2 = AccessibilityRole.INSTANCE.fromViewTag(host);
        String accessibilityHint2 = (String) host.getTag(R.id.accessibility_hint);
        if (accessibilityRole2 != null) {
            Companion companion = INSTANCE;
            Context context = host.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.setRole(info, accessibilityRole2, context);
        }
        if (accessibilityHint2 != null) {
            info.setTooltipText(accessibilityHint2);
        }
        Object accessibilityLabelledBy = host.getTag(R.id.labelled_by);
        if (accessibilityLabelledBy != null) {
            View rootView = host.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            this.accessibilityLabelledBy = ReactFindViewUtil.findView(rootView, (String) accessibilityLabelledBy);
            if (this.accessibilityLabelledBy != null) {
                info.setLabeledBy(this.accessibilityLabelledBy);
            }
        }
        ReadableMap accessibilityState = (ReadableMap) host.getTag(R.id.accessibility_state);
        if (accessibilityState != null) {
            INSTANCE.setState(info, accessibilityState);
        }
        ReadableArray accessibilityActions = (ReadableArray) host.getTag(R.id.accessibility_actions);
        ReadableMap accessibilityCollectionItem = (ReadableMap) host.getTag(R.id.accessibility_collection_item);
        if (accessibilityCollectionItem != null) {
            int rowIndex = accessibilityCollectionItem.getInt("rowIndex");
            int columnIndex = accessibilityCollectionItem.getInt("columnIndex");
            int rowSpan = accessibilityCollectionItem.getInt("rowSpan");
            int columnSpan = accessibilityCollectionItem.getInt("columnSpan");
            boolean heading = accessibilityCollectionItem.getBoolean("heading");
            AccessibilityNodeInfoCompat.CollectionItemInfoCompat collectionItemCompat = AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(rowIndex, rowSpan, columnIndex, columnSpan, heading);
            info.setCollectionItemInfo(collectionItemCompat);
        }
        if (accessibilityActions == null) {
            accessibilityRole = accessibilityRole2;
        } else {
            int i = 0;
            int size = accessibilityActions.size();
            while (i < size) {
                ReadableMap action = accessibilityActions.getMap(i);
                if (!(action != null && action.hasKey("name"))) {
                    throw new IllegalArgumentException("Unknown accessibility action.".toString());
                }
                String actionName = action.getString("name");
                String actionLabel = action.hasKey("label") ? (String) Assertions.assertNotNull(action.getString("label")) : "";
                Integer num = actionIdMap.get(actionName);
                if (num != null) {
                    actionId = num.intValue();
                    accessibilityRole2 = accessibilityRole2;
                } else {
                    Map<String, Integer> map = customActionIdMap;
                    Integer num2 = map.get(actionName);
                    if (num2 == null) {
                        int i2 = customActionCounter;
                        customActionCounter = i2 + 1;
                        numValueOf = Integer.valueOf(i2);
                        map.put(actionName, numValueOf);
                    } else {
                        numValueOf = num2;
                    }
                    actionId = numValueOf.intValue();
                }
                this.accessibilityActionsMap.put(Integer.valueOf(actionId), actionName);
                AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityAction = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(actionId, actionLabel);
                info.addAction(accessibilityAction);
                i++;
                accessibilityRole2 = accessibilityRole2;
            }
            accessibilityRole = accessibilityRole2;
        }
        ReadableMap accessibilityValue = (ReadableMap) host.getTag(R.id.accessibility_value);
        if (accessibilityValue != null && accessibilityValue.hasKey("min") && accessibilityValue.hasKey("now") && accessibilityValue.hasKey("max")) {
            Dynamic minDynamic = accessibilityValue.getDynamic("min");
            Dynamic nowDynamic = accessibilityValue.getDynamic("now");
            Dynamic maxDynamic = accessibilityValue.getDynamic("max");
            if (minDynamic.getType() == ReadableType.Number && nowDynamic.getType() == ReadableType.Number && maxDynamic.getType() == ReadableType.Number) {
                int min = minDynamic.asInt();
                int now = nowDynamic.asInt();
                int max = maxDynamic.asInt();
                if (max <= min || now < min || max < now) {
                    accessibilityHint = null;
                } else {
                    accessibilityHint = null;
                    info.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(0, min, max, now));
                }
            } else {
                accessibilityHint = null;
            }
        } else {
            accessibilityHint = null;
        }
        String testId = (String) host.getTag(R.id.react_test_id);
        if (testId != null) {
            info.setViewIdResourceName(testId);
        }
        CharSequence contentDescription = info.getContentDescription();
        ?? r3 = (contentDescription == null || contentDescription.length() == 0) ? 1 : accessibilityHint;
        CharSequence text = info.getText();
        ?? r10 = (r3 == 0 || ((text == null || text.length() == 0) ? 1 : accessibilityHint) == 0) ? accessibilityHint : 1;
        ?? r16 = (accessibilityActions == null && accessibilityState == null && accessibilityLabelledBy == null && accessibilityRole == null) ? accessibilityHint : 1;
        if (r10 != 0 && r16 != 0) {
            info.setContentDescription(INSTANCE.getTalkbackDescription(host, info));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.onInitializeAccessibilityEvent(host, event);
        ReadableMap accessibilityValue = (ReadableMap) host.getTag(R.id.accessibility_value);
        if (accessibilityValue != null && accessibilityValue.hasKey("min") && accessibilityValue.hasKey("now") && accessibilityValue.hasKey("max")) {
            Dynamic minDynamic = accessibilityValue.getDynamic("min");
            Dynamic nowDynamic = accessibilityValue.getDynamic("now");
            Dynamic maxDynamic = accessibilityValue.getDynamic("max");
            if (minDynamic.getType() == ReadableType.Number && nowDynamic.getType() == ReadableType.Number && maxDynamic.getType() == ReadableType.Number) {
                int min = minDynamic.asInt();
                int now = nowDynamic.asInt();
                int max = maxDynamic.asInt();
                if (max > min && now >= min && max >= now) {
                    event.setItemCount(max - min);
                    event.setCurrentItemIndex(now);
                }
            }
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public boolean performAccessibilityAction(View host, int action, Bundle args) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (action == 524288) {
            host.setTag(R.id.accessibility_state_expanded, false);
        }
        if (action == 262144) {
            host.setTag(R.id.accessibility_state_expanded, true);
        }
        if (this.accessibilityActionsMap.containsKey(Integer.valueOf(action))) {
            WritableMap eventData = Arguments.createMap();
            eventData.putString("actionName", this.accessibilityActionsMap.get(Integer.valueOf(action)));
            Context context = host.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.hasActiveReactInstance()) {
                int reactTag = host.getId();
                int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
                UIManager uiManager = UIManagerHelper.getUIManager(reactContext, 2);
                if (uiManager != null) {
                    uiManager.getEventDispatcher().dispatchEvent(new AccessibilityActionEvent(eventData, surfaceId, reactTag));
                }
            } else {
                ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
            }
            AccessibilityRole accessibilityRole = (AccessibilityRole) host.getTag(R.id.accessibility_role);
            ReadableMap accessibilityValue = (ReadableMap) host.getTag(R.id.accessibility_value);
            if (accessibilityRole != AccessibilityRole.ADJUSTABLE || (action != AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD.getId() && action != AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD.getId())) {
                return true;
            }
            if (accessibilityValue != null && !accessibilityValue.hasKey("text")) {
                scheduleAccessibilityEventSender(host);
            }
            return super.performAccessibilityAction(host, action, args);
        }
        return super.performAccessibilityAction(host, action, args);
    }

    private final void scheduleAccessibilityEventSender(View host) {
        if (this.accessibilityEventHandler.hasMessages(1, host)) {
            this.accessibilityEventHandler.removeMessages(1, host);
        }
        Message msg = this.accessibilityEventHandler.obtainMessage(1, host);
        Intrinsics.checkNotNullExpressionValue(msg, "obtainMessage(...)");
        this.accessibilityEventHandler.sendMessageDelayed(msg, 200L);
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected int getVirtualViewAt(float x, float y) {
        return Integer.MIN_VALUE;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected void getVisibleVirtualViews(List<Integer> virtualViewIds) {
        Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected void onPopulateNodeForVirtualView(int virtualViewId, AccessibilityNodeInfoCompat node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.setContentDescription("");
        node.setBoundsInParent(new Rect(0, 0, 1, 1));
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected boolean onPerformActionForVirtualView(int virtualViewId, int action, Bundle arguments) {
        return false;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return null;
    }

    protected final AccessibilityNodeProviderCompat superGetAccessibilityNodeProvider(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return super.getAccessibilityNodeProvider(host);
    }

    /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\bE\b\u0086\u0081\u0002\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bD¨\u0006F"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Role;", "", "<init>", "(Ljava/lang/String;I)V", "ALERT", "ALERTDIALOG", "APPLICATION", "ARTICLE", "BANNER", "BUTTON", "CELL", "CHECKBOX", "COLUMNHEADER", "COMBOBOX", "COMPLEMENTARY", "CONTENTINFO", "DEFINITION", "DIALOG", "DIRECTORY", "DOCUMENT", "FEED", "FIGURE", "FORM", "GRID", "GROUP", "HEADING", "IMG", "LINK", "LIST", "LISTITEM", "LOG", "MAIN", "MARQUEE", "MATH", "MENU", "MENUBAR", "MENUITEM", "METER", "NAVIGATION", "NONE", "NOTE", "OPTION", "PRESENTATION", "PROGRESSBAR", "RADIO", "RADIOGROUP", "REGION", "ROW", "ROWGROUP", "ROWHEADER", "SCROLLBAR", "SEARCHBOX", "SEPARATOR", "SLIDER", "SPINBUTTON", "STATUS", "SUMMARY", "SWITCH", "TAB", "TABLE", "TABLIST", "TABPANEL", "TERM", "TIMER", "TOOLBAR", "TOOLTIP", "TREE", "TREEGRID", "TREEITEM", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Role {
        ALERT,
        ALERTDIALOG,
        APPLICATION,
        ARTICLE,
        BANNER,
        BUTTON,
        CELL,
        CHECKBOX,
        COLUMNHEADER,
        COMBOBOX,
        COMPLEMENTARY,
        CONTENTINFO,
        DEFINITION,
        DIALOG,
        DIRECTORY,
        DOCUMENT,
        FEED,
        FIGURE,
        FORM,
        GRID,
        GROUP,
        HEADING,
        IMG,
        LINK,
        LIST,
        LISTITEM,
        LOG,
        MAIN,
        MARQUEE,
        MATH,
        MENU,
        MENUBAR,
        MENUITEM,
        METER,
        NAVIGATION,
        NONE,
        NOTE,
        OPTION,
        PRESENTATION,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        REGION,
        ROW,
        ROWGROUP,
        ROWHEADER,
        SCROLLBAR,
        SEARCHBOX,
        SEPARATOR,
        SLIDER,
        SPINBUTTON,
        STATUS,
        SUMMARY,
        SWITCH,
        TAB,
        TABLE,
        TABLIST,
        TABPANEL,
        TERM,
        TIMER,
        TOOLBAR,
        TOOLTIP,
        TREE,
        TREEGRID,
        TREEITEM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Role$Companion;", "", "<init>", "()V", "fromValue", "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Role;", "value", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Role fromValue(String value) {
                for (Role role : Role.getEntries()) {
                    if (StringsKt.equals(role.name(), value, true)) {
                        return role;
                    }
                }
                return null;
            }
        }

        @JvmStatic
        public static final Role fromValue(String value) {
            return INSTANCE.fromValue(value);
        }
    }

    /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityActionEvent;", "Lcom/facebook/react/uimanager/events/Event;", "accessibilityEventData", "Lcom/facebook/react/bridge/WritableMap;", "surfaceId", "", "viewId", "<init>", "(Lcom/facebook/react/bridge/WritableMap;II)V", "getEventName", "", "getEventData", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class AccessibilityActionEvent extends Event<AccessibilityActionEvent> {
        private final WritableMap accessibilityEventData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityActionEvent(WritableMap accessibilityEventData, int surfaceId, int viewId) {
            super(surfaceId, viewId);
            Intrinsics.checkNotNullParameter(accessibilityEventData, "accessibilityEventData");
            this.accessibilityEventData = accessibilityEventData;
        }

        @Override // com.facebook.react.uimanager.events.Event
        /* JADX INFO: renamed from: getEventName */
        public String getName() {
            return ReactAccessibilityDelegate.TOP_ACCESSIBILITY_ACTION_EVENT;
        }

        @Override // com.facebook.react.uimanager.events.Event
        /* JADX INFO: renamed from: getEventData, reason: from getter */
        public WritableMap getAccessibilityEventData() {
            return this.accessibilityEventData;
        }
    }

    /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b,\b\u0086\u0081\u0002\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+¨\u0006-"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "BUTTON", "DROPDOWNLIST", "TOGGLEBUTTON", "LINK", "SEARCH", "IMAGE", "IMAGEBUTTON", "KEYBOARDKEY", "TEXT", "ADJUSTABLE", "SUMMARY", "HEADER", "ALERT", "CHECKBOX", "COMBOBOX", "MENU", "MENUBAR", "MENUITEM", "PROGRESSBAR", "RADIO", "RADIOGROUP", "SCROLLBAR", "SPINBUTTON", "SWITCH", "TAB", "TABBAR", "TABLIST", "TIMER", "LIST", "GRID", "PAGER", "SCROLLVIEW", "HORIZONTALSCROLLVIEW", "VIEWGROUP", "WEBVIEW", "DRAWERLAYOUT", "SLIDINGDRAWER", "ICONMENU", "TOOLBAR", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AccessibilityRole {
        NONE,
        BUTTON,
        DROPDOWNLIST,
        TOGGLEBUTTON,
        LINK,
        SEARCH,
        IMAGE,
        IMAGEBUTTON,
        KEYBOARDKEY,
        TEXT,
        ADJUSTABLE,
        SUMMARY,
        HEADER,
        ALERT,
        CHECKBOX,
        COMBOBOX,
        MENU,
        MENUBAR,
        MENUITEM,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        SCROLLBAR,
        SPINBUTTON,
        SWITCH,
        TAB,
        TABBAR,
        TABLIST,
        TIMER,
        LIST,
        GRID,
        PAGER,
        SCROLLVIEW,
        HORIZONTALSCROLLVIEW,
        VIEWGROUP,
        WEBVIEW,
        DRAWERLAYOUT,
        SLIDINGDRAWER,
        ICONMENU,
        TOOLBAR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public static EnumEntries<AccessibilityRole> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole$Companion;", "", "<init>", "()V", "getValue", "", ViewProps.ROLE, "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole;", "fromValue", "value", "fromRole", "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Role;", "fromViewTag", "view", "Landroid/view/View;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[AccessibilityRole.values().length];
                    try {
                        iArr[AccessibilityRole.BUTTON.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    try {
                        iArr[AccessibilityRole.DROPDOWNLIST.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                    }
                    try {
                        iArr[AccessibilityRole.TOGGLEBUTTON.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                    }
                    try {
                        iArr[AccessibilityRole.SEARCH.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                    }
                    try {
                        iArr[AccessibilityRole.IMAGE.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                    }
                    try {
                        iArr[AccessibilityRole.IMAGEBUTTON.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                    }
                    try {
                        iArr[AccessibilityRole.KEYBOARDKEY.ordinal()] = 7;
                    } catch (NoSuchFieldError e7) {
                    }
                    try {
                        iArr[AccessibilityRole.TEXT.ordinal()] = 8;
                    } catch (NoSuchFieldError e8) {
                    }
                    try {
                        iArr[AccessibilityRole.ADJUSTABLE.ordinal()] = 9;
                    } catch (NoSuchFieldError e9) {
                    }
                    try {
                        iArr[AccessibilityRole.CHECKBOX.ordinal()] = 10;
                    } catch (NoSuchFieldError e10) {
                    }
                    try {
                        iArr[AccessibilityRole.RADIO.ordinal()] = 11;
                    } catch (NoSuchFieldError e11) {
                    }
                    try {
                        iArr[AccessibilityRole.SPINBUTTON.ordinal()] = 12;
                    } catch (NoSuchFieldError e12) {
                    }
                    try {
                        iArr[AccessibilityRole.SWITCH.ordinal()] = 13;
                    } catch (NoSuchFieldError e13) {
                    }
                    try {
                        iArr[AccessibilityRole.LIST.ordinal()] = 14;
                    } catch (NoSuchFieldError e14) {
                    }
                    try {
                        iArr[AccessibilityRole.GRID.ordinal()] = 15;
                    } catch (NoSuchFieldError e15) {
                    }
                    try {
                        iArr[AccessibilityRole.SCROLLVIEW.ordinal()] = 16;
                    } catch (NoSuchFieldError e16) {
                    }
                    try {
                        iArr[AccessibilityRole.HORIZONTALSCROLLVIEW.ordinal()] = 17;
                    } catch (NoSuchFieldError e17) {
                    }
                    try {
                        iArr[AccessibilityRole.PAGER.ordinal()] = 18;
                    } catch (NoSuchFieldError e18) {
                    }
                    try {
                        iArr[AccessibilityRole.DRAWERLAYOUT.ordinal()] = 19;
                    } catch (NoSuchFieldError e19) {
                    }
                    try {
                        iArr[AccessibilityRole.SLIDINGDRAWER.ordinal()] = 20;
                    } catch (NoSuchFieldError e20) {
                    }
                    try {
                        iArr[AccessibilityRole.ICONMENU.ordinal()] = 21;
                    } catch (NoSuchFieldError e21) {
                    }
                    try {
                        iArr[AccessibilityRole.VIEWGROUP.ordinal()] = 22;
                    } catch (NoSuchFieldError e22) {
                    }
                    try {
                        iArr[AccessibilityRole.WEBVIEW.ordinal()] = 23;
                    } catch (NoSuchFieldError e23) {
                    }
                    try {
                        iArr[AccessibilityRole.NONE.ordinal()] = 24;
                    } catch (NoSuchFieldError e24) {
                    }
                    try {
                        iArr[AccessibilityRole.LINK.ordinal()] = 25;
                    } catch (NoSuchFieldError e25) {
                    }
                    try {
                        iArr[AccessibilityRole.SUMMARY.ordinal()] = 26;
                    } catch (NoSuchFieldError e26) {
                    }
                    try {
                        iArr[AccessibilityRole.HEADER.ordinal()] = 27;
                    } catch (NoSuchFieldError e27) {
                    }
                    try {
                        iArr[AccessibilityRole.ALERT.ordinal()] = 28;
                    } catch (NoSuchFieldError e28) {
                    }
                    try {
                        iArr[AccessibilityRole.COMBOBOX.ordinal()] = 29;
                    } catch (NoSuchFieldError e29) {
                    }
                    try {
                        iArr[AccessibilityRole.MENU.ordinal()] = 30;
                    } catch (NoSuchFieldError e30) {
                    }
                    try {
                        iArr[AccessibilityRole.MENUBAR.ordinal()] = 31;
                    } catch (NoSuchFieldError e31) {
                    }
                    try {
                        iArr[AccessibilityRole.MENUITEM.ordinal()] = 32;
                    } catch (NoSuchFieldError e32) {
                    }
                    try {
                        iArr[AccessibilityRole.PROGRESSBAR.ordinal()] = 33;
                    } catch (NoSuchFieldError e33) {
                    }
                    try {
                        iArr[AccessibilityRole.RADIOGROUP.ordinal()] = 34;
                    } catch (NoSuchFieldError e34) {
                    }
                    try {
                        iArr[AccessibilityRole.SCROLLBAR.ordinal()] = 35;
                    } catch (NoSuchFieldError e35) {
                    }
                    try {
                        iArr[AccessibilityRole.TAB.ordinal()] = 36;
                    } catch (NoSuchFieldError e36) {
                    }
                    try {
                        iArr[AccessibilityRole.TABBAR.ordinal()] = 37;
                    } catch (NoSuchFieldError e37) {
                    }
                    try {
                        iArr[AccessibilityRole.TABLIST.ordinal()] = 38;
                    } catch (NoSuchFieldError e38) {
                    }
                    try {
                        iArr[AccessibilityRole.TIMER.ordinal()] = 39;
                    } catch (NoSuchFieldError e39) {
                    }
                    try {
                        iArr[AccessibilityRole.TOOLBAR.ordinal()] = 40;
                    } catch (NoSuchFieldError e40) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[Role.values().length];
                    try {
                        iArr2[Role.ALERT.ordinal()] = 1;
                    } catch (NoSuchFieldError e41) {
                    }
                    try {
                        iArr2[Role.BUTTON.ordinal()] = 2;
                    } catch (NoSuchFieldError e42) {
                    }
                    try {
                        iArr2[Role.CHECKBOX.ordinal()] = 3;
                    } catch (NoSuchFieldError e43) {
                    }
                    try {
                        iArr2[Role.COMBOBOX.ordinal()] = 4;
                    } catch (NoSuchFieldError e44) {
                    }
                    try {
                        iArr2[Role.GRID.ordinal()] = 5;
                    } catch (NoSuchFieldError e45) {
                    }
                    try {
                        iArr2[Role.HEADING.ordinal()] = 6;
                    } catch (NoSuchFieldError e46) {
                    }
                    try {
                        iArr2[Role.IMG.ordinal()] = 7;
                    } catch (NoSuchFieldError e47) {
                    }
                    try {
                        iArr2[Role.LINK.ordinal()] = 8;
                    } catch (NoSuchFieldError e48) {
                    }
                    try {
                        iArr2[Role.LIST.ordinal()] = 9;
                    } catch (NoSuchFieldError e49) {
                    }
                    try {
                        iArr2[Role.MENU.ordinal()] = 10;
                    } catch (NoSuchFieldError e50) {
                    }
                    try {
                        iArr2[Role.MENUBAR.ordinal()] = 11;
                    } catch (NoSuchFieldError e51) {
                    }
                    try {
                        iArr2[Role.MENUITEM.ordinal()] = 12;
                    } catch (NoSuchFieldError e52) {
                    }
                    try {
                        iArr2[Role.NONE.ordinal()] = 13;
                    } catch (NoSuchFieldError e53) {
                    }
                    try {
                        iArr2[Role.PROGRESSBAR.ordinal()] = 14;
                    } catch (NoSuchFieldError e54) {
                    }
                    try {
                        iArr2[Role.RADIO.ordinal()] = 15;
                    } catch (NoSuchFieldError e55) {
                    }
                    try {
                        iArr2[Role.RADIOGROUP.ordinal()] = 16;
                    } catch (NoSuchFieldError e56) {
                    }
                    try {
                        iArr2[Role.SCROLLBAR.ordinal()] = 17;
                    } catch (NoSuchFieldError e57) {
                    }
                    try {
                        iArr2[Role.SEARCHBOX.ordinal()] = 18;
                    } catch (NoSuchFieldError e58) {
                    }
                    try {
                        iArr2[Role.SLIDER.ordinal()] = 19;
                    } catch (NoSuchFieldError e59) {
                    }
                    try {
                        iArr2[Role.SPINBUTTON.ordinal()] = 20;
                    } catch (NoSuchFieldError e60) {
                    }
                    try {
                        iArr2[Role.SUMMARY.ordinal()] = 21;
                    } catch (NoSuchFieldError e61) {
                    }
                    try {
                        iArr2[Role.SWITCH.ordinal()] = 22;
                    } catch (NoSuchFieldError e62) {
                    }
                    try {
                        iArr2[Role.TAB.ordinal()] = 23;
                    } catch (NoSuchFieldError e63) {
                    }
                    try {
                        iArr2[Role.TABLIST.ordinal()] = 24;
                    } catch (NoSuchFieldError e64) {
                    }
                    try {
                        iArr2[Role.TIMER.ordinal()] = 25;
                    } catch (NoSuchFieldError e65) {
                    }
                    try {
                        iArr2[Role.TOOLBAR.ordinal()] = 26;
                    } catch (NoSuchFieldError e66) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final String getValue(AccessibilityRole role) {
                Intrinsics.checkNotNullParameter(role, "role");
                switch (WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
                    case 1:
                        return "android.widget.Button";
                    case 2:
                        return "android.widget.Spinner";
                    case 3:
                        return "android.widget.ToggleButton";
                    case 4:
                        return "android.widget.EditText";
                    case 5:
                        return "android.widget.ImageView";
                    case 6:
                        return "android.widget.ImageButton";
                    case 7:
                        return "android.inputmethodservice.Keyboard$Key";
                    case 8:
                        return "android.widget.TextView";
                    case 9:
                        return "android.widget.SeekBar";
                    case 10:
                        return "android.widget.CheckBox";
                    case 11:
                        return "android.widget.RadioButton";
                    case 12:
                        return "android.widget.SpinButton";
                    case 13:
                        return "android.widget.Switch";
                    case 14:
                        return "android.widget.AbsListView";
                    case 15:
                        return "android.widget.GridView";
                    case 16:
                        return "android.widget.ScrollView";
                    case 17:
                        return "android.widget.HorizontalScrollView";
                    case 18:
                        return "androidx.viewpager.widget.ViewPager";
                    case 19:
                        return "androidx.drawerlayout.widget.DrawerLayout";
                    case 20:
                        return "android.widget.SlidingDrawer";
                    case 21:
                        return "com.android.internal.view.menu.IconMenuView";
                    case 22:
                        return "android.view.ViewGroup";
                    case 23:
                        return "android.webkit.WebView";
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        return "android.view.View";
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            @JvmStatic
            public final AccessibilityRole fromValue(String value) {
                if (value == null) {
                    return AccessibilityRole.NONE;
                }
                for (AccessibilityRole role : AccessibilityRole.getEntries()) {
                    if (StringsKt.equals(role.name(), value, true)) {
                        return role;
                    }
                }
                throw new IllegalArgumentException("Invalid accessibility role value: " + value);
            }

            @JvmStatic
            public final AccessibilityRole fromRole(Role role) {
                Intrinsics.checkNotNullParameter(role, "role");
                switch (WhenMappings.$EnumSwitchMapping$1[role.ordinal()]) {
                    case 1:
                        return AccessibilityRole.ALERT;
                    case 2:
                        return AccessibilityRole.BUTTON;
                    case 3:
                        return AccessibilityRole.CHECKBOX;
                    case 4:
                        return AccessibilityRole.COMBOBOX;
                    case 5:
                        return AccessibilityRole.GRID;
                    case 6:
                        return AccessibilityRole.HEADER;
                    case 7:
                        return AccessibilityRole.IMAGE;
                    case 8:
                        return AccessibilityRole.LINK;
                    case 9:
                        return AccessibilityRole.LIST;
                    case 10:
                        return AccessibilityRole.MENU;
                    case 11:
                        return AccessibilityRole.MENUBAR;
                    case 12:
                        return AccessibilityRole.MENUITEM;
                    case 13:
                        return AccessibilityRole.NONE;
                    case 14:
                        return AccessibilityRole.PROGRESSBAR;
                    case 15:
                        return AccessibilityRole.RADIO;
                    case 16:
                        return AccessibilityRole.RADIOGROUP;
                    case 17:
                        return AccessibilityRole.SCROLLBAR;
                    case 18:
                        return AccessibilityRole.SEARCH;
                    case 19:
                        return AccessibilityRole.ADJUSTABLE;
                    case 20:
                        return AccessibilityRole.SPINBUTTON;
                    case 21:
                        return AccessibilityRole.SUMMARY;
                    case 22:
                        return AccessibilityRole.SWITCH;
                    case 23:
                        return AccessibilityRole.TAB;
                    case 24:
                        return AccessibilityRole.TABLIST;
                    case 25:
                        return AccessibilityRole.TIMER;
                    case 26:
                        return AccessibilityRole.TOOLBAR;
                    default:
                        return null;
                }
            }

            @JvmStatic
            public final AccessibilityRole fromViewTag(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Role role = (Role) view.getTag(R.id.role);
                if (role != null) {
                    return fromRole(role);
                }
                return (AccessibilityRole) view.getTag(R.id.accessibility_role);
            }
        }

        @JvmStatic
        public static final String getValue(AccessibilityRole role) {
            return INSTANCE.getValue(role);
        }

        @JvmStatic
        public static final AccessibilityRole fromValue(String value) {
            return INSTANCE.fromValue(value);
        }

        @JvmStatic
        public static final AccessibilityRole fromRole(Role role) {
            return INSTANCE.fromRole(role);
        }

        @JvmStatic
        public static final AccessibilityRole fromViewTag(View view) {
            return INSTANCE.fromViewTag(view);
        }
    }

    /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\bH\u0007J \u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\bH\u0007J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\"\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&H\u0007J\u001c\u0010'\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010)\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001eH\u0007J\u0012\u0010*\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010+\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010,\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001eH\u0007J\u001c\u0010-\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010.\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u001eH\u0007J\u0014\u0010/\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u001c\u00100\u001a\u0004\u0018\u0001012\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J\u0014\u00102\u001a\u00020\u00052\n\u00103\u001a\u000604j\u0002`5H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Companion;", "", "<init>", "()V", "TOP_ACCESSIBILITY_ACTION_EVENT", "", "actionIdMap", "", "", "TAG", "customActionCounter", "customActionIdMap", "", "TIMEOUT_SEND_ACCESSIBILITY_EVENT", "SEND_EVENT", "delimiter", "delimiterLength", "STATE_DISABLED", "STATE_SELECTED", "STATE_CHECKED", "setDelegate", "", "view", "Landroid/view/View;", "originalFocus", "", "originalImportantForAccessibility", "resetDelegate", "setState", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", ViewProps.ACCESSIBILITY_STATE, "Lcom/facebook/react/bridge/ReadableMap;", "setRole", "nodeInfo", ViewProps.ROLE, "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole;", "context", "Landroid/content/Context;", "hasNonActionableSpeakingDescendants", "node", "hasValidRangeInfo", "hasStateDescription", "isSpeakingNode", "hasText", "isAccessibilityFocusable", "isActionableForAccessibility", "createNodeInfoFromView", "getTalkbackDescription", "", "removeFinalDelimiter", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ReactAccessibilityDelegate.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccessibilityRole.values().length];
                try {
                    iArr[AccessibilityRole.LINK.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[AccessibilityRole.IMAGE.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[AccessibilityRole.IMAGEBUTTON.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[AccessibilityRole.BUTTON.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[AccessibilityRole.TOGGLEBUTTON.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[AccessibilityRole.SUMMARY.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr[AccessibilityRole.HEADER.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                }
                try {
                    iArr[AccessibilityRole.ALERT.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                }
                try {
                    iArr[AccessibilityRole.COMBOBOX.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                }
                try {
                    iArr[AccessibilityRole.MENU.ordinal()] = 10;
                } catch (NoSuchFieldError e10) {
                }
                try {
                    iArr[AccessibilityRole.MENUBAR.ordinal()] = 11;
                } catch (NoSuchFieldError e11) {
                }
                try {
                    iArr[AccessibilityRole.MENUITEM.ordinal()] = 12;
                } catch (NoSuchFieldError e12) {
                }
                try {
                    iArr[AccessibilityRole.PROGRESSBAR.ordinal()] = 13;
                } catch (NoSuchFieldError e13) {
                }
                try {
                    iArr[AccessibilityRole.RADIOGROUP.ordinal()] = 14;
                } catch (NoSuchFieldError e14) {
                }
                try {
                    iArr[AccessibilityRole.SCROLLBAR.ordinal()] = 15;
                } catch (NoSuchFieldError e15) {
                }
                try {
                    iArr[AccessibilityRole.SPINBUTTON.ordinal()] = 16;
                } catch (NoSuchFieldError e16) {
                }
                try {
                    iArr[AccessibilityRole.TAB.ordinal()] = 17;
                } catch (NoSuchFieldError e17) {
                }
                try {
                    iArr[AccessibilityRole.TABLIST.ordinal()] = 18;
                } catch (NoSuchFieldError e18) {
                }
                try {
                    iArr[AccessibilityRole.TIMER.ordinal()] = 19;
                } catch (NoSuchFieldError e19) {
                }
                try {
                    iArr[AccessibilityRole.TOOLBAR.ordinal()] = 20;
                } catch (NoSuchFieldError e20) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void setDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (!ViewCompat.hasAccessibilityDelegate(view)) {
                if (view.getTag(R.id.accessibility_role) != null || view.getTag(R.id.accessibility_state) != null || view.getTag(R.id.accessibility_actions) != null || view.getTag(R.id.react_test_id) != null || view.getTag(R.id.accessibility_collection_item) != null || view.getTag(R.id.accessibility_links) != null || view.getTag(R.id.role) != null) {
                    ViewCompat.setAccessibilityDelegate(view, new ReactAccessibilityDelegate(view, originalFocus, originalImportantForAccessibility));
                }
            }
        }

        @JvmStatic
        public final void resetDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
            Intrinsics.checkNotNullParameter(view, "view");
            ViewCompat.setAccessibilityDelegate(view, new ReactAccessibilityDelegate(view, originalFocus, originalImportantForAccessibility));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setState(AccessibilityNodeInfoCompat info, ReadableMap accessibilityState) {
            ReadableMapKeySetIterator i = accessibilityState.keySetIterator();
            while (i.hasNextKey()) {
                String state = i.nextKey();
                Dynamic value = accessibilityState.getDynamic(state);
                if (Intrinsics.areEqual(state, ReactAccessibilityDelegate.STATE_SELECTED) && value.getType() == ReadableType.Boolean) {
                    info.setSelected(value.asBoolean());
                } else if (Intrinsics.areEqual(state, ReactAccessibilityDelegate.STATE_DISABLED) && value.getType() == ReadableType.Boolean) {
                    info.setEnabled(!value.asBoolean());
                } else if (Intrinsics.areEqual(state, ReactAccessibilityDelegate.STATE_CHECKED) && value.getType() == ReadableType.Boolean) {
                    boolean boolValue = value.asBoolean();
                    info.setCheckable(true);
                    info.setChecked(boolValue);
                }
            }
        }

        @JvmStatic
        public final void setRole(AccessibilityNodeInfoCompat nodeInfo, AccessibilityRole role, Context context) {
            Intrinsics.checkNotNullParameter(nodeInfo, "nodeInfo");
            Intrinsics.checkNotNullParameter(context, "context");
            AccessibilityRole resolvedRole = role == null ? AccessibilityRole.NONE : role;
            nodeInfo.setClassName(AccessibilityRole.INSTANCE.getValue(resolvedRole));
            switch (WhenMappings.$EnumSwitchMapping$0[resolvedRole.ordinal()]) {
                case 1:
                    nodeInfo.setRoleDescription(context.getString(R.string.link_description));
                    break;
                case 2:
                    nodeInfo.setRoleDescription(context.getString(R.string.image_description));
                    break;
                case 3:
                    nodeInfo.setRoleDescription(context.getString(R.string.imagebutton_description));
                    nodeInfo.setClickable(true);
                    break;
                case 4:
                    nodeInfo.setClickable(true);
                    break;
                case 5:
                    nodeInfo.setClickable(true);
                    nodeInfo.setCheckable(true);
                    break;
                case 6:
                    nodeInfo.setRoleDescription(context.getString(R.string.summary_description));
                    break;
                case 7:
                    nodeInfo.setHeading(true);
                    break;
                case 8:
                    nodeInfo.setRoleDescription(context.getString(R.string.alert_description));
                    break;
                case 9:
                    nodeInfo.setRoleDescription(context.getString(R.string.combobox_description));
                    break;
                case 10:
                    nodeInfo.setRoleDescription(context.getString(R.string.menu_description));
                    break;
                case 11:
                    nodeInfo.setRoleDescription(context.getString(R.string.menubar_description));
                    break;
                case 12:
                    nodeInfo.setRoleDescription(context.getString(R.string.menuitem_description));
                    break;
                case 13:
                    nodeInfo.setRoleDescription(context.getString(R.string.progressbar_description));
                    break;
                case 14:
                    nodeInfo.setRoleDescription(context.getString(R.string.radiogroup_description));
                    break;
                case 15:
                    nodeInfo.setRoleDescription(context.getString(R.string.scrollbar_description));
                    break;
                case 16:
                    nodeInfo.setRoleDescription(context.getString(R.string.spinbutton_description));
                    break;
                case 17:
                    nodeInfo.setRoleDescription(context.getString(R.string.rn_tab_description));
                    break;
                case 18:
                    nodeInfo.setRoleDescription(context.getString(R.string.tablist_description));
                    break;
                case 19:
                    nodeInfo.setRoleDescription(context.getString(R.string.timer_description));
                    break;
                case 20:
                    nodeInfo.setRoleDescription(context.getString(R.string.toolbar_description));
                    break;
            }
        }

        @JvmStatic
        public final boolean hasNonActionableSpeakingDescendants(AccessibilityNodeInfoCompat node, View view) {
            if (node == null || view == null || !(view instanceof ViewGroup)) {
                return false;
            }
            int i = 0;
            int count = ((ViewGroup) view).getChildCount();
            while (i < count) {
                View childView = ((ViewGroup) view).getChildAt(i);
                if (childView == null) {
                    i++;
                } else {
                    AccessibilityNodeInfoCompat childNode = AccessibilityNodeInfoCompat.obtain();
                    ViewCompat.onInitializeAccessibilityNodeInfo(childView, childNode);
                    if (!childNode.isVisibleToUser()) {
                        i++;
                    } else if (isAccessibilityFocusable(childNode, childView)) {
                        i++;
                    } else {
                        if (isSpeakingNode(childNode, childView)) {
                            return true;
                        }
                        i++;
                    }
                }
            }
            return false;
        }

        @JvmStatic
        public final boolean hasValidRangeInfo(AccessibilityNodeInfoCompat node) {
            AccessibilityNodeInfoCompat.RangeInfoCompat rangeInfo;
            if (node == null || (rangeInfo = node.getRangeInfo()) == null) {
                return false;
            }
            float maxProgress = rangeInfo.getMax();
            float minProgress = rangeInfo.getMin();
            float currentProgress = rangeInfo.getCurrent();
            float diffProgress = maxProgress - minProgress;
            return diffProgress > 0.0f && currentProgress >= minProgress && currentProgress <= maxProgress;
        }

        private final boolean hasStateDescription(AccessibilityNodeInfoCompat node) {
            if (node == null) {
                return false;
            }
            CharSequence stateDescription = node.getStateDescription();
            return !(stateDescription == null || stateDescription.length() == 0) || node.isCheckable() || hasValidRangeInfo(node);
        }

        @JvmStatic
        public final boolean isSpeakingNode(AccessibilityNodeInfoCompat node, View view) {
            int important;
            if (node == null || view == null || (important = ViewCompat.getImportantForAccessibility(view)) == 4 || (important == 2 && node.getChildCount() <= 0)) {
                return false;
            }
            return hasText(node) || hasStateDescription(node) || node.isCheckable() || hasNonActionableSpeakingDescendants(node, view);
        }

        @JvmStatic
        public final boolean hasText(AccessibilityNodeInfoCompat node) {
            if (node == null || node.getCollectionInfo() != null) {
                return false;
            }
            CharSequence text = node.getText();
            if (text == null || text.length() == 0) {
                CharSequence contentDescription = node.getContentDescription();
                if (contentDescription == null || contentDescription.length() == 0) {
                    CharSequence hintText = node.getHintText();
                    if (hintText == null || hintText.length() == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        @JvmStatic
        public final boolean isAccessibilityFocusable(AccessibilityNodeInfoCompat node, View view) {
            if (node == null || view == null || !node.isVisibleToUser()) {
                return false;
            }
            return node.isScreenReaderFocusable() || isActionableForAccessibility(node);
        }

        @JvmStatic
        public final boolean isActionableForAccessibility(AccessibilityNodeInfoCompat node) {
            if (node == null) {
                return false;
            }
            if (node.isClickable() || node.isLongClickable() || node.isFocusable()) {
                return true;
            }
            Iterable actionList = node.getActionList();
            Intrinsics.checkNotNullExpressionValue(actionList, "getActionList(...)");
            Iterable $this$any$iv = actionList;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                AccessibilityNodeInfoCompat.AccessibilityActionCompat action = (AccessibilityNodeInfoCompat.AccessibilityActionCompat) element$iv;
                if (Intrinsics.areEqual(action, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK) || Intrinsics.areEqual(action, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_LONG_CLICK) || Intrinsics.areEqual(action, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_FOCUS)) {
                    return true;
                }
            }
            return false;
        }

        @JvmStatic
        public final AccessibilityNodeInfoCompat createNodeInfoFromView(View view) {
            if (view == null) {
                return null;
            }
            AccessibilityNodeInfoCompat nodeInfo = AccessibilityNodeInfoCompat.obtain();
            try {
                ViewCompat.onInitializeAccessibilityNodeInfo(view, nodeInfo);
                return nodeInfo;
            } catch (NullPointerException e) {
                return null;
            }
        }

        @JvmStatic
        public final CharSequence getTalkbackDescription(View view, AccessibilityNodeInfoCompat info) {
            Intrinsics.checkNotNullParameter(view, "view");
            AccessibilityNodeInfoCompat node = info == null ? createNodeInfoFromView(view) : AccessibilityNodeInfoCompat.obtain(info);
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = null;
            if (node == null) {
                return null;
            }
            CharSequence contentDescription = node.getContentDescription();
            CharSequence nodeText = node.getText();
            boolean hasNodeText = !(nodeText == null || nodeText.length() == 0);
            boolean isEditText = view instanceof EditText;
            StringBuilder talkbackSegments = new StringBuilder();
            if (!(contentDescription == null || contentDescription.length() == 0) && (!isEditText || !hasNodeText)) {
                talkbackSegments.append(contentDescription);
                return talkbackSegments;
            }
            if (hasNodeText) {
                talkbackSegments.append(nodeText);
                return talkbackSegments;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            StringBuilder concatChildDescription = new StringBuilder();
            int i = 0;
            int count = ((ViewGroup) view).getChildCount();
            while (i < count) {
                View child = ((ViewGroup) view).getChildAt(i);
                AccessibilityNodeInfoCompat childNodeInfo = AccessibilityNodeInfoCompat.obtain();
                ViewCompat.onInitializeAccessibilityNodeInfo(child, childNodeInfo);
                if (isSpeakingNode(childNodeInfo, child) && !isAccessibilityFocusable(childNodeInfo, child)) {
                    Intrinsics.checkNotNull(child);
                    CharSequence childNodeDescription = getTalkbackDescription(child, accessibilityNodeInfoCompat);
                    if (!(childNodeDescription == null || childNodeDescription.length() == 0)) {
                        concatChildDescription.append(((Object) childNodeDescription) + ReactAccessibilityDelegate.delimiter);
                    }
                }
                i++;
                accessibilityNodeInfoCompat = accessibilityNodeInfoCompat;
            }
            return removeFinalDelimiter(concatChildDescription);
        }

        private final String removeFinalDelimiter(StringBuilder builder) {
            int end = builder.length();
            if (end > 0) {
                builder.delete(end - 2, end);
            }
            String string = builder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    @JvmStatic
    public static final void setDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
        INSTANCE.setDelegate(view, originalFocus, originalImportantForAccessibility);
    }

    @JvmStatic
    public static final void resetDelegate(View view, boolean originalFocus, int originalImportantForAccessibility) {
        INSTANCE.resetDelegate(view, originalFocus, originalImportantForAccessibility);
    }

    @JvmStatic
    public static final void setRole(AccessibilityNodeInfoCompat nodeInfo, AccessibilityRole role, Context context) {
        INSTANCE.setRole(nodeInfo, role, context);
    }

    @JvmStatic
    public static final boolean hasNonActionableSpeakingDescendants(AccessibilityNodeInfoCompat node, View view) {
        return INSTANCE.hasNonActionableSpeakingDescendants(node, view);
    }

    @JvmStatic
    public static final boolean hasValidRangeInfo(AccessibilityNodeInfoCompat node) {
        return INSTANCE.hasValidRangeInfo(node);
    }

    @JvmStatic
    public static final boolean isSpeakingNode(AccessibilityNodeInfoCompat node, View view) {
        return INSTANCE.isSpeakingNode(node, view);
    }

    @JvmStatic
    public static final boolean hasText(AccessibilityNodeInfoCompat node) {
        return INSTANCE.hasText(node);
    }

    @JvmStatic
    public static final boolean isAccessibilityFocusable(AccessibilityNodeInfoCompat node, View view) {
        return INSTANCE.isAccessibilityFocusable(node, view);
    }

    @JvmStatic
    public static final boolean isActionableForAccessibility(AccessibilityNodeInfoCompat node) {
        return INSTANCE.isActionableForAccessibility(node);
    }

    @JvmStatic
    public static final AccessibilityNodeInfoCompat createNodeInfoFromView(View view) {
        return INSTANCE.createNodeInfoFromView(view);
    }

    @JvmStatic
    public static final CharSequence getTalkbackDescription(View view, AccessibilityNodeInfoCompat info) {
        return INSTANCE.getTalkbackDescription(view, info);
    }
}
