package expo.modules.kotlin.views;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewManager;
import expo.modules.core.logging.Logger;
import expo.modules.kotlin.CoreLoggerKt;
import expo.modules.kotlin.ModuleHolder;
import expo.modules.kotlin.events.KModuleEventEmitterWrapperKt;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.OnViewDidUpdatePropsException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.fabric.NativeStatePropsGetter;
import expo.modules.kotlin.types.ConverterContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewManagerWrapperDelegate.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020$J\u000e\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070-2\u0006\u0010)\u001a\u00020$2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020$J\u000e\u00101\u001a\u00020(2\u0006\u0010)\u001a\u00020$J\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u001bR\u001e\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c0\u001b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lexpo/modules/kotlin/views/ViewManagerWrapperDelegate;", "", "moduleHolder", "Lexpo/modules/kotlin/ModuleHolder;", "definition", "Lexpo/modules/kotlin/views/ViewManagerDefinition;", "delegateName", "", "<init>", "(Lexpo/modules/kotlin/ModuleHolder;Lexpo/modules/kotlin/views/ViewManagerDefinition;Ljava/lang/String;)V", "getModuleHolder$expo_modules_core_debug", "()Lexpo/modules/kotlin/ModuleHolder;", "setModuleHolder$expo_modules_core_debug", "(Lexpo/modules/kotlin/ModuleHolder;)V", "getDefinition$expo_modules_core_debug", "()Lexpo/modules/kotlin/views/ViewManagerDefinition;", "getDelegateName$expo_modules_core_debug", "()Ljava/lang/String;", "viewGroupDefinition", "Lexpo/modules/kotlin/views/ViewGroupDefinition;", "getViewGroupDefinition$expo_modules_core_debug", "()Lexpo/modules/kotlin/views/ViewGroupDefinition;", "name", "getName", "viewManagerName", "getViewManagerName", "props", "", "Lexpo/modules/kotlin/views/AnyViewProp;", "getProps", "()Ljava/util/Map;", "hasStateProps", "", "getHasStateProps", "()Z", "createView", "Landroid/view/View;", "context", "Landroid/content/Context;", "onViewDidUpdateProps", "", "view", "toRNViewManager", "Lcom/facebook/react/uimanager/ViewManager;", "updateProperties", "", "propsMap", "Lcom/facebook/react/bridge/ReadableMap;", "updateStateProps", "onDestroy", "getExportedCustomDirectEventTypeConstants", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewManagerWrapperDelegate {
    private final ViewManagerDefinition definition;
    private final String delegateName;
    private final boolean hasStateProps;
    private ModuleHolder<?> moduleHolder;

    /* JADX INFO: compiled from: ViewManagerWrapperDelegate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewManagerType.values().length];
            try {
                iArr[ViewManagerType.SIMPLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ViewManagerType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ViewManagerWrapperDelegate(ModuleHolder<?> moduleHolder, ViewManagerDefinition definition, String delegateName) {
        Intrinsics.checkNotNullParameter(moduleHolder, "moduleHolder");
        Intrinsics.checkNotNullParameter(definition, "definition");
        this.moduleHolder = moduleHolder;
        this.definition = definition;
        this.delegateName = delegateName;
        Iterable $this$any$iv = this.definition.getProps$expo_modules_core_debug().values();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                AnyViewProp it = (AnyViewProp) element$iv;
                if (it.isStateProp$expo_modules_core_debug()) {
                    z = true;
                    break;
                }
            }
        }
        this.hasStateProps = z;
    }

    public /* synthetic */ ViewManagerWrapperDelegate(ModuleHolder moduleHolder, ViewManagerDefinition viewManagerDefinition, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(moduleHolder, viewManagerDefinition, (i & 4) != 0 ? null : str);
    }

    public final ModuleHolder<?> getModuleHolder$expo_modules_core_debug() {
        return this.moduleHolder;
    }

    public final void setModuleHolder$expo_modules_core_debug(ModuleHolder<?> moduleHolder) {
        Intrinsics.checkNotNullParameter(moduleHolder, "<set-?>");
        this.moduleHolder = moduleHolder;
    }

    /* JADX INFO: renamed from: getDefinition$expo_modules_core_debug, reason: from getter */
    public final ViewManagerDefinition getDefinition() {
        return this.definition;
    }

    /* JADX INFO: renamed from: getDelegateName$expo_modules_core_debug, reason: from getter */
    public final String getDelegateName() {
        return this.delegateName;
    }

    public final ViewGroupDefinition getViewGroupDefinition$expo_modules_core_debug() {
        return this.definition.getViewGroupDefinition();
    }

    public final String getName() {
        String str = this.delegateName;
        if (str != null) {
            return str;
        }
        return this.moduleHolder.getName() + "_" + this.definition.getName();
    }

    public final String getViewManagerName() {
        return "ViewManagerAdapter_" + getName();
    }

    public final Map<String, AnyViewProp> getProps() {
        return this.definition.getProps$expo_modules_core_debug();
    }

    public final boolean getHasStateProps() {
        return this.hasStateProps;
    }

    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.definition.createView(context, this.moduleHolder.getModule().getAppContext());
    }

    public final void onViewDidUpdateProps(View view) {
        UnexpectedException codedException;
        UnexpectedException exception;
        Intrinsics.checkNotNullParameter(view, "view");
        Function1<View, Unit> onViewDidUpdateProps = this.definition.getOnViewDidUpdateProps();
        if (onViewDidUpdateProps != null) {
            try {
                onViewDidUpdateProps.invoke(view);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable e$iv) {
                try {
                    if (e$iv instanceof CodedException) {
                        exception = (CodedException) e$iv;
                    } else {
                        exception = e$iv instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) e$iv).getCode(), ((expo.modules.core.errors.CodedException) e$iv).getMessage(), ((expo.modules.core.errors.CodedException) e$iv).getCause()) : new UnexpectedException(e$iv);
                    }
                    throw new OnViewDidUpdatePropsException(JvmClassMappingKt.getKotlinClass(view.getClass()), exception);
                } catch (Throwable exception2) {
                    if (ErrorViewKt.isErrorView(view)) {
                        return;
                    }
                    if (exception2 instanceof CodedException) {
                        codedException = (CodedException) exception2;
                    } else {
                        codedException = exception2 instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) exception2).getCode(), ((expo.modules.core.errors.CodedException) exception2).getMessage(), ((expo.modules.core.errors.CodedException) exception2).getCause()) : new UnexpectedException(exception2);
                    }
                    CoreLoggerKt.getLogger().error("❌ Error occurred when invoking 'onViewDidUpdateProps' on '" + view.getClass().getSimpleName() + "'", codedException);
                    this.definition.handleException(view, codedException);
                }
            }
        }
    }

    public final ViewManager<?, ?> toRNViewManager() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.definition.getViewManagerType().ordinal()]) {
            case 1:
                return new SimpleViewManagerWrapper(this);
            case 2:
                return new GroupViewManagerWrapper(this);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final List<String> updateProperties(View view, ReadableMap propsMap) {
        UnexpectedException codedException;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        Map<String, AnyViewProp> props = getProps();
        List handledProps = new ArrayList();
        ReadableMapKeySetIterator iterator = propsMap.keySetIterator();
        while (iterator.hasNextKey()) {
            String key = iterator.nextKey();
            AnyViewProp expoProp = props.get(key);
            if (expoProp != null) {
                if (expoProp.isStateProp$expo_modules_core_debug()) {
                    expoProp = null;
                }
                if (expoProp != null) {
                    try {
                        expoProp.set(propsMap.getDynamic(key), view, (ConverterContext) this.moduleHolder.getModule().getAppContext());
                    } catch (Throwable exception) {
                        try {
                            if (ErrorViewKt.isErrorView(view)) {
                                handledProps.add(key);
                            } else {
                                if (exception instanceof CodedException) {
                                    codedException = (CodedException) exception;
                                } else {
                                    codedException = exception instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) exception).getCode(), ((expo.modules.core.errors.CodedException) exception).getMessage(), ((expo.modules.core.errors.CodedException) exception).getCause()) : new UnexpectedException(exception);
                                }
                                CoreLoggerKt.getLogger().error("❌ Cannot set the '" + getName() + "' prop on the '" + view + "'", codedException);
                                this.definition.handleException(view, codedException);
                            }
                        } catch (Throwable th) {
                            handledProps.add(key);
                            throw th;
                        }
                    }
                    handledProps.add(key);
                } else {
                    continue;
                }
            }
        }
        return handledProps;
    }

    public final void updateStateProps(View view) {
        ExpoView expoView;
        StateWrapper stateWrapper;
        StateWrapper stateWrapper2;
        Map<String, Object> stateProps;
        UnexpectedException codedException;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.hasStateProps) {
            return;
        }
        ExpoView expoView2 = view instanceof ExpoView ? (ExpoView) view : null;
        if (expoView2 != null && (stateWrapper = (expoView = expoView2).getStateWrapper()) != null && (stateProps = new NativeStatePropsGetter().getStateProps((stateWrapper2 = stateWrapper))) != null) {
            Map<String, Object> map = stateProps;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String propName = entry.getKey();
                Object value = entry.getValue();
                AnyViewProp prop = getProps().get(propName);
                if (prop == null || !prop.isStateProp$expo_modules_core_debug()) {
                    expoView = expoView;
                    stateWrapper2 = stateWrapper2;
                    map = map;
                    Logger.warn$default(CoreLoggerKt.getLogger(), "⚠️ Tried to set unknown or non-state prop '" + propName + "' on '" + view + "'", null, 2, null);
                } else {
                    try {
                        prop.set(value, view, this.moduleHolder.getModule().getAppContext());
                        expoView = expoView;
                        stateWrapper2 = stateWrapper2;
                        map = map;
                    } catch (Throwable exception) {
                        if (ErrorViewKt.isErrorView(view)) {
                            expoView = expoView;
                            stateWrapper2 = stateWrapper2;
                            map = map;
                        } else {
                            if (exception instanceof CodedException) {
                                codedException = (CodedException) exception;
                            } else {
                                codedException = exception instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) exception).getCode(), ((expo.modules.core.errors.CodedException) exception).getMessage(), ((expo.modules.core.errors.CodedException) exception).getCause()) : new UnexpectedException(exception);
                            }
                            CoreLoggerKt.getLogger().error("❌ Cannot set the '" + propName + "' state prop on the '" + view + "'", codedException);
                            this.definition.handleException(view, codedException);
                        }
                    }
                }
                expoView = expoView;
                stateWrapper2 = stateWrapper2;
                map = map;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDestroy(View view) {
        UnexpectedException codedException;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            ComposeHostingView composeHostingView = view instanceof ComposeHostingView ? (ComposeHostingView) view : null;
            if (composeHostingView != null) {
                composeHostingView.disposeHostedComposition();
            }
            Function1<View, Unit> onViewDestroys = this.definition.getOnViewDestroys();
            if (onViewDestroys != null) {
                onViewDestroys.invoke(view);
            }
        } catch (Throwable exception) {
            if (ErrorViewKt.isErrorView(view)) {
                return;
            }
            if (exception instanceof CodedException) {
                codedException = (CodedException) exception;
            } else {
                codedException = exception instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) exception).getCode(), ((expo.modules.core.errors.CodedException) exception).getMessage(), ((expo.modules.core.errors.CodedException) exception).getCause()) : new UnexpectedException(exception);
            }
            CoreLoggerKt.getLogger().error("❌ '" + view + "' wasn't able to destroy itself", codedException);
            this.definition.handleException(view, codedException);
        }
    }

    public final Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        String[] names;
        Map $this$getExportedCustomDirectEventTypeConstants_u24lambda_u248 = MapsKt.createMapBuilder();
        CallbacksDefinition callbacksDefinition = this.definition.getCallbacksDefinition();
        if (callbacksDefinition != null && (names = callbacksDefinition.getNames()) != null) {
            for (String str : names) {
                $this$getExportedCustomDirectEventTypeConstants_u24lambda_u248.put(KModuleEventEmitterWrapperKt.normalizeEventName(str), MapsKt.mapOf(TuplesKt.to("registrationName", str)));
            }
        }
        return MapsKt.build($this$getExportedCustomDirectEventTypeConstants_u24lambda_u248);
    }
}
