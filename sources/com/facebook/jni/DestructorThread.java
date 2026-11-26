package com.facebook.jni;

import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class DestructorThread {
    private static final DestructorStack sDestructorStack = new DestructorStack();
    private static final ReferenceQueue sReferenceQueue = new ReferenceQueue();
    private static final DestructorList sDestructorList = new DestructorList();
    private static final Thread sThread = new Thread("HybridData DestructorThread") { // from class: com.facebook.jni.DestructorThread.1
        /* JADX INFO: Infinite loop detected, blocks: 11, insns: 0 */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Destructor current = (Destructor) DestructorThread.sReferenceQueue.remove();
                    current.destruct();
                    if (current.previous == null) {
                        DestructorThread.sDestructorStack.transferAllToList();
                    }
                    DestructorList.drop(current);
                } catch (InterruptedException e) {
                }
            }
        }
    };

    public static abstract class Destructor extends PhantomReference<Object> {
        private Destructor next;
        private Destructor previous;

        protected abstract void destruct();

        public Destructor(Object referent) {
            super(referent, DestructorThread.sReferenceQueue);
            DestructorThread.sDestructorStack.push(this);
        }

        private Destructor() {
            super(null, DestructorThread.sReferenceQueue);
        }
    }

    static {
        sThread.start();
    }

    private static class Terminus extends Destructor {
        private Terminus() {
            super();
        }

        @Override // com.facebook.jni.DestructorThread.Destructor
        protected void destruct() {
            throw new IllegalStateException("Cannot destroy Terminus Destructor.");
        }
    }

    private static class DestructorStack {
        private final AtomicReference<Destructor> mHead;

        private DestructorStack() {
            this.mHead = new AtomicReference<>();
        }

        public void push(Destructor newHead) {
            Destructor oldHead;
            do {
                oldHead = this.mHead.get();
                newHead.next = oldHead;
            } while (!LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(this.mHead, oldHead, newHead));
        }

        public void transferAllToList() {
            Destructor current = this.mHead.getAndSet(null);
            while (current != null) {
                Destructor next = current.next;
                DestructorThread.sDestructorList.enqueue(current);
                current = next;
            }
        }
    }

    private static class DestructorList {
        private final Destructor mHead;

        public DestructorList() {
            this.mHead = new Terminus();
            this.mHead.next = new Terminus();
            this.mHead.next.previous = this.mHead;
        }

        public void enqueue(Destructor current) {
            current.next = this.mHead.next;
            this.mHead.next = current;
            current.next.previous = current;
            current.previous = this.mHead;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void drop(Destructor current) {
            current.next.previous = current.previous;
            current.previous.next = current.next;
        }
    }
}
