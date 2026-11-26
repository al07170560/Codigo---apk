package com.facebook.react.animated;

import android.util.SparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcherListener;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NativeAnimatedNodesManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 T2\u00020\u0001:\u0001TB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0013J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u001a\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J\u001a\u0010!\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010#H\u0007J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'H\u0007J\u0018\u0010(\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010)\u001a\u00020'H\u0007J\u0010\u0010*\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J\u0010\u0010+\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J*\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u000101H\u0007J\u0010\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\bH\u0003J\u0010\u00104\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0010H\u0007J\u0018\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0010H\u0007J\u0016\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0010J\u0018\u00109\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u0010H\u0007J\u0018\u0010;\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u0010H\u0007J\u001a\u0010<\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u000101H\u0007J\u0010\u0010>\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0010H\u0007J \u0010?\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u00102\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u001eH\u0007J \u0010C\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u00102\u0006\u0010@\u001a\u00020A2\u0006\u0010D\u001a\u00020\u0010H\u0007J\u0014\u0010E\u001a\u00020\u00162\n\u0010F\u001a\u0006\u0012\u0002\b\u00030GH\u0016J\u0014\u0010H\u001a\u00020\u00162\n\u0010F\u001a\u0006\u0012\u0002\b\u00030GH\u0003J\u0010\u0010I\u001a\u00020\u00162\u0006\u0010J\u001a\u00020KH\u0007J#\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00100M2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010N\u001a\u00020AH\u0000¢\u0006\u0002\bOJ\u0016\u0010P\u001a\u00020\u00162\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\b0RH\u0003J\u0010\u0010S\u001a\u00020A2\u0006\u0010@\u001a\u00020AH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/facebook/react/animated/NativeAnimatedNodesManager;", "Lcom/facebook/react/uimanager/events/EventDispatcherListener;", "reactApplicationContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "animatedNodes", "Landroid/util/SparseArray;", "Lcom/facebook/react/animated/AnimatedNode;", "activeAnimations", "Lcom/facebook/react/animated/AnimationDriver;", "updatedNodes", "eventDrivers", "", "Lcom/facebook/react/animated/EventAnimationDriver;", "animatedGraphBFSColor", "", "runUpdateNodeList", "eventListenerInitializedForFabric", "", "warnedAboutGraphTraversal", "initializeEventListenerForUIManagerType", "", "uiManagerType", "getNodeById", "id", "hasActiveAnimations", "createAnimatedNode", "tag", "config", "Lcom/facebook/react/bridge/ReadableMap;", "updateAnimatedNodeConfig", "dropAnimatedNode", "startListeningToAnimatedNodeValue", "listener", "Lcom/facebook/react/animated/AnimatedNodeValueListener;", "stopListeningToAnimatedNodeValue", "setAnimatedNodeValue", "value", "", "setAnimatedNodeOffset", TypedValues.Cycle.S_WAVE_OFFSET, "flattenAnimatedNodeOffset", "extractAnimatedNodeOffset", "startAnimatingNode", "animationId", "animatedNodeTag", "animationConfig", "endCallback", "Lcom/facebook/react/bridge/Callback;", "stopAnimationsForNode", "animatedNode", "stopAnimation", "connectAnimatedNodes", "parentNodeTag", "childNodeTag", "disconnectAnimatedNodes", "connectAnimatedNodeToView", "viewTag", "disconnectAnimatedNodeFromView", "getValue", "callback", "restoreDefaultValues", "addAnimatedEventToView", "eventHandlerName", "", "eventMapping", "removeAnimatedEventFromView", "animatedValueTag", "onEventDispatch", NotificationCompat.CATEGORY_EVENT, "Lcom/facebook/react/uimanager/events/Event;", "handleEvent", "runUpdates", "frameTimeNanos", "", "getTagsOfConnectedNodes", "", "eventName", "getTagsOfConnectedNodes$ReactAndroid", "updateNodes", "nodes", "", "normalizeEventName", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeAnimatedNodesManager implements EventDispatcherListener {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "NativeAnimatedNodesManager";
    private int animatedGraphBFSColor;
    private boolean eventListenerInitializedForFabric;
    private final ReactApplicationContext reactApplicationContext;
    private boolean warnedAboutGraphTraversal;
    private final SparseArray<AnimatedNode> animatedNodes = new SparseArray<>();
    private final SparseArray<AnimationDriver> activeAnimations = new SparseArray<>();
    private final SparseArray<AnimatedNode> updatedNodes = new SparseArray<>();
    private final List<EventAnimationDriver> eventDrivers = new ArrayList();
    private final List<AnimatedNode> runUpdateNodeList = new LinkedList();

    public NativeAnimatedNodesManager(ReactApplicationContext reactApplicationContext) {
        this.reactApplicationContext = reactApplicationContext;
    }

    public final void initializeEventListenerForUIManagerType(int uiManagerType) {
        if (this.eventListenerInitializedForFabric) {
            return;
        }
        ReactApplicationContext reactApplicationContext = this.reactApplicationContext;
        if (reactApplicationContext == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        UIManager uiManager = UIManagerHelper.getUIManager(reactApplicationContext, uiManagerType);
        if (uiManager != null) {
            uiManager.getEventDispatcher().addListener(this);
            this.eventListenerInitializedForFabric = true;
        }
    }

    public final AnimatedNode getNodeById(int id) {
        return this.animatedNodes.get(id);
    }

    public final boolean hasActiveAnimations() {
        return this.activeAnimations.size() > 0 || this.updatedNodes.size() > 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void createAnimatedNode(int tag, ReadableMap config) {
        SubtractionAnimatedNode node;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.animatedNodes.get(tag) != null) {
            throw new JSApplicationIllegalArgumentException("createAnimatedNode: Animated node [" + tag + "] already exists");
        }
        String type = config.getString("type");
        if (type != null) {
            switch (type.hashCode()) {
                case -1774341004:
                    if (type.equals("subtraction")) {
                        node = new SubtractionAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case -1226589444:
                    if (type.equals("addition")) {
                        node = new AdditionAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case -1023368385:
                    if (type.equals("object")) {
                        node = new ObjectAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 94842723:
                    if (type.equals("color")) {
                        ReactApplicationContext reactApplicationContext = this.reactApplicationContext;
                        if (reactApplicationContext == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        node = new ColorAnimatedNode(config, this, reactApplicationContext);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 106940784:
                    if (type.equals("props")) {
                        node = new PropsAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 109780401:
                    if (type.equals("style")) {
                        node = new StyleAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 111972721:
                    if (type.equals("value")) {
                        node = new ValueAnimatedNode(config);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 364720301:
                    if (type.equals("division")) {
                        node = new DivisionAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 559331748:
                    if (type.equals("interpolation")) {
                        node = new InterpolationAnimatedNode(config);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 668845958:
                    if (type.equals("multiplication")) {
                        node = new MultiplicationAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 1052666732:
                    if (type.equals(ViewProps.TRANSFORM)) {
                        node = new TransformAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 1227434359:
                    if (type.equals("modulus")) {
                        node = new ModulusAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 1270488759:
                    if (type.equals("tracking")) {
                        node = new TrackingAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
                case 1300649942:
                    if (type.equals("diffclamp")) {
                        node = new DiffClampAnimatedNode(config, this);
                        node.tag = tag;
                        this.animatedNodes.put(tag, node);
                        this.updatedNodes.put(tag, node);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException("Unsupported node type: " + type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateAnimatedNodeConfig(int tag, ReadableMap config) {
        AnimatedNode animatedNode = this.animatedNodes.get(tag);
        if (animatedNode == 0) {
            throw new JSApplicationIllegalArgumentException("updateAnimatedNode: Animated node [" + tag + "] does not exist");
        }
        if (animatedNode instanceof AnimatedNodeWithUpdateableConfig) {
            stopAnimationsForNode(animatedNode);
            ((AnimatedNodeWithUpdateableConfig) animatedNode).onUpdateConfig(config);
            this.updatedNodes.put(tag, animatedNode);
        }
    }

    public final void dropAnimatedNode(int tag) {
        this.animatedNodes.remove(tag);
        this.updatedNodes.remove(tag);
    }

    public final void startListeningToAnimatedNodeValue(int tag, AnimatedNodeValueListener listener) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + tag + "] does not exist, or is not a 'value' node");
        }
        ((ValueAnimatedNode) node).setValueListener(listener);
    }

    public final void stopListeningToAnimatedNodeValue(int tag) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + tag + "] does not exist, or is not a 'value' node");
        }
        ((ValueAnimatedNode) node).setValueListener(null);
    }

    public final void setAnimatedNodeValue(int tag, double value) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeValue: Animated node [" + tag + "] does not exist, or is not a 'value' node");
        }
        stopAnimationsForNode(node);
        ((ValueAnimatedNode) node).nodeValue = value;
        this.updatedNodes.put(tag, node);
    }

    public final void setAnimatedNodeOffset(int tag, double offset) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeOffset: Animated node [" + tag + "] does not exist, or is not a 'value' node");
        }
        ((ValueAnimatedNode) node).offset = offset;
        this.updatedNodes.put(tag, node);
    }

    public final void flattenAnimatedNodeOffset(int tag) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("flattenAnimatedNodeOffset: Animated node [" + tag + "] does not exist, or is not a 'value' node");
        }
        ((ValueAnimatedNode) node).flattenOffset();
    }

    public final void extractAnimatedNodeOffset(int tag) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("extractAnimatedNodeOffset: Animated node [" + tag + "] does not exist, or is not a 'value' node");
        }
        ((ValueAnimatedNode) node).extractOffset();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void startAnimatingNode(int animationId, int animatedNodeTag, ReadableMap animationConfig, Callback endCallback) {
        FrameBasedAnimationDriver animation;
        Intrinsics.checkNotNullParameter(animationConfig, "animationConfig");
        AnimatedNode node = this.animatedNodes.get(animatedNodeTag);
        if (node == null) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + animatedNodeTag + "] does not exist");
        }
        if (!(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + animatedNodeTag + "] should be of type ValueAnimatedNode");
        }
        AnimationDriver existingDriver = this.activeAnimations.get(animationId);
        if (existingDriver != null) {
            existingDriver.resetConfig(animationConfig);
            return;
        }
        String type = animationConfig.getString("type");
        if (type != null) {
            switch (type.hashCode()) {
                case -1266514778:
                    if (type.equals("frames")) {
                        animation = new FrameBasedAnimationDriver(animationConfig);
                        animation.id = animationId;
                        animation.endCallback = endCallback;
                        animation.animatedValue = (ValueAnimatedNode) node;
                        this.activeAnimations.put(animationId, animation);
                        return;
                    }
                    break;
                case -895679987:
                    if (type.equals("spring")) {
                        animation = new SpringAnimation(animationConfig);
                        animation.id = animationId;
                        animation.endCallback = endCallback;
                        animation.animatedValue = (ValueAnimatedNode) node;
                        this.activeAnimations.put(animationId, animation);
                        return;
                    }
                    break;
                case 95459258:
                    if (type.equals("decay")) {
                        animation = new DecayAnimation(animationConfig);
                        animation.id = animationId;
                        animation.endCallback = endCallback;
                        animation.animatedValue = (ValueAnimatedNode) node;
                        this.activeAnimations.put(animationId, animation);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + animatedNodeTag + "]: " + type);
    }

    private final void stopAnimationsForNode(AnimatedNode animatedNode) {
        ReactApplicationContext reactApplicationContext;
        WritableArray events = null;
        int i = 0;
        while (i < this.activeAnimations.size()) {
            AnimationDriver animation = this.activeAnimations.valueAt(i);
            if (Intrinsics.areEqual(animatedNode, animation.animatedValue)) {
                ValueAnimatedNode animatedValueNonnull = animation.animatedValue;
                if (animatedValueNonnull == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                if (animation.endCallback == null) {
                    if (this.reactApplicationContext != null) {
                        WritableMap map$iv = Arguments.createMap();
                        ReadableMapBuilder $this$stopAnimationsForNode_u24lambda_u241 = new ReadableMapBuilder(map$iv);
                        $this$stopAnimationsForNode_u24lambda_u241.put("animationId", animation.id);
                        $this$stopAnimationsForNode_u24lambda_u241.put("finished", false);
                        $this$stopAnimationsForNode_u24lambda_u241.put("value", animatedValueNonnull.nodeValue);
                        $this$stopAnimationsForNode_u24lambda_u241.put(TypedValues.Cycle.S_WAVE_OFFSET, animatedValueNonnull.offset);
                        WritableMap params = map$iv;
                        events = events == null ? Arguments.createArray() : events;
                        events.pushMap(params);
                    }
                } else {
                    WritableMap map$iv2 = Arguments.createMap();
                    ReadableMapBuilder $this$stopAnimationsForNode_u24lambda_u240 = new ReadableMapBuilder(map$iv2);
                    $this$stopAnimationsForNode_u24lambda_u240.put("finished", false);
                    $this$stopAnimationsForNode_u24lambda_u240.put("value", animatedValueNonnull.nodeValue);
                    $this$stopAnimationsForNode_u24lambda_u240.put(TypedValues.Cycle.S_WAVE_OFFSET, animatedValueNonnull.offset);
                    WritableMap endCallbackResponse = map$iv2;
                    Callback callback = animation.endCallback;
                    if (callback != null) {
                        callback.invoke(endCallbackResponse);
                    }
                }
                this.activeAnimations.removeAt(i);
                i--;
            }
            i++;
        }
        if (events == null || (reactApplicationContext = this.reactApplicationContext) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", events);
    }

    public final void stopAnimation(int animationId) {
        ReactApplicationContext reactApplicationContext;
        WritableArray events = null;
        int size = this.activeAnimations.size();
        for (int i = 0; i < size; i++) {
            AnimationDriver animation = this.activeAnimations.valueAt(i);
            if (animation.id == animationId) {
                if (animation.endCallback == null) {
                    if (this.reactApplicationContext != null) {
                        WritableMap map$iv = Arguments.createMap();
                        ReadableMapBuilder $this$stopAnimation_u24lambda_u243 = new ReadableMapBuilder(map$iv);
                        $this$stopAnimation_u24lambda_u243.put("animationId", animation.id);
                        $this$stopAnimation_u24lambda_u243.put("finished", false);
                        ValueAnimatedNode valueAnimatedNode = animation.animatedValue;
                        if (valueAnimatedNode == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        $this$stopAnimation_u24lambda_u243.put("value", valueAnimatedNode.nodeValue);
                        ValueAnimatedNode valueAnimatedNode2 = animation.animatedValue;
                        if (valueAnimatedNode2 == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        $this$stopAnimation_u24lambda_u243.put(TypedValues.Cycle.S_WAVE_OFFSET, valueAnimatedNode2.offset);
                        WritableMap params = map$iv;
                        events = Arguments.createArray();
                        events.pushMap(params);
                    }
                } else {
                    WritableMap map$iv2 = Arguments.createMap();
                    ReadableMapBuilder $this$stopAnimation_u24lambda_u242 = new ReadableMapBuilder(map$iv2);
                    $this$stopAnimation_u24lambda_u242.put("finished", false);
                    ValueAnimatedNode valueAnimatedNode3 = animation.animatedValue;
                    if (valueAnimatedNode3 == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    $this$stopAnimation_u24lambda_u242.put("value", valueAnimatedNode3.nodeValue);
                    ValueAnimatedNode valueAnimatedNode4 = animation.animatedValue;
                    if (valueAnimatedNode4 == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    $this$stopAnimation_u24lambda_u242.put(TypedValues.Cycle.S_WAVE_OFFSET, valueAnimatedNode4.offset);
                    WritableMap endCallbackResponse = map$iv2;
                    Callback callback = animation.endCallback;
                    if (callback == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    callback.invoke(endCallbackResponse);
                }
                this.activeAnimations.removeAt(i);
                break;
            }
        }
        if (events == null || (reactApplicationContext = this.reactApplicationContext) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", events);
    }

    public final void connectAnimatedNodes(int parentNodeTag, int childNodeTag) {
        AnimatedNode parentNode = this.animatedNodes.get(parentNodeTag);
        if (parentNode == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (parent) [" + parentNodeTag + "] does not exist");
        }
        AnimatedNode childNode = this.animatedNodes.get(childNodeTag);
        if (childNode == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (child) [" + childNodeTag + "] does not exist");
        }
        parentNode.addChild$ReactAndroid(childNode);
        this.updatedNodes.put(childNodeTag, childNode);
    }

    public final void disconnectAnimatedNodes(int parentNodeTag, int childNodeTag) {
        AnimatedNode parentNode = this.animatedNodes.get(parentNodeTag);
        if (parentNode == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (parent) [" + parentNodeTag + "] does not exist");
        }
        AnimatedNode childNode = this.animatedNodes.get(childNodeTag);
        if (childNode == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (child) [" + childNodeTag + "] does not exist");
        }
        parentNode.removeChild$ReactAndroid(childNode);
        this.updatedNodes.put(childNodeTag, childNode);
    }

    public final void connectAnimatedNodeToView(int animatedNodeTag, int viewTag) {
        AnimatedNode node = this.animatedNodes.get(animatedNodeTag);
        if (node == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node with tag [" + animatedNodeTag + "] does not exist");
        }
        if (!(node instanceof PropsAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node connected to view [" + viewTag + "] should be of type PropsAnimatedNode");
        }
        if (this.reactApplicationContext == null) {
            throw new IllegalStateException(("connectAnimatedNodeToView: Animated node could not be connected, no ReactApplicationContext: " + viewTag).toString());
        }
        UIManager uiManager = UIManagerHelper.getUIManagerForReactTag(this.reactApplicationContext, viewTag);
        if (uiManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: " + viewTag));
        } else {
            ((PropsAnimatedNode) node).connectToView(viewTag, uiManager);
            this.updatedNodes.put(animatedNodeTag, node);
        }
    }

    public final void disconnectAnimatedNodeFromView(int animatedNodeTag, int viewTag) {
        AnimatedNode node = this.animatedNodes.get(animatedNodeTag);
        if (node == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node with tag [" + animatedNodeTag + "] does not exist");
        }
        if (!(node instanceof PropsAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node connected to view [" + viewTag + "] should be of type PropsAnimatedNode");
        }
        ((PropsAnimatedNode) node).disconnectFromView(viewTag);
    }

    public final void getValue(int tag, Callback callback) {
        AnimatedNode node = this.animatedNodes.get(tag);
        if (node == null || !(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("getValue: Animated node with tag [" + tag + "] does not exist or is not a 'value' node");
        }
        double value = ((ValueAnimatedNode) node).getValue();
        if (callback != null) {
            callback.invoke(Double.valueOf(value));
            return;
        }
        if (this.reactApplicationContext == null) {
            return;
        }
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$getValue_u24lambda_u245 = new ReadableMapBuilder(map$iv);
        $this$getValue_u24lambda_u245.put("tag", tag);
        $this$getValue_u24lambda_u245.put("value", value);
        WritableMap params = map$iv;
        this.reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleGetValue", params);
    }

    public final void restoreDefaultValues(int animatedNodeTag) {
        AnimatedNode node = this.animatedNodes.get(animatedNodeTag);
        if (node == null) {
            return;
        }
        if (!(node instanceof PropsAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type PropsAnimatedNode");
        }
        ((PropsAnimatedNode) node).restoreDefaultValues();
    }

    public final void addAnimatedEventToView(int viewTag, String eventHandlerName, ReadableMap eventMapping) {
        Intrinsics.checkNotNullParameter(eventHandlerName, "eventHandlerName");
        Intrinsics.checkNotNullParameter(eventMapping, "eventMapping");
        int nodeTag = eventMapping.getInt("animatedValueTag");
        AnimatedNode node = this.animatedNodes.get(nodeTag);
        if (node == null) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node with tag [" + nodeTag + "] does not exist");
        }
        if (!(node instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + viewTag + "] connected to event handler (" + eventHandlerName + ") should be of type ValueAnimatedNode");
        }
        ReadableArray path = eventMapping.getArray("nativeEventPath");
        if (path == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        List pathList = new ArrayList(path.size());
        int size = path.size();
        for (int i = 0; i < size; i++) {
            String string = path.getString(i);
            if (string != null) {
                pathList.add(string);
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        String eventName = normalizeEventName(eventHandlerName);
        EventAnimationDriver eventDriver = new EventAnimationDriver(eventName, viewTag, pathList, (ValueAnimatedNode) node);
        this.eventDrivers.add(eventDriver);
        if (Intrinsics.areEqual(eventName, "topScroll")) {
            addAnimatedEventToView(viewTag, "topScrollEnded", eventMapping);
        }
    }

    public final void removeAnimatedEventFromView(int viewTag, String eventHandlerName, int animatedValueTag) {
        Object next;
        EventAnimationDriver driver;
        Intrinsics.checkNotNullParameter(eventHandlerName, "eventHandlerName");
        String eventName = normalizeEventName(eventHandlerName);
        Iterator<T> it = this.eventDrivers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                driver = (EventAnimationDriver) next;
            }
        } while (!(Intrinsics.areEqual(eventName, driver.eventName) && viewTag == driver.viewTag && animatedValueTag == driver.valueNode.tag));
        EventAnimationDriver driver2 = (EventAnimationDriver) next;
        if (driver2 != null) {
            this.eventDrivers.remove(driver2);
        }
        if (Intrinsics.areEqual(eventName, "topScroll")) {
            removeAnimatedEventFromView(viewTag, "topScrollEnded", animatedValueTag);
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcherListener
    public void onEventDispatch(final Event<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (UiThreadUtil.isOnUiThread()) {
            handleEvent(event);
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.animated.NativeAnimatedNodesManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.handleEvent(event);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvent(Event<?> event) {
        if (this.eventDrivers.isEmpty()) {
            return;
        }
        boolean foundAtLeastOneDriver = false;
        Event.EventAnimationDriverMatchSpec matchSpec = event.getEventAnimationDriverMatchSpec();
        for (EventAnimationDriver driver : this.eventDrivers) {
            if (matchSpec != null && matchSpec.match(driver.viewTag, driver.eventName)) {
                foundAtLeastOneDriver = true;
                stopAnimationsForNode(driver.valueNode);
                event.dispatchModern(driver);
                this.runUpdateNodeList.add(driver.valueNode);
            }
        }
        if (foundAtLeastOneDriver) {
            updateNodes(this.runUpdateNodeList);
            this.runUpdateNodeList.clear();
        }
    }

    public final void runUpdates(long frameTimeNanos) {
        SparseArray<AnimatedNode> sparseArray;
        ReactApplicationContext reactApplicationContext;
        boolean z;
        UiThreadUtil.assertOnUiThread();
        boolean hasFinishedAnimations = false;
        int i = 0;
        int size = this.updatedNodes.size();
        while (true) {
            sparseArray = this.updatedNodes;
            if (i >= size) {
                break;
            }
            AnimatedNode node = sparseArray.valueAt(i);
            List<AnimatedNode> list = this.runUpdateNodeList;
            Intrinsics.checkNotNull(node);
            list.add(node);
            i++;
        }
        sparseArray.clear();
        int size2 = this.activeAnimations.size();
        for (int i2 = 0; i2 < size2; i2++) {
            AnimationDriver animation = this.activeAnimations.valueAt(i2);
            animation.runAnimationStep(frameTimeNanos);
            ValueAnimatedNode valueNode = animation.animatedValue;
            if (valueNode != null) {
                this.runUpdateNodeList.add(valueNode);
            }
            if (animation.hasFinished) {
                hasFinishedAnimations = true;
            }
        }
        updateNodes(this.runUpdateNodeList);
        this.runUpdateNodeList.clear();
        if (hasFinishedAnimations) {
            WritableArray events = null;
            boolean z2 = true;
            int i3 = this.activeAnimations.size() - 1;
            while (-1 < i3) {
                AnimationDriver animation2 = this.activeAnimations.valueAt(i3);
                if (!animation2.hasFinished) {
                    z = z2;
                } else {
                    ValueAnimatedNode animatedValueNonnull = animation2.animatedValue;
                    if (animatedValueNonnull == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    if (animation2.endCallback == null) {
                        if (this.reactApplicationContext == null) {
                            z = true;
                        } else {
                            WritableMap map$iv = Arguments.createMap();
                            ReadableMapBuilder $this$runUpdates_u24lambda_u2411 = new ReadableMapBuilder(map$iv);
                            $this$runUpdates_u24lambda_u2411.put("animationId", animation2.id);
                            z = true;
                            $this$runUpdates_u24lambda_u2411.put("finished", true);
                            $this$runUpdates_u24lambda_u2411.put("value", animatedValueNonnull.nodeValue);
                            $this$runUpdates_u24lambda_u2411.put(TypedValues.Cycle.S_WAVE_OFFSET, animatedValueNonnull.offset);
                            WritableMap params = map$iv;
                            events = events == null ? Arguments.createArray() : events;
                            events.pushMap(params);
                        }
                    } else {
                        WritableMap map$iv2 = Arguments.createMap();
                        ReadableMapBuilder $this$runUpdates_u24lambda_u2410 = new ReadableMapBuilder(map$iv2);
                        $this$runUpdates_u24lambda_u2410.put("finished", z2);
                        $this$runUpdates_u24lambda_u2410.put("value", animatedValueNonnull.nodeValue);
                        $this$runUpdates_u24lambda_u2410.put(TypedValues.Cycle.S_WAVE_OFFSET, animatedValueNonnull.offset);
                        WritableMap endCallbackResponse = map$iv2;
                        Callback callback = animation2.endCallback;
                        if (callback != null) {
                            callback.invoke(endCallbackResponse);
                        }
                        z = true;
                    }
                    this.activeAnimations.removeAt(i3);
                }
                i3--;
                z2 = z;
            }
            if (events == null || (reactApplicationContext = this.reactApplicationContext) == null) {
                return;
            }
            reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", events);
        }
    }

    public final Set<Integer> getTagsOfConnectedNodes$ReactAndroid(int tag, String eventName) {
        String eventName2 = eventName;
        Intrinsics.checkNotNullParameter(eventName2, "eventName");
        Set tags = new HashSet();
        Iterable $this$forEach$iv = this.eventDrivers;
        for (Object element$iv : $this$forEach$iv) {
            EventAnimationDriver driver = (EventAnimationDriver) element$iv;
            if (Intrinsics.areEqual(eventName2, driver.eventName) && tag == driver.viewTag) {
                tags.add(Integer.valueOf(driver.viewTag));
                Iterable iterable = driver.valueNode.children;
                if (iterable != null) {
                    Iterable $this$forEach$iv2 = iterable;
                    for (Object element$iv2 : $this$forEach$iv2) {
                        AnimatedNode node = (AnimatedNode) element$iv2;
                        tags.add(Integer.valueOf(node.tag));
                    }
                }
            }
            eventName2 = eventName;
        }
        return tags;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca A[Catch: JSApplicationCausedNativeException -> 0x00c4, TRY_LEAVE, TryCatch #0 {JSApplicationCausedNativeException -> 0x00c4, blocks: (B:42:0x00c0, B:45:0x00c6, B:47:0x00ca), top: B:84:0x00c0 }] */
    private final void updateNodes(List<? extends AnimatedNode> nodes) {
        Iterable iterable;
        Iterable iterable2;
        int activeNodesCount = 0;
        int updatedNodesCount = 0;
        this.animatedGraphBFSColor++;
        if (this.animatedGraphBFSColor == 0) {
            this.animatedGraphBFSColor++;
        }
        Queue nodesQueue = new ArrayDeque();
        for (AnimatedNode node : nodes) {
            if (node.BFSColor != this.animatedGraphBFSColor) {
                node.BFSColor = this.animatedGraphBFSColor;
                activeNodesCount++;
                nodesQueue.add(node);
            }
        }
        while (!nodesQueue.isEmpty()) {
            AnimatedNode nextNode = (AnimatedNode) nodesQueue.poll();
            if (nextNode != null && (iterable2 = nextNode.children) != null) {
                Iterable $this$forEach$iv = iterable2;
                for (Object element$iv : $this$forEach$iv) {
                    AnimatedNode child = (AnimatedNode) element$iv;
                    child.activeIncomingNodes++;
                    if (child.BFSColor != this.animatedGraphBFSColor) {
                        child.BFSColor = this.animatedGraphBFSColor;
                        activeNodesCount++;
                        nodesQueue.add(child);
                    }
                }
            }
        }
        this.animatedGraphBFSColor++;
        if (this.animatedGraphBFSColor == 0) {
            this.animatedGraphBFSColor++;
        }
        for (AnimatedNode node2 : nodes) {
            if (node2.activeIncomingNodes == 0 && node2.BFSColor != this.animatedGraphBFSColor) {
                node2.BFSColor = this.animatedGraphBFSColor;
                updatedNodesCount++;
                nodesQueue.add(node2);
            }
        }
        int cyclesDetected = 0;
        while (!nodesQueue.isEmpty()) {
            AnimatedNode nextNode2 = (AnimatedNode) nodesQueue.poll();
            if (nextNode2 != null) {
                try {
                    nextNode2.update$ReactAndroid();
                    if (nextNode2 instanceof PropsAnimatedNode) {
                        ((PropsAnimatedNode) nextNode2).updateView();
                    }
                } catch (JSApplicationCausedNativeException e) {
                    FLog.e(TAG, "Native animation workaround, frame lost as result of race condition", e);
                }
            } else if (nextNode2 instanceof PropsAnimatedNode) {
                ((PropsAnimatedNode) nextNode2).updateView();
            }
            if (nextNode2 instanceof ValueAnimatedNode) {
                ((ValueAnimatedNode) nextNode2).onValueUpdate();
            }
            if (nextNode2 != null && (iterable = nextNode2.children) != null) {
                Iterable $this$forEach$iv2 = iterable;
                for (Object element$iv2 : $this$forEach$iv2) {
                    AnimatedNode child2 = (AnimatedNode) element$iv2;
                    child2.activeIncomingNodes--;
                    if (child2.BFSColor != this.animatedGraphBFSColor && child2.activeIncomingNodes == 0) {
                        child2.BFSColor = this.animatedGraphBFSColor;
                        updatedNodesCount++;
                        nodesQueue.add(child2);
                    } else if (child2.BFSColor == this.animatedGraphBFSColor) {
                        cyclesDetected++;
                    }
                }
            }
        }
        if (activeNodesCount != updatedNodesCount) {
            if (this.warnedAboutGraphTraversal) {
                return;
            }
            this.warnedAboutGraphTraversal = true;
            FLog.e(TAG, "Detected animation cycle or disconnected graph. ");
            Iterator<? extends AnimatedNode> it = nodes.iterator();
            while (it.hasNext()) {
                FLog.e(TAG, it.next().prettyPrintWithChildren$ReactAndroid());
            }
            String reason = cyclesDetected > 0 ? "cycles (" + cyclesDetected + ")" : "disconnected regions";
            IllegalStateException ex = new IllegalStateException("Looks like animated nodes graph has " + reason + ", there are " + activeNodesCount + " but toposort visited only " + updatedNodesCount);
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException(ex));
            return;
        }
        this.warnedAboutGraphTraversal = false;
    }

    private final String normalizeEventName(String eventHandlerName) {
        if (StringsKt.startsWith$default(eventHandlerName, "on", false, 2, (Object) null)) {
            String strSubstring = eventHandlerName.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return ViewProps.TOP + strSubstring;
        }
        return eventHandlerName;
    }

    /* JADX INFO: compiled from: NativeAnimatedNodesManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/facebook/react/animated/NativeAnimatedNodesManager$Companion;", "", "<init>", "()V", "TAG", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
