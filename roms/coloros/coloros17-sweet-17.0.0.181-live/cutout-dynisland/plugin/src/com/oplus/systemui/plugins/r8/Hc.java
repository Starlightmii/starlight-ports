package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import com.oplus.channel.server.IUserContext;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.R;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.sdk.UTraceCompat;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import pantanal.app.bean.CardViewInfoKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hc implements InterfaceC0580tq {
    public static Integer a = null;
    public static Integer b = null;
    public static Float c = null;
    public static Boolean d = null;
    public static Integer e = null;
    public static long f = 0;
    public static Method g = null;
    public static boolean h = false;
    public static boolean i = false;
    public static boolean j = false;

    public static final Object A(C0602uk c0602uk, C0602uk c0602uk2, Function2 function2) throws Throwable {
        Object v6;
        Object objF;
        try {
            v6 = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(c0602uk2, c0602uk);
        } catch (Throwable th) {
            v6 = new V6(th, false);
        }
        if (v6 != IntrinsicsKt.getCOROUTINE_SUSPENDED() && (objF = c0602uk.F(v6)) != fr.j) {
            if (objF instanceof V6) {
                throw ((V6) objF).a;
            }
            return fr.P(objF);
        }
        return IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    public static final String B(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b2 : bytes) {
            sb.append("0123456789abcdef".charAt((b2 & 240) >>> 4));
            sb.append("0123456789abcdef".charAt(b2 & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static Class C(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Void.TYPE ? Void.class : cls;
    }

    public static final void d(View view) {
        ArrayList arrayList;
        int iR;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Iterator it = androidx.core.view.b.a(view).iterator();
        do {
            C0492ql c0492ql = (C0492ql) it;
            if (!c0492ql.hasNext()) {
                return;
            }
            View view2 = (View) c0492ql.next();
            C0489qi c0489qi = (C0489qi) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (c0489qi == null) {
                c0489qi = new C0489qi();
                view2.setTag(R.id.pooling_container_listener_holder_tag, c0489qi);
            }
            arrayList = c0489qi.a;
            iR = H6.R(arrayList);
        } while (-1 >= iR);
        arrayList.get(iR).getClass();
        throw new ClassCastException();
    }

    public static final void e(int i2, int i3) {
        String strE;
        if (i2 <= 0 || i3 <= 0) {
            if (i2 != i3) {
                strE = "Both size " + i2 + " and step " + i3 + " must be greater than zero.";
            } else {
                strE = com.heytap.log.a.e(i2, "size ", " must be greater than zero.");
            }
            throw new IllegalArgumentException(strE.toString());
        }
    }

    public static final ConcurrentHashMap f(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Pair pair : pairs) {
            Object objA = pair.a();
            Object objB = pair.b();
            if (objA != null && objB != null) {
                concurrentHashMap.put(objA, objB);
            }
        }
        return concurrentHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02a2 A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:112:0x02bb A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d6 A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:129:0x0309  */
    /* JADX WARN: Code duplicated, block: B:130:0x030a A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x031d  */
    /* JADX WARN: Code duplicated, block: B:134:0x031e A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0336 A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0360  */
    /* JADX WARN: Code duplicated, block: B:153:0x0361 A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0374  */
    /* JADX WARN: Code duplicated, block: B:157:0x0375 A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0388  */
    /* JADX WARN: Code duplicated, block: B:161:0x0389 A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03c8 A[Catch: all -> 0x0406, TryCatch #5 {all -> 0x0406, blocks: (B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:319:0x03bd, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:177:0x0404 A[LOOP:0: B:174:0x03d0->B:177:0x0404, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x041b A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x042e  */
    /* JADX WARN: Code duplicated, block: B:190:0x042f A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0482 A[Catch: all -> 0x0333, TryCatch #3 {all -> 0x0333, blocks: (B:127:0x0301, B:131:0x0315, B:143:0x033b, B:150:0x0358, B:154:0x036c, B:158:0x0380, B:162:0x0394, B:187:0x0428, B:206:0x048e, B:190:0x042f, B:192:0x0439, B:195:0x0440, B:197:0x044b, B:199:0x0456, B:201:0x0469, B:203:0x046f, B:204:0x047c, B:200:0x0462, B:205:0x0482, B:165:0x039e, B:168:0x03aa, B:184:0x0415, B:186:0x041b, B:183:0x0411, B:161:0x0389, B:157:0x0375, B:153:0x0361, B:146:0x0344, B:149:0x034f, B:134:0x031e, B:136:0x0328, B:139:0x032f, B:142:0x0336, B:130:0x030a, B:169:0x03bd, B:171:0x03c8, B:174:0x03d0, B:180:0x0408, B:181:0x040e), top: B:315:0x0301, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:215:0x04df  */
    /* JADX WARN: Code duplicated, block: B:216:0x04e0 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f4 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0507  */
    /* JADX WARN: Code duplicated, block: B:224:0x0508 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x051b  */
    /* JADX WARN: Code duplicated, block: B:228:0x051c A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x052f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0530 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0543  */
    /* JADX WARN: Code duplicated, block: B:236:0x0544 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0557  */
    /* JADX WARN: Code duplicated, block: B:240:0x0558 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x056b  */
    /* JADX WARN: Code duplicated, block: B:244:0x056c A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0576  */
    /* JADX WARN: Code duplicated, block: B:247:0x0578  */
    /* JADX WARN: Code duplicated, block: B:251:0x0585  */
    /* JADX WARN: Code duplicated, block: B:252:0x0586 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0599  */
    /* JADX WARN: Code duplicated, block: B:256:0x059a A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:260:0x05ae A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:263:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:267:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:268:0x05c8 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x05db  */
    /* JADX WARN: Code duplicated, block: B:272:0x05dc A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:276:0x05f0 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x0603  */
    /* JADX WARN: Code duplicated, block: B:280:0x0604 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x060e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0610  */
    /* JADX WARN: Code duplicated, block: B:287:0x061d  */
    /* JADX WARN: Code duplicated, block: B:288:0x061e A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0631  */
    /* JADX WARN: Code duplicated, block: B:292:0x0632 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0645  */
    /* JADX WARN: Code duplicated, block: B:296:0x0646 A[Catch: all -> 0x0682, TryCatch #2 {all -> 0x0682, blocks: (B:213:0x04d7, B:217:0x04eb, B:221:0x04ff, B:225:0x0513, B:229:0x0527, B:233:0x053b, B:237:0x054f, B:241:0x0563, B:249:0x057d, B:253:0x0591, B:257:0x05a5, B:265:0x05bf, B:269:0x05d3, B:273:0x05e7, B:277:0x05fb, B:285:0x0615, B:289:0x0629, B:293:0x063d, B:301:0x0656, B:296:0x0646, B:300:0x0653, B:292:0x0632, B:288:0x061e, B:280:0x0604, B:284:0x0612, B:276:0x05f0, B:272:0x05dc, B:268:0x05c8, B:260:0x05ae, B:264:0x05bc, B:256:0x059a, B:252:0x0586, B:244:0x056c, B:248:0x057a, B:240:0x0558, B:236:0x0544, B:232:0x0530, B:228:0x051c, B:224:0x0508, B:220:0x04f4, B:216:0x04e0), top: B:313:0x04d7 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0650  */
    /* JADX WARN: Code duplicated, block: B:299:0x0651  */
    /* JADX WARN: Code duplicated, block: B:307:0x068d  */
    /* JADX WARN: Code duplicated, block: B:329:0x0403 A[EDGE_INSN: B:329:0x0403->B:176:0x0403 BREAK  A[LOOP:0: B:174:0x03d0->B:177:0x0404], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x015d A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x017f A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193 A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01da A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ee A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0201  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202 A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0219  */
    /* JADX WARN: Code duplicated, block: B:99:0x021b A[Catch: all -> 0x02b0, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:60:0x0154, B:64:0x0168, B:68:0x0173, B:72:0x018a, B:76:0x019e, B:80:0x01ae, B:84:0x01ce, B:88:0x01e5, B:92:0x01f9, B:96:0x0211, B:109:0x02b2, B:113:0x02cb, B:116:0x02d6, B:120:0x02e4, B:112:0x02bb, B:99:0x021b, B:104:0x029c, B:106:0x02a2, B:103:0x0298, B:95:0x0202, B:91:0x01ee, B:87:0x01da, B:75:0x0193, B:71:0x017f, B:63:0x015d, B:100:0x023e), top: B:309:0x0154, inners: #6 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x021b, please report this as an issue */
    public static final ServiceInfo g(Cursor cursor) {
        long j2;
        long j3;
        String string;
        Object objA;
        Throwable thA;
        ServiceInfo serviceInfo;
        String string2;
        ArrayList arrayList;
        Object objA2;
        boolean z;
        Object objA3;
        Throwable thA2;
        Object objA4;
        Throwable thA3;
        Object objA5;
        Throwable thA4;
        Integer numJ;
        Integer numJ2;
        Integer numJ3;
        Integer numJ4;
        Integer numJ5;
        Integer numJ6;
        Integer numJ7;
        Integer numJ8;
        boolean z2;
        Integer numJ9;
        Integer numJ10;
        Integer numJ11;
        boolean z3;
        Integer numJ12;
        Integer numJ13;
        Integer numJ14;
        Integer numJ15;
        boolean z4;
        Integer numJ16;
        Integer numJ17;
        Integer numJ18;
        Integer numJ19;
        Integer numJ20;
        String string3;
        Integer numJ21;
        String string4;
        Integer numJ22;
        Integer numJ23;
        Integer numJ24;
        Integer numJ25;
        String string5;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Object objA6;
        Throwable thA5;
        JSONArray jSONArray;
        int length;
        int i2;
        int i3;
        Integer numJ26;
        String intentSrc;
        Integer numJ27;
        boolean z5;
        Integer numJ28;
        Integer numJ29;
        boolean z6;
        boolean z7;
        Integer numJ30;
        Integer numJ31;
        Integer numJ32;
        Integer numJ33;
        Object objA7;
        Throwable thA6;
        Integer numJ34;
        Integer numJ35;
        boolean z8;
        String string6;
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        ArrayMap arrayMap = new ArrayMap();
        float f2 = 0.0f;
        try {
            Integer numJ36 = j(cursor, "businessData");
            if (numJ36 != null && (string6 = cursor.getString(numJ36.intValue())) != null) {
                Ze.f("ServiceInfoUtil", "get businessData success!");
                arrayMap.put(CardViewInfoKt.KEY_CARD_UI_DATA, string6);
            }
            Integer numJ37 = j(cursor, "score");
            if (numJ37 != null) {
                f2 = cursor.getFloat(numJ37.intValue());
            }
            Integer numJ38 = j(cursor, "timestamp");
            j2 = numJ38 == null ? 0L : cursor.getLong(numJ38.intValue());
            try {
                Integer numJ39 = j(cursor, "param");
                string = numJ39 == null ? null : cursor.getString(numJ39.intValue());
                try {
                    Integer numJ40 = j(cursor, "versionCode");
                    if (numJ40 == null) {
                        j3 = 0;
                        objA = null;
                    } else {
                        j3 = cursor.getLong(numJ40.intValue());
                        try {
                            objA = Unit.a;
                        } catch (Throwable th) {
                            th = th;
                            objA = kotlin.b.a(th);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j3 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                j3 = 0;
                string = null;
                objA = kotlin.b.a(th);
                long j4 = j3;
                long j5 = j2;
                String str = string;
                float f3 = f2;
                thA = Result.a(objA);
                if (thA != null) {
                    Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("fromCursor businessData error,", thA.getMessage()));
                }
                String string7 = cursor.getString(cursor.getColumnIndexOrThrow(StatisticsTrackUtil.KEY_SERVICE_ID));
                Intrinsics.checkNotNullExpressionValue(string7, "cursor.getString(cursor.…mnInfo.FIELD_SERVICE_ID))");
                int i4 = cursor.getInt(cursor.getColumnIndexOrThrow("cardType"));
                string2 = cursor.getString(cursor.getColumnIndexOrThrow(HLogConst.KEY_SIZE));
                arrayList = new ArrayList();
                if (string2 != null) {
                    for (String str2 : StringsKt.D(string2, new String[]{","}, 0, 6)) {
                        try {
                            objA2 = Boolean.valueOf(arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str2).toString()))));
                        } catch (Throwable th4) {
                            objA2 = kotlin.b.a(th4);
                        }
                        if (Result.a(objA2) != null) {
                            Ze.c("ServiceInfoUtil", "toSupportSizeList error, item: " + str2 + " is not Int");
                        }
                    }
                }
                serviceInfo = new ServiceInfo(string7, i4, arrayList, f3, cursor.getInt(cursor.getColumnIndexOrThrow("support_entry")), str, j5, j4, arrayMap);
                z = true;
                numJ27 = j(cursor, "intentCategory");
                if (numJ27 == null) {
                    serviceInfo.setIntentCategory(cursor.getInt(numJ27.intValue()));
                }
                if (serviceInfo.getIntentCategory() == 3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                serviceInfo.setGuaranteedCard(z5);
                numJ28 = j(cursor, "serviceCategory");
                if (numJ28 == null) {
                    serviceInfo.setServiceCategory(cursor.getInt(numJ28.intValue()));
                }
                numJ29 = j(cursor, "channelType");
                if (numJ29 == null) {
                    serviceInfo.setChannelType(cursor.getInt(numJ29.intValue()));
                }
                if (cursor.getInt(cursor.getColumnIndexOrThrow("forceRebuildSeedling")) == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                serviceInfo.setForceRebuild(z6);
                serviceInfo.setParamsSendToSeedling(cursor.getInt(cursor.getColumnIndexOrThrow("isParamsSendToSeedling")));
                if (cursor.getInt(cursor.getColumnIndexOrThrow("cannotReduceRecommend")) == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                serviceInfo.setCannotReduceRecommend(z7);
                numJ30 = j(cursor, "seedlingCardOptions");
                if (numJ30 == null) {
                    serviceInfo.setSeedlingCardOptions(cursor.getString(numJ30.intValue()));
                }
                numJ31 = j(cursor, "intent_params");
                if (numJ31 == null) {
                    serviceInfo.setIntentParams(cursor.getString(numJ31.intValue()));
                }
                numJ32 = j(cursor, "instanceId");
                if (numJ32 == null) {
                    serviceInfo.setInstanceId(Long.valueOf(cursor.getLong(numJ32.intValue())));
                }
                numJ33 = j(cursor, "sgExtraInfo");
                if (numJ33 == null) {
                    String string8 = cursor.getString(numJ33.intValue());
                    Ze.a("ServiceInfoUtil", "serviceId:" + serviceInfo.getServiceId() + " extraInfo:" + ((Object) string8));
                    try {
                        JSONObject jSONObject = new JSONObject(string8);
                        serviceInfo.setFocusTimestamp(Long.valueOf(jSONObject.optLong("focus_timestamp")));
                        serviceInfo.setCloudRemindSwitch(jSONObject.optInt("remindControl"));
                        serviceInfo.setShouldFocus(jSONObject.optBoolean("should_focus"));
                        String strOptString = jSONObject.optString("group_priority", "4");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\n          …ITY\n                    )");
                        serviceInfo.setGroupPriority(Integer.parseInt(strOptString));
                        serviceInfo.setNeedToWaitCardData(jSONObject.optBoolean("preload"));
                        serviceInfo.setBrandCode(jSONObject.optString("brand_code"));
                        serviceInfo.setSwitchType(jSONObject.optInt("switchType"));
                        z(serviceInfo, jSONObject);
                        objA7 = Unit.a;
                    } catch (Throwable th5) {
                        objA7 = kotlin.b.a(th5);
                    }
                    thA6 = Result.a(objA7);
                    if (thA6 != null) {
                        Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("parse sgExtraInfo error,", thA6.getMessage()));
                    }
                }
                numJ34 = j(cursor, StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID);
                if (numJ34 == null) {
                    String string9 = cursor.getString(numJ34.intValue());
                    Intrinsics.checkNotNullExpressionValue(string9, "cursor.getString(this)");
                    serviceInfo.setServiceInstanceId(string9);
                }
                numJ35 = j(cursor, "isSupportMultiInstance");
                if (numJ35 == null) {
                    objA3 = null;
                } else {
                    if (cursor.getInt(numJ35.intValue()) == 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    serviceInfo.setSupportMultiInstance(z8);
                    objA3 = Unit.a;
                }
                thA2 = Result.a(objA3);
                if (thA2 != null) {
                    Ze.d("ServiceInfoUtil", "fromCursor error", thA2);
                }
                numJ19 = j(cursor, "useTemplate");
                if (numJ19 == null) {
                    serviceInfo.setUseTemplate(cursor.getInt(numJ19.intValue()));
                }
                numJ20 = j(cursor, "policyName");
                if (numJ20 != null) {
                    string3 = cursor.getString(numJ20.intValue());
                    if (string3 != null) {
                        serviceInfo.setPolicy("");
                    } else {
                        serviceInfo.setPolicy("");
                    }
                }
                numJ21 = j(cursor, "utrace_context");
                if (numJ21 != null) {
                    serviceInfo.setUtraceContext(UTraceCompat.INSTANCE.readFromJsonString(string4));
                }
                numJ22 = j(cursor, "subdomain");
                if (numJ22 == null) {
                    serviceInfo.setSubdomain(cursor.getString(numJ22.intValue()));
                }
                numJ23 = j(cursor, "seedlingType");
                if (numJ23 == null) {
                    serviceInfo.setSeedlingType(cursor.getInt(numJ23.intValue()));
                }
                numJ24 = j(cursor, "hostPackage");
                if (numJ24 == null) {
                    serviceInfo.setHostPackage(cursor.getString(numJ24.intValue()));
                }
                numJ25 = j(cursor, "card_configs");
                if (numJ25 != null) {
                    Ze.e("ServiceInfoUtil", Intrinsics.stringPlus("get cardConfig success,", string5));
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap2 = new LinkedHashMap();
                    try {
                        jSONArray = new JSONArray(string5);
                        if (jSONArray.length() > 0) {
                            length = jSONArray.length();
                            if (length > 0) {
                                i2 = 0;
                                while (true) {
                                    i3 = i2 + 1;
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                                    linkedHashMap.put(Integer.valueOf(jSONObject2.optInt(HLogConst.KEY_SIZE)), Integer.valueOf(jSONObject2.optInt(UTraceSQLiteHelperKt.COL_TYPE)));
                                    Integer numValueOf = Integer.valueOf(jSONObject2.optInt(HLogConst.KEY_SIZE));
                                    String strOptString2 = jSONObject2.optString("full_card_info");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonInfo.optString(Decis…nfo.FIELD_FULL_CARD_INFO)");
                                    linkedHashMap2.put(numValueOf, strOptString2);
                                    if (i3 >= length) {
                                        break;
                                    }
                                    i2 = i3;
                                }
                            }
                            serviceInfo.setSizeToCardType(linkedHashMap);
                            serviceInfo.setSizeToCardConfig(linkedHashMap2);
                        }
                        objA6 = Unit.a;
                    } catch (Throwable th6) {
                        objA6 = kotlin.b.a(th6);
                    }
                    thA5 = Result.a(objA6);
                    if (thA5 != null) {
                        Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("parse cardConfig error,", thA5.getMessage()));
                    }
                }
                numJ26 = j(cursor, "intentSrc");
                if (numJ26 != null) {
                    intentSrc = cursor.getString(numJ26.intValue());
                    if (intentSrc != null) {
                        serviceInfo.setIntentId(0L);
                        serviceInfo.setUpdateTime(0L);
                    } else {
                        serviceInfo.setIntentId(0L);
                        serviceInfo.setUpdateTime(0L);
                    }
                }
                Ze.a("ServiceInfoUtil", "setNewFieldValue:policy = " + ((Object) serviceInfo.getPolicy()) + ",intentId = " + serviceInfo.getIntentId() + ", updateTime:" + serviceInfo.getUpdateTime() + ' ');
                objA4 = Unit.a;
                thA3 = Result.a(objA4);
                if (thA3 != null) {
                    Ze.d("ServiceInfoUtil", "fromCursor useTemplate or hostPackage error", thA3);
                }
                numJ = j(cursor, "sceneId");
                if (numJ == null) {
                    serviceInfo.setSceneId(cursor.getLong(numJ.intValue()));
                }
                numJ2 = j(cursor, "sceneCardSleeveType");
                if (numJ2 == null) {
                    serviceInfo.setCardSleeveType(cursor.getInt(numJ2.intValue()));
                }
                numJ3 = j(cursor, "sceneCreateTime");
                if (numJ3 == null) {
                    serviceInfo.setSceneCreateTime(cursor.getLong(numJ3.intValue()));
                }
                numJ4 = j(cursor, "sceneUpdateTime");
                if (numJ4 == null) {
                    serviceInfo.setSceneUpdateTime(cursor.getLong(numJ4.intValue()));
                }
                numJ5 = j(cursor, "sceneWeight");
                if (numJ5 == null) {
                    serviceInfo.setSceneWeight(cursor.getInt(numJ5.intValue()));
                }
                numJ6 = j(cursor, "sceneStatus");
                if (numJ6 == null) {
                    serviceInfo.setSceneStatus(cursor.getInt(numJ6.intValue()));
                }
                numJ7 = j(cursor, "sceneScore");
                if (numJ7 == null) {
                    serviceInfo.setSceneScore(cursor.getFloat(numJ7.intValue()));
                }
                numJ8 = j(cursor, "sceneShouldFocus");
                if (numJ8 != null) {
                    if (cursor.getInt(numJ8.intValue()) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    serviceInfo.setSceneShouldFocus(z2);
                }
                numJ9 = j(cursor, "serviceLevel");
                if (numJ9 == null) {
                    serviceInfo.setServiceLevel(cursor.getString(numJ9.intValue()));
                }
                numJ10 = j(cursor, "serviceStatus");
                if (numJ10 == null) {
                    serviceInfo.setServiceStatus(cursor.getInt(numJ10.intValue()));
                }
                numJ11 = j(cursor, "isSceneFocus");
                if (numJ11 != null) {
                    if (cursor.getInt(numJ11.intValue()) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    serviceInfo.setSceneFocus(z3);
                }
                numJ12 = j(cursor, "focusTime");
                if (numJ12 == null) {
                    serviceInfo.setFocusTime(cursor.getLong(numJ12.intValue()));
                }
                numJ13 = j(cursor, "expectSceneCnt");
                if (numJ13 == null) {
                    serviceInfo.setExpectSceneCnt(cursor.getInt(numJ13.intValue()));
                }
                numJ14 = j(cursor, "combinationStrategy");
                if (numJ14 == null) {
                    serviceInfo.setCombinationStrategy(cursor.getInt(numJ14.intValue()));
                }
                numJ15 = j(cursor, "homeFlag");
                if (numJ15 != null) {
                    if (cursor.getInt(numJ15.intValue()) == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    serviceInfo.setHomeFlag(z4);
                }
                numJ16 = j(cursor, "sceneLevel");
                if (numJ16 == null) {
                    serviceInfo.setSceneLevel(cursor.getInt(numJ16.intValue()));
                }
                numJ17 = j(cursor, "intentPosition");
                if (numJ17 == null) {
                    serviceInfo.setIntentPosition(cursor.getInt(numJ17.intValue()));
                }
                numJ18 = j(cursor, "forceGuaranteed");
                if (numJ18 != null) {
                    if (cursor.getInt(numJ18.intValue()) == 1) {
                        z = false;
                    }
                    serviceInfo.setForceGuaranteed(z);
                }
                Ze.a("ServiceInfoUtil", "setSceneFieldValue cursor info:" + serviceInfo.getSceneId() + '|' + serviceInfo.getServiceId() + '|' + serviceInfo.getSupportEntrance());
                objA5 = Unit.a;
                thA4 = Result.a(objA5);
                if (thA4 != null) {
                    Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("setSceneFieldValue from cursor error:", thA4.getMessage()));
                }
                return serviceInfo;
            }
        } catch (Throwable th7) {
            th = th7;
            j2 = 0;
            j3 = 0;
        }
        long j6 = j3;
        long j7 = j2;
        String str3 = string;
        float f4 = f2;
        thA = Result.a(objA);
        if (thA != null) {
            Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("fromCursor businessData error,", thA.getMessage()));
        }
        String string10 = cursor.getString(cursor.getColumnIndexOrThrow(StatisticsTrackUtil.KEY_SERVICE_ID));
        Intrinsics.checkNotNullExpressionValue(string10, "cursor.getString(cursor.…mnInfo.FIELD_SERVICE_ID))");
        int i5 = cursor.getInt(cursor.getColumnIndexOrThrow("cardType"));
        string2 = cursor.getString(cursor.getColumnIndexOrThrow(HLogConst.KEY_SIZE));
        arrayList = new ArrayList();
        if (string2 != null && string2.length() != 0) {
            while (r3.hasNext()) {
                objA2 = Boolean.valueOf(arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str2).toString()))));
                if (Result.a(objA2) != null) {
                    Ze.c("ServiceInfoUtil", "toSupportSizeList error, item: " + str2 + " is not Int");
                }
            }
        }
        serviceInfo = new ServiceInfo(string10, i5, arrayList, f4, cursor.getInt(cursor.getColumnIndexOrThrow("support_entry")), str3, j7, j6, arrayMap);
        z = true;
        try {
            numJ27 = j(cursor, "intentCategory");
            if (numJ27 == null) {
                serviceInfo.setIntentCategory(cursor.getInt(numJ27.intValue()));
            }
            if (serviceInfo.getIntentCategory() == 3) {
                z5 = true;
            } else {
                z5 = false;
            }
            serviceInfo.setGuaranteedCard(z5);
            numJ28 = j(cursor, "serviceCategory");
            if (numJ28 == null) {
                serviceInfo.setServiceCategory(cursor.getInt(numJ28.intValue()));
            }
            numJ29 = j(cursor, "channelType");
            if (numJ29 == null) {
                serviceInfo.setChannelType(cursor.getInt(numJ29.intValue()));
            }
            if (cursor.getInt(cursor.getColumnIndexOrThrow("forceRebuildSeedling")) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            serviceInfo.setForceRebuild(z6);
            serviceInfo.setParamsSendToSeedling(cursor.getInt(cursor.getColumnIndexOrThrow("isParamsSendToSeedling")));
            if (cursor.getInt(cursor.getColumnIndexOrThrow("cannotReduceRecommend")) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            serviceInfo.setCannotReduceRecommend(z7);
            numJ30 = j(cursor, "seedlingCardOptions");
            if (numJ30 == null) {
                serviceInfo.setSeedlingCardOptions(cursor.getString(numJ30.intValue()));
            }
            numJ31 = j(cursor, "intent_params");
            if (numJ31 == null) {
                serviceInfo.setIntentParams(cursor.getString(numJ31.intValue()));
            }
            numJ32 = j(cursor, "instanceId");
            if (numJ32 == null) {
                serviceInfo.setInstanceId(Long.valueOf(cursor.getLong(numJ32.intValue())));
            }
            numJ33 = j(cursor, "sgExtraInfo");
            if (numJ33 == null) {
                String string11 = cursor.getString(numJ33.intValue());
                Ze.a("ServiceInfoUtil", "serviceId:" + serviceInfo.getServiceId() + " extraInfo:" + ((Object) string11));
                JSONObject jSONObject3 = new JSONObject(string11);
                serviceInfo.setFocusTimestamp(Long.valueOf(jSONObject3.optLong("focus_timestamp")));
                serviceInfo.setCloudRemindSwitch(jSONObject3.optInt("remindControl"));
                serviceInfo.setShouldFocus(jSONObject3.optBoolean("should_focus"));
                String strOptString3 = jSONObject3.optString("group_priority", "4");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(\n          …ITY\n                    )");
                serviceInfo.setGroupPriority(Integer.parseInt(strOptString3));
                serviceInfo.setNeedToWaitCardData(jSONObject3.optBoolean("preload"));
                serviceInfo.setBrandCode(jSONObject3.optString("brand_code"));
                serviceInfo.setSwitchType(jSONObject3.optInt("switchType"));
                z(serviceInfo, jSONObject3);
                objA7 = Unit.a;
                thA6 = Result.a(objA7);
                if (thA6 != null) {
                    Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("parse sgExtraInfo error,", thA6.getMessage()));
                }
            }
            numJ34 = j(cursor, StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID);
            if (numJ34 == null) {
                String string12 = cursor.getString(numJ34.intValue());
                Intrinsics.checkNotNullExpressionValue(string12, "cursor.getString(this)");
                serviceInfo.setServiceInstanceId(string12);
            }
            numJ35 = j(cursor, "isSupportMultiInstance");
            if (numJ35 == null) {
                objA3 = null;
            } else {
                if (cursor.getInt(numJ35.intValue()) == 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                serviceInfo.setSupportMultiInstance(z8);
                objA3 = Unit.a;
            }
        } catch (Throwable th8) {
            objA3 = kotlin.b.a(th8);
        }
        thA2 = Result.a(objA3);
        if (thA2 != null) {
            Ze.d("ServiceInfoUtil", "fromCursor error", thA2);
        }
        try {
            numJ19 = j(cursor, "useTemplate");
            if (numJ19 == null) {
                serviceInfo.setUseTemplate(cursor.getInt(numJ19.intValue()));
            }
            numJ20 = j(cursor, "policyName");
            if (numJ20 != null) {
                string3 = cursor.getString(numJ20.intValue());
                if (string3 != null || string3.length() == 0) {
                    serviceInfo.setPolicy("");
                } else {
                    serviceInfo.setPolicy(string3);
                }
            }
            numJ21 = j(cursor, "utrace_context");
            if (numJ21 != null && (string4 = cursor.getString(numJ21.intValue())) != null) {
                serviceInfo.setUtraceContext(UTraceCompat.INSTANCE.readFromJsonString(string4));
            }
            numJ22 = j(cursor, "subdomain");
            if (numJ22 == null) {
                serviceInfo.setSubdomain(cursor.getString(numJ22.intValue()));
            }
            numJ23 = j(cursor, "seedlingType");
            if (numJ23 == null) {
                serviceInfo.setSeedlingType(cursor.getInt(numJ23.intValue()));
            }
            numJ24 = j(cursor, "hostPackage");
            if (numJ24 == null) {
                serviceInfo.setHostPackage(cursor.getString(numJ24.intValue()));
            }
            numJ25 = j(cursor, "card_configs");
            if (numJ25 != null && (string5 = cursor.getString(numJ25.intValue())) != null) {
                Ze.e("ServiceInfoUtil", Intrinsics.stringPlus("get cardConfig success,", string5));
                linkedHashMap = new LinkedHashMap();
                linkedHashMap2 = new LinkedHashMap();
                jSONArray = new JSONArray(string5);
                if (jSONArray.length() > 0) {
                    length = jSONArray.length();
                    if (length > 0) {
                        i2 = 0;
                        while (true) {
                            i3 = i2 + 1;
                            JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
                            linkedHashMap.put(Integer.valueOf(jSONObject4.optInt(HLogConst.KEY_SIZE)), Integer.valueOf(jSONObject4.optInt(UTraceSQLiteHelperKt.COL_TYPE)));
                            Integer numValueOf2 = Integer.valueOf(jSONObject4.optInt(HLogConst.KEY_SIZE));
                            String strOptString4 = jSONObject4.optString("full_card_info");
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonInfo.optString(Decis…nfo.FIELD_FULL_CARD_INFO)");
                            linkedHashMap2.put(numValueOf2, strOptString4);
                            if (i3 >= length) {
                                break;
                                break;
                            }
                            i2 = i3;
                        }
                    }
                    serviceInfo.setSizeToCardType(linkedHashMap);
                    serviceInfo.setSizeToCardConfig(linkedHashMap2);
                }
                objA6 = Unit.a;
                thA5 = Result.a(objA6);
                if (thA5 != null) {
                    Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("parse cardConfig error,", thA5.getMessage()));
                }
            }
            numJ26 = j(cursor, "intentSrc");
            if (numJ26 != null) {
                intentSrc = cursor.getString(numJ26.intValue());
                if (intentSrc != null || intentSrc.length() == 0) {
                    serviceInfo.setIntentId(0L);
                    serviceInfo.setUpdateTime(0L);
                } else {
                    Intrinsics.checkNotNullExpressionValue(intentSrc, "intentSrc");
                    if (StringsKt__StringsJVMKt.startsWith$default(intentSrc, "{", false, 2, null)) {
                        JSONObject jSONObject5 = new JSONObject(intentSrc);
                        if (jSONObject5.has("intent_id")) {
                            serviceInfo.setIntentId(Long.valueOf(jSONObject5.getLong("intent_id")));
                        } else {
                            serviceInfo.setIntentId(0L);
                        }
                        if (jSONObject5.has("last_update_time")) {
                            Ze.e("ServiceInfoUtil", "setNewFieldValue: IntentSrc contains the UpdateTime field ");
                            serviceInfo.setUpdateTime(jSONObject5.getLong("last_update_time"));
                        } else {
                            serviceInfo.setUpdateTime(0L);
                        }
                    } else {
                        serviceInfo.setIntentId(0L);
                        serviceInfo.setUpdateTime(0L);
                    }
                }
            }
            Ze.a("ServiceInfoUtil", "setNewFieldValue:policy = " + ((Object) serviceInfo.getPolicy()) + ",intentId = " + serviceInfo.getIntentId() + ", updateTime:" + serviceInfo.getUpdateTime() + ' ');
            objA4 = Unit.a;
        } catch (Throwable th9) {
            objA4 = kotlin.b.a(th9);
        }
        thA3 = Result.a(objA4);
        if (thA3 != null) {
            Ze.d("ServiceInfoUtil", "fromCursor useTemplate or hostPackage error", thA3);
        }
        try {
            numJ = j(cursor, "sceneId");
            if (numJ == null) {
                serviceInfo.setSceneId(cursor.getLong(numJ.intValue()));
            }
            numJ2 = j(cursor, "sceneCardSleeveType");
            if (numJ2 == null) {
                serviceInfo.setCardSleeveType(cursor.getInt(numJ2.intValue()));
            }
            numJ3 = j(cursor, "sceneCreateTime");
            if (numJ3 == null) {
                serviceInfo.setSceneCreateTime(cursor.getLong(numJ3.intValue()));
            }
            numJ4 = j(cursor, "sceneUpdateTime");
            if (numJ4 == null) {
                serviceInfo.setSceneUpdateTime(cursor.getLong(numJ4.intValue()));
            }
            numJ5 = j(cursor, "sceneWeight");
            if (numJ5 == null) {
                serviceInfo.setSceneWeight(cursor.getInt(numJ5.intValue()));
            }
            numJ6 = j(cursor, "sceneStatus");
            if (numJ6 == null) {
                serviceInfo.setSceneStatus(cursor.getInt(numJ6.intValue()));
            }
            numJ7 = j(cursor, "sceneScore");
            if (numJ7 == null) {
                serviceInfo.setSceneScore(cursor.getFloat(numJ7.intValue()));
            }
            numJ8 = j(cursor, "sceneShouldFocus");
            if (numJ8 != null) {
                if (cursor.getInt(numJ8.intValue()) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                serviceInfo.setSceneShouldFocus(z2);
            }
            numJ9 = j(cursor, "serviceLevel");
            if (numJ9 == null) {
                serviceInfo.setServiceLevel(cursor.getString(numJ9.intValue()));
            }
            numJ10 = j(cursor, "serviceStatus");
            if (numJ10 == null) {
                serviceInfo.setServiceStatus(cursor.getInt(numJ10.intValue()));
            }
            numJ11 = j(cursor, "isSceneFocus");
            if (numJ11 != null) {
                if (cursor.getInt(numJ11.intValue()) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                serviceInfo.setSceneFocus(z3);
            }
            numJ12 = j(cursor, "focusTime");
            if (numJ12 == null) {
                serviceInfo.setFocusTime(cursor.getLong(numJ12.intValue()));
            }
            numJ13 = j(cursor, "expectSceneCnt");
            if (numJ13 == null) {
                serviceInfo.setExpectSceneCnt(cursor.getInt(numJ13.intValue()));
            }
            numJ14 = j(cursor, "combinationStrategy");
            if (numJ14 == null) {
                serviceInfo.setCombinationStrategy(cursor.getInt(numJ14.intValue()));
            }
            numJ15 = j(cursor, "homeFlag");
            if (numJ15 != null) {
                if (cursor.getInt(numJ15.intValue()) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                serviceInfo.setHomeFlag(z4);
            }
            numJ16 = j(cursor, "sceneLevel");
            if (numJ16 == null) {
                serviceInfo.setSceneLevel(cursor.getInt(numJ16.intValue()));
            }
            numJ17 = j(cursor, "intentPosition");
            if (numJ17 == null) {
                serviceInfo.setIntentPosition(cursor.getInt(numJ17.intValue()));
            }
            numJ18 = j(cursor, "forceGuaranteed");
            if (numJ18 != null) {
                if (cursor.getInt(numJ18.intValue()) == 1) {
                    z = false;
                }
                serviceInfo.setForceGuaranteed(z);
            }
            Ze.a("ServiceInfoUtil", "setSceneFieldValue cursor info:" + serviceInfo.getSceneId() + '|' + serviceInfo.getServiceId() + '|' + serviceInfo.getSupportEntrance());
            objA5 = Unit.a;
        } catch (Throwable th10) {
            objA5 = kotlin.b.a(th10);
        }
        thA4 = Result.a(objA5);
        if (thA4 != null) {
            Ze.c("ServiceInfoUtil", Intrinsics.stringPlus("setSceneFieldValue from cursor error:", thA4.getMessage()));
        }
        return serviceInfo;
    }

    public static final String h(String widgetCode, String str, String randomKey) {
        Intrinsics.checkNotNullParameter(widgetCode, "widgetCode");
        Intrinsics.checkNotNullParameter(randomKey, "randomKey");
        return widgetCode + "_sid=" + str + "_rk=" + randomKey;
    }

    public static final String i() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        String strB = StringsKt.B(string, "-", "");
        if (6 > strB.length()) {
            return strB;
        }
        String strSubstring = strB.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final Integer j(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return Integer.valueOf(columnIndex);
    }

    public static final C0574tk k(boolean z, Context context, Vg dynamicColorsOptions) {
        C0093cc c0093cc;
        int i2;
        MaterialStyle style = MaterialStyle.b;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(context, "originalContext");
        Intrinsics.checkNotNullParameter(dynamicColorsOptions, "dynamicColorsOptions");
        Integer it = (Integer) dynamicColorsOptions.c;
        if (it != null) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            c0093cc = new C0093cc(it.intValue());
        } else {
            c0093cc = null;
        }
        C0093cc c0093cc2 = c0093cc;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("uimode");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.UiModeManager");
        }
        double contrast = Build.VERSION.SDK_INT < 34 ? 0.0f : ((UiModeManager) systemService).getContrast();
        Kn knA = Kn.a(c0093cc2.a, c0093cc2.b);
        double d2 = c0093cc2.a;
        double d3 = c0093cc2.b;
        Kn knA2 = Kn.a(d2, Math.max(d3 - 32.0d, d3 * 0.5d));
        R7 r7 = new R7();
        r7.a = c0093cc2;
        int iRound = (int) Math.round(c0093cc2.a);
        C0093cc c0093cc3 = (C0093cc) r7.f().get(iRound);
        double dI = r7.i(c0093cc3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0093cc3);
        int i3 = 0;
        double dAbs = 0.0d;
        while (true) {
            i2 = 360;
            if (i3 >= 360) {
                break;
            }
            int i4 = (iRound + i3) % 360;
            if (i4 < 0) {
                i4 += 360;
            }
            double dI2 = r7.i((C0093cc) r7.f().get(i4));
            dAbs = Math.abs(dI2 - dI) + dAbs;
            i3++;
            dI = dI2;
        }
        double d4 = dAbs / ((double) 6);
        double dI3 = r7.i(c0093cc3);
        int i5 = 1;
        double d5 = 0.0d;
        while (arrayList.size() < 6) {
            int i6 = (iRound + i5) % i2;
            if (i6 < 0) {
                i6 += 360;
            }
            C0093cc c0093cc4 = (C0093cc) r7.f().get(i6);
            double dI4 = r7.i(c0093cc4);
            double dAbs2 = Math.abs(dI4 - dI3) + d5;
            boolean z2 = dAbs2 >= ((double) arrayList.size()) * d4;
            int i7 = 1;
            while (z2 && arrayList.size() < 6) {
                arrayList.add(c0093cc4);
                z2 = dAbs2 >= ((double) (arrayList.size() + i7)) * d4;
                i7++;
            }
            i5++;
            if (i5 > 360) {
                while (arrayList.size() < 6) {
                    arrayList.add(c0093cc4);
                }
                break;
            }
            i2 = 360;
            dI3 = dI4;
            d5 = dAbs2;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(c0093cc2);
        int iFloor = (int) Math.floor((((double) 3) - 1.0d) / 2.0d);
        for (int i8 = 1; i8 < iFloor + 1; i8++) {
            int size = 0 - i8;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (C0093cc) arrayList.get(size));
        }
        int i9 = 3 - iFloor;
        for (int i10 = 1; i10 < i9; i10++) {
            int size2 = i10;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((C0093cc) arrayList.get(size2));
        }
        C0093cc c0093ccQ = AbstractC0423o8.q((C0093cc) arrayList2.get(2));
        Kn kn = new Kn(c0093ccQ.a, c0093ccQ.b);
        Kn.a(c0093cc2.a, c0093cc2.b / 8.0d);
        Kn.a(c0093cc2.a, (c0093cc2.b / 8.0d) + 4.0d);
        return new C0574tk(c0093cc2, z, contrast, knA, knA2, kn);
    }

    public static void l(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public static String m(Activity activity) {
        String string;
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 269222528);
            String str = activityInfo.parentActivityName;
            if (str != null) {
                return str;
            }
            Bundle bundle = activityInfo.metaData;
            if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
                return null;
            }
            if (string.charAt(0) != '.') {
                return string;
            }
            return activity.getPackageName() + string;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static final AbstractC0296jl n(Object obj) {
        if (obj == AbstractC0171f7.a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (AbstractC0296jl) obj;
    }

    public static int o() {
        if (e == null) {
            e = Integer.valueOf(AbstractC0423o8.v());
        }
        if (AbstractC0423o8.f(37, 1) && s()) {
            return 1;
        }
        return (AbstractC0423o8.f(33, 34) && s()) ? 0 : -1;
    }

    public static int p(int i2, String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (str2 != null) {
                String strTrim = str2.trim();
                if (!strTrim.isEmpty()) {
                    return Integer.parseInt(strTrim);
                }
            }
        } catch (ClassNotFoundException e2) {
            AbstractC0586u4.c("RoundCornerUtil", "Class not found:" + e2);
        } catch (IllegalAccessException e3) {
            AbstractC0586u4.c("RoundCornerUtil", "Illegal access:" + e3);
        } catch (NoSuchMethodException e4) {
            AbstractC0586u4.c("RoundCornerUtil", "Method not found:" + e4);
        } catch (NumberFormatException e5) {
            AbstractC0586u4.c("RoundCornerUtil", "Illegal access:" + e5);
        } catch (InvocationTargetException e6) {
            AbstractC0586u4.c("RoundCornerUtil", "Invocation target exception:" + e6);
        }
        return i2;
    }

    public static final Uri q(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IUserContext iUserContext = com.pantanal.server.content.sdk.a.c.j().b;
        if (iUserContext == null) {
            return uri;
        }
        int userId = iUserContext.getUserId();
        Integer numValueOf = Integer.valueOf(userId);
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (userId == -2 || !Intrinsics.areEqual("content", uri.getScheme())) {
            return uri;
        }
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!TextUtils.isEmpty(uri.getUserInfo())) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.encodedAuthority("" + numValueOf + '@' + ((Object) uri.getEncodedAuthority()));
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }

    public static final boolean r(Object obj) {
        return obj == AbstractC0171f7.a;
    }

    public static boolean s() {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (e == null) {
            e = Integer.valueOf(AbstractC0423o8.v());
        }
        if (e.intValue() >= 34) {
            if (a == null) {
                a = Integer.valueOf(p(3, "persist.sys.oplus.anim_level"));
            }
            if (b == null) {
                b = Integer.valueOf(p(3, "persist.sys.oplus.upgrade_anim_level"));
            }
            if (c == null) {
                c = Float.valueOf(p(170, "persist.sys.oplus.default_smooth_weight") / 100.0f);
            }
            d = Boolean.valueOf((a.intValue() < 3 || b.intValue() < 3) && c.floatValue() != 2.0f);
        } else {
            d = Boolean.FALSE;
        }
        return d.booleanValue();
    }

    public static double[] t(double[] dArr, double[][] dArr2) {
        double d2 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d3 = dArr3[0] * d2;
        double d4 = dArr[1];
        double d5 = (dArr3[1] * d4) + d3;
        double d6 = dArr[2];
        double d7 = (dArr3[2] * d6) + d5;
        double[] dArr4 = dArr2[1];
        double d8 = (dArr4[2] * d6) + (dArr4[1] * d4) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        return new double[]{d7, d8, (d6 * dArr5[2]) + (d4 * dArr5[1]) + (d2 * dArr5[0])};
    }

    public static final Object u(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void v(String tag, List list, String methodName, String collectionName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(collectionName, "collectionName");
        StringBuilder sb = new StringBuilder();
        sb.append(methodName);
        sb.append(": ");
        sb.append(collectionName);
        sb.append(" size: ");
        sb.append(list == null ? null : Integer.valueOf(list.size()));
        sb.append(' ');
        Ze.e("ServiceInfoUtil", sb.toString());
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                H6.V();
                throw null;
            }
            Ze.a(tag, methodName + ": " + collectionName + "-[" + i2 + "]-" + obj);
            i2 = i3;
        }
    }

    public static float w(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0.0f / context.getResources().getDisplayMetrics().density;
    }

    public static final String x(BufferedReader bufferedReader) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedReader, "<this>");
        StringWriter out = new StringWriter();
        Intrinsics.checkNotNullParameter(bufferedReader, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        char[] cArr = new char[8192];
        int i2 = bufferedReader.read(cArr);
        while (i2 >= 0) {
            out.write(cArr, 0, i2);
            i2 = bufferedReader.read(cArr);
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static double y(double d2) {
        double d3 = d2 % 360.0d;
        return d3 < 0.0d ? d3 + 360.0d : d3;
    }

    public static final void z(ServiceInfo serviceInfo, JSONObject jsonObject) {
        Object extras;
        Object objA;
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (serviceInfo.getExtras() == null) {
            serviceInfo.setExtras(new ArrayMap<>());
        }
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jsonObject.get(next);
                ArrayMap<String, Object> extras2 = serviceInfo.getExtras();
                objA = extras2 == null ? null : extras2.put(next, obj);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Ze.c("ServiceInfoUtil", "Error adding key '" + ((Object) next) + "' to extras: " + ((Object) thA.getMessage()));
            }
        }
        ArrayMap<String, Object> extras3 = serviceInfo.getExtras();
        if (extras3 == null || extras3.isEmpty()) {
            extras = serviceInfo.getExtras();
        } else {
            String msg = new Tb().j(serviceInfo.getExtras());
            Intrinsics.checkNotNullExpressionValue(msg, "Gson().toJson(serviceInfo.extras)");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Base64.Encoder encoder = Base64.getEncoder();
            byte[] bytes = msg.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            extras = encoder.encodeToString(bytes);
            Intrinsics.checkNotNullExpressionValue(extras, "getEncoder().encodeToString(msg.toByteArray())");
        }
        Ze.b("ServiceInfoUtil", "setServiceInfoExtras:serviceId:" + serviceInfo.getServiceId() + " extras: " + extras);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void b() {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void c() {
    }
}
