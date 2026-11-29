package a2;

import com.coui.appcompat.edittext.COUIEditText;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIEditText f103b;

    public /* synthetic */ n(COUIEditText cOUIEditText, int i9) {
        this.f102a = i9;
        this.f103b = cOUIEditText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f102a) {
            case 0:
                this.f103b.setCompoundDrawablesRelative(null, null, null, null);
                break;
            default:
                COUIEditText cOUIEditText = this.f103b;
                cOUIEditText.setCompoundDrawables(null, null, cOUIEditText.f3559i, null);
                break;
        }
    }
}
