package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.hardware.SensorManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.util.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.R;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.ShakeDetector;
import com.facebook.react.common.SurfaceDelegate;
import com.facebook.react.common.SurfaceDelegateFactory;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateProvider;
import com.facebook.react.devsupport.interfaces.BundleLoadCallback;
import com.facebook.react.devsupport.interfaces.DebuggerFrontendPanelName;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import com.facebook.react.devsupport.interfaces.DevLoadingViewManager;
import com.facebook.react.devsupport.interfaces.DevOptionHandler;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.ErrorCustomizer;
import com.facebook.react.devsupport.interfaces.ErrorType;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager;
import com.facebook.react.devsupport.interfaces.RedBoxHandler;
import com.facebook.react.devsupport.interfaces.StackFrame;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorDevHelper;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTarget;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import com.facebook.react.modules.debug.interfaces.DeveloperSettings;
import com.facebook.react.packagerconnection.RequestHandler;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.common.UiModeUtils;
import com.facebook.react.views.text.DefaultStyleValuesUtil;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: compiled from: DevSupportManagerBase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 ì\u00012\u00020\u0001:\u0004ë\u0001ì\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u008e\u0001\u001a\u00030\u008f\u00012\r\u0010\u0090\u0001\u001a\b0\u0091\u0001j\u0003`\u0092\u0001H\u0016J\u001f\u0010\u0093\u0001\u001a\u00030\u008f\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0090\u0001\u001a\u00030\u0095\u0001H\u0016J\u001c\u0010\u0096\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u00072\u0007\u0010\u0098\u0001\u001a\u00020jH\u0016J*\u0010\u0099\u0001\u001a\u00030\u008f\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00072\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u000fH\u0016J\u0013\u0010\u009d\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u009e\u0001\u001a\u00020~H\u0016J8\u0010\u009f\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0R0 \u00012\u001a\u0010¡\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0R0 \u0001H\u0016J\n\u0010¢\u0001\u001a\u00030\u008f\u0001H\u0016J\u0015\u0010£\u0001\u001a\u0005\u0018\u00010¤\u00012\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0016J\u0016\u0010¦\u0001\u001a\u00030\u008f\u00012\n\u0010§\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016J\u0019\u0010¨\u0001\u001a\u00030\u008f\u00012\r\u0010\u0090\u0001\u001a\b0\u0091\u0001j\u0003`\u0092\u0001H\u0002J\n\u0010©\u0001\u001a\u00030\u008f\u0001H\u0002J<\u0010ª\u0001\u001a\u00030\u008f\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00072\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020S0R2\u0007\u0010\u009c\u0001\u001a\u00020\u000f2\u0007\u0010¬\u0001\u001a\u00020ZH\u0002¢\u0006\u0003\u0010\u00ad\u0001J\n\u0010®\u0001\u001a\u00030\u008f\u0001H\u0016J\u0013\u0010¯\u0001\u001a\u00030\u008f\u00012\u0007\u0010°\u0001\u001a\u00020,H\u0016J\u0013\u0010±\u0001\u001a\u00030\u008f\u00012\u0007\u0010°\u0001\u001a\u00020,H\u0016J\t\u0010²\u0001\u001a\u00020\tH\u0016J\u0015\u0010³\u0001\u001a\u00030\u008f\u00012\t\u0010°\u0001\u001a\u0004\u0018\u00010,H\u0002J\n\u0010´\u0001\u001a\u00030\u008f\u0001H\u0016J\u0013\u0010µ\u0001\u001a\u00030\u008f\u00012\u0007\u0010¶\u0001\u001a\u00020\u0007H\u0003J\n\u0010·\u0001\u001a\u00030\u008f\u0001H\u0005J\n\u0010¸\u0001\u001a\u00030\u008f\u0001H\u0005J\u001b\u0010¹\u0001\u001a\u00030\u008f\u00012\u0007\u0010º\u0001\u001a\u00020\u00072\b\u0010»\u0001\u001a\u00030¼\u0001J\u0013\u0010½\u0001\u001a\u00030\u008f\u00012\u0007\u0010¶\u0001\u001a\u00020\u0007H\u0003J\n\u0010¾\u0001\u001a\u00030\u008f\u0001H\u0003J\u0014\u0010¿\u0001\u001a\u00030\u008f\u00012\b\u0010»\u0001\u001a\u00030À\u0001H\u0016J\u001d\u0010Á\u0001\u001a\u0004\u0018\u00010m2\u0007\u0010Â\u0001\u001a\u00020\u00072\u0007\u0010Ã\u0001\u001a\u00020mH\u0016J<\u0010Ä\u0001\u001a\u00030\u008f\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00072\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020S0R2\u0007\u0010\u009c\u0001\u001a\u00020\u000f2\u0007\u0010¬\u0001\u001a\u00020ZH\u0002¢\u0006\u0003\u0010\u00ad\u0001J\u001d\u0010Å\u0001\u001a\u00030\u008f\u00012\u0007\u0010Æ\u0001\u001a\u00020\u00072\b\u0010»\u0001\u001a\u00030Ç\u0001H\u0016J\u0019\u0010È\u0001\u001a\u00030\u008f\u00012\r\u0010É\u0001\u001a\b0\u0091\u0001j\u0003`\u0092\u0001H\u0002J\n\u0010Ê\u0001\u001a\u00030\u008f\u0001H\u0016J\n\u0010Ë\u0001\u001a\u00030\u008f\u0001H\u0016J\u0013\u0010Ì\u0001\u001a\u00030\u008f\u00012\u0007\u0010Í\u0001\u001a\u00020\tH\u0016J\u0013\u0010Î\u0001\u001a\u00030\u008f\u00012\u0007\u0010Ï\u0001\u001a\u00020\tH\u0016J\n\u0010Ð\u0001\u001a\u00030\u008f\u0001H\u0016J\n\u0010Ñ\u0001\u001a\u00030\u008f\u0001H\u0002J\n\u0010Ò\u0001\u001a\u00030\u008f\u0001H\u0002J\n\u0010Ó\u0001\u001a\u00030\u008f\u0001H\u0002J\u0013\u0010Ô\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\u0014\u0010Õ\u0001\u001a\u0004\u0018\u00010r2\u0007\u0010Ö\u0001\u001a\u00020\u0007H\u0016J/\u0010×\u0001\u001a\u00030\u008f\u00012\u0007\u0010Ø\u0001\u001a\u00020\u00032\u0007\u0010Ù\u0001\u001a\u00020g2\b\u0010Ú\u0001\u001a\u00030Û\u00012\u0007\u0010Ü\u0001\u001a\u00020\tH\u0002J\u0013\u0010Ý\u0001\u001a\u00030Þ\u00012\u0007\u0010Ø\u0001\u001a\u00020\u0003H\u0002J\u0013\u0010ß\u0001\u001a\u00030Þ\u00012\u0007\u0010Ø\u0001\u001a\u00020\u0003H\u0002J\u0015\u0010à\u0001\u001a\u00030\u008f\u00012\t\u0010á\u0001\u001a\u0004\u0018\u00010\u0007H\u0016J\u001d\u0010â\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u00072\b\u0010ã\u0001\u001a\u00030ä\u0001H\u0016J\n\u0010å\u0001\u001a\u00030\u008f\u0001H\u0016J\u001b\u0010æ\u0001\u001a\u00030\u008f\u00012\u0007\u0010ç\u0001\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0007H\u0016J\u001c\u0010è\u0001\u001a\u00030\u008f\u00012\n\u0010é\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0000¢\u0006\u0003\bê\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00020\u0007X¤\u0004¢\u0006\u0006\u001a\u0004\b*\u0010 R\"\u0010-\u001a\u0004\u0018\u00010,2\b\u0010+\u001a\u0004\u0018\u00010,@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R$\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R&\u0010>\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R*\u0010A\u001a\u0004\u0018\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010 \"\u0004\bC\u0010\"R\u0014\u0010D\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010 R\u0014\u0010F\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010 R\u0014\u0010H\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010 R\u0011\u0010J\u001a\u00020K¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010 \"\u0004\bP\u0010\"R$\u0010Q\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010RX\u0086\u000e¢\u0006\u0010\n\u0002\u0010X\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010Y\u001a\u0004\u0018\u00010ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010_\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u000e\u0010d\u001a\u00020eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020gX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010h\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020j0ij\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020j`kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020mX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020mX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010q\u001a\u0004\u0018\u00010rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010s\u001a\u0004\u0018\u00010tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010u\u001a\u0004\u0018\u00010vX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010|\u001a\b\u0012\u0004\u0012\u00020~0}X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010 R\u0012\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0088\u0001\u001a\u00020\tX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010;\"\u0005\b\u008a\u0001\u0010=R\u001d\u0010\u008b\u0001\u001a\u00020\tX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010;\"\u0005\b\u008d\u0001\u0010=¨\u0006í\u0001"}, d2 = {"Lcom/facebook/react/devsupport/DevSupportManagerBase;", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "applicationContext", "Landroid/content/Context;", "reactInstanceDevHelper", "Lcom/facebook/react/devsupport/ReactInstanceDevHelper;", "jsAppBundleName", "", "enableOnCreate", "", "redBoxHandler", "Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;", "devBundleDownloadListener", "Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;", "minNumShakes", "", "customPackagerCommandHandlers", "", "Lcom/facebook/react/packagerconnection/RequestHandler;", "surfaceDelegateFactory", "Lcom/facebook/react/common/SurfaceDelegateFactory;", "devLoadingViewManager", "Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;", "pausedInDebuggerOverlayManager", "Lcom/facebook/react/devsupport/interfaces/PausedInDebuggerOverlayManager;", "<init>", "(Landroid/content/Context;Lcom/facebook/react/devsupport/ReactInstanceDevHelper;Ljava/lang/String;ZLcom/facebook/react/devsupport/interfaces/RedBoxHandler;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;ILjava/util/Map;Lcom/facebook/react/common/SurfaceDelegateFactory;Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;Lcom/facebook/react/devsupport/interfaces/PausedInDebuggerOverlayManager;)V", "getApplicationContext", "()Landroid/content/Context;", "getReactInstanceDevHelper", "()Lcom/facebook/react/devsupport/ReactInstanceDevHelper;", "getJSAppBundleName", "()Ljava/lang/String;", "setJsAppBundleName", "(Ljava/lang/String;)V", "getRedBoxHandler", "()Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;", "getDevLoadingViewManager", "()Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;", "setDevLoadingViewManager", "(Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;)V", "uniqueTag", "getUniqueTag", "value", "Lcom/facebook/react/bridge/ReactContext;", "currentReactContext", "getCurrentReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "devSettings", "Lcom/facebook/react/modules/debug/interfaces/DeveloperSettings;", "getDevSettings", "()Lcom/facebook/react/modules/debug/interfaces/DeveloperSettings;", "currentActivity", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "isDevSupportEnabled", "devSupportEnabled", "getDevSupportEnabled", "()Z", "setDevSupportEnabled", "(Z)V", "shakeGestureEnabled", "getShakeGestureEnabled", "setShakeGestureEnabled", "bundleFilePath", "getBundleFilePath", "setBundleFilePath", "sourceMapUrl", "getSourceMapUrl", "sourceUrl", "getSourceUrl", "downloadedJSBundleFile", "getDownloadedJSBundleFile", "devServerHelper", "Lcom/facebook/react/devsupport/DevServerHelper;", "getDevServerHelper", "()Lcom/facebook/react/devsupport/DevServerHelper;", "lastErrorTitle", "getLastErrorTitle", "setLastErrorTitle", "lastErrorStack", "", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "getLastErrorStack", "()[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "setLastErrorStack", "([Lcom/facebook/react/devsupport/interfaces/StackFrame;)V", "[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "lastErrorType", "Lcom/facebook/react/devsupport/interfaces/ErrorType;", "getLastErrorType", "()Lcom/facebook/react/devsupport/interfaces/ErrorType;", "setLastErrorType", "(Lcom/facebook/react/devsupport/interfaces/ErrorType;)V", "lastErrorCookie", "getLastErrorCookie", "()I", "setLastErrorCookie", "(I)V", "shakeDetector", "Lcom/facebook/react/common/ShakeDetector;", "reloadAppBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "customDevOptions", "Ljava/util/LinkedHashMap;", "Lcom/facebook/react/devsupport/interfaces/DevOptionHandler;", "Lkotlin/collections/LinkedHashMap;", "jsBundleDownloadedFile", "Ljava/io/File;", "jsSplitBundlesDir", "defaultJSExceptionHandler", "Lcom/facebook/react/bridge/DefaultJSExceptionHandler;", "redBoxSurfaceDelegate", "Lcom/facebook/react/common/SurfaceDelegate;", "devOptionsDialog", "Landroid/app/AlertDialog;", "debugOverlayController", "Lcom/facebook/react/devsupport/DebugOverlayController;", "devLoadingViewVisible", "pendingJSSplitBundleRequests", "isReceiverRegistered", "isShakeDetectorStarted", "isPackagerConnected", "errorCustomizers", "", "Lcom/facebook/react/devsupport/interfaces/ErrorCustomizer;", "packagerLocationCustomizer", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PackagerLocationCustomizer;", "jSExecutorDescription", "getJSExecutorDescription", "perfMonitorOverlayManager", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorOverlayManager;", "perfMonitorInitialized", "tracingStateProvider", "Lcom/facebook/react/devsupport/inspector/TracingStateProvider;", "keyboardShortcutsEnabled", "getKeyboardShortcutsEnabled", "setKeyboardShortcutsEnabled", "devMenuEnabled", "getDevMenuEnabled", "setDevMenuEnabled", "handleException", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "showNewJavaError", "message", "", "addCustomDevOption", "optionName", "optionHandler", "showNewJSError", "details", "Lcom/facebook/react/bridge/ReadableArray;", "errorCookie", "registerErrorCustomizer", "errorCustomizer", "processErrorCustomizers", "Landroid/util/Pair;", "errorInfo", "hideRedboxDialog", "createRootView", "Landroid/view/View;", "appKey", "destroyRootView", "rootView", "logJSException", "hideDevOptionsDialog", "showNewError", StackTraceHelper.STACK_KEY, "errorType", "(Ljava/lang/String;[Lcom/facebook/react/devsupport/interfaces/StackFrame;ILcom/facebook/react/devsupport/interfaces/ErrorType;)V", "showDevOptionsDialog", "onNewReactContextCreated", "reactContext", "onReactInstanceDestroyed", "hasUpToDateJSBundleInCache", "resetCurrentContext", "reloadSettings", "showDevLoadingViewForUrl", "bundleUrl", "showDevLoadingViewForRemoteJSEnabled", "hideDevLoadingView", "fetchSplitBundleAndCreateBundleLoader", "bundlePath", "callback", "Lcom/facebook/react/devsupport/DevSupportManagerBase$CallbackWithBundleLoader;", "showSplitBundleDevLoadingView", "hideSplitBundleDevLoadingView", "isPackagerRunning", "Lcom/facebook/react/devsupport/interfaces/PackagerStatusCallback;", "downloadBundleResourceFromUrlSync", "resourceURL", "outputFile", "updateLastErrorInfo", "reloadJSFromServer", "bundleURL", "Lcom/facebook/react/devsupport/interfaces/BundleLoadCallback;", "reportBundleLoadingFailure", "cause", "startInspector", "stopInspector", "setHotModuleReplacementEnabled", "isHotModuleReplacementEnabled", "setFpsDebugEnabled", "isFpsDebugEnabled", "toggleElementInspector", "startShakeDetector", "stopShakeDetector", "reload", "setPackagerLocationCustomizer", "createSurfaceDelegate", "moduleName", "compatRegisterReceiver", "context", "receiver", ViewProps.FILTER, "Landroid/content/IntentFilter;", "exported", "safeGetDefaultTextColor", "Landroid/content/res/ColorStateList;", "safeGetTextColorSecondary", "openDebugger", "panel", "showPausedInDebuggerOverlay", "listener", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PausedInDebuggerOverlayCommandListener;", "hidePausedInDebuggerOverlay", "setAdditionalOptionForPackager", "name", "setTracingStateProvider", "provider", "setTracingStateProvider$ReactAndroid", "CallbackWithBundleLoader", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DevSupportManagerBase implements DevSupportManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXOPACKAGE_LOCATION_FORMAT = "/data/local/tmp/exopackage/%s//secondary-dex";
    private static final int JAVA_ERROR_COOKIE = -1;
    private static final int JSEXCEPTION_ERROR_COOKIE = -1;
    private static final String RELOAD_APP_ACTION_SUFFIX = ".RELOAD_APP_ACTION";
    private final Context applicationContext;
    private String bundleFilePath;
    private ReactContext currentReactContext;
    private final LinkedHashMap<String, DevOptionHandler> customDevOptions;
    private final Map<String, RequestHandler> customPackagerCommandHandlers;
    private DebugOverlayController debugOverlayController;
    private final DefaultJSExceptionHandler defaultJSExceptionHandler;
    private final DevBundleDownloadListener devBundleDownloadListener;
    private DevLoadingViewManager devLoadingViewManager;
    private boolean devLoadingViewVisible;
    private boolean devMenuEnabled;
    private AlertDialog devOptionsDialog;
    private final DevServerHelper devServerHelper;
    private final DeveloperSettings devSettings;
    private final List<ErrorCustomizer> errorCustomizers;
    private boolean isDevSupportEnabled;
    private boolean isPackagerConnected;
    private boolean isReceiverRegistered;
    private boolean isShakeDetectorStarted;
    private String jsAppBundleName;
    private final File jsBundleDownloadedFile;
    private final File jsSplitBundlesDir;
    private boolean keyboardShortcutsEnabled;
    private int lastErrorCookie;
    private StackFrame[] lastErrorStack;
    private String lastErrorTitle;
    private ErrorType lastErrorType;
    private DevSupportManager.PackagerLocationCustomizer packagerLocationCustomizer;
    private PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager;
    private int pendingJSSplitBundleRequests;
    private boolean perfMonitorInitialized;
    private PerfMonitorOverlayManager perfMonitorOverlayManager;
    private final ReactInstanceDevHelper reactInstanceDevHelper;
    private final RedBoxHandler redBoxHandler;
    private SurfaceDelegate redBoxSurfaceDelegate;
    private final BroadcastReceiver reloadAppBroadcastReceiver;
    private final ShakeDetector shakeDetector;
    private boolean shakeGestureEnabled;
    private final SurfaceDelegateFactory surfaceDelegateFactory;
    private TracingStateProvider tracingStateProvider;

    /* JADX INFO: compiled from: DevSupportManagerBase.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/DevSupportManagerBase$CallbackWithBundleLoader;", "", "onSuccess", "", "bundleLoader", "Lcom/facebook/react/bridge/JSBundleLoader;", "onError", "url", "", "cause", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CallbackWithBundleLoader {
        void onError(String url, Throwable cause);

        void onSuccess(JSBundleLoader bundleLoader);
    }

    /* JADX INFO: compiled from: DevSupportManagerBase.kt */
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

    protected abstract String getUniqueTag();

    /* JADX WARN: Multi-variable type inference failed */
    public DevSupportManagerBase(Context applicationContext, ReactInstanceDevHelper reactInstanceDevHelper, String jsAppBundleName, boolean enableOnCreate, RedBoxHandler redBoxHandler, DevBundleDownloadListener devBundleDownloadListener, int minNumShakes, Map<String, ? extends RequestHandler> map, SurfaceDelegateFactory surfaceDelegateFactory, DevLoadingViewManager devLoadingViewManager, PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(reactInstanceDevHelper, "reactInstanceDevHelper");
        this.applicationContext = applicationContext;
        this.reactInstanceDevHelper = reactInstanceDevHelper;
        this.jsAppBundleName = jsAppBundleName;
        this.redBoxHandler = redBoxHandler;
        this.devBundleDownloadListener = devBundleDownloadListener;
        this.customPackagerCommandHandlers = map;
        this.surfaceDelegateFactory = surfaceDelegateFactory;
        this.devLoadingViewManager = devLoadingViewManager;
        this.pausedInDebuggerOverlayManager = pausedInDebuggerOverlayManager;
        this.devSettings = new DevInternalSettings(this.applicationContext, new DevInternalSettings.Listener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$devSettings$1
            @Override // com.facebook.react.devsupport.DevInternalSettings.Listener
            public void onInternalSettingsChanged() {
                this.this$0.reloadSettings();
            }
        });
        this.shakeGestureEnabled = true;
        this.devServerHelper = new DevServerHelper(this.devSettings, this.applicationContext, this.devSettings.getPackagerConnectionSettings());
        this.shakeDetector = new ShakeDetector(new ShakeDetector.ShakeListener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda21
            @Override // com.facebook.react.common.ShakeDetector.ShakeListener
            public final void onShake() {
                this.f$0.showDevOptionsDialog();
            }
        }, minNumShakes);
        this.reloadAppBroadcastReceiver = new BroadcastReceiver() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$reloadAppBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                if (Intrinsics.areEqual(DevSupportManagerBase.INSTANCE.getReloadAppAction(context), action)) {
                    this.this$0.handleReloadJS();
                }
            }
        };
        this.customDevOptions = new LinkedHashMap<>();
        this.defaultJSExceptionHandler = new DefaultJSExceptionHandler();
        this.errorCustomizers = new ArrayList();
        this.keyboardShortcutsEnabled = true;
        this.devMenuEnabled = true;
        String subclassTag = getUniqueTag();
        String bundleFile = subclassTag + "ReactNativeDevBundle.js";
        this.jsBundleDownloadedFile = new File(this.applicationContext.getFilesDir(), bundleFile);
        String lowerCase = subclassTag.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String splitBundlesDir = lowerCase + "_dev_js_split_bundles";
        File dir = this.applicationContext.getDir(splitBundlesDir, 0);
        Intrinsics.checkNotNullExpressionValue(dir, "getDir(...)");
        this.jsSplitBundlesDir = dir;
        setDevSupportEnabled(enableOnCreate);
        if (this.devLoadingViewManager == null) {
            this.devLoadingViewManager = new DefaultDevLoadingViewImplementation(this.reactInstanceDevHelper);
        }
        if (this.pausedInDebuggerOverlayManager == null) {
            this.pausedInDebuggerOverlayManager = new PausedInDebuggerOverlayDialogManager(new Supplier() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda22
                @Override // androidx.core.util.Supplier
                public final Object get() {
                    return DevSupportManagerBase._init_$lambda$3(this.f$0);
                }
            });
        }
        if (!ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() || !ReactNativeFeatureFlags.perfMonitorV2Enabled() || !(this.reactInstanceDevHelper instanceof PerfMonitorDevHelper)) {
            return;
        }
        this.perfMonitorOverlayManager = new PerfMonitorOverlayManager((PerfMonitorDevHelper) this.reactInstanceDevHelper, new Function0() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DevSupportManagerBase._init_$lambda$4(this.f$0);
            }
        });
    }

    protected final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final ReactInstanceDevHelper getReactInstanceDevHelper() {
        return this.reactInstanceDevHelper;
    }

    /* JADX INFO: renamed from: getJSAppBundleName, reason: from getter */
    public final String getJsAppBundleName() {
        return this.jsAppBundleName;
    }

    public final void setJsAppBundleName(String str) {
        this.jsAppBundleName = str;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public RedBoxHandler getRedBoxHandler() {
        return this.redBoxHandler;
    }

    public final DevLoadingViewManager getDevLoadingViewManager() {
        return this.devLoadingViewManager;
    }

    public final void setDevLoadingViewManager(DevLoadingViewManager devLoadingViewManager) {
        this.devLoadingViewManager = devLoadingViewManager;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final ReactContext getCurrentReactContext() {
        return this.currentReactContext;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final DeveloperSettings getDevSettings() {
        return this.devSettings;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public Activity getCurrentActivity() {
        return this.reactInstanceDevHelper.getCurrentActivity();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    /* JADX INFO: renamed from: getDevSupportEnabled, reason: from getter */
    public final boolean getIsDevSupportEnabled() {
        return this.isDevSupportEnabled;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final void setDevSupportEnabled(boolean isDevSupportEnabled) {
        this.isDevSupportEnabled = isDevSupportEnabled;
        reloadSettings();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final boolean getShakeGestureEnabled() {
        return this.shakeGestureEnabled;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final void setShakeGestureEnabled(boolean value) {
        if (this.shakeGestureEnabled == value) {
            return;
        }
        if (value) {
            startShakeDetector();
        } else {
            stopShakeDetector();
        }
        this.shakeGestureEnabled = value;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getBundleFilePath() {
        return this.bundleFilePath;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setBundleFilePath(String value) {
        this.bundleFilePath = value;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getSourceMapUrl() {
        String it;
        String it2 = this.jsAppBundleName;
        return (it2 == null || (it = this.devServerHelper.getSourceMapUrl(it2)) == null) ? "" : it;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getSourceUrl() {
        String it;
        String it2 = this.jsAppBundleName;
        return (it2 == null || (it = this.devServerHelper.getSourceUrl(it2)) == null) ? "" : it;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getDownloadedJSBundleFile() {
        String absolutePath = this.jsBundleDownloadedFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final DevServerHelper getDevServerHelper() {
        return this.devServerHelper;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final String getLastErrorTitle() {
        return this.lastErrorTitle;
    }

    public final void setLastErrorTitle(String str) {
        this.lastErrorTitle = str;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final StackFrame[] getLastErrorStack() {
        return this.lastErrorStack;
    }

    public final void setLastErrorStack(StackFrame[] stackFrameArr) {
        this.lastErrorStack = stackFrameArr;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final ErrorType getLastErrorType() {
        return this.lastErrorType;
    }

    public final void setLastErrorType(ErrorType errorType) {
        this.lastErrorType = errorType;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final int getLastErrorCookie() {
        return this.lastErrorCookie;
    }

    public final void setLastErrorCookie(int i) {
        this.lastErrorCookie = i;
    }

    private final String getJSExecutorDescription() {
        try {
            return this.reactInstanceDevHelper.getJavaScriptExecutorFactory().toString();
        } catch (IllegalStateException e) {
            return null;
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public boolean getKeyboardShortcutsEnabled() {
        return this.keyboardShortcutsEnabled;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setKeyboardShortcutsEnabled(boolean z) {
        this.keyboardShortcutsEnabled = z;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public boolean getDevMenuEnabled() {
        return this.devMenuEnabled;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setDevMenuEnabled(boolean z) {
        this.devMenuEnabled = z;
    }

    static final Context _init_$lambda$3(DevSupportManagerBase this$0) {
        Activity context = this$0.reactInstanceDevHelper.getCurrentActivity();
        if (context == null || context.isFinishing()) {
            return null;
        }
        return context;
    }

    static final Unit _init_$lambda$4(DevSupportManagerBase this$0) {
        this$0.openDebugger(DebuggerFrontendPanelName.PERFORMANCE.toString());
        return Unit.INSTANCE;
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception e) throws Exception {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.isDevSupportEnabled) {
            logJSException(e);
        } else {
            this.defaultJSExceptionHandler.handleException(e);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showNewJavaError(String message, Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        FLog.e(ReactConstants.TAG, "Exception in native call", e);
        showNewError(message, StackTraceHelper.convertJavaStackTrace(e), -1, ErrorType.NATIVE);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void addCustomDevOption(String optionName, DevOptionHandler optionHandler) {
        Intrinsics.checkNotNullParameter(optionName, "optionName");
        Intrinsics.checkNotNullParameter(optionHandler, "optionHandler");
        this.customDevOptions.put(optionName, optionHandler);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showNewJSError(String message, ReadableArray details, int errorCookie) {
        showNewError(message, StackTraceHelper.convertJsStackTrace(details), errorCookie, ErrorType.JS);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void registerErrorCustomizer(ErrorCustomizer errorCustomizer) {
        Intrinsics.checkNotNullParameter(errorCustomizer, "errorCustomizer");
        this.errorCustomizers.add(errorCustomizer);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public Pair<String, StackFrame[]> processErrorCustomizers(Pair<String, StackFrame[]> errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Pair<String, StackFrame[]> pairCustomizeErrorInfo = errorInfo;
        for (ErrorCustomizer errorCustomizer : this.errorCustomizers) {
            pairCustomizeErrorInfo = errorCustomizer.customizeErrorInfo(errorInfo);
        }
        return pairCustomizeErrorInfo;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void hideRedboxDialog() {
        SurfaceDelegate surfaceDelegate = this.redBoxSurfaceDelegate;
        if (surfaceDelegate != null) {
            surfaceDelegate.hide();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public View createRootView(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return this.reactInstanceDevHelper.createRootView(appKey);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void destroyRootView(View rootView) {
        if (rootView != null) {
            this.reactInstanceDevHelper.destroyRootView(rootView);
        }
    }

    private final void logJSException(Exception e) {
        String message = e.getMessage();
        if (message == null) {
            message = "Exception in native call from JS";
        }
        StringBuilder message2 = new StringBuilder(message);
        for (Throwable cause = e.getCause(); cause != null; cause = cause.getCause()) {
            message2.append("\n\n").append(cause.getMessage());
        }
        if (e instanceof JavascriptException) {
            FLog.e(ReactConstants.TAG, "Exception in native call from JS", e);
            showNewError(e.getMessage(), new StackFrame[0], -1, ErrorType.JS);
        } else {
            showNewJavaError(message2.toString(), e);
        }
    }

    private final void hideDevOptionsDialog() {
        AlertDialog alertDialog = this.devOptionsDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.devOptionsDialog = null;
    }

    private final void showNewError(final String message, final StackFrame[] stack, final int errorCookie, final ErrorType errorType) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DevSupportManagerBase.showNewError$lambda$7(this.f$0, message, stack, errorCookie, errorType);
            }
        });
    }

    static final void showNewError$lambda$7(DevSupportManagerBase this$0, String $message, StackFrame[] $stack, int $errorCookie, ErrorType $errorType) {
        SurfaceDelegate surfaceDelegate;
        this$0.updateLastErrorInfo($message, $stack, $errorCookie, $errorType);
        if (this$0.redBoxSurfaceDelegate == null) {
            RedBoxDialogSurfaceDelegate redBoxDialogSurfaceDelegateCreateSurfaceDelegate = this$0.createSurfaceDelegate(NativeRedBoxSpec.NAME);
            if (redBoxDialogSurfaceDelegateCreateSurfaceDelegate == null) {
                RedBoxDialogSurfaceDelegate $this$showNewError_u24lambda_u247_u24lambda_u246 = new RedBoxDialogSurfaceDelegate(this$0);
                $this$showNewError_u24lambda_u247_u24lambda_u246.createContentView(NativeRedBoxSpec.NAME);
                redBoxDialogSurfaceDelegateCreateSurfaceDelegate = $this$showNewError_u24lambda_u247_u24lambda_u246;
            }
            this$0.redBoxSurfaceDelegate = redBoxDialogSurfaceDelegateCreateSurfaceDelegate;
        }
        SurfaceDelegate surfaceDelegate2 = this$0.redBoxSurfaceDelegate;
        boolean z = false;
        if (surfaceDelegate2 != null && surfaceDelegate2.isShowing()) {
            z = true;
        }
        if (!z && (surfaceDelegate = this$0.redBoxSurfaceDelegate) != null) {
            surfaceDelegate.show();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showDevOptionsDialog() {
        String hotReloadLabel;
        RCTNativeAppEventEmitter rCTNativeAppEventEmitter;
        AlertDialog alertDialog;
        ListView listView;
        String fpsDebugLabel;
        String togglePerfMonitorItemString;
        TracingState tracingState;
        String analyzePerformanceItemString;
        DevOptionHandler devOptionHandler;
        if (this.devOptionsDialog != null || !this.isDevSupportEnabled || !getDevMenuEnabled() || ActivityManager.isUserAMonkey()) {
            return;
        }
        LinkedHashMap options = new LinkedHashMap();
        final Set disabledItemKeys = new HashSet();
        options.put(this.applicationContext.getString(R.string.catalyst_reload), new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda5
            @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
            public final void onOptionSelected() {
                DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f$0);
            }
        });
        if (this.devSettings.getIsDeviceDebugEnabled()) {
            boolean isConnected = this.isPackagerConnected;
            String debuggerItemString = this.applicationContext.getString(isConnected ? R.string.catalyst_debug_open : R.string.catalyst_debug_open_disabled);
            Intrinsics.checkNotNullExpressionValue(debuggerItemString, "getString(...)");
            if (!isConnected) {
                disabledItemKeys.add(debuggerItemString);
            }
            options.put(debuggerItemString, new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda10
                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    DevSupportManager.openDebugger$default(this.f$0, null, 1, null);
                }
            });
        }
        boolean isConnected2 = ReactNativeFeatureFlags.perfMonitorV2Enabled();
        if (isConnected2) {
            boolean isConnected3 = this.isPackagerConnected;
            TracingStateProvider tracingStateProvider = this.tracingStateProvider;
            if (tracingStateProvider == null || (tracingState = tracingStateProvider.getTracingState()) == null) {
                tracingState = TracingState.DISABLED;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[tracingState.ordinal()]) {
                case 1:
                    analyzePerformanceItemString = this.applicationContext.getString(R.string.catalyst_performance_background);
                    break;
                case 2:
                    analyzePerformanceItemString = this.applicationContext.getString(R.string.catalyst_performance_cdp);
                    break;
                case 3:
                    analyzePerformanceItemString = this.applicationContext.getString(R.string.catalyst_performance_disabled);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(analyzePerformanceItemString);
            if (!isConnected3 || tracingState == TracingState.ENABLED_IN_CDP_MODE) {
                disabledItemKeys.add(analyzePerformanceItemString);
            }
            LinkedHashMap linkedHashMap = options;
            switch (WhenMappings.$EnumSwitchMapping$0[tracingState.ordinal()]) {
                case 1:
                    devOptionHandler = new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda11
                        @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                        public final void onOptionSelected() {
                            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda19
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$12$lambda$11(devSupportManagerBase);
                                }
                            });
                        }
                    };
                    break;
                case 2:
                    devOptionHandler = new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda13
                        @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                        public final void onOptionSelected() {
                            DevSupportManagerBase.showDevOptionsDialog$lambda$14();
                        }
                    };
                    break;
                case 3:
                    devOptionHandler = new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda12
                        @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                        public final void onOptionSelected() {
                            DevSupportManagerBase.showDevOptionsDialog$lambda$13(this.f$0);
                        }
                    };
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put(analyzePerformanceItemString, devOptionHandler);
        }
        boolean isConnected4 = ReactNativeFeatureFlags.perfMonitorV2Enabled();
        if (isConnected4) {
            boolean isConnected5 = this.isPackagerConnected;
            PerfMonitorOverlayManager perfMonitorOverlayManager = this.perfMonitorOverlayManager;
            boolean z = perfMonitorOverlayManager != null && perfMonitorOverlayManager.getEnabled();
            Context context = this.applicationContext;
            if (z) {
                togglePerfMonitorItemString = context.getString(R.string.catalyst_performance_disable);
            } else {
                togglePerfMonitorItemString = context.getString(R.string.catalyst_performance_enable);
            }
            Intrinsics.checkNotNull(togglePerfMonitorItemString);
            if (!isConnected5) {
                disabledItemKeys.add(togglePerfMonitorItemString);
            }
            LinkedHashMap linkedHashMap2 = options;
            PerfMonitorOverlayManager perfMonitorOverlayManager2 = this.perfMonitorOverlayManager;
            linkedHashMap2.put(togglePerfMonitorItemString, perfMonitorOverlayManager2 != null && perfMonitorOverlayManager2.getEnabled() ? new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda14
                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f$0);
                }
            } : new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda15
                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f$0);
                }
            });
        }
        options.put(this.applicationContext.getString(R.string.catalyst_change_bundle_location), new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda16
            @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
            public final void onOptionSelected() {
                DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f$0);
            }
        });
        options.put(this.applicationContext.getString(R.string.catalyst_inspector_toggle), new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda17
            @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
            public final void onOptionSelected() {
                DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f$0);
            }
        });
        boolean zIsHotModuleReplacementEnabled = this.devSettings.isHotModuleReplacementEnabled();
        Context context2 = this.applicationContext;
        if (zIsHotModuleReplacementEnabled) {
            hotReloadLabel = context2.getString(R.string.catalyst_hot_reloading_stop);
        } else {
            hotReloadLabel = context2.getString(R.string.catalyst_hot_reloading);
        }
        Intrinsics.checkNotNull(hotReloadLabel);
        options.put(hotReloadLabel, new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda18
            @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
            public final void onOptionSelected() {
                DevSupportManagerBase.showDevOptionsDialog$lambda$20(this.f$0);
            }
        });
        if (!ReactNativeFeatureFlags.perfMonitorV2Enabled()) {
            boolean zIsFpsDebugEnabled = this.devSettings.isFpsDebugEnabled();
            Context context3 = this.applicationContext;
            if (zIsFpsDebugEnabled) {
                fpsDebugLabel = context3.getString(R.string.catalyst_perf_monitor_stop);
            } else {
                fpsDebugLabel = context3.getString(R.string.catalyst_perf_monitor);
            }
            Intrinsics.checkNotNull(fpsDebugLabel);
            options.put(fpsDebugLabel, new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda6
                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    DevSupportManagerBase.showDevOptionsDialog$lambda$21(this.f$0);
                }
            });
            options.put(this.applicationContext.getString(R.string.catalyst_settings), new DevOptionHandler() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda7
                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    DevSupportManagerBase.showDevOptionsDialog$lambda$22(this.f$0);
                }
            });
        }
        if (!this.customDevOptions.isEmpty()) {
            options.putAll(this.customDevOptions);
        }
        Collection $this$toTypedArray$iv = options.values();
        Intrinsics.checkNotNullExpressionValue($this$toTypedArray$iv, "<get-values>(...)");
        final DevOptionHandler[] optionHandlers = (DevOptionHandler[]) $this$toTypedArray$iv.toArray(new DevOptionHandler[0]);
        final Activity context4 = this.reactInstanceDevHelper.getCurrentActivity();
        if (context4 == null || context4.isFinishing()) {
            FLog.e(ReactConstants.TAG, "Unable to launch dev options menu because react activity isn't available");
            return;
        }
        LinearLayout header = new LinearLayout(context4);
        header.setOrientation(1);
        TextView $this$showDevOptionsDialog_u24lambda_u2423 = new TextView(context4);
        $this$showDevOptionsDialog_u24lambda_u2423.setText(context4.getString(R.string.catalyst_dev_menu_header));
        $this$showDevOptionsDialog_u24lambda_u2423.setPadding(0, 50, 0, 0);
        $this$showDevOptionsDialog_u24lambda_u2423.setGravity(17);
        $this$showDevOptionsDialog_u24lambda_u2423.setTextSize(16.0f);
        $this$showDevOptionsDialog_u24lambda_u2423.setTypeface($this$showDevOptionsDialog_u24lambda_u2423.getTypeface(), 1);
        header.addView($this$showDevOptionsDialog_u24lambda_u2423);
        String jsExecutorDescription = getJSExecutorDescription();
        if (jsExecutorDescription != null) {
            TextView $this$showDevOptionsDialog_u24lambda_u2424 = new TextView(context4);
            $this$showDevOptionsDialog_u24lambda_u2424.setText(context4.getString(R.string.catalyst_dev_menu_sub_header, new Object[]{jsExecutorDescription}));
            $this$showDevOptionsDialog_u24lambda_u2424.setPadding(0, 20, 0, 0);
            $this$showDevOptionsDialog_u24lambda_u2424.setGravity(17);
            $this$showDevOptionsDialog_u24lambda_u2424.setTextSize(14.0f);
            header.addView($this$showDevOptionsDialog_u24lambda_u2424);
        }
        Collection $this$toTypedArray$iv2 = options.keySet();
        Intrinsics.checkNotNullExpressionValue($this$toTypedArray$iv2, "<get-keys>(...)");
        final String[] strArr = (String[]) $this$toTypedArray$iv2.toArray(new String[0]);
        ListAdapter adapter = new ArrayAdapter<String>(context4, disabledItemKeys, this, strArr) { // from class: com.facebook.react.devsupport.DevSupportManagerBase$showDevOptionsDialog$adapter$1
            final /* synthetic */ Activity $context;
            final /* synthetic */ Set<String> $disabledItemKeys;
            final /* synthetic */ DevSupportManagerBase this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context4, android.R.layout.simple_list_item_1, strArr);
                this.$context = context4;
                this.$disabledItemKeys = disabledItemKeys;
                this.this$0 = this;
            }

            @Override // android.widget.BaseAdapter, android.widget.ListAdapter
            public boolean areAllItemsEnabled() {
                return false;
            }

            @Override // android.widget.BaseAdapter, android.widget.ListAdapter
            public boolean isEnabled(int position) {
                return !this.$disabledItemKeys.contains(getItem(position));
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View $this$getView_u24lambda_u240 = super.getView(position, convertView, parent);
                Intrinsics.checkNotNullExpressionValue($this$getView_u24lambda_u240, "getView(...)");
                DevSupportManagerBase devSupportManagerBase = this.this$0;
                Activity activity = this.$context;
                $this$getView_u24lambda_u240.setEnabled(isEnabled(position));
                if ($this$getView_u24lambda_u240 instanceof TextView) {
                    ((TextView) $this$getView_u24lambda_u240).setTextColor(((TextView) $this$getView_u24lambda_u240).isEnabled() ? devSupportManagerBase.safeGetDefaultTextColor(activity) : devSupportManagerBase.safeGetTextColorSecondary(activity));
                }
                return $this$getView_u24lambda_u240;
            }
        };
        this.devOptionsDialog = new AlertDialog.Builder(context4).setCustomTitle(header).setAdapter(adapter, new DialogInterface.OnClickListener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DevSupportManagerBase.showDevOptionsDialog$lambda$25(optionHandlers, this, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.devOptionsDialog = null;
            }
        }).create();
        AlertDialog alertDialog2 = this.devOptionsDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
        if (Build.VERSION.SDK_INT <= 30 && (alertDialog = this.devOptionsDialog) != null && (listView = alertDialog.getListView()) != null) {
            DisplayMetrics displayMetrics = context4.getResources().getDisplayMetrics();
            int maxHeight = (int) (((double) displayMetrics.heightPixels) * 0.7d);
            ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
            }
            layoutParams.height = maxHeight;
            listView.setLayoutParams(layoutParams);
        }
        ReactContext reactContext = this.currentReactContext;
        if (reactContext == null || (rCTNativeAppEventEmitter = (RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)) == null) {
            return;
        }
        rCTNativeAppEventEmitter.emit("RCTDevMenuShown", null);
    }

    static final void showDevOptionsDialog$lambda$8(DevSupportManagerBase this$0) {
        if (!this$0.devSettings.isJSDevModeEnabled() && this$0.devSettings.isHotModuleReplacementEnabled()) {
            Toast.makeText(this$0.applicationContext, this$0.applicationContext.getString(R.string.catalyst_hot_reloading_auto_disable), 1).show();
            this$0.devSettings.setHotModuleReplacementEnabled(false);
        }
        this$0.handleReloadJS();
    }

    static final void showDevOptionsDialog$lambda$12$lambda$11(DevSupportManagerBase this$0) {
        PerfMonitorInspectorTarget target;
        if ((this$0.reactInstanceDevHelper instanceof PerfMonitorDevHelper) && (target = ((PerfMonitorDevHelper) this$0.reactInstanceDevHelper).getInspectorTarget()) != null && !target.pauseAndAnalyzeBackgroundTrace()) {
            this$0.openDebugger(DebuggerFrontendPanelName.PERFORMANCE.toString());
        }
    }

    static final void showDevOptionsDialog$lambda$13(DevSupportManagerBase this$0) {
        PerfMonitorInspectorTarget inspectorTarget;
        if (!(this$0.reactInstanceDevHelper instanceof PerfMonitorDevHelper) || (inspectorTarget = ((PerfMonitorDevHelper) this$0.reactInstanceDevHelper).getInspectorTarget()) == null) {
            return;
        }
        inspectorTarget.resumeBackgroundTrace();
    }

    static final void showDevOptionsDialog$lambda$14() {
    }

    static final void showDevOptionsDialog$lambda$15(DevSupportManagerBase this$0) {
        PerfMonitorOverlayManager perfMonitorOverlayManager = this$0.perfMonitorOverlayManager;
        if (perfMonitorOverlayManager != null) {
            perfMonitorOverlayManager.disable();
        }
    }

    static final void showDevOptionsDialog$lambda$16(DevSupportManagerBase this$0) {
        PerfMonitorOverlayManager perfMonitorOverlayManager = this$0.perfMonitorOverlayManager;
        if (perfMonitorOverlayManager != null) {
            perfMonitorOverlayManager.enable();
        }
    }

    static final void showDevOptionsDialog$lambda$18(final DevSupportManagerBase this$0) {
        Activity context = this$0.reactInstanceDevHelper.getCurrentActivity();
        if (context == null || context.isFinishing()) {
            FLog.e(ReactConstants.TAG, "Unable to launch change bundle location because react activity is not available");
        } else {
            ChangeBundleLocationDialog.INSTANCE.show(context, this$0.devSettings, new ChangeBundleLocationDialog.ChangeBundleLocationDialogListener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda4
                @Override // com.facebook.react.devsupport.ChangeBundleLocationDialog.ChangeBundleLocationDialogListener
                public final void onClick(String str) {
                    DevSupportManagerBase.showDevOptionsDialog$lambda$18$lambda$17(this.f$0, str);
                }
            });
        }
    }

    static final void showDevOptionsDialog$lambda$18$lambda$17(DevSupportManagerBase this$0, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this$0.devSettings.getPackagerConnectionSettings().setDebugServerHost(host);
        this$0.handleReloadJS();
    }

    static final void showDevOptionsDialog$lambda$19(DevSupportManagerBase this$0) {
        this$0.devSettings.setElementInspectorEnabled(!this$0.devSettings.isElementInspectorEnabled());
        this$0.reactInstanceDevHelper.toggleElementInspector();
    }

    static final void showDevOptionsDialog$lambda$20(DevSupportManagerBase this$0) {
        boolean nextEnabled = !this$0.devSettings.isHotModuleReplacementEnabled();
        this$0.devSettings.setHotModuleReplacementEnabled(nextEnabled);
        ReactContext reactContext = this$0.currentReactContext;
        if (reactContext != null) {
            if (nextEnabled) {
                HMRClient hMRClient = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient != null) {
                    hMRClient.enable();
                }
            } else {
                HMRClient hMRClient2 = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient2 != null) {
                    hMRClient2.disable();
                }
            }
        }
        if (nextEnabled && !this$0.devSettings.isJSDevModeEnabled()) {
            Toast.makeText(this$0.applicationContext, this$0.applicationContext.getString(R.string.catalyst_hot_reloading_auto_enable), 1).show();
            this$0.devSettings.setJSDevModeEnabled(true);
            this$0.handleReloadJS();
        }
    }

    static final void showDevOptionsDialog$lambda$21(DevSupportManagerBase this$0) {
        if (!this$0.devSettings.isFpsDebugEnabled()) {
            Context context = this$0.reactInstanceDevHelper.getCurrentActivity();
            if (context == null) {
                FLog.e(ReactConstants.TAG, "Unable to get reference to react activity");
            } else {
                DebugOverlayController.INSTANCE.requestPermission(context);
            }
        }
        this$0.devSettings.setFpsDebugEnabled(!this$0.devSettings.isFpsDebugEnabled());
    }

    static final void showDevOptionsDialog$lambda$22(DevSupportManagerBase this$0) {
        Intent intent = new Intent(this$0.applicationContext, (Class<?>) DevSettingsActivity.class);
        intent.setFlags(268435456);
        this$0.applicationContext.startActivity(intent);
    }

    static final void showDevOptionsDialog$lambda$25(DevOptionHandler[] $optionHandlers, DevSupportManagerBase this$0, DialogInterface dialogInterface, int which) {
        $optionHandlers[which].onOptionSelected();
        this$0.devOptionsDialog = null;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void onNewReactContextCreated(ReactContext reactContext) {
        PerfMonitorInspectorTarget inspectorTarget;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        if (!this.perfMonitorInitialized && (this.reactInstanceDevHelper instanceof PerfMonitorDevHelper)) {
            PerfMonitorOverlayManager manager = this.perfMonitorOverlayManager;
            if (manager != null && (inspectorTarget = ((PerfMonitorDevHelper) this.reactInstanceDevHelper).getInspectorTarget()) != null) {
                inspectorTarget.addPerfMonitorListener(manager);
            }
            if (this.isPackagerConnected) {
                PerfMonitorOverlayManager perfMonitorOverlayManager = this.perfMonitorOverlayManager;
                if (perfMonitorOverlayManager != null) {
                    perfMonitorOverlayManager.enable();
                }
                PerfMonitorOverlayManager perfMonitorOverlayManager2 = this.perfMonitorOverlayManager;
                if (perfMonitorOverlayManager2 != null) {
                    perfMonitorOverlayManager2.startBackgroundTrace();
                }
            }
            this.perfMonitorInitialized = true;
        }
        resetCurrentContext(reactContext);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void onReactInstanceDestroyed(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        if (reactContext == this.currentReactContext) {
            resetCurrentContext(null);
        }
        System.gc();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public boolean hasUpToDateJSBundleInCache() {
        if (this.isDevSupportEnabled && this.jsBundleDownloadedFile.exists()) {
            try {
                String packageName = this.applicationContext.getPackageName();
                PackageManager packageManager = this.applicationContext.getPackageManager();
                if (packageManager != null) {
                    PackageInfo thisPackage = packageManager.getPackageInfo(packageName, 0);
                    if (this.jsBundleDownloadedFile.lastModified() > thisPackage.lastUpdateTime) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format(Locale.US, EXOPACKAGE_LOCATION_FORMAT, Arrays.copyOf(new Object[]{packageName}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        File exopackageDir = new File(str);
                        return !exopackageDir.exists() || this.jsBundleDownloadedFile.lastModified() > exopackageDir.lastModified();
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                FLog.e(ReactConstants.TAG, "DevSupport is unable to get current app info");
            }
        }
        return false;
    }

    private final void resetCurrentContext(ReactContext reactContext) {
        String path;
        if (this.currentReactContext == reactContext) {
            return;
        }
        this.currentReactContext = reactContext;
        DebugOverlayController debugOverlayController = this.debugOverlayController;
        if (debugOverlayController != null) {
            debugOverlayController.setFpsDebugViewVisible(false);
        }
        if (reactContext != null) {
            this.debugOverlayController = new DebugOverlayController(reactContext);
        }
        if (reactContext != null) {
            try {
                URL sourceUrl = new URL(getSourceUrl());
                String path2 = sourceUrl.getPath();
                if (path2 == null) {
                    path = path2;
                } else {
                    String path3 = path2.substring(1);
                    Intrinsics.checkNotNullExpressionValue(path3, "substring(...)");
                    path = path3;
                }
                String host = sourceUrl.getHost();
                String scheme = sourceUrl.getProtocol();
                int port = sourceUrl.getPort() != -1 ? sourceUrl.getPort() : sourceUrl.getDefaultPort();
                ((HMRClient) reactContext.getJSModule(HMRClient.class)).setup("android", path, host, port, this.devSettings.isHotModuleReplacementEnabled(), scheme);
            } catch (MalformedURLException e) {
                showNewJavaError(e.getMessage(), e);
            }
        }
        reloadSettings();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void reloadSettings() {
        if (UiThreadUtil.isOnUiThread()) {
            reload();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.reload();
                }
            });
        }
    }

    private final void showDevLoadingViewForUrl(String bundleUrl) {
        try {
            URL parsedURL = new URL(bundleUrl);
            int port = parsedURL.getPort() != -1 ? parsedURL.getPort() : parsedURL.getDefaultPort();
            DevLoadingViewManager devLoadingViewManager = this.devLoadingViewManager;
            if (devLoadingViewManager != null) {
                String string = this.applicationContext.getString(R.string.catalyst_loading_from_url, parsedURL.getHost() + ":" + port);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                devLoadingViewManager.showMessage(string);
            }
            this.devLoadingViewVisible = true;
        } catch (MalformedURLException e) {
            FLog.e(ReactConstants.TAG, "Bundle url format is invalid. \n\n" + e);
        }
    }

    protected final void showDevLoadingViewForRemoteJSEnabled() {
        DevLoadingViewManager devLoadingViewManager = this.devLoadingViewManager;
        if (devLoadingViewManager != null) {
            String string = this.applicationContext.getString(R.string.catalyst_debug_connecting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            devLoadingViewManager.showMessage(string);
        }
        this.devLoadingViewVisible = true;
    }

    protected final void hideDevLoadingView() {
        DevLoadingViewManager devLoadingViewManager = this.devLoadingViewManager;
        if (devLoadingViewManager != null) {
            devLoadingViewManager.hide();
        }
        this.devLoadingViewVisible = false;
    }

    public final void fetchSplitBundleAndCreateBundleLoader(String bundlePath, final CallbackWithBundleLoader callback) {
        Intrinsics.checkNotNullParameter(bundlePath, "bundlePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String bundleUrl = this.devServerHelper.getDevServerSplitBundleURL(bundlePath);
        final File bundleFile = new File(this.jsSplitBundlesDir, new Regex("/").replace(bundlePath, "_") + ".jsbundle");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DevSupportManagerBase.fetchSplitBundleAndCreateBundleLoader$lambda$31(this.f$0, bundleUrl, bundleFile, callback);
            }
        });
    }

    static final void fetchSplitBundleAndCreateBundleLoader$lambda$31(DevSupportManagerBase this$0, String $bundleUrl, File $bundleFile, CallbackWithBundleLoader $callback) {
        this$0.showSplitBundleDevLoadingView($bundleUrl);
        DevServerHelper.downloadBundleFromURL$default(this$0.devServerHelper, new DevSupportManagerBase$fetchSplitBundleAndCreateBundleLoader$1$1(this$0, $bundleUrl, $bundleFile, $callback), $bundleFile, $bundleUrl, null, null, 16, null);
    }

    private final void showSplitBundleDevLoadingView(String bundleUrl) {
        showDevLoadingViewForUrl(bundleUrl);
        this.pendingJSSplitBundleRequests++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideSplitBundleDevLoadingView() {
        this.pendingJSSplitBundleRequests--;
        if (this.pendingJSSplitBundleRequests == 0) {
            hideDevLoadingView();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void isPackagerRunning(final PackagerStatusCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Runnable checkPackagerRunning = new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.devServerHelper.isPackagerRunning(callback);
            }
        };
        DevSupportManager.PackagerLocationCustomizer packagerLocationCustomizer = this.packagerLocationCustomizer;
        if (packagerLocationCustomizer != null) {
            packagerLocationCustomizer.run(checkPackagerRunning);
        } else {
            checkPackagerRunning.run();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public File downloadBundleResourceFromUrlSync(String resourceURL, File outputFile) {
        Intrinsics.checkNotNullParameter(resourceURL, "resourceURL");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        return this.devServerHelper.downloadBundleResourceFromUrlSync(resourceURL, outputFile);
    }

    private final void updateLastErrorInfo(String message, StackFrame[] stack, int errorCookie, ErrorType errorType) {
        this.lastErrorTitle = message;
        this.lastErrorStack = stack;
        this.lastErrorCookie = errorCookie;
        this.lastErrorType = errorType;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void reloadJSFromServer(String bundleURL, final BundleLoadCallback callback) {
        Intrinsics.checkNotNullParameter(bundleURL, "bundleURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_START);
        showDevLoadingViewForUrl(bundleURL);
        final BundleDownloader.BundleInfo bundleInfo = new BundleDownloader.BundleInfo();
        DevServerHelper.downloadBundleFromURL$default(this.devServerHelper, new DevBundleDownloadListener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase.reloadJSFromServer.1
            @Override // com.facebook.react.devsupport.interfaces.DevBundleDownloadListener
            public void onSuccess() {
                DevSupportManagerBase.this.hideDevLoadingView();
                DevBundleDownloadListener devBundleDownloadListener = DevSupportManagerBase.this.devBundleDownloadListener;
                if (devBundleDownloadListener != null) {
                    devBundleDownloadListener.onSuccess();
                }
                ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_END, bundleInfo.toJSONString());
                callback.onSuccess();
            }

            @Override // com.facebook.react.devsupport.interfaces.DevBundleDownloadListener
            public void onProgress(String status, Integer done, Integer total, Integer percent) {
                DevLoadingViewManager devLoadingViewManager = DevSupportManagerBase.this.getDevLoadingViewManager();
                if (devLoadingViewManager != null) {
                    devLoadingViewManager.updateProgress(status, done, total, percent);
                }
                DevBundleDownloadListener devBundleDownloadListener = DevSupportManagerBase.this.devBundleDownloadListener;
                if (devBundleDownloadListener != null) {
                    devBundleDownloadListener.onProgress(status, done, total, percent);
                }
            }

            @Override // com.facebook.react.devsupport.interfaces.DevBundleDownloadListener
            public void onFailure(Exception cause) {
                Intrinsics.checkNotNullParameter(cause, "cause");
                DevSupportManagerBase.this.hideDevLoadingView();
                DevBundleDownloadListener devBundleDownloadListener = DevSupportManagerBase.this.devBundleDownloadListener;
                if (devBundleDownloadListener != null) {
                    devBundleDownloadListener.onFailure(cause);
                }
                FLog.e(ReactConstants.TAG, "Unable to download JS bundle", cause);
                DevSupportManagerBase.this.reportBundleLoadingFailure(cause);
                callback.onError(cause);
            }
        }, this.jsBundleDownloadedFile, bundleURL, bundleInfo, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportBundleLoadingFailure(final Exception cause) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DevSupportManagerBase.reportBundleLoadingFailure$lambda$33(cause, this);
            }
        });
    }

    static final void reportBundleLoadingFailure$lambda$33(Exception $cause, DevSupportManagerBase this$0) {
        if ($cause instanceof DebugServerException) {
            this$0.showNewJavaError($cause.getMessage(), $cause);
        } else {
            this$0.showNewJavaError(this$0.applicationContext.getString(R.string.catalyst_reload_error), $cause);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void startInspector() {
        if (this.isDevSupportEnabled) {
            this.devServerHelper.openInspectorConnection();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void stopInspector() {
        this.devServerHelper.closeInspectorConnection();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setHotModuleReplacementEnabled(final boolean isHotModuleReplacementEnabled) {
        if (!this.isDevSupportEnabled) {
            return;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                DevSupportManagerBase.setHotModuleReplacementEnabled$lambda$34(this.f$0, isHotModuleReplacementEnabled);
            }
        });
    }

    static final void setHotModuleReplacementEnabled$lambda$34(DevSupportManagerBase this$0, boolean $isHotModuleReplacementEnabled) {
        this$0.devSettings.setHotModuleReplacementEnabled($isHotModuleReplacementEnabled);
        this$0.handleReloadJS();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setFpsDebugEnabled(final boolean isFpsDebugEnabled) {
        if (!this.isDevSupportEnabled) {
            return;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.devSettings.setFpsDebugEnabled(isFpsDebugEnabled);
            }
        });
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void toggleElementInspector() {
        if (!this.isDevSupportEnabled) {
            return;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                DevSupportManagerBase.toggleElementInspector$lambda$36(this.f$0);
            }
        });
    }

    static final void toggleElementInspector$lambda$36(DevSupportManagerBase this$0) {
        this$0.devSettings.setElementInspectorEnabled(!this$0.devSettings.isElementInspectorEnabled());
        this$0.reactInstanceDevHelper.toggleElementInspector();
    }

    private final void startShakeDetector() {
        Object systemService = this.applicationContext.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.shakeDetector.start(sensorManager);
        this.isShakeDetectorStarted = true;
    }

    private final void stopShakeDetector() {
        this.shakeDetector.stop();
        this.isShakeDetectorStarted = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reload() {
        DevLoadingViewManager devLoadingViewManager;
        UiThreadUtil.assertOnUiThread();
        boolean z = this.isDevSupportEnabled;
        DebugOverlayController debugOverlayController = this.debugOverlayController;
        if (z) {
            if (debugOverlayController != null) {
                debugOverlayController.setFpsDebugViewVisible(this.devSettings.isFpsDebugEnabled());
            }
            if (!this.isShakeDetectorStarted && getShakeGestureEnabled()) {
                startShakeDetector();
            }
            if (!this.isReceiverRegistered) {
                IntentFilter filter = new IntentFilter();
                filter.addAction(INSTANCE.getReloadAppAction(this.applicationContext));
                compatRegisterReceiver(this.applicationContext, this.reloadAppBroadcastReceiver, filter, true);
                this.isReceiverRegistered = true;
            }
            if (this.devLoadingViewVisible && (devLoadingViewManager = this.devLoadingViewManager) != null) {
                devLoadingViewManager.showMessage("Reloading...");
            }
            this.devServerHelper.openPackagerConnection(getClass().getSimpleName(), new AnonymousClass1());
            return;
        }
        if (debugOverlayController != null) {
            debugOverlayController.setFpsDebugViewVisible(false);
        }
        if (this.isShakeDetectorStarted) {
            stopShakeDetector();
        }
        if (this.isReceiverRegistered) {
            this.applicationContext.unregisterReceiver(this.reloadAppBroadcastReceiver);
            this.isReceiverRegistered = false;
        }
        hideRedboxDialog();
        hideDevOptionsDialog();
        DevLoadingViewManager devLoadingViewManager2 = this.devLoadingViewManager;
        if (devLoadingViewManager2 != null) {
            devLoadingViewManager2.hide();
        }
        PerfMonitorOverlayManager perfMonitorOverlayManager = this.perfMonitorOverlayManager;
        if (perfMonitorOverlayManager != null) {
            perfMonitorOverlayManager.disable();
        }
        this.devServerHelper.closePackagerConnection();
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.DevSupportManagerBase$reload$1, reason: invalid class name */
    /* JADX INFO: compiled from: DevSupportManagerBase.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0016\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/facebook/react/devsupport/DevSupportManagerBase$reload$1", "Lcom/facebook/react/devsupport/DevServerHelper$PackagerCommandListener;", "onPackagerConnected", "", "onPackagerDisconnected", "onPackagerReloadCommand", "onPackagerDevMenuCommand", "customCommandHandlers", "", "", "Lcom/facebook/react/packagerconnection/RequestHandler;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements DevServerHelper.PackagerCommandListener {
        AnonymousClass1() {
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerConnected() {
            DevSupportManagerBase.this.isPackagerConnected = true;
            PerfMonitorOverlayManager perfMonitorOverlayManager = DevSupportManagerBase.this.perfMonitorOverlayManager;
            if (perfMonitorOverlayManager != null) {
                perfMonitorOverlayManager.enable();
            }
            PerfMonitorOverlayManager perfMonitorOverlayManager2 = DevSupportManagerBase.this.perfMonitorOverlayManager;
            if (perfMonitorOverlayManager2 != null) {
                perfMonitorOverlayManager2.startBackgroundTrace();
            }
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerDisconnected() {
            DevSupportManagerBase.this.isPackagerConnected = false;
            PerfMonitorOverlayManager perfMonitorOverlayManager = DevSupportManagerBase.this.perfMonitorOverlayManager;
            if (perfMonitorOverlayManager != null) {
                perfMonitorOverlayManager.disable();
            }
            PerfMonitorOverlayManager perfMonitorOverlayManager2 = DevSupportManagerBase.this.perfMonitorOverlayManager;
            if (perfMonitorOverlayManager2 != null) {
                perfMonitorOverlayManager2.stopBackgroundTrace();
            }
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerReloadCommand() {
            if (!InspectorFlags.getFuseboxEnabled()) {
                DevSupportManagerBase.this.getDevServerHelper().disableDebugger();
            }
            final DevSupportManagerBase devSupportManagerBase = DevSupportManagerBase.this;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$reload$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    devSupportManagerBase.handleReloadJS();
                }
            });
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerDevMenuCommand() {
            final DevSupportManagerBase devSupportManagerBase = DevSupportManagerBase.this;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$reload$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    devSupportManagerBase.showDevOptionsDialog();
                }
            });
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public Map<String, RequestHandler> customCommandHandlers() {
            return DevSupportManagerBase.this.customPackagerCommandHandlers;
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setPackagerLocationCustomizer(DevSupportManager.PackagerLocationCustomizer packagerLocationCustomizer) {
        Intrinsics.checkNotNullParameter(packagerLocationCustomizer, "packagerLocationCustomizer");
        this.packagerLocationCustomizer = packagerLocationCustomizer;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public SurfaceDelegate createSurfaceDelegate(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        SurfaceDelegateFactory surfaceDelegateFactory = this.surfaceDelegateFactory;
        if (surfaceDelegateFactory != null) {
            return surfaceDelegateFactory.createSurfaceDelegate(moduleName);
        }
        return null;
    }

    private final void compatRegisterReceiver(Context context, BroadcastReceiver receiver, IntentFilter filter, boolean exported) {
        if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
            context.registerReceiver(receiver, filter, exported ? 2 : 4);
        } else {
            context.registerReceiver(receiver, filter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ColorStateList safeGetDefaultTextColor(Context context) {
        ColorStateList defaultTextColor = DefaultStyleValuesUtil.getDefaultTextColor(context);
        if (defaultTextColor != null) {
            return defaultTextColor;
        }
        if (UiModeUtils.isDarkMode(context)) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(-1);
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            return colorStateListValueOf;
        }
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(-16777216);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf2, "valueOf(...)");
        return colorStateListValueOf2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ColorStateList safeGetTextColorSecondary(Context context) {
        ColorStateList textColorSecondary = DefaultStyleValuesUtil.getTextColorSecondary(context);
        if (textColorSecondary != null) {
            return textColorSecondary;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-7829368);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        return colorStateListValueOf;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void openDebugger(String panel) {
        this.devServerHelper.openDebugger(this.currentReactContext, this.applicationContext.getString(R.string.catalyst_open_debugger_error), panel);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showPausedInDebuggerOverlay(String message, DevSupportManager.PausedInDebuggerOverlayCommandListener listener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager = this.pausedInDebuggerOverlayManager;
        if (pausedInDebuggerOverlayManager != null) {
            pausedInDebuggerOverlayManager.showPausedInDebuggerOverlay(message, listener);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void hidePausedInDebuggerOverlay() {
        PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager = this.pausedInDebuggerOverlayManager;
        if (pausedInDebuggerOverlayManager != null) {
            pausedInDebuggerOverlayManager.hidePausedInDebuggerOverlay();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setAdditionalOptionForPackager(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.devSettings.getPackagerConnectionSettings().setAdditionalOptionForPackager(name, value);
    }

    public final void setTracingStateProvider$ReactAndroid(TracingStateProvider provider) {
        this.tracingStateProvider = provider;
    }

    /* JADX INFO: compiled from: DevSupportManagerBase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/facebook/react/devsupport/DevSupportManagerBase$Companion;", "", "<init>", "()V", "JAVA_ERROR_COOKIE", "", "JSEXCEPTION_ERROR_COOKIE", "RELOAD_APP_ACTION_SUFFIX", "", "EXOPACKAGE_LOCATION_FORMAT", "getReloadAppAction", "context", "Landroid/content/Context;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getReloadAppAction(Context context) {
            return context.getPackageName() + DevSupportManagerBase.RELOAD_APP_ACTION_SUFFIX;
        }
    }
}
