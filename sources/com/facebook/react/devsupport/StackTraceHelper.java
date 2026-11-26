package com.facebook.react.devsupport;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.devsupport.interfaces.StackFrame;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.modules.dialog.AlertFragment;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: StackTraceHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010\u001aJ\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cJ\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010\u001dJ\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001f\u001a\u00020 H\u0007¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0017J%\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0002\u0010&J\u0015\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/facebook/react/devsupport/StackTraceHelper;", "", "<init>", "()V", "COLUMN_KEY", "", "LINE_NUMBER_KEY", "FILE_KEY", "METHOD_NAME_KEY", "COLLAPSE_KEY", "MESSAGE_KEY", "ORIGINAL_MESSAGE_KEY", "NAME_KEY", "COMPONENT_STACK_KEY", "STACK_KEY", "ID_KEY", "IS_FATAL_KEY", "EXTRA_DATA_KEY", "STACK_FRAME_PATTERN1", "Ljava/util/regex/Pattern;", "STACK_FRAME_PATTERN2", "convertJsStackTrace", "", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", StackTraceHelper.STACK_KEY, "Lcom/facebook/react/bridge/ReadableArray;", "(Lcom/facebook/react/bridge/ReadableArray;)[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "(Ljava/lang/String;)[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "convertJavaStackTrace", "exception", "", "(Ljava/lang/Throwable;)[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "formatFrameSource", TypedValues.Attributes.S_FRAME, "formatStackTrace", AlertFragment.ARG_TITLE, "(Ljava/lang/String;[Lcom/facebook/react/devsupport/interfaces/StackFrame;)Ljava/lang/String;", "convertProcessedError", "Lcom/facebook/react/bridge/JavaOnlyMap;", "error", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler$ProcessedError;", "convertProcessedError$ReactAndroid", "StackFrameImpl", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackTraceHelper {
    public static final String COLLAPSE_KEY = "collapse";
    public static final String COLUMN_KEY = "column";
    public static final String COMPONENT_STACK_KEY = "componentStack";
    public static final String EXTRA_DATA_KEY = "extraData";
    public static final String FILE_KEY = "file";
    public static final String ID_KEY = "id";
    public static final StackTraceHelper INSTANCE = new StackTraceHelper();
    public static final String IS_FATAL_KEY = "isFatal";
    public static final String LINE_NUMBER_KEY = "lineNumber";
    public static final String MESSAGE_KEY = "message";
    public static final String METHOD_NAME_KEY = "methodName";
    public static final String NAME_KEY = "name";
    public static final String ORIGINAL_MESSAGE_KEY = "originalMessage";
    private static final Pattern STACK_FRAME_PATTERN1;
    private static final Pattern STACK_FRAME_PATTERN2;
    public static final String STACK_KEY = "stack";

    private StackTraceHelper() {
    }

    static {
        Pattern patternCompile = Pattern.compile("^(?:(.*?)@)?(.*?)\\:([0-9]+)\\:([0-9]+)$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        STACK_FRAME_PATTERN1 = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\s*(?:at)\\s*(.+?)\\s*[@(](.*):([0-9]+):([0-9]+)[)]$");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        STACK_FRAME_PATTERN2 = patternCompile2;
    }

    @JvmStatic
    public static final StackFrame[] convertJsStackTrace(ReadableArray stack) {
        StackFrameImpl stackFrameImpl;
        int lineNumber;
        int columnNumber;
        int size = stack != null ? stack.size() : 0;
        if (stack == null) {
            return new StackFrame[0];
        }
        StackFrame[] stackFrameArr = new StackFrame[size];
        for (int i = 0; i < size; i++) {
            ReadableType type = stack.getType(i);
            if (type == ReadableType.Map) {
                ReadableMap frame = stack.getMap(i);
                if (frame == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                String method = frame.getString("methodName");
                if (method == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                String file = frame.getString("file");
                if (file == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                boolean collapse = frame.hasKey(COLLAPSE_KEY) && !frame.isNull(COLLAPSE_KEY) && frame.getBoolean(COLLAPSE_KEY);
                if (!frame.hasKey("lineNumber") || frame.isNull("lineNumber")) {
                    lineNumber = -1;
                } else {
                    int lineNumber2 = frame.getInt("lineNumber");
                    lineNumber = lineNumber2;
                }
                if (!frame.hasKey("column") || frame.isNull("column")) {
                    columnNumber = -1;
                } else {
                    int columnNumber2 = frame.getInt("column");
                    columnNumber = columnNumber2;
                }
                stackFrameImpl = new StackFrameImpl(file, null, method, lineNumber, columnNumber, collapse, 2, null);
            } else {
                if (type != ReadableType.String) {
                    throw new IllegalStateException(("Cannot parse the stackframe for " + stack).toString());
                }
                String string = stack.getString(i);
                if (string == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                stackFrameImpl = new StackFrameImpl(null, null, string, -1, -1, false, 34, null);
            }
            stackFrameArr[i] = stackFrameImpl;
        }
        return stackFrameArr;
    }

    public final StackFrame[] convertJsStackTrace(JSONArray stack) {
        int lineNumber;
        int columnNumber;
        if (stack == null) {
            return new StackFrame[0];
        }
        int size = stack.length();
        try {
            StackFrame[] stackFrameArr = new StackFrame[size];
            for (int i = 0; i < size; i++) {
                JSONObject frame = stack.getJSONObject(i);
                String method = frame.getString("methodName");
                String file = frame.getString("file");
                if (frame.has("lineNumber") && !frame.isNull("lineNumber")) {
                    int lineNumber2 = frame.getInt("lineNumber");
                    lineNumber = lineNumber2;
                } else {
                    lineNumber = -1;
                }
                if (frame.has("column") && !frame.isNull("column")) {
                    int columnNumber2 = frame.getInt("column");
                    columnNumber = columnNumber2;
                } else {
                    columnNumber = -1;
                }
                boolean collapse = frame.has(COLLAPSE_KEY) && !frame.isNull(COLLAPSE_KEY) && frame.getBoolean(COLLAPSE_KEY);
                Intrinsics.checkNotNull(method);
                stackFrameArr[i] = new StackFrameImpl(file, null, method, lineNumber, columnNumber, collapse, 2, null);
            }
            return stackFrameArr;
        } catch (JSONException exception) {
            throw new RuntimeException(exception);
        }
    }

    public final StackFrame[] convertJsStackTrace(String stack) {
        Collection collectionEmptyList;
        StackFrameImpl stackFrameImpl;
        Intrinsics.checkNotNullParameter(stack, "stack");
        List<String> listSplit = new Regex("\n").split(stack, 0);
        if (listSplit.isEmpty()) {
            collectionEmptyList = CollectionsKt.emptyList();
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                collectionEmptyList = CollectionsKt.emptyList();
                break;
            }
            String it = listIterator.previous();
            if (!(it.length() == 0)) {
                collectionEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                break;
            }
        }
        Collection $this$toTypedArray$iv = collectionEmptyList;
        String[] stackTrace = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
        int length = stackTrace.length;
        StackFrame[] stackFrameArr = new StackFrame[length];
        for (int i = 0; i < length; i++) {
            Matcher matcher1 = STACK_FRAME_PATTERN1.matcher(stackTrace[i]);
            Matcher matcher2 = STACK_FRAME_PATTERN2.matcher(stackTrace[i]);
            Matcher matcher = matcher2.find() ? matcher2 : matcher1.find() ? matcher1 : null;
            if (matcher != null) {
                String file = matcher.group(2);
                String strGroup = matcher.group(1);
                if (strGroup == null) {
                    strGroup = "(unknown)";
                }
                String method = strGroup;
                String lineString = matcher.group(3);
                String columnString = matcher.group(4);
                if (lineString == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                int i2 = Integer.parseInt(lineString);
                if (columnString == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                stackFrameImpl = new StackFrameImpl(file, null, method, i2, Integer.parseInt(columnString), false, 34, null);
            } else {
                stackFrameImpl = new StackFrameImpl(null, null, stackTrace[i], -1, -1, false, 34, null);
            }
            stackFrameArr[i] = stackFrameImpl;
        }
        return stackFrameArr;
    }

    @JvmStatic
    public static final StackFrame[] convertJavaStackTrace(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        StackTraceElement[] stackTrace = exception.getStackTrace();
        int length = stackTrace.length;
        StackFrame[] stackFrameArr = new StackFrame[length];
        for (int i = 0; i < length; i++) {
            String className = stackTrace[i].getClassName();
            String fileName = stackTrace[i].getFileName();
            String methodName = stackTrace[i].getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
            stackFrameArr[i] = new StackFrameImpl(className, fileName, methodName, stackTrace[i].getLineNumber(), -1, false, 32, null);
        }
        return stackFrameArr;
    }

    public final String formatFrameSource(StackFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        StringBuilder lineInfo = new StringBuilder();
        lineInfo.append(frame.getFileName());
        int line = frame.getLine();
        if (line > 0) {
            lineInfo.append(":").append(line);
            int column = frame.getColumn();
            if (column > 0) {
                lineInfo.append(":").append(column);
            }
        }
        String string = lineInfo.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final String formatStackTrace(String title, StackFrame[] stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        StringBuilder stackTrace = new StringBuilder();
        stackTrace.append(title).append("\n");
        for (StackFrame frame : stack) {
            stackTrace.append(frame.getMethod()).append("\n").append("    ").append(INSTANCE.formatFrameSource(frame)).append("\n");
        }
        String string = stackTrace.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final JavaOnlyMap convertProcessedError$ReactAndroid(ReactJsExceptionHandler.ProcessedError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        JavaOnlyArray stack = new JavaOnlyArray();
        for (ReactJsExceptionHandler.ProcessedError.StackFrame frame : error.getStack()) {
            JavaOnlyMap $this$convertProcessedError_u24lambda_u243 = new JavaOnlyMap();
            Integer column = frame.getColumn();
            if (column != null) {
                $this$convertProcessedError_u24lambda_u243.putDouble("column", column.intValue());
            }
            Integer lineNumber = frame.getLineNumber();
            if (lineNumber != null) {
                $this$convertProcessedError_u24lambda_u243.putDouble("lineNumber", lineNumber.intValue());
            }
            $this$convertProcessedError_u24lambda_u243.putString("file", frame.getFile());
            $this$convertProcessedError_u24lambda_u243.putString("methodName", frame.getMethodName());
            stack.pushMap($this$convertProcessedError_u24lambda_u243);
        }
        JavaOnlyMap $this$convertProcessedError_u24lambda_u247 = new JavaOnlyMap();
        $this$convertProcessedError_u24lambda_u247.putString("message", error.getMessage());
        String it = error.getOriginalMessage();
        if (it != null) {
            $this$convertProcessedError_u24lambda_u247.putString(ORIGINAL_MESSAGE_KEY, it);
        }
        String it2 = error.getName();
        if (it2 != null) {
            $this$convertProcessedError_u24lambda_u247.putString("name", it2);
        }
        String it3 = error.getComponentStack();
        if (it3 != null) {
            $this$convertProcessedError_u24lambda_u247.putString(COMPONENT_STACK_KEY, it3);
        }
        $this$convertProcessedError_u24lambda_u247.putArray(STACK_KEY, stack);
        $this$convertProcessedError_u24lambda_u247.putInt("id", error.getId());
        $this$convertProcessedError_u24lambda_u247.putBoolean(IS_FATAL_KEY, error.isFatal());
        $this$convertProcessedError_u24lambda_u247.putMap("extraData", error.getExtraData());
        return $this$convertProcessedError_u24lambda_u247;
    }

    /* JADX INFO: compiled from: StackTraceHelper.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/devsupport/StackTraceHelper$StackFrameImpl;", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "file", "", "fileName", "method", "line", "", "column", "isCollapsed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V", "getFile", "()Ljava/lang/String;", "getFileName", "getMethod", "getLine", "()I", "getColumn", "()Z", "toJSON", "Lorg/json/JSONObject;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StackFrameImpl implements StackFrame {
        private final int column;
        private final String file;
        private final String fileName;
        private final boolean isCollapsed;
        private final int line;
        private final String method;

        public StackFrameImpl(String file, String fileName, String method, int line, int column, boolean isCollapsed) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.file = file;
            this.fileName = fileName;
            this.method = method;
            this.line = line;
            this.column = column;
            this.isCollapsed = isCollapsed;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ StackFrameImpl(String it, String str, String str2, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            String name;
            boolean z2;
            if ((i3 & 2) == 0) {
                name = str;
            } else {
                name = it != null ? new File(it).getName() : null;
            }
            if ((i3 & 32) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(it, name, str2, i, i2, z2);
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public String getFile() {
            return this.file;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public String getFileName() {
            return this.fileName;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public String getMethod() {
            return this.method;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public int getLine() {
            return this.line;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public int getColumn() {
            return this.column;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        /* JADX INFO: renamed from: isCollapsed, reason: from getter */
        public boolean getIsCollapsed() {
            return this.isCollapsed;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public JSONObject toJSON() {
            Pair[] pairArr = new Pair[5];
            String file = getFile();
            if (file == null) {
                file = "";
            }
            pairArr[0] = TuplesKt.to("file", file);
            pairArr[1] = TuplesKt.to("methodName", getMethod());
            pairArr[2] = TuplesKt.to("lineNumber", Integer.valueOf(getLine()));
            pairArr[3] = TuplesKt.to("column", Integer.valueOf(getColumn()));
            pairArr[4] = TuplesKt.to(StackTraceHelper.COLLAPSE_KEY, Boolean.valueOf(getIsCollapsed()));
            return new JSONObject(MapsKt.mapOf(pairArr));
        }
    }
}
