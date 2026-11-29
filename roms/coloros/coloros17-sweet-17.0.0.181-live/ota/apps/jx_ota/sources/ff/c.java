package ff;

import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8942a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f8943b = new AtomicInteger(0);

    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[PHI: r3
      0x0045: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:3:0x000f, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public static File a(String str, boolean z10) {
        File file;
        boolean zCreateNewFile;
        String strReplaceAll = str.replaceAll("\\\\", "/");
        int iLastIndexOf = strReplaceAll.lastIndexOf("/");
        boolean zMkdirs = true;
        if (iLastIndexOf > -1) {
            File file2 = new File(strReplaceAll.substring(0, iLastIndexOf));
            zMkdirs = file2.exists() ? true : file2.mkdirs();
            if (zMkdirs) {
                file = new File(strReplaceAll);
                try {
                    if (!file.exists()) {
                        zCreateNewFile = file.createNewFile();
                    } else if (z10 && (zMkdirs = file.delete())) {
                        zCreateNewFile = file.createNewFile();
                    }
                    zMkdirs = zCreateNewFile;
                } catch (IOException unused) {
                }
            } else {
                file = null;
            }
        } else {
            file = null;
        }
        if (zMkdirs) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e9  */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e0, code lost:
    
        if (r8 != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01f9, code lost:
    
        if (r8 != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01fb, code lost:
    
        r8.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r17, long r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ff.c.b(java.lang.String, long):java.lang.String");
    }

    public static void c(String str, String str2, String str3) throws Throwable {
        String[] list;
        String str4 = str2 + "fblog" + str3 + ".txt";
        if (f8942a && str2 != null) {
            LogUtil.d("FbLogFile", "deleteFileMoreThan2Days");
            f8942a = false;
            File file = new File(str2);
            if (file.isDirectory() && (list = file.list()) != null) {
                Arrays.sort(list);
                ArrayList arrayList = new ArrayList();
                for (String str5 : list) {
                    if (str5 != null && str5.startsWith("fblog")) {
                        arrayList.add(str5);
                    }
                }
                int size = arrayList.size();
                for (int i9 = 0; i9 < size - 2; i9++) {
                    StringBuilder sbS = androidx.view.e.s(str2);
                    sbS.append((String) arrayList.get(i9));
                    String string = sbS.toString();
                    LogUtil.d("FbLogFile", "deleteFileByPath:" + string);
                    if (string != null) {
                        File file2 = new File(string);
                        if (file2.exists()) {
                            file2.delete();
                        }
                    }
                }
            }
        }
        File fileA = a(str4, false);
        if (fileA != null) {
            FileWriter fileWriter = null;
            try {
                try {
                    FileWriter fileWriter2 = new FileWriter(fileA, true);
                    try {
                        fileWriter2.write(str);
                        fileWriter2.flush();
                        fileWriter2.close();
                    } catch (IOException unused) {
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
