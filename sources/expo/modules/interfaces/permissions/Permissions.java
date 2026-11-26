package expo.modules.interfaces.permissions;

import expo.modules.core.Promise;

/* JADX INFO: loaded from: classes5.dex */
public interface Permissions {
    void askForPermissions(PermissionsResponseListener permissionsResponseListener, String... strArr);

    void askForPermissionsWithPromise(Promise promise, String... strArr);

    void getPermissions(PermissionsResponseListener permissionsResponseListener, String... strArr);

    void getPermissionsWithPromise(Promise promise, String... strArr);

    boolean hasGrantedPermissions(String... strArr);

    boolean isPermissionPresentInManifest(String str);

    static void getPermissionsWithPermissionsManager(Permissions permissionsManager, Promise promise, String... permissions) {
        if (permissionsManager == null) {
            promise.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?");
        } else {
            permissionsManager.getPermissionsWithPromise(promise, permissions);
        }
    }

    static void getPermissionsWithPermissionsManager(Permissions permissionsManager, final expo.modules.kotlin.Promise promise, String... permissions) {
        getPermissionsWithPermissionsManager(permissionsManager, new Promise() { // from class: expo.modules.interfaces.permissions.Permissions.1
            @Override // expo.modules.core.Promise
            public void resolve(Object value) {
                promise.resolve(value);
            }

            @Override // expo.modules.core.Promise
            public void reject(String c, String m, Throwable e) {
                promise.reject(c, m, e);
            }
        }, permissions);
    }

    static void askForPermissionsWithPermissionsManager(Permissions permissionsManager, Promise promise, String... permissions) {
        if (permissionsManager == null) {
            promise.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?");
        } else {
            permissionsManager.askForPermissionsWithPromise(promise, permissions);
        }
    }

    static void askForPermissionsWithPermissionsManager(Permissions permissionsManager, final expo.modules.kotlin.Promise promise, String... permissions) {
        askForPermissionsWithPermissionsManager(permissionsManager, new Promise() { // from class: expo.modules.interfaces.permissions.Permissions.2
            @Override // expo.modules.core.Promise
            public void resolve(Object value) {
                promise.resolve(value);
            }

            @Override // expo.modules.core.Promise
            public void reject(String c, String m, Throwable e) {
                promise.reject(c, m, e);
            }
        }, permissions);
    }
}
