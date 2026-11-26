package com.swmansion.rnscreens.gamma.stack.host;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.swmansion.rnscreens.ext.ViewExtKt;
import com.swmansion.rnscreens.gamma.common.container.Container;
import com.swmansion.rnscreens.gamma.common.container.ParentContainerItemRegistry;
import com.swmansion.rnscreens.gamma.helpers.FragmentManagerHelper;
import com.swmansion.rnscreens.gamma.helpers.ViewIdGenerator;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreen;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;
import com.swmansion.rnscreens.utils.RNSLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackContainer.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001AB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\r\u001a\u00020\fH\u0002J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010!\u001a\u00020\"H\u0014J\b\u0010#\u001a\u00020\"H\u0014J\r\u0010$\u001a\u00020\"H\u0000¢\u0006\u0002\b%J\r\u0010&\u001a\u00020\"H\u0000¢\u0006\u0002\b'J\u0015\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020*H\u0000¢\u0006\u0002\b+J\u0015\u0010,\u001a\u00020\"2\u0006\u0010)\u001a\u00020*H\u0000¢\u0006\u0002\b-J\u0010\u0010.\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010/\u001a\u00020\"H\u0002J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u00020\u0014H\u0002J\b\u00102\u001a\u00020\"H\u0002J\u0018\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020\u001aH\u0002J\b\u00106\u001a\u00020\"H\u0002J\n\u00107\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u00108\u001a\u00020\"H\u0002J\b\u00109\u001a\u00020\"H\u0016J\u0018\u0010:\u001a\u00020\"2\u0006\u00101\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001aH\u0016J\r\u0010=\u001a\u00020\"H\u0000¢\u0006\u0002\b>J\n\u0010?\u001a\u0004\u0018\u00010@H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/host/StackContainer;", "Landroid/widget/FrameLayout;", "Lcom/swmansion/rnscreens/gamma/common/container/Container;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "context", "Landroid/content/Context;", "delegate", "Ljava/lang/ref/WeakReference;", "Lcom/swmansion/rnscreens/gamma/stack/host/StackContainerDelegate;", "<init>", "(Landroid/content/Context;Ljava/lang/ref/WeakReference;)V", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "requireFragmentManager", "containerParentOrNull", "Lcom/swmansion/rnscreens/gamma/stack/host/StackContainerParent;", "parentContainerRegistry", "Lcom/swmansion/rnscreens/gamma/common/container/ParentContainerItemRegistry;", "stackModel", "", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenFragment;", "pendingPopOperations", "Lcom/swmansion/rnscreens/gamma/stack/host/PopOperation;", "pendingPushOperations", "Lcom/swmansion/rnscreens/gamma/stack/host/PushOperation;", "hasPendingOperations", "", "getHasPendingOperations", "()Z", "fragmentOpExecutor", "Lcom/swmansion/rnscreens/gamma/stack/host/FragmentOperationExecutor;", "fragmentOps", "Lcom/swmansion/rnscreens/gamma/stack/host/FragmentOperation;", "onAttachedToWindow", "", "onDetachedFromWindow", "setupFragmentManger", "setupFragmentManger$react_native_screens_debug", "performContainerUpdateIfNeeded", "performContainerUpdateIfNeeded$react_native_screens_debug", "enqueuePushOperation", "stackScreen", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;", "enqueuePushOperation$react_native_screens_debug", "enqueuePopOperation", "enqueuePopOperation$react_native_screens_debug", "performOperations", "applyOperationsAndComputeFragmentManagerOperations", "onNativeFragmentPop", "fragment", "dumpStackModel", "createFragmentForScreen", "screen", "canNavigateBack", "updateTopFragment", "determineTopFragment", "updateLaidOutFlagIfNeededAndPossible", "onBackStackChanged", "onBackStackChangeCommitted", "Landroidx/fragment/app/Fragment;", "pop", "forceSubtreeMeasureAndLayoutPass", "forceSubtreeMeasureAndLayoutPass$react_native_screens_debug", "resolveCurrentContentScrollView", "Landroid/view/ViewGroup;", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackContainer extends FrameLayout implements Container, FragmentManager.OnBackStackChangedListener {
    public static final String TAG = "StackContainer";
    private final WeakReference<StackContainerDelegate> delegate;
    private FragmentManager fragmentManager;
    private final FragmentOperationExecutor fragmentOpExecutor;
    private final List<FragmentOperation> fragmentOps;
    private final ParentContainerItemRegistry parentContainerRegistry;
    private final List<PopOperation> pendingPopOperations;
    private final List<PushOperation> pendingPushOperations;
    private final List<StackScreenFragment> stackModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackContainer(Context context, WeakReference<StackContainerDelegate> delegate) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.parentContainerRegistry = new ParentContainerItemRegistry();
        this.stackModel = new ArrayList();
        this.pendingPopOperations = new ArrayList();
        this.pendingPushOperations = new ArrayList();
        this.fragmentOpExecutor = new FragmentOperationExecutor();
        this.fragmentOps = new ArrayList();
        setId(ViewIdGenerator.INSTANCE.generateViewId());
    }

    private final FragmentManager requireFragmentManager() {
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("[RNScreens] Attempt to use nullish FragmentManager".toString());
    }

    private final StackContainerParent containerParentOrNull() {
        return (StackContainerParent) getParent();
    }

    private final boolean getHasPendingOperations() {
        return (this.pendingPushOperations.isEmpty() && this.pendingPopOperations.isEmpty()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        RNSLog.INSTANCE.d(TAG, "StackContainer [" + getId() + "] attached to window");
        super.onAttachedToWindow();
        this.parentContainerRegistry.attach(this);
        setupFragmentManger$react_native_screens_debug();
        updateLaidOutFlagIfNeededAndPossible();
        performContainerUpdateIfNeeded$react_native_screens_debug();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        requireFragmentManager().removeOnBackStackChangedListener(this);
        this.fragmentManager = null;
        this.parentContainerRegistry.detach(this);
    }

    public final void setupFragmentManger$react_native_screens_debug() {
        FragmentManager it = FragmentManagerHelper.INSTANCE.findFragmentManagerForView(this);
        if (it == null) {
            throw new IllegalStateException("[RNScreens] Nullish fragment manager - can't run container operations".toString());
        }
        it.addOnBackStackChangedListener(this);
        this.fragmentManager = it;
    }

    public final void performContainerUpdateIfNeeded$react_native_screens_debug() {
        if (getHasPendingOperations() && isAttachedToWindow()) {
            performOperations(requireFragmentManager());
        }
    }

    public final void enqueuePushOperation$react_native_screens_debug(StackScreen stackScreen) {
        Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
        this.pendingPushOperations.add(new PushOperation(stackScreen));
    }

    public final void enqueuePopOperation$react_native_screens_debug(StackScreen stackScreen) {
        Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
        this.pendingPopOperations.add(new PopOperation(stackScreen));
    }

    private final void performOperations(FragmentManager fragmentManager) {
        applyOperationsAndComputeFragmentManagerOperations();
        this.fragmentOpExecutor.executeOperations$react_native_screens_debug(fragmentManager, this.fragmentOps, false);
        dumpStackModel();
    }

    private final void applyOperationsAndComputeFragmentManagerOperations() {
        Object next;
        StackScreenFragment it;
        this.fragmentOps.clear();
        if (getHasPendingOperations()) {
            this.fragmentOps.add(new OnCommitCallbackOp(new Runnable() { // from class: com.swmansion.rnscreens.gamma.stack.host.StackContainer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.updateTopFragment();
                }
            }, true, false));
        }
        Iterable $this$forEach$iv = this.pendingPopOperations;
        for (Object element$iv : $this$forEach$iv) {
            PopOperation operation = (PopOperation) element$iv;
            Iterator<T> it2 = this.stackModel.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (StackScreenFragment) next;
                }
            } while (!(it.getStackScreen() == operation.getScreen()));
            if (next == null) {
                throw new IllegalStateException("[RNScreens] Unable to find a fragment to pop".toString());
            }
            StackScreenFragment fragment = (StackScreenFragment) next;
            if (!(this.stackModel.size() > 1)) {
                throw new IllegalStateException("[RNScreens] Attempt to pop last screen from the stack".toString());
            }
            this.fragmentOps.add(new PopBackStackOp(fragment));
            if (!(this.stackModel.remove(CollectionsKt.getLastIndex(this.stackModel)) == fragment)) {
                throw new IllegalStateException("[RNScreens] Attempt to pop non-top screen".toString());
            }
        }
        Iterable $this$forEach$iv2 = this.pendingPushOperations;
        for (Object element$iv2 : $this$forEach$iv2) {
            PushOperation operation2 = (PushOperation) element$iv2;
            StackScreenFragment newFragment = createFragmentForScreen(operation2.getScreen(), !this.stackModel.isEmpty());
            this.fragmentOps.add(new AddAndSetAsPrimaryOp(newFragment, getId(), !this.stackModel.isEmpty(), false, 8, null));
            this.stackModel.add(newFragment);
        }
        Iterable $this$forEach$iv3 = this.stackModel;
        if (((Collection) $this$forEach$iv3).isEmpty()) {
            throw new IllegalStateException("[RNScreens] Stack should never be empty after updates".toString());
        }
        this.pendingPopOperations.clear();
        this.pendingPushOperations.clear();
    }

    private final void onNativeFragmentPop(StackScreenFragment fragment) {
        if (!this.stackModel.remove(fragment)) {
            throw new IllegalArgumentException("[RNScreens] onNativeFragmentPop must be called with the fragment present in stack model".toString());
        }
        if (this.stackModel.isEmpty()) {
            throw new IllegalStateException("[RNScreens] Stack model should not be empty after a native pop".toString());
        }
        if (!(requireFragmentManager().getPrimaryNavigationFragment() != fragment)) {
            throw new IllegalStateException("[RNScreens] Primary navigation fragment not updated by native pop".toString());
        }
        updateTopFragment();
    }

    private final void dumpStackModel() {
        Log.d(TAG, "StackContainer [" + getId() + "] MODEL BEGIN");
        Iterable $this$forEach$iv = this.stackModel;
        for (Object element$iv : $this$forEach$iv) {
            StackScreenFragment it = (StackScreenFragment) element$iv;
            Log.d(TAG, String.valueOf(it.getStackScreen().getScreenKey()));
        }
    }

    private final StackScreenFragment createFragmentForScreen(StackScreen screen, boolean canNavigateBack) {
        StackScreenFragment it = new StackScreenFragment(screen, canNavigateBack);
        Log.d(TAG, "Created Fragment " + it + " for screen " + screen.getScreenKey());
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTopFragment() {
        FragmentManager fragmentManager = requireFragmentManager();
        Iterable fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterable $this$filterIsInstance$iv = fragments;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof StackScreenFragment) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List fragments2 = (List) destination$iv$iv;
        if (fragments2.isEmpty()) {
            throw new IllegalStateException("[RNScreens] Empty fragment manager while attempting to update top fragment".toString());
        }
        List $this$forEach$iv = fragments2;
        for (Object element$iv : $this$forEach$iv) {
            StackScreenFragment it = (StackScreenFragment) element$iv;
            it.onResignTopFragment$react_native_screens_debug();
        }
        ((StackScreenFragment) CollectionsKt.last(fragments2)).onBecomeTopFragment$react_native_screens_debug();
        if (!(fragmentManager.getPrimaryNavigationFragment() == CollectionsKt.last(fragments2))) {
            throw new IllegalStateException("[RNScreens] Top fragment different from primary navigation fragment".toString());
        }
    }

    private final StackScreenFragment determineTopFragment() {
        Iterable fragments = requireFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterable $this$filterIsInstance$iv = fragments;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof StackScreenFragment) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (StackScreenFragment) CollectionsKt.lastOrNull((List) destination$iv$iv);
    }

    private final void updateLaidOutFlagIfNeededAndPossible() {
        StackContainerParent stackContainerParentContainerParentOrNull;
        if (!isAttachedToWindow() || !ViewExtKt.isMeasured(this) || isLaidOut() || isInLayout() || (stackContainerParentContainerParentOrNull = containerParentOrNull()) == null) {
            return;
        }
        stackContainerParentContainerParentOrNull.layoutContainerNow();
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public void onBackStackChanged() {
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public void onBackStackChangeCommitted(Fragment fragment, boolean pop) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(fragment instanceof StackScreenFragment)) {
            Log.w(TAG, "[RNScreens] Unexpected type of fragment: " + fragment.getClass().getSimpleName());
        } else if (((StackScreenFragment) fragment).isRemoving()) {
            StackContainerDelegate stackContainerDelegate = this.delegate.get();
            if (stackContainerDelegate != null) {
                stackContainerDelegate.onScreenDismissCommitted(((StackScreenFragment) fragment).getStackScreen());
            }
            if (this.stackModel.contains(fragment)) {
                onNativeFragmentPop((StackScreenFragment) fragment);
            }
        }
    }

    public final void forceSubtreeMeasureAndLayoutPass$react_native_screens_debug() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(getHeight(), BasicMeasure.EXACTLY));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    @Override // com.swmansion.rnscreens.gamma.common.container.Container
    public ViewGroup resolveCurrentContentScrollView() {
        StackScreen stackScreen;
        StackScreenFragment stackScreenFragmentDetermineTopFragment = determineTopFragment();
        if (stackScreenFragmentDetermineTopFragment == null || (stackScreen = stackScreenFragmentDetermineTopFragment.getStackScreen()) == null) {
            return null;
        }
        return stackScreen.findContentScrollView();
    }
}
