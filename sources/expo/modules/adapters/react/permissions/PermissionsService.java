package expo.modules.adapters.react.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import expo.modules.core.ModuleRegistry;
import expo.modules.core.Promise;
import expo.modules.core.interfaces.ActivityProvider;
import expo.modules.core.interfaces.InternalModule;
import expo.modules.core.interfaces.LifecycleEventListener;
import expo.modules.core.interfaces.services.UIManager;
import expo.modules.interfaces.permissions.Permissions;
import expo.modules.interfaces.permissions.PermissionsResponse;
import expo.modules.interfaces.permissions.PermissionsResponseListener;
import expo.modules.interfaces.permissions.PermissionsStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u001d\u0010\u001c\u001a\u00020\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u0018\u0010!\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\rH\u0002J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0002J\u0016\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020)0(0'H\u0016J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016J)\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0016¢\u0006\u0002\u00100J)\u00101\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0016¢\u0006\u0002\u00100J)\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u000f2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0016¢\u0006\u0002\u00104J)\u00105\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u000f2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0016¢\u0006\u0002\u00104J!\u00106\u001a\u00020\r2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0016¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u0010\u00109\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u0010\u0010:\u001a\u00020;2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u0010\u0010<\u001a\u00020;2\u0006\u0010\u001b\u001a\u00020\u0012H\u0014J\u0010\u0010=\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0012H\u0014J1\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020@0?2\u000e\u0010A\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u00112\u0006\u0010B\u001a\u00020CH\u0002¢\u0006\u0002\u0010DJ\u0018\u0010E\u001a\u00020@2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010F\u001a\u00020;H\u0002J%\u0010G\u001a\u00020\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u00112\u0006\u0010%\u001a\u00020\u000fH\u0014¢\u0006\u0002\u0010HJ#\u0010I\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010%\u001a\u00020\u000fH\u0004¢\u0006\u0002\u0010HJ\b\u0010J\u001a\u00020KH\u0002J\b\u0010L\u001a\u00020\u001dH\u0002J\b\u0010M\u001a\u00020\rH\u0002J\b\u0010N\u001a\u00020\u001dH\u0016J\b\u0010O\u001a\u00020\u001dH\u0016J\b\u0010P\u001a\u00020\u001dH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R&\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0004\u0012\u00020\u000f0\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lexpo/modules/adapters/react/permissions/PermissionsService;", "Lexpo/modules/core/interfaces/InternalModule;", "Lexpo/modules/interfaces/permissions/Permissions;", "Lexpo/modules/core/interfaces/LifecycleEventListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "mActivityProvider", "Lexpo/modules/core/interfaces/ActivityProvider;", "mWriteSettingsPermissionBeingAsked", "", "mAskAsyncListener", "Lexpo/modules/interfaces/permissions/PermissionsResponseListener;", "mAskAsyncRequestedPermissions", "", "", "[Ljava/lang/String;", "mPendingPermissionCalls", "Ljava/util/Queue;", "Lkotlin/Pair;", "mCurrentPermissionListener", "mAskedPermissionsCache", "Landroid/content/SharedPreferences;", "didAsk", "permission", "addToAskedPermissionsCache", "", "permissions", "([Ljava/lang/String;)V", "isBlocked", "setBlocked", "blocked", "blockedPermissionKey", "withBlockedTracking", "listener", "getExportedInterfaces", "", "Ljava/lang/Class;", "", "onCreate", "moduleRegistry", "Lexpo/modules/core/ModuleRegistry;", "getPermissionsWithPromise", BaseJavaModule.METHOD_TYPE_PROMISE, "Lexpo/modules/core/Promise;", "(Lexpo/modules/core/Promise;[Ljava/lang/String;)V", "askForPermissionsWithPromise", "getPermissions", "responseListener", "(Lexpo/modules/interfaces/permissions/PermissionsResponseListener;[Ljava/lang/String;)V", "askForPermissions", "hasGrantedPermissions", "([Ljava/lang/String;)Z", "isPermissionPresentInManifest", "isPermissionGranted", "getManifestPermission", "", "getManifestPermissionFromContext", "shouldShowRequestPermissionRationale", "parseNativeResult", "", "Lexpo/modules/interfaces/permissions/PermissionsResponse;", "permissionsString", "grantResults", "", "([Ljava/lang/String;[I)Ljava/util/Map;", "getPermissionResponseFromNativeResponse", "result", "askForManifestPermissions", "([Ljava/lang/String;Lexpo/modules/interfaces/permissions/PermissionsResponseListener;)V", "delegateRequestToActivity", "createListenerWithPendingPermissionsRequest", "Lcom/facebook/react/modules/core/PermissionListener;", "askForWriteSettingsPermissionFirst", "hasWriteSettingsPermission", "onHostResume", "onHostPause", "onHostDestroy", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PermissionsService implements InternalModule, Permissions, LifecycleEventListener {
    private final Context context;
    private ActivityProvider mActivityProvider;
    private PermissionsResponseListener mAskAsyncListener;
    private String[] mAskAsyncRequestedPermissions;
    private SharedPreferences mAskedPermissionsCache;
    private PermissionsResponseListener mCurrentPermissionListener;
    private final Queue<Pair<String[], PermissionsResponseListener>> mPendingPermissionCalls;
    private boolean mWriteSettingsPermissionBeingAsked;

    public PermissionsService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mPendingPermissionCalls = new LinkedList();
    }

    public final Context getContext() {
        return this.context;
    }

    private final boolean didAsk(String permission) {
        SharedPreferences sharedPreferences = this.mAskedPermissionsCache;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(permission, false);
    }

    private final void addToAskedPermissionsCache(String[] permissions) {
        SharedPreferences $this$edit$iv = this.mAskedPermissionsCache;
        if ($this$edit$iv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAskedPermissionsCache");
            $this$edit$iv = null;
        }
        SharedPreferences.Editor editor$iv = $this$edit$iv.edit();
        for (String str : permissions) {
            editor$iv.putBoolean(str, true);
        }
        editor$iv.commit();
    }

    private final boolean isBlocked(String permission) {
        SharedPreferences sharedPreferences = this.mAskedPermissionsCache;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(blockedPermissionKey(permission), false);
    }

    private final void setBlocked(String permission, boolean blocked) {
        SharedPreferences $this$edit$iv = this.mAskedPermissionsCache;
        if ($this$edit$iv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAskedPermissionsCache");
            $this$edit$iv = null;
        }
        SharedPreferences.Editor editor$iv = $this$edit$iv.edit();
        editor$iv.putBoolean(blockedPermissionKey(permission), blocked);
        editor$iv.commit();
    }

    private final String blockedPermissionKey(String permission) {
        return "blocked:" + permission;
    }

    private final PermissionsResponseListener withBlockedTracking(final PermissionsResponseListener listener) {
        return new PermissionsResponseListener() { // from class: expo.modules.adapters.react.permissions.PermissionsService$$ExternalSyntheticLambda1
            @Override // expo.modules.interfaces.permissions.PermissionsResponseListener
            public final void onResult(Map map) {
                PermissionsService.withBlockedTracking$lambda$4(listener, this, map);
            }
        };
    }

    static final void withBlockedTracking$lambda$4(PermissionsResponseListener $listener, PermissionsService this$0, Map result) {
        PermissionsResponse permissionsResponse;
        Intrinsics.checkNotNull(result);
        Map $this$mapValues$iv = result;
        int $i$f$mapValues = 0;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String permission = (String) entry.getKey();
            PermissionsResponse response = (PermissionsResponse) entry.getValue();
            Map $this$mapValues$iv2 = $this$mapValues$iv;
            if (response.getStatus() != PermissionsStatus.DENIED) {
                Intrinsics.checkNotNull(permission);
                this$0.setBlocked(permission, false);
                permissionsResponse = response;
            } else {
                Intrinsics.checkNotNull(permission);
                boolean blocked = !this$0.shouldShowRequestPermissionRationale(permission);
                this$0.setBlocked(permission, blocked);
                permissionsResponse = new PermissionsResponse(response.getStatus(), !blocked);
            }
            destination$iv$iv.put(key, permissionsResponse);
            $this$mapValues$iv = $this$mapValues$iv2;
            $i$f$mapValues = $i$f$mapValues;
        }
        $listener.onResult(destination$iv$iv);
    }

    @Override // expo.modules.core.interfaces.InternalModule
    public List<Class<? extends Object>> getExportedInterfaces() {
        return CollectionsKt.listOf(Permissions.class);
    }

    @Override // expo.modules.core.interfaces.RegistryLifecycleListener
    public void onCreate(ModuleRegistry moduleRegistry) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(moduleRegistry, "moduleRegistry");
        ActivityProvider activityProvider = (ActivityProvider) moduleRegistry.getModule(ActivityProvider.class);
        if (activityProvider == null) {
            throw new IllegalStateException("Couldn't find implementation for ActivityProvider.");
        }
        this.mActivityProvider = activityProvider;
        ((UIManager) moduleRegistry.getModule(UIManager.class)).registerLifecycleEventListener(this);
        SharedPreferences sharedPreferences = this.context.getApplicationContext().getSharedPreferences("expo.modules.permissions.asked", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.mAskedPermissionsCache = sharedPreferences;
    }

    @Override // expo.modules.interfaces.permissions.Permissions
    public void getPermissionsWithPromise(final Promise promise, String... permissions) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        getPermissions(new PermissionsResponseListener() { // from class: expo.modules.adapters.react.permissions.PermissionsService$$ExternalSyntheticLambda4
            @Override // expo.modules.interfaces.permissions.PermissionsResponseListener
            public final void onResult(Map map) {
                PermissionsService.getPermissionsWithPromise$lambda$9(promise, map);
            }
        }, (String[]) Arrays.copyOf(permissions, permissions.length));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    static final void getPermissionsWithPromise$lambda$9(Promise $promise, Map permissionsMap) {
        boolean areAllGranted;
        boolean areAllDenied;
        PermissionsResponse response;
        String status;
        boolean z;
        Intrinsics.checkNotNullParameter(permissionsMap, "permissionsMap");
        boolean canAskAgain = false;
        if (!permissionsMap.isEmpty()) {
            Iterator it = permissionsMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry element$iv = (Map.Entry) it.next();
                    PermissionsResponse response2 = (PermissionsResponse) element$iv.getValue();
                    if ((response2.getStatus() == PermissionsStatus.GRANTED ? 1 : 0) == 0) {
                        areAllGranted = false;
                        break;
                    }
                } else {
                    areAllGranted = true;
                    break;
                }
            }
        } else {
            areAllGranted = true;
        }
        if (permissionsMap.isEmpty()) {
            areAllDenied = false;
        } else {
            if (!permissionsMap.isEmpty()) {
                Iterator it2 = permissionsMap.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry element$iv2 = (Map.Entry) it2.next();
                        PermissionsResponse response3 = (PermissionsResponse) element$iv2.getValue();
                        if ((response3.getStatus() == PermissionsStatus.DENIED ? 1 : 0) == 0) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                areAllDenied = true;
            } else {
                areAllDenied = false;
            }
        }
        if (!permissionsMap.isEmpty()) {
            Iterator it3 = permissionsMap.entrySet().iterator();
            do {
                if (!it3.hasNext()) {
                    canAskAgain = true;
                    break;
                } else {
                    Map.Entry element$iv3 = (Map.Entry) it3.next();
                    response = (PermissionsResponse) element$iv3.getValue();
                }
            } while (response.getCanAskAgain());
        } else {
            canAskAgain = true;
        }
        Bundle $this$getPermissionsWithPromise_u24lambda_u249_u24lambda_u248 = new Bundle();
        $this$getPermissionsWithPromise_u24lambda_u249_u24lambda_u248.putString(PermissionsResponse.EXPIRES_KEY, "never");
        if (areAllGranted) {
            status = PermissionsStatus.GRANTED.getStatus();
        } else {
            status = areAllDenied ? PermissionsStatus.DENIED.getStatus() : PermissionsStatus.UNDETERMINED.getStatus();
        }
        $this$getPermissionsWithPromise_u24lambda_u249_u24lambda_u248.putString("status", status);
        $this$getPermissionsWithPromise_u24lambda_u249_u24lambda_u248.putBoolean(PermissionsResponse.CAN_ASK_AGAIN_KEY, canAskAgain);
        $this$getPermissionsWithPromise_u24lambda_u249_u24lambda_u248.putBoolean(PermissionsResponse.GRANTED_KEY, areAllGranted);
        $promise.resolve($this$getPermissionsWithPromise_u24lambda_u249_u24lambda_u248);
    }

    @Override // expo.modules.interfaces.permissions.Permissions
    public void askForPermissionsWithPromise(final Promise promise, final String... permissions) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        askForPermissions(new PermissionsResponseListener() { // from class: expo.modules.adapters.react.permissions.PermissionsService$$ExternalSyntheticLambda0
            @Override // expo.modules.interfaces.permissions.PermissionsResponseListener
            public final void onResult(Map map) {
                PermissionsService permissionsService = this.f$0;
                Promise promise2 = promise;
                String[] strArr = permissions;
                permissionsService.getPermissionsWithPromise(promise2, (String[]) Arrays.copyOf(strArr, strArr.length));
            }
        }, (String[]) Arrays.copyOf(permissions, permissions.length));
    }

    @Override // expo.modules.interfaces.permissions.Permissions
    public void getPermissions(PermissionsResponseListener responseListener, String... permissions) {
        int i;
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Collection destination$iv$iv = new ArrayList(permissions.length);
        for (String str : permissions) {
            if (isPermissionGranted(str)) {
                i = 0;
            } else {
                i = -1;
            }
            destination$iv$iv.add(Integer.valueOf(i));
        }
        responseListener.onResult(parseNativeResult(permissions, CollectionsKt.toIntArray((List) destination$iv$iv)));
    }

    @Override // expo.modules.interfaces.permissions.Permissions
    public void askForPermissions(final PermissionsResponseListener responseListener, String... permissions) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (permissions.length == 0) {
            responseListener.onResult(new LinkedHashMap());
            return;
        }
        if (ArraysKt.contains(permissions, "android.permission.WRITE_SETTINGS")) {
            List $this$askForPermissions_u24lambda_u2412 = ArraysKt.toMutableList(permissions);
            $this$askForPermissions_u24lambda_u2412.remove("android.permission.WRITE_SETTINGS");
            List $this$toTypedArray$iv = $this$askForPermissions_u24lambda_u2412;
            String[] permissionsToAsk = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
            PermissionsResponseListener newListener = new PermissionsResponseListener() { // from class: expo.modules.adapters.react.permissions.PermissionsService$$ExternalSyntheticLambda2
                @Override // expo.modules.interfaces.permissions.PermissionsResponseListener
                public final void onResult(Map map) {
                    PermissionsService.askForPermissions$lambda$13(this.f$0, responseListener, map);
                }
            };
            if (!hasWriteSettingsPermission()) {
                if (this.mAskAsyncListener != null) {
                    throw new IllegalStateException("Another permissions request is in progress. Await the old request and then try again.");
                }
                this.mAskAsyncListener = newListener;
                this.mAskAsyncRequestedPermissions = permissionsToAsk;
                addToAskedPermissionsCache(new String[]{"android.permission.WRITE_SETTINGS"});
                askForWriteSettingsPermissionFirst();
                return;
            }
            if (permissionsToAsk.length == 0) {
                newListener.onResult(new LinkedHashMap());
                return;
            } else {
                askForManifestPermissions(permissionsToAsk, withBlockedTracking(newListener));
                return;
            }
        }
        askForManifestPermissions(permissions, withBlockedTracking(responseListener));
    }

    static final void askForPermissions$lambda$13(PermissionsService this$0, PermissionsResponseListener $responseListener, Map it) {
        int status;
        if (this$0.hasWriteSettingsPermission()) {
            status = 0;
        } else {
            status = -1;
        }
        Intrinsics.checkNotNull(it);
        it.put("android.permission.WRITE_SETTINGS", this$0.getPermissionResponseFromNativeResponse("android.permission.WRITE_SETTINGS", status));
        $responseListener.onResult(it);
    }

    @Override // expo.modules.interfaces.permissions.Permissions
    public boolean hasGrantedPermissions(String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            if (!isPermissionGranted(str)) {
                return false;
            }
        }
        return true;
    }

    @Override // expo.modules.interfaces.permissions.Permissions
    public boolean isPermissionPresentInManifest(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        try {
            PackageInfo $this$isPermissionPresentInManifest_u24lambda_u2415 = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 4096);
            if ($this$isPermissionPresentInManifest_u24lambda_u2415 == null) {
                return false;
            }
            String[] strArr = $this$isPermissionPresentInManifest_u24lambda_u2415.requestedPermissions;
            Intrinsics.checkNotNull(strArr);
            return ArraysKt.contains(strArr, permission);
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    private final boolean isPermissionGranted(String permission) {
        if (Intrinsics.areEqual(permission, "android.permission.WRITE_SETTINGS")) {
            return hasWriteSettingsPermission();
        }
        return getManifestPermission(permission) == 0;
    }

    private final int getManifestPermission(String permission) {
        Activity it;
        ActivityProvider activityProvider = this.mActivityProvider;
        if (activityProvider != null && (it = activityProvider.getCurrentActivity()) != null && (it instanceof PermissionAwareActivity)) {
            return ContextCompat.checkSelfPermission(it, permission);
        }
        return getManifestPermissionFromContext(permission);
    }

    protected int getManifestPermissionFromContext(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return ContextCompat.checkSelfPermission(this.context, permission);
    }

    protected boolean shouldShowRequestPermissionRationale(String permission) {
        Activity it;
        Intrinsics.checkNotNullParameter(permission, "permission");
        ActivityProvider activityProvider = this.mActivityProvider;
        return (activityProvider == null || (it = activityProvider.getCurrentActivity()) == null || !ActivityCompat.shouldShowRequestPermissionRationale(it, permission)) ? false : true;
    }

    private final Map<String, PermissionsResponse> parseNativeResult(String[] permissionsString, int[] grantResults) {
        HashMap $this$parseNativeResult_u24lambda_u2419 = new HashMap();
        Iterable $this$forEach$iv = ArraysKt.zip(grantResults, (Object[]) permissionsString);
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            int result = ((Number) pair.component1()).intValue();
            String permission = (String) pair.component2();
            $this$parseNativeResult_u24lambda_u2419.put(permission, getPermissionResponseFromNativeResponse(permission, result));
        }
        return $this$parseNativeResult_u24lambda_u2419;
    }

    private final PermissionsResponse getPermissionResponseFromNativeResponse(String permission, int result) {
        PermissionsStatus status;
        if (result == 0) {
            status = PermissionsStatus.GRANTED;
        } else {
            status = didAsk(permission) ? PermissionsStatus.DENIED : PermissionsStatus.UNDETERMINED;
        }
        boolean z = true;
        if (status == PermissionsStatus.DENIED && isBlocked(permission)) {
            z = false;
        }
        return new PermissionsResponse(status, z);
    }

    protected void askForManifestPermissions(String[] permissions, PermissionsResponseListener listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        delegateRequestToActivity((String[]) Arrays.copyOf(permissions, permissions.length), listener);
    }

    protected final void delegateRequestToActivity(String[] permissions, PermissionsResponseListener listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        addToAskedPermissionsCache(permissions);
        ActivityProvider activityProvider = this.mActivityProvider;
        Activity currentActivity = activityProvider != null ? activityProvider.getCurrentActivity() : null;
        if (currentActivity instanceof PermissionAwareActivity) {
            synchronized (this) {
                if (this.mCurrentPermissionListener != null) {
                    Boolean.valueOf(this.mPendingPermissionCalls.add(TuplesKt.to(permissions, listener)));
                } else {
                    this.mCurrentPermissionListener = listener;
                    ((PermissionAwareActivity) currentActivity).requestPermissions(permissions, 13, createListenerWithPendingPermissionsRequest());
                    Unit unit = Unit.INSTANCE;
                }
            }
            return;
        }
        int length = permissions.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = -1;
        }
        listener.onResult(parseNativeResult(permissions, iArr));
    }

    private final PermissionListener createListenerWithPendingPermissionsRequest() {
        return new PermissionListener() { // from class: expo.modules.adapters.react.permissions.PermissionsService$$ExternalSyntheticLambda3
            @Override // com.facebook.react.modules.core.PermissionListener
            public final boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
                return PermissionsService.createListenerWithPendingPermissionsRequest$lambda$24(this.f$0, i, strArr, iArr);
            }
        };
    }

    static final boolean createListenerWithPendingPermissionsRequest$lambda$24(PermissionsService this$0, int requestCode, String[] receivePermissions, int[] grantResults) {
        int i;
        Intrinsics.checkNotNullParameter(receivePermissions, "receivePermissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 13) {
            synchronized (this$0) {
                PermissionsResponseListener currentListener = this$0.mCurrentPermissionListener;
                if (currentListener == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                currentListener.onResult(this$0.parseNativeResult(receivePermissions, grantResults));
                this$0.mCurrentPermissionListener = null;
                Pair<String[], PermissionsResponseListener> pairPoll = this$0.mPendingPermissionCalls.poll();
                if (pairPoll != null) {
                    ActivityProvider activityProvider = this$0.mActivityProvider;
                    Activity currentActivity = activityProvider != null ? activityProvider.getCurrentActivity() : null;
                    PermissionAwareActivity activity = currentActivity instanceof PermissionAwareActivity ? (PermissionAwareActivity) currentActivity : null;
                    if (activity != null) {
                        this$0.mCurrentPermissionListener = pairPoll.getSecond();
                        activity.requestPermissions(pairPoll.getFirst(), 13, this$0.createListenerWithPendingPermissionsRequest());
                        return false;
                    }
                    PermissionsResponseListener second = pairPoll.getSecond();
                    String[] first = pairPoll.getFirst();
                    int length = pairPoll.getFirst().length;
                    int[] iArr = new int[length];
                    int i2 = 0;
                    while (true) {
                        i = -1;
                        if (i2 >= length) {
                            break;
                        }
                        iArr[i2] = -1;
                        i2++;
                    }
                    second.onResult(this$0.parseNativeResult(first, iArr));
                    Iterable $this$forEach$iv = this$0.mPendingPermissionCalls;
                    for (Object element$iv : $this$forEach$iv) {
                        Pair it = (Pair) element$iv;
                        PermissionsResponseListener permissionsResponseListener = (PermissionsResponseListener) it.getSecond();
                        int i3 = i;
                        String[] strArr = (String[]) it.getFirst();
                        int length2 = ((Object[]) it.getFirst()).length;
                        int[] iArr2 = new int[length2];
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        for (int i4 = 0; i4 < length2; i4++) {
                            iArr2[i4] = i3;
                        }
                        permissionsResponseListener.onResult(this$0.parseNativeResult(strArr, iArr2));
                        $this$forEach$iv = $this$forEach$iv2;
                        i = i3;
                    }
                    this$0.mPendingPermissionCalls.clear();
                }
                return true;
            }
        }
        return false;
    }

    private final void askForWriteSettingsPermissionFirst() {
        Intent it = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        String $this$toUri$iv = "package:" + this.context.getPackageName();
        it.setData(Uri.parse($this$toUri$iv));
        it.addFlags(268435456);
        this.mWriteSettingsPermissionBeingAsked = true;
        this.context.startActivity(it);
    }

    private final boolean hasWriteSettingsPermission() {
        return Settings.System.canWrite(this.context.getApplicationContext());
    }

    @Override // expo.modules.core.interfaces.LifecycleEventListener
    public void onHostResume() {
        if (!this.mWriteSettingsPermissionBeingAsked) {
            return;
        }
        this.mWriteSettingsPermissionBeingAsked = false;
        PermissionsResponseListener askAsyncListener = this.mAskAsyncListener;
        Intrinsics.checkNotNull(askAsyncListener);
        String[] askAsyncRequestedPermissions = this.mAskAsyncRequestedPermissions;
        Intrinsics.checkNotNull(askAsyncRequestedPermissions);
        this.mAskAsyncListener = null;
        this.mAskAsyncRequestedPermissions = null;
        if (!(askAsyncRequestedPermissions.length == 0)) {
            askForManifestPermissions(askAsyncRequestedPermissions, askAsyncListener);
        } else {
            askAsyncListener.onResult(new LinkedHashMap());
        }
    }

    @Override // expo.modules.core.interfaces.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // expo.modules.core.interfaces.LifecycleEventListener
    public void onHostDestroy() {
    }
}
