package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpringAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002&'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0007H\u0016J\u0010\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001c¨\u0006("}, d2 = {"Lcom/facebook/react/animated/SpringAnimation;", "Lcom/facebook/react/animated/AnimationDriver;", "config", "Lcom/facebook/react/bridge/ReadableMap;", "<init>", "(Lcom/facebook/react/bridge/ReadableMap;)V", "lastTime", "", "springStarted", "", "springStiffness", "", "springDamping", "springMass", "initialVelocity", "overshootClampingEnabled", "currentState", "Lcom/facebook/react/animated/SpringAnimation$PhysicsState;", "startValue", "endValue", "restSpeedThreshold", "displacementFromRestThreshold", "timeAccumulator", "iterations", "", "currentLoop", "originalValue", "isAtRest", "()Z", "isOvershooting", "resetConfig", "", "runAnimationStep", "frameTimeNanos", "getDisplacementDistanceForState", "state", "advance", "realDeltaTime", "PhysicsState", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpringAnimation extends AnimationDriver {
    private static final double MAX_DELTA_TIME_SEC = 0.064d;
    private int currentLoop;
    private final PhysicsState currentState;
    private double displacementFromRestThreshold;
    private double endValue;
    private double initialVelocity;
    private int iterations;
    private long lastTime;
    private double originalValue;
    private boolean overshootClampingEnabled;
    private double restSpeedThreshold;
    private double springDamping;
    private double springMass;
    private boolean springStarted;
    private double springStiffness;
    private double startValue;
    private double timeAccumulator;

    public SpringAnimation(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.currentState = new PhysicsState(0.0d, 0.0d, 3, null);
        this.currentState.setVelocity(config.getDouble("initialVelocity"));
        resetConfig(config);
    }

    /* JADX INFO: compiled from: SpringAnimation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/animated/SpringAnimation$PhysicsState;", "", ViewProps.POSITION, "", "velocity", "<init>", "(DD)V", "getPosition", "()D", "setPosition", "(D)V", "getVelocity", "setVelocity", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class PhysicsState {
        private double position;
        private double velocity;

        public PhysicsState() {
            this(0.0d, 0.0d, 3, null);
        }

        public static /* synthetic */ PhysicsState copy$default(PhysicsState physicsState, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = physicsState.position;
            }
            if ((i & 2) != 0) {
                d2 = physicsState.velocity;
            }
            return physicsState.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getVelocity() {
            return this.velocity;
        }

        public final PhysicsState copy(double position, double velocity) {
            return new PhysicsState(position, velocity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhysicsState)) {
                return false;
            }
            PhysicsState physicsState = (PhysicsState) other;
            return Double.compare(this.position, physicsState.position) == 0 && Double.compare(this.velocity, physicsState.velocity) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.position) * 31) + Double.hashCode(this.velocity);
        }

        public String toString() {
            return "PhysicsState(position=" + this.position + ", velocity=" + this.velocity + ")";
        }

        public PhysicsState(double position, double velocity) {
            this.position = position;
            this.velocity = velocity;
        }

        public /* synthetic */ PhysicsState(double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2);
        }

        public final double getPosition() {
            return this.position;
        }

        public final double getVelocity() {
            return this.velocity;
        }

        public final void setPosition(double d) {
            this.position = d;
        }

        public final void setVelocity(double d) {
            this.velocity = d;
        }
    }

    private final boolean isAtRest() {
        if (Math.abs(this.currentState.getVelocity()) > this.restSpeedThreshold) {
            return false;
        }
        if (getDisplacementDistanceForState(this.currentState) > this.displacementFromRestThreshold) {
            if (!(this.springStiffness == 0.0d)) {
                return false;
            }
        }
        return true;
    }

    private final boolean isOvershooting() {
        return this.springStiffness > 0.0d && ((this.startValue < this.endValue && this.currentState.getPosition() > this.endValue) || (this.startValue > this.endValue && this.currentState.getPosition() < this.endValue));
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void resetConfig(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.springStiffness = config.getDouble("stiffness");
        this.springDamping = config.getDouble("damping");
        this.springMass = config.getDouble("mass");
        this.initialVelocity = this.currentState.getVelocity();
        this.endValue = config.getDouble("toValue");
        this.restSpeedThreshold = config.getDouble("restSpeedThreshold");
        this.displacementFromRestThreshold = config.getDouble("restDisplacementThreshold");
        this.overshootClampingEnabled = config.getBoolean("overshootClamping");
        this.iterations = config.hasKey("iterations") ? config.getInt("iterations") : 1;
        this.hasFinished = this.iterations == 0;
        this.currentLoop = 0;
        this.timeAccumulator = 0.0d;
        this.springStarted = false;
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void runAnimationStep(long frameTimeNanos) {
        ValueAnimatedNode animatedValue = this.animatedValue;
        if (animatedValue == null) {
            throw new IllegalArgumentException("Animated value should not be null".toString());
        }
        long frameTimeMillis = frameTimeNanos / 1000000;
        if (!this.springStarted) {
            if (this.currentLoop == 0) {
                this.originalValue = animatedValue.nodeValue;
                this.currentLoop = 1;
            }
            this.currentState.setPosition(animatedValue.nodeValue);
            this.startValue = this.currentState.getPosition();
            this.lastTime = frameTimeMillis;
            this.timeAccumulator = 0.0d;
            this.springStarted = true;
        }
        advance((frameTimeMillis - this.lastTime) / 1000.0d);
        this.lastTime = frameTimeMillis;
        animatedValue.nodeValue = this.currentState.getPosition();
        if (isAtRest()) {
            if (this.iterations == -1 || this.currentLoop < this.iterations) {
                this.springStarted = false;
                animatedValue.nodeValue = this.originalValue;
                this.currentLoop++;
                return;
            }
            this.hasFinished = true;
        }
    }

    private final double getDisplacementDistanceForState(PhysicsState state) {
        return Math.abs(this.endValue - state.getPosition());
    }

    private final void advance(double realDeltaTime) {
        double position;
        double c;
        if (isAtRest()) {
            return;
        }
        double adjustedDeltaTime = realDeltaTime;
        if (realDeltaTime > MAX_DELTA_TIME_SEC) {
            adjustedDeltaTime = MAX_DELTA_TIME_SEC;
        }
        this.timeAccumulator += adjustedDeltaTime;
        double c2 = this.springDamping;
        double m = this.springMass;
        double k = this.springStiffness;
        double v0 = -this.initialVelocity;
        double zeta = c2 / (2.0d * Math.sqrt(k * m));
        double omega0 = Math.sqrt(k / m);
        double omega1 = Math.sqrt(1.0d - (zeta * zeta)) * omega0;
        double adjustedDeltaTime2 = this.endValue;
        double x0 = adjustedDeltaTime2 - this.startValue;
        double x1 = this.timeAccumulator;
        if (zeta < 1.0d) {
            double t = -zeta;
            double envelope = Math.exp(t * omega0 * x1);
            position = this.endValue - (((((v0 + ((zeta * omega0) * x0)) / omega1) * Math.sin(omega1 * x1)) + (Math.cos(omega1 * x1) * x0)) * envelope);
            c = (((zeta * omega0) * envelope) * (((Math.sin(omega1 * x1) * (v0 + ((zeta * omega0) * x0))) / omega1) + (Math.cos(omega1 * x1) * x0))) - (((Math.cos(omega1 * x1) * (v0 + ((zeta * omega0) * x0))) - ((omega1 * x0) * Math.sin(omega1 * x1))) * envelope);
        } else {
            double t2 = -omega0;
            double envelope2 = Math.exp(t2 * x1);
            position = this.endValue - ((x0 + ((v0 + (omega0 * x0)) * x1)) * envelope2);
            double position2 = x1 * omega0;
            c = (((position2 - 1.0d) * v0) + (x1 * x0 * omega0 * omega0)) * envelope2;
        }
        this.currentState.setPosition(position);
        this.currentState.setVelocity(c);
        if (isAtRest() || (this.overshootClampingEnabled && isOvershooting())) {
            if (this.springStiffness > 0.0d) {
                this.startValue = this.endValue;
                this.currentState.setPosition(this.endValue);
            } else {
                this.endValue = this.currentState.getPosition();
                this.startValue = this.endValue;
            }
            this.currentState.setVelocity(0.0d);
        }
    }
}
