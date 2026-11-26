package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.LocalNetworkPermissionUtil;
import com.facebook.react.interfaces.fabric.ReactSurface;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.core.PermissionListener;
import com.facebook.react.views.view.WindowUtilKt;
import com.facebook.systrace.Systrace;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ReactActivityDelegate {
    private final Activity mActivity;
    private final String mMainComponentName;
    private PermissionListener mPermissionListener;
    private Callback mPermissionsCallback;
    private ReactDelegate mReactDelegate;

    @Deprecated
    public ReactActivityDelegate(Activity activity, String mainComponentName) {
        this.mActivity = activity;
        this.mMainComponentName = mainComponentName;
    }

    public ReactActivityDelegate(ReactActivity activity, String mainComponentName) {
        this.mActivity = activity;
        this.mMainComponentName = mainComponentName;
    }

    protected Bundle getLaunchOptions() {
        return null;
    }

    protected Bundle composeLaunchOptions() {
        return getLaunchOptions();
    }

    protected ReactRootView createRootView() {
        return null;
    }

    @Deprecated
    protected ReactNativeHost getReactNativeHost() {
        return ((ReactApplication) getPlainActivity().getApplication()).getReactNativeHost();
    }

    public ReactHost getReactHost() {
        return ((ReactApplication) getPlainActivity().getApplication()).getReactHost();
    }

    protected ReactDelegate getReactDelegate() {
        return this.mReactDelegate;
    }

    @Deprecated
    public ReactInstanceManager getReactInstanceManager() {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).getReactInstanceManager();
    }

    public String getMainComponentName() {
        return this.mMainComponentName;
    }

    public void onCreate(Bundle savedInstanceState) {
        Systrace.traceSection(0L, "ReactActivityDelegate.onCreate::init", new Runnable() { // from class: com.facebook.react.ReactActivityDelegate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1() {
        Window window;
        final String mainComponentName = getMainComponentName();
        Bundle launchOptions = composeLaunchOptions();
        if (this.mActivity != null && (window = this.mActivity.getWindow()) != null) {
            WindowUtilKt.updateEdgeToEdgeFeatureFlag(this.mActivity);
            if (Build.VERSION.SDK_INT >= 26 && isWideColorGamutEnabled()) {
                window.setColorMode(1);
            }
        }
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            this.mReactDelegate = new ReactDelegate(getPlainActivity(), getReactHost(), mainComponentName, launchOptions);
        } else {
            this.mReactDelegate = new ReactDelegate(getPlainActivity(), getReactNativeHost(), mainComponentName, launchOptions, isFabricEnabled()) { // from class: com.facebook.react.ReactActivityDelegate.1
                @Override // com.facebook.react.ReactDelegate
                protected ReactRootView createRootView() {
                    ReactRootView rootView = ReactActivityDelegate.this.createRootView();
                    if (rootView == null) {
                        return super.createRootView();
                    }
                    return rootView;
                }
            };
        }
        if (mainComponentName != null) {
            LocalNetworkPermissionUtil.requestLocalNetworkAccessIfNeeded(getPlainActivity(), new Runnable() { // from class: com.facebook.react.ReactActivityDelegate$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onCreate$0(mainComponentName);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: loadApp, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$0(String appKey) {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).loadApp((String) Objects.requireNonNull(appKey));
        getPlainActivity().setContentView(this.mReactDelegate.getReactRootView());
    }

    public void setReactSurface(ReactSurface reactSurface) {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).setReactSurface(reactSurface);
    }

    public void setReactRootView(ReactRootView reactRootView) {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).setReactRootView(reactRootView);
    }

    public void onUserLeaveHint() {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onUserLeaveHint();
    }

    public void onPause() {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onHostPause();
    }

    public void onResume() {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onHostResume();
        if (this.mPermissionsCallback != null) {
            this.mPermissionsCallback.invoke(new Object[0]);
            this.mPermissionsCallback = null;
        }
    }

    public void onDestroy() {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onHostDestroy();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onActivityResult(requestCode, resultCode, data, true);
    }

    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onKeyDown(keyCode, event);
    }

    public boolean onKeyUp(int keyCode, KeyEvent event) {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).shouldShowDevMenuOrReload(keyCode, event);
    }

    public boolean onKeyLongPress(int keyCode, KeyEvent event) {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onKeyLongPress(keyCode);
    }

    public boolean onBackPressed() {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onBackPressed();
    }

    public boolean onNewIntent(Intent intent) {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onNewIntent((Intent) Objects.requireNonNull(intent));
    }

    public void onWindowFocusChanged(boolean hasFocus) {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onWindowFocusChanged(hasFocus);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).onConfigurationChanged(newConfig);
    }

    public void requestPermissions(String[] permissions, int requestCode, PermissionListener listener) {
        this.mPermissionListener = listener;
        getPlainActivity().requestPermissions(permissions, requestCode);
    }

    public void onRequestPermissionsResult(final int requestCode, final String[] permissions, final int[] grantResults) {
        LifecycleState lifecycle;
        Callback permissionsCallback = new Callback() { // from class: com.facebook.react.ReactActivityDelegate$$ExternalSyntheticLambda1
            @Override // com.facebook.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                this.f$0.lambda$onRequestPermissionsResult$2(requestCode, permissions, grantResults, objArr);
            }
        };
        if (isFabricEnabled()) {
            ReactHost reactHost = getReactHost();
            lifecycle = reactHost != null ? reactHost.getLifecycleState() : LifecycleState.BEFORE_CREATE;
        } else {
            ReactNativeHost reactNativeHost = getReactNativeHost();
            if (!reactNativeHost.hasInstance()) {
                lifecycle = LifecycleState.BEFORE_CREATE;
            } else {
                lifecycle = reactNativeHost.getReactInstanceManager().getLifecycleState();
            }
        }
        if (lifecycle == LifecycleState.RESUMED) {
            permissionsCallback.invoke(new Object[0]);
        } else {
            this.mPermissionsCallback = permissionsCallback;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRequestPermissionsResult$2(int requestCode, String[] permissions, int[] grantResults, Object[] args) {
        if (this.mPermissionListener != null && this.mPermissionListener.onRequestPermissionsResult(requestCode, permissions, grantResults)) {
            this.mPermissionListener = null;
        }
    }

    protected Context getContext() {
        return (Context) Assertions.assertNotNull(this.mActivity);
    }

    protected Activity getPlainActivity() {
        return (Activity) getContext();
    }

    protected ReactActivity getReactActivity() {
        return (ReactActivity) getContext();
    }

    public ReactContext getCurrentReactContext() {
        return ((ReactDelegate) Objects.requireNonNull(this.mReactDelegate)).getCurrentReactContext();
    }

    protected boolean isFabricEnabled() {
        return true;
    }

    protected boolean isWideColorGamutEnabled() {
        return false;
    }
}
