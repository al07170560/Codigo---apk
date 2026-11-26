package expo.modules.kotlin.classcomponent;

import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.functions.AnyFunction;
import expo.modules.kotlin.functions.AsyncFunctionBuilder;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.FunctionBuilder;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.objects.ObjectDefinitionBuilder;
import expo.modules.kotlin.objects.ObjectDefinitionData;
import expo.modules.kotlin.objects.PropertyComponentBuilderWithThis;
import expo.modules.kotlin.objects.PropertyComponentBuilderWithThis$get$1$1;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedObjectKt;
import expo.modules.kotlin.sharedobjects.SharedRefKt;
import expo.modules.kotlin.traits.Trait;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.JSTypeConverter;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeKt;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.IntrospectionOfKt;
import io.github.expo.pika.IsIntrospectableKt;
import io.github.expo.pika.PIntrospectionData;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ClassComponentBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u0002062\u000e\u00107\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u001cJ\u001c\u00108\u001a\u00020\u00152\u000e\b\u0004\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000:H\u0086\bø\u0001\u0000J9\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u00012#\b\u0004\u00109\u001a\u001d\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0004\u0012\u00028\u00000<H\u0086\bø\u0001\u0000JV\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u000128\b\u0004\u00109\u001a2\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0004\u0012\u00028\u00000@H\u0086\bø\u0001\u0000Js\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u0001\"\u0006\b\u0003\u0010B\u0018\u00012M\b\u0004\u00109\u001aG\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0004\u0012\u00028\u00000CH\u0086\bø\u0001\u0000J\u0090\u0001\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u0001\"\u0006\b\u0003\u0010B\u0018\u0001\"\u0006\b\u0004\u0010E\u0018\u00012b\b\u0004\u00109\u001a\\\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0004\u0012\u00028\u00000FH\u0086\bø\u0001\u0000J\u00ad\u0001\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u0001\"\u0006\b\u0003\u0010B\u0018\u0001\"\u0006\b\u0004\u0010E\u0018\u0001\"\u0006\b\u0005\u0010H\u0018\u00012w\b\u0004\u00109\u001aq\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0004\u0012\u00028\u00000IH\u0086\bø\u0001\u0000JÌ\u0001\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u0001\"\u0006\b\u0003\u0010B\u0018\u0001\"\u0006\b\u0004\u0010E\u0018\u0001\"\u0006\b\u0005\u0010H\u0018\u0001\"\u0006\b\u0006\u0010K\u0018\u00012\u008d\u0001\b\u0004\u00109\u001a\u0086\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0004\u0012\u00028\u00000LH\u0086\bø\u0001\u0000Jé\u0001\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u0001\"\u0006\b\u0003\u0010B\u0018\u0001\"\u0006\b\u0004\u0010E\u0018\u0001\"\u0006\b\u0005\u0010H\u0018\u0001\"\u0006\b\u0006\u0010K\u0018\u0001\"\u0006\b\u0007\u0010N\u0018\u00012¢\u0001\b\u0004\u00109\u001a\u009b\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0004\u0012\u00028\u00000OH\u0086\bø\u0001\u0000J\u0086\u0002\u00108\u001a\u00020\u0015\"\u0006\b\u0001\u0010;\u0018\u0001\"\u0006\b\u0002\u0010?\u0018\u0001\"\u0006\b\u0003\u0010B\u0018\u0001\"\u0006\b\u0004\u0010E\u0018\u0001\"\u0006\b\u0005\u0010H\u0018\u0001\"\u0006\b\u0006\u0010K\u0018\u0001\"\u0006\b\u0007\u0010N\u0018\u0001\"\u0006\b\b\u0010Q\u0018\u00012·\u0001\b\u0004\u00109\u001a°\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0013\u0012\u0011HQ¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(S\u0012\u0004\u0012\u00028\u00000RH\u0086\bø\u0001\u0000JG\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000U\"\u0006\b\u0001\u0010V\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072#\b\u0004\u00109\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(W\u0012\u0004\u0012\u0002HV0<H\u0086\bø\u0001\u0000J\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000U2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u000e\u0010X\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u0007J+\u0010X\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0004\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020:H\u0087\bø\u0001\u0000¢\u0006\u0002\bYJ,\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0004\u00109\u001a\b\u0012\u0004\u0012\u0002HZ0:H\u0086\bø\u0001\u0000JI\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072#\b\u0004\u00109\u001a\u001d\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0004\u0012\u0002HZ0<H\u0086\bø\u0001\u0000Jf\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u000728\b\u0004\u00109\u001a2\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0004\u0012\u0002HZ0@H\u0086\bø\u0001\u0000J\u0083\u0001\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072M\b\u0004\u00109\u001aG\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0004\u0012\u0002HZ0CH\u0086\bø\u0001\u0000J \u0001\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072b\b\u0004\u00109\u001a\\\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0004\u0012\u0002HZ0FH\u0086\bø\u0001\u0000J½\u0001\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072w\b\u0004\u00109\u001aq\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0004\u0012\u0002HZ0IH\u0086\bø\u0001\u0000JÜ\u0001\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u008d\u0001\b\u0004\u00109\u001a\u0086\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0004\u0012\u0002HZ0LH\u0086\bø\u0001\u0000Jù\u0001\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u0001\"\u0006\b\b\u0010N\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072¢\u0001\b\u0004\u00109\u001a\u009b\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0004\u0012\u0002HZ0OH\u0086\bø\u0001\u0000J\u0096\u0002\u0010X\u001a\u00020\u0015\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u0001\"\u0006\b\b\u0010N\u0018\u0001\"\u0006\b\t\u0010Q\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072·\u0001\b\u0004\u00109\u001a°\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0013\u0012\u0011HQ¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(S\u0012\u0004\u0012\u0002HZ0RH\u0086\bø\u0001\u0000J\u000e\u0010[\u001a\u0002022\u0006\u0010\u0006\u001a\u00020\u0007J+\u0010[\u001a\u00020-2\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0004\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020:H\u0087\bø\u0001\u0000¢\u0006\u0002\b\\J,\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0004\u00109\u001a\b\u0012\u0004\u0012\u0002HZ0:H\u0086\bø\u0001\u0000JI\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072#\b\u0004\u00109\u001a\u001d\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0004\u0012\u0002HZ0<H\u0086\bø\u0001\u0000Jf\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u000728\b\u0004\u00109\u001a2\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0004\u0012\u0002HZ0@H\u0086\bø\u0001\u0000Jc\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u000728\b\u0004\u00109\u001a2\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0004\u0012\u0002HZ0@H\u0087\bø\u0001\u0000¢\u0006\u0002\b^J\u0083\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072M\b\u0004\u00109\u001aG\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0004\u0012\u0002HZ0CH\u0086\bø\u0001\u0000J\u0080\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072M\b\u0004\u00109\u001aG\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0004\u0012\u0002HZ0CH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J \u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072b\b\u0004\u00109\u001a\\\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0004\u0012\u0002HZ0FH\u0086\bø\u0001\u0000J\u009d\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072b\b\u0004\u00109\u001a\\\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0004\u0012\u0002HZ0FH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J½\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072w\b\u0004\u00109\u001aq\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0004\u0012\u0002HZ0IH\u0086\bø\u0001\u0000Jº\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072w\b\u0004\u00109\u001aq\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0004\u0012\u0002HZ0IH\u0087\bø\u0001\u0000¢\u0006\u0002\b^JÜ\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u008d\u0001\b\u0004\u00109\u001a\u0086\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0004\u0012\u0002HZ0LH\u0086\bø\u0001\u0000JÙ\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u008d\u0001\b\u0004\u00109\u001a\u0086\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0004\u0012\u0002HZ0LH\u0087\bø\u0001\u0000¢\u0006\u0002\b^Jù\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u0001\"\u0006\b\b\u0010N\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072¢\u0001\b\u0004\u00109\u001a\u009b\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0004\u0012\u0002HZ0OH\u0086\bø\u0001\u0000Jö\u0001\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072¢\u0001\b\u0004\u00109\u001a\u009b\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0004\u0012\u0002HZ0OH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J\u0096\u0002\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u0001\"\u0006\b\b\u0010N\u0018\u0001\"\u0006\b\t\u0010Q\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072·\u0001\b\u0004\u00109\u001a°\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0013\u0012\u0011HQ¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(S\u0012\u0004\u0012\u0002HZ0RH\u0086\bø\u0001\u0000J\u0093\u0002\u0010[\u001a\u00020-\"\u0006\b\u0001\u0010Z\u0018\u0001\"\u0006\b\u0002\u0010;\u0018\u0001\"\u0006\b\u0003\u0010?\u0018\u0001\"\u0006\b\u0004\u0010B\u0018\u0001\"\u0006\b\u0005\u0010E\u0018\u0001\"\u0006\b\u0006\u0010H\u0018\u0001\"\u0006\b\u0007\u0010K\u0018\u0001\"\u0006\b\b\u0010N\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072·\u0001\b\u0004\u00109\u001a°\u0001\u0012\u0013\u0012\u0011H;¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(>\u0012\u0013\u0012\u0011H?¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(A\u0012\u0013\u0012\u0011HB¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(D\u0012\u0013\u0012\u0011HE¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(G\u0012\u0013\u0012\u0011HH¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(J\u0012\u0013\u0012\u0011HK¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(M\u0012\u0013\u0012\u0011HN¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(P\u0012\u0013\u0012\u00110]¢\u0006\f\b=\u0012\b\b\u0006\u0012\u0004\b\b(S\u0012\u0004\u0012\u0002HZ0RH\u0087\bø\u0001\u0000¢\u0006\u0002\b^R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR0\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150 8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020(0 8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b)\u0010\"\u001a\u0004\b*\u0010$\"\u0004\b+\u0010&R0\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020-0 8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b.\u0010\"\u001a\u0004\b/\u0010$\"\u0004\b0\u0010&R\u001a\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002020 X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006_"}, d2 = {"Lexpo/modules/kotlin/classcomponent/ClassComponentBuilder;", "SharedObjectType", "", "Lexpo/modules/kotlin/objects/ObjectDefinitionBuilder;", "appContext", "Lexpo/modules/kotlin/AppContext;", "name", "", "ownerClass", "Lkotlin/reflect/KClass;", "ownerType", "Lexpo/modules/kotlin/types/AnyType;", "converters", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "<init>", "(Lexpo/modules/kotlin/AppContext;Ljava/lang/String;Lkotlin/reflect/KClass;Lexpo/modules/kotlin/types/AnyType;Lexpo/modules/kotlin/types/TypeConverterProvider;)V", "getName", "()Ljava/lang/String;", "getOwnerType", "()Lexpo/modules/kotlin/types/AnyType;", "constructor", "Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "getConstructor", "()Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "setConstructor", "(Lexpo/modules/kotlin/functions/SyncFunctionComponent;)V", "traits", "", "Lexpo/modules/kotlin/traits/Trait;", "getTraits", "()Ljava/util/List;", "staticSyncFunctions", "", "getStaticSyncFunctions$annotations", "()V", "getStaticSyncFunctions", "()Ljava/util/Map;", "setStaticSyncFunctions", "(Ljava/util/Map;)V", "staticSyncFunctionBuilder", "Lexpo/modules/kotlin/functions/FunctionBuilder;", "getStaticSyncFunctionBuilder$annotations", "getStaticSyncFunctionBuilder", "setStaticSyncFunctionBuilder", "staticAsyncFunctions", "Lexpo/modules/kotlin/functions/AsyncFunctionComponent;", "getStaticAsyncFunctions$annotations", "getStaticAsyncFunctions", "setStaticAsyncFunctions", "staticAsyncFunctionBuilders", "Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;", "buildClass", "Lexpo/modules/kotlin/classcomponent/ClassDefinitionData;", "UseTrait", "", "trait", "Constructor", "body", "Lkotlin/Function0;", "P0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "p0", "P1", "Lkotlin/Function2;", "p1", "P2", "Lkotlin/Function3;", "p2", "P3", "Lkotlin/Function4;", "p3", "P4", "Lkotlin/Function5;", "p4", "P5", "Lkotlin/Function6;", "p5", "P6", "Lkotlin/Function7;", "p6", "P7", "Lkotlin/Function8;", "p7", "Property", "Lexpo/modules/kotlin/objects/PropertyComponentBuilderWithThis;", "T", "owner", "StaticFunction", "StaticFunctionWithoutArgs", "R", "StaticAsyncFunction", "StaticAsyncFunctionWithoutArgs", "Lexpo/modules/kotlin/Promise;", "StaticAsyncFunctionWithPromise", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClassComponentBuilder<SharedObjectType> extends ObjectDefinitionBuilder {
    private final AppContext appContext;
    private SyncFunctionComponent constructor;
    private final String name;
    private final KClass<SharedObjectType> ownerClass;
    private final AnyType ownerType;
    private Map<String, AsyncFunctionBuilder> staticAsyncFunctionBuilders;
    private Map<String, AsyncFunctionComponent> staticAsyncFunctions;
    private Map<String, FunctionBuilder> staticSyncFunctionBuilder;
    private Map<String, SyncFunctionComponent> staticSyncFunctions;
    private final List<Trait<? super SharedObjectType>> traits;

    public static /* synthetic */ void getStaticAsyncFunctions$annotations() {
    }

    public static /* synthetic */ void getStaticSyncFunctionBuilder$annotations() {
    }

    public static /* synthetic */ void getStaticSyncFunctions$annotations() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ClassComponentBuilder(AppContext appContext, String str, KClass kClass, AnyType anyType, TypeConverterProvider typeConverterProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        TypeConverterProvider typeConverterProvider2;
        if ((i & 16) == 0) {
            typeConverterProvider2 = typeConverterProvider;
        } else {
            typeConverterProvider2 = null;
        }
        this(appContext, str, kClass, anyType, typeConverterProvider2);
    }

    public final String getName() {
        return this.name;
    }

    public final AnyType getOwnerType() {
        return this.ownerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassComponentBuilder(AppContext appContext, String name, KClass<SharedObjectType> ownerClass, AnyType ownerType, TypeConverterProvider converters) {
        super(converters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ownerClass, "ownerClass");
        Intrinsics.checkNotNullParameter(ownerType, "ownerType");
        this.appContext = appContext;
        this.name = name;
        this.ownerClass = ownerClass;
        this.ownerType = ownerType;
        this.traits = new ArrayList();
        this.staticSyncFunctions = new LinkedHashMap();
        this.staticSyncFunctionBuilder = new LinkedHashMap();
        this.staticAsyncFunctions = new LinkedHashMap();
        this.staticAsyncFunctionBuilders = new LinkedHashMap();
    }

    public final SyncFunctionComponent getConstructor() {
        return this.constructor;
    }

    public final void setConstructor(SyncFunctionComponent syncFunctionComponent) {
        this.constructor = syncFunctionComponent;
    }

    public final List<Trait<? super SharedObjectType>> getTraits() {
        return this.traits;
    }

    public final Map<String, SyncFunctionComponent> getStaticSyncFunctions() {
        return this.staticSyncFunctions;
    }

    public final void setStaticSyncFunctions(Map<String, SyncFunctionComponent> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.staticSyncFunctions = map;
    }

    public final Map<String, FunctionBuilder> getStaticSyncFunctionBuilder() {
        return this.staticSyncFunctionBuilder;
    }

    public final void setStaticSyncFunctionBuilder(Map<String, FunctionBuilder> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.staticSyncFunctionBuilder = map;
    }

    public final Map<String, AsyncFunctionComponent> getStaticAsyncFunctions() {
        return this.staticAsyncFunctions;
    }

    public final void setStaticAsyncFunctions(Map<String, AsyncFunctionComponent> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.staticAsyncFunctions = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ClassDefinitionData buildClass() {
        char c;
        boolean hasOwnerType;
        Object obj;
        boolean hasOwnerType2;
        Object objM752constructorimpl;
        char c2 = 1;
        boolean hasOwnerType3 = !Intrinsics.areEqual(this.ownerClass, Reflection.getOrCreateKotlinClass(Unit.class));
        char c3 = 0;
        boolean isSharedObject = hasOwnerType3 && SharedObjectKt.isSharedObjectClass(this.ownerClass);
        boolean isSharedRef = hasOwnerType3 && SharedRefKt.isSharedRefClass(this.ownerClass);
        if (getEventsDefinition() == null || !isSharedObject) {
            c = 1;
            hasOwnerType = hasOwnerType3;
        } else {
            int i = 2;
            for (Object element$iv : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("__expo_onStartListeningToEvent", C00981.INSTANCE), TuplesKt.to("__expo_onStopListeningToEvent", C00992.INSTANCE)})) {
                Pair pair = (Pair) element$iv;
                String name = (String) pair.component1();
                final KFunction listener = (KFunction) pair.component2();
                char c4 = c2;
                AnyType[] anyTypeArr = new AnyType[i];
                anyTypeArr[c3] = this.ownerType;
                AnyTypeCache $this$cachedAnyType$iv$iv = AnyTypeCache.INSTANCE;
                boolean z = c3;
                Pair key$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), Boolean.valueOf(z));
                AnyType cachedAnyType$iv = $this$cachedAnyType$iv$iv.getTypesMap().get(key$iv$iv);
                if (cachedAnyType$iv != null) {
                    hasOwnerType2 = hasOwnerType3;
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        RawTypeDescriptor typeDescriptor$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                        Function0 kTypeProvider$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$buildClass$lambda$2$$inlined$toAnyType$default$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(String.class);
                            }
                        };
                        hasOwnerType2 = hasOwnerType3;
                        try {
                            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv, kTypeProvider$iv$iv$iv));
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        hasOwnerType2 = hasOwnerType3;
                    }
                    if (Result.m758isFailureimpl(objM752constructorimpl)) {
                        objM752constructorimpl = null;
                    }
                    TypeDescriptor typeDescriptor$iv$iv = (TypeDescriptor) objM752constructorimpl;
                    if (typeDescriptor$iv$iv == null) {
                        typeDescriptor$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                    }
                    cachedAnyType$iv = new AnyType(typeDescriptor$iv$iv, null);
                }
                anyTypeArr[c4] = cachedAnyType$iv;
                ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
                ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(Unit.class);
                if (cachedType$iv$iv == null) {
                    JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Unit.class);
                    if (directConverter == null) {
                        directConverter = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                    }
                    ReturnType it$iv$iv = new ReturnType(directConverter);
                    $this$get$iv$iv.getTypes().put(Unit.class, it$iv$iv);
                    cachedType$iv$iv = it$iv$iv;
                }
                SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ClassComponentBuilder.buildClass$lambda$2$lambda$0(listener, (Object[]) obj2);
                    }
                });
                syncFunctionComponent.enumerable(z);
                getSyncFunctions().put(name, syncFunctionComponent);
                c2 = c4;
                hasOwnerType3 = hasOwnerType2;
                c3 = 0;
                i = 2;
            }
            c = c2;
            hasOwnerType = hasOwnerType3;
        }
        ObjectDefinitionData objectDefinitionDataBuildObject = buildObject();
        Iterable $this$map$iv = this.traits;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Trait t = (Trait) item$iv$iv;
            destination$iv$iv.add(t.export(this.appContext));
        }
        Iterable $this$reduceOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$reduceOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            Object accumulator$iv = iterator$iv.next();
            while (iterator$iv.hasNext()) {
                ObjectDefinitionData t2 = (ObjectDefinitionData) iterator$iv.next();
                ObjectDefinitionData t1 = (ObjectDefinitionData) accumulator$iv;
                accumulator$iv = t1.plus(t2);
            }
            obj = accumulator$iv;
        } else {
            obj = null;
        }
        ObjectDefinitionData objectData = objectDefinitionDataBuildObject.plus((ObjectDefinitionData) obj);
        Iterator $this$forEach$iv = objectData.getFunctions();
        while ($this$forEach$iv.hasNext()) {
            Object element$iv2 = $this$forEach$iv.next();
            AnyFunction anyFunction = (AnyFunction) element$iv2;
            anyFunction.setOwnerType(this.ownerType.getTypeDescriptor());
            anyFunction.setCanTakeOwner(c);
            c = 1;
        }
        if (hasOwnerType && this.constructor == null && !isSharedRef) {
            throw new IllegalArgumentException("constructor cannot be null");
        }
        SyncFunctionComponent syncFunctionComponent2 = this.constructor;
        if (syncFunctionComponent2 == null) {
            AnyType[] anyTypeArr2 = new AnyType[0];
            ReturnTypeProvider $this$get$iv$iv2 = ReturnTypeProvider.INSTANCE;
            ReturnType cachedType$iv$iv2 = $this$get$iv$iv2.getTypes().get(Unit.class);
            if (cachedType$iv$iv2 == null) {
                JSTypeConverter<?> directConverter2 = ReturnTypeKt.getDirectConverter(Unit.class);
                if (directConverter2 == null) {
                    directConverter2 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                }
                ReturnType it$iv$iv2 = new ReturnType(directConverter2);
                $this$get$iv$iv2.getTypes().put(Unit.class, it$iv$iv2);
                cachedType$iv$iv2 = it$iv$iv2;
            }
            syncFunctionComponent2 = new SyncFunctionComponent("constructor", anyTypeArr2, cachedType$iv$iv2, new Function1() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ClassComponentBuilder.buildClass$lambda$6((Object[]) obj2);
                }
            });
        }
        SyncFunctionComponent constructor = syncFunctionComponent2;
        constructor.setCanTakeOwner(true);
        constructor.setOwnerType(this.ownerType.getTypeDescriptor());
        String str = this.name;
        Map<String, SyncFunctionComponent> map = this.staticSyncFunctions;
        Map<String, FunctionBuilder> map2 = this.staticSyncFunctionBuilder;
        int $i$f$mapValues = 0;
        Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
        Iterable $this$associateByTo$iv$iv$iv = map2.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv3 = (Map.Entry) element$iv$iv$iv;
            Map<String, FunctionBuilder> map3 = map2;
            Object key = it$iv$iv3.getKey();
            FunctionBuilder value = (FunctionBuilder) ((Map.Entry) element$iv$iv$iv).getValue();
            destination$iv$iv2.put(key, value.build$expo_modules_core_debug());
            map2 = map3;
            $i$f$mapValues = $i$f$mapValues;
        }
        Map mapPlus = MapsKt.plus(map, destination$iv$iv2);
        Map<String, AsyncFunctionComponent> map4 = this.staticAsyncFunctions;
        Map<String, AsyncFunctionBuilder> map5 = this.staticAsyncFunctionBuilders;
        Map destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity(map5.size()));
        Iterable $this$associateByTo$iv$iv$iv2 = map5.entrySet();
        for (Object element$iv$iv$iv2 : $this$associateByTo$iv$iv$iv2) {
            Map.Entry it$iv$iv4 = (Map.Entry) element$iv$iv$iv2;
            Object key2 = it$iv$iv4.getKey();
            AsyncFunctionBuilder value2 = (AsyncFunctionBuilder) ((Map.Entry) element$iv$iv$iv2).getValue();
            destination$iv$iv3.put(key2, value2.build$expo_modules_core_debug());
            map5 = map5;
        }
        return new ClassDefinitionData(str, constructor, mapPlus, MapsKt.plus(map4, destination$iv$iv3), objectData, isSharedRef);
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.classcomponent.ClassComponentBuilder$buildClass$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ClassComponentBuilder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00981 extends FunctionReferenceImpl implements Function2<SharedObject, String, Unit> {
        public static final C00981 INSTANCE = new C00981();

        C00981() {
            super(2, SharedObject.class, "onStartListeningToEvent", "onStartListeningToEvent(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(SharedObject sharedObject, String str) {
            invoke2(sharedObject, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SharedObject p0, String p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            p0.onStartListeningToEvent(p1);
        }
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.classcomponent.ClassComponentBuilder$buildClass$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ClassComponentBuilder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00992 extends FunctionReferenceImpl implements Function2<SharedObject, String, Unit> {
        public static final C00992 INSTANCE = new C00992();

        C00992() {
            super(2, SharedObject.class, "onStopListeningToEvent", "onStopListeningToEvent(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(SharedObject sharedObject, String str) {
            invoke2(sharedObject, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SharedObject p0, String p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            p0.onStopListeningToEvent(p1);
        }
    }

    static final Unit buildClass$lambda$2$lambda$0(KFunction $listener, Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
        Object self = objArr[0];
        Object eventName = objArr[1];
        ((Function2) $listener).invoke(self, eventName);
        return Unit.INSTANCE;
    }

    static final Unit buildClass$lambda$6(Object[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void UseTrait(Trait<? super SharedObjectType> trait) {
        Intrinsics.checkNotNullParameter(trait, "trait");
        this.traits.add(trait);
    }

    public final SyncFunctionComponent Constructor(final Function0<? extends SharedObjectType> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] anyTypeArr = new AnyType[0];
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(Object.class);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Object.class);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(Object.class, null);
            }
            ReturnType it$iv$iv = new ReturnType(directConverter);
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = it$iv$iv;
        }
        SyncFunctionComponent it = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        setConstructor(it);
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <P0> SyncFunctionComponent Constructor(final Function1<? super P0, ? extends SharedObjectType> body) {
        KType kType;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        AnyType[] anyTypeArr = new AnyType[1];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            kType = null;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, kType);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.3
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1> SyncFunctionComponent Constructor(final Function2<? super P0, ? super P1, ? extends SharedObjectType> body) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        AnyType[] anyTypeArr = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.5
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1, P2> SyncFunctionComponent Constructor(final Function3<? super P0, ? super P1, ? super P2, ? extends SharedObjectType> body) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        AnyType[] anyTypeArr = new AnyType[3];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.7
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1, P2, P3> SyncFunctionComponent Constructor(final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends SharedObjectType> body) {
        TypeConverterProvider converterProvider$iv;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv2 = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        AnyType[] anyTypeArr = new AnyType[4];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            converterProvider$iv = converterProvider$iv2;
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                converterProvider$iv = converterProvider$iv2;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                converterProvider$iv = converterProvider$iv2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv2);
        }
        anyTypeArr[0] = anyType;
        TypeConverterProvider converterProvider$iv$iv = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        TypeConverterProvider converterProvider$iv$iv2 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th5) {
                    th = th5;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv2);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        TypeConverterProvider converterProvider$iv$iv3 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
            } catch (Throwable th7) {
                Result.Companion companion8 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th7));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv$iv3);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.9
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1, P2, P3, P4> SyncFunctionComponent Constructor(final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends SharedObjectType> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        AnyType[] anyTypeArr = new AnyType[5];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$12
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$13
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.11
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1, P2, P3, P4, P5> SyncFunctionComponent Constructor(final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends SharedObjectType> body) {
        Object obj;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        AnyType[] anyTypeArr = new AnyType[6];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$16
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    obj = "io.github.expo.pika.typeDescriptorOf";
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = "io.github.expo.pika.typeDescriptorOf";
                }
            } catch (Throwable th3) {
                th = th3;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$17
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th4) {
                        th = th4;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th7) {
                    th = th7;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
            } catch (Throwable th11) {
                Result.Companion companion10 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th11));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th12) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th12));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.13
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1, P2, P3, P4, P5, P6> SyncFunctionComponent Constructor(final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends SharedObjectType> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        AnyType[] anyTypeArr = new AnyType[7];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$23
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$24
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$25
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$26
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$27
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$28
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.15
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <P0, P1, P2, P3, P4, P5, P6, P7> SyncFunctionComponent Constructor(final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends SharedObjectType> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Object objM752constructorimpl8;
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        Intrinsics.reifiedOperationMarker(4, "P7");
        AnyType[] anyTypeArr = new AnyType[8];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$29
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$30
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl8 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl8 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl8)) {
                objM752constructorimpl8 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl8;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$31
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$32
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$33
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$34
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$35
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P7");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P7");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        AnyType cachedAnyType$iv$iv8 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv8 == null) {
            try {
                Result.Companion companion15 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P7");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$Constructor$$inlined$toArgsArray$default$36
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P7");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            } catch (Throwable th15) {
                Result.Companion companion16 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th15));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv8 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv8 == null) {
                Intrinsics.reifiedOperationMarker(6, "P7");
                typeDescriptor$iv$iv$iv8 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv8 = new AnyType(typeDescriptor$iv$iv$iv8, converterProvider$iv);
        }
        anyTypeArr[7] = cachedAnyType$iv$iv8;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, null);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("constructor", anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.Constructor.17
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6], (P7) objArr[7]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        setConstructor(it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <T> PropertyComponentBuilderWithThis<SharedObjectType> Property(String name, Function1<? super SharedObjectType, ? extends T> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        PropertyComponentBuilderWithThis<SharedObjectType> propertyComponentBuilderWithThis = new PropertyComponentBuilderWithThis<>(getOwnerType().getTypeDescriptor(), name);
        PropertyComponentBuilderWithThis<SharedObjectType> propertyComponentBuilderWithThis2 = propertyComponentBuilderWithThis;
        PropertyComponentBuilderWithThis<SharedObjectType> propertyComponentBuilderWithThis3 = propertyComponentBuilderWithThis2;
        AnyType[] anyTypeArr = {new AnyType(propertyComponentBuilderWithThis3.getThisType(), null, 2, null)};
        ReturnTypeProvider $this$get$iv$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        ReturnType cachedType$iv$iv$iv = $this$get$iv$iv$iv.getTypes().get(klass$iv$iv$iv);
        if (cachedType$iv$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "T");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "T");
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                } else {
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv$iv, pIntrospectionDataThrowNonReifiedIntrospectionOfError);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "T");
            types.put(Object.class, it$iv$iv$iv);
            cachedType$iv$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("get", anyTypeArr, cachedType$iv$iv$iv, new PropertyComponentBuilderWithThis$get$1$1(body));
        SyncFunctionComponent it$iv = syncFunctionComponent;
        it$iv.setOwnerType(propertyComponentBuilderWithThis3.getThisType());
        it$iv.setCanTakeOwner(true);
        propertyComponentBuilderWithThis3.setGetter(syncFunctionComponent);
        getProperties().put(name, propertyComponentBuilderWithThis2);
        return propertyComponentBuilderWithThis;
    }

    @Override // expo.modules.kotlin.objects.ObjectDefinitionBuilder
    public PropertyComponentBuilderWithThis<SharedObjectType> Property(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PropertyComponentBuilderWithThis<SharedObjectType> propertyComponentBuilderWithThis = new PropertyComponentBuilderWithThis<>(this.ownerType.getTypeDescriptor(), name);
        getProperties().put(name, propertyComponentBuilderWithThis);
        return propertyComponentBuilderWithThis;
    }

    public final FunctionBuilder StaticFunction(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FunctionBuilder it = new FunctionBuilder(name);
        this.staticSyncFunctionBuilder.put(name, it);
        return it;
    }

    public final SyncFunctionComponent StaticFunctionWithoutArgs(String name, final Function0<? extends Object> body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] anyTypeArr = new AnyType[0];
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(Object.class);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Object.class);
            if (directConverter == null) {
                directConverter = ReturnTypeKt.getIndirectConverter(Object.class, null);
            }
            ReturnType it$iv$iv = new ReturnType(directConverter);
            $this$get$iv$iv.getTypes().put(Object.class, it$iv$iv);
            cachedType$iv$iv = it$iv$iv;
        }
        SyncFunctionComponent it = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        getStaticSyncFunctions().put(name, it);
        return it;
    }

    public final /* synthetic */ <R> SyncFunctionComponent StaticFunction(String name, final Function0<? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] anyTypeArr = new AnyType[0];
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                } else {
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionDataThrowNonReifiedIntrospectionOfError);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return body.invoke();
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> SyncFunctionComponent StaticFunction(String name, final Function1<? super P0, ? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        AnyType[] anyTypeArr = new AnyType[1];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                } else {
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionDataThrowNonReifiedIntrospectionOfError);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.6
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1> SyncFunctionComponent StaticFunction(String name, final Function2<? super P0, ? super P1, ? extends R> body) {
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        AnyType[] anyTypeArr = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.8
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> SyncFunctionComponent StaticFunction(String name, final Function3<? super P0, ? super P1, ? super P2, ? extends R> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        AnyType[] anyTypeArr = new AnyType[3];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                } else {
                    pIntrospectionDataThrowNonReifiedIntrospectionOfError = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionDataThrowNonReifiedIntrospectionOfError);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.10
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> SyncFunctionComponent StaticFunction(String name, final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends R> body) {
        TypeConverterProvider converterProvider$iv;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv2 = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        AnyType[] anyTypeArr = new AnyType[4];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            converterProvider$iv = converterProvider$iv2;
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                converterProvider$iv = converterProvider$iv2;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                converterProvider$iv = converterProvider$iv2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv2);
        }
        anyTypeArr[0] = anyType;
        TypeConverterProvider converterProvider$iv$iv = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        TypeConverterProvider converterProvider$iv$iv2 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv2);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        TypeConverterProvider converterProvider$iv$iv3 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th9) {
                th = th9;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv$iv3);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.12
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> SyncFunctionComponent StaticFunction(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        AnyType[] anyTypeArr = new AnyType[5];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$12
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$13
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.14
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0323  */
    /* JADX WARN: Code duplicated, block: B:109:0x032b  */
    /* JADX WARN: Code duplicated, block: B:114:0x036b  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:130:0x03de  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:135:0x0407  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:31:0x0135  */
    /* JADX WARN: Code duplicated, block: B:47:0x0182  */
    /* JADX WARN: Code duplicated, block: B:51:0x018a  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0211  */
    /* JADX WARN: Code duplicated, block: B:72:0x0219  */
    /* JADX WARN: Code duplicated, block: B:77:0x0259  */
    /* JADX WARN: Code duplicated, block: B:89:0x029e  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e8  */
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> SyncFunctionComponent StaticFunction(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        TypeDescriptor typeDescriptor$iv$iv$iv;
        AnyType cachedAnyType$iv$iv;
        AnyType cachedAnyType$iv$iv2;
        AnyType cachedAnyType$iv$iv3;
        AnyType cachedAnyType$iv$iv4;
        AnyType cachedAnyType$iv$iv5;
        ReturnTypeProvider $this$get$iv$iv;
        Class klass$iv$iv;
        ReturnType cachedType$iv$iv;
        JSTypeConverter<?> directConverter;
        boolean zThrowNonReifiedIsIntrospectableError;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        TypeDescriptor typeDescriptor$iv$iv$iv2;
        Object objM752constructorimpl3;
        TypeDescriptor typeDescriptor$iv$iv$iv3;
        Object objM752constructorimpl4;
        TypeDescriptor typeDescriptor$iv$iv$iv4;
        Object objM752constructorimpl5;
        TypeDescriptor typeDescriptor$iv$iv$iv5;
        Object objM752constructorimpl6;
        TypeDescriptor typeDescriptor$iv$iv$iv6;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        AnyType[] anyTypeArr = new AnyType[6];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv6 != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$16
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    if (Result.m758isFailureimpl(objM752constructorimpl)) {
                        objM752constructorimpl = null;
                    }
                    typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                    if (typeDescriptor$iv$iv$iv == null) {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
                    }
                    cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
                    anyTypeArr[0] = cachedAnyType$iv$iv6;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P1");
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P1");
                    Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
                    cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
                    if (cachedAnyType$iv$iv == null) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            try {
                                Intrinsics.reifiedOperationMarker(6, "P1");
                                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                                MagicApiIntrinsics.voidMagicApiCall(obj);
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                                Intrinsics.needClassReification();
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$17
                                    @Override // kotlin.jvm.functions.Function0
                                    public final KType invoke() {
                                        Intrinsics.reifiedOperationMarker(6, "P1");
                                        return null;
                                    }
                                };
                                try {
                                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                                } catch (Throwable th3) {
                                    th = th3;
                                    Result.Companion companion5 = Result.INSTANCE;
                                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                            objM752constructorimpl6 = null;
                        }
                        typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl6;
                        if (typeDescriptor$iv$iv$iv6 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
                    }
                    anyTypeArr[1] = cachedAnyType$iv$iv;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P2");
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P2");
                    Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
                    cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
                    if (cachedAnyType$iv$iv2 == null) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$18
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P2");
                                    return null;
                                }
                            };
                            try {
                                objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                            } catch (Throwable th6) {
                                th = th6;
                                Result.Companion companion7 = Result.INSTANCE;
                                objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                            objM752constructorimpl5 = null;
                        }
                        typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
                        if (typeDescriptor$iv$iv$iv5 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
                    }
                    anyTypeArr[2] = cachedAnyType$iv$iv2;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P3");
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P3");
                    Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
                    cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
                    if (cachedAnyType$iv$iv3 == null) {
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P3");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$19
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P3");
                                    return null;
                                }
                            };
                            try {
                                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                            } catch (Throwable th8) {
                                th = th8;
                                Result.Companion companion9 = Result.INSTANCE;
                                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                            objM752constructorimpl4 = null;
                        }
                        typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
                        if (typeDescriptor$iv$iv$iv4 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P3");
                            typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
                    }
                    anyTypeArr[3] = cachedAnyType$iv$iv3;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P4");
                    KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P4");
                    Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
                    cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
                    if (cachedAnyType$iv$iv4 == null) {
                        try {
                            Result.Companion companion10 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P4");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$20
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P4");
                                    return null;
                                }
                            };
                            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                        } catch (Throwable th10) {
                            Result.Companion companion11 = Result.INSTANCE;
                            objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th10));
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                            objM752constructorimpl3 = null;
                        }
                        typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
                        if (typeDescriptor$iv$iv$iv3 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P4");
                            typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
                    }
                    anyTypeArr[4] = cachedAnyType$iv$iv4;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P5");
                    KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P5");
                    Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
                    cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
                    if (cachedAnyType$iv$iv5 == null) {
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P5");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$21
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P5");
                                    return null;
                                }
                            };
                            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
                        } catch (Throwable th11) {
                            Result.Companion companion13 = Result.INSTANCE;
                            objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th11));
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                            objM752constructorimpl2 = null;
                        }
                        typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
                        if (typeDescriptor$iv$iv$iv2 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P5");
                            typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
                    }
                    anyTypeArr[5] = cachedAnyType$iv$iv5;
                    $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "R");
                    cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
                    if (cachedType$iv$iv == null) {
                        directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
                        if (directConverter == null) {
                            Intrinsics.reifiedOperationMarker(6, "R");
                            zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                            MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                            if (zThrowNonReifiedIsIntrospectableError) {
                                Intrinsics.reifiedOperationMarker(6, "R");
                                PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                                pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                            } else {
                                pIntrospectionData = null;
                            }
                            directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
                        }
                        ReturnType returnType = new ReturnType(directConverter);
                        ReturnType it$iv$iv = returnType;
                        Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
                        Intrinsics.reifiedOperationMarker(4, "R");
                        types.put(Object.class, it$iv$iv);
                        cachedType$iv$iv = returnType;
                    }
                    SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.16
                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
                        }
                    });
                    SyncFunctionComponent it = syncFunctionComponent;
                    getStaticSyncFunctions().put(name, it);
                    return syncFunctionComponent;
                }
            } catch (Throwable th12) {
                th = th12;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv == null) {
            Result.Companion companion14 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P1");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$17
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    return null;
                }
            };
            objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv2 == null) {
            Result.Companion companion15 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P2");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$18
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    return null;
                }
            };
            objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv9 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv9 = new Pair(orCreateKotlinClass9, false);
        cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv9.getTypesMap().get(key$iv$iv$iv9);
        if (cachedAnyType$iv$iv3 == null) {
            Result.Companion companion16 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P3");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError9 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv9 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError9);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$19
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P3");
                    return null;
                }
            };
            objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv9, kTypeProvider$iv$iv$iv$iv9));
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv10 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv10 = new Pair(orCreateKotlinClass10, false);
        cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv10.getTypesMap().get(key$iv$iv$iv10);
        if (cachedAnyType$iv$iv4 == null) {
            Result.Companion companion17 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P4");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError10 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv10 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError10);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$20
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P4");
                    return null;
                }
            };
            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv10, kTypeProvider$iv$iv$iv$iv10));
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv11 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv11 = new Pair(orCreateKotlinClass11, false);
        cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv11.getTypesMap().get(key$iv$iv$iv11);
        if (cachedAnyType$iv$iv5 == null) {
            Result.Companion companion18 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P5");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError11 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv11 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError11);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$21
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P5");
                    return null;
                }
            };
            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv11, kTypeProvider$iv$iv$iv$iv11));
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv5;
        $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError2 = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError2;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType2 = new ReturnType(directConverter);
            ReturnType it$iv$iv2 = returnType2;
            Map<Class<?>, ReturnType> types2 = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types2.put(Object.class, it$iv$iv2);
            cachedType$iv$iv = returnType2;
        }
        SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.16
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
            }
        });
        SyncFunctionComponent it2 = syncFunctionComponent2;
        getStaticSyncFunctions().put(name, it2);
        return syncFunctionComponent2;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> SyncFunctionComponent StaticFunction(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        AnyType[] anyTypeArr = new AnyType[7];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$23
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$24
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$25
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$26
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$27
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$28
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.18
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> SyncFunctionComponent StaticFunction(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        PIntrospectionData<Object> pIntrospectionData;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Object objM752constructorimpl8;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        Intrinsics.reifiedOperationMarker(4, "P7");
        AnyType[] anyTypeArr = new AnyType[8];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$29
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$30
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl8 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl8 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl8)) {
                objM752constructorimpl8 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl8;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$31
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$32
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$33
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$34
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$35
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P7");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P7");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        AnyType cachedAnyType$iv$iv8 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv8 == null) {
            try {
                Result.Companion companion15 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P7");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticFunction$$inlined$toArgsArray$default$36
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P7");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            } catch (Throwable th15) {
                Result.Companion companion16 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th15));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv8 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv8 == null) {
                Intrinsics.reifiedOperationMarker(6, "P7");
                typeDescriptor$iv$iv$iv8 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv8 = new AnyType(typeDescriptor$iv$iv$iv8, converterProvider$iv);
        }
        anyTypeArr[7] = cachedAnyType$iv$iv8;
        ReturnTypeProvider $this$get$iv$iv = ReturnTypeProvider.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "R");
        ReturnType cachedType$iv$iv = $this$get$iv$iv.getTypes().get(klass$iv$iv);
        if (cachedType$iv$iv == null) {
            JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(klass$iv$iv);
            if (directConverter == null) {
                Intrinsics.reifiedOperationMarker(6, "R");
                boolean zThrowNonReifiedIsIntrospectableError = IsIntrospectableKt.throwNonReifiedIsIntrospectableError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.isIntrospectable");
                if (zThrowNonReifiedIsIntrospectableError) {
                    Intrinsics.reifiedOperationMarker(6, "R");
                    PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError = IntrospectionOfKt.throwNonReifiedIntrospectionOfError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.introspectionOf");
                    pIntrospectionData = pIntrospectionDataThrowNonReifiedIntrospectionOfError;
                } else {
                    pIntrospectionData = null;
                }
                directConverter = ReturnTypeKt.getIndirectConverter(klass$iv$iv, pIntrospectionData);
            }
            ReturnType returnType = new ReturnType(directConverter);
            ReturnType it$iv$iv = returnType;
            Map<Class<?>, ReturnType> types = $this$get$iv$iv.getTypes();
            Intrinsics.reifiedOperationMarker(4, "R");
            types.put(Object.class, it$iv$iv);
            cachedType$iv$iv = returnType;
        }
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticFunction.20
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6], (P7) objArr[7]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getStaticSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final AsyncFunctionBuilder StaticAsyncFunction(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncFunctionBuilder it = new AsyncFunctionBuilder(name, getConverters());
        this.staticAsyncFunctionBuilders.put(name, it);
        return it;
    }

    public final AsyncFunctionComponent StaticAsyncFunctionWithoutArgs(String name, final Function0<? extends Object> body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] desiredArgsTypes$iv = new AnyType[0];
        AsyncFunctionComponent it = new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        getStaticAsyncFunctions().put(name, it);
        return it;
    }

    public final /* synthetic */ <R> AsyncFunctionComponent StaticAsyncFunction(String name, final Function0<? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] desiredArgsTypes$iv = new AnyType[0];
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.4
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return body.invoke();
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> AsyncFunctionComponent StaticAsyncFunction(String name, final Function1<? super P0, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        if (Intrinsics.areEqual(Object.class, Promise.class)) {
            Intrinsics.needClassReification();
            asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.6
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, Promise promise) {
                    Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Function1<P0, R> function1 = body;
                    Intrinsics.reifiedOperationMarker(1, "P0");
                    function1.invoke((P0) promise);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            });
        } else {
            TypeConverterProvider converterProvider$iv = getConverters();
            Intrinsics.reifiedOperationMarker(4, "P0");
            AnyType[] desiredArgsTypes$iv = new AnyType[1];
            AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "P0");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(3, "P0");
            Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
            AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
            if (cachedAnyType$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m758isFailureimpl(objM752constructorimpl)) {
                    objM752constructorimpl = null;
                }
                TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv == null) {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
                }
                cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
            }
            desiredArgsTypes$iv[0] = cachedAnyType$iv$iv;
            Intrinsics.needClassReification();
            Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.7
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // kotlin.jvm.functions.Function1
                public final R invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return body.invoke((P0) objArr[0]);
                }
            };
            Intrinsics.reifiedOperationMarker(3, "R");
            Intrinsics.reifiedOperationMarker(4, "R");
            if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
            } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
            } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
            } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
            }
            asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent;
        }
        AsyncFunctionComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1> AsyncFunctionComponent StaticAsyncFunction(String name, final Function2<? super P0, ? super P1, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        AnyType[] desiredArgsTypes$iv = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        desiredArgsTypes$iv[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.9
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function2<? super P0, ? super Promise, ? extends R> body) {
        KType kType;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        AnyType[] anyTypeArr = new AnyType[1];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                kType = null;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                kType = null;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = kType;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(kType);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.11
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], promise);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }
        });
        AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> AsyncFunctionComponent StaticAsyncFunction(String name, final Function3<? super P0, ? super P1, ? super P2, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        AnyType[] desiredArgsTypes$iv = new AnyType[3];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        desiredArgsTypes$iv[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        desiredArgsTypes$iv[2] = cachedAnyType$iv$iv3;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.13
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function3<? super P0, ? super P1, ? super Promise, ? extends R> body) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        AnyType[] anyTypeArr = new AnyType[2];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.15
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], (P1) objArr[1], promise);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }
        });
        AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> AsyncFunctionComponent StaticAsyncFunction(String name, final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends R> body) {
        TypeConverterProvider converterProvider$iv;
        Object objM752constructorimpl;
        AnyType anyType;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv2 = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        AnyType[] desiredArgsTypes$iv = new AnyType[4];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            converterProvider$iv = converterProvider$iv2;
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                converterProvider$iv = converterProvider$iv2;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                converterProvider$iv = converterProvider$iv2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv2);
        }
        desiredArgsTypes$iv[0] = anyType;
        TypeConverterProvider converterProvider$iv$iv = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$11
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        TypeConverterProvider converterProvider$iv$iv2 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv2);
        }
        desiredArgsTypes$iv[2] = cachedAnyType$iv$iv3;
        TypeConverterProvider converterProvider$iv$iv3 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th9) {
                th = th9;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv$iv3);
        }
        desiredArgsTypes$iv[3] = cachedAnyType$iv$iv4;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.17
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function4<? super P0, ? super P1, ? super P2, ? super Promise, ? extends R> body) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        AnyType[] anyTypeArr = new AnyType[3];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P1");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P1");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$16
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.19
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], promise);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }
        });
        AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> AsyncFunctionComponent StaticAsyncFunction(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        AnyType[] desiredArgsTypes$iv = new AnyType[5];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$17
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        desiredArgsTypes$iv[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$18
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        desiredArgsTypes$iv[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th9) {
                th = th9;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        desiredArgsTypes$iv[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
            } catch (Throwable th10) {
                Result.Companion companion10 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th10));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        desiredArgsTypes$iv[4] = cachedAnyType$iv$iv5;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.21
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super Promise, ? extends R> body) {
        TypeConverterProvider converterProvider$iv;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv2 = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        AnyType[] anyTypeArr = new AnyType[4];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            converterProvider$iv = converterProvider$iv2;
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                converterProvider$iv = converterProvider$iv2;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                converterProvider$iv = converterProvider$iv2;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv2);
        }
        anyTypeArr[0] = anyType;
        TypeConverterProvider converterProvider$iv$iv = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$23
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        TypeConverterProvider converterProvider$iv$iv2 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$24
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv$iv2);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        TypeConverterProvider converterProvider$iv$iv3 = converterProvider$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$25
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th9) {
                th = th9;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv$iv3);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.23
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], promise);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }
        });
        AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> AsyncFunctionComponent StaticAsyncFunction(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        AnyType[] desiredArgsTypes$iv = new AnyType[6];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$26
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    obj = "io.github.expo.pika.typeDescriptorOf";
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = "io.github.expo.pika.typeDescriptorOf";
                }
            } catch (Throwable th3) {
                th = th3;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        desiredArgsTypes$iv[0] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$27
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th4) {
                        th = th4;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P2");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$28
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P2");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                } catch (Throwable th7) {
                    th = th7;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        desiredArgsTypes$iv[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$29
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        desiredArgsTypes$iv[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$30
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
            } catch (Throwable th11) {
                Result.Companion companion10 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th11));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        desiredArgsTypes$iv[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$31
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th12) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th12));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        desiredArgsTypes$iv[5] = cachedAnyType$iv$iv6;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.25
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super Promise, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        AnyType[] anyTypeArr = new AnyType[5];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$32
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$33
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$34
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$35
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$36
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.27
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], promise);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }
        });
        AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> AsyncFunctionComponent StaticAsyncFunction(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        AnyType[] desiredArgsTypes$iv = new AnyType[7];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$37
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        desiredArgsTypes$iv[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$38
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$39
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        desiredArgsTypes$iv[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$40
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        desiredArgsTypes$iv[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$41
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        desiredArgsTypes$iv[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$42
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        desiredArgsTypes$iv[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$43
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        desiredArgsTypes$iv[6] = cachedAnyType$iv$iv7;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.29
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0323  */
    /* JADX WARN: Code duplicated, block: B:109:0x032b  */
    /* JADX WARN: Code duplicated, block: B:114:0x036b  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:31:0x0135  */
    /* JADX WARN: Code duplicated, block: B:47:0x0182  */
    /* JADX WARN: Code duplicated, block: B:51:0x018a  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0211  */
    /* JADX WARN: Code duplicated, block: B:72:0x0219  */
    /* JADX WARN: Code duplicated, block: B:77:0x0259  */
    /* JADX WARN: Code duplicated, block: B:89:0x029e  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e8  */
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super Promise, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        TypeDescriptor typeDescriptor$iv$iv$iv;
        AnyType cachedAnyType$iv$iv;
        AnyType cachedAnyType$iv$iv2;
        AnyType cachedAnyType$iv$iv3;
        AnyType cachedAnyType$iv$iv4;
        AnyType cachedAnyType$iv$iv5;
        Object objM752constructorimpl2;
        TypeDescriptor typeDescriptor$iv$iv$iv2;
        Object objM752constructorimpl3;
        TypeDescriptor typeDescriptor$iv$iv$iv3;
        Object objM752constructorimpl4;
        TypeDescriptor typeDescriptor$iv$iv$iv4;
        Object objM752constructorimpl5;
        TypeDescriptor typeDescriptor$iv$iv$iv5;
        Object objM752constructorimpl6;
        TypeDescriptor typeDescriptor$iv$iv$iv6;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        AnyType[] anyTypeArr = new AnyType[6];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv6 != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    Intrinsics.reifiedOperationMarker(6, "P0");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$44
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P0");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                    if (Result.m758isFailureimpl(objM752constructorimpl)) {
                        objM752constructorimpl = null;
                    }
                    typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                    if (typeDescriptor$iv$iv$iv == null) {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
                    }
                    cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
                    anyTypeArr[0] = cachedAnyType$iv$iv6;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P1");
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P1");
                    Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
                    cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
                    if (cachedAnyType$iv$iv == null) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            try {
                                Intrinsics.reifiedOperationMarker(6, "P1");
                                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                                MagicApiIntrinsics.voidMagicApiCall(obj);
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                                Intrinsics.needClassReification();
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$45
                                    @Override // kotlin.jvm.functions.Function0
                                    public final KType invoke() {
                                        Intrinsics.reifiedOperationMarker(6, "P1");
                                        return null;
                                    }
                                };
                                try {
                                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                                } catch (Throwable th3) {
                                    th = th3;
                                    Result.Companion companion5 = Result.INSTANCE;
                                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                            objM752constructorimpl6 = null;
                        }
                        typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl6;
                        if (typeDescriptor$iv$iv$iv6 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
                    }
                    anyTypeArr[1] = cachedAnyType$iv$iv;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P2");
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P2");
                    Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
                    cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
                    if (cachedAnyType$iv$iv2 == null) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$46
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P2");
                                    return null;
                                }
                            };
                            try {
                                objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                            } catch (Throwable th6) {
                                th = th6;
                                Result.Companion companion7 = Result.INSTANCE;
                                objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                            objM752constructorimpl5 = null;
                        }
                        typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
                        if (typeDescriptor$iv$iv$iv5 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
                    }
                    anyTypeArr[2] = cachedAnyType$iv$iv2;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P3");
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P3");
                    Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
                    cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
                    if (cachedAnyType$iv$iv3 == null) {
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P3");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$47
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P3");
                                    return null;
                                }
                            };
                            try {
                                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                            } catch (Throwable th8) {
                                th = th8;
                                Result.Companion companion9 = Result.INSTANCE;
                                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                            objM752constructorimpl4 = null;
                        }
                        typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
                        if (typeDescriptor$iv$iv$iv4 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P3");
                            typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
                    }
                    anyTypeArr[3] = cachedAnyType$iv$iv3;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P4");
                    KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P4");
                    Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
                    cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
                    if (cachedAnyType$iv$iv4 == null) {
                        try {
                            Result.Companion companion10 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P4");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$48
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P4");
                                    return null;
                                }
                            };
                            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                        } catch (Throwable th10) {
                            Result.Companion companion11 = Result.INSTANCE;
                            objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th10));
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                            objM752constructorimpl3 = null;
                        }
                        typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
                        if (typeDescriptor$iv$iv$iv3 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P4");
                            typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
                    }
                    anyTypeArr[4] = cachedAnyType$iv$iv4;
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
                    Intrinsics.reifiedOperationMarker(4, "P5");
                    KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
                    Intrinsics.reifiedOperationMarker(3, "P5");
                    Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
                    cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
                    if (cachedAnyType$iv$iv5 == null) {
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            Intrinsics.reifiedOperationMarker(6, "P5");
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$49
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    Intrinsics.reifiedOperationMarker(6, "P5");
                                    return null;
                                }
                            };
                            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
                        } catch (Throwable th11) {
                            Result.Companion companion13 = Result.INSTANCE;
                            objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th11));
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                            objM752constructorimpl2 = null;
                        }
                        typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
                        if (typeDescriptor$iv$iv$iv2 == null) {
                            Intrinsics.reifiedOperationMarker(6, "P5");
                            typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
                        }
                        cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
                    }
                    anyTypeArr[5] = cachedAnyType$iv$iv5;
                    AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.31
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], promise);
                        }
                    });
                    AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
                    getStaticAsyncFunctions().put(name, it);
                    return asyncFunctionWithPromiseComponent;
                }
            } catch (Throwable th12) {
                th = th12;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv == null) {
            Result.Companion companion14 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P1");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$45
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    return null;
                }
            };
            objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv2 == null) {
            Result.Companion companion15 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P2");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$46
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    return null;
                }
            };
            objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv9 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv9 = new Pair(orCreateKotlinClass9, false);
        cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv9.getTypesMap().get(key$iv$iv$iv9);
        if (cachedAnyType$iv$iv3 == null) {
            Result.Companion companion16 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P3");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError9 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv9 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError9);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$47
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P3");
                    return null;
                }
            };
            objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv9, kTypeProvider$iv$iv$iv$iv9));
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv10 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv10 = new Pair(orCreateKotlinClass10, false);
        cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv10.getTypesMap().get(key$iv$iv$iv10);
        if (cachedAnyType$iv$iv4 == null) {
            Result.Companion companion17 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P4");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError10 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv10 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError10);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$48
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P4");
                    return null;
                }
            };
            objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv10, kTypeProvider$iv$iv$iv$iv10));
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv11 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv11 = new Pair(orCreateKotlinClass11, false);
        cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv11.getTypesMap().get(key$iv$iv$iv11);
        if (cachedAnyType$iv$iv5 == null) {
            Result.Companion companion18 = Result.INSTANCE;
            Intrinsics.reifiedOperationMarker(6, "P5");
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError11 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv11 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError11);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$49
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    Intrinsics.reifiedOperationMarker(6, "P5");
                    return null;
                }
            };
            objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv11, kTypeProvider$iv$iv$iv$iv11));
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv5;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.31
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], promise);
            }
        });
        AsyncFunctionWithPromiseComponent it2 = asyncFunctionWithPromiseComponent2;
        getStaticAsyncFunctions().put(name, it2);
        return asyncFunctionWithPromiseComponent2;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> AsyncFunctionComponent StaticAsyncFunction(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Object objM752constructorimpl8;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        Intrinsics.reifiedOperationMarker(4, "P7");
        AnyType[] desiredArgsTypes$iv = new AnyType[8];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$50
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        desiredArgsTypes$iv[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$51
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl8 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl8 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl8)) {
                objM752constructorimpl8 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl8;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        desiredArgsTypes$iv[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$52
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        desiredArgsTypes$iv[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$53
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        desiredArgsTypes$iv[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$54
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        desiredArgsTypes$iv[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$55
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        desiredArgsTypes$iv[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$56
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        desiredArgsTypes$iv[6] = cachedAnyType$iv$iv7;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv8 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P7");
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P7");
        Pair key$iv$iv$iv8 = new Pair(orCreateKotlinClass8, false);
        AnyType cachedAnyType$iv$iv8 = $this$cachedAnyType$iv$iv$iv8.getTypesMap().get(key$iv$iv$iv8);
        if (cachedAnyType$iv$iv8 == null) {
            try {
                Result.Companion companion15 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P7");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$57
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P7");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv8, kTypeProvider$iv$iv$iv$iv8));
            } catch (Throwable th15) {
                Result.Companion companion16 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th15));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv8 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv8 == null) {
                Intrinsics.reifiedOperationMarker(6, "P7");
                typeDescriptor$iv$iv$iv8 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv8 = new AnyType(typeDescriptor$iv$iv$iv8, converterProvider$iv);
        }
        desiredArgsTypes$iv[7] = cachedAnyType$iv$iv8;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.33
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6], (P7) objArr[7]);
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        getStaticAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> AsyncFunctionComponent StaticAsyncFunctionWithPromise(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super Promise, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        TypeConverterProvider converterProvider$iv = getConverters();
        Intrinsics.reifiedOperationMarker(4, "P0");
        Intrinsics.reifiedOperationMarker(4, "P1");
        Intrinsics.reifiedOperationMarker(4, "P2");
        Intrinsics.reifiedOperationMarker(4, "P3");
        Intrinsics.reifiedOperationMarker(4, "P4");
        Intrinsics.reifiedOperationMarker(4, "P5");
        Intrinsics.reifiedOperationMarker(4, "P6");
        AnyType[] anyTypeArr = new AnyType[7];
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P0");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P0");
        Pair key$iv$iv$iv = new Pair(orCreateKotlinClass, false);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv != null) {
            obj = "io.github.expo.pika.typeDescriptorOf";
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$58
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                obj = "io.github.expo.pika.typeDescriptorOf";
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = "io.github.expo.pika.typeDescriptorOf";
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv == null) {
                Intrinsics.reifiedOperationMarker(6, "P0");
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(null);
            }
            anyType = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv);
        }
        anyTypeArr[0] = anyType;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv2 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P1");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P1");
        Pair key$iv$iv$iv2 = new Pair(orCreateKotlinClass2, false);
        AnyType cachedAnyType$iv$iv2 = $this$cachedAnyType$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv2);
        if (cachedAnyType$iv$iv2 == null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P1");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$59
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P1");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl7 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv2));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM752constructorimpl7 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl7)) {
                objM752constructorimpl7 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl7;
            if (typeDescriptor$iv$iv$iv2 == null) {
                Intrinsics.reifiedOperationMarker(6, "P1");
                typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv);
        }
        anyTypeArr[1] = cachedAnyType$iv$iv2;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv3 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P2");
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P2");
        Pair key$iv$iv$iv3 = new Pair(orCreateKotlinClass3, false);
        AnyType cachedAnyType$iv$iv3 = $this$cachedAnyType$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv3);
        if (cachedAnyType$iv$iv3 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                try {
                    Intrinsics.reifiedOperationMarker(6, "P2");
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$60
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            Intrinsics.reifiedOperationMarker(6, "P2");
                            return null;
                        }
                    };
                    try {
                        objM752constructorimpl6 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv3));
                    } catch (Throwable th6) {
                        th = th6;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM752constructorimpl6 = Result.m752constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl6)) {
                objM752constructorimpl6 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv3 = (TypeDescriptor) objM752constructorimpl6;
            if (typeDescriptor$iv$iv$iv3 == null) {
                Intrinsics.reifiedOperationMarker(6, "P2");
                typeDescriptor$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv3, converterProvider$iv);
        }
        anyTypeArr[2] = cachedAnyType$iv$iv3;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv4 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P3");
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P3");
        Pair key$iv$iv$iv4 = new Pair(orCreateKotlinClass4, false);
        AnyType cachedAnyType$iv$iv4 = $this$cachedAnyType$iv$iv$iv4.getTypesMap().get(key$iv$iv$iv4);
        if (cachedAnyType$iv$iv4 == null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P3");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$61
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl5 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
                } catch (Throwable th9) {
                    th = th9;
                    Result.Companion companion8 = Result.INSTANCE;
                    objM752constructorimpl5 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th10) {
                th = th10;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl5)) {
                objM752constructorimpl5 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl5;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        anyTypeArr[3] = cachedAnyType$iv$iv4;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv5 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P4");
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P4");
        Pair key$iv$iv$iv5 = new Pair(orCreateKotlinClass5, false);
        AnyType cachedAnyType$iv$iv5 = $this$cachedAnyType$iv$iv$iv5.getTypesMap().get(key$iv$iv$iv5);
        if (cachedAnyType$iv$iv5 == null) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P4");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$62
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P4");
                        return null;
                    }
                };
                try {
                    objM752constructorimpl4 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv5, kTypeProvider$iv$iv$iv$iv5));
                } catch (Throwable th11) {
                    th = th11;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM752constructorimpl4 = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th12) {
                th = th12;
            }
            if (Result.m758isFailureimpl(objM752constructorimpl4)) {
                objM752constructorimpl4 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv5 = (TypeDescriptor) objM752constructorimpl4;
            if (typeDescriptor$iv$iv$iv5 == null) {
                Intrinsics.reifiedOperationMarker(6, "P4");
                typeDescriptor$iv$iv$iv5 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv5 = new AnyType(typeDescriptor$iv$iv$iv5, converterProvider$iv);
        }
        anyTypeArr[4] = cachedAnyType$iv$iv5;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv6 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P5");
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P5");
        Pair key$iv$iv$iv6 = new Pair(orCreateKotlinClass6, false);
        AnyType cachedAnyType$iv$iv6 = $this$cachedAnyType$iv$iv$iv6.getTypesMap().get(key$iv$iv$iv6);
        if (cachedAnyType$iv$iv6 == null) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P5");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$63
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P5");
                        return null;
                    }
                };
                objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv6, kTypeProvider$iv$iv$iv$iv6));
            } catch (Throwable th13) {
                Result.Companion companion12 = Result.INSTANCE;
                objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th13));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl3)) {
                objM752constructorimpl3 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv6 = (TypeDescriptor) objM752constructorimpl3;
            if (typeDescriptor$iv$iv$iv6 == null) {
                Intrinsics.reifiedOperationMarker(6, "P5");
                typeDescriptor$iv$iv$iv6 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv6 = new AnyType(typeDescriptor$iv$iv$iv6, converterProvider$iv);
        }
        anyTypeArr[5] = cachedAnyType$iv$iv6;
        AnyTypeCache $this$cachedAnyType$iv$iv$iv7 = AnyTypeCache.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "P6");
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(3, "P6");
        Pair key$iv$iv$iv7 = new Pair(orCreateKotlinClass7, false);
        AnyType cachedAnyType$iv$iv7 = $this$cachedAnyType$iv$iv$iv7.getTypesMap().get(key$iv$iv$iv7);
        if (cachedAnyType$iv$iv7 == null) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P6");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = io.github.expo.pika.TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder$StaticAsyncFunction$$inlined$toArgsArray$default$64
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P6");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv7, kTypeProvider$iv$iv$iv$iv7));
            } catch (Throwable th14) {
                Result.Companion companion14 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv7 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv7 == null) {
                Intrinsics.reifiedOperationMarker(6, "P6");
                typeDescriptor$iv$iv$iv7 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv7 = new AnyType(typeDescriptor$iv$iv$iv7, converterProvider$iv);
        }
        anyTypeArr[6] = cachedAnyType$iv$iv7;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.classcomponent.ClassComponentBuilder.StaticAsyncFunction.35
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                invoke2(objArr, promise);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object[] objArr, Promise promise) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                Intrinsics.checkNotNullParameter(promise, "promise");
                body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6], promise);
            }
        });
        AsyncFunctionWithPromiseComponent it = asyncFunctionWithPromiseComponent;
        getStaticAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }
}
