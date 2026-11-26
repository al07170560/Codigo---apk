package expo.modules.kotlin.functions;

import androidx.constraintlayout.widget.ConstraintLayout;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import io.github.expo.pika.PTypeDescriptor;
import io.github.expo.pika.TypeDescriptorOfKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0016\u001a\u00020\u0010\"\u0006\b\u0000\u0010\u0017\u0018\u00012\u001e\b\u0004\u0010\u0018\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001bJV\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u000123\b\u0004\u0010\u0018\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010!Js\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u00012H\b\u0004\u0010\u0018\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010#H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010%J\u0090\u0001\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u00012]\b\u0004\u0010\u0018\u001aW\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010'H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010)J\u00ad\u0001\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u00012r\b\u0004\u0010\u0018\u001al\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010+H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010-JÌ\u0001\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u00012\u0088\u0001\b\u0004\u0010\u0018\u001a\u0081\u0001\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010/H\u0086\bø\u0001\u0000¢\u0006\u0002\u00101Jé\u0001\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u00012\u009d\u0001\b\u0004\u0010\u0018\u001a\u0096\u0001\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000103H\u0086\bø\u0001\u0000¢\u0006\u0002\u00105J\u0086\u0002\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u0001\"\u0006\b\u0007\u00106\u0018\u00012²\u0001\b\u0004\u0010\u0018\u001a«\u0001\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0013\u0012\u0011H6¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(8\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000107H\u0086\bø\u0001\u0000¢\u0006\u0002\u00109J£\u0002\u0010\u0016\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u0001\"\u0006\b\u0007\u00106\u0018\u0001\"\u0006\b\b\u0010:\u0018\u00012Ç\u0001\b\u0004\u0010\u0018\u001aÀ\u0001\b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0013\u0012\u0011H6¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011H:¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(<\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010;H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010=J#\u0010>\u001a\u00020?2\u0010\b\u0004\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010AH\u0087\bø\u0001\u0000¢\u0006\u0002\bBJ$\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u00012\u000e\b\u0004\u0010@\u001a\b\u0012\u0004\u0012\u0002H\u00170AH\u0086\bø\u0001\u0000JA\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u00012#\b\u0004\u0010@\u001a\u001d\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0004\u0012\u0002H\u00170\u0019H\u0086\bø\u0001\u0000J^\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u000128\b\u0004\u0010@\u001a2\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0004\u0012\u0002H\u00170\u001eH\u0086\bø\u0001\u0000J[\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u000128\b\u0004\u0010@\u001a2\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0004\u0012\u0002H\u00170\u001eH\u0087\bø\u0001\u0000¢\u0006\u0002\bDJ{\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u00012M\b\u0004\u0010@\u001aG\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H\u00170#H\u0086\bø\u0001\u0000Jx\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u00012M\b\u0004\u0010@\u001aG\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H\u00170#H\u0087\bø\u0001\u0000¢\u0006\u0002\bDJ\u0098\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u00012b\b\u0004\u0010@\u001a\\\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0004\u0012\u0002H\u00170'H\u0086\bø\u0001\u0000J\u0095\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u00012b\b\u0004\u0010@\u001a\\\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0004\u0012\u0002H\u00170'H\u0087\bø\u0001\u0000¢\u0006\u0002\bDJµ\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u00012w\b\u0004\u0010@\u001aq\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0004\u0012\u0002H\u00170+H\u0086\bø\u0001\u0000J²\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u00012w\b\u0004\u0010@\u001aq\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0004\u0012\u0002H\u00170+H\u0087\bø\u0001\u0000¢\u0006\u0002\bDJÔ\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u00012\u008d\u0001\b\u0004\u0010@\u001a\u0086\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0004\u0012\u0002H\u00170/H\u0086\bø\u0001\u0000JÑ\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u00012\u008d\u0001\b\u0004\u0010@\u001a\u0086\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0004\u0012\u0002H\u00170/H\u0087\bø\u0001\u0000¢\u0006\u0002\bDJñ\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u0001\"\u0006\b\u0007\u00106\u0018\u00012¢\u0001\b\u0004\u0010@\u001a\u009b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0013\u0012\u0011H6¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(8\u0012\u0004\u0012\u0002H\u001703H\u0086\bø\u0001\u0000Jî\u0001\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u00012¢\u0001\b\u0004\u0010@\u001a\u009b\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(8\u0012\u0004\u0012\u0002H\u001703H\u0087\bø\u0001\u0000¢\u0006\u0002\bDJ\u008e\u0002\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u0001\"\u0006\b\u0007\u00106\u0018\u0001\"\u0006\b\b\u0010:\u0018\u00012·\u0001\b\u0004\u0010@\u001a°\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0013\u0012\u0011H6¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011H:¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(<\u0012\u0004\u0012\u0002H\u001707H\u0086\bø\u0001\u0000J\u008b\u0002\u0010>\u001a\u00020?\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u001d\u0018\u0001\"\u0006\b\u0002\u0010\"\u0018\u0001\"\u0006\b\u0003\u0010&\u0018\u0001\"\u0006\b\u0004\u0010*\u0018\u0001\"\u0006\b\u0005\u0010.\u0018\u0001\"\u0006\b\u0006\u00102\u0018\u0001\"\u0006\b\u0007\u00106\u0018\u00012·\u0001\b\u0004\u0010@\u001a°\u0001\u0012\u0013\u0012\u0011H\u001d¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\"¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H&¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\u0013\u0012\u0011H.¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(0\u0012\u0013\u0012\u0011H2¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(4\u0012\u0013\u0012\u0011H6¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(8\u0012\u0013\u0012\u00110C¢\u0006\f\b\u001f\u0012\b\b\u0002\u0012\u0004\b\b(<\u0012\u0004\u0012\u0002H\u001707H\u0087\bø\u0001\u0000¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020\u0010H\u0000¢\u0006\u0002\bFR\u001c\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006G"}, d2 = {"Lexpo/modules/kotlin/functions/AsyncFunctionBuilder;", "", "name", "", "converters", "Lexpo/modules/kotlin/types/TypeConverterProvider;", "<init>", "(Ljava/lang/String;Lexpo/modules/kotlin/types/TypeConverterProvider;)V", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "getConverters$annotations", "getConverters", "()Lexpo/modules/kotlin/types/TypeConverterProvider;", "asyncFunctionComponent", "Lexpo/modules/kotlin/functions/BaseAsyncFunctionComponent;", "getAsyncFunctionComponent$annotations", "getAsyncFunctionComponent", "()Lexpo/modules/kotlin/functions/BaseAsyncFunctionComponent;", "setAsyncFunctionComponent", "(Lexpo/modules/kotlin/functions/BaseAsyncFunctionComponent;)V", "SuspendBody", "R", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;)Lexpo/modules/kotlin/functions/BaseAsyncFunctionComponent;", "Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P0", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "p0", "(Lkotlin/jvm/functions/Function2;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P1", "Lkotlin/Function3;", "p1", "(Lkotlin/jvm/functions/Function3;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P2", "Lkotlin/Function4;", "p2", "(Lkotlin/jvm/functions/Function4;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P3", "Lkotlin/Function5;", "p3", "(Lkotlin/jvm/functions/Function5;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P4", "Lkotlin/Function6;", "p4", "(Lkotlin/jvm/functions/Function6;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P5", "Lkotlin/Function7;", "p5", "(Lkotlin/jvm/functions/Function7;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P6", "Lkotlin/Function8;", "p6", "(Lkotlin/jvm/functions/Function8;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "P7", "Lkotlin/Function9;", "p7", "(Lkotlin/jvm/functions/Function9;)Lexpo/modules/kotlin/functions/SuspendFunctionComponent;", "AsyncBody", "Lexpo/modules/kotlin/functions/AsyncFunctionComponent;", "body", "Lkotlin/Function0;", "AsyncBodyWithoutArgs", "Lexpo/modules/kotlin/Promise;", "AsyncFunctionWithPromise", "build", "build$expo_modules_core_debug", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AsyncFunctionBuilder {
    private BaseAsyncFunctionComponent asyncFunctionComponent;
    private final TypeConverterProvider converters;
    private final String name;

    public static /* synthetic */ void getAsyncFunctionComponent$annotations() {
    }

    public static /* synthetic */ void getConverters$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public AsyncFunctionBuilder(String name, TypeConverterProvider converters) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.converters = converters;
    }

    public /* synthetic */ AsyncFunctionBuilder(String str, TypeConverterProvider typeConverterProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : typeConverterProvider);
    }

    public final String getName() {
        return this.name;
    }

    public final TypeConverterProvider getConverters() {
        return this.converters;
    }

    public final BaseAsyncFunctionComponent getAsyncFunctionComponent() {
        return this.asyncFunctionComponent;
    }

    public final void setAsyncFunctionComponent(BaseAsyncFunctionComponent baseAsyncFunctionComponent) {
        this.asyncFunctionComponent = baseAsyncFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$1", f = "AsyncFunctionBuilder.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
    public static final class C01011 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01011(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super C01011> continuation) {
            super(3, continuation);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            return new C01011(this.$block, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$1 for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r3.label
                switch(r1) {
                    case 0: goto L16;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L11:
                kotlin.ResultKt.throwOnFailure(r4)
                r1 = r4
                goto L25
            L16:
                kotlin.ResultKt.throwOnFailure(r4)
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r3.$block
                r2 = 1
                r3.label = r2
                java.lang.Object r1 = r1.invoke(r3)
                if (r1 != r0) goto L25
                return r0
            L25:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.C01011.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$1 for r1v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r2) {
            /*
                r1 = this;
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super R>, java.lang.Object> r0 = r1.$block
                java.lang.Object r0 = r0.invoke(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.C01011.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R> BaseAsyncFunctionComponent SuspendBody(Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SuspendFunctionComponent it = new SuspendFunctionComponent(getName(), new AnyType[0], new C01011(block, null));
        setAsyncFunctionComponent(it);
        return it;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$3", f = "AsyncFunctionBuilder.kt", i = {0, 0}, l = {29}, m = "invokeSuspend", n = {"<destruct>", "p0"}, s = {"L$0", "L$1"})
    public static final class C01023 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function2<P0, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01023(Function2<? super P0, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super C01023> continuation) {
            super(3, continuation);
            this.$block = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            C01023 c01023 = new C01023(this.$block, continuation);
            c01023.L$0 = objArr;
            return c01023.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$3 for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                switch(r2) {
                    case 0: goto L1c;
                    case 1: goto L15;
                    default: goto Ld;
                }
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L15:
                java.lang.Object r1 = r5.L$1
                kotlin.ResultKt.throwOnFailure(r6)
                r3 = r6
                goto L3e
            L1c:
                kotlin.ResultKt.throwOnFailure(r6)
                r2 = 0
                r2 = r0[r2]
                r3 = r2
                r4 = 0
                kotlin.jvm.functions.Function2<P0, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r5.$block
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r5.L$1 = r4
                r4 = 1
                r5.label = r4
                java.lang.Object r3 = r3.invoke(r2, r5)
                if (r3 != r1) goto L3d
                return r1
            L3d:
                r1 = r2
            L3e:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.C01023.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$3 for r4v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = r4.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                r1 = 0
                r1 = r0[r1]
                r2 = r1
                r3 = 0
                kotlin.jvm.functions.Function2<P0, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r4.$block
                java.lang.Object r2 = r2.invoke(r1, r4)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.C01023.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.coroutines.Continuation] */
    public final /* synthetic */ <R, P0> SuspendFunctionComponent SuspendBody(Function2<? super P0, ? super Continuation<? super R>, ? extends Object> block) {
        KType kType;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$1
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new C01023(block, kType));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$5", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0}, l = {38}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1"}, s = {"L$0", "L$1", "L$2"})
    public static final class C01035 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function3<P0, P1, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01035(Function3<? super P0, ? super P1, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super C01035> continuation) {
            super(3, continuation);
            this.$block = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            C01035 c01035 = new C01035(this.$block, continuation);
            c01035.L$0 = objArr;
            return c01035.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$5 for r8v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                switch(r2) {
                    case 0: goto L1e;
                    case 1: goto L15;
                    default: goto Ld;
                }
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L15:
                java.lang.Object r1 = r8.L$2
                java.lang.Object r2 = r8.L$1
                kotlin.ResultKt.throwOnFailure(r9)
                r3 = r9
                goto L49
            L1e:
                kotlin.ResultKt.throwOnFailure(r9)
                r2 = 0
                r2 = r0[r2]
                r3 = 1
                r4 = r0[r3]
                r5 = r4
                r6 = r2
                r7 = 0
                kotlin.jvm.functions.Function3<P0, P1, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r8.$block
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r8.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r8.L$2 = r6
                r8.label = r3
                java.lang.Object r3 = r5.invoke(r2, r4, r8)
                if (r3 != r1) goto L48
                return r1
            L48:
                r1 = r4
            L49:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.C01035.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$5 for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                r1 = 0
                r1 = r0[r1]
                r2 = 1
                r2 = r0[r2]
                r3 = r2
                r4 = r1
                r5 = 0
                kotlin.jvm.functions.Function3<P0, P1, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r6.$block
                java.lang.Object r3 = r3.invoke(r1, r2, r6)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.C01035.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R, P0, P1> SuspendFunctionComponent SuspendBody(Function3<? super P0, ? super P1, ? super Continuation<? super R>, ? extends Object> block) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$2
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$3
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new C01035(block, null));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$7, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$7", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0, 0}, l = {47}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class AnonymousClass7 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function4<P0, P1, P2, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(Function4<? super P0, ? super P1, ? super P2, ? super Continuation<? super R>, ? extends Object> function4, Continuation<? super AnonymousClass7> continuation) {
            super(3, continuation);
            this.$block = function4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$block, continuation);
            anonymousClass7.L$0 = objArr;
            return anonymousClass7.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$7 for r10v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                switch(r2) {
                    case 0: goto L21;
                    case 1: goto L15;
                    default: goto Ld;
                }
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L15:
                java.lang.Object r1 = r10.L$3
                java.lang.Object r2 = r10.L$2
                java.lang.Object r3 = r10.L$1
                kotlin.ResultKt.throwOnFailure(r11)
                r4 = r3
                r3 = r11
                goto L5a
            L21:
                kotlin.ResultKt.throwOnFailure(r11)
                r2 = 0
                r3 = r0[r2]
                r2 = 1
                r4 = r0[r2]
                r5 = 2
                r5 = r0[r5]
                r6 = r5
                r7 = r3
                r8 = r4
                r9 = 0
                kotlin.jvm.functions.Function4<P0, P1, P2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r6 = r10.$block
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r10.L$0 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r10.L$1 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r10.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r10.L$3 = r7
                r10.label = r2
                java.lang.Object r2 = r6.invoke(r3, r4, r5, r10)
                if (r2 != r1) goto L55
                return r1
            L55:
                r1 = r3
                r3 = r2
                r2 = r4
                r4 = r1
                r1 = r5
            L5a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass7.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$7 for r8v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                r1 = 0
                r1 = r0[r1]
                r2 = 1
                r2 = r0[r2]
                r3 = 2
                r3 = r0[r3]
                r4 = r1
                r5 = r3
                r6 = r2
                r7 = 0
                kotlin.jvm.functions.Function4<P0, P1, P2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r8.$block
                java.lang.Object r4 = r4.invoke(r1, r2, r3, r8)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass7.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R, P0, P1, P2> SuspendFunctionComponent SuspendBody(Function4<? super P0, ? super P1, ? super P2, ? super Continuation<? super R>, ? extends Object> block) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$4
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$5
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$6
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass7(block, null));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$9, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$9", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0, 0, 0}, l = {56}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "p3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class AnonymousClass9 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function5<P0, P1, P2, P3, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass9(Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super Continuation<? super R>, ? extends Object> function5, Continuation<? super AnonymousClass9> continuation) {
            super(3, continuation);
            this.$block = function5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.$block, continuation);
            anonymousClass9.L$0 = objArr;
            return anonymousClass9.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$9 for r12v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r12.label
                switch(r2) {
                    case 0: goto L23;
                    case 1: goto L15;
                    default: goto Ld;
                }
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L15:
                java.lang.Object r1 = r12.L$4
                java.lang.Object r2 = r12.L$3
                java.lang.Object r3 = r12.L$2
                java.lang.Object r4 = r12.L$1
                kotlin.ResultKt.throwOnFailure(r13)
                r5 = r3
                r3 = r13
                goto L65
            L23:
                kotlin.ResultKt.throwOnFailure(r13)
                r2 = 0
                r4 = r0[r2]
                r2 = 1
                r5 = r0[r2]
                r3 = 2
                r6 = r0[r3]
                r3 = 3
                r7 = r0[r3]
                r3 = r7
                r8 = r5
                r9 = r6
                r10 = r4
                r11 = 0
                kotlin.jvm.functions.Function5<P0, P1, P2, P3, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r12.$block
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r12.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r12.L$1 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r12.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r12.L$3 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r12.L$4 = r8
                r12.label = r2
                r8 = r12
                java.lang.Object r2 = r3.invoke(r4, r5, r6, r7, r8)
                if (r2 != r1) goto L62
                return r1
            L62:
                r3 = r2
                r2 = r6
                r1 = r7
            L65:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass9.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$9 for r10v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                r1 = 0
                r1 = r0[r1]
                r3 = r1
                r1 = 1
                r4 = r0[r1]
                r1 = 2
                r5 = r0[r1]
                r1 = 3
                r6 = r0[r1]
                r1 = r4
                r2 = r5
                r7 = r6
                r8 = r3
                r9 = 0
                kotlin.jvm.functions.Function5<P0, P1, P2, P3, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r10.$block
                r7 = r10
                java.lang.Object r1 = r2.invoke(r3, r4, r5, r6, r7)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass9.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> SuspendFunctionComponent SuspendBody(Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super Continuation<? super R>, ? extends Object> block) {
        TypeConverterProvider converterProvider$iv;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$7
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$8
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$9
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$10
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass9(block, null));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$11, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$11", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0, 0, 0, 0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "p3", "p4"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    public static final class AnonymousClass11 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function6<P0, P1, P2, P3, P4, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass11(Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super Continuation<? super R>, ? extends Object> function6, Continuation<? super AnonymousClass11> continuation) {
            super(3, continuation);
            this.$block = function6;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(this.$block, continuation);
            anonymousClass11.L$0 = objArr;
            return anonymousClass11.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$11 for r14v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = r14.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r14.label
                switch(r2) {
                    case 0: goto L25;
                    case 1: goto L15;
                    default: goto Ld;
                }
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L15:
                java.lang.Object r1 = r14.L$5
                java.lang.Object r2 = r14.L$4
                java.lang.Object r3 = r14.L$3
                java.lang.Object r4 = r14.L$2
                java.lang.Object r5 = r14.L$1
                kotlin.ResultKt.throwOnFailure(r15)
                r6 = r3
                r3 = r15
                goto L74
            L25:
                kotlin.ResultKt.throwOnFailure(r15)
                r2 = 0
                r4 = r0[r2]
                r2 = 1
                r5 = r0[r2]
                r3 = 2
                r6 = r0[r3]
                r3 = 3
                r7 = r0[r3]
                r3 = 4
                r8 = r0[r3]
                r3 = r8
                r9 = r4
                r10 = r5
                r11 = r7
                r12 = r6
                r13 = 0
                kotlin.jvm.functions.Function6<P0, P1, P2, P3, P4, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r14.$block
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r14.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r14.L$1 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r14.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r14.L$3 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r14.L$4 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r14.L$5 = r9
                r14.label = r2
                r9 = r14
                java.lang.Object r2 = r3.invoke(r4, r5, r6, r7, r8, r9)
                if (r2 != r1) goto L6e
                return r1
            L6e:
                r1 = r5
                r5 = r4
                r4 = r1
                r3 = r2
                r2 = r7
                r1 = r8
            L74:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass11.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$11 for r12v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                r1 = 0
                r1 = r0[r1]
                r3 = r1
                r1 = 1
                r4 = r0[r1]
                r1 = 2
                r5 = r0[r1]
                r1 = 3
                r6 = r0[r1]
                r1 = 4
                r7 = r0[r1]
                r1 = r7
                r2 = r3
                r8 = r4
                r9 = r6
                r10 = r5
                r11 = 0
                kotlin.jvm.functions.Function6<P0, P1, P2, P3, P4, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r12.$block
                r8 = r12
                java.lang.Object r1 = r2.invoke(r3, r4, r5, r6, r7, r8)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass11.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> SuspendFunctionComponent SuspendBody(Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super Continuation<? super R>, ? extends Object> block) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$11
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$12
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$13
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$14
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$15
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass11(block, null));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$13, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$13", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {74}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "p3", "p4", "p5"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class AnonymousClass13 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function7<P0, P1, P2, P3, P4, P5, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass13(Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super Continuation<? super R>, ? extends Object> function7, Continuation<? super AnonymousClass13> continuation) {
            super(3, continuation);
            this.$block = function7;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            AnonymousClass13 anonymousClass13 = new AnonymousClass13(this.$block, continuation);
            anonymousClass13.L$0 = objArr;
            return anonymousClass13.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$13 for r18v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r7 = r18
                java.lang.Object r0 = r7.L$0
                r8 = r0
                java.lang.Object[] r8 = (java.lang.Object[]) r8
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                switch(r0) {
                    case 0: goto L2c;
                    case 1: goto L18;
                    default: goto L10;
                }
            L10:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L18:
                java.lang.Object r0 = r7.L$6
                java.lang.Object r1 = r7.L$5
                java.lang.Object r2 = r7.L$4
                java.lang.Object r3 = r7.L$3
                java.lang.Object r4 = r7.L$2
                java.lang.Object r5 = r7.L$1
                kotlin.ResultKt.throwOnFailure(r19)
                r6 = r5
                r5 = r1
                r1 = r19
                goto L8d
            L2c:
                kotlin.ResultKt.throwOnFailure(r19)
                r0 = 0
                r1 = r8[r0]
                r0 = 1
                r2 = r8[r0]
                r3 = 2
                r3 = r8[r3]
                r4 = 3
                r4 = r8[r4]
                r5 = 4
                r5 = r8[r5]
                r6 = r8
                r10 = 0
                r11 = 5
                r6 = r6[r11]
                r10 = r6
                r11 = r4
                r12 = r5
                r13 = r1
                r14 = r3
                r15 = r2
                r16 = 0
                kotlin.jvm.functions.Function7<P0, P1, P2, P3, P4, P5, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r10 = r7.$block
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r7.L$1 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r7.L$2 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r7.L$3 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r7.L$4 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r7.L$5 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r7.L$6 = r11
                r7.label = r0
                r0 = r10
                java.lang.Object r0 = r0.invoke(r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r9) goto L82
                return r9
            L82:
                r17 = r1
                r1 = r0
                r0 = r6
                r6 = r17
                r17 = r4
                r4 = r2
                r2 = r17
            L8d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass13.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$13 for r14v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = r14.L$0
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                r1 = 0
                r1 = r0[r1]
                r3 = r1
                r1 = 1
                r4 = r0[r1]
                r1 = 2
                r5 = r0[r1]
                r1 = 3
                r6 = r0[r1]
                r1 = 4
                r7 = r0[r1]
                r1 = r0
                r2 = 0
                r8 = 5
                r8 = r1[r8]
                r1 = r8
                r2 = r6
                r9 = r7
                r10 = r3
                r11 = r5
                r12 = r4
                r13 = 0
                kotlin.jvm.functions.Function7<P0, P1, P2, P3, P4, P5, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r14.$block
                r9 = r14
                java.lang.Object r1 = r2.invoke(r3, r4, r5, r6, r7, r8, r9)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass13.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0320  */
    /* JADX WARN: Code duplicated, block: B:109:0x0328  */
    /* JADX WARN: Code duplicated, block: B:114:0x0368  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:31:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x017f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x020e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0216  */
    /* JADX WARN: Code duplicated, block: B:77:0x0256  */
    /* JADX WARN: Code duplicated, block: B:89:0x029b  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e5  */
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> SuspendFunctionComponent SuspendBody(Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super Continuation<? super R>, ? extends Object> block) {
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
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$16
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
                                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                                MagicApiIntrinsics.voidMagicApiCall(obj);
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                                Intrinsics.needClassReification();
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$17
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$18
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$19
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$20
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$21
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
                    SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass13(block, null));
                    SuspendFunctionComponent it = suspendFunctionComponent;
                    setAsyncFunctionComponent(it);
                    return suspendFunctionComponent;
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$17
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$18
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError9 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv9 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError9);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$19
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError10 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv10 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError10);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$20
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError11 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv11 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError11);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$21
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
        SuspendFunctionComponent suspendFunctionComponent2 = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass13(block, null));
        SuspendFunctionComponent it2 = suspendFunctionComponent2;
        setAsyncFunctionComponent(it2);
        return suspendFunctionComponent2;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$15, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$15", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {83}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "p3", "p4", "p5", "p6"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    public static final class AnonymousClass15 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function8<P0, P1, P2, P3, P4, P5, P6, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass15(Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super Continuation<? super R>, ? extends Object> function8, Continuation<? super AnonymousClass15> continuation) {
            super(3, continuation);
            this.$block = function8;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            AnonymousClass15 anonymousClass15 = new AnonymousClass15(this.$block, continuation);
            anonymousClass15.L$0 = objArr;
            return anonymousClass15.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$15 for r20v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                r20 = this;
                r8 = r20
                java.lang.Object r0 = r8.L$0
                r9 = r0
                java.lang.Object[] r9 = (java.lang.Object[]) r9
                java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                switch(r0) {
                    case 0: goto L2f;
                    case 1: goto L18;
                    default: goto L10;
                }
            L10:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L18:
                java.lang.Object r0 = r8.L$7
                java.lang.Object r1 = r8.L$6
                java.lang.Object r2 = r8.L$5
                java.lang.Object r3 = r8.L$4
                java.lang.Object r4 = r8.L$3
                java.lang.Object r5 = r8.L$2
                java.lang.Object r6 = r8.L$1
                kotlin.ResultKt.throwOnFailure(r21)
                r7 = r6
                r6 = r1
                r1 = r21
                goto La3
            L2f:
                kotlin.ResultKt.throwOnFailure(r21)
                r0 = 0
                r1 = r9[r0]
                r0 = 1
                r2 = r9[r0]
                r3 = 2
                r3 = r9[r3]
                r4 = 3
                r4 = r9[r4]
                r5 = 4
                r5 = r9[r5]
                r6 = r9
                r7 = 0
                r11 = 5
                r6 = r6[r11]
                r7 = r9
                r11 = 0
                r12 = 6
                r7 = r7[r12]
                r11 = r7
                r12 = r6
                r13 = r5
                r14 = r3
                r15 = r4
                r16 = r2
                r17 = r1
                r18 = 0
                kotlin.jvm.functions.Function8<P0, P1, P2, P3, P4, P5, P6, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r11 = r8.$block
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r8.L$0 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r8.L$1 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r8.L$2 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r8.L$3 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r8.L$4 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r8.L$5 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r8.L$6 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r8.L$7 = r12
                r8.label = r0
                r0 = r11
                java.lang.Object r0 = r0.invoke(r1, r2, r3, r4, r5, r6, r7, r8)
                if (r0 != r10) goto L93
                return r10
            L93:
                r19 = r1
                r1 = r0
                r0 = r7
                r7 = r19
                r19 = r5
                r5 = r2
                r2 = r19
                r19 = r4
                r4 = r3
                r3 = r19
            La3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass15.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$15 for r17v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r18) {
            /*
                r17 = this;
                r8 = r17
                java.lang.Object r0 = r8.L$0
                r9 = r0
                java.lang.Object[] r9 = (java.lang.Object[]) r9
                r0 = 0
                r1 = r9[r0]
                r0 = 1
                r2 = r9[r0]
                r0 = 2
                r3 = r9[r0]
                r0 = 3
                r4 = r9[r0]
                r0 = 4
                r5 = r9[r0]
                r0 = r9
                r6 = 0
                r7 = 5
                r7 = r0[r7]
                r6 = r7
                r0 = r9
                r7 = 0
                r10 = 6
                r10 = r0[r10]
                r7 = r10
                r0 = r6
                r10 = r5
                r11 = r3
                r12 = r4
                r13 = r2
                r14 = r1
                r15 = r7
                r16 = 0
                kotlin.jvm.functions.Function8<P0, P1, P2, P3, P4, P5, P6, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r0 = r8.$block
                java.lang.Object r0 = r0.invoke(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass15.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> SuspendFunctionComponent SuspendBody(Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super Continuation<? super R>, ? extends Object> block) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Object objM752constructorimpl7;
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$22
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$23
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$24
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$25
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$26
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$27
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$28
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass15(block, null));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$17, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncFunctionBuilder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", ""}, k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$17", f = "AsyncFunctionBuilder.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {92}, m = "invokeSuspend", n = {"<destruct>", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    public static final class AnonymousClass17 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
        final /* synthetic */ Function9<P0, P1, P2, P3, P4, P5, P6, P7, Continuation<? super R>, Object> $block;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass17(Function9<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? super Continuation<? super R>, ? extends Object> function9, Continuation<? super AnonymousClass17> continuation) {
            super(3, continuation);
            this.$block = function9;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
            AnonymousClass17 anonymousClass17 = new AnonymousClass17(this.$block, continuation);
            anonymousClass17.L$0 = objArr;
            return anonymousClass17.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$17 for r22v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                r22 = this;
                r9 = r22
                java.lang.Object r0 = r9.L$0
                r10 = r0
                java.lang.Object[] r10 = (java.lang.Object[]) r10
                java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                switch(r0) {
                    case 0: goto L31;
                    case 1: goto L18;
                    default: goto L10;
                }
            L10:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L18:
                java.lang.Object r0 = r9.L$8
                java.lang.Object r1 = r9.L$7
                java.lang.Object r2 = r9.L$6
                java.lang.Object r3 = r9.L$5
                java.lang.Object r4 = r9.L$4
                java.lang.Object r5 = r9.L$3
                java.lang.Object r6 = r9.L$2
                java.lang.Object r7 = r9.L$1
                kotlin.ResultKt.throwOnFailure(r23)
                r8 = r7
                r7 = r1
                r1 = r23
                goto Lb3
            L31:
                kotlin.ResultKt.throwOnFailure(r23)
                r0 = 0
                r1 = r10[r0]
                r0 = 1
                r2 = r10[r0]
                r3 = 2
                r3 = r10[r3]
                r4 = 3
                r4 = r10[r4]
                r5 = 4
                r5 = r10[r5]
                r6 = r10
                r7 = 0
                r8 = 5
                r6 = r6[r8]
                r7 = r10
                r8 = 0
                r12 = 6
                r7 = r7[r12]
                r8 = r10
                r12 = 0
                r13 = 7
                r8 = r8[r13]
                r12 = r8
                r13 = r5
                r14 = r4
                r15 = r2
                r16 = r3
                r17 = r1
                r18 = r6
                r19 = r7
                r20 = 0
                kotlin.jvm.functions.Function9<P0, P1, P2, P3, P4, P5, P6, P7, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r12 = r9.$block
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r9.L$0 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r9.L$1 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r9.L$2 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r9.L$3 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r9.L$4 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r9.L$5 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r9.L$6 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r9.L$7 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r9.L$8 = r13
                r9.label = r0
                r0 = r12
                java.lang.Object r0 = r0.invoke(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r11) goto La3
                return r11
            La3:
                r21 = r1
                r1 = r0
                r0 = r8
                r8 = r21
                r21 = r6
                r6 = r2
                r2 = r21
                r21 = r5
                r5 = r3
                r3 = r21
            Lb3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass17.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$17 for r19v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r20) {
            /*
                r19 = this;
                r9 = r19
                java.lang.Object r0 = r9.L$0
                r10 = r0
                java.lang.Object[] r10 = (java.lang.Object[]) r10
                r0 = 0
                r1 = r10[r0]
                r0 = 1
                r2 = r10[r0]
                r0 = 2
                r3 = r10[r0]
                r0 = 3
                r4 = r10[r0]
                r0 = 4
                r5 = r10[r0]
                r0 = r10
                r6 = 0
                r7 = 5
                r7 = r0[r7]
                r6 = r7
                r0 = r10
                r7 = 0
                r8 = 6
                r8 = r0[r8]
                r7 = r8
                r0 = r10
                r8 = 0
                r11 = 7
                r11 = r0[r11]
                r8 = r11
                r0 = r5
                r11 = r4
                r12 = r2
                r13 = r3
                r14 = r1
                r15 = r6
                r16 = r7
                r17 = r8
                r18 = 0
                kotlin.jvm.functions.Function9<P0, P1, P2, P3, P4, P5, P6, P7, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r0 = r9.$block
                java.lang.Object r0 = r0.invoke(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.functions.AsyncFunctionBuilder.AnonymousClass17.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> SuspendFunctionComponent SuspendBody(Function9<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? super Continuation<? super R>, ? extends Object> block) {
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
        Intrinsics.checkNotNullParameter(block, "block");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$29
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$30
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$31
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$32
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$33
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$34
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$35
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$SuspendBody$$inlined$toArgsArray$default$36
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
        SuspendFunctionComponent suspendFunctionComponent = new SuspendFunctionComponent(name, anyTypeArr, new AnonymousClass17(block, null));
        SuspendFunctionComponent it = suspendFunctionComponent;
        setAsyncFunctionComponent(it);
        return suspendFunctionComponent;
    }

    public final AsyncFunctionComponent AsyncBodyWithoutArgs(final Function0<? extends Object> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
        AnyType[] desiredArgsTypes$iv = new AnyType[0];
        AsyncFunctionComponent it = new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, new Function1<Object[], Object>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return body.invoke();
            }
        });
        setAsyncFunctionComponent(it);
        return it;
    }

    public final /* synthetic */ <R> AsyncFunctionComponent AsyncBody(final Function0<? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
        AnyType[] desiredArgsTypes$iv = new AnyType[0];
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.3
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return body.invoke();
            }
        };
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> AsyncFunctionComponent AsyncBody(final Function1<? super P0, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.reifiedOperationMarker(4, "P0");
        if (Object.class == Promise.class) {
            Intrinsics.needClassReification();
            asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(getName(), new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.5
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
            String name$iv = getName();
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$1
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
            Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.6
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
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
            } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
            } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
            } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
            }
            asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent;
        }
        AsyncFunctionComponent it = asyncFunctionWithPromiseComponent;
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1> AsyncFunctionComponent AsyncBody(final Function2<? super P0, ? super P1, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$2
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$3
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.8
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
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0> AsyncFunctionComponent AsyncFunctionWithPromise(final Function2<? super P0, ? super Promise, ? extends R> body) {
        KType kType;
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$4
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.10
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
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> AsyncFunctionComponent AsyncBody(final Function3<? super P0, ? super P1, ? super P2, ? extends R> body) {
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$5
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$6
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$7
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.12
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
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1> AsyncFunctionComponent AsyncFunctionWithPromise(final Function3<? super P0, ? super P1, ? super Promise, ? extends R> body) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$8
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$9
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.14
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
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> AsyncFunctionComponent AsyncBody(final Function4<? super P0, ? super P1, ? super P2, ? super P3, ? extends R> body) {
        String str;
        Object objM752constructorimpl;
        AnyType anyType;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
        TypeConverterProvider converterProvider$iv = getConverters();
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
            str = name;
            anyType = cachedAnyType$iv$iv;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.reifiedOperationMarker(6, "P0");
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P0");
                        return null;
                    }
                };
                str = name;
                try {
                    objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                str = name;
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$11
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$12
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        Intrinsics.reifiedOperationMarker(6, "P3");
                        return null;
                    }
                };
                objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv4, kTypeProvider$iv$iv$iv$iv4));
            } catch (Throwable th8) {
                Result.Companion companion8 = Result.INSTANCE;
                objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th8));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                objM752constructorimpl2 = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv4 = (TypeDescriptor) objM752constructorimpl2;
            if (typeDescriptor$iv$iv$iv4 == null) {
                Intrinsics.reifiedOperationMarker(6, "P3");
                typeDescriptor$iv$iv$iv4 = TypeDescriptorKt.toTypeDescriptor(null);
            }
            cachedAnyType$iv$iv4 = new AnyType(typeDescriptor$iv$iv$iv4, converterProvider$iv);
        }
        desiredArgsTypes$iv[3] = cachedAnyType$iv$iv4;
        Intrinsics.needClassReification();
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.16
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function1
            public final R invoke(Object[] objArr) {
                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                return body.invoke((P0) objArr[0], (P1) objArr[1], (P2) objArr[2], (P3) objArr[3]);
            }
        };
        String name$iv = str;
        Intrinsics.reifiedOperationMarker(3, "R");
        Intrinsics.reifiedOperationMarker(4, "R");
        if (Intrinsics.areEqual(Object.class, Integer.TYPE)) {
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2> AsyncFunctionComponent AsyncFunctionWithPromise(final Function4<? super P0, ? super P1, ? super P2, ? super Promise, ? extends R> body) {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$14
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$15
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$16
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.18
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
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> AsyncFunctionComponent AsyncBody(final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$17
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$18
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$19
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$20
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$21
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.20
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
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3> AsyncFunctionComponent AsyncFunctionWithPromise(final Function5<? super P0, ? super P1, ? super P2, ? super P3, ? super Promise, ? extends R> body) {
        TypeConverterProvider converterProvider$iv;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$22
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$23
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$24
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$25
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.22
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
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> AsyncFunctionComponent AsyncBody(final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Object objM752constructorimpl6;
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$26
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$27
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$28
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$29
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$30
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$31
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.24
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
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4> AsyncFunctionComponent AsyncFunctionWithPromise(final Function6<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super Promise, ? extends R> body) {
        Object obj;
        Object objM752constructorimpl;
        AnyType anyType;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        Object objM752constructorimpl4;
        Object objM752constructorimpl5;
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$32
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$33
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$34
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$35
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$36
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.26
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
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> AsyncFunctionComponent AsyncBody(final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? extends R> body) {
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
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$37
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$38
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$39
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$40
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$41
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$42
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$43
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.28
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
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0320  */
    /* JADX WARN: Code duplicated, block: B:109:0x0328  */
    /* JADX WARN: Code duplicated, block: B:114:0x0368  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:31:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x017f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x020e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0216  */
    /* JADX WARN: Code duplicated, block: B:77:0x0256  */
    /* JADX WARN: Code duplicated, block: B:89:0x029b  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e5  */
    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5> AsyncFunctionComponent AsyncFunctionWithPromise(final Function7<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super Promise, ? extends R> body) {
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
        Intrinsics.checkNotNullParameter(body, "body");
        String name = getName();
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$44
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
                                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                                MagicApiIntrinsics.voidMagicApiCall(obj);
                                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                                Intrinsics.needClassReification();
                                Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$45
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$46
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$47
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$48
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
                            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                            MagicApiIntrinsics.voidMagicApiCall(obj);
                            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                            Intrinsics.needClassReification();
                            Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$49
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
                    AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.30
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
                    setAsyncFunctionComponent(it);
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$45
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$46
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError9 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv9 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError9);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv9 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$47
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError10 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv10 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError10);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv10 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$48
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
            PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError11 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
            MagicApiIntrinsics.voidMagicApiCall(obj);
            RawTypeDescriptor typeDescriptor$iv$iv$iv$iv11 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError11);
            Intrinsics.needClassReification();
            Function0 kTypeProvider$iv$iv$iv$iv11 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$49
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.30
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
        setAsyncFunctionComponent(it2);
        return asyncFunctionWithPromiseComponent2;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6, P7> AsyncFunctionComponent AsyncBody(final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super P7, ? extends R> body) {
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
        Intrinsics.checkNotNullParameter(body, "body");
        String name$iv = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$50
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$51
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$52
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$53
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$54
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$55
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$56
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError8 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv8 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError8);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv8 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$57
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
        Function1<Object[], R> function1 = new Function1<Object[], R>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.32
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
            stringAsyncFunctionComponent = new IntAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
            stringAsyncFunctionComponent = new BoolAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
            stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
            stringAsyncFunctionComponent = new FloatAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        } else {
            stringAsyncFunctionComponent = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1) : new UntypedAsyncFunctionComponent(name$iv, desiredArgsTypes$iv, function1);
        }
        AsyncFunctionComponent it = stringAsyncFunctionComponent;
        setAsyncFunctionComponent(it);
        return stringAsyncFunctionComponent;
    }

    public final /* synthetic */ <R, P0, P1, P2, P3, P4, P5, P6> AsyncFunctionComponent AsyncFunctionWithPromise(final Function8<? super P0, ? super P1, ? super P2, ? super P3, ? super P4, ? super P5, ? super P6, ? super Promise, ? extends R> body) {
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
        String name = getName();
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall("io.github.expo.pika.typeDescriptorOf");
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$58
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError2 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv2 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError2);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$59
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
                    PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError3 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                    MagicApiIntrinsics.voidMagicApiCall(obj);
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv3 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError3);
                    Intrinsics.needClassReification();
                    Function0 kTypeProvider$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$60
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError4 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv4 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError4);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv4 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$61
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError5 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv5 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError5);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv5 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$62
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError6 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv6 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError6);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv6 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$63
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
                PTypeDescriptor pTypeDescriptorThrowNonReifiedTypeDescriptorError7 = TypeDescriptorOfKt.throwNonReifiedTypeDescriptorError();
                MagicApiIntrinsics.voidMagicApiCall(obj);
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv7 = expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt.toRawTypeDescriptor(pTypeDescriptorThrowNonReifiedTypeDescriptorError7);
                Intrinsics.needClassReification();
                Function0 kTypeProvider$iv$iv$iv$iv7 = new Function0<KType>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder$AsyncBody$$inlined$toArgsArray$default$64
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
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent(name, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.kotlin.functions.AsyncFunctionBuilder.AsyncBody.34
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
        setAsyncFunctionComponent(it);
        return asyncFunctionWithPromiseComponent;
    }

    public final BaseAsyncFunctionComponent build$expo_modules_core_debug() {
        BaseAsyncFunctionComponent baseAsyncFunctionComponent = this.asyncFunctionComponent;
        if (baseAsyncFunctionComponent != null) {
            return baseAsyncFunctionComponent;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
