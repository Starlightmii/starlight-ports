package a8;

import android.content.DialogInterface;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.cota.main.activity.GuideActivity;

/* JADX INFO: loaded from: classes.dex */
public final class y implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f182b;

    public /* synthetic */ y(int i7, Object obj) {
        this.f181a = i7;
        this.f182b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f181a) {
            case 0:
                ((GuideActivity) this.f182b).P = null;
                break;
            case 1:
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) ((j2.c) this.f182b).f6446e;
                effectiveAnimationView.f5120n = false;
                effectiveAnimationView.j.j();
                break;
            default:
                ((r8.q) this.f182b).f8599a = false;
                break;
        }
    }
}
