package r8;

import com.oplus.cota.main.activity.GuideActivity;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8561b = x1.j.k(b0.f8524c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f8562a = new LinkedHashSet();

    public final void a(int i7) {
        for (a8.r rVar : this.f8562a) {
            g0.a("ResumeDownManager", "result: " + i7);
            switch (rVar.f165a) {
                case 0:
                    int i10 = GuideActivity.f5255g0;
                    GuideActivity guideActivity = (GuideActivity) rVar.f166b;
                    if (!t.b().f8639f) {
                        g0.a("GuideActivity", "query is not from tips");
                    } else if (i7 == -1 || i7 == -3) {
                        guideActivity.d0.sendEmptyMessage(4);
                    } else if (i7 == 0) {
                        guideActivity.d0.sendEmptyMessage(5);
                    } else if (i7 == 1) {
                        guideActivity.d0.sendEmptyMessage(6);
                    } else if (i7 == -2) {
                        guideActivity.d0.sendEmptyMessage(7);
                    }
                    break;
                default:
                    int i11 = c8.c.f2720q;
                    c8.c cVar = (c8.c) rVar.f166b;
                    if (t.b().f8639f) {
                        androidx.appcompat.app.m mVar = cVar.j;
                        if (mVar != null) {
                            mVar.dismiss();
                        }
                        if (i7 == -1 || i7 == -3) {
                            cVar.f2734p.sendEmptyMessage(4);
                        } else if (i7 == 0) {
                            cVar.f2734p.sendEmptyMessage(5);
                        } else if (i7 == 1) {
                            cVar.f2734p.sendEmptyMessage(6);
                        } else if (i7 == -2) {
                            cVar.f2734p.sendEmptyMessage(7);
                        }
                    } else {
                        g0.a("NetWorkingTipsPanelFragment", "query is not from tips");
                    }
                    break;
            }
        }
    }
}
