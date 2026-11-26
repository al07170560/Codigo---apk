package com.swmansion.rnscreens.gamma.stack.header.toolbar;

import android.content.Context;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.ViewProps;
import com.swmansion.rnscreens.gamma.helpers.ReadableMapExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StackHeaderToolbarMenuMapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J2\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0019H\u0002J,\u0010\u001a\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001c\u0010\u001e\u001a\u00020\u001f*\u00020\u00112\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\bH\u0002J\u001c\u0010#\u001a\u00020$*\u00020\u00112\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010\f\u001a\u00020\bH\u0002J\u001c\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010'*\u00020\u00112\u0006\u0010 \u001a\u00020\bH\u0002J#\u0010(\u001a\u0004\u0018\u00010)*\u00020\u00112\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020)H\u0002¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u0004\u0018\u00010\u001f*\u00020\u00112\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001fH\u0002J$\u0010,\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010'*\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\bH\u0002¨\u0006."}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuMapper;", "", "<init>", "()V", "parseMenu", "Lkotlin/Pair;", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuConfig;", "", "", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemIconSource;", "context", "Landroid/content/Context;", "value", "Lcom/facebook/react/bridge/Dynamic;", "parseMenuElementOptions", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementOptions;", "map", "Lcom/facebook/react/bridge/ReadableMap;", "parseMenuElementIconSource", "parseGroups", "", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuGroupConfig;", "parseChildren", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementConfig;", "iconSources", "", "parseElement", "parseItemIconSource", "parseItemConfig", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemConfig;", "readShowAsActionEnum", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemShowAsAction;", "key", Constants.COLLATION_DEFAULT, "toShowAsActionEnum", "readItemTypeEnum", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemType;", "toItemTypeEnum", "readNullableStringUpdate", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarFieldUpdate;", "readNullableBooleanUpdate", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Z)Ljava/lang/Boolean;", "readNullableShowAsActionEnumUpdate", "readNullableColorUpdate", "", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackHeaderToolbarMenuMapper {
    public static final StackHeaderToolbarMenuMapper INSTANCE = new StackHeaderToolbarMenuMapper();

    private StackHeaderToolbarMenuMapper() {
    }

    public final Pair<StackHeaderToolbarMenuConfig, Map<String, StackHeaderToolbarMenuItemIconSource>> parseMenu(Context context, Dynamic value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.isNull()) {
            return new Pair<>(new StackHeaderToolbarMenuConfig(CollectionsKt.emptyList(), CollectionsKt.emptyList()), MapsKt.emptyMap());
        }
        ReadableMap map = StackHeaderToolbarMenuMapperKt.asMapOrNull(value);
        if (map == null) {
            throw new JSApplicationIllegalArgumentException("[RNScreens] toolbarMenu must be an object.");
        }
        Map iconSources = new LinkedHashMap();
        StackHeaderToolbarMenuConfig config = new StackHeaderToolbarMenuConfig(parseGroups(map), parseChildren(context, map, iconSources));
        return new Pair<>(config, iconSources);
    }

    public final StackHeaderToolbarMenuElementOptions parseMenuElementOptions(Context context, ReadableMap map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        return new StackHeaderToolbarMenuElementOptions(readNullableStringUpdate(map, AlertFragment.ARG_TITLE), readNullableStringUpdate(map, "titleCondensed"), readNullableStringUpdate(map, "tooltipText"), readNullableStringUpdate(map, ViewProps.ACCESSIBILITY_LABEL), readNullableBooleanUpdate(map, ViewProps.HIDDEN, false), readNullableBooleanUpdate(map, "disabled", false), readNullableShowAsActionEnumUpdate(map, "showAsAction", StackHeaderToolbarMenuItemDefaults.INSTANCE.getSHOW_AS_ACTION()), null, readNullableColorUpdate(map, context, "iconTintColorNormal"), readNullableColorUpdate(map, context, "iconTintColorPressed"), readNullableColorUpdate(map, context, "iconTintColorFocused"), readNullableColorUpdate(map, context, "iconTintColorDisabled"), readNullableBooleanUpdate(map, "checked", false), readNullableStringUpdate(map, "menuTitle"));
    }

    public final StackHeaderToolbarMenuItemIconSource parseMenuElementIconSource(ReadableMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.hasKey("drawableIconResourceName") || map.hasKey("imageIconResource")) {
            return new StackHeaderToolbarMenuItemIconSource(map.getString("drawableIconResourceName"), ReadableMapExtKt.readImageUri(map, "imageIconResource", null));
        }
        return null;
    }

    private final List<StackHeaderToolbarMenuGroupConfig> parseGroups(ReadableMap map) {
        ReadableArray array = map.getArray("groups");
        if (array == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = RangesKt.until(0, array.size());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            ReadableMap group = array.getMap(item$iv$iv);
            if (group == null) {
                throw new IllegalArgumentException("[RNScreens] Menu groups array must contain valid group specification objects.".toString());
            }
            destination$iv$iv.add(new StackHeaderToolbarMenuGroupConfig(ReadableMapExtKt.requireNotNullString(group, "groupId"), ReadableMapExtKt.readBoolean(group, "singleSelection", false)));
        }
        return (List) destination$iv$iv;
    }

    private final List<StackHeaderToolbarMenuElementConfig> parseChildren(Context context, ReadableMap map, Map<String, StackHeaderToolbarMenuItemIconSource> iconSources) {
        ReadableArray array = map.getArray("children");
        if (array == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = RangesKt.until(0, array.size());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            ReadableMap child = array.getMap(item$iv$iv);
            if (child == null) {
                throw new IllegalArgumentException("[RNScreens] Menu children array must contain valid menu element specification objects.".toString());
            }
            destination$iv$iv.add(INSTANCE.parseElement(context, child, iconSources));
        }
        return (List) destination$iv$iv;
    }

    private final StackHeaderToolbarMenuElementConfig parseElement(Context context, ReadableMap map, Map<String, StackHeaderToolbarMenuItemIconSource> iconSources) {
        StackHeaderToolbarMenuItemConfig item = parseItemConfig(context, map);
        iconSources.put(item.getId(), parseItemIconSource(map));
        String type = ReadableMapExtKt.readOptionalString(map, "type");
        if (Intrinsics.areEqual(type, "menuItem")) {
            return new StackHeaderToolbarMenuElementConfig.MenuItem(item);
        }
        if (Intrinsics.areEqual(type, "menu")) {
            return new StackHeaderToolbarMenuElementConfig.Submenu(item, new StackHeaderToolbarMenuConfig(parseGroups(map), parseChildren(context, map, iconSources)), ReadableMapExtKt.readOptionalString(map, "menuTitle"));
        }
        throw new JSApplicationIllegalArgumentException("[RNScreens] Unknown toolbar menu element type: " + type + ".");
    }

    private final StackHeaderToolbarMenuItemIconSource parseItemIconSource(ReadableMap map) {
        String string = map.getString("drawableIconResourceName");
        if (string == null) {
            string = StackHeaderToolbarMenuItemDefaults.INSTANCE.getDRAWABLE_ICON_RESOURCE_NAME();
        }
        return new StackHeaderToolbarMenuItemIconSource(string, ReadableMapExtKt.readImageUri(map, "imageIconResource", StackHeaderToolbarMenuItemDefaults.INSTANCE.getIMAGE_ICON_URI()));
    }

    private final StackHeaderToolbarMenuItemConfig parseItemConfig(Context context, ReadableMap map) {
        String strRequireNotNullString = ReadableMapExtKt.requireNotNullString(map, "id");
        String optionalString = ReadableMapExtKt.readOptionalString(map, AlertFragment.ARG_TITLE);
        if (optionalString == null) {
            optionalString = StackHeaderToolbarMenuItemDefaults.INSTANCE.getTITLE();
        }
        String optionalString2 = ReadableMapExtKt.readOptionalString(map, "titleCondensed");
        if (optionalString2 == null) {
            optionalString2 = StackHeaderToolbarMenuItemDefaults.INSTANCE.getTITLE_CONDENSED();
        }
        String optionalString3 = ReadableMapExtKt.readOptionalString(map, "tooltipText");
        if (optionalString3 == null) {
            optionalString3 = StackHeaderToolbarMenuItemDefaults.INSTANCE.getTOOLTIP_TEXT();
        }
        String optionalString4 = ReadableMapExtKt.readOptionalString(map, ViewProps.ACCESSIBILITY_LABEL);
        if (optionalString4 == null) {
            optionalString4 = StackHeaderToolbarMenuItemDefaults.INSTANCE.getACCESSIBILITY_LABEL();
        }
        return new StackHeaderToolbarMenuItemConfig(strRequireNotNullString, optionalString, optionalString2, optionalString3, optionalString4, ReadableMapExtKt.readBoolean(map, ViewProps.HIDDEN, false), ReadableMapExtKt.readBoolean(map, "disabled", false), readShowAsActionEnum(map, "showAsAction", StackHeaderToolbarMenuItemDefaults.INSTANCE.getSHOW_AS_ACTION()), null, ReadableMapExtKt.readColor(map, context, "iconTintColorNormal", StackHeaderToolbarMenuItemDefaults.INSTANCE.getICON_TINT_COLOR_NORMAL()), ReadableMapExtKt.readColor(map, context, "iconTintColorPressed", StackHeaderToolbarMenuItemDefaults.INSTANCE.getICON_TINT_COLOR_PRESSED()), ReadableMapExtKt.readColor(map, context, "iconTintColorFocused", StackHeaderToolbarMenuItemDefaults.INSTANCE.getICON_TINT_COLOR_FOCUSED()), ReadableMapExtKt.readColor(map, context, "iconTintColorDisabled", StackHeaderToolbarMenuItemDefaults.INSTANCE.getICON_TINT_COLOR_DISABLED()), ReadableMapExtKt.readOptionalString(map, "groupId"), readItemTypeEnum(map, "itemType", StackHeaderToolbarMenuItemDefaults.INSTANCE.getITEM_TYPE()), ReadableMapExtKt.readBoolean(map, "initialToggleState", false));
    }

    private final StackHeaderToolbarMenuItemShowAsAction readShowAsActionEnum(ReadableMap $this$readShowAsActionEnum, String key, StackHeaderToolbarMenuItemShowAsAction stackHeaderToolbarMenuItemShowAsAction) {
        String stringValue = ReadableMapExtKt.readOptionalString($this$readShowAsActionEnum, key);
        return stringValue == null ? stackHeaderToolbarMenuItemShowAsAction : toShowAsActionEnum(stringValue);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final StackHeaderToolbarMenuItemShowAsAction toShowAsActionEnum(String value) {
        switch (value.hashCode()) {
            case -1962930485:
                if (value.equals("ifRoomWithText")) {
                    return StackHeaderToolbarMenuItemShowAsAction.IF_ROOM_WITH_TEXT;
                }
                break;
            case -1414557169:
                if (value.equals("always")) {
                    return StackHeaderToolbarMenuItemShowAsAction.ALWAYS;
                }
                break;
            case -1192154216:
                if (value.equals("ifRoom")) {
                    return StackHeaderToolbarMenuItemShowAsAction.IF_ROOM;
                }
                break;
            case 104712844:
                if (value.equals("never")) {
                    return StackHeaderToolbarMenuItemShowAsAction.NEVER;
                }
                break;
            case 264769090:
                if (value.equals("alwaysWithText")) {
                    return StackHeaderToolbarMenuItemShowAsAction.ALWAYS_WITH_TEXT;
                }
                break;
        }
        throw new JSApplicationIllegalArgumentException("[RNScreens] Invalid value for StackHeaderToolbarMenuItemShowAsAction: " + value + ".");
    }

    private final StackHeaderToolbarMenuItemType readItemTypeEnum(ReadableMap $this$readItemTypeEnum, String key, StackHeaderToolbarMenuItemType stackHeaderToolbarMenuItemType) {
        String stringValue = ReadableMapExtKt.readOptionalString($this$readItemTypeEnum, key);
        return stringValue == null ? stackHeaderToolbarMenuItemType : toItemTypeEnum(stringValue);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final StackHeaderToolbarMenuItemType toItemTypeEnum(String value) {
        switch (value.hashCode()) {
            case -1422950858:
                if (value.equals("action")) {
                    return StackHeaderToolbarMenuItemType.ACTION;
                }
                break;
            case -868304044:
                if (value.equals("toggle")) {
                    return StackHeaderToolbarMenuItemType.TOGGLE;
                }
                break;
            case 1673671211:
                if (value.equals("automatic")) {
                    return StackHeaderToolbarMenuItemType.AUTOMATIC;
                }
                break;
        }
        throw new JSApplicationIllegalArgumentException("[RNScreens] Invalid value for StackHeaderToolbarMenuItemType: " + value + ".");
    }

    private final StackHeaderToolbarFieldUpdate<String> readNullableStringUpdate(ReadableMap $this$readNullableStringUpdate, String key) {
        if ($this$readNullableStringUpdate.hasKey(key)) {
            return $this$readNullableStringUpdate.isNull(key) ? StackHeaderToolbarFieldUpdate.Reset.INSTANCE : StackHeaderToolbarFieldUpdate.INSTANCE.from($this$readNullableStringUpdate.getString(key));
        }
        return null;
    }

    private final Boolean readNullableBooleanUpdate(ReadableMap $this$readNullableBooleanUpdate, String key, boolean z) {
        if ($this$readNullableBooleanUpdate.hasKey(key)) {
            return $this$readNullableBooleanUpdate.isNull(key) ? Boolean.valueOf(z) : Boolean.valueOf($this$readNullableBooleanUpdate.getBoolean(key));
        }
        return null;
    }

    private final StackHeaderToolbarMenuItemShowAsAction readNullableShowAsActionEnumUpdate(ReadableMap $this$readNullableShowAsActionEnumUpdate, String key, StackHeaderToolbarMenuItemShowAsAction stackHeaderToolbarMenuItemShowAsAction) {
        String it;
        StackHeaderToolbarMenuItemShowAsAction showAsActionEnum;
        if ($this$readNullableShowAsActionEnumUpdate.hasKey(key)) {
            return ($this$readNullableShowAsActionEnumUpdate.isNull(key) || (it = $this$readNullableShowAsActionEnumUpdate.getString(key)) == null || (showAsActionEnum = INSTANCE.toShowAsActionEnum(it)) == null) ? stackHeaderToolbarMenuItemShowAsAction : showAsActionEnum;
        }
        return null;
    }

    private final StackHeaderToolbarFieldUpdate<Integer> readNullableColorUpdate(ReadableMap $this$readNullableColorUpdate, Context context, String key) {
        if ($this$readNullableColorUpdate.hasKey(key)) {
            return $this$readNullableColorUpdate.isNull(key) ? StackHeaderToolbarFieldUpdate.Reset.INSTANCE : StackHeaderToolbarFieldUpdate.INSTANCE.from(ReadableMapExtKt.parseColor($this$readNullableColorUpdate, context, key));
        }
        return null;
    }
}
