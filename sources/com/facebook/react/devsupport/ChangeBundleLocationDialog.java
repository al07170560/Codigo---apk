package com.facebook.react.devsupport;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.react.R;
import com.facebook.react.modules.debug.interfaces.DeveloperSettings;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.packagerconnection.PackagerConnectionSettings;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChangeBundleLocationDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\r"}, d2 = {"Lcom/facebook/react/devsupport/ChangeBundleLocationDialog;", "", "<init>", "()V", "show", "", "context", "Landroid/content/Context;", "devSettings", "Lcom/facebook/react/modules/debug/interfaces/DeveloperSettings;", "onClickListener", "Lcom/facebook/react/devsupport/ChangeBundleLocationDialog$ChangeBundleLocationDialogListener;", "ChangeBundleLocationDialogListener", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ChangeBundleLocationDialog {
    public static final ChangeBundleLocationDialog INSTANCE = new ChangeBundleLocationDialog();

    /* JADX INFO: compiled from: ChangeBundleLocationDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/ChangeBundleLocationDialog$ChangeBundleLocationDialogListener;", "", ViewProps.ON_CLICK, "", "newHostAndPort", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ChangeBundleLocationDialogListener {
        void onClick(String newHostAndPort);
    }

    private ChangeBundleLocationDialog() {
    }

    public final void show(Context context, DeveloperSettings devSettings, final ChangeBundleLocationDialogListener onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(devSettings, "devSettings");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        PackagerConnectionSettings settings = devSettings.getPackagerConnectionSettings();
        final String currentHost = settings.getDebugServerHost();
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(1);
        int paddingSmall = (int) (4.0f * context.getResources().getDisplayMetrics().density);
        int paddingLarge = (int) (16.0f * context.getResources().getDisplayMetrics().density);
        layout.setPadding(paddingLarge, paddingLarge, paddingLarge, paddingLarge);
        TextView label = new TextView(context);
        label.setText(context.getString(R.string.catalyst_change_bundle_location_input_label));
        label.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        final EditText input = new EditText(context);
        input.setInputType(1);
        input.setHint(context.getString(R.string.catalyst_change_bundle_location_input_hint));
        input.setBackgroundResource(android.R.drawable.edit_text);
        input.setHintTextColor(-3355444);
        input.setTextColor(-16777216);
        input.setText(currentHost);
        Button currentHostSuggestion = new Button(context);
        currentHostSuggestion.setText(currentHost);
        currentHostSuggestion.setTextSize(12.0f);
        currentHostSuggestion.setAllCaps(false);
        currentHostSuggestion.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.ChangeBundleLocationDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                input.setText(currentHost);
            }
        });
        final String networkHost = AndroidInfoHelpers.INSTANCE.getDevServerNetworkIpAndPort$ReactAndroid(context);
        Button networkHostSuggestion = new Button(context);
        networkHostSuggestion.setText(networkHost);
        networkHostSuggestion.setTextSize(12.0f);
        networkHostSuggestion.setAllCaps(false);
        networkHostSuggestion.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.ChangeBundleLocationDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                input.setText(networkHost);
            }
        });
        LinearLayout suggestionRow = new LinearLayout(context);
        suggestionRow.setOrientation(0);
        suggestionRow.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        suggestionRow.addView(currentHostSuggestion);
        if (!Intrinsics.areEqual(currentHost, networkHost)) {
            suggestionRow.addView(networkHostSuggestion);
        }
        TextView instructions = new TextView(context);
        instructions.setText(context.getString(R.string.catalyst_change_bundle_location_instructions, AndroidInfoHelpers.getAdbReverseTcpCommand(context)));
        LinearLayout.LayoutParams instructionsParams = new LinearLayout.LayoutParams(-1, -2);
        instructionsParams.setMargins(0, paddingSmall, 0, paddingLarge);
        instructions.setLayoutParams(instructionsParams);
        Button applyChangesButton = new Button(context);
        applyChangesButton.setText(context.getString(R.string.catalyst_change_bundle_location_apply));
        Button cancelButton = new Button(context);
        cancelButton.setText(context.getString(R.string.catalyst_change_bundle_location_cancel));
        layout.addView(label);
        layout.addView(input);
        layout.addView(suggestionRow);
        layout.addView(instructions);
        layout.addView(applyChangesButton);
        layout.addView(cancelButton);
        final AlertDialog dialog = new AlertDialog.Builder(context).setTitle(context.getString(R.string.catalyst_change_bundle_location)).setView(layout).create();
        applyChangesButton.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.ChangeBundleLocationDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeBundleLocationDialog.show$lambda$2(onClickListener, input, dialog, view);
            }
        });
        cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.ChangeBundleLocationDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    static final void show$lambda$2(ChangeBundleLocationDialogListener $onClickListener, EditText $input, AlertDialog $dialog, View it) {
        $onClickListener.onClick($input.getText().toString());
        $dialog.dismiss();
    }
}
