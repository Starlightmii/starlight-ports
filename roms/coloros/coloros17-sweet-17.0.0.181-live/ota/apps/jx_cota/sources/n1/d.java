package n1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.View;
import android.widget.TextView;
import androidx.emoji2.text.o;
import androidx.emoji2.text.w;
import b4.v;
import com.airbnb.lottie.b0;
import com.bumptech.glide.load.data.n;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.cota.main.activity.GuideActivity;
import d3.d0;
import d3.e0;
import d3.g;
import d3.s;
import d3.t;
import d3.y;
import j0.j;
import j0.r;
import ja.p;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.zip.ZipInputStream;
import ra.i;
import w9.k;
import wa.e;
import wa.f;
import x4.y0;
import z2.m;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.coui.appcompat.checkbox.a, o, r, t, g, d0, e, v, t3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7224b;

    public /* synthetic */ d(int i7, Object obj) {
        this.f7223a = i7;
        this.f7224b = obj;
    }

    @Override // d3.g
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // androidx.emoji2.text.o
    public Object b() {
        return this;
    }

    @Override // androidx.emoji2.text.o
    public boolean c(CharSequence charSequence, int i7, int i10, w wVar) {
        if (!TextUtils.equals(charSequence.subSequence(i7, i10), (String) this.f7224b)) {
            return true;
        }
        wVar.f1422c = (wVar.f1422c & 3) | 4;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // wa.e
    public Object collect(f fVar, aa.f fVar2) throws Throwable {
        wa.a aVar;
        xa.e eVar;
        if (fVar2 instanceof wa.a) {
            aVar = (wa.a) fVar2;
            int i7 = aVar.d;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                aVar.d = i7 - Integer.MIN_VALUE;
            } else {
                aVar = new wa.a(this, fVar2);
            }
        } else {
            aVar = new wa.a(this, fVar2);
        }
        Object obj = aVar.f10216b;
        ba.a aVar2 = ba.a.f2642a;
        int i10 = aVar.d;
        k kVar = k.f10214a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = aVar.f10215a;
            try {
                i.n(obj);
                eVar.releaseIntercepted();
                return kVar;
            } catch (Throwable th) {
                th = th;
                eVar.releaseIntercepted();
                throw th;
            }
        }
        i.n(obj);
        xa.e eVar2 = new xa.e(fVar, aVar.getContext());
        try {
            aVar.f10215a = eVar2;
            aVar.d = 1;
            try {
                Object objInvoke = ((p) this.f7224b).invoke(eVar2, aVar);
                if (objInvoke != aVar2) {
                    objInvoke = kVar;
                }
                if (objInvoke == aVar2) {
                    return aVar2;
                }
                eVar = eVar2;
                eVar.releaseIntercepted();
                return kVar;
            } catch (Throwable th2) {
                th = th2;
                eVar = eVar2;
                eVar.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // d3.g
    public Object d(Resources resources, int i7, Resources.Theme theme) {
        return resources.openRawResourceFd(i7);
    }

    @Override // d3.d0
    public com.bumptech.glide.load.data.e e(Uri uri) {
        return new n(1, uri, (ContentResolver) this.f7224b);
    }

    @Override // com.coui.appcompat.checkbox.a
    public void f(int i7) {
        GuideActivity guideActivity = (GuideActivity) this.f7224b;
        if (i7 == 0) {
            guideActivity.C.setEnabled(false);
        } else {
            guideActivity.C.setEnabled(true);
        }
    }

    @Override // b4.v
    public void g(b4.f fVar, boolean z10, float f2, float f10) {
        t8.a aVar;
        if (z10 || (aVar = ((y0) this.f7224b).f10474q) == null) {
            return;
        }
        aVar.t();
    }

    @Override // t3.a
    public Object h() {
        m mVar = (m) this.f7224b;
        return new z2.r(mVar.f10975a, mVar.f10976b, mVar.f10977c, mVar.d, mVar.f10978e, mVar.f10979f, mVar.f10980g);
    }

    @Override // d3.g
    public void i(Object obj) throws IOException {
        ((AssetFileDescriptor) obj).close();
    }

    public b0 j(Context context, String str, InputStream inputStream, String str2, String str3) {
        b0 b0VarF;
        b bVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        boolean zContains = str2.contains("application/zip");
        c cVar = (c) this.f7224b;
        if (zContains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            q1.b.a();
            b bVar2 = b.ZIP;
            b0VarF = str3 != null ? com.airbnb.lottie.o.f(context, new ZipInputStream(new FileInputStream(cVar.c(str, inputStream, bVar2))), str) : com.airbnb.lottie.o.f(context, new ZipInputStream(inputStream), null);
            bVar = bVar2;
        } else {
            q1.b.a();
            bVar = b.JSON;
            b0VarF = str3 != null ? com.airbnb.lottie.o.c(new FileInputStream(cVar.c(str, inputStream, bVar).getAbsolutePath()), str) : com.airbnb.lottie.o.c(inputStream, null);
        }
        if (str3 != null && b0VarF.f2786a != null) {
            File file = new File(cVar.b(), c.a(str, bVar, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            q1.b.a();
            if (!zRenameTo) {
                q1.b.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return b0VarF;
    }

    @Override // d3.t
    public s n(y yVar) {
        switch (this.f7223a) {
            case 6:
                return new d3.b((Context) this.f7224b, this);
            case 7:
                return new d3.b((Resources) this.f7224b, yVar.a(Uri.class, InputStream.class));
            default:
                return new e0(this);
        }
    }

    @Override // j0.r
    public boolean perform(View view, j jVar) {
        int currentItem = ((COUIViewPager2) view).getCurrentItem() - 1;
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) ((androidx.emoji2.text.t) this.f7224b).f1415e;
        if (cOUIViewPager2.f4101s) {
            cOUIViewPager2.c(currentItem);
        }
        return true;
    }

    public d(c cVar, w6.e eVar) {
        this.f7223a = 0;
        this.f7224b = cVar;
    }

    public d(Context context, o5.b bVar) {
        this.f7223a = 9;
        this.f7224b = new GestureDetector(context, bVar, null);
    }

    public d(int i7) {
        this.f7223a = i7;
        switch (i7) {
            case 4:
                this.f7224b = new HashMap();
                break;
            default:
                this.f7224b = new ArrayDeque();
                break;
        }
    }

    public d(TextView textView) {
        this.f7223a = 11;
        this.f7224b = new s0.g(textView);
    }
}
