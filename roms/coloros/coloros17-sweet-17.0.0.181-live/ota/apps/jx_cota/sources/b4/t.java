package b4;

import com.coui.appcompat.button.COUIButton;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements y3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2608b;

    public /* synthetic */ t(int i7, Object obj) {
        this.f2607a = i7;
        this.f2608b = obj;
    }

    @Override // y3.b
    public final void a(o oVar) {
        Object obj = this.f2608b;
        switch (this.f2607a) {
            case 0:
                u.s((u) obj, oVar);
                break;
            default:
                int i7 = COUIButton.T;
                COUIButton cOUIButton = (COUIButton) obj;
                cOUIButton.getClass();
                cOUIButton.setTranslationX(oVar.a());
                cOUIButton.setTranslationY(oVar.b());
                cOUIButton.setScaleX(oVar.f2588c);
                cOUIButton.setScaleY(oVar.d);
                break;
        }
    }
}
