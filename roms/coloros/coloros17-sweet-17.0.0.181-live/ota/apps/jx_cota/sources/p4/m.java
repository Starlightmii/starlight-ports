package p4;

import android.content.DialogInterface;
import com.oplus.anim.EffectiveAnimationView;

/* JADX INFO: loaded from: classes.dex */
public final class m implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2.c f8181a;

    public m(j2.c cVar) {
        this.f8181a = cVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        j2.c cVar = this.f8181a;
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) cVar.f6446e;
        cVar.getClass();
        effectiveAnimationView.setRepeatCount(-1);
        ((EffectiveAnimationView) cVar.f6446e).e();
        cVar.getClass();
    }
}
