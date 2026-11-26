package com.facebook.react;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.util.UriUtil;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\b\u0016\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0002?@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\"\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0017J\b\u0010+\u001a\u00020\fH\u0016J\u0018\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020/H\u0016J+\u00100\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'2\f\u00101\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00104\u001a\u000205H\u0017¢\u0006\u0002\u00106J \u00107\u001a\u00020'2\u0006\u00108\u001a\u0002032\u0006\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020'H\u0016J\u0010\u0010;\u001a\u00020'2\u0006\u00108\u001a\u000203H\u0016J-\u0010<\u001a\u00020\u00102\f\u00101\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010&\u001a\u00020'2\b\u0010=\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010>R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00148TX\u0095\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006A"}, d2 = {"Lcom/facebook/react/ReactFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/facebook/react/modules/core/PermissionAwareActivity;", "<init>", "()V", "reactDelegate", "Lcom/facebook/react/ReactDelegate;", "getReactDelegate", "()Lcom/facebook/react/ReactDelegate;", "setReactDelegate", "(Lcom/facebook/react/ReactDelegate;)V", "disableHostLifecycleEvents", "", "permissionListener", "Lcom/facebook/react/modules/core/PermissionListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "reactNativeHost", "Lcom/facebook/react/ReactNativeHost;", "getReactNativeHost$annotations", "getReactNativeHost", "()Lcom/facebook/react/ReactNativeHost;", "reactHost", "Lcom/facebook/react/ReactHost;", "getReactHost", "()Lcom/facebook/react/ReactHost;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onPause", "onDestroy", "onActivityResult", "requestCode", "", "resultCode", UriUtil.DATA_SCHEME, "Landroid/content/Intent;", "onBackPressed", "onKeyUp", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onRequestPermissionsResult", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "checkPermission", "permission", "pid", "uid", "checkSelfPermission", "requestPermissions", "listener", "([Ljava/lang/String;ILcom/facebook/react/modules/core/PermissionListener;)V", "Builder", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactFragment extends Fragment implements PermissionAwareActivity {
    protected static final String ARG_COMPONENT_NAME = "arg_component_name";
    protected static final String ARG_DISABLE_HOST_LIFECYCLE_EVENTS = "arg_disable_host_lifecycle_events";
    protected static final String ARG_FABRIC_ENABLED = "arg_fabric_enabled";
    protected static final String ARG_LAUNCH_OPTIONS = "arg_launch_options";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean disableHostLifecycleEvents;
    private PermissionListener permissionListener;
    protected ReactDelegate reactDelegate;

    @Deprecated(message = "You should not use ReactNativeHost directly in the New Architecture. Use ReactHost instead.", replaceWith = @ReplaceWith(expression = "reactHost", imports = {}))
    protected static /* synthetic */ void getReactNativeHost$annotations() {
    }

    protected final ReactDelegate getReactDelegate() {
        ReactDelegate reactDelegate = this.reactDelegate;
        if (reactDelegate != null) {
            return reactDelegate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reactDelegate");
        return null;
    }

    protected final void setReactDelegate(ReactDelegate reactDelegate) {
        Intrinsics.checkNotNullParameter(reactDelegate, "<set-?>");
        this.reactDelegate = reactDelegate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String string = null;
        Bundle bundle = null;
        Bundle args = getArguments();
        if (args != null) {
            string = args.getString(ARG_COMPONENT_NAME);
            bundle = args.getBundle(ARG_LAUNCH_OPTIONS);
            this.disableHostLifecycleEvents = args.getBoolean(ARG_DISABLE_HOST_LIFECYCLE_EVENTS);
        }
        if (string == null) {
            throw new IllegalStateException("Cannot loadApp if component name is null".toString());
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        setReactDelegate(new ReactDelegate(fragmentActivityRequireActivity, getReactHost(), string, bundle));
    }

    protected ReactNativeHost getReactNativeHost() {
        FragmentActivity activity = getActivity();
        ReactApplication reactApplication = (ReactApplication) (activity != null ? activity.getApplication() : null);
        if (reactApplication != null) {
            return reactApplication.getReactNativeHost();
        }
        return null;
    }

    protected ReactHost getReactHost() {
        FragmentActivity activity = getActivity();
        ReactApplication reactApplication = (ReactApplication) (activity != null ? activity.getApplication() : null);
        if (reactApplication != null) {
            return reactApplication.getReactHost();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getReactDelegate().loadApp();
        return getReactDelegate().getReactRootView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.disableHostLifecycleEvents) {
            getReactDelegate().onHostResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (!this.disableHostLifecycleEvents) {
            getReactDelegate().onHostPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (!this.disableHostLifecycleEvents) {
            getReactDelegate().onHostDestroy();
        } else {
            getReactDelegate().unloadApp();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        getReactDelegate().onActivityResult(requestCode, resultCode, data, false);
    }

    public boolean onBackPressed() {
        return getReactDelegate().onBackPressed();
    }

    public boolean onKeyUp(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return getReactDelegate().shouldShowDevMenuOrReload(keyCode, event);
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissionListener it = this.permissionListener;
        if (it != null && it.onRequestPermissionsResult(requestCode, permissions, grantResults)) {
            this.permissionListener = null;
        }
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public int checkPermission(String permission, int pid, int uid) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.checkPermission(permission, pid, uid);
        }
        return 0;
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public int checkSelfPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.checkSelfPermission(permission);
        }
        return 0;
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public void requestPermissions(String[] permissions, int requestCode, PermissionListener listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.permissionListener = listener;
        requestPermissions(permissions, requestCode);
    }

    /* JADX INFO: compiled from: ReactFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0006\u0010\u0017\u001a\u00020\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/facebook/react/ReactFragment$Builder;", "", "<init>", "()V", "componentName", "", "getComponentName", "()Ljava/lang/String;", "setComponentName", "(Ljava/lang/String;)V", "launchOptions", "Landroid/os/Bundle;", "getLaunchOptions", "()Landroid/os/Bundle;", "setLaunchOptions", "(Landroid/os/Bundle;)V", "fabricEnabled", "", "getFabricEnabled$annotations", "getFabricEnabled", "()Z", "setFabricEnabled", "(Z)V", "build", "Lcom/facebook/react/ReactFragment;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        private String componentName;
        private boolean fabricEnabled = true;
        private Bundle launchOptions;

        @Deprecated(message = "Fabric is always enabled")
        public static /* synthetic */ void getFabricEnabled$annotations() {
        }

        public final String getComponentName() {
            return this.componentName;
        }

        /* JADX INFO: renamed from: setComponentName, reason: collision with other method in class */
        public final void m255setComponentName(String str) {
            this.componentName = str;
        }

        public final Bundle getLaunchOptions() {
            return this.launchOptions;
        }

        /* JADX INFO: renamed from: setLaunchOptions, reason: collision with other method in class */
        public final void m257setLaunchOptions(Bundle bundle) {
            this.launchOptions = bundle;
        }

        public final boolean getFabricEnabled() {
            return this.fabricEnabled;
        }

        /* JADX INFO: renamed from: setFabricEnabled, reason: collision with other method in class */
        public final void m256setFabricEnabled(boolean z) {
            this.fabricEnabled = z;
        }

        public final Builder setComponentName(String componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            this.componentName = componentName;
            return this;
        }

        public final Builder setLaunchOptions(Bundle launchOptions) {
            Intrinsics.checkNotNullParameter(launchOptions, "launchOptions");
            this.launchOptions = launchOptions;
            return this;
        }

        @Deprecated(message = "Fabric can no longer be disabled")
        public final Builder setFabricEnabled(boolean fabricEnabled) {
            return this;
        }

        public final ReactFragment build() {
            return ReactFragment.INSTANCE.newInstance(this.componentName, this.launchOptions);
        }
    }

    /* JADX INFO: compiled from: ReactFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0084T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\u00058\u0004X\u0085T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0004X\u0085T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/facebook/react/ReactFragment$Companion;", "", "<init>", "()V", "ARG_COMPONENT_NAME", "", "ARG_LAUNCH_OPTIONS", "ARG_FABRIC_ENABLED", "getARG_FABRIC_ENABLED$annotations", "ARG_DISABLE_HOST_LIFECYCLE_EVENTS", "getARG_DISABLE_HOST_LIFECYCLE_EVENTS$annotations", "newInstance", "Lcom/facebook/react/ReactFragment;", "componentName", "launchOptions", "Landroid/os/Bundle;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "We will remove this and use a different solution for handling Fragment lifecycle events.")
        protected static /* synthetic */ void getARG_DISABLE_HOST_LIFECYCLE_EVENTS$annotations() {
        }

        @Deprecated(message = "Fabric is always enabled")
        protected static /* synthetic */ void getARG_FABRIC_ENABLED$annotations() {
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ReactFragment newInstance(String componentName, Bundle launchOptions) {
            Bundle args = new Bundle();
            args.putString(ReactFragment.ARG_COMPONENT_NAME, componentName);
            args.putBundle(ReactFragment.ARG_LAUNCH_OPTIONS, launchOptions);
            args.putBoolean(ReactFragment.ARG_FABRIC_ENABLED, true);
            ReactFragment $this$newInstance_u24lambda_u241 = new ReactFragment();
            $this$newInstance_u24lambda_u241.setArguments(args);
            return $this$newInstance_u24lambda_u241;
        }
    }
}
