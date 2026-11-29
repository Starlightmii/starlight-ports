package defpackage;

import androidx.core.widget.ContentLoadingProgressBar;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class m5 implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ ContentLoadingProgressBar b;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.setVisibility(8);
                break;
            default:
                ContentLoadingProgressBar contentLoadingProgressBar = this.b;
                System.currentTimeMillis();
                contentLoadingProgressBar.setVisibility(0);
                break;
        }
    }
}
