package expo.modules.kotlin.devtools.cdp;

import expo.modules.kotlin.devtools.OkHttpExtensionsKt;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CdpNetworkTypes.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tj\u0002`\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB%\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\r\u0010\u0013J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\r\u0010\u001e\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0019\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tj\u0002`\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JK\u0010\"\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tj\u0002`\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tj\u0002`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lexpo/modules/kotlin/devtools/cdp/RequestWillBeSentExtraInfoParams;", "Lexpo/modules/kotlin/devtools/cdp/JsonSerializable;", "requestId", "", "Lexpo/modules/kotlin/devtools/cdp/RequestId;", "associatedCookies", "", "", "headers", "", "Lexpo/modules/kotlin/devtools/cdp/Headers;", "connectTiming", "Lexpo/modules/kotlin/devtools/cdp/ConnectTiming;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lexpo/modules/kotlin/devtools/cdp/ConnectTiming;)V", "now", "Ljava/math/BigDecimal;", "request", "Lokhttp3/Request;", "(Ljava/math/BigDecimal;Ljava/lang/String;Lokhttp3/Request;)V", "getRequestId", "()Ljava/lang/String;", "getAssociatedCookies", "()Ljava/util/List;", "getHeaders", "()Ljava/util/Map;", "getConnectTiming", "()Lexpo/modules/kotlin/devtools/cdp/ConnectTiming;", "toJSONObject", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestWillBeSentExtraInfoParams implements JsonSerializable {
    private final List<Object> associatedCookies;
    private final ConnectTiming connectTiming;
    private final Map<String, String> headers;
    private final String requestId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestWillBeSentExtraInfoParams copy$default(RequestWillBeSentExtraInfoParams requestWillBeSentExtraInfoParams, String str, List list, Map map, ConnectTiming connectTiming, int i, Object obj) {
        if ((i & 1) != 0) {
            str = requestWillBeSentExtraInfoParams.requestId;
        }
        if ((i & 2) != 0) {
            list = requestWillBeSentExtraInfoParams.associatedCookies;
        }
        if ((i & 4) != 0) {
            map = requestWillBeSentExtraInfoParams.headers;
        }
        if ((i & 8) != 0) {
            connectTiming = requestWillBeSentExtraInfoParams.connectTiming;
        }
        return requestWillBeSentExtraInfoParams.copy(str, list, map, connectTiming);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final List<Object> component2() {
        return this.associatedCookies;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ConnectTiming getConnectTiming() {
        return this.connectTiming;
    }

    public final RequestWillBeSentExtraInfoParams copy(String requestId, List<? extends Object> associatedCookies, Map<String, String> headers, ConnectTiming connectTiming) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(associatedCookies, "associatedCookies");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(connectTiming, "connectTiming");
        return new RequestWillBeSentExtraInfoParams(requestId, associatedCookies, headers, connectTiming);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestWillBeSentExtraInfoParams)) {
            return false;
        }
        RequestWillBeSentExtraInfoParams requestWillBeSentExtraInfoParams = (RequestWillBeSentExtraInfoParams) other;
        return Intrinsics.areEqual(this.requestId, requestWillBeSentExtraInfoParams.requestId) && Intrinsics.areEqual(this.associatedCookies, requestWillBeSentExtraInfoParams.associatedCookies) && Intrinsics.areEqual(this.headers, requestWillBeSentExtraInfoParams.headers) && Intrinsics.areEqual(this.connectTiming, requestWillBeSentExtraInfoParams.connectTiming);
    }

    public int hashCode() {
        return (((((this.requestId.hashCode() * 31) + this.associatedCookies.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.connectTiming.hashCode();
    }

    public String toString() {
        return "RequestWillBeSentExtraInfoParams(requestId=" + this.requestId + ", associatedCookies=" + this.associatedCookies + ", headers=" + this.headers + ", connectTiming=" + this.connectTiming + ")";
    }

    public RequestWillBeSentExtraInfoParams(String requestId, List<? extends Object> associatedCookies, Map<String, String> headers, ConnectTiming connectTiming) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(associatedCookies, "associatedCookies");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(connectTiming, "connectTiming");
        this.requestId = requestId;
        this.associatedCookies = associatedCookies;
        this.headers = headers;
        this.connectTiming = connectTiming;
    }

    public /* synthetic */ RequestWillBeSentExtraInfoParams(String str, List list, Map map, ConnectTiming connectTiming, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, map, connectTiming);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final List<Object> getAssociatedCookies() {
        return this.associatedCookies;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final ConnectTiming getConnectTiming() {
        return this.connectTiming;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestWillBeSentExtraInfoParams(BigDecimal now, String requestId, okhttp3.Request request) {
        this(requestId, null, OkHttpExtensionsKt.toSingleMap(request.headers()), new ConnectTiming(now), 2, null);
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // expo.modules.kotlin.devtools.cdp.JsonSerializable
    public JSONObject toJSONObject() throws JSONException {
        JSONObject $this$toJSONObject_u24lambda_u240 = new JSONObject();
        $this$toJSONObject_u24lambda_u240.put("requestId", this.requestId);
        $this$toJSONObject_u24lambda_u240.put("associatedCookies", new JSONArray((Collection) this.associatedCookies));
        $this$toJSONObject_u24lambda_u240.put("headers", new JSONObject(this.headers));
        $this$toJSONObject_u24lambda_u240.put("connectTiming", this.connectTiming.toJSONObject());
        return $this$toJSONObject_u24lambda_u240;
    }
}
