package com.airbnb.lottie;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2829c;
    public final /* synthetic */ String d;

    public /* synthetic */ k(Context context, String str, String str2, int i7) {
        this.f2827a = i7;
        this.f2828b = context;
        this.f2829c = str;
        this.d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x022e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [n1.d] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [n1.a] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [n1.a] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        j jVar;
        Throwable th;
        ?? r5;
        b0 b0Var;
        b0 b0Var2;
        j jVar2;
        Pair pair;
        n1.c cVar;
        com.oplus.anim.a aVar;
        Throwable th2;
        com.oplus.anim.l lVar;
        com.oplus.anim.l lVar2;
        Object obj;
        Pair pair2;
        r7.b bVar;
        switch (this.f2827a) {
            case 0:
                Context context = this.f2828b;
                String str = this.f2829c;
                String str2 = this.d;
                n1.d dVar = z7.d.f11084a;
                if (dVar == null) {
                    synchronized (n1.d.class) {
                        try {
                            dVar = z7.d.f11084a;
                            if (dVar == null) {
                                Context applicationContext = context.getApplicationContext();
                                n1.c cVar2 = z7.d.f11085b;
                                if (cVar2 == null) {
                                    synchronized (n1.c.class) {
                                        try {
                                            cVar = z7.d.f11085b;
                                            if (cVar == null) {
                                                cVar = new n1.c(0, new a9.a(2, applicationContext));
                                                z7.d.f11085b = cVar;
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                        break;
                                    }
                                    cVar2 = cVar;
                                }
                                dVar = new n1.d(cVar2, new w6.e(20));
                                z7.d.f11084a = dVar;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                ?? r10 = dVar;
                n1.b bVar2 = n1.b.ZIP;
                boolean z10 = false;
                ?? r11 = 0;
                ?? contentType = 0;
                if (str2 != null) {
                    n1.c cVar3 = (n1.c) r10.f7224b;
                    try {
                        File fileB = cVar3.b();
                        n1.b bVar3 = n1.b.JSON;
                        File file = new File(fileB, n1.c.a(str, bVar3, false));
                        if (!file.exists()) {
                            file = new File(cVar3.b(), n1.c.a(str, bVar2, false));
                            if (!file.exists()) {
                                file = null;
                            }
                        }
                        if (file == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            if (file.getAbsolutePath().endsWith(".zip")) {
                                bVar3 = bVar2;
                            }
                            file.getAbsolutePath();
                            q1.b.a();
                            pair = new Pair(bVar3, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        jVar = null;
                    } else {
                        n1.b bVar4 = (n1.b) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        jVar = (bVar4 == bVar2 ? o.f(context, new ZipInputStream(inputStream), str2) : o.c(inputStream, str2)).f2786a;
                        if (jVar == null) {
                            jVar = null;
                        }
                    }
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    q1.b.a();
                    q1.b.a();
                    try {
                        try {
                            n1.a aVarS = w6.e.s(str);
                            contentType = aVarS.f7217b;
                            try {
                                try {
                                    if (contentType.getResponseCode() / 100 == 2) {
                                        z10 = true;
                                    }
                                } catch (IOException unused2) {
                                }
                                if (z10) {
                                    InputStream inputStream2 = contentType.getInputStream();
                                    contentType = contentType.getContentType();
                                    b0Var = r10.j(context, str, inputStream2, contentType, str2);
                                    j jVar3 = b0Var.f2786a;
                                    q1.b.a();
                                    try {
                                        aVarS.close();
                                        r11 = contentType;
                                    } catch (IOException e10) {
                                        e = e10;
                                        q1.b.c("LottieFetchResult close failed ", e);
                                        r11 = contentType;
                                    }
                                } else {
                                    b0Var = new b0(new IllegalArgumentException(aVarS.b()));
                                    try {
                                        aVarS.close();
                                        r11 = contentType;
                                    } catch (IOException e11) {
                                        e = e11;
                                        q1.b.c("LottieFetchResult close failed ", e);
                                        r11 = contentType;
                                    }
                                }
                                break;
                            } catch (Exception e12) {
                                e = e12;
                                contentType = aVarS;
                                b0Var = new b0(e);
                                r11 = contentType;
                                if (contentType != 0) {
                                    try {
                                        contentType.close();
                                        r11 = contentType;
                                    } catch (IOException e13) {
                                        e = e13;
                                        q1.b.c("LottieFetchResult close failed ", e);
                                        r11 = contentType;
                                    }
                                }
                                break;
                            } catch (Throwable th5) {
                                th = th5;
                                r5 = aVarS;
                                if (r5 == 0) {
                                    throw th;
                                }
                                try {
                                    r5.close();
                                    throw th;
                                } catch (IOException e14) {
                                    q1.b.c("LottieFetchResult close failed ", e14);
                                    throw th;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            r5 = r11;
                        }
                    } catch (Exception e15) {
                        e = e15;
                    }
                    b0Var2 = b0Var;
                    break;
                } else {
                    b0Var2 = new b0(jVar);
                }
                if (str2 != null && (jVar2 = b0Var2.f2786a) != null) {
                    j1.g.f6435b.f6436a.b(str2, jVar2);
                }
                return b0Var2;
            case 1:
                return o.b(this.f2828b, this.f2829c, this.d);
            case 2:
                Context context2 = this.f2828b;
                String str3 = this.f2829c;
                String str4 = this.d;
                Log.d("LOG_Effective", "networkFetcher : context:" + context2 + ",callers:" + u7.f.d());
                r7.c cVar4 = pa.d.f8298b;
                if (cVar4 == null) {
                    synchronized (r7.c.class) {
                        try {
                            cVar4 = pa.d.f8298b;
                            if (cVar4 == null) {
                                Context applicationContext2 = context2.getApplicationContext();
                                r7.b bVar5 = pa.d.f8299c;
                                if (bVar5 == null) {
                                    synchronized (r7.b.class) {
                                        try {
                                            bVar = pa.d.f8299c;
                                            if (bVar == null) {
                                                bVar = new r7.b(new com.oplus.anim.x(applicationContext2, 0));
                                                pa.d.f8299c = bVar;
                                            }
                                        } catch (Throwable th7) {
                                            throw th7;
                                        }
                                        break;
                                    }
                                    bVar5 = bVar;
                                }
                                cVar4 = new r7.c(bVar5, new r2.b(24));
                                pa.d.f8298b = cVar4;
                            }
                        } catch (Throwable th8) {
                            throw th8;
                        }
                    }
                }
                r7.c cVar5 = cVar4;
                r7.a aVar2 = r7.a.ZIP;
                boolean z11 = false;
                n1.a aVar3 = null;
                if (str4 != null) {
                    r7.b bVar6 = (r7.b) cVar5.f8511a;
                    try {
                        File fileF = bVar6.f();
                        r7.a aVar4 = r7.a.JSON;
                        File file2 = new File(fileF, r7.b.e(str3, aVar4, false));
                        if (!file2.exists()) {
                            file2 = new File(bVar6.f(), r7.b.e(str3, aVar2, false));
                            if (!file2.exists()) {
                                file2 = null;
                            }
                        }
                        if (file2 == null) {
                            pair2 = null;
                        } else {
                            FileInputStream fileInputStream2 = new FileInputStream(file2);
                            if (u7.f.f(file2.getAbsolutePath(), ".zip")) {
                                aVar4 = aVar2;
                            }
                            file2.getAbsolutePath();
                            u7.c.a();
                            pair2 = new Pair(aVar4, fileInputStream2);
                        }
                    } catch (FileNotFoundException unused3) {
                    }
                    if (pair2 == null) {
                        aVar = null;
                    } else {
                        r7.a aVar5 = (r7.a) pair2.first;
                        InputStream inputStream3 = (InputStream) pair2.second;
                        Object obj2 = (aVar5 == aVar2 ? com.oplus.anim.t.f(context2, new ZipInputStream(inputStream3), str4) : com.oplus.anim.t.c(inputStream3, str4)).f5209a;
                        if (obj2 != null) {
                            aVar = (com.oplus.anim.a) obj2;
                        } else {
                            aVar = null;
                        }
                    }
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    lVar2 = new com.oplus.anim.l(aVar);
                } else {
                    u7.c.a();
                    u7.c.a();
                    try {
                        try {
                            n1.a aVarL = r2.b.l(str3);
                            HttpURLConnection httpURLConnection = aVarL.f7217b;
                            try {
                                try {
                                    if (httpURLConnection.getResponseCode() / 100 == 2) {
                                        z11 = true;
                                    }
                                } catch (IOException unused4) {
                                }
                                if (z11) {
                                    lVar = cVar5.d(context2, str3, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str4);
                                    Object obj3 = lVar.f5209a;
                                    u7.c.a();
                                    try {
                                        aVarL.close();
                                    } catch (IOException e16) {
                                        e = e16;
                                        u7.c.c("EffectiveFetchResult close failed ", e);
                                    }
                                } else {
                                    lVar = new com.oplus.anim.l((Throwable) new IllegalArgumentException(aVarL.b()));
                                    try {
                                        aVarL.close();
                                    } catch (IOException e17) {
                                        e = e17;
                                        u7.c.c("EffectiveFetchResult close failed ", e);
                                    }
                                }
                                break;
                            } catch (Exception e18) {
                                e = e18;
                                aVar3 = aVarL;
                                lVar = new com.oplus.anim.l((Throwable) e);
                                if (aVar3 != null) {
                                    try {
                                        aVar3.close();
                                    } catch (IOException e19) {
                                        e = e19;
                                        u7.c.c("EffectiveFetchResult close failed ", e);
                                    }
                                }
                                break;
                            } catch (Throwable th9) {
                                th2 = th9;
                                aVar3 = aVarL;
                                if (aVar3 == null) {
                                    throw th2;
                                }
                                try {
                                    aVar3.close();
                                    throw th2;
                                } catch (IOException e20) {
                                    u7.c.c("EffectiveFetchResult close failed ", e20);
                                    throw th2;
                                }
                            }
                        } catch (Exception e21) {
                            e = e21;
                        }
                        lVar2 = lVar;
                    } catch (Throwable th10) {
                        th2 = th10;
                    }
                }
                if (str4 != null && (obj = lVar2.f5209a) != null) {
                    n7.c.f7327b.f7328a.b(str4, (com.oplus.anim.a) obj);
                }
                return lVar2;
            default:
                return com.oplus.anim.t.b(this.f2828b, this.f2829c, this.d);
        }
    }
}
