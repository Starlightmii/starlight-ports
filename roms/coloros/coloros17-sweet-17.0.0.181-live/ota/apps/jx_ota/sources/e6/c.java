package e6;

import com.google.android.material.progressindicator.BaseProgressIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProgressIndicator f8637b;

    public /* synthetic */ c(BaseProgressIndicator baseProgressIndicator, int i9) {
        this.f8636a = i9;
        this.f8637b = baseProgressIndicator;
    }

    public final void a() {
        switch (this.f8636a) {
            case 0:
                BaseProgressIndicator baseProgressIndicator = this.f8637b;
                baseProgressIndicator.setIndeterminate(false);
                baseProgressIndicator.b(baseProgressIndicator.f5668b);
                break;
            default:
                BaseProgressIndicator baseProgressIndicator2 = this.f8637b;
                if (!baseProgressIndicator2.f5670f) {
                    baseProgressIndicator2.setVisibility(baseProgressIndicator2.f5671g);
                }
                break;
        }
    }
}
