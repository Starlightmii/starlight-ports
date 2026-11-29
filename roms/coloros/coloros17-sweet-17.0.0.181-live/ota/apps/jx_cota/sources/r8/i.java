package r8;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.cota.main.activity.GuideActivity;

/* JADX INFO: loaded from: classes.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8560b;

    public /* synthetic */ i(Context context, int i7) {
        this.f8559a = i7;
        this.f8560b = context;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f8559a) {
            case 0:
                Context context = this.f8560b;
                if (context instanceof GuideActivity) {
                    ((GuideActivity) context).P = null;
                }
                break;
            case 1:
                Context context2 = this.f8560b;
                if (context2 instanceof GuideActivity) {
                    ((GuideActivity) context2).P = null;
                }
                break;
            default:
                Context context3 = this.f8560b;
                if (context3 instanceof GuideActivity) {
                    ((GuideActivity) context3).P = null;
                }
                break;
        }
    }
}
