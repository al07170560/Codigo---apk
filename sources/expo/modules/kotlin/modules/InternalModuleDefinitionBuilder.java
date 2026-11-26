package expo.modules.kotlin.modules;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.activityresult.AppContextActivityResultCaller;
import expo.modules.kotlin.classcomponent.ClassComponentBuilder;
import expo.modules.kotlin.classcomponent.ClassDefinitionData;
import expo.modules.kotlin.events.BasicEventListener;
import expo.modules.kotlin.events.EventListener;
import expo.modules.kotlin.events.EventListenerWithPayload;
import expo.modules.kotlin.events.EventListenerWithSenderAndPayload;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.events.OnActivityResultPayload;
import expo.modules.kotlin.objects.ObjectDefinitionBuilder;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.TypeConverterProviderKt;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.views.ViewDefinitionBuilder;
import expo.modules.kotlin.views.ViewManagerDefinition;
import expo.modules.kotlin.views.decorators.CSSPropsKt;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.PTypeDescriptorRegistry;
import io.github.expo.pika.TypeDescriptorOfKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ModuleDefinitionBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u00020$2\u0006\u0010\f\u001a\u00020\rJ\u0010\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u0015H\u0001JE\u0010:\u001a\u00020$\"\n\b\u0000\u0010;\u0018\u0001*\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002H;0>2\u001d\u0010?\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H;0A\u0012\u0004\u0012\u00020$0@¢\u0006\u0002\b&H\u0086\bø\u0001\u0000J\u001c\u0010B\u001a\u00020$2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u00020$0CH\u0086\bø\u0001\u0000J4\u0010D\u001a\u00020$2'\u0010?\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0006\u0012\u0004\u0018\u00010%0!¢\u0006\u0002\b&¢\u0006\u0002\u0010+J\u001c\u0010E\u001a\u00020$2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u00020$0CH\u0086\bø\u0001\u0000J\u001c\u0010F\u001a\u00020$2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u00020$0CH\u0086\bø\u0001\u0000J\u001c\u0010G\u001a\u00020$2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u00020$0CH\u0086\bø\u0001\u0000J\u001c\u0010H\u001a\u00020$2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u00020$0CH\u0086\bø\u0001\u0000J\u001c\u0010I\u001a\u00020$2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u00020$0CH\u0086\bø\u0001\u0000J\"\u0010J\u001a\u00020$2\u0014\b\u0004\u0010?\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020$0@H\u0086\bø\u0001\u0000J(\u0010L\u001a\u00020$2\u001a\b\u0004\u0010?\u001a\u0014\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020$0!H\u0086\bø\u0001\u0000J5\u0010O\u001a\u00020$2\u0006\u0010\f\u001a\u00020\r2\u001f\b\u0002\u0010?\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0P\u0012\u0004\u0012\u00020$0@¢\u0006\u0002\b&H\u0086\bø\u0001\u0000JQ\u0010O\u001a\u00020$\"\n\b\u0000\u0010Q\u0018\u0001*\u00020R2\u0006\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u0002HQ0>2\u001f\b\u0002\u0010?\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002HQ0P\u0012\u0004\u0012\u00020$0@¢\u0006\u0002\b&H\u0086\bø\u0001\u0000JI\u0010O\u001a\u00020$\"\n\b\u0000\u0010Q\u0018\u0001*\u00020R2\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u0002HQ0>2\u001f\b\u0002\u0010?\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002HQ0P\u0012\u0004\u0012\u00020$0@¢\u0006\u0002\b&H\u0086\bø\u0001\u0000R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR&\u0010\f\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R0\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u00148\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u00148\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u0018RI\u0010 \u001a%\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010!¢\u0006\u0002\b&8\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0002\u0010,\u0012\u0004\b'\u0010\t\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b0\u0010\t\u001a\u0004\b1\u00102\"\u0004\b3\u00104\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006T"}, d2 = {"Lexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder;", "Lexpo/modules/kotlin/objects/ObjectDefinitionBuilder;", "module", "Lexpo/modules/kotlin/modules/Module;", "converters", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "<init>", "(Lexpo/modules/kotlin/modules/Module;Lexpo/modules/kotlin/types/TypeConverterProvider;)V", "getModule$annotations", "()V", "getModule", "()Lexpo/modules/kotlin/modules/Module;", "name", "", "getName$annotations", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "viewManagerDefinitions", "", "Lexpo/modules/kotlin/views/ViewManagerDefinition;", "getViewManagerDefinitions$annotations", "getViewManagerDefinitions", "()Ljava/util/Map;", "setViewManagerDefinitions", "(Ljava/util/Map;)V", "eventListeners", "Lexpo/modules/kotlin/events/EventName;", "Lexpo/modules/kotlin/events/EventListener;", "getEventListeners$annotations", "getEventListeners", "registerContracts", "Lkotlin/Function2;", "Lexpo/modules/kotlin/activityresult/AppContextActivityResultCaller;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "getRegisterContracts$annotations", "getRegisterContracts", "()Lkotlin/jvm/functions/Function2;", "setRegisterContracts", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "classData", "", "Lexpo/modules/kotlin/classcomponent/ClassDefinitionData;", "getClassData$annotations", "getClassData", "()Ljava/util/List;", "setClassData", "(Ljava/util/List;)V", "buildModule", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "Name", "registerViewDefinition", "definition", "View", "T", "Landroid/view/View;", "viewClass", "Lkotlin/reflect/KClass;", "body", "Lkotlin/Function1;", "Lexpo/modules/kotlin/views/ViewDefinitionBuilder;", "OnCreate", "Lkotlin/Function0;", "RegisterActivityContracts", "OnDestroy", "OnActivityEntersForeground", "OnActivityEntersBackground", "OnUserLeavesActivity", "OnActivityDestroys", "OnNewIntent", "Landroid/content/Intent;", "OnActivityResult", "Landroid/app/Activity;", "Lexpo/modules/kotlin/events/OnActivityResultPayload;", "Class", "Lexpo/modules/kotlin/classcomponent/ClassComponentBuilder;", "SharedObjectType", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "sharedObjectClass", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
@DefinitionMarker
public class InternalModuleDefinitionBuilder extends ObjectDefinitionBuilder {
    private List<ClassDefinitionData> classData;
    private final Map<EventName, EventListener> eventListeners;
    private final Module module;
    private String name;
    private Function2<? super AppContextActivityResultCaller, ? super Continuation<? super Unit>, ? extends Object> registerContracts;
    private Map<String, ViewManagerDefinition> viewManagerDefinitions;

    public InternalModuleDefinitionBuilder() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void getClassData$annotations() {
    }

    public static /* synthetic */ void getEventListeners$annotations() {
    }

    public static /* synthetic */ void getModule$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getRegisterContracts$annotations() {
    }

    public static /* synthetic */ void getViewManagerDefinitions$annotations() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InternalModuleDefinitionBuilder(Module module, TypeConverterProvider typeConverterProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        TypeConverterProvider typeConverterProviderConverters;
        module = (i & 1) != 0 ? null : module;
        this(module, (i & 2) != 0 ? (module == null || (typeConverterProviderConverters = module.converters()) == null) ? null : TypeConverterProviderKt.mergeWithDefault(typeConverterProviderConverters) : typeConverterProvider);
    }

    public final Module getModule() {
        return this.module;
    }

    public InternalModuleDefinitionBuilder(Module module, TypeConverterProvider converters) {
        super(converters);
        this.module = module;
        this.viewManagerDefinitions = new LinkedHashMap();
        this.eventListeners = new LinkedHashMap();
        this.classData = new ArrayList();
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final Map<String, ViewManagerDefinition> getViewManagerDefinitions() {
        return this.viewManagerDefinitions;
    }

    public final void setViewManagerDefinitions(Map<String, ViewManagerDefinition> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.viewManagerDefinitions = map;
    }

    public final Map<EventName, EventListener> getEventListeners() {
        return this.eventListeners;
    }

    public final Function2<AppContextActivityResultCaller, Continuation<? super Unit>, Object> getRegisterContracts() {
        return this.registerContracts;
    }

    public final void setRegisterContracts(Function2<? super AppContextActivityResultCaller, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.registerContracts = function2;
    }

    public final List<ClassDefinitionData> getClassData() {
        return this.classData;
    }

    public final void setClassData(List<ClassDefinitionData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.classData = list;
    }

    public final ModuleDefinitionData buildModule() {
        Class<?> cls;
        String simpleName = this.name;
        if (simpleName == null) {
            Module module = this.module;
            simpleName = (module == null || (cls = module.getClass()) == null) ? null : cls.getSimpleName();
        }
        String moduleName = simpleName;
        if (moduleName != null) {
            return new ModuleDefinitionData(moduleName, buildObject(), this.viewManagerDefinitions, this.eventListeners, this.registerContracts, this.classData);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final void Name(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public final void registerViewDefinition(ViewManagerDefinition definition) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        if (this.viewManagerDefinitions.containsKey(definition.getName())) {
            throw new IllegalArgumentException(("The module definition defines more than one view with name " + definition.getName() + ".").toString());
        }
        this.viewManagerDefinitions.put(definition.getName(), definition);
        if (!this.viewManagerDefinitions.containsKey(ModuleDefinitionBuilderKt.DEFAULT_MODULE_VIEW)) {
            this.viewManagerDefinitions.put(ModuleDefinitionBuilderKt.DEFAULT_MODULE_VIEW, definition);
        }
    }

    public final /* synthetic */ <T extends View> void View(KClass<T> viewClass, Function1<? super ViewDefinitionBuilder<T>, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "T");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
            RawTypeDescriptor typeDescriptor$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder$View$$inlined$typeDescriptorOf$1
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "T");
                    return null;
                }
            };
            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv, kTypeProvider$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m758isFailureimpl(objM752constructorimpl)) {
            objM752constructorimpl = null;
        }
        TypeDescriptor typeDescriptor$iv = (TypeDescriptor) objM752constructorimpl;
        if (typeDescriptor$iv == null) {
            Intrinsics.reifiedOperationMarker(6, "T");
            typeDescriptor$iv = TypeDescriptorKt.toTypeDescriptor(null);
        }
        ViewDefinitionBuilder viewDefinitionBuilder = new ViewDefinitionBuilder(viewClass, typeDescriptor$iv, getConverters());
        CSSPropsKt.UseCSSProps(viewDefinitionBuilder);
        body.invoke(viewDefinitionBuilder);
        registerViewDefinition(viewDefinitionBuilder.build());
    }

    public final void OnCreate(final Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.MODULE_CREATE, new BasicEventListener(EventName.MODULE_CREATE, new Function0<Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnCreate.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                body.invoke();
            }
        }));
    }

    public final void RegisterActivityContracts(Function2<? super AppContextActivityResultCaller, ? super Continuation<? super Unit>, ? extends Object> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.registerContracts = body;
    }

    public final void OnDestroy(final Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.MODULE_DESTROY, new BasicEventListener(EventName.MODULE_DESTROY, new Function0<Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnDestroy.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                body.invoke();
            }
        }));
    }

    public final void OnActivityEntersForeground(final Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.ACTIVITY_ENTERS_FOREGROUND, new BasicEventListener(EventName.ACTIVITY_ENTERS_FOREGROUND, new Function0<Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnActivityEntersForeground.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                body.invoke();
            }
        }));
    }

    public final void OnActivityEntersBackground(final Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.ACTIVITY_ENTERS_BACKGROUND, new BasicEventListener(EventName.ACTIVITY_ENTERS_BACKGROUND, new Function0<Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnActivityEntersBackground.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                body.invoke();
            }
        }));
    }

    public final void OnUserLeavesActivity(final Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.ON_USER_LEAVES_ACTIVITY, new BasicEventListener(EventName.ON_USER_LEAVES_ACTIVITY, new Function0<Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnUserLeavesActivity.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                body.invoke();
            }
        }));
    }

    public final void OnActivityDestroys(final Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.ACTIVITY_DESTROYS, new BasicEventListener(EventName.ACTIVITY_DESTROYS, new Function0<Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnActivityDestroys.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                body.invoke();
            }
        }));
    }

    public final void OnNewIntent(final Function1<? super Intent, Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.ON_NEW_INTENT, new EventListenerWithPayload(EventName.ON_NEW_INTENT, new Function1<Intent, Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnNewIntent.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
                invoke2(intent);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Intent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                body.invoke(it);
            }
        }));
    }

    public final void OnActivityResult(final Function2<? super Activity, ? super OnActivityResultPayload, Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        getEventListeners().put(EventName.ON_ACTIVITY_RESULT, new EventListenerWithSenderAndPayload(EventName.ON_ACTIVITY_RESULT, new Function2<Activity, OnActivityResultPayload, Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.OnActivityResult.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Activity activity, OnActivityResultPayload onActivityResultPayload) {
                invoke2(activity, onActivityResultPayload);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Activity sender, OnActivityResultPayload payload) {
                Intrinsics.checkNotNullParameter(sender, "sender");
                Intrinsics.checkNotNullParameter(payload, "payload");
                body.invoke(sender, payload);
            }
        }));
    }

    public static /* synthetic */ void Class$default(InternalModuleDefinitionBuilder $this, String name, Function1 body, int i, Object obj) {
        Object objM752constructorimpl;
        AnyType anyType;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: Class");
        }
        if ((i & 2) != 0) {
            Function1 body2 = new Function1<ClassComponentBuilder<Unit>, Unit>() { // from class: expo.modules.kotlin.modules.InternalModuleDefinitionBuilder.Class.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ClassComponentBuilder<Unit> classComponentBuilder) {
                    invoke2(classComponentBuilder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ClassComponentBuilder<Unit> classComponentBuilder) {
                    Intrinsics.checkNotNullParameter(classComponentBuilder, "<this>");
                }
            };
            body = body2;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Module module = $this.getModule();
        if (module == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AppContext appContext = module.getAppContext();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Unit.class);
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Unit.class), false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            anyType = cachedAnyType$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Unit.class, false, null));
                Function0 kTypeProvider$iv$iv$iv = InternalModuleDefinitionBuilder$Class$$inlined$toAnyType$default$1.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
            if (typeDescriptor$iv$iv == null) {
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Unit.class));
            }
            anyType = new AnyType(typeDescriptor$iv$iv, null);
        }
        ClassComponentBuilder clazzBuilder = new ClassComponentBuilder(appContext, name, orCreateKotlinClass, anyType, $this.getConverters());
        body.invoke(clazzBuilder);
        $this.getClassData().add(clazzBuilder.buildClass());
    }

    public final void Class(String name, Function1<? super ClassComponentBuilder<Unit>, Unit> body) {
        Object objM752constructorimpl;
        AnyType anyType;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Module module = getModule();
        if (module == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AppContext appContext = module.getAppContext();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Unit.class);
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Unit.class), false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            anyType = cachedAnyType$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Unit.class, false, null));
                Function0 kTypeProvider$iv$iv$iv = InternalModuleDefinitionBuilder$Class$$inlined$toAnyType$default$1.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
            if (typeDescriptor$iv$iv == null) {
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Unit.class));
            }
            anyType = new AnyType(typeDescriptor$iv$iv, null);
        }
        ClassComponentBuilder clazzBuilder = new ClassComponentBuilder(appContext, name, orCreateKotlinClass, anyType, getConverters());
        body.invoke(clazzBuilder);
        getClassData().add(clazzBuilder.buildClass());
    }

    public static /* synthetic */ void Class$default(InternalModuleDefinitionBuilder $this, String name, KClass sharedObjectClass, Function1 body, int i, Object obj) {
        KClass sharedObjectClass2;
        Function1 body2;
        KType kType;
        Object objM752constructorimpl;
        AnyType anyType;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: Class");
        }
        if ((i & 2) != 0) {
            Intrinsics.reifiedOperationMarker(4, "SharedObjectType");
            sharedObjectClass2 = Reflection.getOrCreateKotlinClass(SharedObject.class);
        } else {
            sharedObjectClass2 = sharedObjectClass;
        }
        if ((i & 4) != 0) {
            Intrinsics.needClassReification();
            body2 = AnonymousClass2.INSTANCE;
        } else {
            body2 = body;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sharedObjectClass2, "sharedObjectClass");
        Intrinsics.checkNotNullParameter(body2, "body");
        Module module = $this.getModule();
        if (module == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AppContext appContext = module.getAppContext();
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "SharedObjectType");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "SharedObjectType");
        Pair key$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            anyType = cachedAnyType$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv = InternalModuleDefinitionBuilder$Class$$inlined$toAnyType$default$2.INSTANCE;
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            anyType = new AnyType(typeDescriptor$iv$iv, null);
        }
        ClassComponentBuilder clazzBuilder = new ClassComponentBuilder(appContext, name, sharedObjectClass2, anyType, $this.getConverters());
        body2.invoke(clazzBuilder);
        $this.getClassData().add(clazzBuilder.buildClass());
    }

    public final /* synthetic */ <SharedObjectType extends SharedObject> void Class(String name, KClass<SharedObjectType> sharedObjectClass, Function1<? super ClassComponentBuilder<SharedObjectType>, Unit> body) {
        KType kType;
        Object objM752constructorimpl;
        AnyType anyType;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sharedObjectClass, "sharedObjectClass");
        Intrinsics.checkNotNullParameter(body, "body");
        Module module = getModule();
        if (module == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AppContext appContext = module.getAppContext();
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "SharedObjectType");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "SharedObjectType");
        Pair key$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            anyType = cachedAnyType$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv = InternalModuleDefinitionBuilder$Class$$inlined$toAnyType$default$2.INSTANCE;
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            anyType = new AnyType(typeDescriptor$iv$iv, null);
        }
        ClassComponentBuilder clazzBuilder = new ClassComponentBuilder(appContext, name, sharedObjectClass, anyType, getConverters());
        body.invoke(clazzBuilder);
        getClassData().add(clazzBuilder.buildClass());
    }

    public static /* synthetic */ void Class$default(InternalModuleDefinitionBuilder $this, KClass sharedObjectClass, Function1 body, int i, Object obj) {
        KClass sharedObjectClass2;
        Function1 body2;
        KType kType;
        Object objM752constructorimpl;
        AnyType anyType;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: Class");
        }
        if ((i & 1) != 0) {
            Intrinsics.reifiedOperationMarker(4, "SharedObjectType");
            sharedObjectClass2 = Reflection.getOrCreateKotlinClass(SharedObject.class);
        } else {
            sharedObjectClass2 = sharedObjectClass;
        }
        if ((i & 2) != 0) {
            Intrinsics.needClassReification();
            body2 = AnonymousClass3.INSTANCE;
        } else {
            body2 = body;
        }
        Intrinsics.checkNotNullParameter(sharedObjectClass2, "sharedObjectClass");
        Intrinsics.checkNotNullParameter(body2, "body");
        Module module = $this.getModule();
        if (module == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AppContext appContext = module.getAppContext();
        String simpleName = JvmClassMappingKt.getJavaClass(sharedObjectClass2).getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "SharedObjectType");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "SharedObjectType");
        Pair key$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            anyType = cachedAnyType$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv = InternalModuleDefinitionBuilder$Class$$inlined$toAnyType$default$3.INSTANCE;
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            anyType = new AnyType(typeDescriptor$iv$iv, null);
        }
        ClassComponentBuilder clazzBuilder = new ClassComponentBuilder(appContext, simpleName, sharedObjectClass2, anyType, $this.getConverters());
        body2.invoke(clazzBuilder);
        $this.getClassData().add(clazzBuilder.buildClass());
    }

    public final /* synthetic */ <SharedObjectType extends SharedObject> void Class(KClass<SharedObjectType> sharedObjectClass, Function1<? super ClassComponentBuilder<SharedObjectType>, Unit> body) {
        KType kType;
        Object objM752constructorimpl;
        AnyType anyType;
        Intrinsics.checkNotNullParameter(sharedObjectClass, "sharedObjectClass");
        Intrinsics.checkNotNullParameter(body, "body");
        Module module = getModule();
        if (module == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AppContext appContext = module.getAppContext();
        String simpleName = JvmClassMappingKt.getJavaClass((KClass) sharedObjectClass).getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "SharedObjectType");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "SharedObjectType");
        Pair key$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
        if (cachedAnyType$iv != null) {
            anyType = cachedAnyType$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv = InternalModuleDefinitionBuilder$Class$$inlined$toAnyType$default$3.INSTANCE;
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "SharedObjectType");
                typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            anyType = new AnyType(typeDescriptor$iv$iv, null);
        }
        ClassComponentBuilder clazzBuilder = new ClassComponentBuilder(appContext, simpleName, sharedObjectClass, anyType, getConverters());
        body.invoke(clazzBuilder);
        getClassData().add(clazzBuilder.buildClass());
    }
}
