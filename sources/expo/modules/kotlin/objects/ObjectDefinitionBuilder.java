package expo.modules.kotlin.objects;

import expo.modules.kotlin.EnumToStringConverter;
import expo.modules.kotlin.EnumToStringConverterKt;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.events.EventsDefinition;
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
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.Enumerable;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ObjectDefinitionBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u00106\u001a\u000207J$\u00108\u001a\u0002092\u001a\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000bH\u0007J=\u00108\u001a\u0002092.\u0010.\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010;0:\"\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010;H\u0007¢\u0006\u0002\u0010<J\u000e\u0010=\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\rJ+\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\r2\u0010\b\u0004\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b@J,\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u0002HA0\u000bH\u0086\bø\u0001\u0000JI\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u00012\u0006\u0010>\u001a\u00020\r2#\b\u0004\u0010?\u001a\u001d\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0004\u0012\u0002HA0CH\u0086\bø\u0001\u0000Jf\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u00012\u0006\u0010>\u001a\u00020\r28\b\u0004\u0010?\u001a2\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002HA0GH\u0086\bø\u0001\u0000J\u0083\u0001\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u00012\u0006\u0010>\u001a\u00020\r2M\b\u0004\u0010?\u001aG\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0004\u0012\u0002HA0JH\u0086\bø\u0001\u0000J \u0001\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u00012\u0006\u0010>\u001a\u00020\r2b\b\u0004\u0010?\u001a\\\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HA0MH\u0086\bø\u0001\u0000J½\u0001\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u00012\u0006\u0010>\u001a\u00020\r2w\b\u0004\u0010?\u001aq\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0004\u0012\u0002HA0PH\u0086\bø\u0001\u0000JÜ\u0001\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u008d\u0001\b\u0004\u0010?\u001a\u0086\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0004\u0012\u0002HA0SH\u0086\bø\u0001\u0000Jù\u0001\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u0001\"\u0006\b\u0007\u0010U\u0018\u00012\u0006\u0010>\u001a\u00020\r2¢\u0001\b\u0004\u0010?\u001a\u009b\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0013\u0012\u0011HU¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0004\u0012\u0002HA0VH\u0086\bø\u0001\u0000J\u0096\u0002\u0010=\u001a\u00020\u0017\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u0001\"\u0006\b\u0007\u0010U\u0018\u0001\"\u0006\b\b\u0010X\u0018\u00012\u0006\u0010>\u001a\u00020\r2·\u0001\b\u0004\u0010?\u001a°\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0013\u0012\u0011HU¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0013\u0012\u0011HX¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Z\u0012\u0004\u0012\u0002HA0YH\u0086\bø\u0001\u0000J+\u0010[\u001a\u00020#2\u0006\u0010>\u001a\u00020\r2\u0010\b\u0004\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\\J,\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u0002HA0\u000bH\u0086\bø\u0001\u0000JI\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u00012\u0006\u0010>\u001a\u00020\r2#\b\u0004\u0010?\u001a\u001d\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0004\u0012\u0002HA0CH\u0086\bø\u0001\u0000Jf\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u00012\u0006\u0010>\u001a\u00020\r28\b\u0004\u0010?\u001a2\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002HA0GH\u0086\bø\u0001\u0000Jc\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u00012\u0006\u0010>\u001a\u00020\r28\b\u0004\u0010?\u001a2\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002HA0GH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J\u0083\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u00012\u0006\u0010>\u001a\u00020\r2M\b\u0004\u0010?\u001aG\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0004\u0012\u0002HA0JH\u0086\bø\u0001\u0000J\u0080\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u00012\u0006\u0010>\u001a\u00020\r2M\b\u0004\u0010?\u001aG\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0004\u0012\u0002HA0JH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J \u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u00012\u0006\u0010>\u001a\u00020\r2b\b\u0004\u0010?\u001a\\\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HA0MH\u0086\bø\u0001\u0000J\u009d\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u00012\u0006\u0010>\u001a\u00020\r2b\b\u0004\u0010?\u001a\\\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HA0MH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J½\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u00012\u0006\u0010>\u001a\u00020\r2w\b\u0004\u0010?\u001aq\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0004\u0012\u0002HA0PH\u0086\bø\u0001\u0000Jº\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u00012\u0006\u0010>\u001a\u00020\r2w\b\u0004\u0010?\u001aq\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0004\u0012\u0002HA0PH\u0087\bø\u0001\u0000¢\u0006\u0002\b^JÜ\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u008d\u0001\b\u0004\u0010?\u001a\u0086\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0004\u0012\u0002HA0SH\u0086\bø\u0001\u0000JÙ\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u008d\u0001\b\u0004\u0010?\u001a\u0086\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0004\u0012\u0002HA0SH\u0087\bø\u0001\u0000¢\u0006\u0002\b^Jù\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u0001\"\u0006\b\u0007\u0010U\u0018\u00012\u0006\u0010>\u001a\u00020\r2¢\u0001\b\u0004\u0010?\u001a\u009b\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0013\u0012\u0011HU¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0004\u0012\u0002HA0VH\u0086\bø\u0001\u0000Jö\u0001\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u00012\u0006\u0010>\u001a\u00020\r2¢\u0001\b\u0004\u0010?\u001a\u009b\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0004\u0012\u0002HA0VH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J\u0096\u0002\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u0001\"\u0006\b\u0007\u0010U\u0018\u0001\"\u0006\b\b\u0010X\u0018\u00012\u0006\u0010>\u001a\u00020\r2·\u0001\b\u0004\u0010?\u001a°\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0013\u0012\u0011HU¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0013\u0012\u0011HX¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Z\u0012\u0004\u0012\u0002HA0YH\u0086\bø\u0001\u0000J\u0093\u0002\u0010[\u001a\u00020#\"\u0006\b\u0000\u0010A\u0018\u0001\"\u0006\b\u0001\u0010B\u0018\u0001\"\u0006\b\u0002\u0010F\u0018\u0001\"\u0006\b\u0003\u0010I\u0018\u0001\"\u0006\b\u0004\u0010L\u0018\u0001\"\u0006\b\u0005\u0010O\u0018\u0001\"\u0006\b\u0006\u0010R\u0018\u0001\"\u0006\b\u0007\u0010U\u0018\u00012\u0006\u0010>\u001a\u00020\r2·\u0001\b\u0004\u0010?\u001a°\u0001\u0012\u0013\u0012\u0011HB¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(E\u0012\u0013\u0012\u0011HF¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(H\u0012\u0013\u0012\u0011HI¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(K\u0012\u0013\u0012\u0011HL¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(N\u0012\u0013\u0012\u0011HO¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Q\u0012\u0013\u0012\u0011HR¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(T\u0012\u0013\u0012\u0011HU¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0013\u0012\u00110]¢\u0006\f\bD\u0012\b\b>\u0012\u0004\b\b(Z\u0012\u0004\u0012\u0002HA0YH\u0087\bø\u0001\u0000¢\u0006\u0002\b^J\u000e\u0010[\u001a\u00020(2\u0006\u0010>\u001a\u00020\rJ\u001f\u0010_\u001a\u0002092\u0012\u0010`\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0:\"\u00020\r¢\u0006\u0002\u0010aJ\u001d\u0010_\u001a\u0002092\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\r0:H\u0007¢\u0006\u0004\bb\u0010aJ\u001f\u0010_\u001a\u000209\"\u0014\b\u0000\u0010c\u0018\u0001*\u00020d*\b\u0012\u0004\u0012\u0002Hc0eH\u0086\bJ\u001c\u0010f\u001a\u0002092\u0006\u0010g\u001a\u00020\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002090\u000bJ5\u0010f\u001a\u000209\"\u0012\b\u0000\u0010c*\u00020d*\b\u0012\u0004\u0012\u0002Hc0e2\u0006\u0010h\u001a\u0002Hc2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002090\u000b¢\u0006\u0002\u0010iJ\u0014\u0010f\u001a\u0002092\f\u0010?\u001a\b\u0012\u0004\u0012\u0002090\u000bJ\u001c\u0010j\u001a\u0002092\u0006\u0010g\u001a\u00020\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002090\u000bJ5\u0010j\u001a\u000209\"\u0012\b\u0000\u0010c*\u00020d*\b\u0012\u0004\u0012\u0002Hc0e2\u0006\u0010h\u001a\u0002Hc2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002090\u000b¢\u0006\u0002\u0010iJ\u0014\u0010j\u001a\u0002092\f\u0010?\u001a\b\u0012\u0004\u0012\u0002090\u000bJ\u0010\u0010k\u001a\u00020*2\u0006\u0010>\u001a\u00020\rH\u0016J,\u0010k\u001a\u00020*\"\u0006\b\u0000\u0010c\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u0002Hc0\u000bH\u0086\bø\u0001\u0000J\u0010\u0010l\u001a\u00020/2\u0006\u0010>\u001a\u00020\rH\u0016J,\u0010l\u001a\u00020/\"\u0006\b\u0000\u0010c\u0018\u00012\u0006\u0010>\u001a\u00020\r2\u000e\b\u0004\u0010?\u001a\b\u0012\u0004\u0012\u0002Hc0\u000bH\u0086\bø\u0001\u0000R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R0\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001e0\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001cR0\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020#0\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b$\u0010\u0007\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020(0\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*0\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001cR0\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020/0\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b0\u0010\u0007\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006m"}, d2 = {"Lexpo/modules/kotlin/objects/ObjectDefinitionBuilder;", "", "converters", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "<init>", "(Lexpo/modules/kotlin/types/TypeConverterProvider;)V", "getConverters$annotations", "()V", "getConverters", "()Lexpo/modules/kotlin/types/TypeConverterProvider;", "legacyConstantsProvider", "Lkotlin/Function0;", "", "", "eventsDefinition", "Lexpo/modules/kotlin/events/EventsDefinition;", "getEventsDefinition$annotations", "getEventsDefinition", "()Lexpo/modules/kotlin/events/EventsDefinition;", "setEventsDefinition", "(Lexpo/modules/kotlin/events/EventsDefinition;)V", "syncFunctions", "", "Lexpo/modules/kotlin/functions/SyncFunctionComponent;", "getSyncFunctions$annotations", "getSyncFunctions", "()Ljava/util/Map;", "setSyncFunctions", "(Ljava/util/Map;)V", "syncFunctionBuilder", "Lexpo/modules/kotlin/functions/FunctionBuilder;", "getSyncFunctionBuilder$annotations", "getSyncFunctionBuilder", "setSyncFunctionBuilder", "asyncFunctions", "Lexpo/modules/kotlin/functions/AsyncFunctionComponent;", "getAsyncFunctions$annotations", "getAsyncFunctions", "setAsyncFunctions", "asyncFunctionBuilders", "Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;", "properties", "Lexpo/modules/kotlin/objects/PropertyComponentBuilder;", "getProperties$annotations", "getProperties", "setProperties", "constants", "Lexpo/modules/kotlin/objects/ConstantComponentBuilder;", "getConstants$annotations", "getConstants", "setConstants", "eventObservers", "", "Lexpo/modules/kotlin/objects/EventObservingDefinition;", "buildObject", "Lexpo/modules/kotlin/objects/ObjectDefinitionData;", "Constants", "", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)V", "Function", "name", "body", "FunctionWithoutArgs", "R", "P0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "p0", "P1", "Lkotlin/Function2;", "p1", "P2", "Lkotlin/Function3;", "p2", "P3", "Lkotlin/Function4;", "p3", "P4", "Lkotlin/Function5;", "p4", "P5", "Lkotlin/Function6;", "p5", "P6", "Lkotlin/Function7;", "p6", "P7", "Lkotlin/Function8;", "p7", "AsyncFunction", "AsyncFunctionWithoutArgs", "Lexpo/modules/kotlin/Promise;", "AsyncFunctionWithPromise", "Events", "events", "([Ljava/lang/String;)V", "EventsWithArray", "T", "Lexpo/modules/kotlin/types/Enumerable;", "", "OnStartObserving", "eventName", "enum", "(Ljava/lang/Enum;Lkotlin/jvm/functions/Function0;)V", "OnStopObserving", "Property", "Constant", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ObjectDefinitionBuilder {
    private Map<String, AsyncFunctionBuilder> asyncFunctionBuilders;
    private Map<String, AsyncFunctionComponent> asyncFunctions;
    private Map<String, ConstantComponentBuilder> constants;
    private final TypeConverterProvider converters;
    private final List<EventObservingDefinition> eventObservers;
    private EventsDefinition eventsDefinition;
    private Function0<? extends Map<String, ? extends Object>> legacyConstantsProvider;
    private Map<String, PropertyComponentBuilder> properties;
    private Map<String, FunctionBuilder> syncFunctionBuilder;
    private Map<String, SyncFunctionComponent> syncFunctions;

    public ObjectDefinitionBuilder() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void getAsyncFunctions$annotations() {
    }

    public static /* synthetic */ void getConstants$annotations() {
    }

    public static /* synthetic */ void getConverters$annotations() {
    }

    public static /* synthetic */ void getEventsDefinition$annotations() {
    }

    public static /* synthetic */ void getProperties$annotations() {
    }

    public static /* synthetic */ void getSyncFunctionBuilder$annotations() {
    }

    public static /* synthetic */ void getSyncFunctions$annotations() {
    }

    public ObjectDefinitionBuilder(TypeConverterProvider converters) {
        this.converters = converters;
        this.legacyConstantsProvider = new Function0() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt.emptyMap();
            }
        };
        this.syncFunctions = new LinkedHashMap();
        this.syncFunctionBuilder = new LinkedHashMap();
        this.asyncFunctions = new LinkedHashMap();
        this.asyncFunctionBuilders = new LinkedHashMap();
        this.properties = new LinkedHashMap();
        this.constants = new LinkedHashMap();
        this.eventObservers = new ArrayList();
    }

    public /* synthetic */ ObjectDefinitionBuilder(TypeConverterProvider typeConverterProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : typeConverterProvider);
    }

    public final TypeConverterProvider getConverters() {
        return this.converters;
    }

    public final EventsDefinition getEventsDefinition() {
        return this.eventsDefinition;
    }

    public final void setEventsDefinition(EventsDefinition eventsDefinition) {
        this.eventsDefinition = eventsDefinition;
    }

    public final Map<String, SyncFunctionComponent> getSyncFunctions() {
        return this.syncFunctions;
    }

    public final void setSyncFunctions(Map<String, SyncFunctionComponent> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.syncFunctions = map;
    }

    public final Map<String, FunctionBuilder> getSyncFunctionBuilder() {
        return this.syncFunctionBuilder;
    }

    public final void setSyncFunctionBuilder(Map<String, FunctionBuilder> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.syncFunctionBuilder = map;
    }

    public final Map<String, AsyncFunctionComponent> getAsyncFunctions() {
        return this.asyncFunctions;
    }

    public final void setAsyncFunctions(Map<String, AsyncFunctionComponent> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.asyncFunctions = map;
    }

    public final Map<String, PropertyComponentBuilder> getProperties() {
        return this.properties;
    }

    public final void setProperties(Map<String, PropertyComponentBuilder> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.properties = map;
    }

    public final Map<String, ConstantComponentBuilder> getConstants() {
        return this.constants;
    }

    public final void setConstants(Map<String, ConstantComponentBuilder> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.constants = map;
    }

    public final ObjectDefinitionData buildObject() {
        int $i$f$forEach;
        Object objM752constructorimpl;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent it$iv;
        Iterable $this$forEach$iv = EventObservingDefinition.Type.getEntries();
        int $i$f$forEach2 = 0;
        for (Object element$iv : $this$forEach$iv) {
            final EventObservingDefinition.Type type = (EventObservingDefinition.Type) element$iv;
            if (this.asyncFunctions.containsKey(type.getValue())) {
                $this$forEach$iv = $this$forEach$iv;
                $i$f$forEach = $i$f$forEach2;
            } else {
                String name$iv = type.getValue();
                if (Intrinsics.areEqual(String.class, Promise.class)) {
                    it$iv = new AsyncFunctionWithPromiseComponent(name$iv, new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$buildObject$lambda$3$$inlined$AsyncFunction$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            String eventName = (String) promise;
                            Iterable $this$forEach$iv2 = this.this$0.eventObservers;
                            for (Object element$iv2 : $this$forEach$iv2) {
                                EventObservingDefinition it = (EventObservingDefinition) element$iv2;
                                it.invokedIfNeed(type, eventName);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    });
                    $i$f$forEach = $i$f$forEach2;
                } else {
                    TypeConverterProvider converterProvider$iv$iv = getConverters();
                    AnyType[] desiredArgsTypes$iv$iv = new AnyType[1];
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                    Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                    AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
                    if (cachedAnyType$iv$iv$iv != null) {
                        $i$f$forEach = $i$f$forEach2;
                    } else {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                            Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$buildObject$lambda$3$$inlined$AsyncFunction$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            };
                            $i$f$forEach = $i$f$forEach2;
                            try {
                                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            $i$f$forEach = $i$f$forEach2;
                        }
                        if (Result.m758isFailureimpl(objM752constructorimpl)) {
                            objM752constructorimpl = null;
                        }
                        TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                        if (typeDescriptor$iv$iv$iv$iv == null) {
                            typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv);
                    }
                    desiredArgsTypes$iv$iv[0] = cachedAnyType$iv$iv$iv;
                    Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$buildObject$lambda$3$$inlined$AsyncFunction$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Unit invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object p0 = objArr[0];
                            String eventName = (String) p0;
                            Iterable $this$forEach$iv2 = this.this$0.eventObservers;
                            for (Object element$iv2 : $this$forEach$iv2) {
                                EventObservingDefinition it = (EventObservingDefinition) element$iv2;
                                it.invokedIfNeed(type, eventName);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                        stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv$iv, function1);
                    } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                        stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv$iv, function1);
                    } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv$iv, function1);
                    } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                        stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv$iv, function1);
                    } else {
                        stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv$iv, function1);
                    }
                    it$iv = stringAsyncFunctionComponent;
                }
                getAsyncFunctions().put(name$iv, it$iv);
            }
            $this$forEach$iv = $this$forEach$iv;
            $i$f$forEach2 = $i$f$forEach;
        }
        Map<String, AsyncFunctionComponent> map = this.asyncFunctions;
        Map<String, AsyncFunctionBuilder> map2 = this.asyncFunctionBuilders;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
        Iterable $this$associateByTo$iv$iv$iv = map2.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            AsyncFunctionBuilder value = (AsyncFunctionBuilder) ((Map.Entry) element$iv$iv$iv).getValue();
            destination$iv$iv.put(key, value.build$expo_modules_core_debug());
        }
        Map asyncFunctions = MapsKt.toMutableMap(MapsKt.plus(map, destination$iv$iv));
        Function0<? extends Map<String, ? extends Object>> function0 = this.legacyConstantsProvider;
        Map<String, SyncFunctionComponent> map3 = this.syncFunctions;
        Map<String, FunctionBuilder> map4 = this.syncFunctionBuilder;
        Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(map4.size()));
        Iterable $this$associateByTo$iv$iv$iv2 = map4.entrySet();
        for (Object element$iv$iv$iv2 : $this$associateByTo$iv$iv$iv2) {
            Map.Entry it$iv$iv2 = (Map.Entry) element$iv$iv$iv2;
            Object key2 = it$iv$iv2.getKey();
            FunctionBuilder value2 = (FunctionBuilder) ((Map.Entry) element$iv$iv$iv2).getValue();
            destination$iv$iv2.put(key2, value2.build$expo_modules_core_debug());
        }
        Map mapPlus = MapsKt.plus(map3, destination$iv$iv2);
        EventsDefinition eventsDefinition = this.eventsDefinition;
        Map<String, PropertyComponentBuilder> map5 = this.properties;
        Map destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity(map5.size()));
        Iterable $this$associateByTo$iv$iv$iv3 = map5.entrySet();
        for (Object element$iv$iv$iv3 : $this$associateByTo$iv$iv$iv3) {
            Map.Entry it$iv$iv3 = (Map.Entry) element$iv$iv$iv3;
            Object key3 = it$iv$iv3.getKey();
            PropertyComponentBuilder value3 = (PropertyComponentBuilder) ((Map.Entry) element$iv$iv$iv3).getValue();
            destination$iv$iv3.put(key3, value3.build());
        }
        Map<String, ConstantComponentBuilder> map6 = this.constants;
        Map destination$iv$iv4 = new LinkedHashMap(MapsKt.mapCapacity(map6.size()));
        Iterable $this$associateByTo$iv$iv$iv4 = map6.entrySet();
        for (Object element$iv$iv$iv4 : $this$associateByTo$iv$iv$iv4) {
            Map.Entry it$iv$iv4 = (Map.Entry) element$iv$iv$iv4;
            Object key4 = it$iv$iv4.getKey();
            ConstantComponentBuilder value4 = (ConstantComponentBuilder) ((Map.Entry) element$iv$iv$iv4).getValue();
            destination$iv$iv4.put(key4, value4.build());
            map6 = map6;
        }
        return new ObjectDefinitionData(function0, mapPlus, asyncFunctions, eventsDefinition, destination$iv$iv3, destination$iv$iv4);
    }

    @Deprecated(message = "Use `Constant` or `Property` instead")
    public final void Constants(Function0<? extends Map<String, ? extends Object>> legacyConstantsProvider) {
        Intrinsics.checkNotNullParameter(legacyConstantsProvider, "legacyConstantsProvider");
        this.legacyConstantsProvider = legacyConstantsProvider;
    }

    @Deprecated(message = "Use `Constant` or `Property` instead")
    public final void Constants(final Pair<String, ? extends Object>... constants) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        this.legacyConstantsProvider = new Function0() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt.toMap(constants);
            }
        };
    }

    public final FunctionBuilder Function(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FunctionBuilder it = new FunctionBuilder(name);
        this.syncFunctionBuilder.put(name, it);
        return it;
    }

    public final SyncFunctionComponent FunctionWithoutArgs(String name, final Function0<? extends Object> body) {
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
        SyncFunctionComponent it = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        getSyncFunctions().put(name, it);
        return it;
    }

    public final /* synthetic */ <R> SyncFunctionComponent Function(String name, final Function0<? extends R> body) {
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return body.invoke();
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> SyncFunctionComponent Function(String name, final Function1<? super P0, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$3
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.6
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1> SyncFunctionComponent Function(String name, final Function2<? super P0, ? super P1, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$1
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
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$2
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.8
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> SyncFunctionComponent Function(String name, final Function3<? super P0, ? super P1, ? super P2, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$4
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
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$5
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$6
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.10
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> SyncFunctionComponent Function(String name, final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$7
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$8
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$9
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$10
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.12
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> SyncFunctionComponent Function(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$11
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$12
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$13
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$14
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$15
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.14
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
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
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> SyncFunctionComponent Function(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends R> body) {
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
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$16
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
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$17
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
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$18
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
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$19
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
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$20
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
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$21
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
                    SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.16
                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
                        }
                    });
                    SyncFunctionComponent it = syncFunctionComponent;
                    getSyncFunctions().put(name, it);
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
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$17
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
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$18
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
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$19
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
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$20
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
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$21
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
        SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.16
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5]);
            }
        });
        SyncFunctionComponent it2 = syncFunctionComponent2;
        getSyncFunctions().put(name, it2);
        return syncFunctionComponent2;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> SyncFunctionComponent Function(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$22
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$23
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$24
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$25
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$26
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
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$27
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
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$28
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.18
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> SyncFunctionComponent Function(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$29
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$30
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$31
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$32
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$33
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
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$34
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
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$35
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
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Function$$inlined$toArgsArray$default$36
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
        SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent(name, anyTypeArr, cachedType$iv$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.Function.20
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3], (P4) objArr[4], (P5) objArr[5], (P6) objArr[6], (P7) objArr[7]);
            }
        });
        SyncFunctionComponent it = syncFunctionComponent;
        getSyncFunctions().put(name, it);
        return syncFunctionComponent;
    }

    public final AsyncFunctionComponent AsyncFunctionWithoutArgs(String name, final Function0<? extends Object> body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] desiredArgsTypes$iv = new AnyType[0];
        AsyncFunctionComponent it = new UntypedAsyncFunctionComponent(name, desiredArgsTypes$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        getAsyncFunctions().put(name, it);
        return it;
    }

    public final /* synthetic */ <R> AsyncFunctionComponent AsyncFunction(String name, final Function0<? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        AnyType[] desiredArgsTypes$iv = new AnyType[0];
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.3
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> AsyncFunctionComponent AsyncFunction(String name, final Function1<? super P0, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        if (Intrinsics.areEqual(Object.class, Promise.class)) {
            Intrinsics.needClassReification();
            asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.5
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
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$1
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
            Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.6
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1> AsyncFunctionComponent AsyncFunction(String name, final Function2<? super P0, ? super P1, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$5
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
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$6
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.8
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function2<? super P0, ? super Promise, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$7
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.10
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> AsyncFunctionComponent AsyncFunction(String name, final Function3<? super P0, ? super P1, ? super P2, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$8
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
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$9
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$10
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.12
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function3<? super P0, ? super P1, ? super Promise, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$11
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
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$12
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.14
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> AsyncFunctionComponent AsyncFunction(String name, final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$13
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$14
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$15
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$16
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.16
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function4<? super P0, ? super P1, ? super P2, ? super Promise, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$2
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
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$3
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$4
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.18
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> AsyncFunctionComponent AsyncFunction(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$17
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$18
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$19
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$20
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$21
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.20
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super Promise, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$22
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$23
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$24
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$25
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.22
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> AsyncFunctionComponent AsyncFunction(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends R> body) {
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
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$26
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$27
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
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$28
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$29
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$30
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
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$31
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.24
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super Promise, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$32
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$33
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$34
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$35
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$36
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.26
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> AsyncFunctionComponent AsyncFunction(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$37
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$38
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$39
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$40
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$41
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
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$42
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
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$43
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.28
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
        getAsyncFunctions().put(name, it);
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
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super Promise, ? extends R> body) {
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
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$44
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
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$45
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
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$46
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
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$47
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
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$48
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
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$49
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
                    AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.30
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
                    getAsyncFunctions().put(name, it);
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
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$45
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
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$46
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
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$47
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
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$48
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
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$49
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.30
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
        getAsyncFunctions().put(name, it2);
        return asyncFunctionWithPromiseComponent2;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> AsyncFunctionComponent AsyncFunction(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$50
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$51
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$52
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$53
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$54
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
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$55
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
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$56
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
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$57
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.32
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
        getAsyncFunctions().put(name, it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> AsyncFunctionComponent AsyncFunctionWithPromise(String name, final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super Promise, ? extends R> body) {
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
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$58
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
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$59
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
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$60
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
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$61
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
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$62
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
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$63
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
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$AsyncFunction$$inlined$toArgsArray$default$64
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder.AsyncFunction.34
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
        getAsyncFunctions().put(name, it);
        return asyncFunctionWithPromiseComponent;
    }

    public final AsyncFunctionBuilder AsyncFunction(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncFunctionBuilder it = new AsyncFunctionBuilder(name, this.converters);
        this.asyncFunctionBuilders.put(name, it);
        return it;
    }

    public final void Events(String... events) {
        Intrinsics.checkNotNullParameter(events, "events");
        Collection $this$toTypedArray$iv = ArraysKt.asList(events);
        this.eventsDefinition = new EventsDefinition((String[]) $this$toTypedArray$iv.toArray(new String[0]));
    }

    public final void EventsWithArray(String[] events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.eventsDefinition = new EventsDefinition(events);
    }

    public final /* synthetic */ <T extends Enum<T> & Enumerable> void Events() {
        Intrinsics.reifiedOperationMarker(4, "T");
        EnumToStringConverter converter = new EnumToStringConverter(enumClass);
        Intrinsics.reifiedOperationMarker(5, "T");
        Object[] $this$map$iv = new Enum[0];
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        for (Object item$iv$iv : $this$map$iv) {
            Enum it = (Enum) item$iv$iv;
            destination$iv$iv.add(converter.convert(it));
        }
        Collection $this$toTypedArray$iv = (List) destination$iv$iv;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        String[] events = (String[]) thisCollection$iv.toArray(new String[0]);
        setEventsDefinition(new EventsDefinition(events));
    }

    public final void OnStartObserving(String eventName, Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(body, "body");
        EventObservingDefinition it = new EventObservingDefinition(EventObservingDefinition.Type.StartObserving, new EventObservingDefinition.SelectedEventFiler(eventName), body);
        this.eventObservers.add(it);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Enum<TT;>;:Lexpo/modules/kotlin/types/Enumerable;>(TT;Lkotlin/jvm/functions/Function0<Lkotlin/Unit;>;)V */
    public final void OnStartObserving(Enum r2, Function0 body) {
        Intrinsics.checkNotNullParameter(r2, "enum");
        Intrinsics.checkNotNullParameter(body, "body");
        OnStartObserving(EnumToStringConverterKt.convertToString(r2), (Function0<Unit>) body);
    }

    public final void OnStartObserving(Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        EventObservingDefinition it = new EventObservingDefinition(EventObservingDefinition.Type.StartObserving, EventObservingDefinition.AllEventsFilter.INSTANCE, body);
        this.eventObservers.add(it);
    }

    public final void OnStopObserving(String eventName, Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(body, "body");
        EventObservingDefinition it = new EventObservingDefinition(EventObservingDefinition.Type.StopObserving, new EventObservingDefinition.SelectedEventFiler(eventName), body);
        this.eventObservers.add(it);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Enum<TT;>;:Lexpo/modules/kotlin/types/Enumerable;>(TT;Lkotlin/jvm/functions/Function0<Lkotlin/Unit;>;)V */
    public final void OnStopObserving(Enum r2, Function0 body) {
        Intrinsics.checkNotNullParameter(r2, "enum");
        Intrinsics.checkNotNullParameter(body, "body");
        OnStopObserving(EnumToStringConverterKt.convertToString(r2), (Function0<Unit>) body);
    }

    public final void OnStopObserving(Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        EventObservingDefinition it = new EventObservingDefinition(EventObservingDefinition.Type.StopObserving, EventObservingDefinition.AllEventsFilter.INSTANCE, body);
        this.eventObservers.add(it);
    }

    public PropertyComponentBuilder Property(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PropertyComponentBuilder it = new PropertyComponentBuilder(name);
        this.properties.put(name, it);
        return it;
    }

    public final /* synthetic */ <T> PropertyComponentBuilder Property(String name, Function0<? extends T> body) {
        PIntrospectionData<Object> pIntrospectionDataThrowNonReifiedIntrospectionOfError;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        PropertyComponentBuilder propertyComponentBuilder = new PropertyComponentBuilder(name);
        PropertyComponentBuilder it = propertyComponentBuilder;
        PropertyComponentBuilder $this$get_u24lambda_u240$iv = it;
        AnyType[] anyTypeArr = new AnyType[0];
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
        $this$get_u24lambda_u240$iv.setGetter(new SyncFunctionComponent("get", anyTypeArr, cachedType$iv$iv$iv, new PropertyComponentBuilder$get$1$1(body)));
        getProperties().put(name, it);
        return propertyComponentBuilder;
    }

    public ConstantComponentBuilder Constant(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ConstantComponentBuilder it = new ConstantComponentBuilder(name);
        this.constants.put(name, it);
        return it;
    }

    public final /* synthetic */ <T> ConstantComponentBuilder Constant(String name, final Function0<? extends T> body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        ConstantComponentBuilder constantComponentBuilder = new ConstantComponentBuilder(name);
        Intrinsics.needClassReification();
        constantComponentBuilder.setGetter(new Function0<T>() { // from class: expo.modules.kotlin.objects.ObjectDefinitionBuilder$Constant$lambda$46$$inlined$get$1
            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                return (T) body.invoke();
            }
        });
        getConstants().put(name, constantComponentBuilder);
        return constantComponentBuilder;
    }
}
