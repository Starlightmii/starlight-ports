package a8;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.list.COUIListView;
import com.coui.appcompat.progressbar.COUICircleProgressBar;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.coui.appcompat.statement.COUIFullPageStatement;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.service.CotaService;
import i0.o0;
import java.lang.ref.ReferenceQueue;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f159b;

    public /* synthetic */ m() {
        this.f158a = 17;
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        View viewD;
        int width;
        switch (this.f158a) {
            case 0:
                int i7 = DownloadActivity.d0;
                ((DownloadActivity) this.f159b).x(false);
                return;
            case 1:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e10) {
                    if (!TextUtils.equals(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e10;
                    }
                    return;
                }
            case 2:
                androidx.core.widget.h hVar = (androidx.core.widget.h) this.f159b;
                if (hVar.f1330o) {
                    boolean z10 = hVar.f1328m;
                    androidx.core.widget.a aVar = hVar.f1318a;
                    if (z10) {
                        hVar.f1328m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f1310e = jCurrentAnimationTimeMillis;
                        aVar.f1312g = -1L;
                        aVar.f1311f = jCurrentAnimationTimeMillis;
                        aVar.f1313h = 0.5f;
                    }
                    if ((aVar.f1312g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f1312g + ((long) aVar.f1314i)) || !hVar.e()) {
                        hVar.f1330o = false;
                        return;
                    }
                    boolean z11 = hVar.f1329n;
                    ListView listView = hVar.f1320c;
                    if (z11) {
                        hVar.f1329n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f1311f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - aVar.f1311f;
                    aVar.f1311f = jCurrentAnimationTimeMillis2;
                    hVar.f1332q.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.d));
                    WeakHashMap weakHashMap = o0.f6329a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 3:
                synchronized (((androidx.lifecycle.a0) this.f159b).f1676a) {
                    obj = ((androidx.lifecycle.a0) this.f159b).f1680f;
                    ((androidx.lifecycle.a0) this.f159b).f1680f = androidx.lifecycle.a0.f1675k;
                    break;
                }
                ((androidx.lifecycle.a0) this.f159b).e(obj);
                return;
            case 4:
                com.bumptech.glide.l lVar = (com.bumptech.glide.l) this.f159b;
                lVar.f2942c.c(lVar);
                return;
            case 5:
                ((COUICircleProgressBar) this.f159b).sendAccessibilityEvent(4);
                return;
            case 6:
                ((COUICircularProgressBar) this.f159b).sendAccessibilityEvent(4);
                return;
            case 7:
                ((ViewPager) this.f159b).setScrollState(0);
                return;
            case 8:
                z7.e.k().u(((CotaService) this.f159b).f5277c);
                if (z7.e.k().f11098k == 8) {
                    Context context = ((CotaService) this.f159b).f5277c;
                    z7.e eVarK = z7.e.k();
                    String str = z2.i.c(eVarK.f11099l) + "," + eVarK.f11090a;
                    ArrayMap arrayMap = new ArrayMap();
                    r8.a.c(arrayMap);
                    r8.a.b(arrayMap);
                    boolean zA = r8.a.a(arrayMap);
                    arrayMap.put("download_fail_info", str);
                    a0.c.u(arrayMap, new StringBuilder("report sendPkgDownloadFailEvent : "), "StatisticsUtil");
                    if (zA) {
                        r8.a.a1(context, "cota_status_download_fail", arrayMap);
                    } else {
                        r8.a.Y0(context, "cota_status_download_fail", arrayMap);
                    }
                }
                r8.a.u(1, ((CotaService) this.f159b).f5277c, ((String) ((r8.x) r8.a.f8516f.get(r8.t.b().f8645m)).a("install_from_normal", "pref.install_from")).equals("install_from_guide") ? "bootUp" : "desktop");
                return;
            case 9:
                ((COUILoadingButton) ((androidx.appcompat.widget.d) this.f159b).f678b).f3060j0.start();
                return;
            case 10:
                ((COUISnackBar) this.f159b).d();
                return;
            case 11:
                COUIFullPageStatement cOUIFullPageStatement = (COUIFullPageStatement) this.f159b;
                if (cOUIFullPageStatement.f3948l.getHeight() < cOUIFullPageStatement.f3948l.getMaxHeight()) {
                    cOUIFullPageStatement.f3948l.setOnTouchListener(new com.google.android.material.bottomsheet.k(1));
                    return;
                }
                return;
            case 12:
                ((o0.e) this.f159b).r(0);
                return;
            case 13:
                p0.d dVar = (p0.d) this.f159b;
                int i10 = dVar.f8108b.f7465o;
                int i11 = dVar.f8107a;
                boolean z12 = i11 == 3;
                DrawerLayout drawerLayout = dVar.d;
                if (z12) {
                    viewD = drawerLayout.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i10;
                } else {
                    viewD = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i10;
                }
                if (viewD != null) {
                    if (((!z12 || viewD.getLeft() >= width) && (z12 || viewD.getLeft() <= width)) || drawerLayout.g(viewD) != 0) {
                        return;
                    }
                    p0.c cVar = (p0.c) viewD.getLayoutParams();
                    dVar.f8108b.u(viewD, width, viewD.getTop());
                    cVar.f8106c = true;
                    drawerLayout.invalidate();
                    View viewD2 = drawerLayout.d(i11 == 3 ? 5 : 3);
                    if (viewD2 != null) {
                        drawerLayout.b(viewD2);
                    }
                    if (drawerLayout.f1358q) {
                        return;
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        drawerLayout.getChildAt(i12).dispatchTouchEvent(motionEventObtain2);
                    }
                    motionEventObtain2.recycle();
                    drawerLayout.f1358q = true;
                    return;
                }
                return;
            case 14:
                Carousel carousel = (Carousel) this.f159b;
                carousel.f911o.setProgress(0.0f);
                carousel.getClass();
                carousel.getClass();
                int i13 = carousel.f910n;
                throw null;
            case 15:
                ((COUIMaxHeightNestedScrollView) this.f159b).requestLayout();
                return;
            case 16:
                r8.b bVar = (r8.b) this.f159b;
                bVar.f8521b.getDecorView().setSystemUiVisibility(bVar.f8522c);
                return;
            case 17:
                View view = (View) this.f159b;
                if (view != null) {
                    view.requestLayout();
                    this.f159b = null;
                    return;
                }
                return;
            case 18:
                s4.s sVar = (s4.s) ((i5.c) this.f159b).f6373b;
                sVar.f8961t = sVar.f8944a.getHeight();
                return;
            case 19:
                COUIListView cOUIListView = (COUIListView) this.f159b;
                if (cOUIListView.mUpScroll) {
                    cOUIListView.setSelectionFromTop(cOUIListView.getFirstVisiblePosition() - 1, -cOUIListView.getPaddingTop());
                    return;
                } else {
                    cOUIListView.a(cOUIListView.getLastVisiblePosition() + 1, cOUIListView.getPaddingBottom());
                    return;
                }
            case 20:
                ((x4.j) this.f159b).g();
                return;
            case 21:
                Process.setThreadPriority(10);
                ((Runnable) this.f159b).run();
                return;
            default:
                t8.a aVar2 = (t8.a) this.f159b;
                aVar2.getClass();
                while (true) {
                    try {
                        aVar2.f((z2.a) ((ReferenceQueue) aVar2.f9425c).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
        }
    }

    public /* synthetic */ m(int i7, Object obj) {
        this.f158a = i7;
        this.f159b = obj;
    }
}
