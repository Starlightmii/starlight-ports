package com.heytap.mcssdk.e;

import android.content.Context;
import android.content.Intent;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5078a = "a";

    @Override // com.heytap.mcssdk.e.d
    public f7.a a(Context context, int i7, Intent intent) {
        if (4105 == i7) {
            return a(intent, i7);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a3: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:11:0x00a3 */
    @Override // com.heytap.mcssdk.e.c
    public f7.a a(Intent intent, int i7) {
        com.heytap.mcssdk.c.b bVar;
        Exception e10;
        String str;
        com.heytap.mcssdk.c.b bVar2;
        com.heytap.mcssdk.c.b bVar3 = null;
        try {
            try {
                bVar = new com.heytap.mcssdk.c.b();
                try {
                    bVar.a(Integer.parseInt(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5055y))));
                    bVar.b(Integer.parseInt(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5054x))));
                    bVar.e(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5038g)));
                    bVar.a(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5056z)));
                    bVar.b(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.A)));
                    bVar.g(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5036e)));
                    String str2 = f5078a;
                    com.heytap.mcssdk.utils.d.b(str2, "parseMessageByIntent() finally will get miniProgramPkg");
                    try {
                        com.heytap.mcssdk.utils.d.b(str2, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                        bVar.f(intent.getStringExtra("miniProgramPkg"));
                        com.heytap.mcssdk.utils.d.b("OnHandleIntent-message:" + bVar.toString());
                        return bVar;
                    } catch (Exception e11) {
                        com.heytap.mcssdk.utils.d.b("OnHandleIntent--" + e11.getMessage() + StringUtils.SPACE);
                        return bVar;
                    }
                } catch (Exception e12) {
                    e10 = e12;
                    com.heytap.mcssdk.utils.d.b("OnHandleIntent--" + e10.getMessage());
                    String str3 = f5078a;
                    com.heytap.mcssdk.utils.d.b(str3, "parseMessageByIntent() finally will get miniProgramPkg");
                    if (bVar != null) {
                        try {
                            com.heytap.mcssdk.utils.d.b(str3, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                            bVar.f(intent.getStringExtra("miniProgramPkg"));
                            com.heytap.mcssdk.utils.d.b("OnHandleIntent-message:" + bVar.toString());
                        } catch (Exception e13) {
                            com.heytap.mcssdk.utils.d.b("OnHandleIntent--" + e13.getMessage() + StringUtils.SPACE);
                        }
                    }
                    return bVar;
                }
            } catch (Throwable unused) {
                bVar3 = bVar2;
                str = f5078a;
                com.heytap.mcssdk.utils.d.b(str, "parseMessageByIntent() finally will get miniProgramPkg");
                if (bVar3 != null) {
                    try {
                        com.heytap.mcssdk.utils.d.b(str, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                        bVar3.f(intent.getStringExtra("miniProgramPkg"));
                        com.heytap.mcssdk.utils.d.b("OnHandleIntent-message:" + bVar3.toString());
                    } catch (Exception e14) {
                        com.heytap.mcssdk.utils.d.b("OnHandleIntent--" + e14.getMessage() + StringUtils.SPACE);
                    }
                }
                return bVar3;
            }
        } catch (Exception e15) {
            bVar = null;
            e10 = e15;
        } catch (Throwable unused2) {
            str = f5078a;
            com.heytap.mcssdk.utils.d.b(str, "parseMessageByIntent() finally will get miniProgramPkg");
            if (bVar3 != null) {
                com.heytap.mcssdk.utils.d.b(str, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                bVar3.f(intent.getStringExtra("miniProgramPkg"));
                com.heytap.mcssdk.utils.d.b("OnHandleIntent-message:" + bVar3.toString());
            }
            return bVar3;
        }
    }
}
