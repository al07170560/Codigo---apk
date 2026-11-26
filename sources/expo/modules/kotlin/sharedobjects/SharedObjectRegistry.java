package expo.modules.kotlin.sharedobjects;

import android.view.Choreographer;
import com.facebook.react.modules.core.ReactChoreographer;
import expo.modules.kotlin.UtilsKt;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.exception.InvalidSharedObjectIdException;
import expo.modules.kotlin.exception.UsingReleasedSharedObjectException;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import expo.modules.kotlin.runtime.Runtime;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedObjectRegistry.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\"J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b)\u0010'J\u0017\u0010(\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b*J\u0017\u0010+\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\u000eH\u0000¢\u0006\u0002\b,J\u0017\u0010-\u001a\u0004\u0018\u00010\u000f2\u0006\u0010.\u001a\u00020\u000eH\u0000¢\u0006\u0002\b/J\u0013\u00100\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR6\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u0002`\u00100\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u00063"}, d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObjectRegistry;", "", "runtime", "Lexpo/modules/kotlin/runtime/Runtime;", "<init>", "(Lexpo/modules/kotlin/runtime/Runtime;)V", "runtimeContextHolder", "Ljava/lang/ref/WeakReference;", "currentId", "Lexpo/modules/kotlin/sharedobjects/SharedObjectId;", "I", "pairs", "", "Lkotlin/Pair;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lexpo/modules/kotlin/jni/JavaScriptWeakObject;", "Lexpo/modules/kotlin/sharedobjects/SharedObjectPair;", "getPairs$expo_modules_core_debug", "()Ljava/util/Map;", "setPairs$expo_modules_core_debug", "(Ljava/util/Map;)V", "pullNextId", "pullNextId-HSeVr_g", "()I", "add", "native", "js", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "add-5WKnsLU$expo_modules_core_debug", "(Lexpo/modules/kotlin/sharedobjects/SharedObject;Lexpo/modules/kotlin/jni/JavaScriptObject;)I", "delete", "", "id", "delete-kyJHjyY$expo_modules_core_debug", "(I)V", "remove", "remove-kyJHjyY", "toNativeObject", "toNativeObject-kyJHjyY$expo_modules_core_debug", "(I)Lexpo/modules/kotlin/sharedobjects/SharedObject;", "toNativeObjectOrNull", "toNativeObjectOrNull-kyJHjyY$expo_modules_core_debug", "toNativeObjectOrNull$expo_modules_core_debug", "toJavaScriptObjectOrNull", "toJavaScriptObjectOrNull$expo_modules_core_debug", "toWeakJavaScriptObjectOrNull", "nativeObject", "toWeakJavaScriptObjectOrNull$expo_modules_core_debug", "ensureWasNotRelease", "ensureWasNotRelease-tuC-2VU", "(I)I", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SharedObjectRegistry {
    private int currentId;
    private Map<SharedObjectId, Pair<SharedObject, JavaScriptWeakObject>> pairs;
    private final WeakReference<Runtime> runtimeContextHolder;

    public SharedObjectRegistry(Runtime runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.runtimeContextHolder = UtilsKt.weak(runtime);
        this.currentId = SharedObjectId.m467constructorimpl(1);
        this.pairs = new LinkedHashMap();
    }

    public final Map<SharedObjectId, Pair<SharedObject, JavaScriptWeakObject>> getPairs$expo_modules_core_debug() {
        return this.pairs;
    }

    public final void setPairs$expo_modules_core_debug(Map<SharedObjectId, Pair<SharedObject, JavaScriptWeakObject>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.pairs = map;
    }

    /* JADX INFO: renamed from: pullNextId-HSeVr_g, reason: not valid java name */
    private final int m478pullNextIdHSeVr_g() {
        int current;
        synchronized (this) {
            current = this.currentId;
            this.currentId = SharedObjectId.m467constructorimpl(current + 1);
        }
        return current;
    }

    /* JADX INFO: renamed from: add-5WKnsLU$expo_modules_core_debug, reason: not valid java name */
    public final int m480add5WKnsLU$expo_modules_core_debug(SharedObject sharedObject, JavaScriptObject js) throws Exceptions.AppContextLost {
        Intrinsics.checkNotNullParameter(sharedObject, "native");
        Intrinsics.checkNotNullParameter(js, "js");
        int id = m478pullNextIdHSeVr_g();
        sharedObject.m465setSharedObjectIdkyJHjyY$expo_modules_core_debug(id);
        JavaScriptObject.defineProperty$default(js, SharedObjectRegistryKt.sharedObjectIdPropertyName, id, (List) null, 4, (Object) null);
        Runtime runtimeContext = this.runtimeContextHolder.get();
        if (runtimeContext == null) {
            throw new Exceptions.AppContextLost();
        }
        runtimeContext.getJsiContext().setNativeStateForSharedObject(id, js);
        int size = sharedObject.getAdditionalMemoryPressure();
        if (size > 0) {
            js.setExternalMemoryPressure(size);
        }
        if (sharedObject instanceof SharedRef) {
            JavaScriptObject.defineProperty$default(js, "nativeRefType", ((SharedRef) sharedObject).getNativeRefType(), (List) null, 4, (Object) null);
        }
        JavaScriptWeakObject jsWeakObject = js.createWeak();
        synchronized (this) {
            this.pairs.put(SharedObjectId.m466boximpl(id), TuplesKt.to(sharedObject, jsWeakObject));
            Unit unit = Unit.INSTANCE;
        }
        if (sharedObject.getRuntimeContextHolder().get() == null) {
            sharedObject.setRuntimeContextHolder(UtilsKt.weak(runtimeContext));
        }
        return id;
    }

    /* JADX INFO: renamed from: delete-kyJHjyY$expo_modules_core_debug, reason: not valid java name */
    public final void m481deletekyJHjyY$expo_modules_core_debug(final int id) {
        SharedObject first;
        Object objM752constructorimpl;
        synchronized (this) {
            Pair<SharedObject, JavaScriptWeakObject> pair = this.pairs.get(SharedObjectId.m466boximpl(id));
            first = pair != null ? pair.getFirst() : null;
        }
        if (first == null) {
            return;
        }
        if (first.getReleasesAfterPendingViewUpdates()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SharedObjectRegistry sharedObjectRegistry = this;
                objM752constructorimpl = Result.m752constructorimpl(ReactChoreographer.INSTANCE.getInstance());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            ReactChoreographer choreographer = (ReactChoreographer) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
            if (choreographer != null) {
                choreographer.postFrameCallback(ReactChoreographer.CallbackType.IDLE_EVENT, new Choreographer.FrameCallback() { // from class: expo.modules.kotlin.sharedobjects.SharedObjectRegistry$$ExternalSyntheticLambda0
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        this.f$0.m479removekyJHjyY(id);
                    }
                });
                return;
            }
        }
        m479removekyJHjyY(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: remove-kyJHjyY, reason: not valid java name */
    public final void m479removekyJHjyY(int id) {
        Pair<SharedObject, JavaScriptWeakObject> pairRemove;
        synchronized (this) {
            pairRemove = this.pairs.remove(SharedObjectId.m466boximpl(id));
        }
        if (pairRemove != null) {
            SharedObject sharedObjectComponent1 = pairRemove.component1();
            sharedObjectComponent1.m465setSharedObjectIdkyJHjyY$expo_modules_core_debug(SharedObjectId.m467constructorimpl(0));
            sharedObjectComponent1.sharedObjectDidRelease();
        }
    }

    /* JADX INFO: renamed from: toNativeObject-kyJHjyY$expo_modules_core_debug, reason: not valid java name */
    public final SharedObject m482toNativeObjectkyJHjyY$expo_modules_core_debug(int id) throws InvalidSharedObjectIdException {
        Pair<SharedObject, JavaScriptWeakObject> pair = this.pairs.get(SharedObjectId.m466boximpl(m477ensureWasNotReleasetuC2VU(id)));
        SharedObject first = pair != null ? pair.getFirst() : null;
        if (first != null) {
            return first;
        }
        throw new InvalidSharedObjectIdException();
    }

    /* JADX INFO: renamed from: toNativeObjectOrNull-kyJHjyY$expo_modules_core_debug, reason: not valid java name */
    public final SharedObject m483toNativeObjectOrNullkyJHjyY$expo_modules_core_debug(int id) {
        SharedObject first;
        synchronized (this) {
            Pair<SharedObject, JavaScriptWeakObject> pair = this.pairs.get(SharedObjectId.m466boximpl(id));
            first = pair != null ? pair.getFirst() : null;
        }
        return first;
    }

    public final SharedObject toNativeObjectOrNull$expo_modules_core_debug(JavaScriptObject js) {
        Intrinsics.checkNotNullParameter(js, "js");
        if (!js.hasProperty(SharedObjectRegistryKt.sharedObjectIdPropertyName)) {
            return null;
        }
        int id = SharedObjectId.m467constructorimpl(js.getProperty(SharedObjectRegistryKt.sharedObjectIdPropertyName).getInt());
        Pair<SharedObject, JavaScriptWeakObject> pair = this.pairs.get(SharedObjectId.m466boximpl(id));
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    public final JavaScriptObject toJavaScriptObjectOrNull$expo_modules_core_debug(SharedObject sharedObject) {
        JavaScriptObject javaScriptObjectLock;
        JavaScriptWeakObject second;
        Intrinsics.checkNotNullParameter(sharedObject, "native");
        synchronized (this) {
            Pair<SharedObject, JavaScriptWeakObject> pair = this.pairs.get(SharedObjectId.m466boximpl(sharedObject.m464getSharedObjectIdHSeVr_g$expo_modules_core_debug()));
            javaScriptObjectLock = (pair == null || (second = pair.getSecond()) == null) ? null : second.lock();
        }
        return javaScriptObjectLock;
    }

    public final JavaScriptWeakObject toWeakJavaScriptObjectOrNull$expo_modules_core_debug(SharedObject nativeObject) {
        JavaScriptWeakObject second;
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        synchronized (this) {
            Pair<SharedObject, JavaScriptWeakObject> pair = this.pairs.get(SharedObjectId.m466boximpl(nativeObject.m464getSharedObjectIdHSeVr_g$expo_modules_core_debug()));
            second = pair != null ? pair.getSecond() : null;
        }
        return second;
    }

    /* JADX INFO: renamed from: ensureWasNotRelease-tuC-2VU, reason: not valid java name */
    private final int m477ensureWasNotReleasetuC2VU(int $this$ensureWasNotRelease_u2dtuC_u2d2VU) throws UsingReleasedSharedObjectException {
        if (!this.pairs.containsKey(SharedObjectId.m466boximpl($this$ensureWasNotRelease_u2dtuC_u2d2VU)) && $this$ensureWasNotRelease_u2dtuC_u2d2VU != 0 && $this$ensureWasNotRelease_u2dtuC_u2d2VU < this.currentId) {
            throw new UsingReleasedSharedObjectException();
        }
        return $this$ensureWasNotRelease_u2dtuC_u2d2VU;
    }
}
