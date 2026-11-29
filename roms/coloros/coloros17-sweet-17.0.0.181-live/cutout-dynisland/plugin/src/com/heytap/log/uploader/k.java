package com.heytap.log.uploader;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.heytap.log.Logger;
import com.heytap.log.Settings;
import com.heytap.log.UrlProvider;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.nx.obus.TaskStatisicsBean;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.systemui.plugins.r8.T3;
import com.oplus.systemui.plugins.r8.Tb;
import com.oplus.utrace.hlog.HLogUtils;
import com.oplus.utrace.hlog.HLogUtils$buildLogger$idProvider$1;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.utrace.lib.SdkConfigData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public long a;
    public Settings b;
    public int c;
    public g d;
    public j e;
    public String f;
    public com.heytap.log.appender.a g;
    public com.heytap.log.core.bean.c h;
    public com.heytap.log.config.a i;
    public com.heytap.log.log.h j;
    public Logger k;
    public String l;
    public Tb m;
    public String n;
    public String o;
    public String p;
    public String q;
    public com.heytap.log.collect.b r;
    public int s;
    public HandlerThread t;
    public boolean u;

    public static void a(k kVar, h hVar) {
        Settings settings = kVar.b;
        Logger logger = kVar.k;
        logger.c("UpMgr", "uploadMultiFile body:" + hVar);
        logger.c("UpMgr", "isWifiStatusConnect:" + com.heytap.log.util.c.k());
        boolean z = hVar.d;
        String str = hVar.e;
        if (z && !com.heytap.log.util.c.k()) {
            logger.o("upload_log_info", "upload task need wifi connect");
            kVar.i(hVar, -121, "upload task need wifi connect");
            return;
        }
        try {
            com.heytap.log.appender.a aVar = kVar.g;
            if (aVar != null) {
                aVar.v();
            }
            settings.getClass();
            Thread.sleep(500L);
            boolean zI = logger.m.i(Long.parseLong(str));
            logger.c("UpMgr", "isValid:" + zI);
            if (!zI) {
                j jVar = kVar.e;
                if (jVar != null) {
                    jVar.onUploaderFailed("traceId " + str + " have not found !");
                    return;
                }
                return;
            }
            if (logger.l()) {
                logger.b("UpMgr", "makeUploadFiles body.startTime : " + hVar.b);
                logger.b("UpMgr", "makeUploadFiles body.endTime : " + hVar.c);
            }
            TraceConfigDto traceConfigDtoF = logger.m.f(Long.parseLong(str));
            if (traceConfigDtoF == null) {
                logger.b("UpMgr", "makeUploadFiles bodyDto is null ");
                j jVar2 = kVar.e;
                if (jVar2 != null) {
                    jVar2.onUploaderFailed("traceId " + str + " have not found !");
                    return;
                }
                return;
            }
            long jK = ((long) traceConfigDtoF.k()) * ConstValuesKt.MB;
            if (jK < ConstValuesKt.MB) {
                jK = 10485760;
            }
            boolean zL = logger.l();
            com.heytap.log.config.a aVar2 = kVar.i;
            if (zL) {
                logger.b("UpMgr", "makeUploadFiles zipMax : " + jK);
                StringBuilder sb = new StringBuilder("makeUploadFiles log file direction : ");
                aVar2.getClass();
                sb.append(com.heytap.log.config.a.m(settings, traceConfigDtoF));
                logger.b("UpMgr", sb.toString());
                logger.b("UpMgr", "makeUploadFiles zipLogPath file direction : " + kVar.f);
            }
            String str2 = settings.k;
            long j = hVar.b;
            long j2 = hVar.c;
            aVar2.getClass();
            com.heytap.log.core.bean.b.C(str2, j, j2, com.heytap.log.config.a.m(settings, traceConfigDtoF), kVar.f, hVar.e, jK, new com.heytap.log.collect.auto.d(kVar, hVar));
        } catch (Exception e) {
            logger.d("UpMgr", e.toString());
            kVar.i(hVar, -1, e.toString());
        }
    }

    public static boolean j(Settings settings) {
        settings.getClass();
        if (settings.g != null && !TextUtils.isEmpty(HLogUtils.buildLogger$lambda$9())) {
            return true;
        }
        HLogUtils$buildLogger$idProvider$1 hLogUtils$buildLogger$idProvider$1 = settings.f;
        if (hLogUtils$buildLogger$idProvider$1 != null) {
            return (TextUtils.isEmpty(hLogUtils$buildLogger$idProvider$1.getDuid()) && TextUtils.isEmpty(hLogUtils$buildLogger$idProvider$1.getGuid()) && TextUtils.isEmpty(hLogUtils$buildLogger$idProvider$1.getOuid())) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0129 A[Catch: Exception -> 0x0126, TryCatch #1 {Exception -> 0x0126, blocks: (B:60:0x00e6, B:62:0x00f0, B:64:0x00fa, B:66:0x0104, B:70:0x0129, B:72:0x0132, B:74:0x013c, B:76:0x0146, B:78:0x016d, B:80:0x0174, B:82:0x017e, B:85:0x0189, B:87:0x0193, B:88:0x0197, B:90:0x019f, B:92:0x01c9, B:94:0x01d2, B:96:0x01dd, B:97:0x01f5, B:99:0x01fb, B:93:0x01cd), top: B:108:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x016d A[Catch: Exception -> 0x0126, TryCatch #1 {Exception -> 0x0126, blocks: (B:60:0x00e6, B:62:0x00f0, B:64:0x00fa, B:66:0x0104, B:70:0x0129, B:72:0x0132, B:74:0x013c, B:76:0x0146, B:78:0x016d, B:80:0x0174, B:82:0x017e, B:85:0x0189, B:87:0x0193, B:88:0x0197, B:90:0x019f, B:92:0x01c9, B:94:0x01d2, B:96:0x01dd, B:97:0x01f5, B:99:0x01fb, B:93:0x01cd), top: B:108:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0174 A[Catch: Exception -> 0x0126, TryCatch #1 {Exception -> 0x0126, blocks: (B:60:0x00e6, B:62:0x00f0, B:64:0x00fa, B:66:0x0104, B:70:0x0129, B:72:0x0132, B:74:0x013c, B:76:0x0146, B:78:0x016d, B:80:0x0174, B:82:0x017e, B:85:0x0189, B:87:0x0193, B:88:0x0197, B:90:0x019f, B:92:0x01c9, B:94:0x01d2, B:96:0x01dd, B:97:0x01f5, B:99:0x01fb, B:93:0x01cd), top: B:108:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0189 A[Catch: Exception -> 0x0126, TryCatch #1 {Exception -> 0x0126, blocks: (B:60:0x00e6, B:62:0x00f0, B:64:0x00fa, B:66:0x0104, B:70:0x0129, B:72:0x0132, B:74:0x013c, B:76:0x0146, B:78:0x016d, B:80:0x0174, B:82:0x017e, B:85:0x0189, B:87:0x0193, B:88:0x0197, B:90:0x019f, B:92:0x01c9, B:94:0x01d2, B:96:0x01dd, B:97:0x01f5, B:99:0x01fb, B:93:0x01cd), top: B:108:0x00e6 }] */
    public final ArrayList b(ArrayList arrayList) {
        String packageName;
        ArrayList arrayList2;
        String strB;
        String str;
        String strBuildLogger$lambda$9;
        ArrayList arrayList3 = arrayList;
        Logger logger = this.k;
        ArrayList arrayList4 = null;
        if (arrayList3 == null || arrayList3.size() == 0) {
            com.heytap.log.config.b bVar = logger.m;
            if (bVar == null) {
                return null;
            }
            com.heytap.log.util.f.a().f(bVar.e, "");
            bVar.d = "";
            return null;
        }
        Settings settings = this.b;
        if (TextUtils.isEmpty(settings.h)) {
            Context context = com.heytap.log.util.a.e;
            packageName = context != null ? context.getPackageName() : "";
        } else {
            packageName = settings.h;
        }
        ArrayList arrayList5 = new ArrayList();
        try {
            T3 t3 = settings.g;
            int[] iArr = UrlProvider.a;
            if (t3 != null) {
                if (HLogUtils.buildLogger$lambda$9() == null) {
                    strBuildLogger$lambda$9 = "";
                } else {
                    settings.g.getClass();
                    strBuildLogger$lambda$9 = HLogUtils.buildLogger$lambda$9();
                }
                strB = com.heytap.log.util.c.b(iArr, strBuildLogger$lambda$9);
            } else {
                logger.o("UpMgr", "ImeiProvider is null");
                strB = com.heytap.log.util.c.b(iArr, "");
            }
            HLogUtils$buildLogger$idProvider$1 hLogUtils$buildLogger$idProvider$1 = settings.f;
            if (hLogUtils$buildLogger$idProvider$1 == null) {
                logger.o("UpMgr", "OpenIdProvider is null, can not match task");
                return null;
            }
            String strB2 = com.heytap.log.util.c.b(iArr, hLogUtils$buildLogger$idProvider$1.getDuid() == null ? "" : settings.f.getDuid());
            String strB3 = com.heytap.log.util.c.b(iArr, settings.f.getGuid() == null ? "" : settings.f.getGuid());
            String strB4 = com.heytap.log.util.c.b(iArr, settings.f.getOuid() == null ? "" : settings.f.getOuid());
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2) && TextUtils.isEmpty(strB3) && TextUtils.isEmpty(strB4)) {
                if (!logger.l()) {
                    return null;
                }
                logger.d("UpMgr", "duid guid ouid can not empty");
                return null;
            }
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                int i2 = i + 1;
                TraceConfigDto traceConfigDto = (TraceConfigDto) obj;
                arrayList2 = arrayList4;
                if (traceConfigDto.d().contains(strB)) {
                    if (traceConfigDto.f() == 1) {
                        str = strB4;
                        if (traceConfigDto.f() != 1) {
                            arrayList5.add(traceConfigDto);
                        } else {
                            arrayList5.add(traceConfigDto);
                        }
                    } else {
                        str = strB4;
                        if (traceConfigDto.f() != 1) {
                            arrayList5.add(traceConfigDto);
                        } else {
                            arrayList5.add(traceConfigDto);
                        }
                    }
                    arrayList3 = arrayList;
                    strB4 = str;
                } else {
                    try {
                        if (traceConfigDto.d().contains(strB2) || traceConfigDto.d().contains(strB3) || traceConfigDto.d().contains(strB4)) {
                            if (traceConfigDto.f() == 1 || TextUtils.isEmpty(traceConfigDto.s()) || TextUtils.equals(traceConfigDto.s(), packageName)) {
                                str = strB4;
                                if ((traceConfigDto.f() != 1 || TextUtils.isEmpty(traceConfigDto.s()) || packageName.contains(traceConfigDto.s())) && traceConfigDto.r() > -1) {
                                    arrayList5.add(traceConfigDto);
                                }
                            } else {
                                StringBuilder sb = new StringBuilder();
                                sb.append("打捞任务ID: ");
                                str = strB4;
                                sb.append(traceConfigDto.r());
                                sb.append(traceConfigDto.s());
                                sb.append(" 包名不匹配");
                                logger.o("UpMgr", sb.toString());
                            }
                            arrayList3 = arrayList;
                            strB4 = str;
                        } else {
                            logger.o("UpMgr", "打捞任务ID: " + traceConfigDto.r() + " 设备ID不匹配");
                        }
                    } catch (Exception e) {
                        e = e;
                        logger.o("UpMgr", "getLastestConfig error:" + e.getMessage());
                        return arrayList2;
                    }
                }
                arrayList4 = arrayList2;
                i = i2;
            }
            arrayList2 = arrayList4;
            if (arrayList5.size() > 0) {
                TraceConfigDto traceConfigDto2 = (TraceConfigDto) arrayList5.get(0);
                TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(traceConfigDto2.r(), logger.k.k, traceConfigDto2.s(), 200, "", 0L);
                Context context2 = logger.g;
                com.heytap.log.nx.obus.b bVar2 = logger.l;
                if (bVar2 != null) {
                    bVar2.c(context2, "sdk_rev_task", taskStatisicsBean);
                }
            } else {
                logger.o("UpMgr", "没有符合匹配的打捞任务!");
            }
            logger.m.k(arrayList5);
            if (logger.l()) {
                logger.b("UpMgr", "valid lastedConfigList info : " + arrayList5.toString());
            }
            if (arrayList5.size() == 0) {
                com.heytap.log.config.b bVar3 = logger.m;
                bVar3.getClass();
                com.heytap.log.util.f.a().f(bVar3.e, "");
                bVar3.d = "";
            }
            return arrayList5;
        } catch (Exception e2) {
            e = e2;
            arrayList2 = null;
        }
    }

    public final String c(String str) {
        try {
            if (TextUtils.isEmpty(this.p) || !this.n.equalsIgnoreCase(str)) {
                this.p = "222%23" + com.heytap.log.util.c.b(UrlProvider.a, str);
                this.n = str;
            }
            if (!TextUtils.isEmpty(this.p) && !"222%23".equals(this.p)) {
                return this.p;
            }
        } catch (Exception e) {
            this.k.d("UpMgr", "getEncryptedImei : " + e.toString());
        }
        return str;
    }

    public final String d(String str) {
        try {
            if (TextUtils.isEmpty(this.q) || !str.equalsIgnoreCase(this.o)) {
                this.q = "222%23" + com.heytap.log.util.c.b(UrlProvider.a, str);
                this.o = str;
            }
            if (!TextUtils.isEmpty(this.q) && !"222%23".equals(this.q)) {
                return this.q;
            }
        } catch (Exception e) {
            this.k.d("UpMgr", "getEncryptedOpenId : " + e.toString());
        }
        return str;
    }

    public final String e(Settings.IOpenIdProvider iOpenIdProvider) {
        if (iOpenIdProvider == null) {
            return "";
        }
        String guid = iOpenIdProvider.getGuid() == null ? "" : iOpenIdProvider.getGuid();
        String ouid = iOpenIdProvider.getOuid() == null ? "" : iOpenIdProvider.getOuid();
        String duid = iOpenIdProvider.getDuid() != null ? iOpenIdProvider.getDuid() : "";
        this.k.b("UpMgr", guid + "/" + ouid + "/" + duid);
        StringBuilder sb = new StringBuilder();
        sb.append(guid);
        sb.append("/");
        return com.heytap.log.a.k(sb, ouid, "/", duid);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0142 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0151 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0160 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x016f A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x017e A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x018d A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x019c A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01ab A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01ba A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0106 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0115 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0124 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0133 A[Catch: all -> 0x00da, Exception -> 0x00dd, TryCatch #12 {Exception -> 0x00dd, blocks: (B:71:0x00b8, B:73:0x00be, B:75:0x00d2, B:80:0x00e0, B:82:0x00e8, B:84:0x00f2, B:126:0x01c4, B:128:0x01ca, B:85:0x00fb, B:86:0x00fe, B:88:0x0106, B:89:0x010d, B:91:0x0115, B:92:0x011c, B:94:0x0124, B:95:0x012b, B:97:0x0133, B:98:0x013a, B:100:0x0142, B:101:0x0149, B:103:0x0151, B:104:0x0158, B:106:0x0160, B:107:0x0167, B:109:0x016f, B:110:0x0176, B:112:0x017e, B:113:0x0185, B:115:0x018d, B:116:0x0194, B:118:0x019c, B:119:0x01a3, B:121:0x01ab, B:122:0x01b2, B:124:0x01ba, B:125:0x01c1), top: B:178:0x00b8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList f(com.heytap.log.nx.http.c cVar) throws Throwable {
        FileInputStream fileInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabase;
        int columnIndex;
        int columnIndex2;
        int columnIndex3;
        int columnIndex4;
        int columnIndex5;
        int columnIndex6;
        int columnIndex7;
        int columnIndex8;
        int columnIndex9;
        int columnIndex10;
        int columnIndex11;
        int columnIndex12;
        int columnIndex13;
        Logger logger = this.k;
        String str = this.l;
        ByteArrayOutputStream byteArrayOutputStream2 = 0;
        byteArrayOutputStream2 = 0;
        if (cVar.a != 200) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File file = cVar.d;
        if (file != null) {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                            fileInputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                try {
                                    fileInputStream.close();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            } catch (IOException e2) {
                                throw new RuntimeException(e2);
                            }
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            e.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e4) {
                                    throw new RuntimeException(e4);
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e5) {
                                    throw new RuntimeException(e5);
                                }
                            }
                            byteArray = null;
                        } catch (IOException e6) {
                            e = e6;
                            e.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e7) {
                                    throw new RuntimeException(e7);
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e8) {
                                    throw new RuntimeException(e8);
                                }
                            }
                            byteArray = null;
                        }
                    } catch (FileNotFoundException e9) {
                        e = e9;
                        byteArrayOutputStream = null;
                    } catch (IOException e10) {
                        e = e10;
                        byteArrayOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        if (byteArrayOutputStream2 != 0) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e11) {
                                throw new RuntimeException(e11);
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e12) {
                                throw new RuntimeException(e12);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream2 = file;
                }
            } catch (FileNotFoundException e13) {
                e = e13;
                byteArrayOutputStream = null;
                fileInputStream = null;
            } catch (IOException e14) {
                e = e14;
                byteArrayOutputStream = null;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
            try {
                com.heytap.log.util.c.d(com.heytap.log.util.c.n(byteArray), str);
                cursorRawQuery = com.heytap.log.util.c.e(str).rawQuery("select * from usertrace_config", null);
                try {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            do {
                                TraceConfigDto traceConfigDto = new TraceConfigDto();
                                traceConfigDto.v(logger.k.k);
                                int columnIndex14 = cursorRawQuery.getColumnIndex("data1");
                                if (columnIndex14 != -1) {
                                    traceConfigDto.L(cursorRawQuery.getLong(columnIndex14));
                                }
                                int columnIndex15 = cursorRawQuery.getColumnIndex("data2");
                                if (columnIndex15 != -1) {
                                    String string = cursorRawQuery.getString(columnIndex15);
                                    if (TextUtils.isEmpty(string)) {
                                        logger.d("UpMgr", "warning , platform download empty id");
                                    } else {
                                        traceConfigDto.y(string);
                                        columnIndex = cursorRawQuery.getColumnIndex("data3");
                                        if (columnIndex != -1) {
                                            traceConfigDto.B(cursorRawQuery.getInt(columnIndex));
                                        }
                                        columnIndex2 = cursorRawQuery.getColumnIndex("data4");
                                        if (columnIndex2 != -1) {
                                            traceConfigDto.M(cursorRawQuery.getString(columnIndex2));
                                        }
                                        columnIndex3 = cursorRawQuery.getColumnIndex("data5");
                                        if (columnIndex3 != -1) {
                                            traceConfigDto.u(cursorRawQuery.getLong(columnIndex3));
                                        }
                                        columnIndex4 = cursorRawQuery.getColumnIndex("data6");
                                        if (columnIndex4 != -1) {
                                            traceConfigDto.z(cursorRawQuery.getLong(columnIndex4));
                                        }
                                        columnIndex5 = cursorRawQuery.getColumnIndex("data7");
                                        if (columnIndex5 != -1) {
                                            traceConfigDto.A(cursorRawQuery.getInt(columnIndex5));
                                        }
                                        columnIndex6 = cursorRawQuery.getColumnIndex("data8");
                                        if (columnIndex6 != -1) {
                                            traceConfigDto.E(cursorRawQuery.getInt(columnIndex6));
                                        }
                                        columnIndex7 = cursorRawQuery.getColumnIndex("data9");
                                        if (columnIndex7 != -1) {
                                            traceConfigDto.x(cursorRawQuery.getInt(columnIndex7));
                                        }
                                        columnIndex8 = cursorRawQuery.getColumnIndex("data10");
                                        if (columnIndex8 != -1) {
                                            traceConfigDto.F(cursorRawQuery.getInt(columnIndex8));
                                        }
                                        columnIndex9 = cursorRawQuery.getColumnIndex("data11");
                                        if (columnIndex9 != -1) {
                                            traceConfigDto.K(cursorRawQuery.getInt(columnIndex9));
                                        }
                                        columnIndex10 = cursorRawQuery.getColumnIndex("data12");
                                        if (columnIndex10 != -1) {
                                            traceConfigDto.H(cursorRawQuery.getInt(columnIndex10));
                                        }
                                        columnIndex11 = cursorRawQuery.getColumnIndex("data13");
                                        if (columnIndex11 != -1) {
                                            traceConfigDto.I(cursorRawQuery.getInt(columnIndex11));
                                        }
                                        columnIndex12 = cursorRawQuery.getColumnIndex("data14");
                                        if (columnIndex12 != -1) {
                                            traceConfigDto.D(cursorRawQuery.getString(columnIndex12));
                                        }
                                        columnIndex13 = cursorRawQuery.getColumnIndex("data15");
                                        if (columnIndex13 != -1) {
                                            traceConfigDto.w(cursorRawQuery.getString(columnIndex13));
                                        }
                                        arrayList.add(traceConfigDto);
                                    }
                                } else {
                                    columnIndex = cursorRawQuery.getColumnIndex("data3");
                                    if (columnIndex != -1) {
                                        traceConfigDto.B(cursorRawQuery.getInt(columnIndex));
                                    }
                                    columnIndex2 = cursorRawQuery.getColumnIndex("data4");
                                    if (columnIndex2 != -1) {
                                        traceConfigDto.M(cursorRawQuery.getString(columnIndex2));
                                    }
                                    columnIndex3 = cursorRawQuery.getColumnIndex("data5");
                                    if (columnIndex3 != -1) {
                                        traceConfigDto.u(cursorRawQuery.getLong(columnIndex3));
                                    }
                                    columnIndex4 = cursorRawQuery.getColumnIndex("data6");
                                    if (columnIndex4 != -1) {
                                        traceConfigDto.z(cursorRawQuery.getLong(columnIndex4));
                                    }
                                    columnIndex5 = cursorRawQuery.getColumnIndex("data7");
                                    if (columnIndex5 != -1) {
                                        traceConfigDto.A(cursorRawQuery.getInt(columnIndex5));
                                    }
                                    columnIndex6 = cursorRawQuery.getColumnIndex("data8");
                                    if (columnIndex6 != -1) {
                                        traceConfigDto.E(cursorRawQuery.getInt(columnIndex6));
                                    }
                                    columnIndex7 = cursorRawQuery.getColumnIndex("data9");
                                    if (columnIndex7 != -1) {
                                        traceConfigDto.x(cursorRawQuery.getInt(columnIndex7));
                                    }
                                    columnIndex8 = cursorRawQuery.getColumnIndex("data10");
                                    if (columnIndex8 != -1) {
                                        traceConfigDto.F(cursorRawQuery.getInt(columnIndex8));
                                    }
                                    columnIndex9 = cursorRawQuery.getColumnIndex("data11");
                                    if (columnIndex9 != -1) {
                                        traceConfigDto.K(cursorRawQuery.getInt(columnIndex9));
                                    }
                                    columnIndex10 = cursorRawQuery.getColumnIndex("data12");
                                    if (columnIndex10 != -1) {
                                        traceConfigDto.H(cursorRawQuery.getInt(columnIndex10));
                                    }
                                    columnIndex11 = cursorRawQuery.getColumnIndex("data13");
                                    if (columnIndex11 != -1) {
                                        traceConfigDto.I(cursorRawQuery.getInt(columnIndex11));
                                    }
                                    columnIndex12 = cursorRawQuery.getColumnIndex("data14");
                                    if (columnIndex12 != -1) {
                                        traceConfigDto.D(cursorRawQuery.getString(columnIndex12));
                                    }
                                    columnIndex13 = cursorRawQuery.getColumnIndex("data15");
                                    if (columnIndex13 != -1) {
                                        traceConfigDto.w(cursorRawQuery.getString(columnIndex13));
                                    }
                                    arrayList.add(traceConfigDto);
                                }
                            } while (cursorRawQuery.moveToNext());
                            cursorRawQuery.close();
                        }
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        SQLiteDatabase sQLiteDatabase2 = com.heytap.log.util.c.a;
                        if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                            com.heytap.log.util.c.a.close();
                            com.heytap.log.util.c.a = null;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    sQLiteDatabase = com.heytap.log.util.c.a;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        com.heytap.log.util.c.a.close();
                        com.heytap.log.util.c.a = null;
                    }
                    throw th;
                }
            } catch (Exception e16) {
                e = e16;
                cursorRawQuery = null;
            } catch (Throwable th5) {
                th = th5;
                cursorRawQuery = null;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sQLiteDatabase = com.heytap.log.util.c.a;
                if (sQLiteDatabase != null) {
                    com.heytap.log.util.c.a.close();
                    com.heytap.log.util.c.a = null;
                }
                throw th;
            }
        }
        return arrayList;
    }

    public final void g(h hVar, long j) {
        this.k.b("UpMgr", "sendMessageForMultiUpload:" + this.u);
        if (this.u) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = hVar;
            this.d.sendMessageDelayed(messageObtain, j);
        }
    }

    public final void h() {
        String strJ;
        com.heytap.log.core.bean.b.i(this.f);
        com.heytap.log.config.a aVar = this.i;
        Settings settings = this.b;
        TraceConfigDto traceConfigDto = (TraceConfigDto) aVar.c;
        if (traceConfigDto == null || TextUtils.isEmpty(traceConfigDto.i())) {
            strJ = settings.b;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(settings.b);
            strJ = com.heytap.log.a.j(sb, File.separator, "kws");
        }
        if (TextUtils.isEmpty(strJ) || !strJ.contains("kws")) {
            return;
        }
        com.heytap.log.core.bean.b.i(strJ);
    }

    public final void i(h hVar, int i, String str) {
        String str2;
        String packageName;
        com.heytap.log.core.bean.b.i(this.f);
        Logger logger = this.k;
        if (i == -101) {
            logger.m.j(Long.parseLong(hVar.e));
        }
        int i2 = this.c;
        Settings settings = this.b;
        if (i2 < 3 && i != -101) {
            if (settings.n != null) {
                int i3 = i2 + 1;
                this.c = i3;
                g(hVar, (-110 == i ? SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND : 60000L) * ((long) i3));
                return;
            } else {
                int i4 = i2 + 1;
                this.c = i4;
                g(hVar, ((long) i4) * AlwaysPuller.INTERVAL_REBIND);
                return;
            }
        }
        logger.o("upload_log_info", "upload failed");
        this.c = 0;
        j jVar = this.e;
        if (jVar != null) {
            StringBuilder sb = new StringBuilder("run out of retry:");
            str2 = str;
            sb.append(str2);
            jVar.onUploaderFailed(sb.toString());
        } else {
            str2 = str;
        }
        if (this.h == null) {
            logger.d("upload_log_info", "upload code error : HttpDelegate is null");
        } else if (hVar == null) {
            logger.d("upload_log_info", "upload code error : UploadBody is null");
        } else {
            try {
                String str3 = "";
                if (TextUtils.isEmpty(settings.h)) {
                    Context context = com.heytap.log.util.a.e;
                    packageName = context != null ? context.getPackageName() : "";
                } else {
                    packageName = settings.h;
                }
                String str4 = packageName;
                if (j(settings)) {
                    if (settings.g != null) {
                        String strBuildLogger$lambda$9 = HLogUtils.buildLogger$lambda$9();
                        if (!TextUtils.isEmpty(strBuildLogger$lambda$9)) {
                            str3 = strBuildLogger$lambda$9;
                        }
                    }
                    this.n = c(str3);
                    String strD = d(e(settings.f));
                    this.o = strD;
                    String strC = UrlProvider.c(hVar.a, hVar.e, "", i, str2, str4, this.b, this.n, strD);
                    if (logger.l()) {
                        logger.b("NearX-Log", "upload Error Code: " + strC);
                    }
                    com.heytap.log.log.h hVar2 = new com.heytap.log.log.h(1);
                    hVar2.c = strC;
                    com.heytap.log.nx.http.c cVarZ = com.heytap.log.core.bean.c.z(hVar2);
                    if (logger.l()) {
                        logger.b("NearX-Log", "upload Error resp Code: " + cVarZ.a);
                    }
                }
            } catch (Exception e) {
                logger.d("upload_log_info", "upload code error:" + e.toString());
            }
        }
        TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(Long.parseLong(hVar.e), hVar.a, (String) null, i, str, 0L, i);
        Context context2 = logger.g;
        com.heytap.log.nx.obus.b bVar = logger.l;
        if (bVar != null) {
            bVar.c(context2, "sdk_report_task", taskStatisicsBean);
        }
        if (-110 == i) {
            logger.m.j(Long.parseLong(hVar.e));
        }
    }
}
