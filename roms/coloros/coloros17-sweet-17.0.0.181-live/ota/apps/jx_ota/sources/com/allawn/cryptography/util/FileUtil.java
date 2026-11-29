package com.allawn.cryptography.util;

import android.content.Context;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class FileUtil {
    private static final String SDK_FOLDER = "pkicryptosdk";
    private static final String TAG = "FileUtil";

    public static String concat(String... strArr) {
        return PackUtil.concat("/", strArr);
    }

    public static void delFileOrDir(File file) {
        if (file.exists()) {
            if (!file.isDirectory()) {
                file.delete();
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    delFileOrDir(file2);
                }
            }
            file.delete();
        }
    }

    public static void deleteSharedPreferences(Context context, String str) {
        if (str == null) {
            return;
        }
        context.deleteSharedPreferences(str);
    }

    public static File getFile(String str, Context context) {
        return new File(concat(context.getFilesDir().getAbsolutePath(), SDK_FOLDER, str));
    }

    public static boolean moveFile(File file, ReadWriteLock readWriteLock, File file2, ReadWriteLock readWriteLock2) {
        if (file == null || file2 == null || !file.exists() || !file.isFile() || !file.canRead()) {
            return false;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.exists()) {
            LogUtil.e(TAG, "moveFile directory creation failed");
            return false;
        }
        if (readWriteLock2 != null) {
            readWriteLock2.writeLock().lock();
        }
        if (readWriteLock != null) {
            readWriteLock.readLock().lock();
        }
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                        while (true) {
                            int i9 = fileInputStream.read(bArr);
                            if (-1 == i9) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i9);
                            try {
                                fileInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        fileInputStream.close();
                        if (readWriteLock != null) {
                            readWriteLock.readLock().unlock();
                        }
                        if (readWriteLock2 != null) {
                            readWriteLock2.writeLock().unlock();
                        }
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    fileInputStream.close();
                    throw th4;
                }
            } catch (IOException e3) {
                LogUtil.e(TAG, "moveFile error. " + e3);
                if (readWriteLock != null) {
                    readWriteLock.readLock().unlock();
                }
                if (readWriteLock2 != null) {
                }
            }
            file.delete();
            return true;
        } catch (Throwable th5) {
            if (readWriteLock != null) {
                readWriteLock.readLock().unlock();
            }
            if (readWriteLock2 != null) {
                readWriteLock2.writeLock().unlock();
            }
            throw th5;
        }
    }

    public static List<String> readFile(File file, ReadWriteLock readWriteLock) {
        if (!file.exists()) {
            return null;
        }
        if (readWriteLock != null) {
            readWriteLock.readLock().lock();
        }
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                        try {
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                arrayList.add(line);
                                try {
                                    inputStreamReader.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                                throw th;
                            }
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                            if (readWriteLock != null) {
                                readWriteLock.readLock().unlock();
                            }
                            return arrayList;
                        } catch (Throwable th2) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        inputStreamReader.close();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (IOException e3) {
                LogUtil.e(TAG, "readFile error. " + e3);
                if (readWriteLock != null) {
                    readWriteLock.readLock().unlock();
                }
                return null;
            }
        } catch (Throwable th7) {
            if (readWriteLock != null) {
                readWriteLock.readLock().unlock();
            }
            throw th7;
        }
    }

    public static boolean writeFile(List<String> list, String str, boolean z10, Context context, ReadWriteLock readWriteLock) {
        File file = new File(concat(context.getFilesDir().getAbsolutePath(), SDK_FOLDER, str));
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.exists()) {
            LogUtil.e(TAG, "Directory creation failed");
            return false;
        }
        if (readWriteLock != null) {
            readWriteLock.writeLock().lock();
        }
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, z10);
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                        try {
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                bufferedWriter.write(it.next());
                                bufferedWriter.newLine();
                            }
                            bufferedWriter.flush();
                            bufferedWriter.close();
                            outputStreamWriter.close();
                            fileOutputStream.close();
                            if (readWriteLock == null) {
                                return true;
                            }
                            readWriteLock.writeLock().unlock();
                            return true;
                        } catch (Throwable th) {
                            try {
                                bufferedWriter.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            outputStreamWriter.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (IOException e3) {
                LogUtil.e(TAG, "writeFile error. " + e3);
                if (readWriteLock != null) {
                    readWriteLock.writeLock().unlock();
                }
                return false;
            }
        } catch (Throwable th7) {
            if (readWriteLock != null) {
                readWriteLock.writeLock().unlock();
            }
            throw th7;
        }
    }

    public static boolean writeFile(String str, String str2, boolean z10, Context context, ReadWriteLock readWriteLock) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return writeFile(arrayList, str2, z10, context, readWriteLock);
    }
}
