package com.facebook.react.animated;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimatedNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0000H\u0010¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0000H\u0010¢\u0006\u0002\b\u0014J\r\u0010\u0015\u001a\u00020\u000bH\u0010¢\u0006\u0002\b\u0016J\r\u0010\u0017\u001a\u00020\u0018H ¢\u0006\u0002\b\u0019J\r\u0010\u001a\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u001bR\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/animated/AnimatedNode;", "", "<init>", "()V", "children", "", "activeIncomingNodes", "", "BFSColor", "tag", "addChild", "", "child", "addChild$ReactAndroid", "removeChild", "removeChild$ReactAndroid", "onAttachedToNode", "parent", "onAttachedToNode$ReactAndroid", "onDetachedFromNode", "onDetachedFromNode$ReactAndroid", "update", "update$ReactAndroid", "prettyPrint", "", "prettyPrint$ReactAndroid", "prettyPrintWithChildren", "prettyPrintWithChildren$ReactAndroid", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AnimatedNode {
    public static final int DEFAULT_ANIMATED_NODE_CHILD_COUNT = 1;
    public static final int INITIAL_BFS_COLOR = 0;
    public int BFSColor;
    public int activeIncomingNodes;
    public List<AnimatedNode> children;
    public int tag = -1;

    public abstract String prettyPrint$ReactAndroid();

    public final void addChild$ReactAndroid(AnimatedNode child) {
        Intrinsics.checkNotNullParameter(child, "child");
        ArrayList arrayList = this.children;
        if (arrayList == null) {
            ArrayList it = new ArrayList(1);
            this.children = it;
            arrayList = it;
        }
        arrayList.add(child);
        child.onAttachedToNode$ReactAndroid(this);
    }

    public final void removeChild$ReactAndroid(AnimatedNode child) {
        Intrinsics.checkNotNullParameter(child, "child");
        List<AnimatedNode> list = this.children;
        if (list == null) {
            return;
        }
        child.onDetachedFromNode$ReactAndroid(this);
        list.remove(child);
    }

    public void onAttachedToNode$ReactAndroid(AnimatedNode parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public void onDetachedFromNode$ReactAndroid(AnimatedNode parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public void update$ReactAndroid() {
    }

    public final String prettyPrintWithChildren$ReactAndroid() {
        List<AnimatedNode> list = this.children;
        String currentChildren = list != null ? CollectionsKt.joinToString$default(list, " ", null, null, 0, null, null, 62, null) : null;
        String str = currentChildren;
        return prettyPrint$ReactAndroid() + (!(str == null || StringsKt.isBlank(str)) ? " children: " + currentChildren : "");
    }
}
