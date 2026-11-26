package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.facebook.react.uimanager.ViewProps;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class WidgetFrame {
    private static final boolean OLD_SYSTEM = true;
    public static float phone_orientation = Float.NaN;
    public float alpha;
    public int bottom;
    public float interpolatedPos;
    public int left;
    public final HashMap<String, CustomVariable> mCustom;
    public String name;
    public float pivotX;
    public float pivotY;
    public int right;
    public float rotationX;
    public float rotationY;
    public float rotationZ;
    public float scaleX;
    public float scaleY;
    public int top;
    public float translationX;
    public float translationY;
    public float translationZ;
    public int visibility;
    public ConstraintWidget widget;

    public int width() {
        return Math.max(0, this.right - this.left);
    }

    public int height() {
        return Math.max(0, this.bottom - this.top);
    }

    public WidgetFrame() {
        this.widget = null;
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
        this.pivotX = Float.NaN;
        this.pivotY = Float.NaN;
        this.rotationX = Float.NaN;
        this.rotationY = Float.NaN;
        this.rotationZ = Float.NaN;
        this.translationX = Float.NaN;
        this.translationY = Float.NaN;
        this.translationZ = Float.NaN;
        this.scaleX = Float.NaN;
        this.scaleY = Float.NaN;
        this.alpha = Float.NaN;
        this.interpolatedPos = Float.NaN;
        this.visibility = 0;
        this.mCustom = new HashMap<>();
        this.name = null;
    }

    public WidgetFrame(ConstraintWidget widget) {
        this.widget = null;
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
        this.pivotX = Float.NaN;
        this.pivotY = Float.NaN;
        this.rotationX = Float.NaN;
        this.rotationY = Float.NaN;
        this.rotationZ = Float.NaN;
        this.translationX = Float.NaN;
        this.translationY = Float.NaN;
        this.translationZ = Float.NaN;
        this.scaleX = Float.NaN;
        this.scaleY = Float.NaN;
        this.alpha = Float.NaN;
        this.interpolatedPos = Float.NaN;
        this.visibility = 0;
        this.mCustom = new HashMap<>();
        this.name = null;
        this.widget = widget;
    }

    public WidgetFrame(WidgetFrame frame) {
        this.widget = null;
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
        this.pivotX = Float.NaN;
        this.pivotY = Float.NaN;
        this.rotationX = Float.NaN;
        this.rotationY = Float.NaN;
        this.rotationZ = Float.NaN;
        this.translationX = Float.NaN;
        this.translationY = Float.NaN;
        this.translationZ = Float.NaN;
        this.scaleX = Float.NaN;
        this.scaleY = Float.NaN;
        this.alpha = Float.NaN;
        this.interpolatedPos = Float.NaN;
        this.visibility = 0;
        this.mCustom = new HashMap<>();
        this.name = null;
        this.widget = frame.widget;
        this.left = frame.left;
        this.top = frame.top;
        this.right = frame.right;
        this.bottom = frame.bottom;
        updateAttributes(frame);
    }

    public void updateAttributes(WidgetFrame frame) {
        this.pivotX = frame.pivotX;
        this.pivotY = frame.pivotY;
        this.rotationX = frame.rotationX;
        this.rotationY = frame.rotationY;
        this.rotationZ = frame.rotationZ;
        this.translationX = frame.translationX;
        this.translationY = frame.translationY;
        this.translationZ = frame.translationZ;
        this.scaleX = frame.scaleX;
        this.scaleY = frame.scaleY;
        this.alpha = frame.alpha;
        this.visibility = frame.visibility;
        this.mCustom.clear();
        if (frame != null) {
            for (CustomVariable c : frame.mCustom.values()) {
                this.mCustom.put(c.getName(), c.copy());
            }
        }
    }

    public boolean isDefaultTransform() {
        return Float.isNaN(this.rotationX) && Float.isNaN(this.rotationY) && Float.isNaN(this.rotationZ) && Float.isNaN(this.translationX) && Float.isNaN(this.translationY) && Float.isNaN(this.translationZ) && Float.isNaN(this.scaleX) && Float.isNaN(this.scaleY) && Float.isNaN(this.alpha);
    }

    public static void interpolate(int parentWidth, int parentHeight, WidgetFrame frame, WidgetFrame start, WidgetFrame end, Transition transition, float progress) {
        int startWidth;
        int startHeight;
        int endHeight;
        float startAlpha;
        int interpolateStartFrame;
        int endX;
        int endY;
        int startX;
        int startY;
        int frameNumber = (int) (progress * 100.0f);
        int startX2 = start.left;
        int startY2 = start.top;
        int endX2 = end.left;
        int endY2 = end.top;
        int startWidth2 = start.right - start.left;
        int startHeight2 = start.bottom - start.top;
        int endWidth = end.right - end.left;
        int endHeight2 = end.bottom - end.top;
        float progressPosition = progress;
        float startAlpha2 = start.alpha;
        float endAlpha = end.alpha;
        if (start.visibility != 8) {
            startWidth = startWidth2;
            startHeight = startHeight2;
        } else {
            startX2 = (int) (startX2 - (endWidth / 2.0f));
            startY2 = (int) (startY2 - (endHeight2 / 2.0f));
            startWidth = endWidth;
            startHeight = endHeight2;
            if (Float.isNaN(startAlpha2)) {
                startAlpha2 = 0.0f;
            }
        }
        int startX3 = startX2;
        if (end.visibility != 8) {
            endHeight = endHeight2;
        } else {
            endX2 = (int) (endX2 - (startWidth / 2.0f));
            endY2 = (int) (endY2 - (startHeight / 2.0f));
            endWidth = startWidth;
            endHeight = startHeight;
            if (Float.isNaN(endAlpha)) {
                endAlpha = 0.0f;
            }
        }
        if (Float.isNaN(startAlpha2) && !Float.isNaN(endAlpha)) {
            startAlpha = 1.0f;
        } else {
            startAlpha = startAlpha2;
        }
        float endAlpha2 = (Float.isNaN(startAlpha) || !Float.isNaN(endAlpha)) ? endAlpha : 1.0f;
        int endY3 = endX2;
        if (frame.widget != null && transition.hasPositionKeyframes()) {
            Transition.KeyPosition firstPosition = transition.findPreviousPosition(frame.widget.stringId, frameNumber);
            int endY4 = endY2;
            Transition.KeyPosition lastPosition = transition.findNextPosition(frame.widget.stringId, frameNumber);
            if (firstPosition == lastPosition) {
                lastPosition = null;
            }
            int interpolateEndFrame = 100;
            if (firstPosition == null) {
                startY = 0;
            } else {
                startX3 = (int) (parentWidth * firstPosition.x);
                startY2 = (int) (parentHeight * firstPosition.y);
                startY = firstPosition.frame;
            }
            if (lastPosition != null) {
                int endX3 = (int) (parentWidth * lastPosition.x);
                int endY5 = (int) (parentHeight * lastPosition.y);
                interpolateEndFrame = lastPosition.frame;
                endY4 = endY5;
                endY3 = endX3;
            }
            progressPosition = ((progress * 100.0f) - startY) / (interpolateEndFrame - startY);
            interpolateStartFrame = startY2;
            endX = endY3;
            endY = endY4;
            startX = startX3;
        } else {
            interpolateStartFrame = startY2;
            endX = endY3;
            endY = endY2;
            startX = startX3;
        }
        frame.widget = start.widget;
        frame.left = (int) (startX + ((endX - startX) * progressPosition));
        frame.top = (int) (interpolateStartFrame + ((endY - interpolateStartFrame) * progressPosition));
        int width = (int) (((1.0f - progress) * startWidth) + (endWidth * progress));
        int height = (int) (((1.0f - progress) * startHeight) + (endHeight * progress));
        frame.right = frame.left + width;
        frame.bottom = frame.top + height;
        frame.pivotX = interpolate(start.pivotX, end.pivotX, 0.5f, progress);
        frame.pivotY = interpolate(start.pivotY, end.pivotY, 0.5f, progress);
        frame.rotationX = interpolate(start.rotationX, end.rotationX, 0.0f, progress);
        frame.rotationY = interpolate(start.rotationY, end.rotationY, 0.0f, progress);
        frame.rotationZ = interpolate(start.rotationZ, end.rotationZ, 0.0f, progress);
        frame.scaleX = interpolate(start.scaleX, end.scaleX, 1.0f, progress);
        frame.scaleY = interpolate(start.scaleY, end.scaleY, 1.0f, progress);
        frame.translationX = interpolate(start.translationX, end.translationX, 0.0f, progress);
        frame.translationY = interpolate(start.translationY, end.translationY, 0.0f, progress);
        frame.translationZ = interpolate(start.translationZ, end.translationZ, 0.0f, progress);
        frame.alpha = interpolate(startAlpha, endAlpha2, 1.0f, progress);
    }

    private static float interpolate(float start, float end, float defaultValue, float progress) {
        boolean isStartUnset = Float.isNaN(start);
        boolean isEndUnset = Float.isNaN(end);
        if (isStartUnset && isEndUnset) {
            return Float.NaN;
        }
        if (isStartUnset) {
            start = defaultValue;
        }
        if (isEndUnset) {
            end = defaultValue;
        }
        return ((end - start) * progress) + start;
    }

    public float centerX() {
        return this.left + ((this.right - this.left) / 2.0f);
    }

    public float centerY() {
        return this.top + ((this.bottom - this.top) / 2.0f);
    }

    public WidgetFrame update() {
        if (this.widget != null) {
            this.left = this.widget.getLeft();
            this.top = this.widget.getTop();
            this.right = this.widget.getRight();
            this.bottom = this.widget.getBottom();
            WidgetFrame frame = this.widget.frame;
            updateAttributes(frame);
        }
        return this;
    }

    public WidgetFrame update(ConstraintWidget widget) {
        if (widget == null) {
            return this;
        }
        this.widget = widget;
        update();
        return this;
    }

    public void addCustomColor(String name, int color) {
        setCustomAttribute(name, TypedValues.Custom.TYPE_COLOR, color);
    }

    public int getCustomColor(String name) {
        if (this.mCustom.containsKey(name)) {
            int color = this.mCustom.get(name).getColorValue();
            return color;
        }
        return -21880;
    }

    public void addCustomFloat(String name, float value) {
        setCustomAttribute(name, TypedValues.Custom.TYPE_FLOAT, value);
    }

    public float getCustomFloat(String name) {
        if (this.mCustom.containsKey(name)) {
            return this.mCustom.get(name).getFloatValue();
        }
        return Float.NaN;
    }

    public void setCustomAttribute(String name, int type, float value) {
        boolean zContainsKey = this.mCustom.containsKey(name);
        HashMap<String, CustomVariable> map = this.mCustom;
        if (zContainsKey) {
            map.get(name).setFloatValue(value);
        } else {
            map.put(name, new CustomVariable(name, type, value));
        }
    }

    public void setCustomAttribute(String name, int type, int value) {
        boolean zContainsKey = this.mCustom.containsKey(name);
        HashMap<String, CustomVariable> map = this.mCustom;
        if (zContainsKey) {
            map.get(name).setIntValue(value);
        } else {
            map.put(name, new CustomVariable(name, type, value));
        }
    }

    public void setCustomAttribute(String name, int type, boolean value) {
        boolean zContainsKey = this.mCustom.containsKey(name);
        HashMap<String, CustomVariable> map = this.mCustom;
        if (zContainsKey) {
            map.get(name).setBooleanValue(value);
        } else {
            map.put(name, new CustomVariable(name, type, value));
        }
    }

    public void setCustomAttribute(String name, int type, String value) {
        boolean zContainsKey = this.mCustom.containsKey(name);
        HashMap<String, CustomVariable> map = this.mCustom;
        if (zContainsKey) {
            map.get(name).setStringValue(value);
        } else {
            map.put(name, new CustomVariable(name, type, value));
        }
    }

    public CustomVariable getCustomAttribute(String name) {
        return this.mCustom.get(name);
    }

    public Set<String> getCustomAttributeNames() {
        return this.mCustom.keySet();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x00de  */
    public boolean setValue(String key, CLElement value) throws CLParsingException {
        switch (key) {
            case "pivotX":
                this.pivotX = value.getFloat();
                return true;
            case "pivotY":
                this.pivotY = value.getFloat();
                return true;
            case "rotationX":
                this.rotationX = value.getFloat();
                return true;
            case "rotationY":
                this.rotationY = value.getFloat();
                return true;
            case "rotationZ":
                this.rotationZ = value.getFloat();
                return true;
            case "translationX":
                this.translationX = value.getFloat();
                return true;
            case "translationY":
                this.translationY = value.getFloat();
                return true;
            case "translationZ":
                this.translationZ = value.getFloat();
                return true;
            case "scaleX":
                this.scaleX = value.getFloat();
                return true;
            case "scaleY":
                this.scaleY = value.getFloat();
                return true;
            case "alpha":
                this.alpha = value.getFloat();
                return true;
            case "interpolatedPos":
                this.interpolatedPos = value.getFloat();
                return true;
            case "phone_orientation":
                phone_orientation = value.getFloat();
                return true;
            case "top":
                this.top = value.getInt();
                return true;
            case "left":
                this.left = value.getInt();
                return true;
            case "right":
                this.right = value.getInt();
                return true;
            case "bottom":
                this.bottom = value.getInt();
                return true;
            case "custom":
                parseCustom(value);
                return true;
            default:
                return false;
        }
    }

    void parseCustom(CLElement custom) throws CLParsingException {
        CLObject obj = (CLObject) custom;
        int n = obj.size();
        for (int i = 0; i < n; i++) {
            CLElement tmp = obj.get(i);
            CLKey k = (CLKey) tmp;
            k.content();
            CLElement v = k.getValue();
            String vStr = v.content();
            if (vStr.matches("#[0-9a-fA-F]+")) {
                int color = Integer.parseInt(vStr.substring(1), 16);
                setCustomAttribute(k.content(), TypedValues.Custom.TYPE_COLOR, color);
            } else if (v instanceof CLNumber) {
                setCustomAttribute(k.content(), TypedValues.Custom.TYPE_FLOAT, v.getFloat());
            } else {
                setCustomAttribute(k.content(), TypedValues.Custom.TYPE_STRING, vStr);
            }
        }
    }

    public StringBuilder serialize(StringBuilder ret) {
        return serialize(ret, false);
    }

    public StringBuilder serialize(StringBuilder ret, boolean sendPhoneOrientation) {
        ret.append("{\n");
        add(ret, ViewProps.LEFT, this.left);
        add(ret, ViewProps.TOP, this.top);
        add(ret, ViewProps.RIGHT, this.right);
        add(ret, ViewProps.BOTTOM, this.bottom);
        add(ret, "pivotX", this.pivotX);
        add(ret, "pivotY", this.pivotY);
        add(ret, "rotationX", this.rotationX);
        add(ret, "rotationY", this.rotationY);
        add(ret, "rotationZ", this.rotationZ);
        add(ret, "translationX", this.translationX);
        add(ret, "translationY", this.translationY);
        add(ret, "translationZ", this.translationZ);
        add(ret, "scaleX", this.scaleX);
        add(ret, "scaleY", this.scaleY);
        add(ret, "alpha", this.alpha);
        add(ret, "visibility", this.left);
        add(ret, "interpolatedPos", this.interpolatedPos);
        if (sendPhoneOrientation) {
            add(ret, "phone_orientation", phone_orientation);
        }
        if (sendPhoneOrientation) {
            add(ret, "phone_orientation", phone_orientation);
        }
        if (this.mCustom.size() != 0) {
            ret.append("custom : {\n");
            for (String s : this.mCustom.keySet()) {
                CustomVariable value = this.mCustom.get(s);
                ret.append(s);
                ret.append(": ");
                switch (value.getType()) {
                    case 900:
                        ret.append(value.getIntegerValue());
                        ret.append(",\n");
                        break;
                    case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                    case TypedValues.Custom.TYPE_DIMENSION /* 905 */:
                        ret.append(value.getFloatValue());
                        ret.append(",\n");
                        break;
                    case TypedValues.Custom.TYPE_COLOR /* 902 */:
                        ret.append("'");
                        ret.append(CustomVariable.colorString(value.getIntegerValue()));
                        ret.append("',\n");
                        break;
                    case TypedValues.Custom.TYPE_STRING /* 903 */:
                        ret.append("'");
                        ret.append(value.getStringValue());
                        ret.append("',\n");
                        break;
                    case TypedValues.Custom.TYPE_BOOLEAN /* 904 */:
                        ret.append("'");
                        ret.append(value.getBooleanValue());
                        ret.append("',\n");
                        break;
                }
            }
            ret.append("}\n");
        }
        ret.append("}\n");
        return ret;
    }

    private static void add(StringBuilder s, String title, int value) {
        s.append(title);
        s.append(": ");
        s.append(value);
        s.append(",\n");
    }

    private static void add(StringBuilder s, String title, float value) {
        if (Float.isNaN(value)) {
            return;
        }
        s.append(title);
        s.append(": ");
        s.append(value);
        s.append(",\n");
    }

    void printCustomAttributes() {
        String ss;
        StackTraceElement s = new Throwable().getStackTrace()[1];
        String ss2 = (".(" + s.getFileName() + ":" + s.getLineNumber() + ") " + s.getMethodName()) + " " + (hashCode() % 1000);
        if (this.widget != null) {
            ss = ss2 + "/" + (this.widget.hashCode() % 1000) + " ";
        } else {
            ss = ss2 + "/NULL ";
        }
        if (this.mCustom != null) {
            for (String key : this.mCustom.keySet()) {
                System.out.println(ss + this.mCustom.get(key).toString());
            }
        }
    }

    void logv(String str) {
        String ss;
        StackTraceElement s = new Throwable().getStackTrace()[1];
        String ss2 = (".(" + s.getFileName() + ":" + s.getLineNumber() + ") " + s.getMethodName()) + " " + (hashCode() % 1000);
        if (this.widget != null) {
            ss = ss2 + "/" + (this.widget.hashCode() % 1000);
        } else {
            ss = ss2 + "/NULL";
        }
        System.out.println(ss + " " + str);
    }
}
