package com.facebook.systrace;

import androidx.tracing.Trace;
import com.facebook.react.modules.dialog.AlertFragment;
import expo.modules.interfaces.permissions.PermissionsResponse;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Systrace.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0007J$\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0010H\u0007J3\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007¢\u0006\u0002\u0010\u001cJ#\u0010\u001d\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0007J \u0010 \u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001bH\u0007J(\u0010 \u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0005H\u0007J \u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001bH\u0007J(\u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0005H\u0007J \u0010%\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001bH\u0007J \u0010(\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001bH\u0007J \u0010)\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001bH\u0007J \u0010*\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/facebook/systrace/Systrace;", "", "<init>", "()V", "TRACE_TAG_REACT", "", "registerListener", "", "listener", "Lcom/facebook/systrace/TraceListener;", "unregisterListener", "isTracing", "", "tag", "traceInstant", AlertFragment.ARG_TITLE, "", PermissionsResponse.SCOPE_KEY, "Lcom/facebook/systrace/Systrace$EventScope;", "traceSection", "sectionName", "block", "Ljava/lang/Runnable;", "beginSection", "args", "", "argsLength", "", "(JLjava/lang/String;[Ljava/lang/String;I)V", "convertArgsToText", "([Ljava/lang/String;I)Ljava/lang/String;", "endSection", "beginAsyncSection", "cookie", "startNanos", "endAsyncSection", "endNanos", "traceCounter", "counterName", "counterValue", "startAsyncFlow", "stepAsyncFlow", "endAsyncFlow", "EventScope", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Systrace {
    public static final Systrace INSTANCE = new Systrace();
    public static final long TRACE_TAG_REACT = 0;

    private Systrace() {
    }

    @JvmStatic
    public static final void registerListener(TraceListener listener) {
    }

    @JvmStatic
    public static final void unregisterListener(TraceListener listener) {
    }

    @JvmStatic
    public static final boolean isTracing(long tag) {
        return false;
    }

    @JvmStatic
    public static final void traceInstant(long tag, String title, EventScope scope) {
    }

    @JvmStatic
    public static final void traceSection(long tag, String sectionName, Runnable block) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(block, "block");
        beginSection(tag, sectionName);
        try {
            block.run();
        } finally {
            endSection(tag);
        }
    }

    @JvmStatic
    public static final void beginSection(long tag, String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Trace.beginSection(sectionName);
    }

    @JvmStatic
    public static final void beginSection(long tag, String sectionName, String[] args, int argsLength) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(args, "args");
        Trace.beginSection(sectionName + "|" + INSTANCE.convertArgsToText(args, argsLength));
    }

    private final String convertArgsToText(String[] args, int argsLength) {
        StringBuilder argsText = new StringBuilder();
        for (int ii = 1; ii < argsLength; ii += 2) {
            String key = args[ii - 1];
            String value = args[ii];
            argsText.append(key);
            argsText.append('=');
            argsText.append(value);
            if (ii < argsLength - 1) {
                argsText.append(';');
            }
        }
        String string = argsText.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void endSection(long tag) {
        Trace.endSection();
    }

    @JvmStatic
    public static final void beginAsyncSection(long tag, String sectionName, int cookie) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Trace.beginAsyncSection(sectionName, cookie);
    }

    @JvmStatic
    public static final void beginAsyncSection(long tag, String sectionName, int cookie, long startNanos) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        beginAsyncSection(tag, sectionName, cookie);
    }

    @JvmStatic
    public static final void endAsyncSection(long tag, String sectionName, int cookie) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Trace.endAsyncSection(sectionName, cookie);
    }

    @JvmStatic
    public static final void endAsyncSection(long tag, String sectionName, int cookie, long endNanos) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        endAsyncSection(tag, sectionName, cookie);
    }

    @JvmStatic
    public static final void traceCounter(long tag, String counterName, int counterValue) {
        Intrinsics.checkNotNullParameter(counterName, "counterName");
        Trace.setCounter(counterName, counterValue);
    }

    @JvmStatic
    public static final void startAsyncFlow(long tag, String sectionName, int cookie) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        beginAsyncSection(tag, sectionName, cookie);
    }

    @JvmStatic
    public static final void stepAsyncFlow(long tag, String sectionName, int cookie) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
    }

    @JvmStatic
    public static final void endAsyncFlow(long tag, String sectionName, int cookie) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        endAsyncSection(tag, sectionName, cookie);
    }

    /* JADX INFO: compiled from: Systrace.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\f\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/systrace/Systrace$EventScope;", "", "code", "", "<init>", "(Ljava/lang/String;IC)V", "getCode", "()C", "THREAD", "PROCESS", "GLOBAL", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EventScope {
        THREAD('t'),
        PROCESS('p'),
        GLOBAL('g');

        private final char code;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<EventScope> getEntries() {
            return $ENTRIES;
        }

        EventScope(char code) {
            this.code = code;
        }

        public final char getCode() {
            return this.code;
        }
    }
}
