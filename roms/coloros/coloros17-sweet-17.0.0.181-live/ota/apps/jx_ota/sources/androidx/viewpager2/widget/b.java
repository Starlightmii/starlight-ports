package androidx.viewpager2.widget;

import com.coui.appcompat.dialog.COUIGuideLayoutContentView;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2392b;

    public b(int i9) {
        this.f2391a = i9;
        switch (i9) {
            case 1:
                this.f2392b = new ArrayList(3);
                break;
            default:
                this.f2392b = new ArrayList(3);
                break;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void a(int i9) {
        switch (this.f2391a) {
            case 0:
                try {
                    Iterator it = ((ArrayList) this.f2392b).iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).a(i9);
                    }
                    return;
                } catch (ConcurrentModificationException e3) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e3);
                }
            case 1:
                try {
                    Iterator it2 = ((ArrayList) this.f2392b).iterator();
                    while (it2.hasNext()) {
                        ((k) it2.next()).a(i9);
                    }
                    return;
                } catch (ConcurrentModificationException e10) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
                }
            default:
                COUIGuideLayoutContentView cOUIGuideLayoutContentView = (COUIGuideLayoutContentView) this.f2392b;
                cOUIGuideLayoutContentView.f3470b.getClass();
                w1.i iVar = cOUIGuideLayoutContentView.c;
                iVar.f13508s = i9;
                if (i9 == 1 || i9 == 0) {
                    iVar.f13507r = iVar.f13501f;
                    return;
                }
                return;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void b(int i9, int i10, float f3) {
        switch (this.f2391a) {
            case 0:
                try {
                    Iterator it = ((ArrayList) this.f2392b).iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).b(i9, i10, f3);
                    }
                    return;
                } catch (ConcurrentModificationException e3) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e3);
                }
            case 1:
                try {
                    Iterator it2 = ((ArrayList) this.f2392b).iterator();
                    while (it2.hasNext()) {
                        ((k) it2.next()).b(i9, i10, f3);
                    }
                    return;
                } catch (ConcurrentModificationException e10) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
                }
            default:
                COUIGuideLayoutContentView cOUIGuideLayoutContentView = (COUIGuideLayoutContentView) this.f2392b;
                cOUIGuideLayoutContentView.f3470b.a(f3, i9);
                w1.i iVar = cOUIGuideLayoutContentView.c;
                int i11 = iVar.f13502g;
                if (i11 <= 1) {
                    return;
                }
                iVar.f13510u = iVar.f13509t;
                float f10 = (i9 + f3) - (i11 - 2);
                iVar.f13509t = f10;
                float fMax = Math.max(0.0f, Math.min(f10, 1.0f));
                iVar.f13509t = fMax;
                float interpolation = w1.i.f13497w.getInterpolation(fMax);
                iVar.f13509t = interpolation;
                if (iVar.f13510u == interpolation) {
                    return;
                }
                iVar.f13499b.k(interpolation);
                int i12 = iVar.f13507r;
                int i13 = iVar.f13502g;
                if (i12 == i13 - 1) {
                    float f11 = iVar.f13509t;
                    if (f11 < 1.0f) {
                        iVar.b(1.0f - f11);
                        return;
                    }
                }
                if (i12 == i13 - 2) {
                    float f12 = iVar.f13509t;
                    if (f12 > 0.0f) {
                        iVar.b(f12);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void c(int i9) {
        switch (this.f2391a) {
            case 0:
                try {
                    Iterator it = ((ArrayList) this.f2392b).iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).c(i9);
                    }
                    return;
                } catch (ConcurrentModificationException e3) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e3);
                }
            case 1:
                try {
                    Iterator it2 = ((ArrayList) this.f2392b).iterator();
                    while (it2.hasNext()) {
                        ((k) it2.next()).c(i9);
                    }
                    return;
                } catch (ConcurrentModificationException e10) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
                }
            default:
                COUIGuideLayoutContentView cOUIGuideLayoutContentView = (COUIGuideLayoutContentView) this.f2392b;
                cOUIGuideLayoutContentView.f3470b.f3644b.x = i9;
                cOUIGuideLayoutContentView.c.f13501f = i9;
                return;
        }
    }

    public b(COUIGuideLayoutContentView cOUIGuideLayoutContentView) {
        this.f2391a = 2;
        this.f2392b = cOUIGuideLayoutContentView;
    }
}
