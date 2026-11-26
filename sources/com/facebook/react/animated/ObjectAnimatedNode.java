package com.facebook.react.animated;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObjectAnimatedNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0002J\r\u0010\u0013\u001a\u00020\rH\u0010¢\u0006\u0002\b\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/animated/ObjectAnimatedNode;", "Lcom/facebook/react/animated/AnimatedNode;", "config", "Lcom/facebook/react/bridge/ReadableMap;", "nativeAnimatedNodesManager", "Lcom/facebook/react/animated/NativeAnimatedNodesManager;", "<init>", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/animated/NativeAnimatedNodesManager;)V", "configClone", "Lcom/facebook/react/bridge/JavaOnlyMap;", "collectViewUpdates", "", "propKey", "", "propsMap", "collectViewUpdatesHelper", "Lcom/facebook/react/bridge/JavaOnlyArray;", "source", "Lcom/facebook/react/bridge/ReadableArray;", "prettyPrint", "prettyPrint$ReactAndroid", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ObjectAnimatedNode extends AnimatedNode {
    private static final String NODE_TAG_KEY = "nodeTag";
    private static final String VALUE_KEY = "value";
    private final JavaOnlyMap configClone;
    private final NativeAnimatedNodesManager nativeAnimatedNodesManager;

    /* JADX INFO: compiled from: ObjectAnimatedNode.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ObjectAnimatedNode(ReadableMap config, NativeAnimatedNodesManager nativeAnimatedNodesManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.nativeAnimatedNodesManager = nativeAnimatedNodesManager;
        this.configClone = JavaOnlyMap.INSTANCE.deepClone(config);
    }

    public final void collectViewUpdates(String propKey, JavaOnlyMap propsMap) {
        Intrinsics.checkNotNullParameter(propKey, "propKey");
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        ReadableType valueType = this.configClone.getType(VALUE_KEY);
        if (valueType == ReadableType.Map) {
            propsMap.putMap(propKey, collectViewUpdatesHelper(this.configClone.getMap(VALUE_KEY)));
        } else {
            if (valueType == ReadableType.Array) {
                propsMap.putArray(propKey, collectViewUpdatesHelper(this.configClone.getArray(VALUE_KEY)));
                return;
            }
            throw new IllegalArgumentException("Invalid value type for ObjectAnimatedNode");
        }
    }

    private final JavaOnlyArray collectViewUpdatesHelper(ReadableArray source) {
        if (source == null) {
            return null;
        }
        JavaOnlyArray result = new JavaOnlyArray();
        int size = source.size();
        for (int i = 0; i < size; i++) {
            switch (WhenMappings.$EnumSwitchMapping$0[source.getType(i).ordinal()]) {
                case 1:
                    result.pushNull();
                    break;
                case 2:
                    result.pushBoolean(source.getBoolean(i));
                    break;
                case 3:
                    result.pushDouble(source.getDouble(i));
                    break;
                case 4:
                    result.pushString(source.getString(i));
                    break;
                case 5:
                    ReadableMap map = source.getMap(i);
                    if (map != null && map.hasKey(NODE_TAG_KEY) && map.getType(NODE_TAG_KEY) == ReadableType.Number) {
                        AnimatedNode node = this.nativeAnimatedNodesManager.getNodeById(map.getInt(NODE_TAG_KEY));
                        if (node == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist".toString());
                        }
                        if (node instanceof ValueAnimatedNode) {
                            Object animatedObject = ((ValueAnimatedNode) node).getObjectValue();
                            if (animatedObject instanceof Integer) {
                                result.pushInt(((Number) animatedObject).intValue());
                            } else if (animatedObject instanceof String) {
                                result.pushString((String) animatedObject);
                            } else {
                                result.pushDouble(((ValueAnimatedNode) node).getValue());
                            }
                        } else if (node instanceof ColorAnimatedNode) {
                            result.pushInt(((ColorAnimatedNode) node).getColor());
                        }
                    } else {
                        result.pushMap(collectViewUpdatesHelper(source.getMap(i)));
                    }
                    break;
                case 6:
                    result.pushArray(collectViewUpdatesHelper(source.getArray(i)));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return result;
    }

    private final JavaOnlyMap collectViewUpdatesHelper(ReadableMap source) {
        if (source == null) {
            return null;
        }
        JavaOnlyMap result = new JavaOnlyMap();
        ReadableMapKeySetIterator iter = source.keySetIterator();
        while (iter.hasNextKey()) {
            String propKey = iter.nextKey();
            switch (WhenMappings.$EnumSwitchMapping$0[source.getType(propKey).ordinal()]) {
                case 1:
                    result.putNull(propKey);
                    break;
                case 2:
                    result.putBoolean(propKey, source.getBoolean(propKey));
                    break;
                case 3:
                    result.putDouble(propKey, source.getDouble(propKey));
                    break;
                case 4:
                    result.putString(propKey, source.getString(propKey));
                    break;
                case 5:
                    ReadableMap map = source.getMap(propKey);
                    if (map != null && map.hasKey(NODE_TAG_KEY) && map.getType(NODE_TAG_KEY) == ReadableType.Number) {
                        AnimatedNode node = this.nativeAnimatedNodesManager.getNodeById(map.getInt(NODE_TAG_KEY));
                        if (node == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist".toString());
                        }
                        if (node instanceof ValueAnimatedNode) {
                            Object animatedObject = ((ValueAnimatedNode) node).getObjectValue();
                            if (animatedObject instanceof Integer) {
                                result.putInt(propKey, ((Number) animatedObject).intValue());
                            } else if (animatedObject instanceof String) {
                                result.putString(propKey, (String) animatedObject);
                            } else {
                                result.putDouble(propKey, ((ValueAnimatedNode) node).getValue());
                            }
                        } else if (node instanceof ColorAnimatedNode) {
                            result.putInt(propKey, ((ColorAnimatedNode) node).getColor());
                        }
                    } else {
                        result.putMap(propKey, collectViewUpdatesHelper(map));
                    }
                    break;
                case 6:
                    result.putArray(propKey, collectViewUpdatesHelper(source.getArray(propKey)));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return result;
    }

    @Override // com.facebook.react.animated.AnimatedNode
    public String prettyPrint$ReactAndroid() {
        return "ObjectAnimatedNode[" + this.tag + "]: mConfig: " + this.configClone;
    }
}
