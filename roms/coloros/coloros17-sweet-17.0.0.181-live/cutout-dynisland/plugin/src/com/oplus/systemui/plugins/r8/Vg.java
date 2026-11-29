package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.util.Log;
import android.view.MenuItem;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.airbnb.lottie.network.FileExtension;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.vfxsdk.naive.coe.engine.Pass;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Vg implements InterfaceC0427oc, Zf, K7, InterfaceC0622vc, Li, InterfaceC0359m0 {
    public final /* synthetic */ int b;
    public Object c;

    public /* synthetic */ Vg(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public static String h(String str, FileExtension fileExtension, boolean z) {
        String str2 = z ? ".temp" + fileExtension.extension : fileExtension.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - str2.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return com.heytap.log.a.C("lottie_cache_", strReplaceAll, str2);
    }

    @Override // com.oplus.systemui.plugins.r8.Li
    public void a(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.c).setResultCode(i);
    }

    @Override // com.oplus.systemui.plugins.r8.Li
    public void b() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void c(C0142e6 c0142e6, String key, Float value, int i) {
        switch (this.b) {
            case 5:
                AbstractC0594uc.J(this, key, value);
                break;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((com.oplus.vfxsdk.rsview.a) this.c).k(value, i, key);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public void d(MenuC0069bg menuC0069bg) {
        Wg wg = ((ActionMenuView) this.c).v;
        if (wg != null) {
            wg.d(menuC0069bg);
        }
    }

    public void e(Path path) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0662wo c0662wo = (C0662wo) arrayList.get(size);
            com.heytap.log.core.a aVar = AbstractC0579tp.a;
            if (c0662wo != null && !c0662wo.a) {
                AbstractC0579tp.a(path, c0662wo.d.k() / 100.0f, c0662wo.e.k() / 100.0f, c0662wo.f.k() / 360.0f);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void f(Object value, String key) {
        switch (this.b) {
            case 5:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((Pass) this.c).setParameter(key, value);
                break;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((com.oplus.vfxsdk.rsview.a) this.c).k(value, 0, key);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public boolean g(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        InterfaceC0359m0 interfaceC0359m0 = ((ActionMenuView) this.c).A;
        if (interfaceC0359m0 == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((Vg) interfaceC0359m0).c).H.c).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public File i(String str) {
        File file = new File(j(), h(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(j(), h(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(j(), h(str, FileExtension.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public File j() {
        com.oplus.systemui.livealert.seedling.source.e eVar = (com.oplus.systemui.livealert.seedling.source.e) this.c;
        eVar.getClass();
        File file = new File(((Context) eVar.a).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0427oc
    public Object k(C0142e6 c0142e6, String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        AbstractC0163f abstractC0163f = (AbstractC0163f) this.c;
        if (abstractC0163f instanceof Xh) {
            return ((Xh) abstractC0163f).c;
        }
        return abstractC0163f instanceof Zh ? ((Zh) abstractC0163f).c : new Object();
    }

    public File l(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(j(), h(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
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

    public /* synthetic */ Vg(int i, boolean z) {
        this.b = i;
    }

    public Vg(int i) {
        this.b = i;
        switch (i) {
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                this.c = new CopyOnWriteArrayList();
                new HashMap();
                break;
            default:
                this.c = new ArrayList();
                break;
        }
    }

    public Vg(Context context, String str) {
        SharedPreferences sharedPreferences;
        this.b = 11;
        try {
            sharedPreferences = context.getApplicationContext().getSharedPreferences(str.length() == 0 ? "drs_default_sp" : str, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        this.c = sharedPreferences;
    }

    public Vg(EditText editText) {
        this.b = 10;
        this.c = new C0667x1(editText, 10);
    }
}
