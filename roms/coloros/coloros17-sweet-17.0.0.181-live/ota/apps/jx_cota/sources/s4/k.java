package s4;

import com.coui.appcompat.edittext.COUIEditText;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIEditText f8933b;

    public /* synthetic */ k(COUIEditText cOUIEditText, int i7) {
        this.f8932a = i7;
        this.f8933b = cOUIEditText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8932a) {
            case 0:
                this.f8933b.setCompoundDrawablesRelative(null, null, null, null);
                break;
            default:
                COUIEditText cOUIEditText = this.f8933b;
                cOUIEditText.setCompoundDrawables(null, null, cOUIEditText.f3252i, null);
                break;
        }
    }
}
