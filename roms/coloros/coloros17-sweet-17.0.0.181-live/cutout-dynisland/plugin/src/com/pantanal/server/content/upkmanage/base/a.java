package com.pantanal.server.content.upkmanage.base;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.LruCache;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.plugin.Constants;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0161ep;
import com.oplus.systemui.plugins.r8.C0189fp;
import com.oplus.systemui.plugins.r8.C0316kd;
import com.oplus.systemui.plugins.r8.C0384mp;
import com.oplus.systemui.plugins.r8.C0440op;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.systemui.plugins.r8.fr;
import com.pantanal.server.content.upkmanage.entity.CardConfig;
import com.pantanal.server.content.upkmanage.entity.UpkConfig;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipInputStream;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final C0161ep f = new C0161ep();
    public static volatile a g;
    public final b a;
    public final InterfaceC0206ge b;
    public final C0384mp c;
    public final ConcurrentHashMap d;
    public final LruCache e;

    public a() {
        C0161ep c0161ep = b.b;
        b bVar = b.c;
        if (bVar == null) {
            synchronized (c0161ep) {
                bVar = b.c;
                if (bVar == null) {
                    bVar = new b();
                    b.c = bVar;
                }
            }
        }
        this.a = bVar;
        this.b = kotlin.a.b(new Function0<com.pantanal.server.content.upkmanage.protocol.a>() { // from class: com.pantanal.server.content.upkmanage.base.UpkBusiness$upkRoomImpl$2
            @Override // kotlin.jvm.functions.Function0
            public final com.pantanal.server.content.upkmanage.protocol.a invoke() {
                return com.pantanal.server.content.upkmanage.protocol.a.d.a();
            }
        });
        this.c = new C0384mp();
        this.d = new ConcurrentHashMap();
        this.e = new LruCache(30);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0233  */
    /* JADX WARN: Code duplicated, block: B:105:0x0239  */
    /* JADX WARN: Code duplicated, block: B:111:0x0250  */
    /* JADX WARN: Code duplicated, block: B:114:0x0256  */
    /* JADX WARN: Code duplicated, block: B:119:0x026c  */
    /* JADX WARN: Code duplicated, block: B:121:0x028b  */
    /* JADX WARN: Code duplicated, block: B:166:0x039c  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:176:0x03b4 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:181:0x0402  */
    /* JADX WARN: Code duplicated, block: B:182:0x040a  */
    /* JADX WARN: Code duplicated, block: B:229:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:242:0x0514  */
    /* JADX WARN: Code duplicated, block: B:247:0x052e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0534  */
    /* JADX WARN: Code duplicated, block: B:254:0x0556 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0558  */
    /* JADX WARN: Code duplicated, block: B:257:0x055a  */
    /* JADX WARN: Code duplicated, block: B:260:0x0569 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x056b  */
    /* JADX WARN: Code duplicated, block: B:265:0x0570  */
    /* JADX WARN: Code duplicated, block: B:268:0x0576  */
    /* JADX WARN: Code duplicated, block: B:271:0x057c  */
    /* JADX WARN: Code duplicated, block: B:92:0x021b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0221  */
    /* JADX WARN: Code duplicated, block: B:98:0x0228 A[PHI: r6 r16 r17
      0x0228: PHI (r6v12 ??) = (r6v10 ??), (r6v11 ??), (r6v13 ??) binds: [B:96:0x0224, B:115:0x0259, B:106:0x023c] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r16v5 com.oplus.systemui.plugins.r8.ge) = 
      (r16v3 com.oplus.systemui.plugins.r8.ge)
      (r16v4 com.oplus.systemui.plugins.r8.ge)
      (r16v6 com.oplus.systemui.plugins.r8.ge)
     binds: [B:96:0x0224, B:115:0x0259, B:106:0x023c] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r17v5 ??) = (r17v3 ??), (r17v4 ??), (r17v6 ??) binds: [B:96:0x0224, B:115:0x0259, B:106:0x023c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x026c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [com.oplus.systemui.plugins.r8.hp] */
    /* JADX WARN: Type inference failed for: r10v8, types: [T, java.util.zip.ZipEntry] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.pantanal.server.content.upkmanage.entity.UpkEntity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.pantanal.server.content.upkmanage.entity.UpkEntity] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37, types: [com.pantanal.server.content.upkmanage.entity.UpkEntity] */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40, types: [com.pantanal.server.content.upkmanage.entity.UpkEntity] */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43, types: [com.pantanal.server.content.upkmanage.entity.UpkEntity] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v21 */
    public final UpkEntity a(Context context, C0440op upkInfo) throws Throwable {
        ?? r5;
        ?? r17;
        InterfaceC0206ge interfaceC0206ge;
        ?? r12;
        ?? r14;
        ?? r13;
        ?? r15;
        ?? r16;
        ?? r18;
        ?? r19;
        ?? r6;
        ?? r110;
        ?? r7;
        ?? r111;
        boolean z;
        ?? r8;
        String strV;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        ?? r9;
        ?? r10;
        ZipInputStream zipInputStream;
        ?? upkEntity;
        String serviceId;
        String strJ;
        String strJ2;
        Object objA;
        Object objA2;
        C0316kd clicks;
        CardConfig.Host host;
        CardConfig.Host host2;
        C0316kd eventWhiteList;
        Intrinsics.checkNotNullParameter(context, "context");
        if (upkInfo == null) {
            Ze.e("UpkBusiness", "upkInfo is null, return");
            return null;
        }
        Intrinsics.checkNotNullParameter(upkInfo, "upkInfo");
        StringBuilder sb = new StringBuilder("toUpkEntity, serviceId: ");
        sb.append((Object) upkInfo.b);
        sb.append(", packageName: ");
        String str = upkInfo.d;
        sb.append((Object) str);
        Ze.e("ConvertUtils", sb.toString());
        ?? upkEntity2 = new UpkEntity();
        upkEntity2.setServiceId(upkInfo.b);
        String serviceId2 = upkEntity2.getServiceId();
        upkEntity2.setHashServiceId(serviceId2 == null ? null : fr.w(serviceId2));
        upkEntity2.setPackageName(str);
        upkEntity2.setLabel(upkInfo.e);
        upkEntity2.setIcons(upkInfo.h);
        upkEntity2.setVersionCode(upkInfo.f);
        upkEntity2.setVersionName(upkInfo.g);
        Uri uri = upkInfo.a;
        Uri inputUri = uri == null ? null : Hc.q(uri);
        String str2 = upkInfo.c;
        String filesDirectoryPath = ((Object) context.getFilesDir().getPath()) + "/upk/" + ((Object) upkEntity2.getHashServiceId()) + '/' + upkInfo.f;
        String outputFileName = Intrinsics.stringPlus(upkEntity2.getHashServiceId(), ".zip");
        Ze.e("UpkBusiness", Intrinsics.stringPlus("before copyFile, outputDirectoryPath: ", filesDirectoryPath));
        InterfaceC0206ge interfaceC0206ge2 = this.b;
        UpkEntity upkEntityB = ((com.pantanal.server.content.upkmanage.protocol.a) interfaceC0206ge2.getValue()).a().b(upkInfo.f, upkInfo.b);
        Ze.e("UpkBusiness", Intrinsics.stringPlus("local data:", upkEntityB));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filesDirectoryPath, "outputDirectoryPath");
        ?? OpenInputStream = "outputFileName";
        Intrinsics.checkNotNullParameter(outputFileName, "outputFileName");
        if (inputUri == null) {
            Ze.e("UpkUtils", "safelyCopyFile, copyUri is null, return");
        } else {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(inputUri, "inputUri");
            Intrinsics.checkNotNullParameter(filesDirectoryPath, "outputDirectoryPath");
            Intrinsics.checkNotNullParameter(outputFileName, "outputFileName");
            Ze.e("UpkUtils", "enter copyFile, inputUri: " + inputUri + ", outputPath: " + filesDirectoryPath);
            try {
                try {
                    OpenInputStream = context.getContentResolver().openInputStream(inputUri);
                    if (OpenInputStream == 0) {
                        r17 = upkEntity2;
                        interfaceC0206ge = interfaceC0206ge2;
                        z = false;
                        r8 = upkEntity2;
                        r111 = r17;
                    } else {
                        try {
                            try {
                                File file = new File(filesDirectoryPath);
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                interfaceC0206ge = interfaceC0206ge2;
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(new File(filesDirectoryPath, outputFileName));
                                    ?? r112 = upkEntity2;
                                    try {
                                        upkEntity2 = new BufferedOutputStream(fileOutputStream);
                                        try {
                                            byte[] bArr = new byte[1024];
                                            r19 = fileOutputStream;
                                            try {
                                                Ref.IntRef intRef = new Ref.IntRef();
                                                while (true) {
                                                    int i = OpenInputStream.read(bArr);
                                                    intRef.element = i;
                                                    if (i <= 0) {
                                                        break;
                                                    }
                                                    upkEntity2.write(bArr, 0, i);
                                                    intRef = intRef;
                                                }
                                                upkEntity2.flush();
                                                Ze.e("UpkUtils", "finished copyFile, inputUri: " + inputUri + ", outputPath: " + filesDirectoryPath);
                                                OpenInputStream.close();
                                                r19.close();
                                                upkEntity2.close();
                                                z = true;
                                                r8 = upkEntity2;
                                                r111 = r112;
                                            } catch (IOException e) {
                                                e = e;
                                                r16 = r19;
                                                upkEntity2 = upkEntity2;
                                                r18 = OpenInputStream;
                                                r17 = r112;
                                                Ze.d("UpkUtils", "copyFile error", e);
                                                if (r18 != 0) {
                                                    r18.close();
                                                }
                                                if (r16 != 0) {
                                                    r16.close();
                                                }
                                                if (upkEntity2 != 0) {
                                                    upkEntity2.close();
                                                }
                                                z = false;
                                                r8 = upkEntity2;
                                                r111 = r17;
                                            } catch (SecurityException e2) {
                                                e = e2;
                                                r13 = r19;
                                                upkEntity2 = upkEntity2;
                                                r15 = OpenInputStream;
                                                r17 = r112;
                                                Ze.c("UpkUtils", Intrinsics.stringPlus("copyFile error,SecurityException info ", e.getMessage()));
                                                if (r15 != 0) {
                                                    r15.close();
                                                }
                                                if (r13 != 0) {
                                                    r13.close();
                                                }
                                                if (upkEntity2 != 0) {
                                                    upkEntity2.close();
                                                }
                                                z = false;
                                                r8 = upkEntity2;
                                                r111 = r17;
                                            } catch (Exception e3) {
                                                e = e3;
                                                r12 = r19;
                                                upkEntity2 = upkEntity2;
                                                r14 = OpenInputStream;
                                                r17 = r112;
                                                Ze.d("UpkUtils", "copyFile error", e);
                                                if (r14 != 0) {
                                                    r14.close();
                                                }
                                                if (r12 != 0) {
                                                    r12.close();
                                                }
                                                if (upkEntity2 != 0) {
                                                    upkEntity2.close();
                                                }
                                                z = false;
                                                r8 = upkEntity2;
                                                r111 = r17;
                                            } catch (Throwable th) {
                                                th = th;
                                                r7 = OpenInputStream;
                                                r6 = upkEntity2;
                                                r110 = r19;
                                                if (r7 != 0) {
                                                    r7.close();
                                                }
                                                if (r110 != 0) {
                                                    r110.close();
                                                }
                                                if (r6 != 0) {
                                                    r6.close();
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                            upkEntity2 = upkEntity2;
                                            r16 = fileOutputStream;
                                            r18 = OpenInputStream;
                                            r17 = r112;
                                        } catch (SecurityException e5) {
                                            e = e5;
                                            upkEntity2 = upkEntity2;
                                            r13 = fileOutputStream;
                                            r15 = OpenInputStream;
                                            r17 = r112;
                                        } catch (Exception e6) {
                                            e = e6;
                                            upkEntity2 = upkEntity2;
                                            r12 = fileOutputStream;
                                            r14 = OpenInputStream;
                                            r17 = r112;
                                        }
                                    } catch (IOException e7) {
                                        e = e7;
                                        upkEntity2 = 0;
                                        r16 = fileOutputStream;
                                        r18 = OpenInputStream;
                                        r17 = r112;
                                    } catch (SecurityException e8) {
                                        e = e8;
                                        upkEntity2 = 0;
                                        r13 = fileOutputStream;
                                        r15 = OpenInputStream;
                                        r17 = r112;
                                    } catch (Exception e9) {
                                        e = e9;
                                        upkEntity2 = 0;
                                        r12 = fileOutputStream;
                                        r14 = OpenInputStream;
                                        r17 = r112;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r110 = fileOutputStream;
                                        r7 = OpenInputStream;
                                        r6 = 0;
                                        if (r7 != 0) {
                                            r7.close();
                                        }
                                        if (r110 != 0) {
                                            r110.close();
                                        }
                                        if (r6 != 0) {
                                            r6.close();
                                        }
                                        throw th;
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    upkEntity2 = 0;
                                    r16 = 0;
                                    r18 = OpenInputStream;
                                    r17 = upkEntity2;
                                    Ze.d("UpkUtils", "copyFile error", e);
                                    if (r18 != 0) {
                                        r18.close();
                                    }
                                    if (r16 != 0) {
                                        r16.close();
                                    }
                                    if (upkEntity2 != 0) {
                                        upkEntity2.close();
                                    }
                                    z = false;
                                    r8 = upkEntity2;
                                    r111 = r17;
                                    Ze.f("UpkUtils", Intrinsics.stringPlus("copyFile result:", Boolean.valueOf(z)));
                                    if (!z) {
                                        Ze.c("UpkUtils", "copy failed, delete upk file");
                                        AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                                        Ze.g("UpkBusiness", "copy failed");
                                        if (upkEntityB == null) {
                                            return null;
                                        }
                                        return upkEntityB;
                                    }
                                    strV = fr.v(new File(filesDirectoryPath + '/' + outputFileName));
                                    if (strV != null) {
                                    }
                                    Ze.c("UpkBusiness", "local hash is empty or not correct localHash:" + ((Object) strV) + ", remoteHash:" + ((Object) str2));
                                    AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                                    if (upkEntityB == null) {
                                        return null;
                                    }
                                    return upkEntityB;
                                } catch (SecurityException e11) {
                                    e = e11;
                                    upkEntity2 = 0;
                                    r13 = 0;
                                    r15 = OpenInputStream;
                                    r17 = upkEntity2;
                                    Ze.c("UpkUtils", Intrinsics.stringPlus("copyFile error,SecurityException info ", e.getMessage()));
                                    if (r15 != 0) {
                                        r15.close();
                                    }
                                    if (r13 != 0) {
                                        r13.close();
                                    }
                                    if (upkEntity2 != 0) {
                                        upkEntity2.close();
                                    }
                                    z = false;
                                    r8 = upkEntity2;
                                    r111 = r17;
                                    Ze.f("UpkUtils", Intrinsics.stringPlus("copyFile result:", Boolean.valueOf(z)));
                                    if (!z) {
                                        Ze.c("UpkUtils", "copy failed, delete upk file");
                                        AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                                        Ze.g("UpkBusiness", "copy failed");
                                        if (upkEntityB == null) {
                                            return null;
                                        }
                                        return upkEntityB;
                                    }
                                    strV = fr.v(new File(filesDirectoryPath + '/' + outputFileName));
                                    if (strV != null) {
                                    }
                                    Ze.c("UpkBusiness", "local hash is empty or not correct localHash:" + ((Object) strV) + ", remoteHash:" + ((Object) str2));
                                    AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                                    if (upkEntityB == null) {
                                        return null;
                                    }
                                    return upkEntityB;
                                } catch (Exception e12) {
                                    e = e12;
                                    upkEntity2 = 0;
                                    r12 = 0;
                                    r14 = OpenInputStream;
                                    r17 = upkEntity2;
                                    Ze.d("UpkUtils", "copyFile error", e);
                                    if (r14 != 0) {
                                        r14.close();
                                    }
                                    if (r12 != 0) {
                                        r12.close();
                                    }
                                    if (upkEntity2 != 0) {
                                        upkEntity2.close();
                                    }
                                    z = false;
                                    r8 = upkEntity2;
                                    r111 = r17;
                                    Ze.f("UpkUtils", Intrinsics.stringPlus("copyFile result:", Boolean.valueOf(z)));
                                    if (!z) {
                                        Ze.c("UpkUtils", "copy failed, delete upk file");
                                        AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                                        Ze.g("UpkBusiness", "copy failed");
                                        if (upkEntityB == null) {
                                            return null;
                                        }
                                        return upkEntityB;
                                    }
                                    strV = fr.v(new File(filesDirectoryPath + '/' + outputFileName));
                                    if (strV != null) {
                                    }
                                    Ze.c("UpkBusiness", "local hash is empty or not correct localHash:" + ((Object) strV) + ", remoteHash:" + ((Object) str2));
                                    AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                                    if (upkEntityB == null) {
                                        return null;
                                    }
                                    return upkEntityB;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r5 = OpenInputStream;
                                r6 = 0;
                                r110 = 0;
                                r7 = r5;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                if (r110 != 0) {
                                    r110.close();
                                }
                                if (r6 != 0) {
                                    r6.close();
                                }
                                throw th;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            interfaceC0206ge = interfaceC0206ge2;
                        } catch (SecurityException e14) {
                            e = e14;
                            interfaceC0206ge = interfaceC0206ge2;
                        } catch (Exception e15) {
                            e = e15;
                            interfaceC0206ge = interfaceC0206ge2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r19 = interfaceC0206ge2;
                }
            } catch (IOException e16) {
                e = e16;
                r17 = upkEntity2;
                interfaceC0206ge = interfaceC0206ge2;
                upkEntity2 = 0;
                r16 = 0;
                r18 = 0;
            } catch (SecurityException e17) {
                e = e17;
                r17 = upkEntity2;
                interfaceC0206ge = interfaceC0206ge2;
                upkEntity2 = 0;
                r13 = 0;
                r15 = 0;
            } catch (Exception e18) {
                e = e18;
                r17 = upkEntity2;
                interfaceC0206ge = interfaceC0206ge2;
                upkEntity2 = 0;
                r12 = 0;
                r14 = 0;
            } catch (Throwable th5) {
                th = th5;
                r5 = 0;
            }
            Ze.f("UpkUtils", Intrinsics.stringPlus("copyFile result:", Boolean.valueOf(z)));
            if (!z) {
                strV = fr.v(new File(filesDirectoryPath + '/' + outputFileName));
                if (strV != null || strV.length() == 0 || !Intrinsics.areEqual(strV, str2)) {
                    Ze.c("UpkBusiness", "local hash is empty or not correct localHash:" + ((Object) strV) + ", remoteHash:" + ((Object) str2));
                    AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                    if (upkEntityB == null) {
                        return null;
                    }
                    return upkEntityB;
                }
                String sZipPathFile = filesDirectoryPath + '/' + outputFileName;
                Intrinsics.checkNotNullParameter(sZipPathFile, "sZipPathFile");
                Intrinsics.checkNotNullParameter(filesDirectoryPath, "destPath");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sZipPathFile, "sZipPathFile");
                Intrinsics.checkNotNullParameter(filesDirectoryPath, "destPath");
                Ze.e("UpkUtils", "extract enter");
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        fileInputStream2 = new FileInputStream(sZipPathFile);
                        try {
                            zipInputStream = new ZipInputStream(fileInputStream2);
                            try {
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                byte[] bArr2 = new byte[256];
                                while (true) {
                                    ?? nextEntry = zipInputStream.getNextEntry();
                                    objectRef.element = nextEntry;
                                    if (nextEntry == 0) {
                                        break;
                                    }
                                    File file2 = new File(filesDirectoryPath + '/' + ((Object) nextEntry.getName()));
                                    File file3 = new File(file2.getParentFile().getPath());
                                    if (nextEntry.isDirectory()) {
                                        if (!file2.exists()) {
                                            file2.mkdirs();
                                        }
                                        zipInputStream.closeEntry();
                                    } else {
                                        if (!file3.exists()) {
                                            file3.mkdirs();
                                        }
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                                        arrayList.add(file2.getAbsolutePath());
                                        while (true) {
                                            int i2 = zipInputStream.read(bArr2);
                                            if (i2 == -1) {
                                                break;
                                            }
                                            fileOutputStream2.write(bArr2, 0, i2);
                                        }
                                        zipInputStream.closeEntry();
                                        fileOutputStream2.close();
                                    }
                                    Ze.e("UpkUtils", Intrinsics.stringPlus("file path:", file3));
                                }
                                Ze.e("UpkUtils", "extract exit, allFileName size: " + arrayList.size() + ", info:" + arrayList);
                                fileInputStream2.close();
                                zipInputStream.close();
                            } catch (Exception e19) {
                                e = e19;
                                Ze.d("UpkUtils", "Extract error:", e);
                                if (fileInputStream2 != null) {
                                    fileInputStream2.close();
                                }
                                if (zipInputStream != null) {
                                    zipInputStream.close();
                                }
                                arrayList = null;
                            }
                        } catch (Exception e20) {
                            e = e20;
                            zipInputStream = null;
                            Ze.d("UpkUtils", "Extract error:", e);
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            if (zipInputStream != null) {
                                zipInputStream.close();
                            }
                            arrayList = null;
                            if (arrayList == null) {
                                AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                            }
                            if (arrayList == null) {
                                Ze.e("UpkBusiness", "unzip failed");
                                if (upkEntityB == null) {
                                    return null;
                                }
                                return upkEntityB;
                            }
                            this.a.getClass();
                            upkEntity = r111;
                            Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
                            Intrinsics.checkNotNullParameter(filesDirectoryPath, "filesDirectoryPath");
                            Ze.e("UpkRepository", Intrinsics.stringPlus("onUpkUnzipToLocal, serviceId: ", upkEntity.getServiceId()));
                            upkEntity.setFilesDirectoryPath(filesDirectoryPath);
                            upkEntity.setInstallTime(System.currentTimeMillis());
                            upkEntity.setNeedDelete(-1);
                            new File(filesDirectoryPath, outputFileName).delete();
                            Intrinsics.checkNotNullParameter(context, "context");
                            serviceId = upkEntity.getServiceId();
                            Ze.a("UpkBusiness", Intrinsics.stringPlus("start parseCardConfig, serviceId: ", serviceId));
                            if (serviceId == null) {
                                Ze.g("UpkBusiness", "serviceId is null, return");
                                return null;
                            }
                            strJ = AbstractC0423o8.J(new File(upkEntity.getFilesDirectoryPath(), "assets/card-config.json"));
                            Ze.f("UpkBusiness", Intrinsics.stringPlus("jsonString: ", strJ));
                            if (strJ != null) {
                                Ze.g("UpkBusiness", "jsonString is null or empty");
                            } else {
                                Ze.g("UpkBusiness", "jsonString is null or empty");
                            }
                            strJ2 = AbstractC0423o8.J(new File(upkEntity.getFilesDirectoryPath(), Constants.PluginFilePath.FILE_CONFIG));
                            Ze.f("UpkBusiness", Intrinsics.stringPlus("jsonString: ", strJ2));
                            if (strJ2 != null) {
                                Ze.g("UpkBusiness", "jsonString is null or empty");
                            } else {
                                Ze.g("UpkBusiness", "jsonString is null or empty");
                            }
                            com.pantanal.server.content.upkmanage.protocol.a aVar = (com.pantanal.server.content.upkmanage.protocol.a) interfaceC0206ge.getValue();
                            aVar.getClass();
                            Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
                            aVar.a().h(upkEntity);
                            return upkEntity;
                        } catch (Throwable th6) {
                            th = th6;
                            fileInputStream = fileInputStream2;
                            r10 = 0;
                            r9 = fileInputStream;
                            if (r9 != 0) {
                                r9.close();
                            }
                            if (r10 != 0) {
                                r10.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        r9 = r8;
                        r10 = inputUri;
                        if (r9 != 0) {
                            r9.close();
                        }
                        if (r10 != 0) {
                            r10.close();
                        }
                        throw th;
                    }
                } catch (Exception e21) {
                    e = e21;
                    fileInputStream2 = null;
                } catch (Throwable th8) {
                    th = th8;
                    fileInputStream = null;
                }
                if (arrayList == null) {
                    AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
                }
                if (arrayList == null) {
                    Ze.e("UpkBusiness", "unzip failed");
                    if (upkEntityB == null) {
                        return null;
                    }
                    return upkEntityB;
                }
                this.a.getClass();
                upkEntity = r111;
                Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
                Intrinsics.checkNotNullParameter(filesDirectoryPath, "filesDirectoryPath");
                Ze.e("UpkRepository", Intrinsics.stringPlus("onUpkUnzipToLocal, serviceId: ", upkEntity.getServiceId()));
                upkEntity.setFilesDirectoryPath(filesDirectoryPath);
                upkEntity.setInstallTime(System.currentTimeMillis());
                upkEntity.setNeedDelete(-1);
                new File(filesDirectoryPath, outputFileName).delete();
                Intrinsics.checkNotNullParameter(context, "context");
                serviceId = upkEntity.getServiceId();
                Ze.a("UpkBusiness", Intrinsics.stringPlus("start parseCardConfig, serviceId: ", serviceId));
                if (serviceId == null) {
                    Ze.g("UpkBusiness", "serviceId is null, return");
                    return null;
                }
                strJ = AbstractC0423o8.J(new File(upkEntity.getFilesDirectoryPath(), "assets/card-config.json"));
                Ze.f("UpkBusiness", Intrinsics.stringPlus("jsonString: ", strJ));
                if (strJ != null || strJ.length() == 0) {
                    Ze.g("UpkBusiness", "jsonString is null or empty");
                } else {
                    try {
                        CardConfig cardConfig = (CardConfig) com.pantanal.server.content.utils.a.b(strJ, CardConfig.class);
                        upkEntity.setClickJsonString((cardConfig == null || (clicks = cardConfig.getClicks()) == null) ? null : clicks.toString());
                        upkEntity.setHostPackageName((cardConfig == null || (host = cardConfig.getHost()) == null) ? null : host.getPackageName());
                        upkEntity.setHostComponentName((cardConfig == null || (host2 = cardConfig.getHost()) == null) ? null : host2.getComponentName());
                        Ze.f("UpkBusiness", Intrinsics.stringPlus("clickJsonString: ", upkEntity.getClickJsonString()));
                        String string = (cardConfig == null || (eventWhiteList = cardConfig.getEventWhiteList()) == null) ? null : eventWhiteList.toString();
                        Ze.a("UpkBusiness", Intrinsics.stringPlus("whiteEventsJsonString: ", string));
                        if (string != null && string.length() > 0) {
                            AbstractC0510rc.x(context, serviceId, string, 24);
                        } else {
                            Ze.a("UpkBusiness", "whiteEvents is empty!");
                        }
                        objA2 = Unit.a;
                    } catch (Throwable th9) {
                        objA2 = kotlin.b.a(th9);
                    }
                    Throwable thA = Result.a(objA2);
                    if (thA != null) {
                        Ze.d("UpkBusiness", "parseCardConfig error", thA);
                    }
                }
                strJ2 = AbstractC0423o8.J(new File(upkEntity.getFilesDirectoryPath(), Constants.PluginFilePath.FILE_CONFIG));
                Ze.f("UpkBusiness", Intrinsics.stringPlus("jsonString: ", strJ2));
                if (strJ2 != null || strJ2.length() == 0) {
                    Ze.g("UpkBusiness", "jsonString is null or empty");
                } else {
                    try {
                        UpkConfig upkConfig = (UpkConfig) com.pantanal.server.content.utils.a.b(strJ2, UpkConfig.class);
                        UpkConfig.Companion.getClass();
                        upkEntity.setUseTemplate(C0189fp.a(upkConfig));
                        Ze.f("UpkBusiness", Intrinsics.stringPlus("useTemplate: ", Integer.valueOf(upkEntity.getUseTemplate())));
                        objA = Unit.a;
                    } catch (Throwable th10) {
                        objA = kotlin.b.a(th10);
                    }
                    Throwable thA2 = Result.a(objA);
                    if (thA2 != null) {
                        Ze.d("UpkBusiness", "parseConfig error", thA2);
                    }
                }
                com.pantanal.server.content.upkmanage.protocol.a aVar2 = (com.pantanal.server.content.upkmanage.protocol.a) interfaceC0206ge.getValue();
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
                aVar2.a().h(upkEntity);
                return upkEntity;
            }
            Ze.c("UpkUtils", "copy failed, delete upk file");
            AbstractC0594uc.q(upkEntityB, filesDirectoryPath);
        }
        Ze.g("UpkBusiness", "copy failed");
        if (upkEntityB == null) {
            return null;
        }
        return upkEntityB;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    public final C0440op b(Context context, String serviceId, Long l) {
        Uri uriBuild;
        Object objA;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        this.c.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.e("UpkExternalManager", "start query upkInfo from ums, serviceId:" + serviceId + ", version:" + l + ",UTraceContext:null");
        Uri uri = C0384mp.a;
        if (l == null) {
            uriBuild = uri.buildUpon().appendPath(serviceId).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "{\n            if (parent…)\n            }\n        }");
        } else {
            uriBuild = uri.buildUpon().appendPath(serviceId).appendQueryParameter(StatisticsTrackUtil.KEY_VERSION, l.toString()).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "{\n            if (parent…)\n            }\n        }");
        }
        C0440op c0440op = null;
        try {
            IUserContext iUserContext = com.pantanal.server.content.sdk.a.c.j().b;
            if (iUserContext != null) {
                Ze.e("UpkExternalManager", "get IUserContext,call UpkExternalManagerImpl query()");
                uriBuild = Hc.q(uriBuild);
                contentProviderClientAcquireUnstableContentProviderClient = iUserContext.acquireUnstableContentProviderClient(uriBuild);
            } else {
                Ze.e("UpkExternalManager", "get Context,call UpkExternalManagerImpl query()");
                contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
            }
            ContentProviderClient contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            Uri uri2 = uriBuild;
            if (contentProviderClient != null) {
                try {
                    Cursor cursorQuery = contentProviderClient.query(uri2, null, null, null, null);
                    if (cursorQuery == null) {
                        Ze.g("UpkExternalManager", "query error, cursor is null");
                        Unit unit = Unit.a;
                        AbstractC0324kl.n(contentProviderClient, null);
                        objA = Unit.a;
                    } else {
                        try {
                            cursorQuery.moveToFirst();
                            int columnIndex = cursorQuery.getColumnIndex("uri");
                            int columnIndex2 = cursorQuery.getColumnIndex(StatisticsTrackUtil.KEY_VERSION);
                            int columnIndex3 = cursorQuery.getColumnIndex("hash");
                            C0440op c0440op2 = new C0440op();
                            c0440op2.b = serviceId;
                            c0440op2.f = cursorQuery.getInt(columnIndex2);
                            c0440op2.a = Uri.parse(cursorQuery.getString(columnIndex));
                            c0440op2.c = cursorQuery.getString(columnIndex3);
                            Ze.e("UpkExternalManager", "query upkInfo from ums result: serviceId: " + serviceId + ", version: " + cursorQuery.getInt(columnIndex2) + ", copyUri: " + ((Object) cursorQuery.getString(columnIndex)) + ", hash: " + ((Object) cursorQuery.getString(columnIndex3)));
                            cursorQuery.close();
                            AbstractC0324kl.n(contentProviderClient, null);
                            c0440op = c0440op2;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0423o8.g(cursorQuery, th);
                                throw th2;
                            }
                        }
                    }
                    Ze.a("UpkBusiness", "query upkInfo from ums");
                    if (c0440op != null) {
                    }
                    return c0440op;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC0324kl.n(contentProviderClient, th3);
                        throw th4;
                    }
                }
            }
            objA = null;
        } catch (Throwable th5) {
            objA = kotlin.b.a(th5);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.d("UpkExternalManager", "query error", thA);
        }
        Ze.g("UpkExternalManager", "prepareUpkInfo, return null");
        Ze.a("UpkBusiness", "query upkInfo from ums");
        if (c0440op != null) {
        }
        return c0440op;
    }
}
