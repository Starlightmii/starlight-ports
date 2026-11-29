package s6;

import com.google.android.material.progressindicator.BaseProgressIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProgressIndicator f8977b;

    public /* synthetic */ c(BaseProgressIndicator baseProgressIndicator, int i7) {
        this.f8976a = i7;
        this.f8977b = baseProgressIndicator;
    }

    public final void a() {
        switch (this.f8976a) {
            case 0:
                BaseProgressIndicator baseProgressIndicator = this.f8977b;
                baseProgressIndicator.setIndeterminate(false);
                baseProgressIndicator.b(baseProgressIndicator.f4647b);
                break;
            default:
                BaseProgressIndicator baseProgressIndicator2 = this.f8977b;
                if (!baseProgressIndicator2.f4650f) {
                    baseProgressIndicator2.setVisibility(baseProgressIndicator2.f4651g);
                }
                break;
        }
    }
}
