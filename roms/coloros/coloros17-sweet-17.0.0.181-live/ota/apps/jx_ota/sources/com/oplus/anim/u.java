package com.oplus.anim;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import com.oplus.anim.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7360b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u(Object obj, int i9, Object obj2, Object obj3) {
        this.f7359a = i9;
        this.f7360b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX INFO: Removed unreachable split cross block B:111:0x0182 */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.oplus.anim.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.oplus.anim.l] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [j8.a] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        a aVar;
        ?? lVar;
        Object obj;
        Pair pair;
        j8.b bVar;
        switch (this.f7359a) {
            case 0:
                Context context = (Context) this.f7360b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                Log.d("LOG_Effective", "networkFetcher : context:" + context + ",callers:" + l8.f.d());
                j8.c cVar = re.c.c;
                if (cVar == null) {
                    synchronized (j8.c.class) {
                        try {
                            cVar = re.c.c;
                            if (cVar == null) {
                                Context applicationContext = context.getApplicationContext();
                                j8.b bVar2 = re.c.d;
                                if (bVar2 == null) {
                                    synchronized (j8.b.class) {
                                        try {
                                            bVar = re.c.d;
                                            if (bVar == null) {
                                                bVar = new j8.b(new androidx.emoji2.text.m(applicationContext, 1), 0);
                                                re.c.d = bVar;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    bVar2 = bVar;
                                }
                                new i6.e(19);
                                cVar = new j8.c();
                                cVar.f10402a = bVar2;
                                re.c.c = cVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                j8.c cVar2 = cVar;
                boolean z10 = false;
                z10 = false;
                ?? r6 = 0;
                j8.a aVar2 = null;
                if (str2 != null) {
                    j8.b bVar3 = (j8.b) cVar2.f10402a;
                    try {
                        File fileS = bVar3.s();
                        FileExtension fileExtension = FileExtension.JSON;
                        File file = new File(fileS, j8.b.h(str, fileExtension, false));
                        if (!file.exists()) {
                            file = new File(bVar3.s(), j8.b.h(str, FileExtension.ZIP, false));
                            if (!file.exists()) {
                                file = null;
                            }
                        }
                        if (file == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            if (l8.f.f(file.getAbsolutePath(), ".zip")) {
                                fileExtension = FileExtension.ZIP;
                            }
                            file.getAbsolutePath();
                            l8.c.a();
                            pair = new Pair(fileExtension, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        aVar = null;
                    } else {
                        FileExtension fileExtension2 = (FileExtension) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        Object obj2 = (fileExtension2 == FileExtension.ZIP ? x.f(context, new ZipInputStream(inputStream), str2) : x.c(inputStream, str2)).f7305a;
                        if (obj2 != null) {
                            aVar = (a) obj2;
                        } else {
                            aVar = null;
                        }
                    }
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    l8.c.a();
                    l8.c.a();
                    try {
                        try {
                            j8.a aVarO = i6.e.o(str);
                            HttpURLConnection httpURLConnection = aVarO.f10399a;
                            try {
                                try {
                                    if (httpURLConnection.getResponseCode() / 100 == 2) {
                                        z10 = true;
                                    }
                                } catch (IOException unused2) {
                                }
                                try {
                                    if (z10) {
                                        InputStream inputStream2 = httpURLConnection.getInputStream();
                                        String contentType = httpURLConnection.getContentType();
                                        InputStream inputStream3 = inputStream2;
                                        l lVarG = cVar2.g(context, str, inputStream3, contentType, str2);
                                        Object obj3 = lVarG.f7305a;
                                        l8.c.a();
                                        aVarO.close();
                                        lVar = lVarG;
                                        r6 = inputStream3;
                                    } else {
                                        l lVar2 = new l((Throwable) new IllegalArgumentException(aVarO.a()));
                                        aVarO.close();
                                        lVar = lVar2;
                                        r6 = httpURLConnection;
                                    }
                                } catch (IOException e3) {
                                    l8.c.c("EffectiveFetchResult close failed ", e3);
                                    lVar = z10;
                                    r6 = httpURLConnection;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                aVar2 = aVarO;
                                l lVar3 = new l((Throwable) e);
                                if (aVar2 != null) {
                                    try {
                                        aVar2.close();
                                    } catch (IOException e11) {
                                        l8.c.c("EffectiveFetchResult close failed ", e11);
                                    }
                                }
                                lVar = lVar3;
                                r6 = aVar2;
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                                r6 = aVarO;
                                if (r6 != 0) {
                                    try {
                                        r6.close();
                                    } catch (IOException e12) {
                                        l8.c.c("EffectiveFetchResult close failed ", e12);
                                    }
                                    break;
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e13) {
                        e = e13;
                    }
                    break;
                } else {
                    lVar = new l(aVar);
                }
                if (str2 != null && (obj = lVar.f7305a) != null) {
                    f8.c.f8875b.f8876a.d(str2, (a) obj);
                }
                return lVar;
            case 1:
                return x.b((Context) this.f7360b, (String) this.c, (String) this.d);
            default:
                return ((com.google.common.cache.i) this.f7360b).reload(this.c, this.d).get();
        }
    }
}
