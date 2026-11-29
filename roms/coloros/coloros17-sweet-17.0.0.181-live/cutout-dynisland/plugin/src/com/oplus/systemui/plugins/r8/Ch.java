package com.oplus.systemui.plugins.r8;

import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.AtomAgent;
import com.oplus.drs.statistics.agent.CommonAgent;
import com.oplus.drs.statistics.data.CommonBean;

/* JADX INFO: loaded from: classes.dex */
public final class Ch implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ CommonBean c;
    public final /* synthetic */ OplusTrack d;

    public /* synthetic */ Ch(OplusTrack oplusTrack, CommonBean commonBean, int i) {
        this.b = i;
        this.d = oplusTrack;
        this.c = commonBean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                CommonBean commonBean = this.c;
                CommonAgent.recordCommon(commonBean.getContext(), this.d.a, commonBean);
                break;
            default:
                CommonBean commonBean2 = this.c;
                AtomAgent.recordAtomCommon(commonBean2.getContext(), this.d.a, commonBean2);
                break;
        }
    }
}
