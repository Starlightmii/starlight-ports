package u4;

import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.graphics.OplusPathAdapter;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OplusPathAdapter f9646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ COUILockScreenPwdInputView f9647c;

    public d(COUILockScreenPwdInputView cOUILockScreenPwdInputView) {
        this.f9647c = cOUILockScreenPwdInputView;
        this.f9646b = null;
        int iB = i.b();
        this.f9645a = iB;
        if (iB == 1) {
            this.f9646b = new OplusPathAdapter(cOUILockScreenPwdInputView.F, iB);
        }
    }
}
