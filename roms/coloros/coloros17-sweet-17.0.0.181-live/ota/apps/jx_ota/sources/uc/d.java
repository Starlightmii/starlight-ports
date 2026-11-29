package uc;

import aa.g;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import com.oplus.ota.service.i;
import hd.e;
import hd.x;
import hd.y;
import ic.f;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f13329b;
    public final String c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f13330e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13331f;

    public d(Context context, i iVar, String str, int i9) {
        this.f13328a = context;
        this.f13329b = iVar;
        this.c = str;
        this.d = i9;
    }

    public final List a(String str, ArrayList arrayList) {
        l.c("UnzipLocalPackageRunnable", "getAllSubFileList path = " + str);
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null) {
            l.c("UnzipLocalPackageRunnable", "getAllSubFileList subFiles = null");
            return null;
        }
        for (int i9 = 0; i9 < fileArrListFiles.length; i9++) {
            if (fileArrListFiles[i9].isDirectory()) {
                a(fileArrListFiles[i9].getPath(), arrayList);
            }
            l.c("UnzipLocalPackageRunnable", "getAllSubFileList = " + fileArrListFiles[i9].getPath());
            if (this.f13331f.contains("oplus_ota_opex_local.zip") && fileArrListFiles[i9].getName().startsWith("ovl_update")) {
                l.c("UnzipLocalPackageRunnable", "skip add opex = " + fileArrListFiles[i9].getPath());
            } else {
                arrayList.add(fileArrListFiles[i9]);
            }
        }
        return arrayList;
    }

    public final void b(int i9) {
        dc.a.m(i9, "setResult ,result = ", "UnzipLocalPackageRunnable");
        i iVar = this.f13329b;
        Message messageObtainMessage = iVar.obtainMessage();
        messageObtainMessage.what = 11103;
        Bundle bundle = new Bundle();
        bundle.putInt("result", i9);
        messageObtainMessage.setData(bundle);
        iVar.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:116:0x0214  */
    /* JADX WARN: Code duplicated, block: B:118:0x0230  */
    /* JADX WARN: Code duplicated, block: B:119:0x0239  */
    /* JADX WARN: Code duplicated, block: B:121:0x024a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0252  */
    /* JADX WARN: Code duplicated, block: B:124:0x025d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x0269  */
    /* JADX WARN: Code duplicated, block: B:132:0x028e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0295 A[EDGE_INSN: B:133:0x0295->B:137:0x02a3 BREAK  A[LOOP:1: B:126:0x0266->B:135:0x0299]] */
    /* JADX WARN: Code duplicated, block: B:134:0x0297 A[EDGE_INSN: B:134:0x0297->B:137:0x02a3 BREAK  A[LOOP:1: B:126:0x0266->B:135:0x0299]] */
    /* JADX WARN: Code duplicated, block: B:135:0x0299 A[LOOP:1: B:126:0x0266->B:135:0x0299, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:149:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:170:0x038d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0390  */
    /* JADX WARN: Code duplicated, block: B:173:0x0396  */
    /* JADX WARN: Code duplicated, block: B:175:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:177:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:204:0x03d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x03e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x03c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x03de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:147:0x02cf, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.FileOutputStream] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        InputStream inputStreamOpenInputStream;
        ZipInputStream zipInputStream;
        ?? r10;
        ?? r11;
        int i9;
        String absolutePath;
        String strZ;
        int iH0;
        ArrayList arrayList;
        List listA;
        ArrayList arrayList2;
        long j2;
        int i10;
        String strReplaceFirst;
        boolean z10;
        StringBuilder sbS;
        String str;
        File[] fileArrListFiles;
        int i11;
        l.c("UnzipLocalPackageRunnable", "UnzipLocalPackageRunnable start !!!!");
        String str2 = this.c;
        String absolutePath2 = e.i().getAbsolutePath();
        Context context = this.f13328a;
        boolean z11 = false;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            File file = new File(str2);
            try {
                if (!file.exists()) {
                    Uri uri = Uri.parse(str2);
                    try {
                        context.getContentResolver().takePersistableUriPermission(uri, 1);
                        l.c("UnzipLocalPackageRunnable", "uri is granted");
                        if (uri == null) {
                            i9 = -8;
                        } else {
                            f.f9938f.s("local_pkg_size", g.g(context, uri).k());
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        }
                    } catch (SecurityException unused) {
                        l.d("UnzipLocalPackageRunnable", "takePersistableUriPermission ex");
                        i9 = -7;
                    }
                    if (i9 != 1) {
                        b(i9);
                        return;
                    }
                    absolutePath = e.i().getAbsolutePath();
                    strZ = n8.g.Z(this.f13328a, Uri.parse(this.c));
                    this.f13331f = strZ;
                    if (!strZ.contains("oplus_ota_downgrade.zip")) {
                        iH0 = 3;
                        break;
                    }
                    l.c("UnzipLocalPackageRunnable", "start check downgrade pkg completeness");
                    sbS = androidx.view.e.s(absolutePath);
                    str = File.separator;
                    if (!new File(androidx.view.e.p(sbS, str, "downgrade.txt")).exists()) {
                        l.c("UnzipLocalPackageRunnable", "downgrade pkg have not downgrade.txt");
                        iH0 = -130;
                    } else if (new File(dc.a.e(absolutePath, str, "sig.txt")).exists()) {
                        fileArrListFiles = new File(absolutePath).listFiles();
                        if (fileArrListFiles != null) {
                            i11 = 0;
                            while (true) {
                                if (i11 >= fileArrListFiles.length) {
                                    l.c("UnzipLocalPackageRunnable", "downgrade pkg have not zip file!");
                                    iH0 = -133;
                                    break;
                                } else {
                                    if (fileArrListFiles[i11].getName().contains("zip")) {
                                        if (!fileArrListFiles[i11].renameTo(new File(androidx.view.e.p(androidx.view.e.s(absolutePath), File.separator, "ota_downgrade.zip")))) {
                                            iH0 = -7;
                                            break;
                                        } else {
                                            f.f9938f.p("local_downgrade_pkg_flag", true);
                                            iH0 = 3;
                                            break;
                                        }
                                    }
                                    i11++;
                                }
                            }
                        } else {
                            l.c("UnzipLocalPackageRunnable", "downgrade pkg have not subFiles");
                            iH0 = -132;
                        }
                    } else {
                        l.c("UnzipLocalPackageRunnable", "downgrade pkg have not sig.txt");
                        iH0 = -131;
                    }
                    if (iH0 == 3) {
                        arrayList = new ArrayList();
                        listA = a(absolutePath, new ArrayList());
                        if (listA != null) {
                            arrayList2 = (ArrayList) listA;
                            if (arrayList2.size() <= 0) {
                                l.c("UnzipLocalPackageRunnable", "writeUpdateInfo subFiles = null");
                                iH0 = -134;
                            } else {
                                j2 = 0;
                                i10 = 0;
                                strReplaceFirst = "";
                                while (i10 < arrayList2.size()) {
                                    String path = ((File) arrayList2.get(i10)).getPath();
                                    l.c("UnzipLocalPackageRunnable", "subFiles filePath = " + path);
                                    if (((File) arrayList2.get(i10)).isDirectory() && path.endsWith("zip")) {
                                        if (this.f13331f.contains("oplus_ota_opex_local.zip") && ((File) arrayList2.get(i10)).getName().startsWith("ovl_update")) {
                                            l.c("UnzipLocalPackageRunnable", "skip add opex = " + ((File) arrayList2.get(i10)).getPath());
                                        } else {
                                            strReplaceFirst = dc.a.e(strReplaceFirst, "#", path);
                                            long length = ((File) arrayList2.get(i10)).length() + j2;
                                            if (path.contains("my_manifest") || this.f13331f.contains("oplus_ota_downgrade.zip") || this.f13331f.contains("oplus_ota_opex_local.zip")) {
                                                arrayList = v6.a.v(this.f13328a, path);
                                                ArrayList arrayList3 = this.f13330e;
                                                x xVar = new x(path, arrayList);
                                                z10 = false;
                                                arrayList3.add(0, xVar);
                                                j2 = length;
                                            } else {
                                                this.f13330e.add(new x(path));
                                                j2 = length;
                                            }
                                        }
                                        z10 = false;
                                    } else {
                                        z10 = z11;
                                    }
                                    i10++;
                                    z11 = z10;
                                }
                                if (arrayList.isEmpty()) {
                                    iH0 = -135;
                                } else {
                                    if (strReplaceFirst.startsWith("#")) {
                                        strReplaceFirst = strReplaceFirst.replaceFirst("#", "");
                                    }
                                    f.f9938f.u(strReplaceFirst, "local_pkg_path");
                                    iH0 = v6.a.h0(arrayList, j2, this.d, this.f13328a);
                                }
                            }
                        } else {
                            l.c("UnzipLocalPackageRunnable", "writeUpdateInfo subFiles = null");
                            iH0 = -134;
                        }
                    }
                    if (iH0 != 0) {
                        b(iH0);
                    } else {
                        b(y.b(this.f13328a, this.f13330e, 20, true));
                    }
                }
                l.c("UnzipLocalPackageRunnable", "zipfile exist");
                f.f9938f.s("local_pkg_size", file.length());
                inputStreamOpenInputStream = new FileInputStream(str2);
                if (v6.a.C()) {
                    e9.a.g0();
                    zipInputStream = new ZipInputStream(new BufferedInputStream(inputStreamOpenInputStream));
                    r11 = 0;
                    while (true) {
                        try {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                l.c("UnzipLocalPackageRunnable", "unzip entry name = " + nextEntry.getName());
                                byte[] bArr = new byte[4096];
                                File file2 = new File(absolutePath2 + File.separator + nextEntry.getName());
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("unzip entry.isDirectory = ");
                                sb2.append(nextEntry.isDirectory());
                                l.c("UnzipLocalPackageRunnable", sb2.toString());
                                if (nextEntry.isDirectory()) {
                                    file2.mkdirs();
                                    v6.a.i(file2);
                                } else {
                                    String parent = file2.getParent();
                                    if (parent != null) {
                                        File file3 = new File(parent);
                                        l.c("UnzipLocalPackageRunnable", "unzip entryDir exist = " + file3.exists());
                                        if (!file3.exists()) {
                                            l.c("UnzipLocalPackageRunnable", "unzip entryDir name = " + file3.getName());
                                            file3.mkdirs();
                                        }
                                    }
                                    if (file2.exists()) {
                                        file2.delete();
                                    }
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream, 4096);
                                        while (true) {
                                            try {
                                                int i12 = zipInputStream.read(bArr, 0, 4096);
                                                if (i12 == -1) {
                                                    break;
                                                } else {
                                                    bufferedOutputStream2.write(bArr, 0, i12);
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                bufferedOutputStream = bufferedOutputStream2;
                                                r11 = fileOutputStream;
                                                e.printStackTrace();
                                                if (bufferedOutputStream != null) {
                                                    try {
                                                        bufferedOutputStream.close();
                                                    } catch (IOException e10) {
                                                        e10.printStackTrace();
                                                    }
                                                }
                                                if (inputStreamOpenInputStream != null) {
                                                    try {
                                                        inputStreamOpenInputStream.close();
                                                    } catch (IOException e11) {
                                                        e11.printStackTrace();
                                                    }
                                                }
                                                if (zipInputStream != null) {
                                                    try {
                                                        zipInputStream.close();
                                                    } catch (IOException e12) {
                                                        e12.printStackTrace();
                                                    }
                                                }
                                                if (r11 != 0) {
                                                    try {
                                                        r11.close();
                                                    } catch (IOException e13) {
                                                        e13.printStackTrace();
                                                    }
                                                }
                                                i9 = -105;
                                                if (i9 != 1) {
                                                    b(i9);
                                                    return;
                                                }
                                                absolutePath = e.i().getAbsolutePath();
                                                strZ = n8.g.Z(this.f13328a, Uri.parse(this.c));
                                                this.f13331f = strZ;
                                                if (!strZ.contains("oplus_ota_downgrade.zip")) {
                                                    iH0 = 3;
                                                    break;
                                                }
                                                l.c("UnzipLocalPackageRunnable", "start check downgrade pkg completeness");
                                                sbS = androidx.view.e.s(absolutePath);
                                                str = File.separator;
                                                if (!new File(androidx.view.e.p(sbS, str, "downgrade.txt")).exists()) {
                                                    if (new File(dc.a.e(absolutePath, str, "sig.txt")).exists()) {
                                                        fileArrListFiles = new File(absolutePath).listFiles();
                                                        if (fileArrListFiles != null) {
                                                            i11 = 0;
                                                            while (true) {
                                                                if (i11 >= fileArrListFiles.length) {
                                                                    l.c("UnzipLocalPackageRunnable", "downgrade pkg have not zip file!");
                                                                    iH0 = -133;
                                                                    break;
                                                                } else {
                                                                    if (fileArrListFiles[i11].getName().contains("zip")) {
                                                                        if (!fileArrListFiles[i11].renameTo(new File(androidx.view.e.p(androidx.view.e.s(absolutePath), File.separator, "ota_downgrade.zip")))) {
                                                                            iH0 = -7;
                                                                            break;
                                                                        } else {
                                                                            f.f9938f.p("local_downgrade_pkg_flag", true);
                                                                            iH0 = 3;
                                                                            break;
                                                                        }
                                                                    }
                                                                    i11++;
                                                                }
                                                            }
                                                        } else {
                                                            l.c("UnzipLocalPackageRunnable", "downgrade pkg have not subFiles");
                                                            iH0 = -132;
                                                        }
                                                    } else {
                                                        l.c("UnzipLocalPackageRunnable", "downgrade pkg have not sig.txt");
                                                        iH0 = -131;
                                                    }
                                                } else {
                                                    l.c("UnzipLocalPackageRunnable", "downgrade pkg have not downgrade.txt");
                                                    iH0 = -130;
                                                }
                                                if (iH0 == 3) {
                                                    arrayList = new ArrayList();
                                                    listA = a(absolutePath, new ArrayList());
                                                    if (listA != null) {
                                                        arrayList2 = (ArrayList) listA;
                                                        if (arrayList2.size() <= 0) {
                                                            l.c("UnzipLocalPackageRunnable", "writeUpdateInfo subFiles = null");
                                                            iH0 = -134;
                                                        } else {
                                                            j2 = 0;
                                                            i10 = 0;
                                                            strReplaceFirst = "";
                                                            while (i10 < arrayList2.size()) {
                                                                String path2 = ((File) arrayList2.get(i10)).getPath();
                                                                l.c("UnzipLocalPackageRunnable", "subFiles filePath = " + path2);
                                                                if (((File) arrayList2.get(i10)).isDirectory()) {
                                                                    z10 = z11;
                                                                } else {
                                                                    z10 = z11;
                                                                }
                                                                i10++;
                                                                z11 = z10;
                                                            }
                                                            if (arrayList.isEmpty()) {
                                                                iH0 = -135;
                                                            } else {
                                                                if (strReplaceFirst.startsWith("#")) {
                                                                    strReplaceFirst = strReplaceFirst.replaceFirst("#", "");
                                                                }
                                                                f.f9938f.u(strReplaceFirst, "local_pkg_path");
                                                                iH0 = v6.a.h0(arrayList, j2, this.d, this.f13328a);
                                                            }
                                                        }
                                                    } else {
                                                        l.c("UnzipLocalPackageRunnable", "writeUpdateInfo subFiles = null");
                                                        iH0 = -134;
                                                    }
                                                }
                                                if (iH0 != 0) {
                                                    b(iH0);
                                                } else {
                                                    b(y.b(this.f13328a, this.f13330e, 20, true));
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                bufferedOutputStream = bufferedOutputStream2;
                                                r10 = fileOutputStream;
                                                if (bufferedOutputStream != null) {
                                                    try {
                                                        bufferedOutputStream.close();
                                                    } catch (IOException e14) {
                                                        e14.printStackTrace();
                                                    }
                                                }
                                                if (inputStreamOpenInputStream != null) {
                                                    try {
                                                        inputStreamOpenInputStream.close();
                                                    } catch (IOException e15) {
                                                        e15.printStackTrace();
                                                    }
                                                }
                                                if (zipInputStream != null) {
                                                    try {
                                                        zipInputStream.close();
                                                    } catch (IOException e16) {
                                                        e16.printStackTrace();
                                                    }
                                                }
                                                if (r10 != 0) {
                                                    throw th;
                                                }
                                                try {
                                                    r10.close();
                                                    throw th;
                                                } catch (IOException e17) {
                                                    e17.printStackTrace();
                                                    throw th;
                                                }
                                            }
                                        }
                                        bufferedOutputStream2.flush();
                                        bufferedOutputStream2.close();
                                        v6.a.i(file2);
                                        bufferedOutputStream = bufferedOutputStream2;
                                        r11 = fileOutputStream;
                                    } catch (Exception e18) {
                                        e = e18;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            } catch (Exception e19) {
                                e = e19;
                                r11 = r11;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r10 = r11;
                        }
                        e.printStackTrace();
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        if (zipInputStream != null) {
                            zipInputStream.close();
                        }
                        if (r11 != 0) {
                            r11.close();
                        }
                        i9 = -105;
                    }
                    zipInputStream.close();
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e20) {
                            e20.printStackTrace();
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e21) {
                            e21.printStackTrace();
                        }
                    }
                    try {
                        zipInputStream.close();
                    } catch (IOException e22) {
                        e22.printStackTrace();
                    }
                    if (r11 != 0) {
                        try {
                            r11.close();
                        } catch (IOException e23) {
                            e23.printStackTrace();
                        }
                    }
                    i9 = 1;
                } else {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e24) {
                            e24.printStackTrace();
                        }
                    }
                    i9 = -104;
                }
            } catch (Exception e25) {
                e = e25;
                zipInputStream = null;
                r11 = zipInputStream;
            } catch (Throwable th5) {
                th = th5;
                zipInputStream = null;
                r10 = zipInputStream;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                if (zipInputStream != null) {
                    zipInputStream.close();
                }
                if (r10 != 0) {
                    throw th;
                }
                r10.close();
                throw th;
            }
        } catch (Exception e26) {
            e = e26;
            inputStreamOpenInputStream = null;
            zipInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            inputStreamOpenInputStream = null;
            zipInputStream = null;
        }
        if (i9 != 1) {
            b(i9);
            return;
        }
        absolutePath = e.i().getAbsolutePath();
        strZ = n8.g.Z(this.f13328a, Uri.parse(this.c));
        this.f13331f = strZ;
        if (!strZ.contains("oplus_ota_downgrade.zip")) {
            iH0 = 3;
            break;
        }
        l.c("UnzipLocalPackageRunnable", "start check downgrade pkg completeness");
        sbS = androidx.view.e.s(absolutePath);
        str = File.separator;
        if (!new File(androidx.view.e.p(sbS, str, "downgrade.txt")).exists()) {
            if (new File(dc.a.e(absolutePath, str, "sig.txt")).exists()) {
                fileArrListFiles = new File(absolutePath).listFiles();
                if (fileArrListFiles != null) {
                    i11 = 0;
                    while (true) {
                        if (i11 >= fileArrListFiles.length) {
                            l.c("UnzipLocalPackageRunnable", "downgrade pkg have not zip file!");
                            iH0 = -133;
                            break;
                        } else {
                            if (fileArrListFiles[i11].getName().contains("zip")) {
                                if (!fileArrListFiles[i11].renameTo(new File(androidx.view.e.p(androidx.view.e.s(absolutePath), File.separator, "ota_downgrade.zip")))) {
                                    iH0 = -7;
                                    break;
                                } else {
                                    f.f9938f.p("local_downgrade_pkg_flag", true);
                                    iH0 = 3;
                                    break;
                                }
                            }
                            i11++;
                        }
                    }
                } else {
                    l.c("UnzipLocalPackageRunnable", "downgrade pkg have not subFiles");
                    iH0 = -132;
                }
            } else {
                l.c("UnzipLocalPackageRunnable", "downgrade pkg have not sig.txt");
                iH0 = -131;
            }
        } else {
            l.c("UnzipLocalPackageRunnable", "downgrade pkg have not downgrade.txt");
            iH0 = -130;
        }
        if (iH0 == 3) {
            arrayList = new ArrayList();
            listA = a(absolutePath, new ArrayList());
            if (listA != null) {
                arrayList2 = (ArrayList) listA;
                if (arrayList2.size() <= 0) {
                    l.c("UnzipLocalPackageRunnable", "writeUpdateInfo subFiles = null");
                    iH0 = -134;
                } else {
                    j2 = 0;
                    i10 = 0;
                    strReplaceFirst = "";
                    while (i10 < arrayList2.size()) {
                        String path3 = ((File) arrayList2.get(i10)).getPath();
                        l.c("UnzipLocalPackageRunnable", "subFiles filePath = " + path3);
                        if (((File) arrayList2.get(i10)).isDirectory()) {
                            z10 = z11;
                        } else {
                            z10 = z11;
                        }
                        i10++;
                        z11 = z10;
                    }
                    if (arrayList.isEmpty()) {
                        iH0 = -135;
                    } else {
                        if (strReplaceFirst.startsWith("#")) {
                            strReplaceFirst = strReplaceFirst.replaceFirst("#", "");
                        }
                        f.f9938f.u(strReplaceFirst, "local_pkg_path");
                        iH0 = v6.a.h0(arrayList, j2, this.d, this.f13328a);
                    }
                }
            } else {
                l.c("UnzipLocalPackageRunnable", "writeUpdateInfo subFiles = null");
                iH0 = -134;
            }
        }
        if (iH0 != 0) {
            b(iH0);
        } else {
            b(y.b(this.f13328a, this.f13330e, 20, true));
        }
    }
}
