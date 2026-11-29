package com.oplus.vfxsdk.common;

import android.view.Choreographer;
import com.oplus.systemui.plugins.r8.C0;
import com.oplus.systemui.plugins.r8.C0641w3;
import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import com.oplus.systemui.plugins.r8.InterfaceC0260ic;
import com.oplus.systemui.plugins.r8.InterfaceC0399nc;
import com.oplus.systemui.plugins.r8.InterfaceC0427oc;
import com.oplus.systemui.plugins.r8.InterfaceC0622vc;
import com.oplus.systemui.plugins.r8.P0;
import com.oplus.systemui.plugins.r8.Q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Animator implements InterfaceC0399nc {
    public static final P0 Companion = new P0();
    public static final String TAG = "VFX:Animator";
    private final C0641w3 coeExpressions;
    private final AnimatorValue data;
    private final Q0 frameCb;
    private final InterfaceC0260ic iLinkProxy;
    private boolean isAnimEnd;
    private boolean isPlayMainLooper;
    private Function0<Unit> mAnimEndListener;
    private CopyOnWriteArrayList<C0> mAnimEndListenerList;
    private ArrayList<b> mAnimLines;
    private AnimMode mAnimMode;
    private float mAnimSpeed;
    private Function0<Unit> mAnimStartListener;
    private AnimaStatus mAnimStatus;
    private boolean mAnimStatusChanged;
    private Function1<? super Float, Unit> mAnimUpdateListener;
    private double mCurrTime;
    private int mDirection;
    private double mEndTime;
    private boolean mPlayToDirty;
    private double mPlayToTime;
    private double mStartTime;
    private double mSyncPreTime;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimMode {
        public static final AnimMode b;
        public static final AnimMode c;
        public static final AnimMode d;
        public static final /* synthetic */ AnimMode[] e;

        static {
            AnimMode animMode = new AnimMode("LOOP", 0);
            b = animMode;
            AnimMode animMode2 = new AnimMode("REVERSE_LOOP", 1);
            c = animMode2;
            AnimMode animMode3 = new AnimMode("ONCE", 2);
            d = animMode3;
            AnimMode[] animModeArr = {animMode, animMode2, animMode3};
            e = animModeArr;
            kotlin.enums.a.a(animModeArr);
        }

        public static AnimMode valueOf(String str) {
            return (AnimMode) Enum.valueOf(AnimMode.class, str);
        }

        public static AnimMode[] values() {
            return (AnimMode[]) e.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimaStatus {
        public static final AnimaStatus b;
        public static final AnimaStatus c;
        public static final AnimaStatus d;
        public static final /* synthetic */ AnimaStatus[] e;

        static {
            AnimaStatus animaStatus = new AnimaStatus("Play", 0);
            b = animaStatus;
            AnimaStatus animaStatus2 = new AnimaStatus("Pause", 1);
            c = animaStatus2;
            AnimaStatus animaStatus3 = new AnimaStatus("Stop", 2);
            d = animaStatus3;
            AnimaStatus[] animaStatusArr = {animaStatus, animaStatus2, animaStatus3};
            e = animaStatusArr;
            kotlin.enums.a.a(animaStatusArr);
        }

        public static AnimaStatus valueOf(String str) {
            return (AnimaStatus) Enum.valueOf(AnimaStatus.class, str);
        }

        public static AnimaStatus[] values() {
            return (AnimaStatus[]) e.clone();
        }
    }

    public Animator(AnimatorValue data, C0641w3 coeExpressions, InterfaceC0260ic interfaceC0260ic) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(coeExpressions, "coeExpressions");
        this.data = data;
        this.coeExpressions = coeExpressions;
        this.iLinkProxy = interfaceC0260ic;
        this.mStartTime = Double.MAX_VALUE;
        this.mEndTime = Double.MIN_VALUE;
        this.mAnimLines = new ArrayList<>();
        this.mAnimSpeed = 1.0f;
        this.mSyncPreTime = -1.0d;
        this.mDirection = 1;
        this.mAnimMode = AnimMode.d;
        this.mAnimStatus = AnimaStatus.c;
        this.isPlayMainLooper = true;
        this.frameCb = new Q0(this);
        this.mAnimEndListenerList = new CopyOnWriteArrayList<>();
    }

    private final void addAnimLine(AnimLine animLine) {
        if (animLine.getAnimKeys().length == 0) {
            return;
        }
        b bVar = new b(this, animLine);
        double d = bVar.j;
        if (d < this.mStartTime) {
            this.mStartTime = d;
        }
        double d2 = bVar.k;
        if (d2 > this.mEndTime) {
            this.mEndTime = d2;
        }
        this.mAnimLines.add(bVar);
    }

    private final double clampValue(double d, double d2, double d3) {
        if (d > d3) {
            return d3;
        }
        return d < d2 ? d2 : d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void frameUpdate(double d) {
        AnimaStatus animaStatus;
        Function1<? super Float, Unit> function1;
        if (this.mSyncPreTime < 0.0d) {
            this.mSyncPreTime = d;
        }
        if (d - this.mSyncPreTime > 0.1d) {
            this.mSyncPreTime = d;
        }
        if (this.mAnimStatusChanged && this.mAnimStatus == AnimaStatus.b) {
            this.mAnimStatusChanged = false;
            Function0<Unit> function0 = this.mAnimStartListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            b bVar = arrayList.get(i);
            i++;
            b bVar2 = bVar;
            Intrinsics.checkNotNull(bVar2);
            bVar2.c(this.mCurrTime, false);
        }
        AnimaStatus animaStatus2 = this.mAnimStatus;
        AnimaStatus animaStatus3 = AnimaStatus.b;
        if (animaStatus2 == animaStatus3 && (function1 = this.mAnimUpdateListener) != null) {
            function1.invoke(Float.valueOf((float) this.mCurrTime));
        }
        double d2 = this.mAnimStatus == animaStatus3 ? d - this.mSyncPreTime : 0.0d;
        double d3 = this.mCurrTime;
        double d4 = ((double) this.mAnimSpeed) * d2;
        int i2 = this.mDirection;
        double d5 = (d4 * ((double) i2)) + d3;
        this.mCurrTime = d5;
        double d6 = this.mEndTime;
        if (d5 > d6 || d5 < 0.0d) {
            AnimMode animMode = this.mAnimMode;
            if (animMode == AnimMode.b) {
                this.mCurrTime = 0.0d;
            } else if (animMode == AnimMode.c) {
                this.mDirection = -i2;
            } else if (animMode == AnimMode.d) {
                this.mCurrTime = d5 > d6 ? d6 : 0.0d;
                boolean z = this.mPlayToDirty;
                if (z) {
                    animaStatus = AnimaStatus.c;
                } else {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    animaStatus = AnimaStatus.d;
                }
                this.mAnimStatus = animaStatus;
                this.isAnimEnd = true;
            }
        }
        if (this.mPlayToDirty && Math.abs(this.mCurrTime - this.mPlayToTime) < d2 * ((double) this.mAnimSpeed) * 2.0d) {
            this.mPlayToDirty = false;
            this.mDirection = 1;
            this.mAnimStatus = AnimaStatus.c;
            this.mCurrTime = this.mPlayToTime;
            this.isAnimEnd = true;
        }
        if (this.isAnimEnd) {
            ArrayList<b> arrayList2 = this.mAnimLines;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                b bVar3 = arrayList2.get(i3);
                i3++;
                b bVar4 = bVar3;
                Intrinsics.checkNotNull(bVar4);
                bVar4.c(this.mCurrTime, false);
            }
            Function0<Unit> function2 = this.mAnimEndListener;
            if (function2 != null) {
                function2.invoke();
            }
            Iterator<C0> it = this.mAnimEndListenerList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            this.isAnimEnd = false;
            if (this.mAnimMode == AnimMode.d && this.mAnimStatus == AnimaStatus.d) {
                reset();
            }
        }
        this.mSyncPreTime = d;
    }

    private final void reset() {
        this.mCurrTime = 0.0d;
        this.mDirection = 1;
        this.mPlayToDirty = false;
    }

    public static /* synthetic */ void stop$default(Animator animator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        animator.stop(z);
    }

    public final void addAnimEndListener(C0 cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimEndListenerList.add(cb);
    }

    public final void forceFlushExprCache() {
        Object objK;
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            b bVar = arrayList.get(i);
            i++;
            b bVar2 = bVar;
            InterfaceC0427oc interfaceC0427oc = bVar2.g;
            if (interfaceC0427oc != null) {
                AnimLine animLine = bVar2.a;
                objK = interfaceC0427oc.k(animLine.getChannelData(), bVar2.e, animLine.getIndex());
            } else {
                objK = null;
            }
            if (objK instanceof Float) {
                bVar2.i = Float.valueOf(((Number) objK).floatValue());
                for (InterfaceC0232hc interfaceC0232hc : bVar2.h) {
                    interfaceC0232hc.setCacheValue(bVar2.a(interfaceC0232hc));
                }
            }
        }
    }

    public final C0641w3 getCoeExpressions() {
        return this.coeExpressions;
    }

    public final AnimatorValue getData() {
        return this.data;
    }

    public final float getEndTime() {
        return (float) Math.max(0.0d, this.mEndTime);
    }

    public final InterfaceC0260ic getILinkProxy() {
        return this.iLinkProxy;
    }

    public final AnimMode getMAnimMode() {
        return this.mAnimMode;
    }

    public final AnimaStatus getMAnimStatus() {
        return this.mAnimStatus;
    }

    public final void init() {
        for (AnimLine animLine : this.data.getAnimLines()) {
            addAnimLine(animLine);
        }
        AnimLine eventLine = this.data.getEventLine();
        if (eventLine != null) {
            addAnimLine(eventLine);
        }
        this.mCurrTime = 0.0d;
    }

    public final boolean isPause() {
        return this.mAnimStatus == AnimaStatus.c;
    }

    public final boolean isPlay() {
        return this.mAnimStatus == AnimaStatus.b;
    }

    public final boolean isPlayMainLooper() {
        return this.isPlayMainLooper;
    }

    public void onUpdate(double d) {
        frameUpdate(d);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0399nc
    public void pause() {
        this.mAnimStatus = AnimaStatus.c;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0399nc
    public void play() {
        AnimaStatus animaStatus = this.mAnimStatus;
        AnimaStatus animaStatus2 = AnimaStatus.b;
        if (animaStatus != animaStatus2) {
            Choreographer.getInstance().postFrameCallback(this.frameCb);
            this.mAnimStatusChanged = true;
        }
        this.mAnimStatus = animaStatus2;
    }

    public final void playTo(double d) {
        double dClampValue = clampValue(d, 0.0d, this.mEndTime);
        play(this.isPlayMainLooper);
        this.mDirection = this.mCurrTime < dClampValue ? 1 : -1;
        this.mPlayToDirty = true;
        this.mPlayToTime = dClampValue;
    }

    public final void removeAnimEndListener(C0 cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimEndListenerList.remove(cb);
    }

    public final void restart(boolean z) {
        reset();
        play(z);
    }

    public final void seekNext() {
        pause();
        double d = this.mCurrTime + 0.016666666666666666d;
        this.mCurrTime = d;
        if (d > this.mEndTime) {
            this.mCurrTime = 0.0d;
        }
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            b bVar = arrayList.get(i);
            i++;
            bVar.c(this.mCurrTime, true);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0399nc
    public void seekTo(double d) {
        this.mAnimStatus = AnimaStatus.b;
        this.mCurrTime = d;
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            b bVar = arrayList.get(i);
            i++;
            bVar.c(d, true);
        }
        pause();
    }

    public final void seekToEnd() {
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        float fMax = 0.0f;
        int i = 0;
        while (i < size) {
            b bVar = arrayList.get(i);
            i++;
            fMax = Math.max(fMax, bVar.k);
        }
        seekTo(fMax);
    }

    public final void setAnimEndListener(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimEndListener = cb;
    }

    public final void setAnimKeyValue(String lineName, int i, float f) {
        Intrinsics.checkNotNullParameter(lineName, "lineName");
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            b bVar = arrayList.get(i2);
            i2++;
            b bVar2 = bVar;
            if (Intrinsics.areEqual(bVar2.a.getName(), lineName)) {
                bVar2.h[i].setValue(f);
            }
        }
    }

    public final void setAnimLinePop(int i, InterfaceC0427oc interfaceC0427oc) {
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            b bVar = arrayList.get(i2);
            i2++;
            b bVar2 = bVar;
            if (bVar2.a.hashCode() == i) {
                bVar2.g = interfaceC0427oc;
            }
        }
    }

    public final void setAnimLineUpdate(int i, InterfaceC0622vc interfaceC0622vc) {
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            b bVar = arrayList.get(i2);
            i2++;
            b bVar2 = bVar;
            if (bVar2.a.hashCode() == i) {
                bVar2.f = interfaceC0622vc;
            }
        }
    }

    public final void setAnimStartListener(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimStartListener = cb;
    }

    public final void setAnimUpdateListener(Function1<? super Float, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mAnimUpdateListener = cb;
    }

    public void setLoop(boolean z) {
        this.mAnimMode = z ? AnimMode.b : AnimMode.d;
    }

    public final void setMAnimMode(AnimMode animMode) {
        Intrinsics.checkNotNullParameter(animMode, "<set-?>");
        this.mAnimMode = animMode;
    }

    public final void setMAnimStatus(AnimaStatus animaStatus) {
        Intrinsics.checkNotNullParameter(animaStatus, "<set-?>");
        this.mAnimStatus = animaStatus;
    }

    public final void setPlayMainLooper(boolean z) {
        this.isPlayMainLooper = z;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0399nc
    public void setSpeed(float f) {
        this.mAnimSpeed = f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0399nc
    public void stop() {
        this.mAnimStatus = AnimaStatus.d;
        reset();
    }

    public final void switchAnimIndex(int i) {
        this.mAnimStatus = AnimaStatus.b;
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            b bVar = arrayList.get(i2);
            i2++;
            C0641w3 coeExpressions = bVar.l.getCoeExpressions();
            HashMap map = coeExpressions.a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    coeExpressions.b.g((String) entry.getKey(), ((String[]) entry.getValue())[i]);
                }
            }
        }
        pause();
    }

    public void updateExpr() {
        ArrayList<b> arrayList = this.mAnimLines;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            b bVar = arrayList.get(i);
            i++;
            b bVar2 = bVar;
            for (InterfaceC0232hc interfaceC0232hc : bVar2.h) {
                interfaceC0232hc.setCacheValue(bVar2.a(interfaceC0232hc));
            }
        }
    }

    public final void stop(boolean z) {
        this.mAnimStatus = AnimaStatus.d;
        if (z) {
            reset();
        }
    }

    public final void play(boolean z) {
        AnimaStatus animaStatus = this.mAnimStatus;
        AnimaStatus animaStatus2 = AnimaStatus.b;
        if (animaStatus != animaStatus2) {
            if (z) {
                Choreographer.getInstance().postFrameCallback(this.frameCb);
            }
            this.mAnimStatusChanged = true;
        }
        this.mAnimStatus = animaStatus2;
    }

    public /* synthetic */ Animator(AnimatorValue animatorValue, C0641w3 c0641w3, InterfaceC0260ic interfaceC0260ic, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(animatorValue, c0641w3, (i & 4) != 0 ? null : interfaceC0260ic);
    }
}
