package com.oplus.systemui.plugins.r8;

import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.uah.UAHResClient;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public final class Y6 extends AbstractC0329kq {
    public final /* synthetic */ int a;
    public final Object b;

    public Y6() {
        this.a = 0;
        this.b = new ArrayList(3);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void a(int i) {
        UAHResClient uAHResClient;
        switch (this.a) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) this.b;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((AbstractC0329kq) obj).a(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                com.oplus.systemui.plugins.shared.template.section.media.e1 e1Var = (com.oplus.systemui.plugins.shared.template.section.media.e1) this.b;
                e1Var.r.getClass();
                e1Var.z = i != 0;
                com.oplus.systemui.plugins.seedling.data.interactor.a aVar = e1Var.D;
                ViewPager2 viewPager2 = e1Var.s;
                if (i == 0) {
                    viewPager2.removeCallbacks(aVar);
                    e1Var.t();
                    int i3 = e1Var.C;
                    if (i3 > 0 && (uAHResClient = UAHResClient.get(com.oplus.systemui.plugins.common.util.o.class)) != null) {
                        uAHResClient.release(i3);
                    }
                    e1Var.C = -1;
                    return;
                }
                if (i == 1) {
                    e1Var.C = com.oplus.systemui.plugins.common.util.o.a();
                    viewPager2.removeCallbacks(aVar);
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    viewPager2.removeCallbacks(aVar);
                    viewPager2.postDelayed(aVar, 500L);
                    return;
                }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void b(float f, int i, int i2) {
        switch (this.a) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) this.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((AbstractC0329kq) obj).b(f, i, i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                final com.oplus.systemui.plugins.shared.template.section.media.e1 e1Var = (com.oplus.systemui.plugins.shared.template.section.media.e1) this.b;
                e1Var.r.a(f, i);
                float fAbs = Math.abs(f - 0.5f) / 0.5f;
                com.oplus.systemui.plugins.shared.template.section.media.b1 b1Var = e1Var.t;
                if (b1Var.getItemCount() <= 1) {
                    e1Var.t();
                    return;
                }
                if (b1Var.getItemCount() <= 1) {
                    fAbs = 1.0f;
                }
                final float f2 = fAbs > 0.7f ? 0.8f + (((fAbs - 0.7f) * 0.19999999f) / 0.3f) : 0.8f;
                final float f3 = fAbs > 0.7f ? (1.0f - fAbs) / 0.3f : 1.0f;
                float f4 = e1Var.A;
                ViewPager2 viewPager2 = e1Var.s;
                if (f2 != f4) {
                    e1Var.A = f2;
                    final int i4 = 0;
                    viewPager2.post(new Runnable() { // from class: com.oplus.systemui.plugins.shared.template.section.media.Z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i4) {
                                case 0:
                                    e1Var.s(f2);
                                    break;
                                default:
                                    e1Var.v(f2);
                                    break;
                            }
                        }
                    });
                }
                if (f3 == e1Var.B) {
                    return;
                }
                e1Var.B = f3;
                final int i5 = 1;
                viewPager2.post(new Runnable() { // from class: com.oplus.systemui.plugins.shared.template.section.media.Z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                e1Var.s(f3);
                                break;
                            default:
                                e1Var.v(f3);
                                break;
                        }
                    }
                });
                return;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void c(int i) {
        switch (this.a) {
            case 0:
                try {
                    ArrayList arrayList = (ArrayList) this.b;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((AbstractC0329kq) obj).c(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                com.oplus.systemui.plugins.shared.template.section.media.e1 e1Var = (com.oplus.systemui.plugins.shared.template.section.media.e1) this.b;
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerMultiCardPage", AbstractC0517rj.g(i, e1Var.s.getCurrentItem(), "Page selected: ", "  viewPager selected: "), null, 8);
                e1Var.u();
                e1Var.r.c.x = i;
                if (e1Var.u) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("index", i);
                com.oplus.systemui.plugins.shared.template.animator.page.d dVar = e1Var.v;
                if (dVar != null) {
                    dVar.onStatusChanged("onMediaIndexChanged", bundle);
                    return;
                }
                return;
        }
    }

    public Y6(com.oplus.systemui.plugins.shared.template.section.media.e1 e1Var) {
        this.a = 1;
        this.b = e1Var;
    }
}
