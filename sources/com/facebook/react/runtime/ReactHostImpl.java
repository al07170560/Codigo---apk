package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatDelegate;
import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.MemoryPressureRouter;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.devsupport.DefaultDevSupportManagerFactory;
import com.facebook.react.devsupport.DevMenuConfiguration;
import com.facebook.react.devsupport.DevServerHelper;
import com.facebook.react.devsupport.DevSupportManagerBase;
import com.facebook.react.devsupport.DevSupportManagerFactory;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.InspectorNetworkHelper;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.devsupport.interfaces.BundleLoadCallback;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.interfaces.TaskInterface;
import com.facebook.react.interfaces.fabric.ReactSurface;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.packagerconnection.PackagerConnectionSettings;
import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import com.facebook.react.runtime.internal.bolts.TaskCompletionSource;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.BlackHoleEventDispatcher;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ReactHostImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0003\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u0090\u00022\u00020\u0001:\u0004\u008f\u0002\u0090\u0002BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011B=\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0013J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LH\u0016J\u001b\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010O\u001a\u00020 H\u0000¢\u0006\u0002\bPJ\u001b\u0010Q\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010O\u001a\u00020 H\u0000¢\u0006\u0002\bRJ\u001b\u0010S\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010O\u001a\u00020 H\u0000¢\u0006\u0002\bTJ\u001c\u0010U\u001a\u00020=2\b\u0010*\u001a\u0004\u0018\u00010,2\b\u0010V\u001a\u0004\u0018\u000107H\u0017J\u0012\u0010U\u001a\u00020=2\b\u0010*\u001a\u0004\u0018\u00010,H\u0017J\u0012\u0010W\u001a\u00020=2\b\u0010*\u001a\u0004\u0018\u00010,H\u0017J\u0012\u0010X\u001a\u00020=2\b\u0010*\u001a\u0004\u0018\u00010,H\u0017J\b\u0010X\u001a\u00020=H\u0017J\b\u0010Y\u001a\u00020=H\u0017J\u0012\u0010Y\u001a\u00020=2\b\u0010*\u001a\u0004\u0018\u00010,H\u0017J\u0010\u0010Z\u001a\u00020=2\u0006\u0010[\u001a\u00020\fH\u0002J\"\u0010`\u001a\u00020a2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010b\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010eH\u0016J\b\u0010i\u001a\u00020\fH\u0017J\u0010\u0010n\u001a\u00020=2\u0006\u0010o\u001a\u00020:H\u0016J\u0010\u0010p\u001a\u00020=2\u0006\u0010o\u001a\u00020:H\u0016J\u0010\u0010q\u001a\u00020=2\u0006\u0010r\u001a\u00020sH\u0016J\u0016\u0010t\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010u\u001a\u00020cH\u0016J\u0012\u0010v\u001a\u00020=2\b\u0010w\u001a\u0004\u0018\u00010cH\u0003J\u0018\u0010|\u001a\u00020=2\u0006\u0010}\u001a\u00020c2\u0006\u0010o\u001a\u00020~H\u0003J\u0011\u0010\u007f\u001a\u00020=2\u0007\u0010\u0080\u0001\u001a\u00020cH\u0003J\u001d\u0010\u0081\u0001\u001a\u0004\u0018\u00010c2\u0007\u0010\u0082\u0001\u001a\u00020c2\u0007\u0010\u0083\u0001\u001a\u00020)H\u0003JR\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010u\u001a\u00020c2\u0011\u0010\u0085\u0001\u001a\f\u0018\u00010\u0086\u0001j\u0005\u0018\u0001`\u0087\u00012&\u0010\u0088\u0001\u001a!\u0012\u0016\u0012\u00140\f¢\u0006\u000f\b\u008a\u0001\u0012\n\b\u008b\u0001\u0012\u0005\b\b(\u008c\u0001\u0012\u0004\u0012\u00020=0\u0089\u0001H\u0016J*\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010u\u001a\u00020c2\u0011\u0010\u0085\u0001\u001a\f\u0018\u00010\u0086\u0001j\u0005\u0018\u0001`\u0087\u0001H\u0016J\u0011\u0010\u008d\u0001\u001a\u0002052\u0006\u0010%\u001a\u00020$H\u0002J,\u0010\u009d\u0001\u001a\u00020\f\"\n\b\u0000\u0010\u009e\u0001*\u00030\u009f\u00012\u000f\u0010 \u0001\u001a\n\u0012\u0005\u0012\u0003H\u009e\u00010¡\u0001H\u0000¢\u0006\u0003\b¢\u0001J2\u0010§\u0001\u001a\u0005\u0018\u0001H\u009e\u0001\"\n\b\u0000\u0010\u009e\u0001*\u00030\u009f\u00012\u000f\u0010 \u0001\u001a\n\u0012\u0005\u0012\u0003H\u009e\u00010¡\u0001H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001b\u0010§\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0007\u0010ª\u0001\u001a\u00020cH\u0000¢\u0006\u0003\b¨\u0001J/\u0010³\u0001\u001a\u00020=2\u0006\u0010*\u001a\u00020,2\u0007\u0010´\u0001\u001a\u00020)2\u0007\u0010µ\u0001\u001a\u00020)2\n\u0010¶\u0001\u001a\u0005\u0018\u00010·\u0001H\u0017J\u0012\u0010¸\u0001\u001a\u00020=2\u0007\u0010¹\u0001\u001a\u00020\fH\u0017J\u0013\u0010º\u0001\u001a\u00020=2\b\u0010»\u0001\u001a\u00030·\u0001H\u0017J\u0012\u0010¼\u0001\u001a\u00020=2\u0007\u0010½\u0001\u001a\u00020cH\u0017JH\u0010¼\u0001\u001a\u00020=2\u0007\u0010¾\u0001\u001a\u00020c2\u0006\u0010b\u001a\u00020c2,\u0010¿\u0001\u001a'\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020c0y\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020c0y0\u0089\u0001H\u0017J\u0011\u0010À\u0001\u001a\u00020=2\u0006\u0010\u0002\u001a\u00020\u0003H\u0017J\u001f\u0010È\u0001\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010É\u0001\u001a\u00030Ê\u0001H\u0000¢\u0006\u0003\bË\u0001J3\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020\f0#2\u0007\u0010Í\u0001\u001a\u00020)2\u0007\u0010Î\u0001\u001a\u00020c2\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Ð\u0001H\u0000¢\u0006\u0003\bÑ\u0001J\u001e\u0010Ò\u0001\u001a\u00020=2\r\u0010Ó\u0001\u001a\b0\u0086\u0001j\u0003`\u0087\u0001H\u0000¢\u0006\u0003\bÔ\u0001J2\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020\f0#2\u0006\u0010b\u001a\u00020c2\u0007\u0010Ö\u0001\u001a\u00020c2\n\u0010×\u0001\u001a\u0005\u0018\u00010Ø\u0001H\u0000¢\u0006\u0003\bÙ\u0001J\u0017\u0010Ú\u0001\u001a\u00020=2\u0006\u0010O\u001a\u00020 H\u0000¢\u0006\u0003\bÛ\u0001J\u0017\u0010Ü\u0001\u001a\u00020=2\u0006\u0010O\u001a\u00020 H\u0000¢\u0006\u0003\bÝ\u0001J\u0017\u0010Þ\u0001\u001a\u00020\f2\u0006\u0010O\u001a\u00020 H\u0000¢\u0006\u0003\bß\u0001J\u0017\u0010à\u0001\u001a\u00020\f2\u0006\u0010b\u001a\u00020cH\u0000¢\u0006\u0003\bá\u0001J\u0018\u0010â\u0001\u001a\u00020=2\r\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020=0<H\u0016J\u0018\u0010ä\u0001\u001a\u00020=2\r\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020=0<H\u0016J\u000f\u0010æ\u0001\u001a\b\u0012\u0004\u0012\u00020M0#H\u0003J\u0014\u0010ç\u0001\u001a\u00020=2\t\u0010è\u0001\u001a\u0004\u0018\u00010]H\u0003J(\u0010é\u0001\u001a\u00020=2\u0007\u0010ê\u0001\u001a\u00020c2\u0006\u0010w\u001a\u00020c2\f\b\u0002\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u0001H\u0002JJ\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020\f0#2\u0007\u0010ê\u0001\u001a\u00020c2\t\b\u0002\u0010î\u0001\u001a\u00020\t2%\u0010ï\u0001\u001a \u0012\u0015\u0012\u00130$¢\u0006\u000e\b\u008a\u0001\u0012\t\b\u008b\u0001\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020=0\u0089\u0001H\u0002JJ\u0010ð\u0001\u001a\b\u0012\u0004\u0012\u00020M0#2\u0007\u0010ê\u0001\u001a\u00020c2\t\b\u0002\u0010î\u0001\u001a\u00020\t2%\u0010ï\u0001\u001a \u0012\u0015\u0012\u00130$¢\u0006\u000e\b\u008a\u0001\u0012\t\b\u008b\u0001\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020=0\u0089\u0001H\u0002J\u000f\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u000f\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020$0#H\u0003J!\u0010ó\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\u0007\u0010ô\u0001\u001a\u00020)2\u0007\u0010õ\u0001\u001a\u00020)H\u0003J\u000f\u0010ö\u0001\u001a\b\u0012\u0004\u0012\u00020$0#H\u0003J\u0010\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010#H\u0002J\u001a\u0010ü\u0001\u001a\u00020=2\u0007\u0010ý\u0001\u001a\u00020c2\u0006\u0010%\u001a\u00020$H\u0002J\u001a\u0010þ\u0001\u001a\u00020=2\u0007\u0010ý\u0001\u001a\u00020c2\u0006\u0010%\u001a\u00020$H\u0002Jb\u0010\u0080\u0002\u001aA\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020$0#¢\u0006\u000f\b\u008a\u0001\u0012\n\b\u008b\u0001\u0012\u0005\b\b(\u0082\u0002\u0012\u0016\u0012\u00140c¢\u0006\u000f\b\u008a\u0001\u0012\n\b\u008b\u0001\u0012\u0005\b\b(\u0083\u0002\u0012\u0006\u0012\u0004\u0018\u00010$0\u0081\u00022\u0007\u0010\u0084\u0002\u001a\u00020c2\u0007\u0010ý\u0001\u001a\u00020c2\u0006\u0010u\u001a\u00020cH\u0002J\u0017\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010u\u001a\u00020cH\u0003J*\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020M0#2\u0006\u0010u\u001a\u00020c2\u0011\u0010\u0085\u0001\u001a\f\u0018\u00010\u0086\u0001j\u0005\u0018\u0001`\u0087\u0001H\u0003J\u0011\u0010\u0088\u0002\u001a\u0004\u0018\u00010?H\u0000¢\u0006\u0003\b\u0089\u0002J\t\u0010\u008a\u0002\u001a\u00020?H\u0002J\t\u0010\u008b\u0002\u001a\u00020=H\u0002J\u0019\u0010\u008c\u0002\u001a\u00020=2\b\u0010%\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0003\b\u008d\u0002J\t\u0010\u008e\u0002\u001a\u00020=H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010-\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010, /*\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010.0.0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020:09X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<09X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\u00020H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0016\u0010\\\u001a\u0004\u0018\u00010]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010f\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0016\u0010j\u001a\u0004\u0018\u00010k8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\"\u0010x\u001a\u0010\u0012\u0004\u0012\u00020c\u0012\u0006\u0012\u0004\u0018\u00010c0y8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R-\u0010\u008e\u0001\u001a\u0004\u0018\u00010,2\b\u0010*\u001a\u0004\u0018\u00010,8@@BX\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u0004\u0018\u00010,8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0096\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001a\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010¤\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010«\u0001\u001a\u0005\u0018\u00010¬\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010¯\u0001\u001a\u0005\u0018\u00010°\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u001a\u0010Á\u0001\u001a\u0005\u0018\u00010Â\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u0017\u0010Å\u0001\u001a\u0002078@X\u0080\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010å\u0001\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010÷\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010#8BX\u0082\u0004¢\u0006\b\u001a\u0006\bø\u0001\u0010ù\u0001R\u001d\u0010ú\u0001\u001a\b\u0012\u0004\u0012\u00020\f0#8BX\u0082\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010ù\u0001R\u001b\u0010ÿ\u0001\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0086\u0002\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0091\u0002"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Lcom/facebook/react/ReactHost;", "context", "Landroid/content/Context;", "reactHostDelegate", "Lcom/facebook/react/runtime/ReactHostDelegate;", "componentFactory", "Lcom/facebook/react/fabric/ComponentFactory;", "bgExecutor", "Ljava/util/concurrent/Executor;", "uiExecutor", "allowPackagerServerAccess", "", "useDevSupport", "devSupportManagerFactory", "Lcom/facebook/react/devsupport/DevSupportManagerFactory;", "<init>", "(Landroid/content/Context;Lcom/facebook/react/runtime/ReactHostDelegate;Lcom/facebook/react/fabric/ComponentFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZLcom/facebook/react/devsupport/DevSupportManagerFactory;)V", "delegate", "(Landroid/content/Context;Lcom/facebook/react/runtime/ReactHostDelegate;Lcom/facebook/react/fabric/ComponentFactory;ZZLcom/facebook/react/devsupport/DevSupportManagerFactory;)V", "reactHostImplDevHelper", "Lcom/facebook/react/runtime/ReactHostImplDevHelper;", "devSupportManager", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "getDevSupportManager", "()Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "memoryPressureRouter", "Lcom/facebook/react/MemoryPressureRouter;", "getMemoryPressureRouter", "()Lcom/facebook/react/MemoryPressureRouter;", "attachedSurfaces", "", "Lcom/facebook/react/runtime/ReactSurfaceImpl;", "createReactInstanceTaskRef", "Lcom/facebook/react/runtime/BridgelessAtomicRef;", "Lcom/facebook/react/runtime/internal/bolts/Task;", "Lcom/facebook/react/runtime/ReactInstance;", "reactInstance", "bridgelessReactContextRef", "Lcom/facebook/react/runtime/BridgelessReactContext;", "id", "", "activity", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroid/app/Activity;", "lastUsedActivityRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "stateTracker", "Lcom/facebook/react/runtime/ReactHostStateTracker;", "reactLifecycleStateManager", "Lcom/facebook/react/runtime/ReactLifecycleStateManager;", "memoryPressureListener", "Lcom/facebook/react/bridge/MemoryPressureListener;", "defaultHardwareBackBtnHandler", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "reactInstanceEventListeners", "", "Lcom/facebook/react/ReactInstanceEventListener;", "beforeDestroyListeners", "Lkotlin/Function0;", "", "reactHostInspectorTarget", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "getReactHostInspectorTarget$ReactAndroid", "()Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "setReactHostInspectorTarget$ReactAndroid", "(Lcom/facebook/react/runtime/ReactHostInspectorTarget;)V", "frameTimingsObserver", "Lcom/facebook/react/devsupport/inspector/FrameTimingsObserver;", "hostInvalidated", "lifecycleState", "Lcom/facebook/react/common/LifecycleState;", "getLifecycleState", "()Lcom/facebook/react/common/LifecycleState;", ViewProps.START, "Lcom/facebook/react/interfaces/TaskInterface;", "Ljava/lang/Void;", "prerenderSurface", "surface", "prerenderSurface$ReactAndroid", "startSurface", "startSurface$ReactAndroid", "stopSurface", "stopSurface$ReactAndroid", "onHostResume", "defaultBackButtonImpl", "onHostLeaveHint", "onHostPause", "onHostDestroy", "maybeEnableDevSupport", ViewProps.ENABLED, "currentReactContext", "Lcom/facebook/react/bridge/ReactContext;", "getCurrentReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "createSurface", "Lcom/facebook/react/interfaces/fabric/ReactSurface;", "moduleName", "", "initialProps", "Landroid/os/Bundle;", "isInstanceInitialized", "isInstanceInitialized$ReactAndroid", "()Z", "onBackPressed", "reactQueueConfiguration", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "getReactQueueConfiguration", "()Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "addReactInstanceEventListener", "listener", "removeReactInstanceEventListener", "setDevMenuConfiguration", "config", "Lcom/facebook/react/devsupport/DevMenuConfiguration;", "reload", "reason", "setPausedInDebuggerMessage", "message", "hostMetadata", "", "getHostMetadata", "()Ljava/util/Map;", "loadNetworkResource", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "setEmulatedMedia", "colorScheme", "captureScreenshot", "format", "quality", "destroy", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onDestroyFinished", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "instanceDestroyedSuccessfully", "createMemoryPressureListener", "currentActivity", "getCurrentActivity$ReactAndroid", "()Landroid/app/Activity;", "setCurrentActivity", "(Landroid/app/Activity;)V", "lastUsedActivity", "getLastUsedActivity$ReactAndroid", "eventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "getEventDispatcher$ReactAndroid", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "uiManager", "Lcom/facebook/react/fabric/FabricUIManager;", "getUiManager$ReactAndroid", "()Lcom/facebook/react/fabric/FabricUIManager;", "hasNativeModule", "T", "Lcom/facebook/react/bridge/NativeModule;", "nativeModuleInterface", "Ljava/lang/Class;", "hasNativeModule$ReactAndroid", "nativeModules", "", "getNativeModules$ReactAndroid", "()Ljava/util/Collection;", "getNativeModule", "getNativeModule$ReactAndroid", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "nativeModuleName", "runtimeExecutor", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getRuntimeExecutor$ReactAndroid", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "jsCallInvokerHolder", "Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "getJsCallInvokerHolder$ReactAndroid", "()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "onActivityResult", "requestCode", "resultCode", UriUtil.DATA_SCHEME, "Landroid/content/Intent;", "onWindowFocusChange", "hasFocus", "onNewIntent", "intent", "setBundleSource", "filePath", "debugServerHost", "queryMapper", "onConfigurationChanged", "javaScriptContextHolder", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "getJavaScriptContextHolder$ReactAndroid", "()Lcom/facebook/react/bridge/JavaScriptContextHolder;", "defaultBackButtonHandler", "getDefaultBackButtonHandler$ReactAndroid", "()Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "loadBundle", "bundleLoader", "Lcom/facebook/react/bridge/JSBundleLoader;", "loadBundle$ReactAndroid", "registerSegment", "segmentId", "path", "callback", "Lcom/facebook/react/bridge/Callback;", "registerSegment$ReactAndroid", "handleHostException", "e", "handleHostException$ReactAndroid", "callFunctionOnModule", "methodName", "args", "Lcom/facebook/react/bridge/NativeArray;", "callFunctionOnModule$ReactAndroid", "attachSurface", "attachSurface$ReactAndroid", "detachSurface", "detachSurface$ReactAndroid", "isSurfaceAttached", "isSurfaceAttached$ReactAndroid", "isSurfaceWithModuleNameAttached", "isSurfaceWithModuleNameAttached$ReactAndroid", "addBeforeDestroyListener", "onBeforeDestroy", "removeBeforeDestroyListener", "startTask", "getOrCreateStartTask", "moveToHostDestroy", "currentContext", "raiseSoftException", "callingMethod", "throwable", "", "callWithExistingReactInstance", "executor", "runnable", "callAfterGetOrCreateReactInstance", "getOrCreateReactInstance", "waitThenCallGetOrCreateReactInstanceTask", "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "tryNum", "maxTries", "getOrCreateReactInstanceTask", "jsBundleLoader", "getJsBundleLoader", "()Lcom/facebook/react/runtime/internal/bolts/Task;", "isMetroRunning", "loadJSBundleFromMetro", "stopAttachedSurfaces", "method", "startAttachedSurfaces", "reloadTask", "createReactInstanceUnwrapper", "Lkotlin/Function2;", "task", "stage", "tag", "getOrCreateReloadTask", "destroyTask", "getOrCreateDestroyTask", "getOrCreateReactHostInspectorTarget", "getOrCreateReactHostInspectorTarget$ReactAndroid", "createReactHostInspectorTarget", "destroyReactHostInspectorTarget", "unregisterInstanceFromInspector", "unregisterInstanceFromInspector$ReactAndroid", "invalidate", "CreationResult", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactHostImpl implements ReactHost {
    private static final int BRIDGELESS_MARKER_INSTANCE_KEY = 1;
    private static final String TAG = "ReactHost";
    private final AtomicReference<Activity> activity;
    private final boolean allowPackagerServerAccess;
    private final Set<ReactSurfaceImpl> attachedSurfaces;
    private final List<Function0<Unit>> beforeDestroyListeners;
    private final Executor bgExecutor;
    private final BridgelessAtomicRef<BridgelessReactContext> bridgelessReactContextRef;
    private final ComponentFactory componentFactory;
    private final Context context;
    private final BridgelessAtomicRef<Task<ReactInstance>> createReactInstanceTaskRef;
    private DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler;
    private Task<Void> destroyTask;
    private final DevSupportManager devSupportManager;
    private FrameTimingsObserver frameTimingsObserver;
    private volatile boolean hostInvalidated;
    private final int id;
    private final AtomicReference<WeakReference<Activity>> lastUsedActivityRef;
    private MemoryPressureListener memoryPressureListener;
    private final MemoryPressureRouter memoryPressureRouter;
    private final ReactHostDelegate reactHostDelegate;
    private final ReactHostImplDevHelper reactHostImplDevHelper;
    private ReactHostInspectorTarget reactHostInspectorTarget;
    private ReactInstance reactInstance;
    private final List<ReactInstanceEventListener> reactInstanceEventListeners;
    private final ReactLifecycleStateManager reactLifecycleStateManager;
    private Task<ReactInstance> reloadTask;
    private Task<Void> startTask;
    private final ReactHostStateTracker stateTracker;
    private final Executor uiExecutor;
    private final boolean useDevSupport;
    private static final Companion Companion = new Companion(null);
    private static final AtomicInteger counter = new AtomicInteger(0);

    /* JADX INFO: compiled from: ReactHostImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLED_IN_BACKGROUND_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TracingState.ENABLED_IN_CDP_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactHostImpl(Context context, ReactHostDelegate delegate, ComponentFactory componentFactory, boolean z, boolean z2) {
        this(context, delegate, componentFactory, z, z2, (DevSupportManagerFactory) null, 32, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
    }

    public ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor bgExecutor, Executor uiExecutor, boolean allowPackagerServerAccess, boolean useDevSupport, DevSupportManagerFactory devSupportManagerFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reactHostDelegate, "reactHostDelegate");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(bgExecutor, "bgExecutor");
        Intrinsics.checkNotNullParameter(uiExecutor, "uiExecutor");
        this.context = context;
        this.reactHostDelegate = reactHostDelegate;
        this.componentFactory = componentFactory;
        this.bgExecutor = bgExecutor;
        this.uiExecutor = uiExecutor;
        this.allowPackagerServerAccess = allowPackagerServerAccess;
        this.useDevSupport = useDevSupport;
        this.reactHostImplDevHelper = new ReactHostImplDevHelper(this);
        DevSupportManagerFactory defaultDevSupportManagerFactory = devSupportManagerFactory == null ? new DefaultDevSupportManagerFactory() : devSupportManagerFactory;
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        DevSupportManager devSupportManager = DevSupportManagerFactory.create$default(defaultDevSupportManagerFactory, applicationContext, this.reactHostImplDevHelper, this.reactHostDelegate.getJsMainModulePath(), false, null, null, 0, null, null, null, null, this.useDevSupport, 2040, null);
        if (devSupportManager instanceof DevSupportManagerBase) {
            ((DevSupportManagerBase) devSupportManager).setTracingStateProvider$ReactAndroid(this.reactHostImplDevHelper);
        }
        this.devSupportManager = devSupportManager;
        this.memoryPressureRouter = new MemoryPressureRouter(this.context);
        this.attachedSurfaces = new HashSet();
        this.createReactInstanceTaskRef = new BridgelessAtomicRef<>(Task.INSTANCE.forResult(null));
        this.bridgelessReactContextRef = new BridgelessAtomicRef<>(null, 1, null);
        this.id = counter.getAndIncrement();
        this.activity = new AtomicReference<>();
        this.lastUsedActivityRef = new AtomicReference<>(new WeakReference(null));
        this.stateTracker = new ReactHostStateTracker(this.id);
        this.reactLifecycleStateManager = new ReactLifecycleStateManager(this.stateTracker);
        this.reactInstanceEventListeners = new CopyOnWriteArrayList();
        this.beforeDestroyListeners = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor executor, Executor executor2, boolean z, boolean z2, DevSupportManagerFactory devSupportManagerFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Executor executor3;
        if ((i & 8) != 0) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            executor3 = executorServiceNewSingleThreadExecutor;
        } else {
            executor3 = executor;
        }
        this(context, reactHostDelegate, componentFactory, executor3, (i & 16) != 0 ? Task.UI_THREAD_EXECUTOR : executor2, z, z2, (i & 128) != 0 ? null : devSupportManagerFactory);
    }

    @Override // com.facebook.react.ReactHost
    public DevSupportManager getDevSupportManager() {
        return this.devSupportManager;
    }

    @Override // com.facebook.react.ReactHost
    public MemoryPressureRouter getMemoryPressureRouter() {
        return this.memoryPressureRouter;
    }

    /* JADX INFO: renamed from: getReactHostInspectorTarget$ReactAndroid, reason: from getter */
    public final ReactHostInspectorTarget getReactHostInspectorTarget() {
        return this.reactHostInspectorTarget;
    }

    public final void setReactHostInspectorTarget$ReactAndroid(ReactHostInspectorTarget reactHostInspectorTarget) {
        this.reactHostInspectorTarget = reactHostInspectorTarget;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, boolean z, boolean z2, DevSupportManagerFactory devSupportManagerFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        DevSupportManagerFactory devSupportManagerFactory2;
        if ((i & 32) == 0) {
            devSupportManagerFactory2 = devSupportManagerFactory;
        } else {
            devSupportManagerFactory2 = null;
        }
        this(context, reactHostDelegate, componentFactory, z, z2, devSupportManagerFactory2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReactHostImpl(Context context, ReactHostDelegate delegate, ComponentFactory componentFactory, boolean allowPackagerServerAccess, boolean useDevSupport, DevSupportManagerFactory devSupportManagerFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(context, delegate, componentFactory, executorServiceNewSingleThreadExecutor, Task.UI_THREAD_EXECUTOR, allowPackagerServerAccess, useDevSupport, devSupportManagerFactory);
    }

    @Override // com.facebook.react.ReactHost
    public LifecycleState getLifecycleState() {
        return this.reactLifecycleStateManager.getState();
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> start() {
        return Task.INSTANCE.call(new Callable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda44
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.getOrCreateStartTask();
            }
        }, this.bgExecutor);
    }

    public final TaskInterface<Void> prerenderSurface$ReactAndroid(final ReactSurfaceImpl surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        final String method = "prerenderSurface(surfaceId = " + surface.getSurfaceID() + ")";
        this.stateTracker.enterState(method, "Schedule");
        attachSurface$ReactAndroid(surface);
        return callAfterGetOrCreateReactInstance(method, this.bgExecutor, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.prerenderSurface$lambda$2(this.f$0, method, surface, (ReactInstance) obj);
            }
        });
    }

    static final Unit prerenderSurface$lambda$2(ReactHostImpl this$0, String $method, ReactSurfaceImpl $surface, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        this$0.stateTracker.enterState($method, "Execute");
        reactInstance.prerenderSurface($surface);
        return Unit.INSTANCE;
    }

    public final TaskInterface<Void> startSurface$ReactAndroid(final ReactSurfaceImpl surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        final String method = "startSurface(surfaceId = " + surface.getSurfaceID() + ")";
        this.stateTracker.enterState(method, "Schedule");
        attachSurface$ReactAndroid(surface);
        return callAfterGetOrCreateReactInstance(method, this.bgExecutor, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.startSurface$lambda$3(this.f$0, method, surface, (ReactInstance) obj);
            }
        });
    }

    static final Unit startSurface$lambda$3(ReactHostImpl this$0, String $method, ReactSurfaceImpl $surface, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        this$0.stateTracker.enterState($method, "Execute");
        reactInstance.startSurface($surface);
        return Unit.INSTANCE;
    }

    public final TaskInterface<Void> stopSurface$ReactAndroid(final ReactSurfaceImpl surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        final String method = "stopSurface(surfaceId = " + surface.getSurfaceID() + ")";
        this.stateTracker.enterState(method, "Schedule");
        detachSurface$ReactAndroid(surface);
        return callWithExistingReactInstance(method, this.bgExecutor, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.stopSurface$lambda$4(this.f$0, method, surface, (ReactInstance) obj);
            }
        }).makeVoid();
    }

    static final Unit stopSurface$lambda$4(ReactHostImpl this$0, String $method, ReactSurfaceImpl $surface, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        this$0.stateTracker.enterState($method, "Execute");
        reactInstance.stopSurface($surface);
        return Unit.INSTANCE;
    }

    @Override // com.facebook.react.ReactHost
    public void onHostResume(Activity activity, DefaultHardwareBackBtnHandler defaultBackButtonImpl) {
        this.defaultHardwareBackBtnHandler = defaultBackButtonImpl;
        onHostResume(activity);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostResume(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostResume(activity)", null, 2, null);
        setCurrentActivity(activity);
        FrameTimingsObserver frameTimingsObserver = this.frameTimingsObserver;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.setCurrentWindow(activity != null ? activity.getWindow() : null);
        }
        maybeEnableDevSupport(true);
        this.reactLifecycleStateManager.moveToOnHostResume(getCurrentReactContext(), activity);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostLeaveHint(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onUserLeaveHint(activity)", null, 2, null);
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onUserLeaveHint(activity);
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onHostPause(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostPause(activity)", null, 2, null);
        Activity currentActivity = getCurrentActivity$ReactAndroid();
        if (currentActivity != null) {
            boolean isSameActivity = activity == currentActivity;
            if (!isSameActivity) {
                String currentActivityClass = currentActivity.getClass().getSimpleName();
                String activityClass = activity == null ? "null" : activity.getClass().getSimpleName();
                String isNotSameActivityMessage = "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + currentActivityClass + " Paused activity: " + activityClass;
                if (ReactNativeFeatureFlags.skipActivityIdentityAssertionOnHostPause()) {
                    FLog.w(TAG, "onHostPause(activity)", isNotSameActivityMessage);
                } else {
                    Assertions.assertCondition(isSameActivity, isNotSameActivityMessage);
                }
            }
        }
        maybeEnableDevSupport(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.moveToOnHostPause(getCurrentReactContext(), currentActivity);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostPause() {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostPause()", null, 2, null);
        maybeEnableDevSupport(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.moveToOnHostPause(getCurrentReactContext(), getCurrentActivity$ReactAndroid());
    }

    @Override // com.facebook.react.ReactHost
    public void onHostDestroy() {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostDestroy()", null, 2, null);
        maybeEnableDevSupport(false);
        moveToHostDestroy(getCurrentReactContext());
    }

    @Override // com.facebook.react.ReactHost
    public void onHostDestroy(Activity activity) {
        ReactHostStateTracker.enterState$default(this.stateTracker, "onHostDestroy(activity)", null, 2, null);
        Activity currentActivity = getCurrentActivity$ReactAndroid();
        if (currentActivity == activity) {
            maybeEnableDevSupport(false);
            moveToHostDestroy(getCurrentReactContext());
        }
    }

    private final void maybeEnableDevSupport(boolean enabled) {
        if (this.useDevSupport) {
            getDevSupportManager().setDevSupportEnabled(enabled);
        }
    }

    @Override // com.facebook.react.ReactHost
    public ReactContext getCurrentReactContext() {
        return this.bridgelessReactContextRef.getNullable();
    }

    @Override // com.facebook.react.ReactHost
    public ReactSurface createSurface(Context context, String moduleName, Bundle initialProps) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        ReactSurfaceImpl surface = new ReactSurfaceImpl(context, moduleName, initialProps);
        ReactSurfaceView surfaceView = new ReactSurfaceView(context, surface);
        surfaceView.setShouldLogContentAppeared(true);
        surface.attachView(surfaceView);
        surface.attach(this);
        return surface;
    }

    public final boolean isInstanceInitialized$ReactAndroid() {
        return this.reactInstance != null;
    }

    @Override // com.facebook.react.ReactHost
    public boolean onBackPressed() {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance == null || (deviceEventManagerModule = (DeviceEventManagerModule) reactInstance.getNativeModule(DeviceEventManagerModule.class)) == null) {
            return false;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
        return true;
    }

    @Override // com.facebook.react.ReactHost
    public ReactQueueConfiguration getReactQueueConfiguration() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getReactQueueConfiguration();
        }
        return null;
    }

    @Override // com.facebook.react.ReactHost
    public void addReactInstanceEventListener(ReactInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.reactInstanceEventListeners.add(listener);
    }

    @Override // com.facebook.react.ReactHost
    public void removeReactInstanceEventListener(ReactInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.reactInstanceEventListeners.remove(listener);
    }

    @Override // com.facebook.react.ReactHost
    public void setDevMenuConfiguration(DevMenuConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        getDevSupportManager().setDevMenuEnabled(config.getDevMenuEnabled());
        getDevSupportManager().setShakeGestureEnabled(config.getShakeGestureEnabled());
        getDevSupportManager().setKeyboardShortcutsEnabled(config.getKeyboardShortcutsEnabled());
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> reload(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return Task.INSTANCE.call(new Callable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.reload$lambda$8(this.f$0, reason);
            }
        }, this.bgExecutor);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    static final Task reload$lambda$8(final ReactHostImpl this$0, final String $reason) {
        Task<ReactInstance> orCreateReloadTask;
        Task<Void> task = this$0.destroyTask;
        if (task != null) {
            this$0.stateTracker.enterState("reload()", "Waiting for destroy to finish, before reloading React Native.");
            orCreateReloadTask = task.continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda27
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.reload$lambda$8$lambda$6$lambda$5(this.f$0, $reason, task2);
                }
            }, this$0.bgExecutor);
            if (orCreateReloadTask == null) {
                orCreateReloadTask = this$0.getOrCreateReloadTask($reason);
            }
        } else {
            orCreateReloadTask = this$0.getOrCreateReloadTask($reason);
        }
        return orCreateReloadTask.makeVoid().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda28
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.reload$lambda$8$lambda$7(this.f$0, task2);
            }
        }, this$0.bgExecutor);
    }

    static final Task reload$lambda$8$lambda$6$lambda$5(ReactHostImpl this$0, String $reason, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.getOrCreateReloadTask($reason);
    }

    static final Task reload$lambda$8$lambda$7(ReactHostImpl this$0, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isFaulted()) {
            Exception ex = task.getError();
            if (ex == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (this$0.useDevSupport) {
                this$0.getDevSupportManager().handleException(ex);
            } else {
                this$0.reactHostDelegate.handleInstanceException(ex);
            }
            return this$0.getOrCreateDestroyTask("Reload failed", ex);
        }
        return task;
    }

    private final void setPausedInDebuggerMessage(String message) {
        if (message == null) {
            getDevSupportManager().hidePausedInDebuggerOverlay();
        } else {
            getDevSupportManager().showPausedInDebuggerOverlay(message, new DevSupportManager.PausedInDebuggerOverlayCommandListener() { // from class: com.facebook.react.runtime.ReactHostImpl.setPausedInDebuggerMessage.1
                @Override // com.facebook.react.devsupport.interfaces.DevSupportManager.PausedInDebuggerOverlayCommandListener
                public void onResume() {
                    UiThreadUtil.assertOnUiThread();
                    ReactHostInspectorTarget reactHostInspectorTarget = ReactHostImpl.this.getReactHostInspectorTarget();
                    if (reactHostInspectorTarget != null) {
                        reactHostInspectorTarget.sendDebuggerResumeCommand();
                    }
                }
            });
        }
    }

    private final Map<String, String> getHostMetadata() {
        return AndroidInfoHelpers.getInspectorHostMetadata(this.context);
    }

    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        InspectorNetworkHelper.loadNetworkResource(url, listener);
    }

    private final void setEmulatedMedia(final String colorScheme) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda46
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.setEmulatedMedia$lambda$9(colorScheme);
            }
        });
    }

    static final void setEmulatedMedia$lambda$9(String $colorScheme) {
        int mode;
        if (Intrinsics.areEqual($colorScheme, "dark")) {
            mode = 2;
        } else {
            mode = Intrinsics.areEqual($colorScheme, "light") ? 1 : -1;
        }
        AppCompatDelegate.setDefaultNightMode(mode);
    }

    private final String captureScreenshot(String format, int quality) {
        Window window;
        Bitmap.CompressFormat compressFormat;
        Activity activity = getCurrentActivity$ReactAndroid();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        View decorView = window.getDecorView().getRootView();
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap.Config config$iv = Bitmap.Config.ARGB_8888;
        Bitmap bitmap = Bitmap.createBitmap(width, height, config$iv);
        Intrinsics.checkExpressionValueIsNotNull(bitmap, "Bitmap.createBitmap(width, height, config)");
        Canvas canvas = new Canvas(bitmap);
        decorView.draw(canvas);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        if (Intrinsics.areEqual(format, "jpeg")) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else if (Intrinsics.areEqual(format, "webp")) {
            if (Build.VERSION.SDK_INT >= 30) {
                compressFormat = Bitmap.CompressFormat.WEBP_LOSSY;
            } else {
                compressFormat = Bitmap.CompressFormat.WEBP;
            }
        } else {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        boolean z = false;
        if (quality >= 0 && quality < 101) {
            z = true;
        }
        int compressQuality = z ? quality : 80;
        bitmap.compress(compressFormat, compressQuality, outputStream);
        bitmap.recycle();
        byte[] bytes = outputStream.toByteArray();
        return Base64.encodeToString(bytes, 2);
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> destroy(String reason, Exception ex, final Function1<? super Boolean, Unit> onDestroyFinished) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(onDestroyFinished, "onDestroyFinished");
        TaskInterface<Void> taskInterfaceDestroy = destroy(reason, ex);
        Intrinsics.checkNotNull(taskInterfaceDestroy, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<java.lang.Void>");
        Task destroyTask = (Task) taskInterfaceDestroy;
        return Task.continueWith$default(destroyTask, new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda22
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.destroy$lambda$10(onDestroyFinished, task);
            }
        }, null, 2, null);
    }

    static final Void destroy$lambda$10(Function1 $onDestroyFinished, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        boolean instanceDestroyedSuccessfully = task.isCompleted() && !task.isFaulted();
        $onDestroyFinished.invoke(Boolean.valueOf(instanceDestroyedSuccessfully));
        return null;
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> destroy(final String reason, final Exception ex) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return Task.INSTANCE.call(new Callable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda42
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.destroy$lambda$12(this.f$0, reason, ex);
            }
        }, this.bgExecutor);
    }

    static final Task destroy$lambda$12(final ReactHostImpl this$0, final String $reason, final Exception $ex) {
        Task<ReactInstance> task = this$0.reloadTask;
        if (task != null) {
            this$0.stateTracker.enterState("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
            return task.continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda39
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.destroy$lambda$12$lambda$11(this.f$0, $reason, $ex, task2);
                }
            }, this$0.bgExecutor);
        }
        return this$0.getOrCreateDestroyTask($reason, $ex);
    }

    static final Task destroy$lambda$12$lambda$11(ReactHostImpl this$0, String $reason, Exception $ex, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.getOrCreateDestroyTask($reason, $ex);
    }

    private final MemoryPressureListener createMemoryPressureListener(ReactInstance reactInstance) {
        final WeakReference weakReactInstance = new WeakReference(reactInstance);
        return new MemoryPressureListener() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda26
            @Override // com.facebook.react.bridge.MemoryPressureListener
            public final void handleMemoryPressure(int i) {
                this.f$0.bgExecutor.execute(new Runnable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda45
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReactHostImpl.createMemoryPressureListener$lambda$14$lambda$13(weakReference, i);
                    }
                });
            }
        };
    }

    static final void createMemoryPressureListener$lambda$14$lambda$13(WeakReference $weakReactInstance, int $level) {
        ReactInstance strongReactInstance = (ReactInstance) $weakReactInstance.get();
        if (strongReactInstance != null) {
            strongReactInstance.handleMemoryPressure($level);
        }
    }

    public final Activity getCurrentActivity$ReactAndroid() {
        return this.activity.get();
    }

    private final void setCurrentActivity(Activity activity) {
        this.activity.set(activity);
        if (activity != null) {
            this.lastUsedActivityRef.set(new WeakReference<>(activity));
        }
    }

    public final Activity getLastUsedActivity$ReactAndroid() {
        WeakReference<Activity> weakReference = this.lastUsedActivityRef.get();
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final EventDispatcher getEventDispatcher$ReactAndroid() {
        EventDispatcher eventDispatcher;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (eventDispatcher = reactInstance.getEventDispatcher()) == null) ? BlackHoleEventDispatcher.INSTANCE : eventDispatcher;
    }

    public final FabricUIManager getUiManager$ReactAndroid() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getFabricUIManager();
        }
        return null;
    }

    public final <T extends NativeModule> boolean hasNativeModule$ReactAndroid(Class<T> nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.hasNativeModule(nativeModuleInterface);
        }
        return false;
    }

    public final Collection<NativeModule> getNativeModules$ReactAndroid() {
        Collection<NativeModule> nativeModules;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (nativeModules = reactInstance.getNativeModules()) == null) ? CollectionsKt.emptyList() : nativeModules;
    }

    public final <T extends NativeModule> T getNativeModule$ReactAndroid(Class<T> nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        if (!ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE && Intrinsics.areEqual(nativeModuleInterface, UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose(TAG, new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return (T) reactInstance.getNativeModule(nativeModuleInterface);
        }
        return null;
    }

    public final NativeModule getNativeModule$ReactAndroid(String nativeModuleName) {
        Intrinsics.checkNotNullParameter(nativeModuleName, "nativeModuleName");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getNativeModule(nativeModuleName);
        }
        return null;
    }

    public final RuntimeExecutor getRuntimeExecutor$ReactAndroid() {
        ReactInstance $this$_get_runtimeExecutor__u24lambda_u2415 = this.reactInstance;
        if ($this$_get_runtimeExecutor__u24lambda_u2415 != null) {
            return $this$_get_runtimeExecutor__u24lambda_u2415.getBufferedRuntimeExecutor();
        }
        raiseSoftException$default(this, "getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null, 4, null);
        return null;
    }

    public final CallInvokerHolder getJsCallInvokerHolder$ReactAndroid() {
        ReactInstance $this$_get_jsCallInvokerHolder__u24lambda_u2416 = this.reactInstance;
        if ($this$_get_jsCallInvokerHolder__u24lambda_u2416 != null) {
            return $this$_get_jsCallInvokerHolder__u24lambda_u2416.getJSCallInvokerHolder();
        }
        raiseSoftException$default(this, "getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null, 4, null);
        return null;
    }

    @Override // com.facebook.react.ReactHost
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String method = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + requestCode + "\", resultCode = \"" + resultCode + "\", data = \"" + data + "\")";
        ReactContext currentContext = getCurrentReactContext();
        if (currentContext == null) {
            raiseSoftException$default(this, method, "Tried to access onActivityResult while context is not ready", null, 4, null);
        } else {
            currentContext.onActivityResult(activity, requestCode, resultCode, data);
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onWindowFocusChange(boolean hasFocus) {
        ReactContext currentContext = getCurrentReactContext();
        if (currentContext != null) {
            currentContext.onWindowFocusChange(hasFocus);
        } else {
            String method = "onWindowFocusChange(hasFocus = \"" + hasFocus + "\")";
            raiseSoftException$default(this, method, "Tried to access onWindowFocusChange while context is not ready", null, 4, null);
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        Intrinsics.checkNotNullParameter(intent, "intent");
        ReactContext currentContext = getCurrentReactContext();
        if (currentContext != null) {
            String action = intent.getAction();
            Uri uri = intent.getData();
            if (uri != null && ((Intrinsics.areEqual("android.intent.action.VIEW", action) || Intrinsics.areEqual("android.nfc.action.NDEF_DISCOVERED", action)) && (deviceEventManagerModule = (DeviceEventManagerModule) currentContext.getNativeModule(DeviceEventManagerModule.class)) != null)) {
                deviceEventManagerModule.emitNewIntentReceived(uri);
            }
            currentContext.onNewIntent(getCurrentActivity$ReactAndroid(), intent);
            return;
        }
        String method = "onNewIntent(intent = \"" + intent + "\")";
        raiseSoftException$default(this, method, "Tried to access onNewIntent while context is not ready", null, 4, null);
    }

    @Override // com.facebook.react.ReactHost
    public void setBundleSource(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        getDevSupportManager().setBundleFilePath(filePath);
        reload("Change bundle source");
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$setBundleSource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactHostImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.facebook.react.runtime.ReactHostImpl$setBundleSource$1", f = "ReactHostImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00711 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.Continuation<? super Unit>, Object> {
        final /* synthetic */ String $debugServerHost;
        final /* synthetic */ String $moduleName;
        final /* synthetic */ Function1<Map<String, String>, Map<String, String>> $queryMapper;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00711(Function1<? super Map<String, String>, ? extends Map<String, String>> function1, String str, String str2, kotlin.coroutines.Continuation<? super C00711> continuation) {
            super(2, continuation);
            this.$queryMapper = function1;
            this.$debugServerHost = str;
            this.$moduleName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<Unit> create(Object obj, kotlin.coroutines.Continuation<?> continuation) {
            return ReactHostImpl.this.new C00711(this.$queryMapper, this.$debugServerHost, this.$moduleName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super Unit> continuation) {
            return ((C00711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DevSupportManager devSupportManager = ReactHostImpl.this.getDevSupportManager();
                    Intrinsics.checkNotNull(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
                    ((DevSupportManagerBase) devSupportManager).getDevServerHelper().closePackagerConnection();
                    PackagerConnectionSettings packagerConnectionSettings = ((DevSupportManagerBase) ReactHostImpl.this.getDevSupportManager()).getDevSettings().getPackagerConnectionSettings();
                    packagerConnectionSettings.setPackagerOptionsUpdater(this.$queryMapper);
                    packagerConnectionSettings.setDebugServerHost(this.$debugServerHost);
                    ((DevSupportManagerBase) ReactHostImpl.this.getDevSupportManager()).setJsAppBundleName(this.$moduleName);
                    ReactHostImpl.this.reload("Changed bundle source");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.facebook.react.ReactHost
    public void setBundleSource(String debugServerHost, String moduleName, Function1<? super Map<String, String>, ? extends Map<String, String>> queryMapper) {
        Intrinsics.checkNotNullParameter(debugServerHost, "debugServerHost");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(queryMapper, "queryMapper");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new C00711(queryMapper, debugServerHost, moduleName, null), 3, null);
    }

    @Override // com.facebook.react.ReactHost
    public void onConfigurationChanged(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            if (ReactNativeFeatureFlags.enableFontScaleChangesUpdatingLayout()) {
                float previousFontScale = PixelUtil.toPixelFromSP(1.0d);
                DisplayMetricsHolder.initDisplayMetrics(currentReactContext);
                float newFontScale = PixelUtil.toPixelFromSP(1.0d);
                if (!(previousFontScale == newFontScale)) {
                    synchronized (this.attachedSurfaces) {
                        Iterable $this$forEach$iv = this.attachedSurfaces;
                        for (Object element$iv : $this$forEach$iv) {
                            ReactSurfaceImpl surface = (ReactSurfaceImpl) element$iv;
                            ReactSurfaceView view = surface.getView();
                            if (view != null) {
                                view.requestLayout();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            AppearanceModule appearanceModule = (AppearanceModule) currentReactContext.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(context);
            }
        }
    }

    public final JavaScriptContextHolder getJavaScriptContextHolder$ReactAndroid() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJavaScriptContextHolder();
        }
        return null;
    }

    public final DefaultHardwareBackBtnHandler getDefaultBackButtonHandler$ReactAndroid() {
        return new DefaultHardwareBackBtnHandler() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda23
            @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
            public final void invokeDefaultOnBackPressed() {
                ReactHostImpl._get_defaultBackButtonHandler_$lambda$19(this.f$0);
            }
        };
    }

    static final void _get_defaultBackButtonHandler_$lambda$19(ReactHostImpl this$0) {
        UiThreadUtil.assertOnUiThread();
        DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler = this$0.defaultHardwareBackBtnHandler;
        if (defaultHardwareBackBtnHandler != null) {
            defaultHardwareBackBtnHandler.invokeDefaultOnBackPressed();
        }
    }

    public final Task<Boolean> loadBundle$ReactAndroid(final JSBundleLoader bundleLoader) {
        Intrinsics.checkNotNullParameter(bundleLoader, "bundleLoader");
        final String method = "loadBundle()";
        this.stateTracker.enterState("loadBundle()", "Schedule");
        return callWithExistingReactInstance$default(this, "loadBundle()", null, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.loadBundle$lambda$20(this.f$0, method, bundleLoader, (ReactInstance) obj);
            }
        }, 2, null);
    }

    static final Unit loadBundle$lambda$20(ReactHostImpl this$0, String $method, JSBundleLoader $bundleLoader, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        this$0.stateTracker.enterState($method, "Execute");
        reactInstance.loadJSBundle($bundleLoader);
        return Unit.INSTANCE;
    }

    public final Task<Boolean> registerSegment$ReactAndroid(final int segmentId, final String path, final Callback callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        final String method = "registerSegment(segmentId = \"" + segmentId + "\", path = \"" + path + "\")";
        this.stateTracker.enterState(method, "Schedule");
        return callWithExistingReactInstance$default(this, method, null, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.registerSegment$lambda$21(this.f$0, method, segmentId, path, callback, (ReactInstance) obj);
            }
        }, 2, null);
    }

    static final Unit registerSegment$lambda$21(ReactHostImpl this$0, String $method, int $segmentId, String $path, Callback $callback, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        this$0.stateTracker.enterState($method, "Execute");
        reactInstance.registerSegment($segmentId, $path);
        if ($callback == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        $callback.invoke(new Object[0]);
        return Unit.INSTANCE;
    }

    public final void handleHostException$ReactAndroid(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String method = "handleHostException(message = \"" + e.getMessage() + "\")";
        ReactHostStateTracker.enterState$default(this.stateTracker, method, null, 2, null);
        if (this.useDevSupport) {
            getDevSupportManager().handleException(e);
        } else {
            this.reactHostDelegate.handleInstanceException(e);
        }
        destroy(method, e);
    }

    public final Task<Boolean> callFunctionOnModule$ReactAndroid(final String moduleName, final String methodName, final NativeArray args) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        String method = "callFunctionOnModule(\"" + moduleName + "\", \"" + methodName + "\")";
        return callWithExistingReactInstance$default(this, method, null, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.callFunctionOnModule$lambda$22(moduleName, methodName, args, (ReactInstance) obj);
            }
        }, 2, null);
    }

    static final Unit callFunctionOnModule$lambda$22(String $moduleName, String $methodName, NativeArray $args, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        reactInstance.callFunctionOnModule($moduleName, $methodName, $args);
        return Unit.INSTANCE;
    }

    public final void attachSurface$ReactAndroid(ReactSurfaceImpl surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ReactHostStateTracker.enterState$default(this.stateTracker, "attachSurface(surfaceId = " + surface.getSurfaceID() + ")", null, 2, null);
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.add(surface);
        }
    }

    public final void detachSurface$ReactAndroid(ReactSurfaceImpl surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ReactHostStateTracker.enterState$default(this.stateTracker, "detachSurface(surfaceId = " + surface.getSurfaceID() + ")", null, 2, null);
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.remove(surface);
        }
    }

    public final boolean isSurfaceAttached$ReactAndroid(ReactSurfaceImpl surface) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.attachedSurfaces) {
            zContains = this.attachedSurfaces.contains(surface);
        }
        return zContains;
    }

    public final boolean isSurfaceWithModuleNameAttached$ReactAndroid(String moduleName) {
        boolean z;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        synchronized (this.attachedSurfaces) {
            Iterable $this$any$iv = this.attachedSurfaces;
            z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    ReactSurfaceImpl surface = (ReactSurfaceImpl) element$iv;
                    if (Intrinsics.areEqual(surface.getModuleName(), moduleName)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    @Override // com.facebook.react.ReactHost
    public void addBeforeDestroyListener(Function0<Unit> onBeforeDestroy) {
        Intrinsics.checkNotNullParameter(onBeforeDestroy, "onBeforeDestroy");
        this.beforeDestroyListeners.add(onBeforeDestroy);
    }

    @Override // com.facebook.react.ReactHost
    public void removeBeforeDestroyListener(Function0<Unit> onBeforeDestroy) {
        Intrinsics.checkNotNullParameter(onBeforeDestroy, "onBeforeDestroy");
        this.beforeDestroyListeners.remove(onBeforeDestroy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task<Void> getOrCreateStartTask() {
        Task<Void> task = this.startTask;
        if (task != null) {
            return task;
        }
        this.stateTracker.enterState("getOrCreateStartTask()", "Schedule");
        if (ReactBuildConfig.DEBUG) {
            Assertions.assertCondition(ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture(), "enableBridgelessArchitecture FeatureFlag must be set to start ReactNative.");
        }
        if (ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE) {
            Assertions.assertCondition(!ReactNativeNewArchitectureFeatureFlags.useFabricInterop(), "useFabricInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
            Assertions.assertCondition(!ReactNativeNewArchitectureFeatureFlags.useTurboModuleInterop(), "useTurboModuleInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
        }
        Task it = waitThenCallGetOrCreateReactInstanceTask().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda30
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task2) {
                return ReactHostImpl.getOrCreateStartTask$lambda$30(this.f$0, task2);
            }
        }, this.bgExecutor);
        this.startTask = it;
        return it;
    }

    static final Task getOrCreateStartTask$lambda$30(ReactHostImpl this$0, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isFaulted()) {
            final Exception ex = task.getError();
            if (ex == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (this$0.useDevSupport) {
                this$0.getDevSupportManager().handleException(ex);
            } else {
                this$0.reactHostDelegate.handleInstanceException(ex);
            }
            return Task.continueWithTask$default(this$0.getOrCreateDestroyTask("getOrCreateStartTask() failure: " + ex.getMessage(), ex), new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda38
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateStartTask$lambda$30$lambda$29(ex, task2);
                }
            }, null, 2, null);
        }
        return task.makeVoid();
    }

    static final Task getOrCreateStartTask$lambda$30$lambda$29(Exception $ex, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.INSTANCE.forError($ex);
    }

    private final void moveToHostDestroy(ReactContext currentContext) {
        this.reactLifecycleStateManager.moveToOnHostDestroy(currentContext);
        setCurrentActivity(null);
        FrameTimingsObserver frameTimingsObserver = this.frameTimingsObserver;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.setCurrentWindow(null);
        }
    }

    static /* synthetic */ void raiseSoftException$default(ReactHostImpl reactHostImpl, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        reactHostImpl.raiseSoftException(str, str2, th);
    }

    private final void raiseSoftException(String callingMethod, String message, Throwable throwable) {
        String method = "raiseSoftException(" + callingMethod + ")";
        this.stateTracker.enterState(method, message);
        ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException(method + ": " + message, throwable));
    }

    static /* synthetic */ Task callWithExistingReactInstance$default(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            executor = Task.IMMEDIATE_EXECUTOR;
        }
        return reactHostImpl.callWithExistingReactInstance(str, executor, function1);
    }

    private final Task<Boolean> callWithExistingReactInstance(final String callingMethod, Executor executor, final Function1<? super ReactInstance, Unit> runnable) {
        return this.createReactInstanceTaskRef.get().onSuccess(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda37
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.callWithExistingReactInstance$lambda$32(this.f$0, callingMethod, runnable, task);
            }
        }, executor);
    }

    static final Boolean callWithExistingReactInstance$lambda$32(ReactHostImpl this$0, String $callingMethod, Function1 $runnable, Task task) {
        boolean z;
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        if (reactInstance == null) {
            raiseSoftException$default(this$0, "callWithExistingReactInstance(" + $callingMethod + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
            z = false;
        } else {
            $runnable.invoke(reactInstance);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    static /* synthetic */ Task callAfterGetOrCreateReactInstance$default(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            executor = Task.IMMEDIATE_EXECUTOR;
        }
        return reactHostImpl.callAfterGetOrCreateReactInstance(str, executor, function1);
    }

    private final Task<Void> callAfterGetOrCreateReactInstance(final String callingMethod, Executor executor, final Function1<? super ReactInstance, Unit> runnable) {
        return getOrCreateReactInstance().onSuccess(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda7
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.callAfterGetOrCreateReactInstance$lambda$33(this.f$0, callingMethod, runnable, task);
            }
        }, executor);
    }

    static final Void callAfterGetOrCreateReactInstance$lambda$33(ReactHostImpl this$0, String $callingMethod, Function1 $runnable, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        if (reactInstance == null) {
            raiseSoftException$default(this$0, "callAfterGetOrCreateReactInstance(" + $callingMethod + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
            return null;
        }
        $runnable.invoke(reactInstance);
        return null;
    }

    private final Task<ReactInstance> getOrCreateReactInstance() {
        return Task.INSTANCE.call(new Callable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda13
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.waitThenCallGetOrCreateReactInstanceTask();
            }
        }, this.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task<ReactInstance> waitThenCallGetOrCreateReactInstanceTask() {
        return waitThenCallGetOrCreateReactInstanceTaskWithRetries(0, 4);
    }

    private final Task<ReactInstance> waitThenCallGetOrCreateReactInstanceTaskWithRetries(final int tryNum, final int maxTries) {
        Task<ReactInstance> task = this.reloadTask;
        if (task != null) {
            this.stateTracker.enterState("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return task;
        }
        Task<Void> task2 = this.destroyTask;
        if (task2 != null) {
            boolean shouldTryAgain = tryNum < maxTries;
            if (!shouldTryAgain) {
                raiseSoftException$default(this, "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null, 4, null);
            } else {
                this.stateTracker.enterState("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + tryNum + ").");
                return task2.onSuccessTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda14
                    @Override // com.facebook.react.runtime.internal.bolts.Continuation
                    public final Object then(Task task3) {
                        return ReactHostImpl.waitThenCallGetOrCreateReactInstanceTaskWithRetries$lambda$37$lambda$36(this.f$0, tryNum, maxTries, task3);
                    }
                }, this.bgExecutor);
            }
        }
        return getOrCreateReactInstanceTask();
    }

    static final Task waitThenCallGetOrCreateReactInstanceTaskWithRetries$lambda$37$lambda$36(ReactHostImpl this$0, int $tryNum, int $maxTries, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.waitThenCallGetOrCreateReactInstanceTaskWithRetries($tryNum + 1, $maxTries);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReactHostImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl$CreationResult;", "", "instance", "Lcom/facebook/react/runtime/ReactInstance;", "context", "Lcom/facebook/react/bridge/ReactContext;", "isReloading", "", "<init>", "(Lcom/facebook/react/runtime/ReactInstance;Lcom/facebook/react/bridge/ReactContext;Z)V", "getInstance", "()Lcom/facebook/react/runtime/ReactInstance;", "getContext", "()Lcom/facebook/react/bridge/ReactContext;", "()Z", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class CreationResult {
        private final ReactContext context;
        private final ReactInstance instance;
        private final boolean isReloading;

        public CreationResult(ReactInstance instance, ReactContext context, boolean isReloading) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(context, "context");
            this.instance = instance;
            this.context = context;
            this.isReloading = isReloading;
        }

        public final ReactInstance getInstance() {
            return this.instance;
        }

        public final ReactContext getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: isReloading, reason: from getter */
        public final boolean getIsReloading() {
            return this.isReloading;
        }
    }

    private final Task<ReactInstance> getOrCreateReactInstanceTask() {
        final String method = "getOrCreateReactInstanceTask()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "getOrCreateReactInstanceTask()", null, 2, null);
        return this.createReactInstanceTaskRef.getOrCreate(new BridgelessAtomicRef.Provider() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda25
            @Override // com.facebook.react.runtime.BridgelessAtomicRef.Provider
            public final Object get() {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$45(this.f$0, method);
            }
        });
    }

    static final Task getOrCreateReactInstanceTask$lambda$45(final ReactHostImpl this$0, final String $method) {
        this$0.stateTracker.enterState($method, "Start");
        Assertions.assertCondition(!this$0.hostInvalidated, "Cannot start a new ReactInstance on an invalidated ReactHost");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
        Task creationTask = this$0.getJsBundleLoader().onSuccess(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda8
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$45$lambda$41(this.f$0, $method, task);
            }
        }, this$0.bgExecutor);
        Function1 lifecycleUpdateTask = new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$45$lambda$43(this.f$0, $method, (Task) obj);
            }
        };
        creationTask.continueWith(new ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0(lifecycleUpdateTask), this$0.uiExecutor);
        return Task.onSuccess$default(creationTask, new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda10
            @Override // com.facebook.react.runtime.internal.bolts.Continuation
            public final Object then(Task task) {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$45$lambda$44(task);
            }
        }, null, 2, null);
    }

    static final CreationResult getOrCreateReactInstanceTask$lambda$45$lambda$41(final ReactHostImpl this$0, final String $method, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        JSBundleLoader bundleLoader = (JSBundleLoader) result;
        BridgelessReactContext reactContext = this$0.bridgelessReactContextRef.getOrCreate(new BridgelessAtomicRef.Provider() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda0
            @Override // com.facebook.react.runtime.BridgelessAtomicRef.Provider
            public final Object get() {
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$45$lambda$41$lambda$38(this.f$0, $method);
            }
        });
        reactContext.setJSExceptionHandler(this$0.getDevSupportManager());
        this$0.stateTracker.enterState($method, "Creating ReactInstance");
        ReactInstance instance = new ReactInstance(reactContext, this$0.reactHostDelegate, this$0.componentFactory, this$0.getDevSupportManager(), new QueueThreadExceptionHandler() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda1
            @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
            public final void handleException(Exception exc) {
                ReactHostImpl.getOrCreateReactInstanceTask$lambda$45$lambda$41$lambda$39(this.f$0, exc);
            }
        }, this$0.useDevSupport, this$0.getOrCreateReactHostInspectorTarget$ReactAndroid());
        this$0.reactInstance = instance;
        MemoryPressureListener memoryPressureListener = this$0.createMemoryPressureListener(instance);
        this$0.memoryPressureListener = memoryPressureListener;
        this$0.getMemoryPressureRouter().addMemoryPressureListener(memoryPressureListener);
        instance.initializeEagerTurboModules();
        this$0.stateTracker.enterState($method, "Loading JS Bundle");
        instance.loadJSBundle(bundleLoader);
        this$0.stateTracker.enterState($method, "DevSupportManager.onNewReactContextCreated()");
        this$0.getDevSupportManager().onNewReactContextCreated(reactContext);
        reactContext.runOnJSQueueThread(new Runnable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
            }
        });
        return new CreationResult(instance, reactContext, this$0.reloadTask != null);
    }

    static final BridgelessReactContext getOrCreateReactInstanceTask$lambda$45$lambda$41$lambda$38(ReactHostImpl this$0, String $method) {
        this$0.stateTracker.enterState($method, "Creating BridgelessReactContext");
        return new BridgelessReactContext(this$0.context, this$0);
    }

    static final void getOrCreateReactInstanceTask$lambda$45$lambda$41$lambda$39(ReactHostImpl this$0, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this$0.handleHostException$ReactAndroid(e);
    }

    static final Unit getOrCreateReactInstanceTask$lambda$45$lambda$43(final ReactHostImpl this$0, String $method, final Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isFaulted()) {
            this$0.uiExecutor.execute(new Runnable() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    ReactHostImpl.getOrCreateReactInstanceTask$lambda$45$lambda$43$lambda$42(this.f$0, task);
                }
            });
            return Unit.INSTANCE;
        }
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        CreationResult result2 = (CreationResult) result;
        ReactContext reactContext = result2.getContext();
        boolean isReloading = result2.getIsReloading();
        boolean isManagerResumed = this$0.reactLifecycleStateManager.getState() == LifecycleState.RESUMED;
        if (isReloading && !isManagerResumed) {
            this$0.reactLifecycleStateManager.moveToOnHostResume(reactContext, this$0.getCurrentActivity$ReactAndroid());
        } else {
            this$0.reactLifecycleStateManager.resumeReactContextIfHostResumed(reactContext, this$0.getCurrentActivity$ReactAndroid());
        }
        this$0.stateTracker.enterState($method, "Executing ReactInstanceEventListeners");
        for (ReactInstanceEventListener listener : this$0.reactInstanceEventListeners) {
            listener.onReactContextInitialized(reactContext);
        }
        return Unit.INSTANCE;
    }

    static final void getOrCreateReactInstanceTask$lambda$45$lambda$43$lambda$42(ReactHostImpl this$0, Task $task) {
        Exception error = $task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this$0.handleHostException$ReactAndroid(error);
    }

    static final ReactInstance getOrCreateReactInstanceTask$lambda$45$lambda$44(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Object result = task.getResult();
        if (result != null) {
            return ((CreationResult) result).getInstance();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    private final Task<JSBundleLoader> getJsBundleLoader() {
        ReactHostStateTracker.enterState$default(this.stateTracker, "getJSBundleLoader()", null, 2, null);
        if (getDevSupportManager().getBundleFilePath() != null) {
            try {
                Task.Companion companion = Task.INSTANCE;
                JSBundleLoader.Companion companion2 = JSBundleLoader.INSTANCE;
                String bundleFilePath = getDevSupportManager().getBundleFilePath();
                if (bundleFilePath != null) {
                    return companion.forResult(companion2.createFileLoader(bundleFilePath));
                }
                throw new IllegalStateException("Required value was null.".toString());
            } catch (Exception e) {
                return Task.INSTANCE.forError(e);
            }
        }
        if (this.useDevSupport && this.allowPackagerServerAccess) {
            return isMetroRunning().onSuccessTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda12
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task) {
                    return ReactHostImpl._get_jsBundleLoader_$lambda$46(this.f$0, task);
                }
            }, this.bgExecutor);
        }
        if (ReactBuildConfig.DEBUG) {
            FLog.d(TAG, "Packager server access is disabled in this environment");
        }
        try {
            return Task.INSTANCE.forResult(this.reactHostDelegate.getJsBundleLoader());
        } catch (Exception e2) {
            return Task.INSTANCE.forError(e2);
        }
    }

    static final Task _get_jsBundleLoader_$lambda$46(ReactHostImpl this$0, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        boolean isMetroRunning = ((Boolean) result).booleanValue();
        if (isMetroRunning) {
            return this$0.loadJSBundleFromMetro();
        }
        return Task.INSTANCE.forResult(this$0.reactHostDelegate.getJsBundleLoader());
    }

    private final Task<Boolean> isMetroRunning() {
        final String method = "isMetroRunning()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "isMetroRunning()", null, 2, null);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        DevSupportManager asyncDevSupportManager = getDevSupportManager();
        asyncDevSupportManager.isPackagerRunning(new PackagerStatusCallback() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda40
            @Override // com.facebook.react.devsupport.interfaces.PackagerStatusCallback
            public final void onPackagerStatusFetched(boolean z) {
                ReactHostImpl._get_isMetroRunning_$lambda$47(this.f$0, method, taskCompletionSource, z);
            }
        });
        return taskCompletionSource.getTask();
    }

    static final void _get_isMetroRunning_$lambda$47(ReactHostImpl this$0, String $method, TaskCompletionSource $taskCompletionSource, boolean packagerIsRunning) {
        this$0.stateTracker.enterState($method, "Async result = " + packagerIsRunning);
        $taskCompletionSource.setResult(Boolean.valueOf(packagerIsRunning));
    }

    private final Task<JSBundleLoader> loadJSBundleFromMetro() {
        final String method = "loadJSBundleFromMetro()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "loadJSBundleFromMetro()", null, 2, null);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        DevSupportManager devSupportManager = getDevSupportManager();
        Intrinsics.checkNotNull(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
        final DevSupportManagerBase asyncDevSupportManager = (DevSupportManagerBase) devSupportManager;
        DevServerHelper devServerHelper = asyncDevSupportManager.getDevServerHelper();
        String jsAppBundleName = asyncDevSupportManager.getJsAppBundleName();
        if (jsAppBundleName != null) {
            final String bundleURL = devServerHelper.getDevServerBundleURL(jsAppBundleName);
            asyncDevSupportManager.reloadJSFromServer(bundleURL, new BundleLoadCallback() { // from class: com.facebook.react.runtime.ReactHostImpl.loadJSBundleFromMetro.1
                @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
                public void onSuccess() {
                    ReactHostImpl.this.stateTracker.enterState(method, "Creating BundleLoader");
                    JSBundleLoader bundleLoader = JSBundleLoader.INSTANCE.createCachedBundleFromNetworkLoader(bundleURL, asyncDevSupportManager.getDownloadedJSBundleFile());
                    taskCompletionSource.setResult(bundleLoader);
                }

                @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
                public void onError(Exception cause) {
                    Intrinsics.checkNotNullParameter(cause, "cause");
                    taskCompletionSource.setError(cause);
                }
            });
            return taskCompletionSource.getTask();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    private final void stopAttachedSurfaces(String method, ReactInstance reactInstance) {
        this.stateTracker.enterState(method, "Stopping all React Native surfaces");
        synchronized (this.attachedSurfaces) {
            for (ReactSurfaceImpl surface : this.attachedSurfaces) {
                reactInstance.stopSurface(surface);
                surface.clear();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void startAttachedSurfaces(String method, ReactInstance reactInstance) {
        this.stateTracker.enterState(method, "Restarting previously running React Native Surfaces");
        synchronized (this.attachedSurfaces) {
            for (ReactSurfaceImpl surface : this.attachedSurfaces) {
                reactInstance.startSurface(surface);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final Function2<Task<ReactInstance>, String, ReactInstance> createReactInstanceUnwrapper(final String tag, final String method, final String reason) {
        return new Function2() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReactHostImpl.createReactInstanceUnwrapper$lambda$50(this.f$0, tag, reason, method, (Task) obj, (String) obj2);
            }
        };
    }

    static final ReactInstance createReactInstanceUnwrapper$lambda$50(ReactHostImpl this$0, String $tag, String $reason, String $method, Task task, String stage) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(stage, "stage");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        ReactInstance currentReactInstance = this$0.reactInstance;
        String stageLabel = "Stage: " + stage;
        String reasonLabel = $tag + " reason: " + $reason;
        if (task.isFaulted()) {
            Exception ex = task.getError();
            if (ex == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            String faultLabel = "Fault reason: " + ex.getMessage();
            raiseSoftException$default(this$0, $method, $tag + ": ReactInstance task faulted. " + stageLabel + ". " + faultLabel + ". " + reasonLabel, null, 4, null);
            return currentReactInstance;
        }
        if (task.isCancelled()) {
            raiseSoftException$default(this$0, $method, $tag + ": ReactInstance task cancelled. " + stageLabel + ". " + reasonLabel, null, 4, null);
            return currentReactInstance;
        }
        if (reactInstance == null) {
            raiseSoftException$default(this$0, $method, $tag + ": ReactInstance task returned null. " + stageLabel + ". " + reasonLabel, null, 4, null);
            return currentReactInstance;
        }
        if (currentReactInstance != null && !Intrinsics.areEqual(reactInstance, currentReactInstance)) {
            raiseSoftException$default(this$0, $method, $tag + ": Detected two different ReactInstances. Returning old. " + stageLabel + ". " + reasonLabel, null, 4, null);
        }
        return reactInstance;
    }

    private final Task<ReactInstance> getOrCreateReloadTask(final String reason) {
        final String method = "getOrCreateReloadTask()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "getOrCreateReloadTask()", null, 2, null);
        Task<ReactInstance> task = this.reloadTask;
        if (task == null) {
            final Function2<Task<ReactInstance>, String, ReactInstance> function2CreateReactInstanceUnwrapper = createReactInstanceUnwrapper("Reload", "getOrCreateReloadTask()", reason);
            this.stateTracker.enterState("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
            Task<ReactInstance> taskContinueWithTask = this.createReactInstanceTaskRef.getAndReset().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda15
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateReloadTask$lambda$52(this.f$0, method, function2CreateReactInstanceUnwrapper, reason, task2);
                }
            }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda16
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateReloadTask$lambda$53(function2CreateReactInstanceUnwrapper, this, method, task2);
                }
            }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda17
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateReloadTask$lambda$55(function2CreateReactInstanceUnwrapper, this, method, task2);
                }
            }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda18
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateReloadTask$lambda$56(function2CreateReactInstanceUnwrapper, this, method, task2);
                }
            }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda19
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateReloadTask$lambda$57(function2CreateReactInstanceUnwrapper, this, method, task2);
                }
            }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda20
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateReloadTask$lambda$58(this.f$0, method, reason, task2);
                }
            }, this.bgExecutor);
            this.reloadTask = taskContinueWithTask;
            return taskContinueWithTask;
        }
        return task;
    }

    static final Task getOrCreateReloadTask$lambda$52(ReactHostImpl this$0, String $method, Function2 $taskUnwrapper, String $reason, Task task) {
        ReactHostImpl this$1;
        String $method2;
        Intrinsics.checkNotNullParameter(task, "task");
        this$0.stateTracker.enterState($method, "Starting React Native reload");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "1: Starting reload");
        this$0.unregisterInstanceFromInspector$ReactAndroid(reactInstance);
        BridgelessReactContext reactContext = this$0.bridgelessReactContextRef.getNullable();
        if (reactContext != null) {
            this$1 = this$0;
            $method2 = $method;
        } else {
            this$1 = this$0;
            $method2 = $method;
            raiseSoftException$default(this$1, $method2, "ReactContext is null. Reload reason: " + $reason, null, 4, null);
        }
        if (reactContext != null && this$1.reactLifecycleStateManager.getState() == LifecycleState.RESUMED) {
            this$1.stateTracker.enterState($method2, "Calling ReactContext.onHostPause()");
            reactContext.onHostPause();
        }
        return Task.INSTANCE.forResult(reactInstance);
    }

    static final Task getOrCreateReloadTask$lambda$53(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "2: Surface shutdown");
        if (reactInstance == null) {
            raiseSoftException$default(this$0, $method, "Skipping surface shutdown: ReactInstance null", null, 4, null);
        } else {
            this$0.stopAttachedSurfaces($method, reactInstance);
        }
        return task;
    }

    static final Task getOrCreateReloadTask$lambda$55(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        $taskUnwrapper.invoke(task, "3: Destroying ReactContext");
        Iterator<Function0<Unit>> it = this$0.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        MemoryPressureListener listener = this$0.memoryPressureListener;
        if (listener != null) {
            this$0.stateTracker.enterState($method, "Removing memory pressure listener");
            this$0.getMemoryPressureRouter().removeMemoryPressureListener(listener);
        }
        BridgelessReactContext reactContext = this$0.bridgelessReactContextRef.getNullable();
        if (reactContext != null) {
            this$0.stateTracker.enterState($method, "Resetting ReactContext ref");
            this$0.bridgelessReactContextRef.reset();
            this$0.stateTracker.enterState($method, "Destroying ReactContext");
            reactContext.destroy();
        }
        if (this$0.useDevSupport && reactContext != null) {
            this$0.stateTracker.enterState($method, "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)");
            this$0.getDevSupportManager().onReactInstanceDestroyed(reactContext);
        }
        return task;
    }

    static final Task getOrCreateReloadTask$lambda$56(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, Task task) {
        ReactHostImpl this$1;
        String $method2;
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            this$1 = this$0;
            $method2 = $method;
            raiseSoftException$default(this$1, $method2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            this$1 = this$0;
            $method2 = $method;
            this$1.stateTracker.enterState($method2, "Resetting ReactInstance ptr");
            this$1.reactInstance = null;
            this$1.stateTracker.enterState($method2, "Destroying ReactInstance");
            reactInstance.destroy();
        }
        this$1.stateTracker.enterState($method2, "Resetting start task ref");
        this$1.startTask = null;
        return this$1.getOrCreateReactInstanceTask();
    }

    static final Task getOrCreateReloadTask$lambda$57(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "5: Restarting surfaces");
        if (reactInstance == null) {
            raiseSoftException$default(this$0, $method, "Skipping surface restart: ReactInstance null", null, 4, null);
        } else {
            this$0.startAttachedSurfaces($method, reactInstance);
        }
        return task;
    }

    static final Task getOrCreateReloadTask$lambda$58(ReactHostImpl this$0, String $method, String $reason, Task task) {
        ReactHostImpl this$1;
        String $method2;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isFaulted()) {
            Exception fault = task.getError();
            if (fault == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            this$0.raiseSoftException($method, "Error during reload. ReactInstance task faulted. Fault reason: " + fault.getMessage() + ". Reload reason: " + $reason, task.getError());
        }
        if (!task.isCancelled()) {
            this$1 = this$0;
            $method2 = $method;
        } else {
            this$1 = this$0;
            $method2 = $method;
            raiseSoftException$default(this$1, $method2, "Error during reload. ReactInstance task cancelled. Reload reason: " + $reason, null, 4, null);
        }
        this$1.stateTracker.enterState($method2, "Resetting reload task ref");
        this$1.reloadTask = null;
        return task;
    }

    private final Task<Void> getOrCreateDestroyTask(final String reason, Exception ex) {
        final String method = "getOrCreateDestroyTask()";
        ReactHostStateTracker.enterState$default(this.stateTracker, "getOrCreateDestroyTask()", null, 2, null);
        Task<Void> task = this.destroyTask;
        if (task == null) {
            final Function2<Task<ReactInstance>, String, ReactInstance> function2CreateReactInstanceUnwrapper = createReactInstanceUnwrapper("Destroy", "getOrCreateDestroyTask()", reason);
            this.stateTracker.enterState("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
            Task<Void> taskContinueWith$default = Task.continueWith$default(this.createReactInstanceTaskRef.getAndReset().continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda32
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateDestroyTask$lambda$61(this.f$0, method, function2CreateReactInstanceUnwrapper, reason, task2);
                }
            }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda33
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateDestroyTask$lambda$63(function2CreateReactInstanceUnwrapper, this, method, task2);
                }
            }, this.bgExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda34
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateDestroyTask$lambda$64(function2CreateReactInstanceUnwrapper, this, method, reason, task2);
                }
            }, this.uiExecutor).continueWithTask(new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda35
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateDestroyTask$lambda$65(function2CreateReactInstanceUnwrapper, this, method, task2);
                }
            }, this.bgExecutor), new Continuation() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda36
                @Override // com.facebook.react.runtime.internal.bolts.Continuation
                public final Object then(Task task2) {
                    return ReactHostImpl.getOrCreateDestroyTask$lambda$66(this.f$0, method, reason, task2);
                }
            }, null, 2, null);
            this.destroyTask = taskContinueWith$default;
            return taskContinueWith$default;
        }
        return task;
    }

    static final Task getOrCreateDestroyTask$lambda$61(ReactHostImpl this$0, String $method, Function2 $taskUnwrapper, String $reason, Task task) {
        ReactHostImpl this$1;
        String $method2;
        Intrinsics.checkNotNullParameter(task, "task");
        this$0.stateTracker.enterState($method, "Starting React Native destruction");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "1: Starting destroy");
        this$0.unregisterInstanceFromInspector$ReactAndroid(reactInstance);
        if (this$0.hostInvalidated) {
            this$0.destroyReactHostInspectorTarget();
        }
        if (this$0.useDevSupport) {
            this$0.stateTracker.enterState($method, "DevSupportManager cleanup");
            this$0.getDevSupportManager().stopInspector();
        }
        BridgelessReactContext reactContext = this$0.bridgelessReactContextRef.getNullable();
        if (reactContext != null) {
            this$1 = this$0;
            $method2 = $method;
        } else {
            this$1 = this$0;
            $method2 = $method;
            raiseSoftException$default(this$1, $method2, "ReactContext is null. Destroy reason: " + $reason, null, 4, null);
        }
        this$1.stateTracker.enterState($method2, "Move ReactHost to onHostDestroy()");
        this$1.reactLifecycleStateManager.moveToOnHostDestroy(reactContext);
        return Task.INSTANCE.forResult(reactInstance);
    }

    static final Task getOrCreateDestroyTask$lambda$63(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "2: Stopping surfaces");
        if (reactInstance == null) {
            raiseSoftException$default(this$0, $method, "Skipping surface shutdown: ReactInstance null", null, 4, null);
        } else {
            this$0.stopAttachedSurfaces($method, reactInstance);
            synchronized (this$0.attachedSurfaces) {
                this$0.attachedSurfaces.clear();
                Unit unit = Unit.INSTANCE;
            }
        }
        return task;
    }

    static final Task getOrCreateDestroyTask$lambda$64(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, String $reason, Task task) {
        ReactHostImpl this$1;
        String $method2;
        Intrinsics.checkNotNullParameter(task, "task");
        $taskUnwrapper.invoke(task, "3: Destroying ReactContext");
        Iterator<Function0<Unit>> it = this$0.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        BridgelessReactContext reactContext = this$0.bridgelessReactContextRef.getNullable();
        if (reactContext != null) {
            this$1 = this$0;
            $method2 = $method;
        } else {
            this$1 = this$0;
            $method2 = $method;
            raiseSoftException$default(this$1, $method2, "ReactContext is null. Destroy reason: " + $reason, null, 4, null);
        }
        this$1.stateTracker.enterState($method2, "Destroying MemoryPressureRouter");
        this$1.getMemoryPressureRouter().destroy(this$1.context);
        if (reactContext != null) {
            this$1.stateTracker.enterState($method2, "Resetting ReactContext ref");
            this$1.bridgelessReactContextRef.reset();
            this$1.stateTracker.enterState($method2, "Destroying ReactContext");
            reactContext.destroy();
        }
        this$1.setCurrentActivity(null);
        ResourceDrawableIdHelper.clear();
        return task;
    }

    static final Task getOrCreateDestroyTask$lambda$65(Function2 $taskUnwrapper, ReactHostImpl this$0, String $method, Task task) {
        ReactHostImpl this$1;
        String $method2;
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) $taskUnwrapper.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            this$1 = this$0;
            $method2 = $method;
            raiseSoftException$default(this$1, $method2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            this$1 = this$0;
            $method2 = $method;
            this$1.stateTracker.enterState($method2, "Resetting ReactInstance ptr");
            this$1.reactInstance = null;
            this$1.stateTracker.enterState($method2, "Destroying ReactInstance");
            reactInstance.destroy();
        }
        this$1.stateTracker.enterState($method2, "Resetting start/destroy task ref");
        this$1.startTask = null;
        this$1.destroyTask = null;
        return task;
    }

    static final Void getOrCreateDestroyTask$lambda$66(ReactHostImpl this$0, String $method, String $reason, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isFaulted()) {
            Exception fault = task.getError();
            if (fault == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            this$0.raiseSoftException($method, "React destruction failed. ReactInstance task faulted. Fault reason: " + fault.getMessage() + ". Destroy reason: " + $reason, task.getError());
        }
        if (task.isCancelled()) {
            raiseSoftException$default(this$0, $method, "React destruction failed. ReactInstance task cancelled. Destroy reason: " + $reason, null, 4, null);
            return null;
        }
        return null;
    }

    public final ReactHostInspectorTarget getOrCreateReactHostInspectorTarget$ReactAndroid() {
        if (this.reactHostInspectorTarget == null && InspectorFlags.getFuseboxEnabled()) {
            this.reactHostInspectorTarget = createReactHostInspectorTarget();
        }
        return this.reactHostInspectorTarget;
    }

    private final ReactHostInspectorTarget createReactHostInspectorTarget() {
        final ReactHostInspectorTarget inspectorTarget = new ReactHostInspectorTarget(this);
        inspectorTarget.registerTracingStateListener(new TracingStateListener() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda31
            @Override // com.facebook.react.devsupport.inspector.TracingStateListener
            public final void onStateChanged(TracingState tracingState, boolean z) {
                ReactHostImpl.createReactHostInspectorTarget$lambda$69(this.f$0, inspectorTarget, tracingState, z);
            }
        });
        return inspectorTarget;
    }

    static final void createReactHostInspectorTarget$lambda$69(ReactHostImpl this$0, final ReactHostInspectorTarget $inspectorTarget, TracingState state, boolean _screenshotsEnabled) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
            case 2:
                if (InspectorFlags.getFrameRecordingEnabled()) {
                    FrameTimingsObserver observer = new FrameTimingsObserver(_screenshotsEnabled, new Function1() { // from class: com.facebook.react.runtime.ReactHostImpl$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ReactHostImpl.createReactHostInspectorTarget$lambda$69$lambda$68($inspectorTarget, (FrameTimingSequence) obj);
                        }
                    });
                    Activity currentActivity$ReactAndroid = this$0.getCurrentActivity$ReactAndroid();
                    observer.setCurrentWindow(currentActivity$ReactAndroid != null ? currentActivity$ReactAndroid.getWindow() : null);
                    observer.start();
                    this$0.frameTimingsObserver = observer;
                    return;
                }
                return;
            case 3:
                FrameTimingsObserver frameTimingsObserver = this$0.frameTimingsObserver;
                if (frameTimingsObserver != null) {
                    frameTimingsObserver.stop();
                }
                this$0.frameTimingsObserver = null;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    static final Unit createReactHostInspectorTarget$lambda$69$lambda$68(ReactHostInspectorTarget $inspectorTarget, FrameTimingSequence frameTimingsSequence) {
        Intrinsics.checkNotNullParameter(frameTimingsSequence, "frameTimingsSequence");
        $inspectorTarget.recordFrameTimings(frameTimingsSequence);
        return Unit.INSTANCE;
    }

    private final void destroyReactHostInspectorTarget() {
        FrameTimingsObserver frameTimingsObserver = this.frameTimingsObserver;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.stop();
        }
        this.frameTimingsObserver = null;
        ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
        if (reactHostInspectorTarget != null) {
            reactHostInspectorTarget.close();
        }
        this.reactHostInspectorTarget = null;
    }

    public final void unregisterInstanceFromInspector$ReactAndroid(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
                boolean z = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z = true;
                }
                Assertions.assertCondition(z, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    @Override // com.facebook.react.ReactHost
    public void invalidate() {
        FLog.d(TAG, "ReactHostImpl.invalidate()");
        this.hostInvalidated = true;
        destroy("ReactHostImpl.invalidate()", null);
    }

    /* JADX INFO: compiled from: ReactHostImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl$Companion;", "", "<init>", "()V", "TAG", "", "BRIDGELESS_MARKER_INSTANCE_KEY", "", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
