package expo.modules.kotlin.activityresult;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataPersistor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0001H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"EXPIRE_KEY", "", "EXPIRATION_TIME", "", "toBundle", "Landroid/os/Bundle;", "toBase64", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DataPersistorKt {
    public static final long EXPIRATION_TIME = 300000;
    public static final String EXPIRE_KEY = "expire";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle toBundle(String $this$toBundle) {
        byte[] bytes = Base64.decode($this$toBundle, 0);
        Parcel $this$toBundle_u24lambda_u240 = Parcel.obtain();
        $this$toBundle_u24lambda_u240.unmarshall(bytes, 0, bytes.length);
        $this$toBundle_u24lambda_u240.setDataPosition(0);
        Bundle bundle = $this$toBundle_u24lambda_u240.readBundle(DataPersistor.class.getClassLoader());
        $this$toBundle_u24lambda_u240.recycle();
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toBase64(Bundle $this$toBase64) {
        Parcel $this$toBase64_u24lambda_u241 = Parcel.obtain();
        $this$toBase64_u24lambda_u241.writeBundle($this$toBase64);
        byte[] bytes = $this$toBase64_u24lambda_u241.marshall();
        $this$toBase64_u24lambda_u241.recycle();
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
