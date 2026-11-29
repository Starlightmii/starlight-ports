package n1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import b4.f;
import b4.v;
import com.bumptech.glide.load.data.e;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.cota.main.activity.GuideActivity;
import d3.b0;
import d3.d0;
import d3.e0;
import d3.s;
import d3.t;
import d3.y;
import h6.h;
import j0.r;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import x4.y0;
import z2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.coui.appcompat.checkbox.a, r, t, d0, h, v, t3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7222b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f7221a = i7;
        this.f7222b = obj;
    }

    public static String a(String str, b bVar, boolean z10) {
        String strConcat = bVar.f7220a;
        if (z10) {
            strConcat = ".temp".concat(strConcat);
        }
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strConcat.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b10 : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b10)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return a0.c.o("lottie_cache_", strReplaceAll, strConcat);
    }

    public File b() {
        a9.a aVar = (a9.a) this.f7222b;
        aVar.getClass();
        File file = new File(((Context) aVar.f186b).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public File c(String str, InputStream inputStream, b bVar) throws IOException {
        File file = new File(b(), a(str, bVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i7);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // d3.d0
    public e e(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f7222b, uri, 1);
    }

    @Override // com.coui.appcompat.checkbox.a
    public void f(int i7) {
        GuideActivity guideActivity = (GuideActivity) this.f7222b;
        if (i7 == 0) {
            guideActivity.J.setEnabled(false);
        } else {
            guideActivity.J.setEnabled(true);
        }
    }

    @Override // b4.v
    public void g(f fVar, boolean z10, float f2, float f10) {
        t8.a aVar;
        if (z10 || (aVar = ((y0) this.f7222b).f10474q) == null) {
            return;
        }
        aVar.s();
    }

    @Override // t3.a
    public Object h() {
        com.google.android.material.slider.a aVar = (com.google.android.material.slider.a) this.f7222b;
        return new j((a.a) aVar.f4669b, (t8.a) aVar.f4670c);
    }

    @Override // d3.t
    public s n(y yVar) {
        switch (this.f7221a) {
            case 5:
                return new d3.c(1, (b0) this.f7222b);
            case 6:
                return new d3.b((Resources) this.f7222b, yVar.a(Uri.class, AssetFileDescriptor.class));
            default:
                return new e0(this);
        }
    }

    @Override // j0.r
    public boolean perform(View view, j0.j jVar) {
        int currentItem = ((COUIViewPager2) view).getCurrentItem() + 1;
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) ((androidx.emoji2.text.t) this.f7222b).f1415e;
        if (cOUIViewPager2.f4101s) {
            cOUIViewPager2.c(currentItem);
        }
        return true;
    }

    public String toString() {
        switch (this.f7221a) {
            case 9:
                return "<" + ((String) this.f7222b) + '>';
            default:
                return super.toString();
        }
    }

    public c(Context context, Handler handler, String str) {
        this.f7221a = 3;
        if ("timeChanged".equals(str) || "networkChanged".equals(str)) {
            this.f7222b = new b8.d();
            return;
        }
        if ("bootReg".equals(str) || "simChanged".equals(str) || (str != null && str.contains("AlarmReceiver"))) {
            this.f7222b = new b8.a();
        } else {
            this.f7222b = null;
        }
    }

    public c(EditText editText) {
        this.f7221a = 12;
        this.f7222b = new r8.y(editText);
    }

    public c(int i7) {
        this.f7221a = i7;
        switch (i7) {
            case 10:
                break;
            default:
                this.f7222b = new b0(7);
                break;
        }
    }
}
