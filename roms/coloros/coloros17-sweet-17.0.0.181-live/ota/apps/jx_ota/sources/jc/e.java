package jc;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.DownloadResult;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f10427h = {DownloadResult.PAUSED_MANUAL.getCode(), DownloadResult.PAUSED_WAIT_WIFI.getCode(), DownloadResult.PAUSED_WAIT_NETWORK.getCode(), DownloadResult.PAUSED_AUTO_JOB.getCode(), DownloadResult.PAUSED_NETWORK_ERR.getCode(), DownloadResult.PAUSED_OTHER.getCode(), DownloadResult.PAUSED_IO_EXCEPTION.getCode(), DownloadResult.PAUSED_PROTOCOL.getCode(), DownloadResult.FLOW_CONTROL_SINGLE_PIECE_DOWNLOAD_FINISH.getCode(), DownloadResult.CANCELED.getCode()};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10429b;
    public final PackageListInfo c;
    public final kc.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.i f10430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f10431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f10432g = false;

    public e(Context context, PackageListInfo packageListInfo, d dVar) {
        this.c = packageListInfo;
        this.f10428a = context;
        this.f10429b = dVar;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i();
        iVar.f476a = 3;
        this.f10430e = iVar;
        int iE = ic.f.f9938f.e(3, "download_threads_number");
        if (iE <= 0) {
            s4.a.k("Config", "download thread num <= 0, use default");
        } else {
            iVar.f476a = iE;
        }
        String strB0 = n8.g.b0(context);
        String strA = n8.h.a();
        String strK0 = n8.g.k0();
        String strP0 = n8.g.p0(context);
        String strZ = n8.h.z();
        int iD0 = n8.g.D0();
        String strP = n8.h.p();
        String strC = n8.h.c();
        String strI = n8.h.i();
        String strR = n8.h.r();
        String strA2 = n8.h.A();
        String strE = n8.g.e(hd.f.a(context));
        lc.a aVar = new lc.a();
        aVar.f11442a = strB0;
        aVar.f11443b = strA;
        aVar.c = strK0;
        aVar.d = strP0;
        aVar.f11444e = strZ;
        aVar.f11445f = iD0;
        aVar.f11446g = strP;
        aVar.f11447h = strC;
        aVar.f11448i = strI;
        aVar.f11449j = strR;
        aVar.f11450k = strA2;
        aVar.f11451l = strE;
        iVar.f477b = aVar;
        if (kc.a.f10793h == null) {
            synchronized (kc.a.class) {
                try {
                    if (kc.a.f10793h == null) {
                        kc.a.f10793h = new kc.a(context, iVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.d = kc.a.f10793h;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03f2 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x03fa A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0404 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x0158 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x015e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0177 A[Catch: Exception -> 0x0043, TRY_ENTER, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bc A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ec A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01fe A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x021c A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x022e A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x024c A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x025e A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x027c A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x028e A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02ab A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02b1 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02c1 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02d8 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0336 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0024, B:9:0x002b, B:11:0x0037, B:13:0x003b, B:17:0x0046, B:18:0x0048, B:19:0x0069, B:22:0x00a1, B:40:0x011d, B:41:0x0123, B:43:0x0129, B:45:0x012f, B:47:0x0135, B:49:0x014c, B:61:0x016f, B:64:0x0177, B:66:0x01a5, B:68:0x01bc, B:70:0x01ce, B:89:0x02fa, B:91:0x0336, B:93:0x033e, B:95:0x0368, B:98:0x03e0, B:100:0x03f2, B:102:0x03fc, B:104:0x0404, B:105:0x0424, B:101:0x03fa, B:71:0x01ec, B:73:0x01fe, B:74:0x021c, B:76:0x022e, B:77:0x024c, B:79:0x025e, B:80:0x027c, B:82:0x028e, B:83:0x02ab, B:84:0x02b1, B:86:0x02c1, B:88:0x02d8, B:54:0x0158, B:57:0x0160, B:24:0x00b1, B:26:0x00b7, B:28:0x00c1, B:30:0x00c9, B:32:0x00d9, B:35:0x00e4, B:37:0x0108, B:38:0x0116), top: B:112:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x03df  */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0404, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0177, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x01fe, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x022e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x025e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x028e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x02d8, please report this as an issue */
    public final void a() {
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        int iE;
        androidx.appcompat.app.i iVar;
        kc.a aVar;
        String str5;
        for (int i9 = 0; i9 < this.c.f7943a.size(); i9++) {
            if (((Integer) this.c.f7949i.get(i9)).intValue() != 2) {
                try {
                    if (this.c.J == 4) {
                        this.f10432g = false;
                        int i10 = this.c.K;
                        for (int i11 : f10427h) {
                            if (i11 == i10) {
                                this.f10429b.g(this.c);
                                return;
                            }
                        }
                        l.i("OtaDownloadTask", "stale PAUSED with result=" + this.c.K + ", continue download instead of reporting SUCCESS");
                        this.c.J = 2;
                    }
                    String str6 = (String) this.c.f7948h.get(i9);
                    String str7 = (String) this.c.f7947g.get(i9);
                    String str8 = (String) this.c.I.get(i9);
                    ic.f.f9938f.u("cdn", "download_url_type");
                    if ((((Integer) this.c.c.get(i9)).intValue() == 0 || ((Integer) this.c.c.get(i9)).intValue() == 1) && !n8.h.I() && ic.f.f9938f.c("is_band_width_control", false) && ic.f.f9938f.c("auto_download", false) && !((String) this.c.I.get(i9)).isEmpty() && this.c.I.get(i9) != null) {
                        ArrayList arrayList = ec.g.f8747a;
                        int iE2 = ic.f.f9938f.e(0, "flow_control_pcdn_retry_count");
                        l.c("ABUpdateUtils", "PcdnDownload failedCounts: " + iE2 + "/3");
                        if (iE2 < 3) {
                            l.c("OtaDownloadTask", "flowcontrol set pcdn url to auto download");
                            ic.f.f9938f.u("pcdn", "download_url_type");
                            z10 = true;
                        } else {
                            l.c("OtaDownloadTask", "flowcontrol set current pcnd retry count is more than 3 times, so set cnd url to download");
                        }
                        if (!TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8)) {
                            l.d("OtaDownloadTask", "please check manual url and auto and pcdnAuto url not null.");
                            this.c.K = DownloadResult.FAILED.getCode();
                            this.f10429b.g(this.c);
                            return;
                        }
                        if (TextUtils.isEmpty(str6)) {
                            if (TextUtils.isEmpty(str7)) {
                                str = str6;
                            } else {
                                str = str6;
                                if (TextUtils.isEmpty(str8)) {
                                    str3 = str;
                                    str2 = str7;
                                } else {
                                    str2 = str7;
                                    str3 = str8;
                                }
                            }
                            if (com.oplus.ota.shelf.g.q()) {
                                str5 = ((String) this.c.f7943a.get(i9)) + "_" + ((String) this.c.f7944b.get(i9));
                                if (hd.e.b(str5)) {
                                    l.d("OtaDownloadTask", "please check sotaFileName and sotaFileName is illegal.");
                                    this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                                    this.f10429b.g(this.c);
                                    return;
                                }
                                if (31 == ((Integer) this.c.c.get(i9)).intValue()) {
                                    this.f10431f = new File(hd.e.k(), str5 + "_patch");
                                } else if (30 == ((Integer) this.c.c.get(i9)).intValue()) {
                                    this.f10431f = new File(hd.e.k(), str5 + ".apk");
                                } else if (40 == ((Integer) this.c.c.get(i9)).intValue()) {
                                    this.f10431f = new File(hd.e.k(), str5 + ".opex");
                                } else if (50 == ((Integer) this.c.c.get(i9)).intValue()) {
                                    this.f10431f = new File(hd.e.l(this.f10428a), str5 + ".zip");
                                } else if (60 == ((Integer) this.c.c.get(i9)).intValue()) {
                                    this.f10431f = new File(hd.e.k(), str5 + ".apex");
                                } else {
                                    l.d("OtaDownloadTask", "apk patch or opex patch file, not support now!");
                                }
                            } else {
                                str4 = (String) this.c.f7943a.get(i9);
                                if (hd.e.b(str4)) {
                                    l.d("OtaDownloadTask", "please check otaFileName and otaFileName is illegal.");
                                    this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                                    this.f10429b.g(this.c);
                                    return;
                                }
                                this.f10431f = new File(hd.e.g() + File.separator + str4 + ".zip");
                            }
                            l.i("OtaDownloadTask", " getAbsolutePath = " + this.f10431f.getAbsolutePath());
                            if (n8.g.N(hd.e.m()) >= ((Long) this.c.d.get(i9)).longValue() - ic.b.f9933g.m() && !this.f10431f.exists()) {
                                l.i("OtaDownloadTask", " sd card space not enough, require " + this.c.f7950j);
                                this.c.K = DownloadResult.FAILED_NO_SPACE.getCode();
                                this.f10429b.g(this.c);
                                return;
                            }
                            this.c.f7951p.set(i9, this.f10431f.getAbsolutePath());
                            boolean zC = ic.f.f9938f.c("auto_download", false);
                            int iE3 = ic.f.f9938f.e(-1, "support_mobile");
                            kc.b bVar = new kc.b((String) this.c.f7952r.get(i9), str, str2, str3, (String) this.c.f7951p.get(i9), (String) this.c.f7945e.get(i9), ((Long) this.c.d.get(i9)).longValue(), ((Integer) this.c.c.get(i9)).intValue(), ((Long) this.c.H.get(i9)).longValue());
                            bVar.f10807l = this;
                            bVar.f10804i = zC;
                            bVar.f10805j = z10;
                            bVar.f10806k = iE3 == 0;
                            kc.b bVarA = bVar.a();
                            iE = ic.f.f9938f.e(3, "download_threads_number");
                            iVar = this.f10430e;
                            if (iE <= 0) {
                                s4.a.k("Config", "download thread num <= 0, use default");
                            } else {
                                iVar.f476a = iE;
                            }
                            aVar = this.d;
                            if (iE != aVar.c.f476a) {
                                androidx.appcompat.app.i iVar2 = this.f10430e;
                                aVar.d = Executors.newFixedThreadPool(iVar2.f476a);
                                aVar.c = iVar2;
                                l.c("OtaDownloadTask", "update thread num:" + iE);
                            }
                            this.c.f7949i.set(i9, 1);
                            this.c.J = 2;
                            this.d.c(bVarA);
                            return;
                        }
                        str = str7;
                        str2 = str;
                        str3 = str8;
                        if (com.oplus.ota.shelf.g.q()) {
                            str5 = ((String) this.c.f7943a.get(i9)) + "_" + ((String) this.c.f7944b.get(i9));
                            if (hd.e.b(str5)) {
                                l.d("OtaDownloadTask", "please check sotaFileName and sotaFileName is illegal.");
                                this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                                this.f10429b.g(this.c);
                                return;
                            }
                            if (31 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + "_patch");
                            } else if (30 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + ".apk");
                            } else if (40 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + ".opex");
                            } else if (50 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.l(this.f10428a), str5 + ".zip");
                            } else if (60 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + ".apex");
                            } else {
                                l.d("OtaDownloadTask", "apk patch or opex patch file, not support now!");
                            }
                        } else {
                            str4 = (String) this.c.f7943a.get(i9);
                            if (hd.e.b(str4)) {
                                l.d("OtaDownloadTask", "please check otaFileName and otaFileName is illegal.");
                                this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                                this.f10429b.g(this.c);
                                return;
                            }
                            this.f10431f = new File(hd.e.g() + File.separator + str4 + ".zip");
                        }
                        l.i("OtaDownloadTask", " getAbsolutePath = " + this.f10431f.getAbsolutePath());
                        if (n8.g.N(hd.e.m()) >= ((Long) this.c.d.get(i9)).longValue() - ic.b.f9933g.m()) {
                        }
                        this.c.f7951p.set(i9, this.f10431f.getAbsolutePath());
                        boolean zC2 = ic.f.f9938f.c("auto_download", false);
                        int iE4 = ic.f.f9938f.e(-1, "support_mobile");
                        kc.b bVar2 = new kc.b((String) this.c.f7952r.get(i9), str, str2, str3, (String) this.c.f7951p.get(i9), (String) this.c.f7945e.get(i9), ((Long) this.c.d.get(i9)).longValue(), ((Integer) this.c.c.get(i9)).intValue(), ((Long) this.c.H.get(i9)).longValue());
                        bVar2.f10807l = this;
                        bVar2.f10804i = zC2;
                        bVar2.f10805j = z10;
                        bVar2.f10806k = iE4 == 0;
                        kc.b bVarA2 = bVar2.a();
                        iE = ic.f.f9938f.e(3, "download_threads_number");
                        iVar = this.f10430e;
                        if (iE <= 0) {
                            s4.a.k("Config", "download thread num <= 0, use default");
                        } else {
                            iVar.f476a = iE;
                        }
                        aVar = this.d;
                        if (iE != aVar.c.f476a) {
                            androidx.appcompat.app.i iVar3 = this.f10430e;
                            aVar.d = Executors.newFixedThreadPool(iVar3.f476a);
                            aVar.c = iVar3;
                            l.c("OtaDownloadTask", "update thread num:" + iE);
                        }
                        this.c.f7949i.set(i9, 1);
                        this.c.J = 2;
                        this.d.c(bVarA2);
                        return;
                    }
                    l.c("OtaDownloadTask", "flowcontrol set current download url to cdn");
                    z10 = false;
                    if (!TextUtils.isEmpty(str6)) {
                    }
                    if (TextUtils.isEmpty(str6)) {
                        if (TextUtils.isEmpty(str7)) {
                            str = str6;
                        } else {
                            str = str6;
                            if (TextUtils.isEmpty(str8)) {
                                str3 = str;
                                str2 = str7;
                            } else {
                                str2 = str7;
                                str3 = str8;
                            }
                        }
                        if (com.oplus.ota.shelf.g.q()) {
                            str5 = ((String) this.c.f7943a.get(i9)) + "_" + ((String) this.c.f7944b.get(i9));
                            if (hd.e.b(str5)) {
                                l.d("OtaDownloadTask", "please check sotaFileName and sotaFileName is illegal.");
                                this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                                this.f10429b.g(this.c);
                                return;
                            }
                            if (31 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + "_patch");
                            } else if (30 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + ".apk");
                            } else if (40 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + ".opex");
                            } else if (50 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.l(this.f10428a), str5 + ".zip");
                            } else if (60 == ((Integer) this.c.c.get(i9)).intValue()) {
                                this.f10431f = new File(hd.e.k(), str5 + ".apex");
                            } else {
                                l.d("OtaDownloadTask", "apk patch or opex patch file, not support now!");
                            }
                        } else {
                            str4 = (String) this.c.f7943a.get(i9);
                            if (hd.e.b(str4)) {
                                l.d("OtaDownloadTask", "please check otaFileName and otaFileName is illegal.");
                                this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                                this.f10429b.g(this.c);
                                return;
                            }
                            this.f10431f = new File(hd.e.g() + File.separator + str4 + ".zip");
                        }
                        l.i("OtaDownloadTask", " getAbsolutePath = " + this.f10431f.getAbsolutePath());
                        if (n8.g.N(hd.e.m()) >= ((Long) this.c.d.get(i9)).longValue() - ic.b.f9933g.m()) {
                        }
                        this.c.f7951p.set(i9, this.f10431f.getAbsolutePath());
                        boolean zC3 = ic.f.f9938f.c("auto_download", false);
                        int iE5 = ic.f.f9938f.e(-1, "support_mobile");
                        kc.b bVar3 = new kc.b((String) this.c.f7952r.get(i9), str, str2, str3, (String) this.c.f7951p.get(i9), (String) this.c.f7945e.get(i9), ((Long) this.c.d.get(i9)).longValue(), ((Integer) this.c.c.get(i9)).intValue(), ((Long) this.c.H.get(i9)).longValue());
                        bVar3.f10807l = this;
                        bVar3.f10804i = zC3;
                        bVar3.f10805j = z10;
                        bVar3.f10806k = iE5 == 0;
                        kc.b bVarA3 = bVar3.a();
                        iE = ic.f.f9938f.e(3, "download_threads_number");
                        iVar = this.f10430e;
                        if (iE <= 0) {
                            s4.a.k("Config", "download thread num <= 0, use default");
                        } else {
                            iVar.f476a = iE;
                        }
                        aVar = this.d;
                        if (iE != aVar.c.f476a) {
                            androidx.appcompat.app.i iVar4 = this.f10430e;
                            aVar.d = Executors.newFixedThreadPool(iVar4.f476a);
                            aVar.c = iVar4;
                            l.c("OtaDownloadTask", "update thread num:" + iE);
                        }
                        this.c.f7949i.set(i9, 1);
                        this.c.J = 2;
                        this.d.c(bVarA3);
                        return;
                    }
                    str = str7;
                    str2 = str;
                    str3 = str8;
                    if (com.oplus.ota.shelf.g.q()) {
                        str5 = ((String) this.c.f7943a.get(i9)) + "_" + ((String) this.c.f7944b.get(i9));
                        if (hd.e.b(str5)) {
                            l.d("OtaDownloadTask", "please check sotaFileName and sotaFileName is illegal.");
                            this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                            this.f10429b.g(this.c);
                            return;
                        }
                        if (31 == ((Integer) this.c.c.get(i9)).intValue()) {
                            this.f10431f = new File(hd.e.k(), str5 + "_patch");
                        } else if (30 == ((Integer) this.c.c.get(i9)).intValue()) {
                            this.f10431f = new File(hd.e.k(), str5 + ".apk");
                        } else if (40 == ((Integer) this.c.c.get(i9)).intValue()) {
                            this.f10431f = new File(hd.e.k(), str5 + ".opex");
                        } else if (50 == ((Integer) this.c.c.get(i9)).intValue()) {
                            this.f10431f = new File(hd.e.l(this.f10428a), str5 + ".zip");
                        } else if (60 == ((Integer) this.c.c.get(i9)).intValue()) {
                            this.f10431f = new File(hd.e.k(), str5 + ".apex");
                        } else {
                            l.d("OtaDownloadTask", "apk patch or opex patch file, not support now!");
                        }
                    } else {
                        str4 = (String) this.c.f7943a.get(i9);
                        if (hd.e.b(str4)) {
                            l.d("OtaDownloadTask", "please check otaFileName and otaFileName is illegal.");
                            this.c.K = DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.getCode();
                            this.f10429b.g(this.c);
                            return;
                        }
                        this.f10431f = new File(hd.e.g() + File.separator + str4 + ".zip");
                    }
                    l.i("OtaDownloadTask", " getAbsolutePath = " + this.f10431f.getAbsolutePath());
                    if (n8.g.N(hd.e.m()) >= ((Long) this.c.d.get(i9)).longValue() - ic.b.f9933g.m()) {
                    }
                    this.c.f7951p.set(i9, this.f10431f.getAbsolutePath());
                    boolean zC4 = ic.f.f9938f.c("auto_download", false);
                    int iE6 = ic.f.f9938f.e(-1, "support_mobile");
                    kc.b bVar4 = new kc.b((String) this.c.f7952r.get(i9), str, str2, str3, (String) this.c.f7951p.get(i9), (String) this.c.f7945e.get(i9), ((Long) this.c.d.get(i9)).longValue(), ((Integer) this.c.c.get(i9)).intValue(), ((Long) this.c.H.get(i9)).longValue());
                    bVar4.f10807l = this;
                    bVar4.f10804i = zC4;
                    bVar4.f10805j = z10;
                    bVar4.f10806k = iE6 == 0;
                    kc.b bVarA4 = bVar4.a();
                    iE = ic.f.f9938f.e(3, "download_threads_number");
                    iVar = this.f10430e;
                    if (iE <= 0) {
                        s4.a.k("Config", "download thread num <= 0, use default");
                    } else {
                        iVar.f476a = iE;
                    }
                    aVar = this.d;
                    if (iE != aVar.c.f476a) {
                        androidx.appcompat.app.i iVar5 = this.f10430e;
                        aVar.d = Executors.newFixedThreadPool(iVar5.f476a);
                        aVar.c = iVar5;
                        l.c("OtaDownloadTask", "update thread num:" + iE);
                    }
                    this.c.f7949i.set(i9, 1);
                    this.c.J = 2;
                    this.d.c(bVarA4);
                    return;
                } catch (Exception e3) {
                    l.c("OtaDownloadTask", "Download exception" + e3.toString());
                    this.c.K = DownloadResult.FAILED.getCode();
                    this.f10429b.g(this.c);
                    return;
                }
            }
        }
        this.c.K = DownloadResult.SUCCESS.getCode();
        this.f10429b.g(this.c);
    }

    @Override // jc.c
    public final void cancel() {
        PackageListInfo packageListInfo;
        l.c("OtaDownloadTask", "receive cancel request");
        int i9 = 0;
        while (true) {
            packageListInfo = this.c;
            if (i9 >= packageListInfo.f7949i.size()) {
                break;
            }
            packageListInfo.f7949i.set(i9, 0);
            packageListInfo.f7950j.set(i9, 0L);
            i9++;
        }
        packageListInfo.K = DownloadResult.CANCELED.getCode();
        if (packageListInfo.J == 2) {
            this.d.b();
        } else {
            this.f10429b.g(packageListInfo);
        }
    }

    @Override // jc.c
    public final PackageListInfo d() {
        return this.c;
    }

    @Override // jc.c
    public final void h() {
        PackageListInfo packageListInfo;
        int i9 = 0;
        while (true) {
            packageListInfo = this.c;
            if (i9 >= packageListInfo.f7943a.size()) {
                break;
            }
            String str = (String) packageListInfo.f7952r.get(i9);
            kc.a aVar = this.d;
            aVar.getClass();
            ArrayList arrayList = kc.a.f10792g;
            if (arrayList.size() >= 1) {
                arrayList.clear();
            }
            aVar.f10794a.c(str);
            i9++;
        }
        for (int i10 = 0; i10 < packageListInfo.f7951p.size(); i10++) {
            try {
                File file = new File((String) packageListInfo.f7951p.get(i10));
                if (file.exists()) {
                    l.c("OtaDownloadTask", "delete downloaded file " + packageListInfo.f7951p + ", result=" + file.delete());
                }
            } catch (Exception e3) {
                l.c("OtaDownloadTask", "error occur while cleaning files:" + e3.getMessage());
            }
        }
    }

    @Override // jc.c
    public final void p(boolean z10) {
        int code = (z10 ? DownloadResult.PAUSED_AUTO_JOB : DownloadResult.PAUSED_MANUAL).getCode();
        if (z10) {
            l.c("OtaDownloadTask", "pause is due to job!");
        } else {
            l.c("OtaDownloadTask", "pause is due to other!");
        }
        this.f10432g = true;
        if (ic.f.f9938f.c("flow_control_need_delay_start", false)) {
            this.c.K = DownloadResult.FLOW_CONTROL_SINGLE_PIECE_DOWNLOAD_FINISH.getCode();
            this.c.J = 4;
            this.f10432g = false;
            if (this.d.b()) {
                return;
            }
            l.i("OtaDownloadTask", "flow control pause ignored by downloader, notify result directly");
            this.f10429b.g(this.c);
            return;
        }
        if (!this.d.b()) {
            this.f10432g = false;
            l.i("OtaDownloadTask", "pause request ignored by downloader throttle");
        } else {
            PackageListInfo packageListInfo = this.c;
            packageListInfo.K = code;
            packageListInfo.J = 4;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.f7943a.size() != 0) {
            ic.f.f9938f.p("flow_control_need_delay_start", false);
            a();
        } else {
            this.c.K = DownloadResult.FAILED_FILE_DELETE.getCode();
            this.f10429b.g(this.c);
        }
    }
}
