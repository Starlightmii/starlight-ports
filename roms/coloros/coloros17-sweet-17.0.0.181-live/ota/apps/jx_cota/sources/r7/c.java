package r7;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.appcompat.R$color;
import androidx.appcompat.app.l0;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a4;
import com.oplus.anim.l;
import com.oplus.anim.t;
import e0.d;
import g3.j;
import g3.k;
import i0.g0;
import i0.i1;
import i0.o0;
import i0.u;
import i0.z0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.zip.ZipInputStream;
import u7.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements u, d, com.google.android.material.button.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8511a;

    public /* synthetic */ c(Object obj) {
        this.f8511a = obj;
    }

    public static c e(int i7, int i10, int i11) {
        return new c(AccessibilityNodeInfo.CollectionInfo.obtain(i7, i10, false, i11));
    }

    @Override // g3.k
    public int a(byte[] bArr, int i7) throws j {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7 && (i11 = ((InputStream) this.f8511a).read(bArr, i10, i7 - i10)) != -1) {
            i10 += i11;
        }
        if (i10 == 0 && i11 == -1) {
            throw new j();
        }
        return i10;
    }

    @Override // g3.k
    public short b() throws IOException {
        int i7 = ((InputStream) this.f8511a).read();
        if (i7 != -1) {
            return (short) i7;
        }
        throw new j();
    }

    @Override // g3.k
    public int c() {
        return b() | (b() << 8);
    }

    public l d(Context context, String str, InputStream inputStream, String str2, String str3) {
        l lVarF;
        a aVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        boolean zContains = str2.contains("application/zip");
        b bVar = (b) this.f8511a;
        if (zContains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || f.f(str.split("\\?")[0], ".lottie")) {
            u7.c.a();
            a aVar2 = a.ZIP;
            lVarF = str3 != null ? t.f(context, new ZipInputStream(new FileInputStream(bVar.g(str, inputStream, aVar2))), str) : t.f(context, new ZipInputStream(inputStream), null);
            aVar = aVar2;
        } else {
            u7.c.a();
            aVar = a.JSON;
            lVarF = str3 != null ? t.c(new FileInputStream(bVar.g(str, inputStream, aVar).getAbsolutePath()), str) : t.c(inputStream, null);
        }
        if (str3 != null && lVarF.f5209a != null) {
            File file = new File(bVar.f(), b.e(str, aVar, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            u7.c.a();
            if (!zRenameTo) {
                u7.c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return lVarF;
    }

    @Override // i0.u
    public i1 onApplyWindowInsets(View view, i1 i1Var) {
        boolean z10;
        i1 i1VarB;
        boolean z11;
        int iD = i1Var.d();
        l0 l0Var = (l0) this.f8511a;
        l0Var.getClass();
        int iD2 = i1Var.d();
        ActionBarContextView actionBarContextView = l0Var.f393t;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l0Var.f393t.getLayoutParams();
            boolean z12 = true;
            if (l0Var.f393t.isShown()) {
                if (l0Var.f378a0 == null) {
                    l0Var.f378a0 = new Rect();
                    l0Var.f379b0 = new Rect();
                }
                Rect rect = l0Var.f378a0;
                Rect rect2 = l0Var.f379b0;
                rect.set(i1Var.b(), i1Var.d(), i1Var.c(), i1Var.a());
                a4.a(l0Var.f398y, rect, rect2);
                int i7 = rect.top;
                int i10 = rect.left;
                int i11 = rect.right;
                ViewGroup viewGroup = l0Var.f398y;
                WeakHashMap weakHashMap = o0.f6329a;
                i1 i1VarA = g0.a(viewGroup);
                int iB = i1VarA == null ? 0 : i1VarA.b();
                int iC = i1VarA == null ? 0 : i1VarA.c();
                if (marginLayoutParams.topMargin == i7 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i7;
                    marginLayoutParams.leftMargin = i10;
                    marginLayoutParams.rightMargin = i11;
                    z11 = true;
                }
                Context context = l0Var.f383i;
                if (i7 <= 0 || l0Var.A != null) {
                    View view2 = l0Var.A;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i12 = marginLayoutParams2.height;
                        int i13 = marginLayoutParams.topMargin;
                        if (i12 != i13 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i13;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            l0Var.A.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    l0Var.A = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    l0Var.f398y.addView(l0Var.A, -1, layoutParams);
                }
                View view4 = l0Var.A;
                z12 = view4 != null;
                if (z12 && view4.getVisibility() != 0) {
                    View view5 = l0Var.A;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? y.b.a(context, R$color.abc_decor_view_status_guard_light) : y.b.a(context, R$color.abc_decor_view_status_guard));
                }
                if (!l0Var.F && z12) {
                    iD2 = 0;
                }
                boolean z13 = z12;
                z12 = z11;
                z10 = z13;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                l0Var.f393t.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = l0Var.A;
        if (view6 != null) {
            view6.setVisibility(z10 ? 0 : 8);
        }
        if (iD != iD2) {
            int iB2 = i1Var.b();
            int iC2 = i1Var.c();
            int iA = i1Var.a();
            z0 z0Var = new z0(i1Var);
            z0Var.c(a0.f.a(iB2, iD2, iC2, iA));
            i1VarB = z0Var.b();
        } else {
            i1VarB = i1Var;
        }
        return o0.f(view, i1VarB);
    }

    @Override // e0.d
    public void onCancel() {
        ((androidx.transition.u) this.f8511a).cancel();
    }

    @Override // g3.k
    public long skip(long j) throws IOException {
        if (j < 0) {
            return 0L;
        }
        long j3 = j;
        while (j3 > 0) {
            InputStream inputStream = (InputStream) this.f8511a;
            long jSkip = inputStream.skip(j3);
            if (jSkip > 0) {
                j3 -= jSkip;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                j3--;
            }
        }
        return j - j3;
    }

    public c(Context context) {
        this.f8511a = new b3.d(context);
    }

    public c(b bVar, r2.b bVar2) {
        this.f8511a = bVar;
    }

    public c(AssetManager assetManager, Executor executor, y0.c cVar, String str, File file) {
        this.f8511a = cVar;
    }
}
