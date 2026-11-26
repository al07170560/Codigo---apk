package com.facebook.react.devsupport;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.SpannedString;
import android.text.method.LinkMovementMethod;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.common.logging.FLog;
import com.facebook.react.R;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.inspector.DevSupportHttpClient;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.ErrorType;
import com.facebook.react.devsupport.interfaces.RedBoxHandler;
import com.facebook.react.devsupport.interfaces.StackFrame;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.ViewProps;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: RedBoxContentView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002./B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001b\u001a\u00020\u001cJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u001cJ.\u0010%\u001a\u00020\u001c2\f\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010'2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0016J\u0006\u0010-\u001a\u00020\u001cR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/facebook/react/devsupport/RedBoxContentView;", "Landroid/widget/LinearLayout;", "Landroid/widget/AdapterView$OnItemClickListener;", "context", "Landroid/content/Context;", "devSupportManager", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "redBoxHandler", "Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;", "<init>", "(Landroid/content/Context;Lcom/facebook/react/devsupport/interfaces/DevSupportManager;Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;)V", "stackView", "Landroid/widget/ListView;", "reportButton", "Landroid/widget/Button;", "reportTextView", "Landroid/widget/TextView;", "loadingIndicator", "Landroid/widget/ProgressBar;", "lineSeparator", "Landroid/view/View;", "isReporting", "", "reportCompletedListener", "Lcom/facebook/react/devsupport/interfaces/RedBoxHandler$ReportCompletedListener;", "reportButtonOnClickListener", "Landroid/view/View$OnClickListener;", "init", "", "setExceptionDetails", AlertFragment.ARG_TITLE, "", StackTraceHelper.STACK_KEY, "", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "(Ljava/lang/String;[Lcom/facebook/react/devsupport/interfaces/StackFrame;)V", "resetReporting", "onItemClick", "parent", "Landroid/widget/AdapterView;", "view", ViewProps.POSITION, "", "id", "", "refreshContentView", "StackAdapter", "OpenStackFrameTask", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RedBoxContentView extends LinearLayout implements AdapterView.OnItemClickListener {
    private final DevSupportManager devSupportManager;
    private boolean isReporting;
    private View lineSeparator;
    private ProgressBar loadingIndicator;
    private final RedBoxHandler redBoxHandler;
    private Button reportButton;
    private final View.OnClickListener reportButtonOnClickListener;
    private final RedBoxHandler.ReportCompletedListener reportCompletedListener;
    private TextView reportTextView;
    private ListView stackView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedBoxContentView(Context context, DevSupportManager devSupportManager, RedBoxHandler redBoxHandler) {
        super(context);
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        this.devSupportManager = devSupportManager;
        this.redBoxHandler = redBoxHandler;
        this.reportCompletedListener = new RedBoxHandler.ReportCompletedListener() { // from class: com.facebook.react.devsupport.RedBoxContentView$reportCompletedListener$1
            @Override // com.facebook.react.devsupport.interfaces.RedBoxHandler.ReportCompletedListener
            public void onReportSuccess(SpannedString spannedString) {
                this.this$0.isReporting = false;
                Button button = this.this$0.reportButton;
                TextView textView = null;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reportButton");
                    button = null;
                }
                button.setEnabled(true);
                ProgressBar progressBar = this.this$0.loadingIndicator;
                if (progressBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingIndicator");
                    progressBar = null;
                }
                progressBar.setVisibility(8);
                TextView textView2 = this.this$0.reportTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reportTextView");
                } else {
                    textView = textView2;
                }
                textView.setText(spannedString);
            }

            @Override // com.facebook.react.devsupport.interfaces.RedBoxHandler.ReportCompletedListener
            public void onReportError(SpannedString spannedString) {
                this.this$0.isReporting = false;
                Button button = this.this$0.reportButton;
                TextView textView = null;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reportButton");
                    button = null;
                }
                button.setEnabled(true);
                ProgressBar progressBar = this.this$0.loadingIndicator;
                if (progressBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingIndicator");
                    progressBar = null;
                }
                progressBar.setVisibility(8);
                TextView textView2 = this.this$0.reportTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reportTextView");
                } else {
                    textView = textView2;
                }
                textView.setText(spannedString);
            }
        };
        this.reportButtonOnClickListener = new View.OnClickListener() { // from class: com.facebook.react.devsupport.RedBoxContentView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedBoxContentView.reportButtonOnClickListener$lambda$0(this.f$0, view);
            }
        };
    }

    static final void reportButtonOnClickListener$lambda$0(RedBoxContentView this$0, View view) {
        RedBoxHandler redBoxHandler = this$0.redBoxHandler;
        if (!(redBoxHandler != null && redBoxHandler.isReportEnabled()) || this$0.isReporting) {
            return;
        }
        this$0.isReporting = true;
        TextView textView = this$0.reportTextView;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportTextView");
            textView = null;
        }
        textView.setText("Reporting...");
        TextView textView2 = this$0.reportTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportTextView");
            textView2 = null;
        }
        textView2.setVisibility(0);
        ProgressBar progressBar = this$0.loadingIndicator;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIndicator");
            progressBar = null;
        }
        progressBar.setVisibility(0);
        View view2 = this$0.lineSeparator;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineSeparator");
            view2 = null;
        }
        view2.setVisibility(0);
        Button button2 = this$0.reportButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportButton");
        } else {
            button = button2;
        }
        button.setEnabled(false);
        String title = this$0.devSupportManager.getLastErrorTitle();
        if (title == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        StackFrame[] stack = this$0.devSupportManager.getLastErrorStack();
        if (stack == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        String sourceUrl = this$0.devSupportManager.getSourceUrl();
        if (sourceUrl == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        RedBoxHandler redBoxHandler2 = this$0.redBoxHandler;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        redBoxHandler2.reportRedbox(context, title, stack, sourceUrl, this$0.reportCompletedListener);
    }

    /* JADX INFO: compiled from: RedBoxContentView.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/devsupport/RedBoxContentView$StackAdapter;", "Landroid/widget/BaseAdapter;", AlertFragment.ARG_TITLE, "", StackTraceHelper.STACK_KEY, "", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "<init>", "(Ljava/lang/String;[Lcom/facebook/react/devsupport/interfaces/StackFrame;)V", "[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "areAllItemsEnabled", "", "isEnabled", ViewProps.POSITION, "", "getCount", "getItem", "", "getItemId", "", "getViewTypeCount", "getItemViewType", "getView", "Landroid/view/View;", "convertView", "parent", "Landroid/view/ViewGroup;", "FrameViewHolder", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class StackAdapter extends BaseAdapter {
        private static final int VIEW_TYPE_COUNT = 2;
        private static final int VIEW_TYPE_STACKFRAME = 1;
        private static final int VIEW_TYPE_TITLE = 0;
        private final StackFrame[] stack;
        private final String title;

        /* JADX INFO: compiled from: RedBoxContentView.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/facebook/react/devsupport/RedBoxContentView$StackAdapter$FrameViewHolder;", "", "v", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "methodView", "Landroid/widget/TextView;", "getMethodView", "()Landroid/widget/TextView;", "fileView", "getFileView", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class FrameViewHolder {
            private final TextView fileView;
            private final TextView methodView;

            public FrameViewHolder(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                View viewFindViewById = v.findViewById(R.id.rn_frame_method);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.methodView = (TextView) viewFindViewById;
                View viewFindViewById2 = v.findViewById(R.id.rn_frame_file);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.fileView = (TextView) viewFindViewById2;
            }

            public final TextView getMethodView() {
                return this.methodView;
            }

            public final TextView getFileView() {
                return this.fileView;
            }
        }

        public StackAdapter(String title, StackFrame[] stack) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(stack, "stack");
            this.title = title;
            this.stack = stack;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position > 0;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.stack.length + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return position == 0 ? this.title : this.stack[position - 1];
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int position) {
            return position == 0 ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View $this$getView_u24lambda_u240;
            TextView titleView;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (position == 0) {
                if (convertView == null) {
                    View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.redbox_item_title, parent, false);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    titleView = (TextView) viewInflate;
                } else {
                    titleView = (TextView) convertView;
                }
                titleView.setText(new Regex("\\x1b\\[[0-9;]*m").replace(this.title, ""));
                return titleView;
            }
            if (convertView == null) {
                $this$getView_u24lambda_u240 = LayoutInflater.from(parent.getContext()).inflate(R.layout.redbox_item_frame, parent, false);
                Intrinsics.checkNotNull($this$getView_u24lambda_u240);
                $this$getView_u24lambda_u240.setTag(new FrameViewHolder($this$getView_u24lambda_u240));
            } else {
                $this$getView_u24lambda_u240 = convertView;
            }
            StackFrame frame = this.stack[position - 1];
            Object tag = $this$getView_u24lambda_u240 != null ? $this$getView_u24lambda_u240.getTag() : null;
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.facebook.react.devsupport.RedBoxContentView.StackAdapter.FrameViewHolder");
            FrameViewHolder holder = (FrameViewHolder) tag;
            holder.getMethodView().setText(frame.getMethod());
            holder.getFileView().setText(StackTraceHelper.INSTANCE.formatFrameSource(frame));
            holder.getMethodView().setTextColor(frame.getIsCollapsed() ? -5592406 : -1);
            holder.getFileView().setTextColor(frame.getIsCollapsed() ? -8355712 : -5000269);
            return $this$getView_u24lambda_u240;
        }
    }

    /* JADX INFO: compiled from: RedBoxContentView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0002\u0018\u0000 \f2\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u0004\u0018\u00010\u00032\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\n\"\u0004\u0018\u00010\u0002H\u0015¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/facebook/react/devsupport/RedBoxContentView$OpenStackFrameTask;", "Landroid/os/AsyncTask;", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "Ljava/lang/Void;", "devSupportManager", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "<init>", "(Lcom/facebook/react/devsupport/interfaces/DevSupportManager;)V", "doInBackground", "stackFrames", "", "([Lcom/facebook/react/devsupport/interfaces/StackFrame;)Ljava/lang/Void;", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class OpenStackFrameTask extends AsyncTask<StackFrame, Void, Void> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final MediaType JSON = MediaType.INSTANCE.m2421deprecated_parse("application/json; charset=utf-8");
        private final DevSupportManager devSupportManager;

        public OpenStackFrameTask(DevSupportManager devSupportManager) {
            Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
            this.devSupportManager = devSupportManager;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        @Deprecated(message = "Deprecated in Java")
        public Void doInBackground(StackFrame... stackFrames) {
            Intrinsics.checkNotNullParameter(stackFrames, "stackFrames");
            try {
                String openStackFrameUrl = Uri.parse(this.devSupportManager.getSourceUrl()).buildUpon().path("/open-stack-frame").query(null).build().toString();
                Intrinsics.checkNotNullExpressionValue(openStackFrameUrl, "toString(...)");
                OkHttpClient client = DevSupportHttpClient.INSTANCE.getHttpClient$ReactAndroid();
                for (StackFrame frame : stackFrames) {
                    Companion companion = INSTANCE;
                    if (frame == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    String payload = companion.stackFrameToJson(frame).toString();
                    Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
                    RequestBody body = RequestBody.INSTANCE.create(JSON, payload);
                    Request request = new Request.Builder().url(openStackFrameUrl).post(body).build();
                    client.newCall(request).execute();
                }
            } catch (Exception e) {
                FLog.e(ReactConstants.TAG, "Could not open stack frame", e);
            }
            return null;
        }

        /* JADX INFO: compiled from: RedBoxContentView.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/facebook/react/devsupport/RedBoxContentView$OpenStackFrameTask$Companion;", "", "<init>", "()V", "JSON", "Lokhttp3/MediaType;", "stackFrameToJson", "Lorg/json/JSONObject;", TypedValues.Attributes.S_FRAME, "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final JSONObject stackFrameToJson(StackFrame frame) {
                return new JSONObject(MapsKt.mapOf(TuplesKt.to("file", frame.getFile()), TuplesKt.to("methodName", frame.getMethod()), TuplesKt.to("lineNumber", Integer.valueOf(frame.getLine())), TuplesKt.to("column", Integer.valueOf(frame.getColumn()))));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0058  */
    public final void init() {
        boolean z;
        LayoutInflater.from(getContext()).inflate(R.layout.redbox_view, this);
        View viewFindViewById = findViewById(R.id.rn_redbox_stack);
        ListView $this$init_u24lambda_u241 = (ListView) viewFindViewById;
        $this$init_u24lambda_u241.setOnItemClickListener(this);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.stackView = (ListView) viewFindViewById;
        ((Button) findViewById(R.id.rn_redbox_reload_button)).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.RedBoxContentView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.devSupportManager.handleReloadJS();
            }
        });
        ((Button) findViewById(R.id.rn_redbox_dismiss_button)).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.RedBoxContentView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.devSupportManager.hideRedboxDialog();
            }
        });
        RedBoxHandler redBoxHandler = this.redBoxHandler;
        if (redBoxHandler != null) {
            z = redBoxHandler.isReportEnabled();
        }
        if (z) {
            View viewFindViewById2 = findViewById(R.id.rn_redbox_loading_indicator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.loadingIndicator = (ProgressBar) viewFindViewById2;
            View viewFindViewById3 = findViewById(R.id.rn_redbox_line_separator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.lineSeparator = viewFindViewById3;
            View viewFindViewById4 = findViewById(R.id.rn_redbox_report_label);
            TextView $this$init_u24lambda_u244 = (TextView) viewFindViewById4;
            $this$init_u24lambda_u244.setMovementMethod(LinkMovementMethod.getInstance());
            $this$init_u24lambda_u244.setHighlightColor(0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "apply(...)");
            this.reportTextView = (TextView) viewFindViewById4;
            View viewFindViewById5 = findViewById(R.id.rn_redbox_report_button);
            Button $this$init_u24lambda_u245 = (Button) viewFindViewById5;
            $this$init_u24lambda_u245.setOnClickListener(this.reportButtonOnClickListener);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "apply(...)");
            this.reportButton = (Button) viewFindViewById5;
        }
    }

    public final void setExceptionDetails(String title, StackFrame[] stack) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(stack, "stack");
        ListView listView = this.stackView;
        if (listView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stackView");
            listView = null;
        }
        listView.setAdapter((ListAdapter) new StackAdapter(title, stack));
    }

    public final void resetReporting() {
        RedBoxHandler redBoxHandler = this.redBoxHandler;
        if ((redBoxHandler == null || redBoxHandler.isReportEnabled()) ? false : true) {
            return;
        }
        this.isReporting = false;
        TextView textView = this.reportTextView;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportTextView");
            textView = null;
        }
        textView.setVisibility(8);
        ProgressBar progressBar = this.loadingIndicator;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIndicator");
            progressBar = null;
        }
        progressBar.setVisibility(8);
        View view = this.lineSeparator;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineSeparator");
            view = null;
        }
        view.setVisibility(8);
        Button button2 = this.reportButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportButton");
            button2 = null;
        }
        button2.setVisibility(0);
        Button button3 = this.reportButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportButton");
        } else {
            button = button3;
        }
        button.setEnabled(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Intrinsics.checkNotNullParameter(view, "view");
        OpenStackFrameTask openStackFrameTask = new OpenStackFrameTask(this.devSupportManager);
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        StackFrame[] stackFrameArr = new StackFrame[1];
        ListView listView = this.stackView;
        if (listView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stackView");
            listView = null;
        }
        Object item = listView.getAdapter().getItem(position);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.StackFrame");
        stackFrameArr[0] = item;
        openStackFrameTask.executeOnExecutor(executor, stackFrameArr);
    }

    public final void refreshContentView() {
        String message = this.devSupportManager.getLastErrorTitle();
        StackFrame[] stack = this.devSupportManager.getLastErrorStack();
        if (stack == null) {
            stack = new StackFrame[0];
        }
        ErrorType errorType = this.devSupportManager.getLastErrorType();
        if (errorType == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        DevSupportManager devSupportManager = this.devSupportManager;
        Pair<String, StackFrame[]> pairCreate = Pair.create(message, stack);
        Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
        Pair<String, StackFrame[]> pairProcessErrorCustomizers = devSupportManager.processErrorCustomizers(pairCreate);
        if (pairProcessErrorCustomizers == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Object first = pairProcessErrorCustomizers.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        Object second = pairProcessErrorCustomizers.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        setExceptionDetails((String) first, (StackFrame[]) second);
        RedBoxHandler redBoxHandler = this.devSupportManager.getRedBoxHandler();
        if (redBoxHandler != null) {
            redBoxHandler.handleRedbox(message, stack, errorType);
            resetReporting();
        }
    }
}
