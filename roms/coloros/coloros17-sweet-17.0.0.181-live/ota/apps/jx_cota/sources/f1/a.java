package f1;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;
import q1.f;
import u7.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Paint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5659a;

    public /* synthetic */ a(int i7) {
        this.f5659a = i7;
    }

    private final void a(LocaleList localeList) {
    }

    private final void b(LocaleList localeList) {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i7) {
        switch (this.f5659a) {
            case 0:
                PointF pointF = f.f8409a;
                super.setAlpha(Math.max(0, Math.min(255, i7)));
                break;
            case 1:
                PointF pointF2 = e.f9682a;
                super.setAlpha(Math.max(0, Math.min(255, i7)));
                break;
            default:
                super.setAlpha(i7);
                break;
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
        switch (this.f5659a) {
            case 0:
            case 1:
                break;
            default:
                super.setTextLocales(localeList);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i7, int i10) {
        super(i7);
        this.f5659a = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i7, PorterDuff.Mode mode) {
        super(1);
        this.f5659a = i7;
        switch (i7) {
            case 1:
                super(1);
                setXfermode(new PorterDuffXfermode(mode));
                break;
            default:
                setXfermode(new PorterDuffXfermode(mode));
                break;
        }
    }
}
