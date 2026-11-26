package com.facebook.react.defaults;

import com.facebook.jni.HybridData;
import com.facebook.react.ReactPackage;
import com.facebook.react.ReactPackageTurboModuleManagerDelegate;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.runtime.cxxreactpackage.CxxReactPackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultTurboModuleManagerDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/defaults/DefaultTurboModuleManagerDelegate;", "Lcom/facebook/react/ReactPackageTurboModuleManagerDelegate;", "context", "Lcom/facebook/react/bridge/ReactApplicationContext;", "packages", "", "Lcom/facebook/react/ReactPackage;", "cxxReactPackages", "Lcom/facebook/react/runtime/cxxreactpackage/CxxReactPackage;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;Ljava/util/List;)V", "initHybrid", "Lcom/facebook/jni/HybridData;", "Builder", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultTurboModuleManagerDelegate extends ReactPackageTurboModuleManagerDelegate {
    private static final Companion Companion = new Companion(null);

    public /* synthetic */ DefaultTurboModuleManagerDelegate(ReactApplicationContext reactApplicationContext, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, list, list2);
    }

    @JvmStatic
    public static final native HybridData initHybrid(List<? extends CxxReactPackage> list);

    private DefaultTurboModuleManagerDelegate(ReactApplicationContext context, List<? extends ReactPackage> list, List<? extends CxxReactPackage> list2) {
        super(context, list, Companion.initHybrid(list2));
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    protected HybridData initHybrid() {
        throw new UnsupportedOperationException("DefaultTurboModuleManagerDelegate.initHybrid() must never be called!");
    }

    /* JADX INFO: compiled from: DefaultTurboModuleManagerDelegate.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\r\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fJ)\u0010\r\u001a\u00020\u00002!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\f0\u0006J/\u0010\u0010\u001a\u00020\u00002'\u0010\u000e\u001a#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000bH\u0014R5\u0010\u0004\u001a)\u0012%\u0012#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/facebook/react/defaults/DefaultTurboModuleManagerDelegate$Builder;", "Lcom/facebook/react/ReactPackageTurboModuleManagerDelegate$Builder;", "<init>", "()V", "cxxReactPackageProviders", "", "Lkotlin/Function1;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Lkotlin/ParameterName;", "name", "context", "", "Lcom/facebook/react/runtime/cxxreactpackage/CxxReactPackage;", "addCxxReactPackage", "provider", "Lkotlin/Function0;", "addCxxReactPackages", "build", "Lcom/facebook/react/defaults/DefaultTurboModuleManagerDelegate;", "packages", "Lcom/facebook/react/ReactPackage;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends ReactPackageTurboModuleManagerDelegate.Builder {
        private final List<Function1<ReactApplicationContext, List<CxxReactPackage>>> cxxReactPackageProviders = new ArrayList();

        @Override // com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder
        public /* bridge */ /* synthetic */ ReactPackageTurboModuleManagerDelegate build(ReactApplicationContext context, List packages) {
            return build(context, (List<? extends ReactPackage>) packages);
        }

        public final Builder addCxxReactPackage(final Function0<? extends CxxReactPackage> provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Builder $this$addCxxReactPackage_u24lambda_u241 = this;
            $this$addCxxReactPackage_u24lambda_u241.cxxReactPackageProviders.add(new Function1() { // from class: com.facebook.react.defaults.DefaultTurboModuleManagerDelegate$Builder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DefaultTurboModuleManagerDelegate.Builder.addCxxReactPackage$lambda$1$lambda$0(provider, (ReactApplicationContext) obj);
                }
            });
            return this;
        }

        static final List addCxxReactPackage$lambda$1$lambda$0(Function0 $provider, ReactApplicationContext reactApplicationContext) {
            Intrinsics.checkNotNullParameter(reactApplicationContext, "<unused var>");
            return CollectionsKt.listOf($provider.invoke());
        }

        static final List addCxxReactPackage$lambda$3$lambda$2(Function1 $provider, ReactApplicationContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.listOf($provider.invoke(context));
        }

        public final Builder addCxxReactPackage(final Function1<? super ReactApplicationContext, ? extends CxxReactPackage> provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Builder $this$addCxxReactPackage_u24lambda_u243 = this;
            $this$addCxxReactPackage_u24lambda_u243.cxxReactPackageProviders.add(new Function1() { // from class: com.facebook.react.defaults.DefaultTurboModuleManagerDelegate$Builder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DefaultTurboModuleManagerDelegate.Builder.addCxxReactPackage$lambda$3$lambda$2(provider, (ReactApplicationContext) obj);
                }
            });
            return this;
        }

        public final Builder addCxxReactPackages(Function1<? super ReactApplicationContext, ? extends List<? extends CxxReactPackage>> provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Builder $this$addCxxReactPackages_u24lambda_u244 = this;
            $this$addCxxReactPackages_u24lambda_u244.cxxReactPackageProviders.add(provider);
            return this;
        }

        @Override // com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder
        protected DefaultTurboModuleManagerDelegate build(ReactApplicationContext context, List<? extends ReactPackage> packages) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(packages, "packages");
            Iterable $this$flatMap$iv = this.cxxReactPackageProviders;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$flatMap$iv) {
                Function1 provider = (Function1) element$iv$iv;
                Iterable list$iv$iv = (Iterable) provider.invoke(context);
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            return new DefaultTurboModuleManagerDelegate(context, packages, (List) destination$iv$iv, null);
        }
    }

    /* JADX INFO: compiled from: DefaultTurboModuleManagerDelegate.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0087 ¨\u0006\t"}, d2 = {"Lcom/facebook/react/defaults/DefaultTurboModuleManagerDelegate$Companion;", "", "<init>", "()V", "initHybrid", "Lcom/facebook/jni/HybridData;", "cxxReactPackages", "", "Lcom/facebook/react/runtime/cxxreactpackage/CxxReactPackage;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HybridData initHybrid(List<? extends CxxReactPackage> cxxReactPackages) {
            return DefaultTurboModuleManagerDelegate.initHybrid(cxxReactPackages);
        }
    }

    static {
        DefaultSoLoader.maybeLoadSoLibrary();
    }
}
