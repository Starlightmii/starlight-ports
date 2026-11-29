package af;

import android.content.Context;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarGroupTransitionController;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.sdk.teenageauth.AcIDTeenageVerifyAgent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f267b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f269f;

    public /* synthetic */ b(AcAccountScheduler acAccountScheduler, String str, String str2, AcCallback acCallback, sf.b bVar) {
        this.f266a = 2;
        this.f267b = acAccountScheduler;
        this.d = str;
        this.f268e = str2;
        this.f269f = acCallback;
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f266a) {
            case 0:
                AcIDTeenageVerifyAgent.lambda$startTeenageVerifyForResult$1((Context) this.f267b, (Context) this.c, (String) this.d, (String) this.f268e, (AcCallback) this.f269f);
                break;
            case 1:
                ((COUIToolbar) this.f267b).lambda$scheduleEditModeButtonGroupSequence$6((Runnable) this.c, (Runnable) this.d, (COUIToolbar.EditModeTitleExitStarter) this.f268e, (ToolbarGroupTransitionController) this.f269f);
                break;
            default:
                AcAccountScheduler.executeAsync$lambda$0((AcAccountScheduler) this.f267b, (String) this.d, (String) this.f268e, (AcCallback) this.f269f, (sf.b) this.c);
                break;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i9) {
        this.f266a = i9;
        this.f267b = obj;
        this.c = obj2;
        this.d = obj3;
        this.f268e = obj4;
        this.f269f = obj5;
    }
}
