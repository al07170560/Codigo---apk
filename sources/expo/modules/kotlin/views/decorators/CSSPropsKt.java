package expo.modules.kotlin.views.decorators;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.BoxShadow;
import com.facebook.react.uimanager.style.LogicalEdge;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import expo.modules.kotlin.views.ConcreteViewProp;
import expo.modules.kotlin.views.ViewDefinitionBuilder;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: CSSProps.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042O\b\u0004\u0010\u0005\u001aI\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\bø\u0001\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0002\u001as\u0010\u000e\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042O\b\u0004\u0010\u0005\u001aI\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\bø\u0001\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0002\u001as\u0010\u0011\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042O\b\u0004\u0010\u0005\u001aI\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\bø\u0001\u0000\u001a\u001c\u0010\u0011\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0002\u001a^\u0010\u0016\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042:\b\u0004\u0010\u0005\u001a4\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u0017H\u0086\bø\u0001\u0000\u001a\u001c\u0010\u0016\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0002\u001a^\u0010\u001a\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042:\b\u0004\u0010\u0005\u001a4\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u0017H\u0086\bø\u0001\u0000\u001a\u001c\u0010\u001a\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0002\u001ab\u0010\u001b\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042>\b\u0004\u0010\u0005\u001a8\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u0017H\u0086\bø\u0001\u0000\u001a\u001c\u0010\u001b\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0002\u001a\u001c\u0010\u001f\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"UseBorderColorProps", "", "T", "Landroid/view/View;", "Lexpo/modules/kotlin/views/ViewDefinitionBuilder;", "body", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "view", "Lcom/facebook/react/uimanager/style/LogicalEdge;", "edge", "", "color", "UseBorderWidthProps", "", ViewProps.WIDTH, "UseBorderRadiusProps", "Lcom/facebook/react/uimanager/style/BorderRadiusProp;", "border", "Lcom/facebook/react/uimanager/LengthPercentage;", "radius", "UseBorderStyleProp", "Lkotlin/Function2;", "Lcom/facebook/react/uimanager/style/BorderStyle;", "style", "UseBackgroundProp", "UseBoxShadowProp", "", "Lcom/facebook/react/uimanager/style/BoxShadow;", "shadow", "UseCSSProps", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CSSPropsKt {
    public static final /* synthetic */ <T extends View> void UseBorderColorProps(ViewDefinitionBuilder<T> viewDefinitionBuilder, final Function3<? super T, ? super LogicalEdge, ? super Integer, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        int i = 0;
        boolean z = true;
        Pair[] props$iv = {TuplesKt.to(ViewProps.BORDER_COLOR, 8), TuplesKt.to(ViewProps.BORDER_LEFT_COLOR, 0), TuplesKt.to(ViewProps.BORDER_RIGHT_COLOR, 2), TuplesKt.to(ViewProps.BORDER_TOP_COLOR, 1), TuplesKt.to(ViewProps.BORDER_BOTTOM_COLOR, 3), TuplesKt.to(ViewProps.BORDER_START_COLOR, 4), TuplesKt.to(ViewProps.BORDER_END_COLOR, 5), TuplesKt.to(ViewProps.BORDER_BLOCK_COLOR, 9), TuplesKt.to(ViewProps.BORDER_BLOCK_END_COLOR, 10), TuplesKt.to(ViewProps.BORDER_BLOCK_START_COLOR, 11)};
        Intrinsics.needClassReification();
        final Function3 body$iv = new Function3<T, Integer, Integer, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt.UseBorderColorProps.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Object p1, Integer num, Integer num2) {
                invoke((View) p1, num.intValue(), num2);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;ILjava/lang/Integer;)V */
            public final void invoke(View view, int spacing, Integer color) {
                Intrinsics.checkNotNullParameter(view, "view");
                body.invoke(view, LogicalEdge.INSTANCE.fromSpacingType(spacing), color);
            }
        };
        int length = props$iv.length;
        while (i < length) {
            Pair pair = props$iv[i];
            String name$iv = (String) pair.component1();
            final Object value$iv = pair.component2();
            Intrinsics.needClassReification();
            Function2 body$iv$iv = new Function2<T, Integer, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderColorProps$$inlined$PropGroup$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object p1, Integer num) {
                    invoke((View) p1, (Object) num);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;Ljava/lang/Integer;)V */
                public final void invoke(View view, Object prop) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    body$iv.invoke(view, value$iv, prop);
                }
            };
            boolean z2 = z;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Integer.class), Boolean.valueOf(z2));
            AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE);
                    Function0 kTypeProvider$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderColorProps$$inlined$PropGroup$2.INSTANCE;
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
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
                TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv == null) {
                    typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
                }
                cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, null);
            }
            ConcreteViewProp $this$Prop_u24lambda_u243$iv$iv = new ConcreteViewProp(name$iv, cachedAnyType$iv$iv$iv, body$iv$iv);
            viewDefinitionBuilder.getProps().put(name$iv, $this$Prop_u24lambda_u243$iv$iv);
            i++;
            z = z2;
        }
    }

    private static final <T extends View> void UseBorderColorProps(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Object objM752constructorimpl;
        ViewDefinitionBuilder<T> viewDefinitionBuilder2 = viewDefinitionBuilder;
        int $i$f$UseBorderColorProps = 0;
        int i = 0;
        boolean z = true;
        Pair[] props$iv$iv = {TuplesKt.to(ViewProps.BORDER_COLOR, 8), TuplesKt.to(ViewProps.BORDER_LEFT_COLOR, 0), TuplesKt.to(ViewProps.BORDER_RIGHT_COLOR, 2), TuplesKt.to(ViewProps.BORDER_TOP_COLOR, 1), TuplesKt.to(ViewProps.BORDER_BOTTOM_COLOR, 3), TuplesKt.to(ViewProps.BORDER_START_COLOR, 4), TuplesKt.to(ViewProps.BORDER_END_COLOR, 5), TuplesKt.to(ViewProps.BORDER_BLOCK_COLOR, 9), TuplesKt.to(ViewProps.BORDER_BLOCK_END_COLOR, 10), TuplesKt.to(ViewProps.BORDER_BLOCK_START_COLOR, 11)};
        final Function3<View, Integer, Integer, Unit> function3 = new Function3<View, Integer, Integer, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderColorProps$$inlined$UseBorderColorProps$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, Integer num2) {
                invoke(view, num.intValue(), num2);
                return Unit.INSTANCE;
            }

            public final void invoke(View view, int spacing, Integer color) {
                Intrinsics.checkNotNullParameter(view, "view");
                LogicalEdge edge = LogicalEdge.INSTANCE.fromSpacingType(spacing);
                BackgroundStyleApplicator.setBorderColor(view, edge, color);
            }
        };
        int length = props$iv$iv.length;
        while (i < length) {
            Pair pair = props$iv$iv[i];
            String name$iv$iv = (String) pair.component1();
            final Object value$iv$iv = pair.component2();
            Function2<View, Integer, Unit> function2 = new Function2<View, Integer, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderColorProps$$inlined$UseBorderColorProps$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num) {
                    invoke(view, num);
                    return Unit.INSTANCE;
                }

                public final void invoke(View view, Integer num) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    function3.invoke(view, value$iv$iv, num);
                }
            };
            boolean z2 = z;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            ViewDefinitionBuilder<T> viewDefinitionBuilder3 = viewDefinitionBuilder2;
            int $i$f$UseBorderColorProps2 = $i$f$UseBorderColorProps;
            Pair key$iv$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Integer.class), Boolean.valueOf(z2));
            AnyType cachedAnyType$iv$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE);
                    Function0 kTypeProvider$iv$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderColorProps$$inlined$PropGroup$2.INSTANCE;
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv$iv));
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
                TypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv$iv == null) {
                    typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
                }
                cachedAnyType$iv$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv$iv, null);
            }
            ConcreteViewProp $this$Prop_u24lambda_u243$iv$iv$iv = new ConcreteViewProp(name$iv$iv, cachedAnyType$iv$iv$iv$iv, function2);
            viewDefinitionBuilder2.getProps().put(name$iv$iv, $this$Prop_u24lambda_u243$iv$iv$iv);
            i++;
            z = z2;
            $i$f$UseBorderColorProps = $i$f$UseBorderColorProps2;
            viewDefinitionBuilder2 = viewDefinitionBuilder3;
        }
    }

    public static final /* synthetic */ <T extends View> void UseBorderWidthProps(ViewDefinitionBuilder<T> viewDefinitionBuilder, final Function3<? super T, ? super LogicalEdge, ? super Float, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        int i = 0;
        boolean z = true;
        String[] props$iv = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH, ViewProps.BORDER_START_WIDTH, ViewProps.BORDER_END_WIDTH};
        Intrinsics.needClassReification();
        final Function3 body$iv = new Function3<T, Integer, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt.UseBorderWidthProps.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Object p1, Integer num, Float f) {
                invoke((View) p1, num.intValue(), f);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;ILjava/lang/Float;)V */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final void invoke(View view, int i2, Float f) {
                Intrinsics.checkNotNullParameter(view, "view");
                body.invoke((T) view, LogicalEdge.getEntries().get(i2), f);
            }
        };
        int index$iv$iv = 0;
        int length = props$iv.length;
        while (i < length) {
            String str = props$iv[i];
            int index$iv$iv2 = index$iv$iv + 1;
            final int index$iv = index$iv$iv;
            Intrinsics.needClassReification();
            Function2 body$iv$iv = new Function2<T, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderWidthProps$$inlined$PropGroup$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object p1, Float f) {
                    invoke((View) p1, (Object) f);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;Ljava/lang/Float;)V */
                public final void invoke(View view, Object prop) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    body$iv.invoke(view, Integer.valueOf(index$iv), prop);
                }
            };
            boolean z2 = z;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Float.class), Boolean.valueOf(z2));
            AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.FLOAT_NULLABLE);
                    Function0 kTypeProvider$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderWidthProps$$inlined$PropGroup$2.INSTANCE;
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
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
                TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv == null) {
                    typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float.class));
                }
                cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, null);
            }
            ConcreteViewProp $this$Prop_u24lambda_u243$iv$iv = new ConcreteViewProp(str, cachedAnyType$iv$iv$iv, body$iv$iv);
            viewDefinitionBuilder.getProps().put(str, $this$Prop_u24lambda_u243$iv$iv);
            i++;
            index$iv$iv = index$iv$iv2;
            z = z2;
        }
    }

    private static final <T extends View> void UseBorderWidthProps(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Object objM752constructorimpl;
        ViewDefinitionBuilder<T> viewDefinitionBuilder2 = viewDefinitionBuilder;
        int $i$f$UseBorderWidthProps = 0;
        int i = 0;
        boolean z = true;
        String[] props$iv$iv = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH, ViewProps.BORDER_START_WIDTH, ViewProps.BORDER_END_WIDTH};
        final Function3<View, Integer, Float, Unit> function3 = new Function3<View, Integer, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderWidthProps$$inlined$UseBorderWidthProps$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, Float f) {
                invoke(view, num.intValue(), f);
                return Unit.INSTANCE;
            }

            public final void invoke(View view, int index, Float width) {
                Intrinsics.checkNotNullParameter(view, "view");
                LogicalEdge edge = LogicalEdge.getEntries().get(index);
                BackgroundStyleApplicator.setBorderWidth(view, edge, width);
            }
        };
        int index$iv$iv$iv = 0;
        int length = props$iv$iv.length;
        while (i < length) {
            String str = props$iv$iv[i];
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            final int index$iv$iv = index$iv$iv$iv;
            Function2<View, Float, Unit> function2 = new Function2<View, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderWidthProps$$inlined$UseBorderWidthProps$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(View view, Float f) {
                    invoke(view, f);
                    return Unit.INSTANCE;
                }

                public final void invoke(View view, Float f) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    function3.invoke(view, Integer.valueOf(index$iv$iv), f);
                }
            };
            boolean z2 = z;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            ViewDefinitionBuilder<T> viewDefinitionBuilder3 = viewDefinitionBuilder2;
            int $i$f$UseBorderWidthProps2 = $i$f$UseBorderWidthProps;
            Pair key$iv$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Float.class), Boolean.valueOf(z2));
            AnyType cachedAnyType$iv$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.FLOAT_NULLABLE);
                    Function0 kTypeProvider$iv$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderWidthProps$$inlined$PropGroup$2.INSTANCE;
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv$iv));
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
                TypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv$iv == null) {
                    typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float.class));
                }
                cachedAnyType$iv$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv$iv, null);
            }
            ConcreteViewProp $this$Prop_u24lambda_u243$iv$iv$iv = new ConcreteViewProp(str, cachedAnyType$iv$iv$iv$iv, function2);
            viewDefinitionBuilder2.getProps().put(str, $this$Prop_u24lambda_u243$iv$iv$iv);
            i++;
            index$iv$iv$iv = index$iv$iv$iv2;
            z = z2;
            $i$f$UseBorderWidthProps = $i$f$UseBorderWidthProps2;
            viewDefinitionBuilder2 = viewDefinitionBuilder3;
        }
    }

    public static final /* synthetic */ <T extends View> void UseBorderRadiusProps(ViewDefinitionBuilder<T> viewDefinitionBuilder, final Function3<? super T, ? super BorderRadiusProp, ? super LengthPercentage, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        int i = 0;
        boolean z = true;
        String[] props$iv = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS, ViewProps.BORDER_TOP_START_RADIUS, ViewProps.BORDER_TOP_END_RADIUS, ViewProps.BORDER_BOTTOM_START_RADIUS, ViewProps.BORDER_BOTTOM_END_RADIUS, ViewProps.BORDER_END_END_RADIUS, ViewProps.BORDER_END_START_RADIUS, ViewProps.BORDER_START_END_RADIUS, ViewProps.BORDER_START_START_RADIUS};
        Intrinsics.needClassReification();
        final Function3 body$iv = new Function3<T, Integer, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt.UseBorderRadiusProps.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Object p1, Integer num, Float f) {
                invoke((View) p1, num.intValue(), f);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;ILjava/lang/Float;)V */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final void invoke(View view, int i2, Float f) {
                Intrinsics.checkNotNullParameter(view, "view");
                body.invoke((T) view, BorderRadiusProp.getEntries().get(i2), f != null ? new LengthPercentage(f.floatValue(), LengthPercentageType.POINT) : null);
            }
        };
        int index$iv$iv = 0;
        int length = props$iv.length;
        while (i < length) {
            String str = props$iv[i];
            int index$iv$iv2 = index$iv$iv + 1;
            final int index$iv = index$iv$iv;
            Intrinsics.needClassReification();
            Function2 body$iv$iv = new Function2<T, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderRadiusProps$$inlined$PropGroup$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object p1, Float f) {
                    invoke((View) p1, (Object) f);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;Ljava/lang/Float;)V */
                public final void invoke(View view, Object prop) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    body$iv.invoke(view, Integer.valueOf(index$iv), prop);
                }
            };
            boolean z2 = z;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Float.class), Boolean.valueOf(z2));
            AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.FLOAT_NULLABLE);
                    Function0 kTypeProvider$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderRadiusProps$$inlined$PropGroup$2.INSTANCE;
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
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
                TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv == null) {
                    typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float.class));
                }
                cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, null);
            }
            ConcreteViewProp $this$Prop_u24lambda_u243$iv$iv = new ConcreteViewProp(str, cachedAnyType$iv$iv$iv, body$iv$iv);
            viewDefinitionBuilder.getProps().put(str, $this$Prop_u24lambda_u243$iv$iv);
            i++;
            index$iv$iv = index$iv$iv2;
            z = z2;
        }
    }

    private static final <T extends View> void UseBorderRadiusProps(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Object objM752constructorimpl;
        ViewDefinitionBuilder<T> viewDefinitionBuilder2 = viewDefinitionBuilder;
        int $i$f$UseBorderRadiusProps = 0;
        int i = 0;
        boolean z = true;
        String[] props$iv$iv = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS, ViewProps.BORDER_TOP_START_RADIUS, ViewProps.BORDER_TOP_END_RADIUS, ViewProps.BORDER_BOTTOM_START_RADIUS, ViewProps.BORDER_BOTTOM_END_RADIUS, ViewProps.BORDER_END_END_RADIUS, ViewProps.BORDER_END_START_RADIUS, ViewProps.BORDER_START_END_RADIUS, ViewProps.BORDER_START_START_RADIUS};
        final Function3<View, Integer, Float, Unit> function3 = new Function3<View, Integer, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderRadiusProps$$inlined$UseBorderRadiusProps$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, Float f) {
                invoke(view, num.intValue(), f);
                return Unit.INSTANCE;
            }

            public final void invoke(View view, int index, Float radius) {
                LengthPercentage radius2;
                Intrinsics.checkNotNullParameter(view, "view");
                BorderRadiusProp borderRadiusProp = BorderRadiusProp.getEntries().get(index);
                if (radius != null) {
                    float it = radius.floatValue();
                    radius2 = new LengthPercentage(it, LengthPercentageType.POINT);
                } else {
                    radius2 = null;
                }
                BorderRadiusProp border = borderRadiusProp;
                BackgroundStyleApplicator.setBorderRadius(view, border, radius2);
            }
        };
        int index$iv$iv$iv = 0;
        int length = props$iv$iv.length;
        while (i < length) {
            String str = props$iv$iv[i];
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            final int index$iv$iv = index$iv$iv$iv;
            Function2<View, Float, Unit> function2 = new Function2<View, Float, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderRadiusProps$$inlined$UseBorderRadiusProps$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(View view, Float f) {
                    invoke(view, f);
                    return Unit.INSTANCE;
                }

                public final void invoke(View view, Float f) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    function3.invoke(view, Integer.valueOf(index$iv$iv), f);
                }
            };
            boolean z2 = z;
            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
            ViewDefinitionBuilder<T> viewDefinitionBuilder3 = viewDefinitionBuilder2;
            int $i$f$UseBorderRadiusProps2 = $i$f$UseBorderRadiusProps;
            Pair key$iv$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Float.class), Boolean.valueOf(z2));
            AnyType cachedAnyType$iv$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv$iv);
            if (cachedAnyType$iv$iv$iv$iv == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.FLOAT_NULLABLE);
                    Function0 kTypeProvider$iv$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderRadiusProps$$inlined$PropGroup$2.INSTANCE;
                    try {
                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv$iv));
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
                TypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                if (typeDescriptor$iv$iv$iv$iv$iv == null) {
                    typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Float.class));
                }
                cachedAnyType$iv$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv$iv, null);
            }
            ConcreteViewProp $this$Prop_u24lambda_u243$iv$iv$iv = new ConcreteViewProp(str, cachedAnyType$iv$iv$iv$iv, function2);
            viewDefinitionBuilder2.getProps().put(str, $this$Prop_u24lambda_u243$iv$iv$iv);
            i++;
            index$iv$iv$iv = index$iv$iv$iv2;
            z = z2;
            $i$f$UseBorderRadiusProps = $i$f$UseBorderRadiusProps2;
            viewDefinitionBuilder2 = viewDefinitionBuilder3;
        }
    }

    public static final /* synthetic */ <T extends View> void UseBorderStyleProp(ViewDefinitionBuilder<T> viewDefinitionBuilder, final Function2<? super T, ? super BorderStyle, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.needClassReification();
        Function2 body$iv = new Function2<T, String, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt.UseBorderStyleProp.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object p1, String str) {
                invoke((View) p1, str);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;Ljava/lang/String;)V */
            public final void invoke(View view, String style) {
                Intrinsics.checkNotNullParameter(view, "view");
                BorderStyle parsedBorderStyle = style != null ? BorderStyle.INSTANCE.fromString(style) : null;
                body.invoke(view, parsedBorderStyle);
            }
        };
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), true);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE);
                Function0 kTypeProvider$iv$iv$iv$iv = CSSPropsKt$UseBorderStyleProp$$inlined$Prop$1.INSTANCE;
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
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        ConcreteViewProp $this$Prop_u24lambda_u242$iv = new ConcreteViewProp("borderStyle", cachedAnyType$iv$iv, body$iv);
        viewDefinitionBuilder.getProps().put("borderStyle", $this$Prop_u24lambda_u242$iv);
    }

    private static final <T extends View> void UseBorderStyleProp(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Object objM752constructorimpl;
        Function2<View, String, Unit> function2 = new Function2<View, String, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBorderStyleProp$$inlined$UseBorderStyleProp$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, String str) {
                invoke2(view, str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View view, String style) {
                Intrinsics.checkNotNullParameter(view, "view");
                BorderStyle parsedBorderStyle = style != null ? BorderStyle.INSTANCE.fromString(style) : null;
                BackgroundStyleApplicator.setBorderStyle(view, parsedBorderStyle);
            }
        };
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), true);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE);
                Function0 kTypeProvider$iv$iv$iv$iv$iv = CSSPropsKt$UseBorderStyleProp$$inlined$Prop$1.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
            }
            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, null);
        }
        ConcreteViewProp $this$Prop_u24lambda_u242$iv$iv = new ConcreteViewProp("borderStyle", cachedAnyType$iv$iv$iv, function2);
        viewDefinitionBuilder.getProps().put("borderStyle", $this$Prop_u24lambda_u242$iv$iv);
    }

    public static final /* synthetic */ <T extends View> void UseBackgroundProp(ViewDefinitionBuilder<T> viewDefinitionBuilder, final Function2<? super T, ? super Integer, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.needClassReification();
        Function2 body$iv = new Function2<T, Integer, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt.UseBackgroundProp.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object p1, Integer num) {
                invoke((View) p1, num);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;Ljava/lang/Integer;)V */
            public final void invoke(View view, Integer color) {
                Intrinsics.checkNotNullParameter(view, "view");
                body.invoke(view, color);
            }
        };
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Integer.class), true);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE);
                Function0 kTypeProvider$iv$iv$iv$iv = CSSPropsKt$UseBackgroundProp$$inlined$Prop$1.INSTANCE;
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
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        ConcreteViewProp $this$Prop_u24lambda_u242$iv = new ConcreteViewProp(ViewProps.BACKGROUND_COLOR, cachedAnyType$iv$iv, body$iv);
        viewDefinitionBuilder.getProps().put(ViewProps.BACKGROUND_COLOR, $this$Prop_u24lambda_u242$iv);
    }

    private static final <T extends View> void UseBackgroundProp(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Object objM752constructorimpl;
        Function2<View, Integer, Unit> function2 = new Function2<View, Integer, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBackgroundProp$$inlined$UseBackgroundProp$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num) {
                invoke2(view, num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View view, Integer color) {
                Intrinsics.checkNotNullParameter(view, "view");
                BackgroundStyleApplicator.setBackgroundColor(view, color);
            }
        };
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(Integer.class), true);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE);
                Function0 kTypeProvider$iv$iv$iv$iv$iv = CSSPropsKt$UseBackgroundProp$$inlined$Prop$1.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m758isFailureimpl(objM752constructorimpl)) {
                objM752constructorimpl = null;
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
            if (typeDescriptor$iv$iv$iv$iv == null) {
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
            }
            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, null);
        }
        ConcreteViewProp $this$Prop_u24lambda_u242$iv$iv = new ConcreteViewProp(ViewProps.BACKGROUND_COLOR, cachedAnyType$iv$iv$iv, function2);
        viewDefinitionBuilder.getProps().put(ViewProps.BACKGROUND_COLOR, $this$Prop_u24lambda_u242$iv$iv);
    }

    public static final /* synthetic */ <T extends View> void UseBoxShadowProp(ViewDefinitionBuilder<T> viewDefinitionBuilder, final Function2<? super T, ? super List<BoxShadow>, Unit> body) {
        Object objM752constructorimpl;
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.needClassReification();
        Function2 body$iv = new Function2<T, ReadableArray, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt.UseBoxShadowProp.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object p1, ReadableArray readableArray) {
                invoke((View) p1, readableArray);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;Lcom/facebook/react/bridge/ReadableArray;)V */
            public final void invoke(View view, ReadableArray shadows) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (shadows == null) {
                    body.invoke(view, CollectionsKt.emptyList());
                    return;
                }
                List shadowStyle = new ArrayList();
                int size = shadows.size();
                for (int i = 0; i < size; i++) {
                    BoxShadow.Companion companion = BoxShadow.INSTANCE;
                    ReadableMap map = shadows.getMap(i);
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    BoxShadow shadow = companion.parse(map, context);
                    if (shadow != null) {
                        shadowStyle.add(shadow);
                    }
                }
                body.invoke(view, shadowStyle);
            }
        };
        AnyTypeCache $this$cachedAnyType$iv$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(ReadableArray.class), true);
        AnyType cachedAnyType$iv$iv = $this$cachedAnyType$iv$iv$iv.getTypesMap().get(key$iv$iv$iv);
        if (cachedAnyType$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArray.class, true, null));
                Function0 kTypeProvider$iv$iv$iv$iv = CSSPropsKt$UseBoxShadowProp$$inlined$Prop$1.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            TypeDescriptor typeDescriptor$iv$iv$iv = (TypeDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
            if (typeDescriptor$iv$iv$iv == null) {
                typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ReadableArray.class));
            }
            cachedAnyType$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, null);
        }
        ConcreteViewProp $this$Prop_u24lambda_u242$iv = new ConcreteViewProp(ViewProps.BOX_SHADOW, cachedAnyType$iv$iv, body$iv);
        viewDefinitionBuilder.getProps().put(ViewProps.BOX_SHADOW, $this$Prop_u24lambda_u242$iv);
    }

    private static final <T extends View> void UseBoxShadowProp(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Object objM752constructorimpl;
        Function2<View, ReadableArray, Unit> function2 = new Function2<View, ReadableArray, Unit>() { // from class: expo.modules.kotlin.views.decorators.CSSPropsKt$UseBoxShadowProp$$inlined$UseBoxShadowProp$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, ReadableArray readableArray) {
                invoke2(view, readableArray);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View view, ReadableArray shadows) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (shadows != null) {
                    List shadowStyle = new ArrayList();
                    int size = shadows.size();
                    for (int i = 0; i < size; i++) {
                        BoxShadow.Companion companion = BoxShadow.INSTANCE;
                        ReadableMap map = shadows.getMap(i);
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        BoxShadow shadow = companion.parse(map, context);
                        if (shadow != null) {
                            shadowStyle.add(shadow);
                        }
                    }
                    BackgroundStyleApplicator.setBoxShadow(view, (List<BoxShadow>) shadowStyle);
                    return;
                }
                BackgroundStyleApplicator.setBoxShadow(view, (List<BoxShadow>) CollectionsKt.emptyList());
            }
        };
        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
        Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(ReadableArray.class), true);
        AnyType cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
        if (cachedAnyType$iv$iv$iv == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ReadableArray.class, true, null));
                Function0 kTypeProvider$iv$iv$iv$iv$iv = CSSPropsKt$UseBoxShadowProp$$inlined$Prop$1.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
            }
            TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) (Result.m758isFailureimpl(objM752constructorimpl) ? null : objM752constructorimpl);
            if (typeDescriptor$iv$iv$iv$iv == null) {
                typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ReadableArray.class));
            }
            cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, null);
        }
        ConcreteViewProp $this$Prop_u24lambda_u242$iv$iv = new ConcreteViewProp(ViewProps.BOX_SHADOW, cachedAnyType$iv$iv$iv, function2);
        viewDefinitionBuilder.getProps().put(ViewProps.BOX_SHADOW, $this$Prop_u24lambda_u242$iv$iv);
    }

    public static final <T extends View> void UseCSSProps(ViewDefinitionBuilder<T> viewDefinitionBuilder) {
        Intrinsics.checkNotNullParameter(viewDefinitionBuilder, "<this>");
        UseBorderColorProps(viewDefinitionBuilder);
        UseBorderWidthProps(viewDefinitionBuilder);
        UseBorderRadiusProps(viewDefinitionBuilder);
        UseBorderStyleProp(viewDefinitionBuilder);
        UseBackgroundProp(viewDefinitionBuilder);
        UseBoxShadowProp(viewDefinitionBuilder);
    }
}
