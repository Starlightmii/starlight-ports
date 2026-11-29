package s7;

import android.graphics.Path;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9062a = x1.i.h("ty", "d");

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[PHI: r17
      0x0047: PHI (r17v18 java.lang.Object) = 
      (r17v20 java.lang.Object)
      (r17v21 java.lang.Object)
      (r17v22 java.lang.Object)
      (r17v23 java.lang.Object)
      (r17v24 java.lang.Object)
      (r17v25 java.lang.Object)
      (r17v26 java.lang.Object)
      (r17v27 java.lang.Object)
      (r17v28 java.lang.Object)
      (r17v29 java.lang.Object)
      (r17v30 java.lang.Object)
      (r17v31 java.lang.Object)
      (r17v32 java.lang.Object)
      (r17v33 java.lang.Object)
      (r17v19 java.lang.Object)
     binds: [B:71:0x010f, B:67:0x0102, B:63:0x00f5, B:59:0x00e8, B:55:0x00db, B:51:0x00ce, B:47:0x00c1, B:43:0x00b2, B:39:0x00a2, B:35:0x0092, B:31:0x0082, B:27:0x0072, B:23:0x0062, B:19:0x0052, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:429:0x0762 A[LOOP:1: B:427:0x075c->B:429:0x0762, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v21, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r17v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v16, types: [p7.l] */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v34 */
    /* JADX WARN: Type inference failed for: r17v35 */
    /* JADX WARN: Type inference failed for: r17v36 */
    /* JADX WARN: Type inference failed for: r17v37 */
    /* JADX WARN: Type inference failed for: r17v38 */
    /* JADX WARN: Type inference failed for: r17v39 */
    /* JADX WARN: Type inference failed for: r17v40 */
    /* JADX WARN: Type inference failed for: r17v41 */
    /* JADX WARN: Type inference failed for: r17v42 */
    /* JADX WARN: Type inference failed for: r17v43 */
    /* JADX WARN: Type inference failed for: r17v44 */
    /* JADX WARN: Type inference failed for: r17v45 */
    /* JADX WARN: Type inference failed for: r17v46 */
    /* JADX WARN: Type inference failed for: r17v47 */
    /* JADX WARN: Type inference failed for: r17v48 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v24 */
    /* JADX WARN: Type inference failed for: r19v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v27 */
    /* JADX WARN: Type inference failed for: r19v28 */
    /* JADX WARN: Type inference failed for: r19v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v31 */
    /* JADX WARN: Type inference failed for: r19v32 */
    /* JADX WARN: Type inference failed for: r19v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v35 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [o7.e] */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16, types: [o7.e] */
    /* JADX WARN: Type inference failed for: r20v17, types: [o7.e] */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v2, types: [o7.e] */
    /* JADX WARN: Type inference failed for: r20v20, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r20v21, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r20v22 */
    /* JADX WARN: Type inference failed for: r20v28 */
    /* JADX WARN: Type inference failed for: r20v29, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v30 */
    /* JADX WARN: Type inference failed for: r20v31 */
    /* JADX WARN: Type inference failed for: r20v32 */
    /* JADX WARN: Type inference failed for: r20v33 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v2, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v20, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v21 */
    /* JADX WARN: Type inference failed for: r21v22 */
    /* JADX WARN: Type inference failed for: r21v23, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r21v24, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r21v25 */
    /* JADX WARN: Type inference failed for: r21v26 */
    /* JADX WARN: Type inference failed for: r21v27, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r21v28, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r21v29 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v32, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v34, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v6, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r22v15, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18, types: [o7.d] */
    /* JADX WARN: Type inference failed for: r22v19, types: [o7.d] */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22, types: [o7.e] */
    /* JADX WARN: Type inference failed for: r22v23, types: [o7.e] */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v25 */
    /* JADX WARN: Type inference failed for: r22v26, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r22v27, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v30, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r22v31, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v5, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r23v10, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r23v11, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v22, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r23v23, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r23v24 */
    /* JADX WARN: Type inference failed for: r23v25, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r23v26 */
    /* JADX WARN: Type inference failed for: r23v27, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r23v28, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r23v29 */
    /* JADX WARN: Type inference failed for: r23v8, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r24v10, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r24v11 */
    /* JADX WARN: Type inference failed for: r24v12 */
    /* JADX WARN: Type inference failed for: r24v13, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r24v14, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r24v15 */
    /* JADX WARN: Type inference failed for: r24v2, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r24v6, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r25v10, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v2, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r25v6, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r26v10, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r27v6, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r2v54, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r3v20, types: [o7.b] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v48, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v54, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v64, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v82, types: [o7.a] */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v86, types: [p7.b] */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v90 */
    public static p7.b a(t7.b bVar, com.oplus.anim.a aVar) throws p1.a, EOFException {
        String strI;
        byte b10;
        ?? lVar;
        ?? jVar;
        Object mVar;
        int i7;
        Object aVar2;
        Object obj;
        boolean zF = false;
        boolean zF2 = false;
        int i10 = 0;
        bVar.j();
        int iH = 2;
        while (true) {
            if (!bVar.E()) {
                strI = null;
                break;
            }
            int iL = bVar.L(f9062a);
            if (iL == 0) {
                strI = bVar.I();
                break;
            }
            if (iL != 1) {
                bVar.M();
                bVar.N();
            } else {
                iH = bVar.H();
            }
        }
        if (strI == null) {
            return null;
        }
        switch (strI.hashCode()) {
            case 3239:
                obj = null;
                if (!strI.equals("el")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 0;
                    lVar = null;
                }
                break;
            case 3270:
                obj = null;
                if (!strI.equals("fl")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 1;
                    lVar = null;
                }
                break;
            case 3295:
                obj = null;
                if (!strI.equals("gf")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 2;
                    lVar = null;
                }
                break;
            case 3307:
                obj = null;
                if (!strI.equals("gr")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 3;
                    lVar = null;
                }
                break;
            case 3308:
                obj = null;
                if (!strI.equals("gs")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 4;
                    lVar = null;
                }
                break;
            case 3488:
                obj = null;
                if (!strI.equals("mm")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 5;
                    lVar = null;
                }
                break;
            case 3633:
                obj = null;
                if (!strI.equals("rc")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 6;
                    lVar = null;
                }
                break;
            case 3634:
                obj = null;
                if (!strI.equals("rd")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 7;
                    lVar = null;
                }
                break;
            case 3646:
                obj = null;
                if (!strI.equals("rp")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 8;
                    lVar = null;
                }
                break;
            case 3669:
                obj = null;
                if (!strI.equals("sh")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 9;
                    lVar = null;
                }
                break;
            case 3679:
                obj = null;
                if (!strI.equals("sr")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 10;
                    lVar = null;
                }
                break;
            case 3681:
                obj = null;
                if (!strI.equals("st")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = ConstantPoolEntry.CP_InterfaceMethodref;
                    lVar = null;
                }
                break;
            case 3705:
                obj = null;
                if (!strI.equals("tm")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = ConstantPoolEntry.CP_NameAndType;
                    lVar = null;
                }
                break;
            case 3710:
                obj = null;
                if (!strI.equals("tr")) {
                    b10 = -1;
                    lVar = obj;
                } else {
                    b10 = 13;
                    lVar = null;
                }
                break;
            default:
                obj = null;
                b10 = -1;
                lVar = obj;
                break;
        }
        switch (b10) {
            case 0:
                x1.i iVar = e.f9055a;
                boolean z10 = iH == 3;
                boolean zF3 = false;
                ?? I = lVar;
                ?? B = I;
                ?? K = B;
                while (bVar.E()) {
                    int iL2 = bVar.L(e.f9055a);
                    if (iL2 == 0) {
                        I = bVar.I();
                    } else if (iL2 == 1) {
                        B = a.b(bVar, aVar);
                    } else if (iL2 == 2) {
                        K = androidx.appcompat.app.b.k(bVar, aVar);
                    } else if (iL2 == 3) {
                        zF3 = bVar.F();
                    } else if (iL2 != 4) {
                        bVar.M();
                        bVar.N();
                    } else {
                        z10 = bVar.H() == 3;
                    }
                }
                aVar2 = new p7.a(I, B, K, z10, zF3);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 1:
                x1.i iVar2 = y.f9097a;
                boolean zF4 = false;
                boolean zF5 = false;
                int iH2 = 1;
                ?? aVar3 = lVar;
                ?? I2 = aVar3;
                ?? F = I2;
                while (bVar.E()) {
                    int iL3 = bVar.L(y.f9097a);
                    if (iL3 == 0) {
                        I2 = bVar.I();
                    } else if (iL3 == 1) {
                        F = androidx.appcompat.app.b.f(bVar, aVar);
                    } else if (iL3 == 2) {
                        aVar3 = androidx.appcompat.app.b.i(bVar, aVar);
                    } else if (iL3 == 3) {
                        zF4 = bVar.F();
                    } else if (iL3 == 4) {
                        iH2 = bVar.H();
                    } else if (iL3 != 5) {
                        bVar.M();
                        bVar.N();
                    } else {
                        zF5 = bVar.F();
                    }
                }
                if (aVar3 == 0) {
                    aVar3 = new o7.a(Collections.singletonList(new v7.a(100)), 2);
                }
                lVar = new p7.l(I2, zF4, iH2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, F, aVar3, zF5);
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 2:
                x1.i iVar3 = m.f9077a;
                Path.FillType fillType = Path.FillType.WINDING;
                int i11 = 0;
                boolean zF6 = false;
                ?? aVar4 = lVar;
                ?? I3 = aVar4;
                ?? H = I3;
                ?? K2 = H;
                ?? K3 = K2;
                while (bVar.E()) {
                    switch (bVar.L(m.f9077a)) {
                        case 0:
                            I3 = bVar.I();
                            break;
                        case 1:
                            bVar.j();
                            int iH3 = -1;
                            while (bVar.E()) {
                                int iL4 = bVar.L(m.f9078b);
                                if (iL4 == 0) {
                                    iH3 = bVar.H();
                                } else if (iL4 != 1) {
                                    bVar.M();
                                    bVar.N();
                                } else {
                                    H = androidx.appcompat.app.b.h(bVar, aVar, iH3);
                                }
                            }
                            bVar.o();
                            break;
                        case 2:
                            aVar4 = androidx.appcompat.app.b.i(bVar, aVar);
                            break;
                        case 3:
                            i11 = bVar.H() != 1 ? 2 : 1;
                            break;
                        case 4:
                            K2 = androidx.appcompat.app.b.k(bVar, aVar);
                            break;
                        case 5:
                            K3 = androidx.appcompat.app.b.k(bVar, aVar);
                            break;
                        case 6:
                            fillType = bVar.H() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zF6 = bVar.F();
                            break;
                        default:
                            bVar.M();
                            bVar.N();
                            break;
                    }
                }
                if (aVar4 == 0) {
                    aVar4 = new o7.a(Collections.singletonList(new v7.a(100)), 2);
                }
                aVar2 = new p7.d(I3, i11, fillType, H, aVar4, K2, K3, zF6);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 3:
                x1.i iVar4 = z.f9098a;
                ArrayList arrayList = new ArrayList();
                ?? I4 = lVar;
                while (bVar.E()) {
                    int iL5 = bVar.L(z.f9098a);
                    if (iL5 == 0) {
                        I4 = bVar.I();
                    } else if (iL5 == 1) {
                        zF = bVar.F();
                    } else if (iL5 != 2) {
                        bVar.N();
                    } else {
                        bVar.b();
                        while (bVar.E()) {
                            p7.b bVarA = a(bVar, aVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        bVar.n();
                    }
                }
                mVar = new p7.m(I4, arrayList, zF);
                jVar = mVar;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 4:
                x1.i iVar5 = n.f9079a;
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean zF7 = false;
                float fG = 0.0f;
                ?? aVar5 = lVar;
                ?? I5 = aVar5;
                ?? H2 = I5;
                ?? K4 = H2;
                ?? K5 = K4;
                ?? G = K5;
                ?? r30 = G;
                while (bVar.E()) {
                    switch (bVar.L(n.f9079a)) {
                        case 0:
                            I5 = bVar.I();
                            break;
                        case 1:
                            bVar.j();
                            int iH4 = -1;
                            while (bVar.E()) {
                                int iL6 = bVar.L(n.f9080b);
                                if (iL6 == 0) {
                                    iH4 = bVar.H();
                                } else if (iL6 != 1) {
                                    bVar.M();
                                    bVar.N();
                                } else {
                                    H2 = androidx.appcompat.app.b.h(bVar, aVar, iH4);
                                }
                            }
                            bVar.o();
                            break;
                        case 2:
                            aVar5 = androidx.appcompat.app.b.i(bVar, aVar);
                            break;
                        case 3:
                            i12 = bVar.H() != 1 ? 2 : 1;
                            break;
                        case 4:
                            K4 = androidx.appcompat.app.b.k(bVar, aVar);
                            break;
                        case 5:
                            K5 = androidx.appcompat.app.b.k(bVar, aVar);
                            break;
                        case 6:
                            G = androidx.appcompat.app.b.g(bVar, aVar, true);
                            break;
                        case 7:
                            i13 = n.f.d(3)[bVar.H() - 1];
                            break;
                        case 8:
                            i14 = n.f.d(3)[bVar.H() - 1];
                            break;
                        case 9:
                            fG = (float) bVar.G();
                            break;
                        case 10:
                            zF7 = bVar.F();
                            break;
                        case 11:
                            bVar.b();
                            while (bVar.E()) {
                                bVar.j();
                                ?? I6 = lVar;
                                ?? G2 = I6;
                                while (bVar.E()) {
                                    int iL7 = bVar.L(n.f9081c);
                                    if (iL7 == 0) {
                                        I6 = bVar.I();
                                    } else if (iL7 != 1) {
                                        bVar.M();
                                        bVar.N();
                                    } else {
                                        G2 = androidx.appcompat.app.b.g(bVar, aVar, true);
                                    }
                                }
                                bVar.o();
                                if (I6.equals("o")) {
                                    r30 = G2;
                                } else if (I6.equals("d") || I6.equals("g")) {
                                    arrayList2.add(G2);
                                }
                            }
                            bVar.n();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((o7.b) arrayList2.get(0));
                            }
                            break;
                        default:
                            bVar.M();
                            bVar.N();
                            break;
                    }
                }
                if (aVar5 == 0) {
                    aVar5 = new o7.a(Collections.singletonList(new v7.a(100)), 2);
                }
                aVar2 = new p7.e(I5, i12, H2, aVar5, K4, K5, G, i13, i14, fG, arrayList2, r30, zF7);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 5:
                x1.i iVar6 = s.f9090a;
                boolean zF8 = false;
                ?? I7 = lVar;
                while (bVar.E()) {
                    int iL8 = bVar.L(s.f9090a);
                    if (iL8 == 0) {
                        I7 = bVar.I();
                    } else if (iL8 == 1) {
                        int iH5 = bVar.H();
                        if (iH5 != 1) {
                            if (iH5 == 2) {
                                i10 = 2;
                            } else if (iH5 == 3) {
                                i10 = 3;
                            } else if (iH5 == 4) {
                                i10 = 4;
                            } else if (iH5 == 5) {
                                i10 = 5;
                            }
                        }
                        i10 = 1;
                    } else if (iL8 != 2) {
                        bVar.M();
                        bVar.N();
                    } else {
                        zF8 = bVar.F();
                    }
                }
                p7.g gVar = new p7.g(I7, i10, zF8);
                aVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                jVar = gVar;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 6:
                x1.i iVar7 = u.f9092a;
                boolean zF9 = false;
                ?? I8 = lVar;
                ?? B2 = I8;
                ?? K6 = B2;
                ?? G3 = K6;
                while (bVar.E()) {
                    int iL9 = bVar.L(u.f9092a);
                    if (iL9 == 0) {
                        I8 = bVar.I();
                    } else if (iL9 == 1) {
                        B2 = a.b(bVar, aVar);
                    } else if (iL9 == 2) {
                        K6 = androidx.appcompat.app.b.k(bVar, aVar);
                    } else if (iL9 == 3) {
                        G3 = androidx.appcompat.app.b.g(bVar, aVar, true);
                    } else if (iL9 != 4) {
                        bVar.N();
                    } else {
                        zF9 = bVar.F();
                    }
                }
                aVar2 = new p7.i((String) I8, (o7.e) B2, (o7.a) K6, (o7.b) G3, zF9);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 7:
                x1.i iVar8 = w.f9094a;
                ?? I9 = lVar;
                ?? G4 = I9;
                while (bVar.E()) {
                    int iL10 = bVar.L(w.f9094a);
                    if (iL10 == 0) {
                        I9 = bVar.I();
                    } else if (iL10 == 1) {
                        G4 = androidx.appcompat.app.b.g(bVar, aVar, true);
                    } else if (iL10 != 2) {
                        bVar.N();
                    } else {
                        zF2 = bVar.F();
                    }
                }
                jVar = zF2 ? lVar : new p7.j(I9, G4);
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 8:
                x1.i iVar9 = v.f9093a;
                boolean zF10 = false;
                ?? I10 = lVar;
                ?? G5 = I10;
                ?? G6 = G5;
                ?? A = G6;
                while (bVar.E()) {
                    int iL11 = bVar.L(v.f9093a);
                    if (iL11 == 0) {
                        I10 = bVar.I();
                    } else if (iL11 == 1) {
                        G5 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    } else if (iL11 == 2) {
                        G6 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    } else if (iL11 == 3) {
                        A = c.a(bVar, aVar);
                    } else if (iL11 != 4) {
                        bVar.N();
                    } else {
                        zF10 = bVar.F();
                    }
                }
                aVar2 = new p7.i((String) I10, (o7.b) G5, (o7.b) G6, (o7.d) A, zF10);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 9:
                x1.i iVar10 = a0.f9045a;
                int iH6 = 0;
                boolean zF11 = false;
                ?? aVar6 = lVar;
                ?? I11 = aVar6;
                while (bVar.E()) {
                    int iL12 = bVar.L(a0.f9045a);
                    if (iL12 == 0) {
                        I11 = bVar.I();
                    } else if (iL12 == 1) {
                        iH6 = bVar.H();
                    } else if (iL12 == 2) {
                        aVar6 = new o7.a(q.a(bVar, aVar, u7.f.c(), x.f9095a, false), 5);
                    } else if (iL12 != 3) {
                        bVar.N();
                    } else {
                        zF11 = bVar.F();
                    }
                }
                mVar = new p7.n(I11, iH6, aVar6, zF11);
                jVar = mVar;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 10:
                x1.i iVar11 = t.f9091a;
                boolean z11 = iH == 3;
                int i15 = 0;
                boolean zF12 = false;
                ?? I12 = lVar;
                ?? G7 = I12;
                ?? B3 = G7;
                ?? G8 = B3;
                ?? G9 = G8;
                ?? G10 = G9;
                ?? G11 = G10;
                ?? G12 = G11;
                while (bVar.E()) {
                    switch (bVar.L(t.f9091a)) {
                        case 0:
                            I12 = bVar.I();
                            break;
                        case 1:
                            int iH7 = bVar.H();
                            int[] iArrD = n.f.d(2);
                            int length = iArrD.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length) {
                                    i15 = 0;
                                }
                                int i17 = iArrD[i16];
                                if (i17 == 1) {
                                    i7 = 1;
                                } else {
                                    if (i17 != 2) {
                                        throw lVar;
                                    }
                                    i7 = 2;
                                }
                                if (i7 == iH7) {
                                    i15 = i17;
                                }
                                i16++;
                                break;
                                break;
                            }
                            break;
                        case 2:
                            G7 = androidx.appcompat.app.b.g(bVar, aVar, false);
                            break;
                        case 3:
                            B3 = a.b(bVar, aVar);
                            break;
                        case 4:
                            G8 = androidx.appcompat.app.b.g(bVar, aVar, false);
                            break;
                        case 5:
                            G10 = androidx.appcompat.app.b.g(bVar, aVar, true);
                            break;
                        case 6:
                            G12 = androidx.appcompat.app.b.g(bVar, aVar, false);
                            break;
                        case 7:
                            G9 = androidx.appcompat.app.b.g(bVar, aVar, true);
                            break;
                        case 8:
                            G11 = androidx.appcompat.app.b.g(bVar, aVar, false);
                            break;
                        case 9:
                            zF12 = bVar.F();
                            break;
                        case 10:
                            z11 = bVar.H() == 3;
                            break;
                        default:
                            bVar.M();
                            bVar.N();
                            break;
                    }
                }
                aVar2 = new p7.h(I12, i15, G7, B3, G8, G9, G10, G11, G12, zF12, z11);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 11:
                x1.i iVar12 = b0.f9048a;
                ArrayList arrayList3 = new ArrayList();
                int i18 = 0;
                int i19 = 0;
                boolean zF13 = false;
                float fG2 = 0.0f;
                ?? aVar7 = lVar;
                ?? I13 = aVar7;
                ?? r20 = I13;
                ?? F2 = r20;
                ?? G13 = F2;
                while (bVar.E()) {
                    switch (bVar.L(b0.f9048a)) {
                        case 0:
                            I13 = bVar.I();
                            break;
                        case 1:
                            F2 = androidx.appcompat.app.b.f(bVar, aVar);
                            break;
                        case 2:
                            G13 = androidx.appcompat.app.b.g(bVar, aVar, true);
                            break;
                        case 3:
                            aVar7 = androidx.appcompat.app.b.i(bVar, aVar);
                            break;
                        case 4:
                            i18 = n.f.d(3)[bVar.H() - 1];
                            break;
                        case 5:
                            i19 = n.f.d(3)[bVar.H() - 1];
                            break;
                        case 6:
                            fG2 = (float) bVar.G();
                            break;
                        case 7:
                            zF13 = bVar.F();
                            break;
                        case 8:
                            bVar.b();
                            while (bVar.E()) {
                                bVar.j();
                                ?? I14 = lVar;
                                ?? G14 = I14;
                                while (bVar.E()) {
                                    int iL13 = bVar.L(b0.f9049b);
                                    if (iL13 == 0) {
                                        I14 = bVar.I();
                                    } else if (iL13 != 1) {
                                        bVar.M();
                                        bVar.N();
                                    } else {
                                        G14 = androidx.appcompat.app.b.g(bVar, aVar, true);
                                    }
                                }
                                bVar.o();
                                I14.getClass();
                                switch (I14) {
                                    case "d":
                                    case "g":
                                        arrayList3.add(G14);
                                        break;
                                    case "o":
                                        r20 = G14;
                                        break;
                                }
                            }
                            bVar.n();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((o7.b) arrayList3.get(0));
                            }
                            break;
                        default:
                            bVar.N();
                            break;
                    }
                }
                if (aVar7 == 0) {
                    aVar7 = new o7.a(Collections.singletonList(new v7.a(100)), 2);
                }
                aVar2 = new p7.o(I13, r20, arrayList3, F2, aVar7, G13, i18, i19, fG2, zF13);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 12:
                x1.i iVar13 = c0.f9052a;
                int i20 = 0;
                boolean zF14 = false;
                ?? I15 = lVar;
                ?? G15 = I15;
                ?? G16 = G15;
                ?? G17 = G16;
                while (bVar.E()) {
                    int iL14 = bVar.L(c0.f9052a);
                    if (iL14 == 0) {
                        G15 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    } else if (iL14 == 1) {
                        G16 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    } else if (iL14 == 2) {
                        G17 = androidx.appcompat.app.b.g(bVar, aVar, false);
                    } else if (iL14 == 3) {
                        I15 = bVar.I();
                    } else if (iL14 == 4) {
                        int iH8 = bVar.H();
                        if (iH8 == 1) {
                            i20 = 1;
                        } else {
                            if (iH8 != 2) {
                                throw new IllegalArgumentException(okio.a.f(iH8, "Unknown trim path type "));
                            }
                            i20 = 2;
                        }
                    } else if (iL14 != 5) {
                        bVar.N();
                    } else {
                        zF14 = bVar.F();
                    }
                }
                aVar2 = new p7.p(I15, i20, G15, G16, G17, zF14);
                jVar = aVar2;
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            case 13:
                jVar = c.a(bVar, aVar);
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
            default:
                u7.c.b("Unknown shape type ".concat(strI));
                while (bVar.E()) {
                    bVar.N();
                }
                bVar.o();
                return jVar;
        }
    }
}
