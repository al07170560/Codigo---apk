package com.swmansion.rnscreens.gamma.tabs.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TabsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class TabsScreen$selectedIcon$1 extends FunctionReferenceImpl implements Function0<Unit> {
    TabsScreen$selectedIcon$1(Object obj) {
        super(0, obj, TabsScreen.class, "onIconChange", "onIconChange()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((TabsScreen) this.receiver).onIconChange();
    }
}
