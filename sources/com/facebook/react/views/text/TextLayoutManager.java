package com.facebook.react.views.text;

import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.window.reflection.WindowExtensionsConstants;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.text.internal.span.CustomLetterSpacingSpan;
import com.facebook.react.views.text.internal.span.CustomLineHeightSpan;
import com.facebook.react.views.text.internal.span.CustomStyleSpan;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactClickableSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactFragmentIndexSpan;
import com.facebook.react.views.text.internal.span.ReactLinkSpan;
import com.facebook.react.views.text.internal.span.ReactOpacitySpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactTagSpan;
import com.facebook.react.views.text.internal.span.ReactTextPaintHolderSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.facebook.react.views.text.internal.span.ShadowStyleSpan;
import com.facebook.react.views.text.internal.span.TextEffectSpan;
import com.facebook.react.views.text.internal.span.TextInlineViewPlaceholderSpan;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TextLayoutManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u009f\u0001 \u0001¡\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020#J\u000e\u0010.\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005J\u000e\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u000201J\u0012\u00102\u001a\u0004\u0018\u00010\u001a2\u0006\u00100\u001a\u000201H\u0002J\u0012\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u001aH\u0002J\"\u00105\u001a\u0002062\u0006\u00100\u001a\u0002012\u0006\u00107\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u00108\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\u0006\u00107\u001a\u00020#H\u0007JJ\u00109\u001a\u00020+2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u0002012\u0006\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020B0A2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J4\u0010G\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u0002012\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J\u0015\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKJ \u0010L\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u00100\u001a\u0002012\b\u0010M\u001a\u0004\u0018\u00010NJ(\u0010L\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\b\u0010M\u001a\u0004\u0018\u00010NJ1\u0010L\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u00100\u001a\u0002012\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010E\u001a\u0004\u0018\u00010FH\u0000¢\u0006\u0002\bOJ9\u0010L\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010E\u001a\u0004\u0018\u00010FH\u0000¢\u0006\u0002\bOJ@\u0010P\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u0002012\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010C\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0002Jl\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020#2\b\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00052\u0006\u0010]\u001a\u0002062\u0006\u0010^\u001a\u00020\u00052\b\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010a\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\u001dH\u0002JZ\u0010c\u001a\u00020R2\u0006\u0010S\u001a\u00020#2\u0006\u0010d\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00052\u0006\u0010]\u001a\u0002062\u0006\u0010^\u001a\u00020\u00052\b\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010a\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\u001dH\u0002J-\u0010e\u001a\u00020+2\u0006\u0010b\u001a\u00020\u001d2\u0006\u0010f\u001a\u00020g2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0005H\u0001¢\u0006\u0002\bhJ \u0010i\u001a\u00020\u001d2\u0006\u0010f\u001a\u00020g2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0005H\u0002J \u0010j\u001a\u00020\u001d2\u0006\u0010f\u001a\u00020g2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0005H\u0002J^\u0010k\u001a\u00020R2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\u0006\u0010l\u001a\u0002012\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\b\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0002JH\u0010Q\u001a\u00020o2\u0006\u0010S\u001a\u00020#2\u0006\u0010b\u001a\u00020\u001d2\u0006\u00100\u001a\u0002012\u0006\u0010l\u001a\u0002012\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020YH\u0002JV\u0010p\u001a\u00020q2\u0006\u0010:\u001a\u00020;2\u0006\u00100\u001a\u00020r2\u0006\u0010l\u001a\u00020r2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\b\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0007J^\u0010p\u001a\u00020q2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u00020r2\u0006\u0010l\u001a\u00020r2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\b\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0007Jp\u0010s\u001a\u00020+2\u0006\u0010S\u001a\u00020#2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\u0006\u0010t\u001a\u00020W2\u0006\u0010u\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00052\u0006\u0010]\u001a\u0002062\u0006\u0010^\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\u001dH\u0007J`\u0010v\u001a\u00020w2\u0006\u0010:\u001a\u00020;2\u0006\u00100\u001a\u0002012\u0006\u0010l\u001a\u0002012\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010x\u001a\u0004\u0018\u00010y2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0007Jh\u0010v\u001a\u00020w2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\u0006\u0010l\u001a\u0002012\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010x\u001a\u0004\u0018\u00010y2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0007J0\u0010z\u001a\u00020y2\u0006\u0010{\u001a\u00020q2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020YH\u0007J0\u0010|\u001a\u00020W2\u0006\u0010}\u001a\u00020R2\u0006\u0010l\u001a\u00020r2\u0006\u0010m\u001a\u00020W2\u0006\u0010~\u001a\u00020Y2\u0006\u0010u\u001a\u00020\u0005H\u0002J\u0018\u0010\u007f\u001a\u00020\u00052\u0006\u0010}\u001a\u00020R2\u0006\u0010u\u001a\u00020\u0005H\u0002J3\u0010\u0080\u0001\u001a\u00020W2\u0006\u0010}\u001a\u00020R2\u0007\u0010S\u001a\u00030\u0081\u00012\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0007\u0010\u0082\u0001\u001a\u00020\u0005H\u0002J*\u0010\u0083\u0001\u001a\u00020W2\u0006\u0010}\u001a\u00020R2\u0006\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020Y2\u0007\u0010\u0082\u0001\u001a\u00020\u0005H\u0002JH\u0010\u0084\u0001\u001a\u00020\u00052\u0006\u0010}\u001a\u00020R2\u0007\u0010S\u001a\u00030\u0081\u00012\u0007\u0010\u0085\u0001\u001a\u00020W2\u0007\u0010\u0082\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u00052\u0007\u0010\u0087\u0001\u001a\u00020W2\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0002JI\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020;2\u0006\u00100\u001a\u0002012\u0006\u0010l\u001a\u0002012\u0006\u0010V\u001a\u00020W2\u0006\u0010m\u001a\u00020W2\b\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0007JQ\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u0002012\u0006\u0010l\u001a\u0002012\u0006\u0010V\u001a\u00020W2\u0006\u0010m\u001a\u00020W2\b\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0007J\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010U2\u0006\u0010S\u001a\u00020#2\u0006\u0010b\u001a\u00020\u001dH\u0002J\u0017\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001aH\u0002J\u0014\u0010\u0091\u0001\u001a\u00030\u0092\u00012\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0002J\u0014\u0010\u0095\u0001\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0002J%\u0010\u0099\u0001\u001a\u00020+2\b\u0010\u009a\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u001a2\u0007\u0010\u009c\u0001\u001a\u00020\u0001H\u0002J\u001c\u0010\u009d\u0001\u001a\u00020+2\b\u0010\u009e\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010$\u001a\u0004\u0018\u00010%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'¨\u0006¢\u0001"}, d2 = {"Lcom/facebook/react/views/text/TextLayoutManager;", "", "<init>", "()V", "AS_KEY_HASH", "", "AS_KEY_STRING", "AS_KEY_FRAGMENTS", "AS_KEY_CACHE_ID", "AS_KEY_BASE_ATTRIBUTES", "FR_KEY_STRING", "FR_KEY_REACT_TAG", "FR_KEY_IS_ATTACHMENT", "FR_KEY_WIDTH", "FR_KEY_HEIGHT", "FR_KEY_TEXT_ATTRIBUTES", "PA_KEY_MAX_NUMBER_OF_LINES", "PA_KEY_ELLIPSIZE_MODE", "PA_KEY_TEXT_BREAK_STRATEGY", "PA_KEY_ADJUST_FONT_SIZE_TO_FIT", "PA_KEY_INCLUDE_FONT_PADDING", "PA_KEY_HYPHENATION_FREQUENCY", "PA_KEY_MINIMUM_FONT_SIZE", "PA_KEY_MAXIMUM_FONT_SIZE", "PA_KEY_TEXT_ALIGN_VERTICAL", "TAG", "", "textPaintInstance", "Ljava/lang/ThreadLocal;", "Landroid/text/TextPaint;", "DEFAULT_INCLUDE_FONT_PADDING", "", "DEFAULT_ADJUST_FONT_SIZE_TO_FIT", "tagToSpannableCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/text/Spannable;", "setUseBoundsForWidthMethod", "Ljava/lang/reflect/Method;", "getSetUseBoundsForWidthMethod", "()Ljava/lang/reflect/Method;", "setUseBoundsForWidthMethod$delegate", "Lkotlin/Lazy;", "setCachedSpannableForTag", "", "reactTag", "sp", "deleteCachedSpannableForTag", "isRTL", "attributedString", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "getTextAlignmentAttr", "getTextJustificationMode", "alignmentAttr", "getTextAlignment", "Landroid/text/Layout$Alignment;", "spanned", "getTextGravity", "buildSpannableFromFragments", "assets", "Landroid/content/res/AssetManager;", "fontWeightAdjustment", "fragments", "sb", "Landroid/text/SpannableStringBuilder;", "ops", "", "Lcom/facebook/react/views/text/internal/span/SetSpanOperation;", "outputReactTags", "", "textEffectRegistry", "Lcom/facebook/react/views/text/TextEffectRegistry;", "buildSpannableFromFragmentsOptimized", "inlineViewSizeToPixels", "size", "", "inlineViewSizeToPixels$ReactAndroid", "getOrCreateSpannableForText", "reactTextViewManagerCallback", "Lcom/facebook/react/views/text/ReactTextViewManagerCallback;", "getOrCreateSpannableForText$ReactAndroid", "createSpannableFromAttributedString", "createLayout", "Landroid/text/Layout;", "text", "boring", "Landroid/text/BoringLayout$Metrics;", ViewProps.WIDTH, "", "widthYogaMeasureMode", "Lcom/facebook/yoga/YogaMeasureMode;", ViewProps.INCLUDE_FONT_PADDING, ViewProps.TEXT_BREAK_STRATEGY, "hyphenationFrequency", "alignment", "justificationMode", ViewProps.ELLIPSIZE_MODE, "Landroid/text/TextUtils$TruncateAt;", "maxNumberOfLines", "paint", "buildLayout", "layoutWidth", "updateTextPaint", "baseTextAttributes", "Lcom/facebook/react/views/text/TextAttributeProps;", "updateTextPaint$ReactAndroid", "scratchPaintWithAttributes", "newPaintWithAttributes", "createLayoutForMeasurement", "paragraphAttributes", ViewProps.HEIGHT, "heightYogaMeasureMode", "Lcom/facebook/react/views/text/TextLayoutManager$CreateLayoutResult;", "createPreparedLayout", "Lcom/facebook/react/views/text/PreparedLayout;", "Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "adjustSpannableFontToFit", "minimumFontSizeAttr", "maximumNumberOfLines", "measureText", "", "attachmentsPositions", "", "measurePreparedLayout", "preparedLayout", "getVerticalOffset", WindowExtensionsConstants.LAYOUT_PACKAGE, "heightMeasureMode", "calculateLineCount", "calculateWidth", "Landroid/text/Spanned;", "calculatedLineCount", "calculateHeight", "nextAttachmentMetrics", "calculatedWidth", ContextChain.TAG_INFRA, "verticalOffset", "metrics", "Lcom/facebook/react/views/text/TextLayoutManager$AttachmentMetrics;", "measureLines", "Lcom/facebook/react/bridge/WritableArray;", "assetManager", "isBoring", "jsonStringToReadableMap", "Lcom/facebook/react/bridge/ReadableMap;", "json", "jsonObjectToReadableMap", "Lcom/facebook/react/bridge/JavaOnlyMap;", "jsonObject", "Lorg/json/JSONObject;", "jsonArrayToReadableArray", "Lcom/facebook/react/bridge/JavaOnlyArray;", "jsonArray", "Lorg/json/JSONArray;", "putJsonValue", "map", "key", "value", "pushJsonValue", "array", "FragmentAttributes", "CreateLayoutResult", "AttachmentMetrics", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextLayoutManager {
    public static final int AS_KEY_BASE_ATTRIBUTES = 4;
    public static final int AS_KEY_CACHE_ID = 3;
    public static final int AS_KEY_FRAGMENTS = 2;
    public static final int AS_KEY_HASH = 0;
    public static final int AS_KEY_STRING = 1;
    private static final boolean DEFAULT_ADJUST_FONT_SIZE_TO_FIT = false;
    private static final boolean DEFAULT_INCLUDE_FONT_PADDING = true;
    public static final int FR_KEY_HEIGHT = 4;
    public static final int FR_KEY_IS_ATTACHMENT = 2;
    public static final int FR_KEY_REACT_TAG = 1;
    public static final int FR_KEY_STRING = 0;
    public static final int FR_KEY_TEXT_ATTRIBUTES = 5;
    public static final int FR_KEY_WIDTH = 3;
    public static final TextLayoutManager INSTANCE = new TextLayoutManager();
    public static final int PA_KEY_ADJUST_FONT_SIZE_TO_FIT = 3;
    public static final int PA_KEY_ELLIPSIZE_MODE = 1;
    public static final int PA_KEY_HYPHENATION_FREQUENCY = 5;
    public static final int PA_KEY_INCLUDE_FONT_PADDING = 4;
    public static final int PA_KEY_MAXIMUM_FONT_SIZE = 7;
    public static final int PA_KEY_MAX_NUMBER_OF_LINES = 0;
    public static final int PA_KEY_MINIMUM_FONT_SIZE = 6;
    public static final int PA_KEY_TEXT_ALIGN_VERTICAL = 8;
    public static final int PA_KEY_TEXT_BREAK_STRATEGY = 2;
    private static final String TAG;

    /* JADX INFO: renamed from: setUseBoundsForWidthMethod$delegate, reason: from kotlin metadata */
    private static final Lazy setUseBoundsForWidthMethod;
    private static final ConcurrentHashMap<Integer, Spannable> tagToSpannableCache;
    private static final ThreadLocal<TextPaint> textPaintInstance;

    /* JADX INFO: compiled from: TextLayoutManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[YogaMeasureMode.values().length];
            try {
                iArr2[YogaMeasureMode.EXACTLY.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[YogaMeasureMode.AT_MOST.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private TextLayoutManager() {
    }

    static {
        String simpleName = TextLayoutManager.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        textPaintInstance = new ThreadLocal<TextPaint>() { // from class: com.facebook.react.views.text.TextLayoutManager$textPaintInstance$1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public TextPaint initialValue() {
                return new TextPaint(1);
            }
        };
        tagToSpannableCache = new ConcurrentHashMap<>();
        setUseBoundsForWidthMethod = LazyKt.lazy(new Function0() { // from class: com.facebook.react.views.text.TextLayoutManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextLayoutManager.setUseBoundsForWidthMethod_delegate$lambda$0();
            }
        });
    }

    private final Method getSetUseBoundsForWidthMethod() {
        return (Method) setUseBoundsForWidthMethod.getValue();
    }

    static final Method setUseBoundsForWidthMethod_delegate$lambda$0() {
        try {
            return StaticLayout.Builder.class.getMethod("setUseBoundsForWidth", Boolean.TYPE);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    public final void setCachedSpannableForTag(int reactTag, Spannable sp) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        tagToSpannableCache.put(Integer.valueOf(reactTag), sp);
    }

    public final void deleteCachedSpannableForTag(int reactTag) {
        tagToSpannableCache.remove(Integer.valueOf(reactTag));
    }

    public final boolean isRTL(MapBuffer attributedString) {
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        if (!attributedString.contains(2)) {
            return false;
        }
        MapBuffer fragments = attributedString.getMapBuffer(2);
        if (fragments.getCount() == 0) {
            return false;
        }
        MapBuffer fragment = fragments.getMapBuffer(0);
        MapBuffer textAttributes = fragment.getMapBuffer(5);
        return textAttributes.contains(23) && TextAttributeProps.INSTANCE.getLayoutDirection(textAttributes.getString(23)) == 1;
    }

    private final String getTextAlignmentAttr(MapBuffer attributedString) {
        if (!attributedString.contains(2)) {
            return null;
        }
        MapBuffer fragments = attributedString.getMapBuffer(2);
        if (fragments.getCount() != 0) {
            MapBuffer fragment = fragments.getMapBuffer(0);
            MapBuffer textAttributes = fragment.getMapBuffer(5);
            if (textAttributes.contains(12)) {
                return textAttributes.getString(12);
            }
        }
        return null;
    }

    private final int getTextJustificationMode(String alignmentAttr) {
        if (Build.VERSION.SDK_INT < 26) {
            return -1;
        }
        if (alignmentAttr != null && Intrinsics.areEqual(alignmentAttr, "justified")) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Layout.Alignment getTextAlignment(MapBuffer attributedString, Spannable spanned, String alignmentAttr) {
        boolean isParagraphRTL = isRTL(attributedString);
        boolean isScriptRTL = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spanned, 0, spanned.length());
        boolean swapNormalAndOpposite = isParagraphRTL != isScriptRTL;
        Layout.Alignment alignment = swapNormalAndOpposite ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (alignmentAttr == null) {
            return alignment;
        }
        switch (alignmentAttr.hashCode()) {
            case -1364013995:
                if (alignmentAttr.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return alignment;
            case 100571:
                if (!alignmentAttr.equals(ViewProps.END)) {
                    return alignment;
                }
                break;
            case 108511772:
                if (!alignmentAttr.equals(ViewProps.RIGHT)) {
                    return alignment;
                }
                break;
            default:
                return alignment;
        }
        return swapNormalAndOpposite ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    @JvmStatic
    public static final int getTextGravity(MapBuffer attributedString, Spannable spanned) {
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(spanned, "spanned");
        String alignmentAttr = INSTANCE.getTextAlignmentAttr(attributedString);
        Layout.Alignment alignment = INSTANCE.getTextAlignment(attributedString, spanned, alignmentAttr);
        boolean swapLeftAndRight = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spanned, 0, spanned.length());
        switch (WhenMappings.$EnumSwitchMapping$0[alignment.ordinal()]) {
            case 1:
                return swapLeftAndRight ? 5 : 3;
            case 2:
                return swapLeftAndRight ? 3 : 5;
            case 3:
                return 1;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x022e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0239  */
    private final void buildSpannableFromFragments(AssetManager assets, int fontWeightAdjustment, MapBuffer fragments, SpannableStringBuilder sb, List<SetSpanOperation> ops, int[] outputReactTags, TextEffectRegistry textEffectRegistry) {
        List<TextAttributeProps.TextEffectEntry> list;
        int i;
        TextAttributeProps textAttributes;
        int pendingEffectStart;
        Integer backgroundColor;
        Integer color;
        List<TextAttributeProps.TextEffectEntry> list2;
        List<TextAttributeProps.TextEffectEntry> listEmptyList = CollectionsKt.emptyList();
        int pendingEffectStart2 = 0;
        int i2 = 0;
        int count = fragments.getCount();
        while (i2 < count) {
            MapBuffer fragment = fragments.getMapBuffer(i2);
            int start = sb.length();
            TextAttributeProps textAttributes2 = TextAttributeProps.INSTANCE.fromMapBuffer(fragment.getMapBuffer(5));
            sb.append((CharSequence) TextTransform.INSTANCE.apply(fragment.getString(0), textAttributes2.getTextTransform()));
            int end = sb.length();
            int reactTag = fragment.contains(1) ? fragment.getInt(1) : -1;
            if (fragment.contains(2) && fragment.getBoolean(2)) {
                i = count;
                textAttributes = textAttributes2;
                list = listEmptyList;
                pendingEffectStart = pendingEffectStart2;
                ops.add(new SetSpanOperation(sb.length() - 1, sb.length(), new TextInlineViewPlaceholderSpan(reactTag, inlineViewSizeToPixels$ReactAndroid(fragment.getDouble(3)), inlineViewSizeToPixels$ReactAndroid(fragment.getDouble(4)))));
            } else {
                list = listEmptyList;
                i = count;
                textAttributes = textAttributes2;
                pendingEffectStart = pendingEffectStart2;
                if (end >= start) {
                    boolean roleIsLink = textAttributes.getRole() != null ? textAttributes.getRole() == ReactAccessibilityDelegate.Role.LINK : textAttributes.getAccessibilityRole() == ReactAccessibilityDelegate.AccessibilityRole.LINK;
                    if (roleIsLink) {
                        if (ReactNativeFeatureFlags.enablePreparedTextLayout()) {
                            ops.add(new SetSpanOperation(start, end, new ReactLinkSpan(i2)));
                        } else {
                            ops.add(new SetSpanOperation(start, end, new ReactClickableSpan(reactTag)));
                        }
                    }
                    if (textAttributes.getIsColorSet() && (color = textAttributes.getColor()) != null) {
                        int it = color.intValue();
                        ops.add(new SetSpanOperation(start, end, new ReactForegroundColorSpan(it)));
                    }
                    if (textAttributes.getIsBackgroundColorSet() && (backgroundColor = textAttributes.getBackgroundColor()) != null) {
                        int it2 = backgroundColor.intValue();
                        ops.add(new SetSpanOperation(start, end, new ReactBackgroundColorSpan(it2)));
                    }
                    if (!Float.isNaN(textAttributes.getOpacity())) {
                        ops.add(new SetSpanOperation(start, end, new ReactOpacitySpan(textAttributes.getOpacity())));
                    }
                    if (!Float.isNaN(textAttributes.getLetterSpacing())) {
                        ops.add(new SetSpanOperation(start, end, new CustomLetterSpacingSpan(textAttributes.getLetterSpacing())));
                    }
                    ops.add(new SetSpanOperation(start, end, new ReactAbsoluteSizeSpan(textAttributes.getFontSize())));
                    if (textAttributes.getFontStyle() != -1 || textAttributes.getFontWeight() != -1 || textAttributes.getFontVariationSettings() != null || textAttributes.getFontFamily() != null) {
                        ops.add(new SetSpanOperation(start, end, new CustomStyleSpan(textAttributes.getFontStyle(), textAttributes.getFontWeight(), textAttributes.getFontFeatureSettings(), textAttributes.getFontVariationSettings(), textAttributes.getFontFamily(), assets, fontWeightAdjustment)));
                    }
                    if (textAttributes.getIsUnderlineTextDecorationSet()) {
                        ops.add(new SetSpanOperation(start, end, new ReactUnderlineSpan(textAttributes.getTextDecorationColor(), textAttributes.getTextDecorationStyle())));
                    }
                    if (textAttributes.getIsLineThroughTextDecorationSet()) {
                        ops.add(new SetSpanOperation(start, end, new ReactStrikethroughSpan(textAttributes.getTextDecorationColor(), textAttributes.getTextDecorationStyle())));
                    }
                    if (textAttributes.getTextShadowOffsetDx() == 0.0f) {
                        if (textAttributes.getTextShadowOffsetDy() == 0.0f) {
                            if (!(textAttributes.getTextShadowRadius() == 0.0f)) {
                                if (Color.alpha(textAttributes.getTextShadowColor()) != 0) {
                                    ops.add(new SetSpanOperation(start, end, new ShadowStyleSpan(textAttributes.getTextShadowOffsetDx(), textAttributes.getTextShadowOffsetDy(), textAttributes.getTextShadowRadius(), textAttributes.getTextShadowColor())));
                                }
                            }
                        } else if (Color.alpha(textAttributes.getTextShadowColor()) != 0) {
                            ops.add(new SetSpanOperation(start, end, new ShadowStyleSpan(textAttributes.getTextShadowOffsetDx(), textAttributes.getTextShadowOffsetDy(), textAttributes.getTextShadowRadius(), textAttributes.getTextShadowColor())));
                        }
                    } else if (Color.alpha(textAttributes.getTextShadowColor()) != 0) {
                        ops.add(new SetSpanOperation(start, end, new ShadowStyleSpan(textAttributes.getTextShadowOffsetDx(), textAttributes.getTextShadowOffsetDy(), textAttributes.getTextShadowRadius(), textAttributes.getTextShadowColor())));
                    }
                    if (!Float.isNaN(textAttributes.getLineHeight())) {
                        ops.add(new SetSpanOperation(start, end, new CustomLineHeightSpan(textAttributes.getLineHeight())));
                    }
                    if (ReactNativeFeatureFlags.enablePreparedTextLayout()) {
                        ops.add(new SetSpanOperation(start, end, new ReactFragmentIndexSpan(i2)));
                        if (outputReactTags != null) {
                            outputReactTags[i2] = reactTag;
                        }
                    } else {
                        ops.add(new SetSpanOperation(start, end, new ReactTagSpan(reactTag)));
                    }
                }
            }
            List<TextAttributeProps.TextEffectEntry> textEffects$ReactAndroid = textAttributes.getTextEffects$ReactAndroid();
            listEmptyList = list;
            if (Intrinsics.areEqual(textEffects$ReactAndroid, listEmptyList)) {
                pendingEffectStart2 = pendingEffectStart;
            } else {
                if (listEmptyList.isEmpty() || textEffectRegistry == null) {
                    list2 = textEffects$ReactAndroid;
                } else {
                    for (TextAttributeProps.TextEffectEntry effect : listEmptyList) {
                        ReadableMap effectProps = jsonStringToReadableMap(effect.getProps());
                        TextEffectSpan span = textEffectRegistry.createSpan$ReactAndroid(effect.getName(), effectProps);
                        if (span != null) {
                            ops.add(new SetSpanOperation(pendingEffectStart, start, span));
                            textEffects$ReactAndroid = textEffects$ReactAndroid;
                        }
                    }
                    list2 = textEffects$ReactAndroid;
                }
                pendingEffectStart2 = start;
                listEmptyList = list2;
            }
            i2++;
            count = i;
        }
        int pendingEffectStart3 = pendingEffectStart2;
        if (listEmptyList.isEmpty() || textEffectRegistry == null) {
            return;
        }
        for (TextAttributeProps.TextEffectEntry effect2 : listEmptyList) {
            ReadableMap effectProps2 = jsonStringToReadableMap(effect2.getProps());
            TextEffectSpan span2 = textEffectRegistry.createSpan$ReactAndroid(effect2.getName(), effectProps2);
            if (span2 != null) {
                ops.add(new SetSpanOperation(pendingEffectStart3, sb.length(), span2));
            }
        }
    }

    /* JADX INFO: compiled from: TextLayoutManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/views/text/TextLayoutManager$FragmentAttributes;", "", "props", "Lcom/facebook/react/views/text/TextAttributeProps;", "length", "", "reactTag", "isAttachment", "", ViewProps.WIDTH, "", ViewProps.HEIGHT, "<init>", "(Lcom/facebook/react/views/text/TextAttributeProps;IIZDD)V", "getProps", "()Lcom/facebook/react/views/text/TextAttributeProps;", "getLength", "()I", "getReactTag", "()Z", "getWidth", "()D", "getHeight", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class FragmentAttributes {
        private final double height;
        private final boolean isAttachment;
        private final int length;
        private final TextAttributeProps props;
        private final int reactTag;
        private final double width;

        public FragmentAttributes(TextAttributeProps props, int length, int reactTag, boolean isAttachment, double width, double height) {
            Intrinsics.checkNotNullParameter(props, "props");
            this.props = props;
            this.length = length;
            this.reactTag = reactTag;
            this.isAttachment = isAttachment;
            this.width = width;
            this.height = height;
        }

        public final TextAttributeProps getProps() {
            return this.props;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getReactTag() {
            return this.reactTag;
        }

        /* JADX INFO: renamed from: isAttachment, reason: from getter */
        public final boolean getIsAttachment() {
            return this.isAttachment;
        }

        public final double getWidth() {
            return this.width;
        }

        public final double getHeight() {
            return this.height;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x031e  */
    private final Spannable buildSpannableFromFragmentsOptimized(AssetManager assets, int fontWeightAdjustment, MapBuffer fragments, int[] outputReactTags, TextEffectRegistry textEffectRegistry) {
        int i;
        StringBuilder text;
        int end;
        ArrayList parsedFragments;
        boolean roleIsLink;
        ReactBackgroundColorSpan reactBackgroundColorSpan;
        ReactForegroundColorSpan reactForegroundColorSpan;
        int end2;
        int i2;
        double d;
        StringBuilder text2 = new StringBuilder();
        ArrayList<FragmentAttributes> parsedFragments2 = new ArrayList(fragments.getCount());
        int i3 = 0;
        int count = fragments.getCount();
        while (true) {
            i = 1;
            if (i3 >= count) {
                break;
            }
            MapBuffer fragment = fragments.getMapBuffer(i3);
            TextAttributeProps props = TextAttributeProps.INSTANCE.fromMapBuffer(fragment.getMapBuffer(5));
            String fragmentText = TextTransform.INSTANCE.apply(fragment.getString(0), props.getTextTransform());
            text2.append(fragmentText);
            int length = fragmentText.length();
            if (fragment.contains(1)) {
                i2 = fragment.getInt(1);
            } else {
                i2 = -1;
            }
            boolean z = fragment.contains(2) && fragment.getBoolean(2);
            double d2 = Double.NaN;
            if (fragment.contains(3)) {
                d = fragment.getDouble(3);
            } else {
                d = Double.NaN;
            }
            if (fragment.contains(4)) {
                d2 = fragment.getDouble(4);
            }
            parsedFragments2.add(new FragmentAttributes(props, length, i2, z, d, d2));
            i3++;
        }
        SpannableString spannable = new SpannableString(text2);
        List<TextAttributeProps.TextEffectEntry> listEmptyList = CollectionsKt.emptyList();
        int pendingEffectStart = 0;
        int start = 0;
        int i4 = 0;
        for (FragmentAttributes fragment2 : parsedFragments2) {
            int i5 = i4;
            i4 += i;
            int end3 = start + fragment2.getLength();
            int spanFlags = start == 0 ? 18 : 34;
            if (fragment2.getIsAttachment()) {
                StringBuilder text3 = text2;
                parsedFragments = parsedFragments2;
                end = end3;
                spannable.setSpan(new TextInlineViewPlaceholderSpan(fragment2.getReactTag(), inlineViewSizeToPixels$ReactAndroid(fragment2.getWidth()), inlineViewSizeToPixels$ReactAndroid(fragment2.getHeight())), start, end, spanFlags);
                text = text3;
            } else {
                text = text2;
                end = end3;
                parsedFragments = parsedFragments2;
                if (fragment2.getProps().getRole() != null) {
                    roleIsLink = fragment2.getProps().getRole() == ReactAccessibilityDelegate.Role.LINK;
                } else {
                    roleIsLink = fragment2.getProps().getAccessibilityRole() == ReactAccessibilityDelegate.AccessibilityRole.LINK;
                }
                if (roleIsLink) {
                    if (ReactNativeFeatureFlags.enablePreparedTextLayout()) {
                        spannable.setSpan(new ReactLinkSpan(i5), start, end, spanFlags);
                    } else {
                        spannable.setSpan(new ReactClickableSpan(fragment2.getReactTag()), start, end, spanFlags);
                    }
                }
                if (fragment2.getProps().getIsColorSet()) {
                    Integer color = fragment2.getProps().getColor();
                    if (color != null) {
                        int it = color.intValue();
                        reactForegroundColorSpan = new ReactForegroundColorSpan(it);
                    } else {
                        reactForegroundColorSpan = null;
                    }
                    spannable.setSpan(reactForegroundColorSpan, start, end, spanFlags);
                }
                if (fragment2.getProps().getIsBackgroundColorSet()) {
                    Integer backgroundColor = fragment2.getProps().getBackgroundColor();
                    if (backgroundColor != null) {
                        int it2 = backgroundColor.intValue();
                        reactBackgroundColorSpan = new ReactBackgroundColorSpan(it2);
                    } else {
                        reactBackgroundColorSpan = null;
                    }
                    spannable.setSpan(reactBackgroundColorSpan, start, end, spanFlags);
                }
                if (!Float.isNaN(fragment2.getProps().getOpacity())) {
                    spannable.setSpan(new ReactOpacitySpan(fragment2.getProps().getOpacity()), start, end, spanFlags);
                }
                if (!Float.isNaN(fragment2.getProps().getLetterSpacing())) {
                    spannable.setSpan(new CustomLetterSpacingSpan(fragment2.getProps().getLetterSpacing()), start, end, spanFlags);
                }
                spannable.setSpan(new ReactAbsoluteSizeSpan(fragment2.getProps().getFontSize()), start, end, spanFlags);
                if (fragment2.getProps().getFontStyle() != -1 || fragment2.getProps().getFontWeight() != -1 || fragment2.getProps().getFontVariationSettings() != null || fragment2.getProps().getFontFamily() != null) {
                    spannable.setSpan(new CustomStyleSpan(fragment2.getProps().getFontStyle(), fragment2.getProps().getFontWeight(), fragment2.getProps().getFontFeatureSettings(), fragment2.getProps().getFontVariationSettings(), fragment2.getProps().getFontFamily(), assets, fontWeightAdjustment), start, end, spanFlags);
                }
                if (fragment2.getProps().getIsUnderlineTextDecorationSet()) {
                    spannable.setSpan(new ReactUnderlineSpan(fragment2.getProps().getTextDecorationColor(), fragment2.getProps().getTextDecorationStyle()), start, end, spanFlags);
                }
                if (fragment2.getProps().getIsLineThroughTextDecorationSet()) {
                    spannable.setSpan(new ReactStrikethroughSpan(fragment2.getProps().getTextDecorationColor(), fragment2.getProps().getTextDecorationStyle()), start, end, spanFlags);
                }
                if (fragment2.getProps().getTextShadowOffsetDx() == 0.0f) {
                    if (fragment2.getProps().getTextShadowOffsetDy() == 0.0f) {
                        if (!(fragment2.getProps().getTextShadowRadius() == 0.0f)) {
                            if (Color.alpha(fragment2.getProps().getTextShadowColor()) != 0) {
                                spannable.setSpan(new ShadowStyleSpan(fragment2.getProps().getTextShadowOffsetDx(), fragment2.getProps().getTextShadowOffsetDy(), fragment2.getProps().getTextShadowRadius(), fragment2.getProps().getTextShadowColor()), start, end, spanFlags);
                            }
                        }
                    } else if (Color.alpha(fragment2.getProps().getTextShadowColor()) != 0) {
                        spannable.setSpan(new ShadowStyleSpan(fragment2.getProps().getTextShadowOffsetDx(), fragment2.getProps().getTextShadowOffsetDy(), fragment2.getProps().getTextShadowRadius(), fragment2.getProps().getTextShadowColor()), start, end, spanFlags);
                    }
                } else if (Color.alpha(fragment2.getProps().getTextShadowColor()) != 0) {
                    spannable.setSpan(new ShadowStyleSpan(fragment2.getProps().getTextShadowOffsetDx(), fragment2.getProps().getTextShadowOffsetDy(), fragment2.getProps().getTextShadowRadius(), fragment2.getProps().getTextShadowColor()), start, end, spanFlags);
                }
                if (!Float.isNaN(fragment2.getProps().getLineHeight())) {
                    spannable.setSpan(new CustomLineHeightSpan(fragment2.getProps().getLineHeight()), start, end, spanFlags);
                }
                if (ReactNativeFeatureFlags.enablePreparedTextLayout()) {
                    spannable.setSpan(new ReactFragmentIndexSpan(i5), start, end, spanFlags);
                    if (outputReactTags != null) {
                        outputReactTags[i5] = fragment2.getReactTag();
                    }
                } else {
                    spannable.setSpan(new ReactTagSpan(fragment2.getReactTag()), start, end, spanFlags);
                }
            }
            List<TextAttributeProps.TextEffectEntry> textEffects$ReactAndroid = fragment2.getProps().getTextEffects$ReactAndroid();
            if (Intrinsics.areEqual(textEffects$ReactAndroid, listEmptyList)) {
                end2 = end;
            } else {
                if (listEmptyList.isEmpty() || textEffectRegistry == null) {
                    end2 = end;
                } else {
                    for (TextAttributeProps.TextEffectEntry effect : listEmptyList) {
                        ReadableMap effectProps = jsonStringToReadableMap(effect.getProps());
                        TextEffectSpan span = textEffectRegistry.createSpan$ReactAndroid(effect.getName(), effectProps);
                        if (span != null) {
                            spannable.setSpan(span, pendingEffectStart, start, 34);
                            end = end;
                        }
                    }
                    end2 = end;
                }
                pendingEffectStart = start;
                listEmptyList = textEffects$ReactAndroid;
            }
            start = end2;
            parsedFragments2 = parsedFragments;
            text2 = text;
            i = 1;
        }
        if (!listEmptyList.isEmpty() && textEffectRegistry != null) {
            for (TextAttributeProps.TextEffectEntry effect2 : listEmptyList) {
                ReadableMap effectProps2 = jsonStringToReadableMap(effect2.getProps());
                TextEffectSpan span2 = textEffectRegistry.createSpan$ReactAndroid(effect2.getName(), effectProps2);
                if (span2 != null) {
                    spannable.setSpan(span2, pendingEffectStart, start, 34);
                }
            }
        }
        return spannable;
    }

    public final int inlineViewSizeToPixels$ReactAndroid(double size) {
        return (int) Math.ceil(PixelUtil.toPixelFromDIP(size));
    }

    public final Spannable getOrCreateSpannableForText(AssetManager assets, MapBuffer attributedString, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        return getOrCreateSpannableForText$ReactAndroid(assets, attributedString, reactTextViewManagerCallback, null);
    }

    public final Spannable getOrCreateSpannableForText(AssetManager assets, int fontWeightAdjustment, MapBuffer attributedString, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        return getOrCreateSpannableForText$ReactAndroid(assets, fontWeightAdjustment, attributedString, reactTextViewManagerCallback, null);
    }

    public final Spannable getOrCreateSpannableForText$ReactAndroid(AssetManager assets, MapBuffer attributedString, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        return getOrCreateSpannableForText$ReactAndroid(assets, 0, attributedString, reactTextViewManagerCallback, textEffectRegistry);
    }

    public final Spannable getOrCreateSpannableForText$ReactAndroid(AssetManager assets, int fontWeightAdjustment, MapBuffer attributedString, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        if (attributedString.contains(3)) {
            int cacheId = attributedString.getInt(3);
            Spannable text = tagToSpannableCache.get(Integer.valueOf(cacheId));
            if (text != null) {
                return text;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        return createSpannableFromAttributedString(assets, fontWeightAdjustment, attributedString.getMapBuffer(2), reactTextViewManagerCallback, null, textEffectRegistry);
    }

    static /* synthetic */ Spannable createSpannableFromAttributedString$default(TextLayoutManager textLayoutManager, AssetManager assetManager, int i, MapBuffer mapBuffer, ReactTextViewManagerCallback reactTextViewManagerCallback, int[] iArr, TextEffectRegistry textEffectRegistry, int i2, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i2 & 32) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return textLayoutManager.createSpannableFromAttributedString(assetManager, i, mapBuffer, reactTextViewManagerCallback, iArr, textEffectRegistry2);
    }

    private final Spannable createSpannableFromAttributedString(AssetManager assets, int fontWeightAdjustment, MapBuffer fragments, ReactTextViewManagerCallback reactTextViewManagerCallback, int[] outputReactTags, TextEffectRegistry textEffectRegistry) {
        if (ReactNativeFeatureFlags.enableAndroidTextMeasurementOptimizations()) {
            Spannable spannable = buildSpannableFromFragmentsOptimized(assets, fontWeightAdjustment, fragments, outputReactTags, textEffectRegistry);
            if (reactTextViewManagerCallback != null) {
                reactTextViewManagerCallback.onPostProcessSpannable(spannable);
            }
            return spannable;
        }
        SpannableStringBuilder sb = new SpannableStringBuilder();
        List ops = new ArrayList();
        buildSpannableFromFragments(assets, fontWeightAdjustment, fragments, sb, ops, outputReactTags, textEffectRegistry);
        int size = ops.size();
        for (int priorityIndex = 0; priorityIndex < size; priorityIndex++) {
            SetSpanOperation op = ops.get((ops.size() - priorityIndex) - 1);
            op.execute(sb, priorityIndex);
        }
        if (reactTextViewManagerCallback != null) {
            reactTextViewManagerCallback.onPostProcessSpannable(sb);
        }
        return sb;
    }

    private final Layout createLayout(Spannable text, BoringLayout.Metrics boring, float width, YogaMeasureMode widthYogaMeasureMode, boolean includeFontPadding, int textBreakStrategy, int hyphenationFrequency, Layout.Alignment alignment, int justificationMode, TextUtils.TruncateAt ellipsizeMode, int maxNumberOfLines, TextPaint paint) {
        int layoutWidth;
        if (boring != null && (widthYogaMeasureMode == YogaMeasureMode.UNDEFINED || boring.width <= ((float) Math.floor(width)))) {
            int layoutWidth2 = widthYogaMeasureMode == YogaMeasureMode.EXACTLY ? (int) Math.ceil(width) : boring.width;
            BoringLayout boringLayoutMake = BoringLayout.make(text, paint, layoutWidth2, alignment, 1.0f, 0.0f, boring, includeFontPadding);
            Intrinsics.checkNotNullExpressionValue(boringLayoutMake, "make(...)");
            return boringLayoutMake;
        }
        int desiredWidth = (int) Math.ceil(Layout.getDesiredWidth(text, paint));
        switch (WhenMappings.$EnumSwitchMapping$1[widthYogaMeasureMode.ordinal()]) {
            case 1:
                layoutWidth = (int) Math.ceil(width);
                break;
            case 2:
                layoutWidth = Math.min(desiredWidth, (int) Math.floor(width));
                break;
            default:
                layoutWidth = desiredWidth;
                break;
        }
        return buildLayout(text, layoutWidth, includeFontPadding, textBreakStrategy, hyphenationFrequency, alignment, justificationMode, ellipsizeMode, maxNumberOfLines, paint);
    }

    private final Layout buildLayout(Spannable text, int layoutWidth, boolean includeFontPadding, int textBreakStrategy, int hyphenationFrequency, Layout.Alignment alignment, int justificationMode, TextUtils.TruncateAt ellipsizeMode, int maxNumberOfLines, TextPaint paint) {
        StaticLayout.Builder builder = StaticLayout.Builder.obtain(text, 0, text.length(), paint, layoutWidth).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(includeFontPadding).setBreakStrategy(textBreakStrategy).setHyphenationFrequency(hyphenationFrequency);
        Intrinsics.checkNotNullExpressionValue(builder, "setHyphenationFrequency(...)");
        if (maxNumberOfLines != -1 && maxNumberOfLines != 0) {
            builder.setEllipsize(ellipsizeMode).setMaxLines(maxNumberOfLines);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setJustificationMode(justificationMode);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            builder.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        return staticLayoutBuild;
    }

    public final void updateTextPaint$ReactAndroid(TextPaint paint, TextAttributeProps baseTextAttributes, AssetManager assets, int fontWeightAdjustment) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(baseTextAttributes, "baseTextAttributes");
        Intrinsics.checkNotNullParameter(assets, "assets");
        if (baseTextAttributes.getFontSize() != -1) {
            paint.setTextSize(baseTextAttributes.getFontSize());
        }
        if (baseTextAttributes.getFontStyle() != -1 || baseTextAttributes.getFontWeight() != -1 || baseTextAttributes.getFontVariationSettings() != null || baseTextAttributes.getFontFamily() != null) {
            Typeface typeface = ReactTypefaceUtils.applyStyles(null, baseTextAttributes.getFontStyle(), baseTextAttributes.getFontWeight(), baseTextAttributes.getFontFamily(), assets);
            paint.setTypeface(ReactTypefaceUtils.applyFontWeightAdjustment(typeface, fontWeightAdjustment));
            if (baseTextAttributes.getFontStyle() != -1 && baseTextAttributes.getFontStyle() != typeface.getStyle()) {
                int missingStyle = baseTextAttributes.getFontStyle() & (~typeface.getStyle());
                paint.setFakeBoldText((missingStyle & 1) != 0);
                paint.setTextSkewX((missingStyle & 2) != 0 ? -0.25f : 0.0f);
            }
        } else {
            Typeface typeface2 = ReactTypefaceUtils.applyFontWeightAdjustment(null, fontWeightAdjustment);
            if (typeface2 != null) {
                paint.setTypeface(typeface2);
            }
        }
        ReactTypefaceUtils.INSTANCE.applyFontVariationSettings$ReactAndroid(paint, baseTextAttributes.getFontVariationSettings());
    }

    private final TextPaint scratchPaintWithAttributes(TextAttributeProps baseTextAttributes, AssetManager assets, int fontWeightAdjustment) {
        TextPaint textPaint = textPaintInstance.get();
        if (textPaint == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        TextPaint paint = textPaint;
        paint.setTypeface(null);
        paint.setTextSize(12.0f);
        paint.setFakeBoldText(false);
        paint.setTextSkewX(0.0f);
        updateTextPaint$ReactAndroid(paint, baseTextAttributes, assets, fontWeightAdjustment);
        return paint;
    }

    private final TextPaint newPaintWithAttributes(TextAttributeProps baseTextAttributes, AssetManager assets, int fontWeightAdjustment) {
        TextPaint paint = new TextPaint(1);
        updateTextPaint$ReactAndroid(paint, baseTextAttributes, assets, fontWeightAdjustment);
        return paint;
    }

    static /* synthetic */ Layout createLayoutForMeasurement$default(TextLayoutManager textLayoutManager, AssetManager assetManager, int i, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry, int i2, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i2 & 512) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return textLayoutManager.createLayoutForMeasurement(assetManager, i, mapBuffer, mapBuffer2, f, yogaMeasureMode, f2, yogaMeasureMode2, reactTextViewManagerCallback, textEffectRegistry2);
    }

    private final Layout createLayoutForMeasurement(AssetManager assets, int fontWeightAdjustment, MapBuffer attributedString, MapBuffer paragraphAttributes, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        TextPaint paint;
        Spannable text = getOrCreateSpannableForText$ReactAndroid(assets, fontWeightAdjustment, attributedString, reactTextViewManagerCallback, textEffectRegistry);
        if (attributedString.contains(3)) {
            TextPaint paint2 = ((ReactTextPaintHolderSpan[]) text.getSpans(0, 0, ReactTextPaintHolderSpan.class))[0].getTextPaint();
            paint = paint2;
        } else {
            TextAttributeProps baseTextAttributes = TextAttributeProps.INSTANCE.fromMapBuffer(attributedString.getMapBuffer(4));
            TextPaint paint3 = scratchPaintWithAttributes(baseTextAttributes, assets, fontWeightAdjustment);
            paint = paint3;
        }
        return createLayout(text, paint, attributedString, paragraphAttributes, width, widthYogaMeasureMode, height, heightYogaMeasureMode).getLayout();
    }

    private final CreateLayoutResult createLayout(Spannable text, TextPaint paint, MapBuffer attributedString, MapBuffer paragraphAttributes, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode) {
        boolean includeFontPadding;
        boolean z;
        int maximumNumberOfLines;
        TextUtils.TruncateAt ellipsizeMode;
        float minimumFontSize;
        BoringLayout.Metrics boring = isBoring(text, paint);
        int textBreakStrategy = TextAttributeProps.INSTANCE.getTextBreakStrategy(paragraphAttributes.getString(2));
        if (paragraphAttributes.contains(4)) {
            includeFontPadding = paragraphAttributes.getBoolean(4);
        } else {
            includeFontPadding = true;
        }
        int hyphenationFrequency = TextAttributeProps.INSTANCE.getHyphenationFrequency(paragraphAttributes.getString(5));
        if (paragraphAttributes.contains(3)) {
            z = paragraphAttributes.getBoolean(3);
        } else {
            z = false;
        }
        boolean adjustFontSizeToFit = z;
        if (paragraphAttributes.contains(0)) {
            maximumNumberOfLines = paragraphAttributes.getInt(0);
        } else {
            maximumNumberOfLines = -1;
        }
        if (paragraphAttributes.contains(1)) {
            ellipsizeMode = TextAttributeProps.INSTANCE.getEllipsizeMode(paragraphAttributes.getString(1));
        } else {
            ellipsizeMode = null;
        }
        String alignmentAttr = getTextAlignmentAttr(attributedString);
        Layout.Alignment alignment = getTextAlignment(attributedString, text, alignmentAttr);
        int justificationMode = getTextJustificationMode(alignmentAttr);
        if (adjustFontSizeToFit) {
            if (paragraphAttributes.contains(6)) {
                minimumFontSize = (float) paragraphAttributes.getDouble(6);
            } else {
                minimumFontSize = Float.NaN;
            }
            adjustSpannableFontToFit(text, width, YogaMeasureMode.EXACTLY, height, heightYogaMeasureMode, minimumFontSize, maximumNumberOfLines, includeFontPadding, textBreakStrategy, hyphenationFrequency, alignment, justificationMode, paint);
        }
        return new CreateLayoutResult(createLayout(text, boring, width, widthYogaMeasureMode, includeFontPadding, textBreakStrategy, hyphenationFrequency, alignment, justificationMode, ellipsizeMode, maximumNumberOfLines, paint), textBreakStrategy, justificationMode);
    }

    public static /* synthetic */ PreparedLayout createPreparedLayout$default(AssetManager assetManager, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry, int i, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i & 256) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return createPreparedLayout(assetManager, readableMapBuffer, readableMapBuffer2, f, yogaMeasureMode, f2, yogaMeasureMode2, reactTextViewManagerCallback, textEffectRegistry2);
    }

    @JvmStatic
    public static final PreparedLayout createPreparedLayout(AssetManager assets, ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        return createPreparedLayout(assets, 0, attributedString, paragraphAttributes, width, widthYogaMeasureMode, height, heightYogaMeasureMode, reactTextViewManagerCallback, textEffectRegistry);
    }

    public static /* synthetic */ PreparedLayout createPreparedLayout$default(AssetManager assetManager, int i, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry, int i2, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i2 & 512) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return createPreparedLayout(assetManager, i, readableMapBuffer, readableMapBuffer2, f, yogaMeasureMode, f2, yogaMeasureMode2, reactTextViewManagerCallback, textEffectRegistry2);
    }

    @JvmStatic
    public static final PreparedLayout createPreparedLayout(AssetManager assets, int fontWeightAdjustment, ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        int maximumNumberOfLines;
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        ReadableMapBuffer fragments = attributedString.getMapBuffer(2);
        int[] reactTags = new int[fragments.getCount()];
        Spannable text = INSTANCE.createSpannableFromAttributedString(assets, fontWeightAdjustment, fragments, reactTextViewManagerCallback, reactTags, textEffectRegistry);
        TextAttributeProps baseTextAttributes = TextAttributeProps.INSTANCE.fromMapBuffer(attributedString.getMapBuffer(4));
        CreateLayoutResult result = INSTANCE.createLayout(text, INSTANCE.newPaintWithAttributes(baseTextAttributes, assets, fontWeightAdjustment), attributedString, paragraphAttributes, width, widthYogaMeasureMode, height, heightYogaMeasureMode);
        if (paragraphAttributes.contains(0)) {
            maximumNumberOfLines = paragraphAttributes.getInt(0);
        } else {
            maximumNumberOfLines = -1;
        }
        float verticalOffset = INSTANCE.getVerticalOffset(result.getLayout(), paragraphAttributes, height, heightYogaMeasureMode, maximumNumberOfLines);
        return new PreparedLayout(result.getLayout(), maximumNumberOfLines, verticalOffset, reactTags, result.getTextBreakStrategy(), result.getJustificationMode());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0138  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
    /* JADX WARN: Code duplicated, block: B:52:0x0162  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmStatic
    public static final void adjustSpannableFontToFit(Spannable text, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode, float minimumFontSizeAttr, int maximumNumberOfLines, boolean includeFontPadding, int textBreakStrategy, int hyphenationFrequency, Layout.Alignment alignment, int justificationMode, TextPaint paint) {
        BoringLayout.Metrics boring;
        int i;
        int i2;
        int i3;
        int i4;
        int intervalStart;
        Spannable text2 = text;
        TextPaint paint2 = paint;
        Intrinsics.checkNotNullParameter(text2, "text");
        YogaMeasureMode widthYogaMeasureMode2 = widthYogaMeasureMode;
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode2, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        Layout.Alignment alignment2 = alignment;
        Intrinsics.checkNotNullParameter(alignment2, "alignment");
        Intrinsics.checkNotNullParameter(paint2, "paint");
        BoringLayout.Metrics boring2 = INSTANCE.isBoring(text2, paint2);
        int currentFontSize = (int) (Float.isNaN(minimumFontSizeAttr) ? PixelUtil.INSTANCE.dpToPx(4) : minimumFontSizeAttr);
        int minimumFontSize = currentFontSize;
        int i5 = 0;
        ReactAbsoluteSizeSpan[] spans = (ReactAbsoluteSizeSpan[]) text2.getSpans(0, text2.length(), ReactAbsoluteSizeSpan.class);
        Iterator it = ArrayIteratorKt.iterator(spans);
        while (it.hasNext()) {
            currentFontSize = Math.max(currentFontSize, ((ReactAbsoluteSizeSpan) it.next()).getSize());
        }
        int intervalStart2 = minimumFontSize;
        int intervalEnd = currentFontSize;
        int currentFontSize2 = currentFontSize;
        while (true) {
            int previousFontSize = currentFontSize2;
            int currentFontSize3 = ((intervalStart2 + intervalEnd) + 1) / 2;
            float ratio = currentFontSize3 / previousFontSize;
            paint2.setTextSize(Math.max((int) (paint2.getTextSize() * ratio), minimumFontSize));
            ReactAbsoluteSizeSpan[] sizeSpans = (ReactAbsoluteSizeSpan[]) text2.getSpans(i5, text2.length(), ReactAbsoluteSizeSpan.class);
            Iterator it2 = ArrayIteratorKt.iterator(sizeSpans);
            while (it2.hasNext()) {
                ReactAbsoluteSizeSpan span = (ReactAbsoluteSizeSpan) it2.next();
                text2.setSpan(new ReactAbsoluteSizeSpan(Math.max((int) (span.getSize() * ratio), minimumFontSize)), text2.getSpanStart(span), text2.getSpanEnd(span), text2.getSpanFlags(span));
                text2.removeSpan(span);
                boring2 = boring2;
                previousFontSize = previousFontSize;
                currentFontSize = currentFontSize;
            }
            BoringLayout.Metrics boring3 = boring2;
            int currentFontSize4 = currentFontSize;
            if (boring3 == null) {
                boring = boring3;
            } else {
                boring = INSTANCE.isBoring(text2, paint2);
            }
            int intervalEnd2 = intervalEnd;
            int minimumFontSize2 = minimumFontSize;
            int minimumFontSize3 = intervalStart2;
            Layout layout = INSTANCE.createLayout(text2, boring, width, widthYogaMeasureMode2, includeFontPadding, textBreakStrategy, hyphenationFrequency, alignment2, justificationMode, null, -1, paint2);
            if (minimumFontSize3 != intervalEnd2) {
                if (text.length() == 1) {
                    i = 0;
                    if (layout.getLineWidth(0) > width) {
                        i2 = 1;
                    }
                    if (heightYogaMeasureMode != YogaMeasureMode.UNDEFINED || layout.getHeight() <= height) {
                        i3 = i;
                    } else {
                        i3 = 1;
                    }
                    if (maximumNumberOfLines != -1 || maximumNumberOfLines == 0 || layout.getLineCount() <= maximumNumberOfLines) {
                        i4 = i;
                    } else {
                        i4 = 1;
                    }
                    currentFontSize2 = currentFontSize3;
                    if (currentFontSize2 <= minimumFontSize2 && (i4 != 0 || i3 != 0 || i2 != 0)) {
                        intervalEnd2 = intervalEnd2 - minimumFontSize3 == 1 ? minimumFontSize3 : currentFontSize2;
                        intervalStart = minimumFontSize3;
                    } else {
                        intervalStart = currentFontSize2;
                    }
                    paint2 = paint;
                    i5 = i;
                    boring2 = boring;
                    minimumFontSize = minimumFontSize2;
                    intervalStart2 = intervalStart;
                    intervalEnd = intervalEnd2;
                    currentFontSize = currentFontSize4;
                    text2 = text;
                    widthYogaMeasureMode2 = widthYogaMeasureMode;
                    alignment2 = alignment;
                } else {
                    i = 0;
                }
                i2 = i;
                if (heightYogaMeasureMode != YogaMeasureMode.UNDEFINED) {
                    i3 = i;
                } else {
                    i3 = i;
                }
                if (maximumNumberOfLines != -1) {
                    i4 = i;
                } else {
                    i4 = i;
                }
                currentFontSize2 = currentFontSize3;
                if (currentFontSize2 <= minimumFontSize2) {
                    intervalStart = currentFontSize2;
                } else {
                    intervalStart = currentFontSize2;
                }
                paint2 = paint;
                i5 = i;
                boring2 = boring;
                minimumFontSize = minimumFontSize2;
                intervalStart2 = intervalStart;
                intervalEnd = intervalEnd2;
                currentFontSize = currentFontSize4;
                text2 = text;
                widthYogaMeasureMode2 = widthYogaMeasureMode;
                alignment2 = alignment;
            } else {
                return;
            }
        }
    }

    public static /* synthetic */ long measureText$default(AssetManager assetManager, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] fArr, TextEffectRegistry textEffectRegistry, int i, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i & 512) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return measureText(assetManager, mapBuffer, mapBuffer2, f, yogaMeasureMode, f2, yogaMeasureMode2, reactTextViewManagerCallback, fArr, textEffectRegistry2);
    }

    @JvmStatic
    public static final long measureText(AssetManager assets, MapBuffer attributedString, MapBuffer paragraphAttributes, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] attachmentsPositions, TextEffectRegistry textEffectRegistry) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        return measureText(assets, 0, attributedString, paragraphAttributes, width, widthYogaMeasureMode, height, heightYogaMeasureMode, reactTextViewManagerCallback, attachmentsPositions, textEffectRegistry);
    }

    public static /* synthetic */ long measureText$default(AssetManager assetManager, int i, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] fArr, TextEffectRegistry textEffectRegistry, int i2, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i2 & 1024) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return measureText(assetManager, i, mapBuffer, mapBuffer2, f, yogaMeasureMode, f2, yogaMeasureMode2, reactTextViewManagerCallback, fArr, textEffectRegistry2);
    }

    @JvmStatic
    public static final long measureText(AssetManager assets, int fontWeightAdjustment, MapBuffer attributedString, MapBuffer paragraphAttributes, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] attachmentsPositions, TextEffectRegistry textEffectRegistry) {
        int i;
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        Layout layout = INSTANCE.createLayoutForMeasurement(assets, fontWeightAdjustment, attributedString, paragraphAttributes, width, widthYogaMeasureMode, height, heightYogaMeasureMode, reactTextViewManagerCallback, textEffectRegistry);
        if (paragraphAttributes.contains(0)) {
            i = paragraphAttributes.getInt(0);
        } else {
            i = -1;
        }
        int maximumNumberOfLines = i;
        CharSequence text = layout.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned text2 = (Spanned) text;
        int calculatedLineCount = INSTANCE.calculateLineCount(layout, maximumNumberOfLines);
        float calculatedWidth = INSTANCE.calculateWidth(layout, text2, width, widthYogaMeasureMode, calculatedLineCount);
        float calculatedHeight = INSTANCE.calculateHeight(layout, height, heightYogaMeasureMode, calculatedLineCount);
        if (attachmentsPositions != null) {
            AttachmentMetrics metrics = new AttachmentMetrics();
            int attachmentIndex = 0;
            int i2 = 0;
            while (i2 < attachmentIndex) {
                int lastAttachmentFoundInSpan = INSTANCE.nextAttachmentMetrics(layout, text2, calculatedWidth, calculatedLineCount, i2, 0.0f, metrics);
                if (metrics.getWasFound()) {
                    attachmentsPositions[attachmentIndex] = PixelUtil.INSTANCE.pxToDp(metrics.getTop());
                    attachmentsPositions[attachmentIndex + 1] = PixelUtil.INSTANCE.pxToDp(metrics.getLeft());
                    attachmentIndex += 2;
                }
                i2 = lastAttachmentFoundInSpan;
            }
        }
        float widthInSP = PixelUtil.INSTANCE.pxToDp(calculatedWidth);
        float heightInSP = PixelUtil.INSTANCE.pxToDp(calculatedHeight);
        return YogaMeasureOutput.make(widthInSP, heightInSP);
    }

    @JvmStatic
    public static final float[] measurePreparedLayout(PreparedLayout preparedLayout, float width, YogaMeasureMode widthYogaMeasureMode, float height, YogaMeasureMode heightYogaMeasureMode) {
        Intrinsics.checkNotNullParameter(preparedLayout, "preparedLayout");
        Intrinsics.checkNotNullParameter(widthYogaMeasureMode, "widthYogaMeasureMode");
        Intrinsics.checkNotNullParameter(heightYogaMeasureMode, "heightYogaMeasureMode");
        Layout layout = preparedLayout.getLayout();
        CharSequence text = layout.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned text2 = (Spanned) text;
        int maximumNumberOfLines = preparedLayout.getMaximumNumberOfLines();
        int calculatedLineCount = INSTANCE.calculateLineCount(layout, maximumNumberOfLines);
        float calculatedWidth = INSTANCE.calculateWidth(layout, text2, width, widthYogaMeasureMode, calculatedLineCount);
        float calculatedHeight = INSTANCE.calculateHeight(layout, height, heightYogaMeasureMode, calculatedLineCount);
        ArrayList retList = new ArrayList();
        retList.add(Float.valueOf(PixelUtil.INSTANCE.pxToDp(calculatedWidth)));
        retList.add(Float.valueOf(PixelUtil.INSTANCE.pxToDp(calculatedHeight)));
        AttachmentMetrics metrics = new AttachmentMetrics();
        TextLayoutManager $this$measurePreparedLayout_u24lambda_u249 = INSTANCE;
        int i = 0;
        while (i < text2.length()) {
            int lastAttachmentFoundInSpan = $this$measurePreparedLayout_u24lambda_u249.nextAttachmentMetrics(layout, text2, calculatedWidth, calculatedLineCount, i, preparedLayout.getVerticalOffset(), metrics);
            if (metrics.getWasFound()) {
                retList.add(Float.valueOf(PixelUtil.INSTANCE.pxToDp(metrics.getTop())));
                retList.add(Float.valueOf(PixelUtil.INSTANCE.pxToDp(metrics.getLeft())));
                retList.add(Float.valueOf(PixelUtil.INSTANCE.pxToDp(metrics.getWidth())));
                retList.add(Float.valueOf(PixelUtil.INSTANCE.pxToDp(metrics.getHeight())));
            }
            i = lastAttachmentFoundInSpan;
        }
        float[] ret = new float[retList.size()];
        int size = retList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = retList.get(i2);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ret[i2] = ((Number) obj).floatValue();
        }
        return ret;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r0.equals("auto") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r0.equals(com.facebook.react.uimanager.ViewProps.TOP) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        return 0.0f;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final float getVerticalOffset(android.text.Layout r8, com.facebook.react.common.mapbuffer.ReadableMapBuffer r9, float r10, com.facebook.yoga.YogaMeasureMode r11, int r12) {
        /*
            r7 = this;
            r0 = 8
            boolean r1 = r9.contains(r0)
            if (r1 == 0) goto Ld
            java.lang.String r0 = r9.getString(r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r8.getHeight()
            int r3 = r7.calculateLineCount(r8, r12)
            float r4 = r7.calculateHeight(r8, r10, r11, r3)
            float r5 = (float) r2
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 <= 0) goto L26
            return r1
        L26:
            int r5 = r0.hashCode()
            switch(r5) {
                case -1383228885: goto L52;
                case -1364013995: goto L42;
                case 115029: goto L37;
                case 3005871: goto L2e;
                default: goto L2d;
            }
        L2d:
            goto L5f
        L2e:
            java.lang.String r5 = "auto"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L41
            goto L2d
        L37:
            java.lang.String r5 = "top"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L41
            goto L2d
        L41:
            return r1
        L42:
            java.lang.String r5 = "center"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L4b
            goto L2d
        L4b:
            float r1 = (float) r2
            float r1 = r4 - r1
            r5 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r5
            return r1
        L52:
            java.lang.String r5 = "bottom"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L5b
            goto L2d
        L5b:
            float r1 = (float) r2
            float r1 = r4 - r1
            return r1
        L5f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Invalid textAlignVertical: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "ReactNative"
            com.facebook.common.logging.FLog.w(r6, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextLayoutManager.getVerticalOffset(android.text.Layout, com.facebook.react.common.mapbuffer.ReadableMapBuffer, float, com.facebook.yoga.YogaMeasureMode, int):float");
    }

    private final int calculateLineCount(Layout layout, int maximumNumberOfLines) {
        switch (maximumNumberOfLines) {
            case -1:
            case 0:
                return layout.getLineCount();
            default:
                return Math.min(maximumNumberOfLines, layout.getLineCount());
        }
    }

    private final float calculateWidth(Layout layout, Spanned text, float width, YogaMeasureMode widthYogaMeasureMode, int calculatedLineCount) {
        if (widthYogaMeasureMode == YogaMeasureMode.EXACTLY) {
            return width;
        }
        return layout.getWidth();
    }

    private final float calculateHeight(Layout layout, float height, YogaMeasureMode heightYogaMeasureMode, int calculatedLineCount) {
        if (heightYogaMeasureMode == YogaMeasureMode.EXACTLY) {
            return height;
        }
        float calculatedHeight = layout.getLineBottom(calculatedLineCount - 1);
        if (heightYogaMeasureMode == YogaMeasureMode.AT_MOST && calculatedHeight > height) {
            return height;
        }
        return calculatedHeight;
    }

    private final int nextAttachmentMetrics(Layout layout, Spanned text, float calculatedWidth, int calculatedLineCount, int i, float verticalOffset, AttachmentMetrics metrics) {
        float placeholderLeftPosition;
        int lastAttachmentFoundInSpan = text.nextSpanTransition(i, text.length(), TextInlineViewPlaceholderSpan.class);
        TextInlineViewPlaceholderSpan[] placeholders = (TextInlineViewPlaceholderSpan[]) text.getSpans(i, lastAttachmentFoundInSpan, TextInlineViewPlaceholderSpan.class);
        if (placeholders.length == 0) {
            metrics.setWasFound(false);
            return lastAttachmentFoundInSpan;
        }
        Assertions.assertCondition(placeholders.length == 1);
        TextInlineViewPlaceholderSpan placeholder = placeholders[0];
        int start = text.getSpanStart(placeholder);
        int line = layout.getLineForOffset(start);
        boolean isLineTruncated = layout.getEllipsisCount(line) > 0;
        boolean isAttachmentTruncated = line > calculatedLineCount || (isLineTruncated && start >= layout.getLineStart(line) + layout.getEllipsisStart(line));
        if (isAttachmentTruncated) {
            metrics.setTop(Float.NaN);
            metrics.setLeft(Float.NaN);
        } else {
            float placeholderWidth = placeholder.getWidth();
            float placeholderHeight = placeholder.getHeight();
            boolean isRtlChar = layout.isRtlCharAt(start);
            boolean isRtlParagraph = layout.getParagraphDirection(line) == -1;
            boolean characterAndParagraphDirectionMatch = isRtlParagraph == isRtlChar;
            if (characterAndParagraphDirectionMatch) {
                placeholderLeftPosition = layout.getPrimaryHorizontal(start);
            } else {
                placeholderLeftPosition = layout.getSecondaryHorizontal(start);
            }
            if (isRtlChar) {
                placeholderLeftPosition -= placeholderWidth;
            }
            float placeholderTopPosition = layout.getLineBaseline(line) - placeholderHeight;
            metrics.setTop(placeholderTopPosition);
            metrics.setLeft(placeholderLeftPosition);
        }
        float placeholderTopPosition2 = metrics.getTop();
        metrics.setTop(placeholderTopPosition2 + verticalOffset);
        metrics.setWasFound(true);
        metrics.setWidth(placeholder.getWidth());
        metrics.setHeight(placeholder.getHeight());
        return lastAttachmentFoundInSpan;
    }

    public static /* synthetic */ WritableArray measureLines$default(AssetManager assetManager, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f, float f2, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry, int i, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i & 64) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return measureLines(assetManager, mapBuffer, mapBuffer2, f, f2, reactTextViewManagerCallback, textEffectRegistry2);
    }

    @JvmStatic
    public static final WritableArray measureLines(AssetManager assetManager, MapBuffer attributedString, MapBuffer paragraphAttributes, float width, float height, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        return measureLines(assetManager, 0, attributedString, paragraphAttributes, width, height, reactTextViewManagerCallback, textEffectRegistry);
    }

    public static /* synthetic */ WritableArray measureLines$default(AssetManager assetManager, int i, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f, float f2, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry, int i2, Object obj) {
        TextEffectRegistry textEffectRegistry2;
        if ((i2 & 128) == 0) {
            textEffectRegistry2 = textEffectRegistry;
        } else {
            textEffectRegistry2 = null;
        }
        return measureLines(assetManager, i, mapBuffer, mapBuffer2, f, f2, reactTextViewManagerCallback, textEffectRegistry2);
    }

    @JvmStatic
    public static final WritableArray measureLines(AssetManager assetManager, int fontWeightAdjustment, MapBuffer attributedString, MapBuffer paragraphAttributes, float width, float height, ReactTextViewManagerCallback reactTextViewManagerCallback, TextEffectRegistry textEffectRegistry) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(attributedString, "attributedString");
        Intrinsics.checkNotNullParameter(paragraphAttributes, "paragraphAttributes");
        Layout layout = INSTANCE.createLayoutForMeasurement(assetManager, fontWeightAdjustment, attributedString, paragraphAttributes, width, YogaMeasureMode.EXACTLY, height, YogaMeasureMode.EXACTLY, reactTextViewManagerCallback, textEffectRegistry);
        CharSequence text = layout.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return FontMetricsUtil.getFontMetrics(text, layout, DisplayMetricsHolder.getScreenDisplayMetrics());
    }

    private final BoringLayout.Metrics isBoring(Spannable text, TextPaint paint) {
        BoringLayout.Metrics metrics;
        if (Build.VERSION.SDK_INT < 33) {
            metrics = BoringLayout.isBoring(text, paint);
        } else {
            metrics = BoringLayout.isBoring(text, paint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
        }
        if (metrics == null || metrics.width < 0) {
            return null;
        }
        return metrics;
    }

    /* JADX INFO: compiled from: TextLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/views/text/TextLayoutManager$CreateLayoutResult;", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroid/text/Layout;", ViewProps.TEXT_BREAK_STRATEGY, "", "justificationMode", "<init>", "(Landroid/text/Layout;II)V", "getLayout", "()Landroid/text/Layout;", "getTextBreakStrategy", "()I", "getJustificationMode", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class CreateLayoutResult {
        private final int justificationMode;
        private final Layout layout;
        private final int textBreakStrategy;

        public CreateLayoutResult(Layout layout, int textBreakStrategy, int justificationMode) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            this.layout = layout;
            this.textBreakStrategy = textBreakStrategy;
            this.justificationMode = justificationMode;
        }

        public final Layout getLayout() {
            return this.layout;
        }

        public final int getTextBreakStrategy() {
            return this.textBreakStrategy;
        }

        public final int getJustificationMode() {
            return this.justificationMode;
        }
    }

    /* JADX INFO: compiled from: TextLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/facebook/react/views/text/TextLayoutManager$AttachmentMetrics;", "", "<init>", "()V", "wasFound", "", "getWasFound", "()Z", "setWasFound", "(Z)V", ViewProps.TOP, "", "getTop", "()F", "setTop", "(F)V", ViewProps.LEFT, "getLeft", "setLeft", ViewProps.WIDTH, "getWidth", "setWidth", ViewProps.HEIGHT, "getHeight", "setHeight", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class AttachmentMetrics {
        private float height;
        private float left;
        private float top;
        private boolean wasFound;
        private float width;

        public final boolean getWasFound() {
            return this.wasFound;
        }

        public final void setWasFound(boolean z) {
            this.wasFound = z;
        }

        public final float getTop() {
            return this.top;
        }

        public final void setTop(float f) {
            this.top = f;
        }

        public final float getLeft() {
            return this.left;
        }

        public final void setLeft(float f) {
            this.left = f;
        }

        public final float getWidth() {
            return this.width;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public final float getHeight() {
            return this.height;
        }

        public final void setHeight(float f) {
            this.height = f;
        }
    }

    private final ReadableMap jsonStringToReadableMap(String json) {
        if (json == null) {
            return null;
        }
        try {
            return jsonObjectToReadableMap(new JSONObject(json));
        } catch (Exception e) {
            return null;
        }
    }

    private final JavaOnlyMap jsonObjectToReadableMap(JSONObject jsonObject) throws JSONException {
        JavaOnlyMap map = new JavaOnlyMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.checkNotNull(key);
            Object obj = jsonObject.get(key);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            putJsonValue(map, key, obj);
        }
        return map;
    }

    private final JavaOnlyArray jsonArrayToReadableArray(JSONArray jsonArray) throws JSONException {
        JavaOnlyArray array = new JavaOnlyArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            pushJsonValue(array, obj);
        }
        return array;
    }

    private final void putJsonValue(JavaOnlyMap map, String key, Object value) {
        if (!Intrinsics.areEqual(value, JSONObject.NULL)) {
            if (!(value instanceof Boolean)) {
                if (!(value instanceof Number)) {
                    if (!(value instanceof String)) {
                        if (!(value instanceof JSONObject)) {
                            if (!(value instanceof JSONArray)) {
                                FLog.w(ReactConstants.TAG, "Unsupported text effect prop type for key " + key + ": " + value.getClass().getName());
                                return;
                            } else {
                                map.putArray(key, jsonArrayToReadableArray((JSONArray) value));
                                return;
                            }
                        }
                        map.putMap(key, jsonObjectToReadableMap((JSONObject) value));
                        return;
                    }
                    map.putString(key, (String) value);
                    return;
                }
                map.putDouble(key, ((Number) value).doubleValue());
                return;
            }
            map.putBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        map.putNull(key);
    }

    private final void pushJsonValue(JavaOnlyArray array, Object value) {
        if (!Intrinsics.areEqual(value, JSONObject.NULL)) {
            if (!(value instanceof Boolean)) {
                if (!(value instanceof Number)) {
                    if (!(value instanceof String)) {
                        if (!(value instanceof JSONObject)) {
                            if (!(value instanceof JSONArray)) {
                                FLog.w(ReactConstants.TAG, "Unsupported text effect prop type: " + value.getClass().getName());
                                return;
                            } else {
                                array.pushArray(jsonArrayToReadableArray((JSONArray) value));
                                return;
                            }
                        }
                        array.pushMap(jsonObjectToReadableMap((JSONObject) value));
                        return;
                    }
                    array.pushString((String) value);
                    return;
                }
                array.pushDouble(((Number) value).doubleValue());
                return;
            }
            array.pushBoolean(((Boolean) value).booleanValue());
            return;
        }
        array.pushNull();
    }
}
