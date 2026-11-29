package androidx.fragment.app;

import com.oplus.otaui.activity.AgreementActivity;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f1661b;
    public androidx.view.j c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1662e;

    public d0(boolean z10) {
        this.f1661b = new CopyOnWriteArrayList();
        this.f1660a = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(AgreementActivity agreementActivity) {
        this(true);
        this.d = 1;
        this.f1662e = agreementActivity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(k0 k0Var) {
        this(false);
        this.d = 0;
        this.f1662e = k0Var;
    }
}
