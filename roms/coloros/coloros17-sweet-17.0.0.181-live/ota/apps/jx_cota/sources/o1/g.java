package o1;

import android.graphics.Path;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7492a = q8.b.n("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[PHI: r17
      0x0046: PHI (r17v18 java.lang.Object) = 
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
     binds: [B:71:0x010e, B:67:0x0101, B:63:0x00f4, B:59:0x00e7, B:55:0x00da, B:51:0x00cd, B:47:0x00c0, B:43:0x00b1, B:39:0x00a1, B:35:0x0091, B:31:0x0081, B:27:0x0071, B:23:0x0061, B:19:0x0051, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:437:0x076f A[LOOP:1: B:435:0x0769->B:437:0x076f, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v3, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r17v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v16, types: [l1.l] */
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
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23 */
    /* JADX WARN: Type inference failed for: r19v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v26 */
    /* JADX WARN: Type inference failed for: r19v27 */
    /* JADX WARN: Type inference failed for: r19v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v30 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [k1.e] */
    /* JADX WARN: Type inference failed for: r20v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14, types: [k1.e] */
    /* JADX WARN: Type inference failed for: r20v15, types: [k1.e] */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r20v19, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r20v2, types: [k1.e] */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v26 */
    /* JADX WARN: Type inference failed for: r20v27, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r20v28 */
    /* JADX WARN: Type inference failed for: r20v29 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v30 */
    /* JADX WARN: Type inference failed for: r20v31 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r21v2, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r21v20, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r21v21 */
    /* JADX WARN: Type inference failed for: r21v22 */
    /* JADX WARN: Type inference failed for: r21v23, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r21v24, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r21v25 */
    /* JADX WARN: Type inference failed for: r21v26 */
    /* JADX WARN: Type inference failed for: r21v27, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r21v28, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r21v29 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v32, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v34, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r21v6, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v15 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r22v18, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21, types: [k1.d] */
    /* JADX WARN: Type inference failed for: r22v22, types: [k1.d] */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v25, types: [k1.e] */
    /* JADX WARN: Type inference failed for: r22v26, types: [k1.e] */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r22v30, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v33, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r22v34, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r22v35 */
    /* JADX WARN: Type inference failed for: r22v5, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v14, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r23v23 */
    /* JADX WARN: Type inference failed for: r23v24, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r23v25, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r23v26 */
    /* JADX WARN: Type inference failed for: r23v27, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r23v28 */
    /* JADX WARN: Type inference failed for: r23v29, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r23v30, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r23v31 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r24v0, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v10, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r24v11, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r24v12 */
    /* JADX WARN: Type inference failed for: r24v2, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r24v3, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r24v7, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r25v10, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v2, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r25v6, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r26v10, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v2, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r26v6, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r27v10, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r2v54, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r3v20, types: [k1.b] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v48, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v54, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v65, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v82, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v83, types: [k1.a] */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v87, types: [l1.b] */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.String] */
    public static l1.b a(p1.c cVar, com.airbnb.lottie.j jVar) throws p1.a, EOFException {
        String strI;
        byte b10;
        ?? lVar;
        Object dVar;
        ?? jVar2;
        Object mVar;
        int i7;
        Object aVar;
        Object obj;
        boolean zF = false;
        boolean zF2 = false;
        int i10 = 0;
        cVar.j();
        int iH = 2;
        while (true) {
            if (!cVar.E()) {
                strI = null;
                break;
            }
            int iL = cVar.L(f7492a);
            if (iL == 0) {
                strI = cVar.I();
                break;
            }
            if (iL != 1) {
                cVar.M();
                cVar.N();
            } else {
                iH = cVar.H();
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
                q8.b bVar = e.f7485a;
                boolean z10 = iH == 3;
                boolean zF3 = false;
                ?? I = lVar;
                ?? B = I;
                ?? M = B;
                while (cVar.E()) {
                    int iL2 = cVar.L(e.f7485a);
                    if (iL2 == 0) {
                        I = cVar.I();
                    } else if (iL2 == 1) {
                        B = a.b(cVar, jVar);
                    } else if (iL2 == 2) {
                        M = v1.h.m(cVar, jVar);
                    } else if (iL2 == 3) {
                        zF3 = cVar.F();
                    } else if (iL2 != 4) {
                        cVar.M();
                        cVar.N();
                    } else {
                        z10 = cVar.H() == 3;
                    }
                }
                aVar = new l1.a(I, B, M, z10, zF3);
                jVar2 = aVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 1:
                q8.b bVar2 = y.f7527a;
                boolean zF4 = false;
                boolean zF5 = false;
                int iH2 = 1;
                ?? aVar2 = lVar;
                ?? I2 = aVar2;
                ?? I3 = I2;
                while (cVar.E()) {
                    int iL3 = cVar.L(y.f7527a);
                    if (iL3 == 0) {
                        I2 = cVar.I();
                    } else if (iL3 == 1) {
                        I3 = v1.h.i(cVar, jVar);
                    } else if (iL3 == 2) {
                        aVar2 = v1.h.l(cVar, jVar);
                    } else if (iL3 == 3) {
                        zF4 = cVar.F();
                    } else if (iL3 == 4) {
                        iH2 = cVar.H();
                    } else if (iL3 != 5) {
                        cVar.M();
                        cVar.N();
                    } else {
                        zF5 = cVar.F();
                    }
                }
                if (aVar2 == 0) {
                    aVar2 = new k1.a(Collections.singletonList(new r1.a(100)), 2);
                }
                lVar = new l1.l(I2, zF4, iH2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, I3, aVar2, zF5);
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 2:
                q8.b bVar3 = l.f7504a;
                Path.FillType fillType = Path.FillType.WINDING;
                int i11 = 0;
                boolean zF6 = false;
                ?? aVar3 = lVar;
                ?? I4 = aVar3;
                ?? K = I4;
                ?? M2 = K;
                ?? M3 = M2;
                while (cVar.E()) {
                    switch (cVar.L(l.f7504a)) {
                        case 0:
                            I4 = cVar.I();
                            break;
                        case 1:
                            cVar.j();
                            int iH3 = -1;
                            while (cVar.E()) {
                                int iL4 = cVar.L(l.f7505b);
                                if (iL4 == 0) {
                                    iH3 = cVar.H();
                                } else if (iL4 != 1) {
                                    cVar.M();
                                    cVar.N();
                                } else {
                                    K = v1.h.k(cVar, jVar, iH3);
                                }
                            }
                            cVar.o();
                            break;
                        case 2:
                            aVar3 = v1.h.l(cVar, jVar);
                            break;
                        case 3:
                            i11 = cVar.H() != 1 ? 2 : 1;
                            break;
                        case 4:
                            M2 = v1.h.m(cVar, jVar);
                            break;
                        case 5:
                            M3 = v1.h.m(cVar, jVar);
                            break;
                        case 6:
                            fillType = cVar.H() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zF6 = cVar.F();
                            break;
                        default:
                            cVar.M();
                            cVar.N();
                            break;
                    }
                }
                if (aVar3 == 0) {
                    aVar3 = new k1.a(Collections.singletonList(new r1.a(100)), 2);
                }
                dVar = new l1.d(I4, i11, fillType, K, aVar3, M2, M3, zF6);
                jVar2 = dVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 3:
                q8.b bVar4 = z.f7528a;
                ArrayList arrayList = new ArrayList();
                ?? I5 = lVar;
                while (cVar.E()) {
                    int iL5 = cVar.L(z.f7528a);
                    if (iL5 == 0) {
                        I5 = cVar.I();
                    } else if (iL5 == 1) {
                        zF = cVar.F();
                    } else if (iL5 != 2) {
                        cVar.N();
                    } else {
                        cVar.b();
                        while (cVar.E()) {
                            l1.b bVarA = a(cVar, jVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        cVar.n();
                    }
                }
                mVar = new l1.m(I5, arrayList, zF);
                jVar2 = mVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 4:
                q8.b bVar5 = m.f7506a;
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean zF7 = false;
                float fG = 0.0f;
                ?? aVar4 = lVar;
                ?? I6 = aVar4;
                ?? K2 = I6;
                ?? M4 = K2;
                ?? M5 = M4;
                ?? J = M5;
                ?? r31 = J;
                while (cVar.E()) {
                    switch (cVar.L(m.f7506a)) {
                        case 0:
                            I6 = cVar.I();
                            break;
                        case 1:
                            cVar.j();
                            int iH4 = -1;
                            while (cVar.E()) {
                                int iL6 = cVar.L(m.f7507b);
                                if (iL6 == 0) {
                                    iH4 = cVar.H();
                                } else if (iL6 != 1) {
                                    cVar.M();
                                    cVar.N();
                                } else {
                                    K2 = v1.h.k(cVar, jVar, iH4);
                                }
                            }
                            cVar.o();
                            break;
                        case 2:
                            aVar4 = v1.h.l(cVar, jVar);
                            break;
                        case 3:
                            i12 = cVar.H() != 1 ? 2 : 1;
                            break;
                        case 4:
                            M4 = v1.h.m(cVar, jVar);
                            break;
                        case 5:
                            M5 = v1.h.m(cVar, jVar);
                            break;
                        case 6:
                            J = v1.h.j(cVar, jVar, true);
                            break;
                        case 7:
                            i13 = n.f.d(3)[cVar.H() - 1];
                            break;
                        case 8:
                            i14 = n.f.d(3)[cVar.H() - 1];
                            break;
                        case 9:
                            fG = (float) cVar.G();
                            break;
                        case 10:
                            zF7 = cVar.F();
                            break;
                        case 11:
                            cVar.b();
                            while (cVar.E()) {
                                cVar.j();
                                ?? I7 = lVar;
                                ?? J2 = I7;
                                while (cVar.E()) {
                                    int iL7 = cVar.L(m.f7508c);
                                    if (iL7 == 0) {
                                        I7 = cVar.I();
                                    } else if (iL7 != 1) {
                                        cVar.M();
                                        cVar.N();
                                    } else {
                                        J2 = v1.h.j(cVar, jVar, true);
                                    }
                                }
                                cVar.o();
                                if (I7.equals("o")) {
                                    r31 = J2;
                                } else if (I7.equals("d") || I7.equals("g")) {
                                    arrayList2.add(J2);
                                }
                            }
                            cVar.n();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((k1.b) arrayList2.get(0));
                            }
                            break;
                        default:
                            cVar.M();
                            cVar.N();
                            break;
                    }
                }
                if (aVar4 == 0) {
                    aVar4 = new k1.a(Collections.singletonList(new r1.a(100)), 2);
                }
                dVar = new l1.e(I6, i12, K2, aVar4, M4, M5, J, i13, i14, fG, arrayList2, r31, zF7);
                jVar2 = dVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 5:
                q8.b bVar6 = s.f7520a;
                boolean zF8 = false;
                ?? I8 = lVar;
                while (cVar.E()) {
                    int iL8 = cVar.L(s.f7520a);
                    if (iL8 == 0) {
                        I8 = cVar.I();
                    } else if (iL8 == 1) {
                        int iH5 = cVar.H();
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
                        cVar.M();
                        cVar.N();
                    } else {
                        zF8 = cVar.F();
                    }
                }
                l1.g gVar = new l1.g(I8, i10, zF8);
                jVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                jVar2 = gVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 6:
                q8.b bVar7 = u.f7522a;
                boolean zF9 = false;
                ?? I9 = lVar;
                ?? B2 = I9;
                ?? M6 = B2;
                ?? J3 = M6;
                while (cVar.E()) {
                    int iL9 = cVar.L(u.f7522a);
                    if (iL9 == 0) {
                        I9 = cVar.I();
                    } else if (iL9 == 1) {
                        B2 = a.b(cVar, jVar);
                    } else if (iL9 == 2) {
                        M6 = v1.h.m(cVar, jVar);
                    } else if (iL9 == 3) {
                        J3 = v1.h.j(cVar, jVar, true);
                    } else if (iL9 != 4) {
                        cVar.N();
                    } else {
                        zF9 = cVar.F();
                    }
                }
                aVar = new l1.i((String) I9, (k1.e) B2, (k1.a) M6, (k1.b) J3, zF9);
                jVar2 = aVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 7:
                q8.b bVar8 = w.f7524a;
                ?? I10 = lVar;
                ?? J4 = I10;
                while (cVar.E()) {
                    int iL10 = cVar.L(w.f7524a);
                    if (iL10 == 0) {
                        I10 = cVar.I();
                    } else if (iL10 == 1) {
                        J4 = v1.h.j(cVar, jVar, true);
                    } else if (iL10 != 2) {
                        cVar.N();
                    } else {
                        zF2 = cVar.F();
                    }
                }
                jVar2 = zF2 ? lVar : new l1.j(I10, J4);
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 8:
                q8.b bVar9 = v.f7523a;
                boolean zF10 = false;
                ?? I11 = lVar;
                ?? J5 = I11;
                ?? J6 = J5;
                ?? A = J6;
                while (cVar.E()) {
                    int iL11 = cVar.L(v.f7523a);
                    if (iL11 == 0) {
                        I11 = cVar.I();
                    } else if (iL11 == 1) {
                        J5 = v1.h.j(cVar, jVar, false);
                    } else if (iL11 == 2) {
                        J6 = v1.h.j(cVar, jVar, false);
                    } else if (iL11 == 3) {
                        A = c.a(cVar, jVar);
                    } else if (iL11 != 4) {
                        cVar.N();
                    } else {
                        zF10 = cVar.F();
                    }
                }
                aVar = new l1.i((String) I11, (k1.b) J5, (k1.b) J6, (k1.d) A, zF10);
                jVar2 = aVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 9:
                q8.b bVar10 = a0.f7475a;
                int iH6 = 0;
                boolean zF11 = false;
                ?? aVar5 = lVar;
                ?? I12 = aVar5;
                while (cVar.E()) {
                    int iL12 = cVar.L(a0.f7475a);
                    if (iL12 == 0) {
                        I12 = cVar.I();
                    } else if (iL12 == 1) {
                        iH6 = cVar.H();
                    } else if (iL12 == 2) {
                        aVar5 = new k1.a(p.a(cVar, jVar, q1.g.c(), x.f7525a, false), 5);
                    } else if (iL12 != 3) {
                        cVar.N();
                    } else {
                        zF11 = cVar.F();
                    }
                }
                mVar = new l1.n(I12, iH6, aVar5, zF11);
                jVar2 = mVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 10:
                q8.b bVar11 = t.f7521a;
                boolean z11 = iH == 3;
                int i15 = 0;
                boolean zF12 = false;
                ?? I13 = lVar;
                ?? J7 = I13;
                ?? B3 = J7;
                ?? J8 = B3;
                ?? J9 = J8;
                ?? J10 = J9;
                ?? J11 = J10;
                ?? J12 = J11;
                while (cVar.E()) {
                    switch (cVar.L(t.f7521a)) {
                        case 0:
                            I13 = cVar.I();
                            break;
                        case 1:
                            int iH7 = cVar.H();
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
                            J7 = v1.h.j(cVar, jVar, false);
                            break;
                        case 3:
                            B3 = a.b(cVar, jVar);
                            break;
                        case 4:
                            J8 = v1.h.j(cVar, jVar, false);
                            break;
                        case 5:
                            J10 = v1.h.j(cVar, jVar, true);
                            break;
                        case 6:
                            J12 = v1.h.j(cVar, jVar, false);
                            break;
                        case 7:
                            J9 = v1.h.j(cVar, jVar, true);
                            break;
                        case 8:
                            J11 = v1.h.j(cVar, jVar, false);
                            break;
                        case 9:
                            zF12 = cVar.F();
                            break;
                        case 10:
                            z11 = cVar.H() == 3;
                            break;
                        default:
                            cVar.M();
                            cVar.N();
                            break;
                    }
                }
                aVar = new l1.h(I13, i15, J7, B3, J8, J9, J10, J11, J12, zF12, z11);
                jVar2 = aVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 11:
                q8.b bVar12 = b0.f7478a;
                ArrayList arrayList3 = new ArrayList();
                int i18 = 0;
                int i19 = 0;
                boolean zF13 = false;
                float fG2 = 0.0f;
                ?? aVar6 = lVar;
                ?? I14 = aVar6;
                ?? r20 = I14;
                ?? I15 = r20;
                ?? J13 = I15;
                while (cVar.E()) {
                    switch (cVar.L(b0.f7478a)) {
                        case 0:
                            I14 = cVar.I();
                            break;
                        case 1:
                            I15 = v1.h.i(cVar, jVar);
                            break;
                        case 2:
                            J13 = v1.h.j(cVar, jVar, true);
                            break;
                        case 3:
                            aVar6 = v1.h.l(cVar, jVar);
                            break;
                        case 4:
                            i18 = n.f.d(3)[cVar.H() - 1];
                            break;
                        case 5:
                            i19 = n.f.d(3)[cVar.H() - 1];
                            break;
                        case 6:
                            fG2 = (float) cVar.G();
                            break;
                        case 7:
                            zF13 = cVar.F();
                            break;
                        case 8:
                            cVar.b();
                            while (cVar.E()) {
                                cVar.j();
                                ?? I16 = lVar;
                                ?? J14 = I16;
                                while (cVar.E()) {
                                    int iL13 = cVar.L(b0.f7479b);
                                    if (iL13 == 0) {
                                        I16 = cVar.I();
                                    } else if (iL13 != 1) {
                                        cVar.M();
                                        cVar.N();
                                    } else {
                                        J14 = v1.h.j(cVar, jVar, true);
                                    }
                                }
                                cVar.o();
                                I16.getClass();
                                switch (I16) {
                                    case "d":
                                    case "g":
                                        arrayList3.add(J14);
                                        break;
                                    case "o":
                                        r20 = J14;
                                        break;
                                }
                            }
                            cVar.n();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((k1.b) arrayList3.get(0));
                            }
                            break;
                        default:
                            cVar.N();
                            break;
                    }
                }
                if (aVar6 == 0) {
                    aVar6 = new k1.a(Collections.singletonList(new r1.a(100)), 2);
                }
                aVar = new l1.o(I14, r20, arrayList3, I15, aVar6, J13, i18 == 0 ? 1 : i18, i19 == 0 ? 1 : i19, fG2, zF13);
                jVar2 = aVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 12:
                q8.b bVar13 = c0.f7482a;
                int i20 = 0;
                boolean zF14 = false;
                ?? I17 = lVar;
                ?? J15 = I17;
                ?? J16 = J15;
                ?? J17 = J16;
                while (cVar.E()) {
                    int iL14 = cVar.L(c0.f7482a);
                    if (iL14 == 0) {
                        J15 = v1.h.j(cVar, jVar, false);
                    } else if (iL14 == 1) {
                        J16 = v1.h.j(cVar, jVar, false);
                    } else if (iL14 == 2) {
                        J17 = v1.h.j(cVar, jVar, false);
                    } else if (iL14 == 3) {
                        I17 = cVar.I();
                    } else if (iL14 == 4) {
                        int iH8 = cVar.H();
                        if (iH8 == 1) {
                            i20 = 1;
                        } else {
                            if (iH8 != 2) {
                                throw new IllegalArgumentException(okio.a.f(iH8, "Unknown trim path type "));
                            }
                            i20 = 2;
                        }
                    } else if (iL14 != 5) {
                        cVar.N();
                    } else {
                        zF14 = cVar.F();
                    }
                }
                aVar = new l1.p(I17, i20, J15, J16, J17, zF14);
                jVar2 = aVar;
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            case 13:
                jVar2 = c.a(cVar, jVar);
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
            default:
                q1.b.b("Unknown shape type ".concat(strI));
                while (cVar.E()) {
                    cVar.N();
                }
                cVar.o();
                return jVar2;
        }
    }
}
