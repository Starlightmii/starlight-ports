package ab;

import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.AtomAgent;
import com.oplus.drs.statistics.agent.CommonAgent;
import com.oplus.drs.statistics.data.CommonBean;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CommonBean f210b;
    public final /* synthetic */ OplusTrack c;

    public /* synthetic */ e(OplusTrack oplusTrack, CommonBean commonBean, int i9) {
        this.f209a = i9;
        this.c = oplusTrack;
        this.f210b = commonBean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f209a) {
            case 0:
                CommonBean commonBean = this.f210b;
                CommonAgent.recordCommon(commonBean.getContext(), this.c.f7757a, commonBean);
                break;
            default:
                CommonBean commonBean2 = this.f210b;
                AtomAgent.recordAtomCommon(commonBean2.getContext(), this.c.f7757a, commonBean2);
                break;
        }
    }
}
